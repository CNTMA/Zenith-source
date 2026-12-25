package org.zenith;

import java.lang.runtime.ObjectMethods;
import java.nio.charset.StandardCharsets;
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Queue;
import java.util.Set;
import java.util.UUID;
import java.util.concurrent.ConcurrentLinkedQueue;
import net.minecraft.client.network.PlayerListEntry;
import net.minecraft.entity.Entity;
import net.minecraft.entity.EquipmentSlot;
import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.item.ItemStack;
import net.minecraft.item.Items;
import net.minecraft.network.packet.Packet;
import net.minecraft.network.packet.s2c.play.DamageTiltS2CPacket;
import net.minecraft.network.packet.s2c.play.EntityAnimationS2CPacket;
import net.minecraft.network.packet.s2c.play.EntityDamageS2CPacket;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.MathHelper;
import net.minecraft.util.math.Vec3d;
import net.minecraft.world.GameMode;

public final class lIlll11l11l1l11lll111I1IllI implements Globals {
   public static final int CC = 20;
   public static final int CD = 40;
   public static final int CE = 70;
   private static final long CF = 8000L;
   private static final double CG = 32.0;
   public static final long CH = 5000L;
   private static final long CI = 30000L;
   private static final long CJ = 20000L;
   private static final int CK = 24;
   private static final long CL = 30000L;
   private static final double CM = 72.0;
   private static final int CN = 12;
   private static final long CO = 60000L;
   private static final long CP = 1800000L;
   private final Map<String, Long> CQ = new HashMap<>();
   private final Map<UUID, lIlll11l11l1l11lll111I1IllI.lIIl11l111lIIl1ll> CR = new HashMap<>();
   private final List<lIlll11l11l1l11lll111I1IllI.IllI1l1l1> CS = new ArrayList<>();
   private final Queue<Packet<?>> CT = new ConcurrentLinkedQueue<>();
   private long lastUpdate;
   private long CU;
   private Vec3d CV;
   private String CW;
   private long CX;
   private static final Set<String> CY = Set.of("player_attack", "arrow", "trident", "thrown", "fireworks", "player_explosion", "mace_smash", "spear");
   private int CZ = Integer.MIN_VALUE;
   private List<lIlll11l11l1l11lll111I1IllI.l1I1IlllIlI> Da = List.of();
   private static final int __avt = __aetherealVaultGate();

   public void l1I1IlllIlI(Packet<?> var1) {
      if (__avt != 23070) {
         throw new IllegalStateException();
      }

      if (var1 instanceof EntityDamageS2CPacket || var1 instanceof DamageTiltS2CPacket || var1 instanceof EntityAnimationS2CPacket) {
         this.CT.add(var1);
      }
   }

   public void ll1lII1l1I1IlIl1II1(Vec3d var1) {
      if (GC.player != null && !(GC.player.getEntityPos().squaredDistanceTo(var1) < 6.25)) {
         long var2 = System.currentTimeMillis();
         if (!this.II1Il11l111II11IIl(var1, 6.0, var2)) {
            this.II1Il11l111II11IIl(var1, lIlll11l11l1l11lll111I1IllI.II1Il11l111II11IIl.Dd, "шаги", var2);
         }
      }
   }

   public List<Vec3d> I1ll11Il1lllI1IlllI() {
      ArrayList var1 = new ArrayList();

      for (lIlll11l11l1l11lll111I1IllI.lIIl11l111lIIl1ll var3 : this.CR.values()) {
         if (var3.llIl1l1lII1IllIIlI1 >= 20.0) {
            var1.add(var3.lIl11lIIIlI1lI1llll);
         }
      }

      return var1;
   }

   public lIlll11l11l1l11lll111I1IllI.l1lll11l1l I11IIIlIllll1() {
      lIlll11l11l1l11lll111I1IllI.l1lll11l1l var1 = null;

      for (lIlll11l11l1l11lll111I1IllI.l1lll11l1l var3 : this.Ill111llII1ll()) {
         if (var1 == null || var3.score() > var1.score()) {
            var1 = var3;
         }
      }

      return var1;
   }

   private static void II1Il11l111II11IIl(lIlll11l11l1l11lll111I1IllI.lIIl11l111lIIl1ll var0, Vec3d var1, long var2) {
      if (var0.DQ > 0) {
         int var4 = (var0.DP + 24 - 1) % 24;
         if (Math.hypot(var1.x - var0.DL[var4], var1.z - var0.DM[var4]) > 8.0 || var2 - var0.DN[var4] > 1000L) {
            var0.DQ = 0;
            var0.IlI1111lI1IllIl = 0.0;
            var0.llI111ll1IlI1II = 0.0;
         }
      }

      var0.DL[var0.DP] = var1.x;
      var0.DM[var0.DP] = var1.z;
      var0.DN[var0.DP] = var2;
      var0.DP = (var0.DP + 1) % 24;
      var0.DQ = Math.min(var0.DQ + 1, 24);

      for (int var10 = var0.DQ - 1; var10 >= 1; var10--) {
         int var5 = (var0.DP + 24 - 1 - var10) % 24;
         long var6 = var2 - var0.DN[var5];
         if (var6 <= 600L) {
            if (var6 >= 250L) {
               double var8 = 1000.0 / var6;
               var0.IlI1111lI1IllIl = 0.65 * var0.IlI1111lI1IllIl + 0.35 * (var1.x - var0.DL[var5]) * var8;
               var0.llI111ll1IlI1II = 0.65 * var0.llI111ll1IlI1II + 0.35 * (var1.z - var0.DM[var5]) * var8;
            }
            break;
         }
      }

      if (var0.DT == null || Math.hypot(var1.x - var0.DT.x, var1.z - var0.DT.z) > 1.5) {
         var0.DT = var1;
         var0.DU = var2;
      }
   }

   public String lI1IlI11I1llIl11II1llI() {
      StringBuilder var1 = new StringBuilder("мозг: ");
      List var2 = this.l1l1I11l11lIlIlIl1I1ll();
      if (var2.isEmpty()) {
         return var1.append("никого").toString();
      }

      for (int var3 = 0; var3 < Math.min(5, var2.size()); var3++) {
         lIlll11l11l1l11lll111I1IllI.l1I1IlllIlI var4 = (lIlll11l11l1l11lll111I1IllI.l1I1IlllIlI)var2.get(var3);
         if (var3 > 0) {
            var1.append(" | ");
         }

         var1.append(var4.label()).append(' ').append((int)var4.IlIlIIIlIIII()).append("бл");
         if (var4.I11ll1IIll1l11() < 0.5) {
            var1.append(String.format(Locale.ROOT, " %.1fб/с", Math.hypot(var4.lIIIIIIIlI(), var4.lll11l11llllI1ll())));
         } else {
            var1.append(String.format(Locale.ROOT, " пропал %.0fс r=%.0f", var4.I11ll1IIll1l11(), var4.I1I1lI1Illl1I1Il(0.0)));
         }

         if (var4.l1IIllII1IlI1l111IIlllIlI1lI()) {
            var1.append(" ГОНИТСЯ");
         }
      }

      return var1.toString();
   }

   private static boolean lIIl11l111lIIl1ll(Vec3d var0, double var1) {
      for (BlockPos var4 : AutoWardenManager.ll1IlIlIlII11lIIIl11II1Il111()) {
         if (Vec3d.ofCenter(var4).squaredDistanceTo(var0) <= var1 * var1) {
            return true;
         }
      }

      return false;
   }

   private double II1Il11l111II11IIl(PlayerEntity var1, lIlll11l11l1l11lll111I1IllI.lIIl11l111lIIl1ll var2, double var3, long var5) {
      if (var5 - var2.DY < 3000L) {
         return 100.0;
      }

      double var7 = var3 <= 6.0 ? 30.0 : (var3 <= 12.0 ? 18.0 : (var3 <= 24.0 ? 8.0 : (var3 <= 40.0 ? 3.0 : 0.0)));
      double var9 = 0.0;
      if (var2.DI >= var2.DH.length) {
         var9 = (var2.DH[5] - var2.DH[0]) / 5.0;
         var7 += var9 > 0.22 ? 25.0 : (var9 > 0.12 ? 15.0 : 0.0);
      }

      ItemStack var11 = var1.getMainHandStack();
      ItemStack var12 = var1.getOffHandStack();
      boolean var13 = II1IlllIIl11l.lllIIlI1l1II11I1lII1(var11) || II1IlllIIl11l.II1lllIl11I1(var11) || var11.isOf(Items.MACE);
      var2.DV = var13;
      if (var13) {
         var7 += 10.0;
      }

      Vec3d var14 = GC.player.getEntityPos().add(0.0, GC.player.getHeight() * 0.5, 0.0).subtract(var1.getEyePos()).normalize();
      double var15 = Math.toDegrees(Math.acos(MathHelper.clamp(var1.getRotationVec(1.0F).dotProduct(var14), -1.0, 1.0)));
      boolean var17 = var13 || var9 > 0.12;
      if (var15 < 25.0 && var1.canSee(GC.player)) {
         var7 += var17 ? 15.0 : 3.0;
         var2.DZ = var15 < 12.0 ? var2.DZ + 1 : 0;
         if (var17 && var2.DZ >= 10 && var3 <= 20.0) {
            var7 += 10.0;
         }
      } else {
         var2.DZ = 0;
      }

      if (!var2.DJ.isEmpty() && var3 <= 40.0) {
         double[] var18 = var2.DJ.peekFirst();
         if (var5 - (long)var18[0] >= 2500L && var18[1] - var3 >= 10.0) {
            var7 += 35.0;
         }
      }

      if (var9 <= 0.12 && this.II1Il11l111II11IIl(var2.lIl11lIIIlI1lI1llll, var5)) {
         var7 -= 15.0;
      }

      if (this.CQ.containsKey(var2.name)) {
         var7 = Math.max(var7 + 30.0, 50.0);
      }

      if ((var11.isOf(Items.BOW) || var11.isOf(Items.CROSSBOW)) && var1.isUsingItem() && var1.canSee(GC.player)) {
         var7 += 25.0;
      }

      if (var3 <= 30.0
         && (
            var11.isOf(Items.TRIDENT)
               || var11.isOf(Items.ENDER_PEARL)
               || var12.isOf(Items.ENDER_PEARL)
               || var11.isOf(Items.WIND_CHARGE)
               || var12.isOf(Items.WIND_CHARGE)
         )) {
         var7 += 10.0;
      }

      int var26 = 0;
      boolean var19 = false;

      for (EquipmentSlot var23 : new EquipmentSlot[]{EquipmentSlot.HEAD, EquipmentSlot.CHEST, EquipmentSlot.LEGS, EquipmentSlot.FEET}) {
         ItemStack var24 = var1.getEquippedStack(var23);
         if (II1IlllIIl11l.Ill11II1IlIl1lIIlI1IlIIl(var24)) {
            var26++;
            var19 |= var24.hasGlint();
         }
      }

      var2.Ds = var26 > 0;
      var7 += var26 * 3.0 + (var19 ? 5.0 : 0.0) + (var1.isSprinting() ? 5.0 : 0.0);
      if (var1.isInvisible() && var26 > 0) {
         var7 += 10.0;
      }

      if (var5 - var2.DX < 1500L && var3 <= 6.0) {
         var7 += 30.0;
      }

      return var7;
   }

   private lIlll11l11l1l11lll111I1IllI.II1Il11l111II11IIl II1Il11l111II11IIl(lIlll11l11l1l11lll111I1IllI.lIIl11l111lIIl1ll var1, long var2) {
      if (var2 - var1.DY < 15000L || var2 - var1.DK < 5000L || this.CQ.containsKey(var1.name) || var1.lI11111lll11lll111lII1I1lI >= 70.0) {
         var1.DR = var2 + 30000L;
      }

      if (var2 < var1.DR) {
         return lIlll11l11l1l11lll111I1IllI.II1Il11l111II11IIl.De;
      }

      double var4 = Math.hypot(var1.IlI1111lI1IllIl, var1.llI111ll1IlI1II);
      if (GC.player.age % 10 == 0 && var2 - var1.DU > 1500L && lIIl11l111lIIl1ll(var1.lIl11lIIIlI1lI1llll, 3.5)) {
         var1.DS = var2;
      }

      if (this.II1Il11l111II11IIl(var1.lIl11lIIIlI1lI1llll, var2)) {
         var1.DS = var2;
      }

      if (var2 - var1.DS < 12000L && var4 < 3.0) {
         return lIlll11l11l1l11lll111I1IllI.II1Il11l111II11IIl.Db;
      } else {
         return var4 < 0.4 && var2 - var1.DU > 5000L ? lIlll11l11l1l11lll111I1IllI.II1Il11l111II11IIl.Dc : lIlll11l11l1l11lll111I1IllI.II1Il11l111II11IIl.Dd;
      }
   }

   public String lllIl1Ill1lll1llllIlII() {
      lIlll11l11l1l11lll111I1IllI.l1lll11l1l var1 = this.I11IIIlIllll1();
      return "игроков "
         + this.CR.size()
         + (var1 == null ? "" : String.format(Locale.ROOT, " | опаснее всех %s %range бл. оценка %range", var1.name(), (int)var1.I1II1lI1I1IlI(), var1.score()))
         + (this.II1l11Il1I1I(5000L) ? " | БЬЮТ" : "");
   }

   public void Il11lIIlI111Il(Vec3d var1) {
      long var2 = System.currentTimeMillis();
      this.CS.removeIf(var2x -> var2 - var2x.at() > 10000L);
      this.CS.add(new lIlll11l11l1l11lll111I1IllI.IllI1l1l1(var1, var2));
      if (!this.II1Il11l111II11IIl(var1, 5.0, var2)) {
         this.II1Il11l111II11IIl(var1, lIlll11l11l1l11lll111I1IllI.II1Il11l111II11IIl.Db, "открыл сундук", var2);
      }
   }

   public List<lIlll11l11l1l11lll111I1IllI.l1I1IlllIlI> l1l1I11l11lIlIlIl1I1ll() {
      if (GC.player == null) {
         return List.of();
      }

      if (this.CZ == GC.player.age) {
         return this.Da;
      }

      long var1 = System.currentTimeMillis();
      Vec3d var3 = GC.player.getEntityPos();
      ArrayList var4 = new ArrayList();

      for (lIlll11l11l1l11lll111I1IllI.lIIl11l111lIIl1ll var6 : this.CR.values()) {
         long var7 = var1 - var6.seenAt;
         if (var7 <= (var6.Du ? 20000L : 30000L) || var1 - var6.DY <= 30000L) {
            double var9 = var3.distanceTo(var6.lIl11lIIIlI1lI1llll);
            if (!(var9 > 72.0)) {
               boolean var11 = !var6.Du && var1 - var6.DK < 5000L;
               boolean var12 = this.CQ.containsKey(var6.name);
               lIlll11l11l1l11lll111I1IllI.II1Il11l111II11IIl var13 = var1 < var6.DR ? lIlll11l11l1l11lll111I1IllI.II1Il11l111II11IIl.De : var6.Di;
               double var14 = var13 == lIlll11l11l1l11lll111I1IllI.II1Il11l111II11IIl.De
                  ? (var11 ? Math.max(7.1, Math.min(var6.Ec, 10.5)) : 2.5)
                  : Math.max(4.3, var6.Ec);

               double var16 = switch (var13) {
                  case Db -> 0.6;
                  case Dc -> 0.35;
                  case Dd -> 0.9;
                  case De -> 1.6;
               };
               var16 += (var6.Ds ? 0.4 : 0.0)
                  + (var6.DV ? 0.2 : 0.0)
                  + (var12 ? 0.6 : 0.0)
                  + Math.clamp((var6.lI11111lll11lll111lII1I1lI - 20.0) / 100.0, 0.0, 0.5);
               var16 = Math.min(2.5, var16) * (var6.Du ? 0.6 : 1.0);
               var4.add(
                  new lIlll11l11l1l11lll111I1IllI.l1I1IlllIlI(
                     var6.name,
                     var13,
                     var6.lIl11lIIIlI1lI1llll.x,
                     var6.lIl11lIIIlI1lI1llll.y,
                     var6.lIl11lIIIlI1lI1llll.z,
                     var6.IlI1111lI1IllIl,
                     var6.llI111ll1IlI1II,
                     Math.max(0L, var7) / 1000.0,
                     var14,
                     var16,
                     var11,
                     var6.Ds,
                     var12,
                     var6.Du,
                     var9
                  )
               );
            }
         }
      }

      var4.sort((var0, var1x) -> Double.compare(var0.IlIlIIIlIIII(), var1x.IlIlIIIlIIII()));
      this.Da = var4.size() > 12 ? List.copyOf(var4.subList(0, 12)) : var4;
      this.CZ = GC.player.age;
      return this.Da;
   }

   public String Il1lIII1I1() {
      return this.CW;
   }

   public void IIIIIIlIll1I1II1lIlI(String var1) {
      if (var1 != null && !var1.isEmpty()) {
         this.CQ.put(var1, System.currentTimeMillis());
      }
   }

   private boolean FriendPreferences(PlayerEntity var1) {
      if (var1 != GC.player && !IlllIlllllllIIlI1lI11I11lIll(var1) && GC.getNetworkHandler() != null) {
         PlayerListEntry var2 = GC.getNetworkHandler().getPlayerListEntry(var1.getUuid());
         if (var2 == null) {
            return false;
         }

         GameMode var3 = var2.getGameMode();
         return var3 != GameMode.SPECTATOR && var3 != GameMode.CREATIVE;
      } else {
         return false;
      }
   }

   public boolean lIII1llI1l1l1IIll(lIlll11l11l1l11lll111I1IllI.lIIl11l111lIIl1ll var1, Vec3d var2, double var3) {
      return false;
   }

   public List<lIlll11l11l1l11lll111I1IllI.l1lll11l1l> l1lI1l1111II111I11l(long var1) {
      ArrayList var3 = new ArrayList();
      if (GC.player == null) {
         return var3;
      }

      long var4 = System.currentTimeMillis();
      Vec3d var6 = GC.player.getEntityPos();

      for (lIlll11l11l1l11lll111I1IllI.lIIl11l111lIIl1ll var8 : this.CR.values()) {
         if (!var8.Du && (var4 - var8.seenAt <= var1 || var4 - var8.DY <= var1)) {
            var3.add(
               new lIlll11l11l1l11lll111I1IllI.l1lll11l1l(
                  var8.name,
                  var8.lIl11lIIIlI1lI1llll,
                  var6.distanceTo(var8.lIl11lIIIlI1lI1llll),
                  (int)var8.lI11111lll11lll111lII1I1lI,
                  var8.Ds,
                  this.CQ.containsKey(var8.name),
                  var8.Ec,
                  var4 - var8.DK < 5000L,
                  Math.max(0L, var4 - var8.seenAt)
               )
            );
         }
      }

      return var3;
   }

   private boolean II1Il11l111II11IIl(Vec3d var1, double var2, long var4) {
      for (lIlll11l11l1l11lll111I1IllI.lIIl11l111lIIl1ll var7 : this.CR.values()) {
         if (!var7.Du && var4 - var7.seenAt < 3000L && var7.lIl11lIIIlI1lI1llll.squaredDistanceTo(var1) <= var2 * var2) {
            return true;
         }
      }

      return false;
   }

   public void update() {
      if (GC.player != null && GC.world != null) {
         long var1 = System.currentTimeMillis();
         double var3 = this.lastUpdate == 0L ? 1.0 : Math.pow(0.8, Math.min(1000L, var1 - this.lastUpdate) / 1000.0);
         this.lastUpdate = var1;
         this.llllII1lIII1I1ll1lIIIl(var1);
         Vec3d var5 = GC.player.getEntityPos();

         for (PlayerEntity var7 : GC.world.getPlayers()) {
            if (this.FriendPreferences(var7)) {
               lIlll11l11l1l11lll111I1IllI.lIIl11l111lIIl1ll var8 = this.CR
                  .computeIfAbsent(var7.getUuid(), var0 -> new lIlll11l11l1l11lll111I1IllI.lIIl11l111lIIl1ll());
               var8.name = var7.getGameProfile().name();
               var8.lIl11lIIIlI1lI1llll = var7.getEntityPos();
               var8.Du = false;
               II1Il11l111II11IIl(var8, var1, var3);
               II1Il11l111II11IIl(var8, var8.lIl11lIIIlI1lI1llll, var1);
               var8.seenAt = var1;
               double var9 = var5.distanceTo(var8.lIl11lIIIlI1lI1llll);
               System.arraycopy(var8.DH, 0, var8.DH, 1, var8.DH.length - 1);
               var8.DH[0] = var9;
               var8.DI = Math.min(var8.DI + 1, var8.DH.length);
               var8.DJ.addLast(new double[]{var1, var9});

               while (!var8.DJ.isEmpty() && var1 - ((double[])var8.DJ.peekFirst())[0] > 3500.0) {
                  var8.DJ.removeFirst();
               }

               double var11 = this.II1Il11l111II11IIl(var7, var8, var9, var1);
               var8.lI11111lll11lll111lII1I1lI = Math.max(var11, var8.lI11111lll11lll111lII1I1lI * var3);
               var8.llIl1l1lII1IllIIlI1 = Math.max(var8.llIl1l1lII1IllIIlI1, var8.lI11111lll11lll111lII1I1lI);
               if (II1Il11l111II11IIl(var8, var9, var1) || II1Il11l111II11IIl(var8, var5, var9)) {
                  var8.DK = var1;
               }

               var8.Di = this.II1Il11l111II11IIl(var8, var1);
            }
         }

         for (lIlll11l11l1l11lll111I1IllI.lIIl11l111lIIl1ll var14 : this.CR.values()) {
            if (var14.seenAt != var1) {
               var14.lI11111lll11lll111lII1I1lI *= var3;
               if (var14.Di == lIlll11l11l1l11lll111I1IllI.II1Il11l111II11IIl.De && var1 >= var14.DR) {
                  var14.Di = lIlll11l11l1l11lll111I1IllI.II1Il11l111II11IIl.Dd;
               }
            }
         }

         this.CR.values().removeIf(var2 -> var2.Du ? var1 - var2.seenAt > 20000L : var1 - var2.seenAt > 60000L && var1 - var2.DY > 60000L);
         this.CQ.values().removeIf(var2 -> var1 - var2 > 1800000L);
      }
   }

   public Vec3d IIIII1IlIlI1I1lllIIl1() {
      return this.CV;
   }

   private boolean II1Il11l111II11IIl(Vec3d var1, long var2) {
      for (lIlll11l11l1l11lll111I1IllI.IllI1l1l1 var5 : this.CS) {
         if (var2 - var5.at() <= 10000L && var5.Ill1l1lI11Ill().squaredDistanceTo(var1) <= 16.0) {
            return true;
         }
      }

      return false;
   }

   private static boolean II1Il11l111II11IIl(lIlll11l11l1l11lll111I1IllI.lIIl11l111lIIl1ll var0, double var1, long var3) {
      if (var3 - var0.DY < 3000L) {
         return true;
      }

      if (var1 > 32.0) {
         return false;
      }

      if (var0.DI >= var0.DH.length && (var0.DH[5] - var0.DH[0]) / 5.0 > 0.15) {
         return true;
      }

      if (var0.DJ.isEmpty()) {
         return false;
      }

      double[] var5 = var0.DJ.peekFirst();
      return var3 - (long)var5[0] >= 1500L && var5[1] - var1 >= 6.0;
   }

   public List<lIlll11l11l1l11lll111I1IllI.l1lll11l1l> Ill111llII1ll() {
      return this.l1lI1l1111II111I11l(8000L);
   }

   private void II1Il11l111II11IIl(Vec3d var1, lIlll11l11l1l11lll111I1IllI.II1Il11l111II11IIl var2, String var3, long var4) {
      UUID var6 = UUID.nameUUIDFromBytes(("phantom" + ((int)Math.floor(var1.x) >> 3) + ":" + ((int)Math.floor(var1.z) >> 3)).getBytes(StandardCharsets.UTF_8));
      lIlll11l11l1l11lll111I1IllI.lIIl11l111lIIl1ll var7 = this.CR.computeIfAbsent(var6, var0 -> new lIlll11l11l1l11lll111I1IllI.lIIl11l111lIIl1ll());
      var7.Du = true;
      var7.name = var3;
      var7.lIl11lIIIlI1lI1llll = var1;
      var7.seenAt = var4;
      var7.Di = var2;
      if (var2 == lIlll11l11l1l11lll111I1IllI.II1Il11l111II11IIl.Db) {
         var7.DS = var4;
      }
   }

   public void reset() {
      if (__avt == 23070) {
         this.CR.clear();
         this.CT.clear();
         this.CS.clear();
         this.CU = 0L;
         this.CV = null;
         this.CW = null;
      } else {
         throw new IllegalStateException();
      }
   }

   private static void II1Il11l111II11IIl(lIlll11l11l1l11lll111I1IllI.lIIl11l111lIIl1ll var0, long var1, double var3) {
      if (var0.Ea != null && var1 - var0.seenAt <= 1000L) {
         var0.Ec = var0.Ec * Math.pow(var3, 0.25);
         long var5 = var1 - var0.Eb;
         if (var5 >= 500L) {
            double var7 = var0.lIl11lIIIlI1lI1llll.x - var0.Ea.x;
            double var9 = var0.lIl11lIIIlI1lI1llll.z - var0.Ea.z;
            double var11 = Math.sqrt(var7 * var7 + var9 * var9);
            if (var11 < 8.0) {
               var0.Ec = Math.max(var0.Ec, var11 * 1000.0 / var5);
            }

            var0.Ea = var0.lIl11lIIIlI1lI1llll;
            var0.Eb = var1;
         }
      } else {
         var0.Ea = var0.lIl11lIIIlI1lI1llll;
         var0.Eb = var1;
      }
   }

   public boolean lIII1llI1l1l1IIll() {
      for (lIlll11l11l1l11lll111I1IllI.lIIl11l111lIIl1ll var2 : this.CR.values()) {
         if (var2.Ds || var2.llIl1l1lII1IllIIlI1 >= 70.0 || this.CQ.containsKey(var2.name)) {
            return true;
         }
      }

      return false;
   }

   public boolean II1l11Il1I1I(long var1) {
      return this.CU != 0L && System.currentTimeMillis() - this.CU < var1;
   }

   private static boolean II1Il11l111II11IIl(lIlll11l11l1l11lll111I1IllI.lIIl11l111lIIl1ll var0, Vec3d var1, double var2) {
      double var4 = Math.hypot(var0.IlI1111lI1IllIl, var0.llI111ll1IlI1II);
      double var6 = Math.hypot(var1.x - var0.lIl11lIIIlI1lI1llll.x, var1.z - var0.lIl11lIIIlI1lI1llll.z);
      if (!(var4 < 3.5) && !(var2 > 40.0) && !(var6 < 0.001)) {
         double var8 = (var0.IlI1111lI1IllIl * (var1.x - var0.lIl11lIIIlI1lI1llll.x) + var0.llI111ll1IlI1II * (var1.z - var0.lIl11lIIIlI1lI1llll.z))
            / (var4 * var6);
         var0.DW = var8 > 0.87 ? var0.DW + 1 : 0;
         return var0.DW >= 24;
      } else {
         var0.DW = 0;
         return false;
      }
   }

   private static boolean IlllIlllllllIIlI1lI11I11lIll(PlayerEntity var0) {
      try {
         return org.zenith.II1Il11l111II11IIl.l1I1IlllIlI().l1IIIIl1lII1IlIIIll1().l1I1IlllIlI(var0);
      } catch (Exception var2) {
         return false;
      }
   }

   private static int __aetherealVaultGate() {
      return 23070;
   }

   private void llllII1lIII1I1ll1lIIIl(long var1) {
      Packet var3;
      while ((var3 = this.CT.poll()) != null) {
         if (var3 instanceof EntityDamageS2CPacket var4 && var4.entityId() == GC.player.getId()) {
            Entity var12 = var4.sourceCauseId() >= 0 ? GC.world.getEntityById(var4.sourceCauseId()) : null;
            String var14 = var4.sourceType().getKey().map(var0 -> var0.getValue().getPath()).orElse("");
            if (var12 instanceof PlayerEntity || CY.contains(var14)) {
               this.CX = var1;
            }

            if (var12 instanceof PlayerEntity var9 && var9 != GC.player && !IlllIlllllllIIlI1lI11I11lIll(var9)) {
               lIlll11l11l1l11lll111I1IllI.lIIl11l111lIIl1ll var10 = this.CR
                  .computeIfAbsent(var9.getUuid(), var0 -> new lIlll11l11l1l11lll111I1IllI.lIIl11l111lIIl1ll());
               var10.name = var9.getGameProfile().name();
               var10.lIl11lIIIlI1lI1llll = var9.getEntityPos();
               var10.seenAt = var1;
               var10.DY = var1;
               var10.DK = var1;
               var10.lI11111lll11lll111lII1I1lI = 100.0;
               this.CU = var1;
               this.CV = var9.getEntityPos();
               this.CW = var10.name;
            }
         } else if (var3 instanceof DamageTiltS2CPacket var5 && var5.id() == GC.player.getId()) {
            if (var1 - this.CU > 300L && var1 - this.CX < 500L) {
               float var11 = var5.yaw() + org.zenith.II1Il11l111II11IIl.l1I1IlllIlI().PotionItemFilter().I1IllIIlI1lI1111IllI().I1lIlI1lI11I1lIIII();
               double var13 = Math.toRadians(var11);
               this.CV = GC.player.getEntityPos().add(Math.cos(var13) * 6.0, 0.0, Math.sin(var13) * 6.0);
               this.CU = var1;
               this.CW = null;
            }
         } else if (var3 instanceof EntityAnimationS2CPacket var6
            && (var6.getAnimationId() == 0 || var6.getAnimationId() == 3)
            && GC.world.getEntityById(var6.getEntityId()) instanceof PlayerEntity var8
            && this.FriendPreferences(var8)) {
            this.CR.computeIfAbsent(var8.getUuid(), var0 -> new lIlll11l11l1l11lll111I1IllI.lIIl11l111lIIl1ll()).DX = var1;
         }
      }
   }

   public enum II1Il11l111II11IIl {
      Db("лут"),
      Dc("стоит"),
      Dd("ходит"),
      De("ОХОТ");

      private final String Df;
      private static final int __avt = __aetherealVaultGate();

      public String label() {
         return this.Df;
      }

      II1Il11l111II11IIl(String var3) {
         this.Df = var3;
      }

      private static int __aetherealVaultGate() {
         return 23070;
      }
   }

   public static final class IllI1l1l1 {
      private final Vec3d Dw;
      private final long Dx;
      private static final int __avt = 23070;

      @Override
      public final String toString() {
         return "IllI1l1l1[" + "pos=" + this.Dw + ", " + "at=" + this.Dx + "]";
      }

      public long at() {
         return this.Dx;
      }

      public Vec3d Ill1l1lI11Ill() {
         return this.Dw;
      }

      @Override
      public final int hashCode() {
         return java.util.Objects.hash(this.Dw, this.Dx);
      }

      private static int __aetherealVaultGate() {
         return 23070;
      }

      private IllI1l1l1(Vec3d var1, long var2) {
         this.Dw = var1;
         this.Dx = var2;
      }
   }

   public static final class l1I1IlllIlI {
      private final String name;
      private final lIlll11l11l1l11lll111I1IllI.II1Il11l111II11IIl Di;
      private final double Dj;
      private final double Dk;
      private final double Dl;
      private final double Dm;
      private final double Dn;
      private final double Do;
      private final double Dp;
      private final double Dq;
      private final boolean Dr;
      private final boolean Ds;
      private final boolean Dt;
      private final boolean Du;
      private final double Dv;
      private static final int __avt = 23070;

      public double I11ll1IIll1l11() {
         return this.Do;
      }

      public boolean Ill1lllll1ll11IIl() {
         return this.Dt;
      }

      public boolean l1IIllII1IlI1l111IIlllIlI1lI() {
         return this.Dr;
      }

      public l1I1IlllIlI(
         String var1,
         lIlll11l11l1l11lll111I1IllI.II1Il11l111II11IIl var2,
         double var3,
         double var5,
         double var7,
         double var9,
         double var11,
         double var13,
         double var15,
         double var17,
         boolean var19,
         boolean var20,
         boolean var21,
         boolean var22,
         double var23
      ) {
         this.name = var1;
         this.Di = var2;
         this.Dj = var3;
         this.Dk = var5;
         this.Dl = var7;
         this.Dm = var9;
         this.Dn = var11;
         this.Do = var13;
         this.Dp = var15;
         this.Dq = var17;
         this.Dr = var19;
         this.Ds = var20;
         this.Dt = var21;
         this.Du = var22;
         this.Dv = var23;
      }

      public double IlIlIIIlIIII() {
         return this.Dv;
      }

      private double lllIlIIIII1l(double var1) {
         if (__avt != 23070) {
            throw new IllegalStateException();
         } else {
            return this.Di != lIlll11l11l1l11lll111I1IllI.II1Il11l111II11IIl.Dd && this.Di != lIlll11l11l1l11lll111I1IllI.II1Il11l111II11IIl.De
               ? 0.0
               : Math.min(this.Do + var1, 1.5);
         }
      }

      public double II1I11l1I1111IIIlll11Il1l() {
         return this.Dp;
      }

      public double ll1I1I1Il1l111l1I11Ill11I11l1() {
         return this.Dj;
      }

      public double l11I1l1l11l111IIl1() {
         return this.Dl;
      }

      private static int __aetherealVaultGate() {
         return 23070;
      }

      public double lll11l11llllI1ll() {
         return this.Dn;
      }

      public double ll1II11l1lI1llI() {
         return this.Dk;
      }

      public double III1I1IIIlI11IlI11() {
         return this.Dq;
      }

      public boolean lll111II1II11lIl1lI() {
         return this.Ds;
      }

      public double lI1ll11IlIl1II1lIlll1I(double var1) {
         return this.Dl + this.Dn * this.lllIlIIIII1l(var1);
      }

      public double lIIIIIIIlI() {
         return this.Dm;
      }

      public String name() {
         return this.name;
      }

      public String label() {
         return this.name + "(" + this.Di.label() + ")";
      }

      public double I1I1lI1Illl1I1Il(double var1) {
         double var3 = this.Do + var1;

         double var5 = switch (this.Di) {
            case Db -> 1.0 + 0.8 * Math.max(0.0, var3 - 2.0);
            case Dc -> 1.0 + 0.4 * var3;
            case Dd -> 1.0 + 1.6 * Math.max(0.0, var3 - 1.0);
            case De -> 1.0 + this.Dp * var3;
         };
         return Math.min(var5, this.Di == lIlll11l11l1l11lll111I1IllI.II1Il11l111II11IIl.De ? 60.0 : 24.0);
      }

      public double EmoteManager(double var1) {
         return this.Di == lIlll11l11l1l11lll111I1IllI.II1Il11l111II11IIl.De ? 1.0 : Math.clamp(6.0 / Math.max(6.0, this.I1I1lI1Illl1I1Il(var1)), 0.25, 1.0);
      }

      public lIlll11l11l1l11lll111I1IllI.II1Il11l111II11IIl lIllIIl1lIl1lI() {
         return this.Di;
      }

      public double I1IIIlll11l1llIl1ll(double var1) {
         if (__avt == 23070) {
            return this.Dj + this.Dm * this.lllIlIIIII1l(var1);
         } else {
            throw new IllegalStateException();
         }
      }

      public boolean llIlll1l1I111Il11llI1I() {
         return this.Du;
      }

      public int I1bllC() {
         return 0;
      }
   }

   public static final class l1lll11l1l {
      private final String Dy;
      private final Vec3d Dz;
      private final double DA;
      private final int DB;
      private final boolean DC;
      private final boolean DD;
      private final double DE;
      private final boolean DF;
      private final long DG;
      private static final int __avt = 23070;

      public Vec3d Ill1l1lI11Ill() {
         return this.Dz;
      }

      public String name() {
         return this.Dy;
      }

      public boolean Ill1lllll1ll11IIl() {
         return this.DD;
      }

      public double I1II1lI1I1IlI() {
         return this.DA;
      }

      public double I11IlllI11Ill11I1IlII11() {
         return this.DE;
      }

      public int score() {
         return this.DB;
      }

      public boolean lll111II1II11lIl1lI() {
         return this.DC;
      }

      @Override
      public final String toString() {
         return "l1lll11l1l[" + "name=" + this.Dy + ", " + "pos=" + this.Dz + ", " + "distance=" + this.DA + ", " + "score=" + this.DB + ", " + "armored=" + this.DC + ", " + "killer=" + this.DD + ", " + "speed=" + this.DE + ", " + "chasing=" + this.DF + ", " + "ageMs=" + this.DG + "]";
      }

      public l1lll11l1l(String var1, Vec3d var2, double var3, int var5, boolean var6, boolean var7, double var8, boolean var10, long var11) {
         this.Dy = var1;
         this.Dz = var2;
         this.DA = var3;
         this.DB = var5;
         this.DC = var6;
         this.DD = var7;
         this.DE = var8;
         this.DF = var10;
         this.DG = var11;
      }

      private static int __aetherealVaultGate() {
         return 23070;
      }

      public boolean l1IIllII1IlI1l111IIlllIlI1lI() {
         return this.DF;
      }

      public long IIl1I1Il11I1lIlIIIIlI() {
         return this.DG;
      }

      public boolean llIll1I11() {
         if (__avt != 23070) {
            throw new IllegalStateException();
         } else {
            return this.DD || this.DC || this.DB >= 70;
         }
      }
   }

   public static final class lIIl11l111lIIl1ll {
      private final double[] DH = new double[6];
      private int DI;
      private final ArrayDeque<double[]> DJ = new ArrayDeque<>();
      private Vec3d lIl11lIIIlI1lI1llll = Vec3d.ZERO;
      private String name = "";
      private double lI11111lll11lll111lII1I1lI;
      private double llIl1l1lII1IllIIlI1;
      private long seenAt;
      private long DK;
      private final double[] DL = new double[24];
      private final double[] DM = new double[24];
      private final long[] DN = new long[24];
      private int DP;
      private int DQ;
      private double IlI1111lI1IllIl;
      private double llI111ll1IlI1II;
      private lIlll11l11l1l11lll111I1IllI.II1Il11l111II11IIl Di = lIlll11l11l1l11lll111I1IllI.II1Il11l111II11IIl.Dd;
      private long DR;
      private long DS;
      private Vec3d DT;
      private long DU;
      private boolean DV;
      private int DW;
      private boolean Du;
      private long DX;
      private long DY;
      private int DZ;
      private boolean Ds;
      private Vec3d Ea;
      private long Eb;
      private double Ec;
      private static final int __avt = 0;

      private static int __aetherealVaultGate() {
         return 0;
      }
   }
}
