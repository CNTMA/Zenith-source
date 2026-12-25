package org.zenith;

import com.llamalad7.mixinextras.injector.wrapoperation.Operation;
import net.minecraft.block.entity.BlockEntity;
import net.minecraft.client.render.block.entity.state.MobSpawnerBlockEntityRenderState;
import net.minecraft.client.render.entity.EntityRenderManager;
import net.minecraft.client.render.entity.state.EntityRenderState;
import net.minecraft.entity.Entity;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.MathHelper;
import net.minecraft.util.math.Vec3d;

public final class lllI1l1111l1IlIIl1I1lI {
   private static final int __avt = 23070;

   private lllI1l1111l1IlIIl1I1lI() {
   }

   private static int __aetherealVaultGate() {
      return 23070;
   }

   public static void II1Il11l111II11IIl() {
   }

   public static void II1Il11l111II11IIl(
      BlockEntity var0,
      Vec3d var1,
      MobSpawnerBlockEntityRenderState var2,
      float var3,
      Entity var4,
      EntityRenderManager var5,
      double var6,
      double var8,
      Operation<Void> var10
   ) {
      if (__avt == 23070) {
         if (var4 != null && I11IlIIlI11l111lIIlIl1lIl.Io && var1 != null) {
            BlockPos var11 = var0.getPos();
            double var12 = var11.getX() + 0.5 - var1.x;
            double var14 = var11.getY() + 0.5 - var1.y;
            double var16 = var11.getZ() + 0.5 - var1.z;
            if (var12 * var12 + var14 * var14 + var16 * var16 > I11IlIIlI11l111lIIlIl1lIl.IC) {
               var2.displayEntityRenderState = null;
               return;
            }
         }

         if (var4 != null && I11IlIIlI11l111lIIlIl1lIl.Ip) {
            Ill1IIlll1IIl1III1l1I11I1.II1Il11l111II11IIl var18 = Ill1IIlll1IIl1III1l1I11I1.IllI1l1l1(var0);
            long var19 = Ill1IIlll1IIl1III1l1I11I1.Hz;
            EntityRenderState var20 = var18.HM;
            if (var20 != null && var18.HK == var19 && var18.HL == var4) {
               var2.displayEntityRenderState = var20;
               var20.light = var2.lightmapCoordinates;
               var2.displayEntityRotation = (float)MathHelper.lerp(var3, var6, var8) * 10.0F;
               float var15 = 0.53125F;
               float var21 = Math.max(var4.getWidth(), var4.getHeight());
               if (var21 > 1.0) {
                  var15 /= var21;
               }

               var2.displayEntityScale = var15;
            } else {
               var10.call(new Object[]{var2, var3, var4, var5, var6, var8});
               var18.HM = var2.displayEntityRenderState;
               var18.HL = var4;
               var18.HK = var19;
            }
         } else {
            var10.call(new Object[]{var2, var3, var4, var5, var6, var8});
         }
      } else {
         throw new IllegalStateException();
      }
   }
}
