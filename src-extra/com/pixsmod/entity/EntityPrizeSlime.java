package com.pixsmod.entity;
import net.minecraft.entity.ai.EntityAIAvoidEntity;
import net.minecraft.entity.monster.EntitySlime;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.nbt.NBTTagCompound;
import net.minecraft.util.DamageSource;
import net.minecraft.world.World;
public class EntityPrizeSlime extends EntitySlime {
 private int xpShare;
 public EntityPrizeSlime(World w){super(w);setSlimeSize(4,true);}
 @Override protected void initEntityAI(){super.initEntityAI();tasks.addTask(1,new EntityAIAvoidEntity<EntityPlayer>(this,EntityPlayer.class,32.0F,1.25D,1.55D));}
 @Override public void onDeath(DamageSource cause){if(!world.isRemote&&getSlimeSize()>1){int n=2+rand.nextInt(3),base=55/n,rem=55%n;for(int i=0;i<n;i++){EntityPrizeSlime child=new EntityPrizeSlime(world);child.setSlimeSize(1,true);child.xpShare=base+(i<rem?1:0);child.setLocationAndAngles(posX+(rand.nextDouble()-0.5D),posY,posZ+(rand.nextDouble()-0.5D),rand.nextFloat()*360.0F,0.0F);world.spawnEntity(child);}setSlimeSize(1,false);}super.onDeath(cause);}
 @Override protected int getExperiencePoints(EntityPlayer player){return getSlimeSize()==1?xpShare:0;}
 @Override public void writeEntityToNBT(NBTTagCompound tag){super.writeEntityToNBT(tag);tag.setInteger("PrizeXP",xpShare);}
 @Override public void readEntityFromNBT(NBTTagCompound tag){super.readEntityFromNBT(tag);xpShare=Math.max(0,tag.getInteger("PrizeXP"));}
}
