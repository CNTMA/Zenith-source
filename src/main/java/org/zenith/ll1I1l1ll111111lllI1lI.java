package org.zenith;

import com.mojang.blaze3d.systems.RenderSystem;
import com.mojang.blaze3d.textures.GpuTexture;
import net.minecraft.block.MapColor;
import net.minecraft.client.texture.NativeImage;
import net.minecraft.client.texture.NativeImageBackedTexture;
import net.minecraft.client.texture.TextureManager;
import net.minecraft.util.Identifier;

public final class ll1I1l1ll111111lllI1lI {
   public static final int HW = 128;
   public static final int HX = 2048;
   public static final int HY = 16;
   public static final int HZ = 256;
   private static int Ia;
   private final Identifier Ib;
   private final NativeImageBackedTexture Ic;
   private int I1IlIlIlII11l1IIIIl111II1Il;
   private boolean closed;
   private static final int __avt = 23070;

   public Identifier I1l1ll1II11llIlI1ll1lIl() {
      if (__avt == 23070) {
         return this.Ib;
      } else {
         throw new IllegalStateException();
      }
   }

   ll1I1l1ll111111lllI1lI(TextureManager var1) {
      int var2 = Ia++;
      this.Ib = Identifier.of("zenith", "map_atlas/" + var2);
      this.Ic = new NativeImageBackedTexture(() -> "Zenith map atlas #" + var2, 2048, 2048, true);
      var1.registerTexture(this.Ib, this.Ic);
   }

   boolean isFull() {
      if (__avt == 23070) {
         return this.I1IlIlIlII11l1IIIIl111II1Il >= 256;
      } else {
         throw new IllegalStateException();
      }
   }

   int lI1lIIll11IlI11lI1I() {
      return this.I1IlIlIlII11l1IIIIl111II1Il >= 256 ? -1 : this.I1IlIlIlII11l1IIIIl111II1Il++;
   }

   public void II1Il11l111II11IIl(int var1, int var2, byte[] var3) {
      if (!this.closed) {
         NativeImage var4 = this.Ic.getImage();
         GpuTexture var5 = this.Ic.getGlTexture();
         if (var4 != null && var5 != null && !var5.isClosed()) {
            for (int var6 = 0; var6 < 128; var6++) {
               for (int var7 = 0; var7 < 128; var7++) {
                  var4.setColorArgb(var1 + var7, var2 + var6, MapColor.getRenderColor(var3[var7 + var6 * 128]));
               }
            }

            RenderSystem.getDevice().createCommandEncoder().writeToTexture(var5, var4, 0, 0, var1, var2, 128, 128, var1, var2);
         }
      }
   }

   void II1Il11l111II11IIl(TextureManager var1) {
      if (!this.closed) {
         this.closed = true;
         var1.destroyTexture(this.Ib);
      }
   }

   private static int __aetherealVaultGate() {
      return 23070;
   }
}
