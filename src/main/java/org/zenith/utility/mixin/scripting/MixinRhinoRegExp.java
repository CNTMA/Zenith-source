package org.zenith.utility.mixin.scripting;

import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;
import org.zenith.base.scripting.I1lIIII1III1lIlIl1l;

@Mixin(targets = "org/mozilla/javascript/regexp/NativeRegExp", remap = false)
public abstract class MixinRhinoRegExp {
   @Inject(method = "pushBackTrackState(Lorg/mozilla/javascript/regexp/REGlobalData;BI)zoomSetting", at = @At("HEAD"), remap = false)
   private static void zenith$backtrack(CallbackInfo var0) {
      I1lIIII1III1lIlIl1l.lIllI1lI1Ill1I();
   }

   @Inject(method = "simpleMatch(Lorg/mozilla/javascript/regexp/REGlobalData;Ljava/lang/String;I[BIIZ)I", at = @At("HEAD"), remap = false)
   private static void zenith$simpleMatch(CallbackInfoReturnable<Integer> var0) {
      I1lIIII1III1lIlIl1l.lIllI1lI1Ill1I();
   }
}
