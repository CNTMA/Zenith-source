package org.zenith.utility.mixin.optimization;

import java.util.List;
import net.minecraft.client.render.item.ItemRenderer;
import net.minecraft.client.render.model.BakedQuad;
import net.minecraft.client.util.math.MatrixStack;
import net.minecraft.item.ItemDisplayContext;
import org.joml.Matrix4f;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.ModifyVariable;
import org.zenith.I11IlIIlI11l111lIIlIl1lIl;
import org.zenith.lIIlII1IlII1IIl;
import org.zenith.lIllIl11I1l1IlIllI1l1l11Il;

@Mixin(ItemRenderer.class)
public class MixinOptItemRenderer {
   @ModifyVariable(
      method = "renderItem(Lnet/minecraft/item/ItemDisplayContext;Lnet/minecraft/client/util/math/MatrixStack;Lnet/minecraft/client/render/VertexConsumerProvider;II[ILjava/util/List;Lnet/minecraft/client/render/RenderLayer;Lnet/minecraft/client/render/item/ItemRenderState$Glint;)zoomSetting",
      at = @At("HEAD"),
      argsOnly = true
   )
   private static List<BakedQuad> zenith$farItemFaces(List<BakedQuad> var0, ItemDisplayContext var1, MatrixStack var2) {
      if (I11IlIIlI11l111lIIlIl1lIl.It && lIllIl11I1l1IlIllI1l1l11Il.IP && var1 != ItemDisplayContext.GUI && !var1.isFirstPerson()) {
         Matrix4f var3 = var2.peek().getPositionMatrix();
         float var4 = var3.m30();
         float var5 = var3.m31();
         float var6 = var3.m32();
         return var4 * var4 + var5 * var5 + var6 * var6 <= I11IlIIlI11l111lIIlIl1lIl.IE ? var0 : lIIlII1IlII1IIl.lI1lIIlIIll1(var0);
      } else {
         return var0;
      }
   }
}
