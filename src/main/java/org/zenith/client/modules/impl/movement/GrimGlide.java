package org.zenith.client.modules.impl.movement;

import com.darkmagician6.eventapi.EventTarget;
import net.minecraft.network.packet.c2s.play.PlayerMoveC2SPacket;
import net.minecraft.network.packet.c2s.play.PlayerMoveC2SPacket.OnGroundOnly;
import net.minecraft.network.packet.s2c.play.PlayerPositionLookS2CPacket;
import net.minecraft.util.math.Vec3d;
import org.zenith.ModuleInfo;
import org.zenith.ModuleCategory;
import org.zenith.IlII11Il1lIllI1II;
import org.zenith.NumberSetting;
import org.zenith.Module;
import org.zenith.lIIIl1IllIlIIll1II;
import org.zenith.PlayerTickEvent;
import org.zenith.PacketEvent;
import org.zenith.lllll1l1I11I1Il1111IIl1I111I;

@ModuleInfo(name = "Grim Glide", category = ModuleCategory.MOVEMENT, description = "module.grimglide.description")
public final class GrimGlide extends Module {
   public static final GrimGlide I111lllIl1IlII11111lll = new GrimGlide();
   private final NumberSetting timerBoost = new NumberSetting(
      "module.grimGlide.timerBoost", 1.5F, 1.0F, 5.0F, 0.1F, "module.grimGlide.timerBoost.desc", "x"
   );
   private final NumberSetting timerReset = new NumberSetting(
      "module.grimGlide.timerReset", 0.5F, 0.0F, 0.9F, 0.01F, "module.grimGlide.timerReset.desc", "x"
   );
   private int IIlIllIII1IlIl;
   private boolean l1llll1l1I;
   private int IIIll11111lIl;
   private boolean Ill111l1I11l1l1IIllI1I;
   private static final int __avt = __aetherealVaultGate();

   public Vec3d l1I1IlllIlI(Vec3d var1, Vec3d var2, Vec3d var3) {
      if (this.isEnabled() && GC.player != null) {
         Vec3d var4 = lIIIl1IllIlIIll1II.l1I1IlllIlI(GC.player, var1, var3, 3.2);
         if (this.IIlIllIII1IlIl >= 1) {
            double var5 = Math.toRadians(GC.player.getYaw());
            return var4.multiply(0.99F, 0.98F, 0.99F).add(-Math.sin(var5) * 0.09F, 0.03F, Math.cos(var5) * 0.09F);
         } else {
            return var4.multiply(0.3F, 0.3F, 0.3F);
         }
      } else {
         return var2;
      }
   }

   @Override
   public void onEnable() {
      if (__avt == 23070) {
         this.IIlIllIII1IlIl = 0;
         this.l1llll1l1I = false;
         this.IIIll11111lIl = 0;
         this.Ill111l1I11l1l1IIllI1I = false;
         super.onEnable();
      } else {
         throw new IllegalStateException();
      }
   }

   private GrimGlide() {
   }

   @EventTarget
   public void onPacket(PacketEvent var1) {
      if (GC.player != null) {
         if (var1.Ill1ll1I11l1lllIIl() && var1.lII11l1II11lllI111I1l1I1l1() instanceof PlayerPositionLookS2CPacket) {
            GC.execute(() -> {
               this.IIlIllIII1IlIl = 2;
               this.l1llll1l1I = true;
               if (this.IIIll11111lIl % 2 == 1) {
                  this.IIIll11111lIl++;
               }
            });
         } else {
            if (var1.l1IlIl1lllllllI1l1()
               && var1.lII11l1II11lllI111I1l1I1l1() instanceof PlayerMoveC2SPacket var2
               && !IlII11Il1lIllI1II.I11I1lI1I1().contains(var2)) {
               if (GC.player.isGliding() && this.IIlIllIII1IlIl == 0 && !this.l1llll1l1I) {
                  var1.II1Il11l111II11IIl(new OnGroundOnly(true, true));
               }

               this.l1llll1l1I = false;
            }
         }
      }
   }

   @EventTarget
   public void onPlayerTick(PlayerTickEvent var1) {
      if (this.IIlIllIII1IlIl > 0) {
         this.IIlIllIII1IlIl--;
      }

      boolean var2 = GC.player != null && GC.world != null && GC.player.isGliding();
      if (!var2) {
         if (this.Ill111l1I11l1l1IIllI1I) {
            lllll1l1I11I1Il1111IIl1I111I.IllIl11l111Il11IlI1Il(1.0F);
            this.Ill111l1I11l1l1IIllI1I = false;
         }
      } else {
         lllll1l1I11I1Il1111IIl1I111I.IllIl11l111Il11IlI1Il(
            this.IIIll11111lIl % 2 == 0 ? this.timerBoost.IlIIl1IIl1IlI1IIl1Il1() : this.timerReset.IlIIl1IIl1IlI1IIl1Il1()
         );
         this.Ill111l1I11l1l1IIllI1I = true;
         this.IIIll11111lIl++;
      }
   }

   @Override
   public void onDisable() {
      if (__avt == 23070) {
         if (this.Ill111l1I11l1l1IIllI1I) {
            lllll1l1I11I1Il1111IIl1I111I.IllIl11l111Il11IlI1Il(1.0F);
            this.Ill111l1I11l1l1IIllI1I = false;
         }

         super.onDisable();
      } else {
         throw new IllegalStateException();
      }
   }

   private static int __aetherealVaultGate() {
      return 23070;
   }
}
