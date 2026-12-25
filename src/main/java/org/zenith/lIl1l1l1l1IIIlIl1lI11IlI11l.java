package org.zenith;

import com.mojang.blaze3d.systems.ProjectionType;
import com.mojang.blaze3d.systems.RenderSystem;
import java.util.function.Consumer;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.gl.Framebuffer;
import net.minecraft.client.render.OutlineVertexConsumerProvider;
import net.minecraft.client.render.DiffuseLighting.Type;
import net.minecraft.client.render.VertexConsumerProvider.Immediate;
import net.minecraft.client.render.command.OrderedRenderCommandQueue;
import net.minecraft.client.render.command.OrderedRenderCommandQueueImpl;
import net.minecraft.client.render.command.RenderDispatcher;
import net.minecraft.client.render.entity.EntityRenderer;
import net.minecraft.client.render.entity.state.BipedEntityRenderState;
import net.minecraft.client.render.entity.state.EntityRenderState;
import net.minecraft.client.render.entity.state.LivingEntityRenderState;
import net.minecraft.client.render.state.CameraRenderState;
import net.minecraft.client.util.math.MatrixStack;
import net.minecraft.item.ItemStack;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.Vec3d;

public final class lIl1l1l1l1IIIlIl1lI11IlI11l {
   private static final OutlineVertexConsumerProvider Xx = new OutlineVertexConsumerProvider();
   private static boolean Xy;
   private static final int __avt = __aetherealVaultGate();

   public static void II1Il11l111II11IIl(Immediate var0, Consumer<OrderedRenderCommandQueue> var1) {
      MinecraftClient var2 = MinecraftClient.getInstance();
      boolean var3 = l1I1IlIlI11III1l111IllI11llIll.llI11l1I11l1IlI1lI() && !Xy;
      if (var3) {
         Animation(var2);
      }

      try {
         OrderedRenderCommandQueueImpl var4 = new OrderedRenderCommandQueueImpl();
         RenderDispatcher var5 = new RenderDispatcher(var4, var2.getBlockRenderManager(), var0, var2.getAtlasManager(), Xx, var0, var2.textRenderer);

         try {
            var1.accept(var4);
            var5.render();
         } catch (Throwable var13) {
            try {
               var5.close();
            } catch (Throwable var12) {
               var13.addSuppressed(var12);
            }

            throw var13;
         }

         var5.close();
         var0.draw();
      } finally {
         if (var3) {
            Ill111IlI11l(var2);
         }

         RenderState.I1l11lllI1IIlI1IIIIl1llIIIll();
      }
   }

   private static void Ill111IlI11l(MinecraftClient var0) {
      var0.gameRenderer.getDiffuseLighting().setShaderLights(Type.ITEMS_3D);
      RenderSystem.getModelViewStack().popMatrix();
      RenderSystem.restoreProjectionMatrix();
   }

   public static void I1IllII11IlIlIlI() {
      if (__avt == 23070) {
         if (Xy) {
            Xy = false;
            Ill111IlI11l(MinecraftClient.getInstance());
         }
      } else {
         throw new IllegalStateException();
      }
   }

   private lIl1l1l1l1IIIlIl1lI11IlI11l() {
   }

   public static CameraRenderState lIIl1llIlI1I11Il1I1Illll(Vec3d var0) {
      CameraRenderState var1 = new CameraRenderState();
      var1.pos = var0;
      var1.entityPos = var0;
      var1.blockPos = BlockPos.ofFloored(var0);
      var1.initialized = true;
      return var1;
   }

   public static void II1Il11l111II11IIl(EntityRenderState var0) {
      if (var0 instanceof BipedEntityRenderState var1) {
         var1.equippedHeadStack = ItemStack.EMPTY;
         var1.equippedChestStack = ItemStack.EMPTY;
         var1.equippedLegsStack = ItemStack.EMPTY;
         var1.equippedFeetStack = ItemStack.EMPTY;
      }

      if (var0 instanceof LivingEntityRenderState var2) {
         var2.headItemRenderState.clear();
         var2.wearingSkullType = null;
      }
   }

   public static void I11l1I1II1I11lIl1IllII1IIll() {
      if (__avt == 23070) {
         if (!Xy && l1I1IlIlI11III1l111IllI11llIll.llI11l1I11l1IlI1lI()) {
            Animation(MinecraftClient.getInstance());
            Xy = true;
         }
      } else {
         throw new IllegalStateException();
      }
   }

   private static int __aetherealVaultGate() {
      return 23070;
   }

   public static <S extends EntityRenderState> void II1Il11l111II11IIl(
      EntityRenderer<?, S> var0, S var1, MatrixStack var2, Immediate var3, CameraRenderState var4
   ) {
      II1Il11l111II11IIl(var3, var4x -> var0.render(var1, var2, var4x, var4));
   }

   private static void Animation(MinecraftClient var0) {
      RenderSystem.backupProjectionMatrix();
      RenderSystem.setProjectionMatrix(l1I1IlIlI11III1l111IllI11llIll.ll1l1l111I11IlI1lI11I111l(), ProjectionType.ORTHOGRAPHIC);
      RenderSystem.getModelViewStack().pushMatrix().set(l1I1IlIlI11III1l111IllI11llIll.YA);
      var0.gameRenderer.getDiffuseLighting().setShaderLights(Type.ENTITY_IN_UI);
      Framebuffer var1 = var0.getFramebuffer();
      if (var1.getDepthAttachment() != null) {
         RenderSystem.getDevice().createCommandEncoder().clearDepthTexture(var1.getDepthAttachment(), 1.0);
      }
   }
}
