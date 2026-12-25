package com.viaversion.viafabricplus.injection.mixin.features.font;

import com.viaversion.viafabricplus.features.font.BuiltinEmptyGlyph1_12_2;
import com.viaversion.viafabricplus.features.font.RenderableGlyphDiff;
import com.viaversion.viafabricplus.protocoltranslator.ProtocolTranslator;
import com.viaversion.viafabricplus.settings.impl.DebugSettings;
import com.viaversion.viaversion.api.protocol.version.ProtocolVersion;
import net.minecraft.class_11642;
import net.minecraft.class_11768;
import net.minecraft.class_310;
import net.minecraft.class_377;
import net.minecraft.class_5819;
import net.minecraft.class_377.class_11640;
import org.spongepowered.asm.mixin.Final;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.Unique;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Mixin(class_377.class)
public abstract class MixinFontSet {
   @Shadow
   @Final
   class_11642 field_61611;
   @Shadow
   @Final
   private class_11640 field_61613;
   @Unique
   private class_11768 viaFabricPlus$blankBakedGlyph1_12_2;
   @Unique
   private class_11640 viaFabricPlus$blankBakedGlyphPair1_12_2;
   @Unique
   private boolean viaFabricPlus$obfuscatedLookup;

   @Inject(
      method = "method_57038",
      at = @At(value = "INVOKE", target = "Lnet/minecraft/class_7191;method_73407(Lnet/minecraft/class_11642;)Lnet/minecraft/class_382;", ordinal = 0)
   )
   private void bakeBlankGlyph1_12_2(CallbackInfo ci) {
      this.viaFabricPlus$blankBakedGlyph1_12_2 = BuiltinEmptyGlyph1_12_2.INSTANCE.bake(this.field_61611);
      this.viaFabricPlus$blankBakedGlyphPair1_12_2 = new class_11640(
         () -> this.viaFabricPlus$blankBakedGlyph1_12_2, () -> this.viaFabricPlus$blankBakedGlyph1_12_2
      );
   }

   @Inject(method = "method_2014", at = @At("RETURN"), cancellable = true)
   private void filterBakedGlyph(int codePoint, CallbackInfoReturnable<class_11640> cir) {
      if (this.viaFabricPlus$shouldBeInvisible(codePoint)) {
         if (ProtocolTranslator.getTargetVersion().olderThanOrEqualTo(ProtocolVersion.v1_12_2)) {
            cir.setReturnValue(this.viaFabricPlus$blankBakedGlyphPair1_12_2);
         } else {
            cir.setReturnValue(this.field_61613);
         }
      }
   }

   @Inject(method = "method_40038", at = @At("RETURN"), cancellable = true)
   private void fixBlankGlyph1_12_2(int codePoint, CallbackInfoReturnable<class_11640> cir) {
      if (ProtocolTranslator.getTargetVersion().olderThanOrEqualTo(ProtocolVersion.v1_12_2)) {
         class_11640 glyphPair = (class_11640)cir.getReturnValue();
         cir.setReturnValue(glyphPair == this.field_61613 ? this.viaFabricPlus$blankBakedGlyphPair1_12_2 : glyphPair);
      }
   }

   @Inject(method = "method_2013", at = @At("HEAD"))
   private void pauseCharacterFiltering(class_5819 random, int width, CallbackInfoReturnable<class_11768> cir) {
      this.viaFabricPlus$obfuscatedLookup = true;
   }

   @Inject(method = "method_2014", at = @At("RETURN"))
   private void resumeCharacterFiltering(int codePoint, CallbackInfoReturnable<class_11768> cir) {
      this.viaFabricPlus$obfuscatedLookup = false;
   }

   @Unique
   private boolean viaFabricPlus$shouldBeInvisible(int codePoint) {
      return !this.viaFabricPlus$obfuscatedLookup && DebugSettings.INSTANCE.filterNonExistingGlyphs.getValue()
         ? (this.field_61611.field_61622.equals(class_310.field_1740) || this.field_61611.field_61622.equals(class_310.field_24211))
            && !RenderableGlyphDiff.isGlyphRenderable(codePoint)
         : false;
   }
}
