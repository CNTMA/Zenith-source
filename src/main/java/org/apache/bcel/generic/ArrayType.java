package org.apache.bcel.generic;

public final class ArrayType extends ReferenceType {
   private final int dimensions;
   private final Type basicType;

   public ArrayType(byte var1, int var2) {
      this(BasicType.getType(var1), var2);
   }

   public ArrayType(String var1, int var2) {
      this(ObjectType.getInstance(var1), var2);
   }

   public ArrayType(Type var1, int var2) {
      super((byte)13, "<dummy>");
      if (var2 >= 1 && var2 <= 255) {
         switch (var1.getType()) {
            case 12:
               throw new ClassGenException("Invalid type: void[]");
            case 13:
               ArrayType var3 = (ArrayType)var1;
               this.dimensions = var2 + var3.dimensions;
               this.basicType = var3.basicType;
               break;
            default:
               this.dimensions = var2;
               this.basicType = var1;
         }

         StringBuilder var5 = new StringBuilder();

         for (int var4 = 0; var4 < this.dimensions; var4++) {
            var5.append('[');
         }

         var5.append(this.basicType.getSignature());
         super.setSignature(var5.toString());
      } else {
         throw new ClassGenException("Invalid number of dimensions: " + var2);
      }
   }

   @Override
   public boolean equals(Object var1) {
      if (!(var1 instanceof ArrayType)) {
         return false;
      }

      ArrayType var2 = (ArrayType)var1;
      return var2.dimensions == this.dimensions && var2.basicType.equals(this.basicType);
   }

   public Type getBasicType() {
      return this.basicType;
   }

   public int getDimensions() {
      return this.dimensions;
   }

   public Type getElementType() {
      return this.dimensions == 1 ? this.basicType : new ArrayType(this.basicType, this.dimensions - 1);
   }

   @Override
   public int hashCode() {
      return this.basicType.hashCode() ^ this.dimensions;
   }
}
