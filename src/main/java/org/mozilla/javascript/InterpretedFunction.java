package org.mozilla.javascript;

import org.mozilla.javascript.debug.DebuggableScript;

final class InterpretedFunction extends NativeFunction implements Script {
   private static final long serialVersionUID = 541475680333911468L;
   InterpreterData idata;
   SecurityController securityController;
   Object securityDomain;

   private InterpretedFunction(InterpreterData var1, Object var2) {
      this.idata = var1;
      Context var3 = Context.getContext();
      SecurityController var4 = var3.getSecurityController();
      Object var5;
      if (var4 != null) {
         var5 = var4.getDynamicSecurityDomain(var2);
      } else {
         if (var2 != null) {
            throw new IllegalArgumentException();
         }

         var5 = null;
      }

      this.securityController = var4;
      this.securityDomain = var5;
   }

   private InterpretedFunction(InterpretedFunction var1, int var2) {
      this.idata = var1.idata.itsNestedFunctions[var2];
      this.securityController = var1.securityController;
      this.securityDomain = var1.securityDomain;
   }

   static InterpretedFunction createScript(InterpreterData var0, Object var1) {
      return new InterpretedFunction(var0, var1);
   }

   static InterpretedFunction createFunction(Context var0, Scriptable var1, InterpreterData var2, Object var3) {
      InterpretedFunction var4 = new InterpretedFunction(var2, var3);
      var4.initScriptFunction(var0, var1, var4.idata.isES6Generator);
      return var4;
   }

   static InterpretedFunction createFunction(Context var0, Scriptable var1, InterpretedFunction var2, int var3) {
      InterpretedFunction var4 = new InterpretedFunction(var2, var3);
      var4.initScriptFunction(var0, var1, var4.idata.isES6Generator);
      return var4;
   }

   @Override
   public String getFunctionName() {
      return this.idata.itsName == null ? "" : this.idata.itsName;
   }

   @Override
   public Object call(Context var1, Scriptable var2, Scriptable var3, Object[] var4) {
      return !ScriptRuntime.hasTopCall(var1)
         ? ScriptRuntime.doTopCall(this, var1, var2, var3, var4, this.idata.isStrict)
         : Interpreter.interpret(this, var1, var2, var3, var4);
   }

   @Override
   public Object exec(Context var1, Scriptable var2) {
      if (!this.isScript()) {
         throw new IllegalStateException();
      }

      Object var3;
      if (!ScriptRuntime.hasTopCall(var1)) {
         var3 = ScriptRuntime.doTopCall(this, var1, var2, var2, ScriptRuntime.emptyArgs, this.idata.isStrict);
      } else {
         var3 = Interpreter.interpret(this, var1, var2, var2, ScriptRuntime.emptyArgs);
      }

      var1.processMicrotasks();
      return var3;
   }

   public boolean isScript() {
      return this.idata.itsFunctionType == 0;
   }

   @Override
   public String getEncodedSource() {
      return Interpreter.getEncodedSource(this.idata);
   }

   @Override
   public DebuggableScript getDebuggableView() {
      return this.idata;
   }

   @Override
   public Object resumeGenerator(Context var1, Scriptable var2, int var3, Object var4, Object var5) {
      return Interpreter.resumeGenerator(var1, var2, var3, var4, var5);
   }

   @Override
   protected int getLanguageVersion() {
      return this.idata.languageVersion;
   }

   @Override
   protected int getParamCount() {
      return this.idata.argsHasRest ? this.idata.argCount - 1 : this.idata.argCount;
   }

   @Override
   protected int getParamAndVarCount() {
      return this.idata.argNames.length;
   }

   @Override
   protected String getParamOrVarName(int var1) {
      return this.idata.argNames[var1];
   }

   @Override
   protected boolean getParamOrVarConst(int var1) {
      return this.idata.argIsConst[var1];
   }

   boolean hasFunctionNamed(String var1) {
      for (int var2 = 0; var2 < this.idata.getFunctionCount(); var2++) {
         InterpreterData var3 = (InterpreterData)this.idata.getFunction(var2);
         if (!var3.declaredAsFunctionExpression && var1.equals(var3.getFunctionName())) {
            return false;
         }
      }

      return true;
   }
}
