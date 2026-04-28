package net.createsabers.item;

import com.simibubi.create.foundation.item.render.SimpleCustomRenderer;
import net.createsabers.procedures.DoubleZincSabersSwitchProcedure;
import net.createsabers.procedures.ZinclightsabereffectProcedure;
import net.minecraft.client.gui.screens.Screen;
import net.minecraft.network.chat.Component;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.InteractionResultHolder;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.*;
import net.minecraft.world.item.crafting.Ingredient;
import net.minecraft.world.level.Level;
import net.minecraftforge.api.distmarker.Dist;
import net.minecraftforge.api.distmarker.OnlyIn;
import net.minecraftforge.client.extensions.common.IClientItemExtensions;

import java.util.List;
import java.util.function.Consumer;

public class DoubleZincSaberOrangeItem extends SwordItem {

    public DoubleZincSaberOrangeItem() {
        super(new Tier() {
            @Override
            public int getUses() {
                return 250; // Zinc tier durability
            }

            @Override
            public float getSpeed() {
                return 0.0F;
            }

            @Override
            public float getAttackDamageBonus() {
                return 2.0F;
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
        }, 3, -2.2F, new Item.Properties());
    }

    @Override
    public boolean hurtEnemy(ItemStack stack, LivingEntity target, LivingEntity attacker) {
        boolean result = super.hurtEnemy(stack, target, attacker);

        // Official mappings: level(), getX(), getY(), getZ()
        ZinclightsabereffectProcedure.execute(
                target.level(),
                target.getX(),
                target.getY(),
                target.getZ(),
                target
        );
        return result;
    }

    @Override
    public InteractionResultHolder<ItemStack> use(Level level, Player player, InteractionHand hand) {
        InteractionResultHolder<ItemStack> ar = super.use(level, player, hand);
        ItemStack itemstack = ar.getObject();

        DoubleZincSabersSwitchProcedure.execute(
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

        // Screen key checks updated to official 1.20.1 mappings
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

    @Override
    @OnlyIn(Dist.CLIENT)
    public void initializeClient(Consumer<IClientItemExtensions> consumer) {
        // Essential hook for Create Mod compatibility with custom item rendering
        consumer.accept(SimpleCustomRenderer.create(this, new Saber2DoubleItemRenderer()));
    }
}