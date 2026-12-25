package org.mozilla.javascript;

import java.util.EnumMap;

public class TopLevel extends IdScriptableObject {
   private static final long serialVersionUID = -4648046356662472260L;
   private EnumMap<TopLevel.Builtins, BaseFunction> ctors;
   private EnumMap<TopLevel.NativeErrors, BaseFunction> errors;

   @Override
   public String getClassName() {
      return "global";
   }

   public void cacheBuiltins(Scriptable var1, boolean var2) {
      this.ctors = new EnumMap<>(TopLevel.Builtins.class);

      for (TopLevel.Builtins var6 : TopLevel.Builtins.values()) {
         Object var7 = ScriptableObject.getProperty(this, var6.name());
         if (var7 instanceof BaseFunction) {
            this.ctors.put(var6, (BaseFunction)var7);
         } else if (var6 == TopLevel.Builtins.GeneratorFunction) {
            this.ctors.put(var6, (BaseFunction)BaseFunction.initAsGeneratorFunction(var1, var2));
         }
      }

      this.errors = new EnumMap<>(TopLevel.NativeErrors.class);

      for (TopLevel.NativeErrors var11 : TopLevel.NativeErrors.values()) {
         Object var12 = ScriptableObject.getProperty(this, var11.name());
         if (var12 instanceof BaseFunction) {
            this.errors.put(var11, (BaseFunction)var12);
         }
      }
   }

   void clearCache() {
      this.ctors = null;
      this.errors = null;
   }

   public static Function getBuiltinCtor(Context var0, Scriptable var1, TopLevel.Builtins var2) {
      assert var1.getParentScope() == null;
      if (var1 instanceof TopLevel) {
         BaseFunction var3 = ((TopLevel)var1).getBuiltinCtor(var2);
         if (var3 != null) {
            return var3;
         }
      }

      String var4;
      if (var2 == TopLevel.Builtins.GeneratorFunction) {
         var4 = "__GeneratorFunction";
      } else {
         var4 = var2.name();
      }

      return ScriptRuntime.getExistingCtor(var0, var1, var4);
   }

   static Function getNativeErrorCtor(Context var0, Scriptable var1, TopLevel.NativeErrors var2) {
      assert var1.getParentScope() == null;
      if (var1 instanceof TopLevel) {
         BaseFunction var3 = ((TopLevel)var1).getNativeErrorCtor(var2);
         if (var3 != null) {
            return var3;
         }
      }

      return ScriptRuntime.getExistingCtor(var0, var1, var2.name());
   }

   public static Scriptable getBuiltinPrototype(Scriptable var0, TopLevel.Builtins var1) {
      assert var0.getParentScope() == null;
      if (var0 instanceof TopLevel) {
         Scriptable var2 = ((TopLevel)var0).getBuiltinPrototype(var1);
         if (var2 != null) {
            return var2;
         }
      }

      String var3;
      if (var1 == TopLevel.Builtins.GeneratorFunction) {
         var3 = "__GeneratorFunction";
      } else {
         var3 = var1.name();
      }

      return ScriptableObject.getClassPrototype(var0, var3);
   }

   public BaseFunction getBuiltinCtor(TopLevel.Builtins var1) {
      return this.ctors != null ? this.ctors.get(var1) : null;
   }

   BaseFunction getNativeErrorCtor(TopLevel.NativeErrors var1) {
      return this.errors != null ? this.errors.get(var1) : null;
   }

   public Scriptable getBuiltinPrototype(TopLevel.Builtins var1) {
      BaseFunction var2 = this.getBuiltinCtor(var1);
      Object var3 = var2 != null ? var2.getPrototypeProperty() : null;
      return var3 instanceof Scriptable ? (Scriptable)var3 : null;
   }

   public enum Builtins {
      Object,
      Array,
      Function,
      String,
      Number,
      Boolean,
      RegExp,
      Error,
      Symbol,
      GeneratorFunction,
      BigInt;
   }

   enum NativeErrors {
      Error,
      EvalError,
      RangeError,
      ReferenceError,
      SyntaxError,
      TypeError,
      URIError,
      InternalError,
      JavaException;
   }
}
