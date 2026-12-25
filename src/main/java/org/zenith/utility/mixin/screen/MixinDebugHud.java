package org.zenith.utility.mixin.screen;

import java.util.List;
import net.minecraft.client.gui.hud.DebugHud;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.ModifyVariable;
import org.zenith.I1lIIIll1lIIl1IllllIlIll11;

@Mixin(DebugHud.class)
public abstract class MixinDebugHud {
   @ModifyVariable(method = "drawText(Lnet/minecraft/client/gui/DrawContext;Ljava/util/List;Z)zoomSetting", at = @At("HEAD"), argsOnly = true, ordinal = 0)
   private List<String> zenith$randomizeCoords(List<String> var1) {
      return I1lIIIll1lIIl1IllllIlIll11.isActive_R1() ? I1lIIIll1lIIl1IllllIlIll11.IIIl1lIl1I1111llIlI1IIlIlI(var1) : var1;
   }
}
