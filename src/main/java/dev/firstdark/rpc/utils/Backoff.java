package dev.firstdark.rpc.utils;

public class Backoff {
   private final long minAmount;
   private final long maxAmount;

   public Backoff(long var1, long var3) {
      this.minAmount = var1;
      this.maxAmount = var3;
   }

   public long getDelay(int var1, int var2) {
      double var3 = Math.min(1.0, (double)var1 / var2);
      return this.minAmount + (long)((this.maxAmount - this.minAmount) * var3);
   }

   public static String formatDuration(long var0) {
      if (var0 < 1000L) {
         return var0 + " ms";
      } else if (var0 < 60000L) {
         long var6 = var0 / 1000L;
         long var7 = var0 % 1000L;
         return var7 == 0L ? var6 + " s" : var6 + "." + var7 / 100L + " s";
      } else {
         long var2 = var0 / 60000L;
         long var4 = var0 % 60000L / 1000L;
         return var4 == 0L ? var2 + " m" : String.format("%d m %d s", var2, var4);
      }
   }
}
