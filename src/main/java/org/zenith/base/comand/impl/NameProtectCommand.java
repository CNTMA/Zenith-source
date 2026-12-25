package org.zenith.base.comand.impl;

import com.google.gson.JsonElement;
import com.mojang.brigadier.builder.LiteralArgumentBuilder;
import com.mojang.serialization.JsonOps;
import java.util.List;
import net.minecraft.client.network.PlayerListEntry;
import net.minecraft.command.CommandSource;
import net.minecraft.text.MutableText;
import net.minecraft.text.Text;
import net.minecraft.text.TextCodecs;
import org.zenith.I11IlIlI1II111IIIlIIlI1l;
import org.zenith.I1lII1l11IIIlI;
import org.zenith.base.comand.api.CommandAbstract;
import org.zenith.base.comand.impl.args.PlayerArgumentType;
import org.zenith.client.modules.impl.misc.NameProtect;
import org.zenith.client.modules.impl.misc.StreamerMode;

public class NameProtectCommand extends CommandAbstract {
   private static final int __avt = 23070;

   @Override
   public void execute(LiteralArgumentBuilder<CommandSource> var1) {
      if (__avt == 23070) {
         ((LiteralArgumentBuilder)var1.then(literal("parse").then(arg("player", PlayerArgumentType.createDisplayed()).executes(var0 -> {
            List var1x = GC.inGameHud.getPlayerListHud().collectPlayerEntries();
            String var2 = (String)var0.getArgument("player", String.class);

            for (int var3 = 0; var3 < var1x.size(); var3++) {
               PlayerListEntry var4 = (PlayerListEntry)var1x.get(var3);
               String var5 = var4.getProfile().name();
               String var6 = StreamerMode.IlIII1IIlIlll.ll1lI111IIIIIIIlIl11I11II(var5);
               if (var5.equals(var2) || var6.equals(var2)) {
                  Text var7 = GC.inGameHud.getPlayerListHud().getPlayerName(var4);
                  MutableText var8 = I1lII1l11IIIlI.l1lll11l1l(var7, var6);
                  if (var8.getString().isEmpty()) {
                     I11IlIlI1II111IIIlIIlI1l.lI1Il1ll1l1l11III("У данного игрока видимо нету доната");
                     return 1;
                  }

                  JsonElement var9 = (JsonElement)TextCodecs.CODEC.encodeStart(JsonOps.INSTANCE, var8).result().get();
                  NameProtect.IIIlIlIl11I1lllIIlIIIIII.II1Il11l111II11IIl(var9, var3);
               }
            }

            return 1;
         })))).executes(var0 -> {
            I11IlIlI1II111IIIlIIlI1l.lI1Il1ll1l1l11III("Использование .nameprotect parse nick и .nameprotect clear ");
            return 1;
         });
         var1.then(literal("clear").executes(var0 -> {
            if (__avt == 23070) {
               NameProtect.IIIlIlIl11I1lllIIlIIIIII.llllll111I1ll1II1II1IIlIl();
               return 1;
            } else {
               throw new IllegalStateException();
            }
         }));
      } else {
         throw new IllegalStateException();
      }
   }

   public NameProtectCommand() {
      super("nameprotect");
   }

   private static int __aetherealVaultGate() {
      return 23070;
   }
}
