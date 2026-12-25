package com.viaversion.viafabricplus.features.limitation.max_chat_length;

import com.viaversion.viafabricplus.injection.access.base.IConnection;
import com.viaversion.viafabricplus.protocoltranslator.ProtocolTranslator;
import com.viaversion.viaversion.api.protocol.version.ProtocolVersion;
import net.minecraft.class_310;
import net.minecraft.class_634;
import net.raphimc.viabedrock.api.BedrockProtocolVersion;
import net.raphimc.vialegacy.api.LegacyProtocolVersion;
import net.raphimc.vialegacy.protocol.classic.c0_30cpetoc0_28_30.data.ClassicProtocolExtension;
import net.raphimc.vialegacy.protocol.classic.c0_30cpetoc0_28_30.storage.ExtensionProtocolMetadataStorage;

public final class MaxChatLength {
   public static final int MAX_CHAT_LENGTH_LATEST = 256;

   public static int getChatLength() {
      if (ProtocolTranslator.getTargetVersion().olderThanOrEqualTo(LegacyProtocolVersion.c0_28toc0_30)) {
         class_634 handler = class_310.method_1551().method_1562();
         ExtensionProtocolMetadataStorage extensionProtocol = (ExtensionProtocolMetadataStorage)((IConnection)handler.method_48296())
            .viaFabricPlus$getUserConnection()
            .get(ExtensionProtocolMetadataStorage.class);
         return extensionProtocol != null && extensionProtocol.hasServerExtension(ClassicProtocolExtension.LONGER_MESSAGES, new int[0])
            ? 65534
            : 64 - (class_310.method_1551().method_1548().method_1676().length() + 2);
      } else if (ProtocolTranslator.getTargetVersion().equals(BedrockProtocolVersion.bedrockLatest)) {
         return 512;
      } else {
         return ProtocolTranslator.getTargetVersion().olderThanOrEqualTo(ProtocolVersion.v1_9_3) ? 100 : 256;
      }
   }
}
