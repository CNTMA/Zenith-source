package com.viaversion.viafabricplus.injection.mixin.features.swinging;

import com.llamalad7.mixinextras.injector.v2.WrapWithCondition;
import com.viaversion.viafabricplus.protocoltranslator.ProtocolTranslator;
import com.viaversion.viaversion.api.protocol.version.ProtocolVersion;
import net.minecraft.class_1268;
import net.minecraft.class_310;
import net.minecraft.class_746;
import net.minecraft.class_1269.class_9860;
import net.minecraft.class_1269.class_9861;
import org.jetbrains.annotations.Nullable;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.Redirect;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Mixin(class_310.class)
public abstract class MixinMinecraft {
   @Shadow
   @Nullable
   public class_746 field_1724;

   @WrapWithCondition(method = "method_1508", at = @At(value = "INVOKE", target = "Lnet/minecraft/class_746;method_6104(Lnet/minecraft/class_1268;)V"))
   private boolean disableSwing(class_746 instance, class_1268 hand) {
      return ProtocolTranslator.getTargetVersion().newerThanOrEqualTo(ProtocolVersion.v1_15);
   }

   @Redirect(
      method = "method_1583",
      at = @At(value = "INVOKE", target = "Lnet/minecraft/class_1269$class_9860;comp_2909()Lnet/minecraft/class_1269$class_9861;", ordinal = 0)
   )
   private class_9861 disableSwing(class_9860 instance) {
      return ProtocolTranslator.getTargetVersion().olderThanOrEqualTo(ProtocolVersion.v1_14_4) ? class_9861.field_52426 : instance.comp_2909();
   }

   @Redirect(
      method = "method_1583",
      at = @At(value = "INVOKE", target = "Lnet/minecraft/class_1269$class_9860;comp_2909()Lnet/minecraft/class_1269$class_9861;", ordinal = 2)
   )
   private class_9861 disableSwing2(class_9860 instance) {
      return ProtocolTranslator.getTargetVersion().olderThanOrEqualTo(ProtocolVersion.v1_14_4) ? class_9861.field_52426 : instance.comp_2909();
   }

   @Inject(method = "method_1536", at = @At(value = "FIELD", target = "Lnet/minecraft/class_310;field_1765:Lnet/minecraft/class_239;", ordinal = 0))
   private void fixSwingPacketOrder(CallbackInfoReturnable<Boolean> cir) {
      if (ProtocolTranslator.getTargetVersion().olderThanOrEqualTo(ProtocolVersion.v1_8)) {
         this.field_1724.method_6104(class_1268.field_5808);
      }
   }

   @WrapWithCondition(method = "method_1536", at = @At(value = "INVOKE", target = "Lnet/minecraft/class_746;method_6104(Lnet/minecraft/class_1268;)V"))
   private boolean fixSwingPacketOrder(class_746 instance, class_1268 hand) {
      return ProtocolTranslator.getTargetVersion().newerThan(ProtocolVersion.v1_8);
   }
}
