package org.zenith.utility.mixin.client_core;

import baritone.pathing.movement.CalculationContext;
import baritone.pathing.movement.MovementHelper;
import baritone.pathing.precompute.Ternary;
import net.minecraft.block.BlockState;
import net.minecraft.block.Blocks;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Unique;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;
import org.zenith.II1Il11l111II11IIl;
import org.zenith.Module;
import org.zenith.client.modules.impl.player.AutoMineFT;

@Mixin(value = MovementHelper.class, remap = false)
public interface MixinBaritoneMovementHelper {
   @Inject(method = "a(Lnet/minecraft/block/BlockState;)Lbaritone/pathing/precompute/Ternary;", at = @At("HEAD"), cancellable = true, require = 0)
   private static void zenith$walkThroughWeb(BlockState var0, CallbackInfoReturnable<Ternary> var1) {
      if (var0.getBlock() == Blocks.COBWEB && zenith$isAutoZamokEnabled()) {
         var1.setReturnValue(Ternary.a);
      }
   }

   @Inject(method = "b(Lnet/minecraft/block/BlockState;)Z", at = @At("HEAD"), cancellable = true, require = 0)
   private static void zenith$walkIntoWeb(BlockState var0, CallbackInfoReturnable<Boolean> var1) {
      if (var0.getBlock() == Blocks.COBWEB && zenith$isAutoZamokEnabled()) {
         var1.setReturnValue(false);
      }
   }

   @Inject(
      method = "a(Lbaritone/pathing/movement/CalculationContext;IIILnet/minecraft/block/BlockState;Z)D",
      at = @At("HEAD"),
      cancellable = true,
      require = 0
   )
   private static void zenith$mineBounds(
      CalculationContext var0, int var1, int var2, int var3, BlockState var4, boolean var5, CallbackInfoReturnable<Double> var6
   ) {
      if (!var4.isAir() && AutoMineFT.III1I11II11l1llIl.II1Il11l111II11IIl(var1, var2, var3, var4)) {
         var6.setReturnValue(1000000.0);
      }
   }

   @Unique
   private static boolean zenith$isAutoZamokEnabled() {
      Module var0 = II1Il11l111II11IIl.l1I1IlllIlI().l1IIl11lI().l1lI1IIlI1lI1l11I11IlII111("AutoZamok");
      return var0 != null && var0.isEnabled();
   }
}
