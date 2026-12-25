package org.mozilla.classfile;

final class SuperBlock {
   private int index;
   private int start;
   private int end;
   private int[] locals;
   private int[] stack;
   private boolean isInitialized;
   private boolean isInQueue;

   SuperBlock(int var1, int var2, int var3, int[] var4) {
      this.index = var1;
      this.start = var2;
      this.end = var3;
      this.locals = new int[var4.length];
      System.arraycopy(var4, 0, this.locals, 0, var4.length);
      this.stack = new int[0];
      this.isInitialized = false;
      this.isInQueue = false;
   }

   int getIndex() {
      return this.index;
   }

   int[] getLocals() {
      int[] var1 = new int[this.locals.length];
      System.arraycopy(this.locals, 0, var1, 0, this.locals.length);
      return var1;
   }

   int[] getTrimmedLocals() {
      int var1 = this.locals.length - 1;

      while (var1 >= 0 && this.locals[var1] == 0 && !TypeInfo.isTwoWords(this.locals[var1 - 1])) {
         var1--;
      }

      int var2 = ++var1;

      for (int var3 = 0; var3 < var1; var3++) {
         if (TypeInfo.isTwoWords(this.locals[var3])) {
            var2--;
         }
      }

      int[] var7 = new int[var2];
      int var4 = 0;

      for (int var5 = 0; var4 < var2; var5++) {
         var7[var4] = this.locals[var5];
         if (TypeInfo.isTwoWords(this.locals[var5])) {
            var5++;
         }

         var4++;
      }

      return var7;
   }

   int[] getStack() {
      int[] var1 = new int[this.stack.length];
      System.arraycopy(this.stack, 0, var1, 0, this.stack.length);
      return var1;
   }

   boolean merge(int[] var1, int var2, int[] var3, int var4, ConstantPool var5) {
      if (!this.isInitialized) {
         System.arraycopy(var1, 0, this.locals, 0, var2);
         this.stack = new int[var4];
         System.arraycopy(var3, 0, this.stack, 0, var4);
         this.isInitialized = true;
         return true;
      } else if (this.locals.length == var2 && this.stack.length == var4) {
         boolean var6 = mergeState(this.locals, var1, var2, var5);
         boolean var7 = mergeState(this.stack, var3, var4, var5);
         return var6 || var7;
      } else {
         throw new IllegalArgumentException("bad merge attempt");
      }
   }

   private static boolean mergeState(int[] var0, int[] var1, int var2, ConstantPool var3) {
      boolean var4 = false;

      for (int var5 = 0; var5 < var2; var5++) {
         int var6 = var0[var5];
         var0[var5] = TypeInfo.merge(var0[var5], var1[var5], var3);
         if (var6 != var0[var5]) {
            var4 = true;
         }
      }

      return var4;
   }

   int getStart() {
      return this.start;
   }

   int getEnd() {
      return this.end;
   }

   @Override
   public String toString() {
      return "sb " + this.index;
   }

   boolean isInitialized() {
      return this.isInitialized;
   }

   void setInitialized(boolean var1) {
      this.isInitialized = var1;
   }

   boolean isInQueue() {
      return this.isInQueue;
   }

   void setInQueue(boolean var1) {
      this.isInQueue = var1;
   }
}
