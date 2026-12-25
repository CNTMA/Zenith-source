package org.mozilla.javascript.typedarrays;

import org.mozilla.javascript.Context;
import org.mozilla.javascript.IdFunctionObject;
import org.mozilla.javascript.IdScriptableObject;
import org.mozilla.javascript.ScriptRuntime;
import org.mozilla.javascript.Scriptable;
import org.mozilla.javascript.Undefined;

public class NativeArrayBuffer extends IdScriptableObject {
   private static final long serialVersionUID = 3110411773054879549L;
   public static final String CLASS_NAME = "ArrayBuffer";
   private static final byte[] EMPTY_BUF = new byte[0];
   final byte[] buffer;
   private static final int Id_constructor = 1;
   private static final int Id_slice = 2;
   private static final int MAX_PROTOTYPE_ID = 2;
   private static final int ConstructorId_isView = -1;
   private static final int Id_byteLength = 1;
   private static final int MAX_INSTANCE_ID = 1;

   @Override
   public String getClassName() {
      return "ArrayBuffer";
   }

   public static void init(Context var0, Scriptable var1, boolean var2) {
      NativeArrayBuffer var3 = new NativeArrayBuffer();
      var3.exportAsJSClass(2, var1, var2);
   }

   public NativeArrayBuffer() {
      this.buffer = EMPTY_BUF;
   }

   public NativeArrayBuffer(double var1) {
      if (var1 >= 2.147483647E9) {
         throw ScriptRuntime.rangeError("length parameter (" + var1 + ") is too large ");
      }

      if (var1 == Double.NEGATIVE_INFINITY) {
         throw ScriptRuntime.rangeError("Negative array length " + var1);
      }

      if (var1 <= -1.0) {
         throw ScriptRuntime.rangeError("Negative array length " + var1);
      }

      int var3 = ScriptRuntime.toInt32(var1);
      if (var3 < 0) {
         throw ScriptRuntime.rangeError("Negative array length " + var1);
      }

      if (var3 == 0) {
         this.buffer = EMPTY_BUF;
      } else {
         this.buffer = new byte[var3];
      }
   }

   public int getLength() {
      return this.buffer.length;
   }

   public byte[] getBuffer() {
      return this.buffer;
   }

   public NativeArrayBuffer slice(double var1, double var3) {
      int var5 = ScriptRuntime.toInt32(Math.max(0.0, Math.min(this.buffer.length, var3 < 0.0 ? this.buffer.length + var3 : var3)));
      int var6 = ScriptRuntime.toInt32(Math.min(var5, Math.max(0.0, var1 < 0.0 ? this.buffer.length + var1 : var1)));
      int var7 = var5 - var6;
      NativeArrayBuffer var8 = new NativeArrayBuffer(var7);
      System.arraycopy(this.buffer, var6, var8.buffer, 0, var7);
      return var8;
   }

   @Override
   public Object execIdCall(IdFunctionObject var1, Context var2, Scriptable var3, Scriptable var4, Object[] var5) {
      if (!var1.hasTag("ArrayBuffer")) {
         return super.execIdCall(var1, var2, var3, var4, var5);
      }

      int var6 = var1.methodId();
      switch (var6) {
         case -1:
            return isArg(var5, 0) && var5[0] instanceof NativeArrayBufferView;
         case 0:
         default:
            throw new IllegalArgumentException(String.valueOf(var6));
         case 1:
            double var7 = isArg(var5, 0) ? ScriptRuntime.toNumber(var5[0]) : 0.0;
            return new NativeArrayBuffer(var7);
         case 2:
            NativeArrayBuffer var9 = realThis(var4, var1);
            double var10 = isArg(var5, 0) ? ScriptRuntime.toNumber(var5[0]) : 0.0;
            double var12 = isArg(var5, 1) ? ScriptRuntime.toNumber(var5[1]) : var9.buffer.length;
            return var9.slice(var10, var12);
      }
   }

   private static NativeArrayBuffer realThis(Scriptable var0, IdFunctionObject var1) {
      return ensureType(var0, NativeArrayBuffer.class, var1);
   }

   private static boolean isArg(Object[] var0, int var1) {
      return var0.length > var1 && !Undefined.instance.equals(var0[var1]);
   }

   @Override
   protected void initPrototypeId(int var1) {
      String var2;
      byte var3;
      switch (var1) {
         case 1:
            var3 = 1;
            var2 = "constructor";
            break;
         case 2:
            var3 = 2;
            var2 = "slice";
            break;
         default:
            throw new IllegalArgumentException(String.valueOf(var1));
      }

      this.initPrototypeMethod("ArrayBuffer", var1, var2, var3);
   }

   @Override
   protected int findPrototypeId(String var1) {
      byte var2;
      switch (var1) {
         case "constructor":
            var2 = 1;
            break;
         case "slice":
            var2 = 2;
            break;
         default:
            var2 = 0;
      }

      return var2;
   }

   @Override
   protected void fillConstructorProperties(IdFunctionObject var1) {
      this.addIdFunctionProperty(var1, "ArrayBuffer", -1, "isView", 1);
   }

   @Override
   protected int getMaxInstanceId() {
      return 1;
   }

   @Override
   protected String getInstanceIdName(int var1) {
      return var1 == 1 ? "byteLength" : super.getInstanceIdName(var1);
   }

   @Override
   protected Object getInstanceIdValue(int var1) {
      return var1 == 1 ? ScriptRuntime.wrapInt(this.buffer.length) : super.getInstanceIdValue(var1);
   }

   @Override
   protected int findInstanceIdInfo(String var1) {
      return "byteLength".equals(var1) ? instanceIdInfo(5, 1) : super.findInstanceIdInfo(var1);
   }
}
