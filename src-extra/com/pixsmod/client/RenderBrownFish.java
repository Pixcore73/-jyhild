package com.pixsmod.client;
import com.pixsmod.entity.EntityBrownFish;
import net.minecraft.client.renderer.entity.RenderSilverfish;
import net.minecraft.client.renderer.entity.RenderManager;
import net.minecraft.util.ResourceLocation;
public class RenderBrownFish extends RenderSilverfish {
 private static final ResourceLocation TEXTURE=new ResourceLocation("pixsmod:textures/entity/brown_fish.png");
 public RenderBrownFish(RenderManager manager){super(manager);}
 @Override protected ResourceLocation getEntityTexture(net.minecraft.entity.monster.EntitySilverfish entity){return TEXTURE;}
}
