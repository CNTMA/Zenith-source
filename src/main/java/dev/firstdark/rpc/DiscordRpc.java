package dev.firstdark.rpc;

import com.google.gson.Gson;
import com.google.gson.JsonObject;
import com.google.gson.JsonPrimitive;
import dev.firstdark.rpc.connection.RPCConnection;
import dev.firstdark.rpc.enums.DiscordReply;
import dev.firstdark.rpc.enums.ErrorCode;
import dev.firstdark.rpc.exceptions.NoDiscordClientException;
import dev.firstdark.rpc.exceptions.PipeAccessDenied;
import dev.firstdark.rpc.exceptions.UnsupportedOsType;
import dev.firstdark.rpc.handlers.DiscordEventHandler;
import dev.firstdark.rpc.models.DiscordJoinRequest;
import dev.firstdark.rpc.models.DiscordRichPresence;
import dev.firstdark.rpc.models.User;
import dev.firstdark.rpc.utils.Backoff;
import java.lang.management.ManagementFactory;
import java.nio.charset.StandardCharsets;
import java.util.Queue;
import java.util.concurrent.ConcurrentLinkedQueue;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicReference;
import java.util.concurrent.locks.Condition;
import java.util.concurrent.locks.Lock;
import java.util.concurrent.locks.ReentrantLock;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

public class DiscordRpc {
   @NotNull
   private Logger logger = LoggerFactory.getLogger(DiscordRpc.class);
   private boolean isDebugMode = false;
   private final boolean disableIoThread;
   private long pid;
   private long nonce;
   private DiscordEventHandler eventHandler;
   private RPCConnection rpcConnection;
   private final Backoff reconnectTimeMs;
   private long nextConnect;
   private String joinGameSecret;
   private String spectateGameSecret;
   private ErrorCode lastErrorCode;
   private String lastErrorMessage;
   private ErrorCode lastDisconnectErrorCode;
   private String lastDisconnectErrorMessage;
   private final AtomicBoolean wasJustConnected;
   private final AtomicReference<User> connectedUser;
   private final AtomicBoolean wasJustDisconnected;
   private final AtomicBoolean gotErrorMessage;
   private final AtomicBoolean wasJoinGame;
   private final AtomicBoolean wasSpectateGame;
   private final AtomicBoolean isFirstConnect;
   private final Queue<byte[]> sendQueue;
   private final Queue<byte[]> presenceQueue;
   private final Queue<DiscordJoinRequest> joinAskQueue;
   private final AtomicBoolean keepRunning;
   private final Lock waitForIoMutex;
   private final Condition waitForIOActivity;
   private Thread ioThread;
   private int reconnectAttempts = 0;

   public DiscordRpc() {
      this(false);
   }

   public DiscordRpc(boolean var1) {
      this.disableIoThread = var1;
      this.pid = -1L;
      this.nonce = -1L;
      this.eventHandler = null;
      this.rpcConnection = null;
      this.reconnectTimeMs = new Backoff(1000L, 60000L);
      this.nextConnect = System.currentTimeMillis();
      this.wasJustConnected = new AtomicBoolean(false);
      this.connectedUser = new AtomicReference<>();
      this.wasJustDisconnected = new AtomicBoolean(false);
      this.gotErrorMessage = new AtomicBoolean(false);
      this.wasJoinGame = new AtomicBoolean(false);
      this.wasSpectateGame = new AtomicBoolean(false);
      this.isFirstConnect = new AtomicBoolean(true);
      this.sendQueue = new ConcurrentLinkedQueue<>();
      this.presenceQueue = new ConcurrentLinkedQueue<>();
      this.joinAskQueue = new ConcurrentLinkedQueue<>();
      this.keepRunning = new AtomicBoolean(true);
      this.waitForIoMutex = new ReentrantLock(true);
      this.waitForIOActivity = this.waitForIoMutex.newCondition();
      this.ioThread = null;
   }

   public void init(@NotNull String var1, @Nullable DiscordEventHandler var2, boolean var3) throws UnsupportedOsType, PipeAccessDenied {
      this.init(var1, var2, var3, null);
   }

   public void init(@NotNull String var1, @Nullable DiscordEventHandler var2, boolean var3, @Nullable String var4) throws UnsupportedOsType, PipeAccessDenied {
      if (this.rpcConnection == null) {
         this.pid = this.getProcessId();
         this.eventHandler = var2;
         this.rpcConnection = RPCConnection.create(var1, this);
         if (var3) {
            if (var4 != null && !var4.isEmpty()) {
               this.registerSteamGame(var1, var4);
            } else {
               this.register(var1, null);
            }
         }

         this.rpcConnection.setConnectedCallback(var1x -> {
            this.wasJustConnected.set(true);
            this.connectedUser.set(var1x);
            this.isFirstConnect.set(false);
            this.reconnectAttempts = 0;
            if (this.eventHandler != null) {
               this.registerForEvent("ACTIVITY_JOIN");
               this.registerForEvent("ACTIVITY_SPECTATE");
               this.registerForEvent("ACTIVITY_JOIN_REQUEST");
            }
         });
         this.rpcConnection.setDisconnectedCallback((var1x, var2x) -> {
            this.lastDisconnectErrorCode = var1x;
            this.lastDisconnectErrorMessage = var2x;
            this.wasJustDisconnected.set(true);
            this.updateReconnectTime();
         });
         if (!this.disableIoThread) {
            this.keepRunning.set(true);
            this.ioThread = new Thread(() -> {
               try {
                  this.discordRpcIo();
               } catch (NoDiscordClientException var2x) {
               }
            });
            this.ioThread.start();
         }
      }
   }

   public void shutdown() {
      if (this.rpcConnection != null) {
         this.rpcConnection.setDisconnectedCallback(null);
         this.rpcConnection.setConnectedCallback(null);
         this.eventHandler = null;
         if (!this.disableIoThread) {
            this.keepRunning.set(false);
            this.signalIoActivity();

            try {
               this.ioThread.join();
            } catch (Exception var2) {
            }
         }

         RPCConnection.destroy(this.rpcConnection);
         this.rpcConnection = null;
      }
   }

   public void updatePresence(@Nullable DiscordRichPresence var1) {
      if (var1 == null) {
         var1 = DiscordRichPresence.builder().build();
      }

      JsonObject var2 = var1.toJson(this.pid, this.nonce++);
      this.presenceQueue.offer(var2.toString().getBytes(StandardCharsets.UTF_8));
      this.signalIoActivity();
   }

   public void respond(User var1, DiscordReply var2) {
      if (this.rpcConnection != null && this.rpcConnection.isOpen()) {
         JsonObject var3 = new JsonObject();
         var3.add("cmd", new JsonPrimitive(var2 == DiscordReply.YES ? "SEND_ACTIVITY_JOIN_INVITE" : "CLOSE_ACTIVITY_JOIN_REQUEST"));
         JsonObject var4 = new JsonObject();
         var4.addProperty("user_id", var1.getUserId());
         var3.add("args", var4);
         var3.add("nonce", new JsonPrimitive(String.valueOf(this.nonce++)));
         byte[] var5 = var3.toString().getBytes();
         if (this.sendQueue.offer(var5)) {
            this.signalIoActivity();
         }
      }
   }

   public void runCallbacks() {
      if (this.rpcConnection != null) {
         if (this.eventHandler != null) {
            boolean var1 = this.wasJustDisconnected.getAndSet(false);
            boolean var2 = this.rpcConnection.isOpen();
            if (var2 && var1) {
               this.eventHandler.disconnected(this.lastDisconnectErrorCode, this.lastDisconnectErrorMessage);
            }

            if (this.wasJustConnected.getAndSet(false)) {
               this.eventHandler.ready(this.connectedUser.get());
            }

            if (this.gotErrorMessage.getAndSet(false)) {
               this.eventHandler.errored(this.lastErrorCode, this.lastErrorMessage);
            }

            if (this.wasJoinGame.getAndSet(false)) {
               this.eventHandler.joinGame(this.joinGameSecret);
            }

            if (this.wasSpectateGame.getAndSet(false)) {
               this.eventHandler.spectateGame(this.spectateGameSecret);
            }

            DiscordJoinRequest var3;
            while ((var3 = this.joinAskQueue.poll()) != null) {
               if (this.eventHandler != null) {
                  this.eventHandler.joinRequest(var3);
               }
            }

            if (!var2 && var1) {
               this.eventHandler.disconnected(this.lastDisconnectErrorCode, this.lastDisconnectErrorMessage);
            }
         }
      }
   }

   public void registerSteamGame(String var1, String var2) {
      if (this.rpcConnection != null) {
         this.rpcConnection.getBaseConnection().registerSteamGame(var1, var2);
      }
   }

   public void register(String var1, String var2) {
      if (this.rpcConnection != null) {
         this.rpcConnection.getBaseConnection().register(var1, var2);
      }
   }

   private void registerForEvent(String var1) {
      JsonObject var2 = new JsonObject();
      var2.add("cmd", new JsonPrimitive("SUBSCRIBE"));
      var2.add("evt", new JsonPrimitive(var1));
      var2.add("nonce", new JsonPrimitive(String.valueOf(this.nonce++)));
      byte[] var3 = var2.toString().getBytes();
      if (this.sendQueue.offer(var3)) {
         this.signalIoActivity();
      }
   }

   private void updateReconnectTime() {
      byte var1 = 10;
      if (this.reconnectAttempts >= var1) {
         this.logger.error("Max reconnect attempts reached. Giving up.");
      } else {
         long var2 = this.reconnectTimeMs.getDelay(this.reconnectAttempts, var1);
         this.nextConnect = System.currentTimeMillis() + var2;
         if (this.reconnectAttempts == 0) {
            this.logger.info("Connecting to Discord (Attempt {}/{})", this.reconnectAttempts, Integer.valueOf(var1));
         } else {
            this.logger
               .info(
                  "Will retry to connect to Discord in {} (Attempt {}/{})",
                  new Object[]{Backoff.formatDuration(var2), this.reconnectAttempts, Integer.valueOf(var1)}
               );
         }

         this.reconnectAttempts++;
      }
   }

   private void discordRpcIo() throws NoDiscordClientException, PipeAccessDenied {
      while (this.keepRunning.get()) {
         try {
            this.updateConnection();
         } catch (NoDiscordClientException var8) {
         }

         this.runCallbacks();
         this.waitForIoMutex.lock();

         try {
            this.waitForIOActivity.await(500L, TimeUnit.MILLISECONDS);
         } catch (InterruptedException var6) {
         } finally {
            this.waitForIoMutex.unlock();
         }
      }
   }

   private void signalIoActivity() {
      this.waitForIoMutex.lock();

      try {
         this.waitForIOActivity.signalAll();
      } catch (Exception var5) {
      } finally {
         this.waitForIoMutex.unlock();
      }
   }

   public void updateConnection() throws NoDiscordClientException, PipeAccessDenied {
      if (this.rpcConnection != null) {
         if (!this.rpcConnection.isOpen()) {
            if (this.isFirstConnect.get() || System.currentTimeMillis() >= this.nextConnect) {
               this.rpcConnection.open();
               if (!this.isFirstConnect.get()) {
                  this.updateReconnectTime();
               }
            }
         } else {
            while (true) {
               JsonObject var1 = new JsonObject();
               if (!this.rpcConnection.read(var1)) {
                  byte[] var9;
                  if (!this.presenceQueue.isEmpty()) {
                     while ((var9 = this.presenceQueue.peek()) != null && this.rpcConnection.write(var9)) {
                        this.presenceQueue.poll();
                     }
                  }

                  byte[] var10;
                  if (!this.sendQueue.isEmpty()) {
                     while ((var10 = this.sendQueue.poll()) != null) {
                        this.rpcConnection.write(var10);
                     }
                  }
                  break;
               }

               String var2 = var1.has("evt") && !var1.get("evt").isJsonNull() ? var1.get("evt").getAsString() : null;
               String var3 = var1.has("nonce") && !var1.get("nonce").isJsonNull() ? var1.get("nonce").getAsString() : null;
               if (var3 != null) {
                  if (var2 != null && var2.equals("ERROR")) {
                     JsonObject var4 = var1.get("data").getAsJsonObject();
                     int var5 = var4.get("code").getAsInt();
                     this.lastErrorCode = var4.has("code")
                        ? (var5 >= ErrorCode.values().length ? ErrorCode.UNKNOWN : ErrorCode.values()[var5])
                        : ErrorCode.SUCCESS;
                     this.lastErrorMessage = var4.has("message") ? var4.get("message").getAsString() : "";
                     this.gotErrorMessage.set(true);
                  }
               } else if (var2 != null) {
                  switch (var2) {
                     case "ACTIVITY_JOIN":
                        JsonObject var14 = var1.get("data").getAsJsonObject();
                        String var16 = var14.has("secret") ? var14.get("secret").getAsString() : null;
                        if (var16 != null) {
                           this.joinGameSecret = var16;
                           this.wasJoinGame.set(true);
                        }
                        break;
                     case "ACTIVITY_SPECTATE":
                        JsonObject var13 = var1.get("data").getAsJsonObject();
                        String var15 = var13.has("secret") ? var13.get("secret").getAsString() : null;
                        if (var15 != null) {
                           this.spectateGameSecret = var15;
                           this.wasSpectateGame.set(true);
                        }
                        break;
                     case "ACTIVITY_JOIN_REQUEST":
                        JsonObject var6 = var1.get("data").getAsJsonObject();
                        JsonObject var7 = var6.get("user").getAsJsonObject();
                        if (!var7.isJsonNull()) {
                           DiscordJoinRequest var8 = new DiscordJoinRequest((User)new Gson().fromJson(var7, User.class));
                           this.joinAskQueue.offer(var8);
                        }
                  }
               }
            }
         }
      }
   }

   private long getProcessId() {
      String var1 = ManagementFactory.getRuntimeMXBean().getName();
      int var2 = var1.indexOf(64);
      if (var2 < 1) {
         return -1L;
      }

      try {
         return Long.parseLong(var1.substring(0, var2));
      } catch (NumberFormatException var4) {
         return -1L;
      }
   }

   public void printDebug(String var1, Object... var2) {
      if (this.isDebugMode) {
         this.getLogger().info("[DEBUG] {}", String.format(var1, var2));
      }
   }

   public void setLogger(@NotNull Logger var1) {
      if (var1 == null) {
         throw new NullPointerException("logger is marked non-null but is null");
      }

      this.logger = var1;
   }

   @NotNull
   public Logger getLogger() {
      return this.logger;
   }

   public boolean isDebugMode() {
      return this.isDebugMode;
   }

   public void setDebugMode(boolean var1) {
      this.isDebugMode = var1;
   }
}
