package org.apache.bcel.generic;

public class InstructionFactory implements InstructionConstants {
   private static final String APPEND = "append";
   private static final String FQCN_STRING_BUFFER = "java.lang.StringBuffer";
   private static final String[] shortNames = new String[]{"C", "F", "D", "B", "S", "I", "L"};
   private static final InstructionFactory.MethodObject[] appendMethodObjects = new InstructionFactory.MethodObject[]{
      new InstructionFactory.MethodObject("java.lang.StringBuffer", "append", Type.STRINGBUFFER, new Type[]{Type.STRING}),
      new InstructionFactory.MethodObject("java.lang.StringBuffer", "append", Type.STRINGBUFFER, new Type[]{Type.OBJECT}),
      null,
      null,
      new InstructionFactory.MethodObject("java.lang.StringBuffer", "append", Type.STRINGBUFFER, new Type[]{Type.BOOLEAN}),
      new InstructionFactory.MethodObject("java.lang.StringBuffer", "append", Type.STRINGBUFFER, new Type[]{Type.CHAR}),
      new InstructionFactory.MethodObject("java.lang.StringBuffer", "append", Type.STRINGBUFFER, new Type[]{Type.FLOAT}),
      new InstructionFactory.MethodObject("java.lang.StringBuffer", "append", Type.STRINGBUFFER, new Type[]{Type.DOUBLE}),
      new InstructionFactory.MethodObject("java.lang.StringBuffer", "append", Type.STRINGBUFFER, new Type[]{Type.INT}),
      new InstructionFactory.MethodObject("java.lang.StringBuffer", "append", Type.STRINGBUFFER, new Type[]{Type.INT}),
      new InstructionFactory.MethodObject("java.lang.StringBuffer", "append", Type.STRINGBUFFER, new Type[]{Type.INT}),
      new InstructionFactory.MethodObject("java.lang.StringBuffer", "append", Type.STRINGBUFFER, new Type[]{Type.LONG})
   };
   @Deprecated
   protected ClassGen cg;
   @Deprecated
   protected ConstantPoolGen cp;

   public static ArrayInstruction createArrayLoad(Type var0) {
      switch (var0.getType()) {
         case 4:
         case 8:
            return InstructionConst.BALOAD;
         case 5:
            return InstructionConst.CALOAD;
         case 6:
            return InstructionConst.FALOAD;
         case 7:
            return InstructionConst.DALOAD;
         case 9:
            return InstructionConst.SALOAD;
         case 10:
            return InstructionConst.IALOAD;
         case 11:
            return InstructionConst.LALOAD;
         case 12:
         default:
            throw new IllegalArgumentException("Invalid type " + var0);
         case 13:
         case 14:
            return InstructionConst.AALOAD;
      }
   }

   public static ArrayInstruction createArrayStore(Type var0) {
      switch (var0.getType()) {
         case 4:
         case 8:
            return InstructionConst.BASTORE;
         case 5:
            return InstructionConst.CASTORE;
         case 6:
            return InstructionConst.FASTORE;
         case 7:
            return InstructionConst.DASTORE;
         case 9:
            return InstructionConst.SASTORE;
         case 10:
            return InstructionConst.IASTORE;
         case 11:
            return InstructionConst.LASTORE;
         case 12:
         default:
            throw new IllegalArgumentException("Invalid type " + var0);
         case 13:
         case 14:
            return InstructionConst.AASTORE;
      }
   }

   private static ArithmeticInstruction createBinaryDoubleOp(char var0) {
      switch (var0) {
         case '%':
            return InstructionConst.DREM;
         case '&':
         case '\'':
         case '(':
         case ')':
         case ',':
         case '.':
         default:
            throw new IllegalArgumentException("Invalid operand " + var0);
         case '*':
            return InstructionConst.DMUL;
         case '+':
            return InstructionConst.DADD;
         case '-':
            return InstructionConst.DSUB;
         case '/':
            return InstructionConst.DDIV;
      }
   }

   private static ArithmeticInstruction createBinaryFloatOp(char var0) {
      switch (var0) {
         case '%':
            return InstructionConst.FREM;
         case '&':
         case '\'':
         case '(':
         case ')':
         case ',':
         case '.':
         default:
            throw new IllegalArgumentException("Invalid operand " + var0);
         case '*':
            return InstructionConst.FMUL;
         case '+':
            return InstructionConst.FADD;
         case '-':
            return InstructionConst.FSUB;
         case '/':
            return InstructionConst.FDIV;
      }
   }

   private static ArithmeticInstruction createBinaryIntOp(char var0, String var1) {
      switch (var0) {
         case '%':
            return InstructionConst.IREM;
         case '&':
            return InstructionConst.IAND;
         case '*':
            return InstructionConst.IMUL;
         case '+':
            return InstructionConst.IADD;
         case '-':
            return InstructionConst.ISUB;
         case '/':
            return InstructionConst.IDIV;
         case '<':
            return InstructionConst.ISHL;
         case '>':
            return var1.equals(">>>") ? InstructionConst.IUSHR : InstructionConst.ISHR;
         case '^':
            return InstructionConst.IXOR;
         case '|':
            return InstructionConst.IOR;
         default:
            throw new IllegalArgumentException("Invalid operand " + var1);
      }
   }

   private static ArithmeticInstruction createBinaryLongOp(char var0, String var1) {
      switch (var0) {
         case '%':
            return InstructionConst.LREM;
         case '&':
            return InstructionConst.LAND;
         case '*':
            return InstructionConst.LMUL;
         case '+':
            return InstructionConst.LADD;
         case '-':
            return InstructionConst.LSUB;
         case '/':
            return InstructionConst.LDIV;
         case '<':
            return InstructionConst.LSHL;
         case '>':
            return var1.equals(">>>") ? InstructionConst.LUSHR : InstructionConst.LSHR;
         case '^':
            return InstructionConst.LXOR;
         case '|':
            return InstructionConst.LOR;
         default:
            throw new IllegalArgumentException("Invalid operand " + var1);
      }
   }

   public static ArithmeticInstruction createBinaryOperation(String var0, Type var1) {
      char var2 = var0.charAt(0);
      switch (var1.getType()) {
         case 5:
         case 8:
         case 9:
         case 10:
            return createBinaryIntOp(var2, var0);
         case 6:
            return createBinaryFloatOp(var2);
         case 7:
            return createBinaryDoubleOp(var2);
         case 11:
            return createBinaryLongOp(var2, var0);
         default:
            throw new IllegalArgumentException("Invalid type " + var1);
      }
   }

   public static BranchInstruction createBranchInstruction(short var0, InstructionHandle var1) {
      switch (var0) {
         case 153:
            return new IFEQ(var1);
         case 154:
            return new IFNE(var1);
         case 155:
            return new IFLT(var1);
         case 156:
            return new IFGE(var1);
         case 157:
            return new IFGT(var1);
         case 158:
            return new IFLE(var1);
         case 159:
            return new IF_ICMPEQ(var1);
         case 160:
            return new IF_ICMPNE(var1);
         case 161:
            return new IF_ICMPLT(var1);
         case 162:
            return new IF_ICMPGE(var1);
         case 163:
            return new IF_ICMPGT(var1);
         case 164:
            return new IF_ICMPLE(var1);
         case 165:
            return new IF_ACMPEQ(var1);
         case 166:
            return new IF_ACMPNE(var1);
         case 167:
            return new GOTO(var1);
         case 168:
            return new JSR(var1);
         case 169:
         case 170:
         case 171:
         case 172:
         case 173:
         case 174:
         case 175:
         case 176:
         case 177:
         case 178:
         case 179:
         case 180:
         case 181:
         case 182:
         case 183:
         case 184:
         case 185:
         case 186:
         case 187:
         case 188:
         case 189:
         case 190:
         case 191:
         case 192:
         case 193:
         case 194:
         case 195:
         case 196:
         case 197:
         default:
            throw new IllegalArgumentException("Invalid opcode: " + var0);
         case 198:
            return new IFNULL(var1);
         case 199:
            return new IFNONNULL(var1);
         case 200:
            return new GOTO_W(var1);
         case 201:
            return new JSR_W(var1);
      }
   }

   public static StackInstruction createDup(int var0) {
      return var0 == 2 ? InstructionConst.DUP2 : InstructionConst.DUP;
   }

   public static StackInstruction createDup_1(int var0) {
      return var0 == 2 ? InstructionConst.DUP2_X1 : InstructionConst.DUP_X1;
   }

   public static StackInstruction createDup_2(int var0) {
      return var0 == 2 ? InstructionConst.DUP2_X2 : InstructionConst.DUP_X2;
   }

   public static LocalVariableInstruction createLoad(Type var0, int var1) {
      switch (var0.getType()) {
         case 4:
         case 5:
         case 8:
         case 9:
         case 10:
            return new ILOAD(var1);
         case 6:
            return new FLOAD(var1);
         case 7:
            return new DLOAD(var1);
         case 11:
            return new LLOAD(var1);
         case 12:
         default:
            throw new IllegalArgumentException("Invalid type " + var0);
         case 13:
         case 14:
            return new ALOAD(var1);
      }
   }

   public static Instruction createNull(Type var0) {
      switch (var0.getType()) {
         case 4:
         case 5:
         case 8:
         case 9:
         case 10:
            return InstructionConst.ICONST_0;
         case 6:
            return InstructionConst.FCONST_0;
         case 7:
            return InstructionConst.DCONST_0;
         case 11:
            return InstructionConst.LCONST_0;
         case 12:
            return InstructionConst.NOP;
         case 13:
         case 14:
            return InstructionConst.ACONST_NULL;
         default:
            throw new IllegalArgumentException("Invalid type: " + var0);
      }
   }

   public static StackInstruction createPop(int var0) {
      return var0 == 2 ? InstructionConst.POP2 : InstructionConst.POP;
   }

   public static ReturnInstruction createReturn(Type var0) {
      switch (var0.getType()) {
         case 4:
         case 5:
         case 8:
         case 9:
         case 10:
            return InstructionConst.IRETURN;
         case 6:
            return InstructionConst.FRETURN;
         case 7:
            return InstructionConst.DRETURN;
         case 11:
            return InstructionConst.LRETURN;
         case 12:
            return InstructionConst.RETURN;
         case 13:
         case 14:
            return InstructionConst.ARETURN;
         default:
            throw new IllegalArgumentException("Invalid type: " + var0);
      }
   }

   public static LocalVariableInstruction createStore(Type var0, int var1) {
      switch (var0.getType()) {
         case 4:
         case 5:
         case 8:
         case 9:
         case 10:
            return new ISTORE(var1);
         case 6:
            return new FSTORE(var1);
         case 7:
            return new DSTORE(var1);
         case 11:
            return new LSTORE(var1);
         case 12:
         default:
            throw new IllegalArgumentException("Invalid type " + var0);
         case 13:
         case 14:
            return new ASTORE(var1);
      }
   }

   public static Instruction createThis() {
      return new ALOAD(0);
   }

   private static boolean isString(Type var0) {
      return var0 instanceof ObjectType && ((ObjectType)var0).getClassName().equals("java.lang.String");
   }

   public InstructionFactory(ClassGen var1) {
      this(var1, var1.getConstantPool());
   }

   public InstructionFactory(ClassGen var1, ConstantPoolGen var2) {
      this.cg = var1;
      this.cp = var2;
   }

   public InstructionFactory(ConstantPoolGen var1) {
      this(null, var1);
   }

   public Instruction createAppend(Type var1) {
      byte var2 = var1.getType();
      if (isString(var1)) {
         return this.createInvoke(appendMethodObjects[0], (short)182);
      }

      switch (var2) {
         case 4:
         case 5:
         case 6:
         case 7:
         case 8:
         case 9:
         case 10:
         case 11:
            return this.createInvoke(appendMethodObjects[var2], (short)182);
         case 12:
         default:
            throw new IllegalArgumentException("No append for this type? " + var1);
         case 13:
         case 14:
            return this.createInvoke(appendMethodObjects[1], (short)182);
      }
   }

   public Instruction createCast(Type var1, Type var2) {
      if (var1 instanceof BasicType && var2 instanceof BasicType) {
         byte var3 = var2.getType();
         byte var4 = var1.getType();
         if (var3 == 11 && (var4 == 5 || var4 == 8 || var4 == 9)) {
            var4 = 10;
         }

         String var5 = "org.apache.bcel.generic." + shortNames[var4 - 5] + "2" + shortNames[var3 - 5];
         Object var6 = null;

         try {
            return (Instruction)Class.forName(var5).newInstance();
         } catch (Exception var8) {
            throw new IllegalArgumentException("Could not find instruction: " + var5, var8);
         }
      } else if (!(var1 instanceof ReferenceType) || !(var2 instanceof ReferenceType)) {
         throw new IllegalArgumentException("Cannot cast " + var1 + " to " + var2);
      } else {
         return var2 instanceof ArrayType
            ? new CHECKCAST(this.cp.addArrayClass((ArrayType)var2))
            : new CHECKCAST(this.cp.addClass(((ObjectType)var2).getClassName()));
      }
   }

   public CHECKCAST createCheckCast(ReferenceType var1) {
      return var1 instanceof ArrayType ? new CHECKCAST(this.cp.addArrayClass((ArrayType)var1)) : new CHECKCAST(this.cp.addClass((ObjectType)var1));
   }

   public Instruction createConstant(Object var1) {
      PUSH var2;
      if (var1 instanceof Number) {
         var2 = new PUSH(this.cp, (Number)var1);
      } else if (var1 instanceof String) {
         var2 = new PUSH(this.cp, (String)var1);
      } else if (var1 instanceof Boolean) {
         var2 = new PUSH(this.cp, (Boolean)var1);
      } else {
         if (!(var1 instanceof Character)) {
            throw new ClassGenException("Illegal type: " + var1.getClass());
         }

         var2 = new PUSH(this.cp, (Character)var1);
      }

      return var2.getInstruction();
   }

   public FieldInstruction createFieldAccess(String var1, String var2, Type var3, short var4) {
      String var6 = var3.getSignature();
      int var5 = this.cp.addFieldref(var1, var2, var6);
      switch (var4) {
         case 178:
            return new GETSTATIC(var5);
         case 179:
            return new PUTSTATIC(var5);
         case 180:
            return new GETFIELD(var5);
         case 181:
            return new PUTFIELD(var5);
         default:
            throw new IllegalArgumentException("Unknown getfield kind:" + var4);
      }
   }

   public GETFIELD createGetField(String var1, String var2, Type var3) {
      return new GETFIELD(this.cp.addFieldref(var1, var2, var3.getSignature()));
   }

   public GETSTATIC createGetStatic(String var1, String var2, Type var3) {
      return new GETSTATIC(this.cp.addFieldref(var1, var2, var3.getSignature()));
   }

   public INSTANCEOF createInstanceOf(ReferenceType var1) {
      return var1 instanceof ArrayType ? new INSTANCEOF(this.cp.addArrayClass((ArrayType)var1)) : new INSTANCEOF(this.cp.addClass((ObjectType)var1));
   }

   private InvokeInstruction createInvoke(InstructionFactory.MethodObject var1, short var2) {
      return this.createInvoke(var1.className, var1.name, var1.resultType, var1.argTypes, var2);
   }

   public InvokeInstruction createInvoke(String var1, String var2, Type var3, Type[] var4, short var5) {
      return this.createInvoke(var1, var2, var3, var4, var5, var5 == 185);
   }

   public InvokeInstruction createInvoke(String var1, String var2, Type var3, Type[] var4, short var5, boolean var6) {
      if (var5 != 183 && var5 != 182 && var5 != 184 && var5 != 185 && var5 != 186) {
         throw new IllegalArgumentException("Unknown invoke kind: " + var5);
      }

      int var8 = 0;
      String var9 = Type.getMethodSignature(var3, var4);

      for (Type var13 : var4) {
         var8 += var13.getSize();
      }

      int var7;
      if (var6) {
         var7 = this.cp.addInterfaceMethodref(var1, var2, var9);
      } else {
         var7 = this.cp.addMethodref(var1, var2, var9);
      }

      switch (var5) {
         case 182:
            return new INVOKEVIRTUAL(var7);
         case 183:
            return new INVOKESPECIAL(var7);
         case 184:
            return new INVOKESTATIC(var7);
         case 185:
            return new INVOKEINTERFACE(var7, var8 + 1);
         case 186:
            return new INVOKEDYNAMIC(var7);
         default:
            throw new IllegalStateException("Unknown invoke kind: " + var5);
      }
   }

   public NEW createNew(ObjectType var1) {
      return new NEW(this.cp.addClass(var1));
   }

   public NEW createNew(String var1) {
      return this.createNew(ObjectType.getInstance(var1));
   }

   public Instruction createNewArray(Type var1, short var2) {
      if (var2 == 1) {
         if (var1 instanceof ObjectType) {
            return new ANEWARRAY(this.cp.addClass((ObjectType)var1));
         } else {
            return var1 instanceof ArrayType ? new ANEWARRAY(this.cp.addArrayClass((ArrayType)var1)) : new NEWARRAY(var1.getType());
         }
      } else {
         ArrayType var3;
         if (var1 instanceof ArrayType) {
            var3 = (ArrayType)var1;
         } else {
            var3 = new ArrayType(var1, var2);
         }

         return new MULTIANEWARRAY(this.cp.addArrayClass(var3), var2);
      }
   }

   public InstructionList createPrintln(String var1) {
      InstructionList var2 = new InstructionList();
      int var3 = this.cp.addFieldref("java.lang.System", "out", "Ljava/io/PrintStream;");
      int var4 = this.cp.addMethodref("java.io.PrintStream", "println", "(Ljava/lang/String;)V");
      var2.append(new GETSTATIC(var3));
      var2.append(new PUSH(this.cp, var1));
      var2.append(new INVOKEVIRTUAL(var4));
      return var2;
   }

   public PUTFIELD createPutField(String var1, String var2, Type var3) {
      return new PUTFIELD(this.cp.addFieldref(var1, var2, var3.getSignature()));
   }

   public PUTSTATIC createPutStatic(String var1, String var2, Type var3) {
      return new PUTSTATIC(this.cp.addFieldref(var1, var2, var3.getSignature()));
   }

   public ClassGen getClassGen() {
      return this.cg;
   }

   public ConstantPoolGen getConstantPool() {
      return this.cp;
   }

   public void setClassGen(ClassGen var1) {
      this.cg = var1;
   }

   public void setConstantPool(ConstantPoolGen var1) {
      this.cp = var1;
   }

   private static class MethodObject {
      final Type[] argTypes;
      final Type resultType;
      final String className;
      final String name;

      MethodObject(String var1, String var2, Type var3, Type[] var4) {
         this.className = var1;
         this.name = var2;
         this.resultType = var3;
         this.argTypes = var4;
      }
   }
}
