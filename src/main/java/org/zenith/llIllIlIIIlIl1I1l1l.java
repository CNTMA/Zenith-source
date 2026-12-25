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
import org.joml.Vector4f;
import org.zenith.client.modules.impl.render.WorldWeather;

public final class llIllIlIIIlIl1I1l1l {
   private static final Identifier aiw = Identifier.of("zenith", "weather_gloss");
   private static final float aix = 0.05F;
   private static final llllIIl1IIlIl11l1I.l1I1IlllIlI aiy = new llllIIl1IIlIl11l1I.l1I1IlllIlI();
   private static final llIII1ll1IlllllIlI.II1Il11l111II11IIl aiz = new llIII1ll1IlllllIlI.II1Il11l111II11IIl(aiy);
   private static boolean aiA;
   private static final int __avt = __aetherealVaultGate();

   private static void II1Il11l111II11IIl(llllIIl1IIlIl11l1I.l1I1IlllIlI var0, String var1, int var2) {
      II1Il11l111II11IIl(
         var0,
         var1,
         l1lII1IIl1lllll1II11l11IIl.I1lIlIIIII11IllIl(var2),
         l1lII1IIl1lllll1II11l11IIl.I1IIl1lllI1111I1ll(var2),
         l1lII1IIl1lllll1II11l11IIl.l1II1lIIlII(var2)
      );
   }

   private static void II1Il11l111II11IIl(llllIIl1IIlIl11l1I.l1I1IlllIlI var0, String var1, float var2, float var3, float var4) {
      var0.IllI1l1l1(var1, var2, var3, var4);
   }

   private static int __aetherealVaultGate() {
      return 23070;
   }

   public static boolean l1I1IlllIlI(FrameGraphBuilder var0, int var1, int var2, FramebufferSet var3, Camera var4) {
      if (__avt == 23070) {
         aiA = false;
         WorldWeather var5 = WorldWeather.mY;
         if (!var5.II1I1II1l11lIlIIllIll1ll()) {
            return false;
         }

         if (var4.getSubmersionType() != CameraSubmersionType.NONE) {
            return false;
         }

         l1111IIIII1l var6 = var5.IlllIl11I1lI1I111();
         float var7 = var5.Il11ll1I11l1llIII1l1IlIll1();
         float var8 = var7 * var6.ajt;
         if (var8 <= 0.005F) {
            return false;
         }

         MinecraftClient var9 = MinecraftClient.getInstance();
         ll1l1l1I1I.I1111lII1l1III1l();
         lI1I11Ill1l.I1111lII1l1III1l();
         lI1I11Ill1l.l1I1IlllIlI(var5.lllIIlIllIl1I11l1IIlI());
         PostEffectProcessor var10 = var9.getShaderLoader().loadPostEffect(aiw, DefaultFramebufferSet.MAIN_ONLY);
         if (var10 != null && llllIIl1IIlIl11l1I.II1Il11l111II11IIl(var10)) {
            float var11 = var1 / Math.max(var2, 1.0F);
            float var12 = lII1lllIlllIllII.lIllII1llIlIIlll();
            float var13 = (float)Math.toRadians(var4.getPitch());
            float var14 = (float)(Math.PI - Math.toRadians(var4.getYaw()));
            float var15 = var9.gameRenderer.getFarPlaneDistance();
            float var16 = var5.IIl111l1IIl11I1IIII11(var15);
            float var17 = var6.ajz ? Math.min(var15, Math.max(var16 * 1.6F, 192.0F)) : Math.clamp(var16 * 1.1F, 24.0F, Math.min(96.0F, var15));
            Vec3d var18 = var4.getCameraPos();
            llllIIl1IIlIl11l1I.l1I1IlllIlI var19 = aiy;
            float var20 = var5.l11lllIlII1Il1lIll1l1l1Il1lI1();
            llIII1ll1IlllllIlI.II1Il11l111II11IIl(
               aiz, var6, var5.l1II1lII1III1lII(), var20, var5.ll11IIII11lI1Il1llllI1lI(), var18.x, var18.y, var18.z, var13, var14, var12, var11
            );
            II1Il11l111II11IIl(var19, "NearPlane", 0.05F);
            II1Il11l111II11IIl(var19, "FarPlane", var15);
            II1Il11l111II11IIl(var19, "WetAmount", var8);
            II1Il11l111II11IIl(var19, "DarkAmount", l1lII1IIl1lllll1II11l11IIl.lIlI1I111IIlI11I1I1l(var6.aju));
            II1Il11l111II11IIl(var19, "WetTint", var6.ajv);
            II1Il11l111II11IIl(var19, "ReflectAmount", var6.ajw);
            II1Il11l111II11IIl(var19, "PuddleAmount", var6.ajy);
            II1Il11l111II11IIl(var19, "GlintAmount", var6.ajx);
            II1Il11l111II11IIl(var19, "Frost", var6.ajz ? 1.0F : 0.0F);
            II1Il11l111II11IIl(var19, "TerrainValid", l1l11l1llIIllIIII1lIl.lllIlI1lIllIIIlIIl11ll() ? 1.0F : 0.0F);
            II1Il11l111II11IIl(var19, "MistAmount", var6.ajC * var5.l1II1lII1III1lII());
            II1Il11l111II11IIl(var19, "MistTint", var6.ajD);
            II1Il11l111II11IIl(var19, "MistBase", var5.CosmeticsAssets(var18.y));
            II1Il11l111II11IIl(var19, "MistHeight", 3.2F);
            II1Il11l111II11IIl(var19, "MistWind", var6.ajp, var6.ajq);
            float var21 = 0.0F;
            if (var6.ajz) {
               var21 = IlI1IlI1lIIlll1.II1I1IIl1I11I11Il1ll111() ? lI11l1IIl1II11l11lI11.IIIlIll11Il() : 1000000.0F;
            }

            II1Il11l111II11IIl(var19, "CoverRadius", var21);
            double var22 = Math.floor(var18.x);
            double var24 = Math.floor(var18.z);
            var19.l1I1IlllIlI(
               "CoverInfo",
               (float)(lI1I11Ill1l.originX() - var22),
               (float)(lI1I11Ill1l.originZ() - var24),
               lI1I11Ill1l.IlI1II1III1I(),
               lI1I11Ill1l.llllll1I1II1ll11I11l1l() ? 1.0F : 0.0F
            );
            var19.l1I1IlllIlI("CoverCam", (float)(var18.x - var22), (float)(var18.z - var24), 0.0F, 0.0F);
            II1Il11l111II11IIl(var19, "FadeEnd", var17);
            II1Il11l111II11IIl(var19, "RainAmount", var6.ajm == 1 ? var6.ajn : 0.0F);
            float[] var26 = IIIlI1I1111l1I1IIll.Ill1Il1111();
            Vector4f var27 = l1IllIl1l1llIlI11I11Il1l1l1lI1.II11lIl1111I1();
            II1Il11l111II11IIl(var19, "ZenithSaturation", IIIlI1I1111l1I1IIll.IlI1l11lIIll1I());
            II1Il11l111II11IIl(var19, "FogEnvironmentalStart", l1IllIl1l1llIlI11I11Il1l1l1lI1.IlIl1lIIllII1l111I());
            II1Il11l111II11IIl(var19, "FogEnvironmentalEnd", l1IllIl1l1llIlI11I11Il1l1l1lI1.lI1l1IIIllIIlll1I1I111II1l());
            II1Il11l111II11IIl(var19, "FogRenderDistanceStart", l1IllIl1l1llIlI11I11Il1l1l1lI1.lI1l1lIl1lIlII11IIlllII());
            II1Il11l111II11IIl(var19, "FogRenderDistanceEnd", l1IllIl1l1llIlI11I11Il1l1l1lI1.Il1IIIlll1IIl1l1I11Ill11lI());
            var19.l1I1IlllIlI("ZenithGrade", var26[0], var26[1], var26[2], var26[3]);
            var19.l1I1IlllIlI("FogColor", var27.x, var27.y, var27.z, var27.w);
            llllIIl1IIlIl11l1I.II1Il11l111II11IIl(var10, aiw, var19);
            var10.render(var0, var1, var2, var3);
            aiA = true;
            return true;
         } else {
            return false;
         }
      } else {
         throw new IllegalStateException();
      }
   }

   private static void l1dlI1(llllIIl1IIlIl11l1I.l1I1IlllIlI var0, String var1, int var2) {
   }

   public static boolean l1I1IlllIlI(Camera var0) {
      if (__avt != 23070) {
         throw new IllegalStateException();
      } else {
         return aiA && var0.getSubmersionType() == CameraSubmersionType.NONE;
      }
   }

   private static void II1Il11l111II11IIl(llllIIl1IIlIl11l1I.l1I1IlllIlI var0, String var1, float var2, float var3) {
      var0.IllI1l1l1(var1, var2, var3);
   }

   private static void II1Il11l111II11IIl(llllIIl1IIlIl11l1I.l1I1IlllIlI var0, String var1, float var2) {
      var0.l1IIl11lI(var1, var2);
   }

   private llIllIlIIIlIl1I1l1l() {
   }
}
