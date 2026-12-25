package org.zenith.base.bot.client;

import com.mojang.logging.LogUtils;
import java.time.LocalTime;
import java.time.format.DateTimeFormatter;
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Deque;
import java.util.List;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.locks.LockSupport;
import java.util.function.Consumer;
import net.minecraft.network.DisconnectionInfo;
import net.minecraft.network.PacketApplyBatcher;
import net.minecraft.network.packet.c2s.login.LoginHelloC2SPacket;
import net.minecraft.text.MutableText;
import net.minecraft.text.Text;
import net.minecraft.util.Util;
import net.minecraft.util.thread.ReentrantThreadExecutor;
import org.jetbrains.annotations.Nullable;
import org.slf4j.Logger;
import org.zenith.I11ll1111lIl11I;
import org.zenith.l1111IlIlIII1ll1I;
import org.zenith.l1Il1I1I1I1I1l1l1llI111I;
import org.zenith.l1lIIl1IlI1IIII1llIII1l1lI;
import org.zenith.l1lll1lllI1I11;
import org.zenith.base.bot.modules.BotModuleManager;
import org.zenith.base.bot.net.BotConnection;
import org.zenith.base.bot.net.BotLoginHandler;
import org.zenith.base.bot.net.BotPlayHandler;
import org.zenith.base.bot.via.BotVia;
import org.zenith.base.bot.world.BotPlayer;
import org.zenith.base.bot.world.BotWorld;

public final class BotClient extends ReentrantThreadExecutor<Runnable> {
   private static final Logger LOGGER = LogUtils.getLogger();
   private static final long TICK_LENGTH_MS = 50L;
   private static final int MAX_TICKS_PER_LOOP = 10;
   private static final long MAX_IDLE_PARK_NANOS = 2000000L;
   private static final DateTimeFormatter CHAT_TIME_FORMAT = DateTimeFormatter.ofPattern("HH:mm:ss");
   private static final int CHAT_LOG_LIMIT = 200;
   private final BotClientConfig config;
   private final BotClientEvents events;
   private final Thread thread;
   private final BotEventBus eventBus = new BotEventBus();
   private final BotModuleManager modules;
   private final BotRctService rct = new BotRctService(this);
   private final Deque<ChatMessage> chatLog = new ArrayDeque<>();
   private final List<String> sentMessages = new ArrayList<>();
   private final AtomicBoolean running = new AtomicBoolean(true);
   private final AtomicBoolean disconnectNotified = new AtomicBoolean();
   private volatile boolean stopRequested;
   private volatile long joinedAtMs;
   private final Object phaseLock = new Object();
   private final Object renderStateLock = new Object();
   private volatile long nextTickAtMs = Util.getMeasuringTimeMs();
   private volatile long lastTickEndMs = Util.getMeasuringTimeMs();
   private volatile BotPhase phase = BotPhase.CONNECTING;
   @Nullable
   private volatile BotConnection connection;
   @Nullable
   private volatile BotPlayHandler playHandler;
   @Nullable
   private volatile BotWorld world;
   @Nullable
   private volatile BotPlayer player;
   private PacketApplyBatcher packetApplyBatcher;
   private static final int __avt = __aetherealVaultGate();

   @Nullable
   public BotPlayer getPlayer() {
      return this.player;
   }

   private void tick() {
      BotConnection var1 = this.connection;
      if (var1 != null) {
         if (var1.isOpen()) {
            var1.tick();
         } else {
            var1.handleDisconnection();
         }
      }
   }

   private BotClient(BotClientConfig var1, BotClientEvents var2) {
      super("BotClient/" + var1.name());
      this.config = var1;
      this.events = var2;
      this.modules = new BotModuleManager(this);
      this.thread = new Thread(this::run, "bot-client-" + var1.name());
      this.thread.setDaemon(true);
   }

   public synchronized PacketApplyBatcher getPacketApplyBatcher() {
      if (this.packetApplyBatcher == null) {
         this.packetApplyBatcher = new PacketApplyBatcher(this.thread);
      }

      return this.packetApplyBatcher;
   }

   private void runLoop() {
      this.nextTickAtMs = Util.getMeasuringTimeMs();
      this.lastTickEndMs = this.nextTickAtMs;

      while (this.running.get()) {
         synchronized (this.renderStateLock) {
            this.getPacketApplyBatcher().apply();
         }

         long var8 = Util.getMeasuringTimeMs();

         while (var8 < this.nextTickAtMs && this.runTask()) {
            var8 = Util.getMeasuringTimeMs();
         }

         if (var8 >= this.nextTickAtMs) {
            int var3 = 0;

            while (var8 >= this.nextTickAtMs && var3++ < 10) {
               this.nextTickAtMs += 50L;
               synchronized (this.renderStateLock) {
                  this.tick();
                  this.lastTickEndMs = Util.getMeasuringTimeMs();
               }
            }

            if (var8 >= this.nextTickAtMs) {
               this.nextTickAtMs = var8 + 50L;
            }
         } else {
            LockSupport.parkNanos(this, Math.min((this.nextTickAtMs - var8) * 1000000L, 2000000L));
         }
      }
   }

   private void finishDisconnect(Text var1) {
      if (this.disconnectNotified.compareAndSet(false, true)) {
         this.setPhase(BotPhase.DISCONNECTED);
         this.eventBus.call(new I11ll1111lIl11I(this, var1));
         if (this.hasJoined()) {
            HeadlessBots.persistProfile(this);
         }

         try {
            this.modules.disableAll();
         } catch (RuntimeException var3) {
            LOGGER.error("Bot {} module shutdown failed", this.config.name(), var3);
         }

         this.world = null;
         this.player = null;
         this.notifyEvents(() -> this.events.onDisconnected(this, var1), "onDisconnected");
      }
   }

   public Runnable createTask(Runnable runnable) {
      return runnable;
   }

   public void setPhase(BotPhase var1) {
      BotPhase var2;
      synchronized (this.phaseLock) {
         var2 = this.phase;
         if (var2 == var1 || var2 == BotPhase.DISCONNECTED) {
            return;
         }

         this.phase = var1;
      }

      this.notifyEvents(() -> this.events.onPhaseChanged(this, var2, var1), "onPhaseChanged");
   }

   public boolean isJoined() {
      return this.phase == BotPhase.PLAY;
   }

   public List<ChatMessage> getChatLog() {
      synchronized (this.chatLog) {
         return new ArrayList<>(this.chatLog);
      }
   }

   public void addSentMessage(String var1) {
      synchronized (this.sentMessages) {
         if (this.sentMessages.isEmpty() || !this.sentMessages.get(this.sentMessages.size() - 1).equals(var1)) {
            this.sentMessages.add(var1);
         }
      }
   }

   public static BotClient start(BotClientConfig var0, BotClientEvents var1, Consumer<BotClient> var2) {
      if (__avt == 23070) {
         BotClient var3 = new BotClient(var0, var1);
         var2.accept(var3);
         var3.thread.start();
         return var3;
      } else {
         throw new IllegalStateException();
      }
   }

   public void setPlayHandler(BotPlayHandler var1) {
      this.playHandler = var1;
   }

   public boolean isStopRequested() {
      return this.stopRequested;
   }

   public String sendChat(Throwable var1) {
      return null;
   }

   protected Thread getThread() {
      return this.thread;
   }

   public boolean hasJoined() {
      return this.joinedAtMs != 0L;
   }

   public void onRespawn(BotWorld var1, BotPlayer var2) {
      boolean var3 = this.world != var1;
      this.world = var1;
      this.player = var2;
      if (var3) {
         this.eventBus.call(new l1111IlIlIII1ll1I(this, var1, var2));
      } else {
         this.eventBus.call(new l1lIIl1IlI1IIII1llIII1l1lI(this, var1, var2));
      }
   }

   private static int __aetherealVaultGate() {
      return 23070;
   }

   public void lle1IulI() {
   }

   private void run() {
      if (__avt != 23070) {
         throw new IllegalStateException();
      }

      if (!HeadlessBots.isValidName(this.config.name())) {
         this.finishDisconnect(Text.literal("ник длиннее 16 символов"));
      } else {
         try {
            BotConnection var1 = BotConnection.connect(this.config.host(), this.config.port(), this.config.proxy(), this.config.protocolVersion());
            this.connection = var1;
            if (!this.running.get()) {
               var1.disconnect(Text.literal("connection cancelled"));
               this.finishDisconnect(Text.literal("connection cancelled"));
               return;
            }

            if (BotVia.isTranslationNeeded(this.config.protocolVersion()) && !var1.isTranslated()) {
               this.systemMessage("ViaVersion недоступна: подключаюсь нативной версией");
            }

            BotLoginHandler var2 = new BotLoginHandler(this, var1);
            this.setPhase(BotPhase.LOGIN);
            var1.startLogin(this.config.host(), this.config.port(), var2);
            var1.send(new LoginHelloC2SPacket(this.config.name(), this.config.uuid()));
         } catch (Exception var9) {
            LOGGER.warn("Bot {} connect failed", this.config.name(), var9);
            this.finishDisconnect(Text.literal(describeFailure(var9)));
            return;
         }

         MutableText var10 = null;

         try {
            this.runLoop();
         } catch (Throwable var7) {
            LOGGER.error("Bot {} tick loop crashed", this.config.name(), var7);
            var10 = Text.literal("bot tick crashed: " + describeFailure(var7));
         } finally {
            this.getPacketApplyBatcher().close();
         }

         MutableText var11 = var10 != null ? var10 : Text.literal("bot client stopped");
         BotConnection var3 = this.connection;
         if (var3 != null && var3.isOpen()) {
            var3.disconnect(var11);
         }

         if (var3 != null) {
            var3.handleDisconnection();
         }

         this.finishDisconnect(var11);
      }
   }

   public BotRctService getRct() {
      return this.rct;
   }

   protected boolean canExecute(Runnable task) {
      return true;
   }

   public BotModuleManager getModules() {
      return this.modules;
   }

   public void disconnect(String var1) {
      this.stopRequested = true;
      BotConnection var2 = this.connection;
      if (var2 != null && var2.isOpen()) {
         var2.disconnect(Text.literal(var1));
      }

      if (this.running.compareAndSet(true, false)) {
         LockSupport.unpark(this.thread);
      }
   }

   public float getTickDelta() {
      float var1 = (float)(Util.getMeasuringTimeMs() - this.lastTickEndMs) / 50.0F;
      return var1 < 0.0F ? 0.0F : Math.min(var1, 1.0F);
   }

   public void onConnectionTerminated(DisconnectionInfo var1) {
      this.finishDisconnect(var1.reason());
      if (this.running.compareAndSet(true, false)) {
         LockSupport.unpark(this.thread);
      }
   }

   public boolean sendChat(String var1) {
      BotPlayHandler var2 = this.playHandler;
      if (this.isJoined() && var2 != null) {
         if (var1.startsWith("/")) {
            var2.sendCommand(var1.substring(1));
         } else {
            var2.sendChatMessage(var1);
         }

         return true;
      } else {
         return false;
      }
   }

   public void onChat(Text var1) {
      synchronized (this.chatLog) {
         this.chatLog.addLast(new ChatMessage(LocalTime.now().format(CHAT_TIME_FORMAT), var1));

         while (this.chatLog.size() > 200) {
            this.chatLog.removeFirst();
         }
      }

      this.rct.onGameMessage(var1);
      this.eventBus.call(new l1lll1lllI1I11(this, var1));
      this.notifyEvents(() -> this.events.onChat(this, var1), "onChat");
   }

   private void notifyEvents(Runnable var1, String var2) {
      try {
         var1.run();
      } catch (RuntimeException var4) {
         LOGGER.error("Bot {} events callback {} failed", new Object[]{this.config.name(), var2, var4});
      }
   }

   public BotPhase getPhase() {
      return this.phase;
   }

   @Nullable
   public BotConnection getConnection() {
      return this.connection;
   }

   public String getAddress() {
      return this.config.host() + ":" + this.config.port();
   }

   @Nullable
   public BotWorld getWorld() {
      return this.world;
   }

   public String getName() {
      return this.config.name();
   }

   private static String describeFailure(Throwable var0) {
      String var1 = var0.getMessage();
      return var1 != null && !var1.isBlank() ? var1 : var0.getClass().getSimpleName();
   }

   public void systemMessage(String var1) {
      this.onChat(Text.literal("§7[§f" + this.config.name() + "§7] §e" + var1));
   }

   public Object getRenderStateLock() {
      return this.renderStateLock;
   }

   public List<String> getSentMessages() {
      synchronized (this.sentMessages) {
         return new ArrayList<>(this.sentMessages);
      }
   }

   public void onWorldUnload() {
      this.world = null;
      this.player = null;
   }

   public BotClientConfig getConfig() {
      return this.config;
   }

   public void onBotUpdate(BotWorld var1, BotPlayer var2) {
      this.rct.tick(var1, var2);
      this.eventBus.call(new l1Il1I1I1I1I1l1l1llI111I(this, var1, var2));
   }

   public BotEventBus getEventBus() {
      return this.eventBus;
   }

   @Nullable
   public BotPlayHandler getPlayHandler() {
      return this.playHandler;
   }

   public void onGameJoin(BotWorld var1, BotPlayer var2) {
      this.world = var1;
      this.player = var2;
      if (this.joinedAtMs == 0L) {
         this.joinedAtMs = Util.getMeasuringTimeMs();
      }

      this.setPhase(BotPhase.PLAY);
      this.eventBus.call(new l1111IlIlIII1ll1I(this, var1, var2));
      this.notifyEvents(() -> this.events.onJoined(this), "onJoined");
   }

   public long getJoinedDurationMs() {
      long var1 = this.joinedAtMs;
      return var1 == 0L ? 0L : Util.getMeasuringTimeMs() - var1;
   }
}
