package org.mozilla.javascript.typedarrays;

import org.mozilla.javascript.Context;
import org.mozilla.javascript.IdFunctionObject;
import org.mozilla.javascript.ScriptRuntimeES6;
import org.mozilla.javascript.Scriptable;
import org.mozilla.javascript.Undefined;

public class NativeUint16Array extends NativeTypedArrayView<Integer> {
   private static final long serialVersionUID = 7700018949434240321L;
   private static final String CLASS_NAME = "Uint16Array";
   private static final int BYTES_PER_ELEMENT = 2;

   public NativeUint16Array() {
   }

   public NativeUint16Array(NativeArrayBuffer var1, int var2, int var3) {
      super(var1, var2, var3, var3 * 2);
   }

   public NativeUint16Array(int var1) {
      this(new NativeArrayBuffer(var1 * 2.0), 0, var1);
   }

   @Override
   public String getClassName() {
      return "Uint16Array";
   }

   public static void init(Context var0, Scriptable var1, boolean var2) {
      NativeUint16Array var3 = new NativeUint16Array();
      IdFunctionObject var4 = var3.exportAsJSClass(7, var1, var2);
      ScriptRuntimeES6.addSymbolSpecies(var0, var1, var4);
   }

   protected NativeUint16Array construct(NativeArrayBuffer var1, int var2, int var3) {
      return new NativeUint16Array(var1, var2, var3);
   }

   @Override
   public int getBytesPerElement() {
      return 2;
   }

   protected NativeUint16Array realThis(Scriptable var1, IdFunctionObject var2) {
      return ensureType(var1, NativeUint16Array.class, var2);
   }

   @Override
   protected Object js_get(int var1) {
      return this.checkIndex(var1) ? Undefined.instance : ByteIo.readUint16(this.arrayBuffer.buffer, var1 * 2 + this.offset, useLittleEndian());
   }

   @Override
   protected Object js_set(int var1, Object var2) {
      if (this.checkIndex(var1)) {
         return Undefined.instance;
      }

      int var3 = Conversions.toUint16(var2);
      ByteIo.writeUint16(this.arrayBuffer.buffer, var1 * 2 + this.offset, var3, useLittleEndian());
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
