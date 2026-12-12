package xptweak.mixin;

import net.minecraft.client.renderer.entity.state.ItemEntityRenderState;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Unique;
import xptweak.BottleFlag;

@Mixin(ItemEntityRenderState.class)
public class ItemStateMixin implements BottleFlag {
    @Unique private boolean xptweak$bottle;
    @Override public boolean xptweak$isBottle() { return xptweak$bottle; }
    @Override public void xptweak$setBottle(boolean value) { xptweak$bottle = value; }
}
