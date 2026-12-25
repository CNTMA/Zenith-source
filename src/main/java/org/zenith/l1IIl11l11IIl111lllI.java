package org.zenith;

import java.util.HashMap;
import java.util.HashSet;
import java.util.Map;
import java.util.Set;
import lombok.Generated;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.gl.SimpleFramebuffer;

public class l1IIl11l11IIl111lllI {
   private static MinecraftClient mc = MinecraftClient.getInstance();
   private static Illlll1IlII11I1llI1111111 WE;
   private static final String WF = "sirius_aqua";
   private static final Map<String, Illlll1IlII11I1llI1111111> WG = new HashMap<>();
   private static final Set<String> WH = new HashSet<>();
   private static SimpleFramebuffer ax;
   private static boolean initialized = false;
   private static long WI;
   private static final int __avt = __aetherealVaultGate();

   public static Illlll1IlII11I1llI1111111 I11IlIIlI11l111lIIlIl1lIl(String var0) {
      if (__avt == 23070) {
         if (var0 == null || var0.isBlank()) {
            return WE;
         }

         if (WH.contains(var0)) {
            return WE;
         }

         try {
            return lIlIlI1l11lI1ll1lIll1I(var0);
         } catch (Exception var2) {
            WH.add(var0);
            System.err.println("Failed to initialize hand shader: " + var0);
            var2.printStackTrace();
            return WE;
         }
      } else {
         throw new IllegalStateException();
      }
   }

   private static int __aetherealVaultGate() {
      return 23070;
   }

   @Generated
   public static Illlll1IlII11I1llI1111111 II1ll1II111Il1IlIlI() {
      return WE;
   }

   @Generated
   public static SimpleFramebuffer lIll11Il1l1II111IIlll1llI() {
      return ax;
   }

   public static void llll11lIIIl1lII() {
      lI1l1l1Il11I1ll.II1Il11l111II11IIl(Illlll1IlII11I1llI1111111.lI1IlllllIIlIlI1IIIIIl11lIl1II(), l1I1IlIlI11III1l111IllI11llIll.IIlllIll111lI1lIlIIll11ll());
   }

   public static void IlIl1llI1l() {
      if (mc != null && mc.getWindow() != null) {
         int var0 = mc.getWindow().getFramebufferWidth();
         int var1 = mc.getWindow().getFramebufferHeight();
         if (ax == null || ax.textureWidth != var0 || ax.textureHeight != var1) {
            if (ax != null) {
               ax.delete();
            }

            ax = IlI1I11I1II111.II1Il11l111II11IIl("zenith hand copy", var0, var1, true);
         }
      }
   }

   public static void Il1III1lI1l111Il1l1l1I() {
      if (__avt == 23070) {
         if (!initialized) {
            long var0 = System.currentTimeMillis();
            if (var0 < WI) {
               return;
            }

            try {
               WE = lIlIlI1l11lI1ll1lIll1I("sirius_aqua");
               initialized = true;
            } catch (Exception var3) {
               WI = var0 + 5000L;
               System.err.println("Failed to initialize hand shaders!");
               var3.printStackTrace();
            }
         }
      } else {
         throw new IllegalStateException();
      }
   }

   private static Illlll1IlII11I1llI1111111 lIlIlI1l11lI1ll1lIll1I(String var0) {
      Illlll1IlII11I1llI1111111 var1 = WG.get(var0);
      if (var1 == null) {
         var1 = new Illlll1IlII11I1llI1111111("hand", var0, "smoke");
         WG.put(var0, var1);
      }

      if ("sirius_aqua".equals(var0)) {
         WE = var1;
      }

      return var1;
   }

   @Generated
   public static boolean isInitialized() {
      return initialized;
   }
}
