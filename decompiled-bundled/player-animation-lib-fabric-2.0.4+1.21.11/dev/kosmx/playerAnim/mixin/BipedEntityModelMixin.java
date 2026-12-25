package dev.kosmx.playerAnim.mixin;

import dev.kosmx.playerAnim.core.impl.AnimationProcessor;
import dev.kosmx.playerAnim.impl.IMutableModel;
import dev.kosmx.playerAnim.impl.IUpperPartHelper;
import dev.kosmx.playerAnim.impl.animation.AnimationApplier;
import java.util.function.Function;
import net.minecraft.class_10034;
import net.minecraft.class_1921;
import net.minecraft.class_2960;
import net.minecraft.class_572;
import net.minecraft.class_583;
import net.minecraft.class_630;
import org.jetbrains.annotations.NotNull;
import org.spongepowered.asm.mixin.Final;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.Unique;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(class_572.class)
public abstract class BipedEntityModelMixin<T extends class_10034> extends class_583<T> implements IMutableModel {
   @Final
   @Shadow
   public class_630 field_3401;
   @Final
   @Shadow
   public class_630 field_27433;
   @Unique
   @NotNull
   private AnimationProcessor playerAnimator$animation = new AnimationApplier(null);
   @Final
   @Shadow
   public class_630 field_3391;
   @Shadow
   @Final
   public class_630 field_3398;
   @Shadow
   @Final
   public class_630 field_3394;

   private BipedEntityModelMixin(Void v, class_630 modelPart) {
      super(modelPart);
   }

   @Inject(method = "<init>(Lnet/minecraft/class_630;Ljava/util/function/Function;)V", at = @At("RETURN"))
   private void initBend(class_630 modelPart, Function<class_2960, class_1921> function, CallbackInfo ci) {
      ((IUpperPartHelper)this.field_3401).playerAnimator$setUpperPart(true);
      ((IUpperPartHelper)this.field_27433).playerAnimator$setUpperPart(true);
      ((IUpperPartHelper)this.field_3398).playerAnimator$setUpperPart(true);
      ((IUpperPartHelper)this.field_3394).playerAnimator$setUpperPart(true);
   }

   @Override
   public void playerAnimator$setAnimation(@NotNull AnimationProcessor emoteSupplier) {
      this.playerAnimator$animation = emoteSupplier;
   }

   @NotNull
   @Override
   public AnimationProcessor playerAnimator$getAnimation() {
      return this.playerAnimator$animation;
   }
}
