package org.mozilla.javascript.commonjs.module.provider;

import java.io.Reader;
import java.io.Serializable;
import java.net.URI;
import org.mozilla.javascript.Context;
import org.mozilla.javascript.Scriptable;
import org.mozilla.javascript.commonjs.module.ModuleScript;
import org.mozilla.javascript.commonjs.module.ModuleScriptProvider;

public abstract class CachingModuleScriptProviderBase implements Serializable, ModuleScriptProvider {
   private static final long serialVersionUID = -1L;
   private static final int loadConcurrencyLevel = Runtime.getRuntime().availableProcessors() * 8;
   private static final int loadLockShift;
   private static final int loadLockMask;
   private static final int loadLockCount;
   private final Object[] loadLocks;
   private final ModuleSourceProvider moduleSourceProvider;

   protected CachingModuleScriptProviderBase(ModuleSourceProvider var1) {
      this.loadLocks = new Object[loadLockCount];

      for (int var2 = 0; var2 < this.loadLocks.length; var2++) {
         this.loadLocks[var2] = new Object();
      }

      this.moduleSourceProvider = var1;
   }

   @Override
   public ModuleScript getModuleScript(Context var1, String var2, URI var3, URI var4, Scriptable var5) throws Exception {
      CachingModuleScriptProviderBase.CachedModuleScript var6 = this.getLoadedModule(var2);
      Object var7 = getValidator(var6);
      ModuleSource var8 = var3 == null ? this.moduleSourceProvider.loadSource(var2, var5, var7) : this.moduleSourceProvider.loadSource(var3, var4, var7);
      if (var8 == ModuleSourceProvider.NOT_MODIFIED) {
         return var6.getModule();
      }

      if (var8 == null) {
         return null;
      }

      ModuleScript var14;
      try (Reader var9 = var8.getReader()) {
         int var11 = var2.hashCode();
         synchronized (this.loadLocks[var11 >>> loadLockShift & loadLockMask]) {
            CachingModuleScriptProviderBase.CachedModuleScript var13 = this.getLoadedModule(var2);
            if (var13 == null || equal(var7, getValidator(var13))) {
               URI var31 = var8.getUri();
               ModuleScript var15 = new ModuleScript(var1.compileReader(var9, var31.toString(), 1, var8.getSecurityDomain()), var31, var8.getBase());
               this.putLoadedModule(var2, var15, var8.getValidator());
               return var15;
            }

            var14 = var13.getModule();
         }
      }

      return var14;
   }

   protected abstract void putLoadedModule(String var1, ModuleScript var2, Object var3);

   protected abstract CachingModuleScriptProviderBase.CachedModuleScript getLoadedModule(String var1);

   private static Object getValidator(CachingModuleScriptProviderBase.CachedModuleScript var0) {
      return var0 == null ? null : var0.getValidator();
   }

   private static boolean equal(Object var0, Object var1) {
      return var0 == null ? var1 == null : var0.equals(var1);
   }

   protected static int getConcurrencyLevel() {
      return loadLockCount;
   }

   static {
      int var0 = 0;

      byte var1;
      for (var1 = 1; var1 < loadConcurrencyLevel; var1 <<= 1) {
         var0++;
      }

      loadLockShift = 32 - var0;
      loadLockMask = var1 - 1;
      loadLockCount = var1;
   }

   public static class CachedModuleScript {
      private final ModuleScript moduleScript;
      private final Object validator;

      public CachedModuleScript(ModuleScript var1, Object var2) {
         this.moduleScript = var1;
         this.validator = var2;
      }

      ModuleScript getModule() {
         return this.moduleScript;
      }

      Object getValidator() {
         return this.validator;
      }
   }
}
