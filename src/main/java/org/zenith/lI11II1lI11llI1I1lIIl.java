package org.zenith;

import com.google.gson.JsonObject;
import java.lang.runtime.ObjectMethods;
import java.util.concurrent.CompletableFuture;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

public final class lI11II1lI11llI1I1lIIl {
   private static final Logger IIllIlIll1Il = LoggerFactory.getLogger("Zenith/Cloud");
   private static final String llI1111ll11I1IlIlI1lllll1l11 = "/user/nexus_ticket";
   private static final long Il1111l11Il1l1I1I1lII = 300L;
   public static final int II1lI1III1l1IlI1IlIIII = 2048;
   private static final long Il1lIll11I1I = 60000L;
   private static volatile lI11II1lI11llI1I1lIIl.II1Il11l111II11IIl l11I11l111l11ll1II1l11Illl1I11;
   private static volatile CompletableFuture<String> I11IlllIlI1l1ll1lI1IIll1I11I1;
   private static volatile long l1Il1IIl11ll1l1lI1I1I1I;
   private static final int __avt = __aetherealVaultGate();

   public static void invalidate() {
      l11I11l111l11ll1II1l11Illl1I11 = null;
   }

   private static boolean lIIl11l111lIIl1ll(Throwable var0) {
      for (Throwable var1 = var0; var1 != null; var1 = var1.getCause()) {
         if (var1 instanceof org.zenith.base.cloud.site.l1IIl11lI.l1I1IlllIlI var2 && var2.lll111ll1I1l11l1()) {
            return true;
         }

         if (var1.getCause() == var1) {
            break;
         }
      }

      return false;
   }

   private lI11II1lI11llI1I1lIIl() {
   }

   public static CompletableFuture<String> IlI1IlIl1l1llll1IIIIIlll1Il() {
      if (__avt != 23070) {
         throw new IllegalStateException();
      }

      lI11II1lI11llI1I1lIIl.II1Il11l111II11IIl var0 = l11I11l111l11ll1II1l11Illl1I11;
      if (var0 != null && var0.CloudSocial(CloudManager.accountUid())) {
         return CompletableFuture.completedFuture(var0.value());
      }

      CompletableFuture var1 = I11IlllIlI1l1ll1lI1IIll1I11I1;
      if (var1 != null && !var1.isDone()) {
         return var1.copy();
      }

      if (org.zenith.base.cloud.site.Ill111IlI11l.llIII11l1lllIl()
         && (l1Il1IIl11ll1l1lI1I1I1I == 0L || System.currentTimeMillis() - l1Il1IIl11ll1l1lI1I1I1I >= 60000L)) {
         synchronized (lI11II1lI11llI1I1lIIl.class) {
            var1 = I11IlllIlI1l1ll1lI1IIll1I11I1;
            if (var1 != null && !var1.isDone()) {
               return var1.copy();
            }

            CompletableFuture var3 = org.zenith.base.cloud.site.l1IIl11lI.l1I1IlllIlI("/user/nexus_ticket", new JsonObject()).handle((var0x, var1x) -> {
               if (var1x != null) {
                  l1Il1IIl11ll1l1lI1I1I1I = System.currentTimeMillis();
                  if (lIIl11l111lIIl1ll(var1x)) {
                     l11I11l111l11ll1II1l11Illl1I11 = null;
                  }

                  IIllIlIll1Il.debug("Облако: сайт не выдал билет: {}", org.zenith.base.cloud.site.l1IIl11lI.l1lll11l1l(var1x));
                  return null;
               } else {
                  lI11II1lI11llI1I1lIIl.II1Il11l111II11IIl var2 = IIlIlll11I1III1IIlIl111111ll(var0x);
                  if (var2 != null && var2.CloudSocial(CloudManager.accountUid())) {
                     l1Il1IIl11ll1l1lI1I1I1I = 0L;
                     l11I11l111l11ll1II1l11Illl1I11 = var2;
                     return var2.value();
                  } else {
                     l1Il1IIl11ll1l1lI1I1I1I = System.currentTimeMillis();
                     IIllIlIll1Il.debug("Облако: ответ сайта без годного билета");
                     return null;
                  }
               }
            });
            I11IlllIlI1l1ll1lI1IIll1I11I1 = var3;
            return var3.copy();
         }
      } else {
         return CompletableFuture.completedFuture(null);
      }
   }

   private static lI11II1lI11llI1I1lIIl.II1Il11l111II11IIl IIlIlll11I1III1IIlIl111111ll(JsonObject var0) {
      String var1;
      try {
         var1 = org.zenith.base.cloud.site.l1IIl11lI.II1Il11l111II11IIl(var0, "ticket", "");
      } catch (RuntimeException var9) {
         return null;
      }

      if (!var1.isEmpty() && var1.length() <= 2048 && var1.startsWith("nx1.")) {
         for (int var2 = 0; var2 < var1.length(); var2++) {
            char var3 = var1.charAt(var2);
            if (var3 <= ' ' || var3 > '~') {
               return null;
            }
         }

         long var4;
         long var11;
         try {
            var11 = var0.has("expires_at") && !var0.get("expires_at").isJsonNull() ? var0.get("expires_at").getAsLong() : 0L;
            var4 = var0.has("uid") && !var0.get("uid").isJsonNull() ? var0.get("uid").getAsLong() : 0L;
         } catch (RuntimeException var10) {
            return null;
         }

         if (var11 <= 0L) {
            return null;
         } else {
            lI11II1lI11llI1I1lIIl.II1Il11l111II11IIl var6 = new lI11II1lI11llI1I1lIIl.II1Il11l111II11IIl(var1, var11, var4);
            long var7 = CloudManager.accountUid();
            if (var4 > 0L && var7 > 0L && var4 != var7) {
               IIllIlIll1Il.warn("Облако: билет сайта на uid {}, а аккаунт клиента — {}; билет не используется", var4, var7);
               return null;
            } else {
               return var6;
            }
         }
      } else {
         return null;
      }
   }

   public static String Ill111l1IIIll1ll1IllI() {
      if (__avt == 23070) {
         lI11II1lI11llI1I1lIIl.II1Il11l111II11IIl var0 = l11I11l111l11ll1II1l11Illl1I11;
         if (var0 != null && var0.CloudSocial(CloudManager.accountUid())) {
            return var0.value();
         }

         IlI1IlIl1l1llll1IIIIIlll1Il();
         return null;
      } else {
         throw new IllegalStateException();
      }
   }

   private static int __aetherealVaultGate() {
      return 23070;
   }

   public static final class II1Il11l111II11IIl {
      private final String II11111lllIlIII11ll;
      private final long l1111II;
      private final long lI1I111l1IlIIIlllllIIl1l11I1l;
      private static final int __avt = 23070;

      public String value() {
         return this.II11111lllIlIII11ll;
      }

      public long l111llIIl1IlIll1l1I11lI() {
         return this.l1111II;
      }

      private static int __aetherealVaultGate() {
         return 23070;
      }

      @Override
      public final String toString() {
         return "II1Il11l111II11IIl[" + "value=" + this.II11111lllIlIII11ll + ", " + "expiresAt=" + this.l1111II + ", " + "uid=" + this.lI1I111l1IlIIIlllllIIl1l11I1l + "]";
      }

      boolean CloudSocial(long var1) {
         if (__avt != 23070) {
            throw new IllegalStateException();
         } else {
            return lIIll1llIll11I11Il.l1I1lII1llI1Il1I11lII1lll() / 1000L < this.l1111II - 300L
               && (this.lI1I111l1IlIIIlllllIIl1l11I1l <= 0L || var1 <= 0L || this.lI1I111l1IlIIIlllllIIl1l11I1l == var1);
         }
      }

      public long uid() {
         return this.lI1I111l1IlIIIlllllIIl1l11I1l;
      }

      private II1Il11l111II11IIl(String var1, long var2, long var4) {
         this.II11111lllIlIII11ll = var1;
         this.l1111II = var2;
         this.lI1I111l1IlIIIlllllIIl1l11I1l = var4;
      }
   }
}
