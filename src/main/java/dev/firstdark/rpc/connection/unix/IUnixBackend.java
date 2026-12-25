package dev.firstdark.rpc.connection.unix;

import java.io.IOException;

public interface IUnixBackend {
   void openPipe(String var1) throws IOException;

   void closePipe() throws IOException;

   void write(byte[] var1) throws IOException;

   int getAvailable() throws IOException;

   int read(byte[] var1) throws IOException;

   boolean isConnected();
}
