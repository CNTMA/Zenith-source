/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.google.common.hash.HashCode
 *  com.mojang.authlib.GameProfile
 *  com.mojang.brigadier.CommandDispatcher
 *  com.mojang.brigadier.arguments.ArgumentType
 *  com.mojang.brigadier.builder.ArgumentBuilder
 *  com.mojang.brigadier.builder.LiteralArgumentBuilder
 *  com.mojang.brigadier.builder.RequiredArgumentBuilder
 *  com.mojang.logging.LogUtils
 *  org.slf4j.Logger
 */
package org.zenith.base.bot.net;

import com.google.common.hash.HashCode;
import com.mojang.authlib.GameProfile;
import com.mojang.brigadier.CommandDispatcher;
import com.mojang.brigadier.arguments.ArgumentType;
import com.mojang.brigadier.builder.ArgumentBuilder;
import com.mojang.brigadier.builder.LiteralArgumentBuilder;
import com.mojang.brigadier.builder.RequiredArgumentBuilder;
import com.mojang.logging.LogUtils;
import java.time.Instant;
import java.util.ArrayList;
import java.util.BitSet;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.OptionalInt;
import java.util.Set;
import java.util.UUID;
import java.util.concurrent.ConcurrentHashMap;
import net.minecraft.block.BlockState;
import net.minecraft.client.network.ChunkBatchSizeCalculator;
import net.minecraft.client.network.PlayerListEntry;
import net.minecraft.client.recipebook.ClientRecipeManager;
import net.minecraft.client.world.ClientWorld;
import net.minecraft.command.CommandRegistryAccess;
import net.minecraft.command.CommandSource;
import net.minecraft.component.type.MapIdComponent;
import net.minecraft.entity.Entity;
import net.minecraft.entity.EntityPosition;
import net.minecraft.entity.EntityType;
import net.minecraft.entity.EquipmentSlot;
import net.minecraft.entity.ExperienceOrbEntity;
import net.minecraft.entity.ItemEntity;
import net.minecraft.entity.Leashable;
import net.minecraft.entity.LivingEntity;
import net.minecraft.entity.SpawnReason;
import net.minecraft.entity.TrackedPosition;
import net.minecraft.entity.attribute.AttributeContainer;
import net.minecraft.entity.attribute.EntityAttributeInstance;
import net.minecraft.entity.attribute.EntityAttributeModifier;
import net.minecraft.entity.data.DataTracker;
import net.minecraft.entity.effect.StatusEffect;
import net.minecraft.entity.effect.StatusEffectInstance;
import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.entity.player.PlayerInventory;
import net.minecraft.entity.projectile.ExplosiveProjectileEntity;
import net.minecraft.entity.vehicle.AbstractMinecartEntity;
import net.minecraft.entity.vehicle.ExperimentalMinecartController;
import net.minecraft.entity.vehicle.MinecartController;
import net.minecraft.item.FuelRegistry;
import net.minecraft.item.ItemStack;
import net.minecraft.item.map.MapState;
import net.minecraft.nbt.NbtCompound;
import net.minecraft.network.NetworkThreadUtils;
import net.minecraft.network.encryption.NetworkEncryptionUtils;
import net.minecraft.network.listener.ClientPlayPacketListener;
import net.minecraft.network.listener.TickablePacketListener;
import net.minecraft.network.message.LastSeenMessageList;
import net.minecraft.network.packet.Packet;
import net.minecraft.network.packet.c2s.play.AcknowledgeChunksC2SPacket;
import net.minecraft.network.packet.c2s.play.AcknowledgeReconfigurationC2SPacket;
import net.minecraft.network.packet.c2s.play.ChatMessageC2SPacket;
import net.minecraft.network.packet.c2s.play.ClientStatusC2SPacket;
import net.minecraft.network.packet.c2s.play.ClientTickEndC2SPacket;
import net.minecraft.network.packet.c2s.play.CommandExecutionC2SPacket;
import net.minecraft.network.packet.c2s.play.PlayerLoadedC2SPacket;
import net.minecraft.network.packet.c2s.play.PlayerMoveC2SPacket;
import net.minecraft.network.packet.c2s.play.TeleportConfirmC2SPacket;
import net.minecraft.network.packet.c2s.play.VehicleMoveC2SPacket;
import net.minecraft.network.packet.s2c.common.ClearDialogS2CPacket;
import net.minecraft.network.packet.s2c.common.ShowDialogS2CPacket;
import net.minecraft.network.packet.s2c.common.SynchronizeTagsS2CPacket;
import net.minecraft.network.packet.s2c.play.AdvancementUpdateS2CPacket;
import net.minecraft.network.packet.s2c.play.BlockBreakingProgressS2CPacket;
import net.minecraft.network.packet.s2c.play.BlockEntityUpdateS2CPacket;
import net.minecraft.network.packet.s2c.play.BlockEventS2CPacket;
import net.minecraft.network.packet.s2c.play.BlockUpdateS2CPacket;
import net.minecraft.network.packet.s2c.play.BlockValueDebugS2CPacket;
import net.minecraft.network.packet.s2c.play.BossBarS2CPacket;
import net.minecraft.network.packet.s2c.play.BundleS2CPacket;
import net.minecraft.network.packet.s2c.play.ChatMessageS2CPacket;
import net.minecraft.network.packet.s2c.play.ChatSuggestionsS2CPacket;
import net.minecraft.network.packet.s2c.play.ChunkBiomeDataS2CPacket;
import net.minecraft.network.packet.s2c.play.ChunkData;
import net.minecraft.network.packet.s2c.play.ChunkDataS2CPacket;
import net.minecraft.network.packet.s2c.play.ChunkDeltaUpdateS2CPacket;
import net.minecraft.network.packet.s2c.play.ChunkLoadDistanceS2CPacket;
import net.minecraft.network.packet.s2c.play.ChunkRenderDistanceCenterS2CPacket;
import net.minecraft.network.packet.s2c.play.ChunkSentS2CPacket;
import net.minecraft.network.packet.s2c.play.ChunkValueDebugS2CPacket;
import net.minecraft.network.packet.s2c.play.ClearTitleS2CPacket;
import net.minecraft.network.packet.s2c.play.CloseScreenS2CPacket;
import net.minecraft.network.packet.s2c.play.CommandSuggestionsS2CPacket;
import net.minecraft.network.packet.s2c.play.CommandTreeS2CPacket;
import net.minecraft.network.packet.s2c.play.CommonPlayerSpawnInfo;
import net.minecraft.network.packet.s2c.play.CooldownUpdateS2CPacket;
import net.minecraft.network.packet.s2c.play.CraftFailedResponseS2CPacket;
import net.minecraft.network.packet.s2c.play.DamageTiltS2CPacket;
import net.minecraft.network.packet.s2c.play.DeathMessageS2CPacket;
import net.minecraft.network.packet.s2c.play.DebugSampleS2CPacket;
import net.minecraft.network.packet.s2c.play.DifficultyS2CPacket;
import net.minecraft.network.packet.s2c.play.EndCombatS2CPacket;
import net.minecraft.network.packet.s2c.play.EnterCombatS2CPacket;
import net.minecraft.network.packet.s2c.play.EnterReconfigurationS2CPacket;
import net.minecraft.network.packet.s2c.play.EntitiesDestroyS2CPacket;
import net.minecraft.network.packet.s2c.play.EntityAnimationS2CPacket;
import net.minecraft.network.packet.s2c.play.EntityAttachS2CPacket;
import net.minecraft.network.packet.s2c.play.EntityAttributesS2CPacket;
import net.minecraft.network.packet.s2c.play.EntityDamageS2CPacket;
import net.minecraft.network.packet.s2c.play.EntityEquipmentUpdateS2CPacket;
import net.minecraft.network.packet.s2c.play.EntityPassengersSetS2CPacket;
import net.minecraft.network.packet.s2c.play.EntityPositionS2CPacket;
import net.minecraft.network.packet.s2c.play.EntityPositionSyncS2CPacket;
import net.minecraft.network.packet.s2c.play.EntityS2CPacket;
import net.minecraft.network.packet.s2c.play.EntitySetHeadYawS2CPacket;
import net.minecraft.network.packet.s2c.play.EntitySpawnS2CPacket;
import net.minecraft.network.packet.s2c.play.EntityStatusEffectS2CPacket;
import net.minecraft.network.packet.s2c.play.EntityStatusS2CPacket;
import net.minecraft.network.packet.s2c.play.EntityTrackerUpdateS2CPacket;
import net.minecraft.network.packet.s2c.play.EntityValueDebugS2CPacket;
import net.minecraft.network.packet.s2c.play.EntityVelocityUpdateS2CPacket;
import net.minecraft.network.packet.s2c.play.EventDebugS2CPacket;
import net.minecraft.network.packet.s2c.play.ExperienceBarUpdateS2CPacket;
import net.minecraft.network.packet.s2c.play.ExplosionS2CPacket;
import net.minecraft.network.packet.s2c.play.GameJoinS2CPacket;
import net.minecraft.network.packet.s2c.play.GameMessageS2CPacket;
import net.minecraft.network.packet.s2c.play.GameStateChangeS2CPacket;
import net.minecraft.network.packet.s2c.play.GameTestHighlightPosS2CPacket;
import net.minecraft.network.packet.s2c.play.HealthUpdateS2CPacket;
import net.minecraft.network.packet.s2c.play.InventoryS2CPacket;
import net.minecraft.network.packet.s2c.play.ItemPickupAnimationS2CPacket;
import net.minecraft.network.packet.s2c.play.LightData;
import net.minecraft.network.packet.s2c.play.LightUpdateS2CPacket;
import net.minecraft.network.packet.s2c.play.LookAtS2CPacket;
import net.minecraft.network.packet.s2c.play.MapUpdateS2CPacket;
import net.minecraft.network.packet.s2c.play.MoveMinecartAlongTrackS2CPacket;
import net.minecraft.network.packet.s2c.play.NbtQueryResponseS2CPacket;
import net.minecraft.network.packet.s2c.play.OpenMountScreenS2CPacket;
import net.minecraft.network.packet.s2c.play.OpenScreenS2CPacket;
import net.minecraft.network.packet.s2c.play.OpenWrittenBookS2CPacket;
import net.minecraft.network.packet.s2c.play.OverlayMessageS2CPacket;
import net.minecraft.network.packet.s2c.play.ParticleS2CPacket;
import net.minecraft.network.packet.s2c.play.PlaySoundFromEntityS2CPacket;
import net.minecraft.network.packet.s2c.play.PlaySoundS2CPacket;
import net.minecraft.network.packet.s2c.play.PlayerAbilitiesS2CPacket;
import net.minecraft.network.packet.s2c.play.PlayerActionResponseS2CPacket;
import net.minecraft.network.packet.s2c.play.PlayerListHeaderS2CPacket;
import net.minecraft.network.packet.s2c.play.PlayerListS2CPacket;
import net.minecraft.network.packet.s2c.play.PlayerPositionLookS2CPacket;
import net.minecraft.network.packet.s2c.play.PlayerRemoveS2CPacket;
import net.minecraft.network.packet.s2c.play.PlayerRespawnS2CPacket;
import net.minecraft.network.packet.s2c.play.PlayerRotationS2CPacket;
import net.minecraft.network.packet.s2c.play.PlayerSpawnPositionS2CPacket;
import net.minecraft.network.packet.s2c.play.PositionFlag;
import net.minecraft.network.packet.s2c.play.ProfilelessChatMessageS2CPacket;
import net.minecraft.network.packet.s2c.play.ProjectilePowerS2CPacket;
import net.minecraft.network.packet.s2c.play.RecipeBookAddS2CPacket;
import net.minecraft.network.packet.s2c.play.RecipeBookRemoveS2CPacket;
import net.minecraft.network.packet.s2c.play.RecipeBookSettingsS2CPacket;
import net.minecraft.network.packet.s2c.play.RemoveEntityStatusEffectS2CPacket;
import net.minecraft.network.packet.s2c.play.RemoveMessageS2CPacket;
import net.minecraft.network.packet.s2c.play.ScoreboardDisplayS2CPacket;
import net.minecraft.network.packet.s2c.play.ScoreboardObjectiveUpdateS2CPacket;
import net.minecraft.network.packet.s2c.play.ScoreboardScoreResetS2CPacket;
import net.minecraft.network.packet.s2c.play.ScoreboardScoreUpdateS2CPacket;
import net.minecraft.network.packet.s2c.play.ScreenHandlerPropertyUpdateS2CPacket;
import net.minecraft.network.packet.s2c.play.ScreenHandlerSlotUpdateS2CPacket;
import net.minecraft.network.packet.s2c.play.SelectAdvancementTabS2CPacket;
import net.minecraft.network.packet.s2c.play.ServerMetadataS2CPacket;
import net.minecraft.network.packet.s2c.play.SetCameraEntityS2CPacket;
import net.minecraft.network.packet.s2c.play.SetCursorItemS2CPacket;
import net.minecraft.network.packet.s2c.play.SetPlayerInventoryS2CPacket;
import net.minecraft.network.packet.s2c.play.SetTradeOffersS2CPacket;
import net.minecraft.network.packet.s2c.play.SignEditorOpenS2CPacket;
import net.minecraft.network.packet.s2c.play.SimulationDistanceS2CPacket;
import net.minecraft.network.packet.s2c.play.StartChunkSendS2CPacket;
import net.minecraft.network.packet.s2c.play.StatisticsS2CPacket;
import net.minecraft.network.packet.s2c.play.StopSoundS2CPacket;
import net.minecraft.network.packet.s2c.play.SubtitleS2CPacket;
import net.minecraft.network.packet.s2c.play.SynchronizeRecipesS2CPacket;
import net.minecraft.network.packet.s2c.play.TeamS2CPacket;
import net.minecraft.network.packet.s2c.play.TestInstanceBlockStatusS2CPacket;
import net.minecraft.network.packet.s2c.play.TickStepS2CPacket;
import net.minecraft.network.packet.s2c.play.TitleFadeS2CPacket;
import net.minecraft.network.packet.s2c.play.TitleS2CPacket;
import net.minecraft.network.packet.s2c.play.UnloadChunkS2CPacket;
import net.minecraft.network.packet.s2c.play.UpdateSelectedSlotS2CPacket;
import net.minecraft.network.packet.s2c.play.UpdateTickRateS2CPacket;
import net.minecraft.network.packet.s2c.play.VehicleMoveS2CPacket;
import net.minecraft.network.packet.s2c.play.WaypointS2CPacket;
import net.minecraft.network.packet.s2c.play.WorldBorderCenterChangedS2CPacket;
import net.minecraft.network.packet.s2c.play.WorldBorderInitializeS2CPacket;
import net.minecraft.network.packet.s2c.play.WorldBorderInterpolateSizeS2CPacket;
import net.minecraft.network.packet.s2c.play.WorldBorderSizeChangedS2CPacket;
import net.minecraft.network.packet.s2c.play.WorldBorderWarningBlocksChangedS2CPacket;
import net.minecraft.network.packet.s2c.play.WorldBorderWarningTimeChangedS2CPacket;
import net.minecraft.network.packet.s2c.play.WorldEventS2CPacket;
import net.minecraft.network.packet.s2c.play.WorldTimeUpdateS2CPacket;
import net.minecraft.network.packet.s2c.query.PingResultS2CPacket;
import net.minecraft.network.state.ConfigurationStates;
import net.minecraft.recipe.BrewingRecipeRegistry;
import net.minecraft.recipe.RecipeManager;
import net.minecraft.recipe.display.CuttingRecipeDisplay;
import net.minecraft.registry.DynamicRegistryManager;
import net.minecraft.registry.Registry;
import net.minecraft.registry.RegistryKey;
import net.minecraft.registry.RegistryOps;
import net.minecraft.registry.RegistryWrapper;
import net.minecraft.registry.SerializableRegistries;
import net.minecraft.registry.entry.RegistryEntry;
import net.minecraft.registry.tag.TagPacketSerializer;
import net.minecraft.resource.featuretoggle.FeatureSet;
import net.minecraft.scoreboard.AbstractTeam;
import net.minecraft.scoreboard.ScoreAccess;
import net.minecraft.scoreboard.ScoreHolder;
import net.minecraft.scoreboard.Scoreboard;
import net.minecraft.scoreboard.ScoreboardCriterion;
import net.minecraft.scoreboard.ScoreboardObjective;
import net.minecraft.scoreboard.Team;
import net.minecraft.screen.MerchantScreenHandler;
import net.minecraft.screen.ScreenHandler;
import net.minecraft.screen.sync.ComponentChangesHash;
import net.minecraft.storage.NbtReadView;
import net.minecraft.text.Text;
import net.minecraft.util.ErrorReporter;
import net.minecraft.util.Hand;
import net.minecraft.util.Identifier;
import net.minecraft.util.dynamic.HashCodeOps;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.ChunkPos;
import net.minecraft.util.math.ChunkSectionPos;
import net.minecraft.util.math.MathHelper;
import net.minecraft.util.math.Vec3d;
import net.minecraft.util.math.random.Random;
import net.minecraft.world.Difficulty;
import net.minecraft.world.GameMode;
import net.minecraft.world.LightType;
import net.minecraft.world.World;
import net.minecraft.world.border.WorldBorder;
import net.minecraft.world.chunk.ChunkNibbleArray;
import net.minecraft.world.chunk.ChunkSection;
import net.minecraft.world.chunk.WorldChunk;
import net.minecraft.world.chunk.light.LightingProvider;
import net.minecraft.world.dimension.DimensionType;
import net.minecraft.world.tick.TickManager;
import org.jetbrains.annotations.Nullable;
import org.slf4j.Logger;
import org.zenith.base.bot.client.BotClient;
import org.zenith.base.bot.client.BotPhase;
import org.zenith.base.bot.net.BotClientRegistries;
import org.zenith.base.bot.net.BotCommandSource;
import org.zenith.base.bot.net.BotCommonHandler;
import org.zenith.base.bot.net.BotConfigHandler;
import org.zenith.base.bot.net.BotConnection;
import org.zenith.base.bot.net.BotConnectionState;
import org.zenith.base.bot.net.BotPlayerListEntry;
import org.zenith.base.bot.world.BotInteractionManager;
import org.zenith.base.bot.world.BotPlayer;
import org.zenith.base.bot.world.BotRemotePlayer;
import org.zenith.base.bot.world.BotWorld;

public final class BotPlayHandler
extends BotCommonHandler
implements ClientPlayPacketListener,
TickablePacketListener {
    private ComponentChangesHash.ComponentHasher zenith$componentHasher;
    private static final Logger LOGGER;
    private final GameProfile profile;
    private final DynamicRegistryManager.Immutable registryManager;
    private final FeatureSet enabledFeatures;
    private final ChunkBatchSizeCalculator chunkBatchSizeCalculator = new ChunkBatchSizeCalculator();
    private final Random random = Random.createThreadSafe();
    private final Map<UUID, PlayerListEntry> playerListEntries = new ConcurrentHashMap<UUID, PlayerListEntry>();
    private final Scoreboard scoreboard = new Scoreboard();
    private final BotCommandSource commandSource = new BotCommandSource(this);
    private volatile CommandDispatcher<CommandSource> commandDispatcher = new CommandDispatcher();
    private volatile Set<RegistryKey<World>> worldKeys = Set.of();
    private final BrewingRecipeRegistry brewingRecipeRegistry;
    private FuelRegistry fuelRegistry;
    private ClientRecipeManager recipeManager = new ClientRecipeManager(Map.of(), CuttingRecipeDisplay.Grouping.empty());
    @Nullable
    private volatile BotWorld world;
    @Nullable
    private volatile BotPlayer player;
    @Nullable
    private volatile BotInteractionManager interactionManagerOrNull;
    @Nullable
    private ClientWorld.Properties worldProperties;
    @Nullable
    private volatile Text currentScreenTitle;
    private volatile int currentScreenSyncId = -1;
    private int chunkLoadDistance = 3;
    private int simulationDistance = 3;
    private boolean secureChatEnforced;
    private OptionalInt removedPlayerVehicleId = OptionalInt.empty();
    private boolean playerLoaded;
    private int loadWaitTicks;
    private static final int LOAD_TIMEOUT_TICKS = 200;
    private static final int RESPAWN_RETRY_TICKS = 60;
    private boolean positionReceived;
    private int deadTicks;
    private boolean initialChunksComing;
    private static final int __avt = 23070;

    @Override
    public void tick() {
        if (this.client.getPhase() != BotPhase.PLAY || this.connection.getPacketListener() != this) {
            return;
        }
        BotWorld botWorld = this.world;
        BotPlayer botPlayer = this.player;
        BotInteractionManager botInteractionManager = this.interactionManagerOrNull;
        if (botWorld != null && botPlayer != null && botInteractionManager != null) {
            botWorld.runQueuedChunkUpdates();
            botWorld.getChunkManager().getLightingProvider().doLightUpdates();
            botInteractionManager.tick();
            this.client.onBotUpdate(botWorld, botPlayer);
            botWorld.tick(() -> true);
            botWorld.tickEntities();
            this.tickPlayerLoaded(botWorld, botPlayer);
            this.tickRespawnFallback(botPlayer);
        }
        this.sendPacket(ClientTickEndC2SPacket.INSTANCE);
    }

    @Override
    public void onEntitySetHeadYaw(EntitySetHeadYawS2CPacket packet) {
        NetworkThreadUtils.forceMainThread(packet, this, this.client.getPacketApplyBatcher());
        BotWorld botWorld = this.world;
        if (botWorld == null) {
            return;
        }
        Entity entity = packet.getEntity(botWorld);
        if (entity != null) {
            entity.updateTrackedHeadRotation(packet.getHeadYaw(), 3);
        }
    }

    @Override
    public void onGameJoin(GameJoinS2CPacket packet) {
        BotPlayer botPlayer;
        BotWorld botWorld;
        ClientWorld.Properties properties;
        BotInteractionManager botInteractionManager;
        NetworkThreadUtils.forceMainThread(packet, this, this.client.getPacketApplyBatcher());
        CommonPlayerSpawnInfo commonPlayerSpawnInfo = packet.commonPlayerSpawnInfo();
        this.worldKeys = new LinkedHashSet<RegistryKey<World>>(packet.dimensionIds());
        this.chunkLoadDistance = packet.viewDistance();
        this.simulationDistance = packet.simulationDistance();
        this.secureChatEnforced = packet.enforcesSecureChat();
        this.interactionManagerOrNull = botInteractionManager = new BotInteractionManager(this);
        this.worldProperties = properties = new ClientWorld.Properties(Difficulty.NORMAL, packet.hardcore(), commonPlayerSpawnInfo.isFlat());
        this.world = botWorld = new BotWorld(this, properties, commonPlayerSpawnInfo.dimension(), commonPlayerSpawnInfo.dimensionType(), this.chunkLoadDistance, this.simulationDistance, commonPlayerSpawnInfo.isDebug(), commonPlayerSpawnInfo.seed(), commonPlayerSpawnInfo.seaLevel());
        this.player = botPlayer = new BotPlayer(botWorld, this, false, false);
        botPlayer.init();
        botPlayer.setId(packet.playerEntityId());
        botPlayer.setYaw(-180.0f);
        botWorld.setBotPlayer(botPlayer);
        botWorld.addEntity(botPlayer);
        botInteractionManager.copyAbilities(botPlayer);
        botPlayer.setReducedDebugInfo(packet.reducedDebugInfo());
        botPlayer.setLastDeathPos(commonPlayerSpawnInfo.lastDeathLocation());
        botPlayer.setPortalCooldown(commonPlayerSpawnInfo.portalCooldown());
        botInteractionManager.setGameModes(commonPlayerSpawnInfo.gameMode(), commonPlayerSpawnInfo.lastGameMode());
        this.playerLoaded = false;
        this.loadWaitTicks = 0;
        this.positionReceived = false;
        this.deadTicks = 0;
        this.initialChunksComing = false;
        LOGGER.debug("Bot {} joined dimension={} entityId={}", new Object[]{this.client.getName(), commonPlayerSpawnInfo.dimension().getValue(), packet.playerEntityId()});
        this.client.onGameJoin(botWorld, botPlayer);
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    @Override
    public void onScoreboardObjectiveUpdate(ScoreboardObjectiveUpdateS2CPacket packet) {
        NetworkThreadUtils.forceMainThread(packet, this, this.client.getPacketApplyBatcher());
        String string = packet.getName();
        Scoreboard scoreboard = this.scoreboard;
        synchronized (scoreboard) {
            if (packet.getMode() == 0) {
                this.scoreboard.addObjective(string, ScoreboardCriterion.DUMMY, packet.getDisplayName(), packet.getType(), false, packet.getNumberFormat().orElse(null));
            } else {
                ScoreboardObjective scoreboardObjective = this.scoreboard.getNullableObjective(string);
                if (scoreboardObjective != null) {
                    if (packet.getMode() == 1) {
                        this.scoreboard.removeObjective(scoreboardObjective);
                    } else if (packet.getMode() == 2) {
                        scoreboardObjective.setRenderType(packet.getType());
                        scoreboardObjective.setDisplayName(packet.getDisplayName());
                        scoreboardObjective.setNumberFormat(packet.getNumberFormat().orElse(null));
                    }
                }
            }
        }
    }

    @Override
    public void onEntityEquipmentUpdate(EntityEquipmentUpdateS2CPacket packet) {
        Entity entity;
        NetworkThreadUtils.forceMainThread(packet, this, this.client.getPacketApplyBatcher());
        BotWorld botWorld = this.world;
        if (botWorld != null && (entity = botWorld.getEntityById(packet.getEntityId())) instanceof LivingEntity) {
            LivingEntity livingEntity = (LivingEntity)entity;
            packet.getEquipmentList().forEach(pair -> livingEntity.equipStack((EquipmentSlot)pair.getFirst(), (ItemStack)pair.getSecond()));
        }
    }

    @Override
    public void onEntitiesDestroy(EntitiesDestroyS2CPacket packet) {
        NetworkThreadUtils.forceMainThread(packet, this, this.client.getPacketApplyBatcher());
        BotWorld botWorld = this.world;
        BotPlayer botPlayer = this.player;
        if (botWorld == null) {
            return;
        }
        packet.getEntityIds().forEach(n -> {
            Entity entity = botWorld.getEntityById(n);
            if (entity != null) {
                if (botPlayer != null && entity.hasPassengerDeep(botPlayer)) {
                    this.removedPlayerVehicleId = OptionalInt.of(n);
                }
                botWorld.removeEntity(n, Entity.RemovalReason.DISCARDED);
            }
        });
    }

    public Scoreboard getScoreboard() {
        return this.scoreboard;
    }

    @Override
    public void onPlaySoundFromEntity(PlaySoundFromEntityS2CPacket packet) {
    }

    @Override
    public void onBlockValueDebug(BlockValueDebugS2CPacket packet) {
    }

    @Override
    public void onLightUpdate(LightUpdateS2CPacket packet) {
        NetworkThreadUtils.forceMainThread(packet, this, this.client.getPacketApplyBatcher());
        BotWorld botWorld = this.world;
        if (botWorld == null) {
            return;
        }
        int n = packet.getChunkX();
        int n2 = packet.getChunkZ();
        LightData lightData = packet.getData();
        botWorld.enqueueChunkUpdate(() -> this.readLightData(n, n2, lightData));
    }

    @Override
    public void onRecipeBookRemove(RecipeBookRemoveS2CPacket packet) {
    }

    @Nullable
    public BotWorld getWorld() {
        return this.world;
    }

    public void markChunkSectionsReady(SetTradeOffersS2CPacket setTradeOffersS2CPacket) {
    }

    private void updateLighting(int n, int n2, LightingProvider lightingProvider, LightType lightType, BitSet bitSet, BitSet bitSet2, Iterator<byte[]> iterator2) {
        for (int i = 0; i < lightingProvider.getHeight(); ++i) {
            int n3 = lightingProvider.getBottomY() + i;
            boolean bl = bitSet.get(i);
            boolean bl2 = bitSet2.get(i);
            if (!bl && !bl2) continue;
            lightingProvider.enqueueSectionData(lightType, ChunkSectionPos.from(n, n3, n2), bl ? new ChunkNibbleArray((byte[])iterator2.next().clone()) : new ChunkNibbleArray());
        }
    }

    @Override
    public void onMapUpdate(MapUpdateS2CPacket packet) {
        NetworkThreadUtils.forceMainThread(packet, this, this.client.getPacketApplyBatcher());
        BotWorld botWorld = this.world;
        if (botWorld == null) {
            return;
        }
        MapIdComponent mapIdComponent = packet.mapId();
        MapState mapState = botWorld.getMapState(mapIdComponent);
        if (mapState == null) {
            mapState = MapState.of(packet.scale(), packet.locked(), botWorld.getRegistryKey());
            botWorld.putClientsideMapState(mapIdComponent, mapState);
        }
        packet.apply(mapState);
    }

    @Override
    public void onEntitySpawn(EntitySpawnS2CPacket packet) {
        Entity entity;
        NetworkThreadUtils.forceMainThread(packet, this, this.client.getPacketApplyBatcher());
        BotWorld botWorld = this.world;
        if (botWorld == null) {
            return;
        }
        if (this.removedPlayerVehicleId.isPresent() && this.removedPlayerVehicleId.getAsInt() == packet.getEntityId()) {
            this.removedPlayerVehicleId = OptionalInt.empty();
        }
        if ((entity = this.createEntity(botWorld, packet)) != null) {
            entity.onSpawnPacket(packet);
            botWorld.addEntity(entity);
        } else {
            LOGGER.warn("Bot {}: skipping entity with id {}", (Object)this.client.getName(), packet.getEntityType());
        }
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    @Override
    public void onTeam(TeamS2CPacket packet) {
        NetworkThreadUtils.forceMainThread(packet, this, this.client.getPacketApplyBatcher());
        Scoreboard scoreboard = this.scoreboard;
        synchronized (scoreboard) {
            this.applyTeam(packet);
        }
    }

    @Override
    public void onPlayerAbilities(PlayerAbilitiesS2CPacket packet) {
        NetworkThreadUtils.forceMainThread(packet, this, this.client.getPacketApplyBatcher());
        BotPlayer botPlayer = this.player;
        if (botPlayer == null) {
            return;
        }
        botPlayer.getAbilities().flying = packet.isFlying();
        botPlayer.getAbilities().creativeMode = packet.isCreativeMode();
        botPlayer.getAbilities().invulnerable = packet.isInvulnerable();
        botPlayer.getAbilities().allowFlying = packet.allowFlying();
        botPlayer.getAbilities().setFlySpeed(packet.getFlySpeed());
        botPlayer.getAbilities().setWalkSpeed(packet.getWalkSpeed());
    }

    @Override
    public void onSetTradeOffers(SetTradeOffersS2CPacket packet) {
        NetworkThreadUtils.forceMainThread(packet, this, this.client.getPacketApplyBatcher());
        BotPlayer botPlayer = this.player;
        if (botPlayer == null) {
            return;
        }
        ScreenHandler screenHandler = botPlayer.currentScreenHandler;
        if (packet.getSyncId() == screenHandler.syncId && screenHandler instanceof MerchantScreenHandler) {
            MerchantScreenHandler merchantScreenHandler = (MerchantScreenHandler)screenHandler;
            merchantScreenHandler.setOffers(packet.getOffers());
            merchantScreenHandler.setExperienceFromServer(packet.getExperience());
            merchantScreenHandler.setLevelProgress(packet.getLevelProgress());
            merchantScreenHandler.setLeveled(packet.isLeveled());
            merchantScreenHandler.setCanRefreshTrades(packet.isRefreshable());
        }
    }

    public void sendChatMessage(String string) {
        this.sendPacket(new ChatMessageC2SPacket(string, Instant.now(), NetworkEncryptionUtils.SecureRandomUtil.nextLong(), null, new LastSeenMessageList.Acknowledgment(0, new BitSet(), 0)));
    }

    private void readLightData(int n, int n2, LightData lightData) {
        BotWorld botWorld = this.world;
        if (botWorld == null) {
            return;
        }
        LightingProvider lightingProvider = botWorld.getChunkManager().getLightingProvider();
        BitSet bitSet = lightData.getInitedSky();
        BitSet bitSet2 = lightData.getUninitedSky();
        Iterator<byte[]> iterator2 = lightData.getSkyNibbles().iterator();
        this.updateLighting(n, n2, lightingProvider, LightType.SKY, bitSet, bitSet2, iterator2);
        BitSet bitSet3 = lightData.getInitedBlock();
        BitSet bitSet4 = lightData.getUninitedBlock();
        Iterator<byte[]> iterator3 = lightData.getBlockNibbles().iterator();
        this.updateLighting(n, n2, lightingProvider, LightType.BLOCK, bitSet3, bitSet4, iterator3);
        lightingProvider.setColumnEnabled(new ChunkPos(n, n2), true);
    }

    @Override
    public void onEntity(EntityS2CPacket packet) {
        NetworkThreadUtils.forceMainThread(packet, this, this.client.getPacketApplyBatcher());
        BotWorld botWorld = this.world;
        if (botWorld == null) {
            return;
        }
        Entity entity = packet.getEntity(botWorld);
        if (entity == null) {
            return;
        }
        if (entity.isLogicalSideForUpdatingMovement()) {
            TrackedPosition trackedPosition = entity.getTrackedPosition();
            Vec3d vec3d = trackedPosition.withDelta(packet.getDeltaX(), packet.getDeltaY(), packet.getDeltaZ());
            trackedPosition.setPos(vec3d);
        } else {
            if (packet.isPositionChanged()) {
                TrackedPosition trackedPosition = entity.getTrackedPosition();
                Vec3d vec3d = trackedPosition.withDelta(packet.getDeltaX(), packet.getDeltaY(), packet.getDeltaZ());
                trackedPosition.setPos(vec3d);
                if (packet.hasRotation()) {
                    entity.updateTrackedPositionAndAngles(vec3d, packet.getYaw(), packet.getPitch());
                } else {
                    entity.updateTrackedPosition(vec3d);
                }
            } else if (packet.hasRotation()) {
                entity.updateTrackedAngles(packet.getYaw(), packet.getPitch());
            }
            entity.setOnGround(packet.isOnGround());
        }
    }

    public BotPlayer method_56607() {
        return null;
    }

    @Override
    public void onGameStateChange(GameStateChangeS2CPacket packet) {
        NetworkThreadUtils.forceMainThread(packet, this, this.client.getPacketApplyBatcher());
        BotWorld botWorld = this.world;
        GameStateChangeS2CPacket.Reason reason = packet.getReason();
        float f = packet.getValue();
        int n = MathHelper.floor(f + 0.5f);
        if (reason == GameStateChangeS2CPacket.RAIN_STARTED && botWorld != null) {
            botWorld.getLevelProperties().setRaining(true);
            botWorld.setRainGradient(0.0f);
        } else if (reason == GameStateChangeS2CPacket.RAIN_STOPPED && botWorld != null) {
            botWorld.getLevelProperties().setRaining(false);
            botWorld.setRainGradient(1.0f);
        } else if (reason == GameStateChangeS2CPacket.GAME_MODE_CHANGED) {
            BotInteractionManager botInteractionManager = this.interactionManagerOrNull;
            if (botInteractionManager != null) {
                botInteractionManager.setGameMode(GameMode.byIndex(n));
            }
        } else if (reason == GameStateChangeS2CPacket.GAME_WON) {
            this.sendPacket(new ClientStatusC2SPacket(ClientStatusC2SPacket.Mode.PERFORM_RESPAWN));
        } else if (reason == GameStateChangeS2CPacket.RAIN_GRADIENT_CHANGED && botWorld != null) {
            botWorld.setRainGradient(f);
        } else if (reason == GameStateChangeS2CPacket.THUNDER_GRADIENT_CHANGED && botWorld != null) {
            botWorld.setThunderGradient(f);
        } else if (reason == GameStateChangeS2CPacket.INITIAL_CHUNKS_COMING) {
            this.initialChunksComing = true;
        }
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    @Override
    public void onScoreboardScoreUpdate(ScoreboardScoreUpdateS2CPacket packet) {
        NetworkThreadUtils.forceMainThread(packet, this, this.client.getPacketApplyBatcher());
        String string = packet.objectiveName();
        ScoreHolder scoreHolder = ScoreHolder.fromName(packet.scoreHolderName());
        Scoreboard scoreboard = this.scoreboard;
        synchronized (scoreboard) {
            ScoreboardObjective scoreboardObjective = this.scoreboard.getNullableObjective(string);
            if (scoreboardObjective != null) {
                ScoreAccess scoreAccess = this.scoreboard.getOrCreateScore(scoreHolder, scoreboardObjective, true);
                scoreAccess.setScore(packet.score());
                scoreAccess.setDisplayText(packet.display().orElse(null));
                scoreAccess.setNumberFormat(packet.numberFormat().orElse(null));
                return;
            }
        }
        LOGGER.warn("Bot {}: received packet for unknown scoreboard objective: {}", (Object)this.client.getName(), (Object)string);
    }

    @Override
    public void onChunkData(ChunkDataS2CPacket packet) {
        NetworkThreadUtils.forceMainThread(packet, this, this.client.getPacketApplyBatcher());
        BotWorld botWorld = this.world;
        if (botWorld == null) {
            return;
        }
        int n = packet.getChunkX();
        int n2 = packet.getChunkZ();
        ChunkData chunkData = packet.getChunkData();
        botWorld.getChunkManager().loadChunkFromPacket(n, n2, chunkData.getSectionsDataBuf(), chunkData.getHeightmap(), chunkData.getBlockEntities(n, n2));
        LightData lightData = packet.getLightData();
        botWorld.enqueueChunkUpdate(() -> {
            this.readLightData(n, n2, lightData);
            WorldChunk worldChunk = botWorld.getChunkManager().getWorldChunk(n, n2, false);
            if (worldChunk != null) {
                this.markChunkSectionsReady(botWorld, worldChunk);
            }
        });
    }

    @Override
    public void onWorldBorderInitialize(WorldBorderInitializeS2CPacket packet) {
        NetworkThreadUtils.forceMainThread(packet, this, this.client.getPacketApplyBatcher());
        BotWorld botWorld = this.world;
        if (botWorld == null) {
            return;
        }
        WorldBorder worldBorder = botWorld.getWorldBorder();
        worldBorder.setCenter(packet.getCenterX(), packet.getCenterZ());
        long tracers = packet.getSizeLerpTime();
        if (tracers > 0L) {
            worldBorder.interpolateSize(packet.getSize(), packet.getSizeLerpTarget(), tracers, 0L);
        } else {
            worldBorder.setSize(packet.getSizeLerpTarget());
        }
        worldBorder.setMaxRadius(packet.getMaxRadius());
        worldBorder.setWarningBlocks(packet.getWarningBlocks());
        worldBorder.setWarningTime(packet.getWarningTime());
    }

    @Override
    public void onBlockBreakingProgress(BlockBreakingProgressS2CPacket packet) {
    }

    @Override
    public void onPlayerRotation(PlayerRotationS2CPacket packet) {
        NetworkThreadUtils.forceMainThread(packet, this, this.client.getPacketApplyBatcher());
        BotPlayer botPlayer = this.player;
        if (botPlayer != null) {
            Set<PositionFlag> set = PositionFlag.ofRot(packet.relativeYaw(), packet.relativePitch());
            EntityPosition entityPosition = EntityPosition.fromEntity(botPlayer);
            EntityPosition entityPosition2 = EntityPosition.apply(entityPosition, entityPosition.withRotation(packet.yaw(), packet.pitch()), set);
            botPlayer.setYaw(entityPosition2.yaw());
            botPlayer.setPitch(entityPosition2.pitch());
            botPlayer.updateLastAngles();
            this.sendPacket(new PlayerMoveC2SPacket.LookAndOnGround(botPlayer.getYaw(), botPlayer.getPitch(), false, false));
        } else {
            this.sendPacket(new PlayerMoveC2SPacket.LookAndOnGround(packet.yaw(), packet.pitch(), false, false));
        }
    }

    @Override
    public void onEntityStatus(EntityStatusS2CPacket packet) {
        NetworkThreadUtils.forceMainThread(packet, this, this.client.getPacketApplyBatcher());
        BotWorld botWorld = this.world;
        if (botWorld == null) {
            return;
        }
        Entity entity = packet.getEntity(botWorld);
        if (entity != null) {
            switch (packet.getStatus()) {
                case 21: 
                case 35: 
                case 63: {
                    break;
                }
                default: {
                    entity.handleStatus(packet.getStatus());
                }
            }
        }
    }

    @Override
    public void onPlayerList(PlayerListS2CPacket packet) {
        PlayerListEntry playerListEntry;
        NetworkThreadUtils.forceMainThread(packet, this, this.client.getPacketApplyBatcher());
        for (PlayerListS2CPacket.Entry entry : packet.getPlayerAdditionEntries()) {
            playerListEntry = new BotPlayerListEntry(Objects.requireNonNull(entry.profile()), false);
            this.playerListEntries.putIfAbsent(entry.profileId(), playerListEntry);
        }
        for (PlayerListS2CPacket.Entry entry : packet.getEntries()) {
            playerListEntry = this.playerListEntries.get(entry.profileId());
            if (!(playerListEntry instanceof BotPlayerListEntry)) {
                LOGGER.warn("Bot {}: ignoring player info update for unknown player {} ({})", new Object[]{this.client.getName(), entry.profileId(), packet.getActions()});
                continue;
            }
            PlayerListEntry playerListEntry2 = playerListEntry;
            for (PlayerListS2CPacket.Action action : packet.getActions()) {
                this.handlePlayerListAction(action, entry, (BotPlayerListEntry)playerListEntry2);
            }
        }
    }

    @Override
    public void onPlayerRemove(PlayerRemoveS2CPacket packet) {
        NetworkThreadUtils.forceMainThread(packet, this, this.client.getPacketApplyBatcher());
        for (UUID uUID : packet.profileIds()) {
            this.playerListEntries.remove(uUID);
        }
    }

    private void tickPlayerLoaded(BotWorld botWorld, BotPlayer botPlayer) {
        boolean bl;
        if (this.playerLoaded) {
            return;
        }
        boolean bl2 = bl = this.positionReceived && botWorld.getChunkManager().getChunk(botPlayer.getChunkPos().x, botPlayer.getChunkPos().z, null, false) != null;
        if (bl || ++this.loadWaitTicks >= 200) {
            this.playerLoaded = true;
            this.loadWaitTicks = 0;
            this.sendPacket(new PlayerLoadedC2SPacket());
        }
    }

    @Override
    public void onOpenWrittenBook(OpenWrittenBookS2CPacket packet) {
    }

    @Override
    public void onGameTestHighlightPos(GameTestHighlightPosS2CPacket packet) {
    }

    @Override
    public void onPlaySound(PlaySoundS2CPacket packet) {
    }

    @Override
    public void onWorldBorderSizeChanged(WorldBorderSizeChangedS2CPacket packet) {
        NetworkThreadUtils.forceMainThread(packet, this, this.client.getPacketApplyBatcher());
        BotWorld botWorld = this.world;
        if (botWorld != null) {
            botWorld.getWorldBorder().setSize(packet.getSizeLerpTarget());
        }
    }

    public BotInteractionManager getInteractionManager() {
        BotInteractionManager botInteractionManager = this.interactionManagerOrNull;
        if (botInteractionManager == null) {
            throw new IllegalStateException("Bot interaction manager is not initialized (no GameJoin yet)");
        }
        return botInteractionManager;
    }

    @Override
    public void onSimulationDistance(SimulationDistanceS2CPacket packet) {
        NetworkThreadUtils.forceMainThread(packet, this, this.client.getPacketApplyBatcher());
        this.simulationDistance = packet.simulationDistance();
        BotWorld botWorld = this.world;
        if (botWorld != null) {
            botWorld.setSimulationDistance(this.simulationDistance);
        }
    }

    public GameProfile getProfile() {
        return this.profile;
    }

    @Override
    public void onEventDebug(EventDebugS2CPacket packet) {
    }

    @Override
    public void onUpdateSelectedSlot(UpdateSelectedSlotS2CPacket packet) {
        NetworkThreadUtils.forceMainThread(packet, this, this.client.getPacketApplyBatcher());
        BotPlayer botPlayer = this.player;
        if (botPlayer != null && PlayerInventory.isValidHotbarIndex(packet.slot())) {
            botPlayer.getInventory().setSelectedSlot(packet.slot());
        }
    }

    @Override
    public void onRemoveMessage(RemoveMessageS2CPacket packet) {
    }

    @Override
    public void onEntityStatusEffect(EntityStatusEffectS2CPacket packet) {
        NetworkThreadUtils.forceMainThread(packet, this, this.client.getPacketApplyBatcher());
        BotWorld botWorld = this.world;
        if (botWorld == null) {
            return;
        }
        Entity entity = botWorld.getEntityById(packet.getEntityId());
        if (entity instanceof LivingEntity) {
            LivingEntity livingEntity = (LivingEntity)entity;
            RegistryEntry<StatusEffect> registryEntry = packet.getEffectId();
            StatusEffectInstance statusEffectInstance = new StatusEffectInstance(registryEntry, packet.getDuration(), packet.getAmplifier(), packet.isAmbient(), packet.shouldShowParticles(), packet.shouldShowIcon(), null);
            if (!packet.keepFading()) {
                statusEffectInstance.skipFading();
            }
            livingEntity.setStatusEffect(statusEffectInstance, null);
        }
    }

    @Override
    public void onSetCursorItem(SetCursorItemS2CPacket packet) {
        NetworkThreadUtils.forceMainThread(packet, this, this.client.getPacketApplyBatcher());
        BotPlayer botPlayer = this.player;
        if (botPlayer != null) {
            botPlayer.currentScreenHandler.setCursorStack(packet.contents());
        }
    }

    @Override
    public void onInventory(InventoryS2CPacket packet) {
        NetworkThreadUtils.forceMainThread(packet, this, this.client.getPacketApplyBatcher());
        BotPlayer botPlayer = this.player;
        if (botPlayer == null) {
            return;
        }
        if (packet.syncId() == 0) {
            botPlayer.playerScreenHandler.updateSlotStacks(packet.revision(), packet.contents(), packet.cursorStack());
        } else if (packet.syncId() == botPlayer.currentScreenHandler.syncId) {
            botPlayer.currentScreenHandler.updateSlotStacks(packet.revision(), packet.contents(), packet.cursorStack());
        }
    }

    @Override
    public void onSubtitle(SubtitleS2CPacket packet) {
    }

    @Override
    public void onWorldBorderWarningTimeChanged(WorldBorderWarningTimeChangedS2CPacket packet) {
        NetworkThreadUtils.forceMainThread(packet, this, this.client.getPacketApplyBatcher());
        BotWorld botWorld = this.world;
        if (botWorld != null) {
            botWorld.getWorldBorder().setWarningTime(packet.getWarningTime());
        }
    }

    private void applyTeam(TeamS2CPacket teamS2CPacket) {
        Team team;
        TeamS2CPacket.Operation operation = teamS2CPacket.getTeamOperation();
        if (operation == TeamS2CPacket.Operation.ADD) {
            team = this.scoreboard.addTeam(teamS2CPacket.getTeamName());
        } else {
            team = this.scoreboard.getTeam(teamS2CPacket.getTeamName());
            if (team == null) {
                LOGGER.warn("Bot {}: received packet for unknown team {}", (Object)this.client.getName(), (Object)teamS2CPacket.getTeamName());
                return;
            }
        }
        teamS2CPacket.getTeam().ifPresent(serializableTeam -> {
            AbstractTeam.CollisionRule collisionRule;
            team.setDisplayName(serializableTeam.getDisplayName());
            team.setColor(serializableTeam.getColor());
            team.setFriendlyFlagsBitwise(serializableTeam.getFriendlyFlagsBitwise());
            AbstractTeam.VisibilityRule visibilityRule = serializableTeam.getNameTagVisibilityRule();
            if (visibilityRule != null) {
                team.setNameTagVisibilityRule(visibilityRule);
            }
            if ((collisionRule = serializableTeam.getCollisionRule()) != null) {
                team.setCollisionRule(collisionRule);
            }
            team.setPrefix(serializableTeam.getPrefix());
            team.setSuffix(serializableTeam.getSuffix());
        });
        TeamS2CPacket.Operation operation2 = teamS2CPacket.getPlayerListOperation();
        if (operation2 == TeamS2CPacket.Operation.ADD) {
            for (String string : teamS2CPacket.getPlayerNames()) {
                this.scoreboard.addScoreHolderToTeam(string, team);
            }
        } else if (operation2 == TeamS2CPacket.Operation.REMOVE) {
            for (String string : teamS2CPacket.getPlayerNames()) {
                this.scoreboard.removeScoreHolderFromTeam(string, team);
            }
        }
        if (operation == TeamS2CPacket.Operation.REMOVE) {
            this.scoreboard.removeTeam(team);
        }
    }

    @Override
    public void onPlayerActionResponse(PlayerActionResponseS2CPacket packet) {
        NetworkThreadUtils.forceMainThread(packet, this, this.client.getPacketApplyBatcher());
        BotWorld botWorld = this.world;
        if (botWorld != null) {
            botWorld.handlePlayerActionResponse(packet.sequence());
        }
    }

    @Override
    public void onBossBar(BossBarS2CPacket packet) {
    }

    @Override
    public void onEntityValueDebug(EntityValueDebugS2CPacket packet) {
    }

    @Override
    public void onWaypoint(WaypointS2CPacket packet) {
    }

    @Override
    public void onPlayerListHeader(PlayerListHeaderS2CPacket packet) {
    }

    @Override
    public void onEnterCombat(EnterCombatS2CPacket packet) {
    }

    @Override
    public void onProjectilePower(ProjectilePowerS2CPacket packet) {
        Entity entity;
        NetworkThreadUtils.forceMainThread(packet, this, this.client.getPacketApplyBatcher());
        BotWorld botWorld = this.world;
        if (botWorld != null && (entity = botWorld.getEntityById(packet.getEntityId())) instanceof ExplosiveProjectileEntity) {
            ExplosiveProjectileEntity explosiveProjectileEntity = (ExplosiveProjectileEntity)entity;
            explosiveProjectileEntity.accelerationPower = packet.getAccelerationPower();
        }
    }

    @Override
    public void onDamageTilt(DamageTiltS2CPacket packet) {
        NetworkThreadUtils.forceMainThread(packet, this, this.client.getPacketApplyBatcher());
        BotWorld botWorld = this.world;
        if (botWorld == null) {
            return;
        }
        Entity entity = botWorld.getEntityById(packet.id());
        if (entity != null) {
            entity.animateDamage(packet.yaw());
        }
    }

    public RecipeManager getRecipeManager() {
        return this.recipeManager;
    }

    @Override
    public void onClearDialog(ClearDialogS2CPacket packet) {
    }

    @Nullable
    public BotPlayer getPlayer() {
        return this.player;
    }

    @Override
    public void onUpdateTickRate(UpdateTickRateS2CPacket packet) {
        NetworkThreadUtils.forceMainThread(packet, this, this.client.getPacketApplyBatcher());
        BotWorld botWorld = this.world;
        if (botWorld != null) {
            TickManager tickManager = botWorld.getTickManager();
            tickManager.setTickRate(packet.tickRate());
            tickManager.setFrozen(packet.isFrozen());
        }
    }

    @Override
    public void onNbtQueryResponse(NbtQueryResponseS2CPacket packet) {
    }

    @Override
    public void onGameMessage(GameMessageS2CPacket packet) {
        NetworkThreadUtils.forceMainThread(packet, this, this.client.getPacketApplyBatcher());
        this.client.onChat(packet.content());
    }

    static {
        __avt = BotPlayHandler.__aetherealVaultGate();
        LOGGER = LogUtils.getLogger();
    }

    @Override
    public void onProfilelessChatMessage(ProfilelessChatMessageS2CPacket packet) {
        NetworkThreadUtils.forceMainThread(packet, this, this.client.getPacketApplyBatcher());
        this.client.onChat(packet.chatType().applyChatDecoration(packet.message()));
    }

    @Override
    public void onEntityPosition(EntityPositionS2CPacket packet) {
        NetworkThreadUtils.forceMainThread(packet, this, this.client.getPacketApplyBatcher());
        BotWorld botWorld = this.world;
        BotPlayer botPlayer = this.player;
        if (botWorld == null || botPlayer == null) {
            return;
        }
        Entity entity = botWorld.getEntityById(packet.entityId());
        if (entity == null) {
            if (this.removedPlayerVehicleId.isPresent() && this.removedPlayerVehicleId.getAsInt() == packet.entityId()) {
                LOGGER.debug("Bot {}: teleport for removed vehicle {}, applying to player", (Object)this.client.getName(), (Object)packet.entityId());
                BotPlayHandler.setPosition(packet.change(), packet.relatives(), botPlayer, false);
                this.connection.send(new PlayerMoveC2SPacket.Full(botPlayer.getX(), botPlayer.getY(), botPlayer.getZ(), botPlayer.getYaw(), botPlayer.getPitch(), false, false));
            }
            return;
        }
        boolean bl = packet.relatives().contains((Object)PositionFlag.freeLookClip) || packet.relatives().contains((Object)PositionFlag.Y) || packet.relatives().contains((Object)PositionFlag.Z);
        boolean bl2 = botWorld.hasEntity(entity) || !entity.isLogicalSideForUpdatingMovement() || bl;
        boolean bl3 = BotPlayHandler.setPosition(packet.change(), packet.relatives(), entity, bl2);
        entity.setOnGround(packet.onGround());
        if (!bl3 && entity.hasPassengerDeep(botPlayer)) {
            entity.updatePassengerPosition(botPlayer);
            botPlayer.resetPosition();
            if (entity.isLogicalSideForUpdatingMovement()) {
                this.connection.send(VehicleMoveC2SPacket.fromVehicle(entity));
            }
        }
    }

    @Override
    public void onTickStep(TickStepS2CPacket packet) {
        NetworkThreadUtils.forceMainThread(packet, this, this.client.getPacketApplyBatcher());
        BotWorld botWorld = this.world;
        if (botWorld != null) {
            botWorld.getTickManager().setStepTicks(packet.tickSteps());
        }
    }

    private void handlePlayerListAction(PlayerListS2CPacket.Action action, PlayerListS2CPacket.Entry entry, BotPlayerListEntry botPlayerListEntry) {
        BotPlayer botPlayer = this.player;
        switch (action) {
            case INITIALIZE_CHAT: {
                botPlayerListEntry.resetBotSession(false);
                break;
            }
            case UPDATE_GAME_MODE: {
                if (botPlayerListEntry.getGameMode() != entry.gameMode() && botPlayer != null && botPlayer.getUuid().equals(entry.profileId())) {
                    botPlayer.onGameModeChanged(entry.gameMode());
                }
                botPlayerListEntry.setBotGameMode(entry.gameMode());
                break;
            }
            case UPDATE_LATENCY: {
                botPlayerListEntry.setBotLatency(entry.latency());
                break;
            }
            case UPDATE_DISPLAY_NAME: {
                botPlayerListEntry.setDisplayName(entry.displayName());
                break;
            }
            case UPDATE_HAT: {
                botPlayerListEntry.setShowHat(entry.showHat());
                break;
            }
            case UPDATE_LIST_ORDER: {
                botPlayerListEntry.setListOrder(entry.listOrder());
                break;
            }
        }
    }

    private void tickRespawnFallback(BotPlayer botPlayer) {
        if (!botPlayer.isDead()) {
            this.deadTicks = 0;
        } else if (++this.deadTicks % 60 == 0) {
            botPlayer.requestRespawn();
        }
    }

    public FeatureSet getEnabledFeatures() {
        return this.enabledFeatures;
    }

    @Override
    public void onCraftFailedResponse(CraftFailedResponseS2CPacket packet) {
    }

    @Override
    public void onBlockEvent(BlockEventS2CPacket packet) {
        NetworkThreadUtils.forceMainThread(packet, this, this.client.getPacketApplyBatcher());
        BotWorld botWorld = this.world;
        if (botWorld != null) {
            botWorld.addSyncedBlockEvent(packet.getPos(), packet.getBlock(), packet.getType(), packet.getData());
        }
    }

    @Override
    public void onTitleFade(TitleFadeS2CPacket packet) {
    }

    @Override
    public void onEntityTrackerUpdate(EntityTrackerUpdateS2CPacket packet) {
        NetworkThreadUtils.forceMainThread(packet, this, this.client.getPacketApplyBatcher());
        BotWorld botWorld = this.world;
        if (botWorld == null) {
            return;
        }
        Entity entity = botWorld.getEntityById(packet.id());
        if (entity != null) {
            entity.getDataTracker().writeUpdatedEntries(packet.trackedValues());
        }
    }

    @Nullable
    public PlayerListEntry getPlayerListEntry(String string) {
        for (PlayerListEntry playerListEntry : this.playerListEntries.values()) {
            if (!playerListEntry.getProfile().name().equals(string)) continue;
            return playerListEntry;
        }
        return null;
    }

    @Override
    public void onBlockEntityUpdate(BlockEntityUpdateS2CPacket packet) {
        NetworkThreadUtils.forceMainThread(packet, this, this.client.getPacketApplyBatcher());
        BotWorld botWorld = this.world;
        if (botWorld == null) {
            return;
        }
        botWorld.getBlockEntity(packet.getPos(), packet.getBlockEntityType()).ifPresent(blockEntity -> {
            NbtCompound nbtCompound = packet.getNbt();
            if (!nbtCompound.isEmpty()) {
                try (ErrorReporter.Logging logging = new ErrorReporter.Logging(blockEntity.getReporterContext(), LOGGER);){
                    blockEntity.read(NbtReadView.create(logging, this.registryManager, nbtCompound));
                }
            }
        });
    }

    public void method_44763(UnloadChunkS2CPacket unloadChunkS2CPacket) {
    }

    @Override
    public void onSelectAdvancementTab(SelectAdvancementTabS2CPacket packet) {
    }

    @Override
    public void onChunkSent(ChunkSentS2CPacket packet) {
        this.chunkBatchSizeCalculator.onChunkSent(packet.batchSize());
        this.sendPacket(new AcknowledgeChunksC2SPacket(this.chunkBatchSizeCalculator.getDesiredChunksPerTick()));
    }

    public Iterable<PlayerListEntry> getPlayerList() {
        return this.playerListEntries.values();
    }

    @Override
    public void onEntityAttributes(EntityAttributesS2CPacket packet) {
        NetworkThreadUtils.forceMainThread(packet, this, this.client.getPacketApplyBatcher());
        BotWorld botWorld = this.world;
        if (botWorld == null) {
            return;
        }
        Entity entity = botWorld.getEntityById(packet.getEntityId());
        if (entity == null) {
            return;
        }
        if (!(entity instanceof LivingEntity)) {
            throw new IllegalStateException("Server tried to update attributes of a non-living entity (actually: " + String.valueOf(entity) + ")");
        }
        LivingEntity livingEntity = (LivingEntity)entity;
        AttributeContainer attributeContainer = livingEntity.getAttributes();
        for (EntityAttributesS2CPacket.Entry entry : packet.getEntries()) {
            EntityAttributeInstance entityAttributeInstance = attributeContainer.getCustomInstance(entry.attribute());
            if (entityAttributeInstance == null) {
                LOGGER.warn("Bot {}: entity {} does not have attribute {}", new Object[]{this.client.getName(), entity, entry.attribute().getIdAsString()});
                continue;
            }
            entityAttributeInstance.setBaseValue(entry.base());
            entityAttributeInstance.clearModifiers();
            for (EntityAttributeModifier entityAttributeModifier : entry.modifiers()) {
                entityAttributeInstance.addTemporaryModifier(entityAttributeModifier);
            }
        }
    }

    @Override
    public void onDeathMessage(DeathMessageS2CPacket packet) {
        NetworkThreadUtils.forceMainThread(packet, this, this.client.getPacketApplyBatcher());
        BotWorld botWorld = this.world;
        BotPlayer botPlayer = this.player;
        if (botWorld == null || botPlayer == null) {
            return;
        }
        Entity entity = botWorld.getEntityById(packet.playerId());
        if (entity == botPlayer) {
            botPlayer.requestRespawn();
        }
    }

    @Override
    public void onEndCombat(EndCombatS2CPacket packet) {
    }

    @Override
    public void onWorldBorderCenterChanged(WorldBorderCenterChangedS2CPacket packet) {
        NetworkThreadUtils.forceMainThread(packet, this, this.client.getPacketApplyBatcher());
        BotWorld botWorld = this.world;
        if (botWorld != null) {
            botWorld.getWorldBorder().setCenter(packet.getCenterX(), packet.getCenterZ());
        }
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    @Override
    public void onScoreboardDisplay(ScoreboardDisplayS2CPacket packet) {
        NetworkThreadUtils.forceMainThread(packet, this, this.client.getPacketApplyBatcher());
        String string = packet.getName();
        Scoreboard scoreboard = this.scoreboard;
        synchronized (scoreboard) {
            ScoreboardObjective scoreboardObjective = string == null ? null : this.scoreboard.getNullableObjective(string);
            this.scoreboard.setObjectiveSlot(packet.getSlot(), scoreboardObjective);
        }
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    @Override
    public void onScoreboardScoreReset(ScoreboardScoreResetS2CPacket packet) {
        NetworkThreadUtils.forceMainThread(packet, this, this.client.getPacketApplyBatcher());
        String string = packet.objectiveName();
        ScoreHolder scoreHolder = ScoreHolder.fromName(packet.scoreHolderName());
        Scoreboard scoreboard = this.scoreboard;
        synchronized (scoreboard) {
            if (string == null) {
                this.scoreboard.removeScores(scoreHolder);
            } else {
                ScoreboardObjective scoreboardObjective = this.scoreboard.getNullableObjective(string);
                if (scoreboardObjective != null) {
                    this.scoreboard.removeScore(scoreHolder, scoreboardObjective);
                }
            }
        }
    }

    public BotPlayHandler(BotClient botClient, BotConnection botConnection, BotConnectionState botConnectionState) {
        super(botClient, botConnection, botConnectionState);
        this.profile = botConnectionState.profile();
        this.registryManager = botConnectionState.receivedRegistries_R1();
        this.enabledFeatures = botConnectionState.enabledFeatures();
        this.brewingRecipeRegistry = BrewingRecipeRegistry.create(this.enabledFeatures);
        this.fuelRegistry = FuelRegistry.createDefault(this.registryManager, this.enabledFeatures);
    }

    @Override
    public void onStopSound(StopSoundS2CPacket packet) {
    }

    @Override
    public void onSetPlayerInventory(SetPlayerInventoryS2CPacket packet) {
        NetworkThreadUtils.forceMainThread(packet, this, this.client.getPacketApplyBatcher());
        BotPlayer botPlayer = this.player;
        if (botPlayer != null) {
            botPlayer.getInventory().setStack(packet.slot(), packet.contents());
        }
    }

    @Override
    public void onUnloadChunk(UnloadChunkS2CPacket packet) {
        NetworkThreadUtils.forceMainThread(packet, this, this.client.getPacketApplyBatcher());
        BotWorld botWorld = this.world;
        if (botWorld == null) {
            return;
        }
        botWorld.getChunkManager().unload(packet.pos());
        ChunkPos chunkPos = packet.pos();
        botWorld.enqueueChunkUpdate(() -> {
            int n;
            LightingProvider lightingProvider = botWorld.getLightingProvider();
            lightingProvider.setColumnEnabled(chunkPos, false);
            for (n = lightingProvider.getBottomY(); n < lightingProvider.getTopY(); ++n) {
                ChunkSectionPos chunkSectionPos = ChunkSectionPos.from(chunkPos, n);
                lightingProvider.enqueueSectionData(LightType.BLOCK, chunkSectionPos, null);
                lightingProvider.enqueueSectionData(LightType.SKY, chunkSectionPos, null);
            }
            for (n = botWorld.getBottomSectionCoord(); n <= botWorld.getTopSectionCoord(); ++n) {
                lightingProvider.setSectionStatus(ChunkSectionPos.from(chunkPos, n), true);
            }
        });
    }

    @Override
    public void onChatSuggestions(ChatSuggestionsS2CPacket packet) {
        NetworkThreadUtils.forceMainThread(packet, this, this.client.getPacketApplyBatcher());
        this.commandSource.onChatSuggestions(packet.action(), packet.entries());
    }

    public static void method_11082(ChunkLoadDistanceS2CPacket chunkLoadDistanceS2CPacket) {
    }

    @Override
    public void onVehicleMove(VehicleMoveS2CPacket packet) {
        NetworkThreadUtils.forceMainThread(packet, this, this.client.getPacketApplyBatcher());
        BotPlayer botPlayer = this.player;
        if (botPlayer == null) {
            return;
        }
        Entity entity = botPlayer.getRootVehicle();
        if (entity != botPlayer && entity.isLogicalSideForUpdatingMovement()) {
            Vec3d vec3d;
            Vec3d vec3d2 = packet.position();
            Vec3d vec3d3 = vec3d = entity.isInterpolating() ? entity.getInterpolator().getLerpedPos() : entity.getEntityPos();
            if (vec3d2.distanceTo(vec3d) > (double)1.0E-5f) {
                if (entity.isInterpolating()) {
                    entity.getInterpolator().clear();
                }
                entity.updatePositionAndAngles(vec3d2.getX(), vec3d2.getY(), vec3d2.getZ(), packet.yaw(), packet.pitch());
            }
            this.connection.send(VehicleMoveC2SPacket.fromVehicle(entity));
        }
    }

    @Override
    public void onEntityPositionSync(EntityPositionSyncS2CPacket packet) {
        NetworkThreadUtils.forceMainThread(packet, this, this.client.getPacketApplyBatcher());
        BotWorld botWorld = this.world;
        BotPlayer botPlayer = this.player;
        if (botWorld == null || botPlayer == null) {
            return;
        }
        Entity entity = botWorld.getEntityById(packet.id());
        if (entity == null) {
            return;
        }
        Vec3d vec3d = packet.values().position();
        entity.getTrackedPosition().setPos(vec3d);
        if (!entity.isLogicalSideForUpdatingMovement()) {
            boolean bl;
            float f = packet.values().yaw();
            float f2 = packet.values().pitch();
            boolean bl2 = bl = entity.getEntityPos().squaredDistanceTo(vec3d) > 4096.0;
            if (botWorld.hasEntity(entity) && !bl) {
                entity.updateTrackedPositionAndAngles(vec3d, f, f2);
            } else {
                entity.refreshPositionAndAngles(vec3d.x, vec3d.y, vec3d.z, f, f2);
                if (entity.hasPassengerDeep(botPlayer)) {
                    entity.updatePassengerPosition(botPlayer);
                    botPlayer.resetPosition();
                }
            }
            entity.setOnGround(packet.onGround());
        }
    }

    public CommandDispatcher<CommandSource> getCommandDispatcher() {
        return this.commandDispatcher;
    }

    @Override
    public void onTitleClear(ClearTitleS2CPacket packet) {
    }

    @Override
    public void onDebugSample(DebugSampleS2CPacket packet) {
    }

    public boolean isPlayerLoaded() {
        if (__avt == 23070) {
            return this.playerLoaded;
        }
        throw new IllegalStateException();
    }

    @Override
    public void onTestInstanceBlockStatus(TestInstanceBlockStatusS2CPacket packet) {
    }

    @Override
    public void onBlockUpdate(BlockUpdateS2CPacket packet) {
        NetworkThreadUtils.forceMainThread(packet, this, this.client.getPacketApplyBatcher());
        BotWorld botWorld = this.world;
        if (botWorld != null) {
            botWorld.handleBlockUpdate(packet.getPos(), packet.getState(), 19);
        }
    }

    @Override
    public void onCloseScreen(CloseScreenS2CPacket packet) {
        NetworkThreadUtils.forceMainThread(packet, this, this.client.getPacketApplyBatcher());
        BotPlayer botPlayer = this.player;
        if (botPlayer != null) {
            botPlayer.closeScreen();
        }
    }

    @Override
    public void onChatMessage(ChatMessageS2CPacket packet) {
        NetworkThreadUtils.forceMainThread(packet, this, this.client.getPacketApplyBatcher());
        Text text = packet.unsignedContent() != null ? packet.unsignedContent() : Text.literal(packet.body().content());
        this.client.onChat(packet.serializedParameters().applyChatDecoration(text));
    }

    @Override
    public void onEntityAttach(EntityAttachS2CPacket packet) {
        Entity entity;
        NetworkThreadUtils.forceMainThread(packet, this, this.client.getPacketApplyBatcher());
        BotWorld botWorld = this.world;
        if (botWorld != null && (entity = botWorld.getEntityById(packet.getAttachedEntityId())) instanceof Leashable) {
            Leashable leashable = (Leashable)((Object)entity);
            leashable.setUnresolvedLeashHolderId(packet.getHoldingEntityId());
        }
    }

    @Override
    public void onChunkRenderDistanceCenter(ChunkRenderDistanceCenterS2CPacket packet) {
        NetworkThreadUtils.forceMainThread(packet, this, this.client.getPacketApplyBatcher());
        BotWorld botWorld = this.world;
        if (botWorld != null) {
            botWorld.getChunkManager().setChunkMapCenter(packet.getChunkX(), packet.getChunkZ());
        }
    }

    @Override
    public void onPingResult(PingResultS2CPacket packet) {
    }

    @Override
    public void onPlayerSpawnPosition(PlayerSpawnPositionS2CPacket packet) {
        NetworkThreadUtils.forceMainThread(packet, this, this.client.getPacketApplyBatcher());
        BotWorld botWorld = this.world;
        if (botWorld != null) {
            botWorld.setSpawnPoint(packet.respawnData());
        }
    }

    @Override
    public void onBundle(BundleS2CPacket packet) {
        NetworkThreadUtils.forceMainThread(packet, this, this.client.getPacketApplyBatcher());
        for (Packet<BotPlayHandler> packet2 : packet.getPackets()) {
            packet2.apply(this);
        }
    }

    private static boolean setPosition(EntityPosition entityPosition, Set<PositionFlag> set, Entity entity, boolean bl) {
        boolean bl2;
        EntityPosition entityPosition2 = EntityPosition.fromEntity(entity);
        EntityPosition entityPosition3 = EntityPosition.apply(entityPosition2, entityPosition, set);
        boolean bl3 = bl2 = entityPosition2.position().squaredDistanceTo(entityPosition3.position()) > 4096.0;
        if (bl && !bl2) {
            entity.updateTrackedPositionAndAngles(entityPosition3.position(), entityPosition3.yaw(), entityPosition3.pitch());
            entity.setVelocity(entityPosition3.deltaMovement());
            return true;
        }
        entity.setPosition(entityPosition3.position());
        entity.setVelocity(entityPosition3.deltaMovement());
        entity.setYaw(entityPosition3.yaw());
        entity.setPitch(entityPosition3.pitch());
        EntityPosition entityPosition4 = new EntityPosition(entity.getLastRenderPos(), Vec3d.ZERO, entity.lastYaw, entity.lastPitch);
        EntityPosition entityPosition5 = EntityPosition.apply(entityPosition4, entityPosition, set);
        entity.setLastPositionAndAngles(entityPosition5.position(), entityPosition5.yaw(), entityPosition5.pitch());
        return false;
    }

    @Override
    public void onLookAt(LookAtS2CPacket packet) {
        NetworkThreadUtils.forceMainThread(packet, this, this.client.getPacketApplyBatcher());
        BotWorld botWorld = this.world;
        BotPlayer botPlayer = this.player;
        if (botWorld == null || botPlayer == null) {
            return;
        }
        Vec3d vec3d = packet.getTargetPosition(botWorld);
        if (vec3d != null) {
            botPlayer.lookAt(packet.getSelfAnchor(), vec3d);
        }
    }

    @Nullable
    private Entity createEntity(BotWorld botWorld, EntitySpawnS2CPacket entitySpawnS2CPacket) {
        EntityType<?> entityType = entitySpawnS2CPacket.getEntityType();
        if (entityType == EntityType.PLAYER) {
            PlayerListEntry playerListEntry = this.getPlayerListEntry(entitySpawnS2CPacket.getUuid());
            if (playerListEntry == null) {
                LOGGER.warn("Bot {}: server added player prior to sending player info (id {})", (Object)this.client.getName(), (Object)entitySpawnS2CPacket.getUuid());
                return null;
            }
            return new BotRemotePlayer(botWorld, this, playerListEntry.getProfile());
        }
        return entityType.create(botWorld, SpawnReason.LOAD);
    }

    @Override
    public void onExplosion(ExplosionS2CPacket packet) {
        NetworkThreadUtils.forceMainThread(packet, this, this.client.getPacketApplyBatcher());
        BotPlayer botPlayer = this.player;
        if (botPlayer != null) {
            packet.playerKnockback().ifPresent(botPlayer::addVelocityInternal);
        }
    }

    private static /* synthetic */ void method_11129(EntitySetHeadYawS2CPacket entitySetHeadYawS2CPacket) {
    }

    @Override
    public void onEnterReconfiguration(EnterReconfigurationS2CPacket packet) {
        NetworkThreadUtils.forceMainThread(packet, this, this.client.getPacketApplyBatcher());
        this.world = null;
        this.player = null;
        this.interactionManagerOrNull = null;
        this.playerLoaded = false;
        this.loadWaitTicks = 0;
        this.client.setPhase(BotPhase.CONFIGURATION);
        this.client.onWorldUnload();
        BotConnectionState botConnectionState = new BotConnectionState(this.profile, this.registryManager, this.enabledFeatures, this.brand, this.serverCookies, this.customReportDetails, this.serverLinks);
        BotConfigHandler botConfigHandler = new BotConfigHandler(this.client, this.connection, botConnectionState);
        this.connection.transitionInbound(ConfigurationStates.S2C, botConfigHandler);
        this.connection.send(AcknowledgeReconfigurationC2SPacket.INSTANCE);
        this.connection.transitionOutbound(ConfigurationStates.C2S);
    }

    @Override
    public void onRemoveEntityStatusEffect(RemoveEntityStatusEffectS2CPacket packet) {
        Entity entity;
        NetworkThreadUtils.forceMainThread(packet, this, this.client.getPacketApplyBatcher());
        BotWorld botWorld = this.world;
        if (botWorld != null && (entity = packet.getEntity(botWorld)) instanceof LivingEntity) {
            LivingEntity livingEntity = (LivingEntity)entity;
            livingEntity.removeStatusEffectInternal(packet.effect());
        }
    }

    @Override
    public void onEntityAnimation(EntityAnimationS2CPacket packet) {
        NetworkThreadUtils.forceMainThread(packet, this, this.client.getPacketApplyBatcher());
        BotWorld botWorld = this.world;
        if (botWorld == null) {
            return;
        }
        Entity entity = botWorld.getEntityById(packet.getEntityId());
        if (entity == null) {
            return;
        }
        if (packet.getAnimationId() == 0) {
            ((LivingEntity)entity).swingHand(Hand.MAIN_HAND);
        } else if (packet.getAnimationId() == 3) {
            ((LivingEntity)entity).swingHand(Hand.OFF_HAND);
        } else if (packet.getAnimationId() == 2) {
            ((PlayerEntity)entity).wakeUp(false, false);
        }
    }

    @Override
    public void onAdvancements(AdvancementUpdateS2CPacket packet) {
    }

    public BotCommandSource getCommandSource() {
        return this.commandSource;
    }

    @Override
    public void onSynchronizeRecipes(SynchronizeRecipesS2CPacket packet) {
        NetworkThreadUtils.forceMainThread(packet, this, this.client.getPacketApplyBatcher());
        this.recipeManager = new ClientRecipeManager(packet.itemSets(), packet.stonecutterRecipes());
    }

    public boolean hasOpenScreen() {
        return this.getCurrentScreenTitle() != null;
    }

    @Override
    public void onShowDialog(ShowDialogS2CPacket packet) {
    }

    public void sendCommand(String string) {
        this.sendPacket(new CommandExecutionC2SPacket(string));
    }

    @Override
    public void onEntityPassengersSet(EntityPassengersSetS2CPacket packet) {
        NetworkThreadUtils.forceMainThread(packet, this, this.client.getPacketApplyBatcher());
        BotWorld botWorld = this.world;
        BotPlayer botPlayer = this.player;
        if (botWorld == null) {
            return;
        }
        Entity entity = botWorld.getEntityById(packet.getEntityId());
        if (entity == null) {
            LOGGER.warn("Bot {}: received passengers for unknown entity", (Object)this.client.getName());
            return;
        }
        entity.removeAllPassengers();
        for (int n : packet.getPassengerIds()) {
            Entity entity2 = botWorld.getEntityById(n);
            if (entity2 == null) continue;
            entity2.startRiding(entity, true, false);
            if (entity2 != botPlayer) continue;
            this.removedPlayerVehicleId = OptionalInt.empty();
        }
    }

    @Override
    public void onDifficulty(DifficultyS2CPacket packet) {
        NetworkThreadUtils.forceMainThread(packet, this, this.client.getPacketApplyBatcher());
        if (this.worldProperties != null) {
            this.worldProperties.setDifficulty(packet.difficulty());
            this.worldProperties.setDifficultyLocked(packet.difficultyLocked());
        }
    }

    public DynamicRegistryManager.Immutable getRegistryManager() {
        return this.registryManager;
    }

    @Override
    public void onHealthUpdate(HealthUpdateS2CPacket packet) {
        NetworkThreadUtils.forceMainThread(packet, this, this.client.getPacketApplyBatcher());
        BotPlayer botPlayer = this.player;
        if (botPlayer != null) {
            botPlayer.updateHealth(packet.getHealth());
            botPlayer.getHungerManager().setFoodLevel(packet.getFood());
            botPlayer.getHungerManager().setSaturationLevel(packet.getSaturation());
        }
    }

    @Override
    public void onStartChunkSend(StartChunkSendS2CPacket packet) {
        this.chunkBatchSizeCalculator.onStartChunkSend();
    }

    public FuelRegistry getFuelRegistry() {
        return this.fuelRegistry;
    }

    @Override
    public void onSignEditorOpen(SignEditorOpenS2CPacket packet) {
    }

    @Override
    public void onChunkLoadDistance(ChunkLoadDistanceS2CPacket packet) {
        NetworkThreadUtils.forceMainThread(packet, this, this.client.getPacketApplyBatcher());
        this.chunkLoadDistance = packet.getDistance();
        BotWorld botWorld = this.world;
        if (botWorld != null) {
            botWorld.getChunkManager().updateLoadDistance(packet.getDistance());
        }
    }

    @Override
    public void onItemPickupAnimation(ItemPickupAnimationS2CPacket packet) {
        NetworkThreadUtils.forceMainThread(packet, this, this.client.getPacketApplyBatcher());
        BotWorld botWorld = this.world;
        if (botWorld == null) {
            return;
        }
        Entity entity = botWorld.getEntityById(packet.getEntityId());
        if (entity == null) {
            return;
        }
        if (entity instanceof ItemEntity) {
            ItemEntity itemEntity = (ItemEntity)entity;
            ItemStack itemStack = itemEntity.getStack();
            if (!itemStack.isEmpty()) {
                itemStack.decrement(packet.getStackAmount());
            }
            if (itemStack.isEmpty()) {
                botWorld.removeEntity(packet.getEntityId(), Entity.RemovalReason.DISCARDED);
            }
        } else if (!(entity instanceof ExperienceOrbEntity)) {
            botWorld.removeEntity(packet.getEntityId(), Entity.RemovalReason.DISCARDED);
        }
    }

    @Override
    public void onWorldBorderWarningBlocksChanged(WorldBorderWarningBlocksChangedS2CPacket packet) {
        NetworkThreadUtils.forceMainThread(packet, this, this.client.getPacketApplyBatcher());
        BotWorld botWorld = this.world;
        if (botWorld != null) {
            botWorld.getWorldBorder().setWarningBlocks(packet.getWarningBlocks());
        }
    }

    @Override
    public void onStatistics(StatisticsS2CPacket packet) {
    }

    public void lambda$getComponentHasher$0() {
    }

    @Override
    public void onChunkValueDebug(ChunkValueDebugS2CPacket packet) {
    }

    @Override
    public void onPlayerRespawn(PlayerRespawnS2CPacket packet) {
        boolean bl;
        Object object;
        NetworkThreadUtils.forceMainThread(packet, this, this.client.getPacketApplyBatcher());
        BotPlayer botPlayer = this.player;
        BotWorld botWorld = this.world;
        BotInteractionManager botInteractionManager = this.interactionManagerOrNull;
        if (botPlayer == null || botWorld == null || botInteractionManager == null || this.worldProperties == null) {
            return;
        }
        CommonPlayerSpawnInfo commonPlayerSpawnInfo = packet.commonPlayerSpawnInfo();
        RegistryKey<World> registryKey = commonPlayerSpawnInfo.dimension();
        RegistryEntry<DimensionType> registryEntry = commonPlayerSpawnInfo.dimensionType();
        boolean bl2 = registryKey != botPlayer.getEntityWorld().getRegistryKey();
        BotWorld botWorld2 = botWorld;
        if (bl2) {
            Map<MapIdComponent, MapState> map = botWorld.getMapStates();
            object = new ClientWorld.Properties(this.worldProperties.getDifficulty(), this.worldProperties.isHardcore(), commonPlayerSpawnInfo.isFlat());
            this.worldProperties = object;
            botWorld2 = new BotWorld(this, (ClientWorld.Properties)object, registryKey, registryEntry, this.chunkLoadDistance, this.simulationDistance, commonPlayerSpawnInfo.isDebug(), commonPlayerSpawnInfo.seed(), commonPlayerSpawnInfo.seaLevel());
            botWorld2.putMapStates(map);
            this.world = botWorld2;
        }
        if (botPlayer.shouldCloseHandledScreenOnRespawn()) {
            botPlayer.closeHandledScreen();
        }
        object = new BotPlayer(botWorld2, this, (bl = packet.hasFlag((byte)2)) && botPlayer.isSneaking(), bl && botPlayer.isSprinting());
        ((Entity)object).setId(botPlayer.getId());
        this.player = object;
        if (bl) {
            List<DataTracker.SerializedEntry<?>> list = botPlayer.getDataTracker().getChangedEntries();
            if (list != null) {
                ((Entity)object).getDataTracker().writeUpdatedEntries(list);
            }
            ((Entity)object).setVelocity(botPlayer.getVelocity());
            ((Entity)object).setYaw(botPlayer.getYaw());
            ((Entity)object).setPitch(botPlayer.getPitch());
        } else {
            ((BotPlayer)object).init();
            ((Entity)object).setYaw(-180.0f);
        }
        if (packet.hasFlag((byte)1)) {
            ((LivingEntity)object).getAttributes().setFrom(botPlayer.getAttributes());
        } else {
            ((LivingEntity)object).getAttributes().setBaseFrom(botPlayer.getAttributes());
        }
        botWorld2.setBotPlayer((BotPlayer)object);
        botWorld2.addEntity((Entity)object);
        botInteractionManager.copyAbilities((PlayerEntity)object);
        ((PlayerEntity)object).setReducedDebugInfo(botPlayer.hasReducedDebugInfo());
        ((PlayerEntity)object).setLastDeathPos(commonPlayerSpawnInfo.lastDeathLocation());
        ((Entity)object).setPortalCooldown(commonPlayerSpawnInfo.portalCooldown());
        botInteractionManager.setGameModes(commonPlayerSpawnInfo.gameMode(), commonPlayerSpawnInfo.lastGameMode());
        this.playerLoaded = false;
        this.loadWaitTicks = 0;
        this.positionReceived = false;
        this.deadTicks = 0;
        if (bl2) {
            this.client.onGameJoin(botWorld2, (BotPlayer)object);
        } else {
            this.client.onRespawn(botWorld2, (BotPlayer)object);
        }
    }

    @Override
    public void onPlayerPositionLook(PlayerPositionLookS2CPacket packet) {
        NetworkThreadUtils.forceMainThread(packet, this, this.client.getPacketApplyBatcher());
        BotPlayer botPlayer = this.player;
        if (botPlayer == null) {
            this.sendPacket(new TeleportConfirmC2SPacket(packet.teleportId()));
            return;
        }
        if (!botPlayer.hasVehicle()) {
            BotPlayHandler.setPosition(packet.change(), packet.relatives(), botPlayer, false);
        }
        this.positionReceived = true;
        this.sendPacket(new TeleportConfirmC2SPacket(packet.teleportId()));
        this.sendPacket(new PlayerMoveC2SPacket.Full(botPlayer.getX(), botPlayer.getY(), botPlayer.getZ(), botPlayer.getYaw(), botPlayer.getPitch(), false, false));
    }

    @Override
    public void onWorldEvent(WorldEventS2CPacket packet) {
        NetworkThreadUtils.forceMainThread(packet, this, this.client.getPacketApplyBatcher());
        BotWorld botWorld = this.world;
        if (botWorld == null) {
            return;
        }
        if (packet.isGlobal()) {
            botWorld.syncGlobalEvent(packet.getEventId(), packet.getPos(), packet.getData());
        } else {
            botWorld.syncWorldEvent(packet.getEventId(), packet.getPos(), packet.getData());
        }
    }

    @Override
    public void onOpenScreen(OpenScreenS2CPacket packet) {
        NetworkThreadUtils.forceMainThread(packet, this, this.client.getPacketApplyBatcher());
        BotPlayer botPlayer = this.player;
        if (botPlayer == null) {
            return;
        }
        Object obj = packet.getScreenHandlerType().create(packet.getSyncId(), botPlayer.getInventory());
        botPlayer.currentScreenHandler = obj;
        this.currentScreenTitle = packet.getName();
        this.currentScreenSyncId = packet.getSyncId();
    }

    @Override
    public void onParticle(ParticleS2CPacket packet) {
    }

    @Override
    public void onEntityDamage(EntityDamageS2CPacket packet) {
        NetworkThreadUtils.forceMainThread(packet, this, this.client.getPacketApplyBatcher());
        BotWorld botWorld = this.world;
        if (botWorld == null) {
            return;
        }
        Entity entity = botWorld.getEntityById(packet.entityId());
        if (entity != null) {
            entity.onDamaged(packet.createDamageSource(botWorld));
        }
    }

    @Override
    public void onWorldBorderInterpolateSize(WorldBorderInterpolateSizeS2CPacket packet) {
        NetworkThreadUtils.forceMainThread(packet, this, this.client.getPacketApplyBatcher());
        BotWorld botWorld = this.world;
        if (botWorld != null) {
            botWorld.getWorldBorder().interpolateSize(packet.getSize(), packet.getSizeLerpTarget(), packet.getSizeLerpTime(), 0L);
        }
    }

    private <ratioSetting> Registry.PendingTagLoad<ratioSetting> startTagReload(RegistryKey<? extends Registry<? extends ratioSetting>> registryKey, TagPacketSerializer.Serialized serialized) {
        RegistryWrapper.Impl impl = this.registryManager.getOrThrow((RegistryKey)registryKey);
        return impl.startTagReload(serialized.toRegistryTags(impl));
    }

    @Override
    public void onEntityVelocityUpdate(EntityVelocityUpdateS2CPacket packet) {
        NetworkThreadUtils.forceMainThread(packet, this, this.client.getPacketApplyBatcher());
        BotWorld botWorld = this.world;
        if (botWorld == null) {
            return;
        }
        Entity entity = botWorld.getEntityById(packet.getEntityId());
        if (entity != null) {
            entity.setVelocityClient(packet.getVelocity());
        }
    }

    @Override
    public void onCommandTree(CommandTreeS2CPacket packet) {
        NetworkThreadUtils.forceMainThread(packet, this, this.client.getPacketApplyBatcher());
        this.commandDispatcher = new CommandDispatcher(packet.getCommandTree(CommandRegistryAccess.of(this.registryManager, this.enabledFeatures), new CommandTreeS2CPacket.NodeFactory<CommandSource>(this){
            private static final int __avt = 23070;

            @Override
            public ArgumentBuilder<CommandSource, ?> modifyNode(ArgumentBuilder<CommandSource, ?> arg, boolean disableExecution, boolean requireTrusted) {
                return arg;
            }

            @Override
            public ArgumentBuilder<CommandSource, ?> literal(String name) {
                if (__avt == 23070) {
                    return LiteralArgumentBuilder.literal((String)name);
                }
                throw new IllegalStateException();
            }

            private static int __aetherealVaultGate() {
                return 23070;
            }

            @Override
            public ArgumentBuilder<CommandSource, ?> argument(String name, ArgumentType<?> type2, @Nullable Identifier suggestionProviderId) {
                if (__avt == 23070) {
                    return RequiredArgumentBuilder.argument((String)name, type2);
                }
                throw new IllegalStateException();
            }
        }));
    }

    @Override
    public void onSynchronizeTags(SynchronizeTagsS2CPacket packet) {
        NetworkThreadUtils.forceMainThread(packet, this, this.client.getPacketApplyBatcher());
        ArrayList arrayList = new ArrayList(packet.getGroups().size());
        ArrayList arrayList2 = new ArrayList();
        packet.getGroups().forEach((registryKey, serialized) -> {
            if (SerializableRegistries.isSynced(registryKey)) {
                arrayList.add(this.startTagReload((RegistryKey)registryKey, (TagPacketSerializer.Serialized)serialized));
            } else if (!serialized.isEmpty()) {
                arrayList2.add(this.startTagReload((RegistryKey)registryKey, (TagPacketSerializer.Serialized)serialized));
            }
        });
        arrayList.forEach(Registry.PendingTagLoad::apply);
        BotClientRegistries.bindStaticTagsIfUnbound(arrayList2);
        this.fuelRegistry = FuelRegistry.createDefault(this.registryManager, this.enabledFeatures);
    }

    @Override
    public void onCommandSuggestions(CommandSuggestionsS2CPacket packet) {
        NetworkThreadUtils.forceMainThread(packet, this, this.client.getPacketApplyBatcher());
        this.commandSource.onCommandSuggestions(packet.id(), packet.getSuggestions());
    }

    @Nullable
    public Text getCurrentScreenTitle() {
        BotPlayer botPlayer = this.player;
        if (botPlayer == null || botPlayer.currentScreenHandler == null) {
            return null;
        }
        return botPlayer.currentScreenHandler.syncId == this.currentScreenSyncId ? this.currentScreenTitle : null;
    }

    public Set<RegistryKey<World>> getWorldKeys() {
        return this.worldKeys;
    }

    @Override
    public void onScreenHandlerPropertyUpdate(ScreenHandlerPropertyUpdateS2CPacket packet) {
        NetworkThreadUtils.forceMainThread(packet, this, this.client.getPacketApplyBatcher());
        BotPlayer botPlayer = this.player;
        if (botPlayer != null && botPlayer.currentScreenHandler.syncId == packet.getSyncId()) {
            botPlayer.currentScreenHandler.setProperty(packet.getPropertyId(), packet.getValue());
        }
    }

    public ComponentChangesHash.ComponentHasher getComponentHasher() {
        if (__avt == 23070) {
            if (this.zenith$componentHasher == null) {
                RegistryOps<HashCode> registryOps = this.registryManager.getOps(HashCodeOps.INSTANCE);
                this.zenith$componentHasher = component -> ((HashCode)component.encode(registryOps).getOrThrow(string -> new IllegalArgumentException("Failed to hash " + String.valueOf(component) + ": " + string))).asInt();
            }
            return this.zenith$componentHasher;
        }
        throw new IllegalStateException();
    }

    @Override
    public void onOpenMountScreen(OpenMountScreenS2CPacket packet) {
    }

    @Override
    public void onSetCameraEntity(SetCameraEntityS2CPacket packet) {
    }

    public BotClient getClient() {
        return this.client;
    }

    @Nullable
    public PlayerListEntry getPlayerListEntry(UUID uUID) {
        return this.playerListEntries.get(uUID);
    }

    @Override
    public void onRecipeBookAdd(RecipeBookAddS2CPacket packet) {
    }

    @Override
    public void onMoveMinecartAlongTrack(MoveMinecartAlongTrackS2CPacket packet) {
        NetworkThreadUtils.forceMainThread(packet, this, this.client.getPacketApplyBatcher());
        BotWorld botWorld = this.world;
        if (botWorld == null) {
            return;
        }
        Entity entity = packet.getEntity(botWorld);
        if (entity instanceof AbstractMinecartEntity) {
            MinecartController minecartController;
            AbstractMinecartEntity abstractMinecartEntity = (AbstractMinecartEntity)entity;
            if (!entity.isLogicalSideForUpdatingMovement() && (minecartController = abstractMinecartEntity.getController()) instanceof ExperimentalMinecartController) {
                ExperimentalMinecartController experimentalMinecartController = (ExperimentalMinecartController)minecartController;
                experimentalMinecartController.stagingLerpSteps.addAll(packet.lerpSteps());
            }
        }
    }

    @Override
    public void onOverlayMessage(OverlayMessageS2CPacket packet) {
    }

    @Override
    public void onServerMetadata(ServerMetadataS2CPacket packet) {
    }

    private static int __aetherealVaultGate() {
        return 23070;
    }

    private void markChunkSectionsReady(BotWorld botWorld, WorldChunk worldChunk) {
        LightingProvider lightingProvider = botWorld.getChunkManager().getLightingProvider();
        ChunkSection[] chunkSectionArray = worldChunk.getSectionArray();
        ChunkPos chunkPos = worldChunk.getPos();
        for (int i = 0; i < chunkSectionArray.length; ++i) {
            ChunkSection chunkSection = chunkSectionArray[i];
            int n = botWorld.sectionIndexToCoord(i);
            lightingProvider.setSectionStatus(ChunkSectionPos.from(chunkPos, n), chunkSection.isEmpty());
        }
    }

    @Override
    public void onChunkDeltaUpdate(ChunkDeltaUpdateS2CPacket packet) {
        NetworkThreadUtils.forceMainThread(packet, this, this.client.getPacketApplyBatcher());
        BotWorld botWorld = this.world;
        if (botWorld != null) {
            packet.visitUpdates((blockPos, blockState) -> botWorld.handleBlockUpdate((BlockPos)blockPos, (BlockState)blockState, 19));
        }
    }

    @Override
    public void onWorldTimeUpdate(WorldTimeUpdateS2CPacket packet) {
        NetworkThreadUtils.forceMainThread(packet, this, this.client.getPacketApplyBatcher());
        BotWorld botWorld = this.world;
        if (botWorld != null) {
            botWorld.setTime(packet.time(), packet.timeOfDay(), packet.tickDayTime());
        }
    }

    @Override
    public void onTitle(TitleS2CPacket packet) {
    }

    public BrewingRecipeRegistry getBrewingRecipeRegistry() {
        return this.brewingRecipeRegistry;
    }

    @Override
    public void onChunkBiomeData(ChunkBiomeDataS2CPacket packet) {
        NetworkThreadUtils.forceMainThread(packet, this, this.client.getPacketApplyBatcher());
        BotWorld botWorld = this.world;
        if (botWorld == null) {
            return;
        }
        for (ChunkBiomeDataS2CPacket.Serialized serialized : packet.chunkBiomeData()) {
            botWorld.getChunkManager().onChunkBiomeData(serialized.pos().x, serialized.pos().z, serialized.toReadingBuf());
        }
        for (ChunkBiomeDataS2CPacket.Serialized serialized : packet.chunkBiomeData()) {
            botWorld.resetChunkColor(new ChunkPos(serialized.pos().x, serialized.pos().z));
        }
    }

    @Nullable
    public BotInteractionManager getInteractionManagerOrNull() {
        return this.interactionManagerOrNull;
    }

    @Override
    public void onScreenHandlerSlotUpdate(ScreenHandlerSlotUpdateS2CPacket packet) {
        NetworkThreadUtils.forceMainThread(packet, this, this.client.getPacketApplyBatcher());
        BotPlayer botPlayer = this.player;
        if (botPlayer == null) {
            return;
        }
        ItemStack itemStack = packet.getStack();
        int n = packet.getSlot();
        if (packet.getSyncId() == 0) {
            botPlayer.playerScreenHandler.setStackInSlot(n, packet.getRevision(), itemStack);
        } else if (packet.getSyncId() == botPlayer.currentScreenHandler.syncId) {
            botPlayer.currentScreenHandler.setStackInSlot(n, packet.getRevision(), itemStack);
        }
    }

    @Override
    public void onCooldownUpdate(CooldownUpdateS2CPacket packet) {
        NetworkThreadUtils.forceMainThread(packet, this, this.client.getPacketApplyBatcher());
        BotPlayer botPlayer = this.player;
        if (botPlayer == null) {
            return;
        }
        if (packet.cooldown() == 0) {
            botPlayer.getItemCooldownManager().remove(packet.cooldownGroup());
        } else {
            botPlayer.getItemCooldownManager().set(packet.cooldownGroup(), packet.cooldown());
        }
    }

    @Override
    public void onRecipeBookSettings(RecipeBookSettingsS2CPacket packet) {
    }

    @Override
    public void onExperienceBarUpdate(ExperienceBarUpdateS2CPacket packet) {
        NetworkThreadUtils.forceMainThread(packet, this, this.client.getPacketApplyBatcher());
        BotPlayer botPlayer = this.player;
        if (botPlayer != null) {
            botPlayer.setExperience(packet.getBarProgress(), packet.getExperienceLevel(), packet.getExperience());
        }
    }
}

