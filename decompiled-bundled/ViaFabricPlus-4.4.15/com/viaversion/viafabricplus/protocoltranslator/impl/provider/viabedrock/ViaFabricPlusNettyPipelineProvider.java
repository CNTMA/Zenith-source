package com.viaversion.viafabricplus.protocoltranslator.impl.provider.viabedrock;

import com.viaversion.viaversion.api.connection.UserConnection;
import io.netty.channel.Channel;
import javax.crypto.SecretKey;
import net.raphimc.viabedrock.netty.CompressionCodec;
import net.raphimc.viabedrock.netty.raknet.AesEncryptionCodec;
import net.raphimc.viabedrock.protocol.data.enums.bedrock.generated.PacketCompressionAlgorithm;
import net.raphimc.viabedrock.protocol.provider.NettyPipelineProvider;

public final class ViaFabricPlusNettyPipelineProvider extends NettyPipelineProvider {
   public void enableCompression(UserConnection user, PacketCompressionAlgorithm preferredCompressionAlgorithm, int threshold) {
      Channel channel = user.getChannel();
      if (!channel.pipeline().names().contains("compress")) {
         channel.pipeline().addBefore("splitter", "compress", new CompressionCodec(preferredCompressionAlgorithm, threshold));
      } else {
         channel.pipeline().replace("compress", "compress", new CompressionCodec(preferredCompressionAlgorithm, threshold));
      }
   }

   public void enableEncryption(UserConnection user, SecretKey key) {
      Channel channel = user.getChannel();
      if (channel.pipeline().names().contains("encrypt")) {
         throw new IllegalStateException("Encryption already enabled");
      }

      if (channel.pipeline().get("viabedrock-raknet-message-codec") != null) {
         try {
            channel.pipeline().addAfter("viabedrock-raknet-message-codec", "encrypt", new AesEncryptionCodec(key));
         } catch (Throwable e) {
            throw new RuntimeException(e);
         }
      }
   }
}
