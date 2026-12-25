package org.zenith.client.modules.impl.player;

import com.darkmagician6.eventapi.EventTarget;
import java.util.List;
import java.util.Locale;
import java.util.concurrent.ThreadLocalRandom;
import java.util.concurrent.atomic.AtomicLong;
import net.minecraft.block.SlabBlock;
import net.minecraft.client.gui.screen.DeathScreen;
import net.minecraft.entity.Entity;
import net.minecraft.entity.decoration.DisplayEntity.TextDisplayEntity;
import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.text.Text;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.MathHelper;
import net.minecraft.util.math.Vec3d;
import net.minecraft.world.World;
import org.zenith.I11IlIlI1II111IIIlIIlI1l;
import org.zenith.ModuleInfo;
import org.zenith.ModuleCategory;
import org.zenith.Rotation;
import org.zenith.IIIII1111111I11l1l1I1l1I1lI1l;
import org.zenith.IlI11lIIlIl1Il1I1lI;
import org.zenith.NumberSetting;
import org.zenith.Module;
import org.zenith.PlayerTickEvent;
import org.zenith.lIllIIIll11llIlll1ll1l;
import org.zenith.ll11lIllIlI1IlI1I111111IlIlIll;
import org.zenith.PlayerInputEvent;
import org.zenith.ModeSetting;
import org.zenith.lllllIIII1l1111IllI;
import org.zenith.base.bot.client.HeadlessBots;
import project.weye.metadata.Allow2Generation;
import project.weye.metadata.Allow2Generation.GenerationLevel;

@ModuleInfo(name = "WarpFarm", category = ModuleCategory.PLAYER, description = "module.warpfarm.description")
@Allow2Generation(level = GenerationLevel.FAST)
public final class WarpFarm extends Module {
   public static final WarpFarm l1IIl111lIlIl11lIIlI1l1l = new WarpFarm();
   public static final BlockPos llllI1llII1IIlI11II = new BlockPos(-320, 59, 25);
   public static final double l11I1Il1ll1II11Il1 = 4.0;
   public static final double lI111I1lIIII1IlI1I1I1 = 40000.0;
   private static final long lII1111l1l1llIlIIlIl1lI1III1 = 5000L;
   public static final double lIlI11I11I11IlI1 = 16384.0;
   private static final double lI1l11llII1IIll1lIlllIIl1IlII = 900.0;
   private static final long Il1I11I111l1IIIIII1lllII1I1l1l = 500L;
   private static final int l11l1lIlll11IlIlII1I1Il1lI = 5;
   private static final int IIIIII1I11IllIIIl1llIIl1ll1lI = 1;
   private static final int IIlIIIl11IllI1I1lIlIIllI = 74;
   public static ll11lIllIlI1IlI1I111111IlIlIll.IllI1l1l1 I111llllI1l1l1l1llIIll = new ll11lIllIlI1IlI1I111111IlIlIll.IllI1l1l1(
      50000, 192, 1000, 3, false, true
   );
   private static final ll11lIllIlI1IlI1I111111IlIlIll.IllI1l1l1 IllIIIll1III11l = new ll11lIllIlI1IlI1I111111IlIlIll.IllI1l1l1(
      150000, 200, 100, 13, false, true
   );
   private static volatile int IIll1I1l1IlII1lI1llI11Il1ll1I = -1;
   private static final AtomicLong I1l1I111I1IIll1lII11ll1Il1 = new AtomicLong();
   private static final String I1I1I1lIIl1l1I1 = "Монеты";
   private static final String lI11I11Il1ll11l11l = "Опыт";
   private final ModeSetting farmMode = new ModeSetting(
      "module.warpFarm.farmMode", "module.warpFarm.farmMode.desc", "Монеты", "Опыт"
   );
   private final NumberSetting deathLimit = new NumberSetting(
      "module.warpFarm.deathLimit", 3.0F, 1.0F, 50.0F, 1.0F, "module.warpFarm.deathLimit.desc", ""
   );
   private final IlI11lIIlIl1Il1I1lI I1I1Il11111 = new IlI11lIIlIl1Il1I1lI();
   private final IlI11lIIlIl1Il1I1lI I1IlIII11IIlIllI = new IlI11lIIlIl1Il1I1lI();
   private BlockPos walkTarget;
   private BlockPos nextRouteBlock;
   private int pathFailStreak;
   private int lastAnarchy = Integer.MIN_VALUE;
   private int IlIII1l11Il;
   private boolean IlII1lIIIl1;
   private int II1I1lI1lII1l1lI;
   private boolean lIllIl1lIIlII1lII;
   private boolean l1l111II1I1llI1I;
   private boolean llIIIIIIlIII11lIl1lII1l1ll1I1;
   private static final int __avt = __aetherealVaultGate();

   private void setWalkTarget(BlockPos var1) {
      if (!var1.equals(this.walkTarget)) {
         this.walkTarget = var1;
         this.nextRouteBlock = null;
      }
   }

   public static boolean II1Il11l111II11IIl(World var0, BlockPos var1, double var2) {
      boolean var4 = var0.getBlockState(var1).getBlock() instanceof SlabBlock || var0.getBlockState(var1.down()).getBlock() instanceof SlabBlock;
      return !var4 && var1.getY() > MathHelper.floor(var2 + 0.01);
   }

   private void I1II1I1lI1lll11lllI1l() {
      this.nextRouteBlock = null;
      if (this.walkTarget != null) {
         I111llllI1l1l1l1llIIll = IllIIIll1III11l;
         BlockPos var1 = II1Il11l111II11IIl(GC.world, GC.player.getEntityPos(), GC.player.getBlockPos());
         ll11lIllIlI1IlI1I111111IlIlIll.lIIl11l111lIIl1ll var2 = ll11lIllIlI1IlI1I111111IlIlIll.II1Il11l111II11IIl(
               var1, this.walkTarget, I111llllI1l1l1l1llIIll
            )
            .orElse(null);
         if (var2 == null) {
            if (!GC.player.isOnGround()) {
               this.nextRouteBlock = this.walkTarget;
               this.pathFailStreak = 0;
            } else {
               if (++this.pathFailStreak >= 5) {
                  this.pathFailStreak = 0;
                  this.stopWalking();
                  this.lIlIIIl11IlIIl();
               }
            }
         } else {
            this.pathFailStreak = 0;
            this.nextRouteBlock = II1Il11l111II11IIl(var2, GC.player.getEntityPos());
         }
      }
   }

   private void stopWalking() {
      this.walkTarget = null;
      this.nextRouteBlock = null;
   }

   private static int __aetherealVaultGate() {
      return 23070;
   }

   private double horizontalDistanceSq(Vec3d var1) {
      double var2 = GC.player.getX() - var1.x;
      double var4 = GC.player.getZ() - var1.z;
      return var2 * var2 + var4 * var4;
   }

   private void I1llllI1I111IIllI1() {
      this.stopWalking();
      if (this.I1IlIII11IIlIllI.IIIIlIllI1111I1lIl(2000L)) {
         if (this.l1l111I11lllIlll11111()) {
            I11IlIlI1II111IIIlIIlI1l.lI1Il1ll1l1l11III("WarpFarm: посторонний игрок у центра, всем отправлен /hub");
            this.I1lIIl1I1ll1I1IIlI();
         } else {
            Entity var1 = this.findHologram();
            if (var1 == null) {
               I11IlIlI1II111IIIlIIlI1l.lI1Il1ll1l1l11III(
                  "WarpFarm: голограмма не подходит под режим «" + this.farmMode.get() + "», ищу другую анку"
               );
               this.l1llII1ll1lIlllI1IIIll11();
            } else {
               this.IlII1lIIIl1 = false;
               IIll1I1l1IlII1lI1llI11Il1ll1I = this.scopedRCTRepository().currentAnarchyHere();
               I11IlIlI1II111IIIlIIlI1l.lI1Il1ll1l1l11III(
                  "WarpFarm: анка №" + IIll1I1l1IlII1lI1llI11Il1ll1I + " пустая, голограмма «" + this.farmMode.get() + "» подходит"
               );
            }
         }
      }
   }

   @Override
   public void onDisable() {
      super.onDisable();
      this.stopWalking();
      IIll1I1l1IlII1lI1llI11Il1ll1I = -1;
      if (this.llIIIIIIlIII11lIl1lII1l1ll1I1 && GC.options != null) {
         GC.options.pauseOnLostFocus = this.l1l111II1I1llI1I;
      }

      this.llIIIIIIlIII11lIl1lII1l1ll1I1 = false;
   }

   @EventTarget
   public void l1lll11l1l(IIIII1111111I11l1l1I1l1I1lI1l var1) {
      if (this.nextRouteBlock != null && GC.player != null) {
         Vec3d var2 = ll11lIllIlI1IlI1I111111IlIlIll.II1l11Il1I1I(this.nextRouteBlock);
         Vec3d var3 = GC.player.getCameraPosVec(1.0F);
         Rotation var4 = Rotation.ItemFilter(new Vec3d(var2.x, var3.y, var2.z), var3);
         this.scopedRotationManager().II1Il11l111II11IIl(new lllllIIII1l1111IllI(var4, () -> {
            lIllIIIll11llIlll1ll1l var2x = this.scopedRotationManager().I1l1llI1IlI1();
            return var2x.II1Il11l111II11IIl(var2x.IIIl11IIII11llIIl111l(), var4);
         }, this.scopedRotationManager().I1l1llI1IlI1().IIIl11IIII11llIIl111l()), 20, this);
      }
   }

   private WarpFarm() {
   }

   @EventTarget
   public void onPlayerInput(PlayerInputEvent var1) {
      if (this.nextRouteBlock != null && GC.player != null) {
         var1.IllIIll11lIIll1lIl111();
         var1.l1I1IlllIlI(1.0F, 0.0F);
         var1.l1lll11l1l(true);
         var1.l1IIl11lI(
            GC.world != null
               ? II1Il11l111II11IIl(GC.world, this.nextRouteBlock, GC.player.getY())
               : this.nextRouteBlock.getY() > MathHelper.floor(GC.player.getY() + 0.01)
         );
      }
   }

   private boolean I1ll111I1I11111I11llllIIlI1l1() {
      int var1 = this.scopedRCTRepository().currentAnarchyHere();
      if (var1 != this.lastAnarchy) {
         this.lastAnarchy = var1;
         IIll1I1l1IlII1lI1llI11Il1ll1I = -1;
         this.II1I1lI1lII1l1lI = 0;
         this.lIllIl1lIIlII1lII = false;
         this.stopWalking();
         this.IlII1lIIIl1 = false;
         if (var1 != -1) {
            GC.player.networkHandler.sendChatCommand("warp pvp");
            this.I1I1Il11111.reset();
            this.I1IlIII11IIlIllI.reset();
            this.IlII1lIIIl1 = true;
         }
      }

      if (var1 == -1) {
         this.l1llII1ll1lIlllI1IIIll11();
         return false;
      } else {
         return true;
      }
   }

   private boolean CloudAvatarApi(PlayerEntity var1) {
      return HeadlessBots.get(var1.getGameProfile().name()) != null;
   }

   public static String I11l1IIlIllll11I() {
      return l1IIl111lIlIl11lIIlI1l1l.farmMode.get();
   }

   public static BlockPos II1Il11l111II11IIl(World var0, Vec3d var1, BlockPos var2) {
      if (ll11lIllIlI1IlI1I111111IlIlIll.II1Il11l111II11IIl(var0, var2, false)) {
         return var2;
      }

      BlockPos var3 = null;
      double var4 = Double.MAX_VALUE;

      for (int var6 = -1; var6 <= 1; var6++) {
         for (int var7 = -1; var7 <= 1; var7++) {
            if (var6 != 0 || var7 != 0) {
               BlockPos var8 = var2.add(var6, 0, var7);
               if (ll11lIllIlI1IlI1I111111IlIlIll.II1Il11l111II11IIl(var0, var8, false)) {
                  double var9 = var1.x - (var8.getX() + 0.5);
                  double var11 = var1.z - (var8.getZ() + 0.5);
                  double var13 = var9 * var9 + var11 * var11;
                  if (var13 < var4) {
                     var3 = var8;
                     var4 = var13;
                  }
               }
            }
         }
      }

      return var3 != null ? var3 : var2;
   }

   private void lIlIIIl11IlIIl() {
      if (this.I1I1Il11111.IIIIlIllI1111I1lIl(5000L)) {
         GC.player.networkHandler.sendChatCommand("warp pvp");
         this.I1I1Il11111.reset();
         this.I1IlIII11IIlIllI.reset();
      }
   }

   private void l1llII1ll1lIlllI1IIIll11() {
      this.stopWalking();
      this.IlII1lIIIl1 = false;
      IIll1I1l1IlII1lI1llI11Il1ll1I = -1;
      this.II1I1lI1lII1l1lI = 0;
      int var1 = this.scopedRCTRepository().currentAnarchyHere();

      int var2;
      do {
         var2 = ThreadLocalRandom.current().nextInt(1, 75);
      } while (var2 == var1 || var2 == this.IlIII1l11Il);

      this.IlIII1l11Il = var2;
      this.scopedRCTRepository().reconnect(var2);
   }

   private void WardrobeManager() {
      boolean var1 = GC.player.isDead() || GC.player.getHealth() <= 0.0F;
      if (var1 && !this.lIllIl1lIIlII1lII) {
         this.II1I1lI1lII1l1lI++;
         I11IlIlI1II111IIIlIIlI1l.lI1Il1ll1l1l11III("WarpFarm: смерть " + this.II1I1lI1lII1l1lI + "/" + (int)this.deathLimit.IlIIl1IIl1IlI1IIl1Il1());
      }

      this.lIllIl1lIIlII1lII = var1;
   }

   private boolean l1l111I11lllIlll11111() {
      Vec3d var1 = Vec3d.ofCenter(llllI1llII1IIlI11II);

      for (PlayerEntity var3 : GC.world.getPlayers()) {
         if (var3 != GC.player && !this.CloudAvatarApi(var3)) {
            double var4 = var3.getX() - var1.x;
            double var6 = var3.getZ() - var1.z;
            if (var4 * var4 + var6 * var6 <= 900.0) {
               return true;
            }
         }
      }

      return false;
   }

   private void I1lIIl1I1ll1I1IIlI() {
      IIll1I1l1IlII1lI1llI11Il1ll1I = -1;
      I1l1I111I1IIll1lII11ll1Il1.incrementAndGet();
      this.stopWalking();
      GC.player.networkHandler.sendChatCommand("hub");
      this.l1llII1ll1lIlllI1IIIll11();
   }

   public static long Il11IlIlllIIIl1() {
      if (__avt == 23070) {
         return I1l1I111I1IIll1lII11ll1Il1.get();
      } else {
         throw new IllegalStateException();
      }
   }

   @EventTarget
   public void onPlayerTick(PlayerTickEvent var1) {
      if (GC.player != null && GC.world != null) {
         if (GC.options != null) {
            GC.options.pauseOnLostFocus = false;
         }

         this.WardrobeManager();
         if (GC.currentScreen instanceof DeathScreen && GC.player.deathTime > 5) {
            GC.player.requestRespawn();
            this.stopWalking();
         } else if (GC.player.isDead() || GC.player.getHealth() <= 0.0F) {
            this.stopWalking();
         } else if (this.scopedRCTRepository().isActive()) {
            this.stopWalking();
         } else if (this.I1ll111I1I11111I11llllIIlI1l1()) {
            if (this.IlII1lIIIl1) {
               this.I1llllI1I111IIllI1();
            } else if (this.II1I1lI1lII1l1lI >= (int)this.deathLimit.IlIIl1IIl1IlI1IIl1Il1()) {
               I11IlIlI1II111IIIlIIlI1l.lI1Il1ll1l1l11III("WarpFarm: " + this.II1I1lI1lII1l1lI + " смертей на анке, ищу другую");
               this.l1llII1ll1lIlllI1IIIll11();
            } else {
               double var2 = this.horizontalDistanceSq(Vec3d.ofCenter(llllI1llII1IIlI11II));
               if (var2 > 40000.0) {
                  this.stopWalking();
                  this.lIlIIIl11IlIIl();
               } else if (this.l1l111I11lllIlll11111()) {
                  I11IlIlI1II111IIIlIIlI1l.lI1Il1ll1l1l11III("WarpFarm: посторонний игрок у центра, всем отправлен /hub");
                  this.I1lIIl1I1ll1I1IIlI();
               } else {
                  Entity var4 = this.findHologram();
                  if (var4 != null) {
                     this.setWalkTarget(var4.getBlockPos());
                  } else {
                     if (!(var2 > 4.0)) {
                        this.stopWalking();
                        return;
                     }

                     this.setWalkTarget(llllI1llII1IIlI11II);
                  }

                  this.I1II1I1lI1lll11lllI1l();
               }
            }
         }
      }
   }

   public static BlockPos II1Il11l111II11IIl(ll11lIllIlI1IlI1I111111IlIlIll.lIIl11l111lIIl1ll var0, Vec3d var1) {
      List var2 = var0.I1l1lll1llll1IlI();
      if (var2.size() < 2) {
         return null;
      }

      int var3 = 0;
      double var4 = Double.MAX_VALUE;

      for (int var6 = 0; var6 < var2.size(); var6++) {
         BlockPos var7 = (BlockPos)var2.get(var6);
         double var8 = var1.x - (var7.getX() + 0.5);
         double var10 = var1.y - var7.getY();
         double var12 = var1.z - (var7.getZ() + 0.5);
         double var14 = var8 * var8 + var10 * var10 + var12 * var12;
         if (var14 <= var4) {
            var3 = var6;
            var4 = var14;
         }
      }

      int var16 = var3 + 1;
      return var16 < var2.size() ? (BlockPos)var2.get(var16) : null;
   }

   private Entity findHologram() {
      String var1 = this.farmMode.get().toLowerCase(Locale.ROOT);
      Entity var2 = null;
      double var3 = 16384.0;

      for (Entity var6 : GC.world.getEntities()) {
         if (var6 != GC.player) {
            double var7 = GC.player.squaredDistanceTo(var6);
            if (!(var7 > var3)) {
               Text var9 = var6 instanceof TextDisplayEntity var10 ? var10.getText() : var6.getCustomName();
               if (var9 != null && var9.getString().toLowerCase(Locale.ROOT).contains(var1)) {
                  var2 = var6;
                  var3 = var7;
               }
            }
         }
      }

      return var2;
   }

   @Override
   public void onEnable() {
      super.onEnable();
      this.stopWalking();
      this.I1I1Il11111.III1lII1lI1llIlllIl11lI1I1I1l1(0L);
      this.I1IlIII11IIlIllI.reset();
      this.lastAnarchy = Integer.MIN_VALUE;
      this.IlIII1l11Il = 0;
      this.IlII1lIIIl1 = false;
      IIll1I1l1IlII1lI1llI11Il1ll1I = -1;
      this.II1I1lI1lII1l1lI = 0;
      this.lIllIl1lIIlII1lII = false;
      this.pathFailStreak = 0;
      if (GC.options != null) {
         this.l1l111II1I1llI1I = GC.options.pauseOnLostFocus;
         this.llIIIIIIlIII11lIl1lII1l1ll1I1 = true;
         GC.options.pauseOnLostFocus = false;
      }
   }

   public Rotation onEnable(Rotation var1) {
      return null;
   }

   public static int lIII1lI1Il1llIIIl1lIIIIllI() {
      if (__avt == 23070) {
         return IIll1I1l1IlII1lI1llI11Il1ll1I;
      } else {
         throw new IllegalStateException();
      }
   }
}
