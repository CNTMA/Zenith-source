package org.zenith.client.modules.impl.combat;

import com.darkmagician6.eventapi.EventTarget;
import net.minecraft.block.Blocks;
import net.minecraft.entity.decoration.EndCrystalEntity;
import net.minecraft.item.Items;
import net.minecraft.screen.slot.Slot;
import net.minecraft.util.Hand;
import net.minecraft.util.hit.BlockHitResult;
import net.minecraft.util.hit.EntityHitResult;
import net.minecraft.util.math.BlockPos;
import org.zenith.I111Ill1lIllIIIl;
import org.zenith.I1I111ll;
import org.zenith.I1I1lIllIllll11;
import org.zenith.ModuleInfo;
import org.zenith.ModuleCategory;
import org.zenith.I1lllII11Il;
import org.zenith.Rotation;
import org.zenith.IIIII1111111I11l1l1I1l1I1lI1l;
import org.zenith.IllIlII1l1IIII11lllll1III1;
import org.zenith.Module;
import org.zenith.l1IlI1lll;
import org.zenith.l1lII1IllIII;
import org.zenith.ll1I1II1Il;
import org.zenith.lllllIIII1l1111IllI;

@ModuleInfo(name = "AutoExplosion", description = "module.autoexplosion.description", category = ModuleCategory.COMBAT)
public final class AutoExplosion extends Module {
   public static final AutoExplosion ll111ll1Il11lIlI = new AutoExplosion();
   private int ticks = 0;
   private BlockPos IIlllllllllII1 = null;
   private BlockPos Il1I1ll1l1II1I1 = null;
   int I11111lI1l1I1l = 0;
   private Slot l11I11l1l11lll1llIlIIIIl = null;
   private static final int __avt = __aetherealVaultGate();

   @EventTarget
   public void l1I1IlllIlI(l1IlI1lll var1) {
      if (!var1.isCancelled()
         && this.IIlllllllllII1 != null
         && this.I11111lI1l1I1l > 0
         && GC.crosshairTarget instanceof EntityHitResult var2
         && var2.getEntity() instanceof EndCrystalEntity) {
         I1I1lIllIllll11.l1lll11l1l(var2.getEntity());
         this.IIlllllllllII1 = null;
         var1.setCancelled(true);
      }

      if (this.ticks > 0) {
         this.ticks--;
      }

      if (this.ticks <= 0) {
         this.Il1I1ll1l1II1I1 = null;
         if (this.l11I11l1l11lll1llIlIIIIl != null && I111Ill1lIllIIIl.IllI1l1l1(AutoExplosion.class)) {
            Slot var6 = this.l11I11l1l11lll1llIlIIIIl;
            I111Ill1lIllIIIl.II1Il11l111II11IIl(AutoExplosion.class, () -> l1lII1IllIII.II1Il11l111II11IIl(var6, Hand.MAIN_HAND, true));
            this.l11I11l1l11lll1llIlIIIIl = null;
         }
      } else if (this.Il1I1ll1l1II1I1 != null) {
         Slot var5 = l1lII1IllIII.l11IllI1I11(Items.END_CRYSTAL);
         if (var5 != null) {
            if (!var1.isCancelled()
               && GC.crosshairTarget instanceof BlockHitResult var7
               && GC.world.getBlockState(var7.getBlockPos()).getBlock() == Blocks.OBSIDIAN) {
               if (GC.player.getMainHandStack().getItem() == Items.END_CRYSTAL) {
                  IllIlII1l1IIII11lllll1III1.II1Il11l111II11IIl(var7, Hand.MAIN_HAND);
                  var1.setCancelled(true);
                  this.IIlllllllllII1 = var7.getBlockPos().up();
                  this.Il1I1ll1l1II1I1 = null;
                  this.ticks = -4;
               } else if (I111Ill1lIllIIIl.lIIl11l111lIIl1ll(AutoExplosion.class)) {
                  I111Ill1lIllIIIl.II1Il11l111II11IIl(AutoExplosion.class, () -> l1lII1IllIII.II1Il11l111II11IIl(var5, Hand.MAIN_HAND, true));
                  if (this.l11I11l1l11lll1llIlIIIIl == null) {
                     this.l11I11l1l11lll1llIlIIIIl = var5;
                  }
               }
            }
         }
      }
   }

   @EventTarget
   public void l1I1IlllIlI(ll1I1II1Il var1) {
      if (var1.lII111IlIl1l1l() instanceof EndCrystalEntity var2 && var2.getBlockPos().equals(this.IIlllllllllII1)) {
         this.I11111lI1l1I1l = 4;
      }
   }

   private static int __aetherealVaultGate() {
      return 23070;
   }

   @EventTarget
   public void IllI1l1l1(IIIII1111111I11l1l1I1l1I1lI1l var1) {
      if (__avt == 23070) {
         if (this.Il1I1ll1l1II1I1 != null) {
            Rotation var2 = GA.I1IIIII1IIlIIllIlI1I1l1l1lIII()
               .II1Il11l111II11IIl(
                  org.zenith.II1Il11l111II11IIl.l1I1IlllIlI()
                     .PotionItemFilter()
                     .I1IIIII1IIlIIllIlI1I1l1l1lIII()
                     .CosmeticsConfig(I1I111ll.lI1lIIlIIll1(this.Il1I1ll1l1II1I1.toCenterPos().add(0.0, 0.5, 0.0)))
               );
            GA.II1Il11l111II11IIl(new lllllIIII1l1111IllI(var2, () -> var2, GB.IIIl11IIII11llIIl111l()), 4, this, 1);
         }

         if (this.IIlllllllllII1 != null) {
            if (this.I11111lI1l1I1l > 0) {
               Rotation var3 = GA.I1IIIII1IIlIIllIlI1I1l1l1lIII()
                  .II1Il11l111II11IIl(
                     org.zenith.II1Il11l111II11IIl.l1I1IlllIlI()
                        .PotionItemFilter()
                        .I1IIIII1IIlIIllIlI1I1l1l1lIII()
                        .CosmeticsConfig(I1I111ll.lI1lIIlIIll1(this.IIlllllllllII1.toCenterPos().add(0.0, 1.2F, 0.0)))
                  );
               GA.II1Il11l111II11IIl(new lllllIIII1l1111IllI(var3, () -> var3, GB.IIIl11IIII11llIIl111l()), 4, this, 1);
               this.I11111lI1l1I1l--;
            }
         }
      } else {
         throw new IllegalStateException();
      }
   }

   @EventTarget
   public void II1Il11l111II11IIl(I1lllII11Il var1) {
      if (__avt == 23070) {
         if (!CrystalAura.lllI1ll1IlI1l1111IlIlII.isEnabled()) {
            if (var1.IIIlIII1llI1I1ll11Il1lII().getBlock() == Blocks.OBSIDIAN) {
               this.ticks = 5;
               Slot var2 = l1lII1IllIII.l11IllI1I11(Items.END_CRYSTAL);
               if (var2 == null) {
                  return;
               }

               this.Il1I1ll1l1II1I1 = var1.IlII1Ill();
            }
         }
      } else {
         throw new IllegalStateException();
      }
   }
}
