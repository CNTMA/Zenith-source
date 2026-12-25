package org.zenith.utility.mixin.optimization;

import com.llamalad7.mixinextras.injector.ModifyExpressionValue;
import net.minecraft.client.particle.AscendingParticle;
import net.minecraft.client.particle.BubbleColumnUpParticle;
import net.minecraft.client.particle.CampfireSmokeParticle;
import net.minecraft.client.particle.Particle;
import net.minecraft.client.world.ClientWorld;
import org.spongepowered.asm.mixin.Final;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.Unique;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;
import org.zenith.I11IlIIlI11l111lIIlIl1lIl;
import org.zenith.lIlIlI1l11lI1ll1lIll1I;

@Mixin(Particle.class)
public abstract class MixinOptParticle {
   @Shadow
   @Final
   protected ClientWorld world;
   @Shadow
   protected double x;
   @Shadow
   protected double y;
   @Shadow
   protected double z;
   @Unique
   private long zenith$lightTime = Long.MIN_VALUE;
   @Unique
   private double zenith$lightX;
   @Unique
   private double zenith$lightY;
   @Unique
   private double zenith$lightZ;
   @Unique
   private int zenith$light;

   @Inject(method = "getBrightness(F)I", at = @At("HEAD"), cancellable = true)
   private void zenith$cachedLight(float var1, CallbackInfoReturnable<Integer> var2) {
      if (I11IlIIlI11l111lIIlIl1lIl.Ih
         && this.zenith$lightTime == this.world.getTime()
         && this.zenith$lightX == this.x
         && this.zenith$lightY == this.y
         && this.zenith$lightZ == this.z) {
         var2.setReturnValue(this.zenith$light);
      }
   }

   @Inject(method = "getBrightness(F)I", at = @At("RETURN"))
   private void zenith$storeLight(float var1, CallbackInfoReturnable<Integer> var2) {
      if (I11IlIIlI11l111lIIlIl1lIl.Ih) {
         this.zenith$light = var2.getReturnValueI();
         this.zenith$lightTime = this.world.getTime();
         this.zenith$lightX = this.x;
         this.zenith$lightY = this.y;
         this.zenith$lightZ = this.z;
      }
   }

   @ModifyExpressionValue(
      method = "move(DDD)zoomSetting",
      at = @At(value = "FIELD", target = "Lnet/minecraft/client/particle/Particle;collidesWithWorld:Z", opcode = 180)
   )
   private boolean zenith$cheapPhysics(boolean var1) {
      if (var1 && I11IlIIlI11l111lIIlIl1lIl.Ii) {
         MixinOptParticle var2 = this;
         return !(var2 instanceof AscendingParticle) && !(var2 instanceof CampfireSmokeParticle) && !(var2 instanceof BubbleColumnUpParticle)
            ? lIlIlI1l11lI1ll1lIll1I.SkullItemFilter(this.x, this.y, this.z) <= I11IlIIlI11l111lIIlIl1lIl.IB
            : false;
      } else {
         return var1;
      }
   }
}
