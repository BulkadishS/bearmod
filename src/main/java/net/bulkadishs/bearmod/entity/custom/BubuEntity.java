package net.bulkadishs.bearmod.entity.custom;

import net.bulkadishs.bearmod.entity.ModEntities;
import net.bulkadishs.bearmod.sound.BearSoundRegistry;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.sounds.SoundEvent;
import net.minecraft.world.entity.AgeableMob;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.TamableAnimal;
import net.minecraft.world.entity.animal.Animal;
import net.minecraft.world.level.Level;
import org.jetbrains.annotations.Nullable;

public class BubuEntity extends BearEntity {
    // constructor (own)
    public BubuEntity(EntityType<? extends TamableAnimal> pEntitytype, Level pLevel) {
        super(pEntitytype, pLevel);
    }

    @Override
    protected boolean canMateWith(Animal other) {
        return other instanceof DuduEntity;
    }

    @Override
    @Nullable
    public AgeableMob getBreedOffspring(ServerLevel pLevel, AgeableMob pOtherParent) {
        if (pOtherParent instanceof DuduEntity) {
            if (pLevel.random.nextBoolean()) {
                return ModEntities.BUBU.get().create(pLevel);
            } else {
                return ModEntities.DUDU.get().create(pLevel);
            }
        }
        return null;
    }

    @Override
    protected @Nullable SoundEvent getAmbientSound() {
        return BearSoundRegistry.DUDU_IDLE.get();
    }
}
