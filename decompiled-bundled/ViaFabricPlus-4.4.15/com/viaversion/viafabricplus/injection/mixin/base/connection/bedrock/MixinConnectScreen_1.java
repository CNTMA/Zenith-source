package com.viaversion.viafabricplus.injection.mixin.base.connection.bedrock;

import com.llamalad7.mixinextras.injector.wrapoperation.Operation;
import com.llamalad7.mixinextras.injector.wrapoperation.WrapOperation;
import com.viaversion.viafabricplus.injection.access.base.bedrock.IEventLoopGroupHolder;
import net.minecraft.class_12239;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Redirect;

@Mixin(targets = "net/minecraft/class_412$1")
public abstract class MixinConnectScreen_1 {
   @WrapOperation(method = "run", at = @At(value = "INVOKE", target = "Ljava/lang/Exception;getMessage()Ljava/lang/String;", remap = false))
   private String handleNullExceptionMessage(Exception instance, Operation<String> original) {
      return instance.getMessage() == null ? "" : (String)original.call(new Object[]{instance});
   }

   @Redirect(method = "run", at = @At(value = "INVOKE", target = "Lnet/minecraft/class_12239;method_75867(Z)Lnet/minecraft/class_12239;"))
   private class_12239 markAsConnecting(boolean bl) {
      class_12239 holder = class_12239.method_75867(bl);
      ((IEventLoopGroupHolder)holder).viaFabricPlus$setConnecting(true);
      return holder;
   }
}
