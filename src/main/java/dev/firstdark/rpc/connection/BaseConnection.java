package dev.firstdark.rpc.connection;

import dev.firstdark.rpc.DiscordRpc;
import dev.firstdark.rpc.enums.OSType;
import dev.firstdark.rpc.exceptions.NoDiscordClientException;
import dev.firstdark.rpc.exceptions.PipeAccessDenied;
import dev.firstdark.rpc.exceptions.UnsupportedOsType;
import dev.firstdark.rpc.utils.OSDetector;

public abstract class BaseConnection {
   private final DiscordRpc rpc;

   static BaseConnection createConnection(DiscordRpc var0) throws UnsupportedOsType {
      OSType var1 = OSDetector.INSTANCE.detectOs();
      if (var1.isWindows()) {
         return new WindowsConnection(var0);
      } else if (var1.isLinux()) {
         return new UnixConnection(var0);
      } else if (var1.isMac()) {
         return new MacOsConnection(var0);
      } else {
         throw new UnsupportedOsType(var1);
      }
   }

   static void destroyConnection(BaseConnection var0) {
      if (var0 != null) {
         var0.close();
      }
   }

   abstract boolean isOpen();

   abstract boolean open() throws NoDiscordClientException, PipeAccessDenied;

   abstract void close();

   abstract boolean write(byte[] var1);

   abstract boolean read(byte[] var1, int var2);

   public abstract void register(String var1, String var2);

   public abstract void registerSteamGame(String var1, String var2);

   public DiscordRpc getRpc() {
      return this.rpc;
   }

   protected BaseConnection(DiscordRpc var1) {
      this.rpc = var1;
   }
}
