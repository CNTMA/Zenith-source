package org.mozilla.javascript;

public class Delegator implements Function, SymbolScriptable {
   protected Scriptable obj = null;

   public Delegator() {
   }

   public Delegator(Scriptable var1) {
      this.obj = var1;
   }

   protected Delegator newInstance() {
      try {
         return (Delegator)this.getClass().getDeclaredConstructor().newInstance();
      } catch (Exception var2) {
         throw Context.throwAsScriptRuntimeEx(var2);
      }
   }

   public Scriptable getDelegee() {
      return this.obj;
   }

   public void setDelegee(Scriptable var1) {
      this.obj = var1;
   }

   @Override
   public String getClassName() {
      return this.getDelegee().getClassName();
   }

   @Override
   public Object get(String var1, Scriptable var2) {
      return this.getDelegee().get(var1, var2);
   }

   @Override
   public Object get(Symbol var1, Scriptable var2) {
      Scriptable var3 = this.getDelegee();
      return var3 instanceof SymbolScriptable ? ((SymbolScriptable)var3).get(var1, var2) : Scriptable.NOT_FOUND;
   }

   @Override
   public Object get(int var1, Scriptable var2) {
      return this.getDelegee().get(var1, var2);
   }

   @Override
   public boolean has(String var1, Scriptable var2) {
      return this.getDelegee().has(var1, var2);
   }

   @Override
   public boolean has(Symbol var1, Scriptable var2) {
      Scriptable var3 = this.getDelegee();
      return var3 instanceof SymbolScriptable ? ((SymbolScriptable)var3).has(var1, var2) : false;
   }

   @Override
   public boolean has(int var1, Scriptable var2) {
      return this.getDelegee().has(var1, var2);
   }

   @Override
   public void put(String var1, Scriptable var2, Object var3) {
      this.getDelegee().put(var1, var2, var3);
   }

   @Override
   public void put(Symbol var1, Scriptable var2, Object var3) {
      Scriptable var4 = this.getDelegee();
      if (var4 instanceof SymbolScriptable) {
         ((SymbolScriptable)var4).put(var1, var2, var3);
      }
   }

   @Override
   public void put(int var1, Scriptable var2, Object var3) {
      this.getDelegee().put(var1, var2, var3);
   }

   @Override
   public void delete(String var1) {
      this.getDelegee().delete(var1);
   }

   @Override
   public void delete(Symbol var1) {
      Scriptable var2 = this.getDelegee();
      if (var2 instanceof SymbolScriptable) {
         ((SymbolScriptable)var2).delete(var1);
      }
   }

   @Override
   public void delete(int var1) {
      this.getDelegee().delete(var1);
   }

   @Override
   public Scriptable getPrototype() {
      return this.getDelegee().getPrototype();
   }

   @Override
   public void setPrototype(Scriptable var1) {
      this.getDelegee().setPrototype(var1);
   }

   @Override
   public Scriptable getParentScope() {
      return this.getDelegee().getParentScope();
   }

   @Override
   public void setParentScope(Scriptable var1) {
      this.getDelegee().setParentScope(var1);
   }

   @Override
   public Object[] getIds() {
      return this.getDelegee().getIds();
   }

   @Override
   public Object getDefaultValue(Class<?> var1) {
      return var1 != null && var1 != ScriptRuntime.ScriptableClass && var1 != ScriptRuntime.FunctionClass ? this.getDelegee().getDefaultValue(var1) : this;
   }

   @Override
   public boolean hasInstance(Scriptable var1) {
      return this.getDelegee().hasInstance(var1);
   }

   @Override
   public Object call(Context var1, Scriptable var2, Scriptable var3, Object[] var4) {
      return ((Function)this.getDelegee()).call(var1, var2, var3, var4);
   }

   @Override
   public Scriptable construct(Context var1, Scriptable var2, Object[] var3) {
      Scriptable var4 = this.getDelegee();
      if (var4 == null) {
         Delegator var5 = this.newInstance();
         Scriptable var6;
         if (var3.length == 0) {
            var6 = var1.newObject(var2);
         } else {
            var6 = ScriptRuntime.toObject(var1, var2, var3[0]);
         }

         var5.setDelegee(var6);
         return var5;
      } else {
         return ((Function)var4).construct(var1, var2, var3);
      }
   }
}
