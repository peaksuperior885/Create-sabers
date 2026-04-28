package net.createsabers.procedures;

import javax.annotation.Nullable;
import net.createsabers.init.CreateSabersModGameRules;
import net.createsabers.network.CreateSabersModVariables;
import net.minecraft.world.level.LevelAccessor;
import net.minecraft.world.level.Level;
import net.minecraftforge.event.TickEvent;
import net.minecraftforge.eventbus.api.Event;
import net.minecraftforge.eventbus.api.SubscribeEvent;
import net.minecraftforge.fml.common.Mod.EventBusSubscriber;

@EventBusSubscriber
public class SabersoundprocProcedure {

    @SubscribeEvent
    public static void onWorldTick(TickEvent.LevelTickEvent event) {
        if (event.phase == TickEvent.Phase.END) {
            execute(event, event.level);
        }
    }

    public static void execute(LevelAccessor world) {
        execute(null, world);
    }

    private static void execute(@Nullable Event event, LevelAccessor world) {
        // Safety check to ensure we are working with a Level that has GameRules
        if (world instanceof Level level) {
            /* * m_6106_() -> getLevelData() (In LevelAccessor/Level)
             * m_5470_() -> getGameRules()
             * m_46207_() -> getBoolean()
             */
            boolean isSoundEnabled = level.getGameRules().getBoolean(CreateSabersModGameRules.SABER_SOUND);

            if (isSoundEnabled) {
                CreateSabersModVariables.MapVariables.get(world).sabersound = true;
                CreateSabersModVariables.MapVariables.get(world).syncData(world);
            } else {
                CreateSabersModVariables.MapVariables.get(world).sabersound = false;
                CreateSabersModVariables.MapVariables.get(world).syncData(world);
            }
        }
    }
}