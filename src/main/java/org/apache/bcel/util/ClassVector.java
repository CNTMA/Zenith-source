package org.apache.bcel.util;

import java.io.Serializable;
import java.util.ArrayList;
import java.util.List;
import org.apache.bcel.classfile.JavaClass;

@Deprecated
public class ClassVector implements Serializable {
   private static final long serialVersionUID = 5600397075672780806L;
   @Deprecated
   protected List<JavaClass> vec = new ArrayList<>();

   public void addElement(JavaClass var1) {
      this.vec.add(var1);
   }

   public JavaClass elementAt(int var1) {
      return this.vec.get(var1);
   }

   public void removeElementAt(int var1) {
      this.vec.remove(var1);
   }

   public JavaClass[] toArray() {
      return this.vec.toArray(JavaClass.EMPTY_ARRAY);
   }
}
