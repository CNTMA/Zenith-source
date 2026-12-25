package org.zenith;

import net.minecraft.client.MinecraftClient;
import net.minecraft.client.sound.MovingSoundInstance;
import net.minecraft.client.sound.SoundInstance;
import net.minecraft.client.sound.SoundInstance.AttenuationType;
import net.minecraft.sound.SoundCategory;
import net.minecraft.sound.SoundEvents;
import net.minecraft.util.math.BlockPos;
import org.zenith.client.modules.impl.render.WorldWeather;

public final class II11lI1lIlIlI1IlllIlII extends MovingSoundInstance {
   private static final float acA = 0.3F;
   private static final float acB = 0.05F;
   private static final int acC = 40;
   private final II11lI1lIlIlI1IlllIlII.II1Il11l111II11IIl acD;
   private float acE;
   private float acF = 1.0F;
   private int acG;
   private static final int __avt = 23070;

   public boolean shouldAlwaysPlay() {
      if (__avt == 23070) {
         return true;
      } else {
         throw new IllegalStateException();
      }
   }

   public void tick() {
      if (__avt == 23070) {
         MinecraftClient var1 = MinecraftClient.getInstance();
         WorldWeather var2 = WorldWeather.mY;
         float var3 = var1.world == null ? 0.0F : var2.lll1l1I111llllIl1();
         if (var3 <= 0.01F) {
            if (++this.acG > 40) {
               this.setDone();
               return;
            }
         } else {
            this.acG = 0;
         }

         float var4 = var2.ll1111Il1II1I1();
         float var5 = this.acD == II11lI1lIlIlI1IlllIlII.II1Il11l111II11IIl.acH ? var3 * (0.35F + 0.65F * var4) : var3 * smoothstep(0.55F, 0.95F, var4);
         this.acE = this.acE + (var5 - this.acE) * 0.1F;
         float var6 = 1.0F;
         if (var1.world != null && var1.gameRenderer != null) {
            BlockPos var7 = BlockPos.ofFloored(var1.gameRenderer.getCamera().getCameraPos());
            if (!var1.world.isSkyVisible(var7)) {
               var6 = this.acD == II11lI1lIlIlI1IlllIlII.II1Il11l111II11IIl.acH ? 0.3F : 0.05F;
            }
         }

         this.acF = this.acF + (var6 - this.acF) * 0.08F;
         this.volume = Math.max(0.001F, this.acE * this.acF * this.acD.acJ);
         this.pitch = (this.acD.acK + this.acD.acL * var4) * (0.88F + 0.12F * this.acF);
      } else {
         throw new IllegalStateException();
      }
   }

   public II11lI1lIlIlI1IlllIlII(II11lI1lIlIlI1IlllIlII.II1Il11l111II11IIl var1) {
      super(SoundEvents.ITEM_ELYTRA_FLYING, SoundCategory.WEATHER, SoundInstance.createRandom());
      this.acD = var1;
      this.repeat = true;
      this.repeatDelay = 0;
      this.relative = true;
      this.attenuationType = AttenuationType.NONE;
      this.volume = 0.001F;
      this.pitch = var1.acK;
   }

   private static int __aetherealVaultGate() {
      return 23070;
   }

   private static float smoothstep(float var0, float var1, float var2) {
      float var3 = Math.clamp((var2 - var0) / (var1 - var0), 0.0F, 1.0F);
      return var3 * var3 * (3.0F - 2.0F * var3);
   }

   public enum II1Il11l111II11IIl {
      acH(0.55F, 0.4F, 0.3F),
      acI(0.16F, 1.22F, 0.38F);

      final float acJ;
      final float acK;
      final float acL;
      private static final int __avt = __aetherealVaultGate();

      private static int __aetherealVaultGate() {
         return 23070;
      }

      II1Il11l111II11IIl(float var3, float var4, float var5) {
         this.acJ = var3;
         this.acK = var4;
         this.acL = var5;
      }
   }
}
