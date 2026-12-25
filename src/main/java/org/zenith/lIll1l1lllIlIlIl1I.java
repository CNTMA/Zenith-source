package org.zenith;

import com.darkmagician6.eventapi.EventManager;
import com.darkmagician6.eventapi.EventTarget;
import java.util.ArrayList;
import java.util.IdentityHashMap;
import java.util.List;
import java.util.Map;
import net.fabricmc.fabric.api.client.event.lifecycle.v1.ClientTickEvents;
import net.fabricmc.fabric.api.client.event.lifecycle.v1.ClientTickEvents.EndTick;
import net.minecraft.block.BlockState;
import net.minecraft.block.Blocks;
import net.minecraft.block.RespawnAnchorBlock;
import net.minecraft.client.render.OverlayTexture;
import net.minecraft.client.render.WorldRenderer;
import net.minecraft.client.render.VertexConsumerProvider.Immediate;
import net.minecraft.client.render.command.OrderedRenderCommandQueue;
import net.minecraft.client.render.entity.state.EndCrystalEntityRenderState;
import net.minecraft.client.util.math.MatrixStack;
import net.minecraft.client.util.math.MatrixStack.Entry;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.ChunkPos;
import net.minecraft.util.math.RotationAxis;
import net.minecraft.util.math.Vec3d;
import net.minecraft.world.chunk.ChunkSection;
import net.minecraft.world.chunk.ChunkStatus;
import net.minecraft.world.chunk.WorldChunk;
import org.joml.Matrix3f;

public final class lIll1l1lllIlIlIl1I implements Globals {
   private static final int I1I1lll1Il11lIll1II1I1I = -1;
   private static final int Il1IIl11IIl1lll = 6;
   private static final double Illllll11IlI1IlII1Il = 9216.0;
   private static final float IIl11I1lIII1I = 2.0F;
   private static final float IIIIlI1llI11lIIll1IIl1IlIII = 6.2F;
   private static volatile boolean IlII1II111III;
   private static final List<BlockPos> IlIllI1llll = new ArrayList<>();
   private static final Map<lIIIIIll1I1I1I, int[]> lIlI1I11IIIll11lII11lI = new IdentityHashMap<>();
   private int llllIlI1I;
   private static final int __avt = __aetherealVaultGate();

   private static WardrobeItem IllI1l1l1(WardrobeSlot var0) {
      if (__avt == 23070) {
         WardrobeManager var1 = WardrobeManager.l1llI1II111();
         return var1 != null && var1.showSelf.isEnabled() ? var1.II1Il11l111II11IIl(var0) : null;
      } else {
         throw new IllegalStateException();
      }
   }

   public static boolean II1Il11l111II11IIl(BlockState var0) {
      if (__avt != 23070) {
         throw new IllegalStateException();
      } else {
         return IlII1II111III && var0.isOf(Blocks.RESPAWN_ANCHOR);
      }
   }

   private static int __aetherealVaultGate() {
      return 23070;
   }

   private static int[] l1I1IlllIlI(lIIIIIll1I1I1I var0) {
      return lIlI1I11IIIll11lII11lI.computeIfAbsent(var0, var1 -> {
         ArrayList var2 = new ArrayList();

         for (int var3 = 0; var3 < var0.I1I1I1ll1lII11llI1I1.length; var3++) {
            if (var0.I1I1I1ll1lII11llI1I1[var3].startsWith("charge")) {
               var2.add(var3);
            }
         }

         return var2.stream().mapToInt(Integer::intValue).toArray();
      });
   }

   public static boolean II1Il11l111II11IIl(EndCrystalEntityRenderState var0, MatrixStack var1, OrderedRenderCommandQueue var2) {
      WardrobeItem var3 = IllI1l1l1(WardrobeSlot.II111lIIIll1l1III11ll1IIl);
      lIIIIIll1I1I1I var4 = lIIl11l111lIIl1ll(var3);
      if (var4 == null) {
         return false;
      }

      float var5 = var0.age / 20.0F;
      int var6 = (int)(Double.doubleToLongBits(var0.x * 31.0 + var0.z) ^ Double.doubleToLongBits(var0.y));
      I1l1I11I1111l11IIl1II.II1Il11l111II11IIl var7 = I1l1I11I1111l11IIl1II.II1Il11l111II11IIl(var6, var3, false);
      var7.l1l1IlII1lI11IIlII1llIIl1I1l.II1Il11l111II11IIl(var4, "idle", var5);
      float[] var8 = var7.l1IIIIlII1111IIIIllllI1IIlII.II1Il11l111II11IIl(var4, var7.l1l1IlII1lI11IIlII1llIIl1I1l, var5, null);
      var1.push();

      try {
         var1.translate(0.0F, 0.5F, 0.0F);
         var1.scale(0.5F, 0.5F, 0.5F);
         var1.translate(0.0F, 0.775F, 0.0F);
         var1.multiply(RotationAxis.POSITIVE_X.rotationDegrees(180.0F));
         var1.scale(2.0F, 2.0F, 2.0F);
         llIll1lI1llIIIlIII1I.II1Il11l111II11IIl(
            var4, var8, 6, var1, var2, var0.light, OverlayTexture.DEFAULT_UV, true, var3.IlII1llll1lll11lIl1().lIllIIIllIlII1ll1I1llI(), -1
         );
      } finally {
         var1.pop();
      }

      return true;
   }

   private static lIIIIIll1I1I1I lIIl11l111lIIl1ll(WardrobeItem var0) {
      WardrobeManager var1 = WardrobeManager.l1llI1II111();
      return var0 != null && var1 != null ? var1.lll11lI1I1I().lIIl11l111lIIl1ll(var0) : null;
   }

   @EventTarget
   public void onRender3D(Render3DEvent var1) {
      if (IlII1II111III && !IlIllI1llll.isEmpty() && GC.world != null) {
         WardrobeItem var2 = IllI1l1l1(WardrobeSlot.IIlIIllIl11);
         lIIIIIll1I1I1I var3 = lIIl11l111lIIl1ll(var2);
         if (var3 != null) {
            Vec3d var4 = GC.gameRenderer.getCamera().getCameraPos();
            float var5 = ((float)GC.world.getTime() + var1.I1l1I1I11Il1IllIl1()) / 20.0F;
            int[] var6 = l1I1IlllIlI(var3);
            Immediate var7 = GC.getBufferBuilders().getEntityVertexConsumers();
            Entry var8 = var1.IIlIIl1I111lIl11l().peek();
            Matrix3f var9 = new Matrix3f(var8.getPositionMatrix());
            boolean var10 = false;

            for (BlockPos var12 : IlIllI1llll) {
               double var13 = var12.getX() + 0.5 - var4.x;
               double var15 = var12.getY() + 0.5 - var4.y;
               double var17 = var12.getZ() + 0.5 - var4.z;
               if (!(var13 * var13 + var15 * var15 + var17 * var17 > 9216.0)) {
                  BlockState var19 = GC.world.getBlockState(var12);
                  if (var19.isOf(Blocks.RESPAWN_ANCHOR)) {
                     I1l1I11I1111l11IIl1II.II1Il11l111II11IIl var20 = I1l1I11I1111l11IIl1II.II1Il11l111II11IIl(var12.hashCode(), var2, false);
                     var20.l1l1IlII1lI11IIlII1llIIl1I1l.II1Il11l111II11IIl(var3, "idle", var5);
                     float[] var21 = var20.l1IIIIlII1111IIIIllllI1IIlII.II1Il11l111II11IIl(var3, var20.l1l1IlII1lI11IIlII1llIIl1I1l, var5, null);
                     int var22 = (Integer)var19.get(RespawnAnchorBlock.CHARGES);

                     for (int var23 = var22; var23 < var6.length; var23++) {
                        int var24 = var6[var23] * 9;
                        var21[var24 + 6] = 0.0F;
                        var21[var24 + 7] = 0.0F;
                        var21[var24 + 8] = 0.0F;
                     }

                     int var25 = WorldRenderer.getLightmapCoordinates(GC.world, var12.up());
                     MatrixStack var26 = new MatrixStack();
                     var26.peek().getPositionMatrix().set(var8.getPositionMatrix());
                     var26.peek().getNormalMatrix().set(var9);
                     var26.translate(var13, var15, var17);
                     var26.multiply(RotationAxis.POSITIVE_X.rotationDegrees(180.0F));
                     llIll1lI1llIIIlIII1I.II1Il11l111II11IIl(
                        var3, var21, 6, var26, var7, var25, OverlayTexture.DEFAULT_UV, true, var2.IlII1llll1lll11lIl1().lIllIIIllIlII1ll1I1llI(), -1
                     );
                     var10 = true;
                  }
               }
            }

            if (var10) {
               var7.draw();
            }
         }
      }
   }

   private static void llII1lI1I1l(int var0) {
      IlIllI1llll.clear();
      if (GC.world != null && GC.player != null) {
         ChunkPos var1 = GC.player.getChunkPos();

         for (int var2 = var1.x - var0; var2 <= var1.x + var0; var2++) {
            for (int var3 = var1.z - var0; var3 <= var1.z + var0; var3++) {
               WorldChunk var4 = GC.world.getChunkManager().getChunk(var2, var3, ChunkStatus.FULL, false);
               if (var4 != null) {
                  ChunkSection[] var5 = var4.getSectionArray();

                  for (int var6 = 0; var6 < var5.length; var6++) {
                     ChunkSection var7 = var5[var6];
                     if (var7 != null && !var7.isEmpty() && var7.hasAny(var0x -> var0x.isOf(Blocks.RESPAWN_ANCHOR))) {
                        int var8 = var4.sectionIndexToCoord(var6) << 4;

                        for (int var9 = 0; var9 < 16; var9++) {
                           for (int var10 = 0; var10 < 16; var10++) {
                              for (int var11 = 0; var11 < 16; var11++) {
                                 if (var7.getBlockState(var11, var9, var10).isOf(Blocks.RESPAWN_ANCHOR)) {
                                    IlIllI1llll.add(new BlockPos((var2 << 4) + var11, var8 + var9, (var3 << 4) + var10));
                                 }
                              }
                           }
                        }
                     }
                  }
               }
            }
         }
      }
   }

   private static void rebuild() {
      if (GC.worldRenderer != null && GC.world != null) {
         for (BlockPos var1 : IlIllI1llll) {
            GC.worldRenderer.scheduleBlockRenders(var1.getX(), var1.getY(), var1.getZ(), var1.getX(), var1.getY(), var1.getZ());
         }
      }
   }

   private void tick() {
      boolean var1 = GC.world != null && GC.player != null && lIIl11l111lIIl1ll(IllI1l1l1(WardrobeSlot.IIlIIllIl11)) != null;
      if (!var1) {
         if (IlII1II111III) {
            IlII1II111III = false;
            if (GC.world != null && GC.player != null) {
               llII1lI1I1l(Math.max(6, GC.options.getClampedViewDistance() + 1));
            }

            rebuild();
         }

         IlIllI1llll.clear();
      } else if (!IlII1II111III) {
         IlII1II111III = true;
         llII1lI1I1l(6);
         rebuild();
         this.llllIlI1I = 0;
      } else {
         if (++this.llllIlI1I >= 5) {
            this.llllIlI1I = 0;
            llII1lI1I1l(6);
         }
      }
   }

   public lIll1l1lllIlIlIl1I() {
      EventManager.register(this);
      ClientTickEvents.END_CLIENT_TICK.register((EndTick)var1 -> this.tick());
   }
}
