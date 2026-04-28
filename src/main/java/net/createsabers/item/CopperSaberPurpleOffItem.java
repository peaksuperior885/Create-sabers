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

public class CopperSaberPurpleOffItem extends SwordItem {

    public CopperSaberPurpleOffItem() {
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
    public InteractionResultHolder<ItemStack> use(Level world, Player entity, InteractionHand hand) {
        // use() replaces m_7203_
        InteractionResultHolder<ItemStack> ar = super.use(world, entity, hand);

        // ar.getObject() replaces m_19095_()
        // entity.getX() replaces m_20185_(), etc.
        CopperSabersSwitchProcedure.execute(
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
        // appendHoverText() replaces m_7373_
        super.appendHoverText(itemstack, world, list, flag);

        // hasControlDown() replaces m_96637_
        if (Screen.hasControlDown()) {
            list.add(Component.literal("§8Hold [§fCtrl§8] for Controls"));
            list.add(Component.literal(" "));
            list.add(Component.literal("§7R-Click while Sneaking"));
            list.add(Component.literal(" §dSwitch §5the Saber §dMode"));
        }
        // hasAltDown() replaces m_96639_
        else if (Screen.hasAltDown()) {
            list.add(Component.literal("§8Hold [§7Ctrl§8] for Controls"));
            list.add(Component.literal(" "));
            list.add(Component.literal("§2Who's §aScorpionem§2?"));
        } else {
            list.add(Component.literal("§8Hold [§7Ctrl§8] for Controls"));
        }
    }
}