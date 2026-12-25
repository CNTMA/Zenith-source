package org.mozilla.javascript.typedarrays;

import org.mozilla.javascript.Context;
import org.mozilla.javascript.IdFunctionObject;
import org.mozilla.javascript.ScriptRuntime;
import org.mozilla.javascript.Scriptable;
import org.mozilla.javascript.Undefined;

public class NativeDataView extends NativeArrayBufferView {
   private static final long serialVersionUID = 1427967607557438968L;
   public static final String CLASS_NAME = "DataView";
   private static final int Id_constructor = 1;
   private static final int Id_getInt8 = 2;
   private static final int Id_getUint8 = 3;
   private static final int Id_getInt16 = 4;
   private static final int Id_getUint16 = 5;
   private static final int Id_getInt32 = 6;
   private static final int Id_getUint32 = 7;
   private static final int Id_getFloat32 = 8;
   private static final int Id_getFloat64 = 9;
   private static final int Id_setInt8 = 10;
   private static final int Id_setUint8 = 11;
   private static final int Id_setInt16 = 12;
   private static final int Id_setUint16 = 13;
   private static final int Id_setInt32 = 14;
   private static final int Id_setUint32 = 15;
   private static final int Id_setFloat32 = 16;
   private static final int Id_setFloat64 = 17;
   private static final int MAX_PROTOTYPE_ID = 17;

   public NativeDataView() {
   }

   public NativeDataView(NativeArrayBuffer var1, int var2, int var3) {
      super(var1, var2, var3);
   }

   @Override
   public String getClassName() {
      return "DataView";
   }

   public static void init(Context var0, Scriptable var1, boolean var2) {
      NativeDataView var3 = new NativeDataView();
      var3.exportAsJSClass(17, var1, var2);
   }

   private static int determinePos(Object[] var0) {
      if (isArg(var0, 0)) {
         double var1 = ScriptRuntime.toNumber(var0[0]);
         if (Double.isInfinite(var1)) {
            throw ScriptRuntime.rangeError("offset out of range");
         } else {
            return ScriptRuntime.toInt32(var1);
         }
      } else {
         return 0;
      }
   }

   private void rangeCheck(int var1, int var2) {
      if (var1 < 0 || var1 + var2 > this.byteLength) {
         throw ScriptRuntime.rangeError("offset out of range");
      }
   }

   private static NativeDataView realThis(Scriptable var0, IdFunctionObject var1) {
      return ensureType(var0, NativeDataView.class, var1);
   }

   private static NativeDataView js_constructor(Object[] var0) {
      if (isArg(var0, 0) && var0[0] instanceof NativeArrayBuffer) {
         NativeArrayBuffer var1 = (NativeArrayBuffer)var0[0];
         int var2;
         if (isArg(var0, 1)) {
            double var3 = ScriptRuntime.toNumber(var0[1]);
            if (Double.isInfinite(var3)) {
               throw ScriptRuntime.rangeError("offset out of range");
            }

            var2 = ScriptRuntime.toInt32(var3);
         } else {
            var2 = 0;
         }

         int var6;
         if (isArg(var0, 2)) {
            double var4 = ScriptRuntime.toNumber(var0[2]);
            if (Double.isInfinite(var4)) {
               throw ScriptRuntime.rangeError("offset out of range");
            }

            var6 = ScriptRuntime.toInt32(var4);
         } else {
            var6 = var1.getLength() - var2;
         }

         if (var6 < 0) {
            throw ScriptRuntime.rangeError("length out of range");
         } else if (var2 >= 0 && var2 + var6 <= var1.getLength()) {
            return new NativeDataView(var1, var2, var6);
         } else {
            throw ScriptRuntime.rangeError("offset out of range");
         }
      } else {
         throw ScriptRuntime.constructError("TypeError", "Missing parameters");
      }
   }

   private Object js_getInt(int var1, boolean var2, Object[] var3) {
      int var4 = determinePos(var3);
      this.rangeCheck(var4, var1);
      boolean var5 = isArg(var3, 1) && var1 > 1 && ScriptRuntime.toBoolean(var3[1]);
      switch (var1) {
         case 1:
            if (var2) {
               return ByteIo.readInt8(this.arrayBuffer.buffer, this.offset + var4);
            }

            return ByteIo.readUint8(this.arrayBuffer.buffer, this.offset + var4);
         case 2:
            if (var2) {
               return ByteIo.readInt16(this.arrayBuffer.buffer, this.offset + var4, var5);
            }

            return ByteIo.readUint16(this.arrayBuffer.buffer, this.offset + var4, var5);
         case 3:
         default:
            throw new AssertionError();
         case 4:
            return var2
               ? ByteIo.readInt32(this.arrayBuffer.buffer, this.offset + var4, var5)
               : ByteIo.readUint32(this.arrayBuffer.buffer, this.offset + var4, var5);
      }
   }

   private Object js_getFloat(int var1, Object[] var2) {
      int var3 = determinePos(var2);
      this.rangeCheck(var3, var1);
      boolean var4 = isArg(var2, 1) && var1 > 1 && ScriptRuntime.toBoolean(var2[1]);
      switch (var1) {
         case 4:
            return ByteIo.readFloat32(this.arrayBuffer.buffer, this.offset + var3, var4);
         case 8:
            return ByteIo.readFloat64(this.arrayBuffer.buffer, this.offset + var3, var4);
         default:
            throw new AssertionError();
      }
   }

   private void js_setInt(int var1, boolean var2, Object[] var3) {
      int var4 = determinePos(var3);
      if (var4 < 0) {
         throw ScriptRuntime.rangeError("offset out of range");
      }

      boolean var5 = isArg(var3, 2) && var1 > 1 && ScriptRuntime.toBoolean(var3[2]);
      Object var6 = ScriptRuntime.zeroObj;
      if (var3.length > 1) {
         var6 = var3[1];
      }

      switch (var1) {
         case 1:
            if (var2) {
               int var12 = Conversions.toInt8(var6);
               if (var4 + var1 > this.byteLength) {
                  throw ScriptRuntime.rangeError("offset out of range");
               }

               ByteIo.writeInt8(this.arrayBuffer.buffer, this.offset + var4, var12);
            } else {
               int var13 = Conversions.toUint8(var6);
               if (var4 + var1 > this.byteLength) {
                  throw ScriptRuntime.rangeError("offset out of range");
               }

               ByteIo.writeUint8(this.arrayBuffer.buffer, this.offset + var4, var13);
            }
            break;
         case 2:
            if (var2) {
               int var10 = Conversions.toInt16(var6);
               if (var4 + var1 > this.byteLength) {
                  throw ScriptRuntime.rangeError("offset out of range");
               }

               ByteIo.writeInt16(this.arrayBuffer.buffer, this.offset + var4, var10, var5);
            } else {
               int var11 = Conversions.toUint16(var6);
               if (var4 + var1 > this.byteLength) {
                  throw ScriptRuntime.rangeError("offset out of range");
               }

               ByteIo.writeUint16(this.arrayBuffer.buffer, this.offset + var4, var11, var5);
            }
            break;
         case 3:
         default:
            throw new AssertionError();
         case 4:
            if (var2) {
               int var7 = Conversions.toInt32(var6);
               if (var4 + var1 > this.byteLength) {
                  throw ScriptRuntime.rangeError("offset out of range");
               }

               ByteIo.writeInt32(this.arrayBuffer.buffer, this.offset + var4, var7, var5);
            } else {
               long var9 = Conversions.toUint32(var6);
               if (var4 + var1 > this.byteLength) {
                  throw ScriptRuntime.rangeError("offset out of range");
               }

               ByteIo.writeUint32(this.arrayBuffer.buffer, this.offset + var4, var9, var5);
            }
      }
   }

   private void js_setFloat(int var1, Object[] var2) {
      int var3 = determinePos(var2);
      if (var3 < 0) {
         throw ScriptRuntime.rangeError("offset out of range");
      }

      boolean var4 = isArg(var2, 2) && var1 > 1 && ScriptRuntime.toBoolean(var2[2]);
      double var5 = Double.NaN;
      if (var2.length > 1) {
         var5 = ScriptRuntime.toNumber(var2[1]);
      }

      if (var3 + var1 > this.byteLength) {
         throw ScriptRuntime.rangeError("offset out of range");
      }

      switch (var1) {
         case 4:
            ByteIo.writeFloat32(this.arrayBuffer.buffer, this.offset + var3, var5, var4);
            break;
         case 8:
            ByteIo.writeFloat64(this.arrayBuffer.buffer, this.offset + var3, var5, var4);
            break;
         default:
            throw new AssertionError();
      }
   }

   @Override
   public Object execIdCall(IdFunctionObject var1, Context var2, Scriptable var3, Scriptable var4, Object[] var5) {
      if (!var1.hasTag(this.getClassName())) {
         return super.execIdCall(var1, var2, var3, var4, var5);
      }

      int var6 = var1.methodId();
      switch (var6) {
         case 1:
            return js_constructor(var5);
         case 2:
            return realThis(var4, var1).js_getInt(1, true, var5);
         case 3:
            return realThis(var4, var1).js_getInt(1, false, var5);
         case 4:
            return realThis(var4, var1).js_getInt(2, true, var5);
         case 5:
            return realThis(var4, var1).js_getInt(2, false, var5);
         case 6:
            return realThis(var4, var1).js_getInt(4, true, var5);
         case 7:
            return realThis(var4, var1).js_getInt(4, false, var5);
         case 8:
            return realThis(var4, var1).js_getFloat(4, var5);
         case 9:
            return realThis(var4, var1).js_getFloat(8, var5);
         case 10:
            realThis(var4, var1).js_setInt(1, true, var5);
            return Undefined.instance;
         case 11:
            realThis(var4, var1).js_setInt(1, false, var5);
            return Undefined.instance;
         case 12:
            realThis(var4, var1).js_setInt(2, true, var5);
            return Undefined.instance;
         case 13:
            realThis(var4, var1).js_setInt(2, false, var5);
            return Undefined.instance;
         case 14:
            realThis(var4, var1).js_setInt(4, true, var5);
            return Undefined.instance;
         case 15:
            realThis(var4, var1).js_setInt(4, false, var5);
            return Undefined.instance;
         case 16:
            realThis(var4, var1).js_setFloat(4, var5);
            return Undefined.instance;
         case 17:
            realThis(var4, var1).js_setFloat(8, var5);
            return Undefined.instance;
         default:
            throw new IllegalArgumentException(String.valueOf(var6));
      }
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
            var3 = 1;
            var2 = "getInt8";
            break;
         case 3:
            var3 = 1;
            var2 = "getUint8";
            break;
         case 4:
            var3 = 1;
            var2 = "getInt16";
            break;
         case 5:
            var3 = 1;
            var2 = "getUint16";
            break;
         case 6:
            var3 = 1;
            var2 = "getInt32";
            break;
         case 7:
            var3 = 1;
            var2 = "getUint32";
            break;
         case 8:
            var3 = 1;
            var2 = "getFloat32";
            break;
         case 9:
            var3 = 1;
            var2 = "getFloat64";
            break;
         case 10:
            var3 = 2;
            var2 = "setInt8";
            break;
         case 11:
            var3 = 2;
            var2 = "setUint8";
            break;
         case 12:
            var3 = 2;
            var2 = "setInt16";
            break;
         case 13:
            var3 = 2;
            var2 = "setUint16";
            break;
         case 14:
            var3 = 2;
            var2 = "setInt32";
            break;
         case 15:
            var3 = 2;
            var2 = "setUint32";
            break;
         case 16:
            var3 = 2;
            var2 = "setFloat32";
            break;
         case 17:
            var3 = 2;
            var2 = "setFloat64";
            break;
         default:
            throw new IllegalArgumentException(String.valueOf(var1));
      }

      this.initPrototypeMethod(this.getClassName(), var1, var2, var3);
   }

   @Override
   protected int findPrototypeId(String var1) {
      byte var2;
      switch (var1) {
         case "constructor":
            var2 = 1;
            break;
         case "getInt8":
            var2 = 2;
            break;
         case "getUint8":
            var2 = 3;
            break;
         case "getInt16":
            var2 = 4;
            break;
         case "getUint16":
            var2 = 5;
            break;
         case "getInt32":
            var2 = 6;
            break;
         case "getUint32":
            var2 = 7;
            break;
         case "getFloat32":
            var2 = 8;
            break;
         case "getFloat64":
            var2 = 9;
            break;
         case "setInt8":
            var2 = 10;
            break;
         case "setUint8":
            var2 = 11;
            break;
         case "setInt16":
            var2 = 12;
            break;
         case "setUint16":
            var2 = 13;
            break;
         case "setInt32":
            var2 = 14;
            break;
         case "setUint32":
            var2 = 15;
            break;
         case "setFloat32":
            var2 = 16;
            break;
         case "setFloat64":
            var2 = 17;
            break;
         default:
            var2 = 0;
      }

      return var2;
   }
}
