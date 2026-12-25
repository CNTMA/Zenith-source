package org.zenith.utility.mixin.render;

import com.darkmagician6.eventapi.EventManager;
import com.llamalad7.mixinextras.injector.ModifyReturnValue;
import com.llamalad7.mixinextras.sugar.Local;
import net.minecraft.block.enums.CameraSubmersionType;
import net.minecraft.client.render.Camera;
import net.minecraft.client.render.RenderTickCounter;
import net.minecraft.client.render.fog.AtmosphericFogModifier;
import net.minecraft.client.render.fog.BlindnessEffectFogModifier;
import net.minecraft.client.render.fog.DarknessEffectFogModifier;
import net.minecraft.client.render.fog.FogData;
import net.minecraft.client.render.fog.FogModifier;
import net.minecraft.client.render.fog.FogRenderer;
import net.minecraft.client.world.ClientWorld;
import net.minecraft.entity.Entity;
import org.joml.Vector4f;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Unique;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.Redirect;
import org.spongepowered.asm.mixin.injection.At.Shift;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;
import org.zenith.I1I11llII1ll11lII1ll1IllIl111;
import org.zenith.IIl1111llIIIl1lII1lIlI;
import org.zenith.l1IllIl1l1llIlI11I11Il1l1l1lI1;
import org.zenith.l1lII1IIl1lllll1II11l11IIl;

@Mixin(FogRenderer.class)
public class MixinBackGroundRenderer {
   private static final String APPLY_FOG = "applyFog(Lnet/minecraft/client/render/Camera;ILnet/minecraft/client/render/RenderTickCounter;FLnet/minecraft/client/world/ClientWorld;)Lorg/joml/Vector4f;";
   @Unique
   private static FogModifier zenith$applied;
   @Unique
   private static boolean zenith$effectFog;
   @Unique
   private static Vector4f zenith$clearColor;

   @Redirect(
      method = "applyFog(Lnet/minecraft/client/render/Camera;ILnet/minecraft/client/render/RenderTickCounter;FLnet/minecraft/client/world/ClientWorld;)Lorg/joml/Vector4f;",
      at = @At(
         value = "INVOKE",
         target = "Lnet/minecraft/client/render/fog/FogModifier;shouldApply(Lnet/minecraft/block/enums/CameraSubmersionType;Lnet/minecraft/entity/Entity;)Z"
      )
   )
   private boolean zenith$skipEffectFog(FogModifier var1, CameraSubmersionType var2, Entity var3) {
      boolean var4 = zenith$applies(var1, var2, var3);
      if (var4 && zenith$applied == null) {
         zenith$applied = var1;
      }

      return var4;
   }

   @Redirect(
      method = "getFogColor(Lnet/minecraft/client/render/Camera;FLnet/minecraft/client/world/ClientWorld;IF)Lorg/joml/Vector4f;",
      at = @At(
         value = "INVOKE",
         target = "Lnet/minecraft/client/render/fog/FogModifier;shouldApply(Lnet/minecraft/block/enums/CameraSubmersionType;Lnet/minecraft/entity/Entity;)Z"
      )
   )
   private boolean zenith$skipEffectFogColor(FogModifier var1, CameraSubmersionType var2, Entity var3) {
      return zenith$applies(var1, var2, var3);
   }

   @Unique
   private static boolean zenith$applies(FogModifier var0, CameraSubmersionType var1, Entity var2) {
      boolean var3 = var0 instanceof BlindnessEffectFogModifier || var0 instanceof DarknessEffectFogModifier;
      if (var3 && IIl1111llIIIl1lII1lIlI.I111lIIlll1Illll1I.active()) {
         String var4 = var0 instanceof DarknessEffectFogModifier ? "darkness" : "blindness";
         if (IIl1111llIIIl1lII1lIlI.I111lIIlll1Illll1I.l1I1IlllIlI(new IIl1111llIIIl1lII1lIlI.l1I1IlllIlI(var4)).cancelled) {
            return false;
         }
      }

      return var0.shouldApply(var1, var2);
   }

   @Inject(
      method = "applyFog(Lnet/minecraft/client/render/Camera;ILnet/minecraft/client/render/RenderTickCounter;FLnet/minecraft/client/world/ClientWorld;)Lorg/joml/Vector4f;",
      at = @At("HEAD")
   )
   private void zenith$resetApplied(Camera var1, int var2, RenderTickCounter var3, float var4, ClientWorld var5, CallbackInfoReturnable<Vector4f> var6) {
      zenith$applied = null;
   }

   @ModifyReturnValue(
      method = "getFogColor(Lnet/minecraft/client/render/Camera;FLnet/minecraft/client/world/ClientWorld;IF)Lorg/joml/Vector4f;",
      at = @At("RETURN")
   )
   private Vector4f zenith$fogColor(Vector4f var1, Camera var2, float var3, ClientWorld var4, int var5, float var6) {
      I1I11llII1ll11lII1ll1IllIl111 var7 = new I1I11llII1ll11lII1ll1IllIl111();
      var7.PotionItemFilter(pack(var1));
      var7.I1I1lI111lII1(var2.getSubmersionType() == CameraSubmersionType.NONE && !zenith$effectFog);
      EventManager.call(var7);
      if (!var7.isCancelled()) {
         return var1;
      }

      int var8 = var7.Il1IIlI11I();
      return new Vector4f(
         l1lII1IIl1lllll1II11l11IIl.I1lIlIIIII11IllIl(var8),
         l1lII1IIl1lllll1II11l11IIl.I1IIl1lllI1111I1ll(var8),
         l1lII1IIl1lllll1II11l11IIl.l1II1lIIlII(var8),
         l1lII1IIl1lllll1II11l11IIl.lIlI1I111IIlI11I1I1l(var8)
      );
   }

   @Inject(
      method = "applyFog(Lnet/minecraft/client/render/Camera;ILnet/minecraft/client/render/RenderTickCounter;FLnet/minecraft/client/world/ClientWorld;)Lorg/joml/Vector4f;",
      at = @At(value = "FIELD", target = "Lnet/minecraft/client/render/fog/FogData;renderDistanceEnd:F", opcode = 181, shift = Shift.AFTER)
   )
   private void zenith$fog(
      Camera var1,
      int var2,
      RenderTickCounter var3,
      float var4,
      ClientWorld var5,
      CallbackInfoReturnable<Vector4f> var6,
      @Local Vector4f var7,
      @Local FogData var8
   ) {
      zenith$clearColor = null;
      zenith$effectFog = zenith$applied instanceof BlindnessEffectFogModifier || zenith$applied instanceof DarknessEffectFogModifier;
      I1I11llII1ll11lII1ll1IllIl111 var9 = new I1I11llII1ll11lII1ll1IllIl111();
      var9.PotionItemFilter(pack(var7));
      var9.lI1IlIl1I11II111l11l(var8.renderDistanceEnd);
      var9.l1IIIIl1lII1IlIIIll1(var8.renderDistanceStart);
      var9.I1I1lI111lII1(zenith$applied instanceof AtmosphericFogModifier);
      EventManager.call(var9);
      if (var9.isCancelled()) {
         float var10 = var9.II1l11I11I1IIlIlII11l11l();
         var8.environmentalStart = Float.MAX_VALUE;
         var8.environmentalEnd = Float.MAX_VALUE;
         var8.renderDistanceStart = Float.isNaN(var9.IIlll1lIII1l1II()) ? 2.0F : Math.min(var9.IIlll1lIII1l1II(), var10);
         var8.renderDistanceEnd = var10;
         var8.skyEnd = var10;
         var8.cloudEnd = var10;
         zenith$clearColor = new Vector4f(var7);
         int var11 = var9.Il1IIlI11I();
         var7.set(
            l1lII1IIl1lllll1II11l11IIl.I1lIlIIIII11IllIl(var11),
            l1lII1IIl1lllll1II11l11IIl.I1IIl1lllI1111I1ll(var11),
            l1lII1IIl1lllll1II11l11IIl.l1II1lIIlII(var11),
            l1lII1IIl1lllll1II11l11IIl.lIlI1I111IIlI11I1I1l(var11)
         );
      }
   }

   @Inject(
      method = "applyFog(Lnet/minecraft/client/render/Camera;ILnet/minecraft/client/render/RenderTickCounter;FLnet/minecraft/client/world/ClientWorld;)Lorg/joml/Vector4f;",
      at = @At(value = "INVOKE", target = "Lnet/minecraft/client/render/fog/FogRenderer;applyFog(Ljava/nio/ByteBuffer;ILorg/joml/Vector4f;FFFFFF)zoomSetting")
   )
   private void zenith$captureFog(
      Camera var1,
      int var2,
      RenderTickCounter var3,
      float var4,
      ClientWorld var5,
      CallbackInfoReturnable<Vector4f> var6,
      @Local Vector4f var7,
      @Local FogData var8
   ) {
      l1IllIl1l1llIlI11I11Il1l1l1lI1.II1Il11l111II11IIl(var7, var8);
   }

   @ModifyReturnValue(
      method = "applyFog(Lnet/minecraft/client/render/Camera;ILnet/minecraft/client/render/RenderTickCounter;FLnet/minecraft/client/world/ClientWorld;)Lorg/joml/Vector4f;",
      at = @At("RETURN")
   )
   private Vector4f zenith$restoreClearColor(Vector4f var1) {
      Vector4f var2 = zenith$clearColor;
      zenith$clearColor = null;
      return var2 != null ? var2 : var1;
   }

   private static int pack(Vector4f var0) {
      return channel(var0.w) << 24 | channel(var0.x) << 16 | channel(var0.y) << 8 | channel(var0.z);
   }

   private static int channel(float var0) {
      return Math.clamp((int)(var0 * 255.0F + 0.5F), 0, 255);
   }
}
