package com.viaversion.viafabricplus.injection.mixin.features.april_fools_8bit_sound;

import com.viaversion.viaaprilfools.api.AprilFoolsProtocolVersion;
import com.viaversion.viafabricplus.protocoltranslator.ProtocolTranslator;
import java.nio.ByteBuffer;
import javax.sound.sampled.AudioFormat;
import net.minecraft.class_4231;
import org.spongepowered.asm.mixin.Final;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.Unique;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(class_4231.class)
public abstract class MixinSoundBuffer {
   @Shadow
   @Final
   private AudioFormat field_18917;

   @Inject(method = "<init>", at = @At("RETURN"))
   private void modifyBuffer(ByteBuffer sample, AudioFormat format, CallbackInfo ci) {
      if (ProtocolTranslator.getTargetVersion().equals(AprilFoolsProtocolVersion.s3d_shareware)) {
         this.viaFabricPlus$apply8BitSound(sample);
      }
   }

   @Unique
   private void viaFabricPlus$apply8BitSound(ByteBuffer byteBuffer) {
      if (byteBuffer != null) {
         if (this.field_18917.getChannels() == 1) {
            this.viaFabricPlus$apply8BitMono(byteBuffer);
         } else {
            this.viaFabricPlus$apply8BitStereo(byteBuffer);
         }
      }
   }

   @Unique
   private void viaFabricPlus$apply8BitMono(ByteBuffer byteBuffer) {
      short short2 = 0;
      int integer3 = 0;

      while (byteBuffer.hasRemaining()) {
         if (integer3 == 0) {
            byteBuffer.mark();
            short2 = (short)(byteBuffer.getShort() & -4);
            byteBuffer.reset();
            integer3 = 15;
         } else {
            integer3--;
         }

         byteBuffer.putShort(short2);
      }

      byteBuffer.flip();
   }

   @Unique
   private void viaFabricPlus$apply8BitStereo(ByteBuffer byteBuffer) {
      short short2 = 0;
      short short3 = 0;
      int integer4 = 0;

      while (byteBuffer.hasRemaining()) {
         if (integer4 == 0) {
            byteBuffer.mark();
            short2 = (short)(byteBuffer.getShort() & -4);
            short3 = (short)(byteBuffer.getShort() & -4);
            byteBuffer.reset();
            integer4 = 15;
         } else {
            integer4--;
         }

         byteBuffer.putShort(short2);
         byteBuffer.putShort(short3);
      }

      byteBuffer.flip();
   }
}
