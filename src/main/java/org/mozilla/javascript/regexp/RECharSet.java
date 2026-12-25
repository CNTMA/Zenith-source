package org.mozilla.javascript.regexp;

import java.io.Serializable;

final class RECharSet implements Serializable {
   private static final long serialVersionUID = 7931787979395898394L;
   final int length;
   final int startIndex;
   final int strlength;
   final boolean sense;
   transient volatile boolean converted;
   transient volatile byte[] bits;

   RECharSet(int var1, int var2, int var3, boolean var4) {
      this.length = var1;
      this.startIndex = var2;
      this.strlength = var3;
      this.sense = var4;
   }
}
