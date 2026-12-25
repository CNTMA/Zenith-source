package org.mozilla.javascript;

import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.lang.reflect.Proxy;
import java.util.Map;

class JavaMembers_jdk11 extends JavaMembers {
   JavaMembers_jdk11(Scriptable var1, Class<?> var2, boolean var3) {
      super(var1, var2, var3);
   }

   @Override
   void discoverPublicMethods(Class<?> var1, Map<JavaMembers.MethodSignature, Method> var2) {
      if (isExportedClass(var1)) {
         super.discoverPublicMethods(var1, var2);
      } else {
         Method[] var3 = var1.getMethods();

         for (Method var7 : var3) {
            var7 = findAccessibleMethod(var7);
            registerMethod(var2, var7);
         }
      }
   }

   private static boolean isExportedClass(Class<?> var0) {
      Package var2 = var0.getPackage();
      String var1;
      if (var2 == null) {
         if (!Proxy.isProxyClass(var0)) {
            return true;
         }

         String var3 = var0.getName();
         var1 = var3.substring(0, var3.lastIndexOf(46));
      } else {
         var1 = var2.getName();
      }

      Class var4 = var0.getClass();

      Method var12;
      try {
         var12 = var4.getMethod("getModule");
      } catch (NoSuchMethodException var11) {
         return true;
      }

      Object var5;
      try {
         var5 = var12.invoke(var0);
      } catch (IllegalAccessException | IllegalArgumentException | InvocationTargetException var10) {
         return false;
      }

      Class var6 = var5.getClass();

      boolean var7;
      try {
         Method var8 = var6.getMethod("isExported", String.class);
         var7 = (Boolean)var8.invoke(var5, var1);
      } catch (NoSuchMethodException | IllegalAccessException | IllegalArgumentException | InvocationTargetException var9) {
         var7 = false;
      }

      return var7;
   }

   private static Method findAccessibleMethod(Method var0) {
      Class var1 = var0.getDeclaringClass();
      String var2 = var0.getName();
      Class[] var3 = var0.getParameterTypes();

      while (true) {
         for (Class var7 : var1.getInterfaces()) {
            try {
               var0 = var7.getMethod(var2, var3);
               return var0;
            } catch (NoSuchMethodException var10) {
            }
         }

         var1 = var1.getSuperclass();
         if (var1 == null) {
            break;
         }

         if (isExportedClass(var1)) {
            try {
               var0 = var1.getMethod(var2, var3);
               break;
            } catch (NoSuchMethodException var9) {
            }
         }
      }

      return var0;
   }
}
