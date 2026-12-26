package com.pixsmod.client;
import com.pixsmod.entity.EntityMetalMan;
import net.minecraft.client.model.ModelBiped;
import net.minecraft.client.renderer.entity.RenderBiped;
import net.minecraft.client.renderer.entity.RenderManager;
import net.minecraft.util.ResourceLocation;
public class RenderMetalMan extends RenderBiped<EntityMetalMan> {
 private static final ResourceLocation[] TEXTURES={
  new ResourceLocation("pixsmod:textures/entity/metal_man_iron.png"),
  new ResourceLocation("pixsmod:textures/entity/metal_man_copper.png"),
  new ResourceLocation("pixsmod:textures/entity/metal_man_gold.png"),
  new ResourceLocation("pixsmod:textures/entity/metal_man_silver.png"),
  new ResourceLocation("pixsmod:textures/entity/metal_man_lead.png")};
 public RenderMetalMan(RenderManager manager){super(manager,new ModelBiped(0.0F),0.65F);}
 @Override protected ResourceLocation getEntityTexture(EntityMetalMan entity){return TEXTURES[Math.max(0,Math.min(4,entity.getMetalType()))];}
}
