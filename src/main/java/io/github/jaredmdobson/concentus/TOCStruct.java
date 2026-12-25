package io.github.jaredmdobson.concentus;

class TOCStruct {
   int VADFlag = 0;
   final int[] VADFlags = new int[3];
   int inbandFECFlag = 0;

   void Reset() {
      this.VADFlag = 0;
      Arrays.MemSet(this.VADFlags, 0, 3);
      this.inbandFECFlag = 0;
   }
}
