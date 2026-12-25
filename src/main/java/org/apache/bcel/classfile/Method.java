package org.apache.bcel.classfile;

import java.io.DataInput;
import java.io.IOException;
import java.util.Objects;
import org.apache.bcel.generic.Type;
import org.apache.bcel.util.BCELComparator;

public final class Method extends FieldOrMethod {
   public static final Method[] EMPTY_ARRAY = new Method[0];
   private static BCELComparator bcelComparator = new BCELComparator() {
      @Override
      public boolean equals(Object var1, Object var2) {
         Method var3 = (Method)var1;
         Method var4 = (Method)var2;
         return Objects.equals(var3.getName(), var4.getName()) && Objects.equals(var3.getSignature(), var4.getSignature());
      }

      @Override
      public int hashCode(Object var1) {
         Method var2 = (Method)var1;
         return var2.getSignature().hashCode() ^ var2.getName().hashCode();
      }
   };
   static final Method[] EMPTY_METHOD_ARRAY = new Method[0];
   private ParameterAnnotationEntry[] parameterAnnotationEntries;

   public static BCELComparator getComparator() {
      return bcelComparator;
   }

   public static void setComparator(BCELComparator var0) {
      bcelComparator = var0;
   }

   public Method() {
   }

   Method(DataInput var1, ConstantPool var2) throws IOException, ClassFormatException {
      super(var1, var2);
   }

   public Method(int var1, int var2, int var3, Attribute[] var4, ConstantPool var5) {
      super(var1, var2, var3, var4, var5);
   }

   public Method(Method var1) {
      super(var1);
   }

   @Override
   public void accept(Visitor var1) {
      var1.visitMethod(this);
   }

   public Method copy(ConstantPool var1) {
      return (Method)this.copy_(var1);
   }

   @Override
   public boolean equals(Object var1) {
      return bcelComparator.equals(this, var1);
   }

   public Type[] getArgumentTypes() {
      return Type.getArgumentTypes(this.getSignature());
   }

   public Code getCode() {
      for (Attribute var4 : super.getAttributes()) {
         if (var4 instanceof Code) {
            return (Code)var4;
         }
      }

      return null;
   }

   public ExceptionTable getExceptionTable() {
      for (Attribute var4 : super.getAttributes()) {
         if (var4 instanceof ExceptionTable) {
            return (ExceptionTable)var4;
         }
      }

      return null;
   }

   public LineNumberTable getLineNumberTable() {
      Code var1 = this.getCode();
      return var1 == null ? null : var1.getLineNumberTable();
   }

   public LocalVariableTable getLocalVariableTable() {
      Code var1 = this.getCode();
      return var1 == null ? null : var1.getLocalVariableTable();
   }

   public ParameterAnnotationEntry[] getParameterAnnotationEntries() {
      if (this.parameterAnnotationEntries == null) {
         this.parameterAnnotationEntries = ParameterAnnotationEntry.createParameterAnnotationEntries(this.getAttributes());
      }

      return this.parameterAnnotationEntries;
   }

   public Type getReturnType() {
      return Type.getReturnType(this.getSignature());
   }

   @Override
   public int hashCode() {
      return bcelComparator.hashCode(this);
   }

   @Override
   public String toString() {
      String var1 = Utility.accessToString(super.getAccessFlags());
      ConstantUtf8 var2 = super.getConstantPool().getConstantUtf8(super.getSignatureIndex());
      String var3 = var2.getBytes();
      var2 = super.getConstantPool().getConstantUtf8(super.getNameIndex());
      String var4 = var2.getBytes();
      var3 = Utility.methodSignatureToString(var3, var4, var1, true, this.getLocalVariableTable());
      StringBuilder var5 = new StringBuilder(var3);

      for (Attribute var9 : super.getAttributes()) {
         if (!(var9 instanceof Code) && !(var9 instanceof ExceptionTable)) {
            var5.append(" [").append(var9).append("]");
         }
      }

      ExceptionTable var12 = this.getExceptionTable();
      if (var12 != null) {
         String var13 = var12.toString();
         if (!var13.isEmpty()) {
            var5.append("\n\t\tthrows ").append(var13);
         }
      }

      return var5.toString();
   }
}
