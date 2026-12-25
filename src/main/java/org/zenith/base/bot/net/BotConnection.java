package org.zenith.base.bot.net;

import com.google.common.base.Suppliers;
import com.google.common.collect.Queues;
import com.google.common.util.concurrent.ThreadFactoryBuilder;
import com.mojang.logging.LogUtils;
import io.netty.bootstrap.Bootstrap;
import io.netty.channel.Channel;
import io.netty.channel.ChannelException;
import io.netty.channel.ChannelFuture;
import io.netty.channel.ChannelFutureListener;
import io.netty.channel.ChannelHandler;
import io.netty.channel.ChannelHandlerContext;
import io.netty.channel.ChannelInitializer;
import io.netty.channel.ChannelOption;
import io.netty.channel.ChannelOutboundHandlerAdapter;
import io.netty.channel.ChannelPipeline;
import io.netty.channel.ChannelPromise;
import io.netty.channel.EventLoopGroup;
import io.netty.channel.SimpleChannelInboundHandler;
import io.netty.channel.nio.NioEventLoopGroup;
import io.netty.channel.socket.nio.NioSocketChannel;
import io.netty.handler.flow.FlowControlHandler;
import io.netty.handler.proxy.ProxyHandler;
import io.netty.handler.timeout.ReadTimeoutHandler;
import io.netty.handler.timeout.TimeoutException;
import io.netty.resolver.NoopAddressResolverGroup;
import java.net.InetSocketAddress;
import java.net.SocketAddress;
import java.net.UnknownHostException;
import java.nio.channels.ClosedChannelException;
import java.util.Objects;
import java.util.Queue;
import java.util.concurrent.RejectedExecutionException;
import java.util.function.Consumer;
import java.util.function.Supplier;
import javax.crypto.Cipher;
import net.minecraft.SharedConstants;
import net.minecraft.client.network.Address;
import net.minecraft.client.network.AllowedAddressResolver;
import net.minecraft.client.network.RedirectResolver;
import net.minecraft.client.network.ServerAddress;
import net.minecraft.network.DisconnectionInfo;
import net.minecraft.network.NetworkSide;
import net.minecraft.network.OffThreadException;
import net.minecraft.network.encryption.PacketDecryptor;
import net.minecraft.network.encryption.PacketEncryptor;
import net.minecraft.network.handler.EncoderHandler;
import net.minecraft.network.handler.NetworkStateTransitions;
import net.minecraft.network.handler.PacketBundleHandler;
import net.minecraft.network.handler.PacketBundler;
import net.minecraft.network.handler.PacketDeflater;
import net.minecraft.network.handler.PacketEncoderException;
import net.minecraft.network.handler.PacketInflater;
import net.minecraft.network.handler.PacketUnbundler;
import net.minecraft.network.handler.SizePrepender;
import net.minecraft.network.handler.SplitterHandler;
import net.minecraft.network.handler.NetworkStateTransitions.DecoderTransitioner;
import net.minecraft.network.handler.NetworkStateTransitions.EncoderTransitioner;
import net.minecraft.network.handler.NetworkStateTransitions.InboundConfigurer;
import net.minecraft.network.listener.ClientLoginPacketListener;
import net.minecraft.network.listener.PacketListener;
import net.minecraft.network.listener.TickablePacketListener;
import net.minecraft.network.packet.BundlePacket;
import net.minecraft.network.packet.Packet;
import net.minecraft.network.packet.c2s.handshake.ConnectionIntent;
import net.minecraft.network.packet.c2s.handshake.HandshakeC2SPacket;
import net.minecraft.network.state.HandshakeStates;
import net.minecraft.network.state.LoginStates;
import net.minecraft.network.state.NetworkState;
import net.minecraft.text.MutableText;
import net.minecraft.text.Text;
import org.jetbrains.annotations.Nullable;
import org.slf4j.Logger;
import org.zenith.base.bot.via.BotVia;

public final class BotConnection extends SimpleChannelInboundHandler<Packet<?>> {
   private static final Logger LOGGER = LogUtils.getLogger();
   private static final int READ_TIMEOUT_SECONDS = 30;
   private static final Supplier<NioEventLoopGroup> IO_GROUP = Suppliers.memoize(
      () -> new NioEventLoopGroup(0, new ThreadFactoryBuilder().setNameFormat("Bot Netty IO #%range").setDaemon(true).build())
   );
   private final Queue<Consumer<BotConnection>> queuedTasks = Queues.newConcurrentLinkedQueue();
   private Channel channel;
   private SocketAddress address;
   @Nullable
   private volatile PacketListener prePlayStateListener;
   @Nullable
   private volatile PacketListener packetListener;
   @Nullable
   private volatile DisconnectionInfo disconnectionInfo;
   @Nullable
   private volatile DisconnectionInfo pendingDisconnectionInfo;
   private boolean encrypted;
   private boolean disconnected;
   private boolean errored;
   private int viaProtocolVersion = -1;
   private static final int __avt = __aetherealVaultGate();

   private void handleQueuedTasks() {
      if (this.channel != null && this.channel.isOpen()) {
         Consumer var2;
         synchronized (this.queuedTasks) {
            while ((var2 = this.queuedTasks.poll()) != null) {
               var2.accept(this);
            }
         }
      }
   }

   public void disconnect(Text var1) {
      this.disconnect(new DisconnectionInfo(var1));
   }

   protected void channelRead0(ChannelHandlerContext var1, Packet<?> var2) {
      if (this.channel != null && this.channel.isOpen()) {
         PacketListener var3 = this.packetListener;
         if (var3 == null) {
            throw new IllegalStateException("Received a packet before the packet listener was initialized");
         }

         if (var3.accepts(var2)) {
            if (var3 instanceof BotCommonHandler var4) {
               var4.firePacketEvent(var2);
               if (var2 instanceof BundlePacket var5) {
                  for (Packet var7 : var5.getPackets()) {
                     var4.firePacketEvent(var7);
                  }
               }
            }

            try {
               handlePacket(var2, var3);
            } catch (OffThreadException var8) {
            } catch (RejectedExecutionException var9) {
               this.disconnect(Text.translatable("multiplayer.disconnect.server_shutdown"));
            } catch (ClassCastException var10) {
               LOGGER.error("Received {} that couldn't be processed", var2.getClass(), var10);
               this.disconnect(Text.translatable("multiplayer.disconnect.invalid_packet"));
            }
         }
      }
   }

   public void exceptionCaught(ChannelHandlerContext var1, Throwable var2) {
      if (var2 instanceof PacketEncoderException) {
         LOGGER.debug("Skipping packet due to errors", var2.getCause());
      } else {
         boolean var3 = !this.errored;
         this.errored = true;
         if (this.channel != null && this.channel.isOpen()) {
            if (var2 instanceof TimeoutException) {
               LOGGER.debug("Timeout", var2);
               this.disconnect(Text.translatable("disconnect.timeout"));
            } else {
               MutableText var4 = Text.translatable("disconnect.genericReason", new Object[]{"Internal Exception: " + var2});
               PacketListener var5 = this.packetListener;
               DisconnectionInfo var6 = var5 != null ? var5.createDisconnectionInfo(var4, var2) : new DisconnectionInfo(var4);
               if (var3) {
                  LOGGER.debug("Failed to send packet", var2);
                  this.disconnect(var6);
                  this.tryDisableAutoRead();
               } else {
                  LOGGER.debug("Double fault", var2);
                  this.disconnect(var6);
               }
            }
         }
      }
   }

   private static InetSocketAddress resolve(String var0, int var1) throws UnknownHostException {
      ServerAddress var2 = new ServerAddress(var0, var1);
      return AllowedAddressResolver.DEFAULT
         .resolve(var2)
         .<InetSocketAddress>map(Address::getInetSocketAddress)
         .orElseThrow(() -> new UnknownHostException(var0));
   }

   private void sendImmediately(Packet<?> var1, @Nullable ChannelFutureListener var2, boolean var3) {
      if (this.channel.eventLoop().inEventLoop()) {
         this.sendInternal(var1, var2, var3);
      } else {
         this.channel.eventLoop().execute(() -> this.sendInternal(var1, var2, var3));
      }
   }

   public static BotConnection connect(String var0, int var1, @Nullable String var2) throws UnknownHostException {
      if (__avt == 23070) {
         return connect(var0, var1, var2, -1);
      } else {
         throw new IllegalStateException();
      }
   }

   private static void addClientHandlers(ChannelPipeline var0) {
      var0.addLast("splitter", new SplitterHandler(null))
         .addLast(new ChannelHandler[]{new FlowControlHandler()})
         .addLast("inbound_config", new InboundConfigurer())
         .addLast("prepender", new SizePrepender())
         .addLast("encoder", new EncoderHandler(HandshakeStates.C2S));
   }

   public boolean isTranslated() {
      return this.viaProtocolVersion > 0;
   }

   private void addFlowControlHandler(ChannelPipeline var1) {
      var1.addLast("hackfix", new ChannelOutboundHandlerAdapter() {
         private static final int __avt = 23070;

         public void write(ChannelHandlerContext var1, Object var2, ChannelPromise var3) throws Exception {
            if (__avt == 23070) {
               super.write(var1, var2, var3);
            } else {
               throw new IllegalStateException();
            }
         }

         private static int __aetherealVaultGate() {
            return 23070;
         }
      }).addLast("packet_handler", this);
   }

   private Bootstrap bootstrap(@Nullable final ProxyHandler var1) {
      Bootstrap var2 = (Bootstrap)((Bootstrap)new Bootstrap().group((EventLoopGroup)IO_GROUP.get())).channel(NioSocketChannel.class);
      if (var1 != null) {
         var2.resolver(NoopAddressResolverGroup.INSTANCE);
      }

      return (Bootstrap)var2.handler(new ChannelInitializer<Channel>() {
         private static final int __avt = 23070;

         protected void initChannel(Channel var1x) {
            if (__avt == 23070) {
               try {
                  var1x.config().setOption(ChannelOption.TCP_NODELAY, true);
               } catch (ChannelException var3) {
               }

               ChannelPipeline var2x = var1x.pipeline();
               var2x.addLast("timeout", new ReadTimeoutHandler(30));
               if (var1 != null) {
                  var2x.addLast("proxy", var1);
               }

               BotConnection.addClientHandlers(var2x);
               BotConnection.this.addFlowControlHandler(var2x);
               if (BotConnection.this.viaProtocolVersion > 0) {
                  BotVia.injectPipeline(var1x, BotConnection.this.viaProtocolVersion);
               }
            } else {
               throw new IllegalStateException();
            }
         }

         private static int __aetherealVaultGate() {
            return 23070;
         }
      });
   }

   private static int __aetherealVaultGate() {
      return 23070;
   }

   public void channelInactive(ChannelHandlerContext var1) {
      this.disconnect(Text.translatable("disconnect.endOfStream"));
   }

   public void setupEncryption(Cipher var1, Cipher var2) {
      this.encrypted = true;
      this.channel.pipeline().addBefore("splitter", "decrypt", new PacketDecryptor(var1));
      this.channel.pipeline().addBefore("prepender", "encrypt", new PacketEncryptor(var2));
   }

   public boolean isOpen() {
      return this.channel != null && this.channel.isOpen();
   }

   public void setCompressionThreshold(int var1, boolean var2) {
      if (var1 >= 0) {
         if (this.channel.pipeline().get("decompress") instanceof PacketInflater var3) {
            var3.setCompressionThreshold(var1, var2);
         } else {
            this.channel.pipeline().addAfter("splitter", "decompress", new PacketInflater(var1, var2));
         }

         if (this.channel.pipeline().get("compress") instanceof PacketDeflater var5) {
            var5.setCompressionThreshold(var1);
         } else {
            this.channel.pipeline().addAfter("prepender", "compress", new PacketDeflater(var1));
         }
      } else {
         if (this.channel.pipeline().get("decompress") instanceof PacketInflater) {
            this.channel.pipeline().remove("decompress");
         }

         if (this.channel.pipeline().get("compress") instanceof PacketDeflater) {
            this.channel.pipeline().remove("compress");
         }
      }
   }

   public void disconnect(DisconnectionInfo var1) {
      if (this.channel == null) {
         this.pendingDisconnectionInfo = var1;
      }

      if (this.isOpen()) {
         if (this.disconnectionInfo == null) {
            this.disconnectionInfo = var1;
         }

         this.channel.close().awaitUninterruptibly();
      }
   }

   public <ratioSetting extends PacketListener> void transitionInbound(NetworkState<ratioSetting> var1, ratioSetting var2) {
      Objects.requireNonNull(var2, "packetListener");
      if (var1.side() != NetworkSide.CLIENTBOUND) {
         throw new IllegalStateException("Invalid inbound protocol: " + var1.id());
      }

      if (var1.id() != var2.getPhase()) {
         throw new IllegalStateException("Listener protocol (" + var2.getPhase() + ") does not match requested one " + var1);
      }

      this.packetListener = var2;
      this.prePlayStateListener = null;
      DecoderTransitioner var3 = NetworkStateTransitions.decoderTransitioner(var1);
      PacketBundleHandler var4 = var1.bundleHandler();
      if (var4 != null) {
         PacketBundler var5 = new PacketBundler(var4);
         var3 = var3.andThen(var1x -> var1x.pipeline().addAfter("decoder", "bundler", var5));
      }

      syncUninterruptibly(this.channel.writeAndFlush(var3));
   }

   @Nullable
   public PacketListener getPacketListener() {
      return this.packetListener;
   }

   private BotConnection() {
   }

   public void channelActive(ChannelHandlerContext var1) throws Exception {
      super.channelActive(var1);
      this.channel = var1.channel();
      this.address = this.channel.remoteAddress();
      DisconnectionInfo var2 = this.pendingDisconnectionInfo;
      if (var2 != null) {
         this.disconnect(var2);
      }
   }

   public boolean isEncrypted() {
      return this.encrypted;
   }

   private static <ratioSetting extends PacketListener> void handlePacket(Packet<ratioSetting> var0, PacketListener var1) {
      var0.apply(var1);
   }

   public void tick() {
      this.handleQueuedTasks();
      if (this.packetListener instanceof TickablePacketListener var1) {
         var1.tick();
      }

      if (!this.isOpen() && !this.disconnected) {
         this.handleDisconnection();
      }

      if (this.channel != null) {
         this.channel.flush();
      }
   }

   public void handleDisconnection() {
      if (this.channel != null && !this.channel.isOpen()) {
         if (this.disconnected) {
            return;
         }

         this.disconnected = true;
         PacketListener var1 = this.packetListener;
         PacketListener var2 = var1 != null ? var1 : this.prePlayStateListener;
         if (var2 != null) {
            DisconnectionInfo var3 = Objects.requireNonNullElseGet(
               this.disconnectionInfo, () -> new DisconnectionInfo(Text.translatable("multiplayer.disconnect.generic"))
            );
            var2.onDisconnected(var3);
         }
      }
   }

   @Nullable
   public DisconnectionInfo getDisconnectionInfo() {
      return this.disconnectionInfo;
   }

   public void startLogin(String var1, int var2, ClientLoginPacketListener var3) {
      this.prePlayStateListener = var3;
      this.submit(var3x -> {
         var3x.transitionInbound(LoginStates.S2C, var3);
         var3x.sendImmediately(new HandshakeC2SPacket(SharedConstants.getGameVersion().protocolVersion(), var1, var2, ConnectionIntent.LOGIN), null, true);
         var3x.transitionOutbound(LoginStates.C2S);
      });
   }

   private static void syncUninterruptibly(ChannelFuture var0) {
      try {
         var0.syncUninterruptibly();
      } catch (Exception var2) {
         if (!(var2 instanceof ClosedChannelException)) {
            throw var2;
         }

         LOGGER.info("Connection closed during protocol change");
      }
   }

   public void send(Packet<?> var1, @Nullable ChannelFutureListener var2, boolean var3) {
      if (this.isOpen()) {
         this.handleQueuedTasks();
         this.sendImmediately(var1, var2, var3);
      } else {
         this.queuedTasks.add(var3x -> var3x.sendImmediately(var1, var2, var3));
      }
   }

   public SocketAddress getAddress() {
      return this.address;
   }

   public static BotConnection connect(String var0, int var1, @Nullable String var2, int var3) throws UnknownHostException {
      if (__avt == 23070) {
         BotConnection var4 = new BotConnection();
         if (BotVia.isTranslationNeeded(var3)) {
            if (BotVia.ensureInitialized()) {
               var4.viaProtocolVersion = var3;
            } else {
               LOGGER.warn("ViaVersion unavailable, connecting to {}:{} with native protocol", var0, var1);
            }
         }

         BotProxy var5 = BotProxy.parse(var2);
         if (var5 == null) {
            InetSocketAddress var6 = resolve(var0, var1);
            var4.bootstrap(null).connect(var6.getAddress(), var6.getPort()).syncUninterruptibly();
         } else {
            ProxyHandler var7 = var5.createHandler();
            var4.bootstrap(var7).connect(proxyTarget(var5, var0, var1)).syncUninterruptibly();
            var7.connectFuture().syncUninterruptibly();
         }

         return var4;
      } else {
         throw new IllegalStateException();
      }
   }

   private void sendInternal(Packet<?> var1, @Nullable ChannelFutureListener var2, boolean var3) {
      ChannelFuture var4 = var3 ? this.channel.writeAndFlush(var1) : this.channel.write(var1);
      if (var2 != null) {
         var4.addListener(var2);
      }

      var4.addListener(ChannelFutureListener.FIRE_EXCEPTION_ON_FAILURE);
   }

   public void tryDisableAutoRead() {
      if (this.channel != null) {
         this.channel.config().setAutoRead(false);
      }
   }

   public void send(Packet<?> var1, @Nullable ChannelFutureListener var2) {
      this.send(var1, var2, true);
   }

   public void submit(Consumer<BotConnection> var1) {
      if (this.isOpen()) {
         this.handleQueuedTasks();
         var1.accept(this);
      } else {
         this.queuedTasks.add(var1);
      }
   }

   public void transitionOutbound(NetworkState<?> var1) {
      if (var1.side() != NetworkSide.SERVERBOUND) {
         throw new IllegalStateException("Invalid outbound protocol: " + var1.id());
      }

      EncoderTransitioner var2 = NetworkStateTransitions.encoderTransitioner(var1);
      PacketBundleHandler var3 = var1.bundleHandler();
      if (var3 != null) {
         PacketUnbundler var4 = new PacketUnbundler(var3);
         var2 = var2.andThen(var1x -> var1x.pipeline().addAfter("encoder", "unbundler", var4));
      }

      syncUninterruptibly(this.channel.writeAndFlush(var2));
   }

   public void send(Packet<?> var1) {
      this.send(var1, null);
   }

   public static InetSocketAddress proxyTarget(BotProxy var0, String var1, int var2) throws UnknownHostException {
      if (var0.type() == BotProxy.Type.SOCKS4) {
         return resolve(var1, var2);
      }

      ServerAddress var3 = new ServerAddress(var1, var2);
      if (var2 == 25565) {
         var3 = RedirectResolver.createSrv().lookupRedirect(var3).orElse(var3);
      }

      return InetSocketAddress.createUnresolved(var3.getAddress(), var3.getPort());
   }
}
