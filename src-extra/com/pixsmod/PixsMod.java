package com.pixsmod;

import com.pixsmod.init.ModBlocks;
import com.pixsmod.init.ModItems;
import com.pixsmod.init.ModEntities;
import com.pixsmod.world.ModWorldGen;
import net.minecraftforge.fml.common.FMLCommonHandler;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.common.Mod;
import net.minecraftforge.fml.common.event.FMLInitializationEvent;
import net.minecraftforge.fml.common.event.FMLPreInitializationEvent;
import net.minecraftforge.fml.common.registry.GameRegistry;
import net.minecraftforge.common.MinecraftForge;

@Mod(modid = PixsMod.MODID, name = PixsMod.NAME, version = PixsMod.VERSION, acceptedMinecraftVersions = "[1.12.2]")
public class PixsMod {
    public static PixsMod INSTANCE;
    public static final String MODID = "pixsmod";
    public static final String NAME = "PixsMod";
    public static final String VERSION = "0.2.0";

    @Mod.EventHandler
    public void preInit(FMLPreInitializationEvent event) {
        INSTANCE = this;
        ModItems.register();
        ModBlocks.register();
        ModEntities.register();
        MinecraftForge.EVENT_BUS.register(new com.pixsmod.events.SurvivalRules());
        GameRegistry.registerWorldGenerator(new ModWorldGen(), 20);
        if (FMLCommonHandler.instance().getSide() == Side.CLIENT) {
            FMLCommonHandler.instance().bus().register(new com.pixsmod.client.ClientRules());
            com.pixsmod.client.ClientProxy.registerRenderers();
        }
    }

    @Mod.EventHandler
    public void init(FMLInitializationEvent event) {
        ModItems.registerSmelting();
    }
}
