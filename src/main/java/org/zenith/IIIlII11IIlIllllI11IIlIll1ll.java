package org.zenith;

import java.lang.runtime.ObjectMethods;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;
import java.util.Locale;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import lombok.Generated;

public class IIIlII11IIlIllllI11IIlIll1ll {
   private static final Pattern l1I11I1IIl1I1l1IIl = Pattern.compile("(\\([^)]+\\))?\\s*#(\\range+)");
   private final IIIlII11IIlIllllI11IIlIll1ll.II1Il11l111II11IIl l111I11lIllIII11IlI11ll;
   private final String message;
   private final long lI11l1l1lI1lIIllIIlll;
   private final String I11l1I1ll1llI11l1l1;
   private static final int __avt = __aetherealVaultGate();

   @Generated
   public String getMessage() {
      return this.message;
   }

   static String IIel1IlI() {
      return null;
   }

   @Generated
   public long IlllIIlI1111lII1I1lI() {
      return this.lI11l1l1lI1lIIllIIlll;
   }

   @Generated
   public String Il1I1lll111() {
      return this.I11l1I1ll1llI11l1l1;
   }

   public IIIlII11IIlIllllI11IIlIll1ll(String var1, String var2, long var3) {
      this.l111I11lIllIII11IlI11ll = IIIlII11IIlIllllI11IIlIll1ll.II1Il11l111II11IIl.lll1I1IIlllI11lI11IIlllI(var1);
      this.message = var2;
      this.lI11l1l1lI1lIIllIIlll = var3;
      this.I11l1I1ll1llI11l1l1 = this.I11I11ll1IllIIlIII1();
   }

   private String II1Il11l111II11IIl(IIIlII11IIlIllllI11IIlIll1ll.l1I1IlllIlI var1) {
      return var1.III1II1I1I11I11IllIl11l11lllII != null && !var1.III1II1I1I11I11IllIl11l11lllII.isEmpty()
         ? var1.lllII1Il1l1llIll11IlI + " " + var1.III1II1I1I11I11IllIl11l11lllII
         : String.valueOf(var1.lllII1Il1l1llIll11IlI);
   }

   public boolean I111Il11l1I111l1I1l() {
      Matcher var1 = l1I11I1IIl1I1l1IIl.matcher(this.message);

      while (var1.find()) {
         String var2 = var1.group(2);
         if (var2 != null && var2.length() > 0) {
            try {
               int var3 = Integer.parseInt(var2);
               if (var3 > 0) {
                  return true;
               }
            } catch (NumberFormatException var4) {
               return true;
            }
         }
      }

      return false;
   }

   @Generated
   public IIIlII11IIlIllllI11IIlIll1ll.II1Il11l111II11IIl l1111IIlI1llI11l1() {
      return this.l111I11lIllIII11IlI11ll;
   }

   public String getIcon() {
      if (__avt == 23070) {
         return this.l1111IIlI1llI11l1().getIcon();
      } else {
         throw new IllegalStateException();
      }
   }

   public String PreRenderTickEvent() {
      if (__avt == 23070) {
         return this.l1111IIlI1llI11l1().PreRenderTickEvent();
      } else {
         throw new IllegalStateException();
      }
   }

   private String I11I11ll1IllIIlIII1() {
      ArrayList var1 = new ArrayList();
      Matcher var2 = l1I11I1IIl1I1l1IIl.matcher(this.message);

      while (var2.find()) {
         String var3 = var2.group(1);
         String var4 = var2.group(2);
         if (var4 != null && var4.length() > 0) {
            try {
               int var5 = Integer.parseInt(var4);
               if (var5 > 0) {
                  var1.add(new IIIlII11IIlIllllI11IIlIll1ll.l1I1IlllIlI(var5, var3));
               }
            } catch (NumberFormatException var13) {
            }
         }
      }

      if (var1.isEmpty()) {
         return "";
      }

      var1.sort(Comparator.comparingInt(var0 -> var0.lllII1Il1l1llIll11IlI));
      int var14 = var1.size();
      ArrayList var15 = new ArrayList();
      ArrayList var16 = new ArrayList();
      ArrayList var6 = new ArrayList();
      ArrayList var7 = new ArrayList();

      for (IIIlII11IIlIllllI11IIlIll1ll.l1I1IlllIlI var9 : var1) {
         if (var9.lllII1Il1l1llIll11IlI >= 1 && var9.lllII1Il1l1llIll11IlI <= 14) {
            var15.add(var9);
         } else if (var9.lllII1Il1l1llIll11IlI >= 15 && var9.lllII1Il1l1llIll11IlI <= 32) {
            var16.add(var9);
         } else if (var9.lllII1Il1l1llIll11IlI >= 33 && var9.lllII1Il1l1llIll11IlI <= 47) {
            var6.add(var9);
         } else if (var9.lllII1Il1l1llIll11IlI >= 48) {
            var7.add(var9);
         }
      }

      ArrayList var17 = new ArrayList();
      byte var18 = 4;
      if (var14 <= 4) {
         for (IIIlII11IIlIllllI11IIlIll1ll.l1I1IlllIlI var11 : var1) {
            var17.add(this.II1Il11l111II11IIl(var11));
         }
      } else {
         ArrayList var19 = new ArrayList();
         var19.add(var15);
         var19.add(var16);
         var19.add(var6);
         var19.add(var7);
         int[] var21 = new int[4];

         for (int var12 = 0; var12 < 4 && var17.size() < var18; var12++) {
            if (!((List)var19.get(var12)).isEmpty()) {
               var17.add(this.II1Il11l111II11IIl((IIIlII11IIlIllllI11IIlIll1ll.l1I1IlllIlI)((List)var19.get(var12)).get(0)));
               var21[var12] = 1;
            }
         }

         for (int var22 = 0; var22 < 4 && var17.size() < var18; var22++) {
            while (var21[var22] < ((List)var19.get(var22)).size() && var17.size() < var18) {
               var17.add(this.II1Il11l111II11IIl((IIIlII11IIlIllllI11IIlIll1ll.l1I1IlllIlI)((List)var19.get(var22)).get(var21[var22])));
               var21[var22]++;
            }
         }
      }

      String var20 = String.join(", ", var17);
      if (var14 > 4) {
         var20 = var20 + "...";
      }

      return var20;
   }

   private static int __aetherealVaultGate() {
      return 23070;
   }

   public enum II1Il11l111II11IIl {
      Il11II1IllI1IIl1("Груз", "C"),
      lIIl1ll1111II1lIII1I("Босс", "B"),
      I11lI1l1IlI("Кубик", "B"),
      I1lll1llI("Контейнер", "D"),
      IIIlI1l1IllI11Illl("Золотая лихорадка", "E"),
      ll1l11IIIIl1lIII1llI("Посылка", "F"),
      lII1ll1llIIl11II1ll1II1l1llII("Корабль", "G"),
      II11ll11I11I11IIll("Цветочная поляна", "H"),
      lIIIIllI1l1I1ll("Цветочная поляна", "H"),
      I1IIlI11IlI1Il1lIlIllllIIlI1l1("Смертельная шахта", "I"),
      lIll11Il1llIIIII1("Смертельная шахта", "I"),
      III11I1l1l("Опытный Тыпо", "J"),
      Ill1l1l11l1("Голосование", "K"),
      lI1lII1lIIl1111IlI("Неизвестно", "A");

      private final String lIIII1Il1Il1l11Il1lIIl1ll1;
      private final String icon;
      private static final int __avt = __aetherealVaultGate();

      @Generated
      public String PreRenderTickEvent() {
         return this.lIIII1Il1Il1l11Il1lIIl1ll1;
      }

      private static int __aetherealVaultGate() {
         return 23070;
      }

      @Generated
      public String getIcon() {
         return this.icon;
      }

      public static IIIlII11IIlIllllI11IIlIll1ll.II1Il11l111II11IIl lll1I1IIlllI11lI11IIlllI(String var0) {
         if (var0 == null) {
            return lI1lII1lIIl1111IlI;
         }

         String var1 = var0.toUpperCase(Locale.ROOT);
         switch (var1) {
            case "GOLDEN_FORTRESS":
               return IIIlI1l1IllI11Illl;
            case "PARCELS":
               return ll1l11IIIIl1lIII1llI;
            case "SNOWQUARRY":
               return lIIIIllI1l1I1ll;
            case "JAYCOB":
               return III11I1l1l;
            default:
               try {
                  return valueOf(var1);
               } catch (IllegalArgumentException var4) {
                  return lI1lII1lIIl1111IlI;
               }
         }
      }

      II1Il11l111II11IIl(String var3, String var4) {
         this.lIIII1Il1Il1l11Il1lIIl1ll1 = var3;
         this.icon = var4;
      }
   }

   public static final class l1I1IlllIlI {
      private final int lllII1Il1l1llIll11IlI;
      private final String III1II1I1I11I11IllIl11l11lllII;
      private static final int __avt = 23070;

      @Override
      public final int hashCode() {
         return java.util.Objects.hash(this.lllII1Il1l1llIll11IlI, this.III1II1I1I11I11IllIl11l11lllII);
      }

      public String version() {
         return this.III1II1I1I11I11IllIl11l11lllII;
      }

      @Override
      public final String toString() {
         return "l1I1IlllIlI[" + "number=" + this.lllII1Il1l1llIll11IlI + ", " + "version=" + this.III1II1I1I11I11IllIl11l11lllII + "]";
      }

      public int lll1llllIl1IIIlI1() {
         return this.lllII1Il1l1llIll11IlI;
      }

      private l1I1IlllIlI(int var1, String var2) {
         this.lllII1Il1l1llIll11IlI = var1;
         this.III1II1I1I11I11IllIl11l11lllII = var2;
      }

      private static int __aetherealVaultGate() {
         return 23070;
      }
   }
}
