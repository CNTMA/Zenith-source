package org.zenith.utility.mixin.render;

import com.darkmagician6.eventapi.EventManager;
import com.llamalad7.mixinextras.injector.ModifyExpressionValue;
import com.llamalad7.mixinextras.injector.wrapoperation.Operation;
import com.llamalad7.mixinextras.injector.wrapoperation.WrapOperation;
import com.llamalad7.mixinextras.sugar.Local;
import com.mojang.blaze3d.buffers.GpuBufferSlice;
import com.mojang.blaze3d.systems.RenderSystem;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.gl.Framebuffer;
import net.minecraft.client.gui.DrawContext;
import net.minecraft.client.render.Camera;
import net.minecraft.client.render.GameRenderer;
import net.minecraft.client.render.ProjectionMatrix3;
import net.minecraft.client.render.RenderTickCounter;
import net.minecraft.client.util.math.MatrixStack;
import org.joml.Matrix4f;
import org.spongepowered.asm.mixin.Final;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.Redirect;
import org.spongepowered.asm.mixin.injection.At.Shift;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;
import org.zenith.RenderState;
import org.zenith.IIIlI1I1111l1I1IIll;
import org.zenith.Il1III11llIlIlIl1l1IlI1IIlI;
import org.zenith.IlI1I11lIlll1111Il;
import org.zenith.l1I1lII1llI1Il1I11lII1lll;
import org.zenith.l1IIl11l11IIl111lllI;
import org.zenith.l1l1IIlI11l11I1l1l;
import org.zenith.lII1lllIlllIllII;
import org.zenith.Globals;
import org.zenith.RenderScreenEvent;
import org.zenith.ll1IIIII1I11l11;
import org.zenith.ll1l1II1ll1lI1Il;
import org.zenith.Render3DEvent;
import org.zenith.llllII1lIII1I1ll1lIIIl;
import org.zenith.client.modules.impl.player.ChestSorter;
import org.zenith.client.modules.impl.render.ShaderHand;
import org.zenith.client.screens.media.NowPlayingScreen;
import org.zenith.utility.render.display.base.Animation;

@Mixin(GameRenderer.class)
public abstract class MixinGameRenderer {
   @Shadow
   @Final
   private Camera camera;

   @Shadow
   public abstract float getFarPlaneDistance();

   @Shadow
   protected abstract void renderHand(float var1, boolean var2, Matrix4f var3);

   @Inject(method = "getBasicProjectionMatrix(F)Lorg/joml/Matrix4f;", at = @At("TAIL"), cancellable = true)
   public void getBasicProjectionMatrixHook(float var1, CallbackInfoReturnable<Matrix4f> var2) {
      l1I1lII1llI1Il1I11lII1lll var3 = new l1I1lII1llI1Il1I11lII1lll();
      EventManager.call(var3);
      if (var3.isCancelled()) {
         Matrix4f var4 = new Matrix4f();
         var4.perspective(var1 * (float) (Math.PI / 180.0), var3.llI1II11l11lllIl1(), 0.05F, this.getFarPlaneDistance());
         var2.setReturnValue(var4);
      }
   }

   @WrapOperation(
      method = "render(Lnet/minecraft/client/render/RenderTickCounter;Z)zoomSetting",
      at = @At(value = "INVOKE", target = "Lnet/minecraft/client/MinecraftClient;openGameMenu(Z)zoomSetting")
   )
   private void zenith$noPauseWhileSorting(MinecraftClient var1, boolean var2, Operation<Void> var3) {
      if (!ChestSorter.I111I1Ill1I1I1l11l11I11I1111Il.isEnabled()) {
         var3.call(new Object[]{var1, var2});
      }
   }

   @WrapOperation(
      method = "renderWorld(Lnet/minecraft/client/render/RenderTickCounter;)zoomSetting",
      at = @At(value = "INVOKE", target = "Lnet/minecraft/client/render/ProjectionMatrix3;set(IIF)Lcom/mojang/blaze3d/buffers/GpuBufferSlice;")
   )
   private GpuBufferSlice zenith$handAspectRatio(ProjectionMatrix3 var1, int var2, int var3, float var4, Operation<GpuBufferSlice> var5) {
      l1I1lII1llI1Il1I11lII1lll var6 = new l1I1lII1llI1Il1I11lII1lll();
      EventManager.call(var6);
      if (var6.isCancelled() && var3 > 0 && var6.llI1II11l11lllIl1() > 0.0F) {
         var2 = Math.max(1, Math.round(var3 * var6.llI1II11l11lllIl1()));
      }

      return (GpuBufferSlice)var5.call(new Object[]{var1, var2, var3, var4});
   }

   @Inject(method = "updateCrosshairTarget(F)zoomSetting", at = @At("RETURN"))
   public void getBasicProjectionMatrixHook(float var1, CallbackInfo var2) {
      EventManager.call(new ll1l1II1ll1lI1Il());
   }

   @ModifyExpressionValue(
      method = "getFov(Lnet/minecraft/client/render/Camera;FZ)F",
      at = @At(value = "INVOKE", target = "Ljava/lang/Integer;intValue()I", remap = false)
   )
   private int hookGetFov(int var1) {
      llllII1lIII1I1ll1lIIIl var2 = new llllII1lIII1I1ll1lIIIl();
      EventManager.call(var2);
      return var2.isCancelled() ? var2.lll1lI111I1lII1I1I1lllI1() : var1;
   }

   @Inject(method = "getFov(Lnet/minecraft/client/render/Camera;FZ)F", at = @At("RETURN"))
   private void captureWeatherFov(Camera var1, float var2, boolean var3, CallbackInfoReturnable<Float> var4) {
      if (var3) {
         lII1lllIlllIllII.lI1llIl1lllIl111Il11l(var4.getReturnValueF());
      }
   }

   @Inject(method = "renderWorld(Lnet/minecraft/client/render/RenderTickCounter;)zoomSetting", at = @At("HEAD"), cancellable = true)
   private void zenith$skipCoveredWorld(RenderTickCounter var1, CallbackInfo var2) {
      if (NowPlayingScreen.coversWorld()) {
         var2.cancel();
      }
   }

   @Inject(method = "renderWorld(Lnet/minecraft/client/render/RenderTickCounter;)zoomSetting", at = @At("HEAD"))
   private void beginWorldGrade(RenderTickCounter var1, CallbackInfo var2) {
      IIIlI1I1111l1I1IIll.beginFrame();
   }

   @Inject(method = "renderWorld(Lnet/minecraft/client/render/RenderTickCounter;)zoomSetting", at = @At("RETURN"))
   private void endWorldGrade(RenderTickCounter var1, CallbackInfo var2) {
      IIIlI1I1111l1I1IIll.endFrame();
   }

   @Redirect(
      method = "renderWorld(Lnet/minecraft/client/render/RenderTickCounter;)zoomSetting",
      at = @At(value = "INVOKE", target = "Lnet/minecraft/client/render/GameRenderer;renderHand(FZLorg/joml/Matrix4f;)zoomSetting")
   )
   public void afterRenderHand(GameRenderer var1, float var2, boolean var3, Matrix4f var4) {
      ShaderHand var5 = ShaderHand.jH;
      if (var5 != null && var5.isEnabled()) {
         if (!l1IIl11l11IIl111lllI.isInitialized()) {
            l1IIl11l11IIl111lllI.Il1III1lI1l111Il1l1l1I();
         }

         l1IIl11l11IIl111lllI.IlIl1llI1l();
         var5.II1Il11l111II11IIl(() -> this.renderHand(var2, var3, var4), var2);
      } else {
         this.renderHand(var2, var3, var4);
      }
   }

   @Inject(
      method = "renderWorld(Lnet/minecraft/client/render/RenderTickCounter;)zoomSetting",
      at = @At(
         value = "INVOKE",
         target = "Lnet/minecraft/client/render/WorldRenderer;render(Lnet/minecraft/client/util/memory/ObjectAllocator;Lnet/minecraft/client/render/RenderTickCounter;ZLnet/minecraft/client/render/Camera;Lorg/joml/Matrix4f;Lorg/joml/Matrix4f;Lorg/joml/Matrix4f;Lcom/mojang/blaze3d/buffers/GpuBufferSlice;Lorg/joml/Vector4f;Z)zoomSetting",
         shift = Shift.AFTER
      )
   )
   public void hookWorldRender(RenderTickCounter var1, CallbackInfo var2, @Local(ordinal = 0) Matrix4f var3, @Local(ordinal = 1) Matrix4f var4) {
      MatrixStack var5 = new MatrixStack();
      var5.multiplyPositionMatrix(var4);
      l1l1IIlI11l11I1l1l.IllI1l1l1(new Matrix4f(var3));
      l1l1IIlI11l11I1l1l.l1lll11l1l(RenderSystem.getModelViewMatrix());
      l1l1IIlI11l11I1l1l.lIIl11l111lIIl1ll(var4);
      ll1IIIII1I11l11.II11ll1lIll1llllIlIlll1Illl();
      Render3DEvent var6 = new Render3DEvent(var5, var1.getTickProgress(false));
      EventManager.call(var6);

      try {
         l1l1IIlI11l11I1l1l.lIIl11l111lIIl1ll(var6.IIlIIl1I111lIl11l());
      } catch (Exception var8) {
         IlI1I11lIlll1111Il.IllI1l1l1("Render3DUtil", var8);
      }
   }

   @Inject(
      method = "render(Lnet/minecraft/client/render/RenderTickCounter;Z)zoomSetting",
      at = @At(value = "INVOKE", target = "Lnet/minecraft/client/MinecraftClient;getOverlay()Lnet/minecraft/client/gui/screen/Overlay;", ordinal = 0)
   )
   private void renderScreenHook(
      RenderTickCounter var1, boolean var2, CallbackInfo var3, @Local(ordinal = 0) int var4, @Local(ordinal = 1) int var5, @Local DrawContext var6
   ) {
      Il1III11llIlIlIl1l1IlI1IIlI.flush();
      var6.getMatrices().pushMatrix();

      try {
         EventManager.call(
            new RenderScreenEvent(Animation.of(var6, var4, var5, Globals.GC.getRenderTickCounter().getTickProgress(false)))
         );
         Il1III11llIlIlIl1l1IlI1IIlI.flush();
      } catch (Exception var8) {
         IlI1I11lIlll1111Il.IllI1l1l1("EventRenderScreen", var8);
      }

      var6.getMatrices().popMatrix();
      Framebuffer var7 = Globals.GC.getFramebuffer();
      if (var7.getDepthAttachment() != null) {
         RenderSystem.getDevice().createCommandEncoder().clearDepthTexture(var7.getDepthAttachment(), 1.0);
      }

      RenderState.I1l11lllI1IIlI1IIIIl1llIIIll();
   }
}
