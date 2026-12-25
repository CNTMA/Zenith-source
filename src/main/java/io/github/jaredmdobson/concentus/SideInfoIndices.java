package io.github.jaredmdobson.concentus;

class SideInfoIndices {
   final byte[] GainsIndices = new byte[4];
   final byte[] LTPIndex = new byte[4];
   final byte[] NLSFIndices = new byte[17];
   short lagIndex = 0;
   byte contourIndex = 0;
   byte signalType = 0;
   byte quantOffsetType = 0;
   byte NLSFInterpCoef_Q2 = 0;
   byte PERIndex = 0;
   byte LTP_scaleIndex = 0;
   byte Seed = 0;

   void Reset() {
      Arrays.MemSet(this.GainsIndices, (byte)0, 4);
      Arrays.MemSet(this.LTPIndex, (byte)0, 4);
      Arrays.MemSet(this.NLSFIndices, (byte)0, 17);
      this.lagIndex = 0;
      this.contourIndex = 0;
      this.signalType = 0;
      this.quantOffsetType = 0;
      this.NLSFInterpCoef_Q2 = 0;
      this.PERIndex = 0;
      this.LTP_scaleIndex = 0;
      this.Seed = 0;
   }

   void Assign(SideInfoIndices var1) {
      System.arraycopy(var1.GainsIndices, 0, this.GainsIndices, 0, 4);
      System.arraycopy(var1.LTPIndex, 0, this.LTPIndex, 0, 4);
      System.arraycopy(var1.NLSFIndices, 0, this.NLSFIndices, 0, 17);
      this.lagIndex = var1.lagIndex;
      this.contourIndex = var1.contourIndex;
      this.signalType = var1.signalType;
      this.quantOffsetType = var1.quantOffsetType;
      this.NLSFInterpCoef_Q2 = var1.NLSFInterpCoef_Q2;
      this.PERIndex = var1.PERIndex;
      this.LTP_scaleIndex = var1.LTP_scaleIndex;
      this.Seed = var1.Seed;
   }
}
