package com.pixsmod.entity;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.entity.projectile.EntityTippedArrow;
import net.minecraft.util.math.Vec3d;
import net.minecraft.util.math.RayTraceResult;
import net.minecraft.world.World;
public class EntityArrowStalker extends EntityTippedArrow {
 public EntityArrowStalker(World w){super(w);setDamage(2.0D);setNoGravity(true);}
 @Override public void onUpdate(){super.onUpdate();if(world.isRemote||isDead)return;if(ticksExisted>900){setDead();return;}EntityPlayer t=world.getClosestPlayerToEntity(this,128.0D);if(t==null)return;Vec3d aim=new Vec3d(t.posX-posX,t.posY+t.getEyeHeight()-posY,t.posZ-posZ).normalize();Vec3d end=new Vec3d(posX+aim.x*4.0D,posY+aim.y*4.0D,posZ+aim.z*4.0D);RayTraceResult hit=world.rayTraceBlocks(new Vec3d(posX,posY,posZ),end,false,true,false);if(hit!=null){Vec3d side=new Vec3d(-aim.z,0.25D,aim.x).normalize();motionX=motionX*0.88D+side.x*0.035D;motionY=motionY*0.88D+0.012D;motionZ=motionZ*0.88D+side.z*0.035D;}else{motionX=motionX*0.94D+aim.x*0.018D;motionY=motionY*0.94D+aim.y*0.018D;motionZ=motionZ*0.94D+aim.z*0.018D;}}
}
