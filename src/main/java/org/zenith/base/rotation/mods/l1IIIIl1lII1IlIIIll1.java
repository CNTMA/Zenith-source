package org.zenith.base.rotation.mods;

import com.google.gson.stream.JsonReader;
import com.google.gson.stream.JsonToken;
import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.io.Reader;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Random;
import java.util.concurrent.CompletableFuture;
import java.util.concurrent.CompletionException;
import java.util.stream.IntStream;
import net.minecraft.entity.LivingEntity;
import net.minecraft.util.math.Box;
import net.minecraft.util.math.MathHelper;
import net.minecraft.util.math.Vec3d;
import org.zenith.I1l1I1II1ll1ll1111;
import org.zenith.Rotation;
import org.zenith.IlIIl1l1Ill1;
import org.zenith.client.modules.impl.combat.Aura;

public final class l1IIIIl1lII1IlIIIll1 extends I1l1I1II1ll1ll1111 {
   private static final int l1IllI1llII11lllll = Integer.MIN_VALUE;
   private static final String lIlI1IlII1II1ll = "token_motor.json";
   private static final String llI1Il1I11l1IlIlI1 = "models/token_motor.json";
   private static final List<Path> I1llIl11I1I1lII11Il1Il1III = List.of(
      Path.of("token_motor.json"), Path.of("models", "token_motor.json"), Path.of("..", "models", "token_motor.json")
   );
   private static final String l1llIlI111lI1IIl111Il1IlI = "neurotest-token-motor-v2";
   private static final double llll1l1lII1ll1Il = 1.0E-9;
   private static final boolean II11llIIIIllllllI = false;
   private static final int ll11lI1ll1lII11IllI1 = 8;
   private l1IIIIl1lII1IlIIIll1.l1lll11l1l IlIIIllll1lII1I1l1IIlI;
   private boolean lIIIl111ll111III;
   private CompletableFuture<l1IIIIl1lII1IlIIIll1.l1lll11l1l> IIllIll1Ill;
   private long I1IlI11II1lIIIl;
   private final Random IlI11lIIllI1IlIlIII111IIl11l = new Random();
   private final l1IIIIl1lII1IlIIIll1.II1Il11l111II11IIl[] Illl1Il1IlI1II1lIl11l = new l1IIIIl1lII1IlIIIll1.II1Il11l111II11IIl[8];
   private int I1IlllIIl1I1lll1l11I11ll1l1l;
   private double[][] IIlIlIlI1lIlII1I1l1;
   private int[][] IIlIIl1ll1lIl1ll111I;
   private int IIlII11ll1lII11l1llllIlllIII;
   private final double[] Illl1II1l1IlIl1ll11l = new double[6];
   private double Ill1I1ll1Il1I1l1I1IllIIII;
   private int[][] IIIII1lllIlIIlIl1111lll11l11l;
   private int I1l11II1ll;
   private boolean llIlII111lIIIllI1l11lll;
   private float Ill111l1IIIll1ll1IllI = 1.0F;
   private boolean I1I11lI1lI1I1;
   private int lll1II1lI1II11IlIlI = Integer.MIN_VALUE;
   private int lll11l1ll11I1I11I1III1l1l111 = Integer.MIN_VALUE;
   private int II11Il1lI1l11I1I = Integer.MIN_VALUE;
   private Rotation lI11IlIIllI111I1lllIlIl1l111;
   private static final int __avt = __aetherealVaultGate();

   private void IlIllI1lI11Ill11llII1111l() {
      float var1 = GC.player.getAttackCooldownProgress(0.0F);
      this.I1I11lI1lI1I1 = var1 < this.Ill111l1IIIll1ll1IllI - 1.0E-4F;
      this.Ill111l1IIIll1ll1IllI = var1;
   }

   private l1IIIIl1lII1IlIIIll1.l1lll11l1l lIll1Il1111l1ll1l1Il() {
      if (this.IlIIIllll1lII1I1l1IIlI != null || this.lIIIl111ll111III) {
         return this.IlIIIllll1lII1I1l1IIlI;
      }

      if (this.IIllIll1Ill == null) {
         this.I1IlI11II1lIIIl = System.currentTimeMillis();
         this.IIllIll1Ill = CompletableFuture.supplyAsync(() -> {
            try {
               l1IIIIl1lII1IlIIIll1.l1lll11l1l var0 = ll1lII11I1II1Il();
               var0.lII1IlIll11();
               return var0;
            } catch (IOException var1) {
               throw new CompletionException(var1);
            }
         });
         return null;
      }

      if (!this.IIllIll1Ill.isDone()) {
         return null;
      }

      try {
         this.IlIIIllll1lII1I1l1IIlI = this.IIllIll1Ill.join();
         this.IIlIlIlI1lIlII1I1l1 = new double[this.IlIIIllll1lII1I1l1IIlI.IIlIllIllIl1][];
         this.IIlIIl1ll1lIl1ll111I = new int[this.IlIIIllll1lII1I1l1IIlI.IIlIllIllIl1][];
         this.IIlII11ll1lII11l1llllIlllIII = 0;
         System.out
            .println(
               "v5 token motor loaded: окно "
                  + this.IlIIIllll1lII1I1l1IIlI.llllll111I1ll1II1II1IIlIl
                  + ", префикс "
                  + this.IlIIIllll1lII1I1l1IIlI.IIlIllIllIl1
                  + ", словарь "
                  + this.IlIIIllll1lII1I1l1IIlI.Il1lllI1lI11Il
                  + ", слоёв "
                  + this.IlIIIllll1lII1I1l1IIlI.lIIll11Il1l111III1IlIlI11III.length
                  + ", сенса-константа "
                  + this.IlIIIllll1lII1I1l1IIlI.I1lIl111lIllIlllII1l1I1
                  + ", выбор из "
                  + this.IlIIIllll1lII1I1l1IIlI.lI11l1Il1l1llllIlIll
                  + " кусками по "
                  + this.IlIIIllll1lII1I1l1IIlI.IllIl1l111I11l11Il
                  + ", эталон сошёлся, "
                  + (System.currentTimeMillis() - this.I1IlI11II1lIIIl)
                  + " мс"
            );
      } catch (Exception var3) {
         Throwable var2 = var3 instanceof CompletionException && var3.getCause() != null ? var3.getCause() : var3;
         this.IlIIIllll1lII1I1l1IIlI = null;
         this.lIIIl111ll111III = true;
         System.out.println("v5 не смог загрузить token_motor.json: " + var2);
      }

      this.IIllIll1Ill = null;
      return this.IlIIIllll1lII1I1l1IIlI;
   }

   private void II1Il11l111II11IIl(int var1, Rotation var2) {
      this.II11Il1lI1l11I1I = var1;
      this.lI11IlIIllI111I1lllIlIl1l111 = var2;
   }

   private static double l1I1IIl111Il1l1l(double var0) {
      return 0.5 * var0 * (1.0 + I1I1lI111lII1(var0 / Math.sqrt(2.0)));
   }

   public static void lIIll1llIll11I11Il(Path var0) throws IOException {
      long var1 = System.currentTimeMillis();
      l1IIIIl1lII1IlIIIll1.l1lll11l1l var3 = l1IIIIl1lII1IlIIIll1.l1lll11l1l.UserSearchApi(var0);
      var3.lII1IlIll11();
      System.out
         .println(
            "v5 token motor: эталон сошёлся, окно "
               + var3.llllll111I1ll1II1II1IIlIl
               + ", префикс "
               + var3.IIlIllIllIl1
               + ", словарь "
               + var3.Il1lllI1lI11Il
               + ", сенса-константа "
               + var3.I1lIl111lIllIlllII1l1I1
               + ", "
               + (System.currentTimeMillis() - var1)
               + " мс"
         );
      int var4 = var3.llllll111I1ll1II1II1IIlIl;
      int var5 = var3.IIlIllIllIl1;
      double[][] var6 = new double[var4][];
      int[][] var7 = new int[var4][2];

      for (int var8 = 0; var8 < var4; var8++) {
         var6[var8] = var3.llIIIlllI1l111I1II1ll1ll11.lI1llIllll1I1lIIIlI1Il11ll1[var8];
         var7[var8] = var8 < var5
            ? (int[])var3.llIIIlllI1l111I1II1ll1ll11.I11IIlI111Il[var8].clone()
            : new int[]{var3.I111IIIIlllIl1IllIII, var3.I111IIIIlllIl1IllIII};
      }

      Random var18 = new Random(0L);
      double var9 = -1.0;
      double var11 = -1.0;

      for (int var13 = 0; var13 < 4; var13++) {
         long var14 = System.nanoTime();

         for (int var16 = 0; var16 < var3.lI11l1Il1l1llllIlIll; var16++) {
            if (var3.lII11lI1Ill1I) {
               var3.II1Il11l111II11IIl(II1Il11l111II11IIl(var7), var6, var3.IllIl1l111I11l11Il, true, var18);
            } else {
               var3.II1Il11l111II11IIl(II1Il11l111II11IIl(var7), var6, var3.lIIllI1IlIII1l, true, true, var18);
            }
         }

         double var20 = (System.nanoTime() - var14) / 1000000.0;
         if (var13 == 0) {
            var9 = var20;
         }

         var11 = var20;
      }

      int var19 = var3.lII11lI1Ill1I ? 2 * var3.IllIl1l111I11l11Il : var3.lIIllI1IlIII1l;
      System.out
         .println(
            "v5 одно решение ("
               + var3.lI11l1Il1l1llllIlIll
               + " x "
               + var19
               + " проходов, режим "
               + (var3.lII11lI1Ill1I ? "first" : "fill")
               + "): холодное "
               + String.format(Locale.ROOT, "%.0f", var9)
               + " мс, прогретое "
               + String.format(Locale.ROOT, "%.0f", var11)
               + " мс при бюджете "
               + var3.IllIl1l111I11l11Il * 50
               + " мс"
         );
   }

   private static double asinh(double var0) {
      return var0 >= 0.0 ? Math.log(var0 + Math.sqrt(var0 * var0 + 1.0)) : -Math.log(-var0 + Math.sqrt(var0 * var0 + 1.0));
   }

   private l1IIIIl1lII1IlIIIll1.II1Il11l111II11IIl l1lll11l1l(Rotation var1, LivingEntity var2) {
      Vec3d var3 = GC.player.getEyePos();
      Box var4 = var2.getBoundingBox();
      Vec3d var5 = var4.getCenter();
      double var6 = var5.x - var3.x;
      double var8 = var5.y - var3.y;
      double var10 = var5.z - var3.z;
      if (var6 * var6 + var8 * var8 + var10 * var10 < 1.0E-10) {
         return null;
      }

      l1IIIIl1lII1IlIIIll1.II1Il11l111II11IIl var12 = new l1IIIIl1lII1IlIIIll1.II1Il11l111II11IIl();
      var12.lIIl1I11llI1llI = var1.I1lIlI1lI11I1lIIII();
      var12.lIIII11l11Il1I = var1.lIl11l1I1lllI1I1l();
      var12.llIII1111ll1llIIll1111lI = Math.toDegrees(Math.atan2(-var6, var10));
      var12.III1II111IllI = Math.toDegrees(Math.atan2(-var8, Math.hypot(var6, var10)));
      var12.lllllII1l1I11IlI11l1lll = Math.sqrt(var6 * var6 + var8 * var8 + var10 * var10);
      double var13 = Double.MAX_VALUE;
      double var15 = -Double.MAX_VALUE;
      double var17 = Double.MAX_VALUE;
      double var19 = -Double.MAX_VALUE;

      for (int var21 = 0; var21 < 8; var21++) {
         double var22 = ((var21 & 1) == 0 ? var4.minX : var4.maxX) - var3.x;
         double var24 = ((var21 & 2) == 0 ? var4.minY : var4.maxY) - var3.y;
         double var26 = ((var21 & 4) == 0 ? var4.minZ : var4.maxZ) - var3.z;
         double var28 = Math.toDegrees(Math.atan2(-var22, var26));
         double var30 = Math.toDegrees(Math.atan2(-var24, Math.hypot(var22, var26)));
         if (Double.isFinite(var28) && Double.isFinite(var30)) {
            double var32 = MathHelper.wrapDegrees(var28 - var12.llIII1111ll1llIIll1111lI);
            double var34 = var30 - var12.III1II111IllI;
            var13 = Math.min(var13, var32);
            var15 = Math.max(var15, var32);
            var17 = Math.min(var17, var34);
            var19 = Math.max(var19, var34);
         }
      }

      if (var13 == Double.MAX_VALUE) {
         return null;
      }

      var12.lI1I111lII1lI1Il = var13;
      var12.I1lI1Ill11llIlI111l = var15;
      var12.lIII11I1lI1ll1llI1111l1ll = var17;
      var12.I1I1II1I1II11lII1ll = var19;
      return var12;
   }

   private static double I1lIIII1III1lIlIl1l(double var0, double var2, double var4) {
      return Math.max(var2, Math.min(var4, var0));
   }

   private void Il1II11Ill1Il11l1llIl11lIIIIl(int var1) {
      this.lll1II1lI1II11IlIlI = var1;
      this.II11Il1lI1l11I1I = Integer.MIN_VALUE;
      this.lI11IlIIllI111I1lllIlIl1l111 = null;
   }

   private static int __aetherealVaultGate() {
      return 23070;
   }

   public Rotation lIIIIl11l111IIIIl1lI1I11I() {
      if (__avt != 23070) {
         throw new IllegalStateException();
      }

      Rotation var1 = GA.I1IIIII1IIlIIllIlI1I1l1l1lIII();
      LivingEntity var2 = Aura.lIII11IlIIIlIIl1llllI11I.l1IlI11ll1l11II11();
      if (GC.player != null && var2 != null && var2.isAlive()) {
         l1IIIIl1lII1IlIIIll1.l1lll11l1l var3 = this.lIll1Il1111l1ll1l1Il();
         if (var3 == null) {
            return var1;
         }

         int var4 = GC.player.age;
         if (var4 == this.II11Il1lI1l11I1I && this.lI11IlIIllI111I1lllIlIl1l111 != null) {
            return this.lI11IlIIllI111I1lllIlIl1l111;
         }

         if (this.lll11l1ll11I1I11I1III1l1l111 != Integer.MIN_VALUE && var4 != this.lll11l1ll11I1I11I1III1l1l111 + 1) {
            this.CloudSocial(var2.getId());
         } else if (var2.getId() != this.lll1II1lI1II11IlIlI) {
            this.Il1II11Ill1Il11l1llIl11lIIIIl(var2.getId());
         }

         this.lll11l1ll11I1I11I1III1l1l111 = var4;
         this.IlIllI1lI11Ill11llII1111l();
         l1IIIIl1lII1IlIIIll1.II1Il11l111II11IIl var5 = this.l1lll11l1l(var1, var2);
         if (var5 == null) {
            this.II1Il11l111II11IIl(var4, var1);
            return var1;
         }

         this.II1Il11l111II11IIl(var5);
         if (this.I1IlllIIl1I1lll1l11I11ll1l1l < var3.l11IllI11IlIl1I1111llll1l + 3) {
            this.II1Il11l111II11IIl(var4, var1);
            return var1;
         }

         double[] var6 = new double[]{var1.I1lIlI1lI11I1lIIII(), var1.lIl11l1I1lllI1I1l()};
         double[] var7 = new double[6];
         double[] var8 = this.l1I1IlllIlI(var3, var6, var7);
         if (!l11II1IIl1IIlIll1IIl(var8)) {
            this.II1Il11l111II11IIl(var4, var1);
            return var1;
         }

         int[] var9;
         if (this.llIlII111lIIIllI1l11lll) {
            var9 = this.IIIII1lllIlIIlIl1111lll11l11l[this.I1l11II1ll++];
            this.llIlII111lIIIllI1l11lll = this.I1l11II1ll < this.IIIII1lllIlIIlIl1111lll11l11l.length;
         } else {
            var9 = this.II1Il11l111II11IIl(var3, var8, var6);
         }

         double var10 = var3.I1lIl111lIllIlllII1l1I1;
         Rotation var12 = var1.IlII1lII1lIIIll((float)(var9[0] * var10), (float)(var9[1] * var10));
         this.II1Il11l111II11IIl(var8, new int[]{var3.CosmeticsLoader(var9[0]), var3.CosmeticsLoader(var9[1])});
         System.arraycopy(var7, 0, this.Illl1II1l1IlIl1ll11l, 0, 6);
         this.Ill1I1ll1Il1I1l1I1IllIIII = var9[0] == 0 && var9[1] == 0 ? 0.0 : this.Ill1I1ll1Il1I1l1I1IllIIII + 1.0;
         this.II1Il11l111II11IIl(var4, var12);
         return var12;
      } else {
         this.reset();
         if (GC.player != null) {
            GC.player.setYaw(var1.I1lIlI1lI11I1lIIII());
            GC.player.setPitch(var1.lIl11l1I1lllI1I1l());
         }

         return var1;
      }
   }

   private int[] II1Il11l111II11IIl(l1IIIIl1lII1IlIIIll1.l1lll11l1l var1, double[] var2, double[] var3) {
      int var4 = var1.llllll111I1ll1II1II1IIlIl;
      int var5 = var1.IIlIllIllIl1;
      double[][] var6 = new double[var4][];
      int[][] var7 = new int[var4][2];

      for (int var8 = 0; var8 < var5; var8++) {
         if (var8 < this.IIlII11ll1lII11l1llllIlllIII) {
            int var9 = this.IIlII11ll1lII11l1llllIlllIII == var5 ? var8 : var8 - (var5 - this.IIlII11ll1lII11l1llllIlllIII);
            if (var9 >= 0) {
               var6[var8] = this.IIlIlIlI1lIlII1I1l1[var9];
               var7[var8] = (int[])this.IIlIIl1ll1lIl1ll111I[var9].clone();
               continue;
            }
         }

         var6[var8] = var1.IIIlll111l111(var2);
         var7[var8] = new int[]{var1.I111IIIIlllIl1IllIII, var1.I111IIIIlllIl1IllIII};
      }

      var6[var5] = var2;

      for (int var15 = var5 + 1; var15 < var4; var15++) {
         var6[var15] = var1.IIIlll111l111(var2);
      }

      for (int var16 = var5; var16 < var4; var16++) {
         var7[var16] = new int[]{var1.I111IIIIlllIl1IllIII, var1.I111IIIIlllIl1IllIII};
      }

      l1IIIIl1lII1IlIIIll1.II1Il11l111II11IIl var17 = this.I1II1Il1I1ll11Il1I1llI11(var1.l11IllI11IlIl1I1111llll1l);
      l1IIIIl1lII1IlIIIll1.II1Il11l111II11IIl var18 = this.I1II1Il1I1ll11Il1I1llI11(var1.l11IllI11IlIl1I1111llll1l + 1);
      long[] var10 = new long[var1.lI11l1Il1l1llllIlIll];

      for (int var11 = 0; var11 < var1.lI11l1Il1l1llllIlIll; var11++) {
         var10[var11] = this.IlI11lIIllI1IlIlIII111IIl11l.nextLong();
      }

      int[][][] var19 = new int[var1.lI11l1Il1l1llllIlIll][][];
      double[] var12 = new double[var1.lI11l1Il1l1llllIlIll];
      IntStream.range(0, var1.lI11l1Il1l1llllIlIll)
         .parallel()
         .forEach(
            var10x -> {
               Random var11x = new Random(var10[var10x]);
               int[][] var12x = var1.lII11lI1Ill1I
                  ? var1.II1Il11l111II11IIl(II1Il11l111II11IIl(var7), var6, var1.IllIl1l111I11l11Il, true, var11x)
                  : var1.II1Il11l111II11IIl(II1Il11l111II11IIl(var7), var6, var1.lIIllI1IlIII1l, true, true, var11x);
               int[][] var13x = new int[var1.IllIl1l111I11l11Il][2];
               double var14x = 0.0;
               double var16x = 0.0;

               for (int var18x = 0; var18x < var1.IllIl1l111I11l11Il; var18x++) {
                  var13x[var18x][0] = var1.II1Il11l111II11IIl(var12x[var5 + var18x][0], 0, var11x);
                  var13x[var18x][1] = var1.II1Il11l111II11IIl(var12x[var5 + var18x][1], 1, var11x);
                  var14x += var13x[var18x][0] * var1.I1lIl111lIllIlllII1l1I1;
                  var16x += var13x[var18x][1] * var1.I1lIl111lIllIlllII1l1I1;
               }

               var19[var10x] = var13x;
               var12[var10x] = l1IIIIl1lII1IlIIIll1.l1lll11l1l.II1Il11l111II11IIl(var1, var17, var18, var3, var14x, var16x);
            }
         );
      int var13 = 0;

      for (int var14 = 1; var14 < var1.lI11l1Il1l1llllIlIll; var14++) {
         if (var12[var14] < var12[var13]) {
            var13 = var14;
         }
      }

      int[][] var20 = var19[var13];
      this.IIIII1lllIlIIlIl1111lll11l11l = var20;
      this.I1l11II1ll = 1;
      this.llIlII111lIIIllI1l11lll = var20.length > 1;
      return var20[0];
   }

   private static l1IIIIl1lII1IlIIIll1.l1lll11l1l ll1lII11I1II1Il() throws IOException {
      for (Path var1 : I1llIl11I1I1lII11Il1Il1III) {
         if (Files.isRegularFile(var1)) {
            l1IIIIl1lII1IlIIIll1.l1lll11l1l var2 = l1IIIIl1lII1IlIIIll1.l1lll11l1l.UserSearchApi(var1);
            System.out.println("v5 token motor: " + var1.toAbsolutePath());
            return var2;
         }
      }

      InputStream var6 = l1IIIIl1lII1IlIIIll1.class.getClassLoader().getResourceAsStream("models/token_motor.json");
      if (var6 == null) {
         throw new IOException("token_motor.json не найден ни рядом с клиентом, ни в jar");
      }

      try (InputStreamReader var7 = new InputStreamReader(var6, StandardCharsets.UTF_8)) {
         return l1IIIIl1lII1IlIIIll1.l1lll11l1l.l1I1IlllIlI(var7);
      }
   }

   private static double I1I1lI111lII1(double var0) {
      double var2 = Math.abs(var0);
      double var4;
      if (var2 < 2.5) {
         double var6 = var2;
         double var8 = var2;
         double var10 = var2 * var2;

         for (int var12 = 1; var12 < 200; var12++) {
            var6 *= -var10 / var12;
            double var13 = var6 / (2 * var12 + 1);
            var8 += var13;
            if (Math.abs(var13) < 1.0E-17 * Math.abs(var8)) {
               break;
            }
         }

         var4 = 2.0 / Math.sqrt(Math.PI) * var8;
      } else {
         double var19 = var2 * var2;
         double var20 = var2;
         double var21 = var2;
         double var22 = 0.0;

         for (int var14 = 1; var14 < 400; var14++) {
            double var15 = var14 / 2.0;
            double var23 = var2 + var15 * var22;
            var22 = var23 == 0.0 ? 1.0E-300 : 1.0 / var23;
            var21 = var2 + var15 / var21;
            double var17 = var21 * var22;
            var20 *= var17;
            if (Math.abs(var17 - 1.0) < 1.0E-16) {
               break;
            }
         }

         double var24 = Math.exp(-var19) / Math.sqrt(Math.PI) / var20;
         var4 = 1.0 - var24;
      }

      return var0 < 0.0 ? -var4 : var4;
   }

   public void reset() {
      this.CloudSocial(Integer.MIN_VALUE);
   }

   private l1IIIIl1lII1IlIIIll1.II1Il11l111II11IIl I1II1Il1I1ll11Il1I1llI11(int var1) {
      return this.Illl1Il1IlI1II1lIl11l[Math.min(var1, this.I1IlllIIl1I1lll1l11I11ll1l1l - 1)];
   }

   private void CloudSocial(int var1) {
      l1IIIIl1lII1IlIIIll1.l1lll11l1l var2 = this.IlIIIllll1lII1I1l1IIlI;
      int var3 = var2 == null ? 16 : var2.IIlIllIllIl1;
      this.IIlIlIlI1lIlII1I1l1 = new double[var3][];
      this.IIlIIl1ll1lIl1ll111I = new int[var3][];
      this.IIlII11ll1lII11l1llllIlllIII = 0;
      Arrays.fill(this.Illl1Il1IlI1II1lIl11l, null);
      this.I1IlllIIl1I1lll1l11I11ll1l1l = 0;
      Arrays.fill(this.Illl1II1l1IlIl1ll11l, 0.0);
      this.Ill1I1ll1Il1I1l1I1IllIIII = 0.0;
      this.IIIII1lllIlIIlIl1111lll11l11l = null;
      this.I1l11II1ll = 0;
      this.llIlII111lIIIllI1l11lll = false;
      this.Ill111l1IIIll1ll1IllI = 1.0F;
      this.I1I11lI1lI1I1 = false;
      this.lll1II1lI1II11IlIlI = var1;
      this.lll11l1ll11I1I11I1III1l1l111 = Integer.MIN_VALUE;
      this.II11Il1lI1l11I1I = Integer.MIN_VALUE;
      this.lI11IlIIllI111I1lllIlIl1l111 = null;
   }

   private double[] l1I1IlllIlI(l1IIIIl1lII1IlIIIll1.l1lll11l1l var1, double[] var2, double[] var3) {
      int var4 = var1.l11IllI11IlIl1I1111llll1l;
      l1IIIIl1lII1IlIIIll1.II1Il11l111II11IIl var5 = this.I1II1Il1I1ll11Il1I1llI11(var4);
      l1IIIIl1lII1IlIIIll1.II1Il11l111II11IIl var6 = this.I1II1Il1I1ll11Il1I1llI11(var4 + 1);
      l1IIIIl1lII1IlIIIll1.II1Il11l111II11IIl var7 = this.I1II1Il1I1ll11Il1I1llI11(var4 + 2);
      double[] var8 = new double[]{
         GC.options.forwardKey.isPressed() ? 1.0 : 0.0,
         GC.options.backKey.isPressed() ? 1.0 : 0.0,
         GC.options.leftKey.isPressed() ? 1.0 : 0.0,
         GC.options.rightKey.isPressed() ? 1.0 : 0.0,
         GC.options.jumpKey.isPressed() ? 1.0 : 0.0,
         GC.player.isOnGround() ? 1.0 : 0.0,
         GC.player.isSprinting() ? 1.0 : 0.0,
         GC.player.isInSneakingPose() ? 1.0 : 0.0,
         GC.player.getAttackCooldownProgress(0.0F),
         MathHelper.clamp(GC.player.ticksSinceLastAttack, 0.0F, 50.0F),
         this.I1I11lI1lI1I1 ? 1.0 : 0.0
      };
      return l1IIIIl1lII1IlIIIll1.l1lll11l1l.II1Il11l111II11IIl(
         var1,
         var2,
         new double[]{var5.llIII1111ll1llIIll1111lI, var5.III1II111IllI},
         new double[]{var6.llIII1111ll1llIIll1111lI, var6.III1II111IllI},
         new double[]{var7.llIII1111ll1llIIll1111lI, var7.III1II111IllI},
         new double[]{var5.lI1I111lII1lI1Il, var5.lIII11I1lI1ll1llI1111l1ll, var5.I1lI1Ill11llIlI111l, var5.I1I1II1I1II11lII1ll},
         var5.lllllII1l1I11IlI11l1lll,
         var6.lllllII1l1I11IlI11l1lll,
         var8,
         this.Ill1I1ll1Il1I1l1I1IllIIII,
         this.Illl1II1l1IlIl1ll11l,
         var3
      );
   }

   private static boolean l11II1IIl1IIlIll1IIl(double[] var0) {
      for (double var4 : var0) {
         if (!Double.isFinite(var4)) {
            return false;
         }
      }

      return true;
   }

   private void II1Il11l111II11IIl(double[] var1, int[] var2) {
      int var3 = this.IlIIIllll1lII1I1l1IIlI.IIlIllIllIl1;
      if (this.IIlII11ll1lII11l1llllIlllIII < var3) {
         this.IIlIlIlI1lIlII1I1l1[this.IIlII11ll1lII11l1llllIlllIII] = var1;
         this.IIlIIl1ll1lIl1ll111I[this.IIlII11ll1lII11l1llllIlllIII] = var2;
         this.IIlII11ll1lII11l1llllIlllIII++;
      } else {
         System.arraycopy(this.IIlIlIlI1lIlII1I1l1, 1, this.IIlIlIlI1lIlII1I1l1, 0, var3 - 1);
         System.arraycopy(this.IIlIIl1ll1lIl1ll111I, 1, this.IIlIIl1ll1lIl1ll111I, 0, var3 - 1);
         this.IIlIlIlI1lIlII1I1l1[var3 - 1] = var1;
         this.IIlIIl1ll1lIl1ll111I[var3 - 1] = var2;
      }
   }

   public boolean lll1I11l1111II111IlIlI1Il() {
      if (__avt == 23070) {
         return this.lIll1Il1111l1ll1l1Il() != null;
      } else {
         throw new IllegalStateException();
      }
   }

   private void II1Il11l111II11IIl(l1IIIIl1lII1IlIIIll1.II1Il11l111II11IIl var1) {
      System.arraycopy(this.Illl1Il1IlI1II1lIl11l, 0, this.Illl1Il1IlI1II1lIl11l, 1, 7);
      this.Illl1Il1IlI1II1lIl11l[0] = var1;
      if (this.I1IlllIIl1I1lll1l11I11ll1l1l < 8) {
         this.I1IlllIIl1I1lll1l11I11ll1l1l++;
      }
   }

   private static int[][] II1Il11l111II11IIl(int[][] var0) {
      int[][] var1 = new int[var0.length][];

      for (int var2 = 0; var2 < var0.length; var2++) {
         var1[var2] = (int[])var0[var2].clone();
      }

      return var1;
   }

   private static double II1Il11l111II11IIl(double var0) {
      return ((var0 + 180.0) % 360.0 + 360.0) % 360.0 - 180.0;
   }

   public static final class II1Il11l111II11IIl {
      double lIIl1I11llI1llI;
      double lIIII11l11Il1I;
      double llIII1111ll1llIIll1111lI;
      double III1II111IllI;
      double lI1I111lII1lI1Il;
      double I1lI1Ill11llIlI111l;
      double lIII11I1lI1ll1llI1111l1ll;
      double I1I1II1I1II11lII1ll;
      double lllllII1l1I11IlI11l1lll;
      private static final int __avt = 0;

      private static int __aetherealVaultGate() {
         return 0;
      }
   }

   public static final class IllI1l1l1 {
      double[][] llI1l111l11IIII1llI11llII;
      double[] Il11lllIlllllI;
      double[][] l1111II111lIlIIII1ll1l;
      double[] IlIl11lll1l1Il;
      double[][] II11IIIlIIIlI;
      double[] III1lllIll;
      double[][] l11IIll1l1l1111IllllIlI;
      double[] II1l1II11lIII11Il;
      double[] l1lllllll1lI1l1lIlIl;
      double[] lIIIlIII11I1l;
      double[] IlIIl1llll1ll11llIIl1lIl1I;
      double[] I111III1IlllIl111IIII1l;
      private static final int __avt = 0;

      private static int __aetherealVaultGate() {
         return 0;
      }
   }

   public static final class l1I1IlllIlI {
      double[] Il11IIlIIIIllIl;
      double[] llIlIl1lIIlIlllI;
      double[] lI11l1I1lllIII111IIll1IlIl;
      double[] I1Ill11l1l;
      double[] l1111llI1llll1lII1;
      double lllllII1l1I11IlI11l1lll;
      double lI1IIIIIll;
      double[] I11Ill1llI1IlI11lI111ll11I1I;
      double I1lIl111lIllIlllII1l1I1;
      double Ill1I1ll1Il1I1l1I1IllIIII;
      double[] Illl1II1l1IlIl1ll11l;
      double[] III11l11Il1;
      double[] lI1I1llII11llllllI1IIIIIl;
      int[][] I11IIlI111Il;
      double[][] lI1llIllll1I1lIIIlI1Il11ll1;
      double[] IllIIIII111I1I1I;
      double[] ll1IIlII1Ill;
      int[][] I1Ill1l11I1lIIl1lllIlII;
      int[][] l1l1III1l1Il111l;
      double II1Il1llI1III11l1lII11111l11;
      int[][] l1111IIll11l1l;
      int[][] I1II1I11lI1ll1lIl111ll1lI;
      private static final int __avt = 0;

      private static int __aetherealVaultGate() {
         return 0;
      }
   }

   public static final class l1lll11l1l {
      int llllll111I1ll1II1II1IIlIl;
      int IIlIllIllIl1;
      int Il1lllI1lI11Il;
      int I111IIIIlllIl1IllIII;
      int lIIl11II11lIl1;
      int IlllIIlI111IIlll1II1I1lll1l1I1;
      int I1ll1lI111IIll1ll1I1lll111111l;
      int lII111111lI1lI11l1111lI1;
      int l1II1I1I1lII1lIllllIlI;
      int l11IllI11IlIl1I1111llll1l;
      int IllIl1l111I11l11Il;
      int lI11l1Il1l1llllIlIll;
      int lIIllI1IlIII1l;
      boolean lII11lI1Ill1I;
      double lIlIl1lllII;
      double Illl11Il1Il111lIIIll;
      double lI1IIl1IIlIl1l;
      double I1lIl111lIllIlllII1l1I1;
      int I1lIl1111l11I1l;
      int I1II1I11IIllIl11I1I1I1l1I11l;
      int l11lll1lI1I11;
      double[] Ill1l1I1llllII11ll11III;
      final Map<Integer, int[]>[] I1II11l1l1l1Il1l = new Map[]{new HashMap(), new HashMap()};
      double[][] I1l11Il1l1l111ll;
      double[][] I1Ill1;
      double[][] llI1111ll1I1I11I1;
      double[][] I1l1l1IIl1l11lII1111;
      double[] l1IlIll11lIll;
      double[][] l1l11l11l1IIII1I1lI;
      double[] IIll1I1lI1ll1l1I1lIlIlllIII;
      l1IIIIl1lII1IlIIIll1.IllI1l1l1[] lIIll11Il1l111III1IlIlI11III;
      double[] l1IllIl1III111lllIllI1I11I;
      double[] I11l111I11lIIl1lIIIllll1;
      double[][] l1111II111lIlIIII1ll1l;
      double[] IlIl11lll1l1Il;
      l1IIIIl1lII1IlIIIll1.l1I1IlllIlI llIIIlllI1l111I1II1ll1ll11;
      boolean[][] I1III1III1I11lI;
      private static final int __avt = 23070;

      double[] IIIlll111l111(double[] var1) {
         double[] var2 = new double[this.I1ll1lI111IIll1ll1I1lll111111l];
         System.arraycopy(var1, 0, var2, 0, this.lII111111lI1lI11l1111lI1);
         return var2;
      }

      int CosmeticsLoader(int var1) {
         if (__avt != 23070) {
            throw new IllegalStateException();
         }

         int var2 = Math.abs(var1);
         if (var2 <= this.I1lIl1111l11I1l) {
            return var1 + this.I1lIl1111l11I1l;
         }

         int var3 = 0;

         while (var3 + 1 < this.Ill1l1I1llllII11ll11III.length && this.Ill1l1I1llllII11ll11III[var3 + 1] <= var2) {
            var3++;
         }

         var3 = Math.max(0, Math.min(var3, this.l11lll1lI1I11 - 1));
         return var1 > 0 ? this.I1II1I11IIllIl11I1I1I1l1I11l + var3 : this.I1II1I11IIllIl11I1I1I1l1I11l + this.l11lll1lI1I11 + var3;
      }

      private void IlIlIl11IlI1l11llI1lII11I1I1() {
         if (this.I1l11Il1l1l111ll != null
            && this.lIIll11Il1l111III1IlIlI11III != null
            && this.l1111II111lIlIIII1ll1l != null
            && this.Ill1l1I1llllII11ll11III != null) {
            if (this.I1l11Il1l1l111ll.length != this.Il1lllI1lI11Il + 1 || this.I1l11Il1l1l111ll[0].length != this.lIIl11II11lIl1) {
               throw new IllegalStateException(
                  "эмбеддинг токенов "
                     + this.I1l11Il1l1l111ll.length
                     + "x"
                     + this.I1l11Il1l1l111ll[0].length
                     + ", ожидалось "
                     + (this.Il1lllI1lI11Il + 1)
                     + "x"
                     + this.lIIl11II11lIl1
               );
            }

            if (this.I1l1l1IIl1l11lII1111[0].length != this.I1ll1lI111IIll1ll1I1lll111111l
               || this.I1ll1lI111IIll1ll1I1lll111111l != this.lII111111lI1lI11l1111lI1 + this.l1II1I1I1lII1lIllllIlI) {
               throw new IllegalStateException("ширина контекста не сходится");
            }

            if (this.I1II1I11IIllIl11I1I1I1l1I11l + 2 * this.l11lll1lI1I11 != this.Il1lllI1lI11Il) {
               throw new IllegalStateException("словарь: " + this.I1II1I11IIllIl11I1I1I1l1I11l + " + 2*" + this.l11lll1lI1I11 + " != " + this.Il1lllI1lI11Il);
            }

            if (this.IllIl1l111I11l11Il < 2 && this.lI11l1Il1l1llllIlIll > 1) {
               throw new IllegalStateException("выбор из K требует кусков длиннее одного тика");
            }

            if (this.I1III1III1I11lI != null
               && this.I1III1III1I11lI[0] != null
               && this.I1III1III1I11lI[1] != null
               && this.I1III1III1I11lI[0].length == this.Il1lllI1lI11Il
               && this.I1III1III1I11lI[1].length == this.Il1lllI1lI11Il) {
               for (int var1 = 0; var1 < 2; var1++) {
                  boolean var2 = false;

                  for (boolean var6 : this.I1III1III1I11lI[var1]) {
                     var2 |= var6;
                  }

                  if (!var2) {
                     throw new IllegalStateException("носитель оси " + var1 + " пуст");
                  }
               }
            } else {
               throw new IllegalStateException("в файле нет носителя `support` на " + this.Il1lllI1lI11Il + " токенов");
            }
         } else {
            throw new IllegalStateException("в файле нет весов или словаря");
         }
      }

      static double II1Il11l111II11IIl(
         l1IIIIl1lII1IlIIIll1.l1lll11l1l var0,
         l1IIIIl1lII1IlIIIll1.II1Il11l111II11IIl var1,
         l1IIIIl1lII1IlIIIll1.II1Il11l111II11IIl var2,
         double[] var3,
         double var4,
         double var6
      ) {
         return II1Il11l111II11IIl(
            var0,
            new double[]{var1.llIII1111ll1llIIll1111lI, var1.III1II111IllI},
            new double[]{var2.llIII1111ll1llIIll1111lI, var2.III1II111IllI},
            new double[]{var1.lI1I111lII1lI1Il, var1.lIII11I1lI1ll1llI1111l1ll, var1.I1lI1Ill11llIlI111l, var1.I1I1II1I1II11lII1ll},
            var3,
            var4,
            var6
         );
      }

      private static double[] II1Il11l111II11IIl(double[] var0, double[] var1, double[] var2) {
         double var3 = 0.0;

         for (double var8 : var0) {
            var3 += var8;
         }

         var3 /= var0.length;
         double var13 = 0.0;

         for (double var10 : var0) {
            var13 += (var10 - var3) * (var10 - var3);
         }

         var13 /= var0.length;
         double var16 = 1.0 / Math.sqrt(var13 + 1.0E-5);
         double[] var18 = new double[var0.length];

         for (int var19 = 0; var19 < var0.length; var19++) {
            var18[var19] = (var0[var19] - var3) * var16 * var1[var19] + var2[var19];
         }

         return var18;
      }

      private static void II1Il11l111II11IIl(double var0, String var2) {
         if (!(var0 <= 1.0E-9)) {
            throw new IllegalStateException(
               "эталон не сошёлся: max|Δ| = " + var0 + " в '" + var2 + "', допуск 1.0E-9. Раскладка весов не та, что ожидает рантайм."
            );
         }
      }

      private static double[] l1IIIIl1lII1IlIIIll1(double[] var0) {
         double var1 = Double.NEGATIVE_INFINITY;

         for (double var6 : var0) {
            var1 = Math.max(var1, var6);
         }

         double[] var8 = new double[var0.length];
         double var9 = 0.0;

         for (int var10 = 0; var10 < var0.length; var10++) {
            var8[var10] = Math.exp(var0[var10] - var1);
            var9 += var8[var10];
         }

         for (int var11 = 0; var11 < var0.length; var11++) {
            var8[var11] /= var9;
         }

         return var8;
      }

      static l1IIIIl1lII1IlIIIll1.l1lll11l1l UserSearchApi(Path var0) throws IOException {
         try (BufferedReader var1 = Files.newBufferedReader(var0, StandardCharsets.UTF_8)) {
            return l1I1IlllIlI(var1);
         }
      }

      private static double[][] Animation(JsonReader var0) throws IOException {
         ArrayList var1 = new ArrayList();
         var0.beginArray();

         while (var0.hasNext()) {
            if (var0.peek() == JsonToken.BEGIN_ARRAY) {
               var1.add(MojangApi(var0));
            } else {
               var1.add(lIll1Il1lll111l11l1I1llllI(var0));
            }
         }

         var0.endArray();
         return var1.toArray(new double[0][]);
      }

      private static double[] IllI1l1l1(double[][] var0, double[] var1, double[] var2) {
         double[] var3 = new double[var0.length];

         for (int var4 = 0; var4 < var0.length; var4++) {
            double var5 = var2[var4];
            double[] var7 = var0[var4];

            for (int var8 = 0; var8 < var1.length; var8++) {
               var5 += var7[var8] * var1[var8];
            }

            var3[var4] = var5;
         }

         return var3;
      }

      int II1Il11l111II11IIl(int var1, int var2, Random var3) {
         if (var1 < this.I1II1I11IIllIl11I1I1I1l1I11l) {
            return var1 - this.I1lIl1111l11I1l;
         }

         int[] var4 = this.I1II11l1l1l1Il1l[var2].get(var1);
         if (var4 != null && var4.length > 0) {
            return var3 == null ? var4[0] : var4[var3.nextInt(var4.length)];
         }

         int var5 = var1 - this.I1II1I11IIllIl11I1I1I1l1I11l;
         byte var6 = 1;
         if (var5 >= this.l11lll1lI1I11) {
            var5 -= this.l11lll1lI1I11;
            var6 = -1;
         }

         return var6 * (int)Math.round(Math.sqrt(this.Ill1l1I1llllII11ll11III[var5] * this.Ill1l1I1llllII11ll11III[var5 + 1]));
      }

      private void lIIl11l111lIIl1ll(JsonReader var1) throws IOException {
         l1IIIIl1lII1IlIIIll1.l1I1IlllIlI var2 = new l1IIIIl1lII1IlIIIll1.l1I1IlllIlI();
         var1.beginObject();

         while (var1.hasNext()) {
            switch (var1.nextName()) {
               case "inputs":
                  var1.beginObject();

                  while (var1.hasNext()) {
                     switch (var1.nextName()) {
                        case "cam":
                           var2.Il11IIlIIIIllIl = MojangApi(var1);
                           break;
                        case "tgt_lag":
                           var2.llIlIl1lIIlIlllI = MojangApi(var1);
                           break;
                        case "tgt_lag1":
                           var2.lI11l1I1lllIII111IIll1IlIl = MojangApi(var1);
                           break;
                        case "tgt_lag2":
                           var2.I1Ill11l1l = MojangApi(var1);
                           break;
                        case "box":
                           var2.l1111llI1llll1lII1 = MojangApi(var1);
                           break;
                        case "dist":
                           var2.lllllII1l1I11IlI11l1lll = var1.nextDouble();
                           break;
                        case "dist_prev":
                           var2.lI1IIIIIll = var1.nextDouble();
                           break;
                        case "ctx11":
                           var2.I11Ill1llI1IlI11lI111ll11I1I = MojangApi(var1);
                           break;
                        case "mdpc":
                           var2.I1lIl111lIllIlllII1l1I1 = var1.nextDouble();
                           break;
                        case "since_zero":
                           var2.Ill1I1ll1Il1I1l1I1IllIIII = var1.nextDouble();
                           break;
                        case "slow":
                           var2.Illl1II1l1IlIl1ll11l = MojangApi(var1);
                           break;
                        default:
                           var1.skipValue();
                     }
                  }

                  var1.endObject();
                  break;
               case "context":
                  var2.III11l11Il1 = MojangApi(var1);
                  break;
               case "slow_out":
                  var2.lI1I1llII11llllllI1IIIIIl = MojangApi(var1);
                  break;
               case "tokens_in":
                  var2.I11IIlI111Il = IllI1l1l1(Animation(var1));
                  break;
               case "ctx_window":
                  var2.lI1llIllll1I1lIIIlI1Il11ll1 = Animation(var1);
                  break;
               case "logits_yaw_at_p":
                  var2.IllIIIII111I1I1I = MojangApi(var1);
                  break;
               case "logits_pitch_at_p":
                  var2.ll1IIlII1Ill = MojangApi(var1);
                  break;
               case "filled_greedy":
                  var2.I1Ill1l11I1lIIl1lllIlII = IllI1l1l1(Animation(var1));
                  break;
               case "decoded_first":
                  var2.l1l1III1l1Il111l = IllI1l1l1(Animation(var1));
                  break;
               case "plan_score":
                  var2.II1Il1llI1III11l1lII11111l11 = var1.nextDouble();
                  break;
               case "first_greedy":
                  var2.l1111IIll11l1l = IllI1l1l1(Animation(var1));
                  break;
               case "decoded_first_mode":
                  var2.I1II1I11lI1ll1lIl111ll1lI = IllI1l1l1(Animation(var1));
                  break;
               default:
                  var1.skipValue();
            }
         }

         var1.endObject();
         this.llIIIlllI1l111I1II1ll1ll11 = var2;
      }

      void lII1IlIll11() {
         l1IIIIl1lII1IlIIIll1.l1I1IlllIlI var1 = this.llIIIlllI1l111I1II1ll1ll11;
         if (var1 == null) {
            throw new IllegalStateException("в модели нет эталонного тика");
         }

         double[] var2 = new double[6];
         double[] var3 = II1Il11l111II11IIl(
            this,
            var1.Il11IIlIIIIllIl,
            var1.llIlIl1lIIlIlllI,
            var1.lI11l1I1lllIII111IIll1IlIl,
            var1.I1Ill11l1l,
            var1.l1111llI1llll1lII1,
            var1.lllllII1l1I11IlI11l1lll,
            var1.lI1IIIIIll,
            var1.I11Ill1llI1IlI11lI111ll11I1I,
            var1.Ill1I1ll1Il1I1l1I1IllIIII,
            var1.Illl1II1l1IlIl1ll11l,
            var2
         );
         II1Il11l111II11IIl(l1IIl11lI(var3, var1.III11l11Il1), "контекст");
         II1Il11l111II11IIl(l1IIl11lI(var2, var1.lI1I1llII11llllllI1IIIIIl), "EMA");
         double[][] var4 = this.II1Il11l111II11IIl(var1.I11IIlI111Il, var1.lI1llIllll1I1lIIIlI1Il11ll1);
         II1Il11l111II11IIl(l1IIl11lI(var4[this.IIlIllIllIl1 * 2], var1.IllIIIII111I1I1I), "логиты yaw");
         II1Il11l111II11IIl(l1IIl11lI(var4[this.IIlIllIllIl1 * 2 + 1], var1.ll1IIlII1Ill), "логиты pitch");
         int[][] var5 = this.II1Il11l111II11IIl(
            l1IIIIl1lII1IlIIIll1.II1Il11l111II11IIl(var1.I11IIlI111Il), var1.lI1llIllll1I1lIIIlI1Il11ll1, this.lIIllI1IlIII1l, false, false, null
         );

         for (int var6 = 0; var6 < this.llllll111I1ll1II1II1IIlIl; var6++) {
            for (int var7 = 0; var7 < 2; var7++) {
               if (var5[var6][var7] != var1.I1Ill1l11I1lIIl1lllIlII[var6][var7]) {
                  throw new IllegalStateException(
                     "эталон: заполнение разошлось в позиции "
                        + var6
                        + "/"
                        + var7
                        + ": "
                        + var5[var6][var7]
                        + " вместо "
                        + var1.I1Ill1l11I1lIIl1lllIlII[var6][var7]
                  );
               }
            }
         }

         double var15 = 0.0;
         double var8 = 0.0;

         for (int var10 = 0; var10 < this.IllIl1l111I11l11Il; var10++) {
            int var11 = this.II1Il11l111II11IIl(var5[this.IIlIllIllIl1 + var10][0], 0, null);
            int var12 = this.II1Il11l111II11IIl(var5[this.IIlIllIllIl1 + var10][1], 1, null);
            if (var11 != var1.l1l1III1l1Il111l[var10][0] || var12 != var1.l1l1III1l1Il111l[var10][1]) {
               throw new IllegalStateException("эталон: декод тика " + var10 + " разошёлся");
            }

            var15 += var11 * this.I1lIl111lIllIlllII1l1I1;
            var8 += var12 * this.I1lIl111lIllIlllII1l1I1;
         }

         double var16 = II1Il11l111II11IIl(
            this, var1.llIlIl1lIIlIlllI, var1.lI11l1I1lllIII111IIll1IlIl, var1.l1111llI1llll1lII1, var1.Il11IIlIIIIllIl, var15, var8
         );
         II1Il11l111II11IIl(Math.abs(var16 - var1.II1Il1llI1III11l1lII11111l11), "оценка плана");
         if (var1.l1111IIll11l1l == null) {
            if (this.lII11lI1Ill1I) {
               throw new IllegalStateException("файл требует режим first, но эталона для него нет");
            }
         } else {
            int[][] var17 = this.II1Il11l111II11IIl(
               l1IIIIl1lII1IlIIIll1.II1Il11l111II11IIl(var1.I11IIlI111Il), var1.lI1llIllll1I1lIIIlI1Il11ll1, this.IllIl1l111I11l11Il, false, null
            );

            for (int var13 = 0; var13 < this.IllIl1l111I11l11Il; var13++) {
               for (int var14 = 0; var14 < 2; var14++) {
                  if (var17[this.IIlIllIllIl1 + var13][var14] != var1.l1111IIll11l1l[var13][var14]) {
                     throw new IllegalStateException(
                        "эталон first: тик "
                           + var13
                           + "/"
                           + var14
                           + ": "
                           + var17[this.IIlIllIllIl1 + var13][var14]
                           + " вместо "
                           + var1.l1111IIll11l1l[var13][var14]
                     );
                  }
               }

               if (this.II1Il11l111II11IIl(var17[this.IIlIllIllIl1 + var13][0], 0, null) != var1.I1II1I11lI1ll1lIl111ll1lI[var13][0]
                  || this.II1Il11l111II11IIl(var17[this.IIlIllIllIl1 + var13][1], 1, null) != var1.I1II1I11lI1ll1lIl111ll1lI[var13][1]) {
                  throw new IllegalStateException("эталон first: декод тика " + var13 + " разошёлся");
               }
            }
         }
      }

      private static void II1Il11l111II11IIl(IlIIl1l1Ill1.l1I1IlllIlI var0) {
      }

      private double[] lI1IlIl1I11II111l11l(double[] var1) {
         double[] var2 = IllI1l1l1(this.I1l1l1IIl1l11lII1111, var1, this.l1IlIll11lIll);

         for (int var3 = 0; var3 < var2.length; var3++) {
            var2[var3] /= 1.0 + Math.exp(-var2[var3]);
         }

         return IllI1l1l1(this.l1l11l11l1IIII1I1lI, var2, this.IIll1I1lI1ll1l1I1lIlIlllIII);
      }

      private void I1I1lI111lII1(JsonReader var1) throws IOException {
         ArrayList var2 = new ArrayList();
         var1.beginObject();

         while (var1.hasNext()) {
            switch (var1.nextName()) {
               case "tok":
                  this.I1l11Il1l1l111ll = Animation(var1);
                  break;
               case "pos":
                  this.I1Ill1 = Animation(var1);
                  break;
               case "axis":
                  this.llI1111ll1I1I11I1 = Animation(var1);
                  break;
               case "ctx0_w":
                  this.I1l1l1IIl1l11lII1111 = Animation(var1);
                  break;
               case "ctx0_b":
                  this.l1IlIll11lIll = MojangApi(var1);
                  break;
               case "ctx2_w":
                  this.l1l11l11l1IIII1I1lI = Animation(var1);
                  break;
               case "ctx2_b":
                  this.IIll1I1lI1ll1l1I1lIlIlllIII = MojangApi(var1);
                  break;
               case "norm_w":
                  this.l1IllIl1III111lllIllI1I11I = MojangApi(var1);
                  break;
               case "norm_b":
                  this.I11l111I11lIIl1lIIIllll1 = MojangApi(var1);
                  break;
               case "out_w":
                  this.l1111II111lIlIIII1ll1l = Animation(var1);
                  break;
               case "out_b":
                  this.IlIl11lll1l1Il = MojangApi(var1);
                  break;
               case "layers":
                  var1.beginArray();

                  while (var1.hasNext()) {
                     l1IIIIl1lII1IlIIIll1.IllI1l1l1 var5 = new l1IIIIl1lII1IlIIIll1.IllI1l1l1();
                     var1.beginObject();

                     while (var1.hasNext()) {
                        switch (var1.nextName()) {
                           case "in_w":
                              var5.llI1l111l11IIII1llI11llII = Animation(var1);
                              break;
                           case "in_b":
                              var5.Il11lllIlllllI = MojangApi(var1);
                              break;
                           case "out_w":
                              var5.l1111II111lIlIIII1ll1l = Animation(var1);
                              break;
                           case "out_b":
                              var5.IlIl11lll1l1Il = MojangApi(var1);
                              break;
                           case "l1_w":
                              var5.II11IIIlIIIlI = Animation(var1);
                              break;
                           case "l1_b":
                              var5.III1lllIll = MojangApi(var1);
                              break;
                           case "l2_w":
                              var5.l11IIll1l1l1111IllllIlI = Animation(var1);
                              break;
                           case "l2_b":
                              var5.II1l1II11lIII11Il = MojangApi(var1);
                              break;
                           case "n1_w":
                              var5.l1lllllll1lI1l1lIlIl = MojangApi(var1);
                              break;
                           case "n1_b":
                              var5.lIIIlIII11I1l = MojangApi(var1);
                              break;
                           case "n2_w":
                              var5.IlIIl1llll1ll11llIIl1lIl1I = MojangApi(var1);
                              break;
                           case "n2_b":
                              var5.I111III1IlllIl111IIII1l = MojangApi(var1);
                              break;
                           default:
                              var1.skipValue();
                        }
                     }

                     var1.endObject();
                     var2.add(var5);
                  }

                  var1.endArray();
                  break;
               default:
                  var1.skipValue();
            }
         }

         var1.endObject();
         this.lIIll11Il1l111III1IlIlI11III = var2.toArray(new l1IIIIl1lII1IlIIIll1.IllI1l1l1[0]);
      }

      private static int IIl1IlII1III1IIl1IIl(double[] var0) {
         int var1 = 0;

         for (int var2 = 1; var2 < var0.length; var2++) {
            if (var0[var2] > var0[var1]) {
               var1 = var2;
            }
         }

         return var1;
      }

      int[][] II1Il11l111II11IIl(int[][] var1, double[][] var2, int var3, boolean var4, Random var5) {
         for (int var6 = 0; var6 < var3; var6++) {
            for (int var7 = 0; var7 < 2; var7++) {
               double[][] var8 = this.II1Il11l111II11IIl(var1, var2);
               double[] var9 = l1IIIIl1lII1IlIIIll1(this.l1IIl11lI(var8[(this.IIlIllIllIl1 + var6) * 2 + var7], var7));
               var1[this.IIlIllIllIl1 + var6][var7] = var4 ? l1I1IlllIlI(var9, var5) : IIl1IlII1III1IIl1IIl(var9);
            }
         }

         return var1;
      }

      double[][] II1Il11l111II11IIl(int[][] var1, double[][] var2) {
         int var3 = var1.length;
         int var4 = var3 * 2;
         int var5 = this.lIIl11II11lIl1;
         double[][] var6 = new double[var4][var5];

         for (int var7 = 0; var7 < var3; var7++) {
            double[] var8 = this.lI1IlIl1I11II111l11l(var2[var7]);

            for (int var9 = 0; var9 < 2; var9++) {
               double[] var10 = var6[var7 * 2 + var9];
               double[] var11 = this.I1l11Il1l1l111ll[var1[var7][var9]];
               double[] var12 = this.I1Ill1[var7];
               double[] var13 = this.llI1111ll1I1I11I1[var9];

               for (int var14 = 0; var14 < var5; var14++) {
                  var10[var14] = var11[var14] + var12[var14] + var13[var14] + var8[var14];
               }
            }
         }

         int var18 = var5 / this.IlllIIlI111IIlll1II1I1lll1l1I1;
         double var19 = 1.0 / Math.sqrt(var18);

         for (l1IIIIl1lII1IlIIIll1.IllI1l1l1 var24 : this.lIIll11Il1l111III1IlIlI11III) {
            double[][] var25 = new double[var4][var5];
            double[][] var15 = new double[var4][var5];
            double[][] var16 = new double[var4][var5];
            IntStream.range(0, var4)
               .parallel()
               .forEach(
                  var6x -> {
                     double[] var7x = IllI1l1l1(
                        var24.llI1l111l11IIII1llI11llII, II1Il11l111II11IIl(var6[var6x], var24.l1lllllll1lI1l1lIlIl, var24.lIIIlIII11I1l), var24.Il11lllIlllllI
                     );
                     System.arraycopy(var7x, 0, var25[var6x], 0, var5);
                     System.arraycopy(var7x, var5, var15[var6x], 0, var5);
                     System.arraycopy(var7x, 2 * var5, var16[var6x], 0, var5);
                  }
               );
            double[][] var17 = new double[var4][var5];
            IntStream.range(0, this.IlllIIlI111IIlll1II1I1lll1l1I1 * var4).parallel().forEach(var8x -> {
               int var9x = var8x / var4;
               int var10x = var8x % var4;
               int var11x = var9x * var18;
               double[] var12x = new double[var4];
               double var13x = Double.NEGATIVE_INFINITY;

               for (int var15x = 0; var15x < var4; var15x++) {
                  double var16x = 0.0;

                  for (int var18x = 0; var18x < var18; var18x++) {
                     var16x += var25[var10x][var11x + var18x] * var15[var15x][var11x + var18x];
                  }

                  var12x[var15x] = var16x * var19;
                  var13x = Math.max(var13x, var12x[var15x]);
               }

               double var21x = 0.0;

               for (int var17x = 0; var17x < var4; var17x++) {
                  var12x[var17x] = Math.exp(var12x[var17x] - var13x);
                  var21x += var12x[var17x];
               }

               for (int var22 = 0; var22 < var18; var22++) {
                  double var23 = 0.0;

                  for (int var20 = 0; var20 < var4; var20++) {
                     var23 += var12x[var20] * var16[var20][var11x + var22];
                  }

                  var17[var10x][var11x + var22] = var23 / var21x;
               }
            });
            IntStream.range(0, var4)
               .parallel()
               .forEach(
                  var4x -> {
                     double[] var5x = IllI1l1l1(var24.l1111II111lIlIIII1ll1l, var17[var4x], var24.IlIl11lll1l1Il);

                     for (int var6x = 0; var6x < var5; var6x++) {
                        var6[var4x][var6x] = var6[var4x][var6x] + var5x[var6x];
                     }

                     double[] var9x = IllI1l1l1(
                        var24.II11IIIlIIIlI, II1Il11l111II11IIl(var6[var4x], var24.IlIIl1llll1ll11llIIl1lIl1I, var24.I111III1IlllIl111IIII1l), var24.III1lllIll
                     );

                     for (int var7x = 0; var7x < var9x.length; var7x++) {
                        var9x[var7x] = l1IIIIl1lII1IlIIIll1.l1I1IIl111Il1l1l(var9x[var7x]);
                     }

                     double[] var10x = IllI1l1l1(var24.l11IIll1l1l1111IllllIlI, var9x, var24.II1l1II11lIII11Il);

                     for (int var8x = 0; var8x < var5; var8x++) {
                        var6[var4x][var8x] = var6[var4x][var8x] + var10x[var8x];
                     }
                  }
               );
         }

         double[][] var21 = new double[var4][];
         IntStream.range(0, var4)
            .parallel()
            .forEach(
               var3x -> var21[var3x] = IllI1l1l1(
                  this.l1111II111lIlIIII1ll1l,
                  II1Il11l111II11IIl(var6[var3x], this.l1IllIl1III111lllIllI1I11I, this.I11l111I11lIIl1lIIIllll1),
                  this.IlIl11lll1l1Il
               )
            );
         return var21;
      }

      private static double[] MojangApi(JsonReader var0) throws IOException {
         var0.beginArray();
         double[] var1 = lIll1Il1lll111l11l1I1llllI(var0);
         var0.endArray();
         return var1;
      }

      static double II1Il11l111II11IIl(
         l1IIIIl1lII1IlIIIll1.l1lll11l1l var0, double[] var1, double[] var2, double[] var3, double[] var4, double var5, double var7
      ) {
         double var9 = l1IIIIl1lII1IlIIIll1.II1Il11l111II11IIl(var1[0] - var2[0]);
         double var11 = var1[1] - var2[1];
         int var13 = var0.IllIl1l111I11l11Il - 1 + var0.l11IllI11IlIl1I1111llll1l;
         double var14 = l1IIIIl1lII1IlIIIll1.II1Il11l111II11IIl(var1[0] + var13 * var9 - (var4[0] + var5));
         double var16 = var1[1] + var13 * var11 - l1IIIIl1lII1IlIIIll1.I1lIIII1III1lIlIl1l(var4[1] + var7, -90.0, 90.0);
         double var18 = 0.5 * (var3[0] + var3[2]);
         double var20 = 0.5 * (var3[1] + var3[3]);
         double var22 = Math.max(0.5 * (var3[2] - var3[0]), 0.001);
         double var24 = Math.max(0.5 * (var3[3] - var3[1]), 0.001);
         return Math.max(Math.abs((-var14 - var18) / var22), Math.abs((-var16 - var20) / var24));
      }

      private double[] l1IIl11lI(double[] var1, int var2) {
         if (__avt == 23070) {
            double[] var3 = (double[])var1.clone();
            boolean[] var4 = this.I1III1III1I11lI[var2];

            for (int var5 = 0; var5 < var3.length; var5++) {
               if (!var4[var5]) {
                  var3[var5] = Double.NEGATIVE_INFINITY;
               }
            }

            return var3;
         } else {
            throw new IllegalStateException();
         }
      }

      private static double l1IIl11lI(double[] var0, double[] var1) {
         if (var0.length != var1.length) {
            return Double.POSITIVE_INFINITY;
         }

         double var2 = 0.0;

         for (int var4 = 0; var4 < var0.length; var4++) {
            var2 = Math.max(var2, Math.abs(var0[var4] - var1[var4]));
         }

         return var2;
      }

      int[][] II1Il11l111II11IIl(int[][] var1, double[][] var2, int var3, boolean var4, boolean var5, Random var6) {
         int var7 = var1.length;
         int var8 = var7 * 2;

         for (int var9 = 0; var9 < Math.max(1, var3); var9++) {
            int var10 = 0;

            for (int var11 = 0; var11 < var8; var11++) {
               if (var1[var11 / 2][var11 % 2] == this.I111IIIIlllIl1IllIII) {
                  var10++;
               }
            }

            if (var10 == 0) {
               break;
            }

            double[][] var22 = this.II1Il11l111II11IIl(var1, var2);
            int[] var12 = new int[var8];
            double[] var13 = new double[var8];

            for (int var14 = 0; var14 < var8; var14++) {
               boolean var15 = var1[var14 / 2][var14 % 2] == this.I111IIIIlllIl1IllIII;
               double[] var16 = l1IIIIl1lII1IlIIIll1(this.l1IIl11lI(var22[var14], var14 % 2));
               var12[var14] = var5 ? l1I1IlllIlI(var16, var6) : IIl1IlII1III1IIl1IIl(var16);
               var13[var14] = !var15 ? -1.0 : (var4 ? var6.nextDouble() : var16[var12[var14]]);
            }

            int var24 = Math.min(Math.max(1, (int)Math.ceil((double)var10 / Math.max(1, var3))), var10);
            boolean[] var25 = new boolean[var8];

            for (int var26 = 0; var26 < var24; var26++) {
               int var17 = -1;

               for (int var18 = 0; var18 < var8; var18++) {
                  if (!var25[var18] && var13[var18] >= 0.0 && (var17 < 0 || var13[var18] > var13[var17])) {
                     var17 = var18;
                  }
               }

               if (var17 < 0) {
                  break;
               }

               var25[var17] = true;
               var1[var17 / 2][var17 % 2] = var12[var17];
            }
         }

         boolean var19 = false;

         for (int var20 = 0; var20 < var8; var20++) {
            if (var1[var20 / 2][var20 % 2] == this.I111IIIIlllIl1IllIII) {
               var19 = true;
               break;
            }
         }

         if (var19) {
            double[][] var21 = this.II1Il11l111II11IIl(var1, var2);

            for (int var23 = 0; var23 < var8; var23++) {
               if (var1[var23 / 2][var23 % 2] == this.I111IIIIlllIl1IllIII) {
                  var1[var23 / 2][var23 % 2] = IIl1IlII1III1IIl1IIl(this.l1IIl11lI(var21[var23], var23 % 2));
               }
            }
         }

         return var1;
      }

      private void I1l11IIlIIIll1l1lI1II(JsonReader var1) throws IOException {
         var1.beginObject();

         while (var1.hasNext()) {
            String var2 = var1.nextName();
            int var3 = "yaw".equals(var2) ? 0 : 1;
            var1.beginObject();

            while (var1.hasNext()) {
               int var4 = Integer.parseInt(var1.nextName());
               double[] var5 = MojangApi(var1);
               int[] var6 = new int[var5.length];

               for (int var7 = 0; var7 < var5.length; var7++) {
                  var6[var7] = (int)Math.round(var5[var7]);
               }

               this.I1II11l1l1l1Il1l[var3].put(var4, var6);
            }

            var1.endObject();
         }

         var1.endObject();
      }

      private static int l1I1IlllIlI(double[] var0, Random var1) {
         double var2 = var1.nextDouble();
         double var4 = 0.0;

         for (int var6 = 0; var6 < var0.length; var6++) {
            var4 += var0[var6];
            if (var2 < var4) {
               return var6;
            }
         }

         return var0.length - 1;
      }

      private static int[][] IllI1l1l1(double[][] var0) {
         int[][] var1 = new int[var0.length][];

         for (int var2 = 0; var2 < var0.length; var2++) {
            var1[var2] = new int[var0[var2].length];

            for (int var3 = 0; var3 < var0[var2].length; var3++) {
               var1[var2][var3] = (int)Math.round(var0[var2][var3]);
            }
         }

         return var1;
      }

      private static int __aetherealVaultGate() {
         return 23070;
      }

      private void l1I1IlllIlI(JsonReader var1) throws IOException {
         var1.beginObject();

         while (var1.hasNext()) {
            switch (var1.nextName()) {
               case "window":
                  this.llllll111I1ll1II1II1IIlIl = var1.nextInt();
                  break;
               case "prefix":
                  this.IIlIllIllIl1 = var1.nextInt();
                  break;
               case "vocab":
                  this.Il1lllI1lI11Il = var1.nextInt();
                  break;
               case "mask_id":
                  this.I111IIIIlllIl1IllIII = var1.nextInt();
                  break;
               case "d_model":
                  this.lIIl11II11lIl1 = var1.nextInt();
                  break;
               case "n_head":
                  this.IlllIIlI111IIlll1II1I1lll1l1I1 = var1.nextInt();
                  break;
               case "n_ctx":
                  this.I1ll1lI111IIll1ll1I1lll111111l = var1.nextInt();
                  break;
               case "n_ctx_exo":
                  this.lII111111lI1lI11l1111lI1 = var1.nextInt();
                  break;
               case "n_ctx_endo":
                  this.l1II1I1I1lII1lIllllIlI = var1.nextInt();
                  break;
               case "latency":
                  this.l11IllI11IlIl1I1111llll1l = var1.nextInt();
                  break;
               case "exec_k":
                  this.IllIl1l111I11l11Il = var1.nextInt();
                  break;
               case "best_of":
                  this.lI11l1Il1l1llllIlIll = var1.nextInt();
                  break;
               case "steps_fill":
                  this.lIIllI1IlIII1l = var1.nextInt();
                  break;
               case "fill_mode":
                  this.lII11lI1Ill1I = "first".equals(var1.nextString());
                  break;
               case "mdpc":
                  this.I1lIl111lIllIlllII1l1I1 = var1.nextDouble();
                  break;
               case "vocab_n_named":
                  this.I1lIl1111l11I1l = var1.nextInt();
                  break;
               case "vocab_n_named_tok":
                  this.I1II1I11IIllIl11I1I1I1l1I11l = var1.nextInt();
                  break;
               case "vocab_n_bucket":
                  this.l11lll1lI1I11 = var1.nextInt();
                  break;
               case "vocab_edges":
                  this.Ill1l1I1llllII11ll11III = MojangApi(var1);
                  break;
               case "ema":
                  var1.beginObject();

                  while (var1.hasNext()) {
                     switch (var1.nextName()) {
                        case "a8":
                           this.lIlIl1lllII = var1.nextDouble();
                           break;
                        case "a32":
                           this.Illl11Il1Il111lIIIll = var1.nextDouble();
                           break;
                        case "a16":
                           this.lI1IIl1IIlIl1l = var1.nextDouble();
                           break;
                        default:
                           var1.skipValue();
                     }
                  }

                  var1.endObject();
                  break;
               default:
                  var1.skipValue();
            }
         }

         var1.endObject();
      }

      private static double[] lIll1Il1lll111l11l1I1llllI(JsonReader var0) throws IOException {
         double[] var1 = new double[32];
         int var2 = 0;

         while (var0.hasNext()) {
            if (var2 == var1.length) {
               var1 = Arrays.copyOf(var1, var2 * 2);
            }

            var1[var2++] = var0.nextDouble();
         }

         return Arrays.copyOf(var1, var2);
      }

      static l1IIIIl1lII1IlIIIll1.l1lll11l1l l1I1IlllIlI(Reader var0) throws IOException {
         l1IIIIl1lII1IlIIIll1.l1lll11l1l var1 = new l1IIIIl1lII1IlIIIll1.l1lll11l1l();
         JsonReader var2 = new JsonReader(var0);

         try {
            var2.beginObject();

            while (var2.hasNext()) {
               switch (var2.nextName()) {
                  case "format":
                     String var5 = var2.nextString();
                     if (!"neurotest-token-motor-v2".equals(var5)) {
                        throw new IllegalStateException("формат '" + var5 + "', ожидался 'neurotest-token-motor-v2'");
                     }
                     break;
                  case "config":
                     var1.l1I1IlllIlI(var2);
                     break;
                  case "decode_pools":
                     var1.I1l11IIlIIIll1l1lI1II(var2);
                     break;
                  case "support":
                     var1.Ill111IlI11l(var2);
                     break;
                  case "weights":
                     var1.I1I1lI111lII1(var2);
                     break;
                  case "golden":
                     var1.lIIl11l111lIIl1ll(var2);
                     break;
                  default:
                     var2.skipValue();
               }
            }

            var2.endObject();
         } catch (Throwable var7) {
            try {
               var2.close();
            } catch (Throwable var6) {
               var7.addSuppressed(var6);
            }

            throw var7;
         }

         var2.close();
         var1.IlIlIl11IlI1l11llI1lII11I1I1();
         return var1;
      }

      static double[] II1Il11l111II11IIl(
         l1IIIIl1lII1IlIIIll1.l1lll11l1l var0,
         double[] var1,
         double[] var2,
         double[] var3,
         double[] var4,
         double[] var5,
         double var6,
         double var8,
         double[] var10,
         double var11,
         double[] var13,
         double[] var14
      ) {
         double var15 = l1IIIIl1lII1IlIIIll1.II1Il11l111II11IIl(var2[0] - var3[0]);
         double var17 = var2[1] - var3[1];
         var14[0] = var0.lIlIl1lllII * var15 + (1.0 - var0.lIlIl1lllII) * var13[0];
         var14[1] = var0.lIlIl1lllII * var17 + (1.0 - var0.lIlIl1lllII) * var13[1];
         var14[2] = var0.Illl11Il1Il111lIIIll * var15 + (1.0 - var0.Illl11Il1Il111lIIIll) * var13[2];
         var14[3] = var0.Illl11Il1Il111lIIIll * var17 + (1.0 - var0.Illl11Il1Il111lIIIll) * var13[3];
         var14[4] = var0.lI1IIl1IIlIl1l * Math.abs(var15) + (1.0 - var0.lI1IIl1IIlIl1l) * var13[4];
         var14[5] = var0.lI1IIl1IIlIl1l * Math.abs(var17) + (1.0 - var0.lI1IIl1IIlIl1l) * var13[5];
         double var19 = l1IIIIl1lII1IlIIIll1.II1Il11l111II11IIl(var3[0] - var4[0]);
         double var21 = var3[1] - var4[1];
         double var23 = 0.5 * (var5[2] - var5[0]);
         double var25 = 0.5 * (var5[3] - var5[1]);
         double[] var27 = new double[var0.I1ll1lI111IIll1ll1I1lll111111l];
         int var28 = 0;
         var27[var28++] = l1IIIIl1lII1IlIIIll1.asinh(var15);
         var27[var28++] = l1IIIIl1lII1IlIIIll1.asinh(var17);
         var27[var28++] = l1IIIIl1lII1IlIIIll1.asinh(var15 - var19);
         var27[var28++] = l1IIIIl1lII1IlIIIll1.asinh(var17 - var21);
         var27[var28++] = l1IIIIl1lII1IlIIIll1.asinh(var23);
         var27[var28++] = l1IIIIl1lII1IlIIIll1.asinh(var25);
         var27[var28++] = Math.log1p(var6);
         var27[var28++] = l1IIIIl1lII1IlIIIll1.I1lIIII1III1lIlIl1l(var6 - var8, -2.0, 2.0);
         var27[var28++] = Math.log(var0.I1lIl111lIllIlllII1l1I1);

         for (double var32 : var10) {
            var27[var28++] = var32;
         }

         for (int var89 = 0; var89 < 6; var89++) {
            var27[var28++] = l1IIIIl1lII1IlIIIll1.asinh(var14[var89]);
         }

         double var90 = l1IIIIl1lII1IlIIIll1.II1Il11l111II11IIl(var2[0] - var1[0]);
         double var91 = var2[1] - var1[1];
         double var33 = var90 + (var0.l11IllI11IlIl1I1111llll1l + 1) * var15;
         double var35 = var91 + (var0.l11IllI11IlIl1I1111llll1l + 1) * var17;
         double var37 = Math.max(Math.hypot(var90, var91), 1.0E-6);
         double var39 = 0.5 * (var5[0] + var5[2]);
         double var41 = 0.5 * (var5[1] + var5[3]);
         double var43 = Math.max(var23, 0.001);
         double var45 = Math.max(var25, 0.001);
         double var47 = l1IIIIl1lII1IlIIIll1.I1lIIII1III1lIlIl1l((-var90 - var39) / var43, -4.0, 4.0);
         double var49 = l1IIIIl1lII1IlIIIll1.I1lIIII1III1lIlIl1l((-var91 - var41) / var45, -4.0, 4.0);
         double var51 = Math.max(Math.abs(var47), Math.abs(var49));
         double var53 = 1.0 / (1.0 + Math.exp(-6.0 * (1.0 - var51)));
         double var55 = -var15 / var43;
         double var57 = -var17 / var45;
         double var59 = Math.max(1.0 - var47 * (var55 >= 0.0 ? 1.0 : -1.0), 0.0);
         double var61 = Math.max(1.0 - var49 * (var57 >= 0.0 ? 1.0 : -1.0), 0.0);
         double var63 = Math.min(var59 / Math.max(Math.abs(var55), 1.0E-4), var61 / Math.max(Math.abs(var57), 1.0E-4));
         var63 = l1IIIIl1lII1IlIIIll1.I1lIIII1III1lIlIl1l(var63, 0.0, 400.0);
         var27[var28++] = l1IIIIl1lII1IlIIIll1.asinh(var90);
         var27[var28++] = l1IIIIl1lII1IlIIIll1.asinh(var91);
         var27[var28++] = l1IIIIl1lII1IlIIIll1.asinh(var33);
         var27[var28++] = l1IIIIl1lII1IlIIIll1.asinh(var35);
         var27[var28++] = l1IIIIl1lII1IlIIIll1.asinh(var37);
         var27[var28++] = var90 / var37;
         var27[var28++] = var91 / var37;
         var27[var28++] = var47;
         var27[var28++] = var49;
         var27[var28++] = var53;
         var27[var28++] = Math.tanh(var63 / 8.0);
         var27[var28++] = 1.0 / (1.0 + var63);
         var27[var28++] = var1[1] / 90.0;
         var27[var28++] = (90.0 - Math.abs(var1[1])) / 90.0;
         var27[var28++] = Math.tanh(var11 / 32.0);
         var27[var28] = 1.0;
         return var27;
      }

      private void Ill111IlI11l(JsonReader var1) throws IOException {
         this.I1III1III1I11lI = new boolean[2][];
         var1.beginObject();

         while (var1.hasNext()) {
            String var2 = var1.nextName();
            int var3 = var2.equals("yaw") ? 0 : (var2.equals("pitch") ? 1 : -1);
            double[] var4 = MojangApi(var1);
            if (var3 >= 0) {
               this.I1III1III1I11lI[var3] = new boolean[var4.length];

               for (int var5 = 0; var5 < var4.length; var5++) {
                  this.I1III1III1I11lI[var3][var5] = var4[var5] > 0.5;
               }
            }
         }

         var1.endObject();
      }
   }
}
