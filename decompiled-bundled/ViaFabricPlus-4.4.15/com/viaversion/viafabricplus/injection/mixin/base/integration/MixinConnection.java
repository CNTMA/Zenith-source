package com.viaversion.viafabricplus.injection.mixin.base.integration;

import com.viaversion.viafabricplus.ViaFabricPlusImpl;
import com.viaversion.viafabricplus.settings.impl.DebugSettings;
import com.viaversion.viaversion.platform.ViaChannelInitializer;
import io.netty.channel.ChannelHandlerContext;
import io.netty.channel.SimpleChannelInboundHandler;
import java.net.ConnectException;
import java.net.SocketException;
import net.minecraft.class_2535;
import net.minecraft.class_2596;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(class_2535.class)
public abstract class MixinConnection extends SimpleChannelInboundHandler<class_2596<?>> {
   @Inject(method = "exceptionCaught", at = @At("HEAD"))
   private void printNetworkingErrors(ChannelHandlerContext context, Throwable ex, CallbackInfo ci) {
      if ((Boolean)DebugSettings.INSTANCE.printNetworkingErrorsToLogs.getValue()) {
         if (ex instanceof SocketException || ex instanceof ConnectException) {
            return;
         }

         ViaFabricPlusImpl.INSTANCE.getLogger().error("An exception occurred while handling a packet", ex);
      }
   }

   public void userEventTriggered(ChannelHandlerContext ctx, Object evt) throws Exception {
      if (evt.getClass().getName().equals("me.steinborn.krypton.mod.shared.misc.KryptonPipelineEvent") && evt.toString().equals("COMPRESSION_ENABLED")) {
         ViaChannelInitializer.reorderPipeline(ctx.pipeline(), "compress", "decompress");
         ViaFabricPlusImpl.INSTANCE
            .getLogger()
            .warn(
               "ViaFabricPlus has detected that the Krypton mod is installed. Please note that Krypton is mostly snake oil on the client side, and it is not recommended to use it."
            );
      } else {
         super.userEventTriggered(ctx, evt);
      }
   }
}
