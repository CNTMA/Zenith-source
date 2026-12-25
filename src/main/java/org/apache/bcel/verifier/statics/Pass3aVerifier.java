package org.apache.bcel.verifier.statics;

import java.util.Arrays;
import org.apache.bcel.Repository;
import org.apache.bcel.classfile.Attribute;
import org.apache.bcel.classfile.ClassFormatException;
import org.apache.bcel.classfile.Code;
import org.apache.bcel.classfile.CodeException;
import org.apache.bcel.classfile.Constant;
import org.apache.bcel.classfile.ConstantClass;
import org.apache.bcel.classfile.ConstantDouble;
import org.apache.bcel.classfile.ConstantFieldref;
import org.apache.bcel.classfile.ConstantFloat;
import org.apache.bcel.classfile.ConstantInteger;
import org.apache.bcel.classfile.ConstantInterfaceMethodref;
import org.apache.bcel.classfile.ConstantLong;
import org.apache.bcel.classfile.ConstantMethodref;
import org.apache.bcel.classfile.ConstantNameAndType;
import org.apache.bcel.classfile.ConstantString;
import org.apache.bcel.classfile.ConstantUtf8;
import org.apache.bcel.classfile.Field;
import org.apache.bcel.classfile.JavaClass;
import org.apache.bcel.classfile.LineNumber;
import org.apache.bcel.classfile.LineNumberTable;
import org.apache.bcel.classfile.LocalVariableTable;
import org.apache.bcel.classfile.Method;
import org.apache.bcel.generic.ALOAD;
import org.apache.bcel.generic.ANEWARRAY;
import org.apache.bcel.generic.ASTORE;
import org.apache.bcel.generic.ATHROW;
import org.apache.bcel.generic.ArrayType;
import org.apache.bcel.generic.BREAKPOINT;
import org.apache.bcel.generic.CHECKCAST;
import org.apache.bcel.generic.ConstantPoolGen;
import org.apache.bcel.generic.DLOAD;
import org.apache.bcel.generic.DSTORE;
import org.apache.bcel.generic.EmptyVisitor;
import org.apache.bcel.generic.FLOAD;
import org.apache.bcel.generic.FSTORE;
import org.apache.bcel.generic.FieldInstruction;
import org.apache.bcel.generic.GETSTATIC;
import org.apache.bcel.generic.GotoInstruction;
import org.apache.bcel.generic.IINC;
import org.apache.bcel.generic.ILOAD;
import org.apache.bcel.generic.IMPDEP1;
import org.apache.bcel.generic.IMPDEP2;
import org.apache.bcel.generic.INSTANCEOF;
import org.apache.bcel.generic.INVOKEDYNAMIC;
import org.apache.bcel.generic.INVOKEINTERFACE;
import org.apache.bcel.generic.INVOKESPECIAL;
import org.apache.bcel.generic.INVOKESTATIC;
import org.apache.bcel.generic.INVOKEVIRTUAL;
import org.apache.bcel.generic.ISTORE;
import org.apache.bcel.generic.Instruction;
import org.apache.bcel.generic.InstructionHandle;
import org.apache.bcel.generic.InstructionList;
import org.apache.bcel.generic.InvokeInstruction;
import org.apache.bcel.generic.JsrInstruction;
import org.apache.bcel.generic.LDC;
import org.apache.bcel.generic.LDC2_W;
import org.apache.bcel.generic.LLOAD;
import org.apache.bcel.generic.LOOKUPSWITCH;
import org.apache.bcel.generic.LSTORE;
import org.apache.bcel.generic.LoadClass;
import org.apache.bcel.generic.MULTIANEWARRAY;
import org.apache.bcel.generic.NEW;
import org.apache.bcel.generic.NEWARRAY;
import org.apache.bcel.generic.ObjectType;
import org.apache.bcel.generic.PUTSTATIC;
import org.apache.bcel.generic.RET;
import org.apache.bcel.generic.ReferenceType;
import org.apache.bcel.generic.ReturnInstruction;
import org.apache.bcel.generic.TABLESWITCH;
import org.apache.bcel.generic.Type;
import org.apache.bcel.verifier.PassVerifier;
import org.apache.bcel.verifier.VerificationResult;
import org.apache.bcel.verifier.Verifier;
import org.apache.bcel.verifier.VerifierFactory;
import org.apache.bcel.verifier.exc.AssertionViolatedException;
import org.apache.bcel.verifier.exc.ClassConstraintException;
import org.apache.bcel.verifier.exc.InvalidMethodException;
import org.apache.bcel.verifier.exc.StaticCodeConstraintException;
import org.apache.bcel.verifier.exc.StaticCodeInstructionConstraintException;
import org.apache.bcel.verifier.exc.StaticCodeInstructionOperandConstraintException;

public final class Pass3aVerifier extends PassVerifier {
   private final Verifier myOwner;
   private final int methodNo;
   private InstructionList instructionList;
   private Code code;

   private static boolean contains(int[] var0, int var1) {
      for (int var5 : var0) {
         if (var5 == var1) {
            return true;
         }
      }

      return false;
   }

   public Pass3aVerifier(Verifier var1, int var2) {
      this.myOwner = var1;
      this.methodNo = var2;
   }

   private void delayedPass2Checks() {
      int[] var1 = this.instructionList.getInstructionPositions();
      int var2 = this.code.getCode().length;
      LineNumberTable var3 = this.code.getLineNumberTable();
      if (var3 != null) {
         LineNumber[] var4 = var3.getLineNumberTable();
         IntList var5 = new IntList();

         label66:
         for (LineNumber var9 : var4) {
            for (int var13 : var1) {
               int var14 = var9.getStartPC();
               if (var13 == var14) {
                  if (var5.contains(var14)) {
                     this.addMessage(
                        "LineNumberTable attribute '"
                           + this.code.getLineNumberTable()
                           + "' refers to the same code offset ('"
                           + var14
                           + "') more than once which is violating the semantics [but is sometimes produced by IBM's 'jikes' compiler]."
                     );
                  } else {
                     var5.add(var14);
                  }
                  continue label66;
               }
            }

            throw new ClassConstraintException(
               "Code attribute '"
                  + this.tostring(this.code)
                  + "' has a LineNumberTable attribute '"
                  + this.code.getLineNumberTable()
                  + "' referring to a code offset ('"
                  + var9.getStartPC()
                  + "') that does not exist."
            );
         }
      }

      Attribute[] var15 = this.code.getAttributes();

      for (Attribute var22 : var15) {
         if (var22 instanceof LocalVariableTable) {
            ((LocalVariableTable)var22)
               .forEach(
                  var3x -> {
                     int var4x = var3x.getStartPC();
                     int var5x = var3x.getLength();
                     if (!contains(var1, var4x)) {
                        throw new ClassConstraintException(
                           "Code attribute '"
                              + this.tostring(this.code)
                              + "' has a LocalVariableTable attribute '"
                              + this.code.getLocalVariableTable()
                              + "' referring to a code offset ('"
                              + var4x
                              + "') that does not exist."
                        );
                     }

                     if (!contains(var1, var4x + var5x) && var4x + var5x != var2) {
                        throw new ClassConstraintException(
                           "Code attribute '"
                              + this.tostring(this.code)
                              + "' has a LocalVariableTable attribute '"
                              + this.code.getLocalVariableTable()
                              + "' referring to a code offset start_pc+length ('"
                              + (var4x + var5x)
                              + "') that does not exist."
                        );
                     }
                  }
               );
         }
      }

      CodeException[] var17 = this.code.getExceptionTable();

      for (CodeException var24 : var17) {
         int var25 = var24.getStartPC();
         int var26 = var24.getEndPC();
         int var27 = var24.getHandlerPC();
         if (var25 >= var26) {
            throw new ClassConstraintException(
               "Code attribute '"
                  + this.tostring(this.code)
                  + "' has an exception_table entry '"
                  + var24
                  + "' that has its start_pc ('"
                  + var25
                  + "') not smaller than its end_pc ('"
                  + var26
                  + "')."
            );
         }

         if (!contains(var1, var25)) {
            throw new ClassConstraintException(
               "Code attribute '"
                  + this.tostring(this.code)
                  + "' has an exception_table entry '"
                  + var24
                  + "' that has a non-existant bytecode offset as its start_pc ('"
                  + var25
                  + "')."
            );
         }

         if (!contains(var1, var26) && var26 != var2) {
            throw new ClassConstraintException(
               "Code attribute '"
                  + this.tostring(this.code)
                  + "' has an exception_table entry '"
                  + var24
                  + "' that has a non-existant bytecode offset as its end_pc ('"
                  + var25
                  + "') [that is also not equal to code_length ('"
                  + var2
                  + "')]."
            );
         }

         if (!contains(var1, var27)) {
            throw new ClassConstraintException(
               "Code attribute '"
                  + this.tostring(this.code)
                  + "' has an exception_table entry '"
                  + var24
                  + "' that has a non-existant bytecode offset as its handler_pc ('"
                  + var27
                  + "')."
            );
         }
      }
   }

   @Override
   public VerificationResult do_verify() {
      try {
         if (this.myOwner.doPass2().equals(VerificationResult.VR_OK)) {
            JavaClass var1 = Repository.lookupClass(this.myOwner.getClassName());
            Method[] var2 = var1.getMethods();
            if (this.methodNo >= var2.length) {
               throw new InvalidMethodException("METHOD DOES NOT EXIST!");
            }

            Method var3 = var2[this.methodNo];
            this.code = var3.getCode();
            if (!var3.isAbstract() && !var3.isNative()) {
               try {
                  this.instructionList = new InstructionList(var3.getCode().getCode());
               } catch (RuntimeException var9) {
                  return new VerificationResult(2, "Bad bytecode in the code array of the Code attribute of method '" + this.tostring(var3) + "'.");
               }

               this.instructionList.setPositions(true);
               VerificationResult var4 = VerificationResult.VR_OK;

               try {
                  this.delayedPass2Checks();
               } catch (ClassConstraintException | ClassFormatException var8) {
                  return new VerificationResult(2, var8.getMessage());
               }

               try {
                  this.pass3StaticInstructionChecks();
                  this.pass3StaticInstructionOperandsChecks();
               } catch (StaticCodeConstraintException | ClassFormatException var6) {
                  var4 = new VerificationResult(2, var6.getMessage());
               } catch (ClassCastException var7) {
                  var4 = new VerificationResult(2, "Class Cast Exception: " + var7.getMessage());
               }

               return var4;
            } else {
               return VerificationResult.VR_OK;
            }
         } else {
            return VerificationResult.VR_NOTYET;
         }
      } catch (ClassNotFoundException var10) {
         throw new AssertionViolatedException("Missing class: " + var10, var10);
      }
   }

   public int getMethodNo() {
      return this.methodNo;
   }

   private void pass3StaticInstructionChecks() {
      if (this.code.getCode().length >= 65536) {
         throw new StaticCodeInstructionConstraintException(
            "Code array in code attribute '" + this.tostring(this.code) + "' too big: must be smaller than " + 65536 + "65536 bytes."
         );
      }

      for (InstructionHandle var1 = this.instructionList.getStart(); var1 != null; var1 = var1.getNext()) {
         Instruction var2 = var1.getInstruction();
         if (var2 instanceof IMPDEP1) {
            throw new StaticCodeInstructionConstraintException("IMPDEP1 must not be in the code, it is an illegal instruction for _internal_ JVM use!");
         }

         if (var2 instanceof IMPDEP2) {
            throw new StaticCodeInstructionConstraintException("IMPDEP2 must not be in the code, it is an illegal instruction for _internal_ JVM use!");
         }

         if (var2 instanceof BREAKPOINT) {
            throw new StaticCodeInstructionConstraintException("BREAKPOINT must not be in the code, it is an illegal instruction for _internal_ JVM use!");
         }
      }

      Instruction var3 = this.instructionList.getEnd().getInstruction();
      if (!(var3 instanceof ReturnInstruction) && !(var3 instanceof RET) && !(var3 instanceof GotoInstruction) && !(var3 instanceof ATHROW)) {
         throw new StaticCodeInstructionConstraintException(
            "Execution must not fall off the bottom of the code array. This constraint is enforced statically as some existing verifiers do - so it may be a false alarm if the last instruction is not reachable."
         );
      }
   }

   private void pass3StaticInstructionOperandsChecks() {
      try {
         ConstantPoolGen var1 = new ConstantPoolGen(Repository.lookupClass(this.myOwner.getClassName()).getConstantPool());
         Pass3aVerifier.InstOperandConstraintVisitor var2 = new Pass3aVerifier.InstOperandConstraintVisitor(var1);

         for (InstructionHandle var3 = this.instructionList.getStart(); var3 != null; var3 = var3.getNext()) {
            Instruction var4 = var3.getInstruction();
            if (var4 instanceof JsrInstruction) {
               InstructionHandle var5 = ((JsrInstruction)var4).getTarget();
               if (var5 == this.instructionList.getStart()) {
                  throw new StaticCodeInstructionOperandConstraintException(
                     "Due to JustIce's clear definition of subroutines, no JSR or JSR_W may have a top-level instruction (such as the very first instruction, which is targeted by instruction '"
                        + this.tostring(var3)
                        + "' as its target."
                  );
               }

               if (!(var5.getInstruction() instanceof ASTORE)) {
                  throw new StaticCodeInstructionOperandConstraintException(
                     "Due to JustIce's clear definition of subroutines, no JSR or JSR_W may target anything else than an ASTORE instruction. Instruction '"
                        + this.tostring(var3)
                        + "' targets '"
                        + this.tostring(var5)
                        + "'."
                  );
               }
            }

            var3.accept(var2);
         }
      } catch (ClassNotFoundException var6) {
         throw new AssertionViolatedException("Missing class: " + var6, var6);
      }
   }

   protected String tostring(Object var1) {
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

   private class InstOperandConstraintVisitor extends EmptyVisitor {
      private final ConstantPoolGen constantPoolGen;

      InstOperandConstraintVisitor(ConstantPoolGen var2) {
         this.constantPoolGen = var2;
      }

      private void constraintViolated(Instruction var1, String var2) {
         throw new StaticCodeInstructionOperandConstraintException("Instruction " + Pass3aVerifier.this.tostring(var1) + " constraint violated: " + var2);
      }

      private Method getMethod(JavaClass var1, InvokeInstruction var2) {
         Method[] var3 = var1.getMethods();

         for (Method var7 : var3) {
            if (var7.getName().equals(var2.getMethodName(this.constantPoolGen))
               && Type.getReturnType(var7.getSignature()).equals(var2.getReturnType(this.constantPoolGen))
               && Arrays.equals(Type.getArgumentTypes(var7.getSignature()), var2.getArgumentTypes(this.constantPoolGen))) {
               return var7;
            }
         }

         return null;
      }

      private Method getMethodRecursive(JavaClass var1, InvokeInstruction var2) throws ClassNotFoundException {
         Method var3 = this.getMethod(var1, var2);
         if (var3 != null) {
            return var3;
         }

         for (JavaClass var7 : var1.getSuperClasses()) {
            var3 = this.getMethod(var7, var2);
            if (var3 != null) {
               return var3;
            }
         }

         for (JavaClass var13 : var1.getInterfaces()) {
            var3 = this.getMethod(var13, var2);
            if (var3 != null) {
               return var3;
            }
         }

         return null;
      }

      private ObjectType getObjectType(FieldInstruction var1) {
         ReferenceType var2 = var1.getReferenceType(this.constantPoolGen);
         if (var2 instanceof ObjectType) {
            return (ObjectType)var2;
         }

         this.constraintViolated(var1, "expecting ObjectType but got " + var2);
         return null;
      }

      private void indexValid(Instruction var1, int var2) {
         if (var2 < 0 || var2 >= this.constantPoolGen.getSize()) {
            this.constraintViolated(var1, "Illegal constant pool index '" + var2 + "'.");
         }
      }

      private int maxLocals() {
         try {
            return Repository.lookupClass(Pass3aVerifier.this.myOwner.getClassName()).getMethods()[Pass3aVerifier.this.methodNo].getCode().getMaxLocals();
         } catch (ClassNotFoundException var2) {
            throw new AssertionViolatedException("Missing class: " + var2, var2);
         }
      }

      @Override
      public void visitALOAD(ALOAD var1) {
         int var2 = var1.getIndex();
         if (var2 < 0) {
            this.constraintViolated(var1, "Index '" + var2 + "' must be non-negative.");
         } else {
            int var3 = this.maxLocals() - 1;
            if (var2 > var3) {
               this.constraintViolated(var1, "Index '" + var2 + "' must not be greater than max_locals-1 '" + var3 + "'.");
            }
         }
      }

      @Override
      public void visitANEWARRAY(ANEWARRAY var1) {
         this.indexValid(var1, var1.getIndex());
         Constant var2 = this.constantPoolGen.getConstant(var1.getIndex());
         if (!(var2 instanceof ConstantClass)) {
            this.constraintViolated(var1, "Expecting a CONSTANT_Class operand, but found a '" + Pass3aVerifier.this.tostring(var2) + "'.");
         }

         Type var3 = var1.getType(this.constantPoolGen);
         if (var3 instanceof ArrayType) {
            int var4 = ((ArrayType)var3).getDimensions();
            if (var4 > 255) {
               this.constraintViolated(var1, "Not allowed to create an array with more than 255 dimensions; actual: " + var4);
            }
         }
      }

      @Override
      public void visitASTORE(ASTORE var1) {
         int var2 = var1.getIndex();
         if (var2 < 0) {
            this.constraintViolated(var1, "Index '" + var2 + "' must be non-negative.");
         } else {
            int var3 = this.maxLocals() - 1;
            if (var2 > var3) {
               this.constraintViolated(var1, "Index '" + var2 + "' must not be greater than max_locals-1 '" + var3 + "'.");
            }
         }
      }

      @Override
      public void visitCHECKCAST(CHECKCAST var1) {
         this.indexValid(var1, var1.getIndex());
         Constant var2 = this.constantPoolGen.getConstant(var1.getIndex());
         if (!(var2 instanceof ConstantClass)) {
            this.constraintViolated(var1, "Expecting a CONSTANT_Class operand, but found a '" + Pass3aVerifier.this.tostring(var2) + "'.");
         }
      }

      @Override
      public void visitDLOAD(DLOAD var1) {
         int var2 = var1.getIndex();
         if (var2 < 0) {
            this.constraintViolated(
               var1,
               "Index '"
                  + var2
                  + "' must be non-negative. [Constraint by JustIce as an analogon to the single-slot xLOAD/xSTORE instructions; may not happen anyway.]"
            );
         } else {
            int var3 = this.maxLocals() - 2;
            if (var2 > var3) {
               this.constraintViolated(var1, "Index '" + var2 + "' must not be greater than max_locals-2 '" + var3 + "'.");
            }
         }
      }

      @Override
      public void visitDSTORE(DSTORE var1) {
         int var2 = var1.getIndex();
         if (var2 < 0) {
            this.constraintViolated(
               var1,
               "Index '"
                  + var2
                  + "' must be non-negative. [Constraint by JustIce as an analogon to the single-slot xLOAD/xSTORE instructions; may not happen anyway.]"
            );
         } else {
            int var3 = this.maxLocals() - 2;
            if (var2 > var3) {
               this.constraintViolated(var1, "Index '" + var2 + "' must not be greater than max_locals-2 '" + var3 + "'.");
            }
         }
      }

      @Override
      public void visitFieldInstruction(FieldInstruction var1) {
         try {
            this.indexValid(var1, var1.getIndex());
            Constant var2 = this.constantPoolGen.getConstant(var1.getIndex());
            if (!(var2 instanceof ConstantFieldref)) {
               this.constraintViolated(var1, "Indexing a constant that's not a CONSTANT_Fieldref but a '" + Pass3aVerifier.this.tostring(var2) + "'.");
            }

            String var3 = var1.getFieldName(this.constantPoolGen);
            JavaClass var4 = Repository.lookupClass(this.getObjectType(var1).getClassName());
            Field[] var5 = var4.getFields();
            Field var6 = null;

            for (Field var10 : var5) {
               if (var10.getName().equals(var3)) {
                  Type var11 = Type.getType(var10.getSignature());
                  Type var12 = var1.getType(this.constantPoolGen);
                  if (var11.equals(var12)) {
                     var6 = var10;
                     break;
                  }
               }
            }

            if (var6 == null) {
               JavaClass[] var20 = var4.getSuperClasses();

               label48:
               for (JavaClass var24 : var20) {
                  var5 = var24.getFields();

                  for (Field var15 : var5) {
                     if (var15.getName().equals(var3)) {
                        Type var16 = Type.getType(var15.getSignature());
                        Type var17 = var1.getType(this.constantPoolGen);
                        if (var16.equals(var17)) {
                           var6 = var15;
                           if ((var6.getAccessFlags() & 5) == 0) {
                              var6 = null;
                           }
                           break label48;
                        }
                     }
                  }
               }

               if (var6 == null) {
                  this.constraintViolated(var1, "Referenced field '" + var3 + "' does not exist in class '" + var4.getClassName() + "'.");
               }
            } else {
               Type.getType(var6.getSignature());
               var1.getType(this.constantPoolGen);
            }
         } catch (ClassNotFoundException var18) {
            throw new AssertionViolatedException("Missing class: " + var18, var18);
         }
      }

      @Override
      public void visitFLOAD(FLOAD var1) {
         int var2 = var1.getIndex();
         if (var2 < 0) {
            this.constraintViolated(var1, "Index '" + var2 + "' must be non-negative.");
         } else {
            int var3 = this.maxLocals() - 1;
            if (var2 > var3) {
               this.constraintViolated(var1, "Index '" + var2 + "' must not be greater than max_locals-1 '" + var3 + "'.");
            }
         }
      }

      @Override
      public void visitFSTORE(FSTORE var1) {
         int var2 = var1.getIndex();
         if (var2 < 0) {
            this.constraintViolated(var1, "Index '" + var2 + "' must be non-negative.");
         } else {
            int var3 = this.maxLocals() - 1;
            if (var2 > var3) {
               this.constraintViolated(var1, "Index '" + var2 + "' must not be greater than max_locals-1 '" + var3 + "'.");
            }
         }
      }

      @Override
      public void visitGETSTATIC(GETSTATIC var1) {
         try {
            String var2 = var1.getFieldName(this.constantPoolGen);
            JavaClass var3 = Repository.lookupClass(this.getObjectType(var1).getClassName());
            Field[] var4 = var3.getFields();
            Field var5 = null;

            for (Field var9 : var4) {
               if (var9.getName().equals(var2)) {
                  var5 = var9;
                  break;
               }
            }

            if (var5 == null) {
               throw new AssertionViolatedException("Field '" + var2 + "' not found in " + var3.getClassName());
            }

            if (!var5.isStatic()) {
               this.constraintViolated(var1, "Referenced field '" + var5 + "' is not static which it should be.");
            }
         } catch (ClassNotFoundException var10) {
            throw new AssertionViolatedException("Missing class: " + var10, var10);
         }
      }

      @Override
      public void visitIINC(IINC var1) {
         int var2 = var1.getIndex();
         if (var2 < 0) {
            this.constraintViolated(var1, "Index '" + var2 + "' must be non-negative.");
         } else {
            int var3 = this.maxLocals() - 1;
            if (var2 > var3) {
               this.constraintViolated(var1, "Index '" + var2 + "' must not be greater than max_locals-1 '" + var3 + "'.");
            }
         }
      }

      @Override
      public void visitILOAD(ILOAD var1) {
         int var2 = var1.getIndex();
         if (var2 < 0) {
            this.constraintViolated(var1, "Index '" + var2 + "' must be non-negative.");
         } else {
            int var3 = this.maxLocals() - 1;
            if (var2 > var3) {
               this.constraintViolated(var1, "Index '" + var2 + "' must not be greater than max_locals-1 '" + var3 + "'.");
            }
         }
      }

      @Override
      public void visitINSTANCEOF(INSTANCEOF var1) {
         this.indexValid(var1, var1.getIndex());
         Constant var2 = this.constantPoolGen.getConstant(var1.getIndex());
         if (!(var2 instanceof ConstantClass)) {
            this.constraintViolated(var1, "Expecting a CONSTANT_Class operand, but found a '" + Pass3aVerifier.this.tostring(var2) + "'.");
         }
      }

      @Override
      public void visitINVOKEDYNAMIC(INVOKEDYNAMIC var1) {
         throw new UnsupportedOperationException("INVOKEDYNAMIC instruction is not supported at this time");
      }

      @Override
      public void visitInvokeInstruction(InvokeInstruction var1) {
         this.indexValid(var1, var1.getIndex());
         if (!(var1 instanceof INVOKEVIRTUAL) && !(var1 instanceof INVOKESPECIAL) && !(var1 instanceof INVOKESTATIC)) {
            Constant var10 = this.constantPoolGen.getConstant(var1.getIndex());
            if (!(var10 instanceof ConstantInterfaceMethodref)) {
               this.constraintViolated(
                  var1, "Indexing a constant that's not a CONSTANT_InterfaceMethodref but a '" + Pass3aVerifier.this.tostring(var10) + "'."
               );
            }

            ConstantNameAndType var13 = (ConstantNameAndType)this.constantPoolGen.getConstant(((ConstantInterfaceMethodref)var10).getNameAndTypeIndex());
            String var16 = ((ConstantUtf8)this.constantPoolGen.getConstant(var13.getNameIndex())).getBytes();
            if (var16.equals("<init>")) {
               this.constraintViolated(var1, "Method to invoke must not be '<init>'.");
            }

            if (var16.equals("<clinit>")) {
               this.constraintViolated(var1, "Method to invoke must not be '<clinit>'.");
            }
         } else {
            Constant var2 = this.constantPoolGen.getConstant(var1.getIndex());
            if (!(var2 instanceof ConstantMethodref)) {
               this.constraintViolated(var1, "Indexing a constant that's not a CONSTANT_Methodref but a '" + Pass3aVerifier.this.tostring(var2) + "'.");
            } else {
               ConstantNameAndType var3 = (ConstantNameAndType)this.constantPoolGen.getConstant(((ConstantMethodref)var2).getNameAndTypeIndex());
               ConstantUtf8 var4 = (ConstantUtf8)this.constantPoolGen.getConstant(var3.getNameIndex());
               if (var4.getBytes().equals("<init>") && !(var1 instanceof INVOKESPECIAL)) {
                  this.constraintViolated(var1, "Only INVOKESPECIAL is allowed to invoke instance initialization methods.");
               }

               if (!var4.getBytes().equals("<init>") && var4.getBytes().startsWith("<")) {
                  this.constraintViolated(
                     var1,
                     "No method with a name beginning with '<' other than the instance initialization methods may be called by the method invocation instructions."
                  );
               }
            }
         }

         Type var11 = var1.getReturnType(this.constantPoolGen);
         if (var11 instanceof ArrayType) {
            var11 = ((ArrayType)var11).getBasicType();
         }

         if (var11 instanceof ObjectType) {
            Verifier var14 = VerifierFactory.getVerifier(((ObjectType)var11).getClassName());
            VerificationResult var17 = var14.doPass2();
            if (var17.getStatus() != 1) {
               this.constraintViolated(var1, "Return type class/interface could not be verified successfully: '" + var17.getMessage() + "'.");
            }
         }

         Type[] var15 = var1.getArgumentTypes(this.constantPoolGen);

         for (Type var7 : var15) {
            var11 = var7;
            if (var11 instanceof ArrayType) {
               var11 = ((ArrayType)var11).getBasicType();
            }

            if (var11 instanceof ObjectType) {
               Verifier var8 = VerifierFactory.getVerifier(((ObjectType)var11).getClassName());
               VerificationResult var9 = var8.doPass2();
               if (var9.getStatus() != 1) {
                  this.constraintViolated(var1, "Argument type class/interface could not be verified successfully: '" + var9.getMessage() + "'.");
               }
            }
         }
      }

      @Override
      public void visitINVOKEINTERFACE(INVOKEINTERFACE var1) {
         try {
            String var2 = var1.getClassName(this.constantPoolGen);
            JavaClass var3 = Repository.lookupClass(var2);
            Method var4 = this.getMethodRecursive(var3, var1);
            if (var4 == null) {
               this.constraintViolated(
                  var1,
                  "Referenced method '"
                     + var1.getMethodName(this.constantPoolGen)
                     + "' with expected signature '"
                     + var1.getSignature(this.constantPoolGen)
                     + "' not found in class '"
                     + var3.getClassName()
                     + "'."
               );
            }

            if (var3.isClass()) {
               this.constraintViolated(var1, "Referenced class '" + var3.getClassName() + "' is a class, but not an interface as expected.");
            }
         } catch (ClassNotFoundException var5) {
            throw new AssertionViolatedException("Missing class: " + var5, var5);
         }
      }

      @Override
      public void visitINVOKESPECIAL(INVOKESPECIAL var1) {
         try {
            String var2 = var1.getClassName(this.constantPoolGen);
            JavaClass var3 = Repository.lookupClass(var2);
            Method var4 = this.getMethodRecursive(var3, var1);
            if (var4 == null) {
               this.constraintViolated(
                  var1,
                  "Referenced method '"
                     + var1.getMethodName(this.constantPoolGen)
                     + "' with expected signature '"
                     + var1.getSignature(this.constantPoolGen)
                     + "' not found in class '"
                     + var3.getClassName()
                     + "'."
               );
            }

            JavaClass var5 = Repository.lookupClass(Pass3aVerifier.this.myOwner.getClassName());
            if (var5.isSuper() && Repository.instanceOf(var5, var3) && !var5.equals(var3) && !var1.getMethodName(this.constantPoolGen).equals("<init>")) {
               int var6 = -1;
               Method var7 = null;

               while (var6 != 0) {
                  var6 = var5.getSuperclassNameIndex();
                  var5 = Repository.lookupClass(var5.getSuperclassName());
                  Method[] var8 = var5.getMethods();

                  for (Method var12 : var8) {
                     if (var12.getName().equals(var1.getMethodName(this.constantPoolGen))
                        && Type.getReturnType(var12.getSignature()).equals(var1.getReturnType(this.constantPoolGen))
                        && Arrays.equals(Type.getArgumentTypes(var12.getSignature()), var1.getArgumentTypes(this.constantPoolGen))) {
                        var7 = var12;
                        break;
                     }
                  }

                  if (var7 != null) {
                     break;
                  }
               }

               if (var7 == null) {
                  this.constraintViolated(
                     var1,
                     "ACC_SUPER special lookup procedure not successful: method '"
                        + var1.getMethodName(this.constantPoolGen)
                        + "' with proper signature not declared in superclass hierarchy."
                  );
               }
            }
         } catch (ClassNotFoundException var13) {
            throw new AssertionViolatedException("Missing class: " + var13, var13);
         }
      }

      @Override
      public void visitINVOKESTATIC(INVOKESTATIC var1) {
         try {
            String var2 = var1.getClassName(this.constantPoolGen);
            JavaClass var3 = Repository.lookupClass(var2);
            Method var4 = this.getMethodRecursive(var3, var1);
            if (var4 == null) {
               this.constraintViolated(
                  var1,
                  "Referenced method '"
                     + var1.getMethodName(this.constantPoolGen)
                     + "' with expected signature '"
                     + var1.getSignature(this.constantPoolGen)
                     + "' not found in class '"
                     + var3.getClassName()
                     + "'."
               );
            } else if (!var4.isStatic()) {
               this.constraintViolated(var1, "Referenced method '" + var1.getMethodName(this.constantPoolGen) + "' has ACC_STATIC unset.");
            }
         } catch (ClassNotFoundException var5) {
            throw new AssertionViolatedException("Missing class: " + var5, var5);
         }
      }

      @Override
      public void visitINVOKEVIRTUAL(INVOKEVIRTUAL var1) {
         try {
            String var2 = var1.getClassName(this.constantPoolGen);
            JavaClass var3 = Repository.lookupClass(var2);
            Method var4 = this.getMethodRecursive(var3, var1);
            if (var4 == null) {
               this.constraintViolated(
                  var1,
                  "Referenced method '"
                     + var1.getMethodName(this.constantPoolGen)
                     + "' with expected signature '"
                     + var1.getSignature(this.constantPoolGen)
                     + "' not found in class '"
                     + var3.getClassName()
                     + "'."
               );
            }

            if (!var3.isClass()) {
               this.constraintViolated(var1, "Referenced class '" + var3.getClassName() + "' is an interface, but not a class as expected.");
            }
         } catch (ClassNotFoundException var5) {
            Pass3aVerifier.this.addMessage("Unable to verify INVOKEVITUAL as cannot load target class: " + var5.getCause());
         }
      }

      @Override
      public void visitISTORE(ISTORE var1) {
         int var2 = var1.getIndex();
         if (var2 < 0) {
            this.constraintViolated(var1, "Index '" + var2 + "' must be non-negative.");
         } else {
            int var3 = this.maxLocals() - 1;
            if (var2 > var3) {
               this.constraintViolated(var1, "Index '" + var2 + "' must not be greater than max_locals-1 '" + var3 + "'.");
            }
         }
      }

      @Override
      public void visitLDC(LDC var1) {
         this.indexValid(var1, var1.getIndex());
         Constant var2 = this.constantPoolGen.getConstant(var1.getIndex());
         if (var2 instanceof ConstantClass) {
            Pass3aVerifier.this.addMessage(
               "Operand of LDC or LDC_W is CONSTANT_Class '" + Pass3aVerifier.this.tostring(var2) + "' - this is only supported in JDK 1.5 and higher."
            );
         } else if (!(var2 instanceof ConstantInteger) && !(var2 instanceof ConstantFloat) && !(var2 instanceof ConstantString)) {
            this.constraintViolated(
               var1,
               "Operand of LDC or LDC_W must be one of CONSTANT_Integer, CONSTANT_Float or CONSTANT_String, but is '"
                  + Pass3aVerifier.this.tostring(var2)
                  + "'."
            );
         }
      }

      @Override
      public void visitLDC2_W(LDC2_W var1) {
         this.indexValid(var1, var1.getIndex());
         Constant var2 = this.constantPoolGen.getConstant(var1.getIndex());
         if (!(var2 instanceof ConstantLong) && !(var2 instanceof ConstantDouble)) {
            this.constraintViolated(var1, "Operand of LDC2_W must be CONSTANT_Long or CONSTANT_Double, but is '" + Pass3aVerifier.this.tostring(var2) + "'.");
         }

         try {
            this.indexValid(var1, var1.getIndex() + 1);
         } catch (StaticCodeInstructionOperandConstraintException var4) {
            throw new AssertionViolatedException("Does not BCEL handle that? LDC2_W operand has a problem.", var4);
         }
      }

      @Override
      public void visitLLOAD(LLOAD var1) {
         int var2 = var1.getIndex();
         if (var2 < 0) {
            this.constraintViolated(
               var1,
               "Index '"
                  + var2
                  + "' must be non-negative. [Constraint by JustIce as an analogon to the single-slot xLOAD/xSTORE instructions; may not happen anyway.]"
            );
         } else {
            int var3 = this.maxLocals() - 2;
            if (var2 > var3) {
               this.constraintViolated(var1, "Index '" + var2 + "' must not be greater than max_locals-2 '" + var3 + "'.");
            }
         }
      }

      @Override
      public void visitLoadClass(LoadClass var1) {
         ObjectType var2 = var1.getLoadClassType(this.constantPoolGen);
         if (var2 != null) {
            Verifier var3 = VerifierFactory.getVerifier(var2.getClassName());
            VerificationResult var4 = var3.doPass1();
            if (var4.getStatus() != 1) {
               this.constraintViolated(
                  (Instruction)var1,
                  "Class '" + var1.getLoadClassType(this.constantPoolGen).getClassName() + "' is referenced, but cannot be loaded: '" + var4 + "'."
               );
            }
         }
      }

      @Override
      public void visitLOOKUPSWITCH(LOOKUPSWITCH var1) {
         int[] var2 = var1.getMatchs();
         int var3 = Integer.MIN_VALUE;

         for (int var4 = 0; var4 < var2.length; var4++) {
            if (var2[var4] == var3 && var4 != 0) {
               this.constraintViolated(var1, "Match '" + var2[var4] + "' occurs more than once.");
            }

            if (var2[var4] < var3) {
               this.constraintViolated(var1, "Lookup table must be sorted but isn't.");
            } else {
               var3 = var2[var4];
            }
         }
      }

      @Override
      public void visitLSTORE(LSTORE var1) {
         int var2 = var1.getIndex();
         if (var2 < 0) {
            this.constraintViolated(
               var1,
               "Index '"
                  + var2
                  + "' must be non-negative. [Constraint by JustIce as an analogon to the single-slot xLOAD/xSTORE instructions; may not happen anyway.]"
            );
         } else {
            int var3 = this.maxLocals() - 2;
            if (var2 > var3) {
               this.constraintViolated(var1, "Index '" + var2 + "' must not be greater than max_locals-2 '" + var3 + "'.");
            }
         }
      }

      @Override
      public void visitMULTIANEWARRAY(MULTIANEWARRAY var1) {
         this.indexValid(var1, var1.getIndex());
         Constant var2 = this.constantPoolGen.getConstant(var1.getIndex());
         if (!(var2 instanceof ConstantClass)) {
            this.constraintViolated(var1, "Expecting a CONSTANT_Class operand, but found a '" + Pass3aVerifier.this.tostring(var2) + "'.");
         }

         short var3 = var1.getDimensions();
         if (var3 < 1) {
            this.constraintViolated(var1, "Number of dimensions to create must be greater than zero.");
         }

         Type var4 = var1.getType(this.constantPoolGen);
         if (var4 instanceof ArrayType) {
            int var5 = ((ArrayType)var4).getDimensions();
            if (var5 < var3) {
               this.constraintViolated(
                  var1, "Not allowed to create array with more dimensions ('" + var3 + "') than the one referenced by the CONSTANT_Class '" + var4 + "'."
               );
            }
         } else {
            this.constraintViolated(
               var1,
               "Expecting a CONSTANT_Class referencing an array type. [Constraint not found in The Java Virtual Machine Specification, Second Edition, 4.8.1]"
            );
         }
      }

      @Override
      public void visitNEW(NEW var1) {
         this.indexValid(var1, var1.getIndex());
         Constant var2 = this.constantPoolGen.getConstant(var1.getIndex());
         if (!(var2 instanceof ConstantClass)) {
            this.constraintViolated(var1, "Expecting a CONSTANT_Class operand, but found a '" + Pass3aVerifier.this.tostring(var2) + "'.");
         } else {
            ConstantUtf8 var3 = (ConstantUtf8)this.constantPoolGen.getConstant(((ConstantClass)var2).getNameIndex());
            Type var4 = Type.getType("L" + var3.getBytes() + ";");
            if (var4 instanceof ArrayType) {
               this.constraintViolated(var1, "NEW must not be used to create an array.");
            }
         }
      }

      @Override
      public void visitNEWARRAY(NEWARRAY var1) {
         byte var2 = var1.getTypecode();
         if (var2 != 4 && var2 != 5 && var2 != 6 && var2 != 7 && var2 != 8 && var2 != 9 && var2 != 10 && var2 != 11) {
            this.constraintViolated(var1, "Illegal type code '" + Pass3aVerifier.this.tostring(var2) + "' for 'atype' operand.");
         }
      }

      @Override
      public void visitPUTSTATIC(PUTSTATIC var1) {
         try {
            String var2 = var1.getFieldName(this.constantPoolGen);
            JavaClass var3 = Repository.lookupClass(this.getObjectType(var1).getClassName());
            Field[] var4 = var3.getFields();
            Field var5 = null;

            for (Field var9 : var4) {
               if (var9.getName().equals(var2)) {
                  var5 = var9;
                  break;
               }
            }

            if (var5 == null) {
               throw new AssertionViolatedException("Field '" + var2 + "' not found in " + var3.getClassName());
            }

            if (var5.isFinal() && !Pass3aVerifier.this.myOwner.getClassName().equals(this.getObjectType(var1).getClassName())) {
               this.constraintViolated(
                  var1,
                  "Referenced field '"
                     + var5
                     + "' is final and must therefore be declared in the current class '"
                     + Pass3aVerifier.this.myOwner.getClassName()
                     + "' which is not the case: it is declared in '"
                     + var1.getReferenceType(this.constantPoolGen)
                     + "'."
               );
            }

            if (!var5.isStatic()) {
               this.constraintViolated(var1, "Referenced field '" + var5 + "' is not static which it should be.");
            }

            String var11 = Repository.lookupClass(Pass3aVerifier.this.myOwner.getClassName()).getMethods()[Pass3aVerifier.this.methodNo].getName();
            if (!var3.isClass() && !var11.equals("<clinit>")) {
               this.constraintViolated(var1, "Interface field '" + var5 + "' must be set in a '" + "<clinit>" + "' method.");
            }
         } catch (ClassNotFoundException var10) {
            throw new AssertionViolatedException("Missing class: " + var10, var10);
         }
      }

      @Override
      public void visitRET(RET var1) {
         int var2 = var1.getIndex();
         if (var2 < 0) {
            this.constraintViolated(var1, "Index '" + var2 + "' must be non-negative.");
         } else {
            int var3 = this.maxLocals() - 1;
            if (var2 > var3) {
               this.constraintViolated(var1, "Index '" + var2 + "' must not be greater than max_locals-1 '" + var3 + "'.");
            }
         }
      }

      @Override
      public void visitTABLESWITCH(TABLESWITCH var1) {
      }
   }
}
