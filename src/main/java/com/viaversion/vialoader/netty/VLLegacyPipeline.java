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
import net.raphimc.viabedrock.netty.BatchLengthCodec;
import net.raphimc.viabedrock.netty.PacketCodec;
import net.raphimc.vialegacy.netty.PreNettyLengthPrepender;
import net.raphimc.vialegacy.netty.PreNettyLengthRemover;

public abstract class VLLegacyPipeline extends ChannelInboundHandlerAdapter {
   public static final String VIA_DECODER_NAME = "via-decoder";
   public static final String VIA_ENCODER_NAME = "via-encoder";
   public static final String VIALEGACY_PRE_NETTY_LENGTH_PREPENDER_NAME = "vialegacy-pre-netty-length-prepender";
   public static final String VIALEGACY_PRE_NETTY_LENGTH_REMOVER_NAME = "vialegacy-pre-netty-length-remover";
   public static final String VIABEDROCK_DISCONNECT_HANDLER_NAME = "viabedrock-disconnect-handler";
   public static final String VIABEDROCK_RAKNET_MESSAGE_CODEC_NAME = "viabedrock-raknet-message-codec";
   public static final String VIABEDROCK_PACKET_CODEC_NAME = "viabedrock-packet-codec";
   protected final UserConnection connection;
   protected final ProtocolVersion version;

   public VLLegacyPipeline(UserConnection var1) {
      this(var1, ((VersionProvider)Via.getManager().getProviders().get(VersionProvider.class)).getServerProtocol(var1));
   }

   public VLLegacyPipeline(UserConnection var1, ProtocolVersion var2) {
      this.connection = var1;
      this.version = var2;
   }

   public void handlerAdded(ChannelHandlerContext var1) {
      var1.pipeline().addBefore(this.packetDecoderName(), "via-decoder", this.createViaDecoder());
      var1.pipeline().addBefore(this.packetEncoderName(), "via-encoder", this.createViaEncoder());
      if (this.connection.isClientSide()) {
         ProtocolVersion var2 = ProtocolVersion.getProtocol(VersionType.RELEASE_INITIAL, 78);
         if (ProtocolVersion.isRegistered(var2.getVersionType(), var2.getOriginalVersion()) && this.version.olderThanOrEqualTo(var2)) {
            var1.pipeline().addBefore(this.lengthSplitterName(), "vialegacy-pre-netty-length-prepender", this.createViaLegacyPreNettyLengthPrepender());
            var1.pipeline().addBefore(this.lengthPrependerName(), "vialegacy-pre-netty-length-remover", this.createViaLegacyPreNettyLengthRemover());
         } else if (this.version.getName().startsWith("Bedrock")) {
            var1.pipeline().addBefore(this.lengthSplitterName(), "viabedrock-disconnect-handler", this.createViaBedrockDisconnectHandler());
            var1.pipeline().addBefore(this.lengthSplitterName(), "viabedrock-raknet-message-codec", this.createViaBedrockRakNetMessageCodec());
            this.replaceLengthSplitter(var1, this.createViaBedrockBatchLengthCodec());
            var1.pipeline().remove(this.lengthPrependerName());
            var1.pipeline().addBefore("via-decoder", "viabedrock-packet-codec", this.createViaBedrockPacketCodec());
         }
      }
   }

   public void userEventTriggered(ChannelHandlerContext var1, Object var2) throws Exception {
      if (CompressionReorderEvent.INSTANCE.equals(var2)) {
         int var3 = var1.pipeline().names().indexOf(this.decompressName());
         if (var3 == -1) {
            return;
         }

         if (var3 > var1.pipeline().names().indexOf("via-decoder")) {
            ChannelHandler var4 = var1.pipeline().get("via-decoder");
            ChannelHandler var5 = var1.pipeline().get("via-encoder");
            var1.pipeline().remove(var4);
            var1.pipeline().remove(var5);
            var1.pipeline().addAfter(this.decompressName(), "via-decoder", var4);
            var1.pipeline().addAfter(this.compressName(), "via-encoder", var5);
         }
      }

      super.userEventTriggered(var1, var2);
   }

   protected ChannelHandler createViaDecoder() {
      return new ViaDecoder(this.connection);
   }

   protected ChannelHandler createViaEncoder() {
      return new ViaEncoder(this.connection);
   }

   protected ChannelHandler createViaLegacyPreNettyLengthPrepender() {
      return new PreNettyLengthPrepender(this.connection);
   }

   protected ChannelHandler createViaLegacyPreNettyLengthRemover() {
      return new PreNettyLengthRemover(this.connection);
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

   protected void replaceLengthSplitter(ChannelHandlerContext var1, ChannelHandler var2) {
      var1.pipeline().replace(this.lengthSplitterName(), this.lengthSplitterName(), var2);
   }

   protected abstract String decompressName();

   protected abstract String compressName();

   protected abstract String packetDecoderName();

   protected abstract String packetEncoderName();

   protected abstract String lengthSplitterName();

   protected abstract String lengthPrependerName();
}
