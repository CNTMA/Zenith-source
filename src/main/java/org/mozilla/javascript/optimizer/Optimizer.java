package org.mozilla.javascript.optimizer;

import org.mozilla.javascript.Node;
import org.mozilla.javascript.ObjArray;
import org.mozilla.javascript.ast.ScriptNode;

class Optimizer {
   static final int NoType = 0;
   static final int NumberType = 1;
   static final int AnyType = 3;
   private boolean inDirectCallFunction;
   OptFunctionNode theFunction;
   private boolean parameterUsedInNumberContext;

   void optimize(ScriptNode var1) {
      int var2 = var1.getFunctionCount();

      for (int var3 = 0; var3 != var2; var3++) {
         OptFunctionNode var4 = OptFunctionNode.get(var1, var3);
         this.optimizeFunction(var4);
      }
   }

   private void optimizeFunction(OptFunctionNode var1) {
      if (!var1.fnode.requiresActivation()) {
         this.inDirectCallFunction = var1.isTargetOfDirectCall();
         this.theFunction = var1;
         ObjArray var2 = new ObjArray();
         buildStatementList_r(var1.fnode, var2);
         Node[] var3 = new Node[var2.size()];
         var2.toArray(var3);
         Block.runFlowAnalyzes(var1, var3);
         if (!var1.fnode.requiresActivation()) {
            this.parameterUsedInNumberContext = false;

            for (Node var7 : var3) {
               this.rewriteForNumberVariables(var7, 1);
            }

            var1.setParameterNumberContext(this.parameterUsedInNumberContext);
         }
      }
   }

   private void markDCPNumberContext(Node var1) {
      if (this.inDirectCallFunction && var1.getType() == 55) {
         int var2 = this.theFunction.getVarIndex(var1);
         if (this.theFunction.isParameter(var2)) {
            this.parameterUsedInNumberContext = true;
         }
      }
   }

   private boolean convertParameter(Node var1) {
      if (this.inDirectCallFunction && var1.getType() == 55) {
         int var2 = this.theFunction.getVarIndex(var1);
         if (this.theFunction.isParameter(var2)) {
            var1.removeProp(8);
            return true;
         }
      }

      return false;
   }

   private int rewriteForNumberVariables(Node var1, int var2) {
      switch (var1.getType()) {
         case 9:
         case 10:
         case 11:
         case 18:
         case 19:
         case 22:
         case 23:
         case 24:
         case 25:
         case 75:
            Node var19 = var1.getFirstChild();
            Node var28 = var19.getNext();
            int var34 = this.rewriteForNumberVariables(var19, 1);
            int var39 = this.rewriteForNumberVariables(var28, 1);
            this.markDCPNumberContext(var19);
            this.markDCPNumberContext(var28);
            if (var34 == 1) {
               if (var39 == 1) {
                  var1.putIntProp(8, 0);
                  return 1;
               }

               if (!this.convertParameter(var28)) {
                  var1.removeChild(var28);
                  var1.addChildToBack(new Node(154, var28));
                  var1.putIntProp(8, 0);
               }

               return 1;
            } else {
               if (var39 == 1) {
                  if (!this.convertParameter(var19)) {
                     var1.removeChild(var19);
                     var1.addChildToFront(new Node(154, var19));
                     var1.putIntProp(8, 0);
                  }

                  return 1;
               }

               return 3;
            }
         case 14:
         case 15:
         case 16:
         case 17:
            Node var18 = var1.getFirstChild();
            Node var27 = var18.getNext();
            int var33 = this.rewriteForNumberVariables(var18, 1);
            int var38 = this.rewriteForNumberVariables(var27, 1);
            this.markDCPNumberContext(var18);
            this.markDCPNumberContext(var27);
            if (this.convertParameter(var18)) {
               if (this.convertParameter(var27)) {
                  return 0;
               }

               if (var38 == 1) {
                  var1.putIntProp(8, 2);
               }
            } else if (this.convertParameter(var27)) {
               if (var33 == 1) {
                  var1.putIntProp(8, 1);
               }
            } else if (var33 == 1) {
               if (var38 == 1) {
                  var1.putIntProp(8, 0);
               } else {
                  var1.putIntProp(8, 1);
               }
            } else if (var38 == 1) {
               var1.putIntProp(8, 2);
            }

            return 0;
         case 21:
            Node var17 = var1.getFirstChild();
            Node var26 = var17.getNext();
            int var32 = this.rewriteForNumberVariables(var17, 1);
            int var37 = this.rewriteForNumberVariables(var26, 1);
            if (this.convertParameter(var17)) {
               if (this.convertParameter(var26)) {
                  return 0;
               }

               if (var37 == 1) {
                  var1.putIntProp(8, 2);
               }
            } else if (this.convertParameter(var26)) {
               if (var32 == 1) {
                  var1.putIntProp(8, 1);
               }
            } else if (var32 == 1) {
               if (var37 == 1) {
                  var1.putIntProp(8, 0);
                  return 1;
               }

               var1.putIntProp(8, 1);
            } else if (var37 == 1) {
               var1.putIntProp(8, 2);
            }

            return 0;
         case 27:
         case 28:
         case 29:
            Node var16 = var1.getFirstChild();
            int var25 = this.rewriteForNumberVariables(var16, 1);
            if (var25 == 1 && !this.convertParameter(var16)) {
               var1.putIntProp(8, 0);
               this.markDCPNumberContext(var16);
               return 1;
            }

            return 0;
         case 36:
            Node var15 = var1.getFirstChild();
            Node var24 = var15.getNext();
            int var31 = this.rewriteForNumberVariables(var15, 1);
            if (var31 == 1 && !this.convertParameter(var15)) {
               var1.removeChild(var15);
               var1.addChildToFront(new Node(153, var15));
            }

            int var36 = this.rewriteForNumberVariables(var24, 1);
            if (var36 == 1 && !this.convertParameter(var24)) {
               var1.putIntProp(8, 2);
            }

            return 0;
         case 37:
         case 144:
            Node var14 = var1.getFirstChild();
            Node var23 = var14.getNext();
            Node var30 = var23.getNext();
            int var35 = this.rewriteForNumberVariables(var14, 1);
            if (var35 == 1 && !this.convertParameter(var14)) {
               var1.removeChild(var14);
               var1.addChildToFront(new Node(153, var14));
            }

            int var7 = this.rewriteForNumberVariables(var23, 1);
            if (var7 == 1 && !this.convertParameter(var23)) {
               var1.putIntProp(8, 1);
            }

            int var8 = this.rewriteForNumberVariables(var30, 1);
            if (var8 == 1 && !this.convertParameter(var30)) {
               var1.removeChild(var30);
               var1.addChildToBack(new Node(153, var30));
            }

            return 0;
         case 38:
            Node var12 = var1.getFirstChild();
            this.rewriteAsObjectChildren(var12, var12.getFirstChild());
            var12 = var12.getNext();
            OptFunctionNode var22 = (OptFunctionNode)var1.getProp(9);
            if (var22 != null) {
               for (; var12 != null; var12 = var12.getNext()) {
                  int var29 = this.rewriteForNumberVariables(var12, 1);
                  if (var29 == 1) {
                     this.markDCPNumberContext(var12);
                  }
               }
            } else {
               this.rewriteAsObjectChildren(var1, var12);
            }

            return 0;
         case 40:
            var1.putIntProp(8, 0);
            return 1;
         case 55:
            int var11 = this.theFunction.getVarIndex(var1);
            if (this.inDirectCallFunction && this.theFunction.isParameter(var11) && var2 == 1) {
               var1.putIntProp(8, 0);
               return 1;
            } else {
               if (this.theFunction.isNumberVar(var11)) {
                  var1.putIntProp(8, 0);
                  return 1;
               }

               return 0;
            }
         case 56:
         case 160:
            Node var10 = var1.getFirstChild();
            Node var21 = var10.getNext();
            int var5 = this.rewriteForNumberVariables(var21, 1);
            int var6 = this.theFunction.getVarIndex(var1);
            if (this.inDirectCallFunction && this.theFunction.isParameter(var6)) {
               if (var5 == 1) {
                  if (!this.convertParameter(var21)) {
                     var1.putIntProp(8, 0);
                     return 1;
                  }

                  this.markDCPNumberContext(var21);
                  return 0;
               }

               return var5;
            } else {
               if (this.theFunction.isNumberVar(var6)) {
                  if (var5 != 1) {
                     var1.removeChild(var21);
                     var1.addChildToBack(new Node(154, var21));
                  }

                  var1.putIntProp(8, 0);
                  this.markDCPNumberContext(var21);
                  return 1;
               }

               if (var5 == 1 && !this.convertParameter(var21)) {
                  var1.removeChild(var21);
                  var1.addChildToBack(new Node(153, var21));
               }

               return 0;
            }
         case 110:
         case 111:
            Node var9 = var1.getFirstChild();
            int var20 = this.rewriteForNumberVariables(var9, 1);
            if (var9.getType() == 55) {
               if (var20 == 1 && !this.convertParameter(var9)) {
                  var1.putIntProp(8, 0);
                  this.markDCPNumberContext(var9);
                  return 1;
               }

               return 0;
            } else {
               if (var9.getType() != 36 && var9.getType() != 33) {
                  return 0;
               }

               return var20;
            }
         case 137:
            Node var3 = var1.getFirstChild();
            int var4 = this.rewriteForNumberVariables(var3, 1);
            if (var4 == 1) {
               var1.putIntProp(8, 0);
            }

            return 0;
         default:
            this.rewriteAsObjectChildren(var1, var1.getFirstChild());
            return 0;
      }
   }

   private void rewriteAsObjectChildren(Node var1, Node var2) {
      while (var2 != null) {
         Node var3 = var2.getNext();
         int var4 = this.rewriteForNumberVariables(var2, 0);
         if (var4 == 1 && !this.convertParameter(var2)) {
            var1.removeChild(var2);
            Node var5 = new Node(153, var2);
            if (var3 == null) {
               var1.addChildToBack(var5);
            } else {
               var1.addChildBefore(var5, var3);
            }
         }

         var2 = var3;
      }
   }

   private static void buildStatementList_r(Node var0, ObjArray var1) {
      int var2 = var0.getType();
      if (var2 != 133 && var2 != 145 && var2 != 136 && var2 != 113) {
         var1.add(var0);
      } else {
         for (Node var3 = var0.getFirstChild(); var3 != null; var3 = var3.getNext()) {
            buildStatementList_r(var3, var1);
         }
      }
   }
}
