package org.mozilla.javascript.optimizer;

import org.mozilla.javascript.Kit;
import org.mozilla.javascript.Node;
import org.mozilla.javascript.ast.FunctionNode;
import org.mozilla.javascript.ast.ScriptNode;

public final class OptFunctionNode {
   public final FunctionNode fnode;
   private boolean[] numberVarFlags;
   private int directTargetIndex = -1;
   private boolean itsParameterNumberContext;
   boolean itsContainsCalls0;
   boolean itsContainsCalls1;

   OptFunctionNode(FunctionNode var1) {
      this.fnode = var1;
      var1.setCompilerData(this);
   }

   public static OptFunctionNode get(ScriptNode var0, int var1) {
      FunctionNode var2 = var0.getFunctionNode(var1);
      return (OptFunctionNode)var2.getCompilerData();
   }

   public static OptFunctionNode get(ScriptNode var0) {
      return (OptFunctionNode)var0.getCompilerData();
   }

   public boolean isTargetOfDirectCall() {
      return this.directTargetIndex >= 0;
   }

   public int getDirectTargetIndex() {
      return this.directTargetIndex;
   }

   void setDirectTargetIndex(int var1) {
      if (var1 < 0 || this.directTargetIndex >= 0) {
         Kit.codeBug();
      }

      this.directTargetIndex = var1;
   }

   void setParameterNumberContext(boolean var1) {
      this.itsParameterNumberContext = var1;
   }

   public boolean getParameterNumberContext() {
      return this.itsParameterNumberContext;
   }

   public int getVarCount() {
      return this.fnode.getParamAndVarCount();
   }

   public boolean isParameter(int var1) {
      return var1 < this.fnode.getParamCount();
   }

   public boolean isNumberVar(int var1) {
      var1 -= this.fnode.getParamCount();
      return var1 >= 0 && this.numberVarFlags != null ? this.numberVarFlags[var1] : false;
   }

   void setIsNumberVar(int var1) {
      var1 -= this.fnode.getParamCount();
      if (var1 < 0) {
         Kit.codeBug();
      }

      if (this.numberVarFlags == null) {
         int var2 = this.fnode.getParamAndVarCount() - this.fnode.getParamCount();
         this.numberVarFlags = new boolean[var2];
      }

      this.numberVarFlags[var1] = true;
   }

   public int getVarIndex(Node var1) {
      int var2 = var1.getIntProp(7, -1);
      if (var2 == -1) {
         int var4 = var1.getType();
         Node var3;
         if (var4 == 55) {
            var3 = var1;
         } else {
            if (var4 != 56 && var4 != 160) {
               throw Kit.codeBug();
            }

            var3 = var1.getFirstChild();
         }

         var2 = this.fnode.getIndexForNameNode(var3);
         if (var2 < 0) {
            throw Kit.codeBug();
         }

         var1.putIntProp(7, var2);
      }

      return var2;
   }
}
