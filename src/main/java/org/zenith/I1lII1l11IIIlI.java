package org.zenith;

import java.lang.runtime.ObjectMethods;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import java.util.function.Function;
import lombok.Generated;
import net.minecraft.text.MutableText;
import net.minecraft.text.OrderedText;
import net.minecraft.text.Style;
import net.minecraft.text.Text;

public final class I1lII1l11IIIlI implements Globals {
   private static final String wB = "ёйцукенгшщзхъфывапролджэячсмитьбю";
   private static final String wC = "`qwertyuiop[]asdfghjkl;'zxcvbnm,.";
   private static final int __avt = 23070;

   private static void II1Il11l111II11IIl(MutableText var0, StringBuilder var1, Style var2) {
      if (var1.length() != 0) {
         MutableText var3 = Text.literal(var1.toString());
         if (var2 != null) {
            var3.setStyle(var2);
         }

         var0.append(var3);
         var1.setLength(0);
      }
   }

   public static Text II1Il11l111II11IIl(Text var0, int var1, boolean var2) {
      if (var1 <= 0) {
         return Text.empty();
      }

      OrderedText var3 = var0.asOrderedText();
      MutableText var4 = Text.empty();
      StringBuilder var5 = new StringBuilder();
      Style[] var6 = new Style[]{Style.EMPTY};
      int[] var7 = new int[]{0};
      boolean[] var8 = new boolean[]{false};
      var3.accept((var6x, var7x, var8x) -> {
         if (var7[0] >= var1) {
            var8[0] = true;
            return false;
         }

         if (!var7x.equals(var6[0])) {
            if (var5.length() > 0) {
               var4.append(Text.literal(var5.toString()).setStyle(var6[0]));
               var5.setLength(0);
            }

            var6[0] = var7x;
         }

         var5.appendCodePoint(var8x);
         var7[0]++;
         return true;
      });
      if (var5.length() > 0) {
         var4.append(Text.literal(var5.toString()).setStyle(var6[0]));
      }

      if (var2 && var8[0]) {
         Style var9 = var6[0] != null ? var6[0] : var0.getStyle();
         return var4.append(Text.literal("…").setStyle(var9));
      } else {
         return var4;
      }
   }

   public static MutableText II1Il11l111II11IIl(Text var0, String var1, Text var2) {
      if (var0 != null && var1 != null && !var1.isEmpty()) {
         OrderedText var3 = var0.asOrderedText();
         ArrayList var4 = new ArrayList();
         StringBuilder var5 = new StringBuilder();
         var3.accept((var2x, var3x, var4x) -> {
            String var5x = new String(Character.toChars(var4x));
            var4.add(new I1lII1l11IIIlI.II1Il11l111II11IIl(var5x, var3x));
            var5.append(var5x);
            return true;
         });
         String var6 = var5.toString();
         int var7 = var6.indexOf(var1);
         if (var7 == -1) {
            return var0.copy();
         }

         int var8 = var7 + var1.length();
         int var9 = var6.codePointCount(0, var8);
         MutableText var10 = Text.empty();
         var10.append(var2.copy());

         for (int var11 = var9; var11 < var4.size(); var11++) {
            I1lII1l11IIIlI.II1Il11l111II11IIl var12 = (I1lII1l11IIIlI.II1Il11l111II11IIl)var4.get(var11);
            var10.append(Text.literal(var12.text()).setStyle(var12.style()));
         }

         return var10;
      } else {
         return var0 == null ? Text.empty() : var0.copy();
      }
   }

   public static Text II1Il11l111II11IIl(Text var0, boolean var1) {
      OrderedText var2 = var0.asOrderedText();
      MutableText var3 = Text.empty();
      StringBuilder var4 = new StringBuilder();
      Style[] var5 = new Style[]{Style.EMPTY};
      int[] var6 = new int[]{0};
      boolean[] var7 = new boolean[]{false};
      var2.accept((var5x, var6x, var7x) -> {
         if (var6[0] > 2) {
            var7[0] = true;
            return false;
         }

         if (!var6x.equals(var5[0])) {
            if (!var4.isEmpty()) {
               var3.append(Text.literal(var4.toString()).setStyle(var5[0]));
               var4.setLength(0);
            }

            var5[0] = var6x;
         }

         var4.appendCodePoint(var7x);
         if (Character.isWhitespace(var7x)) {
            var6[0]++;
         }

         return true;
      });
      if (var4.length() > 0) {
         var3.append(Text.literal(var4.toString()).setStyle(var5[0]));
      }

      if (var1 && var7[0]) {
         Style var8 = var5[0] != null ? var5[0] : var0.getStyle();
         var3.append(Text.literal("…").setStyle(var8));
      }

      return var3;
   }

   public static MutableText IllI1l1l1(Text var0, String var1, Text var2) {
      String var3 = var0.getString();
      int var4 = var3.indexOf(var1);
      if (var4 == -1) {
         return var0.copy();
      }

      OrderedText var5 = var0.asOrderedText();
      ArrayList var6 = new ArrayList();
      StringBuilder var7 = new StringBuilder();
      var5.accept((var2x, var3x, var4x) -> {
         String var5x = new String(Character.toChars(var4x));
         var6.add(new I1lII1l11IIIlI.II1Il11l111II11IIl(var5x, var3x));
         var7.append(var5x);
         return true;
      });
      var3 = var7.toString();
      int var8 = var4 + var1.length();

      while (var8 < var3.length()) {
         int var9 = var3.codePointAt(var8);
         if (!Character.isWhitespace(var9)) {
            break;
         }

         var8 += Character.charCount(var9);
      }

      if (var8 >= var3.length()) {
         return var0.copy();
      }

      int var17 = var8;

      while (var17 < var3.length()) {
         int var10 = var3.codePointAt(var17);
         if (Character.isWhitespace(var10)) {
            break;
         }

         var17 += Character.charCount(var10);
      }

      MutableText var18 = IllI1l1l1(var2, 1);
      if (var18.getString().isEmpty()) {
         var18 = IllI1l1l1(var2, 0);
      }

      int var11 = var3.codePointCount(0, var8);
      int var12 = var3.codePointCount(0, var17);
      MutableText var13 = Text.empty();

      for (int var14 = 0; var14 < var11; var14++) {
         I1lII1l11IIIlI.II1Il11l111II11IIl var15 = (I1lII1l11IIIlI.II1Il11l111II11IIl)var6.get(var14);
         var13.append(Text.literal(var15.text()).setStyle(var15.style()));
      }

      var13.append(var18.copy());

      for (int var19 = var12; var19 < var6.size(); var19++) {
         I1lII1l11IIIlI.II1Il11l111II11IIl var20 = (I1lII1l11IIIlI.II1Il11l111II11IIl)var6.get(var19);
         var13.append(Text.literal(var20.text()).setStyle(var20.style()));
      }

      return var13;
   }

   @Generated
   private I1lII1l11IIIlI() {
      throw new UnsupportedOperationException("This is a utility class and cannot be instantiated");
   }

   private static MutableText IllI1l1l1(Text var0, int var1) {
      OrderedText var2 = var0.asOrderedText();
      ArrayList var3 = new ArrayList();
      StringBuilder var4 = new StringBuilder();
      var2.accept((var2x, var3x, var4x) -> {
         String var5x = new String(Character.toChars(var4x));
         var3.add(new I1lII1l11IIIlI.II1Il11l111II11IIl(var5x, var3x));
         var4.append(var5x);
         return true;
      });
      String var5 = var4.toString();
      int var6 = 0;

      for (int var7 = 0; var7 < var5.length(); var6++) {
         while (var7 < var5.length()) {
            int var8 = var5.codePointAt(var7);
            if (!Character.isWhitespace(var8)) {
               break;
            }

            var7 += Character.charCount(var8);
         }

         if (var7 >= var5.length()) {
            break;
         }

         int var15 = var7;

         while (true) {
            if (var7 < var5.length()) {
               int var9 = var5.codePointAt(var7);
               if (!Character.isWhitespace(var9)) {
                  var7 += Character.charCount(var9);
                  continue;
               }
            }

            int var16 = var7;
            if (var6 == var1) {
               int var10 = var5.codePointCount(0, var15);
               int var11 = var5.codePointCount(0, var16);
               MutableText var12 = Text.empty();

               for (int var13 = var10; var13 < var11; var13++) {
                  I1lII1l11IIIlI.II1Il11l111II11IIl var14 = (I1lII1l11IIIlI.II1Il11l111II11IIl)var3.get(var13);
                  var12.append(Text.literal(var14.text()).setStyle(var14.style()));
               }

               return var12;
            }
            break;
         }
      }

      return Text.empty();
   }

   public static MutableText IllI1l1l1(Text var0, String var1, String var2) {
      return II1Il11l111II11IIl(var0, var1, var1x -> {
         Style var2x = var1x.get(0).style() != null ? var1x.get(0).style() : Style.EMPTY;
         return Text.literal(var2).setStyle(var2x);
      });
   }

   public static MutableText l1lll11l1l(Text var0, String var1) {
      if (var1 != null && !var1.isEmpty()) {
         OrderedText var2 = var0.asOrderedText();
         ArrayList var3 = new ArrayList();
         StringBuilder var4 = new StringBuilder();
         var2.accept((var2x, var3x, var4x) -> {
            String var5x = new String(Character.toChars(var4x));
            var3.add(new I1lII1l11IIIlI.II1Il11l111II11IIl(var5x, var3x));
            var4.append(var5x);
            return true;
         });
         String var5 = var4.toString();
         int var6 = var5.indexOf(var1);
         if (var6 == -1) {
            return Text.empty();
         }

         MutableText var7 = Text.empty();

         for (int var8 = 0; var8 < var6; var8++) {
            I1lII1l11IIIlI.II1Il11l111II11IIl var9 = (I1lII1l11IIIlI.II1Il11l111II11IIl)var3.get(var8);
            var7.append(Text.literal(var9.text()).setStyle(var9.style()));
         }

         return var7;
      } else {
         return Text.empty();
      }
   }

   public static String lIIlIllIIll1(String var0) {
      if (var0.isEmpty()) {
         return var0;
      }

      char[] var1 = new char[var0.length()];

      for (int var2 = 0; var2 < var0.length(); var2++) {
         char var3 = var0.charAt(var2);
         boolean var4 = var3 >= 1040 && var3 <= 1071 || var3 == 1025;
         char var5 = Character.toLowerCase(var3);
         int var6 = "ёйцукенгшщзхъфывапролджэячсмитьбю".indexOf(var5);
         if (var6 != -1) {
            char var7 = "`qwertyuiop[]asdfghjkl;'zxcvbnm,.".charAt(var6);
            var1[var2] = var4 ? Character.toUpperCase(var7) : var7;
         } else {
            var1[var2] = var3;
         }
      }

      return new String(var1);
   }

   public static Text II1Il11l111II11IIl(Text var0, String var1, boolean var2) {
      if (var1 != null && !var1.isEmpty()) {
         OrderedText var3 = var0.asOrderedText();
         MutableText var4 = Text.empty();
         StringBuilder var5 = new StringBuilder();
         Style[] var6 = new Style[]{Style.EMPTY};
         StringBuilder var7 = new StringBuilder();
         boolean[] var8 = new boolean[]{false};
         var3.accept((var6x, var7x, var8x) -> {
            String var9x = new String(Character.toChars(var8x));
            if (var7.toString().contains(var1)) {
               var8[0] = true;
               return false;
            }

            var7.append(var9x);
            if (!var7x.equals(var6[0])) {
               if (var5.length() > 0) {
                  var4.append(Text.literal(var5.toString()).setStyle(var6[0]));
                  var5.setLength(0);
               }

               var6[0] = var7x;
            }

            var5.append(var9x);
            return true;
         });
         if (var5.length() > 0) {
            var4.append(Text.literal(var5.toString()).setStyle(var6[0]));
         }

         if (var2 && var8[0]) {
            Style var9 = var6[0] != null ? var6[0] : var0.getStyle();
            var4.append(Text.literal("…").setStyle(var9));
         }

         return var4;
      } else {
         return var0;
      }
   }

   private static MutableText II1Il11l111II11IIl(Text var0, String var1, Function<List<I1lII1l11IIIlI.II1Il11l111II11IIl>, Text> var2) {
      OrderedText var3 = var0.asOrderedText();
      MutableText var4 = Text.empty();
      ArrayList var5 = new ArrayList();
      Runnable var6 = () -> {
         if (!var5.isEmpty()) {
            StringBuilder var4x = new StringBuilder();

            for (I1lII1l11IIIlI.II1Il11l111II11IIl var6x : var5) {
               var4x.append(var6x.text());
            }

            String var8 = var4x.toString();
            if (var8.equals(var1)) {
               var4.append((Text)var2.apply(var5));
            } else {
               for (I1lII1l11IIIlI.II1Il11l111II11IIl var7 : var5) {
                  var4.append(Text.literal(var7.text()).setStyle(var7.style()));
               }
            }

            var5.clear();
         }
      };
      var3.accept((var3x, var4x, var5x) -> {
         String var6x = new String(Character.toChars(var5x));
         boolean var7 = Character.isLetterOrDigit(var5x) || var5x == 95;
         if (var7) {
            var5.add(new I1lII1l11IIIlI.II1Il11l111II11IIl(var6x, var4x));
         } else {
            var6.run();
            var4.append(Text.literal(var6x).setStyle(var4x));
         }

         return true;
      });
      var6.run();
      return var4;
   }

   private static int __aetherealVaultGate() {
      return 23070;
   }

   public static MutableText II1Il11l111II11IIl(Text var0, Text var1, Text var2) {
      String var3 = var0.getString();
      String var4 = var1.getString();
      if (var4 != null && !var4.isEmpty()) {
         int var5 = var3.indexOf(var4);
         if (var5 == -1) {
            return var0.copy();
         }

         int var6 = var5 + var4.length();
         int var7 = var3.codePointCount(0, var5);
         int var8 = var3.codePointCount(0, var6);
         OrderedText var9 = var0.asOrderedText();
         ArrayList var10 = new ArrayList();
         var9.accept((var1x, var2x, var3x) -> {
            var10.add(new I1lII1l11IIIlI.II1Il11l111II11IIl(new String(Character.toChars(var3x)), var2x));
            return true;
         });
         MutableText var11 = Text.empty();

         for (int var12 = 0; var12 < var10.size(); var12++) {
            if (var12 == var7) {
               var11.append(var2.copy());
            }

            if (var12 < var7 || var12 >= var8) {
               I1lII1l11IIIlI.II1Il11l111II11IIl var13 = (I1lII1l11IIIlI.II1Il11l111II11IIl)var10.get(var12);
               var11.append(Text.literal(var13.text()).setStyle(var13.style()));
            }
         }

         return var11;
      } else {
         return var0.copy();
      }
   }

   public static MutableText l1I1IlllIlI(Text var0, String var1, Text var2) {
      return II1Il11l111II11IIl(var0, var1, var1x -> var2.copy());
   }

   public static String lIl1IllIII1lI(double var0) {
      if (__avt == 23070) {
         return String.format(Locale.US, "%.1f", var0);
      } else {
         throw new IllegalStateException();
      }
   }

   public static MutableText lIIl11l111lIIl1ll(Text var0, String var1) {
      OrderedText var2 = var0.asOrderedText();
      int[] var3 = new int[]{0};
      var2.accept((var1x, var2x, var3x) -> {
         var3[0]++;
         return true;
      });
      if (var3[0] == 0) {
         return var0.copy();
      }

      int var4 = var3[0] - 1;
      MutableText var5 = Text.empty();
      StringBuilder var6 = new StringBuilder();
      Style[] var7 = new Style[]{null};
      int[] var8 = new int[]{0};
      var2.accept((var6x, var7x, var8x) -> {
         boolean var9 = var8[0] == var4;
         if (var7[0] == null || !var7[0].equals(var7x)) {
            II1Il11l111II11IIl(var5, var6, var7[0]);
            var7[0] = var7x;
         }

         if (var9) {
         }

         var6.appendCodePoint(var8x);
         var8[0]++;
         return true;
      });
      II1Il11l111II11IIl(var5, var6, var7[0]);
      return var5;
   }

   public static Text ItemFilter(Text var0) {
      if (__avt == 23070) {
         OrderedText var1 = var0.asOrderedText();
         MutableText var2 = Text.empty();
         StringBuilder var3 = new StringBuilder();
         Style[] var4 = new Style[]{Style.EMPTY};
         boolean[] var5 = new boolean[]{true};
         var1.accept((var4x, var5x, var6) -> {
            if (var5[0] && Character.isWhitespace(var6)) {
               return true;
            }

            var5[0] = false;
            if (!var5x.equals(var4[0])) {
               if (var3.length() > 0) {
                  var2.append(Text.literal(var3.toString()).setStyle(var4[0]));
                  var3.setLength(0);
               }

               var4[0] = var5x;
            }

            var3.appendCodePoint(var6);
            return true;
         });
         if (var3.length() > 0) {
            var2.append(Text.literal(var3.toString()).setStyle(var4[0]));
         }

         return var2;
      } else {
         throw new IllegalStateException();
      }
   }

   public static final class II1Il11l111II11IIl {
      private final String wD;
      private final Style wE;
      private static final int __avt = 23070;

      @Override
      public final int hashCode() {
         return java.util.Objects.hash(this.wD, this.wE);
      }

      public String text() {
         return this.wD;
      }

      private static int __aetherealVaultGate() {
         return 23070;
      }

      public II1Il11l111II11IIl(String var1, Style var2) {
         this.wD = var1;
         this.wE = var2;
      }

      @Override
      public final String toString() {
         return "II1Il11l111II11IIl[" + "text=" + this.wD + ", " + "style=" + this.wE + "]";
      }

      public Style style() {
         return this.wE;
      }
   }
}
