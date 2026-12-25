package org.zenith.client.modules.impl.render.predictions;

import net.minecraft.client.MinecraftClient;
import net.minecraft.client.gl.PostEffectProcessor;
import net.minecraft.client.gl.PostEffectProcessor.FramebufferSet;
import net.minecraft.client.render.DefaultFramebufferSet;
import net.minecraft.client.render.FrameGraphBuilder;
import net.minecraft.util.Identifier;
import org.zenith.Color;
import org.zenith.llllIIl1IIlIl11l1I;

public final class II1Il11l111II11IIl {
   private static long lastFrameNanos = -1L;
   private static float jY;
   private static final int __avt = __aetherealVaultGate();

   private static float[] I111IIll11l(Color var0) {
      return new float[]{
         var0.ll1Il1I111I1II11l1() / 255.0F, var0.I11l1III1l11l1llII() / 255.0F, var0.l111lIlll1l() / 255.0F, var0.I1I111Il11l11lIlIll11I11l() / 255.0F
      };
   }

   private II1Il11l111II11IIl() {
   }

   private static float l11lIl1l1lII111lIlll1I11lllI1() {
      long var0 = System.nanoTime();
      if (lastFrameNanos < 0L) {
         lastFrameNanos = var0;
         return jY;
      } else {
         float var2 = Math.min((float)(var0 - lastFrameNanos) / 1.0E9F, 0.1F);
         lastFrameNanos = var0;
         jY = (jY + var2) % 100000.0F;
         return jY;
      }
   }

   public static boolean II1Il11l111II11IIl(FrameGraphBuilder var0, int var1, int var2, FramebufferSet var3, boolean var4) {
      if (__avt == 23070) {
         Identifier var5 = Predictions.rL.I1111l1ll1llI1IllI1IlIlI1lI();
         boolean var6 = Predictions.rL.l1IIIlIllI11ll();
         if (Predictions.rL.IlIIlIlll1l11() && var5 != null && var6) {
            PostEffectProcessor var7 = MinecraftClient.getInstance().getShaderLoader().loadPostEffect(var5, DefaultFramebufferSet.MAIN_AND_ENTITY_OUTLINE);
            if (var7 == null) {
               return false;
            }

            II1Il11l111II11IIl(var7, var5, l11lIl1l1lII111lIlll1I11lllI1(), var4);
            var7.render(var0, var1, var2, var3);
            return true;
         } else {
            lastFrameNanos = -1L;
            return false;
         }
      } else {
         throw new IllegalStateException();
      }
   }

   private static void II1Il11l111II11IIl(PostEffectProcessor var0, Identifier var1, float var2, boolean var3) {
      if (__avt == 23070) {
         Color var4 = org.zenith.II1Il11l111II11IIl.l1I1IlllIlI().MojangApi().getClientColor(0);
         Color var5 = org.zenith.II1Il11l111II11IIl.l1I1IlllIlI().MojangApi().getClientColor(45);
         float[] var6 = I111IIll11l(var4);
         float[] var7 = I111IIll11l(var5);
         llllIIl1IIlIl11l1I.II1Il11l111II11IIl(
            var0,
            var1,
            new llllIIl1IIlIl11l1I.l1I1IlllIlI()
               .l1I1IlllIlI("FireColor", var6[0], var6[1], var6[2], var6[3])
               .l1I1IlllIlI("EmberColor", var7[0], var7[1], var7[2], var7[3])
               .l1IIl11lI("Time", var2)
               .l1IIl11lI("KeepForeign", var3 ? 1.0F : 0.0F)
         );
      } else {
         throw new IllegalStateException();
      }
   }

   private static int __aetherealVaultGate() {
      return 23070;
   }
}
