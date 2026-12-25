package org.zenith;

import java.net.http.HttpResponse;
import java.time.ZonedDateTime;
import java.time.format.DateTimeFormatter;

public final class lIIll1llIll11I11Il {
   private static final long I11I11lIIIl11l = 2000L;
   private static final long I1lIl1l1lllIlll1lIlI1l1lIl1I1 = 86400000L;
   private static volatile long lI1lIIlIIll11llllll11;
   private static volatile boolean IlIIl1l1Ill1;
   private static final int __avt = 23070;

   public static void IllI1l1l1(HttpResponse<?> var0) {
      if (var0 != null && !IlIIl1l1Ill1) {
         try {
            String var1 = var0.headers().firstValue("Date").orElse(null);
            if (var1 == null || var1.isBlank()) {
               return;
            }

            long var2 = ZonedDateTime.parse(var1, DateTimeFormatter.RFC_1123_DATE_TIME).toInstant().toEpochMilli() + 500L;
            String var4 = var0.headers().firstValue("Age").orElse(null);
            if (var4 != null && !var4.isBlank()) {
               long var5 = Long.parseLong(var4.strip());
               if (var5 > 0L && var5 <= 86400L) {
                  var2 += var5 * 1000L;
               }
            }

            long var8 = var2 - System.currentTimeMillis();
            if (Math.abs(var8) > 86400000L) {
               return;
            }

            lI1lIIlIIll11llllll11 = Math.abs(var8) < 2000L ? 0L : var8;
         } catch (RuntimeException var7) {
         }
      }
   }

   public static long I1IIlll1lIlI11lll11l11lI1l() {
      if (__avt == 23070) {
         return lI1lIIlIIll11llllll11;
      } else {
         throw new IllegalStateException();
      }
   }

   public static void I1lIIII1III1lIlIl1l(long var0) {
      if (var0 > 0L) {
         long var2 = var0 - System.currentTimeMillis();
         if (Math.abs(var2) <= 86400000L) {
            lI1lIIlIIll11llllll11 = Math.abs(var2) < 500L ? 0L : var2;
            IlIIl1l1Ill1 = true;
         }
      }
   }

   private lIIll1llIll11I11Il() {
   }

   public static long l1I1lII1llI1Il1I11lII1lll() {
      if (__avt == 23070) {
         return System.currentTimeMillis() + lI1lIIlIIll11llllll11;
      } else {
         throw new IllegalStateException();
      }
   }

   private static int __aetherealVaultGate() {
      return 23070;
   }
}
