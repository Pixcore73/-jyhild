package com.pixsmod.entity;
import com.pixsmod.blocks.BlockOreDeposit;
import com.pixsmod.init.ModItems;
import net.minecraft.block.Block;
import net.minecraft.block.material.Material;
import net.minecraft.block.state.IBlockState;
import net.minecraft.entity.SharedMonsterAttributes;
import net.minecraft.entity.ai.*;
import net.minecraft.entity.monster.EntityMob;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.init.Blocks;
import net.minecraft.init.Items;
import net.minecraft.item.ItemStack;
import net.minecraft.nbt.NBTTagCompound;
import net.minecraft.util.DamageSource;
import net.minecraft.util.EnumHand;
import net.minecraft.util.math.BlockPos;
import net.minecraft.world.World;
public class EntityMetalMan extends EntityMob {
 public static final int IRON=0,COPPER=1,GOLD=2,SILVER=3,LEAD=4;
 private int metalType=IRON; private BlockPos mining; private int mineProgress,soundCooldown;
 public EntityMetalMan(World w){super(w);this.isImmuneToFire=true;setSize(0.95F,2.65F);setHeldItem(EnumHand.MAIN_HAND,new ItemStack(Items.IRON_SWORD));setDropChance(net.minecraft.inventory.EntityEquipmentSlot.MAINHAND,0.0F);}
 @Override protected void initEntityAI(){tasks.addTask(0,new EntityAISwimming(this));tasks.addTask(2,new EntityAIAttackMelee(this,0.8D,false));tasks.addTask(5,new EntityAIWander(this,0.45D));tasks.addTask(6,new EntityAIWatchClosest(this,EntityPlayer.class,18.0F));tasks.addTask(7,new EntityAILookIdle(this));targetTasks.addTask(1,new EntityAIHurtByTarget(this,false));targetTasks.addTask(2,new EntityAINearestAttackableTarget<EntityPlayer>(this,EntityPlayer.class,true));}
 @Override protected void applyEntityAttributes(){super.applyEntityAttributes();getEntityAttribute(SharedMonsterAttributes.MAX_HEALTH).setBaseValue(100.0D);getEntityAttribute(SharedMonsterAttributes.MOVEMENT_SPEED).setBaseValue(0.12D);getEntityAttribute(SharedMonsterAttributes.ATTACK_DAMAGE).setBaseValue(20.0D);getEntityAttribute(SharedMonsterAttributes.FOLLOW_RANGE).setBaseValue(48.0D);getEntityAttribute(SharedMonsterAttributes.KNOCKBACK_RESISTANCE).setBaseValue(1.0D);}
 public int getMetalType(){return metalType;}
 public void setMetalType(int type){metalType=Math.max(IRON,Math.min(LEAD,type));double hp=metalType==LEAD?65.0D:(metalType==GOLD?70.0D:(metalType==COPPER?82.0D:100.0D));float previous=getHealth();getEntityAttribute(SharedMonsterAttributes.MAX_HEALTH).setBaseValue(hp);setHealth(Math.min(previous,(float)hp));setHeldItem(EnumHand.MAIN_HAND,new ItemStack(metalType==LEAD?Items.IRON_AXE:Items.IRON_SWORD));}
 
 @Override public boolean canBreatheUnderwater(){return true;}
 @Override public void fall(float distance,float multiplier){}
 @Override public boolean attackEntityFrom(DamageSource source,float amount){if(source==DamageSource.IN_WALL)return false;if(source.getTrueSource() instanceof EntityPlayer && !(source.isExplosion()))amount*=0.65F;return super.attackEntityFrom(source,amount);}
 @Override public void onUpdate(){super.onUpdate();if(world.isRemote)return;if(soundCooldown--<=0){playSound(net.minecraft.init.SoundEvents.BLOCK_ANVIL_LAND,0.22F,0.55F+rand.nextFloat()*0.18F);soundCooldown=100+rand.nextInt(100);}if(getAttackTarget()!=null&&ticksExisted%5==0)mineAhead();}
 private void mineAhead(){BlockPos p=getPosition().offset(getHorizontalFacing()).up();IBlockState s=world.getBlockState(p);if(s.getMaterial()==Material.AIR){p=p.down();s=world.getBlockState(p);}Block b=s.getBlock();if(b==Blocks.AIR||b==Blocks.BEDROCK||b==Blocks.OBSIDIAN||b==Blocks.END_PORTAL_FRAME){mining=null;mineProgress=0;return;}Material m=s.getMaterial();boolean wood=m==Material.WOOD;boolean loose=b==Blocks.DIRT||b==Blocks.GRASS||b==Blocks.GRAVEL||b==Blocks.COBBLESTONE;boolean stone=m==Material.ROCK||b instanceof BlockOreDeposit;boolean metal=m==Material.IRON||m==Material.ANVIL||b==Blocks.IRON_BLOCK||b==Blocks.GOLD_BLOCK||b==Blocks.DIAMOND_BLOCK||b==Blocks.EMERALD_BLOCK||b==Blocks.REDSTONE_BLOCK||b==Blocks.LAPIS_BLOCK;if(metal||(!wood&&!loose&&!stone)||(stone&&metalType==LEAD)){mining=null;mineProgress=0;return;}if(!p.equals(mining)){mining=p;mineProgress=0;}mineProgress+=5;int need=loose?5:(wood?20:((metalType==COPPER||metalType==GOLD)?100:20));if(mineProgress>=need){world.destroyBlock(p,true);if(stone&&(metalType==COPPER||metalType==GOLD))attackEntityFrom(DamageSource.GENERIC,1.0F);mining=null;mineProgress=0;}}
 @Override protected void dropFewItems(boolean hit,int looting){if(rand.nextFloat()<0.98F){ItemStack held=getHeldItemMainhand();dropItem(held.isEmpty()?Items.IRON_SWORD:held.getItem(),1);}}
 @Override public void onDeath(DamageSource cause){if(!world.isRemote&&(cause.isExplosion()||cause==DamageSource.LAVA))dropItem(ModItems.IRON_CHUNK,10+rand.nextInt(11));super.onDeath(cause);}
 @Override public void writeEntityToNBT(NBTTagCompound tag){super.writeEntityToNBT(tag);tag.setInteger("MetalType",metalType);}
 @Override public void readEntityFromNBT(NBTTagCompound tag){super.readEntityFromNBT(tag);if(tag.hasKey("MetalType"))setMetalType(tag.getInteger("MetalType"));}
 @Override public boolean canDespawn(){return false;}
}
