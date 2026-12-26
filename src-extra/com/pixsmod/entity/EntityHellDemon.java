package com.pixsmod.entity;
import net.minecraft.entity.EntityLivingBase;
import net.minecraft.entity.SharedMonsterAttributes;
import net.minecraft.entity.ai.*;
import net.minecraft.entity.monster.EntityMob;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.init.Items;
import net.minecraft.init.MobEffects;
import net.minecraft.init.Blocks;
import net.minecraft.item.ItemStack;
import net.minecraft.potion.PotionEffect;
import net.minecraft.util.math.BlockPos;
import net.minecraft.world.World;
public class EntityHellDemon extends EntityMob {
 public EntityHellDemon(World w){super(w);setSize(0.65F,1.95F);setItemStackToSlot(net.minecraft.inventory.EntityEquipmentSlot.MAINHAND,new ItemStack(Items.IRON_SWORD));setDropChance(net.minecraft.inventory.EntityEquipmentSlot.MAINHAND,0.12F);addPotionEffect(new PotionEffect(MobEffects.INVISIBILITY,Integer.MAX_VALUE,0,false,false));}
 @Override protected void initEntityAI(){tasks.addTask(0,new EntityAISwimming(this));tasks.addTask(2,new EntityAIAttackMelee(this,1.35D,false));tasks.addTask(5,new EntityAIWander(this,0.85D));tasks.addTask(6,new EntityAIWatchClosest(this,EntityPlayer.class,16.0F));tasks.addTask(7,new EntityAILookIdle(this));targetTasks.addTask(1,new EntityAIHurtByTarget(this,false));targetTasks.addTask(2,new EntityAINearestAttackableTarget<EntityPlayer>(this,EntityPlayer.class,true));}
 @Override protected void applyEntityAttributes(){super.applyEntityAttributes();getEntityAttribute(SharedMonsterAttributes.MAX_HEALTH).setBaseValue(42.0D);getEntityAttribute(SharedMonsterAttributes.MOVEMENT_SPEED).setBaseValue(0.31D);getEntityAttribute(SharedMonsterAttributes.ATTACK_DAMAGE).setBaseValue(14.0D);getEntityAttribute(SharedMonsterAttributes.FOLLOW_RANGE).setBaseValue(40.0D);}
 @Override public void onUpdate(){super.onUpdate();if(world.isRemote)return;if(!isPotionActive(MobEffects.INVISIBILITY))addPotionEffect(new PotionEffect(MobEffects.INVISIBILITY,Integer.MAX_VALUE,0,false,false));EntityLivingBase t=getAttackTarget();if(t instanceof EntityPlayer && ticksExisted%35==0 && getDistanceSq(t)<400.0D){BlockPos b=t.getPosition().offset(t.getHorizontalFacing()).up();if(world.isAirBlock(b)&&world.isAirBlock(b.up())&&world.getBlockState(b.down()).isSideSolid(world,b.down(),net.minecraft.util.EnumFacing.UP))world.setBlockState(b,Blocks.COBBLESTONE.getDefaultState(),3);}}
 @Override public boolean canDespawn(){return false;}
}
