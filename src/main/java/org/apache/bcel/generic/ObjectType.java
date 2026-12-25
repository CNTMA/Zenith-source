package org.apache.bcel.generic;

import org.apache.bcel.Repository;
import org.apache.bcel.classfile.JavaClass;
import org.apache.bcel.classfile.Utility;

public class ObjectType extends ReferenceType {
   private final String className;

   public static ObjectType getInstance(String var0) {
      return new ObjectType(var0);
   }

   public ObjectType(String var1) {
      super((byte)14, "L" + var1.replace('.', '/') + ";");
      this.className = Utility.pathToPackage(var1);
   }

   public boolean accessibleTo(ObjectType var1) throws ClassNotFoundException {
      JavaClass var2 = Repository.lookupClass(this.className);
      if (var2.isPublic()) {
         return true;
      }

      JavaClass var3 = Repository.lookupClass(var1.className);
      return var3.getPackageName().equals(var2.getPackageName());
   }

   @Override
   public boolean equals(Object var1) {
      return var1 instanceof ObjectType && ((ObjectType)var1).className.equals(this.className);
   }

   public String getClassName() {
      return this.className;
   }

   @Override
   public int hashCode() {
      return this.className.hashCode();
   }

   @Deprecated
   public boolean referencesClass() {
      try {
         JavaClass var1 = Repository.lookupClass(this.className);
         return var1.isClass();
      } catch (ClassNotFoundException var2) {
         return false;
      }
   }

   public boolean referencesClassExact() throws ClassNotFoundException {
      JavaClass var1 = Repository.lookupClass(this.className);
      return var1.isClass();
   }

   @Deprecated
   public boolean referencesInterface() {
      try {
         JavaClass var1 = Repository.lookupClass(this.className);
         return !var1.isClass();
      } catch (ClassNotFoundException var2) {
         return false;
      }
   }

   public boolean referencesInterfaceExact() throws ClassNotFoundException {
      JavaClass var1 = Repository.lookupClass(this.className);
      return !var1.isClass();
   }

   public boolean subclassOf(ObjectType var1) throws ClassNotFoundException {
      return !this.referencesInterfaceExact() && !var1.referencesInterfaceExact() ? Repository.instanceOf(this.className, var1.className) : false;
   }
}
