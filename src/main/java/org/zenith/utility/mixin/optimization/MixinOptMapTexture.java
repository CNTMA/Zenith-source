package org.zenith.utility.mixin.optimization;

import com.llamalad7.mixinextras.injector.wrapoperation.Operation;
import com.llamalad7.mixinextras.injector.wrapoperation.WrapOperation;
import com.llamalad7.mixinextras.sugar.Local;
import java.util.function.Supplier;
import net.minecraft.client.texture.AbstractTexture;
import net.minecraft.client.texture.MapTextureManager;
import net.minecraft.client.texture.NativeImageBackedTexture;
import net.minecraft.client.texture.TextureManager;
import net.minecraft.item.map.MapState;
import net.minecraft.util.Identifier;
import org.jetbrains.annotations.Nullable;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.Unique;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
import org.zenith.I11IlIIlI11l111lIIlIl1lIl;
import org.zenith.I1III1llIIlII11;
import org.zenith.I1IIl1l1I;

@Mixin(targets = "net/minecraft/client/texture/MapTextureManager$MapTexture")
public abstract class MixinOptMapTexture implements I1III1llIIlII11.IllI1l1l1 {
   @Shadow
   private MapState state;
   @Shadow
   private boolean needsUpdate;
   @Unique
   private I1IIl1l1I.II1Il11l111II11IIl zenith$atlasSlot;

   @Nullable
   @Override
   public I1IIl1l1I.II1Il11l111II11IIl zenith$getAtlasSlot() {
      return this.zenith$atlasSlot;
   }

   @WrapOperation(
      method = "<init>(Lnet/minecraft/client/texture/MapTextureManager;ILnet/minecraft/item/map/MapState;)zoomSetting",
      at = @At(value = "NEW", target = "(Ljava/util/function/Supplier;IIZ)Lnet/minecraft/client/texture/NativeImageBackedTexture;")
   )
   private NativeImageBackedTexture zenith$allocateInAtlas(
      Supplier<String> var1, int var2, int var3, boolean var4, Operation<NativeImageBackedTexture> var5, @Local(argsOnly = true) MapTextureManager var6
   ) {
      if (I11IlIIlI11l111lIIlIl1lIl.Iy && var2 == 128 && var3 == 128 && var6 instanceof I1III1llIIlII11.II1Il11l111II11IIl var7) {
         I1IIl1l1I.II1Il11l111II11IIl var8 = var7.zenith$getAtlasPool().l1I1IlllIlI(var7.zenith$getTextureManager());
         if (var8 != null) {
            this.zenith$atlasSlot = var8;
            return null;
         }
      }

      return (NativeImageBackedTexture)var5.call(new Object[]{var1, var2, var3, var4});
   }

   @WrapOperation(
      method = "<init>(Lnet/minecraft/client/texture/MapTextureManager;ILnet/minecraft/item/map/MapState;)zoomSetting",
      at = @At(value = "INVOKE", target = "Lnet/minecraft/util/Identifier;ofVanilla(Ljava/lang/String;)Lnet/minecraft/util/Identifier;")
   )
   private Identifier zenith$atlasTextureId(String var1, Operation<Identifier> var2) {
      return this.zenith$atlasSlot != null ? this.zenith$atlasSlot.l1lIlI1Il1lII1IlI() : (Identifier)var2.call(new Object[]{var1});
   }

   @WrapOperation(
      method = "<init>(Lnet/minecraft/client/texture/MapTextureManager;ILnet/minecraft/item/map/MapState;)zoomSetting",
      at = @At(
         value = "INVOKE",
         target = "Lnet/minecraft/client/texture/TextureManager;registerTexture(Lnet/minecraft/util/Identifier;Lnet/minecraft/client/texture/AbstractTexture;)zoomSetting"
      )
   )
   private void zenith$skipRegister(TextureManager var1, Identifier var2, AbstractTexture var3, Operation<Void> var4) {
      if (this.zenith$atlasSlot == null) {
         var4.call(new Object[]{var1, var2, var3});
      }
   }

   @Inject(method = "updateTexture()zoomSetting", at = @At("HEAD"), cancellable = true)
   private void zenith$updateAtlas(CallbackInfo var1) {
      I1IIl1l1I.II1Il11l111II11IIl var2 = this.zenith$atlasSlot;
      if (var2 != null) {
         var1.cancel();
         if (this.needsUpdate) {
            var2.I1ll1IIl1I11lIlIll1I().II1Il11l111II11IIl(var2.IlIl1lll1Il11I1Illll1IIl(), var2.I11IIll1l1I1I1Il1I1(), this.state.colors);
            this.needsUpdate = false;
         }
      }
   }

   @Inject(method = "close()zoomSetting", at = @At("HEAD"), cancellable = true)
   private void zenith$keepAtlas(CallbackInfo var1) {
      if (this.zenith$atlasSlot != null) {
         var1.cancel();
      }
   }
}
