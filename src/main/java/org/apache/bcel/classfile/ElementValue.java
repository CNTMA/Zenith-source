package org.apache.bcel.classfile;

import java.io.DataInput;
import java.io.DataOutputStream;
import java.io.IOException;

public abstract class ElementValue {
   public static final byte STRING = 115;
   public static final byte ENUM_CONSTANT = 101;
   public static final byte CLASS = 99;
   public static final byte ANNOTATION = 64;
   public static final byte ARRAY = 91;
   public static final byte PRIMITIVE_INT = 73;
   public static final byte PRIMITIVE_BYTE = 66;
   public static final byte PRIMITIVE_CHAR = 67;
   public static final byte PRIMITIVE_DOUBLE = 68;
   public static final byte PRIMITIVE_FLOAT = 70;
   public static final byte PRIMITIVE_LONG = 74;
   public static final byte PRIMITIVE_SHORT = 83;
   public static final byte PRIMITIVE_BOOLEAN = 90;
   @java.lang.Deprecated
   protected int type;
   @java.lang.Deprecated
   protected ConstantPool cpool;

   public static ElementValue readElementValue(DataInput var0, ConstantPool var1) throws IOException {
      byte var2 = var0.readByte();
      switch (var2) {
         case 64:
            return new AnnotationElementValue(64, AnnotationEntry.read(var0, var1, false), var1);
         case 65:
         case 69:
         case 71:
         case 72:
         case 75:
         case 76:
         case 77:
         case 78:
         case 79:
         case 80:
         case 81:
         case 82:
         case 84:
         case 85:
         case 86:
         case 87:
         case 88:
         case 89:
         case 92:
         case 93:
         case 94:
         case 95:
         case 96:
         case 97:
         case 98:
         case 100:
         case 102:
         case 103:
         case 104:
         case 105:
         case 106:
         case 107:
         case 108:
         case 109:
         case 110:
         case 111:
         case 112:
         case 113:
         case 114:
         default:
            throw new IllegalArgumentException("Unexpected element value kind in annotation: " + var2);
         case 66:
         case 67:
         case 68:
         case 70:
         case 73:
         case 74:
         case 83:
         case 90:
         case 115:
            return new SimpleElementValue(var2, var0.readUnsignedShort(), var1);
         case 91:
            int var3 = var0.readUnsignedShort();
            ElementValue[] var4 = new ElementValue[var3];

            for (int var5 = 0; var5 < var3; var5++) {
               var4[var5] = readElementValue(var0, var1);
            }

            return new ArrayElementValue(91, var4, var1);
         case 99:
            return new ClassElementValue(99, var0.readUnsignedShort(), var1);
         case 101:
            return new EnumElementValue(101, var0.readUnsignedShort(), var0.readUnsignedShort(), var1);
      }
   }

   protected ElementValue(int var1, ConstantPool var2) {
      this.type = var1;
      this.cpool = var2;
   }

   public abstract void dump(DataOutputStream var1) throws IOException;

   final ConstantPool getConstantPool() {
      return this.cpool;
   }

   public int getElementValueType() {
      return this.type;
   }

   final int getType() {
      return this.type;
   }

   public abstract String stringifyValue();

   public String toShortString() {
      return this.stringifyValue();
   }

   @Override
   public String toString() {
      return this.stringifyValue();
   }
}
