package com.viaversion.viafabricplus.injection.mixin.features.entity.pose;

import com.mojang.authlib.GameProfile;
import com.viaversion.viafabricplus.protocoltranslator.ProtocolTranslator;
import com.viaversion.viaversion.api.protocol.version.ProtocolVersion;
import net.minecraft.class_638;
import net.minecraft.class_742;
import net.minecraft.class_745;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(class_745.class)
public abstract class MixinRemotePlayer extends class_742 {
   public MixinRemotePlayer(class_638 world, GameProfile profile) {
      super(world, profile);
   }

   @Inject(method = "method_7318", at = @At("HEAD"))
   private void onUpdatePose(CallbackInfo ci) {
      if (ProtocolTranslator.getTargetVersion().olderThanOrEqualTo(ProtocolVersion.v1_13_2)) {
         super.method_7318();
      }
   }
}
