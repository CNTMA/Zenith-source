package org.mozilla.classfile;

final class TypeInfo {
   static final int TOP = 0;
   static final int INTEGER = 1;
   static final int FLOAT = 2;
   static final int DOUBLE = 3;
   static final int LONG = 4;
   static final int NULL = 5;
   static final int UNINITIALIZED_THIS = 6;
   static final int OBJECT_TAG = 7;
   static final int UNINITIALIZED_VAR_TAG = 8;

   private TypeInfo() {
   }

   static final int OBJECT(int var0) {
      return (var0 & 65535) << 8 | 7;
   }

   static final int OBJECT(String var0, ConstantPool var1) {
      return OBJECT(var1.addClass(var0));
   }

   static final int UNINITIALIZED_VARIABLE(int var0) {
      return (var0 & 65535) << 8 | 8;
   }

   static final int getTag(int var0) {
      return var0 & 0xFF;
   }

   static final int getPayload(int var0) {
      return var0 >>> 8;
   }

   static final String getPayloadAsType(int var0, ConstantPool var1) {
      if (getTag(var0) == 7) {
         return (String)var1.getConstantData(getPayload(var0));
      } else {
         throw new IllegalArgumentException("expecting object type");
      }
   }

   static final int fromType(String var0, ConstantPool var1) {
      if (var0.length() == 1) {
         switch (var0.charAt(0)) {
            case 'B':
            case 'C':
            case 'I':
            case 'S':
            case 'Z':
               return 1;
            case 'D':
               return 3;
            case 'E':
            case 'G':
            case 'H':
            case 'K':
            case 'L':
            case 'M':
            case 'N':
            case 'O':
            case 'P':
            case 'Q':
            case 'R':
            case 'T':
            case 'U':
            case 'V':
            case 'W':
            case 'X':
            case 'Y':
            default:
               throw new IllegalArgumentException("bad type");
            case 'F':
               return 2;
            case 'J':
               return 4;
         }
      } else {
         return OBJECT(var0, var1);
      }
   }

   static boolean isTwoWords(int var0) {
      return var0 == 3 || var0 == 4;
   }

   static int merge(int var0, int var1, ConstantPool var2) {
      if (var0 == var1) {
         return var0;
      }

      int var3 = getTag(var0);
      int var4 = getTag(var1);
      boolean var5 = var3 == 7;
      boolean var6 = var4 == 7;
      if (var5 && var1 == 5) {
         return var0;
      }

      if (var3 == 0 || var4 == 0) {
         return 0;
      }

      if (var0 == 5 && var6) {
         return var1;
      }

      if (var5 && var6) {
         String var7 = getPayloadAsType(var0, var2);
         String var8 = getPayloadAsType(var1, var2);
         String var9 = (String)var2.getConstantData(2);
         String var10 = (String)var2.getConstantData(4);
         if (var7.equals(var9)) {
            var7 = var10;
         }

         if (var8.equals(var9)) {
            var8 = var10;
         }

         Class var11 = getClassFromInternalName(var7);
         Class var12 = getClassFromInternalName(var8);
         if (var11.isAssignableFrom(var12)) {
            return var0;
         }

         if (var12.isAssignableFrom(var11)) {
            return var1;
         }

         if (var12.isInterface() || var11.isInterface()) {
            return OBJECT("java/lang/Object", var2);
         }

         for (Class var13 = var12.getSuperclass(); var13 != null; var13 = var13.getSuperclass()) {
            if (var13.isAssignableFrom(var11)) {
               String var14 = var13.getName();
               var14 = ClassFileWriter.getSlashedForm(var14);
               return OBJECT(var14, var2);
            }
         }
      }

      throw new IllegalArgumentException("bad merge attempt between " + toString(var0, var2) + " and " + toString(var1, var2));
   }

   static String toString(int var0, ConstantPool var1) {
      int var2 = getTag(var0);
      switch (var2) {
         case 0:
            return "top";
         case 1:
            return "int";
         case 2:
            return "float";
         case 3:
            return "double";
         case 4:
            return "long";
         case 5:
            return "null";
         case 6:
            return "uninitialized_this";
         default:
            if (var2 == 7) {
               return getPayloadAsType(var0, var1);
            } else if (var2 == 8) {
               return "uninitialized";
            } else {
               throw new IllegalArgumentException("bad type");
            }
      }
   }

   private static Class<?> getClassFromInternalName(String var0) {
      try {
         return Class.forName(var0.replace('/', '.'));
      } catch (ClassNotFoundException var2) {
         throw new RuntimeException(var2);
      }
   }

   private static String toString(int[] var0, int var1, ConstantPool var2) {
      StringBuilder var3 = new StringBuilder();
      var3.append("[");

      for (int var4 = 0; var4 < var1; var4++) {
         if (var4 > 0) {
            var3.append(", ");
         }

         var3.append(toString(var0[var4], var2));
      }

      var3.append("]");
      return var3.toString();
   }

   static void print(int[] var0, int[] var1, ConstantPool var2) {
      print(var0, var0.length, var1, var1.length, var2);
   }

   static void print(int[] var0, int var1, int[] var2, int var3, ConstantPool var4) {
      System.out.print("locals: ");
      System.out.println(toString(var0, var1, var4));
      System.out.print("stack: ");
      System.out.println(toString(var2, var3, var4));
      System.out.println();
   }
}
