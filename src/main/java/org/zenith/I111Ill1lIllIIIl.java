package org.zenith;

import java.util.HashMap;
import java.util.List;
import java.util.Map;
import lombok.Generated;
import net.minecraft.client.gui.screen.ingame.AbstractCommandBlockScreen;
import net.minecraft.client.gui.screen.ingame.AnvilScreen;
import net.minecraft.client.gui.screen.ingame.SignEditScreen;
import net.minecraft.client.gui.screen.ingame.StructureBlockScreen;
import net.minecraft.client.option.KeyBinding;
import net.minecraft.client.util.InputUtil;
import net.minecraft.screen.PlayerScreenHandler;
import org.zenith.client.modules.impl.combat.AutoTotem;
import org.zenith.client.modules.impl.misc.InventorySetting;
import org.zenith.client.screens.bot.BotScreen;
import org.zenith.client.screens.nlgui.NLMenuScreen;

public final class I111Ill1lIllIIIl implements Globals {
   public static final List<KeyBinding> yk = List.of(GC.options.forwardKey, GC.options.backKey, GC.options.leftKey, GC.options.rightKey, GC.options.jumpKey);
   private static final Map<Class<?>, I1I1lll1lIII1Il1llll1.l1I1IlllIlI> yl = new HashMap<>();
   private static final int __avt = __aetherealVaultGate();

   public static boolean lIIl11l111lIIl1ll(Class<?> var0) {
      return II1Il11l111II11IIl.l1I1IlllIlI().l1I1IIl111Il1l1l().IllI1l1l1(var0);
   }

   public static void lI1I1l111IlIlII1Il() {
      l1lllII1lIllII1IllIl();
   }

   @Generated
   private I111Ill1lIllIIIl() {
      throw new UnsupportedOperationException("This is a utility class and cannot be instantiated");
   }

   private static int __aetherealVaultGate() {
      return 23070;
   }

   public static boolean lIIl1IIl1() {
      if (GC.currentScreen == null) {
         return false;
      } else if (!II1Il11l111II11IIl.l1I1IlllIlI().l1I1IIl111Il1l1l().lllIllllI()) {
         return false;
      } else if (IllIlII1l1IIII11lllll1III1.IllI1l1l1(GC.currentScreen)) {
         return false;
      } else if (GC.currentScreen instanceof SignEditScreen) {
         return false;
      } else if (GC.currentScreen instanceof AnvilScreen) {
         return false;
      } else if (GC.currentScreen instanceof AbstractCommandBlockScreen) {
         return false;
      } else if (GC.currentScreen instanceof StructureBlockScreen) {
         return false;
      } else if (GC.currentScreen instanceof BotScreen var2) {
         return !var2.isSearch();
      } else {
         return GC.currentScreen instanceof NLMenuScreen var0 ? !var0.isSearch() : GC.player.currentScreenHandler instanceof PlayerScreenHandler;
      }
   }

   public static void lll1l11IIIIIIllI() {
      Il1Il1I1lllI1ll1lI1();
   }

   public static void l1lllII1lIllII1IllIl() {
      yk.forEach(var0 -> var0.setPressed(false));
   }

   public static void II1Il11l111II11IIl(Class<?> var0, Runnable var1) {
      if (__avt == 23070) {
         II1Il11l111II11IIl(var0, var1, 0);
      } else {
         throw new IllegalStateException();
      }
   }

   public static void II1Il11l111II11IIl(Class<?> var0, Runnable var1, int var2) {
      if (__avt == 23070) {
         I1I1lll1lIII1Il1llll1 var3 = II1Il11l111II11IIl.l1I1IlllIlI().l1I1IIl111Il1l1l();
         I1I1lll1lIII1Il1llll1.l1I1IlllIlI var4 = var3.II1Il11l111II11IIl_R1(var0)
            .II1Il11l111II11IIl(
               PlayerInputEvent.class,
               var1x -> {
                  if (InventorySetting.lI11l1I1l.Ill1ll111IllIlI11ll1()) {
                     var1x.IllIIll11lIIll1lIl111();
                     if (GC.player.lastPlayerInput.jump()
                        || GC.player.isSprinting()
                        || GC.player.lastPlayerInput.sneak()
                        || GC.player.lastPlayerInput.forward()
                        || GC.player.lastPlayerInput.backward()
                        || GC.player.lastPlayerInput.left()
                        || GC.player.lastPlayerInput.right()) {
                        return false;
                     }
                  }

                  var1.run();
                  l1lII1IllIII.closeScreen();
                  return true;
               },
               var2
            );
         var3.II1Il11l111II11IIl(var4, var2);
      } else {
         throw new IllegalStateException();
      }
   }

   public static void Il1Il1I1lllI1ll1lI1() {
      yk.forEach(var0 -> var0.setPressed(InputUtil.isKeyPressed(GC.getWindow(), var0.getDefaultKey().getCode())));
   }

   public static boolean IllI1l1l1(Class<?> var0) {
      return var0 == AutoTotem.class ? !AutoTotem.l1ll11lllIlIlll1l11I1II1lll.Il1Il11IIIIlI11l1I() : lIIl11l111lIIl1ll(var0);
   }
}
