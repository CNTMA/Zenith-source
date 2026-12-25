package org.zenith.client.modules.impl.player;

import com.darkmagician6.eventapi.EventTarget;
import org.zenith.ModuleInfo;
import org.zenith.ModuleCategory;
import org.zenith.KeybindSetting;
import org.zenith.Module;
import org.zenith.KeyEvent;
import org.zenith.RenderScreenEvent;
import org.zenith.client.screens.bot.BotScreen;
import project.weye.metadata.Allow2Generation;
import project.weye.metadata.Allow2Generation.GenerationLevel;

@ModuleInfo(name = "Bot", category = ModuleCategory.PLAYER, description = "module.bot.description", ll111IlI111lllIIIlIl = true)
@Allow2Generation(level = GenerationLevel.FAST)
public final class Bot extends Module {
   public static final Bot ll111l111l1IIIll11I1I = new Bot();
   private final KeybindSetting openGui = new KeybindSetting("module.bot.openGui", 345);
   private static final int __avt = __aetherealVaultGate();

   @EventTarget
   public void onKey(KeyEvent var1) {
      if (__avt == 23070) {
         if (var1.l1IIIIl1lII1IlIIIll1(this.openGui.getKeyCode())) {
            this.l1IIlll11ll1II1IlII11IlI1();
         }
      } else {
         throw new IllegalStateException();
      }
   }

   private void l1IIlll11ll1II1IlII11IlI1() {
      if (__avt == 23070) {
         if (!(GC.currentScreen instanceof BotScreen)) {
            GC.setScreen(new BotScreen());
            org.zenith.II1Il11l111II11IIl.l1I1IlllIlI()
               .Animation()
               .II1Il11l111II11IIl(org.zenith.II1Il11l111II11IIl.l1I1IlllIlI().Animation().l1l11lll1llll11lI1ll11);
         }
      } else {
         throw new IllegalStateException();
      }
   }

   private static int __aetherealVaultGate() {
      return 23070;
   }

   @EventTarget(3)
   public void onRenderScreen(RenderScreenEvent var1) {
      if (GC.currentScreen instanceof BotScreen var2) {
         var2.renderTop(var1.II1IlI1l11I1llI11IllI1lI1l(), var1.II1IlI1l11I1llI11IllI1lI1l().getMouseX(), var1.II1IlI1l11I1llI11IllI1lI1l().getMouseY());
      }
   }
}
