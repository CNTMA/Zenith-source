package com.viaversion.viafabricplus.injection.mixin.base.integration.sync_tasks;

import com.viaversion.viafabricplus.base.sync_tasks.DataCustomPayload;
import com.viaversion.viafabricplus.base.sync_tasks.SyncTasks;
import net.minecraft.class_2540;
import net.minecraft.class_2658;
import net.minecraft.class_8673;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(value = class_8673.class, priority = 1)
public abstract class MixinClientCommonPacketListenerImpl {
   @Inject(method = "method_52780(Lnet/minecraft/class_2658;)V", at = @At("HEAD"), cancellable = true)
   private void handleSyncTask(class_2658 packet, CallbackInfo ci) {
      if (packet.comp_1646() instanceof DataCustomPayload(class_2540 buf)) {
         SyncTasks.handleSyncTask(buf);
         ci.cancel();
      }
   }
}
