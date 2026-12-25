package org.zenith;

import com.google.gson.JsonArray;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class I1Il11IlI {
   private final String l1Il1I1II1IllIl1lIll1111l1lll;
   private final String IlllIlIIlI111Il1IIlIl;
   private final String II1IIII11II1l1l1ll11111;
   private final String Illll1I1lllI1IIlll1IllIIIl1;
   private final Ill1lI1III11I111IlIIl l1IIIlIIl11II1;
   private final I1Il11IlI.II1Il11l111II11IIl l1l1ll11lIl11I11I11I1;
   private final List<String> l1I1ll111Illl11lIlll;
   private final List<String> I1lIIl1111l;
   private final String IIIIl11111I1I11I;
   private final int I11lIIlllIl;
   private final I1Il11IlI.l1I1IlllIlI IIlllIl1l1;
   private final I1Il11IlI.l1I1IlllIlI I1IIlIIlI111IIll;
   private final String l1IIl11I1l11l1I1lI111I1IIII;
   private static final int __avt = 23070;

   public I1Il11IlI.l1I1IlllIlI lI11l1I1l11() {
      return this.IIlllIl1l1;
   }

   public I1Il11IlI(
      String var1,
      String var2,
      String var3,
      String var4,
      Ill1lI1III11I111IlIIl var5,
      I1Il11IlI.II1Il11l111II11IIl var6,
      List<String> var7,
      List<String> var8,
      String var9,
      int var10,
      I1Il11IlI.l1I1IlllIlI var11,
      I1Il11IlI.l1I1IlllIlI var12,
      String var13
   ) {
      this.l1Il1I1II1IllIl1lIll1111l1lll = var1;
      this.IlllIlIIlI111Il1IIlIl = var2;
      this.II1IIII11II1l1l1ll11111 = var3;
      this.Illll1I1lllI1IIlll1IllIIIl1 = var4;
      this.l1IIIlIIl11II1 = var5;
      this.l1l1ll11lIl11I11I11I1 = var6;
      this.l1I1ll111Illl11lIlll = var7;
      this.I1lIIl1111l = var8;
      this.IIIIl11111I1I11I = var9;
      this.I11lIIlllIl = var10;
      this.IIlllIl1l1 = var11;
      this.I1IIlIIlI111IIll = var12;
      this.l1IIl11I1l11l1I1lI111I1IIII = var13;
   }

   public String name() {
      return this.IlllIlIIlI111Il1IIlIl;
   }

   public String III1l1lIl1lI1Il11l1() {
      return this.l1IIl11I1l11l1I1lI111I1IIII;
   }

   public String RotationManager() {
      return this.l1Il1I1II1IllIl1lIll1111l1lll;
   }

   private static List<String> Animation(JsonObject var0, String var1) {
      ArrayList var2 = new ArrayList(2);
      if (!var0.has(var1)) {
         return List.copyOf(var2);
      }

      JsonElement var3 = var0.get(var1);

      try {
         if (var3.isJsonArray()) {
            for (JsonElement var5 : var3.getAsJsonArray()) {
               if (var5.isJsonPrimitive()) {
                  var2.add(var5.getAsString());
               }
            }
         } else if (var3.isJsonPrimitive()) {
            var2.add(var3.getAsString());
         }
      } catch (RuntimeException var6) {
      }

      return List.copyOf(var2);
   }

   public String l1111IlIlIII1ll1I() {
      if (__avt != 23070) {
         throw new IllegalStateException();
      } else {
         return this.IlllIlIIlI111Il1IIlIl != null && !this.IlllIlIIlI111Il1IIlIl.isBlank() ? this.IlllIlIIlI111Il1IIlIl : this.Illll1I1lllI1IIlll1IllIIIl1;
      }
   }

   public String TextBox() {
      return this.IIIIl11111I1I11I;
   }

   private static int MojangApi(JsonObject var0, String var1) {
      try {
         return var0.has(var1) && var0.get(var1).isJsonPrimitive() ? var0.get(var1).getAsInt() : 0;
      } catch (RuntimeException var3) {
         return 0;
      }
   }

   public Ill1lI1III11I111IlIIl I1ll1lllIII11l1() {
      return this.l1IIIlIIl11II1;
   }

   public I1Il11IlI.l1I1IlllIlI I1Il1lIIlIll1I111IlII() {
      return this.I1IIlIIlI111IIll;
   }

   public static I1Il11IlI Ill111IlI11l(JsonObject var0, String var1) {
      if (var0 == null) {
         return null;
      }

      String var2 = l1I1IlllIlI(var0, "id", "");
      if (var2.isBlank()) {
         return null;
      }

      JsonObject var3 = var0.has("locationRotation") && var0.get("locationRotation").isJsonObject() ? var0.getAsJsonObject("locationRotation") : null;
      return new I1Il11IlI(
         var2,
         l1I1IlllIlI(var0, "name", ""),
         l1I1IlllIlI(var0, "categoryId", ""),
         var1,
         Ill1lI1III11I111IlIIl.PlayerTickEndEvent(l1I1IlllIlI(var0, "type", "")),
         I1Il11IlI.II1Il11l111II11IIl.IIIII1111111I11l1l1I1l1I1lI1l(l1I1IlllIlI(var0, "sourceFormat", "")),
         Animation(var0, "conflictGroups"),
         Animation(var0, "hidePartBody"),
         l1I1IlllIlI(var0, "rarity", ""),
         MojangApi(var0, "price"),
         I1Il11IlI.l1I1IlllIlI.II1Il11l111II11IIl(I1l11IIlIIIll1l1lI1II(var3, "normal"), I1Il11IlI.l1I1IlllIlI.IllIll111l),
         I1Il11IlI.l1I1IlllIlI.II1Il11l111II11IIl(I1l11IIlIIIll1l1lI1II(var3, "gui"), I1Il11IlI.l1I1IlllIlI.IllIll111l),
         l1I1IlllIlI(var0, "hash256", "")
      );
   }

   private static String l1I1IlllIlI(JsonObject var0, String var1, String var2) {
      try {
         return var0.has(var1) && var0.get(var1).isJsonPrimitive() ? var0.get(var1).getAsString() : var2;
      } catch (RuntimeException var4) {
         return var2;
      }
   }

   private static JsonObject I1l11IIlIIIll1l1lI1II(JsonObject var0, String var1) {
      return var0 != null && var0.has(var1) && var0.get(var1).isJsonObject() ? var0.getAsJsonObject(var1) : null;
   }

   public List<String> Il11II1l1111lIIlllI1I1llII() {
      return this.I1lIIl1111l;
   }

   public String Il11Il111I11lIl1I1I() {
      return this.II1IIII11II1l1l1ll11111;
   }

   public List<String> l1lII1IIl1lllll1II11l11IIl() {
      return this.l1I1ll111Illl11lIlll;
   }

   public String II1I1Il1II1llIIIlIl11lll() {
      return this.Illll1I1lllI1IIlll1IllIIIl1;
   }

   public boolean I111llllll1ll1l1Il() {
      if (__avt != 23070) {
         throw new IllegalStateException();
      } else {
         return this.l1IIIlIIl11II1.lIl1lllI1IlIl11lI1llllIll() && this.l1l1ll11lIl11I11I11I1 != I1Il11IlI.II1Il11l111II11IIl.I1lllI11l1111lIl111ll;
      }
   }

   public int I11lIIl1I1() {
      return this.I11lIIlllIl;
   }

   private static int __aetherealVaultGate() {
      return 23070;
   }

   public I1Il11IlI.II1Il11l111II11IIl IIlI1l1IllIIII1I1ll1l1l() {
      return this.l1l1ll11lIl11I11I11I1;
   }

   public enum II1Il11l111II11IIl {
      Il1ll11l1Il1IIl11II1I1,
      II111lIIll1Ill1IlI1,
      lIIIlIIl1llI1IllI1l1,
      I1lllI11l1111lIl111ll;

      private static final int __avt = __aetherealVaultGate();

      private static int __aetherealVaultGate() {
         return 23070;
      }

      static I1Il11IlI.II1Il11l111II11IIl IIIII1111111I11l1l1I1l1I1lI1l(String var0) {
         if (var0 == null) {
            return I1lllI11l1111lIl111ll;
         }

         return switch (var0.strip().toLowerCase(Locale.ROOT)) {
            case "wavefront" -> Il1ll11l1Il1IIl11II1I1;
            case "bedrock" -> II111lIIll1Ill1IlI1;
            case "techne2", "techne" -> lIIIlIIl1llI1IllI1l1;
            default -> I1lllI11l1111lIl111ll;
         };
      }
   }

   public static final class l1I1IlllIlI {
      private final float x;
      private final float y;
      private final float I11ll1II11ll;
      private final float l11I1l1II1l;
      private final float I1III1I11I11l1l1lIIIll1;
      private final float l1I1I1l1I;
      private final float lIllIlI1111lll1lI;
      private final float I111l1lIl1l;
      private final float I11IIIIl111111I1Ill1;
      public static final I1Il11IlI.l1I1IlllIlI IllIll111l = new I1Il11IlI.l1I1IlllIlI(0.0F, 0.0F, 0.0F, 0.0F, 0.0F, 0.0F, 1.0F, 1.0F, 1.0F);
      private static final int __avt = __aetherealVaultGate();

      static I1Il11IlI.l1I1IlllIlI II1Il11l111II11IIl(JsonObject var0, I1Il11IlI.l1I1IlllIlI var1) {
         if (__avt == 23070) {
            if (var0 == null) {
               return var1;
            }

            float[] var2 = II1Il11l111II11IIl(var0.get("location"), 0.0F);
            float[] var3 = II1Il11l111II11IIl(var0.get("rotation"), 0.0F);
            float[] var4 = II1Il11l111II11IIl(var0.get("scale"), 1.0F);
            return new I1Il11IlI.l1I1IlllIlI(var2[0], var2[1], var2[2], var3[0], var3[1], var3[2], var4[0], var4[1], var4[2]);
         } else {
            throw new IllegalStateException();
         }
      }

      public l1I1IlllIlI(float var1, float var2, float var3, float var4, float var5, float var6, float var7, float var8, float var9) {
         this.x = var1;
         this.y = var2;
         this.I11ll1II11ll = var3;
         this.l11I1l1II1l = var4;
         this.I1III1I11I11l1l1lIIIll1 = var5;
         this.l1I1I1l1I = var6;
         this.lIllIlI1111lll1lI = var7;
         this.I111l1lIl1l = var8;
         this.I11IIIIl111111I1Ill1 = var9;
      }

      public double toString(NumberSetting var1, NumberSetting var2) {
         return 0.0;
      }

      public float I1l11l1lI1l1I() {
         return this.l11I1l1II1l;
      }

      public float lI1I1lIl1llIIIII() {
         return this.I11IIIIl111111I1Ill1;
      }

      public float WeatherRenderer() {
         return this.x;
      }

      public float l11lIIlIIllIllIl() {
         return this.l1I1I1l1I;
      }

      private static int __aetherealVaultGate() {
         return 23070;
      }

      public float I11Il11Il11Il1ll1ll1() {
         return this.I111l1lIl1l;
      }

      public float Il1II1lIlll11II1111II1() {
         return this.I1III1I11I11l1l1lIIIll1;
      }

      public float WeatherPresets() {
         return this.y;
      }

      private static float[] II1Il11l111II11IIl(JsonElement var0, float var1) {
         if (__avt != 23070) {
            throw new IllegalStateException();
         }

         float[] var2 = new float[]{var1, var1, var1};
         if (var0 != null && var0.isJsonArray()) {
            JsonArray var3 = var0.getAsJsonArray();

            for (int var4 = 0; var4 < 3 && var4 < var3.size(); var4++) {
               try {
                  var2[var4] = var3.get(var4).getAsFloat();
               } catch (RuntimeException var6) {
               }
            }

            return var2;
         } else {
            return var2;
         }
      }

      public float lIl111lll1llIlI() {
         return this.I11ll1II11ll;
      }

      public float IIIIII11l1IIl1l11lI1l1ll() {
         return this.lIllIlI1111lll1lI;
      }
   }
}
