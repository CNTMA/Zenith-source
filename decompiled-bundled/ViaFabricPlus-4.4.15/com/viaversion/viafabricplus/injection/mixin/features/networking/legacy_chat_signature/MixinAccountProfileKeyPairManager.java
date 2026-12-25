package com.viaversion.viafabricplus.injection.mixin.features.networking.legacy_chat_signature;

import com.mojang.authlib.yggdrasil.response.KeyPairResponse;
import com.viaversion.viafabricplus.injection.access.networking.legacy_chat_signature.IProfilePublicKey_Data;
import net.minecraft.class_7434;
import net.minecraft.class_7428.class_7443;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Mixin(class_7434.class)
public abstract class MixinAccountProfileKeyPairManager {
   @Inject(method = "method_44076", at = @At("RETURN"))
   private static void trackLegacyKey(KeyPairResponse keyPairResponse, CallbackInfoReturnable<class_7443> cir) {
      ((IProfilePublicKey_Data)cir.getReturnValue())
         .viafabricplus$setLegacyPublicKeySignature(((IProfilePublicKey_Data)keyPairResponse).viafabricplus$getLegacyPublicKeySignature());
   }
}
