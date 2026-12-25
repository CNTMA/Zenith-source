package org.zenith;

import com.google.gson.Gson;
import com.google.gson.GsonBuilder;
import com.google.gson.JsonArray;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.mojang.serialization.JsonOps;
import texture2.unimi.dsi.fastutil.objects.Object2IntMap.Entry;
import java.io.BufferedWriter;
import java.io.File;
import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.HashSet;
import java.util.List;
import java.util.Locale;
import java.util.Set;
import java.util.function.LongSupplier;
import java.util.function.Supplier;
import java.util.function.ToLongFunction;
import net.minecraft.client.gui.hud.PlayerListHud;
import net.minecraft.client.gui.screen.ingame.HandledScreen;
import net.minecraft.client.network.ServerInfo;
import net.minecraft.component.DataComponentTypes;
import net.minecraft.component.type.ItemEnchantmentsComponent;
import net.minecraft.component.type.LoreComponent;
import net.minecraft.component.type.NbtComponent;
import net.minecraft.entity.player.PlayerInventory;
import net.minecraft.item.ItemStack;
import net.minecraft.network.packet.Packet;
import net.minecraft.network.packet.c2s.play.ChatCommandSignedC2SPacket;
import net.minecraft.network.packet.c2s.play.ChatMessageC2SPacket;
import net.minecraft.network.packet.c2s.play.ClickSlotC2SPacket;
import net.minecraft.network.packet.c2s.play.CloseHandledScreenC2SPacket;
import net.minecraft.network.packet.c2s.play.CommandExecutionC2SPacket;
import net.minecraft.network.packet.s2c.play.CloseScreenS2CPacket;
import net.minecraft.network.packet.s2c.play.GameMessageS2CPacket;
import net.minecraft.network.packet.s2c.play.InventoryS2CPacket;
import net.minecraft.network.packet.s2c.play.OpenScreenS2CPacket;
import net.minecraft.network.packet.s2c.play.ScreenHandlerSlotUpdateS2CPacket;
import net.minecraft.registry.Registries;
import net.minecraft.registry.entry.RegistryEntry;
import net.minecraft.scoreboard.Scoreboard;
import net.minecraft.scoreboard.ScoreboardDisplaySlot;
import net.minecraft.scoreboard.ScoreboardEntry;
import net.minecraft.scoreboard.ScoreboardObjective;
import net.minecraft.scoreboard.Team;
import net.minecraft.screen.ScreenHandler;
import net.minecraft.screen.ScreenHandlerType;
import net.minecraft.text.Text;
import net.minecraft.util.Identifier;

public final class IlIIlI1llIII1I1Il1IIlIl1lIl1lI implements Globals {
   private static final int Il1l1lIIIl1I1IlllII11llll1 = 36;
   private static final int IlI1lIII1lIIIl1I1II1 = 5;
   private static final int I1IIIlI1IIlll1III = 40;
   private static final DateTimeFormatter lllI11l1IlI = DateTimeFormatter.ofPattern("yyyyMMdd-HHmmss");
   private static final DateTimeFormatter l1l1IlIlI11 = DateTimeFormatter.ofPattern("HH:mm:ss.SSS");
   private static final Gson l1l1IIIll111IIIIII1 = new GsonBuilder().disableHtmlEscaping().create();
   private final String l1III11l1l;
   private final boolean l1I11I1111IIlIIIII1IlI;
   private final Supplier<String> IIlII1IIl111l;
   private final ToLongFunction<ItemStack> IlI1I1I1lII1I;
   private final ToLongFunction<ItemStack> IIllI1Il1Il1lIIIIlIIIII11lllI1;
   private final LongSupplier II1IIlll11lIIIlll11I;
   private final Supplier<String> l1l1l1l111I1I;
   private final Set<String> ll111Il1I1IIII1l11IlI1 = new HashSet<>();
   private final List<ItemStack> lIIl1IlIIII1IIll111I1llllIl1 = new ArrayList<>();
   private BufferedWriter lIIII1I1ll11lllII11ll1l11l;
   private File file;
   private int I1Il1Il11lll11;
   private int lIllIl1IlllI11lllIIIl1IllI1ll;
   private int I1l1IlI11lllIlI1 = -1;
   private int lIl1I11I1Il1II11Il1Ill;
   private boolean I11lllIl111Il;
   private int ll1I1llIlI1I11l1I1I111ll11ll1;
   private String l1IllI11lI = "";
   private volatile long lastClickAt;
   private long II1Ill1Il1I1IIl1lllll1I = Long.MIN_VALUE;
   private static final int __avt = __aetherealVaultGate();

   public synchronized void stop() {
      if (this.lIIII1I1ll11lllII11ll1l11l != null) {
         this.I1lIl1llIIllI1llI1l("inventoryEnd");
         JsonObject var1 = this.Il1111IIl1I1lll1I11IlI("stop");
         var1.addProperty("events", this.I1Il1Il11lll11 + 1);
         var1.addProperty("snapshots", this.lIllIl1IlllI11lllIIIl1IllI1ll);
         this.lIIl1llIlI1I11Il1I1Illll(var1);

         try {
            this.lIIII1I1ll11lllII11ll1l11l.close();
         } catch (IOException var3) {
         }

         this.lIIII1I1ll11lllII11ll1l11l = null;
      }
   }

   private void II1Il11l111II11IIl(ClickSlotC2SPacket var1) {
      this.lastClickAt = System.currentTimeMillis();
      JsonObject var2 = this.Il1111IIl1I1lll1I11IlI("click");
      var2.addProperty("syncId", var1.syncId());
      var2.addProperty("slot", var1.slot());
      var2.addProperty("button", var1.button());
      var2.addProperty("action", var1.actionType().name());
      short var3 = var1.slot();
      if (var1.syncId() == this.I1l1IlI11lllIlI1
         && var3 >= 0
         && var3 < this.lIIl1IlIIII1IIll111I1llllIl1.size()
         && !this.lIIl1IlIIII1IIll111I1llllIl1.get(var3).isEmpty()) {
         var2.add("item", this.II1Il11l111II11IIl(var3, this.lIIl1IlIIII1IIll111I1llllIl1.get(var3), true));
      } else if (GC.player != null && var3 >= 0 && var3 < GC.player.currentScreenHandler.slots.size()) {
         ItemStack var4 = GC.player.currentScreenHandler.getSlot(var3).getStack();
         if (!var4.isEmpty()) {
            var2.add("item", this.II1Il11l111II11IIl(var3, var4, false));
         }
      }

      this.lIIl1llIlI1I11Il1I1Illll(var2);
   }

   private void I1lIl1llIIllI1llI1l(String var1) {
      if (GC.player != null) {
         JsonObject var2 = this.Il1111IIl1I1lll1I11IlI(var1);
         JsonArray var3 = new JsonArray();
         PlayerInventory var4 = GC.player.getInventory();

         for (int var5 = 0; var5 < var4.size(); var5++) {
            ItemStack var6 = var4.getStack(var5);
            if (!var6.isEmpty()) {
               var3.add(this.II1Il11l111II11IIl(var5, var6, false));
            }
         }

         var2.add("items", var3);
         this.lIIl1llIlI1I11Il1I1Illll(var2);
      }
   }

   private void IlIIl1l1Ill1(String var1) {
      JsonObject var2 = this.Il1111IIl1I1lll1I11IlI("command");
      var2.addProperty("text", "/" + var1);
      this.lIIl1llIlI1I11Il1I1Illll(var2);
   }

   private void I1lIl1II11ll111l1lI1Il(JsonObject var1) {
      if (this.lastClickAt != 0L) {
         var1.addProperty("sinceClickMs", System.currentTimeMillis() - this.lastClickAt);
      }
   }

   private JsonArray IlII1111lllIlllIlllII(ItemStack var1) {
      JsonArray var2 = new JsonArray();
      II1Il11l111II11IIl(var2, var1, "Funtime 1.21", "funtime");
      II1Il11l111II11IIl(var2, var1, "HolyWorld", "holyworld");
      return var2;
   }

   private void l11II1IIl1IIlIll1IIl(Packet<?> var1) {
      if (var1 instanceof GameMessageS2CPacket var2) {
         JsonObject var7 = this.Il1111IIl1I1lll1I11IlI(var2.overlay() ? "actionbar" : "chat");
         var7.addProperty("text", var2.content().getString());
         this.lIIl1llIlI1I11Il1I1Illll(var7);
      } else if (var1 instanceof OpenScreenS2CPacket var3) {
         JsonObject var8 = this.Il1111IIl1I1lll1I11IlI("open");
         var8.addProperty("syncId", var3.getSyncId());
         var8.addProperty("title", var3.getName().getString());
         var8.addProperty("screenType", II1Il11l111II11IIl(var3.getScreenHandlerType()));
         this.lIIl1llIlI1I11Il1I1Illll(var8);
      } else if (var1 instanceof CloseScreenS2CPacket var4) {
         JsonObject var9 = this.Il1111IIl1I1lll1I11IlI("serverClose");
         var9.addProperty("syncId", var4.getSyncId());
         this.I1lIl1II11ll111l1lI1Il(var9);
         this.lIIl1llIlI1I11Il1I1Illll(var9);
      } else if (this.l1I11I1111IIlIIIII1IlI && var1 instanceof InventoryS2CPacket var5) {
         this.l1I1IlllIlI(var5);
      } else if (this.l1I11I1111IIlIIIII1IlI && var1 instanceof ScreenHandlerSlotUpdateS2CPacket var6) {
         this.l1I1IlllIlI(var6);
      }
   }

   private JsonObject ll1ll1l11IlIlIlIIIl() {
      JsonObject var1 = new JsonObject();
      var1.addProperty("address", this.ll1Ill111I1lI());
      ServerInfo var2 = GC.getCurrentServerEntry();
      var1.addProperty("name", var2 == null ? "" : var2.name);
      var1.addProperty("brand", GC.getNetworkHandler() != null && GC.getNetworkHandler().getBrand() != null ? GC.getNetworkHandler().getBrand() : "");
      return var1;
   }

   public void tick() {
      if (this.lIIII1I1ll11lllII11ll1l11l != null && GC.player != null && GC.world != null) {
         if (++this.ll1I1llIlI1I11l1I1I111ll11ll1 >= 40) {
            this.ll1I1llIlI1I11l1I1I111ll11ll1 = 0;
            this.CosmeticsConfig(false);
         }

         if (this.l1I11I1111IIlIIIII1IlI) {
            this.l11I1I1ll1Illll1I1l1111l1II();
         }

         this.lI1I1l1IlIlIIIIlIIllIIII();
      }
   }

   private static void II1Il11l111II11IIl(JsonArray var0, ItemStack var1, String var2, String var3) {
      for (ItemFilter var5 : I11I11lIIIl11l.I11l1l11ll1I1lIll1I1l11Il(var2)) {
         if (var5.getClass() != ItemFilter.class && var5.IllI1l1l1(var1)) {
            String var6 = var3 + ":" + var5.l1llIlll1IIIIll11l1l11lII() + " (" + var5.getClass().getSimpleName() + ")";
            boolean var7 = false;

            for (JsonElement var9 : var0) {
               if (var9.getAsString().equals(var6)) {
                  var7 = true;
                  break;
               }
            }

            if (!var7) {
               var0.add(var6);
            }
         }
      }
   }

   private static int __aetherealVaultGate() {
      return 23070;
   }

   public int II1ll1II1l11lI() {
      return this.lIllIl1IlllI11lllIIIl1IllI1ll;
   }

   private String lII11l11I1lIl11II11II1Il1lll(ItemStack var1) {
      if (GC.world == null) {
         return null;
      }

      JsonElement var2;
      try {
         var2 = (JsonElement)ItemStack.CODEC.encodeStart(GC.world.getRegistryManager().getOps(JsonOps.INSTANCE), var1).result().orElse(null);
      } catch (Exception var6) {
         return null;
      }

      if (var2 == null) {
         return null;
      }

      String var3 = l1l1IIIll111IIIIII1.toJson(var2);
      String var4 = Integer.toHexString(var3.hashCode()) + Integer.toHexString(var3.length());
      if (this.ll111Il1I1IIII1l11IlI1.add(var4)) {
         JsonObject var5 = this.Il1111IIl1I1lll1I11IlI("item");
         var5.addProperty("key", var4);
         var5.add("stack", var2);
         this.lIIl1llIlI1I11Il1I1Illll(var5);
      }

      return var4;
   }

   private void CosmeticsConfig(boolean var1) {
      if (GC.world != null) {
         JsonObject var2 = new JsonObject();
         var2.add("server", this.ll1ll1l11IlIlIlIIIl());
         var2.addProperty("dimension", GC.world.getRegistryKey().getValue().toString());
         Scoreboard var3 = GC.world.getScoreboard();
         ScoreboardObjective var4 = var3.getObjectiveForSlot(ScoreboardDisplaySlot.SIDEBAR);
         if (var4 != null) {
            var2.addProperty("scoreboardTitle", var4.getDisplayName().getString());
            ArrayList var5 = new ArrayList(var3.getScoreboardEntries(var4));
            var5.removeIf(ScoreboardEntry::hidden);
            var5.sort(Comparator.comparingInt(ScoreboardEntry::value).reversed().thenComparing(ScoreboardEntry::owner, String.CASE_INSENSITIVE_ORDER));
            JsonArray var6 = new JsonArray();

            for (ScoreboardEntry var8 : var5.subList(0, Math.min(15, var5.size()))) {
               Team var9 = var3.getScoreHolderTeam(var8.owner());
               Object var10 = var8.display() != null ? var8.display() : Team.decorateName(var9, Text.literal(var8.owner()));
               var6.add(var10.getString());
            }

            var2.add("scoreboard", var6);
         }

         PlayerListHud var11 = GC.inGameHud.getPlayerListHud();
         var2.addProperty("tabHeader", var11.header == null ? "" : var11.header.getString());
         var2.addProperty("tabFooter", var11.footer == null ? "" : var11.footer.getString());
         String var12 = l1l1IIIll111IIIIII1.toJson(var2).replaceAll("\\range{1,2}:\\range{2}(:\\range{2})?", "");
         if (var1 || !var12.equals(this.l1IllI11lI)) {
            this.l1IllI11lI = var12;
            JsonObject var13 = this.Il1111IIl1I1lll1I11IlI("world");
            var2.entrySet().forEach(var1x -> var13.add((String)var1x.getKey(), (JsonElement)var1x.getValue()));
            this.lIIl1llIlI1I11Il1I1Illll(var13);
         }
      }
   }

   private void lI1I1l1IlIlIIIIlIIllIIII() {
      ScreenHandler var1 = GC.player.currentScreenHandler;
      if (GC.currentScreen instanceof HandledScreen && var1 != GC.player.playerScreenHandler) {
         int var2 = Math.max(0, var1.slots.size() - 36);
         boolean var3 = var1.syncId != this.I1l1IlI11lllIlI1 || this.lIIl1IlIIII1IIll111I1llllIl1.size() != var2;
         if (!var3) {
            for (int var4 = 0; var4 < var2; var4++) {
               if (!ItemStack.areEqual(this.lIIl1IlIIII1IIll111I1llllIl1.get(var4), var1.getSlot(var4).getStack())) {
                  var3 = true;
                  break;
               }
            }
         }

         if (!var3) {
            if (!this.I11lllIl111Il && ++this.lIl1I11I1Il1II11Il1Ill >= 5) {
               this.I11lllIl111Il = true;
               this.I1I1lI111lII1(var1);
            }
         } else {
            this.I1l1IlI11lllIlI1 = var1.syncId;
            this.lIIl1IlIIII1IIll111I1llllIl1.clear();

            for (int var5 = 0; var5 < var2; var5++) {
               this.lIIl1IlIIII1IIll111I1llllIl1.add(var1.getSlot(var5).getStack().copy());
            }

            this.lIl1I11I1Il1II11Il1Ill = 0;
            this.I11lllIl111Il = false;
         }
      } else {
         this.I1l1IlI11lllIlI1 = -1;
         this.lIIl1IlIIII1IIll111I1llllIl1.clear();
      }
   }

   private void l1I1IlllIlI(InventoryS2CPacket var1) {
      List var2 = var1.contents();
      int var3 = var1.syncId() == 0 ? var2.size() : Math.max(0, var2.size() - 36);
      int var4 = 0;
      int var5 = 0;
      int var6 = 1;

      for (int var7 = 0; var7 < var3; var7++) {
         ItemStack var8 = (ItemStack)var2.get(var7);
         if (!var8.isEmpty()) {
            var4++;
            if (var7 < 45 && this.IlI1I1I1lII1I.applyAsLong(var8) != Long.MAX_VALUE) {
               var5++;
               NbtComponent var9 = (NbtComponent)var8.get(DataComponentTypes.CUSTOM_DATA);
               var6 = 31 * var6 + (var9 == null ? var8.getName().getString().hashCode() : var9.hashCode());
            }
         }
      }

      JsonObject var10 = this.Il1111IIl1I1lll1I11IlI("inventoryPacket");
      var10.addProperty("syncId", var1.syncId());
      var10.addProperty("revision", var1.revision());
      var10.addProperty("slots", var3);
      var10.addProperty("filled", var4);
      var10.addProperty("lots", var5);
      var10.addProperty("signature", Integer.toHexString(var6));
      if (!var1.cursorStack().isEmpty()) {
         var10.addProperty("cursor", var1.cursorStack().getName().getString());
      }

      this.I1lIl1II11ll111l1lI1Il(var10);
      this.lIIl1llIlI1I11Il1I1Illll(var10);
   }

   private static String I11II1lllIIlllII1I1(String var0) {
      String var1 = var0.toLowerCase(Locale.ROOT).replaceAll("[^a-z0-9._-]", "_");
      return var1.isBlank() ? "unknown" : var1;
   }

   private String ll1Ill111I1lI() {
      ServerInfo var1 = GC.getCurrentServerEntry();
      if (var1 != null) {
         return var1.address;
      } else {
         return GC.isInSingleplayer() ? "singleplayer" : "unknown";
      }
   }

   private static String lIll1Il1lll111l11l1I1llllI(ScreenHandler var0) {
      try {
         return II1Il11l111II11IIl(var0.getType());
      } catch (UnsupportedOperationException var2) {
         return "";
      }
   }

   public IlIIlI1llIII1I1Il1IIlIl1lIl1lI(Supplier<String> var1, ToLongFunction<ItemStack> var2, ToLongFunction<ItemStack> var3) {
      this("autosbor/records", false, var1, var2, var3, () -> -1L, () -> "");
   }

   private JsonObject Il1111IIl1I1lll1I11IlI(String var1) {
      JsonObject var2 = new JsonObject();
      var2.addProperty("t", LocalDateTime.now().format(l1l1IlIlI11));
      var2.addProperty("type", var1);
      return var2;
   }

   private void l11I1I1ll1Illll1I1l1111l1II() {
      long var1 = this.II1IIlll11lIIIlll11I.getAsLong();
      if (var1 != this.II1Ill1Il1I1IIl1lllll1I) {
         this.II1Ill1Il1I1IIl1lllll1I = var1;
         JsonObject var3 = this.Il1111IIl1I1lll1I11IlI("balance");
         var3.addProperty("value", var1);
         var3.addProperty("line", this.l1l1l1l111I1I.get());
         this.I1lIl1II11ll111l1lI1Il(var3);
         this.lIIl1llIlI1I11Il1I1Illll(var3);
      }
   }

   public boolean isActive() {
      if (__avt == 23070) {
         return this.lIIII1I1ll11lllII11ll1l11l != null;
      } else {
         throw new IllegalStateException();
      }
   }

   private void I1I1lI111lII1(ScreenHandler var1) {
      JsonObject var2 = this.Il1111IIl1I1lll1I11IlI("screen");
      var2.addProperty("syncId", var1.syncId);
      var2.addProperty("title", GC.currentScreen.getTitle().getString());
      var2.addProperty("screenType", lIll1Il1lll111l11l1I1llllI(var1));
      var2.addProperty("slots", this.lIIl1IlIIII1IIll111I1llllIl1.size());
      var2.addProperty("funtimeAuction", lIIlIllIIll1.IIIlll111l111(var1));
      var2.addProperty("holyworldAuction", lIIlIllIIll1.l1I1IIl111Il1l1l(var1));
      JsonArray var3 = new JsonArray();

      for (int var4 = 0; var4 < this.lIIl1IlIIII1IIll111I1llllIl1.size(); var4++) {
         ItemStack var5 = this.lIIl1IlIIII1IIll111I1llllIl1.get(var4);
         if (!var5.isEmpty()) {
            var3.add(this.II1Il11l111II11IIl(var4, var5, true));
         }
      }

      var2.add("items", var3);
      this.lIllIl1IlllI11lllIIIl1IllI1ll++;
      this.lIIl1llIlI1I11Il1I1Illll(var2);
   }

   private void l1I1IIl111Il1l1l(Packet<?> var1) {
      if (var1 instanceof ClickSlotC2SPacket var2) {
         this.II1Il11l111II11IIl(var2);
      } else if (var1 instanceof CommandExecutionC2SPacket var3) {
         this.IlIIl1l1Ill1(var3.command());
      } else if (var1 instanceof ChatCommandSignedC2SPacket var4) {
         this.IlIIl1l1Ill1(var4.command());
      } else if (var1 instanceof ChatMessageC2SPacket var5) {
         JsonObject var7 = this.Il1111IIl1I1lll1I11IlI("say");
         var7.addProperty("text", var5.chatMessage());
         this.lIIl1llIlI1I11Il1I1Illll(var7);
      } else if (var1 instanceof CloseHandledScreenC2SPacket var6) {
         JsonObject var8 = this.Il1111IIl1I1lll1I11IlI("close");
         var8.addProperty("syncId", var6.getSyncId());
         this.lIIl1llIlI1I11Il1I1Illll(var8);
      }
   }

   private void l1I1IlllIlI(ScreenHandlerSlotUpdateS2CPacket var1) {
      JsonObject var2 = this.Il1111IIl1I1lll1I11IlI("slotPacket");
      var2.addProperty("syncId", var1.getSyncId());
      var2.addProperty("revision", var1.getRevision());
      var2.addProperty("slot", var1.getSlot());
      ItemStack var3 = var1.getStack();
      var2.addProperty("id", var3.isEmpty() ? "" : Registries.ITEM.getId(var3.getItem()).toString());
      var2.addProperty("count", var3.getCount());
      if (!var3.isEmpty()) {
         var2.addProperty("name", var3.getName().getString());
         long var4 = this.IlI1I1I1lII1I.applyAsLong(var3);
         if (var4 != Long.MAX_VALUE) {
            var2.addProperty("price", var4);
         }
      }

      this.I1lIl1II11ll111l1lI1Il(var2);
      this.lIIl1llIlI1I11Il1I1Illll(var2);
   }

   public void II1Il11l111II11IIl(Packet<?> var1, boolean var2) {
      if (this.lIIII1I1ll11lllII11ll1l11l != null) {
         if (var2) {
            this.l11II1IIl1IIlIll1IIl(var1);
         } else {
            this.l1I1IIl111Il1l1l(var1);
         }
      }
   }

   public synchronized boolean llI1lIIIlII111I11l1lIIl11() {
      this.stop();
      File var1 = new File(II1Il11l111II11IIl.lIIl11l111lIIl1ll, this.l1III11l1l);
      String var2 = I11II1lllIIlllII1I1(this.ll1Ill111I1lI());
      this.file = new File(var1, var2 + "_" + LocalDateTime.now().format(lllI11l1IlI) + ".jsonl");

      try {
         Files.createDirectories(var1.toPath());
         this.lIIII1I1ll11lllII11ll1l11l = Files.newBufferedWriter(this.file.toPath(), StandardCharsets.UTF_8);
      } catch (IOException var4) {
         this.lIIII1I1ll11lllII11ll1l11l = null;
         return false;
      }

      this.ll111Il1I1IIII1l11IlI1.clear();
      this.lIIl1IlIIII1IIll111I1llllIl1.clear();
      this.I1Il1Il11lll11 = 0;
      this.lIllIl1IlllI11lllIIIl1IllI1ll = 0;
      this.I1l1IlI11lllIlI1 = -1;
      this.lIl1I11I1Il1II11Il1Ill = 0;
      this.I11lllIl111Il = false;
      this.ll1I1llIlI1I11l1I1I111ll11ll1 = 0;
      this.l1IllI11lI = "";
      this.lastClickAt = 0L;
      this.II1Ill1Il1I1IIl1lllll1I = Long.MIN_VALUE;
      JsonObject var3 = this.Il1111IIl1I1lll1I11IlI("start");
      var3.addProperty("mode", this.IIlII1IIl111l.get());
      var3.addProperty("player", GC.player == null ? "" : GC.player.getName().getString());
      var3.add("server", this.ll1ll1l11IlIlIlIIIl());
      this.lIIl1llIlI1I11Il1I1Illll(var3);
      this.CosmeticsConfig(true);
      this.I1lIl1llIIllI1llI1l("inventoryStart");
      return true;
   }

   public File getFile() {
      if (__avt == 23070) {
         return this.file;
      } else {
         throw new IllegalStateException();
      }
   }

   private JsonObject II1Il11l111II11IIl(int var1, ItemStack var2, boolean var3) {
      JsonObject var4 = new JsonObject();
      var4.addProperty("slot", var1);
      var4.addProperty("id", Registries.ITEM.getId(var2.getItem()).toString());
      var4.addProperty("count", var2.getCount());
      int var5 = lIIlIllIIll1.II1IIIl1ll111III11II1IlllII1(var2);
      if (var5 != var2.getCount()) {
         var4.addProperty("realCount", var5);
      }

      var4.addProperty("name", var2.getName().getString());
      LoreComponent var6 = (LoreComponent)var2.get(DataComponentTypes.LORE);
      if (var6 != null && !var6.lines().isEmpty()) {
         JsonArray var7 = new JsonArray();
         var6.lines().forEach(var1x -> var7.add(var1x.getString()));
         var4.add("lore", var7);
      }

      if (var2.getMaxDamage() > 0) {
         var4.addProperty("durability", var2.getMaxDamage() - var2.getDamage() + "/" + var2.getMaxDamage());
      }

      if (var2.hasGlint()) {
         var4.addProperty("glint", true);
      }

      ItemEnchantmentsComponent var13 = var2.getEnchantments();
      if (!var13.isEmpty()) {
         JsonObject var8 = new JsonObject();

         for (Entry var10 : var13.getEnchantmentEntries()) {
            var8.addProperty(((RegistryEntry)var10.getKey()).getIdAsString(), var10.getIntValue());
         }

         var4.add("enchantments", var8);
      }

      NbtComponent var14 = (NbtComponent)var2.get(DataComponentTypes.CUSTOM_DATA);
      if (var14 != null && !var14.isEmpty()) {
         var4.addProperty("customData", var14.copyNbt().toString());
      }

      if (var3) {
         long var15 = this.IlI1I1I1lII1I.applyAsLong(var2);
         if (var15 != Long.MAX_VALUE) {
            var4.addProperty("price", var15);
         }

         long var11 = this.IIllI1Il1Il1lIIIIlIIIII11lllI1.applyAsLong(var2);
         if (var11 != Long.MAX_VALUE) {
            var4.addProperty("unitPrice", var11);
         }

         if (lIIlIllIIll1.BcTestNervRotationConfig(var2)) {
            var4.addProperty("inactive", true);
         }
      }

      var4.add("catalog", this.IlII1111lllIlllIlllII(var2));
      String var16 = this.lII11l11I1lIl11II11II1Il1lll(var2);
      if (var16 != null) {
         var4.addProperty("key", var16);
      }

      return var4;
   }

   private synchronized void lIIl1llIlI1I11Il1I1Illll(JsonObject var1) {
      if (this.lIIII1I1ll11lllII11ll1l11l != null) {
         try {
            this.lIIII1I1ll11lllII11ll1l11l.write(l1l1IIIll111IIIIII1.toJson(var1));
            this.lIIII1I1ll11lllII11ll1l11l.newLine();
            this.lIIII1I1ll11lllII11ll1l11l.flush();
            this.I1Il1Il11lll11++;
         } catch (IOException var3) {
         }
      }
   }

   private static String II1Il11l111II11IIl(ScreenHandlerType<?> var0) {
      Identifier var1 = Registries.SCREEN_HANDLER.getId(var0);
      return var1 == null ? "" : var1.toString();
   }

   public IlIIlI1llIII1I1Il1IIlIl1lIl1lI(
      String var1,
      boolean var2,
      Supplier<String> var3,
      ToLongFunction<ItemStack> var4,
      ToLongFunction<ItemStack> var5,
      LongSupplier var6,
      Supplier<String> var7
   ) {
      this.l1III11l1l = var1;
      this.l1I11I1111IIlIIIII1IlI = var2;
      this.IIlII1IIl111l = var3;
      this.IlI1I1I1lII1I = var4;
      this.IIllI1Il1Il1lIIIIlIIIII11lllI1 = var5;
      this.II1IIlll11lIIIlll11I = var6;
      this.l1l1l1l111I1I = var7;
   }

   private static String llI1lIIIlII111I11l1lIIl11(ItemStack var0) {
      return null;
   }
}
