package org.zenith;

import java.util.Collections;
import java.util.LinkedHashMap;
import java.util.Map;
import net.minecraft.util.math.Vec3d;

public final class IIl1111llIIIl1lII1lIlI {
   private static final Map<String, HookManager<?>> IIIl1l1lI11llIlllII1l1lIl1lI1 = new LinkedHashMap<>();
   public static final HookManager<IIl1111llIIIl1lII1lIlI.lIIl11l111lIIl1ll> IIII1II1IIII11II1 = II1Il11l111II11IIl(
      "entity_reach", IIl1111llIIIl1lII1lIlI.lIIl11l111lIIl1ll.class, "дистанция удара по сущностям: e.value, e.vanilla; e.set(v)"
   );
   public static final HookManager<IIl1111llIIIl1lII1lIlI.lIIl11l111lIIl1ll> IIll1llIllIl1 = II1Il11l111II11IIl(
      "block_reach", IIl1111llIIIl1lII1lIlI.lIIl11l111lIIl1ll.class, "дистанция взаимодействия с блоками: e.value, e.vanilla; e.set(v)"
   );
   public static final HookManager<IIl1111llIIIl1lII1lIlI.l1IIl11lI> I1I1llllIIIl1 = II1Il11l111II11IIl(
      "firework_boost", IIl1111llIIIl1lII1lIlI.l1IIl11lI.class, "разгон фейерверком на элитрах: e.velocity, e.player, e.look, e.life; e.set(x, y, z)"
   );
   public static final HookManager<IIl1111llIIIl1lII1lIlI.l1lll11l1l> II1111IIIIl1IlIll111l1 = II1Il11l111II11IIl(
      "text", IIl1111llIIIl1lII1lIlI.l1lll11l1l.class, "любой текст игры перед отрисовкой: e.text; e.setText(s), e.replace(a, b) — очень частый хук"
   );
   public static final HookManager<IIl1111llIIIl1lII1lIlI.II1Il11l111II11IIl> l1l1Il11I1IIIIll111II = II1Il11l111II11IIl(
      "fire_overlay", IIl1111llIIIl1lII1lIlI.II1Il11l111II11IIl.class, "оверлей огня на экране: e.cancel()"
   );
   public static final HookManager<IIl1111llIIIl1lII1lIlI.II1Il11l111II11IIl> llIIl1lI1lIl1III111I1lIlIl = II1Il11l111II11IIl(
      "wall_overlay", IIl1111llIIIl1lII1lIlI.II1Il11l111II11IIl.class, "оверлей блока в голове: e.cancel()"
   );
   public static final HookManager<IIl1111llIIIl1lII1lIlI.lIIl11l111lIIl1ll> lI1l1I1I1IlIllI = II1Il11l111II11IIl(
      "darkness", IIl1111llIIIl1lII1lIlI.lIIl11l111lIIl1ll.class, "затемнение от эффекта Darkness 0..1: e.value; e.set(v)"
   );
   public static final HookManager<IIl1111llIIIl1lII1lIlI.lIIl11l111lIIl1ll> II1I11lIl1l = II1Il11l111II11IIl(
      "nausea", IIl1111llIIIl1lII1lIlI.lIIl11l111lIIl1ll.class, "сила эффекта тошноты 0..1 — качание экрана и зелёная накладка: e.value; e.set(v)"
   );
   public static final HookManager<IIl1111llIIIl1lII1lIlI.l1I1IlllIlI> I111lIIlll1Illll1I = II1Il11l111II11IIl(
      "effect_fog", IIl1111llIIIl1lII1lIlI.l1I1IlllIlI.class, "туман от эффекта: e.kind (blindness или darkness); e.cancel()"
   );
   public static final HookManager<IIl1111llIIIl1lII1lIlI.II1Il11l111II11IIl> III11Il1l1l = II1Il11l111II11IIl(
      "hurt_cam", IIl1111llIIIl1lII1lIlI.II1Il11l111II11IIl.class, "тряска камеры при уроне: e.cancel()"
   );
   public static final HookManager<IIl1111llIIIl1lII1lIlI.II1Il11l111II11IIl> I1lIII1lII = II1Il11l111II11IIl(
      "view_bob", IIl1111llIIIl1lII1lIlI.II1Il11l111II11IIl.class, "покачивание камеры при ходьбе: e.cancel()"
   );
   public static final HookManager<IIl1111llIIIl1lII1lIlI.lIIl11l111lIIl1ll> lII1l1l1lIlIl1I1III11lI11 = II1Il11l111II11IIl(
      "brightness", IIl1111llIIIl1lII1lIlI.lIIl11l111lIIl1ll.class, "яркость (gamma) 0..1+, e.value; e.set(v) — например 10 для полной яркости"
   );
   public static final HookManager<IIl1111llIIIl1lII1lIlI.lIIl11l111lIIl1ll> l1lI1Il1l11I1Il111l1llIIIl1I1 = II1Il11l111II11IIl(
      "world_time", IIl1111llIIIl1lII1lIlI.lIIl11l111lIIl1ll.class, "время суток мира на клиенте в тиках (0..24000): e.value; e.set(t) — только визуально"
   );
   public static final HookManager<IIl1111llIIIl1lII1lIlI.lIIl11l111lIIl1ll> llll11l11l11IlIl1III = II1Il11l111II11IIl(
      "rain", IIl1111llIIIl1lII1lIlI.lIIl11l111lIIl1ll.class, "сила дождя на клиенте 0..1: e.value; e.set(v) — только визуально"
   );
   public static final HookManager<IIl1111llIIIl1lII1lIlI.lIIl11l111lIIl1ll> II1IlII11I1 = II1Il11l111II11IIl(
      "thunder", IIl1111llIIIl1lII1lIlI.lIIl11l111lIIl1ll.class, "сила грозы на клиенте 0..1: e.value; e.set(v) — только визуально"
   );
   public static final HookManager<IIl1111llIIIl1lII1lIlI.IllI1l1l1> IlI1I1l1llI1I = II1Il11l111II11IIl(
      "sound", IIl1111llIIIl1lII1lIlI.IllI1l1l1.class, "игровой звук перед проигрыванием: e.id, e.category, e.x, e.y, e.z, e.volume, e.pitch; e.cancel()"
   );
   private static final int __avt = __aetherealVaultGate();

   private IIl1111llIIIl1lII1lIlI() {
   }

   public static Map<String, HookManager<?>> lll1II1lIl() {
      if (__avt == 23070) {
         return Collections.unmodifiableMap(IIIl1l1lI11llIlllII1l1lIl1lI1);
      } else {
         throw new IllegalStateException();
      }
   }

   private static <C> HookManager<C> II1Il11l111II11IIl(String var0, Class<C> var1, String var2) {
      if (__avt == 23070) {
         HookManager var3 = new HookManager(var0, var1, var2);
         IIIl1l1lI11llIlllII1l1lIl1lI1.put(var0, var3);
         return var3;
      } else {
         throw new IllegalStateException();
      }
   }

   public static boolean II1Il11l111II11IIl(HookManager<IIl1111llIIIl1lII1lIlI.II1Il11l111II11IIl> var0) {
      return var0.active() && var0.l1I1IlllIlI(new IIl1111llIIIl1lII1lIlI.II1Il11l111II11IIl()).cancelled;
   }

   private static int __aetherealVaultGate() {
      return 23070;
   }

   public static double II1Il11l111II11IIl(HookManager<IIl1111llIIIl1lII1lIlI.lIIl11l111lIIl1ll> var0, double var1) {
      return var0.active() ? var0.l1I1IlllIlI(new IIl1111llIIIl1lII1lIlI.lIIl11l111lIIl1ll(var1)).value : var1;
   }

   public static final class II1Il11l111II11IIl {
      public boolean cancelled;
      private static final int __avt = 0;

      private static int __aetherealVaultGate() {
         return 0;
      }
   }

   public static final class IllI1l1l1 {
      public final String lIll111l111I1l11;
      public final String lI1l1l1111l1I1I1II1IIlll;
      public final double lIl1IIlI1111IlIIlIIl1l1;
      public final double IlIIl11I1lllI1I1lI;
      public final double l1111lll1l1IlI111;
      public final float IlllI111lllIII1Il1IllIll1Ill;
      public final float I1ll111Ill1II1IllIIl1I;
      public boolean cancelled;
      private static final int __avt = 0;

      private static int __aetherealVaultGate() {
         return 0;
      }

      public IllI1l1l1(String var1, String var2, double var3, double var5, double var7, float var9, float var10) {
         this.lIll111l111I1l11 = var1;
         this.lI1l1l1111l1I1I1II1IIlll = var2;
         this.lIl1IIlI1111IlIIlIIl1l1 = var3;
         this.IlIIl11I1lllI1I1lI = var5;
         this.l1111lll1l1IlI111 = var7;
         this.IlllI111lllIII1Il1IllIll1Ill = var9;
         this.I1ll111Ill1II1IllIIl1I = var10;
      }
   }

   public static final class l1I1IlllIlI {
      public final String llI1ll1ll1IIl11Il1llI1;
      public boolean cancelled;
      private static final int __avt = 0;

      public l1I1IlllIlI(String var1) {
         this.llI1ll1ll1IIl11Il1llI1 = var1;
      }

      private static int __aetherealVaultGate() {
         return 0;
      }
   }

   public static final class l1IIl11lI {
      public Vec3d I1IllI1II1l11lI1IlIII1;
      public final Vec3d lIlIlIll1I1l1III11IllI111l1IlI;
      public final Vec3d l1I11l1I1l1;
      public final Vec3d III1Ill111I1lIllll1I;
      public final int I11II111l11I1II11l;
      public final int lI1lII1IlII11IIlllI1111lI1Illl;
      private static final int __avt = 0;

      private static int __aetherealVaultGate() {
         return 0;
      }

      public l1IIl11lI(Vec3d var1, Vec3d var2, Vec3d var3, int var4, int var5) {
         this.I1IllI1II1l11lI1IlIII1 = var1;
         this.lIlIlIll1I1l1III11IllI111l1IlI = var1;
         this.l1I11l1I1l1 = var2;
         this.III1Ill111I1lIllll1I = var3;
         this.I11II111l11I1II11l = var4;
         this.lI1lII1IlII11IIlllI1111lI1Illl = var5;
      }
   }

   public static final class l1lll11l1l {
      public String text;
      private static final int __avt = 0;

      private static int __aetherealVaultGate() {
         return 0;
      }

      public l1lll11l1l(String var1) {
         this.text = var1;
      }
   }

   public static final class lIIl11l111lIIl1ll {
      public double value;
      public final double l1lll1IIIIII1l;
      private static final int __avt = 0;

      private static int __aetherealVaultGate() {
         return 0;
      }

      public lIIl11l111lIIl1ll(double var1) {
         this.value = var1;
         this.l1lll1IIIIII1l = var1;
      }
   }
}
