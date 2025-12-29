package net.bulkadishs.bearmod.sound;

import net.bulkadishs.bearmod.BearMod;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.sounds.SoundEvent;
import net.minecraftforge.eventbus.api.IEventBus;
import net.minecraftforge.registries.DeferredRegister;
import net.minecraftforge.registries.ForgeRegistries;
import net.minecraftforge.registries.RegistryObject;

public class BearSoundRegistry {
    public static final DeferredRegister<SoundEvent> BEAR_SOUND_REG = DeferredRegister.create(ForgeRegistries.SOUND_EVENTS, BearMod.MOD_ID);

    public static final RegistryObject<SoundEvent> DUDU_IDLE = createSoundEvent("dudu_idle");
    public static final RegistryObject<SoundEvent> DUDU_HURT = createSoundEvent("dudu_hurt");
    public static final RegistryObject<SoundEvent> DUDU_DEATH = createSoundEvent("dudu_death");

    public static final RegistryObject<SoundEvent> IMBA = createSoundEvent("imba");

    private static RegistryObject<SoundEvent> createSoundEvent(final String bearsound) {
        return BEAR_SOUND_REG.register(bearsound, () -> SoundEvent.createVariableRangeEvent(new ResourceLocation(BearMod.MOD_ID, bearsound)));
    }

    public static void register(IEventBus eventBus) {
        BEAR_SOUND_REG.register(eventBus);
    }
}
