package org.zenith;

import baritone.api.BaritoneAPI;
import com.darkmagician6.eventapi.EventManager;
import com.darkmagician6.eventapi.EventTarget;
import java.util.concurrent.ThreadLocalRandom;
import net.minecraft.network.packet.c2s.play.PlayerMoveC2SPacket;
import net.minecraft.util.math.MathHelper;
import net.minecraft.util.math.Vec3d;

public final class IlIl1llIlI11IllI11IIIII11l111I implements Globals {
   private static final float xK = 47.0F;
   private static final float xL = 1.2F;
   private static final long xM = 200L;
   private static float xN;
   private static float xO;
   private static long xP;
   private static float xQ;
   private static float xR;
   private static boolean xS;
   private static float xT;
   private static float xU;
   private static float xV;
   private static float xW;
   private static boolean xX;
   private static float xY;
   private static float xZ;
   private static final int __avt = __aetherealVaultGate();

   public static float II1ll11lIl1l1I1ll1lllI1l(float var0) {
      return MathHelper.lerp(var0, xW, xU);
   }

   public static void IIIl1lIl1I1111llIlI1IIlIlI(Vec3d var0) {
      double var1 = var0.x - GC.player.getX();
      double var3 = var0.z - GC.player.getZ();
      float var5 = (float)Math.toDegrees(Math.atan2(var3, var1)) - 90.0F;
      float var6 = MathHelper.wrapDegrees(var5 - GC.player.getYaw());
      boolean var7 = var6 > -67.5F && var6 < 67.5F;
      boolean var8 = var6 > 112.5F || var6 < -112.5F;
      boolean var9 = var6 < -22.5F && var6 > -157.5F;
      boolean var10 = var6 > 22.5F && var6 < 157.5F;
      GC.options.forwardKey.setPressed(var7);
      GC.options.backKey.setPressed(var8);
      GC.options.leftKey.setPressed(var9);
      GC.options.rightKey.setPressed(var10);
      GC.options.sprintKey.setPressed(var7);
   }

   private static float[] CloudManager(float var0, float var1, float var2, float var3) {
      ThreadLocalRandom var4 = ThreadLocalRandom.current();
      xY = MathHelper.clamp(xY * 0.96F + (float)var4.nextGaussian() * 0.15F, -1.2F, 1.2F);
      xZ = MathHelper.clamp(xZ * 0.96F + (float)var4.nextGaussian() * 0.1F, -0.9F, 0.9F);
      float var5 = MathHelper.wrapDegrees(var2 + xY - var0);
      float var6 = MathHelper.clamp(var3 + xZ, -90.0F, 90.0F) - var1;
      float var7 = (float)Math.sqrt(var5 * var5 + var6 * var6);
      if (var7 < 0.08F) {
         return new float[]{var0, var1};
      }

      float var8 = 0.31F + var4.nextFloat() * 0.28F;
      float var9 = MathHelper.clamp(var7 * var8, Math.min(var7, 1.2F), 47.0F);
      if (var7 < 5.0F && var7 > 1.5F && var4.nextFloat() < 0.1F) {
         var9 = Math.min(var7 * 1.2F, 47.0F);
      }

      float var10 = var9 / var7;
      float var11 = var5 * var10 + (float)var4.nextGaussian() * 0.27F;
      float var12 = var6 * var10 * 0.85F + (float)var4.nextGaussian() * 0.18F;
      return new float[]{var0 + RenderTickEvent(var11), MathHelper.clamp(var1 + RenderTickEvent(var12), -90.0F, 90.0F)};
   }

   public static void llII1lI1I1l(boolean var0) {
      xX = var0;
      if (var0) {
         xP = 0L;
      }
   }

   static {
      EventManager.register(
         new Object() {
            private static final int __avt = 23070;

            private static int __aetherealVaultGate() {
               return 23070;
            }

            @EventTarget
            public void onPacket(PacketEvent var1) {
               if (__avt != 23070) {
                  throw new IllegalStateException();
               }

               if (var1.l1IlIl1lllllllI1l1()
                  && Globals.GC.player != null
                  && var1.lII11l1II11lllI111I1l1I1l1() instanceof PlayerMoveC2SPacket var2
                  && var2.changeLook) {
                  if (System.currentTimeMillis() - IlIl1llIlI11IllI11IIIII11l111I.xP <= 200L) {
                     var2.yaw = IlIl1llIlI11IllI11IIIII11l111I.xN;
                     var2.pitch = IlIl1llIlI11IllI11IIIII11l111I.xO;
                  } else {
                     float var5 = MathHelper.wrapDegrees(var2.yaw - IlIl1llIlI11IllI11IIIII11l111I.xN);
                     float var4 = var2.pitch - IlIl1llIlI11IllI11IIIII11l111I.xO;
                     if (IlIl1llIlI11IllI11IIIII11l111I.Il1IllII1I1I1l11l1ll1l1I111()) {
                        IlIl1llIlI11IllI11IIIII11l111I.xN = var2.yaw;
                        IlIl1llIlI11IllI11IIIII11l111I.xO = var2.pitch;
                     } else if (IlIl1llIlI11IllI11IIIII11l111I.xX && IlIl1llIlI11IllI11IIIII11l111I.xP != 0L) {
                        var2.yaw = IlIl1llIlI11IllI11IIIII11l111I.xN;
                        var2.pitch = IlIl1llIlI11IllI11IIIII11l111I.xO;
                     } else if (!(Math.abs(var5) > 8.0F) && !(Math.abs(var4) > 8.0F)) {
                        IlIl1llIlI11IllI11IIIII11l111I.xN = var2.yaw;
                        IlIl1llIlI11IllI11IIIII11l111I.xO = var2.pitch;
                     } else {
                        IlIl1llIlI11IllI11IIIII11l111I.xN = MathHelper.wrapDegrees(IlIl1llIlI11IllI11IIIII11l111I.xN + MathHelper.clamp(var5, -35.0F, 35.0F));
                        IlIl1llIlI11IllI11IIIII11l111I.xO = MathHelper.clamp(
                           IlIl1llIlI11IllI11IIIII11l111I.xO + MathHelper.clamp(var4, -35.0F, 35.0F), -90.0F, 90.0F
                        );
                        IlIl1llIlI11IllI11IIIII11l111I.I1II1Il1I1ll11Il1I1llI11(var2.yaw, var2.pitch);
                        var2.yaw = IlIl1llIlI11IllI11IIIII11l111I.xN;
                        var2.pitch = IlIl1llIlI11IllI11IIIII11l111I.xO;
                     }

                     IlIl1llIlI11IllI11IIIII11l111I.xQ = var2.yaw;
                     IlIl1llIlI11IllI11IIIII11l111I.xR = var2.pitch;
                     if (!IlIl1llIlI11IllI11IIIII11l111I.xS) {
                        IlIl1llIlI11IllI11IIIII11l111I.xS = true;
                        IlIl1llIlI11IllI11IIIII11l111I.xT = IlIl1llIlI11IllI11IIIII11l111I.xV = IlIl1llIlI11IllI11IIIII11l111I.xQ;
                        IlIl1llIlI11IllI11IIIII11l111I.xU = IlIl1llIlI11IllI11IIIII11l111I.xW = IlIl1llIlI11IllI11IIIII11l111I.xR;
                     }
                  }
               }
            }

            @EventTarget
            public void onPlayerTick(PlayerTickEvent var1) {
               if (__avt == 23070) {
                  if (Globals.GC.player != null) {
                     boolean var2 = System.currentTimeMillis() - IlIl1llIlI11IllI11IIIII11l111I.xP <= 200L;
                     float var3 = var2
                        ? IlIl1llIlI11IllI11IIIII11l111I.xN
                        : (IlIl1llIlI11IllI11IIIII11l111I.xS ? IlIl1llIlI11IllI11IIIII11l111I.xQ : Globals.GC.player.getYaw());
                     float var4 = var2
                        ? IlIl1llIlI11IllI11IIIII11l111I.xO
                        : (IlIl1llIlI11IllI11IIIII11l111I.xS ? IlIl1llIlI11IllI11IIIII11l111I.xR : Globals.GC.player.getPitch());
                     IlIl1llIlI11IllI11IIIII11l111I.xV = IlIl1llIlI11IllI11IIIII11l111I.xT;
                     IlIl1llIlI11IllI11IIIII11l111I.xW = IlIl1llIlI11IllI11IIIII11l111I.xU;
                     float var5 = MathHelper.wrapDegrees(var3 - IlIl1llIlI11IllI11IIIII11l111I.xT);
                     float var6 = var4 - IlIl1llIlI11IllI11IIIII11l111I.xU;
                     IlIl1llIlI11IllI11IIIII11l111I.xT = IlIl1llIlI11IllI11IIIII11l111I.xT + MathHelper.clamp(var5 * 0.45F, -40.0F, 40.0F);
                     IlIl1llIlI11IllI11IIIII11l111I.xU = MathHelper.clamp(
                        IlIl1llIlI11IllI11IIIII11l111I.xU + MathHelper.clamp(var6 * 0.45F, -40.0F, 40.0F), -90.0F, 90.0F
                     );
                  }
               } else {
                  throw new IllegalStateException();
               }
            }
         }
      );
   }

   private static float RenderTickEvent(float var0) {
      double var1 = (Double)GC.options.getMouseSensitivity().getValue() * 0.6 + 0.2;
      double var3 = var1 * var1 * var1 * 1.2;
      return var3 <= 0.0 ? var0 : (float)(Math.round(var0 / var3) * var3);
   }

   public static void Il1II11Ill1Il11l1llIl11lIIIIl(float var0, float var1) {
      long var2 = System.currentTimeMillis();
      if (xP == 0L || !xX && var2 - xP > 400L) {
         xN = GC.player.getYaw();
         xO = GC.player.getPitch();
      }

      xN = MathHelper.wrapDegrees(xN);
      xP = var2;
      float[] var4 = CloudManager(xN, xO, var0, var1);
      xN = var4[0];
      xO = var4[1];
   }

   private static void I1II1Il1I1ll11Il1I1llI11(float var0, float var1) {
      float var2 = MathHelper.wrapDegrees(var0 - xN);
      if (Math.abs(var2) > 30.0F) {
         xN = MathHelper.wrapDegrees(var0 - Math.copySign(30.0F, var2));
      }

      float var3 = var1 - xO;
      if (Math.abs(var3) > 30.0F) {
         xO = MathHelper.clamp(var1 - Math.copySign(30.0F, var3), -90.0F, 90.0F);
      }
   }

   public static void IlII1lII1lIIIll(Vec3d var0) {
      float[] var1 = lllI1IIllI1II1(var0);
      float[] var2 = CloudManager(MathHelper.wrapDegrees(GC.player.getYaw()), GC.player.getPitch(), var1[0], var1[1]);
      GC.player.setYaw(var2[0]);
      GC.player.setPitch(var2[1]);
      xN = var2[0];
      xO = var2[1];
      xP = System.currentTimeMillis();
   }

   public static boolean l1I1IlllIlI(Vec3d var0, float var1) {
      if (__avt == 23070) {
         float[] var2 = lllI1IIllI1II1(var0);
         float var3 = MathHelper.wrapDegrees(var2[0] - xN);
         float var4 = var2[1] - xO;
         return Math.sqrt(var3 * var3 + var4 * var4) <= var1;
      } else {
         throw new IllegalStateException();
      }
   }

   public static void I1Il11IlI(Vec3d var0) {
      if (__avt == 23070) {
         float[] var1 = lllI1IIllI1II1(var0);
         Il1II11Ill1Il11l1llIl11lIIIIl(var1[0], var1[1]);
      } else {
         throw new IllegalStateException();
      }
   }

   private static int __aetherealVaultGate() {
      return 23070;
   }

   private IlIl1llIlI11IllI11IIIII11l111I() {
   }

   public static boolean lI1IIIlI1I1IIIl11lll1111lll11() {
      return xS && GC.player != null;
   }

   public static float[] lllI1IIllI1II1(Vec3d var0) {
      Vec3d var1 = GC.player.getEyePos();
      double var2 = var0.x - var1.x;
      double var4 = var0.y - var1.y;
      double var6 = var0.z - var1.z;
      double var8 = Math.sqrt(var2 * var2 + var6 * var6);
      return new float[]{(float)Math.toDegrees(Math.atan2(var6, var2)) - 90.0F, (float)(-Math.toDegrees(Math.atan2(var4, var8)))};
   }

   public static void IllII11lII1I1ll1ll1l1II1Ill() {
      GC.options.forwardKey.setPressed(false);
      GC.options.backKey.setPressed(false);
      GC.options.leftKey.setPressed(false);
      GC.options.rightKey.setPressed(false);
      GC.options.sprintKey.setPressed(false);
   }

   public static float lll11lIl1IlllI11lIlI1IlIlIIIIl(float var0) {
      return xV + MathHelper.wrapDegrees(xT - xV) * var0;
   }

   private static boolean Il1IllII1I1I1l11l1ll1l1I111() {
      try {
         return BaritoneAPI.getProvider() != null && BaritoneAPI.getProvider().getPrimaryBaritone().getPathingBehavior().isPathing();
      } catch (Throwable var1) {
         return false;
      }
   }
}
