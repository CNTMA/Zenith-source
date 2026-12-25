package org.zenith;

import com.darkmagician6.eventapi.EventManager;
import com.darkmagician6.eventapi.EventTarget;
import java.util.Locale;
import net.minecraft.client.gui.screen.ingame.GenericContainerScreen;
import net.minecraft.network.packet.s2c.play.GameMessageS2CPacket;
import net.minecraft.screen.GenericContainerScreenHandler;
import net.minecraft.screen.slot.SlotActionType;
import net.minecraft.text.Text;
import net.minecraft.util.Formatting;
import project.weye.metadata.Allow2Generation;
import project.weye.metadata.Allow2Generation.GenerationLevel;

public class l1ll111IIIl implements IIIlIl1l1IlIl {
   private static final int ll1l111I1l111Ill1IIllIl111l11I = 1;
   private static final int Ill1I1I111IIlI = 10;
   private static final int Illl11llI1I1Il1l = 19;
   private static final int III1Il1Il1 = 20;
   private static final int lIll1IIlI1IIIlI = 29;
   private static final int lIlI1l1IlIl1IIII = 30;
   private static final int I1II11lI11II1l1IIl = 36;
   private final IlI11lIIlIl1Il1I1lI IIlIlIl11I = new IlI11lIIlIl1Il1I1lI();
   private boolean lobby;
   private int anarchy;
   private static final int __avt = 23070;

   private static int __aetherealVaultGate() {
      return 23070;
   }

   public int currentAnarchyHere() {
      return II1Il11l111II11IIl.l1I1IlllIlI().lI1IlIl1I11II111l11l().lll1I1l1l111ll();
   }

   public boolean isActive() {
      if (__avt == 23070) {
         return this.anarchy != 0;
      } else {
         throw new IllegalStateException();
      }
   }

   public l1ll111IIIl() {
      EventManager.register(this);
   }

   public boolean IIlIIIl1I1l111ll1IIIllII() {
      return II1Il11l111II11IIl.l1I1IlllIlI().lI1IlIl1I11II111l11l().lII1III1lIlIIll1l11ll1I();
   }

   @EventTarget
   public void onPacket(PacketEvent var1) {
      if (this.anarchy != 0 && var1.Ill1ll1I11l1lllIIl()) {
         if (var1.lII11l1II11lllI111I1l1I1l1() instanceof GameMessageS2CPacket var2) {
            String var4 = var2.content().getString().toLowerCase(Locale.ROOT);
            if (!var4.contains("хаб") && var4.contains("не удалось")) {
               GC.execute(
                  () -> {
                     if (this.anarchy != 0) {
                        Il1II1lIlll11II1111II1.l1IllIIlIIl11l1I1IlI1IIl11Il1l()
                           .II1Il11l111II11IIl("0", Text.literal(" На данную анархию " + Formatting.RED + "нельзя" + Formatting.RESET + " зайти"));
                        this.anarchy = 0;
                        this.lobby = false;
                     }
                  }
               );
            }
         }
      }
   }

   public void reconnect(int var1) {
      if (var1 >= 1 && var1 <= 36) {
         this.anarchy = var1;
         this.lobby = true;
         this.IIlIlIl11I.reset();
      } else {
         Il1II1lIlll11II1111II1.l1IllIIlIIl11l1I1IlI1IIl11Il1l().II1Il11l111II11IIl("[RCT]", Text.literal(" Не верный " + Formatting.RED + "лайт"));
      }
   }

   public boolean isHolyWorldHere() {
      if (__avt == 23070) {
         return II1Il11l111II11IIl.l1I1IlllIlI().lI1IlIl1I11II111l11l().IIlI1IIII1IIl1ll1lIl();
      } else {
         throw new IllegalStateException();
      }
   }

   @EventTarget
   @Allow2Generation(level = GenerationLevel.FAST)
   public void onPlayerTick(PlayerTickEvent var1) {
      if (this.anarchy != 0 && GC.player != null && GC.player.networkHandler != null && GC.world != null) {
         if (this.isHolyWorldHere() && !this.IIlIIIl1I1l111ll1IIIllII()) {
            int var2 = this.currentAnarchyHere();
            if (this.lobby) {
               if (var2 == -1) {
                  this.lobby = false;
                  this.IIlIlIl11I.reset();
               } else if (this.IIlIlIl11I.I1lllIIlIlll(1500L)) {
                  GC.player.networkHandler.sendChatCommand("hub");
               }
            } else if (var2 == this.anarchy) {
               this.anarchy = 0;
            } else if (GC.currentScreen instanceof GenericContainerScreen var3 && var3.getTitle().getString().toLowerCase(Locale.ROOT).contains("лайт анархии")
               )
             {
               if (System.currentTimeMillis() - ((I111lIlIllIl11Il11l)GC.currentScreen).zenithDLC$callGetStartTime() > 4000L) {
                  GC.player.closeHandledScreen();
               } else if (this.IIlIlIl11I.IIIIlIllI1111I1lIl(500L)) {
                  byte var6 = 0;
                  byte var5 = 1;
                  if (this.anarchy >= 10 && this.anarchy <= 19) {
                     var6 = 1;
                     var5 = 10;
                  } else if (this.anarchy >= 20 && this.anarchy <= 29) {
                     var6 = 2;
                     var5 = 20;
                  } else if (this.anarchy >= 30 && this.anarchy <= 36) {
                     var6 = 3;
                     var5 = 30;
                  }

                  if (((GenericContainerScreenHandler)var3.getScreenHandler()).getInventory().size() < 10) {
                     l1lII1IllIII.II1Il11l111II11IIl(var6, 0, SlotActionType.PICKUP, false);
                  } else {
                     l1lII1IllIII.II1Il11l111II11IIl(18 + this.anarchy - var5, 0, SlotActionType.PICKUP, false);
                     GC.player.closeHandledScreen();
                  }
               }
            } else {
               if (this.IIlIlIl11I.I1lllIIlIlll(3000L)) {
                  GC.player.networkHandler.sendChatCommand("lite");
               }
            }
         } else {
            this.anarchy = 0;
            this.lobby = false;
         }
      }
   }
}
