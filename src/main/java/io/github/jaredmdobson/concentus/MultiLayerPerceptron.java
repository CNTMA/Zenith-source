package io.github.jaredmdobson.concentus;

class MultiLayerPerceptron {
   private static final int MAX_NEURONS = 100;

   static float tansig_approx(float var0) {
      float var4 = 1.0F;
      if (!(var0 < 8.0F)) {
         return 1.0F;
      }

      if (!(var0 > -8.0F)) {
         return -1.0F;
      }

      if (var0 < 0.0F) {
         var0 = -var0;
         var4 = -1.0F;
      }

      int var1 = (int)Math.floor(0.5F + 25.0F * var0);
      var0 -= 0.04F * var1;
      float var2 = OpusTables.tansig_table[var1];
      float var3 = 1.0F - var2 * var2;
      var2 += var0 * var3 * (1.0F - var2 * var0);
      return var4 * var2;
   }

   static void mlp_process(MLPState var0, float[] var1, float[] var2) {
      float[] var4 = new float[100];
      float[] var5 = var0.weights;
      int var6 = 0;

      for (int var3 = 0; var3 < var0.topo[1]; var3++) {
         float var8 = var5[var6];
         var6++;

         for (int var7 = 0; var7 < var0.topo[0]; var7++) {
            var8 += var1[var7] * var5[var6];
            var6++;
         }

         var4[var3] = tansig_approx(var8);
      }

      for (int var9 = 0; var9 < var0.topo[2]; var9++) {
         float var11 = var5[var6];
         var6++;

         for (int var10 = 0; var10 < var0.topo[1]; var10++) {
            var11 += var4[var10] * var5[var6];
            var6++;
         }

         var2[var9] = tansig_approx(var11);
      }
   }
}
