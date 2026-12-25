package org.zenith.client.modules.impl.movement;

import com.darkmagician6.eventapi.EventTarget;
import net.minecraft.network.packet.c2s.play.PlayerMoveC2SPacket;
import net.minecraft.util.hit.BlockHitResult;
import net.minecraft.util.hit.HitResult.Type;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.Vec3d;
import org.zenith.I1I1l1I11l;
import org.zenith.ModuleInfo;
import org.zenith.ModuleCategory;
import org.zenith.Rotation;
import org.zenith.IIIII1111111I11l1l1I1l1I1lI1l;
import org.zenith.NumberSetting;
import org.zenith.IllIlII1l1IIII11lllll1III1;
import org.zenith.Module;
import org.zenith.lIIII11lIIl1;
import org.zenith.PacketEvent;
import org.zenith.lllllIIII1l1111IllI;

@ModuleInfo(name = "WallBypass", description = "module.wallbypass.description", category = ModuleCategory.MOVEMENT)
public final class WallBypass extends Module {
   public static final WallBypass IIl1l1lI1I11llIlIl11 = new WallBypass();
   private static final double lIl1111Il1 = 3.0;
   private static final int lll1llIl1llIll = 70;
   private static final int[] lllII1Il11 = new int[]{15, 5, 1};
   private final NumberSetting attackDistance = new NumberSetting(
      "module.wallBypass.attackDistance", 3.0F, 3.0F, 6.0F, 0.1F, "module.wallBypass.attackDistance.desc", "b"
   );
   private Rotation llII1lIIlllI111IllIlI1111I1Il;
   private boolean lI1l1lI1llI11l11I1IllI11lII;
   private boolean III11Illl1I;
   private int IIIIl1l111Ill;
   private static final int __avt = __aetherealVaultGate();

   private static int __aetherealVaultGate() {
      return 23070;
   }

   @EventTarget
   public void l1lll11l1l(IIIII1111111I11l1l1I1l1I1lI1l var1) {
      if (!this.lI1l1lI1llI11l11I1IllI11lII || this.llII1lIIlllI111IllIlI1111I1Il == null || GC.player == null || GC.world == null) {
         this.setToggled(false);
      } else if (!this.III11Illl1I) {
         Rotation var2 = this.llII1lIIlllI111IllIlI1111I1Il;
         GA.II1Il11l111II11IIl(new lllllIIII1l1111IllI(var2, () -> var2, GB.IIIl11IIII11llIIl111l()), 70, this, 1);
         this.III11Illl1I = true;
      }
   }

   private boolean CloudSocial(Rotation var1) {
      if (GC.player != null && GC.world != null) {
         BlockHitResult var2 = lIIII11lIIl1.II1Il11l111II11IIl(GC.player.getCameraPosVec(1.0F), var1, 3.0, var0 -> true);
         return var2 != null && var2.getType() == Type.MISS && IllIlII1l1IIII11lllll1III1.ll1l1111ll1llII11llI11llIIII1(BlockPos.ofFloored(var2.getPos()));
      } else {
         return false;
      }
   }

   private Rotation IllI1l1l1(float var1, int var2) {
      int var3 = -90;

      while (var3 <= 90) {
         for (int var4 = 0; var4 < 360; var4 += var2) {
            Rotation var5 = new Rotation(var1 + var4, var3);
            if (this.CloudSocial(var5)) {
               return var5;
            }

            if (var4 != 0) {
               Rotation var6 = new Rotation(var1 - var4, var3);
               if (this.CloudSocial(var6)) {
                  return var6;
               }
            }
         }

         var3 += var2;
      }

      return null;
   }

   @EventTarget
   public void onPacket(PacketEvent var1) {
      if (var1.lII11l1II11lllI111I1l1I1l1() instanceof PlayerMoveC2SPacket) {
         if (this.IIIIl1l111Ill > 0) {
            if (this.III11Illl1I) {
               this.IIIIl1l111Ill--;
            }

            return;
         }

         var1.setCancelled(true);
      }
   }

   public float IIII1II1IIII11II1() {
      return this.attackDistance.IlIIl1IIl1IlI1IIl1Il1();
   }

   public boolean ModeSetting() {
      return this.isEnabled() && this.lI1l1lI1llI11l11I1IllI11lII && this.llII1lIIlllI111IllIlI1111I1Il != null && this.IIIIl1l111Ill <= 0;
   }

   private WallBypass() {
   }

   private Rotation I1lllII11Ill1Il11llIlIll1I1lI() {
      if (GC.player != null && GC.world != null) {
         Rotation var1 = GA.I1IIIII1IIlIIllIlI1I1l1l1lIII();
         float var2 = var1.I1lIlI1lI11I1lIIII();
         Rotation[] var3 = new Rotation[]{
            new Rotation(var2, -90.0F),
            new Rotation(var2, 90.0F),
            new Rotation(var2, 0.0F),
            new Rotation(GC.player.getYaw(), -90.0F),
            new Rotation(GC.player.getYaw(), 90.0F),
            new Rotation(GC.player.getYaw(), 0.0F)
         };

         for (Rotation var7 : var3) {
            if (this.CloudSocial(var7)) {
               return var7;
            }
         }

         for (int var12 : lllII1Il11) {
            Rotation var8 = this.IllI1l1l1(var2, var12);
            if (var8 != null) {
               return var8;
            }
         }

         return null;
      } else {
         return null;
      }
   }

   @Override
   public void onDisable() {
      if (__avt == 23070) {
         this.llII1lIIlllI111IllIlI1111I1Il = null;
         this.lI1l1lI1llI11l11I1IllI11lII = false;
         this.III11Illl1I = false;
         this.IIIIl1l111Ill = 0;
         super.onDisable();
      } else {
         throw new IllegalStateException();
      }
   }

   @EventTarget
   public void II1Il11l111II11IIl(I1I1l1I11l var1) {
      if (this.IIIIl1l111Ill <= 0) {
         var1.l1I1IlllIlI(Vec3d.ZERO);
      }
   }

   @Override
   public void onEnable() {
      if (__avt == 23070) {
         this.llII1lIIlllI111IllIlI1111I1Il = this.I1lllII11Ill1Il11llIlIll1I1lI();
         this.lI1l1lI1llI11l11I1IllI11lII = this.llII1lIIlllI111IllIlI1111I1Il != null;
         this.III11Illl1I = false;
         this.IIIIl1l111Ill = 1;
         if (!this.lI1l1lI1llI11l11I1IllI11lII) {
            this.setToggled(false);
         } else {
            super.onEnable();
         }
      } else {
         throw new IllegalStateException();
      }
   }
}
