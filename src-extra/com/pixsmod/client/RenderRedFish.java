package com.pixsmod.client;
import com.pixsmod.entity.EntityRedFish;
import net.minecraft.client.renderer.entity.RenderSilverfish;
import net.minecraft.client.renderer.entity.RenderManager;
import net.minecraft.util.ResourceLocation;
public class RenderRedFish extends RenderSilverfish {
 private static final ResourceLocation TEXTURE=new ResourceLocation("pixsmod:textures/entity/red_fish.png");
 public RenderRedFish(RenderManager manager){super(manager);}
 @Override protected ResourceLocation getEntityTexture(net.minecraft.entity.monster.EntitySilverfish entity){return TEXTURE;}
}
