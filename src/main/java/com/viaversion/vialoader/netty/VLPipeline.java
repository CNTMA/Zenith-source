package com.viaversion.vialoader.netty;

import com.viaversion.vialoader.netty.viabedrock.DisconnectHandler;
import com.viaversion.vialoader.netty.viabedrock.RakNetMessageCodec;
import com.viaversion.viaversion.api.Via;
import com.viaversion.viaversion.api.connection.UserConnection;
import com.viaversion.viaversion.api.protocol.version.ProtocolVersion;
import com.viaversion.viaversion.api.protocol.version.VersionProvider;
import com.viaversion.viaversion.api.protocol.version.VersionType;
import io.netty.channel.ChannelHandler;
import io.netty.channel.ChannelHandlerContext;
import io.netty.channel.ChannelInboundHandlerAdapter;
import io.netty.channel.ChannelPipeline;
import net.raphimc.viabedrock.netty.BatchLengthCodec;
import net.raphimc.viabedrock.netty.PacketCodec;
import net.raphimc.vialegacy.netty.PreNettyLengthCodec;

public abstract class VLPipeline extends ChannelInboundHandlerAdapter {
   public static final String VIA_CODEC_NAME = "via-codec";
   public static final String VIALEGACY_PRE_NETTY_LENGTH_CODEC_NAME = "vialegacy-pre-netty-length-codec";
   public static final String VIABEDROCK_DISCONNECT_HANDLER_NAME = "viabedrock-disconnect-handler";
   public static final String VIABEDROCK_RAKNET_MESSAGE_CODEC_NAME = "viabedrock-raknet-message-codec";
   public static final String VIABEDROCK_PACKET_CODEC_NAME = "viabedrock-packet-codec";
   protected final UserConnection connection;
   protected final ProtocolVersion version;

   public VLPipeline(UserConnection var1) {
      this(var1, ((VersionProvider)Via.getManager().getProviders().get(VersionProvider.class)).getServerProtocol(var1));
   }

   public VLPipeline(UserConnection var1, ProtocolVersion var2) {
      this.connection = var1;
      this.version = var2;
   }

   public void handlerAdded(ChannelHandlerContext var1) {
      var1.pipeline().addBefore(this.packetCodecName(), "via-codec", this.createViaCodec());
      if (this.connection.isClientSide()) {
         ProtocolVersion var2 = ProtocolVersion.getProtocol(VersionType.RELEASE_INITIAL, 78);
         if (ProtocolVersion.isRegistered(var2.getVersionType(), var2.getOriginalVersion()) && this.version.olderThanOrEqualTo(var2)) {
            var1.pipeline().addBefore(this.lengthCodecName(), "vialegacy-pre-netty-length-codec", this.createViaLegacyPreNettyLengthCodec());
         } else if (this.version.getName().startsWith("Bedrock")) {
            var1.pipeline().addBefore(this.lengthCodecName(), "viabedrock-disconnect-handler", this.createViaBedrockDisconnectHandler());
            var1.pipeline().addBefore(this.lengthCodecName(), "viabedrock-raknet-message-codec", this.createViaBedrockRakNetMessageCodec());
            this.replaceLengthCodec(var1, this.createViaBedrockBatchLengthCodec());
            var1.pipeline().addBefore("via-codec", "viabedrock-packet-codec", this.createViaBedrockPacketCodec());
         }
      }
   }

   public void userEventTriggered(ChannelHandlerContext var1, Object var2) throws Exception {
      if (CompressionReorderEvent.INSTANCE.equals(var2)) {
         ChannelPipeline var3 = var1.pipeline();
         if (var3.names().indexOf(this.compressionCodecName()) > var3.names().indexOf("via-codec")) {
            var3.addAfter(this.compressionCodecName(), "via-codec", var3.remove("via-codec"));
         }
      }

      super.userEventTriggered(var1, var2);
   }

   protected ChannelHandler createViaCodec() {
      return new ViaCodec(this.connection);
   }

   protected ChannelHandler createViaLegacyPreNettyLengthCodec() {
      return new PreNettyLengthCodec(this.connection);
   }

   protected ChannelHandler createViaBedrockDisconnectHandler() {
      return new DisconnectHandler();
   }

   protected ChannelHandler createViaBedrockRakNetMessageCodec() {
      return new RakNetMessageCodec();
   }

   protected ChannelHandler createViaBedrockBatchLengthCodec() {
      return new BatchLengthCodec();
   }

   protected ChannelHandler createViaBedrockPacketCodec() {
      return new PacketCodec();
   }

   protected void replaceLengthCodec(ChannelHandlerContext var1, ChannelHandler var2) {
      var1.pipeline().replace(this.lengthCodecName(), this.lengthCodecName(), var2);
   }

   protected abstract String compressionCodecName();

   protected abstract String packetCodecName();

   protected abstract String lengthCodecName();
}
