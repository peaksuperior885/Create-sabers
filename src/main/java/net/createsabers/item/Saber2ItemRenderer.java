package net.createsabers.item;

import com.mojang.blaze3d.vertex.PoseStack;
import com.mojang.math.Axis;
import dev.engine_room.flywheel.lib.model.baked.PartialModel;
import net.createmod.catnip.animation.AnimationTickHolder;
import net.createsabers.CreateSabersMod;
import com.simibubi.create.foundation.item.render.CustomRenderedItemModel;
import com.simibubi.create.foundation.item.render.CustomRenderedItemModelRenderer;
import com.simibubi.create.foundation.item.render.PartialItemModelRenderer;
import net.minecraft.client.renderer.MultiBufferSource;
import net.minecraft.world.item.ItemDisplayContext;
import net.minecraft.world.item.ItemStack;

public class Saber2ItemRenderer extends CustomRenderedItemModelRenderer {

    protected static final PartialModel GEAR2 = PartialModel.of(CreateSabersMod.asResource("rotation/sabers/gear2"));

    @Override
    protected void render(ItemStack stack, CustomRenderedItemModel model, PartialItemModelRenderer renderer, ItemDisplayContext transformType, PoseStack ms, MultiBufferSource buffer, int light, int overlay) {
        // Render the base hilt/saber model
        renderer.render(model.getOriginalModel(), light);

        float xOffset = -0.0625F;

        // Calculate smooth rotation based on render time
        float time = AnimationTickHolder.getRenderTime();
        float angle = (time * 25.0F) % 360;

        ms.pushPose(); // Isolate transformations

        // Translate to pivot, rotate on Y axis, translate back
        ms.translate(-xOffset, 0.0F, 0.0F);
        ms.mulPose(Axis.YP.rotationDegrees(angle));
        ms.translate(xOffset, 0.0F, 0.0F);

        // Render the spinning gear partial model
        renderer.render(GEAR2.get(), light);

        ms.popPose(); // Restore PoseStack state
    }
}