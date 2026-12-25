package io.github.jaredmdobson.concentus;

class SilkResamplerState {
   final int[] sIIR = new int[6];
   final int[] sFIR_i32 = new int[36];
   final short[] sFIR_i16 = new short[36];
   final short[] delayBuf = new short[48];
   int resampler_function = 0;
   int batchSize = 0;
   int invRatio_Q16 = 0;
   int FIR_Order = 0;
   int FIR_Fracs = 0;
   int Fs_in_kHz = 0;
   int Fs_out_kHz = 0;
   int inputDelay = 0;
   short[] Coefs = null;

   void Reset() {
      Arrays.MemSet(this.sIIR, 0, 6);
      Arrays.MemSet(this.sFIR_i32, 0, 36);
      Arrays.MemSet(this.sFIR_i16, (short)0, 36);
      Arrays.MemSet(this.delayBuf, (short)0, 48);
      this.resampler_function = 0;
      this.batchSize = 0;
      this.invRatio_Q16 = 0;
      this.FIR_Order = 0;
      this.FIR_Fracs = 0;
      this.Fs_in_kHz = 0;
      this.Fs_out_kHz = 0;
      this.inputDelay = 0;
      this.Coefs = null;
   }

   void Assign(SilkResamplerState var1) {
      this.resampler_function = var1.resampler_function;
      this.batchSize = var1.batchSize;
      this.invRatio_Q16 = var1.invRatio_Q16;
      this.FIR_Order = var1.FIR_Order;
      this.FIR_Fracs = var1.FIR_Fracs;
      this.Fs_in_kHz = var1.Fs_in_kHz;
      this.Fs_out_kHz = var1.Fs_out_kHz;
      this.inputDelay = var1.inputDelay;
      this.Coefs = var1.Coefs;
      System.arraycopy(var1.sIIR, 0, this.sIIR, 0, 6);
      System.arraycopy(var1.sFIR_i32, 0, this.sFIR_i32, 0, 36);
      System.arraycopy(var1.sFIR_i16, 0, this.sFIR_i16, 0, 36);
      System.arraycopy(var1.delayBuf, 0, this.delayBuf, 0, 48);
   }
}
