package org.zenith.client.modules.impl.player;

import com.darkmagician6.eventapi.EventTarget;
import net.minecraft.entity.EquipmentSlot;
import net.minecraft.entity.passive.MerchantEntity;
import net.minecraft.util.ActionResult;
import net.minecraft.util.Hand;
import net.minecraft.util.ActionResult.Success;
import net.minecraft.util.hit.EntityHitResult;
import net.minecraft.util.math.MathHelper;
import org.zenith.ModuleInfo;
import org.zenith.ModuleCategory;
import org.zenith.Rotation;
import org.zenith.IIIII1111111I11l1l1I1l1I1lI1l;
import org.zenith.IllIlII1l1IIII11lllll1III1;
import org.zenith.Module;
import org.zenith.BooleanSetting;
import org.zenith.lIIII11lIIl1;
import org.zenith.lIlIlI1l1IIl;
import org.zenith.lllllIIII1l1111IllI;
import project.weye.metadata.Allow2Generation;
import project.weye.metadata.Allow2Generation.GenerationLevel;

@ModuleInfo(name = "AutoLoot", category = ModuleCategory.PLAYER, description = "module.autoloot.description")
@Allow2Generation(level = GenerationLevel.FAST)
public final class AutoLoot extends Module {
   private final BooleanSetting ignoreWalls = new BooleanSetting("module.autoLoot.ignoreWalls", "module.autoLoot.ignoreWalls.desc", true);
   private final BooleanSetting ignoreEntity = new BooleanSetting("module.autoLoot.ignoreEntity", "module.autoLoot.ignoreEntity.desc", true);
   public static final AutoLoot I1lI1IIl11IIIl1l1l = new AutoLoot();
   private MerchantEntity l11IIIIl1I11I;
   private static final int __avt = __aetherealVaultGate();

   @EventTarget
   public void lIIl11l111lIIl1ll(lIlIlI1l1IIl var1) {
      if (__avt == 23070) {
         if (this.l11IIIIl1I11I != null) {
            if (!this.ignoreWalls.isEnabled() && !this.ignoreEntity.isEnabled()) {
               if (GC.crosshairTarget instanceof EntityHitResult var4 && var4.getEntity() == this.l11IIIIl1I11I) {
                  GC.interactionManager.interactEntityAtLocation(GC.player, var4.getEntity(), var4, Hand.OFF_HAND);
               }

               this.l11IIIIl1I11I = null;
            } else {
               EntityHitResult var2 = lIIII11lIIl1.II1Il11l111II11IIl(
                  3.0,
                  Gy.PotionItemFilter().I1IIIII1IIlIIllIlI1I1l1l1lIII(),
                  var1x -> !this.ignoreEntity.isEnabled() || this.l11IIIIl1I11I == var1x
               );
               if (!this.ignoreWalls.isEnabled()
                  && !lIIII11lIIl1.II1Il11l111II11IIl(
                     Gy.PotionItemFilter().I1IIIII1IIlIIllIlI1I1l1l1lIII(),
                     GC.player.getCameraPosVec(1.0F),
                     this.l11IIIIl1I11I.getBoundingBox(),
                     3.0,
                     true
                  )) {
                  this.l11IIIIl1I11I = null;
               } else {
                  if (var2 != null && var2.getEntity() == this.l11IIIIl1I11I) {
                     ActionResult var3 = GC.interactionManager.interactEntityAtLocation(GC.player, var2.getEntity(), var2, Hand.OFF_HAND);
                     if (var3 instanceof Success) {
                        GC.player.swingHand(Hand.OFF_HAND);
                     }
                  }

                  this.l11IIIIl1I11I = null;
               }
            }
         }
      } else {
         throw new IllegalStateException();
      }
   }

   @EventTarget
   public void I1l11IIlIIIll1l1lI1II(IIIII1111111I11l1l1I1l1I1lI1l var1) {
      if (__avt == 23070) {
         IllIlII1l1IIII11lllll1III1.lII11l1lIlIl1ll1I1II1IlllIIlll()
            .filter(MerchantEntity.class::isInstance)
            .map(MerchantEntity.class::cast)
            .filter(var0 -> var0.hasStackEquipped(EquipmentSlot.MAINHAND) || var0.hasStackEquipped(EquipmentSlot.OFFHAND))
            .findFirst()
            .ifPresent(var1x -> {
               double var2 = var1x.getX() - GC.player.getX();
               double var4 = var1x.getY() - GC.player.getY();
               double var6 = var1x.getZ() - GC.player.getZ();
               double var8 = Math.sqrt(var2 * var2 + var6 * var6);
               double var10 = MathHelper.wrapDegrees(-(MathHelper.atan2(var4, var8) * 180.0 / (float) Math.PI));
               double var12 = MathHelper.wrapDegrees(MathHelper.atan2(var6, var2) * 180.0 / (float) Math.PI - 90.0);
               Rotation var14 = new Rotation((float)var12, (float)var10);
               GA.II1Il11l111II11IIl(new lllllIIII1l1111IllI(var14, () -> {
                  this.l11IIIIl1I11I = var1x;
                  return GB.II1Il11l111II11IIl(GB.IIIl11IIII11llIIl111l(), var14);
               }, GB.IIIl11IIII11llIIl111l()), 3, this);
            });
      } else {
         throw new IllegalStateException();
      }
   }

   private static int __aetherealVaultGate() {
      return 23070;
   }

   private AutoLoot() {
   }
}
