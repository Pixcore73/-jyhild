package com.pixsmod.entity;
import net.minecraft.entity.monster.EntitySilverfish;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.world.World;
public class EntityBrownFish extends EntitySilverfish { public EntityBrownFish(World w){super(w);} @Override protected int getExperiencePoints(EntityPlayer player){return 7;} }
