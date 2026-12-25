package com.viaversion.viafabricplus.injection.mixin.base.integration;

import com.llamalad7.mixinextras.sugar.Local;
import com.viaversion.viafabricplus.injection.access.base.IServerData;
import com.viaversion.viafabricplus.save.impl.SettingsSave;
import com.viaversion.viaversion.api.protocol.version.ProtocolVersion;
import net.minecraft.class_2487;
import net.minecraft.class_642;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.Unique;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Mixin(class_642.class)
public abstract class MixinServerData implements IServerData {
   @Shadow
   public String field_3752;
   @Unique
   private ProtocolVersion viaFabricPlus$forcedVersion = null;
   @Unique
   private boolean viaFabricPlus$passedDirectConnectScreen;
   @Unique
   private ProtocolVersion viaFabricPlus$translatingVersion;

   @Inject(method = "method_2992", at = @At("TAIL"))
   private void saveForcedVersion(CallbackInfoReturnable<class_2487> cir, @Local class_2487 nbtCompound) {
      if (this.viaFabricPlus$forcedVersion != null) {
         nbtCompound.method_10582("viafabricplus_forcedversion", this.viaFabricPlus$forcedVersion.getName());
      }
   }

   @Inject(method = "method_2993", at = @At("TAIL"))
   private static void loadForcedVersion(class_2487 root, CallbackInfoReturnable<class_642> cir, @Local class_642 serverInfo) {
      if (root.method_10545("viafabricplus_forcedversion")) {
         ProtocolVersion version = SettingsSave.protocolVersionByName(root.method_68564("viafabricplus_forcedversion", null));
         if (version != null) {
            ((IServerData)serverInfo).viaFabricPlus$forceVersion(version);
         }
      }
   }

   @Inject(method = "method_44292", at = @At("RETURN"))
   private void syncForcedVersion(class_642 serverInfo, CallbackInfo ci) {
      this.viaFabricPlus$forceVersion(((IServerData)serverInfo).viaFabricPlus$forcedVersion());
   }

   @Override
   public ProtocolVersion viaFabricPlus$forcedVersion() {
      return this.viaFabricPlus$forcedVersion;
   }

   @Override
   public void viaFabricPlus$forceVersion(ProtocolVersion version) {
      this.viaFabricPlus$forcedVersion = version;
   }

   @Override
   public boolean viaFabricPlus$passedDirectConnectScreen() {
      return this.viaFabricPlus$passedDirectConnectScreen;
   }

   @Override
   public void viaFabricPlus$passDirectConnectScreen(boolean state) {
      this.viaFabricPlus$passedDirectConnectScreen = state;
   }

   @Override
   public ProtocolVersion viaFabricPlus$translatingVersion() {
      return this.viaFabricPlus$translatingVersion;
   }

   @Override
   public void viaFabricPlus$setTranslatingVersion(ProtocolVersion version) {
      this.viaFabricPlus$translatingVersion = version;
   }
}
