package io.netty.handler.proxy;

import io.netty.util.internal.ObjectUtil;
import io.netty.util.internal.StringUtil;
import java.net.SocketAddress;

public final class ProxyConnectionEvent {
   private final String protocol;
   private final String authScheme;
   private final SocketAddress proxyAddress;
   private final SocketAddress destinationAddress;
   private String strVal;

   public ProxyConnectionEvent(String var1, String var2, SocketAddress var3, SocketAddress var4) {
      this.protocol = (String)ObjectUtil.checkNotNull(var1, "protocol");
      this.authScheme = (String)ObjectUtil.checkNotNull(var2, "authScheme");
      this.proxyAddress = (SocketAddress)ObjectUtil.checkNotNull(var3, "proxyAddress");
      this.destinationAddress = (SocketAddress)ObjectUtil.checkNotNull(var4, "destinationAddress");
   }

   public String protocol() {
      return this.protocol;
   }

   public String authScheme() {
      return this.authScheme;
   }

   public <T extends SocketAddress> T proxyAddress() {
      return (T)this.proxyAddress;
   }

   public <T extends SocketAddress> T destinationAddress() {
      return (T)this.destinationAddress;
   }

   @Override
   public String toString() {
      if (this.strVal != null) {
         return this.strVal;
      }

      StringBuilder var1 = new StringBuilder(128)
         .append(StringUtil.simpleClassName(this))
         .append('(')
         .append(this.protocol)
         .append(", ")
         .append(this.authScheme)
         .append(", ")
         .append(this.proxyAddress)
         .append(" => ")
         .append(this.destinationAddress)
         .append(')');
      return this.strVal = var1.toString();
   }
}
