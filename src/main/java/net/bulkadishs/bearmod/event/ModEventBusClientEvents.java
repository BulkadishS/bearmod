package net.bulkadishs.bearmod.event;

import net.bulkadishs.bearmod.BearMod;
import net.bulkadishs.bearmod.entity.client.BearModel;
import net.bulkadishs.bearmod.entity.client.ModModelLayers;
import net.minecraftforge.api.distmarker.Dist;
import net.minecraftforge.client.event.EntityRenderersEvent;
import net.minecraftforge.eventbus.api.SubscribeEvent;
import net.minecraftforge.fml.common.Mod;

@Mod.EventBusSubscriber(modid = BearMod.MOD_ID, bus = Mod.EventBusSubscriber.Bus.MOD, value = Dist.CLIENT)
public class ModEventBusClientEvents {
    @SubscribeEvent
    public static void registerLayer(EntityRenderersEvent.RegisterLayerDefinitions event) {
        event.registerLayerDefinition(ModModelLayers.DUDU_LAYER, BearModel::createBodyLayer);
        event.registerLayerDefinition(ModModelLayers.BUBU_LAYER, BearModel::createBodyLayer);
    }
}
