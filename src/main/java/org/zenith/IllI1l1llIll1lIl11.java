package org.zenith;

import java.lang.management.ManagementFactory;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.atomic.AtomicLong;
import java.util.function.LongSupplier;
import javax.crypto.Mac;
import javax.crypto.spec.SecretKeySpec;

public final class IllI1l1llIll1lIl11 {
   private final List<IllI1l1llIll1lIl11.II1Il11l111II11IIl> ui = new ArrayList<>();
   private final AtomicLong uj = new AtomicLong(0L);
   public static final long uk = 1L;
   public static final long ul = 2L;
   public static final long um = 4L;
   private static final int __avt = 23070;

   public long IlII1111I11ll111llIlIl1I() {
      if (__avt != 23070) {
         throw new IllegalStateException();
      }

      long var1 = 0L;

      for (IllI1l1llIll1lIl11.II1Il11l111II11IIl var4 : this.ui) {
         try {
            var1 |= var4.check();
         } catch (Throwable var6) {
            var1 |= Long.MIN_VALUE;
         }
      }

      return this.uj.accumulateAndGet(var1, (var0, var2) -> var0 | var2);
   }

   public long II1lllIll1Il1Il1I1ll1l1llII1I() {
      return this.uj.get();
   }

   public IllI1l1llIll1lIl11 II1Il11l111II11IIl(IllI1l1llIll1lIl11.II1Il11l111II11IIl var1) {
      if (__avt == 23070) {
         this.ui.add(var1);
         return this;
      } else {
         throw new IllegalStateException();
      }
   }

   public static IllI1l1llIll1lIl11.II1Il11l111II11IIl II1Il11l111II11IIl(LongSupplier var0, long var1, long var3) {
      return () -> {
         long var5 = var0.getAsLong();
         long var7 = 0L;

         for (int var9 = 0; var9 < 4096; var9++) {
            var7 += var9 * 2654435761L ^ var9;
         }

         long var11 = var0.getAsLong() - var5 + (var7 & 1L);
         return var11 >= var1 && var11 <= var3 ? 0L : 2L;
      };
   }

   private static int __aetherealVaultGate() {
      return 23070;
   }

   public static IllI1l1llIll1lIl11.II1Il11l111II11IIl I1Ill1lI1llIIII1l1Il1lI() {
      return () -> {
         List var0 = ManagementFactory.getRuntimeMXBean().getInputArguments();
         boolean var1 = var0.stream().anyMatch(var0x -> var0x.contains("-agentlib:jdwp") || var0x.contains("-Xdebug") || var0x.contains("-agentpath"));
         return var1 ? 1L : 0L;
      };
   }

   private static String lIIl11l111lIIl1ll(byte[] var0, String var1) {
      try {
         Mac var2 = Mac.getInstance("HmacSHA256");
         var2.init(new SecretKeySpec(var0, "HmacSHA256"));
         byte[] var3 = var2.doFinal(var1.getBytes(StandardCharsets.UTF_8));
         StringBuilder var4 = new StringBuilder(var3.length * 2);

         for (byte var8 : var3) {
            var4.append(Character.forDigit(var8 >> 4 & 15, 16)).append(Character.forDigit(var8 & 15, 16));
         }

         return var4.toString();
      } catch (Exception var9) {
         return "";
      }
   }

   public static IllI1l1llIll1lIl11.II1Il11l111II11IIl CosmeticsAssets(String var0, String var1) {
      return () -> var0 != null && !var0.equalsIgnoreCase(var1) ? 4L : 0L;
   }

   public static String II1Il11l111II11IIl(byte[] var0, String var1, String var2, String var3, long var4, long var6) {
      String var8 = var1 + "|" + var2 + "|" + var3 + "|" + var4 + "|" + var6;
      return var8 + "|" + lIIl11l111lIIl1ll(var0, var8);
   }

   @FunctionalInterface
   public interface II1Il11l111II11IIl {
      long check();
   }
}
