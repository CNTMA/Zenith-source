package com.viaversion.viafabricplus.injection.mixin.features.entity.interaction;

import com.viaversion.viafabricplus.protocoltranslator.ProtocolTranslator;
import com.viaversion.viaversion.api.protocol.version.ProtocolVersion;
import net.minecraft.class_1268;
import net.minecraft.class_1269;
import net.minecraft.class_1299;
import net.minecraft.class_1429;
import net.minecraft.class_1657;
import net.minecraft.class_1937;
import net.minecraft.class_4466;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Mixin(class_4466.class)
public abstract class MixinBee extends class_1429 {
   protected MixinBee(class_1299<? extends class_1429> entityType, class_1937 world) {
      super(entityType, world);
   }

   @Inject(method = "method_5992", at = @At("HEAD"), cancellable = true)
   private void removeStatusEffectInteraction(class_1657 player, class_1268 hand, CallbackInfoReturnable<class_1269> cir) {
      if (ProtocolTranslator.getTargetVersion().olderThanOrEqualTo(ProtocolVersion.v1_21_2)) {
         cir.setReturnValue(super.method_5992(player, hand));
      }
   }
}
