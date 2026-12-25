package org.zenith.client.modules.impl.player;

import com.darkmagician6.eventapi.EventTarget;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;
import net.minecraft.block.BlockState;
import net.minecraft.block.FluidBlock;
import net.minecraft.util.Hand;
import net.minecraft.util.hit.BlockHitResult;
import net.minecraft.util.hit.HitResult.Type;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.Box;
import net.minecraft.util.math.Direction;
import net.minecraft.util.math.MathHelper;
import net.minecraft.util.math.Vec3d;
import net.minecraft.util.math.BlockPos.Mutable;
import net.minecraft.world.RaycastContext;
import net.minecraft.world.RaycastContext.FluidHandling;
import net.minecraft.world.RaycastContext.ShapeType;
import org.zenith.Color;
import org.zenith.I1I111ll;
import org.zenith.ModuleInfo;
import org.zenith.ModuleCategory;
import org.zenith.I1lI1lll1ll11Il;
import org.zenith.Rotation;
import org.zenith.ColorSetting;
import org.zenith.IIIII1111111I11l1l1I1l1I1lI1l;
import org.zenith.Il111IlI1lI1I1IIIl11lll11l1I;
import org.zenith.NumberSetting;
import org.zenith.Module;
import org.zenith.l1l1IIlI11l11I1l1l;
import org.zenith.BooleanSetting;
import org.zenith.lIIII11lIIl1;
import org.zenith.PlayerTickEvent;
import org.zenith.ModeSetting;
import org.zenith.Render3DEvent;
import org.zenith.lllllIIII1l1111IllI;

@ModuleInfo(name = "Nuker", category = ModuleCategory.PLAYER, description = "module.nuker.description")
public final class Nuker extends Module {
   public static final Nuker l1I1IIl11ll11IllllIIIl = new Nuker();
   private static final int I1IIIIll1IIl1IIl = 512;
   private static final int I1Ill11I1I = 48;
   private static final int I1Il1l1I1ll1ll1lI11lIl1l1ll = new Color(255, 255, 255, 70).II11IllIIll1Ill1llIIlllIlI();
   private static final int llIl1lIl1I1Il = new Color(255, 80, 60, 220).II11IllIIll1Ill1llIIlllIlI();
   private final NumberSetting delay = new NumberSetting(
      "module.nuker.delay", 0.0F, 0.0F, 20.0F, 1.0F, "module.nuker.delay.desc", "t"
   );
   private final ModeSetting shape = new ModeSetting("module.nuker.shape", "module.nuker.shape.desc");
   private final ModeSetting.II1Il11l111II11IIl IlllI1ll111I1ll = new ModeSetting.II1Il11l111II11IIl(
         this.shape, "module.nuker.shape.cube"
      )
      .IIllI1lIlI11II1IllI();
   private final ModeSetting.II1Il11l111II11IIl Il1II11lIlIl1l111l1IlII = new ModeSetting.II1Il11l111II11IIl(
      this.shape, "module.nuker.shape.cylinder"
   );
   private final ModeSetting.II1Il11l111II11IIl ll1IIII1IllIl1lI111llI1IIl1l = new ModeSetting.II1Il11l111II11IIl(
      this.shape, "module.nuker.shape.sphere"
   );
   private final ModeSetting anchor = new ModeSetting("module.nuker.anchor", "module.nuker.anchor.desc");
   private final ModeSetting.II1Il11l111II11IIl ll111Il1IIlI1l1lIlIlI11l = new ModeSetting.II1Il11l111II11IIl(
         this.anchor, "module.nuker.anchor.player"
      )
      .IIllI1lIlI11II1IllI();
   private final ModeSetting.II1Il11l111II11IIl IIlIIlll11llll = new ModeSetting.II1Il11l111II11IIl(
      this.anchor, "module.nuker.anchor.fixed"
   );
   private final NumberSetting radius = new NumberSetting(
      "module.nuker.radius", 3.0F, 0.0F, 16.0F, 1.0F, "module.nuker.radius.desc", "b"
   );
   private final NumberSetting up = new NumberSetting(
      "module.nuker.up", 3.0F, 0.0F, 16.0F, 1.0F, "module.nuker.up.desc", "b"
   );
   private final NumberSetting down = new NumberSetting("module.nuker.down", 0.0F, 0.0F, 16.0F, 1.0F, "module.nuker.down.desc", "b");
   private final NumberSetting offsetX = new NumberSetting(
      "module.nuker.offsetX", 0.0F, -8.0F, 8.0F, 1.0F, "module.nuker.offset.desc", "b"
   );
   private final NumberSetting offsetY = new NumberSetting(
      "module.nuker.offsetY", 0.0F, -8.0F, 8.0F, 1.0F, "module.nuker.offset.desc", "b"
   );
   private final NumberSetting offsetZ = new NumberSetting(
      "module.nuker.offsetZ", 0.0F, -8.0F, 8.0F, 1.0F, "module.nuker.offset.desc", "b"
   );
   private final NumberSetting reach = new NumberSetting("module.nuker.reach", 4.5F, 1.0F, 6.0F, 0.1F, "module.nuker.reach.desc", "b");
   private final BooleanSetting keepFloor = new BooleanSetting("module.nuker.keepFloor", "module.nuker.keepFloor.desc", true);
   private final ModeSetting priority = new ModeSetting("module.nuker.priority", "module.nuker.priority.desc");
   private final ModeSetting.II1Il11l111II11IIl IlIlI11lllI1lIII11l = new ModeSetting.II1Il11l111II11IIl(
         this.priority, "module.nuker.priority.nearest"
      )
      .IIllI1lIlI11II1IllI();
   private final ModeSetting.II1Il11l111II11IIl llII1lI1l11I1lI1I11llIIl1I = new ModeSetting.II1Il11l111II11IIl(
      this.priority, "module.nuker.priority.topDown"
   );
   private final ModeSetting.II1Il11l111II11IIl I1l11l111lII = new ModeSetting.II1Il11l111II11IIl(
      this.priority, "module.nuker.priority.crosshair"
   );
   private final ModeSetting filter = new ModeSetting("module.nuker.filter", "module.nuker.filter.desc");
   private final ModeSetting.II1Il11l111II11IIl IllllII1Illll1ll = new ModeSetting.II1Il11l111II11IIl(
         this.filter, "module.nuker.filter.all"
      )
      .IIllI1lIlI11II1IllI();
   private final ModeSetting.II1Il11l111II11IIl IlIIIIIlI1111l1llIlI1Ill1 = new ModeSetting.II1Il11l111II11IIl(
      this.filter, "module.nuker.filter.whitelist"
   );
   private final ModeSetting.II1Il11l111II11IIl l11lIl11III1IllII11lllllIll1 = new ModeSetting.II1Il11l111II11IIl(
      this.filter, "module.nuker.filter.blacklist"
   );
   private final Il111IlI1lI1I1IIIl11lll11l1I lII11Il1lI = new Il111IlI1lI1I1IIIl11lll11l1I(
      "module.nuker.blocks", "module.nuker.blocks.desc", new ArrayList<>(), () -> !this.IllllII1Illll1ll.isSelected()
   );
   private final ModeSetting rotation = new ModeSetting("module.nuker.rotation", "module.nuker.rotation.desc");
   private final ModeSetting.II1Il11l111II11IIl llI1lII1I1I1l11I11lll = new ModeSetting.II1Il11l111II11IIl(
      this.rotation, "module.nuker.rotation.none"
   );
   private final ModeSetting.II1Il11l111II11IIl IlII11Il1l1 = new ModeSetting.II1Il11l111II11IIl(
         this.rotation, "module.nuker.rotation.instant"
      )
      .IIllI1lIlI11II1IllI();
   private final ModeSetting.II1Il11l111II11IIl I1I1111I1Il11I1IIlllII1l111l = new ModeSetting.II1Il11l111II11IIl(
      this.rotation, "module.nuker.rotation.bcError"
   );
   private final BooleanSetting raytrace = new BooleanSetting("module.nuker.raytrace", "module.nuker.raytrace.desc", true);
   private final ColorSetting areaColor = new ColorSetting(
      "module.nuker.areaColor", "module.nuker.areaColor.desc", new Color(90, 160, 255, 200)
   );
   private final BooleanSetting renderQueue = new BooleanSetting("module.nuker.renderQueue", "module.nuker.renderQueue.desc", true);
   private BlockPos lIII1llIIIllII1l1Il;
   private BlockPos l1Il1I1l11;
   private Direction I11ll11lI1IIl1Il1I1Illl1I1;
   private Vec3d lI1II11lIlI;
   private int cooldown;
   private volatile List<BlockPos> lIIIl11I1llll1lI11 = List.of();
   private static final int __avt = __aetherealVaultGate();

   private void I111II1l11(int var1) {
      BlockPos var2 = this.l1lllIlI1IllllllI();
      double var3 = (int)this.radius.IlIIl1IIl1IlI1IIl1Il1();
      double var5 = (int)this.up.IlIIl1IIl1IlI1IIl1Il1();
      double var7 = (int)this.down.IlIIl1IIl1IlI1IIl1Il1();
      double var9 = var2.getX() + 0.5;
      double var11 = var2.getZ() + 0.5;
      if (this.IlllI1ll111I1ll.isSelected()) {
         Box var34 = new Box(
            var2.getX() - var3, var2.getY() - var7, var2.getZ() - var3, var2.getX() + var3 + 1.0, var2.getY() + var5 + 1.0, var2.getZ() + var3 + 1.0
         );
         l1l1IIlI11l11I1l1l.II1Il11l111II11IIl(var34, var1, 1.5F, true, false, false);
      } else {
         double var13 = var3 + 0.5;
         if (!this.Il1II11lIlIl1l111l1IlII.isSelected()) {
            double var35 = var2.getY() + 0.5;
            double var36 = var5 + 0.5;
            double var37 = var7 + 0.5;
            this.II1Il11l111II11IIl(var9, var35, var11, var13, var1);
            Vec3d var21 = null;
            Vec3d var38 = null;

            for (int var23 = 0; var23 <= 48; var23++) {
               double var39 = (Math.PI * 2) * var23 / 48.0;
               double var26 = Math.sin(var39);
               double var28 = var35 + var26 * (var26 >= 0.0 ? var36 : var37);
               double var30 = Math.cos(var39) * var13;
               Vec3d var32 = new Vec3d(var9 + var30, var28, var11);
               Vec3d var33 = new Vec3d(var9, var28, var11 + var30);
               if (var21 != null) {
                  l1l1IIlI11l11I1l1l.II1Il11l111II11IIl(var21, var32, var1, 1.5F, false);
                  l1l1IIlI11l11I1l1l.II1Il11l111II11IIl(var38, var33, var1, 1.5F, false);
               }

               var21 = var32;
               var38 = var33;
            }
         } else {
            double var15 = var2.getY() - var7;
            double var17 = var2.getY() + var5 + 1.0;
            this.II1Il11l111II11IIl(var9, var15, var11, var13, var1);
            this.II1Il11l111II11IIl(var9, var17, var11, var13, var1);

            for (int var19 = 0; var19 < 4; var19++) {
               double var20 = (Math.PI / 2) * var19;
               double var22 = var9 + Math.cos(var20) * var13;
               double var24 = var11 + Math.sin(var20) * var13;
               l1l1IIlI11l11I1l1l.II1Il11l111II11IIl(var22, var15, var24, var22, var17, var24, var1, 1.5F, false);
            }
         }
      }
   }

   @Override
   public void onEnable() {
      if (__avt == 23070) {
         this.lIII1llIIIllII1l1Il = GC.player != null ? GC.player.getBlockPos() : null;
         this.resetState();
         super.onEnable();
      } else {
         throw new IllegalStateException();
      }
   }

   public boolean III1I1Il1I1l1I1() {
      return this.isEnabled() && this.l1Il1I1l11 != null;
   }

   public boolean lI1IlIl11lIl1111l() {
      return this.isEnabled() && this.I1I1111I1Il11I1IIlllII1l111l.isSelected();
   }

   @Override
   public void onDisable() {
      if (__avt == 23070) {
         this.l1II1lI1I1lI1lIII1l1lI1();
         this.resetState();
         super.onDisable();
      } else {
         throw new IllegalStateException();
      }
   }

   private BlockHitResult IlllIl1IIII(BlockPos var1) {
      Vec3d var2 = GC.player.getEyePos();
      Vec3d var3 = Vec3d.ofCenter(var1);
      double var4 = this.reach.IlIIl1IIl1IlI1IIl1Il1();
      if (!this.raytrace.isEnabled()) {
         Direction var18 = Direction.getFacing(var2.subtract(var3));
         Vec3d var19 = var3.add(var18.getOffsetX() * 0.5, var18.getOffsetY() * 0.5, var18.getOffsetZ() * 0.5);
         return new BlockHitResult(var19, var18, var1.toImmutable(), false);
      }

      BlockHitResult var6 = null;
      double var7 = Double.MAX_VALUE;
      Mutable var9 = new Mutable();

      for (Direction var13 : Direction.values()) {
         if (!GC.world.getBlockState(var9.set(var1, var13)).isOpaqueFullCube()) {
            Vec3d var14 = var3.add(var13.getOffsetX() * 0.48, var13.getOffsetY() * 0.48, var13.getOffsetZ() * 0.48);
            double var15 = var2.squaredDistanceTo(var14);
            if (!(var15 > (var4 + 0.5) * (var4 + 0.5)) && !(var15 >= var7)) {
               BlockHitResult var17 = GC.world.raycast(new RaycastContext(var2, var14, ShapeType.OUTLINE, FluidHandling.NONE, GC.player));
               if (var17.getType() == Type.BLOCK && var17.getBlockPos().equals(var1)) {
                  var7 = var15;
                  var6 = new BlockHitResult(var14, var13, var1.toImmutable(), false);
               }
            }
         }
      }

      return var6;
   }

   private List<BlockPos> l1111ll1Ill1II1ll11IlllI111() {
      Vec3d var1 = GC.player.getEyePos();
      double var2 = this.reach.IlIIl1IIl1IlI1IIl1Il1();
      double var4 = var2 * var2;
      BlockPos var6 = this.l1lllIlI1IllllllI();
      int var7 = (int)this.radius.IlIIl1IIl1IlI1IIl1Il1();
      int var8 = Math.max(var6.getX() - var7, MathHelper.floor(var1.x - var2));
      int var9 = Math.min(var6.getX() + var7, MathHelper.floor(var1.x + var2));
      int var10 = Math.max(var6.getY() - (int)this.down.IlIIl1IIl1IlI1IIl1Il1(), Math.max(MathHelper.floor(var1.y - var2), GC.world.getBottomY()));
      int var11 = Math.min(
         var6.getY() + (int)this.up.IlIIl1IIl1IlI1IIl1Il1(), Math.min(MathHelper.floor(var1.y + var2), GC.world.getTopYInclusive())
      );
      int var12 = Math.max(var6.getZ() - var7, MathHelper.floor(var1.z - var2));
      int var13 = Math.min(var6.getZ() + var7, MathHelper.floor(var1.z + var2));
      ArrayList var14 = new ArrayList();
      Mutable var15 = new Mutable();

      for (int var16 = var8; var16 <= var9; var16++) {
         for (int var17 = var10; var17 <= var11; var17++) {
            for (int var18 = var12; var18 <= var13; var18++) {
               if (this.I1l11IIlIIIll1l1lI1II(var16 - var6.getX(), var17 - var6.getY(), var18 - var6.getZ())
                  && !(var1.squaredDistanceTo(var16 + 0.5, var17 + 0.5, var18 + 0.5) > var4)) {
                  var15.set(var16, var17, var18);
                  BlockState var19 = GC.world.getBlockState(var15);
                  if (this.Ill111IlI11l(var15, var19) && this.ItemFilter(var19) && !this.IllIlll1II11l1I1l(var15)) {
                     var14.add(var15.toImmutable());
                  }
               }
            }
         }
      }

      var14.sort(this.I1lIl1lIIl1l111lllIlIIlIIlI1(var1));
      return var14;
   }

   private Comparator<BlockPos> I1lIl1lIIl1l111lllIlIIlIIlI1(Vec3d var1) {
      Comparator var2 = Comparator.comparingDouble(var1x -> var1.squaredDistanceTo(Vec3d.ofCenter(var1x)));
      if (this.llII1lI1l11I1lI1I11llIIl1I.isSelected()) {
         return Comparator.<BlockPos>comparingInt(var0 -> -var0.getY()).thenComparing(var2);
      } else if (this.I1l11l111lII.isSelected()) {
         Vec3d var3 = GC.player.getRotationVec(1.0F);
         return Comparator.<BlockPos>comparingDouble(var2x -> -var3.dotProduct(Vec3d.ofCenter(var2x).subtract(var1).normalize())).thenComparing(var2);
      } else {
         return var2;
      }
   }

   private void l1II1lI1I1lI1lIII1l1lI1() {
      if (this.l1Il1I1l11 != null && GC.interactionManager != null && GC.interactionManager.isBreakingBlock()) {
         GC.interactionManager.cancelBlockBreaking();
      }
   }

   private boolean ItemFilter(BlockState var1) {
      if (this.IllllII1Illll1ll.isSelected()) {
         return true;
      }

      boolean var2 = this.lII11Il1lI.l1lll11l1l(var1.getBlock());
      return this.IlIIIIIlI1111l1llIlI1Ill1.isSelected() == var2;
   }

   public void MojangApi(double var1, double var3, double var5, double var7, int var9) {
   }

   private boolean lIlIlI1l1IIl(BlockPos var1) {
      BlockPos var2 = this.l1lllIlI1IllllllI();
      return this.I1l11IIlIIIll1l1lI1II(var1.getX() - var2.getX(), var1.getY() - var2.getY(), var1.getZ() - var2.getZ());
   }

   @EventTarget
   public void onPlayerTick(PlayerTickEvent var1) {
      if (GC.player != null && GC.world != null && GC.interactionManager != null) {
         if (this.lIII1llIIIllII1l1Il == null) {
            this.lIII1llIIIllII1l1Il = GC.player.getBlockPos();
         }

         List var2 = this.l1111ll1Ill1II1ll11IlllI111();
         this.lIIIl11I1llll1lI11 = var2.size() > 512 ? List.copyOf(var2.subList(0, 512)) : var2;
         if (this.l1Il1I1l11 != null) {
            BlockState var3 = GC.world.getBlockState(this.l1Il1I1l11);
            if (var3.isAir()) {
               this.l1Il1I1l11 = null;
               this.cooldown = (int)this.delay.IlIIl1IIl1IlI1IIl1Il1();
            } else if (!this.lIlIlI1l1IIl(this.l1Il1I1l11)
               || !this.Ill111IlI11l(this.l1Il1I1l11, var3)
               || this.IllIlll1II11l1I1l(this.l1Il1I1l11)
               || GC.player.getEyePos().squaredDistanceTo(Vec3d.ofCenter(this.l1Il1I1l11))
                  > this.reach.IlIIl1IIl1IlI1IIl1Il1() * this.reach.IlIIl1IIl1IlI1IIl1Il1()) {
               this.l1II1lI1I1lI1lIII1l1lI1();
               this.l1Il1I1l11 = null;
            }
         }

         if (this.cooldown > 0) {
            this.cooldown--;
            this.lI1II11lIlI = null;
         } else {
            BlockHitResult var6 = this.l1Il1I1l11 != null ? this.IlllIl1IIII(this.l1Il1I1l11) : null;
            if (var6 == null) {
               this.l1Il1I1l11 = null;

               for (BlockPos var5 : var2) {
                  var6 = this.IlllIl1IIII(var5);
                  if (var6 != null) {
                     this.l1Il1I1l11 = var5;
                     break;
                  }
               }
            }

            if (this.l1Il1I1l11 == null) {
               this.lI1II11lIlI = null;
            } else {
               this.lI1II11lIlI = var6.getPos();
               this.I11ll11lI1IIl1Il1I1Illl1I1 = var6.getSide();
               if (this.l1I1IlllIlI(this.l1Il1I1l11, this.lI1II11lIlI)) {
                  if (GC.interactionManager.updateBlockBreakingProgress(this.l1Il1I1l11, this.I11ll11lI1IIl1Il1I1Illl1I1)) {
                     GC.player.swingHand(Hand.MAIN_HAND);
                  }
               }
            }
         }
      }
   }

   private boolean Ill111IlI11l(BlockPos var1, BlockState var2) {
      if (!var2.isAir() && !(var2.getBlock() instanceof FluidBlock)) {
         if (!GC.world.getWorldBorder().contains(var1)) {
            return false;
         } else {
            return GC.player.isBlockBreakingRestricted(GC.world, var1, GC.interactionManager.getCurrentGameMode())
               ? false
               : GC.player.isCreative() || var2.getHardness(GC.world, var1) >= 0.0F;
         }
      } else {
         return false;
      }
   }

   private boolean I1l11IIlIIIll1l1lI1II(int var1, int var2, int var3) {
      int var4 = (int)this.radius.IlIIl1IIl1IlI1IIl1Il1();
      int var5 = (int)this.up.IlIIl1IIl1IlI1IIl1Il1();
      int var6 = (int)this.down.IlIIl1IIl1IlI1IIl1Il1();
      if (var2 > var5 || var2 < -var6 || Math.abs(var1) > var4 || Math.abs(var3) > var4) {
         return false;
      }

      if (this.IlllI1ll111I1ll.isSelected()) {
         return true;
      }

      double var7 = var4 + 0.5;
      double var9 = (var1 * var1 + var3 * var3) / (var7 * var7);
      if (this.Il1II11lIlIl1l111l1IlII.isSelected()) {
         return var9 <= 1.0;
      }

      double var11 = (var2 >= 0 ? var5 : var6) + 0.5;
      return var9 + var2 * var2 / (var11 * var11) <= 1.0;
   }

   private void II1Il11l111II11IIl(double var1, double var3, double var5, double var7, int var9) {
      double var10 = var1 + var7;
      double var12 = var5;

      for (int var14 = 1; var14 <= 48; var14++) {
         double var15 = (Math.PI * 2) * var14 / 48.0;
         double var17 = var1 + Math.cos(var15) * var7;
         double var19 = var5 + Math.sin(var15) * var7;
         l1l1IIlI11l11I1l1l.II1Il11l111II11IIl(var10, var3, var12, var17, var3, var19, var9, 1.5F, false);
         var10 = var17;
         var12 = var19;
      }
   }

   private static int __aetherealVaultGate() {
      return 23070;
   }

   private Nuker() {
   }

   @EventTarget
   public void l1lll11l1l(IIIII1111111I11l1l1I1l1I1lI1l var1) {
      if (GC.player != null && this.lI1II11lIlI != null && !this.llI1lII1I1I1l11I11lll.isSelected()) {
         Rotation var2 = I1I111ll.IIIl1llll1lIIlI1lIlII1l1lI1III(this.lI1II11lIlI.subtract(GC.player.getEyePos()));
         I1lI1lll1ll11Il var3 = this.I1I1111I1Il11I1IIlllII1l111l.isSelected() ? GB.II11111lllIlIII11ll() : GB.IIIl11IIII11llIIl111l();
         GA.II1Il11l111II11IIl(new lllllIIII1l1111IllI(var2, () -> GB.II1Il11l111II11IIl(var3, var2), var3), 7, this);
      }
   }

   private void resetState() {
      this.l1Il1I1l11 = null;
      this.I11ll11lI1IIl1Il1I1Illl1I1 = null;
      this.lI1II11lIlI = null;
      this.cooldown = 0;
      this.lIIIl11I1llll1lI11 = List.of();
   }

   private boolean l1I1IlllIlI(BlockPos var1, Vec3d var2) {
      if (this.llI1lII1I1I1l11I11lll.isSelected()) {
         return true;
      } else {
         Rotation var3 = GA.I1IIIII1IIlIIllIlI1I1l1l1lIII();
         if (!this.raytrace.isEnabled()) {
            Rotation var5 = I1I111ll.IIIl1llll1lIIlI1lIlII1l1lI1III(var2.subtract(GC.player.getEyePos()));
            return var3.II1Il11l111II11IIl(var5, 5.0F);
         } else {
            BlockHitResult var4 = lIIII11lIIl1.II1Il11l111II11IIl(GC.player.getEyePos(), var3, this.reach.IlIIl1IIl1IlI1IIl1Il1() + 1.0F, var0 -> true);
            return var4.getType() == Type.BLOCK && var4.getBlockPos().equals(var1);
         }
      }
   }

   private boolean IllIlll1II11l1I1l(BlockPos var1) {
      if (!this.keepFloor.isEnabled()) {
         return false;
      }

      Box var2 = GC.player.getBoundingBox();
      int var3 = MathHelper.floor(var2.minY - 0.001);
      return var1.getY() != var3 && var1.getY() != MathHelper.floor(var2.minY) - 1
         ? false
         : var1.getX() + 1 > var2.minX && var1.getX() < var2.maxX && var1.getZ() + 1 > var2.minZ && var1.getZ() < var2.maxZ;
   }

   @EventTarget
   public void onRender3D(Render3DEvent var1) {
      if (GC.player != null && GC.world != null) {
         this.I111II1l11(this.areaColor.IIlI1l1l1Il1());
         BlockPos var2 = this.l1Il1I1l11;
         if (this.renderQueue.isEnabled()) {
            for (BlockPos var4 : this.lIIIl11I1llll1lI11) {
               if (!var4.equals(var2)) {
                  l1l1IIlI11l11I1l1l.II1Il11l111II11IIl(new Box(var4), I1Il1l1I1ll1ll1lI11lIl1l1ll, 1.0F, true, true, true);
               }
            }
         }

         if (var2 != null) {
            float var6 = GC.interactionManager.isBreakingBlock() ? MathHelper.clamp(GC.interactionManager.currentBreakingProgress, 0.0F, 1.0F) : 0.0F;
            double var7 = 0.2 + 0.8 * var6;
            l1l1IIlI11l11I1l1l.II1Il11l111II11IIl(new Box(var2), llIl1lIl1I1Il, 1.5F, true, false, false);
            l1l1IIlI11l11I1l1l.II1Il11l111II11IIl(Box.of(Vec3d.ofCenter(var2), var7, var7, var7), llIl1lIl1I1Il, 1.0F, false, true, false);
         }
      }
   }

   private BlockPos l1lllIlI1IllllllI() {
      BlockPos var1 = this.IIlIIlll11llll.isSelected() && this.lIII1llIIIllII1l1Il != null ? this.lIII1llIIIllII1l1Il : GC.player.getBlockPos();
      return var1.add(
         (int)this.offsetX.IlIIl1IIl1IlI1IIl1Il1(),
         (int)this.offsetY.IlIIl1IIl1IlI1IIl1Il1(),
         (int)this.offsetZ.IlIIl1IIl1IlI1IIl1Il1()
      );
   }
}
