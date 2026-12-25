package org.zenith.client.modules.impl.misc;

import com.darkmagician6.eventapi.EventTarget;
import com.mojang.authlib.GameProfile;
import java.io.BufferedWriter;
import java.io.IOException;
import java.lang.runtime.ObjectMethods;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.StandardOpenOption;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import java.util.UUID;
import java.util.concurrent.ThreadLocalRandom;
import net.minecraft.client.network.OtherClientPlayerEntity;
import net.minecraft.entity.EntityPose;
import net.minecraft.entity.Entity.RemovalReason;
import net.minecraft.network.packet.s2c.play.EntityStatusS2CPacket;
import net.minecraft.util.math.Box;
import net.minecraft.util.math.MathHelper;
import net.minecraft.util.math.Vec3d;
import org.zenith.Color;
import org.zenith.ModuleInfo;
import org.zenith.ModuleCategory;
import org.zenith.I1llIl11Il;
import org.zenith.NumberSetting;
import org.zenith.KeybindSetting;
import org.zenith.Module;
import org.zenith.KeyEvent;
import org.zenith.BooleanSetting;
import org.zenith.PlayerTickEvent;
import org.zenith.RenderScreenEvent;
import org.zenith.AttackEntityEvent;
import org.zenith.ModeSetting;
import org.zenith.lllll1l1IlIIIIIIIlIlII11;
import org.zenith.base.font.Fonts;

@ModuleInfo(name = "FakePlayer", description = "module.fakeplayer.description", category = ModuleCategory.MISC)
public class FakePlayer extends Module {
   public static final FakePlayer Ill111l1I11lIIl1ll1I = new FakePlayer();
   private final ModeSetting mode = new ModeSetting(
      "module.fakePlayer.mode",
      "module.fakePlayer.mode.desc",
      "module.fakePlayer.mode.default",
      "module.fakePlayer.mode.teleportation",
      "module.fakePlayer.mode.trajectory"
   );
   private final KeybindSetting recordingKey = new KeybindSetting("module.fakePlayer.recordingKey", "module.fakePlayer.recordingKey.desc", -1);
   private final KeybindSetting moveKey = new KeybindSetting("module.fakePlayer.moveKey", "module.fakePlayer.moveKey.desc", -1);
   private final NumberSetting minDistance = new NumberSetting(
      "module.fakePlayer.minDistance",
      1.0F,
      0.0F,
      20.0F,
      0.1F,
      "module.fakePlayer.minDistance.desc",
      "b",
      () -> this.mode.lI1IlIl1I11II111l11l(1),
      null
   );
   private final NumberSetting maxDistance = new NumberSetting(
      "module.fakePlayer.maxDistance",
      4.0F,
      0.0F,
      20.0F,
      0.1F,
      "module.fakePlayer.maxDistance.desc",
      "b",
      () -> this.mode.lI1IlIl1I11II111l11l(1),
      null
   );
   private final NumberSetting minXZOffset = new NumberSetting(
      "module.fakePlayer.minXZOffset",
      0.0F,
      0.0F,
      20.0F,
      0.1F,
      "module.fakePlayer.minXZOffset.desc",
      "b",
      () -> this.mode.lI1IlIl1I11II111l11l(1),
      null
   );
   private final NumberSetting maxXZOffset = new NumberSetting(
      "module.fakePlayer.maxXZOffset",
      4.0F,
      0.0F,
      20.0F,
      0.1F,
      "module.fakePlayer.maxXZOffset.desc",
      "b",
      () -> this.mode.lI1IlIl1I11II111l11l(1),
      null
   );
   private final NumberSetting minYOffset = new NumberSetting(
      "module.fakePlayer.minYOffset",
      0.0F,
      0.0F,
      10.0F,
      0.1F,
      "module.fakePlayer.minYOffset.desc",
      "b",
      () -> this.mode.lI1IlIl1I11II111l11l(1),
      null
   );
   private final NumberSetting maxYOffset = new NumberSetting(
      "module.fakePlayer.maxYOffset",
      0.0F,
      0.0F,
      10.0F,
      0.1F,
      "module.fakePlayer.maxYOffset.desc",
      "b",
      () -> this.mode.lI1IlIl1I11II111l11l(1),
      null
   );
   private final NumberSetting minIdlingTicks = new NumberSetting(
      "module.fakePlayer.minIdlingTicks",
      5.0F,
      0.0F,
      200.0F,
      1.0F,
      "module.fakePlayer.minIdlingTicks.desc",
      "t",
      () -> this.mode.lI1IlIl1I11II111l11l(1),
      null
   );
   private final NumberSetting maxIdlingTicks = new NumberSetting(
      "module.fakePlayer.maxIdlingTicks",
      20.0F,
      0.0F,
      200.0F,
      1.0F,
      "module.fakePlayer.maxIdlingTicks.desc",
      "t",
      () -> this.mode.lI1IlIl1I11II111l11l(1),
      null
   );
   private final ModeSetting pattern = new ModeSetting(
      "module.fakePlayer.pattern",
      "module.fakePlayer.pattern.desc",
      () -> this.mode.lI1IlIl1I11II111l11l(2),
      "module.fakePlayer.pattern.sine",
      "module.fakePlayer.pattern.sweep",
      "module.fakePlayer.pattern.circle",
      "module.fakePlayer.pattern.step",
      "module.fakePlayer.pattern.static",
      "module.fakePlayer.pattern.random"
   );
   private final NumberSetting yawAmplitude = new NumberSetting(
      "module.fakePlayer.yawAmplitude",
      30.0F,
      0.0F,
      170.0F,
      1.0F,
      "module.fakePlayer.yawAmplitude.desc",
      "range",
      () -> this.mode.lI1IlIl1I11II111l11l(2) && !this.pattern.lI1IlIl1I11II111l11l(4),
      null
   );
   private final NumberSetting pitchAmplitude = new NumberSetting(
      "module.fakePlayer.pitchAmplitude",
      0.0F,
      0.0F,
      60.0F,
      1.0F,
      "module.fakePlayer.pitchAmplitude.desc",
      "range",
      () -> this.mode.lI1IlIl1I11II111l11l(2) && !this.pattern.lI1IlIl1I11II111l11l(4),
      null
   );
   private final NumberSetting period = new NumberSetting(
      "module.fakePlayer.period",
      40.0F,
      4.0F,
      400.0F,
      1.0F,
      "module.fakePlayer.period.desc",
      "t",
      () -> this.mode.lI1IlIl1I11II111l11l(2)
         && (this.pattern.lI1IlIl1I11II111l11l(0) || this.pattern.lI1IlIl1I11II111l11l(2)),
      null
   );
   private final NumberSetting sweepFrom = new NumberSetting(
      "module.fakePlayer.sweepFrom",
      200.0F,
      4.0F,
      400.0F,
      1.0F,
      "module.fakePlayer.sweepFrom.desc",
      "t",
      () -> this.mode.lI1IlIl1I11II111l11l(2) && this.pattern.lI1IlIl1I11II111l11l(1),
      null
   );
   private final NumberSetting sweepTo = new NumberSetting(
      "module.fakePlayer.sweepTo",
      8.0F,
      4.0F,
      400.0F,
      1.0F,
      "module.fakePlayer.sweepTo.desc",
      "t",
      () -> this.mode.lI1IlIl1I11II111l11l(2) && this.pattern.lI1IlIl1I11II111l11l(1),
      null
   );
   private final NumberSetting sweepLength = new NumberSetting(
      "module.fakePlayer.sweepLength",
      1200.0F,
      100.0F,
      12000.0F,
      100.0F,
      "module.fakePlayer.sweepLength.desc",
      "t",
      () -> this.mode.lI1IlIl1I11II111l11l(2) && this.pattern.lI1IlIl1I11II111l11l(1),
      null
   );
   private final NumberSetting stepMin = new NumberSetting(
      "module.fakePlayer.stepMin",
      10.0F,
      1.0F,
      180.0F,
      1.0F,
      "module.fakePlayer.stepMin.desc",
      "range",
      () -> this.mode.lI1IlIl1I11II111l11l(2) && this.pattern.lI1IlIl1I11II111l11l(3),
      null
   );
   private final NumberSetting stepMax = new NumberSetting(
      "module.fakePlayer.stepMax",
      90.0F,
      1.0F,
      180.0F,
      1.0F,
      "module.fakePlayer.stepMax.desc",
      "range",
      () -> this.mode.lI1IlIl1I11II111l11l(2) && this.pattern.lI1IlIl1I11II111l11l(3),
      null
   );
   private final NumberSetting stepHold = new NumberSetting(
      "module.fakePlayer.stepHold",
      30.0F,
      5.0F,
      200.0F,
      1.0F,
      "module.fakePlayer.stepHold.desc",
      "t",
      () -> this.mode.lI1IlIl1I11II111l11l(2) && this.pattern.lI1IlIl1I11II111l11l(3),
      null
   );
   private final NumberSetting trajDistance = new NumberSetting(
      "module.fakePlayer.trajDistance",
      3.0F,
      1.0F,
      20.0F,
      0.1F,
      "module.fakePlayer.trajDistance.desc",
      "b",
      () -> this.mode.lI1IlIl1I11II111l11l(2),
      null
   );
   private final NumberSetting trajDistanceMax = new NumberSetting(
      "module.fakePlayer.trajDistanceMax",
      3.0F,
      1.0F,
      20.0F,
      0.1F,
      "module.fakePlayer.trajDistanceMax.desc",
      "b",
      () -> this.mode.lI1IlIl1I11II111l11l(2),
      null
   );
   private final NumberSetting ladderSteps = new NumberSetting(
      "module.fakePlayer.ladderSteps",
      1.0F,
      1.0F,
      10.0F,
      1.0F,
      "module.fakePlayer.ladderSteps.desc",
      "",
      () -> this.mode.lI1IlIl1I11II111l11l(2),
      null
   );
   private final NumberSetting ladderHold = new NumberSetting(
      "module.fakePlayer.ladderHold",
      1200.0F,
      100.0F,
      12000.0F,
      100.0F,
      "module.fakePlayer.ladderHold.desc",
      "t",
      () -> this.mode.lI1IlIl1I11II111l11l(2),
      null
   );
   private final NumberSetting baseElevation = new NumberSetting(
      "module.fakePlayer.baseElevation",
      0.0F,
      -45.0F,
      45.0F,
      1.0F,
      "module.fakePlayer.baseElevation.desc",
      "range",
      () -> this.mode.lI1IlIl1I11II111l11l(2),
      null
   );
   private final ModeSetting anchor = new ModeSetting(
      "module.fakePlayer.anchor",
      "module.fakePlayer.anchor.desc",
      () -> this.mode.lI1IlIl1I11II111l11l(2),
      "module.fakePlayer.anchor.player",
      "module.fakePlayer.anchor.world"
   );
   private final ModeSetting motion = new ModeSetting(
      "module.fakePlayer.motion",
      "module.fakePlayer.motion.desc",
      () -> this.mode.lI1IlIl1I11II111l11l(2),
      "module.fakePlayer.motion.smooth",
      "module.fakePlayer.motion.network",
      "module.fakePlayer.motion.exact"
   );
   private final BooleanSetting record = new BooleanSetting(
      "module.fakePlayer.record", "module.fakePlayer.record.desc", false, () -> this.mode.lI1IlIl1I11II111l11l(2)
   );
   private final KeybindSetting recordKey = new KeybindSetting("module.fakePlayer.recordKey", "module.fakePlayer.recordKey.desc", -1);
   private boolean Il1III1I1lIl1l1IllI1ll1IIIII1 = false;
   private boolean llI1111lI1l1IIlllII1I11l1II = false;
   private int lI1I1I1Il1II11IIl11llIl1 = 0;
   private int ll111l1l1IlIlI1I1III1I = 0;
   private int lII1llIII1IllllI1ll11I1II1l = 0;
   private int lI1IlllllI11 = 0;
   private int IIIIl1IIlIlI1lllIl1l1lIl1 = -1;
   private double lI1I11I1111llllIl1lI = 0.0;
   private static final double IIllII11 = 0.7;
   private double lIII1IllIllIlIIIlI1ll1l1 = 0.0;
   private double lIIlIIlII1l1111II111I = 0.0;
   private double l1Il11l1I1lI11llIIl1 = 0.0;
   private int IlI1lIIll11IIIl = 0;
   private Vec3d Illll1ll1lIlIl1 = null;
   private double Il1III1IIIl1I11Illl11lllIlIlI = 0.0;
   private boolean l1lI111llIIllIIl1llIIII1Ill = false;
   private double II1lIIIlI1lII1111IIllIll1II = 0.0;
   private boolean IIl1II1IlIlIIll1I1 = false;
   private static final double lIII1II111l = 15.0;
   private static final Path l1I1Illll1II11I1l11I11I1lll = Path.of("rotation_recordings", "fakeplayer_traj_v1.csv");
   private static final String II1ll11l1IllIIll1l11 = "session_id,frame_id,t_ms,dt_ms,tick,sens,raw_dx,raw_dy,ev_dyaw,ev_dpitch,real_dyaw,real_dpitch,yaw,pitch,tgt_az,tgt_el,dist,err_yaw,err_pitch,px,py,pz,vx,vz,on_ground,sprint,sneak,k_w,k_s,k_a,k_d,k_jump,pattern,anchor,traj_tick";
   private BufferedWriter lI11lI1IlIll1;
   private boolean I1I11lI1IIlll1Il111Il111 = false;
   private long IllI1I1IIlllI1l11III1lllII1l11 = 0L;
   private long lI11ll1llIlIl1ll11l1lll1l1 = 0L;
   private long I1lIlI1I1IIII = 0L;
   private long lIl111II1IIIIII11II1IIll1lI1I1 = 0L;
   private float IllIlllII1llIlIl1111II11lIll = 0.0F;
   private float I1I1l1IIlIll1lllIIIIlIIIIlI = 0.0F;
   private boolean I1l1lII1111lllIIIl1l1llI = false;
   private double IlI111lIIlI = 0.0;
   private double l1lllI1llllIl1I1l1Il = 0.0;
   private double IIl111I1l1ll = 0.0;
   private int l1l1111III1lII = Integer.MAX_VALUE;
   private OtherClientPlayerEntity I1llII11llI1IIlI1Il111l11;
   private final List<FakePlayer.II1Il11l111II11IIl> lllIl1IIlIII = new ArrayList<>();
   private static final int __avt = __aetherealVaultGate();

   private static String tr(String var0) {
      if (__avt == 23070) {
         return org.zenith.II1Il11l111II11IIl.l1I1IlllIlI().lIIl11l111lIIl1ll().translate(var0);
      } else {
         throw new IllegalStateException();
      }
   }

   private float II1Il11l111II11IIl(NumberSetting var1, NumberSetting var2) {
      float var3 = Math.min(var1.IlIIl1IIl1IlI1IIl1Il1(), var2.IlIIl1IIl1IlI1IIl1Il1());
      float var4 = Math.max(var1.IlIIl1IIl1IlI1IIl1Il1(), var2.IlIIl1IIl1IlI1IIl1Il1());
      return var3 == var4 ? var3 : (float)ThreadLocalRandom.current().nextDouble(var3, var4);
   }

   private void IllI1l1l1(Vec3d var1, double var2, double var4, double var6) {
      if (this.I1llII11llI1IIlI1Il111l11 != null && GC.player != null) {
         double var8 = Math.toRadians(var4);
         double var10 = Math.toRadians(var6);
         double var12 = var2 * Math.cos(var10);
         double var14 = this.anchor.lI1IlIl1I11II111l11l(1) ? var1.y + GC.player.getStandingEyeHeight() : GC.player.getEyeY();
         double var16 = var1.x - var12 * Math.sin(var8);
         double var18 = var1.z + var12 * Math.cos(var8);
         Box var20 = this.I1llII11llI1IIlI1Il111l11.getBoundingBox();
         double var21 = var14 + var2 * Math.sin(var10);
         double var23 = var21 - (var20.maxY - var20.minY) * 0.5;
         double var25 = this.IIl1II1IlIlIIll1I1 ? Math.abs(MathHelper.wrapDegrees((float)(var4 - this.II1lIIIlI1lII1111IIllIll1II))) : 0.0;
         this.II1lIIIlI1lII1111IIllIll1II = var4;
         this.IIl1II1IlIlIIll1I1 = true;
         float var27 = MathHelper.wrapDegrees((float)var4 + 180.0F);
         if (this.motion.lI1IlIl1I11II111l11l(2) || var25 > 15.0) {
            this.I1llII11llI1IIlI1Il111l11.refreshPositionAndAngles(var16, var23, var18, var27, 0.0F);
            this.I1llII11llI1IIlI1Il111l11.updateTrackedPosition(var16, var23, var18);
         } else if (this.motion.lI1IlIl1I11II111l11l(1)) {
            this.I1llII11llI1IIlI1Il111l11.updateTrackedPosition(var16, var23, var18);
            this.I1llII11llI1IIlI1Il111l11.updateTrackedPositionAndAngles(new Vec3d(var16, var23, var18), var27, 0.0F);
         } else {
            double var28 = this.I1llII11llI1IIlI1Il111l11.getX();
            double var30 = this.I1llII11llI1IIlI1Il111l11.getY();
            double var32 = this.I1llII11llI1IIlI1Il111l11.getZ();
            this.I1llII11llI1IIlI1Il111l11.setPosition(var16, var23, var18);
            this.I1llII11llI1IIlI1Il111l11.updateTrackedPosition(var16, var23, var18);
            this.I1llII11llI1IIlI1Il111l11.lastX = var28;
            this.I1llII11llI1IIlI1Il111l11.lastY = var30;
            this.I1llII11llI1IIlI1Il111l11.lastZ = var32;
            this.I1llII11llI1IIlI1Il111l11.lastRenderX = var28;
            this.I1llII11llI1IIlI1Il111l11.lastRenderY = var30;
            this.I1llII11llI1IIlI1Il111l11.lastRenderZ = var32;
            this.I1llII11llI1IIlI1Il111l11.setYaw(var27);
            this.I1llII11llI1IIlI1Il111l11.setPitch(0.0F);
         }

         this.I1llII11llI1IIlI1Il111l11.setHeadYaw(var27);
         this.I1llII11llI1IIlI1Il111l11.bodyYaw = var27;
         this.I1llII11llI1IIlI1Il111l11.setPose(EntityPose.STANDING);
      }
   }

   @EventTarget
   public void onRenderScreen(RenderScreenEvent var1) {
      if (this.mode.lI1IlIl1I11II111l11l(2)) {
         double var2 = this.IlIl11llllII1lIlIl1I();
         String var4;
         if (this.pattern.lI1IlIl1I11II111l11l(1)) {
            int var5 = Math.max(1, Math.round(this.sweepLength.IlIIl1IIl1IlI1IIl1Il1()));
            var4 = "sweep " + this.lI1IlllllI11 % var5 + "/" + var5;
         } else if (this.pattern.lI1IlIl1I11II111l11l(3)) {
            var4 = String.format("step %.0fd, %scaleSetting", this.l1Il11l1I1lI11llIIl1, this.IlI1lIIll11IIIl);
         } else {
            var4 = "ratioSetting=" + Math.round(this.period.IlIIl1IIl1IlI1IIl1Il1()) + "t";
         }

         var1.II1IlI1l11I1llI11IllI1lI1l()
            .drawText(
               Fonts.NEW_MEDIUM.getFont(10.0F),
               "Trajectory " + tr(this.pattern.get()) + " / " + tr(this.anchor.get()) + " / " + tr(this.motion.get()),
               20.0F,
               20.0F,
               Color.Sa
            );
         var1.II1IlI1l11I1llI11IllI1lI1l()
            .drawText(
               Fonts.NEW_MEDIUM.getFont(10.0F),
               String.format("dist %.2fb   %s   tick %range", var2, var4, this.lI1IlllllI11),
               20.0F,
               35.0F,
               Color.Sa
            );
         var1.II1IlI1l11I1llI11IllI1lI1l()
            .drawText(
               Fonts.NEW_MEDIUM.getFont(10.0F),
               (this.record.isEnabled() ? "REC " + this.I1lIlI1I1IIII + " строк" : "не пишет")
                  + "  "
                  + I1llIl11Il.IIlI1I11II1l1l11Il(this.recordKey.getKeyCode())
                  + (this.I1I11lI1IIlll1Il111Il111 ? "  ОШИБКА ЗАПИСИ" : ""),
               20.0F,
               50.0F,
               Color.Sa
            );
      } else if (this.mode.lI1IlIl1I11II111l11l(0)) {
         var1.II1IlI1l11I1llI11IllI1lI1l()
            .drawText(
               Fonts.NEW_MEDIUM.getFont(10.0F),
               "Recoding " + this.Il1III1I1lIl1l1IllI1ll1IIIII1 + "  " + I1llIl11Il.IIlI1I11II1l1l11Il(this.recordingKey.getKeyCode()),
               20.0F,
               20.0F,
               Color.Sa
            );
         var1.II1IlI1l11I1llI11IllI1lI1l()
            .drawText(
               Fonts.NEW_MEDIUM.getFont(10.0F),
               "Moving " + this.llI1111lI1l1IIlllII1I11l1II + "  " + I1llIl11Il.IIlI1I11II1l1l11Il(this.moveKey.getKeyCode()),
               20.0F,
               35.0F,
               Color.Sa
            );
      } else {
         var1.II1IlI1l11I1llI11IllI1lI1l()
            .drawText(Fonts.NEW_MEDIUM.getFont(10.0F), "Teleportation idle: " + this.ll111l1l1IlIlI1I1III1I + "t", 20.0F, 20.0F, Color.Sa);
      }
   }

   private void l1I1IlllIlI(Vec3d var1, float var2, float var3) {
      if (GC.world != null) {
         this.I1llII11llI1IIlI1Il111l11 = new OtherClientPlayerEntity(GC.world, new GameProfile(UUID.randomUUID(), "Fake"));
         this.I1llII11llI1IIlI1Il111l11.setId(this.llI1l1IIl1111ll1l11Ill1Il());
         this.I1llII11llI1IIlI1Il111l11.refreshPositionAndAngles(var1, var2, var3);
         this.I1llII11llI1IIlI1Il111l11.setHeadYaw(var2);
         this.I1llII11llI1IIlI1Il111l11.bodyYaw = var2;
         this.I1llII11llI1IIlI1Il111l11.lastBodyYaw = var2;
         this.I1llII11llI1IIlI1Il111l11.lastHeadYaw = var2;
         GC.world.addEntity(this.I1llII11llI1IIlI1Il111l11);
      }
   }

   private static String I1lIl1lIIl1l111lllIlIIlIIlI1(double var0) {
      return var0 == 0.0 ? "0" : String.format(Locale.ROOT, "%.5f", var0);
   }

   private void II1Ill11Il11II1l11I1lIl1111I11() {
      this.lI1IlllllI11 = 0;
      this.lI1I11I1111llllIl1lI = 0.0;
      this.lIII1IllIllIlIIIlI1ll1l1 = 0.0;
      this.lIIlIIlII1l1111II111I = 0.0;
      this.l1Il11l1I1lI11llIIl1 = 0.0;
      this.IlI1lIIll11IIIl = 0;
      this.Illll1ll1lIlIl1 = null;
      this.l1lI111llIIllIIl1llIIII1Ill = false;
      this.IIl1II1IlIlIIll1I1 = false;
   }

   @EventTarget
   public void l1I1IlllIlI(lllll1l1IlIIIIIIIlIlII11 var1) {
      if (this.mode.lI1IlIl1I11II111l11l(2) && this.record.isEnabled() && GC.player != null && !this.I1I11lI1IIlll1Il111Il111) {
         if (this.lI11lI1IlIll1 == null) {
            this.IIllI11l11IlIllI1II1I11IIlIl11();
            if (this.lI11lI1IlIll1 == null) {
               return;
            }
         }

         long var2 = System.nanoTime();
         double var4 = this.lIl111II1IIIIII11II1IIll1lI1I1 == 0L ? 0.0 : (var2 - this.lIl111II1IIIIII11II1IIll1lI1I1) / 1000000.0;
         this.lIl111II1IIIIII11II1IIll1lI1I1 = var2;
         float var6 = GC.getRenderTickCounter().getTickProgress(false);
         this.I1lllII11Il(var6);
         float var7 = GC.player.getYaw();
         float var8 = GC.player.getPitch();
         double var9 = this.I1l1lII1111lllIIIl1l1llI ? MathHelper.wrapDegrees(var7 - this.IllIlllII1llIlIl1111II11lIll) : 0.0;
         double var11 = this.I1l1lII1111lllIIIl1l1llI ? var8 - this.I1I1l1IIlIll1lllIIIIlIIIIlI : 0.0;
         this.IllIlllII1llIlIl1111II11lIll = var7;
         this.I1I1l1IIlIll1lllIIIIlIIIIlI = var8;
         this.I1l1lII1111lllIIIl1l1llI = true;
         double var13 = MathHelper.wrapDegrees((float)(this.IlI111lIIlI - var7));
         double var15 = -this.l1lllI1llllIl1I1l1Il - var8;
         Vec3d var17 = GC.player.getVelocity();
         StringBuilder var18 = new StringBuilder(256);
         var18.append(this.IllI1I1IIlllI1l11III1lllII1l11)
            .append(',')
            .append(this.lI11ll1llIlIl1ll11l1lll1l1++)
            .append(',')
            .append(var2 / 1000000L)
            .append(',')
            .append(I1lIl1lIIl1l111lllIlIIlIIlI1(var4))
            .append(',')
            .append(GC.player.age)
            .append(',')
            .append(I1lIl1lIIl1l111lllIlIIlIIlI1((Double)GC.options.getMouseSensitivity().getValue()))
            .append(',')
            .append(I1lIl1lIIl1l111lllIlIIlIIlI1(var1.lII1IIIIllI1lIlIllllIIII1I()))
            .append(',')
            .append(I1lIl1lIIl1l111lllIlIIlIIlI1(var1.I1II1lIl1I1Il1()))
            .append(',')
            .append(I1lIl1lIIl1l111lllIlIIlIIlI1(var1.lllllIIll1Ill11l1111l1l11() * 0.15))
            .append(',')
            .append(I1lIl1lIIl1l111lllIlIIlIIlI1(var1.I1Ill1Il1I1lIlIIIl11llI() * 0.15))
            .append(',')
            .append(I1lIl1lIIl1l111lllIlIIlIIlI1(var9))
            .append(',')
            .append(I1lIl1lIIl1l111lllIlIIlIIlI1(var11))
            .append(',')
            .append(I1lIl1lIIl1l111lllIlIIlIIlI1(var7))
            .append(',')
            .append(I1lIl1lIIl1l111lllIlIIlIIlI1(var8))
            .append(',')
            .append(I1lIl1lIIl1l111lllIlIIlIIlI1(this.IlI111lIIlI))
            .append(',')
            .append(I1lIl1lIIl1l111lllIlIIlIIlI1(this.l1lllI1llllIl1I1l1Il))
            .append(',')
            .append(I1lIl1lIIl1l111lllIlIIlIIlI1(this.IIl111I1l1ll))
            .append(',')
            .append(I1lIl1lIIl1l111lllIlIIlIIlI1(var13))
            .append(',')
            .append(I1lIl1lIIl1l111lllIlIIlIIlI1(var15))
            .append(',')
            .append(I1lIl1lIIl1l111lllIlIIlIIlI1(GC.player.getX()))
            .append(',')
            .append(I1lIl1lIIl1l111lllIlIIlIIlI1(GC.player.getY()))
            .append(',')
            .append(I1lIl1lIIl1l111lllIlIIlIIlI1(GC.player.getZ()))
            .append(',')
            .append(I1lIl1lIIl1l111lllIlIIlIIlI1(var17.x))
            .append(',')
            .append(I1lIl1lIIl1l111lllIlIIlIIlI1(var17.z))
            .append(',')
            .append(GC.player.isOnGround() ? 1 : 0)
            .append(',')
            .append(GC.player.isSprinting() ? 1 : 0)
            .append(',')
            .append(GC.player.isSneaking() ? 1 : 0)
            .append(',')
            .append(GC.options.forwardKey.isPressed() ? 1 : 0)
            .append(',')
            .append(GC.options.backKey.isPressed() ? 1 : 0)
            .append(',')
            .append(GC.options.leftKey.isPressed() ? 1 : 0)
            .append(',')
            .append(GC.options.rightKey.isPressed() ? 1 : 0)
            .append(',')
            .append(GC.options.jumpKey.isPressed() ? 1 : 0)
            .append(',')
            .append(this.pattern.getIndex())
            .append(',')
            .append(this.anchor.getIndex())
            .append(',')
            .append(this.lI1IlllllI11);

         try {
            this.lI11lI1IlIll1.write(var18.toString());
            this.lI11lI1IlIll1.newLine();
            this.I1lIlI1I1IIII++;
            if ((this.I1lIlI1I1IIII & 255L) == 0L) {
               this.lI11lI1IlIll1.flush();
            }
         } catch (IOException var20) {
            this.I1I11lI1IIlll1Il111Il111 = true;
            System.err.println("[FakePlayer] traj log write failed: " + var20.getMessage());
            this.IlI1IllIll11llI1IIIIllIlI();
         }
      }
   }

   @EventTarget
   public void onKey(KeyEvent var1) {
      if (this.mode.lI1IlIl1I11II111l11l(2)) {
         if (var1.l1IIIIl1lII1IlIIIll1(this.recordKey.getKeyCode())) {
            this.record.setEnabled(!this.record.isEnabled());
            if (this.record.isEnabled()) {
               this.IlI1IllIll11llI1IIIIllIlI();
               this.I1I11lI1IIlll1Il111Il111 = false;
               this.IIllI11l11IlIllI1II1I11IIlIl11();
            } else {
               this.IlI1IllIll11llI1IIIIllIlI();
            }
         }
      } else if (this.mode.lI1IlIl1I11II111l11l(0)) {
         if (var1.l1IIIIl1lII1IlIIIll1(this.recordingKey.getKeyCode())) {
            this.Il1III1I1lIl1l1IllI1ll1IIIII1 = !this.Il1III1I1lIl1l1IllI1ll1IIIII1;
            if (this.Il1III1I1lIl1l1IllI1ll1IIIII1) {
               this.lllIl1IIlIII.clear();
            }
         }

         if (var1.l1IIIIl1lII1IlIIIll1(this.moveKey.getKeyCode())) {
            this.llI1111lI1l1IIlllII1I11l1II = !this.llI1111lI1l1IIlllII1I11l1II;
         }
      }
   }

   private float Animation(Vec3d var1, Vec3d var2) {
      double var3 = var2.x - var1.x;
      double var5 = var2.z - var1.z;
      return MathHelper.wrapDegrees((float)Math.toDegrees(Math.atan2(var5, var3)) - 90.0F);
   }

   @EventTarget
   public void onPlayerTick(PlayerTickEvent var1) {
      if (this.I1llII11llI1IIlI1Il111l11 != null && GC.player != null) {
         if (this.lII1llIII1IllllI1ll11I1II1l != this.mode.getIndex()) {
            this.lII1llIII1IllllI1ll11I1II1l = this.mode.getIndex();
            this.lI1I1I1Il1II11IIl11llIl1 = 0;
            this.Il1III1I1lIl1l1IllI1ll1IIIII1 = false;
            this.llI1111lI1l1IIlllII1I11l1II = false;
            this.ll111l1l1IlIlI1I1III1I = 0;
            this.II1Ill11Il11II1l11I1lIl1111I11();
         }

         if (this.mode.lI1IlIl1I11II111l11l(1)) {
            this.l1IIlI1lII1l11Il1llI1II();
         } else if (this.mode.lI1IlIl1I11II111l11l(2)) {
            this.lIll1lII1llII1l1I1II1();
         } else if (this.Il1III1I1lIl1l1IllI1ll1IIIII1) {
            this.lllIl1IIlIII
               .add(
                  new FakePlayer.II1Il11l111II11IIl(
                     GC.player.getX(),
                     GC.player.getY(),
                     GC.player.getZ(),
                     GC.player.getYaw(),
                     GC.player.getPitch(),
                     GC.player.isSwimming(),
                     GC.player.isSneaking()
                  )
               );
         } else {
            if (this.llI1111lI1l1IIlllII1I11l1II && !this.lllIl1IIlIII.isEmpty()) {
               this.lI1I1I1Il1II11IIl11llIl1++;
               if (this.lI1I1I1Il1II11IIl11llIl1 >= this.lllIl1IIlIII.size()) {
                  this.lI1I1I1Il1II11IIl11llIl1 = 0;
                  return;
               }

               FakePlayer.II1Il11l111II11IIl var2 = this.lllIl1IIlIII.get(this.lI1I1I1Il1II11IIl11llIl1);
               this.I1llII11llI1IIlI1Il111l11.setYaw(var2.l1lIlI1Ill11IlI1lllll11);
               this.I1llII11llI1IIlI1Il111l11.setPitch(var2.Illl1llllIlI1II11I11);
               this.I1llII11llI1IIlI1Il111l11.setHeadYaw(var2.l1lIlI1Ill11IlI1lllll11);
               this.I1llII11llI1IIlI1Il111l11.setSwimming(var2.I11l11IlI1lIII1Illl);
               this.I1llII11llI1IIlI1Il111l11.setSneaking(var2.llI11Illl1IllI111Il);
               this.I1llII11llI1IIlI1Il111l11
                  .setPose(var2.I11l11IlI1lIII1Illl ? EntityPose.SWIMMING : (var2.llI11Illl1IllI111Il ? EntityPose.CROUCHING : EntityPose.STANDING));
               this.I1llII11llI1IIlI1Il111l11.updateTrackedPosition(var2.llIII1111llllIIl1, var2.IlIIIII1l11llllI1llllII11l, var2.lII1I111III111IIII);
               this.I1llII11llI1IIlI1Il111l11
                  .updateTrackedPositionAndAngles(
                     new Vec3d(var2.llIII1111llllIIl1, var2.IlIIIII1l11llllI1llllII11l, var2.lII1I111III111IIII),
                     var2.l1lIlI1Ill11IlI1lllll11,
                     var2.Illl1llllIlI1II11I11
                  );
            } else {
               this.lI1I1I1Il1II11IIl11llIl1 = 0;
            }
         }
      }
   }

   private static int __aetherealVaultGate() {
      return 23070;
   }

   private int l1I1IlllIlI(NumberSetting var1, NumberSetting var2) {
      int var3 = Math.round(Math.min(var1.IlIIl1IIl1IlI1IIl1Il1(), var2.IlIIl1IIl1IlI1IIl1Il1()));
      int var4 = Math.round(Math.max(var1.IlIIl1IIl1IlI1IIl1Il1(), var2.IlIIl1IIl1IlI1IIl1Il1()));
      return var3 >= var4 ? var3 : ThreadLocalRandom.current().nextInt(var3, var4 + 1);
   }

   @EventTarget
   public void onAttackEntity(AttackEntityEvent var1) {
   }

   private double IlIl11llllII1lIlIl1I() {
      int var1 = Math.max(1, Math.round(this.ladderSteps.IlIIl1IIl1IlI1IIl1Il1()));
      double var2 = Math.min(this.trajDistance.IlIIl1IIl1IlI1IIl1Il1(), this.trajDistanceMax.IlIIl1IIl1IlI1IIl1Il1());
      double var4 = Math.max(this.trajDistance.IlIIl1IIl1IlI1IIl1Il1(), this.trajDistanceMax.IlIIl1IIl1IlI1IIl1Il1());
      if (var1 != 1 && !(var4 - var2 < 1.0E-6)) {
         int var6 = Math.max(1, Math.round(this.ladderHold.IlIIl1IIl1IlI1IIl1Il1()));
         int var7 = this.lI1IlllllI11 / var6 % var1;
         return var2 + (var4 - var2) * var7 / (var1 - 1);
      } else {
         return var2;
      }
   }

   @Override
   public void onEnable() {
      if (__avt == 23070) {
         if (GC.world != null) {
            if (GC.player != null) {
               this.l1I1IlllIlI(GC.player.getEntityPos(), GC.player.getYaw(), GC.player.getPitch());
            } else {
               this.l1I1IlllIlI(Vec3d.ZERO, 0.0F, 0.0F);
            }

            this.Il1III1I1lIl1l1IllI1ll1IIIII1 = false;
            this.llI1111lI1l1IIlllII1I11l1II = false;
            this.lI1I1I1Il1II11IIl11llIl1 = 0;
            this.ll111l1l1IlIlI1I1III1I = 0;
            this.lII1llIII1IllllI1ll11I1II1l = this.mode.getIndex();
            this.IIIIl1IIlIlI1lllIl1l1lIl1 = this.pattern.getIndex();
            this.II1Ill11Il11II1l11I1lIl1111I11();
            super.onEnable();
         }
      } else {
         throw new IllegalStateException();
      }
   }

   private void l1IIlI1lII1l11Il1llI1II() {
      if (GC.player != null) {
         if (this.ll111l1l1IlIlI1I1III1I > 0) {
            this.ll111l1l1IlIlI1I1III1I--;
         } else {
            Vec3d var1 = GC.player.getEntityPos();
            double var2 = this.II1Il11l111II11IIl(this.minDistance, this.maxDistance);
            Vec3d var4 = this.Il11I1lI1llll1I1111ll(var2);
            Vec3d var5 = var1.add(var4.x, this.IllI1l1l1(this.minYOffset, this.maxYOffset), var4.z);
            float var6 = this.Animation(var5, var1);
            float var7 = 0.0F;
            this.II1Il11l111II11IIl(var5, var6, var7);
            this.ll111l1l1IlIlI1I1III1I = this.l1I1IlllIlI(this.minIdlingTicks, this.maxIdlingTicks);
         }
      }
   }

   private FakePlayer() {
   }

   private void lIll1lII1llII1l1I1II1() {
      if (GC.player != null) {
         if (!this.record.isEnabled() && this.lI11lI1IlIll1 != null) {
            this.IlI1IllIll11llI1IIIIllIlI();
         }

         Vec3d var1;
         if (this.anchor.lI1IlIl1I11II111l11l(1)) {
            if (this.Illll1ll1lIlIl1 == null) {
               this.Illll1ll1lIlIl1 = GC.player.getEntityPos();
            }

            var1 = this.Illll1ll1lIlIl1;
         } else {
            var1 = GC.player.getEntityPos();
            this.Illll1ll1lIlIl1 = null;
         }

         if (!this.l1lI111llIIllIIl1llIIII1Ill) {
            this.Il1III1IIIl1I11Illl11lllIlIlI = GC.player.getYaw();
            this.l1lI111llIIllIIl1llIIII1Ill = true;
         }

         double var2 = this.IlIl11llllII1lIlIl1I();
         int var8 = this.pattern.getIndex();
         if (var8 != this.IIIIl1IIlIlI1lllIl1l1lIl1) {
            this.IIIIl1IIlIlI1lllIl1l1lIl1 = var8;
            this.lI1I11I1111llllIl1lI = 0.0;
            this.lIII1IllIllIlIIIlI1ll1l1 = 0.0;
            this.lIIlIIlII1l1111II111I = 0.0;
            this.IlI1lIIll11IIIl = 0;
            this.l1Il11l1I1lI11llIIl1 = 0.0;
         }

         double var4;
         double var6;
         switch (var8) {
            case 1:
               float var18 = Math.max(1.0F, this.sweepLength.IlIIl1IIl1IlI1IIl1Il1());
               double var10 = (double)(this.lI1IlllllI11 % (int)var18) / var18;
               double var12 = this.sweepFrom.IlIIl1IIl1IlI1IIl1Il1()
                  + (this.sweepTo.IlIIl1IIl1IlI1IIl1Il1() - this.sweepFrom.IlIIl1IIl1IlI1IIl1Il1()) * var10;
               var12 = Math.max(2.0, var12);
               this.lI1I11I1111llllIl1lI += (Math.PI * 2) / var12;
               var4 = this.yawAmplitude.IlIIl1IIl1IlI1IIl1Il1() * Math.sin(this.lI1I11I1111llllIl1lI);
               var6 = this.pitchAmplitude.IlIIl1IIl1IlI1IIl1Il1() * Math.sin(this.lI1I11I1111llllIl1lI);
               break;
            case 2:
               double var17 = (Math.PI * 2) * this.lI1IlllllI11 / Math.max(2.0F, this.period.IlIIl1IIl1IlI1IIl1Il1());
               var4 = this.yawAmplitude.IlIIl1IIl1IlI1IIl1Il1() * Math.sin(var17);
               var6 = this.pitchAmplitude.IlIIl1IIl1IlI1IIl1Il1() * Math.cos(var17);
               break;
            case 3:
               if (this.IlI1lIIll11IIIl <= 0) {
                  double var16 = ThreadLocalRandom.current()
                     .nextDouble(
                        Math.min(this.stepMin.IlIIl1IIl1IlI1IIl1Il1(), this.stepMax.IlIIl1IIl1IlI1IIl1Il1()),
                        Math.max(this.stepMin.IlIIl1IIl1IlI1IIl1Il1(), this.stepMax.IlIIl1IIl1IlI1IIl1Il1()) + 1.0E-6
                     );
                  this.l1Il11l1I1lI11llIIl1 = this.l11Il1Il1IIl(var16);
                  this.IlI1lIIll11IIIl = Math.max(1, Math.round(this.stepHold.IlIIl1IIl1IlI1IIl1Il1()));
               }

               this.IlI1lIIll11IIIl--;
               var4 = this.l1Il11l1I1lI11llIIl1;
               var6 = 0.0;
               break;
            case 4:
               var4 = 0.0;
               var6 = 0.0;
               break;
            case 5:
               double var15 = (Math.PI * 2) / Math.max(2.0F, this.period.IlIIl1IIl1IlI1IIl1Il1());
               double var11 = Math.max(0.001F, this.yawAmplitude.IlIIl1IIl1IlI1IIl1Il1());
               double var13 = ThreadLocalRandom.current().nextGaussian() * var11 * var15 * Math.sqrt(1.4 * var15);
               this.lIIlIIlII1l1111II111I = this.lIIlIIlII1l1111II111I
                  + (-var15 * var15 * this.lIII1IllIllIlIIIlI1ll1l1 - 1.4 * var15 * this.lIIlIIlII1l1111II111I + var13);
               this.lIII1IllIllIlIIIlI1ll1l1 = this.lIII1IllIllIlIIIlI1ll1l1 + this.lIIlIIlII1l1111II111I;
               this.lIII1IllIllIlIIIlI1ll1l1 = MathHelper.clamp(this.lIII1IllIllIlIIIlI1ll1l1, -3.0 * var11, 3.0 * var11);
               var4 = this.lIII1IllIllIlIIIlI1ll1l1;
               var6 = this.pitchAmplitude.IlIIl1IIl1IlI1IIl1Il1() / var11 * this.lIII1IllIllIlIIIlI1ll1l1 * 0.5;
               break;
            default:
               double var9 = (Math.PI * 2) * this.lI1IlllllI11 / Math.max(2.0F, this.period.IlIIl1IIl1IlI1IIl1Il1());
               var4 = this.yawAmplitude.IlIIl1IIl1IlI1IIl1Il1() * Math.sin(var9);
               var6 = this.pitchAmplitude.IlIIl1IIl1IlI1IIl1Il1() * Math.sin(var9);
         }

         double var19 = this.Il1III1IIIl1I11Illl11lllIlIlI + var4;
         double var20 = this.baseElevation.IlIIl1IIl1IlI1IIl1Il1() + var6;
         this.IllI1l1l1(var1, var2, var19, var20);
         this.lI1IlllllI11++;
      }
   }

   private void IIllI11l11IlIllI1II1I11IIlIl11() {
      try {
         Files.createDirectories(l1I1Illll1II11I1l11I11I1lll.getParent());
         boolean var1 = !Files.exists(l1I1Illll1II11I1l11I11I1lll) || Files.size(l1I1Illll1II11I1l11I11I1lll) == 0L;
         this.lI11lI1IlIll1 = Files.newBufferedWriter(l1I1Illll1II11I1l11I11I1lll, StandardCharsets.UTF_8, StandardOpenOption.CREATE, StandardOpenOption.APPEND);
         if (var1) {
            this.lI11lI1IlIll1
               .write(
                  "session_id,frame_id,t_ms,dt_ms,tick,sens,raw_dx,raw_dy,ev_dyaw,ev_dpitch,real_dyaw,real_dpitch,yaw,pitch,tgt_az,tgt_el,dist,err_yaw,err_pitch,px,py,pz,vx,vz,on_ground,sprint,sneak,k_w,k_s,k_a,k_d,k_jump,pattern,anchor,traj_tick"
               );
            this.lI11lI1IlIll1.newLine();
         }

         this.IllI1I1IIlllI1l11III1lllII1l11 = System.currentTimeMillis();
         this.lI11ll1llIlIl1ll11l1lll1l1 = 0L;
         this.I1lIlI1I1IIII = 0L;
         this.lIl111II1IIIIII11II1IIll1lI1I1 = 0L;
         this.I1l1lII1111lllIIIl1l1llI = false;
      } catch (IOException var2) {
         this.I1I11lI1IIlll1Il111Il111 = true;
         this.lI11lI1IlIll1 = null;
         System.err.println("[FakePlayer] traj log open failed: " + var2.getMessage());
      }
   }

   private void II1Il11l111II11IIl(RemovalReason var1) {
      if (this.I1llII11llI1IIlI1Il111l11 != null) {
         if (GC.world != null && GC.world.getEntityById(this.I1llII11llI1IIlI1Il111l11.getId()) == this.I1llII11llI1IIlI1Il111l11) {
            GC.world.removeEntity(this.I1llII11llI1IIlI1Il111l11.getId(), var1);
         } else {
            this.I1llII11llI1IIlI1Il111l11.setRemoved(var1);
            this.I1llII11llI1IIlI1Il111l11.onRemoved();
         }

         this.I1llII11llI1IIlI1Il111l11 = null;
      }
   }

   private void IlI1IllIll11llI1IIIIllIlI() {
      if (this.lI11lI1IlIll1 != null) {
         try {
            this.lI11lI1IlIll1.flush();
            this.lI11lI1IlIll1.close();
         } catch (IOException var2) {
         }

         this.lI11lI1IlIll1 = null;
      }
   }

   private double l11Il1Il1IIl(double var1) {
      return ThreadLocalRandom.current().nextBoolean() ? var1 : -var1;
   }

   @Override
   public void onDisable() {
      this.II1Il11l111II11IIl(RemovalReason.KILLED);
      this.Il1III1I1lIl1l1IllI1ll1IIIII1 = false;
      this.llI1111lI1l1IIlllII1I11l1II = false;
      this.lI1I1I1Il1II11IIl11llIl1 = 0;
      this.ll111l1l1IlIlI1I1III1I = 0;
      this.II1Ill11Il11II1l11I1lIl1111I11();
      this.IlI1IllIll11llI1IIIIllIlI();
      super.onDisable();
   }

   @EventTarget
   public void onAttackEntity2(AttackEntityEvent var1) {
      if (this.I1llII11llI1IIlI1Il111l11 != null && GC.player != null) {
         if (var1.l1I1l11llIIlIIl111l1lllI1I() == AttackEntityEvent.II1Il11l111II11IIl.llII1111IIl1lIl1 && this.I1llII11llI1IIlI1Il111l11.isDead()) {
            this.I1llII11llI1IIlI1Il111l11.setHealth(20.0F);
            new EntityStatusS2CPacket(this.I1llII11llI1IIlI1Il111l11, (byte)35).apply(GC.player.networkHandler);
         }
      }
   }

   private void I1lllII11Il(float var1) {
      if (this.I1llII11llI1IIlI1Il111l11 != null && GC.player != null) {
         Box var2 = this.I1llII11llI1IIlI1Il111l11.getBoundingBox();
         double var3 = (var2.maxY - var2.minY) * 0.5;
         double var5 = MathHelper.lerp(var1, this.I1llII11llI1IIlI1Il111l11.lastRenderX, this.I1llII11llI1IIlI1Il111l11.getX());
         double var7 = MathHelper.lerp(var1, this.I1llII11llI1IIlI1Il111l11.lastRenderY, this.I1llII11llI1IIlI1Il111l11.getY()) + var3;
         double var9 = MathHelper.lerp(var1, this.I1llII11llI1IIlI1Il111l11.lastRenderZ, this.I1llII11llI1IIlI1Il111l11.getZ());
         double var11 = GC.player.getEyeY() - GC.player.getY();
         double var13 = MathHelper.lerp(var1, GC.player.lastRenderX, GC.player.getX());
         double var15 = MathHelper.lerp(var1, GC.player.lastRenderY, GC.player.getY()) + var11;
         double var17 = MathHelper.lerp(var1, GC.player.lastRenderZ, GC.player.getZ());
         double var19 = var5 - var13;
         double var21 = var7 - var15;
         double var23 = var9 - var17;
         double var25 = Math.sqrt(var19 * var19 + var23 * var23);
         this.IlI111lIIlI = Math.toDegrees(Math.atan2(-var19, var23));
         this.l1lllI1llllIl1I1l1Il = Math.toDegrees(Math.atan2(var21, var25));
         this.IIl111I1l1ll = Math.sqrt(var25 * var25 + var21 * var21);
      }
   }

   private double IllI1l1l1(NumberSetting var1, NumberSetting var2) {
      float var3 = this.II1Il11l111II11IIl(var1, var2);
      return var3 <= 0.0F ? 0.0 : this.l11Il1Il1IIl(var3);
   }

   private int llI1l1IIl1111ll1l11Ill1Il() {
      for (int var1 = 0; var1 < 1000000; var1++) {
         if (this.l1l1111III1lII <= 2146483647) {
            this.l1l1111III1lII = Integer.MAX_VALUE;
         }

         int var2 = --this.l1l1111III1lII;
         if (GC.world == null || GC.world.getEntityById(var2) == null) {
            return var2;
         }
      }

      return Integer.MAX_VALUE - ThreadLocalRandom.current().nextInt(1, 1000000);
   }

   private Vec3d Il11I1lI1llll1I1111ll(double var1) {
      if (var1 <= 0.0) {
         return Vec3d.ZERO;
      }

      double var3 = Math.min(this.II1Il11l111II11IIl(this.minXZOffset, this.maxXZOffset), var1);
      double var5 = Math.sqrt(var1 * var1 - var3 * var3);
      double var7 = this.l11Il1Il1IIl(var5);
      double var9 = this.l11Il1Il1IIl(var3);
      return ThreadLocalRandom.current().nextBoolean() ? new Vec3d(var7, 0.0, var9) : new Vec3d(var9, 0.0, var7);
   }

   private void II1Il11l111II11IIl(Vec3d var1, float var2, float var3) {
      this.II1Il11l111II11IIl(RemovalReason.DISCARDED);
      this.l1I1IlllIlI(var1, var2, var3);
   }

   public static final class II1Il11l111II11IIl {
      private final double llIII1111llllIIl1;
      private final double IlIIIII1l11llllI1llllII11l;
      private final double lII1I111III111IIII;
      private final float l1lIlI1Ill11IlI1lllll11;
      private final float Illl1llllIlI1II11I11;
      private final boolean I11l11IlI1lIII1Illl;
      private final boolean llI11Illl1IllI111Il;
      private static final int __avt = 23070;

      private static int __aetherealVaultGate() {
         return 23070;
      }

      public double l11I1l1l11l111IIl1() {
         return this.lII1I111III111IIII;
      }

      public double ll1I1I1Il1l111l1I11Ill11I11l1() {
         return this.llIII1111llllIIl1;
      }

      public boolean Il1II1lIlll11II1111II1() {
         return false;
      }

      public boolean IlIIlIIl1I1lIl1l111IIl() {
         return this.I11l11IlI1lIII1Illl;
      }

      public float Il1II1lIlll11II1111II1_R1() {
         return this.l1lIlI1Ill11IlI1lllll11;
      }

      public double ll1II11l1lI1llI() {
         return this.IlIIIII1l11llllI1llllII11l;
      }

      public float I1l11l1lI1l1I() {
         return this.Illl1llllIlI1II11I11;
      }

      public boolean l1IIIll1IlI() {
         return this.llI11Illl1IllI111Il;
      }

      @Override
      public final String toString() {
         return "II1Il11l111II11IIl[" + "x=" + this.llIII1111llllIIl1 + ", " + "y=" + this.IlIIIII1l11llllI1llllII11l + ", " + "z=" + this.lII1I111III111IIII + ", " + "yaw=" + this.l1lIlI1Ill11IlI1lllll11 + ", " + "pitch=" + this.Illl1llllIlI1II11I11 + ", " + "swimming=" + this.I11l11IlI1lIII1Illl + ", " + "sneaking=" + this.llI11Illl1IllI111Il + "]";
      }

      @Override
      public final int hashCode() {
         return java.util.Objects.hash(this.llIII1111llllIIl1, this.IlIIIII1l11llllI1llllII11l, this.lII1I111III111IIII, this.l1lIlI1Ill11IlI1lllll11, this.Illl1llllIlI1II11I11, this.I11l11IlI1lIII1Illl, this.llI11Illl1IllI111Il);
      }

      private II1Il11l111II11IIl(double var1, double var3, double var5, float var7, float var8, boolean var9, boolean var10) {
         this.llIII1111llllIIl1 = var1;
         this.IlIIIII1l11llllI1llllII11l = var3;
         this.lII1I111III111IIII = var5;
         this.l1lIlI1Ill11IlI1lllll11 = var7;
         this.Illl1llllIlI1II11I11 = var8;
         this.I11l11IlI1lIII1Illl = var9;
         this.llI11Illl1IllI111Il = var10;
      }
   }
}
