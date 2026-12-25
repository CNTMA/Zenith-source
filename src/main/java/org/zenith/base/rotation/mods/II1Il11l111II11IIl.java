package org.zenith.base.rotation.mods;

import com.google.gson.stream.JsonReader;
import com.google.gson.stream.JsonToken;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Random;
import net.minecraft.entity.LivingEntity;
import net.minecraft.util.PlayerInput;
import net.minecraft.util.math.Box;
import net.minecraft.util.math.Vec3d;
import org.zenith.I1l1I1II1ll1ll1111;
import org.zenith.Rotation;
import org.zenith.client.modules.impl.combat.Aura;

public final class II1Il11l111II11IIl extends I1l1I1II1ll1ll1111 {
   private static final String Il1IIIlI1llI1l1lII111IIl11l1I = "agent.json";
   private static final String IlIl1IlIIIl1lII1lIII11l = "models/agent.json";
   private static final List<Path> I1lIlIlII1111l = List.of(Path.of("agent.json"), Path.of("models", "agent.json"), Path.of("..", "models", "agent.json"));
   private static final int I1llI1l111 = Integer.MIN_VALUE;
   private static final String IIlll11llIl1I = "neurotest-agent-v1";
   private static final double llll11Il11IIlI1l = 0.15190947;
   private static final double I1l1I11l11l1IlI = 1.0E-4;
   private static II1Il11l111II11IIl.II1Il11l111II11IIl_1 II1l111l1111I111lIIIlIlII1l1lI;
   private static boolean IlIll1111I1l1I1lII1;
   private final Random lIllIl1I11III1lI = new Random();
   private int lll1II1lI1II11IlIlI = Integer.MIN_VALUE;
   private int lll11l1ll11I1I11I1III1l1l111 = Integer.MIN_VALUE;
   private int II11Il1lI1l11I1I = Integer.MIN_VALUE;
   private Rotation lI11IlIIllI111I1lllIlIl1l111;
   private double[] I1Il111Ill11;
   private double Il1ll1l1IIlIIlIl1IIII11l11I111;
   private double Ill1I1l1lII;
   private double lI1lIIIll1ll1IlI1I1I;
   private double Illl1l1l11lllIll111Il;
   private static final int __avt = __aetherealVaultGate();

   private static int[] l1I1IlllIlI(JsonReader var0, List<Double> var1) throws IOException {
      ArrayList var2 = new ArrayList();
      II1Il11l111II11IIl(var0, var1, var2, 0);
      int[] var3 = new int[var2.size()];

      for (int var4 = 0; var4 < var3.length; var4++) {
         var3[var4] = (Integer)var2.get(var4);
      }

      return var3;
   }

   private static double I1lIIII1III1lIlIl1l(double var0, double var2, double var4) {
      return Math.max(var2, Math.min(var4, var0));
   }

   private static int __aetherealVaultGate() {
      return 23070;
   }

   public static String II11lI11l11IIIllIl11l() {
      II1Il11l111II11IIl.II1Il11l111II11IIl_1 var0 = l1llII111lIIll();
      return var0 == null
         ? "МОДЕЛЬ НЕ ЗАГРУЖЕНА"
         : "загружено: признаков " + var0.Il11l1l11I1l11IIIlIlIl111 + ", скрытых " + var0.II111l11IlIlII111Il + ", эталонные тики сошлись";
   }

   private static void II1Il11l111II11IIl(JsonReader var0, List<Double> var1, List<Integer> var2, int var3) throws IOException {
      var0.beginArray();

      int var4;
      for (var4 = 0; var0.hasNext(); var4++) {
         if (var0.peek() == JsonToken.BEGIN_ARRAY) {
            II1Il11l111II11IIl(var0, var1, var2, var3 + 1);
         } else {
            var1.add(var0.nextDouble());
         }
      }

      var0.endArray();

      while (var2.size() <= var3) {
         var2.add(0);
      }

      var2.set(var3, var4);
   }

   private static double lIll1Il1lll111l11l1I1llllI(double var0) {
      double var2 = (var0 + 180.0) % 360.0;
      if (var2 < 0.0) {
         var2 += 360.0;
      }

      return var2 - 180.0;
   }

   private static II1Il11l111II11IIl.II1Il11l111II11IIl_1 II1Il11l111II11IIl(JsonReader var0) throws IOException {
      II1Il11l111II11IIl.II1Il11l111II11IIl_1 var1 = new II1Il11l111II11IIl.II1Il11l111II11IIl_1();
      HashMap var2 = new HashMap();
      HashMap var3 = new HashMap();
      ArrayList var4 = new ArrayList();
      ArrayList var5 = new ArrayList();
      String var6 = null;
      var0.beginObject();

      while (var0.hasNext()) {
         String var7 = var0.nextName();
         switch (var7) {
            case "format":
               var6 = var0.nextString();
               break;
            case "n_obs":
               var1.Il11l1l11I1l11IIIlIlIl111 = var0.nextInt();
               break;
            case "hidden":
               var1.II111l11IlIlII111Il = var0.nextInt();
               break;
            case "logsig_min":
               var1.I1lIIIll1lIl11I1111lII = var0.nextDouble();
               break;
            case "logsig_max":
               var1.I111l11lIl1llIIl1IlI1I1lII1 = var0.nextDouble();
               break;
            case "weights":
               var0.beginObject();

               while (var0.hasNext()) {
                  String var10 = var0.nextName();
                  ArrayList var11 = new ArrayList();
                  int[] var12 = l1I1IlllIlI(var0, var11);
                  double[] var13 = new double[var11.size()];

                  for (int var14 = 0; var14 < var13.length; var14++) {
                     var13[var14] = (Double)var11.get(var14);
                  }

                  var2.put(var10, var13);
                  var3.put(var10, var12);
               }

               var0.endObject();
               break;
            case "ref_inputs":
               II1Il11l111II11IIl(var0, var4);
               break;
            case "ref_outputs":
               II1Il11l111II11IIl(var0, var5);
               break;
            default:
               var0.skipValue();
         }
      }

      var0.endObject();
      if (!"neurotest-agent-v1".equals(var6)) {
         throw new IOException("формат " + var6 + ", ожидался neurotest-agent-v1");
      }

      var1.ll11llIIl1II1lI1Il1I = II1Il11l111II11IIl((double[])var2.get("gru.weight_ih"), 3 * var1.II111l11IlIlII111Il, var1.Il11l1l11I1l11IIIlIlIl111);
      var1.IIll11lI1IlII11l1l1I1lI1 = II1Il11l111II11IIl((double[])var2.get("gru.weight_hh"), 3 * var1.II111l11IlIlII111Il, var1.II111l11IlIlII111Il);
      var1.l1l111l111llllll1ll1l1111ll1 = (double[])var2.get("gru.bias_ih");
      var1.I1IlI1ll1I = (double[])var2.get("gru.bias_hh");
      var1.IIIlIIIlIl11 = II1Il11l111II11IIl((double[])var2.get("head.weight"), 4, var1.II111l11IlIlII111Il);
      var1.l1l1ll1IlIIll1I1 = (double[])var2.get("head.bias");
      var1.l1IIl1I1IIII1I1lllII1 = II1Il11l111II11IIl((double[])var2.get("gate.weight"), 1, var1.II111l11IlIlII111Il)[0];
      var1.IIlI1IlI1Il1lI1IIl1IlII1lII11 = ((double[])var2.get("gate.bias"))[0];
      double[] var15 = new double[var1.II111l11IlIlII111Il];
      double var16 = 0.0;

      for (int var17 = 0; var17 < var4.size(); var17++) {
         var15 = var1.II1Il11l111II11IIl((double[])var4.get(var17), var15);
         double[] var18 = var1.IllI1l1l1(var15);
         double[] var19 = (double[])var5.get(var17);

         for (int var20 = 0; var20 < var19.length; var20++) {
            var16 = Math.max(var16, Math.abs(var18[var20] - var19[var20]));
         }
      }

      if (var16 > 1.0E-4) {
         throw new IOException("эталонные тики разошлись на " + var16 + " — раскладка весов не та");
      }

      System.out.println("агент загружен: скрытых " + var1.II111l11IlIlII111Il + ", эталон сошёлся (" + var16 + ")");
      return var1;
   }

   public Rotation lIIIIl11l111IIIIl1lI1I11I() {
      Rotation var1 = GA.I1IIIII1IIlIIllIlI1I1l1l1lIII();
      II1Il11l111II11IIl.II1Il11l111II11IIl_1 var2 = l1llII111lIIll();
      if (var2 == null) {
         this.reset();
         return GC.player == null ? var1 : new Rotation(GC.player.getYaw(), GC.player.getPitch(), true);
      }

      LivingEntity var3 = Aura.lIII11IlIIIlIIl1llllI11I.l1IlI11ll1l11II11();
      if (GC.player != null && var3 != null && var3.isAlive()) {
         int var4 = GC.player.age;
         if (var4 == this.II11Il1lI1l11I1I && this.lI11IlIIllI111I1lllIlIl1l111 != null) {
            return this.lI11IlIIllI111I1lllIlIl1l111;
         }

         if (this.lll11l1ll11I1I11I1III1l1l111 != Integer.MIN_VALUE && var4 != this.lll11l1ll11I1I11I1III1l1l111 + 1) {
            this.CloudSocial(var3.getId());
         } else if (var3.getId() != this.lll1II1lI1II11IlIlI) {
            this.CloudSocial(var3.getId());
         }

         this.lll11l1ll11I1I11I1III1l1l111 = var4;
         this.lll1II1lI1II11IlIlI = var3.getId();
         if (this.I1Il111Ill11 == null || this.I1Il111Ill11.length != var2.II111l11IlIlII111Il) {
            this.I1Il111Ill11 = new double[var2.II111l11IlIlII111Il];
         }

         Box var5 = var3.getBoundingBox();
         Vec3d var6 = GC.player.getEyePos();
         Vec3d var7 = var5.getCenter();
         double var8 = var7.x - var6.x;
         double var10 = var7.y - var6.y;
         double var12 = var7.z - var6.z;
         double var14 = Math.sqrt(var8 * var8 + var12 * var12);
         double var16 = Math.toDegrees(Math.atan2(-var8, var12));
         double var18 = Math.toDegrees(Math.atan2(-var10, var14));
         double var20 = 0.001;
         double var22 = 0.001;

         for (int var24 = 0; var24 < 8; var24++) {
            double var25 = ((var24 & 1) == 0 ? var5.minX : var5.maxX) - var6.x;
            double var27 = ((var24 & 2) == 0 ? var5.minY : var5.maxY) - var6.y;
            double var29 = ((var24 & 4) == 0 ? var5.minZ : var5.maxZ) - var6.z;
            double var31 = Math.sqrt(var25 * var25 + var29 * var29);
            var20 = Math.max(var20, Math.abs(lIll1Il1lll111l11l1I1llllI(Math.toDegrees(Math.atan2(-var25, var29)) - var16)));
            var22 = Math.max(var22, Math.abs(Math.toDegrees(Math.atan2(-var27, var31)) - var18));
         }

         double var48 = lIll1Il1lll111l11l1I1llllI(var16 - var1.I1lIlI1lI11I1lIIII());
         double var26 = var18 - var1.lIl11l1I1lllI1I1l();
         double var28 = Math.max(Math.hypot(var48, var26), 1.0E-6);
         PlayerInput var30 = GC.player.input.playerInput;
         double[] var49 = new double[var2.Il11l1l11I1l11IIIlIlIl111];
         var49[0] = I1lIIII1III1lIlIl1l(var48 / var20, -6.0, 6.0);
         var49[1] = I1lIIII1III1lIlIl1l(var26 / var22, -6.0, 6.0);
         var49[2] = Math.log1p(var28) / 5.0;
         var49[3] = var48 / var28;
         var49[4] = var26 / var28;
         var49[5] = Math.log1p(var20) / 3.0;
         var49[6] = Math.log1p(var22) / 3.0;
         var49[7] = var30.forward() ? 1.0 : 0.0;
         var49[8] = var30.backward() ? 1.0 : 0.0;
         var49[9] = var30.left() ? 1.0 : 0.0;
         var49[10] = var30.right() ? 1.0 : 0.0;
         var49[11] = var30.jump() ? 1.0 : 0.0;
         var49[12] = GC.player.isOnGround() ? 1.0 : 0.0;
         var49[13] = GC.player.isSprinting() ? 1.0 : 0.0;
         var49[14] = GC.player.getAttackCooldownProgress(0.0F);
         var49[15] = I1lIIII1III1lIlIl1l(this.lI1lIIIll1ll1IlI1I1I / 10.0, -6.0, 6.0);
         var49[16] = I1lIIII1III1lIlIl1l(this.Illl1l1l11lllIll111Il / 10.0, -6.0, 6.0);
         var49[17] = Math.min(Math.hypot(this.lI1lIIIll1ll1IlI1I1I, this.Illl1l1l11lllIll111Il), 60.0) / 10.0;
         this.I1Il111Ill11 = var2.II1Il11l111II11IIl(var49, this.I1Il111Ill11);
         double[] var32 = var2.IllI1l1l1(this.I1Il111Ill11);
         double var33 = 1.0 / (1.0 + Math.exp(-var32[4]));
         double var35 = 0.0;
         double var37 = 0.0;
         if (this.lIllIl1I11III1lI.nextDouble() >= var33) {
            var35 = var32[0] + Math.exp(var32[2]) * this.lIllIl1I11III1lI.nextGaussian();
            var37 = var32[1] + Math.exp(var32[3]) * this.lIllIl1I11III1lI.nextGaussian();
         }

         double var39 = var35 / 0.15190947 + this.Il1ll1l1IIlIIlIl1IIII11l11I111;
         double var41 = var37 / 0.15190947 + this.Ill1I1l1lII;
         long var43 = (long)var39;
         long var45 = (long)var41;
         this.Il1ll1l1IIlIIlIl1IIII11l11I111 = var39 - var43;
         this.Ill1I1l1lII = var41 - var45;
         this.lI1lIIIll1ll1IlI1I1I = var43 * 0.15190947;
         this.Illl1l1l11lllIll111Il = var45 * 0.15190947;
         Rotation var47 = var1.IlII1lII1lIIIll((float)this.lI1lIIIll1ll1IlI1I1I, (float)this.Illl1l1l11lllIll111Il);
         this.II1Il11l111II11IIl(var4, var47);
         return var47;
      } else {
         this.reset();
         if (GC.player != null) {
            GC.player.setYaw(var1.I1lIlI1lI11I1lIIII());
            GC.player.setPitch(var1.lIl11l1I1lllI1I1l());
         }

         return var1;
      }
   }

   public II1Il11l111II11IIl.II1Il11l111II11IIl_1 l1leIIal() {
      return null;
   }

   private static InputStream KeyEvent() throws IOException {
      if (__avt == 23070) {
         for (Path var1 : I1lIlIlII1111l) {
            if (Files.isRegularFile(var1)) {
               return Files.newInputStream(var1);
            }
         }

         InputStream var2 = II1Il11l111II11IIl.class.getClassLoader().getResourceAsStream("models/agent.json");
         if (var2 == null) {
            throw new IOException("agent.json не найден ни рядом с клиентом, ни в jar");
         } else {
            return var2;
         }
      } else {
         throw new IllegalStateException();
      }
   }

   private static double[][] II1Il11l111II11IIl(double[] var0, int var1, int var2) throws IOException {
      if (var0 != null && var0.length == var1 * var2) {
         double[][] var3 = new double[var1][var2];

         for (int var4 = 0; var4 < var1; var4++) {
            System.arraycopy(var0, var4 * var2, var3[var4], 0, var2);
         }

         return var3;
      } else {
         throw new IOException("не тот размер весов: ждали " + var1 + "x" + var2 + ", пришло " + (var0 == null ? 0 : var0.length));
      }
   }

   private void II1Il11l111II11IIl(int var1, Rotation var2) {
      this.II11Il1lI1l11I1I = var1;
      this.lI11IlIIllI111I1lllIlIl1l111 = var2;
   }

   private static void II1Il11l111II11IIl(JsonReader var0, List<double[]> var1) throws IOException {
      var0.beginArray();

      while (var0.hasNext()) {
         ArrayList var2 = new ArrayList();
         var0.beginArray();

         while (var0.hasNext()) {
            var2.add(var0.nextDouble());
         }

         var0.endArray();
         double[] var3 = new double[var2.size()];

         for (int var4 = 0; var4 < var3.length; var4++) {
            var3[var4] = (Double)var2.get(var4);
         }

         var1.add(var3);
      }

      var0.endArray();
   }

   public void reset() {
      this.CloudSocial(Integer.MIN_VALUE);
   }

   public boolean lll1I11l1111II111IlIlI1Il() {
      return l1llII111lIIll() != null;
   }

   private static synchronized II1Il11l111II11IIl.II1Il11l111II11IIl_1 l1llII111lIIll() {
      if (__avt == 23070) {
         if (IlIll1111I1l1I1lII1) {
            return II1l111l1111I111lIIIlIlII1l1lI;
         }

         IlIll1111I1l1I1lII1 = true;

         try (InputStreamReader var0 = new InputStreamReader(KeyEvent(), StandardCharsets.UTF_8)) {
            JsonReader var1 = new JsonReader(var0);

            try {
               II1l111l1111I111lIIIlIlII1l1lI = II1Il11l111II11IIl(var1);
            } catch (Throwable var6) {
               try {
                  var1.close();
               } catch (Throwable var5) {
                  var6.addSuppressed(var5);
               }

               throw var6;
            }

            var1.close();
         } catch (Exception var8) {
            System.out.println("агент не загрузился: " + var8);
            II1l111l1111I111lIIIlIlII1l1lI = null;
         }

         return II1l111l1111I111lIIIlIlII1l1lI;
      } else {
         throw new IllegalStateException();
      }
   }

   private void CloudSocial(int var1) {
      this.I1Il111Ill11 = null;
      this.Il1ll1l1IIlIIlIl1IIII11l11I111 = 0.0;
      this.Ill1I1l1lII = 0.0;
      this.lI1lIIIll1ll1IlI1I1I = 0.0;
      this.Illl1l1l11lllIll111Il = 0.0;
      this.lll1II1lI1II11IlIlI = var1;
      this.lll11l1ll11I1I11I1III1l1l111 = Integer.MIN_VALUE;
      this.II11Il1lI1l11I1I = Integer.MIN_VALUE;
      this.lI11IlIIllI111I1lllIlIl1l111 = null;
   }

   public static final class II1Il11l111II11IIl_1 {
      int Il11l1l11I1l11IIIlIlIl111;
      int II111l11IlIlII111Il;
      double I1lIIIll1lIl11I1111lII;
      double I111l11lIl1llIIl1IlI1I1lII1;
      double[][] ll11llIIl1II1lI1Il1I;
      double[][] IIll11lI1IlII11l1l1I1lI1;
      double[] l1l111l111llllll1ll1l1111ll1;
      double[] I1IlI1ll1I;
      double[][] IIIlIIIlIl11;
      double[] l1l1ll1IlIIll1I1;
      double[] l1IIl1I1IIII1I1lllII1;
      double IIlI1IlI1Il1lI1IIl1IlII1lII11;
      private static final int __avt = 23070;

      double[] IllI1l1l1(double[] var1) {
         if (__avt != 23070) {
            throw new IllegalStateException();
         }

         double[] var2 = new double[5];

         for (int var3 = 0; var3 < 4; var3++) {
            double var4 = this.l1l1ll1IlIIll1I1[var3];

            for (int var6 = 0; var6 < this.II111l11IlIlII111Il; var6++) {
               var4 += this.IIIlIIIlIl11[var3][var6] * var1[var6];
            }

            var2[var3] = var3 < 2 ? var4 : Math.max(this.I1lIIIll1lIl11I1111lII, Math.min(this.I111l11lIl1llIIl1IlI1I1lII1, var4));
         }

         double var7 = this.IIlI1IlI1Il1lI1IIl1IlII1lII11;

         for (int var5 = 0; var5 < this.II111l11IlIlII111Il; var5++) {
            var7 += this.l1IIl1I1IIII1I1lllII1[var5] * var1[var5];
         }

         var2[4] = var7;
         return var2;
      }

      private static int __aetherealVaultGate() {
         return 23070;
      }

      double[] II1Il11l111II11IIl(double[] var1, double[] var2) {
         if (__avt != 23070) {
            throw new IllegalStateException();
         }

         double[] var3 = new double[3 * this.II111l11IlIlII111Il];
         double[] var4 = new double[3 * this.II111l11IlIlII111Il];

         for (int var5 = 0; var5 < 3 * this.II111l11IlIlII111Il; var5++) {
            double var6 = this.l1l111l111llllll1ll1l1111ll1[var5];

            for (int var8 = 0; var8 < this.Il11l1l11I1l11IIIlIlIl111; var8++) {
               var6 += this.ll11llIIl1II1lI1Il1I[var5][var8] * var1[var8];
            }

            var3[var5] = var6;
            double var15 = this.I1IlI1ll1I[var5];

            for (int var10 = 0; var10 < this.II111l11IlIlII111Il; var10++) {
               var15 += this.IIll11lI1IlII11l1l1I1lI1[var5][var10] * var2[var10];
            }

            var4[var5] = var15;
         }

         double[] var13 = new double[this.II111l11IlIlII111Il];

         for (int var14 = 0; var14 < this.II111l11IlIlII111Il; var14++) {
            double var7 = 1.0 / (1.0 + Math.exp(-(var3[var14] + var4[var14])));
            double var9 = 1.0 / (1.0 + Math.exp(-(var3[this.II111l11IlIlII111Il + var14] + var4[this.II111l11IlIlII111Il + var14])));
            double var11 = Math.tanh(var3[2 * this.II111l11IlIlII111Il + var14] + var7 * var4[2 * this.II111l11IlIlII111Il + var14]);
            var13[var14] = (1.0 - var9) * var11 + var9 * var2[var14];
         }

         return var13;
      }
   }
}
