package org.mozilla.javascript;

public class ScriptRuntimeES6 {
   public static Object requireObjectCoercible(Context var0, Object var1, IdFunctionObject var2) {
      if (var1 != null && !Undefined.isUndefined(var1)) {
         return var1;
      } else {
         throw ScriptRuntime.typeErrorById("msg.called.null.or.undefined", var2.getTag(), var2.getFunctionName());
      }
   }

   public static void addSymbolSpecies(Context var0, Scriptable var1, IdScriptableObject var2) {
      ScriptableObject var3 = (ScriptableObject)var0.newObject(var1);
      ScriptableObject.putProperty(var3, "enumerable", false);
      ScriptableObject.putProperty(var3, "configurable", true);
      ScriptableObject.putProperty(var3, "get", new LambdaFunction(var1, "get [Symbol.species]", 0, (var0x, var1x, var2x, var3x) -> var2x));
      var2.defineOwnProperty(var0, SymbolKey.SPECIES, var3, false);
   }
}
