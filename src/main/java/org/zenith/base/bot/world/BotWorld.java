/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.google.common.collect.Lists
 *  com.google.common.collect.Queues
 *  com.mojang.logging.LogUtils
 *  org.slf4j.Logger
 */
package org.zenith.base.bot.world;

import com.google.common.collect.Lists;
import com.google.common.collect.Queues;
import com.mojang.logging.LogUtils;
import java.util.Arrays;
import java.util.Collection;
import java.util.Deque;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import java.util.function.BooleanSupplier;
import net.minecraft.block.Block;
import net.minecraft.block.BlockState;
import net.minecraft.client.world.ClientWorld;
import net.minecraft.component.type.MapIdComponent;
import net.minecraft.entity.Entity;
import net.minecraft.entity.boss.dragon.EnderDragonEntity;
import net.minecraft.entity.boss.dragon.EnderDragonPart;
import net.minecraft.entity.damage.DamageSource;
import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.fluid.Fluid;
import net.minecraft.item.FuelRegistry;
import net.minecraft.item.map.MapState;
import net.minecraft.network.packet.Packet;
import net.minecraft.particle.BlockParticleEffect;
import net.minecraft.particle.ParticleEffect;
import net.minecraft.recipe.BrewingRecipeRegistry;
import net.minecraft.recipe.RecipeManager;
import net.minecraft.registry.RegistryKey;
import net.minecraft.registry.RegistryKeys;
import net.minecraft.registry.entry.RegistryEntry;
import net.minecraft.resource.featuretoggle.FeatureSet;
import net.minecraft.scoreboard.Scoreboard;
import net.minecraft.sound.SoundCategory;
import net.minecraft.sound.SoundEvent;
import net.minecraft.text.Text;
import net.minecraft.util.collection.WeightedPool;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.ChunkPos;
import net.minecraft.util.math.ChunkSectionPos;
import net.minecraft.util.math.Direction;
import net.minecraft.util.math.GlobalPos;
import net.minecraft.util.math.Vec3d;
import net.minecraft.world.EntityList;
import net.minecraft.world.World;
import net.minecraft.world.WorldProperties;
import net.minecraft.world.attribute.EnvironmentAttributeAccess;
import net.minecraft.world.attribute.WorldEnvironmentAttributeAccess;
import net.minecraft.world.biome.Biome;
import net.minecraft.world.biome.BiomeKeys;
import net.minecraft.world.biome.ColorResolver;
import net.minecraft.world.border.WorldBorder;
import net.minecraft.world.chunk.Chunk;
import net.minecraft.world.chunk.ChunkManager;
import net.minecraft.world.chunk.WorldChunk;
import net.minecraft.world.dimension.DimensionType;
import net.minecraft.world.entity.ClientEntityManager;
import net.minecraft.world.entity.EntityHandler;
import net.minecraft.world.entity.EntityLookup;
import net.minecraft.world.event.GameEvent;
import net.minecraft.world.explosion.ExplosionBehavior;
import net.minecraft.world.tick.EmptyTickSchedulers;
import net.minecraft.world.tick.QueryableTickScheduler;
import net.minecraft.world.tick.TickManager;
import org.jetbrains.annotations.Nullable;
import org.slf4j.Logger;
import org.zenith.base.bot.net.BotPlayHandler;
import org.zenith.base.bot.world.BotChunkManager;
import org.zenith.base.bot.world.BotPendingUpdateManager;
import org.zenith.base.bot.world.BotPlayer;

public final class BotWorld
extends World {
    private static final Logger LOGGER;
    final EntityList entityList = new EntityList();
    private final ClientEntityManager<Entity> entityManager = new ClientEntityManager<Entity>(Entity.class, new BotEntityHandler());
    private final BotPlayHandler networkHandler;
    private final ClientWorld.Properties levelProperties;
    private final TickManager tickManager;
    final List<PlayerEntity> players = Lists.newArrayList();
    final List<EnderDragonPart> enderDragonParts = Lists.newArrayList();
    private final Map<MapIdComponent, MapState> mapStates = new ConcurrentHashMap<MapIdComponent, MapState>();
    private final BotChunkManager chunkManager;
    private final WorldEnvironmentAttributeAccess environmentAttributes = WorldEnvironmentAttributeAccess.builder().world(this).build();
    private final Deque<Runnable> chunkUpdaters = Queues.newArrayDeque();
    private int simulationDistance;
    private final BotPendingUpdateManager pendingUpdateManager = new BotPendingUpdateManager();
    private final int seaLevel;
    private boolean shouldTickTimeOfDay;
    @Nullable
    private BotPlayer botPlayer;
    private static final RenderListener[] NO_LISTENERS;
    private volatile RenderListener[] renderListeners = NO_LISTENERS;
    private volatile int entitySetVersion;
    private final WorldBorder worldBorder = new WorldBorder();
    private static final int __avt = 23070;

    @Nullable
    public BotPlayer getBotPlayer() {
        return this.botPlayer;
    }

    @Override
    public void emitGameEvent(RegistryEntry<GameEvent> event, Vec3d emitterPos, GameEvent.Emitter emitter) {
    }

    public int getRegularEntityCount() {
        return this.entityManager.getEntityCount();
    }

    private static int __aetherealVaultGate() {
        return 23070;
    }

    static {
        __avt = BotWorld.__aetherealVaultGate();
        LOGGER = LogUtils.getLogger();
        NO_LISTENERS = new RenderListener[0];
    }

    @Override
    public RecipeManager getRecipeManager() {
        return this.networkHandler.getRecipeManager();
    }

    public void resetChunkColor(ChunkPos chunkPos) {
        this.entityManager.startTicking(chunkPos);
        for (RenderListener renderListener : this.renderListeners) {
            renderListener.onChunkChanged(chunkPos.x, chunkPos.z);
        }
    }

    @Override
    public QueryableTickScheduler<Fluid> getFluidTickScheduler() {
        return EmptyTickSchedulers.getClientTickScheduler();
    }

    public void tickEntities() {
        this.entityList.forEach(entity -> {
            if (!(entity.isRemoved() || entity.hasVehicle() || this.tickManager.shouldSkipTick((Entity)entity))) {
                try {
                    this.tickEntity(this::tickEntity, entity);
                }
                catch (RuntimeException runtimeException) {
                    if (entity == this.botPlayer || entity.hasPassengerDeep(this.botPlayer)) {
                        throw runtimeException;
                    }
                    LOGGER.warn("Bot world: discarding entity {} after tick failure", entity.getType(), (Object)runtimeException);
                    entity.discard();
                }
            }
        });
        this.tickBlockEntities();
    }

    @Override
    public void addBlockBreakParticles(BlockPos pos, BlockState state) {
    }

    @Override
    public void setSpawnPoint(WorldProperties.SpawnPoint spawnPoint) {
        this.properties.setSpawnPoint(spawnPoint);
    }

    @Override
    public void sendPacket(Packet<?> packet) {
        this.networkHandler.sendPacket(packet);
    }

    public void setSpawnPos(BlockPos blockPos, float f) {
        this.setSpawnPoint(new WorldProperties.SpawnPoint(GlobalPos.create(this.getRegistryKey(), blockPos), f, 0.0f));
    }

    public List<PlayerEntity> getPlayers() {
        return this.players;
    }

    public void playSoundFromEntity(Entity entity, SoundEvent soundEvent, SoundCategory soundCategory, float f, float f2) {
    }

    @Override
    public WorldEnvironmentAttributeAccess getEnvironmentAttributes() {
        return this.environmentAttributes;
    }

    public synchronized void removeRenderListener(RenderListener renderListener) {
        if (__avt == 23070) {
            RenderListener[] renderListenerArray = this.renderListeners;
            for (int i = 0; i < renderListenerArray.length; ++i) {
                if (renderListenerArray[i] != renderListener) continue;
                if (renderListenerArray.length == 1) {
                    this.renderListeners = NO_LISTENERS;
                } else {
                    RenderListener[] renderListenerArray2 = new RenderListener[renderListenerArray.length - 1];
                    System.arraycopy(renderListenerArray, 0, renderListenerArray2, 0, i);
                    System.arraycopy(renderListenerArray, i + 1, renderListenerArray2, i, renderListenerArray.length - i - 1);
                    this.renderListeners = renderListenerArray2;
                }
                return;
            }
            return;
        }
        throw new IllegalStateException();
    }

    @Override
    public TickManager getTickManager() {
        return this.tickManager;
    }

    @Override
    public void syncWorldEvent(@Nullable Entity source, int eventId, BlockPos pos, int data) {
    }

    @Override
    public WorldProperties.SpawnPoint getSpawnPoint() {
        return this.properties.getSpawnPoint();
    }

    @Override
    public /* synthetic */ Chunk getChunk(int chunkX, int chunkZ) {
        return super.getChunk(chunkX, chunkZ);
    }

    @Override
    @Nullable
    public Entity getEntityById(int id) {
        return this.getEntityLookup().get(id);
    }

    public void putMapState(MapIdComponent mapIdComponent, MapState mapState) {
    }

    @Override
    public int getColor(BlockPos pos, ColorResolver colorResolver) {
        return colorResolver.getColor(this.getBiome(pos).value(), pos.getX(), pos.getZ());
    }

    public void removeEntity(int n, Entity.RemovalReason removalReason) {
        Entity entity = this.getEntityLookup().get(n);
        if (entity != null) {
            entity.setRemoved(removalReason);
            entity.onRemoved();
        }
    }

    private void tickPassenger(Entity entity, Entity entity2) {
        if (entity2.isRemoved() || entity2.getVehicle() != entity) {
            entity2.stopRiding();
        } else if (entity2 instanceof PlayerEntity || this.entityList.has(entity2)) {
            entity2.resetPosition();
            ++entity2.age;
            entity2.tickRiding();
            for (Entity entity3 : entity2.getPassengerList()) {
                this.tickPassenger(entity2, entity3);
            }
        }
    }

    public void setBotPlayer(@Nullable BotPlayer botPlayer) {
        this.botPlayer = botPlayer;
    }

    public /* synthetic */ WorldProperties getLevelProperties_R1() {
        return this.getLevelProperties();
    }

    private void tickTime() {
        this.levelProperties.setTime(this.levelProperties.getTime() + 1L);
        if (this.shouldTickTimeOfDay) {
            this.levelProperties.setTimeOfDay(this.levelProperties.getTimeOfDay() + 1L);
        }
    }

    public /* synthetic */ EnvironmentAttributeAccess getEnvironmentAttributes_R1() {
        return this.getEnvironmentAttributes();
    }

    public void putClientsideMapState(MapIdComponent mapIdComponent, MapState mapState) {
        this.mapStates.put(mapIdComponent, mapState);
    }

    @Override
    public boolean setBlockState(BlockPos pos, BlockState state, int flags, int maxUpdateDepth) {
        if (this.pendingUpdateManager.hasPendingSequence() && this.botPlayer != null) {
            BlockState blockState = this.getBlockState(pos);
            boolean bl = super.setBlockState(pos, state, flags, maxUpdateDepth);
            if (bl) {
                this.pendingUpdateManager.addPendingUpdate(pos, blockState, this.botPlayer);
            }
            return bl;
        }
        return super.setBlockState(pos, state, flags, maxUpdateDepth);
    }

    public void setSimulationDistance(int n) {
        this.simulationDistance = n;
    }

    public int getSimulationDistance() {
        return this.simulationDistance;
    }

    @Override
    public ClientWorld.Properties getLevelProperties() {
        return this.levelProperties;
    }

    public void addImportantParticle(ParticleEffect particleEffect, boolean bl, double range, double d2, double d3, double d4, double d5, double d6) {
    }

    public RenderListener[] getRenderListeners() {
        return this.renderListeners;
    }

    @Override
    public void addParticleClient(ParticleEffect parameters, double x, double y, double z, double velocityX, double velocityY, double velocityZ) {
    }

    public /* synthetic */ ChunkManager getChunkManager_R1() {
        return this.getChunkManager();
    }

    public void playSound(double range, double d2, double d3, SoundEvent soundEvent, SoundCategory soundCategory, float f, float f2, boolean bl) {
    }

    public /* synthetic */ Collection getEnderDragonParts_R1() {
        return this.getEnderDragonParts();
    }

    public Map<MapIdComponent, MapState> getMapStates() {
        return Map.copyOf(this.mapStates);
    }

    public int getEntitySetVersion() {
        return this.entitySetVersion;
    }

    public boolean hasEntity(Entity entity) {
        return this.entityList.has(entity);
    }

    @Override
    public void syncGlobalEvent(int eventId, BlockPos pos, int data) {
    }

    public WorldProperties.SpawnPoint method_8466() {
        return null;
    }

    @Override
    public RegistryEntry<Biome> getGeneratorStoredBiome(int biomeX, int biomeY, int biomeZ) {
        return this.getRegistryManager().getOrThrow(RegistryKeys.BIOME).getOrThrow(BiomeKeys.PLAINS);
    }

    public void runQueuedChunkUpdates() {
        Runnable runnable;
        int n = this.chunkUpdaters.size();
        int n2 = n < 1000 ? Math.max(10, n / 10) : n;
        for (int i = 0; i < n2 && (runnable = this.chunkUpdaters.poll()) != null; ++i) {
            runnable.run();
        }
    }

    public void disconnect() {
        this.networkHandler.getConnection().disconnect(Text.translatable("multiplayer.status.quitting"));
    }

    @Override
    public void updateListeners(BlockPos pos, BlockState oldState, BlockState newState, int flags) {
        for (RenderListener renderListener : this.renderListeners) {
            renderListener.onBlockChanged(pos);
        }
    }

    public void unloadBlockEntities(WorldChunk worldChunk) {
        worldChunk.clear();
        this.chunkManager.getLightingProvider().setColumnEnabled(worldChunk.getPos(), false);
        this.entityManager.stopTicking(worldChunk.getPos());
    }

    @Override
    public String asString() {
        return "Chunks[Bot] freeLookSetting: " + this.chunkManager.getDebugString() + " E: " + this.entityManager.getDebugString();
    }

    public BotPendingUpdateManager getPendingUpdateManager() {
        return this.pendingUpdateManager;
    }

    @Override
    public int getSeaLevel() {
        return this.seaLevel;
    }

    @Override
    public void createExplosion(@Nullable Entity entity, @Nullable DamageSource damageSource, @Nullable ExplosionBehavior behavior, double x, double y, double z, float power, boolean createFire, World.ExplosionSourceType explosionSourceType, ParticleEffect smallParticle, ParticleEffect largeParticle, WeightedPool<BlockParticleEffect> blockParticles, RegistryEntry<SoundEvent> soundEvent) {
    }

    @Override
    protected EntityLookup<Entity> getEntityLookup() {
        return this.entityManager.getLookup();
    }

    @Override
    public void setBlockBreakingInfo(int entityId, BlockPos pos, int progress) {
    }

    public void addImportantParticle(ParticleEffect particleEffect, double range, double d2, double d3, double d4, double d5, double d6) {
    }

    @Override
    public QueryableTickScheduler<Block> getBlockTickScheduler() {
        return EmptyTickSchedulers.getClientTickScheduler();
    }

    public BotWorld(BotPlayHandler botPlayHandler, ClientWorld.Properties properties, RegistryKey<World> registryKey, RegistryEntry<DimensionType> registryEntry, int n, int n2, boolean bl, long tracers, int n3) {
        super(properties, registryKey, botPlayHandler.getRegistryManager(), registryEntry, true, bl, tracers, 1000000);
        this.networkHandler = botPlayHandler;
        this.chunkManager = new BotChunkManager(this, n);
        this.tickManager = new TickManager();
        this.levelProperties = properties;
        this.seaLevel = n3;
        this.setSpawnPos(new BlockPos(8, 64, 8), 0.0f);
        this.simulationDistance = n2;
        this.calculateAmbientDarkness();
        this.initWeatherGradients();
    }

    @Override
    public void playSound(@Nullable Entity source, double x, double y, double z, RegistryEntry<SoundEvent> sound, SoundCategory category, float volume, float pitch, long seed) {
    }

    public void handlePlayerActionResponse(int n) {
        this.pendingUpdateManager.processPendingUpdates(n, this);
    }

    public void setTime(long tracers, long l2, boolean bl) {
        this.levelProperties.setTime(tracers);
        this.levelProperties.setTimeOfDay(l2);
        this.shouldTickTimeOfDay = bl;
    }

    @Override
    public void playSoundFromEntity(@Nullable Entity source, Entity entity, RegistryEntry<SoundEvent> sound, SoundCategory category, float volume, float pitch, long seed) {
    }

    public List<EnderDragonPart> getEnderDragonParts() {
        return this.enderDragonParts;
    }

    @Override
    public float getBrightness(Direction direction, boolean shaded) {
        if (!shaded) {
            return 1.0f;
        }
        return switch (direction) {
            default -> throw new MatchException(null, null);
            case Direction.DOWN -> 0.5f;
            case Direction.UP -> 1.0f;
            case Direction.NORTH, Direction.SOUTH -> 0.8f;
            case Direction.WEST, Direction.EAST -> 0.6f;
        };
    }

    public synchronized void addRenderListener(RenderListener renderListener) {
        if (__avt == 23070) {
            RenderListener[] renderListenerArray;
            for (RenderListener renderListener2 : renderListenerArray = this.renderListeners) {
                if (renderListener2 != renderListener) continue;
                return;
            }
            RenderListener[] renderListenerArray2 = Arrays.copyOf(renderListenerArray, renderListenerArray.length + 1);
            renderListenerArray2[renderListenerArray.length] = renderListener;
            this.renderListeners = renderListenerArray2;
            return;
        }
        throw new IllegalStateException();
    }

    @Override
    public boolean isChunkLoaded(int chunkX, int chunkZ) {
        return this.chunkManager != null && this.chunkManager.isChunkLoaded(chunkX, chunkZ);
    }

    @Override
    @Nullable
    public MapState getMapState(MapIdComponent id) {
        return this.mapStates.get(id);
    }

    @Override
    public FeatureSet getEnabledFeatures() {
        return this.networkHandler.getEnabledFeatures();
    }

    public void onChunkUnload(long tracers) {
        for (RenderListener renderListener : this.renderListeners) {
            renderListener.onSectionChanged(ChunkSectionPos.unpackX(tracers), ChunkSectionPos.unpackY(tracers), ChunkSectionPos.unpackZ(tracers));
        }
    }

    public void addEntity(Entity entity) {
        this.removeEntity(entity.getId(), Entity.RemovalReason.DISCARDED);
        this.entityManager.addEntity(entity);
    }

    public void tick(BooleanSupplier booleanSupplier) {
        this.getWorldBorder().tick();
        this.calculateAmbientDarkness();
        if (this.getTickManager().shouldTick()) {
            this.tickTime();
        }
        this.chunkManager.tick(booleanSupplier, true);
    }

    public void enqueueChunkUpdate(Runnable runnable) {
        this.chunkUpdaters.add(runnable);
    }

    @Override
    public WorldBorder getWorldBorder() {
        return this.worldBorder;
    }

    @Override
    public BrewingRecipeRegistry getBrewingRecipeRegistry() {
        return this.networkHandler.getBrewingRecipeRegistry();
    }

    @Override
    public Scoreboard getScoreboard() {
        return this.networkHandler.getScoreboard();
    }

    public MapIdComponent increaseAndGetMapId() {
        return new MapIdComponent(0);
    }

    public void processPendingUpdate(BlockPos blockPos, BlockState blockState, Vec3d vec3d) {
        BlockState blockState2 = this.getBlockState(blockPos);
        if (blockState2 != blockState) {
            this.setBlockState(blockPos, blockState, 19);
            BotPlayer botPlayer = this.botPlayer;
            if (botPlayer != null && this == botPlayer.getEntityWorld() && botPlayer.collidesWithStateAtPos(blockPos, blockState)) {
                botPlayer.updatePosition(vec3d.x, vec3d.y, vec3d.z);
            }
        }
    }

    public void handleBlockUpdate(BlockPos blockPos, BlockState blockState, int n) {
        if (!this.pendingUpdateManager.hasPendingUpdate(blockPos, blockState)) {
            super.setBlockState(blockPos, blockState, n, 512);
        }
    }

    @Override
    public void addParticleClient(ParticleEffect parameters, boolean force, boolean canSpawnOnMinimal, double x, double y, double z, double velocityX, double velocityY, double velocityZ) {
    }

    @Override
    public BotChunkManager getChunkManager() {
        return this.chunkManager;
    }

    public void putMapStates(Map<MapIdComponent, MapState> map) {
        this.mapStates.putAll(map);
    }

    public void tickEntity(Entity entity) {
        entity.resetPosition();
        ++entity.age;
        entity.tick();
        for (Entity entity2 : entity.getPassengerList()) {
            this.tickPassenger(entity, entity2);
        }
    }

    public Chunk handleBlockUpdate(int n, int n2) {
        return null;
    }

    public Iterable<Entity> getEntities() {
        return this.getEntityLookup().iterate();
    }

    public String toString() {
        return "BotLevel";
    }

    @Override
    public boolean shouldUpdatePostDeath(Entity entity) {
        BotPlayer botPlayer = this.botPlayer;
        return botPlayer != null && entity.getChunkPos().getChebyshevDistance(botPlayer.getChunkPos()) <= this.simulationDistance;
    }

    @Override
    public FuelRegistry getFuelRegistry() {
        return this.networkHandler.getFuelRegistry();
    }

    final class BotEntityHandler
    implements EntityHandler<Entity> {
        private static final int __avt = 23070;

        private static int __aetherealVaultGate() {
            return 23070;
        }

        @Override
        public void destroy(Entity entity) {
            if (__avt == 23070) {
                ++BotWorld.this.entitySetVersion;
                return;
            }
            throw new IllegalStateException();
        }

        @Override
        public void stopTracking(Entity entity) {
            entity.detach();
            if (entity instanceof PlayerEntity) {
                PlayerEntity playerEntity = (PlayerEntity)entity;
                BotWorld.this.players.remove(playerEntity);
            } else if (entity instanceof EnderDragonEntity) {
                EnderDragonEntity enderDragonEntity = (EnderDragonEntity)entity;
                BotWorld.this.enderDragonParts.removeAll(Arrays.asList(enderDragonEntity.getBodyParts()));
            }
        }

        @Override
        public void startTicking(Entity entity) {
            BotWorld.this.entityList.add(entity);
        }

        @Override
        public void stopTicking(Entity entity) {
            BotWorld.this.entityList.remove(entity);
        }

        @Override
        public void create(Entity entity) {
            if (__avt == 23070) {
                ++BotWorld.this.entitySetVersion;
                return;
            }
            throw new IllegalStateException();
        }

        @Override
        public /* synthetic */ void updateLoadStatus(Object entity) {
            this.updateLoadStatus((Entity)entity);
        }

        @Override
        public /* synthetic */ void stopTracking(Object entity) {
            this.stopTracking((Entity)entity);
        }

        @Override
        public /* synthetic */ void create(Object entity) {
            this.create((Entity)entity);
        }

        @Override
        public void updateLoadStatus(Entity entity) {
        }

        @Override
        public void startTracking(Entity entity) {
            if (entity instanceof PlayerEntity) {
                PlayerEntity playerEntity = (PlayerEntity)entity;
                BotWorld.this.players.add(playerEntity);
            } else if (entity instanceof EnderDragonEntity) {
                EnderDragonEntity enderDragonEntity = (EnderDragonEntity)entity;
                BotWorld.this.enderDragonParts.addAll(Arrays.asList(enderDragonEntity.getBodyParts()));
            }
        }

        private BotEntityHandler() {
        }

        @Override
        public /* synthetic */ void startTracking(Object entity) {
            this.startTracking((Entity)entity);
        }

        @Override
        public /* synthetic */ void stopTicking(Object entity) {
            this.stopTicking((Entity)entity);
        }

        @Override
        public /* synthetic */ void destroy(Object entity) {
            this.destroy((Entity)entity);
        }

        @Override
        public /* synthetic */ void startTicking(Object entity) {
            this.startTicking((Entity)entity);
        }
    }

    public static interface RenderListener {
        public void onBlockChanged(BlockPos var1);

        public void onChunkChanged(int var1, int var2);

        public void onSectionChanged(int var1, int var2, int var3);
    }
}

