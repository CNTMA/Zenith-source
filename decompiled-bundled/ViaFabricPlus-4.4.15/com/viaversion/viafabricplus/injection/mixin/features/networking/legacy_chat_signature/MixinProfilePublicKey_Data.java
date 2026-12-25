package com.viaversion.viafabricplus.injection.mixin.features.networking.legacy_chat_signature;

import com.viaversion.viafabricplus.injection.access.networking.legacy_chat_signature.IProfilePublicKey_Data;
import net.minecraft.class_7428.class_7443;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Unique;

@Mixin(class_7443.class)
public abstract class MixinProfilePublicKey_Data implements IProfilePublicKey_Data {
   @Unique
   private byte[] viaFabricPlus$legacyKeySignature;

   @Override
   public byte[] viafabricplus$getLegacyPublicKeySignature() {
      return this.viaFabricPlus$legacyKeySignature;
   }

   @Override
   public void viafabricplus$setLegacyPublicKeySignature(byte[] signature) {
      this.viaFabricPlus$legacyKeySignature = signature;
   }
}
