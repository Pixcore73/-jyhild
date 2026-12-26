package com.pixsmod.events;

import com.pixsmod.dimension.CoordinateTeleporter;
import com.pixsmod.dimension.HellState;
import com.pixsmod.init.ModBlocks;
import net.minecraft.block.Block;
import net.minecraft.block.material.Material;
import net.minecraft.block.state.IBlockState;
import net.minecraft.entity.EntityLivingBase;
import net.minecraft.entity.monster.EntityZombie;
import net.minecraft.entity.passive.EntityVillager;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.entity.player.EntityPlayerMP;
import net.minecraft.init.Blocks;
import net.minecraft.init.Items;
import net.minecraft.init.MobEffects;
import net.minecraft.init.SoundEvents;
import net.minecraft.item.ItemStack;
import net.minecraft.util.EnumHand;
import net.minecraft.util.math.BlockPos;
import net.minecraft.world.EnumDifficulty;
import net.minecraft.world.WorldServer;
import net.minecraftforge.event.entity.EntityJoinWorldEvent;
import net.minecraftforge.event.entity.EntityTravelToDimensionEvent;
import net.minecraftforge.event.entity.living.LivingDeathEvent;
import net.minecraftforge.event.entity.living.LivingKnockBackEvent;
import net.minecraftforge.event.entity.living.LivingSpawnEvent;
import net.minecraftforge.event.world.BlockEvent;
import net.minecraftforge.event.world.ChunkEvent;
import net.minecraftforge.event.world.WorldEvent;
import net.minecraftforge.fml.common.eventhandler.SubscribeEvent;
import net.minecraftforge.fml.common.gameevent.TickEvent;
import net.minecraft.potion.PotionEffect;
import java.util.Random;

public class SurvivalRules {
    private static final int HELL_DIMENSION = 7;

    @SubscribeEvent
    public void onWorldLoad(WorldEvent.Load event) {
        if (event.getWorld().isRemote) return;
        event.getWorld().getWorldInfo().setDifficulty(EnumDifficulty.HARD);
        event.getWorld().getWorldInfo().setDifficultyLocked(true);
    }

    @SubscribeEvent
    public void onKnockback(LivingKnockBackEvent event) {
        EntityLivingBase target = event.getEntityLiving();
        if (target instanceof net.minecraft.entity.passive.EntityBat) return;
        event.setCanceled(true);
        int duration = 20 + target.world.rand.nextInt(21);
        target.addPotionEffect(new PotionEffect(MobEffects.SLOWNESS, duration, 1, false, false));
    }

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

    @SubscribeEvent
    public void onChunkLoad(ChunkEvent.Load event) {
        net.minecraft.world.World world = event.getWorld();
        if (world.isRemote) return;
        int dim = world.provider.getDimension();
        if (dim != 0 && dim != HELL_DIMENSION) return;
        net.minecraft.world.chunk.Chunk chunk = event.getChunk();
        Random random = new Random(world.getSeed() ^ (chunk.x * 341873128712L) ^ (chunk.z * 132897987541L));
        for (int x=0; x<16; x++) for (int z=0; z<16; z++) {
            for (int y=0; y<=4; y++) {
                BlockPos pos = new BlockPos((chunk.x << 4)+x, y, (chunk.z << 4)+z);
                if (chunk.getBlockState(pos).getBlock() != Blocks.BEDROCK) continue;
                Block replacement = ModBlocks.HELL_BEDROCK;
                if (random.nextInt(1400) == 0) {
                    Block[] ores = {ModBlocks.BEDROCK_COPPER_ORE, ModBlocks.BEDROCK_SILVER_ORE,
                            ModBlocks.BEDROCK_LEAD_ORE, ModBlocks.BEDROCK_IRON_ORE, ModBlocks.BEDROCK_GOLD_ORE};
                    replacement = ores[random.nextInt(ores.length)];
                }
                world.setBlockState(pos, replacement.getDefaultState(), 2);
            }
            if (dim == HELL_DIMENSION) {
                for (int y=123; y<=127; y++) {
                    BlockPos pos = new BlockPos((chunk.x << 4)+x, y, (chunk.z << 4)+z);
                    if (chunk.getBlockState(pos).getBlock() == Blocks.BEDROCK)
                        world.setBlockState(pos, ModBlocks.HELL_BEDROCK.getDefaultState(), 2);
                }
            }
        }
    }

    @SubscribeEvent
    public void onBedrockBreak(BlockEvent.BreakEvent event) {
        if (event.getWorld().isRemote || event.getWorld().provider.getDimension() != 0) return;
        if (event.getState().getBlock() != ModBlocks.HELL_BEDROCK || event.getPos().getY() != 0) return;
        BlockPos p = event.getPos();
        for (int y=1; y<128; y++) if (!event.getWorld().isAirBlock(p.up(y))) return;
        HellState.get(event.getWorld()).connect();
    }

    @SubscribeEvent
    public void onTravel(EntityTravelToDimensionEvent event) {
        if (event.getDimension() == -1) event.setCanceled(true);
    }

    @SubscribeEvent
    public void onPlayerTick(TickEvent.PlayerTickEvent event) {
        if (event.phase != TickEvent.Phase.END || event.player.world.isRemote || !(event.player instanceof EntityPlayerMP)) return;
        EntityPlayerMP player = (EntityPlayerMP) event.player;
        if (player.dimension == 0 && player.posY < -1.0D && HellState.get(player.world).isConnected()) {
            player.changeDimension(HELL_DIMENSION, new CoordinateTeleporter(player.posX, 72.0D, player.posZ));
        } else if (player.dimension == HELL_DIMENSION && player.posY > 128.0D) {
            player.changeDimension(0, new CoordinateTeleporter(player.posX, 2.0D, player.posZ));
        }
    }

    @SubscribeEvent
    public void onRespawn(net.minecraftforge.fml.common.gameevent.PlayerEvent.PlayerRespawnEvent event) {
        if (!(event.getEntity() instanceof EntityPlayerMP)) return;
        EntityPlayerMP player = (EntityPlayerMP) event.getEntity();
        WorldServer overworld = player.getServer().getWorld(0);
        WorldServer hell = player.getServer().getWorld(HELL_DIMENSION);
        if (hell == null) return;
        Random rand = hell.rand;
        int x = overworld.getWorldInfo().getSpawnX() + rand.nextInt(4001) - 2000;
        int z = overworld.getWorldInfo().getSpawnZ() + rand.nextInt(4001) - 2000;
        BlockPos top = hell.getTopSolidOrLiquidBlock(new BlockPos(x, 64, z));
        double y = Math.max(70, Math.min(115, top.getY() + 2));
        player.changeDimension(HELL_DIMENSION, new CoordinateTeleporter(x, y, z));
    }

    @SubscribeEvent
    public void onVillagerDeath(LivingDeathEvent event) {
        if (!(event.getEntityLiving() instanceof EntityVillager) || event.getEntityLiving().world.isRemote) return;
        if (event.getSource().getTrueSource() instanceof EntityPlayer)
            HellState.get(event.getEntityLiving().world).villagerKilled();
    }

    @SubscribeEvent
    public void onWorldTick(TickEvent.WorldTickEvent event) {
        if (event.phase != TickEvent.Phase.END || event.world.isRemote || event.world.provider.getDimension() != 0) return;
        if (event.world.getTotalWorldTime() % 20L != 0L) return;
        HellState state = HellState.get(event.world);
        if (state.isConnected()) state.advance(20L);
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
            if (state.getMaterial() == Material.AIR) { front = front.down(); state = zombie.world.getBlockState(front); }
            Block block = state.getBlock();
            boolean loose = block == Blocks.DIRT || block == Blocks.GRASS || block == Blocks.COBBLESTONE || block == Blocks.GRAVEL;
            boolean wood = state.getMaterial() == Material.WOOD;
            if (!loose && !wood) { current = null; progress = 0; return; }
            if (!front.equals(current)) { current = front; progress = 0; }
            progress += 5;
            if (loose || progress >= 2400) {
                zombie.world.destroyBlock(front, true);
                zombie.playSound(SoundEvents.ENTITY_ZOMBIE_BREAK_DOOR_WOOD, 0.7F, 0.8F + zombie.world.rand.nextFloat() * 0.3F);
                current = null; progress = 0;
            }
        }
    }
}
