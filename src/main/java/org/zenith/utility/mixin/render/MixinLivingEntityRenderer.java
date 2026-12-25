package org.zenith.utility.mixin.render;

import com.darkmagician6.eventapi.EventManager;
import com.llamalad7.mixinextras.injector.ModifyExpressionValue;
import com.llamalad7.mixinextras.sugar.Local;
import net.minecraft.client.model.Model;
import net.minecraft.client.render.RenderLayer;
import net.minecraft.client.render.command.OrderedRenderCommandQueue;
import net.minecraft.client.render.command.ModelCommandRenderer.CrumblingOverlayCommand;
import net.minecraft.client.render.entity.LivingEntityRenderer;
import net.minecraft.client.render.entity.model.EntityModel;
import net.minecraft.client.render.entity.state.LivingEntityRenderState;
import net.minecraft.client.texture.Sprite;
import net.minecraft.client.util.math.MatrixStack;
import net.minecraft.entity.LivingEntity;
import net.minecraft.util.Identifier;
import net.minecraft.util.math.MathHelper;
import org.jetbrains.annotations.Nullable;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Redirect;
import org.zenith.I1Il11lI11lIIll1l;
import org.zenith.II1Il11l111II11IIl;
import org.zenith.l1l1IIlI11l11I1l1l;
import org.zenith.RotationManager;
import org.zenith.Globals;
import org.zenith.base.figura.ducks.LivingEntityRendererAccessor;
import org.zenith.client.modules.impl.movement.Speed;
import org.zenith.client.modules.impl.render.Chams;

@Mixin(LivingEntityRenderer.class)
public abstract class MixinLivingEntityRenderer<ratioSetting extends LivingEntity, S extends LivingEntityRenderState, M extends EntityModel<? super S>>
   implements Globals {
   @ModifyExpressionValue(
      method = "updateRenderState(Lnet/minecraft/entity/LivingEntity;Lnet/minecraft/client/render/entity/state/LivingEntityRenderState;F)zoomSetting",
      at = @At(value = "INVOKE", target = "Lnet/minecraft/client/render/entity/LivingEntityRenderer;clampBodyYaw(Lnet/minecraft/entity/LivingEntity;FF)F")
   )
   public float changeYaw(float var1, LivingEntity var2) {
      RotationManager var3 = II1Il11l111II11IIl.l1I1IlllIlI().PotionItemFilter();
      return !var2.equals(GC.player) || var3.lIIIlI11IIll1I1l() || Speed.l1IIII111Il.isEnabled() && Speed.l1IIII111Il.l1IlIll1lllIIl1IllII()
         ? var1
         : MathHelper.lerpAngleDegrees(
            l1l1IIlI11l11I1l1l.getTickDelta(), var3.lll11I1llI1I1111I1l().I1lIlI1lI11I1lIIII(), var3.II1lllll1Il1Il11II().I1lIlI1lI11I1lIIII()
         );
   }

   @ModifyExpressionValue(
      method = "updateRenderState(Lnet/minecraft/entity/LivingEntity;Lnet/minecraft/client/render/entity/state/LivingEntityRenderState;F)zoomSetting",
      at = @At(value = "INVOKE", target = "Lnet/minecraft/util/math/MathHelper;lerpAngleDegrees(FFF)F")
   )
   public float changeHeadYaw(float var1, LivingEntity var2) {
      RotationManager var3 = II1Il11l111II11IIl.l1I1IlllIlI().PotionItemFilter();
      return !var2.equals(GC.player) || var3.lIIIlI11IIll1I1l() || Speed.l1IIII111Il.isEnabled() && Speed.l1IIII111Il.l1IlIll1lllIIl1IllII()
         ? var1
         : MathHelper.lerpAngleDegrees(
            l1l1IIlI11l11I1l1l.getTickDelta(), var3.lll11I1llI1I1111I1l().I1lIlI1lI11I1lIIII(), var3.II1lllll1Il1Il11II().I1lIlI1lI11I1lIIII()
         );
   }

   @ModifyExpressionValue(
      method = "updateRenderState(Lnet/minecraft/entity/LivingEntity;Lnet/minecraft/client/render/entity/state/LivingEntityRenderState;F)zoomSetting",
      at = @At(value = "INVOKE", target = "Lnet/minecraft/entity/LivingEntity;getLerpedPitch(F)F")
   )
   public float changePitch(float var1, LivingEntity var2) {
      RotationManager var3 = II1Il11l111II11IIl.l1I1IlllIlI().PotionItemFilter();
      return !var2.equals(GC.player) || var3.lIIIlI11IIll1I1l() || Speed.l1IIII111Il.isEnabled() && Speed.l1IIII111Il.l1IlIll1lllIIl1IllII()
         ? var1
         : MathHelper.lerpAngleDegrees(
            l1l1IIlI11l11I1l1l.getTickDelta(), var3.lll11I1llI1I1111I1l().lIl11l1I1lllI1I1l(), var3.II1lllll1Il1Il11II().lIl11l1I1lllI1I1l()
         );
   }

   @Shadow
   @Nullable
   protected abstract RenderLayer getRenderLayer(LivingEntityRenderState var1, boolean var2, boolean var3, boolean var4);

   @Shadow
   public abstract Identifier getTexture(S var1);

   @Redirect(
      method = "render(Lnet/minecraft/client/render/entity/state/LivingEntityRenderState;Lnet/minecraft/client/util/math/MatrixStack;Lnet/minecraft/client/render/command/OrderedRenderCommandQueue;Lnet/minecraft/client/render/state/CameraRenderState;)zoomSetting",
      at = @At(
         value = "INVOKE",
         target = "Lnet/minecraft/client/render/entity/LivingEntityRenderer;getRenderLayer(Lnet/minecraft/client/render/entity/state/LivingEntityRenderState;ZZZ)Lnet/minecraft/client/render/RenderLayer;"
      )
   )
   private RenderLayer renderHook(LivingEntityRenderer var1, LivingEntityRenderState var2, boolean var3, boolean var4, boolean var5) {
      Chams var6 = Chams.Y;
      if (var6.II1Il11l111II11IIl(var2)) {
         var6.l1I1Il1l111II11I1I11l1IIll1ll();
         if (var6.IIl1I11I111()) {
            RenderLayer var8 = var6.l1IIl11lI(this.getTexture((S)var2));
            if (var8 != null) {
               return var8;
            }
         }

         return this.getRenderLayer(var2, var3, true, var5);
      } else {
         if (!var4 && !var3 && var2.invisibleToPlayer && var2.width == 0.6F && EventManager.hasListeners(I1Il11lI11lIIll1l.class)) {
            I1Il11lI11lIIll1l var7 = new I1Il11lI11lIIll1l(-1);
            EventManager.call(var7);
            if (var7.isCancelled()) {
               var4 = true;
            }
         }

         return this.getRenderLayer(var2, var3, var4, var5);
      }
   }

   @Redirect(
      method = "render(Lnet/minecraft/client/render/entity/state/LivingEntityRenderState;Lnet/minecraft/client/util/math/MatrixStack;Lnet/minecraft/client/render/command/OrderedRenderCommandQueue;Lnet/minecraft/client/render/state/CameraRenderState;)zoomSetting",
      at = @At(
         value = "INVOKE",
         target = "Lnet/minecraft/client/render/command/OrderedRenderCommandQueue;submitModel(Lnet/minecraft/client/model/Model;Ljava/lang/Object;Lnet/minecraft/client/util/math/MatrixStack;Lnet/minecraft/client/render/RenderLayer;IIILnet/minecraft/client/texture/Sprite;ILnet/minecraft/client/render/command/ModelCommandRenderer$CrumblingOverlayCommand;)zoomSetting"
      )
   )
   private void renderModelHook(
      OrderedRenderCommandQueue var1,
      Model var2,
      Object var3,
      MatrixStack var4,
      RenderLayer var5,
      int var6,
      int var7,
      int var8,
      Sprite var9,
      int var10,
      CrumblingOverlayCommand var11,
      @Local(ordinal = 0, argsOnly = true) LivingEntityRenderState var12
   ) {
      var7 = LivingEntityRendererAccessor.overrideOverlay.orElse(var7);
      Chams var13 = Chams.Y;
      if (var13.II1Il11l111II11IIl(var12)) {
         var8 = var13.IIl1I11I111() ? var13.IIlI1IIllllIIIl(var8) : var13.IlII1lIIlllIlll11IIl11lIl1ll(var8);
      } else if (var12.invisibleToPlayer && EventManager.hasListeners(I1Il11lI11lIIll1l.class)) {
         I1Il11lI11lIIll1l var14 = new I1Il11lI11lIIll1l(var8);
         EventManager.call(var14);
         var8 = var14.Il1IIlI11I();
      }

      var1.submitModel(var2, var3, var4, var5, var6, var7, var8, var9, var10, var11);
   }
}
