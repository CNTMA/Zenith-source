package org.apache.bcel.util;

import java.io.IOException;
import java.io.InputStream;
import org.apache.bcel.classfile.ClassParser;
import org.apache.bcel.classfile.JavaClass;
import org.apache.bcel.classfile.Utility;

abstract class AbstractClassPathRepository implements Repository {
   private final ClassPath classPath;

   AbstractClassPathRepository(ClassPath var1) {
      this.classPath = var1;
   }

   @Override
   public abstract void clear();

   @Override
   public abstract JavaClass findClass(String var1);

   @Override
   public ClassPath getClassPath() {
      return this.classPath;
   }

   @Override
   public JavaClass loadClass(Class<?> var1) throws ClassNotFoundException {
      String var2 = var1.getName();
      JavaClass var3 = this.findClass(var2);
      if (var3 != null) {
         return var3;
      }

      String var4 = var2;
      int var5 = var4.lastIndexOf(46);
      if (var5 > 0) {
         var4 = var4.substring(var5 + 1);
      }

      try (InputStream var6 = var1.getResourceAsStream(var4 + ".class")) {
         return this.loadClass(var6, var2);
      } catch (IOException var20) {
         return null;
      }
   }

   private JavaClass loadClass(InputStream var1, String var2) throws ClassNotFoundException {
      try {
         if (var1 != null) {
            ClassParser var3 = new ClassParser(var1, var2);
            JavaClass var4 = var3.parse();
            this.storeClass(var4);
            return var4;
         }
      } catch (IOException var5) {
         throw new ClassNotFoundException("Exception while looking for class " + var2 + ": " + var5, var5);
      }

      throw new ClassNotFoundException("ClassRepository could not load " + var2);
   }

   @Override
   public JavaClass loadClass(String var1) throws ClassNotFoundException {
      if (var1 != null && !var1.isEmpty()) {
         var1 = Utility.pathToPackage(var1);
         JavaClass var2 = this.findClass(var1);
         if (var2 != null) {
            return var2;
         }

         try (InputStream var3 = this.classPath.getInputStream(var1)) {
            return this.loadClass(var3, var1);
         } catch (IOException var17) {
            throw new ClassNotFoundException("Exception while looking for class " + var1 + ": " + var17, var17);
         }
      } else {
         throw new IllegalArgumentException("Invalid class name " + var1);
      }
   }

   @Override
   public abstract void removeClass(JavaClass var1);

   @Override
   public abstract void storeClass(JavaClass var1);
}
