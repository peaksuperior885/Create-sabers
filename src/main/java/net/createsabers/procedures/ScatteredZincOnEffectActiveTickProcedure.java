package net.createsabers.procedures;

import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.LivingEntity;

public class ScatteredZincOnEffectActiveTickProcedure {

    public static void execute(Entity entity) {
        if (!(entity instanceof LivingEntity living)) return;

        // ~0.8% chance per tick (1 in ~128)
        if (Math.random() < 0.008) {

            float newYaw = living.getYRot() + 180.0F;
            float newPitch = living.getXRot() * -1.0F;

            // Apply rotation
            living.setYRot(newYaw);
            living.setXRot(newPitch);

            living.yRotO = newYaw;
            living.xRotO = newPitch;

            living.yHeadRot = newYaw;
            living.yBodyRot = newYaw;
        }
    }
}