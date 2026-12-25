package org.mozilla.javascript;

public class EvaluatorException extends RhinoException {
   private static final long serialVersionUID = -8743165779676009808L;

   public EvaluatorException(String var1) {
      super(var1);
   }

   public EvaluatorException(String var1, String var2, int var3) {
      this(var1, var2, var3, null, 0);
   }

   public EvaluatorException(String var1, String var2, int var3, String var4, int var5) {
      super(var1);
      this.recordErrorOrigin(var2, var3, var4, var5);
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
}
