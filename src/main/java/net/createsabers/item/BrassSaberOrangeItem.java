package net.createsabers.item;

import com.simibubi.create.foundation.item.render.SimpleCustomRenderer;
import java.util.List;
import java.util.function.Consumer;
import net.createsabers.procedures.BrasslightsabereffectProcedure;
import net.createsabers.procedures.SabersSwitchProcedure;
import net.minecraft.client.gui.screens.Screen;
import net.minecraft.network.chat.Component;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.InteractionResultHolder;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.SwordItem;
import net.minecraft.world.item.Tier;
import net.minecraft.world.item.TooltipFlag;
import net.minecraft.world.item.crafting.Ingredient;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.LevelAccessor;
import net.minecraftforge.api.distmarker.Dist;
import net.minecraftforge.api.distmarker.OnlyIn;
import net.minecraftforge.client.extensions.common.IClientItemExtensions;

public class BrassSaberOrangeItem extends SwordItem {

    public BrassSaberOrangeItem() {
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
                return 3.0F;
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
        }, 3, -2.4F, new Item.Properties());
    }

    @Override
    public boolean hurtEnemy(ItemStack stack, LivingEntity target, LivingEntity attacker) {
        boolean result = super.hurtEnemy(stack, target, attacker);

        LevelAccessor level = target.level();

        BrasslightsabereffectProcedure.execute(
                level,
                target.getX(),
                target.getY(),
                target.getZ(),
                target
        );

        return result;
    }

    @Override
    public InteractionResultHolder<ItemStack> use(Level level, Player player, InteractionHand hand) {
        InteractionResultHolder<ItemStack> result = super.use(level, player, hand);

        ItemStack stack = result.getObject();

        SabersSwitchProcedure.execute(
                level,
                player.getX(),
                player.getY(),
                player.getZ(),
                player,
                stack
        );

        return result;
    }

    @Override
    public void appendHoverText(ItemStack stack, Level level, List<Component> tooltip, TooltipFlag flag) {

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
            tooltip.add(Component.literal("§eWhen §6a mob is §ehit §6with this weapon, it receives the §cBrass Nausea§6 effect and bursts into §eflames"));

        } else {
            tooltip.add(Component.literal("§8Hold [§7Shift§8] for Summary"));
            tooltip.add(Component.literal("§8Hold [§7Ctrl§8] for Controls"));
        }

        super.appendHoverText(stack, level, tooltip, flag);
    }

    @OnlyIn(Dist.CLIENT)
    @Override
    public void initializeClient(Consumer<IClientItemExtensions> consumer) {
        consumer.accept(
                SimpleCustomRenderer.create((Item) this, new SaberItemRenderer())
        );
    }
}