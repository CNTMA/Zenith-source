package org.mozilla.javascript;

public class DefiningClassLoader extends ClassLoader implements GeneratedClassLoader {
   private final ClassLoader parentLoader;

   public DefiningClassLoader() {
      this.parentLoader = this.getClass().getClassLoader();
   }

   public DefiningClassLoader(ClassLoader var1) {
      this.parentLoader = var1;
   }

   @Override
   public Class<?> defineClass(String var1, byte[] var2) {
      return super.defineClass(var1, var2, 0, var2.length, SecurityUtilities.getProtectionDomain(this.getClass()));
   }

   @Override
   public void linkClass(Class<?> var1) {
      this.resolveClass(var1);
   }

   @Override
   public Class<?> loadClass(String var1, boolean var2) throws ClassNotFoundException {
      Class var3 = this.findLoadedClass(var1);
      if (var3 == null) {
         if (this.parentLoader != null) {
            var3 = this.parentLoader.loadClass(var1);
         } else {
            var3 = this.findSystemClass(var1);
         }
      }

      if (var2) {
         this.resolveClass(var3);
      }

      return var3;
   }
}
