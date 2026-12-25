package org.mozilla.javascript.commonjs.module.provider;

import java.net.URI;
import java.util.LinkedList;
import org.mozilla.javascript.Context;
import org.mozilla.javascript.Scriptable;
import org.mozilla.javascript.commonjs.module.ModuleScript;
import org.mozilla.javascript.commonjs.module.ModuleScriptProvider;

public class MultiModuleScriptProvider implements ModuleScriptProvider {
   private final ModuleScriptProvider[] providers;

   public MultiModuleScriptProvider(Iterable<? extends ModuleScriptProvider> var1) {
      LinkedList var2 = new LinkedList();

      for (ModuleScriptProvider var4 : var1) {
         var2.add(var4);
      }

      this.providers = var2.toArray(new ModuleScriptProvider[0]);
   }

   @Override
   public ModuleScript getModuleScript(Context var1, String var2, URI var3, URI var4, Scriptable var5) throws Exception {
      for (ModuleScriptProvider var9 : this.providers) {
         ModuleScript var10 = var9.getModuleScript(var1, var2, var3, var4, var5);
         if (var10 != null) {
            return var10;
         }
      }

      return null;
   }
}
