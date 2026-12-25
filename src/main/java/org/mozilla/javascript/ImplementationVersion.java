package org.mozilla.javascript;

import java.io.IOException;
import java.io.InputStream;
import java.net.URL;
import java.util.Enumeration;
import java.util.jar.Attributes;
import java.util.jar.Manifest;

public class ImplementationVersion {
   private String versionString;
   private static final ImplementationVersion version = new ImplementationVersion();

   public static String get() {
      return version.versionString;
   }

   private ImplementationVersion() {
      Enumeration var1;
      try {
         var1 = ImplementationVersion.class.getClassLoader().getResources("META-INF/MANIFEST.MF");
      } catch (IOException var20) {
         return;
      }

      while (var1.hasMoreElements()) {
         URL var2 = (URL)var1.nextElement();

         try {
            try (InputStream var3 = var2.openStream()) {
               Manifest var5 = new Manifest(var3);
               Attributes var6 = var5.getMainAttributes();
               if (!"Mozilla Rhino".equals(var6.getValue("Implementation-Title"))) {
                  continue;
               }

               StringBuilder var7 = new StringBuilder(23);
               var7.append("Rhino ").append(var6.getValue("Implementation-Version"));
               String var8 = var6.getValue("Built-Date");
               if (var8 != null) {
                  var8 = var8.replaceAll("-", " ");
                  var7.append(' ').append(var8);
               }

               this.versionString = var7.toString();
            }

            return;
         } catch (IOException var23) {
         }
      }

      this.versionString = "Rhino Snapshot";
   }
}
