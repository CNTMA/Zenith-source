package org.mozilla.classfile;

final class FieldOrMethodRef {
   private String className;
   private String name;
   private String type;
   private int hashCode = -1;

   FieldOrMethodRef(String var1, String var2, String var3) {
      this.className = var1;
      this.name = var2;
      this.type = var3;
   }

   public String getClassName() {
      return this.className;
   }

   public String getName() {
      return this.name;
   }

   public String getType() {
      return this.type;
   }

   @Override
   public boolean equals(Object var1) {
      if (!(var1 instanceof FieldOrMethodRef)) {
         return false;
      }

      FieldOrMethodRef var2 = (FieldOrMethodRef)var1;
      return this.className.equals(var2.className) && this.name.equals(var2.name) && this.type.equals(var2.type);
   }

   @Override
   public int hashCode() {
      if (this.hashCode == -1) {
         int var1 = this.className.hashCode();
         int var2 = this.name.hashCode();
         int var3 = this.type.hashCode();
         this.hashCode = var1 ^ var2 ^ var3;
      }

      return this.hashCode;
   }
}
