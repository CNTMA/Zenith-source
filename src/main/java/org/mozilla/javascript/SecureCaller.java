package org.mozilla.javascript;

import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.lang.ref.SoftReference;
import java.lang.reflect.UndeclaredThrowableException;
import java.net.URL;
import java.security.AccessController;
import java.security.CodeSource;
import java.security.PrivilegedAction;
import java.security.PrivilegedActionException;
import java.security.PrivilegedExceptionAction;
import java.security.SecureClassLoader;
import java.util.Map;
import java.util.WeakHashMap;

public abstract class SecureCaller {
   private static final byte[] secureCallerImplBytecode = loadBytecode();
   private static final Map<CodeSource, Map<ClassLoader, SoftReference<SecureCaller>>> callers = new WeakHashMap<>();

   public abstract Object call(Callable var1, Context var2, Scriptable var3, Scriptable var4, Object[] var5);

   static Object callSecurely(final CodeSource var0, Callable var1, Context var2, Scriptable var3, Scriptable var4, Object[] var5) {
      final Thread var6 = Thread.currentThread();
      final ClassLoader var7 = (ClassLoader)AccessController.doPrivileged(new PrivilegedAction<Object>() {
         @Override
         public Object run() {
            return var6.getContextClassLoader();
         }
      });
      Map var8;
      synchronized (callers) {
         var8 = callers.get(var0);
         if (var8 == null) {
            var8 = new WeakHashMap();
            callers.put(var0, var8);
         }
      }

      SecureCaller var17;
      synchronized (var8) {
         SoftReference var11 = (SoftReference)var8.get(var7);
         if (var11 != null) {
            var17 = (SecureCaller)var11.get();
         } else {
            var17 = null;
         }

         if (var17 == null) {
            try {
               var17 = (SecureCaller)AccessController.doPrivileged(new PrivilegedExceptionAction<Object>() {
                  @Override
                  public Object run() throws Exception {
                     Class var2 = this.getClass();
                     ClassLoader var1;
                     if (var7.loadClass(var2.getName()) != var2) {
                        var1 = var2.getClassLoader();
                     } else {
                        var1 = var7;
                     }

                     SecureCaller.SecureClassLoaderImpl var3 = new SecureCaller.SecureClassLoaderImpl(var1);
                     Class var4 = var3.defineAndLinkClass(SecureCaller.class.getName() + "Impl", SecureCaller.secureCallerImplBytecode, var0);
                     return var4.getDeclaredConstructor().newInstance();
                  }
               });
               var8.put(var7, new SoftReference<>(var17));
            } catch (PrivilegedActionException var14) {
               throw new UndeclaredThrowableException(var14.getCause());
            }
         }
      }

      return var17.call(var1, var2, var3, var4, var5);
   }

   private static byte[] loadBytecode() {
      return (byte[])AccessController.doPrivileged(new PrivilegedAction<Object>() {
         @Override
         public Object run() {
            return SecureCaller.loadBytecodePrivileged();
         }
      });
   }

   private static byte[] loadBytecodePrivileged() {
      URL var0 = SecureCaller.class.getResource("SecureCallerImpl.clazz");

      try (InputStream var1 = var0.openStream()) {
         ByteArrayOutputStream var3 = new ByteArrayOutputStream();

         while (true) {
            int var4 = var1.read();
            if (var4 == -1) {
               return var3.toByteArray();
            }

            var3.write(var4);
         }
      } catch (IOException var17) {
         throw new UndeclaredThrowableException(var17);
      }
   }

   private static class SecureClassLoaderImpl extends SecureClassLoader {
      SecureClassLoaderImpl(ClassLoader var1) {
         super(var1);
      }

      Class<?> defineAndLinkClass(String var1, byte[] var2, CodeSource var3) {
         Class var4 = this.defineClass(var1, var2, 0, var2.length, var3);
         this.resolveClass(var4);
         return var4;
      }
   }
}
