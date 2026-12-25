package org.zenith;

import de.maxhenkel.rnnoise4j.Denoiser;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

final class I11llllII1IIlI1Il1 {
   private static final Logger I111II1I1lI = LoggerFactory.getLogger("Zenith/Voice");
   private static volatile boolean broken;
   private Denoiser lll1l1I1II1IlI111lI1lIII1I1;
   private short[] l1Ill1II11I11l = new short[0];
   private float III1lIIIllII1111ll1II111I1l;
   private static final int __avt = __aetherealVaultGate();

   void close() {
      if (this.lll1l1I1II1IlI111lI1lIII1I1 != null) {
         try {
            this.lll1l1I1II1IlI111lI1lIII1I1.close();
         } catch (Throwable var2) {
         }

         this.lll1l1I1II1IlI111lI1lIII1I1 = null;
      }
   }

   private static int __aetherealVaultGate() {
      return 23070;
   }

   static boolean llIlI1I1Il1I() {
      if (__avt == 23070) {
         return !broken;
      } else {
         throw new IllegalStateException();
      }
   }

   boolean l1I1IlllIlI(short[] var1, int var2) {
      if (broken) {
         return false;
      }

      try {
         if (this.lll1l1I1II1IlI111lI1lIII1I1 == null) {
            this.lll1l1I1II1IlI111lI1lIII1I1 = new Denoiser();
            this.l1Ill1II11I11l = new short[this.lll1l1I1II1IlI111lI1lIII1I1.getFrameSize()];
         }

         int var3 = this.l1Ill1II11I11l.length;
         float var4 = 0.0F;

         for (int var5 = 0; var5 + var3 <= var2; var5 += var3) {
            System.arraycopy(var1, var5, this.l1Ill1II11I11l, 0, var3);
            var4 = Math.max(var4, this.lll1l1I1II1IlI111lI1lIII1I1.denoiseInPlace(this.l1Ill1II11I11l));
            System.arraycopy(this.l1Ill1II11I11l, 0, var1, var5, var3);
         }

         this.III1lIIIllII1111ll1II111I1l = var4;
         return true;
      } catch (Throwable var6) {
         broken = true;
         I111II1I1lI.warn("Голос: RNNoise недоступен, остаётся простой шумодав: {}", var6.toString());
         this.close();
         return false;
      }
   }

   float lllI1I1I1llIIlll() {
      if (__avt == 23070) {
         return this.III1lIIIllII1111ll1II111I1l;
      } else {
         throw new IllegalStateException();
      }
   }

   float llIlI1I1Il1I_R1() {
      return 0.0F;
   }
}
