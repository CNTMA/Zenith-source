package com.viaversion.viafabricplus.injection.mixin.base.connection;

import com.llamalad7.mixinextras.injector.v2.WrapWithCondition;
import com.llamalad7.mixinextras.sugar.Local;
import com.llamalad7.mixinextras.sugar.ref.LocalRef;
import com.viaversion.viafabricplus.injection.access.base.IConnection;
import com.viaversion.viafabricplus.injection.access.base.ILocalSampleLogger;
import com.viaversion.viafabricplus.protocoltranslator.ProtocolTranslator;
import com.viaversion.viaversion.api.connection.UserConnection;
import com.viaversion.viaversion.api.protocol.version.ProtocolVersion;
import com.viaversion.viaversion.platform.ViaChannelInitializer;
import io.netty.channel.Channel;
import io.netty.channel.ChannelFuture;
import io.netty.channel.ChannelHandlerContext;
import io.netty.channel.SimpleChannelInboundHandler;
import java.net.InetSocketAddress;
import javax.crypto.Cipher;
import net.minecraft.class_12239;
import net.minecraft.class_2528;
import net.minecraft.class_2529;
import net.minecraft.class_2535;
import net.minecraft.class_2596;
import net.minecraft.class_9191;
import net.raphimc.vialegacy.api.LegacyProtocolVersion;
import org.jetbrains.annotations.NotNull;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.Unique;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Mixin(class_2535.class)
public abstract class MixinConnection extends SimpleChannelInboundHandler<class_2596<?>> implements IConnection {
   @Shadow
   public Channel field_11651;
   @Shadow
   private boolean field_11647;
   @Unique
   private UserConnection viaFabricPlus$userConnection;
   @Unique
   private ProtocolVersion viaFabricPlus$serverVersion;
   @Unique
   private Cipher viaFabricPlus$decryptionCipher;

   @Shadow
   public abstract void channelActive(@NotNull ChannelHandlerContext var1) throws Exception;

   @Inject(method = "method_10760", at = @At("RETURN"))
   private void reorderCompression(int compressionThreshold, boolean rejectBad, CallbackInfo ci) {
      ViaChannelInitializer.reorderPipeline(this.field_11651.pipeline(), "compress", "decompress");
   }

   @Inject(method = "method_10746", at = @At("HEAD"), cancellable = true)
   private void storeDecryptionCipher(Cipher decryptionCipher, Cipher encryptionCipher, CallbackInfo ci) {
      if (this.viaFabricPlus$serverVersion != null && this.viaFabricPlus$serverVersion.olderThanOrEqualTo(LegacyProtocolVersion.r1_6_4)) {
         ci.cancel();
         this.viaFabricPlus$decryptionCipher = decryptionCipher;
         if (encryptionCipher == null) {
            throw new IllegalStateException("Encryption cipher is null");
         }

         this.field_11647 = true;
         this.field_11651.pipeline().addBefore("vialegacy-pre-netty-length-remover", "encrypt", new class_2529(encryptionCipher));
      }
   }

   @Inject(
      method = "method_10753",
      at = @At(
         value = "INVOKE",
         target = "Lnet/minecraft/class_2535;method_52271(Ljava/net/InetSocketAddress;Lnet/minecraft/class_12239;Lnet/minecraft/class_2535;)Lio/netty/channel/ChannelFuture;"
      )
   )
   private static void setTargetVersion(
      InetSocketAddress inetSocketAddress,
      class_12239 eventLoopGroupHolder,
      class_9191 localSampleLogger,
      CallbackInfoReturnable<class_2535> cir,
      @Local class_2535 clientConnection
   ) {
      if (localSampleLogger instanceof ILocalSampleLogger mixinMultiValueDebugSampleLogImpl
         && mixinMultiValueDebugSampleLogImpl.viaFabricPlus$getForcedVersion() != null) {
         ((IConnection)clientConnection).viaFabricPlus$setTargetVersion(mixinMultiValueDebugSampleLogImpl.viaFabricPlus$getForcedVersion());
      }
   }

   @WrapWithCondition(method = "method_10753", at = @At(value = "INVOKE", target = "Lnet/minecraft/class_2535;method_53505(Lnet/minecraft/class_9191;)V"))
   private static boolean dontSetPerformanceLog(class_2535 instance, class_9191 packetSizeLog) {
      return !(
         packetSizeLog instanceof ILocalSampleLogger mixinMultiValueDebugSampleLogImpl
            && mixinMultiValueDebugSampleLogImpl.viaFabricPlus$getForcedVersion() != null
      );
   }

   @Inject(method = "method_52271", at = @At("HEAD"))
   private static void setTargetVersion(
      InetSocketAddress inetSocketAddress,
      class_12239 eventLoopGroupHolder,
      class_2535 connection,
      CallbackInfoReturnable<ChannelFuture> cir,
      @Local(argsOnly = true) LocalRef<class_12239> eventLoopGroupHolderRef
   ) {
      ProtocolVersion targetVersion = ((IConnection)connection).viaFabricPlus$getTargetVersion();
      if (targetVersion == null) {
         targetVersion = ProtocolTranslator.getTargetVersion();
      }

      if (targetVersion == ProtocolTranslator.AUTO_DETECT_PROTOCOL) {
         targetVersion = ProtocolTranslator.NATIVE_VERSION;
      }

      ((IConnection)connection).viaFabricPlus$setTargetVersion(targetVersion);
   }

   @Override
   public void viaFabricPlus$setupPreNettyDecryption() {
      if (this.viaFabricPlus$decryptionCipher == null) {
         throw new IllegalStateException("Decryption cipher is null");
      }

      this.field_11647 = true;
      this.field_11651.pipeline().addBefore("vialegacy-pre-netty-length-prepender", "decrypt", new class_2528(this.viaFabricPlus$decryptionCipher));
   }

   @Override
   public UserConnection viaFabricPlus$getUserConnection() {
      return this.viaFabricPlus$userConnection;
   }

   @Override
   public void viaFabricPlus$setUserConnection(UserConnection connection) {
      this.viaFabricPlus$userConnection = connection;
   }

   @Override
   public ProtocolVersion viaFabricPlus$getTargetVersion() {
      return this.viaFabricPlus$serverVersion;
   }

   @Override
   public void viaFabricPlus$setTargetVersion(ProtocolVersion serverVersion) {
      this.viaFabricPlus$serverVersion = serverVersion;
   }
}
