package com.viaversion.viafabricplus.injection.mixin.features.execute_inputs_sync;

import com.viaversion.viafabricplus.injection.access.execute_inputs_sync.IMouseKeyboardHandlers;
import com.viaversion.viafabricplus.settings.impl.DebugSettings;
import java.util.Queue;
import net.minecraft.class_309;
import net.minecraft.class_310;
import net.minecraft.class_312;
import org.spongepowered.asm.mixin.Final;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.Slice;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(class_310.class)
public abstract class MixinMinecraft {
   @Shadow
   @Final
   public class_312 field_1729;
   @Shadow
   @Final
   public class_309 field_1774;

   @Inject(
      method = "method_1574",
      at = @At(value = "FIELD", target = "Lnet/minecraft/class_310;field_1755:Lnet/minecraft/class_437;", ordinal = 0),
      slice = @Slice(
         from = @At(value = "FIELD", target = "Lnet/minecraft/class_310;field_1771:I", ordinal = 0),
         to = @At(value = "INVOKE", target = "Lnet/minecraft/class_437;method_65027(Lnet/minecraft/class_128;)V")
      )
   )
   private void processInputQueues(CallbackInfo ci) {
      if (DebugSettings.INSTANCE.executeInputsSynchronously.isEnabled()) {
         Queue<Runnable> inputEvents = ((IMouseKeyboardHandlers)this.field_1729).viaFabricPlus$getPendingScreenEvents();

         while (!inputEvents.isEmpty()) {
            inputEvents.poll().run();
         }

         inputEvents = ((IMouseKeyboardHandlers)this.field_1774).viaFabricPlus$getPendingScreenEvents();

         while (!inputEvents.isEmpty()) {
            inputEvents.poll().run();
         }
      }
   }
}
