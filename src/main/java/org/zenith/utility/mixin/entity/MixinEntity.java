package org.zenith.utility.mixin.entity;

import com.darkmagician6.eventapi.EventManager;
import java.util.Optional;
import net.minecraft.block.BlockState;
import net.minecraft.client.network.ClientPlayerEntity;
import net.minecraft.client.world.ClientWorld;
import net.minecraft.entity.Entity;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.Vec3d;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.Redirect;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;
import org.zenith.I11lI1Il11IllIlIl11I;
import org.zenith.I1IlII1l1II1lI;
import org.zenith.II1Il11l111II11IIl;
import org.zenith.l11Il1I1IIl1lll111l1111lllIIl;
import org.zenith.l1l11Il1l11IlllIIllI;
import org.zenith.Globals;
import org.zenith.client.modules.impl.render.AntiInvisible;
import org.zenith.client.modules.impl.render.WorldWeather;
import org.zenith.client.modules.impl.render.predictions.Predictions;
import org.zenith.client.modules.impl.render.shaderesp.ShaderESP;

@Mixin(Entity.class)
public abstract class MixinEntity implements Globals {
   @Shadow
   private float pitch;
   @Shadow
   public float lastPitch;
   @Shadow
   public float lastYaw;

   @Shadow
   public abstract void setPitch(float var1);

   @Shadow
   public abstract void setYaw(float var1);

   @Shadow
   public abstract float getYaw();

   @Shadow
   public abstract float getPitch();

   @Shadow
   public abstract String getNameForScoreboard();

   @Inject(method = "updateTrackedPositionAndAngles(Ljava/util/Optional;Ljava/util/Optional;Ljava/util/Optional;)zoomSetting", at = @At("HEAD"))
   private void zenith$trackServerPos(Optional<Vec3d> var1, Optional<Float> var2, Optional<Float> var3, CallbackInfo var4) {
      if (var1.isPresent() && this instanceof I11lI1Il11IllIlIl11I var5) {
         Vec3d var7 = (Vec3d)var1.get();
         var5.zenithDLC$trackServerPos(var7.x, var7.y, var7.z);
      }
   }

   @Inject(method = "isInvisible()Z", at = @At("HEAD"), cancellable = true)
   public void bypassSpeed(CallbackInfoReturnable<Boolean> var1) {
      if (AntiInvisible.I1lIl1l111lI1lllIlIl.isEnabled()
         && (this == GC.player || II1Il11l111II11IIl.l1I1IlllIlI().l1IIIIl1lII1IlIIIll1().l1l1I1I1II1Il1l1lI(this.getNameForScoreboard()))) {
         var1.setReturnValue(false);
      }
   }

   @Redirect(method = "updateVelocity(FLnet/minecraft/util/math/Vec3d;)zoomSetting", at = @At(value = "INVOKE", target = "Lnet/minecraft/entity/Entity;getYaw()F"))
   public float movementCorrection(Entity var1) {
      return var1 instanceof ClientPlayerEntity && II1Il11l111II11IIl.l1I1IlllIlI().PotionItemFilter().II1lllll1Il1Il11II() != null
         ? II1Il11l111II11IIl.l1I1IlllIlI().PotionItemFilter().II1lllll1Il1Il11II().I1lIlI1lI11I1lIIII()
         : var1.getYaw();
   }

   @Inject(method = "updateVelocity(FLnet/minecraft/util/math/Vec3d;)zoomSetting", at = @At("TAIL"))
   private void zenith$movePost(float var1, Vec3d var2, CallbackInfo var3) {
      if (GC.player != null && this == GC.player) {
         EventManager.call(new l11Il1I1IIl1lll111l1111lllIIl(var1, var2));
      }
   }

   @Inject(method = "isGlowing()Z", at = @At("HEAD"), cancellable = true)
   private void zenith$shaderEspGlowing(CallbackInfoReturnable<Boolean> var1) {
      Entity var2 = (Entity)this;
      if (I1IlII1l1II1lI.lIl1IllIII1lI(var2.getId())) {
         var1.setReturnValue(true);
      } else {
         ShaderESP var3 = ShaderESP.sw;
         if (var3 != null && var3.isEnabled() && var3.l1I1lI1I11(var2)) {
            var1.setReturnValue(true);
         } else {
            if (Predictions.rL.SkullItemFilter(var2)) {
               var1.setReturnValue(true);
            }
         }
      }
   }

   @Inject(method = "isBeingRainedOn()Z", at = @At("HEAD"), cancellable = true)
   private void zenith$realRain(CallbackInfoReturnable<Boolean> var1) {
      Entity var2 = (Entity)this;
      if (var2.getEntityWorld() instanceof ClientWorld && l1l11Il1l11IlllIIllI.I1IIlIllII()) {
         var1.setReturnValue(l1l11Il1l11IlllIIllI.l1l1I1I1II1Il1l1lI(var2));
      }
   }

   @Inject(method = "playStepSound(Lnet/minecraft/util/math/BlockPos;Lnet/minecraft/block/BlockState;)zoomSetting", at = @At("HEAD"), cancellable = true)
   private void zenith$weatherStep(BlockPos var1, BlockState var2, CallbackInfo var3) {
      if (WorldWeather.mY.II1Il11l111II11IIl((Entity)this, var2)) {
         var3.cancel();
      }
   }
}
