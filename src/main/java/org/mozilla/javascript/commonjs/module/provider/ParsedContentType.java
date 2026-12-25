package org.mozilla.javascript.commonjs.module.provider;

import java.io.Serializable;
import java.util.StringTokenizer;

public final class ParsedContentType implements Serializable {
   private static final long serialVersionUID = 1L;
   private final String contentType;
   private final String encoding;

   public ParsedContentType(String var1) {
      String var2 = null;
      String var3 = null;
      if (var1 != null) {
         StringTokenizer var4 = new StringTokenizer(var1, ";");
         if (var4.hasMoreTokens()) {
            var2 = var4.nextToken().trim();

            while (var4.hasMoreTokens()) {
               String var5 = var4.nextToken().trim();
               if (var5.startsWith("charset=")) {
                  var3 = var5.substring(8).trim();
                  int var6 = var3.length();
                  if (var6 > 0) {
                     if (var3.charAt(0) == '"') {
                        var3 = var3.substring(1);
                     }

                     if (var3.charAt(var6 - 1) == '"') {
                        var3 = var3.substring(0, var6 - 1);
                     }
                  }
                  break;
               }
            }
         }
      }

      this.contentType = var2;
      this.encoding = var3;
   }

   public String getContentType() {
      return this.contentType;
   }

   public String getEncoding() {
      return this.encoding;
   }
}
