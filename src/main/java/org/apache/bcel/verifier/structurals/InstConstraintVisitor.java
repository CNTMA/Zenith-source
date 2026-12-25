package org.apache.bcel.verifier.structurals;

import org.apache.bcel.Repository;
import org.apache.bcel.classfile.Constant;
import org.apache.bcel.classfile.ConstantClass;
import org.apache.bcel.classfile.ConstantDouble;
import org.apache.bcel.classfile.ConstantFieldref;
import org.apache.bcel.classfile.ConstantFloat;
import org.apache.bcel.classfile.ConstantInteger;
import org.apache.bcel.classfile.ConstantLong;
import org.apache.bcel.classfile.ConstantString;
import org.apache.bcel.classfile.Field;
import org.apache.bcel.classfile.JavaClass;
import org.apache.bcel.generic.AALOAD;
import org.apache.bcel.generic.AASTORE;
import org.apache.bcel.generic.ACONST_NULL;
import org.apache.bcel.generic.ALOAD;
import org.apache.bcel.generic.ANEWARRAY;
import org.apache.bcel.generic.ARETURN;
import org.apache.bcel.generic.ARRAYLENGTH;
import org.apache.bcel.generic.ASTORE;
import org.apache.bcel.generic.ATHROW;
import org.apache.bcel.generic.ArrayType;
import org.apache.bcel.generic.BALOAD;
import org.apache.bcel.generic.BASTORE;
import org.apache.bcel.generic.BIPUSH;
import org.apache.bcel.generic.BREAKPOINT;
import org.apache.bcel.generic.CALOAD;
import org.apache.bcel.generic.CASTORE;
import org.apache.bcel.generic.CHECKCAST;
import org.apache.bcel.generic.CPInstruction;
import org.apache.bcel.generic.ConstantPoolGen;
import org.apache.bcel.generic.D2F;
import org.apache.bcel.generic.D2I;
import org.apache.bcel.generic.D2L;
import org.apache.bcel.generic.DADD;
import org.apache.bcel.generic.DALOAD;
import org.apache.bcel.generic.DASTORE;
import org.apache.bcel.generic.DCMPG;
import org.apache.bcel.generic.DCMPL;
import org.apache.bcel.generic.DCONST;
import org.apache.bcel.generic.DDIV;
import org.apache.bcel.generic.DLOAD;
import org.apache.bcel.generic.DMUL;
import org.apache.bcel.generic.DNEG;
import org.apache.bcel.generic.DREM;
import org.apache.bcel.generic.DRETURN;
import org.apache.bcel.generic.DSTORE;
import org.apache.bcel.generic.DSUB;
import org.apache.bcel.generic.DUP;
import org.apache.bcel.generic.DUP2;
import org.apache.bcel.generic.DUP2_X1;
import org.apache.bcel.generic.DUP2_X2;
import org.apache.bcel.generic.DUP_X1;
import org.apache.bcel.generic.DUP_X2;
import org.apache.bcel.generic.EmptyVisitor;
import org.apache.bcel.generic.F2D;
import org.apache.bcel.generic.F2I;
import org.apache.bcel.generic.F2L;
import org.apache.bcel.generic.FADD;
import org.apache.bcel.generic.FALOAD;
import org.apache.bcel.generic.FASTORE;
import org.apache.bcel.generic.FCMPG;
import org.apache.bcel.generic.FCMPL;
import org.apache.bcel.generic.FCONST;
import org.apache.bcel.generic.FDIV;
import org.apache.bcel.generic.FLOAD;
import org.apache.bcel.generic.FMUL;
import org.apache.bcel.generic.FNEG;
import org.apache.bcel.generic.FREM;
import org.apache.bcel.generic.FRETURN;
import org.apache.bcel.generic.FSTORE;
import org.apache.bcel.generic.FSUB;
import org.apache.bcel.generic.FieldInstruction;
import org.apache.bcel.generic.GETFIELD;
import org.apache.bcel.generic.GETSTATIC;
import org.apache.bcel.generic.GOTO;
import org.apache.bcel.generic.GOTO_W;
import org.apache.bcel.generic.I2B;
import org.apache.bcel.generic.I2C;
import org.apache.bcel.generic.I2D;
import org.apache.bcel.generic.I2F;
import org.apache.bcel.generic.I2L;
import org.apache.bcel.generic.I2S;
import org.apache.bcel.generic.IADD;
import org.apache.bcel.generic.IALOAD;
import org.apache.bcel.generic.IAND;
import org.apache.bcel.generic.IASTORE;
import org.apache.bcel.generic.ICONST;
import org.apache.bcel.generic.IDIV;
import org.apache.bcel.generic.IFEQ;
import org.apache.bcel.generic.IFGE;
import org.apache.bcel.generic.IFGT;
import org.apache.bcel.generic.IFLE;
import org.apache.bcel.generic.IFLT;
import org.apache.bcel.generic.IFNE;
import org.apache.bcel.generic.IFNONNULL;
import org.apache.bcel.generic.IFNULL;
import org.apache.bcel.generic.IF_ACMPEQ;
import org.apache.bcel.generic.IF_ACMPNE;
import org.apache.bcel.generic.IF_ICMPEQ;
import org.apache.bcel.generic.IF_ICMPGE;
import org.apache.bcel.generic.IF_ICMPGT;
import org.apache.bcel.generic.IF_ICMPLE;
import org.apache.bcel.generic.IF_ICMPLT;
import org.apache.bcel.generic.IF_ICMPNE;
import org.apache.bcel.generic.IINC;
import org.apache.bcel.generic.ILOAD;
import org.apache.bcel.generic.IMPDEP1;
import org.apache.bcel.generic.IMPDEP2;
import org.apache.bcel.generic.IMUL;
import org.apache.bcel.generic.INEG;
import org.apache.bcel.generic.INSTANCEOF;
import org.apache.bcel.generic.INVOKEDYNAMIC;
import org.apache.bcel.generic.INVOKEINTERFACE;
import org.apache.bcel.generic.INVOKESPECIAL;
import org.apache.bcel.generic.INVOKESTATIC;
import org.apache.bcel.generic.INVOKEVIRTUAL;
import org.apache.bcel.generic.IOR;
import org.apache.bcel.generic.IREM;
import org.apache.bcel.generic.IRETURN;
import org.apache.bcel.generic.ISHL;
import org.apache.bcel.generic.ISHR;
import org.apache.bcel.generic.ISTORE;
import org.apache.bcel.generic.ISUB;
import org.apache.bcel.generic.IUSHR;
import org.apache.bcel.generic.IXOR;
import org.apache.bcel.generic.Instruction;
import org.apache.bcel.generic.InvokeInstruction;
import org.apache.bcel.generic.JSR;
import org.apache.bcel.generic.JSR_W;
import org.apache.bcel.generic.L2D;
import org.apache.bcel.generic.L2F;
import org.apache.bcel.generic.L2I;
import org.apache.bcel.generic.LADD;
import org.apache.bcel.generic.LALOAD;
import org.apache.bcel.generic.LAND;
import org.apache.bcel.generic.LASTORE;
import org.apache.bcel.generic.LCMP;
import org.apache.bcel.generic.LCONST;
import org.apache.bcel.generic.LDC;
import org.apache.bcel.generic.LDC2_W;
import org.apache.bcel.generic.LDC_W;
import org.apache.bcel.generic.LDIV;
import org.apache.bcel.generic.LLOAD;
import org.apache.bcel.generic.LMUL;
import org.apache.bcel.generic.LNEG;
import org.apache.bcel.generic.LOOKUPSWITCH;
import org.apache.bcel.generic.LOR;
import org.apache.bcel.generic.LREM;
import org.apache.bcel.generic.LRETURN;
import org.apache.bcel.generic.LSHL;
import org.apache.bcel.generic.LSHR;
import org.apache.bcel.generic.LSTORE;
import org.apache.bcel.generic.LSUB;
import org.apache.bcel.generic.LUSHR;
import org.apache.bcel.generic.LXOR;
import org.apache.bcel.generic.LoadClass;
import org.apache.bcel.generic.LoadInstruction;
import org.apache.bcel.generic.LocalVariableInstruction;
import org.apache.bcel.generic.MONITORENTER;
import org.apache.bcel.generic.MONITOREXIT;
import org.apache.bcel.generic.MULTIANEWARRAY;
import org.apache.bcel.generic.MethodGen;
import org.apache.bcel.generic.NEW;
import org.apache.bcel.generic.NEWARRAY;
import org.apache.bcel.generic.NOP;
import org.apache.bcel.generic.ObjectType;
import org.apache.bcel.generic.POP;
import org.apache.bcel.generic.POP2;
import org.apache.bcel.generic.PUTFIELD;
import org.apache.bcel.generic.PUTSTATIC;
import org.apache.bcel.generic.RET;
import org.apache.bcel.generic.RETURN;
import org.apache.bcel.generic.ReferenceType;
import org.apache.bcel.generic.ReturnInstruction;
import org.apache.bcel.generic.ReturnaddressType;
import org.apache.bcel.generic.SALOAD;
import org.apache.bcel.generic.SASTORE;
import org.apache.bcel.generic.SIPUSH;
import org.apache.bcel.generic.SWAP;
import org.apache.bcel.generic.StackConsumer;
import org.apache.bcel.generic.StackInstruction;
import org.apache.bcel.generic.StackProducer;
import org.apache.bcel.generic.StoreInstruction;
import org.apache.bcel.generic.TABLESWITCH;
import org.apache.bcel.generic.Type;
import org.apache.bcel.verifier.VerificationResult;
import org.apache.bcel.verifier.Verifier;
import org.apache.bcel.verifier.VerifierFactory;
import org.apache.bcel.verifier.exc.AssertionViolatedException;
import org.apache.bcel.verifier.exc.StructuralCodeConstraintException;

public class InstConstraintVisitor extends EmptyVisitor {
   private static final ObjectType GENERIC_ARRAY = ObjectType.getInstance(GenericArray.class.getName());
   private Frame frame;
   private ConstantPoolGen cpg;
   private MethodGen mg;

   private void _visitStackAccessor(Instruction var1) {
      int var2 = var1.consumeStack(this.cpg);
      if (var2 > this.stack().slotsUsed()) {
         this.constraintViolated(
            var1, "Cannot consume " + var2 + " stack slots: only " + this.stack().slotsUsed() + " slot(s) left on stack!\nStack:\n" + this.stack()
         );
      }

      int var3 = var1.produceStack(this.cpg) - var1.consumeStack(this.cpg);
      if (var3 + this.stack().slotsUsed() > this.stack().maxStack()) {
         this.constraintViolated(
            var1,
            "Cannot produce "
               + var3
               + " stack slots: only "
               + (this.stack().maxStack() - this.stack().slotsUsed())
               + " free stack slot(s) left.\nStack:\n"
               + this.stack()
         );
      }
   }

   private boolean arrayrefOfArrayType(Instruction var1, Type var2) {
      if (!(var2 instanceof ArrayType) && !var2.equals(Type.NULL)) {
         this.constraintViolated(var1, "The 'arrayref' does not refer to an array but is of type " + var2 + ".");
      }

      return var2 instanceof ArrayType;
   }

   private void constraintViolated(Instruction var1, String var2) {
      String var3 = var1.getClass().getName();
      throw new StructuralCodeConstraintException("Instruction " + var3.substring(var3.lastIndexOf(46) + 1) + " constraint violated: " + var2);
   }

   private ObjectType getObjectType(FieldInstruction var1) {
      ReferenceType var2 = var1.getReferenceType(this.cpg);
      if (var2 instanceof ObjectType) {
         return (ObjectType)var2;
      }

      this.constraintViolated(var1, "expecting ObjectType but got " + var2);
      return null;
   }

   private void indexOfInt(Instruction var1, Type var2) {
      if (!var2.equals(Type.INT)) {
         this.constraintViolated(var1, "The 'index' is not of type int but of type " + var2 + ".");
      }
   }

   private LocalVariables locals() {
      return this.frame.getLocals();
   }

   private void referenceTypeIsInitialized(Instruction var1, ReferenceType var2) {
      if (var2 instanceof UninitializedObjectType) {
         this.constraintViolated(var1, "Working on an uninitialized object '" + var2 + "'.");
      }
   }

   public void setConstantPoolGen(ConstantPoolGen var1) {
      this.cpg = var1;
   }

   public void setFrame(Frame var1) {
      this.frame = var1;
   }

   public void setMethodGen(MethodGen var1) {
      this.mg = var1;
   }

   private OperandStack stack() {
      return this.frame.getStack();
   }

   private void valueOfInt(Instruction var1, Type var2) {
      if (!var2.equals(Type.INT)) {
         this.constraintViolated(var1, "The 'value' is not of type int but of type " + var2 + ".");
      }
   }

   @Override
   public void visitAALOAD(AALOAD var1) {
      Type var2 = this.stack().peek(1);
      Type var3 = this.stack().peek(0);
      this.indexOfInt(var1, var3);
      if (this.arrayrefOfArrayType(var1, var2) && !(((ArrayType)var2).getElementType() instanceof ReferenceType)) {
         this.constraintViolated(
            var1, "The 'arrayref' does not refer to an array with elements of a ReferenceType but to an array of " + ((ArrayType)var2).getElementType() + "."
         );
      }
   }

   @Override
   public void visitAASTORE(AASTORE var1) {
      Type var2 = this.stack().peek(2);
      Type var3 = this.stack().peek(1);
      Type var4 = this.stack().peek(0);
      this.indexOfInt(var1, var3);
      if (!(var4 instanceof ReferenceType)) {
         this.constraintViolated(var1, "The 'value' is not of a ReferenceType but of type " + var4 + ".");
      }

      if (this.arrayrefOfArrayType(var1, var2) && !(((ArrayType)var2).getElementType() instanceof ReferenceType)) {
         this.constraintViolated(
            var1, "The 'arrayref' does not refer to an array with elements of a ReferenceType but to an array of " + ((ArrayType)var2).getElementType() + "."
         );
      }
   }

   @Override
   public void visitACONST_NULL(ACONST_NULL var1) {
   }

   @Override
   public void visitALOAD(ALOAD var1) {
   }

   @Override
   public void visitANEWARRAY(ANEWARRAY var1) {
      if (!this.stack().peek().equals(Type.INT)) {
         this.constraintViolated(var1, "The 'count' at the stack top is not of type '" + Type.INT + "' but of type '" + this.stack().peek() + "'.");
      }
   }

   @Override
   public void visitARETURN(ARETURN var1) {
      if (!(this.stack().peek() instanceof ReferenceType)) {
         this.constraintViolated(var1, "The 'objectref' at the stack top is not of a ReferenceType but of type '" + this.stack().peek() + "'.");
      }

      ReferenceType var2 = (ReferenceType)this.stack().peek();
      this.referenceTypeIsInitialized(var1, var2);
   }

   @Override
   public void visitARRAYLENGTH(ARRAYLENGTH var1) {
      Type var2 = this.stack().peek(0);
      this.arrayrefOfArrayType(var1, var2);
   }

   @Override
   public void visitASTORE(ASTORE var1) {
      if (!(this.stack().peek() instanceof ReferenceType) && !(this.stack().peek() instanceof ReturnaddressType)) {
         this.constraintViolated(var1, "The 'objectref' is not of a ReferenceType or of ReturnaddressType but of " + this.stack().peek() + ".");
      }
   }

   @Override
   public void visitATHROW(ATHROW var1) {
      try {
         if (!(this.stack().peek() instanceof ObjectType) && !this.stack().peek().equals(Type.NULL)) {
            this.constraintViolated(var1, "The 'objectref' is not of an (initialized) ObjectType but of type " + this.stack().peek() + ".");
         }

         if (!this.stack().peek().equals(Type.NULL)) {
            ObjectType var2 = (ObjectType)this.stack().peek();
            ObjectType var3 = (ObjectType)Type.getType("Ljava/lang/Throwable;");
            if (!var2.subclassOf(var3) && !var2.equals(var3)) {
               this.constraintViolated(var1, "The 'objectref' is not of class Throwable or of a subclass of Throwable, but of '" + this.stack().peek() + "'.");
            }
         }
      } catch (ClassNotFoundException var4) {
         throw new AssertionViolatedException("Missing class: " + var4, var4);
      }
   }

   @Override
   public void visitBALOAD(BALOAD var1) {
      Type var2 = this.stack().peek(1);
      Type var3 = this.stack().peek(0);
      this.indexOfInt(var1, var3);
      if (this.arrayrefOfArrayType(var1, var2)
         && !((ArrayType)var2).getElementType().equals(Type.BOOLEAN)
         && !((ArrayType)var2).getElementType().equals(Type.BYTE)) {
         this.constraintViolated(
            var1,
            "The 'arrayref' does not refer to an array with elements of a Type.BYTE or Type.BOOLEAN but to an array of '"
               + ((ArrayType)var2).getElementType()
               + "'."
         );
      }
   }

   @Override
   public void visitBASTORE(BASTORE var1) {
      Type var2 = this.stack().peek(2);
      Type var3 = this.stack().peek(1);
      Type var4 = this.stack().peek(0);
      this.indexOfInt(var1, var3);
      this.valueOfInt(var1, var4);
      if (this.arrayrefOfArrayType(var1, var2)
         && !((ArrayType)var2).getElementType().equals(Type.BOOLEAN)
         && !((ArrayType)var2).getElementType().equals(Type.BYTE)) {
         this.constraintViolated(
            var1,
            "The 'arrayref' does not refer to an array with elements of a Type.BYTE or Type.BOOLEAN but to an array of '"
               + ((ArrayType)var2).getElementType()
               + "'."
         );
      }
   }

   @Override
   public void visitBIPUSH(BIPUSH var1) {
   }

   @Override
   public void visitBREAKPOINT(BREAKPOINT var1) {
      throw new AssertionViolatedException("In this JustIce verification pass there should not occur an illegal instruction such as BREAKPOINT.");
   }

   @Override
   public void visitCALOAD(CALOAD var1) {
      Type var2 = this.stack().peek(1);
      Type var3 = this.stack().peek(0);
      this.indexOfInt(var1, var3);
      this.arrayrefOfArrayType(var1, var2);
   }

   @Override
   public void visitCASTORE(CASTORE var1) {
      Type var2 = this.stack().peek(2);
      Type var3 = this.stack().peek(1);
      Type var4 = this.stack().peek(0);
      this.indexOfInt(var1, var3);
      this.valueOfInt(var1, var4);
      if (this.arrayrefOfArrayType(var1, var2) && !((ArrayType)var2).getElementType().equals(Type.CHAR)) {
         this.constraintViolated(
            var1, "The 'arrayref' does not refer to an array with elements of type char but to an array of type " + ((ArrayType)var2).getElementType() + "."
         );
      }
   }

   @Override
   public void visitCHECKCAST(CHECKCAST var1) {
      Type var2 = this.stack().peek(0);
      if (!(var2 instanceof ReferenceType)) {
         this.constraintViolated(var1, "The 'objectref' is not of a ReferenceType but of type " + var2 + ".");
      }

      Constant var3 = this.cpg.getConstant(var1.getIndex());
      if (!(var3 instanceof ConstantClass)) {
         this.constraintViolated(var1, "The Constant at 'index' is not a ConstantClass, but '" + var3 + "'.");
      }
   }

   @Override
   public void visitCPInstruction(CPInstruction var1) {
      int var2 = var1.getIndex();
      if (var2 < 0 || var2 >= this.cpg.getSize()) {
         throw new AssertionViolatedException("Huh?! Constant pool index of instruction '" + var1 + "' illegal? Pass 3a should have checked this!");
      }
   }

   @Override
   public void visitD2F(D2F var1) {
      if (this.stack().peek() != Type.DOUBLE) {
         this.constraintViolated(var1, "The value at the stack top is not of type 'double', but of type '" + this.stack().peek() + "'.");
      }
   }

   @Override
   public void visitD2I(D2I var1) {
      if (this.stack().peek() != Type.DOUBLE) {
         this.constraintViolated(var1, "The value at the stack top is not of type 'double', but of type '" + this.stack().peek() + "'.");
      }
   }

   @Override
   public void visitD2L(D2L var1) {
      if (this.stack().peek() != Type.DOUBLE) {
         this.constraintViolated(var1, "The value at the stack top is not of type 'double', but of type '" + this.stack().peek() + "'.");
      }
   }

   @Override
   public void visitDADD(DADD var1) {
      if (this.stack().peek() != Type.DOUBLE) {
         this.constraintViolated(var1, "The value at the stack top is not of type 'double', but of type '" + this.stack().peek() + "'.");
      }

      if (this.stack().peek(1) != Type.DOUBLE) {
         this.constraintViolated(var1, "The value at the stack next-to-top is not of type 'double', but of type '" + this.stack().peek(1) + "'.");
      }
   }

   @Override
   public void visitDALOAD(DALOAD var1) {
      this.indexOfInt(var1, this.stack().peek());
      if (this.stack().peek(1) != Type.NULL) {
         if (!(this.stack().peek(1) instanceof ArrayType)) {
            this.constraintViolated(var1, "Stack next-to-top must be of type double[] but is '" + this.stack().peek(1) + "'.");
         }

         Type var2 = ((ArrayType)this.stack().peek(1)).getBasicType();
         if (var2 != Type.DOUBLE) {
            this.constraintViolated(var1, "Stack next-to-top must be of type double[] but is '" + this.stack().peek(1) + "'.");
         }
      }
   }

   @Override
   public void visitDASTORE(DASTORE var1) {
      if (this.stack().peek() != Type.DOUBLE) {
         this.constraintViolated(var1, "The value at the stack top is not of type 'double', but of type '" + this.stack().peek() + "'.");
      }

      this.indexOfInt(var1, this.stack().peek(1));
      if (this.stack().peek(2) != Type.NULL) {
         if (!(this.stack().peek(2) instanceof ArrayType)) {
            this.constraintViolated(var1, "Stack next-to-next-to-top must be of type double[] but is '" + this.stack().peek(2) + "'.");
         }

         Type var2 = ((ArrayType)this.stack().peek(2)).getBasicType();
         if (var2 != Type.DOUBLE) {
            this.constraintViolated(var1, "Stack next-to-next-to-top must be of type double[] but is '" + this.stack().peek(2) + "'.");
         }
      }
   }

   @Override
   public void visitDCMPG(DCMPG var1) {
      if (this.stack().peek() != Type.DOUBLE) {
         this.constraintViolated(var1, "The value at the stack top is not of type 'double', but of type '" + this.stack().peek() + "'.");
      }

      if (this.stack().peek(1) != Type.DOUBLE) {
         this.constraintViolated(var1, "The value at the stack next-to-top is not of type 'double', but of type '" + this.stack().peek(1) + "'.");
      }
   }

   @Override
   public void visitDCMPL(DCMPL var1) {
      if (this.stack().peek() != Type.DOUBLE) {
         this.constraintViolated(var1, "The value at the stack top is not of type 'double', but of type '" + this.stack().peek() + "'.");
      }

      if (this.stack().peek(1) != Type.DOUBLE) {
         this.constraintViolated(var1, "The value at the stack next-to-top is not of type 'double', but of type '" + this.stack().peek(1) + "'.");
      }
   }

   @Override
   public void visitDCONST(DCONST var1) {
   }

   @Override
   public void visitDDIV(DDIV var1) {
      if (this.stack().peek() != Type.DOUBLE) {
         this.constraintViolated(var1, "The value at the stack top is not of type 'double', but of type '" + this.stack().peek() + "'.");
      }

      if (this.stack().peek(1) != Type.DOUBLE) {
         this.constraintViolated(var1, "The value at the stack next-to-top is not of type 'double', but of type '" + this.stack().peek(1) + "'.");
      }
   }

   @Override
   public void visitDLOAD(DLOAD var1) {
   }

   @Override
   public void visitDMUL(DMUL var1) {
      if (this.stack().peek() != Type.DOUBLE) {
         this.constraintViolated(var1, "The value at the stack top is not of type 'double', but of type '" + this.stack().peek() + "'.");
      }

      if (this.stack().peek(1) != Type.DOUBLE) {
         this.constraintViolated(var1, "The value at the stack next-to-top is not of type 'double', but of type '" + this.stack().peek(1) + "'.");
      }
   }

   @Override
   public void visitDNEG(DNEG var1) {
      if (this.stack().peek() != Type.DOUBLE) {
         this.constraintViolated(var1, "The value at the stack top is not of type 'double', but of type '" + this.stack().peek() + "'.");
      }
   }

   @Override
   public void visitDREM(DREM var1) {
      if (this.stack().peek() != Type.DOUBLE) {
         this.constraintViolated(var1, "The value at the stack top is not of type 'double', but of type '" + this.stack().peek() + "'.");
      }

      if (this.stack().peek(1) != Type.DOUBLE) {
         this.constraintViolated(var1, "The value at the stack next-to-top is not of type 'double', but of type '" + this.stack().peek(1) + "'.");
      }
   }

   @Override
   public void visitDRETURN(DRETURN var1) {
      if (this.stack().peek() != Type.DOUBLE) {
         this.constraintViolated(var1, "The value at the stack top is not of type 'double', but of type '" + this.stack().peek() + "'.");
      }
   }

   @Override
   public void visitDSTORE(DSTORE var1) {
   }

   @Override
   public void visitDSUB(DSUB var1) {
      if (this.stack().peek() != Type.DOUBLE) {
         this.constraintViolated(var1, "The value at the stack top is not of type 'double', but of type '" + this.stack().peek() + "'.");
      }

      if (this.stack().peek(1) != Type.DOUBLE) {
         this.constraintViolated(var1, "The value at the stack next-to-top is not of type 'double', but of type '" + this.stack().peek(1) + "'.");
      }
   }

   @Override
   public void visitDUP(DUP var1) {
      if (this.stack().peek().getSize() != 1) {
         this.constraintViolated(
            var1,
            "Won't DUP type on stack top '" + this.stack().peek() + "' because it must occupy exactly one slot, not '" + this.stack().peek().getSize() + "'."
         );
      }
   }

   @Override
   public void visitDUP_X1(DUP_X1 var1) {
      if (this.stack().peek().getSize() != 1) {
         this.constraintViolated(
            var1, "Type on stack top '" + this.stack().peek() + "' should occupy exactly one slot, not '" + this.stack().peek().getSize() + "'."
         );
      }

      if (this.stack().peek(1).getSize() != 1) {
         this.constraintViolated(
            var1, "Type on stack next-to-top '" + this.stack().peek(1) + "' should occupy exactly one slot, not '" + this.stack().peek(1).getSize() + "'."
         );
      }
   }

   @Override
   public void visitDUP_X2(DUP_X2 var1) {
      if (this.stack().peek().getSize() != 1) {
         this.constraintViolated(
            var1, "Stack top type must be of size 1, but is '" + this.stack().peek() + "' of size '" + this.stack().peek().getSize() + "'."
         );
      }

      if (this.stack().peek(1).getSize() != 2) {
         if (this.stack().peek(2).getSize() != 1) {
            this.constraintViolated(
               var1,
               "If stack top's size is 1 and stack next-to-top's size is 1, stack next-to-next-to-top's size must also be 1, but is: '"
                  + this.stack().peek(2)
                  + "' of size '"
                  + this.stack().peek(2).getSize()
                  + "'."
            );
         }
      }
   }

   @Override
   public void visitDUP2(DUP2 var1) {
      if (this.stack().peek().getSize() != 2) {
         if (this.stack().peek(1).getSize() != 1) {
            this.constraintViolated(
               var1,
               "If stack top's size is 1, then stack next-to-top's size must also be 1. But it is '"
                  + this.stack().peek(1)
                  + "' of size '"
                  + this.stack().peek(1).getSize()
                  + "'."
            );
         }
      }
   }

   @Override
   public void visitDUP2_X1(DUP2_X1 var1) {
      if (this.stack().peek().getSize() == 2) {
         if (this.stack().peek(1).getSize() != 1) {
            this.constraintViolated(
               var1,
               "If stack top's size is 2, then stack next-to-top's size must be 1. But it is '"
                  + this.stack().peek(1)
                  + "' of size '"
                  + this.stack().peek(1).getSize()
                  + "'."
            );
         }
      } else {
         if (this.stack().peek(1).getSize() != 1) {
            this.constraintViolated(
               var1,
               "If stack top's size is 1, then stack next-to-top's size must also be 1. But it is '"
                  + this.stack().peek(1)
                  + "' of size '"
                  + this.stack().peek(1).getSize()
                  + "'."
            );
         }

         if (this.stack().peek(2).getSize() != 1) {
            this.constraintViolated(
               var1,
               "If stack top's size is 1, then stack next-to-next-to-top's size must also be 1. But it is '"
                  + this.stack().peek(2)
                  + "' of size '"
                  + this.stack().peek(2).getSize()
                  + "'."
            );
         }
      }
   }

   @Override
   public void visitDUP2_X2(DUP2_X2 var1) {
      if (this.stack().peek(0).getSize() == 2) {
         if (this.stack().peek(1).getSize() == 2 || this.stack().peek(2).getSize() == 1) {
            return;
         }

         this.constraintViolated(
            var1,
            "If stack top's size is 2 and stack-next-to-top's size is 1, then stack next-to-next-to-top's size must also be 1. But it is '"
               + this.stack().peek(2)
               + "' of size '"
               + this.stack().peek(2).getSize()
               + "'."
         );
      } else if (this.stack().peek(1).getSize() == 1 && (this.stack().peek(2).getSize() == 2 || this.stack().peek(3).getSize() == 1)) {
         return;
      }

      this.constraintViolated(var1, "The operand sizes on the stack do not match any of the four forms of usage of this instruction.");
   }

   @Override
   public void visitF2D(F2D var1) {
      if (this.stack().peek() != Type.FLOAT) {
         this.constraintViolated(var1, "The value at the stack top is not of type 'float', but of type '" + this.stack().peek() + "'.");
      }
   }

   @Override
   public void visitF2I(F2I var1) {
      if (this.stack().peek() != Type.FLOAT) {
         this.constraintViolated(var1, "The value at the stack top is not of type 'float', but of type '" + this.stack().peek() + "'.");
      }
   }

   @Override
   public void visitF2L(F2L var1) {
      if (this.stack().peek() != Type.FLOAT) {
         this.constraintViolated(var1, "The value at the stack top is not of type 'float', but of type '" + this.stack().peek() + "'.");
      }
   }

   @Override
   public void visitFADD(FADD var1) {
      if (this.stack().peek() != Type.FLOAT) {
         this.constraintViolated(var1, "The value at the stack top is not of type 'float', but of type '" + this.stack().peek() + "'.");
      }

      if (this.stack().peek(1) != Type.FLOAT) {
         this.constraintViolated(var1, "The value at the stack next-to-top is not of type 'float', but of type '" + this.stack().peek(1) + "'.");
      }
   }

   @Override
   public void visitFALOAD(FALOAD var1) {
      this.indexOfInt(var1, this.stack().peek());
      if (this.stack().peek(1) != Type.NULL) {
         if (!(this.stack().peek(1) instanceof ArrayType)) {
            this.constraintViolated(var1, "Stack next-to-top must be of type float[] but is '" + this.stack().peek(1) + "'.");
         }

         Type var2 = ((ArrayType)this.stack().peek(1)).getBasicType();
         if (var2 != Type.FLOAT) {
            this.constraintViolated(var1, "Stack next-to-top must be of type float[] but is '" + this.stack().peek(1) + "'.");
         }
      }
   }

   @Override
   public void visitFASTORE(FASTORE var1) {
      if (this.stack().peek() != Type.FLOAT) {
         this.constraintViolated(var1, "The value at the stack top is not of type 'float', but of type '" + this.stack().peek() + "'.");
      }

      this.indexOfInt(var1, this.stack().peek(1));
      if (this.stack().peek(2) != Type.NULL) {
         if (!(this.stack().peek(2) instanceof ArrayType)) {
            this.constraintViolated(var1, "Stack next-to-next-to-top must be of type float[] but is '" + this.stack().peek(2) + "'.");
         }

         Type var2 = ((ArrayType)this.stack().peek(2)).getBasicType();
         if (var2 != Type.FLOAT) {
            this.constraintViolated(var1, "Stack next-to-next-to-top must be of type float[] but is '" + this.stack().peek(2) + "'.");
         }
      }
   }

   @Override
   public void visitFCMPG(FCMPG var1) {
      if (this.stack().peek() != Type.FLOAT) {
         this.constraintViolated(var1, "The value at the stack top is not of type 'float', but of type '" + this.stack().peek() + "'.");
      }

      if (this.stack().peek(1) != Type.FLOAT) {
         this.constraintViolated(var1, "The value at the stack next-to-top is not of type 'float', but of type '" + this.stack().peek(1) + "'.");
      }
   }

   @Override
   public void visitFCMPL(FCMPL var1) {
      if (this.stack().peek() != Type.FLOAT) {
         this.constraintViolated(var1, "The value at the stack top is not of type 'float', but of type '" + this.stack().peek() + "'.");
      }

      if (this.stack().peek(1) != Type.FLOAT) {
         this.constraintViolated(var1, "The value at the stack next-to-top is not of type 'float', but of type '" + this.stack().peek(1) + "'.");
      }
   }

   @Override
   public void visitFCONST(FCONST var1) {
   }

   @Override
   public void visitFDIV(FDIV var1) {
      if (this.stack().peek() != Type.FLOAT) {
         this.constraintViolated(var1, "The value at the stack top is not of type 'float', but of type '" + this.stack().peek() + "'.");
      }

      if (this.stack().peek(1) != Type.FLOAT) {
         this.constraintViolated(var1, "The value at the stack next-to-top is not of type 'float', but of type '" + this.stack().peek(1) + "'.");
      }
   }

   @Override
   public void visitFieldInstruction(FieldInstruction var1) {
      Constant var2 = this.cpg.getConstant(var1.getIndex());
      if (!(var2 instanceof ConstantFieldref)) {
         this.constraintViolated(var1, "Index '" + var1.getIndex() + "' should refer to a CONSTANT_Fieldref_info structure, but refers to '" + var2 + "'.");
      }

      Type var3 = var1.getType(this.cpg);
      if (var3 instanceof ObjectType) {
         String var4 = ((ObjectType)var3).getClassName();
         Verifier var5 = VerifierFactory.getVerifier(var4);
         VerificationResult var6 = var5.doPass2();
         if (var6.getStatus() != 1) {
            this.constraintViolated(var1, "Class '" + var4 + "' is referenced, but cannot be loaded and resolved: '" + var6 + "'.");
         }
      }
   }

   private Field visitFieldInstructionInternals(FieldInstruction var1) throws ClassNotFoundException {
      String var2 = var1.getFieldName(this.cpg);
      JavaClass var3 = Repository.lookupClass(this.getObjectType(var1).getClassName());
      Field[] var4 = var3.getFields();
      Field var5 = null;

      for (Field var9 : var4) {
         if (var9.getName().equals(var2)) {
            Type var10 = Type.getType(var9.getSignature());
            Type var11 = var1.getType(this.cpg);
            if (var10.equals(var11)) {
               var5 = var9;
               break;
            }
         }
      }

      if (var5 == null) {
         throw new AssertionViolatedException("Field '" + var2 + "' not found in " + var3.getClassName());
      }

      Type var12 = this.stack().peek();
      Type var13 = Type.getType(var5.getSignature());
      Type var14 = var13;
      if (var14 == Type.BOOLEAN || var14 == Type.BYTE || var14 == Type.CHAR || var14 == Type.SHORT) {
         var14 = Type.INT;
      }

      if (var13 instanceof ReferenceType) {
         ReferenceType var15 = null;
         if (var12 instanceof ReferenceType) {
            var15 = (ReferenceType)var12;
            this.referenceTypeIsInitialized(var1, var15);
         } else {
            this.constraintViolated(var1, "The stack top type '" + var12 + "' is not of a reference type as expected.");
         }

         if (!var15.isAssignmentCompatibleWith(var14)) {
            this.constraintViolated(var1, "The stack top type '" + var12 + "' is not assignment compatible with '" + var14 + "'.");
         }
      } else if (var14 != var12) {
         this.constraintViolated(var1, "The stack top type '" + var12 + "' is not of type '" + var14 + "' as expected.");
      }

      return var5;
   }

   @Override
   public void visitFLOAD(FLOAD var1) {
   }

   @Override
   public void visitFMUL(FMUL var1) {
      if (this.stack().peek() != Type.FLOAT) {
         this.constraintViolated(var1, "The value at the stack top is not of type 'float', but of type '" + this.stack().peek() + "'.");
      }

      if (this.stack().peek(1) != Type.FLOAT) {
         this.constraintViolated(var1, "The value at the stack next-to-top is not of type 'float', but of type '" + this.stack().peek(1) + "'.");
      }
   }

   @Override
   public void visitFNEG(FNEG var1) {
      if (this.stack().peek() != Type.FLOAT) {
         this.constraintViolated(var1, "The value at the stack top is not of type 'float', but of type '" + this.stack().peek() + "'.");
      }
   }

   @Override
   public void visitFREM(FREM var1) {
      if (this.stack().peek() != Type.FLOAT) {
         this.constraintViolated(var1, "The value at the stack top is not of type 'float', but of type '" + this.stack().peek() + "'.");
      }

      if (this.stack().peek(1) != Type.FLOAT) {
         this.constraintViolated(var1, "The value at the stack next-to-top is not of type 'float', but of type '" + this.stack().peek(1) + "'.");
      }
   }

   @Override
   public void visitFRETURN(FRETURN var1) {
      if (this.stack().peek() != Type.FLOAT) {
         this.constraintViolated(var1, "The value at the stack top is not of type 'float', but of type '" + this.stack().peek() + "'.");
      }
   }

   @Override
   public void visitFSTORE(FSTORE var1) {
   }

   @Override
   public void visitFSUB(FSUB var1) {
      if (this.stack().peek() != Type.FLOAT) {
         this.constraintViolated(var1, "The value at the stack top is not of type 'float', but of type '" + this.stack().peek() + "'.");
      }

      if (this.stack().peek(1) != Type.FLOAT) {
         this.constraintViolated(var1, "The value at the stack next-to-top is not of type 'float', but of type '" + this.stack().peek(1) + "'.");
      }
   }

   @Override
   public void visitGETFIELD(GETFIELD var1) {
      try {
         Type var2 = this.stack().peek();
         if (!(var2 instanceof ObjectType) && var2 != Type.NULL) {
            this.constraintViolated(var1, "Stack top should be an object reference that's not an array reference, but is '" + var2 + "'.");
         }

         String var3 = var1.getFieldName(this.cpg);
         JavaClass var4 = Repository.lookupClass(this.getObjectType(var1).getClassName());
         Field[] var5 = var4.getFields();
         Field var6 = null;

         for (Field var10 : var5) {
            if (var10.getName().equals(var3)) {
               Type var11 = Type.getType(var10.getSignature());
               Type var12 = var1.getType(this.cpg);
               if (var11.equals(var12)) {
                  var6 = var10;
                  break;
               }
            }
         }

         if (var6 == null) {
            JavaClass[] var20 = var4.getSuperClasses();

            label69:
            for (JavaClass var27 : var20) {
               var5 = var27.getFields();

               for (Field var15 : var5) {
                  if (var15.getName().equals(var3)) {
                     Type var16 = Type.getType(var15.getSignature());
                     Type var17 = var1.getType(this.cpg);
                     if (var16.equals(var17)) {
                        var6 = var15;
                        if ((var6.getAccessFlags() & 5) == 0) {
                           var6 = null;
                        }
                        break label69;
                     }
                  }
               }
            }

            if (var6 == null) {
               throw new AssertionViolatedException("Field '" + var3 + "' not found in " + var4.getClassName());
            }
         }

         if (var6.isProtected()) {
            ObjectType var21 = this.getObjectType(var1);
            ObjectType var23 = ObjectType.getInstance(this.mg.getClassName());
            if (var21.equals(var23) || var23.subclassOf(var21)) {
               Type var25 = this.stack().peek();
               if (var25 == Type.NULL) {
                  return;
               }

               if (!(var25 instanceof ObjectType)) {
                  this.constraintViolated(var1, "The 'objectref' must refer to an object that's not an array. Found instead: '" + var25 + "'.");
               }
            }
         }

         if (var6.isStatic()) {
            this.constraintViolated(var1, "Referenced field '" + var6 + "' is static which it shouldn't be.");
         }
      } catch (ClassNotFoundException var18) {
         throw new AssertionViolatedException("Missing class: " + var18, var18);
      }
   }

   @Override
   public void visitGETSTATIC(GETSTATIC var1) {
   }

   @Override
   public void visitGOTO(GOTO var1) {
   }

   @Override
   public void visitGOTO_W(GOTO_W var1) {
   }

   @Override
   public void visitI2B(I2B var1) {
      if (this.stack().peek() != Type.INT) {
         this.constraintViolated(var1, "The value at the stack top is not of type 'int', but of type '" + this.stack().peek() + "'.");
      }
   }

   @Override
   public void visitI2C(I2C var1) {
      if (this.stack().peek() != Type.INT) {
         this.constraintViolated(var1, "The value at the stack top is not of type 'int', but of type '" + this.stack().peek() + "'.");
      }
   }

   @Override
   public void visitI2D(I2D var1) {
      if (this.stack().peek() != Type.INT) {
         this.constraintViolated(var1, "The value at the stack top is not of type 'int', but of type '" + this.stack().peek() + "'.");
      }
   }

   @Override
   public void visitI2F(I2F var1) {
      if (this.stack().peek() != Type.INT) {
         this.constraintViolated(var1, "The value at the stack top is not of type 'int', but of type '" + this.stack().peek() + "'.");
      }
   }

   @Override
   public void visitI2L(I2L var1) {
      if (this.stack().peek() != Type.INT) {
         this.constraintViolated(var1, "The value at the stack top is not of type 'int', but of type '" + this.stack().peek() + "'.");
      }
   }

   @Override
   public void visitI2S(I2S var1) {
      if (this.stack().peek() != Type.INT) {
         this.constraintViolated(var1, "The value at the stack top is not of type 'int', but of type '" + this.stack().peek() + "'.");
      }
   }

   @Override
   public void visitIADD(IADD var1) {
      if (this.stack().peek() != Type.INT) {
         this.constraintViolated(var1, "The value at the stack top is not of type 'int', but of type '" + this.stack().peek() + "'.");
      }

      if (this.stack().peek(1) != Type.INT) {
         this.constraintViolated(var1, "The value at the stack next-to-top is not of type 'int', but of type '" + this.stack().peek(1) + "'.");
      }
   }

   @Override
   public void visitIALOAD(IALOAD var1) {
      this.indexOfInt(var1, this.stack().peek());
      if (this.stack().peek(1) != Type.NULL) {
         if (!(this.stack().peek(1) instanceof ArrayType)) {
            this.constraintViolated(var1, "Stack next-to-top must be of type int[] but is '" + this.stack().peek(1) + "'.");
         }

         Type var2 = ((ArrayType)this.stack().peek(1)).getBasicType();
         if (var2 != Type.INT) {
            this.constraintViolated(var1, "Stack next-to-top must be of type int[] but is '" + this.stack().peek(1) + "'.");
         }
      }
   }

   @Override
   public void visitIAND(IAND var1) {
      if (this.stack().peek() != Type.INT) {
         this.constraintViolated(var1, "The value at the stack top is not of type 'int', but of type '" + this.stack().peek() + "'.");
      }

      if (this.stack().peek(1) != Type.INT) {
         this.constraintViolated(var1, "The value at the stack next-to-top is not of type 'int', but of type '" + this.stack().peek(1) + "'.");
      }
   }

   @Override
   public void visitIASTORE(IASTORE var1) {
      if (this.stack().peek() != Type.INT) {
         this.constraintViolated(var1, "The value at the stack top is not of type 'int', but of type '" + this.stack().peek() + "'.");
      }

      this.indexOfInt(var1, this.stack().peek(1));
      if (this.stack().peek(2) != Type.NULL) {
         if (!(this.stack().peek(2) instanceof ArrayType)) {
            this.constraintViolated(var1, "Stack next-to-next-to-top must be of type int[] but is '" + this.stack().peek(2) + "'.");
         }

         Type var2 = ((ArrayType)this.stack().peek(2)).getBasicType();
         if (var2 != Type.INT) {
            this.constraintViolated(var1, "Stack next-to-next-to-top must be of type int[] but is '" + this.stack().peek(2) + "'.");
         }
      }
   }

   @Override
   public void visitICONST(ICONST var1) {
   }

   @Override
   public void visitIDIV(IDIV var1) {
      if (this.stack().peek() != Type.INT) {
         this.constraintViolated(var1, "The value at the stack top is not of type 'int', but of type '" + this.stack().peek() + "'.");
      }

      if (this.stack().peek(1) != Type.INT) {
         this.constraintViolated(var1, "The value at the stack next-to-top is not of type 'int', but of type '" + this.stack().peek(1) + "'.");
      }
   }

   @Override
   public void visitIF_ACMPEQ(IF_ACMPEQ var1) {
      if (!(this.stack().peek() instanceof ReferenceType)) {
         this.constraintViolated(var1, "The value at the stack top is not of a ReferenceType, but of type '" + this.stack().peek() + "'.");
      }

      if (!(this.stack().peek(1) instanceof ReferenceType)) {
         this.constraintViolated(var1, "The value at the stack next-to-top is not of a ReferenceType, but of type '" + this.stack().peek(1) + "'.");
      }
   }

   @Override
   public void visitIF_ACMPNE(IF_ACMPNE var1) {
      if (!(this.stack().peek() instanceof ReferenceType)) {
         this.constraintViolated(var1, "The value at the stack top is not of a ReferenceType, but of type '" + this.stack().peek() + "'.");
      }

      if (!(this.stack().peek(1) instanceof ReferenceType)) {
         this.constraintViolated(var1, "The value at the stack next-to-top is not of a ReferenceType, but of type '" + this.stack().peek(1) + "'.");
      }
   }

   @Override
   public void visitIF_ICMPEQ(IF_ICMPEQ var1) {
      if (this.stack().peek() != Type.INT) {
         this.constraintViolated(var1, "The value at the stack top is not of type 'int', but of type '" + this.stack().peek() + "'.");
      }

      if (this.stack().peek(1) != Type.INT) {
         this.constraintViolated(var1, "The value at the stack next-to-top is not of type 'int', but of type '" + this.stack().peek(1) + "'.");
      }
   }

   @Override
   public void visitIF_ICMPGE(IF_ICMPGE var1) {
      if (this.stack().peek() != Type.INT) {
         this.constraintViolated(var1, "The value at the stack top is not of type 'int', but of type '" + this.stack().peek() + "'.");
      }

      if (this.stack().peek(1) != Type.INT) {
         this.constraintViolated(var1, "The value at the stack next-to-top is not of type 'int', but of type '" + this.stack().peek(1) + "'.");
      }
   }

   @Override
   public void visitIF_ICMPGT(IF_ICMPGT var1) {
      if (this.stack().peek() != Type.INT) {
         this.constraintViolated(var1, "The value at the stack top is not of type 'int', but of type '" + this.stack().peek() + "'.");
      }

      if (this.stack().peek(1) != Type.INT) {
         this.constraintViolated(var1, "The value at the stack next-to-top is not of type 'int', but of type '" + this.stack().peek(1) + "'.");
      }
   }

   @Override
   public void visitIF_ICMPLE(IF_ICMPLE var1) {
      if (this.stack().peek() != Type.INT) {
         this.constraintViolated(var1, "The value at the stack top is not of type 'int', but of type '" + this.stack().peek() + "'.");
      }

      if (this.stack().peek(1) != Type.INT) {
         this.constraintViolated(var1, "The value at the stack next-to-top is not of type 'int', but of type '" + this.stack().peek(1) + "'.");
      }
   }

   @Override
   public void visitIF_ICMPLT(IF_ICMPLT var1) {
      if (this.stack().peek() != Type.INT) {
         this.constraintViolated(var1, "The value at the stack top is not of type 'int', but of type '" + this.stack().peek() + "'.");
      }

      if (this.stack().peek(1) != Type.INT) {
         this.constraintViolated(var1, "The value at the stack next-to-top is not of type 'int', but of type '" + this.stack().peek(1) + "'.");
      }
   }

   @Override
   public void visitIF_ICMPNE(IF_ICMPNE var1) {
      if (this.stack().peek() != Type.INT) {
         this.constraintViolated(var1, "The value at the stack top is not of type 'int', but of type '" + this.stack().peek() + "'.");
      }

      if (this.stack().peek(1) != Type.INT) {
         this.constraintViolated(var1, "The value at the stack next-to-top is not of type 'int', but of type '" + this.stack().peek(1) + "'.");
      }
   }

   @Override
   public void visitIFEQ(IFEQ var1) {
      if (this.stack().peek() != Type.INT) {
         this.constraintViolated(var1, "The value at the stack top is not of type 'int', but of type '" + this.stack().peek() + "'.");
      }
   }

   @Override
   public void visitIFGE(IFGE var1) {
      if (this.stack().peek() != Type.INT) {
         this.constraintViolated(var1, "The value at the stack top is not of type 'int', but of type '" + this.stack().peek() + "'.");
      }
   }

   @Override
   public void visitIFGT(IFGT var1) {
      if (this.stack().peek() != Type.INT) {
         this.constraintViolated(var1, "The value at the stack top is not of type 'int', but of type '" + this.stack().peek() + "'.");
      }
   }

   @Override
   public void visitIFLE(IFLE var1) {
      if (this.stack().peek() != Type.INT) {
         this.constraintViolated(var1, "The value at the stack top is not of type 'int', but of type '" + this.stack().peek() + "'.");
      }
   }

   @Override
   public void visitIFLT(IFLT var1) {
      if (this.stack().peek() != Type.INT) {
         this.constraintViolated(var1, "The value at the stack top is not of type 'int', but of type '" + this.stack().peek() + "'.");
      }
   }

   @Override
   public void visitIFNE(IFNE var1) {
      if (this.stack().peek() != Type.INT) {
         this.constraintViolated(var1, "The value at the stack top is not of type 'int', but of type '" + this.stack().peek() + "'.");
      }
   }

   @Override
   public void visitIFNONNULL(IFNONNULL var1) {
      if (!(this.stack().peek() instanceof ReferenceType)) {
         this.constraintViolated(var1, "The value at the stack top is not of a ReferenceType, but of type '" + this.stack().peek() + "'.");
      }

      this.referenceTypeIsInitialized(var1, (ReferenceType)this.stack().peek());
   }

   @Override
   public void visitIFNULL(IFNULL var1) {
      if (!(this.stack().peek() instanceof ReferenceType)) {
         this.constraintViolated(var1, "The value at the stack top is not of a ReferenceType, but of type '" + this.stack().peek() + "'.");
      }

      this.referenceTypeIsInitialized(var1, (ReferenceType)this.stack().peek());
   }

   @Override
   public void visitIINC(IINC var1) {
      if (this.locals().maxLocals() <= (var1.getType(this.cpg).getSize() == 1 ? var1.getIndex() : var1.getIndex() + 1)) {
         this.constraintViolated(var1, "The 'index' is not a valid index into the local variable array.");
      }

      this.indexOfInt(var1, this.locals().get(var1.getIndex()));
   }

   @Override
   public void visitILOAD(ILOAD var1) {
   }

   @Override
   public void visitIMPDEP1(IMPDEP1 var1) {
      throw new AssertionViolatedException("In this JustIce verification pass there should not occur an illegal instruction such as IMPDEP1.");
   }

   @Override
   public void visitIMPDEP2(IMPDEP2 var1) {
      throw new AssertionViolatedException("In this JustIce verification pass there should not occur an illegal instruction such as IMPDEP2.");
   }

   @Override
   public void visitIMUL(IMUL var1) {
      if (this.stack().peek() != Type.INT) {
         this.constraintViolated(var1, "The value at the stack top is not of type 'int', but of type '" + this.stack().peek() + "'.");
      }

      if (this.stack().peek(1) != Type.INT) {
         this.constraintViolated(var1, "The value at the stack next-to-top is not of type 'int', but of type '" + this.stack().peek(1) + "'.");
      }
   }

   @Override
   public void visitINEG(INEG var1) {
      if (this.stack().peek() != Type.INT) {
         this.constraintViolated(var1, "The value at the stack top is not of type 'int', but of type '" + this.stack().peek() + "'.");
      }
   }

   @Override
   public void visitINSTANCEOF(INSTANCEOF var1) {
      Type var2 = this.stack().peek(0);
      if (!(var2 instanceof ReferenceType)) {
         this.constraintViolated(var1, "The 'objectref' is not of a ReferenceType but of type " + var2 + ".");
      }

      Constant var3 = this.cpg.getConstant(var1.getIndex());
      if (!(var3 instanceof ConstantClass)) {
         this.constraintViolated(var1, "The Constant at 'index' is not a ConstantClass, but '" + var3 + "'.");
      }
   }

   @Override
   public void visitINVOKEDYNAMIC(INVOKEDYNAMIC var1) {
      throw new UnsupportedOperationException("INVOKEDYNAMIC instruction is not supported at this time");
   }

   @Override
   public void visitInvokeInstruction(InvokeInstruction var1) {
   }

   @Override
   public void visitINVOKEINTERFACE(INVOKEINTERFACE var1) {
      int var2 = var1.getCount();
      if (var2 == 0) {
         this.constraintViolated(var1, "The 'count' argument must not be 0.");
      }

      Type var3 = var1.getType(this.cpg);
      if (var3 instanceof ObjectType) {
         String var4 = ((ObjectType)var3).getClassName();
         Verifier var5 = VerifierFactory.getVerifier(var4);
         VerificationResult var6 = var5.doPass2();
         if (var6.getStatus() != 1) {
            this.constraintViolated(var1, "Class '" + var4 + "' is referenced, but cannot be loaded and resolved: '" + var6 + "'.");
         }
      }

      Type[] var10 = var1.getArgumentTypes(this.cpg);
      int var11 = var10.length;

      for (int var12 = var11 - 1; var12 >= 0; var12--) {
         Type var7 = this.stack().peek(var11 - 1 - var12);
         Type var8 = var10[var12];
         if (var8 == Type.BOOLEAN || var8 == Type.BYTE || var8 == Type.CHAR || var8 == Type.SHORT) {
            var8 = Type.INT;
         }

         if (!var7.equals(var8)) {
            if (var7 instanceof ReferenceType && var8 instanceof ReferenceType) {
               ReferenceType var9 = (ReferenceType)var7;
               this.referenceTypeIsInitialized(var1, var9);
            } else {
               this.constraintViolated(var1, "Expecting a '" + var8 + "' but found a '" + var7 + "' on the stack.");
            }
         }
      }

      ObjectType var13 = this.stack().peek(var11);
      if (var13 != Type.NULL) {
         if (!(var13 instanceof ReferenceType)) {
            this.constraintViolated(var1, "Expecting a reference type as 'objectref' on the stack, not a '" + var13 + "'.");
         }

         this.referenceTypeIsInitialized(var1, var13);
         if (!(var13 instanceof ObjectType)) {
            if (!(var13 instanceof ArrayType)) {
               this.constraintViolated(var1, "Expecting an ObjectType as 'objectref' on the stack, not a '" + var13 + "'.");
            } else {
               var13 = GENERIC_ARRAY;
            }
         }

         int var15 = 1;

         for (int var16 = 0; var16 < var11; var16++) {
            var15 += var10[var16].getSize();
         }

         if (var2 != var15) {
            this.constraintViolated(var1, "The 'count' argument should probably read '" + var15 + "' but is '" + var2 + "'.");
         }
      }
   }

   private int visitInvokeInternals(InvokeInstruction var1) throws ClassNotFoundException {
      Type var2 = var1.getType(this.cpg);
      if (var2 instanceof ObjectType) {
         String var3 = ((ObjectType)var2).getClassName();
         Verifier var4 = VerifierFactory.getVerifier(var3);
         VerificationResult var5 = var4.doPass2();
         if (var5.getStatus() != 1) {
            this.constraintViolated(var1, "Class '" + var3 + "' is referenced, but cannot be loaded and resolved: '" + var5 + "'.");
         }
      }

      Type[] var10 = var1.getArgumentTypes(this.cpg);
      int var11 = var10.length;

      for (int var12 = var11 - 1; var12 >= 0; var12--) {
         Type var6 = this.stack().peek(var11 - 1 - var12);
         Type var7 = var10[var12];
         if (var7 == Type.BOOLEAN || var7 == Type.BYTE || var7 == Type.CHAR || var7 == Type.SHORT) {
            var7 = Type.INT;
         }

         if (!var6.equals(var7)) {
            if (var6 instanceof ReferenceType && var7 instanceof ReferenceType) {
               ReferenceType var8 = (ReferenceType)var6;
               ReferenceType var9 = (ReferenceType)var7;
               if (!var8.isAssignmentCompatibleWith(var9)) {
                  this.constraintViolated(var1, "Expecting a '" + var7 + "' but found a '" + var6 + "' on the stack (which is not assignment compatible).");
               }

               this.referenceTypeIsInitialized(var1, var8);
            } else {
               this.constraintViolated(var1, "Expecting a '" + var7 + "' but found a '" + var6 + "' on the stack.");
            }
         }
      }

      return var11;
   }

   @Override
   public void visitINVOKESPECIAL(INVOKESPECIAL var1) {
      try {
         if (var1.getMethodName(this.cpg).equals("<init>") && !(this.stack().peek(var1.getArgumentTypes(this.cpg).length) instanceof UninitializedObjectType)) {
            this.constraintViolated(
               var1,
               "Possibly initializing object twice. A valid instruction sequence must not have an uninitialized object on the operand stack or in a local variable during a backwards branch, or in a local variable in code protected by an exception handler. Please see The Java Virtual Machine Specification, Second Edition, 4.9.4 (pages 147 and 148) for details."
            );
         }

         int var2 = this.visitInvokeInternals(var1);
         Type var3 = this.stack().peek(var2);
         if (var3 != Type.NULL) {
            if (!(var3 instanceof ReferenceType)) {
               this.constraintViolated(var1, "Expecting a reference type as 'objectref' on the stack, not a '" + var3 + "'.");
            }

            String var4 = null;
            if (!var1.getMethodName(this.cpg).equals("<init>")) {
               this.referenceTypeIsInitialized(var1, (ReferenceType)var3);
               if (!(var3 instanceof ObjectType)) {
                  if (!(var3 instanceof ArrayType)) {
                     this.constraintViolated(var1, "Expecting an ObjectType as 'objectref' on the stack, not a '" + var3 + "'.");
                  } else {
                     var3 = GENERIC_ARRAY;
                  }
               }

               var4 = ((ObjectType)var3).getClassName();
            } else {
               if (!(var3 instanceof UninitializedObjectType)) {
                  this.constraintViolated(
                     var1,
                     "Expecting an UninitializedObjectType as 'objectref' on the stack, not a '"
                        + var3
                        + "'. Otherwise, you couldn't invoke a method since an array has no methods (not to speak of a return address)."
                  );
               }

               var4 = ((UninitializedObjectType)var3).getInitialized().getClassName();
            }

            String var5 = var1.getClassName(this.cpg);
            if (!Repository.instanceOf(var4, var5)) {
               this.constraintViolated(var1, "The 'objref' item '" + var3 + "' does not implement '" + var5 + "' as expected.");
            }
         }
      } catch (ClassNotFoundException var6) {
         throw new AssertionViolatedException("Missing class: " + var6, var6);
      }
   }

   @Override
   public void visitINVOKESTATIC(INVOKESTATIC var1) {
      try {
         this.visitInvokeInternals(var1);
      } catch (ClassNotFoundException var3) {
         throw new AssertionViolatedException("Missing class: " + var3, var3);
      }
   }

   @Override
   public void visitINVOKEVIRTUAL(INVOKEVIRTUAL var1) {
      try {
         int var2 = this.visitInvokeInternals(var1);
         Type var3 = this.stack().peek(var2);
         if (var3 != Type.NULL) {
            if (!(var3 instanceof ReferenceType)) {
               this.constraintViolated(var1, "Expecting a reference type as 'objectref' on the stack, not a '" + var3 + "'.");
            }

            this.referenceTypeIsInitialized(var1, (ReferenceType)var3);
            if (!(var3 instanceof ObjectType)) {
               if (!(var3 instanceof ArrayType)) {
                  this.constraintViolated(var1, "Expecting an ObjectType as 'objectref' on the stack, not a '" + var3 + "'.");
               } else {
                  var3 = GENERIC_ARRAY;
               }
            }

            String var4 = ((ObjectType)var3).getClassName();
            String var5 = var1.getClassName(this.cpg);
            if (!Repository.instanceOf(var4, var5)) {
               this.constraintViolated(var1, "The 'objref' item '" + var3 + "' does not implement '" + var5 + "' as expected.");
            }
         }
      } catch (ClassNotFoundException var6) {
         throw new AssertionViolatedException("Missing class: " + var6, var6);
      }
   }

   @Override
   public void visitIOR(IOR var1) {
      if (this.stack().peek() != Type.INT) {
         this.constraintViolated(var1, "The value at the stack top is not of type 'int', but of type '" + this.stack().peek() + "'.");
      }

      if (this.stack().peek(1) != Type.INT) {
         this.constraintViolated(var1, "The value at the stack next-to-top is not of type 'int', but of type '" + this.stack().peek(1) + "'.");
      }
   }

   @Override
   public void visitIREM(IREM var1) {
      if (this.stack().peek() != Type.INT) {
         this.constraintViolated(var1, "The value at the stack top is not of type 'int', but of type '" + this.stack().peek() + "'.");
      }

      if (this.stack().peek(1) != Type.INT) {
         this.constraintViolated(var1, "The value at the stack next-to-top is not of type 'int', but of type '" + this.stack().peek(1) + "'.");
      }
   }

   @Override
   public void visitIRETURN(IRETURN var1) {
      if (this.stack().peek() != Type.INT) {
         this.constraintViolated(var1, "The value at the stack top is not of type 'int', but of type '" + this.stack().peek() + "'.");
      }
   }

   @Override
   public void visitISHL(ISHL var1) {
      if (this.stack().peek() != Type.INT) {
         this.constraintViolated(var1, "The value at the stack top is not of type 'int', but of type '" + this.stack().peek() + "'.");
      }

      if (this.stack().peek(1) != Type.INT) {
         this.constraintViolated(var1, "The value at the stack next-to-top is not of type 'int', but of type '" + this.stack().peek(1) + "'.");
      }
   }

   @Override
   public void visitISHR(ISHR var1) {
      if (this.stack().peek() != Type.INT) {
         this.constraintViolated(var1, "The value at the stack top is not of type 'int', but of type '" + this.stack().peek() + "'.");
      }

      if (this.stack().peek(1) != Type.INT) {
         this.constraintViolated(var1, "The value at the stack next-to-top is not of type 'int', but of type '" + this.stack().peek(1) + "'.");
      }
   }

   @Override
   public void visitISTORE(ISTORE var1) {
   }

   @Override
   public void visitISUB(ISUB var1) {
      if (this.stack().peek() != Type.INT) {
         this.constraintViolated(var1, "The value at the stack top is not of type 'int', but of type '" + this.stack().peek() + "'.");
      }

      if (this.stack().peek(1) != Type.INT) {
         this.constraintViolated(var1, "The value at the stack next-to-top is not of type 'int', but of type '" + this.stack().peek(1) + "'.");
      }
   }

   @Override
   public void visitIUSHR(IUSHR var1) {
      if (this.stack().peek() != Type.INT) {
         this.constraintViolated(var1, "The value at the stack top is not of type 'int', but of type '" + this.stack().peek() + "'.");
      }

      if (this.stack().peek(1) != Type.INT) {
         this.constraintViolated(var1, "The value at the stack next-to-top is not of type 'int', but of type '" + this.stack().peek(1) + "'.");
      }
   }

   @Override
   public void visitIXOR(IXOR var1) {
      if (this.stack().peek() != Type.INT) {
         this.constraintViolated(var1, "The value at the stack top is not of type 'int', but of type '" + this.stack().peek() + "'.");
      }

      if (this.stack().peek(1) != Type.INT) {
         this.constraintViolated(var1, "The value at the stack next-to-top is not of type 'int', but of type '" + this.stack().peek(1) + "'.");
      }
   }

   @Override
   public void visitJSR(JSR var1) {
   }

   @Override
   public void visitJSR_W(JSR_W var1) {
   }

   @Override
   public void visitL2D(L2D var1) {
      if (this.stack().peek() != Type.LONG) {
         this.constraintViolated(var1, "The value at the stack top is not of type 'long', but of type '" + this.stack().peek() + "'.");
      }
   }

   @Override
   public void visitL2F(L2F var1) {
      if (this.stack().peek() != Type.LONG) {
         this.constraintViolated(var1, "The value at the stack top is not of type 'long', but of type '" + this.stack().peek() + "'.");
      }
   }

   @Override
   public void visitL2I(L2I var1) {
      if (this.stack().peek() != Type.LONG) {
         this.constraintViolated(var1, "The value at the stack top is not of type 'long', but of type '" + this.stack().peek() + "'.");
      }
   }

   @Override
   public void visitLADD(LADD var1) {
      if (this.stack().peek() != Type.LONG) {
         this.constraintViolated(var1, "The value at the stack top is not of type 'long', but of type '" + this.stack().peek() + "'.");
      }

      if (this.stack().peek(1) != Type.LONG) {
         this.constraintViolated(var1, "The value at the stack next-to-top is not of type 'long', but of type '" + this.stack().peek(1) + "'.");
      }
   }

   @Override
   public void visitLALOAD(LALOAD var1) {
      this.indexOfInt(var1, this.stack().peek());
      if (this.stack().peek(1) != Type.NULL) {
         if (!(this.stack().peek(1) instanceof ArrayType)) {
            this.constraintViolated(var1, "Stack next-to-top must be of type long[] but is '" + this.stack().peek(1) + "'.");
         }

         Type var2 = ((ArrayType)this.stack().peek(1)).getBasicType();
         if (var2 != Type.LONG) {
            this.constraintViolated(var1, "Stack next-to-top must be of type long[] but is '" + this.stack().peek(1) + "'.");
         }
      }
   }

   @Override
   public void visitLAND(LAND var1) {
      if (this.stack().peek() != Type.LONG) {
         this.constraintViolated(var1, "The value at the stack top is not of type 'long', but of type '" + this.stack().peek() + "'.");
      }

      if (this.stack().peek(1) != Type.LONG) {
         this.constraintViolated(var1, "The value at the stack next-to-top is not of type 'long', but of type '" + this.stack().peek(1) + "'.");
      }
   }

   @Override
   public void visitLASTORE(LASTORE var1) {
      if (this.stack().peek() != Type.LONG) {
         this.constraintViolated(var1, "The value at the stack top is not of type 'long', but of type '" + this.stack().peek() + "'.");
      }

      this.indexOfInt(var1, this.stack().peek(1));
      if (this.stack().peek(2) != Type.NULL) {
         if (!(this.stack().peek(2) instanceof ArrayType)) {
            this.constraintViolated(var1, "Stack next-to-next-to-top must be of type long[] but is '" + this.stack().peek(2) + "'.");
         }

         Type var2 = ((ArrayType)this.stack().peek(2)).getBasicType();
         if (var2 != Type.LONG) {
            this.constraintViolated(var1, "Stack next-to-next-to-top must be of type long[] but is '" + this.stack().peek(2) + "'.");
         }
      }
   }

   @Override
   public void visitLCMP(LCMP var1) {
      if (this.stack().peek() != Type.LONG) {
         this.constraintViolated(var1, "The value at the stack top is not of type 'long', but of type '" + this.stack().peek() + "'.");
      }

      if (this.stack().peek(1) != Type.LONG) {
         this.constraintViolated(var1, "The value at the stack next-to-top is not of type 'long', but of type '" + this.stack().peek(1) + "'.");
      }
   }

   @Override
   public void visitLCONST(LCONST var1) {
   }

   @Override
   public void visitLDC(LDC var1) {
      Constant var2 = this.cpg.getConstant(var1.getIndex());
      if (!(var2 instanceof ConstantInteger) && !(var2 instanceof ConstantFloat) && !(var2 instanceof ConstantString) && !(var2 instanceof ConstantClass)) {
         this.constraintViolated(
            var1, "Referenced constant should be a CONSTANT_Integer, a CONSTANT_Float, a CONSTANT_String or a CONSTANT_Class, but is '" + var2 + "'."
         );
      }
   }

   public void visitLDC_W(LDC_W var1) {
      Constant var2 = this.cpg.getConstant(var1.getIndex());
      if (!(var2 instanceof ConstantInteger) && !(var2 instanceof ConstantFloat) && !(var2 instanceof ConstantString) && !(var2 instanceof ConstantClass)) {
         this.constraintViolated(
            var1, "Referenced constant should be a CONSTANT_Integer, a CONSTANT_Float, a CONSTANT_String or a CONSTANT_Class, but is '" + var2 + "'."
         );
      }
   }

   @Override
   public void visitLDC2_W(LDC2_W var1) {
      Constant var2 = this.cpg.getConstant(var1.getIndex());
      if (!(var2 instanceof ConstantLong) && !(var2 instanceof ConstantDouble)) {
         this.constraintViolated(var1, "Referenced constant should be a CONSTANT_Integer, a CONSTANT_Float or a CONSTANT_String, but is '" + var2 + "'.");
      }
   }

   @Override
   public void visitLDIV(LDIV var1) {
      if (this.stack().peek() != Type.LONG) {
         this.constraintViolated(var1, "The value at the stack top is not of type 'long', but of type '" + this.stack().peek() + "'.");
      }

      if (this.stack().peek(1) != Type.LONG) {
         this.constraintViolated(var1, "The value at the stack next-to-top is not of type 'long', but of type '" + this.stack().peek(1) + "'.");
      }
   }

   @Override
   public void visitLLOAD(LLOAD var1) {
   }

   @Override
   public void visitLMUL(LMUL var1) {
      if (this.stack().peek() != Type.LONG) {
         this.constraintViolated(var1, "The value at the stack top is not of type 'long', but of type '" + this.stack().peek() + "'.");
      }

      if (this.stack().peek(1) != Type.LONG) {
         this.constraintViolated(var1, "The value at the stack next-to-top is not of type 'long', but of type '" + this.stack().peek(1) + "'.");
      }
   }

   @Override
   public void visitLNEG(LNEG var1) {
      if (this.stack().peek() != Type.LONG) {
         this.constraintViolated(var1, "The value at the stack top is not of type 'long', but of type '" + this.stack().peek() + "'.");
      }
   }

   @Override
   public void visitLoadClass(LoadClass var1) {
      ObjectType var2 = var1.getLoadClassType(this.cpg);
      if (var2 != null) {
         Verifier var3 = VerifierFactory.getVerifier(var2.getClassName());
         VerificationResult var4 = var3.doPass2();
         if (var4.getStatus() != 1) {
            this.constraintViolated(
               (Instruction)var1,
               "Class '" + var1.getLoadClassType(this.cpg).getClassName() + "' is referenced, but cannot be loaded and resolved: '" + var4 + "'."
            );
         }
      }
   }

   @Override
   public void visitLoadInstruction(LoadInstruction var1) {
      if (this.locals().get(var1.getIndex()) == Type.UNKNOWN) {
         this.constraintViolated(var1, "Read-Access on local variable " + var1.getIndex() + " with unknown content.");
      }

      if (var1.getType(this.cpg).getSize() == 2 && this.locals().get(var1.getIndex() + 1) != Type.UNKNOWN) {
         this.constraintViolated(
            var1,
            "Reading a two-locals value from local variables " + var1.getIndex() + " and " + (var1.getIndex() + 1) + " where the latter one is destroyed."
         );
      }

      if (!(var1 instanceof ALOAD)) {
         if (this.locals().get(var1.getIndex()) != var1.getType(this.cpg)) {
            this.constraintViolated(
               var1,
               "Local Variable type and LOADing Instruction type mismatch: Local Variable: '"
                  + this.locals().get(var1.getIndex())
                  + "'; Instruction type: '"
                  + var1.getType(this.cpg)
                  + "'."
            );
         }
      } else if (!(this.locals().get(var1.getIndex()) instanceof ReferenceType)) {
         this.constraintViolated(
            var1,
            "Local Variable type and LOADing Instruction type mismatch: Local Variable: '"
               + this.locals().get(var1.getIndex())
               + "'; Instruction expects a ReferenceType."
         );
      }

      if (this.stack().maxStack() - this.stack().slotsUsed() < var1.getType(this.cpg).getSize()) {
         this.constraintViolated(var1, "Not enough free stack slots to load a '" + var1.getType(this.cpg) + "' onto the OperandStack.");
      }
   }

   @Override
   public void visitLocalVariableInstruction(LocalVariableInstruction var1) {
      if (this.locals().maxLocals() <= (var1.getType(this.cpg).getSize() == 1 ? var1.getIndex() : var1.getIndex() + 1)) {
         this.constraintViolated(var1, "The 'index' is not a valid index into the local variable array.");
      }
   }

   @Override
   public void visitLOOKUPSWITCH(LOOKUPSWITCH var1) {
      if (this.stack().peek() != Type.INT) {
         this.constraintViolated(var1, "The value at the stack top is not of type 'int', but of type '" + this.stack().peek() + "'.");
      }
   }

   @Override
   public void visitLOR(LOR var1) {
      if (this.stack().peek() != Type.LONG) {
         this.constraintViolated(var1, "The value at the stack top is not of type 'long', but of type '" + this.stack().peek() + "'.");
      }

      if (this.stack().peek(1) != Type.LONG) {
         this.constraintViolated(var1, "The value at the stack next-to-top is not of type 'long', but of type '" + this.stack().peek(1) + "'.");
      }
   }

   @Override
   public void visitLREM(LREM var1) {
      if (this.stack().peek() != Type.LONG) {
         this.constraintViolated(var1, "The value at the stack top is not of type 'long', but of type '" + this.stack().peek() + "'.");
      }

      if (this.stack().peek(1) != Type.LONG) {
         this.constraintViolated(var1, "The value at the stack next-to-top is not of type 'long', but of type '" + this.stack().peek(1) + "'.");
      }
   }

   @Override
   public void visitLRETURN(LRETURN var1) {
      if (this.stack().peek() != Type.LONG) {
         this.constraintViolated(var1, "The value at the stack top is not of type 'long', but of type '" + this.stack().peek() + "'.");
      }
   }

   @Override
   public void visitLSHL(LSHL var1) {
      if (this.stack().peek() != Type.INT) {
         this.constraintViolated(var1, "The value at the stack top is not of type 'int', but of type '" + this.stack().peek() + "'.");
      }

      if (this.stack().peek(1) != Type.LONG) {
         this.constraintViolated(var1, "The value at the stack next-to-top is not of type 'long', but of type '" + this.stack().peek(1) + "'.");
      }
   }

   @Override
   public void visitLSHR(LSHR var1) {
      if (this.stack().peek() != Type.INT) {
         this.constraintViolated(var1, "The value at the stack top is not of type 'int', but of type '" + this.stack().peek() + "'.");
      }

      if (this.stack().peek(1) != Type.LONG) {
         this.constraintViolated(var1, "The value at the stack next-to-top is not of type 'long', but of type '" + this.stack().peek(1) + "'.");
      }
   }

   @Override
   public void visitLSTORE(LSTORE var1) {
   }

   @Override
   public void visitLSUB(LSUB var1) {
      if (this.stack().peek() != Type.LONG) {
         this.constraintViolated(var1, "The value at the stack top is not of type 'long', but of type '" + this.stack().peek() + "'.");
      }

      if (this.stack().peek(1) != Type.LONG) {
         this.constraintViolated(var1, "The value at the stack next-to-top is not of type 'long', but of type '" + this.stack().peek(1) + "'.");
      }
   }

   @Override
   public void visitLUSHR(LUSHR var1) {
      if (this.stack().peek() != Type.INT) {
         this.constraintViolated(var1, "The value at the stack top is not of type 'int', but of type '" + this.stack().peek() + "'.");
      }

      if (this.stack().peek(1) != Type.LONG) {
         this.constraintViolated(var1, "The value at the stack next-to-top is not of type 'long', but of type '" + this.stack().peek(1) + "'.");
      }
   }

   @Override
   public void visitLXOR(LXOR var1) {
      if (this.stack().peek() != Type.LONG) {
         this.constraintViolated(var1, "The value at the stack top is not of type 'long', but of type '" + this.stack().peek() + "'.");
      }

      if (this.stack().peek(1) != Type.LONG) {
         this.constraintViolated(var1, "The value at the stack next-to-top is not of type 'long', but of type '" + this.stack().peek(1) + "'.");
      }
   }

   @Override
   public void visitMONITORENTER(MONITORENTER var1) {
      if (!(this.stack().peek() instanceof ReferenceType)) {
         this.constraintViolated(var1, "The stack top should be of a ReferenceType, but is '" + this.stack().peek() + "'.");
      }
   }

   @Override
   public void visitMONITOREXIT(MONITOREXIT var1) {
      if (!(this.stack().peek() instanceof ReferenceType)) {
         this.constraintViolated(var1, "The stack top should be of a ReferenceType, but is '" + this.stack().peek() + "'.");
      }
   }

   @Override
   public void visitMULTIANEWARRAY(MULTIANEWARRAY var1) {
      short var2 = var1.getDimensions();

      for (int var3 = 0; var3 < var2; var3++) {
         if (this.stack().peek(var3) != Type.INT) {
            this.constraintViolated(var1, "The '" + var2 + "' upper stack types should be 'int' but aren't.");
         }
      }
   }

   @Override
   public void visitNEW(NEW var1) {
      Type var2 = var1.getType(this.cpg);
      if (!(var2 instanceof ReferenceType)) {
         throw new AssertionViolatedException("NEW.getType() returning a non-reference type?!");
      }

      if (!(var2 instanceof ObjectType)) {
         this.constraintViolated(var1, "Expecting a class type (ObjectType) to work on. Found: '" + var2 + "'.");
      }

      ObjectType var3 = (ObjectType)var2;

      try {
         if (!var3.referencesClassExact()) {
            this.constraintViolated(var1, "Expecting a class type (ObjectType) to work on. Found: '" + var3 + "'.");
         }
      } catch (ClassNotFoundException var5) {
         this.constraintViolated(var1, "Expecting a class type (ObjectType) to work on. Found: '" + var3 + "'. which threw " + var5);
      }
   }

   @Override
   public void visitNEWARRAY(NEWARRAY var1) {
      if (this.stack().peek() != Type.INT) {
         this.constraintViolated(var1, "The value at the stack top is not of type 'int', but of type '" + this.stack().peek() + "'.");
      }
   }

   @Override
   public void visitNOP(NOP var1) {
   }

   @Override
   public void visitPOP(POP var1) {
      if (this.stack().peek().getSize() != 1) {
         this.constraintViolated(
            var1, "Stack top size should be 1 but stack top is '" + this.stack().peek() + "' of size '" + this.stack().peek().getSize() + "'."
         );
      }
   }

   @Override
   public void visitPOP2(POP2 var1) {
      if (this.stack().peek().getSize() != 2) {
         this.constraintViolated(
            var1, "Stack top size should be 2 but stack top is '" + this.stack().peek() + "' of size '" + this.stack().peek().getSize() + "'."
         );
      }
   }

   @Override
   public void visitPUTFIELD(PUTFIELD var1) {
      try {
         Type var2 = this.stack().peek(1);
         if (!(var2 instanceof ObjectType) && var2 != Type.NULL) {
            this.constraintViolated(var1, "Stack next-to-top should be an object reference that's not an array reference, but is '" + var2 + "'.");
         }

         Field var3 = this.visitFieldInstructionInternals(var1);
         if (var3.isProtected()) {
            ObjectType var4 = this.getObjectType(var1);
            ObjectType var5 = ObjectType.getInstance(this.mg.getClassName());
            if (var4.equals(var5) || var5.subclassOf(var4)) {
               Type var6 = this.stack().peek(1);
               if (var6 == Type.NULL) {
                  return;
               }

               if (!(var6 instanceof ObjectType)) {
                  this.constraintViolated(var1, "The 'objectref' must refer to an object that's not an array. Found instead: '" + var6 + "'.");
               }

               ObjectType var7 = (ObjectType)var6;
               if (!var7.equals(var5) && !var7.subclassOf(var5)) {
                  this.constraintViolated(
                     var1,
                     "The referenced field has the ACC_PROTECTED modifier, and it's a member of the current class or a superclass of the current class. However, the referenced object type '"
                        + this.stack().peek()
                        + "' is not the current class or a subclass of the current class."
                  );
               }
            }
         }

         if (var3.isStatic()) {
            this.constraintViolated(var1, "Referenced field '" + var3 + "' is static which it shouldn't be.");
         }
      } catch (ClassNotFoundException var8) {
         throw new AssertionViolatedException("Missing class: " + var8, var8);
      }
   }

   @Override
   public void visitPUTSTATIC(PUTSTATIC var1) {
      try {
         this.visitFieldInstructionInternals(var1);
      } catch (ClassNotFoundException var3) {
         throw new AssertionViolatedException("Missing class: " + var3, var3);
      }
   }

   @Override
   public void visitRET(RET var1) {
      if (!(this.locals().get(var1.getIndex()) instanceof ReturnaddressType)) {
         this.constraintViolated(var1, "Expecting a ReturnaddressType in local variable " + var1.getIndex() + ".");
      }

      if (this.locals().get(var1.getIndex()) == ReturnaddressType.NO_TARGET) {
         throw new AssertionViolatedException("RET expecting a target!");
      }
   }

   @Override
   public void visitRETURN(RETURN var1) {
      if (this.mg.getName().equals("<init>") && Frame.getThis() != null && !this.mg.getClassName().equals(Type.OBJECT.getClassName())) {
         this.constraintViolated(var1, "Leaving a constructor that itself did not call a constructor.");
      }
   }

   @Override
   public void visitReturnInstruction(ReturnInstruction var1) {
      Type var2 = this.mg.getType();
      if (var2 == Type.BOOLEAN || var2 == Type.BYTE || var2 == Type.SHORT || var2 == Type.CHAR) {
         var2 = Type.INT;
      }

      if (var1 instanceof RETURN) {
         if (var2 == Type.VOID) {
            return;
         }

         this.constraintViolated(var1, "RETURN instruction in non-void method.");
      }

      if (var1 instanceof ARETURN) {
         if (var2 == Type.VOID) {
            this.constraintViolated(var1, "ARETURN instruction in void method.");
         }

         if (this.stack().peek() == Type.NULL) {
            return;
         }

         if (!(this.stack().peek() instanceof ReferenceType)) {
            this.constraintViolated(var1, "Reference type expected on top of stack, but is: '" + this.stack().peek() + "'.");
         }

         this.referenceTypeIsInitialized(var1, (ReferenceType)this.stack().peek());
      } else if (!var2.equals(this.stack().peek())) {
         this.constraintViolated(
            var1,
            "Current method has return type of '"
               + this.mg.getType()
               + "' expecting a '"
               + var2
               + "' on top of the stack. But stack top is a '"
               + this.stack().peek()
               + "'."
         );
      }
   }

   @Override
   public void visitSALOAD(SALOAD var1) {
      this.indexOfInt(var1, this.stack().peek());
      if (this.stack().peek(1) != Type.NULL) {
         if (!(this.stack().peek(1) instanceof ArrayType)) {
            this.constraintViolated(var1, "Stack next-to-top must be of type short[] but is '" + this.stack().peek(1) + "'.");
         }

         Type var2 = ((ArrayType)this.stack().peek(1)).getBasicType();
         if (var2 != Type.SHORT) {
            this.constraintViolated(var1, "Stack next-to-top must be of type short[] but is '" + this.stack().peek(1) + "'.");
         }
      }
   }

   @Override
   public void visitSASTORE(SASTORE var1) {
      if (this.stack().peek() != Type.INT) {
         this.constraintViolated(var1, "The value at the stack top is not of type 'int', but of type '" + this.stack().peek() + "'.");
      }

      this.indexOfInt(var1, this.stack().peek(1));
      if (this.stack().peek(2) != Type.NULL) {
         if (!(this.stack().peek(2) instanceof ArrayType)) {
            this.constraintViolated(var1, "Stack next-to-next-to-top must be of type short[] but is '" + this.stack().peek(2) + "'.");
         }

         Type var2 = ((ArrayType)this.stack().peek(2)).getBasicType();
         if (var2 != Type.SHORT) {
            this.constraintViolated(var1, "Stack next-to-next-to-top must be of type short[] but is '" + this.stack().peek(2) + "'.");
         }
      }
   }

   @Override
   public void visitSIPUSH(SIPUSH var1) {
   }

   @Override
   public void visitStackConsumer(StackConsumer var1) {
      this._visitStackAccessor((Instruction)var1);
   }

   @Override
   public void visitStackInstruction(StackInstruction var1) {
      this._visitStackAccessor(var1);
   }

   @Override
   public void visitStackProducer(StackProducer var1) {
      this._visitStackAccessor((Instruction)var1);
   }

   @Override
   public void visitStoreInstruction(StoreInstruction var1) {
      if (this.stack().isEmpty()) {
         this.constraintViolated(var1, "Cannot STORE: Stack to read from is empty.");
      }

      if (!(var1 instanceof ASTORE)) {
         if (this.stack().peek() != var1.getType(this.cpg)) {
            this.constraintViolated(
               var1,
               "Stack top type and STOREing Instruction type mismatch: Stack top: '"
                  + this.stack().peek()
                  + "'; Instruction type: '"
                  + var1.getType(this.cpg)
                  + "'."
            );
         }
      } else {
         Type var2 = this.stack().peek();
         if (!(var2 instanceof ReferenceType) && !(var2 instanceof ReturnaddressType)) {
            this.constraintViolated(
               var1,
               "Stack top type and STOREing Instruction type mismatch: Stack top: '"
                  + this.stack().peek()
                  + "'; Instruction expects a ReferenceType or a ReturnadressType."
            );
         }
      }
   }

   @Override
   public void visitSWAP(SWAP var1) {
      if (this.stack().peek().getSize() != 1) {
         this.constraintViolated(var1, "The value at the stack top is not of size '1', but of size '" + this.stack().peek().getSize() + "'.");
      }

      if (this.stack().peek(1).getSize() != 1) {
         this.constraintViolated(var1, "The value at the stack next-to-top is not of size '1', but of size '" + this.stack().peek(1).getSize() + "'.");
      }
   }

   @Override
   public void visitTABLESWITCH(TABLESWITCH var1) {
      this.indexOfInt(var1, this.stack().peek());
   }
}
