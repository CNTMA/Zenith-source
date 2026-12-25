package org.zenith.client.screens.nlgui.cloud;

import com.google.gson.JsonArray;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.google.gson.JsonParser;
import java.io.File;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.UUID;
import org.zenith.II1Il11l111II11IIl;
import org.zenith.StoreManager;

public final class CloudLibrary {
   private static final String FILE_NAME = "cloud-library.json";
   private static final int MAX_ENTRIES = 512;
   private final Map<UUID, StoreManager.IllI1l1l1> entries = new LinkedHashMap<>();
   private final File file = new File(II1Il11l111II11IIl.lIIl11l111lIIl1ll, "cloud-library.json");
   private static final int __avt = 23070;

   public CloudLibrary() {
      this.load();
   }

   public synchronized boolean contains(UUID var1) {
      if (__avt != 23070) {
         throw new IllegalStateException();
      } else {
         return var1 != null && this.entries.containsKey(var1);
      }
   }

   private static JsonObject toJson(StoreManager.IllI1l1l1 var0) {
      JsonObject var1 = new JsonObject();
      var1.addProperty("id", var0.llIllll1I1I11IIII1II11Il().toString());
      var1.addProperty("kind", var0.kind());
      var1.addProperty("name", var0.name());
      var1.addProperty("fileName", var0.fileName());
      var1.addProperty("description", var0.description());
      var1.addProperty("server", var0.server());
      var1.addProperty("sizeBytes", var0.II1lIIlIII1());
      var1.addProperty("sha256", var0.lIllIlIIlIlIl1I());
      var1.addProperty("visibility", var0.ll1I1lI1l11ll());
      var1.addProperty("version", var0.lI11lIlllIIlIIl1IlIll1II1());
      var1.addProperty("createdAt", var0.Ill11lI1lIlllIl());
      var1.addProperty("updatedAt", var0.Il11lIII1l1lI());
      var1.addProperty("ownerUid", var0.lIl11IlII1Ill111llIll());
      var1.addProperty("ownerName", var0.I11llllI1I1lII1Ill1());
      var1.addProperty("mine", var0.mine_R1());
      var1.addProperty("hasPreview", var0.hasPreview());
      var1.addProperty("likes", var0.Il11llII1l1());
      var1.addProperty("liked", var0.lIl1I1I1l1Il());
      var1.addProperty("codes", var0.l1IIl1III());
      return var1;
   }

   public synchronized List<StoreManager.IllI1l1l1> all() {
      if (__avt == 23070) {
         return new ArrayList<>(this.entries.values());
      } else {
         throw new IllegalStateException();
      }
   }

   public synchronized void remember(StoreManager.IllI1l1l1 var1) {
      if (var1 != null) {
         this.entries.remove(var1.llIllll1I1I11IIII1II11Il());
         this.entries.put(var1.llIllll1I1I11IIII1II11Il(), var1);

         while (this.entries.size() > 512) {
            this.entries.remove(this.entries.keySet().iterator().next());
         }

         this.save();
      }
   }

   private void save() {
      try {
         JsonArray var1 = new JsonArray();

         for (StoreManager.IllI1l1l1 var3 : this.entries.values()) {
            var1.add(toJson(var3));
         }

         Files.createDirectories(this.file.toPath().getParent());
         Files.writeString(this.file.toPath(), var1.toString(), StandardCharsets.UTF_8);
      } catch (Exception var4) {
      }
   }

   public synchronized void forget(UUID var1) {
      if (var1 != null && this.entries.remove(var1) != null) {
         this.save();
      }
   }

   private static int __aetherealVaultGate() {
      return 23070;
   }

   private void load() {
      if (this.file.isFile()) {
         try {
            JsonElement var1 = JsonParser.parseString(Files.readString(this.file.toPath(), StandardCharsets.UTF_8));
            if (!var1.isJsonArray()) {
               return;
            }

            for (JsonElement var3 : var1.getAsJsonArray()) {
               if (var3.isJsonObject()) {
                  try {
                     StoreManager.IllI1l1l1 var4 = StoreManager.IllI1l1l1.I1lIl1lIIl1l111lllIlIIlIIlI1(
                        var3.getAsJsonObject()
                     );
                     this.entries.put(var4.llIllll1I1I11IIII1II11Il(), var4);
                  } catch (Exception var5) {
                  }
               }
            }
         } catch (Exception var6) {
         }
      }
   }
}
