package io.github.jaredmdobson.concentus;

class SilkLPState {
   final int[] In_LP_State = new int[2];
   int transition_frame_no = 0;
   int mode = 0;

   void Reset() {
      this.In_LP_State[0] = 0;
      this.In_LP_State[1] = 0;
      this.transition_frame_no = 0;
      this.mode = 0;
   }

   void silk_LP_variable_cutoff(short[] var1, int var2, int var3) {
      int[] var4 = new int[3];
      int[] var5 = new int[2];
      int var6 = 0;
      int var7 = 0;
      Inlines.OpusAssert(this.transition_frame_no >= 0 && this.transition_frame_no <= 256);
      if (this.mode != 0) {
         var6 = Inlines.silk_LSHIFT(256 - this.transition_frame_no, 10);
         var7 = Inlines.silk_RSHIFT(var6, 16);
         var6 -= Inlines.silk_LSHIFT(var7, 16);
         Inlines.OpusAssert(var7 >= 0);
         Inlines.OpusAssert(var7 < 5);
         Filters.silk_LP_interpolate_filter_taps(var4, var5, var7, var6);
         this.transition_frame_no = Inlines.silk_LIMIT(this.transition_frame_no + this.mode, 0, 256);
         Inlines.OpusAssert(true);
         Filters.silk_biquad_alt(var1, var2, var4, var5, this.In_LP_State, var1, var2, var3, 1);
      }
   }
}
