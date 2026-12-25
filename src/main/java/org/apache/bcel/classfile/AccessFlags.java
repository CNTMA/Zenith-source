package org.apache.bcel.classfile;

public abstract class AccessFlags {
   @java.lang.Deprecated
   protected int access_flags;

   public AccessFlags() {
   }

   public AccessFlags(int var1) {
      this.access_flags = var1;
   }

   public final int getAccessFlags() {
      return this.access_flags;
   }

   public final int getModifiers() {
      return this.access_flags;
   }

   public final boolean isAbstract() {
      return (this.access_flags & 1024) != 0;
   }

   public final void isAbstract(boolean var1) {
      this.setFlag(1024, var1);
   }

   public final boolean isAnnotation() {
      return (this.access_flags & 8192) != 0;
   }

   public final void isAnnotation(boolean var1) {
      this.setFlag(8192, var1);
   }

   public final boolean isEnum() {
      return (this.access_flags & 16384) != 0;
   }

   public final void isEnum(boolean var1) {
      this.setFlag(16384, var1);
   }

   public final boolean isFinal() {
      return (this.access_flags & 16) != 0;
   }

   public final void isFinal(boolean var1) {
      this.setFlag(16, var1);
   }

   public final boolean isInterface() {
      return (this.access_flags & 512) != 0;
   }

   public final void isInterface(boolean var1) {
      this.setFlag(512, var1);
   }

   public final boolean isNative() {
      return (this.access_flags & 256) != 0;
   }

   public final void isNative(boolean var1) {
      this.setFlag(256, var1);
   }

   public final boolean isPrivate() {
      return (this.access_flags & 2) != 0;
   }

   public final void isPrivate(boolean var1) {
      this.setFlag(2, var1);
   }

   public final boolean isProtected() {
      return (this.access_flags & 4) != 0;
   }

   public final void isProtected(boolean var1) {
      this.setFlag(4, var1);
   }

   public final boolean isPublic() {
      return (this.access_flags & 1) != 0;
   }

   public final void isPublic(boolean var1) {
      this.setFlag(1, var1);
   }

   public final boolean isStatic() {
      return (this.access_flags & 8) != 0;
   }

   public final void isStatic(boolean var1) {
      this.setFlag(8, var1);
   }

   public final boolean isStrictfp() {
      return (this.access_flags & 2048) != 0;
   }

   public final void isStrictfp(boolean var1) {
      this.setFlag(2048, var1);
   }

   public final boolean isSynchronized() {
      return (this.access_flags & 32) != 0;
   }

   public final void isSynchronized(boolean var1) {
      this.setFlag(32, var1);
   }

   public final boolean isSynthetic() {
      return (this.access_flags & 4096) != 0;
   }

   public final void isSynthetic(boolean var1) {
      this.setFlag(4096, var1);
   }

   public final boolean isTransient() {
      return (this.access_flags & 128) != 0;
   }

   public final void isTransient(boolean var1) {
      this.setFlag(128, var1);
   }

   public final boolean isVarArgs() {
      return (this.access_flags & 128) != 0;
   }

   public final void isVarArgs(boolean var1) {
      this.setFlag(128, var1);
   }

   public final boolean isVolatile() {
      return (this.access_flags & 64) != 0;
   }

   public final void isVolatile(boolean var1) {
      this.setFlag(64, var1);
   }

   public final void setAccessFlags(int var1) {
      this.access_flags = var1;
   }

   private void setFlag(int var1, boolean var2) {
      if ((this.access_flags & var1) != 0) {
         if (!var2) {
            this.access_flags ^= var1;
         }
      } else if (var2) {
         this.access_flags |= var1;
      }
   }

   public final void setModifiers(int var1) {
      this.setAccessFlags(var1);
   }
}
