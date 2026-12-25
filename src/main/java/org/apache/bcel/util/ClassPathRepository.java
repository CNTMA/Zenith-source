package org.apache.bcel.util;

import java.util.HashMap;
import java.util.Map;
import org.apache.bcel.classfile.JavaClass;

public class ClassPathRepository extends AbstractClassPathRepository {
   private final Map<String, JavaClass> loadedClasses = new HashMap<>();

   public ClassPathRepository(ClassPath var1) {
      super(var1);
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
   public void removeClass(JavaClass var1) {
      this.loadedClasses.remove(var1.getClassName());
   }

   @Override
   public void storeClass(JavaClass var1) {
      this.loadedClasses.put(var1.getClassName(), var1);
      var1.setRepository(this);
   }
}
