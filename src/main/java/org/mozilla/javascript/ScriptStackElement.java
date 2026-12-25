package org.mozilla.javascript;

import java.io.Serializable;

public final class ScriptStackElement implements Serializable {
   private static final long serialVersionUID = -6416688260860477449L;
   public final String fileName;
   public final String functionName;
   public final int lineNumber;

   public ScriptStackElement(String var1, String var2, int var3) {
      this.fileName = var1;
      this.functionName = var2;
      this.lineNumber = var3;
   }

   @Override
   public String toString() {
      StringBuilder var1 = new StringBuilder();
      this.renderMozillaStyle(var1);
      return var1.toString();
   }

   public void renderJavaStyle(StringBuilder var1) {
      var1.append("\tat ").append(this.fileName);
      if (this.lineNumber > -1) {
         var1.append(':').append(this.lineNumber);
      }

      if (this.functionName != null) {
         var1.append(" (").append(this.functionName).append(')');
      }
   }

   public void renderMozillaStyle(StringBuilder var1) {
      if (this.functionName != null) {
         var1.append(this.functionName).append("()");
      }

      var1.append('@').append(this.fileName);
      if (this.lineNumber > -1) {
         var1.append(':').append(this.lineNumber);
      }
   }

   public void renderV8Style(StringBuilder var1) {
      var1.append("    at ");
      if (this.functionName != null && !"anonymous".equals(this.functionName) && !"undefined".equals(this.functionName)) {
         var1.append(this.functionName).append(" (");
         this.appendV8Location(var1);
         var1.append(')');
      } else {
         this.appendV8Location(var1);
      }
   }

   private void appendV8Location(StringBuilder var1) {
      var1.append(this.fileName).append(':');
      var1.append(this.lineNumber > -1 ? this.lineNumber : 0).append(":0");
   }
}
