package org.zenith.base.scripting;

import com.google.gson.Gson;
import com.google.gson.GsonBuilder;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.google.gson.JsonParser;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.StandardCopyOption;
import java.util.Set;
import org.slf4j.LoggerFactory;

public final class MojangApi {
   static final int Il1IIlI1II1lIl11 = 262144;
   private static final Gson lIllllll1I11IIIlllI11Il11l1 = new GsonBuilder().disableHtmlEscaping().create();
   private final Path IlI1I1llIIlI;
   private JsonObject II1Il1ll1I1I11I1IIl1I = new JsonObject();
   private boolean dirty;
   private int size;
   private int I11lI1lII1ll1IIlIIllI11l1l111;
   private static final int __avt = __aetherealVaultGate();

   public Set<String> IlI111l11II1() {
      return this.II1Il1ll1I1I11I1IIl1I.keySet();
   }

   void flush() {
      if (this.dirty) {
         this.dirty = false;

         try {
            Files.createDirectories(this.IlI1I1llIIlI.getParent());
            Path var1 = this.IlI1I1llIIlI.resolveSibling(this.IlI1I1llIIlI.getFileName() + ".tmp");
            Files.writeString(var1, lIllllll1I11IIIlllI11Il11l1.toJson(this.II1Il1ll1I1I11I1IIl1I), StandardCharsets.UTF_8);
            Files.move(var1, this.IlI1I1llIIlI, StandardCopyOption.REPLACE_EXISTING, StandardCopyOption.ATOMIC_MOVE);
         } catch (Exception var2) {
            this.dirty = true;
         }
      }
   }

   public void II1Il11l111II11IIl(String var1, JsonElement var2) {
      if (var1.length() > 128) {
         throw l1I1IlllIlI.lllI1l1lI("ключ длиннее 128 символов");
      }

      JsonElement var3 = this.II1Il1ll1I1I11I1IIl1I.get(var1);
      boolean var4 = var3 != null && !var3.isJsonNull();
      boolean var5 = var2 != null && !var2.isJsonNull();
      int var6 = !var4 && !var5 ? 0 : II1Il11l111II11IIl(lIllllll1I11IIIlllI11Il11l1.toJson(var1)) + 1;
      int var7 = var4 ? var6 + II1Il11l111II11IIl(lIllllll1I11IIIlllI11Il11l1.toJson(var3)) : 0;
      int var8 = var5 ? var6 + II1Il11l111II11IIl(lIllllll1I11IIIlllI11Il11l1.toJson(var2)) : 0;
      int var9 = this.I11lI1lII1ll1IIlIIllI11l1l111 - (var4 ? 1 : 0) + (var5 ? 1 : 0);
      int var10 = this.size - var7 + var8 - Math.max(0, this.I11lI1lII1ll1IIlIIllI11l1l111 - 1) + Math.max(0, var9 - 1);
      if (var10 > 262144) {
         throw l1I1IlllIlI.lllI1l1lI("хранилище скрипта больше 256 КБ");
      }

      if (var5) {
         this.II1Il1ll1I1I11I1IIl1I.add(var1, var2);
      } else {
         this.II1Il1ll1I1I11I1IIl1I.remove(var1);
      }

      this.I11lI1lII1ll1IIlIIllI11l1l111 = var9;
      this.size = var10;
      this.dirty = true;
   }

   MojangApi(Path var1) {
      this.IlI1I1llIIlI = var1;

      try {
         if (Files.isRegularFile(var1)) {
            if (Files.size(var1) > 262144L) {
               Path var2 = var1.resolveSibling(var1.getFileName() + ".too-big-" + System.currentTimeMillis());
               Files.move(var1, var2, StandardCopyOption.REPLACE_EXISTING);
               LoggerFactory.getLogger("ZenithScripts").warn("Хранилище {} больше {} КБ — сохранено как {}", new Object[]{var1, 256, var2.getFileName()});
            } else {
               JsonElement var6 = JsonParser.parseString(Files.readString(var1, StandardCharsets.UTF_8));
               if (var6.isJsonObject()) {
                  this.II1Il1ll1I1I11I1IIl1I = var6.getAsJsonObject();
               }
            }
         }
      } catch (Exception var5) {
         try {
            if (Files.isRegularFile(var1)) {
               Files.copy(var1, var1.resolveSibling(var1.getFileName() + ".broken-" + System.currentTimeMillis()), StandardCopyOption.REPLACE_EXISTING);
            }
         } catch (Exception var4) {
         }
      }

      this.size = II1Il11l111II11IIl(lIllllll1I11IIIlllI11Il11l1.toJson(this.II1Il1ll1I1I11I1IIl1I));

      for (JsonElement var3 : this.II1Il1ll1I1I11I1IIl1I.asMap().values()) {
         if (!var3.isJsonNull()) {
            this.I11lI1lII1ll1IIlIIllI11l1l111++;
         }
      }
   }

   private static int __aetherealVaultGate() {
      return 23070;
   }

   public JsonElement IlIl1llI1II11lI111lIl1(String var1) {
      if (__avt == 23070) {
         return this.II1Il1ll1I1I11I1IIl1I.get(var1);
      } else {
         throw new IllegalStateException();
      }
   }

   public int size() {
      return this.size;
   }

   static int II1Il11l111II11IIl(CharSequence var0) {
      if (__avt != 23070) {
         throw new IllegalStateException();
      }

      int var1 = 0;
      int var2 = 0;

      for (int var3 = var0.length(); var2 < var3; var2++) {
         char var4 = var0.charAt(var2);
         if (var4 < 128) {
            var1++;
         } else if (var4 < 2048) {
            var1 += 2;
         } else if (Character.isHighSurrogate(var4) && var2 + 1 < var3 && Character.isLowSurrogate(var0.charAt(var2 + 1))) {
            var1 += 4;
            var2++;
         } else {
            var1 += 3;
         }
      }

      return var1;
   }
}
