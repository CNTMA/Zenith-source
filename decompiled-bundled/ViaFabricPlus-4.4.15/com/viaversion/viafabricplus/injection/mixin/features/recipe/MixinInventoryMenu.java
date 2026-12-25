package com.viaversion.viafabricplus.injection.mixin.features.recipe;

import com.viaversion.viafabricplus.features.recipe.Recipes1_11_2;
import com.viaversion.viafabricplus.protocoltranslator.ProtocolTranslator;
import com.viaversion.viaversion.api.protocol.version.ProtocolVersion;
import net.minecraft.class_1263;
import net.minecraft.class_1723;
import net.minecraft.class_3917;
import net.minecraft.class_9884;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(class_1723.class)
public abstract class MixinInventoryMenu extends class_9884 {
   public MixinInventoryMenu(class_3917<?> type, int syncId, int width, int height) {
      super(type, syncId, width, height);
   }

   @Inject(method = "method_7609", at = @At("HEAD"))
   private void clientSideCrafting(class_1263 inventory, CallbackInfo ci) {
      if (ProtocolTranslator.getTargetVersion().olderThanOrEqualTo(ProtocolVersion.v1_11_1)) {
         Recipes1_11_2.setCraftingResultSlot(this.field_7763, this, this.field_52559);
      }
   }
}
