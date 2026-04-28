package net.createsabers.procedures;

import net.createsabers.network.CreateSabersModVariables;
import net.minecraft.core.BlockPos;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.sounds.SoundEvent;
import net.minecraft.sounds.SoundSource;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.LevelAccessor;
import net.minecraftforge.registries.ForgeRegistries;

public class DoubleBrassSabersSwitchProcedure {

    public static void execute(LevelAccessor world, double x, double y, double z, Entity entity, ItemStack itemstack) {
        if (!(entity instanceof LivingEntity living)) return;

        // Only activate when sneaking
        if (!entity.isShiftKeyDown()) return;

        boolean playSound = CreateSabersModVariables.MapVariables.get(world).sabersound;

        // Get item ID
        ResourceLocation currentId = ForgeRegistries.ITEMS.getKey(itemstack.getItem());
        if (currentId == null) return;

        String id = currentId.toString();

        // Determine toggle state
        boolean isOff = id.endsWith("_off");

        // Build new item ID
        String newId = isOff ? id.replace("_off", "") : id + "_off";

        ItemStack newStack = new ItemStack(
                ForgeRegistries.ITEMS.getValue(new ResourceLocation(newId))
        );

        if (newStack.isEmpty()) return;

        // Copy NBT
        CompoundTag tag = itemstack.getTag();
        if (tag != null) {
            newStack.setTag(tag.copy());
        }

        // Determine which hand is being used
        InteractionHand hand = (living.getMainHandItem() == itemstack)
                ? InteractionHand.MAIN_HAND
                : InteractionHand.OFF_HAND;

        // Set item
        living.setItemInHand(hand, newStack);

        // Apply cooldown
        if (living instanceof Player player) {
            player.getCooldowns().addCooldown(newStack.getItem(), 30);
        }

        // Play sound
        if (playSound && world instanceof Level level) {
            String soundId = isOff
                    ? "create_sabers:saber_on"
                    : "create_sabers:saber_off";

            SoundEvent sound = ForgeRegistries.SOUND_EVENTS.getValue(new ResourceLocation(soundId));

            if (sound != null) {
                if (!level.isClientSide()) {
                    level.playSound(null, BlockPos.containing(x, y, z), sound, SoundSource.PLAYERS, 0.1F, 1.1F);
                } else {
                    level.playLocalSound(x, y, z, sound, SoundSource.PLAYERS, 0.1F, 1.1F, false);
                }
            }
        }
    }
}