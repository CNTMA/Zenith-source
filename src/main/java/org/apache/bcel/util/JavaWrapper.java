package org.apache.bcel.util;

import java.lang.reflect.Method;
import java.lang.reflect.Modifier;
import org.apache.commons.lang3.StringUtils;

public class JavaWrapper {
   private final java.lang.ClassLoader loader;

   private static java.lang.ClassLoader getClassLoader() {
      String var0 = System.getProperty("bcel.classloader");
      if (StringUtils.isEmpty(var0)) {
         throw new IllegalStateException("The property 'bcel.classloader' must be defined");
      }

      try {
         return (java.lang.ClassLoader)Class.forName(var0).newInstance();
      } catch (Exception var2) {
         throw new IllegalStateException(var2.toString(), var2);
      }
   }

   public static void main(String[] var0) throws Exception {
      if (var0.length == 0) {
         System.out.println("Missing class name.");
      } else {
         String var1 = var0[0];
         String[] var2 = new String[var0.length - 1];
         System.arraycopy(var0, 1, var2, 0, var2.length);
         new JavaWrapper().runMain(var1, var2);
      }
   }

   public JavaWrapper() {
      this(getClassLoader());
   }

   public JavaWrapper(java.lang.ClassLoader var1) {
      this.loader = var1;
   }

   public void runMain(String var1, String[] var2) throws ClassNotFoundException {
      Class var3 = this.loader.loadClass(var1);
      Method var4 = null;

      try {
         var4 = var3.getMethod("main", var2.getClass());
         int var5 = var4.getModifiers();
         Class var6 = var4.getReturnType();
         if (!Modifier.isPublic(var5) || !Modifier.isStatic(var5) || Modifier.isAbstract(var5) || var6 != void.class) {
            throw new NoSuchMethodException();
         }
      } catch (NoSuchMethodException var8) {
         System.out.println("In class " + var1 + ": public static void main(String[] argv) is not defined");
         return;
      }

      try {
         var4.invoke(null, var2);
      } catch (Exception var7) {
         var7.printStackTrace();
      }
   }
}
