package com.viaversion.viafabricplus.injection.mixin.base.connection.bedrock;

import com.viaversion.viafabricplus.injection.access.base.bedrock.IServerAddress;
import dev.kastle.netty.channel.nethernet.config.NetherNetAddress;
import net.minecraft.class_639;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Unique;

@Mixin(class_639.class)
public abstract class MixinServerAddress implements IServerAddress {
   @Unique
   private NetherNetAddress viaFabricPlus$netherNetAddress;

   @Override
   public NetherNetAddress viaFabricPlus$getNetherNetAddress() {
      return this.viaFabricPlus$netherNetAddress;
   }

   @Override
   public void viaFabricPlus$setNetherNetAddress(NetherNetAddress address) {
      this.viaFabricPlus$netherNetAddress = address;
   }
}
