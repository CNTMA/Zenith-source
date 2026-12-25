package org.zenith;

import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import net.minecraft.entity.player.PlayerSkinType;
import net.minecraft.entity.player.SkinTextures;
import net.minecraft.util.Identifier;
import net.minecraft.util.AssetInfo.TextureAsset;
import net.minecraft.util.AssetInfo.TextureAssetInfo;

public final class I1IlII1l1II1lI {
   private static final Map<Integer, Integer> IIllIlll1llI11lll11l1II11lI1I = new ConcurrentHashMap<>();
   private static final Map<Integer, org.zenith.base.scripting.IllI1l1l1> III11llIII11l1IIIllI1II = new ConcurrentHashMap<>();
   private static final Map<Integer, org.zenith.base.scripting.IllI1l1l1> llllllI11lll1IIlI1III1lll1 = new ConcurrentHashMap<>();
   private static final Map<org.zenith.base.scripting.IllI1l1l1, Float> l111IIII1I1llIllI1lI = new ConcurrentHashMap<>();
   private static volatile Identifier lI1IIlI11I11l1l1II1lI11;
   private static volatile boolean l1I1l1I11III1l;
   private static volatile Identifier l11Illlll1I;
   private static volatile org.zenith.base.scripting.IllI1l1l1 lll1I1ll1111I1llIlll;
   private static volatile org.zenith.base.scripting.IllI1l1l1 lI1l11II11I1l111IlIllll;
   private static final int __avt = __aetherealVaultGate();

   public static SkinTextures II1Il11l111II11IIl(SkinTextures var0) {
      Identifier var1 = lI1IIlI11I11l1l1II1lI11;
      Identifier var2 = l11Illlll1I;
      if (var1 != null && (lll1I1ll1111I1llIlll == null || !lll1I1ll1111I1llIlll.isRunning())) {
         lI1IIlI11I11l1l1II1lI11 = null;
         var1 = null;
      }

      if (var2 != null && (lI1l11II11I1l111IlIllll == null || !lI1l11II11I1l111IlIllll.isRunning())) {
         l11Illlll1I = null;
         var2 = null;
      }

      if (var1 == null && var2 == null) {
         return var0;
      }

      Object var3 = var1 == null ? var0.body() : new TextureAssetInfo(var1, var1);
      Object var4 = var2 == null ? var0.cape() : new TextureAssetInfo(var2, var2);
      Object var5 = var2 == null ? var0.elytra() : var4;
      PlayerSkinType var6 = var1 == null ? var0.model() : (l1I1l1I11III1l ? PlayerSkinType.SLIM : PlayerSkinType.WIDE);
      return new SkinTextures((TextureAsset)var3, (TextureAsset)var4, (TextureAsset)var5, var6, var0.secure());
   }

   static void Il1II11Ill1Il11l1llIl11lIIIIl(org.zenith.base.scripting.IllI1l1l1 var0) {
      III11llIII11l1IIIllI1II.entrySet().removeIf(var1 -> {
         if (var1.getValue() == var0) {
            IIllIlll1llI11lll11l1II11lI1I.remove(var1.getKey());
            return true;
         } else {
            return false;
         }
      });
      llllllI11lll1IIlI1III1lll1.values().removeIf(var1 -> var1 == var0);
      l111IIII1I1llIllI1lI.remove(var0);
   }

   private I1IlII1l1II1lI() {
   }

   static void II1Il11l111II11IIl(org.zenith.base.scripting.IllI1l1l1 var0, Identifier var1) {
      lI1l11II11I1l111IlIllll = var1 == null ? null : var0;
      l11Illlll1I = var1;
   }

   public static boolean l1Il1I1II1IllIl1lIll1111l1lll() {
      return lI1IIlI11I11l1l1II1lI11 != null || l11Illlll1I != null;
   }

   public static boolean lIl1IllIII1lI(int var0) {
      if (__avt != 23070) {
         throw new IllegalStateException();
      } else {
         return !IIllIlll1llI11lll11l1II11lI1I.isEmpty() && IIllIlll1llI11lll11l1II11lI1I.containsKey(var0);
      }
   }

   public static boolean lIl11I1111lIll1lIll(int var0) {
      return !llllllI11lll1IIlI1III1lll1.isEmpty() && llllllI11lll1IIlI1III1lll1.containsKey(var0);
   }

   static void II1Il11l111II11IIl(org.zenith.base.scripting.IllI1l1l1 var0, int var1, boolean var2) {
      if (var2) {
         llllllI11lll1IIlI1III1lll1.put(var1, var0);
      } else {
         llllllI11lll1IIlI1III1lll1.remove(var1);
      }
   }

   public static float lI1llIlIlllIllIlIIllIll1lI11() {
      if (l111IIII1I1llIllI1lI.isEmpty()) {
         return 1.0F;
      }

      float var0 = 1.0F;

      for (float var2 : l111IIII1I1llIllI1lI.values()) {
         var0 = Math.max(var0, var2);
      }

      return var0;
   }

   public static boolean IlllIlIIlI111Il1IIlIl() {
      return I1lIlIIIII11IllIl.l1IIIlIIl11II1();
   }

   static void II1Il11l111II11IIl(org.zenith.base.scripting.IllI1l1l1 var0, Identifier var1, boolean var2) {
      lll1I1ll1111I1llIlll = var1 == null ? null : var0;
      l1I1l1I11III1l = var2;
      lI1IIlI11I11l1l1II1lI11 = var1;
   }

   static void II1Il11l111II11IIl(org.zenith.base.scripting.IllI1l1l1 var0, float var1) {
      if (var1 <= 1.001F) {
         l111IIII1I1llIllI1lI.remove(var0);
      } else {
         l111IIII1I1llIllI1lI.put(var0, Math.min(50.0F, var1));
      }
   }

   static void l11Il1Il1IIl(org.zenith.base.scripting.IllI1l1l1 var0) {
      if (lll1I1ll1111I1llIlll == var0) {
         lI1IIlI11I11l1l1II1lI11 = null;
         lll1I1ll1111I1llIlll = null;
      }

      if (lI1l11II11I1l111IlIllll == var0) {
         l11Illlll1I = null;
         lI1l11II11I1l111IlIllll = null;
      }
   }

   private static int __aetherealVaultGate() {
      return 23070;
   }

   static void II1Il11l111II11IIl(org.zenith.base.scripting.IllI1l1l1 var0, int var1, Integer var2) {
      if (var2 == null) {
         IIllIlll1llI11lll11l1II11lI1I.remove(var1);
         III11llIII11l1IIIllI1II.remove(var1);
      } else {
         IIllIlll1llI11lll11l1II11lI1I.put(var1, var2);
         III11llIII11l1IIIllI1II.put(var1, var0);
      }
   }

   public static int lI1IlIl1I11II111l11l(int var0, int var1) {
      if (__avt == 23070) {
         Integer var2 = IIllIlll1llI11lll11l1II11lI1I.get(var0);
         return var2 == null ? var1 : var2 & 16777215;
      } else {
         throw new IllegalStateException();
      }
   }
}
