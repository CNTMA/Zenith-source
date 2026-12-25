package org.mozilla.javascript;

public class BoundFunction extends BaseFunction {
   private static final long serialVersionUID = 2118137342826470729L;
   private final Callable targetFunction;
   private final Scriptable boundThis;
   private final Object[] boundArgs;
   private final int length;

   public BoundFunction(Context var1, Scriptable var2, Callable var3, Scriptable var4, Object[] var5) {
      this.targetFunction = var3;
      this.boundThis = var4;
      this.boundArgs = var5;
      if (var3 instanceof BaseFunction) {
         this.length = Math.max(0, ((BaseFunction)var3).getLength() - var5.length);
      } else {
         this.length = 0;
      }

      ScriptRuntime.setFunctionProtoAndParent(this, var1, var2, false);
      BaseFunction var6 = ScriptRuntime.typeErrorThrower(var1);
      NativeObject var7 = new NativeObject();
      ScriptRuntime.setBuiltinProtoAndParent(var7, var2, TopLevel.Builtins.Object);
      var7.put("get", var7, var6);
      var7.put("set", var7, var6);
      var7.put("enumerable", var7, Boolean.FALSE);
      var7.put("configurable", var7, Boolean.FALSE);
      var7.preventExtensions();
      this.defineOwnProperty(var1, "caller", var7, false);
      this.defineOwnProperty(var1, "arguments", var7, false);
   }

   @Override
   public Object call(Context var1, Scriptable var2, Scriptable var3, Object[] var4) {
      Scriptable var5 = this.boundThis;
      if (var5 == null && ScriptRuntime.hasTopCall(var1)) {
         var5 = ScriptRuntime.getTopCallScope(var1);
      }

      if (var5 == null) {
         var5 = getTopLevelScope(var2);
      }

      return this.targetFunction.call(var1, var2, var5, concat(this.boundArgs, var4));
   }

   @Override
   public Scriptable construct(Context var1, Scriptable var2, Object[] var3) {
      if (this.targetFunction instanceof Function) {
         return ((Function)this.targetFunction).construct(var1, var2, concat(this.boundArgs, var3));
      } else {
         throw ScriptRuntime.typeErrorById("msg.not.ctor");
      }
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
      return this.length;
   }

   @Override
   public String getFunctionName() {
      return this.targetFunction instanceof BaseFunction ? "bound " + ((BaseFunction)this.targetFunction).getFunctionName() : "";
   }

   private static Object[] concat(Object[] var0, Object[] var1) {
      Object[] var2 = new Object[var0.length + var1.length];
      System.arraycopy(var0, 0, var2, 0, var0.length);
      System.arraycopy(var1, 0, var2, var0.length, var1.length);
      return var2;
   }

   static boolean equalObjectGraphs(BoundFunction var0, BoundFunction var1, EqualObjectGraphs var2) {
      return var2.equalGraphs(var0.boundThis, var1.boundThis)
         && var2.equalGraphs(var0.targetFunction, var1.targetFunction)
         && var2.equalGraphs(var0.boundArgs, var1.boundArgs);
   }
}
