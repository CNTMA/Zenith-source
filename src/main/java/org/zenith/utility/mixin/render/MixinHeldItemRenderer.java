package org.zenith.utility.mixin.render;

import com.darkmagician6.eventapi.EventManager;
import com.llamalad7.mixinextras.injector.wrapoperation.Operation;
import com.llamalad7.mixinextras.injector.wrapoperation.WrapOperation;
import com.llamalad7.mixinextras.sugar.Local;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.network.AbstractClientPlayerEntity;
import net.minecraft.client.network.ClientPlayerEntity;
import net.minecraft.client.render.VertexConsumerProvider.Immediate;
import net.minecraft.client.render.command.OrderedRenderCommandQueue;
import net.minecraft.client.render.item.HeldItemRenderer;
import net.minecraft.client.util.math.MatrixStack;
import net.minecraft.component.DataComponentTypes;
import net.minecraft.item.ItemStack;
import net.minecraft.util.Arm;
import net.minecraft.util.Hand;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.ModifyVariable;
import org.spongepowered.asm.mixin.injection.Redirect;
import org.spongepowered.asm.mixin.injection.At.Shift;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
import org.zenith.RenderState;
import org.zenith.II1l11Il1I1I;
import org.zenith.lllIlIlI1lI1111l;
import org.zenith.client.modules.impl.player.AutoFarmRW;
import org.zenith.client.modules.impl.render.Cigarette;
import org.zenith.client.modules.impl.render.HandFire;
import org.zenith.client.modules.impl.render.SwingAnimation;
import org.zenith.client.modules.impl.render.ViewModel;

@Mixin(HeldItemRenderer.class)
public abstract class MixinHeldItemRenderer {
   @Shadow
   protected abstract void swingArm(float var1, MatrixStack var2, int var3, Arm var4);

   @Inject(
      method = "renderItem(FLnet/minecraft/client/util/math/MatrixStack;Lnet/minecraft/client/render/command/OrderedRenderCommandQueue;Lnet/minecraft/client/network/ClientPlayerEntity;I)zoomSetting",
      at = @At("HEAD")
   )
   private void handFireBeginFrame(float var1, MatrixStack var2, OrderedRenderCommandQueue var3, ClientPlayerEntity var4, int var5, CallbackInfo var6) {
      HandFire var7 = HandFire.fV;
      if (var7.IlIIl11l1l1lllII1II1II1I111Il()) {
         var7.I1I1II111Il1IlII1I1Il();
      }
   }

   @Inject(
      method = "renderItem(FLnet/minecraft/client/util/math/MatrixStack;Lnet/minecraft/client/render/command/OrderedRenderCommandQueue;Lnet/minecraft/client/network/ClientPlayerEntity;I)zoomSetting",
      at = @At("TAIL")
   )
   private void handFireEndFrame(float var1, MatrixStack var2, OrderedRenderCommandQueue var3, ClientPlayerEntity var4, int var5, CallbackInfo var6) {
      HandFire var7 = HandFire.fV;
      if (var7.IlIIl11l1l1lllII1II1II1I111Il()) {
         var7.Il1IIl11l1I11ll();
      }
   }

   @ModifyVariable(
      method = "renderFirstPersonItem(Lnet/minecraft/client/network/AbstractClientPlayerEntity;FFLnet/minecraft/util/Hand;FLnet/minecraft/item/ItemStack;FLnet/minecraft/client/util/math/MatrixStack;Lnet/minecraft/client/render/command/OrderedRenderCommandQueue;I)zoomSetting",
      at = @At("HEAD"),
      argsOnly = true,
      ordinal = 2
   )
   private float zenith$hideHarvestSwing(float var1) {
      return AutoFarmRW.isHarvesting() ? 0.0F : var1;
   }

   @Inject(
      method = "renderFirstPersonItem(Lnet/minecraft/client/network/AbstractClientPlayerEntity;FFLnet/minecraft/util/Hand;FLnet/minecraft/item/ItemStack;FLnet/minecraft/client/util/math/MatrixStack;Lnet/minecraft/client/render/command/OrderedRenderCommandQueue;I)zoomSetting",
      at = @At(
         value = "INVOKE",
         target = "Lnet/minecraft/client/render/item/HeldItemRenderer;renderItem(Lnet/minecraft/entity/LivingEntity;Lnet/minecraft/item/ItemStack;Lnet/minecraft/item/ItemDisplayContext;Lnet/minecraft/client/util/math/MatrixStack;Lnet/minecraft/client/render/command/OrderedRenderCommandQueue;I)zoomSetting",
         ordinal = 0
      )
   )
   public void injectBeforeRenderCrossBowItem(
      AbstractClientPlayerEntity var1,
      float var2,
      float var3,
      Hand var4,
      float var5,
      ItemStack var6,
      float var7,
      MatrixStack var8,
      OrderedRenderCommandQueue var9,
      int var10,
      CallbackInfo var11
   ) {
      ViewModel var12 = ViewModel.lZ;
      if (var12.isEnabled()) {
         boolean var13 = var4 == Hand.MAIN_HAND;
         Arm var14 = var13 ? var1.getMainArm() : var1.getMainArm().getOpposite();
         var12.II1Il11l111II11IIl(var8, var14);
      }
   }

   @Inject(
      method = "renderFirstPersonItem(Lnet/minecraft/client/network/AbstractClientPlayerEntity;FFLnet/minecraft/util/Hand;FLnet/minecraft/item/ItemStack;FLnet/minecraft/client/util/math/MatrixStack;Lnet/minecraft/client/render/command/OrderedRenderCommandQueue;I)zoomSetting",
      at = @At(
         value = "INVOKE",
         target = "Lnet/minecraft/client/render/item/HeldItemRenderer;renderItem(Lnet/minecraft/entity/LivingEntity;Lnet/minecraft/item/ItemStack;Lnet/minecraft/item/ItemDisplayContext;Lnet/minecraft/client/util/math/MatrixStack;Lnet/minecraft/client/render/command/OrderedRenderCommandQueue;I)zoomSetting",
         ordinal = 1
      )
   )
   public void injectBeforeRenderItem(
      AbstractClientPlayerEntity var1,
      float var2,
      float var3,
      Hand var4,
      float var5,
      ItemStack var6,
      float var7,
      MatrixStack var8,
      OrderedRenderCommandQueue var9,
      int var10,
      CallbackInfo var11
   ) {
      ViewModel var12 = ViewModel.lZ;
      if (var12.isEnabled()) {
         boolean var13 = var4 == Hand.MAIN_HAND;
         Arm var14 = var13 ? var1.getMainArm() : var1.getMainArm().getOpposite();
         var12.II1Il11l111II11IIl(var8, var14);
      }
   }

   @Inject(
      method = "renderFirstPersonItem(Lnet/minecraft/client/network/AbstractClientPlayerEntity;FFLnet/minecraft/util/Hand;FLnet/minecraft/item/ItemStack;FLnet/minecraft/client/util/math/MatrixStack;Lnet/minecraft/client/render/command/OrderedRenderCommandQueue;I)zoomSetting",
      at = @At(value = "INVOKE", target = "Lnet/minecraft/client/util/math/MatrixStack;push()zoomSetting", shift = Shift.AFTER, ordinal = 0)
   )
   public void injectAfterMatrixPushHandPosition(
      AbstractClientPlayerEntity var1,
      float var2,
      float var3,
      Hand var4,
      float var5,
      ItemStack var6,
      float var7,
      MatrixStack var8,
      OrderedRenderCommandQueue var9,
      int var10,
      CallbackInfo var11
   ) {
      ViewModel var12 = ViewModel.lZ;
      if (var12.isEnabled() && !var6.isEmpty() && !var6.contains(DataComponentTypes.MAP_ID)) {
         boolean var13 = var4 == Hand.MAIN_HAND;
         Arm var14 = var13 ? var1.getMainArm() : var1.getMainArm().getOpposite();
         var12.l1I1IlllIlI(var8, var14);
      }
   }

   @Redirect(
      method = "renderFirstPersonItem(Lnet/minecraft/client/network/AbstractClientPlayerEntity;FFLnet/minecraft/util/Hand;FLnet/minecraft/item/ItemStack;FLnet/minecraft/client/util/math/MatrixStack;Lnet/minecraft/client/render/command/OrderedRenderCommandQueue;I)zoomSetting",
      at = @At(
         value = "INVOKE",
         target = "Lnet/minecraft/client/render/item/HeldItemRenderer;swingArm(FLnet/minecraft/client/util/math/MatrixStack;ILnet/minecraft/util/Arm;)zoomSetting",
         ordinal = 2
      )
   )
   public void redirectSwingArmForCustomAnim(
      HeldItemRenderer var1, float var2, MatrixStack var3, int var4, Arm var5, @Local(argsOnly = true, ordinal = 3) float var6
   ) {
      SwingAnimation var7 = SwingAnimation.ko;
      ClientPlayerEntity var8 = MinecraftClient.getInstance().player;
      if (var7.active() && var8 != null && var5 == var8.getMainArm()) {
         var7.II1Il11l111II11IIl(var3, var2, var6, var5);
      } else {
         this.swingArm(var2, var3, var4, var5);
      }
   }

   @WrapOperation(
      method = "renderItem(FLnet/minecraft/client/util/math/MatrixStack;Lnet/minecraft/client/render/command/OrderedRenderCommandQueue;Lnet/minecraft/client/network/ClientPlayerEntity;I)zoomSetting",
      at = @At(
         value = "INVOKE",
         target = "Lnet/minecraft/client/render/item/HeldItemRenderer;renderFirstPersonItem(Lnet/minecraft/client/network/AbstractClientPlayerEntity;FFLnet/minecraft/util/Hand;FLnet/minecraft/item/ItemStack;FLnet/minecraft/client/util/math/MatrixStack;Lnet/minecraft/client/render/command/OrderedRenderCommandQueue;I)zoomSetting"
      )
   )
   private void itemRenderHook(
      HeldItemRenderer var1,
      AbstractClientPlayerEntity var2,
      float var3,
      float var4,
      Hand var5,
      float var6,
      ItemStack var7,
      float var8,
      MatrixStack var9,
      OrderedRenderCommandQueue var10,
      int var11,
      Operation<Void> var12
   ) {
      II1l11Il1I1I var13 = new II1l11Il1I1I(var2, var7, var5);
      EventManager.call(var13);
      if (!Cigarette.II1Il11l111II11IIl(
         var1,
         var13.II1111llIIl1(),
         var13.IIlII11lll11I1IlllIlll1I11l11l(),
         var9,
         var10,
         var11,
         var10x -> var12.call(
            new Object[]{
               var1,
               var13.II1111llIIl1(),
               var3,
               var4,
               var13.IIlII11lll11I1IlllIlll1I11l11l(),
               var6,
               var13.l11Il1I1lI11l(),
               Math.max(var8, var10x),
               var9,
               var10,
               var11
            }
         )
      )) {
         HandFire var14 = HandFire.fV;
         if (var14.IlIIl11l1l1lllII1II1II1I111Il()) {
            var14.II1Il11l111II11IIl(
               var13.II1111llIIl1(),
               var3,
               var4,
               var13.IIlII11lll11I1IlllIlll1I11l11l(),
               var6,
               var13.l11Il1I1lI11l(),
               var8,
               var9,
               var10,
               var11,
               var9x -> {
                  if (!lllIlIlI1lI1111l.II1Il11l111II11IIl(var1, var13.II1111llIIl1(), var13.IIlII11lll11I1IlllIlll1I11l11l(), var9, var9x, var11)) {
                     var12.call(
                        new Object[]{
                           var1,
                           var13.II1111llIIl1(),
                           var3,
                           var4,
                           var13.IIlII11lll11I1IlllIlll1I11l11l(),
                           var6,
                           var13.l11Il1I1lI11l(),
                           var8,
                           var9,
                           var9x,
                           var11
                        }
                     );
                  }
               }
            );
         } else if (!lllIlIlI1lI1111l.II1Il11l111II11IIl(var1, var13.II1111llIIl1(), var13.IIlII11lll11I1IlllIlll1I11l11l(), var9, var10, var11)) {
            var12.call(
               new Object[]{
                  var1, var13.II1111llIIl1(), var3, var4, var13.IIlII11lll11I1IlllIlll1I11l11l(), var6, var13.l11Il1I1lI11l(), var8, var9, var10, var11
               }
            );
         }
      }
   }

   @WrapOperation(
      method = "renderItem(FLnet/minecraft/client/util/math/MatrixStack;Lnet/minecraft/client/render/command/OrderedRenderCommandQueue;Lnet/minecraft/client/network/ClientPlayerEntity;I)zoomSetting",
      at = @At(value = "INVOKE", target = "Lnet/minecraft/client/render/VertexConsumerProvider$Immediate;draw()zoomSetting")
   )
   private void handFireVanillaFlush(Immediate var1, Operation<Void> var2) {
      float var3 = HandFire.lIlII1IlIllI();
      if (!(var3 <= 0.0F)) {
         if (var3 >= 1.0F) {
            var2.call(new Object[]{var1});
         } else {
            RenderState.lllllll1ll11I();
            RenderState.Il1IIlI1II1lIl11();
            RenderState.IIlIlll11I1III1IIlIl111111ll(1.0F, 1.0F, 1.0F, var3);

            try {
               var2.call(new Object[]{var1});
            } finally {
               RenderState.IIlIlll11I1III1IIlIl111111ll(1.0F, 1.0F, 1.0F, 1.0F);
               RenderState.Il1IIlI1II1lIl11();
               RenderState.III11lIlI();
            }
         }
      }
   }
}
