package org.zenith;

import net.minecraft.block.enums.CameraSubmersionType;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.gl.PostEffectProcessor;
import net.minecraft.client.gl.PostEffectProcessor.FramebufferSet;
import net.minecraft.client.render.Camera;
import net.minecraft.client.render.DefaultFramebufferSet;
import net.minecraft.client.render.FrameGraphBuilder;
import net.minecraft.util.Identifier;
import net.minecraft.util.math.Vec3d;
import org.zenith.client.modules.impl.render.WorldWeather;

public final class l1lIII1l1I {
   private static final Identifier aha = Identifier.of("zenith", "weather_blizzard");
   private static final llllIIl1IIlIl11l1I.l1I1IlllIlI ahb = new llllIIl1IIlIl11l1I.l1I1IlllIlI();
   private static final float ahc = 0.05F;
   private static final double ahd = 2048.0;
   private static final double ahe = 28.0;
   private static final float ahf = 1.35F;
   private static final float ahg = 0.02F;
   private static final float ahh = 70.0F;
   private static final double ahi = 0.92;
   private static final double ahj = 0.8;
   private static final double ahk = 0.35;
   private static double ahl;
   private static double ahm;
   private static double ahn;
   private static double aho;
   private static double ahp;
   private static double ahq;
   private static double ahr = Double.NaN;
   private static final int __avt = __aetherealVaultGate();

   private static float smoothstep(float var0, float var1, float var2) {
      float var3 = Math.clamp((var2 - var0) / (var1 - var0), 0.0F, 1.0F);
      return var3 * var3 * (3.0F - 2.0F * var3);
   }

   private l1lIII1l1I() {
   }

   public static void II1Il11l111II11IIl(FrameGraphBuilder var0, int var1, int var2, FramebufferSet var3, Camera var4) {
      if (__avt == 23070) {
         WorldWeather var5 = WorldWeather.mY;
         float var6 = var5.IIII1II11lIIIII11IIIlll1Il1I11();
         double var7 = var5.IlIlI1111lI1IIl1lIll1l1II1Ill1();
         if (var6 <= 0.005F) {
            ahr = Double.NaN;
         } else if (var4.getSubmersionType() == CameraSubmersionType.NONE) {
            MinecraftClient var9 = MinecraftClient.getInstance();
            lI1I11Ill1l.I1111lII1l1III1l();
            lI1I11Ill1l.l1I1IlllIlI(var5.lllIIlIllIl1I11l1IIlI());
            PostEffectProcessor var10 = var9.getShaderLoader().loadPostEffect(aha, DefaultFramebufferSet.MAIN_ONLY);
            if (var10 != null && llllIIl1IIlIl11l1I.II1Il11l111II11IIl(var10)) {
               l1111IIIII1l var11 = var5.IlllIl11I1lI1I111();
               double var12 = var11.ajp;
               double var14 = var11.ajq;
               double var16 = Math.hypot(var12, var14);
               double var18 = var16 > 1.0E-4 ? var12 / var16 : 1.0;
               double var20 = var16 > 1.0E-4 ? var14 / var16 : 0.0;
               double var22 = IlI1IllI111lllllIIlllIll.I1lllII11Il(var7);
               double var24 = var16 * 28.0 * var22;
               double var26 = Double.isNaN(ahr) ? 0.0 : Math.clamp(var7 - ahr, 0.0, 0.25);
               ahr = var7;
               ahl = II1Il11l111II11IIl(ahl + var24 * var26);
               ahm = II1Il11l111II11IIl(ahm + var24 * 0.92 * var26);
               ahn = II1Il11l111II11IIl(ahn + var24 * 0.8 * var26);
               aho = II1Il11l111II11IIl(aho + 1.35F * var26);
               ahp = II1Il11l111II11IIl(ahp + 0.35 * var26);
               ahq = II1Il11l111II11IIl(ahq + 0.175 * var26);
               Vec3d var28 = var4.getCameraPos();
               double var29 = var28.x * var18 + var28.z * var20;
               double var31 = var28.z * var18 - var28.x * var20;
               float var33 = var1 / Math.max(var2, 1.0F);
               float var34 = lII1lllIlllIllII.lIllII1llIlIIlll();
               float var35 = (float)Math.toRadians(var4.getPitch());
               float var36 = (float)(Math.PI - Math.toRadians(var4.getYaw()));
               float var37 = var5.l11lllIlII1Il1lIll1l1l1Il1lI1();
               float var38 = l1lII1IIl1lllll1II11l11IIl.I1lIlIIIII11IllIl(var11.aje) * (1.0F + var37 * 0.9F * var11.ajc[0]);
               float var39 = l1lII1IIl1lllll1II11l11IIl.I1IIl1lllI1111I1ll(var11.aje) * (1.0F + var37 * 0.9F * var11.ajc[1]);
               float var40 = l1lII1IIl1lllll1II11l11IIl.l1II1lIIlII(var11.aje) * (1.0F + var37 * 0.9F * var11.ajc[2]);
               float var41 = smoothstep(-0.06F, 0.1F, var11.aiJ[1]);
               float var42 = Math.clamp(var11.aiO, 0.0F, 1.0F) * (1.0F - var11.aiP * 0.8F) * var41 * (1.0F - 0.88F * Math.clamp(var11.ajE, 0.0F, 1.0F)) * 0.6F;
               float var43 = var38 * 0.93F + var11.aiK[0] * var42 * 0.12F;
               float var44 = var39 * 0.93F + var11.aiK[1] * var42 * 0.12F;
               float var45 = var40 * 0.93F + var11.aiK[2] * var42 * 0.12F;
               double var46 = Math.floor(var28.x);
               double var48 = Math.floor(var28.z);
               float var50 = (float)Math.clamp((var22 - 0.26) / 0.92, 0.0, 1.0);
               float var51 = Math.clamp(var11.ajn / Math.max(l1111IIIII1l.ajJ.ajn, 0.001F), 0.0F, 2.5F);
               llllIIl1IIlIl11l1I.l1I1IlllIlI var52 = ahb;
               var52.l1IIl11lI("NearPlane", 0.05F)
                  .l1IIl11lI("FarPlane", var9.gameRenderer.getFarPlaneDistance())
                  .l1IIl11lI("TanHalfFov", var34)
                  .l1IIl11lI("Aspect", var33)
                  .l1IIl11lI("SkyPitch", var35)
                  .l1IIl11lI("SkyYaw", var36)
                  .l1IIl11lI("Amount", var6)
                  .l1IIl11lI("Time", (float)(var7 % 3600.0))
                  .l1I1IlllIlI("CameraPosition", 0.0F, (float)var28.y, 0.0F, 0.0F)
                  .l1I1IlllIlI(
                     "CoverInfo",
                     (float)(lI1I11Ill1l.originX() - var46),
                     (float)(lI1I11Ill1l.originZ() - var48),
                     lI1I11Ill1l.IlI1II1III1I(),
                     lI1I11Ill1l.llllll1I1II1ll11I11l1l() ? 1.0F : 0.0F
                  )
                  .l1I1IlllIlI("CoverCam", (float)(var28.x - var46), (float)(var28.z - var48), 0.0F, 0.0F)
                  .l1I1IlllIlI("FlowAxis", (float)var18, (float)var20, (float)var24, var50)
                  .l1I1IlllIlI(
                     "FlakeOrigin", (float)II1Il11l111II11IIl(var29 - ahl), (float)II1Il11l111II11IIl(var28.y + aho), (float)II1Il11l111II11IIl(var31), 0.0F
                  )
                  .l1I1IlllIlI(
                     "VeilOrigin",
                     (float)II1Il11l111II11IIl(var29 - ahm),
                     (float)II1Il11l111II11IIl(var28.y - ahp),
                     (float)II1Il11l111II11IIl(var31 + ahq),
                     0.0F
                  )
                  .l1I1IlllIlI(
                     "DriftOrigin", (float)II1Il11l111II11IIl(var29 - ahn), (float)II1Il11l111II11IIl(var28.y), (float)II1Il11l111II11IIl(var31), 0.0F
                  )
                  .l1I1IlllIlI("LightColor", var38, var39, var40, 0.0F)
                  .l1I1IlllIlI("FlakeColor", var43, var44, var45, 0.0F)
                  .l1I1IlllIlI("SunDir", var11.aiJ[0], var11.aiJ[1], var11.aiJ[2], var42)
                  .l1I1IlllIlI("SunColor", var11.aiK[0], var11.aiK[1], var11.aiK[2], 0.0F)
                  .l1IIl11lI("Visibility", 70.0F)
                  .l1IIl11lI("GroundBase", var5.CosmeticsAssets(var28.y))
                  .l1IIl11lI("FallSpeed", 1.35F)
                  .l1IIl11lI("Shutter", 0.02F)
                  .l1IIl11lI("FlakeDensity", var51);
               llllIIl1IIlIl11l1I.II1Il11l111II11IIl(var10, aha, var52);
               var10.render(var0, var1, var2, var3);
            }
         }
      } else {
         throw new IllegalStateException();
      }
   }

   private static double II1Il11l111II11IIl(double var0) {
      if (__avt == 23070) {
         return var0 - Math.floor(var0 / 2048.0) * 2048.0;
      } else {
         throw new IllegalStateException();
      }
   }

   private static int __aetherealVaultGate() {
      return 23070;
   }
}
