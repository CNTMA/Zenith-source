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
import net.minecraft.entity.LivingEntity;
import net.minecraft.util.PlayerInput;
import org.zenith.I11IlIlI1II111IIIlIIlI1l;
import org.zenith.I1l1I1II1ll1ll1111;
import org.zenith.Rotation;
import org.zenith.ClientTickEvent;
import org.zenith.client.modules.impl.combat.Aura;
import org.zenith.client.modules.impl.player.AutoMine;

public class I1lIIII1III1lIlIl1l extends I1l1I1II1ll1ll1111 {
   public static final String IIlIl1llIl1 = "bc_hand.json";
   private volatile HandAnchorNet Il1IIllIl111IllI11I;
   private CompletableFuture<Void> II1IIIl1ll111III11II1IlllII1;
   private volatile String status = "не загружался";
   private final Random lIl1IlII1II11 = new Random();
   private HandAnchorNet.II1Il11l111II11IIl l1I1l1ll1Ill111I1lll11I1llI;
   private long IIIlIllllI1IlIll;
   private long lI1111l1lIll1lll11I1ll1l = Long.MIN_VALUE;
   private long IIII111l11llll = Long.MIN_VALUE;
   private Rotation lII11l1IllI1IIllI111Il;
   private Object ll11IIll1l11l1l1111I1;
   private double IIIlII11IIlIllllI11IIlIll1ll;
   private double lll1I1IIlllI11lI11IIlllI;
   private boolean I11IIll1llI1lI11Il1IllI1;
   private BcCameraNet.l1lll11l1l llIlIIIll;
   private BcCameraNet.l1lll11l1l Il1I11I111II1lIl11lI11ll11lII;
   private long lII1lllIl1 = Long.MIN_VALUE;
   private Rotation l1ll1llIIIl1;
   private double I11Il11I11l1Il1lll11;
   private static final int lIIlll1llllllI1I1II1111IIl11I1 = 72000;
   private BufferedWriter I111II1l11;
   private int l1Illl1lllllll1l1l1l1IlI11l1;
   private static final int __avt = 23070;

   private InputStream KeyEvent() throws IOException {
      for (Path var2 : List.of(Path.of("bc_hand.json"), Path.of("models", "bc_hand.json"), Path.of("..", "models", "bc_hand.json"))) {
         if (Files.isRegularFile(var2)) {
            return Files.newInputStream(var2);
         }
      }

      InputStream var3 = I1lIIII1III1lIlIl1l.class.getClassLoader().getResourceAsStream("models/bc_hand.json");
      if (var3 == null) {
         throw new FileNotFoundException("bc_hand.json не найден ни рядом с клиентом, ни в jar");
      } else {
         return var3;
      }
   }

   @EventTarget
   public void onClientTick(ClientTickEvent var1) {
      this.IIIlIllllI1IlIll++;
      if (this.Il1I11I111II1lIl11lI11ll11lII != null) {
         this.Ill111IlI11l(null);
         this.lII11l1IllI1IIllI111Il = null;
      }

      I1lIIII1III1lIlIl1l.II1Il11l111II11IIl var2 = l1lIlIl1llIl11IIllllIII111I1l1();
      if (GC.player != null && GC.world != null && var2 != I1lIIII1III1lIlIl1l.II1Il11l111II11IIl.I1l1I1IlIIIl1lIII) {
         HandAnchorNet var3 = this.Ill1111111I1IlIlIIl1l1();
         if (var3 == null) {
            this.reset();
         } else {
            if (this.l1I1l1ll1Ill111I1lll11I1llI == null || GC.world != this.ll11IIll1l11l1l1111I1) {
               this.l1I1l1ll1Ill111I1lll11I1llI = var3.IlllIIl1l1();
               this.I11IIll1llI1lI11Il1IllI1 = false;
               this.llIlIIIll = null;
            }

            this.ll11IIll1l11l1l1111I1 = GC.world;
            Rotation var4 = Gy.PotionItemFilter().I1IIIII1IIlIIllIlI1I1l1l1lIII();
            double var5 = var4.I1lIlI1lI11I1lIIII();
            double var7 = var4.lIl11l1I1lllI1I1l();
            BcCameraNet.l1lll11l1l var9 = new BcCameraNet.l1lll11l1l();
            var9.I1IIl1l1I = GC.player.getX();
            var9.I11IlIIlI11l111lIIlIl1lIl = GC.player.getY();
            var9.lIlIlI1l11lI1ll1lIll1I = GC.player.getZ();
            PlayerInput var10 = GC.player.input.playerInput;
            var9.Il1IllI1lll1lI11lll1Il = (var10.forward() ? 1 : 0)
               | (var10.backward() ? 2 : 0)
               | (var10.left() ? 4 : 0)
               | (var10.right() ? 8 : 0)
               | (var10.jump() ? 16 : 0)
               | (var10.sneak() ? 32 : 0)
               | (var10.sprint() ? 64 : 0);
            var9.IIIlIIllI1I1lI111I11lIl1lIIl = GC.player.isOnGround();
            LivingEntity var11 = var2 == I1lIIII1III1lIlIl1l.II1Il11l111II11IIl.lllIlIlll11l11II1ll ? Aura.lIII11IlIIIlIIl1llllI11I.l1IlI11ll1l11II11() : null;
            if (var11 != null && var11.isAlive()) {
               var9.I11II1III11I1lll1l11 = var11.getX();
               var9.lI1llIIIlllllI = var11.getY();
               var9.llIIll11l1l11IIIll = var11.getZ();
               var9.ll11lIllIll1I = var11.getId();
               var9.II1IllII1l1I = var11.isSneaking();
            }

            var9.I1Il1IlIl1llIlIl1Il1l1IlllI = var5;
            var9.IIll111111I1lIIIl1III11l = var7;
            if (this.I11IIll1llI1lI11Il1IllI1) {
               var9.l1IlllIlI1IIIlll1llI11I1IIII = var5 - this.IIIlII11IIlIllllI11IIlIll1ll;
               var9.IIIIl1lI1l1Il1IIllI1I1lllII = var7 - this.lll1I1IIlllI11lI11IIlllI;
               var9.l11lI1ll1IIl = Math.abs(var9.l1IlllIlI1IIIlll1llI11I1IIII) <= 180.0;
            } else {
               var9.l11lI1ll1IIl = false;
            }

            this.IIIlII11IIlIllllI11IIlIll1ll = var5;
            this.lll1I1IIlllI11lI11IIlllI = var7;
            this.I11IIll1llI1lI11Il1IllI1 = true;
            double[] var12 = null;
            boolean var13 = var9.ll11lIllIll1I >= 0
               && BcCameraNet.Animation(var9.I11II1III11I1lll1l11, var9.lI1llIIIlllllI, var9.llIIll11l1l11IIIll);
            if (var13) {
               boolean var14 = this.llIlIIIll != null
                  && this.llIlIIIll.ll11lIllIll1I == var9.ll11lIllIll1I
                  && BcCameraNet.Animation(
                     this.llIlIIIll.I11II1III11I1lll1l11, this.llIlIIIll.lI1llIIIlllllI, this.llIlIIIll.llIIll11l1l11IIIll
                  );
               var12 = var3.II1Il11l111II11IIl(
                  new double[]{var9.I1IIl1l1I, var9.I11IlIIlI11l111lIIlIl1lIl, var9.lIlIlI1l11lI1ll1lIll1I},
                  this.llIlIIIll == null
                     ? null
                     : new double[]{this.llIlIIIll.I1IIl1l1I, this.llIlIIIll.I11IlIIlI11l111lIIlIl1lIl, this.llIlIIIll.lIlIlI1l11lI1ll1lIll1I},
                  new double[]{var9.I11II1III11I1lll1l11, var9.lI1llIIIlllllI, var9.llIIll11l1l11IIIll},
                  var14 ? new double[]{this.llIlIIIll.I11II1III11I1lll1l11, this.llIlIIIll.lI1llIIIlllllI, this.llIlIIIll.llIIll11l1l11IIIll} : null,
                  var14,
                  var9.II1IllII1l1I,
                  (var9.Il1IllI1lll1lI11lll1Il >> 5 & 1) != 0,
                  var5,
                  var7
               );
            }

            this.llIlIIIll = var9;
            this.Il1I11I111II1lIl11lI11ll11lII = var9;
            this.lII1lllIl1 = this.IIIlIllllI1IlIll;
            this.l1ll1llIIIl1 = var4;
            this.I11Il11I11l1Il1lll11 = l1IlI1lll();
            if (var2 == I1lIIII1III1lIlIl1l.II1Il11l111II11IIl.lllIlIlll11l11II1ll) {
               this.Ill111IlI11l(var12);
            }
         }
      } else {
         this.reset();
      }
   }

   private static double l1IlI1lll() {
      double var0 = (Double)GC.options.getMouseSensitivity().getValue() * 0.6F + 0.2F;
      return var0 * var0 * var0 * 8.0 * 0.15;
   }

   private static int __aetherealVaultGate() {
      return 23070;
   }

   private Rotation lll1I11l1111II111IlIlI1Il(Rotation var1) {
      return null;
   }

   public void reset() {
      this.l1I1l1ll1Ill111I1lll11I1llI = null;
      this.lII11l1IllI1IIllI111Il = null;
      this.Il1I11I111II1lIl11lI11ll11lII = null;
      this.I11IIll1llI1lI11Il1IllI1 = false;
      this.ll11IIll1l11l1l1111I1 = null;
      this.llIlIIIll = null;
   }

   private void II1Il11l111II11IIl(long var1, BcCameraNet.l1lll11l1l var3, double[] var4, double[] var5, double[] var6, double var7) {
      if (this.l1Illl1lllllll1l1l1l1IlI11l1 < 72000) {
         try {
            if (this.I111II1l11 == null) {
               this.I111II1l11 = Files.newBufferedWriter(
                  Path.of("bc_hand_log.csv"), StandardCharsets.UTF_8, StandardOpenOption.CREATE, StandardOpenOption.APPEND
               );
               this.I111II1l11
                  .write(
                     "tick,age,applied_prev,grid,x,y,z,keys,on_ground,tgt_id,tx,ty,tz,tgt_sneak,yaw,pitch,my,mode,mv_ok,cmd_yaw,cmd_pitch,act_yaw,act_pitch,q_yaw,q_pitch,cam_yaw,cam_pitch,model\n"
                  );
            }

            StringBuilder var9 = new StringBuilder(320);
            var9.append(var1)
               .append(',')
               .append(GC.player.age)
               .append(',')
               .append(this.IIII111l11llll == var1 - 1L ? 1 : 0)
               .append(',')
               .append(var7)
               .append(',')
               .append(var3.I1IIl1l1I)
               .append(',')
               .append(var3.I11IlIIlI11l111lIIlIl1lIl)
               .append(',')
               .append(var3.lIlIlI1l11lI1ll1lIll1I)
               .append(',')
               .append(var3.Il1IllI1lll1lI11lll1Il)
               .append(',')
               .append(var3.IIIlIIllI1I1lI111I11lIl1lIIl ? 1 : 0)
               .append(',')
               .append(var3.ll11lIllIll1I)
               .append(',')
               .append(var3.I11II1III11I1lll1l11)
               .append(',')
               .append(var3.lI1llIIIlllllI)
               .append(',')
               .append(var3.llIIll11l1l11IIIll)
               .append(',')
               .append(var3.II1IllII1l1I ? 1 : 0)
               .append(',')
               .append(var3.I1Il1IlIl1llIlIl1Il1l1IlllI)
               .append(',')
               .append(var3.IIll111111I1lIIIl1III11l)
               .append(',')
               .append(var3.l1IlllIlI1IIIlll1llI11I1IIII)
               .append(',')
               .append(var3.IIIIl1lI1l1Il1IIllI1I1lllII)
               .append(',')
               .append(var3.l11lI1ll1IIl ? 1 : 0)
               .append(',')
               .append(var4 == null ? Double.NaN : var4[0])
               .append(',')
               .append(var4 == null ? Double.NaN : var4[1])
               .append(',')
               .append(var5[0])
               .append(',')
               .append(var5[1])
               .append(',')
               .append(var6[0])
               .append(',')
               .append(var6[1])
               .append(',')
               .append(GC.player.getYaw())
               .append(',')
               .append(GC.player.getPitch())
               .append(',')
               .append(this.Il1IIllIl111IllI11I != null ? this.Il1IIllIl111IllI11I.source : "?");
            this.I111II1l11.write(var9.append('\n').toString());
            if (++this.l1Illl1lllllll1l1l1l1IlI11l1 % 20 == 0) {
               this.I111II1l11.flush();
            }
         } catch (IOException var10) {
            this.l1Illl1lllllll1l1l1l1IlI11l1 = 72000;
         }
      }
   }

   public boolean lll1I11l1111II111IlIlI1Il() {
      return this.Il1IIllIl111IllI11I != null;
   }

   private synchronized HandAnchorNet Ill1111111I1IlIlIIl1l1() {
      if (__avt == 23070) {
         if (this.Il1IIllIl111IllI11I != null) {
            return this.Il1IIllIl111IllI11I;
         }

         if (this.II1IIIl1ll111III11II1IlllII1 == null) {
            this.II1IIIl1ll111III11II1IlllII1 = CompletableFuture.runAsync(() -> {
               try (InputStream var1 = this.KeyEvent()) {
                  HandAnchorNet var2 = HandAnchorNet.l1IIl11lI(var1);
                  this.status = "NeuroBC-Hand загружен (bc_hand.json). " + var2.lIlIIII11llIllI1lIlIl + "; модель " + var2.source;
                  this.Il1IIllIl111IllI11I = var2;
               } catch (Exception var6) {
                  this.status = "NeuroBC-Hand НЕ загружен (bc_hand.json): " + var6.getMessage();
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

   public I1lIIII1III1lIlIl1l() {
      EventManager.register(this);
   }

   public String l1II1IlIlIlIlI11I1() {
      if (__avt == 23070) {
         return this.status;
      } else {
         throw new IllegalStateException();
      }
   }

   public Rotation l1lll11l1l(Rotation var1) {
      if (this.Il1I11I111II1lIl11lI11ll11lII != null && this.lII1lllIl1 == this.IIIlIllllI1IlIll) {
         this.Ill111IlI11l(
            var1 == null
               ? null
               : new double[]{
                  BcCameraNet.II1Il11l111II11IIl(var1.I1lIlI1lI11I1lIIII() - this.Il1I11I111II1lIl11lI11ll11lII.I1Il1IlIl1llIlIl1Il1l1IlllI),
                  BcCameraNet.MojangApi(var1.lIl11l1I1lllI1I1l(), -90.0, 90.0) - this.Il1I11I111II1lIl11lI11ll11lII.IIll111111I1lIIIl1III11l
               }
         );
      }

      Rotation var2 = Gy.PotionItemFilter().I1IIIII1IIlIIllIlI1I1l1l1lIII();
      if (this.lII11l1IllI1IIllI111Il != null && this.lI1111l1lIll1lll11I1ll1l == this.IIIlIllllI1IlIll) {
         this.IIII111l11llll = this.IIIlIllllI1IlIll;
         return this.lII11l1IllI1IIllI111Il;
      } else {
         return var2;
      }
   }

   private static I1lIIII1III1lIlIl1l.II1Il11l111II11IIl l1lIlIl1llIl11IIllllIII111I1l1() {
      if (AutoMine.Il1I11I1111IIIlIIlI.isEnabled()) {
         return I1lIIII1III1lIlIl1l.II1Il11l111II11IIl.IllllIlIl11I1;
      } else {
         return Aura.lIII11IlIIIlIIl1llllI11I.isEnabled() && Aura.lIII11IlIIIlIIl1llllI11I.l1111IlIlIII1ll1I(3)
            ? I1lIIII1III1lIlIl1l.II1Il11l111II11IIl.lllIlIlll11l11II1ll
            : I1lIIII1III1lIlIl1l.II1Il11l111II11IIl.I1l1I1IlIIIl1lIII;
      }
   }

   private void Ill111IlI11l(double[] var1) {
      BcCameraNet.l1lll11l1l var2 = this.Il1I11I111II1lIl11lI11ll11lII;
      HandAnchorNet var3 = this.Il1IIllIl111IllI11I;
      this.Il1I11I111II1lIl11lI11ll11lII = null;
      if (var2 != null && var3 != null && this.l1I1l1ll1Ill111I1lll11I1llI != null) {
         double var4 = this.I11Il11I11l1Il1lll11;
         if (this.IIII111l11llll != this.lII1lllIl1 - 1L) {
            this.l1I1l1ll1Ill111I1lll11I1llI.I1ll1lIIIlllI11l();
         }

         double[] var6 = var2.l11lI1ll1IIl ? new double[]{var2.l1IlllIlI1IIIlll1llI11I1IIII, var2.IIIIl1lI1l1Il1IIllI1I1lllII} : new double[2];
         double[] var7 = var3.II1Il11l111II11IIl(
            this.l1I1l1ll1Ill111I1lll11I1llI, var6, var1, var2.I1Il1IlIl1llIlIl1Il1l1IlllI, var2.IIll111111I1lIIIl1III11l, var4, this.lIl1IlII1II11
         );
         double[] var8 = HandAnchorNet.II1Il11l111II11IIl(this.l1I1l1ll1Ill111I1lll11I1llI, var7[0], var7[1], var4, var2.IIll111111I1lIIIl1III11l);
         this.lII11l1IllI1IIllI111Il = this.l1ll1llIIIl1.IlII1lII1lIIIll((float)var8[0], (float)var8[1]);
         this.II1Il11l111II11IIl(this.lII1lllIl1, var2, var1, var7, var8, var4);
         this.lI1111l1lIll1lll11I1ll1l = this.lII1lllIl1;
      }
   }

   enum II1Il11l111II11IIl {
      I1l1I1IlIIIl1lIII,
      lllIlIlll11l11II1ll,
      IllllIlIl11I1;

      private static final int __avt = __aetherealVaultGate();

      private static int __aetherealVaultGate() {
         return 23070;
      }
   }
}
