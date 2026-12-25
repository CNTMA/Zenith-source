package org.apache.bcel.util;

import java.lang.ref.SoftReference;
import java.util.HashMap;
import java.util.Map;
import org.apache.bcel.classfile.JavaClass;

public class MemorySensitiveClassPathRepository extends AbstractClassPathRepository {
   private final Map<String, SoftReference<JavaClass>> loadedClasses = new HashMap<>();

   public MemorySensitiveClassPathRepository(ClassPath var1) {
      super(var1);
   }

   @Override
   public void clear() {
      this.loadedClasses.clear();
   }

   @Override
   public JavaClass findClass(String var1) {
      SoftReference var2 = this.loadedClasses.get(var1);
      return var2 == null ? null : (JavaClass)var2.get();
   }

   @Override
   public void removeClass(JavaClass var1) {
      this.loadedClasses.remove(var1.getClassName());
   }

   @Override
   public void storeClass(JavaClass var1) {
      this.loadedClasses.put(var1.getClassName(), new SoftReference<>(var1));
      var1.setRepository(this);
   }
}
