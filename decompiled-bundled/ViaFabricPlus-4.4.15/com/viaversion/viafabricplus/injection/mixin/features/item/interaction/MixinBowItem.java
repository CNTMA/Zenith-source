package com.viaversion.viafabricplus.injection.mixin.features.item.interaction;

import com.viaversion.viafabricplus.protocoltranslator.ProtocolTranslator;
import net.minecraft.class_1268;
import net.minecraft.class_1269;
import net.minecraft.class_1657;
import net.minecraft.class_1753;
import net.minecraft.class_1799;
import net.minecraft.class_1839;
import net.minecraft.class_1937;
import net.raphimc.vialegacy.api.LegacyProtocolVersion;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Mixin(class_1753.class)
public abstract class MixinBowItem {
   @Inject(method = "method_7881", at = @At("HEAD"), cancellable = true)
   private void makeInstantUsable_Time(CallbackInfoReturnable<Integer> cir) {
      if (ProtocolTranslator.getTargetVersion().olderThanOrEqualTo(LegacyProtocolVersion.b1_7tob1_7_3)) {
         cir.setReturnValue(0);
      }
   }

   @Inject(method = "method_7853", at = @At("HEAD"), cancellable = true)
   private void makeInstantUsable_Action(CallbackInfoReturnable<class_1839> cir) {
      if (ProtocolTranslator.getTargetVersion().olderThanOrEqualTo(LegacyProtocolVersion.b1_7tob1_7_3)) {
         cir.setReturnValue(class_1839.field_8952);
      }
   }

   @Inject(method = "method_7836", at = @At("HEAD"), cancellable = true)
   private void makeInstantUsable(class_1937 world, class_1657 user, class_1268 hand, CallbackInfoReturnable<class_1269> cir) {
      if (ProtocolTranslator.getTargetVersion().olderThanOrEqualTo(LegacyProtocolVersion.b1_7tob1_7_3)) {
         class_1799 arrowStack = user.method_18808(user.method_5998(hand));
         if (arrowStack.method_7960()) {
            cir.setReturnValue(class_1269.field_5814);
         } else {
            arrowStack.method_7934(1);
            cir.setReturnValue(class_1269.field_5811);
         }
      }
   }
}
