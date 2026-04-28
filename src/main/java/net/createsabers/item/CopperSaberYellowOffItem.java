package net.createsabers.item;

import net.createsabers.procedures.CopperSabersSwitchProcedure;
import net.minecraft.client.gui.screens.Screen;
import net.minecraft.network.chat.Component;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.InteractionResultHolder;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.SwordItem;
import net.minecraft.world.item.Tier;
import net.minecraft.world.item.TooltipFlag;
import net.minecraft.world.item.crafting.Ingredient;
import net.minecraft.world.level.Level;

import java.util.List;

public class CopperSaberYellowOffItem extends SwordItem {
    public CopperSaberYellowOffItem() {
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
                return Ingredient.EMPTY; // m_151265_ is empty
            }
        }, 3, -2.0F, new Item.Properties());
    }

    @Override
    public InteractionResultHolder<ItemStack> use(Level world, Player entity, InteractionHand hand) {
        InteractionResultHolder<ItemStack> ar = super.use(world, entity, hand);
        // Using standard getX/Y/Z and getObject() for the result holder
        CopperSabersSwitchProcedure.execute(world, entity.getX(), entity.getY(), entity.getZ(), entity, ar.getObject());
        return ar;
    }

    @Override
    public void appendHoverText(ItemStack itemstack, Level world, List<Component> list, TooltipFlag flag) {
        super.appendHoverText(itemstack, world, list, flag);

        if (Screen.hasControlDown()) {
            list.add(Component.literal("§8Hold [§fCtrl§8] for Controls"));
            list.add(Component.literal(" "));
            list.add(Component.literal("§7R-Click while Sneaking"));
            list.add(Component.literal(" §dSwitch §5the Saber §dMode"));
        } else if (Screen.hasAltDown()) {
            list.add(Component.literal("§8Hold [§7Ctrl§8] for Controls"));
            list.add(Component.literal(" "));
            list.add(Component.literal("§2Who's §aScorpionem§2?"));
        } else {
            list.add(Component.literal("§8Hold [§7Ctrl§8] for Controls"));
        }
    }
}