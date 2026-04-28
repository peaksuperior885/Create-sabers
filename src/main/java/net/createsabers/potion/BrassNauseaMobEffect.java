package net.createsabers.potion;

import net.createsabers.procedures.BrassNauseaOnEffectActiveTickProcedure;
import net.minecraft.world.effect.MobEffect;
import net.minecraft.world.effect.MobEffectCategory;
import net.minecraft.world.entity.LivingEntity;

public class BrassNauseaMobEffect extends MobEffect {

    public BrassNauseaMobEffect() {
        super(MobEffectCategory.HARMFUL, 0xD6AACC); // -275352
    }

    @Override
    public String getDescriptionId() {
        return "effect.create_sabers.brass_nausea";
    }

    @Override
    public void applyEffectTick(LivingEntity entity, int amplifier) {
        BrassNauseaOnEffectActiveTickProcedure.execute(
                entity.level(),
                entity
        );
    }

    @Override
    public boolean isDurationEffectTick(int duration, int amplifier) {
        return true;
    }
}