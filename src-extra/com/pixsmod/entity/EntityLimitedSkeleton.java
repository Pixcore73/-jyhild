package com.pixsmod.entity;

import net.minecraft.entity.EntityLivingBase;
import net.minecraft.entity.item.EntityItem;
import net.minecraft.entity.monster.EntitySkeleton;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.init.Items;
import net.minecraft.init.SoundEvents;
import net.minecraft.item.ItemStack;
import net.minecraft.nbt.NBTTagCompound;
import net.minecraft.util.math.MathHelper;
import net.minecraft.world.World;
import net.minecraft.entity.projectile.EntityTippedArrow;

public class EntityLimitedSkeleton extends EntitySkeleton {
    private int arrows;
    private int punchCooldown;
    public EntityLimitedSkeleton(World world) { super(world); arrows=3+world.rand.nextInt(4); setCanPickUpLoot(true); }

    @Override public void onUpdate() {
        super.onUpdate();
        if(world.isRemote) return;
        for(EntityItem item:world.getEntitiesWithinAABB(EntityItem.class,getEntityBoundingBox().grow(1.0D))) {
            ItemStack stack=item.getItem();
            if(stack.getItem()==Items.ARROW && arrows<6) {
                int take=Math.min(6-arrows,stack.getCount());
                arrows+=take; stack.shrink(take);
                if(stack.isEmpty()) item.setDead();
            }
        }
        EntityLivingBase target=getAttackTarget();
        if(target==null || !target.isEntityAlive()) return;
        double distance=getDistanceSq(target);
        if(arrows<=0 || distance<=4.0D) {
            getNavigator().tryMoveToEntityLiving(target,1.15D);
            if(distance<=4.0D && punchCooldown--<=0) { attackEntityAsMob(target); punchCooldown=20; }
        }
    }

    @Override public void attackEntityWithRangedAttack(EntityLivingBase target,float distanceFactor) {
        if(arrows<=0 || getDistanceSq(target)<=4.0D) return;
        EntityTippedArrow arrow=new EntityTippedArrow(world,this);
        double dx=target.posX-posX;
        double dz=target.posZ-posZ;
        double dy=target.getEntityBoundingBox().minY+target.height*0.33D-arrow.posY;
        double horizontal=Math.sqrt(dx*dx+dz*dz);
        arrow.shoot(dx,dy+horizontal*0.12D,dz,1.35F,14-world.getDifficulty().getDifficultyId()*3);
        arrow.setDamage(1.0D);
        world.spawnEntity(arrow);
        playSound(SoundEvents.ENTITY_SKELETON_SHOOT,1.0F,0.75F+rand.nextFloat()*0.15F);
        arrows--;
    }

    @Override protected void dropFewItems(boolean recentlyHit,int looting) {
        super.dropFewItems(recentlyHit,looting);
        if(arrows>0 && rand.nextFloat()<0.35F) dropItem(Items.ARROW,1+rand.nextInt(Math.min(3,arrows)));
    }
    @Override public void writeEntityToNBT(NBTTagCompound tag) {
        super.writeEntityToNBT(tag); tag.setInteger("PixsModArrows",arrows); tag.setInteger("PixsModPunchCooldown",punchCooldown);
    }
    @Override public void readEntityFromNBT(NBTTagCompound tag) {
        super.readEntityFromNBT(tag);
        if(tag.hasKey("PixsModArrows")) arrows=MathHelper.clamp(tag.getInteger("PixsModArrows"),0,6);
        if(tag.hasKey("PixsModPunchCooldown")) punchCooldown=Math.max(0,tag.getInteger("PixsModPunchCooldown"));
    }
}
