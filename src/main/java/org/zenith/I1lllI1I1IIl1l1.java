package org.zenith;

import com.darkmagician6.eventapi.EventManager;
import com.darkmagician6.eventapi.EventTarget;
import net.minecraft.client.network.ClientPlayerEntity;
import net.minecraft.client.world.ClientWorld;
import net.minecraft.entity.Entity;
import net.minecraft.entity.EntityPose;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.Box;
import net.minecraft.util.math.MathHelper;
import net.minecraft.util.math.Vec3d;
import net.minecraft.world.World;
import net.minecraft.world.Heightmap.Type;
import net.minecraft.world.chunk.ChunkStatus;
import net.minecraft.world.chunk.WorldChunk;

public final class I1lllI1I1IIl1l1 implements Globals {
   public static final double xr = -66.0;
   private static final double xs = 80.0;
   private static final double xt = 200.0;
   private static final double xu = 0.001;
   private static final double xv = 0.5;
   private static final double xw = 16.0;
   private static final int xx = 2;
   private static final int xy = 100;
   private static final int xz = 12000;
   private static final String xA = "minecraft:world_spawn";
   private static final I1lllI1I1IIl1l1 xB = new I1lllI1I1IIl1l1();
   private static Vec3d xC;
   private static Vec3d xD;
   private static int cooldown;
   private static int I1lIlIllIl1I11I1;
   private static int xE;
   private static boolean xF;
   private static boolean xG;
   private static double IIIIIIIIIl1IIlIIllllI1l1II11I;
   private static double xH;
   private static Object owner;
   private static ClientWorld xI;
   private static ClientPlayerEntity xJ;
   private static final int __avt = __aetherealVaultGate();

   public static boolean II1Il11l111II11IIl(Object var0, double var1, double var3, boolean var5) {
      if (NbtItemFilter(var0) && ModeSetting() && Il1II11Ill1Il11l1llIl11lIIIIl(new Vec3d(var1, -66.0, var3))) {
         PotionItemFilter(var0);
         xF = true;
         xG = var5;
         IIIIIIIIIl1IIlIIllllI1l1II11I = var1;
         xH = var3;
         Vec3d var6 = GC.player.getEntityPos();
         Vec3d var7 = l11Il1Il1IIl(var6);
         if (lIl11I1111lIll1lIll(var6.y)) {
            xD = PotionItemFilter(var6.x, var6.z);
         } else if (l11II1IIl1IIlIll1IIl(var6, var7)) {
            Il11I1lI1llll1I1111ll(l1lll11l1l(var6.x, var6.y, var6.z, -66.0));
         } else {
            Il11I1lI1llll1I1111ll(var7);
            xD = PotionItemFilter(var6.x, var6.z);
         }

         cooldown = 2;
         return true;
      } else {
         return false;
      }
   }

   private static Double I1l1llll1llIlIl1II11II(double var0, double var2) {
      if (!CaptchaLogger(var0, var2)) {
         return null;
      }

      int var4 = GC.world.getTopY(Type.WORLD_SURFACE, MathHelper.floor(var0), MathHelper.floor(var2));
      if (var4 <= GC.world.getBottomY() + 1) {
         return null;
      }

      while (var4 <= GC.world.getTopYInclusive()) {
         if (ItemFilter(var0, var4, var2)) {
            return (double)var4;
         }

         var4++;
      }

      return null;
   }

   public static boolean ItemFilter(Object var0) {
      return isActive() && owner == var0;
   }

   public static boolean II1Il11l111II11IIl(Object var0, Vec3d var1) {
      return NbtItemFilter(var0) && ModeSetting() && l1I1IlllIlI(var0, var1);
   }

   private static Vec3d PotionItemFilter(double var0, double var2) {
      double var4 = IIIIIIIIIl1IIlIIllllI1l1II11I - var0;
      double var6 = xH - var2;
      double var8 = Math.hypot(var4, var6);
      if (var8 <= 0.001) {
         return null;
      } else {
         return var8 <= 80.0 ? new Vec3d(IIIIIIIIIl1IIlIIllllI1l1II11I, -66.0, xH) : new Vec3d(var0 + var4 / var8 * 80.0, -66.0, var2 + var6 / var8 * 80.0);
      }
   }

   private static void PotionItemFilter(Object var0) {
      owner = var0;
      xI = GC.world;
      xJ = GC.player;
   }

   private static boolean CosmeticsLoader(int var0, int var1) {
      return GC.world.getChunkManager().getChunk(var0, var1, ChunkStatus.FULL, false) instanceof WorldChunk;
   }

   private static void lIIIlIlI1IIII1Ill1llI1Il() {
      if (!Il1II11Ill1Il11l1llIl11lIIIIl(new Vec3d(IIIIIIIIIl1IIlIIllllI1l1II11I, -66.0, xH))) {
         reset();
      } else if (!I1IIl1llll11lll()) {
         Vec3d var0 = GC.player.getEntityPos();
         if (Math.hypot(var0.x - IIIIIIIIIl1IIlIIllllI1l1II11I, var0.z - xH) > 0.5) {
            l1l1I1I1II1Il1l1lI(var0);
         } else if (xG) {
            if (lIl11I1111lIll1lIll(var0.y)) {
               reset();
            } else {
               Il11I1lI1llll1I1111ll(l1lll11l1l(var0.x, var0.y, var0.z, -66.0));
               cooldown = 2;
            }
         } else {
            Il1lI1l1I1II1I1IIIllI(var0);
         }
      }
   }

   private static void Il1lI1l1I1II1I1IIIllI(Vec3d var0) {
      Double var1 = I1l1llll1llIlIl1II11II(IIIIIIIIIl1IIlIIllllI1l1II11I, xH);
      if (var1 != null) {
         if (ItemFilter(IIIIIIIIIl1IIlIIllllI1l1II11I, var0.y, xH) && Math.abs(var0.y - var1) <= 1.0) {
            reset();
         } else {
            Vec3d var2 = l1lll11l1l(IIIIIIIIIl1IIlIIllllI1l1II11I, var0.y, xH, var1);
            if (lIl11I1111lIll1lIll(var2.y)) {
               ConfigManager(var2);
            } else {
               xD = var2;
               cooldown = 2;
            }
         }
      }
   }

   private static boolean lIIl11l111lIIl1ll(double var0, double var2, double var4, double var6) {
      int var8 = Math.min(MathHelper.floor(var0), MathHelper.floor(var4)) >> 4;
      int var9 = Math.max(MathHelper.floor(var0), MathHelper.floor(var4)) >> 4;
      int var10 = Math.min(MathHelper.floor(var2), MathHelper.floor(var6)) >> 4;
      int var11 = Math.max(MathHelper.floor(var2), MathHelper.floor(var6)) >> 4;

      for (int var12 = var8; var12 <= var9; var12++) {
         for (int var13 = var10; var13 <= var11; var13++) {
            if (!CosmeticsLoader(var12, var13)) {
               return false;
            }
         }
      }

      return true;
   }

   private static boolean CosmeticsLoader(Vec3d var0) {
      return GC.player != null && GC.world != null && Il1II11Ill1Il11l1llIl11lIIIIl(var0) && ItemFilter(var0.x, var0.y, var0.z);
   }

   private static boolean CaptchaLogger(double var0, double var2) {
      return CosmeticsLoader(MathHelper.floor(var0) >> 4, MathHelper.floor(var2) >> 4);
   }

   private I1lllI1I1IIl1l1() {
   }

   private static Vec3d SkullItemFilter(double var0, double var2) {
      Vec3d var4 = PotionItemFilter(var0, var2);
      if (var4 != null && !lIIl11l111lIIl1ll(var0, var2, var4.x, var4.z)) {
         double var5 = var4.x - var0;
         double var7 = var4.z - var2;
         double var9 = Math.hypot(var5, var7);
         double var11 = var5 / var9;
         double var13 = var7 / var9;
         double var15 = 0.0;

         for (double var17 = 16.0; var17 < var9 && lIIl11l111lIIl1ll(var0, var2, var0 + var11 * var17, var2 + var13 * var17); var17 += 16.0) {
            var15 = var17;
         }

         return var15 < 16.0 ? null : new Vec3d(var0 + var11 * var15, -66.0, var2 + var13 * var15);
      } else {
         return var4;
      }
   }

   private static void ConfigManager(Vec3d var0) {
      xD = var0;
      Il11I1lI1llll1I1111ll(l11Il1Il1IIl(GC.player.getEntityPos()));
      cooldown = 2;
   }

   private static boolean NbtItemFilter(Object var0) {
      if (var0 != null && isActive() && owner != var0) {
         return false;
      }

      reset();
      return true;
   }

   private static int __aetherealVaultGate() {
      return 23070;
   }

   private static boolean IIlIlll11I1III1IIlIl111111ll(Entity var0) {
      Vec3d var1 = var0.getEntityPos();
      Box var2 = GC.player.getDimensions(EntityPose.STANDING).getBoxAt(var1);
      return Il1II11Ill1Il11l1llIl11lIIIIl(var1)
         && lIIl11l111lIIl1ll(var2.minX, var2.minZ, var2.maxX, var2.maxZ)
         && !GC.world.getBlockCollisions(GC.player, var2).iterator().hasNext();
   }

   @EventTarget(0)
   public void onPlayerTick(PlayerTickEvent var1) {
      if (isActive()) {
         if (++I1lIlIllIl1I11I1 <= 100 && ++xE <= 12000) {
            if (cooldown > 0) {
               cooldown--;
            } else if (xF) {
               lIIIlIlI1IIII1Ill1llI1Il();
            } else {
               if (Il1II11Ill1Il11l1llIl11lIIIIl(xC) && I1II1Il1I1ll11Il1I1llI11(xC) && !l11II1IIl1IIlIll1IIl(GC.player.getEntityPos(), xC)) {
                  Il11I1lI1llll1I1111ll(xC);
               }

               reset();
            }
         } else {
            if (owner == null) {
               I11IlIlI1II111IIIlIIlI1l.SimulatedPlayerInput("Телепорт остановлен: маршрут недоступен или чанки не загрузились");
            }

            reset();
         }
      }
   }

   private static boolean lIIl11l111lIIl1ll(Object var0) {
      return false;
   }

   private static Vec3d l11Il1Il1IIl(Vec3d var0) {
      return new Vec3d(var0.x, -66.0, var0.z);
   }

   public static boolean IlIlII1l1lI1I1l1III1llllI1111(Object var0) {
      if (NbtItemFilter(var0) && ModeSetting()) {
         Vec3d var1 = GC.player.getEntityPos();
         Vec3d var2 = l11Il1Il1IIl(var1);
         if (Il1II11Ill1Il11l1llIl11lIIIIl(var2) && !l11II1IIl1IIlIll1IIl(var1, var2)) {
            Il11I1lI1llll1I1111ll(var2);
            return true;
         } else {
            return false;
         }
      } else {
         return false;
      }
   }

   private static void reset() {
      xC = null;
      xD = null;
      cooldown = 0;
      I1lIlIllIl1I11I1 = 0;
      xE = 0;
      xF = false;
      xG = false;
      IIIIIIIIIl1IIlIIllllI1l1II11I = 0.0;
      xH = 0.0;
      owner = null;
      xI = null;
      xJ = null;
   }

   private static boolean I1II1Il1I1ll11Il1I1llI11(Vec3d var0) {
      Box var1 = GC.player.getDimensions(EntityPose.STANDING).getBoxAt(var0);
      return lIIl11l111lIIl1ll(var1.minX, var1.minZ, var1.maxX, var1.maxZ);
   }

   public static void Illll1l1l1Il(Object var0) {
      if (ItemFilter(var0)) {
         reset();
      }
   }

   public static boolean isActive() {
      if (__avt != 23070) {
         throw new IllegalStateException();
      }

      if ((xC != null || xF) && (!ModeSetting() || xI != GC.world || xJ != GC.player)) {
         reset();
      }

      return xC != null || xF;
   }

   public static boolean ModeSetting() {
      if (__avt != 23070) {
         throw new IllegalStateException();
      } else {
         return GC.player != null
            && GC.world != null
            && GC.player.isAlive()
            && !GC.player.isRemoved()
            && GC.player.getAbilities().flying
            && !"minecraft:world_spawn".equals(GC.world.getRegistryKey().getValue().toString());
      }
   }

   private static void l1l1I1I1II1Il1l1lI(Vec3d var0) {
      if (!lIl11I1111lIll1lIll(var0.y)) {
         Il11I1lI1llll1I1111ll(l1lll11l1l(var0.x, var0.y, var0.z, -66.0));
         cooldown = 2;
      } else {
         Vec3d var1 = SkullItemFilter(var0.x, var0.z);
         if (var1 != null) {
            ConfigManager(var1);
         }
      }
   }

   public static boolean I111IIll11l(Entity var0) {
      reset();
      return var0 != null
         && ModeSetting()
         && var0.getEntityWorld() == GC.world
         && !var0.isRemoved()
         && IIlIlll11I1III1IIlIl111111ll(var0)
         && l1I1IlllIlI(null, var0.getEntityPos());
   }

   static {
      EventManager.register(xB);
   }

   private static void Il11I1lI1llll1I1111ll(Vec3d var0) {
      if (GC.player.getEntityPos().squaredDistanceTo(var0) > 1.0E-6) {
         I1lIlIllIl1I11I1 = 0;
      }

      GC.player.setVelocity(Vec3d.ZERO);
      GC.player.setPosition(var0.x, var0.y, var0.z);
   }

   public static Vec3d lI11II1lI11llI1I1lIIl(Vec3d var0) {
      if (CosmeticsLoader(var0)) {
         return var0;
      }

      if (var0 != null && GC.player != null && GC.world != null && Il1II11Ill1Il11l1llIl11lIIIIl(var0)) {
         for (int var1 = 1; var1 <= 2; var1++) {
            Vec3d var2 = var0.add(0.0, var1, 0.0);
            if (CosmeticsLoader(var2)) {
               return var2;
            }
         }

         return null;
      } else {
         return null;
      }
   }

   private static boolean I1IIl1llll11lll() {
      if (xD == null) {
         return false;
      }

      Vec3d var0 = GC.player.getEntityPos();
      if (!Il1II11Ill1Il11l1llIl11lIIIIl(xD) || l11II1IIl1IIlIll1IIl(var0, xD)) {
         xD = null;
         return true;
      }

      if (!lIl11I1111lIll1lIll(var0.y) && lIl11I1111lIll1lIll(xD.y)) {
         xD = null;
         l1l1I1I1II1Il1l1lI(var0);
         return true;
      }

      if (lIl11I1111lIll1lIll(xD.y)) {
         if (!lIIl11l111lIIl1ll(var0.x, var0.z, xD.x, xD.z)) {
            xD = SkullItemFilter(var0.x, var0.z);
            if (xD == null) {
               return true;
            }
         }
      } else if (!CaptchaLogger(xD.x, xD.z)) {
         return true;
      }

      Il11I1lI1llll1I1111ll(xD);
      xD = null;
      cooldown = 2;
      return true;
   }

   public static boolean StoreManager(Vec3d var0) {
      if (ModeSetting() && Il1II11Ill1Il11l1llIl11lIIIIl(var0) && I1II1Il1I1ll11Il1I1llI11(var0)) {
         Vec3d var1 = GC.player.getEntityPos();
         Vec3d var2 = l11Il1Il1IIl(var1);
         return Il1II11Ill1Il11l1llIl11lIIIIl(var2) && !l11II1IIl1IIlIll1IIl(var1, var2) && !l11II1IIl1IIlIll1IIl(var2, var0);
      } else {
         return false;
      }
   }

   private static boolean l1I1IlllIlI(Object var0, Vec3d var1) {
      if (!StoreManager(var1)) {
         return false;
      }

      PotionItemFilter(var0);
      xC = var1;
      cooldown = 2;
      Il11I1lI1llll1I1111ll(l11Il1Il1IIl(GC.player.getEntityPos()));
      return true;
   }

   private static boolean lIl11I1111lIll1lIll(double var0) {
      return Math.abs(var0 - -66.0) <= 0.001;
   }

   private static boolean Il1II11Ill1Il11l1llIl11lIIIIl(Vec3d var0) {
      if (var0 != null && Double.isFinite(var0.x) && Double.isFinite(var0.y) && Double.isFinite(var0.z)) {
         BlockPos var1 = BlockPos.ofFloored(var0);
         return World.isValid(var1) && GC.world.getWorldBorder().contains(var1);
      } else {
         return false;
      }
   }

   private static boolean l11II1IIl1IIlIll1IIl(Vec3d var0, Vec3d var1) {
      return Math.hypot(var0.x - var1.x, var0.z - var1.z) > 80.001 || Math.abs(var0.y - var1.y) > 200.001;
   }

   private static Vec3d l1lll11l1l(double var0, double var2, double var4, double var6) {
      double var8 = var6 - var2;
      return new Vec3d(var0, Math.abs(var8) <= 200.0 ? var6 : var2 + Math.copySign(200.0, var8), var4);
   }

   public static boolean l1I1ll11Ill11I1II1I1Il() {
      return GC.player != null && lIl11I1111lIll1lIll(GC.player.getY());
   }

   private static boolean ItemFilter(double var0, double var2, double var4) {
      Box var6 = GC.player.getDimensions(EntityPose.STANDING).getBoxAt(var0, var2, var4);
      return lIIl11l111lIIl1ll(var6.minX, var6.minZ, var6.maxX, var6.maxZ) && !GC.world.getBlockCollisions(GC.player, var6).iterator().hasNext();
   }
}
