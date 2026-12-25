package org.mozilla.javascript;

final class NativeBoolean extends IdScriptableObject {
   private static final long serialVersionUID = -3716996899943880933L;
   private static final Object BOOLEAN_TAG = "Boolean";
   private static final int Id_constructor = 1;
   private static final int Id_toString = 2;
   private static final int Id_toSource = 3;
   private static final int Id_valueOf = 4;
   private static final int MAX_PROTOTYPE_ID = 4;
   private boolean booleanValue;

   static void init(Scriptable var0, boolean var1) {
      NativeBoolean var2 = new NativeBoolean(false);
      var2.exportAsJSClass(4, var0, var1);
   }

   NativeBoolean(boolean var1) {
      this.booleanValue = var1;
   }

   @Override
   public String getClassName() {
      return "Boolean";
   }

   @Override
   public Object getDefaultValue(Class<?> var1) {
      return var1 == ScriptRuntime.BooleanClass ? ScriptRuntime.wrapBoolean(this.booleanValue) : super.getDefaultValue(var1);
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
            var3 = 0;
            var2 = "toString";
            break;
         case 3:
            var3 = 0;
            var2 = "toSource";
            break;
         case 4:
            var3 = 0;
            var2 = "valueOf";
            break;
         default:
            throw new IllegalArgumentException(String.valueOf(var1));
      }

      this.initPrototypeMethod(BOOLEAN_TAG, var1, var2, var3);
   }

   @Override
   public Object execIdCall(IdFunctionObject var1, Context var2, Scriptable var3, Scriptable var4, Object[] var5) {
      if (!var1.hasTag(BOOLEAN_TAG)) {
         return super.execIdCall(var1, var2, var3, var4, var5);
      }

      int var6 = var1.methodId();
      if (var6 != 1) {
         boolean var8 = ensureType(var4, NativeBoolean.class, var1).booleanValue;
         switch (var6) {
            case 2:
               return var8 ? "true" : "false";
            case 3:
               return var8 ? "(new Boolean(true))" : "(new Boolean(false))";
            case 4:
               return ScriptRuntime.wrapBoolean(var8);
            default:
               throw new IllegalArgumentException(String.valueOf(var6));
         }
      } else {
         boolean var7;
         if (var5.length == 0) {
            var7 = false;
         } else {
            var7 = var5[0] instanceof ScriptableObject && ((ScriptableObject)var5[0]).avoidObjectDetection() ? false : ScriptRuntime.toBoolean(var5[0]);
         }

         return var4 == null ? new NativeBoolean(var7) : ScriptRuntime.wrapBoolean(var7);
      }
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
         case "toSource":
            var2 = 3;
            break;
         case "valueOf":
            var2 = 4;
            break;
         default:
            var2 = 0;
      }

      return var2;
   }
}
