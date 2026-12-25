package com.viaversion.viafabricplus.injection.mixin.base.integration;

import com.viaversion.viafabricplus.base.VFPDebugHudEntry;
import java.util.HashMap;
import java.util.Map;
import java.util.Map.Entry;
import net.minecraft.class_11631;
import net.minecraft.class_11632;
import net.minecraft.class_11635;
import net.minecraft.class_11636;
import net.minecraft.class_2960;
import org.spongepowered.asm.mixin.Final;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Mutable;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(class_11631.class)
public abstract class MixinDebugScreenEntries {
   @Mutable
   @Shadow
   @Final
   public static Map<class_11636, Map<class_2960, class_11635>> field_61557;

   @Shadow
   private static class_2960 method_72763(class_2960 id, class_11632 entry) {
      return null;
   }

   @Inject(method = "<clinit>", at = @At("RETURN"))
   private static void addViaFabricPlusEntry(CallbackInfo ci) {
      class_2960 id = method_72763(VFPDebugHudEntry.ID, new VFPDebugHudEntry());
      Map<class_11636, Map<class_2960, class_11635>> profiles = new HashMap<>();

      for (Entry<class_11636, Map<class_2960, class_11635>> entry : field_61557.entrySet()) {
         Map<class_2960, class_11635> entries = new HashMap<>(entry.getValue());
         if (entry.getKey() == class_11636.field_61599) {
            entries.put(id, class_11635.field_61594);
         }

         profiles.put(entry.getKey(), entries);
      }

      field_61557 = profiles;
   }
}
