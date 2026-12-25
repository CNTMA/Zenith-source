package org.zenith.utility.mixin.render;

import com.llamalad7.mixinextras.injector.ModifyExpressionValue;
import net.minecraft.client.render.entity.EntityRenderer;
import net.minecraft.entity.Entity;
import net.minecraft.util.math.BlockPos;
import net.minecraft.world.LightType;
import net.minecraft.world.World;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Redirect;
import org.zenith.I1IlII1l1II1lI;
import org.zenith.lIl1lIll1IllIllllIl;
import org.zenith.client.modules.impl.render.predictions.Predictions;
import org.zenith.client.modules.impl.render.shaderesp.ShaderESP;

@Mixin(EntityRenderer.class)
public class MixinEntityRenderer {
   @ModifyExpressionValue(
      method = "getLight(Lnet/minecraft/entity/Entity;F)I",
      at = @At(value = "INVOKE", target = "Lnet/minecraft/util/math/BlockPos;ofFloored(Lnet/minecraft/util/math/Position;)Lnet/minecraft/util/math/BlockPos;")
   )
   private BlockPos zenith$liftPetLightSample(BlockPos var1, Entity var2, float var3) {
      if (lIl1lIll1IllIllllIl.Il1l1I11l111Ill1lI11ll1() && lIl1lIll1IllIllllIl.CloudAvatarApi(var2.getId())) {
         World var4 = var2.getEntityWorld();
         BlockPos var5 = var1;

         for (int var6 = 0; var6 < 2; var6++) {
            if (var4.getLightLevel(LightType.SKY, var5) > 0 || var4.getLightLevel(LightType.BLOCK, var5) > 0) {
               return var5;
            }

            var5 = var5.up();
         }

         return var5;
      } else {
         return var1;
      }
   }

   @Redirect(
      method = "updateRenderState(Lnet/minecraft/entity/Entity;Lnet/minecraft/client/render/entity/state/EntityRenderState;F)zoomSetting",
      at = @At(value = "INVOKE", target = "Lnet/minecraft/entity/Entity;getTeamColorValue()I")
   )
   private int zenith$shaderEspGlowColor(Entity var1) {
      if (I1IlII1l1II1lI.lIl1IllIII1lI(var1.getId())) {
         return I1IlII1l1II1lI.lI1IlIl1I11II111l11l(var1.getId(), var1.getTeamColorValue());
      }

      ShaderESP var2 = ShaderESP.sw;
      if (var2 != null && var2.isEnabled() && var2.l1I1lI1I11(var1)) {
         return var2.lIIll1llIll11I11Il(var1);
      }

      Predictions var3 = Predictions.rL;
      return var3 != null && var3.SkullItemFilter(var1) ? var3.IlIIll1II11lIlI1IlI111lI1IIll() : var1.getTeamColorValue();
   }
}
