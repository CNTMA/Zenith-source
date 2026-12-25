package org.mozilla.javascript.typedarrays;

import org.mozilla.javascript.Context;
import org.mozilla.javascript.IdFunctionObject;
import org.mozilla.javascript.ScriptRuntime;
import org.mozilla.javascript.ScriptRuntimeES6;
import org.mozilla.javascript.Scriptable;
import org.mozilla.javascript.Undefined;

public class NativeInt32Array extends NativeTypedArrayView<Integer> {
   private static final long serialVersionUID = -8963461831950499340L;
   private static final String CLASS_NAME = "Int32Array";
   private static final int BYTES_PER_ELEMENT = 4;

   public NativeInt32Array() {
   }

   public NativeInt32Array(NativeArrayBuffer var1, int var2, int var3) {
      super(var1, var2, var3, var3 * 4);
   }

   public NativeInt32Array(int var1) {
      this(new NativeArrayBuffer(var1 * 4.0), 0, var1);
   }

   @Override
   public String getClassName() {
      return "Int32Array";
   }

   public static void init(Context var0, Scriptable var1, boolean var2) {
      NativeInt32Array var3 = new NativeInt32Array();
      IdFunctionObject var4 = var3.exportAsJSClass(7, var1, var2);
      ScriptRuntimeES6.addSymbolSpecies(var0, var1, var4);
   }

   protected NativeInt32Array construct(NativeArrayBuffer var1, int var2, int var3) {
      return new NativeInt32Array(var1, var2, var3);
   }

   @Override
   public int getBytesPerElement() {
      return 4;
   }

   protected NativeInt32Array realThis(Scriptable var1, IdFunctionObject var2) {
      return ensureType(var1, NativeInt32Array.class, var2);
   }

   @Override
   protected Object js_get(int var1) {
      return this.checkIndex(var1) ? Undefined.instance : ByteIo.readInt32(this.arrayBuffer.buffer, var1 * 4 + this.offset, useLittleEndian());
   }

   @Override
   protected Object js_set(int var1, Object var2) {
      if (this.checkIndex(var1)) {
         return Undefined.instance;
      }

      int var3 = ScriptRuntime.toInt32(var2);
      ByteIo.writeInt32(this.arrayBuffer.buffer, var1 * 4 + this.offset, var3, useLittleEndian());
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
