package org.zenith.base.comand.impl;

import com.mojang.brigadier.builder.LiteralArgumentBuilder;
import java.io.File;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;
import net.minecraft.command.CommandSource;
import org.zenith.I11IlIlI1II111IIIlIIlI1l;
import org.zenith.II1Il11l111II11IIl;
import org.zenith.base.comand.api.CommandAbstract;
import org.zenith.base.comand.impl.args.NeuroArgumentType;

public class NeuroCommand extends CommandAbstract {
   public static final File neuroDirectory = new File(II1Il11l111II11IIl.lIIl11l111lIIl1ll, "neuro");
   private static final int __avt = __aetherealVaultGate();

   public static List<String> neuroNames() {
      if (__avt == 23070) {
         if (!ensureNeuroDirectory()) {
            return new ArrayList<>();
         }

         File[] var0 = neuroDirectory.listFiles();
         ArrayList var1 = new ArrayList();
         if (var0 != null) {
            for (File var5 : var0) {
               if (var5.isFile()) {
                  var1.add(var5.getName());
               }
            }
         }

         var1.sort(String.CASE_INSENSITIVE_ORDER);
         return var1;
      } else {
         throw new IllegalStateException();
      }
   }

   private static int __aetherealVaultGate() {
      return 23070;
   }

   @Override
   public void execute(LiteralArgumentBuilder<CommandSource> var1) {
      if (__avt == 23070) {
         var1.then(literal("load").then(arg("name", NeuroArgumentType.create()).executes(var0 -> {
            String var1x = (String)var0.getArgument("name", String.class);
            File var2 = findNeuroFile(var1x);
            if (var2 == null) {
               I11IlIlI1II111IIIlIIlI1l.II1Il11l111II11IIl(I11IlIlI1II111IIIlIIlI1l.II1Il11l111II11IIl.vT, "Файл нейромодели не найден");
               return 1;
            }

            try {
               II1Il11l111II11IIl.l1I1IlllIlI().NbtItemFilter().IllI1l1l1(var2);
               I11IlIlI1II111IIIlIIlI1l.II1Il11l111II11IIl(I11IlIlI1II111IIIlIIlI1l.II1Il11l111II11IIl.vV, "Нейромодель загружена: " + var2.getName());
            } catch (IOException var4) {
               I11IlIlI1II111IIIlIIlI1l.II1Il11l111II11IIl(I11IlIlI1II111IIIlIIlI1l.II1Il11l111II11IIl.vT, "Ошибка при загрузке нейромодели");
            }

            return 1;
         })));
         var1.then(literal("dir").executes(var0 -> {
            if (!ensureNeuroDirectory()) {
               I11IlIlI1II111IIIlIIlI1l.II1Il11l111II11IIl(I11IlIlI1II111IIIlIIlI1l.II1Il11l111II11IIl.vT, "Ошибка при создании папки нейромоделей");
               return 1;
            }

            try {
               Runtime.getRuntime().exec(new String[]{"explorer", neuroDirectory.getAbsolutePath()});
            } catch (IOException var2) {
               I11IlIlI1II111IIIlIIlI1l.II1Il11l111II11IIl(I11IlIlI1II111IIIlIIlI1l.II1Il11l111II11IIl.vT, "Ошибка при открытии папки нейромоделей");
            }

            return 1;
         }));
      } else {
         throw new IllegalStateException();
      }
   }

   private static boolean ensureNeuroDirectory() {
      return neuroDirectory.isDirectory() || !neuroDirectory.exists() && neuroDirectory.mkdirs();
   }

   private static File findNeuroFile(String var0) {
      if (var0 != null && !var0.isBlank()) {
         try {
            File var1 = neuroDirectory.getCanonicalFile();
            File var2 = new File(var1, var0).getCanonicalFile();
            return var2.toPath().startsWith(var1.toPath()) && var2.isFile() ? var2 : null;
         } catch (IOException var3) {
            return null;
         }
      } else {
         return null;
      }
   }

   public NeuroCommand() {
      super("neuro");
      ensureNeuroDirectory();
   }
}
