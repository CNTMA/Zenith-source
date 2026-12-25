package org.zenith.client.screens.scripts;

import java.nio.file.Path;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Map.Entry;
import java.util.concurrent.CompletableFuture;
import java.util.function.BiConsumer;
import java.util.function.Consumer;
import net.minecraft.client.MinecraftClient;
import net.minecraft.util.Identifier;
import net.minecraft.util.Util;
import org.lwjgl.PointerBuffer;
import org.lwjgl.system.MemoryStack;
import org.lwjgl.util.tinyfd.TinyFileDialogs;
import org.zenith.Color;
import org.zenith.II1Il11l111II11IIl;
import org.zenith.Animation;
import org.zenith.Ill111IlI11l;
import org.zenith.StoreManager;
import org.zenith.lIlI1I111IIlI11I1I1l;
import org.zenith.base.font.Font;
import org.zenith.base.font.Fonts;
import org.zenith.base.font.MsdfRenderer;
import org.zenith.base.scripting.IllI1l1l1;
import org.zenith.base.scripting.lIIl11l111lIIl1ll;
import org.zenith.client.screens.nlgui.HoverInfo;
import org.zenith.client.screens.nlgui.MenuGlyph;
import org.zenith.client.screens.nlgui.panel.ConfigInfoPage;
import org.zenith.client.screens.nlgui.panel.SectionPanel;
import org.zenith.client.screens.nlgui.style.GuiStyle;
import org.zenith.client.screens.nlgui.style.ZenithStyle;
import org.zenith.utility.render.display.base.MojangApi;

public final class ScriptInfoPage {
   private static final int[] PALETTE = new int[]{-7686913, -4809473, -28751, -24725, -11930, -8462175, -10562336, -2039584};
   private static final Color ERROR = new Color(242, 79, 68);
   private final lIIl11l111lIIl1ll host;
   private final BiConsumer<String, Boolean> toast;
   private final Consumer<IllI1l1l1> reopen;
   private IllI1l1l1 script;
   private final FormField name = new FormField(60, false);
   private final FormField author = new FormField(40, false);
   private final FormField link = new FormField(120, false);
   private final FormField tags = new FormField(80, false);
   private final FormField description = new FormField(120, true);
   private final FormField note = new FormField(120, false);
   private final FormField folder = new FormField(48, false);
   private final List<FormField> fields = List.of(this.name, this.author, this.link, this.tags, this.description, this.note, this.folder);
   private int color = -1;
   private int savedColor = -1;
   private final Map<String, MojangApi> buttons = new LinkedHashMap<>();
   private final Map<String, Animation> hover = new HashMap<>();
   private final List<Object[]> swatches = new ArrayList<>();
   private MojangApi avatarRect;
   private MojangApi bounds;
   private final Smooth scroller = new Smooth(16.0F);
   private final Map<String, Long> pressed = new HashMap<>();
   private String armed = "";
   private long armedAt;
   private final Animation appear = new Animation(320L, 0.0F, Ill111IlI11l.l1llIlll1IIIIll11l1l11lII);
   private Runnable onClose = () -> {};
   private int marketPrice;
   private volatile boolean marketBusy;
   private IllI1l1l1 changesScript;
   private int changesLimit;
   private long changesAt;
   private List<String> changes = List.of();
   private static final int __avt = __aetherealVaultGate();

   private static String t(String var0) {
      return II1Il11l111II11IIl.l1I1IlllIlI().lIIl11l111lIIl1ll().translate(var0);
   }

   private static void caption(
      org.zenith.utility.render.display.base.Animation var0, ZenithStyle var1, String var2, float var3, float var4, float var5
   ) {
      Font var6 = Fonts.NEW_MEDIUM.getFont(4.2F);
      var0.drawText(var6, var2, var3, var4, var1.getTextTertiary().lI11lIl11Il11111llll().I1lllIIlIlll(var5));
   }

   public IllI1l1l1 script() {
      if (__avt == 23070) {
         return this.script;
      } else {
         throw new IllegalStateException();
      }
   }

   public boolean isDirty() {
      return this.script != null
         && (
            this.name.changed()
               || this.author.changed()
               || this.link.changed()
               || this.tags.changed()
               || this.description.changed()
               || this.color != this.savedColor
         );
   }

   private static void card(
      org.zenith.utility.render.display.base.Animation var0,
      ZenithStyle var1,
      float var2,
      float var3,
      float var4,
      float var5,
      float var6,
      float var7
   ) {
      org.zenith.utility.render.display.base.II1Il11l111II11IIl var8 = org.zenith.utility.render.display.base.II1Il11l111II11IIl.RenderScreenEvent(
         GuiStyle.ROUND.intValue() * 0.7F
      );
      var0.drawRoundedRect(
         var2,
         var3,
         var4,
         var5,
         var8,
         var1.getFieldSurfaceBackground()
            .lI11lIl11Il11111llll()
            .IllI1l1l1(var1.getDisableActiveBg().lI11lIl11Il11111llll(), 0.35F + var6 * 0.55F)
            .I1lllIIlIlll(var7)
      );
      var0.drawRoundedBorder(
         var2, var3, var4, var5, 0.15F, var8, var1.getFieldBorder().lI11lIl11Il11111llll().I1lllIIlIlll(2.0F + var6 * 2.0F).I1lllIIlIlll(var7)
      );
   }

   private float marketSection(
      org.zenith.utility.render.display.base.Animation var1,
      ZenithStyle var2,
      float var3,
      float var4,
      float var5,
      int var6,
      int var7,
      float var8
   ) {
      float var9 = var4;
      caption(var1, var2, t("gui.market.caption.publish"), var3, var4, var8);
      var4 += 9.0F;
      Font var10 = Fonts.NEW_REGULAR.getFont(4.3F);
      lIlI1I111IIlI11I1I1l.IllI1l1l1 var11 = lIlI1I111IIlI11I1I1l.lIl11I1111lIll1lIll(this.script);
      if (var11 != null && !var11.mine()) {
         StoreManager.lIIl11l111lIIl1ll var22 = StoreManager.l1I1IlllIlI(var11.llIllll1I1I11IIII1II11Il());
         String var23 = t(var22.lI111l1l1I1l1() ? "gui.market.script.sealedForeign" : "gui.market.script.foreign");

         for (String var25 : SectionPanel.wrapText(var23, var10, var5, 3)) {
            var1.drawText(var10, var25, var3, var4, var2.getTextTertiary().lI11lIl11Il11111llll().I1lllIIlIlll(var8));
            var4 += var10.height() + 2.0F;
         }

         return var4 - var9 + 8.0F;
      } else {
         StoreManager.lIIl11l111lIIl1ll var12 = var11 == null
            ? StoreManager.lIIl11l111lIIl1ll.ll1IlI1l1lIlIlI111lII
            : StoreManager.l1I1IlllIlI(var11.llIllll1I1I11IIII1II11Il());
         var4 += ConfigInfoPage.marketStatus(var1, var2, var12, var3, var4, var5, var8);
         if (!var12.pending() && !var12.lII1l1lll1()) {
            int[] var13 = ConfigInfoPage.PRICES;
            float var14 = 3.0F;
            float var15 = (var5 - var14 * (var13.length - 1)) / var13.length;

            for (int var16 = 0; var16 < var13.length; var16++) {
               String var17 = var13[var16] == 0 ? t("gui.market.price.free") : var13[var16] + " ₽";
               this.button(
                  var1, var2, "mprice:" + var16, var17, null, var3 + var16 * (var15 + var14), var4, var15, var6, var7, var8, var16 == this.marketPrice ? 1 : 0
               );
            }

            var4 += 20.0F;
            this.button(
               var1,
               var2,
               "market.submit",
               this.marketBusy ? t("gui.scripts.market.busy") : t("gui.market.publish.review"),
               MenuGlyph.STORAGE,
               var3,
               var4,
               var5,
               var6,
               var7,
               var8,
               1
            );
            var4 += 20.0F;

            for (String var27 : SectionPanel.wrapText(t("gui.market.script.hint"), var10, var5, 3)) {
               var1.drawText(var10, var27, var3, var4, var2.getTextTertiary().lI11lIl11Il11111llll().I1lllIIlIlll(var8));
               var4 += var10.height() + 2.0F;
            }
         } else {
            this.button(
               var1,
               var2,
               "market.withdraw",
               this.marketBusy ? t("gui.scripts.market.busy") : t("gui.market.withdraw"),
               MenuGlyph.CLOSE,
               var3,
               var4,
               var5,
               var6,
               var7,
               var8,
               0
            );
            var4 += 20.0F;
         }

         return var4 - var9 + 8.0F;
      }
   }

   private boolean confirm(String var1) {
      if (this.armed.equals(var1) && System.currentTimeMillis() - this.armedAt < 3000L) {
         this.armed = "";
         return true;
      } else {
         this.armed = var1;
         this.armedAt = System.currentTimeMillis();
         return false;
      }
   }

   private void pickAvatar() {
      IllI1l1l1 var1 = this.script;
      Thread var2 = new Thread(() -> {
         String var2x;
         try {
            MemoryStack var3 = MemoryStack.stackPush();

            try {
               PointerBuffer var4 = var3.mallocPointer(1);
               var4.put(var3.UTF8("*.png"));
               var4.flip();
               var2x = TinyFileDialogs.tinyfd_openFileDialog(t("gui.scripts.info.pickTitle"), null, var4, "PNG", false);
            } catch (Throwable var7) {
               if (var3 != null) {
                  try {
                     var3.close();
                  } catch (Throwable var6) {
                     var7.addSuppressed(var6);
                  }
               }

               throw var7;
            }

            if (var3 != null) {
               var3.close();
            }
         } catch (Throwable var8) {
            var2x = null;
            MinecraftClient.getInstance().execute(() -> {
               this.toast.accept(t("gui.scripts.info.pickFallback"), true);
               if (var1.l1I1l1lIlIl1l1IlI1l11l() != null) {
                  Util.getOperatingSystem().open(var1.l1I1l1lIlIl1l1IlI1l11l().toFile());
               }
            });
         }

         String var9 = var2x;
         if (var9 != null) {
            MinecraftClient.getInstance().execute(() -> {
               try {
                  this.host.l1I1IlllIlI(var1, Path.of(var9));
                  ScriptIcons.invalidate(var1);
                  this.toast.accept(t("gui.scripts.info.avatarSet"), false);
               } catch (Exception var4x) {
                  this.toast.accept(var4x.getMessage(), true);
               }
            });
         }
      }, "Zenith-ScriptIconPicker");
      var2.setDaemon(true);
      var2.start();
   }

   public boolean charTyped(char var1) {
      for (FormField var3 : this.fields) {
         if (var3.isFocused()) {
            return var3.charTyped(var1);
         }
      }

      return false;
   }

   private List<String> changes(int var1) {
      long var2 = System.currentTimeMillis();
      if (this.changesScript != this.script || this.changesLimit != var1 || var2 - this.changesAt >= 1000L) {
         this.changes = this.host.l1I1IlllIlI(this.script, var1);
         this.changesScript = this.script;
         this.changesLimit = var1;
         this.changesAt = var2;
      }

      return this.changes;
   }

   private float hot(String var1, boolean var2) {
      return this.hover
         .computeIfAbsent(var1, var0 -> new Animation(150L, 0.0F, Ill111IlI11l.ll1I1II1Il))
         .II1Il11l111II11IIl(var2 ? 1.0F : 0.0F);
   }

   private static int __aetherealVaultGate() {
      return 23070;
   }

   private void action(String var1) {
      try {
         if (var1.startsWith("mprice:")) {
            this.marketPrice = Integer.parseInt(var1.substring(7));
            return;
         }

         switch (var1) {
            case "market.submit":
               this.submitToMarket();
               break;
            case "market.withdraw":
               this.withdrawFromMarket();
               break;
            case "close":
               this.onClose.run();
               break;
            case "save":
               this.apply();
               break;
            case "avatar.upload":
               this.pickAvatar();
               break;
            case "avatar.remove":
               this.host.lIll1Il1lll111l11l1I1llllI(this.script);
               ScriptIcons.invalidate(this.script);
               this.toast.accept(t("gui.scripts.info.avatarRemoved"), false);
               break;
            case "bump.0":
            case "bump.1":
            case "bump.2":
               if (this.isDirty()) {
                  this.apply();
               }

               String var8 = this.host.II1Il11l111II11IIl(this.script, var1.charAt(5) - '0', this.note.get());
               this.changesScript = null;
               this.note.set("");
               this.toast.accept(t("gui.scripts.info.bumped").replace("{v}", var8), false);
               break;
            case "duplicate":
               IllI1l1l1 var7 = this.host.lIIIlI1III1(this.script);
               this.toast.accept(t("gui.scripts.info.duplicated"), false);
               if (var7 != null) {
                  this.reopen.accept(var7);
               }
               break;
            case "export":
               Path var6 = this.host.IIIlll111l111(this.script);
               Util.getOperatingSystem().open(var6.getParent().toFile());
               this.toast.accept(t("gui.scripts.info.exported").replace("{f}", var6.getFileName().toString()), false);
               break;
            case "folder":
               Util.getOperatingSystem()
                  .open(
                     (this.script.l1I1l1lIlIl1l1IlI1l11l() == null ? this.script.I1lllI11lI1I11Il1Il11I11().getParent() : this.script.l1I1l1lIlIl1l1IlI1l11l())
                        .toFile()
                  );
               break;
            case "resetSettings":
               if (!this.confirm(var1)) {
                  return;
               }

               this.host.l1I1IIl111Il1l1l(this.script);
               this.toast.accept(t("gui.scripts.info.settingsReset"), false);
               break;
            case "resetStorage":
               if (!this.confirm(var1)) {
                  return;
               }

               this.host.l11II1IIl1IIlIll1IIl(this.script);
               this.toast.accept(t("gui.scripts.info.storageReset"), false);
               break;
            case "delete":
               if (!this.confirm(var1)) {
                  return;
               }

               this.host.IIl1IlII1III1IIl1IIl(this.script);
               this.toast.accept(t("gui.scripts.info.deleted"), false);
               this.reopen.accept(null);
               break;
            case "rename":
               IllI1l1l1 var4 = this.host.Animation(this.script, this.folder.get());
               this.toast.accept(t("gui.scripts.info.renamed"), false);
               this.reopen.accept(var4);
         }
      } catch (Exception var5) {
         this.toast.accept(var5.getMessage(), true);
      }
   }

   public void apply() {
      if (this.script != null) {
         LinkedHashMap var1 = new LinkedHashMap();
         var1.put("name", this.name.get());
         var1.put("author", this.author.get());
         var1.put("description", this.description.get());
         var1.put("tags", this.tags.get());
         var1.put("link", this.link.get());
         var1.put("color", this.color == -1 ? "" : String.format("#%06X", this.color & 16777215));

         try {
            this.host.II1Il11l111II11IIl(this.script, var1);

            for (FormField var3 : List.of(this.name, this.author, this.link, this.tags, this.description)) {
               var3.commit();
            }

            this.savedColor = this.color;
            this.toast.accept(t("gui.scripts.info.saved"), false);
         } catch (Exception var4) {
            this.toast.accept(t("gui.scripts.toast.saveFailed") + " " + var4.getMessage(), true);
         }
      }
   }

   public List drawAvatar() {
      return null;
   }

   public boolean isTyping() {
      for (FormField var2 : this.fields) {
         if (var2.isFocused()) {
            return true;
         }
      }

      return false;
   }

   public void renderCompact(
      org.zenith.utility.render.display.base.Animation var1,
      int var2,
      int var3,
      float var4,
      float var5,
      float var6,
      float var7,
      float var8,
      ZenithStyle var9
   ) {
      if (this.script != null) {
         float var10 = var8 * this.appear.II1Il11l111II11IIl(1.0F);
         var4 += (1.0F - this.appear.I1IlII1l1l1lll()) * 10.0F;
         this.bounds = new MojangApi(var4, var5, var6, var7);
         this.buttons.clear();
         this.swatches.clear();
         if (!this.armed.isEmpty() && System.currentTimeMillis() - this.armedAt > 3000L) {
            this.armed = "";
         }

         float var11 = this.scroller.update();
         float var12 = 8.0F;
         float var13 = var4 + var12;
         float var14 = var6 - var12 * 2.0F;
         Font var15 = Fonts.NEW_REGULAR.getFont(4.3F);
         MojangApi var16 = new MojangApi(var13 - 2.0F, var5 + 1.0F, 12.0F, 12.0F);
         boolean var17 = var16.contains(var2, var3);
         Font var18 = Fonts.NEW_MEDIUM.getFont(5.2F);
         var1.drawText(
            var18,
            "‹",
            var16.WeatherRenderer() + 3.0F,
            var16.WeatherPresets() + (12.0F - var18.height()) / 2.0F,
            (var17 ? var9.getTextEnable() : var9.getTextSecondary()).lI11lIl11Il11111llll().I1lllIIlIlll(var10)
         );
         this.buttons.put("close", var16);
         Font var19 = Fonts.NEW_MEDIUM.getFont(4.2F);
         var1.drawText(
            var19,
            t("gui.scripts.info.settings"),
            var13 + 12.0F,
            var5 + 1.0F + (12.0F - var19.height()) / 2.0F,
            var9.getTextTertiary().lI11lIl11Il11111llll().I1lllIIlIlll(var10)
         );
         if (this.isDirty()) {
            String var20 = t("gui.scripts.ws.save");
            float var21 = var19.width(var20) + 12.0F;
            MojangApi var22 = new MojangApi(var4 + var6 - var12 - var21, var5, var21, 13.0F);
            boolean var23 = var22.contains(var2, var3);
            var1.drawRoundedRect(
               var22.WeatherRenderer(),
               var22.WeatherPresets(),
               var22.width(),
               var22.height(),
               org.zenith.utility.render.display.base.II1Il11l111II11IIl.RenderScreenEvent(6.5F),
               var9.getPrimaryColor().lI11lIl11Il11111llll().I1lllIIlIlll(var10 * (var23 ? 1.0F : 0.8F))
            );
            var1.drawText(
               var19,
               var20,
               var22.WeatherRenderer() + 6.0F,
               var22.WeatherPresets() + (13.0F - var19.height()) / 2.0F,
               Color.Sa.I1lllIIlIlll(var10)
            );
            this.buttons.put("save", var22);
         }

         float var40 = var5 + 18.0F;
         MsdfRenderer.flushBatch();
         var1.enableScissor(var4, var40, var4 + var6, var5 + var7);
         float var41 = var40 + var11;
         float var59 = var41;
         card(var1, var9, var13, var41, var14, 44.0F, 0.0F, var10);
         float var60 = 32.0F;
         this.avatarRect = new MojangApi(var13 + 6.0F, var41 + 6.0F, var60, var60);
         boolean var24 = this.avatarRect.contains(var2, var3);
         float var25 = this.hot("avatar", var24);
         drawAvatar(var1, var9, this.script, this.avatarRect.WeatherRenderer(), this.avatarRect.WeatherPresets(), var60, var10, this.color);
         if (var25 > 0.01F) {
            var1.drawRoundedRect(
               this.avatarRect.WeatherRenderer(),
               this.avatarRect.WeatherPresets(),
               var60,
               var60,
               org.zenith.utility.render.display.base.II1Il11l111II11IIl.RenderScreenEvent(var60 * 0.28F),
               new Color(0, 0, 0, 150).I1lllIIlIlll(var10 * var25)
            );
            Font var26 = Fonts.NEW_MEDIUM.getFont(4.0F);
            String var27 = t("gui.scripts.info.avatarChange");
            var1.drawText(
               var26,
               var27,
               this.avatarRect.WeatherRenderer() + (var60 - var26.width(var27)) / 2.0F,
               this.avatarRect.WeatherPresets() + (var60 - var26.height()) / 2.0F,
               Color.Sa.I1lllIIlIlll(var10 * var25)
            );
         }

         Font var61 = Fonts.NEW_SEMIBOLD.getFont(5.4F);
         float var62 = this.avatarRect.WeatherRenderer() + var60 + 6.0F;
         float var28 = var13 + var14 - var62 - 4.0F;
         var1.drawText(
            var61,
            var61.clip(this.name.get().isEmpty() ? this.script.getId() : this.name.get(), var28),
            var62,
            var41 + 9.0F,
            var9.getTextEnable().lI11lIl11Il11111llll().I1lllIIlIlll(var10)
         );
         String var29 = (this.script.IllIIlIl11llIIlIIl1().isBlank() ? "" : "v" + this.script.IllIIlIl11llIIlIIl1() + "  ·  ")
            + (this.author.get().isEmpty() ? this.script.getId() : this.author.get());
         var1.drawText(
            var15, var15.clip(var29, var28), var62, var41 + 11.0F + var61.height(), var9.getTextTertiary().lI11lIl11Il11111llll().I1lllIIlIlll(var10)
         );
         var41 += 50.0F;
         float var30 = (var14 - 4.0F) / 2.0F;
         this.button(var1, var9, "avatar.upload", t("gui.scripts.info.upload"), MenuGlyph.ACTION, var13, var41, var30, var2, var3, var10, 1);
         this.button(var1, var9, "avatar.remove", t("gui.scripts.info.removeAvatar"), null, var13 + var30 + 4.0F, var41, var30, var2, var3, var10, 0);
         var41 += 20.0F;
         float var31 = (var14 - 20.0F) / 9.0F;

         for (int var32 = 0; var32 <= PALETTE.length; var32++) {
            int var33 = var32 == PALETTE.length ? -1 : PALETTE[var32];
            float var34 = var13 + var32 * (var31 + 2.5F);
            Color var35 = var33 == -1 ? var9.getPrimaryColor().lI11lIl11Il11111llll() : new Color(var33);
            var1.drawRoundedRect(
               var34,
               var41,
               var31,
               var31,
               org.zenith.utility.render.display.base.II1Il11l111II11IIl.RenderScreenEvent(var31 / 2.0F),
               var35.I1lllIIlIlll(var10 * (var33 == -1 ? 0.35F : 0.9F))
            );
            float var36 = this.hot("ring:" + var33, var33 == this.color);
            if (var36 > 0.01F) {
               float var37 = 1.2F + (1.0F - var36) * 2.5F;
               var1.drawRoundedBorder(
                  var34 - var37,
                  var41 - var37,
                  var31 + var37 * 2.0F,
                  var31 + var37 * 2.0F,
                  0.2F,
                  org.zenith.utility.render.display.base.II1Il11l111II11IIl.RenderScreenEvent((var31 + var37 * 2.0F) / 2.0F),
                  var9.getTextEnable().lI11lIl11Il11111llll().I1lllIIlIlll(var10 * var36)
               );
            }

            float var71 = Smooth.press(this.pressed.getOrDefault("swatch:" + var33, 0L), 300L);
            if (var71 > 0.01F) {
               var1.drawRoundedRect(
                  var34 - var71 * 2.0F,
                  var41 - var71 * 2.0F,
                  var31 + var71 * 4.0F,
                  var31 + var71 * 4.0F,
                  org.zenith.utility.render.display.base.II1Il11l111II11IIl.RenderScreenEvent(var31 / 2.0F + var71 * 2.0F),
                  var35.CosmeticsCatalog(0.35F * var71).I1lllIIlIlll(var10)
               );
            }

            this.swatches.add(new Object[]{new MojangApi(var34, var41, var31, var31), var33});
         }

         var41 += var31 + 9.0F;
         var41 += this.field(var1, var9, "gui.scripts.info.name", this.name, "gui.scripts.info.name.hint", var13, var41, var14, var10);
         var41 += this.field(var1, var9, "gui.scripts.info.author", this.author, "gui.scripts.info.author.hint", var13, var41, var14, var10);
         var41 += this.field(var1, var9, "gui.scripts.info.description", this.description, "gui.scripts.info.description.hint", var13, var41, var14, var10);
         var41 += this.field(var1, var9, "gui.scripts.info.tags", this.tags, "gui.scripts.info.tags.hint", var13, var41, var14, var10);
         var41 += this.field(var1, var9, "gui.scripts.info.link", this.link, "gui.scripts.info.link.hint", var13, var41, var14, var10);
         caption(
            var1,
            var9,
            t("gui.scripts.info.caption.version") + "  ·  v" + (this.script.IllIIlIl11llIIlIIl1().isBlank() ? "-" : this.script.IllIIlIl11llIIlIIl1()),
            var13,
            var41,
            var10
         );
         var41 += 9.0F;
         float var63 = (var14 - 6.0F) / 3.0F;
         this.button(var1, var9, "bump.2", t("gui.scripts.info.bumpPatch"), null, var13, var41, var63, var2, var3, var10, 1);
         this.button(var1, var9, "bump.1", t("gui.scripts.info.bumpMinor"), null, var13 + var63 + 3.0F, var41, var63, var2, var3, var10, 1);
         this.button(var1, var9, "bump.0", t("gui.scripts.info.bumpMajor"), null, var13 + (var63 + 3.0F) * 2.0F, var41, var63, var2, var3, var10, 1);
         var41 += 20.0F;
         var41 += this.field(var1, var9, "gui.scripts.info.note", this.note, "gui.scripts.info.note.hint", var13, var41, var14, var10);
         List var64 = this.changes(6);
         if (!var64.isEmpty()) {
            float var65 = var64.size() * (var15.height() + 3.0F) + 8.0F;
            card(var1, var9, var13, var41, var14, var65, 0.0F, var10);
            float var67 = var41 + 5.0F;

            for (String var72 : var64) {
               boolean var38 = var72.startsWith("## ");
               var1.drawText(
                  var15,
                  var15.clip(var38 ? var72.substring(3) : "  " + var72.substring(2), var14 - 10.0F),
                  var13 + 5.0F,
                  var67,
                  (var38 ? var9.getTextEnable() : var9.getTextSecondary()).lI11lIl11Il11111llll().I1lllIIlIlll(var10)
               );
               var67 += var15.height() + 3.0F;
            }

            var41 += var65 + 8.0F;
         }

         var41 += this.marketSection(var1, var9, var13, var41, var14, var2, var3, var10);
         caption(var1, var9, t("gui.scripts.info.caption.manage"), var13, var41, var10);
         var41 += 9.0F;
         this.button(var1, var9, "duplicate", t("gui.scripts.info.duplicate"), MenuGlyph.COPY, var13, var41, var30, var2, var3, var10, 0);
         this.button(var1, var9, "export", t("gui.scripts.info.export"), MenuGlyph.STORAGE, var13 + var30 + 4.0F, var41, var30, var2, var3, var10, 0);
         var41 += 20.0F;
         this.button(var1, var9, "resetSettings", t("gui.scripts.info.resetSettings"), MenuGlyph.RESET, var13, var41, var30, var2, var3, var10, 0);
         this.button(var1, var9, "resetStorage", t("gui.scripts.info.resetStorage"), MenuGlyph.RESET, var13 + var30 + 4.0F, var41, var30, var2, var3, var10, 0);
         var41 += 20.0F;
         this.button(var1, var9, "folder", t("gui.scripts.openFolder"), MenuGlyph.STORAGE, var13, var41, var30, var2, var3, var10, 0);
         this.button(var1, var9, "delete", t("gui.scripts.info.delete"), MenuGlyph.CLOSE, var13 + var30 + 4.0F, var41, var30, var2, var3, var10, 2);
         var41 += 22.0F;
         if (this.script.l1I1l1lIlIl1l1IlI1l11l() != null) {
            var41 += this.field(var1, var9, "gui.scripts.info.folderName", this.folder, "gui.scripts.info.folderName.hint", var13, var41, var14, var10);
            this.button(var1, var9, "rename", t("gui.scripts.info.rename"), null, var13, var41 - 4.0F, var14, var2, var3, var10, 1);
            var41 += 18.0F;
         }

         MsdfRenderer.flushBatch();
         var1.disableScissor();
         float var66 = var41 - var59 + 6.0F;
         float var68 = var5 + var7 - var40;
         this.scroller.clamp(Math.min(0.0F, var68 - var66), 0.0F);
         if (var66 > var68 + 1.0F) {
            float var70 = Math.max(14.0F, var68 * var68 / var66);
            float var73 = var40 + -var11 / (var66 - var68) * (var68 - var70);
            var1.drawRoundedRect(
               var4 + var6 - 3.0F,
               var73,
               1.5F,
               var70,
               org.zenith.utility.render.display.base.II1Il11l111II11IIl.RenderScreenEvent(0.75F),
               var9.getTextTertiary().lI11lIl11Il11111llll().I1lllIIlIlll(var10 * 0.5F)
            );
         }

         if (var24) {
            HoverInfo.request(t("gui.scripts.info.avatar"), t("gui.scripts.info.avatar.desc"));
         }
      }
   }

   public boolean mouseScrolled(double var1, double var3, double var5) {
      if (this.bounds != null && this.bounds.contains(var1, var3)) {
         this.scroller.add((float)var5 * 28.0F);
         return true;
      } else {
         return false;
      }
   }

   public boolean mouseClicked(double var1, double var3) {
      if (this.bounds != null && this.bounds.contains(var1, var3)) {
         for (FormField var11 : this.fields) {
            MojangApi var7 = var11.bounds();
            var11.setFocused(var7 != null && var7.contains(var1, var3));
         }

         if (this.avatarRect != null && this.avatarRect.contains(var1, var3)) {
            this.flash("avatar");
            this.pickAvatar();
            return true;
         }

         for (Object[] var12 : this.swatches) {
            if (((MojangApi)var12[0]).contains(var1, var3)) {
               this.color = (Integer)var12[1];
               this.flash("swatch:" + var12[1]);
               return true;
            }
         }

         for (Entry var13 : this.buttons.entrySet()) {
            if (((MojangApi)var13.getValue()).contains(var1, var3)) {
               this.flash((String)var13.getKey());
               this.action((String)var13.getKey());
               return true;
            }
         }

         return true;
      } else {
         for (FormField var6 : this.fields) {
            var6.setFocused(false);
         }

         return false;
      }
   }

   private float button(
      org.zenith.utility.render.display.base.Animation var1,
      ZenithStyle var2,
      String var3,
      String var4,
      MenuGlyph var5,
      float var6,
      float var7,
      float var8,
      int var9,
      int var10,
      float var11,
      int var12
   ) {
      MojangApi var13 = new MojangApi(var6, var7, var8, 16.0F);
      boolean var14 = var13.contains(var9, var10);
      float var15 = this.hot(var3, var14);
      Color var16 = var12 == 2 ? ERROR : var2.getPrimaryColor().lI11lIl11Il11111llll();
      org.zenith.utility.render.display.base.II1Il11l111II11IIl var17 = org.zenith.utility.render.display.base.II1Il11l111II11IIl.RenderScreenEvent(
         GuiStyle.ROUND.intValue() * 0.7F
      );
      float var18 = Smooth.press(this.pressed.getOrDefault(var3, 0L), 320L);
      Color var19 = var2.getFieldSurfaceBackground()
         .lI11lIl11Il11111llll()
         .IllI1l1l1(var2.getDisableActiveBg().lI11lIl11Il11111llll(), 0.35F + var15 * 0.55F);
      if (var12 > 0) {
         var19 = var19.IllI1l1l1(var16.CosmeticsCatalog(0.14F), 0.3F + var15 * 0.35F + (this.armed.equals(var3) ? 0.4F : 0.0F));
      }

      var1.drawRoundedRect(var6, var7, var8, 16.0F, var17, var19.I1lllIIlIlll(var11));
      if (var18 > 0.01F) {
         float var20 = (1.0F - var18) * 3.0F;
         var1.drawRoundedRect(
            var6 - var20 * 0.5F, var7 - var20 * 0.5F, var8 + var20, 16.0F + var20, var17, var16.CosmeticsCatalog(0.35F * var18).I1lllIIlIlll(var11)
         );
      }

      var1.drawRoundedBorder(
         var6,
         var7,
         var8,
         16.0F,
         0.15F,
         var17,
         (var12 > 0 ? var16.CosmeticsCatalog(0.2F + var15 * 0.25F) : var2.getFieldBorder().lI11lIl11Il11111llll().I1lllIIlIlll(2.0F + var15 * 2.0F))
            .I1lllIIlIlll(var11)
      );
      Font var23 = Fonts.NEW_MEDIUM.getFont(4.8F);
      float var21 = var6 + 7.0F;
      if (var5 != null) {
         var5.draw(var1, var21, var7 + 5.0F, (var12 > 0 ? var16 : var2.getTextSecondary().lI11lIl11Il11111llll()).I1lllIIlIlll(var11));
         var21 += 10.0F;
      }

      String var22 = this.armed.equals(var3) ? t("gui.scripts.info.confirm") : var4;
      var1.drawText(
         var23,
         var23.clip(var22, var6 + var8 - var21 - 5.0F),
         var21,
         var7 + (16.0F - var23.height()) / 2.0F,
         (var12 > 0 ? var16 : var2.getTextSecondary().lI11lIl11Il11111llll().IllI1l1l1(var2.getTextEnable().lI11lIl11Il11111llll(), var15)).I1lllIIlIlll(var11)
      );
      this.buttons.put(var3, var13);
      return 16.0F;
   }

   private void submitToMarket() {
      StoreManager var1 = II1Il11l111II11IIl.l1I1IlllIlI().CloudManager();
      if (var1 != null && !this.marketBusy && this.script != null) {
         if (this.script.l1I1l1lIlIl1l1IlI1l11l() == null) {
            this.toast.accept(t("gui.market.script.folderOnly"), true);
         } else {
            IllI1l1l1 var2 = this.script;
            int var3 = ConfigInfoPage.PRICES[Math.max(0, Math.min(ConfigInfoPage.PRICES.length - 1, this.marketPrice))];
            lIlI1I111IIlI11I1I1l.IllI1l1l1 var4 = lIlI1I111IIlI11I1I1l.lIl11I1111lIll1lIll(var2);
            this.marketBusy = true;
            CompletableFuture var5 = var4 != null && var4.mine() ? var1.EmoteManager("script").thenApply(var1x -> {
               for (StoreManager.IllI1l1l1 var3x : var1x) {
                  if (var3x.llIllll1I1I11IIII1II11Il().equals(var4.llIllll1I1I11IIII1II11Il())) {
                     boolean var4x = StoreManager.l1I1IlllIlI(var3x.llIllll1I1I11IIII1II11Il()).lII1l1lll1();
                     return "PUBLIC".equals(var3x.ll1I1lI1l11ll()) && !var4x ? "PRIVATE" : var3x.ll1I1lI1l11ll();
                  }
               }

               return "PRIVATE";
            }) : CompletableFuture.completedFuture("PRIVATE");
            var5.<StoreManager.IllI1l1l1>thenCompose(var3x -> lIlI1I111IIlI11I1I1l.II1Il11l111II11IIl(var1, this.host, var2, var3x))
               .thenCompose(var2x -> var1.II1Il11l111II11IIl(var2x.llIllll1I1I11IIII1II11Il(), var3))
               .whenComplete((var1x, var2x) -> MinecraftClient.getInstance().execute(() -> {
                  this.marketBusy = false;
                  if (var2x != null) {
                     this.toast.accept(StoreManager.reason(var2x), true);
                  } else {
                     this.toast.accept(t("gui.market.report.review"), false);
                  }
               }));
         }
      }
   }

   private void flash(String var1) {
      this.pressed.put(var1, System.currentTimeMillis());
   }

   public void render(
      org.zenith.utility.render.display.base.Animation var1,
      int var2,
      int var3,
      float var4,
      float var5,
      float var6,
      float var7,
      float var8,
      ZenithStyle var9
   ) {
      if (this.script != null) {
         float var10 = var8 * this.appear.II1Il11l111II11IIl(1.0F);
         this.bounds = new MojangApi(var4, var5, var6, var7);
         this.buttons.clear();
         this.swatches.clear();
         if (!this.armed.isEmpty() && System.currentTimeMillis() - this.armedAt > 3000L) {
            this.armed = "";
         }

         float var11 = this.scroller.update();
         MsdfRenderer.flushBatch();
         var1.enableScissor(var4, var5, var4 + var6, var5 + var7);
         float var12 = 112.0F;
         float var13 = var4;
         float var14 = var5 + var11;
         float var15 = var14;
         card(var1, var9, var13, var14, var12, 80.0F, 0.0F, var10);
         float var16 = 42.0F;
         float var17 = var13 + (var12 - var16) / 2.0F;
         float var18 = var14 + 9.0F;
         this.avatarRect = new MojangApi(var17, var18, var16, var16);
         boolean var19 = this.avatarRect.contains(var2, var3);
         float var20 = this.hot("avatar", var19);
         drawAvatar(var1, var9, this.script, var17, var18, var16, var10, this.color);
         if (var20 > 0.01F) {
            var1.drawRoundedRect(
               var17,
               var18,
               var16,
               var16,
               org.zenith.utility.render.display.base.II1Il11l111II11IIl.RenderScreenEvent(var16 * 0.28F),
               new Color(0, 0, 0, 150).I1lllIIlIlll(var10 * var20)
            );
            Font var21 = Fonts.NEW_MEDIUM.getFont(4.8F);
            String var22 = t("gui.scripts.info.avatarChange");
            var1.drawText(
               var21,
               var22,
               var17 + (var16 - var21.width(var22)) / 2.0F,
               var18 + (var16 - var21.height()) / 2.0F,
               Color.Sa.I1lllIIlIlll(var10 * var20)
            );
         }

         Font var50 = Fonts.NEW_SEMIBOLD.getFont(5.6F);
         String var51 = var50.clip(this.name.get().isEmpty() ? this.script.getId() : this.name.get(), var12 - 12.0F);
         var1.drawText(
            var50, var51, var13 + (var12 - var50.width(var51)) / 2.0F, var18 + var16 + 6.0F, var9.getTextEnable().lI11lIl11Il11111llll().I1lllIIlIlll(var10)
         );
         Font var23 = Fonts.NEW_REGULAR.getFont(4.3F);
         String var24 = (this.script.IllIIlIl11llIIlIIl1().isBlank() ? "" : "v" + this.script.IllIIlIl11llIIlIIl1() + "  ·  ")
            + (this.author.get().isEmpty() ? this.script.getId() : this.author.get());
         var24 = var23.clip(var24, var12 - 12.0F);
         var1.drawText(
            var23,
            var24,
            var13 + (var12 - var23.width(var24)) / 2.0F,
            var18 + var16 + 8.0F + var50.height(),
            var9.getTextTertiary().lI11lIl11Il11111llll().I1lllIIlIlll(var10)
         );
         var14 += 86.0F;
         float var25 = (var12 - 4.0F) / 2.0F;
         this.button(var1, var9, "avatar.upload", t("gui.scripts.info.upload"), MenuGlyph.ACTION, var13, var14, var25, var2, var3, var10, 1);
         this.button(var1, var9, "avatar.remove", t("gui.scripts.info.removeAvatar"), null, var13 + var25 + 4.0F, var14, var25, var2, var3, var10, 0);
         var14 += 22.0F;
         caption(var1, var9, t("gui.scripts.info.color"), var13, var14, var10);
         var14 += 9.0F;
         float var26 = (var12 - 20.0F) / 9.0F;

         for (int var27 = 0; var27 <= PALETTE.length; var27++) {
            int var28 = var27 == PALETTE.length ? -1 : PALETTE[var27];
            float var29 = var13 + var27 * (var26 + 2.5F);
            MojangApi var30 = new MojangApi(var29, var14, var26, var26);
            boolean var31 = var28 == this.color;
            Color var32 = var28 == -1 ? var9.getPrimaryColor().lI11lIl11Il11111llll() : new Color(var28);
            var1.drawRoundedRect(
               var29,
               var14,
               var26,
               var26,
               org.zenith.utility.render.display.base.II1Il11l111II11IIl.RenderScreenEvent(var26 / 2.0F),
               var32.I1lllIIlIlll(var10 * (var28 == -1 ? 0.35F : 0.9F))
            );
            if (var28 == -1) {
               Font var33 = Fonts.NEW_MEDIUM.getFont(4.0F);
               var1.drawText(
                  var33,
                  "A",
                  var29 + (var26 - var33.width("A")) / 2.0F,
                  var14 + (var26 - var33.height()) / 2.0F,
                  var9.getTextEnable().lI11lIl11Il11111llll().I1lllIIlIlll(var10)
               );
            }

            float var69 = this.hot("ring:" + var28, var31);
            if (var69 > 0.01F) {
               float var34 = 1.5F + (1.0F - var69) * 2.5F;
               var1.drawRoundedBorder(
                  var29 - var34,
                  var14 - var34,
                  var26 + var34 * 2.0F,
                  var26 + var34 * 2.0F,
                  0.2F,
                  org.zenith.utility.render.display.base.II1Il11l111II11IIl.RenderScreenEvent((var26 + var34 * 2.0F) / 2.0F),
                  var9.getTextEnable().lI11lIl11Il11111llll().I1lllIIlIlll(var10 * var69)
               );
            }

            this.swatches.add(new Object[]{var30, var28});
         }

         var14 += var26 + 10.0F;
         caption(var1, var9, t("gui.scripts.info.preview"), var13, var14, var10);
         var14 += 9.0F;
         card(var1, var9, var13, var14, var12, 26.0F, 0.0F, var10);
         drawAvatar(var1, var9, this.script, var13 + 5.0F, var14 + 4.0F, 18.0F, var10, this.color);
         Font var53 = Fonts.NEW_MEDIUM.getFont(5.0F);
         var1.drawText(
            var53,
            var53.clip(this.name.get().isEmpty() ? this.script.getId() : this.name.get(), var12 - 36.0F),
            var13 + 28.0F,
            var14 + 5.0F,
            var9.getTextEnable().lI11lIl11Il11111llll().I1lllIIlIlll(var10)
         );
         var1.drawText(
            var23,
            var23.clip(this.description.get().isEmpty() ? t("gui.scripts.info.noDescription") : this.description.get(), var12 - 36.0F),
            var13 + 28.0F,
            var14 + 7.0F + var53.height(),
            var9.getTextTertiary().lI11lIl11Il11111llll().I1lllIIlIlll(var10)
         );
         float var54 = var14 + 26.0F;
         float var55 = var4 + var12 + 10.0F;
         float var56 = var6 - var12 - 10.0F;
         float var57 = var5 + var11;
         caption(var1, var9, t("gui.scripts.info.caption.main"), var55, var57, var10);
         var57 += 10.0F;
         float var68 = (var56 - 8.0F) / 2.0F;
         float var70 = this.field(var1, var9, "gui.scripts.info.name", this.name, "gui.scripts.info.name.hint", var55, var57, var68, var10);
         this.field(var1, var9, "gui.scripts.info.author", this.author, "gui.scripts.info.author.hint", var55 + var68 + 8.0F, var57, var68, var10);
         var57 += var70;
         var57 += this.field(var1, var9, "gui.scripts.info.description", this.description, "gui.scripts.info.description.hint", var55, var57, var56, var10);
         float var71 = this.field(var1, var9, "gui.scripts.info.tags", this.tags, "gui.scripts.info.tags.hint", var55, var57, var68, var10);
         this.field(var1, var9, "gui.scripts.info.link", this.link, "gui.scripts.info.link.hint", var55 + var68 + 8.0F, var57, var68, var10);
         var57 += var71 + 2.0F;
         caption(var1, var9, t("gui.scripts.info.caption.version"), var55, var57, var10);
         var57 += 10.0F;
         Font var35 = Fonts.NEW_SEMIBOLD.getFont(7.0F);
         String var36 = "v" + (this.script.IllIIlIl11llIIlIIl1().isBlank() ? "—" : this.script.IllIIlIl11llIIlIIl1());
         var1.drawText(var35, var36, var55, var57 + 3.0F, var9.getTextEnable().lI11lIl11Il11111llll().I1lllIIlIlll(var10));
         float var37 = var55 + var35.width(var36) + 10.0F;
         float var38 = (var55 + var56 - var37 - 8.0F) / 3.0F;
         this.button(var1, var9, "bump.2", t("gui.scripts.info.bumpPatch"), null, var37, var57, var38, var2, var3, var10, 1);
         this.button(var1, var9, "bump.1", t("gui.scripts.info.bumpMinor"), null, var37 + var38 + 4.0F, var57, var38, var2, var3, var10, 1);
         this.button(var1, var9, "bump.0", t("gui.scripts.info.bumpMajor"), null, var37 + (var38 + 4.0F) * 2.0F, var57, var38, var2, var3, var10, 1);
         var57 += 22.0F;
         var57 += this.field(var1, var9, "gui.scripts.info.note", this.note, "gui.scripts.info.note.hint", var55, var57, var56, var10);
         List var39 = this.changes(8);
         if (!var39.isEmpty()) {
            float var40 = var39.size() * (var23.height() + 3.0F) + 8.0F;
            card(var1, var9, var55, var57, var56, var40, 0.0F, var10);
            float var41 = var57 + 5.0F;

            for (String var43 : var39) {
               boolean var44 = var43.startsWith("## ");
               var1.drawText(
                  var44 ? Fonts.NEW_MEDIUM.getFont(4.5F) : var23,
                  var23.clip(var44 ? var43.substring(3) : "  " + var43.substring(2), var56 - 12.0F),
                  var55 + 6.0F,
                  var41,
                  (var44 ? var9.getTextEnable() : var9.getTextSecondary()).lI11lIl11Il11111llll().I1lllIIlIlll(var10)
               );
               var41 += var23.height() + 3.0F;
            }

            var57 += var40 + 8.0F;
         }

         caption(var1, var9, t("gui.scripts.info.caption.manage"), var55, var57, var10);
         var57 += 10.0F;
         float var72 = (var56 - 8.0F) / 3.0F;
         this.button(var1, var9, "duplicate", t("gui.scripts.info.duplicate"), MenuGlyph.COPY, var55, var57, var72, var2, var3, var10, 0);
         this.button(var1, var9, "export", t("gui.scripts.info.export"), MenuGlyph.STORAGE, var55 + var72 + 4.0F, var57, var72, var2, var3, var10, 0);
         this.button(var1, var9, "folder", t("gui.scripts.openFolder"), MenuGlyph.STORAGE, var55 + (var72 + 4.0F) * 2.0F, var57, var72, var2, var3, var10, 0);
         var57 += 20.0F;
         this.button(var1, var9, "resetSettings", t("gui.scripts.info.resetSettings"), MenuGlyph.RESET, var55, var57, var72, var2, var3, var10, 0);
         this.button(var1, var9, "resetStorage", t("gui.scripts.info.resetStorage"), MenuGlyph.RESET, var55 + var72 + 4.0F, var57, var72, var2, var3, var10, 0);
         this.button(var1, var9, "delete", t("gui.scripts.info.delete"), MenuGlyph.CLOSE, var55 + (var72 + 4.0F) * 2.0F, var57, var72, var2, var3, var10, 2);
         var57 += 22.0F;
         if (this.script.l1I1l1lIlIl1l1IlI1l11l() != null) {
            float var73 = this.field(
               var1, var9, "gui.scripts.info.folderName", this.folder, "gui.scripts.info.folderName.hint", var55, var57, var56 - 80.0F, var10
            );
            this.button(var1, var9, "rename", t("gui.scripts.info.rename"), null, var55 + var56 - 76.0F, var57 + 8.0F, 76.0F, var2, var3, var10, 1);
            var57 += var73;
         }

         MsdfRenderer.flushBatch();
         var1.disableScissor();
         float var74 = Math.max(var54, var57) - var15 + 10.0F;
         this.scroller.clamp(Math.min(0.0F, var7 - var74), 0.0F);
         if (var19) {
            HoverInfo.request(t("gui.scripts.info.avatar"), t("gui.scripts.info.avatar.desc"));
         }
      }
   }

   public ScriptInfoPage(lIIl11l111lIIl1ll var1, BiConsumer<String, Boolean> var2, Consumer<IllI1l1l1> var3) {
      this.host = var1;
      this.toast = var2;
      this.reopen = var3;
   }

   public void setOnClose(Runnable var1) {
      if (__avt == 23070) {
         this.onClose = var1;
      } else {
         throw new IllegalStateException();
      }
   }

   public boolean keyPressed(int var1, int var2) {
      for (FormField var4 : this.fields) {
         if (var4.isFocused()) {
            var4.keyPressed(var1, var2);
            return true;
         }
      }

      return false;
   }

   private void withdrawFromMarket() {
      StoreManager var1 = II1Il11l111II11IIl.l1I1IlllIlI().CloudManager();
      lIlI1I111IIlI11I1I1l.IllI1l1l1 var2 = this.script == null ? null : lIlI1I111IIlI11I1I1l.lIl11I1111lIll1lIll(this.script);
      if (var1 != null && var2 != null && !this.marketBusy) {
         this.marketBusy = true;
         var1.IllI1l1l1(var2.llIllll1I1I11IIII1II11Il()).whenComplete((var1x, var2x) -> MinecraftClient.getInstance().execute(() -> {
            this.marketBusy = false;
            this.toast.accept(var2x != null ? StoreManager.reason(var2x) : t("gui.market.report.withdrawn"), var2x != null);
         }));
      }
   }

   public void open(IllI1l1l1 var1) {
      this.script = var1;
      this.changesScript = null;
      this.name.set(var1.PreRenderTickEvent().equals(var1.getId()) && var1.IllIIlIl11llIIlIIl1().isBlank() ? var1.PreRenderTickEvent() : var1.PreRenderTickEvent());
      this.author.set(var1.III1ll11Il());
      this.link.set(var1.l111lI11I1());
      this.tags.set(var1.lIll1l1II1I1Il11111lII());
      this.description.set(var1.getDescription());
      this.note.set("");
      this.folder.set(var1.getId());
      this.color = var1.Il1IIlI11I();
      this.savedColor = this.color;
      this.scroller.reset(0.0F);
      this.armed = "";
      this.appear.reset(0.0F);
      this.appear.IllI1l1l1(1.0F);

      for (FormField var3 : this.fields) {
         var3.setFocused(false);
      }

      this.marketPrice = 0;
      lIlI1I111IIlI11I1I1l.IllI1l1l1 var4 = lIlI1I111IIlI11I1I1l.lIl11I1111lIll1lIll(var1);
      StoreManager var5 = II1Il11l111II11IIl.l1I1IlllIlI().CloudManager();
      if (var4 != null && var5 != null) {
         var5.EmoteManager("script").exceptionally(var0 -> List.of());
         var5.Ill111IlI11l("LIBRARY", "script").exceptionally(var0 -> List.of());
      }
   }

   private float field(
      org.zenith.utility.render.display.base.Animation var1,
      ZenithStyle var2,
      String var3,
      FormField var4,
      String var5,
      float var6,
      float var7,
      float var8,
      float var9
   ) {
      Font var10 = Fonts.NEW_MEDIUM.getFont(4.4F);
      Font var11 = Fonts.NEW_MEDIUM.getFont(5.0F);
      var1.drawText(var10, t(var3), var6, var7, var2.getTextSecondary().lI11lIl11Il11111llll().I1lllIIlIlll(var9));
      float var12 = var4.render(
         var1,
         var11,
         var6,
         var7 + var10.height() + 3.0F,
         var8,
         var9,
         t(var5),
         var2.getFieldSurfaceBackground().lI11lIl11Il11111llll().IllI1l1l1(var2.getDisableActiveBg().lI11lIl11Il11111llll(), 0.3F),
         var2.getFieldBorder().lI11lIl11Il11111llll().I1lllIIlIlll(2.5F),
         var2.getPrimaryColor().lI11lIl11Il11111llll().CosmeticsCatalog(0.6F),
         var2.getTextEnable().lI11lIl11Il11111llll(),
         var2.getTextTertiary().lI11lIl11Il11111llll()
      );
      return var10.height() + 3.0F + var12 + 7.0F;
   }

   public static void drawAvatar(
      org.zenith.utility.render.display.base.Animation var0,
      ZenithStyle var1,
      IllI1l1l1 var2,
      float var3,
      float var4,
      float var5,
      float var6,
      int var7
   ) {
      Identifier var8 = ScriptIcons.get(var2);
      org.zenith.utility.render.display.base.II1Il11l111II11IIl var9 = org.zenith.utility.render.display.base.II1Il11l111II11IIl.RenderScreenEvent(var5 * 0.28F);
      if (var8 != null) {
         var0.drawRoundedTexture(var8, var3, var4, var5, var5, var9, Color.Sa.I1lllIIlIlll(var6));
      } else {
         int var10 = var7 != -2 ? var7 : var2.Il1IIlI11I();
         Color var11 = var2.Ill111IlIll1l1l1l1l1l() == IllI1l1l1.l1I1IlllIlI.Illl111IlllIlllI1IIII1l11
            ? ERROR
            : (var10 == -1 ? var1.getPrimaryColor().lI11lIl11Il11111llll() : new Color(var10));
         var0.drawRoundedRect(var3, var4, var5, var5, var9, var11.CosmeticsCatalog(0.16F).I1lllIIlIlll(var6));
         Font var12 = Fonts.NEW_SEMIBOLD.getFont(var5 * 0.38F);
         String var13 = var2.PreRenderTickEvent();
         String var14 = var13.isEmpty() ? "?" : var13.substring(0, 1).toUpperCase();
         var0.drawText(var12, var14, var3 + (var5 - var12.width(var14)) / 2.0F, var4 + (var5 - var12.height()) / 2.0F, var11.I1lllIIlIlll(var6));
      }
   }

   public void lambda$submitToMarket$4() {
   }
}
