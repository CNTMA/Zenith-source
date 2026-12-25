package org.mozilla.javascript;

public final class NativeCall extends IdScriptableObject {
   private static final long serialVersionUID = -7471457301304454454L;
   private static final Object CALL_TAG = "Call";
   private static final int Id_constructor = 1;
   private static final int MAX_PROTOTYPE_ID = 1;
   NativeFunction function;
   Object[] originalArgs;
   boolean isStrict;
   private Arguments arguments;
   transient NativeCall parentActivationCall;

   static void init(Scriptable var0, boolean var1) {
      NativeCall var2 = new NativeCall();
      var2.exportAsJSClass(1, var0, var1);
   }

   NativeCall() {
   }

   NativeCall(NativeFunction var1, Context var2, Scriptable var3, Object[] var4, boolean var5, boolean var6, boolean var7) {
      this.function = var1;
      this.setParentScope(var3);
      this.originalArgs = var4 == null ? ScriptRuntime.emptyArgs : var4;
      this.isStrict = var6;
      int var8 = var1.getParamAndVarCount();
      int var9 = var1.getParamCount();
      if (var8 != 0) {
         if (var7) {
            Object[] var10;
            if (var4.length >= var9) {
               var10 = new Object[var4.length - var9];
               System.arraycopy(var4, var9, var10, 0, var4.length - var9);
            } else {
               var10 = ScriptRuntime.emptyArgs;
            }

            for (int var11 = 0; var11 < var9; var11++) {
               String var12 = var1.getParamOrVarName(var11);
               Object var13 = var11 < var4.length ? var4[var11] : Undefined.instance;
               this.defineProperty(var12, (Object)var13, 4);
            }

            this.defineProperty(var1.getParamOrVarName(var9), var2.newArray(var3, var10), 4);
         } else {
            for (int var14 = 0; var14 < var9; var14++) {
               String var16 = var1.getParamOrVarName(var14);
               Object var18 = var14 < var4.length ? var4[var14] : Undefined.instance;
               this.defineProperty(var16, (Object)var18, 4);
            }
         }
      }

      if (!super.has("arguments", this) && !var5) {
         this.arguments = new Arguments(this);
         this.defineProperty("arguments", this.arguments, 4);
      }

      if (var8 != 0) {
         for (int var15 = var9; var15 < var8; var15++) {
            String var17 = var1.getParamOrVarName(var15);
            if (!super.has(var17, this)) {
               if (var1.getParamOrVarConst(var15)) {
                  this.defineProperty(var17, (Object)Undefined.instance, 13);
               } else if (!(var1 instanceof InterpretedFunction) || ((InterpretedFunction)var1).hasFunctionNamed(var17)) {
                  this.defineProperty(var17, (Object)Undefined.instance, 4);
               }
            }
         }
      }
   }

   @Override
   public String getClassName() {
      return "Call";
   }

   @Override
   protected int findPrototypeId(String var1) {
      return var1.equals("constructor") ? 1 : 0;
   }

   @Override
   protected void initPrototypeId(int var1) {
      if (var1 == 1) {
         byte var3 = 1;
         String var2 = "constructor";
         this.initPrototypeMethod(CALL_TAG, var1, var2, var3);
      } else {
         throw new IllegalArgumentException(String.valueOf(var1));
      }
   }

   @Override
   public Object execIdCall(IdFunctionObject var1, Context var2, Scriptable var3, Scriptable var4, Object[] var5) {
      if (!var1.hasTag(CALL_TAG)) {
         return super.execIdCall(var1, var2, var3, var4, var5);
      }

      int var6 = var1.methodId();
      if (var6 == 1) {
         if (var4 != null) {
            throw Context.reportRuntimeErrorById("msg.only.from.new", "Call");
         }

         ScriptRuntime.checkDeprecated(var2, "Call");
         NativeCall var7 = new NativeCall();
         var7.setPrototype(getObjectPrototype(var3));
         return var7;
      } else {
         throw new IllegalArgumentException(String.valueOf(var6));
      }
   }

   public void defineAttributesForArguments() {
      if (this.arguments != null) {
         this.arguments.defineAttributesForStrictMode();
      }
   }
}
