package org.zenith.client.modules.impl.misc;

import com.darkmagician6.eventapi.EventTarget;
import java.io.File;
import java.io.FileWriter;
import java.io.PrintWriter;
import java.lang.reflect.Field;
import java.lang.reflect.Modifier;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashSet;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.regex.Pattern;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.network.PlayerListEntry;
import net.minecraft.entity.Entity;
import net.minecraft.network.packet.Packet;
import net.minecraft.network.packet.s2c.common.CustomPayloadS2CPacket;
import net.minecraft.network.packet.s2c.play.OpenScreenS2CPacket;
import net.minecraft.network.packet.s2c.play.OverlayMessageS2CPacket;
import net.minecraft.network.packet.s2c.play.PlayerListHeaderS2CPacket;
import net.minecraft.network.packet.s2c.play.PlayerListS2CPacket;
import net.minecraft.network.packet.s2c.play.ScoreboardObjectiveUpdateS2CPacket;
import net.minecraft.network.packet.s2c.play.ScoreboardScoreUpdateS2CPacket;
import net.minecraft.network.packet.s2c.play.SubtitleS2CPacket;
import net.minecraft.network.packet.s2c.play.TeamS2CPacket;
import net.minecraft.network.packet.s2c.play.TitleS2CPacket;
import net.minecraft.network.packet.s2c.play.PlayerListS2CPacket.Entry;
import net.minecraft.scoreboard.Scoreboard;
import net.minecraft.scoreboard.ScoreboardEntry;
import net.minecraft.scoreboard.ScoreboardObjective;
import net.minecraft.scoreboard.Team;
import net.minecraft.text.Text;
import org.zenith.I11IlIlI1II111IIIlIIlI1l;
import org.zenith.ModuleInfo;
import org.zenith.ModuleCategory;
import org.zenith.Module;
import org.zenith.BooleanSetting;
import org.zenith.PlayerTickEvent;
import org.zenith.PacketEvent;

@ModuleInfo(name = "PacketAudit", category = ModuleCategory.MISC, description = "module.packetaudit.description")
public class PacketAudit extends Module {
   public static final PacketAudit l1IIl11Il1111l1l1llIl = new PacketAudit();
   private final BooleanSetting census = new BooleanSetting("module.packetAudit.census", true);
   private final BooleanSetting details = new BooleanSetting("module.packetAudit.details", true);
   private final BooleanSetting raw = new BooleanSetting("module.packetAudit.raw", true);
   private final BooleanSetting outgoing = new BooleanSetting("module.packetAudit.outgoing", true);
   private final BooleanSetting snapshots = new BooleanSetting("module.packetAudit.snapshots", true);
   private static final int Il1lII1llIIl1l = 40;
   private static final int IlII1IlllI1l1IIl1Illl = 4;
   private static final int l1lIlIl111I = 400;
   private static final long IIl1111l11l111IIl1I1IlI = 30000L;
   private static final Set<String> l1I1l1I1IIllIlIII11 = Set.of(
      "CommonPingS2CPacket", "KeepAliveS2CPacket", "WorldTimeUpdateS2CPacket", "ChunkDataS2CPacket", "LightUpdateS2CPacket", "ChunkDeltaUpdateS2CPacket"
   );
   private static final Pattern IlII111lIl1lI1lIl = Pattern.compile("§.");
   private final Map<String, AtomicInteger> ll1IIl11111111 = new ConcurrentHashMap<>();
   private final Map<String, Set<String>> lIl11Ill1I1 = new LinkedHashMap<>();
   private final Map<String, AtomicInteger> III1lIl1lIIl1lIIl1111I1ll1I = new ConcurrentHashMap<>();
   private final Map<String, AtomicInteger> lI111II111lIl1Il1lI1IIIlIll1 = new ConcurrentHashMap<>();
   private long lastSnapshot;
   private PrintWriter llll1Il1lII1;
   private long l1II1l1lIlIll;
   private static final int __avt = __aetherealVaultGate();

   private void ModuleCategory(String var1) {
      if (this.llll1Il1lII1 != null) {
         this.llll1Il1lII1.println(var1);
      }
   }

   private void l1l1I1I1II1Il1l1lI(String var1, String var2) {
      if (var2 != null && !var2.isBlank()) {
         Set var3 = this.lIl11Ill1I1.computeIfAbsent(var1, var0 -> new HashSet<>());
         if (var3.size() < 40 && var3.add(var2)) {
            this.ModuleCategory(var1 + "| " + var2);
         }
      }
   }

   @Override
   public void onDisable() {
      if (__avt == 23070) {
         super.onDisable();
         this.I11I111ll();
         this.lllI1l1lIlIIIl1IIl11lIlIIl111();
      } else {
         throw new IllegalStateException();
      }
   }

   @Override
   public void onEnable() {
      if (__avt == 23070) {
         this.ll1IIl11111111.clear();
         this.lIl11Ill1I1.clear();
         this.III1lIl1lIIl1lIIl1111I1ll1I.clear();
         this.lI111II111lIl1Il1lI1IIIlIll1.clear();
         super.onEnable();
         this.l1II1l1lIlIll = System.currentTimeMillis();
         this.PlayerInputEvent();
         this.ModuleCategory("=== PacketAudit start ===");
      } else {
         throw new IllegalStateException();
      }
   }

   private void II11IIlI1lIIl() {
      if (GC.getNetworkHandler() != null && GC.world != null) {
         this.ModuleCategory("--- snapshot ---");
         Collection var1 = GC.getNetworkHandler().getPlayerList();
         this.ModuleCategory("tab.size| " + var1.size());

         for (PlayerListEntry var3 : var1) {
            Team var4 = var3.getScoreboardTeam();
            this.ModuleCategory(
               "tab| "
                  + var3.getProfile().name()
                  + " uuid="
                  + var3.getProfile().id()
                  + " ping="
                  + var3.getLatency()
                  + " mode="
                  + var3.getGameMode()
                  + " team="
                  + (var4 == null ? "-" : var4.getName())
                  + " display="
                  + this.l1lll11l1l(var3.getDisplayName())
            );
         }

         Scoreboard var7 = GC.world.getScoreboard();

         for (ScoreboardObjective var11 : var7.getObjectives()) {
            this.ModuleCategory(
               "obj| " + var11.getName() + " crit=" + var11.getCriterion().getName() + " display=" + this.l1lll11l1l(var11.getDisplayName())
            );

            for (ScoreboardEntry var6 : var7.getScoreboardEntries(var11)) {
               this.ModuleCategory("score| " + var11.getName() + " " + var6.owner() + " = " + var6.value());
            }
         }

         for (Team var12 : var7.getTeams()) {
            this.ModuleCategory(
               "team.full| "
                  + var12.getName()
                  + " prefix="
                  + this.l1lll11l1l(var12.getPrefix())
                  + " suffix="
                  + this.l1lll11l1l(var12.getSuffix())
                  + " color="
                  + var12.getColor()
                  + " members="
                  + var12.getPlayerList()
            );
         }

         LinkedHashMap var10 = new LinkedHashMap();

         for (Entity var14 : GC.world.getEntities()) {
            var10.merge(var14.getType().toString(), 1, Integer::sum);
         }

         this.ModuleCategory("entities| " + var10);
      }
   }

   private String l1lll11l1l(Text var1) {
      return var1 == null ? "" : IlII111lIl1lI1lIl.matcher(var1.getString()).replaceAll("").trim();
   }

   private String l11II1IIl1IIlIll1IIl(Object var1) {
      StringBuilder var2 = new StringBuilder();

      for (Class var3 = var1.getClass(); var3 != null && var3 != Object.class; var3 = var3.getSuperclass()) {
         for (Field var7 : var3.getDeclaredFields()) {
            if (!Modifier.isStatic(var7.getModifiers())) {
               try {
                  var7.setAccessible(true);
                  Object var8 = var7.get(var1);
                  String var9 = var8 instanceof Text var10 ? this.l1lll11l1l(var10) : String.valueOf(var8);
                  if (var9.length() > 400) {
                     var9 = var9.substring(0, 400) + "...";
                  }

                  var2.append(var7.getName()).append('=').append(var9).append("; ");
               } catch (Throwable var11) {
               }
            }
         }
      }

      return var2.toString();
   }

   @EventTarget
   public void onPacket(PacketEvent var1) {
      Packet var2 = var1.lII11l1II11lllI111I1l1I1l1();
      if (var2 != null) {
         if (!var1.Ill1ll1I11l1lllIIl()) {
            if (this.outgoing.isEnabled()) {
               String var15 = var2.getClass().getSimpleName();
               this.lI111II111lIl1Il1lI1IIIlIll1.computeIfAbsent(var15, var0 -> new AtomicInteger()).incrementAndGet();
               this.II1Il11l111II11IIl("sent:" + var15, var2);
            }
         } else {
            this.II1Il11l111II11IIl(var2.getClass().getSimpleName(), var2);
            if (this.census.isEnabled()) {
               this.ll1IIl11111111.computeIfAbsent(var2.getClass().getSimpleName(), var0 -> new AtomicInteger()).incrementAndGet();
            }

            if (this.details.isEnabled()) {
               if (var2 instanceof ScoreboardObjectiveUpdateS2CPacket var3) {
                  this.l1l1I1I1II1Il1l1lI("scoreboard.objective", var3.getName() + " = " + this.l1lll11l1l(var3.getDisplayName()));
               } else if (var2 instanceof ScoreboardScoreUpdateS2CPacket var4) {
                  this.l1l1I1I1II1Il1l1lI(
                     "scoreboard.score",
                     var4.objectiveName()
                        + " "
                        + var4.scoreHolderName()
                        + " = "
                        + var4.score()
                        + var4.display().map(var1x -> " [" + this.l1lll11l1l(var1x) + "]").orElse("")
                  );
               } else if (var2 instanceof TeamS2CPacket var5) {
                  this.l1l1I1I1II1Il1l1lI("team", var5.getTeamName() + " " + var5.getTeamOperation() + " members=" + var5.getPlayerNames());
               } else if (var2 instanceof PlayerListHeaderS2CPacket var6) {
                  this.l1l1I1I1II1Il1l1lI("tab.header", this.l1lll11l1l(var6.header()));
                  this.l1l1I1I1II1Il1l1lI("tab.footer", this.l1lll11l1l(var6.footer()));
               } else if (var2 instanceof PlayerListS2CPacket var7) {
                  for (Entry var14 : var7.getEntries()) {
                     if (var14.displayName() != null) {
                        this.l1l1I1I1II1Il1l1lI("tab.entry", this.l1lll11l1l(var14.displayName()) + " ping=" + var14.latency());
                     }
                  }
               } else if (var2 instanceof OpenScreenS2CPacket var8) {
                  this.l1l1I1I1II1Il1l1lI("screen.open", this.l1lll11l1l(var8.getName()) + " type=" + var8.getScreenHandlerType());
               } else if (var2 instanceof TitleS2CPacket var9) {
                  this.l1l1I1I1II1Il1l1lI("title", this.l1lll11l1l(var9.text()));
               } else if (var2 instanceof SubtitleS2CPacket var10) {
                  this.l1l1I1I1II1Il1l1lI("subtitle", this.l1lll11l1l(var10.text()));
               } else if (var2 instanceof OverlayMessageS2CPacket var11) {
                  this.l1l1I1I1II1Il1l1lI("actionbar", this.l1lll11l1l(var11.text()));
               } else if (var2 instanceof CustomPayloadS2CPacket var12) {
                  this.l1l1I1I1II1Il1l1lI("payload", var12.payload().getId().id().toString());
               }
            }
         }
      }
   }

   private void lllI1l1lIlIIIl1IIl11lIlIIl111() {
      if (this.llll1Il1lII1 != null) {
         try {
            this.llll1Il1lII1.close();
         } catch (Exception var2) {
         }

         this.llll1Il1lII1 = null;
      }
   }

   private static int __aetherealVaultGate() {
      return 23070;
   }

   private void PlayerInputEvent() {
      try {
         File var1 = new File(MinecraftClient.getInstance().runDirectory, "zenith-itemdump");
         if (!var1.exists() && !var1.mkdirs()) {
            return;
         }

         File var2 = new File(var1, "packetaudit-" + System.currentTimeMillis() + ".log");
         this.llll1Il1lII1 = new PrintWriter(new FileWriter(var2, true), true);
         I11IlIlI1II111IIIlIIlI1l.lI1Il1ll1l1l11III("PacketAudit: " + var2.getName());
      } catch (Exception var3) {
         this.llll1Il1lII1 = null;
      }
   }

   private void II1Il11l111II11IIl(String var1, Packet<?> var2) {
      if (this.raw.isEnabled()) {
         if (!l1I1l1I1IIllIlIII11.contains(var1.replace("sent:", ""))) {
            AtomicInteger var3 = this.III1lIl1lIIl1lIIl1111I1ll1I.computeIfAbsent(var1, var0 -> new AtomicInteger());
            if (var3.incrementAndGet() <= 4) {
               this.ModuleCategory("raw| " + var1 + " " + this.l11II1IIl1IIlIll1IIl(var2));
            }
         }
      }
   }

   @EventTarget
   public void onPlayerTick(PlayerTickEvent var1) {
      if (this.snapshots.isEnabled()) {
         long var2 = System.currentTimeMillis();
         if (var2 - this.lastSnapshot >= 30000L) {
            this.lastSnapshot = var2;
            this.II11IIlI1lIIl();
         }
      }
   }

   private PacketAudit() {
   }

   private void I11I111ll() {
      long var1 = Math.max(1L, (System.currentTimeMillis() - this.l1II1l1lIlIll) / 1000L);
      this.ModuleCategory("=== PacketAudit report (" + var1 + " c) ===");
      ArrayList var3 = new ArrayList<>(this.ll1IIl11111111.entrySet());
      var3.sort((var0, var1x) -> Integer.compare(((AtomicInteger)var1x.getValue()).get(), ((AtomicInteger)var0.getValue()).get()));

      for (java.util.Map.Entry var5 : var3) {
         this.ModuleCategory(
            String.format("%-46s %6d  %.1f/с", var5.getKey(), ((AtomicInteger)var5.getValue()).get(), (double)((AtomicInteger)var5.getValue()).get() / var1)
         );
      }

      if (!this.lI111II111lIl1Il1lI1IIIlIll1.isEmpty()) {
         this.ModuleCategory("--- исходящие ---");
         ArrayList var7 = new ArrayList<>(this.lI111II111lIl1Il1lI1IIIlIll1.entrySet());
         var7.sort((var0, var1x) -> Integer.compare(((AtomicInteger)var1x.getValue()).get(), ((AtomicInteger)var0.getValue()).get()));

         for (java.util.Map.Entry var6 : var7) {
            this.ModuleCategory(
               String.format("%-46s %6d  %.1f/s", var6.getKey(), ((AtomicInteger)var6.getValue()).get(), (double)((AtomicInteger)var6.getValue()).get() / var1)
            );
         }
      }

      this.II11IIlI1lIIl();
      I11IlIlI1II111IIIlIIlI1l.lI1Il1ll1l1l11III("PacketAudit: типов " + this.ll1IIl11111111.size() + ", отчёт записан");
   }
}
