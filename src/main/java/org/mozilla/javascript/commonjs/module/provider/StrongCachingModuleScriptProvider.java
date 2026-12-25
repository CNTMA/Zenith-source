package org.mozilla.javascript.commonjs.module.provider;

import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import org.mozilla.javascript.commonjs.module.ModuleScript;

public class StrongCachingModuleScriptProvider extends CachingModuleScriptProviderBase {
   private static final long serialVersionUID = 1L;
   private final Map<String, CachingModuleScriptProviderBase.CachedModuleScript> modules = new ConcurrentHashMap<>(16, 0.75F, getConcurrencyLevel());

   public StrongCachingModuleScriptProvider(ModuleSourceProvider var1) {
      super(var1);
   }

   @Override
   protected CachingModuleScriptProviderBase.CachedModuleScript getLoadedModule(String var1) {
      return this.modules.get(var1);
   }

   @Override
   protected void putLoadedModule(String var1, ModuleScript var2, Object var3) {
      this.modules.put(var1, new CachingModuleScriptProviderBase.CachedModuleScript(var2, var3));
   }
}
