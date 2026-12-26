package com.pixsmod.entity;
import net.minecraft.entity.monster.EntitySilverfish;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.world.World;
public class EntityRedFish extends EntitySilverfish { public EntityRedFish(World w){super(w);} @Override protected int getExperiencePoints(EntityPlayer player){return 7;} }
