package com.viaversion.viafabricplus.injection.mixin.features.movement.jump;

import com.llamalad7.mixinextras.injector.v2.WrapWithCondition;
import com.mojang.authlib.GameProfile;
import com.viaversion.viafabricplus.protocoltranslator.ProtocolTranslator;
import com.viaversion.viaversion.api.protocol.version.ProtocolVersion;
import net.minecraft.class_3532;
import net.minecraft.class_638;
import net.minecraft.class_742;
import net.minecraft.class_746;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Redirect;

@Mixin(class_746.class)
public abstract class MixinLocalPlayer extends class_742 {
   public MixinLocalPlayer(class_638 world, GameProfile profile) {
      super(world, profile);
   }

   @WrapWithCondition(method = "method_6007", at = @At(value = "INVOKE", target = "Lnet/minecraft/class_746;method_6043()V"))
   private boolean dontJumpBeforeFlying(class_746 instance) {
      return ProtocolTranslator.getTargetVersion().newerThanOrEqualTo(ProtocolVersion.v1_20_5);
   }

   @Redirect(method = "method_3148", at = @At(value = "INVOKE", target = "Lnet/minecraft/class_3532;method_48119(F)F"))
   private float useFastInverseSqrt(float x) {
      if (ProtocolTranslator.getTargetVersion().olderThanOrEqualTo(ProtocolVersion.v1_19_3)) {
         x = Float.intBitsToFloat(1597463007 - (Float.floatToIntBits(x) >> 1));
         return x * (1.5F - 0.5F * x * x * x);
      } else {
         return class_3532.method_48119(x);
      }
   }
}
