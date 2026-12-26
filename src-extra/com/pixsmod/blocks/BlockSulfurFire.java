package com.pixsmod.blocks;

import net.minecraft.block.Block;
import net.minecraft.block.material.Material;
import net.minecraft.block.state.IBlockState;
import net.minecraft.entity.Entity;
import net.minecraft.util.math.BlockPos;
import net.minecraft.world.World;
import java.util.Random;

public class BlockSulfurFire extends Block {
    public BlockSulfurFire() {
        super(Material.FIRE); setRegistryName("sulfur_fire"); setUnlocalizedName("sulfur_fire");
        setTickRandomly(true); setLightLevel(0.12F); setBlockUnbreakable();
    }
    @Override public boolean isOpaqueCube(IBlockState state) { return false; }
    @Override public boolean isFullCube(IBlockState state) { return false; }
    @Override public void onEntityCollidedWithBlock(World world, BlockPos pos, IBlockState state, Entity entity) {
        if (!world.isRemote) entity.setFire(4);
    }
    @Override public void updateTick(World world, BlockPos pos, IBlockState state, Random rand) {
        if (world.isAirBlock(pos.down())) world.setBlockToAir(pos);
        else if (rand.nextInt(12)==0) world.scheduleUpdate(pos,this,20+rand.nextInt(20));
    }
    @Override public boolean canPlaceBlockAt(World world, BlockPos pos) {
        return world.getBlockState(pos.down()).isSideSolid(world,pos.down(),net.minecraft.util.EnumFacing.UP);
    }
}
