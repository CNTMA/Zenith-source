package org.zenith.client.modules.impl.movement;

import com.darkmagician6.eventapi.EventTarget;
import net.minecraft.entity.EquipmentSlot;
import net.minecraft.item.ItemStack;
import net.minecraft.item.Items;
import org.zenith.ModuleInfo;
import org.zenith.ModuleCategory;
import org.zenith.Rotation;
import org.zenith.IIIII1111111I11l1l1I1l1I1lI1l;
import org.zenith.IllIlII1l1IIII11lllll1III1;
import org.zenith.Module;
import org.zenith.PlayerTickEvent;
import org.zenith.PlayerInputEvent;
import org.zenith.lllllIIII1l1111IllI;

@ModuleInfo(name = "ElytraFly", category = ModuleCategory.MOVEMENT, description = "module.elytrafly.description")
public final class ElytraFly extends Module {
   public static final ElytraFly IIl1Ill1ll1II1lIIIlI1Il11l1I1l = new ElytraFly();
   boolean I1l11lI1I11II1lIl1ll = false;
   private static final int __avt = __aetherealVaultGate();

   private ElytraFly() {
   }

   @EventTarget
   public void lIIl11l111lIIl1ll(IIIII1111111I11l1l1I1l1I1lI1l var1) {
      Gy.PotionItemFilter()
         .II1Il11l111II11IIl(
            new lllllIIII1l1111IllI(
               new Rotation(GC.player.getYaw(), 0.0F), () -> new Rotation(GC.player.getYaw(), 0.0F), GB.IIIl11IIII11llIIl111l()
            ),
            2,
            this
         );
   }

   private static int __aetherealVaultGate() {
      return 23070;
   }

   @EventTarget
   public void onPlayerTick(PlayerTickEvent var1) {
      if (GC.player != null && GC.world != null) {
         ItemStack var2 = GC.player.getEquippedStack(EquipmentSlot.CHEST);
         if (var2.isOf(Items.ELYTRA)) {
            if (GC.player.isGliding()) {
               GC.player.setVelocity(GC.player.getVelocity().x, GC.player.getVelocity().y + 0.0305, GC.player.getVelocity().z);
            }
         }
      }
   }

   @Override
   public void onDisable() {
      if (__avt == 23070) {
         this.I1l11lI1I11II1lIl1ll = false;
         super.onDisable();
      } else {
         throw new IllegalStateException();
      }
   }

   @EventTarget
   public void onPlayerInput(PlayerInputEvent var1) {
      if (__avt == 23070) {
         if (GC.player != null) {
            ItemStack var2 = GC.player.getEquippedStack(EquipmentSlot.CHEST);
            if (var2.isOf(Items.ELYTRA)) {
               if (GC.player.isOnGround()) {
                  var1.l1IIl11lI(true);
                  this.I1l11lI1I11II1lIl1ll = true;
               } else if (!GC.player.isGliding()) {
                  if (!this.I1l11lI1I11II1lIl1ll) {
                     IllIlII1l1IIII11lllll1III1.lll1I1llIl1l1lIIl1lI1();
                  } else {
                     this.I1l11lI1I11II1lIl1ll = false;
                  }
               } else {
                  this.I1l11lI1I11II1lIl1ll = false;
               }
            }
         }
      } else {
         throw new IllegalStateException();
      }
   }
}
