package org.zenith.utility.mixin.world;

import net.minecraft.text.TextVisitFactory;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Unique;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.ModifyArg;
import org.zenith.IIl1111llIIIl1lII1lIlI;

@Mixin(TextVisitFactory.class)
public class MixinTextVisitFactory {
   @ModifyArg(
      at = @At(
         value = "INVOKE",
         target = "Lnet/minecraft/text/TextVisitFactory;visitFormatted(Ljava/lang/String;ILnet/minecraft/text/Style;Lnet/minecraft/text/Style;Lnet/minecraft/text/CharacterVisitor;)Z",
         ordinal = 0
      ),
      method = "visitFormatted(Ljava/lang/String;ILnet/minecraft/text/Style;Lnet/minecraft/text/CharacterVisitor;)Z",
      index = 0
   )
   private static String adjustText(String var0) {
      return protect(var0);
   }

   @Unique
   private static String protect(String var0) {
      return var0 != null && IIl1111llIIIl1lII1lIlI.II1111IIIIl1IlIll111l1.active()
         ? IIl1111llIIIl1lII1lIlI.II1111IIIIl1IlIll111l1.l1I1IlllIlI(new IIl1111llIIIl1lII1lIlI.l1lll11l1l(var0)).text
         : var0;
   }
}
