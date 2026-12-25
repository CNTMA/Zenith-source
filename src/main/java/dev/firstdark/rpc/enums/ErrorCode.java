package dev.firstdark.rpc.enums;

public enum ErrorCode {
   SUCCESS(0),
   PIPE_CLOSED(1),
   READ_CORRUPT(2),
   UNKNOWN(-1),
   USER_LOGOUT(1000);

   private final int id;

   ErrorCode(int var3) {
      this.id = var3;
   }

   public int getId() {
      return this.id;
   }
}
