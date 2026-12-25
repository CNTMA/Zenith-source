package org.zenith.client.modules.impl.movement;

import com.darkmagician6.eventapi.EventTarget;
import net.minecraft.block.Block;
import net.minecraft.block.Blocks;
import net.minecraft.item.Items;
import net.minecraft.util.Hand;
import net.minecraft.util.hit.BlockHitResult;
import net.minecraft.util.hit.HitResult;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.Direction;
import org.zenith.I1I1l1I11l;
import org.zenith.ModuleInfo;
import org.zenith.ModuleCategory;
import org.zenith.Module;
import org.zenith.l1lII1IllIII;
import org.zenith.PlayerTickEvent;
import project.weye.metadata.Allow2Generation;
import project.weye.metadata.Allow2Generation.GenerationLevel;

@ModuleInfo(name = "SlimeFlight", category = ModuleCategory.MOVEMENT, description = "module.slimeflight.description")
@Allow2Generation(level = GenerationLevel.FAST)
public final class SlimeFlight extends Module {
   public static final SlimeFlight Ill1l11IIll1lllI1lI1 = new SlimeFlight();
   int cooldown;
   boolean Ill1Il1lII1I = false;
   private static final int __avt = __aetherealVaultGate();

   private Block CosmeticsLoader(BlockPos var1) {
      if (__avt == 23070) {
         return GC.world.getBlockState(var1).getBlock();
      } else {
         throw new IllegalStateException();
      }
   }

   @EventTarget
   public void IllI1l1l1(I1I1l1I11l var1) {
      BlockPos var2 = new BlockPos(GC.player.getBlockX() + 1, GC.player.getBlockY(), GC.player.getBlockZ());
      BlockPos var3 = new BlockPos(GC.player.getBlockX(), GC.player.getBlockY(), GC.player.getBlockZ() + 1);
      BlockPos var4 = new BlockPos(GC.player.getBlockX() - 1, GC.player.getBlockY(), GC.player.getBlockZ());
      BlockPos var5 = new BlockPos(GC.player.getBlockX(), GC.player.getBlockY(), GC.player.getBlockZ() - 1);
      int var6 = l1lII1IllIII.II1Il11l111II11IIl(var0 -> GC.player.getInventory().getStack(var0).getItem() == Items.SLIME_BLOCK);
      HitResult var7 = GC.crosshairTarget;
      if (GC.player.horizontalCollision) {
         if (this.CosmeticsLoader(var2) == Blocks.SLIME_BLOCK
            || this.CosmeticsLoader(var3) == Blocks.SLIME_BLOCK
            || this.CosmeticsLoader(var4) == Blocks.SLIME_BLOCK
            || this.CosmeticsLoader(var5) == Blocks.SLIME_BLOCK) {
            if (!(GC.player.getVelocity().y <= -1.0)) {
               if (var7 instanceof BlockHitResult var8) {
                  Direction var9 = var8.getSide();
                  if (this.CosmeticsLoader(var8.getBlockPos()) == Blocks.AIR) {
                     return;
                  }

                  BlockHitResult var10 = new BlockHitResult(var8.getPos(), var9, var8.getBlockPos(), true);
                  if (var6 != -1) {
                     GC.player.getInventory().setSelectedSlot(var6);
                  }

                  this.Ill1Il1lII1I = true;
                  if (this.cooldown >= 1) {
                     GC.interactionManager.interactBlock(GC.player, Hand.MAIN_HAND, var10);
                     GC.player.setVelocity(GC.player.getVelocity().x, 0.62, GC.player.getVelocity().z);
                     GC.player.swingHand(Hand.MAIN_HAND);
                     this.cooldown = 0;
                  } else {
                     this.cooldown++;
                  }
               }
            }
         }
      }
   }

   private static int __aetherealVaultGate() {
      return 23070;
   }

   @EventTarget
   public void onPlayerTick(PlayerTickEvent var1) {
      if (__avt == 23070) {
         if (this.Ill1Il1lII1I) {
            GC.player.setPitch(60.0F);
            this.Ill1Il1lII1I = false;
         }
      } else {
         throw new IllegalStateException();
      }
   }
}
