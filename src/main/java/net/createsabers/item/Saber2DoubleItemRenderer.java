package net.createsabers.item;

import com.mojang.blaze3d.vertex.PoseStack;
import com.mojang.math.Axis;
import com.simibubi.create.foundation.item.render.CustomRenderedItemModel;
import com.simibubi.create.foundation.item.render.CustomRenderedItemModelRenderer;
import com.simibubi.create.foundation.item.render.PartialItemModelRenderer;
import dev.engine_room.flywheel.lib.model.baked.PartialModel;
import net.createmod.catnip.animation.AnimationTickHolder;
import net.createsabers.CreateSabersMod;
import net.minecraft.client.renderer.MultiBufferSource;
import net.minecraft.world.item.ItemDisplayContext;
import net.minecraft.world.item.ItemStack;

public class Saber2DoubleItemRenderer extends CustomRenderedItemModelRenderer {

    protected static final PartialModel DOUBLEGEAR2 = PartialModel.of(CreateSabersMod.asResource("rotation/sabers/doublegear2"));
    @Override
    protected void render(ItemStack stack, CustomRenderedItemModel model, PartialItemModelRenderer renderer, ItemDisplayContext transformType, PoseStack ms, MultiBufferSource buffer, int light, int overlay) {
        // Render the base saber handle/model
        renderer.render(model.getOriginalModel(), light);

        float xOffset = -0.0625F;
        float time = AnimationTickHolder.getRenderTime();

        // Calculate rotation: 25.0F is the speed multiplier from your original code
        float angle = (time * 25.0F) % 360;

        ms.pushPose();

        // Translate to pivot point, rotate, and translate back
        ms.translate(-xOffset, 0.0F, 0.0F);
        ms.mulPose(Axis.YP.rotationDegrees(angle));
        ms.translate(xOffset, 0.0F, 0.0F);

        // Render the spinning gear partial model
        renderer.render(DOUBLEGEAR2.get(), light);

        ms.popPose();
    }
}