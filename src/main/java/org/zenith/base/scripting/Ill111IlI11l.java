package org.zenith.base.scripting;

import net.minecraft.client.MinecraftClient;
import net.minecraft.client.gui.screen.Screen;
import net.minecraft.client.world.ClientWorld;
import net.minecraft.world.World;
import org.mozilla.javascript.Context;
import org.mozilla.javascript.Scriptable;
import org.zenith.IIlI1lIlI1I1l1I11l1lII1IIlI;

final class Ill111IlI11l {
   private final lIIl11l111lIIl1ll I1l11lllI1IIlI1IIIIl1llIIIll;
   private World lIIlllIlll1I1l11I1I1I1lllI;
   private float lIllllI1IlI1l11III1IIl = -1.0F;
   private boolean lIllIl1lIIlII1lII;
   private String I1IlllII1ll1 = "";
   private Screen I1lll1IIII11IllllIlll;
   private static final int __avt = 23070;

   Ill111IlI11l(lIIl11l111lIIl1ll var1) {
      this.I1l11lllI1IIlI1IIIIl1llIIIll = var1;
   }

   private static int __aetherealVaultGate() {
      return 23070;
   }

   private static Object II1Il11l111II11IIl(IllI1l1l1 var0, String var1, Object var2) {
      if (__avt == 23070) {
         I1lIIII1III1lIlIl1l.IlI1Il111lIlIl11I();

         try {
            return l1I1IlllIlI.II1Il11l111II11IIl(var0.scope).l1I1IlllIlI(var1, var2).ll11Il1II1III1lIll11ll11lIIl();
         } finally {
            Context.exit();
         }
      } else {
         throw new IllegalStateException();
      }
   }

   static Object Ilt1l1(IllI1l1l1 var0, String var1, Object var2) {
      return null;
   }

   void tick() {
      if (__avt != 23070) {
         throw new IllegalStateException();
      }

      IIlI1lIlI1I1l1I11l1lII1IIlI.ll1l1IIlIl1Il1();
      MinecraftClient var1 = MinecraftClient.getInstance();
      ClientWorld var2 = var1.world;
      if (var2 != this.lIIlllIlll1I1l11I1I1I1lllI) {
         boolean var3 = this.lIIlllIlll1I1l11I1I1I1lllI == null && var2 != null;
         boolean var4 = this.lIIlllIlll1I1l11I1I1I1lllI != null && var2 == null;
         this.lIIlllIlll1I1l11I1I1I1lllI = var2;
         if (var3) {
            String var5 = var1.getCurrentServerEntry() == null ? "" : var1.getCurrentServerEntry().address;
            this.I1IlllII1ll1 = var5;
            this.I1l11lllI1IIlI1IIIIl1llIIIll
               .II1Il11l111II11IIl(IllI1l1l1.IllI1l1l1_1.lIl1111llll1llIl11l1ll, var1x -> new Object[]{II1Il11l111II11IIl(var1x, "address", var5)});
         }

         if (var4) {
            String var11 = this.I1IlllII1ll1;
            this.I1l11lllI1IIlI1IIIIl1llIIIll
               .II1Il11l111II11IIl(IllI1l1l1.IllI1l1l1_1.l11Il11lIl1111IIll11lll11llI11, var1x -> new Object[]{II1Il11l111II11IIl(var1x, "address", var11)});
         }

         if (var2 != null) {
            this.I1l11lllI1IIlI1IIIIl1llIIIll
               .II1Il11l111II11IIl(
                  IllI1l1l1.IllI1l1l1_1.lI11l1ll1IlII1lllI11Il1IlI,
                  var1x -> new Object[]{II1Il11l111II11IIl(var1x, "dimension", var2.getRegistryKey().getValue().toString())}
               );
         }
      }

      if (var1.player != null) {
         float var6 = var1.player.getHealth();
         if (this.lIllllI1IlI1l11III1IIl >= 0.0F && var6 != this.lIllllI1IlI1l11III1IIl) {
            float var8 = this.lIllllI1IlI1l11III1IIl;
            this.I1l11lllI1IIlI1IIIIl1llIIIll.II1Il11l111II11IIl(IllI1l1l1.IllI1l1l1_1.lIl1IlI, var2x -> new Object[]{II1Il11l111II11IIl(var2x, var8, var6)});
         }

         this.lIllllI1IlI1l11III1IIl = var6;
         boolean var9 = var1.player.isDead() || var6 <= 0.0F;
         if (var9 && !this.lIllIl1lIIlII1lII) {
            this.I1l11lllI1IIlI1IIIIl1llIIIll
               .II1Il11l111II11IIl(IllI1l1l1.IllI1l1l1_1.I1lI1l11I1llI1ll, var0 -> new Object[]{II1Il11l111II11IIl(var0, "health", 0.0)});
         }

         this.lIllIl1lIIlII1lII = var9;
      } else {
         this.lIllllI1IlI1l11III1IIl = -1.0F;
         this.lIllIl1lIIlII1lII = false;
      }

      Screen var7 = var1.currentScreen;
      if (var7 != this.I1lll1IIII11IllllIlll) {
         String var10 = IIlI1lIlI1I1l1I11l1lII1IIlI.l1I1IlllIlI(this.I1lll1IIII11IllllIlll);
         String var12 = IIlI1lIlI1I1l1I11l1lII1IIlI.l1I1IlllIlI(var7);
         this.I1lll1IIII11IllllIlll = var7;
         if (!var10.equals(var12)) {
            this.I1l11lllI1IIlI1IIIIl1llIIIll.II1Il11l111II11IIl(IllI1l1l1.IllI1l1l1_1.llIl1l11I1, var2x -> {
               Object var3x = II1Il11l111II11IIl(var2x, "screen", var12);
               ((Scriptable)var3x).put("previous", (Scriptable)var3x, var10);
               return new Object[]{var3x};
            });
         }
      }
   }

   private static Object II1Il11l111II11IIl(IllI1l1l1 var0, double var1, double var3) {
      I1lIIII1III1lIlIl1l.IlI1Il111lIlIl11I();

      try {
         return l1I1IlllIlI.II1Il11l111II11IIl(var0.scope).l1I1IlllIlI("from", var1).l1I1IlllIlI("to", var3).ll11Il1II1III1lIll11ll11lIIl();
      } finally {
         Context.exit();
      }
   }
}
