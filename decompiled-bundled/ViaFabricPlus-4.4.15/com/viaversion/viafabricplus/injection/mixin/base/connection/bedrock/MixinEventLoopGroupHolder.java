package com.viaversion.viafabricplus.injection.mixin.base.connection.bedrock;

import com.viaversion.viafabricplus.injection.access.base.bedrock.IEventLoopGroupHolder;
import net.minecraft.class_12239;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Unique;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Mixin(class_12239.class)
public abstract class MixinEventLoopGroupHolder implements IEventLoopGroupHolder {
   @Unique
   private boolean viaFabricPlus$connecting = false;

   @Inject(method = "method_75867", at = @At("RETURN"))
   private static void resetConnectingFlag(CallbackInfoReturnable<class_12239> cir) {
      ((IEventLoopGroupHolder)cir.getReturnValue()).viaFabricPlus$setConnecting(false);
   }

   @Override
   public boolean viaFabricPlus$isConnecting() {
      return this.viaFabricPlus$connecting;
   }

   @Override
   public void viaFabricPlus$setConnecting(boolean connecting) {
      this.viaFabricPlus$connecting = connecting;
   }
}
