package org.zenith.client.modules.impl.render;

import com.darkmagician6.eventapi.EventTarget;
import com.google.gson.JsonObject;
import java.util.List;
import net.minecraft.client.gui.screen.Screen;
import org.zenith.ModuleInfo;
import org.zenith.ModuleCategory;
import org.zenith.II1Il11l111II11IIl;
import org.zenith.Il1III11llIlIlIl1l1IlI1IIlI;
import org.zenith.NumberSetting;
import org.zenith.Module;
import org.zenith.BooleanSetting;
import org.zenith.Setting;
import org.zenith.RenderScreenEvent;
import org.zenith.ModeSetting;
import org.zenith.client.screens.bot.BotControlScreen;
import org.zenith.client.screens.nlgui.NLMenuScreen;
import org.zenith.utility.render.display.base.Animation;

@ModuleInfo(name = "Menu", category = ModuleCategory.RENDER, description = "module.menu.description", llIIl1lllllII = true)
public final class Menu extends Module {
   public static final Menu iH = new Menu();
   private final ModeSetting animation = new ModeSetting(
      "module.menu.animation", "module.menu.animation.desc", "module.menu.animation.normal", "module.menu.animation.blur"
   );
   private final NumberSetting closeAnimationSpeed = new NumberSetting(
      "module.menu.closeAnimationSpeed", 300.0F, 100.0F, 500.0F, 10.0F, "module.menu.closeAnimationSpeed.desc", "ms"
   );
   private final NumberSetting elementSwitchSpeed = new NumberSetting(
      "module.menu.elementSwitchSpeed", 250.0F, 100.0F, 500.0F, 10.0F, "module.menu.elementSwitchSpeed.desc", "ms"
   );
   private final BooleanSetting moveGui = new BooleanSetting("module.menu.moveGui", "module.menu.moveGui.desc", false);
   private boolean iM;
   private float iN;
   private float iO;
   private Screen I1lll1IIII11IllllIlll;
   private static final int __avt = __aetherealVaultGate();

   public void lI11II1lI11llI1I1lIIl(float var1, float var2) {
      this.iN = var1;
      this.iO = var2;
      this.iM = true;
   }

   public long lII111111lI1lI11l1111lI1() {
      return (long)this.elementSwitchSpeed.IlIIl1IIl1IlI1IIl1Il1();
   }

   @EventTarget(3)
   public void onRenderScreen(RenderScreenEvent var1) {
      Animation var2 = var1.II1IlI1l11I1llI11IllI1lI1l();
      if (this.I1lll1IIII11IllllIlll != null) {
         this.I1lll1IIII11IllllIlll.render(var2, 0, 0, GC.getRenderTickCounter().getTickProgress(false));
         Il1III11llIlIlIl1l1IlI1IIlI.flush();
         II1Il11l111II11IIl.l1I1IlllIlI().l1l1I1I1II1Il1l1lI().IllI1l1l1(var2);
      }

      II1Il11l111II11IIl.l1I1IlllIlI().lIll1Il1lll111l11l1I1llllI().renderTop(var2, var2.getMouseX(), var2.getMouseY());
      if (II1Il11l111II11IIl.l1I1IlllIlI().lIll1Il1lll111l11l1I1llllI().isFinish()) {
         if (this.I1lll1IIII11IllllIlll instanceof BotControlScreen) {
            Screen var3 = this.I1lll1IIII11IllllIlll;
            this.I1lll1IIII11IllllIlll = null;
            if (GC.currentScreen != II1Il11l111II11IIl.l1I1IlllIlI().lIll1Il1lll111l11l1I1llllI() && GC.currentScreen != null) {
               var3.removed();
            } else {
               GC.setScreen(var3);
            }
         }

         this.toggle();
      }
   }

   public boolean lI11l1Il1l1llllIlIll() {
      return false;
   }

   private static int __aetherealVaultGate() {
      return 23070;
   }

   @Override
   public void onEnable() {
      if (__avt == 23070) {
         if (GC.mouse == null) {
            this.setEnabled(false);
         } else {
            this.I1lll1IIII11IllllIlll = GC.currentScreen;
            if (GC.currentScreen != II1Il11l111II11IIl.l1I1IlllIlI().lIll1Il1lll111l11l1I1llllI()) {
               NLMenuScreen var1 = II1Il11l111II11IIl.l1I1IlllIlI().lIll1Il1lll111l11l1I1llllI();
               var1.initialize();
               boolean var2 = this.I1lll1IIII11IllllIlll instanceof BotControlScreen;
               var1.getGuiModulePanel().setBotOnly(var2);
               if (var2) {
                  var1.resetSearch();
                  var1.setType(NLMenuScreen.ElementsType.CATEGORY);
                  var1.getGuiModulePanel().setBotContext(((BotControlScreen)this.I1lll1IIII11IllllIlll).getBotName());
                  var1.getGuiModulePanel().forceCategory(ModuleCategory.PLAYER);
               }

               GC.setScreen(var1);
               II1Il11l111II11IIl.l1I1IlllIlI()
                  .Animation()
                  .II1Il11l111II11IIl(II1Il11l111II11IIl.l1I1IlllIlI().Animation().l1l11lll1llll11lI1ll11);
               super.onEnable();
            }
         }
      } else {
         throw new IllegalStateException();
      }
   }

   public List<Setting> lI11l1Il1l1llllIlIll_R1() {
      return List.of(this.animation, this.closeAnimationSpeed, this.elementSwitchSpeed);
   }

   public boolean l1II1I1I1lII1lIllllIlI() {
      return this.moveGui.isEnabled();
   }

   public float ll1I1II1Il(float var1) {
      return this.iM ? this.iN : var1;
   }

   private Menu() {
      this.setKeyCode(344);
   }

   @Override
   public JsonObject save() {
      JsonObject var1 = super.save();
      JsonObject var2 = new JsonObject();
      var2.addProperty("saved", this.iM);
      var2.addProperty("x", this.iN);
      var2.addProperty("y", this.iO);
      var1.add("GuiPosition", var2);
      return var1;
   }

   public float ClientTickEvent(float var1) {
      return this.iM ? this.iO : var1;
   }

   public long IlllIIlI111IIlll1II1I1lll1l1I1() {
      return (long)this.closeAnimationSpeed.IlIIl1IIl1IlI1IIl1Il1();
   }

   @Override
   public void load(JsonObject var1) {
      super.load(var1);
      if (var1 != null && var1.has("GuiPosition") && var1.get("GuiPosition").isJsonObject()) {
         JsonObject var2 = var1.getAsJsonObject("GuiPosition");
         if (var2.has("saved")) {
            this.iM = var2.get("saved").getAsBoolean();
         }

         if (var2.has("x")) {
            this.iN = var2.get("x").getAsFloat();
         }

         if (var2.has("y")) {
            this.iO = var2.get("y").getAsFloat();
         }
      }
   }

   @Override
   public void setKeyCode(int var1) {
      if (var1 != -1) {
         super.setKeyCode(var1);
      }
   }

   public long I1ll1lI111IIll1ll1I1lll111111l() {
      return (long)this.elementSwitchSpeed.IlIIl1IIl1IlI1IIl1Il1();
   }

   public List<Setting> IllIl1l111I11l11Il() {
      return List.of(this.moveGui);
   }

   public boolean lIIl11II11lIl1() {
      return this.animation.lI1IlIl1I11II111l11l(1);
   }

   @Override
   public void onDisable() {
      if (__avt == 23070) {
         if (GC.currentScreen == II1Il11l111II11IIl.l1I1IlllIlI().lIll1Il1lll111l11l1I1llllI()) {
            this.setEnabled(true);
         } else {
            super.onDisable();
         }
      } else {
         throw new IllegalStateException();
      }
   }
}
