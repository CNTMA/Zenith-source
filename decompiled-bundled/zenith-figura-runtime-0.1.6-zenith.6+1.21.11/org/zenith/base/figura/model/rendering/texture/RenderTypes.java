package org.zenith.base.figura.model.rendering.texture;

import com.mojang.blaze3d.pipeline.RenderPipeline;
import com.mojang.blaze3d.pipeline.RenderPipeline.Snippet;
import com.mojang.blaze3d.systems.RenderSystem;
import com.mojang.blaze3d.textures.FilterMode;
import java.util.function.BiFunction;
import java.util.function.Function;
import net.minecraft.class_1044;
import net.minecraft.class_10799;
import net.minecraft.class_12137;
import net.minecraft.class_12245;
import net.minecraft.class_12246;
import net.minecraft.class_12247;
import net.minecraft.class_12249;
import net.minecraft.class_12250;
import net.minecraft.class_156;
import net.minecraft.class_1921;
import net.minecraft.class_2960;
import net.minecraft.class_310;
import net.minecraft.class_12247.class_4750;

public enum RenderTypes {
   NONE(null),
   CUTOUT(class_12249::method_75994),
   CUTOUT_CULL(class_12249::method_75990),
   CUTOUT_EMISSIVE_SOLID(id -> RenderTypes.Layers.CUTOUT_EMISSIVE_SOLID.apply(id, true)),
   TRANSLUCENT(class_12249::method_76000),
   TRANSLUCENT_CULL(class_12249::method_75998),
   EMISSIVE(class_12249::method_76014),
   EMISSIVE_SOLID(id -> class_12249.method_75988(id, false)),
   EYES(class_12249::method_76014),
   END_PORTAL(t -> class_12249.method_76011(), false),
   END_GATEWAY(t -> class_12249.method_76013(), false),
   TEXTURED_PORTAL(RenderTypes.Layers.TEXTURED_PORTAL),
   GLINT(t -> class_12249.method_75997(), false, false),
   GLINT2(t -> class_12249.method_75995(), false, false),
   TEXTURED_GLINT(RenderTypes.Layers.TEXTURED_GLINT, true, false),
   LINES(t -> class_12249.method_76015(), false),
   LINES_STRIP(t -> class_12249.method_76015(), false),
   SOLID(t -> RenderTypes.Layers.SOLID, false),
   BLURRY(RenderTypes.Layers.BLURRY);

   private final Function<class_2960, class_1921> func;
   private final boolean texture;
   private final boolean offset;

   RenderTypes(Function<class_2960, class_1921> func) {
      this(func, true);
   }

   RenderTypes(Function<class_2960, class_1921> func, boolean texture) {
      this(func, texture, true);
   }

   RenderTypes(Function<class_2960, class_1921> func, boolean texture, boolean offset) {
      this.func = func;
      this.texture = texture;
      this.offset = offset;
   }

   public boolean isOffset() {
      return this.offset;
   }

   public class_1921 get(class_2960 id) {
      if (!this.texture) {
         return this.func.apply(id);
      } else {
         return id != null && this.func != null ? this.func.apply(id) : null;
      }
   }

   private static final class Layers {
      private static final RenderPipeline SOLID_PIPELINE = RenderPipeline.builder(new Snippet[]{class_10799.field_56860})
         .withLocation(class_2960.method_60655("zenith_figura", "pipeline/solid"))
         .withCull(false)
         .withDepthWrite(true)
         .build();
      static final class_1921 SOLID = class_1921.method_75940(
         "figura_solid",
         class_12247.method_75927(SOLID_PIPELINE).method_75929(256).method_75930(class_12245.field_63976).method_75931(class_12246.field_63983).method_75938()
      );
      static final BiFunction<class_2960, Boolean, class_1921> CUTOUT_EMISSIVE_SOLID = class_156.method_34865(
         (texture, affectsOutline) -> class_1921.method_75940(
            "figura_cutout_emissive_solid",
            class_12247.method_75927(class_10799.field_56812)
               .method_75929(256)
               .method_75934("Sampler0", texture)
               .method_75936()
               .method_75937()
               .method_75935()
               .method_75932(affectsOutline ? class_4750.field_21855 : class_4750.field_21853)
               .method_75938()
         )
      );
      static final Function<class_2960, class_1921> TEXTURED_PORTAL = class_156.method_34866(
         texture -> class_1921.method_75940(
            "figura_textured_portal",
            class_12247.method_75927(class_10799.field_56829)
               .method_75929(256)
               .method_75934("Sampler0", texture)
               .method_75934("Sampler1", texture)
               .method_75938()
         )
      );
      static final Function<class_2960, class_1921> BLURRY = class_156.method_34866(
         texture -> class_1921.method_75940(
            "figura_blurry",
            class_12247.method_75927(class_10799.field_56906)
               .method_75929(256)
               .method_75936()
               .method_75937()
               .method_75928()
               .method_75935()
               .method_76560("Sampler0", texture, () -> linearSampler(texture))
               .method_75932(class_4750.field_21855)
               .method_75938()
         )
      );
      static final Function<class_2960, class_1921> TEXTURED_GLINT = class_156.method_34866(
         texture -> class_1921.method_75940(
            "figura_textured_glint_direct",
            class_12247.method_75927(class_10799.field_56816)
               .method_75929(256)
               .method_75934("Sampler0", texture)
               .method_75933(class_12250.field_64070)
               .method_75938()
         )
      );

      private static class_12137 linearSampler(class_2960 texture) {
         class_1044 source = class_310.method_1551().method_1531().method_4619(texture);
         class_12137 sampler = source.method_75484();
         return RenderSystem.getSamplerCache().method_75293(sampler.method_75286(), sampler.method_75287(), FilterMode.LINEAR, FilterMode.LINEAR, false);
      }
   }
}
