package org.zenith;

import net.minecraft.client.render.fog.FogData;
import org.joml.Vector4f;

public final class l1IllIl1l1llIlI11I11Il1l1l1lI1 {
   private static final Vector4f MQ = new Vector4f();
   private static float MR = Float.MAX_VALUE;
   private static float MS = Float.MAX_VALUE;
   private static float MT = Float.MAX_VALUE;
   private static float MU = Float.MAX_VALUE;
   private static final int __avt = __aetherealVaultGate();

   private static int __aetherealVaultGate() {
      return 23070;
   }

   public static float lI1l1IIIllIIlll1I1I111II1l() {
      return MS;
   }

   public static Vector4f II11lIl1111I1() {
      if (__avt == 23070) {
         return MQ;
      } else {
         throw new IllegalStateException();
      }
   }

   public static float lI1l1lIl1lIlII11IIlllII() {
      return MT;
   }

   public static float IlIl1lIIllII1l111I() {
      return MR;
   }

   private l1IllIl1l1llIlI11I11Il1l1l1lI1() {
   }

   public static void II1Il11l111II11IIl(Vector4f var0, FogData var1) {
      if (__avt == 23070) {
         MQ.set(var0);
         MR = var1.environmentalStart;
         MS = var1.environmentalEnd;
         MT = var1.renderDistanceStart;
         MU = var1.renderDistanceEnd;
      } else {
         throw new IllegalStateException();
      }
   }

   public static float lIInI1() {
      return 0.0F;
   }

   public static float Il1IIIlll1IIl1l1I11Ill11lI() {
      return MU;
   }
}
