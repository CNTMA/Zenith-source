package org.zenith;

import com.darkmagician6.eventapi.EventManager;
import com.darkmagician6.eventapi.EventTarget;
import java.math.BigDecimal;
import java.math.RoundingMode;
import lombok.Generated;
import net.minecraft.network.packet.c2s.play.ClientCommandC2SPacket;
import net.minecraft.network.packet.c2s.play.PlayerInteractEntityC2SPacket;
import net.minecraft.network.packet.c2s.play.ClientCommandC2SPacket.Mode;
import net.minecraft.network.packet.c2s.play.PlayerInteractEntityC2SPacket.Handler;
import net.minecraft.network.packet.s2c.play.GameJoinS2CPacket;
import net.minecraft.network.packet.s2c.play.PlayerRespawnS2CPacket;
import net.minecraft.network.packet.s2c.play.WorldTimeUpdateS2CPacket;
import net.minecraft.scoreboard.Scoreboard;
import net.minecraft.scoreboard.ScoreboardDisplaySlot;
import net.minecraft.scoreboard.ScoreboardEntry;
import net.minecraft.scoreboard.ScoreboardObjective;
import net.minecraft.scoreboard.Team;
import net.minecraft.util.Hand;
import net.minecraft.util.math.Vec3d;
import net.minecraft.world.World;
import org.apache.commons.lang3.StringUtils;
import org.zenith.client.modules.impl.misc.ServerHelper;

public class l1l1IIIIlI11llI implements Globals {
   private final IlI11lIIlIl1Il1I1lI Ed = new IlI11lIIlIl1Il1I1lI();
   private String I1III1llIIlII11 = "Vanilla";
   private boolean Ee;
   private int anarchy;
   private boolean Ef;
   private boolean Eg = false;
   private final llI11lIll1I11ll1lII Eh = new llI11lIll1I11ll1lII();
   private long Ei;
   private String Ej = "";
   private static final int __avt = 23070;

   public boolean Illll11Il1lll1II1IIII() {
      return this.I1III1llIIlII11.equals("ReallyWorld");
   }

   public String I1l1Il1111I1IIl() {
      return GC.world.getRegistryKey().getValue().getPath();
   }

   public static int lIIl11l111lIIl1ll(World var0) {
      if (var0 == null) {
         return -1;
      }

      Scoreboard var1 = var0.getScoreboard();
      ScoreboardObjective var2 = var1.getObjectiveForSlot(ScoreboardDisplaySlot.SIDEBAR);
      if (var2 == null) {
         return -1;
      }

      for (ScoreboardEntry var4 : var1.getScoreboardEntries(var2)) {
         String var5 = Team.decorateName(var1.getScoreHolderTeam(var4.owner()), var4.name()).getString();
         if (!var5.isEmpty()) {
            String var6 = StringUtils.substringBetween(var5, "#", " -◆-");
            if (var6 != null && !var6.isEmpty()) {
               try {
                  return Integer.parseInt(var6);
               } catch (NumberFormatException var8) {
               }
            }
         }
      }

      return -1;
   }

   @EventTarget(0)
   public void onPacket(PacketEvent var1) {
      if (var1.l1IlIl1lllllllI1l1() && var1.lII11l1II11lllI111I1l1I1l1() instanceof PlayerInteractEntityC2SPacket var2 && II1Il11l111II11IIl(var2)) {
         this.Eh.Render2DEvent(System.nanoTime());
      }

      if (var1.lII11l1II11lllI111I1l1I1l1() instanceof ClientCommandC2SPacket var4) {
         if (var4.getMode().equals(Mode.START_SPRINTING)) {
            this.Ee = true;
         } else if (var4.getMode().equals(Mode.STOP_SPRINTING)) {
            this.Ee = false;
         }
      }
   }

   public static float I1lIl1II11ll111l1lI1Il(double var0) {
      BigDecimal var2 = new BigDecimal(var0);
      var2 = var2.setScale(2, RoundingMode.HALF_UP);
      return var2.floatValue();
   }

   public boolean IIlI1IIII1IIl1ll1lIl() {
      return this.I1III1llIIlII11.equals("HolyWorld");
   }

   @Generated
   public String lIII11l1llIllI() {
      return this.Ej;
   }

   public float I1l11IlIlI() {
      if (__avt == 23070) {
         return I1lIl1II11ll111l1lI1Il(this.Eh.I11IIlIllIllll1IIllllIlI1l());
      } else {
         throw new IllegalStateException();
      }
   }

   public float IIllIlll1l1IIIlllII11lll1l() {
      return this.I1l11IlIlI();
   }

   private int lIlI111II() {
      Scoreboard var1 = GC.world.getScoreboard();
      ScoreboardObjective var2 = var1.getObjectiveForSlot(ScoreboardDisplaySlot.SIDEBAR);
      switch (this.I1III1llIIlII11) {
         case "FunTime":
            if (var2 != null) {
               String[] var5 = var2.getDisplayName().getString().split("-");
               if (var5.length > 1) {
                  return IIIlIl1l1IlIl(var5[1]);
               }
            }
         default:
            return -1;
         case "HolyWorld":
            return lIIl11l111lIIl1ll(GC.world);
      }
   }

   private boolean l1IIIllI1Ill11111l11l1I(String var1) {
      long var2 = System.currentTimeMillis();
      if (var2 - this.Ei > 1000L) {
         this.Ei = var2;
         StringBuilder var4 = new StringBuilder();
         Scoreboard var5 = GC.world.getScoreboard();
         ScoreboardObjective var6 = var5.getObjectiveForSlot(ScoreboardDisplaySlot.SIDEBAR);
         if (var6 != null) {
            var4.append(var6.getDisplayName().getString()).append('\n');

            for (ScoreboardEntry var8 : var5.getScoreboardEntries(var6)) {
               var4.append(Team.decorateName(var5.getScoreHolderTeam(var8.owner()), var8.name()).getString()).append('\n');
            }
         }

         this.Ej = var4.toString().toLowerCase();
      }

      return this.Ej.contains(var1);
   }

   public l1l1IIIIlI11llI() {
      EventManager.register(this);
   }

   @Generated
   public int lll1I1l1l111ll() {
      return this.anarchy;
   }

   public static boolean Globals(String var0) {
      if (var0 == null) {
         return false;
      }

      String var1 = var0.toLowerCase();
      return var1.contains("holyworld") || var1.contains("holywоrld") || var1.contains("leaf") || var1.contains("vk.com/idwok");
   }

   private String II1ll11lIIIIl1lI11II1I() {
      if (!IllIlII1l1IIII11lllll1III1.lIIllII1ll() && GC.getNetworkHandler() != null) {
         String var1 = GC.getNetworkHandler().getServerInfo() == null ? "" : GC.getNetworkHandler().getServerInfo().address.toLowerCase();
         String var2 = GC.getNetworkHandler().getBrand() == null ? "" : GC.getNetworkHandler().getBrand().toLowerCase();
         if (var1.contains("reallyworld") || this.l1IIIllI1Ill11111l11l1I("reallyworld")) {
            return "ReallyWorld";
         } else if (var2.isEmpty() || var1.isEmpty()) {
            return "Vanilla";
         } else if (var2.contains("botfilter")) {
            return "FunTime";
         } else if (var1.contains("funtime") || var1.contains("skytime") || var1.contains("space-times") || var1.contains("funsky")) {
            return "CopyTime";
         } else if (Globals(var2)) {
            return "HolyWorld";
         } else {
            return var1.contains("reallyworld") ? "ReallyWorld" : "Vanilla";
         }
      } else {
         return "Vanilla";
      }
   }

   @EventTarget
   public void onPacket2(PacketEvent var1) {
      if (!var1.Ill1ll1I11l1lllIIl()
         || !(var1.lII11l1II11lllI111I1l1I1l1() instanceof GameJoinS2CPacket) && !(var1.lII11l1II11lllI111I1l1I1l1() instanceof PlayerRespawnS2CPacket)) {
         if (var1.Ill1ll1I11l1lllIIl() && var1.lII11l1II11lllI111I1l1I1l1() instanceof WorldTimeUpdateS2CPacket var2) {
            this.Eh.I1l11IIlIIIll1l1lI1II(var2.time(), System.nanoTime());
         }
      } else {
         this.Eh.reset();
      }
   }

   private boolean I1lI1l1III1lI1l11l1ll1l1I() {
      return GC.inGameHud
         .getBossBarHud()
         .bossBars
         .values()
         .stream()
         .map(var0 -> var0.getName().getString().toLowerCase())
         .anyMatch(var0 -> (var0.contains("pvp") || var0.contains("пвп")) && (var0.contains("0") || var0.contains("1")));
   }

   private static int __aetherealVaultGate() {
      return 23070;
   }

   @Generated
   public llI11lIll1I11ll1lII I1111l1IIIlllllI1II11l1Il111I() {
      return this.Eh;
   }

   public boolean l1I1IIll1IlI111IlI11III1Ill1Il() {
      return this.I1III1llIIlII11.equals("CopyTime")
         || this.I1III1llIIlII11.equals("SpookyTime")
         || this.I1III1llIIlII11.equals("FunTime")
         || ServerHelper.lIIl1l11IllIll1l11lI1ll1II.Il1III1Il111IIl11IlIl111lI1l();
   }

   public boolean l1llI1llllllI1I(String var1) {
      return false;
   }

   private static boolean II1Il11l111II11IIl(PlayerInteractEntityC2SPacket var0) {
      final boolean[] var1 = new boolean[]{false};
      var0.handle(new Handler() {
         private static final int __avt = 23070;

         public void attack() {
            var1[0] = true;
         }

         private static int __aetherealVaultGate() {
            return 23070;
         }

         public void interactAt(Hand hand, Vec3d pos) {
            if (__avt != 23070) {
               throw new IllegalStateException();
            }
         }

         public void interact(Hand hand) {
            if (__avt != 23070) {
               throw new IllegalStateException();
            }
         }
      });
      return var1[0];
   }

   private boolean lIl111lllIlIl() {
      return GC.inGameHud
         .getBossBarHud()
         .bossBars
         .values()
         .stream()
         .map(var0 -> var0.getName().getString().toLowerCase())
         .anyMatch(var0 -> var0.contains("pvp") || var0.contains("пвп"));
   }

   @Generated
   public long ll1II111lIl() {
      return this.Ei;
   }

   public float lIlIl1l1ll() {
      return (float)(this.Eh.l111l111ll() / 5.0E7);
   }

   public boolean lII1III1lIlIIll1l11ll1I() {
      return !this.Ed.IIIIlIllI1111I1lIl(250L);
   }

   @Generated
   public boolean ll1l1l11lIII1() {
      return this.Eg;
   }

   @Generated
   public String IllIl11lIIll1111111II1l11l1I() {
      return this.I1III1llIIlII11;
   }

   @Generated
   public IlI11lIIlIl1Il1I1lI llI1lIlIIlI1l11llIll1l() {
      return this.Ed;
   }

   @Generated
   public boolean I1Il1l1lIlll1111l111Illll1I() {
      return this.Ee;
   }

   private static int IIIlIl1l1IlIl(String var0) {
      String var1 = var0.trim();
      if (var1.isEmpty()) {
         return -1;
      }

      for (int var2 = 0; var2 < var1.length(); var2++) {
         if (!Character.isDigit(var1.charAt(var2))) {
            return -1;
         }
      }

      try {
         return Integer.parseInt(var1);
      } catch (NumberFormatException var3) {
         return -1;
      }
   }

   public boolean l1llI1llllllI1I() {
      return this.I1III1llIIlII11.equals("Vanilla");
   }

   @EventTarget
   public void onPlayerTick(PlayerTickEvent var1) {
      if (__avt == 23070) {
         this.anarchy = this.lIlI111II();
         this.I1III1llIIlII11 = this.II1ll11lIIIIl1lI11II1I();
         this.Ef = this.I1lI1l1III1lI1l11l1ll1l1I();
         if (this.lIl111lllIlIl()) {
            this.Ed.reset();
         }
      } else {
         throw new IllegalStateException();
      }
   }

   public boolean I1I11IIII1l111I() {
      return this.I1III1llIIlII11.equals("FunTime");
   }

   @Generated
   public boolean ll11II11ll1ll1lII() {
      return this.Ef;
   }
}
