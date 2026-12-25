package org.apache.bcel.util;

import java.io.PrintWriter;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import org.apache.bcel.Const;
import org.apache.bcel.classfile.Utility;
import org.apache.bcel.generic.AllocationInstruction;
import org.apache.bcel.generic.ArrayInstruction;
import org.apache.bcel.generic.ArrayType;
import org.apache.bcel.generic.BranchHandle;
import org.apache.bcel.generic.BranchInstruction;
import org.apache.bcel.generic.CHECKCAST;
import org.apache.bcel.generic.CPInstruction;
import org.apache.bcel.generic.CodeExceptionGen;
import org.apache.bcel.generic.ConstantPoolGen;
import org.apache.bcel.generic.ConstantPushInstruction;
import org.apache.bcel.generic.EmptyVisitor;
import org.apache.bcel.generic.FieldInstruction;
import org.apache.bcel.generic.IINC;
import org.apache.bcel.generic.INSTANCEOF;
import org.apache.bcel.generic.Instruction;
import org.apache.bcel.generic.InstructionConst;
import org.apache.bcel.generic.InstructionHandle;
import org.apache.bcel.generic.InvokeInstruction;
import org.apache.bcel.generic.LDC;
import org.apache.bcel.generic.LDC2_W;
import org.apache.bcel.generic.LocalVariableInstruction;
import org.apache.bcel.generic.MULTIANEWARRAY;
import org.apache.bcel.generic.MethodGen;
import org.apache.bcel.generic.NEWARRAY;
import org.apache.bcel.generic.ObjectType;
import org.apache.bcel.generic.RET;
import org.apache.bcel.generic.ReturnInstruction;
import org.apache.bcel.generic.Select;
import org.apache.bcel.generic.Type;

class BCELFactory extends EmptyVisitor {
   private static final String CONSTANT_PREFIX = Const.class.getSimpleName() + ".";
   private final MethodGen methodGen;
   private final PrintWriter printWriter;
   private final ConstantPoolGen constantPoolGen;
   private final Map<Instruction, InstructionHandle> branchMap = new HashMap<>();
   private final List<BranchInstruction> branches = new ArrayList<>();

   BCELFactory(MethodGen var1, PrintWriter var2) {
      this.methodGen = var1;
      this.constantPoolGen = var1.getConstantPool();
      this.printWriter = var2;
   }

   private void createConstant(Object var1) {
      String var2 = var1.toString();
      if (var1 instanceof String) {
         var2 = '"' + Utility.convertString(var2) + '"';
      } else if (var1 instanceof Character) {
         var2 = "(char)0x" + Integer.toHexString((Character)var1);
      } else if (var1 instanceof Float) {
         var2 = var2 + "f";
      } else if (var1 instanceof Long) {
         var2 = var2 + "L";
      } else if (var1 instanceof ObjectType) {
         ObjectType var3 = (ObjectType)var1;
         var2 = "new ObjectType(\"" + var3.getClassName() + "\")";
      }

      this.printWriter.println("il.append(new PUSH(_cp, " + var2 + "));");
   }

   public void start() {
      if (!this.methodGen.isAbstract() && !this.methodGen.isNative()) {
         for (InstructionHandle var1 = this.methodGen.getInstructionList().getStart(); var1 != null; var1 = var1.getNext()) {
            Instruction var2 = var1.getInstruction();
            if (var2 instanceof BranchInstruction) {
               this.branchMap.put(var2, var1);
            }

            if (var1.hasTargeters()) {
               if (var2 instanceof BranchInstruction) {
                  this.printWriter.println("    InstructionHandle ih_" + var1.getPosition() + ";");
               } else {
                  this.printWriter.print("    InstructionHandle ih_" + var1.getPosition() + " = ");
               }
            } else {
               this.printWriter.print("    ");
            }

            if (!this.visitInstruction(var2)) {
               var2.accept(this);
            }
         }

         this.updateBranchTargets();
         this.updateExceptionHandlers();
      }
   }

   private void updateBranchTargets() {
      this.branches.forEach(var1 -> {
         BranchHandle var2 = (BranchHandle)this.branchMap.get(var1);
         int var3 = var2.getPosition();
         String var4 = var1.getName() + "_" + var3;
         int var5 = var2.getTarget().getPosition();
         this.printWriter.println("    " + var4 + ".setTarget(ih_" + var5 + ");");
         if (var1 instanceof Select) {
            InstructionHandle[] var6 = ((Select)var1).getTargets();

            for (int var7 = 0; var7 < var6.length; var7++) {
               var5 = var6[var7].getPosition();
               this.printWriter.println("    " + var4 + ".setTarget(" + var7 + ", ih_" + var5 + ");");
            }
         }
      });
   }

   private void updateExceptionHandlers() {
      CodeExceptionGen[] var1 = this.methodGen.getExceptionHandlers();

      for (CodeExceptionGen var5 : var1) {
         String var6 = var5.getCatchType() == null ? "null" : BCELifier.printType(var5.getCatchType());
         this.printWriter
            .println(
               "    method.addExceptionHandler(ih_"
                  + var5.getStartPC().getPosition()
                  + ", ih_"
                  + var5.getEndPC().getPosition()
                  + ", ih_"
                  + var5.getHandlerPC().getPosition()
                  + ", "
                  + var6
                  + ");"
            );
      }
   }

   @Override
   public void visitAllocationInstruction(AllocationInstruction var1) {
      Type var2;
      if (var1 instanceof CPInstruction) {
         var2 = ((CPInstruction)var1).getType(this.constantPoolGen);
      } else {
         var2 = ((NEWARRAY)var1).getType();
      }

      short var3 = ((Instruction)var1).getOpcode();
      short var4 = 1;
      switch (var3) {
         case 187:
            this.printWriter.println("il.append(_factory.createNew(\"" + ((ObjectType)var2).getClassName() + "\"));");
            break;
         case 197:
            var4 = ((MULTIANEWARRAY)var1).getDimensions();
         case 188:
         case 189:
            if (var2 instanceof ArrayType) {
               var2 = ((ArrayType)var2).getBasicType();
            }

            this.printWriter.println("il.append(_factory.createNewArray(" + BCELifier.printType(var2) + ", (short) " + var4 + "));");
            break;
         default:
            throw new IllegalArgumentException("Unhandled opcode: " + var3);
      }
   }

   @Override
   public void visitArrayInstruction(ArrayInstruction var1) {
      short var2 = var1.getOpcode();
      Type var3 = var1.getType(this.constantPoolGen);
      String var4 = var2 < 79 ? "Load" : "Store";
      this.printWriter.println("il.append(_factory.createArray" + var4 + "(" + BCELifier.printType(var3) + "));");
   }

   @Override
   public void visitBranchInstruction(BranchInstruction var1) {
      BranchHandle var2 = (BranchHandle)this.branchMap.get(var1);
      int var3 = var2.getPosition();
      String var4 = var1.getName() + "_" + var3;
      if (var1 instanceof Select) {
         Select var5 = (Select)var1;
         this.branches.add(var1);
         StringBuilder var6 = new StringBuilder("new int[] { ");
         int[] var7 = var5.getMatchs();

         for (int var8 = 0; var8 < var7.length; var8++) {
            var6.append(var7[var8]);
            if (var8 < var7.length - 1) {
               var6.append(", ");
            }
         }

         var6.append(" }");
         this.printWriter.print("Select " + var4 + " = new " + var1.getName().toUpperCase(Locale.ENGLISH) + "(" + var6 + ", new InstructionHandle[] { ");

         for (int var11 = 0; var11 < var7.length; var11++) {
            this.printWriter.print("null");
            if (var11 < var7.length - 1) {
               this.printWriter.print(", ");
            }
         }

         this.printWriter.println(" }, null);");
      } else {
         int var9 = var2.getTarget().getPosition();
         String var10;
         if (var3 > var9) {
            var10 = "ih_" + var9;
         } else {
            this.branches.add(var1);
            var10 = "null";
         }

         this.printWriter
            .println(
               "    BranchInstruction "
                  + var4
                  + " = _factory.createBranchInstruction("
                  + CONSTANT_PREFIX
                  + var1.getName().toUpperCase(Locale.ENGLISH)
                  + ", "
                  + var10
                  + ");"
            );
      }

      if (var2.hasTargeters()) {
         this.printWriter.println("    ih_" + var3 + " = il.append(" + var4 + ");");
      } else {
         this.printWriter.println("    il.append(" + var4 + ");");
      }
   }

   @Override
   public void visitCHECKCAST(CHECKCAST var1) {
      Type var2 = var1.getType(this.constantPoolGen);
      this.printWriter.println("il.append(_factory.createCheckCast(" + BCELifier.printType(var2) + "));");
   }

   @Override
   public void visitConstantPushInstruction(ConstantPushInstruction var1) {
      this.createConstant(var1.getValue());
   }

   @Override
   public void visitFieldInstruction(FieldInstruction var1) {
      short var2 = var1.getOpcode();
      String var3 = var1.getClassName(this.constantPoolGen);
      String var4 = var1.getFieldName(this.constantPoolGen);
      Type var5 = var1.getFieldType(this.constantPoolGen);
      this.printWriter
         .println(
            "il.append(_factory.createFieldAccess(\""
               + var3
               + "\", \""
               + var4
               + "\", "
               + BCELifier.printType(var5)
               + ", "
               + CONSTANT_PREFIX
               + Const.getOpcodeName(var2).toUpperCase(Locale.ENGLISH)
               + "));"
         );
   }

   @Override
   public void visitINSTANCEOF(INSTANCEOF var1) {
      Type var2 = var1.getType(this.constantPoolGen);
      this.printWriter.println("il.append(new INSTANCEOF(_cp.addClass(" + BCELifier.printType(var2) + ")));");
   }

   private boolean visitInstruction(Instruction var1) {
      short var2 = var1.getOpcode();
      if (InstructionConst.getInstruction(var2) != null && !(var1 instanceof ConstantPushInstruction) && !(var1 instanceof ReturnInstruction)) {
         this.printWriter.println("il.append(InstructionConst." + var1.getName().toUpperCase(Locale.ENGLISH) + ");");
         return true;
      } else {
         return false;
      }
   }

   @Override
   public void visitInvokeInstruction(InvokeInstruction var1) {
      short var2 = var1.getOpcode();
      String var3 = var1.getClassName(this.constantPoolGen);
      String var4 = var1.getMethodName(this.constantPoolGen);
      Type var5 = var1.getReturnType(this.constantPoolGen);
      Type[] var6 = var1.getArgumentTypes(this.constantPoolGen);
      this.printWriter
         .println(
            "il.append(_factory.createInvoke(\""
               + var3
               + "\", \""
               + var4
               + "\", "
               + BCELifier.printType(var5)
               + ", "
               + BCELifier.printArgumentTypes(var6)
               + ", "
               + CONSTANT_PREFIX
               + Const.getOpcodeName(var2).toUpperCase(Locale.ENGLISH)
               + "));"
         );
   }

   @Override
   public void visitLDC(LDC var1) {
      this.createConstant(var1.getValue(this.constantPoolGen));
   }

   @Override
   public void visitLDC2_W(LDC2_W var1) {
      this.createConstant(var1.getValue(this.constantPoolGen));
   }

   @Override
   public void visitLocalVariableInstruction(LocalVariableInstruction var1) {
      short var2 = var1.getOpcode();
      Type var3 = var1.getType(this.constantPoolGen);
      if (var2 == 132) {
         this.printWriter.println("il.append(new IINC(" + var1.getIndex() + ", " + ((IINC)var1).getIncrement() + "));");
      } else {
         String var4 = var2 < 54 ? "Load" : "Store";
         this.printWriter.println("il.append(_factory.create" + var4 + "(" + BCELifier.printType(var3) + ", " + var1.getIndex() + "));");
      }
   }

   @Override
   public void visitRET(RET var1) {
      this.printWriter.println("il.append(new RET(" + var1.getIndex() + ")));");
   }

   @Override
   public void visitReturnInstruction(ReturnInstruction var1) {
      Type var2 = var1.getType(this.constantPoolGen);
      this.printWriter.println("il.append(_factory.createReturn(" + BCELifier.printType(var2) + "));");
   }
}
