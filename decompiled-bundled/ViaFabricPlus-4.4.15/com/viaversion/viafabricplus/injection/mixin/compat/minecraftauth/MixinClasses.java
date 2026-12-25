package com.viaversion.viafabricplus.injection.mixin.compat.minecraftauth;

import io.jsonwebtoken.lang.Classes;
import io.jsonwebtoken.lang.UnknownClassException;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Overwrite;

@Mixin(value = Classes.class, remap = false)
public abstract class MixinClasses {
   @Overwrite
   public static <T> Class<T> forName(String fqcn) throws UnknownClassException, ClassNotFoundException {
      return (Class<T>)Class.forName(fqcn);
   }
}
