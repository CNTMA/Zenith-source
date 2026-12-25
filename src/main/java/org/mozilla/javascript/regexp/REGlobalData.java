package org.mozilla.javascript.regexp;

class REGlobalData {
   boolean multiline;
   RECompiled regexp;
   int skipped;
   int cp;
   long[] parens;
   REProgState stateStackTop;
   REBackTrackData backTrackStackTop;

   int parensIndex(int var1) {
      return (int)this.parens[var1];
   }

   int parensLength(int var1) {
      return (int)(this.parens[var1] >>> 32);
   }

   void setParens(int var1, int var2, int var3) {
      if (this.backTrackStackTop != null && this.backTrackStackTop.parens == this.parens) {
         this.parens = (long[])this.parens.clone();
      }

      this.parens[var1] = var2 & 4294967295L | (long)var3 << 32;
   }
}
