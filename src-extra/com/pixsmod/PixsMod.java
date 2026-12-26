package com.pixsmod;

import com.pixsmod.init.ModBlocks;
import com.pixsmod.init.ModItems;
import com.pixsmod.init.ModEntities;
import com.pixsmod.world.ModWorldGen;
import com.pixsmod.dimension.WorldProviderPixHell;
import net.minecraft.world.DimensionType;
import net.minecraftforge.common.DimensionManager;
import net.minecraftforge.fml.common.FMLCommonHandler;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.common.Mod;
import net.minecraftforge.fml.common.event.FMLInitializationEvent;
import net.minecraftforge.fml.common.event.FMLServerStartingEvent;
import net.minecraftforge.fml.common.event.FMLPreInitializationEvent;
import net.minecraftforge.fml.common.registry.GameRegistry;
import net.minecraftforge.common.MinecraftForge;

@Mod(modid = PixsMod.MODID, name = PixsMod.NAME, version = PixsMod.VERSION, acceptedMinecraftVersions = "[1.12.2]")
public class PixsMod {
    public static PixsMod INSTANCE;
    public static final String MODID = "pixsmod";
    public static final String NAME = "PixsMod";
    public static final String VERSION = "0.4.0";
    public static final int HELL_DIMENSION = 7;
    public static DimensionType HELL_TYPE;

    @Mod.EventHandler
    public void preInit(FMLPreInitializationEvent event) {
        INSTANCE = this;
        HELL_TYPE = DimensionType.register("PixsHell", "_pixshell", HELL_DIMENSION, WorldProviderPixHell.class, false);
        DimensionManager.registerDimension(HELL_DIMENSION, HELL_TYPE);
        ModItems.register();
        ModBlocks.register();
        ModEntities.register();
        com.pixsmod.events.SurvivalRules survivalRules = new com.pixsmod.events.SurvivalRules();
        MinecraftForge.EVENT_BUS.register(survivalRules);
        FMLCommonHandler.instance().bus().register(survivalRules);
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

    @Mod.EventHandler
    public void serverStarting(FMLServerStartingEvent event) {
        if (Boolean.getBoolean("pixsmod.smoketest")) {
            DimensionManager.initDimension(HELL_DIMENSION);
            net.minecraft.world.WorldServer hell = event.getServer().getWorld(HELL_DIMENSION);
            hell.getChunkProvider().provideChunk(0, 0);
            new com.pixsmod.entity.EntityHellDemon(hell).setDead();
            new com.pixsmod.entity.EntityLivingFire(hell).setDead();
            new com.pixsmod.entity.EntityMetalMan(hell).setDead();
            new com.pixsmod.entity.EntityPearler(hell).setDead();
            new com.pixsmod.entity.EntityPrizeSlime(hell).setDead();
            new com.pixsmod.entity.EntityRedFish(hell).setDead();
            new com.pixsmod.entity.EntityBrownFish(hell).setDead();
            new com.pixsmod.entity.EntityArrowStalker(hell).setDead();
            new com.pixsmod.entity.EntityLimitedSkeleton(hell).setDead();
        }
    }
}
