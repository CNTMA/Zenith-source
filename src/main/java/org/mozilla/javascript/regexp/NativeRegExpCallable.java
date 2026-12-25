package org.mozilla.javascript.regexp;

import org.mozilla.javascript.Context;
import org.mozilla.javascript.Function;
import org.mozilla.javascript.Scriptable;

class NativeRegExpCallable extends NativeRegExp implements Function {
   NativeRegExpCallable(Scriptable var1, RECompiled var2) {
      super(var1, var2);
   }

   NativeRegExpCallable() {
   }

   @Override
   public Object call(Context var1, Scriptable var2, Scriptable var3, Object[] var4) {
      return this.execSub(var1, var2, var4, 1);
   }

   @Override
   public Scriptable construct(Context var1, Scriptable var2, Object[] var3) {
      return (Scriptable)this.execSub(var1, var2, var3, 1);
   }
}
