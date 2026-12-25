package com.viaversion.viafabricplus.injection.mixin.features.entity.interaction;

import com.viaversion.viafabricplus.protocoltranslator.ProtocolTranslator;
import com.viaversion.viaversion.api.protocol.version.ProtocolVersion;
import net.minecraft.class_1268;
import net.minecraft.class_1269;
import net.minecraft.class_1308;
import net.minecraft.class_1657;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.Redirect;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Mixin(class_1308.class)
public abstract class MixinMob {
   @Shadow
   protected abstract class_1269 method_29506(class_1657 var1, class_1268 var2);

   @Redirect(
      method = "method_5688",
      at = @At(
         value = "INVOKE",
         target = "Lnet/minecraft/class_1308;method_29506(Lnet/minecraft/class_1657;Lnet/minecraft/class_1268;)Lnet/minecraft/class_1269;"
      )
   )
   private class_1269 moveItemInteractionsAfterLeashing(class_1308 instance, class_1657 player, class_1268 hand) {
      return (class_1269)(ProtocolTranslator.getTargetVersion().olderThanOrEqualTo(ProtocolVersion.v1_20_5)
         ? class_1269.field_5814
         : this.method_29506(player, hand));
   }

   @Inject(
      method = "method_5688",
      at = @At(
         value = "INVOKE",
         target = "Lnet/minecraft/class_1308;method_5992(Lnet/minecraft/class_1657;Lnet/minecraft/class_1268;)Lnet/minecraft/class_1269;"
      ),
      cancellable = true
   )
   private void moveItemInteractionsAfterLeashing(class_1657 player, class_1268 hand, CallbackInfoReturnable<class_1269> cir) {
      if (ProtocolTranslator.getTargetVersion().olderThanOrEqualTo(ProtocolVersion.v1_20_5)) {
         class_1269 result = this.method_29506(player, hand);
         if (result.method_23665()) {
            cir.setReturnValue(result);
         }
      }
   }
}
