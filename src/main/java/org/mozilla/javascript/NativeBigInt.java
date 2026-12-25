package org.mozilla.javascript;

import java.math.BigInteger;
import java.util.Arrays;

final class NativeBigInt extends IdScriptableObject {
   private static final long serialVersionUID = 1335609231306775449L;
   private static final Object BIG_INT_TAG = "BigInt";
   private static final int ConstructorId_asIntN = -1;
   private static final int ConstructorId_asUintN = -2;
   private static final int Id_constructor = 1;
   private static final int Id_toString = 2;
   private static final int Id_toLocaleString = 3;
   private static final int Id_toSource = 4;
   private static final int Id_valueOf = 5;
   private static final int SymbolId_toStringTag = 6;
   private static final int MAX_PROTOTYPE_ID = 6;
   private BigInteger bigIntValue;

   static void init(Scriptable var0, boolean var1) {
      NativeBigInt var2 = new NativeBigInt(BigInteger.ZERO);
      var2.exportAsJSClass(6, var0, var1);
   }

   NativeBigInt(BigInteger var1) {
      this.bigIntValue = var1;
   }

   @Override
   public String getClassName() {
      return "BigInt";
   }

   @Override
   protected void fillConstructorProperties(IdFunctionObject var1) {
      this.addIdFunctionProperty(var1, BIG_INT_TAG, -1, "asIntN", 2);
      this.addIdFunctionProperty(var1, BIG_INT_TAG, -2, "asUintN", 2);
      super.fillConstructorProperties(var1);
   }

   @Override
   protected void initPrototypeId(int var1) {
      if (var1 == 6) {
         this.initPrototypeValue(6, SymbolKey.TO_STRING_TAG, this.getClassName(), 3);
      } else {
         String var2;
         byte var3;
         switch (var1) {
            case 1:
               var3 = 1;
               var2 = "constructor";
               break;
            case 2:
               var3 = 0;
               var2 = "toString";
               break;
            case 3:
               var3 = 0;
               var2 = "toLocaleString";
               break;
            case 4:
               var3 = 0;
               var2 = "toSource";
               break;
            case 5:
               var3 = 0;
               var2 = "valueOf";
               break;
            default:
               throw new IllegalArgumentException(String.valueOf(var1));
         }

         this.initPrototypeMethod(BIG_INT_TAG, var1, var2, var3);
      }
   }

   @Override
   public Object execIdCall(IdFunctionObject var1, Context var2, Scriptable var3, Scriptable var4, Object[] var5) {
      if (!var1.hasTag(BIG_INT_TAG)) {
         return super.execIdCall(var1, var2, var3, var4, var5);
      }

      int var6 = var1.methodId();
      if (var6 == 1) {
         if (var4 == null) {
            throw ScriptRuntime.typeErrorById("msg.not.ctor", BIG_INT_TAG);
         } else {
            return var5.length >= 1 ? ScriptRuntime.toBigInt(var5[0]) : BigInteger.ZERO;
         }
      } else {
         if (var6 < 1) {
            return execConstructorCall(var6, var5);
         }

         BigInteger var7 = ensureType(var4, NativeBigInt.class, var1).bigIntValue;
         switch (var6) {
            case 2:
            case 3:
               int var8 = var5.length != 0 && var5[0] != Undefined.instance ? ScriptRuntime.toInt32(var5[0]) : 10;
               return ScriptRuntime.bigIntToString(var7, var8);
            case 4:
               return "(new BigInt(" + ScriptRuntime.toString(var7) + "))";
            case 5:
               return var7;
            default:
               throw new IllegalArgumentException(String.valueOf(var6));
         }
      }
   }

   private static Object execConstructorCall(int var0, Object[] var1) {
      switch (var0) {
         case -2:
         case -1:
            int var2 = ScriptRuntime.toIndex(var1.length < 1 ? Undefined.instance : var1[0]);
            BigInteger var3 = ScriptRuntime.toBigInt(var1.length < 2 ? Undefined.instance : var1[1]);
            if (var2 == 0) {
               return BigInteger.ZERO;
            } else {
               byte[] var4 = var3.toByteArray();
               int var5 = var2 / 8 + 1;
               if (var5 > var4.length) {
                  return var3;
               }

               byte[] var6 = Arrays.copyOfRange(var4, var4.length - var5, var4.length);
               int var7 = var2 % 8;
               switch (var0) {
                  case -2:
                     var6[0] = (byte)(var6[0] & (1 << var7) - 1);
                     break;
                  case -1:
                     if (var7 == 0) {
                        var6[0] = (byte)(var6[1] < 0 ? -1 : 0);
                     } else if ((var6[0] & 1 << var7 - 1) != 0) {
                        var6[0] = (byte)(var6[0] | -1 << var7);
                     } else {
                        var6[0] = (byte)(var6[0] & (1 << var7) - 1);
                     }
               }

               return new BigInteger(var6);
            }
         default:
            throw new IllegalArgumentException(String.valueOf(var0));
      }
   }

   @Override
   public String toString() {
      return ScriptRuntime.bigIntToString(this.bigIntValue, 10);
   }

   @Override
   protected int findPrototypeId(Symbol var1) {
      return SymbolKey.TO_STRING_TAG.equals(var1) ? 6 : 0;
   }

   @Override
   protected int findPrototypeId(String var1) {
      byte var2;
      switch (var1) {
         case "constructor":
            var2 = 1;
            break;
         case "toString":
            var2 = 2;
            break;
         case "toLocaleString":
            var2 = 3;
            break;
         case "toSource":
            var2 = 4;
            break;
         case "valueOf":
            var2 = 5;
            break;
         default:
            var2 = 0;
      }

      return var2;
   }
}
