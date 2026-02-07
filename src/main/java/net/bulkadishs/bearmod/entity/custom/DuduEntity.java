package net.bulkadishs.bearmod.entity.custom;

import net.bulkadishs.bearmod.entity.ModEntities;
import net.bulkadishs.bearmod.sound.BearSoundRegistry;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.sounds.SoundEvent;
import net.minecraft.world.damagesource.DamageSource;
import net.minecraft.world.entity.AgeableMob;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.TamableAnimal;
import net.minecraft.world.entity.ai.goal.*;
import net.minecraft.world.entity.animal.Animal;
import net.minecraft.world.level.Level;
import org.jetbrains.annotations.Nullable;

public class DuduEntity extends BearEntity {
    // constructor (own)
    public DuduEntity(EntityType<? extends TamableAnimal> pEntitytype, Level pLevel) {
        super(pEntitytype, pLevel);
    }

    @Override
    @Nullable
    public AgeableMob getBreedOffspring(ServerLevel pLevel, AgeableMob pOtherParent) {
        if (pOtherParent instanceof BubuEntity) {
            if (pLevel.random.nextBoolean()) {
                return ModEntities.BUBU.get().create(pLevel);
            } else {
                return ModEntities.DUDU.get().create(pLevel);
            }
        }
        return null;
    }

    @Override
    protected boolean canMateWith(Animal other) {
        return other instanceof BubuEntity;
    }

    @Override
    protected @Nullable SoundEvent getAmbientSound() {
        return BearSoundRegistry.DUDU_IDLE.get();
    }

    @Override
    protected @Nullable SoundEvent getHurtSound(DamageSource p_21239_) {
        return BearSoundRegistry.DUDU_HURT.get();
    }

    @Override
    protected @Nullable SoundEvent getDeathSound() {
        return BearSoundRegistry.DUDU_DEATH.get();
    }
}
