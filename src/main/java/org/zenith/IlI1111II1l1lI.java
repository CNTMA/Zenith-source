package org.zenith;

import com.google.gson.JsonArray;
import com.google.gson.JsonObject;
import com.google.gson.JsonParser;
import java.io.InputStream;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;

public final class IlI1111II1l1lI {
   public IlI1111II1l1lI.II1Il11l111II11IIl[] IIlllII1IIl11l1lIl1ll1Il1111I;
   public int[][] ll1l111I11IIlll1lIlI1;
   public int[][] l1llI11l11I1l11IllIII1Il1;
   public float l1l1l1Il11Il1llIIlIl1IIlIIl;
   public float l1lIIlllll1llIIIIll1;
   public int Il11lll1l1lIII1I1l111llIlI;
   public int Il1lIll111111ll1l1l1lI1l1I1;
   public int II1l1l1ll1IlIllI1I1III1lll11l;
   public int llI1IlllIlII11l1I1111II11l;
   public int Illll1IIIIIl;
   public int l1Il1Il1lIIIII1IIlII;
   public int I111111ll1;
   public int I1l1IllI1IIIlII1;
   public int Il1II111II;
   public int II1I11IIl1ll1I1lIlllIIlllIl;
   public int lIIIII111l1IlIl1lIlllll;
   public float[][] I1IllllII11I1IIlIl1IlllI1I1lI;
   public float[][] IlIII1I1IIl1I1lIlII1I;
   public float[] lIIlI11ll;
   public float[] III1I1Il1I11I1l1IllII;
   public float[][] lIl1l1lll1Il111l11lIIllll111;
   public float[] IIIIlIIIll111lll;
   public float[][] llIllIl11llll11l11I11l;
   public float[][] lll1lIllIlllI1l11IIlIIll;
   public float[][] lllllllII1lI11I11Ill1I11;
   public float[][] IIIIIIlIII1;
   public float[] Il1I11lIll1l1I11l1Ill1llI1I1I1;
   public float[] l1I11I11III;
   public float[][] l111I1llI11lIlI;
   public float[] IIl1l1l1ll1IIllII11I;
   public float[][] I1I11I1llII;
   public float[] Il11l1lI111IIIIlll1lIl;
   public float[][] ll1l1l1I1111IlIIlIIllI;
   public float[] lIlIlIII11IIllll1l1lIlI;
   public float[][] IIIlII1l1IllII1;
   public float[] I1IlII1lI1I1lIl1I;
   public float[][] l1llIlIl11llII1l;
   public float[] IlIlIII11lIIII;
   private static final String IlllIl1l1ll1llI1ll = "/assets/zenith/aimpipe/aim_policy.json";
   private static final Path II1ll1Illl1l1II = Path.of("aim_policy.json");
   private static final Path[] Il1lII1I1l1IlI1lI = new Path[]{
      Path.of("..", "scripts", "test", "aimpipe", "out", "policy", "aim_policy.json"),
      Path.of("scripts", "test", "aimpipe", "out", "policy", "aim_policy.json")
   };
   private static final int __avt = __aetherealVaultGate();

   private static IlI1111II1l1lI FriendPreferences(String var0, String var1) {
      IlI1111II1l1lI var2 = llI1l111111I1lll1IIl11lllIIl1(JsonParser.parseString(var0).getAsJsonObject());
      System.out
         .println(
            "[AimPolicy] loaded "
               + var1
               + " (planner="
               + var2.II1l1l1ll1IlIllI1I1III1lll11l
               + ", motor="
               + var2.llI1IlllIlII11l1I1111II11l
               + ", bins="
               + var2.Illll1IIIIIl
               + "/"
               + var2.l1Il1Il1lIIIII1IIlII
               + ", cadence="
               + var2.Il11lll1l1lIII1I1l111llIlI
               + ", z="
               + var2.II1I11IIl1ll1I1lIlllIIlllIl
               + ")"
         );
      return var2;
   }

   private static float[][] MojangApi(JsonArray var0) {
      float[][] var1 = new float[var0.size()][];

      for (int var2 = 0; var2 < var1.length; var2++) {
         var1[var2] = I1lIIII1III1lIlIl1l(var0.get(var2).getAsJsonArray());
      }

      return var1;
   }

   private static IlI1111II1l1lI llI1l111111I1lll1IIl11lllIIl1(JsonObject var0) {
      int var1 = var0.has("format_version") ? var0.get("format_version").getAsInt() : 1;
      if (var1 != 5) {
         throw new IllegalStateException("unsupported artifact format_version " + var1 + " (expected 5; retrain and re-run policy/export.py)");
      }

      IlI1111II1l1lI var2 = new IlI1111II1l1lI();
      JsonArray var3 = var0.getAsJsonArray("feature_spec");
      var2.IIlllII1IIl11l1lIl1ll1Il1111I = new IlI1111II1l1lI.II1Il11l111II11IIl[var3.size()];

      for (int var4 = 0; var4 < var3.size(); var4++) {
         JsonObject var5 = var3.get(var4).getAsJsonObject();
         var2.IIlllII1IIl11l1lIl1ll1Il1111I[var4] = new IlI1111II1l1lI.II1Il11l111II11IIl(
            var5.get("index").getAsInt(),
            "density".equals(var5.get("transform").getAsString()),
            var5.get("scale").getAsFloat(),
            var5.get("mean").getAsFloat(),
            var5.get("std").getAsFloat()
         );
      }

      var2.ll1l111I11IIlll1lIlI1 = new int[2][];
      var2.l1llI11l11I1l11IllIII1Il1 = new int[2][];
      String[] var9 = new String[]{"bins_yaw", "bins_pitch"};

      for (int var10 = 0; var10 < 2; var10++) {
         JsonArray var6 = var0.getAsJsonArray(var9[var10]);
         var2.ll1l111I11IIlll1lIlI1[var10] = new int[var6.size()];
         var2.l1llI11l11I1l11IllIII1Il1[var10] = new int[var6.size()];

         for (int var7 = 0; var7 < var6.size(); var7++) {
            JsonObject var8 = var6.get(var7).getAsJsonObject();
            var2.ll1l111I11IIlll1lIlI1[var10][var7] = var8.get("lo").getAsInt();
            var2.l1llI11l11I1l11IllIII1Il1[var10][var7] = var8.get("hi").getAsInt();
         }
      }

      JsonObject var11 = var0.getAsJsonObject("sampling");
      var2.l1l1l1Il11Il1llIIlIl1IIlIIl = var11.get("temperature").getAsFloat();
      var2.l1lIIlllll1llIIIIll1 = var11.get("top_p").getAsFloat();
      var2.Il11lll1l1lIII1I1l111llIlI = var0.getAsJsonObject("planner").get("ticks").getAsInt();
      JsonObject var12 = var0.getAsJsonObject("model");
      var2.Il1lIll111111ll1l1l1lI1l1I1 = var12.get("in_dim").getAsInt();
      var2.II1l1l1ll1IlIllI1I1III1lll11l = var12.get("hidden").getAsInt();
      var2.llI1IlllIlII11l1I1111II11l = var12.get("motor_hidden").getAsInt();
      var2.Illll1IIIIIl = var12.get("n_bins_yaw").getAsInt();
      var2.l1Il1Il1lIIIII1IIlII = var12.get("n_bins_pitch").getAsInt();
      var2.I111111ll1 = var12.get("zero_bin_yaw").getAsInt();
      var2.I1l1IllI1IIIlII1 = var12.get("zero_bin_pitch").getAsInt();
      var2.Il1II111II = var12.get("bin_embed").getAsInt();
      var2.II1I11IIl1ll1I1lIlllIIlllIl = var12.get("z_dim").getAsInt();
      var2.lIIIII111l1IlIl1lIlllll = var12.get("prior_hidden").getAsInt();
      JsonObject var13 = var0.getAsJsonObject("weights");
      var2.I1IllllII11I1IIlIl1IlllI1I1lI = MojangApi(var13.getAsJsonArray("planner_weight_ih"));
      var2.IlIII1I1IIl1I1lIlII1I = MojangApi(var13.getAsJsonArray("planner_weight_hh"));
      var2.lIIlI11ll = I1lIIII1III1lIlIl1l(var13.getAsJsonArray("planner_bias_ih"));
      var2.III1I1Il1I11I1l1IllII = I1lIIII1III1lIlIl1l(var13.getAsJsonArray("planner_bias_hh"));
      var2.lIl1l1lll1Il111l11lIIllll111 = MojangApi(var13.getAsJsonArray("intent_weight"));
      var2.IIIIlIIIll111lll = I1lIIII1III1lIlIl1l(var13.getAsJsonArray("intent_bias"));
      var2.llIllIl11llll11l11I11l = MojangApi(var13.getAsJsonArray("yaw_embedding"));
      var2.lll1lIllIlllI1l11IIlIIll = MojangApi(var13.getAsJsonArray("pitch_embedding"));
      var2.lllllllII1lI11I11Ill1I11 = MojangApi(var13.getAsJsonArray("motor_weight_ih"));
      var2.IIIIIIlIII1 = MojangApi(var13.getAsJsonArray("motor_weight_hh"));
      var2.Il1I11lIll1l1I11l1Ill1llI1I1I1 = I1lIIII1III1lIlIl1l(var13.getAsJsonArray("motor_bias_ih"));
      var2.l1I11I11III = I1lIIII1III1lIlIl1l(var13.getAsJsonArray("motor_bias_hh"));
      var2.l111I1llI11lIlI = MojangApi(var13.getAsJsonArray("yaw_head_weight"));
      var2.IIl1l1l1ll1IIllII11I = I1lIIII1III1lIlIl1l(var13.getAsJsonArray("yaw_head_bias"));
      var2.I1I11I1llII = MojangApi(var13.getAsJsonArray("pitch_context_weight"));
      var2.Il11l1lI111IIIIlll1lIl = I1lIIII1III1lIlIl1l(var13.getAsJsonArray("pitch_context_bias"));
      var2.ll1l1l1I1111IlIIlIIllI = MojangApi(var13.getAsJsonArray("pitch_head_weight"));
      var2.lIlIlIII11IIllll1l1lIlI = I1lIIII1III1lIlIl1l(var13.getAsJsonArray("pitch_head_bias"));
      var2.IIIlII1l1IllII1 = MojangApi(var13.getAsJsonArray("prior_weight_0"));
      var2.I1IlII1lI1I1lIl1I = I1lIIII1III1lIlIl1l(var13.getAsJsonArray("prior_bias_0"));
      var2.l1llIlIl11llII1l = MojangApi(var13.getAsJsonArray("prior_weight_1"));
      var2.IlIlIII11lIIII = I1lIIII1III1lIlIl1l(var13.getAsJsonArray("prior_bias_1"));
      var2.IlIlIl11IlI1l11llI1lII11I1I1();
      return var2;
   }

   public static IlI1111II1l1lI Ill111ll1Il11llllIIl1() {
      if (__avt == 23070) {
         IlI1111II1l1lI var0 = PotionItemFilter(II1ll1Illl1l1II);
         if (var0 != null) {
            return var0;
         }

         var0 = I1I1I1lI1II1llIll1lIlI11l();
         if (var0 != null) {
            return var0;
         }

         for (Path var4 : Il1lII1I1l1IlI1lI) {
            var0 = PotionItemFilter(var4);
            if (var0 != null) {
               return var0;
            }
         }

         return null;
      } else {
         throw new IllegalStateException();
      }
   }

   private static int __aetherealVaultGate() {
      return 23070;
   }

   private static IlI1111II1l1lI I1I1I1lI1II1llIll1lIlI11l() {
      try (InputStream var0 = IlI1111II1l1lI.class.getResourceAsStream("/assets/zenith/aimpipe/aim_policy.json")) {
         return var0 == null ? null : FriendPreferences(new String(var0.readAllBytes(), StandardCharsets.UTF_8), "/assets/zenith/aimpipe/aim_policy.json");
      } catch (Throwable var5) {
         System.err.println("[AimPolicy] failed to load /assets/zenith/aimpipe/aim_policy.json: " + var5);
         return null;
      }
   }

   private static float[] I1lIIII1III1lIlIl1l(JsonArray var0) {
      float[] var1 = new float[var0.size()];

      for (int var2 = 0; var2 < var1.length; var2++) {
         var1[var2] = var0.get(var2).getAsFloat();
      }

      return var1;
   }

   private void IlIlIl11IlI1l11llI1lII11I1I1() {
      if (this.IIlllII1IIl11l1lIl1ll1Il1111I.length == this.Il1lIll111111ll1l1l1lI1l1I1 && this.Il11lll1l1lIII1I1l111llIlI >= 1) {
         if (this.ll1l111I11IIlll1lIlI1[0].length != this.Illll1IIIIIl || this.ll1l111I11IIlll1lIlI1[1].length != this.l1Il1Il1lIIIII1IIlII) {
            throw new IllegalStateException("bin table size mismatch");
         }

         if (this.I111111ll1 < 0 || this.I111111ll1 >= this.Illll1IIIIIl || this.I1l1IllI1IIIlII1 < 0 || this.I1l1IllI1IIIlII1 >= this.l1Il1Il1lIIIII1IIlII) {
            throw new IllegalStateException("zero-bin index out of range");
         }

         if (this.I1IllllII11I1IIlIl1IlllI1I1lI.length == 4 * this.II1l1l1ll1IlIllI1I1III1lll11l
            && this.lllllllII1lI11I11Ill1I11.length == 3 * this.llI1IlllIlII11l1I1111II11l) {
            if (this.II1I11IIl1ll1I1lIlllIIlllIl < 1
               || this.lllllllII1lI11I11Ill1I11[0].length != this.llI1IlllIlII11l1I1111II11l + 2 * this.Il1II111II + this.II1I11IIl1ll1I1lIlllIIlllIl) {
               throw new IllegalStateException("motor input width must include the gesture latent");
            } else if (this.IIIlII1l1IllII1.length != this.lIIIII111l1IlIl1lIlllll
               || this.IIIlII1l1IllII1[0].length != this.llI1IlllIlII11l1I1111II11l + 2 * this.Il1II111II
               || this.l1llIlIl11llII1l.length != 2 * this.II1I11IIl1ll1I1lIlllIIlllIl
               || this.l1llIlIl11llII1l[0].length != this.lIIIII111l1IlIl1lIlllll) {
               throw new IllegalStateException("gesture prior weight shape mismatch");
            }
         } else {
            throw new IllegalStateException("recurrent weight shape mismatch");
         }
      } else {
         throw new IllegalStateException("feature/planner configuration mismatch");
      }
   }

   private static IlI1111II1l1lI PotionItemFilter(Path var0) {
      if (__avt == 23070) {
         try {
            return !Files.isRegularFile(var0) ? null : FriendPreferences(Files.readString(var0, StandardCharsets.UTF_8), var0.toAbsolutePath().toString());
         } catch (Throwable var2) {
            System.err.println("[AimPolicy] failed to load " + var0 + ": " + var2);
            return null;
         }
      } else {
         throw new IllegalStateException();
      }
   }

   public static final class II1Il11l111II11IIl {
      public final int Il1llII1llII1I11IlIlI1lIIlII;
      public final boolean Ill1lll1II1I1lII11l1lllIl;
      public final float IIIIll1lllIlll1lllIll11llI1lI;
      public final float Illl11lll111lII1;
      public final float lll1llIlIl1IIIIl1l1Illl;
      private static final int __avt = 0;

      private static int __aetherealVaultGate() {
         return 0;
      }

      II1Il11l111II11IIl(int var1, boolean var2, float var3, float var4, float var5) {
         this.Il1llII1llII1I11IlIlI1lIIlII = var1;
         this.Ill1lll1II1I1lII11l1lllIl = var2;
         this.IIIIll1lllIlll1lllIll11llI1lI = var3;
         this.Illl11lll111lII1 = var4;
         this.lll1llIlIl1IIIIl1l1Illl = var5;
      }
   }
}
