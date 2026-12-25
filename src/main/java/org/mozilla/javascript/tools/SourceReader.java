package org.mozilla.javascript.tools;

import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;
import java.io.InputStream;
import java.net.MalformedURLException;
import java.net.URL;
import java.net.URLConnection;
import org.mozilla.javascript.Kit;
import org.mozilla.javascript.commonjs.module.provider.ParsedContentType;

public class SourceReader {
   public static URL toUrl(String var0) {
      if (var0.indexOf(58) >= 2) {
         try {
            return new URL(var0);
         } catch (MalformedURLException var2) {
         }
      }

      return null;
   }

   public static Object readFileOrUrl(String var0, boolean var1, String var2) throws IOException {
      URL var3 = toUrl(var0);
      InputStream var4 = null;
      int var5 = 0;

      String var6;
      String var7;
      byte[] var8;
      try {
         if (var3 == null) {
            File var9 = new File(var0);
            var6 = null;
            var7 = null;
            var5 = (int)var9.length();
            var4 = new FileInputStream(var9);
         } else {
            URLConnection var15 = var3.openConnection();
            var4 = var15.getInputStream();
            if (var1) {
               ParsedContentType var10 = new ParsedContentType(var15.getContentType());
               var7 = var10.getContentType();
               var6 = var10.getEncoding();
            } else {
               var6 = null;
               var7 = null;
            }

            var5 = var15.getContentLength();
            if (var5 > 1048576) {
               var5 = -1;
            }
         }

         if (var5 <= 0) {
            var5 = 4096;
         }

         var8 = Kit.readStream(var4, var5);
      } finally {
         if (var4 != null) {
            var4.close();
         }
      }

      Object var16;
      if (!var1) {
         var16 = var8;
      } else {
         if (var6 == null) {
            if (var8.length > 3 && var8[0] == -1 && var8[1] == -2 && var8[2] == 0 && var8[3] == 0) {
               var6 = "UTF-32LE";
            } else if (var8.length > 3 && var8[0] == 0 && var8[1] == 0 && var8[2] == -2 && var8[3] == -1) {
               var6 = "UTF-32BE";
            } else if (var8.length > 2 && var8[0] == -17 && var8[1] == -69 && var8[2] == -65) {
               var6 = "UTF-8";
            } else if (var8.length > 1 && var8[0] == -1 && var8[1] == -2) {
               var6 = "UTF-16LE";
            } else if (var8.length > 1 && var8[0] == -2 && var8[1] == -1) {
               var6 = "UTF-16BE";
            } else {
               var6 = var2;
               if (var6 == null) {
                  if (var3 == null) {
                     var6 = System.getProperty("file.encoding");
                  } else if (var7 != null && var7.startsWith("application/")) {
                     var6 = "UTF-8";
                  } else {
                     var6 = "US-ASCII";
                  }
               }
            }
         }

         String var17 = new String(var8, var6);
         if (var17.length() > 0 && var17.charAt(0) == '\ufeff') {
            var17 = var17.substring(1);
         }

         var16 = var17;
      }

      return var16;
   }
}
