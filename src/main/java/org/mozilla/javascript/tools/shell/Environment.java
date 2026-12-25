package org.mozilla.javascript.tools.shell;

import java.util.Properties;
import org.mozilla.javascript.ScriptRuntime;
import org.mozilla.javascript.Scriptable;
import org.mozilla.javascript.ScriptableObject;

public class Environment extends ScriptableObject {
   static final long serialVersionUID = -430727378460177065L;
   private Environment thePrototypeInstance = null;

   public static void defineClass(ScriptableObject var0) {
      try {
         ScriptableObject.defineClass(var0, Environment.class);
      } catch (Exception var2) {
         throw new Error(var2.getMessage());
      }
   }

   @Override
   public String getClassName() {
      return "Environment";
   }

   public Environment() {
      if (this.thePrototypeInstance == null) {
         this.thePrototypeInstance = this;
      }
   }

   public Environment(ScriptableObject var1) {
      this.setParentScope(var1);
      Object var2 = ScriptRuntime.getTopLevelProp(var1, "Environment");
      if (var2 != null && var2 instanceof Scriptable) {
         Scriptable var3 = (Scriptable)var2;
         this.setPrototype((Scriptable)var3.get("prototype", var3));
      }
   }

   @Override
   public boolean has(String var1, Scriptable var2) {
      return this == this.thePrototypeInstance ? super.has(var1, var2) : System.getProperty(var1) != null;
   }

   @Override
   public Object get(String var1, Scriptable var2) {
      if (this == this.thePrototypeInstance) {
         return super.get(var1, var2);
      }

      String var3 = System.getProperty(var1);
      return var3 != null ? ScriptRuntime.toObject(this.getParentScope(), var3) : Scriptable.NOT_FOUND;
   }

   @Override
   public void put(String var1, Scriptable var2, Object var3) {
      if (this == this.thePrototypeInstance) {
         super.put(var1, var2, var3);
      } else {
         System.getProperties().put(var1, ScriptRuntime.toString(var3));
      }
   }

   private Object[] collectIds() {
      Properties var1 = System.getProperties();
      return var1.keySet().toArray();
   }

   @Override
   public Object[] getIds() {
      return this == this.thePrototypeInstance ? super.getIds() : this.collectIds();
   }

   @Override
   public Object[] getAllIds() {
      return this == this.thePrototypeInstance ? super.getAllIds() : this.collectIds();
   }
}
