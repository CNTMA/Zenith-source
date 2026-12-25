package org.apache.bcel.classfile;

import java.util.Objects;
import java.util.Stack;
import java.util.stream.Stream;

public class DescendingVisitor implements Visitor {
   private final JavaClass clazz;
   private final Visitor visitor;
   private final Stack<Object> stack = new Stack<>();

   public DescendingVisitor(JavaClass var1, Visitor var2) {
      this.clazz = var1;
      this.visitor = var2;
   }

   private <E extends Node> void accept(E[] var1) {
      Stream.of(var1).forEach(var1x -> var1x.accept(this));
   }

   public Object current() {
      return this.stack.peek();
   }

   public Object predecessor() {
      return this.predecessor(0);
   }

   public Object predecessor(int var1) {
      int var2 = this.stack.size();
      return var2 >= 2 && var1 >= 0 ? this.stack.elementAt(var2 - (var1 + 2)) : null;
   }

   public void visit() {
      this.clazz.accept(this);
   }

   @Override
   public void visitAnnotation(Annotations var1) {
      this.stack.push(var1);
      var1.accept(this.visitor);
      this.accept(var1.getAnnotationEntries());
      this.stack.pop();
   }

   @Override
   public void visitAnnotationDefault(AnnotationDefault var1) {
      this.stack.push(var1);
      var1.accept(this.visitor);
      this.stack.pop();
   }

   @Override
   public void visitAnnotationEntry(AnnotationEntry var1) {
      this.stack.push(var1);
      var1.accept(this.visitor);
      this.stack.pop();
   }

   @Override
   public void visitBootstrapMethods(BootstrapMethods var1) {
      this.stack.push(var1);
      var1.accept(this.visitor);
      this.stack.pop();
   }

   @Override
   public void visitCode(Code var1) {
      this.stack.push(var1);
      var1.accept(this.visitor);
      this.accept(var1.getExceptionTable());
      this.accept(var1.getAttributes());
      this.stack.pop();
   }

   @Override
   public void visitCodeException(CodeException var1) {
      this.stack.push(var1);
      var1.accept(this.visitor);
      this.stack.pop();
   }

   @Override
   public void visitConstantClass(ConstantClass var1) {
      this.stack.push(var1);
      var1.accept(this.visitor);
      this.stack.pop();
   }

   @Override
   public void visitConstantDouble(ConstantDouble var1) {
      this.stack.push(var1);
      var1.accept(this.visitor);
      this.stack.pop();
   }

   @Override
   public void visitConstantDynamic(ConstantDynamic var1) {
      this.stack.push(var1);
      var1.accept(this.visitor);
      this.stack.pop();
   }

   @Override
   public void visitConstantFieldref(ConstantFieldref var1) {
      this.stack.push(var1);
      var1.accept(this.visitor);
      this.stack.pop();
   }

   @Override
   public void visitConstantFloat(ConstantFloat var1) {
      this.stack.push(var1);
      var1.accept(this.visitor);
      this.stack.pop();
   }

   @Override
   public void visitConstantInteger(ConstantInteger var1) {
      this.stack.push(var1);
      var1.accept(this.visitor);
      this.stack.pop();
   }

   @Override
   public void visitConstantInterfaceMethodref(ConstantInterfaceMethodref var1) {
      this.stack.push(var1);
      var1.accept(this.visitor);
      this.stack.pop();
   }

   @Override
   public void visitConstantInvokeDynamic(ConstantInvokeDynamic var1) {
      this.stack.push(var1);
      var1.accept(this.visitor);
      this.stack.pop();
   }

   @Override
   public void visitConstantLong(ConstantLong var1) {
      this.stack.push(var1);
      var1.accept(this.visitor);
      this.stack.pop();
   }

   @Override
   public void visitConstantMethodHandle(ConstantMethodHandle var1) {
      this.stack.push(var1);
      var1.accept(this.visitor);
      this.stack.pop();
   }

   @Override
   public void visitConstantMethodref(ConstantMethodref var1) {
      this.stack.push(var1);
      var1.accept(this.visitor);
      this.stack.pop();
   }

   @Override
   public void visitConstantMethodType(ConstantMethodType var1) {
      this.stack.push(var1);
      var1.accept(this.visitor);
      this.stack.pop();
   }

   @Override
   public void visitConstantModule(ConstantModule var1) {
      this.stack.push(var1);
      var1.accept(this.visitor);
      this.stack.pop();
   }

   @Override
   public void visitConstantNameAndType(ConstantNameAndType var1) {
      this.stack.push(var1);
      var1.accept(this.visitor);
      this.stack.pop();
   }

   @Override
   public void visitConstantPackage(ConstantPackage var1) {
      this.stack.push(var1);
      var1.accept(this.visitor);
      this.stack.pop();
   }

   @Override
   public void visitConstantPool(ConstantPool var1) {
      this.stack.push(var1);
      var1.accept(this.visitor);
      Stream.of(var1.getConstantPool()).filter(Objects::nonNull).forEach(var1x -> var1x.accept(this));
      this.stack.pop();
   }

   @Override
   public void visitConstantString(ConstantString var1) {
      this.stack.push(var1);
      var1.accept(this.visitor);
      this.stack.pop();
   }

   @Override
   public void visitConstantUtf8(ConstantUtf8 var1) {
      this.stack.push(var1);
      var1.accept(this.visitor);
      this.stack.pop();
   }

   @Override
   public void visitConstantValue(ConstantValue var1) {
      this.stack.push(var1);
      var1.accept(this.visitor);
      this.stack.pop();
   }

   @Override
   public void visitDeprecated(Deprecated var1) {
      this.stack.push(var1);
      var1.accept(this.visitor);
      this.stack.pop();
   }

   @Override
   public void visitEnclosingMethod(EnclosingMethod var1) {
      this.stack.push(var1);
      var1.accept(this.visitor);
      this.stack.pop();
   }

   @Override
   public void visitExceptionTable(ExceptionTable var1) {
      this.stack.push(var1);
      var1.accept(this.visitor);
      this.stack.pop();
   }

   @Override
   public void visitField(Field var1) {
      this.stack.push(var1);
      var1.accept(this.visitor);
      this.accept(var1.getAttributes());
      this.stack.pop();
   }

   @Override
   public void visitInnerClass(InnerClass var1) {
      this.stack.push(var1);
      var1.accept(this.visitor);
      this.stack.pop();
   }

   @Override
   public void visitInnerClasses(InnerClasses var1) {
      this.stack.push(var1);
      var1.accept(this.visitor);
      this.accept(var1.getInnerClasses());
      this.stack.pop();
   }

   @Override
   public void visitJavaClass(JavaClass var1) {
      this.stack.push(var1);
      var1.accept(this.visitor);
      this.accept(var1.getFields());
      this.accept(var1.getMethods());
      this.accept(var1.getAttributes());
      var1.getConstantPool().accept(this);
      this.stack.pop();
   }

   @Override
   public void visitLineNumber(LineNumber var1) {
      this.stack.push(var1);
      var1.accept(this.visitor);
      this.stack.pop();
   }

   @Override
   public void visitLineNumberTable(LineNumberTable var1) {
      this.stack.push(var1);
      var1.accept(this.visitor);
      this.accept(var1.getLineNumberTable());
      this.stack.pop();
   }

   @Override
   public void visitLocalVariable(LocalVariable var1) {
      this.stack.push(var1);
      var1.accept(this.visitor);
      this.stack.pop();
   }

   @Override
   public void visitLocalVariableTable(LocalVariableTable var1) {
      this.stack.push(var1);
      var1.accept(this.visitor);
      this.accept(var1.getLocalVariableTable());
      this.stack.pop();
   }

   @Override
   public void visitLocalVariableTypeTable(LocalVariableTypeTable var1) {
      this.stack.push(var1);
      var1.accept(this.visitor);
      this.stack.pop();
   }

   @Override
   public void visitMethod(Method var1) {
      this.stack.push(var1);
      var1.accept(this.visitor);
      this.accept(var1.getAttributes());
      this.stack.pop();
   }

   @Override
   public void visitMethodParameter(MethodParameter var1) {
      this.stack.push(var1);
      var1.accept(this.visitor);
      this.stack.pop();
   }

   @Override
   public void visitMethodParameters(MethodParameters var1) {
      this.stack.push(var1);
      var1.accept(this.visitor);
      Stream.of(var1.getParameters()).forEach(var1x -> var1x.accept(this));
      this.stack.pop();
   }

   @Override
   public void visitModule(Module var1) {
      this.stack.push(var1);
      var1.accept(this.visitor);
      this.accept(var1.getRequiresTable());
      this.accept(var1.getExportsTable());
      this.accept(var1.getOpensTable());
      this.accept(var1.getProvidesTable());
      this.stack.pop();
   }

   @Override
   public void visitModuleExports(ModuleExports var1) {
      this.stack.push(var1);
      var1.accept(this.visitor);
      this.stack.pop();
   }

   @Override
   public void visitModuleMainClass(ModuleMainClass var1) {
      this.stack.push(var1);
      var1.accept(this.visitor);
      this.stack.pop();
   }

   @Override
   public void visitModuleOpens(ModuleOpens var1) {
      this.stack.push(var1);
      var1.accept(this.visitor);
      this.stack.pop();
   }

   @Override
   public void visitModulePackages(ModulePackages var1) {
      this.stack.push(var1);
      var1.accept(this.visitor);
      this.stack.pop();
   }

   @Override
   public void visitModuleProvides(ModuleProvides var1) {
      this.stack.push(var1);
      var1.accept(this.visitor);
      this.stack.pop();
   }

   @Override
   public void visitModuleRequires(ModuleRequires var1) {
      this.stack.push(var1);
      var1.accept(this.visitor);
      this.stack.pop();
   }

   @Override
   public void visitNestHost(NestHost var1) {
      this.stack.push(var1);
      var1.accept(this.visitor);
      this.stack.pop();
   }

   @Override
   public void visitNestMembers(NestMembers var1) {
      this.stack.push(var1);
      var1.accept(this.visitor);
      this.stack.pop();
   }

   @Override
   public void visitParameterAnnotation(ParameterAnnotations var1) {
      this.stack.push(var1);
      var1.accept(this.visitor);
      this.stack.pop();
   }

   @Override
   public void visitParameterAnnotationEntry(ParameterAnnotationEntry var1) {
      this.stack.push(var1);
      var1.accept(this.visitor);
      this.stack.pop();
   }

   @Override
   public void visitSignature(Signature var1) {
      this.stack.push(var1);
      var1.accept(this.visitor);
      this.stack.pop();
   }

   @Override
   public void visitSourceFile(SourceFile var1) {
      this.stack.push(var1);
      var1.accept(this.visitor);
      this.stack.pop();
   }

   @Override
   public void visitStackMap(StackMap var1) {
      this.stack.push(var1);
      var1.accept(this.visitor);
      this.accept(var1.getStackMap());
      this.stack.pop();
   }

   @Override
   public void visitStackMapEntry(StackMapEntry var1) {
      this.stack.push(var1);
      var1.accept(this.visitor);
      this.stack.pop();
   }

   @Override
   public void visitSynthetic(Synthetic var1) {
      this.stack.push(var1);
      var1.accept(this.visitor);
      this.stack.pop();
   }

   @Override
   public void visitUnknown(Unknown var1) {
      this.stack.push(var1);
      var1.accept(this.visitor);
      this.stack.pop();
   }
}
