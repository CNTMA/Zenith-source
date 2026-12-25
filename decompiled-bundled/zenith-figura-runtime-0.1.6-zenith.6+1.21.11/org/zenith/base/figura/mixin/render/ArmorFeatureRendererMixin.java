package org.zenith.base.figura.mixin.render;

import com.llamalad7.mixinextras.injector.wrapoperation.Operation;
import com.llamalad7.mixinextras.injector.wrapoperation.WrapOperation;
import com.llamalad7.mixinextras.sugar.Local;
import java.util.ArrayDeque;
import java.util.Deque;
import java.util.List;
import net.minecraft.class_10034;
import net.minecraft.class_10197;
import net.minecraft.class_10394;
import net.minecraft.class_11659;
import net.minecraft.class_1304;
import net.minecraft.class_1799;
import net.minecraft.class_3879;
import net.minecraft.class_4587;
import net.minecraft.class_5321;
import net.minecraft.class_572;
import net.minecraft.class_630;
import net.minecraft.class_7833;
import net.minecraft.class_970;
import net.minecraft.class_10186.class_10190;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Unique;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
import org.zenith.base.figura.avatar.Avatar;
import org.zenith.base.figura.avatar.AvatarManager;
import org.zenith.base.figura.ducks.FiguraEntityRenderStateExtension;
import org.zenith.base.figura.lua.api.vanilla_model.VanillaGroupPart;
import org.zenith.base.figura.lua.api.vanilla_model.VanillaPart;
import org.zenith.base.figura.model.ParentType;
import org.zenith.base.figura.render.FiguraModelEdits;

@Mixin(class_970.class)
public abstract class ArmorFeatureRendererMixin {
   @Unique
   private static final String RENDER = "render(Lnet/minecraft/client/util/math/MatrixStack;Lnet/minecraft/client/render/command/OrderedRenderCommandQueue;ILnet/minecraft/client/render/entity/state/BipedEntityRenderState;FF)V";
   @Unique
   private final Deque<List<Avatar>> figura$armorFrames = new ArrayDeque<>();

   @Inject(method = "method_17157(Lnet/minecraft/class_4587;Lnet/minecraft/class_11659;ILnet/minecraft/class_10034;FF)V", at = @At("HEAD"))
   private void figura$beginArmor(class_4587 matrices, class_11659 queue, int light, class_10034 state, float limbAngle, float limbDistance, CallbackInfo ci) {
      FiguraEntityRenderStateExtension extension = (FiguraEntityRenderStateExtension)state;
      this.figura$armorFrames.push(List.copyOf(AvatarManager.getAvatars(extension.figura$getEntityUuid())));
   }

   @Inject(method = "method_17157(Lnet/minecraft/class_4587;Lnet/minecraft/class_11659;ILnet/minecraft/class_10034;FF)V", at = @At("RETURN"))
   private void figura$endArmor(class_4587 matrices, class_11659 queue, int light, class_10034 state, float limbAngle, float limbDistance, CallbackInfo ci) {
      this.figura$armorFrames.poll();
   }

   @WrapOperation(
      method = "method_4169(Lnet/minecraft/class_4587;Lnet/minecraft/class_11659;Lnet/minecraft/class_1799;Lnet/minecraft/class_1304;ILnet/minecraft/class_10034;)V",
      at = @At(
         value = "INVOKE",
         target = "Lnet/minecraft/class_10197;method_64077(Lnet/minecraft/class_10186$class_10190;Lnet/minecraft/class_5321;Lnet/minecraft/class_3879;Ljava/lang/Object;Lnet/minecraft/class_1799;Lnet/minecraft/class_4587;Lnet/minecraft/class_11659;II)V"
      )
   )
   private void figura$renderArmor(
      class_10197 renderer,
      class_10190 layer,
      class_5321<class_10394> asset,
      class_3879<?> model,
      Object state,
      class_1799 stack,
      class_4587 matrices,
      class_11659 queue,
      int light,
      int outline,
      Operation<Void> original,
      @Local(argsOnly = true) class_1304 slot
   ) {
      List<Avatar> avatars = this.figura$armorFrames.peek();
      if (avatars != null && !avatars.isEmpty() && model instanceof class_572<?> armorModel) {
         for (Avatar avatar : avatars) {
            if (avatar.luaRuntime != null && !figura$getArmorPart(avatar, slot).checkVisible()) {
               return;
            }
         }

         boolean rendered = false;

         for (ParentType pivot : figura$getArmorPivots(slot)) {
            if (figura$isPivotVisible(avatars, pivot)) {
               for (Avatar avatar : avatars) {
                  rendered |= avatar.pivotPartRender(
                     pivot,
                     pivotStack -> {
                        pivotStack.method_22903();
                        figura$prepareArmorRender(pivotStack);
                        figura$translateToPivot(pivotStack, pivot);
                        FiguraModelEdits.submitWith(
                           figura$pivotEdit(armorModel, pivot),
                           () -> original.call(new Object[]{renderer, layer, asset, model, state, stack, pivotStack, queue, light, outline})
                        );
                        pivotStack.method_22909();
                     }
                  );
               }
            }
         }

         if (!rendered) {
            FiguraModelEdits.submitWith(
               FiguraModelEdits.vanillaParts(avatars, avatarx -> figura$getArmorPart(avatarx, slot), armorModel),
               () -> original.call(new Object[]{renderer, layer, asset, model, state, stack, matrices, queue, light, outline})
            );
         }
      } else {
         original.call(new Object[]{renderer, layer, asset, model, state, stack, matrices, queue, light, outline});
      }
   }

   @Unique
   private static FiguraModelEdits.Edit figura$pivotEdit(class_572<?> model, ParentType pivot) {
      return new FiguraModelEdits.Edit() {
         @Override
         public void apply() {
            ArmorFeatureRendererMixin.figura$resetArmorModel(model);
            model.method_2805(false);
            switch (pivot) {
               case HelmetPivot:
                  ArmorFeatureRendererMixin.figura$showPart(model.field_3398);
                  ArmorFeatureRendererMixin.figura$showPart(model.field_3394);
                  break;
               case ChestplatePivot:
               case LeggingsPivot:
                  ArmorFeatureRendererMixin.figura$showPart(model.field_3391);
                  break;
               case LeftShoulderPivot:
                  ArmorFeatureRendererMixin.figura$showPart(model.field_27433);
                  break;
               case RightShoulderPivot:
                  ArmorFeatureRendererMixin.figura$showPart(model.field_3401);
                  break;
               case LeftLeggingPivot:
               case LeftBootPivot:
                  ArmorFeatureRendererMixin.figura$showPart(model.field_3397);
                  break;
               case RightLeggingPivot:
               case RightBootPivot:
                  ArmorFeatureRendererMixin.figura$showPart(model.field_3392);
            }
         }

         @Override
         public void restore() {
            model.method_2805(true);
         }
      };
   }

   @Unique
   private static void figura$translateToPivot(class_4587 matrices, ParentType pivot) {
      switch (pivot) {
         case LeggingsPivot:
            matrices.method_46416(0.0F, -0.75F, 0.0F);
            break;
         case LeftShoulderPivot:
            matrices.method_46416(-0.375F, 0.0F, 0.0F);
            break;
         case RightShoulderPivot:
            matrices.method_46416(0.375F, 0.0F, 0.0F);
            break;
         case LeftLeggingPivot:
            matrices.method_46416(-0.125F, -0.75F, 0.0F);
            break;
         case LeftBootPivot:
            matrices.method_46416(-0.125F, -1.5F, 0.0F);
            break;
         case RightLeggingPivot:
            matrices.method_46416(0.125F, -0.75F, 0.0F);
            break;
         case RightBootPivot:
            matrices.method_46416(0.125F, -1.5F, 0.0F);
      }
   }

   @Unique
   private static void figura$prepareArmorRender(class_4587 matrices) {
      matrices.method_22905(16.0F, 16.0F, 16.0F);
      matrices.method_22907(class_7833.field_40714.rotationDegrees(180.0F));
      matrices.method_22907(class_7833.field_40716.rotationDegrees(180.0F));
   }

   @Unique
   private static void figura$showPart(class_630 part) {
      part.field_3665 = true;
      part.field_3654 = 0.0F;
      part.field_3675 = 0.0F;
      part.field_3674 = 0.0F;
   }

   @Unique
   private static void figura$resetArmorModel(class_572<?> model) {
      model.field_3391.field_3654 = 0.0F;
      model.field_3392.field_3655 = 0.0F;
      model.field_3397.field_3655 = 0.0F;
      model.field_3392.field_3656 = 12.0F;
      model.field_3397.field_3656 = 12.0F;
      model.field_3398.field_3656 = 0.0F;
      model.field_3391.field_3656 = 0.0F;
      model.field_27433.field_3656 = 2.0F;
      model.field_3401.field_3656 = 2.0F;
      model.field_27433.field_3657 = 5.0F;
      model.field_3401.field_3657 = -5.0F;
      model.field_27433.field_3655 = 0.0F;
      model.field_3401.field_3655 = 0.0F;
   }

   @Unique
   private static ParentType[] figura$getArmorPivots(class_1304 slot) {
      return switch (slot) {
         case field_6169 -> new ParentType[]{ParentType.HelmetPivot};
         case field_6174 -> new ParentType[]{ParentType.LeftShoulderPivot, ParentType.ChestplatePivot, ParentType.RightShoulderPivot};
         case field_6172 -> new ParentType[]{ParentType.LeftLeggingPivot, ParentType.RightLeggingPivot, ParentType.LeggingsPivot};
         case field_6166 -> new ParentType[]{ParentType.LeftBootPivot, ParentType.RightBootPivot};
         default -> new ParentType[0];
      };
   }

   @Unique
   private static boolean figura$isPivotVisible(List<Avatar> avatars, ParentType pivot) {
      for (Avatar avatar : avatars) {
         if (avatar.luaRuntime != null) {
            VanillaPart part = figura$getPivotPart(avatar, pivot);
            if (part != null && !part.checkVisible()) {
               return false;
            }
         }
      }

      return true;
   }

   @Unique
   private static VanillaPart figura$getPivotPart(Avatar avatar, ParentType pivot) {
      return switch (pivot) {
         case HelmetPivot -> avatar.luaRuntime.vanilla_model.HELMET_HEAD;
         case ChestplatePivot -> avatar.luaRuntime.vanilla_model.CHESTPLATE_BODY;
         case LeggingsPivot -> avatar.luaRuntime.vanilla_model.LEGGINGS_BODY;
         case LeftShoulderPivot -> avatar.luaRuntime.vanilla_model.CHESTPLATE_LEFT_ARM;
         case RightShoulderPivot -> avatar.luaRuntime.vanilla_model.CHESTPLATE_RIGHT_ARM;
         case LeftLeggingPivot -> avatar.luaRuntime.vanilla_model.LEGGINGS_LEFT_LEG;
         case LeftBootPivot -> avatar.luaRuntime.vanilla_model.BOOTS_LEFT_LEG;
         case RightLeggingPivot -> avatar.luaRuntime.vanilla_model.LEGGINGS_RIGHT_LEG;
         case RightBootPivot -> avatar.luaRuntime.vanilla_model.BOOTS_RIGHT_LEG;
         default -> null;
      };
   }

   @Unique
   private static VanillaGroupPart figura$getArmorPart(Avatar avatar, class_1304 slot) {
      return switch (slot) {
         case field_6169 -> avatar.luaRuntime.vanilla_model.HELMET;
         case field_6174 -> avatar.luaRuntime.vanilla_model.CHESTPLATE;
         case field_6172 -> avatar.luaRuntime.vanilla_model.LEGGINGS;
         case field_6166 -> avatar.luaRuntime.vanilla_model.BOOTS;
         default -> throw new IllegalArgumentException("Unsupported armor slot: " + slot);
      };
   }
}
