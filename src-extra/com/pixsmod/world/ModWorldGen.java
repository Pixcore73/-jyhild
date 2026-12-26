package com.pixsmod.world;

import com.pixsmod.init.ModBlocks;
import net.minecraft.block.state.IBlockState;
import net.minecraft.init.Blocks;
import net.minecraft.util.math.BlockPos;
import net.minecraft.world.World;
import net.minecraft.world.chunk.IChunkProvider;
import net.minecraft.world.gen.IChunkGenerator;
import net.minecraft.world.gen.feature.WorldGenMinable;
import net.minecraftforge.fml.common.IWorldGenerator;
import java.util.Random;

/** Bounded per-chunk ore generation; no whole-chunk scans. */
public class ModWorldGen implements IWorldGenerator {
    private static final IBlockState STONE = Blocks.STONE.getDefaultState();
    private static final WorldGenMinable COPPER = new WorldGenMinable(ModBlocks.COPPER_ORE.getDefaultState(), 9, s -> s == STONE);
    private static final WorldGenMinable SILVER = new WorldGenMinable(ModBlocks.SILVER_ORE.getDefaultState(), 7, s -> s == STONE);
    private static final WorldGenMinable LEAD = new WorldGenMinable(ModBlocks.LEAD_ORE.getDefaultState(), 8, s -> s == STONE);

    @Override
    public void generate(Random random, int chunkX, int chunkZ, World world,
                         IChunkGenerator chunkGenerator, IChunkProvider chunkProvider) {
        if (world.isRemote || world.provider.getDimension() != 0) return;
        int x = chunkX * 16;
        int z = chunkZ * 16;
        generateVeins(COPPER, world, random, x, z, 8, 72, 9, 7);
        generateVeins(SILVER, world, random, x, z, 4, 48, 5, 5);
        generateVeins(LEAD, world, random, x, z, 8, 56, 7, 6);
    }

    private static void generateVeins(WorldGenMinable gen, World world, Random random,
                                      int chunkX, int chunkZ, int minY, int maxY,
                                      int attempts, int chanceDenominator) {
        for (int i = 0; i < attempts; i++) {
            if (random.nextInt(chanceDenominator) != 0) continue;
            int x = chunkX + random.nextInt(16);
            int y = minY + random.nextInt(maxY - minY + 1);
            int z = chunkZ + random.nextInt(16);
            gen.generate(world, random, new BlockPos(x, y, z));
        }
    }
}
