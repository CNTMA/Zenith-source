package io.netty.handler.proxy;

import io.netty.buffer.ByteBuf;
import io.netty.buffer.Unpooled;
import io.netty.channel.ChannelHandlerContext;
import io.netty.channel.ChannelInboundHandler;
import io.netty.channel.ChannelOutboundHandler;
import io.netty.channel.ChannelPipeline;
import io.netty.channel.ChannelPromise;
import io.netty.handler.codec.base64.Base64;
import io.netty.handler.codec.http.DefaultFullHttpRequest;
import io.netty.handler.codec.http.DefaultHttpHeadersFactory;
import io.netty.handler.codec.http.HttpClientCodec;
import io.netty.handler.codec.http.HttpHeaderNames;
import io.netty.handler.codec.http.HttpHeaders;
import io.netty.handler.codec.http.HttpMethod;
import io.netty.handler.codec.http.HttpResponse;
import io.netty.handler.codec.http.HttpResponseStatus;
import io.netty.handler.codec.http.HttpUtil;
import io.netty.handler.codec.http.HttpVersion;
import io.netty.handler.codec.http.LastHttpContent;
import io.netty.util.AsciiString;
import io.netty.util.CharsetUtil;
import io.netty.util.internal.ObjectUtil;
import java.net.InetSocketAddress;
import java.net.SocketAddress;

public final class HttpProxyHandler extends ProxyHandler {
   private static final String PROTOCOL = "http";
   private static final String AUTH_BASIC = "basic";
   private final HttpProxyHandler.HttpClientCodecWrapper codecWrapper = new HttpProxyHandler.HttpClientCodecWrapper();
   private final String username;
   private final String password;
   private final CharSequence authorization;
   private final HttpHeaders outboundHeaders;
   private final boolean ignoreDefaultPortsInConnectHostHeader;
   private HttpResponseStatus status;
   private HttpHeaders inboundHeaders;

   public HttpProxyHandler(SocketAddress var1) {
      this(var1, null);
   }

   public HttpProxyHandler(SocketAddress var1, HttpHeaders var2) {
      this(var1, var2, false);
   }

   public HttpProxyHandler(SocketAddress var1, HttpHeaders var2, boolean var3) {
      super(var1);
      this.username = null;
      this.password = null;
      this.authorization = null;
      this.outboundHeaders = var2;
      this.ignoreDefaultPortsInConnectHostHeader = var3;
   }

   public HttpProxyHandler(SocketAddress var1, String var2, String var3) {
      this(var1, var2, var3, null);
   }

   public HttpProxyHandler(SocketAddress var1, String var2, String var3, HttpHeaders var4) {
      this(var1, var2, var3, var4, false);
   }

   public HttpProxyHandler(SocketAddress var1, String var2, String var3, HttpHeaders var4, boolean var5) {
      super(var1);
      this.username = (String)ObjectUtil.checkNotNull(var2, "username");
      this.password = (String)ObjectUtil.checkNotNull(var3, "password");
      ByteBuf var6 = Unpooled.copiedBuffer(var2 + ':' + var3, CharsetUtil.UTF_8);

      ByteBuf var7;
      try {
         var7 = Base64.encode(var6, false);
      } finally {
         var6.release();
      }

      try {
         this.authorization = new AsciiString("Basic " + var7.toString(CharsetUtil.US_ASCII));
      } finally {
         var7.release();
      }

      this.outboundHeaders = var4;
      this.ignoreDefaultPortsInConnectHostHeader = var5;
   }

   @Override
   public String protocol() {
      return "http";
   }

   @Override
   public String authScheme() {
      return this.authorization != null ? "basic" : "none";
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
      var2.addBefore(var3, null, this.codecWrapper);
   }

   @Override
   protected void removeEncoder(ChannelHandlerContext var1) throws Exception {
      this.codecWrapper.codec.removeOutboundHandler();
   }

   @Override
   protected void removeDecoder(ChannelHandlerContext var1) throws Exception {
      this.codecWrapper.codec.removeInboundHandler();
   }

   @Override
   protected Object newInitialMessage(ChannelHandlerContext var1) throws Exception {
      InetSocketAddress var2 = this.destinationAddress();
      String var3 = HttpUtil.formatHostnameForHttp(var2);
      int var4 = var2.getPort();
      String var5 = var3 + ":" + var4;
      String var6 = !this.ignoreDefaultPortsInConnectHostHeader || var4 != 80 && var4 != 443 ? var5 : var3;
      DefaultHttpHeadersFactory var7 = DefaultHttpHeadersFactory.headersFactory().withValidation(false);
      DefaultFullHttpRequest var8 = new DefaultFullHttpRequest(HttpVersion.HTTP_1_1, HttpMethod.CONNECT, var5, Unpooled.EMPTY_BUFFER, var7, var7);
      var8.headers().set(HttpHeaderNames.HOST, var6);
      if (this.authorization != null) {
         var8.headers().set(HttpHeaderNames.PROXY_AUTHORIZATION, this.authorization);
      }

      if (this.outboundHeaders != null) {
         var8.headers().add(this.outboundHeaders);
      }

      return var8;
   }

   @Override
   protected boolean handleResponse(ChannelHandlerContext var1, Object var2) throws Exception {
      if (var2 instanceof HttpResponse) {
         if (this.status != null) {
            throw new HttpProxyHandler.HttpProxyConnectException(this.exceptionMessage("too many responses"), null);
         }

         HttpResponse var3 = (HttpResponse)var2;
         this.status = var3.status();
         this.inboundHeaders = var3.headers();
      }

      boolean var4 = var2 instanceof LastHttpContent;
      if (var4) {
         if (this.status == null) {
            throw new HttpProxyHandler.HttpProxyConnectException(this.exceptionMessage("missing response"), this.inboundHeaders);
         }

         if (this.status.code() != 200) {
            throw new HttpProxyHandler.HttpProxyConnectException(this.exceptionMessage("status: " + this.status), this.inboundHeaders);
         }
      }

      return var4;
   }

   public static final class HttpClientCodecWrapper implements ChannelInboundHandler, ChannelOutboundHandler {
      final HttpClientCodec codec = new HttpClientCodec();

      private HttpClientCodecWrapper() {
      }

      public void handlerAdded(ChannelHandlerContext var1) throws Exception {
         this.codec.handlerAdded(var1);
      }

      public void handlerRemoved(ChannelHandlerContext var1) throws Exception {
         this.codec.handlerRemoved(var1);
      }

      public void exceptionCaught(ChannelHandlerContext var1, Throwable var2) throws Exception {
         this.codec.exceptionCaught(var1, var2);
      }

      public void channelRegistered(ChannelHandlerContext var1) throws Exception {
         this.codec.channelRegistered(var1);
      }

      public void channelUnregistered(ChannelHandlerContext var1) throws Exception {
         this.codec.channelUnregistered(var1);
      }

      public void channelActive(ChannelHandlerContext var1) throws Exception {
         this.codec.channelActive(var1);
      }

      public void channelInactive(ChannelHandlerContext var1) throws Exception {
         this.codec.channelInactive(var1);
      }

      public void channelRead(ChannelHandlerContext var1, Object var2) throws Exception {
         this.codec.channelRead(var1, var2);
      }

      public void channelReadComplete(ChannelHandlerContext var1) throws Exception {
         this.codec.channelReadComplete(var1);
      }

      public void userEventTriggered(ChannelHandlerContext var1, Object var2) throws Exception {
         this.codec.userEventTriggered(var1, var2);
      }

      public void channelWritabilityChanged(ChannelHandlerContext var1) throws Exception {
         this.codec.channelWritabilityChanged(var1);
      }

      public void bind(ChannelHandlerContext var1, SocketAddress var2, ChannelPromise var3) throws Exception {
         this.codec.bind(var1, var2, var3);
      }

      public void connect(ChannelHandlerContext var1, SocketAddress var2, SocketAddress var3, ChannelPromise var4) throws Exception {
         this.codec.connect(var1, var2, var3, var4);
      }

      public void disconnect(ChannelHandlerContext var1, ChannelPromise var2) throws Exception {
         this.codec.disconnect(var1, var2);
      }

      public void close(ChannelHandlerContext var1, ChannelPromise var2) throws Exception {
         this.codec.close(var1, var2);
      }

      public void deregister(ChannelHandlerContext var1, ChannelPromise var2) throws Exception {
         this.codec.deregister(var1, var2);
      }

      public void read(ChannelHandlerContext var1) throws Exception {
         this.codec.read(var1);
      }

      public void write(ChannelHandlerContext var1, Object var2, ChannelPromise var3) throws Exception {
         this.codec.write(var1, var2, var3);
      }

      public void flush(ChannelHandlerContext var1) throws Exception {
         this.codec.flush(var1);
      }
   }

   public static final class HttpProxyConnectException extends ProxyConnectException {
      private static final long serialVersionUID = -8824334609292146066L;
      private final HttpHeaders headers;

      public HttpProxyConnectException(String var1, HttpHeaders var2) {
         super(var1);
         this.headers = var2;
      }

      public HttpHeaders headers() {
         return this.headers;
      }
   }
}
