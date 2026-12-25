package org.apache.bcel.generic;

public interface InstructionComparator {
   InstructionComparator DEFAULT = (var0, var1) -> {
      if (var0.getOpcode() == var1.getOpcode()) {
         if (var0 instanceof BranchInstruction) {
            return false;
         } else if (var0 instanceof ConstantPushInstruction) {
            return ((ConstantPushInstruction)var0).getValue().equals(((ConstantPushInstruction)var1).getValue());
         } else if (var0 instanceof IndexedInstruction) {
            return ((IndexedInstruction)var0).getIndex() == ((IndexedInstruction)var1).getIndex();
         } else {
            return var0 instanceof NEWARRAY ? ((NEWARRAY)var0).getTypecode() == ((NEWARRAY)var1).getTypecode() : true;
         }
      } else {
         return false;
      }
   };

   boolean equals(Instruction var1, Instruction var2);
}
