package com.viaversion.viafabricplus.injection.mixin.base.ui;

import com.viaversion.viafabricplus.protocoltranslator.ProtocolTranslator;
import com.viaversion.viafabricplus.settings.impl.GeneralSettings;
import com.viaversion.viafabricplus.util.ChatUtil;
import com.viaversion.viaversion.api.connection.UserConnection;
import net.minecraft.class_2561;
import net.minecraft.class_332;
import net.minecraft.class_3928;
import net.minecraft.class_437;
import net.raphimc.vialegacy.protocol.classic.c0_28_30toa1_0_15.storage.ClassicProgressStorage;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(class_3928.class)
public abstract class MixinLevelLoadingScreen extends class_437 {
   public MixinLevelLoadingScreen(class_2561 title) {
      super(title);
   }

   @Inject(method = "method_25394", at = @At("RETURN"))
   private void renderClassicProgress(class_332 context, int mouseX, int mouseY, float delta, CallbackInfo ci) {
      if ((Boolean)GeneralSettings.INSTANCE.showClassicLoadingProgressInConnectScreen.getValue()) {
         UserConnection connection = ProtocolTranslator.getPlayNetworkUserConnection();
         if (connection == null) {
            return;
         }

         ClassicProgressStorage classicProgressStorage = (ClassicProgressStorage)connection.get(ClassicProgressStorage.class);
         if (classicProgressStorage == null) {
            return;
         }

         context.method_27534(
            this.field_22787.field_1772, ChatUtil.prefixText(classicProgressStorage.getStatus()), this.field_22789 / 2, this.field_22790 / 2 - 30, -1
         );
      }
   }
}
