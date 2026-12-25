package org.mozilla.javascript.optimizer;

import java.util.Map;
import org.mozilla.javascript.Kit;
import org.mozilla.javascript.Node;
import org.mozilla.javascript.NodeTransformer;
import org.mozilla.javascript.ObjArray;
import org.mozilla.javascript.ast.ScriptNode;

class OptTransformer extends NodeTransformer {
   private Map<String, OptFunctionNode> possibleDirectCalls;
   private ObjArray directCallTargets;

   OptTransformer(Map<String, OptFunctionNode> var1, ObjArray var2) {
      this.possibleDirectCalls = var1;
      this.directCallTargets = var2;
   }

   @Override
   protected void visitNew(Node var1, ScriptNode var2) {
      this.detectDirectCall(var1, var2);
      super.visitNew(var1, var2);
   }

   @Override
   protected void visitCall(Node var1, ScriptNode var2) {
      this.detectDirectCall(var1, var2);
      super.visitCall(var1, var2);
   }

   private void detectDirectCall(Node var1, ScriptNode var2) {
      if (var2.getType() == 113) {
         Node var3 = var1.getFirstChild();
         int var4 = 0;
         if (var3 != null) {
            for (Node var5 = var3.getNext(); var5 != null; var4++) {
               var5 = var5.getNext();
            }
         }

         if (var4 == 0) {
            OptFunctionNode.get(var2).itsContainsCalls0 = true;
         }

         if (this.possibleDirectCalls != null) {
            String var8 = null;
            if (var3.getType() == 39) {
               var8 = var3.getString();
            } else if (var3.getType() == 33) {
               var8 = var3.getFirstChild().getNext().getString();
            } else if (var3.getType() == 34) {
               throw Kit.codeBug();
            }

            if (var8 != null) {
               OptFunctionNode var6 = this.possibleDirectCalls.get(var8);
               if (var6 != null && var4 == var6.fnode.getParamCount() && !var6.fnode.requiresActivation() && var4 <= 32) {
                  var1.putProp(9, var6);
                  if (!var6.isTargetOfDirectCall()) {
                     int var7 = this.directCallTargets.size();
                     this.directCallTargets.add(var6);
                     var6.setDirectTargetIndex(var7);
                  }
               }
            }
         }
      }
   }
}
