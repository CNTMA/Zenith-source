package org.mozilla.javascript.typedarrays;

import org.mozilla.javascript.Context;
import org.mozilla.javascript.IdScriptableObject;
import org.mozilla.javascript.ScriptRuntime;
import org.mozilla.javascript.Scriptable;
import org.mozilla.javascript.Symbol;
import org.mozilla.javascript.SymbolKey;
import org.mozilla.javascript.Undefined;

public abstract class NativeArrayBufferView extends IdScriptableObject {
   private static final long serialVersionUID = 6884475582973958419L;
   private static Boolean useLittleEndian = null;
   protected final NativeArrayBuffer arrayBuffer;
   protected final int offset;
   protected final int byteLength;
   private static final int Id_buffer = 1;
   private static final int Id_byteOffset = 2;
   private static final int Id_byteLength = 3;
   protected static final int MAX_INSTANCE_ID = 3;

   public NativeArrayBufferView() {
      this.arrayBuffer = new NativeArrayBuffer();
      this.offset = 0;
      this.byteLength = 0;
   }

   protected NativeArrayBufferView(NativeArrayBuffer var1, int var2, int var3) {
      this.offset = var2;
      this.byteLength = var3;
      this.arrayBuffer = var1;
   }

   public NativeArrayBuffer getBuffer() {
      return this.arrayBuffer;
   }

   public int getByteOffset() {
      return this.offset;
   }

   public int getByteLength() {
      return this.byteLength;
   }

   protected static boolean useLittleEndian() {
      if (useLittleEndian == null) {
         Context var0 = Context.getCurrentContext();
         if (var0 == null) {
            return false;
         }

         useLittleEndian = var0.hasFeature(19);
      }

      return useLittleEndian;
   }

   protected static boolean isArg(Object[] var0, int var1) {
      return var0.length > var1 && !Undefined.instance.equals(var0[var1]);
   }

   @Override
   protected int getMaxInstanceId() {
      return 3;
   }

   @Override
   protected String getInstanceIdName(int var1) {
      switch (var1) {
         case 1:
            return "buffer";
         case 2:
            return "byteOffset";
         case 3:
            return "byteLength";
         default:
            return super.getInstanceIdName(var1);
      }
   }

   @Override
   protected Object getInstanceIdValue(int var1) {
      switch (var1) {
         case 1:
            return this.arrayBuffer;
         case 2:
            return ScriptRuntime.wrapInt(this.offset);
         case 3:
            return ScriptRuntime.wrapInt(this.byteLength);
         default:
            return super.getInstanceIdValue(var1);
      }
   }

   @Override
   protected int findInstanceIdInfo(String var1) {
      byte var2;
      switch (var1) {
         case "buffer":
            var2 = 1;
            break;
         case "byteOffset":
            var2 = 2;
            break;
         case "byteLength":
            var2 = 3;
            break;
         default:
            var2 = 0;
      }

      return var2 == 0 ? super.findInstanceIdInfo(var1) : instanceIdInfo(5, var2);
   }

   @Override
   public Object get(Symbol var1, Scriptable var2) {
      return SymbolKey.TO_STRING_TAG.equals(var1) ? this.getClassName() : super.get(var1, var2);
   }
}
