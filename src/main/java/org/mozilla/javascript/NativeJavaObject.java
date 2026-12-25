package org.mozilla.javascript;

import java.io.IOException;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.io.Serializable;
import java.lang.reflect.Array;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.math.BigInteger;
import java.util.Date;
import java.util.Iterator;
import java.util.Map;
import java.util.Objects;

public class NativeJavaObject implements Serializable, Scriptable, SymbolScriptable, Wrapper {
   private static final long serialVersionUID = -6948590651130498591L;
   private static final int JSTYPE_UNDEFINED = 0;
   private static final int JSTYPE_NULL = 1;
   private static final int JSTYPE_BOOLEAN = 2;
   private static final int JSTYPE_NUMBER = 3;
   private static final int JSTYPE_STRING = 4;
   private static final int JSTYPE_JAVA_CLASS = 5;
   private static final int JSTYPE_JAVA_OBJECT = 6;
   private static final int JSTYPE_JAVA_ARRAY = 7;
   private static final int JSTYPE_OBJECT = 8;
   private static final int JSTYPE_BIGINT = 9;
   static final byte CONVERSION_TRIVIAL = 1;
   static final byte CONVERSION_NONTRIVIAL = 0;
   static final byte CONVERSION_NONE = 99;
   private static Callable symbol_iterator = (var0x, var1x, var2, var3x) -> {
      if (!(var2 instanceof NativeJavaObject)) {
         throw ScriptRuntime.typeErrorById("msg.incompat.call", SymbolKey.ITERATOR);
      } else {
         Object var4 = ((NativeJavaObject)var2).javaObject;
         if (!(var4 instanceof Iterable)) {
            throw ScriptRuntime.typeErrorById("msg.incompat.call", SymbolKey.ITERATOR);
         } else {
            return new NativeJavaObject.JavaIterableIterator(var1x, (Iterable)var4);
         }
      }
   };
   protected Scriptable prototype;
   protected Scriptable parent;
   protected transient Object javaObject;
   protected transient Class<?> staticType;
   protected transient JavaMembers members;
   private transient Map<String, FieldAndMethods> fieldAndMethods;
   protected transient boolean isAdapter;
   private static final Object COERCED_INTERFACE_KEY = "Coerced Interface";
   private static Method adapter_writeAdapterObject;
   private static Method adapter_readAdapterObject;

   static void init(ScriptableObject var0, boolean var1) {
      NativeJavaObject.JavaIterableIterator.init(var0, var1);
   }

   public NativeJavaObject() {
   }

   public NativeJavaObject(Scriptable var1, Object var2, Class<?> var3) {
      this(var1, var2, var3, false);
   }

   public NativeJavaObject(Scriptable var1, Object var2, Class<?> var3, boolean var4) {
      this.parent = var1;
      this.javaObject = var2;
      this.staticType = var3;
      this.isAdapter = var4;
      this.initMembers();
   }

   protected void initMembers() {
      Class var1;
      if (this.javaObject != null) {
         var1 = this.javaObject.getClass();
      } else {
         var1 = this.staticType;
      }

      this.members = JavaMembers.lookupClass(this.parent, var1, this.staticType, this.isAdapter);
      this.fieldAndMethods = this.members.getFieldAndMethodsObjects(this, this.javaObject, false);
   }

   @Override
   public boolean has(String var1, Scriptable var2) {
      return this.members.has(var1, false);
   }

   @Override
   public boolean has(int var1, Scriptable var2) {
      return false;
   }

   @Override
   public boolean has(Symbol var1, Scriptable var2) {
      return SymbolKey.ITERATOR.equals(var1) && this.javaObject instanceof Iterable;
   }

   @Override
   public Object get(String var1, Scriptable var2) {
      if (this.fieldAndMethods != null) {
         Object var3 = this.fieldAndMethods.get(var1);
         if (var3 != null) {
            return var3;
         }
      }

      return this.members.get(this, var1, this.javaObject, false);
   }

   @Override
   public Object get(Symbol var1, Scriptable var2) {
      return SymbolKey.ITERATOR.equals(var1) && this.javaObject instanceof Iterable ? symbol_iterator : Scriptable.NOT_FOUND;
   }

   @Override
   public Object get(int var1, Scriptable var2) {
      throw this.members.reportMemberNotFound(Integer.toString(var1));
   }

   @Override
   public void put(String var1, Scriptable var2, Object var3) {
      if (this.prototype != null && !this.members.has(var1, false)) {
         this.prototype.put(var1, this.prototype, var3);
      } else {
         this.members.put(this, var1, this.javaObject, var3, false);
      }
   }

   @Override
   public void put(Symbol var1, Scriptable var2, Object var3) {
      String var4 = var1.toString();
      if (this.prototype == null || this.members.has(var4, false)) {
         this.members.put(this, var4, this.javaObject, var3, false);
      } else if (this.prototype instanceof SymbolScriptable) {
         ((SymbolScriptable)this.prototype).put(var1, this.prototype, var3);
      }
   }

   @Override
   public void put(int var1, Scriptable var2, Object var3) {
      throw this.members.reportMemberNotFound(Integer.toString(var1));
   }

   @Override
   public boolean hasInstance(Scriptable var1) {
      return false;
   }

   @Override
   public void delete(String var1) {
   }

   @Override
   public void delete(Symbol var1) {
   }

   @Override
   public void delete(int var1) {
   }

   @Override
   public Scriptable getPrototype() {
      return this.prototype == null && this.javaObject instanceof String
         ? TopLevel.getBuiltinPrototype(ScriptableObject.getTopLevelScope(this.parent), TopLevel.Builtins.String)
         : this.prototype;
   }

   @Override
   public void setPrototype(Scriptable var1) {
      this.prototype = var1;
   }

   @Override
   public Scriptable getParentScope() {
      return this.parent;
   }

   @Override
   public void setParentScope(Scriptable var1) {
      this.parent = var1;
   }

   @Override
   public Object[] getIds() {
      return this.members.getIds(false);
   }

   @Deprecated
   public static Object wrap(Scriptable var0, Object var1, Class<?> var2) {
      Context var3 = Context.getContext();
      return var3.getWrapFactory().wrap(var3, var0, var1, var2);
   }

   @Override
   public Object unwrap() {
      return this.javaObject;
   }

   @Override
   public String getClassName() {
      return "JavaObject";
   }

   @Override
   public Object getDefaultValue(Class<?> var1) {
      if (var1 == null) {
         if (this.javaObject instanceof Boolean) {
            var1 = ScriptRuntime.BooleanClass;
         }

         if (this.javaObject instanceof Number) {
            var1 = ScriptRuntime.NumberClass;
         }
      }

      Object var2;
      if (var1 != null && var1 != ScriptRuntime.StringClass) {
         String var3;
         if (var1 == ScriptRuntime.BooleanClass) {
            var3 = "booleanValue";
         } else {
            if (var1 != ScriptRuntime.NumberClass) {
               throw Context.reportRuntimeErrorById("msg.default.value");
            }

            var3 = "doubleValue";
         }

         Object var4 = this.get(var3, this);
         if (var4 instanceof Function) {
            Function var5 = (Function)var4;
            var2 = var5.call(Context.getContext(), var5.getParentScope(), this, ScriptRuntime.emptyArgs);
         } else if (var1 == ScriptRuntime.NumberClass && this.javaObject instanceof Boolean) {
            boolean var6 = (Boolean)this.javaObject;
            var2 = var6 ? ScriptRuntime.wrapNumber(1.0) : ScriptRuntime.zeroObj;
         } else {
            var2 = this.javaObject.toString();
         }
      } else {
         var2 = this.javaObject.toString();
      }

      return var2;
   }

   public static boolean canConvert(Object var0, Class<?> var1) {
      int var2 = getConversionWeight(var0, var1);
      return var2 < 99;
   }

   static int getConversionWeight(Object var0, Class<?> var1) {
      int var2 = getJSTypeCode(var0);
      switch (var2) {
         case 0:
            if (var1 == ScriptRuntime.StringClass || var1 == ScriptRuntime.ObjectClass) {
               return 1;
            }
            break;
         case 1:
            if (!var1.isPrimitive()) {
               return 1;
            }
            break;
         case 2:
            if (var1 == boolean.class) {
               return 1;
            }

            if (var1 == ScriptRuntime.BooleanClass) {
               return 2;
            }

            if (var1 == ScriptRuntime.ObjectClass) {
               return 3;
            }

            if (var1 == ScriptRuntime.StringClass) {
               return 4;
            }
            break;
         case 3:
         case 9:
            if (var1.isPrimitive()) {
               if (var1 == double.class) {
                  return 1;
               }

               if (var1 != boolean.class) {
                  return 1 + getSizeRank(var1);
               }
            } else {
               if (var1 == ScriptRuntime.StringClass) {
                  return 9;
               }

               if (var1 == ScriptRuntime.BigIntegerClass) {
                  return 10;
               }

               if (var1 == ScriptRuntime.ObjectClass) {
                  return 11;
               }

               if (ScriptRuntime.NumberClass.isAssignableFrom(var1)) {
                  return 2;
               }
            }
            break;
         case 4:
            if (var1 == ScriptRuntime.StringClass) {
               return 1;
            }

            if (var1.isInstance(var0)) {
               return 2;
            }

            if (var1.isPrimitive()) {
               if (var1 == char.class) {
                  return 3;
               }

               if (var1 != boolean.class) {
                  return 4;
               }
            }
            break;
         case 5:
            if (var1 == ScriptRuntime.ClassClass) {
               return 1;
            }

            if (var1 == ScriptRuntime.ObjectClass) {
               return 3;
            }

            if (var1 == ScriptRuntime.StringClass) {
               return 4;
            }
            break;
         case 6:
         case 7:
            Object var3 = var0;
            if (var3 instanceof Wrapper) {
               var3 = ((Wrapper)var3).unwrap();
            }

            if (var1.isInstance(var3)) {
               return 0;
            }

            if (var1 == ScriptRuntime.StringClass) {
               return 2;
            }

            if (var1.isPrimitive() && var1 != boolean.class) {
               return var2 == 7 ? 99 : 2 + getSizeRank(var1);
            }
            break;
         case 8:
            if (var1 != ScriptRuntime.ObjectClass && var1.isInstance(var0)) {
               return 1;
            }

            if (var1.isArray()) {
               if (var0 instanceof NativeArray) {
                  return 2;
               }
            } else {
               if (var1 == ScriptRuntime.ObjectClass) {
                  return 3;
               }

               if (var1 == ScriptRuntime.StringClass) {
                  return 4;
               }

               if (var1 == ScriptRuntime.DateClass) {
                  if (var0 instanceof NativeDate) {
                     return 1;
                  }
               } else {
                  if (var1.isInterface()) {
                     if (var0 instanceof NativeFunction) {
                        return 1;
                     }

                     if (var0 instanceof NativeObject) {
                        return 2;
                     }

                     return 12;
                  }

                  if (var1.isPrimitive() && var1 != boolean.class) {
                     return 4 + getSizeRank(var1);
                  }
               }
            }
      }

      return 99;
   }

   static int getSizeRank(Class<?> var0) {
      if (var0 == double.class) {
         return 1;
      } else if (var0 == float.class) {
         return 2;
      } else if (var0 == long.class) {
         return 3;
      } else if (var0 == int.class) {
         return 4;
      } else if (var0 == short.class) {
         return 5;
      } else if (var0 == char.class) {
         return 6;
      } else if (var0 == byte.class) {
         return 7;
      } else {
         return var0 == boolean.class ? 99 : 8;
      }
   }

   private static int getJSTypeCode(Object var0) {
      if (var0 == null) {
         return 1;
      }

      if (var0 == Undefined.instance) {
         return 0;
      }

      if (var0 instanceof CharSequence) {
         return 4;
      }

      if (var0 instanceof BigInteger) {
         return 9;
      }

      if (var0 instanceof Number) {
         return 3;
      }

      if (var0 instanceof Boolean) {
         return 2;
      }

      if (var0 instanceof Scriptable) {
         if (var0 instanceof NativeJavaClass) {
            return 5;
         } else if (var0 instanceof NativeJavaArray) {
            return 7;
         } else {
            return var0 instanceof Wrapper ? 6 : 8;
         }
      } else {
         if (var0 instanceof Class) {
            return 5;
         }

         Class var1 = var0.getClass();
         return var1.isArray() ? 7 : 6;
      }
   }

   @Deprecated
   public static Object coerceType(Class<?> var0, Object var1) {
      return coerceTypeImpl(var0, var1);
   }

   static Object coerceTypeImpl(Class<?> var0, Object var1) {
      if (var1 != null && var1.getClass() == var0) {
         return var1;
      }

      int var2 = getJSTypeCode(var1);
      switch (var2) {
         case 0:
            if (var0 == ScriptRuntime.StringClass || var0 == ScriptRuntime.ObjectClass) {
               return "undefined";
            }

            reportConversionError("undefined", var0);
            break;
         case 1:
            if (var0.isPrimitive()) {
               reportConversionError(var1, var0);
            }

            return null;
         case 2:
            if (var0 == boolean.class || var0 == ScriptRuntime.BooleanClass || var0 == ScriptRuntime.ObjectClass) {
               return var1;
            }

            if (var0 == ScriptRuntime.StringClass) {
               return var1.toString();
            }

            reportConversionError(var1, var0);
            break;
         case 3:
         case 9:
            if (var0 == ScriptRuntime.StringClass) {
               return ScriptRuntime.toString(var1);
            }

            if (var0 == ScriptRuntime.ObjectClass) {
               Context var12 = Context.getCurrentContext();
               if (var12 != null && var12.hasFeature(18)) {
                  long var13 = Math.round(toDouble(var1));
                  if (var13 == toDouble(var1)) {
                     return coerceToNumber(long.class, var1);
                  }
               }

               return coerceToNumber(var2 == 9 ? BigInteger.class : double.class, var1);
            }

            if (var0.isPrimitive() && var0 != boolean.class || ScriptRuntime.NumberClass.isAssignableFrom(var0)) {
               return coerceToNumber(var0, var1);
            }

            reportConversionError(var1, var0);
            break;
         case 4:
            if (var0 == ScriptRuntime.StringClass || var0.isInstance(var1)) {
               return var1.toString();
            }

            if (var0 != char.class && var0 != ScriptRuntime.CharacterClass) {
               if (var0.isPrimitive() && var0 != boolean.class || ScriptRuntime.NumberClass.isAssignableFrom(var0)) {
                  return coerceToNumber(var0, var1);
               }

               reportConversionError(var1, var0);
               break;
            }

            if (((CharSequence)var1).length() == 1) {
               return ((CharSequence)var1).charAt(0);
            }

            return coerceToNumber(var0, var1);
         case 5:
            if (var1 instanceof Wrapper) {
               var1 = ((Wrapper)var1).unwrap();
            }

            if (var0 == ScriptRuntime.ClassClass || var0 == ScriptRuntime.ObjectClass) {
               return var1;
            }

            if (var0 == ScriptRuntime.StringClass) {
               return var1.toString();
            }

            reportConversionError(var1, var0);
            break;
         case 6:
         case 7:
            if (var1 instanceof Wrapper) {
               var1 = ((Wrapper)var1).unwrap();
            }

            if (var0.isPrimitive()) {
               if (var0 == boolean.class) {
                  reportConversionError(var1, var0);
               }

               return coerceToNumber(var0, var1);
            }

            if (var0 == ScriptRuntime.StringClass) {
               return var1.toString();
            }

            if (var0.isInstance(var1)) {
               return var1;
            }

            reportConversionError(var1, var0);
            break;
         case 8:
            if (var0 == ScriptRuntime.StringClass) {
               return ScriptRuntime.toString(var1);
            }

            if (var0.isPrimitive()) {
               if (var0 == boolean.class) {
                  reportConversionError(var1, var0);
               }

               return coerceToNumber(var0, var1);
            }

            if (var0.isInstance(var1)) {
               return var1;
            }

            if (var0 == ScriptRuntime.DateClass && var1 instanceof NativeDate) {
               double var11 = ((NativeDate)var1).getJSTimeValue();
               return new Date((long)var11);
            }

            if (var0.isArray() && var1 instanceof NativeArray) {
               NativeArray var3 = (NativeArray)var1;
               long var4 = var3.getLength();
               Class var6 = var0.getComponentType();
               Object var7 = Array.newInstance(var6, (int)var4);

               for (int var8 = 0; var8 < var4; var8++) {
                  try {
                     Array.set(var7, var8, coerceTypeImpl(var6, var3.get(var8, var3)));
                  } catch (EvaluatorException var10) {
                     reportConversionError(var1, var0);
                  }
               }

               return var7;
            }

            if (var1 instanceof Wrapper) {
               var1 = ((Wrapper)var1).unwrap();
               if (var0.isInstance(var1)) {
                  return var1;
               }

               reportConversionError(var1, var0);
            } else {
               if (var0.isInterface() && (var1 instanceof NativeObject || var1 instanceof Callable && var1 instanceof ScriptableObject)) {
                  return createInterfaceAdapter(var0, (ScriptableObject)var1);
               }

               reportConversionError(var1, var0);
            }
      }

      return var1;
   }

   protected static Object createInterfaceAdapter(Class<?> var0, ScriptableObject var1) {
      Object var2 = Kit.makeHashKeyFromPair(COERCED_INTERFACE_KEY, var0);
      Object var3 = var1.getAssociatedValue(var2);
      if (var3 != null) {
         return var3;
      }

      Context var4 = Context.getContext();
      Object var5 = InterfaceAdapter.create(var4, var0, var1);
      return var1.associateValue(var2, var5);
   }

   private static Object coerceToNumber(Class<?> var0, Object var1) {
      Class var2 = var1.getClass();
      if (var0 != char.class && var0 != ScriptRuntime.CharacterClass) {
         if (var0 != ScriptRuntime.ObjectClass && var0 != ScriptRuntime.DoubleClass && var0 != double.class) {
            if (var0 == ScriptRuntime.BigIntegerClass) {
               return var2 == ScriptRuntime.BigIntegerClass ? var1 : ScriptRuntime.toBigInt(var1);
            }

            if (var0 != ScriptRuntime.FloatClass && var0 != float.class) {
               if (var0 != ScriptRuntime.IntegerClass && var0 != int.class) {
                  if (var0 != ScriptRuntime.LongClass && var0 != long.class) {
                     if (var0 != ScriptRuntime.ShortClass && var0 != short.class) {
                        if (var0 != ScriptRuntime.ByteClass && var0 != byte.class) {
                           return toDouble(var1);
                        } else {
                           return var2 == ScriptRuntime.ByteClass ? var1 : (byte)toInteger(var1, ScriptRuntime.ByteClass, -128.0, 127.0);
                        }
                     } else {
                        return var2 == ScriptRuntime.ShortClass ? var1 : (short)toInteger(var1, ScriptRuntime.ShortClass, -32768.0, 32767.0);
                     }
                  } else {
                     if (var2 == ScriptRuntime.LongClass) {
                        return var1;
                     }

                     double var7 = Double.longBitsToDouble(4890909195324358655L);
                     double var8 = Double.longBitsToDouble(-4332462841530417152L);
                     return toInteger(var1, ScriptRuntime.LongClass, var8, var7);
                  }
               } else {
                  return var2 == ScriptRuntime.IntegerClass ? var1 : (int)toInteger(var1, ScriptRuntime.IntegerClass, -2.1474836E9F, 2.147483647E9);
               }
            } else {
               if (var2 == ScriptRuntime.FloatClass) {
                  return var1;
               }

               double var3 = toDouble(var1);
               if (!Double.isInfinite(var3) && !Double.isNaN(var3) && var3 != 0.0) {
                  double var5 = Math.abs(var3);
                  if (var5 < Float.MIN_VALUE) {
                     return var3 > 0.0 ? 0.0F : -0.0F;
                  } else {
                     return var5 > Float.MAX_VALUE ? var3 > 0.0 ? Float.POSITIVE_INFINITY : Float.NEGATIVE_INFINITY : (float)var3;
                  }
               } else {
                  return (float)var3;
               }
            }
         } else {
            return var2 == ScriptRuntime.DoubleClass ? var1 : toDouble(var1);
         }
      } else {
         return var2 == ScriptRuntime.CharacterClass ? var1 : (char)toInteger(var1, ScriptRuntime.CharacterClass, 0.0, 65535.0);
      }
   }

   private static double toDouble(Object var0) {
      if (var0 instanceof Number) {
         return ((Number)var0).doubleValue();
      }

      if (var0 instanceof String) {
         return ScriptRuntime.toNumber((String)var0);
      }

      if (var0 instanceof Scriptable) {
         return var0 instanceof Wrapper ? toDouble(((Wrapper)var0).unwrap()) : ScriptRuntime.toNumber(var0);
      }

      Method var1;
      try {
         var1 = var0.getClass().getMethod("doubleValue", (Class<?>[])null);
      } catch (NoSuchMethodException var5) {
         var1 = null;
      } catch (SecurityException var6) {
         var1 = null;
      }

      if (var1 != null) {
         try {
            return ((Number)var1.invoke(var0, (Object[])null)).doubleValue();
         } catch (IllegalAccessException var3) {
            reportConversionError(var0, double.class);
         } catch (InvocationTargetException var4) {
            reportConversionError(var0, double.class);
         }
      }

      return ScriptRuntime.toNumber(var0.toString());
   }

   private static long toInteger(Object var0, Class<?> var1, double var2, double var4) {
      double var6 = toDouble(var0);
      if (Double.isInfinite(var6) || Double.isNaN(var6)) {
         reportConversionError(ScriptRuntime.toString(var0), var1);
      }

      if (var6 > 0.0) {
         var6 = Math.floor(var6);
      } else {
         var6 = Math.ceil(var6);
      }

      if (var6 < var2 || var6 > var4) {
         reportConversionError(ScriptRuntime.toString(var0), var1);
      }

      return (long)var6;
   }

   static void reportConversionError(Object var0, Class<?> var1) {
      throw Context.reportRuntimeErrorById("msg.conversion.not.allowed", String.valueOf(var0), JavaMembers.javaSignature(var1));
   }

   private void writeObject(ObjectOutputStream var1) throws IOException {
      var1.defaultWriteObject();
      var1.writeBoolean(this.isAdapter);
      if (this.isAdapter) {
         if (adapter_writeAdapterObject == null) {
            throw new IOException();
         }

         Object[] var2 = new Object[]{this.javaObject, var1};

         try {
            adapter_writeAdapterObject.invoke(null, var2);
         } catch (Exception var4) {
            throw new IOException();
         }
      } else {
         var1.writeObject(this.javaObject);
      }

      if (this.staticType != null) {
         var1.writeObject(this.staticType.getName());
      } else {
         var1.writeObject(null);
      }
   }

   private void readObject(ObjectInputStream var1) throws IOException, ClassNotFoundException {
      var1.defaultReadObject();
      this.isAdapter = var1.readBoolean();
      if (this.isAdapter) {
         if (adapter_readAdapterObject == null) {
            throw new ClassNotFoundException();
         }

         Object[] var2 = new Object[]{this, var1};

         try {
            this.javaObject = adapter_readAdapterObject.invoke(null, var2);
         } catch (Exception var4) {
            throw new IOException();
         }
      } else {
         this.javaObject = var1.readObject();
      }

      String var5 = (String)var1.readObject();
      if (var5 != null) {
         this.staticType = Class.forName(var5);
      } else {
         this.staticType = null;
      }

      this.initMembers();
   }

   @Override
   public boolean equals(Object var1) {
      return var1 != null && var1.getClass().equals(this.getClass()) && Objects.equals(((NativeJavaObject)var1).javaObject, this.javaObject);
   }

   @Override
   public int hashCode() {
      return this.javaObject == null ? 0 : this.javaObject.hashCode();
   }

   static {
      Class[] var0 = new Class[2];
      Class var1 = Kit.classOrNull("org.mozilla.javascript.JavaAdapter");
      if (var1 != null) {
         try {
            var0[0] = ScriptRuntime.ObjectClass;
            var0[1] = Kit.classOrNull("java.io.ObjectOutputStream");
            adapter_writeAdapterObject = var1.getMethod("writeAdapterObject", var0);
            var0[0] = ScriptRuntime.ScriptableClass;
            var0[1] = Kit.classOrNull("java.io.ObjectInputStream");
            adapter_readAdapterObject = var1.getMethod("readAdapterObject", var0);
         } catch (NoSuchMethodException var3) {
            adapter_writeAdapterObject = null;
            adapter_readAdapterObject = null;
         }
      }
   }

   private static final class JavaIterableIterator extends ES6Iterator {
      private static final long serialVersionUID = 1L;
      private static final String ITERATOR_TAG = "JavaIterableIterator";
      private Iterator iterator;

      static void init(ScriptableObject var0, boolean var1) {
         ES6Iterator.init(var0, var1, new NativeJavaObject.JavaIterableIterator(), "JavaIterableIterator");
      }

      private JavaIterableIterator() {
      }

      JavaIterableIterator(Scriptable var1, Iterable var2) {
         super(var1, "JavaIterableIterator");
         this.iterator = var2.iterator();
      }

      @Override
      public String getClassName() {
         return "Java Iterable Iterator";
      }

      @Override
      protected boolean isDone(Context var1, Scriptable var2) {
         return !this.iterator.hasNext();
      }

      @Override
      protected Object nextValue(Context var1, Scriptable var2) {
         if (!this.iterator.hasNext()) {
            return Undefined.instance;
         }

         Object var3 = this.iterator.next();
         return var1.getWrapFactory().wrap(var1, this, var3, var3 == null ? null : var3.getClass());
      }

      @Override
      protected String getTag() {
         return "JavaIterableIterator";
      }
   }
}
