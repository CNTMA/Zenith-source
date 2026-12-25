package org.mozilla.javascript.commonjs.module.provider;

import java.io.File;
import java.io.IOException;
import java.io.Serializable;
import java.net.MalformedURLException;
import java.net.URI;
import java.net.URISyntaxException;
import org.mozilla.javascript.ScriptRuntime;
import org.mozilla.javascript.Scriptable;
import org.mozilla.javascript.ScriptableObject;

public abstract class ModuleSourceProviderBase implements Serializable, ModuleSourceProvider {
   private static final long serialVersionUID = 1L;

   @Override
   public ModuleSource loadSource(String var1, Scriptable var2, Object var3) throws IOException, URISyntaxException {
      if (!this.entityNeedsRevalidation(var3)) {
         return NOT_MODIFIED;
      }

      ModuleSource var4 = this.loadFromPrivilegedLocations(var1, var3);
      if (var4 != null) {
         return var4;
      }

      if (var2 != null) {
         var4 = this.loadFromPathArray(var1, var2, var3);
         if (var4 != null) {
            return var4;
         }
      }

      return this.loadFromFallbackLocations(var1, var3);
   }

   @Override
   public ModuleSource loadSource(URI var1, URI var2, Object var3) throws IOException, URISyntaxException {
      return this.loadFromUri(var1, var2, var3);
   }

   private ModuleSource loadFromPathArray(String var1, Scriptable var2, Object var3) throws IOException {
      long var4 = ScriptRuntime.toUint32(ScriptableObject.getProperty(var2, "length"));
      int var6 = var4 > 2147483647L ? Integer.MAX_VALUE : (int)var4;

      for (int var7 = 0; var7 < var6; var7++) {
         String var8 = ensureTrailingSlash(ScriptableObject.getTypedProperty(var2, var7, String.class));

         try {
            URI var9 = new URI(var8);
            if (!var9.isAbsolute()) {
               var9 = new File(var8).toURI().resolve("");
            }

            ModuleSource var10 = this.loadFromUri(var9.resolve(var1), var9, var3);
            if (var10 != null) {
               return var10;
            }
         } catch (URISyntaxException var11) {
            throw new MalformedURLException(var11.getMessage());
         }
      }

      return null;
   }

   private static String ensureTrailingSlash(String var0) {
      return var0.endsWith("/") ? var0 : var0.concat("/");
   }

   protected boolean entityNeedsRevalidation(Object var1) {
      return true;
   }

   protected abstract ModuleSource loadFromUri(URI var1, URI var2, Object var3) throws IOException, URISyntaxException;

   protected ModuleSource loadFromPrivilegedLocations(String var1, Object var2) throws IOException, URISyntaxException {
      return null;
   }

   protected ModuleSource loadFromFallbackLocations(String var1, Object var2) throws IOException, URISyntaxException {
      return null;
   }
}
