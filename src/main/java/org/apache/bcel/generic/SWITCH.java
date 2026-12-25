package org.apache.bcel.generic;

import java.util.Arrays;

public final class SWITCH implements CompoundInstruction {
   private int[] match;
   private InstructionHandle[] targets;
   private final Select instruction;
   private final int matchLength;

   public SWITCH(int[] var1, InstructionHandle[] var2, InstructionHandle var3) {
      this(var1, var2, var3, 1);
   }

   public SWITCH(int[] var1, InstructionHandle[] var2, InstructionHandle var3, int var4) {
      this.match = (int[])var1.clone();
      this.targets = (InstructionHandle[])var2.clone();
      if ((this.matchLength = var1.length) < 2) {
         this.instruction = new TABLESWITCH(var1, var2, var3);
      } else {
         this.sort(0, this.matchLength - 1);
         if (this.matchIsOrdered(var4)) {
            this.fillup(var4, var3);
            this.instruction = new TABLESWITCH(this.match, this.targets, var3);
         } else {
            this.instruction = new LOOKUPSWITCH(this.match, this.targets, var3);
         }
      }
   }

   private void fillup(int var1, InstructionHandle var2) {
      int var3 = this.matchLength + this.matchLength * var1;
      int[] var4 = new int[var3];
      InstructionHandle[] var5 = new InstructionHandle[var3];
      int var6 = 1;
      var4[0] = this.match[0];
      var5[0] = this.targets[0];

      for (int var7 = 1; var7 < this.matchLength; var7++) {
         int var8 = this.match[var7 - 1];
         int var9 = this.match[var7] - var8;

         for (int var10 = 1; var10 < var9; var10++) {
            var4[var6] = var8 + var10;
            var5[var6] = var2;
            var6++;
         }

         var4[var6] = this.match[var7];
         var5[var6] = this.targets[var7];
         var6++;
      }

      this.match = Arrays.copyOf(var4, var6);
      this.targets = Arrays.copyOf(var5, var6);
   }

   public Instruction getInstruction() {
      return this.instruction;
   }

   @Override
   public InstructionList getInstructionList() {
      return new InstructionList(this.instruction);
   }

   private boolean matchIsOrdered(int var1) {
      for (int var2 = 1; var2 < this.matchLength; var2++) {
         if (this.match[var2] - this.match[var2 - 1] > var1) {
            return false;
         }
      }

      return true;
   }

   private void sort(int var1, int var2) {
      int var3 = var1;
      int var4 = var2;
      int var6 = this.match[var1 + var2 >>> 1];

      while (true) {
         while (this.match[var3] >= var6) {
            while (var6 < this.match[var4]) {
               var4--;
            }

            if (var3 <= var4) {
               int var5 = this.match[var3];
               this.match[var3] = this.match[var4];
               this.match[var4] = var5;
               InstructionHandle var7 = this.targets[var3];
               this.targets[var3] = this.targets[var4];
               this.targets[var4] = var7;
               var3++;
               var4--;
            }

            if (var3 > var4) {
               if (var1 < var4) {
                  this.sort(var1, var4);
               }

               if (var3 < var2) {
                  this.sort(var3, var2);
               }

               return;
            }
         }

         var3++;
      }
   }
}
