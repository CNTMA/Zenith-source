package org.mozilla.javascript.commonjs.module.provider;

import java.io.FileNotFoundException;
import java.io.IOException;
import java.io.InputStreamReader;
import java.io.Reader;
import java.io.Serializable;
import java.net.HttpURLConnection;
import java.net.URI;
import java.net.URISyntaxException;
import java.net.URL;
import java.net.URLConnection;
import java.util.Iterator;
import java.util.List;

public class UrlModuleSourceProvider extends ModuleSourceProviderBase {
   private static final long serialVersionUID = 1L;
   private final Iterable<URI> privilegedUris;
   private final Iterable<URI> fallbackUris;
   private final UrlConnectionSecurityDomainProvider urlConnectionSecurityDomainProvider;
   private final UrlConnectionExpiryCalculator urlConnectionExpiryCalculator;

   public UrlModuleSourceProvider(Iterable<URI> var1, Iterable<URI> var2) {
      this(var1, var2, new DefaultUrlConnectionExpiryCalculator(), null);
   }

   public UrlModuleSourceProvider(Iterable<URI> var1, Iterable<URI> var2, UrlConnectionExpiryCalculator var3, UrlConnectionSecurityDomainProvider var4) {
      this.privilegedUris = var1;
      this.fallbackUris = var2;
      this.urlConnectionExpiryCalculator = var3;
      this.urlConnectionSecurityDomainProvider = var4;
   }

   @Override
   protected ModuleSource loadFromPrivilegedLocations(String var1, Object var2) throws IOException, URISyntaxException {
      return this.loadFromPathList(var1, var2, this.privilegedUris);
   }

   @Override
   protected ModuleSource loadFromFallbackLocations(String var1, Object var2) throws IOException, URISyntaxException {
      return this.loadFromPathList(var1, var2, this.fallbackUris);
   }

   private ModuleSource loadFromPathList(String var1, Object var2, Iterable<URI> var3) throws IOException, URISyntaxException {
      if (var3 == null) {
         return null;
      }

      for (URI var5 : var3) {
         ModuleSource var6 = this.loadFromUri(var5.resolve(var1), var5, var2);
         if (var6 != null) {
            return var6;
         }
      }

      return null;
   }

   @Override
   protected ModuleSource loadFromUri(URI var1, URI var2, Object var3) throws IOException, URISyntaxException {
      URI var4 = new URI(var1 + ".js");
      ModuleSource var5 = this.loadFromActualUri(var4, var2, var3);
      return var5 != null ? var5 : this.loadFromActualUri(var1, var2, var3);
   }

   protected ModuleSource loadFromActualUri(URI var1, URI var2, Object var3) throws IOException {
      URL var4 = new URL(var2 == null ? null : var2.toURL(), var1.toString());
      long var5 = System.currentTimeMillis();
      URLConnection var7 = this.openUrlConnection(var4);
      UrlModuleSourceProvider.URLValidator var8;
      if (var3 instanceof UrlModuleSourceProvider.URLValidator) {
         UrlModuleSourceProvider.URLValidator var9 = (UrlModuleSourceProvider.URLValidator)var3;
         var8 = var9.appliesTo(var1) ? var9 : null;
      } else {
         var8 = null;
      }

      if (var8 != null) {
         var8.applyConditionals(var7);
      }

      try {
         var7.connect();
         if (var8 != null && !var8.updateValidator(var7, var5, this.urlConnectionExpiryCalculator)) {
            this.close(var7);
            return NOT_MODIFIED;
         } else {
            return new ModuleSource(
               this.getReader(var7),
               this.getSecurityDomain(var7),
               var1,
               var2,
               new UrlModuleSourceProvider.URLValidator(var1, var7, var5, this.urlConnectionExpiryCalculator)
            );
         }
      } catch (FileNotFoundException var10) {
         return null;
      } catch (RuntimeException var11) {
         this.close(var7);
         throw var11;
      } catch (IOException var12) {
         this.close(var7);
         throw var12;
      }
   }

   private Reader getReader(URLConnection var1) throws IOException {
      return new InputStreamReader(var1.getInputStream(), this.getCharacterEncoding(var1));
   }

   protected String getCharacterEncoding(URLConnection var1) {
      ParsedContentType var2 = new ParsedContentType(var1.getContentType());
      String var3 = var2.getEncoding();
      if (var3 != null) {
         return var3;
      }

      String var4 = var2.getContentType();
      return var4 != null && var4.startsWith("text/") ? "8859_1" : "utf-8";
   }

   private Object getSecurityDomain(URLConnection var1) {
      return this.urlConnectionSecurityDomainProvider == null ? null : this.urlConnectionSecurityDomainProvider.getSecurityDomain(var1);
   }

   private void close(URLConnection var1) {
      try {
         var1.getInputStream().close();
      } catch (IOException var3) {
         this.onFailedClosingUrlConnection(var1, var3);
      }
   }

   protected void onFailedClosingUrlConnection(URLConnection var1, IOException var2) {
   }

   protected URLConnection openUrlConnection(URL var1) throws IOException {
      return var1.openConnection();
   }

   @Override
   protected boolean entityNeedsRevalidation(Object var1) {
      return !(var1 instanceof UrlModuleSourceProvider.URLValidator) || ((UrlModuleSourceProvider.URLValidator)var1).entityNeedsRevalidation();
   }

   private static class URLValidator implements Serializable {
      private static final long serialVersionUID = 1L;
      private final URI uri;
      private final long lastModified;
      private final String entityTags;
      private long expiry;

      public URLValidator(URI var1, URLConnection var2, long var3, UrlConnectionExpiryCalculator var5) {
         this.uri = var1;
         this.lastModified = var2.getLastModified();
         this.entityTags = getEntityTags(var2);
         this.expiry = calculateExpiry(var2, var3, var5);
      }

      boolean updateValidator(URLConnection var1, long var2, UrlConnectionExpiryCalculator var4) throws IOException {
         boolean var5 = this.isResourceChanged(var1);
         if (!var5) {
            this.expiry = calculateExpiry(var1, var2, var4);
         }

         return var5;
      }

      private boolean isResourceChanged(URLConnection var1) throws IOException {
         return var1 instanceof HttpURLConnection ? ((HttpURLConnection)var1).getResponseCode() != 304 : this.lastModified != var1.getLastModified();
      }

      private static long calculateExpiry(URLConnection var0, long var1, UrlConnectionExpiryCalculator var3) {
         if ("no-cache".equals(var0.getHeaderField("Pragma"))) {
            return 0L;
         }

         String var4 = var0.getHeaderField("Cache-Control");
         if (var4 != null) {
            if (var4.indexOf("no-cache") != -1) {
               return 0L;
            }

            int var5 = getMaxAge(var4);
            if (-1 != var5) {
               long var6 = System.currentTimeMillis();
               long var8 = Math.max(0L, var6 - var0.getDate());
               long var10 = Math.max(var8, var0.getHeaderFieldInt("Age", 0) * 1000L);
               long var12 = var6 - var1;
               long var14 = var10 + var12;
               long var16 = var6 - var14;
               return var5 * 1000L + var16;
            }
         }

         long var18 = var0.getHeaderFieldDate("Expires", -1L);
         if (var18 != -1L) {
            return var18;
         } else {
            return var3 == null ? 0L : var3.calculateExpiry(var0);
         }
      }

      private static int getMaxAge(String var0) {
         int var1 = var0.indexOf("max-age");
         if (var1 == -1) {
            return -1;
         }

         int var2 = var0.indexOf(61, var1 + 7);
         if (var2 == -1) {
            return -1;
         }

         int var3 = var0.indexOf(44, var2 + 1);
         String var4;
         if (var3 == -1) {
            var4 = var0.substring(var2 + 1);
         } else {
            var4 = var0.substring(var2 + 1, var3);
         }

         try {
            return Integer.parseInt(var4);
         } catch (NumberFormatException var6) {
            return -1;
         }
      }

      private static String getEntityTags(URLConnection var0) {
         List var1 = var0.getHeaderFields().get("ETag");
         if (var1 != null && !var1.isEmpty()) {
            StringBuilder var2 = new StringBuilder();
            Iterator var3 = var1.iterator();
            var2.append((String)var3.next());

            while (var3.hasNext()) {
               var2.append(", ").append((String)var3.next());
            }

            return var2.toString();
         } else {
            return null;
         }
      }

      boolean appliesTo(URI var1) {
         return this.uri.equals(var1);
      }

      void applyConditionals(URLConnection var1) {
         if (this.lastModified != 0L) {
            var1.setIfModifiedSince(this.lastModified);
         }

         if (this.entityTags != null && this.entityTags.length() > 0) {
            var1.addRequestProperty("If-None-Match", this.entityTags);
         }
      }

      boolean entityNeedsRevalidation() {
         return System.currentTimeMillis() > this.expiry;
      }
   }
}
