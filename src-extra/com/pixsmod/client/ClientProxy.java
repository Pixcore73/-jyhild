package com.pixsmod.client;

import com.pixsmod.entity.EntityLimitedSkeleton;
import net.minecraft.client.renderer.entity.RenderSkeleton;
import net.minecraftforge.fml.client.registry.RenderingRegistry;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;

@SideOnly(Side.CLIENT)
public final class ClientProxy {
    private ClientProxy() { }
    public static void registerRenderers() {
        RenderingRegistry.registerEntityRenderingHandler(EntityLimitedSkeleton.class, RenderSkeleton::new);
    }
}
