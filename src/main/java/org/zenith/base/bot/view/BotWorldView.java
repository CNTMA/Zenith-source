package org.zenith.base.bot.view;

import com.mojang.blaze3d.buffers.GpuBuffer;
import com.mojang.blaze3d.buffers.GpuBufferSlice;
import com.mojang.blaze3d.systems.ProjectionType;
import com.mojang.blaze3d.systems.RenderSystem;
import com.mojang.blaze3d.textures.FilterMode;
import com.mojang.blaze3d.textures.GpuTextureView;
import java.lang.runtime.ObjectMethods;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Queue;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ConcurrentLinkedQueue;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicInteger;
import net.minecraft.block.Blocks;
import net.minecraft.block.entity.BlockEntity;
import net.minecraft.client.gl.Framebuffer;
import net.minecraft.client.gl.GlobalSettings;
import net.minecraft.client.gl.SimpleFramebuffer;
import net.minecraft.client.gl.DynamicUniforms.ChunkSectionsValue;
import net.minecraft.client.option.TextureFilteringMode;
import net.minecraft.client.render.BlockRenderLayer;
import net.minecraft.client.render.Camera;
import net.minecraft.client.render.OutlineVertexConsumerProvider;
import net.minecraft.client.render.RawProjectionMatrix;
import net.minecraft.client.render.WorldRenderer;
import net.minecraft.client.render.VertexConsumerProvider.Immediate;
import net.minecraft.client.render.block.entity.BlockEntityRenderManager;
import net.minecraft.client.render.block.entity.state.BlockEntityRenderState;
import net.minecraft.client.render.command.OrderedRenderCommandQueueImpl;
import net.minecraft.client.render.command.RenderDispatcher;
import net.minecraft.client.render.entity.EntityRenderManager;
import net.minecraft.client.render.entity.state.EntityRenderState;
import net.minecraft.client.render.model.BlockStateModel;
import net.minecraft.client.render.state.CameraRenderState;
import net.minecraft.client.texture.SpriteAtlasTexture;
import net.minecraft.client.util.math.MatrixStack;
import net.minecraft.entity.Entity;
import net.minecraft.entity.EntityType;
import net.minecraft.entity.LivingEntity;
import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.ChunkSectionPos;
import net.minecraft.util.math.ColorHelper;
import net.minecraft.util.math.MathHelper;
import net.minecraft.util.math.Vec3d;
import net.minecraft.world.attribute.EnvironmentAttributes;
import org.joml.Matrix4f;
import org.joml.Matrix4fStack;
import org.joml.Quaternionf;
import org.zenith.RenderState;
import org.zenith.IlI1I11I1II111;
import org.zenith.l1I1IlIlI11III1l111IllI11llIll;
import org.zenith.lIl1l1l1l1IIIlIl1lI11IlI11l;
import org.zenith.Globals;
import org.zenith.llII1lIlI1l11lIIlI11IllIlIII;
import org.zenith.base.bot.client.BotClient;
import org.zenith.base.bot.net.BotPlayHandler;
import org.zenith.base.bot.world.BotPlayer;
import org.zenith.base.bot.world.BotWorld;
import org.zenith.utility.mixin.accessors.MinecraftClientAccessor;

public final class BotWorldView implements BotWorld.RenderListener, Globals {
   private RawProjectionMatrix zenithProjection;
   private RawProjectionMatrix zenithHandProjection;
   private static final int RENDER_DISTANCE_CHUNKS = 5;
   private static final int VERTICAL_SECTION_RADIUS = 5;
   private static final int MAX_BUILDS_PER_FRAME = 8;
   private static final int MAX_PENDING_BUILDS = 32;
   private static final double ENTITY_RENDER_DISTANCE_SQ = 9216.0;
   private static final double BLOCK_ENTITY_RENDER_DISTANCE_SQ = 2304.0;
   private static final float FOV_DEGREES = 100.0F;
   private static final float HAND_FOV_DEGREES = 70.0F;
   private static final OutlineVertexConsumerProvider NO_OUTLINE = new OutlineVertexConsumerProvider();
   private static final Comparator<BotWorldView.Section> BY_SORT_KEY = (var0, var1) -> Double.compare(var0.sortKey, var1.sortKey);
   private final BotClient client;
   private final Map<Long, BotWorldView.Section> sections = new HashMap<>();
   private final Set<Long> dirty = ConcurrentHashMap.newKeySet();
   private final Queue<BotSectionMesher.MeshResult> uploads = new ConcurrentLinkedQueue<>();
   private final AtomicInteger pendingBuilds = new AtomicInteger();
   private final AtomicBoolean entitySnapshotScheduled = new AtomicBoolean();
   private volatile BotWorldView.EntitySnapshot entitySnapshot = BotWorldView.EntitySnapshot.EMPTY;
   private volatile boolean closed;
   private final OrderedRenderCommandQueueImpl commandQueue = new OrderedRenderCommandQueueImpl();
   private RenderDispatcher commandDispatcher;
   private boolean sectionsValid;
   private int lastCenterX;
   private int lastCenterY;
   private int lastCenterZ;
   private int lastMinSection;
   private int lastMaxSection;
   private final List<BotWorldView.Section> layerSections = new ArrayList<>();
   private final List<llII1lIlI1l11lIIlI11IllIlIII> layerMeshes = new ArrayList<>();
   private final List<ChunkSectionsValue> layerInfos = new ArrayList<>();
   private GlobalSettings globals;
   private final Map<EntityType<?>, Long> brokenEntityTypes = new HashMap<>();
   private static final long BROKEN_ENTITY_RETRY_MS = 5000L;
   private Object lastBlockModel;
   private final Camera camera = new Camera();
   private final BotLightmap lightmap = new BotLightmap();
   private final BotPlayerRenderer playerRenderer = new BotPlayerRenderer();
   private final BotHeldItemRenderer heldItem = new BotHeldItemRenderer();
   private final Matrix4f projection = new Matrix4f();
   private final Matrix4f handProjection = new Matrix4f();
   private final Matrix4f positionMatrix = new Matrix4f();
   private final Quaternionf rotationConjugate = new Quaternionf();
   private SimpleFramebuffer fbo;
   private BotWorld boundWorld;
   private boolean loggedRenderError;
   private volatile String lastError;
   private int lastEyeHeightAge = Integer.MIN_VALUE;
   private static final int __avt = __aetherealVaultGate();

   private static void discardResult(BotSectionMesher.MeshResult var0) {
      for (BotSectionMesher.LayerMesh var2 : var0.layers()) {
         var2.buffer().close();
         var2.allocator().close();
      }
   }

   private void renderEntities(BotWorld var1, BotPlayer var2, Vec3d var3, float var4) {
      EntityRenderManager var5 = GC.getEntityRenderDispatcher();
      var5.configure(this.camera, null);
      Immediate var6 = GC.getBufferBuilders().getEntityVertexConsumers();
      BotPlayHandler var7 = this.client.getPlayHandler();
      boolean var8 = GC.player == null;
      RenderDispatcher var9 = this.commandDispatcher(var6);
      CameraRenderState var10 = lIl1l1l1l1IIIlIl1lI11IlI11l.lIIl1llIlI1I11Il1I1Illll(var3);

      for (Entity var12 : this.entitySnapshot.entities()) {
         if (var12 != var2 && !var12.isRemoved() && var12.getEntityWorld() == var1) {
            Long var13 = this.brokenEntityTypes.get(var12.getType());
            if ((var13 == null || System.currentTimeMillis() >= var13) && !(var12.squaredDistanceTo(var3) > 9216.0)) {
               try {
                  MatrixStack var14 = new MatrixStack();
                  var14.multiplyPositionMatrix(this.positionMatrix);
                  if (var12 instanceof PlayerEntity var15) {
                     int var25 = WorldRenderer.getLightmapCoordinates(var1, var15.getBlockPos());
                     this.playerRenderer.submit(var15, var7, var3.x, var3.y, var3.z, var4, var14, this.commandQueue, var10, var25, true);
                  } else if (!var8 || !(var12 instanceof LivingEntity)) {
                     double var16 = MathHelper.lerp(var4, var12.lastRenderX, var12.getX());
                     double var18 = MathHelper.lerp(var4, var12.lastRenderY, var12.getY());
                     double var20 = MathHelper.lerp(var4, var12.lastRenderZ, var12.getZ());
                     EntityRenderState var22 = var5.getAndUpdateRenderState(var12, var4);
                     var22.outlineColor = 0;
                     var5.render(var22, var10, var16 - var3.x, var18 - var3.y, var20 - var3.z, var14, this.commandQueue);
                  }
               } catch (Throwable var24) {
                  this.commandQueue.clear();
                  this.brokenEntityTypes.put(var12.getType(), System.currentTimeMillis() + 5000L);
                  this.lastError = "entity: " + var24;
                  if (!this.loggedRenderError) {
                     this.loggedRenderError = true;
                     System.err.println("[BotWorldView] entity render failed for " + var12.getType() + ":");
                     var24.printStackTrace();
                  }
               }
            }
         }
      }

      try {
         var9.render();
      } catch (Throwable var23) {
         this.commandQueue.clear();
         this.lastError = "entity: " + var23;
      }

      var6.draw();
   }

   private void invalidateMeshesAfterResourceReload() {
      BlockStateModel var1 = GC.getBakedModelManager().getBlockModels().getModel(Blocks.STONE.getDefaultState());
      if (var1 != this.lastBlockModel) {
         if (this.lastBlockModel != null) {
            for (BotWorldView.Section var3 : this.sections.values()) {
               var3.closeBuffers();
            }

            this.sections.clear();
            this.sectionsValid = false;
            this.dirty.clear();
            this.drainUploadsDiscarding();
         }

         this.lastBlockModel = var1;
      }
   }

   private void updateCamera(BotWorld var1, BotPlayer var2, float var3) {
      boolean var4 = this.camera.getFocusedEntity() != var2;
      if (!var4 && var2.age != this.lastEyeHeightAge) {
         this.camera.updateEyeHeight();
         this.heldItem.tick(var2);
      }

      this.lastEyeHeightAge = var2.age;
      this.camera.update(var1, var2, false, false, var3);
      if (var4) {
         for (int var5 = 0; var5 < 24; var5++) {
            this.camera.updateEyeHeight();
         }

         this.camera.update(var1, var2, false, false, var3);
         this.heldItem.snap(var2);
      }
   }

   private void refreshSections(BotWorld var1, BotPlayer var2) {
      int var3 = ChunkSectionPos.getSectionCoord(MathHelper.floor(var2.getX()));
      int var4 = ChunkSectionPos.getSectionCoord(MathHelper.floor(var2.getEyeY()));
      int var5 = ChunkSectionPos.getSectionCoord(MathHelper.floor(var2.getZ()));
      int var6 = ChunkSectionPos.getSectionCoord(var1.getBottomY());
      int var7 = ChunkSectionPos.getSectionCoord(var1.getTopYInclusive());
      if (!this.sectionsValid
         || var3 != this.lastCenterX
         || var4 != this.lastCenterY
         || var5 != this.lastCenterZ
         || var6 != this.lastMinSection
         || var7 != this.lastMaxSection) {
         this.sectionsValid = true;
         this.lastCenterX = var3;
         this.lastCenterY = var4;
         this.lastCenterZ = var5;
         this.lastMinSection = var6;
         this.lastMaxSection = var7;
         this.sections
            .entrySet()
            .removeIf(
               var3x -> {
                  long var4x = var3x.getKey();
                  boolean var6x = Math.abs(ChunkSectionPos.unpackX(var4x) - var3) > 5
                     || Math.abs(ChunkSectionPos.unpackZ(var4x) - var5) > 5
                     || Math.abs(ChunkSectionPos.unpackY(var4x) - var4) > 5;
                  if (var6x) {
                     var3x.getValue().closeBuffers();
                  }

                  return var6x;
               }
            );

         for (int var8 = var3 - 5; var8 <= var3 + 5; var8++) {
            for (int var9 = var5 - 5; var9 <= var5 + 5; var9++) {
               int var10 = Math.max(var4 - 5, var6);
               int var11 = Math.min(var4 + 5, var7);

               for (int var12 = var10; var12 <= var11; var12++) {
                  long var13 = ChunkSectionPos.asLong(var8, var12, var9);
                  if (!this.sections.containsKey(var13)) {
                     this.sections.put(var13, new BotWorldView.Section(var13));
                     this.dirty.add(var13);
                  }
               }
            }
         }
      }
   }

   public BotWorldView(BotClient var1) {
      this.client = var1;
   }

   public boolean renderToFbo(int var1, int var2) {
      if (__avt != 23070) {
         throw new IllegalStateException();
      }

      BotWorld var3 = this.client.getWorld();
      BotPlayer var4 = this.client.getPlayer();
      if (var3 != null && var4 != null && this.client.isJoined() && var1 > 0 && var2 > 0) {
         this.bindWorld(var3);
         this.invalidateMeshesAfterResourceReload();
         this.drainUploads();
         this.refreshSections(var3, var4);
         this.scheduleBuilds(var3, var4);
         this.scheduleEntitySnapshot(var3);
         this.ensureFbo(var1, var2);
         if (this.fbo == null) {
            return false;
         }

         Matrix4fStack var5 = RenderSystem.getModelViewStack();
         RenderSystem.backupProjectionMatrix();
         var5.pushMatrix();
         var5.identity();
         int var6 = l1I1IlIlI11III1l111IllI11llIll.I1lIllI1lI1II11();
         int var7 = GC.getWindow().getFramebufferWidth();
         int var8 = GC.getWindow().getFramebufferHeight();
         Framebuffer var9 = GC.getFramebuffer();
         synchronized (this.client.getRenderStateLock()) {
            float var11 = this.client.getTickDelta();
            GpuBuffer var12 = RenderSystem.getGlobalSettingsUniform();

            try {
               this.updateCamera(var3, var4, var11);
               this.lightmap.update(var3);
               if (this.globals == null) {
                  this.globals = new GlobalSettings();
               }

               this.globals
                  .set(
                     var1,
                     var2,
                     (Double)GC.options.getGlintStrength().getValue(),
                     var3.getTime(),
                     GC.getRenderTickCounter(),
                     GC.options.getMenuBackgroundBlurrinessValue(),
                     this.camera,
                     GC.options.getTextureFiltering().getValue() == TextureFilteringMode.RGSS
                  );
               ((MinecraftClientAccessor)GC).zenith$setFramebuffer(this.fbo);
               float var13 = (float)var1 / var2;
               float var14 = 128.0F;
               this.projection.identity().perspective((float) (Math.PI * 5.0 / 9.0), var13, 0.05F, var14);
               this.positionMatrix.rotation(this.camera.getRotation().conjugate(this.rotationConjugate));
               if (this.zenithProjection == null) {
                  this.zenithProjection = new RawProjectionMatrix("zenith bot view");
               }

               RenderSystem.setProjectionMatrix(this.zenithProjection.set(this.projection), ProjectionType.PERSPECTIVE);
               float[] var15 = skyColor(var3, var4);
               IlI1I11I1II111.II1Il11l111II11IIl(this.fbo, ColorHelper.fromFloats(1.0F, var15[0], var15[1], var15[2]));
               Vec3d var16 = this.camera.getCameraPos();
               this.drawTerrainLayer(BlockRenderLayer.SOLID, var16, false);
               this.drawTerrainLayer(BlockRenderLayer.CUTOUT, var16, false);
               this.renderEntities(var3, var4, var16, var11);
               this.renderBlockEntities(var3, var16, var11);
               this.drawTerrainLayer(BlockRenderLayer.TRANSLUCENT, var16, true);
               this.drawTerrainLayer(BlockRenderLayer.TRIPWIRE, var16, true);
               this.renderHand(var3, var4, var11, var13, var14);
            } catch (Throwable var22) {
               this.lastError = var22.toString();
               if (!this.loggedRenderError) {
                  this.loggedRenderError = true;
                  System.err.println("[BotWorldView] render failed:");
                  var22.printStackTrace();
               }
            } finally {
               this.endCommandFrame();
               RenderSystem.setGlobalSettingsUniform(var12);
               ((MinecraftClientAccessor)GC).zenith$setFramebuffer(var9);
               RenderSystem.restoreProjectionMatrix();
               var5.popMatrix();
               this.restoreDispatchers();
               l1I1IlIlI11III1l111IllI11llIll.VoiceManager(var6);
            }

            return true;
         }
      } else {
         return false;
      }
   }

   private float[] renderToFbo(BotWorld var1, BotPlayer var2) {
      return null;
   }

   private RenderDispatcher commandDispatcher(Immediate var1) {
      if (this.commandDispatcher == null) {
         this.commandDispatcher = new RenderDispatcher(
            this.commandQueue, GC.getBlockRenderManager(), var1, GC.getAtlasManager(), NO_OUTLINE, var1, GC.textRenderer
         );
      }

      return this.commandDispatcher;
   }

   private void drainUploads() {
      BotSectionMesher.MeshResult var1;
      while ((var1 = this.uploads.poll()) != null) {
         BotWorldView.Section var2 = this.sections.get(var1.sectionPos());
         if (var2 == null) {
            discardResult(var1);
         } else {
            var2.building = false;
            var2.closeBuffers();
            var2.blockEntities = var1.blockEntities();

            for (BotSectionMesher.LayerMesh var4 : var1.layers()) {
               llII1lIlI1l11lIIlI11IllIlIII var5 = new llII1lIlI1l11lIIlI11IllIlIII("zenith bot section");
               var5.l1I1IlllIlI(var4.buffer());
               var4.allocator().close();
               var2.buffers.put(var4.layer(), var5);
            }
         }
      }
   }

   public String getDebugStatus() {
      int var1 = 0;

      for (BotWorldView.Section var3 : this.sections.values()) {
         if (!var3.buffers.isEmpty()) {
            var1++;
         }
      }

      StringBuilder var4 = new StringBuilder("mesh ")
         .append(var1)
         .append('/')
         .append(this.sections.size())
         .append(" | dirty ")
         .append(this.dirty.size())
         .append(" | pending ")
         .append(this.pendingBuilds.get());
      String var5 = this.lastError;
      if (var5 != null) {
         var4.append(" | err: ").append(var5);
      }

      return var4.toString();
   }

   @Override
   public void onChunkChanged(int var1, int var2) {
      BotWorld var3 = this.client.getWorld();
      if (var3 != null) {
         int var4 = ChunkSectionPos.getSectionCoord(var3.getBottomY());
         int var5 = ChunkSectionPos.getSectionCoord(var3.getTopYInclusive());

         for (int var6 = var4; var6 <= var5; var6++) {
            this.dirty.add(ChunkSectionPos.asLong(var1, var6, var2));
            this.dirty.add(ChunkSectionPos.asLong(var1 - 1, var6, var2));
            this.dirty.add(ChunkSectionPos.asLong(var1 + 1, var6, var2));
            this.dirty.add(ChunkSectionPos.asLong(var1, var6, var2 - 1));
            this.dirty.add(ChunkSectionPos.asLong(var1, var6, var2 + 1));
         }
      }
   }

   public GpuTextureView getColorAttachment() {
      if (__avt == 23070) {
         return IlI1I11I1II111.lIIl11l111lIIl1ll(this.fbo);
      } else {
         throw new IllegalStateException();
      }
   }

   private void bindWorld(BotWorld var1) {
      if (this.boundWorld != var1) {
         if (this.boundWorld != null) {
            this.boundWorld.removeRenderListener(this);
         }

         for (BotWorldView.Section var3 : this.sections.values()) {
            var3.closeBuffers();
         }

         this.sections.clear();
         this.sectionsValid = false;
         this.dirty.clear();
         this.drainUploadsDiscarding();
         this.closed = false;
         this.boundWorld = var1;
         var1.addRenderListener(this);
      }
   }

   public void close() {
      this.closed = true;

      for (BotWorldView.Section var2 : this.sections.values()) {
         var2.closeBuffers();
      }

      this.sections.clear();
      this.sectionsValid = false;
      this.dirty.clear();
      this.drainUploadsDiscarding();
      if (this.fbo != null) {
         this.fbo.delete();
         this.fbo = null;
      }

      this.lightmap.close();
      if (this.globals != null) {
         this.globals.close();
         this.globals = null;
      }

      if (this.zenithProjection != null) {
         this.zenithProjection.close();
         this.zenithProjection = null;
      }

      if (this.zenithHandProjection != null) {
         this.zenithHandProjection.close();
         this.zenithHandProjection = null;
      }

      if (this.commandDispatcher != null) {
         this.commandQueue.clear();
         this.commandDispatcher.endLayeredCustoms();
         this.commandDispatcher.close();
         this.commandDispatcher = null;
      }

      if (this.boundWorld != null) {
         this.boundWorld.removeRenderListener(this);
         this.boundWorld = null;
      }
   }

   private static float[] skyColor(BotWorld var0, BotPlayer var1) {
      float var2 = BotLightmap.getSkyBrightness(var0);

      int var3;
      try {
         var3 = (Integer)var0.getEnvironmentAttributes().getAttributeValue(EnvironmentAttributes.SKY_COLOR_VISUAL);
      } catch (Exception var5) {
         var3 = 7907327;
      }

      return new float[]{ColorHelper.getRed(var3) / 255.0F * var2, ColorHelper.getGreen(var3) / 255.0F * var2, ColorHelper.getBlue(var3) / 255.0F * var2};
   }

   private void endCommandFrame() {
      if (this.commandDispatcher != null) {
         this.commandQueue.clear();
         this.commandDispatcher.endLayeredCustoms();
         this.commandQueue.onNextFrame();
      }
   }

   private void renderBlockEntities(BotWorld var1, Vec3d var2, float var3) {
      BlockEntityRenderManager var4 = GC.getBlockEntityRenderDispatcher();
      var4.configure(this.camera);
      Immediate var5 = GC.getBufferBuilders().getEntityVertexConsumers();
      RenderDispatcher var6 = this.commandDispatcher(var5);
      CameraRenderState var7 = lIl1l1l1l1IIIlIl1lI11IlI11l.lIIl1llIlI1I11Il1I1Illll(var2);

      for (BotWorldView.Section var9 : this.sections.values()) {
         for (BlockEntity var11 : var9.blockEntities) {
            if (!var11.isRemoved() && var11.getWorld() == var1) {
               BlockPos var12 = var11.getPos();
               if (!(var12.getSquaredDistance(var2) > 2304.0)) {
                  try {
                     MatrixStack var13 = new MatrixStack();
                     var13.multiplyPositionMatrix(this.positionMatrix);
                     var13.push();
                     var13.translate(var12.getX() - var2.x, var12.getY() - var2.y, var12.getZ() - var2.z);
                     BlockEntityRenderState var14 = var4.getRenderState(var11, var3, null);
                     if (var14 != null) {
                        var4.render(var14, var13, this.commandQueue, var7);
                     }

                     var13.pop();
                  } catch (Throwable var16) {
                     this.commandQueue.clear();
                  }
               }
            }
         }
      }

      try {
         var6.render();
      } catch (Throwable var15) {
         this.commandQueue.clear();
      }

      var5.draw();
   }

   private void restoreDispatchers() {
      if (GC.world != null) {
         Camera var1 = GC.gameRenderer.getCamera();
         GC.getEntityRenderDispatcher().configure(var1, GC.targetedEntity);
         GC.getBlockEntityRenderDispatcher().configure(var1);
      }
   }

   private void scheduleEntitySnapshot(BotWorld var1) {
      BotWorldView.EntitySnapshot var2 = this.entitySnapshot;
      if (var2.world() != var1 || var2.version() != var1.getEntitySetVersion()) {
         if (this.entitySnapshotScheduled.compareAndSet(false, true)) {
            this.client.execute(() -> {
               try {
                  int var2x = var1.getEntitySetVersion();
                  ArrayList var3 = new ArrayList();

                  for (Entity var5 : var1.getEntities()) {
                     var3.add(var5);
                  }

                  this.entitySnapshot = new BotWorldView.EntitySnapshot(var1, var2x, var3);
               } catch (Throwable var9) {
               } finally {
                  this.entitySnapshotScheduled.set(false);
               }
            });
         }
      }
   }

   private void drawTerrainLayer(BlockRenderLayer var1, Vec3d var2, boolean var3) {
      double var4 = var2.x;
      double var6 = var2.y;
      double var8 = var2.z;
      List var10 = this.layerSections;
      var10.clear();

      for (BotWorldView.Section var12 : this.sections.values()) {
         if (var12.buffers.containsKey(var1)) {
            var12.sortKey = var12.squaredDistanceTo(var4, var6, var8);
            var10.add(var12);
         }
      }

      if (!var10.isEmpty()) {
         var10.sort(BY_SORT_KEY);
         if (var3) {
            Collections.reverse(var10);
         }

         GpuTextureView var19 = GC.getTextureManager().getTexture(SpriteAtlasTexture.BLOCK_ATLAS_TEXTURE).getGlTextureView();
         int var20 = var19.getWidth(0);
         int var13 = var19.getHeight(0);
         List var14 = this.layerMeshes;
         var14.clear();
         List var15 = this.layerInfos;
         var15.clear();

         for (BotWorldView.Section var17 : var10) {
            llII1lIlI1l11lIIlI11IllIlIII var18 = var17.buffers.get(var1);
            if (var18 != null) {
               var15.add(new ChunkSectionsValue(this.positionMatrix, var17.originX(), var17.originY(), var17.originZ(), 1.0F, var20, var13));
               var14.add(var18);
            }
         }

         GpuBufferSlice[] var21 = RenderSystem.getDynamicUniforms().writeChunkSections(var15.toArray(new ChunkSectionsValue[0]));
         llII1lIlI1l11lIIlI11IllIlIII.II1Il11l111II11IIl(
            var14, var21, var1.getPipeline(), this.fbo, var19, RenderSystem.getSamplerCache().get(FilterMode.LINEAR, true), this.lightmap.getGlTextureView()
         );
         var14.clear();
         var15.clear();
         var10.clear();
      }
   }

   private void scheduleBuilds(BotWorld var1, BotPlayer var2) {
      if (!this.dirty.isEmpty() && this.pendingBuilds.get() < 32) {
         ArrayList var3 = new ArrayList();

         for (Long var5 : this.dirty) {
            BotWorldView.Section var6 = this.sections.get(var5);
            if (var6 == null) {
               this.dirty.remove(var5);
            } else if (!var6.building) {
               var3.add(var6);
            }
         }

         if (!var3.isEmpty()) {
            double var15 = var2.getX();
            double var16 = var2.getY();
            double var8 = var2.getZ();

            for (BotWorldView.Section var11 : var3) {
               var11.sortKey = var11.squaredDistanceTo(var15, var16, var8);
            }

            var3.sort(BY_SORT_KEY);
            int var17 = 0;

            for (BotWorldView.Section var12 : var3) {
               if (var17 >= 8 || this.pendingBuilds.get() >= 32) {
                  break;
               }

               long var13 = var12.pos;
               if (this.dirty.remove(var13)) {
                  var12.building = true;
                  this.pendingBuilds.incrementAndGet();
                  var17++;
                  this.client.execute(() -> {
                     try {
                        if (this.closed) {
                           return;
                        }

                        this.uploads.add(BotSectionMesher.build(var1, var13));
                     } catch (Throwable var8x) {
                        this.lastError = "mesh: " + var8x;
                        this.uploads.add(new BotSectionMesher.MeshResult(var13, List.of(), List.of(), true));
                        this.dirty.add(var13);
                     } finally {
                        this.pendingBuilds.decrementAndGet();
                     }

                     if (this.closed) {
                        this.drainUploadsDiscarding();
                     }
                  });
               }
            }
         }
      }
   }

   private void drainUploadsDiscarding() {
      BotSectionMesher.MeshResult var1;
      while ((var1 = this.uploads.poll()) != null) {
         discardResult(var1);
      }
   }

   @Override
   public void onBlockChanged(BlockPos var1) {
      int var2 = ChunkSectionPos.getSectionCoord(var1.getX() - 1);
      int var3 = ChunkSectionPos.getSectionCoord(var1.getX() + 1);
      int var4 = ChunkSectionPos.getSectionCoord(var1.getY() - 1);
      int var5 = ChunkSectionPos.getSectionCoord(var1.getY() + 1);
      int var6 = ChunkSectionPos.getSectionCoord(var1.getZ() - 1);
      int var7 = ChunkSectionPos.getSectionCoord(var1.getZ() + 1);

      for (int var8 = var2; var8 <= var3; var8++) {
         for (int var9 = var4; var9 <= var5; var9++) {
            for (int var10 = var6; var10 <= var7; var10++) {
               this.dirty.add(ChunkSectionPos.asLong(var8, var9, var10));
            }
         }
      }
   }

   private void ensureFbo(int var1, int var2) {
      if (this.fbo == null || this.fbo.textureWidth != var1 || this.fbo.textureHeight != var2) {
         if (this.fbo != null) {
            this.fbo.delete();
         }

         this.fbo = IlI1I11I1II111.II1Il11l111II11IIl("zenith bot view", var1, var2, true);
      }
   }

   @Override
   public void onSectionChanged(int var1, int var2, int var3) {
      this.dirty.add(ChunkSectionPos.asLong(var1, var2, var3));
      this.dirty.add(ChunkSectionPos.asLong(var1 - 1, var2, var3));
      this.dirty.add(ChunkSectionPos.asLong(var1 + 1, var2, var3));
      this.dirty.add(ChunkSectionPos.asLong(var1, var2 - 1, var3));
      this.dirty.add(ChunkSectionPos.asLong(var1, var2 + 1, var3));
      this.dirty.add(ChunkSectionPos.asLong(var1, var2, var3 - 1));
      this.dirty.add(ChunkSectionPos.asLong(var1, var2, var3 + 1));
   }

   private static int __aetherealVaultGate() {
      return 23070;
   }

   private void renderHand(BotWorld var1, BotPlayer var2, float var3, float var4, float var5) {
      if (this.fbo.getDepthAttachment() != null) {
         RenderSystem.getDevice().createCommandEncoder().clearDepthTexture(this.fbo.getDepthAttachment(), 1.0);
      }

      this.handProjection.identity().perspective(1.2217305F, var4, 0.05F, var5);
      if (this.zenithHandProjection == null) {
         this.zenithHandProjection = new RawProjectionMatrix("zenith bot hand");
      }

      RenderSystem.setProjectionMatrix(this.zenithHandProjection.set(this.handProjection), ProjectionType.PERSPECTIVE);
      RenderState.II1Il11l111II11IIl(2, this.lightmap.getGlTextureView());

      try {
         Immediate var6 = GC.getBufferBuilders().getEntityVertexConsumers();
         MatrixStack var7 = new MatrixStack();
         int var8 = WorldRenderer.getLightmapCoordinates(var1, BlockPos.ofFloored(var2.getEyePos()));
         this.heldItem.render(var2, this.client.getPlayHandler(), var3, var7, this.commandQueue, var8);
         this.commandDispatcher(var6).render();
         var6.draw();
      } finally {
         RenderState.ll1I1l1IlIl1111l111l1111lIl(2);
      }
   }

   public static final class EntitySnapshot {
      private final BotWorld world;
      private final int version;
      private final List<Entity> entities;
      static final BotWorldView.EntitySnapshot EMPTY = new BotWorldView.EntitySnapshot(null, 0, List.of());
      private static final int __avt = __aetherealVaultGate();

      @Override
      public final String toString() {
         return "EntitySnapshot[" + "world=" + this.world + ", " + "version=" + this.version + ", " + "entities=" + this.entities + "]";
      }

      private EntitySnapshot(BotWorld var1, int var2, List<Entity> var3) {
         this.world = var1;
         this.version = var2;
         this.entities = var3;
      }

      @Override
      public final int hashCode() {
         return java.util.Objects.hash(this.world, this.version, this.entities);
      }

      private static int __aetherealVaultGate() {
         return 23070;
      }
   }

   public static final class Section {
      final long pos;
      final Map<BlockRenderLayer, llII1lIlI1l11lIIlI11IllIlIII> buffers = new HashMap<>();
      List<BlockEntity> blockEntities = List.of();
      boolean building;
      double sortKey;
      private static final int __avt = 23070;

      double squaredDistanceTo(double var1, double var3, double var5) {
         double var7 = this.originX() + 8.0 - var1;
         double var9 = this.originY() + 8.0 - var3;
         double var11 = this.originZ() + 8.0 - var5;
         return var7 * var7 + var9 * var9 + var11 * var11;
      }

      int originZ() {
         return ChunkSectionPos.unpackZ(this.pos) << 4;
      }

      int originX() {
         if (__avt == 23070) {
            return ChunkSectionPos.unpackX(this.pos) << 4;
         } else {
            throw new IllegalStateException();
         }
      }

      Section(long var1) {
         this.pos = var1;
      }

      private static int __aetherealVaultGate() {
         return 23070;
      }

      int originY() {
         if (__avt == 23070) {
            return ChunkSectionPos.unpackY(this.pos) << 4;
         } else {
            throw new IllegalStateException();
         }
      }

      void closeBuffers() {
         for (llII1lIlI1l11lIIlI11IllIlIII var2 : this.buffers.values()) {
            var2.close();
         }

         this.buffers.clear();
         this.blockEntities = List.of();
      }
   }
}
