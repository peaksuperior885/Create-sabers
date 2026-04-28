package net.createsabers.procedures;

import net.createsabers.init.CreateSabersModItems;
import net.createsabers.network.CreateSabersModVariables;

import net.minecraft.core.BlockPos;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.sounds.SoundEvent;
import net.minecraft.sounds.SoundSource;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.LevelAccessor;

import net.minecraftforge.registries.ForgeRegistries;

public class CopperSabersSwitchProcedure {

    public static void execute(LevelAccessor world, double x, double y, double z, Entity entity, ItemStack itemstack) {
        if (!(entity instanceof LivingEntity living)) return;

        // Only works while sneaking
        if (!entity.isShiftKeyDown()) return;

        boolean playSound = CreateSabersModVariables.MapVariables.get(world).sabersound;

        // Play sound
        if (playSound && world instanceof Level level) {
            boolean isOn = isSaberOn(itemstack.getItem());

            SoundEvent sound = ForgeRegistries.SOUND_EVENTS.getValue(
                    new ResourceLocation(isOn ? "create_sabers:saber_off" : "create_sabers:saber_on")
            );

            if (!level.isClientSide()) {
                level.playSound(null, BlockPos.containing(x, y, z), sound, SoundSource.PLAYERS, 0.1F, 1.1F);
            } else {
                level.playLocalSound(x, y, z, sound, SoundSource.PLAYERS, 0.1F, 1.1F, false);
            }
        }

        // Toggle item
        Item toggled = getToggled(itemstack.getItem());
        if (toggled == null) return;

        ItemStack newStack = new ItemStack(toggled);

        // Copy NBT
        if (itemstack.hasTag()) {
            newStack.setTag(itemstack.getTag().copy());
        }

        // Replace in correct hand
        if (itemstack == living.getMainHandItem()) {
            living.setItemInHand(InteractionHand.MAIN_HAND, newStack);
        } else if (itemstack == living.getOffhandItem()) {
            living.setItemInHand(InteractionHand.OFF_HAND, newStack);
        }

        // Apply cooldown
        if (living instanceof Player player) {
            player.getCooldowns().addCooldown(toggled, 30);
        }
    }

    // --- Helper Methods ---

    private static boolean isSaberOn(Item item) {
        return item == CreateSabersModItems.COPPER_SABER_WHITE.get()
                || item == CreateSabersModItems.COPPER_SABER_BLACK.get()
                || item == CreateSabersModItems.COPPER_SABER_BLUE.get()
                || item == CreateSabersModItems.COPPER_SABER_LIME.get()
                || item == CreateSabersModItems.COPPER_SABER_ORANGE.get()
                || item == CreateSabersModItems.COPPER_SABER_PINK.get()
                || item == CreateSabersModItems.COPPER_SABER_PURPLE.get()
                || item == CreateSabersModItems.COPPER_SABER_RED.get()
                || item == CreateSabersModItems.COPPER_SABER_YELLOW.get();
    }

    private static Item getToggled(Item item) {

        // WHITE
        if (item == CreateSabersModItems.COPPER_SABER_WHITE.get())
            return CreateSabersModItems.COPPER_SABER_WHITE_OFF.get();
        if (item == CreateSabersModItems.COPPER_SABER_WHITE_OFF.get())
            return CreateSabersModItems.COPPER_SABER_WHITE.get();

        // BLACK
        if (item == CreateSabersModItems.COPPER_SABER_BLACK.get())
            return CreateSabersModItems.COPPER_SABER_BLACK_OFF.get();
        if (item == CreateSabersModItems.COPPER_SABER_BLACK_OFF.get())
            return CreateSabersModItems.COPPER_SABER_BLACK.get();

        // BLUE
        if (item == CreateSabersModItems.COPPER_SABER_BLUE.get())
            return CreateSabersModItems.COPPER_SABER_BLUE_OFF.get();
        if (item == CreateSabersModItems.COPPER_SABER_BLUE_OFF.get())
            return CreateSabersModItems.COPPER_SABER_BLUE.get();

        // LIME
        if (item == CreateSabersModItems.COPPER_SABER_LIME.get())
            return CreateSabersModItems.COPPER_SABER_LIME_OFF.get();
        if (item == CreateSabersModItems.COPPER_SABER_LIME_OFF.get())
            return CreateSabersModItems.COPPER_SABER_LIME.get();

        // ORANGE
        if (item == CreateSabersModItems.COPPER_SABER_ORANGE.get())
            return CreateSabersModItems.COPPER_SABER_ORANGE_OFF.get();
        if (item == CreateSabersModItems.COPPER_SABER_ORANGE_OFF.get())
            return CreateSabersModItems.COPPER_SABER_ORANGE.get();

        // PINK
        if (item == CreateSabersModItems.COPPER_SABER_PINK.get())
            return CreateSabersModItems.COPPER_SABER_PINK_OFF.get();
        if (item == CreateSabersModItems.COPPER_SABER_PINK_OFF.get())
            return CreateSabersModItems.COPPER_SABER_PINK.get();

        // PURPLE
        if (item == CreateSabersModItems.COPPER_SABER_PURPLE.get())
            return CreateSabersModItems.COPPER_SABER_PURPLE_OFF.get();
        if (item == CreateSabersModItems.COPPER_SABER_PURPLE_OFF.get())
            return CreateSabersModItems.COPPER_SABER_PURPLE.get();

        // RED
        if (item == CreateSabersModItems.COPPER_SABER_RED.get())
            return CreateSabersModItems.COPPER_SABER_RED_OFF.get();
        if (item == CreateSabersModItems.COPPER_SABER_RED_OFF.get())
            return CreateSabersModItems.COPPER_SABER_RED.get();

        // YELLOW
        if (item == CreateSabersModItems.COPPER_SABER_YELLOW.get())
            return CreateSabersModItems.COPPER_SABER_YELLOW_OFF.get();
        if (item == CreateSabersModItems.COPPER_SABER_YELLOW_OFF.get())
            return CreateSabersModItems.COPPER_SABER_YELLOW.get();

        return null;
    }
}