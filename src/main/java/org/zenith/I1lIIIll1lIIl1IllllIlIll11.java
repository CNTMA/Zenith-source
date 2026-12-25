package org.zenith;

import java.lang.runtime.ObjectMethods;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import java.util.Random;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import lombok.Generated;
import net.minecraft.text.MutableText;
import net.minecraft.text.OrderedText;
import net.minecraft.text.Style;
import net.minecraft.text.Text;
import net.minecraft.util.Language;
import org.jetbrains.annotations.Nullable;
import org.zenith.client.modules.impl.misc.StreamerMode;

public final class I1lIIIll1lIIl1IllllIlIll11 {
   private static final Pattern wj = Pattern.compile("(?size2)(?:соло|дуо|трио|клан)?[\\s-]*лайт[\\s#]*\\range*");
   private static final Pattern wk = Pattern.compile("(?i)^(?:§.)*\\s*(XYZ|Block|Chunk|Targeted Block|Targeted Fluid)\\b");
   private static final Pattern wl = Pattern.compile("-?\\range+(?:\\.\\range+)?");
   private static long wm;
   private static long wn;
   private static boolean wo;
   private static final Pattern wp = Pattern.compile("(?i)онлайн:\\s*(\\range+)");
   private static final Pattern wq = Pattern.compile("[\\s#◀▶\\-]+");
   private static final I1lIIIll1lIIl1IllllIlIll11.l1I1IlllIlI[] wr = new I1lIIIll1lIIl1IllllIlIll11.l1I1IlllIlI[]{
      new I1lIIIll1lIIl1IllllIlIll11.l1I1IlllIlI(), new I1lIIIll1lIIl1IllllIlIll11.l1I1IlllIlI()
   };
   private static int ws;
   private static final int __avt = __aetherealVaultGate();

   private static Text I1l11IIlIIIll1l1lI1II(Text var0) {
      List var1 = l11IllI1I11(var0);
      List var2 = CosmeticsConfig(var1);
      ArrayList var3 = new ArrayList(var2.size());
      boolean var4 = false;

      for (List var6 : var2) {
         String var7 = lIl1IllIII1lI(var6);
         String var8 = var7.trim();
         if (l1I11III1lllIII1l(var8)) {
            if (ll1I1Il1l1lIl1I111l1I1lI1()) {
               Text var9 = l1lll11l1l(var6, var8);
               if (var9 != null) {
                  var3.add(l11IllI1I11(var9));
                  var4 = true;
                  continue;
               }
            }

            var4 = true;
         } else {
            List var10 = l1I1IlllIlI(var6, var7, IIII1l11II1lIlII1l());
            if (!var10.equals(var6)) {
               var4 = true;
            }

            var3.add(var10);
         }
      }

      return var4 ? CosmeticsAssets(var3) : var0;
   }

   private static long l1lll11l1l(Random var0) {
      long var1 = (50000L + var0.nextInt(850000)) / 512L * 512L;
      return var0.nextBoolean() ? var1 : -var1;
   }

   private static int __aetherealVaultGate() {
      return 23070;
   }

   @Nullable
   private static Text l1lll11l1l(List<I1lIIIll1lIIl1IllllIlIll11.II1Il11l111II11IIl> var0, String var1) {
      String var2 = var1.toLowerCase(Locale.ROOT);
      if (var2.equals("анархия")) {
         return CosmeticsAssets(List.of(var0));
      } else if (var2.startsWith("онлайн:")) {
         Text var4 = StreamerMode.IlIII1IIlIlll.I1I1lI1I1III1IIlll111Ill1llI();
         return (Text)(var4 != null ? var4.copy() : l1I1IlllIlI(CosmeticsAssets(List.of(var0)), StreamerMode.IlIII1IIlIlll.lII1lI1lII1l()));
      } else if (I1I111ll(var1)) {
         Text var3 = StreamerMode.IlIII1IIlIlll.IIlIl11lllll111l1ll11llIllI1();
         return (Text)(var3 != null ? var3.copy() : CosmeticsAssets(List.of(l1I1IlllIlI(var0, lIl1IllIII1lI(var0), IIII1l11II1lIlII1l()))));
      } else {
         return null;
      }
   }

   @Nullable
   public static String l1I1IIl111Il1l1l(@Nullable Text var0) {
      if (var0 == null) {
         return null;
      }

      Matcher var1 = wj.matcher(var0.getString());
      if (!var1.find()) {
         return null;
      }

      String var2 = var1.group().trim();
      return var2.isEmpty() ? null : var2;
   }

   private static boolean I1I111ll(String var0) {
      if (var0.isEmpty()) {
         return false;
      }

      String var1 = wq.matcher(var0).replaceAll("");
      return wj.matcher(var0).matches() || wj.matcher(var1).matches();
   }

   private static boolean ll1I1Il1l1lIl1I111l1I1lI1() {
      if (__avt == 23070) {
         return StreamerMode.IlIII1IIlIlll.llI1ll11II1l1();
      } else {
         throw new IllegalStateException();
      }
   }

   private static int I1111lII1IIl1Il1I1lIIIlI11llI(String var0) {
      return var0.length() - var0.indexOf(46) - 1;
   }

   @Generated
   private I1lIIIll1lIIl1IllllIlIll11() {
      throw new UnsupportedOperationException("This is a utility class and cannot be instantiated");
   }

   public static boolean IIl1IlII1III1IIl1IIl(@Nullable Text var0) {
      return var0 == null ? false : Rotation(var0.getString());
   }

   @Nullable
   public static Text l11II1IIl1IIlIll1IIl(@Nullable Text var0) {
      if (var0 == null) {
         return null;
      }

      for (List var2 : CosmeticsConfig(l11IllI1I11(var0))) {
         String var3 = lIl1IllIII1lI(var2).trim();
         if (I1I111ll(var3)) {
            return CosmeticsAssets(List.of(var2));
         }
      }

      return null;
   }

   private static Text l1I1IlllIlI(Text var0, int var1) {
      if (var1 <= 0) {
         return var0.copy();
      }

      String var2 = var0.getString();
      Matcher var3 = wp.matcher(var2);
      if (!var3.find()) {
         return var0.copy();
      }

      List var4 = l11IllI1I11(var0);
      int var5 = var3.start(1);
      int var6 = var3.end(1);
      String var7 = String.valueOf(var1);
      ArrayList var8 = new ArrayList(var4.size() - (var6 - var5) + var7.length());

      for (int var9 = 0; var9 < var5 && var9 < var4.size(); var9++) {
         var8.add((I1lIIIll1lIIl1IllllIlIll11.II1Il11l111II11IIl)var4.get(var9));
      }

      Style var11 = var5 < var4.size() ? ((I1lIIIll1lIIl1IllllIlIll11.II1Il11l111II11IIl)var4.get(var5)).style() : Style.EMPTY;

      for (int var10 = 0; var10 < var7.length(); var10++) {
         var8.add(new I1lIIIll1lIIl1IllllIlIll11.II1Il11l111II11IIl(var7.charAt(var10), var11));
      }

      for (int var12 = var6; var12 < var4.size(); var12++) {
         var8.add((I1lIIIll1lIIl1IllllIlIll11.II1Il11l111II11IIl)var4.get(var12));
      }

      return CosmeticsAssets(List.of(var8));
   }

   private static List<List<I1lIIIll1lIIl1IllllIlIll11.II1Il11l111II11IIl>> CosmeticsConfig(List<I1lIIIll1lIIl1IllllIlIll11.II1Il11l111II11IIl> var0) {
      ArrayList var1 = new ArrayList();
      ArrayList var2 = new ArrayList();

      for (I1lIIIll1lIIl1IllllIlIll11.II1Il11l111II11IIl var4 : var0) {
         if (var4.IlI11I11llII1IIl11IlllI() == '\n') {
            var1.add(var2);
            var2 = new ArrayList();
         } else {
            var2.add(var4);
         }
      }

      var1.add(var2);
      return var1;
   }

   private static boolean IIlI1lI1lI1Il1l111lIl111IIlll(String var0) {
      return var0.contains("-◆-") && wj.matcher(var0).find();
   }

   public static int I1l1I1II1ll1ll1111(int var0) {
      II11IlIll1lIlI1I1lI();
      return (int)(var0 + wm);
   }

   public static Text l1IIIIl1lII1IlIIIll1(Text var0) {
      List var1 = l11IllI1I11(var0);
      return CosmeticsAssets(List.of(l1I1IlllIlI(var1, lIl1IllIII1lI(var1), "лайт")));
   }

   @Nullable
   public static Text IIIlll111l111(@Nullable Text var0) {
      if (var0 == null) {
         return null;
      }

      for (List var2 : CosmeticsConfig(l11IllI1I11(var0))) {
         String var3 = lIl1IllIII1lI(var2).trim();
         if (var3.toLowerCase(Locale.ROOT).startsWith("онлайн:")) {
            return CosmeticsAssets(List.of(var2));
         }
      }

      return null;
   }

   private static Text CosmeticsAssets(List<List<I1lIIIll1lIIl1IllllIlIll11.II1Il11l111II11IIl>> var0) {
      MutableText var1 = Text.empty();
      Style var2 = Style.EMPTY;

      for (int var3 = 0; var3 < var0.size(); var3++) {
         if (var3 > 0) {
            var1.append(Text.literal("\n").setStyle(var2));
         }

         List var4 = (List)var0.get(var3);
         if (!var4.isEmpty()) {
            var1.append(Ill1lI1III11I111IlIIl(var4));
            var2 = ((I1lIIIll1lIIl1IllllIlIll11.II1Il11l111II11IIl)var4.getLast()).style();
         }
      }

      return var1;
   }

   private static void II1Il11l111II11IIl(MutableText var0, StringBuilder var1, Style var2) {
      if (!var1.isEmpty()) {
         var0.append(Text.literal(var1.toString()).setStyle(var2 == null ? Style.EMPTY : var2));
         var1.setLength(0);
      }
   }

   public static void isActive() {
   }

   @Nullable
   public static Text I1I1lI111lII1(@Nullable Text var0) {
      if (isActive_R1() && var0 != null) {
         String var1 = var0.getString();
         if (IIlI1lI1lI1Il1l111lIl111IIlll(var1)) {
            if (ll1I1Il1l1lIl1I111l1I1lI1()) {
               Text var4 = StreamerMode.IlIII1IIlIlll.l1lll1lIII1l11();
               if (var4 != null) {
                  return var4.copy();
               }

               List var3 = l11IllI1I11(var0);
               return CosmeticsAssets(List.of(l1I1IlllIlI(var3, lIl1IllIII1lI(var3), IIII1l11II1lIlII1l())));
            } else {
               return null;
            }
         } else if (!Rotation(var1)) {
            return var0;
         } else if (ll1I1Il1l1lIl1I111l1I1lI1()) {
            Text var2 = StreamerMode.IlIII1IIlIlll.lI1IIIl11IlI11I();
            return (Text)(var2 != null ? var2.copy() : l1I1IlllIlI(var0, StreamerMode.IlIII1IIlIlll.lII1lI1lII1l()));
         } else {
            return null;
         }
      } else {
         return var0;
      }
   }

   public static boolean isActive_R1() {
      if (__avt == 23070) {
         return StreamerMode.IlIII1IIlIlll.isEnabled();
      } else {
         throw new IllegalStateException();
      }
   }

   private static String I1l1I1IIIIl111I1Ill1ll1lI111I(String var0) {
      if (var0 == null) {
         return null;
      }

      Matcher var1 = wk.matcher(var0);
      if (!var1.find()) {
         return var0;
      }

      II11IlIll1lIlI1I1lI();
      boolean var2 = var1.group(1).equalsIgnoreCase("Chunk");
      long var3 = var2 ? wm >> 4 : wm;
      long var5 = var2 ? wn >> 4 : wn;
      Matcher var7 = wl.matcher(var0);
      StringBuilder var8 = new StringBuilder(var0.length());

      for (int var9 = 0; var7.find(); var9++) {
         String var10 = var7.group();

         long var11 = switch (var9) {
            case 0 -> var3;
            default -> 0L;
            case 2 -> var5;
            case 5 -> var2 ? wm >> 9 : 0L;
            case 6 -> var2 ? wn >> 9 : 0L;
         };
         String var13 = var10;
         if (var11 != 0L) {
            try {
               var13 = var10.contains(".")
                  ? String.format(Locale.US, "%." + I1111lII1IIl1Il1I1lIIIlI11llI(var10) + "f", Double.parseDouble(var10) + var11)
                  : String.valueOf(Long.parseLong(var10) + var11);
            } catch (NumberFormatException var15) {
            }
         }

         var7.appendReplacement(var8, Matcher.quoteReplacement(var13));
      }

      var7.appendTail(var8);
      return var8.toString();
   }

   @Nullable
   public static Text Ill111IlI11l(@Nullable Text var0) {
      if (var0 != null && isActive_R1()) {
         Language var1 = Language.getInstance();
         boolean var2 = ll1I1Il1l1lIl1I111l1I1lI1();
         Text var3 = StreamerMode.IlIII1IIlIlll.I1I1lI1I1III1IIlll111Ill1llI();
         int var4 = StreamerMode.IlIII1IIlIlll.lII1lI1lII1l();
         Text var5 = StreamerMode.IlIII1IIlIlll.IIlIl11lllll111l1ll11llIllI1();
         String var6 = IIII1l11II1lIlII1l();

         for (I1lIIIll1lIIl1IllllIlIll11.l1I1IlllIlI var10 : wr) {
            if (var10.wv == var0
               && var10.llI1ll1IIll1lIIIl111I11l == var1
               && var10.ww == var2
               && var10.wx == var3
               && var10.lIIIlIlI1IlI1IIIll11 == var4
               && var10.wy == var5
               && var6.equals(var10.wz)) {
               return var10.wA;
            }
         }

         Text var11 = I1l11IIlIIIll1l1lI1II(var0);
         I1lIIIll1lIIl1IllllIlIll11.l1I1IlllIlI var12 = wr[ws];
         ws = (ws + 1) % wr.length;
         var12.wv = var0;
         var12.llI1ll1IIll1lIIIl111I11l = var1;
         var12.ww = var2;
         var12.wx = var3;
         var12.lIIIlIlI1IlI1IIIll11 = var4;
         var12.wy = var5;
         var12.wz = var6;
         var12.wA = var11;
         return var11;
      } else {
         return var0;
      }
   }

   private static String lIl1IllIII1lI(List<I1lIIIll1lIIl1IllllIlIll11.II1Il11l111II11IIl> var0) {
      StringBuilder var1 = new StringBuilder(var0.size());

      for (I1lIIIll1lIIl1IllllIlIll11.II1Il11l111II11IIl var3 : var0) {
         var1.append(var3.IlI11I11llII1IIl11IlllI());
      }

      return var1.toString();
   }

   private static void II11IlIll1lIlI1I1lI() {
      if (!wo) {
         Random var0 = new Random();
         wm = l1lll11l1l(var0);
         wn = l1lll11l1l(var0);
         wo = true;
      }
   }

   private static List<I1lIIIll1lIIl1IllllIlIll11.II1Il11l111II11IIl> l11IllI1I11(Text var0) {
      ArrayList var1 = new ArrayList();
      OrderedText var2 = var0.asOrderedText();
      var2.accept((var1x, var2x, var3) -> {
         String var4 = new String(Character.toChars(var3));

         for (int var5 = 0; var5 < var4.length(); var5++) {
            var1.add(new I1lIIIll1lIIl1IllllIlIll11.II1Il11l111II11IIl(var4.charAt(var5), var2x));
         }

         return true;
      });
      return var1;
   }

   public static boolean lIll1Il1lll111l11l1I1llllI(@Nullable Text var0) {
      return var0 == null ? false : I1I1lI111lII1(var0) == null;
   }

   public static List<String> IIIl1lIl1I1111llIlI1IIlIlI(List<String> var0) {
      if (isActive_R1() && var0 != null) {
         ArrayList var1 = new ArrayList(var0.size());

         for (String var3 : var0) {
            var1.add(I1l1I1IIIIl111I1Ill1ll1lI111I(var3));
         }

         return var1;
      } else {
         return var0;
      }
   }

   public static int lI1IlIl1I11II111l11l(@Nullable Text var0) {
      if (var0 == null) {
         return -1;
      }

      Matcher var1 = wp.matcher(var0.getString());
      return var1.find() ? Integer.parseInt(var1.group(1)) : -1;
   }

   public static int AgentRotationConfig(int var0) {
      II11IlIll1lIlI1I1lI();
      return (int)(var0 + wn);
   }

   private static String IIII1l11II1lIlII1l() {
      if (ll1I1Il1l1lIl1I111l1I1lI1()) {
         String var0 = StreamerMode.IlIII1IIlIlll.ll11l1111lIll();
         if (var0 != null && !var0.isEmpty()) {
            return var0;
         }
      }

      return "лайт";
   }

   private static boolean Rotation(String var0) {
      return var0.toLowerCase(Locale.ROOT).startsWith("онлайн:");
   }

   private static List<I1lIIIll1lIIl1IllllIlIll11.II1Il11l111II11IIl> l1I1IlllIlI(
      List<I1lIIIll1lIIl1IllllIlIll11.II1Il11l111II11IIl> var0, String var1, String var2
   ) {
      Matcher var3 = wj.matcher(var1);
      if (!var3.find()) {
         return var0;
      }

      ArrayList var4 = new ArrayList(var0.size());
      var3.reset();

      int var5;
      for (var5 = 0; var3.find(); var5 = var3.end()) {
         var4.addAll(var0.subList(var5, var3.start()));
         Style var6 = ((I1lIIIll1lIIl1IllllIlIll11.II1Il11l111II11IIl)var0.get(var3.start())).style();

         for (int var7 = 0; var7 < var2.length(); var7++) {
            var4.add(new I1lIIIll1lIIl1IllllIlIll11.II1Il11l111II11IIl(var2.charAt(var7), var6));
         }
      }

      var4.addAll(var0.subList(var5, var0.size()));
      return var4;
   }

   public static boolean lIIIlI1III1(@Nullable Text var0) {
      return var0 == null ? false : IIlI1lI1lI1Il1l111lIl111IIlll(var0.getString());
   }

   private static MutableText Ill1lI1III11I111IlIIl(List<I1lIIIll1lIIl1IllllIlIll11.II1Il11l111II11IIl> var0) {
      MutableText var1 = Text.empty();
      Style var2 = null;
      StringBuilder var3 = new StringBuilder();

      for (I1lIIIll1lIIl1IllllIlIll11.II1Il11l111II11IIl var5 : var0) {
         if (var2 == null || !var5.style().equals(var2)) {
            II1Il11l111II11IIl(var1, var3, var2);
            var2 = var5.style();
         }

         var3.append(var5.IlI11I11llII1IIl11IlllI());
      }

      II1Il11l111II11IIl(var1, var3, var2);
      return var1;
   }

   private static boolean l1I11III1lllIII1l(String var0) {
      if (var0.isEmpty()) {
         return false;
      }

      String var1 = var0.toLowerCase(Locale.ROOT);
      return var1.equals("анархия") || var1.startsWith("онлайн:") || I1I111ll(var0);
   }

   public static final class II1Il11l111II11IIl {
      private final char wt;
      private final Style wu;
      private static final int __avt = 23070;

      public Style style() {
         return this.wu;
      }

      @Override
      public final String toString() {
         return "II1Il11l111II11IIl[" + "ch=" + this.wt + ", " + "style=" + this.wu + "]";
      }

      @Override
      public final int hashCode() {
         return java.util.Objects.hash(this.wt, this.wu);
      }

      public char IlI11I11llII1IIl11IlllI() {
         return this.wt;
      }

      private II1Il11l111II11IIl(char var1, Style var2) {
         this.wt = var1;
         this.wu = var2;
      }

      public final List toString_R1() {
         return null;
      }

      private static int __aetherealVaultGate() {
         return 23070;
      }
   }

   public static final class l1I1IlllIlI {
      Text wv;
      Language llI1ll1IIll1lIIIl111I11l;
      boolean ww;
      Text wx;
      int lIIIlIlI1IlI1IIIll11;
      Text wy;
      String wz;
      Text wA;
      private static final int __avt = 0;

      private static int __aetherealVaultGate() {
         return 0;
      }
   }
}
