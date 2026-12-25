package org.apache.bcel.util;

import org.apache.bcel.classfile.JavaClass;

public interface Repository {
   void clear();

   JavaClass findClass(String var1);

   ClassPath getClassPath();

   JavaClass loadClass(Class<?> var1) throws ClassNotFoundException;

   JavaClass loadClass(String var1) throws ClassNotFoundException;

   void removeClass(JavaClass var1);

   void storeClass(JavaClass var1);
}
