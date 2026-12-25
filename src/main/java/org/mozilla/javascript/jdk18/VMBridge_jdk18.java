package org.mozilla.javascript.jdk18;

import java.lang.reflect.AccessibleObject;
import java.lang.reflect.Constructor;
import java.lang.reflect.InvocationHandler;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.lang.reflect.Proxy;
import org.mozilla.javascript.Context;
import org.mozilla.javascript.ContextFactory;
import org.mozilla.javascript.InterfaceAdapter;
import org.mozilla.javascript.Scriptable;
import org.mozilla.javascript.VMBridge;

public class VMBridge_jdk18 extends VMBridge {
   private static final ThreadLocal<Object[]> contextLocal = new ThreadLocal<>();

   @Override
   protected Object getThreadContextHelper() {
      Object[] var1 = contextLocal.get();
      if (var1 == null) {
         var1 = new Object[1];
         contextLocal.set(var1);
      }

      return var1;
   }

   @Override
   protected Context getContext(Object var1) {
      Object[] var2 = (Object[])var1;
      return (Context)var2[0];
   }

   @Override
   protected void setContext(Object var1, Context var2) {
      Object[] var3 = (Object[])var1;
      var3[0] = var2;
   }

   @Override
   protected boolean tryToMakeAccessible(AccessibleObject var1) {
      if (var1.isAccessible()) {
         return true;
      }

      try {
         var1.setAccessible(true);
      } catch (Exception var3) {
      }

      return var1.isAccessible();
   }

   @Override
   protected Object getInterfaceProxyHelper(ContextFactory var1, Class<?>[] var2) {
      ClassLoader var3 = var2[0].getClassLoader();
      Class var4 = Proxy.getProxyClass(var3, var2);

      try {
         return var4.getConstructor(InvocationHandler.class);
      } catch (NoSuchMethodException var7) {
         throw new IllegalStateException(var7);
      }
   }

   @Override
   protected Object newInterfaceProxy(Object var1, final ContextFactory var2, final InterfaceAdapter var3, final Object var4, final Scriptable var5) {
      Constructor var6 = (Constructor)var1;
      InvocationHandler var7 = new InvocationHandler() {
         @Override
         public Object invoke(Object var1, Method var2x, Object[] var3x) {
            if (var2x.getDeclaringClass() == Object.class) {
               String var4x = var2x.getName();
               if (var4x.equals("equals")) {
                  Object var5x = var3x[0];
                  return var1 == var5x;
               }

               if (var4x.equals("hashCode")) {
                  return var4.hashCode();
               }

               if (var4x.equals("toString")) {
                  return "Proxy[" + var4.toString() + "]";
               }
            }

            return var3.invoke(var2, var4, var5, var1, var2x, var3x);
         }
      };

      try {
         return var6.newInstance(var7);
      } catch (InvocationTargetException var10) {
         throw Context.throwAsScriptRuntimeEx(var10);
      } catch (IllegalAccessException var11) {
         throw new IllegalStateException(var11);
      } catch (InstantiationException var12) {
         throw new IllegalStateException(var12);
      }
   }
}
