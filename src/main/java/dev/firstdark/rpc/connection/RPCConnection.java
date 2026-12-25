package dev.firstdark.rpc.connection;

import com.google.gson.Gson;
import com.google.gson.GsonBuilder;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.google.gson.JsonPrimitive;
import dev.firstdark.rpc.DiscordRpc;
import dev.firstdark.rpc.enums.ErrorCode;
import dev.firstdark.rpc.enums.OpCode;
import dev.firstdark.rpc.enums.RPCState;
import dev.firstdark.rpc.exceptions.NoDiscordClientException;
import dev.firstdark.rpc.exceptions.PipeAccessDenied;
import dev.firstdark.rpc.exceptions.UnsupportedOsType;
import dev.firstdark.rpc.handlers.Callbacks;
import dev.firstdark.rpc.models.MessageFrame;
import dev.firstdark.rpc.models.User;
import java.nio.charset.StandardCharsets;
import java.util.concurrent.locks.Lock;
import java.util.concurrent.locks.ReentrantLock;

public class RPCConnection {
   private static final Gson GSON = new GsonBuilder().serializeNulls().create();
   private final BaseConnection baseConnection;
   private Callbacks.Connected connectedCallback;
   private Callbacks.Disconnected disconnectedCallback;
   private final String appId;
   private ErrorCode lastErrorCode;
   private String lastErrorMessage;
   private RPCState state;
   private final Lock writeLock;
   private final DiscordRpc rpcClient;

   private RPCConnection(String var1, DiscordRpc var2) throws UnsupportedOsType {
      this.baseConnection = BaseConnection.createConnection(var2);
      this.state = RPCState.DISCONNECTED;
      this.rpcClient = var2;
      this.connectedCallback = null;
      this.disconnectedCallback = null;
      this.appId = var1;
      this.lastErrorCode = ErrorCode.SUCCESS;
      this.lastErrorMessage = null;
      this.writeLock = new ReentrantLock();
   }

   public static RPCConnection create(String var0, DiscordRpc var1) throws UnsupportedOsType {
      return new RPCConnection(var0, var1);
   }

   public static void destroy(RPCConnection var0) {
      var0.close();
   }

   public boolean isOpen() {
      return this.state == RPCState.CONNECTED && this.baseConnection.isOpen();
   }

   private String writeHandshake() {
      JsonObject var1 = new JsonObject();
      var1.add("v", new JsonPrimitive(1));
      var1.add("client_id", new JsonPrimitive(this.appId));
      return var1.toString();
   }

   public void open() throws NoDiscordClientException, PipeAccessDenied {
      if (this.state != RPCState.CONNECTED) {
         if (this.state != RPCState.DISCONNECTED || this.baseConnection.open()) {
            if (this.state != RPCState.SENT_HANDSHAKE) {
               MessageFrame var9 = new MessageFrame(OpCode.HANDSHAKE, this.writeHandshake());
               this.writeLock.lock();

               boolean var10;
               try {
                  var10 = this.baseConnection.write(var9.write().array());
               } finally {
                  this.writeLock.unlock();
               }

               if (var10) {
                  this.state = RPCState.SENT_HANDSHAKE;
               } else {
                  this.close();
               }
            } else {
               JsonObject var1 = new JsonObject();
               if (this.read(var1)) {
                  String var2 = var1.has("cmd") && !var1.get("cmd").isJsonNull() ? var1.get("cmd").getAsString() : null;
                  String var3 = var1.has("evt") && !var1.get("evt").isJsonNull() ? var1.get("evt").getAsString() : null;
                  if (var2 != null && var3 != null && var2.equals("DISPATCH") && var3.equals("READY")) {
                     this.state = RPCState.CONNECTED;
                     JsonObject var4 = var1.get("data").getAsJsonObject().get("user").getAsJsonObject();
                     User var5 = (User)GSON.fromJson(var4, User.class);
                     if (this.connectedCallback != null) {
                        this.connectedCallback.accept(var5);
                     }
                  }
               }
            }
         }
      }
   }

   private void close() {
      if (this.disconnectedCallback != null && (this.state == RPCState.CONNECTED || this.state == RPCState.SENT_HANDSHAKE)) {
         this.disconnectedCallback.accept(this.lastErrorCode, this.lastErrorMessage);
      }

      BaseConnection.destroyConnection(this.baseConnection);
      this.state = RPCState.DISCONNECTED;
   }

   public boolean write(byte[] var1) {
      MessageFrame var2 = new MessageFrame(OpCode.FRAME, new String(var1, StandardCharsets.UTF_8));
      this.writeLock.lock();

      boolean var3;
      try {
         var3 = this.baseConnection.write(var2.write().array());
      } finally {
         this.writeLock.unlock();
      }

      if (!var3) {
         this.close();
         return false;
      } else {
         return true;
      }
   }

   public boolean read(JsonObject var1) {
      if (this.state != RPCState.CONNECTED && this.state != RPCState.SENT_HANDSHAKE) {
         return false;
      }

      MessageFrame var2 = new MessageFrame();

      while (true) {
         boolean var3 = this.baseConnection.read(var2.getHeaderBuffer(), var2.getHeaderBuffer().length);
         if (!var3 || !var2.parseHeader()) {
            if (!this.baseConnection.isOpen()) {
               this.lastErrorCode = ErrorCode.PIPE_CLOSED;
               this.lastErrorMessage = "Pipe Closed";
               this.close();
            }

            return false;
         }

         if (var2.getLength() > 0) {
            var3 = this.baseConnection.read(var2.getMessageBuffer(), var2.getLength());
            if (!var3 || !var2.parseMessage()) {
               this.lastErrorCode = ErrorCode.READ_CORRUPT;
               this.lastErrorMessage = "Partial data in frame";
               this.close();
               return false;
            }
         }

         JsonObject var4 = (JsonObject)GSON.fromJson(var2.getMessage(), JsonObject.class);
         this.rpcClient.printDebug("Got Message %s", var4.toString());
         switch (var2.getOpCode()) {
            case CLOSE:
               var4.entrySet().forEach(var1x -> var1.add((String)var1x.getKey(), (JsonElement)var1x.getValue()));
               int var5 = var4.has("code") && !var4.get("code").isJsonNull() ? var4.get("code").getAsInt() : 0;
               if (var5 == 1000) {
                  var5 = 4;
               }

               this.lastErrorCode = var5 >= ErrorCode.values().length ? ErrorCode.UNKNOWN : ErrorCode.values()[var5];
               this.lastErrorMessage = var4.has("message") && !var4.get("message").isJsonNull() ? var4.get("message").getAsString() : "";
               this.close();
               return false;
            case FRAME:
               var4.entrySet().forEach(var1x -> var1.add((String)var1x.getKey(), (JsonElement)var1x.getValue()));
               return true;
            case PING:
               var2.setOpCode(OpCode.PONG);
               this.writeLock.lock();

               boolean var6;
               try {
                  var6 = this.baseConnection.write(var2.write().array());
               } finally {
                  this.writeLock.unlock();
               }

               if (var6) {
                  this.close();
               }
            case PONG:
               break;
            case HANDSHAKE:
            default:
               this.lastErrorCode = ErrorCode.READ_CORRUPT;
               this.lastErrorMessage = "Bad IPC Frame";
               this.close();
               return false;
         }
      }
   }

   public BaseConnection getBaseConnection() {
      return this.baseConnection;
   }

   public void setConnectedCallback(Callbacks.Connected var1) {
      this.connectedCallback = var1;
   }

   public void setDisconnectedCallback(Callbacks.Disconnected var1) {
      this.disconnectedCallback = var1;
   }
}
