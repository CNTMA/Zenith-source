package org.apache.bcel.generic;

import java.lang.reflect.Method;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Objects;
import org.apache.bcel.classfile.ClassFormatException;
import org.apache.bcel.classfile.Utility;

public abstract class Type {
   public static final BasicType VOID = new BasicType((byte)12);
   public static final BasicType BOOLEAN = new BasicType((byte)4);
   public static final BasicType INT = new BasicType((byte)10);
   public static final BasicType SHORT = new BasicType((byte)9);
   public static final BasicType BYTE = new BasicType((byte)8);
   public static final BasicType LONG = new BasicType((byte)11);
   public static final BasicType DOUBLE = new BasicType((byte)7);
   public static final BasicType FLOAT = new BasicType((byte)6);
   public static final BasicType CHAR = new BasicType((byte)5);
   public static final ObjectType OBJECT = new ObjectType("java.lang.Object");
   public static final ObjectType CLASS = new ObjectType("java.lang.Class");
   public static final ObjectType STRING = new ObjectType("java.lang.String");
   public static final ObjectType STRINGBUFFER = new ObjectType("java.lang.StringBuffer");
   public static final ObjectType THROWABLE = new ObjectType("java.lang.Throwable");
   public static final Type[] NO_ARGS = new Type[0];
   public static final ReferenceType NULL = new ReferenceType() {};
   public static final Type UNKNOWN = new Type((byte)15, "<unknown object>") {};
   private static final ThreadLocal<Integer> CONSUMED_CHARS = ThreadLocal.withInitial(() -> 0);
   @Deprecated
   protected byte type;
   @Deprecated
   protected String signature;

   static int consumed(int var0) {
      return var0 >> 2;
   }

   static int encode(int var0, int var1) {
      return var1 << 2 | var0;
   }

   public static Type[] getArgumentTypes(String var0) {
      ArrayList var1 = new ArrayList();

      try {
         int var2 = var0.indexOf(40) + 1;
         if (var2 <= 0) {
            throw new ClassFormatException("Invalid method signature: " + var0);
         }

         while (var0.charAt(var2) != ')') {
            var1.add(getType(var0.substring(var2)));
            var2 += unwrap(CONSUMED_CHARS);
         }
      } catch (StringIndexOutOfBoundsException var4) {
         throw new ClassFormatException("Invalid method signature: " + var0, var4);
      }

      Type[] var3 = new Type[var1.size()];
      var1.toArray(var3);
      return var3;
   }

   static int getArgumentTypesSize(String var0) {
      int var1 = 0;

      try {
         int var2 = var0.indexOf(40) + 1;
         if (var2 <= 0) {
            throw new ClassFormatException("Invalid method signature: " + var0);
         }

         while (var0.charAt(var2) != ')') {
            int var3 = getTypeSize(var0.substring(var2));
            var1 += size(var3);
            var2 += consumed(var3);
         }

         return var1;
      } catch (StringIndexOutOfBoundsException var4) {
         throw new ClassFormatException("Invalid method signature: " + var0, var4);
      }
   }

   public static String getMethodSignature(Type var0, Type[] var1) {
      StringBuilder var2 = new StringBuilder("(");
      if (var1 != null) {
         for (Type var6 : var1) {
            var2.append(var6.getSignature());
         }
      }

      var2.append(')');
      var2.append(var0.getSignature());
      return var2.toString();
   }

   public static Type getReturnType(String var0) {
      try {
         int var1 = var0.lastIndexOf(41) + 1;
         return getType(var0.substring(var1));
      } catch (StringIndexOutOfBoundsException var2) {
         throw new ClassFormatException("Invalid method signature: " + var0, var2);
      }
   }

   static int getReturnTypeSize(String var0) {
      int var1 = var0.lastIndexOf(41) + 1;
      return size(getTypeSize(var0.substring(var1)));
   }

   public static String getSignature(Method var0) {
      StringBuilder var1 = new StringBuilder("(");
      Class[] var2 = var0.getParameterTypes();

      for (Class var6 : var2) {
         var1.append(getType(var6).getSignature());
      }

      var1.append(")");
      var1.append(getType(var0.getReturnType()).getSignature());
      return var1.toString();
   }

   public static Type getType(Class<?> var0) {
      Objects.requireNonNull(var0, "cls");
      if (var0.isArray()) {
         return getType(var0.getName());
      } else if (!var0.isPrimitive()) {
         return ObjectType.getInstance(var0.getName());
      } else if (var0 == int.class) {
         return INT;
      } else if (var0 == void.class) {
         return VOID;
      } else if (var0 == double.class) {
         return DOUBLE;
      } else if (var0 == float.class) {
         return FLOAT;
      } else if (var0 == boolean.class) {
         return BOOLEAN;
      } else if (var0 == byte.class) {
         return BYTE;
      } else if (var0 == short.class) {
         return SHORT;
      } else if (var0 == long.class) {
         return LONG;
      } else if (var0 == char.class) {
         return CHAR;
      } else {
         throw new IllegalStateException("Unknown primitive type " + var0);
      }
   }

   public static Type getType(String var0) throws StringIndexOutOfBoundsException {
      byte var1 = Utility.typeOfSignature(var0);
      if (var1 <= 12) {
         wrap(CONSUMED_CHARS, 1);
         return BasicType.getType(var1);
      }

      if (var1 != 13) {
         String var5 = Utility.typeSignatureToString(var0, false);
         wrap(CONSUMED_CHARS, var5.length() + 2);
         return ObjectType.getInstance(Utility.pathToPackage(var5));
      }

      int var2 = 0;

      while (var0.charAt(++var2) == '[') {
      }

      Type var3 = getType(var0.substring(var2));
      int var4 = unwrap(CONSUMED_CHARS) + var2;
      wrap(CONSUMED_CHARS, var4);
      return new ArrayType(var3, var2);
   }

   public static Type[] getTypes(Class<?>[] var0) {
      Type[] var1 = new Type[var0.length];
      Arrays.setAll(var1, var1x -> getType(var0[var1x]));
      return var1;
   }

   static int getTypeSize(String var0) throws StringIndexOutOfBoundsException {
      byte var1 = Utility.typeOfSignature(var0);
      if (var1 <= 12) {
         return encode(BasicType.getType(var1).getSize(), 1);
      }

      if (var1 != 13) {
         int var4 = var0.indexOf(59);
         if (var4 < 0) {
            throw new ClassFormatException("Invalid signature: " + var0);
         } else {
            return encode(1, var4 + 1);
         }
      } else {
         int var2 = 0;

         while (var0.charAt(++var2) == '[') {
         }

         int var3 = consumed(getTypeSize(var0.substring(var2)));
         return encode(1, var2 + var3);
      }
   }

   static int size(int var0) {
      return var0 & 3;
   }

   private static int unwrap(ThreadLocal<Integer> var0) {
      return (Integer)var0.get();
   }

   private static void wrap(ThreadLocal<Integer> var0, int var1) {
      var0.set(var1);
   }

   protected Type(byte var1, String var2) {
      this.type = var1;
      this.signature = var2;
   }

   @Override
   public boolean equals(Object var1) {
      if (!(var1 instanceof Type)) {
         return false;
      }

      Type var2 = (Type)var1;
      return this.type == var2.type && this.signature.equals(var2.signature);
   }

   public String getSignature() {
      return this.signature;
   }

   public int getSize() {
      switch (this.type) {
         case 7:
         case 11:
            return 2;
         case 12:
            return 0;
         default:
            return 1;
      }
   }

   public byte getType() {
      return this.type;
   }

   @Override
   public int hashCode() {
      return this.type ^ this.signature.hashCode();
   }

   public Type normalizeForStackOrLocal() {
      return this != BOOLEAN && this != BYTE && this != SHORT && this != CHAR ? this : INT;
   }

   void setSignature(String var1) {
      this.signature = var1;
   }

   @Override
   public String toString() {
      return !this.equals(NULL) && this.type < 15 ? Utility.signatureToString(this.signature, false) : this.signature;
   }
}
