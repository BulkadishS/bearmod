package net.bulkadishs.bearmod;

import com.mojang.logging.LogUtils;
import net.bulkadishs.bearmod.entity.ModEntities;
import net.bulkadishs.bearmod.entity.client.BubuRenderer;
import net.bulkadishs.bearmod.entity.client.DuduRenderer;
import net.bulkadishs.bearmod.item.ModCreativeModTabs;
import net.bulkadishs.bearmod.item.ModItems;
import net.bulkadishs.bearmod.sound.BearSoundRegistry;
import net.minecraft.client.renderer.entity.EntityRenderers;
import net.minecraft.world.item.CreativeModeTabs;
import net.minecraftforge.api.distmarker.Dist;
import net.minecraftforge.common.MinecraftForge;
import net.minecraftforge.event.BuildCreativeModeTabContentsEvent;
import net.minecraftforge.event.server.ServerStartingEvent;
import net.minecraftforge.eventbus.api.IEventBus;
import net.minecraftforge.eventbus.api.SubscribeEvent;
import net.minecraftforge.fml.common.Mod;
import net.minecraftforge.fml.event.lifecycle.FMLClientSetupEvent;
import net.minecraftforge.fml.event.lifecycle.FMLCommonSetupEvent;
import net.minecraftforge.fml.javafmlmod.FMLJavaModLoadingContext;

import org.slf4j.Logger;

@Mod(BearMod.MOD_ID)
public class BearMod
{
    // Define mod id in a common place for everything to reference
    public static final String MOD_ID = "bearmod";
    // Directly reference a slf4j logger
    private static final Logger LOGGER = LogUtils.getLogger();


    public BearMod(FMLJavaModLoadingContext context)
    {
        IEventBus modEventBus = context.getModEventBus();
        ModCreativeModTabs.register(modEventBus);
        ModEntities.register(modEventBus);
        BearSoundRegistry.register(modEventBus);
        ModItems.register(modEventBus);


        modEventBus.addListener(this::commonSetup);
        MinecraftForge.EVENT_BUS.register(this);

    }

    private void commonSetup(final FMLCommonSetupEvent event)
    {

    }


    // You can use SubscribeEvent and let the Event Bus discover methods to call
    @SubscribeEvent
    public void onServerStarting(ServerStartingEvent event)
    {
        // Do something when the server starts
        LOGGER.info("bearmod starting...");
    }

    // You can use EventBusSubscriber to automatically register all static methods in the class annotated with @SubscribeEvent
    @Mod.EventBusSubscriber(modid = MOD_ID, bus = Mod.EventBusSubscriber.Bus.MOD, value = Dist.CLIENT)
    public static class ClientModEvents
    {
        @SubscribeEvent
        public static void onClientSetup(FMLClientSetupEvent event) {
            EntityRenderers.register(ModEntities.DUDU.get(), DuduRenderer::new);
            EntityRenderers.register(ModEntities.BUBU.get(), BubuRenderer::new);
        }
    }
}
