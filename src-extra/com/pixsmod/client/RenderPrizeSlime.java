package com.pixsmod.client;
import com.pixsmod.entity.EntityPrizeSlime;
import net.minecraft.client.renderer.entity.RenderSlime;
import net.minecraft.client.renderer.entity.RenderManager;
import net.minecraft.entity.monster.EntitySlime;
import net.minecraft.util.ResourceLocation;
public class RenderPrizeSlime extends RenderSlime {
 private static final ResourceLocation TEXTURE=new ResourceLocation("pixsmod:textures/entity/prize_slime.png");
 public RenderPrizeSlime(RenderManager manager){super(manager);}
 @Override protected ResourceLocation getEntityTexture(EntitySlime entity){return TEXTURE;}
}
