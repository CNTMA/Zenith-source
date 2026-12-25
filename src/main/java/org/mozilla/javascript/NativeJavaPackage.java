package org.mozilla.javascript;

import java.io.IOException;
import java.io.ObjectInputStream;
import java.util.HashSet;
import java.util.Set;

public class NativeJavaPackage extends ScriptableObject {
   private static final long serialVersionUID = 7445054382212031523L;
   private String packageName;
   private transient ClassLoader classLoader;
   private Set<String> negativeCache = null;

   NativeJavaPackage(boolean var1, String var2, ClassLoader var3) {
      this.packageName = var2;
      this.classLoader = var3;
   }

   @Deprecated
   public NativeJavaPackage(String var1, ClassLoader var2) {
      this(false, var1, var2);
   }

   @Deprecated
   public NativeJavaPackage(String var1) {
      this(false, var1, Context.getCurrentContext().getApplicationClassLoader());
   }

   @Override
   public String getClassName() {
      return "JavaPackage";
   }

   @Override
   public boolean has(String var1, Scriptable var2) {
      return true;
   }

   @Override
   public boolean has(int var1, Scriptable var2) {
      return false;
   }

   @Override
   public void put(String var1, Scriptable var2, Object var3) {
   }

   @Override
   public void put(int var1, Scriptable var2, Object var3) {
      throw Context.reportRuntimeErrorById("msg.pkg.int");
   }

   @Override
   public Object get(String var1, Scriptable var2) {
      return this.getPkgProperty(var1, var2, true);
   }

   @Override
   public Object get(int var1, Scriptable var2) {
      return NOT_FOUND;
   }

   NativeJavaPackage forcePackage(String var1, Scriptable var2) {
      Object var3 = super.get(var1, this);
      if (var3 != null && var3 instanceof NativeJavaPackage) {
         return (NativeJavaPackage)var3;
      }

      String var4 = this.packageName.length() == 0 ? var1 : this.packageName + "." + var1;
      NativeJavaPackage var5 = new NativeJavaPackage(true, var4, this.classLoader);
      ScriptRuntime.setObjectProtoAndParent(var5, var2);
      super.put(var1, this, var5);
      return var5;
   }

   synchronized Object getPkgProperty(String var1, Scriptable var2, boolean var3) {
      Object var4 = super.get(var1, var2);
      if (var4 != NOT_FOUND) {
         return var4;
      }

      if (this.negativeCache != null && this.negativeCache.contains(var1)) {
         return null;
      }

      String var5 = this.packageName.length() == 0 ? var1 : this.packageName + '.' + var1;
      Context var6 = Context.getContext();
      ClassShutter var7 = var6.getClassShutter();
      Scriptable var8 = null;
      if (var7 == null || var7.visibleToScripts(var5)) {
         Class var9 = null;
         if (this.classLoader != null) {
            var9 = Kit.classOrNull(this.classLoader, var5);
         } else {
            var9 = Kit.classOrNull(var5);
         }

         if (var9 != null) {
            WrapFactory var10 = var6.getWrapFactory();
            var8 = var10.wrapJavaClass(var6, getTopLevelScope(this), var9);
            var8.setPrototype(this.getPrototype());
         }
      }

      if (var8 == null) {
         if (var3) {
            NativeJavaPackage var12 = new NativeJavaPackage(true, var5, this.classLoader);
            ScriptRuntime.setObjectProtoAndParent(var12, this.getParentScope());
            var8 = var12;
         } else {
            if (this.negativeCache == null) {
               this.negativeCache = new HashSet<>();
            }

            this.negativeCache.add(var1);
         }
      }

      if (var8 != null) {
         super.put(var1, var2, var8);
      }

      return var8;
   }

   @Override
   public Object getDefaultValue(Class<?> var1) {
      return this.toString();
   }

   private void readObject(ObjectInputStream var1) throws IOException, ClassNotFoundException {
      var1.defaultReadObject();
      this.classLoader = Context.getCurrentContext().getApplicationClassLoader();
   }

   @Override
   public String toString() {
      return "[JavaPackage " + this.packageName + "]";
   }

   @Override
   public boolean equals(Object var1) {
      if (!(var1 instanceof NativeJavaPackage)) {
         return false;
      }

      NativeJavaPackage var2 = (NativeJavaPackage)var1;
      return this.packageName.equals(var2.packageName) && this.classLoader == var2.classLoader;
   }

   @Override
   public int hashCode() {
      return this.packageName.hashCode() ^ (this.classLoader == null ? 0 : this.classLoader.hashCode());
   }
}
