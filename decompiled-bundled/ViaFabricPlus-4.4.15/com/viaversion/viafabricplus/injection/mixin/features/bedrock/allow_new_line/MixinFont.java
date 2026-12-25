package com.viaversion.viafabricplus.injection.mixin.features.bedrock.allow_new_line;

import com.viaversion.viafabricplus.protocoltranslator.ProtocolTranslator;
import java.util.List;
import net.minecraft.class_2561;
import net.minecraft.class_310;
import net.minecraft.class_327;
import net.minecraft.class_3532;
import net.minecraft.class_4597;
import net.minecraft.class_5348;
import net.minecraft.class_5481;
import net.minecraft.class_327.class_6415;
import net.raphimc.viabedrock.api.BedrockProtocolVersion;
import org.joml.Matrix4f;
import org.spongepowered.asm.mixin.Final;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Mixin(class_327.class)
public abstract class MixinFont {
   @Shadow
   @Final
   public int field_2000;

   @Shadow
   public abstract List<class_5481> method_1728(class_5348 var1, int var2);

   @Shadow
   public abstract String method_1721(String var1);

   @Shadow
   public abstract int method_30880(class_5481 var1);

   @Shadow
   public abstract boolean method_1726();

   @Shadow
   public abstract void method_22942(
      class_5481 var1, float var2, float var3, int var4, boolean var5, Matrix4f var6, class_4597 var7, class_6415 var8, int var9, int var10
   );

   @Inject(
      method = "method_27521(Ljava/lang/String;FFIZLorg/joml/Matrix4f;Lnet/minecraft/class_4597;Lnet/minecraft/class_327$class_6415;II)V",
      at = @At("HEAD"),
      cancellable = true
   )
   private void allowNewLines_String(
      String string,
      float x,
      float y,
      int color,
      boolean shadow,
      Matrix4f matrix,
      class_4597 vertexConsumers,
      class_6415 layerType,
      int backgroundColor,
      int light,
      CallbackInfo ci
   ) {
      if (ProtocolTranslator.getTargetVersion().equals(BedrockProtocolVersion.bedrockLatest)) {
         List<class_5481> lines = this.method_1728(class_5348.method_29430(this.method_1726() ? this.method_1721(string) : string), Integer.MAX_VALUE);
         if (!lines.isEmpty()) {
            ci.cancel();
            int i = 0;

            for (int size = lines.size(); i < size; i++) {
               this.method_22942(
                  lines.get(i),
                  x,
                  y - size * (this.field_2000 + 2) + i * (this.field_2000 + 2),
                  color,
                  shadow,
                  new Matrix4f(matrix),
                  vertexConsumers,
                  layerType,
                  backgroundColor,
                  light
               );
            }
         }
      }
   }

   @Inject(
      method = "method_27522(Lnet/minecraft/class_2561;FFIZLorg/joml/Matrix4f;Lnet/minecraft/class_4597;Lnet/minecraft/class_327$class_6415;II)V",
      at = @At("HEAD"),
      cancellable = true
   )
   private void allowNewLines_Text(
      class_2561 text,
      float x,
      float y,
      int color,
      boolean shadow,
      Matrix4f matrix,
      class_4597 vertexConsumers,
      class_6415 layerType,
      int backgroundColor,
      int light,
      CallbackInfo ci
   ) {
      if (ProtocolTranslator.getTargetVersion().equals(BedrockProtocolVersion.bedrockLatest)) {
         List<class_5481> lines = this.method_1728(text, Integer.MAX_VALUE);
         if (!lines.isEmpty()) {
            ci.cancel();
            int i = 0;

            for (int size = lines.size(); i < size; i++) {
               this.method_22942(
                  lines.get(i),
                  x,
                  y - lines.size() * (this.field_2000 + 2) + i * (this.field_2000 + 2),
                  color,
                  shadow,
                  new Matrix4f(matrix),
                  vertexConsumers,
                  layerType,
                  backgroundColor,
                  light
               );
            }
         }
      }
   }

   @Inject(method = "method_27525(Lnet/minecraft/class_5348;)I", at = @At("HEAD"), cancellable = true)
   private void allowNewLines_getWidth(class_5348 text, CallbackInfoReturnable<Integer> cir) {
      if (class_310.method_1551().field_1687 != null && ProtocolTranslator.getTargetVersion().equals(BedrockProtocolVersion.bedrockLatest)) {
         int i = 0;

         for (class_5481 wrapLine : this.method_1728(text, Integer.MAX_VALUE)) {
            if (this.method_30880(wrapLine) >= i) {
               i = this.method_30880(wrapLine);
            }
         }

         cir.setReturnValue(class_3532.method_15386(i));
      }
   }
}
