package org.zenith.base.comand.impl;

import com.mojang.brigadier.arguments.IntegerArgumentType;
import com.mojang.brigadier.builder.LiteralArgumentBuilder;
import java.util.List;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.network.ClientPlayerEntity;
import net.minecraft.command.CommandSource;
import org.zenith.I11Il11Il11Il1ll1ll1;
import org.zenith.I11IlIlI1II111IIIlIIlI1l;
import org.zenith.I11ll11IlIllI1II1Il11;
import org.zenith.IIIIII11l1IIl1l11lI1l1ll;
import org.zenith.IlI1IlI1lIIlll1;
import org.zenith.ll1I11lIl1lI1lll1;
import org.zenith.lllIl1Ill1lll1llllIlII;
import org.zenith.base.comand.api.CommandAbstract;

public class SnowCommand extends CommandAbstract {
   private static final I11ll11IlIllI1II1Il11 VOXELS = new I11ll11IlIllI1II1Il11();
   private static final int __avt = __aetherealVaultGate();

   public static I11ll11IlIllI1II1Il11 voxels() {
      if (__avt == 23070) {
         return VOXELS;
      } else {
         throw new IllegalStateException();
      }
   }

   private void check() {
      List var1 = ll1I11lIl1lI1lll1.II1Il11l111II11IIl(VOXELS);
      if (var1.isEmpty()) {
         I11IlIlI1II111IIIlIIlI1l.II1Il11l111II11IIl(I11IlIlI1II111IIIlIIlI1l.II1Il11l111II11IIl.vV, "Снег: проверка пройдена, ошибок нет");
      } else {
         I11IlIlI1II111IIIlIIlI1l.II1Il11l111II11IIl(I11IlIlI1II111IIIlIIlI1l.II1Il11l111II11IIl.vT, "Снег: найдено проблем — " + var1.size());

         for (String var3 : var1) {
            I11IlIlI1II111IIIlIIlI1l.II1Il11l111II11IIl(I11IlIlI1II111IIIlIIlI1l.II1Il11l111II11IIl.vT, "  " + var3);
         }
      }
   }

   private int fill(int var1) {
      ClientPlayerEntity var2 = MinecraftClient.getInstance().player;
      if (var2 != null && var2.getEntityWorld() != null) {
         VOXELS.clear();
         long var3 = System.nanoTime();
         I11Il11Il11Il1ll1ll1.II1Il11l111II11IIl var5 = I11Il11Il11Il1ll1ll1.II1Il11l111II11IIl(
            var2.getEntityWorld(), VOXELS, var2.getBlockX(), var2.getBlockY(), var2.getBlockZ(), var1, 0.35F
         );
         long var6 = (System.nanoTime() - var3) / 1000L;
         I11IlIlI1II111IIIlIIlI1l.II1Il11l111II11IIl(I11IlIlI1II111IIIlIIlI1l.II1Il11l111II11IIl.vV, "Снег: " + var5 + ", за " + var6 + " мкс");
         this.stats();
         return 1;
      } else {
         I11IlIlI1II111IIIlIIlI1l.II1Il11l111II11IIl(I11IlIlI1II111IIIlIIlI1l.II1Il11l111II11IIl.vT, "Снег: нет мира");
         return 1;
      }
   }

   @Override
   public void execute(LiteralArgumentBuilder<CommandSource> var1) {
      if (__avt == 23070) {
         var1.executes(
            var0 -> {
               I11IlIlI1II111IIIlIIlI1l.II1Il11l111II11IIl(
                  I11IlIlI1II111IIIlIIlI1l.II1Il11l111II11IIl.vV, "snow fill [радиус] | snow stats | snow check | snow clear"
               );
               return 1;
            }
         );
         var1.then(
            ((LiteralArgumentBuilder)literal("fill").executes(var1x -> this.fill(24)))
               .then(arg("radius", IntegerArgumentType.integer(1, 64)).executes(var1x -> this.fill(IntegerArgumentType.getInteger(var1x, "radius"))))
         );
         var1.then(literal("stats").executes(var1x -> {
            this.stats();
            return 1;
         }));
         var1.then(literal("check").executes(var1x -> {
            this.check();
            return 1;
         }));
         var1.then(
            ((LiteralArgumentBuilder)literal("mesh").executes(var1x -> this.mesh(24)))
               .then(arg("radius", IntegerArgumentType.integer(1, 64)).executes(var1x -> this.mesh(IntegerArgumentType.getInteger(var1x, "radius"))))
         );
         var1.then(
            literal("show")
               .executes(
                  var0 -> {
                     boolean var1x = !IIIIII11l1IIl1l11lI1l1ll.isEnabled();
                     IIIIII11l1IIl1l11lI1l1ll.setVisible(var1x);
                     I11IlIlI1II111IIIlIIlI1l.II1Il11l111II11IIl(
                        I11IlIlI1II111IIIlIIlI1l.II1Il11l111II11IIl.vV,
                        "Снег: отладочная отрисовка "
                           + (!var1x ? "выключена" : (IIIIII11l1IIl1l11lI1l1ll.isVisible() ? "включена" : "включена, но меша нет — соберите его командой mesh"))
                     );
                     return 1;
                  }
               )
         );
         var1.then(
            literal("shader")
               .executes(
                  var0 -> {
                     I11IlIlI1II111IIIlIIlI1l.II1Il11l111II11IIl(
                        I11IlIlI1II111IIIlIIlI1l.II1Il11l111II11IIl.vV,
                        IlI1IlI1lIIlll1.I1l1I111Il1l1111IIl1Il()
                           ? "Снег: шейдер загружен, слой идёт через него"
                           : "Снег: шейдер НЕ загружен (" + IlI1IlI1lIIlll1.lI11lI111III1ll1I1111llII1l1I() + ")"
                     );
                     return 1;
                  }
               )
         );
         var1.then(
            literal("screen")
               .executes(
                  var0 -> {
                     boolean var1x = IlI1IlI1lIIlll1.Il1IIlIIll1IlI1ll1();
                     I11IlIlI1II111IIIlIIlI1l.II1Il11l111II11IIl(
                        I11IlIlI1II111IIIlIIlI1l.II1Il11l111II11IIl.vV, "Снег: экранный слой " + (var1x ? "включён" : "выключен")
                     );
                     return 1;
                  }
               )
         );
         var1.then(literal("clear").executes(var0 -> {
            VOXELS.clear();
            I11IlIlI1II111IIIlIIlI1l.II1Il11l111II11IIl(I11IlIlI1II111IIIlIIlI1l.II1Il11l111II11IIl.vV, "Снег: хранилище очищено");
            return 1;
         }));
      } else {
         throw new IllegalStateException();
      }
   }

   private int mesh(int var1) {
      ClientPlayerEntity var2 = MinecraftClient.getInstance().player;
      if (var2 == null) {
         I11IlIlI1II111IIIlIIlI1l.II1Il11l111II11IIl(I11IlIlI1II111IIIlIIlI1l.II1Il11l111II11IIl.vT, "Снег: нет мира");
         return 1;
      } else if (VOXELS.lII1I1llll11lI1I1l() == 0) {
         I11IlIlI1II111IIIlIIlI1l.II1Il11l111II11IIl(I11IlIlI1II111IIIlIIlI1l.II1Il11l111II11IIl.vT, "Снег: хранилище пустое, сначала snow fill");
         return 1;
      } else {
         int var3 = var1 * 2 * 4;
         int var4 = I11ll11IlIllI1II1Il11.l1lI1l11Il1lI1lII(var2.getBlockX() - var1);
         int var5 = I11ll11IlIllI1II1Il11.l1lI1l11Il1lI1lII(var2.getBlockY() - 8);
         int var6 = I11ll11IlIllI1II1Il11.l1lI1l11Il1lI1lII(var2.getBlockZ() - var1);
         byte var7 = 96;
         long var8 = System.nanoTime();
         lllIl1Ill1lll1llllIlII.II1Il11l111II11IIl var10 = lllIl1Ill1lll1llllIlII.II1Il11l111II11IIl(
            VOXELS, IIIIII11l1IIl1l11lI1l1ll.lIlIlll1I1111llI11llIII(), var4, var5, var6, var3, var7, var3
         );
         long var11 = (System.nanoTime() - var8) / 1000L;
         IIIIII11l1IIl1l11lI1l1ll.ItemFilter(var4, var5, var6);
         I11IlIlI1II111IIIlIIlI1l.II1Il11l111II11IIl(
            I11IlIlI1II111IIIlIIlI1l.II1Il11l111II11IIl.vV,
            "Снег: сетка — "
               + var10
               + ", квадратов "
               + IIIIII11l1IIl1l11lI1l1ll.lIlIlll1I1111llI11llIII().Il1IIlI11IIIIIlIl1lIIIIlI1Il()
               + ", память "
               + IIIIII11l1IIl1l11lI1l1ll.lIlIlll1I1111llI11llIII().I1IIlI1IIl11lllIllIl1l() / 1024L
               + " КБ, за "
               + var11
               + " мкс"
         );
         return 1;
      }
   }

   private static int __aetherealVaultGate() {
      return 23070;
   }

   public SnowCommand() {
      super("snow");
   }

   private void stats() {
      I11IlIlI1II111IIIlIIlI1l.II1Il11l111II11IIl(
         I11IlIlI1II111IIIlIIlI1l.II1Il11l111II11IIl.vV,
         "Снег: чанков "
            + VOXELS.lII1I1llll11lI1I1l()
            + " (однородных "
            + VOXELS.llIl1llIl1lllIII11ll1IlIlI()
            + "), вокселей "
            + VOXELS.lIl11IlI11l1l11l1lI1I111lIl1I()
            + ", память "
            + VOXELS.I1IIlI1IIl11lllIllIl1l() / 1024L
            + " КБ"
      );
   }
}
