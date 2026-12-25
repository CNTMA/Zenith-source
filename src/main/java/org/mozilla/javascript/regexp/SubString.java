package org.mozilla.javascript.regexp;

public class SubString {
   String str;
   int index;
   int length;

   public SubString() {
   }

   public SubString(String var1) {
      this.str = var1;
      this.index = 0;
      this.length = var1.length();
   }

   public SubString(String var1, int var2, int var3) {
      this.str = var1;
      this.index = var2;
      this.length = var3;
   }

   @Override
   public String toString() {
      return this.str == null ? "" : this.str.substring(this.index, this.index + this.length);
   }
}
