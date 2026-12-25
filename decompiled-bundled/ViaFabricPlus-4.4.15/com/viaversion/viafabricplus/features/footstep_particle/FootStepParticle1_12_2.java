package com.viaversion.viafabricplus.features.footstep_particle;

import com.viaversion.viafabricplus.protocoltranslator.ProtocolTranslator;
import com.viaversion.viaversion.api.protocol.version.ProtocolVersion;
import net.fabricmc.fabric.api.client.particle.v1.ParticleFactoryRegistry;
import net.fabricmc.fabric.api.particle.v1.FabricParticleTypes;
import net.minecraft.class_1058;
import net.minecraft.class_11944;
import net.minecraft.class_2378;
import net.minecraft.class_2400;
import net.minecraft.class_2960;
import net.minecraft.class_3940;
import net.minecraft.class_4002;
import net.minecraft.class_4184;
import net.minecraft.class_5819;
import net.minecraft.class_638;
import net.minecraft.class_703;
import net.minecraft.class_707;
import net.minecraft.class_7923;
import net.minecraft.class_3940.class_11941;
import org.joml.Quaternionf;

public final class FootStepParticle1_12_2 extends class_3940 {
   public static final class_2960 ID = class_2960.method_60655("viafabricplus", "footstep");
   public static int RAW_ID;

   private FootStepParticle1_12_2(class_638 clientWorld, double x, double y, double z, class_1058 sprite) {
      super(clientWorld, x, y, z, sprite);
      this.field_17867 = 0.125F;
      this.method_3077(200);
   }

   public static void init() {
      class_2400 footStepType = FabricParticleTypes.simple(true);
      class_2378.method_10230(class_7923.field_41180, ID, footStepType);
      ParticleFactoryRegistry.getInstance().register(footStepType, FootStepParticle1_12_2.Factory::new);
      RAW_ID = class_7923.field_41180.method_10206(footStepType);
   }

   protected class_11941 method_74255() {
      return class_11941.field_62641;
   }

   protected void method_60373(class_11944 submittable, class_4184 camera, Quaternionf rotation, float tickProgress) {
      float strength = (this.field_3866 + tickProgress) / this.field_3847;
      this.field_62636 = 2.0F - strength * strength * 2.0F;
      if (this.field_62636 > 1.0F) {
         this.field_62636 = 0.2F;
      } else {
         this.field_62636 *= 0.2F;
      }

      super.method_60373(submittable, camera, new Quaternionf().rotateX((float) (-Math.PI / 2)), tickProgress);
   }

   public static class Factory implements class_707<class_2400> {
      private final class_4002 spriteProvider;

      public Factory(class_4002 spriteProvider) {
         this.spriteProvider = spriteProvider;
      }

      public class_703 createParticle(
         class_2400 parameters, class_638 world, double x, double y, double z, double velocityX, double velocityY, double velocityZ, class_5819 random
      ) {
         if (ProtocolTranslator.getTargetVersion().newerThan(ProtocolVersion.v1_12_2)) {
            throw new UnsupportedOperationException("FootStepParticle is not supported on versions newer than 1.12.2");
         }

         class_1058 sprite = this.spriteProvider.method_18139(random);
         return new FootStepParticle1_12_2(world, x, y, z, sprite);
      }
   }
}
