package org.zenith;

import com.darkmagician6.eventapi.EventManager;
import com.darkmagician6.eventapi.EventTarget;
import com.darkmagician6.eventapi.events.Event;
import lombok.Generated;
import net.minecraft.network.packet.c2s.common.CommonPongC2SPacket;
import net.minecraft.network.packet.c2s.play.ClickSlotC2SPacket;
import net.minecraft.network.packet.c2s.play.PlayerInteractItemC2SPacket;
import net.minecraft.network.packet.c2s.play.PlayerMoveC2SPacket;
import net.minecraft.network.packet.s2c.play.InventoryS2CPacket;
import net.minecraft.network.packet.s2c.play.PlayerPositionLookS2CPacket;
import net.minecraft.network.packet.s2c.play.PositionFlag;
import net.minecraft.network.packet.s2c.play.ScreenHandlerSlotUpdateS2CPacket;
import net.minecraft.util.math.MathHelper;
import project.weye.metadata.Allow2Generation;
import project.weye.metadata.Allow2Generation.GenerationLevel;

@Allow2Generation(level = GenerationLevel.BALANCED)
public class RotationManager implements Globals {
   private Rotation currentRotation = new Rotation(0.0F, 0.0F);
   private Rotation l11111IlIIl1IIlIl1lI = new Rotation(0.0F, 0.0F);
   private final Ill11II1IlIl1lIIlI1IlIIl<lllllIIII1l1111IllI> III1Il1IIIIl1I1 = new Ill11II1IlIl1lIIlI1IlIIl<>();
   private final lIllIIIll11llIlll1ll1l l1l1IlllllI111l1II1IIIl1 = new lIllIIIll11llIlll1ll1l();
   private lllllIIII1l1111IllI IlIl1II11l1III1IlIIl1l1II = new lllllIIII1l1111IllI(
      this.currentRotation, () -> this.currentRotation, this.l1l1IlllllI111l1II1IIIl1.IIIl11IIII11llIIl111l()
   );
   private Module III1II1lIIIIl1 = null;
   private Rotation I1lIllIIlIl1I1I = Rotation.zT;
   private int lllll1l = 0;
   private final RotationManager.II1Il11l111II11IIl lIl11l1lllI1ll1l;
   private static final int __avt = 23070;

   @Generated
   public lIllIIIll11llIlll1ll1l I1l1llI1IlI1() {
      return this.l1l1IlllllI111l1II1IIIl1;
   }

   public void II1Il11l111II11IIl(lllllIIII1l1111IllI var1, int var2, Module var3, int var4) {
      this.III1Il1IIIIl1I1.II1Il11l111II11IIl(new Ill11II1IlIl1lIIlI1IlIIl.II1Il11l111II11IIl<>(var4, var2, var3, var1));
   }

   @Generated
   public Rotation II1lllll1Il1Il11II() {
      return this.currentRotation;
   }

   public RotationManager() {
      this(EventManager::call, true);
   }

   @EventTarget(3)
   public void l1I1IlllIlI(I111lIlIIll1III1IIII1 var1) {
      if (GC.player != null) {
         IIIll1lIIllllIl11I1lllI1I1l.TokenRotationConfig(113);
         if (GC.player.isDead()) {
            if (this.currentRotation != null) {
               GC.player
                  .setYaw(this.currentRotation.I1lIlI1lI11I1lIIII() + MathHelper.wrapDegrees(GC.player.getYaw() - this.currentRotation.I1lIlI1lI11I1lIIII()));
               GC.player.renderYaw = GC.player.getYaw();
               GC.player.lastRenderYaw = GC.player.getPitch();
               this.lllll1l = 2;
               this.currentRotation = null;
            }
         } else {
            this.lIl11l1lllI1ll1l.call(new IIIII1111111I11l1l1I1l1I1lI1l());
            Rotation var2 = new Rotation(GC.player.getYaw(), GC.player.getPitch(), true);
            Ill11II1IlIl1lIIlI1IlIIl.II1Il11l111II11IIl var3 = this.III1Il1IIIIl1I1.lII111l111I1l1Ill1llI();
            if (var3 != null) {
               lllllIIII1l1111IllI var4 = (lllllIIII1l1111IllI)var3.l11lIlIlI1111Il1Ill11l1lIll;
               Rotation var5 = var4.lIIIllI1II1().get();
               if (var5 == null || var5.IIIIl11lII1I1lIllIl()) {
                  var5 = this.currentRotation == null ? var2 : this.currentRotation;
               }

               this.l11111IlIIl1IIlIl1lI = this.currentRotation == null ? var2 : this.currentRotation;
               this.currentRotation = var5;
               this.IlIl1II11l1III1IlIIl1l1II = var4;
               this.III1II1lIIIIl1 = var3.lI1lI1lIll;
               this.currentRotation = new Rotation(
                  this.currentRotation.I1lIlI1lI11I1lIIII(), MathHelper.clamp(this.currentRotation.lIl11l1I1lllI1I1l(), -90.0F, 90.0F)
               );
               this.lllll1l--;
            } else if (this.currentRotation != null) {
               this.III1II1lIIIIl1 = null;
               Rotation var6 = this.l1l1IlllllI111l1II1IIIl1
                  .II1Il11l111II11IIl(this.IlIl1II11l1III1IlIIl1l1II.I111Illl11I11II1lIll1lll1llI(), var2);
               if (var6 == null || var6.IIIIl11lII1I1lIllIl()) {
                  var6 = var2;
               }

               this.l11111IlIIl1IIlIl1lI = this.currentRotation;
               this.currentRotation = var6;
               if (var2.CosmeticsConfig(var6).IIIII1111111I11l1l1I1l1I1lI1l(9.0F)) {
                  GC.player.setYaw(var6.I1lIlI1lI11I1lIIII() + MathHelper.wrapDegrees(GC.player.getYaw() - var6.I1lIlI1lI11I1lIIII()));
                  GC.player.renderYaw = GC.player.getYaw();
                  GC.player.lastRenderYaw = GC.player.getPitch();
                  this.lllll1l = 2;
                  this.currentRotation = null;
               } else {
                  this.currentRotation = new Rotation(
                     this.currentRotation.I1lIlI1lI11I1lIIII(), MathHelper.clamp(this.currentRotation.lIl11l1I1lllI1I1l(), -90.0F, 90.0F)
                  );
               }
            } else {
               this.l11111IlIIl1IIlIl1lI = new Rotation(GC.player.lastYawClient, GC.player.lastPitchClient);
            }

            this.III1Il1IIIIl1I1.tick();
            GC.gameRenderer.updateCrosshairTarget(1.0F);
            this.lIl11l1lllI1ll1l.call(new lIlIlI1l1IIl());
            if (this.currentRotation != null && this.l11111IlIIl1IIlIl1lI != null) {
            }
         }
      }
   }

   @Generated
   public Ill11II1IlIl1lIIlI1IlIIl<lllllIIII1l1111IllI> IlIIlIl1II1I1l11lII1I1l11() {
      return this.III1Il1IIIIl1I1;
   }

   @Generated
   public int lI1l1I111l1l1II11l11IllIlII() {
      return this.lllll1l;
   }

   @Generated
   public void IllI1l1l1(Rotation var1) {
      this.currentRotation = var1;
   }

   @Generated
   public Rotation I1IllIIlI1lI1111IllI() {
      return this.I1lIllIIlIl1I1I;
   }

   @Generated
   public lllllIIII1l1111IllI Il11I11l1IIlIlll11ll1lIllI11Il() {
      return this.IlIl1II11l1III1IlIIl1l1II;
   }

   @Generated
   public Rotation lll11I1llI1I1111I1l() {
      return this.l11111IlIIl1IIlIl1lI;
   }

   public Rotation I1IIIII1IIlIIllIlI1I1l1l1lIII() {
      if (__avt == 23070) {
         return this.currentRotation == null ? new Rotation(GC.player.getYaw(), GC.player.getPitch(), true) : this.currentRotation;
      } else {
         throw new IllegalStateException();
      }
   }

   @EventTarget
   public void onPacket(PacketEvent var1) {
      switch (var1.lII11l1II11lllI111I1l1I1l1()) {
         case PlayerMoveC2SPacket var4:
            if (var4.getYaw(2.1474836E9F) != 2.1474836E9F) {
               IllIlll1II11l1I1l var11 = new IllIlll1II11l1I1l(
                  this.currentRotation != null
                     ? new Rotation(this.I1lIllIIlIl1I1I.I1lIlI1lI11I1lIIII(), this.I1lIllIIlIl1I1I.lIl11l1I1lllI1I1l(), true)
                     : new Rotation(GC.player.getYaw(), GC.player.getPitch(), true)
               );
               this.I1lIllIIlIl1I1I = new Rotation(var4.getYaw(0.0F), var4.getPitch(0.0F), true);
               this.lIl11l1lllI1ll1l.call(var11);
               this.lllll1l--;
            }
            break;
         case PlayerPositionLookS2CPacket var5:
            if (GC.player != null) {
               IllIlll1II11l1I1l var12 = new IllIlll1II11l1I1l(
                  this.currentRotation != null
                     ? new Rotation(this.I1lIllIIlIl1I1I.I1lIlI1lI11I1lIIII(), this.I1lIllIIlIl1I1I.lIl11l1I1lllI1I1l(), true)
                     : new Rotation(GC.player.getYaw(), GC.player.getPitch(), true)
               );
               float var13 = var5.change().yaw();
               float var15 = var5.change().pitch();
               if (var5.relatives().contains(PositionFlag.Y_ROT)) {
                  var13 += this.I1lIllIIlIl1I1I.I1lIlI1lI11I1lIIII();
               }

               if (var5.relatives().contains(PositionFlag.X_ROT)) {
                  var15 += this.I1lIllIIlIl1I1I.lIl11l1I1lllI1I1l();
               }

               this.I1lIllIIlIl1I1I = new Rotation(var13, var15, true);
               this.lIl11l1lllI1ll1l.call(var12);
               this.lllll1l--;
            }
            break;
         case CommonPongC2SPacket var6:
            var6.parameter = var6.parameter;
            break;
         case PlayerInteractItemC2SPacket var7:
            IllIlll1II11l1I1l var14 = new IllIlll1II11l1I1l(
               new Rotation(this.I1lIllIIlIl1I1I.I1lIlI1lI11I1lIIII(), this.I1lIllIIlIl1I1I.lIl11l1I1lllI1I1l(), true)
            );
            this.I1lIllIIlIl1I1I = new Rotation(var7.getYaw(), var7.getPitch(), true);
            this.lIl11l1lllI1ll1l.call(var14);
            break;
         case ScreenHandlerSlotUpdateS2CPacket var8:
            break;
         case InventoryS2CPacket var9:
            break;
         case ClickSlotC2SPacket var10:
            var10.revision = GC.player.currentScreenHandler.getRevision();
            break;
         default:
      }
   }

   protected RotationManager(RotationManager.II1Il11l111II11IIl var1, boolean var2) {
      this.lIl11l1lllI1ll1l = var1;
      if (var2) {
         EventManager.register(this);
      }
   }

   public boolean lIIIlI11IIll1I1l() {
      if (__avt == 23070) {
         return this.currentRotation == null;
      } else {
         throw new IllegalStateException();
      }
   }

   @Generated
   public Module l111llI1I1lI1IlIlII1IIl1lI() {
      return this.III1II1lIIIIl1;
   }

   @Generated
   public RotationManager.II1Il11l111II11IIl I1IllI1I1l11l() {
      return this.lIl11l1lllI1ll1l;
   }

   public void II1Il11l111II11IIl(lllllIIII1l1111IllI var1, int var2, Module var3) {
      this.III1Il1IIIIl1I1.II1Il11l111II11IIl(new Ill11II1IlIl1lIIlI1IlIIl.II1Il11l111II11IIl<>(1, var2, var3, var1));
   }

   private static int __aetherealVaultGate() {
      return 23070;
   }

   @FunctionalInterface
   public interface II1Il11l111II11IIl {
      void call(Event var1);
   }
}
