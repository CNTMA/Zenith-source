package org.mozilla.javascript;

public class EcmaError extends RhinoException {
   private static final long serialVersionUID = -6261226256957286699L;
   private String errorName;
   private String errorMessage;

   EcmaError(String var1, String var2, String var3, int var4, String var5, int var6) {
      this.recordErrorOrigin(var3, var4, var5, var6);
      this.errorName = var1;
      this.errorMessage = var2;
   }

   @Deprecated
   public EcmaError(Scriptable var1, String var2, int var3, int var4, String var5) {
      this("InternalError", ScriptRuntime.toString(var1), var2, var3, var5, var4);
   }

   @Override
   public String details() {
      return this.errorName + ": " + this.errorMessage;
   }

   public String getName() {
      return this.errorName;
   }

   public String getErrorMessage() {
      return this.errorMessage;
   }

   @Deprecated
   public String getSourceName() {
      return this.sourceName();
   }

   @Deprecated
   public int getLineNumber() {
      return this.lineNumber();
   }

   @Deprecated
   public int getColumnNumber() {
      return this.columnNumber();
   }

   @Deprecated
   public String getLineSource() {
      return this.lineSource();
   }

   @Deprecated
   public Scriptable getErrorObject() {
      return null;
   }
}
