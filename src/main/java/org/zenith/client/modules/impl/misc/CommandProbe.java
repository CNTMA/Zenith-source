package org.zenith.client.modules.impl.misc;

import com.darkmagician6.eventapi.EventTarget;
import com.mojang.brigadier.tree.ArgumentCommandNode;
import com.mojang.brigadier.tree.CommandNode;
import com.mojang.brigadier.tree.LiteralCommandNode;
import com.mojang.brigadier.tree.RootCommandNode;
import java.io.File;
import java.io.FileWriter;
import java.io.PrintWriter;
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Deque;
import java.util.HashSet;
import java.util.List;
import java.util.Set;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.network.ClientCommandSource;
import net.minecraft.network.packet.c2s.play.RequestCommandCompletionsC2SPacket;
import net.minecraft.network.packet.s2c.play.CommandSuggestionsS2CPacket;
import net.minecraft.network.packet.s2c.play.CommandSuggestionsS2CPacket.Suggestion;
import org.zenith.I11IlIlI1II111IIIlIIlI1l;
import org.zenith.ModuleInfo;
import org.zenith.ModuleCategory;
import org.zenith.NumberSetting;
import org.zenith.Module;
import org.zenith.BooleanSetting;
import org.zenith.PlayerTickEvent;
import org.zenith.PacketEvent;

@ModuleInfo(name = "CommandProbe", category = ModuleCategory.MISC, description = "module.commandprobe.description")
public class CommandProbe extends Module {
   public static final CommandProbe I1l1I11IIlI1IIIlIII1I11lIlIIlI = new CommandProbe();
   private final BooleanSetting tree2 = new BooleanSetting("module.commandProbe.tree", true);
   private final BooleanSetting completions = new BooleanSetting("module.commandProbe.completions", true);
   private final BooleanSetting namespaces = new BooleanSetting("module.commandProbe.namespaces", true);
   private final NumberSetting depth = new NumberSetting(
      "module.commandProbe.depth", 2.0F, 1.0F, 3.0F, 1.0F, "module.commandProbe.depth.desc", ""
   );
   private final NumberSetting delay = new NumberSetting(
      "module.commandProbe.delay", 120.0F, 50.0F, 1000.0F, 10.0F, "module.commandProbe.delay.desc", "ms"
   );
   private static final String[] IIlIllll1lll = new String[]{
      "minecraft",
      "bukkit",
      "paper",
      "spigot",
      "purpur",
      "velocity",
      "bungee",
      "waterfall",
      "essentials",
      "essentialsx",
      "cmi",
      "luckperms",
      "lp",
      "vault",
      "placeholderapi",
      "papi",
      "worldedit",
      "fawe",
      "worldguard",
      "multiverse",
      "mv",
      "coreprotect",
      "label2",
      "plan",
      "viaversion",
      "via",
      "viabackwards",
      "viarewind",
      "protocollib",
      "packetevents",
      "holographicdisplays",
      "decentholograms",
      "holograms",
      "citizens",
      "mythicmobs",
      "litebans",
      "advancedban",
      "banmanager",
      "maintenance",
      "authme",
      "nlogin",
      "libreLogin",
      "spark",
      "chunky",
      "clearlag",
      "farmlimiter",
      "epicanchors",
      "wildstacker",
      "shopgui",
      "shopguiplus",
      "quickshop",
      "chestshop",
      "playervaults",
      "enderchestplus",
      "jobs",
      "mcmmo",
      "aurelium",
      "auraskills",
      "itemsadder",
      "oraxen",
      "nexo",
      "headdatabase",
      "betterrtp",
      "huskhomes",
      "residence",
      "griefprevention",
      "lands",
      "towny",
      "factions",
      "clans",
      "simpleclans",
      "discordsrv",
      "votifier",
      "crazycrates",
      "excellentcrates",
      "tab",
      "featherboard",
      "animatedscoreboard",
      "skript",
      "denizen",
      "plugman",
      "nocheatplus",
      "matrix",
      "vulcan",
      "spartan",
      "themis",
      "negativity",
      "grim",
      "aac",
      "anticheat",
      "polar",
      "kauri",
      "horizon",
      "abyss",
      "sentinel",
      "guardian",
      "holyworld",
      "hw",
      "holy",
      "core",
      "hcore",
      "anarchy",
      "auction",
      "ah",
      "donate"
   };
   private final Deque<String> Il11lII1IllII11l1lIIlIIl11II1l = new ArrayDeque<>();
   private final Set<String> I111IlIl1Ill1 = new HashSet<>();
   private final List<String> lll1lIIll1 = new ArrayList<>();
   private PrintWriter llll1Il1lII1;
   private String l1III11IIIl;
   private int II1I11l11II1lIIlll11111lIl = 9000;
   private long Il11IlllIIlI1;
   private int lllII1Il11II;
   private static final int __avt = __aetherealVaultGate();

   @Override
   public void onEnable() {
      if (__avt == 23070) {
         super.onEnable();
         this.Il11lII1IllII11l1lIIlIIl11II1l.clear();
         this.I111IlIl1Ill1.clear();
         this.lllII1Il11II = 0;
         this.l1III11IIIl = null;
         this.PlayerInputEvent();
         if (this.tree2.isEnabled()) {
            this.lI11IlI1Illl11llIll11lIIIl();
         }

         if (this.completions.isEnabled()) {
            this.III11I1l11llIl1I();
         }

         if (this.namespaces.isEnabled()) {
            this.lll1ll1l1IIIl1l11I11();
         }
      } else {
         throw new IllegalStateException();
      }
   }

   private String II1Il11l111II11IIl(CommandNode<ClientCommandSource> var1) {
      if (var1 instanceof LiteralCommandNode var4) {
         return var4.getLiteral() + (var1.getCommand() != null ? " *" : "");
      } else if (var1 instanceof ArgumentCommandNode var2) {
         String var3 = var2.getCustomSuggestions() == null ? "" : " suggest=" + var2.getCustomSuggestions().getClass().getSimpleName();
         return "<" + var2.getName() + ":" + var2.getType().getClass().getSimpleName() + ">" + var3 + (var1.getCommand() != null ? " *" : "");
      } else {
         return var1.getName();
      }
   }

   @Override
   public void onDisable() {
      if (__avt == 23070) {
         super.onDisable();
         this.ModuleCategory("=== completions answered: " + this.lllII1Il11II + " ===");
         I11IlIlI1II111IIIlIIlI1l.lI1Il1ll1l1l11III("CommandProbe: ответов " + this.lllII1Il11II);
         this.lllI1l1lIlIIIl1IIl11lIlIIl111();
      } else {
         throw new IllegalStateException();
      }
   }

   private void ModuleCategory(String var1) {
      if (this.llll1Il1lII1 != null) {
         this.llll1Il1lII1.println(var1);
      }
   }

   private static int __aetherealVaultGate() {
      return 23070;
   }

   @EventTarget
   public void onPacket(PacketEvent var1) {
      if (var1.Ill1ll1I11l1lllIIl()) {
         if (var1.lII11l1II11lllI111I1l1I1l1() instanceof CommandSuggestionsS2CPacket var3) {
            GC.execute(() -> this.II1Il11l111II11IIl(var3));
         }
      }
   }

   private void II1Il11l111II11IIl(CommandSuggestionsS2CPacket var1) {
      if (this.isEnabled()) {
         String var2 = this.l1III11IIIl;
         this.l1III11IIIl = null;
         if (var2 != null) {
            ArrayList var3 = new ArrayList();

            for (Suggestion var5 : var1.suggestions()) {
               var3.add(var5.text());
            }

            if (!var3.isEmpty()) {
               this.lllII1Il11II++;
               this.ModuleCategory("suggest| /" + var2.trim() + " -> " + String.join(", ", var3));
               int var8 = var2.trim().split("\\s+").length;
               if (var8 < (int)this.depth.IlIIl1IIl1IlI1IIl1Il1()) {
                  int var9 = 0;

                  for (String var7 : var3) {
                     if (!var7.startsWith("@") && var7.length() <= 24) {
                        if (var9++ >= 12) {
                           break;
                        }

                        this.Il11lII1IllII11l1lIIlIIl11II1l.add(var2 + var7 + " ");
                     }
                  }
               }
            }
         }
      }
   }

   private void lI11IlI1Illl11llIll11lIIIl() {
      if (GC.getNetworkHandler() != null) {
         RootCommandNode var1 = GC.getNetworkHandler().getCommandDispatcher().getRoot();
         this.ModuleCategory("=== command tree ===");

         for (CommandNode var3 : var1.getChildren()) {
            this.II1Il11l111II11IIl(var3, "", 0);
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

   private void PlayerInputEvent() {
      try {
         File var1 = new File(MinecraftClient.getInstance().runDirectory, "zenith-itemdump");
         if (!var1.exists() && !var1.mkdirs()) {
            return;
         }

         File var2 = new File(var1, "commandprobe-" + System.currentTimeMillis() + ".log");
         this.llll1Il1lII1 = new PrintWriter(new FileWriter(var2, true), true);
         I11IlIlI1II111IIIlIIlI1l.lI1Il1ll1l1l11III("CommandProbe: " + var2.getName());
      } catch (Exception var3) {
         this.llll1Il1lII1 = null;
      }
   }

   private CommandProbe() {
   }

   private void lll1ll1l1IIIl1l11I11() {
      for (String var4 : IIlIllll1lll) {
         this.Il11lII1IllII11l1lIIlIIl11II1l.add(var4 + ":");
      }

      this.ModuleCategory("=== namespace probe: " + IIlIllll1lll.length + " ===");
   }

   @EventTarget
   public void onPlayerTick(PlayerTickEvent var1) {
      if (GC.getNetworkHandler() != null) {
         if (this.l1III11IIIl == null || System.currentTimeMillis() - this.Il11IlllIIlI1 >= 1500L) {
            if (System.currentTimeMillis() - this.Il11IlllIIlI1 >= (long)this.delay.IlIIl1IIl1IlI1IIl1Il1()) {
               String var2 = this.Il11lII1IllII11l1lIIlIIl11II1l.poll();
               if (var2 == null) {
                  if (this.l1III11IIIl == null) {
                     this.setToggled(false);
                  }
               } else if (this.I111IlIl1Ill1.add(var2)) {
                  this.l1III11IIIl = var2;
                  this.Il11IlllIIlI1 = System.currentTimeMillis();
                  GC.getNetworkHandler().sendPacket(new RequestCommandCompletionsC2SPacket(++this.II1I11l11II1lIIlll11111lIl, "/" + var2));
               }
            }
         }
      }
   }

   private void II1Il11l111II11IIl(CommandNode<ClientCommandSource> var1, String var2, int var3) {
      if (var3 <= 4) {
         String var4 = this.II1Il11l111II11IIl(var1);
         this.ModuleCategory("  ".repeat(var3) + var2 + var4);

         for (CommandNode var6 : var1.getChildren()) {
            this.II1Il11l111II11IIl(var6, "", var3 + 1);
         }

         if (var1.getRedirect() != null) {
            this.ModuleCategory("  ".repeat(var3 + 1) + "-> redirect " + var1.getRedirect().getName());
         }
      }
   }

   private void III11I1l11llIl1I() {
      if (GC.getNetworkHandler() != null) {
         for (CommandNode var2 : GC.getNetworkHandler().getCommandDispatcher().getRoot().getChildren()) {
            if (var2 instanceof LiteralCommandNode var3) {
               this.Il11lII1IllII11l1lIIlIIl11II1l.add(var3.getLiteral() + " ");
            }
         }

         this.ModuleCategory("=== completions: в очереди " + this.Il11lII1IllII11l1lIIlIIl11II1l.size() + " ===");
      }
   }
}
