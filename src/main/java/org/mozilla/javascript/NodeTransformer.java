package org.mozilla.javascript;

import java.util.ArrayList;
import java.util.List;
import org.mozilla.javascript.ast.FunctionNode;
import org.mozilla.javascript.ast.Jump;
import org.mozilla.javascript.ast.Scope;
import org.mozilla.javascript.ast.ScriptNode;

public class NodeTransformer {
   private ObjArray loops;
   private ObjArray loopEnds;
   private boolean hasFinally;

   public final void transform(ScriptNode var1, CompilerEnvirons var2) {
      this.transform(var1, false, var2);
   }

   public final void transform(ScriptNode var1, boolean var2, CompilerEnvirons var3) {
      boolean var4 = var2;
      if (var3.getLanguageVersion() >= 200 && var1.isInStrictMode()) {
         var4 = true;
      }

      this.transformCompilationUnit(var1, var4);

      for (int var5 = 0; var5 != var1.getFunctionCount(); var5++) {
         FunctionNode var6 = var1.getFunctionNode(var5);
         this.transform(var6, var4, var3);
      }
   }

   private void transformCompilationUnit(ScriptNode var1, boolean var2) {
      this.loops = new ObjArray();
      this.loopEnds = new ObjArray();
      this.hasFinally = false;
      boolean var3 = var1.getType() != 113 || ((FunctionNode)var1).requiresActivation();
      var1.flattenSymbolTable(!var3);
      this.transformCompilationUnit_r(var1, var1, var1, var3, var2);
   }

   private void transformCompilationUnit_r(ScriptNode var1, Node var2, Scope var3, boolean var4, boolean var5) {
      Node var6 = null;

      while (true) {
         Node var7 = null;
         if (var6 == null) {
            var6 = var2.getFirstChild();
         } else {
            var7 = var6;
            var6 = var6.getNext();
         }

         if (var6 == null) {
            return;
         }

         int var8 = var6.getType();
         if (var4 && (var8 == 133 || var8 == 136 || var8 == 161) && var6 instanceof Scope) {
            Scope var9 = (Scope)var6;
            if (var9.getSymbolTable() != null) {
               Node var10 = new Node(var8 == 161 ? 162 : 157);
               Node var11 = new Node(157);
               var10.addChildToBack(var11);

               for (String var13 : var9.getSymbolTable().keySet()) {
                  var11.addChildToBack(Node.newString(39, var13));
               }

               var9.setSymbolTable(null);
               Node var39 = var6;
               var6 = replaceCurrent(var2, var7, var6, var10);
               var8 = var6.getType();
               var10.addChildToBack(var39);
            }
         }

         label266:
         switch (var8) {
            case 3:
            case 135:
               if (!this.loopEnds.isEmpty() && this.loopEnds.peek() == var6) {
                  this.loopEnds.pop();
                  this.loops.pop();
               }
               break;
            case 4:
               boolean var24 = var1.getType() == 113 && ((FunctionNode)var1).isGenerator();
               if (var24) {
                  var6.putIntProp(20, 1);
               }

               if (this.hasFinally) {
                  Node var31 = null;

                  for (int var36 = this.loops.size() - 1; var36 >= 0; var36--) {
                     Node var44 = (Node)this.loops.get(var36);
                     int var47 = var44.getType();
                     if (var47 == 84 || var47 == 127) {
                        Node var50;
                        if (var47 == 84) {
                           Jump var51 = new Jump(139);
                           var51.target = ((Jump)var44).getFinally();
                           var50 = var51;
                        } else {
                           var50 = new Node(3);
                        }

                        if (var31 == null) {
                           var31 = new Node(133, var6.getLineno());
                        }

                        var31.addChildToBack(var50);
                     }
                  }

                  if (var31 != null) {
                     Node var37 = var6;
                     Node var45 = var37.getFirstChild();
                     var6 = replaceCurrent(var2, var7, var6, var31);
                     if (var45 != null && !var24) {
                        Node var48 = new Node(138, var45);
                        var31.addChildToFront(var48);
                        var37 = new Node(65);
                        var31.addChildToBack(var37);
                        this.transformCompilationUnit_r(var1, var48, var3, var4, var5);
                     } else {
                        var31.addChildToBack(var37);
                     }
                     continue;
                  }
               }
               break;
            case 7:
            case 32:
               Node var23 = var6.getFirstChild();
               if (var8 == 7) {
                  while (var23.getType() == 26) {
                     var23 = var23.getFirstChild();
                  }

                  if (var23.getType() == 12 || var23.getType() == 13) {
                     Node var30 = var23.getFirstChild();
                     Node var35 = var23.getLastChild();
                     if (var30.getType() == 39 && var30.getString().equals("undefined")) {
                        var23 = var35;
                     } else if (var35.getType() == 39 && var35.getString().equals("undefined")) {
                        var23 = var30;
                     }
                  }
               }

               if (var23.getType() == 33) {
                  var23.setType(34);
               }
               break;
            case 8:
               if (var5) {
                  var6.setType(74);
               }
            case 31:
            case 39:
            case 159:
               label247:
               if (!var4) {
                  Node var22;
                  if (var8 == 39) {
                     var22 = var6;
                  } else {
                     var22 = var6.getFirstChild();
                     if (var22.getType() != 49) {
                        if (var8 != 31) {
                           throw Kit.codeBug();
                        }
                        break label247;
                     }
                  }

                  if (var22.getScope() == null) {
                     String var29 = var22.getString();
                     Scope var34 = var3.getDefiningScope(var29);
                     if (var34 != null) {
                        var22.setScope(var34);
                        if (var8 == 39) {
                           var6.setType(55);
                        } else if (var8 == 8 || var8 == 74) {
                           var6.setType(56);
                           var22.setType(41);
                        } else if (var8 == 159) {
                           var6.setType(160);
                           var22.setType(41);
                        } else {
                           if (var8 != 31) {
                              throw Kit.codeBug();
                           }

                           Node var43 = new Node(44);
                           var6 = replaceCurrent(var2, var7, var6, var43);
                        }
                     }
                  }
               }
               break;
            case 30:
               this.visitNew(var6, var1);
               break;
            case 38:
               this.visitCall(var6, var1);
               break;
            case 73:
            case 169:
               ((FunctionNode)var1).addResumptionPoint(var6);
               break;
            case 84:
               Jump var21 = (Jump)var6;
               Node var28 = var21.getFinally();
               if (var28 != null) {
                  this.hasFinally = true;
                  this.loops.push(var6);
                  this.loopEnds.push(var28);
               }
               break;
            case 118:
            case 134:
            case 136:
               this.loops.push(var6);
               this.loopEnds.push(((Jump)var6).target);
               break;
            case 124:
            case 125:
               Jump var20 = (Jump)var6;
               Jump var27 = var20.getJumpStatement();
               if (var27 == null) {
                  Kit.codeBug();
               }

               int var33 = this.loops.size();

               while (var33 != 0) {
                  Node var42 = (Node)this.loops.get(--var33);
                  if (var42 == var27) {
                     if (var8 == 124) {
                        var20.target = var27.target;
                     } else {
                        var20.target = var27.getContinue();
                     }

                     var20.setType(5);
                     break label266;
                  }

                  int var46 = var42.getType();
                  if (var46 == 127) {
                     Node var14 = new Node(3);
                     var7 = addBeforeCurrent(var2, var7, var6, var14);
                  } else if (var46 == 84) {
                     Jump var49 = (Jump)var42;
                     Jump var15 = new Jump(139);
                     var15.target = var49.getFinally();
                     var7 = addBeforeCurrent(var2, var7, var6, var15);
                  }
               }

               throw Kit.codeBug();
            case 127:
               this.loops.push(var6);
               Node var19 = var6.getNext();
               if (var19.getType() != 3) {
                  Kit.codeBug();
               }

               this.loopEnds.push(var19);
               break;
            case 141:
               Scope var18 = var3.getDefiningScope(var6.getString());
               if (var18 != null) {
                  var6.setScope(var18);
               }
               break;
            case 157:
            case 162:
               Node var16 = var6.getFirstChild();
               if (var16.getType() == 157) {
                  boolean var26 = var1.getType() != 113 || ((FunctionNode)var1).requiresActivation();
                  var6 = this.visitLet(var26, var2, var7, var6);
                  break;
               }
            case 126:
            case 158:
               Node var17 = new Node(133);
               Node var25 = var6.getFirstChild();

               while (var25 != null) {
                  Node var32 = var25;
                  var25 = var25.getNext();
                  if (var32.getType() == 39) {
                     if (!var32.hasChildren()) {
                        continue;
                     }

                     Node var40 = var32.getFirstChild();
                     var32.removeChild(var40);
                     var32.setType(49);
                     var32 = new Node(var8 == 158 ? 159 : 8, var32, var40);
                  } else if (var32.getType() != 162) {
                     throw Kit.codeBug();
                  }

                  Node var41 = new Node(137, var32, var6.getLineno());
                  var17.addChildToBack(var41);
               }

               var6 = replaceCurrent(var2, var7, var6, var17);
         }

         this.transformCompilationUnit_r(var1, var6, var6 instanceof Scope ? (Scope)var6 : var3, var4, var5);
      }
   }

   protected void visitNew(Node var1, ScriptNode var2) {
   }

   protected void visitCall(Node var1, ScriptNode var2) {
   }

   protected Node visitLet(boolean var1, Node var2, Node var3, Node var4) {
      Node var5 = var4.getFirstChild();
      Node var6 = var5.getNext();
      var4.removeChild(var5);
      var4.removeChild(var6);
      boolean var7 = var4.getType() == 162;
      Node var17;
      if (!var1) {
         var17 = new Node(var7 ? 92 : 133);
         var17 = replaceCurrent(var2, var3, var4, var17);
         Node var19 = new Node(92);

         for (Node var20 = var5.getFirstChild(); var20 != null; var20 = var20.getNext()) {
            Node var23 = var20;
            if (var23.getType() == 162) {
               Node var24 = var23.getFirstChild();
               if (var24.getType() != 157) {
                  throw Kit.codeBug();
               }

               if (var7) {
                  var6 = new Node(92, var24.getNext(), var6);
               } else {
                  var6 = new Node(133, new Node(137, var24.getNext()), var6);
               }

               Scope.joinScopes((Scope)var23, (Scope)var4);
               var23 = var24.getFirstChild();
            }

            if (var23.getType() != 39) {
               throw Kit.codeBug();
            }

            Node var25 = Node.newString(var23.getString());
            var25.setScope((Scope)var4);
            Node var26 = var23.getFirstChild();
            if (var26 == null) {
               var26 = new Node(130, Node.newNumber(0.0));
            }

            var19.addChildToBack(new Node(56, var25, var26));
         }

         if (var7) {
            var17.addChildToBack(var19);
            var4.setType(92);
            var17.addChildToBack(var4);
            var4.addChildToBack(var6);
            if (var6 instanceof Scope) {
               Scope var21 = ((Scope)var6).getParentScope();
               ((Scope)var6).setParentScope((Scope)var4);
               ((Scope)var4).setParentScope(var21);
            }
         } else {
            var17.addChildToBack(new Node(137, var19));
            var4.setType(133);
            var17.addChildToBack(var4);
            var4.addChildrenToBack(var6);
            if (var6 instanceof Scope) {
               Scope var22 = ((Scope)var6).getParentScope();
               ((Scope)var6).setParentScope((Scope)var4);
               ((Scope)var4).setParentScope(var22);
            }
         }
      } else {
         var17 = new Node(var7 ? 163 : 133);
         var17 = replaceCurrent(var2, var3, var4, var17);
         ArrayList var10 = new ArrayList();
         Node var11 = new Node(67);

         for (Node var12 = var5.getFirstChild(); var12 != null; var12 = var12.getNext()) {
            Node var13 = var12;
            if (var13.getType() == 162) {
               List var14 = (List)var13.getProp(22);
               Node var15 = var13.getFirstChild();
               if (var15.getType() != 157) {
                  throw Kit.codeBug();
               }

               if (var7) {
                  var6 = new Node(92, var15.getNext(), var6);
               } else {
                  var6 = new Node(133, new Node(137, var15.getNext()), var6);
               }

               if (var14 != null) {
                  var10.addAll(var14);

                  for (int var16 = 0; var16 < var14.size(); var16++) {
                     var11.addChildToBack(new Node(130, Node.newNumber(0.0)));
                  }
               }

               var13 = var15.getFirstChild();
            }

            if (var13.getType() != 39) {
               throw Kit.codeBug();
            }

            var10.add(ScriptRuntime.getIndexObject(var13.getString()));
            Node var27 = var13.getFirstChild();
            if (var27 == null) {
               var27 = new Node(130, Node.newNumber(0.0));
            }

            var11.addChildToBack(var27);
         }

         var11.putProp(12, var10.toArray());
         Node var9 = new Node(2, var11);
         var17.addChildToBack(var9);
         var17.addChildToBack(new Node(127, var6));
         var17.addChildToBack(new Node(3));
      }

      return var17;
   }

   private static Node addBeforeCurrent(Node var0, Node var1, Node var2, Node var3) {
      if (var1 == null) {
         if (var2 != var0.getFirstChild()) {
            Kit.codeBug();
         }

         var0.addChildToFront(var3);
      } else {
         if (var2 != var1.getNext()) {
            Kit.codeBug();
         }

         var0.addChildAfter(var3, var1);
      }

      return var3;
   }

   private static Node replaceCurrent(Node var0, Node var1, Node var2, Node var3) {
      if (var1 == null) {
         if (var2 != var0.getFirstChild()) {
            Kit.codeBug();
         }

         var0.replaceChild(var2, var3);
      } else if (var1.next == var2) {
         var0.replaceChildAfter(var1, var3);
      } else {
         var0.replaceChild(var2, var3);
      }

      return var3;
   }
}
