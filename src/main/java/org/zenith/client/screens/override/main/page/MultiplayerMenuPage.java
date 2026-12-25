package org.zenith.client.screens.override.main.page;

import java.lang.reflect.Field;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.concurrent.Executors;
import java.util.concurrent.ThreadPoolExecutor;
import net.minecraft.client.gui.screen.Screen;
import net.minecraft.client.gui.screen.multiplayer.ConnectScreen;
import net.minecraft.client.gui.screen.world.WorldIcon;
import net.minecraft.client.gui.widget.ButtonWidget;
import net.minecraft.client.network.MultiplayerServerListPinger;
import net.minecraft.client.network.ServerAddress;
import net.minecraft.client.network.ServerInfo;
import net.minecraft.client.network.ServerInfo.ServerType;
import net.minecraft.client.network.ServerInfo.Status;
import net.minecraft.client.option.ServerList;
import net.minecraft.client.texture.NativeImage;
import net.minecraft.network.NetworkingBackend;
import net.minecraft.text.Text;
import net.minecraft.util.Identifier;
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
import org.zenith.client.screens.override.main.widget.MenuTextField;
import org.zenith.utility.render.display.base.II1Il11l111II11IIl;
import org.zenith.utility.render.display.base.MojangApi;

public final class MultiplayerMenuPage implements MainMenuPage, Globals {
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
   private static final float CONTROL_GAP = MenuTheme.px(8.0F);
   private static final ThreadPoolExecutor PINGER = (ThreadPoolExecutor)Executors.newFixedThreadPool(5);
   private final Screen parent;
   private final MultiplayerServerListPinger pinger = new MultiplayerServerListPinger();
   private final List<MultiplayerMenuPage.Row> rows = new ArrayList<>();
   private final MenuScroll scroll = new MenuScroll();
   private final MenuTextField nameField = new MenuTextField(MenuIcons.SERVER, MenuTheme.t("menu.multiplayer.name"));
   private final MenuTextField addressField = new MenuTextField(MenuIcons.ADDRESS, MenuTheme.t("menu.multiplayer.address"));
   private final MenuButton addButton = MenuButton.iconOnly(MenuIcons.ADD, MenuButton.Style.ACCENT);
   private final Animation entrance = new Animation(520L, 0.0F, Ill111IlI11l.ll1I1II1Il);
   private ServerList serverList;
   private MojangApi viewport = new MojangApi(0.0F, 0.0F, 0.0F, 0.0F);
   private static final int __avt = __aetherealVaultGate();

   public MultiplayerMenuPage(Screen var1) {
      this.parent = var1;
      this.addButton.onClick(this::addServer);
      this.nameField.setOnEnter(this::addServer);
      this.addressField.setOnEnter(this::addServer);
   }

   @Override
   public void onShow() {
      ensureForeignMenuHooks();
      this.reload();
   }

   private static int __aetherealVaultGate() {
      return 23070;
   }

   private void reload() {
      this.entrance.l1I1IlllIlI(0.0F);
      this.closeRows();
      this.serverList = new ServerList(GC);
      this.serverList.loadFile();

      for (int var1 = 0; var1 < this.serverList.size(); var1++) {
         MultiplayerMenuPage.Row var2 = new MultiplayerMenuPage.Row(this.serverList.get(var1));
         this.rows.add(var2);
         var2.ping();
      }

      this.scroll.reset();
   }

   @Override
   public boolean keyPressed(int var1, int var2, int var3) {
      return this.nameField.keyPressed(var1, var2, var3) || this.addressField.keyPressed(var1, var2, var3);
   }

   @Override
   public float contentWidth() {
      if (__avt == 23070) {
         return WIDTH;
      } else {
         throw new IllegalStateException();
      }
   }

   @Override
   public boolean charTyped(char var1, int var2) {
      return this.nameField.charTyped(var1, var2) || this.addressField.charTyped(var1, var2);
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

      for (MultiplayerMenuPage.Row var12 : this.rows) {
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
         String var14 = MenuTheme.t("menu.multiplayer.empty");
         var1.drawText(
            var13,
            var14,
            var5.WeatherRenderer() + (var6 - var13.width(var14)) / 2.0F,
            var5.WeatherPresets() + (var5.height() - var13.height()) / 2.0F,
            MenuTheme.textTertiary()
         );
      }

      this.scroll.renderRail(var1, var5.WeatherRenderer() + var5.width() - RAIL_WIDTH, var5.WeatherPresets(), var5.height());
      this.nameField.render(var1, var2, var3);
      this.addressField.render(var1, var2, var3);
      this.addButton.render(var1, var2, var3);
   }

   @Override
   public boolean mouseClicked(double var1, double var3, int var5) {
      if (this.nameField.mouseClicked(var1, var3, var5) | this.addressField.mouseClicked(var1, var3, var5)) {
         return true;
      }

      if (this.addButton.mouseClicked(var1, var3, var5)) {
         return true;
      }

      if (var5 == 0 && this.viewport.contains(var1, var3)) {
         for (MultiplayerMenuPage.Row var7 : this.rows) {
            if (var7.playBounds.contains(var1, var3)) {
               this.joinServer(var7);
               return true;
            }

            if (var7.removeBounds.contains(var1, var3)) {
               this.removeServer(var7);
               return true;
            }

            if (var7.bounds.contains(var1, var3)) {
               this.joinServer(var7);
               return true;
            }
         }

         return false;
      } else {
         return false;
      }
   }

   private void joinServer(MultiplayerMenuPage.Row var1) {
      ConnectScreen.connect(this.parent, GC, ServerAddress.parse(var1.info.address), var1.info, false, null);
   }

   @Override
   public void onHide() {
      this.pinger.cancel();
      this.closeRows();
   }

   private void removeServer(MultiplayerMenuPage.Row var1) {
      if (this.serverList != null) {
         this.serverList.remove(var1.info);
         this.serverList.saveFile();
         this.reload();
      }
   }

   @Override
   public void tick() {
      this.pinger.tick();
   }

   private void closeRows() {
      for (MultiplayerMenuPage.Row var2 : this.rows) {
         var2.icon.close();
      }

      this.rows.clear();
   }

   private void addServer() {
      String var1 = this.nameField.getValue().trim();
      String var2 = this.addressField.getValue().trim();
      if (!var2.isEmpty()) {
         if (var1.isEmpty()) {
            var1 = var2;
         }

         if (this.serverList == null) {
            this.reload();
         }

         ServerInfo var3 = new ServerInfo(var1, var2, ServerType.OTHER);
         this.serverList.add(var3, false);
         this.serverList.saveFile();
         this.nameField.clear();
         this.addressField.clear();
         this.nameField.setFocused(false);
         this.addressField.setFocused(false);
         this.reload();
      }
   }

   @Override
   public void layout(MojangApi var1) {
      float var2 = var1.WeatherPresets() + LIST_HEIGHT + CONTROLS_GAP;
      float var3 = (var1.width() - MenuButton.HEIGHT - CONTROL_GAP * 2.0F) / 2.0F;
      this.nameField.setBounds(var1.WeatherRenderer(), var2, var3, MenuTextField.HEIGHT);
      this.addressField.setBounds(var1.WeatherRenderer() + var3 + CONTROL_GAP, var2, var3, MenuTextField.HEIGHT);
      this.addButton.setBounds(var1.WeatherRenderer() + var1.width() - MenuButton.HEIGHT, var2, MenuButton.HEIGHT, MenuButton.HEIGHT);
   }

   private static void ensureForeignMenuHooks() {
      try {
         Class var0 = Class.forName("ru.fiw.proxyserver.ProxyServer");
         Field var1 = var0.getField("proxyMenuButton");
         if (var1.get(null) == null) {
            var1.set(null, ButtonWidget.builder(Text.empty(), var0x -> {}).dimensions(0, 0, 0, 0).build());
         }
      } catch (Throwable var2) {
      }
   }

   @Override
   public float contentHeight_R1() {
      if (__avt == 23070) {
         return LIST_HEIGHT + CONTROLS_GAP + MenuTextField.HEIGHT;
      } else {
         throw new IllegalStateException();
      }
   }

   @Override
   public boolean mouseScrolled(double var1, double var3, double var5) {
      return this.scroll.scroll(var5, ROW_HEIGHT + ROW_GAP);
   }

   public boolean mouseScrolled(int var1, int var2, int var3) {
      return false;
   }

   final class Row {
      private final ServerInfo info;
      private final WorldIcon icon;
      private byte[] lastFavicon;
      private MojangApi bounds = new MojangApi(0.0F, 0.0F, 0.0F, 0.0F);
      private MojangApi removeBounds = new MojangApi(0.0F, 0.0F, 0.0F, 0.0F);
      private MojangApi playBounds = new MojangApi(0.0F, 0.0F, 0.0F, 0.0F);
      private static final int __avt = 23070;

      private Row(ServerInfo var2) {
         this.info = var2;
         this.icon = WorldIcon.forServer(Globals.GC.getTextureManager(), var2.address);
      }

      private void syncFavicon() {
         if (__avt == 23070) {
            byte[] var1 = this.info.getFavicon();
            if (var1 != null && !Arrays.equals(var1, this.lastFavicon)) {
               try {
                  this.icon.load(NativeImage.read(var1));
                  this.lastFavicon = var1;
               } catch (Exception var3) {
               }
            }
         } else {
            throw new IllegalStateException();
         }
      }

      private static int __aetherealVaultGate() {
         return 23070;
      }

      private boolean lgtI11() {
         return false;
      }

      private String playerCount() {
         if (this.info.playerCountLabel != null) {
            String var1 = this.info.playerCountLabel.getString();
            if (!var1.isBlank()) {
               return var1;
            }
         }

         return this.info.getStatus() == Status.PINGING ? "..." : "-";
      }

      private void render(org.zenith.utility.render.display.base.Animation var1, float var2, float var3, float var4, float var5, float var6) {
         this.syncFavicon();
         boolean var7 = this.bounds.contains(var2, var3);
         MenuSkin.plate(var1, var4, var5, var6, MultiplayerMenuPage.ROW_HEIGHT, var7 ? MenuTheme.plate().IllI1l1l1(MenuTheme.track(), 0.5F) : MenuTheme.plate());
         Identifier var8 = this.icon.getTextureId();
         float var9 = var5 + (MultiplayerMenuPage.ROW_HEIGHT - MultiplayerMenuPage.ICON_SIZE) / 2.0F;
         IlI111l1l1IlllIIl111I1Il1IIl.II1Il11l111II11IIl(
            l11llIIll11l11I1IIllIll1.II1Il11l111II11IIl(var1.getMatrices()),
            var8,
            var4 + MenuSkin.EDGE,
            var9,
            MultiplayerMenuPage.ICON_SIZE,
            MultiplayerMenuPage.ICON_SIZE,
            II1Il11l111II11IIl.RenderScreenEvent(MenuSkin.tileRadius(MultiplayerMenuPage.ICON_SIZE)),
            Color.Sa
         );
         float var10 = MenuSkin.divider(var1, var4 + MenuSkin.EDGE + MultiplayerMenuPage.ICON_SIZE, var5, MultiplayerMenuPage.ROW_HEIGHT);
         Font var11 = MenuTheme.medium(11.0F);
         Font var12 = MenuTheme.regular(10.0F);
         float var13 = MenuTheme.px(30.0F);
         float var14 = var5 + (MultiplayerMenuPage.ROW_HEIGHT - var13) / 2.0F;
         var1.drawText(var11, this.info.name, var10, var14, MenuTheme.text());
         var1.drawText(var12, this.info.address, var10, var14 + MenuTheme.px(18.0F), MenuTheme.textTertiary());
         float var15 = var4 + var6 - MenuSkin.EDGE;
         float var16 = MenuTheme.px(12.0F);
         float var17 = var5 + (MultiplayerMenuPage.ROW_HEIGHT - var16) / 2.0F;
         this.playBounds = new MojangApi(var15 - var16, var17, var16, var16);
         this.removeBounds = new MojangApi(var15 - var16 * 2.0F - MenuTheme.px(4.0F), var17, var16, var16);
         MenuSkin.valuePill(var1, this.removeBounds.WeatherRenderer() - MenuSkin.GAP * 2.0F, var5, MultiplayerMenuPage.ROW_HEIGHT, this.playerCount());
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
      }

      private void ping() {
         if (__avt == 23070) {
            this.info.setStatus(Status.PINGING);
            MultiplayerMenuPage.PINGER
               .submit(
                  () -> {
                     try {
                        MultiplayerMenuPage.this.pinger
                           .add(this.info, () -> Globals.GC.execute(this::syncFavicon), () -> {}, NetworkingBackend.remote(false));
                     } catch (Exception var2) {
                        this.info.setStatus(Status.UNREACHABLE);
                     }
                  }
               );
         } else {
            throw new IllegalStateException();
         }
      }
   }
}
