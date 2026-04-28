package net.createsabers.item;

import java.util.List;
import net.createsabers.procedures.SabersSwitchProcedure;
import net.minecraft.client.gui.screens.Screen;
import net.minecraft.network.chat.Component;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.InteractionResultHolder;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.SwordItem;
import net.minecraft.world.item.Tier;
import net.minecraft.world.item.TooltipFlag;
import net.minecraft.world.item.crafting.Ingredient;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.LevelAccessor;

public class BrassSaberPurpleOffItem extends SwordItem {

    public BrassSaberPurpleOffItem() {
        super(new Tier() {

            @Override
            public int getUses() {
                return 450;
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
                return Ingredient.of();
            }
        }, 3, -2.0F, new Item.Properties());
    }

    @Override
    public InteractionResultHolder<ItemStack> use(Level world, Player player, InteractionHand hand) {
        InteractionResultHolder<ItemStack> result = super.use(world, player, hand);

        SabersSwitchProcedure.execute(
                (LevelAccessor) world,
                player.getX(),
                player.getY(),
                player.getZ(),
                (Entity) player,
                result.getObject()
        );

        return result;
    }

    @Override
    public void appendHoverText(ItemStack stack, Level world, List<Component> tooltip, TooltipFlag flag) {

        if (Screen.hasShiftDown()) {
            tooltip.add(Component.literal("§8Hold [§7Shift§8] for Summary"));
            tooltip.add(Component.literal("§8Hold [§fCtrl§8] for Controls"));
            tooltip.add(Component.literal(" "));
            tooltip.add(Component.literal("§7R-Click while Sneaking"));
            tooltip.add(Component.literal(" §dSwitch §5the Saber §dMode"));

        } else if (Screen.hasControlDown()) {
            tooltip.add(Component.literal("§8Hold [§fShift§8] for Summary"));
            tooltip.add(Component.literal("§8Hold [§7Ctrl§8] for Controls"));
            tooltip.add(Component.literal(" "));
            tooltip.add(Component.literal(
                    "§eWhen §6a mob is §ehit §6with this weapon, it receives the §cBrass Nausea§6 effect and bursts into §eflames"
            ));

        } else {
            tooltip.add(Component.literal("§8Hold [§7Shift§8] for Summary"));
            tooltip.add(Component.literal("§8Hold [§7Ctrl§8] for Controls"));
        }

        super.appendHoverText(stack, world, tooltip, flag);
    }
}