package com.viaversion.viafabricplus.injection.mixin.base.access;

import com.viaversion.viafabricplus.injection.access.base.ILocalSampleLogger;
import com.viaversion.viaversion.api.protocol.version.ProtocolVersion;
import net.minecraft.class_9191;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Unique;

@Mixin(class_9191.class)
public abstract class MixinLocalSampleLogger implements ILocalSampleLogger {
   @Unique
   private ProtocolVersion viaFabricPlus$forcedVersion;

   @Override
   public ProtocolVersion viaFabricPlus$getForcedVersion() {
      return this.viaFabricPlus$forcedVersion;
   }

   @Override
   public void viaFabricPlus$setForcedVersion(ProtocolVersion version) {
      this.viaFabricPlus$forcedVersion = version;
   }
}
