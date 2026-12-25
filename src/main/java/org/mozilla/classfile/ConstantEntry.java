package org.mozilla.classfile;

final class ConstantEntry {
   private int type;
   private int intval;
   private long longval;
   private String str1;
   private String str2;
   private int hashcode;

   ConstantEntry(int var1, int var2, String var3, String var4) {
      this.type = var1;
      this.intval = var2;
      this.str1 = var3;
      this.str2 = var4;
      this.hashcode = var1 ^ var2 + var3.hashCode() * var4.hashCode();
   }

   @Override
   public int hashCode() {
      return this.hashcode;
   }

   @Override
   public boolean equals(Object var1) {
      if (!(var1 instanceof ConstantEntry)) {
         return false;
      }

      ConstantEntry var2 = (ConstantEntry)var1;
      if (this.type != var2.type) {
         return false;
      }

      switch (this.type) {
         case 3:
         case 4:
            return this.intval == var2.intval;
         case 5:
         case 6:
            return this.longval == var2.longval;
         case 7:
         case 8:
         case 9:
         case 10:
         case 11:
         case 13:
         case 14:
         case 15:
         case 16:
         case 17:
         default:
            throw new RuntimeException("unsupported constant type");
         case 12:
            return this.str1.equals(var2.str1) && this.str2.equals(var2.str2);
         case 18:
            return this.intval == var2.intval && this.str1.equals(var2.str1) && this.str2.equals(var2.str2);
      }
   }
}
