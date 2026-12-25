package org.zenith.base.bot.net;

import com.mojang.authlib.GameProfile;
import com.mojang.logging.LogUtils;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Optional;
import java.util.function.Function;
import net.minecraft.client.resource.ClientDataPackManager;
import net.minecraft.network.NetworkThreadUtils;
import net.minecraft.network.RegistryByteBuf;
import net.minecraft.network.listener.ClientConfigurationPacketListener;
import net.minecraft.network.listener.TickablePacketListener;
import net.minecraft.network.packet.c2s.config.AcceptCodeOfConductC2SPacket;
import net.minecraft.network.packet.c2s.config.ReadyC2SPacket;
import net.minecraft.network.packet.c2s.config.SelectKnownPacksC2SPacket;
import net.minecraft.network.packet.s2c.common.ClearDialogS2CPacket;
import net.minecraft.network.packet.s2c.common.ShowDialogS2CPacket;
import net.minecraft.network.packet.s2c.common.SynchronizeTagsS2CPacket;
import net.minecraft.network.packet.s2c.config.CodeOfConductS2CPacket;
import net.minecraft.network.packet.s2c.config.DynamicRegistriesS2CPacket;
import net.minecraft.network.packet.s2c.config.FeaturesS2CPacket;
import net.minecraft.network.packet.s2c.config.ReadyS2CPacket;
import net.minecraft.network.packet.s2c.config.ResetChatS2CPacket;
import net.minecraft.network.packet.s2c.config.SelectKnownPacksS2CPacket;
import net.minecraft.network.state.PlayStateFactories;
import net.minecraft.network.state.PlayStateFactories.PacketCodecModifierContext;
import net.minecraft.registry.Registry;
import net.minecraft.registry.RegistryKey;
import net.minecraft.registry.RegistryLoader;
import net.minecraft.registry.DynamicRegistryManager.Immutable;
import net.minecraft.registry.RegistryLoader.Entry;
import net.minecraft.registry.SerializableRegistries.SerializedRegistryEntry;
import net.minecraft.resource.LifecycledResourceManager;
import net.minecraft.resource.ResourceFactory;
import net.minecraft.resource.ResourceFinder;
import net.minecraft.resource.ResourceManager;
import net.minecraft.resource.VanillaResourcePackProvider;
import net.minecraft.resource.featuretoggle.FeatureFlags;
import net.minecraft.resource.featuretoggle.FeatureSet;
import net.minecraft.text.Text;
import net.minecraft.util.Identifier;
import org.jetbrains.annotations.Nullable;
import org.slf4j.Logger;
import org.zenith.base.bot.client.BotClient;

public final class BotConfigHandler extends BotCommonHandler implements TickablePacketListener, ClientConfigurationPacketListener {
   private static final Logger LOGGER = LogUtils.getLogger();
   private final GameProfile profile;
   private final Immutable receivedRegistries;
   private final BotClientRegistries clientRegistries = new BotClientRegistries();
   private final Map<RegistryKey<? extends Registry<?>>, Integer> receivedRegistryEntries = new HashMap<>();
   private FeatureSet enabledFeatures;
   @Nullable
   private ClientDataPackManager dataPackManager;
   private static final int __avt = __aetherealVaultGate();

   public void onShowDialog(ShowDialogS2CPacket packet) {
   }

   public void onCodeOfConduct(CodeOfConductS2CPacket packet) {
      NetworkThreadUtils.forceMainThread(packet, this, this.client.getPacketApplyBatcher());
      this.sendPacket(AcceptCodeOfConductC2SPacket.INSTANCE);
   }

   private <ratioSetting> ratioSetting openClientDataPack(Function<ResourceFactory, ratioSetting> var1) {
      if (this.dataPackManager == null) {
         return (ratioSetting)var1.apply(ResourceFactory.MISSING);
      }

      LifecycledResourceManager var2 = this.dataPackManager.createResourceManager();

      Object var3;
      try {
         var3 = var1.apply(var2);
      } catch (Throwable var6) {
         if (var2 != null) {
            try {
               var2.close();
            } catch (Throwable var5) {
               var6.addSuppressed(var5);
            }
         }

         throw var6;
      }

      if (var2 != null) {
         var2.close();
      }

      return (ratioSetting)var3;
   }

   private static int __aetherealVaultGate() {
      return 23070;
   }

   public void onClearDialog(ClearDialogS2CPacket packet) {
   }

   private List<RegistryKey<? extends Registry<?>>> missingRequiredRegistries() {
      if (this.receivedRegistryEntries.isEmpty()) {
         return List.of();
      }

      ArrayList var1 = new ArrayList();

      for (Entry var3 : RegistryLoader.SYNCED_REGISTRIES) {
         if (var3.requiredNonEmpty() && this.receivedRegistryEntries.getOrDefault(var3.key(), 0) == 0) {
            var1.add(var3.key());
         }
      }

      return var1;
   }

   public void onResetChat(ResetChatS2CPacket packet) {
   }

   public void method_57045() {
   }

   public void onReady(ReadyS2CPacket packet) {
      NetworkThreadUtils.forceMainThread(packet, this, this.client.getPacketApplyBatcher());
      if (this.connection.isOpen() && this.connection.getPacketListener() == this) {
         List var2 = this.missingRequiredRegistries();
         if (!var2.isEmpty()) {
            if (this.dataPackManager == null) {
               this.dataPackManager = new ClientDataPackManager();
            }

            this.dataPackManager.getCommonKnownPacks(List.of(VanillaResourcePackProvider.VANILLA_ID));
         }

         Immutable var3;
         try {
            var3 = this.openClientDataPack(var2x -> {
               this.installVanillaFallback(var2x, var2);
               return this.clientRegistries.createRegistryManager(var2x, this.receivedRegistries);
            });
         } catch (RuntimeException var6) {
            LOGGER.error("Bot {} registry loading failed", this.client.getName(), var6);
            this.connection.disconnect(Text.literal("registry loading failed"));
            return;
         }

         BotConnectionState var4 = new BotConnectionState(
            this.profile, var3, this.enabledFeatures, this.brand, this.serverCookies, this.customReportDetails, this.serverLinks
         );
         BotPlayHandler var5 = new BotPlayHandler(this.client, this.connection, var4);
         this.client.setPlayHandler(var5);
         this.connection.transitionInbound(PlayStateFactories.S2C.bind(RegistryByteBuf.makeFactory(var3)), var5);
         this.connection.send(ReadyC2SPacket.INSTANCE);
         this.connection.transitionOutbound(PlayStateFactories.C2S.bind(RegistryByteBuf.makeFactory(var3), new PacketCodecModifierContext() {
            private static final int __avt = 23070;

            private static int __aetherealVaultGate() {
               return 23070;
            }

            public boolean isInCreativeMode() {
               if (__avt == 23070) {
                  return false;
               } else {
                  throw new IllegalStateException();
               }
            }
         }));
      }
   }

   public void onDynamicRegistries(DynamicRegistriesS2CPacket packet) {
      if (__avt == 23070) {
         NetworkThreadUtils.forceMainThread(packet, this, this.client.getPacketApplyBatcher());
         this.clientRegistries.putDynamicRegistry(packet.registry(), packet.entries());
         this.receivedRegistryEntries.merge(packet.registry(), packet.entries().size(), Integer::sum);
      } else {
         throw new IllegalStateException();
      }
   }

   public void onSelectKnownPacks(SelectKnownPacksS2CPacket packet) {
      NetworkThreadUtils.forceMainThread(packet, this, this.client.getPacketApplyBatcher());
      if (this.dataPackManager == null) {
         this.dataPackManager = new ClientDataPackManager();
      }

      this.sendPacket(new SelectKnownPacksC2SPacket(this.dataPackManager.getCommonKnownPacks(packet.knownPacks())));
   }

   public BotConfigHandler(BotClient var1, BotConnection var2, BotConnectionState var3) {
      super(var1, var2, var3);
      this.profile = var3.profile();
      this.receivedRegistries = var3.receivedRegistries_R1();
      this.enabledFeatures = var3.enabledFeatures();
   }

   public void onFeatures(FeaturesS2CPacket packet) {
      this.enabledFeatures = FeatureFlags.FEATURE_MANAGER.featureSetOf(packet.features());
   }

   private void installVanillaFallback(ResourceFactory var1, List<RegistryKey<? extends Registry<?>>> var2) {
      if (!var2.isEmpty() && var1 instanceof ResourceManager var3) {
         for (RegistryKey var5 : var2) {
            ResourceFinder var6 = ResourceFinder.json(var5);
            List var7 = var6.findResources(var3)
               .keySet()
               .stream()
               .<Identifier>map(var6::toResourceId)
               .sorted()
               .map(var0 -> new SerializedRegistryEntry(var0, Optional.empty()))
               .toList();
            if (!var7.isEmpty()) {
               this.clientRegistries.putDynamicRegistry(var5, var7);
               this.receivedRegistryEntries.merge(var5, var7.size(), Integer::sum);
               LOGGER.debug("Bot {} installed {} registry fallback ({} entries)", new Object[]{this.client.getName(), var5.getValue(), var7.size()});
            }
         }
      }
   }

   public void tick() {
   }

   public void onSynchronizeTags(SynchronizeTagsS2CPacket packet) {
      if (__avt == 23070) {
         NetworkThreadUtils.forceMainThread(packet, this, this.client.getPacketApplyBatcher());
         this.clientRegistries.putTags(packet.getGroups());
      } else {
         throw new IllegalStateException();
      }
   }
}
