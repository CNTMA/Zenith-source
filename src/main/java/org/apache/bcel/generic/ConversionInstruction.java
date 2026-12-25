package org.apache.bcel.generic;

public abstract class ConversionInstruction extends Instruction implements StackConsumer, StackProducer, TypedInstruction {
   ConversionInstruction() {
   }

   protected ConversionInstruction(short var1) {
      super(var1, (short)1);
   }

   @Override
   public Type getType(ConstantPoolGen var1) {
      short var2 = super.getOpcode();
      switch (var2) {
         case 133:
         case 140:
         case 143:
            return Type.LONG;
         case 134:
         case 137:
         case 144:
            return Type.FLOAT;
         case 135:
         case 138:
         case 141:
            return Type.DOUBLE;
         case 136:
         case 139:
         case 142:
            return Type.INT;
         case 145:
            return Type.BYTE;
         case 146:
            return Type.CHAR;
         case 147:
            return Type.SHORT;
         default:
            throw new ClassGenException("Unknown type " + var2);
      }
   }
}
