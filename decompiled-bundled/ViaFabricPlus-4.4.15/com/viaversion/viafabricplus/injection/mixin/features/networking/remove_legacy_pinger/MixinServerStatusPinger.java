package com.viaversion.viafabricplus.injection.mixin.features.networking.remove_legacy_pinger;

import java.net.InetSocketAddress;
import net.minecraft.class_12239;
import net.minecraft.class_639;
import net.minecraft.class_642;
import net.minecraft.class_644;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Overwrite;

@Mixin(class_644.class)
public abstract class MixinServerStatusPinger {
   @Overwrite
   public void method_3001(InetSocketAddress inetSocketAddress, class_639 serverAddress, class_642 serverData, class_12239 eventLoopGroupHolder) {
   }
}
