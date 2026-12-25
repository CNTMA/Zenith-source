package org.zenith;

import net.minecraft.client.MinecraftClient;
import net.minecraft.client.gl.PostEffectProcessor;
import net.minecraft.client.gl.PostEffectProcessor.FramebufferSet;
import net.minecraft.client.render.Camera;
import net.minecraft.client.render.DefaultFramebufferSet;
import net.minecraft.client.render.FrameGraphBuilder;
import net.minecraft.util.Identifier;
import org.joml.Vector4f;

public final class IllI1lIlllll11I11l {
   private static final Identifier amq = Identifier.of("zenith", "world_grade");
   private static final llllIIl1IIlIl11l1I.l1I1IlllIlI amr = new llllIIl1IIlIl11l1I.l1I1IlllIlI();
   private static final int __avt = __aetherealVaultGate();

   private static int __aetherealVaultGate() {
      return 23070;
   }

   private IllI1lIlllll11I11l() {
   }

   public static void II1Il11l111II11IIl(FrameGraphBuilder var0, int var1, int var2, FramebufferSet var3, Camera var4) {
      if (__avt == 23070) {
         float var5 = IIIlI1I1111l1I1IIll.IlI1l11lIIll1I();
         float[] var6 = IIIlI1I1111l1I1IIll.Ill1Il1111();
         if (var5 != 1.0F || var6[0] != 1.0F || var6[1] != 1.0F || var6[2] != 1.0F || var6[3] != 1.0F) {
            PostEffectProcessor var7 = MinecraftClient.getInstance().getShaderLoader().loadPostEffect(amq, DefaultFramebufferSet.MAIN_ONLY);
            if (var7 != null && llllIIl1IIlIl11l1I.II1Il11l111II11IIl(var7)) {
               Vector4f var8 = l1IllIl1l1llIlI11I11Il1l1l1lI1.II11lIl1111I1();
               llllIIl1IIlIl11l1I.II1Il11l111II11IIl(
                  var7,
                  amq,
                  amr.l1IIl11lI("ZenithSaturation", var5)
                     .l1IIl11lI("NearPlane", 0.05F)
                     .l1IIl11lI("FarPlane", MinecraftClient.getInstance().gameRenderer.getFarPlaneDistance())
                     .l1IIl11lI("TanHalfFov", lII1lllIlllIllII.lIllII1llIlIIlll())
                     .l1IIl11lI("Aspect", var1 / Math.max(var2, 1.0F))
                     .l1IIl11lI("Pitch", (float)Math.toRadians(var4.getPitch()))
                     .l1IIl11lI("FogEnvironmentalStart", l1IllIl1l1llIlI11I11Il1l1l1lI1.IlIl1lIIllII1l111I())
                     .l1IIl11lI("FogEnvironmentalEnd", l1IllIl1l1llIlI11I11Il1l1l1lI1.lI1l1IIIllIIlll1I1I111II1l())
                     .l1IIl11lI("FogRenderDistanceStart", l1IllIl1l1llIlI11I11Il1l1l1lI1.lI1l1lIl1lIlII11IIlllII())
                     .l1IIl11lI("FogRenderDistanceEnd", l1IllIl1l1llIlI11I11Il1l1l1lI1.Il1IIIlll1IIl1l1I11Ill11lI())
                     .l1I1IlllIlI("ZenithGrade", var6[0], var6[1], var6[2], var6[3])
                     .l1I1IlllIlI("FogColor", var8.x, var8.y, var8.z, var8.w)
               );
               var7.render(var0, var1, var2, var3);
            }
         }
      } else {
         throw new IllegalStateException();
      }
   }
}
