package org.mozilla.javascript.commonjs.module;

import java.io.Serializable;
import java.net.URI;
import org.mozilla.javascript.Script;

public class ModuleScript implements Serializable {
   private static final long serialVersionUID = 1L;
   private final Script script;
   private final URI uri;
   private final URI base;

   public ModuleScript(Script var1, URI var2, URI var3) {
      this.script = var1;
      this.uri = var2;
      this.base = var3;
   }

   public Script getScript() {
      return this.script;
   }

   public URI getUri() {
      return this.uri;
   }

   public URI getBase() {
      return this.base;
   }

   public boolean isSandboxed() {
      return this.base != null && this.uri != null && !this.base.relativize(this.uri).isAbsolute();
   }
}
