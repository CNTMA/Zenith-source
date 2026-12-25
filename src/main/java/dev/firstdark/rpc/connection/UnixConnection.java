package dev.firstdark.rpc.connection;

import dev.firstdark.rpc.DiscordRpc;
import dev.firstdark.rpc.connection.unix.IUnixBackend;
import dev.firstdark.rpc.connection.unix.NIOUnixBackend;
import dev.firstdark.rpc.exceptions.NoDiscordClientException;
import java.io.File;
import java.io.FileWriter;
import java.io.IOException;
import java.nio.ByteBuffer;
import java.nio.file.Files;
import java.nio.file.Paths;

class UnixConnection extends BaseConnection {
   private IUnixBackend unixBackend = new NIOUnixBackend();

   UnixConnection(DiscordRpc var1) {
      super(var1);
   }

   @Override
   boolean isOpen() {
      return this.unixBackend != null && this.unixBackend.isConnected();
   }

   @Override
   boolean open() throws NoDiscordClientException {
      String var1 = this.getTempPath() + "/discord-ipc-%s";
      if (this.isOpen()) {
         throw new IllegalStateException("Connection is already opened");
      } else if (this.tryOpenConnection(var1)) {
         return true;
      } else {
         String var2 = this.getAdditionalPaths();
         if (var2 != null && !var2.isEmpty() && this.tryOpenConnection(var2 + "/discord-ipc-%s")) {
            return true;
         } else {
            throw new NoDiscordClientException();
         }
      }
   }

   private boolean tryOpenConnection(String var1) {
      for (int var2 = 0; var2 < 10; var2++) {
         try {
            File var3 = new File(String.format(var1, var2));
            if (var3.exists()) {
               this.unixBackend.openPipe(String.format(var1, var2));
               this.getRpc().printDebug("Connected to IPC pipe %s", String.format(var1, var2));
               return true;
            }
         } catch (Exception var4) {
            this.getRpc().printDebug("Failed to connect to pipe %s", String.format(var1, var2), var4);
         }
      }

      return false;
   }

   @Override
   void close() {
      if (this.isOpen()) {
         try {
            this.unixBackend.closePipe();
         } catch (IOException var2) {
            this.getRpc().printDebug("Failed to close connection", var2);
         }
      }
   }

   @Override
   boolean write(byte[] var1) {
      if (!this.isOpen()) {
         return false;
      }

      try {
         this.unixBackend.write(var1);
         return true;
      } catch (Exception var3) {
         this.getRpc().printDebug("Failed to write packet %s", var3);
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
         long var3 = this.unixBackend.getAvailable();
         if (var3 == 0L) {
            return false;
         }

         byte[] var5 = new byte[var2];
         int var6 = this.unixBackend.read(var5);
         if (var6 != var2) {
            throw new IOException("Read less data than supplied. Expected: " + var2 + ". Got: " + var6);
         }

         ByteBuffer var7 = ByteBuffer.wrap(var5);
         var7.rewind();
         var7.get(var1, 0, var2);
         return true;
      } catch (Exception var8) {
         this.getRpc().getLogger().error("Failed to read packet %s", var8);
         this.close();
         return false;
      }
   }

   @Override
   public void register(String var1, String var2) {
      String var3 = System.getenv("HOME");
      if (var3 == null) {
         throw new RuntimeException("Unable to find user HOME directory");
      }

      if (var2 == null) {
         try {
            var2 = Files.readSymbolicLink(Paths.get("/proc/self/exe")).toString();
         } catch (Exception var14) {
            throw new RuntimeException("Unable to get current exe path from /proc/self/exe", var14);
         }
      }

      String var4 = "[Desktop Entry]\nName=Game "
         + var1
         + "\nExec="
         + var2
         + " %%u\nType=Application\nNoDisplay=true\nCategories=Discord;Games;\nMimeType=x-scheme-handler/discord-"
         + var1
         + ";\n";
      String var5 = "/discord-" + var1 + ".desktop";
      String var6 = var3 + "/.local";
      if (!this.mkdir(var6)) {
         throw new RuntimeException("Failed to create directory '" + var6 + "'");
      }

      var6 = var6 + "/share";
      if (!this.mkdir(var6)) {
         throw new RuntimeException("Failed to create directory '" + var6 + "'");
      }

      var6 = var6 + "/applications";
      if (!this.mkdir(var6)) {
         throw new RuntimeException("Failed to create directory '" + var6 + "'");
      }

      var6 = var6 + var5;

      try (FileWriter var7 = new FileWriter(var6)) {
         var7.write(var4);
      } catch (Exception var13) {
         throw new RuntimeException("Failed to write desktop info into '" + var6 + "'");
      }

      String var18 = "xdg-mime default discord-" + var1 + ".desktop x-scheme-handler/discord-" + var1;

      try {
         ProcessBuilder var8 = new ProcessBuilder(var18.split(" "));
         var8.environment();
         int var9 = var8.start().waitFor();
         if (var9 < 0) {
            throw new Exception("xdg-mime returned " + var9);
         }
      } catch (Exception var11) {
         throw new RuntimeException("Failed to register mime handler", var11);
      }
   }

   @Override
   public void registerSteamGame(String var1, String var2) {
      this.register(var1, "xdg-open steam://rungameid/" + var2);
   }

   private String getTempPath() {
      String var1 = System.getenv("XDG_RUNTIME_DIR");
      var1 = var1 != null ? var1 : System.getenv("TMPDIR");
      var1 = var1 != null ? var1 : System.getenv("TMP");
      var1 = var1 != null ? var1 : System.getenv("TEMP");
      return var1 != null ? var1 : "/tmp";
   }

   private String getAdditionalPaths() {
      String[] var1 = new String[]{"/snap.discord", "/app/com.discordapp.Discord"};
      String var2 = this.getTempPath();

      for (String var6 : var1) {
         File var7 = new File(var2, var6);
         if (var7.exists() && var7.isDirectory() && var7.list() != null && var7.list().length > 0) {
            return var7.getAbsolutePath();
         }
      }

      return null;
   }

   boolean mkdir(String var1) {
      File var2 = new File(var1);
      return var2.exists() && var2.isDirectory() || var2.mkdir();
   }
}
