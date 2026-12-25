package org.zenith.utility.mixin.network;

import io.netty.channel.Channel;
import io.netty.channel.ChannelPipeline;
import io.netty.handler.proxy.ProxyHandler;
import java.util.ArrayList;
import java.util.Map.Entry;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Unique;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
import org.zenith.I111II1l11;
import org.zenith.II1Il11l111II11IIl;
import org.zenith.lII1lll1l1lI1II1IIIllII;

@Mixin(targets = "net/minecraft/network/ClientConnection$1")
public class MixinClientConnectionChannelInit {
   @Inject(method = "initChannel(Lio/netty/channel/Channel;)zoomSetting", at = @At("TAIL"))
   private void zenith$addProxy(Channel var1, CallbackInfo var2) {
      if (!var1.hasAttr(I111II1l11.lI111lIlII1IIlllIl1I1ll11lIl) || !Boolean.TRUE.equals(var1.attr(I111II1l11.lI111lIlII1IIlllIl1I1ll11lIl).get())) {
         II1Il11l111II11IIl var3 = II1Il11l111II11IIl.l1I1IlllIlI();
         if (var3 != null && var3.I1lll11Il1l1lIllIll() != null) {
            lII1lll1l1lI1II1IIIllII var4 = var3.I1lll11Il1l1lIllIll();
            String var5 = var1.hasAttr(I111II1l11.Illl1III1I1IIIIlll1III11Ill) ? (String)var1.attr(I111II1l11.Illl1III1I1IIIIlll1III11Ill).get() : null;
            ProxyHandler var6 = var4.l11II11I1111I1l1IllII1l().HandRotationConfig(var5);
            if (var6 != null) {
               zenith$removeProxyHandlers(var1.pipeline());
               var1.pipeline().addFirst("zenith_proxy", var6);
            } else {
               ProxyHandler var7 = var4.createHandler();
               if (var7 != null) {
                  var1.pipeline().addFirst("zenith_proxy", var7);
               }
            }
         }
      }
   }

   @Unique
   private static void zenith$removeProxyHandlers(ChannelPipeline var0) {
      ArrayList var1 = new ArrayList();

      for (Entry var3 : var0) {
         if (var3.getValue() instanceof ProxyHandler) {
            var1.add((String)var3.getKey());
         }
      }

      for (String var5 : var1) {
         var0.remove(var5);
      }
   }
}
