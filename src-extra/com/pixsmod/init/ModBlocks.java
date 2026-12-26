package com.pixsmod.init;

import com.pixsmod.PixsMod;
import com.pixsmod.blocks.BlockBedrockOre;
import com.pixsmod.blocks.BlockHellBedrock;
import com.pixsmod.blocks.BlockOreDeposit;
import com.pixsmod.blocks.BlockSulfur;
import com.pixsmod.blocks.BlockSulfurFire;
import net.minecraft.block.Block;
import net.minecraft.item.Item;
import net.minecraft.item.ItemBlock;
import net.minecraftforge.event.RegistryEvent;
import net.minecraftforge.fml.common.Mod;
import net.minecraftforge.fml.common.eventhandler.SubscribeEvent;

@Mod.EventBusSubscriber(modid = PixsMod.MODID)
public final class ModBlocks {
    public static final Block COPPER_ORE = new BlockOreDeposit("copper", ModItems.MEDIUM_COPPER, 3.0F);
    public static final Block SILVER_ORE = new BlockOreDeposit("silver", ModItems.MEDIUM_SILVER, 3.5F);
    public static final Block LEAD_ORE = new BlockOreDeposit("lead", ModItems.MEDIUM_LEAD, 3.0F);
    public static final Block IRON_ORE = new BlockOreDeposit("iron", ModItems.MEDIUM_IRON, 3.0F);
    public static final Block GOLD_ORE = new BlockOreDeposit("gold", ModItems.MEDIUM_GOLD, 3.0F);
    public static final Block HELL_BEDROCK = new BlockHellBedrock();
    public static final Block SULFUR = new BlockSulfur();
    public static final Block SULFUR_FIRE = new BlockSulfurFire();
    public static final Block BEDROCK_COPPER_ORE = new BlockBedrockOre("copper", ModItems.MEDIUM_COPPER);
    public static final Block BEDROCK_SILVER_ORE = new BlockBedrockOre("silver", ModItems.MEDIUM_SILVER);
    public static final Block BEDROCK_LEAD_ORE = new BlockBedrockOre("lead", ModItems.MEDIUM_LEAD);
    public static final Block BEDROCK_IRON_ORE = new BlockBedrockOre("iron", ModItems.MEDIUM_IRON);
    public static final Block BEDROCK_GOLD_ORE = new BlockBedrockOre("gold", ModItems.MEDIUM_GOLD);
    private ModBlocks() { }
    public static void register() { }

    @SubscribeEvent public static void registerBlocks(RegistryEvent.Register<Block> event) {
        event.getRegistry().registerAll(COPPER_ORE, SILVER_ORE, LEAD_ORE, IRON_ORE, GOLD_ORE,
                HELL_BEDROCK, SULFUR, SULFUR_FIRE, BEDROCK_COPPER_ORE, BEDROCK_SILVER_ORE,
                BEDROCK_LEAD_ORE, BEDROCK_IRON_ORE, BEDROCK_GOLD_ORE);
    }
    @SubscribeEvent public static void registerBlockItems(RegistryEvent.Register<Item> event) {
        event.getRegistry().registerAll(itemBlock(COPPER_ORE), itemBlock(SILVER_ORE), itemBlock(LEAD_ORE),
                itemBlock(IRON_ORE), itemBlock(GOLD_ORE), itemBlock(HELL_BEDROCK), itemBlock(SULFUR),
                itemBlock(BEDROCK_COPPER_ORE), itemBlock(BEDROCK_SILVER_ORE), itemBlock(BEDROCK_LEAD_ORE),
                itemBlock(BEDROCK_IRON_ORE), itemBlock(BEDROCK_GOLD_ORE));
    }
    private static ItemBlock itemBlock(Block block) {
        ItemBlock item = new ItemBlock(block);
        item.setRegistryName(block.getRegistryName());
        return item;
    }
}
