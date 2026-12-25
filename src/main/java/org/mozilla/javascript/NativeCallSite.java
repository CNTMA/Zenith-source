package org.mozilla.javascript;

public class NativeCallSite extends IdScriptableObject {
   private static final long serialVersionUID = 2688372752566593594L;
   private static final String CALLSITE_TAG = "CallSite";
   private ScriptStackElement element;
   private static final int Id_constructor = 1;
   private static final int Id_getThis = 2;
   private static final int Id_getTypeName = 3;
   private static final int Id_getFunction = 4;
   private static final int Id_getFunctionName = 5;
   private static final int Id_getMethodName = 6;
   private static final int Id_getFileName = 7;
   private static final int Id_getLineNumber = 8;
   private static final int Id_getColumnNumber = 9;
   private static final int Id_getEvalOrigin = 10;
   private static final int Id_isToplevel = 11;
   private static final int Id_isEval = 12;
   private static final int Id_isNative = 13;
   private static final int Id_isConstructor = 14;
   private static final int Id_toString = 15;
   private static final int MAX_PROTOTYPE_ID = 15;

   static void init(Scriptable var0, boolean var1) {
      NativeCallSite var2 = new NativeCallSite();
      var2.exportAsJSClass(15, var0, var1);
   }

   static NativeCallSite make(Scriptable var0, Scriptable var1) {
      NativeCallSite var2 = new NativeCallSite();
      var var3 = (Scriptable & Scriptable)var1.get("prototype", var1);
      var2.setParentScope(var0);
      var2.setPrototype(var3);
      return var2;
   }

   private NativeCallSite() {
   }

   void setElement(ScriptStackElement var1) {
      this.element = var1;
   }

   @Override
   public String getClassName() {
      return "CallSite";
   }

   @Override
   protected void initPrototypeId(int var1) {
      String var2;
      byte var3;
      switch (var1) {
         case 1:
            var3 = 0;
            var2 = "constructor";
            break;
         case 2:
            var3 = 0;
            var2 = "getThis";
            break;
         case 3:
            var3 = 0;
            var2 = "getTypeName";
            break;
         case 4:
            var3 = 0;
            var2 = "getFunction";
            break;
         case 5:
            var3 = 0;
            var2 = "getFunctionName";
            break;
         case 6:
            var3 = 0;
            var2 = "getMethodName";
            break;
         case 7:
            var3 = 0;
            var2 = "getFileName";
            break;
         case 8:
            var3 = 0;
            var2 = "getLineNumber";
            break;
         case 9:
            var3 = 0;
            var2 = "getColumnNumber";
            break;
         case 10:
            var3 = 0;
            var2 = "getEvalOrigin";
            break;
         case 11:
            var3 = 0;
            var2 = "isToplevel";
            break;
         case 12:
            var3 = 0;
            var2 = "isEval";
            break;
         case 13:
            var3 = 0;
            var2 = "isNative";
            break;
         case 14:
            var3 = 0;
            var2 = "isConstructor";
            break;
         case 15:
            var3 = 0;
            var2 = "toString";
            break;
         default:
            throw new IllegalArgumentException(String.valueOf(var1));
      }

      this.initPrototypeMethod("CallSite", var1, var2, var3);
   }

   @Override
   public Object execIdCall(IdFunctionObject var1, Context var2, Scriptable var3, Scriptable var4, Object[] var5) {
      if (!var1.hasTag("CallSite")) {
         return super.execIdCall(var1, var2, var3, var4, var5);
      }

      int var6 = var1.methodId();
      switch (var6) {
         case 1:
            return make(var3, var1);
         case 2:
         case 3:
         case 4:
         case 9:
            return Undefined.instance;
         case 5:
            return getFunctionName(var4);
         case 6:
            return null;
         case 7:
            return getFileName(var4);
         case 8:
            return getLineNumber(var4);
         case 10:
         case 11:
         case 12:
         case 13:
         case 14:
            return Boolean.FALSE;
         case 15:
            return js_toString(var4);
         default:
            throw new IllegalArgumentException(String.valueOf(var6));
      }
   }

   @Override
   public String toString() {
      return this.element == null ? "" : this.element.toString();
   }

   private static Object js_toString(Scriptable var0) {
      while (var0 != null && !(var0 instanceof NativeCallSite)) {
         var0 = var0.getPrototype();
      }

      if (var0 == null) {
         return NOT_FOUND;
      }

      NativeCallSite var1 = (NativeCallSite)var0;
      StringBuilder var2 = new StringBuilder();
      var1.element.renderJavaStyle(var2);
      return var2.toString();
   }

   private static Object getFunctionName(Scriptable var0) {
      while (var0 != null && !(var0 instanceof NativeCallSite)) {
         var0 = var0.getPrototype();
      }

      if (var0 == null) {
         return NOT_FOUND;
      }

      NativeCallSite var1 = (NativeCallSite)var0;
      return var1.element == null ? null : var1.element.functionName;
   }

   private static Object getFileName(Scriptable var0) {
      while (var0 != null && !(var0 instanceof NativeCallSite)) {
         var0 = var0.getPrototype();
      }

      if (var0 == null) {
         return NOT_FOUND;
      }

      NativeCallSite var1 = (NativeCallSite)var0;
      return var1.element == null ? null : var1.element.fileName;
   }

   private static Object getLineNumber(Scriptable var0) {
      while (var0 != null && !(var0 instanceof NativeCallSite)) {
         var0 = var0.getPrototype();
      }

      if (var0 == null) {
         return NOT_FOUND;
      }

      NativeCallSite var1 = (NativeCallSite)var0;
      return var1.element != null && var1.element.lineNumber >= 0 ? var1.element.lineNumber : Undefined.instance;
   }

   @Override
   protected int findPrototypeId(String var1) {
      byte var2;
      switch (var1) {
         case "constructor":
            var2 = 1;
            break;
         case "getThis":
            var2 = 2;
            break;
         case "getTypeName":
            var2 = 3;
            break;
         case "getFunction":
            var2 = 4;
            break;
         case "getFunctionName":
            var2 = 5;
            break;
         case "getMethodName":
            var2 = 6;
            break;
         case "getFileName":
            var2 = 7;
            break;
         case "getLineNumber":
            var2 = 8;
            break;
         case "getColumnNumber":
            var2 = 9;
            break;
         case "getEvalOrigin":
            var2 = 10;
            break;
         case "isToplevel":
            var2 = 11;
            break;
         case "isEval":
            var2 = 12;
            break;
         case "isNative":
            var2 = 13;
            break;
         case "isConstructor":
            var2 = 14;
            break;
         case "toString":
            var2 = 15;
            break;
         default:
            var2 = 0;
      }

      return var2;
   }
}
