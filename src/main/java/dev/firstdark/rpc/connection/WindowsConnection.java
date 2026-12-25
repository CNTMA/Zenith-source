package dev.firstdark.rpc.connection;

import dev.firstdark.rpc.DiscordRpc;
import dev.firstdark.rpc.exceptions.NoDiscordClientException;
import dev.firstdark.rpc.exceptions.PipeAccessDenied;
import java.io.File;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.io.RandomAccessFile;

class WindowsConnection extends BaseConnection {
   private RandomAccessFile pipe = null;
   private boolean opened = false;

   WindowsConnection(DiscordRpc var1) {
      super(var1);
   }

   @Override
   boolean isOpen() {
      return this.opened;
   }

   @Override
   boolean open() throws NoDiscordClientException, PipeAccessDenied {
      String var1 = "\\\\?\\pipe\\discord-ipc-%s";
      if (this.isOpen()) {
         throw new IllegalStateException("Connection is already opened");
      }

      for (int var2 = 0; var2 < 10; var2++) {
         try {
            File var3 = new File(String.format(var1, var2));
            if (var3.exists()) {
               this.pipe = new RandomAccessFile(String.format(var1, var2), "rw");
               this.opened = true;
               this.getRpc().printDebug("Connected to IPC Pipe %s", String.format(var1, var2));
               return true;
            }
         } catch (FileNotFoundException var4) {
            if (var4.getMessage().toLowerCase().contains("access is denied")) {
               throw new PipeAccessDenied(
                  "Cannot access pipe " + String.format(var1, var2) + " due to permission errors. Ensure discord is NOT running in administrator mode!"
               );
            }

            var4.printStackTrace();
            this.getRpc().printDebug("Failed to connect to pipe %s", var4);
         } catch (SecurityException var5) {
            this.getRpc().getLogger().error("Failed to open RPC Connection, with error Access Denied. Is Discord running in Administrator mode?");
         }
      }

      throw new NoDiscordClientException();
   }

   @Override
   void close() {
      if (this.isOpen()) {
         try {
            this.pipe.close();
         } catch (Exception var2) {
            this.getRpc().printDebug("Failed to close pipe %s", var2);
         }

         this.opened = false;
      }
   }

   @Override
   boolean write(byte[] var1) {
      if (!this.isOpen()) {
         return false;
      }

      try {
         this.pipe.write(var1);
         return true;
      } catch (Exception var3) {
         return false;
      }
   }

   @Override
   boolean read(byte[] var1, int var2) {
      if (var1 == null || var1.length == 0) {
         return var1 != null;
      }

      if (!this.isOpen()) {
         return false;
      }

      try {
         long var3 = this.pipe.length() - this.pipe.getFilePointer();
         if (var3 < var2) {
            return false;
         } else {
            int var5 = this.pipe.read(var1, 0, var2);
            if (var5 != var2) {
               throw new IOException("Read less data than supplied. Expected: " + var2 + ". Got: " + var5);
            } else {
               return true;
            }
         }
      } catch (IOException var6) {
         this.getRpc().printDebug("Failed to read packet %s", var6);
         this.close();
         return false;
      }
   }

   @Override
   public void register(String var1, String var2) {
      String var3 = System.getProperty("java.home");
      File var4 = new File(var3.split(";")[0] + "/bin/java.exe");
      File var5 = new File(var3.split(";")[0] + "/bin/javaw.exe");
      String var6 = var4.exists() ? var4.getAbsolutePath() : (var5.exists() ? var5.getAbsolutePath() : null);
      if (var6 == null) {
         throw new RuntimeException("Unable to find java path");
      }

      String var7;
      if (var2 != null) {
         var7 = var2;
      } else {
         var7 = var6;
      }

      String var8 = "discord-" + var1;
      String var9 = "URL:Run game " + var1 + " protocol";
      String var10 = "Software\\Classes\\" + var8;
      String var11 = var10 + "\\DefaultIcon";
      String var12 = var10 + "\\DefaultIcon";

      try {
         WinRegistry.createKey(var10);
         WinRegistry.writeStringValue(var10, "", var9);
         WinRegistry.writeStringValue(var10, "URL Protocol", "\u0000");
         WinRegistry.createKey(var11);
         WinRegistry.writeStringValue(var11, "", var6);
         WinRegistry.createKey(var12);
         WinRegistry.writeStringValue(var12, "", var7);
      } catch (Exception var14) {
         throw new RuntimeException("Unable to modify Discord registry keys", var14);
      }
   }

   @Override
   public void registerSteamGame(String var1, String var2) {
      try {
         String var3 = WinRegistry.readString();
         if (var3 == null) {
            throw new RuntimeException("Steam exe path not found");
         }

         var3 = var3.replaceAll("/", "\\");
         String var4 = "\"" + var3 + "\" steam://rungameid/" + var2;
         this.register(var1, var4);
      } catch (Exception var5) {
         throw new RuntimeException("Unable to register Steam game", var5);
      }
   }
}
