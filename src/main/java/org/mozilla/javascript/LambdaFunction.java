package org.mozilla.javascript;

public class LambdaFunction extends BaseFunction {
   private static final long serialVersionUID = -8388132362854748293L;
   private final transient Callable target;
   private final String name;
   private final int length;

   public LambdaFunction(Scriptable var1, String var2, int var3, Callable var4) {
      this.target = var4;
      this.name = var2;
      this.length = var3;
      ScriptRuntime.setFunctionProtoAndParent(this, Context.getCurrentContext(), var1);
      this.setupDefaultPrototype();
   }

   public LambdaFunction(Scriptable var1, int var2, Callable var3) {
      this.target = var3;
      this.length = var2;
      this.name = "";
      ScriptRuntime.setFunctionProtoAndParent(this, Context.getCurrentContext(), var1);
   }

   @Override
   public Object call(Context var1, Scriptable var2, Scriptable var3, Object[] var4) {
      return this.target.call(var1, var2, var3, var4);
   }

   @Override
   public Scriptable construct(Context var1, Scriptable var2, Object[] var3) {
      throw ScriptRuntime.typeErrorById("msg.no.new", this.getFunctionName());
   }

   @Override
   public int getLength() {
      return this.length;
   }

   @Override
   public int getArity() {
      return this.length;
   }

   @Override
   public String getFunctionName() {
      return this.name;
   }
}
