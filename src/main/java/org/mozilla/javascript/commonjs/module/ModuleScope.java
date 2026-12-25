package org.mozilla.javascript.commonjs.module;

import java.net.URI;
import org.mozilla.javascript.Scriptable;
import org.mozilla.javascript.TopLevel;

public class ModuleScope extends TopLevel {
   private static final long serialVersionUID = 1L;
   private final URI uri;
   private final URI base;

   public ModuleScope(Scriptable var1, URI var2, URI var3) {
      this.uri = var2;
      this.base = var3;
      this.setPrototype(var1);
      this.cacheBuiltins(var1, false);
   }

   public URI getUri() {
      return this.uri;
   }

   public URI getBase() {
      return this.base;
   }
}
