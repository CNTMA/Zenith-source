package org.zenith;

import org.zenith.client.modules.impl.render.WorldWeather;

public final class llIII1ll1IlllllIlI {
   private static final int __avt = 23070;

   private static void II1Il11l111II11IIl(llIII1ll1IlllllIlI.l1I1IlllIlI var0, String var1, float[] var2) {
      if (__avt == 23070) {
         var0.l1lll11l1l(var1, var2[0], var2[1], var2[2]);
      } else {
         throw new IllegalStateException();
      }
   }

   private static int __aetherealVaultGate() {
      return 23070;
   }

   public static void II1Il11l111II11IIl(
      llIII1ll1IlllllIlI.l1I1IlllIlI var0,
      l1111IIIII1l var1,
      float var2,
      float var3,
      float var4,
      double var5,
      double var7,
      double var9,
      float var11,
      float var12,
      float var13,
      float var14
   ) {
      if (__avt == 23070) {
         var0.I1lIIII1III1lIlIl1l("Intensity", var2);
         var0.I1lIIII1III1lIlIl1l("time", var4);
         var0.l1lll11l1l("CameraPosition", (float)var5, (float)var7, (float)var9);
         var0.I1lIIII1III1lIlIl1l("SkyPitch", var11);
         var0.I1lIIII1III1lIlIl1l("SkyYaw", var12);
         var0.I1lIIII1III1lIlIl1l("TanHalfFov", var13);
         var0.I1lIIII1III1lIlIl1l("Aspect", var14);
         II1Il11l111II11IIl(var0, "SkyZenith", var1.aiG);
         II1Il11l111II11IIl(var0, "SkyHorizon", var1.aiH);
         II1Il11l111II11IIl(var0, "SkyNadir", var1.aiI);
         II1Il11l111II11IIl(var0, "SunDir", var1.aiJ);
         II1Il11l111II11IIl(var0, "SunColor", var1.aiK);
         var0.I1lIIII1III1lIlIl1l("SunSize", var1.aiN);
         var0.I1lIIII1III1lIlIl1l("SunGlare", var1.aiO);
         var0.I1lIIII1III1lIlIl1l("CloudCover", var1.aiP);
         var0.I1lIIII1III1lIlIl1l("CloudDark", var1.aiQ);
         var0.I1lIIII1III1lIlIl1l("CloudSpeed", var1.aiR);
         var0.I1lIIII1III1lIlIl1l("CloudScale", var1.aiS);
         II1Il11l111II11IIl(var0, "CloudLit", var1.aiT);
         II1Il11l111II11IIl(var0, "CloudShadow", var1.aiU);
         var0.I1lIIII1III1lIlIl1l("StarAmount", var1.aiV);
         var0.I1lIIII1III1lIlIl1l("BandAmount", var1.aiW);
         var0.I1lIIII1III1lIlIl1l("AuroraAmount", var1.aiX);
         var0.I1lIIII1III1lIlIl1l("MeteorAmount", var1.aiY);
         var0.I1lIIII1III1lIlIl1l("HazeAmount", var1.aiZ);
         II1Il11l111II11IIl(var0, "HazeColor", var1.ajb);
         II1Il11l111II11IIl(var0, "GlowDir", var1.aiL);
         var0.I1lIIII1III1lIlIl1l("GlowFocus", var1.aiM);
         var0.I1lIIII1III1lIlIl1l("FrostAmount", var1.ajz ? Math.clamp(var1.ajt, 0.0F, 1.0F) * Math.clamp(var2, 0.0F, 1.0F) * 0.55F : 0.0F);
         var0.I1lIIII1III1lIlIl1l("Flash", var3);
         II1Il11l111II11IIl(var0, "FlashColor", var1.ajc);
         var0.I1lIIII1III1lIlIl1l("CirrusAmount", var1.aja * Math.clamp(var2, 0.0F, 1.0F));
         var0.I1lIIII1III1lIlIl1l("RainbowAmount", WorldWeather.mY.I11llllll11I111IlI111Ill11I() * Math.clamp(var2, 0.0F, 1.0F));
      } else {
         throw new IllegalStateException();
      }
   }

   private llIII1ll1IlllllIlI() {
   }

   public static final class II1Il11l111II11IIl implements llIII1ll1IlllllIlI.l1I1IlllIlI {
      private final llllIIl1IIlIl11l1I.l1I1IlllIlI alH;
      private static final int __avt = 23070;

      public llllIIl1IIlIl11l1I.l1I1IlllIlI l1l11ll1lI1III1IIllI1IIII() {
         return this.alH;
      }

      private static void l1lll11l1l(llllIIl1IIlIl11l1I.l1I1IlllIlI var0) {
      }

      @Override
      public void I1lIIII1III1lIlIl1l(String var1, float var2) {
         if (__avt == 23070) {
            this.alH.l1IIl11lI(var1, var2);
         } else {
            throw new IllegalStateException();
         }
      }

      private static int __aetherealVaultGate() {
         return 23070;
      }

      @Override
      public void l1lll11l1l(String var1, float var2, float var3, float var4) {
         if (__avt == 23070) {
            this.alH.IllI1l1l1(var1, var2, var3, var4);
         } else {
            throw new IllegalStateException();
         }
      }

      public II1Il11l111II11IIl(llllIIl1IIlIl11l1I.l1I1IlllIlI var1) {
         this.alH = var1;
      }
   }

   public interface l1I1IlllIlI {
      void I1lIIII1III1lIlIl1l(String var1, float var2);

      void l1lll11l1l(String var1, float var2, float var3, float var4);
   }
}
