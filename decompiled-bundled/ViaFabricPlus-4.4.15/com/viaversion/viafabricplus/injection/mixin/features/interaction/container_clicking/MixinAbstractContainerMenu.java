package com.viaversion.viafabricplus.injection.mixin.features.interaction.container_clicking;

import com.viaversion.viafabricplus.injection.access.interaction.container_clicking.IAbstractContainerMenu;
import com.viaversion.viafabricplus.protocoltranslator.ProtocolTranslator;
import com.viaversion.viaversion.api.protocol.version.ProtocolVersion;
import net.minecraft.class_1703;
import net.minecraft.class_1799;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.Unique;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Redirect;

@Mixin(class_1703.class)
public abstract class MixinAbstractContainerMenu implements IAbstractContainerMenu {
   @Shadow
   private class_1799 field_29205;
   @Unique
   private short viaFabricPlus$actionId = 0;

   @Redirect(method = "method_7610", at = @At(value = "FIELD", target = "Lnet/minecraft/class_1703;field_29205:Lnet/minecraft/class_1799;"))
   private void preventUpdate(class_1703 instance, class_1799 value) {
      if (ProtocolTranslator.getTargetVersion().newerThanOrEqualTo(ProtocolVersion.v1_17_1)) {
         this.field_29205 = value;
      }
   }

   @Override
   public short viaFabricPlus$getActionId() {
      return this.viaFabricPlus$actionId;
   }

   @Override
   public short viaFabricPlus$incrementAndGetActionId() {
      return ++this.viaFabricPlus$actionId;
   }
}
