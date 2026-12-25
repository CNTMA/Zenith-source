package org.zenith.base.bot.client;

import com.google.gson.JsonArray;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.mojang.logging.LogUtils;
import io.netty.bootstrap.Bootstrap;
import io.netty.channel.Channel;
import io.netty.channel.ChannelFuture;
import io.netty.channel.ChannelInitializer;
import io.netty.channel.ChannelOption;
import io.netty.channel.EventLoopGroup;
import io.netty.channel.socket.nio.NioSocketChannel;
import io.netty.handler.proxy.ProxyHandler;
import io.netty.handler.timeout.ReadTimeoutHandler;
import io.netty.resolver.NoopAddressResolverGroup;
import io.netty.util.concurrent.Future;
import java.lang.runtime.ObjectMethods;
import java.net.InetSocketAddress;
import java.net.SocketTimeoutException;
import java.net.UnknownHostException;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashSet;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Set;
import java.util.Map.Entry;
import java.util.concurrent.ArrayBlockingQueue;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.Executors;
import java.util.concurrent.RejectedExecutionException;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.ScheduledFuture;
import java.util.concurrent.ThreadFactory;
import java.util.concurrent.ThreadLocalRandom;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicLong;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.network.ServerAddress;
import net.minecraft.network.NetworkingBackend;
import net.minecraft.text.Text;
import org.jetbrains.annotations.Nullable;
import org.zenith.I11IlIlI1II111IIIlIIlI1l;
import org.zenith.base.bot.modules.BotModuleManager;
import org.zenith.base.bot.modules.api.BotModule;
import org.zenith.base.bot.net.BotConnection;
import org.zenith.base.bot.net.BotProxy;
import org.zenith.base.bot.via.BotProtocolVersions;

public final class HeadlessBots {
   private static final long MASS_CONNECT_STAGGER_MS = 500L;
   private static final int MAX_MASS_CONNECT_BOTS = 256;
   public static final int MAX_NAME_LENGTH = 16;
   private static final long RECONNECT_BASE_DELAY_MS = 5000L;
   private static final long RECONNECT_MAX_DELAY_MS = 60000L;
   private static final long VERSION_RETRY_DELAY_MS = 1000L;
   private static final int MAX_RECONNECT_ATTEMPTS = 8;
   private static final long STABLE_SESSION_MS = 60000L;
   private static final long SAVE_DEBOUNCE_MS = 1000L;
   private static final long AUTOSAVE_INTERVAL_MS = 15000L;
   private static final String[] FINAL_KICK_MARKERS = new String[]{
      "another location", "другого места", "duplicate", "banned", "забан", "whitelist", "белом списке", "online-mode server"
   };
   private static final String[] VERSION_KICK_MARKERS = new String[]{"outdated", "incompatible", "please use", "устарел", "несовместим", "используйте"};
   private static final Pattern VERSION_PATTERN = Pattern.compile("\\b1\\.\\range{1,2}(?:\\.\\range{1,2})?\\b");
   private static final Map<String, BotClient> BOTS = new ConcurrentHashMap<>();
   private static final Map<String, HeadlessBots.SavedBot> SAVED = new LinkedHashMap<>();
   private static final Map<String, JsonObject> PROFILES = new ConcurrentHashMap<>();
   private static final ScheduledExecutorService CONNECT_DELAY_EXECUTOR = Executors.newSingleThreadScheduledExecutor(var0 -> {
      Thread var1 = new Thread(var0, "hbot-connect-delay");
      var1.setDaemon(true);
      return var1;
   });
   private static final AtomicLong CONNECT_BATCH_GENERATION = new AtomicLong();
   private static final Map<String, Integer> RECONNECT_ATTEMPTS = new ConcurrentHashMap<>();
   private static final Map<String, ScheduledFuture<?>> RECONNECT_TASKS = new ConcurrentHashMap<>();
   private static final AtomicBoolean SAVE_SCHEDULED = new AtomicBoolean();
   private static final AtomicBoolean AUTOSAVE_STARTED = new AtomicBoolean();
   private static final Object SAVE_LOCK = new Object();
   private static String lastSavedState;
   private static volatile String lastAddress = "";
   private static volatile boolean autoReconnect = true;
   private static final Set<String> SAVED_PROXIES = ConcurrentHashMap.newKeySet();
   private static final Map<String, HeadlessBots.ProxyPingState> PROXY_PINGS = new ConcurrentHashMap<>();
   private static final String PROXY_PING_TARGET_HOST = "mc.holyworld.ru";
   private static final int PROXY_PING_TARGET_PORT = 25565;
   private static final long PROXY_PING_INTERVAL_MS = 10000L;
   private static final long PROXY_PING_TIMEOUT_MS = 5000L;
   private static final int MAX_PENDING_PROXY_PINGS = 64;
   private static final ThreadPoolExecutor PROXY_PING_EXECUTOR = new ThreadPoolExecutor(
      2, 2, 0L, TimeUnit.MILLISECONDS, new ArrayBlockingQueue<>(64), new ThreadFactory() {
         private int index;
         private static final int __avt = 23070;

         @Override
         public synchronized Thread newThread(Runnable var1) {
            if (__avt == 23070) {
               Thread var2 = new Thread(var1, "hbot-proxy-ping-" + this.index++);
               var2.setDaemon(true);
               return var2;
            } else {
               throw new IllegalStateException();
            }
         }

         private static int __aetherealVaultGate() {
            return 23070;
         }
      }
   );
   private static final int __avt = __aetherealVaultGate();

   public static int getProtocolVersion(String var0) {
      synchronized (SAVED) {
         HeadlessBots.SavedBot var2 = SAVED.get(key(var0));
         return var2 == null ? -1 : var2.protocolVersion();
      }
   }

   private static void connectMassBatch(List<String> var0, int var1, String var2, int var3, long var4) {
      if (CONNECT_BATCH_GENERATION.get() == var4 && var1 < var0.size()) {
         connect((String)var0.get(var1), var2, var3);
         int var6 = var1 + 1;
         if (var6 < var0.size()) {
            CONNECT_DELAY_EXECUTOR.schedule(() -> connectMassBatch(var0, var6, var2, var3, var4), 500L, TimeUnit.MILLISECONDS);
         }
      }
   }

   public static void setAutoReconnect(boolean var0) {
      autoReconnect = var0;
      if (!var0) {
         for (String var2 : List.copyOf(RECONNECT_TASKS.keySet())) {
            cancelReconnect(var2);
         }
      }

      requestSave();
   }

   public static boolean removeProxy(String var0) {
      String var1 = var0 == null ? "" : var0.trim();
      if (var1.isBlank()) {
         return false;
      }

      boolean var2 = SAVED_PROXIES.removeIf(var1x -> var1x.equals(var1));
      synchronized (SAVED) {
         for (Entry var5 : SAVED.entrySet()) {
            HeadlessBots.SavedBot var6 = (HeadlessBots.SavedBot)var5.getValue();
            if (var6.proxy() != null && var6.proxy().equals(var1)) {
               var5.setValue(new HeadlessBots.SavedBot(var6.name(), null, var6.protocolVersion()));
               var2 = true;
            }
         }
      }

      PROXY_PINGS.remove(proxyPingKey(var1));
      if (var2) {
         savePersistentState();
      }

      return var2;
   }

   public static void persistProfile(BotClient var0) {
      if (isSaved(var0.getName())) {
         PROFILES.put(key(var0.getName()), buildProfile(var0));
      }
   }

   public static void loadPersistentState() {
      JsonObject var0 = BotPersistence.load();
      if (var0 != null) {
         synchronized (SAVED) {
            SAVED.clear();
         }

         PROFILES.clear();
         SAVED_PROXIES.clear();
         loadState(var0);
      }

      if (AUTOSAVE_STARTED.compareAndSet(false, true)) {
         CONNECT_DELAY_EXECUTOR.scheduleWithFixedDelay(HeadlessBots::savePersistentState, 15000L, 15000L, TimeUnit.MILLISECONDS);
      }
   }

   @Nullable
   public static String getActiveProxy(String var0) {
      BotClient var1 = get(var0);
      if (var1 != null && var1.getPhase() != BotPhase.DISCONNECTED) {
         String var2 = var1.getConfig().proxy();
         return var2 != null && !var2.isBlank() ? var2 : null;
      } else {
         return null;
      }
   }

   public static String proxyLabel(@Nullable String var0) {
      if (var0 != null && !var0.isBlank()) {
         try {
            BotProxy var1 = BotProxy.parse(var0);
            if (var1 != null) {
               String var5 = var1.host() + ":" + var1.port();
               return var1.type() == BotProxy.Type.SOCKS5 ? var5 : var1.type().name().toLowerCase(Locale.ROOT) + " " + var5;
            }
         } catch (IllegalArgumentException var3) {
         }

         String var4 = var0.trim();
         int var2 = var4.lastIndexOf(64);
         return var2 >= 0 ? var4.substring(var2 + 1) : var4;
      } else {
         return "";
      }
   }

   public static void setModuleEnabled(String var0, String var1, boolean var2) {
      JsonObject var3 = PROFILES.get(key(var0));
      JsonObject var4 = var3 == null ? new JsonObject() : var3.deepCopy();
      JsonObject var5 = var4.has(var1) && var4.get(var1).isJsonObject() ? var4.getAsJsonObject(var1) : new JsonObject();
      var5.addProperty("enabled", var2);
      var4.add(var1, var5);
      PROFILES.put(key(var0), var4);
      BotClient var6 = get(var0);
      if (var6 != null && var6.getPhase() != BotPhase.DISCONNECTED) {
         var6.execute(() -> {
            var6.getModules().setEnabled(var1, var2);
            if (var6.hasJoined()) {
               persistProfile(var6);
            }
         });
      }

      requestSave();
   }

   private static boolean isSaved(String var0) {
      synchronized (SAVED) {
         return SAVED.containsKey(key(var0));
      }
   }

   @Nullable
   public static String getProxy(String var0) {
      synchronized (SAVED) {
         HeadlessBots.SavedBot var2 = SAVED.get(key(var0));
         return var2 == null ? null : var2.proxy();
      }
   }

   public static Thread addProxies(Runnable var0) {
      return null;
   }

   private static boolean containsProxy(Collection<String> var0, String var1) {
      for (String var3 : var0) {
         if (var3.equals(var1)) {
            return true;
         }
      }

      return false;
   }

   public static boolean isValidProxy(String var0) {
      try {
         return BotProxy.parse(var0) != null;
      } catch (IllegalArgumentException var2) {
         return false;
      }
   }

   private static void handleDisconnected(BotClient var0, Text var1) {
      String var2 = key(var0.getName());
      if (var0.getJoinedDurationMs() >= 60000L) {
         RECONNECT_ATTEMPTS.remove(var2);
      }

      String var3 = var1.getString().toLowerCase(Locale.ROOT);
      if (!autoReconnect || var0.isStopRequested() || !isValidName(var0.getName()) || containsAny(var3, FINAL_KICK_MARKERS)) {
         RECONNECT_ATTEMPTS.remove(var2);
      } else if (!var0.hasJoined() && adoptServerVersion(var0, var3)) {
         scheduleReconnect(var0, var2, 1000L);
      } else {
         int var4 = RECONNECT_ATTEMPTS.merge(var2, 1, Integer::sum);
         if (var4 > 8) {
            RECONNECT_ATTEMPTS.remove(var2);
            info("[бот " + var0.getName() + "] не подключился за 8 попыток, больше не пробую");
         } else {
            long var5 = Math.min(60000L, 5000L << var4 - 1);
            long var7 = var5 + ThreadLocalRandom.current().nextLong(var5 / 2L + 1L);
            info("[бот " + var0.getName() + "] переподключусь через " + var7 / 1000L + " с (" + var4 + "/8)");
            scheduleReconnect(var0, var2, var7);
         }
      }
   }

   private static String key(String var0) {
      return var0.toLowerCase(Locale.ROOT);
   }

   public static int distributeProxies() {
      ArrayList var0 = new ArrayList();

      for (String var2 : getProxyPool()) {
         HeadlessBots.ProxyPingState var3 = PROXY_PINGS.get(proxyPingKey(var2));
         if (var3 == null || var3.status != HeadlessBots.ProxyPingStatus.FAILED) {
            var0.add(var2);
         }
      }

      if (var0.isEmpty()) {
         return 0;
      }

      LinkedHashMap var12 = new LinkedHashMap();

      for (String var15 : var0) {
         var12.put(var15, getProxyUseCount(var15));
      }

      int var14 = 0;
      synchronized (SAVED) {
         for (Entry var5 : SAVED.entrySet()) {
            HeadlessBots.SavedBot var6 = (HeadlessBots.SavedBot)var5.getValue();
            if (var6.proxy() == null || var6.proxy().isBlank()) {
               String var7 = null;

               for (Entry var9 : var12.entrySet()) {
                  if (var7 == null || (Integer)var9.getValue() < (Integer)var12.get(var7)) {
                     var7 = (String)var9.getKey();
                  }
               }

               var12.merge(var7, 1, Integer::sum);
               var5.setValue(new HeadlessBots.SavedBot(var6.name(), var7, var6.protocolVersion()));
               var14++;
            }
         }
      }

      if (var14 > 0) {
         savePersistentState();
      }

      return var14;
   }

   public static List<String> allNames() {
      ArrayList var0 = new ArrayList();
      HashSet var1 = new HashSet();
      synchronized (SAVED) {
         for (HeadlessBots.SavedBot var4 : SAVED.values()) {
            var0.add(var4.name());
            var1.add(key(var4.name()));
         }
      }

      for (BotClient var8 : BOTS.values()) {
         if (var1.add(key(var8.getName()))) {
            var0.add(var8.getName());
         }
      }

      return var0;
   }

   public static boolean isOnline(String var0) {
      BotClient var1 = get(var0);
      return var1 != null && var1.getPhase() != BotPhase.DISCONNECTED;
   }

   public static List<String> getProxyUsers(String var0) {
      ArrayList var1 = new ArrayList();
      String var2 = var0 == null ? "" : var0.trim();
      if (var2.isBlank()) {
         return var1;
      }

      synchronized (SAVED) {
         for (HeadlessBots.SavedBot var5 : SAVED.values()) {
            if (var5.proxy() != null && var5.proxy().equals(var2)) {
               var1.add(var5.name());
            }
         }

         return var1;
      }
   }

   private static void requestSave() {
      if (SAVE_SCHEDULED.compareAndSet(false, true)) {
         CONNECT_DELAY_EXECUTOR.schedule(() -> {
            SAVE_SCHEDULED.set(false);
            savePersistentState();
         }, 1000L, TimeUnit.MILLISECONDS);
      }
   }

   public static int getProxyUseCount(String var0) {
      String var1 = var0 == null ? "" : var0.trim();
      if (var1.isBlank()) {
         return 0;
      }

      int var2 = 0;
      synchronized (SAVED) {
         for (HeadlessBots.SavedBot var5 : SAVED.values()) {
            if (var5.proxy() != null && var5.proxy().equals(var1)) {
               var2++;
            }
         }

         return var2;
      }
   }

   private static void pingProxy(String var0, HeadlessBots.ProxyPingState var1) {
      long var2 = System.nanoTime();

      try {
         BotProxy var4 = BotProxy.parse(var0);
         if (var4 == null) {
            throw new IllegalArgumentException("Invalid proxy");
         }

         final ProxyHandler var5 = var4.createHandler();
         InetSocketAddress var6 = proxyPingTarget(var4);
         EventLoopGroup var7 = NetworkingBackend.remote(false).getEventLoopGroup();
         Bootstrap var8 = (Bootstrap)((Bootstrap)((Bootstrap)((Bootstrap)new Bootstrap().group(var7)).channel(NioSocketChannel.class))
               .resolver(NoopAddressResolverGroup.INSTANCE)
               .option(ChannelOption.CONNECT_TIMEOUT_MILLIS, 5000))
            .handler(new ChannelInitializer<Channel>() {
               private static final int __avt = 23070;

               private static int __aetherealVaultGate() {
                  return 23070;
               }

               protected void initChannel(Channel var1) {
                  if (__avt == 23070) {
                     var1.pipeline().addLast("timeout", new ReadTimeoutHandler((int)Math.ceil(5.0)));
                     var1.pipeline().addLast("proxy", var5);
                  } else {
                     throw new IllegalStateException();
                  }
               }
            });
         ChannelFuture var9 = var8.connect(var6);
         Channel var10 = var9.channel();

         try {
            if (!var9.await(5000L)) {
               var9.cancel(true);
               throw new SocketTimeoutException("Proxy connect timeout");
            }

            if (!var9.isSuccess()) {
               throw asException(var9.cause());
            }

            Future var11 = var5.connectFuture();
            if (!var11.await(5000L)) {
               throw new SocketTimeoutException("Proxy handshake timeout");
            }

            if (!var11.isSuccess()) {
               throw asException(var11.cause());
            }
         } finally {
            var10.close();
         }

         int var23 = Math.max(1, Math.round((float)(System.nanoTime() - var2) / 1000000.0F));
         synchronized (var1) {
            var1.latencyMs = var23;
            var1.status = HeadlessBots.ProxyPingStatus.OK;
            var1.inFlight = false;
         }
      } catch (Throwable var22) {
         synchronized (var1) {
            var1.latencyMs = -1;
            var1.status = HeadlessBots.ProxyPingStatus.FAILED;
            var1.inFlight = false;
         }
      }
   }

   public static void recheckProxies() {
      for (String var1 : getProxyPool()) {
         requestProxyPing(var1, true);
      }
   }

   public static HeadlessBots.ProxyPingSnapshot getProxyPing(String var0) {
      String var1 = var0 == null ? "" : var0.trim();
      if (var1.isBlank()) {
         return new HeadlessBots.ProxyPingSnapshot(HeadlessBots.ProxyPingStatus.UNKNOWN, -1);
      }

      HeadlessBots.ProxyPingState var2 = requestProxyPing(var1, false);
      return new HeadlessBots.ProxyPingSnapshot(var2.status, var2.latencyMs);
   }

   private static HeadlessBots.ProxyPingState requestProxyPing(String var0, boolean var1) {
      String var2 = var0 == null ? "" : var0.trim();
      if (var2.isBlank()) {
         return new HeadlessBots.ProxyPingState();
      }

      HeadlessBots.ProxyPingState var3 = PROXY_PINGS.computeIfAbsent(proxyPingKey(var2), var0x -> new HeadlessBots.ProxyPingState());
      long var4 = System.currentTimeMillis();
      synchronized (var3) {
         if (var3.inFlight) {
            return var3;
         }

         if (!var1 && var3.status != HeadlessBots.ProxyPingStatus.UNKNOWN && var4 - var3.lastStartedAt < 10000L) {
            return var3;
         }

         var3.inFlight = true;
         if (var3.status == HeadlessBots.ProxyPingStatus.UNKNOWN) {
            var3.status = HeadlessBots.ProxyPingStatus.CHECKING;
         }

         var3.lastStartedAt = var4;
      }

      try {
         PROXY_PING_EXECUTOR.execute(() -> pingProxy(var2, var3));
      } catch (RejectedExecutionException var10) {
         synchronized (var3) {
            var3.latencyMs = -1;
            var3.status = HeadlessBots.ProxyPingStatus.FAILED;
            var3.inFlight = false;
         }
      }

      return var3;
   }

   public static List<HeadlessBots.SavedBot> savedBots() {
      synchronized (SAVED) {
         return List.copyOf(SAVED.values());
      }
   }

   public static Collection<BotClient> all() {
      return BOTS.values();
   }

   private static void scheduleReconnect(BotClient var0, String var1, long var2) {
      BotClientConfig var4 = var0.getConfig();
      RECONNECT_TASKS.put(var1, CONNECT_DELAY_EXECUTOR.schedule(() -> {
         RECONNECT_TASKS.remove(var1);
         if (!var0.isStopRequested()) {
            String var3 = isSaved(var4.name()) ? getProxy(var4.name()) : var4.proxy();
            if (var3 == null && var4.proxy() != null) {
               RECONNECT_ATTEMPTS.remove(var1);
               info("[бот " + var4.name() + "] прокси удалён, переподключение отменено");
            } else {
               startClient(new BotClientConfig(var4.name(), var4.uuid(), var4.host(), var4.port(), var3, var4.brand(), getProtocolVersion(var4.name())));
            }
         }
      }, var2, TimeUnit.MILLISECONDS));
   }

   public static boolean hasProxy(String var0) {
      String var1 = getProxy(var0);
      return var1 != null && !var1.isBlank();
   }

   public static BotClient connect(String var0, String var1, int var2) {
      if (__avt == 23070) {
         add(var0);
         setLastAddress(var1 + (var2 == 25565 ? "" : ":" + var2));
         return connect(BotClientConfig.offline(var0, var1, var2, getProxy(var0), getProtocolVersion(var0)));
      } else {
         throw new IllegalStateException();
      }
   }

   public static boolean addProxy(String var0) {
      String var1 = var0 == null ? "" : var0.trim();
      if (!var1.isBlank() && !containsProxy(SAVED_PROXIES, var1)) {
         SAVED_PROXIES.add(var1);
         requestProxyPing(var1, true);
         return true;
      } else {
         return false;
      }
   }

   @Nullable
   public static BotClient get(String var0) {
      return BOTS.get(key(var0));
   }

   private static boolean cancelReconnect(String var0) {
      RECONNECT_ATTEMPTS.remove(var0);
      ScheduledFuture var1 = RECONNECT_TASKS.remove(var0);
      return var1 != null && var1.cancel(false);
   }

   public static boolean disconnect(String var0) {
      boolean var1 = cancelReconnect(key(var0));
      BotClient var2 = BOTS.get(key(var0));
      if (var2 == null) {
         return var1;
      }

      var2.disconnect("disconnected by user");
      BOTS.remove(key(var0), var2);
      return true;
   }

   public static void disconnectAll() {
      CONNECT_BATCH_GENERATION.incrementAndGet();

      for (String var1 : List.copyOf(RECONNECT_TASKS.keySet())) {
         cancelReconnect(var1);
      }

      for (BotClient var3 : BOTS.values()) {
         var3.disconnect("disconnected by user");
      }

      BOTS.clear();
   }

   public static String getLastAddress() {
      return lastAddress;
   }

   public static boolean isReconnecting(String var0) {
      return RECONNECT_TASKS.containsKey(key(var0));
   }

   private static boolean adoptServerVersion(BotClient var0, String var1) {
      if (!containsAny(var1, VERSION_KICK_MARKERS)) {
         return false;
      }

      BotProtocolVersions.Entry var2 = null;
      Matcher var3 = VERSION_PATTERN.matcher(var1);

      while (var3.find()) {
         for (BotProtocolVersions.Entry var5 : BotProtocolVersions.ENTRIES) {
            if (var5.label().equals(var3.group())) {
               var2 = var5;
            }
         }
      }

      int var6 = var0.getConfig().protocolVersion() <= 0 ? -1 : var0.getConfig().protocolVersion();
      if (var2 != null && var2.protocol() != var6) {
         setProtocolVersion(var0.getName(), var2.protocol());
         info("[бот " + var0.getName() + "] сервер просит " + var2.label() + ", переключаю версию");
         return true;
      } else {
         return false;
      }
   }

   public static boolean isAutoReconnect() {
      return autoReconnect;
   }

   public static int[] addProxies(String var0) {
      int var1 = 0;
      int var2 = 0;
      if (var0 == null) {
         return new int[]{0, 0};
      }

      for (String var6 : var0.split("[\\s,;]+")) {
         String var7 = var6.trim();
         if (!var7.isEmpty()) {
            if (!isValidProxy(var7)) {
               var2++;
            } else if (addProxy(var7)) {
               var1++;
            }
         }
      }

      if (var1 > 0) {
         savePersistentState();
      }

      return new int[]{var1, var2};
   }

   private static JsonObject buildProfile(BotClient var0) {
      JsonObject var1 = new JsonObject();

      for (BotModule var3 : var0.getModules().getModules()) {
         var1.add(var3.getName(), var3.save());
      }

      return var1;
   }

   public static void remove(String var0) {
      synchronized (SAVED) {
         SAVED.remove(key(var0));
      }

      disconnect(var0);
      PROFILES.remove(key(var0));
      requestSave();
   }

   public static boolean isValidName(@Nullable String var0) {
      if (var0 == null) {
         return false;
      }

      int var1 = var0.trim().length();
      return var1 >= 1 && var1 <= 16;
   }

   public static JsonObject saveState() {
      for (BotClient var1 : BOTS.values()) {
         if (var1.isJoined() && isSaved(var1.getName())) {
            JsonObject var2 = buildProfile(var1);
            if (var1.isJoined()) {
               PROFILES.put(key(var1.getName()), var2);
            }
         }
      }

      JsonObject var8 = new JsonObject();
      JsonArray var9 = new JsonArray();
      synchronized (SAVED) {
         for (HeadlessBots.SavedBot var4 : SAVED.values()) {
            JsonObject var5 = new JsonObject();
            var5.addProperty("name", var4.name());
            if (var4.proxy() != null) {
               var5.addProperty("proxy", var4.proxy());
            }

            if (var4.protocolVersion() > 0) {
               var5.addProperty("version", var4.protocolVersion());
            }

            var9.add(var5);
         }
      }

      var8.add("savedBots", var9);
      JsonObject var11 = new JsonObject();

      for (Entry var14 : PROFILES.entrySet()) {
         var11.add((String)var14.getKey(), (JsonElement)var14.getValue());
      }

      var8.add("botProfiles", var11);
      JsonArray var13 = new JsonArray();

      for (String var16 : getProxyPool()) {
         var13.add(var16);
      }

      var8.add("proxyPool", var13);
      var8.addProperty("lastAddress", lastAddress);
      var8.addProperty("autoReconnect", autoReconnect);
      return var8;
   }

   public static boolean add(String var0) {
      if (var0 != null && !var0.isBlank()) {
         String var1 = var0.trim();
         if (!isValidName(var1)) {
            return false;
         }

         synchronized (SAVED) {
            HeadlessBots.SavedBot var3 = SAVED.putIfAbsent(key(var1), new HeadlessBots.SavedBot(var1, null, -1));
            if (var3 != null) {
               return false;
            }
         }

         requestSave();
         return true;
      } else {
         return false;
      }
   }

   public static boolean isModuleEnabledInProfile(String var0, String var1) {
      JsonObject var2 = PROFILES.get(key(var0));
      boolean var3 = BotModuleManager.isEnabledByDefault(var1);
      if (var2 != null && var2.has(var1) && var2.get(var1).isJsonObject()) {
         JsonObject var4 = var2.getAsJsonObject(var1);
         return var4.has("enabled") ? var4.get("enabled").getAsBoolean() : var3;
      } else {
         return var3;
      }
   }

   private static boolean containsAny(String var0, String[] var1) {
      for (String var5 : var1) {
         if (var0.contains(var5)) {
            return true;
         }
      }

      return false;
   }

   private static Exception asException(Throwable var0) {
      return var0 instanceof Exception var1 ? var1 : new Exception(var0);
   }

   private static void addUniqueProxy(List<String> var0, String var1) {
      String var2 = var1 == null ? "" : var1.trim();
      if (!var2.isBlank() && !containsProxy(var0, var2)) {
         var0.add(var2);
      }
   }

   public static List<String> getProxyPool() {
      ArrayList var0 = new ArrayList();

      for (String var2 : SAVED_PROXIES) {
         addUniqueProxy(var0, var2);
      }

      synchronized (SAVED) {
         for (HeadlessBots.SavedBot var3 : SAVED.values()) {
            if (var3.proxy() != null) {
               addUniqueProxy(var0, var3.proxy());
            }
         }
      }

      return List.copyOf(var0);
   }

   public static void savePersistentState() {
      try {
         JsonObject var0 = saveState();
         String var1 = var0.toString();
         synchronized (SAVE_LOCK) {
            if (!var1.equals(lastSavedState)) {
               BotPersistence.save(var0);
               lastSavedState = var1;
            }
         }
      } catch (Throwable var5) {
         LogUtils.getLogger().warn("Failed to save bots state", var5);
      }
   }

   private static void info(String var0) {
      MinecraftClient var1 = MinecraftClient.getInstance();
      if (var1 != null) {
         var1.execute(() -> I11IlIlI1II111IIIlIIlI1l.II1Il11l111II11IIl(I11IlIlI1II111IIIlIIlI1l.II1Il11l111II11IIl.vV, var0));
      }
   }

   public static void setLastAddress(String var0) {
      lastAddress = var0 == null ? "" : var0.trim();
   }

   private static void applyProfile(BotClient var0) {
      JsonObject var1 = PROFILES.get(key(var0.getName()));
      if (var1 != null) {
         for (BotModule var3 : var0.getModules().getModules()) {
            if (var1.has(var3.getName()) && var1.get(var3.getName()).isJsonObject()) {
               try {
                  var3.load(var1.getAsJsonObject(var3.getName()));
               } catch (RuntimeException var5) {
                  LogUtils.getLogger().warn("Bot {}: failed to apply profile of {}", new Object[]{var0.getName(), var3.getName(), var5});
               }
            }
         }
      }
   }

   public static void getActiveProxy(String var0, String var1, boolean var2) {
   }

   public static void connectAll(Collection<String> var0, String var1, int var2) {
      if (var0 != null && !var0.isEmpty()) {
         long var3 = CONNECT_BATCH_GENERATION.incrementAndGet();
         ArrayList var5 = new ArrayList();

         for (String var7 : var0) {
            if (var5.size() >= 256) {
               break;
            }

            if (var7 != null && !var7.isBlank()) {
               var5.add(var7.trim());
            }
         }

         if (!var5.isEmpty()) {
            connectMassBatch(var5, 0, var1, var2, var3);
         }
      }
   }

   private static InetSocketAddress proxyPingTarget(BotProxy var0) throws UnknownHostException {
      String var1 = lastAddress;
      if (!var1.isBlank() && ServerAddress.isValid(var1)) {
         ServerAddress var2 = ServerAddress.parse(var1);
         return BotConnection.proxyTarget(var0, var2.getAddress(), var2.getPort());
      } else {
         return BotConnection.proxyTarget(var0, "mc.holyworld.ru", 25565);
      }
   }

   public static void setProxy(String var0, @Nullable String var1) {
      String var2 = var1 != null && !var1.isBlank() ? var1.trim() : null;
      if (var2 != null) {
         addProxy(var2);
      }

      synchronized (SAVED) {
         HeadlessBots.SavedBot var4 = SAVED.get(key(var0));
         if (var4 != null) {
            SAVED.put(key(var0), new HeadlessBots.SavedBot(var4.name(), var2, var4.protocolVersion()));
         }
      }

      requestSave();
   }

   public static void setProtocolVersion(String var0, int var1) {
      int var2 = var1 <= 0 ? -1 : var1;
      synchronized (SAVED) {
         HeadlessBots.SavedBot var4 = SAVED.get(key(var0));
         if (var4 != null) {
            SAVED.put(key(var0), new HeadlessBots.SavedBot(var4.name(), var4.proxy(), var2));
         }
      }

      requestSave();
   }

   public static void loadState(JsonObject var0) {
      if (var0 != null) {
         if (var0.has("BotData") && var0.get("BotData").isJsonObject()) {
            var0 = var0.getAsJsonObject("BotData");
         }

         if (var0.has("savedBots") && var0.get("savedBots").isJsonArray()) {
            JsonArray var1 = var0.getAsJsonArray("savedBots");
            synchronized (SAVED) {
               for (int var3 = 0; var3 < var1.size(); var3++) {
                  try {
                     if (var1.get(var3).isJsonObject()) {
                        JsonObject var4 = var1.get(var3).getAsJsonObject();
                        String var5 = var4.get("name").getAsString();
                        String var6 = var4.has("proxy") ? var4.get("proxy").getAsString() : null;
                        int var7 = var4.has("version") ? var4.get("version").getAsInt() : -1;
                        if (var5 != null && !var5.isBlank()) {
                           SAVED.putIfAbsent(key(var5), new HeadlessBots.SavedBot(var5.trim(), var6, var7));
                           if (var6 != null && !var6.isBlank()) {
                              addProxy(var6);
                           }
                        }
                     } else {
                        String var17 = var1.get(var3).getAsString();
                        if (var17 != null && !var17.isBlank()) {
                           SAVED.putIfAbsent(key(var17), new HeadlessBots.SavedBot(var17.trim(), null, -1));
                        }
                     }
                  } catch (Exception var10) {
                  }
               }
            }
         }

         if (var0.has("botProfiles") && var0.get("botProfiles").isJsonObject()) {
            JsonObject var12 = var0.getAsJsonObject("botProfiles");

            for (String var16 : var12.keySet()) {
               if (var12.get(var16).isJsonObject()) {
                  PROFILES.put(var16.toLowerCase(Locale.ROOT), var12.getAsJsonObject(var16));
               }
            }
         }

         if (var0.has("proxyPool") && var0.get("proxyPool").isJsonArray()) {
            JsonArray var13 = var0.getAsJsonArray("proxyPool");

            for (int var15 = 0; var15 < var13.size(); var15++) {
               try {
                  addProxy(var13.get(var15).getAsString());
               } catch (Exception var9) {
               }
            }
         }

         if (var0.has("lastAddress")) {
            setLastAddress(var0.get("lastAddress").getAsString());
         }

         if (var0.has("autoReconnect")) {
            autoReconnect = var0.get("autoReconnect").getAsBoolean();
         }
      }
   }

   private static String proxyPingKey(String var0) {
      return var0 == null ? "" : var0.trim();
   }

   private static int __aetherealVaultGate() {
      return 23070;
   }

   public static BotClient connect(BotClientConfig var0) {
      if (__avt == 23070) {
         cancelReconnect(key(var0.name()));
         return startClient(var0);
      } else {
         throw new IllegalStateException();
      }
   }

   private static BotClient startClient(BotClientConfig var0) {
      String var1 = key(var0.name());
      BotClient var2 = BOTS.get(var1);
      if (var2 != null && var2.getPhase() != BotPhase.DISCONNECTED) {
         return var2;
      }

      BotClient var3 = BotClient.start(var0, new HeadlessBots.ChatReportingEvents(), HeadlessBots::applyProfile);
      BOTS.put(var1, var3);
      if (var3.getPhase() == BotPhase.DISCONNECTED) {
         BOTS.remove(var1, var3);
      }

      return var3;
   }

   private HeadlessBots() {
   }

   public static final class ChatReportingEvents implements BotClientEvents {
      private static final int __avt = 23070;

      private static int __aetherealVaultGate() {
         return 23070;
      }

      @Override
      public void onJoined(BotClient var1) {
         if (__avt == 23070) {
            HeadlessBots.info("[бот " + var1.getName() + "] зашёл в мир");
         } else {
            throw new IllegalStateException();
         }
      }

      @Override
      public void onDisconnected(BotClient var1, Text var2) {
         if (__avt == 23070) {
            HeadlessBots.BOTS.remove(var1.getName().toLowerCase(Locale.ROOT), var1);
            HeadlessBots.info("[бот " + var1.getName() + "] отключён: " + var2.getString());
            HeadlessBots.handleDisconnected(var1, var2);
         } else {
            throw new IllegalStateException();
         }
      }
   }

   public static final class ProxyPingSnapshot {
      private final HeadlessBots.ProxyPingStatus status;
      private final int latencyMs;
      private static final int __avt = 23070;

      private static int __aetherealVaultGate() {
         return 23070;
      }

      public String label() {
         if (__avt == 23070) {
            return switch (this.status) {
               case UNKNOWN -> "--";
               case CHECKING -> this.latencyMs >= 0 ? this.latencyMs + "ms" : "--";
               case OK -> this.latencyMs + "ms";
               case FAILED -> "err";
            };
         } else {
            throw new IllegalStateException();
         }
      }

      public ProxyPingSnapshot(HeadlessBots.ProxyPingStatus var1, int var2) {
         this.status = var1;
         this.latencyMs = var2;
      }

      @Override
      public final String toString() {
         return "ProxyPingSnapshot[" + "status=" + this.status + ", " + "latencyMs=" + this.latencyMs + "]";
      }
   }

   public static final class ProxyPingState {
      private volatile HeadlessBots.ProxyPingStatus status = HeadlessBots.ProxyPingStatus.UNKNOWN;
      private volatile int latencyMs = -1;
      private volatile long lastStartedAt;
      private volatile boolean inFlight;
      private static final int __avt = 0;

      private static int __aetherealVaultGate() {
         return 0;
      }
   }

   public enum ProxyPingStatus {
      UNKNOWN,
      CHECKING,
      OK,
      FAILED;

      private static final int __avt = __aetherealVaultGate();

      private static int __aetherealVaultGate() {
         return 23070;
      }
   }

   public static final class SavedBot {
      private final String name;
      @Nullable
      private final String proxy;
      private final int protocolVersion;
      private static final int __avt = 23070;

      private static int __aetherealVaultGate() {
         return 23070;
      }

      @Override
      public final String toString() {
         return "SavedBot[" + "name=" + this.name + ", " + "proxy=" + this.proxy + ", " + "protocolVersion=" + this.protocolVersion + "]";
      }

      public int toString_R1() {
         return 0;
      }

      @Override
      public final int hashCode() {
         return java.util.Objects.hash(this.name, this.proxy, this.protocolVersion);
      }

      public SavedBot(String var1, @Nullable String var2, int var3) {
         this.name = var1;
         this.proxy = var2;
         this.protocolVersion = var3;
      }
   }
}
