package org.zenith.base.figura.mixin.render;

import com.mojang.authlib.GameProfile;
import java.util.UUID;
import net.minecraft.class_11659;
import net.minecraft.class_11972;
import net.minecraft.class_12075;
import net.minecraft.class_243;
import net.minecraft.class_2631;
import net.minecraft.class_4587;
import net.minecraft.class_836;
import net.minecraft.class_9296;
import net.minecraft.class_11683.class_11792;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
import org.zenith.base.figura.avatar.Avatar;
import org.zenith.base.figura.avatar.AvatarManager;
import org.zenith.base.figura.ducks.FiguraSkullStateExtension;
import org.zenith.base.figura.lua.api.world.BlockStateAPI;

@Mixin(class_836.class)
public abstract class SkullBlockEntityRendererMixin {
   @Inject(
      method = "method_74386(Lnet/minecraft/class_2631;Lnet/minecraft/class_11972;FLnet/minecraft/class_243;Lnet/minecraft/class_11683$class_11792;)V",
      at = @At("TAIL")
   )
   private void figura$captureOwner(class_2631 skull, class_11972 state, float tickDelta, class_243 camera, class_11792 crumbling, CallbackInfo ci) {
      class_9296 profile = skull.method_11334();
      UUID owner = null;
      if (profile != null) {
         GameProfile gameProfile = profile.method_73313();
         owner = gameProfile == null ? null : gameProfile.id();
      }

      ((FiguraSkullStateExtension)state).figura$setOwner(owner);
   }

   @Inject(
      method = "method_3577(Lnet/minecraft/class_11972;Lnet/minecraft/class_4587;Lnet/minecraft/class_11659;Lnet/minecraft/class_12075;)V",
      at = @At("HEAD"),
      cancellable = true
   )
   private void figura$renderSkullBlock(class_11972 state, class_4587 matrices, class_11659 queue, class_12075 camera, CallbackInfo ci) {
      UUID owner = ((FiguraSkullStateExtension)state).figura$getOwner();
      if (owner != null) {
         BlockStateAPI block = new BlockStateAPI(state.field_62674, state.field_62673);
         boolean replaced = false;

         for (Avatar avatar : AvatarManager.getAvatars(owner)) {
            replaced |= avatar.skullRenderEvent(1.0F, block, null, null, "BLOCK");
            replaced |= avatar.skullRender(matrices, queue, state.field_62676, state.field_62746, state.field_62747);
         }

         if (replaced) {
            ci.cancel();
         }
      }
   }
}
