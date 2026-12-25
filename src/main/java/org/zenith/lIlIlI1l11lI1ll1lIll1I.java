package org.zenith;

import texture2.unimi.dsi.fastutil.longs.Long2ObjectOpenHashMap;
import java.lang.ref.WeakReference;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.world.ClientWorld;
import net.minecraft.fluid.FluidState;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.Vec3d;
import org.zenith.client.modules.impl.combat.RotationRecorder;

public final class lIlIlI1l11lI1ll1lIll1I {
   private static final Long2ObjectOpenHashMap<FluidState> IG = new Long2ObjectOpenHashMap();
   private static long IH = Long.MIN_VALUE;
   private static WeakReference<ClientWorld> II = new WeakReference<>(null);
   private static final int __avt = __aetherealVaultGate();

   public static double SkullItemFilter(double var0, double var2, double var4) {
      if (__avt == 23070) {
         MinecraftClient var6 = MinecraftClient.getInstance();
         if (var6.gameRenderer == null) {
            return 0.0;
         }

         Vec3d var7 = var6.gameRenderer.getCamera().getCameraPos();
         if (var7 == null) {
            return 0.0;
         }

         double var8 = var0 - var7.x;
         double var10 = var2 - var7.y;
         double var12 = var4 - var7.z;
         return var8 * var8 + var10 * var10 + var12 * var12;
      } else {
         throw new IllegalStateException();
      }
   }

   private lIlIlI1l11lI1ll1lIll1I() {
   }

   private static int __aetherealVaultGate() {
      return 23070;
   }

   public static FluidState l1lll11l1l(ClientWorld var0, BlockPos var1) {
      long var2 = var0.getTime();
      ClientWorld var4 = II.get();
      if (var2 == IH && var4 == var0) {
         return (FluidState)IG.get(var1.asLong());
      }

      IG.clear();
      IH = var2;
      if (var4 != var0) {
         II = new WeakReference<>(var0);
      }

      return null;
   }

   public static void II1Il11l111II11IIl(BlockPos var0, FluidState var1) {
      IG.put(var0.asLong(), var1);
   }

   public final void l1cl11ac(
      RotationRecorder.CaptchaLogger var1,
      RotationRecorder.l1I1lI1I11 var2,
      RotationRecorder.SkullItemFilter var3,
      RotationRecorder.CloudAvatarApi var4,
      RotationRecorder.l11II1IIl1IIlIll1IIl var5,
      RotationRecorder.l1I1IIl111Il1l1l var6,
      RotationRecorder.IIl1IlII1III1IIl1IIl var7,
      RotationRecorder.lIIl11l111lIIl1ll var8
   ) {
   }

   public static boolean II1Il11l111II11IIl(Object var0, double var1) {
      if (__avt == 23070) {
         double var3 = I11IlIIlI11l111lIIlIl1lIl.IB;
         if (var1 < var3) {
            return true;
         }

         int var5 = System.identityHashCode(var0) * -1640531527 >>> 28;
         return var1 < var3 * 4.0 ? (var5 & 1) == 0 : (var5 & 3) == 0;
      } else {
         throw new IllegalStateException();
      }
   }
}
