package org.zenith;

import com.mojang.blaze3d.systems.RenderSystem;
import com.mojang.blaze3d.textures.AddressMode;
import com.mojang.blaze3d.textures.FilterMode;
import java.io.IOException;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Map;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import net.minecraft.client.texture.NativeImage;
import net.minecraft.client.texture.NativeImageBackedTexture;
import net.minecraft.util.Identifier;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

public final class CosmeticsAssets implements Globals {
   private static final Logger l1I1I1II11I = LoggerFactory.getLogger("Zenith/Cosmetics");
   private static final byte[] lI1IIlIIIlI1l11Il = new byte[]{-119, 80, 78, 71, 13, 10, 26, 10};
   private final Map<String, Identifier> I1llIll111l1lll111lIIII1lII = new HashMap<>();
   private final ExecutorService l1I1lll1l111II1I11 = Executors.newSingleThreadExecutor(var0 -> {
      Thread var1 = new Thread(var0, "Nexus-Cosmetics-PNG");
      var1.setDaemon(true);
      var1.setPriority(1);
      return var1;
   });
   private static final int __avt = __aetherealVaultGate();

   public int size() {
      return this.I1llIll111l1lll111lIIII1lII.size();
   }

   private void II1Il11l111II11IIl(String var1, Identifier var2, byte[] var3) {
      if (__avt == 23070) {
         NativeImage var4;
         try {
            var4 = NativeImage.read(var3);
         } catch (IOException | RuntimeException var6) {
            l1I1I1II11I.warn("Косметика: текстура {} не читается: {}", var1, var6.toString());
            return;
         }

         GC.execute(() -> this.II1Il11l111II11IIl(var1, var2, var4));
      } else {
         throw new IllegalStateException();
      }
   }

   public void PlayerTickEvent(String var1) {
      String var2 = var1 + "/";
      ArrayList var3 = new ArrayList(2);

      for (String var5 : this.I1llIll111l1lll111lIIII1lII.keySet()) {
         if (var5.equals(var1) || var5.startsWith(var2)) {
            var3.add(var5);
         }
      }

      for (String var8 : var3) {
         Identifier var6 = this.I1llIll111l1lll111lIIII1lII.remove(var8);
         if (var6 != null) {
            GC.getTextureManager().destroyTexture(var6);
         }
      }
   }

   private static boolean IIl1IlII1III1IIl1IIl(byte[] var0) {
      if (var0.length < lI1IIlIIIlI1l11Il.length) {
         return false;
      }

      for (int var1 = 0; var1 < lI1IIlIIIlI1l11Il.length; var1++) {
         if (var0[var1] != lI1IIlIIIlI1l11Il[var1]) {
            return false;
         }
      }

      return true;
   }

   private static NativeImageBackedTexture l1I1IlllIlI(NativeImage var0) {
      return new NativeImageBackedTexture(() -> "zenith", var0) {
         private static final int __avt = 0;

         private static int __aetherealVaultGate() {
            return 0;
         }

         {
            this.sampler = RenderSystem.getSamplerCache()
               .get(AddressMode.CLAMP_TO_EDGE, AddressMode.CLAMP_TO_EDGE, FilterMode.NEAREST, FilterMode.NEAREST, false);
         }
      };
   }

   public void releaseAll() {
      for (String var3 : new ArrayList<>(this.I1llIll111l1lll111lIIII1lII.keySet())) {
         this.PlayerTickEvent(var3);
      }
   }

   private static int __aetherealVaultGate() {
      return 23070;
   }

   public Identifier ll11l1I1l1II(String var1) {
      return this.I1llIll111l1lll111lIIII1lII.get(var1);
   }

   private void II1Il11l111II11IIl(String var1, Identifier var2, NativeImage var3) {
      if (!var2.equals(this.I1llIll111l1lll111lIIII1lII.get(var1))) {
         var3.close();
      } else {
         GC.getTextureManager().registerTexture(var2, l1I1IlllIlI(var3));
      }
   }

   public static String IlIlII1l1lI1I1l1III1llllI1111(String var0, String var1) {
      if (var1 != null && !var1.isBlank()) {
         StringBuilder var2 = new StringBuilder(var1.length());

         for (int var3 = 0; var3 < var1.length(); var3++) {
            char var4 = Character.toLowerCase(var1.charAt(var3));
            var2.append((var4 < 'a' || var4 > 'z') && (var4 < '0' || var4 > '9') && var4 != '_' && var4 != '.' && var4 != '-' ? '_' : var4);
         }

         return var0 + "/" + var2;
      } else {
         return var0;
      }
   }

   public Identifier l1I1IlllIlI(String var1, byte[] var2) {
      if (__avt == 23070) {
         Identifier var3 = this.I1llIll111l1lll111lIIII1lII.get(var1);
         if (var3 != null) {
            return var3;
         } else if (var2 == null || var2.length == 0) {
            return null;
         } else if (!IIl1IlII1III1IIl1IIl(var2)) {
            l1I1I1II11I.warn("Косметика: текстура {} не PNG ({} байт)", var1, var2.length);
            return null;
         } else {
            Identifier var4 = Identifier.of("zenith", "cosmetic/" + var1);
            GC.getTextureManager().registerTexture(var4, l1I1IlllIlI(new NativeImage(1, 1, true)));
            this.I1llIll111l1lll111lIIII1lII.put(var1, var4);
            this.l1I1lll1l111II1I11.execute(() -> this.II1Il11l111II11IIl(var1, var4, var2));
            return var4;
         }
      } else {
         throw new IllegalStateException();
      }
   }
}
