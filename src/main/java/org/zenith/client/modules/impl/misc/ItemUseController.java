package org.zenith.client.modules.impl.misc;

import com.darkmagician6.eventapi.EventTarget;
import java.util.List;
import net.minecraft.entity.LivingEntity;
import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.item.Item;
import net.minecraft.item.ItemStack;
import net.minecraft.item.Items;
import net.minecraft.util.hit.EntityHitResult;
import net.minecraft.util.math.Box;
import net.minecraft.util.math.MathHelper;
import net.minecraft.util.math.Vec3d;
import org.zenith.I1I111ll;
import org.zenith.ModuleInfo;
import org.zenith.ModuleCategory;
import org.zenith.SimulatedPlayerInput;
import org.zenith.II1Il11l111II11IIl;
import org.zenith.Rotation;
import org.zenith.IIIII1111111I11l1l1I1l1I1lI1l;
import org.zenith.ListSetting;
import org.zenith.Il1II11111lIl1l1lllllllI11I;
import org.zenith.NumberSetting;
import org.zenith.Module;
import org.zenith.l1IlI1lll;
import org.zenith.BooleanSetting;
import org.zenith.lII11l11I1lIl11II11II1Il1lll;
import org.zenith.lllllIIII1l1111IllI;
import org.zenith.client.modules.impl.combat.Aura;
import org.zenith.client.modules.impl.render.predictions.Predictions;

@ModuleInfo(name = "ItemUseController", description = "module.itemusecontroller.description", category = ModuleCategory.MISC)
public final class ItemUseController extends Module {
   public static final ItemUseController llII11lI11l1IIlIIll1 = new ItemUseController();
   private final BooleanSetting newVersion = new BooleanSetting("module.itemUseController.newVersion", "module.itemUseController.newVersion.desc", false);
   private final BooleanSetting aim = new BooleanSetting("module.itemUseController.aim", "module.itemUseController.aim.desc", false);
   private final ListSetting llI1lII1 = ListSetting.II1Il11l111II11IIl(
      "module.itemUseController.items",
      "module.itemUseController.items.desc",
      List.of("module.itemUseController.bow", "module.itemUseController.crossbow", "module.itemUseController.snowball", "module.itemUseController.trident")
   );
   private final NumberSetting predictSetting = new NumberSetting(
      "module.itemUseController.predictSetting", 3.0F, 0.0F, 6.0F, 1.0F, "module.itemUseController.predictSetting.desc", "t"
   );
   boolean ll1ll11ll1I11l1 = false;
   boolean lIIIII111I1II = false;
   private static final int __avt = __aetherealVaultGate();

   public Vec3d lIIIlI1III1(Box var1) {
      return new Vec3d(MathHelper.lerp(0.5, var1.minX, var1.maxX), MathHelper.lerp(0.8, var1.minY, var1.maxY), MathHelper.lerp(0.5, var1.minZ, var1.maxZ));
   }

   private ItemUseController() {
   }

   @EventTarget
   public void l1I1IlllIlI(lII11l11I1lIl11II11II1Il1lll var1) {
      if (this.lIIIII111I1II) {
         var1.cancel();
      }
   }

   private Rotation ll1lllIllIlllI1lI1I1I1Ill1l1() {
      Rotation var1 = new Rotation(GC.player.getYaw(), GC.player.getPitch());

      try {
         if (this.aim.isEnabled() && this.III11I1I1l1IIlll1IIIlII()) {
            ItemStack var2 = GC.player.getMainHandStack();
            LivingEntity var3 = Aura.lIII11IlIIIlIIl1llllI11I.IlIIl11I1lllI1I1lI();
            if (!(var3 instanceof PlayerEntity var4)) {
               return var1;
            } else {
               Rotation var5 = I1I111ll.IIIl1llll1lIIlI1lIlII1l1lI1III(
                  this.lIIIlI1III1(
                        this.predictSetting.IlIIl1IIl1IlI1IIl1Il1() == 0.0F
                           ? var4.getBoundingBox()
                           : SimulatedPlayerInput.l1I1IlllIlI(var4, (int)this.predictSetting.IlIIl1IIl1IlI1IIl1Il1()).zv
                     )
                     .subtract(
                        SimulatedPlayerInput.HandRotationConfig(1).lIl11lIIIlI1lI1llll.add(0.0, GC.player.getEyeHeight(GC.player.getPose()), 0.0)
                     )
               );
               float var6 = var5.I1lIlI1lI11I1lIIII();
               int var7 = Math.round(var5.lIl11l1I1lllI1I1l());
               float var8 = Float.MAX_VALUE;
               Rotation var9 = var1;

               for (int var10 = 0; var10 < 90; var10++) {
                  int[] var11 = new int[]{var7 + var10, var7 - var10};

                  for (int var15 : var11) {
                     Rotation var16 = new Rotation(var6, var15);
                     List var17 = Predictions.rL.II1Il11l111II11IIl(var2, var2.getItem(), var16);
                     if (var17 != null && !var17.isEmpty() && var17.getFirst() instanceof EntityHitResult var18 && var18.getEntity().equals(var3)) {
                        float var21 = Math.abs(var5.lIl11l1I1lllI1I1l() - var15);
                        if (var21 <= 5.0F) {
                           return var16;
                        }

                        if (var21 < var8) {
                           var8 = var21;
                           var9 = var16;
                        }
                     }
                  }
               }

               return var9;
            }
         } else {
            return var1;
         }
      } catch (Exception var20) {
         var20.printStackTrace();
         return var1;
      }
   }

   public boolean III11I1I1l1IIlll1IIIlII() {
      if (__avt == 23070) {
         ItemStack var1 = GC.player.getMainHandStack();
         Item var2 = var1.getItem();
         if (this.llI1lII1.lIl1I1I1l1Il("module.itemUseController.bow") && var2 == Items.BOW) {
            return true;
         } else if (this.llI1lII1.lIl1I1I1l1Il("module.itemUseController.crossbow") && var2 == Items.CROSSBOW) {
            return true;
         } else {
            return this.llI1lII1.lIl1I1I1l1Il("module.itemUseController.snowball") && var2 == Items.SNOWBALL
               ? true
               : this.llI1lII1.lIl1I1I1l1Il("module.itemUseController.trident") && var2 == Items.TRIDENT;
         }
      } else {
         throw new IllegalStateException();
      }
   }

   @EventTarget
   public void l1lll11l1l(l1IlI1lll var1) {
      if (!this.newVersion.isEnabled() && this.ll1ll11ll1I11l1) {
         var1.cancel();
      }
   }

   @EventTarget
   public void l1lll11l1l(IIIII1111111I11l1l1I1l1I1lI1l var1) {
      if (__avt != 23070) {
         throw new IllegalStateException();
      }

      if (!this.newVersion.isEnabled()) {
         this.ll1ll11ll1I11l1 = false;
         if (GC.getOverlay() == null
            && GC.currentScreen == null
            && (
               II1Il11l111II11IIl.l1I1IlllIlI().PotionItemFilter().II1lllll1Il1Il11II() != null
                  || this.aim.isEnabled() && this.III11I1I1l1IIlll1IIIlII()
            )
            && !II1Il11l111II11IIl.l1I1IlllIlI()
               .PotionItemFilter()
               .I1IIIII1IIlIIllIlI1I1l1l1lIII()
               .CosmeticsConfig(new Rotation(GC.player.getYaw(), GC.player.getPitch()))
               .IIIII1111111I11l1l1I1l1I1lI1l(5.0F)
            && (
               GC.options.useKey.isPressed()
                     && GC.itemUseCooldown == 0
                     && !GC.player.isUsingItem()
                     && GC.player.getMainHandStack().getMaxUseTime(GC.player) == 0
                  || II1Il11l111II11IIl.l1I1IlllIlI().l1I1IIl111Il1l1l().l1lll11l1l(Il1II11111lIl1l1lllllllI11I.class)
            )) {
            Rotation var2 = this.ll1lllIllIlllI1lI1I1I1Ill1l1();
            Rotation var3 = GB.II1Il11l111II11IIl(GB.IIIl11IIII11llIIl111l(), var2);
            II1Il11l111II11IIl.l1I1IlllIlI()
               .PotionItemFilter()
               .II1Il11l111II11IIl(new lllllIIII1l1111IllI(var3, () -> var3, GB.IIIl11IIII11llIIl111l()), 20, this);
            this.ll1ll11ll1I11l1 = true;
         }
      } else if (GC.getOverlay() == null
         && GC.currentScreen == null
         && (
            II1Il11l111II11IIl.l1I1IlllIlI().PotionItemFilter().II1lllll1Il1Il11II() != null
               || this.aim.isEnabled() && this.III11I1I1l1IIlll1IIIlII()
         )
         && (
            GC.options.useKey.isPressed() && GC.itemUseCooldown == 0 && !GC.player.isUsingItem() && GC.player.getMainHandStack().getMaxUseTime(GC.player) == 0
               || II1Il11l111II11IIl.l1I1IlllIlI().l1I1IIl111Il1l1l().l1lll11l1l(Il1II11111lIl1l1lllllllI11I.class)
         )) {
         Rotation var4 = this.ll1lllIllIlllI1lI1I1I1Ill1l1();
         Rotation var6 = GB.II1Il11l111II11IIl(GB.IIIl11IIII11llIIl111l(), var4);
         II1Il11l111II11IIl.l1I1IlllIlI()
            .PotionItemFilter()
            .II1Il11l111II11IIl(new lllllIIII1l1111IllI(var6, () -> var6, GB.IIIl11IIII11llIIl111l()), 20, this);
      }

      this.lIIIII111I1II = false;
      if (!GC.options.useKey.isPressed()
         && GC.player.isUsingItem()
         && (
            II1Il11l111II11IIl.l1I1IlllIlI().PotionItemFilter().II1lllll1Il1Il11II() != null
               || this.aim.isEnabled() && this.III11I1I1l1IIlll1IIIlII()
         )) {
         Rotation var5 = this.ll1lllIllIlllI1lI1I1I1Ill1l1();
         if (!II1Il11l111II11IIl.l1I1IlllIlI()
            .PotionItemFilter()
            .I1IIIII1IIlIIllIlI1I1l1l1lIII()
            .CosmeticsConfig(var5)
            .IIIII1111111I11l1l1I1l1I1lI1l(5.0F)) {
            Rotation var7 = GB.II1Il11l111II11IIl(GB.IIIl11IIII11llIIl111l(), var5);
            II1Il11l111II11IIl.l1I1IlllIlI()
               .PotionItemFilter()
               .II1Il11l111II11IIl(new lllllIIII1l1111IllI(var7, () -> var7, GB.IIIl11IIII11llIIl111l()), 20, this);
            this.lIIIII111I1II = true;
         }
      }
   }

   private static int __aetherealVaultGate() {
      return 23070;
   }
}
