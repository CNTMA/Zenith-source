package org.zenith.base.figura.mixin.render;

import java.util.List;
import java.util.Map;
import net.minecraft.class_10055;
import net.minecraft.class_572;
import net.minecraft.class_630;
import net.minecraft.class_9950;
import org.spongepowered.asm.mixin.Final;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.Unique;
import org.zenith.base.figura.ducks.PlayerModelCapeAccessor;

@Mixin(class_9950.class)
public abstract class PlayerCapeModelMixin<T extends class_10055> extends class_572<T> implements PlayerModelCapeAccessor {
   @Shadow
   @Final
   private class_630 field_52927;
   @Unique
   private final class_630 figura$fakeCloak = new class_630(List.of(), Map.of());

   protected PlayerCapeModelMixin(class_630 root) {
      super(root);
   }

   @Override
   public class_630 figura$getCloak() {
      return this.field_52927;
   }

   @Override
   public class_630 figura$getFakeCloak() {
      return this.figura$fakeCloak;
   }
}
