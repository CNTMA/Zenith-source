package com.viaversion.viafabricplus.injection.mixin.features.skin_loading;

import com.mojang.authlib.GameProfile;
import com.mojang.authlib.yggdrasil.ProfileResult;
import com.viaversion.viafabricplus.protocoltranslator.ProtocolTranslator;
import com.viaversion.viaversion.api.protocol.version.ProtocolVersion;
import java.util.Optional;
import java.util.concurrent.CompletableFuture;
import net.minecraft.class_1071;
import net.minecraft.class_156;
import net.minecraft.class_310;
import net.minecraft.class_8685;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Redirect;

@Mixin(class_1071.class)
public abstract class MixinSkinManager {
   @Redirect(
      method = "method_73544",
      at = @At(value = "INVOKE", target = "Lnet/minecraft/class_1071;method_52863(Lcom/mojang/authlib/GameProfile;)Ljava/util/concurrent/CompletableFuture;")
   )
   private static CompletableFuture<Optional<class_8685>> fetchGameProfileProperties(class_1071 instance, GameProfile profile) {
      return ProtocolTranslator.getTargetVersion().olderThanOrEqualTo(ProtocolVersion.v1_20) && !profile.properties().containsKey("textures")
         ? CompletableFuture.<GameProfile>supplyAsync(() -> {
            ProfileResult profileResult = class_310.method_1551().method_73361().comp_837().fetchProfile(profile.id(), true);
            return profileResult == null ? profile : profileResult.profile();
         }, class_156.method_18349()).thenCompose(instance::method_52863)
         : instance.method_52863(profile);
   }
}
