package com.viaversion.viafabricplus.injection.mixin.features.networking.packet_handling;

import com.viaversion.viafabricplus.injection.access.networking.packet_handling.IGameTestBlockHighlightRenderer;
import java.util.Map;
import net.minecraft.class_156;
import net.minecraft.class_2338;
import net.minecraft.class_4503;
import net.minecraft.class_4503.class_4504;
import org.spongepowered.asm.mixin.Final;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;

@Mixin(class_4503.class)
public abstract class MixinGameTestBlockHighlightRenderer implements IGameTestBlockHighlightRenderer {
   @Shadow
   @Final
   private Map<class_2338, class_4504> field_20520;

   @Override
   public void viaFabricPlus$addMarker(class_2338 pos, int color, String message, int duration) {
      this.field_20520.put(pos, new class_4504(color, message, class_156.method_658() + duration));
   }
}
