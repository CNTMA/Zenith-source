package org.mozilla.javascript.v8dtoa;

import java.util.Arrays;

public class FastDtoaBuilder {
   final char[] chars = new char[25];
   int end = 0;
   int point;
   boolean formatted = false;
   static final char[] digits = new char[]{'0', '1', '2', '3', '4', '5', '6', '7', '8', '9'};

   void append(char var1) {
      this.chars[this.end++] = var1;
   }

   void decreaseLast() {
      this.chars[this.end - 1]--;
   }

   public void reset() {
      this.end = 0;
      this.formatted = false;
   }

   @Override
   public String toString() {
      return "[chars:" + new String(this.chars, 0, this.end) + ", point:" + this.point + "]";
   }

   public String format() {
      if (!this.formatted) {
         int var1 = this.chars[0] == '-' ? 1 : 0;
         int var2 = this.point - var1;
         if (var2 >= -5 && var2 <= 21) {
            this.toFixedFormat(var1, var2);
         } else {
            this.toExponentialFormat(var1, var2);
         }

         this.formatted = true;
      }

      return new String(this.chars, 0, this.end);
   }

   private void toFixedFormat(int var1, int var2) {
      if (this.point < this.end) {
         if (var2 > 0) {
            System.arraycopy(this.chars, this.point, this.chars, this.point + 1, this.end - this.point);
            this.chars[this.point] = '.';
            this.end++;
         } else {
            int var3 = var1 + 2 - var2;
            System.arraycopy(this.chars, var1, this.chars, var3, this.end - var1);
            this.chars[var1] = '0';
            this.chars[var1 + 1] = '.';
            if (var2 < 0) {
               Arrays.fill(this.chars, var1 + 2, var3, '0');
            }

            this.end += 2 - var2;
         }
      } else if (this.point > this.end) {
         Arrays.fill(this.chars, this.end, this.point, '0');
         this.end = this.end + (this.point - this.end);
      }
   }

   private void toExponentialFormat(int var1, int var2) {
      if (this.end - var1 > 1) {
         int var3 = var1 + 1;
         System.arraycopy(this.chars, var3, this.chars, var3 + 1, this.end - var3);
         this.chars[var3] = '.';
         this.end++;
      }

      this.chars[this.end++] = 'e';
      byte var7 = 43;
      int var4 = var2 - 1;
      if (var4 < 0) {
         var7 = 45;
         var4 = -var4;
      }

      this.chars[this.end++] = (char)var7;
      int var5 = var4 > 99 ? this.end + 2 : (var4 > 9 ? this.end + 1 : this.end);
      this.end = var5 + 1;

      do {
         int var6 = var4 % 10;
         this.chars[var5--] = digits[var6];
         var4 /= 10;
      } while (var4 != 0);
   }
}
