package com.viaversion.viafabricplus.injection.mixin.base.ui;

import com.viaversion.viafabricplus.injection.access.base.IServerData;
import com.viaversion.viafabricplus.screen.impl.PerServerVersionScreen;
import com.viaversion.viafabricplus.settings.impl.GeneralSettings;
import com.viaversion.viaversion.api.protocol.version.ProtocolVersion;
import net.minecraft.class_2561;
import net.minecraft.class_342;
import net.minecraft.class_4185;
import net.minecraft.class_422;
import net.minecraft.class_437;
import net.minecraft.class_642;
import net.minecraft.class_4185.class_7840;
import org.spongepowered.asm.mixin.Final;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.Unique;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(class_422.class)
public abstract class MixinManageServerScreen extends class_437 {
   @Shadow
   @Final
   private class_642 field_2469;
   @Shadow
   private class_342 field_2471;
   @Shadow
   private class_342 field_2474;
   @Unique
   private String viaFabricPlus$nameField;
   @Unique
   private String viaFabricPlus$addressField;

   public MixinManageServerScreen(class_2561 title) {
      super(title);
   }

   @Inject(method = "method_25426", at = @At("RETURN"))
   private void addVersionSetterButton(CallbackInfo ci) {
      int buttonPosition = GeneralSettings.INSTANCE.addServerScreenButtonOrientation.getIndex();
      if (buttonPosition != 0) {
         IServerData mixinServerInfo = (IServerData)this.field_2469;
         ProtocolVersion forcedVersion = mixinServerInfo.viaFabricPlus$forcedVersion();
         if (this.viaFabricPlus$nameField != null && this.viaFabricPlus$addressField != null) {
            this.field_2471.method_1852(this.viaFabricPlus$nameField);
            this.field_2474.method_1852(this.viaFabricPlus$addressField);
            this.viaFabricPlus$nameField = null;
            this.viaFabricPlus$addressField = null;
         }

         class_7840 buttonBuilder = class_4185.method_46430(
               (class_2561)(forcedVersion == null
                  ? class_2561.method_43471("base.viafabricplus.set_version")
                  : class_2561.method_30163(forcedVersion.getName())),
               button -> {
                  this.viaFabricPlus$nameField = this.field_2471.method_1882();
                  this.viaFabricPlus$addressField = this.field_2474.method_1882();
                  this.field_22787
                     .method_1507(new PerServerVersionScreen(this, mixinServerInfo::viaFabricPlus$forceVersion, mixinServerInfo::viaFabricPlus$forcedVersion));
               }
            )
            .method_46437(98, 20);
         GeneralSettings.setOrientation(buttonBuilder::method_46433, buttonPosition, this.field_22789, this.field_22790);
         this.method_37063(buttonBuilder.method_46431());
      }
   }
}
