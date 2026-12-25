package org.mozilla.javascript;

final class Arguments extends IdScriptableObject {
   private static final long serialVersionUID = 4275508002492040609L;
   private static final String FTAG = "Arguments";
   private static final int Id_callee = 1;
   private static final int Id_length = 2;
   private static final int Id_caller = 3;
   private static final int MAX_INSTANCE_ID = 3;
   private Object callerObj;
   private Object calleeObj;
   private Object lengthObj;
   private int callerAttr = 2;
   private int calleeAttr = 2;
   private int lengthAttr = 2;
   private NativeCall activation;
   private Object[] args;

   public Arguments(NativeCall var1) {
      this.activation = var1;
      Scriptable var2 = var1.getParentScope();
      this.setParentScope(var2);
      this.setPrototype(ScriptableObject.getObjectPrototype(var2));
      this.args = var1.originalArgs;
      this.lengthObj = this.args.length;
      NativeFunction var3 = var1.function;
      this.calleeObj = var3;
      int var4 = var3.getLanguageVersion();
      if (var4 <= 130 && var4 != 0) {
         this.callerObj = null;
      } else {
         this.callerObj = NOT_FOUND;
      }

      this.defineProperty(
         SymbolKey.ITERATOR, TopLevel.getBuiltinPrototype(ScriptableObject.getTopLevelScope(var2), TopLevel.Builtins.Array).get("values", var2), 2
      );
   }

   @Override
   public String getClassName() {
      return "Arguments";
   }

   private Object arg(int var1) {
      return var1 >= 0 && this.args.length > var1 ? this.args[var1] : NOT_FOUND;
   }

   private void putIntoActivation(int var1, Object var2) {
      String var3 = this.activation.function.getParamOrVarName(var1);
      this.activation.put(var3, this.activation, var2);
   }

   private Object getFromActivation(int var1) {
      String var2 = this.activation.function.getParamOrVarName(var1);
      return this.activation.get(var2, this.activation);
   }

   private void replaceArg(int var1, Object var2) {
      if (this.sharedWithActivation(var1)) {
         this.putIntoActivation(var1, var2);
      }

      synchronized (this) {
         if (this.args == this.activation.originalArgs) {
            this.args = (Object[])this.args.clone();
         }

         this.args[var1] = var2;
      }
   }

   private void removeArg(int var1) {
      synchronized (this) {
         if (this.args[var1] != NOT_FOUND) {
            if (this.args == this.activation.originalArgs) {
               this.args = (Object[])this.args.clone();
            }

            this.args[var1] = NOT_FOUND;
         }
      }
   }

   @Override
   public boolean has(int var1, Scriptable var2) {
      return this.arg(var1) != NOT_FOUND ? true : super.has(var1, var2);
   }

   @Override
   public Object get(int var1, Scriptable var2) {
      Object var3 = this.arg(var1);
      if (var3 == NOT_FOUND) {
         return super.get(var1, var2);
      } else {
         return this.sharedWithActivation(var1) ? this.getFromActivation(var1) : var3;
      }
   }

   private boolean sharedWithActivation(int var1) {
      Context var2 = Context.getContext();
      if (var2.isStrictMode()) {
         return false;
      }

      NativeFunction var3 = this.activation.function;
      int var4 = var3.getParamCount();
      if (var1 >= var4) {
         return false;
      }

      if (var1 < var4 - 1) {
         String var5 = var3.getParamOrVarName(var1);

         for (int var6 = var1 + 1; var6 < var4; var6++) {
            if (var5.equals(var3.getParamOrVarName(var6))) {
               return false;
            }
         }
      }

      return true;
   }

   @Override
   public void put(int var1, Scriptable var2, Object var3) {
      if (this.arg(var1) == NOT_FOUND) {
         super.put(var1, var2, var3);
      } else {
         this.replaceArg(var1, var3);
      }
   }

   @Override
   public void put(String var1, Scriptable var2, Object var3) {
      super.put(var1, var2, var3);
   }

   @Override
   public void delete(int var1) {
      if (0 <= var1 && var1 < this.args.length) {
         this.removeArg(var1);
      }

      super.delete(var1);
   }

   @Override
   protected int getMaxInstanceId() {
      return 3;
   }

   @Override
   protected int findInstanceIdInfo(String var1) {
      byte var2;
      switch (var1) {
         case "callee":
            var2 = 1;
            break;
         case "length":
            var2 = 2;
            break;
         case "caller":
            var2 = 3;
            break;
         default:
            var2 = 0;
      }

      Context var5 = Context.getContext();
      if (!var5.isStrictMode() || var2 != 1 && var2 != 3) {
         if (var2 == 0) {
            return super.findInstanceIdInfo(var1);
         }

         int var6;
         switch (var2) {
            case 1:
               var6 = this.calleeAttr;
               break;
            case 2:
               var6 = this.lengthAttr;
               break;
            case 3:
               var6 = this.callerAttr;
               break;
            default:
               throw new IllegalStateException();
         }

         return instanceIdInfo(var6, var2);
      } else {
         return super.findInstanceIdInfo(var1);
      }
   }

   @Override
   protected String getInstanceIdName(int var1) {
      switch (var1) {
         case 1:
            return "callee";
         case 2:
            return "length";
         case 3:
            return "caller";
         default:
            return null;
      }
   }

   @Override
   protected Object getInstanceIdValue(int var1) {
      switch (var1) {
         case 1:
            return this.calleeObj;
         case 2:
            return this.lengthObj;
         case 3:
            Object var2 = this.callerObj;
            if (var2 == UniqueTag.NULL_VALUE) {
               var2 = null;
            } else if (var2 == null) {
               NativeCall var3 = this.activation.parentActivationCall;
               if (var3 != null) {
                  var2 = var3.get("arguments", var3);
               }
            }

            return var2;
         default:
            return super.getInstanceIdValue(var1);
      }
   }

   @Override
   protected void setInstanceIdValue(int var1, Object var2) {
      switch (var1) {
         case 1:
            this.calleeObj = var2;
            return;
         case 2:
            this.lengthObj = var2;
            return;
         case 3:
            this.callerObj = var2 != null ? var2 : UniqueTag.NULL_VALUE;
            return;
         default:
            super.setInstanceIdValue(var1, var2);
      }
   }

   @Override
   protected void setInstanceIdAttributes(int var1, int var2) {
      switch (var1) {
         case 1:
            this.calleeAttr = var2;
            return;
         case 2:
            this.lengthAttr = var2;
            return;
         case 3:
            this.callerAttr = var2;
            return;
         default:
            super.setInstanceIdAttributes(var1, var2);
      }
   }

   @Override
   Object[] getIds(boolean var1, boolean var2) {
      Object[] var3 = super.getIds(var1, var2);
      if (this.args.length != 0) {
         boolean[] var4 = new boolean[this.args.length];
         int var5 = this.args.length;

         for (int var6 = 0; var6 != var3.length; var6++) {
            Object var7 = var3[var6];
            if (var7 instanceof Integer) {
               int var8 = (Integer)var7;
               if (0 <= var8 && var8 < this.args.length && !var4[var8]) {
                  var4[var8] = true;
                  var5--;
               }
            }
         }

         if (!var1) {
            for (int var9 = 0; var9 < var4.length; var9++) {
               if (!var4[var9] && super.has(var9, this)) {
                  var4[var9] = true;
                  var5--;
               }
            }
         }

         if (var5 != 0) {
            Object[] var10 = new Object[var5 + var3.length];
            System.arraycopy(var3, 0, var10, var5, var3.length);
            var3 = var10;
            int var11 = 0;

            for (int var12 = 0; var12 != this.args.length; var12++) {
               if (!var4[var12]) {
                  var3[var11] = var12;
                  var11++;
               }
            }

            if (var11 != var5) {
               Kit.codeBug();
            }
         }
      }

      return var3;
   }

   @Override
   protected ScriptableObject getOwnPropertyDescriptor(Context var1, Object var2) {
      if (!ScriptRuntime.isSymbol(var2) && !(var2 instanceof Scriptable)) {
         double var3 = ScriptRuntime.toNumber(var2);
         int var5 = (int)var3;
         if (var3 != var5) {
            return super.getOwnPropertyDescriptor(var1, var2);
         }

         Object var6 = this.arg(var5);
         if (var6 == NOT_FOUND) {
            return super.getOwnPropertyDescriptor(var1, var2);
         }

         if (this.sharedWithActivation(var5)) {
            var6 = this.getFromActivation(var5);
         }

         if (super.has(var5, this)) {
            ScriptableObject var8 = super.getOwnPropertyDescriptor(var1, var2);
            var8.put("value", var8, var6);
            return var8;
         }

         Scriptable var7 = this.getParentScope();
         if (var7 == null) {
            var7 = this;
         }

         return buildDataDescriptor(var7, var6, 0);
      } else {
         return super.getOwnPropertyDescriptor(var1, var2);
      }
   }

   @Override
   protected void defineOwnProperty(Context var1, Object var2, ScriptableObject var3, boolean var4) {
      super.defineOwnProperty(var1, var2, var3, var4);
      if (!ScriptRuntime.isSymbol(var2)) {
         double var5 = ScriptRuntime.toNumber(var2);
         int var7 = (int)var5;
         if (var5 == var7) {
            Object var8 = this.arg(var7);
            if (var8 != NOT_FOUND) {
               if (isAccessorDescriptor(var3)) {
                  this.removeArg(var7);
               } else {
                  Object var9 = getProperty(var3, "value");
                  if (var9 != NOT_FOUND) {
                     this.replaceArg(var7, var9);
                     if (isFalse(getProperty(var3, "writable"))) {
                        this.removeArg(var7);
                     }
                  }
               }
            }
         }
      }
   }

   void defineAttributesForStrictMode() {
      Context var1 = Context.getContext();
      if (var1.isStrictMode()) {
         this.setGetterOrSetter("caller", 0, new Arguments.ThrowTypeError("caller"), true);
         this.setGetterOrSetter("caller", 0, new Arguments.ThrowTypeError("caller"), false);
         this.setGetterOrSetter("callee", 0, new Arguments.ThrowTypeError("callee"), true);
         this.setGetterOrSetter("callee", 0, new Arguments.ThrowTypeError("callee"), false);
         this.setAttributes("caller", 6);
         this.setAttributes("callee", 6);
         this.callerObj = null;
         this.calleeObj = null;
      }
   }

   private static class ThrowTypeError extends BaseFunction {
      private static final long serialVersionUID = -744615873947395749L;
      private String propertyName;

      ThrowTypeError(String var1) {
         this.propertyName = var1;
         super.setInstanceIdAttributes(3, 7);
      }

      @Override
      public Object call(Context var1, Scriptable var2, Scriptable var3, Object[] var4) {
         throw ScriptRuntime.typeErrorById("msg.arguments.not.access.strict", this.propertyName);
      }
   }
}
