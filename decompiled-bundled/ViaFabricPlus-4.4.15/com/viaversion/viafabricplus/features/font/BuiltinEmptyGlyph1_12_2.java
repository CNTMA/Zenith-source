package com.viaversion.viafabricplus.features.font;

import com.mojang.blaze3d.textures.GpuTexture;
import net.minecraft.class_11642;
import net.minecraft.class_379;
import net.minecraft.class_382;
import net.minecraft.class_383;

public enum BuiltinEmptyGlyph1_12_2 implements class_379 {
   INSTANCE;

   private static final int WIDTH = 0;
   private static final int HEIGHT = 8;

   public float getAdvance() {
      return 0.0F;
   }

   public class_382 bake(class_11642 baker) {
      return baker.method_72797(this, new class_383() {
         public int method_2031() {
            return 0;
         }

         public int method_2032() {
            return 8;
         }

         public void method_2030(int x, int y, GpuTexture texture) {
         }

         public float method_2035() {
            return 1.0F;
         }

         public boolean method_2033() {
            return true;
         }
      });
   }
}
