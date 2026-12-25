package org.zenith.base.rotation.mods;

import com.darkmagician6.eventapi.EventManager;
import com.darkmagician6.eventapi.EventTarget;
import java.io.BufferedWriter;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.io.InputStream;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.NoSuchFileException;
import java.nio.file.Path;
import java.nio.file.StandardOpenOption;
import java.util.List;
import java.util.Random;
import java.util.concurrent.CompletableFuture;
import net.minecraft.client.option.GameOptions;
import net.minecraft.entity.LivingEntity;
import net.minecraft.util.PlayerInput;
import org.zenith.I11IlIlI1II111IIIlIIlI1l;
import org.zenith.I1l1I1II1ll1ll1111;
import org.zenith.Rotation;
import org.zenith.ClientTickEvent;
import org.zenith.PlayerInputEvent;
import org.zenith.client.modules.impl.combat.Aura;

public class IllI1l1l1 extends I1l1I1II1ll1ll1111 {
   private final String l11lII1lI1ll1II1IIl;
   private final int l1lIlIIlII11IIlIl1IIl11I;
   private final double Il11l1ll1IIlI1Il1lll1;
   private volatile BcCameraNet I1lIl1l11Illl1I1I1l111I;
   private CompletableFuture<Void> II1IIIl1ll111III11II1IlllII1;
   private volatile String status = "не загружался";
   private static volatile int lIIIllIl1lllIIIIllllll;
   private final Random II1I1l11Ill1lll11ll = new Random();
   private BcCameraNet.IllI1l1l1 IIIIIIl1lI1I11lIl11l1IlI1ll11l;
   private long IIIlIllllI1IlIll;
   private long lI1111l1lIll1lll11I1ll1l = Long.MIN_VALUE;
   private long IIII111l11llll = Long.MIN_VALUE;
   private Rotation lII11l1IllI1IIllI111Il;
   private Object ll11IIll1l11l1l1111I1;
   private double IIIlII11IIlIllllI11IIlIll1ll;
   private double lll1I1IIlllI11lI11IIlllI;
   private boolean I11IIll1llI1lI11Il1IllI1;
   private boolean Il1lllIII1l111lIIll = true;
   private int lI1lIl11Il111I = -1;
   private float Ill111l1IIIll1ll1IllI = 1.0F;
   private int IlIIll1l1lllll1I;
   private static final int I1I11ll1ll1l1lIlIllIl = 72000;
   private BufferedWriter I111II1l11;
   private int l1Illl1lllllll1l1l1l1IlI11l1;
   private int lllIlI1II;
   private volatile KeyFixNet llII1lllIll1l11;
   private double[] IIIIllII11l1111IIllI1Ill;
   private long ll11I111111l111I11lIIl = Long.MIN_VALUE;
   private int Il1II11lI11I11IIllI1llI = -1;
   private static final int __avt = 23070;

   public IllI1l1l1(String var1, int var2) {
      this(var1, var2, 1.0);
   }

   private InputStream lIIIIIll1IIlIllIIl11IlllI1ll(String var1) throws IOException {
      for (Path var3 : List.of(Path.of(var1), Path.of("models", var1), Path.of("..", "models", var1))) {
         if (Files.isRegularFile(var3)) {
            return Files.newInputStream(var3);
         }
      }

      InputStream var4 = IllI1l1l1.class.getClassLoader().getResourceAsStream("models/" + var1);
      if (var4 == null) {
         throw new FileNotFoundException(var1 + " не найден ни рядом с клиентом, ни в jar");
      } else {
         return var4;
      }
   }

   private InputStream KeyEvent() throws IOException {
      return this.lIIIIIll1IIlIllIIl11IlllI1ll(this.l11lII1lI1ll1II1IIl);
   }

   @EventTarget
   public void onClientTick(ClientTickEvent var1) {
      this.IIIlIllllI1IlIll++;
      if (GC.player != null
         && GC.world != null
         && Aura.lIII11IlIIIlIIl1llllI11I.isEnabled()
         && Aura.lIII11IlIIIlIIl1llllI11I.l1111IlIlIII1ll1I(this.l1lIlIIlII11IIlIl1IIl11I)) {
         BcCameraNet var2 = this.lII1l1lIl1111l11();
         if (var2 == null) {
            this.reset();
         } else {
            if ((this.l1lIlIIlII11IIlIl1IIl11I == 4 || this.l1lIlIIlII11IIlIl1IIl11I == 5) && var2.I11I111ll >= 0.0) {
               var2.I11I111ll = Aura.lIII11IlIIIlIIl1llllI11I.lIl1IIlI1111IlIIlIIl1l1();
            }

            if (this.IIIIIIl1lI1I11lIl11l1IlI1ll11l == null || GC.world != this.ll11IIll1l11l1l1111I1) {
               this.IIIIIIl1lI1I11lIl11l1IlI1ll11l = var2.ll1I111lllIIlIl1I1l1Il1l1();
               this.I11IIll1llI1lI11Il1IllI1 = false;
            }

            this.ll11IIll1l11l1l1111I1 = GC.world;
            Rotation var3 = Gy.PotionItemFilter().I1IIIII1IIlIIllIlI1I1l1l1lIII();
            double var4 = var3.I1lIlI1lI11I1lIIII();
            double var6 = var3.lIl11l1I1lllI1I1l();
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
            int var10 = lIIIllIl1lllIIIIllllll;
            float var11 = GC.player.getAttackCooldownProgress(0.0F);
            var8.l11IIl1Il1l1llIIlIIl11I = var10 != this.IlIIll1l1lllll1I || var11 < this.Ill111l1IIIll1ll1IllI - 1.0E-4F;
            this.IlIIll1l1lllll1I = var10;
            this.Ill111l1IIIll1ll1IllI = var11;
            LivingEntity var12 = Aura.lIII11IlIIIlIIl1llllI11I.l1IlI11ll1l11II11();
            if (var12 != null && var12.isAlive()) {
               var8.I11II1III11I1lll1l11 = var12.getX();
               var8.lI1llIIIlllllI = var12.getY();
               var8.llIIll11l1l11IIIll = var12.getZ();
               var8.ll11lIllIll1I = var12.getId();
               var8.lIIllllllI11Ill = 1;
               var8.II1IllII1l1I = var12.isSneaking();
            }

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
            if (this.l1lIlIIlII11IIlIl1IIl11I == 4 || this.l1lIlIIlII11IIlIl1IIl11I == 5) {
               if (var8.ll11lIllIll1I < 0 || var12 == null || !var12.isAlive()) {
                  this.Il1lllIII1l111lIIll = true;
                  this.lII11l1IllI1IIllI111Il = null;
                  this.IIIIllII11l1111IIllI1Ill = null;
                  return;
               }

               if (this.Il1lllIII1l111lIIll || var8.ll11lIllIll1I != this.lI1lIl11Il111I) {
                  this.IIIIIIl1lI1I11lIl11l1IlI1ll11l.IlllIl1lIIlIII1IIIIl11I11I1();
                  this.Il1lllIII1l111lIIll = false;
               }

               this.lI1lIl11Il111I = var8.ll11lIllIll1I;
            }

            double var13 = l1IlI1lll();
            if (this.IIII111l11llll != this.IIIlIllllI1IlIll - 1L) {
               this.IIIIIIl1lI1I11lIl11l1IlI1ll11l.I1ll1lIIIlllI11l();
            }

            GameOptions var15 = GC.options;
            int var16 = (var15.forwardKey.isPressed() ? 1 : 0)
               | (var15.backKey.isPressed() ? 2 : 0)
               | (var15.leftKey.isPressed() ? 4 : 0)
               | (var15.rightKey.isPressed() ? 8 : 0)
               | (var15.jumpKey.isPressed() ? 16 : 0)
               | (var15.sneakKey.isPressed() ? 32 : 0)
               | (var15.sprintKey.isPressed() ? 64 : 0);
            double[] var17 = var2.II1Il11l111II11IIl(this.IIIIIIl1lI1I11lIl11l1IlI1ll11l, var13);
            this.IIIIllII11l1111IIllI1Ill = var17;
            this.ll11I111111l111I11lIIl = this.IIIlIllllI1IlIll;
            double[] var18 = var2.IllI1l1l1(var17, var16);
            double[] var19;
            if (var2.III1II1Il1()) {
               var19 = var2.IllI1l1l1(this.IIIIIIl1lI1I11lIl11l1IlI1ll11l, var17, var18, var13, this.II1I1l11Ill1lll11ll);
            } else if (var2.IIllI11llIl1l1l1l1Il1lIlll1lI != null) {
               var19 = var2.l1I1IlllIlI(this.IIIIIIl1lI1I11lIl11l1IlI1ll11l, var17, var18, var13, this.II1I1l11Ill1lll11ll);
            } else if (var2.Il1llI11II1l) {
               var19 = var2.II1Il11l111II11IIl(this.IIIIIIl1lI1I11lIl11l1IlI1ll11l, var17, var18, var13, this.II1I1l11Ill1lll11ll);
            } else {
               var19 = var2.II1Il11l111II11IIl(this.IIIIIIl1lI1I11lIl11l1IlI1ll11l, var18, var13, this.II1I1l11Ill1lll11ll);
            }

            var19 = var2.IllI1l1l1(var17, var19[0], var19[1]);
            double[] var20 = BcCameraNet.II1Il11l111II11IIl(this.IIIIIIl1lI1I11lIl11l1IlI1ll11l, var19[0], var19[1], var13, var6);
            this.lII11l1IllI1IIllI111Il = var3.IlII1lII1lIIIll((float)var20[0], (float)var20[1]);
            this.II1Il11l111II11IIl(var8, var18, var19, var20, var13, var11);
            this.lI1111l1lIll1lll11I1ll1l = this.IIIlIllllI1IlIll;
            this.lllIlI1II = 0;
         }
      } else {
         this.reset();
      }
   }

   private synchronized BcCameraNet lII1l1lIl1111l11() {
      if (this.I1lIl1l11Illl1I1I1l111I != null) {
         return this.I1lIl1l11Illl1I1I1l111I;
      }

      if (this.II1IIIl1ll111III11II1IlllII1 == null) {
         this.II1IIIl1ll111III11II1IlllII1 = CompletableFuture.runAsync(
            () -> {
               try (InputStream var1 = this.KeyEvent()) {
                  BcCameraNet var2 = BcCameraNet.lIIl11l111lIIl1ll(var1);
                  var2.ll11III11I11l1Il1l1IIllI = this.Il11l1ll1IIlI1Il1lll1;
                  this.status = this.name()
                     + " загружен ("
                     + this.l11lII1lI1ll1II1IIl
                     + ", температура ненулевых ходов "
                     + this.Il11l1ll1IIlI1Il1lll1
                     + "). "
                     + var2.lIlIIII11llIllI1lIlIl;
                  String var3 = this.IlII11lllIl1I1l1Il1l11llI();

                  try (InputStream var4 = this.lIIIIIll1IIlIllIIl11IlllI1ll(var3)) {
                     KeyFixNet var5 = KeyFixNet.I1lIIII1III1lIlIl1l(var4);
                     this.llII1lllIll1l11 = var5;
                     this.status = this.status + " | " + var5.lIlIIII11llIllI1lIlIl;
                  } catch (FileNotFoundException | NoSuchFileException var10) {
                     this.status = this.status + " | поправщика клавиш нет (" + var3 + ")";
                  } catch (Exception var11) {
                     this.status = this.status + " | поправщик клавиш НЕ загружен (" + var3 + "): " + var11.getMessage();
                  }

                  this.I1lIl1l11Illl1I1I1l111I = var2;
               } catch (Exception var13) {
                  this.status = this.name() + " НЕ загружен (" + this.l11lII1lI1ll1II1IIl + "): " + var13.getMessage();
               }

               System.out.println(this.status);
               if (GC != null) {
                  String var14 = this.status;
                  GC.execute(() -> {
                     if (GC.player != null) {
                        I11IlIlI1II111IIIlIIlI1l.lI1Il1ll1l1l11III(var14);
                     }
                  });
               }
            }
         );
      }

      return null;
   }

   private static double l1IlI1lll() {
      double var0 = (Double)GC.options.getMouseSensitivity().getValue() * 0.6F + 0.2F;
      return var0 * var0 * var0 * 8.0 * 0.15;
   }

   private String IlII11lllIl1I1l1Il1l11llI() {
      return this.l1lIlIIlII11IIlIl1IIl11I == 1 ? "bc_keyfix.json" : "bc_keyfix_" + this.l1lIlIIlII11IIlIl1IIl11I + ".json";
   }

   public Rotation l1lll11l1l(Rotation var1) {
      Rotation var2 = Gy.PotionItemFilter().I1IIIII1IIlIIllIlI1I1l1l1lIII();
      this.lllIlI1II++;
      Rotation var3 = Gy.PotionItemFilter().I1IIIII1IIlIIllIlI1I1l1l1lIII();
      if (this.lII11l1IllI1IIllI111Il != null && this.lI1111l1lIll1lll11I1ll1l == this.IIIlIllllI1IlIll) {
         this.IIII111l11llll = this.IIIlIllllI1IlIll;
         return this.lII11l1IllI1IIllI111Il;
      } else {
         GC.player.setYaw(var2.I1lIlI1lI11I1lIIII());
         GC.player.setPitch(var2.lIl11l1I1lllI1I1l());
         return var2;
      }
   }

   private void II1Il11l111II11IIl(BcCameraNet.l1lll11l1l var1, double[] var2, double[] var3, double[] var4, double var5, float var7) {
      if (this.l1Illl1lllllll1l1l1l1IlI11l1 < 72000) {
         try {
            if (this.I111II1l11 == null) {
               this.I111II1l11 = Files.newBufferedWriter(
                  Path.of(this.l1lIlIIlII11IIlIl1IIl11I == 1 ? "bc_camera_log.csv" : "bc_camera" + this.l1lIlIIlII11IIlIl1IIl11I + "_log.csv"),
                  StandardCharsets.UTF_8,
                  StandardOpenOption.CREATE,
                  StandardOpenOption.APPEND
               );
               StringBuilder var8 = new StringBuilder(
                  "tick,age,applied_prev,process_calls_prev,grid,cooldown,x,y,z,keys,on_ground,hcoll,attack,tgt_id,tx,ty,tz,tgt_sneak,yaw,pitch,my,mode,mv_ok,act_yaw,act_pitch,q_yaw,q_pitch,cam_yaw,cam_pitch,model,ukeys_prev"
               );

               for (int var9 = 0; var9 < var2.length; var9++) {
                  var8.append(",f").append(var9);
               }

               this.I111II1l11.write(var8.append('\n').toString());
            }

            StringBuilder var15 = new StringBuilder(512);
            var15.append(this.IIIlIllllI1IlIll)
               .append(',')
               .append(GC.player.age)
               .append(',')
               .append(this.IIII111l11llll == this.IIIlIllllI1IlIll - 1L ? 1 : 0)
               .append(',')
               .append(this.lllIlI1II)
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
               .append(var1.II1IllII1l1I ? 1 : 0)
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
               .append(this.I1lIl1l11Illl1I1I1l111I != null ? this.I1lIl1l11Illl1I1I1l111I.source : "?")
               .append(',')
               .append(this.Il1II11lI11I11IIllI1llI);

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

   public String l1II1IlIlIlIlI11I1() {
      return this.status;
   }

   @EventTarget(4)
   public void onPlayerInput(PlayerInputEvent var1) {
      KeyFixNet var2 = this.llII1lllIll1l11;
      double[] var3 = this.IIIIllII11l1111IIllI1Ill;
      this.Il1II11lI11I11IIllI1llI = -1;
      if (var2 != null
         && var3 != null
         && this.ll11I111111l111I11lIIl == this.IIIlIllllI1IlIll
         && var1.Il1l11I1I1Il1lIl1lI1l() != null
         && var2.I1l11IIlIIIll1l1lI1II(var3)) {
         PlayerInput var4 = var1.Il1l11I1I1Il1lIl1lI1l();
         int var5 = (var4.forward() ? 1 : 0)
            | (var4.backward() ? 2 : 0)
            | (var4.left() ? 4 : 0)
            | (var4.right() ? 8 : 0)
            | (var4.jump() ? 16 : 0)
            | (var4.sneak() ? 32 : 0)
            | (var4.sprint() ? 64 : 0);
         int var6 = var2.II1Il11l111II11IIl(var3, var5, this.II1I1l11Ill1lll11ll);
         var1.II1Il11l111II11IIl(
            new PlayerInput((var6 & 1) != 0, (var6 & 2) != 0, (var6 & 4) != 0, (var6 & 8) != 0, (var6 & 16) != 0, var4.sneak(), (var6 & 64) != 0)
         );
         this.Il1II11lI11I11IIllI1llI = var5;
      }
   }

   public void reset() {
      this.IIIIIIl1lI1I11lIl11l1IlI1ll11l = null;
      this.lII11l1IllI1IIllI111Il = null;
      this.IIIIllII11l1111IIllI1Ill = null;
      this.I11IIll1llI1lI11Il1IllI1 = false;
      this.ll11IIll1l11l1l1111I1 = null;
   }

   public IllI1l1l1(String var1, int var2, double var3) {
      this.l11lII1lI1ll1II1IIl = var1;
      this.l1lIlIIlII11IIlIl1IIl11I = var2;
      this.Il11l1ll1IIlI1Il1lll1 = var3;
      EventManager.register(this);
   }

   public static void lI1II1llI1II1l11IIl() {
      if (__avt == 23070) {
         lIIIllIl1lllIIIIllllll++;
      } else {
         throw new IllegalStateException();
      }
   }

   public boolean lll1I11l1111II111IlIlI1Il() {
      return this.I1lIl1l11Illl1I1I1l111I != null;
   }

   private static int __aetherealVaultGate() {
      return 23070;
   }

   public IllI1l1l1() {
      this("bc_camera.json", 1);
   }

   private String name() {
      if (__avt == 23070) {
         return this.l1lIlIIlII11IIlIl1IIl11I == 1
            ? "NeuroBC"
            : (
               this.l1lIlIIlII11IIlIl1IIl11I == 4
                  ? "TestNerv"
                  : (this.l1lIlIIlII11IIlIl1IIl11I == 5 ? "TestNerv-2" : "NeuroBC-" + this.l1lIlIIlII11IIlIl1IIl11I)
            );
      } else {
         throw new IllegalStateException();
      }
   }
}
