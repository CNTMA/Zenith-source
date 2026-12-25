package org.zenith;

import java.util.HashMap;
import java.util.Map;
import java.util.function.Supplier;
import lombok.Generated;
import net.minecraft.util.Identifier;

public class Illl1llIIIl1lI11Ill {
   private static final Map<String, Illl1llIIIl1lI11Ill.II1Il11l111II11IIl> JC = new HashMap<>();
   private static final int __avt = __aetherealVaultGate();

   public static String[] Illll1lIllII1lI11I1II11() {
      if (__avt != 23070) {
         throw new IllegalStateException();
      }

      Illl1llIIIl1lI11Ill.II1Il11l111II11IIl[] var0 = Illl1llIIIl1lI11Ill.II1Il11l111II11IIl.values();
      String[] var1 = new String[var0.length];

      for (int var2 = 0; var2 < var0.length; var2++) {
         var1[var2] = var0[var2].l1lllll1llIl11llI111();
      }

      return var1;
   }

   private static int __aetherealVaultGate() {
      return 23070;
   }

   public static Identifier ll1IIIII1I11l11(String var0) {
      if (__avt == 23070) {
         Illl1llIIIl1lI11Ill.II1Il11l111II11IIl var1 = JC.get(var0);
         if (var1 == null) {
            try {
               var1 = Illl1llIIIl1lI11Ill.II1Il11l111II11IIl.valueOf(var0.toUpperCase());
            } catch (IllegalArgumentException var3) {
            }
         }

         return var1 != null ? var1.I1lllIlIlI1().get() : null;
      } else {
         throw new IllegalStateException();
      }
   }

   static {
      for (Illl1llIIIl1lI11Ill.II1Il11l111II11IIl var3 : Illl1llIIIl1lI11Ill.II1Il11l111II11IIl.values()) {
         JC.put(var3.l1lllll1llIl11llI111(), var3);
      }
   }

   public enum II1Il11l111II11IIl {
      JD("particle.texture.snowflake", "particles/snowflake.png"),
      JE("particle.texture.star", "particles/star.png"),
      JF("particle.texture.heart", "particles/heart.png"),
      JG("particle.texture.firefly", "particles/firefly.png"),
      JH("particle.texture.spaceGlow", "particles/space_glow.png"),
      JI("particle.texture.spaceStar", "particles/space_star.png");

      private final String JJ;
      private final Supplier<Identifier> JK;
      private static final int __avt = __aetherealVaultGate();

      @Generated
      public String l1lllll1llIl11llI111() {
         return this.JJ;
      }

      private static int __aetherealVaultGate() {
         return 23070;
      }

      @Generated
      public Supplier<Identifier> I1lllIlIlI1() {
         return this.JK;
      }

      II1Il11l111II11IIl(String var3, String var4) {
         this.JJ = var3;
         this.JK = () -> org.zenith.II1Il11l111II11IIl.II1Il11l111II11IIl(var4);
      }
   }
}
