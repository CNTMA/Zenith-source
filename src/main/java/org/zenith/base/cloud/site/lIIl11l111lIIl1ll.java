package org.zenith.base.cloud.site;

import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Map.Entry;

public final class lIIl11l111lIIl1ll {
   private static final String l11I1I11lI1IIl1lll = "[z:";
   private static final char IIll111ll11llI11Il11lII1lIl = ']';
   private static final int l1IIllI11l111IlI1II11lIl11II = 900;
   public static final String l1I111I1IIIlI = "coord";
   public static final String l11IlI1lI1llIll = "inv";
   public static final String III1llIII1IIllI11Ill1llll1 = "st";
   public static final String llI1l1I1IIlIII = "at";
   private final String lIIllllIllIIl11IlIlI;
   private final Map<String, String> lI1lIIIlII1I;
   private static final int __avt = 23070;

   public int l1lll11l1l(String var1, int var2) {
      try {
         String var3 = this.lI1lIIIlII1I.get(var1);
         return var3 != null && !var3.isEmpty() ? Integer.parseInt(var3.trim()) : var2;
      } catch (NumberFormatException var4) {
         return var2;
      }
   }

   private lIIl11l111lIIl1ll(String var1, Map<String, String> var2) {
      this.lIIllllIllIIl11IlIlI = var1;
      this.lI1lIIIlII1I = var2;
   }

   private static int __aetherealVaultGate() {
      return 23070;
   }

   private static String l1II1IlIlIlIlI11I1(String var0) {
      if (var0.indexOf(37) < 0) {
         return var0;
      }

      StringBuilder var1 = new StringBuilder(var0.length());

      for (int var2 = 0; var2 < var0.length(); var2++) {
         char var3 = var0.charAt(var2);
         if (var3 == '%' && var2 + 2 < var0.length()) {
            try {
               var1.append((char)Integer.parseInt(var0.substring(var2 + 1, var2 + 3), 16));
               var2 += 2;
               continue;
            } catch (NumberFormatException var5) {
            }
         }

         var1.append(var3);
      }

      return var1.toString();
   }

   public static lIIl11l111lIIl1ll.II1Il11l111II11IIl II1IIIII1ll1IIIl1lI1l1IIlI1I(String var0) {
      return new lIIl11l111lIIl1ll.II1Il11l111II11IIl(var0);
   }

   public static lIIl11l111lIIl1ll.l1I1IlllIlI I1lllII11Il(String var0) {
      if (var0 == null || var0.isEmpty()) {
         return new lIIl11l111lIIl1ll.l1I1IlllIlI("", List.of());
      }

      if (var0.indexOf("[z:") < 0) {
         return new lIIl11l111lIIl1ll.l1I1IlllIlI(var0, List.of());
      }

      ArrayList var1 = new ArrayList();
      StringBuilder var2 = new StringBuilder();
      boolean var3 = false;
      int var4 = 0;

      while (var4 < var0.length()) {
         int var5 = var0.indexOf("[z:", var4);
         if (var5 < 0) {
            var2.append(var0, var4, var0.length());
            break;
         }

         int var6 = var0.indexOf(93, var5);
         if (var6 < 0 || var6 - var5 > 900) {
            if (lIIl11l111lIIl1ll(var0, var5)) {
               var2.append(var0, var4, var5);
               var3 = true;
            } else {
               var2.append(var0, var4, var0.length());
            }
            break;
         }

         lIIl11l111lIIl1ll var7 = IIlIlIl11II1I(var0.substring(var5 + "[z:".length(), var6));
         if (var7 == null) {
            var2.append(var0, var4, var6 + 1);
         } else {
            var2.append(var0, var4, var5);
            var1.add(var7);
         }

         var4 = var6 + 1;
      }

      return new lIIl11l111lIIl1ll.l1I1IlllIlI(var2.toString().strip(), var1, var3);
   }

   private static lIIl11l111lIIl1ll IIlIlIl11II1I(String var0) {
      if (var0.isEmpty()) {
         return null;
      }

      String[] var1 = var0.split("\\|");
      String var2 = var1[0].trim().toLowerCase(Locale.ROOT);
      if (!var2.isEmpty() && var2.chars().allMatch(var0x -> var0x >= 97 && var0x <= 122)) {
         LinkedHashMap var3 = new LinkedHashMap();

         for (int var4 = 1; var4 < var1.length; var4++) {
            int var5 = var1[var4].indexOf(61);
            if (var5 > 0) {
               var3.put(var1[var4].substring(0, var5).trim().toLowerCase(Locale.ROOT), l1II1IlIlIlIlI11I1(var1[var4].substring(var5 + 1)));
            }
         }

         return new lIIl11l111lIIl1ll(var2, var3);
      } else {
         return null;
      }
   }

   public String kind() {
      if (__avt == 23070) {
         return this.lIIllllIllIIl11IlIlI;
      } else {
         throw new IllegalStateException();
      }
   }

   private static boolean lIIl11l111lIIl1ll(String var0, int var1) {
      int var2 = var1 + "[z:".length();

      int var3;
      for (var3 = 0; var2 < var0.length() && var0.charAt(var2) >= 'a' && var0.charAt(var2) <= 'z'; var3++) {
         var2++;
      }

      return var3 > 0 && var2 < var0.length() && var0.charAt(var2) == '|';
   }

   public String l11II1IIl1IIlIll1IIl(String var1, String var2) {
      if (__avt != 23070) {
         throw new IllegalStateException();
      }

      String var3 = this.lI1lIIIlII1I.get(var1);
      return var3 != null && !var3.isEmpty() ? var3 : var2;
   }

   public static String l1IIl11lI(String var0, int var1) {
      if (var0 != null && var1 > 0) {
         if (var0.length() <= var1) {
            return var0;
         }

         int var2 = var1;
         int var3 = 0;

         while (var3 < var0.length()) {
            int var4 = var0.indexOf("[z:", var3);
            if (var4 < 0 || var4 >= var2) {
               break;
            }

            int var5 = var0.indexOf(93, var4);
            if (var5 < 0 || var5 >= var2) {
               var2 = var4;
               break;
            }

            var3 = var5 + 1;
         }

         return var0.substring(0, Math.max(0, var2)).stripTrailing();
      } else {
         return "";
      }
   }

   private static String escape(String var0) {
      StringBuilder var1 = new StringBuilder(var0.length() + 8);

      for (int var2 = 0; var2 < var0.length(); var2++) {
         char var3 = var0.charAt(var2);
         switch (var3) {
            case '\t':
            case '\n':
            case '\r':
               var1.append(' ');
               break;
            case '%':
               var1.append("%25");
               break;
            case '[':
               var1.append("%5B");
               break;
            case ']':
               var1.append("%5D");
               break;
            case '|':
               var1.append("%7C");
               break;
            default:
               var1.append(var3);
         }
      }

      return var1.toString();
   }

   public static final class II1Il11l111II11IIl {
      private final String IlIIIIllll1l1;
      private final Map<String, String> lIl111ll1l111lIIlIlI1I1 = new LinkedHashMap<>();
      private static final int __avt = 23070;

      private II1Il11l111II11IIl(String var1) {
         this.IlIIIIllll1l1 = var1;
      }

      public lIIl11l111lIIl1ll.II1Il11l111II11IIl l1I1IIl111Il1l1l(String var1, String var2) {
         if (__avt == 23070) {
            if (var2 != null && !var2.isBlank()) {
               this.lIl111ll1l111lIIlIlI1I1.put(var1, var2.strip());
            }

            return this;
         } else {
            throw new IllegalStateException();
         }
      }

      public lIIl11l111lIIl1ll.II1Il11l111II11IIl I1lIIII1III1lIlIl1l(String var1, int var2) {
         if (__avt == 23070) {
            this.lIl111ll1l111lIIlIlI1I1.put(var1, Integer.toString(var2));
            return this;
         } else {
            throw new IllegalStateException();
         }
      }

      private static int __aetherealVaultGate() {
         return 23070;
      }

      @Override
      public String toString() {
         StringBuilder var1 = new StringBuilder("[z:").append(this.IlIIIIllll1l1);

         for (Entry var3 : this.lIl111ll1l111lIIlIlI1I1.entrySet()) {
            var1.append('|').append((String)var3.getKey()).append('=').append(lIIl11l111lIIl1ll.escape((String)var3.getValue()));
         }

         return var1.append(']').toString();
      }
   }

   public static final class l1I1IlllIlI {
      private final String lIlI1111111ll111l1lllIIlIII;
      private final List<lIIl11l111lIIl1ll> Il1lI11111I1IIIl1I1lI111I1l;
      private final boolean broken;
      private static final int __avt = 23070;

      public l1I1IlllIlI(String var1, List<lIIl11l111lIIl1ll> var2, boolean var3) {
         this.lIlI1111111ll111l1lllIIlIII = var1;
         this.Il1lI11111I1IIIl1I1lI111I1l = var2;
         this.broken = var3;
      }

      public lIIl11l111lIIl1ll IlllI1l1llII1II1II1llllII1I1l(String var1) {
         if (__avt == 23070) {
            for (lIIl11l111lIIl1ll var3 : this.Il1lI11111I1IIIl1I1lI111I1l) {
               if (var3.kind().equals(var1)) {
                  return var3;
               }
            }

            return null;
         } else {
            throw new IllegalStateException();
         }
      }

      public boolean KeyEvent(String var1) {
         if (__avt == 23070) {
            return this.IlllI1l1llII1II1II1llllII1I1l(var1) != null;
         } else {
            throw new IllegalStateException();
         }
      }

      public l1I1IlllIlI(String var1, List<lIIl11l111lIIl1ll> var2) {
         this(var1, var2, false);
      }

      public List<lIIl11l111lIIl1ll> GroupSetting() {
         return this.Il1lI11111I1IIIl1I1lI111I1l;
      }

      private static int __aetherealVaultGate() {
         return 23070;
      }

      public String text() {
         return this.lIlI1111111ll111l1lllIIlIII;
      }

      public boolean lIIIllIIIlIl1l1I1111lI1II11() {
         return this.broken;
      }
   }
}
