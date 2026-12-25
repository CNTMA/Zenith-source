package io.github.jaredmdobson.concentus;

public class OpusException extends Exception {
   private String _message;
   private int _opus_error_code;

   public OpusException() {
      this("", 0);
   }

   public OpusException(String var1) {
      this(var1, 1);
   }

   public OpusException(String var1, int var2) {
      this._message = var1 + ": " + CodecHelpers.opus_strerror(var2);
      this._opus_error_code = var2;
   }

   @Override
   public String getMessage() {
      return this._message;
   }
}
