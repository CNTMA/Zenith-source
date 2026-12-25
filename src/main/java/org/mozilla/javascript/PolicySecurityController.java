package org.mozilla.javascript;

import java.lang.ref.SoftReference;
import java.lang.reflect.UndeclaredThrowableException;
import java.security.AccessController;
import java.security.CodeSource;
import java.security.PrivilegedAction;
import java.security.PrivilegedActionException;
import java.security.PrivilegedExceptionAction;
import java.security.SecureClassLoader;
import java.util.Map;
import java.util.WeakHashMap;
import org.mozilla.classfile.ClassFileWriter;

public class PolicySecurityController extends SecurityController {
   private static final byte[] secureCallerImplBytecode = loadBytecode();
   private static final Map<CodeSource, Map<ClassLoader, SoftReference<PolicySecurityController.SecureCaller>>> callers = new WeakHashMap<>();

   @Override
   public Class<?> getStaticSecurityDomainClassInternal() {
      return CodeSource.class;
   }

   @Override
   public GeneratedClassLoader createClassLoader(final ClassLoader var1, final Object var2) {
      return (PolicySecurityController.Loader)AccessController.doPrivileged(new PrivilegedAction<Object>() {
         @Override
         public Object run() {
            return new PolicySecurityController.Loader(var1, (CodeSource)var2);
         }
      });
   }

   @Override
   public Object getDynamicSecurityDomain(Object var1) {
      return var1;
   }

   @Override
   public Object callWithDomain(Object var1, final Context var2, Callable var3, Scriptable var4, Scriptable var5, Object[] var6) {
      final ClassLoader var7 = (ClassLoader)AccessController.doPrivileged(new PrivilegedAction<Object>() {
         @Override
         public Object run() {
            return var2.getApplicationClassLoader();
         }
      });
      final CodeSource var8 = (CodeSource)var1;
      Map var9;
      synchronized (callers) {
         var9 = callers.get(var8);
         if (var9 == null) {
            var9 = new WeakHashMap();
            callers.put(var8, var9);
         }
      }

      PolicySecurityController.SecureCaller var18;
      synchronized (var9) {
         SoftReference var12 = (SoftReference)var9.get(var7);
         if (var12 != null) {
            var18 = (PolicySecurityController.SecureCaller)var12.get();
         } else {
            var18 = null;
         }

         if (var18 == null) {
            try {
               var18 = (PolicySecurityController.SecureCaller)AccessController.doPrivileged(
                  new PrivilegedExceptionAction<Object>() {
                     @Override
                     public Object run() throws Exception {
                        PolicySecurityController.Loader var1 = new PolicySecurityController.Loader(var7, var8);
                        Class var2 = var1.defineClass(
                           PolicySecurityController.SecureCaller.class.getName() + "Impl", PolicySecurityController.secureCallerImplBytecode
                        );
                        return var2.getDeclaredConstructor().newInstance();
                     }
                  }
               );
               var9.put(var7, new SoftReference<>(var18));
            } catch (PrivilegedActionException var15) {
               throw new UndeclaredThrowableException(var15.getCause());
            }
         }
      }

      return var18.call(var3, var2, var4, var5, var6);
   }

   private static byte[] loadBytecode() {
      String var0 = PolicySecurityController.SecureCaller.class.getName();
      ClassFileWriter var1 = new ClassFileWriter(var0 + "Impl", var0, "<generated>");
      var1.startMethod("<init>", "()V", (short)1);
      var1.addALoad(0);
      var1.addInvoke(183, var0, "<init>", "()V");
      var1.add(177);
      var1.stopMethod((short)1);
      String var2 = "Lorg/mozilla/javascript/Context;Lorg/mozilla/javascript/Scriptable;Lorg/mozilla/javascript/Scriptable;[Ljava/lang/Object;)Ljava/lang/Object;";
      var1.startMethod("call", "(Lorg/mozilla/javascript/Callable;" + var2, (short)17);

      for (int var3 = 1; var3 < 6; var3++) {
         var1.addALoad(var3);
      }

      var1.addInvoke(185, "org/mozilla/javascript/Callable", "call", "(" + var2);
      var1.add(176);
      var1.stopMethod((short)6);
      return var1.toByteArray();
   }

   private static class Loader extends SecureClassLoader implements GeneratedClassLoader {
      private final CodeSource codeSource;

      Loader(ClassLoader var1, CodeSource var2) {
         super(var1);
         this.codeSource = var2;
      }

      @Override
      public Class<?> defineClass(String var1, byte[] var2) {
         return this.defineClass(var1, var2, 0, var2.length, this.codeSource);
      }

      @Override
      public void linkClass(Class<?> var1) {
         this.resolveClass(var1);
      }
   }

   public abstract static class SecureCaller {
      public abstract Object call(Callable var1, Context var2, Scriptable var3, Scriptable var4, Object[] var5);
   }
}
