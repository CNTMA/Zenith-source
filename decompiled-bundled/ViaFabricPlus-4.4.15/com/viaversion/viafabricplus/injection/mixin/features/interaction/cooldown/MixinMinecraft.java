package com.viaversion.viafabricplus.injection.mixin.features.interaction.cooldown;

import com.llamalad7.mixinextras.injector.wrapoperation.Operation;
import com.llamalad7.mixinextras.injector.wrapoperation.WrapOperation;
import com.viaversion.viafabricplus.protocoltranslator.ProtocolTranslator;
import com.viaversion.viaversion.api.protocol.version.ProtocolVersion;
import net.minecraft.class_310;
import net.minecraft.class_636;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.Redirect;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(class_310.class)
public abstract class MixinMinecraft {
   @Shadow
   protected int field_1771;

   @Redirect(method = "method_1574", at = @At(value = "FIELD", target = "Lnet/minecraft/class_310;field_1771:I", ordinal = 1))
   private int moveCooldownIncrement(class_310 instance) {
      return ProtocolTranslator.getTargetVersion().olderThanOrEqualTo(ProtocolVersion.v1_8) ? 0 : this.field_1771;
   }

   @Inject(method = "method_1574", at = @At(value = "INVOKE", target = "Lnet/minecraft/class_310;method_1508()V"))
   private void moveCooldownIncrement(CallbackInfo ci) {
      if (ProtocolTranslator.getTargetVersion().olderThanOrEqualTo(ProtocolVersion.v1_8) && this.field_1771 > 0) {
         this.field_1771--;
      }
   }

   @WrapOperation(method = "method_1536", at = @At(value = "INVOKE", target = "Lnet/minecraft/class_636;method_2924()Z", ordinal = 1))
   private boolean removeHitPenalty(class_636 instance, Operation<Boolean> original) {
      return ProtocolTranslator.getTargetVersion().newerThan(ProtocolVersion.v1_7_6) && (Boolean)original.call(new Object[]{instance});
   }
}
