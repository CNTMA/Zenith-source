package org.apache.bcel.classfile;

import java.io.DataInput;
import java.io.IOException;
import java.util.Objects;
import org.apache.bcel.generic.Type;
import org.apache.bcel.util.BCELComparator;

public final class Field extends FieldOrMethod {
   public static final Field[] EMPTY_ARRAY = new Field[0];
   private static BCELComparator bcelComparator = new BCELComparator() {
      @Override
      public boolean equals(Object var1, Object var2) {
         Field var3 = (Field)var1;
         Field var4 = (Field)var2;
         return Objects.equals(var3.getName(), var4.getName()) && Objects.equals(var3.getSignature(), var4.getSignature());
      }

      @Override
      public int hashCode(Object var1) {
         Field var2 = (Field)var1;
         return var2.getSignature().hashCode() ^ var2.getName().hashCode();
      }
   };
   static final Field[] EMPTY_FIELD_ARRAY = new Field[0];

   public static BCELComparator getComparator() {
      return bcelComparator;
   }

   public static void setComparator(BCELComparator var0) {
      bcelComparator = var0;
   }

   Field(DataInput var1, ConstantPool var2) throws IOException, ClassFormatException {
      super(var1, var2);
   }

   public Field(Field var1) {
      super(var1);
   }

   public Field(int var1, int var2, int var3, Attribute[] var4, ConstantPool var5) {
      super(var1, var2, var3, var4, var5);
   }

   @Override
   public void accept(Visitor var1) {
      var1.visitField(this);
   }

   public Field copy(ConstantPool var1) {
      return (Field)this.copy_(var1);
   }

   @Override
   public boolean equals(Object var1) {
      return bcelComparator.equals(this, var1);
   }

   public ConstantValue getConstantValue() {
      for (Attribute var4 : super.getAttributes()) {
         if (var4.getTag() == 1) {
            return (ConstantValue)var4;
         }
      }

      return null;
   }

   public Type getType() {
      return Type.getReturnType(this.getSignature());
   }

   @Override
   public int hashCode() {
      return bcelComparator.hashCode(this);
   }

   @Override
   public String toString() {
      String var3 = Utility.accessToString(super.getAccessFlags());
      var3 = var3.isEmpty() ? "" : var3 + " ";
      String var2 = Utility.signatureToString(this.getSignature());
      String var1 = this.getName();
      StringBuilder var4 = new StringBuilder(64);
      var4.append(var3).append(var2).append(" ").append(var1);
      ConstantValue var5 = this.getConstantValue();
      if (var5 != null) {
         var4.append(" = ").append(var5);
      }

      for (Attribute var9 : super.getAttributes()) {
         if (!(var9 instanceof ConstantValue)) {
            var4.append(" [").append(var9).append("]");
         }
      }

      return var4.toString();
   }
}
