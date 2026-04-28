package net.createsabers.init;

import net.minecraft.core.registries.Registries;
import net.minecraft.network.chat.Component;
import net.minecraft.world.item.CreativeModeTab;
import net.minecraft.world.item.ItemStack;
import net.minecraftforge.registries.DeferredRegister;
import net.minecraftforge.registries.RegistryObject;

public class CreateSabersModTabs {

    public static final DeferredRegister<CreativeModeTab> REGISTRY =
            DeferredRegister.create(Registries.CREATIVE_MODE_TAB, "create_sabers");

    public static final RegistryObject<CreativeModeTab> CREATE_SABERS =
            REGISTRY.register("create_sabers", () ->
                    CreativeModeTab.builder()
                            .title(Component.translatable("item_group.create_sabers.create_sabers"))

                            // pick a real existing item as icon
                            .icon(() -> new ItemStack(CreateSabersModItems.BRASS_SABER_WHITE.get()))

                            .displayItems((parameters, output) -> {

                                // BRASS SABERS
                                output.accept(CreateSabersModItems.BRASS_SABER_WHITE.get());
                                output.accept(CreateSabersModItems.BRASS_SABER_BLACK.get());
                                output.accept(CreateSabersModItems.BRASS_SABER_BLUE.get());
                                output.accept(CreateSabersModItems.BRASS_SABER_LIME.get());
                                output.accept(CreateSabersModItems.BRASS_SABER_YELLOW.get());
                                output.accept(CreateSabersModItems.BRASS_SABER_ORANGE.get());
                                output.accept(CreateSabersModItems.BRASS_SABER_RED.get());
                                output.accept(CreateSabersModItems.BRASS_SABER_PINK.get());
                                output.accept(CreateSabersModItems.BRASS_SABER_PURPLE.get());

                                // ZINC SABERS
                                output.accept(CreateSabersModItems.ZINC_SABER_WHITE.get());
                                output.accept(CreateSabersModItems.ZINC_SABER_BLACK.get());
                                output.accept(CreateSabersModItems.ZINC_SABER_BLUE.get());
                                output.accept(CreateSabersModItems.ZINC_SABER_LIME.get());
                                output.accept(CreateSabersModItems.ZINC_SABER_YELLOW.get());
                                output.accept(CreateSabersModItems.ZINC_SABER_ORANGE.get());
                                output.accept(CreateSabersModItems.ZINC_SABER_RED.get());
                                output.accept(CreateSabersModItems.ZINC_SABER_PINK.get());
                                output.accept(CreateSabersModItems.ZINC_SABER_PURPLE.get());

                                // COPPER SABERS
                                output.accept(CreateSabersModItems.COPPER_SABER_WHITE.get());
                                output.accept(CreateSabersModItems.COPPER_SABER_BLACK.get());
                                output.accept(CreateSabersModItems.COPPER_SABER_BLUE.get());
                                output.accept(CreateSabersModItems.COPPER_SABER_LIME.get());
                                output.accept(CreateSabersModItems.COPPER_SABER_YELLOW.get());
                                output.accept(CreateSabersModItems.COPPER_SABER_ORANGE.get());
                                output.accept(CreateSabersModItems.COPPER_SABER_RED.get());
                                output.accept(CreateSabersModItems.COPPER_SABER_PINK.get());
                                output.accept(CreateSabersModItems.COPPER_SABER_PURPLE.get());

                                // DOUBLE BRASS
                                output.accept(CreateSabersModItems.DOUBLE_BRASS_SABER_WHITE.get());
                                output.accept(CreateSabersModItems.DOUBLE_BRASS_SABER_BLACK.get());
                                output.accept(CreateSabersModItems.DOUBLE_BRASS_SABER_BLUE.get());
                                output.accept(CreateSabersModItems.DOUBLE_BRASS_SABER_LIME.get());
                                output.accept(CreateSabersModItems.DOUBLE_BRASS_SABER_YELLOW.get());
                                output.accept(CreateSabersModItems.DOUBLE_BRASS_SABER_ORANGE.get());
                                output.accept(CreateSabersModItems.DOUBLE_BRASS_SABER_RED.get());
                                output.accept(CreateSabersModItems.DOUBLE_BRASS_SABER_PINK.get());
                                output.accept(CreateSabersModItems.DOUBLE_BRASS_SABER_PURPLE.get());

                                // DOUBLE ZINC
                                output.accept(CreateSabersModItems.DOUBLE_ZINC_SABER_WHITE.get());
                                output.accept(CreateSabersModItems.DOUBLE_ZINC_SABER_BLACK.get());
                                output.accept(CreateSabersModItems.DOUBLE_ZINC_SABER_BLUE.get());
                                output.accept(CreateSabersModItems.DOUBLE_ZINC_SABER_LIME.get());
                                output.accept(CreateSabersModItems.DOUBLE_ZINC_SABER_YELLOW.get());
                                output.accept(CreateSabersModItems.DOUBLE_ZINC_SABER_ORANGE.get());
                                output.accept(CreateSabersModItems.DOUBLE_ZINC_SABER_RED.get());
                                output.accept(CreateSabersModItems.DOUBLE_ZINC_SABER_PINK.get());
                                output.accept(CreateSabersModItems.DOUBLE_ZINC_SABER_PURPLE.get());

                                // DOUBLE COPPER
                                output.accept(CreateSabersModItems.DOUBLE_COPPER_SABER_WHITE.get());
                                output.accept(CreateSabersModItems.DOUBLE_COPPER_SABER_BLACK.get());
                                output.accept(CreateSabersModItems.DOUBLE_COPPER_SABER_BLUE.get());
                                output.accept(CreateSabersModItems.DOUBLE_COPPER_SABER_LIME.get());
                                output.accept(CreateSabersModItems.DOUBLE_COPPER_SABER_YELLOW.get());
                                output.accept(CreateSabersModItems.DOUBLE_COPPER_SABER_ORANGE.get());
                                output.accept(CreateSabersModItems.DOUBLE_COPPER_SABER_RED.get());
                                output.accept(CreateSabersModItems.DOUBLE_COPPER_SABER_PINK.get());
                                output.accept(CreateSabersModItems.DOUBLE_COPPER_SABER_PURPLE.get());

                                // OFF VARIANTS (optional grouping)
                                output.accept(CreateSabersModItems.BRASS_SABER_GALAXY.get());
                                output.accept(CreateSabersModItems.BRASS_SABER_GALAXY_OFF.get());
                            })
                            .build()
            );
}