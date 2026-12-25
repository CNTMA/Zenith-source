package org.apache.bcel;

import java.io.IOException;
import org.apache.bcel.classfile.JavaClass;
import org.apache.bcel.util.ClassPath;
import org.apache.bcel.util.SyntheticRepository;

public abstract class Repository {
   private static org.apache.bcel.util.Repository repository = SyntheticRepository.getInstance();

   public static JavaClass addClass(JavaClass var0) {
      JavaClass var1 = repository.findClass(var0.getClassName());
      repository.storeClass(var0);
      return var1;
   }

   public static void clearCache() {
      repository.clear();
   }

   public static JavaClass[] getInterfaces(JavaClass var0) throws ClassNotFoundException {
      return var0.getAllInterfaces();
   }

   public static JavaClass[] getInterfaces(String var0) throws ClassNotFoundException {
      return getInterfaces(lookupClass(var0));
   }

   public static org.apache.bcel.util.Repository getRepository() {
      return repository;
   }

   public static JavaClass[] getSuperClasses(JavaClass var0) throws ClassNotFoundException {
      return var0.getSuperClasses();
   }

   public static JavaClass[] getSuperClasses(String var0) throws ClassNotFoundException {
      return getSuperClasses(lookupClass(var0));
   }

   public static boolean implementationOf(JavaClass var0, JavaClass var1) throws ClassNotFoundException {
      return var0.implementationOf(var1);
   }

   public static boolean implementationOf(JavaClass var0, String var1) throws ClassNotFoundException {
      return implementationOf(var0, lookupClass(var1));
   }

   public static boolean implementationOf(String var0, JavaClass var1) throws ClassNotFoundException {
      return implementationOf(lookupClass(var0), var1);
   }

   public static boolean implementationOf(String var0, String var1) throws ClassNotFoundException {
      return implementationOf(lookupClass(var0), lookupClass(var1));
   }

   public static boolean instanceOf(JavaClass var0, JavaClass var1) throws ClassNotFoundException {
      return var0.instanceOf(var1);
   }

   public static boolean instanceOf(JavaClass var0, String var1) throws ClassNotFoundException {
      return instanceOf(var0, lookupClass(var1));
   }

   public static boolean instanceOf(String var0, JavaClass var1) throws ClassNotFoundException {
      return instanceOf(lookupClass(var0), var1);
   }

   public static boolean instanceOf(String var0, String var1) throws ClassNotFoundException {
      return instanceOf(lookupClass(var0), lookupClass(var1));
   }

   public static JavaClass lookupClass(Class<?> var0) throws ClassNotFoundException {
      return repository.loadClass(var0);
   }

   public static JavaClass lookupClass(String var0) throws ClassNotFoundException {
      return repository.loadClass(var0);
   }

   public static ClassPath.ClassFile lookupClassFile(String var0) {
      try (ClassPath var1 = repository.getClassPath()) {
         return var1 == null ? null : var1.getClassFile(var0);
      } catch (IOException var16) {
         return null;
      }
   }

   public static void removeClass(JavaClass var0) {
      repository.removeClass(var0);
   }

   public static void removeClass(String var0) {
      repository.removeClass(repository.findClass(var0));
   }

   public static void setRepository(org.apache.bcel.util.Repository var0) {
      repository = var0;
   }
}
