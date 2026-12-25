package org.mozilla.javascript;

import java.security.AccessController;
import java.security.PrivilegedAction;
import org.mozilla.javascript.xml.XMLLib;

public class ContextFactory {
   private static volatile boolean hasCustomGlobal;
   private static ContextFactory global = new ContextFactory();
   private volatile boolean sealed;
   private final Object listenersLock = new Object();
   private volatile Object listeners;
   private boolean disabledListening;
   private ClassLoader applicationClassLoader;

   public static ContextFactory getGlobal() {
      return global;
   }

   public static boolean hasExplicitGlobal() {
      return hasCustomGlobal;
   }

   public static synchronized void initGlobal(ContextFactory var0) {
      if (var0 == null) {
         throw new IllegalArgumentException();
      }

      if (hasCustomGlobal) {
         throw new IllegalStateException();
      }

      hasCustomGlobal = true;
      global = var0;
   }

   public static synchronized ContextFactory.GlobalSetter getGlobalSetter() {
      if (hasCustomGlobal) {
         throw new IllegalStateException();
      }

      hasCustomGlobal = true;

      class 1GlobalSetterImpl implements ContextFactory.GlobalSetter {
         @Override
         public void setContextFactoryGlobal(ContextFactory var1) {
            ContextFactory.global = var1 == null ? new ContextFactory() : var1;
         }

         @Override
         public ContextFactory getContextFactoryGlobal() {
            return ContextFactory.global;
         }
      }

      return new 1GlobalSetterImpl();
   }

   protected Context makeContext() {
      return new Context(this);
   }

   protected boolean hasFeature(Context var1, int var2) {
      switch (var2) {
         case 1:
            int var5 = var1.getLanguageVersion();
            return var5 == 100 || var5 == 110 || var5 == 120;
         case 2:
            return false;
         case 3:
            return true;
         case 4:
            int var4 = var1.getLanguageVersion();
            return var4 == 120;
         case 5:
            return true;
         case 6:
            int var3 = var1.getLanguageVersion();
            return var3 == 0 || var3 >= 160;
         case 7:
            return false;
         case 8:
            return false;
         case 9:
            return false;
         case 10:
            return false;
         case 11:
            return false;
         case 12:
            return false;
         case 13:
            return false;
         case 14:
            return true;
         case 15:
            return var1.getLanguageVersion() <= 170;
         case 16:
            return var1.getLanguageVersion() >= 200;
         case 17:
            return false;
         case 18:
            return false;
         case 19:
            return false;
         case 20:
            return true;
         case 21:
            return false;
         case 22:
            return false;
         default:
            throw new IllegalArgumentException(String.valueOf(var2));
      }
   }

   private static boolean isDom3Present() {
      Class var0 = Kit.classOrNull("org.w3c.dom.Node");
      if (var0 == null) {
         return false;
      }

      try {
         var0.getMethod("getUserData", String.class);
         return true;
      } catch (NoSuchMethodException var2) {
         return false;
      }
   }

   protected XMLLib.Factory getE4xImplementationFactory() {
      return isDom3Present() ? XMLLib.Factory.create("org.mozilla.javascript.xmlimpl.XMLLibImpl") : null;
   }

   protected GeneratedClassLoader createClassLoader(final ClassLoader var1) {
      return AccessController.doPrivileged(new PrivilegedAction<DefiningClassLoader>() {
         public DefiningClassLoader run() {
            return new DefiningClassLoader(var1);
         }
      });
   }

   public final ClassLoader getApplicationClassLoader() {
      return this.applicationClassLoader;
   }

   public final void initApplicationClassLoader(ClassLoader var1) {
      if (var1 == null) {
         throw new IllegalArgumentException("loader is null");
      }

      if (!Kit.testIfCanLoadRhinoClasses(var1)) {
         throw new IllegalArgumentException("Loader can not resolve Rhino classes");
      }

      if (this.applicationClassLoader != null) {
         throw new IllegalStateException("applicationClassLoader can only be set once");
      }

      this.checkNotSealed();
      this.applicationClassLoader = var1;
   }

   protected Object doTopCall(Callable var1, Context var2, Scriptable var3, Scriptable var4, Object[] var5) {
      Object var6 = var1.call(var2, var3, var4, var5);
      return var6 instanceof ConsString ? var6.toString() : var6;
   }

   protected void observeInstructionCount(Context var1, int var2) {
   }

   protected void onContextCreated(Context var1) {
      Object var2 = this.listeners;
      int var3 = 0;

      while (true) {
         ContextFactory.Listener var4 = (ContextFactory.Listener)Kit.getListener(var2, var3);
         if (var4 == null) {
            return;
         }

         var4.contextCreated(var1);
         var3++;
      }
   }

   protected void onContextReleased(Context var1) {
      Object var2 = this.listeners;
      int var3 = 0;

      while (true) {
         ContextFactory.Listener var4 = (ContextFactory.Listener)Kit.getListener(var2, var3);
         if (var4 == null) {
            return;
         }

         var4.contextReleased(var1);
         var3++;
      }
   }

   public final void addListener(ContextFactory.Listener var1) {
      this.checkNotSealed();
      synchronized (this.listenersLock) {
         if (this.disabledListening) {
            throw new IllegalStateException();
         }

         this.listeners = Kit.addListener(this.listeners, var1);
      }
   }

   public final void removeListener(ContextFactory.Listener var1) {
      this.checkNotSealed();
      synchronized (this.listenersLock) {
         if (this.disabledListening) {
            throw new IllegalStateException();
         }

         this.listeners = Kit.removeListener(this.listeners, var1);
      }
   }

   final void disableContextListening() {
      this.checkNotSealed();
      synchronized (this.listenersLock) {
         this.disabledListening = true;
         this.listeners = null;
      }
   }

   public final boolean isSealed() {
      return this.sealed;
   }

   public final void seal() {
      this.checkNotSealed();
      this.sealed = true;
   }

   protected final void checkNotSealed() {
      if (this.sealed) {
         throw new IllegalStateException();
      }
   }

   public final <T> T call(ContextAction<T> var1) {
      return Context.call(this, var1);
   }

   public Context enterContext() {
      return this.enterContext(null);
   }

   @Deprecated
   public final Context enter() {
      return this.enterContext(null);
   }

   @Deprecated
   public final void exit() {
      Context.exit();
   }

   public final Context enterContext(Context var1) {
      return Context.enter(var1, this);
   }

   public interface GlobalSetter {
      void setContextFactoryGlobal(ContextFactory var1);

      ContextFactory getContextFactoryGlobal();
   }

   public interface Listener {
      void contextCreated(Context var1);

      void contextReleased(Context var1);
   }
}
