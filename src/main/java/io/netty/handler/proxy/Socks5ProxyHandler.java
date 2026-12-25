package io.netty.handler.proxy;

import io.netty.channel.ChannelHandlerContext;
import io.netty.channel.ChannelPipeline;
import io.netty.handler.codec.socksx.v5.DefaultSocks5CommandRequest;
import io.netty.handler.codec.socksx.v5.DefaultSocks5InitialRequest;
import io.netty.handler.codec.socksx.v5.DefaultSocks5PasswordAuthRequest;
import io.netty.handler.codec.socksx.v5.DefaultSocks5PrivateAuthRequest;
import io.netty.handler.codec.socksx.v5.Socks5AddressType;
import io.netty.handler.codec.socksx.v5.Socks5AuthMethod;
import io.netty.handler.codec.socksx.v5.Socks5ClientEncoder;
import io.netty.handler.codec.socksx.v5.Socks5CommandResponse;
import io.netty.handler.codec.socksx.v5.Socks5CommandResponseDecoder;
import io.netty.handler.codec.socksx.v5.Socks5CommandStatus;
import io.netty.handler.codec.socksx.v5.Socks5CommandType;
import io.netty.handler.codec.socksx.v5.Socks5InitialRequest;
import io.netty.handler.codec.socksx.v5.Socks5InitialResponse;
import io.netty.handler.codec.socksx.v5.Socks5InitialResponseDecoder;
import io.netty.handler.codec.socksx.v5.Socks5PasswordAuthResponse;
import io.netty.handler.codec.socksx.v5.Socks5PasswordAuthResponseDecoder;
import io.netty.handler.codec.socksx.v5.Socks5PasswordAuthStatus;
import io.netty.handler.codec.socksx.v5.Socks5PrivateAuthResponse;
import io.netty.handler.codec.socksx.v5.Socks5PrivateAuthResponseDecoder;
import io.netty.handler.codec.socksx.v5.Socks5PrivateAuthStatus;
import io.netty.util.NetUtil;
import io.netty.util.internal.StringUtil;
import java.net.InetSocketAddress;
import java.net.SocketAddress;
import java.util.Arrays;
import java.util.Collections;

public final class Socks5ProxyHandler extends ProxyHandler {
   private static final String PROTOCOL = "socks5";
   private static final String AUTH_PASSWORD = "password";
   private static final String AUTH_PRIVATE = "private";
   private static final byte NO_PRIVATE_AUTH_METHOD = Socks5AuthMethod.NO_AUTH.byteValue();
   private static final Socks5InitialRequest INIT_REQUEST_NO_AUTH = new DefaultSocks5InitialRequest(Collections.singletonList(Socks5AuthMethod.NO_AUTH));
   private static final Socks5InitialRequest INIT_REQUEST_PASSWORD = new DefaultSocks5InitialRequest(
      Arrays.asList(Socks5AuthMethod.NO_AUTH, Socks5AuthMethod.PASSWORD)
   );
   private final String username;
   private final String password;
   private final byte privateAuthMethod;
   private final byte[] privateToken;
   private final Socks5ClientEncoder clientEncoder;
   private String decoderName;
   private String encoderName;

   public Socks5ProxyHandler(SocketAddress var1) {
      this(var1, null, null);
   }

   public Socks5ProxyHandler(SocketAddress var1, String var2, String var3) {
      super(var1);
      if (var2 != null && var2.isEmpty()) {
         var2 = null;
      }

      if (var3 != null && var3.isEmpty()) {
         var3 = null;
      }

      this.username = var2;
      this.password = var3;
      this.privateToken = null;
      this.privateAuthMethod = NO_PRIVATE_AUTH_METHOD;
      this.clientEncoder = Socks5ClientEncoder.DEFAULT;
   }

   public Socks5ProxyHandler(SocketAddress var1, byte var2, byte[] var3, Socks5ClientEncoder var4) {
      super(var1);
      if (!Socks5AuthMethod.isPrivateMethod((byte)var2)) {
         throw new IllegalArgumentException("privateAuthMethod: " + (var2 & 0xFF) + " (expected: 0x80-0xFE)");
      }

      this.username = this.password = null;
      this.privateToken = var3;
      this.privateAuthMethod = (byte)var2;
      this.clientEncoder = var4 != null ? var4 : Socks5ClientEncoder.DEFAULT;
   }

   @Override
   public String protocol() {
      return "socks5";
   }

   @Override
   public String authScheme() {
      Socks5AuthMethod var1 = this.socksAuthMethod();
      if (Socks5AuthMethod.isPrivateMethod(var1.byteValue())) {
         return "private";
      } else {
         return var1 == Socks5AuthMethod.PASSWORD ? "password" : "none";
      }
   }

   public String username() {
      return this.username;
   }

   public String password() {
      return this.password;
   }

   @Override
   protected void addCodec(ChannelHandlerContext var1) throws Exception {
      ChannelPipeline var2 = var1.pipeline();
      String var3 = var1.name();
      Socks5InitialResponseDecoder var4 = new Socks5InitialResponseDecoder();
      var2.addBefore(var3, null, var4);
      this.decoderName = var2.context(var4).name();
      this.encoderName = this.decoderName + ".encoder";
      var2.addBefore(var3, this.encoderName, this.clientEncoder);
   }

   @Override
   protected void removeEncoder(ChannelHandlerContext var1) throws Exception {
      var1.pipeline().remove(this.encoderName);
   }

   @Override
   protected void removeDecoder(ChannelHandlerContext var1) throws Exception {
      ChannelPipeline var2 = var1.pipeline();
      if (var2.context(this.decoderName) != null) {
         var2.remove(this.decoderName);
      }
   }

   @Override
   protected Object newInitialMessage(ChannelHandlerContext var1) throws Exception {
      Socks5AuthMethod var2 = this.socksAuthMethod();
      if (var2 == Socks5AuthMethod.PASSWORD) {
         return INIT_REQUEST_PASSWORD;
      } else {
         return Socks5AuthMethod.isPrivateMethod(var2.byteValue())
            ? new DefaultSocks5InitialRequest(Arrays.asList(Socks5AuthMethod.NO_AUTH, var2))
            : INIT_REQUEST_NO_AUTH;
      }
   }

   @Override
   protected boolean handleResponse(ChannelHandlerContext var1, Object var2) throws Exception {
      if (var2 instanceof Socks5InitialResponse) {
         Socks5InitialResponse var8 = (Socks5InitialResponse)var2;
         Socks5AuthMethod var4 = this.socksAuthMethod();
         Socks5AuthMethod var5 = var8.authMethod();
         if (var5 != Socks5AuthMethod.NO_AUTH && var5 != var4 && !Socks5AuthMethod.isPrivateMethod(var5.byteValue())) {
            throw new ProxyConnectException(this.exceptionMessage("unexpected authMethod: " + var8.authMethod()));
         }

         if (var5 == Socks5AuthMethod.NO_AUTH) {
            this.sendConnectCommand(var1);
         } else if (var5 == Socks5AuthMethod.PASSWORD) {
            var1.pipeline().replace(this.decoderName, this.decoderName, new Socks5PasswordAuthResponseDecoder());
            this.sendToProxyServer(new DefaultSocks5PasswordAuthRequest(this.username != null ? this.username : "", this.password != null ? this.password : ""));
         } else {
            if (!Socks5AuthMethod.isPrivateMethod(var5.byteValue())) {
               throw new Error("Unexpected authMethod: " + var5);
            }

            var1.pipeline().replace(this.decoderName, this.decoderName, new Socks5PrivateAuthResponseDecoder());
            this.sendToProxyServer(new DefaultSocks5PrivateAuthRequest(this.privateToken));
         }

         return false;
      } else if (var2 instanceof Socks5PasswordAuthResponse) {
         Socks5PasswordAuthResponse var7 = (Socks5PasswordAuthResponse)var2;
         if (var7.status() != Socks5PasswordAuthStatus.SUCCESS) {
            throw new ProxyConnectException(this.exceptionMessage("authStatus: " + var7.status()));
         }

         this.sendConnectCommand(var1);
         return false;
      } else if (var2 instanceof Socks5PrivateAuthResponse) {
         Socks5PrivateAuthResponse var6 = (Socks5PrivateAuthResponse)var2;
         if (var6.status() != Socks5PrivateAuthStatus.SUCCESS) {
            throw new ProxyConnectException(this.exceptionMessage("privateAuthStatus: " + var6.status()));
         }

         this.sendConnectCommand(var1);
         return false;
      } else {
         Socks5CommandResponse var3 = (Socks5CommandResponse)var2;
         if (var3.status() != Socks5CommandStatus.SUCCESS) {
            throw new ProxyConnectException(this.exceptionMessage("status: " + var3.status()));
         } else {
            return true;
         }
      }
   }

   private Socks5AuthMethod socksAuthMethod() {
      Socks5AuthMethod var1;
      if (this.privateToken != null && this.privateToken.length > 0) {
         var1 = new Socks5AuthMethod(this.privateAuthMethod & 255, "PRIVATE_" + (this.privateAuthMethod & 0xFF));
      } else if (this.username == null && this.password == null) {
         var1 = Socks5AuthMethod.NO_AUTH;
      } else {
         var1 = Socks5AuthMethod.PASSWORD;
      }

      return var1;
   }

   private void sendConnectCommand(ChannelHandlerContext var1) throws Exception {
      InetSocketAddress var2 = this.destinationAddress();
      Socks5AddressType var3;
      String var4;
      if (var2.isUnresolved()) {
         var3 = Socks5AddressType.DOMAIN;
         var4 = var2.getHostString();
      } else {
         var4 = var2.getAddress().getHostAddress();
         if (NetUtil.isValidIpV4Address(var4)) {
            var3 = Socks5AddressType.IPv4;
         } else {
            if (!NetUtil.isValidIpV6Address(var4)) {
               throw new ProxyConnectException(this.exceptionMessage("unknown address type: " + StringUtil.simpleClassName(var4)));
            }

            var3 = Socks5AddressType.IPv6;
         }
      }

      var1.pipeline().replace(this.decoderName, this.decoderName, new Socks5CommandResponseDecoder());
      this.sendToProxyServer(new DefaultSocks5CommandRequest(Socks5CommandType.CONNECT, var3, var4, var2.getPort()));
   }
}
