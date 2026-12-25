package org.zenith;

import com.mojang.authlib.GameProfile;
import java.nio.file.Path;
import java.util.UUID;
import java.util.concurrent.ThreadLocalRandom;
import lombok.Generated;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.world.ClientWorld;
import net.minecraft.entity.EquipmentSlot;
import net.minecraft.entity.LivingEntity;
import net.minecraft.entity.Entity.RemovalReason;
import net.minecraft.entity.attribute.EntityAttributeInstance;
import net.minecraft.entity.attribute.EntityAttributes;
import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.item.ItemStack;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.Box;
import net.minecraft.util.math.MathHelper;
import net.minecraft.util.math.Vec3d;
import org.zenith.client.screens.entity.ImplOtherClientPlayerEntity;

public class I1I1l111lI {
   private static final MinecraftClient llIIl11Il1l11111III1I = MinecraftClient.getInstance();
   private final UUID lIIII11IlI1IllI1Ill111;
   private ImplOtherClientPlayerEntity ll111llII1II1;
   private String l1l1lII1lllllI1llIll1l = "";
   private Vec3d lIl11lIIIlI1lI1llll;
   private Vec3d lIlI1Il11 = Vec3d.ZERO;
   private float l111ll1lI1IlI = ThreadLocalRandom.current().nextFloat() * 360.0F;
   private float Il11l1Il11;
   private float IIIlIIl1I11lI1Illllllll1lI;
   private Vec3d Il111l11l1;
   private Vec3d II1l1II1Illl1IIlI1ll1l1II1;
   private float lIllIIll11IlI1l1II111I;
   private float lII1lI1lII1l11IIllIllII;
   private float ll1lllI1lIIIlI1Il11lI1llII11I;
   private boolean II1I11l1I1111IIIlll11Il1l;
   private boolean lll1lIl11l;
   private boolean lastOnGround;
   private long I1l1lIlII1l1 = System.currentTimeMillis();
   private double IIl1IIl11Illl1Il1;
   private double l11l1IllIII11l1l;
   private int lIIIlIlllII1I1Il1I1IlI = ThreadLocalRandom.current().nextBoolean() ? 1 : -1;
   private long I1IIl111I1IIl1IIIllIIllll1 = 0L;
   private boolean IlIllIll1llII1IlI1l11 = false;
   private int III1l1llIlll1l1II1Il1l1lIlllI = 0;
   private static final double III1II1llIll1IlIIlIll11I11 = 0.12;
   private static final double l1I1l11I1ll1IIlllIl11111l11lI = 0.72;
   private static final int __avt = __aetherealVaultGate();

   public I1I1l111lI(UUID var1) {
      this.lIIII11IlI1IllI1Ill111 = UUID.nameUUIDFromBytes(("zenith-pet:" + var1.toString()).getBytes());
   }

   @Generated
   public Vec3d IIl1I1lIIl1IIIIIII() {
      return this.Il111l11l1;
   }

   private static boolean lIIl11l111lIIl1ll(double var0, double var2, double var4) {
      if (llIIl11Il1l11111III1I.world == null) {
         return false;
      }

      BlockPos var6 = BlockPos.ofFloored(var0, var2, var4);
      return llIIl11Il1l11111III1I.world.getBlockState(var6).isSolid();
   }

   private static float lIIl11l111lIIl1ll(float var0, float var1, float var2) {
      return var0 + MathHelper.wrapDegrees(var1 - var0) * var2;
   }

   private static boolean l1IIl11lI(double var0, double var2, double var4) {
      return llIIl11Il1l11111III1I.world == null ? false : !IllI1l1l1(var0, var2 + 1.0, var4);
   }

   public void II1Il11l111II11IIl(Vec3d var1, float var2, boolean var3, LivingEntity var4) {
      this.II1l1II1Illl1IIlI1ll1l1II1 = this.Il111l11l1;
      this.ll1lllI1lIIIlI1Il11lI1llII11I = this.lIllIIll11IlI1l1II111I;
      if (this.lIl11lIIIlI1lI1llll == null) {
         this.lIl11lIIIlI1lI1llll = var1;
      }

      if (this.lIl11lIIIlI1lI1llll.distanceTo(var1) > 10.0) {
         this.lIl11lIIIlI1lI1llll = var1;
         this.lIlI1Il11 = Vec3d.ZERO;
         this.Il111l11l1 = this.lIl11lIIIlI1lI1llll;
         this.II1l1II1Illl1IIlI1ll1l1II1 = this.lIl11lIIIlI1lI1llll;
         this.I1IlllIl11I1l();
      } else {
         Vec3d var5;
         if (this.II1I11l1I1111IIIlll11Il1l) {
            double var6 = var1.y - this.lIl11lIIIlI1lI1llll.y;
            this.lIlI1Il11 = new Vec3d(this.lIlI1Il11.x, var6 * 0.2, this.lIlI1Il11.z);
            var5 = this.lIl11lIIIlI1lI1llll.add(this.lIlI1Il11);
            this.lIlI1Il11 = new Vec3d(this.lIlI1Il11.x, 0.0, this.lIlI1Il11.z);
         } else {
            this.lIlI1Il11 = this.lIlI1Il11.add(0.0, -0.08, 0.0);
            this.lIlI1Il11 = this.lIlI1Il11.multiply(1.0, 0.98, 1.0);
            if (this.lIlI1Il11.y < -0.5) {
               this.lIlI1Il11 = new Vec3d(this.lIlI1Il11.x, -0.5, this.lIlI1Il11.z);
            }

            double var48 = this.lIlI1Il11.x;
            double var8 = this.lIlI1Il11.y;
            double var10 = this.lIlI1Il11.z;
            double var12 = this.lIl11lIIIlI1lI1llll.x;
            double var14 = this.lIl11lIIIlI1lI1llll.y;
            double var16 = this.lIl11lIIIlI1lI1llll.z;
            boolean var18 = false;
            if (!IllI1l1l1(var12, var14 + var8, var16)) {
               var14 += var8;
            } else {
               if (var8 < 0.0) {
                  double var19 = var14 + var8;
                  double var21 = var14;

                  for (int var23 = 0; var23 < 8; var23++) {
                     double var24 = (var19 + var21) * 0.5;
                     if (IllI1l1l1(var12, var24, var16)) {
                        var19 = var24;
                     } else {
                        var21 = var24;
                     }
                  }

                  var14 = var21;
                  var18 = true;
               }

               var8 = 0.0;
            }

            if (!var18 && IllI1l1l1(var12, var14 - 0.02, var16)) {
               var18 = true;
            }

            if (Math.abs(var48) > 1.0E-5) {
               if (!IllI1l1l1(var12 + var48, var14, var16)) {
                  var12 += var48;
               } else {
                  boolean var58 = false;
                  if (var18) {
                     for (double var20 = 0.1; var20 <= 0.6; var20 += 0.1) {
                        if (!IllI1l1l1(var12 + var48, var14 + var20, var16) && !IllI1l1l1(var12, var14 + var20, var16)) {
                           var14 += var20;
                           var12 += var48;
                           var58 = true;
                           break;
                        }
                     }
                  }

                  if (!var58) {
                     if (var18 && var8 <= 0.0 && l1IIl11lI(var12 + Math.signum(var48) * 0.35, var14, var16)) {
                        var8 = 0.52;
                     }

                     var48 = 0.0;
                  }
               }
            }

            if (Math.abs(var10) > 1.0E-5) {
               if (!IllI1l1l1(var12, var14, var16 + var10)) {
                  var16 += var10;
               } else {
                  boolean var59 = false;
                  if (var18) {
                     for (double var61 = 0.1; var61 <= 0.6; var61 += 0.1) {
                        if (!IllI1l1l1(var12, var14 + var61, var16 + var10) && !IllI1l1l1(var12, var14 + var61, var16)) {
                           var14 += var61;
                           var16 += var10;
                           var59 = true;
                           break;
                        }
                     }
                  }

                  if (!var59) {
                     if (var18 && var8 <= 0.0 && l1IIl11lI(var12, var14, var16 + Math.signum(var10) * 0.35)) {
                        var8 = 0.52;
                     }

                     var10 = 0.0;
                  }
               }
            }

            this.lIlI1Il11 = new Vec3d(var48, var8, var10);
            var5 = new Vec3d(var12, var14, var16);
            this.lastOnGround = var18;
         }

         double var49 = this.lastOnGround ? 1.0 : 0.2;
         if (var4 != null && var4.isAlive()) {
            Box var51 = var4.getBoundingBox().expand(0.1);
            double var9 = (var51.minX + var51.maxX) * 0.5;
            double var56 = (var51.minZ + var51.maxZ) * 0.5;
            double var57 = (var51.maxX - var51.minX) * 0.5;
            double var15 = (var51.maxZ - var51.minZ) * 0.5;
            double var17 = Math.max(var57, var15) + 0.6;
            double var60 = var4.getY();
            double var62 = Math.abs(var5.y - var60);
            double var63 = Math.hypot(var5.x - var9, var5.z - var56);
            if (var62 > 1.0 && this.lastOnGround || var63 > 4.0) {
               double var64 = Math.atan2(var1.z - var56, var1.x - var9);
               double var66 = var9 + Math.cos(var64) * var17;
               double var67 = var56 + Math.sin(var64) * var17;
               var5 = new Vec3d(var66, var60, var67);
               this.lIlI1Il11 = Vec3d.ZERO;
               this.lIl11lIIIlI1lI1llll = var5;
               this.Il111l11l1 = var5;
               this.II1l1II1Illl1IIlI1ll1l1II1 = var5;
               this.III1l1llIlll1l1II1Il1l1lIlllI = 0;
               this.I1IlllIl11I1l();
               return;
            }

            double var25 = Math.atan2(var5.z - var56, var5.x - var9);
            double var27 = var25 + 0.3 * this.lIIIlIlllII1I1Il1I1IlI;
            double var29 = Math.atan2(var1.z - var56, var1.x - var9);
            double var31 = var27 - var29;

            while (var31 > Math.PI) {
               var31 -= Math.PI * 2;
            }

            while (var31 < -Math.PI) {
               var31 += Math.PI * 2;
            }

            double var33 = Math.PI / 2;
            if (var31 > Math.PI / 2) {
               var31 = Math.PI / 2;
               this.lIIIlIlllII1I1Il1I1IlI = -this.lIIIlIlllII1I1Il1I1IlI;
            } else if (var31 < -Math.PI / 2) {
               var31 = -Math.PI / 2;
               this.lIIIlIlllII1I1Il1I1IlI = -this.lIIIlIlllII1I1Il1I1IlI;
            }

            var27 = var29 + var31;
            double var35 = var9 + Math.cos(var27) * var17;
            double var37 = var56 + Math.sin(var27) * var17;
            double var39 = MathHelper.lerp(0.35, var5.x, var35);
            double var41 = MathHelper.lerp(0.35, var5.z, var37);
            double var43 = var5.x;
            double var45 = var5.z;
            if (!IllI1l1l1(var39, var5.y, var5.z) && l1lll11l1l(var39, var5.y, var5.z)) {
               var43 = var39;
            }

            if (!IllI1l1l1(var43, var5.y, var41) && l1lll11l1l(var43, var5.y, var41)) {
               var45 = var41;
            }

            var5 = new Vec3d(var43, var5.y, var45);
            this.lIlI1Il11 = new Vec3d(0.0, this.lIlI1Il11.y, 0.0);
            if (this.ll111llII1II1.age % 40 == 0) {
               this.lIIIlIlllII1I1Il1I1IlI = -this.lIIIlIlllII1I1Il1I1IlI;
            }

            if (this.lastOnGround) {
               this.III1l1llIlll1l1II1Il1l1lIlllI++;
               if (this.III1l1llIlll1l1II1Il1l1lIlllI >= 3) {
                  this.lIlI1Il11 = new Vec3d(this.lIlI1Il11.x, 0.45, this.lIlI1Il11.z);
                  this.III1l1llIlll1l1II1Il1l1lIlllI = 0;
               }
            } else {
               this.III1l1llIlll1l1II1Il1l1lIlllI = 0;
            }

            this.IlIllIll1llII1IlI1l11 = true;
         } else {
            this.IlIllIll1llII1IlI1l11 = false;
            double var50 = var5.distanceTo(var1);
            if (var50 > 2.0) {
               Vec3d var54 = var1.subtract(var5);
               double var11 = Math.min(1.0, (var50 - 2.0) / 3.0) * var49;
               Vec3d var13 = var54.normalize();
               this.lIlI1Il11 = this.lIlI1Il11.add(var13.x * var11, 0.0, var13.z * var11);
            }
         }

         this.IllI1l1l1(var1, var4);
         this.lIl11lIIIlI1lI1llll = var5;
         if (this.lIl11lIIIlI1lI1llll.distanceTo(var1) < 0.1) {
            this.l111ll1lI1IlI = ThreadLocalRandom.current().nextFloat() * 360.0F;
            double var52 = -Math.sin(Math.toRadians(this.l111ll1lI1IlI)) * 0.1;
            double var55 = Math.cos(Math.toRadians(this.l111ll1lI1IlI)) * 0.1;
            this.lIlI1Il11 = this.lIlI1Il11.add(var52, 0.0, var55);
         }

         float var53 = this.lastOnGround ? 0.6F : 0.91F;
         this.lIlI1Il11 = new Vec3d(this.lIlI1Il11.x * var53, this.lIlI1Il11.y, this.lIlI1Il11.z * var53);
         this.Il111l11l1 = this.lIl11lIIIlI1lI1llll;
         if (Math.abs(this.lIl11lIIIlI1lI1llll.x - this.IIl1IIl11Illl1Il1) > 0.1 || Math.abs(this.lIl11lIIIlI1lI1llll.z - this.l11l1IllIII11l1l) > 0.1) {
            this.I1l1lIlII1l1 = System.currentTimeMillis();
         }

         this.IIl1IIl11Illl1Il1 = this.lIl11lIIIlI1lI1llll.x;
         this.l11l1IllIII11l1l = this.lIl11lIIIlI1lI1llll.z;
         this.I1IlllIl11I1l();
      }
   }

   private void IllI1l1l1(Vec3d var1, LivingEntity var2) {
      Vec3d var3 = var2 != null && var2.isAlive() ? var2.getEntityPos() : var1;
      double var4 = var3.x - this.lIl11lIIIlI1lI1llll.x;
      double var6 = var3.z - this.lIl11lIIIlI1lI1llll.z;
      float var8 = (float)Math.toDegrees(Math.atan2(var6, var4)) - 90.0F;
      this.Il11l1Il11 = var8;
      this.IIIlIIl1I11lI1Illllllll1lI = var8;
      this.lIllIIll11IlI1l1II111I = var8;
      this.lII1lI1lII1l11IIllIllII = var8;
   }

   @Generated
   public float Illl1ll11lI1I() {
      return this.lIllIIll11IlI1l1II111I;
   }

   public void II1Il11l111II11IIl(PlayerEntity var1) {
      if (this.ll111llII1II1 != null && !this.ll111llII1II1.isRemoved() && var1 != null) {
         this.ll111llII1II1.getInventory().setSelectedSlot(var1.getInventory().getSelectedSlot());
         int var2 = var1.getInventory().getSelectedSlot();
         this.ll111llII1II1.getInventory().getMainStacks().set(var2, ((ItemStack)var1.getInventory().getMainStacks().get(var2)).copy());
         this.ll111llII1II1.equipStack(EquipmentSlot.OFFHAND, var1.getEquippedStack(EquipmentSlot.OFFHAND).copy());

         for (int var3 = 0; var3 < 4; var3++) {
            this.ll111llII1II1.equipStack(l1l11l1I1l1II1llII1I11.vF[var3], var1.getEquippedStack(l1l11l1I1l1II1llII1I11.vF[var3]).copy());
         }
      }
   }

   public void Illll1l1l1Il(Path var1) {
      if (var1 == null) {
         llll1Il1lII1.l11IllI1I11(this.lIIII11IlI1IllI1Ill111);
         this.l1l1lII1lllllI1llIll1l = "";
      } else {
         String var2 = llll1Il1lII1.IIIl1lIl1I1111llIlI1IIlIlI(var1);
         if (!var2.equals(this.l1l1lII1lllllI1llIll1l)) {
            this.l1l1lII1lllllI1llIll1l = var2;
            llll1Il1lII1.II1Il11l111II11IIl(this.lIIII11IlI1IllI1Ill111, var1);
         }
      }
   }

   private void I1IlllIl11I1l() {
      if (this.ll111llII1II1 != null && !this.ll111llII1II1.isRemoved()) {
         this.ll111llII1II1
            .updateTrackedPositionAndAngles(new Vec3d(this.Il111l11l1.x, this.Il111l11l1.y, this.Il111l11l1.z), this.lIllIIll11IlI1l1II111I, 0.0F);
         this.ll111llII1II1.updateTrackedHeadRotation(this.lII1lI1lII1l11IIllIllII, 3);
         this.ll111llII1II1.updateTrackedPosition(this.Il111l11l1.x, this.Il111l11l1.y, this.Il111l11l1.z);
         this.ll111llII1II1.setOnGround(this.lastOnGround);
         this.ll111llII1II1.setVelocity(this.lIlI1Il11);
      }
   }

   private static void ll1III() {
   }

   private static boolean l1lll11l1l(double var0, double var2, double var4) {
      if (llIIl11Il1l11111III1I.world == null) {
         return true;
      }

      for (double var6 = 0.01; var6 <= 1.5; var6 += 0.25) {
         if (!llIIl11Il1l11111III1I.world.isSpaceEmpty(l1I1IlllIlI(var0, var2 - var6, var4))) {
            return true;
         }
      }

      return false;
   }

   public void II1Il11l111II11IIl(ClientWorld var1, Vec3d var2) {
      if (__avt == 23070) {
         this.l1I1IllIIIlI11();
         this.l1l1lII1lllllI1llIll1l = "";
         this.ll111llII1II1 = new ImplOtherClientPlayerEntity(var1, new GameProfile(this.lIIII11IlI1IllI1Ill111, ""));
         this.ll111llII1II1.setId(Integer.MAX_VALUE - ThreadLocalRandom.current().nextInt(1, 100000));
         this.ll111llII1II1.setCustomNameVisible(false);
         this.ll111llII1II1.setInvisible(false);
         this.ll111llII1II1.setNoGravity(true);
         this.PotionItemFilter(II1Il11l111II11IIl.l1I1IlllIlI().I1I1lI111lII1().ll1lllllllII1Il1l1());
         EntityAttributeInstance var3 = this.ll111llII1II1.getAttributeInstance(EntityAttributes.STEP_HEIGHT);
         if (var3 != null) {
            var3.setBaseValue(0.6);
         }

         this.lIl11lIIIlI1lI1llll = var2;
         this.Il111l11l1 = var2;
         this.II1l1II1Illl1IIlI1ll1l1II1 = var2;
         this.lIlI1Il11 = Vec3d.ZERO;
         this.lIllIIll11IlI1l1II111I = 0.0F;
         this.lII1lI1lII1l11IIllIllII = 0.0F;
         this.ll1lllI1lIIIlI1Il11lI1llII11I = 0.0F;
         this.Il11l1Il11 = 0.0F;
         this.IIIlIIl1I11lI1Illllllll1lI = 0.0F;
         this.IIl1IIl11Illl1Il1 = var2.x;
         this.l11l1IllIII11l1l = var2.z;
         this.I1l1lIlII1l1 = System.currentTimeMillis();
         this.ll111llII1II1.refreshPositionAndAngles(var2.x, var2.y, var2.z, 0.0F, 0.0F);
         this.ll111llII1II1.setHeadYaw(0.0F);
         this.ll111llII1II1.setBodyYaw(0.0F);
         var1.addEntity(this.ll111llII1II1);
      } else {
         throw new IllegalStateException();
      }
   }

   @Generated
   public boolean l11l11lII11lIl1l() {
      return this.II1I11l1I1111IIIlll11Il1l;
   }

   public void PotionItemFilter(float var1) {
      if (this.ll111llII1II1 != null) {
         EntityAttributeInstance var2 = this.ll111llII1II1.getAttributeInstance(EntityAttributes.SCALE);
         if (var2 != null) {
            var2.setBaseValue(var1);
         }
      }
   }

   public void l1I1IllIIIlI11() {
      if (__avt == 23070) {
         lIl1lIll1IllIllllIl.l1I1IlllIlI(this);
         if (this.ll111llII1II1 != null) {
            this.ll111llII1II1.setRemoved(RemovalReason.KILLED);
            this.ll111llII1II1.onRemoved();
            this.ll111llII1II1 = null;
         }

         llll1Il1lII1.l11IllI1I11(this.lIIII11IlI1IllI1Ill111);
      } else {
         throw new IllegalStateException();
      }
   }

   public void lIlIl1I111ll111lI11l1l1(String var1) {
      if (var1 != null && !var1.isBlank()) {
         if (!var1.equals(this.l1l1lII1lllllI1llIll1l)) {
            this.l1l1lII1lllllI1llIll1l = var1;
            llll1Il1lII1.II1Il11l111II11IIl(this.lIIII11IlI1IllI1Ill111, var1);
         }
      } else {
         llll1Il1lII1.l11IllI1I11(this.lIIII11IlI1IllI1Ill111);
         this.l1l1lII1lllllI1llIll1l = "";
      }
   }

   @Generated
   public float IIl1l1II1I11IllI1I111Ill1() {
      return this.ll1lllI1lIIIlI1Il11lI1llII11I;
   }

   public void II1Il11l111II11IIl(Vec3d var1, float var2, boolean var3) {
      this.II1l1II1Illl1IIlI1ll1l1II1 = this.Il111l11l1;
      this.ll1lllI1lIIIlI1Il11lI1llII11I = this.lIllIIll11IlI1l1II111I;
      this.lIl11lIIIlI1lI1llll = var1;
      this.Il111l11l1 = var1;
      this.lIllIIll11IlI1l1II111I = var2;
      this.lII1lI1lII1l11IIllIllII = var2;
      this.IIIlIIl1I11lI1Illllllll1lI = var2;
      this.I1IlllIl11I1l();
   }

   private static int __aetherealVaultGate() {
      return 23070;
   }

   public void I1111lI1lIIIl111I1l11l() {
   }

   @Generated
   public String ll11llll111Il1IIII() {
      return this.l1l1lII1lllllI1llIll1l;
   }

   @Generated
   public void lIIIlI1III1(boolean var1) {
      this.II1I11l1I1111IIIlll11Il1l = var1;
   }

   private static Box l1I1IlllIlI(double var0, double var2, double var4) {
      return new Box(var0 - 0.12, var2, var4 - 0.12, var0 + 0.12, var2 + 0.72, var4 + 0.12);
   }

   @Generated
   public Vec3d lIII1l1I1lIllI1llIIlIlll() {
      return this.II1l1II1Illl1IIlI1ll1l1II1;
   }

   public boolean l1ll1111lllI1l() {
      if (this.ll111llII1II1 == null || this.ll111llII1II1.isRemoved()) {
         return false;
      } else {
         return llIIl11Il1l11111III1I.world == null ? false : llIIl11Il1l11111III1I.world.getEntityById(this.ll111llII1II1.getId()) == this.ll111llII1II1;
      }
   }

   public Vec3d SkullItemFilter(float var1) {
      return this.II1l1II1Illl1IIlI1ll1l1II1 != null && this.Il111l11l1 != null
         ? new Vec3d(
            MathHelper.lerp(var1, this.II1l1II1Illl1IIlI1ll1l1II1.x, this.Il111l11l1.x),
            MathHelper.lerp(var1, this.II1l1II1Illl1IIlI1ll1l1II1.y, this.Il111l11l1.y),
            MathHelper.lerp(var1, this.II1l1II1Illl1IIlI1ll1l1II1.z, this.Il111l11l1.z)
         )
         : this.Il111l11l1;
   }

   @Generated
   public ImplOtherClientPlayerEntity lI1lIl1l11ll111Il11Il() {
      return this.ll111llII1II1;
   }

   @Generated
   public float ll1III_R1() {
      return this.lII1lI1lII1l11IIllIllII;
   }

   @Generated
   public UUID IIII1l1ll1lll1l() {
      return this.lIIII11IlI1IllI1Ill111;
   }

   private static boolean IllI1l1l1(double var0, double var2, double var4) {
      return llIIl11Il1l11111III1I.world != null && !llIIl11Il1l11111III1I.world.isSpaceEmpty(l1I1IlllIlI(var0, var2, var4));
   }
}
