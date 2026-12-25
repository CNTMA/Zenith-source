package org.mozilla.javascript.commonjs.module;

import java.io.Serializable;
import org.mozilla.javascript.Context;
import org.mozilla.javascript.Script;
import org.mozilla.javascript.Scriptable;

public class RequireBuilder implements Serializable {
   private static final long serialVersionUID = 1L;
   private boolean sandboxed = true;
   private ModuleScriptProvider moduleScriptProvider;
   private Script preExec;
   private Script postExec;

   public RequireBuilder setModuleScriptProvider(ModuleScriptProvider var1) {
      this.moduleScriptProvider = var1;
      return this;
   }

   public RequireBuilder setPostExec(Script var1) {
      this.postExec = var1;
      return this;
   }

   public RequireBuilder setPreExec(Script var1) {
      this.preExec = var1;
      return this;
   }

   public RequireBuilder setSandboxed(boolean var1) {
      this.sandboxed = var1;
      return this;
   }

   public Require createRequire(Context var1, Scriptable var2) {
      return new Require(var1, var2, this.moduleScriptProvider, this.preExec, this.postExec, this.sandboxed);
   }
}
