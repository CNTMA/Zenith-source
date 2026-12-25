package dev.firstdark.rpc.connection.unix;

import java.io.File;
import java.io.IOException;
import org.newsclub.net.unix.AFUNIXSocket;
import org.newsclub.net.unix.AFUNIXSocketAddress;

public class JUnixBackend implements IUnixBackend {
   private AFUNIXSocket socket;

   @Override
   public void openPipe(String var1) throws IOException {
      this.socket = AFUNIXSocket.newInstance();
      this.socket.connect(AFUNIXSocketAddress.of(new File(var1)));
   }

   @Override
   public void closePipe() throws IOException {
      if (this.socket != null) {
         this.socket.close();
      }
   }

   @Override
   public void write(byte[] var1) throws IOException {
      if (this.socket != null && this.socket.isConnected()) {
         this.socket.getOutputStream().write(var1);
      }
   }

   @Override
   public int getAvailable() throws IOException {
      return this.socket != null && this.socket.isConnected() ? this.socket.getInputStream().available() : -1;
   }

   @Override
   public int read(byte[] var1) throws IOException {
      return this.socket != null && this.socket.isConnected() ? this.socket.getInputStream().read(var1) : -1;
   }

   @Override
   public boolean isConnected() {
      return this.socket != null && this.socket.isConnected();
   }
}
