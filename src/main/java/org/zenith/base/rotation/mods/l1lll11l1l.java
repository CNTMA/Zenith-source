package org.zenith.base.rotation.mods;

import com.darkmagician6.eventapi.EventManager;
import com.darkmagician6.eventapi.EventTarget;
import java.io.BufferedWriter;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.io.InputStream;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.StandardOpenOption;
import java.util.List;
import java.util.Random;
import java.util.concurrent.CompletableFuture;
import net.minecraft.client.option.GameOptions;
import net.minecraft.util.PlayerInput;
import org.zenith.I11IlIlI1II111IIIlIIlI1l;
import org.zenith.I1l1I1II1ll1ll1111;
import org.zenith.Rotation;
import org.zenith.ClientTickEvent;
import org.zenith.client.modules.impl.combat.Aura;
import org.zenith.client.modules.impl.player.AutoMineFT;
import org.zenith.client.modules.impl.player.AutoWarden;
import org.zenith.client.modules.impl.player.Nuker;

public class l1lll11l1l extends I1l1I1II1ll1ll1111 {
   private final String l1l111ll1I1111l1l1;
   private final int I11IIl1l11IIlI1111;
   private final double I111lllIII;
   private volatile BcCameraNet I1lIl1l11Illl1I1I1l111I;
   private CompletableFuture<Void> II1IIIl1ll111III11II1IlllII1;
   private volatile String status = "не загружался";
   private volatile boolean failed;
   private final Random llIllIlI1III1ll11lI11IlI1 = new Random();
   private BcCameraNet.IllI1l1l1 IIIIIIl1lI1I11lIl11l1IlI1ll11l;
   private long IIIlIllllI1IlIll;
   private long lI1l1I1Il11Ill1lI = Long.MIN_VALUE;
   private long IIII111l11llll = Long.MIN_VALUE;
   private Rotation lII11l1IllI1IIllI111Il;
   private Object ll11IIll1l11l1l1111I1;
   private double IIIlII11IIlIllllI11IIlIll1ll;
   private double lll1I1IIlllI11lI11IIlllI;
   private boolean I11IIll1llI1lI11Il1IllI1;
   private float Ill111l1IIIll1ll1IllI = 1.0F;
   private static final int l1lIlII1l1I11ll11III1I11lI = 72000;
   private BufferedWriter I111II1l11;
   private int l1Illl1lllllll1l1l1l1IlI11l1;
   private static final int __avt = 23070;

   public boolean lII1lIIIII11lII11IIll1IllI() {
      return this.failed;
   }

   public String l1II1IlIlIlIlI11I1() {
      if (__avt == 23070) {
         return this.status;
      } else {
         throw new IllegalStateException();
      }
   }

   private static int __aetherealVaultGate() {
      return 23070;
   }

   public l1lll11l1l() {
      this("bc_camera_err.json", 6, 1.0);
   }

   private void II1Il11l111II11IIl(BcCameraNet.l1lll11l1l var1, double[] var2, double[] var3, double[] var4, double var5, float var7) {
      if (this.l1Illl1lllllll1l1l1l1IlI11l1 < 72000) {
         try {
            if (this.I111II1l11 == null) {
               this.I111II1l11 = Files.newBufferedWriter(
                  Path.of("bc_camera" + this.I11IIl1l11IIlI1111 + "_log.csv"), StandardCharsets.UTF_8, StandardOpenOption.CREATE, StandardOpenOption.APPEND
               );
               StringBuilder var8 = new StringBuilder(
                  "tick,grid,cooldown,x,y,z,keys,on_ground,hcoll,attack,tgt_id,tx,ty,tz,yaw,pitch,my,mode,mv_ok,act_yaw,act_pitch,q_yaw,q_pitch,cam_yaw,cam_pitch,model"
               );

               for (int var9 = 0; var9 < var2.length; var9++) {
                  var8.append(",f").append(var9);
               }

               this.I111II1l11.write(var8.append('\n').toString());
            }

            StringBuilder var15 = new StringBuilder(512);
            var15.append(this.IIIlIllllI1IlIll)
               .append(',')
               .append(var5)
               .append(',')
               .append(var7)
               .append(',')
               .append(var1.I1IIl1l1I)
               .append(',')
               .append(var1.I11IlIIlI11l111lIIlIl1lIl)
               .append(',')
               .append(var1.lIlIlI1l11lI1ll1lIll1I)
               .append(',')
               .append(var1.Il1IllI1lll1lI11lll1Il)
               .append(',')
               .append(var1.IIIlIIllI1I1lI111I11lIl1lIIl ? 1 : 0)
               .append(',')
               .append(var1.l1ll1IIlll1ll ? 1 : 0)
               .append(',')
               .append(var1.l11IIl1Il1l1llIIlIIl11I ? 1 : 0)
               .append(',')
               .append(var1.ll11lIllIll1I)
               .append(',')
               .append(var1.I11II1III11I1lll1l11)
               .append(',')
               .append(var1.lI1llIIIlllllI)
               .append(',')
               .append(var1.llIIll11l1l11IIIll)
               .append(',')
               .append(var1.I1Il1IlIl1llIlIl1Il1l1IlllI)
               .append(',')
               .append(var1.IIll111111I1lIIIl1III11l)
               .append(',')
               .append(var1.l1IlllIlI1IIIlll1llI11I1IIII)
               .append(',')
               .append(var1.IIIIl1lI1l1Il1IIllI1I1lllII)
               .append(',')
               .append(var1.l11lI1ll1IIl ? 1 : 0)
               .append(',')
               .append(var3[0])
               .append(',')
               .append(var3[1])
               .append(',')
               .append(var4[0])
               .append(',')
               .append(var4[1])
               .append(',')
               .append(GC.player.getYaw())
               .append(',')
               .append(GC.player.getPitch())
               .append(',')
               .append(this.I1lIl1l11Illl1I1I1l111I != null ? this.I1lIl1l11Illl1I1I1l111I.source : "?");

            for (double var12 : var2) {
               var15.append(',').append((float)var12);
            }

            this.I111II1l11.write(var15.append('\n').toString());
            if (++this.l1Illl1lllllll1l1l1l1IlI11l1 % 20 == 0) {
               this.I111II1l11.flush();
            }
         } catch (IOException var14) {
            this.l1Illl1lllllll1l1l1l1IlI11l1 = 72000;
         }
      }
   }

   public void reset() {
      this.IIIIIIl1lI1I11lIl11l1IlI1ll11l = null;
      this.lII11l1IllI1IIllI111Il = null;
      this.I11IIll1llI1lI11Il1IllI1 = false;
      this.ll11IIll1l11l1l1111I1 = null;
   }

   @EventTarget
   public void onClientTick(ClientTickEvent var1) {
      this.IIIlIllllI1IlIll++;
      boolean var2 = AutoWarden.l1Il11l1III1I1l11lIl1lI11IIIl.isEnabled()
         || Nuker.l1I1IIl11ll11IllllIIIl.lI1IlIl11lIl1111l()
         || AutoMineFT.III1I11II11l1llIl.lI1IlIl11lIl1111l();
      boolean var3 = this.IIII111l11llll == this.IIIlIllllI1IlIll - 1L;
      if (GC.player != null && GC.world != null && (var2 || var3)) {
         if (this.lII1l1lIl1111l11() != null) {
            if (this.IIIIIIl1lI1I11lIl11l1IlI1ll11l == null || GC.world != this.ll11IIll1l11l1l1111I1) {
               this.IIIIIIl1lI1I11lIl11l1IlI1ll11l = this.I1lIl1l11Illl1I1I1l111I.ll1I111lllIIlIl1I1l1Il1l1();
               this.I11IIll1llI1lI11Il1IllI1 = false;
            }

            this.ll11IIll1l11l1l1111I1 = GC.world;
         }
      } else {
         this.reset();
      }
   }

   public l1lll11l1l(String var1, int var2, double var3) {
      this.l1l111ll1I1111l1l1 = var1;
      this.I11IIl1l11IIlI1111 = var2;
      this.I111lllIII = var3;
      EventManager.register(this);
   }

   private static double l1IlI1lll() {
      double var0 = (Double)GC.options.getMouseSensitivity().getValue() * 0.6F + 0.2F;
      return var0 * var0 * var0 * 8.0 * 0.15;
   }

   public Rotation l1lll11l1l(Rotation var1) {
      Rotation var2 = Gy.PotionItemFilter().I1IIIII1IIlIIllIlI1I1l1l1lIII();
      BcCameraNet var3 = this.I1lIl1l11Illl1I1I1l111I;
      if (var3 == null || this.IIIIIIl1lI1I11lIl11l1IlI1ll11l == null) {
         return var2;
      }

      if (this.lI1l1I1Il11Ill1lI == this.IIIlIllllI1IlIll && this.lII11l1IllI1IIllI111Il != null) {
         this.IIII111l11llll = this.IIIlIllllI1IlIll;
         return this.lII11l1IllI1IIllI111Il;
      }

      if (var3.I11I111ll >= 0.0) {
         var3.I11I111ll = Aura.lIII11IlIIIlIIl1llllI11I.lIl1IIlI1111IlIIlIIl1l1();
      }

      double var4 = var2.I1lIlI1lI11I1lIIII();
      double var6 = var2.lIl11l1I1lllI1I1l();
      BcCameraNet.l1lll11l1l var8 = new BcCameraNet.l1lll11l1l();
      var8.I1IIl1l1I = GC.player.getX();
      var8.I11IlIIlI11l111lIIlIl1lIl = GC.player.getY();
      var8.lIlIlI1l11lI1ll1lIll1I = GC.player.getZ();
      PlayerInput var9 = GC.player.input.playerInput;
      var8.Il1IllI1lll1lI11lll1Il = (var9.forward() ? 1 : 0)
         | (var9.backward() ? 2 : 0)
         | (var9.left() ? 4 : 0)
         | (var9.right() ? 8 : 0)
         | (var9.jump() ? 16 : 0)
         | (var9.sneak() ? 32 : 0)
         | (var9.sprint() ? 64 : 0);
      var8.IIIlIIllI1I1lI111I11lIl1lIIl = GC.player.isOnGround();
      var8.l1ll1IIlll1ll = GC.player.horizontalCollision;
      float var10 = GC.player.getAttackCooldownProgress(0.0F);
      var8.l11IIl1Il1l1llIIlIIl11I = var10 < this.Ill111l1IIIll1ll1IllI - 1.0E-4F;
      this.Ill111l1IIIll1ll1IllI = var10;
      double var11 = (var8.Il1IllI1lll1lI11lll1Il >> 5 & 1) != 0 ? 1.27 : 1.62;
      double[] var13 = BcCameraNet.IllI1l1l1(var1.I1lIlI1lI11I1lIIII(), var1.lIl11l1I1lllI1I1l());
      double var14 = 3.0;
      var8.I11II1III11I1lll1l11 = var8.I1IIl1l1I + var13[0] * var14;
      var8.lI1llIIIlllllI = var8.I11IlIIlI11l111lIIlIl1lIl + var11 + var13[1] * var14 - 0.9;
      var8.llIIll11l1l11IIIll = var8.lIlIlI1l11lI1ll1lIll1I + var13[2] * var14;
      var8.ll11lIllIll1I = 0;
      var8.lIIllllllI11Ill = 1;
      var8.II1IllII1l1I = false;
      var8.I1Il1IlIl1llIlIl1Il1l1IlllI = var4;
      var8.IIll111111I1lIIIl1III11l = var6;
      if (this.I11IIll1llI1lI11Il1IllI1) {
         var8.l1IlllIlI1IIIlll1llI11I1IIII = var4 - this.IIIlII11IIlIllllI11IIlIll1ll;
         var8.IIIIl1lI1l1Il1IIllI1I1lllII = var6 - this.lll1I1IIlllI11lI11IIlllI;
         var8.l11lI1ll1IIl = Math.abs(var8.l1IlllIlI1IIIlll1llI11I1IIII) <= 180.0;
      } else {
         var8.l11lI1ll1IIl = false;
      }

      this.IIIlII11IIlIllllI11IIlIll1ll = var4;
      this.lll1I1IIlllI11lI11IIlllI = var6;
      this.I11IIll1llI1lI11Il1IllI1 = true;
      this.IIIIIIl1lI1I11lIl11l1IlI1ll11l.l1I1IlllIlI(var8);
      double var16 = l1IlI1lll();
      if (this.IIII111l11llll != this.IIIlIllllI1IlIll - 1L) {
         this.IIIIIIl1lI1I11lIl11l1IlI1ll11l.I1ll1lIIIlllI11l();
      }

      GameOptions var18 = GC.options;
      int var19 = (var18.forwardKey.isPressed() ? 1 : 0)
         | (var18.backKey.isPressed() ? 2 : 0)
         | (var18.leftKey.isPressed() ? 4 : 0)
         | (var18.rightKey.isPressed() ? 8 : 0)
         | (var18.jumpKey.isPressed() ? 16 : 0)
         | (var18.sneakKey.isPressed() ? 32 : 0)
         | (var18.sprintKey.isPressed() ? 64 : 0);
      double[] var20 = var3.II1Il11l111II11IIl(this.IIIIIIl1lI1I11lIl11l1IlI1ll11l, var16);
      double[] var21 = var3.IllI1l1l1(var20, var19);
      double[] var22 = var3.II1Il11l111II11IIl(this.IIIIIIl1lI1I11lIl11l1IlI1ll11l, var21, var16, this.llIllIlI1III1ll11lI11IlI1);
      double[] var23 = BcCameraNet.II1Il11l111II11IIl(this.IIIIIIl1lI1I11lIl11l1IlI1ll11l, var22[0], var22[1], var16, var6);
      this.lII11l1IllI1IIllI111Il = var2.IlII1lII1lIIIll((float)var23[0], (float)var23[1]);
      this.lI1l1I1Il11Ill1lI = this.IIIlIllllI1IlIll;
      this.IIII111l11llll = this.IIIlIllllI1IlIll;
      this.II1Il11l111II11IIl(var8, var21, var22, var23, var16, var10);
      return this.lII11l1IllI1IIllI111Il;
   }

   private synchronized BcCameraNet lII1l1lIl1111l11() {
      if (__avt == 23070) {
         if (this.I1lIl1l11Illl1I1I1l111I != null) {
            return this.I1lIl1l11Illl1I1I1l111I;
         }

         if (this.II1IIIl1ll111III11II1IlllII1 == null) {
            this.II1IIIl1ll111III11II1IlllII1 = CompletableFuture.runAsync(() -> {
               try (InputStream var1 = this.KeyEvent()) {
                  BcCameraNet var2 = BcCameraNet.lIIl11l111lIIl1ll(var1);
                  var2.ll11III11I11l1Il1l1IIllI = this.I111lllIII;
                  this.status = "BcError загружен (" + this.l1l111ll1I1111l1l1 + "). " + var2.lIlIIII11llIllI1lIlIl;
                  this.I1lIl1l11Illl1I1I1l111I = var2;
               } catch (Exception var6) {
                  this.status = "BcError НЕ загружен (" + this.l1l111ll1I1111l1l1 + "): " + var6.getMessage();
                  this.failed = true;
               }

               System.out.println(this.status);
               if (GC != null) {
                  String var7 = this.status;
                  GC.execute(() -> {
                     if (GC.player != null) {
                        I11IlIlI1II111IIIlIIlI1l.lI1Il1ll1l1l11III(var7);
                     }
                  });
               }
            });
         }

         return null;
      } else {
         throw new IllegalStateException();
      }
   }

   private InputStream KeyEvent() throws IOException {
      for (Path var2 : List.of(Path.of(this.l1l111ll1I1111l1l1), Path.of("models", this.l1l111ll1I1111l1l1), Path.of("..", "models", this.l1l111ll1I1111l1l1))) {
         if (Files.isRegularFile(var2)) {
            return Files.newInputStream(var2);
         }
      }

      InputStream var3 = l1lll11l1l.class.getClassLoader().getResourceAsStream("models/" + this.l1l111ll1I1111l1l1);
      if (var3 == null) {
         throw new FileNotFoundException(this.l1l111ll1I1111l1l1 + " не найден ни рядом с клиентом, ни в jar");
      } else {
         return var3;
      }
   }

   public boolean lll1I11l1111II111IlIlI1Il() {
      return this.I1lIl1l11Illl1I1I1l111I != null && this.IIIIIIl1lI1I11lIl11l1IlI1ll11l != null;
   }
}
