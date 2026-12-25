package com.viaversion.vialoader.impl.viaversion;

import com.viaversion.viaversion.api.platform.ViaInjector;
import com.viaversion.viaversion.api.protocol.version.ProtocolVersion;
import com.viaversion.viaversion.libs.fastutil.objects.ObjectLinkedOpenHashSet;
import com.viaversion.viaversion.libs.gson.JsonObject;
import java.util.SortedSet;

public class VLInjector implements ViaInjector {
   public void inject() {
   }

   public void uninject() {
   }

   public ProtocolVersion getServerProtocolVersion() {
      return this.getServerProtocolVersions().first();
   }

   public SortedSet<ProtocolVersion> getServerProtocolVersions() {
      ObjectLinkedOpenHashSet var1 = new ObjectLinkedOpenHashSet();
      var1.addAll(ProtocolVersion.getProtocols());
      return var1;
   }

   public String getEncoderName() {
      return "via-codec";
   }

   public String getDecoderName() {
      return "via-codec";
   }

   public JsonObject getDump() {
      return new JsonObject();
   }
}
