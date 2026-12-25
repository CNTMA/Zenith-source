package com.viaversion.viafabricplus.injection.mixin.features.networking.level_loading;

import com.viaversion.viafabricplus.injection.access.networking.downloading_terrain.ILevelLoadingScreen;
import com.viaversion.viafabricplus.protocoltranslator.ProtocolTranslator;
import com.viaversion.viaversion.api.protocol.version.ProtocolVersion;
import net.minecraft.class_2535;
import net.minecraft.class_2708;
import net.minecraft.class_2759;
import net.minecraft.class_310;
import net.minecraft.class_634;
import net.minecraft.class_8673;
import net.minecraft.class_8675;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(class_634.class)
public abstract class MixinClientPacketListener extends class_8673 {
   protected MixinClientPacketListener(class_310 client, class_2535 connection, class_8675 connectionState) {
      super(client, connection, connectionState);
   }

   @Inject(method = "method_11142", at = @At("RETURN"))
   private void moveDownloadingTerrainClosing(class_2759 packet, CallbackInfo ci) {
      if (ProtocolTranslator.getTargetVersion().betweenInclusive(ProtocolVersion.v1_18_2, ProtocolVersion.v1_20_2)
         && this.field_45588.field_1755 instanceof ILevelLoadingScreen mixinDownloadingTerrainScreen) {
         mixinDownloadingTerrainScreen.viaFabricPlus$setReady();
      }
   }

   @Inject(method = "method_11157", at = @At("RETURN"))
   private void closeDownloadingTerrain(class_2708 packet, CallbackInfo ci) {
      if (ProtocolTranslator.getTargetVersion().olderThanOrEqualTo(ProtocolVersion.v1_18)
         && this.field_45588.field_1755 instanceof ILevelLoadingScreen mixinDownloadingTerrainScreen) {
         mixinDownloadingTerrainScreen.viaFabricPlus$setReady();
      }
   }
}
