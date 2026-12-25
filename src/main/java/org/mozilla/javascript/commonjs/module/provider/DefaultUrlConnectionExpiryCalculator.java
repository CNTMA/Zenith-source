package org.mozilla.javascript.commonjs.module.provider;

import java.io.Serializable;
import java.net.URLConnection;

public class DefaultUrlConnectionExpiryCalculator implements Serializable, UrlConnectionExpiryCalculator {
   private static final long serialVersionUID = 1L;
   private final long relativeExpiry;

   public DefaultUrlConnectionExpiryCalculator() {
      this(60000L);
   }

   public DefaultUrlConnectionExpiryCalculator(long var1) {
      if (var1 < 0L) {
         throw new IllegalArgumentException("relativeExpiry < 0");
      }

      this.relativeExpiry = var1;
   }

   @Override
   public long calculateExpiry(URLConnection var1) {
      return System.currentTimeMillis() + this.relativeExpiry;
   }
}
