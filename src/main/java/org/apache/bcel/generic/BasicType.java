package org.apache.bcel.generic;

import org.apache.bcel.Const;

public final class BasicType extends Type {
   public static BasicType getType(byte var0) {
      switch (var0) {
         case 4:
            return BOOLEAN;
         case 5:
            return CHAR;
         case 6:
            return FLOAT;
         case 7:
            return DOUBLE;
         case 8:
            return BYTE;
         case 9:
            return SHORT;
         case 10:
            return INT;
         case 11:
            return LONG;
         case 12:
            return VOID;
         default:
            throw new ClassGenException("Invalid type: " + var0);
      }
   }

   BasicType(byte var1) {
      super(var1, Const.getShortTypeName(var1));
      if (var1 < 4 || var1 > 12) {
         throw new ClassGenException("Invalid type: " + var1);
      }
   }

   @Override
   public boolean equals(Object var1) {
      return var1 instanceof BasicType && ((BasicType)var1).getType() == this.getType();
   }

   @Override
   public int hashCode() {
      return super.getType();
   }
}
