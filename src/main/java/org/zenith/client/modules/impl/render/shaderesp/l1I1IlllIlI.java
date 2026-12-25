package org.zenith.client.modules.impl.render.shaderesp;

import net.minecraft.client.MinecraftClient;
import net.minecraft.client.gl.PostEffectProcessor;
import net.minecraft.client.gl.PostEffectProcessor.FramebufferSet;
import net.minecraft.client.render.DefaultFramebufferSet;
import net.minecraft.client.render.FrameGraphBuilder;
import net.minecraft.util.Identifier;
import org.zenith.llllIIl1IIlIl11l1I;

public final class l1I1IlllIlI {
   private static final Identifier ty = Identifier.of("zenith", "esp_glow");
   private static final int __avt = __aetherealVaultGate();

   public static void IIl1l1it() {
   }

   private static int __aetherealVaultGate() {
      return 23070;
   }

   private l1I1IlllIlI() {
   }

   public static boolean II1Il11l111II11IIl(FrameGraphBuilder var0, int var1, int var2, FramebufferSet var3) {
      if (__avt == 23070) {
         ShaderESP var4 = ShaderESP.sw;
         if (var4 != null && var4.isEnabled()) {
            PostEffectProcessor var5 = MinecraftClient.getInstance().getShaderLoader().loadPostEffect(ty, DefaultFramebufferSet.MAIN_AND_ENTITY_OUTLINE);
            if (var5 == null) {
               return false;
            }

            llllIIl1IIlIl11l1I.II1Il11l111II11IIl(
               var5,
               ty,
               new llllIIl1IIlIl11l1I.l1I1IlllIlI()
                  .l1IIl11lI("OutlineWidth", var4.lll1Il1l11ll1l1II111IIlI11())
                  .l1IIl11lI("GlowStrength", var4.I1Il1lIll1lI1())
                  .l1IIl11lI("FillOpacity", var4.lll1IIIll1lllIlIl())
                  .l1IIl11lI("Pulse", var4.llI1lIII1l11Il1I1ll1II())
                  .l1IIl11lI("Radius", var4.I11IlII1lI111I())
            );
            var5.render(var0, var1, var2, var3);
            return true;
         } else {
            return false;
         }
      } else {
         throw new IllegalStateException();
      }
   }
}
