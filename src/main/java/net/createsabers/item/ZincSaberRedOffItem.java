package net.createsabers.item;

import net.createsabers.procedures.ZincSabersSwitchProcedure;
import net.minecraft.client.gui.screens.Screen;
import net.minecraft.network.chat.Component;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.InteractionResultHolder;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.*;
import net.minecraft.world.item.crafting.Ingredient;
import net.minecraft.world.level.Level;

import java.util.List;

public class ZincSaberRedOffItem extends SwordItem {

    public ZincSaberRedOffItem() {
        super(new Tier() {
            @Override
            public int getUses() {
                return 250;
            }

            @Override
            public float getSpeed() {
                return 0.0F;
            }

            @Override
            public float getAttackDamageBonus() {
                // Return -2.0F to indicate the reduced damage in the "Off" state
                return -2.0F;
            }

            @Override
            public int getLevel() {
                return 0;
            }

            @Override
            public int getEnchantmentValue() {
                return 14;
            }

            @Override
            public Ingredient getRepairIngredient() {
                // Ingredient.m_151265_() maps to Ingredient.EMPTY
                return Ingredient.EMPTY;
            }
        }, 3, -2.0F, new Item.Properties());
    }

    @Override
    public InteractionResultHolder<ItemStack> use(Level level, Player player, InteractionHand hand) {
        InteractionResultHolder<ItemStack> ar = super.use(level, player, hand);
        ItemStack itemstack = ar.getObject();

        // Modern 1.20.1 accessors for position: getX(), getY(), getZ()
        ZincSabersSwitchProcedure.execute(
                level,
                player.getX(),
                player.getY(),
                player.getZ(),
                player,
                itemstack
        );
        return ar;
    }

    @Override
    public void appendHoverText(ItemStack stack, Level level, List<Component> tooltip, TooltipFlag flag) {
        super.appendHoverText(stack, level, tooltip, flag);

        // Screen logic for 1.20.1: hasControlDown() and hasShiftDown()
        if (Screen.hasControlDown()) {
            tooltip.add(Component.literal("§8Hold [§7Shift§8] for Summary"));
            tooltip.add(Component.literal("§8Hold [§fCtrl§8] for Controls"));
            tooltip.add(Component.literal(" "));
            tooltip.add(Component.literal("§7R-Click while Sneaking"));
            tooltip.add(Component.literal(" §dSwitch §5the Saber §dMode"));
        } else if (Screen.hasShiftDown()) {
            tooltip.add(Component.literal("§8Hold [§fShift§8] for Summary"));
            tooltip.add(Component.literal("§8Hold [§7Ctrl§8] for Controls"));
            tooltip.add(Component.literal(" "));
            tooltip.add(Component.literal("§eWhen §6a mob is §ehit §6with this weapon, it receives the §cScattered Zinc§6 effect and bursts into §eflames"));
        } else {
            tooltip.add(Component.literal("§8Hold [§7Shift§8] for Summary"));
            tooltip.add(Component.literal("§8Hold [§7Ctrl§8] for Controls"));
        }
    }
}