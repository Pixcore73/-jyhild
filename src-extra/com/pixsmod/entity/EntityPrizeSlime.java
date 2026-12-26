package com.pixsmod.entity;
import net.minecraft.entity.Entity;
import net.minecraft.entity.ai.EntityAIBase;
import net.minecraft.entity.monster.EntitySlime;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.nbt.NBTTagCompound;
import net.minecraft.util.DamageSource;
import net.minecraft.util.math.Vec3d;
import net.minecraft.world.World;
public class EntityPrizeSlime extends EntitySlime {
 private int xpShare;
 public EntityPrizeSlime(World w){super(w);setSlimeSize(4,true);}
 @Override protected void initEntityAI(){super.initEntityAI();tasks.addTask(0,new FleePlayerAI(this));}
 @Override public void onDeath(DamageSource cause){if(!world.isRemote&&getSlimeSize()>1){int n=2+rand.nextInt(3),base=55/n,rem=55%n;for(int i=0;i<n;i++){EntityPrizeSlime child=new EntityPrizeSlime(world);child.setSlimeSize(1,true);child.xpShare=base+(i<rem?1:0);child.setLocationAndAngles(posX+(rand.nextDouble()-0.5D),posY,posZ+(rand.nextDouble()-0.5D),rand.nextFloat()*360.0F,0.0F);world.spawnEntity(child);}setSlimeSize(1,false);}super.onDeath(cause);}
 @Override protected int getExperiencePoints(EntityPlayer player){return getSlimeSize()==1?xpShare:0;}
 @Override public void writeEntityToNBT(NBTTagCompound tag){super.writeEntityToNBT(tag);tag.setInteger("PrizeXP",xpShare);}
 @Override public void readEntityFromNBT(NBTTagCompound tag){super.readEntityFromNBT(tag);xpShare=Math.max(0,tag.getInteger("PrizeXP"));}
 private static class FleePlayerAI extends EntityAIBase {
  private final EntityPrizeSlime slime; private EntityPlayer target;
  FleePlayerAI(EntityPrizeSlime s){slime=s;setMutexBits(1);}
  @Override public boolean shouldExecute(){target=null;double best=Double.MAX_VALUE;for(EntityPlayer p:slime.world.playerEntities){double d=slime.getDistanceSq(p);if(d<best){best=d;target=p;}}return target!=null;}
  @Override public boolean shouldContinueExecuting(){return target!=null&&target.isEntityAlive();}
  @Override public void updateTask(){if(target==null)return;Vec3d away=slime.getPositionVector().subtract(target.getPositionVector()).normalize();slime.getMoveHelper().setMoveTo(slime.posX+away.x*20.0D,slime.posY,slime.posZ+away.z*20.0D,1.5D);}
 }
}
