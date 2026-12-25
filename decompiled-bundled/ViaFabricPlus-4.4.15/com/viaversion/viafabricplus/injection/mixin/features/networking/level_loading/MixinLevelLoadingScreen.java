package com.viaversion.viafabricplus.injection.mixin.features.networking.level_loading;

import com.viaversion.viafabricplus.injection.access.networking.downloading_terrain.ILevelLoadingScreen;
import com.viaversion.viafabricplus.protocoltranslator.ProtocolTranslator;
import com.viaversion.viaversion.api.protocol.version.ProtocolVersion;
import net.minecraft.class_156;
import net.minecraft.class_2338;
import net.minecraft.class_2561;
import net.minecraft.class_2827;
import net.minecraft.class_310;
import net.minecraft.class_3928;
import net.minecraft.class_437;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Unique;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(class_3928.class)
public abstract class MixinLevelLoadingScreen extends class_437 implements ILevelLoadingScreen {
   @Unique
   private long viaFabricPlus$loadStartTime;
   @Unique
   private int viaFabricPlus$tickCounter;
   @Unique
   private boolean viaFabricPlus$ready;
   @Unique
   private boolean viaFabricPlus$closeOnNextTick = false;

   public MixinLevelLoadingScreen(class_2561 title) {
      super(title);
      this.viaFabricPlus$loadStartTime = class_156.method_658();
   }

   @Inject(method = "method_25393", at = @At("HEAD"), cancellable = true)
   private void modifyCloseCondition(CallbackInfo ci) {
      if (class_310.method_1551() == null || !class_310.method_1551().method_1542()) {
         if (ProtocolTranslator.getTargetVersion().olderThanOrEqualTo(ProtocolVersion.v1_20_2)) {
            ci.cancel();
            if (ProtocolTranslator.getTargetVersion().olderThanOrEqualTo(ProtocolVersion.v1_18)) {
               if (this.viaFabricPlus$ready) {
                  this.method_25419();
               }

               if (ProtocolTranslator.getTargetVersion().olderThanOrEqualTo(ProtocolVersion.v1_12_1)) {
                  this.viaFabricPlus$tickCounter++;
                  if (this.viaFabricPlus$tickCounter % 20 == 0) {
                     this.field_22787.method_1562().method_52787(new class_2827(0L));
                  }
               }
            } else if (System.currentTimeMillis() > this.viaFabricPlus$loadStartTime + 30000L) {
               this.method_25419();
            } else if (this.viaFabricPlus$closeOnNextTick) {
               if (this.field_22787.field_1724 == null) {
                  return;
               }

               class_2338 blockPos = this.field_22787.field_1724.method_24515();
               boolean isOutOfHeightLimit = this.field_22787.field_1687 != null && this.field_22787.field_1687.method_31601(blockPos.method_10264());
               if (isOutOfHeightLimit
                  || this.field_22787.field_1769.method_40050(blockPos)
                  || this.field_22787.field_1724.method_7325()
                  || !this.field_22787.field_1724.method_5805()) {
                  this.method_25419();
               }
            } else if (ProtocolTranslator.getTargetVersion().olderThanOrEqualTo(ProtocolVersion.v1_19_1)) {
               this.viaFabricPlus$closeOnNextTick = this.viaFabricPlus$ready || System.currentTimeMillis() > this.viaFabricPlus$loadStartTime + 2000L;
            } else {
               this.viaFabricPlus$closeOnNextTick = this.viaFabricPlus$ready;
            }
         }
      }
   }

   @Override
   public void viaFabricPlus$setReady() {
      this.viaFabricPlus$ready = true;
   }
}
