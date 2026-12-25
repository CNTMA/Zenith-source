package io.netty.handler.codec.socks;

import io.netty.buffer.ByteBuf;
import io.netty.buffer.ByteBufUtil;
import io.netty.channel.ChannelHandlerContext;
import io.netty.handler.codec.ReplayingDecoder;
import io.netty.util.CharsetUtil;
import io.netty.util.NetUtil;
import java.util.List;

public class SocksCmdRequestDecoder extends ReplayingDecoder<SocksCmdRequestDecoder.State> {
   private SocksCmdType cmdType;
   private SocksAddressType addressType;

   public SocksCmdRequestDecoder() {
      super(SocksCmdRequestDecoder.State.CHECK_PROTOCOL_VERSION);
   }

   protected void decode(ChannelHandlerContext var1, ByteBuf var2, List<Object> var3) throws Exception {
      label22:
      switch ((SocksCmdRequestDecoder.State)this.state()) {
         case CHECK_PROTOCOL_VERSION:
            if (var2.readByte() != SocksProtocolVersion.SOCKS5.byteValue()) {
               var3.add(SocksCommonUtils.UNKNOWN_SOCKS_REQUEST);
               break;
            } else {
               this.checkpoint(SocksCmdRequestDecoder.State.READ_CMD_HEADER);
            }
         case READ_CMD_HEADER:
            this.cmdType = SocksCmdType.valueOf(var2.readByte());
            var2.skipBytes(1);
            this.addressType = SocksAddressType.valueOf(var2.readByte());
            this.checkpoint(SocksCmdRequestDecoder.State.READ_CMD_ADDRESS);
         case READ_CMD_ADDRESS:
            switch (this.addressType) {
               case IPv4:
                  String var8 = NetUtil.intToIpAddress(ByteBufUtil.readIntBE(var2));
                  int var10 = ByteBufUtil.readUnsignedShortBE(var2);
                  var3.add(new SocksCmdRequest(this.cmdType, this.addressType, var8, var10));
                  break label22;
               case DOMAIN:
                  byte var7 = var2.readByte();
                  String var9 = var2.readString(var7, CharsetUtil.US_ASCII);
                  int var11 = ByteBufUtil.readUnsignedShortBE(var2);
                  var3.add(new SocksCmdRequest(this.cmdType, this.addressType, var9, var11));
                  break label22;
               case IPv6:
                  byte[] var4 = new byte[16];
                  var2.readBytes(var4);
                  String var5 = SocksCommonUtils.ipv6toStr(var4);
                  int var6 = ByteBufUtil.readUnsignedShortBE(var2);
                  var3.add(new SocksCmdRequest(this.cmdType, this.addressType, var5, var6));
                  break label22;
               case UNKNOWN:
                  var3.add(SocksCommonUtils.UNKNOWN_SOCKS_REQUEST);
                  break label22;
               default:
                  throw new Error("Unexpected address type: " + this.addressType);
            }
         default:
            throw new Error("Unexpected request decoder type: " + this.state());
      }

      var1.pipeline().remove(this);
   }

   public enum State {
      CHECK_PROTOCOL_VERSION,
      READ_CMD_HEADER,
      READ_CMD_ADDRESS;
   }
}
