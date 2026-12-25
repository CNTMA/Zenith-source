package org.mozilla.javascript.commonjs.module.provider;

import java.io.IOException;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.lang.ref.ReferenceQueue;
import java.lang.ref.SoftReference;
import java.net.URI;
import java.util.HashMap;
import java.util.Map;
import java.util.Map.Entry;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ConcurrentMap;
import org.mozilla.javascript.Context;
import org.mozilla.javascript.Script;
import org.mozilla.javascript.Scriptable;
import org.mozilla.javascript.commonjs.module.ModuleScript;

public class SoftCachingModuleScriptProvider extends CachingModuleScriptProviderBase {
   private static final long serialVersionUID = 1L;
   private transient ReferenceQueue<Script> scriptRefQueue = new ReferenceQueue<>();
   private transient ConcurrentMap<String, SoftCachingModuleScriptProvider.ScriptReference> scripts = new ConcurrentHashMap<>(16, 0.75F, getConcurrencyLevel());

   public SoftCachingModuleScriptProvider(ModuleSourceProvider var1) {
      super(var1);
   }

   @Override
   public ModuleScript getModuleScript(Context var1, String var2, URI var3, URI var4, Scriptable var5) throws Exception {
      while (true) {
         SoftCachingModuleScriptProvider.ScriptReference var6 = (SoftCachingModuleScriptProvider.ScriptReference)this.scriptRefQueue.poll();
         if (var6 == null) {
            return super.getModuleScript(var1, var2, var3, var4, var5);
         }

         this.scripts.remove(var6.getModuleId(), var6);
      }
   }

   @Override
   protected CachingModuleScriptProviderBase.CachedModuleScript getLoadedModule(String var1) {
      SoftCachingModuleScriptProvider.ScriptReference var2 = this.scripts.get(var1);
      return var2 != null ? var2.getCachedModuleScript() : null;
   }

   @Override
   protected void putLoadedModule(String var1, ModuleScript var2, Object var3) {
      this.scripts
         .put(var1, new SoftCachingModuleScriptProvider.ScriptReference(var2.getScript(), var1, var2.getUri(), var2.getBase(), var3, this.scriptRefQueue));
   }

   private void readObject(ObjectInputStream var1) throws IOException, ClassNotFoundException {
      this.scriptRefQueue = new ReferenceQueue<>();
      this.scripts = new ConcurrentHashMap<>();
      Map var2 = (Map)var1.readObject();

      for (Entry var4 : var2.entrySet()) {
         CachingModuleScriptProviderBase.CachedModuleScript var5 = (CachingModuleScriptProviderBase.CachedModuleScript)var4.getValue();
         this.putLoadedModule((String)var4.getKey(), var5.getModule(), var5.getValidator());
      }
   }

   private void writeObject(ObjectOutputStream var1) throws IOException {
      HashMap var2 = new HashMap();

      for (Entry var4 : this.scripts.entrySet()) {
         CachingModuleScriptProviderBase.CachedModuleScript var5 = ((SoftCachingModuleScriptProvider.ScriptReference)var4.getValue()).getCachedModuleScript();
         if (var5 != null) {
            var2.put(var4.getKey(), var5);
         }
      }

      var1.writeObject(var2);
   }

   private static class ScriptReference extends SoftReference<Script> {
      private final String moduleId;
      private final URI uri;
      private final URI base;
      private final Object validator;

      ScriptReference(Script var1, String var2, URI var3, URI var4, Object var5, ReferenceQueue<Script> var6) {
         super(var1, var6);
         this.moduleId = var2;
         this.uri = var3;
         this.base = var4;
         this.validator = var5;
      }

      CachingModuleScriptProviderBase.CachedModuleScript getCachedModuleScript() {
         Script var1 = this.get();
         return var1 == null ? null : new CachingModuleScriptProviderBase.CachedModuleScript(new ModuleScript(var1, this.uri, this.base), this.validator);
      }

      String getModuleId() {
         return this.moduleId;
      }
   }
}
