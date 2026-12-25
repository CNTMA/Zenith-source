package org.zenith;

import com.darkmagician6.eventapi.EventManager;
import com.darkmagician6.eventapi.EventTarget;
import java.io.BufferedWriter;
import java.io.IOException;
import java.io.InputStream;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.StandardOpenOption;
import java.util.List;
import java.util.concurrent.CompletableFuture;
import net.minecraft.entity.LivingEntity;
import net.minecraft.network.packet.s2c.play.PlayerPositionLookS2CPacket;
import net.minecraft.util.PlayerInput;
import org.zenith.base.rotation.mods.BcCameraNet;
import org.zenith.base.rotation.mods.SilentAssistNet;

public final class lIIIlI1III1 implements IIIlIl1l1IlIl {
   public static final lIIIlI1III1 Ill1lI1l1IlI1ll1llll = new lIIIlI1III1("assist_silent.json", "NeuroSilent");
   public static final lIIIlI1III1 IlI11I1llI1IIlIIIIlII1l1 = new lIIIlI1III1("assist_silent_strong.json", "NeuroSilent-strong");
   private static final int I11llllI1I1lII1Ill1 = 1;
   private static final int I1IlII1l1II1lI = 72000;
   private final String I1llI11ll1;
   private final String I1lIlIIIII11IllIl;
   private volatile SilentAssistNet I1IIl1lllI1111I1ll;
   private CompletableFuture<Void> II1IIIl1ll111III11II1IlllII1;
   private volatile String status = "не загружался";
   private volatile boolean l1II1lIIlII;
   private SilentAssistNet.II1Il11l111II11IIl lIlI1I111IIlI11I1I1l;
   private Object ll11IIll1l11l1l1111I1;
   private boolean I11IIll1llI1lI11Il1IllI1;
   private boolean lI11II1Ill111l11llI1Il11I1lIll;
   private double IIIlII11IIlIllllI11IIlIll1ll;
   private double lll1I1IIlllI11lI11IIlllI;
   private double ll1I1l1IlIl1111l111l1111lIl;
   private double III11l1l1Il111lII1I1IIl;
   private float Ill111l1IIIll1ll1IllI = 1.0F;
   private Rotation l111l1Illl1III111;
   private BufferedWriter I111II1l11;
   private int l1Illl1lllllll1l1l1l1IlI11l1;
   private long VoiceManager;
   private static final int __avt = __aetherealVaultGate();

   private static double l1IlI1lll() {
      double var0 = (Double)GC.options.getMouseSensitivity().getValue() * 0.6F + 0.2F;
      return var0 * var0 * var0 * 8.0 * 0.15;
   }

   public void lII11l11I1lIl11II11II1Il1lll() {
      if (__avt == 23070) {
         this.Il1II11111lIl1l1lllllllI11I();
      } else {
         throw new IllegalStateException();
      }
   }

   private void II1Il11l111II11IIl(BcCameraNet.l1lll11l1l var1, double var2, double var4, boolean var6, double var7, double[] var9) {
      if (this.l1Illl1lllllll1l1l1l1IlI11l1 < 72000) {
         try {
            if (this.I111II1l11 == null) {
               this.I111II1l11 = Files.newBufferedWriter(
                  Path.of("neuro_silent_log.csv"), StandardCharsets.UTF_8, StandardOpenOption.CREATE, StandardOpenOption.APPEND
               );
               this.I111II1l11
                  .write(
                     "tick,age,model,grid,x,y,z,keys,on_ground,hcoll,attack,tgt_id,tx,ty,tz,tgt_sneak,yaw_prev,pitch_prev,my_prev,mp_prev,ok_prev,my,mode,ok,control,sent_yaw,sent_pitch,o_yaw,o_pitch,mul_yaw,d_yaw,d_pitch,margin_sent\n"
                  );
            }

            StringBuilder var10 = new StringBuilder(320);
            var10.append(this.VoiceManager)
               .append(',')
               .append(GC.player.age)
               .append(',')
               .append(this.I1lIlIIIII11IllIl)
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
               .append(var2)
               .append(',')
               .append(var4)
               .append(',')
               .append(var6 ? 1 : 0)
               .append(',')
               .append(this.lIlI1I111IIlI11I1I1l.I1IlIllllI1Il1II1I1ll() ? 1 : 0)
               .append(',')
               .append(var9[0])
               .append(',')
               .append(var9[1])
               .append(',')
               .append(this.lIlI1I111IIlI11I1I1l.lIIII1l11III11ll())
               .append(',')
               .append(this.lIlI1I111IIlI11I1I1l.Ill1IlII1111l1l1lIIllI1lI())
               .append(',')
               .append(this.lIlI1I111IIlI11I1I1l.I111Il1I1IIlllIIlII1lI1)
               .append(',')
               .append(this.lIlI1I111IIlI11I1I1l.llll1111IllllI)
               .append(',')
               .append(this.lIlI1I111IIlI11I1I1l.l1I1llIlIlll1Il1IIlI)
               .append(',')
               .append(this.lIlI1I111IIlI11I1I1l.l11l111ll1IIIIl11Ill111IlI)
               .append('\n');
            this.I111II1l11.write(var10.toString());
            if (++this.l1Illl1lllllll1l1l1l1IlI11l1 % 20 == 0) {
               this.I111II1l11.flush();
            }
         } catch (IOException var11) {
            this.l1Illl1lllllll1l1l1l1IlI11l1 = 72000;
         }
      }
   }

   private lIIIlI1III1(String var1, String var2) {
      this.I1llI11ll1 = var1;
      this.I1lIlIIIII11IllIl = var2;
      EventManager.register(this);
   }

   @EventTarget
   public void onPacket(PacketEvent var1) {
      if (var1.Ill1ll1I11l1lllIIl() && var1.lII11l1II11lllI111I1l1I1l1() instanceof PlayerPositionLookS2CPacket) {
         this.l1II1lIIlII = true;
      }
   }

   private static int __aetherealVaultGate() {
      return 23070;
   }

   private synchronized SilentAssistNet Il1II11111lIl1l1lllllllI11I() {
      if (this.I1IIl1lllI1111I1ll != null) {
         return this.I1IIl1lllI1111I1ll;
      }

      if (this.II1IIIl1ll111III11II1IlllII1 == null) {
         this.II1IIIl1ll111III11II1IlllII1 = CompletableFuture.runAsync(() -> {
            try (InputStream var1 = this.KeyEvent()) {
               SilentAssistNet var2 = SilentAssistNet.I1l11IIlIIIll1l1lI1II(var1);
               this.status = this.I1lIlIIIII11IllIl + " загружен (" + this.I1llI11ll1 + "). " + var2.lIlIIII11llIllI1lIlIl;
               this.I1IIl1lllI1111I1ll = var2;
            } catch (Exception var6) {
               this.status = this.I1lIlIIIII11IllIl + " НЕ загружен (" + this.I1llI11ll1 + "): " + var6.getMessage();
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
   }

   private static double II1Il11l111II11IIl(double var0) {
      double var2 = (var0 + 180.0) % 360.0;
      if (var2 < 0.0) {
         var2 += 360.0;
      }

      return var2 - 180.0;
   }

   private InputStream KeyEvent() throws IOException {
      for (Path var2 : List.of(Path.of(this.I1llI11ll1), Path.of("models", this.I1llI11ll1), Path.of("..", "models", this.I1llI11ll1))) {
         if (Files.isRegularFile(var2)) {
            return Files.newInputStream(var2);
         }
      }

      InputStream var3 = lIIIlI1III1.class.getClassLoader().getResourceAsStream("models/" + this.I1llI11ll1);
      if (var3 == null) {
         throw new IOException(this.I1llI11ll1 + " не найден ни рядом с клиентом, ни в jar");
      } else {
         return var3;
      }
   }

   public String lIlII1lIlIllI1lIIl1IIIIll1l() {
      if (this.I1IIl1lllI1111I1ll == null) {
         return this.I1lIlIIIII11IllIl + ": " + this.status;
      } else {
         return this.lIlI1I111IIlI11I1I1l == null
            ? this.I1lIlIIIII11IllIl + ": нет прохода"
            : String.format(
               "%s: %s, сдвиг yaw %.2f° pitch %.2f°, множитель yaw %.2f",
               this.I1lIlIIIII11IllIl,
               this.lIlI1I111IIlI11I1I1l.I1IlIllllI1Il1II1I1ll() ? "ведёт" : "прогрев",
               this.lIlI1I111IIlI11I1I1l.lIIII1l11III11ll(),
               this.lIlI1I111IIlI11I1I1l.Ill1IlII1111l1l1lIIllI1lI(),
               1.0 + this.lIlI1I111IIlI11I1I1l.I111Il1I1IIlllIIlII1lI1
            );
      }
   }

   public String l1II1IlIlIlIlI11I1() {
      if (__avt == 23070) {
         return this.status;
      } else {
         throw new IllegalStateException();
      }
   }

   public float IIl1IlII1III1IIl1IIl() {
      return 0.0F;
   }

   public void reset() {
      this.lIlI1I111IIlI11I1I1l = null;
      this.I11IIll1llI1lI11Il1IllI1 = false;
      this.l111l1Illl1III111 = null;
      this.ll11IIll1l11l1l1111I1 = null;
   }

   public void II1Il11l111II11IIl(LivingEntity var1, Module var2) {
      this.VoiceManager++;
      if (GC.player != null && GC.world != null && !GC.player.isDead()) {
         SilentAssistNet var3 = this.Il1II11111lIl1l1lllllllI11I();
         if (var3 == null) {
            this.reset();
         } else {
            if (this.lIlI1I111IIlI11I1I1l == null || GC.world != this.ll11IIll1l11l1l1111I1) {
               this.lIlI1I111IIlI11I1I1l = var3.ll11lIl1l1IlI11llI1I1I1llI1I1();
               this.I11IIll1llI1lI11Il1IllI1 = false;
               this.l111l1Illl1III111 = null;
            }

            this.ll11IIll1l11l1l1111I1 = GC.world;
            Rotation var4 = GA.II1lllll1Il1Il11II();
            if (this.l111l1Illl1III111 != null
               && (
                  var4 == null
                     || Math.abs(II1Il11l111II11IIl(var4.I1lIlI1lI11I1lIIII() - this.l111l1Illl1III111.I1lIlI1lI11I1lIIII())) > 0.001
                     || Math.abs(var4.lIl11l1I1lllI1I1l() - this.l111l1Illl1III111.lIl11l1I1lllI1I1l()) > 0.001
               )) {
               this.lIlI1I111IIlI11I1I1l = var3.ll11lIl1l1IlI11llI1I1I1llI1I1();
            }

            this.l111l1Illl1III111 = null;
            double var5 = GC.player.getYaw();
            double var7 = GC.player.getPitch();
            float var9 = GC.player.getAttackCooldownProgress(0.0F);
            boolean var10 = var9 < this.Ill111l1IIIll1ll1IllI - 1.0E-4F;
            this.Ill111l1IIIll1ll1IllI = var9;
            boolean var11 = this.l1II1lIIlII;
            this.l1II1lIIlII = false;
            if (!this.I11IIll1llI1lI11Il1IllI1) {
               this.IIIlII11IIlIllllI11IIlIll1ll = var5;
               this.lll1I1IIlllI11lI11IIlllI = var7;
               this.ll1I1l1IlIl1111l111l1111lIl = 0.0;
               this.III11l1l1Il111lII1I1IIl = 0.0;
               this.lI11II1Ill111l11llI1Il11I1lIll = false;
               this.I11IIll1llI1lI11Il1IllI1 = true;
            } else {
               BcCameraNet.l1lll11l1l var12 = new BcCameraNet.l1lll11l1l();
               var12.I1IIl1l1I = GC.player.getX();
               var12.I11IlIIlI11l111lIIlIl1lIl = GC.player.getY();
               var12.lIlIlI1l11lI1ll1lIll1I = GC.player.getZ();
               PlayerInput var13 = GC.player.input.playerInput;
               var12.Il1IllI1lll1lI11lll1Il = (var13.forward() ? 1 : 0)
                  | (var13.backward() ? 2 : 0)
                  | (var13.left() ? 4 : 0)
                  | (var13.right() ? 8 : 0)
                  | (var13.jump() ? 16 : 0)
                  | (var13.sneak() ? 32 : 0)
                  | (var13.sprint() ? 64 : 0);
               var12.IIIlIIllI1I1lI111I11lIl1lIIl = GC.player.isOnGround();
               var12.l1ll1IIlll1ll = GC.player.horizontalCollision;
               var12.l11IIl1Il1l1llIIlIIl11I = var10;
               if (var1 != null && var1.isAlive()) {
                  var12.I11II1III11I1lll1l11 = var1.getX();
                  var12.lI1llIIIlllllI = var1.getY();
                  var12.llIIll11l1l11IIIll = var1.getZ();
                  var12.ll11lIllIll1I = var1.getId();
                  var12.lIIllllllI11Ill = 1;
                  var12.II1IllII1l1I = var1.isSneaking();
               }

               var12.I1Il1IlIl1llIlIl1Il1l1IlllI = this.IIIlII11IIlIllllI11IIlIll1ll;
               var12.IIll111111I1lIIIl1III11l = this.lll1I1IIlllI11lI11IIlllI;
               var12.l1IlllIlI1IIIlll1llI11I1IIII = this.ll1I1l1IlIl1111l111l1111lIl;
               var12.IIIIl1lI1l1Il1IIllI1I1lllII = this.III11l1l1Il111lII1I1IIl;
               var12.l11lI1ll1IIl = this.lI11II1Ill111l11llI1Il11I1lIll;
               double var14 = var5 - this.IIIlII11IIlIllllI11IIlIll1ll;
               double var16 = var7 - this.lll1I1IIlllI11lI11IIlllI;
               boolean var18 = !var11 && Math.abs(var14) <= 180.0 && Math.abs(var16) <= 180.0;
               double var19 = l1IlI1lll();
               var3.II1Il11l111II11IIl(this.lIlI1I111IIlI11I1I1l, var12);
               double[] var21 = var3.II1Il11l111II11IIl(this.lIlI1I111IIlI11I1I1l, var12, var14, var16, var18, var19, var5, var7, null);
               this.IIIlII11IIlIllllI11IIlIll1ll = var5;
               this.lll1I1IIlllI11lI11IIlllI = var7;
               this.ll1I1l1IlIl1111l111l1111lIl = var14;
               this.III11l1l1Il111lII1I1IIl = var16;
               this.lI11II1Ill111l11llI1Il11I1lIll = var18;
               this.II1Il11l111II11IIl(var12, var14, var16, var18, var19, var21);
               if (this.lIlI1I111IIlI11I1I1l.I1IlIllllI1Il1II1I1ll()) {
                  Rotation var22 = new Rotation((float)var21[0], (float)var21[1]);
                  GA.II1Il11l111II11IIl(new lllllIIII1l1111IllI(var22, () -> var22, GB.IIIl11IIII11llIIl111l()), 1, var2, 1);
                  this.l111l1Illl1III111 = var22;
               }
            }
         }
      } else {
         this.reset();
      }
   }
}
