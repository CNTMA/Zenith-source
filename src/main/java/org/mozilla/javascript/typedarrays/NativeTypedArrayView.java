package org.mozilla.javascript.typedarrays;

import java.lang.reflect.Array;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.ListIterator;
import java.util.Optional;
import java.util.RandomAccess;
import org.mozilla.javascript.Context;
import org.mozilla.javascript.ExternalArrayData;
import org.mozilla.javascript.IdFunctionObject;
import org.mozilla.javascript.NativeArray;
import org.mozilla.javascript.NativeArrayIterator;
import org.mozilla.javascript.ScriptRuntime;
import org.mozilla.javascript.Scriptable;
import org.mozilla.javascript.Symbol;
import org.mozilla.javascript.SymbolKey;
import org.mozilla.javascript.Undefined;
import org.mozilla.javascript.Wrapper;

public abstract class NativeTypedArrayView<T> extends NativeArrayBufferView implements List<T>, RandomAccess, ExternalArrayData {
   private static final long serialVersionUID = -4963053773152251274L;
   protected final int length;
   private static final int Id_constructor = 1;
   private static final int Id_toString = 2;
   private static final int Id_get = 3;
   private static final int Id_set = 4;
   private static final int Id_subarray = 5;
   private static final int Id_at = 6;
   private static final int SymbolId_iterator = 7;
   protected static final int MAX_PROTOTYPE_ID = 7;
   private static final int Id_length = 4;
   private static final int Id_BYTES_PER_ELEMENT = 5;
   private static final int MAX_INSTANCE_ID = 5;

   protected NativeTypedArrayView() {
      this.length = 0;
   }

   protected NativeTypedArrayView(NativeArrayBuffer var1, int var2, int var3, int var4) {
      super(var1, var2, var4);
      this.length = var3;
   }

   @Override
   public Object get(int var1, Scriptable var2) {
      return this.js_get(var1);
   }

   @Override
   public Object get(String var1, Scriptable var2) {
      Optional var3 = ScriptRuntime.canonicalNumericIndexString(var1);
      if (var3.isPresent()) {
         int var4 = toIndex((Double)var3.get());
         if (var4 >= 0) {
            return this.js_get(var4);
         }
      }

      return super.get(var1, var2);
   }

   @Override
   public boolean has(int var1, Scriptable var2) {
      return !this.checkIndex(var1);
   }

   @Override
   public boolean has(String var1, Scriptable var2) {
      Optional var3 = ScriptRuntime.canonicalNumericIndexString(var1);
      if (var3.isPresent()) {
         int var4 = toIndex((Double)var3.get());
         if (var4 >= 0) {
            return !this.checkIndex(var4);
         }
      }

      return super.has(var1, var2);
   }

   @Override
   public void put(int var1, Scriptable var2, Object var3) {
      this.js_set(var1, var3);
   }

   @Override
   public void put(String var1, Scriptable var2, Object var3) {
      Optional var4 = ScriptRuntime.canonicalNumericIndexString(var1);
      if (var4.isPresent()) {
         int var5 = toIndex((Double)var4.get());
         if (var5 >= 0) {
            this.js_set(var5, var3);
         }
      } else {
         super.put(var1, var2, var3);
      }
   }

   @Override
   public void delete(int var1) {
   }

   @Override
   public void delete(String var1) {
      Optional var2 = ScriptRuntime.canonicalNumericIndexString(var1);
      if (!var2.isPresent()) {
         super.delete(var1);
      }
   }

   @Override
   public Object[] getIds() {
      Object[] var1 = new Object[this.length];

      for (int var2 = 0; var2 < this.length; var2++) {
         var1[var2] = var2;
      }

      return var1;
   }

   private static int toIndex(double var0) {
      int var2 = (int)var0;
      return var2 == var0 && var2 >= 0 ? var2 : -1;
   }

   protected boolean checkIndex(int var1) {
      return var1 < 0 || var1 >= this.length;
   }

   public abstract int getBytesPerElement();

   protected abstract NativeTypedArrayView<T> construct(NativeArrayBuffer var1, int var2, int var3);

   protected abstract Object js_get(int var1);

   protected abstract Object js_set(int var1, Object var2);

   protected abstract NativeTypedArrayView<T> realThis(Scriptable var1, IdFunctionObject var2);

   private NativeArrayBuffer makeArrayBuffer(Context var1, Scriptable var2, int var3) {
      return (NativeArrayBuffer)var1.newObject(var2, "ArrayBuffer", new Object[]{(double)var3 * this.getBytesPerElement()});
   }

   private NativeTypedArrayView<T> js_constructor(Context var1, Scriptable var2, Object[] var3) {
      if (!isArg(var3, 0)) {
         return this.construct(new NativeArrayBuffer(), 0, 0);
      }

      Object var4 = var3[0];
      if (var4 == null) {
         return this.construct(new NativeArrayBuffer(), 0, 0);
      }

      if (var4 instanceof Number || var4 instanceof String) {
         int var13 = ScriptRuntime.toInt32(var4);
         NativeArrayBuffer var17 = this.makeArrayBuffer(var1, var2, var13);
         return this.construct(var17, 0, var13);
      }

      if (var4 instanceof NativeTypedArrayView) {
         NativeTypedArrayView var12 = (NativeTypedArrayView)var4;
         NativeArrayBuffer var16 = this.makeArrayBuffer(var1, var2, var12.length);
         NativeTypedArrayView var20 = this.construct(var16, 0, var12.length);

         for (int var22 = 0; var22 < var12.length; var22++) {
            var20.js_set(var22, var12.js_get(var22));
         }

         return var20;
      } else if (var4 instanceof NativeArrayBuffer) {
         NativeArrayBuffer var11 = (NativeArrayBuffer)var4;
         int var15 = isArg(var3, 1) ? ScriptRuntime.toInt32(var3[1]) : 0;
         int var19;
         if (isArg(var3, 2)) {
            var19 = ScriptRuntime.toInt32(var3[2]) * this.getBytesPerElement();
         } else {
            var19 = var11.getLength() - var15;
         }

         if (var15 >= 0 && var15 <= var11.buffer.length) {
            if (var19 < 0 || var15 + var19 > var11.buffer.length) {
               throw ScriptRuntime.rangeError("length out of range");
            } else if (var15 % this.getBytesPerElement() != 0) {
               throw ScriptRuntime.rangeError("offset must be a multiple of the byte size");
            } else if (var19 % this.getBytesPerElement() != 0) {
               throw ScriptRuntime.rangeError("offset and buffer must be a multiple of the byte size");
            } else {
               return this.construct(var11, var15, var19 / this.getBytesPerElement());
            }
         } else {
            throw ScriptRuntime.rangeError("offset out of range");
         }
      } else if (var4 instanceof NativeArray) {
         NativeArray var10 = (NativeArray)var4;
         NativeArrayBuffer var14 = this.makeArrayBuffer(var1, var2, var10.size());
         NativeTypedArrayView var18 = this.construct(var14, 0, var10.size());

         for (int var21 = 0; var21 < var10.size(); var21++) {
            Object var9 = var10.get(var21, var10);
            if (var9 == Scriptable.NOT_FOUND || var9 == Undefined.instance) {
               var18.js_set(var21, ScriptRuntime.NaNobj);
            } else if (var9 instanceof Wrapper) {
               var18.js_set(var21, ((Wrapper)var9).unwrap());
            } else {
               var18.js_set(var21, var9);
            }
         }

         return var18;
      } else {
         if (!ScriptRuntime.isArrayObject(var4)) {
            throw ScriptRuntime.constructError("Error", "invalid argument");
         }

         Object[] var5 = ScriptRuntime.getArrayElements((Scriptable)var4);
         NativeArrayBuffer var6 = this.makeArrayBuffer(var1, var2, var5.length);
         NativeTypedArrayView var7 = this.construct(var6, 0, var5.length);

         for (int var8 = 0; var8 < var5.length; var8++) {
            var7.js_set(var8, var5[var8]);
         }

         return var7;
      }
   }

   private void setRange(NativeTypedArrayView<T> var1, int var2) {
      if (var2 >= this.length) {
         throw ScriptRuntime.rangeError("offset out of range");
      }

      if (var1.length > this.length - var2) {
         throw ScriptRuntime.rangeError("source array too long");
      }

      if (var1.arrayBuffer == this.arrayBuffer) {
         Object[] var3 = new Object[var1.length];

         for (int var4 = 0; var4 < var1.length; var4++) {
            var3[var4] = var1.js_get(var4);
         }

         for (int var6 = 0; var6 < var1.length; var6++) {
            this.js_set(var6 + var2, var3[var6]);
         }
      } else {
         for (int var5 = 0; var5 < var1.length; var5++) {
            this.js_set(var5 + var2, var1.js_get(var5));
         }
      }
   }

   private void setRange(NativeArray var1, int var2) {
      if (var2 > this.length) {
         throw ScriptRuntime.rangeError("offset out of range");
      }

      if (var2 + var1.size() > this.length) {
         throw ScriptRuntime.rangeError("offset + length out of range");
      }

      int var3 = var2;

      for (Object var5 : var1) {
         this.js_set(var3, var5);
         var3++;
      }
   }

   private Object js_subarray(Context var1, Scriptable var2, int var3, int var4) {
      int var5 = var3 < 0 ? this.length + var3 : var3;
      int var6 = var4 < 0 ? this.length + var4 : var4;
      var5 = Math.max(0, var5);
      var6 = Math.min(this.length, var6);
      int var7 = Math.max(0, var6 - var5);
      int var8 = Math.min(this.getByteOffset() + var5 * this.getBytesPerElement(), this.arrayBuffer.getLength());
      return var1.newObject(var2, this.getClassName(), new Object[]{this.arrayBuffer, var8, var7});
   }

   private Object js_at(Context var1, Scriptable var2, Scriptable var3, Object[] var4) {
      long var5 = 0L;
      if (var4.length >= 1) {
         var5 = (long)ScriptRuntime.toInteger(var4[0]);
      }

      long var7 = var5 >= 0L ? var5 : this.length + var5;
      return var7 >= 0L && var7 < this.length ? getProperty(var3, (int)var7) : Undefined.instance;
   }

   @Override
   public Object execIdCall(IdFunctionObject var1, Context var2, Scriptable var3, Scriptable var4, Object[] var5) {
      if (!var1.hasTag(this.getClassName())) {
         return super.execIdCall(var1, var2, var3, var4, var5);
      }

      int var6 = var1.methodId();
      switch (var6) {
         case 1:
            if (var4 != null && var2.getLanguageVersion() >= 200) {
               throw ScriptRuntime.typeErrorById("msg.only.from.new", this.getClassName());
            }

            return this.js_constructor(var2, var3, var5);
         case 2:
            NativeTypedArrayView var7 = this.realThis(var4, var1);
            int var8 = var7.getArrayLength();
            StringBuilder var9 = new StringBuilder();
            if (var8 > 0) {
               var9.append(ScriptRuntime.toString(var7.js_get(0)));
            }

            for (int var15 = 1; var15 < var8; var15++) {
               var9.append(',');
               var9.append(ScriptRuntime.toString(var7.js_get(var15)));
            }

            return var9.toString();
         case 3:
            if (var5.length > 0) {
               return this.realThis(var4, var1).js_get(ScriptRuntime.toInt32(var5[0]));
            }

            throw ScriptRuntime.constructError("Error", "invalid arguments");
         case 4:
            if (var5.length > 0) {
               NativeTypedArrayView var14 = this.realThis(var4, var1);
               if (var5[0] instanceof NativeTypedArrayView) {
                  int var17 = isArg(var5, 1) ? ScriptRuntime.toInt32(var5[1]) : 0;
                  NativeTypedArrayView var18 = (NativeTypedArrayView)var5[0];
                  var14.setRange(var18, var17);
                  return Undefined.instance;
               }

               if (var5[0] instanceof NativeArray) {
                  int var16 = isArg(var5, 1) ? ScriptRuntime.toInt32(var5[1]) : 0;
                  var14.setRange((NativeArray)var5[0], var16);
                  return Undefined.instance;
               }

               if (var5[0] instanceof Scriptable) {
                  return Undefined.instance;
               }

               if (isArg(var5, 2)) {
                  return var14.js_set(ScriptRuntime.toInt32(var5[0]), var5[1]);
               }
            }

            throw ScriptRuntime.constructError("Error", "invalid arguments");
         case 5:
            NativeTypedArrayView var10 = this.realThis(var4, var1);
            int var11 = isArg(var5, 0) ? ScriptRuntime.toInt32(var5[0]) : 0;
            int var12 = isArg(var5, 1) ? ScriptRuntime.toInt32(var5[1]) : var10.length;
            if (var2.getLanguageVersion() < 200 && var5.length <= 0) {
               throw ScriptRuntime.constructError("Error", "invalid arguments");
            }

            return var10.js_subarray(var2, var3, var11, var12);
         case 6:
            NativeTypedArrayView var13 = this.realThis(var4, var1);
            if (var2.getLanguageVersion() < 200 && var5.length <= 0) {
               throw ScriptRuntime.constructError("Error", "invalid arguments");
            }

            return var13.js_at(var2, var3, var4, var5);
         case 7:
            return new NativeArrayIterator(var3, var4, NativeArrayIterator.ARRAY_ITERATOR_TYPE.VALUES);
         default:
            throw new IllegalArgumentException(String.valueOf(var6));
      }
   }

   @Override
   protected void initPrototypeId(int var1) {
      if (var1 == 7) {
         this.initPrototypeMethod(this.getClassName(), var1, SymbolKey.ITERATOR, "[Symbol.iterator]", 0);
      } else {
         Object var3 = null;
         String var2;
         byte var4;
         switch (var1) {
            case 1:
               var4 = 3;
               var2 = "constructor";
               break;
            case 2:
               var4 = 0;
               var2 = "toString";
               break;
            case 3:
               var4 = 1;
               var2 = "get";
               break;
            case 4:
               var4 = 2;
               var2 = "set";
               break;
            case 5:
               var4 = 2;
               var2 = "subarray";
               break;
            case 6:
               var4 = 1;
               var2 = "at";
               break;
            default:
               throw new IllegalArgumentException(String.valueOf(var1));
         }

         this.initPrototypeMethod(this.getClassName(), var1, var2, (String)var3, var4);
      }
   }

   @Override
   protected int findPrototypeId(Symbol var1) {
      return SymbolKey.ITERATOR.equals(var1) ? 7 : 0;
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
         case "get":
            var2 = 3;
            break;
         case "set":
            var2 = 4;
            break;
         case "subarray":
            var2 = 5;
            break;
         case "at":
            var2 = 6;
            break;
         default:
            var2 = 0;
      }

      return var2;
   }

   @Override
   protected void fillConstructorProperties(IdFunctionObject var1) {
      var1.defineProperty("BYTES_PER_ELEMENT", ScriptRuntime.wrapInt(this.getBytesPerElement()), 7);
      super.fillConstructorProperties(var1);
   }

   @Override
   protected int getMaxInstanceId() {
      return 5;
   }

   @Override
   protected String getInstanceIdName(int var1) {
      switch (var1) {
         case 4:
            return "length";
         case 5:
            return "BYTES_PER_ELEMENT";
         default:
            return super.getInstanceIdName(var1);
      }
   }

   @Override
   protected Object getInstanceIdValue(int var1) {
      switch (var1) {
         case 4:
            return ScriptRuntime.wrapInt(this.length);
         case 5:
            return ScriptRuntime.wrapInt(this.getBytesPerElement());
         default:
            return super.getInstanceIdValue(var1);
      }
   }

   @Override
   protected int findInstanceIdInfo(String var1) {
      byte var2;
      switch (var1) {
         case "length":
            var2 = 4;
            break;
         case "BYTES_PER_ELEMENT":
            var2 = 5;
            break;
         default:
            var2 = 0;
      }

      if (var2 == 0) {
         return super.findInstanceIdInfo(var1);
      } else {
         return var2 == 5 ? instanceIdInfo(7, var2) : instanceIdInfo(5, var2);
      }
   }

   @Override
   public Object getArrayElement(int var1) {
      return this.js_get(var1);
   }

   @Override
   public void setArrayElement(int var1, Object var2) {
      this.js_set(var1, var2);
   }

   @Override
   public int getArrayLength() {
      return this.length;
   }

   @Override
   public boolean containsAll(Collection<?> var1) {
      for (Object var3 : var1) {
         if (!this.contains(var3)) {
            return false;
         }
      }

      return true;
   }

   @Override
   public int indexOf(Object var1) {
      for (int var2 = 0; var2 < this.length; var2++) {
         if (var1.equals(this.js_get(var2))) {
            return var2;
         }
      }

      return -1;
   }

   @Override
   public int lastIndexOf(Object var1) {
      for (int var2 = this.length - 1; var2 >= 0; var2--) {
         if (var1.equals(this.js_get(var2))) {
            return var2;
         }
      }

      return -1;
   }

   @Override
   public Object[] toArray() {
      Object[] var1 = new Object[this.length];

      for (int var2 = 0; var2 < this.length; var2++) {
         var1[var2] = this.js_get(var2);
      }

      return var1;
   }

   @Override
   public <U> U[] toArray(U[] var1) {
      Object[] var2;
      if (var1.length >= this.length) {
         var2 = var1;
      } else {
         var2 = (Object[])Array.newInstance(var1.getClass().getComponentType(), this.length);
      }

      for (int var3 = 0; var3 < this.length; var3++) {
         try {
            var2[var3] = this.js_get(var3);
         } catch (ClassCastException var5) {
            throw new ArrayStoreException();
         }
      }

      return (U[])var2;
   }

   @Override
   public int size() {
      return this.length;
   }

   @Override
   public boolean isEmpty() {
      return this.length == 0;
   }

   @Override
   public boolean contains(Object var1) {
      return this.indexOf(var1) >= 0;
   }

   @Override
   public boolean equals(Object var1) {
      if (var1 == null) {
         return false;
      }

      try {
         NativeTypedArrayView var2 = (NativeTypedArrayView)var1;
         if (this.length != var2.length) {
            return false;
         }

         for (int var3 = 0; var3 < this.length; var3++) {
            if (!this.js_get(var3).equals(var2.js_get(var3))) {
               return false;
            }
         }

         return true;
      } catch (ClassCastException var4) {
         return false;
      }
   }

   @Override
   public int hashCode() {
      int var1 = 0;

      for (int var2 = 0; var2 < this.length; var2++) {
         var1 += this.js_get(var2).hashCode();
      }

      return var1;
   }

   @Override
   public Iterator<T> iterator() {
      return new NativeTypedArrayIterator<>(this, 0);
   }

   @Override
   public ListIterator<T> listIterator() {
      return new NativeTypedArrayIterator<>(this, 0);
   }

   @Override
   public ListIterator<T> listIterator(int var1) {
      if (this.checkIndex(var1)) {
         throw new IndexOutOfBoundsException();
      } else {
         return new NativeTypedArrayIterator<>(this, var1);
      }
   }

   @Override
   public List<T> subList(int var1, int var2) {
      throw new UnsupportedOperationException();
   }

   @Override
   public boolean add(T var1) {
      throw new UnsupportedOperationException();
   }

   @Override
   public void add(int var1, T var2) {
      throw new UnsupportedOperationException();
   }

   @Override
   public boolean addAll(Collection<? extends T> var1) {
      throw new UnsupportedOperationException();
   }

   @Override
   public boolean addAll(int var1, Collection<? extends T> var2) {
      throw new UnsupportedOperationException();
   }

   @Override
   public void clear() {
      throw new UnsupportedOperationException();
   }

   @Override
   public T remove(int var1) {
      throw new UnsupportedOperationException();
   }

   @Override
   public boolean remove(Object var1) {
      throw new UnsupportedOperationException();
   }

   @Override
   public boolean removeAll(Collection<?> var1) {
      throw new UnsupportedOperationException();
   }

   @Override
   public boolean retainAll(Collection<?> var1) {
      throw new UnsupportedOperationException();
   }
}
