package org.apache.bcel.generic;

import org.apache.bcel.Const;
import org.apache.bcel.Repository;
import org.apache.bcel.classfile.JavaClass;

public abstract class ReferenceType extends Type {
   ReferenceType() {
      super((byte)14, "<null object>");
   }

   protected ReferenceType(byte var1, String var2) {
      super(var1, var2);
   }

   @Deprecated
   public ReferenceType firstCommonSuperclass(ReferenceType var1) throws ClassNotFoundException {
      if (this.equals(Type.NULL)) {
         return var1;
      } else if (var1.equals(Type.NULL) || this.equals(var1)) {
         return this;
      } else {
         return !(this instanceof ArrayType) && !(var1 instanceof ArrayType) ? this.getFirstCommonSuperclassInternal(var1) : Type.OBJECT;
      }
   }

   public ReferenceType getFirstCommonSuperclass(ReferenceType var1) throws ClassNotFoundException {
      if (this.equals(Type.NULL)) {
         return var1;
      }

      if (!var1.equals(Type.NULL) && !this.equals(var1)) {
         if (this instanceof ArrayType && var1 instanceof ArrayType) {
            ArrayType var2 = (ArrayType)this;
            ArrayType var3 = (ArrayType)var1;
            if (var2.getDimensions() == var3.getDimensions() && var2.getBasicType() instanceof ObjectType && var3.getBasicType() instanceof ObjectType) {
               return new ArrayType(((ObjectType)var2.getBasicType()).getFirstCommonSuperclass((ObjectType)var3.getBasicType()), var2.getDimensions());
            }
         }

         return !(this instanceof ArrayType) && !(var1 instanceof ArrayType) ? this.getFirstCommonSuperclassInternal(var1) : Type.OBJECT;
      } else {
         return this;
      }
   }

   private ReferenceType getFirstCommonSuperclassInternal(ReferenceType var1) throws ClassNotFoundException {
      if ((!(this instanceof ObjectType) || !((ObjectType)this).referencesInterfaceExact())
         && (!(var1 instanceof ObjectType) || !((ObjectType)var1).referencesInterfaceExact())) {
         ObjectType var2 = (ObjectType)this;
         ObjectType var3 = (ObjectType)var1;
         JavaClass[] var4 = Repository.getSuperClasses(var2.getClassName());
         JavaClass[] var5 = Repository.getSuperClasses(var3.getClassName());
         if (var4 != null && var5 != null) {
            JavaClass[] var6 = new JavaClass[var4.length + 1];
            JavaClass[] var7 = new JavaClass[var5.length + 1];
            System.arraycopy(var4, 0, var6, 1, var4.length);
            System.arraycopy(var5, 0, var7, 1, var5.length);
            var6[0] = Repository.lookupClass(var2.getClassName());
            var7[0] = Repository.lookupClass(var3.getClassName());

            for (JavaClass var11 : var7) {
               for (JavaClass var15 : var6) {
                  if (var15.equals(var11)) {
                     return ObjectType.getInstance(var15.getClassName());
                  }
               }
            }

            return null;
         } else {
            return null;
         }
      } else {
         return Type.OBJECT;
      }
   }

   public boolean isAssignmentCompatibleWith(Type var1) throws ClassNotFoundException {
      if (!(var1 instanceof ReferenceType)) {
         return false;
      }

      ReferenceType var2 = (ReferenceType)var1;
      if (this.equals(Type.NULL)) {
         return true;
      }

      if (this instanceof ObjectType && ((ObjectType)this).referencesClassExact()) {
         if (var2 instanceof ObjectType
            && ((ObjectType)var2).referencesClassExact()
            && (this.equals(var2) || Repository.instanceOf(((ObjectType)this).getClassName(), ((ObjectType)var2).getClassName()))) {
            return true;
         }

         if (var2 instanceof ObjectType
            && ((ObjectType)var2).referencesInterfaceExact()
            && Repository.implementationOf(((ObjectType)this).getClassName(), ((ObjectType)var2).getClassName())) {
            return true;
         }
      }

      if (this instanceof ObjectType && ((ObjectType)this).referencesInterfaceExact()) {
         if (var2 instanceof ObjectType && ((ObjectType)var2).referencesClassExact() && var2.equals(Type.OBJECT)) {
            return true;
         }

         if (var2 instanceof ObjectType
            && ((ObjectType)var2).referencesInterfaceExact()
            && (this.equals(var2) || Repository.implementationOf(((ObjectType)this).getClassName(), ((ObjectType)var2).getClassName()))) {
            return true;
         }
      }

      if (this instanceof ArrayType) {
         if (var2 instanceof ObjectType && ((ObjectType)var2).referencesClassExact() && var2.equals(Type.OBJECT)) {
            return true;
         }

         if (var2 instanceof ArrayType) {
            Type var3 = ((ArrayType)this).getElementType();
            Type var4 = ((ArrayType)var2).getElementType();
            if (var3 instanceof BasicType && var4 instanceof BasicType && var3.equals(var4)) {
               return true;
            }

            if (var4 instanceof ReferenceType && var3 instanceof ReferenceType && ((ReferenceType)var3).isAssignmentCompatibleWith(var4)) {
               return true;
            }
         }

         if (var2 instanceof ObjectType && ((ObjectType)var2).referencesInterfaceExact()) {
            for (String var6 : Const.getInterfacesImplementedByArrays()) {
               if (var2.equals(ObjectType.getInstance(var6))) {
                  return true;
               }
            }
         }
      }

      return false;
   }

   public boolean isCastableTo(Type var1) throws ClassNotFoundException {
      return this.equals(Type.NULL) ? var1 instanceof ReferenceType : this.isAssignmentCompatibleWith(var1);
   }
}
