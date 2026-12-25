package org.zenith;

import com.darkmagician6.eventapi.EventManager;
import com.darkmagician6.eventapi.EventTarget;
import java.util.List;
import net.fabricmc.fabric.api.client.event.lifecycle.v1.ClientTickEvents;
import net.fabricmc.fabric.api.client.event.lifecycle.v1.ClientTickEvents.EndTick;
import net.minecraft.client.render.OverlayTexture;
import net.minecraft.client.render.command.OrderedRenderCommandQueue;
import net.minecraft.client.render.entity.state.ArmedEntityRenderState;
import net.minecraft.client.render.entity.state.PlayerEntityRenderState;
import net.minecraft.client.render.item.ItemRenderState;
import net.minecraft.client.render.model.json.Transformation;
import net.minecraft.client.util.math.MatrixStack;
import net.minecraft.entity.Entity;
import net.minecraft.entity.LivingEntity;
import net.minecraft.entity.projectile.PersistentProjectileEntity;
import net.minecraft.item.BowItem;
import net.minecraft.item.CrossbowItem;
import net.minecraft.item.ItemStack;
import net.minecraft.util.Hand;
import net.minecraft.util.math.RotationAxis;
import net.minecraft.util.math.Vec3d;
import org.zenith.utility.mixin.accessors.ItemRenderStateAccessor;
import org.zenith.utility.mixin.accessors.LayerRenderStateAccessor;

public final class l1II111lII11lIlIllI11Illl implements Globals {
   private static final int II1Il1Il1l111lIlIl1lIlI1I1I1I = -1;
   private static final int __avt = 23070;

   public static boolean II1Il11l111II11IIl(
      ArmedEntityRenderState var0, ItemRenderState var1, ItemStack var2, MatrixStack var3, OrderedRenderCommandQueue var4, int var5
   ) {
      if (__avt != 23070) {
         throw new IllegalStateException();
      }

      if (var0 instanceof PlayerEntityRenderState var6) {
         WardrobeItem var7 = II1Il11l111II11IIl(l1Ill111l1ll1IlllIl11.l1IIl11lI(var6), var2);
         if (var7 == null) {
            return false;
         }

         float var8 = 0.0F;
         if (WardrobeSlot.l111IIlIllIl.matches(var2)) {
            var8 = CrossbowItem.isCharged(var2)
               ? 1.0F
               : (var6.isUsingItem && var6.crossbowPullTime > 0.0F ? Math.min(0.97F, var6.itemUseTime / var6.crossbowPullTime) : 0.0F);
         } else if (var6.isUsingItem && WardrobeSlot.l1llIlI1IlI11I1l11Il1111Il1lI.matches(var2)) {
            var8 = BowItem.getPullProgress((int)var6.itemUseTime);
         }

         return II1Il11l111II11IIl(var7, var6.id, var1, var3, var4, var5, var8, var6.age / 20.0F, true);
      } else {
         return false;
      }
   }

   private static int __aetherealVaultGate() {
      return 23070;
   }

   private static boolean II1Il11l111II11IIl(
      WardrobeItem var0,
      int var1,
      ItemRenderState var2,
      MatrixStack var3,
      OrderedRenderCommandQueue var4,
      int var5,
      float var6,
      float var7,
      boolean var8
   ) {
      WardrobeManager var9 = WardrobeManager.l1llI1II111();
      lIIIIIll1I1I1I var10 = var9 == null ? null : var9.lll11lI1I1I().lIIl11l111lIIl1ll(var0);
      if (var10 != null && var10.lll1II1lllI1111I1l1l1I != null) {
         ItemRenderStateAccessor var11 = (ItemRenderStateAccessor)var2;
         if (var11.zenith$getLayerCount() > 0 && var11.zenith$getDisplayContext() != null) {
            Transformation var12 = ((LayerRenderStateAccessor)var11.zenith$getLayers()[0]).zenith$getTransform();
            lIIIIIll1I1I1I.MojangApi var13 = var10.lll1II1lllI1111I1l1l1I;
            I1l1I11I1111l11IIl1II.II1Il11l111II11IIl var14 = I1l1I11I1111l11IIl1II.II1Il11l111II11IIl(var1, var0, var9.IIl1lI1111I1lIIll());
            var14.l1l1IlII1lI11IIlII1llIIl1I1l.II1Il11l111II11IIl(var10, "idle", var7);
            float[] var15 = var14.l1IIIIlII1111IIIIllllI1IIlII.II1Il11l111II11IIl(var10, var14.l1l1IlII1lI11IIlII1llIIl1I1l, var7, null);
            var14.l1IIIIlII1111IIIIllllI1IIlII.II1Il11l111II11IIl(var10, var14.l1l1IlII1lI11IIlII1llIIl1I1l, "pull", var6, var6 > 0.0F ? 1.0F : 0.0F);
            if (var13.IIII1I1I1IllllIIlIlIII11() >= 0) {
               float var16 = var6 > (var0.I11I1I1l1() == WardrobeSlot.l111IIlIllIl ? 0.99F : 0.05F) ? 1.0F : 0.0F;
               var15[var13.IIII1I1I1IllllIIlIlIII11() * 9 + 6] = var16;
               var15[var13.IIII1I1I1IllllIIlIlIII11() * 9 + 7] = var16;
               var15[var13.IIII1I1I1IllllIIlIlIII11() * 9 + 8] = var16;
            }

            var3.push();

            try {
               var12.apply(var11.zenith$getDisplayContext().isLeftHand(), var3.peek());
               var3.translate(var13.llIll11111Il11II1lI() / 16.0F, var13.lIllIIlI11l() / 16.0F, var13.lI1lllIIl1l1I111IllIlII1l1lI() / 16.0F);
               boolean var20 = var8 && var0.I1I11lIIlIlII() == lI1lIl1I111II1l1II.lIlII1llllI1I1 && var0.I11I1I1l1() != WardrobeSlot.IIlIIllIl11;
               if (var20) {
                  var3.translate(0.0F, 0.0F, 0.22F);
               }

               if (var13.ll1llI11I1lI11lIl1Il() != 0.0F) {
                  var3.multiply(RotationAxis.POSITIVE_Z.rotationDegrees(var13.ll1llI11I1lI11lIl1Il()));
               }

               var3.multiply(RotationAxis.POSITIVE_X.rotationDegrees(180.0F));
               if (var13.l11lIIlIIllIllIl() != 0.0F) {
                  var3.multiply(RotationAxis.POSITIVE_X.rotationDegrees(var13.l11lIIlIIllIllIl()));
               }

               if (var20) {
                  var3.multiply(RotationAxis.POSITIVE_X.rotationDegrees(90.0F));
                  var3.multiply(RotationAxis.POSITIVE_Y.rotationDegrees(180.0F));
               }

               if (var13.I1ll1Ill1l1I1() != 1.0F) {
                  var3.scale(var13.I1ll1Ill1l1I1(), var13.I1ll1Ill1l1I1(), var13.I1ll1Ill1l1I1());
               }

               llIll1lI1llIIIlIII1I.II1Il11l111II11IIl(
                  var10, var15, 6, var3, var4, var5, OverlayTexture.DEFAULT_UV, true, var0.IlII1llll1lll11lIl1().lIllIIIllIlII1ll1I1llI(), -1
               );
            } finally {
               var3.pop();
            }

            return true;
         } else {
            return false;
         }
      } else {
         return false;
      }
   }

   public static boolean II1Il11l111II11IIl(LivingEntity var0, ItemStack var1, ItemRenderState var2, MatrixStack var3, OrderedRenderCommandQueue var4, int var5) {
      if (__avt != 23070) {
         throw new IllegalStateException();
      }

      WardrobeManager var6 = WardrobeManager.l1llI1II111();
      if (var6 != null && var0 != null && var0 == GC.player && var6.showSelf.isEnabled()) {
         WardrobeItem var7 = II1Il11l111II11IIl(var6.MojangApi(GC.player.getGameProfile().name(), true), var1);
         if (var7 == null) {
            return false;
         }

         float var8 = 0.0F;
         if (WardrobeSlot.l111IIlIllIl.matches(var1)) {
            var8 = CrossbowItem.isCharged(var1)
               ? 1.0F
               : (
                  var0.isUsingItem() && var0.getActiveItem() == var1
                     ? Math.min(0.97F, (float)var0.getItemUseTime() / CrossbowItem.getPullTime(var1, var0))
                     : 0.0F
               );
         } else if (var0.isUsingItem() && var0.getActiveItem() == var1 && WardrobeSlot.l1llIlI1IlI11I1l11Il1111Il1lI.matches(var1)) {
            var8 = BowItem.getPullProgress(var0.getItemUseTime());
         }

         float var9 = (var0.age + GC.getRenderTickCounter().getTickProgress(true)) / 20.0F;
         return II1Il11l111II11IIl(var7, var0.getId(), var2, var3, var4, var5, var8, var9, false);
      } else {
         return false;
      }
   }

   public l1II111lII11lIlIllI11Illl() {
      EventManager.register(this);
      ClientTickEvents.END_CLIENT_TICK.register((EndTick)var1 -> this.tick());
   }

   private static WardrobeItem II1Il11l111II11IIl(List<WardrobeItem> var0, ItemStack var1) {
      WardrobeManager var2 = WardrobeManager.l1llI1II111();
      WardrobeSlot var3 = WardrobeSlot.l1I1IIl111Il1l1l(var1);
      return var2 != null && var3 != null && !var0.isEmpty() ? var2.II1Il11l111II11IIl(var0, var3) : null;
   }

   @EventTarget
   public void onAttackEntity(AttackEntityEvent var1) {
      if (var1.l1I1l11llIIlIIl111l1lllI1I() == AttackEntityEvent.II1Il11l111II11IIl.I1l111l1ll11lIl1lIl
         && GC.player != null
         && l111lIIIIIll11lI1l1lI1llIII.enabled()) {
         lIIIIIll1I1I1I var2 = IIIlll111l111(GC.player.getStackInHand(Hand.MAIN_HAND));
         Entity var3 = var1.I1l1lII1ll11II1lll11l1l1I();
         if (var2 != null && var2.lll1II1lllI1111I1l1l1I != null && var3 != null) {
            Vec3d var4 = var3.getBoundingBox().getCenter();
            if (var2.lll1II1lllI1111I1l1l1I.IIIIlI1Il1llIl1I1ll1llI1l() != null) {
               for (int var5 = 0; var5 < 10; var5++) {
                  l111lIIIIIll11lI1l1lI1llIII.l1I1IlllIlI(
                     var2.lll1II1lllI1111I1l1l1I.IIIIlI1Il1llIl1I1ll1llI1l(),
                     var4.x + (Math.random() - 0.5) * var3.getWidth(),
                     var4.y + (Math.random() - 0.5) * var3.getHeight() * 0.8,
                     var4.z + (Math.random() - 0.5) * var3.getWidth(),
                     (Math.random() - 0.5) * 0.2,
                     Math.random() * 0.15,
                     (Math.random() - 0.5) * 0.2
                  );
               }
            }
         }
      }
   }

   public static void IIIlll111l111() {
   }

   private void tick() {
      if (GC.player != null && GC.world != null && l111lIIIIIll11lI1l1lI1llIII.enabled()) {
         lIIIIIll1I1I1I var1 = IIIlll111l111(GC.player.getStackInHand(Hand.MAIN_HAND));
         if (var1 != null && var1.lll1II1lllI1111I1l1l1I != null && var1.lll1II1lllI1111I1l1l1I.ll11II1111ll11I1llI() != null && GC.player.handSwinging) {
            float var2 = GC.player.getHandSwingProgress(1.0F);
            float var3 = (float)Math.toRadians(GC.player.getYaw());
            Vec3d var4 = GC.player.getEyePos();
            Vec3d var5 = new Vec3d(-Math.sin(var3), 0.0, Math.cos(var3));
            Vec3d var6 = new Vec3d(-Math.cos(var3), 0.0, -Math.sin(var3));

            for (int var7 = 0; var7 < 3; var7++) {
               float var8 = Math.min(1.0F, var2 + var7 * 0.08F);
               double var9 = 0.7 - 1.4 * var8;
               double var11 = 0.35 - 0.7 * var8;
               Vec3d var13 = var4.add(var5.multiply(0.95)).add(var6.multiply(var9)).add(0.0, var11, 0.0);
               l111lIIIIIll11lI1l1lI1llIII.l1I1IlllIlI(var1.lll1II1lllI1111I1l1l1I.ll11II1111ll11I1llI(), var13.x, var13.y, var13.z, 0.0, 0.0, 0.0);
            }
         }

         lIIIIIll1I1I1I var14 = null;
         WardrobeManager var15 = WardrobeManager.l1llI1II111();
         if (var15 != null) {
            WardrobeSlot var16 = !WardrobeSlot.l111IIlIllIl.matches(GC.player.getMainHandStack()) && !WardrobeSlot.l111IIlIllIl.matches(GC.player.getOffHandStack())
               ? WardrobeSlot.l1llIlI1IlI11I1l11Il1111Il1lI
               : WardrobeSlot.l111IIlIllIl;
            WardrobeItem var18 = var15.II1Il11l111II11IIl(var16);
            var14 = var18 == null ? null : var15.lll11lI1I1I().lIIl11l111lIIl1ll(var18);
         }

         if (var14 != null && var14.lll1II1lllI1111I1l1l1I != null && var14.lll1II1lllI1111I1l1l1I.ll11II1111ll11I1llI() != null) {
            for (Entity var19 : GC.world.getEntities()) {
               if (var19 instanceof PersistentProjectileEntity var20
                  && var20.getOwner() == GC.player
                  && var20.getVelocity().lengthSquared() > 0.01
                  && var20.age < 200) {
                  l111lIIIIIll11lI1l1lI1llIII.l1I1IlllIlI(
                     var14.lll1II1lllI1111I1l1l1I.ll11II1111ll11I1llI(), var20.getX(), var20.getY(), var20.getZ(), 0.0, 0.0, 0.0
                  );
               }
            }
         }
      }
   }

   private static lIIIIIll1I1I1I IIIlll111l111(ItemStack var0) {
      WardrobeManager var1 = WardrobeManager.l1llI1II111();
      if (var1 != null && GC.player != null && var1.showSelf.isEnabled()) {
         WardrobeItem var2 = II1Il11l111II11IIl(var1.MojangApi(GC.player.getGameProfile().name(), true), var0);
         return var2 == null ? null : var1.lll11lI1I1I().lIIl11l111lIIl1ll(var2);
      } else {
         return null;
      }
   }
}
