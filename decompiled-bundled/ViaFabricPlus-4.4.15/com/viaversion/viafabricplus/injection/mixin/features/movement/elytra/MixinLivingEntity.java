package com.viaversion.viafabricplus.injection.mixin.features.movement.elytra;

import com.viaversion.viafabricplus.protocoltranslator.ProtocolTranslator;
import com.viaversion.viaversion.api.protocol.version.ProtocolVersion;
import net.minecraft.class_1291;
import net.minecraft.class_1297;
import net.minecraft.class_1299;
import net.minecraft.class_1309;
import net.minecraft.class_1937;
import net.minecraft.class_3532;
import net.minecraft.class_6880;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Redirect;

@Mixin(class_1309.class)
public abstract class MixinLivingEntity extends class_1297 {
   public MixinLivingEntity(class_1299<?> type, class_1937 world) {
      super(type, world);
   }

   @Redirect(method = "method_61417", at = @At(value = "INVOKE", target = "Lnet/minecraft/class_1309;method_6101()Z"))
   private boolean dontStopGlidingWhenClimbing(class_1309 instance) {
      return ProtocolTranslator.getTargetVersion().newerThan(ProtocolVersion.v1_21_4) && instance.method_6101();
   }

   @Redirect(method = "method_61430", at = @At(value = "INVOKE", target = "Ljava/lang/Math;cos(D)D", remap = false))
   private double fixCosTable(double a) {
      return ProtocolTranslator.getTargetVersion().olderThanOrEqualTo(ProtocolVersion.v1_18) ? class_3532.method_15362((float)a) : Math.cos(a);
   }

   @Redirect(method = "method_63628", at = @At(value = "INVOKE", target = "Lnet/minecraft/class_1309;method_6059(Lnet/minecraft/class_6880;)Z"))
   private boolean allowElytraWhenLevitating(class_1309 instance, class_6880<class_1291> effect) {
      return ProtocolTranslator.getTargetVersion().newerThan(ProtocolVersion.v1_15_2) && instance.method_6059(effect);
   }

   @Redirect(method = "method_63628", at = @At(value = "INVOKE", target = "Lnet/minecraft/class_1309;method_5765()Z"))
   private boolean allowElytraInVehicle(class_1309 instance) {
      return ProtocolTranslator.getTargetVersion().newerThan(ProtocolVersion.v1_14_4) && instance.method_5765();
   }
}
