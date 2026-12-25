package com.viaversion.viafabricplus.injection.mixin.base.connection;

import com.llamalad7.mixinextras.sugar.Local;
import com.viaversion.viafabricplus.protocoltranslator.ProtocolTranslator;
import net.minecraft.class_2535;
import net.minecraft.class_310;
import net.minecraft.class_3283;
import net.minecraft.class_6904;
import net.minecraft.class_32.class_5143;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(class_310.class)
public abstract class MixinMinecraft {
   @Inject(
      method = "method_29610",
      at = @At(value = "INVOKE", target = "Lnet/minecraft/class_2535;method_52902(Ljava/lang/String;ILnet/minecraft/class_2896;)V")
   )
   private void disableProtocolTranslator(
      class_5143 session, class_3283 dataPackManager, class_6904 saveLoader, boolean newWorld, CallbackInfo ci, @Local class_2535 clientConnection
   ) {
      ProtocolTranslator.setTargetVersion(ProtocolTranslator.NATIVE_VERSION, true);
      if (clientConnection.method_10758()) {
         ProtocolTranslator.injectPreviousVersionReset(clientConnection.field_11651);
      } else {
         clientConnection.field_45668.add(connection -> ProtocolTranslator.injectPreviousVersionReset(connection.field_11651));
      }
   }
}
