package com.viaversion.viafabricplus.injection.mixin.features.block.interaction;

import com.viaversion.viafabricplus.protocoltranslator.ProtocolTranslator;
import com.viaversion.viaversion.api.protocol.version.ProtocolVersion;
import net.minecraft.class_1268;
import net.minecraft.class_1269;
import net.minecraft.class_1657;
import net.minecraft.class_1769;
import net.minecraft.class_1792;
import net.minecraft.class_1799;
import net.minecraft.class_1802;
import net.minecraft.class_1937;
import net.minecraft.class_2338;
import net.minecraft.class_2478;
import net.minecraft.class_2680;
import net.minecraft.class_3965;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Mixin(class_2478.class)
public abstract class MixinSignBlock {
   @Inject(method = "method_55765", at = @At("HEAD"), cancellable = true)
   private void changeInteractionCalculation(
      class_1799 stack,
      class_2680 state,
      class_1937 world,
      class_2338 pos,
      class_1657 player,
      class_1268 hand,
      class_3965 hit,
      CallbackInfoReturnable<class_1269> cir
   ) {
      if (world.method_8608()) {
         if (ProtocolTranslator.getTargetVersion().olderThanOrEqualTo(ProtocolVersion.v1_14_4)) {
            cir.setReturnValue(class_1269.field_5812);
         } else if (ProtocolTranslator.getTargetVersion().olderThanOrEqualTo(ProtocolVersion.v1_19_4)) {
            class_1799 itemStack = player.method_5998(hand);
            class_1792 item = itemStack.method_7909();
            boolean isSuccess = (item instanceof class_1769 || itemStack.method_31574(class_1802.field_28410) || itemStack.method_31574(class_1802.field_8794))
               && player.method_7294();
            cir.setReturnValue(isSuccess ? class_1269.field_5812 : class_1269.field_21466);
         }
      }
   }
}
