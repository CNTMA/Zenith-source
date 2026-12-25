package org.luaj.vm2.lib.jse;

import java.util.Collections;
import java.util.HashMap;
import java.util.Map;
import org.luaj.vm2.LuaDouble;
import org.luaj.vm2.LuaInteger;
import org.luaj.vm2.LuaString;
import org.luaj.vm2.LuaValue;

public class CoerceJavaToLua {
   static final Map COERCIONS = Collections.synchronizedMap(new HashMap());
   static final CoerceJavaToLua.Coercion instanceCoercion = new CoerceJavaToLua.InstanceCoercion();
   static final CoerceJavaToLua.Coercion arrayCoercion = new CoerceJavaToLua.ArrayCoercion();
   static final CoerceJavaToLua.Coercion luaCoercion = new CoerceJavaToLua.LuaCoercion();

   public static LuaValue coerce(Object var0) {
      if (var0 == null) {
         return LuaValue.NIL;
      }

      Class var1 = var0.getClass();
      CoerceJavaToLua.Coercion var2 = (CoerceJavaToLua.Coercion)COERCIONS.get(var1);
      if (var2 == null) {
         var2 = var1.isArray() ? arrayCoercion : (var0 instanceof LuaValue ? luaCoercion : instanceCoercion);
         COERCIONS.put(var1, var2);
      }

      return var2.coerce(var0);
   }

   static {
      CoerceJavaToLua.BoolCoercion var0 = new CoerceJavaToLua.BoolCoercion();
      CoerceJavaToLua.IntCoercion var1 = new CoerceJavaToLua.IntCoercion();
      CoerceJavaToLua.CharCoercion var2 = new CoerceJavaToLua.CharCoercion();
      CoerceJavaToLua.DoubleCoercion var3 = new CoerceJavaToLua.DoubleCoercion();
      CoerceJavaToLua.StringCoercion var4 = new CoerceJavaToLua.StringCoercion();
      CoerceJavaToLua.BytesCoercion var5 = new CoerceJavaToLua.BytesCoercion();
      CoerceJavaToLua.ClassCoercion var6 = new CoerceJavaToLua.ClassCoercion();
      COERCIONS.put(Boolean.class, var0);
      COERCIONS.put(Byte.class, var1);
      COERCIONS.put(Character.class, var2);
      COERCIONS.put(Short.class, var1);
      COERCIONS.put(Integer.class, var1);
      COERCIONS.put(Long.class, var3);
      COERCIONS.put(Float.class, var3);
      COERCIONS.put(Double.class, var3);
      COERCIONS.put(String.class, var4);
      COERCIONS.put(byte[].class, var5);
      COERCIONS.put(Class.class, var6);
   }

   public static final class ArrayCoercion implements CoerceJavaToLua.Coercion {
      private ArrayCoercion() {
      }

      @Override
      public LuaValue coerce(Object var1) {
         return new JavaArray(var1);
      }
   }

   public static final class BoolCoercion implements CoerceJavaToLua.Coercion {
      private BoolCoercion() {
      }

      @Override
      public LuaValue coerce(Object var1) {
         Boolean var2 = (Boolean)var1;
         return var2 ? LuaValue.TRUE : LuaValue.FALSE;
      }
   }

   public static final class BytesCoercion implements CoerceJavaToLua.Coercion {
      private BytesCoercion() {
      }

      @Override
      public LuaValue coerce(Object var1) {
         return LuaValue.valueOf((byte[])var1);
      }
   }

   public static final class CharCoercion implements CoerceJavaToLua.Coercion {
      private CharCoercion() {
      }

      @Override
      public LuaValue coerce(Object var1) {
         Character var2 = (Character)var1;
         return LuaInteger.valueOf(var2);
      }
   }

   public static final class ClassCoercion implements CoerceJavaToLua.Coercion {
      private ClassCoercion() {
      }

      @Override
      public LuaValue coerce(Object var1) {
         return JavaClass.forClass((Class)var1);
      }
   }

   interface Coercion {
      LuaValue coerce(Object var1);
   }

   public static final class DoubleCoercion implements CoerceJavaToLua.Coercion {
      private DoubleCoercion() {
      }

      @Override
      public LuaValue coerce(Object var1) {
         Number var2 = (Number)var1;
         return LuaDouble.valueOf(var2.doubleValue());
      }
   }

   public static final class InstanceCoercion implements CoerceJavaToLua.Coercion {
      private InstanceCoercion() {
      }

      @Override
      public LuaValue coerce(Object var1) {
         return new JavaInstance(var1);
      }
   }

   public static final class IntCoercion implements CoerceJavaToLua.Coercion {
      private IntCoercion() {
      }

      @Override
      public LuaValue coerce(Object var1) {
         Number var2 = (Number)var1;
         return LuaInteger.valueOf(var2.intValue());
      }
   }

   public static final class LuaCoercion implements CoerceJavaToLua.Coercion {
      private LuaCoercion() {
      }

      @Override
      public LuaValue coerce(Object var1) {
         return (LuaValue)var1;
      }
   }

   public static final class StringCoercion implements CoerceJavaToLua.Coercion {
      private StringCoercion() {
      }

      @Override
      public LuaValue coerce(Object var1) {
         return LuaString.valueOf(var1.toString());
      }
   }
}
