package com.pixsmod.events;

import net.minecraft.entity.EntityLivingBase;
import net.minecraft.entity.monster.EntityZombie;
import net.minecraft.init.Items;
import net.minecraft.init.MobEffects;
import net.minecraft.init.SoundEvents;
import net.minecraft.item.ItemStack;
import net.minecraft.util.EnumHand;
import net.minecraft.util.math.BlockPos;
import net.minecraft.world.EnumDifficulty;
import net.minecraft.block.Block;
import net.minecraft.block.material.Material;
import net.minecraft.block.state.IBlockState;
import net.minecraft.init.Blocks;
import net.minecraftforge.event.entity.living.LivingKnockBackEvent;
import net.minecraftforge.event.entity.living.LivingSpawnEvent;
import net.minecraftforge.event.entity.EntityJoinWorldEvent;
import net.minecraftforge.event.world.WorldEvent;
import net.minecraftforge.fml.common.eventhandler.SubscribeEvent;
import net.minecraft.potion.PotionEffect;

public class SurvivalRules {
    @SubscribeEvent
    public void onWorldLoad(WorldEvent.Load event) {
        if (event.getWorld().isRemote) return;
        event.getWorld().getWorldInfo().setDifficulty(EnumDifficulty.HARD);
        event.getWorld().getWorldInfo().setDifficultyLocked(true);
    }

    /** Hits stagger ordinary-sized creatures instead of launching them backwards. */
    @SubscribeEvent
    public void onKnockback(LivingKnockBackEvent event) {
        EntityLivingBase target = event.getEntityLiving();
        if (target instanceof net.minecraft.entity.passive.EntityBat) return;
        event.setCanceled(true);
        int duration = 20 + target.world.rand.nextInt(21);
        target.addPotionEffect(new PotionEffect(MobEffects.SLOWNESS, duration, 1, false, false));
    }

    /** Rare armoured soldier hidden among ordinary zombie spawns. */
    @SubscribeEvent
    public void onZombieSpawn(LivingSpawnEvent.SpecialSpawn event) {
        if (!(event.getEntityLiving() instanceof EntityZombie) || event.getWorld().isRemote) return;
        EntityZombie zombie = (EntityZombie) event.getEntityLiving();
        if (zombie.world.rand.nextInt(180) != 0) return;
        zombie.setItemStackToSlot(net.minecraft.inventory.EntityEquipmentSlot.HEAD, rusted(Items.IRON_HELMET, 0.22F));
        zombie.setItemStackToSlot(net.minecraft.inventory.EntityEquipmentSlot.CHEST, rusted(Items.IRON_CHESTPLATE, 0.22F));
        zombie.setItemStackToSlot(net.minecraft.inventory.EntityEquipmentSlot.LEGS, rusted(Items.IRON_LEGGINGS, 0.22F));
        zombie.setItemStackToSlot(net.minecraft.inventory.EntityEquipmentSlot.FEET, rusted(Items.IRON_BOOTS, 0.22F));
        zombie.setHeldItem(EnumHand.MAIN_HAND, rusted(Items.IRON_SWORD, 0.22F));
        zombie.setDropChance(net.minecraft.inventory.EntityEquipmentSlot.HEAD, 0.08F);
        zombie.setDropChance(net.minecraft.inventory.EntityEquipmentSlot.CHEST, 0.08F);
        zombie.setDropChance(net.minecraft.inventory.EntityEquipmentSlot.LEGS, 0.08F);
        zombie.setDropChance(net.minecraft.inventory.EntityEquipmentSlot.FEET, 0.08F);
        zombie.setDropChance(net.minecraft.inventory.EntityEquipmentSlot.MAINHAND, 0.12F);
    }

    private ItemStack rusted(net.minecraft.item.Item item, float wear) {
        ItemStack stack = new ItemStack(item);
        stack.setItemDamage((int)(item.getMaxDamage(stack) * wear));
        return stack;
    }

    @SubscribeEvent
    public void onZombieJoin(EntityJoinWorldEvent event) {
        if (event.getWorld().isRemote || !(event.getEntity() instanceof EntityZombie)) return;
        EntityZombie zombie = (EntityZombie) event.getEntity();
        if (zombie.getEntityData().getBoolean("pixsmod_break_ai")) return;
        zombie.getEntityData().setBoolean("pixsmod_break_ai", true);
        zombie.tasks.addTask(2, new ZombieBreakBlocksAI(zombie));
    }

    private static class ZombieBreakBlocksAI extends net.minecraft.entity.ai.EntityAIBase {
        private final EntityZombie zombie;
        private BlockPos current;
        private int progress;
        private int nextCheck;

        ZombieBreakBlocksAI(EntityZombie zombie) { this.zombie = zombie; setMutexBits(3); }
        @Override public boolean shouldExecute() { return zombie.isEntityAlive() && zombie.getAttackTarget() != null; }
        @Override public boolean shouldContinueExecuting() { return shouldExecute(); }
        @Override public void resetTask() { current = null; progress = 0; }
        @Override public void updateTask() {
            if (nextCheck-- > 0) return;
            nextCheck = 5;
            BlockPos front = zombie.getPosition().offset(zombie.getHorizontalFacing()).up();
            IBlockState state = zombie.world.getBlockState(front);
            if (state.getMaterial() == Material.AIR) {
                front = front.down();
                state = zombie.world.getBlockState(front);
            }
            Block block = state.getBlock();
            boolean loose = block == Blocks.DIRT || block == Blocks.GRASS || block == Blocks.COBBLESTONE || block == Blocks.GRAVEL;
            boolean wood = state.getMaterial() == Material.WOOD;
            if (!loose && !wood) { current = null; progress = 0; return; }
            if (!front.equals(current)) { current = front; progress = 0; }
            progress += 5;
            if (loose || progress >= 2400) {
                zombie.world.destroyBlock(front, true);
                zombie.playSound(SoundEvents.ENTITY_ZOMBIE_BREAK_DOOR_WOOD, 0.7F, 0.8F + zombie.world.rand.nextFloat() * 0.3F);
                current = null;
                progress = 0;
            }
        }
    }
}
