package dev.firstdark.rpc.models;

import dev.firstdark.rpc.enums.OpCode;
import java.io.ByteArrayInputStream;
import java.io.EOFException;
import java.io.IOException;
import java.io.InputStream;
import java.nio.ByteBuffer;
import java.nio.charset.StandardCharsets;
import java.util.Arrays;

public class MessageFrame {
   byte[] headerBuffer;
   byte[] messageBuffer;
   private OpCode opCode;
   private int length;
   private String message;

   public MessageFrame() {
      this.headerBuffer = new byte[8];
      this.messageBuffer = new byte[65535 - this.headerBuffer.length];
   }

   public MessageFrame(OpCode var1, String var2) {
      this.opCode = var1;
      this.message = var2;
   }

   public boolean parseHeader() {
      try (ByteArrayInputStream var1 = new ByteArrayInputStream(this.headerBuffer)) {
         this.opCode = OpCode.values()[this.readInt(var1)];
         this.length = this.readInt(var1);
         return true;
      } catch (IOException var6) {
         System.out.println("Failed to parse header: " + var6.getMessage());
         return false;
      }
   }

   private int readInt(InputStream var1) throws IOException {
      int var2 = var1.read();
      int var3 = var1.read();
      int var4 = var1.read();
      int var5 = var1.read();
      if ((var2 | var3 | var4 | var5) < 0) {
         throw new EOFException();
      } else {
         return (var5 << 24) + (var4 << 16) + (var3 << 8) + var2;
      }
   }

   public boolean parseMessage() {
      this.message = new String(Arrays.copyOfRange(this.messageBuffer, 0, this.length), StandardCharsets.UTF_8);
      return true;
   }

   public ByteBuffer write() {
      byte[] var1 = this.message.getBytes(StandardCharsets.UTF_8);
      ByteBuffer var2 = ByteBuffer.allocate(var1.length + 8);
      var2.putInt(Integer.reverseBytes(this.opCode.ordinal()));
      var2.putInt(Integer.reverseBytes(var1.length));
      var2.put(var1);
      var2.rewind();
      return var2;
   }

   public byte[] getHeaderBuffer() {
      return this.headerBuffer;
   }

   public byte[] getMessageBuffer() {
      return this.messageBuffer;
   }

   public OpCode getOpCode() {
      return this.opCode;
   }

   public int getLength() {
      return this.length;
   }

   public String getMessage() {
      return this.message;
   }

   public void setOpCode(OpCode var1) {
      this.opCode = var1;
   }
}
