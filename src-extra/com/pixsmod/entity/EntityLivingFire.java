package com.pixsmod.entity;
import net.minecraft.entity.EntityLivingBase;
import net.minecraft.entity.SharedMonsterAttributes;
import net.minecraft.entity.monster.EntityZombie;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.init.MobEffects;
import net.minecraft.potion.PotionEffect;
import net.minecraft.world.World;
public class EntityLivingFire extends EntityZombie {
 private int livingFlameTicks=80;
 public EntityLivingFire(World w){super(w);setChild(false);this.isImmuneToFire=true;setFire(4);addPotionEffect(new PotionEffect(MobEffects.INVISIBILITY,Integer.MAX_VALUE,0,false,false));}
 @Override protected void applyEntityAttributes(){super.applyEntityAttributes();getEntityAttribute(SharedMonsterAttributes.MAX_HEALTH).setBaseValue(24.0D);getEntityAttribute(SharedMonsterAttributes.MOVEMENT_SPEED).setBaseValue(0.38D);getEntityAttribute(SharedMonsterAttributes.ATTACK_DAMAGE).setBaseValue(5.0D);}
 @Override public void onUpdate(){super.onUpdate();if(world.isRemote)return;if(isWet()){livingFlameTicks=0;setDead();return;}if(livingFlameTicks--<=0){setDead();return;}setFire(2);if(!isPotionActive(MobEffects.INVISIBILITY))addPotionEffect(new PotionEffect(MobEffects.INVISIBILITY,Integer.MAX_VALUE,0,false,false));EntityLivingBase t=getAttackTarget();if(t instanceof EntityPlayer&&getDistanceSq(t)<4.0D)t.setFire(6);}
}
