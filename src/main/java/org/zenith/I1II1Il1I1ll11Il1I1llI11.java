package org.zenith;

import com.google.gson.JsonArray;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class I1II1Il1I1ll11Il1I1llI11 {
   private final String ll1IIIIIIl11l;
   private final String l111IIlIl1l1;
   private final String Ill1lI1III1;
   private final String llII1I1I1lI1IllIllI;
   private final Ill1lI1III11I111IlIIl lllIlll1Ill111l111Il11II11lII;
   private final I1Il11IlI.II1Il11l111II11IIl l1ll11llI11ll11l;
   private final String I1I1IIlIll;
   private final int lIIIl1IIllIlllIl111l;
   private final String I1lIIIIl11Il1II1ll11llII;
   private final int IIIlllIl1I1;
   private final String IlIIlllIIIlllI1Il1Il11llI1lll;
   private final List<String> llI11I1ll11IlI;
   private final List<String> III11IllIIIIlII1Il1IIlI;
   private final I1Il11IlI.l1I1IlllIlI I11Ill1I1I1llll11Il1I1I;
   private final I1Il11IlI.l1I1IlllIlI III1lI11Ill111lIl1l1IIlI;
   private static final int lII1llI111II1lllI = 9;
   private static final int __avt = 23070;

   public int I11lIIl1I1() {
      return this.lIIIl1IIllIlllIl111l;
   }

   public List<String> Il11II1l1111lIIlllI1I1llII() {
      return this.III11IllIIIIlII1Il1IIlI;
   }

   public List<String> l1lII1IIl1lllll1II11l11IIl() {
      return this.llI11I1ll11IlI;
   }

   public boolean I111llllll1ll1l1Il() {
      return this.lllIlll1Ill111l111Il11II11lII.lIl1lllI1IlIl11lI1llllIll() && this.l1ll11llI11ll11l != I1Il11IlI.II1Il11l111II11IIl.I1lllI11l1111lIl111ll;
   }

   public String TextBox() {
      return this.I1I1IIlIll;
   }

   private static int __aetherealVaultGate() {
      return 23070;
   }

   private static List<String> Animation(JsonObject var0, String var1) {
      if (var0.has(var1) && var0.get(var1).isJsonArray()) {
         ArrayList var2 = new ArrayList(2);

         for (JsonElement var4 : var0.getAsJsonArray(var1)) {
            if (var4.isJsonPrimitive()) {
               var2.add(var4.getAsString());
            }
         }

         return List.copyOf(var2);
      } else {
         return List.of();
      }
   }

   public void toString(
      String var1,
      String var2,
      String var3,
      String var4,
      Ill1lI1III11I111IlIIl var5,
      I1Il11IlI.II1Il11l111II11IIl var6,
      String var7,
      int var8,
      String var9,
      int var10,
      String var11,
      List var12,
      List var13,
      I1Il11IlI.l1I1IlllIlI var14,
      I1Il11IlI.l1I1IlllIlI var15
   ) {
   }

   public String IIlIlIIIIlIII11lllI1IllIll1lII() {
      return this.I1lIIIIl11Il1II1ll11llII;
   }

   public int size() {
      return this.IIIlllIl1I1;
   }

   public I1Il11IlI.II1Il11l111II11IIl IIlI1l1IllIIII1I1ll1l1l() {
      return this.l1ll11llI11ll11l;
   }

   private static String I1lIIII1III1lIlIl1l(JsonObject var0, String var1) {
      try {
         return var0.has(var1) && var0.get(var1).isJsonPrimitive() ? var0.get(var1).getAsString() : "";
      } catch (RuntimeException var3) {
         return "";
      }
   }

   private static int MojangApi(JsonObject var0, String var1) {
      try {
         return var0.has(var1) && var0.get(var1).isJsonPrimitive() ? var0.get(var1).getAsInt() : 0;
      } catch (RuntimeException var3) {
         return 0;
      }
   }

   public I1II1Il1I1ll11Il1I1llI11(
      String var1,
      String var2,
      String var3,
      String var4,
      Ill1lI1III11I111IlIIl var5,
      I1Il11IlI.II1Il11l111II11IIl var6,
      String var7,
      int var8,
      String var9,
      int var10,
      String var11,
      List<String> var12,
      List<String> var13,
      I1Il11IlI.l1I1IlllIlI var14,
      I1Il11IlI.l1I1IlllIlI var15
   ) {
      this.ll1IIIIIIl11l = var1;
      this.l111IIlIl1l1 = var2;
      this.Ill1lI1III1 = var3;
      this.llII1I1I1lI1IllIllI = var4;
      this.lllIlll1Ill111l111Il11II11lII = var5;
      this.l1ll11llI11ll11l = var6;
      this.I1I1IIlIll = var7;
      this.lIIIl1IIllIlllIl111l = var8;
      this.I1lIIIIl11Il1II1ll11llII = var9;
      this.IIIlllIl1I1 = var10;
      this.IlIIlllIIIlllI1Il1Il11llI1lll = var11;
      this.llI11I1ll11IlI = var12;
      this.III11IllIIIIlII1Il1IIlI = var13;
      this.I11Ill1I1I1llll11Il1I1I = var14;
      this.III1lI11Ill111lIl1l1IIlI = var15;
   }

   public static I1II1Il1I1ll11Il1I1llI11 lIl1IllIII1lI(JsonObject var0) {
      if (__avt == 23070) {
         if (var0 == null) {
            return null;
         }

         String var1 = I1lIIII1III1lIlIl1l(var0, "id");
         String var2 = I1lIIII1III1lIlIl1l(var0, "hash");
         return !var1.isBlank() && !var2.isBlank()
            ? new I1II1Il1I1ll11Il1I1llI11(
               var1,
               I1lIIII1III1lIlIl1l(var0, "name"),
               I1lIIII1III1lIlIl1l(var0, "category"),
               I1lIIII1III1lIlIl1l(var0, "categoryId"),
               Ill1lI1III11I111IlIIl.PlayerTickEndEvent(I1lIIII1III1lIlIl1l(var0, "type")),
               I1Il11IlI.II1Il11l111II11IIl.IIIII1111111I11l1l1I1l1I1lI1l(I1lIIII1III1lIlIl1l(var0, "format")),
               I1lIIII1III1lIlIl1l(var0, "rarity"),
               MojangApi(var0, "price"),
               var2,
               MojangApi(var0, "size"),
               I1lIIII1III1lIlIl1l(var0, "texture"),
               Animation(var0, "conflictGroups"),
               Animation(var0, "hiddenParts"),
               l1IIl11lI(var0, "normal"),
               l1IIl11lI(var0, "gui")
            )
            : null;
      } else {
         throw new IllegalStateException();
      }
   }

   private static I1Il11IlI.l1I1IlllIlI l1IIl11lI(JsonObject var0, String var1) {
      if (var0.has(var1) && var0.get(var1).isJsonArray()) {
         JsonArray var2 = var0.getAsJsonArray(var1);
         if (var2.size() < 9) {
            return I1Il11IlI.l1I1IlllIlI.IllIll111l;
         }

         float[] var3 = new float[]{0.0F, 0.0F, 0.0F, 0.0F, 0.0F, 0.0F, 1.0F, 1.0F, 1.0F};

         for (int var4 = 0; var4 < 9; var4++) {
            try {
               var3[var4] = var2.get(var4).getAsFloat();
            } catch (RuntimeException var6) {
            }
         }

         return new I1Il11IlI.l1I1IlllIlI(var3[0], var3[1], var3[2], var3[3], var3[4], var3[5], var3[6], var3[7], var3[8]);
      } else {
         return I1Il11IlI.l1I1IlllIlI.IllIll111l;
      }
   }

   public String I1llIl11Il() {
      return this.Ill1lI1III1;
   }

   public String Color() {
      return this.IlIIlllIIIlllI1Il1Il11llI1lll;
   }

   public String name() {
      return this.l111IIlIl1l1;
   }

   public boolean lI1IlI1I1I11I11ll1II1() {
      if (!this.l1l1lIIlI1l11()) {
         return false;
      }

      boolean var1 = false;
      boolean var2 = false;

      for (int var3 = 0; var3 < this.llI11I1ll11IlI.size(); var3++) {
         String var4 = this.llI11I1ll11IlI.get(var3);
         if (var4 != null) {
            String var5 = var4.toLowerCase(Locale.ROOT);
            var1 |= var5.startsWith("left");
            var2 |= var5.startsWith("right");
         }
      }

      return var1 && var2;
   }

   public String RotationManager() {
      return this.ll1IIIIIIl11l;
   }

   public String Il11Il111I11lIl1I1I() {
      return this.llII1I1I1lI1IllIllI;
   }

   public String l1111IlIlIII1ll1I() {
      if (__avt == 23070) {
         if (this.l111IIlIl1l1 != null && !this.l111IIlIl1l1.isBlank()) {
            return this.l111IIlIl1l1;
         } else {
            return this.Ill1lI1III1 != null && !this.Ill1lI1III1.isBlank() ? this.Ill1lI1III1 : this.ll1IIIIIIl11l;
         }
      } else {
         throw new IllegalStateException();
      }
   }

   public boolean l1l1lIIlI1l11() {
      return this.lllIlll1Ill111l111Il11II11lII == Ill1lI1III11I111IlIIl.IlIlIl11lllI11lI1Ill1lIllI
         || this.lllIlll1Ill111l111Il11II11lII == Ill1lI1III11I111IlIIl.Il11I1lI1l1ll11lI1lIl1l1llI
         || this.lllIlll1Ill111l111Il11II11lII == Ill1lI1III11I111IlIIl.llIlIll1I1l1l1ll1lIII1
         || this.lllIlll1Ill111l111Il11II11lII == Ill1lI1III11I111IlIIl.I1lI1IIIl11I1lll1Ill1;
   }

   public I1Il11IlI.l1I1IlllIlI lI11l1I1l11() {
      return this.I11Ill1I1I1llll11Il1I1I;
   }

   public I1Il11IlI.l1I1IlllIlI I1Il1lIIlIll1I111IlII() {
      return this.III1lI11Ill111lIl1l1IIlI;
   }

   public Ill1lI1III11I111IlIIl I1ll1lllIII11l1() {
      return this.lllIlll1Ill111l111Il11II11lII;
   }
}
