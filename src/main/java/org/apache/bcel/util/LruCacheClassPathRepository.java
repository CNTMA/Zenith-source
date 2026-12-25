package org.apache.bcel.util;

import java.util.LinkedHashMap;
import java.util.Map.Entry;
import org.apache.bcel.classfile.JavaClass;

public class LruCacheClassPathRepository extends AbstractClassPathRepository {
   private final LinkedHashMap<String, JavaClass> loadedClasses;

   public LruCacheClassPathRepository(ClassPath var1, final int var2) {
      super(var1);
      if (var2 < 1) {
         throw new IllegalArgumentException("cacheSize must be a positive number.");
      }

      int var3 = (int)(0.75 * var2);
      boolean var4 = true;
      this.loadedClasses = new LinkedHashMap<String, JavaClass>(var3, var2, true) {
         private static final long serialVersionUID = 1L;

         @Override
         protected boolean removeEldestEntry(Entry<String, JavaClass> var1) {
            return this.size() > var2;
         }
      };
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
