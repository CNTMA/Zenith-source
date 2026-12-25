package org.zenith.base.figura.model;

import java.util.function.Function;
import net.minecraft.class_572;
import net.minecraft.class_583;
import net.minecraft.class_591;
import net.minecraft.class_630;
import org.zenith.base.figura.ducks.PlayerModelCapeAccessor;
import org.zenith.base.figura.mixin.render.layers.elytra.ElytraModelAccessor;

public enum VanillaModelProvider {
   HEAD(model -> {
      class_630 var10000;
      if (model instanceof class_572<?> m) {
         var10000 = m.field_3398;
      } else {
         var10000 = null;
      }

      return var10000;
   }),
   BODY(model -> {
      class_630 var10000;
      if (model instanceof class_572<?> m) {
         var10000 = m.field_3391;
      } else {
         var10000 = null;
      }

      return var10000;
   }),
   LEFT_ARM(model -> {
      class_630 var10000;
      if (model instanceof class_572<?> m) {
         var10000 = m.field_27433;
      } else {
         var10000 = null;
      }

      return var10000;
   }),
   RIGHT_ARM(model -> {
      class_630 var10000;
      if (model instanceof class_572<?> m) {
         var10000 = m.field_3401;
      } else {
         var10000 = null;
      }

      return var10000;
   }),
   LEFT_LEG(model -> {
      class_630 var10000;
      if (model instanceof class_572<?> m) {
         var10000 = m.field_3397;
      } else {
         var10000 = null;
      }

      return var10000;
   }),
   RIGHT_LEG(model -> {
      class_630 var10000;
      if (model instanceof class_572<?> m) {
         var10000 = m.field_3392;
      } else {
         var10000 = null;
      }

      return var10000;
   }),
   HAT(model -> {
      class_630 var10000;
      if (model instanceof class_572<?> m) {
         var10000 = m.field_3394;
      } else {
         var10000 = null;
      }

      return var10000;
   }),
   JACKET(model -> {
      class_630 var10000;
      if (model instanceof class_591 m) {
         var10000 = m.field_3483;
      } else {
         var10000 = null;
      }

      return var10000;
   }),
   LEFT_SLEEVE(model -> {
      class_630 var10000;
      if (model instanceof class_591 m) {
         var10000 = m.field_3484;
      } else {
         var10000 = null;
      }

      return var10000;
   }),
   RIGHT_SLEEVE(model -> {
      class_630 var10000;
      if (model instanceof class_591 m) {
         var10000 = m.field_3486;
      } else {
         var10000 = null;
      }

      return var10000;
   }),
   LEFT_PANTS(model -> {
      class_630 var10000;
      if (model instanceof class_591 m) {
         var10000 = m.field_3482;
      } else {
         var10000 = null;
      }

      return var10000;
   }),
   RIGHT_PANTS(model -> {
      class_630 var10000;
      if (model instanceof class_591 m) {
         var10000 = m.field_3479;
      } else {
         var10000 = null;
      }

      return var10000;
   }),
   CAPE(model -> {
      class_630 var10000;
      if (model instanceof PlayerModelCapeAccessor m) {
         var10000 = m.figura$getCloak();
      } else {
         var10000 = null;
      }

      return var10000;
   }),
   FAKE_CAPE(model -> {
      class_630 var10000;
      if (model instanceof PlayerModelCapeAccessor m) {
         var10000 = m.figura$getFakeCloak();
      } else {
         var10000 = null;
      }

      return var10000;
   }),
   LEFT_ELYTRON(model -> {
      class_630 var10000;
      if (model instanceof ElytraModelAccessor m) {
         var10000 = m.getLeftWing();
      } else {
         var10000 = null;
      }

      return var10000;
   }),
   RIGHT_ELYTRON(model -> {
      class_630 var10000;
      if (model instanceof ElytraModelAccessor m) {
         var10000 = m.getRightWing();
      } else {
         var10000 = null;
      }

      return var10000;
   });

   public final Function<class_583<?>, class_630> func;

   VanillaModelProvider(Function<class_583<?>, class_630> func) {
      this.func = func;
   }
}
