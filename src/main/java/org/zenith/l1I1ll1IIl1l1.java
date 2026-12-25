package org.zenith;

import com.mojang.blaze3d.buffers.GpuBufferSlice;
import com.mojang.blaze3d.pipeline.RenderPipeline;
import com.mojang.blaze3d.systems.RenderPass;
import com.mojang.blaze3d.systems.RenderSystem;
import com.mojang.blaze3d.textures.FilterMode;
import com.mojang.blaze3d.textures.GpuTextureView;
import java.lang.runtime.ObjectMethods;
import java.util.IdentityHashMap;
import java.util.Map;
import java.util.Map.Entry;
import java.util.function.BooleanSupplier;
import java.util.function.Supplier;
import org.jetbrains.annotations.Nullable;

public final class l1I1ll1IIl1l1 {
   private static final Map<RenderPipeline, l1I1ll1IIl1l1.II1Il11l111II11IIl> YF = new IdentityHashMap<>();
   private static final Map<RenderPipeline, GpuBufferSlice> YG = new IdentityHashMap<>();
   private static final int __avt = __aetherealVaultGate();

   public static void II1Il11l111II11IIl(RenderPipeline var0, IllIIlIlIl1I1I111111IIlI11 var1, Runnable var2) {
      if (__avt == 23070) {
         II1Il11l111II11IIl(var0, var1, var2, null);
      } else {
         throw new IllegalStateException();
      }
   }

   public static void II1Il11l111II11IIl(@Nullable RenderPipeline var0, IllIIlIlIl1I1I111111IIlI11 var1, Runnable var2, @Nullable Supplier<GpuTextureView> var3) {
      if (__avt == 23070) {
         II1Il11l111II11IIl(var0, var1, var2, var3, null);
      } else {
         throw new IllegalStateException();
      }
   }

   private static int __aetherealVaultGate() {
      return 23070;
   }

   public static void l111Illl1I11I1I11ll1ll1I() {
      if (!YF.isEmpty()) {
         for (Entry var1 : YF.entrySet()) {
            l1I1ll1IIl1l1.II1Il11l111II11IIl var2 = (l1I1ll1IIl1l1.II1Il11l111II11IIl)var1.getValue();
            if (var2.active() != null && !var2.active().getAsBoolean()) {
               YG.remove(var1.getKey());
            } else {
               var2.ll1ll11ll1I11l1().run();
               GpuBufferSlice var3 = var2.I1lI11IIlllI().ll11IllllI1I1I1I1IIIlIl1Il();
               if (var3 != null) {
                  YG.put((RenderPipeline)var1.getKey(), var3);
               }
            }
         }
      }
   }

   public static void II1Il11l111II11IIl(
      @Nullable RenderPipeline var0, IllIIlIlIl1I1I111111IIlI11 var1, Runnable var2, @Nullable Supplier<GpuTextureView> var3, @Nullable BooleanSupplier var4
   ) {
      if (var0 != null) {
         YF.put(var0, new l1I1ll1IIl1l1.II1Il11l111II11IIl(var1, var2, var3, var4));
      }
   }

   private l1I1ll1IIl1l1() {
   }

   public static void l1I1IlllIlI(RenderPass var0, RenderPipeline var1) {
      GpuBufferSlice var2 = YG.get(var1);
      if (var2 != null) {
         var0.setUniform("ZenithData", var2);
      }

      l1I1ll1IIl1l1.II1Il11l111II11IIl var3 = YF.get(var1);
      if (var3 != null && var3.II1Il11l1lIlIIlIIl() != null && var1.getSamplers().contains("Sampler0")) {
         GpuTextureView var4 = var3.II1Il11l1lIlIIlIIl().get();
         if (var4 != null) {
            var0.bindTexture("Sampler0", var4, RenderSystem.getSamplerCache().get(FilterMode.LINEAR));
         }
      }
   }

   public static final class II1Il11l111II11IIl {
      private final IllIIlIlIl1I1I111111IIlI11 YH;
      private final Runnable YI;
      @Nullable
      private final Supplier<GpuTextureView> YJ;
      @Nullable
      private final BooleanSupplier YK;
      private static final int __avt = 23070;

      @Override
      public final int hashCode() {
         return java.util.Objects.hash(this.YH, this.YI, this.YJ, this.YK);
      }

      public IllIIlIlIl1I1I111111IIlI11 I1lI11IIlllI() {
         return this.YH;
      }

      public Runnable ll1ll11ll1I11l1() {
         return this.YI;
      }

      @Nullable
      public Supplier<GpuTextureView> II1Il11l1lIlIIlIIl() {
         return this.YJ;
      }

      private static int __aetherealVaultGate() {
         return 23070;
      }

      @Nullable
      public BooleanSupplier active() {
         return this.YK;
      }

      private II1Il11l111II11IIl(IllIIlIlIl1I1I111111IIlI11 var1, Runnable var2, @Nullable Supplier<GpuTextureView> var3, @Nullable BooleanSupplier var4) {
         this.YH = var1;
         this.YI = var2;
         this.YJ = var3;
         this.YK = var4;
      }

      @Override
      public final String toString() {
         return "II1Il11l111II11IIl[" + "program=" + this.YH + ", " + "refresh=" + this.YI + ", " + "texture=" + this.YJ + ", " + "active=" + this.YK + "]";
      }
   }
}
