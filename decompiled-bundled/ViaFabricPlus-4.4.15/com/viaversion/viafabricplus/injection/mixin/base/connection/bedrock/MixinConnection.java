package com.viaversion.viafabricplus.injection.mixin.base.connection.bedrock;

import com.llamalad7.mixinextras.injector.v2.WrapWithCondition;
import com.llamalad7.mixinextras.injector.wrapoperation.Operation;
import com.llamalad7.mixinextras.injector.wrapoperation.WrapOperation;
import com.llamalad7.mixinextras.sugar.Local;
import com.llamalad7.mixinextras.sugar.ref.LocalRef;
import com.viaversion.viafabricplus.base.bedrock.NetherNetInetSocketAddress;
import com.viaversion.viafabricplus.base.bedrock.NetherNetJsonRpcAddress;
import com.viaversion.viafabricplus.injection.access.base.IConnection;
import com.viaversion.viafabricplus.injection.access.base.bedrock.IEventLoopGroupHolder;
import com.viaversion.viafabricplus.protocoltranslator.netty.RakNetPingEncapsulationCodec;
import com.viaversion.viafabricplus.save.SaveManager;
import com.viaversion.viaversion.api.connection.UserConnection;
import com.viaversion.viaversion.api.protocol.version.ProtocolVersion;
import dev.kastle.netty.channel.nethernet.NetherNetChannelFactory;
import dev.kastle.netty.channel.nethernet.signaling.NetherNetXboxRpcSignaling;
import dev.kastle.netty.channel.nethernet.signaling.NetherNetXboxSignaling;
import dev.kastle.webrtc.PeerConnectionFactory;
import io.netty.bootstrap.AbstractBootstrap;
import io.netty.bootstrap.Bootstrap;
import io.netty.channel.Channel;
import io.netty.channel.ChannelFuture;
import io.netty.channel.ChannelFutureListener;
import io.netty.channel.ChannelHandlerContext;
import io.netty.channel.SimpleChannelInboundHandler;
import io.netty.channel.epoll.EpollDatagramChannel;
import io.netty.channel.epoll.EpollSocketChannel;
import io.netty.channel.kqueue.KQueueSocketChannel;
import io.netty.channel.socket.nio.NioDatagramChannel;
import io.netty.channel.socket.nio.NioSocketChannel;
import io.netty.util.concurrent.GenericFutureListener;
import java.net.InetAddress;
import java.net.InetSocketAddress;
import net.minecraft.class_12239;
import net.minecraft.class_2535;
import net.minecraft.class_2596;
import net.raphimc.minecraftauth.bedrock.model.MinecraftSession;
import net.raphimc.viabedrock.api.BedrockProtocolVersion;
import net.raphimc.viabedrock.protocol.RakNetStatusProtocol;
import org.cloudburstmc.netty.channel.raknet.RakChannelFactory;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Mixin(value = class_2535.class, priority = 1001)
public abstract class MixinConnection extends SimpleChannelInboundHandler<class_2596<?>> {
   public void channelRegistered(ChannelHandlerContext ctx) throws Exception {
      super.channelRegistered(ctx);
      if (BedrockProtocolVersion.bedrockLatest.equals(((IConnection)this).viaFabricPlus$getTargetVersion())) {
         this.channelActive(ctx);
      }
   }

   @WrapWithCondition(
      method = "channelActive",
      at = @At(
         value = "INVOKE",
         target = "Lio/netty/channel/SimpleChannelInboundHandler;channelActive(Lio/netty/channel/ChannelHandlerContext;)V",
         remap = false
      )
   )
   private boolean dontCallChannelActiveTwice(SimpleChannelInboundHandler<class_2596<?>> instance, ChannelHandlerContext channelHandlerContext) {
      return !BedrockProtocolVersion.bedrockLatest.equals(((IConnection)this).viaFabricPlus$getTargetVersion());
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
      if (BedrockProtocolVersion.bedrockLatest.equals(targetVersion)
         && (eventLoopGroupHolder.method_75870() == KQueueSocketChannel.class || inetSocketAddress instanceof NetherNetInetSocketAddress)) {
         class_12239 newEventLoopGroupHolder = class_12239.method_75867(false);
         ((IEventLoopGroupHolder)newEventLoopGroupHolder)
            .viaFabricPlus$setConnecting(((IEventLoopGroupHolder)eventLoopGroupHolder).viaFabricPlus$isConnecting());
         eventLoopGroupHolderRef.set(newEventLoopGroupHolder);
      }
   }

   @WrapOperation(
      method = "method_52271",
      at = @At(value = "INVOKE", target = "Lio/netty/bootstrap/Bootstrap;channel(Ljava/lang/Class;)Lio/netty/bootstrap/AbstractBootstrap;", remap = false)
   )
   private static AbstractBootstrap<?, ?> useRakNetChannelFactory(
      Bootstrap instance,
      Class<? extends Channel> channelTypeClass,
      Operation<AbstractBootstrap<Bootstrap, Channel>> original,
      @Local(argsOnly = true) InetSocketAddress address,
      @Local(argsOnly = true) class_2535 clientConnection
   ) {
      if (BedrockProtocolVersion.bedrockLatest.equals(((IConnection)clientConnection).viaFabricPlus$getTargetVersion())) {
         if (address instanceof NetherNetInetSocketAddress netherNetAddress) {
            String authorizationHeader = ((MinecraftSession)SaveManager.INSTANCE
                  .getAccountsSave()
                  .getBedrockAccount()
                  .getMinecraftSession()
                  .getUpToDateUnchecked())
               .getAuthorizationHeader();
            return netherNetAddress.getNetherNetAddress() instanceof NetherNetJsonRpcAddress
               ? instance.channelFactory(NetherNetChannelFactory.client(new PeerConnectionFactory(), new NetherNetXboxRpcSignaling(authorizationHeader)))
               : instance.channelFactory(NetherNetChannelFactory.client(new PeerConnectionFactory(), new NetherNetXboxSignaling(authorizationHeader)));
         } else {
            if (channelTypeClass == NioSocketChannel.class) {
               channelTypeClass = NioDatagramChannel.class;
            } else {
               if (channelTypeClass != EpollSocketChannel.class) {
                  throw new IllegalStateException("Unsupported channel type for RakNet: " + channelTypeClass);
               }

               channelTypeClass = EpollDatagramChannel.class;
            }

            return instance.channelFactory(RakChannelFactory.client(channelTypeClass));
         }
      } else {
         return (AbstractBootstrap<?, ?>)original.call(new Object[]{instance, channelTypeClass});
      }
   }

   @WrapOperation(
      method = "method_52271",
      at = @At(value = "INVOKE", target = "Lio/netty/bootstrap/Bootstrap;connect(Ljava/net/InetAddress;I)Lio/netty/channel/ChannelFuture;", remap = false)
   )
   private static ChannelFuture useRakNetPingHandlers(
      Bootstrap instance,
      InetAddress inetHost,
      int inetPort,
      Operation<ChannelFuture> original,
      @Local(argsOnly = true) InetSocketAddress address,
      @Local(argsOnly = true) class_2535 clientConnection,
      @Local(argsOnly = true) class_12239 eventLoopGroupHolder
   ) {
      if (BedrockProtocolVersion.bedrockLatest.equals(((IConnection)clientConnection).viaFabricPlus$getTargetVersion())) {
         if (address instanceof NetherNetInetSocketAddress netherNetAddress) {
            return instance.connect(netherNetAddress.getNetherNetAddress())
               .addListeners(new GenericFutureListener[]{ChannelFutureListener.FIRE_EXCEPTION_ON_FAILURE, (ChannelFutureListener)f -> {
                  if (f.isSuccess()) {
                     f.channel().pipeline().remove("viabedrock-raknet-message-codec");
                  }
               }});
         }

         if (!((IEventLoopGroupHolder)eventLoopGroupHolder).viaFabricPlus$isConnecting()) {
            return instance.register()
               .syncUninterruptibly()
               .channel()
               .bind(new InetSocketAddress(0))
               .addListeners(
                  new GenericFutureListener[]{
                     ChannelFutureListener.FIRE_EXCEPTION_ON_FAILURE,
                     (ChannelFutureListener)f -> {
                        if (f.isSuccess()) {
                           f.channel()
                              .pipeline()
                              .replace(
                                 "viabedrock-raknet-message-codec",
                                 "viabedrock-ping-encapsulation",
                                 new RakNetPingEncapsulationCodec(new InetSocketAddress(inetHost, inetPort))
                              );
                           f.channel().pipeline().remove("viabedrock-packet-codec");
                           f.channel().pipeline().remove("splitter");
                           UserConnection user = ((IConnection)clientConnection).viaFabricPlus$getUserConnection();
                           user.getProtocolInfo().getPipeline().add(RakNetStatusProtocol.INSTANCE);
                        }
                     }
                  }
               );
         }
      }

      return (ChannelFuture)original.call(new Object[]{instance, inetHost, inetPort});
   }
}
