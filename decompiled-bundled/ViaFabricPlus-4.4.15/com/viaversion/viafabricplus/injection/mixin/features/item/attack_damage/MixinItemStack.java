package com.viaversion.viafabricplus.injection.mixin.features.item.attack_damage;

import com.viaversion.viafabricplus.injection.access.item.attack_damage.IDisplayDefault;
import java.util.function.Consumer;
import net.minecraft.class_10712;
import net.minecraft.class_1657;
import net.minecraft.class_1799;
import net.minecraft.class_1890;
import net.minecraft.class_2561;
import net.minecraft.class_9285.class_11193;
import org.jetbrains.annotations.Nullable;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(class_1799.class)
public abstract class MixinItemStack {
   @Inject(method = "method_57363", at = @At("HEAD"))
   private void captureItemEnchantments(Consumer<class_2561> textConsumer, class_10712 displayComponent, @Nullable class_1657 player, CallbackInfo ci) {
      class_1799 itemStack = (class_1799)this;
      IDisplayDefault mixinDefault = (IDisplayDefault)class_11193.method_70729();
      mixinDefault.viaFabricPlus$setItemEnchantments(class_1890.method_57532(itemStack));
   }
}
