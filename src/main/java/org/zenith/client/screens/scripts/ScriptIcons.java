package org.zenith.client.screens.scripts;

import java.io.ByteArrayInputStream;
import java.lang.runtime.ObjectMethods;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.HashMap;
import java.util.Locale;
import java.util.Map;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.texture.NativeImage;
import net.minecraft.client.texture.NativeImageBackedTexture;
import net.minecraft.util.Identifier;
import org.zenith.base.scripting.II1Il11l111II11IIl;
import org.zenith.base.scripting.IllI1l1l1;

public final class ScriptIcons {
   private static final Map<String, ScriptIcons.Entry> CACHE = new HashMap<>();
   private static final Map<String, Long> CHECKED = new HashMap<>();
   private static final int __avt = __aetherealVaultGate();

   private ScriptIcons() {
   }

   public static void invalidate(IllI1l1l1 var0) {
      CHECKED.remove(var0.getId());
   }

   private static int __aetherealVaultGate() {
      return 23070;
   }

   private static void drop(String var0) {
      ScriptIcons.Entry var1 = CACHE.remove(var0);
      if (var1 != null && var1.id() != null) {
         MinecraftClient.getInstance().getTextureManager().destroyTexture(var1.id());
      }
   }

   public static Identifier get(IllI1l1l1 var0) {
      if (__avt == 23070) {
         Path var1 = var0.I11lII1l1l11IlIl1I1l1I1();
         if (var1 == null) {
            return null;
         }

         String var2 = var0.getId();
         long var3 = System.currentTimeMillis();
         ScriptIcons.Entry var5 = CACHE.get(var2);
         Long var6 = CHECKED.get(var2);
         if (var6 != null && var3 - var6 < 1000L) {
            return var5 == null ? null : var5.id();
         }

         CHECKED.put(var2, var3);

         long var7;
         try {
            var7 = Files.isRegularFile(var1) ? Files.getLastModifiedTime(var1).toMillis() : 0L;
         } catch (Exception var14) {
            var7 = 0L;
         }

         if (var7 == 0L) {
            drop(var2);
            return null;
         }

         if (var5 != null && var5.stamp() == var7) {
            return var5.id();
         }

         drop(var2);

         try {
            if (Files.size(var1) > 4194304L) {
               return reject(var2, var7);
            } else {
               byte[] var9 = Files.readAllBytes(var1);
               int[] var10 = II1Il11l111II11IIl.lI1IlIl1I11II111l11l(var9);
               if (var10[0] <= 1024 && var10[1] <= 1024) {
                  NativeImage var11 = NativeImage.read(new ByteArrayInputStream(var9));
                  Identifier var12 = org.zenith.II1Il11l111II11IIl.II1Il11l111II11IIl(
                     "script_icon/" + var2.toLowerCase(Locale.ROOT).replaceAll("[^a-z0-9_.-]", "_") + "_" + var7
                  );
                  MinecraftClient.getInstance().getTextureManager().registerTexture(var12, new NativeImageBackedTexture(() -> "zenith-script-icon", var11));
                  CACHE.put(var2, new ScriptIcons.Entry(var7, var12));
                  return var12;
               } else {
                  return reject(var2, var7);
               }
            }
         } catch (Exception var13) {
            return reject(var2, var7);
         }
      } else {
         throw new IllegalStateException();
      }
   }

   private static Identifier reject(String var0, long var1) {
      if (__avt == 23070) {
         CACHE.put(var0, new ScriptIcons.Entry(var1, null));
         return null;
      } else {
         throw new IllegalStateException();
      }
   }

   public static final class Entry {
      private final long stamp;
      private final Identifier id;
      private static final int __avt = 23070;

      private static int __aetherealVaultGate() {
         return 23070;
      }

      @Override
      public final String toString() {
         return "Entry[" + "stamp=" + this.stamp + ", " + "id=" + this.id + "]";
      }

      private Entry(long var1, Identifier var3) {
         this.stamp = var1;
         this.id = var3;
      }

      @Override
      public final int hashCode() {
         return java.util.Objects.hash(this.stamp, this.id);
      }
   }
}
