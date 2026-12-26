package com.pixsmod.entity;

import net.minecraft.entity.EntityLivingBase;
import net.minecraft.entity.monster.EntitySkeleton;
import net.minecraft.init.Items;
import net.minecraft.nbt.NBTTagCompound;
import net.minecraft.util.math.MathHelper;
import net.minecraft.world.World;

/** Skeletons carry a small, finite supply of poor arrows and resort to punching. */
public class EntityLimitedSkeleton extends EntitySkeleton {
    private int arrows;
    private int punchCooldown;

    public EntityLimitedSkeleton(World world) {
        super(world);
        this.arrows = 3 + world.rand.nextInt(4);
        setCanPickUpLoot(true);
    }

    @Override
    public void onUpdate() {
        super.onUpdate();
        if (world.isRemote) return;
        EntityLivingBase target = getAttackTarget();
        if (target == null || !target.isEntityAlive()) return;
        double distance = getDistanceSq(target);
        if (arrows <= 0 || distance <= 4.0D) {
            getNavigator().tryMoveToEntityLiving(target, 1.15D);
            if (distance <= 4.0D && punchCooldown-- <= 0) {
                attackEntityAsMob(target);
                punchCooldown = 20;
            }
        }
    }

    @Override
    public void attackEntityWithRangedAttack(EntityLivingBase target, float distanceFactor) {
        if (arrows <= 0 || getDistanceSq(target) <= 4.0D) return;
        super.attackEntityWithRangedAttack(target, distanceFactor);
        arrows--;
    }

    @Override
    protected void dropFewItems(boolean wasRecentlyHit, int looting) {
        super.dropFewItems(wasRecentlyHit, looting);
        if (arrows > 0 && rand.nextFloat() < 0.35F) {
            dropItem(Items.ARROW, 1 + rand.nextInt(Math.min(3, arrows)));
        }
    }

    @Override
    public void writeEntityToNBT(NBTTagCompound tag) {
        super.writeEntityToNBT(tag);
        tag.setInteger("PixsModArrows", arrows);
        tag.setInteger("PixsModPunchCooldown", punchCooldown);
    }

    @Override
    public void readEntityFromNBT(NBTTagCompound tag) {
        super.readEntityFromNBT(tag);
        if (tag.hasKey("PixsModArrows")) arrows = MathHelper.clamp(tag.getInteger("PixsModArrows"), 0, 6);
        if (tag.hasKey("PixsModPunchCooldown")) punchCooldown = Math.max(0, tag.getInteger("PixsModPunchCooldown"));
    }
}
