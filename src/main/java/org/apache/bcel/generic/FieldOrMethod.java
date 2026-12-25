package org.apache.bcel.generic;

import org.apache.bcel.classfile.ConstantCP;
import org.apache.bcel.classfile.ConstantNameAndType;
import org.apache.bcel.classfile.ConstantPool;
import org.apache.bcel.classfile.ConstantUtf8;
import org.apache.bcel.classfile.Utility;

public abstract class FieldOrMethod extends CPInstruction implements LoadClass {
   FieldOrMethod() {
   }

   protected FieldOrMethod(short var1, int var2) {
      super(var1, var2);
   }

   @Deprecated
   public String getClassName(ConstantPoolGen var1) {
      ConstantPool var2 = var1.getConstantPool();
      ConstantCP var3 = var2.getConstant(super.getIndex());
      String var4 = var2.getConstantString(var3.getClassIndex(), (byte)7);
      return var4.startsWith("[") ? "java.lang.Object" : Utility.pathToPackage(var4);
   }

   @Deprecated
   public ObjectType getClassType(ConstantPoolGen var1) {
      return ObjectType.getInstance(this.getClassName(var1));
   }

   @Override
   public ObjectType getLoadClassType(ConstantPoolGen var1) {
      ReferenceType var2 = this.getReferenceType(var1);
      if (var2 instanceof ObjectType) {
         return (ObjectType)var2;
      } else {
         throw new ClassGenException(var2.getClass().getCanonicalName() + " " + var2.getSignature() + " does not represent an ObjectType");
      }
   }

   public String getName(ConstantPoolGen var1) {
      ConstantPool var2 = var1.getConstantPool();
      ConstantCP var3 = var2.getConstant(super.getIndex());
      ConstantNameAndType var4 = var2.getConstant(var3.getNameAndTypeIndex());
      return var2.<ConstantUtf8>getConstant(var4.getNameIndex()).getBytes();
   }

   public ReferenceType getReferenceType(ConstantPoolGen var1) {
      ConstantPool var2 = var1.getConstantPool();
      ConstantCP var3 = var2.getConstant(super.getIndex());
      String var4 = var2.getConstantString(var3.getClassIndex(), (byte)7);
      if (var4.startsWith("[")) {
         return (ArrayType)Type.getType(var4);
      }

      var4 = Utility.pathToPackage(var4);
      return ObjectType.getInstance(var4);
   }

   public String getSignature(ConstantPoolGen var1) {
      ConstantPool var2 = var1.getConstantPool();
      ConstantCP var3 = var2.getConstant(super.getIndex());
      ConstantNameAndType var4 = var2.getConstant(var3.getNameAndTypeIndex());
      return var2.<ConstantUtf8>getConstant(var4.getSignatureIndex()).getBytes();
   }
}
