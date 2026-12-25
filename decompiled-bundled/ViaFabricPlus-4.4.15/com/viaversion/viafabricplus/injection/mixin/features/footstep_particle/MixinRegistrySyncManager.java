package com.viaversion.viafabricplus.injection.mixin.features.footstep_particle;

import com.llamalad7.mixinextras.injector.wrapoperation.Operation;
import com.llamalad7.mixinextras.injector.wrapoperation.WrapOperation;
import com.viaversion.viafabricplus.features.footstep_particle.FootStepParticle1_12_2;
import net.fabricmc.fabric.impl.registry.sync.RegistrySyncManager;
import net.minecraft.class_2378;
import net.minecraft.class_2960;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;

@Mixin(RegistrySyncManager.class)
public abstract class MixinRegistrySyncManager {
   @WrapOperation(
      method = "createAndPopulateRegistryMap",
      at = @At(value = "INVOKE", target = "Lnet/minecraft/class_2378;method_10221(Ljava/lang/Object;)Lnet/minecraft/class_2960;"),
      require = 0
   )
   private static class_2960 skipFootStepParticle(class_2378 instance, Object t, Operation<class_2960> original) {
      class_2960 id = (class_2960)original.call(new Object[]{instance, t});
      return id == FootStepParticle1_12_2.ID ? null : id;
   }
}
