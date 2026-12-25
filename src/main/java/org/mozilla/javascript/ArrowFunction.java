package org.mozilla.javascript;

public class ArrowFunction extends BaseFunction {
   private static final long serialVersionUID = -7377989503697220633L;
   private final Callable targetFunction;
   private final Scriptable boundThis;

   public ArrowFunction(Context var1, Scriptable var2, Callable var3, Scriptable var4) {
      this.targetFunction = var3;
      this.boundThis = var4;
      ScriptRuntime.setFunctionProtoAndParent(this, var1, var2, false);
      BaseFunction var5 = ScriptRuntime.typeErrorThrower(var1);
      NativeObject var6 = new NativeObject();
      ScriptRuntime.setBuiltinProtoAndParent(var6, var2, TopLevel.Builtins.Object);
      var6.put("get", var6, var5);
      var6.put("set", var6, var5);
      var6.put("enumerable", var6, Boolean.FALSE);
      var6.put("configurable", var6, Boolean.FALSE);
      var6.preventExtensions();
      this.defineOwnProperty(var1, "caller", var6, false);
      this.defineOwnProperty(var1, "arguments", var6, false);
   }

   @Override
   public Object call(Context var1, Scriptable var2, Scriptable var3, Object[] var4) {
      Scriptable var5 = this.boundThis != null ? this.boundThis : ScriptRuntime.getTopCallScope(var1);
      return this.targetFunction.call(var1, var2, var5, var4);
   }

   @Override
   public Scriptable construct(Context var1, Scriptable var2, Object[] var3) {
      throw ScriptRuntime.typeErrorById("msg.not.ctor", this.decompile(0, 0));
   }

   @Override
   public boolean hasInstance(Scriptable var1) {
      if (this.targetFunction instanceof Function) {
         return ((Function)this.targetFunction).hasInstance(var1);
      } else {
         throw ScriptRuntime.typeErrorById("msg.not.ctor");
      }
   }

   @Override
   public int getLength() {
      return this.targetFunction instanceof BaseFunction ? ((BaseFunction)this.targetFunction).getLength() : 0;
   }

   @Override
   public int getArity() {
      return this.getLength();
   }

   @Override
   String decompile(int var1, int var2) {
      return this.targetFunction instanceof BaseFunction ? ((BaseFunction)this.targetFunction).decompile(var1, var2) : super.decompile(var1, var2);
   }

   static boolean equalObjectGraphs(ArrowFunction var0, ArrowFunction var1, EqualObjectGraphs var2) {
      return var2.equalGraphs(var0.boundThis, var1.boundThis) && var2.equalGraphs(var0.targetFunction, var1.targetFunction);
   }
}
