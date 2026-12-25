package org.zenith.client.modules.impl.misc;

import com.darkmagician6.eventapi.EventTarget;
import java.lang.runtime.ObjectMethods;
import java.util.ArrayList;
import java.util.List;
import net.minecraft.network.packet.c2s.play.PlayerMoveC2SPacket.Full;
import org.zenith.Color;
import org.zenith.I11IlIlI1II111IIIlIIlI1l;
import org.zenith.ModuleInfo;
import org.zenith.ModuleCategory;
import org.zenith.I1llIl11Il;
import org.zenith.KeybindSetting;
import org.zenith.IllIlII1l1IIII11lllll1III1;
import org.zenith.Module;
import org.zenith.KeyEvent;
import org.zenith.PlayerTickEvent;
import org.zenith.RenderScreenEvent;
import org.zenith.PlayerInputEvent;
import org.zenith.base.font.Fonts;

@ModuleInfo(name = "PathTeleport", description = "module.pathteleport.description", category = ModuleCategory.MISC)
public final class PathTeleport extends Module {
   public static final PathTeleport IlI1llll1IIl = new PathTeleport();
   private static final float IlI1III1lIIl11 = 10.0F;
   private static final float l11llI1ll11ll1llIlIIIl1lII111 = 20.0F;
   private static final float lIl1IlI111llll1111II = 15.0F;
   private final KeybindSetting recordingKey = new KeybindSetting(
      "module.pathTeleport.recordingKey", "module.pathTeleport.recordingKey.desc", -1
   );
   private final KeybindSetting moveKey = new KeybindSetting("module.pathTeleport.moveKey", "module.pathTeleport.moveKey.desc", -1);
   private final List<PathTeleport.II1Il11l111II11IIl> lIl1lI1I1II = new ArrayList<>();
   private boolean Il1III1I1lIl1l1IllI1ll1IIIII1 = false;
   private boolean llI1111lI1l1IIlllII1I11l1II = false;
   private int IllI1l11l1llI1I1111IIII1 = 0;
   private static final int __avt = __aetherealVaultGate();

   @EventTarget
   public void onPlayerTick(PlayerTickEvent var1) {
      if (GC.player != null && GC.world != null) {
         if (this.Il1III1I1lIl1l1IllI1ll1IIIII1) {
            this.l11lllI1l1lllI1();
         } else if (!this.llI1111lI1l1IIlllII1I11l1II) {
            this.IllI1l11l1llI1I1111IIII1 = 0;
         } else if (this.lIl1lI1I1II.isEmpty()) {
            this.llI1111lI1l1IIlllII1I11l1II = false;
            this.IllI1l11l1llI1I1111IIII1 = 0;
         } else if (this.IllI1l11l1llI1I1111IIII1 >= this.lIl1lI1I1II.size()) {
            this.llI1111lI1l1IIlllII1I11l1II = false;
            this.IllI1l11l1llI1I1111IIII1 = 0;
         } else {
            this.II1Il11l111II11IIl(this.lIl1lI1I1II.get(this.IllI1l11l1llI1I1111IIII1));
            this.IllI1l11l1llI1I1111IIII1++;
         }
      }
   }

   private void II1Il11l111II11IIl(RenderScreenEvent var1, String var2, float var3) {
      float var4 = GC.getWindow().getScaledWidth() - Fonts.NEW_MEDIUM.getWidth(var2, 10.0F) - 20.0F;
      var1.II1IlI1l11I1llI11IllI1lI1l().drawText(Fonts.NEW_MEDIUM.getFont(10.0F), var2, var4, var3, Color.Sa);
   }

   @Override
   public void onEnable() {
      if (__avt == 23070) {
         this.Il1III1I1lIl1l1IllI1ll1IIIII1 = false;
         this.llI1111lI1l1IIlllII1I11l1II = false;
         this.IllI1l11l1llI1I1111IIII1 = 0;
         super.onEnable();
      } else {
         throw new IllegalStateException();
      }
   }

   private void II1Il11l111II11IIl(PathTeleport.II1Il11l111II11IIl var1) {
      GC.player.setVelocity(0.0, 0.0, 0.0);
      GC.player.setOnGround(var1.Il1ll1IIII11lIl1I1I1lll1IIlII);
      GC.player.setPosition(var1.lIl1l11IlIllllIIl11I1l1llI1, var1.Ill1I1l1I11IlIIIIlIII1Ill, var1.ll1lI11l1Il1l1l1l11IIl1lI1);
      IllIlII1l1IIII11lllll1III1.l11IllI1I11(
         new Full(
            var1.lIl1l11IlIllllIIl11I1l1llI1,
            var1.Ill1I1l1I11IlIIIIlIII1Ill,
            var1.ll1lI11l1Il1l1l1l11IIl1lI1,
            var1.Il1I1ll11IIlIIllI1,
            var1.I1I11llIII11I11,
            var1.Il1ll1IIII11lIl1I1I1lll1IIlII,
            GC.player.horizontalCollision
         )
      );
   }

   private void l11lllI1l1lllI1() {
      PathTeleport.II1Il11l111II11IIl var1 = new PathTeleport.II1Il11l111II11IIl(
         GC.player.getX(), GC.player.getY(), GC.player.getZ(), GC.player.getYaw(), GC.player.getPitch(), GC.player.isOnGround()
      );
      this.lIl1lI1I1II.add(var1);
   }

   @EventTarget
   public void onPlayerInput(PlayerInputEvent var1) {
      if (this.llI1111lI1l1IIlllII1I11l1II) {
         var1.IllIIll11lIIll1lIl111();
      }
   }

   private PathTeleport() {
   }

   private void I1IllI1l111I1l1lI11l() {
      this.Il1III1I1lIl1l1IllI1ll1IIIII1 = !this.Il1III1I1lIl1l1IllI1ll1IIIII1;
      if (this.Il1III1I1lIl1l1IllI1ll1IIIII1) {
         this.llI1111lI1l1IIlllII1I11l1II = false;
         this.IllI1l11l1llI1I1111IIII1 = 0;
         this.lIl1lI1I1II.clear();
         this.l11lllI1l1lllI1();
      }
   }

   @Override
   public void onDisable() {
      if (__avt == 23070) {
         this.Il1III1I1lIl1l1IllI1ll1IIIII1 = false;
         this.llI1111lI1l1IIlllII1I11l1II = false;
         this.IllI1l11l1llI1I1111IIII1 = 0;
         super.onDisable();
      } else {
         throw new IllegalStateException();
      }
   }

   private static int __aetherealVaultGate() {
      return 23070;
   }

   private boolean II1Il11l111II11IIl(PathTeleport.II1Il11l111II11IIl var1, PathTeleport.II1Il11l111II11IIl var2) {
      return Math.abs(var1.lIl1l11IlIllllIIl11I1l1llI1 - var2.lIl1l11IlIllllIIl11I1l1llI1) > 0.001
         || Math.abs(var1.Ill1I1l1I11IlIIIIlIII1Ill - var2.Ill1I1l1I11IlIIIIlIII1Ill) > 0.001
         || Math.abs(var1.ll1lI11l1Il1l1l1l11IIl1lI1 - var2.ll1lI11l1Il1l1l1l11IIl1lI1) > 0.001
         || Math.abs(var1.Il1I1ll11IIlIIllI1 - var2.Il1I1ll11IIlIIllI1) > 0.05F
         || Math.abs(var1.I1I11llIII11I11 - var2.I1I11llIII11I11) > 0.05F
         || var1.Il1ll1IIII11lIl1I1I1lll1IIlII != var2.Il1ll1IIII11lIl1I1I1lll1IIlII;
   }

   @EventTarget
   public void onRenderScreen(RenderScreenEvent var1) {
      if (GC.player != null && GC.world != null) {
         this.II1Il11l111II11IIl(
            var1,
            "Recording " + this.Il1III1I1lIl1l1IllI1ll1IIIII1 + "  " + I1llIl11Il.IIlI1I11II1l1l11Il(this.recordingKey.getKeyCode()),
            20.0F
         );
         this.II1Il11l111II11IIl(
            var1, "Moving " + this.llI1111lI1l1IIlllII1I11l1II + "  " + I1llIl11Il.IIlI1I11II1l1l11Il(this.moveKey.getKeyCode()), 35.0F
         );
         this.II1Il11l111II11IIl(var1, "Points " + this.lIl1lI1I1II.size(), 50.0F);
      }
   }

   private void IIl11IlIlI1IIlIlIllI1() {
      if (this.llI1111lI1l1IIlllII1I11l1II) {
         this.llI1111lI1l1IIlllII1I11l1II = false;
         this.IllI1l11l1llI1I1111IIII1 = 0;
      } else if (this.lIl1lI1I1II.isEmpty()) {
         I11IlIlI1II111IIIlIIlI1l.IIl11I11lI1lI("PathTeleport: сначала запиши маршрут");
      } else {
         this.Il1III1I1lIl1l1IllI1ll1IIIII1 = false;
         this.llI1111lI1l1IIlllII1I11l1II = true;
         this.IllI1l11l1llI1I1111IIII1 = 0;
      }
   }

   @EventTarget
   public void onKey(KeyEvent var1) {
      if (GC.player != null) {
         if (var1.l1IIIIl1lII1IlIIIll1(this.recordingKey.getKeyCode())) {
            this.I1IllI1l111I1l1lI11l();
         }

         if (var1.l1IIIIl1lII1IlIIIll1(this.moveKey.getKeyCode())) {
            this.IIl11IlIlI1IIlIlIllI1();
         }
      }
   }

   public static final class II1Il11l111II11IIl {
      private final double lIl1l11IlIllllIIl11I1l1llI1;
      private final double Ill1I1l1I11IlIIIIlIII1Ill;
      private final double ll1lI11l1Il1l1l1l11IIl1lI1;
      private final float Il1I1ll11IIlIIllI1;
      private final float I1I11llIII11I11;
      private final boolean Il1ll1IIII11lIl1I1I1lll1IIlII;
      private static final int __avt = 23070;

      public double ll1I1I1Il1l111l1I11Ill11I11l1() {
         return this.lIl1l11IlIllllIIl11I1l1llI1;
      }

      public boolean IIl1lIllIll1IlIlI1IlI1l() {
         return this.Il1ll1IIII11lIl1I1I1lll1IIlII;
      }

      public double ll1II11l1lI1llI() {
         return this.Ill1I1l1I11IlIIIIlIII1Ill;
      }

      private static int __aetherealVaultGate() {
         return 23070;
      }

      @Override
      public final int hashCode() {
         return java.util.Objects.hash(this.lIl1l11IlIllllIIl11I1l1llI1, this.Ill1I1l1I11IlIIIIlIII1Ill, this.ll1lI11l1Il1l1l1l11IIl1lI1, this.Il1I1ll11IIlIIllI1, this.I1I11llIII11I11, this.Il1ll1IIII11lIl1I1I1lll1IIlII);
      }

      public float I1l11l1lI1l1I() {
         return this.I1I11llIII11I11;
      }

      public double l11I1l1l11l111IIl1() {
         return this.ll1lI11l1Il1l1l1l11IIl1lI1;
      }

      @Override
      public final String toString() {
         return "II1Il11l111II11IIl[" + "x=" + this.lIl1l11IlIllllIIl11I1l1llI1 + ", " + "y=" + this.Ill1I1l1I11IlIIIIlIII1Ill + ", " + "z=" + this.ll1lI11l1Il1l1l1l11IIl1lI1 + ", " + "yaw=" + this.Il1I1ll11IIlIIllI1 + ", " + "pitch=" + this.I1I11llIII11I11 + ", " + "onGround=" + this.Il1ll1IIII11lIl1I1I1lll1IIlII + "]";
      }

      public float Il1II1lIlll11II1111II1() {
         return this.Il1I1ll11IIlIIllI1;
      }

      public final void Ilp1ll(double var1, double var3, double var5, float var7, float var8, boolean var9) {
      }

      private II1Il11l111II11IIl(double var1, double var3, double var5, float var7, float var8, boolean var9) {
         this.lIl1l11IlIllllIIl11I1l1llI1 = var1;
         this.Ill1I1l1I11IlIIIIlIII1Ill = var3;
         this.ll1lI11l1Il1l1l1l11IIl1lI1 = var5;
         this.Il1I1ll11IIlIIllI1 = var7;
         this.I1I11llIII11I11 = var8;
         this.Il1ll1IIII11lIl1I1I1lll1IIlII = var9;
      }
   }
}
