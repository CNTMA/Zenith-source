package org.apache.bcel.verifier.exc;

import java.io.PrintWriter;
import java.io.StringWriter;

public final class Utility {
   public static String getStackTrace(Throwable var0) {
      StringWriter var1 = new StringWriter();
      PrintWriter var2 = new PrintWriter(var1);
      var0.printStackTrace(var2);
      return var1.toString();
   }

   private Utility() {
   }
}
