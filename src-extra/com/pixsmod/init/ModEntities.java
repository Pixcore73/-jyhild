package com.pixsmod.init;

import com.pixsmod.PixsMod;
import com.pixsmod.entity.*;
import net.minecraft.entity.Entity;
import net.minecraft.entity.EnumCreatureType;
import net.minecraft.entity.monster.EntitySkeleton;
import net.minecraft.util.ResourceLocation;
import net.minecraft.world.biome.Biome;
import net.minecraft.init.Biomes;
import net.minecraftforge.fml.common.registry.EntityRegistry;

public final class ModEntities {
    private static int nextId=1;
    private ModEntities() { }

    private static void register(Class<? extends Entity> type,String name,int range,int frequency,boolean velocity) {
        EntityRegistry.registerModEntity(new ResourceLocation(PixsMod.MODID,name),type,name,nextId++,
                PixsMod.INSTANCE,range,frequency,velocity);
    }

    public static void register() {
        register(EntityLimitedSkeleton.class,"limited_skeleton",64,3,true);
        register(EntityHellDemon.class,"hell_demon",80,3,true);
        register(EntityLivingFire.class,"living_fire",64,3,true);
        register(EntityMetalMan.class,"metal_man",80,3,true);
        register(EntityPearler.class,"pearler",64,2,true);
        register(EntityPrizeSlime.class,"prize_slime",64,3,true);
        register(EntityRedFish.class,"red_fish",48,3,true);
        register(EntityBrownFish.class,"brown_fish",48,3,true);
        register(EntityArrowStalker.class,"arrow_stalker",64,1,true);

        Biome[] all=Biome.REGISTRY.getKeys().stream().map(Biome.REGISTRY::getObject).toArray(Biome[]::new);
        EntityRegistry.removeSpawn(EntitySkeleton.class,EnumCreatureType.MONSTER,all);
        EntityRegistry.addSpawn(EntityLimitedSkeleton.class,100,1,4,EnumCreatureType.MONSTER,all);
        EntityRegistry.addSpawn(EntityRedFish.class,3,1,1,EnumCreatureType.MONSTER,all);
        EntityRegistry.addSpawn(EntityBrownFish.class,3,1,1,EnumCreatureType.MONSTER,all);
        EntityRegistry.addSpawn(EntityHellDemon.class,12,1,2,EnumCreatureType.MONSTER,Biomes.HELL);
        EntityRegistry.addSpawn(EntityMetalMan.class,2,1,1,EnumCreatureType.MONSTER,Biomes.HELL);
    }
}
