package org.mozilla.javascript;

import java.io.Serializable;

public class NativeWith implements Serializable, IdFunctionCall, Scriptable, SymbolScriptable {
   private static final long serialVersionUID = 1L;
   private static final Object FTAG = "With";
   private static final int Id_constructor = 1;
   protected Scriptable prototype;
   protected Scriptable parent;

   static void init(Scriptable var0, boolean var1) {
      NativeWith var2 = new NativeWith();
      var2.setParentScope(var0);
      var2.setPrototype(ScriptableObject.getObjectPrototype(var0));
      IdFunctionObject var3 = new IdFunctionObject(var2, FTAG, 1, "With", 0, var0);
      var3.markAsConstructor(var2);
      if (var1) {
         var3.sealObject();
      }

      var3.exportAsScopeProperty();
   }

   private NativeWith() {
   }

   protected NativeWith(Scriptable var1, Scriptable var2) {
      this.parent = var1;
      this.prototype = var2;
   }

   @Override
   public String getClassName() {
      return "With";
   }

   @Override
   public boolean has(String var1, Scriptable var2) {
      return this.prototype.has(var1, this.prototype);
   }

   @Override
   public boolean has(Symbol var1, Scriptable var2) {
      return this.prototype instanceof SymbolScriptable ? ((SymbolScriptable)this.prototype).has(var1, this.prototype) : false;
   }

   @Override
   public boolean has(int var1, Scriptable var2) {
      return this.prototype.has(var1, this.prototype);
   }

   @Override
   public Object get(String var1, Scriptable var2) {
      if (var2 == this) {
         var2 = this.prototype;
      }

      return this.prototype.get(var1, var2);
   }

   @Override
   public Object get(Symbol var1, Scriptable var2) {
      if (var2 == this) {
         var2 = this.prototype;
      }

      return this.prototype instanceof SymbolScriptable ? ((SymbolScriptable)this.prototype).get(var1, var2) : Scriptable.NOT_FOUND;
   }

   @Override
   public Object get(int var1, Scriptable var2) {
      if (var2 == this) {
         var2 = this.prototype;
      }

      return this.prototype.get(var1, var2);
   }

   @Override
   public void put(String var1, Scriptable var2, Object var3) {
      if (var2 == this) {
         var2 = this.prototype;
      }

      this.prototype.put(var1, var2, var3);
   }

   @Override
   public void put(Symbol var1, Scriptable var2, Object var3) {
      if (var2 == this) {
         var2 = this.prototype;
      }

      if (this.prototype instanceof SymbolScriptable) {
         ((SymbolScriptable)this.prototype).put(var1, var2, var3);
      }
   }

   @Override
   public void put(int var1, Scriptable var2, Object var3) {
      if (var2 == this) {
         var2 = this.prototype;
      }

      this.prototype.put(var1, var2, var3);
   }

   @Override
   public void delete(String var1) {
      this.prototype.delete(var1);
   }

   @Override
   public void delete(Symbol var1) {
      if (this.prototype instanceof SymbolScriptable) {
         ((SymbolScriptable)this.prototype).delete(var1);
      }
   }

   @Override
   public void delete(int var1) {
      this.prototype.delete(var1);
   }

   @Override
   public Scriptable getPrototype() {
      return this.prototype;
   }

   @Override
   public void setPrototype(Scriptable var1) {
      this.prototype = var1;
   }

   @Override
   public Scriptable getParentScope() {
      return this.parent;
   }

   @Override
   public void setParentScope(Scriptable var1) {
      this.parent = var1;
   }

   @Override
   public Object[] getIds() {
      return this.prototype.getIds();
   }

   @Override
   public Object getDefaultValue(Class<?> var1) {
      return this.prototype.getDefaultValue(var1);
   }

   @Override
   public boolean hasInstance(Scriptable var1) {
      return this.prototype.hasInstance(var1);
   }

   protected Object updateDotQuery(boolean var1) {
      throw new IllegalStateException();
   }

   @Override
   public Object execIdCall(IdFunctionObject var1, Context var2, Scriptable var3, Scriptable var4, Object[] var5) {
      if (var1.hasTag(FTAG) && var1.methodId() == 1) {
         throw Context.reportRuntimeErrorById("msg.cant.call.indirect", "With");
      } else {
         throw var1.unknown();
      }
   }

   static boolean isWithFunction(Object var0) {
      if (!(var0 instanceof IdFunctionObject)) {
         return false;
      }

      IdFunctionObject var1 = (IdFunctionObject)var0;
      return var1.hasTag(FTAG) && var1.methodId() == 1;
   }

   static Object newWithSpecial(Context var0, Scriptable var1, Object[] var2) {
      ScriptRuntime.checkDeprecated(var0, "With");
      var1 = ScriptableObject.getTopLevelScope(var1);
      NativeWith var3 = new NativeWith();
      var3.setPrototype(var2.length == 0 ? ScriptableObject.getObjectPrototype(var1) : ScriptRuntime.toObject(var0, var1, var2[0]));
      var3.setParentScope(var1);
      return var3;
   }
}
