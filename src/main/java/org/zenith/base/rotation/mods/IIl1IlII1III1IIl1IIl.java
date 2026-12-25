package org.zenith.base.rotation.mods;

import java.io.IOException;
import java.io.InputStream;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.List;
import java.util.Random;
import java.util.concurrent.CompletableFuture;
import net.minecraft.entity.LivingEntity;
import net.minecraft.util.PlayerInput;
import net.minecraft.util.math.Box;
import net.minecraft.util.math.Vec3d;
import org.zenith.I11IlIlI1II111IIIlIIlI1l;
import org.zenith.I1l1I1II1ll1ll1111;
import org.zenith.Rotation;
import org.zenith.client.modules.impl.combat.Aura;

public final class IIl1IlII1III1IIl1IIl extends I1l1I1II1ll1ll1111 {
   private static final String ll11llI11I1IlllIlIl1I11I1I = "motor_v10.json";
   private static final String I1I1lIl1I1l = "models/motor_v10.json";
   private static final List<Path> I1IIIlIlI1l11llIlII1 = List.of(
      Path.of("motor_v10.json"), Path.of("models", "motor_v10.json"), Path.of("..", "models", "motor_v10.json")
   );
   private static final int lI1lIl1IIlI11l11Ill = Integer.MIN_VALUE;
   private static volatile MotorNet II11l1IllI111II1l11l1;
   private static volatile boolean IlIll1111I1l1I1lII1;
   private static volatile CompletableFuture<?> II1IIIl1ll111III11II1IlllII1;
   private static volatile String status = "не загружался";
   private final Random l1l1llIIl1I1lI = new Random();
   private double[][] lIl1III1ll1llII11I111IlII;
   private final double[] ll1l1111ll1l = new double[2];
   private int lll11l1ll11I1I11I1III1l1l111 = Integer.MIN_VALUE;
   private int II11Il1lI1l11I1I = Integer.MIN_VALUE;
   private Rotation lI11IlIIllI111I1lllIlIl1l111;
   private static final int __avt = __aetherealVaultGate();

   private static int __aetherealVaultGate() {
      return 23070;
   }

   public boolean lll1I11l1111II111IlIlI1Il() {
      return I1I1l1llIl1lI() != null;
   }

   public static String l1II1IlIlIlIlI11I1() {
      return status;
   }

   public Rotation lIIIIl11l111IIIIl1lI1I11I() {
      Rotation var1 = GA.I1IIIII1IIlIIllIlI1I1l1l1lIII();
      if (!l11111IllI11llI1I1l()) {
         this.reset();
         return var1;
      }

      MotorNet var2 = II11l1IllI111II1l11l1;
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
            this.reset();
         }

         this.lll11l1ll11I1I11I1III1l1l111 = var4;
         if (this.lIl1III1ll1llII11I111IlII == null) {
            this.lIl1III1ll1llII11I111IlII = new double[var2.II1llll1l111l11l11Illl1IIlIll][2];
         }

         Box var5 = var3.getBoundingBox();
         Vec3d var6 = GC.player.getEyePos();
         PlayerInput var7 = GC.player.input.playerInput;
         double[] var8 = new double[]{
            var7.forward() ? 1.0 : 0.0, var7.backward() ? 1.0 : 0.0, var7.left() ? 1.0 : 0.0, var7.right() ? 1.0 : 0.0, var7.jump() ? 1.0 : 0.0
         };
         double[] var9 = MotorNet.II1Il11l111II11IIl(
            var1.I1lIlI1lI11I1lIIII(),
            var1.lIl11l1I1lllI1I1l(),
            new double[]{var6.x, var6.y, var6.z},
            new double[]{var5.minX, var5.minY, var5.minZ, var5.maxX, var5.maxY, var5.maxZ},
            var8,
            GC.player.isOnGround() ? 1.0 : 0.0,
            GC.player.isSprinting() ? 1.0 : 0.0,
            GC.player.getAttackCooldownProgress(0.0F)
         );
         Vec3d var10 = GC.player.getVelocity();
         var9 = var2.II1Il11l111II11IIl(var9, var1.I1lIlI1lI11I1lIIII(), new double[]{var10.x, var10.y, var10.z});
         double[] var11 = new double[var2.l1I1IlIII1I1lI11IIII];

         for (int var12 = 0; var12 < var11.length; var12++) {
            var11[var12] = this.l1l1llIIl1I1lI.nextDouble();
         }

         MotorNet.II1Il11l111II11IIl var21 = var2.II1Il11l111II11IIl(this.lIl1III1ll1llII11I111IlII, var9, this.ll1l1111ll1l, var11);
         double var13 = l1IlI1lll();
         double var15 = var21.I1ll1IIlIl11111lIlIIIIIIlllI1l * var13;
         double var17 = var21.l1lIIlIl1I11lI11lI1l111I * var13;

         for (int var19 = 0; var19 + 1 < this.lIl1III1ll1llII11I111IlII.length; var19++) {
            this.lIl1III1ll1llII11I111IlII[var19] = this.lIl1III1ll1llII11I111IlII[var19 + 1];
         }

         this.lIl1III1ll1llII11I111IlII[this.lIl1III1ll1llII11I111IlII.length - 1] = new double[]{var15, var17};
         this.ll1l1111ll1l[0] = var21.I1ll1IIlIl11111lIlIIIIIIlllI1l;
         this.ll1l1111ll1l[1] = var21.l1lIIlIl1I11lI11lI1l111I;
         Rotation var22 = var1.IlII1lII1lIIIll((float)var15, (float)var17);
         this.II11Il1lI1l11I1I = var4;
         this.lI11IlIIllI111I1lllIlIl1l111 = var22;
         return var22;
      } else {
         this.reset();
         if (GC.player != null) {
            GC.player.setYaw(var1.I1lIlI1lI11I1lIIII());
            GC.player.setPitch(var1.lIl11l1I1lllI1I1l());
         }

         return var1;
      }
   }

   private static boolean l11111IllI11llI1I1l() {
      if (__avt == 23070) {
         if (IlIll1111I1l1I1lII1) {
            return true;
         }

         if (II1IIIl1ll111III11II1IlllII1 == null) {
            synchronized (IIl1IlII1III1IIl1IIl.class) {
               if (II1IIIl1ll111III11II1IlllII1 == null && !IlIll1111I1l1I1lII1) {
                  II1IIIl1ll111III11II1IlllII1 = CompletableFuture.runAsync(IIl1IlII1III1IIl1IIl::I1I1l1llIl1lI);
               }
            }
         }

         return IlIll1111I1l1I1lII1;
      } else {
         throw new IllegalStateException();
      }
   }

   private static double l1IlI1lll() {
      double var0 = (Double)GC.options.getMouseSensitivity().getValue() * 0.6F + 0.2F;
      return var0 * var0 * var0 * 8.0 * 0.15;
   }

   private static synchronized MotorNet I1I1l1llIl1lI() {
      if (__avt != 23070) {
         throw new IllegalStateException();
      }

      if (IlIll1111I1l1I1lII1) {
         return II11l1IllI111II1l11l1;
      }

      MotorNet var0 = null;

      try (InputStream var1 = KeyEvent()) {
         var0 = MotorNet.Ill111IlI11l(var1);
         status = "NeuroMotor загружен. " + var0.lIlIIII11llIllI1lIlIl;
      } catch (Exception var11) {
         var0 = null;
         status = "NeuroMotor НЕ загружен: " + var11.getMessage();
      } finally {
         II11l1IllI111II1l11l1 = var0;
         IlIll1111I1l1I1lII1 = true;
      }

      System.out.println(status);
      if (GC != null && GC.player != null) {
         String var13 = status;
         GC.execute(() -> I11IlIlI1II111IIIlIIlI1l.lI1Il1ll1l1l11III(var13));
      }

      return var0;
   }

   public void reset() {
      this.lIl1III1ll1llII11I111IlII = null;
      this.ll1l1111ll1l[0] = 0.0;
      this.ll1l1111ll1l[1] = 0.0;
      this.lll11l1ll11I1I11I1III1l1l111 = Integer.MIN_VALUE;
      this.II11Il1lI1l11I1I = Integer.MIN_VALUE;
      this.lI11IlIIllI111I1lllIlIl1l111 = null;
   }

   private static InputStream KeyEvent() throws IOException {
      for (Path var1 : I1IIIlIlI1l11llIlII1) {
         if (Files.isRegularFile(var1)) {
            return Files.newInputStream(var1);
         }
      }

      InputStream var2 = IIl1IlII1III1IIl1IIl.class.getClassLoader().getResourceAsStream("models/motor_v10.json");
      if (var2 == null) {
         throw new IOException("motor_v10.json не найден ни рядом с клиентом, ни в jar");
      } else {
         return var2;
      }
   }
}
