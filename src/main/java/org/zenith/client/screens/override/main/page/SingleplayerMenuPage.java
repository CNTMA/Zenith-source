package org.zenith.client.screens.override.main.page;

import java.io.InputStream;
import java.nio.file.Files;
import java.nio.file.Path;
import java.time.Instant;
import java.time.ZoneId;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;
import java.util.List;
import net.minecraft.client.gui.screen.ConfirmScreen;
import net.minecraft.client.gui.screen.Screen;
import net.minecraft.client.gui.screen.world.CreateWorldScreen;
import net.minecraft.client.gui.screen.world.WorldIcon;
import net.minecraft.client.texture.NativeImage;
import net.minecraft.screen.ScreenTexts;
import net.minecraft.text.Text;
import net.minecraft.util.Identifier;
import net.minecraft.world.level.storage.LevelStorage;
import net.minecraft.world.level.storage.LevelSummary;
import net.minecraft.world.level.storage.LevelStorage.LevelList;
import net.minecraft.world.level.storage.LevelStorage.Session;
import org.zenith.Color;
import org.zenith.IlI111l1l1IlllIIl111I1Il1IIl;
import org.zenith.Animation;
import org.zenith.Ill111IlI11l;
import org.zenith.l11llIIll11l11I1IIllIll1;
import org.zenith.Globals;
import org.zenith.base.font.Font;
import org.zenith.client.screens.override.main.MenuIcons;
import org.zenith.client.screens.override.main.MenuSkin;
import org.zenith.client.screens.override.main.MenuTheme;
import org.zenith.client.screens.override.main.widget.MenuButton;
import org.zenith.client.screens.override.main.widget.MenuScroll;
import org.zenith.utility.render.display.base.II1Il11l111II11IIl;
import org.zenith.utility.render.display.base.MojangApi;

public final class SingleplayerMenuPage implements MainMenuPage, Globals {
   private static final float WIDTH = MenuTheme.px(431.0F);
   private static final float LIST_HEIGHT = MenuTheme.px(342.0F);
   private static final float CONTROLS_GAP = MenuTheme.px(48.0F);
   private static final float ROW_HEIGHT = MenuTheme.px(62.0F);
   private static final float ROW_GAP = MenuTheme.px(8.0F);
   private static final float ROW_RADIUS = MenuTheme.px(12.0F);
   private static final float ROW_PADDING = MenuTheme.px(16.0F);
   private static final float ICON_SIZE = MenuTheme.px(30.0F);
   private static final float ICON_RADIUS = MenuTheme.px(6.0F);
   private static final float RAIL_GAP = MenuTheme.px(16.0F);
   private static final float RAIL_WIDTH = MenuTheme.px(2.0F);
   private static final DateTimeFormatter LAST_PLAYED = DateTimeFormatter.ofPattern("dd.MM.yy").withZone(ZoneId.systemDefault());
   private final Screen parent;
   private final List<SingleplayerMenuPage.Row> rows = new ArrayList<>();
   private final MenuScroll scroll = new MenuScroll();
   private final MenuButton createButton = MenuButton.accent(MenuIcons.ADD, MenuTheme.t("menu.singleplayer.create"));
   private final Animation entrance = new Animation(520L, 0.0F, Ill111IlI11l.ll1I1II1Il);
   private boolean loading;
   private MojangApi viewport = new MojangApi(0.0F, 0.0F, 0.0F, 0.0F);
   private int loadGeneration;
   private static final int __avt = __aetherealVaultGate();

   @Override
   public void layout(MojangApi var1) {
      float var2 = var1.WeatherPresets() + LIST_HEIGHT + CONTROLS_GAP;
      float var3 = this.createButton.preferredWidth();
      this.createButton.setBounds(var1.WeatherRenderer() + (var1.width() - var3) / 2.0F, var2, var3, MenuButton.HEIGHT);
   }

   private void closeRows() {
      for (SingleplayerMenuPage.Row var2 : this.rows) {
         var2.icon.close();
      }

      this.rows.clear();
   }

   private void confirmDelete(SingleplayerMenuPage.Row var1) {
      Screen var2 = GC.currentScreen;
      GC.setScreen(
         new ConfirmScreen(
            var3 -> {
               if (var3) {
                  this.delete(var1);
               }

               GC.setScreen(var2);
            },
            Text.translatable("selectWorld.deleteQuestion"),
            Text.translatable("selectWorld.deleteWarning", new Object[]{var1.summary.getDisplayName()}),
            Text.translatable("selectWorld.deleteButton"),
            ScreenTexts.CANCEL
         )
      );
   }

   @Override
   public void render(org.zenith.utility.render.display.base.Animation var1, float var2, float var3, MojangApi var4) {
      MojangApi var5 = MenuSkin.listArea(var1, var4, LIST_HEIGHT);
      float var6 = var5.width() - RAIL_GAP - RAIL_WIDTH;
      float var7 = this.rows.isEmpty() ? 0.0F : this.rows.size() * ROW_HEIGHT + (this.rows.size() - 1) * ROW_GAP;
      this.scroll.update(var5.height(), var7);
      this.viewport = new MojangApi(var5.WeatherRenderer(), var5.WeatherPresets(), var6, var5.height());
      float var8 = this.entrance.II1Il11l111II11IIl(1.0F);
      var1.enableScissor(var5.WeatherRenderer(), var5.WeatherPresets(), var5.WeatherRenderer() + var6, var5.WeatherPresets() + var5.height());
      float var9 = var5.WeatherPresets() - this.scroll.offset();
      int var10 = 0;

      for (SingleplayerMenuPage.Row var12 : this.rows) {
         var12.bounds = new MojangApi(var5.WeatherRenderer(), var9, var6, ROW_HEIGHT);
         if (var9 + ROW_HEIGHT >= var5.WeatherPresets() && var9 <= var5.WeatherPresets() + var5.height()) {
            var12.render(var1, var2, var3, var5.WeatherRenderer(), var9 + MenuSkin.enterOffset(var8, var10), var6);
         }

         var9 += ROW_HEIGHT + ROW_GAP;
         var10++;
      }

      var1.disableScissor();
      if (this.rows.isEmpty()) {
         Font var13 = MenuTheme.medium(12.0F);
         String var14 = MenuTheme.t(this.loading ? "menu.singleplayer.loading" : "menu.singleplayer.empty");
         var1.drawText(
            var13,
            var14,
            var5.WeatherRenderer() + (var6 - var13.width(var14)) / 2.0F,
            var5.WeatherPresets() + (var5.height() - var13.height()) / 2.0F,
            MenuTheme.textTertiary()
         );
      }

      this.scroll.renderRail(var1, var5.WeatherRenderer() + var5.width() - RAIL_WIDTH, var5.WeatherPresets(), var5.height());
      this.createButton.render(var1, var2, var3);
   }

   @Override
   public void onShow() {
      this.reload();
   }

   @Override
   public void onHide() {
      this.loadGeneration++;
      this.loading = false;
      this.closeRows();
   }

   public SingleplayerMenuPage(Screen var1) {
      this.parent = var1;
      this.createButton.onClick(this::createWorld);
   }

   @Override
   public boolean mouseScrolled(double var1, double var3, double var5) {
      return this.scroll.scroll(var5, ROW_HEIGHT + ROW_GAP);
   }

   private void createWorld() {
      CreateWorldScreen.show(GC, () -> GC.setScreen(this.parent));
   }

   private static int __aetherealVaultGate() {
      return 23070;
   }

   @Override
   public boolean mouseClicked(double var1, double var3, int var5) {
      if (this.createButton.mouseClicked(var1, var3, var5)) {
         return true;
      }

      if (var5 == 0 && this.viewport.contains(var1, var3)) {
         for (SingleplayerMenuPage.Row var7 : this.rows) {
            if (var7.playBounds.contains(var1, var3)) {
               this.play(var7);
               return true;
            }

            if (var7.removeBounds.contains(var1, var3)) {
               this.confirmDelete(var7);
               return true;
            }

            if (var7.bounds.contains(var1, var3)) {
               this.play(var7);
               return true;
            }
         }

         return false;
      } else {
         return false;
      }
   }

   private void delete(SingleplayerMenuPage.Row var1) {
      try {
         Session var2 = GC.getLevelStorage().createSession(var1.summary.getName());

         try {
            var2.deleteSessionLock();
         } catch (Throwable var6) {
            if (var2 != null) {
               try {
                  var2.close();
               } catch (Throwable var5) {
                  var6.addSuppressed(var5);
               }
            }

            throw var6;
         }

         if (var2 != null) {
            var2.close();
         }
      } catch (Exception var7) {
      }

      this.reload();
   }

   @Override
   public float contentHeight_R1() {
      if (__avt == 23070) {
         return LIST_HEIGHT + CONTROLS_GAP + MenuButton.HEIGHT;
      } else {
         throw new IllegalStateException();
      }
   }

   @Override
   public float contentWidth() {
      if (__avt == 23070) {
         return WIDTH;
      } else {
         throw new IllegalStateException();
      }
   }

   private void reload() {
      this.closeRows();
      this.scroll.reset();
      this.loading = true;
      int var1 = ++this.loadGeneration;
      LevelStorage var2 = GC.getLevelStorage();

      try {
         LevelList var3 = var2.getLevelList();
         var2.loadSummaries(var3).thenAcceptAsync(var2x -> {
            if (var1 == this.loadGeneration) {
               this.closeRows();

               for (LevelSummary var4x : var2x) {
                  if (!var4x.isUnavailable()) {
                     this.rows.add(new SingleplayerMenuPage.Row(var4x));
                  }
               }

               this.loading = false;
            }
         }, GC);
      } catch (Exception var4) {
         this.loading = false;
      }
   }

   private void play(SingleplayerMenuPage.Row var1) {
      if (!var1.summary.isLocked() && !var1.summary.requiresConversion()) {
         GC.createIntegratedServerLoader().start(var1.summary.getName(), () -> GC.setScreen(this.parent));
      }
   }

   final class Row {
      private final LevelSummary summary;
      private final WorldIcon icon;
      private MojangApi bounds = new MojangApi(0.0F, 0.0F, 0.0F, 0.0F);
      private MojangApi removeBounds = new MojangApi(0.0F, 0.0F, 0.0F, 0.0F);
      private MojangApi playBounds = new MojangApi(0.0F, 0.0F, 0.0F, 0.0F);
      private static final int __avt = 23070;

      private static int __aetherealVaultGate() {
         return 23070;
      }

      private String details() {
         String var1 = this.summary.getGameMode().getTranslatableName().getString();
         String var2 = this.summary.getLastPlayed() <= 0L ? "-" : SingleplayerMenuPage.LAST_PLAYED.format(Instant.ofEpochMilli(this.summary.getLastPlayed()));
         return var1 + " - " + var2;
      }

      private void loadIcon() {
         if (__avt != 23070) {
            throw new IllegalStateException();
         }

         Path var1 = this.summary.getIconPath();
         if (var1 != null && Files.isRegularFile(var1)) {
            try (InputStream var2 = Files.newInputStream(var1)) {
               this.icon.load(NativeImage.read(var2));
            } catch (Exception var7) {
            }
         }
      }

      private void render(org.zenith.utility.render.display.base.Animation var1, float var2, float var3, float var4, float var5, float var6) {
         if (__avt == 23070) {
            boolean var7 = this.bounds.contains(var2, var3);
            MenuSkin.plate(
               var1, var4, var5, var6, SingleplayerMenuPage.ROW_HEIGHT, var7 ? MenuTheme.plate().IllI1l1l1(MenuTheme.track(), 0.5F) : MenuTheme.plate()
            );
            Identifier var8 = this.icon.getTextureId();
            float var9 = var5 + (SingleplayerMenuPage.ROW_HEIGHT - SingleplayerMenuPage.ICON_SIZE) / 2.0F;
            IlI111l1l1IlllIIl111I1Il1IIl.II1Il11l111II11IIl(
               l11llIIll11l11I1IIllIll1.II1Il11l111II11IIl(var1.getMatrices()),
               var8,
               var4 + MenuSkin.EDGE,
               var9,
               SingleplayerMenuPage.ICON_SIZE,
               SingleplayerMenuPage.ICON_SIZE,
               II1Il11l111II11IIl.RenderScreenEvent(MenuSkin.tileRadius(SingleplayerMenuPage.ICON_SIZE)),
               Color.Sa
            );
            float var10 = MenuSkin.divider(var1, var4 + MenuSkin.EDGE + SingleplayerMenuPage.ICON_SIZE, var5, SingleplayerMenuPage.ROW_HEIGHT);
            Font var11 = MenuTheme.medium(11.0F);
            Font var12 = MenuTheme.regular(10.0F);
            float var13 = MenuTheme.px(30.0F);
            float var14 = var5 + (SingleplayerMenuPage.ROW_HEIGHT - var13) / 2.0F;
            var1.drawText(var11, this.summary.getDisplayName(), var10, var14, MenuTheme.text());
            var1.drawText(var12, this.details(), var10, var14 + MenuTheme.px(18.0F), MenuTheme.textTertiary());
            float var15 = var4 + var6 - MenuSkin.EDGE;
            float var16 = MenuTheme.px(12.0F);
            float var17 = var5 + (SingleplayerMenuPage.ROW_HEIGHT - var16) / 2.0F;
            this.playBounds = new MojangApi(var15 - var16, var17, var16, var16);
            this.removeBounds = new MojangApi(var15 - var16 * 2.0F - MenuTheme.px(4.0F), var17, var16, var16);
            Font var18 = MenuIcons.REMOVE.font(12.0F);
            var1.drawText(
               var18,
               MenuIcons.REMOVE.glyph(),
               this.removeBounds.WeatherRenderer(),
               var17 + (var16 - var18.height()) / 2.0F,
               this.removeBounds.contains(var2, var3) ? MenuTheme.danger() : MenuTheme.textTertiary()
            );
            Font var19 = MenuIcons.PLAY.font(12.0F);
            var1.drawText(var19, MenuIcons.PLAY.glyph(), this.playBounds.WeatherRenderer(), var17 + (var16 - var19.height()) / 2.0F, MenuTheme.accent());
         } else {
            throw new IllegalStateException();
         }
      }

      private Row(LevelSummary var2) {
         this.summary = var2;
         this.icon = WorldIcon.forWorld(Globals.GC.getTextureManager(), var2.getName());
         this.loadIcon();
      }
   }
}
