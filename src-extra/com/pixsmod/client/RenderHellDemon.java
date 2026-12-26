package com.pixsmod.client;
import com.pixsmod.entity.EntityHellDemon;
import net.minecraft.client.model.ModelBiped;
import net.minecraft.client.renderer.entity.RenderBiped;
import net.minecraft.client.renderer.entity.RenderManager;
import net.minecraft.util.ResourceLocation;
public class RenderHellDemon extends RenderBiped<EntityHellDemon> {
 private static final ResourceLocation TEXTURE=new ResourceLocation("pixsmod:textures/entity/hell_demon.png");
 public RenderHellDemon(RenderManager manager){super(manager,new ModelBiped(),0.45F);}
 @Override protected ResourceLocation getEntityTexture(EntityHellDemon entity){return TEXTURE;}
}
