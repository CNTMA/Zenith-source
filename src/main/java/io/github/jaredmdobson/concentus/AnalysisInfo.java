package io.github.jaredmdobson.concentus;

class AnalysisInfo {
   boolean enabled = false;
   int valid = 0;
   float tonality = 0.0F;
   float tonality_slope = 0.0F;
   float noisiness = 0.0F;
   float activity = 0.0F;
   float music_prob = 0.0F;
   int bandwidth = 0;

   void Assign(AnalysisInfo var1) {
      this.valid = var1.valid;
      this.tonality = var1.tonality;
      this.tonality_slope = var1.tonality_slope;
      this.noisiness = var1.noisiness;
      this.activity = var1.activity;
      this.music_prob = var1.music_prob;
      this.bandwidth = var1.bandwidth;
   }

   void Reset() {
      this.valid = 0;
      this.tonality = 0.0F;
      this.tonality_slope = 0.0F;
      this.noisiness = 0.0F;
      this.activity = 0.0F;
      this.music_prob = 0.0F;
      this.bandwidth = 0;
   }
}
