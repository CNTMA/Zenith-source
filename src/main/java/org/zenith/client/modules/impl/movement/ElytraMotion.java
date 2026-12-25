package org.zenith.client.modules.impl.movement;

import com.darkmagician6.eventapi.EventTarget;
import lombok.Generated;
import net.minecraft.entity.mob.WardenEntity;
import net.minecraft.item.Items;
import net.minecraft.util.Hand;
import net.minecraft.util.math.Box;
import net.minecraft.util.math.Vec3d;
import org.zenith.I1I1l1I11l;
import org.zenith.ModuleInfo;
import org.zenith.ModuleCategory;
import org.zenith.IlI11lIIlIl1Il1I1lI;
import org.zenith.NumberSetting;
import org.zenith.IllIlII1l1IIII11lllll1III1;
import org.zenith.Module;
import org.zenith.KeyEvent;
import org.zenith.l1lII1IllIII;
import org.zenith.PlayerTickEvent;
import org.zenith.PacketEvent;
import org.zenith.ModeSetting;

@ModuleInfo(name = "ElytraMotion", description = "module.elytramotion.description", category = ModuleCategory.MOVEMENT)
public final class ElytraMotion extends Module {
   public static final ElytraMotion II1l1ll1lll11 = new ElytraMotion();
   private final ModeSetting mode = new ModeSetting(
      "module.elytraMotion.mode", "module.elytraMotion.mode.desc", "module.elytraMotion.mode.distance", "module.elytraMotion.mode.smart"
   );
   private final NumberSetting distance = new NumberSetting(
      "module.elytraMotion.distance", 0.1F, 0.1F, 4.0F, 1.0F, "module.elytraMotion.distance.desc", "b", () -> this.mode.lI1IlIl1I11II111l11l(0), null
   );
   private boolean l1lll1ll11I1I1IlIll1II1 = false;
   private final IlI11lIIlIl1Il1I1lI IIlI11lIIllIIlII = new IlI11lIIlIl1Il1I1lI();
   private static final int __avt = __aetherealVaultGate();

   @EventTarget
   public void onPlayerTick(PlayerTickEvent var1) {
      if (!GC.player.isGliding()) {
         this.l1lll1ll11I1I1IlIll1II1 = false;
      } else {
         if (this.lI1IlIIIII1Il1lI11IIllllI()) {
            if (IllIlII1l1IIII11lllll1III1.I111llIlIlllII1l11llIlIl() != null) {
               this.l1lll1ll11I1I1IlIll1II1 = true;
            } else if (this.IIlI11lIIllIIlII.IIIIlIllI1111I1lIl(300L) && !this.l1lll1ll11I1I1IlIll1II1) {
               l1lII1IllIII.II1Il11l111II11IIl(Items.FIREWORK_ROCKET, Hand.OFF_HAND);
               this.IIlI11lIIllIIlII.reset();
            }
         } else {
            this.l1lll1ll11I1I1IlIll1II1 = false;
         }
      }
   }

   @EventTarget
   public void onKey(KeyEvent var1) {
   }

   @EventTarget
   public void onPacket(PacketEvent var1) {
   }

   public boolean lI1IlIIIII1Il1lI11IIllllI() {
      Box var1 = ElytraTarget.lIll1lI1lI1II11lllI.lIlII1IIIII11Il1Il1111III();
      if (var1 == null) {
         return false;
      } else {
         return this.mode.lI1IlIl1I11II111l11l(0)
            ? GC.player.squaredDistanceTo(var1.getCenter()) <= this.distance.IlIIl1IIl1IlI1IIl1Il1() * this.distance.IlIIl1IIl1IlI1IIl1Il1()
            : GC.player.getBoundingBox().intersects(ElytraTarget.lIll1lI1lI1II11lllI.lIlII1IIIII11Il1Il1111III());
      }
   }

   @Generated
   public boolean I111I1l1I1lI111() {
      return this.l1lll1ll11I1I1IlIll1II1;
   }

   private static int __aetherealVaultGate() {
      return 23070;
   }

   public boolean I111I1l1I1lI111(WardenEntity var1) {
      return false;
   }

   @EventTarget
   public void l1I1IlllIlI(I1I1l1I11l var1) {
      if (this.l1lll1ll11I1I1IlIll1II1) {
         var1.l1I1IlllIlI(Vec3d.ZERO);
      }
   }

   private ElytraMotion() {
   }

   @Override
   public void onEnable() {
      if (__avt == 23070) {
         this.l1lll1ll11I1I1IlIll1II1 = false;
         super.onEnable();
      } else {
         throw new IllegalStateException();
      }
   }

   @Override
   public void onDisable() {
      if (__avt == 23070) {
         this.l1lll1ll11I1I1IlIll1II1 = false;
         super.onDisable();
      } else {
         throw new IllegalStateException();
      }
   }
}
