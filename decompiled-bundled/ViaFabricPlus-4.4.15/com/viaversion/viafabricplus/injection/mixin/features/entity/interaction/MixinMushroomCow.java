package com.viaversion.viafabricplus.injection.mixin.features.entity.interaction;

import com.viaversion.viafabricplus.protocoltranslator.ProtocolTranslator;
import com.viaversion.viaversion.api.protocol.version.ProtocolVersion;
import net.minecraft.class_1268;
import net.minecraft.class_1269;
import net.minecraft.class_1299;
import net.minecraft.class_1429;
import net.minecraft.class_1430;
import net.minecraft.class_1438;
import net.minecraft.class_1657;
import net.minecraft.class_1799;
import net.minecraft.class_1937;
import net.minecraft.class_3489;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.Redirect;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Mixin(class_1438.class)
public abstract class MixinMushroomCow extends class_1429 {
   protected MixinMushroomCow(class_1299<? extends class_1429> entityType, class_1937 world) {
      super(entityType, world);
   }

   @Inject(
      method = "method_5992",
      at = @At(value = "INVOKE", target = "Lnet/minecraft/class_1438;method_18436(Lnet/minecraft/class_1799;)Ljava/util/Optional;"),
      cancellable = true
   )
   private void checkForItemTags(class_1657 player, class_1268 hand, CallbackInfoReturnable<class_1269> cir) {
      if (ProtocolTranslator.getTargetVersion().olderThanOrEqualTo(ProtocolVersion.v1_21_2)) {
         class_1799 itemStack = player.method_5998(hand);
         if (!itemStack.method_31573(class_3489.field_15543)) {
            cir.setReturnValue(super.method_5992(player, hand));
         }
      }
   }

   @Redirect(
      method = "method_5992",
      at = @At(
         value = "INVOKE",
         target = "Lnet/minecraft/class_1430;method_5992(Lnet/minecraft/class_1657;Lnet/minecraft/class_1268;)Lnet/minecraft/class_1269;",
         ordinal = 0
      )
   )
   private class_1269 directPass(class_1430 instance, class_1657 player, class_1268 interactionHand) {
      return (class_1269)(ProtocolTranslator.getTargetVersion().olderThanOrEqualTo(ProtocolVersion.v1_21_2)
         ? class_1269.field_5811
         : super.method_5992(player, interactionHand));
   }
}
