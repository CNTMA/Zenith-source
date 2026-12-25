package org.zenith.client.modules.impl.player;

import com.darkmagician6.eventapi.EventTarget;
import net.minecraft.block.BlockState;
import net.minecraft.block.Blocks;
import net.minecraft.item.ItemStack;
import net.minecraft.item.Items;
import net.minecraft.util.Hand;
import net.minecraft.util.hit.BlockHitResult;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.Direction;
import net.minecraft.util.math.Vec3d;
import org.zenith.I11IlIlI1II111IIIlIIlI1l;
import org.zenith.ModuleInfo;
import org.zenith.ModuleCategory;
import org.zenith.Module;
import org.zenith.PlayerTickEvent;
import org.zenith.Globals;
import project.weye.metadata.Allow2Generation;
import project.weye.metadata.Allow2Generation.GenerationLevel;

@ModuleInfo(name = "ClanUpgrade", category = ModuleCategory.PLAYER, description = "module.clanupgrade.description")
@Allow2Generation(level = GenerationLevel.FAST)
public final class ClanUpgrade extends Module implements Globals {
   public static final ClanUpgrade lIll111Il1IIIl = new ClanUpgrade();
   private static final float llll1lll1Il11lIl1Ill1ll111II = 90.0F;
   private static final float I11II1l1Il1IIll1I = 0.0F;
   private float I111llIII1Il1l11I11IlI1ll = 0.0F;
   private float llI1IIlIIl1IIlII1IIl1lI11 = 0.0F;
   private boolean I1IlI1Il11I1lIIl11l1lllI = false;
   private boolean lIl11IIIIlI1ll = false;
   private static final int __avt = __aetherealVaultGate();

   @Override
   public void onEnable() {
      super.onEnable();
      this.I1IlI1Il11I1lIIl11l1lllI = false;
      this.lIl11IIIIlI1ll = false;
      if (GC.player != null) {
         this.I111llIII1Il1l11I11IlI1ll = GC.player.getPitch();
         this.llI1IIlIIl1IIlII1IIl1lI11 = GC.player.getYaw();
      }
   }

   private void IlI11I1Il11(BlockPos var1) {
      GC.interactionManager.attackBlock(var1, Direction.UP);
      GC.player.swingHand(Hand.MAIN_HAND);
   }

   private void EventEntityHitBox(BlockPos var1) {
      if (__avt == 23070) {
         BlockPos var2 = var1.down();
         BlockState var3 = GC.world.getBlockState(var2);
         if (var3.isSolid()) {
            Vec3d var4 = new Vec3d(var2.getX() + 0.5, var2.getY() + 1.0, var2.getZ() + 0.5);
            BlockHitResult var5 = new BlockHitResult(var4, Direction.UP, var2, false);
            GC.interactionManager.interactBlock(GC.player, Hand.MAIN_HAND, var5);
            GC.player.swingHand(Hand.MAIN_HAND);
         }
      } else {
         throw new IllegalStateException();
      }
   }

   @Override
   public void onDisable() {
      super.onDisable();
      if (this.I1IlI1Il11I1lIIl11l1lllI && GC.player != null) {
         GC.player.setPitch(this.I111llIII1Il1l11I11IlI1ll);
         GC.player.setYaw(this.llI1IIlIIl1IIlII1IIl1lI11);
         this.I1IlI1Il11I1lIIl11l1lllI = false;
      }
   }

   private static int __aetherealVaultGate() {
      return 23070;
   }

   @EventTarget
   public void onPlayerTick(PlayerTickEvent var1) {
      if (__avt == 23070) {
         if (GC.player != null && GC.world != null && GC.interactionManager != null) {
            ItemStack var2 = GC.player.getStackInHand(Hand.MAIN_HAND);
            if (var2.getItem() != Items.REDSTONE) {
               if (!this.lIl11IIIIlI1ll) {
                  this.lIl11IIIIlI1ll = true;
                  I11IlIlI1II111IIIlIIlI1l.SimulatedPlayerInput("Возьмите редстоун в руку!");
               }
            } else {
               this.lIl11IIIIlI1ll = false;
               BlockPos var3 = GC.player.getBlockPos();
               BlockState var4 = GC.world.getBlockState(var3);
               if (!this.I1IlI1Il11I1lIIl11l1lllI) {
                  this.I111llIII1Il1l11I11IlI1ll = GC.player.getPitch();
                  this.llI1IIlIIl1IIlII1IIl1lI11 = GC.player.getYaw();
                  this.I1IlI1Il11I1lIIl11l1lllI = true;
               }

               GC.player.setPitch(90.0F);
               GC.player.setYaw(0.0F);
               if (var4.isAir()) {
                  this.EventEntityHitBox(var3);
               } else if (var4.getBlock() == Blocks.REDSTONE_WIRE) {
                  this.IlI11I1Il11(var3);
               }
            }
         }
      } else {
         throw new IllegalStateException();
      }
   }
}
