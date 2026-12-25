package org.zenith.base.comand.impl;

import com.mojang.brigadier.builder.LiteralArgumentBuilder;
import java.util.List;
import net.minecraft.command.CommandSource;
import net.minecraft.text.MutableText;
import net.minecraft.text.Style;
import net.minecraft.text.Text;
import org.zenith.Color;
import org.zenith.I11IlIlI1II111IIIlIIlI1l;
import org.zenith.I1llIl11Il;
import org.zenith.II1Il11l111II11IIl;
import org.zenith.KeybindSetting;
import org.zenith.Module;
import org.zenith.base.comand.api.CommandAbstract;
import org.zenith.client.screens.nlgui.style.ZenithStyle;

public class BindsCommand extends CommandAbstract {
   private static final int __avt = 23070;

   @Override
   public void execute(LiteralArgumentBuilder<CommandSource> var1) {
      if (__avt == 23070) {
         var1.executes(var1x -> {
            this.sendHelp();
            return 1;
         });
         var1.then(
            literal("list")
               .executes(
                  var1x -> {
                     boolean var2 = false;
                     int var3 = 0;

                     for (Module var5 : II1Il11l111II11IIl.l1I1IlllIlI().l1IIl11lI().l111lll1lIlIIIIll1Il1IlIl1()) {
                        List var6 = var5.getSettings()
                           .stream()
                           .filter(var0 -> var0 instanceof KeybindSetting)
                           .map(var0 -> (KeybindSetting)var0)
                           .filter(var1xx -> this.isBound(var1xx.getKeyCode()))
                           .toList();
                        boolean var7 = this.isBound(var5.getKeyCode());
                        if (var7 || !var6.isEmpty()) {
                           if (!var2) {
                              this.sendTitle("Назначенные бинды");
                              var2 = true;
                           }

                           if (var7) {
                              this.sendBindLine(var5.getName(), I1llIl11Il.lI1lIIlIIll1(var5.getKeyCode(), var5.getKeyModifiers()), false);
                              var3++;
                           } else {
                              this.sendModuleLine(var5.getName());
                           }

                           for (KeybindSetting var9 : var6) {
                              this.sendBindLine(var9.getName(), I1llIl11Il.IIlI1I11II1l1l11Il(var9.getKeyCode()), true);
                              var3++;
                           }
                        }
                     }

                     if (!var2) {
                        I11IlIlI1II111IIIlIIlI1l.lI1Il1ll1l1l11III("Список биндов пуст!");
                     } else {
                        this.sendFooter("Всего биндов: " + var3);
                     }

                     return 1;
                  }
               )
         );
         var1.then(literal("clear").executes(var1x -> {
            int var2 = this.clearBinds();
            if (var2 == 0) {
               I11IlIlI1II111IIIlIIlI1l.lI1Il1ll1l1l11III("Бинды уже пусты!");
            } else {
               this.sendTitle("Бинды очищены");
               this.sendFooter("Сброшено биндов: " + var2);
            }

            return 1;
         }));
         var1.then(literal("help").executes(var1x -> {
            this.sendHelp();
            return 1;
         }));
      } else {
         throw new IllegalStateException();
      }
   }

   public BindsCommand() {
      super("binds");
   }

   private int clearBinds() {
      int var1 = 0;

      for (Module var3 : II1Il11l111II11IIl.l1I1IlllIlI().l1IIl11lI().l111lll1lIlIIIIll1Il1IlIl1()) {
         if (this.isBound(var3.getKeyCode())) {
            var3.setKeyCode(I1llIl11Il.Ql.Qn);
            var1++;
         }

         for (KeybindSetting var5 : this.getKeySettings(var3)) {
            if (this.isBound(var5.getKeyCode())) {
               var5.setKeyCode(I1llIl11Il.Ql.Qn);
               var1++;
            }
         }
      }

      return var1;
   }

   private void sendFooter(String var1) {
      ZenithStyle var2 = II1Il11l111II11IIl.l1I1IlllIlI().MojangApi().getCurrentStyle();
      this.sendStyled(this.part(var1, var2.getTextSecondary().lI11lIl11Il11111llll(), false));
   }

   private MutableText buildPrefix() {
      ZenithStyle var1 = II1Il11l111II11IIl.l1I1IlllIlI().MojangApi().getCurrentStyle();
      return Text.empty()
         .append(this.part("[ ", var1.getTextSecondary().lI11lIl11Il11111llll(), false))
         .append(this.part("Zenith", var1.getPrimaryColor().lI11lIl11Il11111llll(), true))
         .append(this.part(" ]", var1.getTextSecondary().lI11lIl11Il11111llll(), false));
   }

   private void sendModuleLine(String var1) {
      ZenithStyle var2 = II1Il11l111II11IIl.l1I1IlllIlI().MojangApi().getCurrentStyle();
      this.sendStyled(this.part(var1, var2.getTextEnable().lI11lIl11Il11111llll(), true));
   }

   private void sendTitle(String var1) {
      ZenithStyle var2 = II1Il11l111II11IIl.l1I1IlllIlI().MojangApi().getCurrentStyle();
      this.sendStyled(this.part(var1, var2.getPrimaryColor().lI11lIl11Il11111llll(), true));
   }

   private void sendBindLine(String var1, String var2, boolean var3) {
      ZenithStyle var4 = II1Il11l111II11IIl.l1I1IlllIlI().MojangApi().getCurrentStyle();
      MutableText var5 = Text.empty();
      if (var3) {
         var5.append(this.part("  - ", var4.getTextSecondary().lI11lIl11Il11111llll(), false));
      }

      var5.append(this.part(var1, var3 ? var4.getTextSecondary().lI11lIl11Il11111llll() : var4.getTextEnable().lI11lIl11Il11111llll(), !var3))
         .append(this.part(" -> ", var4.getTextSecondary().lI11lIl11Il11111llll(), false))
         .append(this.part(var2, var4.getPrimaryColor().lI11lIl11Il11111llll(), true));
      this.sendStyled(var5);
   }

   private List<KeybindSetting> getKeySettings(Module var1) {
      return var1.getSettings().stream().filter(var0 -> var0 instanceof KeybindSetting).map(var0 -> (KeybindSetting)var0).toList();
   }

   private void sendDescription() {
      ZenithStyle var1 = II1Il11l111II11IIl.l1I1IlllIlI().MojangApi().getCurrentStyle();
      this.sendStyled(
         this.part("Показывает назначенные клавиши модулей и KeySetting, а также может очистить их.", var1.getTextEnable().lI11lIl11Il11111llll(), false)
      );
   }

   private void sendStyled(MutableText var1) {
      if (GC.player != null) {
         GC.player.sendMessage(this.buildPrefix().append(Text.literal(" ")).append(var1), false);
      }
   }

   private MutableText part(String var1, Color var2, boolean var3) {
      return Text.literal(var1).setStyle(Style.EMPTY.withColor(var2.II11IllIIll1Ill1llIIlllIlI()).withBold(var3));
   }

   private void sendUsage(String var1, String var2) {
      ZenithStyle var3 = II1Il11l111II11IIl.l1I1IlllIlI().MojangApi().getCurrentStyle();
      MutableText var4 = Text.empty()
         .append(this.part(var1, var3.getPrimaryColor().lI11lIl11Il11111llll(), true))
         .append(this.part(" - ", var3.getTextSecondary().lI11lIl11Il11111llll(), false))
         .append(this.part(var2, var3.getTextEnable().lI11lIl11Il11111llll(), false));
      this.sendStyled(var4);
   }

   private void sendHelp() {
      this.sendTitle("Binds");
      this.sendDescription();
      this.sendUsage(".binds list", "вывести все назначенные бинды");
      this.sendUsage(".binds clear", "очистить все бинды");
   }

   private boolean isBound(int var1) {
      if (__avt != 23070) {
         throw new IllegalStateException();
      } else {
         return var1 != I1llIl11Il.Ql.Qn && !I1llIl11Il.IIlI1I11II1l1l11Il(var1).isEmpty();
      }
   }

   private static int __aetherealVaultGate() {
      return 23070;
   }
}
