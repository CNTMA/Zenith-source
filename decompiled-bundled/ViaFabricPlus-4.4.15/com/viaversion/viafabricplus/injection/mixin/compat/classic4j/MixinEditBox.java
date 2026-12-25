package com.viaversion.viafabricplus.injection.mixin.compat.classic4j;

import com.viaversion.viafabricplus.injection.access.base.IEditBox;
import net.minecraft.class_11905;
import net.minecraft.class_342;
import net.minecraft.class_3544;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Unique;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Redirect;

@Mixin(class_342.class)
public abstract class MixinEditBox implements IEditBox {
   @Unique
   private boolean viaFabricPlus$forbiddenCharactersUnlocked = false;

   @Redirect(method = "method_25400", at = @At(value = "INVOKE", target = "Lnet/minecraft/class_11905;method_74227()Z"))
   private boolean allowForbiddenCharacters(class_11905 instance) {
      return this.viaFabricPlus$forbiddenCharactersUnlocked || instance.method_74227();
   }

   @Redirect(method = "method_1867", at = @At(value = "INVOKE", target = "Lnet/minecraft/class_3544;method_57180(Ljava/lang/String;)Ljava/lang/String;"))
   private String allowForbiddenCharacters(String string) {
      return this.viaFabricPlus$forbiddenCharactersUnlocked ? string : class_3544.method_57180(string);
   }

   @Override
   public void viaFabricPlus$unlockForbiddenCharacters() {
      this.viaFabricPlus$forbiddenCharactersUnlocked = true;
   }
}
