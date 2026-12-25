package org.apache.bcel.verifier.statics;

import org.apache.bcel.classfile.AnnotationDefault;
import org.apache.bcel.classfile.AnnotationEntry;
import org.apache.bcel.classfile.Annotations;
import org.apache.bcel.classfile.BootstrapMethods;
import org.apache.bcel.classfile.Code;
import org.apache.bcel.classfile.CodeException;
import org.apache.bcel.classfile.ConstantClass;
import org.apache.bcel.classfile.ConstantDouble;
import org.apache.bcel.classfile.ConstantDynamic;
import org.apache.bcel.classfile.ConstantFieldref;
import org.apache.bcel.classfile.ConstantFloat;
import org.apache.bcel.classfile.ConstantInteger;
import org.apache.bcel.classfile.ConstantInterfaceMethodref;
import org.apache.bcel.classfile.ConstantInvokeDynamic;
import org.apache.bcel.classfile.ConstantLong;
import org.apache.bcel.classfile.ConstantMethodHandle;
import org.apache.bcel.classfile.ConstantMethodType;
import org.apache.bcel.classfile.ConstantMethodref;
import org.apache.bcel.classfile.ConstantModule;
import org.apache.bcel.classfile.ConstantNameAndType;
import org.apache.bcel.classfile.ConstantPackage;
import org.apache.bcel.classfile.ConstantPool;
import org.apache.bcel.classfile.ConstantString;
import org.apache.bcel.classfile.ConstantUtf8;
import org.apache.bcel.classfile.ConstantValue;
import org.apache.bcel.classfile.Deprecated;
import org.apache.bcel.classfile.EmptyVisitor;
import org.apache.bcel.classfile.EnclosingMethod;
import org.apache.bcel.classfile.ExceptionTable;
import org.apache.bcel.classfile.Field;
import org.apache.bcel.classfile.InnerClass;
import org.apache.bcel.classfile.InnerClasses;
import org.apache.bcel.classfile.JavaClass;
import org.apache.bcel.classfile.LineNumber;
import org.apache.bcel.classfile.LineNumberTable;
import org.apache.bcel.classfile.LocalVariable;
import org.apache.bcel.classfile.LocalVariableTable;
import org.apache.bcel.classfile.LocalVariableTypeTable;
import org.apache.bcel.classfile.Method;
import org.apache.bcel.classfile.MethodParameters;
import org.apache.bcel.classfile.NestMembers;
import org.apache.bcel.classfile.Node;
import org.apache.bcel.classfile.ParameterAnnotationEntry;
import org.apache.bcel.classfile.ParameterAnnotations;
import org.apache.bcel.classfile.Signature;
import org.apache.bcel.classfile.SourceFile;
import org.apache.bcel.classfile.StackMap;
import org.apache.bcel.classfile.StackMapEntry;
import org.apache.bcel.classfile.Synthetic;
import org.apache.bcel.classfile.Unknown;
import org.apache.bcel.verifier.exc.AssertionViolatedException;

public class StringRepresentation extends EmptyVisitor {
   private String tostring;
   private final Node n;

   public StringRepresentation(Node var1) {
      this.n = var1;
      var1.accept(this);
   }

   @Override
   public String toString() {
      if (this.tostring == null) {
         throw new AssertionViolatedException("Please adapt '" + this.getClass() + "' to deal with objects of class '" + this.n.getClass() + "'.");
      } else {
         return this.tostring;
      }
   }

   private String toString(Node var1) {
      String var2;
      try {
         var2 = var1.toString();
      } catch (RuntimeException var5) {
         String var4 = var1.getClass().getName();
         var4 = var4.substring(var4.lastIndexOf(".") + 1);
         var2 = "<<" + var4 + ">>";
      }

      return var2;
   }

   @Override
   public void visitAnnotation(Annotations var1) {
      this.tostring = this.toString(var1);
   }

   @Override
   public void visitAnnotationDefault(AnnotationDefault var1) {
      this.tostring = this.toString(var1);
   }

   @Override
   public void visitAnnotationEntry(AnnotationEntry var1) {
      this.tostring = this.toString(var1);
   }

   @Override
   public void visitBootstrapMethods(BootstrapMethods var1) {
      this.tostring = this.toString(var1);
   }

   @Override
   public void visitCode(Code var1) {
      this.tostring = "<CODE>";
   }

   @Override
   public void visitCodeException(CodeException var1) {
      this.tostring = this.toString(var1);
   }

   @Override
   public void visitConstantClass(ConstantClass var1) {
      this.tostring = this.toString(var1);
   }

   @Override
   public void visitConstantDouble(ConstantDouble var1) {
      this.tostring = this.toString(var1);
   }

   @Override
   public void visitConstantDynamic(ConstantDynamic var1) {
      this.tostring = this.toString(var1);
   }

   @Override
   public void visitConstantFieldref(ConstantFieldref var1) {
      this.tostring = this.toString(var1);
   }

   @Override
   public void visitConstantFloat(ConstantFloat var1) {
      this.tostring = this.toString(var1);
   }

   @Override
   public void visitConstantInteger(ConstantInteger var1) {
      this.tostring = this.toString(var1);
   }

   @Override
   public void visitConstantInterfaceMethodref(ConstantInterfaceMethodref var1) {
      this.tostring = this.toString(var1);
   }

   @Override
   public void visitConstantInvokeDynamic(ConstantInvokeDynamic var1) {
      this.tostring = this.toString(var1);
   }

   @Override
   public void visitConstantLong(ConstantLong var1) {
      this.tostring = this.toString(var1);
   }

   @Override
   public void visitConstantMethodHandle(ConstantMethodHandle var1) {
      this.tostring = this.toString(var1);
   }

   @Override
   public void visitConstantMethodref(ConstantMethodref var1) {
      this.tostring = this.toString(var1);
   }

   @Override
   public void visitConstantMethodType(ConstantMethodType var1) {
      this.tostring = this.toString(var1);
   }

   @Override
   public void visitConstantModule(ConstantModule var1) {
      this.tostring = this.toString(var1);
   }

   @Override
   public void visitConstantNameAndType(ConstantNameAndType var1) {
      this.tostring = this.toString(var1);
   }

   @Override
   public void visitConstantPackage(ConstantPackage var1) {
      this.tostring = this.toString(var1);
   }

   @Override
   public void visitConstantPool(ConstantPool var1) {
      this.tostring = this.toString(var1);
   }

   @Override
   public void visitConstantString(ConstantString var1) {
      this.tostring = this.toString(var1);
   }

   @Override
   public void visitConstantUtf8(ConstantUtf8 var1) {
      this.tostring = this.toString(var1);
   }

   @Override
   public void visitConstantValue(ConstantValue var1) {
      this.tostring = this.toString(var1);
   }

   @Override
   public void visitDeprecated(Deprecated var1) {
      this.tostring = this.toString(var1);
   }

   @Override
   public void visitEnclosingMethod(EnclosingMethod var1) {
      this.tostring = this.toString(var1);
   }

   @Override
   public void visitExceptionTable(ExceptionTable var1) {
      this.tostring = this.toString(var1);
   }

   @Override
   public void visitField(Field var1) {
      this.tostring = this.toString(var1);
   }

   @Override
   public void visitInnerClass(InnerClass var1) {
      this.tostring = this.toString(var1);
   }

   @Override
   public void visitInnerClasses(InnerClasses var1) {
      this.tostring = this.toString(var1);
   }

   @Override
   public void visitJavaClass(JavaClass var1) {
      this.tostring = this.toString(var1);
   }

   @Override
   public void visitLineNumber(LineNumber var1) {
      this.tostring = this.toString(var1);
   }

   @Override
   public void visitLineNumberTable(LineNumberTable var1) {
      this.tostring = "<LineNumberTable: " + this.toString(var1) + ">";
   }

   @Override
   public void visitLocalVariable(LocalVariable var1) {
      this.tostring = this.toString(var1);
   }

   @Override
   public void visitLocalVariableTable(LocalVariableTable var1) {
      this.tostring = "<LocalVariableTable: " + this.toString(var1) + ">";
   }

   @Override
   public void visitLocalVariableTypeTable(LocalVariableTypeTable var1) {
      this.tostring = this.toString(var1);
   }

   @Override
   public void visitMethod(Method var1) {
      this.tostring = this.toString(var1);
   }

   @Override
   public void visitMethodParameters(MethodParameters var1) {
      this.tostring = this.toString(var1);
   }

   @Override
   public void visitNestMembers(NestMembers var1) {
      this.tostring = this.toString(var1);
   }

   @Override
   public void visitParameterAnnotation(ParameterAnnotations var1) {
      this.tostring = this.toString(var1);
   }

   @Override
   public void visitParameterAnnotationEntry(ParameterAnnotationEntry var1) {
      this.tostring = this.toString(var1);
   }

   @Override
   public void visitSignature(Signature var1) {
      this.tostring = this.toString(var1);
   }

   @Override
   public void visitSourceFile(SourceFile var1) {
      this.tostring = this.toString(var1);
   }

   @Override
   public void visitStackMap(StackMap var1) {
      this.tostring = this.toString(var1);
   }

   @Override
   public void visitStackMapEntry(StackMapEntry var1) {
      this.tostring = this.toString(var1);
   }

   @Override
   public void visitSynthetic(Synthetic var1) {
      this.tostring = this.toString(var1);
   }

   @Override
   public void visitUnknown(Unknown var1) {
      this.tostring = this.toString(var1);
   }
}
