package com.viaversion.vialoader.util;

import com.viaversion.viaversion.api.protocol.version.ProtocolVersion;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class ProtocolVersionList {
   public static List<ProtocolVersion> getProtocolsNewToOld() {
      ArrayList var0 = new ArrayList(ProtocolVersion.getProtocols());
      Collections.reverse(var0);
      return Collections.unmodifiableList(var0);
   }
}
