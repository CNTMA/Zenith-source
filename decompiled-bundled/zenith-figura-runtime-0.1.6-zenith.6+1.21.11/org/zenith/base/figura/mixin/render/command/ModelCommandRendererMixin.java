package org.zenith.base.figura.mixin.render.command;

import net.minecraft.class_11683;
import net.minecraft.class_1921;
import net.minecraft.class_4588;
import net.minecraft.class_4618;
import net.minecraft.class_11661.class_11670;
import net.minecraft.class_4597.class_4598;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.At.Shift;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
import org.zenith.base.figura.render.FiguraModelEdits;

@Mixin(class_11683.class)
public abstract class ModelCommandRendererMixin {
   private static final String RENDER_COMMAND = "render(Lnet/minecraft/client/render/command/OrderedRenderCommandQueueImpl$ModelCommand;Lnet/minecraft/client/render/RenderLayer;Lnet/minecraft/client/render/VertexConsumer;Lnet/minecraft/client/render/OutlineVertexConsumerProvider;Lnet/minecraft/client/render/VertexConsumerProvider$Immediate;)V";

   @Inject(
      method = "method_73000(Lnet/minecraft/class_11661$class_11670;Lnet/minecraft/class_1921;Lnet/minecraft/class_4588;Lnet/minecraft/class_4618;Lnet/minecraft/class_4597$class_4598;)V",
      at = @At(value = "INVOKE", target = "Lnet/minecraft/class_3879;method_2819(Ljava/lang/Object;)V", shift = Shift.AFTER)
   )
   private void figura$applyEdit(class_11670<?> command, class_1921 layer, class_4588 consumer, class_4618 outline, class_4598 crumbling, CallbackInfo ci) {
      FiguraModelEdits.Edit edit = FiguraModelEdits.get(command);
      if (edit != null) {
         edit.apply();
      }
   }

   @Inject(
      method = "method_73000(Lnet/minecraft/class_11661$class_11670;Lnet/minecraft/class_1921;Lnet/minecraft/class_4588;Lnet/minecraft/class_4618;Lnet/minecraft/class_4597$class_4598;)V",
      at = @At("RETURN")
   )
   private void figura$restoreEdit(class_11670<?> command, class_1921 layer, class_4588 consumer, class_4618 outline, class_4598 crumbling, CallbackInfo ci) {
      FiguraModelEdits.Edit edit = FiguraModelEdits.get(command);
      if (edit != null) {
         edit.restore();
      }
   }
}
