package org.apache.bcel.util;

import java.io.IOException;
import java.io.InputStream;
import java.util.HashMap;
import java.util.Map;
import org.apache.bcel.classfile.ClassParser;
import org.apache.bcel.classfile.JavaClass;

public class ClassLoaderRepository implements Repository {
   private final java.lang.ClassLoader loader;
   private final Map<String, JavaClass> loadedClasses = new HashMap<>();

   public ClassLoaderRepository(java.lang.ClassLoader var1) {
      this.loader = var1;
   }

   @Override
   public void clear() {
      this.loadedClasses.clear();
   }

   @Override
   public JavaClass findClass(String var1) {
      return this.loadedClasses.get(var1);
   }

   @Override
   public ClassPath getClassPath() {
      return null;
   }

   @Override
   public JavaClass loadClass(Class<?> var1) throws ClassNotFoundException {
      return this.loadClass(var1.getName());
   }

   @Override
   public JavaClass loadClass(String var1) throws ClassNotFoundException {
      String var2 = var1.replace('.', '/');
      JavaClass var3 = this.findClass(var1);
      if (var3 != null) {
         return var3;
      }

      try (InputStream var4 = this.loader.getResourceAsStream(var2 + ".class")) {
         if (var4 == null) {
            throw new ClassNotFoundException(var1 + " not found.");
         }

         ClassParser var6 = new ClassParser(var4, var1);
         var3 = var6.parse();
         this.storeClass(var3);
         return var3;
      } catch (IOException var19) {
         throw new ClassNotFoundException(var1 + " not found: " + var19, var19);
      }
   }

   @Override
   public void removeClass(JavaClass var1) {
      this.loadedClasses.remove(var1.getClassName());
   }

   @Override
   public void storeClass(JavaClass var1) {
      this.loadedClasses.put(var1.getClassName(), var1);
      var1.setRepository(this);
   }
}
