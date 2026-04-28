package net.createsabers.potion;

import net.createsabers.procedures.ScatteredZincOnEffectActiveTickProcedure;
import net.minecraft.world.effect.MobEffect;
import net.minecraft.world.effect.MobEffectCategory;
import net.minecraft.world.entity.LivingEntity;

public class ScatteredZincMobEffect extends MobEffect {

    public ScatteredZincMobEffect() {
        super(MobEffectCategory.HARMFUL, 0xBAA5D1); // -4593215
    }

    @Override
    public String getDescriptionId() {
        return "effect.create_sabers.scattered_zinc";
    }

    @Override
    public void applyEffectTick(LivingEntity entity, int amplifier) {
        ScatteredZincOnEffectActiveTickProcedure.execute(entity);
    }

    @Override
    public boolean isDurationEffectTick(int duration, int amplifier) {
        return true;
    }
}