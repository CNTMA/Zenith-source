package com.viaversion.viafabricplus.protocoltranslator.impl.provider.viaversion;

import com.viaversion.viaversion.api.connection.UserConnection;
import com.viaversion.viaversion.api.minecraft.BlockPosition;
import com.viaversion.viaversion.protocols.v1_12_2to1_13.provider.PlayerLookTargetProvider;
import net.minecraft.class_2338;
import net.minecraft.class_310;
import net.minecraft.class_3965;

public final class ViaFabricPlusPlayerLookTargetProvider extends PlayerLookTargetProvider {
   public BlockPosition getPlayerLookTarget(UserConnection info) {
      if (class_310.method_1551().field_1765 instanceof class_3965 blockHitResult) {
         class_2338 pos = blockHitResult.method_17777();
         return new BlockPosition(pos.method_10263(), pos.method_10264(), pos.method_10260());
      } else {
         return null;
      }
   }
}
