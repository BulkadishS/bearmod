package net.bulkadishs.bearmod.item;

import net.bulkadishs.bearmod.BearMod;
import net.bulkadishs.bearmod.entity.ModEntities;
import net.bulkadishs.bearmod.sound.BearSoundRegistry;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.RecordItem;
import net.minecraftforge.common.ForgeSpawnEggItem;
import net.minecraftforge.eventbus.api.IEventBus;
import net.minecraftforge.registries.DeferredRegister;
import net.minecraftforge.registries.ForgeRegistries;
import net.minecraftforge.registries.RegistryObject;

public class ModItems {
    public static final DeferredRegister<Item> ITEMS =
            DeferredRegister.create(ForgeRegistries.ITEMS, BearMod.MOD_ID);


    public static final RegistryObject<Item> DUDU_SPAWN_EGG = ITEMS.register("dudu_spawn_egg",
            () -> new ForgeSpawnEggItem(ModEntities.DUDU, 0xdba68c, 0x4a241f,
                    new Item.Properties()));

    public static final RegistryObject<Item> BUBU_SPAWN_EGG = ITEMS.register("bubu_spawn_egg",
            () -> new ForgeSpawnEggItem(ModEntities.BUBU, 0xffffff, 0x4a241f,
                    new Item.Properties()));

    public static final RegistryObject<Item> IMBA_MUSIC_DISC = ITEMS.register("imba_music_disc",
            () -> new RecordItem(6, BearSoundRegistry.IMBA, new Item.Properties().stacksTo(1), 2780));


    public static void register(IEventBus eventBus) {
        ITEMS.register(eventBus);
    }
}
