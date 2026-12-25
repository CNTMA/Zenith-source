package org.mozilla.javascript.commonjs.module.provider;

import java.io.Reader;
import java.io.Serializable;
import java.net.URI;

public class ModuleSource implements Serializable {
   private static final long serialVersionUID = 1L;
   private final Reader reader;
   private final Object securityDomain;
   private final URI uri;
   private final URI base;
   private final Object validator;

   public ModuleSource(Reader var1, Object var2, URI var3, URI var4, Object var5) {
      this.reader = var1;
      this.securityDomain = var2;
      this.uri = var3;
      this.base = var4;
      this.validator = var5;
   }

   public Reader getReader() {
      return this.reader;
   }

   public Object getSecurityDomain() {
      return this.securityDomain;
   }

   public URI getUri() {
      return this.uri;
   }

   public URI getBase() {
      return this.base;
   }

   public Object getValidator() {
      return this.validator;
   }
}
