package com.pixsmod.blocks;

import net.minecraft.block.Block;
import net.minecraft.block.material.Material;

public class BlockSulfur extends Block {
    public BlockSulfur() {
        super(Material.ROCK); setRegistryName("sulfur"); setUnlocalizedName("sulfur");
        setHardness(1.8F); setResistance(5.0F); setHarvestLevel("pickaxe",0);
    }
}
