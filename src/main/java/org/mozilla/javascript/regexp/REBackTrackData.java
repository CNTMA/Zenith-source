package org.mozilla.javascript.regexp;

class REBackTrackData {
   final REBackTrackData previous;
   final int op;
   final int pc;
   final int cp;
   final int continuationOp;
   final int continuationPc;
   final long[] parens;
   final REProgState stateStackTop;

   REBackTrackData(REGlobalData var1, int var2, int var3, int var4, int var5, int var6) {
      this.previous = var1.backTrackStackTop;
      this.op = var2;
      this.pc = var3;
      this.cp = var4;
      this.continuationOp = var5;
      this.continuationPc = var6;
      this.parens = var1.parens;
      this.stateStackTop = var1.stateStackTop;
   }
}
