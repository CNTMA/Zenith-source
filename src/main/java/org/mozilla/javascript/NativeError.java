package org.mozilla.javascript;

import java.io.Serializable;

final class NativeError extends IdScriptableObject {
   private static final long serialVersionUID = -5338413581437645187L;
   private static final Object ERROR_TAG = "Error";
   private static final String STACK_TAG = "stack";
   public static final int DEFAULT_STACK_LIMIT = -1;
   private static final String STACK_HIDE_KEY = "_stackHide";
   private RhinoException stackProvider;
   private Object stack;
   private static final int Id_constructor = 1;
   private static final int Id_toString = 2;
   private static final int Id_toSource = 3;
   private static final int ConstructorId_captureStackTrace = -1;
   private static final int MAX_PROTOTYPE_ID = 3;

   static void init(Scriptable var0, boolean var1) {
      NativeError var2 = new NativeError();
      ScriptableObject.putProperty(var2, "name", "Error");
      ScriptableObject.putProperty(var2, "message", "");
      ScriptableObject.putProperty(var2, "fileName", "");
      ScriptableObject.putProperty(var2, "lineNumber", 0);
      var2.setAttributes("name", 2);
      var2.setAttributes("message", 2);
      var2.exportAsJSClass(3, var0, var1);
      NativeCallSite.init(var2, var1);
   }

   static NativeError make(Context var0, Scriptable var1, IdFunctionObject var2, Object[] var3) {
      var var4 = (Scriptable & Scriptable)var2.get("prototype", var2);
      NativeError var5 = new NativeError();
      var5.setPrototype(var4);
      var5.setParentScope(var1);
      int var6 = var3.length;
      if (var6 >= 1) {
         if (!Undefined.isUndefined(var3[0])) {
            ScriptableObject.putProperty(var5, "message", ScriptRuntime.toString(var3[0]));
            var5.setAttributes("message", 2);
         }

         if (var6 >= 2) {
            ScriptableObject.putProperty(var5, "fileName", var3[1]);
            if (var6 >= 3) {
               int var7 = ScriptRuntime.toInt32(var3[2]);
               ScriptableObject.putProperty(var5, "lineNumber", var7);
            }
         }
      }

      return var5;
   }

   @Override
   protected void fillConstructorProperties(IdFunctionObject var1) {
      this.addIdFunctionProperty(var1, ERROR_TAG, -1, "captureStackTrace", 2);
      this.stackProvider = new EvaluatorException("");
      NativeError.ProtoProps var2 = new NativeError.ProtoProps();
      this.associateValue("_ErrorPrototypeProps", var2);
      var1.defineProperty("stackTraceLimit", var2::getStackTraceLimit, var2::setStackTraceLimit, 0);
      var1.defineProperty("prepareStackTrace", var2::getPrepareStackTrace, var2::setPrepareStackTrace, 0);
      super.fillConstructorProperties(var1);
   }

   @Override
   public String getClassName() {
      return "Error";
   }

   @Override
   public String toString() {
      Object var1 = js_toString(this);
      return var1 instanceof String ? (String)var1 : super.toString();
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
         default:
            throw new IllegalArgumentException(String.valueOf(var1));
      }

      this.initPrototypeMethod(ERROR_TAG, var1, var2, var3);
   }

   @Override
   public Object execIdCall(IdFunctionObject var1, Context var2, Scriptable var3, Scriptable var4, Object[] var5) {
      if (!var1.hasTag(ERROR_TAG)) {
         return super.execIdCall(var1, var2, var3, var4, var5);
      }

      int var6 = var1.methodId();
      switch (var6) {
         case -1:
            js_captureStackTrace(var2, var3, var4, var5);
            return Undefined.instance;
         case 0:
         default:
            throw new IllegalArgumentException(String.valueOf(var6));
         case 1:
            NativeError var7 = make(var2, var3, var1, var5);
            var7.setStackProvider(new EvaluatorException(""));
            return var7;
         case 2:
            return js_toString(var4);
         case 3:
            return js_toSource(var2, var3, var4);
      }
   }

   public void setStackProvider(RhinoException var1) {
      if (this.stackProvider == null) {
         this.defineProperty("stack", this::getStackDelegated, this::setStackDelegated, 2);
      }

      this.stackProvider = var1;
   }

   public Object getStackDelegated() {
      if (this.stack != null) {
         return this.stack;
      }

      if (this.stackProvider == null) {
         return NOT_FOUND;
      }

      int var1 = -1;
      Function var2 = null;
      NativeError var3 = (NativeError)this.getPrototype();
      NativeError.ProtoProps var4 = (NativeError.ProtoProps)var3.getAssociatedValue("_ErrorPrototypeProps");
      if (var4 != null) {
         var1 = var4.stackTraceLimit;
         var2 = var4.prepareStackTrace;
      }

      String var5 = (String)this.getAssociatedValue("_stackHide");
      ScriptStackElement[] var6 = this.stackProvider.getScriptStack(var1, var5);
      Object var7;
      if (var2 == null) {
         var7 = RhinoException.formatStackTrace(var6, this.stackProvider.details());
      } else {
         var7 = this.callPrepareStack(var2, var6);
      }

      this.stack = var7;
      return var7;
   }

   public void setStackDelegated(Object var1) {
      this.stackProvider = null;
      this.stack = var1;
   }

   private Object callPrepareStack(Function var1, ScriptStackElement[] var2) {
      Context var3 = Context.getCurrentContext();
      Object[] var4 = new Object[var2.length];

      for (int var5 = 0; var5 < var2.length; var5++) {
         NativeCallSite var6 = (NativeCallSite)var3.newObject(this, "CallSite");
         var6.setElement(var2[var5]);
         var4[var5] = var6;
      }

      Scriptable var7 = var3.newArray(this, var4);
      return var1.call(var3, var1, this, new Object[]{this, var7});
   }

   private static Object js_toString(Scriptable var0) {
      Object var1 = ScriptableObject.getProperty(var0, "name");
      String var2;
      if (var1 != NOT_FOUND && !Undefined.isUndefined(var1)) {
         var2 = ScriptRuntime.toString(var1);
      } else {
         var2 = "Error";
      }

      Object var3 = ScriptableObject.getProperty(var0, "message");
      String var4;
      if (var3 != NOT_FOUND && !Undefined.isUndefined(var3)) {
         var4 = ScriptRuntime.toString(var3);
      } else {
         var4 = "";
      }

      if (var2.isEmpty()) {
         return var4;
      } else {
         return var4.isEmpty() ? var2 : var2 + ": " + var4;
      }
   }

   private static String js_toSource(Context var0, Scriptable var1, Scriptable var2) {
      Object var3 = ScriptableObject.getProperty(var2, "name");
      Object var4 = ScriptableObject.getProperty(var2, "message");
      Object var5 = ScriptableObject.getProperty(var2, "fileName");
      Object var6 = ScriptableObject.getProperty(var2, "lineNumber");
      StringBuilder var7 = new StringBuilder();
      var7.append("(new ");
      if (var3 == NOT_FOUND) {
         var3 = Undefined.instance;
      }

      var7.append(ScriptRuntime.toString(var3));
      var7.append("(");
      if (var4 != NOT_FOUND || var5 != NOT_FOUND || var6 != NOT_FOUND) {
         if (var4 == NOT_FOUND) {
            var4 = "";
         }

         var7.append(ScriptRuntime.uneval(var0, var1, var4));
         if (var5 != NOT_FOUND || var6 != NOT_FOUND) {
            var7.append(", ");
            if (var5 == NOT_FOUND) {
               var5 = "";
            }

            var7.append(ScriptRuntime.uneval(var0, var1, var5));
            if (var6 != NOT_FOUND) {
               int var8 = ScriptRuntime.toInt32(var6);
               if (var8 != 0) {
                  var7.append(", ");
                  var7.append(ScriptRuntime.toString(var8));
               }
            }
         }
      }

      var7.append("))");
      return var7.toString();
   }

   private static void js_captureStackTrace(Context var0, Scriptable var1, Scriptable var2, Object[] var3) {
      ScriptableObject var4 = (ScriptableObject)ScriptRuntime.toObject(var0, var1, var3[0]);
      Function var5 = null;
      if (var3.length > 1) {
         var5 = (Function)ScriptRuntime.toObjectOrNull(var0, var3[1], var1);
      }

      NativeError var6 = (NativeError)var0.newObject(var2, "Error");
      var6.setStackProvider(new EvaluatorException("[object Object]"));
      if (var5 != null) {
         Object var7 = var5.get("name", var5);
         if (var7 != null && !Undefined.isUndefined(var7)) {
            var6.associateValue("_stackHide", Context.toString(var7));
         }
      }

      var4.defineProperty("stack", var6.get("stack"), 2);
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
         default:
            var2 = 0;
      }

      return var2;
   }

   private static final class ProtoProps implements Serializable {
      static final String KEY = "_ErrorPrototypeProps";
      private static final long serialVersionUID = 1907180507775337939L;
      int stackTraceLimit = -1;
      Function prepareStackTrace;

      private ProtoProps() {
      }

      public Object getStackTraceLimit() {
         return this.stackTraceLimit >= 0 ? this.stackTraceLimit : Double.POSITIVE_INFINITY;
      }

      public void setStackTraceLimit(Object var1) {
         double var2 = Context.toNumber(var1);
         if (!Double.isNaN(var2) && !Double.isInfinite(var2)) {
            this.stackTraceLimit = (int)var2;
         } else {
            this.stackTraceLimit = -1;
         }
      }

      public Object getPrepareStackTrace() {
         return this.prepareStackTrace == null ? Undefined.instance : this.prepareStackTrace;
      }

      public void setPrepareStackTrace(Object var1) {
         if (var1 == null || Undefined.isUndefined(var1)) {
            this.prepareStackTrace = null;
         } else if (var1 instanceof Function) {
            this.prepareStackTrace = (Function)var1;
         }
      }
   }
}
