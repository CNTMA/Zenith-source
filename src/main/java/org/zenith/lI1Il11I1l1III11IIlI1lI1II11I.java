package org.zenith;

import net.minecraft.client.MinecraftClient;
import net.minecraft.client.gl.PostEffectProcessor;
import net.minecraft.client.gl.PostEffectProcessor.FramebufferSet;
import net.minecraft.client.render.Camera;
import net.minecraft.client.render.DefaultFramebufferSet;
import net.minecraft.client.render.FrameGraphBuilder;
import net.minecraft.util.Identifier;
import net.minecraft.util.math.Vec3d;
import org.zenith.client.modules.impl.render.WorldWeather;

public final class lI1Il11I1l1III11IIlI1lI1II11I {
   private static final Identifier alE = Identifier.of("zenith", "weather_sky");
   private static final llllIIl1IIlIl11l1I.l1I1IlllIlI alF = new llllIIl1IIlIl11l1I.l1I1IlllIlI();
   private static final llIII1ll1IlllllIlI.II1Il11l111II11IIl alG = new llIII1ll1IlllllIlI.II1Il11l111II11IIl(alF);
   private static final int __avt = __aetherealVaultGate();

   private lI1Il11I1l1III11IIlI1lI1II11I() {
   }

   private static int __aetherealVaultGate() {
      return 23070;
   }

   public static boolean l1I1IlllIlI(FrameGraphBuilder var0, int var1, int var2, FramebufferSet var3, Camera var4) {
      if (__avt == 23070) {
         WorldWeather var5 = WorldWeather.mY;
         if (!var5.III11Illl1lIlIl11lI()) {
            return false;
         } else {
            PostEffectProcessor var6 = MinecraftClient.getInstance().getShaderLoader().loadPostEffect(alE, DefaultFramebufferSet.MAIN_ONLY);
            if (var6 != null && llllIIl1IIlIl11l1I.II1Il11l111II11IIl(var6)) {
               float var7 = var1 / Math.max(var2, 1.0F);
               float var8 = lII1lllIlllIllII.lIllII1llIlIIlll();
               float var9 = (float)Math.toRadians(var4.getPitch());
               float var10 = (float)(Math.PI - Math.toRadians(var4.getYaw()));
               Vec3d var11 = var4.getCameraPos();
               llllIIl1IIlIl11l1I.l1I1IlllIlI var12 = alF;
               llIII1ll1IlllllIlI.II1Il11l111II11IIl(
                  alG,
                  var5.IlllIl11I1lI1I111(),
                  var5.l1II1lII1III1lII(),
                  var5.l11lllIlII1Il1lIll1l1l1Il1lI1(),
                  var5.ll11IIII11lI1Il1llllI1lI(),
                  var11.x,
                  var11.y,
                  var11.z,
                  var9,
                  var10,
                  var8,
                  var7
               );
               llllIIl1IIlIl11l1I.II1Il11l111II11IIl(var6, alE, var12);
               var6.render(var0, var1, var2, var3);
               return true;
            } else {
               return false;
            }
         }
      } else {
         throw new IllegalStateException();
      }
   }
}
