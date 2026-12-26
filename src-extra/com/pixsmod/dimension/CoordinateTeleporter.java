package com.pixsmod.dimension;

import net.minecraft.entity.Entity;
import net.minecraft.world.World;
import net.minecraftforge.common.util.ITeleporter;

public class CoordinateTeleporter implements ITeleporter {
    private final double x,y,z;
    public CoordinateTeleporter(double x,double y,double z) { this.x=x; this.y=y; this.z=z; }
    @Override public void placeEntity(World world, Entity entity, float yaw) {
        entity.setLocationAndAngles(x+0.5D,y,z+0.5D,yaw,0.0F);
        entity.motionX=entity.motionY=entity.motionZ=0.0D;
    }
}
