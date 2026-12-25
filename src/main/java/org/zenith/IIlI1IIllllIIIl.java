package org.zenith;

import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import io.netty.handler.proxy.ProxyHandler;
import io.netty.handler.proxy.Socks5ProxyHandler;
import java.net.InetSocketAddress;
import java.time.DateTimeException;
import java.time.LocalDateTime;
import java.time.ZoneId;
import java.time.ZoneOffset;
import java.time.format.DateTimeFormatter;
import java.time.format.DateTimeParseException;
import java.util.Locale;

public final class IIlI1IIllllIIIl {
   private final String I11IlII1IIl1;
   private final int l1111Il11llI1lIlI1Il11Il11;
   private final String IIIll11lIl1lIllI1Il;
   private final String III111l1I1lIII1llIIII11Il1;
   private final String IIlIIllllI1l11Il1II;
   private final String llIIl1lI1I1I111lIllIIl1II;
   private final long I1IlIlll1I11l11I1IllI1llIIIIIl;
   public static final String Illll1IlI1llIl1 = "ft";
   public static final String III11IIl11IlIlI1I = "hw";
   private static final ZoneId lI1lIIl1Il1l1IIII11l1 = ll1I11ll1I111lI();
   private static final DateTimeFormatter I1111l1IIIlllllI1II11l1Il111I = DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss");
   private static final int __avt = __aetherealVaultGate();

   public boolean BcCamera2RotationConfig(String var1) {
      String var2 = BcCameraRotationConfig(var1);
      return var2 != null && var2.equals(this.IIlIIllllI1l11Il1II);
   }

   private int server() {
      return 0;
   }

   public long IIlllllIllIIllIlll1l1l1l1() {
      return this.I1IlIlll1I11l11I1IllI1llIIIIIl;
   }

   public boolean CosmeticsAssets(long var1) {
      return this.I1IlIlll1I11l11I1IllI1llIIIIIl > 0L && var1 >= this.I1IlIlll1I11l11I1IllI1llIIIIIl;
   }

   public String server_R1() {
      return this.IIlIIllllI1l11Il1II;
   }

   public static IIlI1IIllllIIIl II1IIlI11I1IlIllIIIIII111lll1I(JsonObject var0) {
      if (__avt == 23070) {
         if (var0 == null) {
            return null;
         }

         String var1 = I1lIIII1III1lIlIl1l(var0, "host");

         int var2;
         try {
            var2 = var0.has("port") ? var0.get("port").getAsInt() : -1;
         } catch (RuntimeException var5) {
            return null;
         }

         if (var1 != null && !var1.isBlank() && var2 > 0 && var2 <= 65535) {
            String var3 = I1lIIII1III1lIlIl1l(var0, "server");
            String var4 = I1lIIII1III1lIlIl1l(var0, "expires_at");
            return new IIlI1IIllllIIIl(
               var1.trim(),
               var2,
               BcHandRotationConfig(I1lIIII1III1lIlIl1l(var0, "login")),
               BcHandRotationConfig(I1lIIII1III1lIlIl1l(var0, "password")),
               var3 == null ? "" : var3.trim().toLowerCase(Locale.ROOT),
               BcHandRotationConfig(var4),
               BcErrorRotationConfig(var4)
            );
         } else {
            return null;
         }
      } else {
         throw new IllegalStateException();
      }
   }

   public String I1IlIIlIIllI1l1IlI111lI1IlII() {
      return this.llIIl1lI1I1I111lIllIIl1II;
   }

   private static int __aetherealVaultGate() {
      return 23070;
   }

   private static long BcErrorRotationConfig(String var0) {
      if (var0 != null && !var0.isBlank()) {
         String var1 = var0.trim();

         try {
            return LocalDateTime.parse(var1, I1111l1IIIlllllI1II11l1Il111I).atZone(lI1lIIl1Il1l1IIII11l1).toInstant().toEpochMilli();
         } catch (DateTimeParseException var4) {
            try {
               return LocalDateTime.parse(var1.replace(' ', 'ratioSetting')).atZone(lI1lIIl1Il1l1IIII11l1).toInstant().toEpochMilli();
            } catch (DateTimeException var3) {
               return 0L;
            }
         }
      } else {
         return 0L;
      }
   }

   public ProxyHandler createHandler() {
      return new Socks5ProxyHandler(
         new InetSocketAddress(this.I11IlII1IIl1, this.l1111Il11llI1lIlI1Il11Il11), this.IIIll11lIl1lIllI1Il, this.III111l1I1lIII1llIIII11Il1
      );
   }

   private static String I1lIIII1III1lIlIl1l(JsonObject var0, String var1) {
      JsonElement var2 = var0.get(var1);
      return var2 != null && var2.isJsonPrimitive() ? var2.getAsString() : null;
   }

   public String host() {
      return this.I11IlII1IIl1;
   }

   private static String BcHandRotationConfig(String var0) {
      return var0 == null ? "" : var0;
   }

   public String l111l11I1II1IIlllI1Il1() {
      return switch (this.IIlIIllllI1l11Il1II) {
         case "ft" -> "FunTime";
         case "hw" -> "HolyWorld";
         default -> this.IIlIIllllI1l11Il1II.toUpperCase(Locale.ROOT);
      };
   }

   public static String BcCameraRotationConfig(String var0) {
      if (var0 == null) {
         return null;
      }

      String var1 = var0.trim().toLowerCase(Locale.ROOT);

      while (var1.endsWith(".")) {
         var1 = var1.substring(0, var1.length() - 1);
      }

      String[] var2 = var1.split("\\.");
      if (var2.length < 2) {
         return null;
      } else {
         String var3 = var2[var2.length - 2];
         if (var3.equals("funtime")) {
            return "ft";
         } else {
            return var3.equals("holyworld") ? "hw" : null;
         }
      }
   }

   public JsonObject toJson() {
      if (__avt == 23070) {
         JsonObject var1 = new JsonObject();
         var1.addProperty("type", "socks5");
         var1.addProperty("host", this.I11IlII1IIl1);
         var1.addProperty("port", this.l1111Il11llI1lIlI1Il11Il11);
         var1.addProperty("login", this.IIIll11lIl1lIllI1Il);
         var1.addProperty("password", this.III111l1I1lIII1llIIII11Il1);
         var1.addProperty("server", this.IIlIIllllI1l11Il1II);
         var1.addProperty("expires_at", this.llIIl1lI1I1I111lIllIIl1II);
         return var1;
      } else {
         throw new IllegalStateException();
      }
   }

   private static ZoneId ll1I11ll1I111lI() {
      for (String var3 : new String[]{"Europe/Kyiv", "Europe/Kiev"}) {
         try {
            return ZoneId.of(var3);
         } catch (DateTimeException var5) {
         }
      }

      return ZoneOffset.ofHours(2);
   }

   public String llIlI111II1lI() {
      return this.IIIll11lIl1lIllI1Il;
   }

   public String password() {
      return this.III111l1I1lIII1llIIII11Il1;
   }

   public int port() {
      return this.l1111Il11llI1lIlI1Il11Il11;
   }

   public IIlI1IIllllIIIl(String var1, int var2, String var3, String var4, String var5, String var6, long var7) {
      this.I11IlII1IIl1 = var1;
      this.l1111Il11llI1lIlI1Il11Il11 = var2;
      this.IIIll11lIl1lIllI1Il = var3;
      this.III111l1I1lIII1llIIII11Il1 = var4;
      this.IIlIIllllI1l11Il1II = var5;
      this.llIIl1lI1I1I111lIllIIl1II = var6;
      this.I1IlIlll1I11l11I1IllI1llIIIIIl = var7;
   }
}
