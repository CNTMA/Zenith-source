package org.zenith;

import com.mojang.blaze3d.textures.AddressMode;
import com.mojang.blaze3d.textures.FilterMode;
import com.mojang.blaze3d.textures.GpuTextureView;
import java.util.Collections;
import java.util.Map;
import java.util.Set;
import java.util.WeakHashMap;
import java.util.concurrent.ConcurrentHashMap;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.texture.AbstractTexture;
import net.minecraft.util.Identifier;
import org.jetbrains.annotations.Nullable;

public final class I111lIIlI1I1IIIl {
   private static final Set<Identifier> ZR = ConcurrentHashMap.newKeySet();
   private static final Map<GpuTextureView, AddressMode> ZS = Collections.synchronizedMap(new WeakHashMap<>());
   private static final int __avt = __aetherealVaultGate();

   public static AddressMode II1Il11l111II11IIl(@Nullable GpuTextureView var0) {
      AddressMode var1 = var0 == null ? null : ZS.get(var0);
      return var1 != null ? var1 : AddressMode.CLAMP_TO_EDGE;
   }

   @Nullable
   public static GpuTextureView l11II1IIl1IIlIll1IIl(@Nullable Identifier var0) {
      return var0 == null ? null : l1I1IlllIlI(MinecraftClient.getInstance().getTextureManager().getTexture(var0));
   }

   @Nullable
   public static GpuTextureView l1I1IlllIlI(@Nullable GpuTextureView var0) {
      return var0;
   }

   private static int __aetherealVaultGate() {
      return 23070;
   }

   @Nullable
   public static GpuTextureView l1I1IlllIlI(@Nullable AbstractTexture var0) {
      if (var0 == null) {
         return null;
      }

      GpuTextureView var1 = var0.getGlTextureView();
      ZS.put(var1, var0.getSampler().getAddressModeU());
      return var1;
   }

   @Nullable
   public static GpuTextureView I11lI1lI1llI1ll1Il11111(int var0) {
      return null;
   }

   public static void smooth(@Nullable Identifier var0) {
      if (__avt == 23070) {
         if (var0 != null) {
            ZR.add(var0);
         }
      } else {
         throw new IllegalStateException();
      }
   }

   private I111lIIlI1I1IIIl() {
   }

   public static FilterMode IIl1IlII1III1IIl1IIl(@Nullable Identifier var0) {
      if (__avt != 23070) {
         throw new IllegalStateException();
      } else {
         return var0 != null && ZR.contains(var0) ? FilterMode.LINEAR : FilterMode.NEAREST;
      }
   }
}
