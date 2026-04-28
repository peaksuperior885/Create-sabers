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

public class DoubleZincSaberRedItem extends SwordItem {

    public DoubleZincSaberRedItem() {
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
    public boolean hurtEnemy(ItemStack itemstack, LivingEntity entity, LivingEntity sourceentity) {
        boolean retval = super.hurtEnemy(itemstack, entity, sourceentity);
        // Updated obfuscated method calls to official names
        ZinclightsabereffectProcedure.execute(
                entity.level(),
                entity.getX(),
                entity.getY(),
                entity.getZ(),
                entity
        );
        return retval;
    }

    @Override
    public InteractionResultHolder<ItemStack> use(Level world, Player entity, InteractionHand hand) {
        InteractionResultHolder<ItemStack> ar = super.use(world, entity, hand);
        DoubleZincSabersSwitchProcedure.execute(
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

        // Official Screen mappings for 1.20.1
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

    @Override
    @OnlyIn(Dist.CLIENT)
    public void initializeClient(Consumer<IClientItemExtensions> consumer) {
        // Essential for Create Mod compatibility
        consumer.accept(SimpleCustomRenderer.create(this, new Saber2DoubleItemRenderer()));
    }
}