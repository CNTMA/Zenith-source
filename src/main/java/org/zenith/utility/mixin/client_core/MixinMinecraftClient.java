package org.zenith.utility.mixin.client_core;

import com.darkmagician6.eventapi.EventManager;
import com.llamalad7.mixinextras.injector.ModifyReturnValue;
import com.llamalad7.mixinextras.injector.v2.WrapWithCondition;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.gui.screen.Screen;
import net.minecraft.client.gui.screen.TitleScreen;
import net.minecraft.client.network.ClientPlayNetworkHandler;
import net.minecraft.client.network.ClientPlayerEntity;
import net.minecraft.client.network.ClientPlayerInteractionManager;
import net.minecraft.client.option.GameOptions;
import net.minecraft.client.render.GameRenderer;
import net.minecraft.client.render.RenderTickCounter.Dynamic;
import net.minecraft.client.util.Window;
import net.minecraft.client.world.ClientWorld;
import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.network.packet.Packet;
import net.minecraft.util.ActionResult;
import net.minecraft.util.Hand;
import net.minecraft.util.Util;
import net.minecraft.util.ActionResult.Success;
import net.minecraft.util.ActionResult.SwingSource;
import org.jetbrains.annotations.Nullable;
import org.spongepowered.asm.mixin.Final;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.Unique;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.ModifyArg;
import org.spongepowered.asm.mixin.injection.ModifyVariable;
import org.spongepowered.asm.mixin.injection.Redirect;
import org.spongepowered.asm.mixin.injection.At.Shift;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
import org.zenith.I111lIlIIll1III1IIII1;
import org.zenith.PreRenderTickEvent;
import org.zenith.II1I1Il1II1llIIIlIl11lll;
import org.zenith.II1Il11l111II11IIl;
import org.zenith.Il1II11111lIl1l1lllllllI11I;
import org.zenith.IlII1111lllIlllIlllII;
import org.zenith.MojangApi;
import org.zenith.l1I1IlIlI11III1l111IllI11llIll;
import org.zenith.RenderTickEvent;
import org.zenith.l1IlI1lll;
import org.zenith.EventSetScreen;
import org.zenith.ClientTickEvent;
import org.zenith.lII11l11I1lIl11II11II1Il1lll;
import org.zenith.PostRenderTickEvent;
import org.zenith.ll1IIIII1I11l11;
import org.zenith.lllll1l1I11I1Il1111IIl1I111I;
import org.zenith.base.font.HintedText;
import org.zenith.client.modules.impl.combat.CrystalAura;
import org.zenith.client.modules.impl.misc.NoInteract;
import org.zenith.client.modules.impl.player.AutoMine;
import org.zenith.client.modules.impl.player.AutoMineFT;
import org.zenith.client.modules.impl.player.Nuker;

@Mixin(MinecraftClient.class)
public abstract class MixinMinecraftClient {
   @Shadow
   @Final
   private Window window;
   @Shadow
   @Nullable
   public ClientPlayerEntity player;
   @Shadow
   @Nullable
   public ClientWorld world;
   @Shadow
   @Nullable
   public ClientPlayerInteractionManager interactionManager;
   @Shadow
   @Final
   public GameRenderer gameRenderer;
   @Shadow
   public int itemUseCooldown;
   @Shadow
   @Final
   public GameOptions options;
   @Shadow
   @Nullable
   public Screen currentScreen;
   @Shadow
   @Final
   private Dynamic renderTickCounter;
   @Shadow
   private volatile boolean paused;
   @Unique
   private final Dynamic zenith$renderTickCounter = new Dynamic(40.0F, 0L, this::getTargetMillisPerTick);

   @Shadow
   public abstract Window getWindow();

   @Shadow
   protected abstract void doItemUse();

   @Shadow
   protected abstract boolean shouldTick();

   @Shadow
   protected abstract float getTargetMillisPerTick(float var1);

   @ModifyVariable(method = "setScreen(Lnet/minecraft/client/gui/screen/Screen;)zoomSetting", at = @At("HEAD"), argsOnly = true)
   private Screen zenith$replaceScreen(Screen var1) {
      if (var1 instanceof TitleScreen) {
      }

      return var1;
   }

   @Inject(method = "render(Z)zoomSetting", at = @At(value = "INVOKE", target = "Lnet/minecraft/client/MinecraftClient;runTasks()zoomSetting", shift = Shift.BEFORE))
   private void hookPacketProcess(boolean var1, CallbackInfo var2) {
      EventManager.call(new PreRenderTickEvent());
      int var3 = this.zenith$renderTickCounter.beginRenderTick(Util.getMeasuringTimeMs(), true);

      for (int var4 = 0; var4 < Math.min(10, var3); var4++) {
         EventManager.call(new RenderTickEvent());
      }
   }

   @Inject(method = "render(Z)zoomSetting", at = @At(value = "INVOKE", target = "Lnet/minecraft/client/MinecraftClient;runTasks()zoomSetting", shift = Shift.AFTER))
   private void hookPacketsApplied(boolean var1, CallbackInfo var2) {
      if (EventManager.hasListeners(PostRenderTickEvent.class)) {
         EventManager.call(new PostRenderTickEvent());
      }
   }

   @Inject(
      method = "render(Z)zoomSetting",
      at = @At(value = "INVOKE", target = "Lnet/minecraft/client/render/RenderTickCounter$Dynamic;setTickFrozen(Z)zoomSetting", shift = Shift.AFTER)
   )
   private void hookTickRender(boolean var1, CallbackInfo var2) {
      this.zenith$renderTickCounter.tick(this.paused);
      this.zenith$renderTickCounter.setTickFrozen(!this.shouldTick());
   }

   @Inject(method = "tick()zoomSetting", at = @At("HEAD"))
   private void hookTickEvent(CallbackInfo var1) {
      MojangApi.IllI1l1l1((MinecraftClient)this);
      EventManager.call(new ClientTickEvent());
   }

   @Inject(at = @At("HEAD"), method = "close()zoomSetting")
   private void stop(CallbackInfo var1) {
      II1Il11l111II11IIl.l1I1IlllIlI().shutdown();
   }

   @Inject(method = "handleInputEvents()zoomSetting", at = @At("HEAD"), cancellable = true)
   private void zenith$skipInputWithoutPlayer(CallbackInfo var1) {
      if (this.player == null || this.interactionManager == null) {
         var1.cancel();
      }
   }

   @Redirect(
      method = "handleInputEvents()zoomSetting",
      at = @At(
         value = "INVOKE",
         target = "Lnet/minecraft/client/network/ClientPlayNetworkHandler;sendPacket(Lnet/minecraft/network/packet/Packet;)zoomSetting",
         ordinal = 0
      )
   )
   public void injectHandleInputEventss(ClientPlayNetworkHandler var1, Packet var2) {
      l1IlI1lll var3 = new l1IlI1lll();
      EventManager.call(var3);
      if (!var3.isCancelled()) {
         var1.sendPacket(var2);
      }
   }

   @Redirect(
      method = "handleInputEvents()zoomSetting",
      at = @At(
         value = "INVOKE",
         target = "Lnet/minecraft/client/network/ClientPlayerInteractionManager;stopUsingItem(Lnet/minecraft/entity/player/PlayerEntity;)zoomSetting",
         ordinal = 0
      )
   )
   public void injectHandleInputEventsss(ClientPlayerInteractionManager var1, PlayerEntity var2) {
      lII11l11I1lIl11II11II1Il1lll var3 = new lII11l11I1lIl11II11II1Il1lll();
      EventManager.call(var3);
      if (!var3.isCancelled()) {
         var1.stopUsingItem(var2);
      }
   }

   @Inject(
      method = "tick()zoomSetting",
      at = @At(value = "FIELD", target = "Lnet/minecraft/client/MinecraftClient;overlay:Lnet/minecraft/client/gui/screen/Overlay;", opcode = 180, ordinal = 2)
   )
   public void injectHandleInputEvents(CallbackInfo var1) {
      EventManager.call(new I111lIlIIll1III1IIII1());
      l1IlI1lll var2 = new l1IlI1lll();
      EventManager.call(var2);
      if (!var2.isCancelled()) {
         Il1II11111lIl1l1lllllllI11I var3 = new Il1II11111lIl1l1lllllllI11I();
         EventManager.call(var3);
      }
   }

   @ModifyArg(method = "handleInputEvents()zoomSetting", at = @At(value = "INVOKE", target = "Lnet/minecraft/client/MinecraftClient;handleBlockBreaking(Z)zoomSetting"))
   private boolean zenith$autoMineHoldAttack(boolean var1) {
      return var1 || AutoMine.Il1I11I1111IIIlIIlI.lIlIl1IIlIllII11IIIlI() && !CrystalAura.lllI1ll1IlI1l1111IlIlII.III1I1Il1I1l1I1();
   }

   @WrapWithCondition(
      method = "handleBlockBreaking(Z)zoomSetting",
      at = @At(value = "INVOKE", target = "Lnet/minecraft/client/network/ClientPlayerInteractionManager;cancelBlockBreaking()zoomSetting")
   )
   private boolean zenith$keepAuraDig(ClientPlayerInteractionManager var1) {
      return !CrystalAura.lllI1ll1IlI1l1111IlIlII.III1I1Il1I1l1I1()
         && !Nuker.l1I1IIl11ll11IllllIIIl.III1I1Il1I1l1I1()
         && !AutoMineFT.III1I11II11l1llIl.III1I1Il1I1l1I1();
   }

   @ModifyReturnValue(method = "getTargetMillisPerTick(F)F", at = @At("RETURN"))
   private float zenith$applyTimerSpeed(float var1) {
      float var2 = lllll1l1I11I1Il1111IIl1I111I.llIIl1111l();
      return var2 == 1.0F ? var1 : var1 / var2;
   }

   @Inject(method = "doItemUse()zoomSetting", at = @At(value = "INVOKE", target = "Lnet/minecraft/util/Hand;values()[Lnet/minecraft/util/Hand;"), cancellable = true)
   public void doItemUseHook(CallbackInfo var1) {
      if (this.player != null && this.interactionManager != null) {
         l1IlI1lll var2 = new l1IlI1lll();
         EventManager.call(var2);
         if (var2.isCancelled()) {
            var1.cancel();
         } else {
            if (NoInteract.IlIllIlII1lllIll11.isEnabled()) {
               for (Hand var6 : Hand.values()) {
                  if (!this.player.getStackInHand(var6).isEmpty()) {
                     ActionResult var7 = this.interactionManager.interactItem(this.player, var6);
                     if (var7.isAccepted()) {
                        if (var7 instanceof Success var8 && var8.swingSource().equals(SwingSource.CLIENT)) {
                           this.player.swingHand(var6);
                        }

                        this.gameRenderer.firstPersonRenderer.resetEquipProgress(var6);
                        var1.cancel();
                        return;
                     }
                  }
               }
            }
         }
      } else {
         var1.cancel();
      }
   }

   @Inject(
      method = "handleInputEvents()zoomSetting",
      at = @At(value = "INVOKE", target = "Lnet/minecraft/client/network/ClientPlayerEntity;getInventory()Lnet/minecraft/entity/player/PlayerInventory;"),
      cancellable = true
   )
   public void handleInputEventsHook(CallbackInfo var1) {
      IlII1111lllIlllIlllII var2 = new IlII1111lllIlllIlllII();
      EventManager.call(var2);
      if (var2.isCancelled()) {
         var1.cancel();
      }
   }

   @Inject(method = "onResolutionChanged()zoomSetting", at = @At("TAIL"))
   private void captureResize(CallbackInfo var1) {
      II1Il11l111II11IIl.l1I1IlllIlI().l1l1I1I1II1Il1l1lI().IllllII1llllII1l1();
      ll1IIIII1I11l11.Il1lIl1llIl1();
   }

   @Inject(method = "render(Z)zoomSetting", at = @At(value = "INVOKE", target = "Lnet/minecraft/client/gl/Framebuffer;blitToScreen()zoomSetting", shift = Shift.BEFORE))
   private void captureRessize(boolean var1, CallbackInfo var2) {
      l1I1IlIlI11III1l111IllI11llIll.II1II1IlI1l111l1IIIlIIllI11I();
      II1I1Il1II1llIIIlIl11lll.endFrame();
      HintedText.endFrame();
      II1Il11l111II11IIl.l1I1IlllIlI().l1l1I1I1II1Il1l1lI().lll1II1IIII1111IIl111Il1II1I1();
   }

   @ModifyVariable(method = "setScreen(Lnet/minecraft/client/gui/screen/Screen;)zoomSetting", at = @At("HEAD"), argsOnly = true)
   private Screen mixin$modifySetScreenArg(Screen var1) {
      EventSetScreen var2 = new EventSetScreen(var1);
      EventManager.call(var2);
      return var2.l111l1IllIlI1l1();
   }
}
