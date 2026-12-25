package org.mozilla.javascript.ast;

import java.util.ArrayList;
import java.util.List;
import org.mozilla.javascript.EvaluatorException;

public class ErrorCollector implements IdeErrorReporter {
   private List<ParseProblem> errors = new ArrayList<>();

   @Override
   public void warning(String var1, String var2, int var3, String var4, int var5) {
      throw new UnsupportedOperationException();
   }

   @Override
   public void warning(String var1, String var2, int var3, int var4) {
      this.errors.add(new ParseProblem(ParseProblem.Type.Warning, var1, var2, var3, var4));
   }

   @Override
   public void error(String var1, String var2, int var3, String var4, int var5) {
      throw new UnsupportedOperationException();
   }

   @Override
   public void error(String var1, String var2, int var3, int var4) {
      this.errors.add(new ParseProblem(ParseProblem.Type.Error, var1, var2, var3, var4));
   }

   @Override
   public EvaluatorException runtimeError(String var1, String var2, int var3, String var4, int var5) {
      throw new UnsupportedOperationException();
   }

   public List<ParseProblem> getErrors() {
      return this.errors;
   }

   @Override
   public String toString() {
      StringBuilder var1 = new StringBuilder(this.errors.size() * 100);

      for (ParseProblem var3 : this.errors) {
         var1.append(var3.toString()).append("\n");
      }

      return var1.toString();
   }
}
