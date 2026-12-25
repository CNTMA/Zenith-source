package org.zenith.utility.mixin.render;

import java.util.List;
import java.util.Optional;
import net.minecraft.client.texture.NativeImage;
import net.minecraft.client.texture.SpriteContents;
import net.minecraft.client.texture.SpriteDimensions;
import net.minecraft.util.Identifier;
import org.spongepowered.asm.mixin.Final;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.Unique;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
import org.zenith.III1Illl11III1II11IlIll1III;
import org.zenith.l1IllI1lII1111II1III1lllII;

@Mixin(SpriteContents.class)
public abstract class MixinSpriteContents implements III1Illl11III1II11IlIll1III {
   @Shadow
   @Final
   private NativeImage image;
   @Shadow
   NativeImage[] mipmapLevelsImages;
   @Unique
   private NativeImage zenith$plain;
   @Unique
   private NativeImage zenith$snowy;
   @Unique
   private boolean zenith$snowShown;

   @Shadow
   public abstract boolean isAnimated();

   @Shadow
   public abstract void generateMipmaps(int var1);

   @Inject(
      method = "<init>(Lnet/minecraft/util/Identifier;Lnet/minecraft/client/texture/SpriteDimensions;Lnet/minecraft/client/texture/NativeImage;Ljava/util/Optional;Ljava/util/List;Ljava/util/Optional;)zoomSetting",
      at = @At("RETURN")
   )
   private void zenith$snowCap(Identifier var1, SpriteDimensions var2, NativeImage var3, Optional<?> var4, List<?> var5, Optional<?> var6, CallbackInfo var7) {
      if (!this.isAnimated() && l1IllI1lII1111II1III1lllII.Animation(var1)) {
         this.zenith$plain = zenith$copy(this.image);
         this.zenith$snowy = zenith$copy(this.image);
         l1IllI1lII1111II1III1lllII.l1I1IlllIlI(var1, this.zenith$snowy);
         if (l1IllI1lII1111II1III1lllII.enabled) {
            this.image.copyFrom(this.zenith$snowy);
            this.zenith$snowShown = true;
         }
      }
   }

   @Override
   public boolean zenith$showSnow(boolean var1, int var2) {
      if (this.zenith$plain != null && this.zenith$snowy != null && this.zenith$snowShown != var1) {
         this.image.copyFrom(var1 ? this.zenith$snowy : this.zenith$plain);
         NativeImage[] var3 = this.mipmapLevelsImages;

         for (int var4 = 1; var4 < var3.length; var4++) {
            if (var3[var4] != this.image) {
               var3[var4].close();
            }
         }

         this.mipmapLevelsImages = new NativeImage[]{this.image};
         this.generateMipmaps(var2);
         this.zenith$snowShown = var1;
         return true;
      } else {
         return false;
      }
   }

   @Inject(method = "close()zoomSetting", at = @At("TAIL"))
   private void zenith$closeSnow(CallbackInfo var1) {
      if (this.zenith$plain != null) {
         this.zenith$plain.close();
         this.zenith$plain = null;
      }

      if (this.zenith$snowy != null) {
         this.zenith$snowy.close();
         this.zenith$snowy = null;
      }
   }

   @Unique
   private static NativeImage zenith$copy(NativeImage var0) {
      NativeImage var1 = new NativeImage(var0.getFormat(), var0.getWidth(), var0.getHeight(), false);
      var1.copyFrom(var0);
      return var1;
   }
}
