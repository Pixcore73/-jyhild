package com.pixsmod.client;

import com.pixsmod.entity.*;
import net.minecraftforge.fml.client.registry.RenderingRegistry;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;

@SideOnly(Side.CLIENT)
public final class ClientProxy {
    private ClientProxy() { }
    public static void registerRenderers() {
        RenderingRegistry.registerEntityRenderingHandler(EntityLimitedSkeleton.class, net.minecraft.client.renderer.entity.RenderSkeleton::new);
        RenderingRegistry.registerEntityRenderingHandler(EntityHellDemon.class, RenderHellDemon::new);
        RenderingRegistry.registerEntityRenderingHandler(EntityLivingFire.class, RenderLivingFire::new);
        RenderingRegistry.registerEntityRenderingHandler(EntityMetalMan.class, RenderMetalMan::new);
        RenderingRegistry.registerEntityRenderingHandler(EntityPearler.class, RenderPearler::new);
        RenderingRegistry.registerEntityRenderingHandler(EntityPrizeSlime.class, RenderPrizeSlime::new);
        RenderingRegistry.registerEntityRenderingHandler(EntityRedFish.class, RenderRedFish::new);
        RenderingRegistry.registerEntityRenderingHandler(EntityBrownFish.class, RenderBrownFish::new);
        RenderingRegistry.registerEntityRenderingHandler(EntityArrowStalker.class, RenderArrowStalker::new);
    }
}
