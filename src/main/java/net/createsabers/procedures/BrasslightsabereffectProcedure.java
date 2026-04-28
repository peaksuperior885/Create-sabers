package net.createsabers.procedures;

import net.createsabers.init.CreateSabersModMobEffects;
import net.createsabers.network.CreateSabersModVariables;
import net.minecraft.core.BlockPos;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.sounds.SoundEvent;
import net.minecraft.sounds.SoundSource;
import net.minecraft.world.effect.MobEffectInstance;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.LevelAccessor;
import net.minecraftforge.registries.ForgeRegistries;

public class BrasslightsabereffectProcedure {

    public static void execute(LevelAccessor world, double x, double y, double z, Entity entity) {
        if (entity == null) return;

        // Set entity on fire for 5 seconds
        entity.setSecondsOnFire(5);

        // Apply Brass Nausea effect (server-side only)
        if (entity instanceof LivingEntity living && !living.level().isClientSide()) {
            living.addEffect(new MobEffectInstance(
                    CreateSabersModMobEffects.BRASS_NAUSEA.get(),
                    200, // duration (ticks)
                    1    // amplifier
            ));
        }

        // Play swing sounds if enabled
        if (CreateSabersModVariables.MapVariables.get(world).sabersound) {

            double rand = Math.random();
            String soundId;

            if (rand >= 0.67) {
                soundId = "create_sabers:swing1";
            } else if (rand >= 0.33) {
                soundId = "create_sabers:swing2";
            } else {
                soundId = "create_sabers:swing3";
            }

            if (world instanceof Level level) {
                SoundEvent sound = ForgeRegistries.SOUND_EVENTS.getValue(new ResourceLocation(soundId));

                if (sound != null) {
                    if (!level.isClientSide()) {
                        level.playSound(
                                null,
                                BlockPos.containing(x, y, z),
                                sound,
                                SoundSource.PLAYERS,
                                0.3F,
                                1.1F
                        );
                    } else {
                        level.playLocalSound(
                                x, y, z,
                                sound,
                                SoundSource.PLAYERS,
                                0.3F,
                                1.1F,
                                false
                        );
                    }
                }
            }
        }
    }
}