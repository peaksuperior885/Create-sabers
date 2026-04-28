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

public class ZincSabersSwitchProcedure {

    private static final Map<Item, Item> TOGGLE_MAP = new HashMap<>();

    static {
        // WHITE
        TOGGLE_MAP.put(CreateSabersModItems.ZINC_SABER_WHITE_OFF.get(), CreateSabersModItems.ZINC_SABER_WHITE.get());
        TOGGLE_MAP.put(CreateSabersModItems.ZINC_SABER_WHITE.get(), CreateSabersModItems.ZINC_SABER_WHITE_OFF.get());

        // BLACK
        TOGGLE_MAP.put(CreateSabersModItems.ZINC_SABER_BLACK_OFF.get(), CreateSabersModItems.ZINC_SABER_BLACK.get());
        TOGGLE_MAP.put(CreateSabersModItems.ZINC_SABER_BLACK.get(), CreateSabersModItems.ZINC_SABER_BLACK_OFF.get());

        // BLUE
        TOGGLE_MAP.put(CreateSabersModItems.ZINC_SABER_BLUE_OFF.get(), CreateSabersModItems.ZINC_SABER_BLUE.get());
        TOGGLE_MAP.put(CreateSabersModItems.ZINC_SABER_BLUE.get(), CreateSabersModItems.ZINC_SABER_BLUE_OFF.get());

        // LIME
        TOGGLE_MAP.put(CreateSabersModItems.ZINC_SABER_LIME_OFF.get(), CreateSabersModItems.ZINC_SABER_LIME.get());
        TOGGLE_MAP.put(CreateSabersModItems.ZINC_SABER_LIME.get(), CreateSabersModItems.ZINC_SABER_LIME_OFF.get());

        // ORANGE
        TOGGLE_MAP.put(CreateSabersModItems.ZINC_SABER_ORANGE_OFF.get(), CreateSabersModItems.ZINC_SABER_ORANGE.get());
        TOGGLE_MAP.put(CreateSabersModItems.ZINC_SABER_ORANGE.get(), CreateSabersModItems.ZINC_SABER_ORANGE_OFF.get());

        // PINK
        TOGGLE_MAP.put(CreateSabersModItems.ZINC_SABER_PINK_OFF.get(), CreateSabersModItems.ZINC_SABER_PINK.get());
        TOGGLE_MAP.put(CreateSabersModItems.ZINC_SABER_PINK.get(), CreateSabersModItems.ZINC_SABER_PINK_OFF.get());

        // PURPLE
        TOGGLE_MAP.put(CreateSabersModItems.ZINC_SABER_PURPLE_OFF.get(), CreateSabersModItems.ZINC_SABER_PURPLE.get());
        TOGGLE_MAP.put(CreateSabersModItems.ZINC_SABER_PURPLE.get(), CreateSabersModItems.ZINC_SABER_PURPLE_OFF.get());

        // RED
        TOGGLE_MAP.put(CreateSabersModItems.ZINC_SABER_RED_OFF.get(), CreateSabersModItems.ZINC_SABER_RED.get());
        TOGGLE_MAP.put(CreateSabersModItems.ZINC_SABER_RED.get(), CreateSabersModItems.ZINC_SABER_RED_OFF.get());

        // YELLOW
        TOGGLE_MAP.put(CreateSabersModItems.ZINC_SABER_YELLOW_OFF.get(), CreateSabersModItems.ZINC_SABER_YELLOW.get());
        TOGGLE_MAP.put(CreateSabersModItems.ZINC_SABER_YELLOW.get(), CreateSabersModItems.ZINC_SABER_YELLOW_OFF.get());
    }

    public static void execute(LevelAccessor world, double x, double y, double z, Entity entity, ItemStack itemstack) {
        if (entity == null) return;

        LivingEntity living = (LivingEntity) entity;

        // cooldown
        double cooldown = 30;

        // toggle item
        ItemStack newStack = toggleItem(entity, itemstack);
        if (newStack != null) {
            applyHandSwap(entity, newStack);
            syncInventory(entity);
            preserveNBT(entity, itemstack);

            if (entity instanceof Player player) {
                player.getCooldowns().addCooldown(newStack.getItem(), (int) cooldown);
            }
        }

        playSound(world, x, y, z);
    }

    private static ItemStack toggleItem(Entity entity, ItemStack stack) {
        Item result = TOGGLE_MAP.get(stack.getItem());
        if (result == null) return null;
        return new ItemStack(result);
    }

    private static void applyHandSwap(Entity entity, ItemStack newStack) {
        if (!(entity instanceof LivingEntity living)) return;

        InteractionHand hand =
                living.getMainHandItem().equals(newStack) ? InteractionHand.MAIN_HAND : InteractionHand.OFF_HAND;

        living.setItemInHand(hand, newStack);
    }

    private static void syncInventory(Entity entity) {
        if (entity instanceof Player player) {
            player.getInventory().setChanged();
        }
    }

    private static void preserveNBT(Entity entity, ItemStack oldStack) {
        if (!(entity instanceof LivingEntity living)) return;

        CompoundTag tag = oldStack.getTag();
        if (tag != null) {
            living.getMainHandItem().setTag(tag.copy());
            living.getOffhandItem().setTag(tag.copy());
        }
    }

    private static void playSound(LevelAccessor world, double x, double y, double z) {
        if (!(world instanceof Level level)) return;

        if (!CreateSabersModVariables.MapVariables.get(world).sabersound) return;
        if (Math.random() < 0.5) return;

        SoundEvent sound = ForgeRegistries.SOUND_EVENTS.getValue(
                new ResourceLocation("create_sabers:saber_on")
        );

        if (sound == null) return;

        if (level.isClientSide()) {
            level.playLocalSound(x, y, z, sound, SoundSource.PLAYERS, 0.1F, 1.0F, false);
        } else {
            level.playSound(null, BlockPos.containing(x, y, z), sound, SoundSource.PLAYERS, 0.1F, 1.0F);
        }
    }
}