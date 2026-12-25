package com.viaversion.viafabricplus.injection.mixin.features.execute_inputs_sync;

import com.viaversion.viafabricplus.injection.access.execute_inputs_sync.IMouseKeyboardHandlers;
import com.viaversion.viafabricplus.settings.impl.DebugSettings;
import java.util.Queue;
import java.util.concurrent.ConcurrentLinkedQueue;
import net.minecraft.class_310;
import net.minecraft.class_312;
import org.spongepowered.asm.mixin.Final;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.Unique;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Redirect;

@Mixin(class_312.class)
public abstract class MixinMouseHandler implements IMouseKeyboardHandlers {
   @Shadow
   @Final
   private class_310 field_1779;
   @Unique
   private final Queue<Runnable> viaFabricPlus$pendingScreenEvents = new ConcurrentLinkedQueue<>();

   @Redirect(method = {"method_22684", "method_22685"}, at = @At(value = "INVOKE", target = "Lnet/minecraft/class_310;execute(Ljava/lang/Runnable;)V"))
   private void storeEvent(class_310 instance, Runnable runnable) {
      if (this.field_1779.method_1562() != null && this.field_1779.field_1755 != null && DebugSettings.INSTANCE.executeInputsSynchronously.isEnabled()) {
         this.viaFabricPlus$pendingScreenEvents.offer(runnable);
      } else {
         instance.execute(runnable);
      }
   }

   @Override
   public Queue<Runnable> viaFabricPlus$getPendingScreenEvents() {
      return this.viaFabricPlus$pendingScreenEvents;
   }
}
