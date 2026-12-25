package com.viaversion.viafabricplus.injection.mixin.base.integration;

import com.viaversion.viafabricplus.injection.access.base.IConnection;
import com.viaversion.viaversion.api.connection.UserConnection;
import com.viaversion.viaversion.connection.ConnectionDetails;
import net.minecraft.class_2535;
import net.minecraft.class_2678;
import net.minecraft.class_634;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(class_634.class)
public abstract class MixinClientPacketListener {
   @Shadow
   public abstract class_2535 method_48296();

   @Inject(method = "method_11120", at = @At("RETURN"))
   public void sendConnectionDetails(class_2678 packet, CallbackInfo ci) {
      UserConnection user = ((IConnection)this.method_48296()).viaFabricPlus$getUserConnection();
      if (user != null) {
         ConnectionDetails.sendConnectionDetails(user, "vv:mod_details");
      }
   }
}
