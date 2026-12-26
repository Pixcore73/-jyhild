package com.pixsmod.blocks;

import net.minecraft.item.Item;

public class BlockBedrockOre extends BlockOreDeposit {
    public BlockBedrockOre(String metal, Item drop) {
        super("bedrock_"+metal,drop,45.0F); setResistance(1200.0F); setHarvestLevel("pickaxe",3);
    }
}
