package com.pixsmod.client;
import com.pixsmod.entity.EntityLivingFire;
import net.minecraft.client.model.ModelBiped;
import net.minecraft.client.renderer.entity.RenderBiped;
import net.minecraft.client.renderer.entity.RenderManager;
import net.minecraft.util.ResourceLocation;
public class RenderLivingFire extends RenderBiped<EntityLivingFire> {
 private static final ResourceLocation TEXTURE=new ResourceLocation("pixsmod:textures/entity/living_fire.png");
 public RenderLivingFire(RenderManager manager){super(manager,new ModelBiped(),0.5F);}
 @Override protected ResourceLocation getEntityTexture(EntityLivingFire entity){return TEXTURE;}
}
