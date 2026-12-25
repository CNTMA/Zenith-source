package com.viaversion.viafabricplus.protocoltranslator.impl.provider.viaversion;

import com.viaversion.viaversion.api.connection.UserConnection;
import com.viaversion.viaversion.protocols.v1_15_2to1_16.provider.PlayerAbilitiesProvider;
import net.minecraft.class_310;

public final class ViaFabricPlusPlayerAbilitiesProvider extends PlayerAbilitiesProvider {
   public float getFlyingSpeed(UserConnection connection) {
      return class_310.method_1551().field_1724.method_31549().method_7252();
   }

   public float getWalkingSpeed(UserConnection connection) {
      return class_310.method_1551().field_1724.method_31549().method_7253();
   }
}
