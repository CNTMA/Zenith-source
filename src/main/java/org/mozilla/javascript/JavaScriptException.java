package org.mozilla.javascript;

public class JavaScriptException extends RhinoException {
   private static final long serialVersionUID = -7666130513694669293L;
   private Object value;
   private String details;

   @Deprecated
   public JavaScriptException(Object var1) {
      this(var1, "", 0);
   }

   public JavaScriptException(Object var1, String var2, int var3) {
      this.recordErrorOrigin(var2, var3, null, 0);
      this.value = var1;
      Object var4 = var1;
      if (var1 instanceof NativeError) {
         NativeError var5 = (NativeError)var1;
         var4 = var5.get("javaException", var5);
         if (Context.getContext().hasFeature(10)) {
            if (!var5.has("fileName", var5)) {
               var5.put("fileName", var5, var2);
            }

            if (!var5.has("lineNumber", var5)) {
               var5.put("lineNumber", var5, var3);
            }

            var5.setStackProvider(this);
         }
      }

      if (var4 instanceof Wrapper) {
         var4 = ((Wrapper)var4).unwrap();
      }

      if (var4 instanceof Throwable) {
         this.initCause((Throwable)var4);
      }

      this.details = this.getDetails();
   }

   @Override
   public String details() {
      return this.details;
   }

   public String getDetails() {
      if (this.value == null) {
         return "null";
      }

      if (this.value instanceof NativeError) {
         return this.value.toString();
      }

      try {
         return ScriptRuntime.toString(this.value);
      } catch (RuntimeException var2) {
         return this.value instanceof Scriptable ? ScriptRuntime.defaultObjectToString((Scriptable)this.value) : this.value.toString();
      }
   }

   public Object getValue() {
      return this.value;
   }

   @Deprecated
   public String getSourceName() {
      return this.sourceName();
   }

   @Deprecated
   public int getLineNumber() {
      return this.lineNumber();
   }
}
