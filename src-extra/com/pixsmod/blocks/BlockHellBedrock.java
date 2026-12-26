package com.pixsmod.blocks;

import com.pixsmod.init.ModItems;
import net.minecraft.block.Block;
import net.minecraft.block.material.Material;
import net.minecraft.item.Item;
import net.minecraft.block.state.IBlockState;
import java.util.Random;

public class BlockHellBedrock extends Block {
    public BlockHellBedrock() {
        super(Material.ROCK); setRegistryName("hell_bedrock"); setUnlocalizedName("hell_bedrock");
        setHardness(45.0F); setResistance(1200.0F); setHarvestLevel("pickaxe",3);
    }
    @Override public Item getItemDropped(IBlockState state, Random rand, int fortune) { return ModItems.BEDROCK_FRAGMENT; }
    @Override public int quantityDropped(Random rand) { return 1; }
}
