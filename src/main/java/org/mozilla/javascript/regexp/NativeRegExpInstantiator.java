package org.mozilla.javascript.regexp;

import org.mozilla.javascript.Scriptable;

public class NativeRegExpInstantiator {
   private NativeRegExpInstantiator() {
   }

   static NativeRegExp withLanguageVersion(int var0) {
      return var0 < 200 ? new NativeRegExpCallable() : new NativeRegExp();
   }

   static NativeRegExp withLanguageVersionScopeCompiled(int var0, Scriptable var1, RECompiled var2) {
      return var0 < 200 ? new NativeRegExpCallable(var1, var2) : new NativeRegExp(var1, var2);
   }
}
