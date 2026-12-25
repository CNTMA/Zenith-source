package org.zenith;

import com.google.gson.JsonArray;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.google.gson.JsonParser;
import java.io.InputStream;
import java.nio.charset.StandardCharsets;
import java.nio.file.Path;
import java.util.HashMap;
import java.util.Locale;
import java.util.Map;
import java.util.Map.Entry;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

public final class lllI1IIllI1II1 {
   private static final Logger I1II1IlI1l1ll1l1l1l = LoggerFactory.getLogger("Zenith/Cosmetics");
   private static final String I1I1lllII11ll111I = "overrides.json";
   private static final String llIIlIlIIll11lIIlIll11Il11 = "/assets/zenith/cosmetics/overrides.json";
   private final Path ll1IIIl1IIlI1I11IlII1Il1II;
   private volatile Map<String, lllI1IIllI1II1.II1Il11l111II11IIl> entries = Map.of();
   private volatile JsonObject I111Il11l1I111l1I1l;
   private volatile JsonObject I11I11ll1IllIIlIII1 = new JsonObject();
   private volatile int l1111IIlI1llI11l1;
   private volatile int IlllIIlI1111lII1I1lI;
   private volatile int Il1I1lll111;
   private static final int __avt = __aetherealVaultGate();

   public String lllIl1Ill1lll1llllIlII() {
      return this.l1111IIlI1llI11l1 + " из сборки, " + this.IlllIIlI1111lII1I1lI + " с узла, " + this.Il1I1lll111 + " своих";
   }

   private static int II1Il11l111II11IIl(JsonObject var0, Map<String, lllI1IIllI1II1.II1Il11l111II11IIl> var1) {
      if (var0 == null) {
         return 0;
      }

      int var2 = 0;

      for (Entry var4 : var0.entrySet()) {
         if (((JsonElement)var4.getValue()).isJsonObject()) {
            JsonObject var5 = ((JsonElement)var4.getValue()).getAsJsonObject();
            lllI1IIllI1II1.II1Il11l111II11IIl var6 = new lllI1IIllI1II1.II1Il11l111II11IIl(
               lIl11I1111lIll1lIll(var5),
               II1Il11l111II11IIl(var5, "offset", 0.0F),
               II1Il11l111II11IIl(var5, "rotation", 0.0F),
               II1Il11l111II11IIl(var5, "scale", 1.0F),
               var5.has("hidden") && var5.get("hidden").isJsonPrimitive() && var5.get("hidden").getAsBoolean(),
               I1lIIII1III1lIlIl1l(var5, "name"),
               I1lIIII1III1lIlIl1l(var5, "rarity")
            );
            var2++;
            if (var6.empty()) {
               var1.remove(var4.getKey());
            } else {
               var1.put((String)var4.getKey(), var6);
            }
         }
      }

      return var2;
   }

   public Path lIllI1IlIlIlII1I1() {
      return this.ll1IIIl1IIlI1I11IlII1Il1II;
   }

   private static JsonObject IlI1IlI1lIIlll1() {
      try (InputStream var0 = lllI1IIllI1II1.class.getResourceAsStream("/assets/zenith/cosmetics/overrides.json")) {
         return var0 == null ? null : JsonParser.parseString(new String(var0.readAllBytes(), StandardCharsets.UTF_8)).getAsJsonObject();
      } catch (Exception var5) {
         I1II1IlI1l1ll1l1l1l.warn("Косметика: подгонка из сборки не прочиталась: {}", var5.toString());
         return null;
      }
   }

   private static JsonArray II1Il11l111II11IIl(float[] var0) {
      JsonArray var1 = new JsonArray(3);

      for (float var5 : var0) {
         var1.add(var5);
      }

      return var1;
   }

   public lllI1IIllI1II1.II1Il11l111II11IIl lIlIlI1l1IIl(String var1) {
      if (__avt == 23070) {
         return var1 == null ? null : this.entries.get(var1);
      } else {
         throw new IllegalStateException();
      }
   }

   public lI1lIIlIIll1.II1Il11l111II11IIl II1Il11l111II11IIl(String var1, lI1lIIlIIll1.II1Il11l111II11IIl var2) {
      lllI1IIllI1II1.II1Il11l111II11IIl var3 = this.lIlIlI1l1IIl(var1);
      return var3 != null && var2 != null && !var3.empty()
         ? new lI1lIIlIIll1.II1Il11l111II11IIl(
            var2.WeatherRenderer() + var3.I11ll11IlIllI1II1Il11()[0],
            var2.WeatherPresets() + var3.I11ll11IlIllI1II1Il11()[1],
            var2.lIl111lll1llIlI() + var3.I11ll11IlIllI1II1Il11()[2],
            var2.I1l11l1lI1l1I() + var3.II11lI1lIlIlI1IlllIlII()[0],
            var2.Il1II1lIlll11II1111II1() + var3.II11lI1lIlIlI1IlllIlII()[1],
            var2.l11lIIlIIllIllIl() + var3.II11lI1lIlIlI1IlllIlII()[2],
            var2.IIIIII11l1IIl1l11lI1l1ll() * var3.I11llII1IlIll1lllllII1IlI()[0],
            var2.I11Il11Il11Il1ll1ll1() * var3.I11llII1IlIll1lllllII1IlI()[1],
            var2.lI1I1lIl1llIIIII() * var3.I11llII1IlIll1lllllII1IlI()[2],
            var2.IIl11llIllllI1lI11I()
         )
         : var2;
   }

   private static JsonObject IllI1l1l1(lllI1IIllI1II1.II1Il11l111II11IIl var0) {
      JsonObject var1 = new JsonObject();
      if (var0.I1ll1lllIII11l1() != null) {
         var1.addProperty("type", var0.I1ll1lllIII11l1().name());
      }

      if (var0.llIIl1lllllII()) {
         var1.addProperty("hidden", true);
      }

      if (var0.name() != null && !var0.name().isBlank()) {
         var1.addProperty("name", var0.name());
      }

      if (var0.TextBox() != null && !var0.TextBox().isBlank()) {
         var1.addProperty("rarity", var0.TextBox());
      }

      var1.add("offset", II1Il11l111II11IIl(var0.I11ll11IlIllI1II1Il11()));
      var1.add("rotation", II1Il11l111II11IIl(var0.II11lI1lIlIlI1IlllIlII()));
      var1.add("scale", II1Il11l111II11IIl(var0.I11llII1IlIll1lllllII1IlI()));
      return var1;
   }

   public lllI1IIllI1II1(Path var1) {
      this.ll1IIIl1IIlI1I11IlII1Il1II = var1.resolve("overrides.json");
      JsonObject var2 = lllllll1II111IlII1.l1IIl11lI(this.ll1IIIl1IIlI1I11IlII1Il1II);
      if (var2 != null) {
         this.I11I11ll1IllIIlIII1 = var2;
      }

      this.load();
   }

   public boolean EventDirection(String var1) {
      lllI1IIllI1II1.II1Il11l111II11IIl var2 = this.lIlIlI1l1IIl(var1);
      return var2 != null && var2.llIIl1lllllII();
   }

   public int lIll1Il1lll111l11l1I1llllI(byte[] var1) {
      if (var1 != null && var1.length != 0) {
         try {
            JsonElement var2 = JsonParser.parseString(new String(var1, StandardCharsets.UTF_8));
            if (!var2.isJsonObject()) {
               return -1;
            }

            this.I111Il11l1I111l1I1l = var2.getAsJsonObject();
            this.load();
            return this.I111Il11l1I111l1I1l.size();
         } catch (RuntimeException var3) {
            I1II1IlI1l1ll1l1l1l.warn("Косметика: подгонка с узла не разобралась: {}", var3.toString());
            return -1;
         }
      } else {
         return -1;
      }
   }

   private void load() {
      HashMap var1 = new HashMap();
      this.l1111IIlI1llI11l1 = II1Il11l111II11IIl(IlI1IlI1lIIlll1(), var1);
      this.IlllIIlI1111lII1I1lI = II1Il11l111II11IIl(this.I111Il11l1I111l1I1l, var1);
      this.Il1I1lll111 = II1Il11l111II11IIl(this.I11I11ll1IllIIlIII1, var1);
      this.entries = Map.copyOf(var1);
      I1II1IlI1l1ll1l1l1l.info(
         "Косметика: подгонка посадки — {} из сборки, {} с узла, {} своих", new Object[]{this.l1111IIlI1llI11l1, this.IlllIIlI1111lII1I1lI, this.Il1I1lll111}
      );
   }

   public boolean isEmpty() {
      if (__avt == 23070) {
         return this.entries.isEmpty();
      } else {
         throw new IllegalStateException();
      }
   }

   public int size() {
      return this.entries.size();
   }

   private void save() {
      lllllll1II111IlII1.II1Il11l111II11IIl(this.ll1IIIl1IIlI1I11IlII1Il1II, this.I11I11ll1IllIIlIII1);
   }

   private static Ill1lI1III11I111IlIIl lIl11I1111lIll1lIll(JsonObject var0) {
      if (var0.has("type") && var0.get("type").isJsonPrimitive()) {
         try {
            Ill1lI1III11I111IlIIl var1 = Ill1lI1III11I111IlIIl.valueOf(var0.get("type").getAsString().strip().toUpperCase(Locale.ROOT));
            return var1 == Ill1lI1III11I111IlIIl.IlII1l11I11lIll11l1I1lII ? null : var1;
         } catch (RuntimeException var2) {
            return null;
         }
      } else {
         return null;
      }
   }

   public void clear() {
      this.I11I11ll1IllIIlIII1 = new JsonObject();
      this.save();
      this.load();
   }

   public void II1Il11l111II11IIl(String var1, lllI1IIllI1II1.II1Il11l111II11IIl var2) {
      if (var1 != null && !var1.isBlank()) {
         JsonObject var3 = this.I11I11ll1IllIIlIII1.deepCopy();
         if (var2 != null && !var2.empty()) {
            var3.add(var1, IllI1l1l1(var2));
         } else {
            var3.add(var1, new JsonObject());
         }

         this.I11I11ll1IllIIlIII1 = var3;
         this.save();
         this.load();
      }
   }

   public String lIIl11l111lIIl1ll(I1II1Il1I1ll11Il1I1llI11 var1) {
      if (var1 == null) {
         return "";
      } else {
         lllI1IIllI1II1.II1Il11l111II11IIl var2 = this.lIlIlI1l1IIl(var1.RotationManager());
         if (var2 != null && var2.TextBox() != null && !var2.TextBox().isBlank()) {
            return "-".equals(var2.TextBox()) ? "" : var2.TextBox();
         } else {
            return var1.TextBox();
         }
      }
   }

   public Ill1lI1III11I111IlIIl l1IIl11lI(I1II1Il1I1ll11Il1I1llI11 var1) {
      if (var1 == null) {
         return Ill1lI1III11I111IlIIl.IlII1l11I11lIll11l1I1lII;
      }

      lllI1IIllI1II1.II1Il11l111II11IIl var2 = this.lIlIlI1l1IIl(var1.RotationManager());
      return var2 != null && var2.I1ll1lllIII11l1() != null ? var2.I1ll1lllIII11l1() : var1.I1ll1lllIII11l1();
   }

   private static String I1lIIII1III1lIlIl1l(JsonObject var0, String var1) {
      try {
         return var0.has(var1) && var0.get(var1).isJsonPrimitive() ? var0.get(var1).getAsString() : "";
      } catch (RuntimeException var3) {
         return "";
      }
   }

   public lllI1IIllI1II1.II1Il11l111II11IIl I11l1lllIlIIlI11I_R1(String var1) {
      return null;
   }

   public JsonObject ll1I11lIl1lI1lll1() {
      return this.I11I11ll1IllIIlIII1;
   }

   private static int __aetherealVaultGate() {
      return 23070;
   }

   private static float[] II1Il11l111II11IIl(JsonObject var0, String var1, float var2) {
      float[] var3 = new float[]{var2, var2, var2};
      if (var0.has(var1) && var0.get(var1).isJsonArray()) {
         JsonArray var4 = var0.getAsJsonArray(var1);

         for (int var5 = 0; var5 < 3 && var5 < var4.size(); var5++) {
            try {
               var3[var5] = var4.get(var5).getAsFloat();
            } catch (RuntimeException var7) {
            }
         }

         return var3;
      } else {
         return var3;
      }
   }

   public String l1lll11l1l(I1II1Il1I1ll11Il1I1llI11 var1) {
      if (var1 == null) {
         return "";
      }

      lllI1IIllI1II1.II1Il11l111II11IIl var2 = this.lIlIlI1l1IIl(var1.RotationManager());
      return var2 != null && var2.name() != null && !var2.name().isBlank() ? var2.name() : var1.l1111IlIlIII1ll1I();
   }

   public static final class II1Il11l111II11IIl {
      private final Ill1lI1III11I111IlIIl I1111l11lllII;
      private final float[] lll1llllIl1IIIlI1;
      private final float[] lII1llI1I1I1I11lIlIll;
      private final float[] llIllII1IIll1ll1I1I1lIIIl;
      private final boolean lIllll1IIIl1l1lIIll11111111lII;
      private final String l1lIlllIIl;
      private final String I1I11IlII111II1ll1lIl11;
      static final float[] IIlllI1II111l1II11 = new float[]{0.0F, 0.0F, 0.0F};
      static final float[] I1I1I1lIlIIl11IIIlIIll = new float[]{1.0F, 1.0F, 1.0F};
      private static final int __avt = __aetherealVaultGate();

      private static boolean IllIlll1II11l1I1l(String var0) {
         if (__avt != 23070) {
            throw new IllegalStateException();
         } else {
            return var0 == null || var0.isBlank();
         }
      }

      private static int __aetherealVaultGate() {
         return 23070;
      }

      public Ill1lI1III11I111IlIIl I1ll1lllIII11l1() {
         return this.I1111l11lllII;
      }

      public String TextBox() {
         return this.I1I11IlII111II1ll1lIl11;
      }

      private static boolean II1Il11l111II11IIl(float[] var0, float[] var1) {
         return var0[0] == var1[0] && var0[1] == var1[1] && var0[2] == var1[2];
      }

      boolean empty() {
         if (__avt != 23070) {
            throw new IllegalStateException();
         } else {
            return !this.lIllll1IIIl1l1lIIll11111111lII
               && this.I1111l11lllII == null
               && IllIlll1II11l1I1l(this.l1lIlllIIl)
               && IllIlll1II11l1I1l(this.I1I11IlII111II1ll1lIl11)
               && II1Il11l111II11IIl(this.lll1llllIl1IIIlI1, IIlllI1II111l1II11)
               && II1Il11l111II11IIl(this.lII1llI1I1I1I11lIlIll, IIlllI1II111l1II11)
               && II1Il11l111II11IIl(this.llIllII1IIll1ll1I1I1lIIIl, I1I1I1lIlIIl11IIIlIIll);
         }
      }

      public II1Il11l111II11IIl(Ill1lI1III11I111IlIIl var1, float[] var2, float[] var3, float[] var4, boolean var5, String var6, String var7) {
         this.I1111l11lllII = var1;
         this.lll1llllIl1IIIlI1 = var2;
         this.lII1llI1I1I1I11lIlIll = var3;
         this.llIllII1IIll1ll1I1I1lIIIl = var4;
         this.lIllll1IIIl1l1lIIll11111111lII = var5;
         this.l1lIlllIIl = var6;
         this.I1I11IlII111II1ll1lIl11 = var7;
      }

      public float[] II11lI1lIlIlI1IlllIlII() {
         return this.lII1llI1I1I1I11lIlIll;
      }

      public II1Il11l111II11IIl(Ill1lI1III11I111IlIIl var1, float[] var2, float[] var3, float[] var4) {
         this(var1, var2, var3, var4, false, "", "");
      }

      public float[] I11ll11IlIllI1II1Il11() {
         return this.lll1llllIl1IIIlI1;
      }

      public float[] I11llII1IlIll1lllllII1IlI() {
         return this.llIllII1IIll1ll1I1I1lIIIl;
      }

      public String name() {
         return this.l1lIlllIIl;
      }

      public boolean llIIl1lllllII() {
         return this.lIllll1IIIl1l1lIIll11111111lII;
      }

      public II1Il11l111II11IIl(Ill1lI1III11I111IlIIl var1, float[] var2, float[] var3, float[] var4, boolean var5) {
         this(var1, var2, var3, var4, var5, "", "");
      }
   }
}
