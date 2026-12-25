package dev.firstdark.rpc.connection.unix;

import java.io.IOException;
import java.net.UnixDomainSocketAddress;
import java.nio.ByteBuffer;
import java.nio.channels.Selector;
import java.nio.channels.SocketChannel;

public class NIOUnixBackend implements IUnixBackend {
   private SocketChannel channel;

   @Override
   public void openPipe(String var1) throws IOException {
      this.channel = SocketChannel.open(UnixDomainSocketAddress.of(var1));
   }

   @Override
   public void closePipe() throws IOException {
      if (this.channel != null) {
         this.channel.close();
      }
   }

   @Override
   public void write(byte[] var1) throws IOException {
      if (this.channel != null && this.channel.isConnected()) {
         this.channel.write(ByteBuffer.wrap(var1));
      }
   }

   @Override
   public int getAvailable() throws IOException {
      if (this.channel != null && this.channel.isConnected()) {
         Selector var1 = Selector.open();
         this.channel.configureBlocking(false);
         this.channel.register(var1, 1);
         int var2 = var1.selectNow();
         var1.close();
         this.channel.configureBlocking(true);
         return var2;
      } else {
         return -1;
      }
   }

   @Override
   public int read(byte[] var1) throws IOException {
      return this.channel != null && this.channel.isConnected() ? this.channel.read(ByteBuffer.wrap(var1)) : -1;
   }

   @Override
   public boolean isConnected() {
      return this.channel != null && this.channel.isConnected();
   }
}
