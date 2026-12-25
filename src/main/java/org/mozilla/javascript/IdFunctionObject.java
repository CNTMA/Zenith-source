package org.mozilla.javascript;

public class IdFunctionObject extends BaseFunction {
   private static final long serialVersionUID = -5332312783643935019L;
   private final IdFunctionCall idcall;
   private final Object tag;
   private final int methodId;
   private int arity;
   private boolean useCallAsConstructor;
   private String functionName;

   public IdFunctionObject(IdFunctionCall var1, Object var2, int var3, int var4) {
      if (var4 < 0) {
         throw new IllegalArgumentException();
      }

      this.idcall = var1;
      this.tag = var2;
      this.methodId = var3;
      this.arity = var4;
   }

   public IdFunctionObject(IdFunctionCall var1, Object var2, int var3, String var4, int var5, Scriptable var6) {
      super(var6, null);
      if (var5 < 0) {
         throw new IllegalArgumentException();
      }

      if (var4 == null) {
         throw new IllegalArgumentException();
      }

      this.idcall = var1;
      this.tag = var2;
      this.methodId = var3;
      this.arity = var5;
      this.functionName = var4;
   }

   public void initFunction(String var1, Scriptable var2) {
      if (var1 == null) {
         throw new IllegalArgumentException();
      }

      if (var2 == null) {
         throw new IllegalArgumentException();
      }

      this.functionName = var1;
      this.setParentScope(var2);
   }

   public final boolean hasTag(Object var1) {
      return var1 == null ? this.tag == null : var1.equals(this.tag);
   }

   public Object getTag() {
      return this.tag;
   }

   public final int methodId() {
      return this.methodId;
   }

   public final void markAsConstructor(Scriptable var1) {
      this.useCallAsConstructor = true;
      this.setImmunePrototypeProperty(var1);
   }

   public final void addAsProperty(Scriptable var1) {
      ScriptableObject.defineProperty(var1, this.functionName, this, 2);
   }

   public void exportAsScopeProperty() {
      this.addAsProperty(this.getParentScope());
   }

   @Override
   public Scriptable getPrototype() {
      Scriptable var1 = super.getPrototype();
      if (var1 == null) {
         var1 = getFunctionPrototype(this.getParentScope());
         this.setPrototype(var1);
      }

      return var1;
   }

   @Override
   public Object call(Context var1, Scriptable var2, Scriptable var3, Object[] var4) {
      return this.idcall.execIdCall(this, var1, var2, var3, var4);
   }

   @Override
   public Scriptable createObject(Context var1, Scriptable var2) {
      if (this.useCallAsConstructor) {
         return null;
      } else {
         throw ScriptRuntime.typeErrorById("msg.not.ctor", this.functionName);
      }
   }

   @Override
   String decompile(int var1, int var2) {
      StringBuilder var3 = new StringBuilder();
      boolean var4 = 0 != (var2 & 1);
      if (!var4) {
         var3.append("function ");
         var3.append(this.getFunctionName());
         var3.append("() { ");
      }

      var3.append("[native code for ");
      if (this.idcall instanceof Scriptable) {
         Scriptable var5 = (Scriptable)this.idcall;
         var3.append(var5.getClassName());
         var3.append('.');
      }

      var3.append(this.getFunctionName());
      var3.append(", arity=");
      var3.append(this.getArity());
      var3.append(var4 ? "]\n" : "] }\n");
      return var3.toString();
   }

   @Override
   public int getArity() {
      return this.arity;
   }

   @Override
   public int getLength() {
      return this.getArity();
   }

   @Override
   public String getFunctionName() {
      return this.functionName == null ? "" : this.functionName;
   }

   public final RuntimeException unknown() {
      return new IllegalArgumentException("BAD FUNCTION ID=" + this.methodId + " MASTER=" + this.idcall);
   }

   static boolean equalObjectGraphs(IdFunctionObject var0, IdFunctionObject var1, EqualObjectGraphs var2) {
      return var0.methodId == var1.methodId && var0.hasTag(var1.tag) && var2.equalGraphs(var0.idcall, var1.idcall);
   }
}
