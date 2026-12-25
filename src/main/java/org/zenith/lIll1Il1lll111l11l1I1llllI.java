package org.zenith;

import com.google.gson.JsonArray;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.google.gson.JsonParser;
import com.google.gson.stream.JsonWriter;
import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.StandardCopyOption;
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import java.util.concurrent.CompletableFuture;
import java.util.concurrent.ThreadLocalRandom;
import net.minecraft.entity.LivingEntity;
import net.minecraft.util.math.Box;
import net.minecraft.util.math.MathHelper;
import net.minecraft.util.math.Vec3d;

public final class lIll1Il1lll111l11l1I1llllI implements Globals {
   public static final lIll1Il1lll111l11l1I1llllI Ill11II1IlIl1lIIlI1IlIIl = new lIll1Il1lll111l11l1I1llllI();
   private static final double I1I1lll1lIII1Il1llll1 = 0.15;
   private static final String lIllIIIll11llIlll1ll1l = "replay_strokes.json";
   private static final int I1ll1lllIII11l1 = 2;
   private static final int RotationManager = 600;
   private static final int lllllIIII1l1111IllI = 160;
   private static final int I1lll11l = 8;
   private static final double llI1I11I1I1l11Il1I111I1lllIII1 = 25.0;
   private static final double IlI11I1111I = 40.0;
   private static final double l1lI1l1 = 10.0;
   private static final double lIl1IIlI1I1l1111I11 = 60.0;
   private static final double IlI1111II1l1lI = 50.0;
   private static final double l1lI1IIlI1lI1l11I11IlII111 = 900.0;
   private static final double lIll1II1l111IIIIII1l = 1.0;
   private static final int lIlIl1I111ll111lI11l1l1 = 3;
   private static final double llIl1I1l1Il1IlIlI = 2.5;
   private static final double I1l1I1II1ll1ll1111 = 3.0;
   private static final double AgentRotationConfig = 60.0;
   private static final double BcCamera2RotationConfig = 0.4;
   private static final double BcCameraRotationConfig = 2.5;
   private static final double BcErrorRotationConfig = 70.0;
   private static final double BcHandRotationConfig = 0.4;
   private static final double BcTestNerv2RotationConfig = 1.3;
   private static final int BcTestNervRotationConfig = 6;
   private List<lIll1Il1lll111l11l1I1llllI.II1Il11l111II11IIl> library = new ArrayList<>();
   private CompletableFuture<List<lIll1Il1lll111l11l1I1llllI.II1Il11l111II11IIl>> II1IIIl1ll111III11II1IlllII1;
   private boolean loaded;
   private int GownoRotationConfig;
   private double GownoV2RotationConfig;
   private final ArrayDeque<lIll1Il1lll111l11l1I1llllI.II1Il11l111II11IIl> GownoV3RotationConfig = new ArrayDeque<>();
   private double GownoV4RotationConfig = Double.NaN;
   private double HandRotationConfig;
   private double l11I1111l1I;
   private double IllIl1lIll1llll11 = Double.NaN;
   private boolean lI1Il1ll1l1l11III;
   private final ArrayDeque<double[]> MotorClaudeRotationConfig = new ArrayDeque<>();
   private final List<double[]> MotorRotationConfig = new ArrayList<>();
   private double IIlIIIIl1llI;
   private lIll1Il1lll111l11l1I1llllI.II1Il11l111II11IIl TokenRotationConfig;
   private boolean I1lI1lll1ll11Il;
   private double Illl11Illl1ll;
   private double I11IIllll1l1IllII1l;
   private double lIIIIIll1IIlIllIIl11IlllI1ll;
   private double I1llll1l111IlI11l11IIIl1I1I11I;
   private double l1I1llll1llIIl11llll;
   private double I1llI1lI1II1l1lI1IlIl;
   private double lllI1l1lI;
   private double I111111I11l1IIlI11l1;
   private double llII111111;
   private double I1lIIl1Il1lIll1lIl1l11lIlI;
   private int I1lIII1I1l1I;
   private double lIIlIIl11Ill1l1l1IIIIII;
   private final double[] l1I1Ill1lI1ll1l111Il = new double[5];
   private final double[] l11l1111lll = new double[2];
   private int llI1lI1I11lllIIllll;
   private int IlIl1llI1II11lI111lIl1;
   private int l111lIl1l11lll11Ill11Il1111II1;
   private int l1Il1IlI1IllIl1I;
   private double l1lIII1I1l = Double.NaN;
   private double l1l1Il1Il1l11II = Double.NaN;
   private static final int __avt = __aetherealVaultGate();

   private void ll11II1I1l1() {
      double var1 = 0.0;

      for (lIll1Il1lll111l11l1I1llllI.II1Il11l111II11IIl var4 : this.library) {
         var1 += var4.l1Ill1lI1Il1IllIIIIllI1;
      }

      this.GownoV2RotationConfig = this.library.isEmpty() ? 0.0 : var1 / this.library.size();
   }

   private void II1Il11l111II11IIl(LivingEntity var1, float var2, boolean var3, double var4, double var6) {
      if (__avt != 23070) {
         throw new IllegalStateException();
      }

      if (!this.library.isEmpty()) {
         II1Il11l111II11IIl(var1, var4, var6, this.l1I1Ill1lI1ll1l111Il);
         double var8 = this.l1I1Ill1lI1ll1l111Il[0];
         double var10 = var3 ? this.l1I1Ill1lI1ll1l111Il[1] + this.GownoV2RotationConfig * this.l1I1Ill1lI1ll1l111Il[4] : 0.0;
         double var12 = var3 ? this.l1I1Ill1lI1ll1l111Il[2] : Math.max(0.0, Math.abs(this.l1I1Ill1lI1ll1l111Il[0]) - this.l1I1Ill1lI1ll1l111Il[3]);
         double var14 = Math.hypot(var8, var10);
         if (!(var12 < 0.4) && !(Math.hypot(this.l1I1Ill1lI1ll1l111Il[0], this.l1I1Ill1lI1ll1l111Il[1]) > var2) && !(var14 < 0.001)) {
            lIll1Il1lll111l11l1I1llllI.II1Il11l111II11IIl var16 = this.II1Il11l111II11IIl(var8, var10, var14);
            if (var16 == null) {
               this.l111lIl1l11lll11Ill11Il1111II1++;
            } else {
               double var17 = var16.Il11II1lIl1II1l1IIlI * Math.signum(var8);
               double var19 = var16.l1Ill1lI1Il1IllIIIIllI1;
               double var21 = this.l1I1Ill1lI1ll1l111Il[0] + var17 * this.l1I1Ill1lI1ll1l111Il[3];
               double var23 = var3 ? this.l1I1Ill1lI1ll1l111Il[1] + var19 * this.l1I1Ill1lI1ll1l111Il[4] : 0.0;
               double var25 = Math.hypot(var21, var23);
               if (!(var25 < 0.001)) {
                  double var27 = var25 / var16.IIlI1lIlI1I1l1I11l1lII1IIlI;
                  double var29 = Math.pow(var27, 0.3) * (0.94 + ThreadLocalRandom.current().nextDouble() * 0.12);
                  this.TokenRotationConfig = var16;
                  this.I1lI1lll1ll11Il = var3;
                  this.Illl11Illl1ll = 0.0;
                  this.I11IIllll1l1IllII1l = var29;
                  this.lIIIIIll1IIlIllIIl11IlllI1ll = var17;
                  this.I1llll1l111IlI11l11IIIl1I1I11I = var19;
                  this.lllI1l1lI = var21;
                  this.I111111I11l1IIlI11l1 = var23;
                  this.l1I1llll1llIIl11llll = var4;
                  this.I1llI1lI1II1l1lI1IlIl = var6;
                  this.llII111111 = 0.0;
                  this.I1lIIl1Il1lIll1lIl1l11lIlI = 0.0;
                  this.I1lIII1I1l1I = var1.getId();
                  this.GownoV3RotationConfig.addLast(var16);

                  while (this.GownoV3RotationConfig.size() > 6) {
                     this.GownoV3RotationConfig.removeFirst();
                  }

                  this.lllIl11lIl1l1l1l1();
                  this.llI1lI1I11lllIIllll++;
                  this.l1lIII1I1l = var27;
                  this.l1l1Il1Il1l11II = Math.toDegrees(Math.abs(II1Il11l111II11IIl(Math.atan2(var10, var8), var16.ll1IlIIIII11l)));
               }
            }
         }
      }
   }

   private static void II1Il11l111II11IIl(JsonWriter var0, String var1, float[] var2) throws IOException {
      var0.name(var1).beginArray();

      for (float var6 : var2) {
         var0.value(round(var6));
      }

      var0.endArray();
   }

   private void ll1IlIIl1l1lI11lI111l() {
      if (this.II1IIIl1ll111III11II1IlllII1 == null) {
         this.II1IIIl1ll111III11II1IlllII1 = CompletableFuture.supplyAsync(lIll1Il1lll111l11l1I1llllI::lII1llllIIIl111IllIlI);
      } else {
         if (this.II1IIIl1ll111III11II1IlllII1.isDone() && !this.II1IIIl1ll111III11II1IlllII1.isCompletedExceptionally()) {
            List var1 = this.II1IIIl1ll111III11II1IlllII1.getNow(null);
            if (var1 != null) {
               var1.addAll(this.library);

               while (var1.size() > 600) {
                  var1.removeFirst();
               }

               this.library = var1;
               this.loaded = true;
               this.ll11II1I1l1();
               this.II1IIIl1ll111III11II1IlllII1 = CompletableFuture.completedFuture(null);
            }
         }
      }
   }

   public int size() {
      return this.library.size();
   }

   public String lIlII1lIlIllI1lIIl1IIIIll1l() {
      String var1 = String.format(
         Locale.ROOT,
         "replay lib=%range rec+%range played=%range yielded=%range nomatch=%range scale=%.2f ang=%.0f fy=%.2f%s",
         this.library.size(),
         this.l1Il1IlI1IllIl1I,
         this.llI1lI1I11lllIIllll,
         this.IlIl1llI1II11lI111lIl1,
         this.l111lIl1l11lll11Ill11Il1111II1,
         this.l1lIII1I1l,
         this.l1l1Il1Il1l11II,
         this.GownoV2RotationConfig,
         this.TokenRotationConfig != null ? " [playing]" : ""
      );
      this.l1Il1IlI1IllIl1I = 0;
      this.llI1lI1I11lllIIllll = 0;
      this.IlIl1llI1II11lI111lIl1 = 0;
      this.l111lIl1l11lll11Ill11Il1111II1 = 0;
      return var1;
   }

   public void reset() {
      this.TokenRotationConfig = null;
      this.lIIlIIl11Ill1l1l1IIIIII = 0.0;
      this.GownoV4RotationConfig = Double.NaN;
      this.HandRotationConfig = 0.0;
      this.l11I1111l1I = 0.0;
      this.IllIl1lIll1llll11 = Double.NaN;
      this.lllIl11lIl1l1l1l1();
   }

   private static void II1Il11l111II11IIl(LivingEntity var0, double var1, double var3, double[] var5) {
      float var6 = GC.getRenderTickCounter().getTickProgress(true);
      Vec3d var7 = GC.player.getCameraPosVec(var6);
      Vec3d var8 = var0.getLerpedPos(var6);
      Box var9 = var0.getBoundingBox().offset(var8.x - var0.getX(), var8.y - var0.getY(), var8.z - var0.getZ());
      Vec3d var10 = var9.getCenter();
      Rotation var11 = I1I111ll.IIIl1llll1lIIlI1lIlII1l1lI1III(var10.subtract(var7));
      double var12 = MathHelper.wrapDegrees(var11.I1lIlI1lI11I1lIIII() - var1);
      double var14 = var11.lIl11l1I1lllI1I1l() - var3;
      double var16 = Math.max(0.3, var7.distanceTo(var10));
      double var18 = Math.toDegrees(Math.atan(var9.getLengthX() * 0.5 / var16));
      double var20 = Math.toDegrees(Math.atan(var9.getLengthY() * 0.5 / var16));
      var5[0] = var12;
      var5[1] = var14;
      var5[2] = Math.hypot(Math.max(0.0, Math.abs(var12) - var18), Math.max(0.0, Math.abs(var14) - var20));
      var5[3] = var18;
      var5[4] = var20;
   }

   private static List<lIll1Il1lll111l11l1I1llllI.II1Il11l111II11IIl> lII1llllIIIl111IllIlI() {
      ArrayList var0 = new ArrayList();
      Path var1 = lIllI1IlIlIlII1I1();
      if (!Files.isRegularFile(var1)) {
         return var0;
      }

      try (BufferedReader var2 = Files.newBufferedReader(var1, StandardCharsets.UTF_8)) {
         JsonObject var3 = JsonParser.parseReader(var2).getAsJsonObject();
         if (var3.get("format").getAsInt() != 2) {
            return var0;
         }

         for (JsonElement var5 : var3.getAsJsonArray("strokes")) {
            JsonObject var6 = var5.getAsJsonObject();
            float[] var7 = IllI1l1l1(var6.getAsJsonArray("t"));
            float[] var8 = IllI1l1l1(var6.getAsJsonArray("u"));
            float[] var9 = IllI1l1l1(var6.getAsJsonArray("w"));
            if (var7.length >= 2 && var7.length == var8.length && var7.length == var9.length) {
               var0.add(
                  new lIll1Il1lll111l11l1I1llllI.II1Il11l111II11IIl(
                     var6.get("amp").getAsDouble(), var6.get("dir").getAsDouble(), var6.get("fx").getAsDouble(), var6.get("fy").getAsDouble(), var7, var8, var9
                  )
               );
            }
         }
      } catch (Exception var12) {
         System.err.println("[ReplayAssist] не прочитан " + var1 + ": " + var12);
         var0.clear();
      }

      return var0;
   }

   private static float[] IllI1l1l1(JsonArray var0) {
      float[] var1 = new float[var0.size()];

      for (int var2 = 0; var2 < var1.length; var2++) {
         var1[var2] = var0.get(var2).getAsFloat();
      }

      return var1;
   }

   public void shutdown() {
      this.reset();
      if (this.GownoRotationConfig > 0) {
         this.save();
      }
   }

   private static int __aetherealVaultGate() {
      return 23070;
   }

   private void II1Il11l111II11IIl(LivingEntity var1) {
      int var2 = this.MotorRotationConfig.size();
      if (var1 != null && var2 >= 4) {
         double[] var3 = this.MotorRotationConfig.getFirst();
         double[] var4 = this.MotorRotationConfig.get(var2 - 1);
         double var5 = var4[0] - var3[0];
         double var7 = var4[1] - var3[1];
         double var9 = var4[2] - var3[2];
         double var11 = Math.hypot(var7, var9);
         if (!(var5 < 50.0) && !(var11 < 1.0)) {
            II1Il11l111II11IIl(var1, var3[1], var3[2], this.l1I1Ill1lI1ll1l111Il);
            double var13 = this.l1I1Ill1lI1ll1l111Il[2];
            II1Il11l111II11IIl(var1, var4[1], var4[2], this.l1I1Ill1lI1ll1l111Il);
            double var15 = this.l1I1Ill1lI1ll1l111Il[2];
            boolean var17 = var15 <= 2.5 || var15 <= 0.3 * var13;
            boolean var18 = var13 - var15 >= 0.5 * var11;
            if (var17 && var18) {
               double var19 = -this.l1I1Ill1lI1ll1l111Il[0] / Math.max(0.001, this.l1I1Ill1lI1ll1l111Il[3]);
               double var21 = -this.l1I1Ill1lI1ll1l111Il[1] / Math.max(0.001, this.l1I1Ill1lI1ll1l111Il[4]);
               if (!(Math.abs(var19) > 3.0) && !(Math.abs(var21) > 3.0)) {
                  double var23 = var19 * (var7 >= 0.0 ? 1.0 : -1.0);
                  int var25 = Math.min(var2, 160);
                  float[] var26 = new float[var25];
                  float[] var27 = new float[var25];
                  float[] var28 = new float[var25];
                  double var29 = var7 / var11;
                  double var31 = var9 / var11;

                  for (int var33 = 0; var33 < var25; var33++) {
                     int var34 = var25 == var2 ? var33 : (int)Math.round((double)var33 * (var2 - 1) / (var25 - 1));
                     double[] var35 = this.MotorRotationConfig.get(var34);
                     double var36 = var35[1] - var3[1];
                     double var38 = var35[2] - var3[2];
                     var26[var33] = (float)(var35[0] - var3[0]);
                     var27[var33] = (float)((var36 * var29 + var38 * var31) / var11);
                     var28[var33] = (float)((-var36 * var31 + var38 * var29) / var11);
                  }

                  this.library.add(new lIll1Il1lll111l11l1I1llllI.II1Il11l111II11IIl(var11, Math.atan2(var9, var7), var23, var21, var26, var27, var28));
                  if (this.library.size() > 600) {
                     this.library.removeFirst();
                  }

                  this.ll11II1I1l1();
                  this.l1Il1IlI1IllIl1I++;
                  if (++this.GownoRotationConfig >= 8) {
                     this.save();
                  }
               }
            }
         }
      }
   }

   private void lllIl11lIl1l1l1l1() {
      this.lI1Il1ll1l1l11III = false;
      this.MotorRotationConfig.clear();
      this.MotorClaudeRotationConfig.clear();
      this.IIlIIIIl1llI = 0.0;
   }

   private static double round(double var0) {
      return Math.round(var0 * 10000.0) / 10000.0;
   }

   private void II1Il11l111II11IIl(lllll1l1IlIIIIIIIlIlII11 var1, LivingEntity var2, double var3, double var5) {
      if (var2 != null && var2.getId() == this.I1lIII1I1l1I && var2.isAlive()) {
         double var7 = this.I1lI1lll1ll11Il ? Math.hypot(this.HandRotationConfig, this.l11I1111l1I) : Math.abs(this.HandRotationConfig);
         if (var7 >= 40.0) {
            this.IlIl1llI1II11lI111lIl1++;
            this.II1Il11l111II11IIl(var3, true);
         } else {
            this.Illl11Illl1ll = this.Illl11Illl1ll + var5 / this.I11IIllll1l1IllII1l;
            II1Il11l111II11IIl(var2, this.l1I1llll1llIIl11llll, this.I1llI1lI1II1l1lI1IlIl, this.l1I1Ill1lI1ll1l111Il);
            double var9 = this.l1I1Ill1lI1ll1l111Il[0] + this.lIIIIIll1IIlIllIIl11IlllI1ll * this.l1I1Ill1lI1ll1l111Il[3];
            double var11 = this.I1lI1lll1ll11Il ? this.l1I1Ill1lI1ll1l111Il[1] + this.I1llll1l111IlI11l11IIIl1I1I11I * this.l1I1Ill1lI1ll1l111Il[4] : 0.0;
            double var13 = 1.0 - Math.exp(-var5 / 70.0);
            this.lllI1l1lI = this.lllI1l1lI + (var9 - this.lllI1l1lI) * var13;
            this.I111111I11l1IIlI11l1 = this.I111111I11l1IIlI11l1 + (var11 - this.I111111I11l1IIlI11l1) * var13;
            this.TokenRotationConfig.II1Il11l111II11IIl(this.Illl11Illl1ll, this.l11l1111lll);
            double var15 = this.l11l1111lll[0] * this.lllI1l1lI - this.l11l1111lll[1] * this.I111111I11l1IIlI11l1;
            double var17 = this.I1lI1lll1ll11Il ? this.l11l1111lll[0] * this.I111111I11l1IIlI11l1 + this.l11l1111lll[1] * this.lllI1l1lI : 0.0;
            double var19 = var15 - this.llII111111;
            double var21 = var17 - this.I1lIIl1Il1lIll1lIl1l11lIlI;
            double var23 = this.TokenRotationConfig.llIl1l1lII1IllIIlI1
               * Math.hypot(this.lllI1l1lI, this.I111111I11l1IIlI11l1)
               / this.I11IIllll1l1IllII1l
               * 1.3
               * var5;
            double var25 = Math.hypot(var19, var21);
            if (var25 > var23 && var25 > 0.0) {
               var19 *= var23 / var25;
               var21 *= var23 / var25;
            }

            double var27 = EventSetScreen();
            double var29 = Math.round(var19 / 0.15 / var27) * var27;
            double var31 = Math.round(var21 / 0.15 / var27) * var27;
            this.llII111111 += var29 * 0.15;
            this.I1lIIl1Il1lIll1lIl1l11lIlI += var31 * 0.15;
            var1.l1lll11l1l(var1.lllllIIll1Ill11l1111l1l11() + var29);
            var1.lIIl11l111lIIl1ll(var1.I1Ill1Il1I1lIlIIIl11llI() + var31);
            if (this.Illl11Illl1ll >= this.TokenRotationConfig.IlII1111lllIlllIlllII()) {
               this.II1Il11l111II11IIl(var3, true);
            }
         }
      } else {
         this.II1Il11l111II11IIl(var3, false);
      }
   }

   private void II1Il11l111II11IIl(double var1, double var3, double var5, double var7, LivingEntity var9) {
      double var10 = Math.hypot(this.HandRotationConfig, this.l11I1111l1I);
      double[] var12 = new double[]{var1, var5, var7};
      if (this.lI1Il1ll1l1l11III) {
         this.MotorRotationConfig.add(var12);
         if (var1 - this.MotorRotationConfig.getFirst()[0] > 900.0) {
            this.lllIl11lIl1l1l1l1();
         } else {
            if (var10 < 10.0) {
               this.IIlIIIIl1llI += var3;
               if (this.IIlIIIIl1llI >= 60.0) {
                  this.II1Il11l111II11IIl(var9);
                  this.lllIl11lIl1l1l1l1();
               }
            } else {
               this.IIlIIIIl1llI = 0.0;
            }
         }
      } else {
         this.MotorClaudeRotationConfig.addLast(var12);

         while (this.MotorClaudeRotationConfig.size() > 3) {
            this.MotorClaudeRotationConfig.removeFirst();
         }

         if (var10 >= 40.0) {
            this.lI1Il1ll1l1l11III = true;
            this.MotorRotationConfig.clear();
            this.MotorRotationConfig.addAll(this.MotorClaudeRotationConfig);
            this.MotorClaudeRotationConfig.clear();
            this.IIlIIIIl1llI = 0.0;
         }
      }
   }

   private lIll1Il1lll111l11l1I1llllI.II1Il11l111II11IIl II1Il11l111II11IIl(double var1, double var3, double var5) {
      double var7 = Math.atan2(var3, var1);
      ThreadLocalRandom var9 = ThreadLocalRandom.current();
      lIll1Il1lll111l11l1I1llllI.II1Il11l111II11IIl var10 = null;
      double var11 = Double.MAX_VALUE;

      for (lIll1Il1lll111l11l1I1llllI.II1Il11l111II11IIl var14 : this.library) {
         double var15 = var5 / var14.IIlI1lIlI1I1l1I11l1lII1IIlI;
         if (!(var15 < 0.4) && !(var15 > 2.5)) {
            double var17 = Math.toDegrees(Math.abs(II1Il11l111II11IIl(var7, var14.ll1IlIIIII11l)));
            if (!(var17 > 60.0)) {
               double var19 = Math.log(var15) / Math.log(1.6);
               double var21 = var17 / 30.0;
               double var23 = var19 * var19 + var21 * var21 + var9.nextDouble() * 0.6;
               if (this.GownoV3RotationConfig.contains(var14)) {
                  var23 += 1.5;
               }

               if (var23 < var11) {
                  var11 = var23;
                  var10 = var14;
               }
            }
         }
      }

      return var10;
   }

   public void save() {
      if (this.loaded) {
         this.GownoRotationConfig = 0;
         ArrayList var1 = new ArrayList<>(this.library);
         CompletableFuture.runAsync(() -> II1Il11l111II11IIl(var1));
      }
   }

   public void II1Il11l111II11IIl(lllll1l1IlIIIIIIIlIlII11 var1, LivingEntity var2, boolean var3, float var4, boolean var5, double var6) {
      if (__avt == 23070) {
         double var8 = System.nanoTime() / 1000000.0;
         double var10 = Double.isNaN(this.GownoV4RotationConfig) ? 16.0 : MathHelper.clamp(var8 - this.GownoV4RotationConfig, 0.5, 100.0);
         this.GownoV4RotationConfig = var8;
         this.ll1IlIIl1l1lI11lI111l();
         double var12 = var1.lllllIIll1Ill11l1111l1l11() * 0.15;
         double var14 = var1.I1Ill1Il1I1lIlIIIl11llI() * 0.15;
         double var16 = 1.0 - Math.exp(-var10 / 25.0);
         this.HandRotationConfig = this.HandRotationConfig + (var12 / var10 * 1000.0 - this.HandRotationConfig) * var16;
         this.l11I1111l1I = this.l11I1111l1I + (var14 / var10 * 1000.0 - this.l11I1111l1I) * var16;
         if (var12 != 0.0 || var14 != 0.0 || Double.isNaN(this.IllIl1lIll1llll11)) {
            this.IllIl1lIll1llll11 = var8;
         }

         double var18 = GC.player.getYaw();
         double var20 = GC.player.getPitch();
         boolean var22 = !GC.options.smoothCameraEnabled && !GC.player.isUsingSpyglass();
         if (!var22) {
            this.II1Il11l111II11IIl(var8, false);
            this.lllIl11lIl1l1l1l1();
         } else {
            if (this.TokenRotationConfig == null && var8 >= this.lIIlIIl11Ill1l1l1IIIIII && var2 != null && var8 - this.IllIl1lIll1llll11 >= var6) {
               this.II1Il11l111II11IIl(var2, var4, var5, var18, var20);
            }

            if (this.TokenRotationConfig != null) {
               this.II1Il11l111II11IIl(var1, var2, var8, var10);
            } else {
               if (var3) {
                  this.II1Il11l111II11IIl(var8, var10, var18 + var12, var20 + var14, var2);
               } else {
                  this.lllIl11lIl1l1l1l1();
               }
            }
         }
      } else {
         throw new IllegalStateException();
      }
   }

   private static synchronized void II1Il11l111II11IIl(List<lIll1Il1lll111l11l1I1llllI.II1Il11l111II11IIl> var0) {
      Path var1 = lIllI1IlIlIlII1I1();

      try {
         Files.createDirectories(var1.getParent());
         Path var2 = var1.resolveSibling("replay_strokes.json.tmp");

         try (BufferedWriter var3 = Files.newBufferedWriter(var2, StandardCharsets.UTF_8)) {
            JsonWriter var4 = new JsonWriter(var3);

            try {
               var4.beginObject();
               var4.name("format").value(2L);
               var4.name("strokes").beginArray();

               for (lIll1Il1lll111l11l1I1llllI.II1Il11l111II11IIl var6 : var0) {
                  var4.beginObject();
                  var4.name("amp").value(round(var6.IIlI1lIlI1I1l1I11l1lII1IIlI));
                  var4.name("dir").value(round(var6.ll1IlIIIII11l));
                  var4.name("fx").value(round(var6.Il11II1lIl1II1l1IIlI));
                  var4.name("fy").value(round(var6.l1Ill1lI1Il1IllIIIIllI1));
                  II1Il11l111II11IIl(var4, "t", var6.IIlI1I11II1l1l11Il);
                  II1Il11l111II11IIl(var4, "u", var6.IIIlIlI1llI1I11lIlIlllIIII1III);
                  II1Il11l111II11IIl(var4, "w", var6.IlllI11IlII1llIllll1);
                  var4.endObject();
               }

               var4.endArray();
               var4.endObject();
            } catch (Throwable var9) {
               try {
                  var4.close();
               } catch (Throwable var8) {
                  var9.addSuppressed(var8);
               }

               throw var9;
            }

            var4.close();
         }

         Files.move(var2, var1, StandardCopyOption.REPLACE_EXISTING, StandardCopyOption.ATOMIC_MOVE);
      } catch (Exception var11) {
         System.err.println("[ReplayAssist] не записан " + var1 + ": " + var11);
      }
   }

   private void II1Il11l111II11IIl(double var1, boolean var3) {
      if (this.TokenRotationConfig != null) {
         this.TokenRotationConfig = null;
         if (var3) {
            this.lIIlIIl11Ill1l1l1IIIIII = var1 + 90.0 + ThreadLocalRandom.current().nextDouble() * 110.0;
         }

         this.lllIl11lIl1l1l1l1();
      }
   }

   private String lIIIht() {
      return null;
   }

   private lIll1Il1lll111l11l1I1llllI() {
   }

   private static double EventSetScreen() {
      double var0 = (Double)GC.options.getMouseSensitivity().getValue() * 0.6 + 0.2;
      return var0 * var0 * var0 * 8.0;
   }

   private static Path lIllI1IlIlIlII1I1() {
      return org.zenith.II1Il11l111II11IIl.lIIl11l111lIIl1ll.toPath().resolve("assist").resolve("replay_strokes.json");
   }

   private static double II1Il11l111II11IIl(double var0, double var2) {
      double var4 = var0 - var2;

      while (var4 > Math.PI) {
         var4 -= Math.PI * 2;
      }

      while (var4 < -Math.PI) {
         var4 += Math.PI * 2;
      }

      return var4;
   }

   public void clear() {
      this.library = new ArrayList<>();
      this.GownoV3RotationConfig.clear();
      this.GownoV2RotationConfig = 0.0;
      this.II1IIIl1ll111III11II1IlllII1 = CompletableFuture.completedFuture(null);
      this.loaded = true;
      this.TokenRotationConfig = null;
      this.lllIl11lIl1l1l1l1();
      this.save();
   }

   public static final class II1Il11l111II11IIl {
      final double IIlI1lIlI1I1l1I11l1lII1IIlI;
      final double ll1IlIIIII11l;
      final double Il11II1lIl1II1l1IIlI;
      final double l1Ill1lI1Il1IllIIIIllI1;
      final float[] IIlI1I11II1l1l11Il;
      final float[] IIIlIlI1llI1I11lIlIlllIIII1III;
      final float[] IlllI11IlII1llIllll1;
      final double llIl1l1lII1IllIIlI1;
      private static final int __avt = 23070;

      II1Il11l111II11IIl(double var1, double var3, double var5, double var7, float[] var9, float[] var10, float[] var11) {
         this.IIlI1lIlI1I1l1I11l1lII1IIlI = var1;
         this.ll1IlIIIII11l = var3;
         this.Il11II1lIl1II1l1IIlI = var5;
         this.l1Ill1lI1Il1IllIIIIllI1 = var7;
         this.IIlI1I11II1l1l11Il = var9;
         this.IIIlIlI1llI1I11lIlIlllIIII1III = var10;
         this.IlllI11IlII1llIllll1 = var11;
         double var12 = 0.0;

         for (int var14 = 1; var14 < var9.length; var14++) {
            double var15 = var9[var14] - var9[var14 - 1];
            if (var15 > 0.0) {
               var12 = Math.max(var12, Math.hypot(var10[var14] - var10[var14 - 1], var11[var14] - var11[var14 - 1]) / var15);
            }
         }

         this.llIl1l1lII1IllIIlI1 = var12;
      }

      double IlII1111lllIlllIlllII() {
         if (__avt == 23070) {
            return this.IIlI1I11II1l1l11Il[this.IIlI1I11II1l1l11Il.length - 1];
         } else {
            throw new IllegalStateException();
         }
      }

      void II1Il11l111II11IIl(double var1, double[] var3) {
         if (__avt == 23070) {
            int var4 = this.IIlI1I11II1l1l11Il.length;
            if (var1 <= this.IIlI1I11II1l1l11Il[0]) {
               var3[0] = this.IIIlIlI1llI1I11lIlIlllIIII1III[0];
               var3[1] = this.IlllI11IlII1llIllll1[0];
            } else if (var1 >= this.IIlI1I11II1l1l11Il[var4 - 1]) {
               var3[0] = this.IIIlIlI1llI1I11lIlIlllIIII1III[var4 - 1];
               var3[1] = this.IlllI11IlII1llIllll1[var4 - 1];
            } else {
               int var5 = 0;
               int var6 = var4 - 1;

               while (var6 - var5 > 1) {
                  int var7 = var5 + var6 >>> 1;
                  if (this.IIlI1I11II1l1l11Il[var7] <= var1) {
                     var5 = var7;
                  } else {
                     var6 = var7;
                  }
               }

               double var11 = this.IIlI1I11II1l1l11Il[var6] - this.IIlI1I11II1l1l11Il[var5];
               double var9 = var11 > 0.0 ? (var1 - this.IIlI1I11II1l1l11Il[var5]) / var11 : 0.0;
               var3[0] = this.IIIlIlI1llI1I11lIlIlllIIII1III[var5]
                  + (this.IIIlIlI1llI1I11lIlIlllIIII1III[var6] - this.IIIlIlI1llI1I11lIlIlllIIII1III[var5]) * var9;
               var3[1] = this.IlllI11IlII1llIllll1[var5] + (this.IlllI11IlII1llIllll1[var6] - this.IlllI11IlII1llIllll1[var5]) * var9;
            }
         } else {
            throw new IllegalStateException();
         }
      }

      private static int __aetherealVaultGate() {
         return 23070;
      }
   }
}
