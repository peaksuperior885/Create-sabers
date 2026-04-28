package net.createsabers.procedures;

import net.createsabers.init.CreateSabersModItems;
import net.createsabers.network.CreateSabersModVariables;
import net.minecraft.core.BlockPos;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.sounds.SoundEvent;
import net.minecraft.sounds.SoundSource;
import net.minecraft.tags.ItemTags;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.LevelAccessor;
import net.minecraftforge.registries.ForgeRegistries;

import java.util.Map;

public class SabersSwitchProcedure {

    private record SaberPair(Item on, Item off) {}

    private static final Map<Item, SaberPair> SABERS = Map.ofEntries(
            Map.entry(CreateSabersModItems.BRASS_SABER_WHITE.get(),
                    new SaberPair(CreateSabersModItems.BRASS_SABER_WHITE.get(),
                            CreateSabersModItems.BRASS_SABER_WHITE_OFF.get())),

            Map.entry(CreateSabersModItems.BRASS_SABER_RED.get(),
                    new SaberPair(CreateSabersModItems.BRASS_SABER_RED.get(),
                            CreateSabersModItems.BRASS_SABER_RED_OFF.get())),

            Map.entry(CreateSabersModItems.BRASS_SABER_BLACK.get(),
                    new SaberPair(CreateSabersModItems.BRASS_SABER_BLACK.get(),
                            CreateSabersModItems.BRASS_SABER_BLACK_OFF.get())),

            Map.entry(CreateSabersModItems.BRASS_SABER_BLUE.get(),
                    new SaberPair(CreateSabersModItems.BRASS_SABER_BLUE.get(),
                            CreateSabersModItems.BRASS_SABER_BLUE_OFF.get())),

            Map.entry(CreateSabersModItems.BRASS_SABER_LIME.get(),
                    new SaberPair(CreateSabersModItems.BRASS_SABER_LIME.get(),
                            CreateSabersModItems.BRASS_SABER_LIME_OFF.get())),

            Map.entry(CreateSabersModItems.BRASS_SABER_ORANGE.get(),
                    new SaberPair(CreateSabersModItems.BRASS_SABER_ORANGE.get(),
                            CreateSabersModItems.BRASS_SABER_ORANGE_OFF.get())),

            Map.entry(CreateSabersModItems.BRASS_SABER_PINK.get(),
                    new SaberPair(CreateSabersModItems.BRASS_SABER_PINK.get(),
                            CreateSabersModItems.BRASS_SABER_PINK_OFF.get())),

            Map.entry(CreateSabersModItems.BRASS_SABER_PURPLE.get(),
                    new SaberPair(CreateSabersModItems.BRASS_SABER_PURPLE.get(),
                            CreateSabersModItems.BRASS_SABER_PURPLE_OFF.get())),

            Map.entry(CreateSabersModItems.BRASS_SABER_YELLOW.get(),
                    new SaberPair(CreateSabersModItems.BRASS_SABER_YELLOW.get(),
                            CreateSabersModItems.BRASS_SABER_YELLOW_OFF.get())),

            Map.entry(CreateSabersModItems.BRASS_SABER_GALAXY.get(),
                    new SaberPair(CreateSabersModItems.BRASS_SABER_GALAXY.get(),
                            CreateSabersModItems.BRASS_SABER_GALAXY_OFF.get()))
    );

    public static void execute(LevelAccessor world, double x, double y, double z, Entity entity, ItemStack stack) {
        if (!(entity instanceof LivingEntity living)) return;

        Item currentItem = stack.getItem();
        SaberPair pair = SABERS.get(currentItem);
        if (pair == null) return;

        boolean isOnState = currentItem == pair.on;

        boolean soundEnabled = CreateSabersModVariables.MapVariables.get(world).sabersound;

        if (soundEnabled && world instanceof Level level) {
            SoundEvent sound = ForgeRegistries.SOUND_EVENTS.getValue(
                    new ResourceLocation("create_sabers:" + (isOnState ? "saber_off" : "saber_on"))
            );

            if (sound != null) {
                if (!level.isClientSide()) {
                    level.playSound(null, BlockPos.containing(x, y, z), sound,
                            SoundSource.PLAYERS, 0.1F, 1.1F);
                } else {
                    level.playLocalSound(x, y, z, sound,
                            SoundSource.PLAYERS, 0.1F, 1.1F, false);
                }
            }
        }

        ItemStack newStack = new ItemStack(isOnState ? pair.off : pair.on);
        newStack.setCount(1);

        InteractionHand hand = living.getMainHandItem() == stack
                ? InteractionHand.MAIN_HAND
                : InteractionHand.OFF_HAND;

        living.setItemInHand(hand, newStack);

        if (entity instanceof Player player) {
            player.getCooldowns().addCooldown(newStack.getItem(), 30);
        }
    }
}