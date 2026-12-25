package org.zenith.utility.mixin.network;

import com.llamalad7.mixinextras.injector.wrapoperation.Operation;
import com.llamalad7.mixinextras.injector.wrapoperation.WrapOperation;
import com.llamalad7.mixinextras.sugar.Local;
import io.netty.bootstrap.Bootstrap;
import io.netty.channel.ChannelFuture;
import java.net.InetAddress;
import java.net.InetSocketAddress;
import net.minecraft.network.ClientConnection;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.zenith.I111II1l11;
import org.zenith.lllIlIIIII1l;

@Mixin(ClientConnection.class)
public class MixinClientConnectionProxyTarget {
   @WrapOperation(
      method = "connect(Ljava/net/InetSocketAddress;Lnet/minecraft/network/NetworkingBackend;Lnet/minecraft/network/ClientConnection;)Lio/netty/channel/ChannelFuture;",
      at = @At(value = "INVOKE", target = "Lio/netty/bootstrap/Bootstrap;connect(Ljava/net/InetAddress;I)Lio/netty/channel/ChannelFuture;", remap = false)
   )
   private static ChannelFuture zenith$tagTarget(
      Bootstrap var0, InetAddress var1, int var2, Operation<ChannelFuture> var3, @Local(argsOnly = true) InetSocketAddress var4
   ) {
      var0.attr(I111II1l11.Illl1III1I1IIIIlll1III11Ill, I111II1l11.l1I1IlllIlI(var4));
      InetSocketAddress var5 = lllIlIIIII1l.Ill1lIll111().II1Il11l111II11IIl(var4);
      if (var5 != null) {
         var0.attr(I111II1l11.lI111lIlII1IIlllIl1I1ll11lIl, Boolean.TRUE);
         return (ChannelFuture)var3.call(new Object[]{var0, var5.getAddress(), var5.getPort()});
      } else {
         return (ChannelFuture)var3.call(new Object[]{var0, var1, var2});
      }
   }
}
