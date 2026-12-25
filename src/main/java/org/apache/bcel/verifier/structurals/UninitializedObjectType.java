package org.apache.bcel.verifier.structurals;

import org.apache.bcel.Constants;
import org.apache.bcel.generic.ObjectType;
import org.apache.bcel.generic.ReferenceType;

public class UninitializedObjectType extends ReferenceType implements Constants {
   private final ObjectType initialized;

   public UninitializedObjectType(ObjectType var1) {
      super((byte)15, "<UNINITIALIZED OBJECT OF TYPE '" + var1.getClassName() + "'>");
      this.initialized = var1;
   }

   @Override
   public boolean equals(Object var1) {
      return !(var1 instanceof UninitializedObjectType) ? false : this.initialized.equals(((UninitializedObjectType)var1).initialized);
   }

   public ObjectType getInitialized() {
      return this.initialized;
   }

   @Override
   public int hashCode() {
      return this.initialized.hashCode();
   }
}
