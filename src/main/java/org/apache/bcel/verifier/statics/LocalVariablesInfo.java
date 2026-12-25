package org.apache.bcel.verifier.statics;

import java.util.Arrays;
import org.apache.bcel.generic.Type;
import org.apache.bcel.verifier.exc.AssertionViolatedException;
import org.apache.bcel.verifier.exc.LocalVariableInfoInconsistentException;

public class LocalVariablesInfo {
   private final LocalVariableInfo[] localVariableInfos;

   LocalVariablesInfo(int var1) {
      this.localVariableInfos = new LocalVariableInfo[var1];
      Arrays.setAll(this.localVariableInfos, var0 -> new LocalVariableInfo());
   }

   public void add(int var1, String var2, int var3, int var4, Type var5) throws LocalVariableInfoInconsistentException {
      if (var1 >= 0 && var1 < this.localVariableInfos.length) {
         this.localVariableInfos[var1].add(var2, var3, var4, var5);
         if (var5 == Type.LONG) {
            this.localVariableInfos[var1 + 1].add(var2, var3, var4, LONG_Upper.theInstance());
         }

         if (var5 == Type.DOUBLE) {
            this.localVariableInfos[var1 + 1].add(var2, var3, var4, DOUBLE_Upper.theInstance());
         }
      } else {
         throw new AssertionViolatedException("Slot number for local variable information out of range.");
      }
   }

   public LocalVariableInfo getLocalVariableInfo(int var1) {
      if (var1 >= 0 && var1 < this.localVariableInfos.length) {
         return this.localVariableInfos[var1];
      } else {
         throw new AssertionViolatedException("Slot number for local variable information out of range.");
      }
   }
}
