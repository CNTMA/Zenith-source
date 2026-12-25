package com.viaversion.vialoader.netty.viabedrock;

import io.netty.channel.ChannelHandlerContext;
import io.netty.channel.ChannelOutboundHandlerAdapter;
import io.netty.channel.ChannelPromise;

public class DisconnectHandler extends ChannelOutboundHandlerAdapter {
   private boolean calledDisconnect = false;

   public void close(ChannelHandlerContext var1, ChannelPromise var2) throws Exception {
      if (var1.channel().isActive() && !this.calledDisconnect) {
         this.calledDisconnect = true;
         var1.disconnect(var2);
      } else {
         super.close(var1, var2);
      }
   }
}
