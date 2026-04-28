package net.createsabers.init;

import net.minecraft.resources.ResourceLocation;
import net.minecraft.sounds.SoundEvent;
import net.minecraftforge.registries.DeferredRegister;
import net.minecraftforge.registries.ForgeRegistries;
import net.minecraftforge.registries.RegistryObject;

public class CreateSabersModSounds {
    public static final DeferredRegister<SoundEvent> REGISTRY =
            DeferredRegister.create(ForgeRegistries.SOUND_EVENTS, "create_sabers");

    // SoundEvent.createVariableRangeEvent is the de-obfuscated name for m_262824_
    public static final RegistryObject<SoundEvent> SABER_ON = REGISTRY.register("saber_on",
            () -> SoundEvent.createVariableRangeEvent(new ResourceLocation("create_sabers", "saber_on")));

    public static final RegistryObject<SoundEvent> SABER_OFF = REGISTRY.register("saber_off",
            () -> SoundEvent.createVariableRangeEvent(new ResourceLocation("create_sabers", "saber_off")));

    public static final RegistryObject<SoundEvent> SWING1 = REGISTRY.register("swing1",
            () -> SoundEvent.createVariableRangeEvent(new ResourceLocation("create_sabers", "swing1")));

    public static final RegistryObject<SoundEvent> SWING2 = REGISTRY.register("swing2",
            () -> SoundEvent.createVariableRangeEvent(new ResourceLocation("create_sabers", "swing2")));

    public static final RegistryObject<SoundEvent> SWING3 = REGISTRY.register("swing3",
            () -> SoundEvent.createVariableRangeEvent(new ResourceLocation("create_sabers", "swing3")));
}