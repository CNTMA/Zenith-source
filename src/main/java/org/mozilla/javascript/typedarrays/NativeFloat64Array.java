package org.mozilla.javascript.typedarrays;

import org.mozilla.javascript.Context;
import org.mozilla.javascript.IdFunctionObject;
import org.mozilla.javascript.ScriptRuntime;
import org.mozilla.javascript.ScriptRuntimeES6;
import org.mozilla.javascript.Scriptable;
import org.mozilla.javascript.Undefined;

public class NativeFloat64Array extends NativeTypedArrayView<Double> {
   private static final long serialVersionUID = -1255405650050639335L;
   private static final String CLASS_NAME = "Float64Array";
   private static final int BYTES_PER_ELEMENT = 8;

   public NativeFloat64Array() {
   }

   public NativeFloat64Array(NativeArrayBuffer var1, int var2, int var3) {
      super(var1, var2, var3, var3 * 8);
   }

   public NativeFloat64Array(int var1) {
      this(new NativeArrayBuffer(var1 * 8.0), 0, var1);
   }

   @Override
   public String getClassName() {
      return "Float64Array";
   }

   public static void init(Context var0, Scriptable var1, boolean var2) {
      NativeFloat64Array var3 = new NativeFloat64Array();
      IdFunctionObject var4 = var3.exportAsJSClass(7, var1, var2);
      ScriptRuntimeES6.addSymbolSpecies(var0, var1, var4);
   }

   protected NativeFloat64Array construct(NativeArrayBuffer var1, int var2, int var3) {
      return new NativeFloat64Array(var1, var2, var3);
   }

   @Override
   public int getBytesPerElement() {
      return 8;
   }

   protected NativeFloat64Array realThis(Scriptable var1, IdFunctionObject var2) {
      return ensureType(var1, NativeFloat64Array.class, var2);
   }

   @Override
   protected Object js_get(int var1) {
      if (this.checkIndex(var1)) {
         return Undefined.instance;
      }

      long var2 = ByteIo.readUint64Primitive(this.arrayBuffer.buffer, var1 * 8 + this.offset, useLittleEndian());
      return Double.longBitsToDouble(var2);
   }

   @Override
   protected Object js_set(int var1, Object var2) {
      if (this.checkIndex(var1)) {
         return Undefined.instance;
      }

      double var3 = ScriptRuntime.toNumber(var2);
      long var5 = Double.doubleToLongBits(var3);
      ByteIo.writeUint64(this.arrayBuffer.buffer, var1 * 8 + this.offset, var5, useLittleEndian());
      return null;
   }

   public Double get(int var1) {
      if (this.checkIndex(var1)) {
         throw new IndexOutOfBoundsException();
      } else {
         return (Double)this.js_get(var1);
      }
   }

   public Double set(int var1, Double var2) {
      if (this.checkIndex(var1)) {
         throw new IndexOutOfBoundsException();
      } else {
         return (Double)this.js_set(var1, var2);
      }
   }
}
