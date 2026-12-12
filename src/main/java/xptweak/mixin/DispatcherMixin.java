package xptweak.mixin;

import net.minecraft.client.renderer.culling.Frustum;
import net.minecraft.client.renderer.entity.EntityRenderDispatcher;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.EntityType;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Mixin(EntityRenderDispatcher.class)
public class DispatcherMixin {
    // Skip drawing thrown XP bottles. Particles and orbs are separate.
    @Inject(method = "shouldRender", at = @At("HEAD"), cancellable = true)
    private <E extends Entity> void xptweak$hide(E entity, Frustum frustum, double x, double y, double z,
                                                 CallbackInfoReturnable<Boolean> cir) {
        if (entity.getType() == EntityType.EXPERIENCE_BOTTLE) cir.setReturnValue(false);
    }
}
