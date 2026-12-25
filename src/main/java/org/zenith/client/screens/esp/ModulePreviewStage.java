package org.zenith.client.screens.esp;

import com.mojang.authlib.GameProfile;
import java.util.UUID;
import net.minecraft.client.network.OtherClientPlayerEntity;
import net.minecraft.client.render.entity.EntityRenderManager;
import net.minecraft.client.render.entity.state.EntityRenderState;
import net.minecraft.client.render.state.CameraRenderState;
import net.minecraft.client.util.math.MatrixStack;
import net.minecraft.client.world.ClientWorld;
import net.minecraft.entity.LivingEntity;
import net.minecraft.util.math.MathHelper;
import org.joml.Quaternionf;
import org.joml.Vector3f;
import org.zenith.RenderState;
import org.zenith.IIIlI1I1111l1I1IIll;
import org.zenith.Il1III11llIlIlIl1l1IlI1IIlI;
import org.zenith.Module;
import org.zenith.l1111IIIII1l;
import org.zenith.l11llIIll11l11I1IIllIll1;
import org.zenith.lIl1l1l1l1IIIlIl1lI11IlI11l;
import org.zenith.Globals;
import org.zenith.ll1111Il1l1l1lII111;
import org.zenith.client.modules.impl.render.AmbientParticles;
import org.zenith.client.modules.impl.render.BlockESP;
import org.zenith.client.modules.impl.render.Chams;
import org.zenith.client.modules.impl.render.EntityESP;
import org.zenith.client.modules.impl.render.FireWorkESP;
import org.zenith.client.modules.impl.render.HitParticles;
import org.zenith.client.modules.impl.render.TargetESP;
import org.zenith.client.modules.impl.render.TotemParticles;
import org.zenith.client.modules.impl.render.WorldVisuals;
import org.zenith.client.modules.impl.render.WorldWeather;
import org.zenith.client.modules.impl.render.shaderesp.II1Il11l111II11IIl;
import org.zenith.utility.render.display.base.Animation;
import org.zenith.utility.render.display.base.MojangApi;
import project.weye.metadata.Allow2Generation;
import project.weye.metadata.Allow2Generation.GenerationLevel;

@Allow2Generation(level = GenerationLevel.FAST)
public final class ModulePreviewStage implements Globals {
   private static final float PX_PER_BLOCK = 96.0F;
   private static final float ARRIVAL_SPIN = 28.0F;
   private ModulePreviewStage.Kind kind = ModulePreviewStage.Kind.MODEL;
   private Module owner;
   private boolean open;
   private OtherClientPlayerEntity dummy;
   private ClientWorld dummyWorld;
   private float modelYaw;
   private float modelPitch;
   private boolean draggingModel;
   private float arrival = 1.0F;
   private MojangApi bounds;
   private final SeasonPreview seasonPreview = new SeasonPreview();
   private final SeasonPreview weatherPreview = new SeasonPreview();
   private final SkyPreview skyPreview = new SkyPreview();
   private float dioramaYaw;
   private static final int __avt = 23070;

   public void onMouseReleased() {
      this.draggingModel = false;
      EntityESP.dm.lIIl1I11llI1llI();
   }

   public void hide() {
      this.open = false;
      this.bounds = null;
      this.draggingModel = false;
      II1Il11l111II11IIl.release();
      FireWorkESP.fH.I1IlllI1I1IIIIII111IIl11I1IIIl();
   }

   private void drawModel(Animation var1, float var2, float var3, float var4, float var5, float var6, float var7, LivingEntity var8) {
      Chams.aO = this.kind == ModulePreviewStage.Kind.CHAMS && this.isLive();
      boolean var9 = this.kind == ModulePreviewStage.Kind.WORLD_VISUALS && this.isLive();
      if (var9) {
         WorldVisuals var10 = WorldVisuals.mP;
         IIIlI1I1111l1I1IIll.lIIl11l111lIIl1ll(var10.Ill1lIIllIIl111I11l11II1(), 1.0F, 1.0F, 1.0F, var10.l1IIllII1III1IlII1l1llI1Il1());
      }

      float var28 = var8.bodyYaw;
      float var11 = var8.getYaw();
      float var12 = var8.getPitch();
      float var13 = var8.headYaw;
      float var14 = var8.lastHeadYaw;

      try {
         float var15 = 180.0F + var6;
         var8.bodyYaw = var15;
         var8.setYaw(var15);
         var8.setPitch(0.0F);
         var8.headYaw = var15;
         var8.lastHeadYaw = var15;
         Quaternionf var16 = new Quaternionf().rotateX(var7 * (float) (Math.PI / 180.0));
         Quaternionf var17 = new Quaternionf().rotateZ((float) Math.PI).mul(var16);
         float var18 = var8.getScale();
         Vector3f var19 = new Vector3f(0.0F, var8.getHeight() / 2.0F, 0.0F);
         float var20 = 96.0F / var18;
         MatrixStack var21 = l11llIIll11l11I1IIllIll1.l1I1IlllIlI(var1.getMatrices());
         var21.translate(var2 + var3 / 2.0F, var4, 50.0F);
         var21.scale(var20, var20, -var20);
         var21.translate(var19.x, var19.y, var19.z);
         var21.multiply(var17);
         Il1III11llIlIlIl1l1IlI1IIlI.flush();
         EntityRenderManager var22 = GC.getEntityRenderDispatcher();
         EntityRenderState var23 = var22.getAndUpdateRenderState(var8, 1.0F);
         var23.light = 15728880;
         var23.shadowPieces.clear();
         var23.outlineColor = 0;
         lIl1l1l1l1IIIlIl1lI11IlI11l.II1Il11l111II11IIl(var23);
         CameraRenderState var24 = lIl1l1l1l1IIIlIl1lI11IlI11l.lIIl1llIlI1I11Il1I1Illll(var8.getEntityPos());
         var24.orientation = var16.conjugate(new Quaternionf()).rotateY((float) Math.PI);
         lIl1l1l1l1IIIlIl1lI11IlI11l.II1Il11l111II11IIl(
            GC.getBufferBuilders().getEntityVertexConsumers(), var4x -> var22.render(var23, var24, 0.0, 0.0, 0.0, var21, var4x)
         );
         Il1III11llIlIlIl1l1IlI1IIlI.flush();
      } finally {
         var8.bodyYaw = var28;
         var8.setYaw(var11);
         var8.setPitch(var12);
         var8.headYaw = var13;
         var8.lastHeadYaw = var14;
         Chams.aO = false;
         if (var9) {
            IIIlI1I1111l1I1IIll.ll1I1I11IIl11I1lI1lll111II1I();
         }
      }
   }

   private static int weatherAccent() {
      l1111IIIII1l var0 = WorldWeather.mY.IlllIl11I1lI1I111();

      return switch (var0.ajm) {
         case 1 -> 8369392;
         case 2 -> 15397631;
         default -> 11055032;
      };
   }

   private static int __aetherealVaultGate() {
      return 23070;
   }

   public ModulePreviewStage.Kind kind() {
      if (__avt == 23070) {
         return this.kind;
      } else {
         throw new IllegalStateException();
      }
   }

   public boolean isLive() {
      return this.owner != null && this.owner.isEnabled();
   }

   public boolean onMouseClicked(double var1, double var3, ll1111Il1l1l1lII111 var5) {
      if (!this.open || this.bounds == null || !this.bounds.contains(var1, var3)) {
         return false;
      }

      if (this.kind == ModulePreviewStage.Kind.ENTITY && this.isLive() && EntityESP.dm.II1Il11l111II11IIl(var1, var3, var5)) {
         return true;
      }

      this.draggingModel = true;
      return true;
   }

   public boolean isOpen() {
      if (__avt == 23070) {
         return this.open;
      } else {
         throw new IllegalStateException();
      }
   }

   private void renderWorld(Animation var1, float var2, float var3, float var4, float var5, float var6, boolean var7) {
      switch (this.kind) {
         case WORLD_SEASONS:
            this.seasonPreview.render(var1, var2, var3, var4, var5, var6, this.arrival, this.dioramaYaw, var7);
            break;
         case WORLD_SKY:
            this.skyPreview.render(var1, var2, var3, var4, var5, var6, var7);
            break;
         default:
            this.weatherPreview.renderWeather(var1, var2, var3, var4, var5, var6, this.arrival, this.dioramaYaw, var7);
            if (var7) {
               PreviewChrome.chip(var1, var2 + 6.0F, var3 + 6.0F, weatherAccent(), this.weatherTitle(), PreviewChrome.clock(PreviewChrome.clockNow()), var6);
            }
      }
   }

   public void releaseModel() {
      this.dummy = null;
      this.dummyWorld = null;
   }

   public void render(Animation var1, int var2, int var3, float var4, float var5, float var6, float var7, float var8, float var9) {
      if (var8 <= 0.001F) {
         this.bounds = null;
      } else {
         this.bounds = this.open ? new MojangApi(var4, var5, var6, var7) : null;
         this.arrival = MathHelper.lerp(0.12F, this.arrival, 1.0F);
         if (this.arrival > 0.999F) {
            this.arrival = 1.0F;
         }

         boolean var10 = this.isLive();
         if (this.kind == ModulePreviewStage.Kind.WORLD_WEATHER
            || this.kind == ModulePreviewStage.Kind.WORLD_SEASONS
            || this.kind == ModulePreviewStage.Kind.WORLD_SKY) {
            var1.enableScissor(var4, var5, var4 + var6, var5 + var7);

            try {
               this.renderWorld(var1, var4, var5, var6, var7, var8, var10);
            } finally {
               var1.disableScissor();
            }

            RenderState.I1l11lllI1IIlI1IIIIl1llIIIll();
         } else if (this.kind != ModulePreviewStage.Kind.FIREWORK && this.kind != ModulePreviewStage.Kind.BLOCK) {
            LivingEntity var11 = this.previewEntity();
            if (var11 != null) {
               float var12 = var4 + var6 / 2.0F;
               float var13 = var5 + var7 / 2.0F + 8.0F;
               float var14 = var13 + 86.399994F;
               float var15 = var7 / 2.0F;
               float var16 = viewAngle(-this.modelYaw) + 28.0F * (1.0F - this.arrival);
               float var17 = viewAngle(-this.modelPitch);
               boolean var18 = this.open && var10 && this.kind == ModulePreviewStage.Kind.SHADER && var9 >= 0.995F;
               if (var18) {
                  II1Il11l111II11IIl.II1Il11l111II11IIl(var1, () -> this.drawModel(var1, var4, var6, var13, var15, var16, var17, var11));
               }

               var1.enableScissor(var4, var5, var4 + var6, var5 + var7);

               try {
                  RenderState.IIlIlll11I1III1IIlIl111111ll(1.0F, 1.0F, 1.0F, var8);

                  try {
                     this.drawModel(var1, var4, var6, var13, var15, var16, var17, var11);
                  } finally {
                     RenderState.IIlIlll11I1III1IIlIl111111ll(1.0F, 1.0F, 1.0F, 1.0F);
                  }

                  if (!var10) {
                     return;
                  }

                  if (this.kind == ModulePreviewStage.Kind.ENTITY) {
                     EntityESP.dm.II1Il11l111II11IIl(var1, var12, var14, 96.0F, var5 + var7 - 4.0F, "Player", var8, var2, var3);
                  } else if (this.kind == ModulePreviewStage.Kind.PARTICLES_AMBIENT) {
                     AmbientParticles.I1l11lI1lI1lllIll1IllI111IIl1.II1Il11l111II11IIl(var1, var12, var14, 96.0F, var8);
                  } else if (this.kind == ModulePreviewStage.Kind.PARTICLES_TOTEM) {
                     TotemParticles.lC.II1Il11l111II11IIl(var1, var12, var14, 96.0F, var8);
                  } else if (this.kind == ModulePreviewStage.Kind.PARTICLES_HIT) {
                     HitParticles.gJ.II1Il11l111II11IIl(var1, var12, var14, 96.0F, var8);
                  } else if (this.kind == ModulePreviewStage.Kind.WORLD_VISUALS) {
                     WorldVisuals.mP.II1Il11l111II11IIl(var1, var4, var5, var6, var7, var8);
                  } else if (this.kind == ModulePreviewStage.Kind.TARGET) {
                     TargetESP.kB.II1Il11l111II11IIl(var1, var12, var14, 96.0F, var8, var16, var17);
                  }
               } finally {
                  var1.disableScissor();
               }

               if (var18) {
                  II1Il11l111II11IIl.l1I1IlllIlI(var1, var4, var5, var6, var7, var8);
               }

               RenderState.I1l11lllI1IIlI1IIIIl1llIIIll();
            }
         } else if (var10) {
            var1.enableScissor(var4, var5, var4 + var6, var5 + var7);

            try {
               if (this.kind == ModulePreviewStage.Kind.FIREWORK) {
                  FireWorkESP.fH.IllI1l1l1(var1, var4, var5, var6, var7);
               } else {
                  BlockESP.o.IllI1l1l1(var1, var4 + var6 / 2.0F, var5 + var7 / 2.0F, 96.0F, var5 + var7 - 4.0F);
               }
            } finally {
               var1.disableScissor();
            }
         }
      }
   }

   private LivingEntity previewEntity() {
      if (GC.world == null) {
         return null;
      }

      if (this.dummy == null || this.dummyWorld != GC.world) {
         this.dummyWorld = GC.world;
         this.dummy = new OtherClientPlayerEntity(GC.world, new GameProfile(UUID.nameUUIDFromBytes("zenith-esp-preview".getBytes()), "Player"));
      }

      return this.dummy;
   }

   private static float viewAngle(float var0) {
      return (float)Math.atan(var0 / 40.0F) * 20.0F;
   }

   public void show(ModulePreviewStage.Kind var1, Module var2) {
      if (!this.open || this.kind != var1) {
         this.arrival = 0.0F;
         this.seasonPreview.reset();
         this.weatherPreview.reset();
         this.skyPreview.reset();
      }

      this.owner = var2;
      this.kind = var1;
      this.open = true;
      if (var1 != ModulePreviewStage.Kind.SHADER) {
         II1Il11l111II11IIl.release();
      }

      if (var1 != ModulePreviewStage.Kind.FIREWORK) {
         FireWorkESP.fH.I1IlllI1I1IIIIII111IIl11I1IIIl();
      }
   }

   private String weatherTitle() {
      String var1 = WorldWeather.mY.lIl1II1lIIIII11lI1l1I1lIllI();
      return PreviewChrome.translate(var1, var1);
   }

   public boolean onMouseDragged(double var1, double var3, double var5, double var7) {
      if (!this.open) {
         return false;
      } else if (this.kind == ModulePreviewStage.Kind.ENTITY && EntityESP.dm.IlIlII1l1lI1I1l1III1llllI1111(var1, var3)) {
         return true;
      } else if (!this.draggingModel) {
         return false;
      } else if (this.kind == ModulePreviewStage.Kind.WORLD_SKY) {
         float var9 = this.bounds != null ? this.bounds.width() : 128.0F;
         this.skyPreview.scrub((float)var5 / Math.max(1.0F, var9) * 12.0F);
         return true;
      } else if (this.kind != ModulePreviewStage.Kind.WORLD_SEASONS && this.kind != ModulePreviewStage.Kind.WORLD_WEATHER) {
         this.modelYaw += (float)var5 * 1.4F;
         this.modelPitch = MathHelper.clamp(this.modelPitch + (float)var7 * 1.4F, -55.0F, 55.0F);
         return true;
      } else {
         this.dioramaYaw += (float)var5 * 1.4F;
         return true;
      }
   }

   public enum Kind {
      MODEL,
      CHAMS,
      TARGET,
      SHADER,
      ENTITY,
      FIREWORK,
      BLOCK,
      WORLD_WEATHER,
      WORLD_VISUALS,
      WORLD_SEASONS,
      WORLD_SKY,
      PARTICLES_AMBIENT,
      PARTICLES_TOTEM,
      PARTICLES_HIT;

      private static final int __avt = __aetherealVaultGate();

      private static int __aetherealVaultGate() {
         return 23070;
      }

      private ModulePreviewStage.Kind[] rlaIle() {
         return null;
      }
   }
}
