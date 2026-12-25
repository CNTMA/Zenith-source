package org.apache.bcel.verifier.structurals;

import org.apache.bcel.classfile.Constant;
import org.apache.bcel.classfile.ConstantClass;
import org.apache.bcel.classfile.ConstantDouble;
import org.apache.bcel.classfile.ConstantFloat;
import org.apache.bcel.classfile.ConstantInteger;
import org.apache.bcel.classfile.ConstantLong;
import org.apache.bcel.classfile.ConstantString;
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
import org.apache.bcel.generic.CALOAD;
import org.apache.bcel.generic.CASTORE;
import org.apache.bcel.generic.CHECKCAST;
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
import org.apache.bcel.generic.MONITORENTER;
import org.apache.bcel.generic.MONITOREXIT;
import org.apache.bcel.generic.MULTIANEWARRAY;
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
import org.apache.bcel.generic.ReturnaddressType;
import org.apache.bcel.generic.SALOAD;
import org.apache.bcel.generic.SASTORE;
import org.apache.bcel.generic.SIPUSH;
import org.apache.bcel.generic.SWAP;
import org.apache.bcel.generic.TABLESWITCH;
import org.apache.bcel.generic.Type;

public class ExecutionVisitor extends EmptyVisitor {
   private Frame frame;
   private ConstantPoolGen cpg;

   private LocalVariables locals() {
      return this.frame.getLocals();
   }

   public void setConstantPoolGen(ConstantPoolGen var1) {
      this.cpg = var1;
   }

   public void setFrame(Frame var1) {
      this.frame = var1;
   }

   private OperandStack stack() {
      return this.frame.getStack();
   }

   @Override
   public void visitAALOAD(AALOAD var1) {
      this.stack().pop();
      Type var2 = this.stack().pop();
      if (var2 == Type.NULL) {
         this.stack().push(Type.NULL);
      } else {
         ArrayType var3 = (ArrayType)var2;
         this.stack().push(var3.getElementType());
      }
   }

   @Override
   public void visitAASTORE(AASTORE var1) {
      this.stack().pop(3);
   }

   @Override
   public void visitACONST_NULL(ACONST_NULL var1) {
      this.stack().push(Type.NULL);
   }

   @Override
   public void visitALOAD(ALOAD var1) {
      this.stack().push(this.locals().get(var1.getIndex()));
   }

   @Override
   public void visitANEWARRAY(ANEWARRAY var1) {
      this.stack().pop();
      this.stack().push(new ArrayType(var1.getType(this.cpg), 1));
   }

   @Override
   public void visitARETURN(ARETURN var1) {
      this.stack().pop();
   }

   @Override
   public void visitARRAYLENGTH(ARRAYLENGTH var1) {
      this.stack().pop();
      this.stack().push(Type.INT);
   }

   @Override
   public void visitASTORE(ASTORE var1) {
      this.locals().set(var1.getIndex(), this.stack().pop());
   }

   @Override
   public void visitATHROW(ATHROW var1) {
      Type var2 = this.stack().pop();
      this.stack().clear();
      if (var2.equals(Type.NULL)) {
         this.stack().push(Type.getType("Ljava/lang/NullPointerException;"));
      } else {
         this.stack().push(var2);
      }
   }

   @Override
   public void visitBALOAD(BALOAD var1) {
      this.stack().pop(2);
      this.stack().push(Type.INT);
   }

   @Override
   public void visitBASTORE(BASTORE var1) {
      this.stack().pop(3);
   }

   @Override
   public void visitBIPUSH(BIPUSH var1) {
      this.stack().push(Type.INT);
   }

   @Override
   public void visitCALOAD(CALOAD var1) {
      this.stack().pop(2);
      this.stack().push(Type.INT);
   }

   @Override
   public void visitCASTORE(CASTORE var1) {
      this.stack().pop(3);
   }

   @Override
   public void visitCHECKCAST(CHECKCAST var1) {
      this.stack().pop();
      this.stack().push(var1.getType(this.cpg));
   }

   @Override
   public void visitD2F(D2F var1) {
      this.stack().pop();
      this.stack().push(Type.FLOAT);
   }

   @Override
   public void visitD2I(D2I var1) {
      this.stack().pop();
      this.stack().push(Type.INT);
   }

   @Override
   public void visitD2L(D2L var1) {
      this.stack().pop();
      this.stack().push(Type.LONG);
   }

   @Override
   public void visitDADD(DADD var1) {
      this.stack().pop(2);
      this.stack().push(Type.DOUBLE);
   }

   @Override
   public void visitDALOAD(DALOAD var1) {
      this.stack().pop(2);
      this.stack().push(Type.DOUBLE);
   }

   @Override
   public void visitDASTORE(DASTORE var1) {
      this.stack().pop(3);
   }

   @Override
   public void visitDCMPG(DCMPG var1) {
      this.stack().pop(2);
      this.stack().push(Type.INT);
   }

   @Override
   public void visitDCMPL(DCMPL var1) {
      this.stack().pop(2);
      this.stack().push(Type.INT);
   }

   @Override
   public void visitDCONST(DCONST var1) {
      this.stack().push(Type.DOUBLE);
   }

   @Override
   public void visitDDIV(DDIV var1) {
      this.stack().pop(2);
      this.stack().push(Type.DOUBLE);
   }

   @Override
   public void visitDLOAD(DLOAD var1) {
      this.stack().push(Type.DOUBLE);
   }

   @Override
   public void visitDMUL(DMUL var1) {
      this.stack().pop(2);
      this.stack().push(Type.DOUBLE);
   }

   @Override
   public void visitDNEG(DNEG var1) {
      this.stack().pop();
      this.stack().push(Type.DOUBLE);
   }

   @Override
   public void visitDREM(DREM var1) {
      this.stack().pop(2);
      this.stack().push(Type.DOUBLE);
   }

   @Override
   public void visitDRETURN(DRETURN var1) {
      this.stack().pop();
   }

   @Override
   public void visitDSTORE(DSTORE var1) {
      this.locals().set(var1.getIndex(), this.stack().pop());
      this.locals().set(var1.getIndex() + 1, Type.UNKNOWN);
   }

   @Override
   public void visitDSUB(DSUB var1) {
      this.stack().pop(2);
      this.stack().push(Type.DOUBLE);
   }

   @Override
   public void visitDUP(DUP var1) {
      Type var2 = this.stack().pop();
      this.stack().push(var2);
      this.stack().push(var2);
   }

   @Override
   public void visitDUP_X1(DUP_X1 var1) {
      Type var2 = this.stack().pop();
      Type var3 = this.stack().pop();
      this.stack().push(var2);
      this.stack().push(var3);
      this.stack().push(var2);
   }

   @Override
   public void visitDUP_X2(DUP_X2 var1) {
      Type var2 = this.stack().pop();
      Type var3 = this.stack().pop();
      if (var3.getSize() == 2) {
         this.stack().push(var2);
      } else {
         Type var4 = this.stack().pop();
         this.stack().push(var2);
         this.stack().push(var4);
      }

      this.stack().push(var3);
      this.stack().push(var2);
   }

   @Override
   public void visitDUP2(DUP2 var1) {
      Type var2 = this.stack().pop();
      if (var2.getSize() == 2) {
         this.stack().push(var2);
      } else {
         Type var3 = this.stack().pop();
         this.stack().push(var3);
         this.stack().push(var2);
         this.stack().push(var3);
      }

      this.stack().push(var2);
   }

   @Override
   public void visitDUP2_X1(DUP2_X1 var1) {
      Type var2 = this.stack().pop();
      if (var2.getSize() == 2) {
         Type var3 = this.stack().pop();
         this.stack().push(var2);
         this.stack().push(var3);
      } else {
         Type var5 = this.stack().pop();
         Type var4 = this.stack().pop();
         this.stack().push(var5);
         this.stack().push(var2);
         this.stack().push(var4);
         this.stack().push(var5);
      }

      this.stack().push(var2);
   }

   @Override
   public void visitDUP2_X2(DUP2_X2 var1) {
      Type var2 = this.stack().pop();
      if (var2.getSize() == 2) {
         Type var3 = this.stack().pop();
         if (var3.getSize() == 2) {
            this.stack().push(var2);
         } else {
            Type var4 = this.stack().pop();
            this.stack().push(var2);
            this.stack().push(var4);
         }

         this.stack().push(var3);
         this.stack().push(var2);
      } else {
         Type var6 = this.stack().pop();
         Type var7 = this.stack().pop();
         if (var7.getSize() == 2) {
            this.stack().push(var6);
            this.stack().push(var2);
         } else {
            Type var5 = this.stack().pop();
            this.stack().push(var6);
            this.stack().push(var2);
            this.stack().push(var5);
         }

         this.stack().push(var7);
         this.stack().push(var6);
         this.stack().push(var2);
      }
   }

   @Override
   public void visitF2D(F2D var1) {
      this.stack().pop();
      this.stack().push(Type.DOUBLE);
   }

   @Override
   public void visitF2I(F2I var1) {
      this.stack().pop();
      this.stack().push(Type.INT);
   }

   @Override
   public void visitF2L(F2L var1) {
      this.stack().pop();
      this.stack().push(Type.LONG);
   }

   @Override
   public void visitFADD(FADD var1) {
      this.stack().pop(2);
      this.stack().push(Type.FLOAT);
   }

   @Override
   public void visitFALOAD(FALOAD var1) {
      this.stack().pop(2);
      this.stack().push(Type.FLOAT);
   }

   @Override
   public void visitFASTORE(FASTORE var1) {
      this.stack().pop(3);
   }

   @Override
   public void visitFCMPG(FCMPG var1) {
      this.stack().pop(2);
      this.stack().push(Type.INT);
   }

   @Override
   public void visitFCMPL(FCMPL var1) {
      this.stack().pop(2);
      this.stack().push(Type.INT);
   }

   @Override
   public void visitFCONST(FCONST var1) {
      this.stack().push(Type.FLOAT);
   }

   @Override
   public void visitFDIV(FDIV var1) {
      this.stack().pop(2);
      this.stack().push(Type.FLOAT);
   }

   @Override
   public void visitFLOAD(FLOAD var1) {
      this.stack().push(Type.FLOAT);
   }

   @Override
   public void visitFMUL(FMUL var1) {
      this.stack().pop(2);
      this.stack().push(Type.FLOAT);
   }

   @Override
   public void visitFNEG(FNEG var1) {
      this.stack().pop();
      this.stack().push(Type.FLOAT);
   }

   @Override
   public void visitFREM(FREM var1) {
      this.stack().pop(2);
      this.stack().push(Type.FLOAT);
   }

   @Override
   public void visitFRETURN(FRETURN var1) {
      this.stack().pop();
   }

   @Override
   public void visitFSTORE(FSTORE var1) {
      this.locals().set(var1.getIndex(), this.stack().pop());
   }

   @Override
   public void visitFSUB(FSUB var1) {
      this.stack().pop(2);
      this.stack().push(Type.FLOAT);
   }

   @Override
   public void visitGETFIELD(GETFIELD var1) {
      this.stack().pop();
      Type var2 = var1.getFieldType(this.cpg);
      if (var2.equals(Type.BOOLEAN) || var2.equals(Type.CHAR) || var2.equals(Type.BYTE) || var2.equals(Type.SHORT)) {
         var2 = Type.INT;
      }

      this.stack().push(var2);
   }

   @Override
   public void visitGETSTATIC(GETSTATIC var1) {
      Type var2 = var1.getFieldType(this.cpg);
      if (var2.equals(Type.BOOLEAN) || var2.equals(Type.CHAR) || var2.equals(Type.BYTE) || var2.equals(Type.SHORT)) {
         var2 = Type.INT;
      }

      this.stack().push(var2);
   }

   @Override
   public void visitGOTO(GOTO var1) {
   }

   @Override
   public void visitGOTO_W(GOTO_W var1) {
   }

   @Override
   public void visitI2B(I2B var1) {
      this.stack().pop();
      this.stack().push(Type.INT);
   }

   @Override
   public void visitI2C(I2C var1) {
      this.stack().pop();
      this.stack().push(Type.INT);
   }

   @Override
   public void visitI2D(I2D var1) {
      this.stack().pop();
      this.stack().push(Type.DOUBLE);
   }

   @Override
   public void visitI2F(I2F var1) {
      this.stack().pop();
      this.stack().push(Type.FLOAT);
   }

   @Override
   public void visitI2L(I2L var1) {
      this.stack().pop();
      this.stack().push(Type.LONG);
   }

   @Override
   public void visitI2S(I2S var1) {
      this.stack().pop();
      this.stack().push(Type.INT);
   }

   @Override
   public void visitIADD(IADD var1) {
      this.stack().pop(2);
      this.stack().push(Type.INT);
   }

   @Override
   public void visitIALOAD(IALOAD var1) {
      this.stack().pop(2);
      this.stack().push(Type.INT);
   }

   @Override
   public void visitIAND(IAND var1) {
      this.stack().pop(2);
      this.stack().push(Type.INT);
   }

   @Override
   public void visitIASTORE(IASTORE var1) {
      this.stack().pop(3);
   }

   @Override
   public void visitICONST(ICONST var1) {
      this.stack().push(Type.INT);
   }

   @Override
   public void visitIDIV(IDIV var1) {
      this.stack().pop(2);
      this.stack().push(Type.INT);
   }

   @Override
   public void visitIF_ACMPEQ(IF_ACMPEQ var1) {
      this.stack().pop(2);
   }

   @Override
   public void visitIF_ACMPNE(IF_ACMPNE var1) {
      this.stack().pop(2);
   }

   @Override
   public void visitIF_ICMPEQ(IF_ICMPEQ var1) {
      this.stack().pop(2);
   }

   @Override
   public void visitIF_ICMPGE(IF_ICMPGE var1) {
      this.stack().pop(2);
   }

   @Override
   public void visitIF_ICMPGT(IF_ICMPGT var1) {
      this.stack().pop(2);
   }

   @Override
   public void visitIF_ICMPLE(IF_ICMPLE var1) {
      this.stack().pop(2);
   }

   @Override
   public void visitIF_ICMPLT(IF_ICMPLT var1) {
      this.stack().pop(2);
   }

   @Override
   public void visitIF_ICMPNE(IF_ICMPNE var1) {
      this.stack().pop(2);
   }

   @Override
   public void visitIFEQ(IFEQ var1) {
      this.stack().pop();
   }

   @Override
   public void visitIFGE(IFGE var1) {
      this.stack().pop();
   }

   @Override
   public void visitIFGT(IFGT var1) {
      this.stack().pop();
   }

   @Override
   public void visitIFLE(IFLE var1) {
      this.stack().pop();
   }

   @Override
   public void visitIFLT(IFLT var1) {
      this.stack().pop();
   }

   @Override
   public void visitIFNE(IFNE var1) {
      this.stack().pop();
   }

   @Override
   public void visitIFNONNULL(IFNONNULL var1) {
      this.stack().pop();
   }

   @Override
   public void visitIFNULL(IFNULL var1) {
      this.stack().pop();
   }

   @Override
   public void visitIINC(IINC var1) {
   }

   @Override
   public void visitILOAD(ILOAD var1) {
      this.stack().push(Type.INT);
   }

   @Override
   public void visitIMUL(IMUL var1) {
      this.stack().pop(2);
      this.stack().push(Type.INT);
   }

   @Override
   public void visitINEG(INEG var1) {
      this.stack().pop();
      this.stack().push(Type.INT);
   }

   @Override
   public void visitINSTANCEOF(INSTANCEOF var1) {
      this.stack().pop();
      this.stack().push(Type.INT);
   }

   private void visitInvokedInternals(InvokeInstruction var1) {
      this.stack().pop(var1.getArgumentTypes(this.cpg).length);
      if (var1.getReturnType(this.cpg) != Type.VOID) {
         Type var2 = var1.getReturnType(this.cpg);
         if (var2.equals(Type.BOOLEAN) || var2.equals(Type.CHAR) || var2.equals(Type.BYTE) || var2.equals(Type.SHORT)) {
            var2 = Type.INT;
         }

         this.stack().push(var2);
      }
   }

   @Override
   public void visitINVOKEDYNAMIC(INVOKEDYNAMIC var1) {
      this.visitInvokedInternals(var1);
   }

   @Override
   public void visitINVOKEINTERFACE(INVOKEINTERFACE var1) {
      this.stack().pop();
      this.stack().pop(var1.getArgumentTypes(this.cpg).length);
      if (var1.getReturnType(this.cpg) != Type.VOID) {
         Type var2 = var1.getReturnType(this.cpg);
         if (var2.equals(Type.BOOLEAN) || var2.equals(Type.CHAR) || var2.equals(Type.BYTE) || var2.equals(Type.SHORT)) {
            var2 = Type.INT;
         }

         this.stack().push(var2);
      }
   }

   @Override
   public void visitINVOKESPECIAL(INVOKESPECIAL var1) {
      if (var1.getMethodName(this.cpg).equals("<init>")) {
         UninitializedObjectType var2 = (UninitializedObjectType)this.stack().peek(var1.getArgumentTypes(this.cpg).length);
         if (var2 == Frame.getThis()) {
            Frame.setThis(null);
         }

         this.stack().initializeObject(var2);
         this.locals().initializeObject(var2);
      }

      this.stack().pop();
      this.stack().pop(var1.getArgumentTypes(this.cpg).length);
      if (var1.getReturnType(this.cpg) != Type.VOID) {
         Type var3 = var1.getReturnType(this.cpg);
         if (var3.equals(Type.BOOLEAN) || var3.equals(Type.CHAR) || var3.equals(Type.BYTE) || var3.equals(Type.SHORT)) {
            var3 = Type.INT;
         }

         this.stack().push(var3);
      }
   }

   @Override
   public void visitINVOKESTATIC(INVOKESTATIC var1) {
      this.visitInvokedInternals(var1);
   }

   @Override
   public void visitINVOKEVIRTUAL(INVOKEVIRTUAL var1) {
      this.stack().pop();
      this.stack().pop(var1.getArgumentTypes(this.cpg).length);
      if (var1.getReturnType(this.cpg) != Type.VOID) {
         Type var2 = var1.getReturnType(this.cpg);
         if (var2.equals(Type.BOOLEAN) || var2.equals(Type.CHAR) || var2.equals(Type.BYTE) || var2.equals(Type.SHORT)) {
            var2 = Type.INT;
         }

         this.stack().push(var2);
      }
   }

   @Override
   public void visitIOR(IOR var1) {
      this.stack().pop(2);
      this.stack().push(Type.INT);
   }

   @Override
   public void visitIREM(IREM var1) {
      this.stack().pop(2);
      this.stack().push(Type.INT);
   }

   @Override
   public void visitIRETURN(IRETURN var1) {
      this.stack().pop();
   }

   @Override
   public void visitISHL(ISHL var1) {
      this.stack().pop(2);
      this.stack().push(Type.INT);
   }

   @Override
   public void visitISHR(ISHR var1) {
      this.stack().pop(2);
      this.stack().push(Type.INT);
   }

   @Override
   public void visitISTORE(ISTORE var1) {
      this.locals().set(var1.getIndex(), this.stack().pop());
   }

   @Override
   public void visitISUB(ISUB var1) {
      this.stack().pop(2);
      this.stack().push(Type.INT);
   }

   @Override
   public void visitIUSHR(IUSHR var1) {
      this.stack().pop(2);
      this.stack().push(Type.INT);
   }

   @Override
   public void visitIXOR(IXOR var1) {
      this.stack().pop(2);
      this.stack().push(Type.INT);
   }

   @Override
   public void visitJSR(JSR var1) {
      this.stack().push(new ReturnaddressType(var1.physicalSuccessor()));
   }

   @Override
   public void visitJSR_W(JSR_W var1) {
      this.stack().push(new ReturnaddressType(var1.physicalSuccessor()));
   }

   @Override
   public void visitL2D(L2D var1) {
      this.stack().pop();
      this.stack().push(Type.DOUBLE);
   }

   @Override
   public void visitL2F(L2F var1) {
      this.stack().pop();
      this.stack().push(Type.FLOAT);
   }

   @Override
   public void visitL2I(L2I var1) {
      this.stack().pop();
      this.stack().push(Type.INT);
   }

   @Override
   public void visitLADD(LADD var1) {
      this.stack().pop(2);
      this.stack().push(Type.LONG);
   }

   @Override
   public void visitLALOAD(LALOAD var1) {
      this.stack().pop(2);
      this.stack().push(Type.LONG);
   }

   @Override
   public void visitLAND(LAND var1) {
      this.stack().pop(2);
      this.stack().push(Type.LONG);
   }

   @Override
   public void visitLASTORE(LASTORE var1) {
      this.stack().pop(3);
   }

   @Override
   public void visitLCMP(LCMP var1) {
      this.stack().pop(2);
      this.stack().push(Type.INT);
   }

   @Override
   public void visitLCONST(LCONST var1) {
      this.stack().push(Type.LONG);
   }

   @Override
   public void visitLDC(LDC var1) {
      Constant var2 = this.cpg.getConstant(var1.getIndex());
      if (var2 instanceof ConstantInteger) {
         this.stack().push(Type.INT);
      }

      if (var2 instanceof ConstantFloat) {
         this.stack().push(Type.FLOAT);
      }

      if (var2 instanceof ConstantString) {
         this.stack().push(Type.STRING);
      }

      if (var2 instanceof ConstantClass) {
         this.stack().push(Type.CLASS);
      }
   }

   public void visitLDC_W(LDC_W var1) {
      Constant var2 = this.cpg.getConstant(var1.getIndex());
      if (var2 instanceof ConstantInteger) {
         this.stack().push(Type.INT);
      }

      if (var2 instanceof ConstantFloat) {
         this.stack().push(Type.FLOAT);
      }

      if (var2 instanceof ConstantString) {
         this.stack().push(Type.STRING);
      }

      if (var2 instanceof ConstantClass) {
         this.stack().push(Type.CLASS);
      }
   }

   @Override
   public void visitLDC2_W(LDC2_W var1) {
      Constant var2 = this.cpg.getConstant(var1.getIndex());
      if (var2 instanceof ConstantLong) {
         this.stack().push(Type.LONG);
      }

      if (var2 instanceof ConstantDouble) {
         this.stack().push(Type.DOUBLE);
      }
   }

   @Override
   public void visitLDIV(LDIV var1) {
      this.stack().pop(2);
      this.stack().push(Type.LONG);
   }

   @Override
   public void visitLLOAD(LLOAD var1) {
      this.stack().push(this.locals().get(var1.getIndex()));
   }

   @Override
   public void visitLMUL(LMUL var1) {
      this.stack().pop(2);
      this.stack().push(Type.LONG);
   }

   @Override
   public void visitLNEG(LNEG var1) {
      this.stack().pop();
      this.stack().push(Type.LONG);
   }

   @Override
   public void visitLOOKUPSWITCH(LOOKUPSWITCH var1) {
      this.stack().pop();
   }

   @Override
   public void visitLOR(LOR var1) {
      this.stack().pop(2);
      this.stack().push(Type.LONG);
   }

   @Override
   public void visitLREM(LREM var1) {
      this.stack().pop(2);
      this.stack().push(Type.LONG);
   }

   @Override
   public void visitLRETURN(LRETURN var1) {
      this.stack().pop();
   }

   @Override
   public void visitLSHL(LSHL var1) {
      this.stack().pop(2);
      this.stack().push(Type.LONG);
   }

   @Override
   public void visitLSHR(LSHR var1) {
      this.stack().pop(2);
      this.stack().push(Type.LONG);
   }

   @Override
   public void visitLSTORE(LSTORE var1) {
      this.locals().set(var1.getIndex(), this.stack().pop());
      this.locals().set(var1.getIndex() + 1, Type.UNKNOWN);
   }

   @Override
   public void visitLSUB(LSUB var1) {
      this.stack().pop(2);
      this.stack().push(Type.LONG);
   }

   @Override
   public void visitLUSHR(LUSHR var1) {
      this.stack().pop(2);
      this.stack().push(Type.LONG);
   }

   @Override
   public void visitLXOR(LXOR var1) {
      this.stack().pop(2);
      this.stack().push(Type.LONG);
   }

   @Override
   public void visitMONITORENTER(MONITORENTER var1) {
      this.stack().pop();
   }

   @Override
   public void visitMONITOREXIT(MONITOREXIT var1) {
      this.stack().pop();
   }

   @Override
   public void visitMULTIANEWARRAY(MULTIANEWARRAY var1) {
      this.stack().pop(var1.getDimensions());
      this.stack().push(var1.getType(this.cpg));
   }

   @Override
   public void visitNEW(NEW var1) {
      this.stack().push(new UninitializedObjectType((ObjectType)var1.getType(this.cpg)));
   }

   @Override
   public void visitNEWARRAY(NEWARRAY var1) {
      this.stack().pop();
      this.stack().push(var1.getType());
   }

   @Override
   public void visitNOP(NOP var1) {
   }

   @Override
   public void visitPOP(POP var1) {
      this.stack().pop();
   }

   @Override
   public void visitPOP2(POP2 var1) {
      Type var2 = this.stack().pop();
      if (var2.getSize() == 1) {
         this.stack().pop();
      }
   }

   @Override
   public void visitPUTFIELD(PUTFIELD var1) {
      this.stack().pop(2);
   }

   @Override
   public void visitPUTSTATIC(PUTSTATIC var1) {
      this.stack().pop();
   }

   @Override
   public void visitRET(RET var1) {
   }

   @Override
   public void visitRETURN(RETURN var1) {
   }

   @Override
   public void visitSALOAD(SALOAD var1) {
      this.stack().pop(2);
      this.stack().push(Type.INT);
   }

   @Override
   public void visitSASTORE(SASTORE var1) {
      this.stack().pop(3);
   }

   @Override
   public void visitSIPUSH(SIPUSH var1) {
      this.stack().push(Type.INT);
   }

   @Override
   public void visitSWAP(SWAP var1) {
      Type var2 = this.stack().pop();
      Type var3 = this.stack().pop();
      this.stack().push(var2);
      this.stack().push(var3);
   }

   @Override
   public void visitTABLESWITCH(TABLESWITCH var1) {
      this.stack().pop();
   }
}
