package org.mozilla.javascript.typedarrays;

import org.mozilla.javascript.Context;
import org.mozilla.javascript.IdFunctionObject;
import org.mozilla.javascript.ScriptRuntime;
import org.mozilla.javascript.ScriptRuntimeES6;
import org.mozilla.javascript.Scriptable;
import org.mozilla.javascript.Undefined;

public class NativeFloat32Array extends NativeTypedArrayView<Float> {
   private static final long serialVersionUID = -8963461831950499340L;
   private static final String CLASS_NAME = "Float32Array";
   private static final int BYTES_PER_ELEMENT = 4;

   public NativeFloat32Array() {
   }

   public NativeFloat32Array(NativeArrayBuffer var1, int var2, int var3) {
      super(var1, var2, var3, var3 * 4);
   }

   public NativeFloat32Array(int var1) {
      this(new NativeArrayBuffer(var1 * 4.0), 0, var1);
   }

   @Override
   public String getClassName() {
      return "Float32Array";
   }

   public static void init(Context var0, Scriptable var1, boolean var2) {
      NativeFloat32Array var3 = new NativeFloat32Array();
      IdFunctionObject var4 = var3.exportAsJSClass(7, var1, var2);
      ScriptRuntimeES6.addSymbolSpecies(var0, var1, var4);
   }

   protected NativeFloat32Array construct(NativeArrayBuffer var1, int var2, int var3) {
      return new NativeFloat32Array(var1, var2, var3);
   }

   @Override
   public int getBytesPerElement() {
      return 4;
   }

   protected NativeFloat32Array realThis(Scriptable var1, IdFunctionObject var2) {
      return ensureType(var1, NativeFloat32Array.class, var2);
   }

   @Override
   protected Object js_get(int var1) {
      return this.checkIndex(var1) ? Undefined.instance : ByteIo.readFloat32(this.arrayBuffer.buffer, var1 * 4 + this.offset, useLittleEndian());
   }

   @Override
   protected Object js_set(int var1, Object var2) {
      if (this.checkIndex(var1)) {
         return Undefined.instance;
      }

      double var3 = ScriptRuntime.toNumber(var2);
      ByteIo.writeFloat32(this.arrayBuffer.buffer, var1 * 4 + this.offset, var3, useLittleEndian());
      return null;
   }

   public Float get(int var1) {
      if (this.checkIndex(var1)) {
         throw new IndexOutOfBoundsException();
      } else {
         return (Float)this.js_get(var1);
      }
   }

   public Float set(int var1, Float var2) {
      if (this.checkIndex(var1)) {
         throw new IndexOutOfBoundsException();
      } else {
         return (Float)this.js_set(var1, var2);
      }
   }
}
