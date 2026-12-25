package org.zenith;

import com.google.gson.JsonArray;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import java.io.IOException;
import java.lang.runtime.ObjectMethods;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import net.fabricmc.fabric.api.client.event.lifecycle.v1.ClientTickEvents;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.option.Perspective;
import net.minecraft.client.util.ScreenshotRecorder;
import net.minecraft.item.ItemStack;
import net.minecraft.util.Hand;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.zenith.client.modules.impl.render.Menu;
import org.zenith.client.screens.media.NowPlayingScreen;
import org.zenith.client.screens.nlgui.NLMenuScreen;

public final class WardrobeShotsManager {
   private static final Logger lIIlIIlII11llI = LoggerFactory.getLogger("Zenith/WardrobeShots");
   private final Path ll1lII1I11IIll1l1llI;
   private final Path IlIll1llllllIIIlllllIIlIl1;
   private final List<WardrobeShotsManager.II1Il11l111II11IIl> l1lI1l1I1I11I = new ArrayList<>();
   private final List<String> lII1lI11lIl11IIllI = new ArrayList<>();
   private final List<String> l111I1IlI111lllI111IlIl1l1IIl1 = new ArrayList<>();
   private boolean IlI1I11I11I11IlIIl11l;
   private int II11l1II1II;
   private int index = -1;
   private int l11lI1Ill1Il1Il1II1;
   private boolean IIl1lIl1IIIl1lI;
   private static final int __avt = __aetherealVaultGate();

   private void IllI1l1l1(MinecraftClient var1) {
      if (var1.player != null && var1.world != null) {
         var1.options.pauseOnLostFocus = false;
         boolean var2 = this.index >= 0
            && this.index < this.l1lI1l1I1I11I.size()
            && (this.l1lI1l1I1I11I.get(this.index).Illll1Ill1l1I1I1Ill1I() >= 0 || this.l1lI1l1I1I11I.get(this.index).l11IllII1IIlI() != null);
         if (var1.currentScreen != null && !var2) {
            var1.setScreen(null);
         }

         if (this.II11l1II1II >= 80) {
            if (this.index < this.l1lI1l1I1I11I.size()) {
               if (this.index < 0) {
                  this.index = 0;
                  this.l11lI1Ill1Il1Il1II1 = 0;
                  this.IIl1lIl1IIIl1lI = false;
                  this.II1Il11l111II11IIl(var1, this.l1lI1l1I1I11I.get(0));
               }

               WardrobeShotsManager.II1Il11l111II11IIl var8 = this.l1lI1l1I1I11I.get(this.index);
               this.l1I1IlllIlI(var1, var8);
               this.l11lI1Ill1Il1Il1II1++;
               if (this.l11lI1Ill1Il1Il1II1 % 20 == 0) {
                  lIIlIIlII11llI.info("Автоснимки гардероба: {} fps {}", var8.name(), var1.getCurrentFps());
               }

               if (this.l11lI1Ill1Il1Il1II1 == var8.IlIII1I1IlIlIIl11lIlI() && !this.IIl1lIl1IIIl1lI) {
                  this.IIl1lIl1IIIl1lI = true;
                  this.l1I1IlllIlI(var1, var8.name());
               }

               if (this.l11lI1Ill1Il1Il1II1 >= var8.IlIII1I1IlIlIIl11lIlI() + 5) {
                  this.index++;
                  if (this.index >= this.l1lI1l1I1I11I.size()) {
                     var1.options.hudHidden = false;
                     lIIlIIlII11llI.info("Автоснимки гардероба готовы: {}", this.IlIll1llllllIIIlllllIIlIl1);
                     if (this.IlI1I11I11I11IlIIl11l) {
                        var1.scheduleStop();
                     }

                     return;
                  }

                  this.l11lI1Ill1Il1Il1II1 = 0;
                  this.IIl1lIl1IIIl1lI = false;
                  this.II1Il11l111II11IIl(var1, this.l1lI1l1I1I11I.get(this.index));
               }
            }
         } else {
            this.II11l1II1II++;
            if (this.II11l1II1II == 30) {
               for (String var4 : this.l111I1IlI111lllI111IlIl1l1IIl1) {
                  boolean var5 = var4.startsWith("-");
                  Module var6 = org.zenith.II1Il11l111II11IIl.l1I1IlllIlI()
                     .l1IIl11lI()
                     .l1lI1IIlI1lI1l11I11IlII111(var5 ? var4.substring(1) : var4);
                  if (var6 != null && var6.isEnabled() == var5) {
                     var6.toggle();
                  }
               }
            }

            if (this.II11l1II1II == 20 || this.II11l1II1II == 40) {
               for (String var9 : this.lII1lI11lIl11IIllI) {
                  var1.player.networkHandler.sendChatCommand(var9);
               }
            }
         }
      } else {
         this.II11l1II1II = 0;
      }
   }

   private void l1I1IlllIlI(MinecraftClient var1, WardrobeShotsManager.II1Il11l111II11IIl var2) {
      var1.player.setYaw(var2.Il1II1lIlll11II1111II1());
      var1.player.setPitch(var2.I1l11l1lI1l1I());
      var1.player.setHeadYaw(var2.Il1II1lIlll11II1111II1());
      var1.player.setBodyYaw(var2.Il1II1lIlll11II1111II1());
      var1.player.lastYaw = var2.Il1II1lIlll11II1111II1();
      var1.player.lastPitch = var2.I1l11l1lI1l1I();
      var1.player.lastBodyYaw = var2.Il1II1lIlll11II1111II1();
      var1.player.lastHeadYaw = var2.Il1II1lIlll11II1111II1();
      var1.player.setSneaking(var2.II1llI1l1Illl1l1I());
   }

   private void l1I1IlllIlI(MinecraftClient var1, String var2) {
      ScreenshotRecorder.takeScreenshot(var1.getFramebuffer(), var2x -> {
         try {
            Files.createDirectories(this.IlIll1llllllIIIlllllIIlIl1);
            var2x.writeTo(this.IlIll1llllllIIIlllllIIlIl1.resolve(var2 + ".png"));
         } catch (IOException var7) {
            lIIlIIlII11llI.error("Снимок {} не сохранён", var2, var7);
         } finally {
            var2x.close();
         }
      });
   }

   private void load() {
      if (__avt == 23070) {
         JsonObject var1 = lllllll1II111IlII1.l1IIl11lI(this.ll1lII1I11IIll1l1llI);
         if (var1 != null) {
            this.IlI1I11I11I11IlIIl11l = var1.has("quit") && var1.get("quit").getAsBoolean();
            if (var1.has("setup")) {
               for (JsonElement var3 : var1.getAsJsonArray("setup")) {
                  this.lII1lI11lIl11IIllI.add(var3.getAsString());
               }
            }

            if (var1.has("modules")) {
               for (JsonElement var11 : var1.getAsJsonArray("modules")) {
                  this.l111I1IlI111lllI111IlIl1l1IIl1.add(var11.getAsString());
               }
            }

            for (JsonElement var4 : var1.has("shots") ? var1.getAsJsonArray("shots") : new JsonArray()) {
               JsonObject var5 = var4.getAsJsonObject();
               ArrayList var6 = new ArrayList();
               if (var5.has("equip")) {
                  for (JsonElement var8 : var5.getAsJsonArray("equip")) {
                     var6.add(var8.getAsString());
                  }
               }

               this.l1lI1l1I1I11I
                  .add(
                     new WardrobeShotsManager.II1Il11l111II11IIl(
                        var5.get("name").getAsString(),
                        var6,
                        Perspective.valueOf(var5.has("perspective") ? var5.get("perspective").getAsString().toUpperCase(Locale.ROOT) : "THIRD_PERSON_FRONT"),
                        var5.has("yaw") ? var5.get("yaw").getAsFloat() : 0.0F,
                        var5.has("pitch") ? var5.get("pitch").getAsFloat() : 0.0F,
                        var5.has("hold") ? var5.get("hold").getAsString() : "",
                        var5.has("wait") ? var5.get("wait").getAsInt() : 30,
                        var5.has("sneak") && var5.get("sneak").getAsBoolean(),
                        var5.has("cloud") ? var5.get("cloud").getAsInt() : -1,
                        var5.has("friendsAdd") ? var5.get("friendsAdd").getAsString() : null,
                        var5.has("wardrobeTab") ? var5.get("wardrobeTab").getAsInt() : -1,
                        var5.has("screen") ? var5.get("screen").getAsString() : null
                     )
                  );
            }

            lIIlIIlII11llI.info("Автоснимки гардероба: {} кадров", this.l1lI1l1I1I11I.size());
         }
      } else {
         throw new IllegalStateException();
      }
   }

   public static void lllI1IIllI1II1(Path var0) {
      if (__avt == 23070) {
         if (System.getProperty("DevMode") != null && Boolean.getBoolean("zenith.wardrobe.autoshot")) {
            WardrobeShotsManager var1 = new WardrobeShotsManager(var0);
            if (Files.isRegularFile(var1.ll1lII1I11IIll1l1llI)) {
               var1.load();
               ClientTickEvents.END_CLIENT_TICK.register(var1::IllI1l1l1);
            }
         }
      } else {
         throw new IllegalStateException();
      }
   }

   private void II1Il11l111II11IIl(MinecraftClient var1, WardrobeShotsManager.II1Il11l111II11IIl var2) {
      WardrobeManager var3 = WardrobeManager.l1llI1II111();
      if (var3 != null) {
         var3.IlI1I11I1II111();

         for (String var5 : var2.lll1Illllll1ll()) {
            var3.l1I1IlllIlI(var3.lll11lI1I1I().lI1lIl1I111II1l1II(var5));
         }
      }

      var1.options.hudHidden = var2.l1IIlIl11Il1II() != Perspective.FIRST_PERSON;
      var1.options.setPerspective(var2.l1IIlIl11Il1II());
      ItemStack var7 = ItemStack.EMPTY;
      WardrobeSlot var8 = WardrobeSlot.WardrobeRepository(var2.I1I1111lIlll1III11IlI1l1l());
      if (var8 != null && var8.I11Ill1lI1lllIllllIll1Il11Il()) {
         var7 = var8.lIIII1I1ll11lllII11ll1l11l();
      }

      var1.player.setStackInHand(Hand.MAIN_HAND, var7);
      if (var2.l11IllII1IIlI() != null && var2.l11IllII1IIlI().startsWith("module:")) {
         Module var6 = org.zenith.II1Il11l111II11IIl.l1I1IlllIlI().l1IIl11lI().l1lI1IIlI1lI1l11I11IlII111(var2.l11IllII1IIlI().substring(7));
         if (!Menu.iH.isEnabled()) {
            Menu.iH.toggle();
         }

         if (var6 != null) {
            org.zenith.II1Il11l111II11IIl.l1I1IlllIlI().lIll1Il1lll111l11l1I1llllI().devShowModule(var6);
         }
      }

      if ("music".equals(var2.l11IllII1IIlI())) {
         var1.setScreen(new NowPlayingScreen());
      }

      if (var2.Illll1Ill1l1I1I1Ill1I() >= 0) {
         NLMenuScreen var9 = org.zenith.II1Il11l111II11IIl.l1I1IlllIlI().lIll1Il1lll111l11l1I1llllI();
         if (!Menu.iH.isEnabled()) {
            Menu.iH.toggle();
         }

         if (var2.I1I1II1lIlllIl1lI11llIl1() >= 0) {
            var9.openCosmetics(var2.I1I1II1lIlllIl1lI11llIl1());
         } else if (var2.l1lllIII111l11I1lI() != null) {
            var9.setType(NLMenuScreen.ElementsType.CLOUD);
            var9.getCloudSectionPanel().openFriendsAdd(var2.l1lllIII111l11I1lI());
         } else {
            var9.setType(NLMenuScreen.ElementsType.CLOUD);
            var9.getCloudSectionPanel().open(var2.Illll1Ill1l1I1I1Ill1I());
         }
      }
   }

   private static int __aetherealVaultGate() {
      return 23070;
   }

   private WardrobeShotsManager(Path var1) {
      this.ll1lII1I11IIll1l1llI = var1.resolve("wardrobe").resolve("autoshot.task.json");
      this.IlIll1llllllIIIlllllIIlIl1 = var1.resolve("wardrobe").resolve("shots");
   }

   public static final class II1Il11l111II11IIl {
      private final String lI1IlIII111I1lIlIIl;
      private final List<String> I1II11Il11lIl;
      private final Perspective ll1Il1l111lIlI1llI;
      private final float ll1IlllII1llIll1IlIll1I1IIII;
      private final float l1ll1IIlllI;
      private final String I1I1IIII1IlIl11llIIIII1I11lI1I;
      private final int IlIl1ll1Il11lI11I1Il;
      private final boolean lII1Il1l1I11II1;
      private final int lI1lIl11ll1I11lIl1llIl1l1l11lI;
      private final String III1IIIlIl11l111ll1l;
      private final int IIl11I1IIl11l111ll;
      private final String I1II1lIlll1;
      private static final int __avt = 23070;

      public String l11IllII1IIlI() {
         return this.I1II1lIlll1;
      }

      public float Il1II1lIlll11II1111II1() {
         return this.ll1IlllII1llIll1IlIll1I1IIII;
      }

      public Perspective l1IIlIl11Il1II() {
         return this.ll1Il1l111lIlI1llI;
      }

      public int Illll1Ill1l1I1I1Ill1I() {
         return this.lI1lIl11ll1I11lIl1llIl1l1l11lI;
      }

      public String I1I1111lIlll1III11IlI1l1l() {
         return this.I1I1IIII1IlIl11llIIIII1I11lI1I;
      }

      private II1Il11l111II11IIl(
         String var1,
         List<String> var2,
         Perspective var3,
         float var4,
         float var5,
         String var6,
         int var7,
         boolean var8,
         int var9,
         String var10,
         int var11,
         String var12
      ) {
         this.lI1IlIII111I1lIlIIl = var1;
         this.I1II11Il11lIl = var2;
         this.ll1Il1l111lIlI1llI = var3;
         this.ll1IlllII1llIll1IlIll1I1IIII = var4;
         this.l1ll1IIlllI = var5;
         this.I1I1IIII1IlIl11llIIIII1I11lI1I = var6;
         this.IlIl1ll1Il11lI11I1Il = var7;
         this.lII1Il1l1I11II1 = var8;
         this.lI1lIl11ll1I11lIl1llIl1l1l11lI = var9;
         this.III1IIIlIl11l111ll1l = var10;
         this.IIl11I1IIl11l111ll = var11;
         this.I1II1lIlll1 = var12;
      }

      public String name() {
         return this.lI1IlIII111I1lIlIIl;
      }

      public int IlIII1I1IlIlIIl11lIlI() {
         return this.IlIl1ll1Il11lI11I1Il;
      }

      public int I1I1II1lIlllIl1lI11llIl1() {
         return this.IIl11I1IIl11l111ll;
      }

      @Override
      public final String toString() {
         return "II1Il11l111II11IIl[" + "name=" + this.lI1IlIII111I1lIlIIl + ", " + "equip=" + this.I1II11Il11lIl + ", " + "perspective=" + this.ll1Il1l111lIlI1llI + ", " + "yaw=" + this.ll1IlllII1llIll1IlIll1I1IIII + ", " + "pitch=" + this.l1ll1IIlllI + ", " + "hold=" + this.I1I1IIII1IlIl11llIIIII1I11lI1I + ", " + "delay=" + this.IlIl1ll1Il11lI11I1Il + ", " + "sneak=" + this.lII1Il1l1I11II1 + ", " + "cloud=" + this.lI1lIl11ll1I11lIl1llIl1l1l11lI + ", " + "friendsAdd=" + this.III1IIIlIl11l111ll1l + ", " + "wardrobeTab=" + this.IIl11I1IIl11l111ll + ", " + "screen=" + this.I1II1lIlll1 + "]";
      }

      @Override
      public final int hashCode() {
         return java.util.Objects.hash(this.lI1IlIII111I1lIlIIl, this.I1II11Il11lIl, this.ll1Il1l111lIlI1llI, this.ll1IlllII1llIll1IlIll1I1IIII, this.l1ll1IIlllI, this.I1I1IIII1IlIl11llIIIII1I11lI1I, this.IlIl1ll1Il11lI11I1Il, this.lII1Il1l1I11II1, this.lI1lIl11ll1I11lIl1llIl1l1l11lI, this.III1IIIlIl11l111ll1l, this.IIl11I1IIl11l111ll, this.I1II1lIlll1);
      }

      public String l1lllIII111l11I1lI() {
         return this.III1IIIlIl11l111ll1l;
      }

      private static int __aetherealVaultGate() {
         return 23070;
      }

      public boolean II1llI1l1Illl1l1I() {
         return this.lII1Il1l1I11II1;
      }

      public List<String> lll1Illllll1ll() {
         return this.I1II11Il11lIl;
      }

      public float I1l11l1lI1l1I() {
         return this.l1ll1IIlllI;
      }
   }
}
