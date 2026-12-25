package org.zenith.client.screens.override.onboarding;

import java.nio.file.Path;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.gui.Click;
import net.minecraft.client.gui.DrawContext;
import net.minecraft.client.gui.screen.Screen;
import net.minecraft.client.gui.screen.world.WorldIcon;
import net.minecraft.client.input.KeyInput;
import net.minecraft.client.input.MouseInput;
import net.minecraft.client.network.ServerInfo;
import net.minecraft.client.option.ServerList;
import net.minecraft.client.texture.NativeImage;
import net.minecraft.client.util.Window;
import net.minecraft.client.util.InputUtil.Type;
import net.minecraft.text.Text;
import net.minecraft.util.Util;
import org.lwjgl.glfw.GLFW;
import org.zenith.Color;
import org.zenith.ModuleCategory;
import org.zenith.II1Il11l111II11IIl;
import org.zenith.Il11I1lI1llll1I1111ll;
import org.zenith.IlI111l1l1IlllIIl111I1Il1IIl;
import org.zenith.Animation;
import org.zenith.Ill111IlI11l;
import org.zenith.Module;
import org.zenith.l11llIIll11l11I1IIllIll1;
import org.zenith.Globals;
import org.zenith.base.font.Font;
import org.zenith.client.screens.nlgui.style.ZenithStyle;
import org.zenith.client.screens.override.main.MainMenuScreen;
import org.zenith.client.screens.override.main.MenuIcon;
import org.zenith.client.screens.override.main.MenuIcons;
import org.zenith.client.screens.override.main.MenuTheme;
import org.zenith.client.screens.override.main.widget.MenuButton;
import org.zenith.client.screens.override.main.widget.MenuScroll;
import org.zenith.utility.render.display.base.MojangApi;
import org.zenith.utility.render.display.base.lIIl11l111lIIl1ll;

public final class OnboardingScreen extends Screen implements Globals {
   private static final float GUTTER = MenuTheme.px(96.0F);
   private static final float NUMBER_HEIGHT = MenuTheme.px(40.0F);
   private static final float TITLE_BLOCK = MenuTheme.px(42.0F);
   private static final float BUTTON_WIDTH = MenuTheme.px(384.0F);
   private static final float STEPS_HEIGHT = MenuTheme.px(40.0F);
   private static final float STEP_BAR_WIDTH = MenuTheme.px(45.0F);
   private static final float STEP_BAR_HEIGHT = MenuTheme.px(2.0F);
   private static final float STEP_BAR_GAP = MenuTheme.px(4.0F);
   private static final float DESCRIPTION_WIDTH = MenuTheme.px(852.0F);
   private final List<OnboardingScreen.Step> steps = new ArrayList<>();
   private final MenuButton primaryButton = MenuButton.accent(MenuIcons.ACCEPT, "Start Setup");
   private final Animation openTransition = new Animation(400L, 0.0F, Ill111IlI11l.Illl1IlIlI1Il11ll11);
   private final Animation stepTransition = new Animation(280L, 1.0F, Ill111IlI11l.Illl1IlIlI1Il11ll11);
   private int index;
   private boolean prepared;
   private static final int __avt = __aetherealVaultGate();

   public boolean mouseClicked(double var1, double var3, int var5) {
      if (this.primaryButton.mouseClicked(var1, var3, var5)) {
         return true;
      } else {
         return this.step().mouseClicked(var1, var3, var5) ? true : super.mouseClicked(new Click(var1, var3, new MouseInput(var5, 0)), false);
      }
   }

   public void renderInGameBackground(DrawContext context) {
   }

   private void drawNumber(org.zenith.utility.render.display.base.Animation var1, float var2, float var3) {
      Font var4 = MenuTheme.semibold(32.0F);
      String var5 = String.valueOf(this.index + 1);
      var1.drawText(var4, var5, var2 - var4.width(var5) / 2.0F, var3 + (NUMBER_HEIGHT - var4.height()) / 2.0F, MenuTheme.text().I1lllIIlIlll(0.16F));
   }

   protected void init() {
      II1Il11l111II11IIl.l1I1IlllIlI().l11II1IIl1IIlIll1IIl().init();
      if (!this.prepared) {
         for (OnboardingScreen.Step var2 : this.steps) {
            var2.prepare();
         }

         this.prepared = true;
         this.openTransition.l1I1IlllIlI(0.0F);
         this.stepTransition.l1I1IlllIlI(0.0F);
         this.step().enter();
      }

      super.init();
   }

   public boolean keyPressed(KeyInput input) {
      return this.keyPressed(input.key(), input.scancode(), input.modifiers());
   }

   private static int __aetherealVaultGate() {
      return 23070;
   }

   public void render(DrawContext context, int mouseX, int mouseY, float deltaTicks) {
      org.zenith.utility.render.display.base.Animation var5 = org.zenith.utility.render.display.base.Animation.of(
         context, mouseX, mouseY, deltaTicks
      );
      Window var6 = GC.getWindow();
      float var7 = var6.getScaledWidth();
      float var8 = var6.getScaledHeight();
      var5.drawTexture(II1Il11l111II11IIl.II1Il11l111II11IIl("menu/background.png"), 0.0F, 0.0F, var7, var8, Color.Sa);
      II1Il11l111II11IIl.l1I1IlllIlI().l11II1IIl1IIlIll1IIl().renderParticles(var5);
      this.openTransition.II1Il11l111II11IIl(1.0F);
      this.stepTransition.II1Il11l111II11IIl(1.0F);
      OnboardingScreen.Step var9 = this.step();
      float var10 = var9.bodyHeight();
      float var11 = NUMBER_HEIGHT + GUTTER + TITLE_BLOCK + GUTTER + var10 + GUTTER + MenuButton.HEIGHT + GUTTER + STEPS_HEIGHT;
      float var12 = MenuTheme.snap(Math.max(MenuTheme.px(12.0F), (var8 - var11) / 2.0F));
      float var13 = MenuTheme.snap(var7 / 2.0F);
      float var14 = Math.min(DESCRIPTION_WIDTH, var7 - MenuTheme.px(64.0F));
      float var15 = (1.0F - this.openTransition.I1IlII1l1l1lll()) * MenuTheme.px(40.0F);
      var5.getMatrices().pushMatrix();
      var5.getMatrices().translate(0.0F, var15);
      this.drawNumber(var5, var13, var12);
      float var16 = (1.0F - this.stepTransition.I1IlII1l1l1lll()) * MenuTheme.px(24.0F);
      var5.getMatrices().pushMatrix();
      var5.getMatrices().translate(0.0F, var16);
      float var17 = var12 + NUMBER_HEIGHT + GUTTER;
      this.drawTitle(var5, var9, var13, var17, var14);
      float var18 = var17 + TITLE_BLOCK + GUTTER;
      MojangApi var19 = new MojangApi(var13 - var14 / 2.0F, var18, var14, var10);
      var9.layout(var19);
      var9.render(var5, mouseX, mouseY, var19);
      this.primaryButton.setBounds(var13 - BUTTON_WIDTH / 2.0F, var18 + var10 + GUTTER + var15 + var16, BUTTON_WIDTH, MenuButton.HEIGHT);
      this.primaryButton.setEnabled(var9.canAdvance());
      var5.getMatrices().pushMatrix();
      var5.getMatrices().translate(0.0F, -(var15 + var16));
      this.primaryButton.render(var5, mouseX, mouseY);
      var5.getMatrices().popMatrix();
      var5.getMatrices().popMatrix();
      this.drawSteps(var5, var13, var18 + var10 + GUTTER + MenuButton.HEIGHT + GUTTER);
      var5.getMatrices().popMatrix();
   }

   private void syncButton() {
      if (__avt == 23070) {
         this.primaryButton.setIcon(this.step().buttonIcon());
         this.primaryButton.setLabel(this.step().buttonLabel());
      } else {
         throw new IllegalStateException();
      }
   }

   private void drawTitle(org.zenith.utility.render.display.base.Animation var1, OnboardingScreen.Step var2, float var3, float var4, float var5) {
      Font var6 = MenuTheme.semibold(16.0F);
      var2.drawTitle(var1, var6, var3, var4);
      Font var7 = MenuTheme.regular(12.0F);
      float var8 = var4 + MenuTheme.px(28.0F);

      for (String var10 : MenuTheme.wrap(var7, var2.description(), var5)) {
         var1.drawText(var7, var10, var3 - var7.width(var10) / 2.0F, var8, MenuTheme.textSecondary());
         var8 += MenuTheme.px(16.0F);
      }
   }

   public boolean mouseScrolled(double mouseX, double mouseY, double horizontalAmount, double verticalAmount) {
      return this.step().mouseScrolled(verticalAmount) ? true : super.mouseScrolled(mouseX, mouseY, horizontalAmount, verticalAmount);
   }

   public boolean shouldCloseOnEsc() {
      return false;
   }

   public boolean keyPressed(int var1, int var2, int var3) {
      if (this.step().keyPressed(var1)) {
         return true;
      } else if (var1 == 257 && this.step().canAdvance()) {
         this.advance();
         return true;
      } else {
         return super.keyPressed(new KeyInput(var1, var2, var3));
      }
   }

   public OnboardingScreen() {
      super(Text.literal("Zenith Setup"));
      this.steps.add(new OnboardingScreen.WelcomeStep());
      this.steps.add(new OnboardingScreen.ThemeStep());
      this.steps.add(new OnboardingScreen.ServerStep());
      this.steps.add(new OnboardingScreen.HotkeyStep());
      this.primaryButton.onClick(this::advance);
      this.syncButton();
   }

   public void removed() {
      for (OnboardingScreen.Step var2 : this.steps) {
         var2.close();
      }

      super.removed();
   }

   private void drawSteps(org.zenith.utility.render.display.base.Animation var1, float var2, float var3) {
      float var4 = this.steps.size() * STEP_BAR_WIDTH + (this.steps.size() - 1) * STEP_BAR_GAP;
      float var5 = var2 - var4 / 2.0F;
      float var6 = var3 + (STEPS_HEIGHT - STEP_BAR_HEIGHT) / 2.0F;
      org.zenith.utility.render.display.base.II1Il11l111II11IIl var7 = org.zenith.utility.render.display.base.II1Il11l111II11IIl.RenderScreenEvent(
         STEP_BAR_HEIGHT / 2.0F
      );

      for (int var8 = 0; var8 < this.steps.size(); var8++) {
         var1.drawRoundedRect(var5, var6, STEP_BAR_WIDTH, STEP_BAR_HEIGHT, var7, var8 <= this.index ? MenuTheme.accent() : MenuTheme.track());
         var5 += STEP_BAR_WIDTH + STEP_BAR_GAP;
      }
   }

   private void advance() {
      this.step().commit();
      if (this.index + 1 < this.steps.size()) {
         this.index++;
         this.syncButton();
         this.stepTransition.l1I1IlllIlI(0.0F);
         this.step().enter();
      } else {
         Il11I1lI1llll1I1111ll.complete();
         boolean var1 = false;

         for (OnboardingScreen.Step var3 : this.steps) {
            if (var3 instanceof OnboardingScreen.ServerStep var4 && var4.picked() != null) {
               var1 = true;
               break;
            }
         }

         MainMenuScreen var5 = II1Il11l111II11IIl.l1I1IlllIlI().IIl1IlII1III1IIl1IIl();
         GC.setScreen(var5);
         if (var1) {
            var5.select(2);
         }
      }
   }

   public boolean mouseClicked(Click click, boolean doubled) {
      return this.mouseClicked(click.x(), click.y(), click.button());
   }

   public void renderBackground(DrawContext context, int mouseX, int mouseY, float deltaTicks) {
   }

   private OnboardingScreen.Step step() {
      if (__avt == 23070) {
         return this.steps.get(this.index);
      } else {
         throw new IllegalStateException();
      }
   }

   public static final class Appear {
      private static final float DURATION = 0.3F;
      private static final float STAGGER = 0.05F;
      private long since = Util.getMeasuringTimeMs();
      private static final int __avt = 23070;

      private boolean lift(Path var1) {
         return false;
      }

      private float of(int var1) {
         if (__avt == 23070) {
            float var2 = (float)(Util.getMeasuringTimeMs() - this.since) / 1000.0F - var1 * 0.05F;
            float var3 = Math.min(1.0F, Math.max(0.0F, var2 / 0.3F));
            return var3 * var3 * (3.0F - 2.0F * var3);
         } else {
            throw new IllegalStateException();
         }
      }

      private static int __aetherealVaultGate() {
         return 23070;
      }

      private void reset() {
         if (__avt == 23070) {
            this.since = Util.getMeasuringTimeMs();
         } else {
            throw new IllegalStateException();
         }
      }

      private float lift(int var1) {
         return (1.0F - this.of(var1)) * MenuTheme.px(16.0F);
      }
   }

   public static final class HotkeyStep implements OnboardingScreen.Step {
      private static final float ITEM_WIDTH = MenuTheme.px(92.0F);
      private static final float ITEM_GAP = MenuTheme.px(24.0F);
      private static final float KEY_BOX = MenuTheme.px(72.0F);
      private static final float KEY_RADIUS = MenuTheme.px(16.0F);
      private static final List<String> WANTED = List.of("Aura", "Speed", "ESP", "TriggerBot", "Menu");
      private final List<Module> modules = new ArrayList<>();
      private final OnboardingScreen.Appear appear = new OnboardingScreen.Appear();
      private MojangApi[] bounds = new MojangApi[0];
      private int binding = -1;
      private static final int __avt = __aetherealVaultGate();

      @Override
      public void prepare() {
         if (__avt == 23070) {
            this.modules.clear();

            for (String var2 : WANTED) {
               Module var3 = II1Il11l111II11IIl.l1I1IlllIlI().l1IIl11lI().l1lI1IIlI1lI1l11I11IlII111(var2);
               if (var3 != null) {
                  this.modules.add(var3);
               }
            }

            if (this.modules.isEmpty()) {
               List var4 = II1Il11l111II11IIl.l1I1IlllIlI().l1IIl11lI().l111lll1lIlIIIIll1Il1IlIl1();
               this.modules.addAll(var4.subList(0, Math.min(5, var4.size())));
            }
         } else {
            throw new IllegalStateException();
         }
      }

      @Override
      public boolean mouseClicked(double var1, double var3, int var5) {
         if (var5 != 0) {
            return false;
         }

         for (int var6 = 0; var6 < this.bounds.length; var6++) {
            if (this.bounds[var6] != null && this.bounds[var6].contains(var1, var3)) {
               this.binding = this.binding == var6 ? -1 : var6;
               return true;
            }
         }

         return false;
      }

      @Override
      public void enter() {
         if (__avt == 23070) {
            this.appear.reset();
         } else {
            throw new IllegalStateException();
         }
      }

      @Override
      public String description() {
         return "Pick your preferred keys for the most used modules. Click a tile, then press a key.";
      }

      @Override
      public void commit() {
         this.binding = -1;
         if (II1Il11l111II11IIl.l1I1IlllIlI().lIIll1llIll11I11Il() != null) {
            II1Il11l111II11IIl.l1I1IlllIlI().lIIll1llIll11I11Il().save();
         }
      }

      private static int __aetherealVaultGate() {
         return 23070;
      }

      private void drawModule(
         org.zenith.utility.render.display.base.Animation var1, Module var2, int var3, float var4, float var5, float var6
      ) {
         boolean var7 = var2.getKeyCode() > 0;
         boolean var8 = this.binding == var3;
         float var9 = MenuTheme.snap(var4 + (ITEM_WIDTH - KEY_BOX) / 2.0F);
         org.zenith.utility.render.display.base.II1Il11l111II11IIl var10 = org.zenith.utility.render.display.base.II1Il11l111II11IIl.RenderScreenEvent(KEY_RADIUS);
         if (var7 && !var8) {
            var1.drawRoundedRect(var9, var5, KEY_BOX, KEY_BOX, var10, MenuTheme.accent().I1lllIIlIlll(var6));
         } else {
            var1.drawRoundedRect(var9, var5, KEY_BOX, KEY_BOX, var10, MenuTheme.surface().I1lllIIlIlll(var6));
            var1.drawRoundedBorder(var9, var5, KEY_BOX, KEY_BOX, -0.1F, var10, (var8 ? MenuTheme.accent() : MenuTheme.border()).I1lllIIlIlll(var6));
         }

         Font var11 = MenuTheme.semibold(16.0F);
         String var12 = var8 ? "..." : keyName(var2.getKeyCode());
         var1.drawText(
            var11,
            var12,
            var9 + (KEY_BOX - var11.width(var12)) / 2.0F,
            var5 + (KEY_BOX - var11.height()) / 2.0F,
            (var7 && !var8 ? MenuTheme.onAccent() : MenuTheme.textSecondary()).I1lllIIlIlll(var6)
         );
         ModuleCategory var13 = var2.getCategory();
         MenuIcon var14 = MenuIcons.forCategory(var13);
         Font var15 = MenuTheme.medium(12.0F);
         Font var16 = var14.font(12.0F);
         float var17 = var14.width(12.0F) + MenuTheme.px(4.0F) + var15.width(var2.getName());
         float var18 = var4 + (ITEM_WIDTH - var17) / 2.0F;
         float var19 = var5 + KEY_BOX + MenuTheme.px(16.0F);
         var1.drawText(var16, var14.glyph(), var18, var19, MenuTheme.accent().I1lllIIlIlll(var6));
         var1.drawText(var15, var2.getName(), var18 + var14.width(12.0F) + MenuTheme.px(4.0F), var19, MenuTheme.text().I1lllIIlIlll(var6));
         Font var20 = MenuTheme.regular(10.0F);
         String var21 = var13.getName();
         var1.drawText(var20, var21, var4 + (ITEM_WIDTH - var20.width(var21)) / 2.0F, var19 + MenuTheme.px(18.0F), MenuTheme.textSecondary().I1lllIIlIlll(var6));
      }

      @Override
      public float bodyHeight() {
         return MenuTheme.px(118.0F);
      }

      @Override
      public void drawTitle(org.zenith.utility.render.display.base.Animation var1, Font var2, float var3, float var4) {
         String var5 = "Set your primary hotkeys.";
         var1.drawText(var2, var5, var3 - var2.width(var5) / 2.0F, var4, MenuTheme.text());
      }

      @Override
      public boolean keyPressed(int var1) {
         if (this.binding >= 0 && this.binding < this.modules.size()) {
            this.modules.get(this.binding).setKeyCode(var1 != 256 && var1 != 261 ? var1 : -1);
            this.binding = -1;
            return true;
         } else {
            return false;
         }
      }

      @Override
      public void render(org.zenith.utility.render.display.base.Animation var1, float var2, float var3, MojangApi var4) {
         this.bounds = new MojangApi[this.modules.size()];
         float var5 = this.modules.size() * ITEM_WIDTH + Math.max(0, this.modules.size() - 1) * ITEM_GAP;
         float var6 = var4.WeatherRenderer() + (var4.width() - var5) / 2.0F;

         for (int var7 = 0; var7 < this.modules.size(); var7++) {
            this.bounds[var7] = new MojangApi(var6, var4.WeatherPresets(), ITEM_WIDTH, var4.height());
            this.drawModule(var1, this.modules.get(var7), var7, var6, var4.WeatherPresets() + this.appear.lift(var7), this.appear.of(var7));
            var6 += ITEM_WIDTH + ITEM_GAP;
         }
      }

      private static String keyName(int var0) {
         if (var0 <= 0) {
            return "-";
         }

         String var1 = GLFW.glfwGetKeyName(var0, 0);
         return var1 != null && !var1.isBlank() ? var1.toUpperCase() : Type.KEYSYM.createFromCode(var0).getLocalizedText().getString().toUpperCase();
      }

      @Override
      public String buttonLabel() {
         return "Launch Zenith";
      }

      @Override
      public MenuIcon buttonIcon() {
         return MenuIcons.LAUNCH;
      }
   }

   public static final class ServerStep implements OnboardingScreen.Step {
      private static final float ITEM_WIDTH = MenuTheme.px(92.0F);
      private static final float ITEM_GAP = MenuTheme.px(16.0F);
      private static final float CIRCLE = MenuTheme.px(72.0F);
      private static final float ICON = MenuTheme.px(64.0F);
      private static final float BADGE = MenuTheme.px(16.0F);
      private final MenuScroll scroll = new MenuScroll();
      private final OnboardingScreen.Appear appear = new OnboardingScreen.Appear();
      private final List<OnboardingScreen.ServerStep.Entry> entries = new ArrayList<>();
      private MojangApi[] bounds = new MojangApi[0];
      private int selected = -1;
      private static final int __avt = __aetherealVaultGate();

      @Override
      public void close() {
         for (OnboardingScreen.ServerStep.Entry var2 : this.entries) {
            var2.close();
         }

         this.entries.clear();
      }

      @Override
      public void enter() {
         if (__avt == 23070) {
            this.appear.reset();
         } else {
            throw new IllegalStateException();
         }
      }

      @Override
      public boolean mouseClicked(double var1, double var3, int var5) {
         if (var5 != 0) {
            return false;
         }

         for (int var6 = 0; var6 < this.bounds.length; var6++) {
            if (this.bounds[var6] != null && this.bounds[var6].contains(var1, var3)) {
               this.selected = var6;
               return true;
            }
         }

         return false;
      }

      private static int __aetherealVaultGate() {
         return 23070;
      }

      public MinecraftClient mcSbnl() {
         return null;
      }

      private ServerInfo picked() {
         return this.selected >= 0 && this.selected < this.entries.size() ? this.entries.get(this.selected).info : null;
      }

      @Override
      public float bodyHeight() {
         return MenuTheme.px(110.0F);
      }

      @Override
      public void render(org.zenith.utility.render.display.base.Animation var1, float var2, float var3, MojangApi var4) {
         this.bounds = new MojangApi[this.entries.size()];
         float var5 = this.entries.size() * ITEM_WIDTH + (this.entries.size() - 1) * ITEM_GAP;
         this.scroll.update(var4.width(), var5);
         var1.enableScissor(
            var4.WeatherRenderer(), var4.WeatherPresets(), var4.WeatherRenderer() + var4.width(), var4.WeatherPresets() + var4.height()
         );
         float var6 = var4.WeatherRenderer() + Math.max(0.0F, (var4.width() - var5) / 2.0F) - this.scroll.offset();

         for (int var7 = 0; var7 < this.entries.size(); var7++) {
            this.bounds[var7] = new MojangApi(var6, var4.WeatherPresets(), ITEM_WIDTH, var4.height());
            this.entries.get(var7).render(var1, var6, var4.WeatherPresets() + this.appear.lift(var7), var7 == this.selected, this.appear.of(var7));
            var6 += ITEM_WIDTH + ITEM_GAP;
         }

         var1.disableScissor();
      }

      @Override
      public void drawTitle(org.zenith.utility.render.display.base.Animation var1, Font var2, float var3, float var4) {
         String var5 = "Where are you playing today?";
         var1.drawText(var2, var5, var3 - var2.width(var5) / 2.0F, var4, MenuTheme.text());
      }

      @Override
      public MenuIcon buttonIcon() {
         return MenuIcons.CONFIGURE;
      }

      @Override
      public void prepare() {
         if (__avt != 23070) {
            throw new IllegalStateException();
         }

         this.close();
         ServerList var1 = new ServerList(mcStatic());
         var1.loadFile();

         for (int var2 = 0; var2 < var1.size(); var2++) {
            this.entries.add(new OnboardingScreen.ServerStep.Entry(var1.get(var2)));
         }

         this.entries.add(new OnboardingScreen.ServerStep.Entry(null));
         this.selected = this.entries.size() - 1;
      }

      @Override
      public String description() {
         return "Selecting a server opens its section in the menu with the modules made for texture2.";
      }

      private static MinecraftClient mcStatic() {
         return MinecraftClient.getInstance();
      }

      @Override
      public boolean mouseScrolled(double var1) {
         return this.scroll.scroll(var1, ITEM_WIDTH + ITEM_GAP);
      }

      @Override
      public String buttonLabel() {
         return "Configure";
      }

      public static final class Entry {
         private final ServerInfo info;
         private final WorldIcon icon;
         private byte[] lastFavicon;
         private static final int __avt = 23070;

         private void close() {
            if (this.icon != null) {
               this.icon.close();
            }
         }

         private static int __aetherealVaultGate() {
            return 23070;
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

         private void render(org.zenith.utility.render.display.base.Animation var1, float var2, float var3, boolean var4, float var5) {
            if (__avt == 23070) {
               float var6 = MenuTheme.snap(var2 + (OnboardingScreen.ServerStep.ITEM_WIDTH - OnboardingScreen.ServerStep.CIRCLE) / 2.0F);
               if (var4) {
                  var1.drawRoundedBorder(
                     var6,
                     var3,
                     OnboardingScreen.ServerStep.CIRCLE,
                     OnboardingScreen.ServerStep.CIRCLE,
                     -0.1F,
                     org.zenith.utility.render.display.base.II1Il11l111II11IIl.RenderScreenEvent(OnboardingScreen.ServerStep.CIRCLE / 2.0F),
                     Color.Sa.I1lllIIlIlll(var5)
                  );
               }

               float var7 = var6 + (OnboardingScreen.ServerStep.CIRCLE - OnboardingScreen.ServerStep.ICON) / 2.0F;
               float var8 = var3 + (OnboardingScreen.ServerStep.CIRCLE - OnboardingScreen.ServerStep.ICON) / 2.0F;
               if (this.info == null) {
                  var1.drawRoundedRect(
                     var7,
                     var8,
                     OnboardingScreen.ServerStep.ICON,
                     OnboardingScreen.ServerStep.ICON,
                     org.zenith.utility.render.display.base.II1Il11l111II11IIl.RenderScreenEvent(OnboardingScreen.ServerStep.ICON / 2.0F),
                     MenuTheme.accent().I1lllIIlIlll(var5)
                  );
                  Font var9 = MenuIcons.SPARKLE.font(28.0F);
                  var1.drawText(
                     var9,
                     MenuIcons.SPARKLE.glyph(),
                     var7 + (OnboardingScreen.ServerStep.ICON - MenuIcons.SPARKLE.width(28.0F)) / 2.0F,
                     var8 + (OnboardingScreen.ServerStep.ICON - var9.height()) / 2.0F,
                     MenuTheme.onAccent().I1lllIIlIlll(var5)
                  );
               } else {
                  this.syncFavicon();
                  IlI111l1l1IlllIIl111I1Il1IIl.II1Il11l111II11IIl(
                     l11llIIll11l11I1IIllIll1.II1Il11l111II11IIl(var1.getMatrices()),
                     this.icon.getTextureId(),
                     var7,
                     var8,
                     OnboardingScreen.ServerStep.ICON,
                     OnboardingScreen.ServerStep.ICON,
                     org.zenith.utility.render.display.base.II1Il11l111II11IIl.RenderScreenEvent(OnboardingScreen.ServerStep.ICON / 2.0F),
                     Color.Sa.I1lllIIlIlll(var5)
                  );
               }

               if (var4) {
                  float var18 = var6 + OnboardingScreen.ServerStep.CIRCLE - OnboardingScreen.ServerStep.BADGE;
                  float var10 = var3 + OnboardingScreen.ServerStep.CIRCLE - OnboardingScreen.ServerStep.BADGE;
                  var1.drawRoundedRect(
                     var18,
                     var10,
                     OnboardingScreen.ServerStep.BADGE,
                     OnboardingScreen.ServerStep.BADGE,
                     org.zenith.utility.render.display.base.II1Il11l111II11IIl.RenderScreenEvent(OnboardingScreen.ServerStep.BADGE / 2.0F),
                     MenuTheme.accent().I1lllIIlIlll(var5)
                  );
                  var1.drawRoundedBorder(
                     var18,
                     var10,
                     OnboardingScreen.ServerStep.BADGE,
                     OnboardingScreen.ServerStep.BADGE,
                     -0.1F,
                     org.zenith.utility.render.display.base.II1Il11l111II11IIl.RenderScreenEvent(OnboardingScreen.ServerStep.BADGE / 2.0F),
                     Color.Sa.I1lllIIlIlll(var5)
                  );
                  Font var11 = MenuIcons.ACCEPT.font(10.0F);
                  var1.drawText(
                     var11,
                     MenuIcons.ACCEPT.glyph(),
                     var18 + (OnboardingScreen.ServerStep.BADGE - MenuIcons.ACCEPT.width(10.0F)) / 2.0F,
                     var10 + (OnboardingScreen.ServerStep.BADGE - var11.height()) / 2.0F,
                     Color.Sa.I1lllIIlIlll(var5)
                  );
               }

               Font var19 = MenuTheme.medium(12.0F);
               String var20 = this.info == null ? "Universal" : this.info.name;
               float var21 = var3 + OnboardingScreen.ServerStep.CIRCLE + MenuTheme.px(8.0F);
               var1.enableScissor(var2, var21, var2 + OnboardingScreen.ServerStep.ITEM_WIDTH, var21 + var19.height());
               var1.drawText(
                  var19, var20, var2 + (OnboardingScreen.ServerStep.ITEM_WIDTH - var19.width(var20)) / 2.0F, var21, MenuTheme.text().I1lllIIlIlll(var5)
               );
               var1.disableScissor();
               Font var12 = MenuTheme.regular(10.0F);
               String var13 = this.info == null ? "?" : (this.info.playerCountLabel == null ? "-" : this.info.playerCountLabel.getString());
               Font var14 = MenuIcons.ONLINE.font(10.0F);
               float var15 = MenuIcons.ONLINE.width(10.0F) + MenuTheme.px(4.0F) + var12.width(var13);
               float var16 = var2 + (OnboardingScreen.ServerStep.ITEM_WIDTH - var15) / 2.0F;
               float var17 = var3 + OnboardingScreen.ServerStep.CIRCLE + MenuTheme.px(26.0F);
               var1.drawText(var14, MenuIcons.ONLINE.glyph(), var16, var17, MenuTheme.accent().I1lllIIlIlll(var5));
               var1.drawText(var12, var13, var16 + MenuIcons.ONLINE.width(10.0F) + MenuTheme.px(4.0F), var17, MenuTheme.text().I1lllIIlIlll(var5));
            } else {
               throw new IllegalStateException();
            }
         }

         private Entry(ServerInfo var1) {
            this.info = var1;
            this.icon = var1 == null ? null : WorldIcon.forServer(OnboardingScreen.ServerStep.mcStatic().getTextureManager(), var1.address);
         }
      }
   }

   interface Step {
      default void enter() {
      }

      default boolean keyPressed(int var1) {
         return false;
      }

      float bodyHeight();

      default void close() {
      }

      MenuIcon buttonIcon();

      default boolean mouseScrolled(double var1) {
         return false;
      }

      default boolean mouseClicked(double var1, double var3, int var5) {
         return false;
      }

      String buttonLabel();

      default boolean canAdvance() {
         return true;
      }

      String description();

      default void layout(MojangApi var1) {
      }

      default void commit() {
      }

      void render(org.zenith.utility.render.display.base.Animation var1, float var2, float var3, MojangApi var4);

      default void prepare() {
      }

      default void drawTitle(org.zenith.utility.render.display.base.Animation var1, Font var2, float var3, float var4) {
      }
   }

   public static final class ThemeStep implements OnboardingScreen.Step {
      private static final float ITEM_WIDTH = MenuTheme.px(92.0F);
      private static final float ITEM_GAP = MenuTheme.px(16.0F);
      private static final float CIRCLE = MenuTheme.px(72.0F);
      private static final float FILL = MenuTheme.px(64.0F);
      private static final float BADGE = MenuTheme.px(16.0F);
      private final MenuScroll scroll = new MenuScroll();
      private final OnboardingScreen.Appear appear = new OnboardingScreen.Appear();
      private MojangApi[] bounds = new MojangApi[0];
      private int selected;
      private static final int __avt = __aetherealVaultGate();

      @Override
      public void prepare() {
         if (__avt == 23070) {
            List var1 = II1Il11l111II11IIl.l1I1IlllIlI().MojangApi().getStyles();
            ZenithStyle var2 = II1Il11l111II11IIl.l1I1IlllIlI().MojangApi().getCurrentStyle();
            this.selected = Math.max(0, var1.indexOf(var2));
         } else {
            throw new IllegalStateException();
         }
      }

      @Override
      public boolean mouseScrolled(double var1) {
         return this.scroll.scroll(var1, ITEM_WIDTH + ITEM_GAP);
      }

      @Override
      public float bodyHeight() {
         return MenuTheme.px(94.0F);
      }

      @Override
      public String description() {
         return "Choose a primary aesthetic for your client. This defines the palette, accents and highlights across all modules and menus.";
      }

      @Override
      public void enter() {
         if (__avt == 23070) {
            this.appear.reset();
         } else {
            throw new IllegalStateException();
         }
      }

      private static int __aetherealVaultGate() {
         return 23070;
      }

      @Override
      public void render(org.zenith.utility.render.display.base.Animation var1, float var2, float var3, MojangApi var4) {
         List var5 = II1Il11l111II11IIl.l1I1IlllIlI().MojangApi().getStyles();
         this.bounds = new MojangApi[var5.size()];
         float var6 = var5.size() * ITEM_WIDTH + (var5.size() - 1) * ITEM_GAP;
         this.scroll.update(var4.width(), var6);
         var1.enableScissor(
            var4.WeatherRenderer(), var4.WeatherPresets(), var4.WeatherRenderer() + var4.width(), var4.WeatherPresets() + var4.height()
         );
         float var7 = var4.WeatherRenderer() + Math.max(0.0F, (var4.width() - var6) / 2.0F) - this.scroll.offset();

         for (int var8 = 0; var8 < var5.size(); var8++) {
            this.bounds[var8] = new MojangApi(var7, var4.WeatherPresets(), ITEM_WIDTH, var4.height());
            this.drawTheme(
               var1, (ZenithStyle)var5.get(var8), var8 == this.selected, var7, var4.WeatherPresets() + this.appear.lift(var8), this.appear.of(var8)
            );
            var7 += ITEM_WIDTH + ITEM_GAP;
         }

         var1.disableScissor();
      }

      @Override
      public void commit() {
         List var1 = II1Il11l111II11IIl.l1I1IlllIlI().MojangApi().getStyles();
         if (this.selected >= 0 && this.selected < var1.size()) {
            II1Il11l111II11IIl.l1I1IlllIlI().MojangApi().setCurrentStyle((ZenithStyle)var1.get(this.selected));
         }
      }

      @Override
      public boolean mouseClicked(double var1, double var3, int var5) {
         if (var5 != 0) {
            return false;
         }

         for (int var6 = 0; var6 < this.bounds.length; var6++) {
            if (this.bounds[var6] != null && this.bounds[var6].contains(var1, var3)) {
               this.selected = var6;
               this.commit();
               return true;
            }
         }

         return false;
      }

      @Override
      public MenuIcon buttonIcon() {
         return MenuIcons.NEXT;
      }

      @Override
      public String buttonLabel() {
         return "Next Step";
      }

      @Override
      public void drawTitle(org.zenith.utility.render.display.base.Animation var1, Font var2, float var3, float var4) {
         String var5 = "Select your visual theme.";
         var1.drawText(var2, var5, var3 - var2.width(var5) / 2.0F, var4, MenuTheme.text());
      }

      private void drawTheme(
         org.zenith.utility.render.display.base.Animation var1, ZenithStyle var2, boolean var3, float var4, float var5, float var6
      ) {
         float var7 = MenuTheme.snap(var4 + (ITEM_WIDTH - CIRCLE) / 2.0F);
         if (var3) {
            var1.drawRoundedBorder(
               var7,
               var5,
               CIRCLE,
               CIRCLE,
               -0.1F,
               org.zenith.utility.render.display.base.II1Il11l111II11IIl.RenderScreenEvent(CIRCLE / 2.0F),
               Color.Sa.I1lllIIlIlll(var6)
            );
         }

         float var8 = var7 + (CIRCLE - FILL) / 2.0F;
         float var9 = var5 + (CIRCLE - FILL) / 2.0F;
         Color var10 = var2.getPrimaryColor().lI11lIl11Il11111llll().I1lllIIlIlll(var6);
         Color var11 = var2.getSecondaryPrimaryColor().lI11lIl11Il11111llll().I1lllIIlIlll(var6);
         var1.drawRoundedRect(
            var8,
            var9,
            FILL,
            FILL,
            org.zenith.utility.render.display.base.II1Il11l111II11IIl.RenderScreenEvent(FILL / 2.0F),
            lIIl11l111lIIl1ll.II1Il11l111II11IIl(var10, var10.IllI1l1l1(var11, 0.5F), var11, var11.IllI1l1l1(var10, 0.5F))
         );
         if (var3) {
            float var12 = var7 + CIRCLE - BADGE;
            float var13 = var5 + CIRCLE - BADGE;
            var1.drawRoundedRect(var12, var13, BADGE, BADGE, org.zenith.utility.render.display.base.II1Il11l111II11IIl.RenderScreenEvent(BADGE / 2.0F), var10);
            var1.drawRoundedBorder(
               var12,
               var13,
               BADGE,
               BADGE,
               -0.1F,
               org.zenith.utility.render.display.base.II1Il11l111II11IIl.RenderScreenEvent(BADGE / 2.0F),
               Color.Sa.I1lllIIlIlll(var6)
            );
            Font var14 = MenuIcons.ACCEPT.font(10.0F);
            var1.drawText(
               var14,
               MenuIcons.ACCEPT.glyph(),
               var12 + (BADGE - MenuIcons.ACCEPT.width(10.0F)) / 2.0F,
               var13 + (BADGE - var14.height()) / 2.0F,
               Color.Sa.I1lllIIlIlll(var6)
            );
         }

         Font var15 = MenuTheme.medium(12.0F);
         String var16 = var2.getName();
         var1.drawText(var15, var16, var4 + (ITEM_WIDTH - var15.width(var16)) / 2.0F, var5 + CIRCLE + MenuTheme.px(8.0F), MenuTheme.text().I1lllIIlIlll(var6));
      }
   }

   public static final class WelcomeStep implements OnboardingScreen.Step {
      private static final float ITEM_WIDTH = MenuTheme.px(48.0F);
      private static final float ITEM_GAP = MenuTheme.px(96.0F);
      private final OnboardingScreen.Appear appear = new OnboardingScreen.Appear();
      private static final int __avt = __aetherealVaultGate();

      @Override
      public void drawTitle(org.zenith.utility.render.display.base.Animation var1, Font var2, float var3, float var4) {
         if (__avt == 23070) {
            String var5 = "Welcome back, ";
            String var6 = username();
            float var7 = var2.width(var5) + var2.width(var6);
            float var8 = var3 - var7 / 2.0F;
            var1.drawText(var2, var5, var8, var4, MenuTheme.text());
            var1.drawText(var2, var6, var8 + var2.width(var5), var4, MenuTheme.accent());
         } else {
            throw new IllegalStateException();
         }
      }

      @Override
      public float bodyHeight() {
         return MenuTheme.px(98.0F);
      }

      @Override
      public MenuIcon buttonIcon() {
         return MenuIcons.ACCEPT;
      }

      @Override
      public void enter() {
         if (__avt == 23070) {
            this.appear.reset();
         } else {
            throw new IllegalStateException();
         }
      }

      private static String username() {
         String var0 = II1Il11l111II11IIl.l1I1IlllIlI().lI11II1lI11llI1I1lIIl().getUsername();
         return var0 != null && !var0.isEmpty() ? var0 + "." : "Guest";
      }

      private static int __aetherealVaultGate() {
         return 23070;
      }

      @Override
      public String buttonLabel() {
         return "Start Setup";
      }

      @Override
      public String description() {
         return "Everything is ready to go. Let's take a second to adjust the client to your liking.";
      }

      @Override
      public void render(org.zenith.utility.render.display.base.Animation var1, float var2, float var3, MojangApi var4) {
         II1Il11l111II11IIl.II1Il11l111II11IIl_1 var5 = II1Il11l111II11IIl.l1I1IlllIlI().lI11II1lI11llI1I1lIIl();
         List var6 = List.of(
            new String[]{var5.I1Il11IlI() == null ? "-" : var5.I1Il11IlI(), "UID"},
            new String[]{var5.Il1lI1l1I1II1I1IIIllI().getName(), "Role"},
            new String[]{"3.5", "Version"}
         );
         List var7 = List.of(MenuIcons.UID, MenuIcons.ROLE, MenuIcons.VERSION);
         float var8 = var6.size() * ITEM_WIDTH + (var6.size() - 1) * ITEM_GAP;
         float var9 = var4.WeatherRenderer() + (var4.width() - var8) / 2.0F;

         for (int var10 = 0; var10 < var6.size(); var10++) {
            this.drawItem(
               var1,
               (MenuIcon)var7.get(var10),
               ((String[])var6.get(var10))[0],
               ((String[])var6.get(var10))[1],
               var9,
               var4.WeatherPresets() + this.appear.lift(var10),
               this.appear.of(var10)
            );
            var9 += ITEM_WIDTH + ITEM_GAP;
         }
      }

      private void drawItem(
         org.zenith.utility.render.display.base.Animation var1, MenuIcon var2, String var3, String var4, float var5, float var6, float var7
      ) {
         Font var8 = var2.font(48.0F);
         Font var9 = MenuTheme.medium(14.0F);
         Font var10 = MenuTheme.regular(11.0F);
         var1.drawText(
            var8,
            var2.glyph(),
            var5 + (ITEM_WIDTH - var2.width(48.0F)) / 2.0F,
            var6 + (MenuTheme.px(48.0F) - var8.height()) / 2.0F,
            MenuTheme.accent().I1lllIIlIlll(var7)
         );
         float var11 = var6 + MenuTheme.px(64.0F);
         var1.drawText(var9, var3, var5 + (ITEM_WIDTH - var9.width(var3)) / 2.0F, var11, MenuTheme.text().I1lllIIlIlll(var7));
         var1.drawText(var10, var4, var5 + (ITEM_WIDTH - var10.width(var4)) / 2.0F, var11 + MenuTheme.px(20.0F), MenuTheme.textTertiary().I1lllIIlIlll(var7));
      }
   }
}
