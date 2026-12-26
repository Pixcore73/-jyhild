package com.pixsmod.dimension;

import com.pixsmod.PixsMod;
import net.minecraft.world.WorldProviderHell;
import net.minecraft.world.DimensionType;
import net.minecraft.world.gen.IChunkGenerator;
import net.minecraft.world.gen.ChunkGeneratorHell;

public class WorldProviderPixHell extends WorldProviderHell {
    @Override public DimensionType getDimensionType() { return PixsMod.HELL_TYPE; }
    @Override public IChunkGenerator createChunkGenerator() { return new ChunkGeneratorHell(world, false, world.getSeed()); }
    @Override public boolean canRespawnHere() { return true; }
    @Override public boolean isSurfaceWorld() { return false; }
}
