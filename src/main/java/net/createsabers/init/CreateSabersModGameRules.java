package net.createsabers.init;

import net.minecraft.world.level.GameRules;
import net.minecraftforge.fml.common.Mod;

@Mod.EventBusSubscriber(bus = Mod.EventBusSubscriber.Bus.MOD)
public class CreateSabersModGameRules {

    /* * GameRules.register replaces m_46189_
     * GameRules.BooleanValue.create replaces m_46250_
     */
    public static final GameRules.Key<GameRules.BooleanValue> SABER_SOUND =
            GameRules.register("saberSound", GameRules.Category.MISC, GameRules.BooleanValue.create(true));
}