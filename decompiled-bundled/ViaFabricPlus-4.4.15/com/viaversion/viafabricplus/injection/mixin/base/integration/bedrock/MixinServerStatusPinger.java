package com.viaversion.viafabricplus.injection.mixin.base.integration.bedrock;

import com.llamalad7.mixinextras.injector.wrapoperation.Operation;
import com.llamalad7.mixinextras.injector.wrapoperation.WrapOperation;
import com.llamalad7.mixinextras.sugar.Local;
import com.viaversion.viafabricplus.injection.access.base.IServerData;
import com.viaversion.viafabricplus.settings.impl.BedrockSettings;
import net.minecraft.class_639;
import net.minecraft.class_642;
import net.minecraft.class_644;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;

@Mixin(class_644.class)
public abstract class MixinServerStatusPinger {
   @WrapOperation(
      method = "method_3003",
      at = @At(value = "INVOKE", target = "Lnet/minecraft/class_639;method_2950(Ljava/lang/String;)Lnet/minecraft/class_639;")
   )
   private class_639 replaceDefaultPort(String address, Operation<class_639> original, @Local(argsOnly = true) class_642 entry) {
      return (class_639)original.call(new Object[]{BedrockSettings.replaceDefaultPort(address, ((IServerData)entry).viaFabricPlus$forcedVersion())});
   }
}
