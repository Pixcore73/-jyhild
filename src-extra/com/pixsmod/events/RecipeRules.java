package com.pixsmod.events;

import net.minecraft.item.crafting.IRecipe;
import net.minecraft.util.ResourceLocation;
import net.minecraftforge.event.RegistryEvent;
import net.minecraftforge.registries.IForgeRegistryModifiable;
import net.minecraftforge.fml.common.Mod;
import net.minecraftforge.fml.common.eventhandler.SubscribeEvent;
import com.pixsmod.PixsMod;

@Mod.EventBusSubscriber(modid = PixsMod.MODID)
public final class RecipeRules {
    private RecipeRules() { }

    @SubscribeEvent
    public static void removeStoneToolRecipes(RegistryEvent.Register<IRecipe> event) {
        IForgeRegistryModifiable<IRecipe> registry = (IForgeRegistryModifiable<IRecipe>) event.getRegistry();
        registry.remove(new ResourceLocation("minecraft", "stone_pickaxe"));
        registry.remove(new ResourceLocation("minecraft", "stone_shovel"));
        registry.remove(new ResourceLocation("minecraft", "stone_sword"));
        registry.remove(new ResourceLocation("minecraft", "stone_hoe"));
    }
}
