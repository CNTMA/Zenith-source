package org.zenith;

import com.darkmagician6.eventapi.EventManager;
import com.darkmagician6.eventapi.EventTarget;
import java.lang.ref.WeakReference;
import java.lang.runtime.ObjectMethods;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Map;
import net.minecraft.client.network.AbstractClientPlayerEntity;
import net.minecraft.client.render.OverlayTexture;
import net.minecraft.client.render.WorldRenderer;
import net.minecraft.client.render.VertexConsumerProvider.Immediate;
import net.minecraft.client.render.command.OrderedRenderCommandQueue;
import net.minecraft.client.util.math.MatrixStack;
import net.minecraft.entity.LivingEntity;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.MathHelper;
import net.minecraft.util.math.Vec3d;
import net.minecraft.world.World;
import org.joml.Matrix4f;
import org.joml.Quaternionf;
import org.joml.Vector3f;
import org.zenith.client.modules.impl.combat.AimAssist;
import org.zenith.client.modules.impl.combat.Aura;

public final class llllII11l1111IlI1l implements Globals {
   private static final double llll1I1llIIl1I1llI1I1l1 = 64.0;
   private static final Matrix4f IIII1Illl11I1I1 = new Matrix4f();
   private static final Vector3f l1lI1I1IlllIII11III1Il11Il = new Vector3f();
   private static final Map<Integer, I1I11lllIlIIII1IlIII1l11l> lI1IlII1IlI1I1IlI1II = new HashMap<>();
   private static double clock;
   private static final lII1llI1Ill1lllIlll11ll11I1l I1IIIl11l11l11IIII1lIIIIIlI1ll = new lII1llI1Ill1lllIlll11ll11I1l();
   private static final lIl1ll1IIIl11IIll1Il1lll1I1 Il1IIllIl11ll11 = new lIl1ll1IIIl11IIll1Il1lll1I1();
   private static WeakReference<World> IlIll1l1lI1 = new WeakReference<>(null);
   private long lastNanos;
   private static final int __avt = __aetherealVaultGate();

   private static float[] II1Il11l111II11IIl(I1I11lllIlIIII1IlIII1l11l var0, float var1, float var2) {
      if (__avt == 23070) {
         float[] var3 = var0.IlllII11Illl.II1Il11l111II11IIl(var0.II1IIllII1I111l111I1III, var0.IlIl1ll1IIl1IlllIl11llIIl11I, var1, null);
         int var4 = var0.II1IIllII1I111l111I1III.lII1llI1Ill1lllIlll11ll11I1l("head");
         if (var4 >= 0 && !var0.llll11ll1I1lll()) {
            var3[var4 * 9 + 1] = var3[var4 * 9 + 1] + (float)Math.toRadians(-var0.ll1I11I1Il1IlI11IIIl11l11l.II1IIlI11I1IlIllIIIIII111lll1I(var2));
         }

         return var3;
      } else {
         throw new IllegalStateException();
      }
   }

   public llllII11l1111IlI1l() {
      EventManager.register(this);
   }

   private static void II1Il11l111II11IIl(MatrixStack var0, float var1, float var2, float var3) {
      var0.multiply(new Quaternionf().rotationY((float)Math.toRadians(180.0 - var1)));
      float var4 = 1.0F + var3 * 0.18F;
      var0.scale(var2 * var4, var2 / var4, var2 * var4);
      var0.scale(-1.0F, -1.0F, 1.0F);
      var0.translate(0.0F, -1.501F, 0.0F);
   }

   private static void II1Il11l111II11IIl(
      lIIIIIll1I1I1I var0, float[] var1, MatrixStack var2, OrderedRenderCommandQueue var3, int var4, boolean var5, int var6, boolean var7
   ) {
      llIll1lI1llIIIlIII1I.II1Il11l111II11IIl(var0, var1, 6, var2, var3, var4, OverlayTexture.DEFAULT_UV, var7, var5, var6);
   }

   public static void II1Il11l111II11IIl(
      WardrobeItem var0, lIIIIIll1I1I1I var1, MatrixStack var2, OrderedRenderCommandQueue var3, int var4, float var5
   ) {
      if (var1 != null) {
         I1IIIl11l11l11IIII1lIIIIIlI1ll.II1Il11l111II11IIl(var1, "idle", var5);
         float[] var6 = Il1IIllIl11ll11.II1Il11l111II11IIl(var1, I1IIIl11l11l11IIII1lIIIIIlI1ll, var5, null);
         II1Il11l111II11IIl(var1, var6, var2, var3, var4, var0.IlII1llll1lll11lIl1().lIllIIIllIlII1ll1I1llI(), -1, true);
      }
   }

   @EventTarget
   public void onRender3D(Render3DEvent var1) {
      if (__avt != 23070) {
         throw new IllegalStateException();
      }

      WardrobeManager var2 = WardrobeManager.l1llI1II111();
      if (var2 != null && GC.world != null && GC.player != null) {
         if (IlIll1l1lI1.get() != GC.world) {
            IlIll1l1lI1 = new WeakReference<>(GC.world);
            lI1IlII1IlI1I1IlI1II.clear();
         }

         long var3 = System.nanoTime();
         double var5 = this.lastNanos == 0L ? 0.0 : Math.min(0.25, (var3 - this.lastNanos) / 1.0E9);
         this.lastNanos = var3;
         float var7 = var1.I1l1I1I11Il1IllIl1();
         clock += var5;
         float var8 = (float)(clock % 100000.0);
         Vec3d var9 = GC.gameRenderer.getCamera().getCameraPos();
         ArrayList var10 = new ArrayList();
         HashSet var11 = new HashSet();

         for (AbstractClientPlayerEntity var13 : GC.world.getPlayers()) {
            boolean var14 = var13 == GC.player;
            if ((var14 ? var2.showSelf.isEnabled() : var2.showOthers.isEnabled())
               && !var13.isSpectator()
               && !var13.isInvisible()
               && !(var13.squaredDistanceTo(var9) > 4096.0)) {
               WardrobeItem var15 = var2.II1Il11l111II11IIl(
                  var2.MojangApi(var13.getGameProfile().name(), var14), WardrobeSlot.lI1IlIIIIll111111IIIl1l11l1lI
               );
               if (var15 != null) {
                  lIIIIIll1I1I1I var16 = var2.lll11lI1I1I().lIIl11l111lIIl1ll(var15);
                  if (var16 != null && var16.lIl1IlIl111IIIlIl1lIIlI1IlIl != null) {
                     I1I11lllIlIIII1IlIII1l11l var17 = lI1IlII1IlI1I1IlI1II.get(var13.getId());
                     if (var17 == null || var17.IIlII1l1lIllIl != var15) {
                        var17 = new I1I11lllIlIIII1IlIII1l11l(var15, var16);
                        lI1IlII1IlI1I1IlI1II.put(var13.getId(), var17);
                     }

                     var11.add(var13.getId());
                     var17.II1Il11l111II11IIl(var13, var14 ? I1IIl1IIlllI1Il11lI1I1I() : null, var5, var8);
                     float var18 = var17.ll1I11I1Il1IlI11IIIl11l11l.IlI1I11I1111I1I1Illl1lIIl1Il();
                     Vec3d var19 = var17.ll1I11I1Il1IlI11IIIl11l11l.lIl11I1111lIll1lIll(var18);
                     float var20 = var17.ll1I11I1Il1IlI11IIIl11l11l.lll11lIl1IlllI11lIlI1IlIlIIIIl(var18);
                     float var21 = var2.petScale.IlIIl1IIl1IlI1IIl1Il1() * var17.II1I1lIlI1ll1lIIlII111.I1ll1Ill1l1I1();
                     float[] var22 = II1Il11l111II11IIl(var17, var8, var18);
                     if (var17.I1l1I1I1l1()) {
                        Vec3d var23 = var13.getLerpedPos(var7);
                        var20 = MathHelper.lerpAngleDegrees(var7, var13.lastBodyYaw, var13.bodyYaw);
                        Vec3d var24 = var17.l1I1IlllIlI(var13, var23, var20);
                        float var25 = var17.llI1l111111I1lll1IIl11lllIIl1(var18);
                        Vec3d var26 = var17.I1lIllII1lI();
                        if (var25 < 1.0F && var26 != null) {
                           float var27 = var25 * var25 * (3.0F - 2.0F * var25);
                           var19 = var26.lerp(var24, var27).add(0.0, Math.sin(Math.PI * var25) * 0.55, 0.0);
                        } else {
                           var19 = var24;
                        }

                        var21 *= MathHelper.lerp(var25, 1.0F, var17.lI1IlllllIIl1l1II());
                        var17.II1Il11l111II11IIl((float)var5, var22);
                        if (var14 && GC.options.getPerspective().isFirstPerson() && var25 > 0.5F) {
                           continue;
                        }
                     } else {
                        var17.II1Il11l111II11IIl((float)var5, var22);
                     }

                     int var30 = WorldRenderer.getLightmapCoordinates(GC.world, BlockPos.ofFloored(var19.x, var19.y + 0.3, var19.z));
                     var10.add(
                        new llllII11l1111IlI1l.II1Il11l111II11IIl(
                           var17, var19, var20, var17.ll1I11I1Il1IlI11IIIl11l11l.II1IIlI11I1IlIllIIIIII111lll1I(var18), (float[])var22.clone(), var30, var21
                        )
                     );
                  }
               }
            }
         }

         lI1IlII1IlI1I1IlI1II.keySet().retainAll(var11);
         if (!var10.isEmpty()) {
            MatrixStack var28 = var1.IIlIIl1I111lIl11l();
            Immediate var29 = GC.getBufferBuilders().getEntityVertexConsumers();
            lIl1l1l1l1IIIlIl1lI11IlI11l.II1Il11l111II11IIl(
               var29,
               var3x -> {
                  for (llllII11l1111IlI1l.II1Il11l111II11IIl var5x : var10) {
                     var28.push();

                     try {
                        var28.translate(var5x.l111ll11llI.x - var9.x, var5x.l111ll11llI.y - var9.y, var5x.l111ll11llI.z - var9.z);
                        II1Il11l111II11IIl(
                           var28, var5x.llIlll11lIlll1Il1111lI1, var5x.IIlIlIIl1I11I11IIIl111l1I1l, var5x.IIllI1Il1lI1.lI1IIllllIIl1lllll1IIl1lI1()
                        );
                        int var6 = Math.round(Math.max(0.1F, Math.min(1.0F, var5x.IIllI1Il1lI1.I11II1ll1II1IllI())) * 255.0F);
                        II1Il11l111II11IIl(
                           var5x.IIllI1Il1lI1.II1IIllII1I111l111I1III,
                           var5x.lII1llIIII1lI1lI,
                           var28,
                           var3x,
                           var5x.l11l111I1l1Il1llIllI1lI1l11,
                           var5x.IIllI1Il1lI1.IIlII1l1lIllIl.IlII1llll1lll11lIl1().lIllIIIllIlII1ll1I1llI(),
                           var6 << 24 | 16777215,
                           true
                        );
                     } finally {
                        var28.pop();
                     }
                  }
               }
            );
            var29.draw();
         }
      } else {
         lI1IlII1IlI1I1IlI1II.clear();
      }
   }

   public static void clear() {
      lI1IlII1IlI1I1IlI1II.clear();
   }

   private static int __aetherealVaultGate() {
      return 23070;
   }

   private static LivingEntity I1IIl1IIlllI1Il11lI1I1I() {
      try {
         LivingEntity var0 = Aura.lIII11IlIIIlIIl1llllI11I.l1IlI11ll1l11II11();
         return var0 == null ? AimAssist.Ill1II11IIlI1I1I1l.l1IlI11ll1l11II11() : var0;
      } catch (Throwable var1) {
         return null;
      }
   }

   static Vec3d II1Il11l111II11IIl(I1I11lllIlIIII1IlIII1l11l var0, float[] var1, int var2, float var3, float var4, float var5) {
      float var6 = var0.ll1I11I1Il1IlI11IIIl11l11l.IlI1I11I1111I1I1Illl1lIIl1Il();
      Vec3d var7 = var0.ll1I11I1Il1IlI11IIIl11l11l.lIl11I1111lIll1lIll(var6);
      float var8 = WardrobeManager.l1llI1II111() == null
         ? 1.0F
         : WardrobeManager.l1llI1II111().petScale.IlIIl1IIl1IlI1IIl1Il1() * var0.II1I1lIlI1ll1lIIlII111.I1ll1Ill1l1I1();
      IIII1Illl11I1I1.identity();
      IIII1Illl11I1I1.translate((float)var7.x, (float)var7.y, (float)var7.z);
      IIII1Illl11I1I1.rotateY((float)Math.toRadians(180.0 - var0.ll1I11I1Il1IlI11IIIl11l11l.lll11lIl1IlllI11lIlI1IlIlIIIIl(var6)));
      IIII1Illl11I1I1.scale(var8);
      IIII1Illl11I1I1.scale(-1.0F, -1.0F, 1.0F);
      IIII1Illl11I1I1.translate(0.0F, -1.501F, 0.0F);
      if (var2 >= 0) {
         llIll1lI1llIIIlIII1I.II1Il11l111II11IIl(var0.II1IIllII1I111l111I1III, var1, var2, IIII1Illl11I1I1);
      }

      IIII1Illl11I1I1.transformPosition(var3 / 16.0F, var4 / 16.0F, var5 / 16.0F, l1lI1I1IlllIII11III1Il11Il);
      return new Vec3d(l1lI1I1IlllIII11III1Il11Il.x, l1lI1I1IlllIII11III1Il11Il.y, l1lI1I1IlllIII11III1Il11Il.z);
   }

   public static final class II1Il11l111II11IIl {
      private final I1I11lllIlIIII1IlIII1l11l IIllI1Il1lI1;
      private final Vec3d l111ll11llI;
      private final float llIlll11lIlll1Il1111lI1;
      private final float I11I1l1I111llllllll1I1;
      private final float[] lII1llIIII1lI1lI;
      private final int l11l111I1l1Il1llIllI1lI1l11;
      private final float IIlIlIIl1I11I11IIIl111l1I1l;
      private static final int __avt = 23070;

      @Override
      public final int hashCode() {
         return java.util.Objects.hash(this.IIllI1Il1lI1, this.l111ll11llI, this.llIlll11lIlll1Il1111lI1, this.I11I1l1I111llllllll1I1, this.lII1llIIII1lI1lI, this.l11l111I1l1Il1llIllI1lI1l11, this.IIlIlIIl1I11I11IIIl111l1I1l);
      }

      public float Il1II1lIlll11II1111II1() {
         return this.llIlll11lIlll1Il1111lI1;
      }

      private static int __aetherealVaultGate() {
         return 23070;
      }

      private II1Il11l111II11IIl(I1I11lllIlIIII1IlIII1l11l var1, Vec3d var2, float var3, float var4, float[] var5, int var6, float var7) {
         this.IIllI1Il1lI1 = var1;
         this.l111ll11llI = var2;
         this.llIlll11lIlll1Il1111lI1 = var3;
         this.I11I1l1I111llllllll1I1 = var4;
         this.lII1llIIII1lI1lI = var5;
         this.l11l111I1l1Il1llIllI1lI1l11 = var6;
         this.IIlIlIIl1I11I11IIIl111l1I1l = var7;
      }

      public float I1ll1Ill1l1I1() {
         return this.IIlIlIIl1I11I11IIIl111l1I1l;
      }

      public Vec3d I1IlIl111lII1l() {
         return this.l111ll11llI;
      }

      public float lIII11IIl1lIII1l11IIl() {
         return this.I11I1l1I111llllllll1I1;
      }

      @Override
      public final String toString() {
         return "II1Il11l111II11IIl[" + "pet=" + this.IIllI1Il1lI1 + ", " + "at=" + this.l111ll11llI + ", " + "yaw=" + this.llIlll11lIlll1Il1111lI1 + ", " + "headYaw=" + this.I11I1l1I111llllllll1I1 + ", " + "pose=" + this.lII1llIIII1lI1lI + ", " + "light=" + this.l11l111I1l1Il1llIllI1lI1l11 + ", " + "scale=" + this.IIlIlIIl1I11I11IIIl111l1I1l + "]";
      }

      public int IIllIlIl11Il1I1Il11l1I1l111lI1() {
         return this.l11l111I1l1Il1llIllI1lI1l11;
      }

      public I1I11lllIlIIII1IlIII1l11l II1l1ll1l1ll1l11IIII1Ill() {
         return this.IIllI1Il1lI1;
      }

      public float[] II1I1l1I1l11II1lI() {
         return this.lII1llIIII1lI1lI;
      }
   }
}
