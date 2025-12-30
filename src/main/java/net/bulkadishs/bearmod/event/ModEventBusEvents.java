package net.bulkadishs.bearmod.event;

import net.bulkadishs.bearmod.BearMod;
import net.bulkadishs.bearmod.entity.ModEntities;
import net.bulkadishs.bearmod.entity.custom.BubuEntity;
import net.bulkadishs.bearmod.entity.custom.DuduEntity;
import net.minecraftforge.api.distmarker.Dist;
import net.minecraftforge.event.entity.EntityAttributeCreationEvent;
import net.minecraftforge.eventbus.api.SubscribeEvent;
import net.minecraftforge.fml.common.Mod;

@Mod.EventBusSubscriber(modid = BearMod.MOD_ID, bus = Mod.EventBusSubscriber.Bus.MOD)
public class ModEventBusEvents {
    @SubscribeEvent
    public static void registerAttributes(EntityAttributeCreationEvent event) {
        event.put(ModEntities.DUDU.get(), DuduEntity.createAttributes().build());
        event.put(ModEntities.BUBU.get(), BubuEntity.createAttributes().build());
    }
}
