package com.viaversion.viafabricplus.injection.mixin.base.integration;

import com.llamalad7.mixinextras.injector.wrapoperation.Operation;
import com.llamalad7.mixinextras.injector.wrapoperation.WrapOperation;
import com.viaversion.viafabricplus.injection.access.base.IServerData;
import com.viaversion.viafabricplus.protocoltranslator.ProtocolTranslator;
import com.viaversion.viafabricplus.protocoltranslator.impl.provider.vialegacy.ViaFabricPlusClassicMPPassProvider;
import com.viaversion.viafabricplus.protocoltranslator.util.ProtocolVersionDetector;
import com.viaversion.viafabricplus.save.SaveManager;
import com.viaversion.viafabricplus.settings.impl.AuthenticationSettings;
import com.viaversion.viaversion.api.protocol.version.ProtocolVersion;
import de.florianreuth.classic4j.model.classicube.account.CCAccount;
import io.netty.channel.ChannelFuture;
import java.net.ConnectException;
import java.net.InetSocketAddress;
import java.util.Optional;
import net.minecraft.class_12239;
import net.minecraft.class_2535;
import net.minecraft.class_2561;
import net.minecraft.class_320;
import net.minecraft.class_412;
import net.minecraft.class_639;
import net.minecraft.class_642;
import net.minecraft.class_642.class_9083;
import org.spongepowered.asm.mixin.Final;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.Unique;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Redirect;

@Mixin(targets = "net/minecraft/class_412$1")
public abstract class MixinConnectScreen_1 {
   @Shadow
   @Final
   class_642 field_40415;
   @Final
   @Shadow
   class_639 field_33737;
   @Shadow
   @Final
   class_412 field_2416;
   @Unique
   private boolean viaFabricPlus$useClassiCubeAccount;

   @WrapOperation(method = "run", at = @At(value = "INVOKE", target = "Ljava/util/Optional;get()Ljava/lang/Object;", remap = false))
   private Object setServerInfoAndProtocolVersion(Optional<InetSocketAddress> instance, Operation<Object> original) throws Exception {
      InetSocketAddress address = (InetSocketAddress)original.call(new Object[]{instance});
      IServerData mixinServerInfo = (IServerData)this.field_40415;
      ProtocolVersion targetVersion = ProtocolTranslator.getTargetVersion();
      if (mixinServerInfo.viaFabricPlus$forcedVersion() != null && !mixinServerInfo.viaFabricPlus$passedDirectConnectScreen()) {
         targetVersion = mixinServerInfo.viaFabricPlus$forcedVersion();
         mixinServerInfo.viaFabricPlus$passDirectConnectScreen(false);
      }

      if (targetVersion == ProtocolTranslator.AUTO_DETECT_PROTOCOL) {
         boolean serverPinged = this.field_40415.method_55825() == class_9083.field_47884 || this.field_40415.method_55825() == class_9083.field_47883;
         if (serverPinged) {
            targetVersion = ProtocolVersion.getProtocol(this.field_40415.field_3756);
         }

         if (!serverPinged || !targetVersion.isKnown()) {
            this.field_2416.method_2131(class_2561.method_43471("base.viafabricplus.detecting_server_version"));

            try {
               targetVersion = ProtocolVersionDetector.get(this.field_33737, address, ProtocolTranslator.NATIVE_VERSION);
            } catch (ConnectException var8) {
            }
         }
      }

      ProtocolTranslator.setTargetVersion(targetVersion, true);
      this.viaFabricPlus$useClassiCubeAccount = (Boolean)AuthenticationSettings.INSTANCE.setSessionNameToClassiCubeNameInServerList.getValue()
         && ViaFabricPlusClassicMPPassProvider.classicubeMPPass != null;
      return address;
   }

   @WrapOperation(
      method = "run",
      at = @At(
         value = "INVOKE",
         target = "Lnet/minecraft/class_2535;method_52271(Ljava/net/InetSocketAddress;Lnet/minecraft/class_12239;Lnet/minecraft/class_2535;)Lio/netty/channel/ChannelFuture;"
      )
   )
   private ChannelFuture resetProtocolVersionAfterDisconnect(
      InetSocketAddress inetSocketAddress, class_12239 eventLoopGroupHolder, class_2535 connection, Operation<ChannelFuture> original
   ) {
      ChannelFuture future = (ChannelFuture)original.call(new Object[]{inetSocketAddress, eventLoopGroupHolder, connection});
      ProtocolTranslator.injectPreviousVersionReset(future.channel());
      return future;
   }

   @Redirect(method = "run", at = @At(value = "INVOKE", target = "Lnet/minecraft/class_320;method_1676()Ljava/lang/String;"))
   private String useClassiCubeUsername(class_320 instance) {
      if (this.viaFabricPlus$useClassiCubeAccount) {
         CCAccount account = SaveManager.INSTANCE.getAccountsSave().getClassicubeAccount();
         if (account != null) {
            return account.username();
         }
      }

      return instance.method_1676();
   }
}
