package org.mozilla.classfile;

final class ClassFileField {
   private short itsNameIndex;
   private short itsTypeIndex;
   private short itsFlags;
   private boolean itsHasAttributes;
   private short itsAttr1;
   private short itsAttr2;
   private short itsAttr3;
   private int itsIndex;

   ClassFileField(short var1, short var2, short var3) {
      this.itsNameIndex = var1;
      this.itsTypeIndex = var2;
      this.itsFlags = var3;
      this.itsHasAttributes = false;
   }

   void setAttributes(short var1, short var2, short var3, int var4) {
      this.itsHasAttributes = true;
      this.itsAttr1 = var1;
      this.itsAttr2 = var2;
      this.itsAttr3 = var3;
      this.itsIndex = var4;
   }

   int write(byte[] var1, int var2) {
      var2 = ClassFileWriter.putInt16(this.itsFlags, var1, var2);
      var2 = ClassFileWriter.putInt16(this.itsNameIndex, var1, var2);
      var2 = ClassFileWriter.putInt16(this.itsTypeIndex, var1, var2);
      if (!this.itsHasAttributes) {
         var2 = ClassFileWriter.putInt16(0, var1, var2);
      } else {
         var2 = ClassFileWriter.putInt16(1, var1, var2);
         var2 = ClassFileWriter.putInt16(this.itsAttr1, var1, var2);
         var2 = ClassFileWriter.putInt16(this.itsAttr2, var1, var2);
         var2 = ClassFileWriter.putInt16(this.itsAttr3, var1, var2);
         var2 = ClassFileWriter.putInt16(this.itsIndex, var1, var2);
      }

      return var2;
   }

   int getWriteSize() {
      int var1 = 6;
      if (!this.itsHasAttributes) {
         var1 += 2;
      } else {
         var1 += 10;
      }

      return var1;
   }
}
