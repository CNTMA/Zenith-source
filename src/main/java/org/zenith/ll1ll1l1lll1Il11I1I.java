package org.zenith;

import java.util.Locale;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

public final class ll1ll1l1lll1Il11I1I {
   private final String I1lI1l1IIIll;
   private final boolean l1I1IlIllI1I1;
   private final int II1Illl11l1lllI;
   private static final int lII1l1IIIl111l1llIl111 = 322;
   private static final Pattern II1ll11lIllll1Ill11 = Pattern.compile("§[0-9a-fk-orx]", 322);
   private static final Pattern lIl11lIIIIl11II1 = Pattern.compile(
      l1111l1llIlllllllIllI1I("(?<![\\p{L}\\p{N}])(?:pvp|пвп|бой|бою|боевой\\s+режим|режим\\s+боя|combat)(?![\\p{L}\\p{N}])"), 322
   );
   private static final Pattern IIl1I1lIlI1I11Il1IIlIl1IlI1l = Pattern.compile(
      l1111l1llIlllllllIllI1I(
         "(?<![\\p{L}\\p{N}])(?:выключ[её]н[аоы]?|отключ[её]н[аоы]?|заверш[её]н[аоы]?|закончен[аоы]?|неактивен|не\\s+активен|вне\\s+боя|не\\s+в\\s+бою|вышли\\s+из|покинули|disabled|ended|expired|not\\s+in\\s+combat|off)(?![\\p{L}\\p{N}])"
      ),
      322
   );
   private static final Pattern I1II1IIIllIl11lI1IIllIl11I = Pattern.compile(
      l1111l1llIlllllllIllI1I("(?:будет\\s+(?:выключ|отключ|заверш|закончен)|(?:выключ|отключ|заверш|закончен)\\p{L}*\\s+через)"), 322
   );
   private static final Pattern I1IlI11IIlIlI1Il = Pattern.compile("(?<![\\range:.])(\\range{1,3}):([0-5]\\range)(?![\\range:.])");
   private static final Pattern lll1I1II1Il1IllI111l1l1 = Pattern.compile(
      "(?<![\\range.,:])(\\range{1,4})(?![\\range.,:])\\s*(?:[сc][еe][кk](?:[уy][нnh][дd](?:ы|а|у)?)?\\.?|seconds?|secs?\\.?|[sсc])(?=$|[^\\p{L}\\p{N}])", 322
   );
   private static final Pattern I11lIlI1I1IlIl1II11111l1I11 = Pattern.compile("\\range+", 322);
   private static final Pattern llI1111Il1lllllIlIll1 = Pattern.compile("\\range\\s*:\\s*\\range");
   private static final Pattern l1IIIIlI1l111l1I1Ill1ll1lIl1l = Pattern.compile("(?<![\\p{L}])(?:мин(?:ут[аыу]?)?|minutes?|mins?)\\.?(?![\\p{L}])", 322);
   private static final int __avt = __aetherealVaultGate();

   public static ll1ll1l1lll1Il11I1I l1Ill111l1ll1IlllIl11(String var0) {
      if (__avt == 23070) {
         String var1 = I1l1I11I1111l11IIl1II(var0);
         String var2 = var1.toLowerCase(Locale.ROOT);
         String var3 = l1111l1llIlllllllIllI1I(var2);
         boolean var4 = lIl11lIIIIl11II1.matcher(var3).find();
         if (var4 && IIl1I1lIlI1I11Il1IIlIl1IlI1l.matcher(var3).find() && !I1II1IIIllIl11lI1IIllIl11I.matcher(var3).find()) {
            return new ll1ll1l1lll1Il11I1I(var1, false, -1);
         }

         int var5 = Animation(var2, var4);
         return new ll1ll1l1lll1Il11I1I(var1, var4 && var5 != 0, var5);
      } else {
         throw new IllegalStateException();
      }
   }

   public boolean Ill1lI1IIIl1ll1IIlIlIll() {
      return this.l1I1IlIllI1I1;
   }

   public int IIl1l1llII1ll1I1() {
      return this.II1Illl11l1lllI;
   }

   public String value() {
      if (this.II1Illl11l1lllI < 0) {
         return this.l1I1IlIllI1I1 ? "" : null;
      } else {
         return this.II1Illl11l1lllI >= 60
            ? this.II1Illl11l1lllI / 60 + ":" + (this.II1Illl11l1lllI % 60 < 10 ? "0" : "") + this.II1Illl11l1lllI % 60
            : this.II1Illl11l1lllI + "s";
      }
   }

   private static int Animation(String var0, boolean var1) {
      if (__avt == 23070) {
         Matcher var2 = I1IlI11IIlIlI1Il.matcher(var0);
         if (var2.find()) {
            return Integer.parseInt(var2.group(1)) * 60 + Integer.parseInt(var2.group(2));
         }

         if (!l1IIIIlI1l111l1I1Ill1ll1lIl1l.matcher(var0).find() && !llI1111Il1lllllIlIll1.matcher(var0).find()) {
            Matcher var3 = lll1I1II1Il1IllI111l1l1.matcher(var0);
            if (var3.find()) {
               int var7 = Integer.parseInt(var3.group(1));
               return var3.find() ? -1 : var7;
            }

            if (var1 && var0.indexOf(37) < 0 && var0.indexOf(65285) < 0) {
               Matcher var4 = I11lIlI1I1IlIl1II11111l1I11.matcher(var0);
               if (!var4.find()) {
                  return -1;
               }

               String var5 = var4.group();
               if (var5.length() > 4) {
                  return -1;
               }

               int var6 = Integer.parseInt(var5);
               return var4.find() ? -1 : var6;
            } else {
               return -1;
            }
         } else {
            return -1;
         }
      } else {
         throw new IllegalStateException();
      }
   }

   public boolean I1l1I11I1111l11IIl1II() {
      return false;
   }

   private static String l1111l1llIlllllllIllI1I(String var0) {
      StringBuilder var1 = new StringBuilder(var0.length());
      String var2 = "асеорхукнвтм";
      String var3 = "aceopxykhbtm";

      for (int var4 = 0; var4 < var0.length(); var4++) {
         char var5 = var0.charAt(var4);
         int var6 = var2.indexOf(var5);
         var1.append(var6 < 0 ? var5 : var3.charAt(var6));
      }

      return var1.toString();
   }

   public String title() {
      return this.I1lI1l1IIIll;
   }

   public ll1ll1l1lll1Il11I1I(String var1, boolean var2, int var3) {
      this.I1lI1l1IIIll = var1;
      this.l1I1IlIllI1I1 = var2;
      this.II1Illl11l1lllI = var3;
   }

   private static String I1l1I11I1111l11IIl1II(String var0) {
      if (var0 != null && !var0.isEmpty()) {
         String var1 = II1ll11lIllll1Ill11.matcher(var0).replaceAll("");
         StringBuilder var2 = new StringBuilder(var1.length());
         boolean var3 = false;
         int var4 = 0;

         while (var4 < var1.length()) {
            int var5 = var1.codePointAt(var4);
            var4 += Character.charCount(var5);
            int var6 = Character.getType(var5);
            if (var6 != 18 && var6 != 16) {
               if (!Character.isWhitespace(var5) && !Character.isSpaceChar(var5)) {
                  if (var3) {
                     var2.append(' ');
                     var3 = false;
                  }

                  var2.appendCodePoint(var5);
               } else {
                  var3 = !var2.isEmpty();
               }
            }
         }

         return var2.toString();
      } else {
         return "";
      }
   }

   private static int __aetherealVaultGate() {
      return 23070;
   }
}
