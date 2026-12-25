package com.viaversion.viafabricplus.injection.mixin.features.entity.interaction;

import com.viaversion.viafabricplus.protocoltranslator.ProtocolTranslator;
import com.viaversion.viaversion.api.protocol.version.ProtocolVersion;
import net.minecraft.class_1268;
import net.minecraft.class_1269;
import net.minecraft.class_1299;
import net.minecraft.class_1321;
import net.minecraft.class_1451;
import net.minecraft.class_1657;
import net.minecraft.class_1799;
import net.minecraft.class_1937;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Mixin(class_1451.class)
public abstract class MixinCat extends class_1321 {
   protected MixinCat(class_1299<? extends class_1321> entityType, class_1937 world) {
      super(entityType, world);
   }

   @Inject(method = "method_5992", at = @At("HEAD"), cancellable = true)
   private void interactMob1_20_4(class_1657 player, class_1268 hand, CallbackInfoReturnable<class_1269> cir) {
      if (ProtocolTranslator.getTargetVersion().olderThanOrEqualTo(ProtocolVersion.v1_20_3)) {
         class_1799 itemStack = player.method_5998(hand);
         if (this.method_6181() && this.method_6171(player)) {
            cir.setReturnValue(class_1269.field_5812);
         } else {
            cir.setReturnValue(
               this.method_6481(itemStack) && (this.method_6032() < this.method_6063() || !this.method_6181()) ? class_1269.field_5812 : class_1269.field_5811
            );
         }
      }
   }
}
