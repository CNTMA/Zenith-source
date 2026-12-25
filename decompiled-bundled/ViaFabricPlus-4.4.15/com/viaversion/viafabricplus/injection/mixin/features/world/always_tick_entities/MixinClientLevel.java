package com.viaversion.viafabricplus.injection.mixin.features.world.always_tick_entities;

import com.llamalad7.mixinextras.injector.wrapoperation.Operation;
import com.llamalad7.mixinextras.injector.wrapoperation.WrapOperation;
import com.viaversion.viafabricplus.injection.access.world.always_tick_entities.IEntity;
import java.util.List;
import net.minecraft.class_1297;
import net.minecraft.class_1657;
import net.minecraft.class_1937;
import net.minecraft.class_2874;
import net.minecraft.class_3532;
import net.minecraft.class_5269;
import net.minecraft.class_5321;
import net.minecraft.class_5455;
import net.minecraft.class_5574;
import net.minecraft.class_638;
import net.minecraft.class_6880;
import org.spongepowered.asm.mixin.Final;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.Unique;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(class_638.class)
public abstract class MixinClientLevel extends class_1937 {
   @Shadow
   @Final
   class_5574 field_27733;

   protected MixinClientLevel(
      class_5269 properties,
      class_5321<class_1937> registryRef,
      class_5455 registryManager,
      class_6880<class_2874> dimensionEntry,
      boolean isClient,
      boolean debugWorld,
      long seed,
      int maxChainedNeighborUpdates
   ) {
      super(properties, registryRef, registryManager, dimensionEntry, isClient, debugWorld, seed, maxChainedNeighborUpdates);
   }

   @Shadow
   protected abstract void method_18647(class_1297 var1, class_1297 var2);

   @Inject(method = "method_18646", at = @At("HEAD"), cancellable = true)
   private void alwaysTickEntities(class_1297 entity, CallbackInfo ci) {
      IEntity mixinEntity = (IEntity)entity;
      if (!mixinEntity.viaFabricPlus$isInLoadedChunkAndShouldTick() && !entity.method_7325()) {
         entity.method_22862();
         this.viaFabricPlus$checkChunk(entity);
         if (mixinEntity.viaFabricPlus$isInLoadedChunkAndShouldTick()) {
            for (class_1297 entity2 : entity.method_5685()) {
               this.method_18647(entity, entity2);
            }
         }

         ci.cancel();
      }
   }

   @Inject(method = "method_18647", at = @At("HEAD"), cancellable = true)
   private void alwaysTickEntities(class_1297 entity, class_1297 passenger, CallbackInfo ci) {
      IEntity mixinPassenger = (IEntity)passenger;
      if (!mixinPassenger.viaFabricPlus$isInLoadedChunkAndShouldTick()) {
         if (!passenger.method_31481() && passenger.method_5854() == entity) {
            if (passenger instanceof class_1657 || this.field_27733.method_31793(passenger)) {
               passenger.method_22862();
               this.viaFabricPlus$checkChunk(passenger);
               if (mixinPassenger.viaFabricPlus$isInLoadedChunkAndShouldTick()) {
                  for (class_1297 entity2 : passenger.method_5685()) {
                     this.method_18647(passenger, entity2);
                  }
               }
            }
         } else {
            passenger.method_5848();
         }

         ci.cancel();
      }
   }

   @WrapOperation(method = "method_18646", at = @At(value = "INVOKE", target = "Lnet/minecraft/class_1297;method_5685()Ljava/util/List;"))
   private List<class_1297> alwaysTickEntities(class_1297 instance, Operation<List<class_1297>> original) {
      this.viaFabricPlus$checkChunk(instance);
      IEntity mixinEntity = (IEntity)instance;
      return mixinEntity.viaFabricPlus$isInLoadedChunkAndShouldTick() ? (List)original.call(new Object[]{instance}) : List.of();
   }

   @Unique
   private void viaFabricPlus$checkChunk(class_1297 entity) {
      IEntity mixinEntity = (IEntity)entity;
      int chunkX = class_3532.method_15357(entity.method_23317() / 16.0);
      int chunkZ = class_3532.method_15357(entity.method_23321() / 16.0);
      if ((
            !mixinEntity.viaFabricPlus$isInLoadedChunkAndShouldTick()
               || entity.method_31476().field_9181 != chunkX
               || entity.method_31476().field_9180 != chunkZ
         )
         && !this.method_8497(chunkX, chunkZ).method_12223()) {
         mixinEntity.viaFabricPlus$setInLoadedChunkAndShouldTick(true);
      }
   }
}
