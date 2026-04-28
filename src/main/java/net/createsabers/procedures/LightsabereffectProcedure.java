package net.createsabers.procedures;

import net.createsabers.network.CreateSabersModVariables;

import net.minecraft.core.BlockPos;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.sounds.SoundEvent;
import net.minecraft.sounds.SoundSource;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.LevelAccessor;

import net.minecraftforge.registries.ForgeRegistries;

public class LightsabereffectProcedure {

    private static final String[] SWING_SOUNDS = {
            "create_sabers:swing1",
            "create_sabers:swing2",
            "create_sabers:swing3"
    };

    public static void execute(LevelAccessor world, double x, double y, double z, Entity entity) {
        if (entity == null) return;

        if (entity instanceof Player player) {
            player.resetAttackStrengthTicker();
        }

        if (!CreateSabersModVariables.MapVariables.get(world).sabersound) return;

        playRandomSwingSound(world, x, y, z);
    }

    private static void playRandomSwingSound(LevelAccessor world, double x, double y, double z) {
        if (!(world instanceof Level level)) return;

        // pick random swing
        String soundPath = SWING_SOUNDS[(int) (Math.random() * SWING_SOUNDS.length)];

        SoundEvent sound = ForgeRegistries.SOUND_EVENTS.getValue(new ResourceLocation(soundPath));
        if (sound == null) return;

        boolean server = !level.isClientSide();

        if (server) {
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