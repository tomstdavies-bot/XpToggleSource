package xptweak.mixin;

import com.mojang.blaze3d.vertex.PoseStack;
import net.minecraft.client.renderer.SubmitNodeCollector;
import net.minecraft.client.renderer.entity.ItemEntityRenderer;
import net.minecraft.client.renderer.entity.state.ItemEntityRenderState;
import net.minecraft.client.renderer.state.CameraRenderState;
import net.minecraft.world.entity.item.ItemEntity;
import net.minecraft.world.item.Items;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
import xptweak.BottleFlag;

@Mixin(ItemEntityRenderer.class)
public class ItemRendererMixin {
    // Change this number to make dropped bottles bigger or smaller
    private static final float SCALE = 2.0F;

    @Inject(method = "extractRenderState(Lnet/minecraft/world/entity/item/ItemEntity;Lnet/minecraft/client/renderer/entity/state/ItemEntityRenderState;F)V", at = @At("TAIL"))
    private void xptweak$mark(ItemEntity entity, ItemEntityRenderState state, float tick, CallbackInfo ci) {
        ((BottleFlag) state).xptweak$setBottle(entity.getItem().is(Items.EXPERIENCE_BOTTLE));
    }

    @Inject(method = "submit(Lnet/minecraft/client/renderer/entity/state/ItemEntityRenderState;Lcom/mojang/blaze3d/vertex/PoseStack;Lnet/minecraft/client/renderer/SubmitNodeCollector;Lnet/minecraft/client/renderer/state/CameraRenderState;)V", at = @At("HEAD"))
    private void xptweak$push(ItemEntityRenderState state, PoseStack pose, SubmitNodeCollector nodes,
                              CameraRenderState camera, CallbackInfo ci) {
        pose.pushPose();
        if (((BottleFlag) state).xptweak$isBottle()) pose.scale(SCALE, SCALE, SCALE);
    }

    @Inject(method = "submit(Lnet/minecraft/client/renderer/entity/state/ItemEntityRenderState;Lcom/mojang/blaze3d/vertex/PoseStack;Lnet/minecraft/client/renderer/SubmitNodeCollector;Lnet/minecraft/client/renderer/state/CameraRenderState;)V", at = @At("RETURN"))
    private void xptweak$pop(ItemEntityRenderState state, PoseStack pose, SubmitNodeCollector nodes,
                             CameraRenderState camera, CallbackInfo ci) {
        pose.popPose();
    }
}
