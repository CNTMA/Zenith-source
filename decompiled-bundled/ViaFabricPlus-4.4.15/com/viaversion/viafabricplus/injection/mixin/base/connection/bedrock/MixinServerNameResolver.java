package com.viaversion.viafabricplus.injection.mixin.base.connection.bedrock;

import com.viaversion.viafabricplus.base.bedrock.NetherNetInetSocketAddress;
import com.viaversion.viafabricplus.injection.access.base.bedrock.IServerAddress;
import dev.kastle.netty.channel.nethernet.config.NetherNetAddress;
import java.net.InetSocketAddress;
import java.util.Optional;
import net.minecraft.class_6368;
import net.minecraft.class_6370;
import net.minecraft.class_639;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Mixin(class_6370.class)
public abstract class MixinServerNameResolver {
   @Inject(method = "method_36907", at = @At("HEAD"), cancellable = true)
   private void returnNetherNetAddressEarly(class_639 serverAddress, CallbackInfoReturnable<Optional<class_6368>> cir) {
      if (serverAddress instanceof IServerAddress mixinServerAddress && mixinServerAddress.viaFabricPlus$getNetherNetAddress() != null) {
         final NetherNetAddress netherNetAddress = mixinServerAddress.viaFabricPlus$getNetherNetAddress();
         cir.setReturnValue(Optional.of(new class_6368() {
            public String method_36898() {
               return netherNetAddress.getNetworkId();
            }

            public String method_36900() {
               return netherNetAddress.getNetworkId();
            }

            public int method_36901() {
               return 0;
            }

            public InetSocketAddress method_36902() {
               return new NetherNetInetSocketAddress(netherNetAddress);
            }
         }));
      }
   }
}
