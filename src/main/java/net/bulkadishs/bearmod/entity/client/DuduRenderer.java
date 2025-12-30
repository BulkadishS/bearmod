package net.bulkadishs.bearmod.entity.client;

import com.mojang.blaze3d.vertex.PoseStack;
import net.bulkadishs.bearmod.BearMod;
import net.bulkadishs.bearmod.entity.custom.DuduEntity;
import net.minecraft.client.renderer.MultiBufferSource;
import net.minecraft.client.renderer.entity.EntityRendererProvider;
import net.minecraft.client.renderer.entity.MobRenderer;
import net.minecraft.resources.ResourceLocation;

public class DuduRenderer extends MobRenderer<DuduEntity, BearModel<DuduEntity>> {
    public DuduRenderer(EntityRendererProvider.Context pContext) {
        super(pContext, new BearModel<>(pContext.bakeLayer(ModModelLayers.DUDU_LAYER)), 0.5f);
    }

    @Override
    public ResourceLocation getTextureLocation(DuduEntity p_114482_) {
        return new ResourceLocation(BearMod.MOD_ID, "textures/entity/dudu.png");
    }

    @Override
    public void render(DuduEntity p_115455_, float p_115456_, float p_115457_, PoseStack p_115458_,
                       MultiBufferSource p_115459_, int p_115460_) {
        if(p_115455_.isBaby()) {
            p_115458_.scale(0.5f, 0.5f, 0.5f);
        }

        super.render(p_115455_, p_115456_, p_115457_, p_115458_, p_115459_, p_115460_);
    }
}
