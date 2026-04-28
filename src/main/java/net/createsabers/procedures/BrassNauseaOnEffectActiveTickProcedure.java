package net.createsabers.procedures;

import net.createsabers.CreateSabersMod;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.level.Level;
import net.minecraft.world.phys.Vec3;

public class BrassNauseaOnEffectActiveTickProcedure {

    public static void execute(Level level, Entity entity) {
        if (entity == null) return;

        // --- Random sideways motion (stagger effect) ---
        if (Math.random() >= 0.7) {
            double rand = Math.random();

            if (rand >= 0.75) {
                entity.setDeltaMovement(new Vec3(Math.random() * 0.2, 0, 0));
            } else if (rand >= 0.5) {
                entity.setDeltaMovement(new Vec3(0, 0, Math.random() * 0.2));
            } else if (rand >= 0.25) {
                entity.setDeltaMovement(new Vec3(-Math.random() * 0.2, 0, 0));
            } else {
                entity.setDeltaMovement(new Vec3(0, 0, -Math.random() * 0.2));
            }
        }

        // --- Random rotation "nausea" effect ---
        if (Math.random() >= 0.6) {
            double rand = Math.random();

            float yaw = entity.getYRot();
            float pitch = entity.getXRot();

            if (rand >= 0.75) {
                applyRotation(entity, yaw + 1, pitch);
                CreateSabersMod.queueServerWork(2, () ->
                        applyRotation(entity, yaw - 1, pitch)
                );

            } else if (rand >= 0.5) {
                applyRotation(entity, yaw - 1, pitch);
                CreateSabersMod.queueServerWork(2, () ->
                        applyRotation(entity, yaw + 1, pitch)
                );

            } else if (rand >= 0.25) {
                applyRotation(entity, yaw, pitch + 1);
                CreateSabersMod.queueServerWork(2, () ->
                        applyRotation(entity, yaw, pitch - 1)
                );

            } else {
                applyRotation(entity, yaw, pitch - 1);
                CreateSabersMod.queueServerWork(2, () ->
                        applyRotation(entity, yaw, pitch + 1)
                );
            }
        }
    }

    private static void applyRotation(Entity entity, float yaw, float pitch) {
        entity.setYRot(yaw);
        entity.setXRot(pitch);

        entity.setYBodyRot(yaw);
        entity.setYHeadRot(yaw);

        entity.yRotO = yaw;
        entity.xRotO = pitch;

        if (entity instanceof LivingEntity living) {
            living.yBodyRotO = yaw;
            living.yHeadRotO = yaw;
        }
    }
}