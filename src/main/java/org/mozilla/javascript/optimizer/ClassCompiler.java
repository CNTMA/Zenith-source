package org.mozilla.javascript.optimizer;

import org.mozilla.javascript.CompilerEnvirons;
import org.mozilla.javascript.IRFactory;
import org.mozilla.javascript.JavaAdapter;
import org.mozilla.javascript.ObjToIntMap;
import org.mozilla.javascript.Parser;
import org.mozilla.javascript.ScriptRuntime;
import org.mozilla.javascript.ast.AstRoot;
import org.mozilla.javascript.ast.FunctionNode;
import org.mozilla.javascript.ast.ScriptNode;

public class ClassCompiler {
   private String mainMethodClassName;
   private CompilerEnvirons compilerEnv;
   private Class<?> targetExtends;
   private Class<?>[] targetImplements;

   public ClassCompiler(CompilerEnvirons var1) {
      if (var1 == null) {
         throw new IllegalArgumentException();
      }

      this.compilerEnv = var1;
      this.mainMethodClassName = "org.mozilla.javascript.optimizer.OptRuntime";
   }

   public void setMainMethodClass(String var1) {
      this.mainMethodClassName = var1;
   }

   public String getMainMethodClass() {
      return this.mainMethodClassName;
   }

   public CompilerEnvirons getCompilerEnv() {
      return this.compilerEnv;
   }

   public Class<?> getTargetExtends() {
      return this.targetExtends;
   }

   public void setTargetExtends(Class<?> var1) {
      this.targetExtends = var1;
   }

   public Class<?>[] getTargetImplements() {
      return this.targetImplements == null ? null : (Class[])this.targetImplements.clone();
   }

   public void setTargetImplements(Class<?>[] var1) {
      this.targetImplements = var1 == null ? null : (Class[])var1.clone();
   }

   protected String makeAuxiliaryClassName(String var1, String var2) {
      return var1 + var2;
   }

   public Object[] compileToClassFiles(String var1, String var2, int var3, String var4) {
      Parser var5 = new Parser(this.compilerEnv);
      AstRoot var6 = var5.parse(var1, var2, var3);
      IRFactory var7 = new IRFactory(this.compilerEnv);
      ScriptNode var8 = var7.transformTree(var6);
      Object var22 = null;
      Object var21 = null;
      Object var20 = null;
      Class var9 = this.getTargetExtends();
      Class[] var10 = this.getTargetImplements();
      boolean var12 = var10 == null && var9 == null;
      String var11;
      if (var12) {
         var11 = var4;
      } else {
         var11 = this.makeAuxiliaryClassName(var4, "1");
      }

      Codegen var13 = new Codegen();
      var13.setMainMethodClass(this.mainMethodClassName);
      byte[] var14 = var13.compileToClassFile(this.compilerEnv, var11, var8, var8.getEncodedSource(), false);
      if (var12) {
         return new Object[]{var11, var14};
      }

      int var15 = var8.getFunctionCount();
      ObjToIntMap var16 = new ObjToIntMap(var15);

      for (int var17 = 0; var17 != var15; var17++) {
         FunctionNode var18 = var8.getFunctionNode(var17);
         String var19 = var18.getName();
         if (var19 != null && var19.length() != 0) {
            var16.put(var19, var18.getParamCount());
         }
      }

      if (var9 == null) {
         var9 = ScriptRuntime.ObjectClass;
      }

      byte[] var23 = JavaAdapter.createAdapterCode(var16, var4, var9, var10, var11);
      return new Object[]{var4, var23, var11, var14};
   }
}
