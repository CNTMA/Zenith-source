package org.mozilla.javascript.tools.shell;

import java.io.IOException;
import java.net.MalformedURLException;
import java.net.URL;
import java.security.AccessControlContext;
import java.security.AccessControlException;
import java.security.AccessController;
import java.security.CodeSource;
import java.security.Permission;
import java.security.PermissionCollection;
import java.security.Policy;
import java.security.PrivilegedAction;
import java.security.ProtectionDomain;
import java.security.cert.Certificate;
import java.util.Enumeration;
import org.mozilla.javascript.Callable;
import org.mozilla.javascript.Context;
import org.mozilla.javascript.GeneratedClassLoader;
import org.mozilla.javascript.Scriptable;

public class JavaPolicySecurity extends SecurityProxy {
   @Override
   public Class<?> getStaticSecurityDomainClassInternal() {
      return ProtectionDomain.class;
   }

   public JavaPolicySecurity() {
      new CodeSource(null, (Certificate[])null);
   }

   @Override
   protected void callProcessFileSecure(final Context var1, final Scriptable var2, final String var3) {
      AccessController.doPrivileged(new PrivilegedAction<Object>() {
         @Override
         public Object run() {
            URL var1x = JavaPolicySecurity.this.getUrlObj(var3);
            ProtectionDomain var2x = JavaPolicySecurity.this.getUrlDomain(var1x);

            try {
               Main.processFileSecure(var1, var2, var1x.toExternalForm(), var2x);
               return null;
            } catch (IOException var4) {
               throw new RuntimeException(var4);
            }
         }
      });
   }

   private URL getUrlObj(String var1) {
      URL var2;
      try {
         var2 = new URL(var1);
      } catch (MalformedURLException var7) {
         String var4 = System.getProperty("user.dir");
         var4 = var4.replace('\\', '/');
         if (!var4.endsWith("/")) {
            var4 = var4 + '/';
         }

         try {
            URL var5 = new URL("file:" + var4);
            var2 = new URL(var5, var1);
         } catch (MalformedURLException var6) {
            throw new RuntimeException("Can not construct file URL for '" + var1 + "':" + var6.getMessage());
         }
      }

      return var2;
   }

   private ProtectionDomain getUrlDomain(URL var1) {
      CodeSource var2 = new CodeSource(var1, (Certificate[])null);
      PermissionCollection var3 = Policy.getPolicy().getPermissions(var2);
      return new ProtectionDomain(var2, var3);
   }

   @Override
   public GeneratedClassLoader createClassLoader(final ClassLoader var1, Object var2) {
      final ProtectionDomain var3 = (ProtectionDomain)var2;
      return AccessController.doPrivileged(new PrivilegedAction<JavaPolicySecurity.Loader>() {
         public JavaPolicySecurity.Loader run() {
            return new JavaPolicySecurity.Loader(var1, var3);
         }
      });
   }

   @Override
   public Object getDynamicSecurityDomain(Object var1) {
      ProtectionDomain var2 = (ProtectionDomain)var1;
      return this.getDynamicDomain(var2);
   }

   private ProtectionDomain getDynamicDomain(ProtectionDomain var1) {
      JavaPolicySecurity.ContextPermissions var2 = new JavaPolicySecurity.ContextPermissions(var1);
      return new ProtectionDomain(null, var2);
   }

   @Override
   public Object callWithDomain(Object var1, final Context var2, final Callable var3, final Scriptable var4, final Scriptable var5, final Object[] var6) {
      ProtectionDomain var7 = (ProtectionDomain)var1;
      ProtectionDomain var8 = this.getDynamicDomain(var7);
      ProtectionDomain[] var9 = new ProtectionDomain[]{var8};
      AccessControlContext var10 = new AccessControlContext(var9);
      PrivilegedAction var11 = new PrivilegedAction<Object>() {
         @Override
         public Object run() {
            return var3.call(var2, var4, var5, var6);
         }
      };
      return AccessController.doPrivileged(var11, var10);
   }

   private static class ContextPermissions extends PermissionCollection {
      static final long serialVersionUID = -1721494496320750721L;
      AccessControlContext _context = AccessController.getContext();
      PermissionCollection _statisPermissions;

      ContextPermissions(ProtectionDomain var1) {
         if (var1 != null) {
            this._statisPermissions = var1.getPermissions();
         }

         this.setReadOnly();
      }

      @Override
      public void add(Permission var1) {
         throw new RuntimeException("NOT IMPLEMENTED");
      }

      @Override
      public boolean implies(Permission var1) {
         if (this._statisPermissions != null && !this._statisPermissions.implies(var1)) {
            return false;
         }

         try {
            this._context.checkPermission(var1);
            return true;
         } catch (AccessControlException var3) {
            return false;
         }
      }

      @Override
      public Enumeration<Permission> elements() {
         return new Enumeration<Permission>() {
            @Override
            public boolean hasMoreElements() {
               return false;
            }

            public Permission nextElement() {
               return null;
            }
         };
      }

      @Override
      public String toString() {
         StringBuilder var1 = new StringBuilder();
         var1.append(this.getClass().getName());
         var1.append('@');
         var1.append(Integer.toHexString(System.identityHashCode(this)));
         var1.append(" (context=");
         var1.append(this._context);
         var1.append(", static_permitions=");
         var1.append(this._statisPermissions);
         var1.append(')');
         return var1.toString();
      }
   }

   private static class Loader extends ClassLoader implements GeneratedClassLoader {
      private ProtectionDomain domain;

      Loader(ClassLoader var1, ProtectionDomain var2) {
         super(var1 != null ? var1 : getSystemClassLoader());
         this.domain = var2;
      }

      @Override
      public Class<?> defineClass(String var1, byte[] var2) {
         return super.defineClass(var1, var2, 0, var2.length, this.domain);
      }

      @Override
      public void linkClass(Class<?> var1) {
         this.resolveClass(var1);
      }
   }
}
