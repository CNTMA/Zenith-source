package com.viaversion.viafabricplus.protocoltranslator.netty;

import com.viaversion.viafabricplus.ViaFabricPlusImpl;
import com.viaversion.viafabricplus.settings.impl.GeneralSettings;
import com.viaversion.viafabricplus.util.ChatUtil;
import com.viaversion.viaversion.api.connection.UserConnection;
import com.viaversion.viaversion.exception.CancelCodecException;
import com.viaversion.viaversion.platform.ViaDecodeHandler;
import io.netty.channel.ChannelHandlerContext;
import net.minecraft.class_124;
import net.minecraft.class_2561;

public final class ViaFabricPlusDecoder extends ViaDecodeHandler {
   public ViaFabricPlusDecoder(UserConnection connection) {
      super(connection);
   }

   public void channelRead(ChannelHandlerContext ctx, Object msg) throws Exception {
      try {
         super.channelRead(ctx, msg);
      } catch (Throwable e) {
         if (e instanceof CancelCodecException) {
            return;
         }

         int mode = GeneralSettings.INSTANCE.ignorePacketTranslationErrors.getIndex();
         if (mode <= 0) {
            throw e;
         }

         ViaFabricPlusImpl.INSTANCE.getLogger().error("Error occurred while decoding packet in ViaFabricPlus decoder", e);
         if (mode == 1) {
            ChatUtil.sendPrefixedMessage(class_2561.method_43471("translation.viafabricplus.packet_error").method_27692(class_124.field_1061));
         }
      }
   }
}
