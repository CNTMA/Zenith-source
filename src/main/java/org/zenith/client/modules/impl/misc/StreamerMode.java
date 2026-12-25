package org.zenith.client.modules.impl.misc;

import com.darkmagician6.eventapi.EventTarget;
import java.lang.runtime.ObjectMethods;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Comparator;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.concurrent.ThreadLocalRandom;
import net.minecraft.client.gui.hud.PlayerListHud;
import net.minecraft.client.network.PlayerListEntry;
import net.minecraft.scoreboard.Scoreboard;
import net.minecraft.scoreboard.ScoreboardDisplaySlot;
import net.minecraft.scoreboard.ScoreboardEntry;
import net.minecraft.scoreboard.ScoreboardObjective;
import net.minecraft.scoreboard.Team;
import net.minecraft.text.MutableText;
import net.minecraft.text.Style;
import net.minecraft.text.Text;
import org.jetbrains.annotations.Nullable;
import org.zenith.I11IlIlI1II111IIIlIIlI1l;
import org.zenith.ModuleInfo;
import org.zenith.ModuleCategory;
import org.zenith.I1lII1l11IIIlI;
import org.zenith.I1lIIIll1lIIl1IllllIlIll11;
import org.zenith.IlI11lIIlIl1Il1I1lI;
import org.zenith.Module;
import org.zenith.PlayerTickEvent;

@ModuleInfo(name = "StreamerMode", category = ModuleCategory.MISC, description = "module.streamermode.description")
public final class StreamerMode extends Module {
   public static final StreamerMode IlIII1IIlIlll = new StreamerMode();
   private static final String[] I1I1I1111 = new String[]{
      "Dark",
      "Shadow",
      "Night",
      "Ice",
      "Fire",
      "Storm",
      "Ghost",
      "Sky",
      "Red",
      "Black",
      "White",
      "Mega",
      "Pro",
      "Lord",
      "King",
      "Big",
      "Crazy",
      "Toxic",
      "Demon",
      "Star",
      "Moon",
      "Blood",
      "Steel",
      "Frost",
      "Hyper",
      "Mad",
      "Evil",
      "Gold",
      "Neo",
      "Top"
   };
   private static final String[] lI1111lIlII11lIl1IlIIIl1llIIll = new String[]{
      "Wolf",
      "Killer",
      "Hunter",
      "Player",
      "Gamer",
      "Craft",
      "Boy",
      "Man",
      "Cat",
      "Fox",
      "Knight",
      "Tiger",
      "Ninja",
      "Dragon",
      "Reaper",
      "Master",
      "Warrior",
      "Legend",
      "Sniper",
      "Panda",
      "Bear",
      "Zombie",
      "Creeper",
      "God",
      "PvP",
      "Dog",
      "Bro",
      "Kid",
      "Rex",
      "Ace"
   };
   private final List<StreamerMode.l1I1IlllIlI> lllIl1lllIIIlIlI1l111llIlIl = new ArrayList<>();
   private final Map<String, Integer> I1I11l11111l11II11lI111 = new HashMap<>();
   private boolean ll11IllllI1I1I1I1IIIlIl1Il;
   private StreamerMode.II1Il11l111II11IIl III1Il1Il11IIl1lI111I1Il = StreamerMode.II1Il11l111II11IIl.ll11llI1111l;
   private int l1lI1Il111II1lll11Il1ll111I = -1;
   private int lllIl11Il111 = -1;
   private int lIIIlIlI1IlI1IIIll11 = -1;
   @Nullable
   private Text lll1l1I;
   @Nullable
   private Text lII1II11l1lI1I1IlI1lIIIl1I;
   @Nullable
   private Text I1IIlllIIlI1I11l1I1ll111lIII1I;
   @Nullable
   private Text llIll11l1IIllllI;
   @Nullable
   private String l111lII1I11;
   private final IlI11lIIlIl1Il1I1lI l1lI1111lIlII1l1II1I1 = new IlI11lIIlIl1Il1I1lI();
   private static final int IlI11I111IIl11lIlll1l1IIl11 = 1024;
   private final Map<String, String> Il1Ill1l1lll1I1IllIIIIIIlI = new HashMap<>();
   private final List<String> l11llI1I1llIIlIlI11lllIlIIl1 = new ArrayList<>();
   private static final int __avt = __aetherealVaultGate();

   @Nullable
   public Text l1lll1lIII1l11() {
      return this.lll1l1I;
   }

   @EventTarget
   public void onPlayerTick(PlayerTickEvent var1) {
      if (this.III1Il1Il11IIl1lI111I1Il != StreamerMode.II1Il11l111II11IIl.ll11llI1111l && GC.player != null && GC.world != null) {
         int var2 = org.zenith.II1Il11l111II11IIl.l1I1IlllIlI().lI1IlIl1I11II111l11l().lll1I1l1l111ll();
         switch (this.III1Il1Il11IIl1lI111I1Il) {
            case llIIlIllllI1l1Il1IlI11:
               if (var2 == this.l1lI1Il111II1lll11Il1ll111I) {
                  this.III1Il1Il11IIl1lI111I1Il = StreamerMode.II1Il11l111II11IIl.IIl1II11lllII;
                  this.l1lI1111lIlII1l1II1I1.reset();
               } else if (this.l1lI1111lIlII1l1II1I1.IIIIlIllI1111I1lIl(60000L)) {
                  this.III1Il1Il11IIl1lI111I1Il = StreamerMode.II1Il11l111II11IIl.ll11llI1111l;
                  I11IlIlI1II111IIIlIIlI1l.SimulatedPlayerInput("Не дождался захода на ан" + this.l1lI1Il111II1lll11Il1ll111I);
               }
               break;
            case IIl1II11lllII:
               int var3 = GC.player.networkHandler.getListedPlayerListEntries().size();
               if (this.l1lI1111lIlII1l1II1I1.IIIIlIllI1111I1lIl(5000L) && var3 > 1 || this.l1lI1111lIlII1l1II1I1.IIIIlIllI1111I1lIl(15000L)) {
                  this.lIl1l1IllII1Il1lIlIIl1l();
                  this.III1Il1Il11IIl1lI111I1Il = StreamerMode.II1Il11l111II11IIl.IlI11l1IIl11I1ll11ll1lI1I;
                  this.l1lI1111lIlII1l1II1I1.reset();
                  this.II1l11Il1I1I(this.lllIl11Il111);
               }
               break;
            case IlI11l1IIl11I1ll11ll1lI1I:
               if (var2 == this.lllIl11Il111 || this.l1lI1111lIlII1l1II1I1.IIIIlIllI1111I1lIl(60000L)) {
                  this.III1Il1Il11IIl1lI111I1Il = StreamerMode.II1Il11l111II11IIl.ll11llI1111l;
                  this.ll11IllllI1I1I1I1IIIlIl1Il = !this.lllIl1lllIIIlIlI1l111llIlIl.isEmpty();
                  if (this.ll11IllllI1I1I1I1IIIlIl1Il) {
                     I11IlIlI1II111IIIlIIlI1l.lI1Il1ll1l1l11III(
                        "Спарсил " + this.lllIl1lllIIIlIlI1l111llIlIl.size() + " ников с ан" + this.l1lI1Il111II1lll11Il1ll111I + ", таб подменён"
                     );
                  } else {
                     I11IlIlI1II111IIIlIIlI1l.SimulatedPlayerInput("Таб на ан" + this.l1lI1Il111II1lll11Il1ll111I + " спарсить не вышло");
                  }
               }
         }
      }
   }

   private String l1ll1IIlll1ll() {
      ThreadLocalRandom var1 = ThreadLocalRandom.current();

      for (int var2 = 0; var2 < 100; var2++) {
         String var3 = this.II1Il11l111II11IIl(var1);
         if (var3.length() <= 16 && !this.lI11l1lIlIlI1l(var3)) {
            return var3;
         }
      }

      String var4 = "Player" + var1.nextInt(1000, 10000);

      while (this.lI11l1lIlIlI1l(var4)) {
         var4 = "Player" + var1.nextInt(1000, 10000);
      }

      return var4;
   }

   @Nullable
   public Text IIlIl11lllll111l1ll11llIllI1() {
      return this.I1IIlllIIlI1I11l1I1ll111lIII1I;
   }

   public Text l1lll11l1l(PlayerListEntry var1) {
      if (this.llI1ll11II1l1() && var1 != null && GC.player != null) {
         String var2 = var1.getProfile().name();
         if (var2.equals(GC.player.getNameForScoreboard())) {
            return null;
         }

         StreamerMode.l1I1IlllIlI var3 = this.Il1ll111lIIlI1ll11lIIl(var2);
         return var3 == null ? null : var3.llIIll11l1l11IIIll().copy();
      } else {
         return null;
      }
   }

   public void l1lI1l1111II111I11l(int var1) {
      if (__avt == 23070) {
         if (!this.isEnabled()) {
            I11IlIlI1II111IIIlIIlI1l.IIl11I11lI1lI("Сначала включи StreamerMode");
         } else if (GC.player != null && GC.player.networkHandler != null) {
            if (this.III1Il1Il11IIl1lI111I1Il != StreamerMode.II1Il11l111II11IIl.ll11llI1111l) {
               I11IlIlI1II111IIIlIIlI1l.IIl11I11lI1lI("Парс уже идёт");
            } else {
               int var2 = org.zenith.II1Il11l111II11IIl.l1I1IlllIlI().lI1IlIl1I11II111l11l().lll1I1l1l111ll();
               if (var2 == -1) {
                  I11IlIlI1II111IIIlIIlI1l.SimulatedPlayerInput("Не вижу номер текущей анархии, зайди на анку");
               } else if (var2 == var1) {
                  I11IlIlI1II111IIIlIIlI1l.SimulatedPlayerInput("Ты уже на ан" + var1 + ", выбери другую");
               } else {
                  this.lllIl11Il111 = var2;
                  this.l1lI1Il111II1lll11Il1ll111I = var1;
                  this.ll11IllllI1I1I1I1IIIlIl1Il = false;
                  this.IlIl1I1lIIII1II1I1II1lI1IllIl();
                  this.III1Il1Il11IIl1lI111I1Il = StreamerMode.II1Il11l111II11IIl.llIIlIllllI1l1Il1IlI11;
                  this.l1lI1111lIlII1l1II1I1.reset();
                  this.II1l11Il1I1I(var1);
                  I11IlIlI1II111IIIlIIlI1l.lI1Il1ll1l1l11III("Иду на ан" + var1 + " за табом, потом вернусь на ан" + var2);
               }
            }
         }
      } else {
         throw new IllegalStateException();
      }
   }

   private StreamerMode() {
   }

   public boolean JsonFileUtils(long var1) {
      return false;
   }

   private void IlIl1I1lIIII1II1I1II1lI1IllIl() {
      this.lIIIlIlI1IlI1IIIll11 = -1;
      this.lll1l1I = null;
      this.lII1II11l1lI1I1IlI1lIIIl1I = null;
      this.I1IIlllIIlI1I11l1I1ll111lIII1I = null;
      this.llIll11l1IIllllI = null;
      this.l111lII1I11 = null;
   }

   public void ll1lIlllII1l1lI1() {
      if (__avt == 23070) {
         this.lllIl1lllIIIlIlI1l111llIlIl.clear();
         this.I1I11l11111l11II11lI111.clear();
         this.ll11IllllI1I1I1I1IIIlIl1Il = false;
         this.IlIl1I1lIIII1II1I1II1lI1IllIl();
         this.III1Il1Il11IIl1lI111I1Il = StreamerMode.II1Il11l111II11IIl.ll11llI1111l;
         I11IlIlI1II111IIIlIIlI1l.lI1Il1ll1l1l11III("Спаршенный таб очищен");
      } else {
         throw new IllegalStateException();
      }
   }

   @Nullable
   public Text I1I1lI1I1III1IIlll111Ill1llI() {
      return this.llIll11l1IIllllI;
   }

   private StreamerMode.l1I1IlllIlI Il1ll111lIIlI1ll11lIIl(String var1) {
      if (this.lllIl1lllIIIlIlI1l111llIlIl.isEmpty()) {
         return null;
      }

      Integer var2 = this.I1I11l11111l11II11lI111.get(var1);
      if (var2 == null) {
         var2 = this.II11I1lI1l();
         this.I1I11l11111l11II11lI111.put(var1, var2);
      }

      return this.lllIl1lllIIIlIlI1l111llIlIl.get(var2);
   }

   @Nullable
   public Text lI1IIIl11IlI11I() {
      return this.lII1II11l1lI1I1IlI1lIIIl1I;
   }

   public String ll1lI111IIIIIIIlIl11I11II(String var1) {
      if (!this.llI1ll11II1l1() || var1 == null || GC.player == null) {
         return var1;
      }

      if (var1.equals(GC.player.getNameForScoreboard())) {
         return var1;
      }

      StreamerMode.l1I1IlllIlI var2 = this.Il1ll111lIIlI1ll11lIIl(var1);
      return var2 == null ? var1 : var2.lI1llIIIlllllI();
   }

   public boolean llI1ll11II1l1() {
      return this.isEnabled()
         && this.ll11IllllI1I1I1I1IIIlIl1Il
         && this.III1Il1Il11IIl1lI111I1Il == StreamerMode.II1Il11l111II11IIl.ll11llI1111l
         && !this.lllIl1lllIIIlIlI1l111llIlIl.isEmpty();
   }

   private int II11I1lI1l() {
      HashSet var1 = new HashSet();
      if (GC.player != null && GC.player.networkHandler != null) {
         for (PlayerListEntry var3 : GC.player.networkHandler.getListedPlayerListEntries()) {
            Integer var4 = this.I1I11l11111l11II11lI111.get(var3.getProfile().name());
            if (var4 != null) {
               var1.add(var4);
            }
         }
      } else {
         var1.addAll(this.I1I11l11111l11II11lI111.values());
      }

      for (int var5 = 0; var5 < this.lllIl1lllIIIlIlI1l111llIlIl.size(); var5++) {
         if (!var1.contains(var5)) {
            return var5;
         }
      }

      this.lllIl1lllIIIlIlI1l111llIlIl.add(this.Il1IllI1lll1lI11lll1Il());
      return this.lllIl1lllIIIlIlI1l111llIlIl.size() - 1;
   }

   private boolean lI11l1lIlIlI1l(String var1) {
      for (StreamerMode.l1I1IlllIlI var3 : this.lllIl1lllIIIlIlI1l111llIlIl) {
         if (var3.lI1llIIIlllllI().equalsIgnoreCase(var1)) {
            return true;
         }
      }

      if (GC.player != null && GC.player.networkHandler != null) {
         for (PlayerListEntry var5 : GC.player.networkHandler.getListedPlayerListEntries()) {
            if (var5.getProfile().name().equalsIgnoreCase(var1)) {
               return true;
            }
         }
      }

      return false;
   }

   private String I1Il1lIll(String var1) {
      this.IIllllI111I1IIIIll1();
      if (this.Il1Ill1l1lll1I1IllIIIIIIlI.containsKey(var1)) {
         return this.Il1Ill1l1lll1I1IllIIIIIIlI.get(var1);
      }

      String var2 = null;

      for (String var4 : this.l11llI1I1llIIlIlI11lllIlIIl1) {
         if ((var2 == null || var4.length() > var2.length()) && var1.contains(var4)) {
            var2 = var4;
         }
      }

      if (this.Il1Ill1l1lll1I1IllIIIIIIlI.size() >= 1024) {
         this.Il1Ill1l1lll1I1IllIIIIIIlI.clear();
      }

      this.Il1Ill1l1lll1I1IllIIIIIIlI.put(var1, var2);
      return var2;
   }

   private void II1l11Il1I1I(int var1) {
      if (org.zenith.II1Il11l111II11IIl.l1I1IlllIlI().lI1IlIl1I11II111l11l().IIlI1IIII1IIl1ll1lIl()) {
         org.zenith.II1Il11l111II11IIl.l1I1IlllIlI().l1lll11l1l().reconnect(var1);
      } else {
         GC.player.networkHandler.sendChatCommand("an" + var1);
      }
   }

   private Style l11IIl1Il1l1llIIlIIl11I() {
      for (StreamerMode.l1I1IlllIlI var2 : this.lllIl1lllIIIlIlI1l111llIlIl) {
         if (var2.ll11lIllIll1I().getString().equals(var2.lI1llIIIlllllI())) {
            Style[] var3 = new Style[1];
            var2.ll11lIllIll1I().asOrderedText().accept((var1, var2x, var3x) -> {
               var3[0] = var2x;
               return false;
            });
            if (var3[0] != null) {
               return var3[0];
            }
         }
      }

      return Style.EMPTY;
   }

   public void JsonFileUtils(List<PlayerListEntry> var1) {
      if (this.llI1ll11II1l1()) {
         for (PlayerListEntry var3 : var1) {
            this.Il1ll111lIIlI1ll11lIIl(var3.getProfile().name());
         }

         var1.sort(Comparator.comparingInt(var1x -> this.I1I11l11111l11II11lI111.getOrDefault(var1x.getProfile().name(), Integer.MAX_VALUE)));
      }
   }

   private StreamerMode.l1I1IlllIlI Il1IllI1lll1lI11lll1Il() {
      String var1 = this.l1ll1IIlll1ll();
      MutableText var2 = Text.literal(var1).setStyle(this.l11IIl1Il1l1llIIlIIl11I());
      return new StreamerMode.l1I1IlllIlI(var1, var2, var2);
   }

   private String II1Il11l111II11IIl(ThreadLocalRandom var1) {
      String var2 = I1I1I1111[var1.nextInt(I1I1I1111.length)];
      String var3 = lI1111lIlII11lIl1IlIIIl1llIIll[var1.nextInt(lI1111lIlII11lIl1IlIIIl1llIIll.length)];

      return switch (var1.nextInt(7)) {
         case 0 -> var2 + var3;
         case 1 -> var2 + var3 + var1.nextInt(1, 100);
         case 2 -> var2 + var3 + var1.nextInt(2007, 2013);
         case 3 -> var2 + "_" + var3;
         case 4 -> (var2 + var3).toLowerCase(Locale.ROOT);
         case 5 -> "_" + var2 + var3 + "_";
         default -> "x" + var2 + var3 + "x";
      };
   }

   public Text l1I1IlllIlI(Text var1, String var2) {
      if (!this.llI1ll11II1l1() || var1 == null || var2 == null || GC.player == null) {
         return var1;
      }

      if (var2.equals(GC.player.getNameForScoreboard())) {
         return var1;
      }

      StreamerMode.l1I1IlllIlI var3 = this.Il1ll111lIIlI1ll11lIIl(var2);
      return (Text)(var3 == null ? var1 : I1lII1l11IIIlI.II1Il11l111II11IIl(var1, var2, var3.ll11lIllIll1I().copy()));
   }

   private void l1I1llIlllIlIII1IIll1l1I111I1() {
      if (GC.player != null && GC.world != null) {
         this.lIIIlIlI1IlI1IIIll11 = GC.player.networkHandler.getListedPlayerListEntries().size();
         PlayerListHud var1 = GC.inGameHud.getPlayerListHud();
         this.I1IIlllIIlI1I11l1I1ll111lIII1I = I1lIIIll1lIIl1IllllIlIll11.l11II1IIl1IIlIll1IIl(var1.header);
         if (this.I1IIlllIIlI1I11l1I1ll111lIII1I == null) {
            this.I1IIlllIIlI1I11l1I1ll111lIII1I = I1lIIIll1lIIl1IllllIlIll11.l11II1IIl1IIlIll1IIl(var1.footer);
         }

         this.llIll11l1IIllllI = I1lIIIll1lIIl1IllllIlIll11.IIIlll111l111(var1.header);
         if (this.llIll11l1IIllllI == null) {
            this.llIll11l1IIllllI = I1lIIIll1lIIl1IllllIlIll11.IIIlll111l111(var1.footer);
         }

         if (this.llIll11l1IIllllI != null) {
            int var2 = I1lIIIll1lIIl1IllllIlIll11.lI1IlIl1I11II111l11l(this.llIll11l1IIllllI);
            if (var2 > 0) {
               this.lIIIlIlI1IlI1IIIll11 = var2;
            }
         }

         Scoreboard var9 = GC.world.getScoreboard();
         ScoreboardObjective var3 = var9.getObjectiveForSlot(ScoreboardDisplaySlot.SIDEBAR);
         if (var3 != null) {
            for (ScoreboardEntry var5 : var9.getScoreboardEntries(var3)) {
               if (!var5.hidden()) {
                  Team var6 = var9.getScoreHolderTeam(var5.owner());
                  MutableText var7 = Team.decorateName(var6, var5.name());
                  if (I1lIIIll1lIIl1IllllIlIll11.lIIIlI1III1(var7)) {
                     this.lll1l1I = var7.copy();
                  } else if (I1lIIIll1lIIl1IllllIlIll11.IIl1IlII1III1IIl1IIl(var7)) {
                     this.lII1II11l1lI1I1IlI1lIIIl1I = var7.copy();
                     int var8 = I1lIIIll1lIIl1IllllIlIll11.lI1IlIl1I11II111l11l(var7);
                     if (var8 > 0) {
                        this.lIIIlIlI1IlI1IIIll11 = var8;
                     }
                  }
               }
            }
         }

         this.l111lII1I11 = I1lIIIll1lIIl1IllllIlIll11.l1I1IIl111Il1l1l(this.lll1l1I);
         if (this.l111lII1I11 == null) {
            this.l111lII1I11 = I1lIIIll1lIIl1IllllIlIll11.l1I1IIl111Il1l1l(this.I1IIlllIIlI1I11l1I1ll111lIII1I);
         }
      }
   }

   @Nullable
   public String ll11l1111lIll() {
      return this.l111lII1I11;
   }

   private void lIl1l1IllII1Il1lIlIIl1l() {
      this.lllIl1lllIIIlIlI1l111llIlIl.clear();
      this.I1I11l11111l11II11lI111.clear();
      this.IlIl1I1lIIII1II1I1II1lI1IllIl();
      String var1 = GC.player.getNameForScoreboard();

      for (PlayerListEntry var3 : GC.inGameHud.getPlayerListHud().collectPlayerEntries()) {
         String var4 = var3.getProfile().name();
         if (!var4.equals(var1)) {
            MutableText var5 = NameProtect.IIIlIlIl11I1lllIIlIIIIII.IllI1l1l1(var3).copy();
            this.lllIl1lllIIIlIlI1l111llIlIl.add(new StreamerMode.l1I1IlllIlI(var4, var5, this.IllI1l1l1(var5, var4)));
         }
      }

      this.l1I1llIlllIlIII1IIll1l1I111I1();
   }

   private Text IllI1l1l1(Text var1, String var2) {
      ArrayList var3 = new ArrayList();
      StringBuilder var4 = new StringBuilder();
      var1.asOrderedText().accept((var2x, var3x, var4x) -> {
         var3.add(Text.literal(new String(Character.toChars(var4x))).setStyle(var3x));
         var4.appendCodePoint(var4x);
         return true;
      });
      int var5 = var4.indexOf(var2);
      if (var5 == -1) {
         return var1.copy();
      }

      int var6 = var4.toString().codePointCount(0, var5 + var2.length());
      MutableText var7 = Text.empty();

      for (int var8 = 0; var8 < var6 && var8 < var3.size(); var8++) {
         var7.append((Text)var3.get(var8));
      }

      return var7;
   }

   private static int __aetherealVaultGate() {
      return 23070;
   }

   public Text MojangApi(Text var1) {
      if (this.llI1ll11II1l1() && var1 != null && GC.player != null && GC.player.networkHandler != null) {
         String var2 = this.I1Il1lIll(var1.getString());
         return var2 == null ? var1 : this.l1I1IlllIlI(var1, var2);
      } else {
         return var1;
      }
   }

   private void IIllllI111I1IIIIll1() {
      Collection var1 = GC.player.networkHandler.getListedPlayerListEntries();
      boolean var2 = var1.size() == this.l11llI1I1llIIlIlI11lllIlIIl1.size();
      if (var2) {
         int var3 = 0;

         for (PlayerListEntry var5 : var1) {
            if (!var5.getProfile().name().equals(this.l11llI1I1llIIlIlI11lllIlIIl1.get(var3++))) {
               var2 = false;
               break;
            }
         }
      }

      if (!var2) {
         this.l11llI1I1llIIlIlI11lllIlIIl1.clear();

         for (PlayerListEntry var7 : var1) {
            this.l11llI1I1llIIlIlI11lllIlIIl1.add(var7.getProfile().name());
         }

         this.Il1Ill1l1lll1I1IllIIIIIIlI.clear();
      }
   }

   public int lII1lI1lII1l() {
      return this.lIIIlIlI1IlI1IIIll11;
   }

   enum II1Il11l111II11IIl {
      ll11llI1111l,
      llIIlIllllI1l1Il1IlI11,
      IIl1II11lllII,
      IlI11l1IIl11I1ll11ll1lI1I;

      private static final int __avt = __aetherealVaultGate();

      private static int __aetherealVaultGate() {
         return 23070;
      }
   }

   public static final class l1I1IlllIlI {
      private final String IlII111I11lllIIl;
      private final Text Il1I1lII11l1Il1;
      private final Text IlIl1lIlll1I11III1l;
      private static final int __avt = 23070;

      @Override
      public final String toString() {
         return "l1I1IlllIlI[" + "nick=" + this.IlII111I11lllIIl + ", " + "tabText=" + this.Il1I1lII11l1Il1 + ", " + "headText=" + this.IlIl1lIlll1I11III1l + "]";
      }

      public Text ll11lIllIll1I() {
         return this.IlIl1lIlll1I11III1l;
      }

      private l1I1IlllIlI(String var1, Text var2, Text var3) {
         this.IlII111I11lllIIl = var1;
         this.Il1I1lII11l1Il1 = var2;
         this.IlIl1lIlll1I11III1l = var3;
      }

      private static int __aetherealVaultGate() {
         return 23070;
      }

      public String lI1llIIIlllllI() {
         return this.IlII111I11lllIIl;
      }

      @Override
      public final int hashCode() {
         return java.util.Objects.hash(this.IlII111I11lllIIl, this.Il1I1lII11l1Il1, this.IlIl1lIlll1I11III1l);
      }

      public Text llIIll11l1l11IIIll() {
         return this.Il1I1lII11l1Il1;
      }
   }
}
