package org.zenith.base.rotation.mods;

import net.minecraft.entity.LivingEntity;
import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.util.math.Box;
import net.minecraft.util.math.MathHelper;
import net.minecraft.util.math.Vec3d;
import org.zenith.I1I111ll;
import org.zenith.I1l1I1II1ll1ll1111;
import org.zenith.SimulatedPlayerInput;
import org.zenith.I1lll11l;
import org.zenith.Rotation;
import org.zenith.IlI1111II1l1lI;
import org.zenith.GownoRotationConfig;
import org.zenith.l1I11III1lllIII1l;
import org.zenith.llI1I11I1I1l11Il1I111I1lllIII1;
import org.zenith.client.modules.impl.combat.Aura;

public final class l11II1IIl1IIlIll1IIl extends I1l1I1II1ll1ll1111 {
   private static final int lI1l11Il1II1Il1Il1IlI = Integer.MIN_VALUE;
   private static final int Illl1ll1IIlIIll1I1I1I = 59;
   private static final int llIl1lIl1l = 0;
   private static final int l1l1IlIll1lI11IllIlIllllll = 1;
   private static final int llII1llI11l = 16;
   private static final float I1I1lIIIII1IIl11I = 50.0F;
   private static final float I1I1111II1lIlII1IlIIII1I11 = 176.0F;
   private static final float l1lIl1lIIl1Ill1I1Ill = 8.0F;
   private static final float IIllll1Il1l1l111ll = 8.0F;
   private static final String[] Il1I111llI11IIIl1l11ll11lllll = new String[]{
      "target_center_delta_yaw_count_units",
      "target_center_delta_pitch_count_units",
      "target_box_min_delta_yaw_count_units",
      "target_box_max_delta_yaw_count_units",
      "target_box_min_delta_pitch_count_units",
      "target_box_max_delta_pitch_count_units",
      "target_box_width_yaw_count_units",
      "target_box_height_pitch_count_units",
      "target_center_yaw_by_box_width",
      "target_center_pitch_by_box_height",
      "target_center_angular_distance_count_units",
      "target_center_direction_sin",
      "target_center_direction_cos",
      "aim_x_norm_in_target_box",
      "aim_y_norm_in_target_box",
      "aim_inside_target_box",
      "target_center_distance",
      "target_center_horizontal_distance",
      "target_center_vertical_distance_abs",
      "aim_inside_target_box_ticks_clamped",
      "aim_outside_target_box_ticks",
      "ticks_since_entered_target_box",
      "ticks_since_left_target_box",
      "target_center_delta_yaw_change_count_units",
      "target_center_delta_pitch_change_count_units",
      "target_center_distance_change",
      "yaw_target_drift_count_units",
      "pitch_target_drift_count_units",
      "sim_2t_target_center_delta_yaw_count_units",
      "sim_2t_target_center_delta_pitch_count_units",
      "target_motion_x",
      "target_motion_y",
      "target_motion_z",
      "yaw_mouse_count",
      "pitch_mouse_count",
      "yaw_velocity_mouse_counts",
      "pitch_velocity_mouse_counts",
      "yaw_acceleration_mouse_counts",
      "pitch_acceleration_mouse_counts",
      "yaw_jerk_mouse_counts",
      "pitch_jerk_mouse_counts",
      "mouse_dx_nonzero_streak_ticks",
      "mouse_dy_nonzero_streak_ticks",
      "yaw_sign_flip_ticks_ago",
      "pitch_sign_flip_ticks_ago",
      "yaw_mouse_static_help",
      "pitch_mouse_static_help",
      "yaw_current_to_peak_abs_ratio",
      "pitch_current_to_peak_abs_ratio",
      "yaw_peak_mouse_count_abs",
      "pitch_peak_mouse_count_abs",
      "movement_input_forward",
      "movement_input_backward",
      "movement_input_left",
      "movement_input_right",
      "movement_input_jump",
      "player_motion_x",
      "player_motion_y",
      "player_motion_z"
   };
   private int lll1II1lI1II11IlIlI = Integer.MIN_VALUE;
   private boolean II1l11111IlI1I1lIIl11III = false;
   private float lI111llIlIlI1IIIlIl1l = 0.0F;
   private float Ill1Il1llI1IIl1IIl = 0.0F;
   private float I1llII1II11I111lIllIlII11I1III = 0.0F;
   private float II1l1IlIlllIII1l1IlIII1I1ll1l = 0.0F;
   private float I11l1I1l1I = 0.0F;
   private float llll1Il1lll1l1l1IlI11lI1l1I1I = 0.0F;
   private boolean II1l1lllIIlI11I1 = false;
   private float lIlI1IIIIlIIIlIIlIl = 0.0F;
   private float II111llIl1Il1IIIlIIl11 = 0.0F;
   private float lllIl1I1l1I = 0.0F;
   private float lII1l1I1II1l1111ll1 = 0.0F;
   private float lI1II11l1I = 0.0F;
   private float I1II11ll1lIlIlI = 0.0F;
   private int l11I111l1IlIlIlll = 0;
   private int lllIII1IIII1lIlIIlIIIll1lIl1II = 0;
   private float II111Il111I1lI = 0.0F;
   private float II1I1l111lI11ll11Il1IIll1 = 0.0F;
   private float I11111I1ll1Il1IIII11I1lIll = 0.0F;
   private float IllIIllIIl1llI = 0.0F;
   private l11II1IIl1IIlIll1IIl.II1Il11l111II11IIl I1lIIlI1IIII1l11l1llIl11I1ll = null;
   private float[] IllI1Ill11lIIlIlI1IIl11 = null;
   private final llI1I11I1I1l11Il1I111I1lllIII1 lIl1I1llI11l1 = Il1I1lllIl1();
   float offset;
   private static final int __avt = __aetherealVaultGate();

   private Rotation II1Il11l111II11IIl(GownoRotationConfig var1, Rotation var2, LivingEntity var3) {
      Rotation var4 = GA.I1IIIII1IIlIIllIlI1I1l1l1lIII();
      if (this.lIl1I1llI11l1 == null) {
         return var4;
      }

      if (var2 == null || var2.IIIIl11lII1I1lIllIl()) {
         this.IlIII1lII1Il111IlI11llllIl111();
         return var4;
      }

      if (var3 == null) {
         return I1I111ll.IIlI1I1IIl1IllllllI1IIIl();
      }

      if (var3 != null && var3.isAlive()) {
         Box var5 = var3.getBoundingBox();
         if (var5 == null) {
            this.IlIII1lII1Il111IlI11llllIl111();
            return var4;
         }

         int var6 = var3.getId();
         if (this.lll1II1lI1II11IlIlI != var6) {
            this.IlIII1lII1Il111IlI11llllIl111();
            this.lll1II1lI1II11IlIlI = var6;
         }

         float var7 = var4.I1lIlI1lI11I1lIIII();
         float var8 = var4.lIl11l1I1lllI1I1l();
         if (!this.II1l11111IlI1I1lIIl11III) {
            this.lI111llIlIlI1IIIlIl1l = var7;
            this.Ill1Il1llI1IIl1IIl = var8;
            this.II1l11111IlI1I1lIIl11III = true;
            return var4;
         }

         float var9 = MathHelper.wrapDegrees(var7 - this.lI111llIlIlI1IIIlIl1l);
         float var10 = var8 - this.Ill1Il1llI1IIl1IIl;
         Vec3d var11 = GC.player.getEntityPos();
         Vec3d var12 = this.II1Il11l111II11IIl(var3, var5);
         Vec3d var13 = this.I1lIIII1III1lIlIl1l(var11);
         float var14 = 0.21217355F;
         if (!this.isFinite(var14)) {
            this.IllI1Ill11lIIlIlI1IIl11 = null;
            this.lI111llIlIlI1IIIlIl1l = var7;
            this.Ill1Il1llI1IIl1IIl = var8;
            return var4;
         }

         float[] var15 = this.II1Il11l111II11IIl(var4, GC.player.getEyePos(), var3, var5, var9, var10, var12, var13, var14);
         this.lI111llIlIlI1IIIlIl1l = var7;
         this.Ill1Il1llI1IIl1IIl = var8;
         if (var15 != null && var15.length == 59 && this.l1I1IIl111Il1l1l(var15)) {
            this.IllI1Ill11lIIlIlI1IIl11 = (float[])var15.clone();
            this.I1lIIlI1IIII1l11l1llIl11I1ll = new l11II1IIl1IIlIll1IIl.II1Il11l111II11IIl(var15, var11, var5, var14);
            int[] var16 = this.lIl1I1llI11l1.IllI1l1l1(var15);
            if (GC.player.ticksSinceLastAttack < 6) {
               this.offset = MathHelper.clamp(this.offset - 0.3F, 0.0F, 1.0F);
            } else {
               this.offset = MathHelper.clamp(this.offset + 1.0F, 0.0F, 1.0F);
            }

            int[] var17 = new int[]{(int)(this.II1Il11l111II11IIl(var16[0], var15[0], 1.0F, 0.9F) * this.offset), var16[1]};
            return var4.IlII1lII1lIIIll(var17[0] * var14, var17[1] * var14);
         } else {
            this.IllI1Ill11lIIlIlI1IIl11 = null;
            this.lIl1I1llI11l1.reset();
            return var4;
         }
      } else {
         this.IlIII1lII1Il111IlI11llllIl111();
         return var4;
      }
   }

   private static float II1Il11l111II11IIl(float var0, float var1) {
      return 0.0F;
   }

   private float l1IIIIl1lII1IlIIIll1(float var1, float var2) {
      return Math.round(var1 / var2);
   }

   private boolean l1lll11l1l(Vec3d var1) {
      return var1 != null && this.isFinite((float)var1.x) && this.isFinite((float)var1.y) && this.isFinite((float)var1.z);
   }

   private float ItemFilter(float var1, float var2) {
      return var2 > 0.0F ? Math.abs(var1) / var2 : 0.0F;
   }

   private static int __aetherealVaultGate() {
      return 23070;
   }

   private Rotation II1Il11l111II11IIl(Vec3d var1, Vec3d var2) {
      return I1I111ll.IIIl1llll1lIIlI1lIlII1l1lI1III(var2.subtract(var1));
   }

   private float[] II1Il11l111II11IIl(
      Rotation var1, Vec3d var2, LivingEntity var3, Box var4, float var5, float var6, Vec3d var7, Vec3d var8, float var9
   ) {
      Vec3d[] var10 = new Vec3d[]{
         new Vec3d(var4.minX, var4.minY, var4.minZ),
         new Vec3d(var4.minX, var4.minY, var4.maxZ),
         new Vec3d(var4.minX, var4.maxY, var4.minZ),
         new Vec3d(var4.minX, var4.maxY, var4.maxZ),
         new Vec3d(var4.maxX, var4.minY, var4.minZ),
         new Vec3d(var4.maxX, var4.minY, var4.maxZ),
         new Vec3d(var4.maxX, var4.maxY, var4.minZ),
         new Vec3d(var4.maxX, var4.maxY, var4.maxZ)
      };
      Vec3d var11 = this.l1I1IlllIlI(var4);
      Rotation var12 = this.II1Il11l111II11IIl(var2, var11);
      l1I11III1lllIII1l var13 = var1.CosmeticsConfig(var12);
      float var14 = var13.l1llI1lI1l1I1lIIl1lIll();
      float var15 = var13.l1llIlI1Il();
      if (this.isFinite(var14) && this.isFinite(var15)) {
         Vec3d var16 = this.II1Il11l111II11IIl(var1, var2);
         Box var17 = this.II1Il11l111II11IIl(var3, var4, var7);
         l1I11III1lllIII1l var18 = var1.CosmeticsConfig(this.II1Il11l111II11IIl(var16, this.l1I1IlllIlI(var17)));
         float var19 = var18.l1llI1lI1l1I1lIIl1lIll();
         float var20 = var18.l1llIlI1Il();
         if (this.isFinite(var19) && this.isFinite(var20)) {
            float var21 = Float.MAX_VALUE;
            float var22 = -Float.MAX_VALUE;
            float var23 = Float.MAX_VALUE;
            float var24 = -Float.MAX_VALUE;

            for (Vec3d var28 : var10) {
               Rotation var29 = this.II1Il11l111II11IIl(var2, var28);
               l1I11III1lllIII1l var30 = var1.CosmeticsConfig(var29);
               float var31 = var30.l1llI1lI1l1I1lIIl1lIll();
               float var32 = var30.l1llIlI1Il();
               if (this.isFinite(var31) && this.isFinite(var32)) {
                  var31 = this.I1I1lI111lII1(var31, var14);
                  var21 = Math.min(var21, var31);
                  var22 = Math.max(var22, var31);
                  var23 = Math.min(var23, var32);
                  var24 = Math.max(var24, var32);
               }
            }

            if (var21 == Float.MAX_VALUE) {
               var21 = var14;
               var22 = var14;
               var23 = var15;
               var24 = var15;
            }

            var14 = this.I1I1lI111lII1(var14, var14);
            float var74 = var22 - var21;
            float var75 = var24 - var23;
            float var76 = (float)(var11.x - var2.x);
            float var77 = Math.abs((float)(var11.y - var2.y));
            float var78 = (float)(var11.z - var2.z);
            float var79 = (float)var2.distanceTo(var11);
            float var81 = this.hypot(var76, var78);
            boolean var82 = var21 <= 0.0F && var22 >= 0.0F;
            boolean var33 = var23 <= 0.0F && var24 >= 0.0F;
            float var34 = 0.0F;
            if (var82 && Math.abs(var74) > 1.0E-6F) {
               var34 = MathHelper.clamp((0.0F - var21) / var74, 0.0F, 1.0F);
            }

            float var35 = 0.0F;
            if (var33 && Math.abs(var75) > 1.0E-6F) {
               var35 = MathHelper.clamp((0.0F - var23) / var75, 0.0F, 1.0F);
            }

            boolean var36 = var82 && var33;
            this.lIlI1IIIIlIIIlIIlIl = var36 ? MathHelper.clamp(this.lIlI1IIIIlIIIlIIlIl + 1.0F, 0.0F, 50.0F) : 0.0F;
            this.II111llIl1Il1IIIlIIl11 = var36 ? 0.0F : Math.min(this.II111llIl1Il1IIIlIIl11 + 1.0F, 8.0F);
            float var37 = var5;
            float var38 = var6;
            float var39 = var37 - this.I1llII1II11I111lIllIlII11I1III;
            float var40 = var38 - this.II1l1IlIlllIII1l1IlIII1I1ll1l;
            float var41 = var39 - this.I11l1I1l1I;
            float var42 = var40 - this.llll1Il1lll1l1l1IlI11lI1l1I1I;
            float var43 = this.I1lIIlI1IIII1l11l1llIl11I1ll != null
               ? this.l11IllI1I11(this.I1lIIlI1IIII1l11l1llIl11I1ll.I111IIllIl1Il11IlllIIl11ll1[0], this.I1lIIlI1IIII1l11l1llIl11I1ll.I1I1lll1llIlI1l1ll)
               : var14;
            float var44 = this.I1lIIlI1IIII1l11l1llIl11I1ll != null
               ? this.l11IllI1I11(this.I1lIIlI1IIII1l11l1llIl11I1ll.I111IIllIl1Il11IlllIIl11ll1[1], this.I1lIIlI1IIII1l11l1llIl11I1ll.I1I1lll1llIlI1l1ll)
               : var15;
            float var45 = this.I1lIIlI1IIII1l11l1llIl11I1ll != null ? this.I1lIIlI1IIII1l11l1llIl11I1ll.I111IIllIl1Il11IlllIIl11ll1[16] : var79;
            float var46 = MathHelper.wrapDegrees(var14 - var43);
            float var47 = var15 - var44;
            float var48 = var79 - var45;
            float var49 = var14 / Math.max(Math.abs(var74), 0.1F);
            float var50 = var15 / Math.max(Math.abs(var75), 0.1F);
            float var51 = (float)Math.sqrt(var14 * var14 + var15 * var15);
            float var52 = (float)Math.atan2(var15, var14);
            float var53 = (float)Math.sin(var52);
            float var54 = (float)Math.cos(var52);
            float var55 = this.l1IIIIl1lII1IlIIIll1(var37, var9);
            float var56 = this.l1IIIIl1lII1IlIIIll1(var38, var9);
            float var57 = this.I1l11IIlIIIll1l1lI1II(var14, var9);
            float var58 = this.I1l11IIlIIIll1l1lI1II(var15, var9);
            float var59 = 0.0F;
            float var60 = 0.0F;
            float var61 = 0.0F;
            float var62 = 0.0F;
            if (this.I1lIIlI1IIII1l11l1llIl11I1ll != null) {
               float var63 = this.I1lIIlI1IIII1l11l1llIl11I1ll.I111IIllIl1Il11IlllIIl11ll1[0];
               float var64 = this.I1lIIlI1IIII1l11l1llIl11I1ll.I111IIllIl1Il11IlllIIl11ll1[1];
               float var65 = var63 - var55;
               float var66 = var64 - var56;
               var59 = Math.abs(var63) - Math.abs(var65);
               var60 = Math.abs(var64) - Math.abs(var66);
               var61 = var57 - var65;
               var62 = var58 - var66;
            }

            this.lI1II11l1I = var55 != 0.0F ? this.lI1II11l1I + 1.0F : 0.0F;
            this.I1II11ll1lIlIlI = var56 != 0.0F ? this.I1II11ll1lIlIlI + 1.0F : 0.0F;
            int var83 = this.CloudSocial(var55);
            int var84 = this.CloudSocial(var56);
            this.I11111I1ll1Il1IIII11I1lIll = this.II1Il11l111II11IIl(var55, var83, this.l11I111l1IlIlIlll, this.I11111I1ll1Il1IIII11I1lIll);
            this.IllIIllIIl1llI = this.II1Il11l111II11IIl(var56, var84, this.lllIII1IIII1lIlIIlIIIll1lIl1II, this.IllIIllIIl1llI);
            float var85 = this.ItemFilter(var55, this.I11111I1ll1Il1IIII11I1lIll);
            float var86 = this.ItemFilter(var56, this.IllIIllIIl1llI);
            this.II111Il111I1lI = this.II1Il11l111II11IIl(var83, this.l11I111l1IlIlIlll, this.II111Il111I1lI);
            this.II1I1l111lI11ll11Il1IIll1 = this.II1Il11l111II11IIl(var84, this.lllIII1IIII1lIlIIlIIIll1lIl1II, this.II1I1l111lI11ll11Il1IIll1);
            this.l11I111l1IlIlIlll = var83 != 0 ? var83 : this.l11I111l1IlIlIlll;
            this.lllIII1IIII1lIlIIlIIIll1lIl1II = var84 != 0 ? var84 : this.lllIII1IIII1lIlIIlIIIll1lIl1II;
            float var67 = GC.player.input.playerInput.forward() ? 1.0F : 0.0F;
            float var68 = GC.player.input.playerInput.backward() ? 1.0F : 0.0F;
            float var69 = GC.player.input.playerInput.left() ? 1.0F : 0.0F;
            float var70 = GC.player.input.playerInput.right() ? 1.0F : 0.0F;
            float var71 = GC.player.input.playerInput.jump() ? 1.0F : 0.0F;
            if (var36) {
               this.lllIl1I1l1I = MathHelper.clamp(this.II1l1lllIIlI11I1 ? this.lllIl1I1l1I + 1.0F : 1.0F, 0.0F, 176.0F);
               this.lII1l1I1II1l1111ll1 = 0.0F;
            } else {
               this.lllIl1I1l1I = 0.0F;
               this.lII1l1I1II1l1111ll1 = MathHelper.clamp(this.II1l1lllIIlI11I1 ? 1.0F : this.lII1l1I1II1l1111ll1 + 1.0F, 0.0F, 8.0F);
            }

            float[] var72 = new float[]{
               var57,
               var58,
               this.I1l11IIlIIIll1l1lI1II(var21, var9),
               this.I1l11IIlIIIll1l1lI1II(var22, var9),
               this.I1l11IIlIIIll1l1lI1II(var23, var9),
               this.I1l11IIlIIIll1l1lI1II(var24, var9),
               this.I1l11IIlIIIll1l1lI1II(var74, var9),
               this.I1l11IIlIIIll1l1lI1II(var75, var9),
               var49,
               var50,
               this.I1l11IIlIIIll1l1lI1II(var51, var9),
               var53,
               var54,
               var34,
               var35,
               var36 ? 1.0F : 0.0F,
               var79,
               var81,
               var77,
               this.lIlI1IIIIlIIIlIIlIl,
               this.II111llIl1Il1IIIlIIl11,
               this.lllIl1I1l1I,
               this.lII1l1I1II1l1111ll1,
               this.I1l11IIlIIIll1l1lI1II(var46, var9),
               this.I1l11IIlIIIll1l1lI1II(var47, var9),
               var48,
               var61,
               var62,
               this.I1l11IIlIIIll1l1lI1II(var19, var9),
               this.I1l11IIlIIIll1l1lI1II(var20, var9),
               (float)var7.x,
               (float)var7.y,
               (float)var7.z,
               var55,
               var56,
               var55,
               var56,
               this.l1IIIIl1lII1IlIIIll1(var39, var9),
               this.l1IIIIl1lII1IlIIIll1(var40, var9),
               this.l1IIIIl1lII1IlIIIll1(var41, var9),
               this.l1IIIIl1lII1IlIIIll1(var42, var9),
               this.lI1II11l1I,
               this.I1II11ll1lIlIlI,
               this.II111Il111I1lI,
               this.II1I1l111lI11ll11Il1IIll1,
               var59,
               var60,
               var85,
               var86,
               this.I11111I1ll1Il1IIII11I1lIll,
               this.IllIIllIIl1llI,
               var67,
               var68,
               var69,
               var70,
               var71,
               (float)var8.x,
               (float)var8.y,
               (float)var8.z
            };
            if (!this.l1I1IIl111Il1l1l(var72)) {
               return null;
            }

            this.I1llII1II11I111lIllIlII11I1III = var37;
            this.II1l1IlIlllIII1l1IlIII1I1ll1l = var38;
            this.I11l1I1l1I = var39;
            this.llll1Il1lll1l1l1IlI11lI1l1I1I = var40;
            this.II1l1lllIIlI11I1 = var36;
            return var72;
         } else {
            return null;
         }
      } else {
         return null;
      }
   }

   private LivingEntity l1IIl1llllIII() {
      LivingEntity var1 = Aura.lIII11IlIIIlIIl1llllI11I.l1IlI11ll1l11II11();
      return var1 != null && var1.isAlive() ? var1 : null;
   }

   private float I1I1lI111lII1(float var1, float var2) {
      float var3 = var1 - var2;
      return !Float.isFinite(var3) ? var1 : var2 + MathHelper.wrapDegrees(var3);
   }

   public String[] I11I1III1I1I11111lllII111l() {
      return (String[])Il1I111llI11IIIl1l11ll11lllll.clone();
   }

   private float I1l11IIlIIIll1l1lI1II(float var1, float var2) {
      return var1 / var2;
   }

   private Vec3d II1Il11l111II11IIl(Rotation var1, Vec3d var2) {
      Vec3d var3 = GC.player.getEntityPos();
      Vec3d var4 = var2.subtract(var3);

      try {
         SimulatedPlayerInput var5 = SimulatedPlayerInput.II1Il11l111II11IIl(
            SimulatedPlayerInput.II1Il11l111II11IIl.lIIl11l111lIIl1ll(GC.player.input.playerInput)
         );
         var5.Il11l1Il11 = var1.I1lIlI1lI11I1lIIII();
         var5.lllI1l1111l1IlIIl1I1lI = var1.lIl11l1I1lllI1I1l();
         var5.tick();
         var5.tick();
         Vec3d var6 = var5.lIl11lIIIlI1lI1llll.add(var4);
         return this.l1lll11l1l(var6) ? var6 : var2;
      } catch (Throwable var7) {
         return var2;
      }
   }

   private boolean isFinite(float var1) {
      return !Float.isNaN(var1) && !Float.isInfinite(var1);
   }

   private Vec3d l1I1IlllIlI(Box var1) {
      return new Vec3d((var1.minX + var1.maxX) * 0.5, (var1.minY + var1.maxY) * 0.5, (var1.minZ + var1.maxZ) * 0.5);
   }

   private int CloudSocial(float var1) {
      if (var1 > 0.0F) {
         return 1;
      } else {
         return var1 < 0.0F ? -1 : 0;
      }
   }

   private Vec3d II1Il11l111II11IIl(LivingEntity var1, Box var2) {
      if (this.I1lIIlI1IIII1l11l1llIl11I1ll != null && var2 != null && this.I1lIIlI1IIII1l11l1llIl11I1ll.llIll1IIIIIll1ll1llI1I1I1I != null) {
         Vec3d var3 = this.l1I1IlllIlI(var2).subtract(this.l1I1IlllIlI(this.I1lIIlI1IIII1l11l1llIl11I1ll.llIll1IIIIIll1ll1llI1I1I1I));
         if (this.l1lll11l1l(var3) && var3.lengthSquared() > 1.0E-10) {
            return var3;
         }
      }

      Vec3d var4 = var1 == null ? Vec3d.ZERO : var1.getVelocity();
      return this.l1lll11l1l(var4) ? var4 : Vec3d.ZERO;
   }

   private Vec3d I1lIIII1III1lIlIl1l(Vec3d var1) {
      if (this.I1lIIlI1IIII1l11l1llIl11I1ll != null && var1 != null) {
         Vec3d var2 = var1.subtract(this.I1lIIlI1IIII1l11l1llIl11I1ll.II1l1lIllllll11ll1);
         if (this.l1lll11l1l(var2) && var2.lengthSquared() > 1.0E-10) {
            return var2;
         }
      }

      Vec3d var3 = GC.player.getVelocity();
      return this.l1lll11l1l(var3) ? var3 : Vec3d.ZERO;
   }

   private static llI1I11I1I1l11Il1I111I1lllIII1 Il1I1lllIl1() {
      if (__avt == 23070) {
         IlI1111II1l1lI var0 = IlI1111II1l1lI.Ill111ll1Il11llllIIl1();
         if (var0 != null) {
            return new I1lll11l(var0);
         }

         System.err.println("[AimPolicy] artifact not found; TestRotationMode disabled");
         return null;
      } else {
         throw new IllegalStateException();
      }
   }

   public float[] lII1ll11II1ll1I1l111Il1lI() {
      return this.IllI1Ill11lIIlIlI1IIl11 == null ? null : (float[])this.IllI1Ill11lIIlIlI1IIl11.clone();
   }

   private boolean l1I1IIl111Il1l1l(float[] var1) {
      if (var1 == null) {
         return false;
      }

      for (float var5 : var1) {
         if (!this.isFinite(var5)) {
            return false;
         }
      }

      return true;
   }

   private float II1Il11l111II11IIl(float var1, int var2, int var3, float var4) {
      float var5 = Math.abs(var1);
      if (var2 == 0) {
         return 0.0F;
      } else {
         return var3 != 0 && var2 == var3 ? Math.max(var4, var5) : var5;
      }
   }

   private Box II1Il11l111II11IIl(LivingEntity var1, Box var2, Vec3d var3) {
      if (var1 instanceof PlayerEntity var4) {
         try {
            SimulatedPlayerInput var5 = SimulatedPlayerInput.II1Il11l111II11IIl(
               var4, SimulatedPlayerInput.II1Il11l111II11IIl.NetRegionManager(var4)
            );
            var5.tick();
            var5.tick();
            if (var5.zv != null && this.l1lll11l1l(var5.lIl11lIIIlI1lI1llll)) {
               return var5.zv;
            }
         } catch (Throwable var6) {
         }
      }

      Vec3d var7 = var3 == null ? Vec3d.ZERO : var3.multiply(2.0);
      return this.l1lll11l1l(var7) ? var2.offset(var7) : var2;
   }

   private double II1Il11l111II11IIl(double var1, float var3, float var4, float var5) {
      boolean var6 = Math.signum(var1) == Math.signum(var3);
      float var7 = var6 ? var4 : var5;
      return var1 * var7;
   }

   private void IlIII1lII1Il111IlI11llllIl111() {
      this.lll1II1lI1II11IlIlI = Integer.MIN_VALUE;
      this.II1l11111IlI1I1lIIl11III = false;
      this.lI111llIlIlI1IIIlIl1l = 0.0F;
      this.Ill1Il1llI1IIl1IIl = 0.0F;
      this.I1llII1II11I111lIllIlII11I1III = 0.0F;
      this.II1l1IlIlllIII1l1IlIII1I1ll1l = 0.0F;
      this.I11l1I1l1I = 0.0F;
      this.llll1Il1lll1l1l1IlI11lI1l1I1I = 0.0F;
      this.II1l1lllIIlI11I1 = false;
      this.lIlI1IIIIlIIIlIIlIl = 0.0F;
      this.II111llIl1Il1IIIlIIl11 = 0.0F;
      this.lllIl1I1l1I = 0.0F;
      this.lII1l1I1II1l1111ll1 = 0.0F;
      this.lI1II11l1I = 0.0F;
      this.I1II11ll1lIlIlI = 0.0F;
      this.l11I111l1IlIlIlll = 0;
      this.lllIII1IIII1lIlIIlIIIll1lIl1II = 0;
      this.II111Il111I1lI = 0.0F;
      this.II1I1l111lI11ll11Il1IIll1 = 0.0F;
      this.I11111I1ll1Il1IIII11I1lIll = 0.0F;
      this.IllIIllIIl1llI = 0.0F;
      this.I1lIIlI1IIII1l11l1llIl11I1ll = null;
      this.IllI1Ill11lIIlIlI1IIl11 = null;
      if (this.lIl1I1llI11l1 != null) {
         this.lIl1I1llI11l1.reset();
      }
   }

   private float hypot(float var1, float var2) {
      return (float)Math.sqrt(var1 * var1 + var2 * var2);
   }

   public Rotation II1Il11l111II11IIl(GownoRotationConfig var1, Rotation var2) {
      if (__avt == 23070) {
         return this.II1Il11l111II11IIl(var1, var2, this.l1IIl1llllIII());
      } else {
         throw new IllegalStateException();
      }
   }

   private float l11IllI1I11(float var1, float var2) {
      return this.isFinite(var2) && var2 > 0.0F ? var1 * var2 : var1;
   }

   public String Il1II111I1I11lI() {
      return this.lIl1I1llI11l1 == null ? "unavailable" : this.lIl1I1llI11l1.lIl1I11IlI1I();
   }

   private float II1Il11l111II11IIl(int var1, int var2, float var3) {
      return var1 != 0 && var2 != 0 && var1 != var2 ? 0.0F : var3 + 1.0F;
   }

   public void l111I111IlII1() {
      this.IlIII1lII1Il111IlI11llllIl111();
   }

   public static final class II1Il11l111II11IIl {
      private final float[] I111IIllIl1Il11IlllIIl11ll1;
      private final Vec3d II1l1lIllllll11ll1;
      private final Box llIll1IIIIIll1ll1llI1I1I1I;
      private final float I1I1lll1llIlI1l1ll;
      private static final int __avt = 0;

      private II1Il11l111II11IIl(float[] var1, Vec3d var2, Box var3, float var4) {
         this.I111IIllIl1Il11IlllIIl11ll1 = (float[])var1.clone();
         this.II1l1lIllllll11ll1 = var2;
         this.llIll1IIIIIll1ll1llI1I1I1I = var3;
         this.I1I1lll1llIlI1l1ll = var4;
      }

      private static int __aetherealVaultGate() {
         return 0;
      }
   }
}
