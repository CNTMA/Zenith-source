package org.zenith;

import com.darkmagician6.eventapi.EventManager;
import com.darkmagician6.eventapi.EventTarget;
import net.fabricmc.fabric.api.client.event.lifecycle.v1.ClientTickEvents;
import net.fabricmc.fabric.api.client.event.lifecycle.v1.ClientTickEvents.EndTick;
import net.minecraft.client.network.AbstractClientPlayerEntity;
import net.minecraft.client.render.command.OrderedRenderCommandQueue;
import net.minecraft.client.render.item.HeldItemRenderer;
import net.minecraft.client.util.math.MatrixStack;
import net.minecraft.util.Arm;
import net.minecraft.util.Hand;
import net.minecraft.util.math.MathHelper;
import org.joml.Quaternionf;
import org.joml.Vector3f;
import org.zenith.utility.mixin.accessors.HeldItemRendererAccessor;

public final class lllIlIlI1lI1111l implements Globals {
   private static final Vector3f I1lll1lIl11I11Il1IIll11I = new Vector3f(0.73597F, -0.43693F, -0.85587F);
   private static final Vector3f l1llIllI1lIl1II1111Il = new Vector3f(0.0F, -0.12F, -0.5F);
   private static final Quaternionf I1lIl1I1IIlI11I1ll1l1 = new Quaternionf(0.12325F, 0.18889F, 0.71204F, 0.66493F);
   private static final Vector3f I1IllIlIII1lI = new Vector3f(-0.8F, 0.25F, -0.45F).normalize();
   private static final Vector3f lIlllllIIIII1IllIlIIl = lIlIl1111lI1I11llIl1();
   private static final float lII1lIll1Il1l1III1 = 0.15F;
   private static final float I11I1l1111IlIIl11 = 0.75F;
   private static final float l11IllIl11I1I111Illl1IlI = 0.6F;
   private static final float IlIlll11l111l1l = 0.55F;
   private static final float[][] lIll1I1Il1l11I11llIl1I = new float[][]{
      {0.0F, 0.0F, 0.0F, 0.0F, 0.0F},
      {0.45F, -10.0F, 0.004F, 0.018F, 0.008F},
      {0.85F, 0.0F, 0.0F, 0.006F, 0.0F},
      {1.55F, 58.0F, 0.012F, 0.024F, 0.022F},
      {2.05F, 52.0F, 0.01F, 0.02F, 0.02F},
      {2.7F, -24.0F, -0.006F, 0.01F, 0.0F},
      {3.25F, 2.0F, 0.0F, 0.003F, 0.0F},
      {3.7F, 0.0F, 0.0F, 0.0F, 0.0F},
      {4.2F, 0.0F, 0.0F, 0.0F, 0.0F}
   };
   private static lllIlIlI1lI1111l IIlIl111l1I1111IlIlll;
   private long l1II1l1lIlIll = -1L;
   private boolean I1111I11I1I1I1llI1lII1;
   private int slot = -1;
   private static final int __avt = __aetherealVaultGate();

   public static boolean II1Il11l111II11IIl(
      HeldItemRenderer var0, AbstractClientPlayerEntity var1, Hand var2, MatrixStack var3, OrderedRenderCommandQueue var4, int var5
   ) {
      lllIlIlI1lI1111l var6 = IIlIl111l1I1111IlIlll;
      if (var6 != null && var6.l1II1l1lIlIll >= 0L && var1 == GC.player && var2 == lI111II1Il11l1IIIllI11I1lll11()) {
         float var7 = lIll1I1Il1l11I11llIl1I[lIll1I1Il1l11I11llIl1I.length - 1][0];
         float var8 = Math.min(var6.l11I1IllI1II1II(), var7);
         float var9 = IIIl1llll1lIIlI1lIlII1l1lI1III(var8 / 0.6F) * IIIl1llll1lIIlI1lIlII1l1lI1III((var7 - var8) / 0.55F);
         float var10 = l1I1IlllIlI(var8, 1);
         float var11 = (float)Math.sin(var8 * 2.4F) * 0.0035F * var9;
         Vector3f var12 = new Vector3f(l1llIllI1lIl1II1111Il).add(l1I1IlllIlI(var8, 2), l1I1IlllIlI(var8, 3) + var11, l1I1IlllIlI(var8, 4));
         Vector3f var13 = new Vector3f(I1lll1lIl11I11Il1IIll11I);
         if (var6.I1111I11I1I1I1llI1lII1) {
            var13.y -= 0.75F;
         }

         Vector3f var14 = var13.lerp(var12, var9);
         Quaternionf var15 = new Quaternionf().slerp(I1lIl1I1IIlI11I1ll1l1, var9);
         Vector3f var16 = new Vector3f(lIlllllIIIII1IllIlIIl).mul(-0.15F);
         var3.push();
         var3.translate(var14.x, var14.y, var14.z);
         var3.translate(var16.x, var16.y, var16.z);
         var3.multiply(new Quaternionf().rotationAxis(var10 * (float) (Math.PI / 180.0), I1IllIlIII1lI));
         var3.translate(-var16.x, -var16.y, -var16.z);
         var3.multiply(var15);
         var3.translate(-I1lll1lIl11I11Il1IIll11I.x, -I1lll1lIl11I11Il1IIll11I.y, -I1lll1lIl11I11Il1IIll11I.z);
         ((HeldItemRendererAccessor)var0).zenith$renderArmHoldingItem(var3, var4, var5, 0.0F, 0.0F, Arm.RIGHT);
         var3.pop();
         return true;
      } else {
         return false;
      }
   }

   private static float IIIl1llll1lIIlI1lIlII1l1lI1III(float var0) {
      float var1 = MathHelper.clamp(var0, 0.0F, 1.0F);
      return var1 * var1 * var1 * (var1 * (var1 * 6.0F - 15.0F) + 10.0F);
   }

   private static float l1I1IlllIlI(float var0, int var1) {
      int var2 = 0;

      while (var2 < lIll1I1Il1l11I11llIl1I.length - 2 && var0 > lIll1I1Il1l11I11llIl1I[var2 + 1][0]) {
         var2++;
      }

      float var3 = lIll1I1Il1l11I11llIl1I[var2][0];
      float var4 = lIll1I1Il1l11I11llIl1I[var2 + 1][0];
      float var5 = var4 - var3;
      float var6 = MathHelper.clamp((var0 - var3) / var5, 0.0F, 1.0F);
      float var7 = lIll1I1Il1l11I11llIl1I[var2][var1];
      float var8 = lIll1I1Il1l11I11llIl1I[var2 + 1][var1];
      float var9 = PotionItemFilter(var2, var1) * var5;
      float var10 = PotionItemFilter(var2 + 1, var1) * var5;
      float var11 = var6 * var6;
      float var12 = var11 * var6;
      return (2.0F * var12 - 3.0F * var11 + 1.0F) * var7
         + (var12 - 2.0F * var11 + var6) * var9
         + (-2.0F * var12 + 3.0F * var11) * var8
         + (var12 - var11) * var10;
   }

   private static Vector3f lIlIl1111lI1I11llIl1() {
      if (__avt == 23070) {
         Vector3f var0 = new Vector3f(l1llIllI1lIl1II1111Il).negate().normalize();
         return var0.sub(new Vector3f(I1IllIlIII1lI).mul(var0.dot(I1IllIlIII1lI))).normalize();
      } else {
         throw new IllegalStateException();
      }
   }

   private void tick() {
      if (this.l1II1l1lIlIll >= 0L) {
         if (!llIlI1I1Il1I()
            || GC.player.handSwinging
            || GC.player.isUsingItem()
            || GC.player.getInventory().getSelectedSlot() != this.slot
            || this.l11I1IllI1II1II() >= lIll1I1Il1l11I11llIl1I[lIll1I1Il1l11I11llIl1I.length - 1][0]) {
            this.stop();
         }
      }
   }

   public lllIlIlI1lI1111l() {
      IIlIl111l1I1111IlIlll = this;
      EventManager.register(this);
      ClientTickEvents.END_CLIENT_TICK.register((EndTick)var1 -> this.tick());
   }

   private static Hand lI111II1Il11l1IIIllI11I1lll11() {
      if (GC.player == null) {
         return null;
      } else {
         return GC.player.getMainArm() == Arm.RIGHT ? Hand.MAIN_HAND : Hand.OFF_HAND;
      }
   }

   private static boolean llIlI1I1Il1I() {
      if (GC.player != null && GC.currentScreen == null && GC.options.getPerspective().isFirstPerson() && !GC.player.isInvisible()) {
         WardrobeManager var0 = WardrobeManager.l1llI1II111();
         return var0 != null && var0.showSelf.isEnabled()
            ? var0.II1Il11l111II11IIl(var0.MojangApi(GC.player.getGameProfile().name(), true), WardrobeSlot.lII1II11lIIIlI11llIll1l111Ill1) != null
            : false;
      } else {
         return false;
      }
   }

   private float l11I1IllI1II1II() {
      return (float)(System.nanoTime() - this.l1II1l1lIlIll) / 1.0E9F;
   }

   @EventTarget
   private void II1Il11l111II11IIl(KeyEvent var1) {
      if (__avt != 23070) {
         throw new IllegalStateException();
      }

      if (var1.l1IIIIl1lII1IlIIIll1(74) && this.l1II1l1lIlIll < 0L && llIlI1I1Il1I()) {
         Hand var2 = lI111II1Il11l1IIIllI11I1lll11();
         this.I1111I11I1I1I1llI1lII1 = var2 != null && !GC.player.getStackInHand(var2).isEmpty();
         this.slot = GC.player.getInventory().getSelectedSlot();
         this.l1II1l1lIlIll = System.nanoTime();
      }
   }

   private void stop() {
      this.l1II1l1lIlIll = -1L;
      Hand var1 = lI111II1Il11l1IIIllI11I1lll11();
      if (this.I1111I11I1I1I1llI1lII1 && var1 != null && GC.gameRenderer != null) {
         GC.gameRenderer.firstPersonRenderer.resetEquipProgress(var1);
      }

      this.I1111I11I1I1I1llI1lII1 = false;
   }

   private static float PotionItemFilter(int var0, int var1) {
      if (var0 > 0 && var0 < lIll1I1Il1l11I11llIl1I.length - 1) {
         float[] var2 = lIll1I1Il1l11I11llIl1I[var0 - 1];
         float[] var3 = lIll1I1Il1l11I11llIl1I[var0 + 1];
         return (var3[var1] - var2[var1]) / (var3[0] - var2[0]);
      } else {
         return 0.0F;
      }
   }

   private static int __aetherealVaultGate() {
      return 23070;
   }
}
