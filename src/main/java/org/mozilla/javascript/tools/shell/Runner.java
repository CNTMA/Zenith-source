package org.mozilla.javascript.tools.shell;

import org.mozilla.javascript.Context;
import org.mozilla.javascript.ContextAction;
import org.mozilla.javascript.ContextFactory;
import org.mozilla.javascript.Function;
import org.mozilla.javascript.Script;
import org.mozilla.javascript.Scriptable;

class Runner implements Runnable, ContextAction<Object> {
   ContextFactory factory;
   private Scriptable scope;
   private Function f;
   private Script s;
   private Object[] args;

   Runner(Scriptable var1, Function var2, Object[] var3) {
      this.scope = var1;
      this.f = var2;
      this.args = var3;
   }

   Runner(Scriptable var1, Script var2) {
      this.scope = var1;
      this.s = var2;
   }

   @Override
   public void run() {
      this.factory.call(this);
   }

   @Override
   public Object run(Context var1) {
      return this.f != null ? this.f.call(var1, this.scope, this.scope, this.args) : this.s.exec(var1, this.scope);
   }
}
