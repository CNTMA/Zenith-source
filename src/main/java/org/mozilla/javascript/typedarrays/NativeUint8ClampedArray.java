package org.mozilla.javascript.typedarrays;

import org.mozilla.javascript.Context;
import org.mozilla.javascript.IdFunctionObject;
import org.mozilla.javascript.ScriptRuntimeES6;
import org.mozilla.javascript.Scriptable;
import org.mozilla.javascript.Undefined;

public class NativeUint8ClampedArray extends NativeTypedArrayView<Integer> {
   private static final long serialVersionUID = -3349419704390398895L;
   private static final String CLASS_NAME = "Uint8ClampedArray";

   public NativeUint8ClampedArray() {
   }

   public NativeUint8ClampedArray(NativeArrayBuffer var1, int var2, int var3) {
      super(var1, var2, var3, var3);
   }

   public NativeUint8ClampedArray(int var1) {
      this(new NativeArrayBuffer(var1), 0, var1);
   }

   @Override
   public String getClassName() {
      return "Uint8ClampedArray";
   }

   public static void init(Context var0, Scriptable var1, boolean var2) {
      NativeUint8ClampedArray var3 = new NativeUint8ClampedArray();
      IdFunctionObject var4 = var3.exportAsJSClass(7, var1, var2);
      ScriptRuntimeES6.addSymbolSpecies(var0, var1, var4);
   }

   protected NativeUint8ClampedArray construct(NativeArrayBuffer var1, int var2, int var3) {
      return new NativeUint8ClampedArray(var1, var2, var3);
   }

   @Override
   public int getBytesPerElement() {
      return 1;
   }

   protected NativeUint8ClampedArray realThis(Scriptable var1, IdFunctionObject var2) {
      return ensureType(var1, NativeUint8ClampedArray.class, var2);
   }

   @Override
   protected Object js_get(int var1) {
      return this.checkIndex(var1) ? Undefined.instance : ByteIo.readUint8(this.arrayBuffer.buffer, var1 + this.offset);
   }

   @Override
   protected Object js_set(int var1, Object var2) {
      if (this.checkIndex(var1)) {
         return Undefined.instance;
      }

      int var3 = Conversions.toUint8Clamp(var2);
      ByteIo.writeUint8(this.arrayBuffer.buffer, var1 + this.offset, var3);
      return null;
   }

   public Integer get(int var1) {
      if (this.checkIndex(var1)) {
         throw new IndexOutOfBoundsException();
      } else {
         return (Integer)this.js_get(var1);
      }
   }

   public Integer set(int var1, Integer var2) {
      if (this.checkIndex(var1)) {
         throw new IndexOutOfBoundsException();
      } else {
         return (Integer)this.js_set(var1, var2);
      }
   }
}
