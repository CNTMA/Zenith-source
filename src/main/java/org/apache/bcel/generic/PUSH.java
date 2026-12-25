package org.apache.bcel.generic;

import java.util.Objects;

public final class PUSH implements CompoundInstruction, InstructionConstants, VariableLengthInstruction {
   private final Instruction instruction;

   public PUSH(ConstantPoolGen var1, boolean var2) {
      Objects.requireNonNull(var1, "cp");
      this.instruction = InstructionConst.getInstruction(3 + (var2 ? 1 : 0));
   }

   public PUSH(ConstantPoolGen var1, Boolean var2) {
      this(var1, var2.booleanValue());
   }

   public PUSH(ConstantPoolGen var1, Character var2) {
      this(var1, var2.charValue());
   }

   public PUSH(ConstantPoolGen var1, double var2) {
      if (var2 == 0.0) {
         this.instruction = InstructionConst.DCONST_0;
      } else if (var2 == 1.0) {
         this.instruction = InstructionConst.DCONST_1;
      } else {
         this.instruction = new LDC2_W(var1.addDouble(var2));
      }
   }

   public PUSH(ConstantPoolGen var1, float var2) {
      if (var2 == 0.0) {
         this.instruction = InstructionConst.FCONST_0;
      } else if (var2 == 1.0) {
         this.instruction = InstructionConst.FCONST_1;
      } else if (var2 == 2.0) {
         this.instruction = InstructionConst.FCONST_2;
      } else {
         this.instruction = new LDC(var1.addFloat(var2));
      }
   }

   public PUSH(ConstantPoolGen var1, int var2) {
      if (var2 >= -1 && var2 <= 5) {
         this.instruction = InstructionConst.getInstruction(3 + var2);
      } else if (Instruction.isValidByte(var2)) {
         this.instruction = new BIPUSH((byte)var2);
      } else if (Instruction.isValidShort(var2)) {
         this.instruction = new SIPUSH((short)var2);
      } else {
         this.instruction = new LDC(var1.addInteger(var2));
      }
   }

   public PUSH(ConstantPoolGen var1, long var2) {
      if (var2 == 0L) {
         this.instruction = InstructionConst.LCONST_0;
      } else if (var2 == 1L) {
         this.instruction = InstructionConst.LCONST_1;
      } else {
         this.instruction = new LDC2_W(var1.addLong(var2));
      }
   }

   public PUSH(ConstantPoolGen var1, Number var2) {
      if (var2 instanceof Integer || var2 instanceof Short || var2 instanceof Byte) {
         this.instruction = (new PUSH(var1, var2.intValue())).instruction;
      } else if (var2 instanceof Double) {
         this.instruction = (new PUSH(var1, var2.doubleValue())).instruction;
      } else if (var2 instanceof Float) {
         this.instruction = (new PUSH(var1, var2.floatValue())).instruction;
      } else {
         if (!(var2 instanceof Long)) {
            throw new ClassGenException("What's this: " + var2);
         }

         this.instruction = (new PUSH(var1, var2.longValue())).instruction;
      }
   }

   public PUSH(ConstantPoolGen var1, ObjectType var2) {
      if (var2 == null) {
         this.instruction = InstructionConst.ACONST_NULL;
      } else {
         this.instruction = new LDC(var1.addClass(var2));
      }
   }

   public PUSH(ConstantPoolGen var1, String var2) {
      if (var2 == null) {
         this.instruction = InstructionConst.ACONST_NULL;
      } else {
         this.instruction = new LDC(var1.addString(var2));
      }
   }

   public Instruction getInstruction() {
      return this.instruction;
   }

   @Override
   public InstructionList getInstructionList() {
      return new InstructionList(this.instruction);
   }

   @Override
   public String toString() {
      return this.instruction + " (PUSH)";
   }
}
