package org.apache.bcel.generic;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.Comparator;
import java.util.Hashtable;
import java.util.List;
import java.util.Objects;
import java.util.Stack;
import org.apache.bcel.classfile.AnnotationEntry;
import org.apache.bcel.classfile.Annotations;
import org.apache.bcel.classfile.Attribute;
import org.apache.bcel.classfile.Code;
import org.apache.bcel.classfile.CodeException;
import org.apache.bcel.classfile.ExceptionTable;
import org.apache.bcel.classfile.LineNumber;
import org.apache.bcel.classfile.LineNumberTable;
import org.apache.bcel.classfile.LocalVariable;
import org.apache.bcel.classfile.LocalVariableTable;
import org.apache.bcel.classfile.LocalVariableTypeTable;
import org.apache.bcel.classfile.Method;
import org.apache.bcel.classfile.ParameterAnnotationEntry;
import org.apache.bcel.classfile.ParameterAnnotations;
import org.apache.bcel.classfile.RuntimeVisibleParameterAnnotations;
import org.apache.bcel.classfile.Utility;
import org.apache.bcel.util.BCELComparator;
import org.apache.commons.lang3.ArrayUtils;

public class MethodGen extends FieldGenOrMethodGen {
   private static BCELComparator bcelComparator = new BCELComparator() {
      @Override
      public boolean equals(Object var1, Object var2) {
         FieldGenOrMethodGen var3 = (FieldGenOrMethodGen)var1;
         FieldGenOrMethodGen var4 = (FieldGenOrMethodGen)var2;
         return Objects.equals(var3.getName(), var4.getName()) && Objects.equals(var3.getSignature(), var4.getSignature());
      }

      @Override
      public int hashCode(Object var1) {
         FieldGenOrMethodGen var2 = (FieldGenOrMethodGen)var1;
         return var2.getSignature().hashCode() ^ var2.getName().hashCode();
      }
   };
   private String className;
   private Type[] argTypes;
   private String[] argNames;
   private int maxLocals;
   private int maxStack;
   private InstructionList il;
   private boolean stripAttributes;
   private LocalVariableTypeTable localVariableTypeTable;
   private final List<LocalVariableGen> variableList = new ArrayList<>();
   private final List<LineNumberGen> lineNumberList = new ArrayList<>();
   private final List<CodeExceptionGen> exceptionList = new ArrayList<>();
   private final List<String> throwsList = new ArrayList<>();
   private final List<Attribute> codeAttrsList = new ArrayList<>();
   private List<AnnotationEntryGen>[] paramAnnotations;
   private boolean hasParameterAnnotations;
   private boolean haveUnpackedParameterAnnotations;
   private List<MethodObserver> observers;

   private static byte[] getByteCodes(Method var0) {
      Code var1 = var0.getCode();
      if (var1 == null) {
         throw new IllegalStateException(String.format("The method '%s' has no code.", var0));
      } else {
         return var1.getCode();
      }
   }

   public static BCELComparator getComparator() {
      return bcelComparator;
   }

   public static int getMaxStack(ConstantPoolGen var0, InstructionList var1, CodeExceptionGen[] var2) {
      MethodGen.BranchStack var3 = new MethodGen.BranchStack();

      for (CodeExceptionGen var7 : var2) {
         InstructionHandle var8 = var7.getHandlerPC();
         if (var8 != null) {
            var3.push(var8, 1);
         }
      }

      int var17 = 0;
      int var18 = 0;
      InstructionHandle var19 = var1.getStart();

      while (var19 != null) {
         Instruction var20 = var19.getInstruction();
         short var21 = var20.getOpcode();
         int var9 = var20.produceStack(var0) - var20.consumeStack(var0);
         var17 += var9;
         if (var17 > var18) {
            var18 = var17;
         }

         if (!(var20 instanceof BranchInstruction)) {
            if (var21 == 191 || var21 == 169 || var21 >= 172 && var21 <= 177) {
               var19 = null;
            }
         } else {
            BranchInstruction var10 = (BranchInstruction)var20;
            if (var20 instanceof Select) {
               Select var11 = (Select)var10;
               InstructionHandle[] var12 = var11.getTargets();

               for (InstructionHandle var16 : var12) {
                  var3.push(var16, var17);
               }

               var19 = null;
            } else if (!(var10 instanceof IfInstruction)) {
               if (var21 == 168 || var21 == 201) {
                  var3.push(var19.getNext(), var17 - 1);
               }

               var19 = null;
            }

            var3.push(var10.getTarget(), var17);
         }

         if (var19 != null) {
            var19 = var19.getNext();
         }

         if (var19 == null) {
            MethodGen.BranchTarget var22 = var3.pop();
            if (var22 != null) {
               var19 = var22.target;
               var17 = var22.stackDepth;
            }
         }
      }

      return var18;
   }

   public static void setComparator(BCELComparator var0) {
      bcelComparator = var0;
   }

   public MethodGen(int var1, Type var2, Type[] var3, String[] var4, String var5, String var6, InstructionList var7, ConstantPoolGen var8) {
      super(var1);
      this.setType(var2);
      this.setArgumentTypes(var3);
      this.setArgumentNames(var4);
      this.setName(var5);
      this.setClassName(var6);
      this.setInstructionList(var7);
      this.setConstantPool(var8);
      boolean var9 = this.isAbstract() || this.isNative();
      InstructionHandle var10 = null;
      Object var11 = null;
      if (!var9) {
         var10 = var7.getStart();
         if (!this.isStatic() && var6 != null) {
            this.addLocalVariable("this", ObjectType.getInstance(var6), var10, (InstructionHandle)var11);
         }
      }

      if (var3 != null) {
         int var12 = var3.length;

         for (Type var16 : var3) {
            if (Type.VOID == var16) {
               throw new ClassGenException("'void' is an illegal argument type for a method");
            }
         }

         if (var4 != null) {
            if (var12 != var4.length) {
               throw new ClassGenException("Mismatch in argument array lengths: " + var12 + " vs. " + var4.length);
            }
         } else {
            var4 = new String[var12];

            for (int var17 = 0; var17 < var12; var17++) {
               var4[var17] = "arg" + var17;
            }

            this.setArgumentNames(var4);
         }

         if (!var9) {
            for (int var18 = 0; var18 < var12; var18++) {
               this.addLocalVariable(var4[var18], var3[var18], var10, (InstructionHandle)var11);
            }
         }
      }
   }

   public MethodGen(Method var1, String var2, ConstantPoolGen var3) {
      this(
         var1.getAccessFlags(),
         Type.getReturnType(var1.getSignature()),
         Type.getArgumentTypes(var1.getSignature()),
         null,
         var1.getName(),
         var2,
         (var1.getAccessFlags() & 1280) == 0 ? new InstructionList(getByteCodes(var1)) : null,
         var3
      );
      Attribute[] var4 = var1.getAttributes();

      for (Attribute var8 : var4) {
         Attribute var9 = var8;
         if (!(var9 instanceof Code)) {
            if (var9 instanceof ExceptionTable) {
               Collections.addAll(this.throwsList, ((ExceptionTable)var9).getExceptionNames());
            } else if (var9 instanceof Annotations) {
               Annotations var22 = (Annotations)var9;
               var22.forEach(var2x -> this.addAnnotationEntry(new AnnotationEntryGen(var2x, var3, false)));
            } else {
               this.addAttribute(var9);
            }
         } else {
            Code var10 = (Code)var9;
            this.setMaxStack(var10.getMaxStack());
            this.setMaxLocals(var10.getMaxLocals());
            CodeException[] var11 = var10.getExceptionTable();
            if (var11 != null) {
               for (CodeException var15 : var11) {
                  int var16 = var15.getCatchType();
                  ObjectType var17 = null;
                  if (var16 > 0) {
                     String var18 = var1.getConstantPool().getConstantString(var16, (byte)7);
                     var17 = ObjectType.getInstance(var18);
                  }

                  int var28 = var15.getEndPC();
                  int var19 = getByteCodes(var1).length;
                  InstructionHandle var20;
                  if (var19 == var28) {
                     var20 = this.il.getEnd();
                  } else {
                     var20 = this.il.findHandle(var28);
                     var20 = var20.getPrev();
                  }

                  this.addExceptionHandler(this.il.findHandle(var15.getStartPC()), var20, this.il.findHandle(var15.getHandlerPC()), var17);
               }
            }

            Attribute[] var23 = var10.getAttributes();

            for (Attribute var27 : var23) {
               var9 = var27;
               if (var9 instanceof LineNumberTable) {
                  ((LineNumberTable)var9).forEach(var1x -> {
                     InstructionHandle var2x = this.il.findHandle(var1x.getStartPC());
                     if (var2x != null) {
                        this.addLineNumber(var2x, var1x.getLineNumber());
                     }
                  });
               } else if (var9 instanceof LocalVariableTable) {
                  this.updateLocalVariableTable((LocalVariableTable)var9);
               } else if (var9 instanceof LocalVariableTypeTable) {
                  this.localVariableTypeTable = (LocalVariableTypeTable)var9.copy(var3.getConstantPool());
               } else {
                  this.addCodeAttribute(var9);
               }
            }
         }
      }
   }

   public void addAnnotationsAsAttribute(ConstantPoolGen var1) {
      this.addAll(AnnotationEntryGen.getAnnotationAttributes(var1, super.getAnnotationEntries()));
   }

   public void addCodeAttribute(Attribute var1) {
      this.codeAttrsList.add(var1);
   }

   public void addException(String var1) {
      this.throwsList.add(var1);
   }

   public CodeExceptionGen addExceptionHandler(InstructionHandle var1, InstructionHandle var2, InstructionHandle var3, ObjectType var4) {
      if (var1 != null && var2 != null && var3 != null) {
         CodeExceptionGen var5 = new CodeExceptionGen(var1, var2, var3, var4);
         this.exceptionList.add(var5);
         return var5;
      } else {
         throw new ClassGenException("Exception handler target is null instruction");
      }
   }

   public LineNumberGen addLineNumber(InstructionHandle var1, int var2) {
      LineNumberGen var3 = new LineNumberGen(var1, var2);
      this.lineNumberList.add(var3);
      return var3;
   }

   public LocalVariableGen addLocalVariable(String var1, Type var2, InstructionHandle var3, InstructionHandle var4) {
      return this.addLocalVariable(var1, var2, this.maxLocals, var3, var4);
   }

   public LocalVariableGen addLocalVariable(String var1, Type var2, int var3, InstructionHandle var4, InstructionHandle var5) {
      return this.addLocalVariable(var1, var2, var3, var4, var5, var3);
   }

   public LocalVariableGen addLocalVariable(String var1, Type var2, int var3, InstructionHandle var4, InstructionHandle var5, int var6) {
      byte var7 = var2.getType();
      if (var7 != 16) {
         int var8 = var2.getSize();
         if (var3 + var8 > this.maxLocals) {
            this.maxLocals = var3 + var8;
         }

         LocalVariableGen var9 = new LocalVariableGen(var3, var1, var2, var4, var5, var6);
         int var10;
         if ((var10 = this.variableList.indexOf(var9)) >= 0) {
            this.variableList.set(var10, var9);
         } else {
            this.variableList.add(var9);
         }

         return var9;
      } else {
         throw new IllegalArgumentException("Can not use " + var2 + " as type for local variable");
      }
   }

   public void addObserver(MethodObserver var1) {
      if (this.observers == null) {
         this.observers = new ArrayList<>();
      }

      this.observers.add(var1);
   }

   public void addParameterAnnotation(int var1, AnnotationEntryGen var2) {
      this.ensureExistingParameterAnnotationsUnpacked();
      if (!this.hasParameterAnnotations) {
         List[] var3 = new List[this.argTypes.length];
         this.paramAnnotations = var3;
         this.hasParameterAnnotations = true;
      }

      List var5 = this.paramAnnotations[var1];
      if (var5 != null) {
         var5.add(var2);
      } else {
         ArrayList var4 = new ArrayList();
         var4.add(var2);
         this.paramAnnotations[var1] = var4;
      }
   }

   public void addParameterAnnotationsAsAttribute(ConstantPoolGen var1) {
      if (this.hasParameterAnnotations) {
         Attribute[] var2 = AnnotationEntryGen.getParameterAnnotationAttributes(var1, this.paramAnnotations);
         if (var2 != null) {
            this.addAll(var2);
         }
      }
   }

   private Attribute[] addRuntimeAnnotationsAsAttribute(ConstantPoolGen var1) {
      Attribute[] var2 = AnnotationEntryGen.getAnnotationAttributes(var1, super.getAnnotationEntries());
      this.addAll(var2);
      return var2;
   }

   private Attribute[] addRuntimeParameterAnnotationsAsAttribute(ConstantPoolGen var1) {
      if (!this.hasParameterAnnotations) {
         return Attribute.EMPTY_ARRAY;
      }

      Attribute[] var2 = AnnotationEntryGen.getParameterAnnotationAttributes(var1, this.paramAnnotations);
      this.addAll(var2);
      return var2;
   }

   private void adjustLocalVariableTypeTable(LocalVariableTable var1) {
      LocalVariable[] var2 = var1.getLocalVariableTable();

      for (LocalVariable var6 : this.localVariableTypeTable.getLocalVariableTypeTable()) {
         for (LocalVariable var10 : var2) {
            if (var6.getName().equals(var10.getName()) && var6.getIndex() == var10.getOrigIndex()) {
               var6.setLength(var10.getLength());
               var6.setStartPC(var10.getStartPC());
               var6.setIndex(var10.getIndex());
               break;
            }
         }
      }
   }

   public MethodGen copy(String var1, ConstantPoolGen var2) {
      Method var3 = ((MethodGen)this.clone()).getMethod();
      MethodGen var4 = new MethodGen(var3, var1, super.getConstantPool());
      if (super.getConstantPool() != var2) {
         var4.setConstantPool(var2);
         var4.getInstructionList().replaceConstantPool(super.getConstantPool(), var2);
      }

      return var4;
   }

   private void ensureExistingParameterAnnotationsUnpacked() {
      if (!this.haveUnpackedParameterAnnotations) {
         Attribute[] var1 = this.getAttributes();
         ParameterAnnotations var2 = null;
         ParameterAnnotations var3 = null;

         for (Attribute var7 : var1) {
            if (var7 instanceof ParameterAnnotations) {
               if (!this.hasParameterAnnotations) {
                  List[] var8 = new List[this.argTypes.length];
                  this.paramAnnotations = var8;
                  Arrays.setAll(this.paramAnnotations, var0 -> new ArrayList<>());
               }

               this.hasParameterAnnotations = true;
               ParameterAnnotations var13 = (ParameterAnnotations)var7;
               if (var13 instanceof RuntimeVisibleParameterAnnotations) {
                  var2 = var13;
               } else {
                  var3 = var13;
               }

               ParameterAnnotationEntry[] var9 = var13.getParameterAnnotationEntries();

               for (int var10 = 0; var10 < var9.length; var10++) {
                  ParameterAnnotationEntry var11 = var13.getParameterAnnotationEntries()[var10];
                  List var12 = this.makeMutableVersion(var11.getAnnotationEntries());
                  this.paramAnnotations[var10].addAll(var12);
               }
            }
         }

         if (var2 != null) {
            this.removeAttribute(var2);
         }

         if (var3 != null) {
            this.removeAttribute(var3);
         }

         this.haveUnpackedParameterAnnotations = true;
      }
   }

   @Override
   public boolean equals(Object var1) {
      return bcelComparator.equals(this, var1);
   }

   public List<AnnotationEntryGen> getAnnotationsOnParameter(int var1) {
      this.ensureExistingParameterAnnotationsUnpacked();
      return this.hasParameterAnnotations && var1 <= this.argTypes.length ? this.paramAnnotations[var1] : null;
   }

   public String getArgumentName(int var1) {
      return this.argNames[var1];
   }

   public String[] getArgumentNames() {
      return (String[])this.argNames.clone();
   }

   public Type getArgumentType(int var1) {
      return this.argTypes[var1];
   }

   public Type[] getArgumentTypes() {
      return (Type[])this.argTypes.clone();
   }

   public String getClassName() {
      return this.className;
   }

   public Attribute[] getCodeAttributes() {
      return this.codeAttrsList.toArray(Attribute.EMPTY_ARRAY);
   }

   private CodeException[] getCodeExceptions() {
      int var1 = this.exceptionList.size();
      CodeException[] var2 = new CodeException[var1];
      Arrays.setAll(var2, var1x -> this.exceptionList.get(var1x).getCodeException(super.getConstantPool()));
      return var2;
   }

   public CodeExceptionGen[] getExceptionHandlers() {
      return this.exceptionList.toArray(CodeExceptionGen.EMPTY_ARRAY);
   }

   public String[] getExceptions() {
      return this.throwsList.toArray(ArrayUtils.EMPTY_STRING_ARRAY);
   }

   private ExceptionTable getExceptionTable(ConstantPoolGen var1) {
      int var2 = this.throwsList.size();
      int[] var3 = new int[var2];
      Arrays.setAll(var3, var2x -> var1.addClass(this.throwsList.get(var2x)));
      return new ExceptionTable(var1.addUtf8("Exceptions"), 2 + 2 * var2, var3, var1.getConstantPool());
   }

   public InstructionList getInstructionList() {
      return this.il;
   }

   public LineNumberGen[] getLineNumbers() {
      return this.lineNumberList.toArray(LineNumberGen.EMPTY_ARRAY);
   }

   public LineNumberTable getLineNumberTable(ConstantPoolGen var1) {
      int var2 = this.lineNumberList.size();
      LineNumber[] var3 = new LineNumber[var2];
      Arrays.setAll(var3, var1x -> this.lineNumberList.get(var1x).getLineNumber());
      return new LineNumberTable(var1.addUtf8("LineNumberTable"), 2 + var3.length * 4, var3, var1.getConstantPool());
   }

   public LocalVariableGen[] getLocalVariables() {
      int var1 = this.variableList.size();
      LocalVariableGen[] var2 = new LocalVariableGen[var1];
      this.variableList.toArray(var2);

      for (int var3 = 0; var3 < var1; var3++) {
         if (var2[var3].getStart() == null && this.il != null) {
            var2[var3].setStart(this.il.getStart());
         }

         if (var2[var3].getEnd() == null && this.il != null) {
            var2[var3].setEnd(this.il.getEnd());
         }
      }

      if (var1 > 1) {
         Arrays.sort(var2, Comparator.comparingInt(LocalVariableGen::getIndex));
      }

      return var2;
   }

   public LocalVariableTable getLocalVariableTable(ConstantPoolGen var1) {
      LocalVariableGen[] var2 = this.getLocalVariables();
      int var3 = var2.length;
      LocalVariable[] var4 = new LocalVariable[var3];
      Arrays.setAll(var4, var2x -> var2[var2x].getLocalVariable(var1));
      return new LocalVariableTable(var1.addUtf8("LocalVariableTable"), 2 + var4.length * 10, var4, var1.getConstantPool());
   }

   public LocalVariableTypeTable getLocalVariableTypeTable() {
      return this.localVariableTypeTable;
   }

   public int getMaxLocals() {
      return this.maxLocals;
   }

   public int getMaxStack() {
      return this.maxStack;
   }

   public Method getMethod() {
      String var1 = this.getSignature();
      ConstantPoolGen var2 = super.getConstantPool();
      int var3 = var2.addUtf8(super.getName());
      int var4 = var2.addUtf8(var1);
      byte[] var5 = this.il != null ? this.il.getByteCode() : null;
      LineNumberTable var6 = null;
      LocalVariableTable var7 = null;
      if (!this.variableList.isEmpty() && !this.stripAttributes) {
         this.updateLocalVariableTable(this.getLocalVariableTable(var2));
         this.addCodeAttribute(var7 = this.getLocalVariableTable(var2));
      }

      if (this.localVariableTypeTable != null) {
         if (var7 != null) {
            this.adjustLocalVariableTypeTable(var7);
         }

         this.addCodeAttribute(this.localVariableTypeTable);
      }

      if (!this.lineNumberList.isEmpty() && !this.stripAttributes) {
         this.addCodeAttribute(var6 = this.getLineNumberTable(var2));
      }

      Attribute[] var8 = this.getCodeAttributes();
      int var9 = 0;

      for (Attribute var13 : var8) {
         var9 += var13.getLength() + 6;
      }

      CodeException[] var18 = this.getCodeExceptions();
      int var19 = var18.length * 8;
      Code var20 = null;
      if (var5 != null && !this.isAbstract() && !this.isNative()) {
         Attribute[] var21 = this.getAttributes();

         for (Attribute var17 : var21) {
            if (var17 instanceof Code) {
               this.removeAttribute(var17);
            }
         }

         var20 = new Code(
            var2.addUtf8("Code"), 8 + var5.length + 2 + var19 + 2 + var9, this.maxStack, this.maxLocals, var5, var18, var8, var2.getConstantPool()
         );
         this.addAttribute(var20);
      }

      Attribute[] var22 = this.addRuntimeAnnotationsAsAttribute(var2);
      Attribute[] var23 = this.addRuntimeParameterAnnotationsAsAttribute(var2);
      ExceptionTable var24 = null;
      if (!this.throwsList.isEmpty()) {
         this.addAttribute(var24 = this.getExceptionTable(var2));
      }

      Method var25 = new Method(super.getAccessFlags(), var3, var4, this.getAttributes(), var2.getConstantPool());
      if (var7 != null) {
         this.removeCodeAttribute(var7);
      }

      if (this.localVariableTypeTable != null) {
         this.removeCodeAttribute(this.localVariableTypeTable);
      }

      if (var6 != null) {
         this.removeCodeAttribute(var6);
      }

      if (var20 != null) {
         this.removeAttribute(var20);
      }

      if (var24 != null) {
         this.removeAttribute(var24);
      }

      this.removeRuntimeAttributes(var22);
      this.removeRuntimeAttributes(var23);
      return var25;
   }

   public Type getReturnType() {
      return this.getType();
   }

   @Override
   public String getSignature() {
      return Type.getMethodSignature(super.getType(), this.argTypes);
   }

   @Override
   public int hashCode() {
      return bcelComparator.hashCode(this);
   }

   private List<AnnotationEntryGen> makeMutableVersion(AnnotationEntry[] var1) {
      ArrayList var2 = new ArrayList();

      for (AnnotationEntry var6 : var1) {
         var2.add(new AnnotationEntryGen(var6, this.getConstantPool(), false));
      }

      return var2;
   }

   public void removeCodeAttribute(Attribute var1) {
      this.codeAttrsList.remove(var1);
   }

   public void removeCodeAttributes() {
      this.localVariableTypeTable = null;
      this.codeAttrsList.clear();
   }

   public void removeException(String var1) {
      this.throwsList.remove(var1);
   }

   public void removeExceptionHandler(CodeExceptionGen var1) {
      this.exceptionList.remove(var1);
   }

   public void removeExceptionHandlers() {
      this.exceptionList.clear();
   }

   public void removeExceptions() {
      this.throwsList.clear();
   }

   public void removeLineNumber(LineNumberGen var1) {
      this.lineNumberList.remove(var1);
   }

   public void removeLineNumbers() {
      this.lineNumberList.clear();
   }

   public void removeLocalVariable(LocalVariableGen var1) {
      var1.dispose();
      this.variableList.remove(var1);
   }

   public void removeLocalVariables() {
      this.variableList.forEach(LocalVariableGen::dispose);
      this.variableList.clear();
   }

   public void removeLocalVariableTypeTable() {
      this.localVariableTypeTable = null;
   }

   public void removeNOPs() {
      if (this.il != null) {
         InstructionHandle var2 = this.il.getStart();

         while (var2 != null) {
            InstructionHandle var1 = var2.getNext();
            if (var1 != null && var2.getInstruction() instanceof NOP) {
               try {
                  this.il.delete(var2);
               } catch (TargetLostException var12) {
                  for (InstructionHandle var7 : var12.getTargets()) {
                     for (InstructionTargeter var11 : var7.getTargeters()) {
                        var11.updateTarget(var7, var1);
                     }
                  }
               }
            }

            var2 = var1;
         }
      }
   }

   public void removeObserver(MethodObserver var1) {
      if (this.observers != null) {
         this.observers.remove(var1);
      }
   }

   public void removeRuntimeAttributes(Attribute[] var1) {
      for (Attribute var5 : var1) {
         this.removeAttribute(var5);
      }
   }

   public void setArgumentName(int var1, String var2) {
      this.argNames[var1] = var2;
   }

   public void setArgumentNames(String[] var1) {
      this.argNames = var1;
   }

   public void setArgumentType(int var1, Type var2) {
      this.argTypes[var1] = var2;
   }

   public void setArgumentTypes(Type[] var1) {
      this.argTypes = var1;
   }

   public void setClassName(String var1) {
      this.className = var1;
   }

   public void setInstructionList(InstructionList var1) {
      this.il = var1;
   }

   public void setMaxLocals() {
      if (this.il != null) {
         int var1 = this.isStatic() ? 0 : 1;
         if (this.argTypes != null) {
            for (Type var5 : this.argTypes) {
               var1 += var5.getSize();
            }
         }

         for (InstructionHandle var6 = this.il.getStart(); var6 != null; var6 = var6.getNext()) {
            Instruction var7 = var6.getInstruction();
            if (var7 instanceof LocalVariableInstruction || var7 instanceof RET || var7 instanceof IINC) {
               int var8 = ((IndexedInstruction)var7).getIndex() + ((TypedInstruction)var7).getType(super.getConstantPool()).getSize();
               if (var8 > var1) {
                  var1 = var8;
               }
            }
         }

         this.maxLocals = var1;
      } else {
         this.maxLocals = 0;
      }
   }

   public void setMaxLocals(int var1) {
      this.maxLocals = var1;
   }

   public void setMaxStack() {
      if (this.il != null) {
         this.maxStack = getMaxStack(super.getConstantPool(), this.il, this.getExceptionHandlers());
      } else {
         this.maxStack = 0;
      }
   }

   public void setMaxStack(int var1) {
      this.maxStack = var1;
   }

   public void setReturnType(Type var1) {
      this.setType(var1);
   }

   public void stripAttributes(boolean var1) {
      this.stripAttributes = var1;
   }

   @Override
   public final String toString() {
      String var1 = Utility.accessToString(super.getAccessFlags());
      String var2 = Type.getMethodSignature(super.getType(), this.argTypes);
      var2 = Utility.methodSignatureToString(var2, super.getName(), var1, true, this.getLocalVariableTable(super.getConstantPool()));
      StringBuilder var3 = new StringBuilder(var2);

      for (Attribute var7 : this.getAttributes()) {
         if (!(var7 instanceof Code) && !(var7 instanceof ExceptionTable)) {
            var3.append(" [").append(var7).append("]");
         }
      }

      if (!this.throwsList.isEmpty()) {
         for (String var10 : this.throwsList) {
            var3.append("\n\t\tthrows ").append(var10);
         }
      }

      return var3.toString();
   }

   public void update() {
      if (this.observers != null) {
         for (MethodObserver var2 : this.observers) {
            var2.notify(this);
         }
      }
   }

   private void updateLocalVariableTable(LocalVariableTable var1) {
      this.removeLocalVariables();

      for (LocalVariable var5 : var1.getLocalVariableTable()) {
         InstructionHandle var6 = this.il.findHandle(var5.getStartPC());
         InstructionHandle var7 = this.il.findHandle(var5.getStartPC() + var5.getLength());
         if (null == var6) {
            var6 = this.il.getStart();
         }

         this.addLocalVariable(var5.getName(), Type.getType(var5.getSignature()), var5.getIndex(), var6, var7, var5.getOrigIndex());
      }
   }

   static final class BranchStack {
      private final Stack<MethodGen.BranchTarget> branchTargets = new Stack<>();
      private final Hashtable<InstructionHandle, MethodGen.BranchTarget> visitedTargets = new Hashtable<>();

      public MethodGen.BranchTarget pop() {
         return !this.branchTargets.empty() ? this.branchTargets.pop() : null;
      }

      public void push(InstructionHandle var1, int var2) {
         if (!this.visited(var1)) {
            this.branchTargets.push(this.visit(var1, var2));
         }
      }

      private MethodGen.BranchTarget visit(InstructionHandle var1, int var2) {
         MethodGen.BranchTarget var3 = new MethodGen.BranchTarget(var1, var2);
         this.visitedTargets.put(var1, var3);
         return var3;
      }

      private boolean visited(InstructionHandle var1) {
         return this.visitedTargets.get(var1) != null;
      }
   }

   static final class BranchTarget {
      final InstructionHandle target;
      final int stackDepth;

      BranchTarget(InstructionHandle var1, int var2) {
         this.target = var1;
         this.stackDepth = var2;
      }
   }
}
