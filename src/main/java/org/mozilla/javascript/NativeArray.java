package org.mozilla.javascript;

import java.io.Serializable;
import java.lang.reflect.Array;
import java.util.AbstractList;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.Comparator;
import java.util.ConcurrentModificationException;
import java.util.Iterator;
import java.util.List;
import java.util.ListIterator;
import java.util.NoSuchElementException;
import org.mozilla.javascript.regexp.NativeRegExp;
import org.mozilla.javascript.xml.XMLObject;

public class NativeArray extends IdScriptableObject implements List {
   private static final long serialVersionUID = 7331366857676127338L;
   private static final Object ARRAY_TAG = "Array";
   private static final Long NEGATIVE_ONE = -1L;
   private static final int Id_length = 1;
   private static final int MAX_INSTANCE_ID = 1;
   private static final Comparator<Object> STRING_COMPARATOR = new NativeArray.StringLikeComparator();
   private static final Comparator<Object> DEFAULT_COMPARATOR = new NativeArray.ElementComparator();
   private static final int Id_constructor = 1;
   private static final int Id_toString = 2;
   private static final int Id_toLocaleString = 3;
   private static final int Id_toSource = 4;
   private static final int Id_join = 5;
   private static final int Id_reverse = 6;
   private static final int Id_sort = 7;
   private static final int Id_push = 8;
   private static final int Id_pop = 9;
   private static final int Id_shift = 10;
   private static final int Id_unshift = 11;
   private static final int Id_splice = 12;
   private static final int Id_concat = 13;
   private static final int Id_slice = 14;
   private static final int Id_indexOf = 15;
   private static final int Id_lastIndexOf = 16;
   private static final int Id_every = 17;
   private static final int Id_filter = 18;
   private static final int Id_forEach = 19;
   private static final int Id_map = 20;
   private static final int Id_some = 21;
   private static final int Id_find = 22;
   private static final int Id_findIndex = 23;
   private static final int Id_reduce = 24;
   private static final int Id_reduceRight = 25;
   private static final int Id_fill = 26;
   private static final int Id_keys = 27;
   private static final int Id_values = 28;
   private static final int Id_entries = 29;
   private static final int Id_includes = 30;
   private static final int Id_copyWithin = 31;
   private static final int Id_at = 32;
   private static final int Id_flat = 33;
   private static final int Id_flatMap = 34;
   private static final int MAX_PROTOTYPE_ID = 34;
   private static final int ConstructorId_join = -5;
   private static final int ConstructorId_reverse = -6;
   private static final int ConstructorId_sort = -7;
   private static final int ConstructorId_push = -8;
   private static final int ConstructorId_pop = -9;
   private static final int ConstructorId_shift = -10;
   private static final int ConstructorId_unshift = -11;
   private static final int ConstructorId_splice = -12;
   private static final int ConstructorId_concat = -13;
   private static final int ConstructorId_slice = -14;
   private static final int ConstructorId_indexOf = -15;
   private static final int ConstructorId_lastIndexOf = -16;
   private static final int ConstructorId_every = -17;
   private static final int ConstructorId_filter = -18;
   private static final int ConstructorId_forEach = -19;
   private static final int ConstructorId_map = -20;
   private static final int ConstructorId_some = -21;
   private static final int ConstructorId_find = -22;
   private static final int ConstructorId_findIndex = -23;
   private static final int ConstructorId_reduce = -24;
   private static final int ConstructorId_reduceRight = -25;
   private static final int ConstructorId_isArray = -26;
   private static final int ConstructorId_of = -27;
   private static final int ConstructorId_from = -28;
   private long length;
   private int lengthAttr = 6;
   private transient int modCount;
   private Object[] dense;
   private boolean denseOnly;
   private static int maximumInitialCapacity = 10000;
   private static final int DEFAULT_INITIAL_CAPACITY = 10;
   private static final double GROW_FACTOR = 1.5;
   private static final int MAX_PRE_GROW_SIZE = 1431655764;

   static void init(Context var0, Scriptable var1, boolean var2) {
      NativeArray var3 = new NativeArray(0L);
      IdFunctionObject var4 = var3.exportAsJSClass(34, var1, var2);
      ScriptRuntimeES6.addSymbolSpecies(var0, var1, var4);
   }

   static int getMaximumInitialCapacity() {
      return maximumInitialCapacity;
   }

   static void setMaximumInitialCapacity(int var0) {
      maximumInitialCapacity = var0;
   }

   public NativeArray(long var1) {
      this.denseOnly = var1 <= maximumInitialCapacity;
      if (this.denseOnly) {
         int var3 = (int)var1;
         if (var3 < 10) {
            var3 = 10;
         }

         this.dense = new Object[var3];
         Arrays.fill(this.dense, Scriptable.NOT_FOUND);
      }

      this.length = var1;
   }

   public NativeArray(Object[] var1) {
      this.denseOnly = true;
      this.dense = var1;
      this.length = var1.length;
   }

   @Override
   public String getClassName() {
      return "Array";
   }

   @Override
   protected int getMaxInstanceId() {
      return 1;
   }

   @Override
   protected void setInstanceIdAttributes(int var1, int var2) {
      if (var1 == 1) {
         this.lengthAttr = var2;
      }
   }

   @Override
   protected int findInstanceIdInfo(String var1) {
      return var1.equals("length") ? instanceIdInfo(this.lengthAttr, 1) : super.findInstanceIdInfo(var1);
   }

   @Override
   protected String getInstanceIdName(int var1) {
      return var1 == 1 ? "length" : super.getInstanceIdName(var1);
   }

   @Override
   protected Object getInstanceIdValue(int var1) {
      return var1 == 1 ? ScriptRuntime.wrapNumber(this.length) : super.getInstanceIdValue(var1);
   }

   @Override
   protected void setInstanceIdValue(int var1, Object var2) {
      if (var1 == 1) {
         this.setLength(var2);
      } else {
         super.setInstanceIdValue(var1, var2);
      }
   }

   @Override
   protected void fillConstructorProperties(IdFunctionObject var1) {
      this.addIdFunctionProperty(var1, ARRAY_TAG, -5, "join", 1);
      this.addIdFunctionProperty(var1, ARRAY_TAG, -6, "reverse", 0);
      this.addIdFunctionProperty(var1, ARRAY_TAG, -7, "sort", 1);
      this.addIdFunctionProperty(var1, ARRAY_TAG, -8, "push", 1);
      this.addIdFunctionProperty(var1, ARRAY_TAG, -9, "pop", 0);
      this.addIdFunctionProperty(var1, ARRAY_TAG, -10, "shift", 0);
      this.addIdFunctionProperty(var1, ARRAY_TAG, -11, "unshift", 1);
      this.addIdFunctionProperty(var1, ARRAY_TAG, -12, "splice", 2);
      this.addIdFunctionProperty(var1, ARRAY_TAG, -13, "concat", 1);
      this.addIdFunctionProperty(var1, ARRAY_TAG, -14, "slice", 2);
      this.addIdFunctionProperty(var1, ARRAY_TAG, -15, "indexOf", 1);
      this.addIdFunctionProperty(var1, ARRAY_TAG, -16, "lastIndexOf", 1);
      this.addIdFunctionProperty(var1, ARRAY_TAG, -17, "every", 1);
      this.addIdFunctionProperty(var1, ARRAY_TAG, -18, "filter", 1);
      this.addIdFunctionProperty(var1, ARRAY_TAG, -19, "forEach", 1);
      this.addIdFunctionProperty(var1, ARRAY_TAG, -20, "map", 1);
      this.addIdFunctionProperty(var1, ARRAY_TAG, -21, "some", 1);
      this.addIdFunctionProperty(var1, ARRAY_TAG, -22, "find", 1);
      this.addIdFunctionProperty(var1, ARRAY_TAG, -23, "findIndex", 1);
      this.addIdFunctionProperty(var1, ARRAY_TAG, -24, "reduce", 1);
      this.addIdFunctionProperty(var1, ARRAY_TAG, -25, "reduceRight", 1);
      this.addIdFunctionProperty(var1, ARRAY_TAG, -26, "isArray", 1);
      this.addIdFunctionProperty(var1, ARRAY_TAG, -27, "of", 0);
      this.addIdFunctionProperty(var1, ARRAY_TAG, -28, "from", 1);
      super.fillConstructorProperties(var1);
   }

   @Override
   protected void initPrototypeId(int var1) {
      Object var3 = null;
      String var2;
      byte var4;
      switch (var1) {
         case 1:
            var4 = 1;
            var2 = "constructor";
            break;
         case 2:
            var4 = 0;
            var2 = "toString";
            break;
         case 3:
            var4 = 0;
            var2 = "toLocaleString";
            break;
         case 4:
            var4 = 0;
            var2 = "toSource";
            break;
         case 5:
            var4 = 1;
            var2 = "join";
            break;
         case 6:
            var4 = 0;
            var2 = "reverse";
            break;
         case 7:
            var4 = 1;
            var2 = "sort";
            break;
         case 8:
            var4 = 1;
            var2 = "push";
            break;
         case 9:
            var4 = 0;
            var2 = "pop";
            break;
         case 10:
            var4 = 0;
            var2 = "shift";
            break;
         case 11:
            var4 = 1;
            var2 = "unshift";
            break;
         case 12:
            var4 = 2;
            var2 = "splice";
            break;
         case 13:
            var4 = 1;
            var2 = "concat";
            break;
         case 14:
            var4 = 2;
            var2 = "slice";
            break;
         case 15:
            var4 = 1;
            var2 = "indexOf";
            break;
         case 16:
            var4 = 1;
            var2 = "lastIndexOf";
            break;
         case 17:
            var4 = 1;
            var2 = "every";
            break;
         case 18:
            var4 = 1;
            var2 = "filter";
            break;
         case 19:
            var4 = 1;
            var2 = "forEach";
            break;
         case 20:
            var4 = 1;
            var2 = "map";
            break;
         case 21:
            var4 = 1;
            var2 = "some";
            break;
         case 22:
            var4 = 1;
            var2 = "find";
            break;
         case 23:
            var4 = 1;
            var2 = "findIndex";
            break;
         case 24:
            var4 = 1;
            var2 = "reduce";
            break;
         case 25:
            var4 = 1;
            var2 = "reduceRight";
            break;
         case 26:
            var4 = 1;
            var2 = "fill";
            break;
         case 27:
            var4 = 0;
            var2 = "keys";
            break;
         case 28:
            var4 = 0;
            var2 = "values";
            break;
         case 29:
            var4 = 0;
            var2 = "entries";
            break;
         case 30:
            var4 = 1;
            var2 = "includes";
            break;
         case 31:
            var4 = 2;
            var2 = "copyWithin";
            break;
         case 32:
            var4 = 1;
            var2 = "at";
            break;
         case 33:
            var4 = 0;
            var2 = "flat";
            break;
         case 34:
            var4 = 1;
            var2 = "flatMap";
            break;
         default:
            throw new IllegalArgumentException(String.valueOf(var1));
      }

      this.initPrototypeMethod(ARRAY_TAG, var1, var2, (String)var3, var4);
   }

   @Override
   public Object execIdCall(IdFunctionObject var1, Context var2, Scriptable var3, Scriptable var4, Object[] var5) {
      if (!var1.hasTag(ARRAY_TAG)) {
         return super.execIdCall(var1, var2, var3, var4, var5);
      }

      int var6 = var1.methodId();

      while (true) {
         switch (var6) {
            case -28:
               return js_from(var2, var3, var4, var5);
            case -27:
               return js_of(var2, var3, var4, var5);
            case -26:
               return var5.length > 0 && js_isArray(var5[0]);
            case -25:
            case -24:
            case -23:
            case -22:
            case -21:
            case -20:
            case -19:
            case -18:
            case -17:
            case -16:
            case -15:
            case -14:
            case -13:
            case -12:
            case -11:
            case -10:
            case -9:
            case -8:
            case -7:
            case -6:
            case -5:
               if (var5.length > 0) {
                  var4 = ScriptRuntime.toObject(var2, var3, var5[0]);
                  Object[] var11 = new Object[var5.length - 1];
                  System.arraycopy(var5, 1, var11, 0, var11.length);
                  var5 = var11;
               }

               var6 = -var6;
               break;
            case -4:
            case -3:
            case -2:
            case -1:
            case 0:
            default:
               throw new IllegalArgumentException("Array.prototype has no method: " + var1.getFunctionName());
            case 1:
               boolean var7 = var4 == null;
               if (!var7) {
                  return var1.construct(var2, var3, var5);
               }

               return jsConstructor(var2, var3, var5);
            case 2:
               return toStringHelper(var2, var3, var4, var2.hasFeature(4), false);
            case 3:
               return toStringHelper(var2, var3, var4, false, true);
            case 4:
               return toStringHelper(var2, var3, var4, true, false);
            case 5:
               return js_join(var2, var3, var4, var5);
            case 6:
               return js_reverse(var2, var3, var4, var5);
            case 7:
               return js_sort(var2, var3, var4, var5);
            case 8:
               return js_push(var2, var3, var4, var5);
            case 9:
               return js_pop(var2, var3, var4, var5);
            case 10:
               return js_shift(var2, var3, var4, var5);
            case 11:
               return js_unshift(var2, var3, var4, var5);
            case 12:
               return js_splice(var2, var3, var4, var5);
            case 13:
               return js_concat(var2, var3, var4, var5);
            case 14:
               return js_slice(var2, var3, var4, var5);
            case 15:
               return js_indexOf(var2, var3, var4, var5);
            case 16:
               return js_lastIndexOf(var2, var3, var4, var5);
            case 17:
            case 18:
            case 19:
            case 20:
            case 21:
            case 22:
            case 23:
               return iterativeMethod(var2, var1, var3, var4, var5);
            case 24:
            case 25:
               return reduceMethod(var2, var6, var3, var4, var5);
            case 26:
               return js_fill(var2, var3, var4, var5);
            case 27:
               var4 = ScriptRuntime.toObject(var2, var3, var4);
               return new NativeArrayIterator(var3, var4, NativeArrayIterator.ARRAY_ITERATOR_TYPE.KEYS);
            case 28:
               var4 = ScriptRuntime.toObject(var2, var3, var4);
               return new NativeArrayIterator(var3, var4, NativeArrayIterator.ARRAY_ITERATOR_TYPE.VALUES);
            case 29:
               var4 = ScriptRuntime.toObject(var2, var3, var4);
               return new NativeArrayIterator(var3, var4, NativeArrayIterator.ARRAY_ITERATOR_TYPE.ENTRIES);
            case 30:
               return js_includes(var2, var3, var4, var5);
            case 31:
               return js_copyWithin(var2, var3, var4, var5);
            case 32:
               return js_at(var2, var3, var4, var5);
            case 33:
               return js_flat(var2, var3, var4, var5);
            case 34:
               return js_flatMap(var2, var3, var4, var5);
         }
      }
   }

   @Override
   public void setPrototype(Scriptable var1) {
      super.setPrototype(var1);
      if (!(var1 instanceof NativeArray)) {
         this.setDenseOnly(false);
      }
   }

   @Override
   public Object get(int var1, Scriptable var2) {
      if (!this.denseOnly && this.isGetterOrSetter(null, var1, false)) {
         return super.get(var1, var2);
      } else {
         return this.dense != null && 0 <= var1 && var1 < this.dense.length ? this.dense[var1] : super.get(var1, var2);
      }
   }

   @Override
   public boolean has(int var1, Scriptable var2) {
      if (!this.denseOnly && this.isGetterOrSetter(null, var1, false)) {
         return super.has(var1, var2);
      } else {
         return this.dense != null && 0 <= var1 && var1 < this.dense.length ? this.dense[var1] != NOT_FOUND : super.has(var1, var2);
      }
   }

   @Override
   public boolean has(Symbol var1, Scriptable var2) {
      return SymbolKey.ITERATOR.equals(var1) ? super.has("values", var2) : super.has(var1, var2);
   }

   @Override
   public Object get(Symbol var1, Scriptable var2) {
      return SymbolKey.ITERATOR.equals(var1) ? super.get("values", var2) : super.get(var1, var2);
   }

   @Override
   public void put(Symbol var1, Scriptable var2, Object var3) {
      if (SymbolKey.ITERATOR.equals(var1)) {
         super.put("values", var2, var3);
      }

      super.put(var1, var2, var3);
   }

   @Override
   public void delete(Symbol var1) {
      if (SymbolKey.ITERATOR.equals(var1)) {
         super.delete("values");
      }

      super.delete(var1);
   }

   private static long toArrayIndex(Object var0) {
      if (var0 instanceof String) {
         return toArrayIndex((String)var0);
      } else {
         return var0 instanceof Number ? toArrayIndex(((Number)var0).doubleValue()) : -1L;
      }
   }

   private static long toArrayIndex(String var0) {
      long var1 = toArrayIndex(ScriptRuntime.toNumber(var0));
      return Long.toString(var1).equals(var0) ? var1 : -1L;
   }

   private static long toArrayIndex(double var0) {
      if (!Double.isNaN(var0)) {
         long var2 = ScriptRuntime.toUint32(var0);
         if (var2 == var0 && var2 != 4294967295L) {
            return var2;
         }
      }

      return -1L;
   }

   private static int toDenseIndex(Object var0) {
      long var1 = toArrayIndex(var0);
      return 0L <= var1 && var1 < 2147483647L ? (int)var1 : -1;
   }

   @Override
   public void put(String var1, Scriptable var2, Object var3) {
      super.put(var1, var2, var3);
      if (var2 == this) {
         long var4 = toArrayIndex(var1);
         if (var4 >= this.length) {
            this.length = var4 + 1L;
            this.modCount++;
            this.denseOnly = false;
         }
      }
   }

   private boolean ensureCapacity(int var1) {
      if (var1 > this.dense.length) {
         if (var1 > 1431655764) {
            this.denseOnly = false;
            return false;
         }

         var1 = Math.max(var1, (int)(this.dense.length * 1.5));
         Object[] var2 = new Object[var1];
         System.arraycopy(this.dense, 0, var2, 0, this.dense.length);
         Arrays.fill(var2, this.dense.length, var2.length, Scriptable.NOT_FOUND);
         this.dense = var2;
      }

      return true;
   }

   @Override
   public void put(int var1, Scriptable var2, Object var3) {
      if (var2 == this && !this.isSealed() && this.dense != null && 0 <= var1 && (this.denseOnly || !this.isGetterOrSetter(null, var1, true))) {
         if (!this.isExtensible() && this.length <= var1) {
            return;
         }

         if (var1 < this.dense.length) {
            this.dense[var1] = var3;
            if (this.length <= var1) {
               this.length = var1 + 1L;
               this.modCount++;
            }

            return;
         }

         if (this.denseOnly && var1 < this.dense.length * 1.5 && this.ensureCapacity(var1 + 1)) {
            this.dense[var1] = var3;
            this.length = var1 + 1L;
            this.modCount++;
            return;
         }

         this.denseOnly = false;
      }

      super.put(var1, var2, var3);
      if (var2 == this && (this.lengthAttr & 1) == 0 && this.length <= var1) {
         this.length = var1 + 1L;
         this.modCount++;
      }
   }

   @Override
   public void delete(int var1) {
      if (this.dense == null || 0 > var1 || var1 >= this.dense.length || this.isSealed() || !this.denseOnly && this.isGetterOrSetter(null, var1, true)) {
         super.delete(var1);
      } else {
         this.dense[var1] = NOT_FOUND;
      }
   }

   @Override
   public Object[] getIds(boolean var1, boolean var2) {
      Object[] var3 = super.getIds(var1, var2);
      if (this.dense == null) {
         return var3;
      }

      int var4 = this.dense.length;
      long var5 = this.length;
      if (var4 > var5) {
         var4 = (int)var5;
      }

      if (var4 == 0) {
         return var3;
      }

      int var7 = var3.length;
      Object[] var8 = new Object[var4 + var7];
      int var9 = 0;

      for (int var10 = 0; var10 != var4; var10++) {
         if (this.dense[var10] != NOT_FOUND) {
            var8[var9] = var10;
            var9++;
         }
      }

      if (var9 != var4) {
         Object[] var11 = new Object[var9 + var7];
         System.arraycopy(var8, 0, var11, 0, var9);
         var8 = var11;
      }

      System.arraycopy(var3, 0, var8, var9, var7);
      return var8;
   }

   public List<Integer> getIndexIds() {
      Object[] var1 = this.getIds();
      ArrayList var2 = new ArrayList(var1.length);

      for (Object var6 : var1) {
         int var7 = ScriptRuntime.toInt32(var6);
         if (var7 >= 0 && ScriptRuntime.toString(var7).equals(ScriptRuntime.toString(var6))) {
            var2.add(var7);
         }
      }

      return var2;
   }

   @Override
   public Object getDefaultValue(Class<?> var1) {
      if (var1 == ScriptRuntime.NumberClass) {
         Context var2 = Context.getContext();
         if (var2.getLanguageVersion() == 120) {
            return this.length;
         }
      }

      return super.getDefaultValue(var1);
   }

   private ScriptableObject defaultIndexPropertyDescriptor(Object var1) {
      Scriptable var2 = this.getParentScope();
      if (var2 == null) {
         var2 = this;
      }

      NativeObject var3 = new NativeObject();
      ScriptRuntime.setBuiltinProtoAndParent(var3, var2, TopLevel.Builtins.Object);
      var3.defineProperty("value", var1, 0);
      var3.defineProperty("writable", Boolean.TRUE, 0);
      var3.defineProperty("enumerable", Boolean.TRUE, 0);
      var3.defineProperty("configurable", Boolean.TRUE, 0);
      return var3;
   }

   @Override
   public int getAttributes(int var1) {
      return this.dense != null && var1 >= 0 && var1 < this.dense.length && this.dense[var1] != NOT_FOUND ? 0 : super.getAttributes(var1);
   }

   @Override
   protected ScriptableObject getOwnPropertyDescriptor(Context var1, Object var2) {
      if (this.dense != null) {
         int var3 = toDenseIndex(var2);
         if (0 <= var3 && var3 < this.dense.length && this.dense[var3] != NOT_FOUND) {
            Object var4 = this.dense[var3];
            return this.defaultIndexPropertyDescriptor(var4);
         }
      }

      return super.getOwnPropertyDescriptor(var1, var2);
   }

   @Override
   protected void defineOwnProperty(Context var1, Object var2, ScriptableObject var3, boolean var4) {
      long var5 = toArrayIndex(var2);
      if (var5 >= this.length) {
         this.length = var5 + 1L;
         this.modCount++;
      }

      if (var5 != -1L && this.dense != null) {
         Object[] var7 = this.dense;
         this.dense = null;
         this.denseOnly = false;

         for (int var8 = 0; var8 < var7.length; var8++) {
            if (var7[var8] != NOT_FOUND) {
               if (!this.isExtensible()) {
                  this.setAttributes(var8, 0);
               }

               this.put(var8, this, var7[var8]);
            }
         }
      }

      super.defineOwnProperty(var1, var2, var3, var4);
      if ("length".equals(var2)) {
         this.lengthAttr = this.getAttributes("length");
      }
   }

   private static Object jsConstructor(Context var0, Scriptable var1, Object[] var2) {
      if (var2.length == 0) {
         return new NativeArray(0L);
      }

      if (var0.getLanguageVersion() == 120) {
         return new NativeArray(var2);
      }

      Object var3 = var2[0];
      if (var2.length <= 1 && var3 instanceof Number) {
         long var4 = ScriptRuntime.toUint32(var3);
         if (var4 != ((Number)var3).doubleValue()) {
            String var6 = ScriptRuntime.getMessageById("msg.arraylength.bad");
            throw ScriptRuntime.rangeError(var6);
         } else {
            return new NativeArray(var4);
         }
      } else {
         return new NativeArray(var2);
      }
   }

   private static Scriptable callConstructorOrCreateArray(Context var0, Scriptable var1, Scriptable var2, long var3, boolean var5) {
      Scriptable var6 = null;
      if (var2 instanceof Function) {
         try {
            Object[] var7 = !var5 && var3 <= 0L ? ScriptRuntime.emptyArgs : new Object[]{var3};
            var6 = ((Function)var2).construct(var0, var1, var7);
         } catch (EcmaError var8) {
            if (!"TypeError".equals(var8.getName())) {
               throw var8;
            }
         }
      }

      if (var6 == null) {
         var6 = var0.newArray(var1, var3 > 2147483647L ? 0 : (int)var3);
      }

      return var6;
   }

   private static Object js_from(Context var0, Scriptable var1, Scriptable var2, Object[] var3) {
      Scriptable var4 = ScriptRuntime.toObject(var1, var3.length >= 1 ? var3[0] : Undefined.instance);
      Object var5 = var3.length >= 2 ? var3[1] : Undefined.instance;
      Scriptable var6 = Undefined.SCRIPTABLE_UNDEFINED;
      boolean var7 = !Undefined.isUndefined(var5);
      Function var8 = null;
      if (var7) {
         if (!(var5 instanceof Function)) {
            throw ScriptRuntime.typeErrorById("msg.map.function.not");
         }

         var8 = (Function)var5;
         if (var3.length >= 3) {
            var6 = ensureScriptable(var3[2]);
         }
      }

      Object var9 = ScriptableObject.getProperty(var4, SymbolKey.ITERATOR);
      if (!(var4 instanceof NativeArray) && var9 != Scriptable.NOT_FOUND && !Undefined.isUndefined(var9)) {
         Object var10 = ScriptRuntime.callIterator(var4, var0, var1);
         if (!Undefined.isUndefined(var10)) {
            Scriptable var11 = callConstructorOrCreateArray(var0, var1, var2, 0L, false);
            long var28 = 0L;

            try (IteratorLikeIterable var14 = new IteratorLikeIterable(var0, var1, var10)) {
               for (Object var17 : var14) {
                  if (var7) {
                     var17 = var8.call(var0, var1, var6, new Object[]{var17, var28});
                  }

                  defineElem(var0, var11, var28, var17);
                  var28++;
               }
            }

            setLengthProperty(var0, var11, var28);
            return var11;
         }
      }

      long var27 = getLengthProperty(var0, var4);
      Scriptable var12 = callConstructorOrCreateArray(var0, var1, var2, var27, true);

      for (long var13 = 0L; var13 < var27; var13++) {
         Object var15 = getElem(var0, var4, var13);
         if (var7) {
            var15 = var8.call(var0, var1, var6, new Object[]{var15, var13});
         }

         defineElem(var0, var12, var13, var15);
      }

      setLengthProperty(var0, var12, var27);
      return var12;
   }

   private static Object js_of(Context var0, Scriptable var1, Scriptable var2, Object[] var3) {
      Scriptable var4 = callConstructorOrCreateArray(var0, var1, var2, var3.length, true);
      if (var0.getLanguageVersion() >= 200 && var4 instanceof ScriptableObject) {
         ScriptableObject var7 = ScriptableObject.buildDataDescriptor(var4, null, 0);

         for (int var6 = 0; var6 < var3.length; var6++) {
            var7.put("value", var7, var3[var6]);
            ((ScriptableObject)var4).defineOwnProperty(var0, var6, var7);
         }
      } else {
         for (int var5 = 0; var5 < var3.length; var5++) {
            defineElem(var0, var4, var5, var3[var5]);
         }
      }

      setLengthProperty(var0, var4, var3.length);
      return var4;
   }

   public long getLength() {
      return this.length;
   }

   @Deprecated
   public long jsGet_length() {
      return this.getLength();
   }

   void setDenseOnly(boolean var1) {
      if (var1 && !this.denseOnly) {
         throw new IllegalArgumentException();
      }

      this.denseOnly = var1;
   }

   private void setLength(Object var1) {
      if ((this.lengthAttr & 1) == 0) {
         double var2 = ScriptRuntime.toNumber(var1);
         long var4 = ScriptRuntime.toUint32(var2);
         if (var4 != var2) {
            String var15 = ScriptRuntime.getMessageById("msg.arraylength.bad");
            throw ScriptRuntime.rangeError(var15);
         }

         if (this.denseOnly) {
            if (var4 < this.length) {
               Arrays.fill(this.dense, (int)var4, this.dense.length, NOT_FOUND);
               this.length = var4;
               this.modCount++;
               return;
            }

            if (var4 < 1431655764L && var4 < this.length * 1.5 && this.ensureCapacity((int)var4)) {
               this.length = var4;
               this.modCount++;
               return;
            }

            this.denseOnly = false;
         }

         if (var4 < this.length) {
            if (this.length - var4 > 4096L) {
               Object[] var6 = this.getIds();

               for (Object var10 : var6) {
                  if (var10 instanceof String) {
                     String var11 = (String)var10;
                     long var12 = toArrayIndex(var11);
                     if (var12 >= var4) {
                        this.delete(var11);
                     }
                  } else {
                     int var16 = (Integer)var10;
                     if (var16 >= var4) {
                        this.delete(var16);
                     }
                  }
               }
            } else {
               for (long var14 = var4; var14 < this.length; var14++) {
                  deleteElem(this, var14);
               }
            }
         }

         this.length = var4;
         this.modCount++;
      }
   }

   static long getLengthProperty(Context var0, Scriptable var1) {
      if (var1 instanceof NativeString) {
         return ((NativeString)var1).getLength();
      } else if (var1 instanceof NativeArray) {
         return ((NativeArray)var1).getLength();
      } else if (var1 instanceof XMLObject) {
         Callable var5 = (Callable)var1.get("length", var1);
         return ((Number)var5.call(var0, var1, var1, ScriptRuntime.emptyArgs)).longValue();
      } else {
         Object var2 = ScriptableObject.getProperty(var1, "length");
         if (var2 == Scriptable.NOT_FOUND) {
            return 0L;
         } else {
            double var3 = ScriptRuntime.toNumber(var2);
            if (var3 > 9.007199254740991E15) {
               return 9007199254740991L;
            } else {
               return var3 < 0.0 ? 0L : (long)var3;
            }
         }
      }
   }

   private static Object setLengthProperty(Context var0, Scriptable var1, long var2) {
      Number var4 = ScriptRuntime.wrapNumber(var2);
      ScriptableObject.putProperty(var1, "length", var4);
      return var4;
   }

   private static void deleteElem(Scriptable var0, long var1) {
      int var3 = (int)var1;
      if (var3 == var1) {
         var0.delete(var3);
      } else {
         var0.delete(Long.toString(var1));
      }
   }

   private static Object getElem(Context var0, Scriptable var1, long var2) {
      Object var4 = getRawElem(var1, var2);
      return var4 != Scriptable.NOT_FOUND ? var4 : Undefined.instance;
   }

   private static Object getRawElem(Scriptable var0, long var1) {
      return var1 > 2147483647L ? ScriptableObject.getProperty(var0, Long.toString(var1)) : ScriptableObject.getProperty(var0, (int)var1);
   }

   private static void defineElem(Context var0, Scriptable var1, long var2, Object var4) {
      if (var2 > 2147483647L) {
         String var5 = Long.toString(var2);
         var1.put(var5, var1, var4);
      } else {
         var1.put((int)var2, var1, var4);
      }
   }

   private static void defineElemOrThrow(Context var0, Scriptable var1, long var2, Object var4) {
      if (var2 > 9.007199254740991E15) {
         throw ScriptRuntime.typeErrorById("msg.arraylength.too.big", String.valueOf(var2));
      }

      defineElem(var0, var1, var2, var4);
   }

   private static void setElem(Context var0, Scriptable var1, long var2, Object var4) {
      if (var2 > 2147483647L) {
         String var5 = Long.toString(var2);
         ScriptableObject.putProperty(var1, var5, var4);
      } else {
         ScriptableObject.putProperty(var1, (int)var2, var4);
      }
   }

   private static void setRawElem(Context var0, Scriptable var1, long var2, Object var4) {
      if (var4 == NOT_FOUND) {
         deleteElem(var1, var2);
      } else {
         setElem(var0, var1, var2, var4);
      }
   }

   private static String toStringHelper(Context var0, Scriptable var1, Scriptable var2, boolean var3, boolean var4) {
      Scriptable var5 = ScriptRuntime.toObject(var0, var1, var2);
      long var6 = getLengthProperty(var0, var5);
      StringBuilder var8 = new StringBuilder(256);
      String var9;
      if (var3) {
         var8.append('[');
         var9 = ", ";
      } else {
         var9 = ",";
      }

      boolean var10 = false;
      long var11 = 0L;
      boolean var13;
      boolean var14;
      if (var0.iterating == null) {
         var13 = true;
         var14 = false;
         var0.iterating = new ObjToIntMap(31);
      } else {
         var13 = false;
         var14 = var0.iterating.has(var5);
      }

      try {
         if (!var14) {
            var0.iterating.put(var5, 0);
            boolean var15 = !var3 || var0.getLanguageVersion() < 150;

            for (var11 = 0L; var11 < var6; var11++) {
               if (var11 > 0L) {
                  var8.append(var9);
               }

               Object var16 = getRawElem(var5, var11);
               if (var16 != NOT_FOUND && (!var15 || var16 != null && var16 != Undefined.instance)) {
                  var10 = true;
                  if (var3) {
                     var8.append(ScriptRuntime.uneval(var0, var1, var16));
                  } else if (var16 instanceof String) {
                     var8.append((String)var16);
                  } else {
                     if (var4) {
                        Callable var17 = ScriptRuntime.getPropFunctionAndThis(var16, "toLocaleString", var0, var1);
                        Scriptable var18 = ScriptRuntime.lastStoredScriptable(var0);
                        var16 = var17.call(var0, var1, var18, ScriptRuntime.emptyArgs);
                     }

                     var8.append(ScriptRuntime.toString(var16));
                  }
               } else {
                  var10 = false;
               }
            }

            var0.iterating.remove(var5);
         }
      } finally {
         if (var13) {
            var0.iterating = null;
         }
      }

      if (var3) {
         if (!var10 && var11 > 0L) {
            var8.append(", ]");
         } else {
            var8.append(']');
         }
      }

      return var8.toString();
   }

   private static Function getCallbackArg(Context var0, Object var1) {
      if (!(var1 instanceof Function)) {
         throw ScriptRuntime.notFunctionError(var1);
      } else if (var0.getLanguageVersion() >= 200 && var1 instanceof NativeRegExp) {
         throw ScriptRuntime.notFunctionError(var1);
      } else {
         return (Function)var1;
      }
   }

   private static String js_join(Context var0, Scriptable var1, Scriptable var2, Object[] var3) {
      Scriptable var4 = ScriptRuntime.toObject(var0, var1, var2);
      long var5 = getLengthProperty(var0, var4);
      int var7 = (int)var5;
      if (var5 != var7) {
         throw Context.reportRuntimeErrorById("msg.arraylength.too.big", String.valueOf(var5));
      }

      String var8 = var3.length >= 1 && var3[0] != Undefined.instance ? ScriptRuntime.toString(var3[0]) : ",";
      if (var4 instanceof NativeArray) {
         NativeArray var9 = (NativeArray)var4;
         if (var9.denseOnly) {
            StringBuilder var16 = new StringBuilder();

            for (int var18 = 0; var18 < var7; var18++) {
               if (var18 != 0) {
                  var16.append(var8);
               }

               if (var18 < var9.dense.length) {
                  Object var20 = var9.dense[var18];
                  if (var20 != null && var20 != Undefined.instance && var20 != Scriptable.NOT_FOUND) {
                     var16.append(ScriptRuntime.toString(var20));
                  }
               }
            }

            return var16.toString();
         }
      }

      if (var7 == 0) {
         return "";
      }

      String[] var14 = new String[var7];
      int var10 = 0;

      for (int var11 = 0; var11 != var7; var11++) {
         Object var12 = getElem(var0, var4, var11);
         if (var12 != null && var12 != Undefined.instance) {
            String var13 = ScriptRuntime.toString(var12);
            var10 += var13.length();
            var14[var11] = var13;
         }
      }

      var10 += (var7 - 1) * var8.length();
      StringBuilder var17 = new StringBuilder(var10);

      for (int var19 = 0; var19 != var7; var19++) {
         if (var19 != 0) {
            var17.append(var8);
         }

         String var21 = var14[var19];
         if (var21 != null) {
            var17.append(var21);
         }
      }

      return var17.toString();
   }

   private static Scriptable js_reverse(Context var0, Scriptable var1, Scriptable var2, Object[] var3) {
      Scriptable var4 = ScriptRuntime.toObject(var0, var1, var2);
      if (var4 instanceof NativeArray) {
         NativeArray var5 = (NativeArray)var4;
         if (var5.denseOnly) {
            int var6 = 0;

            for (int var16 = (int)var5.length - 1; var6 < var16; var16--) {
               Object var8 = var5.dense[var6];
               var5.dense[var6] = var5.dense[var16];
               var5.dense[var16] = var8;
               var6++;
            }

            return var4;
         }
      }

      long var15 = getLengthProperty(var0, var4);
      long var7 = var15 / 2L;

      for (long var9 = 0L; var9 < var7; var9++) {
         long var11 = var15 - var9 - 1L;
         Object var13 = getRawElem(var4, var9);
         Object var14 = getRawElem(var4, var11);
         setRawElem(var0, var4, var9, var14);
         setRawElem(var0, var4, var11, var13);
      }

      return var4;
   }

   private static Scriptable js_sort(final Context var0, final Scriptable var1, Scriptable var2, Object[] var3) {
      Scriptable var4 = ScriptRuntime.toObject(var0, var1, var2);
      Comparator var5;
      if (var3.length > 0 && Undefined.instance != var3[0]) {
         final Callable var6 = ScriptRuntime.getValueFunctionAndThis(var3[0], var0);
         final Scriptable var7 = ScriptRuntime.lastStoredScriptable(var0);
         final Object[] var8 = new Object[2];
         var5 = new NativeArray.ElementComparator(new Comparator<Object>() {
            @Override
            public int compare(Object var1x, Object var2x) {
               var8[0] = var1x;
               var8[1] = var2x;
               Object var3x = var6.call(var0, var1, var7, var8);
               double var4x = ScriptRuntime.toNumber(var3x);
               int var6x = Double.compare(var4x, 0.0);
               if (var6x < 0) {
                  return -1;
               } else {
                  return var6x > 0 ? 1 : 0;
               }
            }
         });
      } else {
         var5 = DEFAULT_COMPARATOR;
      }

      long var11 = getLengthProperty(var0, var4);
      int var12 = (int)var11;
      if (var11 != var12) {
         throw Context.reportRuntimeErrorById("msg.arraylength.too.big", String.valueOf(var11));
      }

      Object[] var9 = new Object[var12];

      for (int var10 = 0; var10 != var12; var10++) {
         var9[var10] = getRawElem(var4, var10);
      }

      Sorting.get().hybridSort(var9, var5);

      for (int var13 = 0; var13 < var12; var13++) {
         setRawElem(var0, var4, var13, var9[var13]);
      }

      return var4;
   }

   private static Object js_push(Context var0, Scriptable var1, Scriptable var2, Object[] var3) {
      Scriptable var4 = ScriptRuntime.toObject(var0, var1, var2);
      if (var4 instanceof NativeArray) {
         NativeArray var5 = (NativeArray)var4;
         if (var5.denseOnly && var5.ensureCapacity((int)var5.length + var3.length)) {
            for (Object var9 : var3) {
               var5.dense[(int)(var5.length++)] = var9;
               var5.modCount++;
            }

            return ScriptRuntime.wrapNumber(var5.length);
         }
      }

      long var10 = getLengthProperty(var0, var4);

      for (int var7 = 0; var7 < var3.length; var7++) {
         setElem(var0, var4, var10 + var7, var3[var7]);
      }

      var10 += var3.length;
      Object var12 = setLengthProperty(var0, var4, var10);
      if (var0.getLanguageVersion() == 120) {
         return var3.length == 0 ? Undefined.instance : var3[var3.length - 1];
      } else {
         return var12;
      }
   }

   private static Object js_pop(Context var0, Scriptable var1, Scriptable var2, Object[] var3) {
      Scriptable var4 = ScriptRuntime.toObject(var0, var1, var2);
      if (var4 instanceof NativeArray) {
         NativeArray var6 = (NativeArray)var4;
         if (var6.denseOnly && var6.length > 0L) {
            var6.length--;
            var6.modCount++;
            Object var8 = var6.dense[(int)var6.length];
            var6.dense[(int)var6.length] = NOT_FOUND;
            return var8;
         }
      }

      long var9 = getLengthProperty(var0, var4);
      Object var5;
      if (var9 > 0L) {
         var5 = getElem(var0, var4, --var9);
         deleteElem(var4, var9);
      } else {
         var5 = Undefined.instance;
      }

      setLengthProperty(var0, var4, var9);
      return var5;
   }

   private static Object js_shift(Context var0, Scriptable var1, Scriptable var2, Object[] var3) {
      Scriptable var4 = ScriptRuntime.toObject(var0, var1, var2);
      if (var4 instanceof NativeArray) {
         NativeArray var5 = (NativeArray)var4;
         if (var5.denseOnly && var5.length > 0L) {
            var5.length--;
            var5.modCount++;
            Object var12 = var5.dense[0];
            System.arraycopy(var5.dense, 1, var5.dense, 0, (int)var5.length);
            var5.dense[(int)var5.length] = NOT_FOUND;
            return var12 == NOT_FOUND ? Undefined.instance : var12;
         }
      }

      long var6 = getLengthProperty(var0, var4);
      Object var11;
      if (var6 > 0L) {
         long var8 = 0L;
         var6--;
         var11 = getElem(var0, var4, var8);
         if (var6 > 0L) {
            for (long var13 = 1L; var13 <= var6; var13++) {
               Object var10 = getRawElem(var4, var13);
               setRawElem(var0, var4, var13 - 1L, var10);
            }
         }

         deleteElem(var4, var6);
      } else {
         var11 = Undefined.instance;
      }

      setLengthProperty(var0, var4, var6);
      return var11;
   }

   private static Object js_unshift(Context var0, Scriptable var1, Scriptable var2, Object[] var3) {
      Scriptable var4 = ScriptRuntime.toObject(var0, var1, var2);
      if (var4 instanceof NativeArray) {
         NativeArray var5 = (NativeArray)var4;
         if (var5.denseOnly && var5.ensureCapacity((int)var5.length + var3.length)) {
            System.arraycopy(var5.dense, 0, var5.dense, var3.length, (int)var5.length);
            System.arraycopy(var3, 0, var5.dense, 0, var3.length);
            var5.length += var3.length;
            var5.modCount++;
            return ScriptRuntime.wrapNumber(var5.length);
         }
      }

      long var11 = getLengthProperty(var0, var4);
      int var7 = var3.length;
      if (var7 > 0) {
         if (var11 + var7 > 9.007199254740991E15) {
            throw ScriptRuntime.typeErrorById("msg.arraylength.too.big", var11 + var7);
         }

         if (var11 > 0L) {
            for (long var8 = var11 - 1L; var8 >= 0L; var8--) {
               Object var10 = getRawElem(var4, var8);
               setRawElem(var0, var4, var8 + var7, var10);
            }
         }

         for (int var13 = 0; var13 < var3.length; var13++) {
            setElem(var0, var4, var13, var3[var13]);
         }
      }

      var11 += var7;
      return setLengthProperty(var0, var4, var11);
   }

   private static Object js_splice(Context var0, Scriptable var1, Scriptable var2, Object[] var3) {
      Scriptable var4 = ScriptRuntime.toObject(var0, var1, var2);
      NativeArray var5 = null;
      boolean var6 = false;
      if (var4 instanceof NativeArray) {
         var5 = (NativeArray)var4;
         var6 = var5.denseOnly;
      }

      var1 = getTopLevelScope(var1);
      int var7 = var3.length;
      if (var7 == 0) {
         return var0.newArray(var1, 0);
      }

      long var8 = getLengthProperty(var0, var4);
      long var10 = toSliceIndex(ScriptRuntime.toInteger(var3[0]), var8);
      var7--;
      long var12;
      if (var3.length == 1) {
         var12 = var8 - var10;
      } else {
         double var14 = ScriptRuntime.toInteger(var3[1]);
         if (var14 < 0.0) {
            var12 = 0L;
         } else if (var14 > var8 - var10) {
            var12 = var8 - var10;
         } else {
            var12 = (long)var14;
         }

         var7--;
      }

      long var25 = var10 + var12;
      long var16 = var7 - var12;
      if (var8 + var16 > 9.007199254740991E15) {
         throw ScriptRuntime.typeErrorById("msg.arraylength.too.big", var8 + var16);
      }

      if (var12 > 2147483647L) {
         String var26 = ScriptRuntime.getMessageById("msg.arraylength.bad");
         throw ScriptRuntime.rangeError(var26);
      }

      Object var18;
      if (var12 != 0L) {
         if (var12 == 1L && var0.getLanguageVersion() == 120) {
            var18 = getElem(var0, var4, var10);
         } else if (var6) {
            int var19 = (int)(var25 - var10);
            Object[] var20 = new Object[var19];
            System.arraycopy(var5.dense, (int)var10, var20, 0, var19);
            var18 = var0.newArray(var1, var20);
         } else {
            Scriptable var27 = var0.newArray(var1, 0);

            for (long var32 = var10; var32 != var25; var32++) {
               Object var22 = getRawElem(var4, var32);
               if (var22 != NOT_FOUND) {
                  setElem(var0, var27, var32 - var10, var22);
               }
            }

            setLengthProperty(var0, var27, var25 - var10);
            var18 = var27;
         }
      } else if (var0.getLanguageVersion() == 120) {
         var18 = Undefined.instance;
      } else {
         var18 = var0.newArray(var1, 0);
      }

      if (var6 && var8 + var16 < 2147483647L && var5.ensureCapacity((int)(var8 + var16))) {
         System.arraycopy(var5.dense, (int)var25, var5.dense, (int)(var10 + var7), (int)(var8 - var25));
         if (var7 > 0) {
            System.arraycopy(var3, 2, var5.dense, (int)var10, var7);
         }

         if (var16 < 0L) {
            Arrays.fill(var5.dense, (int)(var8 + var16), (int)var8, NOT_FOUND);
         }

         var5.length = var8 + var16;
         var5.modCount++;
         return var18;
      } else {
         if (var16 > 0L) {
            for (long var28 = var8 - 1L; var28 >= var25; var28--) {
               Object var21 = getRawElem(var4, var28);
               setRawElem(var0, var4, var28 + var16, var21);
            }
         } else if (var16 < 0L) {
            for (long var29 = var25; var29 < var8; var29++) {
               Object var34 = getRawElem(var4, var29);
               setRawElem(var0, var4, var29 + var16, var34);
            }

            for (long var30 = var8 - 1L; var30 >= var8 + var16; var30--) {
               deleteElem(var4, var30);
            }
         }

         int var31 = var3.length - var7;

         for (int var33 = 0; var33 < var7; var33++) {
            setElem(var0, var4, var10 + var33, var3[var33 + var31]);
         }

         setLengthProperty(var0, var4, var8 + var16);
         return var18;
      }
   }

   private static boolean isConcatSpreadable(Context var0, Scriptable var1, Object var2) {
      if (var2 instanceof Scriptable) {
         Object var3 = ScriptableObject.getProperty((Scriptable)var2, SymbolKey.IS_CONCAT_SPREADABLE);
         if (var3 != Scriptable.NOT_FOUND && !Undefined.isUndefined(var3)) {
            return ScriptRuntime.toBoolean(var3);
         }
      }

      if (var0.getLanguageVersion() < 200) {
         Function var4 = ScriptRuntime.getExistingCtor(var0, var1, "Array");
         if (ScriptRuntime.instanceOf(var2, var4, var0)) {
            return true;
         }
      }

      return js_isArray(var2);
   }

   private static long concatSpreadArg(Context var0, Scriptable var1, Scriptable var2, long var3) {
      long var5 = getLengthProperty(var0, var2);
      long var7 = var5 + var3;
      if (var7 > 9.007199254740991E15) {
         throw ScriptRuntime.typeErrorById("msg.arraylength.too.big", var7);
      }

      if (var7 <= 2147483647L && var1 instanceof NativeArray) {
         NativeArray var9 = (NativeArray)var1;
         if (var9.denseOnly && var2 instanceof NativeArray) {
            NativeArray var10 = (NativeArray)var2;
            if (var10.denseOnly) {
               var9.ensureCapacity((int)var7);
               System.arraycopy(var10.dense, 0, var9.dense, (int)var3, (int)var5);
               return var7;
            }
         }
      }

      long var14 = var3;

      for (long var11 = 0L; var11 < var5; var14++) {
         Object var13 = getRawElem(var2, var11);
         if (var13 != Scriptable.NOT_FOUND) {
            defineElem(var0, var1, var14, var13);
         }

         var11++;
      }

      return var7;
   }

   private static long doConcat(Context var0, Scriptable var1, Scriptable var2, Object var3, long var4) {
      if (isConcatSpreadable(var0, var1, var3)) {
         return concatSpreadArg(var0, var2, (Scriptable)var3, var4);
      }

      defineElem(var0, var2, var4, var3);
      return var4 + 1L;
   }

   private static Scriptable js_concat(Context var0, Scriptable var1, Scriptable var2, Object[] var3) {
      Scriptable var4 = ScriptRuntime.toObject(var0, var1, var2);
      var1 = getTopLevelScope(var1);
      Scriptable var5 = var0.newArray(var1, 0);
      long var6 = doConcat(var0, var1, var5, var4, 0L);

      for (Object var11 : var3) {
         var6 = doConcat(var0, var1, var5, var11, var6);
      }

      setLengthProperty(var0, var5, var6);
      return var5;
   }

   private static Scriptable js_slice(Context var0, Scriptable var1, Scriptable var2, Object[] var3) {
      Scriptable var4 = ScriptRuntime.toObject(var0, var1, var2);
      long var5 = getLengthProperty(var0, var4);
      long var7;
      long var9;
      if (var3.length == 0) {
         var7 = 0L;
         var9 = var5;
      } else {
         var7 = toSliceIndex(ScriptRuntime.toInteger(var3[0]), var5);
         if (var3.length != 1 && var3[1] != Undefined.instance) {
            var9 = toSliceIndex(ScriptRuntime.toInteger(var3[1]), var5);
         } else {
            var9 = var5;
         }
      }

      if (var9 - var7 > 2147483647L) {
         String var15 = ScriptRuntime.getMessageById("msg.arraylength.bad");
         throw ScriptRuntime.rangeError(var15);
      }

      Scriptable var11 = var0.newArray(var1, 0);

      for (long var12 = var7; var12 < var9; var12++) {
         Object var14 = getRawElem(var4, var12);
         if (var14 != NOT_FOUND) {
            defineElem(var0, var11, var12 - var7, var14);
         }
      }

      setLengthProperty(var0, var11, Math.max(0L, var9 - var7));
      return var11;
   }

   private static long toSliceIndex(double var0, long var2) {
      long var4;
      if (var0 < 0.0) {
         if (var0 + var2 < 0.0) {
            var4 = 0L;
         } else {
            var4 = (long)(var0 + var2);
         }
      } else if (var0 > var2) {
         var4 = var2;
      } else {
         var4 = (long)var0;
      }

      return var4;
   }

   private static Object js_indexOf(Context var0, Scriptable var1, Scriptable var2, Object[] var3) {
      Object var4 = var3.length > 0 ? var3[0] : Undefined.instance;
      Scriptable var5 = ScriptRuntime.toObject(var0, var1, var2);
      long var6 = getLengthProperty(var0, var5);
      long var8;
      if (var3.length < 2) {
         var8 = 0L;
      } else {
         var8 = (long)ScriptRuntime.toInteger(var3[1]);
         if (var8 < 0L) {
            var8 += var6;
            if (var8 < 0L) {
               var8 = 0L;
            }
         }

         if (var8 > var6 - 1L) {
            return NEGATIVE_ONE;
         }
      }

      if (var5 instanceof NativeArray) {
         NativeArray var10 = (NativeArray)var5;
         if (var10.denseOnly) {
            Scriptable var11 = var10.getPrototype();

            for (int var15 = (int)var8; var15 < var6; var15++) {
               Object var13 = var10.dense[var15];
               if (var13 == NOT_FOUND && var11 != null) {
                  var13 = ScriptableObject.getProperty(var11, var15);
               }

               if (var13 != NOT_FOUND && ScriptRuntime.shallowEq(var13, var4)) {
                  return (long)var15;
               }
            }

            return NEGATIVE_ONE;
         }
      }

      for (long var14 = var8; var14 < var6; var14++) {
         Object var12 = getRawElem(var5, var14);
         if (var12 != NOT_FOUND && ScriptRuntime.shallowEq(var12, var4)) {
            return var14;
         }
      }

      return NEGATIVE_ONE;
   }

   private static Object js_lastIndexOf(Context var0, Scriptable var1, Scriptable var2, Object[] var3) {
      Object var4 = var3.length > 0 ? var3[0] : Undefined.instance;
      Scriptable var5 = ScriptRuntime.toObject(var0, var1, var2);
      long var6 = getLengthProperty(var0, var5);
      long var8;
      if (var3.length < 2) {
         var8 = var6 - 1L;
      } else {
         var8 = (long)ScriptRuntime.toInteger(var3[1]);
         if (var8 >= var6) {
            var8 = var6 - 1L;
         } else if (var8 < 0L) {
            var8 += var6;
         }

         if (var8 < 0L) {
            return NEGATIVE_ONE;
         }
      }

      if (var5 instanceof NativeArray) {
         NativeArray var10 = (NativeArray)var5;
         if (var10.denseOnly) {
            Scriptable var11 = var10.getPrototype();

            for (int var15 = (int)var8; var15 >= 0; var15--) {
               Object var13 = var10.dense[var15];
               if (var13 == NOT_FOUND && var11 != null) {
                  var13 = ScriptableObject.getProperty(var11, var15);
               }

               if (var13 != NOT_FOUND && ScriptRuntime.shallowEq(var13, var4)) {
                  return (long)var15;
               }
            }

            return NEGATIVE_ONE;
         }
      }

      for (long var14 = var8; var14 >= 0L; var14--) {
         Object var12 = getRawElem(var5, var14);
         if (var12 != NOT_FOUND && ScriptRuntime.shallowEq(var12, var4)) {
            return var14;
         }
      }

      return NEGATIVE_ONE;
   }

   private static Boolean js_includes(Context var0, Scriptable var1, Scriptable var2, Object[] var3) {
      Object var4 = var3.length > 0 ? var3[0] : Undefined.instance;
      Scriptable var5 = ScriptRuntime.toObject(var0, var1, var2);
      long var6 = ScriptRuntime.toLength(new Object[]{getProperty(var2, "length")}, 0);
      if (var6 == 0L) {
         return Boolean.FALSE;
      }

      long var8;
      if (var3.length < 2) {
         var8 = 0L;
      } else {
         var8 = (long)ScriptRuntime.toInteger(var3[1]);
         if (var8 < 0L) {
            var8 += var6;
            if (var8 < 0L) {
               var8 = 0L;
            }
         }

         if (var8 > var6 - 1L) {
            return Boolean.FALSE;
         }
      }

      if (var5 instanceof NativeArray) {
         NativeArray var10 = (NativeArray)var5;
         if (var10.denseOnly) {
            Scriptable var11 = var10.getPrototype();

            for (int var12 = (int)var8; var12 < var6; var12++) {
               Object var13 = var10.dense[var12];
               if (var13 == NOT_FOUND && var11 != null) {
                  var13 = ScriptableObject.getProperty(var11, var12);
               }

               if (var13 == NOT_FOUND) {
                  var13 = Undefined.instance;
               }

               if (ScriptRuntime.sameZero(var13, var4)) {
                  return Boolean.TRUE;
               }
            }

            return Boolean.FALSE;
         }
      }

      while (var8 < var6) {
         Object var14 = getRawElem(var5, var8);
         if (var14 == NOT_FOUND) {
            var14 = Undefined.instance;
         }

         if (ScriptRuntime.sameZero(var14, var4)) {
            return Boolean.TRUE;
         }

         var8++;
      }

      return Boolean.FALSE;
   }

   private static Object js_fill(Context var0, Scriptable var1, Scriptable var2, Object[] var3) {
      Scriptable var4 = ScriptRuntime.toObject(var0, var1, var2);
      long var5 = getLengthProperty(var0, var4);
      long var7 = 0L;
      if (var3.length >= 2) {
         var7 = (long)ScriptRuntime.toInteger(var3[1]);
      }

      long var9;
      if (var7 < 0L) {
         var9 = Math.max(var5 + var7, 0L);
      } else {
         var9 = Math.min(var7, var5);
      }

      long var11 = var5;
      if (var3.length >= 3 && !Undefined.isUndefined(var3[2])) {
         var11 = (long)ScriptRuntime.toInteger(var3[2]);
      }

      long var13;
      if (var11 < 0L) {
         var13 = Math.max(var5 + var11, 0L);
      } else {
         var13 = Math.min(var11, var5);
      }

      Object var15 = var3.length > 0 ? var3[0] : Undefined.instance;

      for (long var16 = var9; var16 < var13; var16++) {
         setRawElem(var0, var2, var16, var15);
      }

      return var2;
   }

   private static Object js_copyWithin(Context var0, Scriptable var1, Scriptable var2, Object[] var3) {
      Scriptable var4 = ScriptRuntime.toObject(var0, var1, var2);
      long var5 = getLengthProperty(var0, var4);
      Object var7 = var3.length >= 1 ? var3[0] : Undefined.instance;
      long var8 = (long)ScriptRuntime.toInteger(var7);
      long var10;
      if (var8 < 0L) {
         var10 = Math.max(var5 + var8, 0L);
      } else {
         var10 = Math.min(var8, var5);
      }

      Object var12 = var3.length >= 2 ? var3[1] : Undefined.instance;
      long var13 = (long)ScriptRuntime.toInteger(var12);
      long var15;
      if (var13 < 0L) {
         var15 = Math.max(var5 + var13, 0L);
      } else {
         var15 = Math.min(var13, var5);
      }

      long var17 = var5;
      if (var3.length >= 3 && !Undefined.isUndefined(var3[2])) {
         var17 = (long)ScriptRuntime.toInteger(var3[2]);
      }

      long var19;
      if (var17 < 0L) {
         var19 = Math.max(var5 + var17, 0L);
      } else {
         var19 = Math.min(var17, var5);
      }

      long var21 = Math.min(var19 - var15, var5 - var10);
      byte var23 = 1;
      if (var15 < var10 && var10 < var15 + var21) {
         var23 = -1;
         var15 = var15 + var21 - 1L;
         var10 = var10 + var21 - 1L;
      }

      if (var4 instanceof NativeArray && var21 <= 2147483647L) {
         NativeArray var24 = (NativeArray)var4;
         if (var24.denseOnly) {
            while (var21 > 0L) {
               var24.dense[(int)var10] = var24.dense[(int)var15];
               var15 += var23;
               var10 += var23;
               var21--;
            }

            return var2;
         }
      }

      while (var21 > 0L) {
         Object var25 = getRawElem(var4, var15);
         if (var25 != Scriptable.NOT_FOUND && !Undefined.isUndefined(var25)) {
            setElem(var0, var4, var10, var25);
         } else {
            deleteElem(var4, var10);
         }

         var15 += var23;
         var10 += var23;
         var21--;
      }

      return var2;
   }

   private static Object js_at(Context var0, Scriptable var1, Scriptable var2, Object[] var3) {
      Scriptable var4 = ScriptRuntime.toObject(var0, var1, var2);
      long var5 = getLengthProperty(var0, var4);
      long var7 = 0L;
      if (var3.length >= 1) {
         var7 = (long)ScriptRuntime.toInteger(var3[0]);
      }

      long var9 = var7 >= 0L ? var7 : var5 + var7;
      return var9 >= 0L && var9 < var5 ? getElem(var0, var2, var9) : Undefined.instance;
   }

   private static Object js_flat(Context var0, Scriptable var1, Scriptable var2, Object[] var3) {
      Scriptable var4 = ScriptRuntime.toObject(var0, var1, var2);
      double var5;
      if (var3.length >= 1 && !Undefined.isUndefined(var3[0])) {
         var5 = ScriptRuntime.toInteger(var3[0]);
      } else {
         var5 = 1.0;
      }

      return flat(var0, var1, var4, var5);
   }

   private static Scriptable flat(Context var0, Scriptable var1, Scriptable var2, double var3) {
      long var5 = getLengthProperty(var0, var2);
      Scriptable var7 = var0.newArray(var1, 0);
      long var8 = 0L;

      for (long var10 = 0L; var10 < var5; var10++) {
         Object var12 = getRawElem(var2, var10);
         if (var12 != Scriptable.NOT_FOUND) {
            if (var3 >= 1.0 && js_isArray(var12)) {
               Scriptable var13 = flat(var0, var1, (Scriptable)var12, var3 - 1.0);
               long var14 = getLengthProperty(var0, var13);

               for (long var16 = 0L; var16 < var14; var16++) {
                  Object var18 = getRawElem(var13, var16);
                  defineElemOrThrow(var0, var7, var8++, var18);
               }
            } else {
               defineElemOrThrow(var0, var7, var8++, var12);
            }
         }
      }

      setLengthProperty(var0, var7, var8);
      return var7;
   }

   private static Object js_flatMap(Context var0, Scriptable var1, Scriptable var2, Object[] var3) {
      Scriptable var4 = ScriptRuntime.toObject(var0, var1, var2);
      Object var5 = var3.length > 0 ? var3[0] : Undefined.instance;
      Function var6 = getCallbackArg(var0, var5);
      Scriptable var7 = ScriptableObject.getTopLevelScope(var6);
      Scriptable var8;
      if (var3.length >= 2 && var3[1] != null && var3[1] != Undefined.instance) {
         var8 = ScriptRuntime.toObject(var0, var1, var3[1]);
      } else {
         var8 = var7;
      }

      long var9 = getLengthProperty(var0, var4);
      Scriptable var11 = var0.newArray(var1, 0);
      long var12 = 0L;

      for (long var14 = 0L; var14 < var9; var14++) {
         Object var16 = getRawElem(var4, var14);
         if (var16 != Scriptable.NOT_FOUND) {
            Object[] var17 = new Object[]{var16, var14, var4};
            Object var18 = var6.call(var0, var7, var8, var17);
            if (js_isArray(var18)) {
               Scriptable var19 = (Scriptable)var18;
               long var20 = getLengthProperty(var0, var19);

               for (long var22 = 0L; var22 < var20; var22++) {
                  Object var24 = getRawElem(var19, var22);
                  defineElemOrThrow(var0, var11, var12++, var24);
               }
            } else {
               defineElemOrThrow(var0, var11, var12++, var18);
            }
         }
      }

      setLengthProperty(var0, var11, var12);
      return var11;
   }

   private static Object iterativeMethod(Context var0, IdFunctionObject var1, Scriptable var2, Scriptable var3, Object[] var4) {
      Scriptable var5 = ScriptRuntime.toObject(var0, var2, var3);
      int var6 = Math.abs(var1.methodId());
      if (22 == var6 || 23 == var6) {
         ScriptRuntimeES6.requireObjectCoercible(var0, var5, var1);
      }

      long var7 = getLengthProperty(var0, var5);
      if (var6 == 20 && var7 > 2147483647L) {
         String var21 = ScriptRuntime.getMessageById("msg.arraylength.bad");
         throw ScriptRuntime.rangeError(var21);
      }

      Object var9 = var4.length > 0 ? var4[0] : Undefined.instance;
      Function var10 = getCallbackArg(var0, var9);
      Scriptable var11 = ScriptableObject.getTopLevelScope(var10);
      Scriptable var12;
      if (var4.length >= 2 && var4[1] != null && var4[1] != Undefined.instance) {
         var12 = ScriptRuntime.toObject(var0, var2, var4[1]);
      } else {
         var12 = var11;
      }

      Scriptable var13 = null;
      if (var6 == 18 || var6 == 20) {
         int var14 = var6 == 20 ? (int)var7 : 0;
         var13 = var0.newArray(var2, var14);
      }

      long var22 = 0L;

      for (long var16 = 0L; var16 < var7; var16++) {
         Object[] var18 = new Object[3];
         Object var19 = getRawElem(var5, var16);
         if (var19 == Scriptable.NOT_FOUND) {
            if (var6 != 22 && var6 != 23) {
               continue;
            }

            var19 = Undefined.instance;
         }

         var18[0] = var19;
         var18[1] = var16;
         var18[2] = var5;
         Object var20 = var10.call(var0, var11, var12, var18);
         switch (var6) {
            case 17:
               if (!ScriptRuntime.toBoolean(var20)) {
                  return Boolean.FALSE;
               }
               break;
            case 18:
               if (ScriptRuntime.toBoolean(var20)) {
                  defineElem(var0, var13, var22++, var18[0]);
               }
            case 19:
            default:
               break;
            case 20:
               defineElem(var0, var13, var16, var20);
               break;
            case 21:
               if (ScriptRuntime.toBoolean(var20)) {
                  return Boolean.TRUE;
               }
               break;
            case 22:
               if (ScriptRuntime.toBoolean(var20)) {
                  return var19;
               }
               break;
            case 23:
               if (ScriptRuntime.toBoolean(var20)) {
                  return ScriptRuntime.wrapNumber(var16);
               }
         }
      }

      switch (var6) {
         case 17:
            return Boolean.TRUE;
         case 18:
         case 20:
            return var13;
         case 19:
         case 22:
         default:
            return Undefined.instance;
         case 21:
            return Boolean.FALSE;
         case 23:
            return ScriptRuntime.wrapNumber(-1.0);
      }
   }

   private static Object reduceMethod(Context var0, int var1, Scriptable var2, Scriptable var3, Object[] var4) {
      Scriptable var5 = ScriptRuntime.toObject(var0, var2, var3);
      long var6 = getLengthProperty(var0, var5);
      Object var8 = var4.length > 0 ? var4[0] : Undefined.instance;
      if (var8 != null && var8 instanceof Function) {
         Function var9 = (Function)var8;
         Scriptable var10 = ScriptableObject.getTopLevelScope(var9);
         boolean var11 = var1 == 24;
         Object var12 = var4.length > 1 ? var4[1] : Scriptable.NOT_FOUND;

         for (long var13 = 0L; var13 < var6; var13++) {
            long var15 = var11 ? var13 : var6 - 1L - var13;
            Object var17 = getRawElem(var5, var15);
            if (var17 != Scriptable.NOT_FOUND) {
               if (var12 == Scriptable.NOT_FOUND) {
                  var12 = var17;
               } else {
                  Object[] var18 = new Object[]{var12, var17, var15, var5};
                  var12 = var9.call(var0, var10, var10, var18);
               }
            }
         }

         if (var12 == Scriptable.NOT_FOUND) {
            throw ScriptRuntime.typeErrorById("msg.empty.array.reduce");
         } else {
            return var12;
         }
      } else {
         throw ScriptRuntime.notFunctionError(var8);
      }
   }

   private static boolean js_isArray(Object var0) {
      return !(var0 instanceof Scriptable) ? false : "Array".equals(((Scriptable)var0).getClassName());
   }

   @Override
   public boolean contains(Object var1) {
      return this.indexOf(var1) > -1;
   }

   @Override
   public Object[] toArray() {
      return this.toArray(ScriptRuntime.emptyArgs);
   }

   @Override
   public Object[] toArray(Object[] var1) {
      int var2 = this.size();
      Object[] var3 = var1.length >= var2 ? var1 : (Object[])Array.newInstance(var1.getClass().getComponentType(), var2);

      for (int var4 = 0; var4 < var2; var4++) {
         var3[var4] = this.get(var4);
      }

      return var3;
   }

   @Override
   public boolean containsAll(Collection var1) {
      for (Object var3 : var1) {
         if (!this.contains(var3)) {
            return false;
         }
      }

      return true;
   }

   @Override
   public int size() {
      long var1 = this.length;
      if (var1 > 2147483647L) {
         throw new IllegalStateException("list.length (" + this.length + ") exceeds Integer.MAX_VALUE");
      } else {
         return (int)var1;
      }
   }

   @Override
   public boolean isEmpty() {
      return this.length == 0L;
   }

   public Object get(long var1) {
      if (var1 >= 0L && var1 < this.length) {
         Object var3 = getRawElem(this, var1);
         if (var3 == Scriptable.NOT_FOUND || var3 == Undefined.instance) {
            return null;
         } else {
            return var3 instanceof Wrapper ? ((Wrapper)var3).unwrap() : var3;
         }
      } else {
         throw new IndexOutOfBoundsException();
      }
   }

   @Override
   public Object get(int var1) {
      return this.get((long)var1);
   }

   @Override
   public int indexOf(Object var1) {
      int var2 = this.size();
      if (var1 == null) {
         for (int var3 = 0; var3 < var2; var3++) {
            if (this.get(var3) == null) {
               return var3;
            }
         }
      } else {
         for (int var4 = 0; var4 < var2; var4++) {
            if (var1.equals(this.get(var4))) {
               return var4;
            }
         }
      }

      return -1;
   }

   @Override
   public int lastIndexOf(Object var1) {
      int var2 = this.size();
      if (var1 == null) {
         for (int var3 = var2 - 1; var3 >= 0; var3--) {
            if (this.get(var3) == null) {
               return var3;
            }
         }
      } else {
         for (int var4 = var2 - 1; var4 >= 0; var4--) {
            if (var1.equals(this.get(var4))) {
               return var4;
            }
         }
      }

      return -1;
   }

   @Override
   public Iterator iterator() {
      return this.listIterator(0);
   }

   @Override
   public ListIterator listIterator() {
      return this.listIterator(0);
   }

   @Override
   public ListIterator listIterator(final int var1) {
      final int var2 = this.size();
      if (var1 >= 0 && var1 <= var2) {
         return new ListIterator() {
            int cursor = var1;
            int modCount;

            {
               this.modCount = NativeArray.this.modCount;
            }

            @Override
            public boolean hasNext() {
               return this.cursor < var2;
            }

            @Override
            public Object next() {
               NativeArray.this.checkModCount(this.modCount);
               if (this.cursor == var2) {
                  throw new NoSuchElementException();
               } else {
                  return NativeArray.this.get(this.cursor++);
               }
            }

            @Override
            public boolean hasPrevious() {
               return this.cursor > 0;
            }

            @Override
            public Object previous() {
               NativeArray.this.checkModCount(this.modCount);
               if (this.cursor == 0) {
                  throw new NoSuchElementException();
               } else {
                  return NativeArray.this.get(--this.cursor);
               }
            }

            @Override
            public int nextIndex() {
               return this.cursor;
            }

            @Override
            public int previousIndex() {
               return this.cursor - 1;
            }

            @Override
            public void remove() {
               throw new UnsupportedOperationException();
            }

            @Override
            public void add(Object var1x) {
               throw new UnsupportedOperationException();
            }

            @Override
            public void set(Object var1x) {
               throw new UnsupportedOperationException();
            }
         };
      } else {
         throw new IndexOutOfBoundsException("Index: " + var1);
      }
   }

   @Override
   public boolean add(Object var1) {
      throw new UnsupportedOperationException();
   }

   @Override
   public boolean remove(Object var1) {
      throw new UnsupportedOperationException();
   }

   @Override
   public boolean addAll(Collection var1) {
      throw new UnsupportedOperationException();
   }

   @Override
   public boolean removeAll(Collection var1) {
      throw new UnsupportedOperationException();
   }

   @Override
   public boolean retainAll(Collection var1) {
      throw new UnsupportedOperationException();
   }

   @Override
   public void clear() {
      throw new UnsupportedOperationException();
   }

   @Override
   public void add(int var1, Object var2) {
      throw new UnsupportedOperationException();
   }

   @Override
   public boolean addAll(int var1, Collection var2) {
      throw new UnsupportedOperationException();
   }

   @Override
   public Object set(int var1, Object var2) {
      throw new UnsupportedOperationException();
   }

   @Override
   public Object remove(int var1) {
      throw new UnsupportedOperationException();
   }

   @Override
   public List subList(final int var1, final int var2) {
      if (var1 < 0) {
         throw new IndexOutOfBoundsException("fromIndex = " + var1);
      } else if (var2 > this.size()) {
         throw new IndexOutOfBoundsException("toIndex = " + var2);
      } else if (var1 > var2) {
         throw new IllegalArgumentException("fromIndex(" + var1 + ") > toIndex(" + var2 + ")");
      } else {
         return new AbstractList() {
            private int modCount;

            {
               this.modCount = NativeArray.this.modCount;
            }

            @Override
            public Object get(int var1x) {
               NativeArray.this.checkModCount(this.modCount);
               return NativeArray.this.get(var1x + var1);
            }

            @Override
            public int size() {
               NativeArray.this.checkModCount(this.modCount);
               return var2 - var1;
            }
         };
      }
   }

   private void checkModCount(int var1) {
      if (this.modCount != var1) {
         throw new ConcurrentModificationException();
      }
   }

   @Override
   protected int findPrototypeId(Symbol var1) {
      return SymbolKey.ITERATOR.equals(var1) ? 28 : 0;
   }

   @Override
   protected int findPrototypeId(String var1) {
      byte var2;
      switch (var1) {
         case "constructor":
            var2 = 1;
            break;
         case "toString":
            var2 = 2;
            break;
         case "toLocaleString":
            var2 = 3;
            break;
         case "toSource":
            var2 = 4;
            break;
         case "join":
            var2 = 5;
            break;
         case "reverse":
            var2 = 6;
            break;
         case "sort":
            var2 = 7;
            break;
         case "push":
            var2 = 8;
            break;
         case "pop":
            var2 = 9;
            break;
         case "shift":
            var2 = 10;
            break;
         case "unshift":
            var2 = 11;
            break;
         case "splice":
            var2 = 12;
            break;
         case "concat":
            var2 = 13;
            break;
         case "slice":
            var2 = 14;
            break;
         case "indexOf":
            var2 = 15;
            break;
         case "lastIndexOf":
            var2 = 16;
            break;
         case "every":
            var2 = 17;
            break;
         case "filter":
            var2 = 18;
            break;
         case "forEach":
            var2 = 19;
            break;
         case "map":
            var2 = 20;
            break;
         case "some":
            var2 = 21;
            break;
         case "find":
            var2 = 22;
            break;
         case "findIndex":
            var2 = 23;
            break;
         case "reduce":
            var2 = 24;
            break;
         case "reduceRight":
            var2 = 25;
            break;
         case "fill":
            var2 = 26;
            break;
         case "keys":
            var2 = 27;
            break;
         case "values":
            var2 = 28;
            break;
         case "entries":
            var2 = 29;
            break;
         case "includes":
            var2 = 30;
            break;
         case "copyWithin":
            var2 = 31;
            break;
         case "at":
            var2 = 32;
            break;
         case "flat":
            var2 = 33;
            break;
         case "flatMap":
            var2 = 34;
            break;
         default:
            var2 = 0;
      }

      return var2;
   }

   public static final class ElementComparator implements Serializable, Comparator<Object> {
      private static final long serialVersionUID = -1189948017688708858L;
      private final Comparator<Object> child;

      public ElementComparator() {
         this.child = NativeArray.STRING_COMPARATOR;
      }

      public ElementComparator(Comparator<Object> var1) {
         this.child = var1;
      }

      @Override
      public int compare(Object var1, Object var2) {
         if (var1 == Undefined.instance) {
            if (var2 == Undefined.instance) {
               return 0;
            } else {
               return var2 == Scriptable.NOT_FOUND ? -1 : 1;
            }
         } else if (var1 == Scriptable.NOT_FOUND) {
            return var2 == Scriptable.NOT_FOUND ? 0 : 1;
         } else if (var2 == Scriptable.NOT_FOUND) {
            return -1;
         } else {
            return var2 == Undefined.instance ? -1 : this.child.compare(var1, var2);
         }
      }
   }

   public static final class StringLikeComparator implements Serializable, Comparator<Object> {
      private static final long serialVersionUID = 5299017659728190979L;

      @Override
      public int compare(Object var1, Object var2) {
         String var3 = ScriptRuntime.toString(var1);
         String var4 = ScriptRuntime.toString(var2);
         return var3.compareTo(var4);
      }
   }
}
