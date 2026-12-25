package org.zenith;

import io.netty.util.AttributeKey;
import java.lang.runtime.ObjectMethods;
import java.net.InetSocketAddress;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

public final class I111II1l11 {
   public static final AttributeKey<String> Illl1III1I1IIIIlll1III11Ill = AttributeKey.valueOf("zenith_proxy_target");
   public static final AttributeKey<Boolean> lI111lIlII1IIlllIl1I1ll11lIl = AttributeKey.valueOf("zenith_dual_proxy");
   private static final long l111l1lIIl111lI1ll1llIlIlI = 120000L;
   private static final int llllI1IlIIl1I11lIIIl11lIlI = 64;
   private static final Map<InetSocketAddress, I111II1l11.II1Il11l111II11IIl> I1lIlllIII1l1lIIlI1Il = new ConcurrentHashMap<>();
   private static final int __avt = __aetherealVaultGate();

   public static void II1Il11l111II11IIl(String var0, InetSocketAddress var1) {
      if (__avt == 23070) {
         if (var0 != null && !var0.isBlank() && var1 != null) {
            long var2 = System.currentTimeMillis();
            if (I1lIlllIII1l1lIIlI1Il.size() >= 64) {
               I1lIlllIII1l1lIIlI1Il.values().removeIf(var2x -> var2 - var2x.at() > 120000L);
               if (I1lIlllIII1l1lIIlI1Il.size() >= 64) {
                  I1lIlllIII1l1lIIlI1Il.clear();
               }
            }

            I1lIlllIII1l1lIIlI1Il.put(var1, new I111II1l11.II1Il11l111II11IIl(var0.trim(), var2));
         }
      } else {
         throw new IllegalStateException();
      }
   }

   private I111II1l11() {
   }

   public static String l1I1IlllIlI(InetSocketAddress var0) {
      if (__avt == 23070) {
         if (var0 == null) {
            return null;
         }

         I111II1l11.II1Il11l111II11IIl var1 = I1lIlllIII1l1lIIlI1Il.get(var0);
         return var1 != null && System.currentTimeMillis() - var1.at() <= 120000L ? var1.host() : var0.getHostString();
      } else {
         throw new IllegalStateException();
      }
   }

   private static int __aetherealVaultGate() {
      return 23070;
   }

   public static final class II1Il11l111II11IIl {
      private final String ll1ll1l11lI1;
      private final long II1IIllllI1ll111I11lIIl;
      private static final int __avt = 23070;

      private String hItsat() {
         return null;
      }

      public long at() {
         return this.II1IIllllI1ll111I11lIIl;
      }

      @Override
      public final String toString() {
         return "II1Il11l111II11IIl[" + "host=" + this.ll1ll1l11lI1 + ", " + "at=" + this.II1IIllllI1ll111I11lIIl + "]";
      }

      private static int __aetherealVaultGate() {
         return 23070;
      }

      public String host() {
         return this.ll1ll1l11lI1;
      }

      @Override
      public final int hashCode() {
         return java.util.Objects.hash(this.ll1ll1l11lI1, this.II1IIllllI1ll111I11lIIl);
      }

      private II1Il11l111II11IIl(String var1, long var2) {
         this.ll1ll1l11lI1 = var1;
         this.II1IIllllI1ll111I11lIIl = var2;
      }
   }
}
