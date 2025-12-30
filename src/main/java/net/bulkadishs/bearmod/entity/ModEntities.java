package net.bulkadishs.bearmod.entity;


import net.bulkadishs.bearmod.BearMod;
import net.bulkadishs.bearmod.entity.custom.BubuEntity;
import net.bulkadishs.bearmod.entity.custom.DuduEntity;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.MobCategory;
import net.minecraftforge.eventbus.api.IEventBus;
import net.minecraftforge.registries.DeferredRegister;
import net.minecraftforge.registries.ForgeRegistries;
import net.minecraftforge.registries.RegistryObject;

public class ModEntities {
    public static final DeferredRegister<EntityType<?>> ENTITY_TYPES =
            DeferredRegister.create(ForgeRegistries.ENTITY_TYPES, BearMod.MOD_ID);

    public static final RegistryObject<EntityType<DuduEntity>> DUDU =
            ENTITY_TYPES.register("dudu", () -> EntityType.Builder.of(DuduEntity::new, MobCategory.CREATURE)
                    .sized(0.9f, 1.4f).build("dudu"));

    public static final RegistryObject<EntityType<BubuEntity>> BUBU =
            ENTITY_TYPES.register("bubu", () -> EntityType.Builder.of(BubuEntity::new, MobCategory.CREATURE)
                    .sized(0.9f, 1.4f).build("bubu"));


    public static void register(IEventBus eventBus) {
        ENTITY_TYPES.register(eventBus);
    }
}
