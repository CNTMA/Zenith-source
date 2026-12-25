package com.viaversion.viafabricplus.injection.mixin.base.connection;

import com.llamalad7.mixinextras.injector.wrapoperation.Operation;
import com.llamalad7.mixinextras.injector.wrapoperation.WrapOperation;
import com.llamalad7.mixinextras.sugar.Local;
import com.viaversion.viafabricplus.injection.access.base.ILocalSampleLogger;
import com.viaversion.viafabricplus.injection.access.base.IServerData;
import java.net.InetSocketAddress;
import net.minecraft.class_12239;
import net.minecraft.class_2535;
import net.minecraft.class_642;
import net.minecraft.class_644;
import net.minecraft.class_9191;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;

@Mixin(class_644.class)
public abstract class MixinServerStatusPinger {
   @WrapOperation(
      method = "method_3003",
      at = @At(
         value = "INVOKE",
         target = "Lnet/minecraft/class_2535;method_10753(Ljava/net/InetSocketAddress;Lnet/minecraft/class_12239;Lnet/minecraft/class_9191;)Lnet/minecraft/class_2535;"
      )
   )
   private class_2535 setForcedVersion(
      InetSocketAddress inetSocketAddress,
      class_12239 eventLoopGroupHolder,
      class_9191 localSampleLogger,
      Operation<class_2535> original,
      @Local(argsOnly = true) class_642 serverInfo
   ) {
      IServerData mixinServerInfo = (IServerData)serverInfo;
      if (mixinServerInfo.viaFabricPlus$forcedVersion() != null && !mixinServerInfo.viaFabricPlus$passedDirectConnectScreen()) {
         if (localSampleLogger == null) {
            localSampleLogger = new class_9191(1);
         }

         ((ILocalSampleLogger)localSampleLogger).viaFabricPlus$setForcedVersion(mixinServerInfo.viaFabricPlus$forcedVersion());
         mixinServerInfo.viaFabricPlus$passDirectConnectScreen(false);
      }

      return (class_2535)original.call(new Object[]{inetSocketAddress, eventLoopGroupHolder, localSampleLogger});
   }
}
