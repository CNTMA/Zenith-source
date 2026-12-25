package org.zenith.client.modules.impl.misc;

import com.darkmagician6.eventapi.EventTarget;
import net.minecraft.block.BlockState;
import net.minecraft.block.EnderChestBlock;
import net.minecraft.block.entity.BlockEntity;
import net.minecraft.inventory.Inventory;
import net.minecraft.util.hit.BlockHitResult;
import net.minecraft.util.hit.HitResult.Type;
import org.zenith.ModuleInfo;
import org.zenith.ModuleCategory;
import org.zenith.II1Il11l111II11IIl;
import org.zenith.Rotation;
import org.zenith.Module;
import org.zenith.lIIII11lIIl1;
import org.zenith.ll1l1II1ll1lI1Il;
import project.weye.metadata.Allow2Generation;
import project.weye.metadata.Allow2Generation.GenerationLevel;

@ModuleInfo(name = "OpenWals", category = ModuleCategory.MISC, description = "module.openwals.description")
@Allow2Generation(level = GenerationLevel.FAST)
public final class OpenWals extends Module {
   public static final OpenWals lIl1111IIIlI1Il = new OpenWals();
   private static final int __avt = __aetherealVaultGate();

   private static int __aetherealVaultGate() {
      return 23070;
   }

   private OpenWals() {
   }

   private boolean l1lll11l1l(BlockHitResult var1) {
      if (__avt != 23070) {
         throw new IllegalStateException();
      }

      if (var1 != null && var1.getType() == Type.BLOCK) {
         BlockState var2 = GC.world.getBlockState(var1.getBlockPos());
         if (var2.getBlock() instanceof EnderChestBlock) {
            return true;
         }

         BlockEntity var3 = GC.world.getBlockEntity(var1.getBlockPos());
         return var3 instanceof Inventory && var2.createScreenHandlerFactory(GC.world, var1.getBlockPos()) != null;
      } else {
         return false;
      }
   }

   public boolean II1Il11l111II11IIl(BlockHitResult var1) {
      return false;
   }

   @EventTarget
   public void II1Il11l111II11IIl(ll1l1II1ll1lI1Il var1) {
      if (__avt == 23070) {
         if (GC.player != null && GC.world != null) {
            Rotation var2 = II1Il11l111II11IIl.l1I1IlllIlI().PotionItemFilter().I1IIIII1IIlIIllIlI1I1l1l1lIII();
            BlockHitResult var3 = lIIII11lIIl1.II1Il11l111II11IIl(GC.player.getCameraPosVec(1.0F), var2, GC.player.getBlockInteractionRange(), this::l1lll11l1l);
            if (var3 != null && var3.getType() == Type.BLOCK) {
               GC.crosshairTarget = var3;
            }
         }
      } else {
         throw new IllegalStateException();
      }
   }
}
