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
import net.minecraft.world.entity.*;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.*;

import net.minecraftforge.registries.ForgeRegistries;

public class DoubleCopperSabersSwitchProcedure {

    public static void execute(LevelAccessor world, double x, double y, double z, Entity entity, ItemStack itemStack) {
        if (!(entity instanceof LivingEntity living)) return;

        double cooldown = 30;

        // Only run if entity is "using" (right-clicking)
        if (!entity.isShiftKeyDown()) return;

        // 🔊 Play sound
        if (CreateSabersModVariables.MapVariables.get(world).sabersound) {
            boolean isOn = itemStack.is(ItemTags.create(new ResourceLocation("forge:saberon")));
            playSound(world, x, y, z, isOn ? "create_sabers:saber_off" : "create_sabers:saber_on");
        }

        // 🔁 Handle toggle
        toggleSaber(living, itemStack, InteractionHand.MAIN_HAND, cooldown);
        toggleSaber(living, itemStack, InteractionHand.OFF_HAND, cooldown);
    }

    private static void playSound(LevelAccessor world, double x, double y, double z, String soundId) {
        if (!(world instanceof Level level)) return;

        SoundEvent sound = ForgeRegistries.SOUND_EVENTS.getValue(new ResourceLocation(soundId));

        if (!level.isClientSide()) {
            level.playSound(null, BlockPos.containing(x, y, z), sound, SoundSource.PLAYERS, 0.1F, 1.1F);
        } else {
            level.playLocalSound(x, y, z, sound, SoundSource.PLAYERS, 0.1F, 1.1F, false);
        }
    }

    private static void toggleSaber(LivingEntity entity, ItemStack originalStack, InteractionHand hand, double cooldown) {
        ItemStack current = entity.getItemInHand(hand);

        // Only toggle if this is the same item
        if (current.getItem() != originalStack.getItem()) return;

        ItemStack newStack = getToggledVersion(current);

        if (newStack == null) return;

        // Copy NBT data
        CompoundTag tag = current.getTag();
        if (tag != null) {
            newStack.setTag(tag.copy());
        }

        // Replace item
        entity.setItemInHand(hand, newStack);

        // Sync inventory if player
        if (entity instanceof Player player) {
            player.getInventory().setChanged();
            player.getCooldowns().addCooldown(newStack.getItem(), (int) cooldown);
        }
    }

    private static ItemStack getToggledVersion(ItemStack stack) {

        // WHITE
        if (stack.is(CreateSabersModItems.DOUBLE_COPPER_SABER_WHITE.get()))
            return new ItemStack(CreateSabersModItems.DOUBLE_COPPER_SABER_WHITE_OFF.get());

        if (stack.is(CreateSabersModItems.DOUBLE_COPPER_SABER_WHITE_OFF.get()))
            return new ItemStack(CreateSabersModItems.DOUBLE_COPPER_SABER_WHITE.get());

        // BLACK
        if (stack.is(CreateSabersModItems.DOUBLE_COPPER_SABER_BLACK.get()))
            return new ItemStack(CreateSabersModItems.DOUBLE_COPPER_SABER_BLACK_OFF.get());

        if (stack.is(CreateSabersModItems.DOUBLE_COPPER_SABER_BLACK_OFF.get()))
            return new ItemStack(CreateSabersModItems.DOUBLE_COPPER_SABER_BLACK.get());

        // BLUE
        if (stack.is(CreateSabersModItems.DOUBLE_COPPER_SABER_BLUE.get()))
            return new ItemStack(CreateSabersModItems.DOUBLE_COPPER_SABER_BLUE_OFF.get());

        if (stack.is(CreateSabersModItems.DOUBLE_COPPER_SABER_BLUE_OFF.get()))
            return new ItemStack(CreateSabersModItems.DOUBLE_COPPER_SABER_BLUE.get());

        // (repeat pattern for other colors...)

        return null;
    }
}