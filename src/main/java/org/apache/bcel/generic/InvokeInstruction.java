package org.apache.bcel.generic;

import java.util.StringTokenizer;
import org.apache.bcel.Const;
import org.apache.bcel.classfile.Constant;
import org.apache.bcel.classfile.ConstantCP;
import org.apache.bcel.classfile.ConstantPool;
import org.apache.bcel.classfile.Utility;

public abstract class InvokeInstruction extends FieldOrMethod implements ExceptionThrower, StackConsumer, StackProducer {
   InvokeInstruction() {
   }

   protected InvokeInstruction(short var1, int var2) {
      super(var1, var2);
   }

   @Override
   public int consumeStack(ConstantPoolGen var1) {
      byte var2;
      if (super.getOpcode() != 184 && super.getOpcode() != 186) {
         var2 = 1;
      } else {
         var2 = 0;
      }

      String var3 = this.getSignature(var1);
      return var2 + Type.getArgumentTypesSize(var3);
   }

   public Type[] getArgumentTypes(ConstantPoolGen var1) {
      return Type.getArgumentTypes(this.getSignature(var1));
   }

   @Override
   public String getClassName(ConstantPoolGen var1) {
      ConstantPool var2 = var1.getConstantPool();
      ConstantCP var3 = var2.getConstant(super.getIndex());
      String var4 = var2.getConstantString(var3.getClassIndex(), (byte)7);
      return Utility.pathToPackage(var4);
   }

   public String getMethodName(ConstantPoolGen var1) {
      return this.getName(var1);
   }

   public Type getReturnType(ConstantPoolGen var1) {
      return Type.getReturnType(this.getSignature(var1));
   }

   @Override
   public Type getType(ConstantPoolGen var1) {
      return this.getReturnType(var1);
   }

   @Override
   public int produceStack(ConstantPoolGen var1) {
      String var2 = this.getSignature(var1);
      return Type.getReturnTypeSize(var2);
   }

   @Override
   public String toString(ConstantPool var1) {
      Constant var2 = var1.getConstant(super.getIndex());
      StringTokenizer var3 = new StringTokenizer(var1.constantToString(var2));
      String var4 = Const.getOpcodeName(super.getOpcode());
      StringBuilder var5 = new StringBuilder(var4);
      if (var3.hasMoreTokens()) {
         var5.append(" ");
         var5.append(var3.nextToken().replace('.', '/'));
         if (var3.hasMoreTokens()) {
            var5.append(var3.nextToken());
         }
      }

      return var5.toString();
   }
}
