package org.apache.bcel.verifier.structurals;

public class Frame {
   @Deprecated
   protected static UninitializedObjectType _this;
   private final LocalVariables locals;
   private final OperandStack stack;

   public static UninitializedObjectType getThis() {
      return _this;
   }

   public static void setThis(UninitializedObjectType var0) {
      _this = var0;
   }

   public Frame(int var1, int var2) {
      this.locals = new LocalVariables(var1);
      this.stack = new OperandStack(var2);
   }

   public Frame(LocalVariables var1, OperandStack var2) {
      this.locals = var1;
      this.stack = var2;
   }

   @Override
   protected Object clone() {
      return new Frame(this.locals.getClone(), this.stack.getClone());
   }

   @Override
   public boolean equals(Object var1) {
      if (!(var1 instanceof Frame)) {
         return false;
      }

      Frame var2 = (Frame)var1;
      return this.stack.equals(var2.stack) && this.locals.equals(var2.locals);
   }

   public Frame getClone() {
      return (Frame)this.clone();
   }

   public LocalVariables getLocals() {
      return this.locals;
   }

   public OperandStack getStack() {
      return this.stack;
   }

   @Override
   public int hashCode() {
      return this.stack.hashCode() ^ this.locals.hashCode();
   }

   @Override
   public String toString() {
      Object var1 = "Local Variables:\n";
      var1 = var1 + this.locals;
      var1 = var1 + "OperandStack:\n";
      return var1 + this.stack;
   }
}
