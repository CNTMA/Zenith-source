package org.mozilla.javascript;

public interface SymbolScriptable {
   Object get(Symbol var1, Scriptable var2);

   boolean has(Symbol var1, Scriptable var2);

   void put(Symbol var1, Scriptable var2, Object var3);

   void delete(Symbol var1);
}
