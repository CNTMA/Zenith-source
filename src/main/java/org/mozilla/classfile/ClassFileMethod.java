package org.mozilla.classfile;

final class ClassFileMethod {
   private String itsName;
   private String itsType;
   private short itsNameIndex;
   private short itsTypeIndex;
   private short itsFlags;
   private byte[] itsCodeAttribute;

   ClassFileMethod(String var1, short var2, String var3, short var4, short var5) {
      this.itsName = var1;
      this.itsNameIndex = var2;
      this.itsType = var3;
      this.itsTypeIndex = var4;
      this.itsFlags = var5;
   }

   void setCodeAttribute(byte[] var1) {
      this.itsCodeAttribute = var1;
   }

   int write(byte[] var1, int var2) {
      var2 = ClassFileWriter.putInt16(this.itsFlags, var1, var2);
      var2 = ClassFileWriter.putInt16(this.itsNameIndex, var1, var2);
      var2 = ClassFileWriter.putInt16(this.itsTypeIndex, var1, var2);
      var2 = ClassFileWriter.putInt16(1, var1, var2);
      System.arraycopy(this.itsCodeAttribute, 0, var1, var2, this.itsCodeAttribute.length);
      return var2 + this.itsCodeAttribute.length;
   }

   int getWriteSize() {
      return 8 + this.itsCodeAttribute.length;
   }

   String getName() {
      return this.itsName;
   }

   String getType() {
      return this.itsType;
   }

   short getFlags() {
      return this.itsFlags;
   }
}
