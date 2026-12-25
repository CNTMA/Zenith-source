package com.viaversion.viafabricplus.injection.mixin.compat.classic4j;

import de.florianreuth.classic4j.model.classicube.CCAuthenticationResponse;
import de.florianreuth.classic4j.model.classicube.CCError;
import net.minecraft.class_2561;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Redirect;

@Mixin(value = CCAuthenticationResponse.class, remap = false)
public abstract class MixinCCAuthenticationResponse {
   @Redirect(
      method = "getErrorDisplay",
      at = @At(value = "FIELD", target = "Lde/florianreuth/classic4j/model/classicube/CCError;description:Ljava/lang/String;")
   )
   private String mapTranslations(CCError instance) {
      return switch (instance) {
         case TOKEN -> class_2561.method_43471("classic4j_library.viafabricplus.error.token").getString();
         case USERNAME -> class_2561.method_43471("classic4j_library.viafabricplus.error.username").getString();
         case PASSWORD -> class_2561.method_43471("classic4j_library.viafabricplus.error.password").getString();
         case VERIFICATION -> class_2561.method_43471("classic4j_library.viafabricplus.error.verification").getString();
         case LOGIN_CODE -> class_2561.method_43471("classic4j_library.viafabricplus.error.logincode").getString();
         default -> throw new MatchException(null, null);
      };
   }
}
