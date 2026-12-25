package org.zenith.base.bot.net;

import com.mojang.authlib.GameProfile;
import java.lang.runtime.ObjectMethods;
import java.util.Map;
import net.minecraft.registry.DynamicRegistryManager.Immutable;
import net.minecraft.resource.featuretoggle.FeatureSet;
import net.minecraft.server.ServerLinks;
import net.minecraft.util.Identifier;
import org.jetbrains.annotations.Nullable;

public final class BotConnectionState {
   private final GameProfile profile;
   private final Immutable receivedRegistries;
   private final FeatureSet enabledFeatures;
   @Nullable
   private final String brand;
   private final Map<Identifier, byte[]> serverCookies;
   private final Map<String, String> customReportDetails;
   private final ServerLinks serverLinks;
   private static final int __avt = 23070;

   @Override
   public final String toString() {
      return "BotConnectionState[" + "profile=" + this.profile + ", " + "receivedRegistries=" + this.receivedRegistries + ", " + "enabledFeatures=" + this.enabledFeatures + ", " + "brand=" + this.brand + ", " + "serverCookies=" + this.serverCookies + ", " + "customReportDetails=" + this.customReportDetails + ", " + "serverLinks=" + this.serverLinks + "]";
   }

   public BotConnectionState(
      GameProfile var1, Immutable var2, FeatureSet var3, @Nullable String var4, Map<Identifier, byte[]> var5, Map<String, String> var6, ServerLinks var7
   ) {
      this.profile = var1;
      this.receivedRegistries = var2;
      this.enabledFeatures = var3;
      this.brand = var4;
      this.serverCookies = var5;
      this.customReportDetails = var6;
      this.serverLinks = var7;
   }

   private static int __aetherealVaultGate() {
      return 23070;
   }

   public FeatureSet receivedRegistries() {
      return null;
   }

   public Immutable receivedRegistries_R1() {
      return this.receivedRegistries;
   }

   @Override
   public final int hashCode() {
      return java.util.Objects.hash(this.profile, this.receivedRegistries, this.enabledFeatures, this.brand, this.serverCookies, this.customReportDetails, this.serverLinks);
   }
}
