package org.zenith;

import org.zenith.client.modules.impl.render.WorldVisuals;
import org.zenith.client.modules.impl.render.WorldWeather;

public final class IIIlI1I1111l1I1IIll {
   private static final float[] ami = new float[]{1.0F, 1.0F, 1.0F, 1.0F};
   private static final float[] amj = new float[]{1.0F, 1.0F, 1.0F, 1.0F};
   private static float amk = 1.0F;
   private static boolean aml;
   private static final float[] amm = new float[]{1.0F, 1.0F, 1.0F, 1.0F};
   private static float amn = 1.0F;
   private static boolean amo;
   private static final int __avt = __aetherealVaultGate();

   public static void beginFrame() {
      if (__avt == 23070) {
         WorldVisuals var0 = WorldVisuals.mP;
         WorldWeather var1 = WorldWeather.mY;
         var1.lIIll1llIll11I11Il(amj);
         amj[3] = amj[3] * var0.l1l1l1111lll();
         amk = var0.IlI1l11lIIll1I() * var1.IlI1l11lIIll1I();
         aml = true;
      } else {
         throw new IllegalStateException();
      }
   }

   public static void lIIl11l111lIIl1ll(float var0, float var1, float var2, float var3, float var4) {
      amn = var0;
      amm[0] = var1;
      amm[1] = var2;
      amm[2] = var3;
      amm[3] = var4;
      amo = true;
   }

   public static void ll1I1I11IIl11I1lI1lll111II1I() {
      amo = false;
   }

   private static int __aetherealVaultGate() {
      return 23070;
   }

   public static float IlI1l11lIIll1I() {
      if (amo) {
         return amn;
      } else {
         return aml ? amk : 1.0F;
      }
   }

   private IIIlI1I1111l1I1IIll() {
   }

   public static void endFrame() {
      if (__avt == 23070) {
         aml = false;
      } else {
         throw new IllegalStateException();
      }
   }

   public static float[] Ill1Il1111() {
      if (amo) {
         return amm;
      } else {
         return aml ? amj : ami;
      }
   }
}
