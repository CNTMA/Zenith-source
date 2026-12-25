package org.mozilla.javascript;

import org.mozilla.javascript.debug.DebuggableScript;

public abstract class NativeFunction extends BaseFunction {
   private static final long serialVersionUID = 8713897114082216401L;

   public final void initScriptFunction(Context var1, Scriptable var2) {
      this.initScriptFunction(var1, var2, this.isGeneratorFunction());
   }

   public final void initScriptFunction(Context var1, Scriptable var2, boolean var3) {
      ScriptRuntime.setFunctionProtoAndParent(this, var1, var2, var3);
   }

   @Override
   final String decompile(int var1, int var2) {
      String var3 = this.getEncodedSource();
      if (var3 == null) {
         return super.decompile(var1, var2);
      }

      UintMap var4 = new UintMap(1);
      var4.put(1, var1);
      return Decompiler.decompile(var3, var2, var4);
   }

   @Override
   public int getLength() {
      int var1 = this.getParamCount();
      if (this.getLanguageVersion() != 120) {
         return var1;
      }

      Context var2 = Context.getContext();
      NativeCall var3 = ScriptRuntime.findFunctionActivation(var2, this);
      return var3 == null ? var1 : var3.originalArgs.length;
   }

   @Override
   public int getArity() {
      return this.getParamCount();
   }

   @Deprecated
   public String jsGet_name() {
      return this.getFunctionName();
   }

   public String getEncodedSource() {
      return null;
   }

   public DebuggableScript getDebuggableView() {
      return null;
   }

   public Object resumeGenerator(Context var1, Scriptable var2, int var3, Object var4, Object var5) {
      throw new EvaluatorException("resumeGenerator() not implemented");
   }

   protected abstract int getLanguageVersion();

   protected abstract int getParamCount();

   protected abstract int getParamAndVarCount();

   protected abstract String getParamOrVarName(int var1);

   protected boolean getParamOrVarConst(int var1) {
      return false;
   }
}
