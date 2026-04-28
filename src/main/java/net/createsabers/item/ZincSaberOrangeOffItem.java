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

public class ZincSaberOrangeOffItem extends SwordItem {

    public ZincSaberOrangeOffItem() {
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
                return -2.0F; // Represents the damage nerf while deactivated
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
                // Ingredient.m_151265_() is Ingredient.EMPTY
                return Ingredient.EMPTY;
            }
        }, 3, -2.0F, new Item.Properties());
    }

    @Override
    public InteractionResultHolder<ItemStack> use(Level world, Player entity, InteractionHand hand) {
        InteractionResultHolder<ItemStack> ar = super.use(world, entity, hand);

        // Modern 1.20.1 accessors for position: getX(), getY(), getZ()
        ZincSabersSwitchProcedure.execute(
                world,
                entity.getX(),
                entity.getY(),
                entity.getZ(),
                entity,
                ar.getObject()
        );
        return ar;
    }

    @Override
    public void appendHoverText(ItemStack itemstack, Level world, List<Component> list, TooltipFlag flag) {
        super.appendHoverText(itemstack, world, list, flag);

        // Map m_96637_ (Ctrl) and m_96638_ (Shift) to human-readable methods
        if (Screen.hasControlDown()) {
            list.add(Component.literal("§8Hold [§7Shift§8] for Summary"));
            list.add(Component.literal("§8Hold [§fCtrl§8] for Controls"));
            list.add(Component.literal(" "));
            list.add(Component.literal("§7R-Click while Sneaking"));
            list.add(Component.literal(" §dSwitch §5the Saber §dMode"));
        } else if (Screen.hasShiftDown()) {
            list.add(Component.literal("§8Hold [§fShift§8] for Summary"));
            list.add(Component.literal("§8Hold [§7Ctrl§8] for Controls"));
            list.add(Component.literal(" "));
            list.add(Component.literal("§eWhen §6a mob is §ehit §6with this weapon, it receives the §cScattered Zinc§6 effect and bursts into §eflames"));
        } else {
            list.add(Component.literal("§8Hold [§7Shift§8] for Summary"));
            list.add(Component.literal("§8Hold [§7Ctrl§8] for Controls"));
        }
    }
}