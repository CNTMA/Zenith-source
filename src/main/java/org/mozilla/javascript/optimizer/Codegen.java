package org.mozilla.javascript.optimizer;

import java.lang.reflect.Constructor;
import java.util.HashMap;
import java.util.List;
import org.mozilla.classfile.ClassFileWriter;
import org.mozilla.javascript.CompilerEnvirons;
import org.mozilla.javascript.Context;
import org.mozilla.javascript.Evaluator;
import org.mozilla.javascript.Function;
import org.mozilla.javascript.GeneratedClassLoader;
import org.mozilla.javascript.Kit;
import org.mozilla.javascript.NativeFunction;
import org.mozilla.javascript.ObjArray;
import org.mozilla.javascript.ObjToIntMap;
import org.mozilla.javascript.RhinoException;
import org.mozilla.javascript.Script;
import org.mozilla.javascript.Scriptable;
import org.mozilla.javascript.SecurityController;
import org.mozilla.javascript.ast.FunctionNode;
import org.mozilla.javascript.ast.Name;
import org.mozilla.javascript.ast.ScriptNode;
import org.mozilla.javascript.ast.TemplateCharacters;

public class Codegen implements Evaluator {
   static final String DEFAULT_MAIN_METHOD_CLASS = "org.mozilla.javascript.optimizer.OptRuntime";
   private static final String SUPER_CLASS_NAME = "org.mozilla.javascript.NativeFunction";
   static final String ID_FIELD_NAME = "_id";
   static final String REGEXP_INIT_METHOD_NAME = "_reInit";
   static final String REGEXP_INIT_METHOD_SIGNATURE = "(Lorg/mozilla/javascript/Context;)V";
   static final String TEMPLATE_LITERAL_INIT_METHOD_NAME = "_qInit";
   static final String TEMPLATE_LITERAL_INIT_METHOD_SIGNATURE = "()V";
   static final String FUNCTION_INIT_SIGNATURE = "(Lorg/mozilla/javascript/Context;Lorg/mozilla/javascript/Scriptable;)V";
   static final String FUNCTION_CONSTRUCTOR_SIGNATURE = "(Lorg/mozilla/javascript/Scriptable;Lorg/mozilla/javascript/Context;I)V";
   private static final Object globalLock = new Object();
   private static int globalSerialClassCounter;
   private CompilerEnvirons compilerEnv;
   private ObjArray directCallTargets;
   ScriptNode[] scriptOrFnNodes;
   private ObjToIntMap scriptOrFnIndexes;
   private String mainMethodClass = "org.mozilla.javascript.optimizer.OptRuntime";
   String mainClassName;
   String mainClassSignature;
   private double[] itsConstantList;
   private int itsConstantListSize;

   @Override
   public void captureStackInfo(RhinoException var1) {
      throw new UnsupportedOperationException();
   }

   @Override
   public String getSourcePositionFromStack(Context var1, int[] var2) {
      throw new UnsupportedOperationException();
   }

   @Override
   public String getPatchedStack(RhinoException var1, String var2) {
      throw new UnsupportedOperationException();
   }

   @Override
   public List<String> getScriptStack(RhinoException var1) {
      throw new UnsupportedOperationException();
   }

   @Override
   public void setEvalScriptFlag(Script var1) {
      throw new UnsupportedOperationException();
   }

   @Override
   public Object compile(CompilerEnvirons var1, ScriptNode var2, String var3, boolean var4) {
      int var5;
      synchronized (globalLock) {
         var5 = ++globalSerialClassCounter;
      }

      String var10 = "c";
      if (var2.getSourceName().length() > 0) {
         var10 = var2.getSourceName().replaceAll("\\W", "_");
         if (!Character.isJavaIdentifierStart(var10.charAt(0))) {
            var10 = "_" + var10;
         }
      }

      String var7 = "org.mozilla.javascript.gen." + var10 + "_" + var5;
      byte[] var8 = this.compileToClassFile(var1, var7, var2, var3, var4);
      return new Object[]{var7, var8};
   }

   @Override
   public Script createScriptObject(Object var1, Object var2) {
      Class var3 = this.defineClass(var1, var2);

      try {
         return (Script)var3.getDeclaredConstructor().newInstance();
      } catch (Exception var6) {
         throw new RuntimeException("Unable to instantiate compiled class:" + var6.toString());
      }
   }

   @Override
   public Function createFunctionObject(Context var1, Scriptable var2, Object var3, Object var4) {
      Class var5 = this.defineClass(var3, var4);

      try {
         Constructor var7 = var5.getConstructors()[0];
         Object[] var8 = new Object[]{var2, var1, 0};
         return (NativeFunction)var7.newInstance(var8);
      } catch (Exception var9) {
         throw new RuntimeException("Unable to instantiate compiled class:" + var9.toString());
      }
   }

   private Class<?> defineClass(Object var1, Object var2) {
      Object[] var3 = (Object[])var1;
      String var4 = (String)var3[0];
      byte[] var5 = (byte[])var3[1];
      ClassLoader var6 = this.getClass().getClassLoader();
      GeneratedClassLoader var7 = SecurityController.createLoader(var6, var2);

      RuntimeException var8;
      try {
         Class var9 = var7.defineClass(var4, var5);
         var7.linkClass(var9);
         return var9;
      } catch (SecurityException var10) {
         var8 = var10;
      } catch (IllegalArgumentException var11) {
         var8 = var11;
      }

      throw new RuntimeException("Malformed optimizer package " + var8);
   }

   public byte[] compileToClassFile(CompilerEnvirons var1, String var2, ScriptNode var3, String var4, boolean var5) {
      this.compilerEnv = var1;
      this.transform(var3);
      if (var5) {
         var3 = var3.getFunctionNode(0);
      }

      this.initScriptNodesData(var3);
      this.mainClassName = var2;
      this.mainClassSignature = ClassFileWriter.classNameToSignature(var2);
      return this.generateCode(var4);
   }

   private void transform(ScriptNode var1) {
      initOptFunctions_r(var1);
      int var2 = this.compilerEnv.getOptimizationLevel();
      HashMap var3 = null;
      if (var2 > 0 && var1.getType() == 140) {
         int var4 = var1.getFunctionCount();

         for (int var5 = 0; var5 != var4; var5++) {
            OptFunctionNode var6 = OptFunctionNode.get(var1, var5);
            if (var6.fnode.getFunctionType() == 1) {
               String var7 = var6.fnode.getName();
               if (var7.length() != 0) {
                  if (var3 == null) {
                     var3 = new HashMap();
                  }

                  var3.put(var7, var6);
               }
            }
         }
      }

      if (var3 != null) {
         this.directCallTargets = new ObjArray();
      }

      OptTransformer var8 = new OptTransformer(var3, this.directCallTargets);
      var8.transform(var1, this.compilerEnv);
      if (var2 > 0) {
         new Optimizer().optimize(var1);
      }
   }

   private static void initOptFunctions_r(ScriptNode var0) {
      int var1 = 0;

      for (int var2 = var0.getFunctionCount(); var1 != var2; var1++) {
         FunctionNode var3 = var0.getFunctionNode(var1);
         new OptFunctionNode(var3);
         initOptFunctions_r(var3);
      }
   }

   private void initScriptNodesData(ScriptNode var1) {
      ObjArray var2 = new ObjArray();
      collectScriptNodes_r(var1, var2);
      int var3 = var2.size();
      this.scriptOrFnNodes = new ScriptNode[var3];
      var2.toArray(this.scriptOrFnNodes);
      this.scriptOrFnIndexes = new ObjToIntMap(var3);

      for (int var4 = 0; var4 != var3; var4++) {
         this.scriptOrFnIndexes.put(this.scriptOrFnNodes[var4], var4);
      }
   }

   private static void collectScriptNodes_r(ScriptNode var0, ObjArray var1) {
      var1.add(var0);
      int var2 = var0.getFunctionCount();

      for (int var3 = 0; var3 != var2; var3++) {
         collectScriptNodes_r(var0.getFunctionNode(var3), var1);
      }
   }

   private byte[] generateCode(String var1) {
      boolean var2 = this.scriptOrFnNodes[0].getType() == 140;
      boolean var3 = this.scriptOrFnNodes.length > 1 || !var2;
      boolean var4 = this.scriptOrFnNodes[0].isInStrictMode();
      String var5 = null;
      if (this.compilerEnv.isGenerateDebugInfo()) {
         var5 = this.scriptOrFnNodes[0].getSourceName();
      }

      ClassFileWriter var6 = new ClassFileWriter(this.mainClassName, "org.mozilla.javascript.NativeFunction", var5);
      var6.addField("_id", "I", (short)2);
      if (var3) {
         this.generateFunctionConstructor(var6);
      }

      if (var2) {
         var6.addInterface("org/mozilla/javascript/Script");
         generateScriptCtor(var6);
         this.generateMain(var6);
         generateExecute(var6);
      }

      this.generateCallMethod(var6, var4);
      this.generateResumeGenerator(var6);
      this.generateNativeFunctionOverrides(var6, var1);
      int var7 = this.scriptOrFnNodes.length;

      for (int var8 = 0; var8 != var7; var8++) {
         ScriptNode var9 = this.scriptOrFnNodes[var8];
         BodyCodegen var10 = new BodyCodegen();
         var10.cfw = var6;
         var10.codegen = this;
         var10.compilerEnv = this.compilerEnv;
         var10.scriptOrFn = var9;
         var10.scriptOrFnIndex = var8;
         var10.generateBodyCode();
         if (var9.getType() == 113) {
            OptFunctionNode var11 = OptFunctionNode.get(var9);
            this.generateFunctionInit(var6, var11);
            if (var11.isTargetOfDirectCall()) {
               this.emitDirectConstructor(var6, var11);
            }
         }
      }

      this.emitRegExpInit(var6);
      this.emitTemplateLiteralInit(var6);
      this.emitConstantDudeInitializers(var6);
      return var6.toByteArray();
   }

   private void emitDirectConstructor(ClassFileWriter var1, OptFunctionNode var2) {
      var1.startMethod(this.getDirectCtorName(var2.fnode), this.getBodyMethodSignature(var2.fnode), (short)10);
      int var3 = var2.fnode.getParamCount();
      int var4 = 4 + var3 * 3 + 1;
      var1.addALoad(0);
      var1.addALoad(1);
      var1.addALoad(2);
      var1.addInvoke(
         182,
         "org/mozilla/javascript/BaseFunction",
         "createObject",
         "(Lorg/mozilla/javascript/Context;Lorg/mozilla/javascript/Scriptable;)Lorg/mozilla/javascript/Scriptable;"
      );
      var1.addAStore(var4);
      var1.addALoad(0);
      var1.addALoad(1);
      var1.addALoad(2);
      var1.addALoad(var4);

      for (int var5 = 0; var5 < var3; var5++) {
         var1.addALoad(4 + var5 * 3);
         var1.addDLoad(5 + var5 * 3);
      }

      var1.addALoad(4 + var3 * 3);
      var1.addInvoke(184, this.mainClassName, this.getBodyMethodName(var2.fnode), this.getBodyMethodSignature(var2.fnode));
      int var6 = var1.acquireLabel();
      var1.add(89);
      var1.add(193, "org/mozilla/javascript/Scriptable");
      var1.add(153, var6);
      var1.add(192, "org/mozilla/javascript/Scriptable");
      var1.add(176);
      var1.markLabel(var6);
      var1.addALoad(var4);
      var1.add(176);
      var1.stopMethod((short)(var4 + 1));
   }

   static boolean isGenerator(ScriptNode var0) {
      return var0.getType() == 113 && ((FunctionNode)var0).isGenerator();
   }

   private void generateResumeGenerator(ClassFileWriter var1) {
      boolean var2 = false;

      for (ScriptNode var6 : this.scriptOrFnNodes) {
         if (isGenerator(var6)) {
            var2 = true;
         }
      }

      if (var2) {
         var1.startMethod(
            "resumeGenerator",
            "(Lorg/mozilla/javascript/Context;Lorg/mozilla/javascript/Scriptable;ILjava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;",
            (short)17
         );
         var1.addALoad(0);
         var1.addALoad(1);
         var1.addALoad(2);
         var1.addALoad(4);
         var1.addALoad(5);
         var1.addILoad(3);
         var1.addLoadThis();
         var1.add(180, var1.getClassName(), "_id", "I");
         int var8 = var1.addTableSwitch(0, this.scriptOrFnNodes.length - 1);
         var1.markTableSwitchDefault(var8);
         int var9 = var1.acquireLabel();

         for (int var10 = 0; var10 < this.scriptOrFnNodes.length; var10++) {
            ScriptNode var11 = this.scriptOrFnNodes[var10];
            var1.markTableSwitchCase(var8, var10, 6);
            if (isGenerator(var11)) {
               String var7 = "("
                  + this.mainClassSignature
                  + "Lorg/mozilla/javascript/Context;Lorg/mozilla/javascript/Scriptable;Ljava/lang/Object;Ljava/lang/Object;I)Ljava/lang/Object;";
               var1.addInvoke(184, this.mainClassName, this.getBodyMethodName(var11) + "_gen", var7);
               var1.add(176);
            } else {
               var1.add(167, var9);
            }
         }

         var1.markLabel(var9);
         pushUndefined(var1);
         var1.add(176);
         var1.stopMethod((short)6);
      }
   }

   private void generateCallMethod(ClassFileWriter var1, boolean var2) {
      var1.startMethod(
         "call",
         "(Lorg/mozilla/javascript/Context;Lorg/mozilla/javascript/Scriptable;Lorg/mozilla/javascript/Scriptable;[Ljava/lang/Object;)Ljava/lang/Object;",
         (short)17
      );
      int var3 = var1.acquireLabel();
      var1.addALoad(1);
      var1.addInvoke(184, "org/mozilla/javascript/ScriptRuntime", "hasTopCall", "(Lorg/mozilla/javascript/Context;)Z");
      var1.add(154, var3);
      var1.addALoad(0);
      var1.addALoad(1);
      var1.addALoad(2);
      var1.addALoad(3);
      var1.addALoad(4);
      var1.addPush(var2);
      var1.addInvoke(
         184,
         "org/mozilla/javascript/ScriptRuntime",
         "doTopCall",
         "(Lorg/mozilla/javascript/Callable;Lorg/mozilla/javascript/Context;Lorg/mozilla/javascript/Scriptable;Lorg/mozilla/javascript/Scriptable;[Ljava/lang/Object;Z)Ljava/lang/Object;"
      );
      var1.add(176);
      var1.markLabel(var3);
      var1.addALoad(0);
      var1.addALoad(1);
      var1.addALoad(2);
      var1.addALoad(3);
      var1.addALoad(4);
      int var4 = this.scriptOrFnNodes.length;
      boolean var5 = 2 <= var4;
      int var6 = 0;
      short var7 = 0;
      if (var5) {
         var1.addLoadThis();
         var1.add(180, var1.getClassName(), "_id", "I");
         var6 = var1.addTableSwitch(1, var4 - 1);
      }

      for (int var8 = 0; var8 != var4; var8++) {
         ScriptNode var9 = this.scriptOrFnNodes[var8];
         if (var5) {
            if (var8 == 0) {
               var1.markTableSwitchDefault(var6);
               var7 = var1.getStackTop();
            } else {
               var1.markTableSwitchCase(var6, var8 - 1, var7);
            }
         }

         if (var9.getType() == 113) {
            OptFunctionNode var10 = OptFunctionNode.get(var9);
            if (var10.isTargetOfDirectCall()) {
               int var11 = var10.fnode.getParamCount();
               if (var11 != 0) {
                  for (int var12 = 0; var12 != var11; var12++) {
                     var1.add(190);
                     var1.addPush(var12);
                     int var13 = var1.acquireLabel();
                     int var14 = var1.acquireLabel();
                     var1.add(164, var13);
                     var1.addALoad(4);
                     var1.addPush(var12);
                     var1.add(50);
                     var1.add(167, var14);
                     var1.markLabel(var13);
                     pushUndefined(var1);
                     var1.markLabel(var14);
                     var1.adjustStackTop(-1);
                     var1.addPush(0.0);
                     var1.addALoad(4);
                  }
               }
            }
         }

         var1.addInvoke(184, this.mainClassName, this.getBodyMethodName(var9), this.getBodyMethodSignature(var9));
         var1.add(176);
      }

      var1.stopMethod((short)5);
   }

   private void generateMain(ClassFileWriter var1) {
      var1.startMethod("main", "([Ljava/lang/String;)V", (short)9);
      var1.add(187, var1.getClassName());
      var1.add(89);
      var1.addInvoke(183, var1.getClassName(), "<init>", "()V");
      var1.add(42);
      var1.addInvoke(184, this.mainMethodClass, "main", "(Lorg/mozilla/javascript/Script;[Ljava/lang/String;)V");
      var1.add(177);
      var1.stopMethod((short)1);
   }

   private static void generateExecute(ClassFileWriter var0) {
      var0.startMethod("exec", "(Lorg/mozilla/javascript/Context;Lorg/mozilla/javascript/Scriptable;)Ljava/lang/Object;", (short)17);
      boolean var1 = true;
      byte var2 = 2;
      var0.addLoadThis();
      var0.addALoad(1);
      var0.addALoad(2);
      var0.add(89);
      var0.add(1);
      var0.addInvoke(
         182,
         var0.getClassName(),
         "call",
         "(Lorg/mozilla/javascript/Context;Lorg/mozilla/javascript/Scriptable;Lorg/mozilla/javascript/Scriptable;[Ljava/lang/Object;)Ljava/lang/Object;"
      );
      var0.addALoad(1);
      var0.addInvoke(182, "org.mozilla.javascript.Context", "processMicrotasks", "()V");
      var0.add(176);
      var0.stopMethod((short)3);
   }

   private static void generateScriptCtor(ClassFileWriter var0) {
      var0.startMethod("<init>", "()V", (short)1);
      var0.addLoadThis();
      var0.addInvoke(183, "org.mozilla.javascript.NativeFunction", "<init>", "()V");
      var0.addLoadThis();
      var0.addPush(0);
      var0.add(181, var0.getClassName(), "_id", "I");
      var0.add(177);
      var0.stopMethod((short)1);
   }

   private void generateFunctionConstructor(ClassFileWriter var1) {
      boolean var2 = true;
      byte var3 = 2;
      byte var4 = 3;
      var1.startMethod("<init>", "(Lorg/mozilla/javascript/Scriptable;Lorg/mozilla/javascript/Context;I)V", (short)1);
      var1.addALoad(0);
      var1.addInvoke(183, "org.mozilla.javascript.NativeFunction", "<init>", "()V");
      var1.addLoadThis();
      var1.addILoad(3);
      var1.add(181, var1.getClassName(), "_id", "I");
      var1.addLoadThis();
      var1.addALoad(2);
      var1.addALoad(1);
      int var5 = this.scriptOrFnNodes[0].getType() == 140 ? 1 : 0;
      int var6 = this.scriptOrFnNodes.length;
      if (var5 == var6) {
         throw badTree();
      }

      boolean var7 = 2 <= var6 - var5;
      int var8 = 0;
      short var9 = 0;
      if (var7) {
         var1.addILoad(3);
         var8 = var1.addTableSwitch(var5 + 1, var6 - 1);
      }

      for (int var10 = var5; var10 != var6; var10++) {
         if (var7) {
            if (var10 == var5) {
               var1.markTableSwitchDefault(var8);
               var9 = var1.getStackTop();
            } else {
               var1.markTableSwitchCase(var8, var10 - 1 - var5, var9);
            }
         }

         OptFunctionNode var11 = OptFunctionNode.get(this.scriptOrFnNodes[var10]);
         var1.addInvoke(
            183, this.mainClassName, this.getFunctionInitMethodName(var11), "(Lorg/mozilla/javascript/Context;Lorg/mozilla/javascript/Scriptable;)V"
         );
         var1.add(177);
      }

      var1.stopMethod((short)4);
   }

   private void generateFunctionInit(ClassFileWriter var1, OptFunctionNode var2) {
      boolean var3 = true;
      byte var4 = 2;
      var1.startMethod(this.getFunctionInitMethodName(var2), "(Lorg/mozilla/javascript/Context;Lorg/mozilla/javascript/Scriptable;)V", (short)18);
      var1.addLoadThis();
      var1.addALoad(1);
      var1.addALoad(2);
      var1.addInvoke(
         182, "org/mozilla/javascript/NativeFunction", "initScriptFunction", "(Lorg/mozilla/javascript/Context;Lorg/mozilla/javascript/Scriptable;)V"
      );
      if (var2.fnode.getRegexpCount() != 0) {
         var1.addALoad(1);
         var1.addInvoke(184, this.mainClassName, "_reInit", "(Lorg/mozilla/javascript/Context;)V");
      }

      if (var2.fnode.getTemplateLiteralCount() != 0) {
         var1.addInvoke(184, this.mainClassName, "_qInit", "()V");
      }

      var1.add(177);
      var1.stopMethod((short)3);
   }

   private void generateNativeFunctionOverrides(ClassFileWriter var1, String var2) {
      var1.startMethod("getLanguageVersion", "()I", (short)1);
      var1.addPush(this.compilerEnv.getLanguageVersion());
      var1.add(172);
      var1.stopMethod((short)1);
      boolean var3 = false;
      boolean var4 = true;
      byte var5 = 2;
      byte var6 = 3;
      byte var7 = 4;
      byte var8 = 5;
      byte var9 = 6;
      byte var10 = 7;
      byte var11 = 8;

      for (int var12 = 0; var12 != 8; var12++) {
         if (var12 != 4 || var2 != null) {
            byte var13;
            switch (var12) {
               case 0:
                  var13 = 1;
                  var1.startMethod("getFunctionName", "()Ljava/lang/String;", (short)1);
                  break;
               case 1:
                  var13 = 1;
                  var1.startMethod("getParamCount", "()I", (short)1);
                  break;
               case 2:
                  var13 = 1;
                  var1.startMethod("getParamAndVarCount", "()I", (short)1);
                  break;
               case 3:
                  var13 = 2;
                  var1.startMethod("getParamOrVarName", "(I)Ljava/lang/String;", (short)1);
                  break;
               case 4:
                  var13 = 1;
                  var1.startMethod("getEncodedSource", "()Ljava/lang/String;", (short)1);
                  var1.addPush(var2);
                  break;
               case 5:
                  var13 = 3;
                  var1.startMethod("getParamOrVarConst", "(I)Z", (short)1);
                  break;
               case 6:
                  var13 = 1;
                  var1.startMethod("isGeneratorFunction", "()Z", (short)4);
                  break;
               case 7:
                  var13 = 1;
                  var1.startMethod("hasRestParameter", "()Z", (short)1);
                  break;
               default:
                  throw Kit.codeBug();
            }

            int var14 = this.scriptOrFnNodes.length;
            int var15 = 0;
            short var16 = 0;
            if (var14 > 1) {
               var1.addLoadThis();
               var1.add(180, var1.getClassName(), "_id", "I");
               var15 = var1.addTableSwitch(1, var14 - 1);
            }

            for (int var17 = 0; var17 != var14; var17++) {
               ScriptNode var18 = this.scriptOrFnNodes[var17];
               if (var17 == 0) {
                  if (var14 > 1) {
                     var1.markTableSwitchDefault(var15);
                     var16 = var1.getStackTop();
                  }
               } else {
                  var1.markTableSwitchCase(var15, var17 - 1, var16);
               }

               switch (var12) {
                  case 0:
                     if (var18.getType() == 140) {
                        var1.addPush("");
                     } else {
                        String var24 = ((FunctionNode)var18).getName();
                        var1.addPush(var24);
                     }

                     var1.add(176);
                     break;
                  case 1:
                     if (var18.hasRestParameter()) {
                        var1.addPush(var18.getParamCount() - 1);
                     } else {
                        var1.addPush(var18.getParamCount());
                     }

                     var1.add(172);
                     break;
                  case 2:
                     var1.addPush(var18.getParamAndVarCount());
                     var1.add(172);
                     break;
                  case 3:
                     int var23 = var18.getParamAndVarCount();
                     if (var23 == 0) {
                        var1.add(1);
                        var1.add(176);
                     } else if (var23 == 1) {
                        var1.addPush(var18.getParamOrVarName(0));
                        var1.add(176);
                     } else {
                        var1.addILoad(1);
                        int var25 = var1.addTableSwitch(1, var23 - 1);

                        for (int var26 = 0; var26 != var23; var26++) {
                           if (var1.getStackTop() != 0) {
                              Kit.codeBug();
                           }

                           String var27 = var18.getParamOrVarName(var26);
                           if (var26 == 0) {
                              var1.markTableSwitchDefault(var25);
                           } else {
                              var1.markTableSwitchCase(var25, var26 - 1, 0);
                           }

                           var1.addPush(var27);
                           var1.add(176);
                        }
                     }
                     break;
                  case 4:
                     var1.addPush(var18.getEncodedSourceStart());
                     var1.addPush(var18.getEncodedSourceEnd());
                     var1.addInvoke(182, "java/lang/String", "substring", "(II)Ljava/lang/String;");
                     var1.add(176);
                     break;
                  case 5:
                     int var19 = var18.getParamAndVarCount();
                     boolean[] var20 = var18.getParamAndVarConst();
                     if (var19 == 0) {
                        var1.add(3);
                        var1.add(172);
                     } else if (var19 == 1) {
                        var1.addPush(var20[0]);
                        var1.add(172);
                     } else {
                        var1.addILoad(1);
                        int var21 = var1.addTableSwitch(1, var19 - 1);

                        for (int var22 = 0; var22 != var19; var22++) {
                           if (var1.getStackTop() != 0) {
                              Kit.codeBug();
                           }

                           if (var22 == 0) {
                              var1.markTableSwitchDefault(var21);
                           } else {
                              var1.markTableSwitchCase(var21, var22 - 1, 0);
                           }

                           var1.addPush(var20[var22]);
                           var1.add(172);
                        }
                     }
                     break;
                  case 6:
                     if (var18 instanceof FunctionNode) {
                        var1.addPush(((FunctionNode)var18).isES6Generator());
                     } else {
                        var1.addPush(false);
                     }

                     var1.add(172);
                     break;
                  case 7:
                     var1.addPush(var18.hasRestParameter());
                     var1.add(172);
                     break;
                  default:
                     throw Kit.codeBug();
               }
            }

            var1.stopMethod(var13);
         }
      }
   }

   private void emitRegExpInit(ClassFileWriter var1) {
      int var2 = 0;

      for (int var3 = 0; var3 != this.scriptOrFnNodes.length; var3++) {
         var2 += this.scriptOrFnNodes[var3].getRegexpCount();
      }

      if (var2 != 0) {
         var1.startMethod("_reInit", "(Lorg/mozilla/javascript/Context;)V", (short)10);
         var1.addField("_reInitDone", "Z", (short)74);
         var1.add(178, this.mainClassName, "_reInitDone", "Z");
         int var12 = var1.acquireLabel();
         var1.add(153, var12);
         var1.add(177);
         var1.markLabel(var12);
         var1.addALoad(0);
         var1.addInvoke(
            184, "org/mozilla/javascript/ScriptRuntime", "checkRegExpProxy", "(Lorg/mozilla/javascript/Context;)Lorg/mozilla/javascript/RegExpProxy;"
         );
         var1.addAStore(1);

         for (int var4 = 0; var4 != this.scriptOrFnNodes.length; var4++) {
            ScriptNode var5 = this.scriptOrFnNodes[var4];
            int var6 = var5.getRegexpCount();

            for (int var7 = 0; var7 != var6; var7++) {
               String var8 = this.getCompiledRegexpName(var5, var7);
               String var9 = "Ljava/lang/Object;";
               String var10 = var5.getRegexpString(var7);
               String var11 = var5.getRegexpFlags(var7);
               var1.addField(var8, var9, (short)10);
               var1.addALoad(1);
               var1.addALoad(0);
               var1.addPush(var10);
               if (var11 == null) {
                  var1.add(1);
               } else {
                  var1.addPush(var11);
               }

               var1.addInvoke(
                  185,
                  "org/mozilla/javascript/RegExpProxy",
                  "compileRegExp",
                  "(Lorg/mozilla/javascript/Context;Ljava/lang/String;Ljava/lang/String;)Ljava/lang/Object;"
               );
               var1.add(179, this.mainClassName, var8, var9);
            }
         }

         var1.addPush(1);
         var1.add(179, this.mainClassName, "_reInitDone", "Z");
         var1.add(177);
         var1.stopMethod((short)2);
      }
   }

   private void emitTemplateLiteralInit(ClassFileWriter var1) {
      int var2 = 0;

      for (ScriptNode var6 : this.scriptOrFnNodes) {
         var2 += var6.getTemplateLiteralCount();
      }

      if (var2 != 0) {
         var1.startMethod("_qInit", "()V", (short)10);
         var1.addField("_qInitDone", "Z", (short)74);
         var1.add(178, this.mainClassName, "_qInitDone", "Z");
         int var16 = var1.acquireLabel();
         var1.add(153, var16);
         var1.add(177);
         var1.markLabel(var16);

         for (ScriptNode var7 : this.scriptOrFnNodes) {
            int var8 = var7.getTemplateLiteralCount();
            if (var8 != 0) {
               String var9 = this.getTemplateLiteralName(var7);
               String var10 = "[Ljava/lang/Object;";
               var1.addField(var9, var10, (short)10);
               var1.addPush(var8);
               var1.add(189, "java/lang/Object");

               for (int var11 = 0; var11 < var8; var11++) {
                  List var12 = var7.getTemplateLiteralStrings(var11);
                  var1.add(89);
                  var1.addPush(var11);
                  var1.addPush(var12.size() * 2);
                  var1.add(189, "java/lang/String");
                  int var13 = 0;

                  for (TemplateCharacters var15 : var12) {
                     var1.add(89);
                     var1.addPush(var13++);
                     if (var15.getValue() != null) {
                        var1.addPush(var15.getValue());
                     } else {
                        var1.add(1);
                     }

                     var1.add(83);
                     var1.add(89);
                     var1.addPush(var13++);
                     var1.addPush(var15.getRawValue());
                     var1.add(83);
                  }

                  var1.add(83);
               }

               var1.add(179, this.mainClassName, var9, var10);
            }
         }

         var1.addPush(true);
         var1.add(179, this.mainClassName, "_qInitDone", "Z");
         var1.add(177);
         var1.stopMethod((short)0);
      }
   }

   private void emitConstantDudeInitializers(ClassFileWriter var1) {
      int var2 = this.itsConstantListSize;
      if (var2 != 0) {
         var1.startMethod("<clinit>", "()V", (short)24);
         double[] var3 = this.itsConstantList;

         for (int var4 = 0; var4 != var2; var4++) {
            double var5 = var3[var4];
            String var7 = "_k" + var4;
            String var8 = getStaticConstantWrapperType(var5);
            var1.addField(var7, var8, (short)10);
            int var9 = (int)var5;
            if (var9 == var5) {
               var1.addPush(var9);
               var1.addInvoke(184, "java/lang/Integer", "valueOf", "(I)Ljava/lang/Integer;");
            } else {
               var1.addPush(var5);
               addDoubleWrap(var1);
            }

            var1.add(179, this.mainClassName, var7, var8);
         }

         var1.add(177);
         var1.stopMethod((short)0);
      }
   }

   void pushNumberAsObject(ClassFileWriter var1, double var2) {
      if (var2 == 0.0) {
         if (1.0 / var2 > 0.0) {
            var1.add(178, "org/mozilla/javascript/ScriptRuntime", "zeroObj", "Ljava/lang/Double;");
         } else {
            var1.addPush(var2);
            addDoubleWrap(var1);
         }
      } else {
         if (var2 == 1.0) {
            var1.add(178, "org/mozilla/javascript/optimizer/OptRuntime", "oneObj", "Ljava/lang/Double;");
            return;
         }

         if (var2 == -1.0) {
            var1.add(178, "org/mozilla/javascript/optimizer/OptRuntime", "minusOneObj", "Ljava/lang/Double;");
         } else if (Double.isNaN(var2)) {
            var1.add(178, "org/mozilla/javascript/ScriptRuntime", "NaNobj", "Ljava/lang/Double;");
         } else if (this.itsConstantListSize >= 2000) {
            var1.addPush(var2);
            addDoubleWrap(var1);
         } else {
            int var4 = this.itsConstantListSize;
            int var5 = 0;
            if (var4 == 0) {
               this.itsConstantList = new double[64];
            } else {
               double[] var6 = this.itsConstantList;

               while (var5 != var4 && var6[var5] != var2) {
                  var5++;
               }

               if (var4 == var6.length) {
                  var6 = new double[var4 * 2];
                  System.arraycopy(this.itsConstantList, 0, var6, 0, var4);
                  this.itsConstantList = var6;
               }
            }

            if (var5 == var4) {
               this.itsConstantList[var4] = var2;
               this.itsConstantListSize = var4 + 1;
            }

            String var9 = "_k" + var5;
            String var7 = getStaticConstantWrapperType(var2);
            var1.add(178, this.mainClassName, var9, var7);
         }
      }
   }

   private static void addDoubleWrap(ClassFileWriter var0) {
      var0.addInvoke(184, "org/mozilla/javascript/optimizer/OptRuntime", "wrapDouble", "(D)Ljava/lang/Double;");
   }

   private static String getStaticConstantWrapperType(double var0) {
      int var2 = (int)var0;
      return var2 == var0 ? "Ljava/lang/Integer;" : "Ljava/lang/Double;";
   }

   static void pushUndefined(ClassFileWriter var0) {
      var0.add(178, "org/mozilla/javascript/Undefined", "instance", "Ljava/lang/Object;");
   }

   int getIndex(ScriptNode var1) {
      return this.scriptOrFnIndexes.getExisting(var1);
   }

   String getDirectCtorName(ScriptNode var1) {
      return "_n" + this.getIndex(var1);
   }

   String getBodyMethodName(ScriptNode var1) {
      return "_c_" + this.cleanName(var1) + "_" + this.getIndex(var1);
   }

   String cleanName(ScriptNode var1) {
      String var2 = "";
      if (var1 instanceof FunctionNode) {
         Name var3 = ((FunctionNode)var1).getFunctionName();
         if (var3 == null) {
            var2 = "anonymous";
         } else {
            var2 = var3.getIdentifier();
         }
      } else {
         var2 = "script";
      }

      return var2;
   }

   String getBodyMethodSignature(ScriptNode var1) {
      StringBuilder var2 = new StringBuilder();
      var2.append('(');
      var2.append(this.mainClassSignature);
      var2.append("Lorg/mozilla/javascript/Context;Lorg/mozilla/javascript/Scriptable;Lorg/mozilla/javascript/Scriptable;");
      if (var1.getType() == 113) {
         OptFunctionNode var3 = OptFunctionNode.get(var1);
         if (var3.isTargetOfDirectCall()) {
            int var4 = var3.fnode.getParamCount();

            for (int var5 = 0; var5 != var4; var5++) {
               var2.append("Ljava/lang/Object;D");
            }
         }
      }

      var2.append("[Ljava/lang/Object;)Ljava/lang/Object;");
      return var2.toString();
   }

   String getFunctionInitMethodName(OptFunctionNode var1) {
      return "_i" + this.getIndex(var1.fnode);
   }

   String getCompiledRegexpName(ScriptNode var1, int var2) {
      return "_re" + this.getIndex(var1) + "_" + var2;
   }

   String getTemplateLiteralName(ScriptNode var1) {
      return "_q" + this.getIndex(var1);
   }

   static RuntimeException badTree() {
      throw new RuntimeException("Bad tree in codegen");
   }

   public void setMainMethodClass(String var1) {
      this.mainMethodClass = var1;
   }
}
