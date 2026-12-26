package com.pixsmod.init;

import com.pixsmod.PixsMod;
import com.pixsmod.entity.EntityLimitedSkeleton;
import net.minecraft.entity.EnumCreatureType;
import net.minecraft.entity.monster.EntitySkeleton;
import net.minecraft.util.ResourceLocation;
import net.minecraft.world.biome.Biome;
import net.minecraftforge.fml.common.registry.EntityRegistry;

public final class ModEntities {
    private ModEntities() { }

    public static void register() {
        ResourceLocation id = new ResourceLocation(PixsMod.MODID, "limited_skeleton");
        EntityRegistry.registerModEntity(id, EntityLimitedSkeleton.class, "limited_skeleton", 1,
                PixsMod.INSTANCE, 64, 3, true);
        Biome[] biomes = Biome.REGISTRY.getKeys().stream().map(Biome.REGISTRY::getObject).toArray(Biome[]::new);
        EntityRegistry.removeSpawn(EntitySkeleton.class, EnumCreatureType.MONSTER, biomes);
        EntityRegistry.addSpawn(EntityLimitedSkeleton.class, 100, 1, 4, EnumCreatureType.MONSTER, biomes);
    }
}
