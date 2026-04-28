package net.createsabers.item;

import net.createsabers.procedures.CopperSabersSwitchProcedure;
import net.minecraft.client.gui.screens.Screen;
import net.minecraft.network.chat.Component;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.InteractionResultHolder;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.*;
import net.minecraft.world.item.crafting.Ingredient;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.LevelAccessor;

import java.util.List;

public class CopperSaberLimeOffItem extends SwordItem {

    public CopperSaberLimeOffItem() {
        super(new Tier() {

            @Override
            public int getUses() {
                return 131;
            }

            @Override
            public float getSpeed() {
                return 0.0F;
            }

            @Override
            public float getAttackDamageBonus() {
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
                return Ingredient.EMPTY;
            }

        }, 3, -2.0F, new Item.Properties());
    }

    @Override
    public InteractionResultHolder<ItemStack> use(Level level, Player player, InteractionHand hand) {
        InteractionResultHolder<ItemStack> result = super.use(level, player, hand);

        CopperSabersSwitchProcedure.execute(
                (LevelAccessor) level,
                player.getX(),
                player.getY(),
                player.getZ(),
                player,
                result.getObject()
        );

        return result;
    }

    @Override
    public void appendHoverText(ItemStack stack, Level level, List<Component> tooltip, TooltipFlag flag) {

        if (Screen.hasControlDown()) {
            tooltip.add(Component.literal("§8Hold [§fCtrl§8] for Controls"));
            tooltip.add(Component.literal(" "));
            tooltip.add(Component.literal("§7Right-click while sneaking"));
            tooltip.add(Component.literal(" §dSwitch §5the saber §dmode"));
        }
        else if (Screen.hasShiftDown()) {
            tooltip.add(Component.literal("§8Hold [§7Ctrl§8] for Controls"));
            tooltip.add(Component.literal(" "));
            tooltip.add(Component.literal("§2Who's §aScorpionem§2?"));
        }
        else {
            tooltip.add(Component.literal("§8Hold [§7Ctrl§8] for Controls"));
        }

        super.appendHoverText(stack, level, tooltip, flag);
    }
}