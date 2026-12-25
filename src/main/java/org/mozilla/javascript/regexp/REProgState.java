package org.mozilla.javascript.regexp;

class REProgState {
   final REProgState previous;
   final int min;
   final int max;
   final int index;
   final int continuationOp;
   final int continuationPc;
   final REBackTrackData backTrack;

   REProgState(REProgState var1, int var2, int var3, int var4, REBackTrackData var5, int var6, int var7) {
      this.previous = var1;
      this.min = var2;
      this.max = var3;
      this.index = var4;
      this.continuationOp = var6;
      this.continuationPc = var7;
      this.backTrack = var5;
   }
}
