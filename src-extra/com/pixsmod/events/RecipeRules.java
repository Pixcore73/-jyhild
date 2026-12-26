package com.pixsmod.events;

import com.pixsmod.PixsMod;
import net.minecraft.init.Items;
import net.minecraft.init.Blocks;
import net.minecraft.item.Item;
import net.minecraft.item.ItemStack;
import net.minecraft.item.crafting.IRecipe;
import net.minecraft.item.crafting.Ingredient;
import net.minecraft.item.crafting.ShapedRecipes;
import net.minecraft.util.NonNullList;
import net.minecraft.util.ResourceLocation;
import net.minecraftforge.event.RegistryEvent;
import net.minecraftforge.registries.IForgeRegistryModifiable;
import net.minecraftforge.fml.common.Mod;
import net.minecraftforge.fml.common.eventhandler.SubscribeEvent;

@Mod.EventBusSubscriber(modid = PixsMod.MODID)
public final class RecipeRules {
    private RecipeRules() { }

    @SubscribeEvent
    public static void removeStoneToolRecipes(RegistryEvent.Register<IRecipe> event) {
        IForgeRegistryModifiable<IRecipe> registry=(IForgeRegistryModifiable<IRecipe>)event.getRegistry();
        replaceWithBarrierRecipe(registry,"stone_pickaxe",Items.STONE_PICKAXE,3,3);
        replaceWithBarrierRecipe(registry,"stone_shovel",Items.STONE_SHOVEL,1,3);
        replaceWithBarrierRecipe(registry,"stone_sword",Items.STONE_SWORD,1,3);
        replaceWithBarrierRecipe(registry,"stone_hoe",Items.STONE_HOE,2,2);
    }

    private static void replaceWithBarrierRecipe(IForgeRegistryModifiable<IRecipe> registry,String name,Item result,int width,int height) {
        ResourceLocation id=new ResourceLocation("minecraft",name);
        registry.remove(id);
        NonNullList<Ingredient> ingredients=NonNullList.withSize(width*height,Ingredient.fromItems(Item.getItemFromBlock(Blocks.BARRIER)));
        ShapedRecipes disabled=new ShapedRecipes("pixsmod_disabled",width,height,ingredients,new ItemStack(result));
        disabled.setRegistryName(id);
        registry.register(disabled);
    }
}
