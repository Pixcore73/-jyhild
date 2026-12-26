package com.pixsmod.init;

import com.pixsmod.PixsMod;
import com.pixsmod.items.ItemMediumNugget;
import com.pixsmod.items.MetalPickaxe;
import com.pixsmod.items.MetalAxe;
import net.minecraft.creativetab.CreativeTabs;
import net.minecraft.init.SoundEvents;
import net.minecraft.item.Item;
import net.minecraft.item.ItemArmor;
import net.minecraft.item.ItemHoe;
import net.minecraft.item.ItemSpade;
import net.minecraft.item.ItemStack;
import net.minecraft.item.ItemSword;
import net.minecraftforge.common.util.EnumHelper;
import net.minecraftforge.event.RegistryEvent;
import net.minecraftforge.fml.common.Mod;
import net.minecraftforge.fml.common.eventhandler.SubscribeEvent;
import net.minecraftforge.fml.common.registry.GameRegistry;

@Mod.EventBusSubscriber(modid = PixsMod.MODID)
public final class ModItems {
    public static final Item MEDIUM_COPPER = new ItemMediumNugget("copper");
    public static final Item MEDIUM_SILVER = new ItemMediumNugget("silver");
    public static final Item MEDIUM_LEAD = new ItemMediumNugget("lead");
    public static final Item MEDIUM_IRON = new ItemMediumNugget("iron");
    public static final Item MEDIUM_GOLD = new ItemMediumNugget("gold");
    public static final Item COPPER_NUGGET = nugget("copper");
    public static final Item SILVER_NUGGET = nugget("silver");
    public static final Item LEAD_NUGGET = nugget("lead");
    public static final Item IRON_NUGGET = nugget("iron");
    public static final Item GOLD_NUGGET = nugget("gold");
    public static final Item COPPER_INGOT = material("copper_ingot");
    public static final Item SILVER_INGOT = material("silver_ingot");
    public static final Item LEAD_INGOT = material("lead_ingot");
    public static final Item BEDROCK_FRAGMENT = material("bedrock_fragment");
    public static final Item IRON_CHUNK = material("iron_chunk");

    public static final Item.ToolMaterial COPPER_TOOL = EnumHelper.addToolMaterial("PIX_COPPER", 2, 180, 5.0F, 2.0F, 10);
    public static final Item.ToolMaterial SILVER_TOOL = EnumHelper.addToolMaterial("PIX_SILVER", 2, 260, 6.0F, 2.5F, 18);
    public static final Item.ToolMaterial LEAD_TOOL = EnumHelper.addToolMaterial("PIX_LEAD", 1, 90, 3.5F, 1.5F, 4);
    public static final ItemArmor.ArmorMaterial COPPER_ARMOR = armor("PIX_COPPER", "copper", 15, new int[]{2, 5, 6, 2}, 10);
    public static final ItemArmor.ArmorMaterial SILVER_ARMOR = armor("PIX_SILVER", "silver", 22, new int[]{2, 5, 6, 2}, 18);
    public static final ItemArmor.ArmorMaterial LEAD_ARMOR = armor("PIX_LEAD", "lead", 9, new int[]{1, 3, 4, 1}, 4);

    public static final Item[] METAL_GEAR = new Item[27];
    private static int gearIndex = 0;

    private ModItems() { }

    private static Item nugget(String metal) {
        Item item = new Item();
        item.setRegistryName(metal + "_nugget");
        item.setUnlocalizedName(metal + "_nugget");
        item.setCreativeTab(CreativeTabs.MATERIALS);
        return item;
    }

    private static Item material(String name) {
        Item item = new Item();
        item.setRegistryName(name);
        item.setUnlocalizedName(name);
        item.setCreativeTab(CreativeTabs.MATERIALS);
        return item;
    }

    private static ItemArmor.ArmorMaterial armor(String name, String texture, int durability,
                                                  int[] reductions, int enchantability) {
        return EnumHelper.addArmorMaterial(name, PixsMod.MODID + ":" + texture, durability,
                reductions, enchantability, SoundEvents.ITEM_ARMOR_EQUIP_IRON, 0.0F);
    }

    private static void addGear(String metal, Item.ToolMaterial tool, ItemArmor.ArmorMaterial armor) {
        Item pick = new MetalPickaxe(tool);
        Item shovel = new ItemSpade(tool);
        Item axe = new MetalAxe(tool, 5.0F, -3.0F);
        Item sword = new ItemSword(tool);
        Item hoe = new ItemHoe(tool);
        setItem(pick, metal + "_pickaxe", CreativeTabs.TOOLS);
        setItem(shovel, metal + "_shovel", CreativeTabs.TOOLS);
        setItem(axe, metal + "_axe", CreativeTabs.TOOLS);
        setItem(sword, metal + "_sword", CreativeTabs.COMBAT);
        setItem(hoe, metal + "_hoe", CreativeTabs.TOOLS);
        METAL_GEAR[gearIndex++] = pick;
        METAL_GEAR[gearIndex++] = shovel;
        METAL_GEAR[gearIndex++] = axe;
        METAL_GEAR[gearIndex++] = sword;
        METAL_GEAR[gearIndex++] = hoe;

        ItemArmor helmet = new ItemArmor(armor, 0, net.minecraft.inventory.EntityEquipmentSlot.HEAD);
        ItemArmor chest = new ItemArmor(armor, 0, net.minecraft.inventory.EntityEquipmentSlot.CHEST);
        ItemArmor legs = new ItemArmor(armor, 0, net.minecraft.inventory.EntityEquipmentSlot.LEGS);
        ItemArmor boots = new ItemArmor(armor, 0, net.minecraft.inventory.EntityEquipmentSlot.FEET);
        setItem(helmet, metal + "_helmet", CreativeTabs.COMBAT);
        setItem(chest, metal + "_chestplate", CreativeTabs.COMBAT);
        setItem(legs, metal + "_leggings", CreativeTabs.COMBAT);
        setItem(boots, metal + "_boots", CreativeTabs.COMBAT);
        METAL_GEAR[gearIndex++] = helmet;
        METAL_GEAR[gearIndex++] = chest;
        METAL_GEAR[gearIndex++] = legs;
        METAL_GEAR[gearIndex++] = boots;
    }

    private static void setItem(Item item, String name, CreativeTabs tab) {
        item.setRegistryName(name);
        item.setUnlocalizedName(name);
        item.setCreativeTab(tab);
    }

    public static void register() { }

    @SubscribeEvent
    public static void registerItems(RegistryEvent.Register<Item> event) {
        gearIndex = 0;
        addGear("copper", COPPER_TOOL, COPPER_ARMOR);
        addGear("silver", SILVER_TOOL, SILVER_ARMOR);
        addGear("lead", LEAD_TOOL, LEAD_ARMOR);
        event.getRegistry().registerAll(MEDIUM_COPPER, MEDIUM_SILVER, MEDIUM_LEAD, MEDIUM_IRON, MEDIUM_GOLD,
                COPPER_NUGGET, SILVER_NUGGET, LEAD_NUGGET, IRON_NUGGET, GOLD_NUGGET,
                COPPER_INGOT, SILVER_INGOT, LEAD_INGOT, BEDROCK_FRAGMENT, IRON_CHUNK);
        event.getRegistry().registerAll(METAL_GEAR);
    }

    public static void registerSmelting() {
        GameRegistry.addSmelting(MEDIUM_COPPER, new ItemStack(COPPER_NUGGET, 4), 0.1F);
        GameRegistry.addSmelting(MEDIUM_SILVER, new ItemStack(SILVER_NUGGET, 4), 0.1F);
        GameRegistry.addSmelting(MEDIUM_LEAD, new ItemStack(LEAD_NUGGET, 4), 0.1F);
        GameRegistry.addSmelting(MEDIUM_IRON, new ItemStack(IRON_NUGGET, 4), 0.1F);
        GameRegistry.addSmelting(MEDIUM_GOLD, new ItemStack(GOLD_NUGGET, 4), 0.1F);
    }
}
