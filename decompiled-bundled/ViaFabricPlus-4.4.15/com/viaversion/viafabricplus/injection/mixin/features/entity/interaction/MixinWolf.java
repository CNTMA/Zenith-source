package com.viaversion.viafabricplus.injection.mixin.features.entity.interaction;

import com.viaversion.viafabricplus.features.entity.metadata_handling.WolfHealthTracker1_14_4;
import com.viaversion.viafabricplus.protocoltranslator.ProtocolTranslator;
import com.viaversion.viaversion.api.protocol.version.ProtocolVersion;
import net.minecraft.class_1268;
import net.minecraft.class_1269;
import net.minecraft.class_1299;
import net.minecraft.class_1321;
import net.minecraft.class_1493;
import net.minecraft.class_1657;
import net.minecraft.class_1767;
import net.minecraft.class_1769;
import net.minecraft.class_1792;
import net.minecraft.class_1799;
import net.minecraft.class_1802;
import net.minecraft.class_1890;
import net.minecraft.class_1937;
import net.minecraft.class_3417;
import net.minecraft.class_4174;
import net.minecraft.class_5354;
import net.minecraft.class_9334;
import net.minecraft.class_9701;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Mixin(class_1493.class)
public abstract class MixinWolf extends class_1321 implements class_5354 {
   protected MixinWolf(class_1299<? extends class_1321> entityType, class_1937 world) {
      super(entityType, world);
   }

   @Shadow
   public abstract class_1767 method_6713();

   @Shadow
   protected abstract void method_6708(class_1767 var1);

   @Inject(method = "method_5992", at = @At("HEAD"), cancellable = true)
   private void fixWolfInteract(class_1657 player, class_1268 hand, CallbackInfoReturnable<class_1269> cir) {
      class_1799 itemStack = player.method_5998(hand);
      if (ProtocolTranslator.getTargetVersion().olderThanOrEqualTo(ProtocolVersion.v1_14_4)) {
         class_1792 item = itemStack.method_7909();
         if (this.method_6181()) {
            class_4174 foodComponent = (class_4174)itemStack.method_58694(class_9334.field_50075);
            if (foodComponent != null) {
               if (this.method_6481(itemStack) && WolfHealthTracker1_14_4.getWolfHealth(this) < 20.0F) {
                  if (!player.method_31549().field_7477) {
                     itemStack.method_7934(1);
                  }

                  this.method_6025(foodComponent.comp_2491());
                  cir.setReturnValue(class_1269.field_5812);
                  return;
               }
            } else if (item instanceof class_1769 dyeItem) {
               class_1767 dyeColor = dyeItem.method_7802();
               if (dyeColor != this.method_6713()) {
                  this.method_6708(dyeColor);
                  if (!player.method_31549().field_7477) {
                     itemStack.method_7934(1);
                  }

                  cir.setReturnValue(class_1269.field_5812);
                  return;
               }
            }
         } else if (item == class_1802.field_8606 && !this.method_29511()) {
            if (!player.method_31549().field_7477) {
               itemStack.method_7934(1);
            }

            cir.setReturnValue(class_1269.field_5812);
            return;
         }

         cir.setReturnValue(super.method_5992(player, hand));
      } else if (ProtocolTranslator.getTargetVersion().olderThanOrEqualTo(ProtocolVersion.v1_21_5)
         && this.method_6181()
         && itemStack.method_31574(class_1802.field_8868)
         && this.method_6171(player)
         && this.method_56677()
         && (!class_1890.method_60142(this.method_56676(), class_9701.field_51656) || player.method_68878())) {
         this.method_43077(class_3417.field_47722);
         cir.setReturnValue(class_1269.field_5812);
      }
   }
}
