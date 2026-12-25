package org.zenith.utility.mixin.client_core;

import com.darkmagician6.eventapi.EventManager;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.network.ClientPlayerEntity;
import net.minecraft.client.network.ClientPlayerInteractionManager;
import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.screen.slot.SlotActionType;
import net.minecraft.util.ActionResult;
import net.minecraft.util.Hand;
import net.minecraft.util.hit.BlockHitResult;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.Direction;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Unique;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;
import org.zenith.II1IIIII1ll1IIIl1lI1l1IIlI1I;
import org.zenith.II1Il11l111II11IIl;
import org.zenith.IlllI1l1llII1II1II1llllII1I1l;
import org.zenith.lIllI1IlIlIlII1I1;
import org.zenith.ll11II1I1l1;
import org.zenith.lllIl11lIl1l1l1l1;
import org.zenith.client.modules.impl.movement.Spider;

@Mixin(ClientPlayerInteractionManager.class)
public class MixinClientPlayerInteractionManager {
   @Unique
   float safeYaw;
   @Unique
   float safePitch;

   @Inject(method = "syncSelectedSlot()zoomSetting", at = @At("HEAD"), cancellable = true)
   private void zenith$blockHotbarSync(CallbackInfo var1) {
      if (Spider.II11I1I11lIlllI11IlI1IIII.IIllII1lII1l1lI11lIl1ll()) {
         var1.cancel();
      }
   }

   @Inject(
      method = "clickSlot(IIILnet/minecraft/screen/slot/SlotActionType;Lnet/minecraft/entity/player/PlayerEntity;)zoomSetting",
      at = @At("HEAD"),
      cancellable = true
   )
   public void clickSlotHook(int var1, int var2, int var3, SlotActionType var4, PlayerEntity var5, CallbackInfo var6) {
      lIllI1IlIlIlII1I1 var7 = new lIllI1IlIlIlII1I1(var1, var2, var3, var4);
      EventManager.call(var7);
      if (var7.isCancelled()) {
         var6.cancel();
      }
   }

   @Inject(method = "attackBlock(Lnet/minecraft/util/math/BlockPos;Lnet/minecraft/util/math/Direction;)Z", at = @At("HEAD"), cancellable = true)
   private void injectBlockAttack(BlockPos var1, Direction var2, CallbackInfoReturnable<Boolean> var3) {
      lllIl11lIl1l1l1l1 var4 = new lllIl11lIl1l1l1l1(var1, var2);
      EventManager.call(var4);
      if (var4.isCancelled()) {
         var3.setReturnValue(false);
      }
   }

   @Inject(
      method = "updateBlockBreakingProgress(Lnet/minecraft/util/math/BlockPos;Lnet/minecraft/util/math/Direction;)Z",
      at = @At("HEAD"),
      cancellable = true
   )
   private void injectBlockBreaking(BlockPos var1, Direction var2, CallbackInfoReturnable<Boolean> var3) {
      ll11II1I1l1 var4 = new ll11II1I1l1(var1, var2);
      EventManager.call(var4);
      if (var4.isCancelled()) {
         var3.setReturnValue(false);
      }
   }

   @Inject(method = "interactItem(Lnet/minecraft/entity/player/PlayerEntity;Lnet/minecraft/util/Hand;)Lnet/minecraft/util/ActionResult;", at = @At("HEAD"))
   private void interact(PlayerEntity var1, Hand var2, CallbackInfoReturnable<ActionResult> var3) {
      if (II1Il11l111II11IIl.l1I1IlllIlI().PotionItemFilter().II1lllll1Il1Il11II() != null && MinecraftClient.getInstance().player != null) {
         this.safeYaw = MinecraftClient.getInstance().player.getYaw();
         this.safePitch = MinecraftClient.getInstance().player.getPitch();
         MinecraftClient.getInstance().player.setYaw(II1Il11l111II11IIl.l1I1IlllIlI().PotionItemFilter().II1lllll1Il1Il11II().I1lIlI1lI11I1lIIII());
         MinecraftClient.getInstance().player.setPitch(II1Il11l111II11IIl.l1I1IlllIlI().PotionItemFilter().II1lllll1Il1Il11II().lIl11l1I1lllI1I1l());
      }

      EventManager.call(new IlllI1l1llII1II1II1llllII1I1l());
   }

   @Inject(method = "interactItem(Lnet/minecraft/entity/player/PlayerEntity;Lnet/minecraft/util/Hand;)Lnet/minecraft/util/ActionResult;", at = @At("RETURN"))
   private void interact2(PlayerEntity var1, Hand var2, CallbackInfoReturnable<ActionResult> var3) {
      if (II1Il11l111II11IIl.l1I1IlllIlI().PotionItemFilter().II1lllll1Il1Il11II() != null && MinecraftClient.getInstance().player != null) {
         MinecraftClient.getInstance().player.setYaw(this.safeYaw);
         MinecraftClient.getInstance().player.setPitch(this.safePitch);
      }
   }

   @Inject(
      method = "interactBlock(Lnet/minecraft/client/network/ClientPlayerEntity;Lnet/minecraft/util/Hand;Lnet/minecraft/util/hit/BlockHitResult;)Lnet/minecraft/util/ActionResult;",
      at = @At("HEAD"),
      cancellable = true
   )
   private void interactBlock(ClientPlayerEntity var1, Hand var2, BlockHitResult var3, CallbackInfoReturnable<ActionResult> var4) {
      II1IIIII1ll1IIIl1lI1l1IIlI1I var5 = new II1IIIII1ll1IIIl1lI1l1IIlI1I();
      EventManager.call(var5);
      if (var5.isCancelled()) {
         var4.setReturnValue(ActionResult.FAIL);
      }
   }
}
