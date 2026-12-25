package org.zenith.base.comand.impl;

import com.mojang.brigadier.arguments.IntegerArgumentType;
import com.mojang.brigadier.builder.LiteralArgumentBuilder;
import net.minecraft.command.CommandSource;
import net.minecraft.text.Text;
import net.minecraft.util.Formatting;
import org.zenith.II1Il11l111II11IIl;
import org.zenith.IIIlIl1l1IlIl;
import org.zenith.Il1II1lIlll11II1111II1;
import org.zenith.l1ll111IIIl;
import org.zenith.base.comand.api.CommandAbstract;

public class RCTCommand extends CommandAbstract implements IIIlIl1l1IlIl {
   private static final int __avt = 23070;

   public RCTCommand() {
      super("rct");
   }

   private l1ll111IIIl repository() {
      if (__avt == 23070) {
         return II1Il11l111II11IIl.l1I1IlllIlI().l1lll11l1l();
      } else {
         throw new IllegalStateException();
      }
   }

   private static int __aetherealVaultGate() {
      return 23070;
   }

   public void repository(LiteralArgumentBuilder var1) {
   }

   @Override
   public void execute(LiteralArgumentBuilder<CommandSource> var1) {
      if (__avt == 23070) {
         var1.executes(
            var1x -> {
               l1ll111IIIl var2 = this.repository();
               if (!var2.isHolyWorldHere()) {
                  Il1II1lIlll11II1111II1.l1IllIIlIIl11l1I1IlI1IIl11Il1l()
                     .II1Il11l111II11IIl("0", Text.literal(" Не работает на этом " + Formatting.RED + "сервере"));
                  return 1;
               } else if (var2.IIlIIIl1I1l111ll1IIIllII()) {
                  Il1II1lIlll11II1111II1.l1IllIIlIIl11l1I1IlI1IIl11Il1l()
                     .II1Il11l111II11IIl("️0", Text.literal(" Вы находитесь в режиме " + Formatting.RED + "пвп"));
                  return 1;
               } else {
                  var2.reconnect(var2.currentAnarchyHere());
                  return 1;
               }
            }
         );
         var1.then(
            CommandAbstract.arg("anarchy", IntegerArgumentType.integer(1, 69))
               .executes(
                  var1x -> {
                     l1ll111IIIl var2 = this.repository();
                     if (!var2.isHolyWorldHere()) {
                        Il1II1lIlll11II1111II1.l1IllIIlIIl11l1I1IlI1IIl11Il1l()
                           .II1Il11l111II11IIl("0", Text.literal(" Не работает на этом " + Formatting.RED + "сервере"));
                        return 1;
                     } else if (var2.IIlIIIl1I1l111ll1IIIllII()) {
                        Il1II1lIlll11II1111II1.l1IllIIlIIl11l1I1IlI1IIl11Il1l()
                           .II1Il11l111II11IIl("0", Text.literal(" Вы находитесь в режиме " + Formatting.RED + "пвп"));
                        return 1;
                     } else {
                        int var3 = (Integer)var1x.getArgument("anarchy", Integer.class);
                        var2.reconnect(var3);
                        return 1;
                     }
                  }
               )
         );
      } else {
         throw new IllegalStateException();
      }
   }
}
