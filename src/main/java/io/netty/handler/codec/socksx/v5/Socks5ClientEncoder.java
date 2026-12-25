package io.netty.handler.codec.socksx.v5;

import io.netty.buffer.ByteBuf;
import io.netty.buffer.ByteBufUtil;
import io.netty.channel.ChannelHandlerContext;
import io.netty.channel.ChannelHandler.Sharable;
import io.netty.handler.codec.EncoderException;
import io.netty.handler.codec.MessageToByteEncoder;
import io.netty.util.internal.ObjectUtil;
import io.netty.util.internal.StringUtil;
import java.util.List;
import java.util.RandomAccess;

@Sharable
public class Socks5ClientEncoder extends MessageToByteEncoder<Socks5Message> {
   public static final Socks5ClientEncoder DEFAULT = new Socks5ClientEncoder();
   private final Socks5AddressEncoder addressEncoder;

   protected Socks5ClientEncoder() {
      this(Socks5AddressEncoder.DEFAULT);
   }

   public Socks5ClientEncoder(Socks5AddressEncoder var1) {
      super(Socks5Message.class);
      this.addressEncoder = (Socks5AddressEncoder)ObjectUtil.checkNotNull(var1, "addressEncoder");
   }

   protected final Socks5AddressEncoder addressEncoder() {
      return this.addressEncoder;
   }

   protected void encode(ChannelHandlerContext var1, Socks5Message var2, ByteBuf var3) throws Exception {
      if (var2 instanceof Socks5InitialRequest) {
         encodeAuthMethodRequest((Socks5InitialRequest)var2, var3);
      } else if (var2 instanceof Socks5PasswordAuthRequest) {
         encodePasswordAuthRequest((Socks5PasswordAuthRequest)var2, var3);
      } else if (var2 instanceof Socks5PrivateAuthRequest) {
         encodePrivateAuthRequest((Socks5PrivateAuthRequest)var2, var3);
      } else {
         if (!(var2 instanceof Socks5CommandRequest)) {
            throw new EncoderException("unsupported message type: " + StringUtil.simpleClassName(var2));
         }

         this.encodeCommandRequest((Socks5CommandRequest)var2, var3);
      }
   }

   private static void encodeAuthMethodRequest(Socks5InitialRequest var0, ByteBuf var1) {
      var1.writeByte(var0.version().byteValue());
      List var2 = var0.authMethods();
      int var3 = var2.size();
      var1.writeByte(var3);
      if (var2 instanceof RandomAccess) {
         for (int var4 = 0; var4 < var3; var4++) {
            var1.writeByte(((Socks5AuthMethod)var2.get(var4)).byteValue());
         }
      } else {
         for (Socks5AuthMethod var5 : var2) {
            var1.writeByte(var5.byteValue());
         }
      }
   }

   private static void encodePasswordAuthRequest(Socks5PasswordAuthRequest var0, ByteBuf var1) {
      var1.writeByte(1);
      String var2 = var0.username();
      var1.writeByte(var2.length());
      ByteBufUtil.writeAscii(var1, var2);
      String var3 = var0.password();
      var1.writeByte(var3.length());
      ByteBufUtil.writeAscii(var1, var3);
   }

   private static void encodePrivateAuthRequest(Socks5PrivateAuthRequest var0, ByteBuf var1) {
      byte[] var2 = var0.privateToken();
      var1.writeByte(1);
      var1.writeByte(var2.length);
      var1.writeBytes(var2);
   }

   private void encodeCommandRequest(Socks5CommandRequest var1, ByteBuf var2) throws Exception {
      var2.writeByte(var1.version().byteValue());
      var2.writeByte(var1.type().byteValue());
      var2.writeByte(0);
      Socks5AddressType var3 = var1.dstAddrType();
      var2.writeByte(var3.byteValue());
      this.addressEncoder.encodeAddress(var3, var1.dstAddr(), var2);
      ByteBufUtil.writeShortBE(var2, var1.dstPort());
   }
}
