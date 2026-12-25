package org.mozilla.javascript;

class AbstractEcmaObjectOperations {
   static boolean hasOwnProperty(Context var0, Object var1, Object var2) {
      Scriptable var3 = ScriptableObject.ensureScriptable(var1);
      boolean var4;
      if (var2 instanceof Symbol) {
         var4 = ScriptableObject.ensureSymbolScriptable(var1).has((Symbol)var2, var3);
      } else {
         ScriptRuntime.StringIdOrIndex var5 = ScriptRuntime.toStringIdOrIndex(var2);
         if (var5.stringId == null) {
            var4 = var3.has(var5.index, var3);
         } else {
            var4 = var3.has(var5.stringId, var3);
         }
      }

      return var4;
   }

   static boolean testIntegrityLevel(Context var0, Object var1, AbstractEcmaObjectOperations.INTEGRITY_LEVEL var2) {
      ScriptableObject var3 = ScriptableObject.ensureScriptableObject(var1);
      if (var3.isExtensible()) {
         return false;
      }

      for (Object var7 : var3.getIds(true, true)) {
         ScriptableObject var8 = var3.getOwnPropertyDescriptor(var0, var7);
         if (Boolean.TRUE.equals(var8.get("configurable"))) {
            return false;
         }

         if (var2 == AbstractEcmaObjectOperations.INTEGRITY_LEVEL.FROZEN
            && ScriptableObject.isDataDescriptor(var8)
            && Boolean.TRUE.equals(var8.get("writable"))) {
            return false;
         }
      }

      return true;
   }

   static boolean setIntegrityLevel(Context var0, Object var1, AbstractEcmaObjectOperations.INTEGRITY_LEVEL var2) {
      ScriptableObject var3 = ScriptableObject.ensureScriptableObject(var1);
      var3.preventExtensions();

      for (Object var7 : var3.getIds(true, true)) {
         ScriptableObject var8 = var3.getOwnPropertyDescriptor(var0, var7);
         if (var2 == AbstractEcmaObjectOperations.INTEGRITY_LEVEL.SEALED) {
            if (Boolean.TRUE.equals(var8.get("configurable"))) {
               var8.put("configurable", var8, Boolean.FALSE);
               var3.defineOwnProperty(var0, var7, var8, false);
            }
         } else {
            if (ScriptableObject.isDataDescriptor(var8) && Boolean.TRUE.equals(var8.get("writable"))) {
               var8.put("writable", var8, Boolean.FALSE);
            }

            if (Boolean.TRUE.equals(var8.get("configurable"))) {
               var8.put("configurable", var8, Boolean.FALSE);
            }

            var3.defineOwnProperty(var0, var7, var8, false);
         }
      }

      return true;
   }

   static Constructable speciesConstructor(Context var0, Scriptable var1, Constructable var2) {
      Object var3 = ScriptableObject.getProperty(var1, "constructor");
      if (var3 == Scriptable.NOT_FOUND || Undefined.isUndefined(var3)) {
         return var2;
      } else if (!ScriptRuntime.isObject(var3)) {
         throw ScriptRuntime.typeErrorById("msg.arg.not.object", ScriptRuntime.typeof(var3));
      } else {
         Object var4 = ScriptableObject.getProperty((Scriptable)var3, SymbolKey.SPECIES);
         if (var4 == Scriptable.NOT_FOUND || var4 == null || Undefined.isUndefined(var4)) {
            return var2;
         } else if (!(var4 instanceof Constructable)) {
            throw ScriptRuntime.typeErrorById("msg.not.ctor", ScriptRuntime.typeof(var4));
         } else {
            return (Constructable)var4;
         }
      }
   }

   static void put(Context var0, Scriptable var1, String var2, Object var3, boolean var4) {
      Scriptable var5 = ScriptableObject.getBase(var1, var2);
      if (var5 == null) {
         var5 = var1;
      }

      if (var5 instanceof ScriptableObject) {
         if (((ScriptableObject)var5).putImpl(var2, 0, var1, var3, var4)) {
            return;
         }

         var1.put(var2, var1, var3);
      } else {
         var5.put(var2, var1, var3);
      }
   }

   static void put(Context var0, Scriptable var1, int var2, Object var3, boolean var4) {
      Scriptable var5 = ScriptableObject.getBase(var1, var2);
      if (var5 == null) {
         var5 = var1;
      }

      if (var5 instanceof ScriptableObject) {
         if (((ScriptableObject)var5).putImpl(null, var2, var1, var3, var4)) {
            return;
         }

         var1.put(var2, var1, var3);
      } else {
         var5.put(var2, var1, var3);
      }
   }

   enum INTEGRITY_LEVEL {
      FROZEN,
      SEALED;
   }
}
