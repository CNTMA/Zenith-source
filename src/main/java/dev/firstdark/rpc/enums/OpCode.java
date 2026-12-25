package dev.firstdark.rpc.enums;

public enum OpCode {
   HANDSHAKE(0),
   FRAME(1),
   CLOSE(2),
   PING(3),
   PONG(4);

   private final int id;

   OpCode(int var3) {
      this.id = var3;
   }

   public int getId() {
      return this.id;
   }
}
