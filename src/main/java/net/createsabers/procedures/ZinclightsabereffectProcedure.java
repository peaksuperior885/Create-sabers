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

import java.util.concurrent.ThreadLocalRandom;

public class ZinclightsabereffectProcedure {

    public static void execute(LevelAccessor world, double x, double y, double z, Entity entity) {
        if (!(entity instanceof LivingEntity living)) return;

        // Small knockback / stun-like tick effect
        entity.push(0, 0.5, 0);

        // Apply effect (server-side only)
        if (!living.level().isClientSide()) {
            living.addEffect(new MobEffectInstance(
                    CreateSabersModMobEffects.SCATTERED_ZINC.get(),
                    200,
                    1
            ));
        }

        if (!CreateSabersModVariables.MapVariables.get(world).sabersound) return;
        if (!(world instanceof Level level)) return;

        // 3-way random sound selection (FIXED so it's actually fair)
        int roll = ThreadLocalRandom.current().nextInt(3);

        String soundId = switch (roll) {
            case 0 -> "create_sabers:swing1";
            case 1 -> "create_sabers:swing2";
            default -> "create_sabers:swing3";
        };

        SoundEvent sound = ForgeRegistries.SOUND_EVENTS.getValue(new ResourceLocation(soundId));
        if (sound == null) return;

        if (!level.isClientSide()) {
            level.playSound(null, BlockPos.containing(x, y, z),
                    sound, SoundSource.PLAYERS, 0.3F, 1.1F);
        } else {
            level.playLocalSound(x, y, z,
                    sound, SoundSource.PLAYERS, 0.3F, 1.1F, false);
        }
    }
}