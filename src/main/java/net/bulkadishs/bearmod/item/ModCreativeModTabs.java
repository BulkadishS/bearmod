package net.bulkadishs.bearmod.item;

import net.bulkadishs.bearmod.BearMod;
import net.minecraft.core.registries.Registries;
import net.minecraft.network.chat.Component;
import net.minecraft.world.item.CreativeModeTab;
import net.minecraft.world.item.ItemStack;
import net.minecraftforge.eventbus.api.IEventBus;
import net.minecraftforge.registries.DeferredRegister;
import net.minecraftforge.registries.RegistryObject;

public class ModCreativeModTabs {
    public static final DeferredRegister<CreativeModeTab> CREATIVE_MOD_TABS =
            DeferredRegister.create(Registries.CREATIVE_MODE_TAB, BearMod.MOD_ID);

    public static final RegistryObject<CreativeModeTab> BEARMOD_TAB = CREATIVE_MOD_TABS.register("bubu_dudu",
            () -> CreativeModeTab.builder()
                    .icon(() -> new ItemStack(ModItems.DUDU_SPAWN_EGG.get()))
                    .title(Component.translatable("creativetab.bearmod_tab"))
                    .displayItems(((pParameters, pOutput) -> {
                        // FUTURE
                        // ADDING ITEMS IN CREATIVE MOD TAB
                        pOutput.accept(ModItems.DUDU_SPAWN_EGG.get());
                        pOutput.accept(ModItems.BUBU_SPAWN_EGG.get());
                        pOutput.accept(ModItems.IMBA_MUSIC_DISC.get());
                    }))
                    .build());

    public static void register(IEventBus eventBus) {
        CREATIVE_MOD_TABS.register(eventBus);
    }
}
