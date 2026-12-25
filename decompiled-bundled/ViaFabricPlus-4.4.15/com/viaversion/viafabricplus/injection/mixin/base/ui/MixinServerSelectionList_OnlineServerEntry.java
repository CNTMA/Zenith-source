package com.viaversion.viafabricplus.injection.mixin.base.ui;

import com.google.common.collect.Lists;
import com.llamalad7.mixinextras.injector.wrapoperation.Operation;
import com.llamalad7.mixinextras.injector.wrapoperation.WrapOperation;
import com.viaversion.viafabricplus.injection.access.base.IServerData;
import com.viaversion.viafabricplus.settings.impl.GeneralSettings;
import com.viaversion.viaversion.api.protocol.version.ProtocolVersion;
import java.util.ArrayList;
import java.util.List;
import net.minecraft.class_2561;
import net.minecraft.class_332;
import net.minecraft.class_642;
import net.minecraft.class_4267.class_4270;
import org.spongepowered.asm.mixin.Final;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.injection.At;

@Mixin(class_4270.class)
public abstract class MixinServerSelectionList_OnlineServerEntry {
   @Shadow
   @Final
   private class_642 field_19120;

   @WrapOperation(method = "method_25343", at = @At(value = "INVOKE", target = "Lnet/minecraft/class_332;method_71276(Lnet/minecraft/class_2561;II)V"))
   private void drawTranslatingState(class_332 instance, class_2561 text, int x, int y, Operation<Void> original) {
      List<class_2561> tooltips = new ArrayList<>();
      tooltips.add(text);
      if ((Boolean)GeneralSettings.INSTANCE.showAdvertisedServerVersion.getValue()) {
         ProtocolVersion version = ((IServerData)this.field_19120).viaFabricPlus$translatingVersion();
         if (version != null) {
            tooltips.add(
               class_2561.method_43469("base.viafabricplus.via_translates_to", new Object[]{version.getName() + " (" + version.getOriginalVersion() + ")"})
            );
            tooltips.add(
               class_2561.method_43469(
                  "base.viafabricplus.server_version", new Object[]{this.field_19120.field_3760.getString() + " (" + this.field_19120.field_3756 + ")"}
               )
            );
         }
      }

      instance.method_71274(Lists.transform(tooltips, class_2561::method_30937), x, y);
   }
}
