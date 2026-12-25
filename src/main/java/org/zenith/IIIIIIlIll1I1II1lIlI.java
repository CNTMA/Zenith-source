package org.zenith;

import java.lang.runtime.ObjectMethods;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Queue;
import java.util.concurrent.ConcurrentLinkedQueue;
import net.minecraft.entity.Entity;
import net.minecraft.entity.EntityPose;
import net.minecraft.entity.mob.WardenEntity;
import net.minecraft.network.packet.Packet;
import net.minecraft.network.packet.s2c.play.EntityStatusS2CPacket;
import net.minecraft.network.packet.s2c.play.PlaySoundFromEntityS2CPacket;
import net.minecraft.network.packet.s2c.play.PlaySoundS2CPacket;
import net.minecraft.registry.RegistryKey;
import net.minecraft.registry.entry.RegistryEntry;
import net.minecraft.sound.SoundEvent;
import net.minecraft.util.math.MathHelper;
import net.minecraft.util.math.Vec3d;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

public final class IIIIIIlIll1I1II1lIlI implements Globals {
   private static final Logger FU = LoggerFactory.getLogger("Zenith/AutoWarden");
   public static final double FV = 16.0;
   public static final int FW = 40;
   public static final int FX = 80;
   private static final double FY = 35.0;
   private static final long FZ = 2000L;
   private static final long Ga = 1500L;
   private static final long Gb = 5000L;
   private static final double Gc = 48.0;
   public static final long Gd = 1700L;
   private final Map<Integer, IIIIIIlIll1I1II1lIlI.l1I1IlllIlI> Ge = new HashMap<>();
   private static final long Gf = 8000L;
   private int Gg = -1;
   private final Queue<EntityStatusS2CPacket> Gh = new ConcurrentLinkedQueue<>();
   private final Queue<IIIIIIlIll1I1II1lIlI.II1Il11l111II11IIl> Gi = new ConcurrentLinkedQueue<>();
   private long Gj;
   private long Gk;
   private boolean I1l11lI1I11II1lIl1ll = true;
   private static final int __avt = __aetherealVaultGate();

   public void lll11IllIIl1lIlllI1IlII() {
      long var1 = System.currentTimeMillis();

      for (IIIIIIlIll1I1II1lIlI.l1I1IlllIlI var4 : this.Ge.values()) {
         if (!(var4.IllI1IIllIII1lIlIIII11l11 > 32.0)) {
            FU.info(
               "[warden] id {} дист {} злость {} оценка {} поза {} смотрит {} идёт {} услышал {} (всего {}) рык {} удар {} | мы шумели {} мс назад, присед {}",
               new Object[]{
                  var4.Go,
                  String.format(Locale.ROOT, "%.1f", var4.IllI1IIllIII1lIlIIII11l11),
                  var4.Gp,
                  (int)var4.Gq,
                  var4.IlIIl1llll1II1l1IIIIlIlIlIIll,
                  var4.Gw,
                  var4.Gx,
                  var4.Gt == 0L ? "-" : var1 - var4.Gt + " мс назад",
                  var4.Gv,
                  var4.Gr == 0L ? "-" : var1 - var4.Gr + " мс назад",
                  var4.Gs == 0L ? "-" : var1 - var4.Gs + " мс назад",
                  this.Gj == 0L ? "-" : var1 - this.Gj,
                  GC.player.isSneaking()
               }
            );
         }
      }
   }

   public String lllIl1Ill1lll1llllIlII() {
      StringBuilder var1 = new StringBuilder("варденов " + this.Ge.size());
      this.Ge
         .values()
         .stream()
         .sorted((var0, var1x) -> Double.compare(var0.IllI1IIllIII1lIlIIII11l11, var1x.IllI1IIllIII1lIlIIII11l11))
         .limit(3L)
         .forEach(
            var1x -> var1.append(
               String.format(
                  Locale.ROOT,
                  " | %range бл. злость %range/оц %range %s%s",
                  (int)var1x.IllI1IIllIII1lIlIIII11l11,
                  var1x.Gp,
                  (int)var1x.Gq,
                  var1x.IlIIl1llll1II1l1IIIIlIlIlIIll.name().toLowerCase(Locale.ROOT),
                  var1x.Gw ? " смотрит" : ""
               )
            )
         );
      return var1.toString();
   }

   public boolean I1lIIII1III1lIlIl1l(Vec3d var1, double var2) {
      for (IIIIIIlIll1I1II1lIlI.l1I1IlllIlI var5 : this.Ge.values()) {
         if (var5.lIl11lIIIlI1lI1llll.distanceTo(var1) <= var2) {
            return true;
         }
      }

      return false;
   }

   private static boolean II1Il11l111II11IIl(WardenEntity var0, Vec3d var1) {
      double var2 = Math.toDegrees(Math.atan2(-(var1.x - var0.getX()), var1.z - var0.getZ()));
      return Math.abs(MathHelper.wrapDegrees(var0.getHeadYaw() - var2)) < 25.0;
   }

   private IIIIIIlIll1I1II1lIlI.l1I1IlllIlI II1Il11l111II11IIl(Vec3d var1, Vec3d var2, long var3) {
      if (var2.distanceTo(var1) > 48.0) {
         return null;
      }

      for (IIIIIIlIll1I1II1lIlI.l1I1IlllIlI var6 : this.Ge.values()) {
         if (var6.Go < 0 && var6.lIl11lIIIlI1lI1llll.distanceTo(var1) < 6.0) {
            return var6;
         }
      }

      IIIIIIlIll1I1II1lIlI.l1I1IlllIlI var7 = new IIIIIIlIll1I1II1lIlI.l1I1IlllIlI(this.Gg--);
      var7.lIl11lIIIlI1lI1llll = var1;
      var7.IllI1IIllIII1lIlIIII11l11 = var2.distanceTo(var1);
      var7.seenAt = var3;
      this.Ge.put(var7.Go, var7);
      return var7;
   }

   public void reset() {
      if (__avt == 23070) {
         this.Ge.clear();
         this.Gh.clear();
         this.Gi.clear();
         this.Gj = 0L;
      } else {
         throw new IllegalStateException();
      }
   }

   private static int I11lI1Il11IllIlIl11I(String var0) {
      if (var0.contains("sonic_charge") || var0.contains("sonic_boom")) {
         return 140;
      } else if (var0.contains("warden.roar")) {
         return 120;
      } else if (var0.contains("warden.angry") || var0.contains("listening_angry")) {
         return 90;
      } else {
         return var0.contains("warden.agitated") ? 50 : 20;
      }
   }

   private static boolean l1I1IlllIlI(WardenEntity var0, Vec3d var1) {
      return (var1.x - var0.getX()) * (var0.getX() - var0.lastX) + (var1.z - var0.getZ()) * (var0.getZ() - var0.lastZ) > 0.01;
   }

   private static int __aetherealVaultGate() {
      return 23070;
   }

   public List<IIIIIIlIll1I1II1lIlI.l1I1IlllIlI> lIIlllI1lIlIlIIlII() {
      return new ArrayList<>(this.Ge.values());
   }

   private IIIIIIlIll1I1II1lIlI.l1I1IlllIlI l1IIl11lI(Vec3d var1, double var2) {
      IIIIIIlIll1I1II1lIlI.l1I1IlllIlI var4 = null;
      double var5 = var2 * var2;

      for (IIIIIIlIll1I1II1lIlI.l1I1IlllIlI var8 : this.Ge.values()) {
         double var9 = var8.lIl11lIIIlI1lI1llll.squaredDistanceTo(var1);
         if (var9 <= var5) {
            var5 = var9;
            var4 = var8;
         }
      }

      return var4;
   }

   public String I1111IIl1IIlllI1l1I() {
      long var1 = System.currentTimeMillis();

      for (IIIIIIlIll1I1II1lIlI.l1I1IlllIlI var4 : this.Ge.values()) {
         if (!(var4.IllI1IIllIII1lIlIIII11l11 > 30.0)) {
            if (!var4.ll1II1IIl111111() && var1 - var4.Gr >= 4500L || !var4.Gw && !(var4.IllI1IIllIII1lIlIIII11l11 < 12.0)) {
               if (var1 - var4.Gs < 3000L && var4.IllI1IIllIII1lIlIIII11l11 < 20.0) {
                  return "варден заряжает звуковой удар (" + (int)var4.IllI1IIllIII1lIlIIII11l11 + " бл.)";
               }

               if (var4.lI1l1llI11lI11Il1llI11I() < 80 || !(var4.IllI1IIllIII1lIlIIII11l11 < 24.0) || !var4.Gw && !var4.Gx) {
                  continue;
               }

               return "варден злой (" + var4.lI1l1llI11lI11Il1llI11I() + ") и идёт к нам (" + (int)var4.IllI1IIllIII1lIlIIII11l11 + " бл.)";
            }

            return "варден рычит на нас (" + (int)var4.IllI1IIllIII1lIlIIII11l11 + " бл.)";
         }
      }

      return null;
   }

   private static String lIIl11l111lIIl1ll(RegistryEntry<SoundEvent> var0) {
      return var0 != null && !var0.getKey().isEmpty() ? ((RegistryKey)var0.getKey().get()).getValue().getPath() : null;
   }

   private void llIll1lIlIIlIlII(long var1) {
      boolean var3 = GC.player.isOnGround();
      boolean var4 = GC.player.getVelocity().horizontalLengthSquared() > 0.0025;
      if (!GC.player.isSneaking() && (var3 && var4 || var3 && !this.I1l11lI1I11II1lIl1ll)) {
         this.Gj = var1;
      }

      if (GC.player.hurtTime == 9) {
         this.Gj = var1;
      }

      this.I1l11lI1I11II1lIl1ll = var3;
   }

   public void Il1l1lI1Il1I1l1lll() {
      if (__avt == 23070) {
         this.Gj = System.currentTimeMillis();
      } else {
         throw new IllegalStateException();
      }
   }

   public void update() {
      if (GC.player != null && GC.world != null) {
         long var1 = System.currentTimeMillis();
         double var3 = this.Gk == 0L ? 0.0 : Math.min(1.0, (var1 - this.Gk) / 1000.0);
         this.Gk = var1;
         this.llIll1lIlIIlIlII(var1);
         Vec3d var5 = GC.player.getEntityPos();

         for (WardenEntity var7 : GC.world.getEntitiesByClass(WardenEntity.class, GC.player.getBoundingBox().expand(48.0), var0 -> true)) {
            IIIIIIlIll1I1II1lIlI.l1I1IlllIlI var8 = this.Ge.computeIfAbsent(var7.getId(), IIIIIIlIll1I1II1lIlI.l1I1IlllIlI::new);
            var8.lIl11lIIIlI1lI1llll = var7.getEntityPos();
            var8.IllI1IIllIII1lIlIIII11l11 = var5.distanceTo(var8.lIl11lIIIlI1lI1llll);
            var8.Gp = var7.getAnger();
            EntityPose var9 = var7.getPose();
            if (var9 == EntityPose.ROARING && var8.IlIIl1llll1II1l1IIIIlIlIlIIll != EntityPose.ROARING) {
               var8.Gr = var1;
            }

            var8.IlIIl1llll1II1l1IIIIlIlIlIIll = var9;
            var8.Gw = II1Il11l111II11IIl(var7, var5);
            var8.Gx = l1I1IlllIlI(var7, var5);
            var8.Gq = Math.max(0.0, var8.Gq - var3);
            var8.seenAt = var1;
         }

         EntityStatusS2CPacket var11;
         while ((var11 = this.Gh.poll()) != null) {
            Entity var12 = var11.getEntity(GC.world);
            IIIIIIlIll1I1II1lIlI.l1I1IlllIlI var14 = var12 == null ? null : this.Ge.get(var12.getId());
            if (var14 != null) {
               if (var11.getStatus() == 62) {
                  var14.Gs = var1;
               } else {
                  var14.Gt = var1;
                  var14.Gv++;
                  if (var14.IllI1IIllIII1lIlIIII11l11 <= 17.0 && var1 - this.Gj <= 1500L && var1 - var14.Gu >= 2000L) {
                     var14.Gu = var1;
                     var14.Gq = Math.min(150.0, var14.Gq + 35.0);
                  }
               }
            }
         }

         IIIIIIlIll1I1II1lIlI.II1Il11l111II11IIl var13;
         while ((var13 = this.Gi.poll()) != null) {
            IIIIIIlIll1I1II1lIlI.l1I1IlllIlI var15 = var13.l1lIlI11lllIlllIllllllIIII() >= 0
               ? this.Ge.get(var13.l1lIlI11lllIlllIllllllIIII())
               : this.l1IIl11lI(var13.Ill1l1lI11Ill(), 3.0);
            if (var15 == null && var13.Ill1l1lI11Ill() != null) {
               var15 = this.II1Il11l111II11IIl(var13.Ill1l1lI11Ill(), var5, var1);
            }

            if (var15 != null) {
               if (var15.Go < 0) {
                  double var17 = var5.distanceTo(var13.Ill1l1lI11Ill());
                  var15.Gx = var17 < var15.IllI1IIllIII1lIlIIII11l11 - 0.5;
                  var15.lIl11lIIIlI1lI1llll = var13.Ill1l1lI11Ill();
                  var15.IllI1IIllIII1lIlIIII11l11 = var17;
                  var15.seenAt = var1;
                  var15.Gp = Math.max(var15.Gp, I11lI1Il11IllIlIl11I(var13.l1ll11llI11ll11l()));
                  var15.Gw = var15.Gp >= 80 && var17 < 20.0;
               }

               if (var13.l1ll11llI11ll11l().contains("warden.roar")) {
                  var15.Gr = var1;
               } else if (var13.l1ll11llI11ll11l().contains("sonic_charge") || var13.l1ll11llI11ll11l().contains("sonic_boom")) {
                  var15.Gs = var1;
               }
            }
         }

         for (IIIIIIlIll1I1II1lIlI.l1I1IlllIlI var18 : this.Ge.values()) {
            if (var18.Go < 0) {
               var18.IllI1IIllIII1lIlIIII11l11 = var5.distanceTo(var18.lIl11lIIIlI1lI1llll);
            }
         }

         this.Ge
            .values()
            .removeIf(
               var1x -> var1x.Go < 0
                  && this.Ge.values().stream().anyMatch(var1xx -> var1xx.Go >= 0 && var1xx.lIl11lIIIlI1lI1llll.distanceTo(var1x.lIl11lIIIlI1lI1llll) < 6.0)
            );
         this.Ge.values().removeIf(var2 -> var1 - var2.seenAt > (var2.Go < 0 ? 8000L : 5000L));
      }
   }

   public IIIIIIlIll1I1II1lIlI.l1I1IlllIlI l1II1Il1l1llIll11() {
      if (GC.player == null) {
         return null;
      }

      Vec3d var1 = GC.player.getEntityPos();

      for (IIIIIIlIll1I1II1lIlI.l1I1IlllIlI var3 : this.Ge.values()) {
         double var4 = var3.lIl11lIIIlI1lI1llll.x - var1.x;
         double var6 = var3.lIl11lIIIlI1lI1llll.z - var1.z;
         if (var3.IllII1ll1IlII11() && var4 * var4 + var6 * var6 < 289.0 && Math.abs(var3.lIl11lIIIlI1lI1llll.y - var1.y) < 21.0) {
            return var3;
         }
      }

      return null;
   }

   public void l1I1IlllIlI(Packet<?> var1) {
      if (var1 instanceof EntityStatusS2CPacket var2) {
         if (var2.getStatus() == 61 || var2.getStatus() == 62) {
            this.Gh.add(var2);
         }
      } else if (var1 instanceof PlaySoundS2CPacket var3) {
         String var5 = lIIl11l111lIIl1ll(var3.getSound());
         if (var5 != null && var5.contains("warden.")) {
            this.Gi.add(new IIIIIIlIll1I1II1lIlI.II1Il11l111II11IIl(var5, new Vec3d(var3.getX(), var3.getY(), var3.getZ()), -1));
         }
      } else if (var1 instanceof PlaySoundFromEntityS2CPacket var4) {
         String var6 = lIIl11l111lIIl1ll(var4.getSound());
         if (var6 != null && var6.contains("warden.")) {
            this.Gi.add(new IIIIIIlIll1I1II1lIlI.II1Il11l111II11IIl(var6, null, var4.getEntityId()));
         }
      }
   }

   private static int I1sI1Ili(Vec3d var0) {
      return 0;
   }

   public int lllllll1II111IlII1(Vec3d var1) {
      int var2 = 0;

      for (IIIIIIlIll1I1II1lIlI.l1I1IlllIlI var4 : this.Ge.values()) {
         if (var4.lIl11lIIIlI1lI1llll.distanceTo(var1) <= 16.0) {
            var2 = Math.max(var2, var4.lI1l1llI11lI11Il1llI11I());
         }
      }

      return var2;
   }

   public static final class II1Il11l111II11IIl {
      private final String Gl;
      private final Vec3d Gm;
      private final int Gn;
      private static final int __avt = 23070;

      private II1Il11l111II11IIl(String var1, Vec3d var2, int var3) {
         this.Gl = var1;
         this.Gm = var2;
         this.Gn = var3;
      }

      @Override
      public final String toString() {
         return "II1Il11l111II11IIl[" + "path=" + this.Gl + ", " + "pos=" + this.Gm + ", " + "entityId=" + this.Gn + "]";
      }

      public String l1ll11llI11ll11l() {
         return this.Gl;
      }

      public int l1lIlI11lllIlllIllllllIIII() {
         return this.Gn;
      }

      @Override
      public final int hashCode() {
         return java.util.Objects.hash(this.Gl, this.Gm, this.Gn);
      }

      private static int __aetherealVaultGate() {
         return 23070;
      }

      public Vec3d Ill1l1lI11Ill() {
         return this.Gm;
      }
   }

   public static final class l1I1IlllIlI {
      private final int Go;
      private Vec3d lIl11lIIIlI1lI1llll = Vec3d.ZERO;
      private double IllI1IIllIII1lIlIIII11l11;
      private int Gp;
      private double Gq;
      private EntityPose IlIIl1llll1II1l1IIIIlIlIlIIll = EntityPose.STANDING;
      private long Gr;
      private long Gs;
      private long Gt;
      private long Gu;
      private int Gv;
      private boolean Gw;
      private boolean Gx;
      private long seenAt;
      private static final int __avt = 23070;

      public boolean IllII1ll1IlII11() {
         return System.currentTimeMillis() - this.Gs < 1700L;
      }

      private l1I1IlllIlI(int var1) {
         this.Go = var1;
      }

      public Vec3d Ill1l1lI11Ill() {
         if (__avt == 23070) {
            return this.lIl11lIIIlI1lI1llll;
         } else {
            throw new IllegalStateException();
         }
      }

      public boolean ll1II1IIl111111() {
         return this.IlIIl1llll1II1l1IIIIlIlIlIIll == EntityPose.ROARING;
      }

      private static int __aetherealVaultGate() {
         return 23070;
      }

      public long llllllIllI1lIIlI1Il() {
         return System.currentTimeMillis() - this.seenAt;
      }

      public boolean llIlll1l1I111Il11llI1I() {
         return this.Go < 0;
      }

      public double I1II1lI1I1IlI() {
         return this.IllI1IIllIII1lIlIIII11l11;
      }

      public int lI1l1llI11lI11Il1llI11I() {
         if (__avt == 23070) {
            return (int)Math.max(this.Gp, this.Gq);
         } else {
            throw new IllegalStateException();
         }
      }
   }
}
