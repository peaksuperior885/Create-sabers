package net.createsabers.item;

import net.createsabers.procedures.CopperSabersSwitchProcedure;
import net.minecraft.client.gui.screens.Screen;
import net.minecraft.network.chat.Component;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.InteractionResultHolder;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.*;
import net.minecraft.world.item.crafting.Ingredient;
import net.minecraft.world.level.Level;

import java.util.List;

public class CopperSaberWhiteOffItem extends SwordItem {

    public CopperSaberWhiteOffItem() {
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
                // Returns -2.0F to reflect the unpowered state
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
        InteractionResultHolder<ItemStack> ar = super.use(level, player, hand);

        // Updated position accessors: getX(), getY(), getZ()
        CopperSabersSwitchProcedure.execute(
                level,
                player.getX(),
                player.getY(),
                player.getZ(),
                player,
                ar.getObject()
        );
        return ar;
    }

    @Override
    public void appendHoverText(ItemStack stack, Level level, List<Component> tooltip, TooltipFlag flag) {
        super.appendHoverText(stack, level, tooltip, flag);

        // Screen mapping: m_96637_ (Ctrl), m_96639_ (Alt)
        if (Screen.hasControlDown()) {
            tooltip.add(Component.literal("§8Hold [§fCtrl§8] for Controls"));
            tooltip.add(Component.literal(" "));
            tooltip.add(Component.literal("§7R-Click while Sneaking"));
            tooltip.add(Component.literal(" §dSwitch §5the Saber §dMode"));
        } else if (Screen.hasAltDown()) {
            tooltip.add(Component.literal("§8Hold [§7Ctrl§8] for Controls"));
            tooltip.add(Component.literal(" "));
            tooltip.add(Component.literal("§2Who's §aScorpionem§2?"));
        } else {
            tooltip.add(Component.literal("§8Hold [§7Ctrl§8] for Controls"));
        }
    }
}