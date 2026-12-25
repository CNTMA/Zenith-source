package org.mozilla.javascript.typedarrays;

import org.mozilla.javascript.Context;
import org.mozilla.javascript.IdFunctionObject;
import org.mozilla.javascript.ScriptRuntimeES6;
import org.mozilla.javascript.Scriptable;
import org.mozilla.javascript.Undefined;

public class NativeInt16Array extends NativeTypedArrayView<Short> {
   private static final long serialVersionUID = -8592870435287581398L;
   private static final String CLASS_NAME = "Int16Array";
   private static final int BYTES_PER_ELEMENT = 2;

   public NativeInt16Array() {
   }

   public NativeInt16Array(NativeArrayBuffer var1, int var2, int var3) {
      super(var1, var2, var3, var3 * 2);
   }

   public NativeInt16Array(int var1) {
      this(new NativeArrayBuffer(var1 * 2.0), 0, var1);
   }

   @Override
   public String getClassName() {
      return "Int16Array";
   }

   public static void init(Context var0, Scriptable var1, boolean var2) {
      NativeInt16Array var3 = new NativeInt16Array();
      IdFunctionObject var4 = var3.exportAsJSClass(7, var1, var2);
      ScriptRuntimeES6.addSymbolSpecies(var0, var1, var4);
   }

   protected NativeInt16Array construct(NativeArrayBuffer var1, int var2, int var3) {
      return new NativeInt16Array(var1, var2, var3);
   }

   @Override
   public int getBytesPerElement() {
      return 2;
   }

   protected NativeInt16Array realThis(Scriptable var1, IdFunctionObject var2) {
      return ensureType(var1, NativeInt16Array.class, var2);
   }

   @Override
   protected Object js_get(int var1) {
      return this.checkIndex(var1) ? Undefined.instance : ByteIo.readInt16(this.arrayBuffer.buffer, var1 * 2 + this.offset, useLittleEndian());
   }

   @Override
   protected Object js_set(int var1, Object var2) {
      if (this.checkIndex(var1)) {
         return Undefined.instance;
      }

      int var3 = Conversions.toInt16(var2);
      ByteIo.writeInt16(this.arrayBuffer.buffer, var1 * 2 + this.offset, var3, useLittleEndian());
      return null;
   }

   public Short get(int var1) {
      if (this.checkIndex(var1)) {
         throw new IndexOutOfBoundsException();
      } else {
         return (Short)this.js_get(var1);
      }
   }

   public Short set(int var1, Short var2) {
      if (this.checkIndex(var1)) {
         throw new IndexOutOfBoundsException();
      } else {
         return (Short)this.js_set(var1, var2);
      }
   }
}
