package org.apache.bcel.util;

import java.util.HashMap;
import java.util.Map;
import org.apache.bcel.classfile.JavaClass;
import org.apache.commons.lang3.ArrayUtils;

public class ClassSet {
   private final Map<String, JavaClass> map = new HashMap<>();

   public boolean add(JavaClass var1) {
      return this.map.putIfAbsent(var1.getClassName(), var1) != null;
   }

   public boolean empty() {
      return this.map.isEmpty();
   }

   public String[] getClassNames() {
      return this.map.keySet().toArray(ArrayUtils.EMPTY_STRING_ARRAY);
   }

   public void remove(JavaClass var1) {
      this.map.remove(var1.getClassName());
   }

   public JavaClass[] toArray() {
      return this.map.values().toArray(JavaClass.EMPTY_ARRAY);
   }
}
