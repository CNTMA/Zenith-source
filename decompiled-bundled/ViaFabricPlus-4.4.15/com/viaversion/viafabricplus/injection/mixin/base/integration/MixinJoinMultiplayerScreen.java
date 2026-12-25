package com.viaversion.viafabricplus.injection.mixin.base.integration;

import com.llamalad7.mixinextras.injector.wrapoperation.Operation;
import com.llamalad7.mixinextras.injector.wrapoperation.WrapOperation;
import com.llamalad7.mixinextras.sugar.Local;
import com.viaversion.viafabricplus.injection.access.base.IServerData;
import com.viaversion.viafabricplus.protocoltranslator.ProtocolTranslator;
import com.viaversion.viafabricplus.settings.impl.BedrockSettings;
import com.viaversion.viaversion.api.protocol.version.ProtocolVersion;
import net.minecraft.class_2561;
import net.minecraft.class_437;
import net.minecraft.class_500;
import net.minecraft.class_639;
import net.minecraft.class_642;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;

@Mixin(class_500.class)
public abstract class MixinJoinMultiplayerScreen extends class_437 {
   public MixinJoinMultiplayerScreen(class_2561 component) {
      super(component);
   }

   @WrapOperation(
      method = "method_2548(Lnet/minecraft/class_642;)V",
      at = @At(value = "INVOKE", target = "Lnet/minecraft/class_639;method_2950(Ljava/lang/String;)Lnet/minecraft/class_639;")
   )
   private class_639 replaceDefaultPort(String address, Operation<class_639> original, @Local(argsOnly = true) class_642 entry) {
      IServerData mixinServerInfo = (IServerData)entry;
      ProtocolVersion version;
      if (mixinServerInfo.viaFabricPlus$passedDirectConnectScreen()) {
         version = ProtocolTranslator.getTargetVersion();
      } else {
         version = mixinServerInfo.viaFabricPlus$forcedVersion();
      }

      return (class_639)original.call(new Object[]{BedrockSettings.replaceDefaultPort(address, version)});
   }

   @WrapOperation(method = "method_20380", at = @At(value = "INVOKE", target = "Lnet/minecraft/class_500;method_2548(Lnet/minecraft/class_642;)V"))
   private void storeDirectConnectionPhase(class_500 instance, class_642 entry, Operation<Void> original) {
      ((IServerData)entry).viaFabricPlus$passDirectConnectScreen(true);
      original.call(new Object[]{instance, entry});
   }
}
