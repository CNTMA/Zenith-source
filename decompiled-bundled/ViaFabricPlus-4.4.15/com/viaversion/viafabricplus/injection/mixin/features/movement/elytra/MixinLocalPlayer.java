package com.viaversion.viafabricplus.injection.mixin.features.movement.elytra;

import com.llamalad7.mixinextras.injector.ModifyExpressionValue;
import com.mojang.authlib.GameProfile;
import com.viaversion.viafabricplus.protocoltranslator.ProtocolTranslator;
import com.viaversion.viaversion.api.protocol.version.ProtocolVersion;
import net.minecraft.class_638;
import net.minecraft.class_742;
import net.minecraft.class_746;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;

@Mixin(class_746.class)
public abstract class MixinLocalPlayer extends class_742 {
   public MixinLocalPlayer(class_638 world, GameProfile profile) {
      super(world, profile);
   }

   @ModifyExpressionValue(method = "method_6007", at = @At(value = "INVOKE", target = "Lnet/minecraft/class_746;method_6101()Z"))
   private boolean allowElytraWhenClimbing(boolean original) {
      return ProtocolTranslator.getTargetVersion().newerThan(ProtocolVersion.v1_15_1) && original;
   }
}
