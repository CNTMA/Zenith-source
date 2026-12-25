package org.mozilla.javascript;

public class LambdaConstructor extends LambdaFunction {
   private static final long serialVersionUID = 2691205302914111400L;
   public static final int CONSTRUCTOR_FUNCTION = 1;
   public static final int CONSTRUCTOR_NEW = 2;
   public static final int CONSTRUCTOR_DEFAULT = 3;
   private final transient Constructable targetConstructor;
   private final int flags;

   public LambdaConstructor(Scriptable var1, String var2, int var3, Constructable var4) {
      super(var1, var2, var3, null);
      this.targetConstructor = var4;
      this.flags = 3;
   }

   public LambdaConstructor(Scriptable var1, String var2, int var3, int var4, Constructable var5) {
      super(var1, var2, var3, null);
      this.targetConstructor = var5;
      this.flags = var4;
   }

   @Override
   public Object call(Context var1, Scriptable var2, Scriptable var3, Object[] var4) {
      if ((this.flags & 1) == 0) {
         throw ScriptRuntime.typeErrorById("msg.constructor.no.function", this.getFunctionName());
      } else {
         return this.targetConstructor.construct(var1, var2, var4);
      }
   }

   @Override
   public Scriptable construct(Context var1, Scriptable var2, Object[] var3) {
      if ((this.flags & 2) == 0) {
         throw ScriptRuntime.typeErrorById("msg.no.new", this.getFunctionName());
      }

      Scriptable var4 = this.targetConstructor.construct(var1, var2, var3);
      var4.setPrototype(this.getClassPrototype());
      var4.setParentScope(var2);
      return var4;
   }

   public void definePrototypeMethod(Scriptable var1, String var2, int var3, Callable var4) {
      LambdaFunction var5 = new LambdaFunction(var1, var2, var3, var4);
      ScriptableObject var6 = this.getPrototypeScriptable();
      var6.defineProperty(var2, var5, 0);
   }

   public void definePrototypeMethod(Scriptable var1, String var2, int var3, Callable var4, int var5, int var6) {
      LambdaFunction var7 = new LambdaFunction(var1, var2, var3, var4);
      var7.setStandardPropertyAttributes(var6);
      ScriptableObject var8 = this.getPrototypeScriptable();
      var8.defineProperty(var2, var7, var5);
   }

   public void definePrototypeProperty(String var1, Object var2, int var3) {
      ScriptableObject var4 = this.getPrototypeScriptable();
      var4.defineProperty(var1, var2, var3);
   }

   public void definePrototypeProperty(Symbol var1, Object var2, int var3) {
      ScriptableObject var4 = this.getPrototypeScriptable();
      var4.defineProperty(var1, var2, var3);
   }

   public void defineConstructorMethod(Scriptable var1, String var2, int var3, Callable var4, int var5) {
      LambdaFunction var6 = new LambdaFunction(var1, var2, var3, var4);
      this.defineProperty(var2, var6, var5);
   }

   public void defineConstructorMethod(Scriptable var1, Symbol var2, String var3, int var4, Callable var5, int var6) {
      LambdaFunction var7 = new LambdaFunction(var1, var3, var4, var5);
      this.defineProperty(var2, var7, var6);
   }

   public void defineConstructorMethod(Scriptable var1, String var2, int var3, Callable var4, int var5, int var6) {
      LambdaFunction var7 = new LambdaFunction(var1, var2, var3, var4);
      var7.setStandardPropertyAttributes(var6);
      this.defineProperty(var2, var7, var5);
   }

   public static <T> T convertThisObject(Scriptable var0, Class<T> var1) {
      if (!var1.isInstance(var0)) {
         throw ScriptRuntime.typeErrorById("msg.this.not.instance");
      } else {
         return (T)var0;
      }
   }

   private ScriptableObject getPrototypeScriptable() {
      Object var1 = this.getPrototypeProperty();
      if (!(var1 instanceof ScriptableObject)) {
         throw ScriptRuntime.typeError("Not properly a lambda constructor");
      } else {
         return (ScriptableObject)var1;
      }
   }
}
