package org.zenith.base.comand.impl;

import com.mojang.brigadier.builder.LiteralArgumentBuilder;
import net.minecraft.command.CommandSource;
import org.zenith.I11IlIlI1II111IIIlIIlI1l;
import org.zenith.WProf;
import org.zenith.base.comand.api.CommandAbstract;

public class WprofCommand extends CommandAbstract {
   private static final int __avt = 23070;

   private static int __aetherealVaultGate() {
      return 23070;
   }

   private int set(boolean var1) {
      if (__avt == 23070) {
         WProf.setEnabled(var1);
         I11IlIlI1II111IIIlIIlI1l.II1Il11l111II11IIl(
            I11IlIlI1II111IIIlIIlI1l.II1Il11l111II11IIl.vV, "Замер погоды " + (var1 ? "включён: строки [WPROF] в логе раз в 3 с" : "выключен")
         );
         return 1;
      } else {
         throw new IllegalStateException();
      }
   }

   @Override
   public void execute(LiteralArgumentBuilder<CommandSource> var1) {
      if (__avt == 23070) {
         var1.executes(var1x -> this.set(!WProf.enabled));
         var1.then(literal("on").executes(var1x -> this.set(true)));
         var1.then(literal("off").executes(var1x -> this.set(false)));
      } else {
         throw new IllegalStateException();
      }
   }

   public WprofCommand() {
      super("wprof");
   }
}
