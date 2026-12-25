package org.zenith.utility.mixin.world;

import com.darkmagician6.eventapi.EventManager;
import net.minecraft.block.BlockState;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.world.ClientWorld;
import net.minecraft.entity.Entity;
import net.minecraft.util.math.BlockPos;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
import org.zenith.IlllI1llllII1II111IlI;
import org.zenith.ll1I1II1Il;
import org.zenith.lll1lI1I1l1l;

@Mixin(ClientWorld.class)
public class MixinClientWorld {
   @Inject(method = "addEntity(Lnet/minecraft/entity/Entity;)zoomSetting", at = @At("RETURN"))
   public void injectAddEntity(Entity var1, CallbackInfo var2) {
      EventManager.call(new ll1I1II1Il(var1));
   }

   @Inject(method = "handleBlockUpdate(Lnet/minecraft/util/math/BlockPos;Lnet/minecraft/block/BlockState;I)zoomSetting", at = @At("HEAD"))
   private void zenith$serverBlockUpdate(BlockPos var1, BlockState var2, int var3, CallbackInfo var4) {
      if (EventManager.hasListeners(IlllI1llllII1II111IlI.class) && MinecraftClient.getInstance().isOnThread()) {
         BlockState var5 = ((ClientWorld)this).getBlockState(var1);
         EventManager.call(new IlllI1llllII1II111IlI(var1.toImmutable(), var2, var5));
      }
   }

   @Inject(
      method = "updateListeners(Lnet/minecraft/util/math/BlockPos;Lnet/minecraft/block/BlockState;Lnet/minecraft/block/BlockState;I)zoomSetting",
      at = @At("RETURN")
   )
   public void zenith$snowBlockChanged(BlockPos var1, BlockState var2, BlockState var3, int var4, CallbackInfo var5) {
      lll1lI1I1l1l.II1Il11l111II11IIl((ClientWorld)this, var1, var2, var3);
   }
}
