package com.viaversion.viafabricplus.injection.mixin.base.integration;

import com.viaversion.viafabricplus.injection.access.base.IConnection;
import com.viaversion.viafabricplus.injection.access.base.IServerData;
import com.viaversion.viaversion.api.protocol.version.ProtocolVersion;
import net.minecraft.class_155;
import net.minecraft.class_2535;
import net.minecraft.class_2921;
import net.minecraft.class_2924;
import net.minecraft.class_642;
import org.spongepowered.asm.mixin.Final;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.At.Shift;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(targets = "net/minecraft/class_644$1")
public abstract class MixinServerStatusPinger_1 implements class_2921 {
   @Final
   @Shadow
   class_642 field_3776;
   @Shadow
   @Final
   class_2535 field_3774;

   @Inject(method = "method_12667", at = @At("HEAD"))
   private void trackTranslatingState(class_2924 packet, CallbackInfo ci) {
      if (this.field_3774 instanceof IConnection mixinClientConnection) {
         ((IServerData)this.field_3776).viaFabricPlus$setTranslatingVersion(mixinClientConnection.viaFabricPlus$getTargetVersion());
      }
   }

   @Inject(
      method = "method_12667",
      at = @At(value = "INVOKE", target = "Lnet/minecraft/class_2535;method_10743(Lnet/minecraft/class_2596;)V", shift = Shift.AFTER)
   )
   private void fixVersionComparison(CallbackInfo ci) {
      ProtocolVersion version = ((IConnection)this.field_3774).viaFabricPlus$getTargetVersion();
      if (version != null && version.getVersion() == this.field_3776.field_3756) {
         this.field_3776.field_3756 = class_155.method_31372();
      }
   }
}
