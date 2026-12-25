package org.mozilla.javascript.typedarrays;

import org.mozilla.javascript.Context;
import org.mozilla.javascript.IdFunctionObject;
import org.mozilla.javascript.ScriptRuntimeES6;
import org.mozilla.javascript.Scriptable;
import org.mozilla.javascript.Undefined;

public class NativeUint32Array extends NativeTypedArrayView<Long> {
   private static final long serialVersionUID = -7987831421954144244L;
   private static final String CLASS_NAME = "Uint32Array";
   private static final int BYTES_PER_ELEMENT = 4;

   public NativeUint32Array() {
   }

   public NativeUint32Array(NativeArrayBuffer var1, int var2, int var3) {
      super(var1, var2, var3, var3 * 4);
   }

   public NativeUint32Array(int var1) {
      this(new NativeArrayBuffer(var1 * 4.0), 0, var1);
   }

   @Override
   public String getClassName() {
      return "Uint32Array";
   }

   public static void init(Context var0, Scriptable var1, boolean var2) {
      NativeUint32Array var3 = new NativeUint32Array();
      IdFunctionObject var4 = var3.exportAsJSClass(7, var1, var2);
      ScriptRuntimeES6.addSymbolSpecies(var0, var1, var4);
   }

   protected NativeUint32Array construct(NativeArrayBuffer var1, int var2, int var3) {
      return new NativeUint32Array(var1, var2, var3);
   }

   @Override
   public int getBytesPerElement() {
      return 4;
   }

   protected NativeUint32Array realThis(Scriptable var1, IdFunctionObject var2) {
      return ensureType(var1, NativeUint32Array.class, var2);
   }

   @Override
   protected Object js_get(int var1) {
      return this.checkIndex(var1) ? Undefined.instance : ByteIo.readUint32(this.arrayBuffer.buffer, var1 * 4 + this.offset, useLittleEndian());
   }

   @Override
   protected Object js_set(int var1, Object var2) {
      if (this.checkIndex(var1)) {
         return Undefined.instance;
      }

      long var3 = Conversions.toUint32(var2);
      ByteIo.writeUint32(this.arrayBuffer.buffer, var1 * 4 + this.offset, var3, useLittleEndian());
      return null;
   }

   public Long get(int var1) {
      if (this.checkIndex(var1)) {
         throw new IndexOutOfBoundsException();
      } else {
         return (Long)this.js_get(var1);
      }
   }

   public Long set(int var1, Long var2) {
      if (this.checkIndex(var1)) {
         throw new IndexOutOfBoundsException();
      } else {
         return (Long)this.js_set(var1, var2);
      }
   }
}
