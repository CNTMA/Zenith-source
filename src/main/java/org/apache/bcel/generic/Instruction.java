package org.apache.bcel.generic;

import java.io.DataOutputStream;
import java.io.IOException;
import org.apache.bcel.Const;
import org.apache.bcel.classfile.ConstantPool;
import org.apache.bcel.util.ByteSequence;

public abstract class Instruction implements Cloneable {
   static final Instruction[] EMPTY_ARRAY = new Instruction[0];
   private static InstructionComparator cmp = InstructionComparator.DEFAULT;
   @Deprecated
   protected short length = 1;
   @Deprecated
   protected short opcode = -1;

   @Deprecated
   public static InstructionComparator getComparator() {
      return cmp;
   }

   public static boolean isValidByte(int var0) {
      return var0 >= -128 && var0 <= 127;
   }

   public static boolean isValidShort(int var0) {
      return var0 >= -32768 && var0 <= 32767;
   }

   public static Instruction readInstruction(ByteSequence var0) throws IOException {
      boolean var1 = false;
      short var2 = (short)var0.readUnsignedByte();
      Instruction var3 = null;
      if (var2 == 196) {
         var1 = true;
         var2 = (short)var0.readUnsignedByte();
      }

      Instruction var4 = InstructionConst.getInstruction(var2);
      if (var4 != null) {
         return var4;
      }

      switch (var2) {
         case 16:
            var3 = new BIPUSH();
            break;
         case 17:
            var3 = new SIPUSH();
            break;
         case 18:
            var3 = new LDC();
            break;
         case 19:
            var3 = new LDC_W();
            break;
         case 20:
            var3 = new LDC2_W();
            break;
         case 21:
            var3 = new ILOAD();
            break;
         case 22:
            var3 = new LLOAD();
            break;
         case 23:
            var3 = new FLOAD();
            break;
         case 24:
            var3 = new DLOAD();
            break;
         case 25:
            var3 = new ALOAD();
            break;
         case 26:
            var3 = new ILOAD(0);
            break;
         case 27:
            var3 = new ILOAD(1);
            break;
         case 28:
            var3 = new ILOAD(2);
            break;
         case 29:
            var3 = new ILOAD(3);
            break;
         case 30:
            var3 = new LLOAD(0);
            break;
         case 31:
            var3 = new LLOAD(1);
            break;
         case 32:
            var3 = new LLOAD(2);
            break;
         case 33:
            var3 = new LLOAD(3);
            break;
         case 34:
            var3 = new FLOAD(0);
            break;
         case 35:
            var3 = new FLOAD(1);
            break;
         case 36:
            var3 = new FLOAD(2);
            break;
         case 37:
            var3 = new FLOAD(3);
            break;
         case 38:
            var3 = new DLOAD(0);
            break;
         case 39:
            var3 = new DLOAD(1);
            break;
         case 40:
            var3 = new DLOAD(2);
            break;
         case 41:
            var3 = new DLOAD(3);
            break;
         case 42:
            var3 = new ALOAD(0);
            break;
         case 43:
            var3 = new ALOAD(1);
            break;
         case 44:
            var3 = new ALOAD(2);
            break;
         case 45:
            var3 = new ALOAD(3);
            break;
         case 46:
         case 47:
         case 48:
         case 49:
         case 50:
         case 51:
         case 52:
         case 53:
         case 79:
         case 80:
         case 81:
         case 82:
         case 83:
         case 84:
         case 85:
         case 86:
         case 87:
         case 88:
         case 89:
         case 90:
         case 91:
         case 92:
         case 93:
         case 94:
         case 95:
         case 96:
         case 97:
         case 98:
         case 99:
         case 100:
         case 101:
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
         case 115:
         case 116:
         case 117:
         case 118:
         case 119:
         case 120:
         case 121:
         case 122:
         case 123:
         case 124:
         case 125:
         case 126:
         case 127:
         case 128:
         case 129:
         case 130:
         case 131:
         case 133:
         case 134:
         case 135:
         case 136:
         case 137:
         case 138:
         case 139:
         case 140:
         case 141:
         case 142:
         case 143:
         case 144:
         case 145:
         case 146:
         case 147:
         case 148:
         case 149:
         case 150:
         case 151:
         case 152:
         case 172:
         case 173:
         case 174:
         case 175:
         case 176:
         case 177:
         case 190:
         case 191:
         case 194:
         case 195:
         case 196:
         case 203:
         case 204:
         case 205:
         case 206:
         case 207:
         case 208:
         case 209:
         case 210:
         case 211:
         case 212:
         case 213:
         case 214:
         case 215:
         case 216:
         case 217:
         case 218:
         case 219:
         case 220:
         case 221:
         case 222:
         case 223:
         case 224:
         case 225:
         case 226:
         case 227:
         case 228:
         case 229:
         case 230:
         case 231:
         case 232:
         case 233:
         case 234:
         case 235:
         case 236:
         case 237:
         case 238:
         case 239:
         case 240:
         case 241:
         case 242:
         case 243:
         case 244:
         case 245:
         case 246:
         case 247:
         case 248:
         case 249:
         case 250:
         case 251:
         case 252:
         case 253:
         default:
            throw new ClassGenException("Illegal opcode detected: " + var2);
         case 54:
            var3 = new ISTORE();
            break;
         case 55:
            var3 = new LSTORE();
            break;
         case 56:
            var3 = new FSTORE();
            break;
         case 57:
            var3 = new DSTORE();
            break;
         case 58:
            var3 = new ASTORE();
            break;
         case 59:
            var3 = new ISTORE(0);
            break;
         case 60:
            var3 = new ISTORE(1);
            break;
         case 61:
            var3 = new ISTORE(2);
            break;
         case 62:
            var3 = new ISTORE(3);
            break;
         case 63:
            var3 = new LSTORE(0);
            break;
         case 64:
            var3 = new LSTORE(1);
            break;
         case 65:
            var3 = new LSTORE(2);
            break;
         case 66:
            var3 = new LSTORE(3);
            break;
         case 67:
            var3 = new FSTORE(0);
            break;
         case 68:
            var3 = new FSTORE(1);
            break;
         case 69:
            var3 = new FSTORE(2);
            break;
         case 70:
            var3 = new FSTORE(3);
            break;
         case 71:
            var3 = new DSTORE(0);
            break;
         case 72:
            var3 = new DSTORE(1);
            break;
         case 73:
            var3 = new DSTORE(2);
            break;
         case 74:
            var3 = new DSTORE(3);
            break;
         case 75:
            var3 = new ASTORE(0);
            break;
         case 76:
            var3 = new ASTORE(1);
            break;
         case 77:
            var3 = new ASTORE(2);
            break;
         case 78:
            var3 = new ASTORE(3);
            break;
         case 132:
            var3 = new IINC();
            break;
         case 153:
            var3 = new IFEQ();
            break;
         case 154:
            var3 = new IFNE();
            break;
         case 155:
            var3 = new IFLT();
            break;
         case 156:
            var3 = new IFGE();
            break;
         case 157:
            var3 = new IFGT();
            break;
         case 158:
            var3 = new IFLE();
            break;
         case 159:
            var3 = new IF_ICMPEQ();
            break;
         case 160:
            var3 = new IF_ICMPNE();
            break;
         case 161:
            var3 = new IF_ICMPLT();
            break;
         case 162:
            var3 = new IF_ICMPGE();
            break;
         case 163:
            var3 = new IF_ICMPGT();
            break;
         case 164:
            var3 = new IF_ICMPLE();
            break;
         case 165:
            var3 = new IF_ACMPEQ();
            break;
         case 166:
            var3 = new IF_ACMPNE();
            break;
         case 167:
            var3 = new GOTO();
            break;
         case 168:
            var3 = new JSR();
            break;
         case 169:
            var3 = new RET();
            break;
         case 170:
            var3 = new TABLESWITCH();
            break;
         case 171:
            var3 = new LOOKUPSWITCH();
            break;
         case 178:
            var3 = new GETSTATIC();
            break;
         case 179:
            var3 = new PUTSTATIC();
            break;
         case 180:
            var3 = new GETFIELD();
            break;
         case 181:
            var3 = new PUTFIELD();
            break;
         case 182:
            var3 = new INVOKEVIRTUAL();
            break;
         case 183:
            var3 = new INVOKESPECIAL();
            break;
         case 184:
            var3 = new INVOKESTATIC();
            break;
         case 185:
            var3 = new INVOKEINTERFACE();
            break;
         case 186:
            var3 = new INVOKEDYNAMIC();
            break;
         case 187:
            var3 = new NEW();
            break;
         case 188:
            var3 = new NEWARRAY();
            break;
         case 189:
            var3 = new ANEWARRAY();
            break;
         case 192:
            var3 = new CHECKCAST();
            break;
         case 193:
            var3 = new INSTANCEOF();
            break;
         case 197:
            var3 = new MULTIANEWARRAY();
            break;
         case 198:
            var3 = new IFNULL();
            break;
         case 199:
            var3 = new IFNONNULL();
            break;
         case 200:
            var3 = new GOTO_W();
            break;
         case 201:
            var3 = new JSR_W();
            break;
         case 202:
            var3 = new BREAKPOINT();
            break;
         case 254:
            var3 = new IMPDEP1();
            break;
         case 255:
            var3 = new IMPDEP2();
      }

      if (var1 && !(var3 instanceof LocalVariableInstruction) && !(var3 instanceof RET)) {
         throw new ClassGenException("Illegal opcode after wide: " + var2);
      }

      var3.setOpcode(var2);
      var3.initFromFile(var0, var1);
      return var3;
   }

   @Deprecated
   public static void setComparator(InstructionComparator var0) {
      cmp = var0;
   }

   Instruction() {
   }

   public Instruction(short var1, short var2) {
      this.length = var2;
      this.opcode = var1;
   }

   public abstract void accept(Visitor var1);

   public int consumeStack(ConstantPoolGen var1) {
      return Const.getConsumeStack(this.opcode);
   }

   public Instruction copy() {
      Instruction var1 = null;
      if (InstructionConst.getInstruction(this.getOpcode()) != null) {
         var1 = this;
      } else {
         try {
            var1 = (Instruction)this.clone();
         } catch (CloneNotSupportedException var3) {
            System.err.println(var3);
         }
      }

      return var1;
   }

   void dispose() {
   }

   public void dump(DataOutputStream var1) throws IOException {
      var1.writeByte(this.opcode);
   }

   @Override
   public boolean equals(Object var1) {
      return var1 instanceof Instruction && cmp.equals(this, (Instruction)var1);
   }

   public int getLength() {
      return this.length;
   }

   public String getName() {
      return Const.getOpcodeName(this.opcode);
   }

   public short getOpcode() {
      return this.opcode;
   }

   @Override
   public int hashCode() {
      return this.opcode;
   }

   protected void initFromFile(ByteSequence var1, boolean var2) throws IOException {
   }

   public int produceStack(ConstantPoolGen var1) {
      return Const.getProduceStack(this.opcode);
   }

   final void setLength(int var1) {
      this.length = (short)var1;
   }

   final void setOpcode(short var1) {
      this.opcode = var1;
   }

   @Override
   public String toString() {
      return this.toString(true);
   }

   public String toString(boolean var1) {
      return var1 ? this.getName() + "[" + this.opcode + "](" + this.length + ")" : this.getName();
   }

   public String toString(ConstantPool var1) {
      return this.toString(false);
   }
}
