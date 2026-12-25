package org.mozilla.javascript.regexp;

import org.mozilla.javascript.Context;

class CompilerState {
   Context cx;
   char[] cpbegin;
   int cpend;
   int cp;
   int flags;
   int backReferenceLimit;
   int maxBackReference;
   int parenCount;
   int parenNesting;
   int classCount;
   int progLength;
   RENode result;

   CompilerState(Context var1, char[] var2, int var3, int var4) {
      this.cx = var1;
      this.cpbegin = var2;
      this.cp = 0;
      this.cpend = var3;
      this.flags = var4;
      this.backReferenceLimit = Integer.MAX_VALUE;
      this.maxBackReference = 0;
      this.parenCount = 0;
      this.classCount = 0;
      this.progLength = 0;
   }
}
