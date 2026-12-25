package com.viaversion.viafabricplus.injection.mixin.features.entity.interaction;

import com.viaversion.viafabricplus.protocoltranslator.ProtocolTranslator;
import com.viaversion.viaversion.api.protocol.version.ProtocolVersion;
import net.minecraft.class_1268;
import net.minecraft.class_1269;
import net.minecraft.class_1297;
import net.minecraft.class_1657;
import net.minecraft.class_1799;
import net.minecraft.class_1802;
import net.minecraft.class_9817;
import net.minecraft.class_1269.class_9860;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.Redirect;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Mixin(class_1297.class)
public abstract class MixinEntity {
   @Shadow
   public abstract boolean method_5805();

   @Redirect(
      method = "method_5688",
      at = @At(value = "FIELD", target = "Lnet/minecraft/class_1269;field_21466:Lnet/minecraft/class_1269$class_9860;", opcode = 178)
   )
   private class_9860 swingHand() {
      return ProtocolTranslator.getTargetVersion().olderThanOrEqualTo(ProtocolVersion.v1_21_9) ? class_1269.field_5812 : class_1269.field_21466;
   }

   @Inject(method = "method_5688", at = @At("HEAD"), cancellable = true)
   private void removeLeashActions(class_1657 player, class_1268 hand, CallbackInfoReturnable<class_1269> cir) {
      if (ProtocolTranslator.getTargetVersion().olderThanOrEqualTo(ProtocolVersion.v1_21_5)) {
         class_1799 itemStack = player.method_5998(hand);
         if (this.method_5805() && this instanceof class_9817 leashable) {
            if (leashable.method_60952() == player) {
               cir.setReturnValue(class_1269.field_5812.method_61394());
               return;
            }

            if (itemStack.method_31574(class_1802.field_8719) && leashable.method_71002(player)) {
               itemStack.method_7934(1);
               cir.setReturnValue(class_1269.field_5812);
               return;
            }
         }

         cir.setReturnValue(class_1269.field_5811);
      }
   }
}
