package com.viaversion.viafabricplus.injection.mixin.features.networking.disable_server_pinging;

import com.llamalad7.mixinextras.injector.v2.WrapWithCondition;
import com.llamalad7.mixinextras.injector.wrapoperation.Operation;
import com.llamalad7.mixinextras.injector.wrapoperation.WrapOperation;
import com.mojang.blaze3d.pipeline.RenderPipeline;
import com.viaversion.viafabricplus.injection.access.base.IServerData;
import com.viaversion.viafabricplus.protocoltranslator.ProtocolTranslator;
import com.viaversion.viafabricplus.settings.impl.DebugSettings;
import com.viaversion.viaversion.api.protocol.version.ProtocolVersion;
import java.util.List;
import java.util.concurrent.Future;
import java.util.concurrent.ThreadPoolExecutor;
import net.minecraft.class_2561;
import net.minecraft.class_2960;
import net.minecraft.class_327;
import net.minecraft.class_332;
import net.minecraft.class_5348;
import net.minecraft.class_5481;
import net.minecraft.class_642;
import net.minecraft.class_8573;
import net.minecraft.class_4267.class_4270;
import net.minecraft.class_642.class_9083;
import org.spongepowered.asm.mixin.Final;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Mutable;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.Unique;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.ModifyArg;
import org.spongepowered.asm.mixin.injection.Redirect;

@Mixin(class_4270.class)
public abstract class MixinServerSelectionList_OnlineServerEntry {
   @Shadow
   @Final
   private class_642 field_19120;
   @Mutable
   @Shadow
   @Final
   private class_8573 field_19123;
   @Unique
   private boolean viaFabricPlus$disableServerPinging = false;

   @WrapOperation(
      method = "method_25343",
      at = @At(value = "INVOKE", target = "Ljava/util/concurrent/ThreadPoolExecutor;submit(Ljava/lang/Runnable;)Ljava/util/concurrent/Future;")
   )
   private Future<?> disableServerPinging(ThreadPoolExecutor instance, Runnable runnable, Operation<Future<?>> original) {
      ProtocolVersion version = ((IServerData)this.field_19120).viaFabricPlus$forcedVersion();
      if (version == null) {
         version = ProtocolTranslator.getTargetVersion();
      }

      this.viaFabricPlus$disableServerPinging = DebugSettings.INSTANCE.disableServerPinging.isEnabled(version);
      if (this.viaFabricPlus$disableServerPinging) {
         this.field_19120.field_3760 = class_2561.method_30163(version.getName());
         return null;
      } else {
         return (Future<?>)original.call(new Object[]{instance, runnable});
      }
   }

   @Redirect(
      method = "method_25343",
      at = @At(value = "FIELD", target = "Lnet/minecraft/class_642$class_9083;field_47883:Lnet/minecraft/class_642$class_9083;")
   )
   private class_9083 disableServerPinging() {
      return this.viaFabricPlus$disableServerPinging ? this.field_19120.method_55825() : class_9083.field_47883;
   }

   @Redirect(method = "method_25343", at = @At(value = "INVOKE", target = "Lnet/minecraft/class_327;method_1728(Lnet/minecraft/class_5348;I)Ljava/util/List;"))
   private List<class_5481> disableServerPinging(class_327 instance, class_5348 text, int width) {
      return this.viaFabricPlus$disableServerPinging
         ? instance.method_1728(class_2561.method_30163(this.field_19120.field_3761), width)
         : instance.method_1728(text, width);
   }

   @ModifyArg(
      method = "method_25343",
      at = @At(value = "INVOKE", target = "Lnet/minecraft/class_332;method_27535(Lnet/minecraft/class_327;Lnet/minecraft/class_2561;III)V"),
      index = 2
   )
   private int disableServerPinging(int x) {
      if (this.viaFabricPlus$disableServerPinging) {
         x += 12;
      }

      return x;
   }

   @WrapWithCondition(
      method = "method_25343",
      at = @At(
         value = "INVOKE",
         target = "Lnet/minecraft/class_332;method_52706(Lcom/mojang/blaze3d/pipeline/RenderPipeline;Lnet/minecraft/class_2960;IIII)V",
         ordinal = 0
      )
   )
   private boolean disableServerPinging(class_332 instance, RenderPipeline pipeline, class_2960 sprite, int x, int y, int width, int height) {
      return !this.viaFabricPlus$disableServerPinging;
   }

   @WrapWithCondition(method = "method_25343", at = @At(value = "INVOKE", target = "Lnet/minecraft/class_332;method_71274(Ljava/util/List;II)V"))
   private boolean disableServerPinging(class_332 instance, List<class_5481> text, int x, int y) {
      return !this.viaFabricPlus$disableServerPinging;
   }

   @Redirect(method = "method_25343", at = @At(value = "INVOKE", target = "Lnet/minecraft/class_8573;method_52201()Lnet/minecraft/class_2960;"))
   private class_2960 disableServerPinging(class_8573 instance) {
      return this.viaFabricPlus$disableServerPinging ? class_8573.field_44933 : this.field_19123.method_52201();
   }

   @WrapWithCondition(method = "method_25343", at = @At(value = "INVOKE", target = "Lnet/minecraft/class_332;method_71276(Lnet/minecraft/class_2561;II)V"))
   private boolean disableServerPinging(class_332 instance, class_2561 text, int x, int y) {
      return !this.viaFabricPlus$disableServerPinging;
   }
}
