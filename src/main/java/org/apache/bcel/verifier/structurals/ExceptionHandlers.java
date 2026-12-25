package org.apache.bcel.verifier.structurals;

import java.util.HashMap;
import java.util.HashSet;
import java.util.Map;
import java.util.Set;
import org.apache.bcel.generic.CodeExceptionGen;
import org.apache.bcel.generic.InstructionHandle;
import org.apache.bcel.generic.MethodGen;

public class ExceptionHandlers {
   private static final ExceptionHandler[] EMPTY_ARRAY = new ExceptionHandler[0];
   private final Map<InstructionHandle, Set<ExceptionHandler>> exceptionHandlers = new HashMap<>();

   public ExceptionHandlers(MethodGen var1) {
      CodeExceptionGen[] var2 = var1.getExceptionHandlers();

      for (CodeExceptionGen var6 : var2) {
         ExceptionHandler var7 = new ExceptionHandler(var6.getCatchType(), var6.getHandlerPC());

         for (InstructionHandle var8 = var6.getStartPC(); var8 != var6.getEndPC().getNext(); var8 = var8.getNext()) {
            this.exceptionHandlers.computeIfAbsent(var8, var0 -> new HashSet<>()).add(var7);
            this.exceptionHandlers.computeIfAbsent(var8, var0 -> new HashSet<>()).add(var7);
         }
      }
   }

   public ExceptionHandler[] getExceptionHandlers(InstructionHandle var1) {
      Set var2 = this.exceptionHandlers.get(var1);
      return var2 == null ? EMPTY_ARRAY : var2.toArray(ExceptionHandler.EMPTY_ARRAY);
   }
}
