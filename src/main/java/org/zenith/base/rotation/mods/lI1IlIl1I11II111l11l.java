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
import java.util.List;
import java.util.Locale;
import java.util.Random;
import java.util.concurrent.CompletableFuture;
import java.util.concurrent.CompletionException;
import net.minecraft.entity.LivingEntity;
import net.minecraft.util.math.Box;
import net.minecraft.util.math.MathHelper;
import net.minecraft.util.math.Vec3d;
import org.zenith.I1l1I1II1ll1ll1111;
import org.zenith.II1lIIllI1l1IIlIIII;
import org.zenith.Rotation;
import org.zenith.client.modules.impl.combat.Aura;

public final class lI1IlIl1I11II111l11l extends I1l1I1II1ll1ll1111 {
   private static final int llII1lIll1l = Integer.MIN_VALUE;
   private static final String llllIIIIIl11lI111I11II1lI = "motor.json";
   private static final String III1I1I11 = "models/motor.json";
   private static final List<Path> lI11Il11I = List.of(Path.of("motor.json"), Path.of("models", "motor.json"), Path.of("..", "models", "motor.json"));
   private static final String Il1IlI11II = "neurotest-motor-v1";
   private static final int I1l1II1Illll11IIIl1IlI11l11 = 47;
   private static final int lIlll1I111 = 11;
   private static final double lIIIllII1I1llIIllIIlII = 1.0E-9;
   private static final double ll1lI1ll111 = 1.0;
   private static final boolean Ill11I111IIl1 = false;
   private static final double lllII1l11IIl = 0.0;
   private static final double ll1II1lII1Ill1I11ll11 = 0.35;
   private static final double lllllI1l11111l11Il = 20.0;
   private static final boolean lI1IlII1I1IllllI = false;
   private static final int Il11lIIIl1l111I111I = 8;
   private lI1IlIl1I11II111l11l.l1IIl11lI lIIIlI11llI1I1IIIIIlllI;
   private boolean lIIIl111ll111III;
   private CompletableFuture<lI1IlIl1I11II111l11l.l1IIl11lI> IIllIll1Ill;
   private long I1IlI11II1lIIIl;
   private final Random lII1llII1III1 = new Random();
   private double[][] l1Illl1l1IIl;
   private final lI1IlIl1I11II111l11l.II1Il11l111II11IIl[] II111l1lI11IlllI1 = new lI1IlIl1I11II111l11l.II1Il11l111II11IIl[8];
   private int I1IlllIIl1I1lll1l11I11ll1l1l;
   private final double[] lII1IlI1lII = new double[2];
   private final double[] l1lIl1I1ll11llI111l11l1lll = new double[2];
   private final double[] l11IlI11llI1l1l1I1lIIlIl1III = new double[2];
   private final double[] I11ll11I111llllIlI1II11l1lIl = new double[2];
   private final double[] llI1l11III1IlII1l11Il1 = new double[2];
   private final double[] l1I1l1I1llIII1I1lIlI1 = new double[2];
   private final double[] lI111Ill1I11l1I = new double[2];
   private float Ill111l1IIIll1ll1IllI = 1.0F;
   private boolean I1I11lI1lI1I1;
   private int lll1II1lI1II11IlIlI = Integer.MIN_VALUE;
   private int lll11l1ll11I1I11I1III1l1l111 = Integer.MIN_VALUE;
   private int II11Il1lI1l11I1I = Integer.MIN_VALUE;
   private Rotation lI11IlIIllI111I1lllIlIl1l111;
   float offset = 0.0F;
   private static final int __avt = __aetherealVaultGate();

   public void reset() {
      this.lIll1Il1lll111l11l1I1llllI(Integer.MIN_VALUE, 0);
   }

   private void Il1II11Ill1Il11l1llIl11lIIIIl(int var1) {
      this.lll1II1lI1II11IlIlI = var1;
      this.II11Il1lI1l11I1I = Integer.MIN_VALUE;
      this.lI11IlIIllI111I1lllIlIl1l111 = null;
   }

   private static lI1IlIl1I11II111l11l.l1IIl11lI l1IlIIllIIl1I1IlII1ll1III1I11() throws IOException {
      for (Path var1 : lI11Il11I) {
         if (Files.isRegularFile(var1)) {
            lI1IlIl1I11II111l11l.l1IIl11lI var2 = lI1IlIl1I11II111l11l.l1IIl11lI.NetRegionManager(var1);
            System.out.println("v4 motor: " + var1.toAbsolutePath());
            return var2;
         }
      }

      InputStream var6 = lI1IlIl1I11II111l11l.class.getClassLoader().getResourceAsStream("models/motor.json");
      if (var6 == null) {
         throw new IOException("motor.json не найден ни рядом с клиентом, ни в jar");
      }

      try (InputStreamReader var7 = new InputStreamReader(var6, StandardCharsets.UTF_8)) {
         return lI1IlIl1I11II111l11l.l1IIl11lI.II1Il11l111II11IIl(var7);
      }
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

   private static double II1Il11l111II11IIl(double var0) {
      return MathHelper.wrapDegrees((float)var0);
   }

   private static double I1l11IIlIIIll1l1lI1II(double var0) {
      return 1.0 / (1.0 + Math.exp(-var0));
   }

   private void lIll1Il1lll111l11l1I1llllI(int var1, int var2) {
      lI1IlIl1I11II111l11l.l1IIl11lI var3 = this.lIIIlI11llI1I1IIIIIlllI;
      this.l1Illl1l1IIl = var3 == null ? null : new double[var3.layers][var3.IlIIl1Ill1II11l1];
      Arrays.fill(this.II111l1lI11IlllI1, null);
      this.I1IlllIIl1I1lll1l11I11ll1l1l = 0;
      Arrays.fill(this.lII1IlI1lII, 0.0);
      Arrays.fill(this.l1lIl1I1ll11llI111l11l1lll, 0.0);
      Arrays.fill(this.l11IlI11llI1l1l1I1lIIlIl1III, 0.0);
      Arrays.fill(this.I11ll11I111llllIlI1II11l1lIl, 0.0);
      Arrays.fill(this.llI1l11III1IlII1l11Il1, 0.0);
      Arrays.fill(this.l1I1l1I1llIII1I1lIlI1, 0.0);
      Arrays.fill(this.lI111Ill1I11l1I, 0.0);
      this.Ill111l1IIIll1ll1IllI = 1.0F;
      this.I1I11lI1lI1I1 = false;
      this.lll1II1lI1II11IlIlI = var1;
      this.lll11l1ll11I1I11I1III1l1l111 = Integer.MIN_VALUE;
      this.II11Il1lI1l11I1I = Integer.MIN_VALUE;
      this.lI11IlIIllI111I1lllIlIl1l111 = null;
   }

   private static int __aetherealVaultGate() {
      return 23070;
   }

   private lI1IlIl1I11II111l11l.l1IIl11lI lII1II11IIIII1() {
      if (this.lIIIlI11llI1I1IIIIIlllI != null || this.lIIIl111ll111III) {
         return this.lIIIlI11llI1I1IIIIIlllI;
      }

      if (this.IIllIll1Ill == null) {
         this.I1IlI11II1lIIIl = System.currentTimeMillis();
         this.IIllIll1Ill = CompletableFuture.supplyAsync(() -> {
            try {
               lI1IlIl1I11II111l11l.l1IIl11lI var0 = l1IlIIllIIl1I1IlII1ll1III1I11();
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
         this.lIIIlI11llI1I1IIIIIlllI = this.IIllIll1Ill.join();
         this.l1Illl1l1IIl = new double[this.lIIIlI11llI1I1IIIIIlllI.layers][this.lIIIlI11llI1I1IIIIIlllI.IlIIl1Ill1II11l1];
         System.out
            .println(
               "v4 motor loaded: "
                  + this.lIIIlI11llI1I1IIIIIlllI.I11lI1Il11IllIlIl11I
                  + " признаков, GRU "
                  + this.lIIIlI11llI1I1IIIIIlllI.layers
                  + "x"
                  + this.lIIIlI11llI1I1IIIIIlllI.IlIIl1Ill1II11l1
                  + ", смесь "
                  + this.lIIIlI11llI1I1IIIIIlllI.II1lll1lllll
                  + ", latency "
                  + this.lIIIlI11llI1I1IIIIIlllI.l11IllI11IlIl1I1111llll1l
                  + ", масштаб действия "
                  + this.lIIIlI11llI1I1IIIIIlllI.IlI1Il111lIl11I11111l
                  + "/"
                  + this.lIIIlI11llI1I1IIIIIlllI.IIlIlIl1I1lIIll1IIlllIl1ll11
                  + ", огибающая "
                  + (
                     this.lIIIlI11llI1I1IIIIIlllI.lllll1I1l1lIIIllII1IIIl11I()
                        ? this.lIIIlI11llI1I1IIIIIlllI.I11IIIlI11IIIll1Illlll1.length + " корзин"
                        : "выключена"
                  )
                  + ", эталон сошёлся, "
                  + (System.currentTimeMillis() - this.I1IlI11II1lIIIl)
                  + " мс"
            );
      } catch (Exception var3) {
         Throwable var2 = var3 instanceof CompletionException && var3.getCause() != null ? var3.getCause() : var3;
         this.lIIIlI11llI1I1IIIIIlllI = null;
         this.lIIIl111ll111III = true;
         System.out.println("v4 не смог загрузить motor.json: " + var2);
      }

      this.IIllIll1Ill = null;
      return this.lIIIlI11llI1I1IIIIIlllI;
   }

   private static boolean l11II1IIl1IIlIll1IIl(double[] var0) {
      for (double var4 : var0) {
         if (!Double.isFinite(var4)) {
            return false;
         }
      }

      return true;
   }

   private void llI1I11llIIl1lIII1I11IlllI(short[] var1, II1lIIllI1l1IIlIIII.II1Il11l111II11IIl var2, int var3) {
   }

   private int II1Il11l111II11IIl(double var1, int var3, double var4, boolean var6) {
      double var7 = var1 + (this.lIIIlI11llI1I1IIIIIlllI.II1Il1lII111lIIl1lIlllII1II ? this.lI111Ill1I11l1I[var3] : 0.0);
      double var9 = var7 / var4;
      var9 += Math.signum(var9) * 1.0E-4;
      long var11 = var6 ? Math.round(var9) : (long)var9;
      double var13 = var11 * var4;
      this.lI111Ill1I11l1I[var3] = this.lIIIlI11llI1I1IIIIIlllI.II1Il1lII111lIIl1lIlllII1II ? I1lIIII1III1lIlIl1l(var7 - var13, -var4, var4) : 0.0;
      return (int)var11;
   }

   private int lIIIlI1III1(double[] var1) {
      double var2 = Double.NEGATIVE_INFINITY;

      for (double var7 : var1) {
         var2 = Math.max(var2, var7);
      }

      double var12 = 0.0;
      double[] var13 = new double[var1.length];

      for (int var14 = 0; var14 < var1.length; var14++) {
         var13[var14] = Math.exp(var1[var14] - var2);
         var12 += var13[var14];
      }

      double var15 = this.lII1llII1III1.nextDouble() * var12;
      double var9 = 0.0;

      for (int var11 = 0; var11 < var13.length; var11++) {
         var9 += var13[var11];
         if (var15 <= var9) {
            return var11;
         }
      }

      return var13.length - 1;
   }

   private double[] II1Il11l111II11IIl(lI1IlIl1I11II111l11l.l1IIl11lI var1, Rotation var2) {
      int var3 = var1.l11IllI11IlIl1I1111llll1l;
      lI1IlIl1I11II111l11l.II1Il11l111II11IIl var4 = this.l11Il1Il1IIl(var3);
      lI1IlIl1I11II111l11l.II1Il11l111II11IIl var5 = this.l11Il1Il1IIl(var3 + 1);
      lI1IlIl1I11II111l11l.II1Il11l111II11IIl var6 = this.l11Il1Il1IIl(var3 + 2);
      double var7 = var1.IIll1I11lI11I1llIlII1l;
      double var9 = var2.I1lIlI1lI11I1lIIII();
      double var11 = var2.lIl11l1I1lllI1I1l();
      double var13 = II1Il11l111II11IIl(var4.llIII1111ll1llIIll1111lI - var9);
      double var15 = var4.III1II111IllI - var11;
      double var17 = II1Il11l111II11IIl(var4.llIII1111ll1llIIll1111lI - var4.lIIl1I11llI1llI);
      double var19 = var4.III1II111IllI - var4.lIIII11l11Il1I;
      double var21 = II1Il11l111II11IIl(var4.llIII1111ll1llIIll1111lI - var5.llIII1111ll1llIIll1111lI);
      double var23 = var4.III1II111IllI - var5.III1II111IllI;
      double var25 = var21 - II1Il11l111II11IIl(var5.llIII1111ll1llIIll1111lI - var6.llIII1111ll1llIIll1111lI);
      double var27 = var23 - (var5.III1II111IllI - var6.III1II111IllI);
      double var29 = II1Il11l111II11IIl(var4.llIII1111ll1llIIll1111lI + (var3 + 1) * var21 - var9);
      double var31 = var4.III1II111IllI + (var3 + 1) * var23 - var11;
      double var33 = Math.max(Math.hypot(var13, var15), 1.0E-6);
      double var35 = 0.5 * (var4.lI1I111lII1lI1Il + var4.I1lI1Ill11llIlI111l);
      double var37 = 0.5 * (var4.lIII11I1lI1ll1llI1111l1ll + var4.I1I1II1I1II11lII1ll);
      double var39 = Math.max(0.5 * (var4.I1lI1Ill11llIlI111l - var4.lI1I111lII1lI1Il), 0.001);
      double var41 = Math.max(0.5 * (var4.I1I1II1I1II11lII1ll - var4.lIII11I1lI1ll1llI1111l1ll), 0.001);
      double var43 = (-var13 - var35) / var39;
      double var45 = (-var15 - var37) / var41;
      double var47 = I1l11IIlIIIll1l1lI1II(var1.ll1l1IlIlI11l111l1 * (1.0 - Math.max(Math.abs(var43), Math.abs(var45))));
      double[] var49 = new double[var1.I11lI1Il11IllIlIl11I];
      int var50 = 0;
      var49[var50++] = asinh(var13 / var7);
      var49[var50++] = asinh(var15 / var7);
      var49[var50++] = asinh(var17 / var7);
      var49[var50++] = asinh(var19 / var7);
      var49[var50++] = asinh(var29 / var7);
      var49[var50++] = asinh(var31 / var7);
      var49[var50++] = asinh(var33 / var7);
      var49[var50++] = var13 / var33;
      var49[var50++] = var15 / var33;
      var49[var50++] = asinh(var21 / var7);
      var49[var50++] = asinh(var23 / var7);
      var49[var50++] = asinh(var25 / var7);
      var49[var50++] = asinh(var27 / var7);
      var49[var50++] = I1lIIII1III1lIlIl1l(var43, -4.0, 4.0);
      var49[var50++] = I1lIIII1III1lIlIl1l(var45, -4.0, 4.0);
      var49[var50++] = var47;
      var49[var50++] = asinh(var39 / var7);
      var49[var50++] = asinh(var41 / var7);
      var49[var50++] = Math.log1p(var4.lllllII1l1I11IlI11l1lll);
      var49[var50++] = I1lIIII1III1lIlIl1l(var4.lllllII1l1I11IlI11l1lll - var5.lllllII1l1I11IlI11l1lll, -2.0, 2.0);
      var49[var50++] = var11 / 90.0;
      var49[var50++] = (90.0 - Math.abs(var11)) / 90.0;
      var49[var50++] = asinh(this.lII1IlI1lII[0] / var7);
      var49[var50++] = asinh(this.lII1IlI1lII[1] / var7);
      var49[var50++] = asinh(this.l1lIl1I1ll11llI111l11l1lll[0] / var7);
      var49[var50++] = asinh(this.l1lIl1I1ll11llI111l11l1lll[1] / var7);
      var49[var50++] = asinh((this.lII1IlI1lII[0] - this.l1lIl1I1ll11llI111l11l1lll[0]) / var7);
      var49[var50++] = asinh((this.lII1IlI1lII[1] - this.l1lIl1I1ll11llI111l11l1lll[1]) / var7);
      var49[var50++] = Math.tanh(this.l11IlI11llI1l1l1I1lIIlIl1III[0] / 8.0);
      var49[var50++] = Math.tanh(this.l11IlI11llI1l1l1I1lIIlIl1III[1] / 8.0);
      var49[var50++] = Math.tanh(this.I11ll11I111llllIlI1II11l1lIl[0] / 8.0);
      var49[var50++] = Math.tanh(this.I11ll11I111llllIlI1II11l1lIl[1] / 8.0);
      var49[var50++] = I1lIIII1III1lIlIl1l(Math.abs(this.lII1IlI1lII[0]) / Math.max(this.llI1l11III1IlII1l11Il1[0], 1.0E-6), 0.0, 4.0);
      var49[var50++] = I1lIIII1III1lIlIl1l(Math.abs(this.lII1IlI1lII[1]) / Math.max(this.llI1l11III1IlII1l11Il1[1], 1.0E-6), 0.0, 4.0);
      var49[var50++] = asinh(this.llI1l11III1IlII1l11Il1[0] / var7);
      var49[var50++] = asinh(this.llI1l11III1IlII1l11Il1[1] / var7);
      var49[var50++] = GC.options.forwardKey.isPressed() ? 1.0 : 0.0;
      var49[var50++] = GC.options.backKey.isPressed() ? 1.0 : 0.0;
      var49[var50++] = GC.options.leftKey.isPressed() ? 1.0 : 0.0;
      var49[var50++] = GC.options.rightKey.isPressed() ? 1.0 : 0.0;
      var49[var50++] = GC.options.jumpKey.isPressed() ? 1.0 : 0.0;
      var49[var50++] = GC.player.isOnGround() ? 1.0 : 0.0;
      var49[var50++] = GC.player.isSprinting() ? 1.0 : 0.0;
      var49[var50++] = GC.player.isInSneakingPose() ? 1.0 : 0.0;
      var49[var50++] = GC.player.getAttackCooldownProgress(0.0F);
      var49[var50++] = MathHelper.clamp(GC.player.ticksSinceLastAttack, 0.0F, 50.0F);
      var49[var50] = this.I1I11lI1lI1I1 ? 1.0 : 0.0;
      return var49;
   }

   private static double asinh(double var0) {
      return var0 >= 0.0 ? Math.log(var0 + Math.sqrt(var0 * var0 + 1.0)) : -Math.log(-var0 + Math.sqrt(var0 * var0 + 1.0));
   }

   private lI1IlIl1I11II111l11l.II1Il11l111II11IIl l11Il1Il1IIl(int var1) {
      return this.II111l1lI11IlllI1[Math.min(var1, this.I1IlllIIl1I1lll1l11I11ll1l1l - 1)];
   }

   private void IlIllI1lI11Ill11llII1111l() {
      float var1 = GC.player.getAttackCooldownProgress(0.0F);
      this.I1I11lI1lI1I1 = var1 < this.Ill111l1IIIll1ll1IllI - 1.0E-4F;
      this.Ill111l1IIIll1ll1IllI = var1;
   }

   public boolean lll1I11l1111II111IlIlI1Il() {
      if (__avt == 23070) {
         return this.lII1II11IIIII1() != null;
      } else {
         throw new IllegalStateException();
      }
   }

   private void II1Il11l111II11IIl(int var1, Rotation var2) {
      this.II11Il1lI1l11I1I = var1;
      this.lI11IlIIllI111I1lllIlIl1l111 = var2;
   }

   private void lIll1Il1lll111l11l1I1llllI(double var1, double var3) {
      double[] var5 = new double[]{var1, var3};

      for (int var6 = 0; var6 < 2; var6++) {
         double var7 = var5[var6];
         boolean var9 = Math.abs(var7) > this.lIIIlI11llI1I1IIIIIlllI.lI1III1lIl1Il1ll1Il1;
         double var10 = Math.signum(var7);
         boolean var12 = var9 && var10 * this.l1I1l1I1llIII1I1lIlI1[var6] < 0.0;
         this.l11IlI11llI1l1l1I1lIIlIl1III[var6] = var9 ? 0.0 : this.l11IlI11llI1l1l1I1lIIlIl1III[var6] + 1.0;
         this.I11ll11I111llllIlI1II11l1lIl[var6] = var12 ? 0.0 : this.I11ll11I111llllIlI1II11l1lIl[var6] + 1.0;
         this.llI1l11III1IlII1l11Il1[var6] = Math.max(this.llI1l11III1IlII1l11Il1[var6] * this.lIIIlI11llI1I1IIIIIlllI.IIlI11l111IlIlIll1Il11ll, Math.abs(var7));
         if (var9) {
            this.l1I1l1I1llIII1I1lIlI1[var6] = var10;
         }

         this.l1lIl1I1ll11llI111l11l1lll[var6] = this.lII1IlI1lII[var6];
         this.lII1IlI1lII[var6] = var7;
      }
   }

   public Rotation lIIIIl11l111IIIIl1lI1I11I() {
      if (__avt != 23070) {
         throw new IllegalStateException();
      }

      Rotation var1 = GA.I1IIIII1IIlIIllIlI1I1l1l1lIII();
      LivingEntity var2 = Aura.lIII11IlIIIlIIl1llllI11I.l1IlI11ll1l11II11();
      if (GC.player != null && var2 != null && var2.isAlive()) {
         lI1IlIl1I11II111l11l.l1IIl11lI var3 = this.lII1II11IIIII1();
         if (var3 == null) {
            return var1;
         }

         int var4 = GC.player.age;
         if (var4 == this.II11Il1lI1l11I1I && this.lI11IlIIllI111I1lllIlIl1l111 != null) {
            return this.lI11IlIIllI111I1lllIlIl1l111;
         }

         if (this.lll11l1ll11I1I11I1III1l1l111 != Integer.MIN_VALUE && var4 != this.lll11l1ll11I1I11I1III1l1l111 + 1) {
            this.lIll1Il1lll111l11l1I1llllI(var2.getId(), var4);
         } else if (var2.getId() != this.lll1II1lI1II11IlIlI) {
            this.Il1II11Ill1Il11l1llIl11lIIIIl(var2.getId());
         }

         this.lll11l1ll11I1I11I1III1l1l111 = var4;
         float var5 = Rotation.IllI11l1III();
         if (Float.isFinite(var5) && !(var5 <= 0.0F)) {
            this.IlIllI1lI11Ill11llII1111l();
            lI1IlIl1I11II111l11l.II1Il11l111II11IIl var6 = this.IllI1l1l1(var1, var2);
            if (var6 == null) {
               this.II1Il11l111II11IIl(var4, var1);
               return var1;
            }

            this.II1Il11l111II11IIl(var6);
            double[] var7 = this.II1Il11l111II11IIl(var3, var1);
            if (!l11II1IIl1IIlIll1IIl(var7)) {
               this.II1Il11l111II11IIl(var4, var1);
               return var1;
            }

            lI1IlIl1I11II111l11l.l1lll11l1l var8 = var3.II1Il11l111II11IIl(var7, this.l1Illl1l1IIl);
            double[] var9 = this.II1Il11l111II11IIl(var3, var8);
            double var10 = var6.llIII1111ll1llIIll1111lI - var1.I1lIlI1lI11I1lIIII();
            var10 = MathHelper.wrapDegrees((float)var10);
            double var12 = var6.III1II111IllI - var1.lIl11l1I1lllI1I1l();
            boolean var14 = false;
            if (var14) {
               var9[0] = I1lIIII1III1lIlIl1l(0.35 * var10, -20.0, 20.0);
               var9[1] = I1lIIII1III1lIlIl1l(0.35 * var12, -20.0, 20.0);
            }

            if (var3.lllll1I1l1lIIIllII1IIIl11I()) {
               for (int var15 = 0; var15 < 2; var15++) {
                  double var16 = Math.max(Math.abs(this.lII1IlI1lII[var15]), Math.abs(this.l1lIl1I1ll11llI111l11l1lll[var15])) / var5;
                  double var18 = var3.II1Il11l111II11IIl(var15, var16) * var5;
                  var9[var15] = I1lIIII1III1lIlIl1l(var9[var15], -var18, var18);
               }
            }

            int var23 = this.II1Il11l111II11IIl(var9[0], 0, var5, var3.lI1lIl111l1l11llII1I11Il11l);
            int var24 = this.II1Il11l111II11IIl(var9[1], 1, var5, var3.lI1lIl111l1l11llII1I11Il11l);
            Rotation var17 = var1.IlII1lII1lIIIll(var23 * var5, var24 * var5);
            double var25 = MathHelper.wrapDegrees(var17.I1lIlI1lI11I1lIIII() - var1.I1lIlI1lI11I1lIIII());
            double var20 = var17.lIl11l1I1lllI1I1l() - var1.lIl11l1I1lllI1I1l();
            this.lIll1Il1lll111l11l1I1llllI(var25, var20);
            if (var23 == 0 && var24 == 0) {
               this.II1Il11l111II11IIl(var4, var1);
               return var1;
            } else {
               this.II1Il11l111II11IIl(var4, var17);
               return var17;
            }
         } else {
            this.II1Il11l111II11IIl(var4, var1);
            return var1;
         }
      } else {
         this.reset();
         if (GC.player != null) {
            GC.player.setYaw(var1.I1lIlI1lI11I1lIIII());
            GC.player.setPitch(var1.lIl11l1I1lllI1I1l());
         }

         return var1;
      }
   }

   private double[] II1Il11l111II11IIl(lI1IlIl1I11II111l11l.l1IIl11lI var1, lI1IlIl1I11II111l11l.l1lll11l1l var2) {
      boolean var3 = this.lII1llII1III1.nextDouble() < I1l11IIlIIIll1l1lI1II(var2.IIlIllllII1I1ll1I1l1I11I);
      if (var3) {
         return new double[]{0.0, 0.0};
      }

      int var4 = this.lIIIlI1III1(var2.IlIIIIlIIIlI);
      double var9 = this.lII1llII1III1.nextGaussian();
      double var11 = this.lII1llII1III1.nextGaussian();
      double var13 = Math.exp(var2.IlI11ll11ll11I1I1II1lI1I1llI1I[var4][0]) * 1.0;
      double var15 = Math.exp(var2.IlI11ll11ll11I1I1II1lI1I1llI1I[var4][1]) * 1.0;
      double var17 = var2.l111IIlIlIl1lll1lII1l1111I1l1I[var4];
      double var5 = var2.Illl111lI1ll1I1[var4][0] + var13 * var9;
      double var7 = var2.Illl111lI1ll1I1[var4][1] + var15 * (var17 * var9 + Math.sqrt(Math.max(1.0 - var17 * var17, 1.0E-6)) * var11);
      var5 = I1lIIII1III1lIlIl1l(var5, -var1.lI1l1I1lII1IIlIII1IlllIll1, var1.lI1l1I1lII1IIlIII1IlllIll1);
      var7 = I1lIIII1III1lIlIl1l(var7, -var1.I1IlllI1I1IIIIII111IIl11I1IIIl, var1.I1IlllI1I1IIIIII111IIl11I1IIIl);
      var9 = I1lIIII1III1lIlIl1l(var1.IlI1Il111lIl11I11111l * Math.sinh(var5), -var1.I1Il1l1Ill1111I, var1.I1Il1l1Ill1111I);
      var11 = I1lIIII1III1lIlIl1l(
         var1.IIlIlIl1I1lIIll1IIlllIl1ll11 * Math.sinh(var7), -var1.IlIlI11I1I111IIIIlIlI1II11I1II, var1.IlIlI11I1I111IIIIlIlI1II11I1II
      );
      return new double[]{var9, var11};
   }

   private static double I1lIIII1III1lIlIl1l(double var0, double var2, double var4) {
      return Math.max(var2, Math.min(var4, var0));
   }

   private static String I1lIl1lIIl1l111lllIlIIlIIlI1(double var0) {
      return String.format(Locale.ROOT, "%.3f", var0);
   }

   private lI1IlIl1I11II111l11l.II1Il11l111II11IIl IllI1l1l1(Rotation var1, LivingEntity var2) {
      Vec3d var3 = GC.player.getEyePos();
      Box var4 = var2.getBoundingBox();
      Vec3d var5 = var4.getCenter();
      double var6 = var5.x - var3.x;
      double var8 = var5.y - var3.y;
      double var10 = var5.z - var3.z;
      if (var6 * var6 + var8 * var8 + var10 * var10 < 1.0E-10) {
         return null;
      }

      lI1IlIl1I11II111l11l.II1Il11l111II11IIl var12 = new lI1IlIl1I11II111l11l.II1Il11l111II11IIl();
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

   private void II1Il11l111II11IIl(lI1IlIl1I11II111l11l.II1Il11l111II11IIl var1) {
      System.arraycopy(this.II111l1lI11IlllI1, 0, this.II111l1lI11IlllI1, 1, 7);
      this.II111l1lI11IlllI1[0] = var1;
      if (this.I1IlllIIl1I1lll1l11I11ll1l1l < 8) {
         this.I1IlllIIl1I1lll1l11I11ll1l1l++;
      }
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
      final double[][] ll11IlIIl1I1Il1Il1l1;
      final double[][] I11ll1IllI11Il1;
      final double[] lllIl1IIlI1I1lII;
      final double[] IlIIl11llIlIl1lIIlll1l111;
      private static final int __avt = 0;

      private static int __aetherealVaultGate() {
         return 0;
      }

      IllI1l1l1(double[][] var1, double[][] var2, double[] var3, double[] var4) {
         this.ll11IlIIl1I1Il1Il1l1 = var1;
         this.I11ll1IllI11Il1 = var2;
         this.lllIl1IIlI1I1lII = var3;
         this.IlIIl11llIlIl1lIIlll1l111 = var4;
      }
   }

   public static final class l1I1IlllIlI {
      double[] ll1I11ll1llIIlIlII1llIl11llIl;
      double[] lIlIll1IIIII1IIIIII1I11IIIlIII;
      double[][] l1IIlIllI1I1I1l1;
      double[][] IlIlI1llIllllI1IlIlll1l11;
      double[] llllIIIlll1111I;
      double IllIl11ll1I1111l1l11Il1lIl1l;
      double[] lll1Ill11lI1I1l11llll1l1;
      private static final int __avt = 0;

      private static int __aetherealVaultGate() {
         return 0;
      }
   }

   public static final class l1IIl11lI {
      int I11lI1Il11IllIlIl11I;
      int I1IIl11lI1IlIl11II1Il1llllll;
      int IlIIl1Ill1II11l1;
      int layers;
      int II1lll1lllll;
      int l11IllI11IlIl1I1111llll1l;
      double IIll1I11lI11I1llIlII1l;
      double IlI1Il111lIl11I11111l;
      double IIlIlIl1I1lIIll1IIlllIl1ll11;
      double ll1l1IlIlI11l111l1;
      double I1Il1l1Ill1111I;
      double IlIlI11I1I111IIIIlIlI1II11I1II;
      double IIlI11l111IlIlIll1Il11ll;
      double lI1III1lIl1Il1ll1Il1;
      boolean lI1lIl111l1l11llII1I11Il11l;
      boolean II1Il1lII111lIIl1lIlllII1II = true;
      double Illl1l1111lI1lII1I1II1I1I = -7.0;
      double llII1IlIl1l1l11l11ll11I1IlI1II = 2.0;
      boolean IlI1ll1I111I1Ill1lIl11l1;
      double lI1l1I1lII1IIlIII1IlllIll1;
      double I1IlllI1I1IIIIII111IIl11I1IIIl;
      double[] I11IIIlI11IIIll1Illlll1;
      double[] llll1II111l11llI1I1IIl;
      double[] lI11l1I11IIlIII111;
      double[] IlIIl11l1l1lllII1II1II1I111Il;
      double[] lI1IIIl1I1;
      lI1IlIl1I11II111l11l.lIIl11l111lIIl1ll[] III11lllIll1II1I1l;
      lI1IlIl1I11II111l11l.IllI1l1l1[] lIlII1IlIllI;
      lI1IlIl1I11II111l11l.lIIl11l111lIIl1ll llIlIIlll111I;
      lI1IlIl1I11II111l11l.lIIl11l111lIIl1ll I1I1II111Il1IlII1I1Il;
      lI1IlIl1I11II111l11l.lIIl11l111lIIl1ll Il1IIl11l1I11ll;
      lI1IlIl1I11II111l11l.lIIl11l111lIIl1ll l1l1l111llIllI111;
      lI1IlIl1I11II111l11l.lIIl11l111lIIl1ll ll11111I1IIl1II1llI;
      final List<lI1IlIl1I11II111l11l.l1I1IlllIlI> lI1l11IlIll1lll = new ArrayList<>();
      private static final int __avt = 23070;

      static lI1IlIl1I11II111l11l.l1IIl11lI NetRegionManager(Path var0) throws IOException {
         try (BufferedReader var1 = Files.newBufferedReader(var0, StandardCharsets.UTF_8)) {
            return II1Il11l111II11IIl(var1);
         }
      }

      private void IllI1l1l1(JsonReader var1) throws IOException {
         if (var1.peek() == JsonToken.NULL) {
            var1.nextNull();
         } else {
            var1.beginObject();

            while (var1.hasNext()) {
               switch (var1.nextName()) {
                  case "edges_counts":
                     this.I11IIIlI11IIIll1Illlll1 = MojangApi(var1);
                     break;
                  case "caps_yaw_counts":
                     this.llll1II111l11llI1I1IIl = MojangApi(var1);
                     break;
                  case "caps_pitch_counts":
                     this.lI11l1I11IIlIII111 = MojangApi(var1);
                     break;
                  default:
                     var1.skipValue();
               }
            }

            var1.endObject();
         }
      }

      private void IlIlIl11IlI1l11llI1lII11I1I1() {
         if (this.I11lI1Il11IllIlIl11I != 47) {
            throw new IllegalStateException("модель ждёт " + this.I11lI1Il11IllIlIl11I + " признаков, рантайм собирает 47");
         }

         if (this.IlI1ll1I111I1Ill1lIl11l1) {
            throw new IllegalStateException(
               "модель обучена с one-hot игрока (--player-cond on); клиенту неоткуда взять его id. Переобучите с --player-cond none"
            );
         }

         if (this.III11lllIll1II1I1l.length == 0 || this.lIlII1IlIllI.length != this.layers) {
            throw new IllegalStateException("слоёв GRU " + this.lIlII1IlIllI.length + ", в конфиге " + this.layers);
         }

         if (this.IlIIl11l1l1lllII1II1II1I111Il == null
            || this.IlIIl11l1l1lllII1II1II1I111Il.length != this.I11lI1Il11IllIlIl11I
            || this.lI1IIIl1I1 == null
            || this.lI1IIIl1I1.length != this.I11lI1Il11IllIlIl11I) {
            throw new IllegalStateException("нормировка не на " + this.I11lI1Il11IllIlIl11I + " признаков");
         }

         if (this.llIlIIlll111I == null
            || this.I1I1II111Il1IlII1I1Il == null
            || this.Il1IIl11l1I11ll == null
            || this.l1l1l111llIllI111 == null
            || this.ll11111I1IIl1II1llI == null) {
            throw new IllegalStateException("в файле не все головы");
         }

         if (this.I1I1II111Il1IlII1I1Il.l1ll11IIIlIIl.length == this.II1lll1lllll * 2 && this.llIlIIlll111I.l1ll11IIIlIIl.length == this.II1lll1lllll) {
            for (lI1IlIl1I11II111l11l.IllI1l1l1 var4 : this.lIlII1IlIllI) {
               if (var4.ll11IlIIl1I1Il1Il1l1.length != 3 * this.IlIIl1Ill1II11l1 || var4.I11ll1IllI11Il1.length != 3 * this.IlIIl1Ill1II11l1) {
                  throw new IllegalStateException("матрицы GRU не на " + this.IlIIl1Ill1II11l1);
               }
            }

            if (this.I11lI1Il11IllIlIl11I - 11 != 36) {
               throw new IllegalStateException("ожидалось 36 признаков задачи и руки, получилось " + (this.I11lI1Il11IllIlIl11I - 11));
            }

            if (this.IlI1Il111lIl11I11111l <= 0.0) {
               this.IlI1Il111lIl11I11111l = this.IIll1I11lI11I1llIlII1l;
            }

            if (this.IIlIlIl1I1lIIll1IIlllIl1ll11 <= 0.0) {
               this.IIlIlIl1I1lIIll1IIlllIl1ll11 = this.IIll1I11lI11I1llIlII1l;
            }

            this.lI1l1I1lII1IIlIII1IlllIll1 = lI1IlIl1I11II111l11l.asinh(this.I1Il1l1Ill1111I / this.IlI1Il111lIl11I11111l);
            this.I1IlllI1I1IIIIII111IIl11I1IIIl = lI1IlIl1I11II111l11l.asinh(this.IlIlI11I1I111IIIIlIlI1II11I1II / this.IIlIlIl1I1lIIll1IIlllIl1ll11);
         } else {
            throw new IllegalStateException("головы не на " + this.II1lll1lllll + " компонент");
         }
      }

      private static lI1IlIl1I11II111l11l.IllI1l1l1 I1lIIII1III1lIlIl1l(JsonReader var0) throws IOException {
         double[][] var1 = null;
         double[][] var2 = null;
         double[] var3 = null;
         double[] var4 = null;
         var0.beginObject();

         while (var0.hasNext()) {
            switch (var0.nextName()) {
               case "w_ih":
                  var1 = Animation(var0);
                  break;
               case "w_hh":
                  var2 = Animation(var0);
                  break;
               case "b_ih":
                  var3 = MojangApi(var0);
                  break;
               case "b_hh":
                  var4 = MojangApi(var0);
                  break;
               default:
                  var0.skipValue();
            }
         }

         var0.endObject();
         if (var1 != null && var2 != null && var3 != null && var4 != null) {
            return new lI1IlIl1I11II111l11l.IllI1l1l1(var1, var2, var3, var4);
         } else {
            throw new IllegalStateException("битый слой GRU");
         }
      }

      private void l1lll11l1l(JsonReader var1) throws IOException {
         var1.beginObject();

         while (var1.hasNext()) {
            String var2 = var1.nextName();
            lI1IlIl1I11II111l11l.lIIl11l111lIIl1ll var3 = l1IIl11lI(var1);
            switch (var2) {
               case "pi":
                  this.llIlIIlll111I = var3;
                  break;
               case "density":
                  this.I1I1II111Il1IlII1I1Il = var3;
                  break;
               case "log_sigma":
                  this.Il1IIl11l1I11ll = var3;
                  break;
               case "rho":
                  this.l1l1l111llIllI111 = var3;
                  break;
               case "pause":
                  this.ll11111I1IIl1II1llI = var3;
            }
         }

         var1.endObject();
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

      private static lI1IlIl1I11II111l11l.lIIl11l111lIIl1ll l1IIl11lI(JsonReader var0) throws IOException {
         double[][] var1 = null;
         double[] var2 = null;
         var0.beginObject();

         while (var0.hasNext()) {
            switch (var0.nextName()) {
               case "w":
                  var1 = Animation(var0);
                  break;
               case "b":
                  var2 = MojangApi(var0);
                  break;
               default:
                  var0.skipValue();
            }
         }

         var0.endObject();
         if (var1 != null && var2 != null && var1.length == var2.length) {
            return new lI1IlIl1I11II111l11l.lIIl11l111lIIl1ll(var1, var2);
         } else {
            throw new IllegalStateException("битый линейный слой");
         }
      }

      boolean lllll1I1l1lIIIllII1IIIl11I() {
         if (__avt != 23070) {
            throw new IllegalStateException();
         } else {
            return this.I11IIIlI11IIIll1Illlll1 != null && this.llll1II111l11llI1I1IIl != null && this.lI11l1I11IIlIII111 != null;
         }
      }

      lI1IlIl1I11II111l11l.l1lll11l1l II1Il11l111II11IIl(double[] var1, double[][] var2) {
         double[] var3 = new double[var1.length];

         for (int var4 = 0; var4 < var3.length; var4++) {
            var3[var4] = (var1[var4] - this.IlIIl11l1l1lllII1II1II1I111Il[var4]) / Math.sqrt(this.lI1IIIl1I1[var4] + 1.0E-4);
         }

         for (lI1IlIl1I11II111l11l.lIIl11l111lIIl1ll var7 : this.III11lllIll1II1I1l) {
            var3 = var7.l1I1IIl111Il1l1l(var3);

            for (int var8 = 0; var8 < var3.length; var8++) {
               var3[var8] /= 1.0 + Math.exp(-var3[var8]);
            }
         }

         for (int var18 = 0; var18 < this.lIlII1IlIllI.length; var18++) {
            lI1IlIl1I11II111l11l.IllI1l1l1 var20 = this.lIlII1IlIllI[var18];
            double[] var22 = var2[var18];
            double[] var24 = IllI1l1l1(var20.ll11IlIIl1I1Il1Il1l1, var3, var20.lllIl1IIlI1I1lII);
            double[] var26 = IllI1l1l1(var20.I11ll1IllI11Il1, var22, var20.IlIIl11llIlIl1lIIlll1l111);
            double[] var9 = new double[this.IlIIl1Ill1II11l1];

            for (int var10 = 0; var10 < this.IlIIl1Ill1II11l1; var10++) {
               double var11 = lI1IlIl1I11II111l11l.I1l11IIlIIIll1l1lI1II(var24[var10] + var26[var10]);
               double var13 = lI1IlIl1I11II111l11l.I1l11IIlIIIll1l1lI1II(var24[this.IlIIl1Ill1II11l1 + var10] + var26[this.IlIIl1Ill1II11l1 + var10]);
               double var15 = Math.tanh(var24[2 * this.IlIIl1Ill1II11l1 + var10] + var11 * var26[2 * this.IlIIl1Ill1II11l1 + var10]);
               var9[var10] = (1.0 - var13) * var15 + var13 * var22[var10];
            }

            var2[var18] = var9;
            var3 = var9;
         }

         double[] var19 = this.I1I1II111Il1IlII1I1Il.l1I1IIl111Il1l1l(var3);
         double[] var21 = this.Il1IIl11l1I11ll.l1I1IIl111Il1l1l(var3);
         double[][] var23 = new double[this.II1lll1lllll][2];
         double[][] var25 = new double[this.II1lll1lllll][2];

         for (int var27 = 0; var27 < this.II1lll1lllll; var27++) {
            var23[var27][0] = var19[2 * var27];
            var23[var27][1] = var19[2 * var27 + 1];
            var25[var27][0] = lI1IlIl1I11II111l11l.I1lIIII1III1lIlIl1l(var21[2 * var27], this.Illl1l1111lI1lII1I1II1I1I, this.llII1IlIl1l1l11l11ll11I1IlI1II);
            var25[var27][1] = lI1IlIl1I11II111l11l.I1lIIII1III1lIlIl1l(
               var21[2 * var27 + 1], this.Illl1l1111lI1lII1I1II1I1I, this.llII1IlIl1l1l11l11ll11I1IlI1II
            );
         }

         double[] var28 = this.l1l1l111llIllI111.l1I1IIl111Il1l1l(var3);
         double[] var29 = new double[this.II1lll1lllll];

         for (int var30 = 0; var30 < this.II1lll1lllll; var30++) {
            var29[var30] = Math.tanh(var28[var30]) * 0.95;
         }

         return new lI1IlIl1I11II111l11l.l1lll11l1l(
            this.llIlIIlll111I.l1I1IIl111Il1l1l(var3), var23, var25, var29, this.ll11111I1IIl1II1llI.l1I1IIl111Il1l1l(var3)[0]
         );
      }

      private void lIIl11l111lIIl1ll(JsonReader var1) throws IOException {
         var1.beginArray();

         while (var1.hasNext()) {
            lI1IlIl1I11II111l11l.l1I1IlllIlI var2 = new lI1IlIl1I11II111l11l.l1I1IlllIlI();
            var1.beginObject();

            while (var1.hasNext()) {
               switch (var1.nextName()) {
                  case "features":
                     var2.ll1I11ll1llIIlIlII1llIl11llIl = MojangApi(var1);
                     break;
                  case "pi":
                     var2.lIlIll1IIIII1IIIIII1I11IIIlIII = MojangApi(var1);
                     break;
                  case "density":
                     var2.l1IIlIllI1I1I1l1 = Animation(var1);
                     break;
                  case "log_sigma":
                     var2.IlIlI1llIllllI1IlIlll1l11 = Animation(var1);
                     break;
                  case "rho":
                     var2.llllIIIlll1111I = MojangApi(var1);
                     break;
                  case "pause":
                     var2.IllIl11ll1I1111l1l11Il1lIl1l = var1.nextDouble();
                     break;
                  case "hidden_out":
                     var2.lll1Ill11lI1I1l11llll1l1 = MojangApi(var1);
                     break;
                  default:
                     var1.skipValue();
               }
            }

            var1.endObject();
            this.lI1l11IlIll1lll.add(var2);
         }

         var1.endArray();
      }

      private static double[][] Animation(JsonReader var0) throws IOException {
         ArrayList var1 = new ArrayList();
         var0.beginArray();

         while (var0.hasNext()) {
            var1.add(MojangApi(var0));
         }

         var0.endArray();
         return var1.toArray(new double[0][]);
      }

      private static int __aetherealVaultGate() {
         return 23070;
      }

      void lII1IlIll11() {
         if (this.lI1l11IlIll1lll.isEmpty()) {
            throw new IllegalStateException("в модели нет эталонных тиков");
         }

         double[][] var1 = new double[this.layers][this.IlIIl1Ill1II11l1];

         for (int var2 = 0; var2 < this.lI1l11IlIll1lll.size(); var2++) {
            lI1IlIl1I11II111l11l.l1I1IlllIlI var3 = this.lI1l11IlIll1lll.get(var2);
            if (var3.ll1I11ll1llIIlIlII1llIl11llIl.length != this.I11lI1Il11IllIlIl11I) {
               throw new IllegalStateException(
                  "эталон " + var2 + ": " + var3.ll1I11ll1llIIlIlII1llIl11llIl.length + " признаков вместо " + this.I11lI1Il11IllIlIl11I
               );
            }

            lI1IlIl1I11II111l11l.l1lll11l1l var4 = this.II1Il11l111II11IIl(var3.ll1I11ll1llIIlIlII1llIl11llIl, var1);
            double[] var5 = new double[this.layers * this.IlIIl1Ill1II11l1];

            for (int var6 = 0; var6 < this.layers; var6++) {
               System.arraycopy(var1[var6], 0, var5, var6 * this.IlIIl1Ill1II11l1, this.IlIIl1Ill1II11l1);
            }

            double var17 = 0.0;
            String var8 = "";

            for (int var9 = 0; var9 < this.II1lll1lllll; var9++) {
               double var10 = l1IIl11lI(var4.Illl111lI1ll1I1[var9], var3.l1IIlIllI1I1I1l1[var9]);
               if (var10 > var17) {
                  var17 = var10;
                  var8 = "density[" + var9 + "]";
               }

               double var12 = l1IIl11lI(var4.IlI11ll11ll11I1I1II1lI1I1llI1I[var9], var3.IlIlI1llIllllI1IlIlll1l11[var9]);
               if (var12 > var17) {
                  var17 = var12;
                  var8 = "log_sigma[" + var9 + "]";
               }
            }

            double var18 = l1IIl11lI(var4.IlIIIIlIIIlI, var3.lIlIll1IIIII1IIIIII1I11IIIlIII);
            if (var18 > var17) {
               var17 = var18;
               var8 = "pi";
            }

            double var11 = l1IIl11lI(var4.l111IIlIlIl1lll1lII1l1111I1l1I, var3.llllIIIlll1111I);
            if (var11 > var17) {
               var17 = var11;
               var8 = "rho";
            }

            double var13 = Math.abs(var4.IIlIllllII1I1ll1I1l1I11I - var3.IllIl11ll1I1111l1l11Il1lIl1l);
            if (var13 > var17) {
               var17 = var13;
               var8 = "pause";
            }

            double var15 = l1IIl11lI(var5, var3.lll1Ill11lI1I1l11llll1l1);
            if (var15 > var17) {
               var17 = var15;
               var8 = "hidden";
            }

            if (!(var17 <= 1.0E-9)) {
               throw new IllegalStateException(
                  "эталонный тик " + var2 + " не сошёлся: max|Δ| = " + var17 + " в '" + var8 + "', допуск 1.0E-9. Раскладка весов не та, что ожидает рантайм."
               );
            }
         }
      }

      private void l1I1IlllIlI(JsonReader var1) throws IOException {
         var1.beginObject();

         while (var1.hasNext()) {
            switch (var1.nextName()) {
               case "n_features":
                  this.I11lI1Il11IllIlIl11I = var1.nextInt();
                  break;
               case "mlp_hidden":
                  this.I1IIl11lI1IlIl11II1Il1llllll = var1.nextInt();
                  break;
               case "gru_hidden":
                  this.IlIIl1Ill1II11l1 = var1.nextInt();
                  break;
               case "gru_layers":
                  this.layers = var1.nextInt();
                  break;
               case "mix":
                  this.II1lll1lllll = var1.nextInt();
                  break;
               case "latency":
                  this.l11IllI11IlIl1I1111llll1l = var1.nextInt();
                  break;
               case "asinh_scale":
                  this.IIll1I11lI11I1llIlII1l = var1.nextDouble();
                  break;
               case "act_scale":
                  double[] var4 = MojangApi(var1);
                  this.IlI1Il111lIl11I11111l = var4[0];
                  this.IIlIlIl1I1lIIll1IIlllIl1ll11 = var4.length > 1 ? var4[1] : var4[0];
                  break;
               case "inside_sharp":
                  this.ll1l1IlIlI11l111l1 = var1.nextDouble();
                  break;
               case "max_cmd_yaw":
                  this.I1Il1l1Ill1111I = var1.nextDouble();
                  break;
               case "max_cmd_pitch":
                  this.IlIlI11I1I111IIIIlIlI1II11I1II = var1.nextDouble();
                  break;
               case "peak_decay":
                  this.IIlI11l111IlIlIll1Il11ll = var1.nextDouble();
                  break;
               case "zero_eps":
                  this.lI1III1lIl1Il1ll1Il1 = var1.nextDouble();
                  break;
               case "act_quant":
                  this.lI1lIl111l1l11llII1I11Il11l = "round".equals(var1.nextString());
                  break;
               case "use_player":
                  this.IlI1ll1I111I1Ill1lIl11l1 = var1.nextBoolean();
                  break;
               case "log_sigma_min":
                  this.Illl1l1111lI1lII1I1II1I1I = var1.nextDouble();
                  break;
               case "log_sigma_max":
                  this.llII1IlIl1l1l11l11ll11I1IlI1II = var1.nextDouble();
                  break;
               case "act_residual":
                  this.II1Il1lII111lIIl1lIlllII1II = var1.nextBoolean();
                  break;
               case "envelope":
                  this.IllI1l1l1(var1);
                  break;
               default:
                  var1.skipValue();
            }
         }

         var1.endObject();
      }

      private static double[] MojangApi(JsonReader var0) throws IOException {
         double[] var1 = new double[32];
         int var2 = 0;
         var0.beginArray();

         for (; var0.hasNext(); var1[var2++] = var0.nextDouble()) {
            if (var2 == var1.length) {
               var1 = Arrays.copyOf(var1, var2 * 2);
            }
         }

         var0.endArray();
         return Arrays.copyOf(var1, var2);
      }

      double II1Il11l111II11IIl(int var1, double var2) {
         if (__avt != 23070) {
            throw new IllegalStateException();
         }

         int var4 = 0;

         while (var4 < this.I11IIIlI11IIIll1Illlll1.length && this.I11IIIlI11IIIll1Illlll1[var4] < var2) {
            var4++;
         }

         double[] var5 = var1 == 0 ? this.llll1II111l11llI1I1IIl : this.lI11l1I11IIlIII111;
         return var5[Math.min(var4, var5.length - 1)];
      }

      static lI1IlIl1I11II111l11l.l1IIl11lI II1Il11l111II11IIl(Reader var0) throws IOException {
         lI1IlIl1I11II111l11l.l1IIl11lI var1 = new lI1IlIl1I11II111l11l.l1IIl11lI();
         ArrayList var2 = new ArrayList();
         ArrayList var3 = new ArrayList();
         JsonReader var4 = new JsonReader(var0);

         try {
            var4.beginObject();

            while (var4.hasNext()) {
               switch (var4.nextName()) {
                  case "format":
                     String var11 = var4.nextString();
                     if (!"neurotest-motor-v1".equals(var11)) {
                        throw new IllegalStateException("формат '" + var11 + "', ожидался 'neurotest-motor-v1'");
                     }
                     break;
                  case "config":
                     var1.l1I1IlllIlI(var4);
                     break;
                  case "norm":
                     var4.beginObject();

                     while (var4.hasNext()) {
                        switch (var4.nextName()) {
                           case "mean":
                              var1.IlIIl11l1l1lllII1II1II1I111Il = MojangApi(var4);
                              break;
                           case "var":
                              var1.lI1IIIl1I1 = MojangApi(var4);
                              break;
                           default:
                              var4.skipValue();
                        }
                     }

                     var4.endObject();
                     break;
                  case "inp":
                     var4.beginArray();

                     while (var4.hasNext()) {
                        var2.add(l1IIl11lI(var4));
                     }

                     var4.endArray();
                     break;
                  case "gru":
                     var4.beginArray();

                     while (var4.hasNext()) {
                        var3.add(I1lIIII1III1lIlIl1l(var4));
                     }

                     var4.endArray();
                     break;
                  case "heads":
                     var1.l1lll11l1l(var4);
                     break;
                  case "golden":
                     var1.lIIl11l111lIIl1ll(var4);
                     break;
                  default:
                     var4.skipValue();
               }
            }

            var4.endObject();
         } catch (Throwable var10) {
            try {
               var4.close();
            } catch (Throwable var9) {
               var10.addSuppressed(var9);
            }

            throw var10;
         }

         var4.close();
         var1.III11lllIll1II1I1l = var2.toArray(new lI1IlIl1I11II111l11l.lIIl11l111lIIl1ll[0]);
         var1.lIlII1IlIllI = var3.toArray(new lI1IlIl1I11II111l11l.IllI1l1l1[0]);
         var1.IlIlIl11IlI1l11llI1lII11I1I1();
         return var1;
      }

      private static double l1IIl11lI(double[] var0, double[] var1) {
         double var2 = 0.0;

         for (int var4 = 0; var4 < var0.length; var4++) {
            var2 = Math.max(var2, Math.abs(var0[var4] - var1[var4]));
         }

         return var2;
      }
   }

   public static final class l1lll11l1l {
      final double[] IlIIIIlIIIlI;
      final double[][] Illl111lI1ll1I1;
      final double[][] IlI11ll11ll11I1I1II1lI1I1llI1I;
      final double[] l111IIlIlIl1lll1lII1l1111I1l1I;
      final double IIlIllllII1I1ll1I1l1I11I;
      private static final int __avt = 0;

      private static int __aetherealVaultGate() {
         return 0;
      }

      l1lll11l1l(double[] var1, double[][] var2, double[][] var3, double[] var4, double var5) {
         this.IlIIIIlIIIlI = var1;
         this.Illl111lI1ll1I1 = var2;
         this.IlI11ll11ll11I1I1II1lI1I1llI1I = var3;
         this.l111IIlIlIl1lll1lII1l1111I1l1I = var4;
         this.IIlIllllII1I1ll1I1l1I11I = var5;
      }
   }

   public static final class lIIl11l111lIIl1ll {
      final double[][] l1ll11IIIlIIl;
      final double[] llI1IllIlIlI11lll11lIIl11;
      private static final int __avt = 23070;

      private static int __aetherealVaultGate() {
         return 23070;
      }

      lIIl11l111lIIl1ll(double[][] var1, double[] var2) {
         this.l1ll11IIIlIIl = var1;
         this.llI1IllIlIlI11lll11lIIl11 = var2;
      }

      double[] l1I1IIl111Il1l1l(double[] var1) {
         if (__avt != 23070) {
            throw new IllegalStateException();
         }

         double[] var2 = new double[this.l1ll11IIIlIIl.length];

         for (int var3 = 0; var3 < this.l1ll11IIIlIIl.length; var3++) {
            double var4 = this.llI1IllIlIlI11lll11lIIl11[var3];
            double[] var6 = this.l1ll11IIIlIIl[var3];

            for (int var7 = 0; var7 < var1.length; var7++) {
               var4 += var6[var7] * var1[var7];
            }

            var2[var3] = var4;
         }

         return var2;
      }
   }
}
