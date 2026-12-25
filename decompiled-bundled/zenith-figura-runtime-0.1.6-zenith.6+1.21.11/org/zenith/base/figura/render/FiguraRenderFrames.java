package org.zenith.base.figura.render;

import java.util.List;
import net.minecraft.class_1799;
import net.minecraft.class_563;
import net.minecraft.class_630;
import org.joml.Matrix4f;
import org.zenith.base.figura.avatar.Avatar;

public final class FiguraRenderFrames {
   private FiguraRenderFrames() {
   }

   public record Arm(List<Avatar> avatars, class_630 arm) {
   }

   public static final class Elytra {
      public final List<Avatar> avatars;
      public final class_563 model;
      public boolean transformed;
      public boolean restored;

      public Elytra(List<Avatar> avatars, class_563 model) {
         this.avatars = avatars;
         this.model = model;
      }
   }

   public record Head(List<Avatar> avatars, class_1799 stack) {
   }

   public static final class Living {
      public final List<Avatar> avatars;
      public final List<Avatar> weapons;
      public final Matrix4f initialPose;
      public boolean processed;
      public boolean vanillaTransformed;

      public Living(List<Avatar> avatars, List<Avatar> weapons, Matrix4f initialPose) {
         this.avatars = avatars;
         this.weapons = weapons;
         this.initialPose = initialPose;
      }
   }
}
