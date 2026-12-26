package com.pixsmod.entity;
import net.minecraft.entity.EntityLivingBase;
import net.minecraft.entity.SharedMonsterAttributes;
import net.minecraft.entity.ai.*;
import net.minecraft.entity.monster.EntityMob;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.init.Items;
import net.minecraft.init.SoundEvents;
import net.minecraft.util.math.BlockPos;
import net.minecraft.world.World;
public class EntityPearler extends EntityMob {
 private int fuse=-1,teleportCooldown=0;
 public EntityPearler(World w){super(w);setSize(0.6F,1.8F);}
 @Override protected void initEntityAI(){tasks.addTask(0,new EntityAISwimming(this));tasks.addTask(2,new EntityAIAttackMelee(this,1.1D,false));tasks.addTask(5,new EntityAIWander(this,0.8D));tasks.addTask(6,new EntityAILookIdle(this));targetTasks.addTask(1,new EntityAIHurtByTarget(this,false));targetTasks.addTask(2,new EntityAINearestAttackableTarget<EntityPlayer>(this,EntityPlayer.class,true));}
 @Override protected void applyEntityAttributes(){super.applyEntityAttributes();getEntityAttribute(SharedMonsterAttributes.MAX_HEALTH).setBaseValue(18.0D);getEntityAttribute(SharedMonsterAttributes.MOVEMENT_SPEED).setBaseValue(0.30D);getEntityAttribute(SharedMonsterAttributes.ATTACK_DAMAGE).setBaseValue(2.0D);}
 @Override public void onUpdate(){super.onUpdate();if(world.isRemote)return;if(teleportCooldown>0)teleportCooldown--;EntityLivingBase t=getAttackTarget();if(t==null)return;if(fuse<0&&getDistanceSq(t)>36.0D&&teleportCooldown<=0){for(int i=0;i<8;i++){int dx=rand.nextInt(5)-2,dz=rand.nextInt(5)-2;BlockPos p=t.getPosition().add(dx,0,dz);if(world.isAirBlock(p)&&world.isAirBlock(p.up())&&world.getBlockState(p.down()).isSideSolid(world,p.down(),net.minecraft.util.EnumFacing.UP)){net.minecraft.entity.projectile.EntityEnderPearl pearl=new net.minecraft.entity.projectile.EntityEnderPearl(world,this);pearl.setPosition(posX,posY+1.0D,posZ);pearl.shoot(p.getX()+0.5D-posX,p.getY()+0.5D-posY,p.getZ()+0.5D-posZ,1.5F,0.0F);world.spawnEntity(pearl);world.playSound(null,posX,posY,posZ,SoundEvents.ENTITY_ENDERMEN_TELEPORT,net.minecraft.util.SoundCategory.HOSTILE,1.0F,0.8F+rand.nextFloat()*0.4F);setPositionAndUpdate(p.getX()+0.5D,p.getY(),p.getZ()+0.5D);dropItem(Items.ENDER_PEARL,1);teleportCooldown=60;break;}}}if(fuse<0&&getDistanceSq(t)<=4.0D)fuse=10;if(fuse>=0&&fuse--<=0){world.createExplosion(this,posX,posY,posZ,3.0F,false);setDead();}}
}
