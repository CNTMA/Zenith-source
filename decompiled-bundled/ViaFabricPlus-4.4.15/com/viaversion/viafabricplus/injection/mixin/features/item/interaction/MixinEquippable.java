package com.viaversion.viafabricplus.injection.mixin.features.item.interaction;

import com.viaversion.viafabricplus.protocoltranslator.ProtocolTranslator;
import com.viaversion.viaversion.api.protocol.version.ProtocolVersion;
import net.minecraft.class_10192;
import net.minecraft.class_1269;
import net.minecraft.class_1304;
import net.minecraft.class_1657;
import net.minecraft.class_1799;
import net.raphimc.vialegacy.api.LegacyProtocolVersion;
import org.spongepowered.asm.mixin.Final;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.Redirect;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Mixin(class_10192.class)
public abstract class MixinEquippable {
   @Shadow
   @Final
   private class_1304 comp_3174;

   @Redirect(method = "method_64018", at = @At(value = "INVOKE", target = "Lnet/minecraft/class_1657;method_68878()Z"))
   private boolean removeCreativeCondition(class_1657 instance) {
      return ProtocolTranslator.getTargetVersion().newerThan(ProtocolVersion.v1_20) && instance.method_68878();
   }

   @Inject(method = "method_64018", at = @At("HEAD"), cancellable = true)
   private void cancelArmorSwap(class_1799 stack, class_1657 player, CallbackInfoReturnable<class_1269> cir) {
      if (ProtocolTranslator.getTargetVersion().olderThanOrEqualTo(ProtocolVersion.v1_19_3)) {
         class_1799 targetItem = player.method_6118(this.comp_3174);
         if (!targetItem.method_7960()) {
            cir.setReturnValue(class_1269.field_5814);
         }
      }

      if (ProtocolTranslator.getTargetVersion().olderThanOrEqualTo(LegacyProtocolVersion.r1_4_6tor1_4_7)) {
         cir.setReturnValue(class_1269.field_5814);
      }
   }
}
