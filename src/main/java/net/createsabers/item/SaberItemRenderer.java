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

public class SaberItemRenderer extends CustomRenderedItemModelRenderer {

    protected static final PartialModel GEAR = PartialModel.of(CreateSabersMod.asResource("rotation/sabers/gear"));

    @Override
    protected void render(ItemStack stack, CustomRenderedItemModel model, PartialItemModelRenderer renderer, ItemDisplayContext transformType, PoseStack ms, MultiBufferSource buffer, int light, int overlay) {
        // Render the primary saber hilt model
        renderer.render(model.getOriginalModel(), light);

        float xOffset = -0.0625F;

        // Calculate smooth rotation angle using render time
        float time = AnimationTickHolder.getRenderTime();
        float angle = (time * 25.0F) % 360;

        ms.pushPose(); // Isolate these transformations from the rest of the world

        // Translate to pivot point, rotate on Y axis, then translate back
        ms.translate(-xOffset, 0.0F, 0.0F);
        ms.mulPose(Axis.YP.rotationDegrees(angle));
        ms.translate(xOffset, 0.0F, 0.0F);

        // Render the spinning gear component
        renderer.render(GEAR.get(), light);

        ms.popPose(); // Revert transformations
    }
}