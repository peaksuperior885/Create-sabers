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

import java.util.HashMap;
import java.util.Map;

public class DoubleZincSabersSwitchProcedure {

    private static final Map<Item, Item> TOGGLE_MAP = new HashMap<>();

    static {
        // White
        TOGGLE_MAP.put(CreateSabersModItems.DOUBLE_ZINC_SABER_WHITE_OFF.get(), CreateSabersModItems.DOUBLE_ZINC_SABER_WHITE.get());
        TOGGLE_MAP.put(CreateSabersModItems.DOUBLE_ZINC_SABER_WHITE.get(), CreateSabersModItems.DOUBLE_ZINC_SABER_WHITE_OFF.get());

        // Black
        TOGGLE_MAP.put(CreateSabersModItems.DOUBLE_ZINC_SABER_BLACK_OFF.get(), CreateSabersModItems.DOUBLE_ZINC_SABER_BLACK.get());
        TOGGLE_MAP.put(CreateSabersModItems.DOUBLE_ZINC_SABER_BLACK.get(), CreateSabersModItems.DOUBLE_ZINC_SABER_BLACK_OFF.get());

        // Blue
        TOGGLE_MAP.put(CreateSabersModItems.DOUBLE_ZINC_SABER_BLUE_OFF.get(), CreateSabersModItems.DOUBLE_ZINC_SABER_BLUE.get());
        TOGGLE_MAP.put(CreateSabersModItems.DOUBLE_ZINC_SABER_BLUE.get(), CreateSabersModItems.DOUBLE_ZINC_SABER_BLUE_OFF.get());

        // Lime
        TOGGLE_MAP.put(CreateSabersModItems.DOUBLE_ZINC_SABER_LIME_OFF.get(), CreateSabersModItems.DOUBLE_ZINC_SABER_LIME.get());
        TOGGLE_MAP.put(CreateSabersModItems.DOUBLE_ZINC_SABER_LIME.get(), CreateSabersModItems.DOUBLE_ZINC_SABER_LIME_OFF.get());

        // Orange
        TOGGLE_MAP.put(CreateSabersModItems.DOUBLE_ZINC_SABER_ORANGE_OFF.get(), CreateSabersModItems.DOUBLE_ZINC_SABER_ORANGE.get());
        TOGGLE_MAP.put(CreateSabersModItems.DOUBLE_ZINC_SABER_ORANGE.get(), CreateSabersModItems.DOUBLE_ZINC_SABER_ORANGE_OFF.get());

        // Pink
        TOGGLE_MAP.put(CreateSabersModItems.DOUBLE_ZINC_SABER_PINK_OFF.get(), CreateSabersModItems.DOUBLE_ZINC_SABER_PINK.get());
        TOGGLE_MAP.put(CreateSabersModItems.DOUBLE_ZINC_SABER_PINK.get(), CreateSabersModItems.DOUBLE_ZINC_SABER_PINK_OFF.get());

        // Purple
        TOGGLE_MAP.put(CreateSabersModItems.DOUBLE_ZINC_SABER_PURPLE_OFF.get(), CreateSabersModItems.DOUBLE_ZINC_SABER_PURPLE.get());
        TOGGLE_MAP.put(CreateSabersModItems.DOUBLE_ZINC_SABER_PURPLE.get(), CreateSabersModItems.DOUBLE_ZINC_SABER_PURPLE_OFF.get());

        // Red
        TOGGLE_MAP.put(CreateSabersModItems.DOUBLE_ZINC_SABER_RED_OFF.get(), CreateSabersModItems.DOUBLE_ZINC_SABER_RED.get());
        TOGGLE_MAP.put(CreateSabersModItems.DOUBLE_ZINC_SABER_RED.get(), CreateSabersModItems.DOUBLE_ZINC_SABER_RED_OFF.get());

        // Yellow
        TOGGLE_MAP.put(CreateSabersModItems.DOUBLE_ZINC_SABER_YELLOW_OFF.get(), CreateSabersModItems.DOUBLE_ZINC_SABER_YELLOW.get());
        TOGGLE_MAP.put(CreateSabersModItems.DOUBLE_ZINC_SABER_YELLOW.get(), CreateSabersModItems.DOUBLE_ZINC_SABER_YELLOW_OFF.get());
    }

    public static void execute(LevelAccessor world, double x, double y, double z, Entity entity, ItemStack itemStack) {
        if (!(entity instanceof LivingEntity living)) return;

        // Must be "using" item (right click)
        if (!((LivingEntity) entity).isUsingItem()) return;

        // Play sound
        playToggleSound(world, x, y, z, itemStack);

        // Toggle item
        toggleSaber(living, itemStack);
    }

    private static void playToggleSound(LevelAccessor world, double x, double y, double z, ItemStack stack) {
        if (!CreateSabersModVariables.MapVariables.get(world).sabersound) return;

        boolean isOn = stack.is(ItemTags.create(new ResourceLocation("forge:saberon")));
        String soundName = isOn ? "create_sabers:saber_off" : "create_sabers:saber_on";

        if (world instanceof Level level) {
            SoundEvent sound = ForgeRegistries.SOUND_EVENTS.getValue(new ResourceLocation(soundName));

            if (!level.isClientSide()) {
                level.playSound(null, BlockPos.containing(x, y, z), sound, SoundSource.PLAYERS, 0.1F, 1.1F);
            } else {
                level.playLocalSound(x, y, z, sound, SoundSource.PLAYERS, 0.1F, 1.1F, false);
            }
        }
    }

    private static void toggleSaber(LivingEntity entity, ItemStack originalStack) {
        Item currentItem = originalStack.getItem();

        if (!TOGGLE_MAP.containsKey(currentItem)) return;

        Item newItem = TOGGLE_MAP.get(currentItem);

        ItemStack newStack = new ItemStack(newItem);

        // Copy NBT (keeps enchants, custom data, etc.)
        CompoundTag tag = originalStack.getTag();
        if (tag != null) {
            newStack.setTag(tag.copy());
        }

        // Determine which hand
        InteractionHand hand = entity.getMainHandItem().getItem() == currentItem
                ? InteractionHand.MAIN_HAND
                : InteractionHand.OFF_HAND;

        entity.setItemInHand(hand, newStack);

        // Apply cooldown
        if (entity instanceof Player player) {
            player.getCooldowns().addCooldown(newItem, 30);
        }
    }
}