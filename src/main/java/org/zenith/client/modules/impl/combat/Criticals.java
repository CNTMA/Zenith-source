package org.zenith.client.modules.impl.combat;

import com.darkmagician6.eventapi.EventTarget;
import lombok.Generated;
import net.minecraft.block.Blocks;
import net.minecraft.entity.effect.StatusEffects;
import net.minecraft.network.packet.c2s.play.PlayerInteractEntityC2SPacket;
import net.minecraft.network.packet.c2s.play.PlayerInteractEntityC2SPacket.Handler;
import net.minecraft.network.packet.c2s.play.PlayerMoveC2SPacket.PositionAndOnGround;
import net.minecraft.util.Hand;
import net.minecraft.util.math.Vec3d;
import org.zenith.ModuleInfo;
import org.zenith.ModuleCategory;
import org.zenith.ListSetting;
import org.zenith.IllIlII1l1IIII11lllll1III1;
import org.zenith.Module;
import org.zenith.l1I11III1lllIII1l;
import org.zenith.PlayerTickEvent;
import org.zenith.lIlIIlI1IlllI11;
import org.zenith.llI11lIll1I11ll1lII;
import org.zenith.PacketEvent;
import org.zenith.lllll1l1I11I1Il1111IIl1I111I;

@ModuleInfo(name = "Criticals", category = ModuleCategory.COMBAT, description = "module.criticals.description")
public final class Criticals extends Module {
   public static final Criticals lI1Il1llIIlI1l1l1I11Ill11IIl1I = new Criticals();
   private static final String l11Ill1II1 = "module.criticals.packet";
   private static final String I1ll1I1III = "module.criticals.cooldownTimer";
   private static final String llIlIlII1l11IIIIIll111II1l = "module.criticals.levitation";
   private static final String l11l1lIIll111IlII = "module.criticals.web";
   private static final double I1llll1ll11IIll1 = 120.0;
   private static final double llllI1II11II1llllIIII = 15.0;
   private static final double lI1ll11111ll1ll11lI11 = 50.0;
   private static final float lIIlI1lI1lI1I1 = 0.3F;
   private static final float llIll11III = 6.0F;
   private static final int Ill11llI1ll11l1l = 16;
   private static final double I1l1IIII11 = 10.0;
   private final ListSetting mode = new ListSetting(
      "module.criticals.mode",
      "module.criticals.mode.desc",
      ListSetting.II1Il11l111II11IIl.Ill111IlI11l("module.criticals.packet", true),
      ListSetting.II1Il11l111II11IIl.Ill111IlI11l("module.criticals.cooldownTimer", false),
      ListSetting.II1Il11l111II11IIl.Ill111IlI11l("module.criticals.levitation", false),
      ListSetting.II1Il11l111II11IIl.Ill111IlI11l("module.criticals.web", false)
   );
   private boolean IIIlI1l1IIlllll;
   private boolean lIlIlII111;
   private double I1Il1lIIIIIlllIlllI;
   private double IIIllI11l11111l1;
   private long llIlllll1I11IIllII11I1;
   private static final int __avt = __aetherealVaultGate();

   private static boolean II1Il11l111II11IIl(PlayerInteractEntityC2SPacket var0) {
      final boolean[] var1 = new boolean[]{false};
      var0.handle(new Handler() {
         private static final int __avt = 23070;

         private static int __aetherealVaultGate() {
            return 23070;
         }

         public void interact(Hand hand) {
            if (__avt != 23070) {
               throw new IllegalStateException();
            }
         }

         public void interactAt(Hand hand, Vec3d pos) {
            if (__avt != 23070) {
               throw new IllegalStateException();
            }
         }

         public void attack() {
            var1[0] = true;
         }
      });
      return var1[0];
   }

   @Override
   public void onDisable() {
      this.lI1II1ll1IIlI1l1lIl1(1.0F);
      this.lIlII1IIlll();
      super.onDisable();
   }

   public boolean lI1lIIl1Il1l1IIII11l1() {
      return this.isEnabled() && this.mode.lIl1I1I1l1Il("module.criticals.cooldownTimer") && Aura.lIII11IlIIIlIIl1llllI11I.II1IlII11I1();
   }

   @Generated
   public double llll1IIIlI11III() {
      return this.IIIllI11l11111l1;
   }

   public boolean lI11I111IIlII11I1ll11l() {
      return GC.player != null && !this.lI1lIIl1Il1l1IIII11l1()
         ? this.mode.lIl1I1I1l1Il("module.criticals.packet") && !GC.player.isOnGround()
            || this.mode.lIl1I1I1l1Il("module.criticals.levitation") && GC.player.hasStatusEffect(StatusEffects.LEVITATION)
            || this.mode.lIl1I1I1l1Il("module.criticals.web") && IllIlII1l1IIII11lllll1III1.I1l11IIlIIIll1l1lI1II(Blocks.COBWEB)
         : false;
   }

   private float lI1IlIl1I11II111l11l(double var1, double var3) {
      double var5 = var3 + 10.0;
      if (!(var1 <= 0.0) && !(var5 <= var1)) {
         float var7 = (float)(var1 / var5);
         return var7 < 0.3F ? 1.0F : var7;
      } else {
         return 1.0F;
      }
   }

   @Generated
   public double l1l1IIlII1l1Ill11l1lIII11I1() {
      return this.I1Il1lIIIIIlllIlllI;
   }

   private static int __aetherealVaultGate() {
      return 23070;
   }

   @Generated
   public boolean l11l1Ill1l1II1II1IlIll1III1() {
      return this.IIIlI1l1IIlllll;
   }

   private void lIlII1IIlll() {
      this.IIIlI1l1IIlllll = false;
      this.I1Il1lIIIIIlllIlllI = 0.0;
      this.IIIllI11l11111l1 = 0.0;
      this.llIlllll1I11IIllII11I1 = 0L;
   }

   private void lI1II1ll1IIlI1l1lIl1(float var1) {
      if (var1 != 1.0F || this.lIlIlII111) {
         lllll1l1I11I1Il1111IIl1I111I.IllIl11l111Il11IlI1Il(var1);
         this.lIlIlII111 = var1 != 1.0F;
      }
   }

   @Generated
   public boolean Il1lIlll1() {
      return this.lIlIlII111;
   }

   public boolean I1IlII1l1l1lll(float var1) {
      if (!this.lI1lIIl1Il1l1IIII11l1()) {
         return true;
      } else {
         this.I1Il1lIIIIIlllIlllI = Aura.lIII11IlIIIlIIl1llllI11I.llll11l11l11IlIl1III();
         llI11lIll1I11ll1lII var2 = this.I1111l1IIIlllllI1II11l1Il111I();
         if (GC.player == null) {
            return false;
         } else if (var1 > 0.0F) {
            return var2.l1I1lI1I11(this.I1Il1lIIIIIlllIlllI, var1 / lllll1l1I11I1Il1111IIl1I111I.llIIl1111l());
         } else {
            return GC.player.fallDistance <= 0.0 ? false : var2.l1I1lI1I11(this.I1Il1lIIIIIlllIlllI, 0.0);
         }
      }
   }

   private double Illll1IlI1llIl1() {
      return Math.max(0.0, this.IIIllI11l11111l1 - 15.0);
   }

   @Generated
   public long IllIII1lI1() {
      return this.llIlllll1I11IIllII11I1;
   }

   @Generated
   public ListSetting llllIIl() {
      return this.mode;
   }

   private llI11lIll1I11ll1lII I1111l1IIIlllllI1II11l1Il111I() {
      return org.zenith.II1Il11l111II11IIl.l1I1IlllIlI().lI1IlIl1I11II111l11l().I1111l1IIIlllllI1II11l1Il111I();
   }

   private float IllIIlIlllIIIIl1lIIl(long var1) {
      if (GC.player != null && !GC.player.isOnGround()) {
         double var3 = var1 / 1000000.0;
         double var5 = this.I1IlIlll1I11l11I1IllI1llIIIIIl();
         if (GC.player.fallDistance > 0.0) {
            int var14 = Aura.lIII11IlIIIlIIl1llllI11I.I11ll1111lIl11I(16);
            return var14 < 0 ? 1.0F : this.lI1IlIl1I11II111l11l((var14 - var5) * 50.0, var3);
         } else if (GC.player.fallDistance != 0.0) {
            return 1.0F;
         } else {
            int[] var7 = Aura.lIII11IlIIIlIIl1llllI11I.l1lll1lllI1I11(16);
            if (var7 == null) {
               return 1.0F;
            } else {
               double var8 = (var7[0] - var5) * 50.0;
               double var10 = (var7[1] - var5) * 50.0;
               if (var3 + 10.0 > var10) {
                  return this.lI1IlIl1I11II111l11l(var10, var3);
               } else if (var3 > var8) {
                  return 1.0F;
               } else {
                  double var12 = Math.max(var3, var8 - this.Illll1IlI1llIl1());
                  if (var12 >= var8) {
                     return 1.0F;
                  } else {
                     return var12 <= 0.0 ? 6.0F : (float)Math.min(6.0, var8 / var12);
                  }
               }
            }
         }
      } else {
         return 1.0F;
      }
   }

   private float l1Il1I1I1I1I1l1l1llI111I(float var1) {
      if (var1 < 1.0F) {
         return Math.max(var1, 0.3F);
      } else if (var1 > 1.0F) {
         double var2 = this.Illll1IlI1llIl1();
         float var4 = var2 >= 50.0 ? 6.0F : (float)Math.min(6.0, 50.0 / (50.0 - var2));
         return Math.min(var1, var4);
      } else {
         return var1;
      }
   }

   @EventTarget
   public void onPacket(PacketEvent var1) {
      if (__avt != 23070) {
         throw new IllegalStateException();
      }

      if (var1.l1IlIl1lllllllI1l1()
         && GC.player != null
         && var1.lII11l1II11lllI111I1l1I1l1() instanceof PlayerInteractEntityC2SPacket var2
         && II1Il11l111II11IIl(var2)) {
         if (this.lI1lIIl1Il1l1IIII11l1()) {
            this.I1Il1lIIIIIlllIlllI = Aura.lIII11IlIIIlIIl1llllI11I.llll11l11l11IlIl1III();
            this.IIIlI1l1IIlllll = true;
            this.lI1II1ll1IIlI1l1lIl1(
               this.l1Il1I1I1I1I1l1l1llI111I(
                  this.IllIIlIlllIIIIl1lIIl(this.I1111l1IIIlllllI1II11l1Il111I().NetRegionManager(this.I1Il1lIIIIIlllIlllI, 0.0))
               )
            );
         } else {
            boolean var5 = this.mode.lIl1I1I1l1Il("module.criticals.levitation") && GC.player.hasStatusEffect(StatusEffects.LEVITATION);
            boolean var4 = this.mode.lIl1I1I1l1Il("module.criticals.web")
               && IllIlII1l1IIII11lllll1III1.I1l11IIlIIIll1l1lI1II(Blocks.COBWEB);
            if (!var5 && !var4) {
               if (this.mode.lIl1I1I1l1Il("module.criticals.packet") && !GC.player.isOnGround() && GC.player.fallDistance == 0.0) {
                  IllIlII1l1IIII11lllll1III1.II1Il11l111II11IIl(
                     -(GC.player.fallDistance = (float)lIlIIlI1IlllI11.UserSearchApi(1.0E-5F, 1.0E-4F)),
                     org.zenith.II1Il11l111II11IIl.l1I1IlllIlI()
                        .PotionItemFilter()
                        .I1IIIII1IIlIIllIlI1I1l1l1lIII()
                        .II1Il11l111II11IIl(
                           new l1I11III1lllIII1l(
                              (float)lIlIIlI1IlllI11.UserSearchApi(-0.001F, 0.001F),
                              (float)lIlIIlI1IlllI11.UserSearchApi(-0.001F, 0.001F)
                           )
                        )
                  );
               }
            } else {
               GC.player
                  .networkHandler
                  .sendPacket(
                     new PositionAndOnGround(
                        GC.player.getX(), GC.player.getY() - lIlIIlI1IlllI11.UserSearchApi(1.0E-5F, 1.0E-4F), GC.player.getZ(), false, false
                     )
                  );
            }
         }
      }
   }

   public float odlinl(double var1, double var3) {
      return 0.0F;
   }

   private void III11IIl11IlIlI1I() {
      long var1 = System.nanoTime();
      if (this.llIlllll1I11IIllII11I1 != 0L) {
         double var3 = (var1 - this.llIlllll1I11IIllII11I1) / 1000000.0 - 50.0;
         this.IIIllI11l11111l1 = Math.max(0.0, Math.min(120.0, this.IIIllI11l11111l1 + var3));
      }

      this.llIlllll1I11IIllII11I1 = var1;
   }

   private double I1IlIlll1I11l11I1IllI1llIIIIIl() {
      return Math.max(0.0, Math.min(0.99, GC.getRenderTickCounter().getTickProgress(true)));
   }

   @EventTarget
   public void onPlayerTick(PlayerTickEvent var1) {
      if (__avt != 23070) {
         throw new IllegalStateException();
      }

      if (GC.player != null && GC.world != null) {
         this.III11IIl11IlIlI1I();
         if (!this.lI1lIIl1Il1l1IIII11l1() || !Aura.lIII11IlIIIlIIl1llllI11I.isEnabled() || Aura.lIII11IlIIIlIIl1llllI11I.l1IlI11ll1l11II11() == null) {
            this.IIIlI1l1IIlllll = false;
         }

         if (!this.IIIlI1l1IIlllll) {
            this.lI1II1ll1IIlI1l1lIl1(1.0F);
         } else {
            llI11lIll1I11ll1lII var2 = this.I1111l1IIIlllllI1II11l1Il111I();
            this.I1Il1lIIIIIlllIlllI = Aura.lIII11IlIIIlIIl1llllI11I.llll11l11l11IlIl1III();
            long var3 = var2.NetRegionManager(this.I1Il1lIIIIIlllIlllI, 0.0);
            if (GC.player.fallDistance > 0.0 && var2.l1I1lI1I11(this.I1Il1lIIIIIlllIlllI, 0.0) && Aura.lIII11IlIIIlIIl1llllI11I.IlI1I1l1llI1I()) {
               this.IIIlI1l1IIlllll = false;
               this.lI1II1ll1IIlI1l1lIl1(1.0F);
            } else {
               this.lI1II1ll1IIlI1l1lIl1(this.l1Il1I1I1I1I1l1l1llI111I(this.IllIIlIlllIIIIl1lIIl(var3)));
            }
         }
      }
   }

   private Criticals() {
   }

   @Override
   public void onEnable() {
      this.lIlII1IIlll();
      super.onEnable();
   }
}
