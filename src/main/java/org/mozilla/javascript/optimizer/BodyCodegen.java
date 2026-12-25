package org.mozilla.javascript.optimizer;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.IdentityHashMap;
import java.util.LinkedList;
import java.util.List;
import java.util.ListIterator;
import java.util.Map;
import java.util.Map.Entry;
import org.mozilla.classfile.ClassFileWriter;
import org.mozilla.javascript.CompilerEnvirons;
import org.mozilla.javascript.Context;
import org.mozilla.javascript.Kit;
import org.mozilla.javascript.Node;
import org.mozilla.javascript.Token;
import org.mozilla.javascript.ast.FunctionNode;
import org.mozilla.javascript.ast.Jump;
import org.mozilla.javascript.ast.ScriptNode;

class BodyCodegen {
   private static final int JAVASCRIPT_EXCEPTION = 0;
   private static final int EVALUATOR_EXCEPTION = 1;
   private static final int ECMAERROR_EXCEPTION = 2;
   private static final int THROWABLE_EXCEPTION = 3;
   private static final int FINALLY_EXCEPTION = 4;
   private static final int EXCEPTION_MAX = 5;
   private BodyCodegen.ExceptionManager exceptionManager = new BodyCodegen.ExceptionManager();
   static final int GENERATOR_TERMINATE = -1;
   static final int GENERATOR_START = 0;
   static final int GENERATOR_YIELD_START = 1;
   ClassFileWriter cfw;
   Codegen codegen;
   CompilerEnvirons compilerEnv;
   ScriptNode scriptOrFn;
   public int scriptOrFnIndex;
   private int savedCodeOffset;
   private OptFunctionNode fnCurrent;
   private static final int MAX_LOCALS = 1024;
   private int[] locals;
   private short firstFreeLocal;
   private short localsMax;
   private int itsLineNumber;
   private boolean hasVarsInRegs;
   private short[] varRegisters;
   private boolean inDirectCallFunction;
   private boolean itsForcedObjectParameters;
   private int enterAreaStartLabel;
   private int epilogueLabel;
   private boolean inLocalBlock;
   private short variableObjectLocal;
   private short popvLocal;
   private short contextLocal;
   private short argsLocal;
   private short operationLocal;
   private short thisObjLocal;
   private short funObjLocal;
   private short itsZeroArgArray;
   private short itsOneArgArray;
   private short generatorStateLocal;
   private boolean isGenerator;
   private int generatorSwitch;
   private int maxLocals = 0;
   private int maxStack = 0;
   private Map<Node, BodyCodegen.FinallyReturnPoint> finallys;
   private List<Node> literals;
   private int unnestedYieldCount = 0;
   private IdentityHashMap<Node, String> unnestedYields = new IdentityHashMap<>();

   void generateBodyCode() {
      this.isGenerator = Codegen.isGenerator(this.scriptOrFn);
      this.initBodyGeneration();
      if (this.isGenerator) {
         String var1 = "("
            + this.codegen.mainClassSignature
            + "Lorg/mozilla/javascript/Context;Lorg/mozilla/javascript/Scriptable;Ljava/lang/Object;Ljava/lang/Object;I)Ljava/lang/Object;";
         this.cfw.startMethod(this.codegen.getBodyMethodName(this.scriptOrFn) + "_gen", var1, (short)10);
      } else {
         this.cfw.startMethod(this.codegen.getBodyMethodName(this.scriptOrFn), this.codegen.getBodyMethodSignature(this.scriptOrFn), (short)10);
      }

      this.generatePrologue();
      Node var5;
      if (this.fnCurrent != null) {
         var5 = this.scriptOrFn.getLastChild();
      } else {
         var5 = this.scriptOrFn;
      }

      this.generateStatement(var5);
      this.generateEpilogue();
      this.cfw.stopMethod((short)(this.localsMax + 1));
      if (this.isGenerator) {
         this.generateGenerator();
      }

      if (this.literals != null) {
         for (int var2 = 0; var2 < this.literals.size(); var2++) {
            Node var3 = this.literals.get(var2);
            int var4 = var3.getType();
            switch (var4) {
               case 66:
                  this.generateArrayLiteralFactory(var3, var2 + 1);
                  break;
               case 67:
                  this.generateObjectLiteralFactory(var3, var2 + 1);
                  break;
               default:
                  Kit.codeBug(Token.typeToName(var4));
            }
         }
      }
   }

   private void generateGenerator() {
      this.cfw.startMethod(this.codegen.getBodyMethodName(this.scriptOrFn), this.codegen.getBodyMethodSignature(this.scriptOrFn), (short)10);
      this.initBodyGeneration();
      this.argsLocal = this.firstFreeLocal++;
      this.localsMax = this.firstFreeLocal;
      if (this.fnCurrent != null) {
         this.cfw.addALoad(this.funObjLocal);
         this.cfw.addInvoke(185, "org/mozilla/javascript/Scriptable", "getParentScope", "()Lorg/mozilla/javascript/Scriptable;");
         this.cfw.addAStore(this.variableObjectLocal);
      }

      this.cfw.addALoad(this.funObjLocal);
      this.cfw.addALoad(this.contextLocal);
      this.cfw.addALoad(this.variableObjectLocal);
      this.cfw.addALoad(this.argsLocal);
      this.cfw.addPush(this.scriptOrFn.isInStrictMode());
      this.cfw.addPush(this.scriptOrFn.hasRestParameter());
      this.addScriptRuntimeInvoke(
         "createFunctionActivation",
         "(Lorg/mozilla/javascript/NativeFunction;Lorg/mozilla/javascript/Context;Lorg/mozilla/javascript/Scriptable;[Ljava/lang/Object;ZZ)Lorg/mozilla/javascript/Scriptable;"
      );
      this.cfw.addAStore(this.variableObjectLocal);
      this.cfw.add(187, this.codegen.mainClassName);
      this.cfw.add(89);
      this.cfw.addALoad(this.variableObjectLocal);
      this.cfw.addALoad(this.contextLocal);
      this.cfw.addPush(this.scriptOrFnIndex);
      this.cfw.addInvoke(183, this.codegen.mainClassName, "<init>", "(Lorg/mozilla/javascript/Scriptable;Lorg/mozilla/javascript/Context;I)V");
      this.generateNestedFunctionInits();
      this.cfw.addALoad(this.variableObjectLocal);
      this.cfw.addALoad(this.thisObjLocal);
      this.cfw.addLoadConstant(this.maxLocals);
      this.cfw.addLoadConstant(this.maxStack);
      this.addOptRuntimeInvoke(
         "createNativeGenerator",
         "(Lorg/mozilla/javascript/NativeFunction;Lorg/mozilla/javascript/Scriptable;Lorg/mozilla/javascript/Scriptable;II)Lorg/mozilla/javascript/Scriptable;"
      );
      this.cfw.add(176);
      this.cfw.stopMethod((short)(this.localsMax + 1));
   }

   private void generateNestedFunctionInits() {
      int var1 = this.scriptOrFn.getFunctionCount();

      for (int var2 = 0; var2 != var1; var2++) {
         OptFunctionNode var3 = OptFunctionNode.get(this.scriptOrFn, var2);
         if (var3.fnode.getFunctionType() == 1) {
            this.visitFunction(var3, 1);
         }
      }
   }

   private void initBodyGeneration() {
      this.varRegisters = null;
      if (this.scriptOrFn.getType() == 113) {
         this.fnCurrent = OptFunctionNode.get(this.scriptOrFn);
         this.hasVarsInRegs = !this.fnCurrent.fnode.requiresActivation();
         if (this.hasVarsInRegs) {
            int var1 = this.fnCurrent.fnode.getParamAndVarCount();
            if (var1 != 0) {
               this.varRegisters = new short[var1];
            }
         }

         this.inDirectCallFunction = this.fnCurrent.isTargetOfDirectCall();
         if (this.inDirectCallFunction && !this.hasVarsInRegs) {
            Codegen.badTree();
         }
      } else {
         this.fnCurrent = null;
         this.hasVarsInRegs = false;
         this.inDirectCallFunction = false;
      }

      this.locals = new int[1024];
      this.funObjLocal = 0;
      this.contextLocal = 1;
      this.variableObjectLocal = 2;
      this.thisObjLocal = 3;
      this.localsMax = 4;
      this.firstFreeLocal = 4;
      this.popvLocal = -1;
      this.argsLocal = -1;
      this.itsZeroArgArray = -1;
      this.itsOneArgArray = -1;
      this.epilogueLabel = -1;
      this.enterAreaStartLabel = -1;
      this.generatorStateLocal = -1;
   }

   private void generatePrologue() {
      if (this.inDirectCallFunction) {
         int var1 = this.scriptOrFn.getParamCount();
         if (this.firstFreeLocal != 4) {
            Kit.codeBug();
         }

         for (int var2 = 0; var2 != var1; var2++) {
            this.varRegisters[var2] = this.firstFreeLocal;
            this.firstFreeLocal = (short)(this.firstFreeLocal + 3);
         }

         if (!this.fnCurrent.getParameterNumberContext()) {
            this.itsForcedObjectParameters = true;

            for (int var14 = 0; var14 != var1; var14++) {
               short var3 = this.varRegisters[var14];
               this.cfw.addALoad(var3);
               this.cfw.add(178, "java/lang/Void", "TYPE", "Ljava/lang/Class;");
               int var4 = this.cfw.acquireLabel();
               this.cfw.add(166, var4);
               this.cfw.addDLoad(var3 + 1);
               this.addDoubleWrap();
               this.cfw.addAStore(var3);
               this.cfw.markLabel(var4);
            }
         }
      }

      if (this.fnCurrent != null) {
         this.cfw.addALoad(this.funObjLocal);
         this.cfw.addInvoke(185, "org/mozilla/javascript/Scriptable", "getParentScope", "()Lorg/mozilla/javascript/Scriptable;");
         this.cfw.addAStore(this.variableObjectLocal);
      }

      this.argsLocal = this.firstFreeLocal++;
      this.localsMax = this.firstFreeLocal;
      if (this.isGenerator) {
         this.operationLocal = this.firstFreeLocal++;
         this.localsMax = this.firstFreeLocal;
         this.cfw.addALoad(this.thisObjLocal);
         this.generatorStateLocal = this.firstFreeLocal++;
         this.localsMax = this.firstFreeLocal;
         this.cfw.add(192, "org/mozilla/javascript/optimizer/OptRuntime$GeneratorState");
         this.cfw.add(89);
         this.cfw.addAStore(this.generatorStateLocal);
         this.cfw.add(180, "org/mozilla/javascript/optimizer/OptRuntime$GeneratorState", "thisObj", "Lorg/mozilla/javascript/Scriptable;");
         this.cfw.addAStore(this.thisObjLocal);
         if (this.epilogueLabel == -1) {
            this.epilogueLabel = this.cfw.acquireLabel();
         }

         List var11 = ((FunctionNode)this.scriptOrFn).getResumptionPoints();
         if (var11 != null) {
            this.generateGetGeneratorResumptionPoint();
            this.generatorSwitch = this.cfw.addTableSwitch(0, var11.size() + 0);
            this.generateCheckForThrowOrClose(-1, false, 0);
         }
      }

      if (this.fnCurrent == null) {
         if (this.scriptOrFn.getRegexpCount() != 0) {
            this.cfw.addALoad(this.contextLocal);
            this.cfw.addInvoke(184, this.codegen.mainClassName, "_reInit", "(Lorg/mozilla/javascript/Context;)V");
         }

         if (this.scriptOrFn.getTemplateLiteralCount() != 0) {
            this.cfw.addInvoke(184, this.codegen.mainClassName, "_qInit", "()V");
         }
      }

      if (this.compilerEnv.isGenerateObserverCount()) {
         this.saveCurrentCodeOffset();
      }

      if (!this.isGenerator) {
         if (this.hasVarsInRegs) {
            int var13 = this.scriptOrFn.getParamCount();
            if (var13 > 0 && !this.inDirectCallFunction) {
               if (this.scriptOrFn.hasRestParameter()) {
                  this.cfw.addALoad(this.contextLocal);
                  this.cfw.addALoad(this.variableObjectLocal);
                  this.cfw.addALoad(this.argsLocal);
                  this.cfw.addPush(var13);
                  this.addScriptRuntimeInvoke(
                     "padAndRestArguments", "(Lorg/mozilla/javascript/Context;Lorg/mozilla/javascript/Scriptable;[Ljava/lang/Object;I)[Ljava/lang/Object;"
                  );
                  this.cfw.addAStore(this.argsLocal);
               } else {
                  this.cfw.addALoad(this.argsLocal);
                  this.cfw.add(190);
                  this.cfw.addPush(var13);
                  int var16 = this.cfw.acquireLabel();
                  this.cfw.add(162, var16);
                  this.cfw.addALoad(this.argsLocal);
                  this.cfw.addPush(var13);
                  this.addScriptRuntimeInvoke("padArguments", "([Ljava/lang/Object;I)[Ljava/lang/Object;");
                  this.cfw.addAStore(this.argsLocal);
                  this.cfw.markLabel(var16);
               }
            }

            int var17 = this.fnCurrent.fnode.getParamCount();
            int var20 = this.fnCurrent.fnode.getParamAndVarCount();
            boolean[] var21 = this.fnCurrent.fnode.getParamAndVarConst();
            short var5 = -1;

            for (int var6 = 0; var6 != var20; var6++) {
               short var7 = -1;
               if (var6 < var17) {
                  if (!this.inDirectCallFunction) {
                     var7 = this.getNewWordLocal();
                     this.cfw.addALoad(this.argsLocal);
                     this.cfw.addPush(var6);
                     this.cfw.add(50);
                     this.cfw.addAStore(var7);
                  }
               } else if (this.fnCurrent.isNumberVar(var6)) {
                  var7 = this.getNewWordPairLocal(var21[var6]);
                  this.cfw.addPush(0.0);
                  this.cfw.addDStore(var7);
               } else {
                  var7 = this.getNewWordLocal(var21[var6]);
                  if (var5 == -1) {
                     Codegen.pushUndefined(this.cfw);
                     var5 = var7;
                  } else {
                     this.cfw.addALoad(var5);
                  }

                  this.cfw.addAStore(var7);
               }

               if (var7 >= 0) {
                  if (var21[var6]) {
                     this.cfw.addPush(0);
                     this.cfw.addIStore(var7 + (this.fnCurrent.isNumberVar(var6) ? 2 : 1));
                  }

                  this.varRegisters[var6] = var7;
               }

               if (this.compilerEnv.isGenerateDebugInfo()) {
                  String var8 = this.fnCurrent.fnode.getParamOrVarName(var6);
                  String var9 = this.fnCurrent.isNumberVar(var6) ? "D" : "Ljava/lang/Object;";
                  int var10 = this.cfw.getCurrentCodeOffset();
                  if (var7 < 0) {
                     var7 = this.varRegisters[var6];
                  }

                  this.cfw.addVariableDescriptor(var8, var9, var10, var7);
               }
            }
         } else {
            boolean var15 = false;
            if (this.scriptOrFn instanceof FunctionNode) {
               var15 = ((FunctionNode)this.scriptOrFn).getFunctionType() == 4;
            }

            String var12;
            if (this.fnCurrent != null) {
               var12 = "activation";
               this.cfw.addALoad(this.funObjLocal);
               this.cfw.addALoad(this.contextLocal);
               this.cfw.addALoad(this.variableObjectLocal);
               this.cfw.addALoad(this.argsLocal);
               this.cfw.addPush(this.scriptOrFn.isInStrictMode());
               this.cfw.addPush(this.scriptOrFn.hasRestParameter());
               String var18 = var15 ? "createArrowFunctionActivation" : "createFunctionActivation";
               this.addScriptRuntimeInvoke(
                  var18,
                  "(Lorg/mozilla/javascript/NativeFunction;Lorg/mozilla/javascript/Context;Lorg/mozilla/javascript/Scriptable;[Ljava/lang/Object;ZZ)Lorg/mozilla/javascript/Scriptable;"
               );
               this.cfw.addAStore(this.variableObjectLocal);
               this.cfw.addALoad(this.contextLocal);
               this.cfw.addALoad(this.variableObjectLocal);
               this.addScriptRuntimeInvoke("enterActivationFunction", "(Lorg/mozilla/javascript/Context;Lorg/mozilla/javascript/Scriptable;)V");
            } else {
               var12 = "global";
               this.cfw.addALoad(this.funObjLocal);
               this.cfw.addALoad(this.thisObjLocal);
               this.cfw.addALoad(this.contextLocal);
               this.cfw.addALoad(this.variableObjectLocal);
               this.cfw.addPush(0);
               this.addScriptRuntimeInvoke(
                  "initScript",
                  "(Lorg/mozilla/javascript/NativeFunction;Lorg/mozilla/javascript/Scriptable;Lorg/mozilla/javascript/Context;Lorg/mozilla/javascript/Scriptable;Z)V"
               );
            }

            this.enterAreaStartLabel = this.cfw.acquireLabel();
            this.epilogueLabel = this.cfw.acquireLabel();
            this.cfw.markLabel(this.enterAreaStartLabel);
            this.generateNestedFunctionInits();
            if (this.compilerEnv.isGenerateDebugInfo()) {
               this.cfw.addVariableDescriptor(var12, "Lorg/mozilla/javascript/Scriptable;", this.cfw.getCurrentCodeOffset(), this.variableObjectLocal);
            }

            if (this.fnCurrent == null) {
               this.popvLocal = this.getNewWordLocal();
               Codegen.pushUndefined(this.cfw);
               this.cfw.addAStore(this.popvLocal);
               int var19 = this.scriptOrFn.getEndLineno();
               if (var19 != -1) {
                  this.cfw.addLineNumberEntry((short)var19);
               }
            } else {
               if (this.fnCurrent.itsContainsCalls0) {
                  this.itsZeroArgArray = this.getNewWordLocal();
                  this.cfw.add(178, "org/mozilla/javascript/ScriptRuntime", "emptyArgs", "[Ljava/lang/Object;");
                  this.cfw.addAStore(this.itsZeroArgArray);
               }

               if (this.fnCurrent.itsContainsCalls1) {
                  this.itsOneArgArray = this.getNewWordLocal();
                  this.cfw.addPush(1);
                  this.cfw.add(189, "java/lang/Object");
                  this.cfw.addAStore(this.itsOneArgArray);
               }
            }
         }
      }
   }

   private void generateGetGeneratorResumptionPoint() {
      this.cfw.addALoad(this.generatorStateLocal);
      this.cfw.add(180, "org/mozilla/javascript/optimizer/OptRuntime$GeneratorState", "resumptionPoint", "I");
   }

   private void generateSetGeneratorResumptionPoint(int var1) {
      this.cfw.addALoad(this.generatorStateLocal);
      this.cfw.addLoadConstant(var1);
      this.cfw.add(181, "org/mozilla/javascript/optimizer/OptRuntime$GeneratorState", "resumptionPoint", "I");
   }

   private void generateGetGeneratorStackState() {
      this.cfw.addALoad(this.generatorStateLocal);
      this.addOptRuntimeInvoke("getGeneratorStackState", "(Ljava/lang/Object;)[Ljava/lang/Object;");
   }

   private void generateEpilogue() {
      if (this.compilerEnv.isGenerateObserverCount()) {
         this.addInstructionCount();
      }

      if (this.isGenerator) {
         Map var1 = ((FunctionNode)this.scriptOrFn).getLiveLocals();
         if (var1 != null) {
            for (Node var4 : ((FunctionNode)this.scriptOrFn).getResumptionPoints()) {
               int[] var5 = (int[])var1.get(var4);
               if (var5 != null) {
                  this.cfw.markTableSwitchCase(this.generatorSwitch, this.getNextGeneratorState(var4));
                  this.generateGetGeneratorLocalsState();

                  for (int var6 = 0; var6 < var5.length; var6++) {
                     this.cfw.add(89);
                     this.cfw.addLoadConstant(var6);
                     this.cfw.add(50);
                     this.cfw.addAStore(var5[var6]);
                  }

                  this.cfw.add(87);
                  this.cfw.add(167, this.getTargetLabel(var4));
               }
            }
         }

         if (this.finallys != null) {
            for (Entry var11 : this.finallys.entrySet()) {
               if (((Node)var11.getKey()).getType() == 129) {
                  BodyCodegen.FinallyReturnPoint var12 = (BodyCodegen.FinallyReturnPoint)var11.getValue();
                  this.cfw.markLabel(var12.tableLabel, (short)1);
                  int var13 = this.cfw.addTableSwitch(0, var12.jsrPoints.size() - 1);
                  int var14 = 0;
                  this.cfw.markTableSwitchDefault(var13);

                  for (int var7 = 0; var7 < var12.jsrPoints.size(); var7++) {
                     this.cfw.markTableSwitchCase(var13, var14);
                     this.cfw.add(167, var12.jsrPoints.get(var7));
                     var14++;
                  }
               }
            }
         }
      }

      if (this.epilogueLabel != -1) {
         this.cfw.markLabel(this.epilogueLabel);
      }

      if (this.isGenerator) {
         if (((FunctionNode)this.scriptOrFn).getResumptionPoints() != null) {
            this.cfw.markTableSwitchDefault(this.generatorSwitch);
         }

         this.generateSetGeneratorResumptionPoint(-1);
         this.cfw.addALoad(this.variableObjectLocal);
         this.cfw.addALoad(this.generatorStateLocal);
         this.addOptRuntimeInvoke("throwStopIteration", "(Ljava/lang/Object;Ljava/lang/Object;)V");
         Codegen.pushUndefined(this.cfw);
         this.cfw.add(176);
      } else if (this.hasVarsInRegs) {
         this.cfw.add(176);
      } else if (this.fnCurrent == null) {
         this.cfw.addALoad(this.popvLocal);
         this.cfw.add(176);
      } else {
         this.generateActivationExit();
         this.cfw.add(176);
         int var8 = this.cfw.acquireLabel();
         this.cfw.markHandler(var8);
         short var10 = this.getNewWordLocal();
         this.cfw.addAStore(var10);
         this.generateActivationExit();
         this.cfw.addALoad(var10);
         this.releaseWordLocal(var10);
         this.cfw.add(191);
         this.cfw.addExceptionHandler(this.enterAreaStartLabel, this.epilogueLabel, var8, null);
      }
   }

   private void generateGetGeneratorLocalsState() {
      this.cfw.addALoad(this.generatorStateLocal);
      this.addOptRuntimeInvoke("getGeneratorLocalsState", "(Ljava/lang/Object;)[Ljava/lang/Object;");
   }

   private void generateSetGeneratorReturnValue() {
      this.cfw.addALoad(this.generatorStateLocal);
      this.cfw.add(95);
      this.addOptRuntimeInvoke("setGeneratorReturnValue", "(Ljava/lang/Object;Ljava/lang/Object;)V");
   }

   private void generateActivationExit() {
      if (this.fnCurrent != null && !this.hasVarsInRegs) {
         this.cfw.addALoad(this.contextLocal);
         this.addScriptRuntimeInvoke("exitActivationFunction", "(Lorg/mozilla/javascript/Context;)V");
      } else {
         throw Kit.codeBug();
      }
   }

   private void generateStatement(Node var1) {
      this.updateLineNumber(var1);
      int var2 = var1.getType();
      Node var3 = var1.getFirstChild();
      switch (var2) {
         case 2:
            this.generateExpression(var3, var1);
            this.cfw.addALoad(this.contextLocal);
            this.cfw.addALoad(this.variableObjectLocal);
            this.addScriptRuntimeInvoke(
               "enterWith", "(Ljava/lang/Object;Lorg/mozilla/javascript/Context;Lorg/mozilla/javascript/Scriptable;)Lorg/mozilla/javascript/Scriptable;"
            );
            this.cfw.addAStore(this.variableObjectLocal);
            this.incReferenceWordLocal(this.variableObjectLocal);
            break;
         case 3:
            this.cfw.addALoad(this.variableObjectLocal);
            this.addScriptRuntimeInvoke("leaveWith", "(Lorg/mozilla/javascript/Scriptable;)Lorg/mozilla/javascript/Scriptable;");
            this.cfw.addAStore(this.variableObjectLocal);
            this.decReferenceWordLocal(this.variableObjectLocal);
            break;
         case 4:
         case 65:
            if (var3 != null) {
               this.generateExpression(var3, var1);
            } else if (var2 == 4) {
               Codegen.pushUndefined(this.cfw);
            } else {
               if (this.popvLocal < 0) {
                  throw Codegen.badTree();
               }

               this.cfw.addALoad(this.popvLocal);
            }

            if (this.isGenerator) {
               this.generateSetGeneratorReturnValue();
            }

            if (this.compilerEnv.isGenerateObserverCount()) {
               this.addInstructionCount();
            }

            if (this.epilogueLabel == -1) {
               if (!this.hasVarsInRegs) {
                  throw Codegen.badTree();
               }

               this.epilogueLabel = this.cfw.acquireLabel();
            }

            this.cfw.add(167, this.epilogueLabel);
            break;
         case 5:
         case 6:
         case 7:
         case 139:
            if (this.compilerEnv.isGenerateObserverCount()) {
               this.addInstructionCount();
            }

            this.visitGoto((Jump)var1, var2, var3);
            break;
         case 50:
            this.generateExpression(var3, var1);
            if (this.compilerEnv.isGenerateObserverCount()) {
               this.addInstructionCount();
            }

            this.generateThrowJavaScriptException();
            break;
         case 51:
            if (this.compilerEnv.isGenerateObserverCount()) {
               this.addInstructionCount();
            }

            this.cfw.addALoad(getLocalBlockRegister(var1));
            this.cfw.add(191);
            break;
         case 57:
            this.cfw.setStackTop((short)0);
            int var12 = getLocalBlockRegister(var1);
            int var16 = var1.getExistingIntProp(14);
            String var18 = null;
            if (var3.getType() == 39) {
               var18 = var3.getString();
            }

            var3 = var3.getNext();
            this.generateExpression(var3, var1);
            if (var16 == 0) {
               this.cfw.add(1);
            } else {
               this.cfw.addALoad(var12);
            }

            if (var18 != null) {
               this.cfw.addPush(var18);
            } else {
               this.cfw.add(1);
            }

            this.cfw.addALoad(this.contextLocal);
            this.cfw.addALoad(this.variableObjectLocal);
            this.addScriptRuntimeInvoke(
               "newCatchScope",
               "(Ljava/lang/Throwable;Lorg/mozilla/javascript/Scriptable;Ljava/lang/String;Lorg/mozilla/javascript/Context;Lorg/mozilla/javascript/Scriptable;)Lorg/mozilla/javascript/Scriptable;"
            );
            this.cfw.addAStore(var12);
            break;
         case 58:
         case 59:
         case 60:
         case 61:
            this.generateExpression(var3, var1);
            this.cfw.addALoad(this.contextLocal);
            this.cfw.addALoad(this.variableObjectLocal);
            int var11 = var2 == 58 ? 0 : (var2 == 59 ? 1 : (var2 == 61 ? 6 : 2));
            this.cfw.addPush(var11);
            this.addScriptRuntimeInvoke(
               "enumInit", "(Ljava/lang/Object;Lorg/mozilla/javascript/Context;Lorg/mozilla/javascript/Scriptable;I)Ljava/lang/Object;"
            );
            this.cfw.addAStore(getLocalBlockRegister(var1));
            break;
         case 84:
            this.visitTryCatchFinally((Jump)var1, var3);
            break;
         case 113:
            int var10 = var1.getExistingIntProp(1);
            OptFunctionNode var15 = OptFunctionNode.get(this.scriptOrFn, var10);
            int var17 = var15.fnode.getFunctionType();
            if (var17 == 3) {
               this.visitFunction(var15, var17);
            } else if (var17 != 1) {
               throw Codegen.badTree();
            }
            break;
         case 118:
            if (this.compilerEnv.isGenerateObserverCount()) {
               this.addInstructionCount();
            }

            this.visitSwitch((Jump)var1, var3);
            break;
         case 127:
         case 132:
         case 133:
         case 134:
         case 136:
         case 140:
            if (this.compilerEnv.isGenerateObserverCount()) {
               this.addInstructionCount(1);
            }

            while (var3 != null) {
               this.generateStatement(var3);
               var3 = var3.getNext();
            }
            break;
         case 129:
            if (this.isGenerator) {
               if (this.compilerEnv.isGenerateObserverCount()) {
                  this.saveCurrentCodeOffset();
               }

               this.cfw.setStackTop((short)1);
               short var14 = this.getNewWordLocal();
               int var6 = this.cfw.acquireLabel();
               int var7 = this.cfw.acquireLabel();
               this.cfw.markLabel(var6);
               this.generateIntegerWrap();
               this.cfw.addAStore(var14);

               while (var3 != null) {
                  this.generateStatement(var3);
                  var3 = var3.getNext();
               }

               this.cfw.addALoad(var14);
               this.cfw.add(192, "java/lang/Integer");
               this.generateIntegerUnwrap();
               BodyCodegen.FinallyReturnPoint var8 = this.finallys.get(var1);
               var8.tableLabel = this.cfw.acquireLabel();
               this.cfw.add(167, var8.tableLabel);
               this.cfw.setStackTop((short)0);
               this.releaseWordLocal((short)var14);
               this.cfw.markLabel(var7);
            }
            break;
         case 135:
            if (this.compilerEnv.isGenerateObserverCount()) {
               this.addInstructionCount();
            }

            int var13 = this.getTargetLabel(var1);
            this.cfw.markLabel(var13);
            if (this.compilerEnv.isGenerateObserverCount()) {
               this.saveCurrentCodeOffset();
            }
            break;
         case 137:
            if (var3.getType() == 56) {
               this.visitSetVar(var3, var3.getFirstChild(), false);
            } else if (var3.getType() == 160) {
               this.visitSetConstVar(var3, var3.getFirstChild(), false);
            } else if (var3.getType() != 73 && var3.getType() != 169) {
               this.generateExpression(var3, var1);
               if (var1.getIntProp(8, -1) != -1) {
                  this.cfw.add(88);
               } else {
                  this.cfw.add(87);
               }
            } else {
               this.generateYieldPoint(var3, false);
            }
            break;
         case 138:
            this.generateExpression(var3, var1);
            if (this.popvLocal < 0) {
               this.popvLocal = this.getNewWordLocal();
            }

            this.cfw.addAStore(this.popvLocal);
            break;
         case 145:
            boolean var4 = this.inLocalBlock;
            this.inLocalBlock = true;
            short var5 = this.getNewWordLocal();
            if (this.isGenerator) {
               this.cfw.add(1);
               this.cfw.addAStore(var5);
            }

            var1.putIntProp(2, var5);

            while (var3 != null) {
               this.generateStatement(var3);
               var3 = var3.getNext();
            }

            this.releaseWordLocal((short)var5);
            var1.removeProp(2);
            this.inLocalBlock = var4;
         case 164:
            break;
         default:
            throw Codegen.badTree();
      }
   }

   private void generateIntegerWrap() {
      this.cfw.addInvoke(184, "java/lang/Integer", "valueOf", "(I)Ljava/lang/Integer;");
   }

   private void generateIntegerUnwrap() {
      this.cfw.addInvoke(182, "java/lang/Integer", "intValue", "()I");
   }

   private void generateThrowJavaScriptException() {
      this.cfw.add(187, "org/mozilla/javascript/JavaScriptException");
      this.cfw.add(90);
      this.cfw.add(95);
      this.cfw.addPush(this.scriptOrFn.getSourceName());
      this.cfw.addPush(this.itsLineNumber);
      this.cfw.addInvoke(183, "org/mozilla/javascript/JavaScriptException", "<init>", "(Ljava/lang/Object;Ljava/lang/String;I)V");
      this.cfw.add(191);
   }

   private int getNextGeneratorState(Node var1) {
      int var2 = ((FunctionNode)this.scriptOrFn).getResumptionPoints().indexOf(var1);
      return var2 + 1;
   }

   private void generateExpression(Node var1, Node var2) {
      int var3 = var1.getType();
      Node var4 = var1.getFirstChild();
      switch (var3) {
         case 8:
            this.visitSetName(var1, var4);
            break;
         case 9:
         case 10:
         case 11:
         case 18:
         case 19:
         case 20:
            this.visitBitOp(var1, var3, var4);
            break;
         case 12:
         case 13:
         case 46:
         case 47:
            int var27 = this.cfw.acquireLabel();
            int var37 = this.cfw.acquireLabel();
            this.visitIfJumpEqOp(var1, var4, var27, var37);
            this.addJumpedBooleanWrap(var27, var37);
            break;
         case 14:
         case 15:
         case 16:
         case 17:
         case 52:
         case 53:
            int var26 = this.cfw.acquireLabel();
            int var36 = this.cfw.acquireLabel();
            this.visitIfJumpRelOp(var1, var4, var26, var36);
            this.addJumpedBooleanWrap(var26, var36);
            break;
         case 21:
            this.generateExpression(var4, var1);
            this.generateExpression(var4.getNext(), var1);
            switch (var1.getIntProp(8, -1)) {
               case 0:
                  this.cfw.add(99);
                  return;
               case 1:
                  this.cfw.addALoad(this.contextLocal);
                  this.addOptRuntimeInvoke("add", "(DLjava/lang/Object;Lorg/mozilla/javascript/Context;)Ljava/lang/Object;");
                  return;
               case 2:
                  this.cfw.addALoad(this.contextLocal);
                  this.addOptRuntimeInvoke("add", "(Ljava/lang/Object;DLorg/mozilla/javascript/Context;)Ljava/lang/Object;");
                  return;
               default:
                  this.cfw.addALoad(this.contextLocal);
                  this.addScriptRuntimeInvoke("add", "(Ljava/lang/Object;Ljava/lang/Object;Lorg/mozilla/javascript/Context;)Ljava/lang/Object;");
                  return;
            }
         case 22:
         case 23:
         case 24:
         case 25:
            this.visitArithmetic(var1, var3, var4, var2);
            break;
         case 26:
            int var25 = this.cfw.acquireLabel();
            int var35 = this.cfw.acquireLabel();
            int var41 = this.cfw.acquireLabel();
            this.generateIfJump(var4, var1, var25, var35);
            this.cfw.markLabel(var25);
            this.cfw.add(178, "java/lang/Boolean", "FALSE", "Ljava/lang/Boolean;");
            this.cfw.add(167, var41);
            this.cfw.markLabel(var35);
            this.cfw.add(178, "java/lang/Boolean", "TRUE", "Ljava/lang/Boolean;");
            this.cfw.markLabel(var41);
            this.cfw.adjustStackTop(-1);
            break;
         case 27:
            this.visitBitNot(var1, var4);
            break;
         case 28:
            int var24 = var1.getIntProp(8, -1);
            this.generateExpression(var4, var1);
            if (var24 == -1) {
               this.addObjectToDouble();
               this.addDoubleWrap();
            }
            break;
         case 29:
            int var23 = var1.getIntProp(8, -1);
            this.generateExpression(var4, var1);
            if (var23 == -1) {
               this.addObjectToNumeric();
               this.addScriptRuntimeInvoke("negate", "(Ljava/lang/Number;)Ljava/lang/Number;");
            } else {
               this.cfw.add(119);
            }
            break;
         case 30:
         case 38:
            int var22 = var1.getIntProp(10, 0);
            if (var22 == 0) {
               OptFunctionNode var34 = (OptFunctionNode)var1.getProp(9);
               if (var34 != null) {
                  this.visitOptimizedCall(var1, var34, var3, var4);
               } else if (var3 == 38) {
                  this.visitStandardCall(var1, var4);
               } else {
                  this.visitStandardNew(var1, var4);
               }
            } else {
               this.visitSpecialCall(var1, var3, var22, var4);
            }
            break;
         case 31:
            boolean var21 = var4.getType() == 49;
            this.generateExpression(var4, var1);
            var4 = var4.getNext();
            this.generateExpression(var4, var1);
            this.cfw.addALoad(this.contextLocal);
            this.cfw.addPush(var21);
            this.addScriptRuntimeInvoke("delete", "(Ljava/lang/Object;Ljava/lang/Object;Lorg/mozilla/javascript/Context;Z)Ljava/lang/Object;");
            break;
         case 32:
            this.generateExpression(var4, var1);
            this.addScriptRuntimeInvoke("typeof", "(Ljava/lang/Object;)Ljava/lang/String;");
            break;
         case 33:
         case 34:
            this.visitGetProp(var1, var4);
            break;
         case 35:
         case 143:
            this.visitSetProp(var3, var1, var4);
            break;
         case 36:
            this.generateExpression(var4, var1);
            this.generateExpression(var4.getNext(), var1);
            this.cfw.addALoad(this.contextLocal);
            if (var1.getIntProp(8, -1) != -1) {
               this.addScriptRuntimeInvoke("getObjectIndex", "(Ljava/lang/Object;DLorg/mozilla/javascript/Context;)Ljava/lang/Object;");
            } else {
               this.cfw.addALoad(this.variableObjectLocal);
               this.addScriptRuntimeInvoke(
                  "getObjectElem",
                  "(Ljava/lang/Object;Ljava/lang/Object;Lorg/mozilla/javascript/Context;Lorg/mozilla/javascript/Scriptable;)Ljava/lang/Object;"
               );
            }
            break;
         case 37:
         case 144:
            this.visitSetElem(var3, var1, var4);
            break;
         case 39:
            this.cfw.addALoad(this.contextLocal);
            this.cfw.addALoad(this.variableObjectLocal);
            this.cfw.addPush(var1.getString());
            this.addScriptRuntimeInvoke("name", "(Lorg/mozilla/javascript/Context;Lorg/mozilla/javascript/Scriptable;Ljava/lang/String;)Ljava/lang/Object;");
            break;
         case 40:
            double var20 = var1.getDouble();
            if (var1.getIntProp(8, -1) != -1) {
               this.cfw.addPush(var20);
            } else {
               this.codegen.pushNumberAsObject(this.cfw, var20);
            }
            break;
         case 41:
            this.cfw.addPush(var1.getString());
            break;
         case 42:
            this.cfw.add(1);
            break;
         case 43:
            this.cfw.addALoad(this.thisObjLocal);
            break;
         case 44:
            this.cfw.add(178, "java/lang/Boolean", "FALSE", "Ljava/lang/Boolean;");
            break;
         case 45:
            this.cfw.add(178, "java/lang/Boolean", "TRUE", "Ljava/lang/Boolean;");
            break;
         case 48:
            this.cfw.addALoad(this.contextLocal);
            this.cfw.addALoad(this.variableObjectLocal);
            int var19 = var1.getExistingIntProp(4);
            this.cfw.add(178, this.codegen.mainClassName, this.codegen.getCompiledRegexpName(this.scriptOrFn, var19), "Ljava/lang/Object;");
            this.cfw
               .addInvoke(
                  184,
                  "org/mozilla/javascript/ScriptRuntime",
                  "wrapRegExp",
                  "(Lorg/mozilla/javascript/Context;Lorg/mozilla/javascript/Scriptable;Ljava/lang/Object;)Lorg/mozilla/javascript/Scriptable;"
               );
            break;
         case 49:
            while (var4 != null) {
               this.generateExpression(var4, var1);
               var4 = var4.getNext();
            }

            this.cfw.addALoad(this.contextLocal);
            this.cfw.addALoad(this.variableObjectLocal);
            this.cfw.addPush(var1.getString());
            this.addScriptRuntimeInvoke(
               "bind", "(Lorg/mozilla/javascript/Context;Lorg/mozilla/javascript/Scriptable;Ljava/lang/String;)Lorg/mozilla/javascript/Scriptable;"
            );
            break;
         case 50:
         case 51:
         case 57:
         case 58:
         case 59:
         case 60:
         case 61:
         case 65:
         case 84:
         case 85:
         case 86:
         case 87:
         case 88:
         case 89:
         case 90:
         case 91:
         case 93:
         case 94:
         case 95:
         case 96:
         case 97:
         case 98:
         case 99:
         case 100:
         case 101:
         case 102:
         case 103:
         case 104:
         case 105:
         case 107:
         case 112:
         case 114:
         case 115:
         case 116:
         case 117:
         case 118:
         case 119:
         case 120:
         case 121:
         case 122:
         case 123:
         case 124:
         case 125:
         case 126:
         case 127:
         case 128:
         case 129:
         case 131:
         case 132:
         case 133:
         case 134:
         case 135:
         case 136:
         case 137:
         case 138:
         case 139:
         case 140:
         case 145:
         case 147:
         case 148:
         case 149:
         case 151:
         case 152:
         case 155:
         case 156:
         case 157:
         case 158:
         case 162:
         case 164:
         case 165:
         case 166:
         case 167:
         case 168:
         default:
            throw new RuntimeException("Unexpected node type " + var3);
         case 54:
            this.cfw.addALoad(getLocalBlockRegister(var1));
            break;
         case 55:
            this.visitGetVar(var1);
            break;
         case 56:
            this.visitSetVar(var1, var4, true);
            break;
         case 62:
         case 63:
            int var18 = getLocalBlockRegister(var1);
            this.cfw.addALoad(var18);
            this.cfw.addALoad(this.contextLocal);
            if (var3 == 62) {
               this.addScriptRuntimeInvoke("enumNext", "(Ljava/lang/Object;Lorg/mozilla/javascript/Context;)Ljava/lang/Boolean;");
            } else {
               this.addScriptRuntimeInvoke("enumId", "(Ljava/lang/Object;Lorg/mozilla/javascript/Context;)Ljava/lang/Object;");
            }
            break;
         case 64:
            this.cfw.add(42);
            break;
         case 66:
            this.visitArrayLiteral(var1, var4, false);
            break;
         case 67:
            this.visitObjectLiteral(var1, var4, false);
            break;
         case 68:
            this.generateExpression(var4, var1);
            this.cfw.addALoad(this.contextLocal);
            this.addScriptRuntimeInvoke("refGet", "(Lorg/mozilla/javascript/Ref;Lorg/mozilla/javascript/Context;)Ljava/lang/Object;");
            break;
         case 69:
         case 146:
            this.generateExpression(var4, var1);
            var4 = var4.getNext();
            if (var3 == 146) {
               this.cfw.add(89);
               this.cfw.addALoad(this.contextLocal);
               this.addScriptRuntimeInvoke("refGet", "(Lorg/mozilla/javascript/Ref;Lorg/mozilla/javascript/Context;)Ljava/lang/Object;");
            }

            this.generateExpression(var4, var1);
            this.cfw.addALoad(this.contextLocal);
            this.cfw.addALoad(this.variableObjectLocal);
            this.addScriptRuntimeInvoke(
               "refSet",
               "(Lorg/mozilla/javascript/Ref;Ljava/lang/Object;Lorg/mozilla/javascript/Context;Lorg/mozilla/javascript/Scriptable;)Ljava/lang/Object;"
            );
            break;
         case 70:
            this.generateExpression(var4, var1);
            this.cfw.addALoad(this.contextLocal);
            this.addScriptRuntimeInvoke("refDel", "(Lorg/mozilla/javascript/Ref;Lorg/mozilla/javascript/Context;)Ljava/lang/Object;");
            break;
         case 71:
            this.generateFunctionAndThisObj(var4, var1);
            var4 = var4.getNext();
            this.generateCallArgArray(var1, var4, false);
            this.cfw.addALoad(this.contextLocal);
            this.addScriptRuntimeInvoke(
               "callRef",
               "(Lorg/mozilla/javascript/Callable;Lorg/mozilla/javascript/Scriptable;[Ljava/lang/Object;Lorg/mozilla/javascript/Context;)Lorg/mozilla/javascript/Ref;"
            );
            break;
         case 72:
            String var33 = (String)var1.getProp(17);
            this.generateExpression(var4, var1);
            this.cfw.addPush(var33);
            this.cfw.addALoad(this.contextLocal);
            this.cfw.addALoad(this.variableObjectLocal);
            this.addScriptRuntimeInvoke(
               "specialRef",
               "(Ljava/lang/Object;Ljava/lang/String;Lorg/mozilla/javascript/Context;Lorg/mozilla/javascript/Scriptable;)Lorg/mozilla/javascript/Ref;"
            );
            break;
         case 73:
         case 169:
            this.generateYieldPoint(var1, true);
            break;
         case 74:
            this.visitStrictSetName(var1, var4);
            break;
         case 75:
            this.visitExponentiation(var1, var4, var2);
            break;
         case 76:
            this.generateExpression(var4, var1);
            this.cfw.addALoad(this.contextLocal);
            this.addScriptRuntimeInvoke("setDefaultNamespace", "(Ljava/lang/Object;Lorg/mozilla/javascript/Context;)Ljava/lang/Object;");
            break;
         case 77:
            this.generateExpression(var4, var1);
            this.cfw.addALoad(this.contextLocal);
            this.addScriptRuntimeInvoke("escapeAttributeValue", "(Ljava/lang/Object;Lorg/mozilla/javascript/Context;)Ljava/lang/String;");
            break;
         case 78:
            this.generateExpression(var4, var1);
            this.cfw.addALoad(this.contextLocal);
            this.addScriptRuntimeInvoke("escapeTextValue", "(Ljava/lang/Object;Lorg/mozilla/javascript/Context;)Ljava/lang/String;");
            break;
         case 79:
         case 80:
         case 81:
         case 82:
            int var32 = var1.getIntProp(16, 0);

            do {
               this.generateExpression(var4, var1);
               var4 = var4.getNext();
            } while (var4 != null);

            this.cfw.addALoad(this.contextLocal);
            String var40;
            String var42;
            switch (var3) {
               case 79:
                  var40 = "memberRef";
                  var42 = "(Ljava/lang/Object;Ljava/lang/Object;Lorg/mozilla/javascript/Context;I)Lorg/mozilla/javascript/Ref;";
                  break;
               case 80:
                  var40 = "memberRef";
                  var42 = "(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;Lorg/mozilla/javascript/Context;I)Lorg/mozilla/javascript/Ref;";
                  break;
               case 81:
                  var40 = "nameRef";
                  var42 = "(Ljava/lang/Object;Lorg/mozilla/javascript/Context;Lorg/mozilla/javascript/Scriptable;I)Lorg/mozilla/javascript/Ref;";
                  this.cfw.addALoad(this.variableObjectLocal);
                  break;
               case 82:
                  var40 = "nameRef";
                  var42 = "(Ljava/lang/Object;Ljava/lang/Object;Lorg/mozilla/javascript/Context;Lorg/mozilla/javascript/Scriptable;I)Lorg/mozilla/javascript/Ref;";
                  this.cfw.addALoad(this.variableObjectLocal);
                  break;
               default:
                  throw Kit.codeBug();
            }

            this.cfw.addPush(var32);
            this.addScriptRuntimeInvoke(var40, var42);
            break;
         case 83:
            byte[] var17 = var1.getBigInt().toByteArray();
            this.cfw.add(187, "java/math/BigInteger");
            this.cfw.add(89);
            this.cfw.addPush(var17.length);
            this.cfw.add(188, 8);

            for (int var31 = 0; var31 < var17.length; var31++) {
               this.cfw.add(89);
               this.cfw.addPush(var31);
               this.cfw.add(16, var17[var31]);
               this.cfw.add(84);
            }

            this.cfw.addInvoke(183, "java/math/BigInteger", "<init>", "([B)V");
            break;
         case 92:
            for (Node var16 = var4.getNext(); var16 != null; var16 = var16.getNext()) {
               this.generateExpression(var4, var1);
               this.cfw.add(87);
               var4 = var16;
            }

            this.generateExpression(var4, var1);
            break;
         case 106:
            Node var15 = var4.getNext();
            Node var30 = var15.getNext();
            this.generateExpression(var4, var1);
            this.addScriptRuntimeInvoke("toBoolean", "(Ljava/lang/Object;)Z");
            int var39 = this.cfw.acquireLabel();
            this.cfw.add(153, var39);
            short var8 = this.cfw.getStackTop();
            this.generateExpression(var15, var1);
            int var9 = this.cfw.acquireLabel();
            this.cfw.add(167, var9);
            this.cfw.markLabel(var39, var8);
            this.generateExpression(var30, var1);
            this.cfw.markLabel(var9);
            break;
         case 108:
         case 109:
            this.generateExpression(var4, var1);
            this.cfw.add(89);
            this.addScriptRuntimeInvoke("toBoolean", "(Ljava/lang/Object;)Z");
            int var14 = this.cfw.acquireLabel();
            if (var3 == 109) {
               this.cfw.add(153, var14);
            } else {
               this.cfw.add(154, var14);
            }

            this.cfw.add(87);
            this.generateExpression(var4.getNext(), var1);
            this.cfw.markLabel(var14);
            break;
         case 110:
         case 111:
            this.visitIncDec(var1);
            break;
         case 113:
            if (this.fnCurrent != null || var2.getType() != 140) {
               int var13 = var1.getExistingIntProp(1);
               OptFunctionNode var29 = OptFunctionNode.get(this.scriptOrFn, var13);
               int var38 = var29.fnode.getFunctionType();
               if (var38 != 2 && var38 != 4) {
                  throw Codegen.badTree();
               }

               this.visitFunction(var29, var38);
            }
            break;
         case 130:
            this.generateExpression(var4, var1);
            this.cfw.add(87);
            Codegen.pushUndefined(this.cfw);
            break;
         case 141:
            this.visitTypeofname(var1);
         case 142:
            break;
         case 150:
            this.visitDotQuery(var1, var4);
            break;
         case 153:
            int var5 = -1;
            if (var4.getType() == 40) {
               var5 = var4.getIntProp(8, -1);
            }

            if (var5 != -1) {
               var4.removeProp(8);
               this.generateExpression(var4, var1);
               var4.putIntProp(8, var5);
            } else {
               this.generateExpression(var4, var1);
               this.addDoubleWrap();
            }
            break;
         case 154:
            this.generateExpression(var4, var1);
            this.addObjectToDouble();
            break;
         case 159:
            this.visitSetConst(var1, var4);
            break;
         case 160:
            this.visitSetConstVar(var1, var4, true);
            break;
         case 161:
            Node var28 = var4.getNext();
            this.generateStatement(var4);
            this.generateExpression(var28, var1);
            break;
         case 163:
            Node var6 = var4.getNext();
            Node var7 = var6.getNext();
            this.generateStatement(var4);
            this.generateExpression(var6.getFirstChild(), var6);
            this.generateStatement(var7);
            break;
         case 170:
            this.visitTemplateLiteral(var1);
      }
   }

   private Node findNestedYield(Node var1) {
      for (Node var2 = var1.getFirstChild(); var2 != null; var2 = var2.getNext()) {
         if (var2.getType() == 73 || var2.getType() == 169) {
            return var2;
         }

         Node var3 = this.findNestedYield(var2);
         if (var3 != null) {
            return var3;
         }
      }

      return null;
   }

   private void generateYieldPoint(Node var1, boolean var2) {
      if (this.unnestedYields.containsKey(var1)) {
         if (var2) {
            this.cfw.addALoad(this.variableObjectLocal);
            this.cfw.addLoadConstant(this.unnestedYields.get(var1));
            this.cfw.addALoad(this.contextLocal);
            this.cfw.addALoad(this.variableObjectLocal);
            this.addScriptRuntimeInvoke(
               "getObjectPropNoWarn",
               "(Ljava/lang/Object;Ljava/lang/String;Lorg/mozilla/javascript/Context;Lorg/mozilla/javascript/Scriptable;)Ljava/lang/Object;"
            );
         }
      } else {
         Node var3 = this.findNestedYield(var1);
         if (var3 != null) {
            this.generateYieldPoint(var3, true);
            String var4 = "__nested__yield__" + this.unnestedYieldCount;
            this.unnestedYieldCount++;
            this.cfw.addALoad(this.variableObjectLocal);
            this.cfw.add(95);
            this.cfw.addLoadConstant(var4);
            this.cfw.add(95);
            this.cfw.addALoad(this.contextLocal);
            this.addScriptRuntimeInvoke(
               "setObjectProp", "(Lorg/mozilla/javascript/Scriptable;Ljava/lang/String;Ljava/lang/Object;Lorg/mozilla/javascript/Context;)Ljava/lang/Object;"
            );
            this.cfw.add(87);
            this.unnestedYields.put(var3, var4);
         }

         this.generateLocalYieldPoint(var1, var2);
      }
   }

   private void generateLocalYieldPoint(Node var1, boolean var2) {
      short var3 = this.cfw.getStackTop();
      this.maxStack = this.maxStack > var3 ? this.maxStack : var3;
      if (var3 != 0) {
         this.generateGetGeneratorStackState();

         for (int var4 = 0; var4 < var3; var4++) {
            this.cfw.add(90);
            this.cfw.add(95);
            this.cfw.addLoadConstant(var4);
            this.cfw.add(95);
            this.cfw.add(83);
         }

         this.cfw.add(87);
      }

      Node var8 = var1.getFirstChild();
      if (var8 != null) {
         this.generateExpression(var8, var1);
      } else {
         Codegen.pushUndefined(this.cfw);
      }

      if (var1.getType() == 169) {
         this.cfw.add(187, "org/mozilla/javascript/ES6Generator$YieldStarResult");
         this.cfw.add(90);
         this.cfw.add(95);
         this.cfw.addInvoke(183, "org/mozilla/javascript/ES6Generator$YieldStarResult", "<init>", "(Ljava/lang/Object;)V");
      }

      int var5 = this.getNextGeneratorState(var1);
      this.generateSetGeneratorResumptionPoint(var5);
      boolean var6 = this.generateSaveLocals(var1);
      this.cfw.add(176);
      this.generateCheckForThrowOrClose(this.getTargetLabel(var1), var6, var5);
      if (var3 != 0) {
         this.generateGetGeneratorStackState();

         for (int var7 = var3 - 1; var7 >= 0; var7--) {
            this.cfw.add(89);
            this.cfw.addLoadConstant(var7);
            this.cfw.add(50);
            this.cfw.add(95);
         }

         this.cfw.add(87);
      }

      if (var2) {
         this.cfw.addALoad(this.argsLocal);
      }
   }

   private void generateCheckForThrowOrClose(int var1, boolean var2, int var3) {
      int var4 = this.cfw.acquireLabel();
      int var5 = this.cfw.acquireLabel();
      this.cfw.markLabel(var4);
      this.cfw.addALoad(this.argsLocal);
      this.generateThrowJavaScriptException();
      this.cfw.markLabel(var5);
      this.cfw.addALoad(this.argsLocal);
      this.cfw.add(192, "java/lang/Throwable");
      this.cfw.add(191);
      if (var1 != -1) {
         this.cfw.markLabel(var1);
      }

      if (!var2) {
         this.cfw.markTableSwitchCase(this.generatorSwitch, var3);
      }

      this.cfw.addILoad(this.operationLocal);
      this.cfw.addLoadConstant(2);
      this.cfw.add(159, var5);
      this.cfw.addILoad(this.operationLocal);
      this.cfw.addLoadConstant(1);
      this.cfw.add(159, var4);
   }

   private void visitTemplateLiteral(Node var1) {
      int var2 = var1.getExistingIntProp(28);
      this.cfw.addALoad(this.contextLocal);
      this.cfw.addALoad(this.variableObjectLocal);
      this.cfw.add(178, this.codegen.mainClassName, this.codegen.getTemplateLiteralName(this.scriptOrFn), "[Ljava/lang/Object;");
      this.cfw.addPush(var2);
      this.cfw
         .addInvoke(
            184,
            "org/mozilla/javascript/ScriptRuntime",
            "getTemplateLiteralCallSite",
            "(Lorg/mozilla/javascript/Context;Lorg/mozilla/javascript/Scriptable;[Ljava/lang/Object;I)Lorg/mozilla/javascript/Scriptable;"
         );
   }

   private void generateIfJump(Node var1, Node var2, int var3, int var4) {
      int var5 = var1.getType();
      Node var6 = var1.getFirstChild();
      switch (var5) {
         case 12:
         case 13:
         case 46:
         case 47:
            this.visitIfJumpEqOp(var1, var6, var3, var4);
            break;
         case 14:
         case 15:
         case 16:
         case 17:
         case 52:
         case 53:
            this.visitIfJumpRelOp(var1, var6, var3, var4);
            break;
         case 26:
            this.generateIfJump(var6, var1, var4, var3);
            break;
         case 108:
         case 109:
            int var7 = this.cfw.acquireLabel();
            if (var5 == 109) {
               this.generateIfJump(var6, var1, var7, var4);
            } else {
               this.generateIfJump(var6, var1, var3, var7);
            }

            this.cfw.markLabel(var7);
            var6 = var6.getNext();
            this.generateIfJump(var6, var1, var3, var4);
            break;
         default:
            this.generateExpression(var1, var2);
            this.addScriptRuntimeInvoke("toBoolean", "(Ljava/lang/Object;)Z");
            this.cfw.add(154, var3);
            this.cfw.add(167, var4);
      }
   }

   private void visitFunction(OptFunctionNode var1, int var2) {
      int var3 = this.codegen.getIndex(var1.fnode);
      this.cfw.add(187, this.codegen.mainClassName);
      this.cfw.add(89);
      this.cfw.addALoad(this.variableObjectLocal);
      this.cfw.addALoad(this.contextLocal);
      this.cfw.addPush(var3);
      this.cfw.addInvoke(183, this.codegen.mainClassName, "<init>", "(Lorg/mozilla/javascript/Scriptable;Lorg/mozilla/javascript/Context;I)V");
      if (var2 == 4) {
         this.cfw.addALoad(this.contextLocal);
         this.cfw.addALoad(this.variableObjectLocal);
         this.cfw.addALoad(this.thisObjLocal);
         this.addOptRuntimeInvoke(
            "bindThis",
            "(Lorg/mozilla/javascript/NativeFunction;Lorg/mozilla/javascript/Context;Lorg/mozilla/javascript/Scriptable;Lorg/mozilla/javascript/Scriptable;)Lorg/mozilla/javascript/Function;"
         );
      }

      if (var2 != 2 && var2 != 4) {
         this.cfw.addPush(var2);
         this.cfw.addALoad(this.variableObjectLocal);
         this.cfw.addALoad(this.contextLocal);
         this.addOptRuntimeInvoke(
            "initFunction", "(Lorg/mozilla/javascript/NativeFunction;ILorg/mozilla/javascript/Scriptable;Lorg/mozilla/javascript/Context;)V"
         );
      }
   }

   private int getTargetLabel(Node var1) {
      int var2 = var1.labelId();
      if (var2 == -1) {
         var2 = this.cfw.acquireLabel();
         var1.labelId(var2);
      }

      return var2;
   }

   private void visitGoto(Jump var1, int var2, Node var3) {
      Node var4 = var1.target;
      if (var2 != 6 && var2 != 7) {
         if (var2 == 139) {
            if (this.isGenerator) {
               this.addGotoWithReturn(var4);
            } else {
               this.inlineFinally(var4);
            }
         } else {
            this.addGoto(var4, 167);
         }
      } else {
         if (var3 == null) {
            throw Codegen.badTree();
         }

         int var5 = this.getTargetLabel(var4);
         int var6 = this.cfw.acquireLabel();
         if (var2 == 6) {
            this.generateIfJump(var3, var1, var5, var6);
         } else {
            this.generateIfJump(var3, var1, var6, var5);
         }

         this.cfw.markLabel(var6);
      }
   }

   private void addGotoWithReturn(Node var1) {
      BodyCodegen.FinallyReturnPoint var2 = this.finallys.get(var1);
      this.cfw.addLoadConstant(var2.jsrPoints.size());
      this.addGoto(var1, 167);
      this.cfw.add(87);
      int var3 = this.cfw.acquireLabel();
      this.cfw.markLabel(var3);
      var2.jsrPoints.add(var3);
   }

   private void generateArrayLiteralFactory(Node var1, int var2) {
      String var3 = this.codegen.getBodyMethodName(this.scriptOrFn) + "_literal" + var2;
      this.initBodyGeneration();
      this.argsLocal = this.firstFreeLocal++;
      this.localsMax = this.firstFreeLocal;
      this.cfw
         .startMethod(
            var3,
            "(Lorg/mozilla/javascript/Context;Lorg/mozilla/javascript/Scriptable;Lorg/mozilla/javascript/Scriptable;[Ljava/lang/Object;)Lorg/mozilla/javascript/Scriptable;",
            (short)2
         );
      this.visitArrayLiteral(var1, var1.getFirstChild(), true);
      this.cfw.add(176);
      this.cfw.stopMethod((short)(this.localsMax + 1));
   }

   private void generateObjectLiteralFactory(Node var1, int var2) {
      String var3 = this.codegen.getBodyMethodName(this.scriptOrFn) + "_literal" + var2;
      this.initBodyGeneration();
      this.argsLocal = this.firstFreeLocal++;
      this.localsMax = this.firstFreeLocal;
      this.cfw
         .startMethod(
            var3,
            "(Lorg/mozilla/javascript/Context;Lorg/mozilla/javascript/Scriptable;Lorg/mozilla/javascript/Scriptable;[Ljava/lang/Object;)Lorg/mozilla/javascript/Scriptable;",
            (short)2
         );
      this.visitObjectLiteral(var1, var1.getFirstChild(), true);
      this.cfw.add(176);
      this.cfw.stopMethod((short)(this.localsMax + 1));
   }

   private void visitArrayLiteral(Node var1, Node var2, boolean var3) {
      int var4 = 0;

      for (Node var5 = var2; var5 != null; var5 = var5.getNext()) {
         var4++;
      }

      if (!var3 && (var4 > 10 || this.cfw.getCurrentCodeOffset() > 30000) && !this.hasVarsInRegs && !this.isGenerator && !this.inLocalBlock) {
         if (this.literals == null) {
            this.literals = new LinkedList<>();
         }

         this.literals.add(var1);
         String var10 = this.codegen.getBodyMethodName(this.scriptOrFn) + "_literal" + this.literals.size();
         this.cfw.addALoad(this.funObjLocal);
         this.cfw.addALoad(this.contextLocal);
         this.cfw.addALoad(this.variableObjectLocal);
         this.cfw.addALoad(this.thisObjLocal);
         this.cfw.addALoad(this.argsLocal);
         this.cfw
            .addInvoke(
               182,
               this.codegen.mainClassName,
               var10,
               "(Lorg/mozilla/javascript/Context;Lorg/mozilla/javascript/Scriptable;Lorg/mozilla/javascript/Scriptable;[Ljava/lang/Object;)Lorg/mozilla/javascript/Scriptable;"
            );
      } else {
         if (this.isGenerator) {
            for (int var6 = 0; var6 != var4; var6++) {
               this.generateExpression(var2, var1);
               var2 = var2.getNext();
            }

            this.addNewObjectArray(var4);

            for (int var7 = 0; var7 != var4; var7++) {
               this.cfw.add(90);
               this.cfw.add(95);
               this.cfw.addPush(var4 - var7 - 1);
               this.cfw.add(95);
               this.cfw.add(83);
            }
         } else {
            this.addNewObjectArray(var4);

            for (int var8 = 0; var8 != var4; var8++) {
               this.cfw.add(89);
               this.cfw.addPush(var8);
               this.generateExpression(var2, var1);
               this.cfw.add(83);
               var2 = var2.getNext();
            }
         }

         int[] var9 = (int[])var1.getProp(11);
         if (var9 == null) {
            this.cfw.add(1);
            this.cfw.add(3);
         } else {
            this.cfw.addPush(OptRuntime.encodeIntArray(var9));
            this.cfw.addPush(var9.length);
         }

         this.cfw.addALoad(this.contextLocal);
         this.cfw.addALoad(this.variableObjectLocal);
         this.addOptRuntimeInvoke(
            "newArrayLiteral",
            "([Ljava/lang/Object;Ljava/lang/String;ILorg/mozilla/javascript/Context;Lorg/mozilla/javascript/Scriptable;)Lorg/mozilla/javascript/Scriptable;"
         );
      }
   }

   private void addLoadPropertyIds(Object[] var1, int var2) {
      this.addNewObjectArray(var2);

      for (int var3 = 0; var3 != var2; var3++) {
         this.cfw.add(89);
         this.cfw.addPush(var3);
         Object var4 = var1[var3];
         if (var4 instanceof String) {
            this.cfw.addPush((String)var4);
         } else {
            this.cfw.addPush((Integer)var4);
            this.addScriptRuntimeInvoke("wrapInt", "(I)Ljava/lang/Integer;");
         }

         this.cfw.add(83);
      }
   }

   private void addLoadPropertyValues(Node var1, Node var2, int var3) {
      if (this.isGenerator) {
         for (int var4 = 0; var4 != var3; var4++) {
            int var5 = var2.getType();
            if (var5 != 155 && var5 != 156 && var5 != 167) {
               this.generateExpression(var2, var1);
            } else {
               this.generateExpression(var2.getFirstChild(), var1);
            }

            var2 = var2.getNext();
         }

         this.addNewObjectArray(var3);

         for (int var7 = 0; var7 != var3; var7++) {
            this.cfw.add(90);
            this.cfw.add(95);
            this.cfw.addPush(var3 - var7 - 1);
            this.cfw.add(95);
            this.cfw.add(83);
         }
      } else {
         this.addNewObjectArray(var3);
         Node var8 = var2;

         for (int var9 = 0; var9 != var3; var9++) {
            this.cfw.add(89);
            this.cfw.addPush(var9);
            int var6 = var8.getType();
            if (var6 != 155 && var6 != 156 && var6 != 167) {
               this.generateExpression(var8, var1);
            } else {
               this.generateExpression(var8.getFirstChild(), var1);
            }

            this.cfw.add(83);
            var8 = var8.getNext();
         }
      }
   }

   private void visitObjectLiteral(Node var1, Node var2, boolean var3) {
      Object[] var4 = (Object[])var1.getProp(12);
      int var5 = var4 == null ? 0 : var4.length;
      if (!var3 && (var5 > 10 || this.cfw.getCurrentCodeOffset() > 30000) && !this.hasVarsInRegs && !this.isGenerator && !this.inLocalBlock) {
         if (this.literals == null) {
            this.literals = new LinkedList<>();
         }

         this.literals.add(var1);
         String var10 = this.codegen.getBodyMethodName(this.scriptOrFn) + "_literal" + this.literals.size();
         this.cfw.addALoad(this.funObjLocal);
         this.cfw.addALoad(this.contextLocal);
         this.cfw.addALoad(this.variableObjectLocal);
         this.cfw.addALoad(this.thisObjLocal);
         this.cfw.addALoad(this.argsLocal);
         this.cfw
            .addInvoke(
               182,
               this.codegen.mainClassName,
               var10,
               "(Lorg/mozilla/javascript/Context;Lorg/mozilla/javascript/Scriptable;Lorg/mozilla/javascript/Scriptable;[Ljava/lang/Object;)Lorg/mozilla/javascript/Scriptable;"
            );
      } else {
         if (this.isGenerator) {
            this.addLoadPropertyValues(var1, var2, var5);
            this.addLoadPropertyIds(var4, var5);
            this.cfw.add(95);
         } else {
            this.addLoadPropertyIds(var4, var5);
            this.addLoadPropertyValues(var1, var2, var5);
         }

         boolean var6 = false;
         Node var7 = var2;

         for (int var8 = 0; var8 != var5; var8++) {
            int var9 = var7.getType();
            if (var9 == 155 || var9 == 156) {
               var6 = true;
               break;
            }

            var7 = var7.getNext();
         }

         if (var6) {
            this.cfw.addPush(var5);
            this.cfw.add(188, 10);
            var7 = var2;

            for (int var12 = 0; var12 != var5; var12++) {
               this.cfw.add(89);
               this.cfw.addPush(var12);
               int var13 = var7.getType();
               if (var13 == 155) {
                  this.cfw.add(2);
               } else if (var13 == 156) {
                  this.cfw.add(4);
               } else {
                  this.cfw.add(3);
               }

               this.cfw.add(79);
               var7 = var7.getNext();
            }
         } else {
            this.cfw.add(1);
         }

         this.cfw.addALoad(this.contextLocal);
         this.cfw.addALoad(this.variableObjectLocal);
         this.addScriptRuntimeInvoke(
            "newObjectLiteral",
            "([Ljava/lang/Object;[Ljava/lang/Object;[ILorg/mozilla/javascript/Context;Lorg/mozilla/javascript/Scriptable;)Lorg/mozilla/javascript/Scriptable;"
         );
      }
   }

   private void visitSpecialCall(Node var1, int var2, int var3, Node var4) {
      this.cfw.addALoad(this.contextLocal);
      if (var2 == 30) {
         this.generateExpression(var4, var1);
      } else {
         this.generateFunctionAndThisObj(var4, var1);
      }

      var4 = var4.getNext();
      this.generateCallArgArray(var1, var4, false);
      String var5;
      String var6;
      if (var2 == 30) {
         var5 = "newObjectSpecial";
         var6 = "(Lorg/mozilla/javascript/Context;Ljava/lang/Object;[Ljava/lang/Object;Lorg/mozilla/javascript/Scriptable;Lorg/mozilla/javascript/Scriptable;I)Ljava/lang/Object;";
         this.cfw.addALoad(this.variableObjectLocal);
         this.cfw.addALoad(this.thisObjLocal);
         this.cfw.addPush(var3);
      } else {
         var5 = "callSpecial";
         var6 = "(Lorg/mozilla/javascript/Context;Lorg/mozilla/javascript/Callable;Lorg/mozilla/javascript/Scriptable;[Ljava/lang/Object;Lorg/mozilla/javascript/Scriptable;Lorg/mozilla/javascript/Scriptable;ILjava/lang/String;I)Ljava/lang/Object;";
         this.cfw.addALoad(this.variableObjectLocal);
         this.cfw.addALoad(this.thisObjLocal);
         this.cfw.addPush(var3);
         String var7 = this.scriptOrFn.getSourceName();
         this.cfw.addPush(var7 == null ? "" : var7);
         this.cfw.addPush(this.itsLineNumber);
      }

      this.addOptRuntimeInvoke(var5, var6);
   }

   private void visitStandardCall(Node var1, Node var2) {
      if (var1.getType() != 38) {
         throw Codegen.badTree();
      }

      Node var3 = var2.getNext();
      int var4 = var2.getType();
      String var5;
      String var6;
      if (var3 == null) {
         if (var4 == 39) {
            String var7 = var2.getString();
            this.cfw.addPush(var7);
            var5 = "callName0";
            var6 = "(Ljava/lang/String;Lorg/mozilla/javascript/Context;Lorg/mozilla/javascript/Scriptable;)Ljava/lang/Object;";
         } else if (var4 == 33) {
            Node var10 = var2.getFirstChild();
            this.generateExpression(var10, var1);
            Node var8 = var10.getNext();
            String var9 = var8.getString();
            this.cfw.addPush(var9);
            var5 = "callProp0";
            var6 = "(Ljava/lang/Object;Ljava/lang/String;Lorg/mozilla/javascript/Context;Lorg/mozilla/javascript/Scriptable;)Ljava/lang/Object;";
         } else {
            if (var4 == 34) {
               throw Kit.codeBug();
            }

            this.generateFunctionAndThisObj(var2, var1);
            var5 = "call0";
            var6 = "(Lorg/mozilla/javascript/Callable;Lorg/mozilla/javascript/Scriptable;Lorg/mozilla/javascript/Context;Lorg/mozilla/javascript/Scriptable;)Ljava/lang/Object;";
         }
      } else if (var4 == 39) {
         String var11 = var2.getString();
         this.generateCallArgArray(var1, var3, false);
         this.cfw.addPush(var11);
         var5 = "callName";
         var6 = "([Ljava/lang/Object;Ljava/lang/String;Lorg/mozilla/javascript/Context;Lorg/mozilla/javascript/Scriptable;)Ljava/lang/Object;";
      } else {
         int var12 = 0;

         for (Node var13 = var3; var13 != null; var13 = var13.getNext()) {
            var12++;
         }

         this.generateFunctionAndThisObj(var2, var1);
         if (var12 == 1) {
            this.generateExpression(var3, var1);
            var5 = "call1";
            var6 = "(Lorg/mozilla/javascript/Callable;Lorg/mozilla/javascript/Scriptable;Ljava/lang/Object;Lorg/mozilla/javascript/Context;Lorg/mozilla/javascript/Scriptable;)Ljava/lang/Object;";
         } else if (var12 == 2) {
            this.generateExpression(var3, var1);
            this.generateExpression(var3.getNext(), var1);
            var5 = "call2";
            var6 = "(Lorg/mozilla/javascript/Callable;Lorg/mozilla/javascript/Scriptable;Ljava/lang/Object;Ljava/lang/Object;Lorg/mozilla/javascript/Context;Lorg/mozilla/javascript/Scriptable;)Ljava/lang/Object;";
         } else {
            this.generateCallArgArray(var1, var3, false);
            var5 = "callN";
            var6 = "(Lorg/mozilla/javascript/Callable;Lorg/mozilla/javascript/Scriptable;[Ljava/lang/Object;Lorg/mozilla/javascript/Context;Lorg/mozilla/javascript/Scriptable;)Ljava/lang/Object;";
         }
      }

      this.cfw.addALoad(this.contextLocal);
      this.cfw.addALoad(this.variableObjectLocal);
      this.addOptRuntimeInvoke(var5, var6);
   }

   private void visitStandardNew(Node var1, Node var2) {
      if (var1.getType() != 30) {
         throw Codegen.badTree();
      }

      Node var3 = var2.getNext();
      this.generateExpression(var2, var1);
      this.cfw.addALoad(this.contextLocal);
      this.cfw.addALoad(this.variableObjectLocal);
      this.generateCallArgArray(var1, var3, false);
      this.addScriptRuntimeInvoke(
         "newObject",
         "(Ljava/lang/Object;Lorg/mozilla/javascript/Context;Lorg/mozilla/javascript/Scriptable;[Ljava/lang/Object;)Lorg/mozilla/javascript/Scriptable;"
      );
   }

   private void visitOptimizedCall(Node var1, OptFunctionNode var2, int var3, Node var4) {
      Node var5 = var4.getNext();
      String var6 = this.codegen.mainClassName;
      short var7 = 0;
      if (var3 == 30) {
         this.generateExpression(var4, var1);
      } else {
         this.generateFunctionAndThisObj(var4, var1);
         var7 = this.getNewWordLocal();
         this.cfw.addAStore(var7);
      }

      int var8 = this.cfw.acquireLabel();
      int var9 = this.cfw.acquireLabel();
      this.cfw.add(89);
      this.cfw.add(193, var6);
      this.cfw.add(153, var9);
      this.cfw.add(192, var6);
      this.cfw.add(89);
      this.cfw.add(180, var6, "_id", "I");
      this.cfw.addPush(this.codegen.getIndex(var2.fnode));
      this.cfw.add(160, var9);
      this.cfw.addALoad(this.contextLocal);
      this.cfw.addALoad(this.variableObjectLocal);
      if (var3 == 30) {
         this.cfw.add(1);
      } else {
         this.cfw.addALoad(var7);
      }

      for (Node var10 = var5; var10 != null; var10 = var10.getNext()) {
         int var11 = this.nodeIsDirectCallParameter(var10);
         if (var11 >= 0) {
            this.cfw.addALoad(var11);
            this.cfw.addDLoad(var11 + 1);
         } else if (var10.getIntProp(8, -1) == 0) {
            this.cfw.add(178, "java/lang/Void", "TYPE", "Ljava/lang/Class;");
            this.generateExpression(var10, var1);
         } else {
            this.generateExpression(var10, var1);
            this.cfw.addPush(0.0);
         }
      }

      this.cfw.add(178, "org/mozilla/javascript/ScriptRuntime", "emptyArgs", "[Ljava/lang/Object;");
      this.cfw
         .addInvoke(
            184,
            this.codegen.mainClassName,
            var3 == 30 ? this.codegen.getDirectCtorName(var2.fnode) : this.codegen.getBodyMethodName(var2.fnode),
            this.codegen.getBodyMethodSignature(var2.fnode)
         );
      this.cfw.add(167, var8);
      this.cfw.markLabel(var9);
      this.cfw.addALoad(this.contextLocal);
      this.cfw.addALoad(this.variableObjectLocal);
      if (var3 != 30) {
         this.cfw.addALoad(var7);
         this.releaseWordLocal(var7);
      }

      this.generateCallArgArray(var1, var5, true);
      if (var3 == 30) {
         this.addScriptRuntimeInvoke(
            "newObject",
            "(Ljava/lang/Object;Lorg/mozilla/javascript/Context;Lorg/mozilla/javascript/Scriptable;[Ljava/lang/Object;)Lorg/mozilla/javascript/Scriptable;"
         );
      } else {
         this.cfw
            .addInvoke(
               185,
               "org/mozilla/javascript/Callable",
               "call",
               "(Lorg/mozilla/javascript/Context;Lorg/mozilla/javascript/Scriptable;Lorg/mozilla/javascript/Scriptable;[Ljava/lang/Object;)Ljava/lang/Object;"
            );
      }

      this.cfw.markLabel(var8);
   }

   private void generateCallArgArray(Node var1, Node var2, boolean var3) {
      int var4 = 0;

      for (Node var5 = var2; var5 != null; var5 = var5.getNext()) {
         var4++;
      }

      if (var4 == 1 && this.itsOneArgArray >= 0) {
         this.cfw.addALoad(this.itsOneArgArray);
      } else {
         this.addNewObjectArray(var4);
      }

      for (int var8 = 0; var8 != var4; var8++) {
         if (!this.isGenerator) {
            this.cfw.add(89);
            this.cfw.addPush(var8);
         }

         if (!var3) {
            this.generateExpression(var2, var1);
         } else {
            int var6 = this.nodeIsDirectCallParameter(var2);
            if (var6 >= 0) {
               this.dcpLoadAsObject(var6);
            } else {
               this.generateExpression(var2, var1);
               int var7 = var2.getIntProp(8, -1);
               if (var7 == 0) {
                  this.addDoubleWrap();
               }
            }
         }

         if (this.isGenerator) {
            short var9 = this.getNewWordLocal();
            this.cfw.addAStore(var9);
            this.cfw.add(192, "[Ljava/lang/Object;");
            this.cfw.add(89);
            this.cfw.addPush(var8);
            this.cfw.addALoad(var9);
            this.releaseWordLocal(var9);
         }

         this.cfw.add(83);
         var2 = var2.getNext();
      }
   }

   private void generateFunctionAndThisObj(Node var1, Node var2) {
      int var3 = var1.getType();
      switch (var1.getType()) {
         case 33:
         case 36:
            Node var7 = var1.getFirstChild();
            this.generateExpression(var7, var1);
            Node var5 = var7.getNext();
            if (var3 == 33) {
               String var6 = var5.getString();
               this.cfw.addPush(var6);
               this.cfw.addALoad(this.contextLocal);
               this.cfw.addALoad(this.variableObjectLocal);
               this.addScriptRuntimeInvoke(
                  "getPropFunctionAndThis",
                  "(Ljava/lang/Object;Ljava/lang/String;Lorg/mozilla/javascript/Context;Lorg/mozilla/javascript/Scriptable;)Lorg/mozilla/javascript/Callable;"
               );
            } else {
               this.generateExpression(var5, var1);
               if (var1.getIntProp(8, -1) != -1) {
                  this.addDoubleWrap();
               }

               this.cfw.addALoad(this.contextLocal);
               this.cfw.addALoad(this.variableObjectLocal);
               this.addScriptRuntimeInvoke(
                  "getElemFunctionAndThis",
                  "(Ljava/lang/Object;Ljava/lang/Object;Lorg/mozilla/javascript/Context;Lorg/mozilla/javascript/Scriptable;)Lorg/mozilla/javascript/Callable;"
               );
            }
            break;
         case 34:
            throw Kit.codeBug();
         case 35:
         case 37:
         case 38:
         default:
            this.generateExpression(var1, var2);
            this.cfw.addALoad(this.contextLocal);
            this.addScriptRuntimeInvoke("getValueFunctionAndThis", "(Ljava/lang/Object;Lorg/mozilla/javascript/Context;)Lorg/mozilla/javascript/Callable;");
            break;
         case 39:
            String var4 = var1.getString();
            this.cfw.addPush(var4);
            this.cfw.addALoad(this.contextLocal);
            this.cfw.addALoad(this.variableObjectLocal);
            this.addScriptRuntimeInvoke(
               "getNameFunctionAndThis",
               "(Ljava/lang/String;Lorg/mozilla/javascript/Context;Lorg/mozilla/javascript/Scriptable;)Lorg/mozilla/javascript/Callable;"
            );
      }

      this.cfw.addALoad(this.contextLocal);
      this.addScriptRuntimeInvoke("lastStoredScriptable", "(Lorg/mozilla/javascript/Context;)Lorg/mozilla/javascript/Scriptable;");
   }

   private void updateLineNumber(Node var1) {
      this.itsLineNumber = var1.getLineno();
      if (this.itsLineNumber != -1) {
         this.cfw.addLineNumberEntry((short)this.itsLineNumber);
      }
   }

   private void visitTryCatchFinally(Jump var1, Node var2) {
      short var3 = this.getNewWordLocal();
      this.cfw.addALoad(this.variableObjectLocal);
      this.cfw.addAStore(var3);
      int var4 = this.cfw.acquireLabel();
      this.cfw.markLabel(var4, (short)0);
      Node var5 = var1.target;
      Node var6 = var1.getFinally();
      int[] var7 = new int[5];
      this.exceptionManager.pushExceptionInfo(var1);
      if (var5 != null) {
         var7[0] = this.cfw.acquireLabel();
         var7[1] = this.cfw.acquireLabel();
         var7[2] = this.cfw.acquireLabel();
         Context var8 = Context.getCurrentContext();
         if (var8 != null && var8.hasFeature(13)) {
            var7[3] = this.cfw.acquireLabel();
         }
      }

      if (var6 != null) {
         var7[4] = this.cfw.acquireLabel();
      }

      this.exceptionManager.setHandlers(var7, var4);
      if (this.isGenerator && var6 != null) {
         BodyCodegen.FinallyReturnPoint var13 = new BodyCodegen.FinallyReturnPoint();
         if (this.finallys == null) {
            this.finallys = new HashMap<>();
         }

         this.finallys.put(var6, var13);
         this.finallys.put(var6.getNext(), var13);
      }

      while (var2 != null) {
         if (var2 == var5) {
            int var14 = this.getTargetLabel(var5);
            this.exceptionManager.removeHandler(0, var14);
            this.exceptionManager.removeHandler(1, var14);
            this.exceptionManager.removeHandler(2, var14);
            this.exceptionManager.removeHandler(3, var14);
         }

         this.generateStatement(var2);
         var2 = var2.getNext();
      }

      int var15 = this.cfw.acquireLabel();
      this.cfw.add(167, var15);
      int var9 = getLocalBlockRegister(var1);
      if (var5 != null) {
         int var10 = var5.labelId();
         this.generateCatchBlock(0, var3, var10, var9, var7[0]);
         this.generateCatchBlock(1, var3, var10, var9, var7[1]);
         this.generateCatchBlock(2, var3, var10, var9, var7[2]);
         Context var11 = Context.getCurrentContext();
         if (var11 != null && var11.hasFeature(13)) {
            this.generateCatchBlock(3, var3, var10, var9, var7[3]);
         }
      }

      if (var6 != null) {
         int var16 = this.cfw.acquireLabel();
         int var17 = this.cfw.acquireLabel();
         this.cfw.markHandler(var16);
         if (!this.isGenerator) {
            this.cfw.markLabel(var7[4]);
         }

         this.cfw.addAStore(var9);
         this.cfw.addALoad(var3);
         this.cfw.addAStore(this.variableObjectLocal);
         int var12 = var6.labelId();
         if (this.isGenerator) {
            this.addGotoWithReturn(var6);
         } else {
            this.inlineFinally(var6, var7[4], var17);
         }

         this.cfw.addALoad(var9);
         if (this.isGenerator) {
            this.cfw.add(192, "java/lang/Throwable");
         }

         this.cfw.add(191);
         this.cfw.markLabel(var17);
         if (this.isGenerator) {
            this.cfw.addExceptionHandler(var4, var12, var16, null);
         }
      }

      this.releaseWordLocal(var3);
      this.cfw.markLabel(var15);
      if (!this.isGenerator) {
         this.exceptionManager.popExceptionInfo();
      }
   }

   private void generateCatchBlock(int var1, short var2, int var3, int var4, int var5) {
      if (var5 == 0) {
         var5 = this.cfw.acquireLabel();
      }

      this.cfw.markHandler(var5);
      this.cfw.addAStore(var4);
      this.cfw.addALoad(var2);
      this.cfw.addAStore(this.variableObjectLocal);
      this.cfw.add(167, var3);
   }

   private static String exceptionTypeToName(int var0) {
      if (var0 == 0) {
         return "org/mozilla/javascript/JavaScriptException";
      } else if (var0 == 1) {
         return "org/mozilla/javascript/EvaluatorException";
      } else if (var0 == 2) {
         return "org/mozilla/javascript/EcmaError";
      } else if (var0 == 3) {
         return "java/lang/Throwable";
      } else if (var0 == 4) {
         return null;
      } else {
         throw Kit.codeBug();
      }
   }

   private void inlineFinally(Node var1, int var2, int var3) {
      Node var4 = getFinallyAtTarget(var1);
      var4.resetTargets();
      Node var5 = var4.getFirstChild();
      this.exceptionManager.markInlineFinallyStart(var4, var2);

      while (var5 != null) {
         this.generateStatement(var5);
         var5 = var5.getNext();
      }

      this.exceptionManager.markInlineFinallyEnd(var4, var3);
   }

   private void inlineFinally(Node var1) {
      int var2 = this.cfw.acquireLabel();
      int var3 = this.cfw.acquireLabel();
      this.cfw.markLabel(var2);
      this.inlineFinally(var1, var2, var3);
      this.cfw.markLabel(var3);
   }

   private static Node getFinallyAtTarget(Node var0) {
      if (var0 == null) {
         return null;
      }

      if (var0.getType() == 129) {
         return var0;
      }

      if (var0.getType() == 135) {
         Node var1 = var0.getNext();
         if (var1 != null && var1.getType() == 129) {
            return var1;
         }
      }

      throw Kit.codeBug("bad finally target");
   }

   private boolean generateSaveLocals(Node var1) {
      int var2 = 0;

      for (int var3 = 0; var3 < this.firstFreeLocal; var3++) {
         if (this.locals[var3] != 0) {
            var2++;
         }
      }

      if (var2 == 0) {
         ((FunctionNode)this.scriptOrFn).addLiveLocals(var1, null);
         return false;
      }

      this.maxLocals = this.maxLocals > var2 ? this.maxLocals : var2;
      int[] var6 = new int[var2];
      int var4 = 0;

      for (int var5 = 0; var5 < this.firstFreeLocal; var5++) {
         if (this.locals[var5] != 0) {
            var6[var4] = var5;
            var4++;
         }
      }

      ((FunctionNode)this.scriptOrFn).addLiveLocals(var1, var6);
      this.generateGetGeneratorLocalsState();

      for (int var7 = 0; var7 < var2; var7++) {
         this.cfw.add(89);
         this.cfw.addLoadConstant(var7);
         this.cfw.addALoad(var6[var7]);
         this.cfw.add(83);
      }

      this.cfw.add(87);
      return true;
   }

   private void visitSwitch(Jump var1, Node var2) {
      this.generateExpression(var2, var1);
      short var3 = this.getNewWordLocal();
      this.cfw.addAStore(var3);

      for (Jump var4 = (Jump)var2.getNext(); var4 != null; var4 = (Jump)var4.getNext()) {
         if (var4.getType() != 119) {
            throw Codegen.badTree();
         }

         Node var5 = var4.getFirstChild();
         this.generateExpression(var5, var4);
         this.cfw.addALoad(var3);
         this.addScriptRuntimeInvoke("shallowEq", "(Ljava/lang/Object;Ljava/lang/Object;)Z");
         this.addGoto(var4.target, 154);
      }

      this.releaseWordLocal(var3);
   }

   private void visitTypeofname(Node var1) {
      if (this.hasVarsInRegs) {
         int var2 = this.fnCurrent.fnode.getIndexForNameNode(var1);
         if (var2 >= 0) {
            if (this.fnCurrent.isNumberVar(var2)) {
               this.cfw.addPush("number");
            } else if (this.varIsDirectCallParameter(var2)) {
               short var3 = this.varRegisters[var2];
               this.cfw.addALoad(var3);
               this.cfw.add(178, "java/lang/Void", "TYPE", "Ljava/lang/Class;");
               int var4 = this.cfw.acquireLabel();
               this.cfw.add(165, var4);
               short var5 = this.cfw.getStackTop();
               this.cfw.addALoad(var3);
               this.addScriptRuntimeInvoke("typeof", "(Ljava/lang/Object;)Ljava/lang/String;");
               int var6 = this.cfw.acquireLabel();
               this.cfw.add(167, var6);
               this.cfw.markLabel(var4, var5);
               this.cfw.addPush("number");
               this.cfw.markLabel(var6);
            } else {
               this.cfw.addALoad(this.varRegisters[var2]);
               this.addScriptRuntimeInvoke("typeof", "(Ljava/lang/Object;)Ljava/lang/String;");
            }

            return;
         }
      }

      this.cfw.addALoad(this.variableObjectLocal);
      this.cfw.addPush(var1.getString());
      this.addScriptRuntimeInvoke("typeofName", "(Lorg/mozilla/javascript/Scriptable;Ljava/lang/String;)Ljava/lang/String;");
   }

   private void saveCurrentCodeOffset() {
      this.savedCodeOffset = this.cfw.getCurrentCodeOffset();
   }

   private void addInstructionCount() {
      int var1 = this.cfw.getCurrentCodeOffset() - this.savedCodeOffset;
      this.addInstructionCount(Math.max(var1, 1));
   }

   private void addInstructionCount(int var1) {
      this.cfw.addALoad(this.contextLocal);
      this.cfw.addPush(var1);
      this.addScriptRuntimeInvoke("addInstructionCount", "(Lorg/mozilla/javascript/Context;I)V");
   }

   private void visitIncDec(Node var1) {
      int var2 = var1.getExistingIntProp(13);
      Node var3 = var1.getFirstChild();
      switch (var3.getType()) {
         case 33:
            Node var12 = var3.getFirstChild();
            this.generateExpression(var12, var1);
            this.generateExpression(var12.getNext(), var1);
            this.cfw.addALoad(this.contextLocal);
            this.cfw.addALoad(this.variableObjectLocal);
            this.cfw.addPush(var2);
            this.addScriptRuntimeInvoke(
               "propIncrDecr", "(Ljava/lang/Object;Ljava/lang/String;Lorg/mozilla/javascript/Context;Lorg/mozilla/javascript/Scriptable;I)Ljava/lang/Object;"
            );
            break;
         case 34:
            throw Kit.codeBug();
         case 36:
            Node var11 = var3.getFirstChild();
            this.generateExpression(var11, var1);
            this.generateExpression(var11.getNext(), var1);
            this.cfw.addALoad(this.contextLocal);
            this.cfw.addALoad(this.variableObjectLocal);
            this.cfw.addPush(var2);
            if (var11.getNext().getIntProp(8, -1) != -1) {
               this.addOptRuntimeInvoke(
                  "elemIncrDecr", "(Ljava/lang/Object;DLorg/mozilla/javascript/Context;Lorg/mozilla/javascript/Scriptable;I)Ljava/lang/Object;"
               );
            } else {
               this.addScriptRuntimeInvoke(
                  "elemIncrDecr",
                  "(Ljava/lang/Object;Ljava/lang/Object;Lorg/mozilla/javascript/Context;Lorg/mozilla/javascript/Scriptable;I)Ljava/lang/Object;"
               );
            }
            break;
         case 39:
            this.cfw.addALoad(this.variableObjectLocal);
            this.cfw.addPush(var3.getString());
            this.cfw.addALoad(this.contextLocal);
            this.cfw.addPush(var2);
            this.addScriptRuntimeInvoke(
               "nameIncrDecr", "(Lorg/mozilla/javascript/Scriptable;Ljava/lang/String;Lorg/mozilla/javascript/Context;I)Ljava/lang/Object;"
            );
            break;
         case 55:
            if (!this.hasVarsInRegs) {
               Kit.codeBug();
            }

            boolean var4 = (var2 & 2) != 0;
            int var5 = this.fnCurrent.getVarIndex(var3);
            short var6 = this.varRegisters[var5];
            boolean[] var7 = this.fnCurrent.fnode.getParamAndVarConst();
            if (var7[var5]) {
               if (var1.getIntProp(8, -1) != -1) {
                  int var9 = this.varIsDirectCallParameter(var5) ? 1 : 0;
                  this.cfw.addDLoad(var6 + var9);
                  if (!var4) {
                     this.cfw.addPush(1.0);
                     if ((var2 & 1) == 0) {
                        this.cfw.add(99);
                     } else {
                        this.cfw.add(103);
                     }
                  }
               } else {
                  if (this.varIsDirectCallParameter(var5)) {
                     this.dcpLoadAsObject(var6);
                  } else {
                     this.cfw.addALoad(var6);
                  }

                  if (var4) {
                     this.cfw.add(89);
                     this.addObjectToDouble();
                     this.cfw.add(88);
                  } else {
                     this.addObjectToDouble();
                     this.cfw.addPush(1.0);
                     if ((var2 & 1) == 0) {
                        this.cfw.add(99);
                     } else {
                        this.cfw.add(103);
                     }

                     this.addDoubleWrap();
                  }
               }
            } else if (var1.getIntProp(8, -1) != -1) {
               int var10 = this.varIsDirectCallParameter(var5) ? 1 : 0;
               this.cfw.addDLoad(var6 + var10);
               if (var4) {
                  this.cfw.add(92);
               }

               this.cfw.addPush(1.0);
               if ((var2 & 1) == 0) {
                  this.cfw.add(99);
               } else {
                  this.cfw.add(103);
               }

               if (!var4) {
                  this.cfw.add(92);
               }

               this.cfw.addDStore(var6 + var10);
            } else {
               if (this.varIsDirectCallParameter(var5)) {
                  this.dcpLoadAsObject(var6);
               } else {
                  this.cfw.addALoad(var6);
               }

               this.addObjectToDouble();
               if (var4) {
                  this.cfw.add(92);
               }

               this.cfw.addPush(1.0);
               if ((var2 & 1) == 0) {
                  this.cfw.add(99);
               } else {
                  this.cfw.add(103);
               }

               this.addDoubleWrap();
               if (!var4) {
                  this.cfw.add(89);
               }

               this.cfw.addAStore(var6);
               if (var4) {
                  this.addDoubleWrap();
               }
            }
            break;
         case 68:
            Node var8 = var3.getFirstChild();
            this.generateExpression(var8, var1);
            this.cfw.addALoad(this.contextLocal);
            this.cfw.addALoad(this.variableObjectLocal);
            this.cfw.addPush(var2);
            this.addScriptRuntimeInvoke(
               "refIncrDecr", "(Lorg/mozilla/javascript/Ref;Lorg/mozilla/javascript/Context;Lorg/mozilla/javascript/Scriptable;I)Ljava/lang/Object;"
            );
            break;
         default:
            Codegen.badTree();
      }
   }

   private static boolean isArithmeticNode(Node var0) {
      int var1 = var0.getType();
      return var1 == 22 || var1 == 25 || var1 == 24 || var1 == 23;
   }

   private void visitArithmetic(Node var1, int var2, Node var3, Node var4) {
      int var5 = var1.getIntProp(8, -1);
      if (var5 != -1) {
         this.generateExpression(var3, var1);
         this.generateExpression(var3.getNext(), var1);
         switch (var2) {
            case 22:
               this.cfw.add(103);
               break;
            case 23:
               this.cfw.add(107);
               break;
            case 24:
               this.cfw.add(111);
               break;
            case 25:
               this.cfw.add(115);
               break;
            default:
               throw Kit.codeBug(Token.typeToName(var2));
         }
      } else {
         this.generateExpression(var3, var1);
         if (!isArithmeticNode(var3)) {
            this.addObjectToNumeric();
         }

         this.generateExpression(var3.getNext(), var1);
         if (!isArithmeticNode(var3.getNext())) {
            this.addObjectToNumeric();
         }

         switch (var2) {
            case 22:
               this.addScriptRuntimeInvoke("subtract", "(Ljava/lang/Number;Ljava/lang/Number;)Ljava/lang/Number;");
               break;
            case 23:
               this.addScriptRuntimeInvoke("multiply", "(Ljava/lang/Number;Ljava/lang/Number;)Ljava/lang/Number;");
               break;
            case 24:
               this.addScriptRuntimeInvoke("divide", "(Ljava/lang/Number;Ljava/lang/Number;)Ljava/lang/Number;");
               break;
            case 25:
               this.addScriptRuntimeInvoke("remainder", "(Ljava/lang/Number;Ljava/lang/Number;)Ljava/lang/Number;");
               break;
            default:
               throw Kit.codeBug(Token.typeToName(var2));
         }
      }
   }

   private void visitExponentiation(Node var1, Node var2, Node var3) {
      int var4 = var1.getIntProp(8, -1);
      if (var4 != -1) {
         this.generateExpression(var2, var1);
         this.generateExpression(var2.getNext(), var1);
         this.cfw.addInvoke(184, "java/lang/Math", "pow", "(DD)D");
      } else {
         this.generateExpression(var2, var1);
         this.generateExpression(var2.getNext(), var1);
         short var5 = this.getNewWordLocal();
         this.cfw.addAStore(var5);
         this.addObjectToNumeric();
         this.cfw.addALoad(var5);
         this.addObjectToNumeric();
         this.addScriptRuntimeInvoke("exponentiate", "(Ljava/lang/Number;Ljava/lang/Number;)Ljava/lang/Number;");
      }
   }

   private void visitBitNot(Node var1, Node var2) {
      int var3 = var1.getIntProp(8, -1);
      this.generateExpression(var2, var1);
      if (var3 == -1) {
         this.addObjectToNumeric();
         this.addScriptRuntimeInvoke("bitwiseNOT", "(Ljava/lang/Number;)Ljava/lang/Number;");
      } else {
         this.addScriptRuntimeInvoke("toInt32", "(D)I");
         this.cfw.addPush(-1);
         this.cfw.add(130);
         this.cfw.add(135);
      }
   }

   private void visitBitOp(Node var1, int var2, Node var3) {
      int var4 = var1.getIntProp(8, -1);
      this.generateExpression(var3, var1);
      if (var2 == 20) {
         this.addScriptRuntimeInvoke("toUint32", "(Ljava/lang/Object;)J");
         this.generateExpression(var3.getNext(), var1);
         this.addScriptRuntimeInvoke("toInt32", "(Ljava/lang/Object;)I");
         this.cfw.addPush(31);
         this.cfw.add(126);
         this.cfw.add(125);
         this.cfw.add(138);
         this.addDoubleWrap();
      } else {
         if (var4 == -1) {
            this.addObjectToNumeric();
            this.generateExpression(var3.getNext(), var1);
            this.addObjectToNumeric();
            switch (var2) {
               case 9:
                  this.addScriptRuntimeInvoke("bitwiseOR", "(Ljava/lang/Number;Ljava/lang/Number;)Ljava/lang/Number;");
                  break;
               case 10:
                  this.addScriptRuntimeInvoke("bitwiseXOR", "(Ljava/lang/Number;Ljava/lang/Number;)Ljava/lang/Number;");
                  break;
               case 11:
                  this.addScriptRuntimeInvoke("bitwiseAND", "(Ljava/lang/Number;Ljava/lang/Number;)Ljava/lang/Number;");
                  break;
               case 12:
               case 13:
               case 14:
               case 15:
               case 16:
               case 17:
               default:
                  throw Kit.codeBug(Token.typeToName(var2));
               case 18:
                  this.addScriptRuntimeInvoke("leftShift", "(Ljava/lang/Number;Ljava/lang/Number;)Ljava/lang/Number;");
                  break;
               case 19:
                  this.addScriptRuntimeInvoke("signedRightShift", "(Ljava/lang/Number;Ljava/lang/Number;)Ljava/lang/Number;");
            }
         } else {
            this.addScriptRuntimeInvoke("toInt32", "(D)I");
            this.generateExpression(var3.getNext(), var1);
            this.addScriptRuntimeInvoke("toInt32", "(D)I");
            switch (var2) {
               case 9:
                  this.cfw.add(128);
                  break;
               case 10:
                  this.cfw.add(130);
                  break;
               case 11:
                  this.cfw.add(126);
                  break;
               case 12:
               case 13:
               case 14:
               case 15:
               case 16:
               case 17:
               default:
                  throw Kit.codeBug(Token.typeToName(var2));
               case 18:
                  this.cfw.add(120);
                  break;
               case 19:
                  this.cfw.add(122);
            }

            this.cfw.add(135);
         }
      }
   }

   private int nodeIsDirectCallParameter(Node var1) {
      if (var1.getType() == 55 && this.inDirectCallFunction && !this.itsForcedObjectParameters) {
         int var2 = this.fnCurrent.getVarIndex(var1);
         if (this.fnCurrent.isParameter(var2)) {
            return this.varRegisters[var2];
         }
      }

      return -1;
   }

   private boolean varIsDirectCallParameter(int var1) {
      return this.fnCurrent.isParameter(var1) && this.inDirectCallFunction && !this.itsForcedObjectParameters;
   }

   private void genSimpleCompare(int var1, int var2, int var3) {
      if (var2 == -1) {
         throw Codegen.badTree();
      }

      switch (var1) {
         case 14:
            this.cfw.add(152);
            this.cfw.add(155, var2);
            break;
         case 15:
            this.cfw.add(152);
            this.cfw.add(158, var2);
            break;
         case 16:
            this.cfw.add(151);
            this.cfw.add(157, var2);
            break;
         case 17:
            this.cfw.add(151);
            this.cfw.add(156, var2);
            break;
         default:
            throw Codegen.badTree();
      }

      if (var3 != -1) {
         this.cfw.add(167, var3);
      }
   }

   private void visitIfJumpRelOp(Node var1, Node var2, int var3, int var4) {
      if (var3 != -1 && var4 != -1) {
         int var5 = var1.getType();
         Node var6 = var2.getNext();
         if (var5 != 53 && var5 != 52) {
            int var7 = var1.getIntProp(8, -1);
            int var8 = this.nodeIsDirectCallParameter(var2);
            int var9 = this.nodeIsDirectCallParameter(var6);
            if (var7 != -1) {
               if (var7 != 2) {
                  this.generateExpression(var2, var1);
               } else if (var8 != -1) {
                  this.dcpLoadAsNumber(var8);
               } else {
                  this.generateExpression(var2, var1);
                  this.addObjectToDouble();
               }

               if (var7 != 1) {
                  this.generateExpression(var6, var1);
               } else if (var9 != -1) {
                  this.dcpLoadAsNumber(var9);
               } else {
                  this.generateExpression(var6, var1);
                  this.addObjectToDouble();
               }

               this.genSimpleCompare(var5, var3, var4);
            } else {
               if (var8 != -1 && var9 != -1) {
                  short var10 = this.cfw.getStackTop();
                  int var11 = this.cfw.acquireLabel();
                  this.cfw.addALoad(var8);
                  this.cfw.add(178, "java/lang/Void", "TYPE", "Ljava/lang/Class;");
                  this.cfw.add(166, var11);
                  this.cfw.addDLoad(var8 + 1);
                  this.dcpLoadAsNumber(var9);
                  this.genSimpleCompare(var5, var3, var4);
                  if (var10 != this.cfw.getStackTop()) {
                     throw Codegen.badTree();
                  }

                  this.cfw.markLabel(var11);
                  int var12 = this.cfw.acquireLabel();
                  this.cfw.addALoad(var9);
                  this.cfw.add(178, "java/lang/Void", "TYPE", "Ljava/lang/Class;");
                  this.cfw.add(166, var12);
                  this.cfw.addALoad(var8);
                  this.addObjectToDouble();
                  this.cfw.addDLoad(var9 + 1);
                  this.genSimpleCompare(var5, var3, var4);
                  if (var10 != this.cfw.getStackTop()) {
                     throw Codegen.badTree();
                  }

                  this.cfw.markLabel(var12);
                  this.cfw.addALoad(var8);
                  this.cfw.addALoad(var9);
               } else {
                  this.generateExpression(var2, var1);
                  this.generateExpression(var6, var1);
               }

               this.cfw.addPush(var5);
               this.addScriptRuntimeInvoke("compare", "(Ljava/lang/Object;Ljava/lang/Object;I)Z");
               this.cfw.add(154, var3);
               this.cfw.add(167, var4);
            }
         } else {
            this.generateExpression(var2, var1);
            this.generateExpression(var6, var1);
            this.cfw.addALoad(this.contextLocal);
            this.addScriptRuntimeInvoke(var5 == 53 ? "instanceOf" : "in", "(Ljava/lang/Object;Ljava/lang/Object;Lorg/mozilla/javascript/Context;)Z");
            this.cfw.add(154, var3);
            this.cfw.add(167, var4);
         }
      } else {
         throw Codegen.badTree();
      }
   }

   private void visitIfJumpEqOp(Node var1, Node var2, int var3, int var4) {
      if (var3 != -1 && var4 != -1) {
         short var5 = this.cfw.getStackTop();
         int var6 = var1.getType();
         Node var7 = var2.getNext();
         if (var2.getType() != 42 && var7.getType() != 42) {
            int var13 = this.nodeIsDirectCallParameter(var2);
            if (var13 != -1 && var7.getType() == 153) {
               Node var14 = var7.getFirstChild();
               if (var14.getType() == 40) {
                  this.cfw.addALoad(var13);
                  this.cfw.add(178, "java/lang/Void", "TYPE", "Ljava/lang/Class;");
                  int var10 = this.cfw.acquireLabel();
                  this.cfw.add(166, var10);
                  this.cfw.addDLoad(var13 + 1);
                  this.cfw.addPush(var14.getDouble());
                  this.cfw.add(151);
                  if (var6 == 12) {
                     this.cfw.add(153, var3);
                  } else {
                     this.cfw.add(154, var3);
                  }

                  this.cfw.add(167, var4);
                  this.cfw.markLabel(var10);
               }
            }

            this.generateExpression(var2, var1);
            this.generateExpression(var7, var1);
            String var15;
            short var16;
            switch (var6) {
               case 12:
                  var15 = "eq";
                  var16 = 154;
                  break;
               case 13:
                  var15 = "eq";
                  var16 = 153;
                  break;
               case 46:
                  var15 = "shallowEq";
                  var16 = 154;
                  break;
               case 47:
                  var15 = "shallowEq";
                  var16 = 153;
                  break;
               default:
                  throw Codegen.badTree();
            }

            this.addScriptRuntimeInvoke(var15, "(Ljava/lang/Object;Ljava/lang/Object;)Z");
            this.cfw.add(var16, var3);
            this.cfw.add(167, var4);
         } else {
            if (var2.getType() == 42) {
               var2 = var7;
            }

            this.generateExpression(var2, var1);
            if (var6 != 46 && var6 != 47) {
               if (var6 != 12) {
                  if (var6 != 13) {
                     throw Codegen.badTree();
                  }

                  int var11 = var3;
                  var3 = var4;
                  var4 = var11;
               }

               this.cfw.add(89);
               int var12 = this.cfw.acquireLabel();
               this.cfw.add(199, var12);
               short var9 = this.cfw.getStackTop();
               this.cfw.add(87);
               this.cfw.add(167, var3);
               this.cfw.markLabel(var12, var9);
               Codegen.pushUndefined(this.cfw);
               this.cfw.add(165, var3);
            } else {
               int var8 = var6 == 46 ? 198 : 199;
               this.cfw.add(var8, var3);
            }

            this.cfw.add(167, var4);
         }

         if (var5 != this.cfw.getStackTop()) {
            throw Codegen.badTree();
         }
      } else {
         throw Codegen.badTree();
      }
   }

   private void visitSetName(Node var1, Node var2) {
      String var3 = var1.getFirstChild().getString();

      while (var2 != null) {
         this.generateExpression(var2, var1);
         var2 = var2.getNext();
      }

      this.cfw.addALoad(this.contextLocal);
      this.cfw.addALoad(this.variableObjectLocal);
      this.cfw.addPush(var3);
      this.addScriptRuntimeInvoke(
         "setName",
         "(Lorg/mozilla/javascript/Scriptable;Ljava/lang/Object;Lorg/mozilla/javascript/Context;Lorg/mozilla/javascript/Scriptable;Ljava/lang/String;)Ljava/lang/Object;"
      );
   }

   private void visitStrictSetName(Node var1, Node var2) {
      String var3 = var1.getFirstChild().getString();

      while (var2 != null) {
         this.generateExpression(var2, var1);
         var2 = var2.getNext();
      }

      this.cfw.addALoad(this.contextLocal);
      this.cfw.addALoad(this.variableObjectLocal);
      this.cfw.addPush(var3);
      this.addScriptRuntimeInvoke(
         "strictSetName",
         "(Lorg/mozilla/javascript/Scriptable;Ljava/lang/Object;Lorg/mozilla/javascript/Context;Lorg/mozilla/javascript/Scriptable;Ljava/lang/String;)Ljava/lang/Object;"
      );
   }

   private void visitSetConst(Node var1, Node var2) {
      String var3 = var1.getFirstChild().getString();

      while (var2 != null) {
         this.generateExpression(var2, var1);
         var2 = var2.getNext();
      }

      this.cfw.addALoad(this.contextLocal);
      this.cfw.addPush(var3);
      this.addScriptRuntimeInvoke(
         "setConst", "(Lorg/mozilla/javascript/Scriptable;Ljava/lang/Object;Lorg/mozilla/javascript/Context;Ljava/lang/String;)Ljava/lang/Object;"
      );
   }

   private void visitGetVar(Node var1) {
      if (!this.hasVarsInRegs) {
         Kit.codeBug();
      }

      int var2 = this.fnCurrent.getVarIndex(var1);
      short var3 = this.varRegisters[var2];
      if (this.varIsDirectCallParameter(var2)) {
         if (var1.getIntProp(8, -1) != -1) {
            this.dcpLoadAsNumber(var3);
         } else {
            this.dcpLoadAsObject(var3);
         }
      } else if (this.fnCurrent.isNumberVar(var2)) {
         this.cfw.addDLoad(var3);
      } else {
         this.cfw.addALoad(var3);
      }
   }

   private void visitSetVar(Node var1, Node var2, boolean var3) {
      if (!this.hasVarsInRegs) {
         Kit.codeBug();
      }

      int var4 = this.fnCurrent.getVarIndex(var1);
      this.generateExpression(var2.getNext(), var1);
      boolean var5 = var1.getIntProp(8, -1) != -1;
      short var6 = this.varRegisters[var4];
      boolean[] var7 = this.fnCurrent.fnode.getParamAndVarConst();
      if (var7[var4]) {
         if (!var3) {
            if (var5) {
               this.cfw.add(88);
            } else {
               this.cfw.add(87);
            }
         }
      } else if (this.varIsDirectCallParameter(var4)) {
         if (var5) {
            if (var3) {
               this.cfw.add(92);
            }

            this.cfw.addALoad(var6);
            this.cfw.add(178, "java/lang/Void", "TYPE", "Ljava/lang/Class;");
            int var8 = this.cfw.acquireLabel();
            int var9 = this.cfw.acquireLabel();
            this.cfw.add(165, var8);
            short var10 = this.cfw.getStackTop();
            this.addDoubleWrap();
            this.cfw.addAStore(var6);
            this.cfw.add(167, var9);
            this.cfw.markLabel(var8, var10);
            this.cfw.addDStore(var6 + 1);
            this.cfw.markLabel(var9);
         } else {
            if (var3) {
               this.cfw.add(89);
            }

            this.cfw.addAStore(var6);
         }
      } else {
         boolean var11 = this.fnCurrent.isNumberVar(var4);
         if (var5) {
            if (var11) {
               this.cfw.addDStore(var6);
               if (var3) {
                  this.cfw.addDLoad(var6);
               }
            } else {
               if (var3) {
                  this.cfw.add(92);
               }

               this.addDoubleWrap();
               this.cfw.addAStore(var6);
            }
         } else {
            if (var11) {
               Kit.codeBug();
            }

            this.cfw.addAStore(var6);
            if (var3) {
               this.cfw.addALoad(var6);
            }
         }
      }
   }

   private void visitSetConstVar(Node var1, Node var2, boolean var3) {
      if (!this.hasVarsInRegs) {
         Kit.codeBug();
      }

      int var4 = this.fnCurrent.getVarIndex(var1);
      this.generateExpression(var2.getNext(), var1);
      boolean var5 = var1.getIntProp(8, -1) != -1;
      short var6 = this.varRegisters[var4];
      int var7 = this.cfw.acquireLabel();
      int var8 = this.cfw.acquireLabel();
      if (var5) {
         this.cfw.addILoad(var6 + 2);
         this.cfw.add(154, var8);
         short var9 = this.cfw.getStackTop();
         this.cfw.addPush(1);
         this.cfw.addIStore(var6 + 2);
         this.cfw.addDStore(var6);
         if (var3) {
            this.cfw.addDLoad(var6);
            this.cfw.markLabel(var8, var9);
         } else {
            this.cfw.add(167, var7);
            this.cfw.markLabel(var8, var9);
            this.cfw.add(88);
         }
      } else {
         this.cfw.addILoad(var6 + 1);
         this.cfw.add(154, var8);
         short var10 = this.cfw.getStackTop();
         this.cfw.addPush(1);
         this.cfw.addIStore(var6 + 1);
         this.cfw.addAStore(var6);
         if (var3) {
            this.cfw.addALoad(var6);
            this.cfw.markLabel(var8, var10);
         } else {
            this.cfw.add(167, var7);
            this.cfw.markLabel(var8, var10);
            this.cfw.add(87);
         }
      }

      this.cfw.markLabel(var7);
   }

   private void visitGetProp(Node var1, Node var2) {
      this.generateExpression(var2, var1);
      Node var3 = var2.getNext();
      this.generateExpression(var3, var1);
      if (var1.getType() == 34) {
         this.cfw.addALoad(this.contextLocal);
         this.cfw.addALoad(this.variableObjectLocal);
         this.addScriptRuntimeInvoke(
            "getObjectPropNoWarn",
            "(Ljava/lang/Object;Ljava/lang/String;Lorg/mozilla/javascript/Context;Lorg/mozilla/javascript/Scriptable;)Ljava/lang/Object;"
         );
      } else {
         int var4 = var2.getType();
         if (var4 == 43 && var3.getType() == 41) {
            this.cfw.addALoad(this.contextLocal);
            this.addScriptRuntimeInvoke(
               "getObjectProp", "(Lorg/mozilla/javascript/Scriptable;Ljava/lang/String;Lorg/mozilla/javascript/Context;)Ljava/lang/Object;"
            );
         } else {
            this.cfw.addALoad(this.contextLocal);
            this.cfw.addALoad(this.variableObjectLocal);
            this.addScriptRuntimeInvoke(
               "getObjectProp", "(Ljava/lang/Object;Ljava/lang/String;Lorg/mozilla/javascript/Context;Lorg/mozilla/javascript/Scriptable;)Ljava/lang/Object;"
            );
         }
      }
   }

   private void visitSetProp(int var1, Node var2, Node var3) {
      Node var4 = var3;
      this.generateExpression(var3, var2);
      var3 = var3.getNext();
      if (var1 == 143) {
         this.cfw.add(89);
      }

      Node var5 = var3;
      this.generateExpression(var3, var2);
      var3 = var3.getNext();
      if (var1 == 143) {
         this.cfw.add(90);
         if (var4.getType() == 43 && var5.getType() == 41) {
            this.cfw.addALoad(this.contextLocal);
            this.addScriptRuntimeInvoke(
               "getObjectProp", "(Lorg/mozilla/javascript/Scriptable;Ljava/lang/String;Lorg/mozilla/javascript/Context;)Ljava/lang/Object;"
            );
         } else {
            this.cfw.addALoad(this.contextLocal);
            this.cfw.addALoad(this.variableObjectLocal);
            this.addScriptRuntimeInvoke(
               "getObjectProp", "(Ljava/lang/Object;Ljava/lang/String;Lorg/mozilla/javascript/Context;Lorg/mozilla/javascript/Scriptable;)Ljava/lang/Object;"
            );
         }
      }

      this.generateExpression(var3, var2);
      this.cfw.addALoad(this.contextLocal);
      this.cfw.addALoad(this.variableObjectLocal);
      this.addScriptRuntimeInvoke(
         "setObjectProp",
         "(Ljava/lang/Object;Ljava/lang/String;Ljava/lang/Object;Lorg/mozilla/javascript/Context;Lorg/mozilla/javascript/Scriptable;)Ljava/lang/Object;"
      );
   }

   private void visitSetElem(int var1, Node var2, Node var3) {
      this.generateExpression(var3, var2);
      var3 = var3.getNext();
      if (var1 == 144) {
         this.cfw.add(89);
      }

      this.generateExpression(var3, var2);
      var3 = var3.getNext();
      boolean var4 = var2.getIntProp(8, -1) != -1;
      if (var1 == 144) {
         if (var4) {
            this.cfw.add(93);
            this.cfw.addALoad(this.contextLocal);
            this.cfw.addALoad(this.variableObjectLocal);
            this.addScriptRuntimeInvoke(
               "getObjectIndex", "(Ljava/lang/Object;DLorg/mozilla/javascript/Context;Lorg/mozilla/javascript/Scriptable;)Ljava/lang/Object;"
            );
         } else {
            this.cfw.add(90);
            this.cfw.addALoad(this.contextLocal);
            this.cfw.addALoad(this.variableObjectLocal);
            this.addScriptRuntimeInvoke(
               "getObjectElem", "(Ljava/lang/Object;Ljava/lang/Object;Lorg/mozilla/javascript/Context;Lorg/mozilla/javascript/Scriptable;)Ljava/lang/Object;"
            );
         }
      }

      this.generateExpression(var3, var2);
      this.cfw.addALoad(this.contextLocal);
      this.cfw.addALoad(this.variableObjectLocal);
      if (var4) {
         this.addScriptRuntimeInvoke(
            "setObjectIndex", "(Ljava/lang/Object;DLjava/lang/Object;Lorg/mozilla/javascript/Context;Lorg/mozilla/javascript/Scriptable;)Ljava/lang/Object;"
         );
      } else {
         this.addScriptRuntimeInvoke(
            "setObjectElem",
            "(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;Lorg/mozilla/javascript/Context;Lorg/mozilla/javascript/Scriptable;)Ljava/lang/Object;"
         );
      }
   }

   private void visitDotQuery(Node var1, Node var2) {
      this.updateLineNumber(var1);
      this.generateExpression(var2, var1);
      this.cfw.addALoad(this.variableObjectLocal);
      this.addScriptRuntimeInvoke("enterDotQuery", "(Ljava/lang/Object;Lorg/mozilla/javascript/Scriptable;)Lorg/mozilla/javascript/Scriptable;");
      this.cfw.addAStore(this.variableObjectLocal);
      this.cfw.add(1);
      int var3 = this.cfw.acquireLabel();
      this.cfw.markLabel(var3);
      this.cfw.add(87);
      this.generateExpression(var2.getNext(), var1);
      this.addScriptRuntimeInvoke("toBoolean", "(Ljava/lang/Object;)Z");
      this.cfw.addALoad(this.variableObjectLocal);
      this.addScriptRuntimeInvoke("updateDotQuery", "(ZLorg/mozilla/javascript/Scriptable;)Ljava/lang/Object;");
      this.cfw.add(89);
      this.cfw.add(198, var3);
      this.cfw.addALoad(this.variableObjectLocal);
      this.addScriptRuntimeInvoke("leaveDotQuery", "(Lorg/mozilla/javascript/Scriptable;)Lorg/mozilla/javascript/Scriptable;");
      this.cfw.addAStore(this.variableObjectLocal);
   }

   private static int getLocalBlockRegister(Node var0) {
      Node var1 = (Node)var0.getProp(3);
      return var1.getExistingIntProp(2);
   }

   private void dcpLoadAsNumber(int var1) {
      this.cfw.addALoad(var1);
      this.cfw.add(178, "java/lang/Void", "TYPE", "Ljava/lang/Class;");
      int var2 = this.cfw.acquireLabel();
      this.cfw.add(165, var2);
      short var3 = this.cfw.getStackTop();
      this.cfw.addALoad(var1);
      this.addObjectToDouble();
      int var4 = this.cfw.acquireLabel();
      this.cfw.add(167, var4);
      this.cfw.markLabel(var2, var3);
      this.cfw.addDLoad(var1 + 1);
      this.cfw.markLabel(var4);
   }

   private void dcpLoadAsObject(int var1) {
      this.cfw.addALoad(var1);
      this.cfw.add(178, "java/lang/Void", "TYPE", "Ljava/lang/Class;");
      int var2 = this.cfw.acquireLabel();
      this.cfw.add(165, var2);
      short var3 = this.cfw.getStackTop();
      this.cfw.addALoad(var1);
      int var4 = this.cfw.acquireLabel();
      this.cfw.add(167, var4);
      this.cfw.markLabel(var2, var3);
      this.cfw.addDLoad(var1 + 1);
      this.addDoubleWrap();
      this.cfw.markLabel(var4);
   }

   private void addGoto(Node var1, int var2) {
      int var3 = this.getTargetLabel(var1);
      this.cfw.add(var2, var3);
   }

   private void addObjectToDouble() {
      this.addScriptRuntimeInvoke("toNumber", "(Ljava/lang/Object;)D");
   }

   private void addObjectToNumeric() {
      this.addScriptRuntimeInvoke("toNumeric", "(Ljava/lang/Object;)Ljava/lang/Number;");
   }

   private void addNewObjectArray(int var1) {
      if (var1 == 0) {
         if (this.itsZeroArgArray >= 0) {
            this.cfw.addALoad(this.itsZeroArgArray);
         } else {
            this.cfw.add(178, "org/mozilla/javascript/ScriptRuntime", "emptyArgs", "[Ljava/lang/Object;");
         }
      } else {
         this.cfw.addPush(var1);
         this.cfw.add(189, "java/lang/Object");
      }
   }

   private void addScriptRuntimeInvoke(String var1, String var2) {
      this.cfw.addInvoke(184, "org.mozilla.javascript.ScriptRuntime", var1, var2);
   }

   private void addOptRuntimeInvoke(String var1, String var2) {
      this.cfw.addInvoke(184, "org/mozilla/javascript/optimizer/OptRuntime", var1, var2);
   }

   private void addJumpedBooleanWrap(int var1, int var2) {
      this.cfw.markLabel(var2);
      int var3 = this.cfw.acquireLabel();
      this.cfw.add(178, "java/lang/Boolean", "FALSE", "Ljava/lang/Boolean;");
      this.cfw.add(167, var3);
      this.cfw.markLabel(var1);
      this.cfw.add(178, "java/lang/Boolean", "TRUE", "Ljava/lang/Boolean;");
      this.cfw.markLabel(var3);
      this.cfw.adjustStackTop(-1);
   }

   private void addDoubleWrap() {
      this.addOptRuntimeInvoke("wrapDouble", "(D)Ljava/lang/Double;");
   }

   private short getNewWordPairLocal(boolean var1) {
      return this.getNewWordIntern(var1 ? 3 : 2);
   }

   private short getNewWordLocal(boolean var1) {
      return this.getNewWordIntern(var1 ? 2 : 1);
   }

   private short getNewWordLocal() {
      return this.getNewWordIntern(1);
   }

   private short getNewWordIntern(int var1) {
      assert var1 >= 1 && var1 <= 3;
      int[] var2 = this.locals;
      int var3 = -1;
      if (var1 > 1) {
         int var4 = this.firstFreeLocal;

         label63:
         while (var4 + var1 <= 1024) {
            for (int var5 = 0; var5 < var1; var5++) {
               if (var2[var4 + var5] != 0) {
                  var4 += var5 + 1;
                  continue label63;
               }
            }

            var3 = var4;
            break;
         }
      } else {
         var3 = this.firstFreeLocal;
      }

      if (var3 != -1) {
         var2[var3] = 1;
         if (var1 > 1) {
            var2[var3 + 1] = 1;
         }

         if (var1 > 2) {
            var2[var3 + 2] = 1;
         }

         if (var3 != this.firstFreeLocal) {
            return (short)var3;
         }

         for (int var6 = var3 + var1; var6 < 1024; var6++) {
            if (var2[var6] == 0) {
               this.firstFreeLocal = (short)var6;
               if (this.localsMax < this.firstFreeLocal) {
                  this.localsMax = this.firstFreeLocal;
               }

               return (short)var3;
            }
         }
      }

      throw Context.reportRuntimeError("Program too complex (out of locals)");
   }

   private void incReferenceWordLocal(short var1) {
      this.locals[var1]++;
   }

   private void decReferenceWordLocal(short var1) {
      this.locals[var1]--;
   }

   private void releaseWordLocal(short var1) {
      if (var1 < this.firstFreeLocal) {
         this.firstFreeLocal = var1;
      }

      this.locals[var1] = 0;
   }

   private class ExceptionManager {
      private LinkedList<BodyCodegen.ExceptionManager.ExceptionInfo> exceptionInfo = new LinkedList<>();

      ExceptionManager() {
      }

      void pushExceptionInfo(Jump var1) {
         Node var2 = BodyCodegen.getFinallyAtTarget(var1.getFinally());
         BodyCodegen.ExceptionManager.ExceptionInfo var3 = new BodyCodegen.ExceptionManager.ExceptionInfo(var1, var2);
         this.exceptionInfo.add(var3);
      }

      void addHandler(int var1, int var2, int var3) {
         BodyCodegen.ExceptionManager.ExceptionInfo var4 = this.getTop();
         var4.handlerLabels[var1] = var2;
         var4.exceptionStarts[var1] = var3;
      }

      void setHandlers(int[] var1, int var2) {
         for (int var3 = 0; var3 < var1.length; var3++) {
            if (var1[var3] != 0) {
               this.addHandler(var3, var1[var3], var2);
            }
         }
      }

      int removeHandler(int var1, int var2) {
         BodyCodegen.ExceptionManager.ExceptionInfo var3 = this.getTop();
         if (var3.handlerLabels[var1] != 0) {
            int var4 = var3.handlerLabels[var1];
            this.endCatch(var3, var1, var2);
            var3.handlerLabels[var1] = 0;
            return var4;
         } else {
            return 0;
         }
      }

      void popExceptionInfo() {
         this.exceptionInfo.removeLast();
      }

      void markInlineFinallyStart(Node var1, int var2) {
         ListIterator var3 = this.exceptionInfo.listIterator(this.exceptionInfo.size());

         while (var3.hasPrevious()) {
            BodyCodegen.ExceptionManager.ExceptionInfo var4 = (BodyCodegen.ExceptionManager.ExceptionInfo)var3.previous();

            for (int var5 = 0; var5 < 5; var5++) {
               if (var4.handlerLabels[var5] != 0 && var4.currentFinally == null) {
                  this.endCatch(var4, var5, var2);
                  var4.exceptionStarts[var5] = 0;
                  var4.currentFinally = var1;
               }
            }

            if (var4.finallyBlock == var1) {
               break;
            }
         }
      }

      void markInlineFinallyEnd(Node var1, int var2) {
         ListIterator var3 = this.exceptionInfo.listIterator(this.exceptionInfo.size());

         while (var3.hasPrevious()) {
            BodyCodegen.ExceptionManager.ExceptionInfo var4 = (BodyCodegen.ExceptionManager.ExceptionInfo)var3.previous();

            for (int var5 = 0; var5 < 5; var5++) {
               if (var4.handlerLabels[var5] != 0 && var4.currentFinally == var1) {
                  var4.exceptionStarts[var5] = var2;
                  var4.currentFinally = null;
               }
            }

            if (var4.finallyBlock == var1) {
               break;
            }
         }
      }

      private void endCatch(BodyCodegen.ExceptionManager.ExceptionInfo var1, int var2, int var3) {
         if (var1.exceptionStarts[var2] == 0) {
            throw new IllegalStateException("bad exception start");
         }

         int var4 = var1.exceptionStarts[var2];
         int var5 = BodyCodegen.this.cfw.getLabelPC(var4);
         int var6 = BodyCodegen.this.cfw.getLabelPC(var3);
         if (var5 != var6) {
            BodyCodegen.this.cfw.addExceptionHandler(var1.exceptionStarts[var2], var3, var1.handlerLabels[var2], BodyCodegen.exceptionTypeToName(var2));
         }
      }

      private BodyCodegen.ExceptionManager.ExceptionInfo getTop() {
         return this.exceptionInfo.getLast();
      }

      private class ExceptionInfo {
         Node finallyBlock;
         int[] handlerLabels;
         int[] exceptionStarts;
         Node currentFinally;

         ExceptionInfo(Jump var2, Node var3) {
            this.finallyBlock = var3;
            this.handlerLabels = new int[5];
            this.exceptionStarts = new int[5];
            this.currentFinally = null;
         }
      }
   }

   static class FinallyReturnPoint {
      public List<Integer> jsrPoints = new ArrayList<>();
      public int tableLabel = 0;
   }
}
