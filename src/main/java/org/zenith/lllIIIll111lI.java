package org.zenith;

import net.minecraft.client.render.command.OrderedRenderCommandQueue;
import net.minecraft.client.render.entity.feature.FeatureRenderer;
import net.minecraft.client.render.entity.feature.FeatureRendererContext;
import net.minecraft.client.render.entity.model.PlayerEntityModel;
import net.minecraft.client.render.entity.state.PlayerEntityRenderState;
import net.minecraft.client.util.math.MatrixStack;
import org.joml.Quaternionf;
import org.joml.Vector3f;
import org.zenith.client.modules.impl.render.Cigarette;

public final class lllIIIll111lI extends FeatureRenderer<PlayerEntityRenderState, PlayerEntityModel> implements Globals {
   private static final Quaternionf oT = new Quaternionf().rotationTo(new Vector3f(0.0F, 0.0F, -1.0F), new Vector3f(0.12F, 0.22F, -1.0F).normalize());
   private static final int __avt = __aetherealVaultGate();

   private static int __aetherealVaultGate() {
      return 23070;
   }

   public void II1Il11l111II11IIl(MatrixStack var1, OrderedRenderCommandQueue var2, int var3, PlayerEntityRenderState var4, float var5, float var6) {
      if (__avt == 23070) {
         if (!var4.invisible && GC.player != null && var4.id == GC.player.getId()) {
            Cigarette.II1Il11l111II11IIl var7 = Cigarette.br.I1IlI11II1lIIIl();
            if (var7 != null) {
               PlayerEntityModel var8 = (PlayerEntityModel)this.getContextModel();
               var1.push();
               var8.getRootPart().applyTransform(var1);
               var8.head.applyTransform(var1);
               var1.translate(0.045F, -0.1F, -0.252F);
               var1.multiply(oT);
               I11lIIII1I11l11l11Il.II1Il11l111II11IIl(var1, var2, var3, var7.lII1llII1III1(), var7.l1Illl1l1IIl(), 1.0F);
               var1.pop();
            }
         }
      } else {
         throw new IllegalStateException();
      }
   }

   public lllIIIll111lI(FeatureRendererContext<PlayerEntityRenderState, PlayerEntityModel> var1) {
      super(var1);
   }
}
