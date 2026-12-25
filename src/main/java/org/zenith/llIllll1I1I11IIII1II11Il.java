package org.zenith;

import com.darkmagician6.eventapi.EventManager;
import com.darkmagician6.eventapi.EventTarget;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.List;
import net.minecraft.block.Blocks;
import net.minecraft.entity.Entity;
import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.network.packet.s2c.play.EntityStatusS2CPacket;
import net.minecraft.util.math.BlockPos;

public final class llIllll1I1I11IIII1II11Il implements Globals {
   public static final llIllll1I1I11IIII1II11Il l1lI11I1Il1IIl1Il1Ill11111l = new llIllll1I1I11IIII1II11Il();
   public static final int l1lllll1lIl1llIlllIlIll1Il = 100;
   public static final int l11lll1lI1II = 90;
   public static final int l1lllIIII1111llI11lII = 80;
   public static final int IIIIlII111IlII11l1lI = 70;
   public static final int I1I1I1lllIlI1IlI = 40;
   public static final int lIlI1l11I1Ill = 60;
   public static final int l1IlIIl1lI = 75;
   public static final int ll11l1ll11ll1lIII1llI = 35;
   public static final int lll1II1111 = 50;
   private static final long lIlllIlIIIl1llI1I1I = 15000L;
   private static final long ll1Ill1lllIlIIl1 = 3000L;
   private static final long I1I1Il11I1llIllIlIl = 4000L;
   private static final Color llllI1II1 = new Color(255, 107, 90, 255);
   private static final Color l11IlI1II1l = new Color(216, 222, 232, 255);
   private static final Color llIlIlI1Il11lI11lIll1IIl1I = new Color(154, 123, 255, 255);
   private static final Color II1I1lIl1I1III1 = new Color(255, 196, 74, 255);
   private static final Color IIIl11ll1l1I1lIlll111lllI = new Color(255, 138, 61, 255);
   private static final Color llI111II1IIII1IlllIIIIIl1l = new Color(90, 216, 208, 255);
   private static final Color I1lIIIlIlIllllIl1lII1I1Il1I = new Color(110, 180, 255, 255);
   private final List<llIllll1I1I11IIII1II11Il.II1Il11l111II11IIl> IllIII1IIII1III111 = new ArrayList<>();
   private boolean IIIl1Il11lII11I;
   private WeakReference<PlayerEntity> IIl1l1I1lI1l1I1l = new WeakReference<>(null);
   private static final int __avt = __aetherealVaultGate();

   @EventTarget
   public void onAttackEntity(AttackEntityEvent var1) {
      if (var1.l1I1l11llIIlIIl111l1lllI1I() == AttackEntityEvent.II1Il11l111II11IIl.llII1111IIl1lIl1 && var1.I1l1lII1ll11II1lll11l1l1I() instanceof PlayerEntity) {
         lll1lI1Il1l1IlIl();
      }
   }

   public static void II1Il11l111II11IIl(String var0, String var1, Color var2, int var3, float var4) {
      if (!GC.isOnThread()) {
         GC.execute(() -> II1Il11l111II11IIl(var0, var1, var2, var3, var4));
      } else {
         llIllll1I1I11IIII1II11Il.II1Il11l111II11IIl var5 = I1l11IIlIIIll1l1lI1II(var0, var3);
         long var6 = System.currentTimeMillis();
         var5.title = var1;
         var5.IIIl1llll1l11I11lI1lII1IIIII = var2;
         var5.I111l11l1lIlll1lI111llIIl111II = var3;
         var5.IIllI111IIII1lIl1I1llll = var6 + 350L;
         var5.II1lIlIll1I11lI1lI1I1 = false;
         var5.I1lIII11l11lll11II = -1.0F;
         var5.lll111Il1IIIl = var4;
         var5.I11II111111II11IIllllII1I1lI = true;
         var5.lll11llll1l = var6;
      }
   }

   @EventTarget
   public void onPacket(PacketEvent var1) {
      if (GC.player != null) {
         if (var1.lII11l1II11lllI111I1l1I1l1() instanceof EntityStatusS2CPacket var2 && var2.getStatus() == 35) {
            GC.execute(() -> {
               if (GC.player != null && GC.world != null) {
                  Entity var1x = var2.getEntity(GC.world);
                  if (var1x == GC.player) {
                     II1Il11l111II11IIl("totem", t("hud.island.totem"), II1I1lIl1I1III1, 70, 3000L, true);
                  }
               }
            });
         }
      }
   }

   public static void II1Il11l111II11IIl(String var0, Color var1, float var2, String var3) {
      if (!GC.isOnThread()) {
         GC.execute(() -> II1Il11l111II11IIl(var0, var1, var2, var3));
      } else {
         II1Il11l111II11IIl("boss", var0, var1, 100);
         llIllll1I1I11IIII1II11Il.II1Il11l111II11IIl var4 = l1II111lII11lIlIllI11Illl("boss");
         var4.I1lIII11l11lll11II = var2;
         var4.I1l1l1IlIIII11lIIIII1lIll = var3;
      }
   }

   public static void I1IIIlll11l1llIl1ll(long var0) {
      I1IIlll111();
      if (GC.player != null && GC.world != null) {
         if (l1lI11I1Il1IIl1Il1Ill11111l.IIl1l1I1lI1l1I1l.get() != GC.player) {
            l1lI11I1Il1IIl1Il1Ill11111l.IIl1l1I1lI1l1I1l = new WeakReference<>(GC.player);
            drop("combat");
            drop("totem");
            drop("stun");
            drop("trap");
         }

         if (GC.player.isDead()) {
            drop("combat");
            drop("totem");
         }

         if (!GC.player.isDead() && GC.player.hurtTime > 0 && GC.player.hurtTime == GC.player.maxHurtTime) {
            lll1lI1Il1l1IlIl();
         }

         BlockPos var2 = GC.player.getBlockPos().up();
         boolean var3 = GC.world.getBlockState(GC.player.getBlockPos()).isOf(Blocks.COBWEB) || GC.world.getBlockState(var2).isOf(Blocks.COBWEB);
         if (var3) {
            II1Il11l111II11IIl("stun", t("hud.island.web"), l11IlI1II1l, 90);
         } else {
            drop("stun");
         }
      } else {
         l1lI11I1Il1IIl1Il1Ill11111l.IllIII1IIII1III111.clear();
         l1lI11I1Il1IIl1Il1Ill11111l.IIl1l1I1lI1l1I1l.clear();
      }
   }

   public static void drop(String var0) {
      if (!GC.isOnThread()) {
         GC.execute(() -> drop(var0));
      } else {
         l1lI11I1Il1IIl1Il1Ill11111l.IllIII1IIII1III111.removeIf(var1 -> var1.II1llllII1I1lIl1lIl1IlI.equals(var0));
      }
   }

   private static int __aetherealVaultGate() {
      return 23070;
   }

   public static void lIII1111lIIII1lll1ll11Il1(String var0) {
      II1Il11l111II11IIl("trap", var0, llIlIlI1Il11lI11lIll1IIl1I, 80, 4000L, true);
   }

   public static void lIIl11l111lIIl1ll(String var0, long var1) {
      if (var1 > 0L && var0 != null && !var0.isBlank()) {
         II1Il11l111II11IIl("helper.event", var0, I1lIIIlIlIllllIl1lII1I1Il1I, 60, var1, true);
      }
   }

   private llIllll1I1I11IIII1II11Il() {
   }

   public static void I1IIlll111() {
      if (__avt == 23070) {
         if (!l1lI11I1Il1IIl1Il1Ill11111l.IIIl1Il11lII11I) {
            l1lI11I1Il1IIl1Il1Ill11111l.IIIl1Il11lII11I = true;
            EventManager.register(l1lI11I1Il1IIl1Il1Ill11111l);
         }
      } else {
         throw new IllegalStateException();
      }
   }

   private static llIllll1I1I11IIII1II11Il.II1Il11l111II11IIl I1l11IIlIIIll1l1lI1II(String var0, int var1) {
      llIllll1I1I11IIII1II11Il.II1Il11l111II11IIl var2 = l1II111lII11lIlIllI11Illl(var0);
      if (var2 == null) {
         var2 = new llIllll1I1I11IIII1II11Il.II1Il11l111II11IIl(var0);
         var2.I111l11l1lIlll1lI111llIIl111II = var1;
         var2.startedAt = System.currentTimeMillis();
         l1lI11I1Il1IIl1Il1Ill11111l.IllIII1IIII1III111.add(var2);
      }

      return var2;
   }

   public static void l1lll11l1l(String var0, long var1) {
      if (var1 > 0L) {
         switch (var0) {
            case "trap":
               II1Il11l111II11IIl("helper.trap", t("hud.island.trap.small"), llIlIlI1Il11lI11lIll1IIl1I, 80, var1, true);
               break;
            case "bigTrap":
               II1Il11l111II11IIl("helper.bigTrap", t("hud.island.trap.big"), IIIl11ll1l1I1lIlll111lllI, 81, var1, true);
               break;
            case "plast":
               II1Il11l111II11IIl("helper.plast", t("hud.island.plast"), llIlIlI1Il11lI11lIll1IIl1I, 80, var1, true);
               break;
            case "beacon":
               II1Il11l111II11IIl("helper.beacon", t("hud.island.beacon"), llI111II1IIII1IlllIIIIIl1l, 60, var1, true);
               break;
            case "blast":
               II1Il11l111II11IIl("helper.blast", t("hud.island.blast"), IIIl11ll1l1I1lIlll111lllI, 82, var1, true);
         }
      }
   }

   private static llIllll1I1I11IIII1II11Il.II1Il11l111II11IIl l1II111lII11lIlIllI11Illl(String var0) {
      if (__avt == 23070) {
         for (llIllll1I1I11IIII1II11Il.II1Il11l111II11IIl var2 : l1lI11I1Il1IIl1Il1Ill11111l.IllIII1IIII1III111) {
            if (var2.II1llllII1I1lIl1lIl1IlI.equals(var0)) {
               return var2;
            }
         }

         return null;
      } else {
         throw new IllegalStateException();
      }
   }

   public static void II1Il11l111II11IIl(String var0, String var1, Color var2, int var3, float var4, String var5) {
      if (!GC.isOnThread()) {
         GC.execute(() -> II1Il11l111II11IIl(var0, var1, var2, var3, var4, var5));
      } else {
         llIllll1I1I11IIII1II11Il.II1Il11l111II11IIl var6 = I1l11IIlIIIll1l1lI1II(var0, var3);
         long var7 = System.currentTimeMillis();
         var6.title = var1;
         var6.IIIl1llll1l11I11lI1lII1IIIII = var2;
         var6.I111l11l1lIlll1lI111llIIl111II = var3;
         var6.IIllI111IIII1lIl1I1llll = var7 + 1000L;
         var6.II1lIlIll1I11lI1lI1I1 = false;
         var6.I1lIII11l11lll11II = var4;
         var6.I1l1l1IlIIII11lIIIII1lIll = var5;
         var6.l1lll111IlIl1Illll11l = true;
      }
   }

   public static void lll1lI1Il1l1IlIl() {
      II1Il11l111II11IIl("combat", t("hud.island.combat"), llllI1II1, 40, 15000L, true);
   }

   public void l1I1IlllIlI(EntityStatusS2CPacket var1) {
   }

   public static void II1Il11l111II11IIl(String var0, String var1, Color var2, int var3) {
      if (!GC.isOnThread()) {
         GC.execute(() -> II1Il11l111II11IIl(var0, var1, var2, var3));
      } else {
         llIllll1I1I11IIII1II11Il.II1Il11l111II11IIl var4 = I1l11IIlIIIll1l1lI1II(var0, var3);
         long var5 = System.currentTimeMillis();
         var4.title = var1;
         var4.IIIl1llll1l11I11lI1lII1IIIII = var2;
         var4.I111l11l1lIlll1lI111llIIl111II = var3;
         var4.IIllI111IIII1lIl1I1llll = 0L;
         var4.II1lIlIll1I11lI1lI1I1 = false;
         var4.lll11llll1l = var5;
      }
   }

   private static String t(String var0) {
      return org.zenith.II1Il11l111II11IIl.l1I1IlllIlI().lIIl11l111lIIl1ll().translate(var0);
   }

   public static void II1Il11l111II11IIl(String var0, String var1, Color var2, int var3, long var4, boolean var6) {
      if (!GC.isOnThread()) {
         GC.execute(() -> II1Il11l111II11IIl(var0, var1, var2, var3, var4, var6));
      } else {
         long var7 = System.currentTimeMillis();
         llIllll1I1I11IIII1II11Il.II1Il11l111II11IIl var9 = I1l11IIlIIIll1l1lI1II(var0, var3);
         var9.title = var1;
         var9.IIIl1llll1l11I11lI1lII1IIIII = var2;
         var9.I111l11l1lIlll1lI111llIIl111II = var3;
         var9.startedAt = var7;
         var9.IIllI111IIII1lIl1I1llll = var4 <= 0L ? 0L : var7 + var4;
         var9.II1lIlIll1I11lI1lI1I1 = var6;
         var9.lll11llll1l = var7;
      }
   }

   public static void l1I1IlllIlI(String var0, float var1) {
      if (!GC.isOnThread()) {
         GC.execute(() -> l1I1IlllIlI(var0, var1));
      } else {
         llIllll1I1I11IIII1II11Il.II1Il11l111II11IIl var2 = l1II111lII11lIlIllI11Illl(var0);
         if (var2 != null) {
            var2.I1lIII11l11lll11II = var1;
         }
      }
   }

   public static llIllll1I1I11IIII1II11Il.II1Il11l111II11IIl lllIlIIIII1l(long var0) {
      if (l1lI11I1Il1IIl1Il1Ill11111l.IIl1l1I1lI1l1I1l.get() != GC.player) {
         l1lI11I1Il1IIl1Il1Ill11111l.IIl1l1I1lI1l1I1l = new WeakReference<>(GC.player);
         l1lI11I1Il1IIl1Il1Ill11111l.IllIII1IIII1III111.removeIf(var0x -> !var0x.II1llllII1I1lIl1lIl1IlI.equals("boss"));
      }

      l1lI11I1Il1IIl1Il1Ill11111l.IllIII1IIII1III111
         .removeIf(
            var2x -> !var2x.lI1ll11IlIl1II1lIlll1I(var0)
               || !var2x.II1llllII1I1lIl1lIl1IlI.equals("boss") && !var2x.I11II111111II11IIllllII1I1lI && !var2x.l1lll111IlIl1Illll11l
         );
      llIllll1I1I11IIII1II11Il.II1Il11l111II11IIl var2 = null;

      for (llIllll1I1I11IIII1II11Il.II1Il11l111II11IIl var4 : l1lI11I1Il1IIl1Il1Ill11111l.IllIII1IIII1III111) {
         if (var2 == null
            || var4.I111l11l1lIlll1lI111llIIl111II > var2.I111l11l1lIlll1lI111llIIl111II
            || var4.I111l11l1lIlll1lI111llIIl111II == var2.I111l11l1lIlll1lI111llIIl111II && var4.lll11llll1l > var2.lll11llll1l) {
            var2 = var4;
         }
      }

      return var2;
   }

   public static final class II1Il11l111II11IIl {
      public final String II1llllII1I1lIl1lIl1IlI;
      public String title;
      public Color IIIl1llll1l11I11lI1lII1IIIII;
      public int I111l11l1lIlll1lI111llIIl111II;
      public long startedAt;
      public long IIllI111IIII1lIl1I1llll;
      public float I1lIII11l11lll11II = -1.0F;
      public boolean II1lIlIll1I11lI1lI1I1;
      public long lll11llll1l;
      public float lll111Il1IIIl = Float.NaN;
      public boolean I11II111111II11IIllllII1I1lI;
      public boolean l1lll111IlIl1Illll11l;
      public String I1l1l1IlIIII11lIIIII1lIll;
      private static final int __avt = 23070;

      public String EmoteManager(long var1) {
         if (this.I1l1l1IlIIII11lIIIII1lIll != null) {
            return this.I1l1l1IlIIII11lIIIII1lIll;
         } else if (this.II1lIlIll1I11lI1lI1I1 && this.IIllI111IIII1lIl1I1llll != 0L) {
            long var3 = Math.max(0L, this.IIllI111IIII1lIl1I1llll - var1);
            long var5 = (var3 + 999L) / 1000L;
            return var5 >= 60L ? var5 / 60L + ":" + String.format("%02d", var5 % 60L) : var5 + "s";
         } else {
            return this.I1lIII11l11lll11II >= 0.0F ? Math.round(this.I1lIII11l11lll11II * 100.0F) + "%" : "";
         }
      }

      private static int __aetherealVaultGate() {
         return 23070;
      }

      public boolean lI1ll11IlIl1II1lIlll1I(long var1) {
         if (__avt != 23070) {
            throw new IllegalStateException();
         } else {
            return this.IIllI111IIII1lIl1I1llll == 0L || var1 < this.IIllI111IIII1lIl1I1llll;
         }
      }

      public float I1I1lI1Illl1I1Il(long var1) {
         if (__avt == 23070) {
            if (this.II1lIlIll1I11lI1lI1I1 && this.IIllI111IIII1lIl1I1llll != 0L) {
               float var3 = Math.max(1.0F, (float)(this.IIllI111IIII1lIl1I1llll - this.startedAt));
               return Math.clamp((float)(this.IIllI111IIII1lIl1I1llll - var1) / var3, 0.0F, 1.0F);
            } else {
               return this.I1lIII11l11lll11II;
            }
         } else {
            throw new IllegalStateException();
         }
      }

      private II1Il11l111II11IIl(String var1) {
         this.II1llllII1I1lIl1lIl1IlI = var1;
      }
   }
}
