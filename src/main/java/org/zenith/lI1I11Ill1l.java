package org.zenith;

import com.mojang.blaze3d.systems.GpuDevice;
import com.mojang.blaze3d.systems.RenderSystem;
import com.mojang.blaze3d.textures.GpuTextureView;
import com.mojang.blaze3d.textures.TextureFormat;
import java.nio.ByteBuffer;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.texture.AbstractTexture;
import net.minecraft.client.texture.NativeImage.Format;
import net.minecraft.util.Identifier;
import org.jetbrains.annotations.Nullable;
import org.lwjgl.system.MemoryUtil;

public final class lI1I11Ill1l extends AbstractTexture {
   public static final Identifier ahs = Identifier.of("zenith", "weather_cover");
   private static final Identifier aht = ahs.withPath(var0 -> "textures/effect/" + var0 + ".png");
   private static final lI1I11Ill1l ahu = new lI1I11Ill1l();
   private static boolean IIIl1Il11lII11I;
   private int I11I1llI1Ill1lIII1;
   private ByteBuffer ahv;
   private II1IIll1IlI1llII1lIlI1I1 ahw;
   private long ahx;
   private int ahy;
   private int ahz;
   private boolean l1lIllIIllI;
   private int IlIlIIlIll1lllIll1I11;
   private int I1Il11lllIIll1llI;
   private static final int __avt = __aetherealVaultGate();

   private lI1I11Ill1l() {
   }

   public static int originZ() {
      return ahu.I1Il11lllIIll1llI;
   }

   public GpuTextureView getGlTextureView() {
      if (this.glTextureView == null) {
         this.ensure(Math.max(1, this.I11I1llI1Ill1lIII1));
      }

      return this.glTextureView;
   }

   public static int IlI1II1III1I() {
      return ahu.I11I1llI1Ill1lIII1;
   }

   private void IllI1l1l1(@Nullable II1IIll1IlI1llII1lIlI1I1 var1) {
      if (var1 == null) {
         this.l1lIllIIllI = false;
         this.ensure(1);
      } else {
         int var2 = var1.llI1lIllIl1Il1l1I1lIIl1Il() * 2 + 1;
         this.ensure(var2);
         if (var1 == this.ahw && var1.lI11lIlllIIlIIl1IlIll1II1() == this.ahx && var1.l1I1I1I1l11() == this.ahy && var1.I1l1l1l1llI() == this.ahz) {
            this.l1lIllIIllI = true;
         } else {
            this.ahv.clear();
            var1.l1I1IlllIlI(this.ahv);
            this.ahv.flip();
            RenderSystem.getDevice()
               .createCommandEncoder()
               .writeToTexture(this.glTexture, this.ahv, Format.RGBA, 0, 0, 0, 0, this.I11I1llI1Ill1lIII1, this.I11I1llI1Ill1lIII1);
            this.ahw = var1;
            this.ahx = var1.lI11lIlllIIlIIl1IlIll1II1();
            this.ahy = var1.l1I1I1I1l11();
            this.ahz = var1.I1l1l1l1llI();
            this.IlIlIIlIll1lllIll1I11 = var1.l1I1I1I1l11() - var1.llI1lIllIl1Il1l1I1lIIl1Il();
            this.I1Il11lllIIll1llI = var1.I1l1l1l1llI() - var1.llI1lIllIl1Il1l1I1lIIl1Il();
            this.l1lIllIIllI = true;
         }
      }
   }

   public static int originX() {
      return ahu.IlIlIIlIll1lllIll1I11;
   }

   public static void I1111lII1l1III1l() {
      if (__avt == 23070) {
         if (!IIIl1Il11lII11I) {
            MinecraftClient var0 = MinecraftClient.getInstance();
            if (var0 != null && var0.getTextureManager() != null) {
               var0.getTextureManager().registerTexture(aht, ahu);
               IIIl1Il11lII11I = true;
            }
         }
      } else {
         throw new IllegalStateException();
      }
   }

   public void close() {
      super.close();
      this.ahw = null;
      this.l1lIllIIllI = false;
   }

   public static void l1I1IlllIlI(@Nullable II1IIll1IlI1llII1lIlI1I1 var0) {
      if (__avt == 23070) {
         ahu.IllI1l1l1(var0);
      } else {
         throw new IllegalStateException();
      }
   }

   public static boolean llllll1I1II1ll11I11l1l() {
      return ahu.l1lIllIIllI;
   }

   private void ensure(int var1) {
      if (this.glTexture == null || this.I11I1llI1Ill1lIII1 != var1) {
         super.close();
         if (this.ahv != null) {
            MemoryUtil.memFree(this.ahv);
         }

         GpuDevice var2 = RenderSystem.getDevice();
         this.glTexture = var2.createTexture("zenith weather cover", 5, TextureFormat.RGBA8, var1, var1, 1, 1);
         this.glTextureView = var2.createTextureView(this.glTexture);
         this.I11I1llI1Ill1lIII1 = var1;
         this.ahv = MemoryUtil.memAlloc(var1 * var1 * 4);
         MemoryUtil.memSet(this.ahv, 0);
         var2.createCommandEncoder().writeToTexture(this.glTexture, this.ahv, Format.RGBA, 0, 0, 0, 0, var1, var1);
         this.ahw = null;
      }
   }

   public static boolean l1I1IlllIlI() {
      return false;
   }

   private static int __aetherealVaultGate() {
      return 23070;
   }
}
