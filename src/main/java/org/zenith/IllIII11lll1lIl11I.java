package org.zenith;

import java.nio.charset.StandardCharsets;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HexFormat;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;
import project.weye.metadata.Allow2Generation;
import project.weye.metadata.Allow2Generation.GenerationLevel;

@Allow2Generation(level = GenerationLevel.FAST)
public final class IllIII11lll1lIl11I {
   public static final int I1lIIl1111lIIIl1II = 63;
   private static final String l1lllIl1IIllI1l1l11IlI = "@fb:";
   private static final String l1IlIlIII11 = "@fw:";
   private static final String I1111l1Illl1I111 = "@fp:";
   private static final int I1llIIIlIl1I1IIIl = 32;
   private static final long IllIllIII1lI11II1Il11lIll1II = 5000L;
   private static volatile Map<String, String> llIl11llllIllIIll1lll1I1l;
   private static volatile long ll1lIl;
   private static final Map<Long, IllIII11lll1lIl11I.II1Il11l111II11IIl> I1I1IIlII111llI1IIIIllll11 = new ConcurrentHashMap<>();

   private IllIII11lll1lIl11I() {
   }

   public static List<I111IIll11l.IllI1l1l1> II1Il11l111II11IIl(String var0, String var1, String var2, float var3) {
      ArrayList var4 = new ArrayList(3);
      II1Il11l111II11IIl(var4, "@fb:", var0, 0);
      II1Il11l111II11IIl(var4, "@fw:", var1, 0);
      II1Il11l111II11IIl(var4, "@fp:", var2, Float.floatToIntBits(var3));
      return var4;
   }

   private static void II1Il11l111II11IIl(List<I111IIll11l.IllI1l1l1> var0, String var1, String var2, int var3) {
      if (var2 != null && !var2.isBlank()) {
         var0.add(new I111IIll11l.IllI1l1l1(var1 + l1lIIl1IlI1IIII1llIII1l1lI(var2), 63, var3));
      }
   }

   public static boolean III1lII1lI1llIlllIl11lI1I1I1l1(String var0) {
      return var0 != null && (var0.startsWith("@fb:") || var0.startsWith("@fw:") || var0.startsWith("@fp:"));
   }

   public static IllIII11lll1lIl11I.l1I1IlllIlI II1Il11l111II11IIl(long var0, List<I111IIll11l.IllI1l1l1> var2) {
      if (var2 != null && !var2.isEmpty()) {
         IllIII11lll1lIl11I.II1Il11l111II11IIl var3 = I1I1IIlII111llI1IIIIllll11.get(var0);
         if (var3 != null && var3.IllIll1IIII11l1I1Il11lII1l1lIl() == var2) {
            return var3.llllI111ll1Il1I11ll111l1l1();
         }

         String var4 = "";
         String var5 = "";
         String var6 = "";
         float var7 = 0.4F;
         boolean var8 = false;

         for (I111IIll11l.IllI1l1l1 var10 : var2) {
            String var11 = var10.RotationManager();
            if (var10.lllllIIII1l1111IllI() == 63 && var11 != null) {
               if (var11.startsWith("@fb:")) {
                  var4 = lII1l1l11IllII1lIllIIlIlIIl111(var11.substring("@fb:".length()));
                  var8 |= var4.isEmpty();
               } else if (var11.startsWith("@fw:")) {
                  var5 = lII1l1l11IllII1lIllIIlIlIIl111(var11.substring("@fw:".length()));
                  var8 |= var5.isEmpty();
               } else if (var11.startsWith("@fp:")) {
                  var6 = lII1l1l11IllII1lIllIIlIlIIl111(var11.substring("@fp:".length()));
                  var8 |= var6.isEmpty();
                  float var12 = Float.intBitsToFloat(var10.I1lll11l());
                  var7 = Float.isFinite(var12) ? Math.max(0.1F, Math.min(2.0F, var12)) : 0.4F;
               }
            }
         }

         IllIII11lll1lIl11I.l1I1IlllIlI var13 = new IllIII11lll1lIl11I.l1I1IlllIlI(var4, var5, var6, var7);
         if (!var8) {
            I1I1IIlII111llI1IIIIllll11.put(var0, new IllIII11lll1lIl11I.II1Il11l111II11IIl(var2, var13));
         }

         return var13;
      } else {
         I1I1IIlII111llI1IIIIllll11.remove(var0);
         return IllIII11lll1lIl11I.l1I1IlllIlI.ll1I111l1l1lIllllIlI1l1;
      }
   }

   public static void l1I1IlllIlI(Set<Long> var0) {
      I1I1IIlII111llI1IIIIllll11.keySet().retainAll(var0);
   }

   private static String lII1l1l11IllII1lIllIIlIlIIl111(String var0) {
      Map var1 = llIl11llllIllIIll1lll1I1l;
      long var2 = System.currentTimeMillis();
      if (var1 == null || !var1.containsKey(var0) && var2 - ll1lIl >= 5000L) {
         var1 = II1I111I11lI1();
         ll1lIl = var2;
      }

      return var1.getOrDefault(var0, "");
   }

   private static synchronized Map<String, String> II1I111I11lI1() {
      HashMap var0 = new HashMap();

      for (CosmeticsCatalog.II1Il11l111II11IIl var2 : CosmeticsCatalog.llll111llll()) {
         String var3 = llll1Il1lII1.IIIl1lIl1I1111llIlI1IIlIlI(var2.IllIIlIlllIIIIl1lIIl());
         if (!var3.isBlank()) {
            var0.put(l1lIIl1IlI1IIII1llIII1l1lI(var3), var3);
         }
      }

      llIl11llllIllIIll1lll1I1l = var0;
      return var0;
   }

   static String l1lIIl1IlI1IIII1llIII1l1lI(String var0) {
      try {
         byte[] var1 = MessageDigest.getInstance("SHA-256").digest(var0.toLowerCase(Locale.ROOT).getBytes(StandardCharsets.UTF_8));
         return HexFormat.of().formatHex(var1).substring(0, 32);
      } catch (NoSuchAlgorithmException var2) {
         throw new IllegalStateException("SHA-256 недоступен", var2);
      }
   }

   public static final class II1Il11l111II11IIl {
      private final List<I111IIll11l.IllI1l1l1> Il1I1IIIl11I1IIlI;
      private final IllIII11lll1lIl11I.l1I1IlllIlI IlI1l1lI1111lI111I1IIllllIIII;

      private II1Il11l111II11IIl(List<I111IIll11l.IllI1l1l1> var1, IllIII11lll1lIl11I.l1I1IlllIlI var2) {
         this.Il1I1IIIl11I1IIlI = var1;
         this.IlI1l1lI1111lI111I1IIllllIIII = var2;
      }

      public List<I111IIll11l.IllI1l1l1> IllIll1IIII11l1I1Il11lII1l1lIl() {
         return this.Il1I1IIIl11I1IIlI;
      }

      public IllIII11lll1lIl11I.l1I1IlllIlI llllI111ll1Il1I11ll111l1l1() {
         return this.IlI1l1lI1111lI111I1IIllllIIII;
      }
   }

   public static final class l1I1IlllIlI {
      private final String ll1II1IIl11l1ll1lI1I1;
      private final String ll111IlI111lllIIIlIl;
      private final String llIlIll11111lIllllIIlIII1;
      private final float ll11111lI11l11IlI;
      public static final IllIII11lll1lIl11I.l1I1IlllIlI ll1I111l1l1lIllllIlI1l1 = new IllIII11lll1lIl11I.l1I1IlllIlI("", "", "", 0.4F);

      public l1I1IlllIlI(String var1, String var2, String var3, float var4) {
         this.ll1II1IIl11l1ll1lI1I1 = var1;
         this.ll111IlI111lllIIIlIl = var2;
         this.llIlIll11111lIllllIIlIII1 = var3;
         this.ll11111lI11l11IlI = var4;
      }

      public String body() {
         return this.ll1II1IIl11l1ll1lI1I1;
      }

      public String IIIlIIIl1lII1IIIIII1ll1IIIl() {
         return this.ll111IlI111lllIIIlIl;
      }

      public String l1II1llI1IlIIlIIlI11l1() {
         return this.llIlIll11111lIllllIIlIII1;
      }

      public float l1I1ll1IIl1l1() {
         return this.ll11111lI11l11IlI;
      }
   }
}
