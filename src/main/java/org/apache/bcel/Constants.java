package org.apache.bcel;

@Deprecated
public interface Constants {
   short MAJOR_1_1 = 45;
   short MINOR_1_1 = 3;
   short MAJOR_1_2 = 46;
   short MINOR_1_2 = 0;
   short MAJOR_1_3 = 47;
   short MINOR_1_3 = 0;
   short MAJOR_1_4 = 48;
   short MINOR_1_4 = 0;
   short MAJOR_1_5 = 49;
   short MINOR_1_5 = 0;
   short MAJOR = 45;
   short MINOR = 3;
   int MAX_SHORT = 65535;
   int MAX_BYTE = 255;
   short ACC_PUBLIC = 1;
   short ACC_PRIVATE = 2;
   short ACC_PROTECTED = 4;
   short ACC_STATIC = 8;
   short ACC_FINAL = 16;
   short ACC_SYNCHRONIZED = 32;
   short ACC_VOLATILE = 64;
   short ACC_BRIDGE = 64;
   short ACC_TRANSIENT = 128;
   short ACC_VARARGS = 128;
   short ACC_NATIVE = 256;
   short ACC_INTERFACE = 512;
   short ACC_ABSTRACT = 1024;
   short ACC_STRICT = 2048;
   short ACC_SYNTHETIC = 4096;
   short ACC_ANNOTATION = 8192;
   short ACC_ENUM = 16384;
   short ACC_SUPER = 32;
   short MAX_ACC_FLAG = 16384;
   String[] ACCESS_NAMES = new String[]{
      "public",
      "private",
      "protected",
      "static",
      "final",
      "synchronized",
      "volatile",
      "transient",
      "native",
      "interface",
      "abstract",
      "strictfp",
      "synthetic",
      "annotation",
      "enum"
   };
   byte CONSTANT_Utf8 = 1;
   byte CONSTANT_Integer = 3;
   byte CONSTANT_Float = 4;
   byte CONSTANT_Long = 5;
   byte CONSTANT_Double = 6;
   byte CONSTANT_Class = 7;
   byte CONSTANT_Fieldref = 9;
   byte CONSTANT_String = 8;
   byte CONSTANT_Methodref = 10;
   byte CONSTANT_InterfaceMethodref = 11;
   byte CONSTANT_NameAndType = 12;
   String[] CONSTANT_NAMES = new String[]{
      "",
      "CONSTANT_Utf8",
      "",
      "CONSTANT_Integer",
      "CONSTANT_Float",
      "CONSTANT_Long",
      "CONSTANT_Double",
      "CONSTANT_Class",
      "CONSTANT_String",
      "CONSTANT_Fieldref",
      "CONSTANT_Methodref",
      "CONSTANT_InterfaceMethodref",
      "CONSTANT_NameAndType"
   };
   String STATIC_INITIALIZER_NAME = "<clinit>";
   String CONSTRUCTOR_NAME = "<init>";
   String[] INTERFACES_IMPLEMENTED_BY_ARRAYS = new String[]{"java.lang.Cloneable", "java.io.Serializable"};
   int MAX_CP_ENTRIES = 65535;
   int MAX_CODE_SIZE = 65536;
   short NOP = 0;
   short ACONST_NULL = 1;
   short ICONST_M1 = 2;
   short ICONST_0 = 3;
   short ICONST_1 = 4;
   short ICONST_2 = 5;
   short ICONST_3 = 6;
   short ICONST_4 = 7;
   short ICONST_5 = 8;
   short LCONST_0 = 9;
   short LCONST_1 = 10;
   short FCONST_0 = 11;
   short FCONST_1 = 12;
   short FCONST_2 = 13;
   short DCONST_0 = 14;
   short DCONST_1 = 15;
   short BIPUSH = 16;
   short SIPUSH = 17;
   short LDC = 18;
   short LDC_W = 19;
   short LDC2_W = 20;
   short ILOAD = 21;
   short LLOAD = 22;
   short FLOAD = 23;
   short DLOAD = 24;
   short ALOAD = 25;
   short ILOAD_0 = 26;
   short ILOAD_1 = 27;
   short ILOAD_2 = 28;
   short ILOAD_3 = 29;
   short LLOAD_0 = 30;
   short LLOAD_1 = 31;
   short LLOAD_2 = 32;
   short LLOAD_3 = 33;
   short FLOAD_0 = 34;
   short FLOAD_1 = 35;
   short FLOAD_2 = 36;
   short FLOAD_3 = 37;
   short DLOAD_0 = 38;
   short DLOAD_1 = 39;
   short DLOAD_2 = 40;
   short DLOAD_3 = 41;
   short ALOAD_0 = 42;
   short ALOAD_1 = 43;
   short ALOAD_2 = 44;
   short ALOAD_3 = 45;
   short IALOAD = 46;
   short LALOAD = 47;
   short FALOAD = 48;
   short DALOAD = 49;
   short AALOAD = 50;
   short BALOAD = 51;
   short CALOAD = 52;
   short SALOAD = 53;
   short ISTORE = 54;
   short LSTORE = 55;
   short FSTORE = 56;
   short DSTORE = 57;
   short ASTORE = 58;
   short ISTORE_0 = 59;
   short ISTORE_1 = 60;
   short ISTORE_2 = 61;
   short ISTORE_3 = 62;
   short LSTORE_0 = 63;
   short LSTORE_1 = 64;
   short LSTORE_2 = 65;
   short LSTORE_3 = 66;
   short FSTORE_0 = 67;
   short FSTORE_1 = 68;
   short FSTORE_2 = 69;
   short FSTORE_3 = 70;
   short DSTORE_0 = 71;
   short DSTORE_1 = 72;
   short DSTORE_2 = 73;
   short DSTORE_3 = 74;
   short ASTORE_0 = 75;
   short ASTORE_1 = 76;
   short ASTORE_2 = 77;
   short ASTORE_3 = 78;
   short IASTORE = 79;
   short LASTORE = 80;
   short FASTORE = 81;
   short DASTORE = 82;
   short AASTORE = 83;
   short BASTORE = 84;
   short CASTORE = 85;
   short SASTORE = 86;
   short POP = 87;
   short POP2 = 88;
   short DUP = 89;
   short DUP_X1 = 90;
   short DUP_X2 = 91;
   short DUP2 = 92;
   short DUP2_X1 = 93;
   short DUP2_X2 = 94;
   short SWAP = 95;
   short IADD = 96;
   short LADD = 97;
   short FADD = 98;
   short DADD = 99;
   short ISUB = 100;
   short LSUB = 101;
   short FSUB = 102;
   short DSUB = 103;
   short IMUL = 104;
   short LMUL = 105;
   short FMUL = 106;
   short DMUL = 107;
   short IDIV = 108;
   short LDIV = 109;
   short FDIV = 110;
   short DDIV = 111;
   short IREM = 112;
   short LREM = 113;
   short FREM = 114;
   short DREM = 115;
   short INEG = 116;
   short LNEG = 117;
   short FNEG = 118;
   short DNEG = 119;
   short ISHL = 120;
   short LSHL = 121;
   short ISHR = 122;
   short LSHR = 123;
   short IUSHR = 124;
   short LUSHR = 125;
   short IAND = 126;
   short LAND = 127;
   short IOR = 128;
   short LOR = 129;
   short IXOR = 130;
   short LXOR = 131;
   short IINC = 132;
   short I2L = 133;
   short I2F = 134;
   short I2D = 135;
   short L2I = 136;
   short L2F = 137;
   short L2D = 138;
   short F2I = 139;
   short F2L = 140;
   short F2D = 141;
   short D2I = 142;
   short D2L = 143;
   short D2F = 144;
   short I2B = 145;
   short INT2BYTE = 145;
   short I2C = 146;
   short INT2CHAR = 146;
   short I2S = 147;
   short INT2SHORT = 147;
   short LCMP = 148;
   short FCMPL = 149;
   short FCMPG = 150;
   short DCMPL = 151;
   short DCMPG = 152;
   short IFEQ = 153;
   short IFNE = 154;
   short IFLT = 155;
   short IFGE = 156;
   short IFGT = 157;
   short IFLE = 158;
   short IF_ICMPEQ = 159;
   short IF_ICMPNE = 160;
   short IF_ICMPLT = 161;
   short IF_ICMPGE = 162;
   short IF_ICMPGT = 163;
   short IF_ICMPLE = 164;
   short IF_ACMPEQ = 165;
   short IF_ACMPNE = 166;
   short GOTO = 167;
   short JSR = 168;
   short RET = 169;
   short TABLESWITCH = 170;
   short LOOKUPSWITCH = 171;
   short IRETURN = 172;
   short LRETURN = 173;
   short FRETURN = 174;
   short DRETURN = 175;
   short ARETURN = 176;
   short RETURN = 177;
   short GETSTATIC = 178;
   short PUTSTATIC = 179;
   short GETFIELD = 180;
   short PUTFIELD = 181;
   short INVOKEVIRTUAL = 182;
   short INVOKESPECIAL = 183;
   short INVOKENONVIRTUAL = 183;
   short INVOKESTATIC = 184;
   short INVOKEINTERFACE = 185;
   short INVOKEDYNAMIC = 186;
   short NEW = 187;
   short NEWARRAY = 188;
   short ANEWARRAY = 189;
   short ARRAYLENGTH = 190;
   short ATHROW = 191;
   short CHECKCAST = 192;
   short INSTANCEOF = 193;
   short MONITORENTER = 194;
   short MONITOREXIT = 195;
   short WIDE = 196;
   short MULTIANEWARRAY = 197;
   short IFNULL = 198;
   short IFNONNULL = 199;
   short GOTO_W = 200;
   short JSR_W = 201;
   short BREAKPOINT = 202;
   short LDC_QUICK = 203;
   short LDC_W_QUICK = 204;
   short LDC2_W_QUICK = 205;
   short GETFIELD_QUICK = 206;
   short PUTFIELD_QUICK = 207;
   short GETFIELD2_QUICK = 208;
   short PUTFIELD2_QUICK = 209;
   short GETSTATIC_QUICK = 210;
   short PUTSTATIC_QUICK = 211;
   short GETSTATIC2_QUICK = 212;
   short PUTSTATIC2_QUICK = 213;
   short INVOKEVIRTUAL_QUICK = 214;
   short INVOKENONVIRTUAL_QUICK = 215;
   short INVOKESUPER_QUICK = 216;
   short INVOKESTATIC_QUICK = 217;
   short INVOKEINTERFACE_QUICK = 218;
   short INVOKEVIRTUALOBJECT_QUICK = 219;
   short NEW_QUICK = 221;
   short ANEWARRAY_QUICK = 222;
   short MULTIANEWARRAY_QUICK = 223;
   short CHECKCAST_QUICK = 224;
   short INSTANCEOF_QUICK = 225;
   short INVOKEVIRTUAL_QUICK_W = 226;
   short GETFIELD_QUICK_W = 227;
   short PUTFIELD_QUICK_W = 228;
   short IMPDEP1 = 254;
   short IMPDEP2 = 255;
   short PUSH = 4711;
   short SWITCH = 4712;
   short UNDEFINED = -1;
   short UNPREDICTABLE = -2;
   short RESERVED = -3;
   String ILLEGAL_OPCODE = "<illegal opcode>";
   String ILLEGAL_TYPE = "<illegal type>";
   byte T_BOOLEAN = 4;
   byte T_CHAR = 5;
   byte T_FLOAT = 6;
   byte T_DOUBLE = 7;
   byte T_BYTE = 8;
   byte T_SHORT = 9;
   byte T_INT = 10;
   byte T_LONG = 11;
   byte T_VOID = 12;
   byte T_ARRAY = 13;
   byte T_OBJECT = 14;
   byte T_REFERENCE = 14;
   byte T_UNKNOWN = 15;
   byte T_ADDRESS = 16;
   String[] TYPE_NAMES = new String[]{
      "<illegal type>",
      "<illegal type>",
      "<illegal type>",
      "<illegal type>",
      "boolean",
      "char",
      "float",
      "double",
      "byte",
      "short",
      "int",
      "long",
      "void",
      "array",
      "object",
      "unknown",
      "address"
   };
   String[] CLASS_TYPE_NAMES = new String[]{
      "<illegal type>",
      "<illegal type>",
      "<illegal type>",
      "<illegal type>",
      "java.lang.Boolean",
      "java.lang.Character",
      "java.lang.Float",
      "java.lang.Double",
      "java.lang.Byte",
      "java.lang.Short",
      "java.lang.Integer",
      "java.lang.Long",
      "java.lang.Void",
      "<illegal type>",
      "<illegal type>",
      "<illegal type>",
      "<illegal type>"
   };
   String[] SHORT_TYPE_NAMES = new String[]{
      "<illegal type>",
      "<illegal type>",
      "<illegal type>",
      "<illegal type>",
      "Z",
      "C",
      "F",
      "D",
      "B",
      "S",
      "I",
      "J",
      "V",
      "<illegal type>",
      "<illegal type>",
      "<illegal type>"
   };
   short[] NO_OF_OPERANDS = Const.NO_OF_OPERANDS;
   short[][] TYPE_OF_OPERANDS = Const.TYPE_OF_OPERANDS;
   String[] OPCODE_NAMES = Const.OPCODE_NAMES;
   int[] CONSUME_STACK = Const.CONSUME_STACK;
   int[] PRODUCE_STACK = Const.PRODUCE_STACK;
   byte ATTR_UNKNOWN = -1;
   byte ATTR_SOURCE_FILE = 0;
   byte ATTR_CONSTANT_VALUE = 1;
   byte ATTR_CODE = 2;
   byte ATTR_EXCEPTIONS = 3;
   byte ATTR_LINE_NUMBER_TABLE = 4;
   byte ATTR_LOCAL_VARIABLE_TABLE = 5;
   byte ATTR_INNER_CLASSES = 6;
   byte ATTR_SYNTHETIC = 7;
   byte ATTR_DEPRECATED = 8;
   byte ATTR_PMG = 9;
   byte ATTR_SIGNATURE = 10;
   byte ATTR_STACK_MAP = 11;
   byte ATTR_RUNTIMEVISIBLE_ANNOTATIONS = 12;
   byte ATTR_RUNTIMEINVISIBLE_ANNOTATIONS = 13;
   byte ATTR_RUNTIMEVISIBLE_PARAMETER_ANNOTATIONS = 14;
   byte ATTR_RUNTIMEINVISIBLE_PARAMETER_ANNOTATIONS = 15;
   byte ATTR_ANNOTATION_DEFAULT = 16;
   short KNOWN_ATTRIBUTES = 12;
   String[] ATTRIBUTE_NAMES = new String[]{
      "SourceFile",
      "ConstantValue",
      "Code",
      "Exceptions",
      "LineNumberTable",
      "LocalVariableTable",
      "InnerClasses",
      "Synthetic",
      "Deprecated",
      "PMGClass",
      "Signature",
      "StackMap",
      "RuntimeVisibleAnnotations",
      "RuntimeInvisibleAnnotations",
      "RuntimeVisibleParameterAnnotations",
      "RuntimeInvisibleParameterAnnotations",
      "AnnotationDefault"
   };
   byte ITEM_Bogus = 0;
   byte ITEM_Integer = 1;
   byte ITEM_Float = 2;
   byte ITEM_Double = 3;
   byte ITEM_Long = 4;
   byte ITEM_Null = 5;
   byte ITEM_InitObject = 6;
   byte ITEM_Object = 7;
   byte ITEM_NewObject = 8;
   String[] ITEM_NAMES = new String[]{"Bogus", "Integer", "Float", "Double", "Long", "Null", "InitObject", "Object", "NewObject"};
}
