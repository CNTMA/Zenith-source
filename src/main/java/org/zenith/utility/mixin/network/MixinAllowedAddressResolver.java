package org.zenith.utility.mixin.network;

import java.util.Optional;
import net.minecraft.client.network.Address;
import net.minecraft.client.network.AllowedAddressResolver;
import net.minecraft.client.network.ServerAddress;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;
import org.zenith.I111II1l11;

@Mixin(AllowedAddressResolver.class)
public class MixinAllowedAddressResolver {
   @Inject(method = "resolve(Lnet/minecraft/client/network/ServerAddress;)Ljava/util/Optional;", at = @At("RETURN"))
   private void zenith$rememberTypedHost(ServerAddress var1, CallbackInfoReturnable<Optional<Address>> var2) {
      Optional var3 = (Optional)var2.getReturnValue();
      if (var3 != null && var3.isPresent()) {
         I111II1l11.II1Il11l111II11IIl(var1.getAddress(), ((Address)var3.get()).getInetSocketAddress());
      }
   }
}
