package org.zenith.client.modules.impl.combat;

import com.darkmagician6.eventapi.EventTarget;
import com.mojang.datafixers.util.Pair;
import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.IOException;
import java.lang.runtime.ObjectMethods;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.StandardOpenOption;
import java.time.Instant;
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Deque;
import java.util.HashMap;
import java.util.HashSet;
import java.util.IdentityHashMap;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.UUID;
import net.minecraft.block.BlockState;
import net.minecraft.client.util.math.MatrixStack.Entry;
import net.minecraft.entity.Entity;
import net.minecraft.entity.EntityPose;
import net.minecraft.entity.LivingEntity;
import net.minecraft.entity.attribute.EntityAttribute;
import net.minecraft.entity.attribute.EntityAttributes;
import net.minecraft.entity.effect.StatusEffect;
import net.minecraft.entity.effect.StatusEffectInstance;
import net.minecraft.entity.effect.StatusEffects;
import net.minecraft.fluid.FluidState;
import net.minecraft.item.ItemStack;
import net.minecraft.network.packet.s2c.play.PlayerPositionLookS2CPacket;
import net.minecraft.registry.Registries;
import net.minecraft.registry.entry.RegistryEntry;
import net.minecraft.registry.tag.BlockTags;
import net.minecraft.registry.tag.FluidTags;
import net.minecraft.util.PlayerInput;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.Box;
import net.minecraft.util.math.MathHelper;
import net.minecraft.util.math.Vec3d;
import net.minecraft.util.math.BlockPos.Mutable;
import net.minecraft.util.shape.VoxelShape;
import org.zenith.I11IlIlI1II111IIIlIIlI1l;
import org.zenith.I1I111ll;
import org.zenith.ModuleInfo;
import org.zenith.ModuleCategory;
import org.zenith.SimulatedPlayerInput;
import org.zenith.ButtonSetting;
import org.zenith.Rotation;
import org.zenith.IIIl1llll1lIIlI1lIlII1l1lI1III;
import org.zenith.Module;
import org.zenith.l1I11III1lllIII1l;
import org.zenith.BooleanSetting;
import org.zenith.lI11l1lIlIlI1l;
import org.zenith.lIlIlI1l1IIl;
import org.zenith.AttackEntityEvent;
import org.zenith.ll1lI111IIIIIIIlIl11I11II;
import org.zenith.PacketEvent;
import org.zenith.lll11lIl1IlllI11lIlI1IlIlIIIIl;
import org.zenith.ModeSetting;
import project.weye.metadata.Allow2Generation;
import project.weye.metadata.Allow2Generation.GenerationLevel;

@ModuleInfo(name = "RotationRecorder", category = ModuleCategory.COMBAT, description = "module.rotationrecorder.description")
@Allow2Generation(level = GenerationLevel.FAST)
public final class RotationRecorder extends Module {
   public static final RotationRecorder l1llI1IllIlI = new RotationRecorder();
   private static final String IlIll1I1II1lIIIII1I1I1IIllll1 = "module.rotationRecorder.mode.human";
   private static final String l1lIIIllllI1I11lI1 = "module.rotationRecorder.mode.aim";
   private final ModeSetting mode = new ModeSetting(
      "module.rotationRecorder.mode", "module.rotationRecorder.mode.desc", "module.rotationRecorder.mode.human", "module.rotationRecorder.mode.aim"
   );
   private final BooleanSetting disableLogs = new BooleanSetting("module.rotationRecorder.disableLogs", "module.rotationRecorder.disableLogs.desc", false);
   private final ButtonSetting openRecordingsFolder = new ButtonSetting(
      "module.rotationRecorder.openRecordingsFolder", "K", this::Illll1I1I1l11I1l111lIII
   );
   private static final String II1lIl1IllI1lII1111I = "rotation_dataset_v30_simpy_v2.csv";
   private static final String lII11llI11II1III1l = "rotation_aim_dataset_v2.csv";
   private static final String I111I11lllIIIIlIlI1IlI111Il = "rotation_world_snapshots_v7.jsonl";
   private static final int l11lllIl11 = 30;
   private static final int lIIll1IIl1I1l1IlllIlIIII1lI1 = 2;
   private static final int llI1llIlll11ll1IlllIl11IIIl1II = 1;
   private static final String llI11llllI1II111llII = "state_on_ground";
   private static final int l1II1II111IlI11Il11lII1II = 0;
   private static final int lI1III1Il1IlI11lI1llII1l1 = 1;
   private static final long l11lIlIlIllIl1I = -1L;
   private static final int l1I1llIIllIII = 6;
   private static final int lI1lI11I1l1lll1Il1llII111111I1 = 3;
   private static final int IIllI1IllIlll11lII1Il111I1l = 5;
   private static final long l1III11II1lI1ll1l11I11ll = 128L;
   private static final float lIl11I1II1Il = 50.0F;
   private static final float I1111I11I11IIlI1I1ll1l1ll1 = 50.0F;
   private static final float I11IIIlI1I1I111lIIl = 50.0F;
   private static final float Ill11l1Ill1l1IIIIl = 20.0F;
   private static final float IIIIIIllII1IIIIlII = 50.0F;
   private static final int ll1IlIIIll1l = 20;
   private static final int IIl1II1II11111ll11ll = 40;
   private static final int lIII1IlI1ll111llII1I1 = 10;
   private static final int lIIlllllIll = 64;
   private static final double I1lIIII11IIllIlI1111IlI = 256.0;
   private static final Path IlI11II1IlI1IIlI11I1ll = Path.of("rotation_recordings", "rotation_dataset_v30_simpy_v2.csv");
   private static final Path lIII1I1IIll11II = Path.of("rotation_recordings", "rotation_aim_dataset_v2.csv");
   private static final Path Il1Il1lll1 = Path.of("rotation_recordings", "rotation_world_snapshots_v7.jsonl");
   private static final Path I1I1II1ll111l1IIIl1Il = Path.of("rotation_recordings", "rotation_world_snapshots_v7.jsonl.next");
   private BufferedWriter l1I11llIllI1Ill1l1llI;
   private BufferedWriter lllIl1Il1I111;
   private boolean II1I1IIll1IlIIll1 = false;
   private boolean lIl11l1II1IlII11II11l11IlIIl = false;
   private long I1I1lllIIll = 0L;
   private long lII11I11Illl1Ill1l1 = 0L;
   private long I1I11l1Il1ll11llI1Il11II1IIIl = 1L;
   private long IlIll1lIllIII11l1II111II1IlI = 0L;
   private int IIII1I1I1lI1llllIIlIlllllIl1 = 0;
   private boolean ll1III111I11IIlIlIII1lIll1Ill = false;
   private boolean II1l11111IlI1I1lIIl11III = false;
   private float lI111llIlIlI1IIIlIl1l = 0.0F;
   private float Ill1Il1llI1IIl1IIl = 0.0F;
   private float I1llII1II11I111lIllIlII11I1III = 0.0F;
   private float II1l1IlIlllIII1l1IlIII1I1ll1l = 0.0F;
   private float I11l1I1l1I = 0.0F;
   private float llll1Il1lll1l1l1IlI11lI1l1I1I = 0.0F;
   private float lIlI1IIIIlIIIlIIlIl = 0.0F;
   private float ll11l1IlIllI1I1Il1II = 0.0F;
   private float lI1II11l1I = 0.0F;
   private float I1II11ll1lIlIlI = 0.0F;
   private int l11I111l1IlIlIlll = 0;
   private int lllIII1IIII1lIlIIlIIIll1lIl1II = 0;
   private float II111Il111I1lI = 50.0F;
   private float II1I1l111lI11ll11Il1IIll1 = 50.0F;
   private float I11111I1ll1Il1IIII11I1lIll = 0.0F;
   private float IllIIllIIl1llI = 0.0F;
   private RotationRecorder.I1I1lI111lII1 lIl111Illll11IIlI1I1111IIlIIIl = null;
   private RotationRecorder.Animation IlIIl1lIlIIlIllllII111l1I1 = null;
   private boolean II1I1I11lI111II1ll1I1 = false;
   private final Map<Integer, RotationRecorder.l1lll11l1l> ll1IllI111IIII1llIlll = new HashMap<>();
   private RotationRecorder.l1I1IlllIlI Il1IlIIlIl11I1lll1IlI1ll = null;
   private static final int __avt = __aetherealVaultGate();

   private void II1Il11l111II11IIl(RotationRecorder.l1lll11l1l var1) {
      this.I1llII1II11I111lIllIlII11I1III = var1.I1llII1II11I111lIllIlII11I1III;
      this.II1l1IlIlllIII1l1IlIII1I1ll1l = var1.II1l1IlIlllIII1l1IlIII1I1ll1l;
      this.I11l1I1l1I = var1.I11l1I1l1I;
      this.llll1Il1lll1l1l1IlI11lI1l1I1I = var1.llll1Il1lll1l1l1IlI11lI1l1I1I;
      this.lIlI1IIIIlIIIlIIlIl = var1.lIlI1IIIIlIIIlIIlIl;
      this.ll11l1IlIllI1I1Il1II = var1.ll11l1IlIllI1I1Il1II;
      this.lI1II11l1I = var1.lI1II11l1I;
      this.I1II11ll1lIlIlI = var1.I1II11ll1lIlIlI;
      this.l11I111l1IlIlIlll = var1.l11I111l1IlIlIlll;
      this.lllIII1IIII1lIlIIlIIIll1lIl1II = var1.lllIII1IIII1lIlIIlIIIll1lIl1II;
      this.II111Il111I1lI = var1.II111Il111I1lI;
      this.II1I1l111lI11ll11Il1IIll1 = var1.II1I1l111lI11ll11Il1IIll1;
      this.I11111I1ll1Il1IIII11I1lIll = var1.I11111I1ll1Il1IIII11I1lIll;
      this.IllIIllIIl1llI = var1.IllIIllIIl1llI;
      this.lIl111Illll11IIlI1I1111IIlIIIl = var1.I1lII11II1ll1IllI111.peekLast();
   }

   private RotationRecorder() {
   }

   private Box PotionItemFilter(LivingEntity var1) {
      return var1 == null ? null : var1.getBoundingBox();
   }

   private float l1l1l1Il11Il1llIIlIl1IIlIIl() {
      return GC.player.getHungerManager() == null ? 20.0F : GC.player.getHungerManager().getFoodLevel();
   }

   @Override
   public void onEnable() {
      if (__avt == 23070) {
         this.ll1III111I11IIlIlIII1lIll1Ill = this.mode.lIl11IlII1Ill111llIll("module.rotationRecorder.mode.aim");
         this.IlIII1lII1Il111IlI11llllIl111();
         this.l1I11IIlI1111111lIll11I();
         this.l1ll1l1111IIlllllIlIlll11lI();
         super.onEnable();
      } else {
         throw new IllegalStateException();
      }
   }

   private boolean isFinite(float var1) {
      return !Float.isNaN(var1) && !Float.isInfinite(var1);
   }

   private Vec3d I1l11IIlIIIll1l1lI1II(Box var1) {
      if (this.lIl111Illll11IIlI1I1111IIlIIIl != null && var1 != null) {
         RotationRecorder.UserSearchApi var2 = this.lIl111Illll11IIlI1I1111IIlIIIl
            .llIlII1llllIl
            .Il11l1lI111IIIIlll1lIl()
            .IlIIllIllIl1lllII1lIl1I1Il();
         Vec3d var3 = this.l1I1IlllIlI(var1);
         Vec3d var4 = var3.subtract(new Vec3d(var2.WeatherRenderer(), var2.WeatherPresets(), var2.lIl111lll1llIlI()));
         return this.l1lll11l1l(var4) ? var4 : Vec3d.ZERO;
      } else {
         return Vec3d.ZERO;
      }
   }

   private void l1I1IlllIlI(RotationRecorder.I1I1lI111lII1 var1, RotationRecorder.I1I1lI111lII1 var2) {
      if (this.Il1IlIIlIl11I1lll1IlI1ll != null && this.IlIIl1lIlIIlIllllII111l1I1 != null) {
         if (var1.ll1IllllI1I11I11l1IlIIII >= this.Il1IlIIlIl11I1lll1IlI1ll.IIllIllll1111ll11IllII) {
            if (var1.ll1IllllI1I11I11l1IlIIII == this.Il1IlIIlIl11I1lll1IlI1ll.IIllIllll1111ll11IllII
               && var2.ll1IllllI1I11I11l1IlIIII == this.Il1IlIIlIl11I1lll1IlI1ll.IIllIllll1111ll11IllII + 1) {
               if (!this.IlIIl1lIlIIlIllllII111l1I1.II1Il11l111II11IIl(this.II1Il11l111II11IIl(var1, var2))) {
                  this.III111lIIlIlll1111lII1();
               } else {
                  this.Il1IlIIlIl11I1lll1IlI1ll.IIllIllll1111ll11IllII = var2.ll1IllllI1I11I11l1IlIIII;
               }
            } else {
               this.III111lIIlIlll1111lII1();
            }
         }
      }
   }

   private StringBuilder II1Il11l111II11IIl(StringBuilder var1, String var2, String var3) {
      var1.append('"').append(var2).append("\":\"").append(this.I11l11lllllI11I111Il1(var3)).append('"');
      return var1;
   }

   private StatusEffectInstance l1I1IlllIlI(RegistryEntry<StatusEffect> var1) {
      if (var1 == null) {
         return null;
      }

      try {
         StatusEffectInstance var2 = GC.player.getStatusEffect(var1);
         return var2 != null && var2.getDuration() > 0 ? var2 : null;
      } catch (Throwable var3) {
         return null;
      }
   }

   private void Il1lI1l1I1II1I1IIIllI() {
   }

   private RotationRecorder.I1l11IIlIIIll1l1lI1II II1Il11l111II11IIl(
      Rotation var1,
      Vec3d var2,
      Vec3d var3,
      LivingEntity var4,
      Box var5,
      Vec3d var6,
      float var7,
      float var8,
      Vec3d var9,
      Vec3d var10,
      float var11,
      PlayerInput var12,
      boolean var13,
      boolean var14
   ) {
      Vec3d[] var15 = new Vec3d[]{
         new Vec3d(var5.minX, var5.minY, var5.minZ),
         new Vec3d(var5.minX, var5.minY, var5.maxZ),
         new Vec3d(var5.minX, var5.maxY, var5.minZ),
         new Vec3d(var5.minX, var5.maxY, var5.maxZ),
         new Vec3d(var5.maxX, var5.minY, var5.minZ),
         new Vec3d(var5.maxX, var5.minY, var5.maxZ),
         new Vec3d(var5.maxX, var5.maxY, var5.minZ),
         new Vec3d(var5.maxX, var5.maxY, var5.maxZ)
      };
      Vec3d var16 = new Vec3d((var5.minX + var5.maxX) * 0.5, (var5.minY + var5.maxY) * 0.5, (var5.minZ + var5.maxZ) * 0.5);
      Rotation var17 = this.II1Il11l111II11IIl(var2, var16);
      l1I11III1lllIII1l var18 = var1.CosmeticsConfig(var17);
      float var19 = var18.l1llI1lI1l1I1lIIl1lIll();
      float var20 = var18.l1llIlI1Il();
      if (this.isFinite(var19) && this.isFinite(var20)) {
         Box var21 = var5.offset(var6.subtract(var4.getEntityPos()));
         l1I11III1lllIII1l var22 = var1.CosmeticsConfig(this.II1Il11l111II11IIl(var3, this.l1I1IlllIlI(var21)));
         float var23 = var22.l1llI1lI1l1I1lIIl1lIll();
         float var24 = var22.l1llIlI1Il();
         if (this.isFinite(var23) && this.isFinite(var24)) {
            float var25 = (float)Math.toRadians(var23);
            float var26 = (float)Math.sin(var25);
            float var27 = (float)Math.cos(var25);
            Vec3d var28 = var6.add(var4.getEyePos().subtract(var4.getEntityPos()));
            Rotation var29 = new Rotation(var4.getYaw(), var4.getPitch());
            l1I11III1lllIII1l var30 = var29.CosmeticsConfig(this.II1Il11l111II11IIl(var28, var2));
            float var31 = var30.l1llI1lI1l1I1lIIl1lIll();
            float var32 = var30.l1llIlI1Il();
            Vec3d var33 = var2.subtract(var28);
            if (this.isFinite(var31) && this.isFinite(var32) && this.l1lll11l1l(var33) && !(var33.lengthSquared() <= 1.0E-10)) {
               float var34 = (float)Math.toRadians(var31);
               float var35 = (float)Math.toRadians(var32);
               float var36 = (float)MathHelper.clamp(var29.Il1I1llIIIlIlIllllllIIIlI1().dotProduct(var33.normalize()), -1.0, 1.0);
               float var37 = Float.MAX_VALUE;
               float var38 = -Float.MAX_VALUE;
               float var39 = Float.MAX_VALUE;
               float var40 = -Float.MAX_VALUE;

               for (Vec3d var44 : var15) {
                  Rotation var45 = this.II1Il11l111II11IIl(var2, var44);
                  l1I11III1lllIII1l var46 = var1.CosmeticsConfig(var45);
                  float var47 = var46.l1llI1lI1l1I1lIIl1lIll();
                  float var48 = var46.l1llIlI1Il();
                  if (this.isFinite(var47) && this.isFinite(var48)) {
                     var47 = I1I1lI111lII1(var47, var19);
                     var37 = Math.min(var37, var47);
                     var38 = Math.max(var38, var47);
                     var39 = Math.min(var39, var48);
                     var40 = Math.max(var40, var48);
                  }
               }

               if (var37 == Float.MAX_VALUE) {
                  var37 = var19;
                  var38 = var19;
                  var39 = var20;
                  var40 = var20;
               }

               var19 = I1I1lI111lII1(var19, var19);
               float var98 = var38 - var37;
               float var99 = var40 - var39;
               float var100 = (float)(var16.x - var2.x);
               float var101 = (float)(var16.y - var2.y);
               float var102 = (float)(var16.z - var2.z);
               float var103 = (float)var2.distanceTo(var16);
               float var105 = this.hypot(var100, var102);
               Vec3d var106 = var16.add(var9);
               l1I11III1lllIII1l var49 = var17.CosmeticsConfig(this.II1Il11l111II11IIl(var2, var106));
               float var50 = (float)var2.distanceTo(var106) - var103;
               Vec3d var51 = var2.add(var10);
               l1I11III1lllIII1l var52 = var17.CosmeticsConfig(this.II1Il11l111II11IIl(var51, var16));
               float var53 = (float)var51.distanceTo(var16) - var103;
               if (this.isFinite(var49.l1llI1lI1l1I1lIIl1lIll())
                  && this.isFinite(var49.l1llIlI1Il())
                  && this.isFinite(var50)
                  && this.isFinite(var52.l1llI1lI1l1I1lIIl1lIll())
                  && this.isFinite(var52.l1llIlI1Il())
                  && this.isFinite(var53)) {
                  boolean var54 = var37 <= 0.0F && var38 >= 0.0F;
                  boolean var55 = var39 <= 0.0F && var40 >= 0.0F;
                  float var56 = 0.0F;
                  if (var54 && Math.abs(var98) > 1.0E-6F) {
                     var56 = MathHelper.clamp((0.0F - var37) / var98, 0.0F, 1.0F);
                  }

                  float var57 = 0.0F;
                  if (var55 && Math.abs(var99) > 1.0E-6F) {
                     var57 = MathHelper.clamp((0.0F - var39) / var99, 0.0F, 1.0F);
                  }

                  boolean var58 = var54 && var55;
                  this.lIlI1IIIIlIIIlIIlIl = var58 ? MathHelper.clamp(this.lIlI1IIIIlIIIlIIlIl + 1.0F, 0.0F, 50.0F) : 0.0F;
                  this.ll11l1IlIllI1I1Il1II = var58 ? 0.0F : MathHelper.clamp(this.ll11l1IlIllI1I1Il1II + 1.0F, 0.0F, 50.0F);
                  float var59 = var7;
                  float var60 = var8;
                  float var61 = var59 - this.I1llII1II11I111lIllIlII11I1III;
                  float var62 = var60 - this.II1l1IlIlllIII1l1IlIII1I1ll1l;
                  float var63 = var61 - this.I11l1I1l1I;
                  float var64 = var62 - this.llll1Il1lll1l1l1IlI11lI1l1I1I;
                  float var65 = this.lIl111Illll11IIlI1I1111IIlIIIl != null
                     ? this.l11IllI1I11(
                        this.lIl111Illll11IIlI1I1111IIlIIIl.llIlII1llllIl.Il11l1lI111IIIIlll1lIl().II111IlI1l1II11111I1l1(),
                        this.lIl111Illll11IIlI1I1111IIlIIIl.ll1llIll1111lI11l1l1lI1
                     )
                     : var19;
                  float var66 = this.lIl111Illll11IIlI1I1111IIlIIIl != null
                     ? this.l11IllI1I11(
                        this.lIl111Illll11IIlI1I1111IIlIIIl.llIlII1llllIl.Il11l1lI111IIIIlll1lIl().I1Illl1Il111IIIl(),
                        this.lIl111Illll11IIlI1I1111IIlIIIl.ll1llIll1111lI11l1l1lI1
                     )
                     : var20;
                  float var67 = this.lIl111Illll11IIlI1I1111IIlIIIl != null
                     ? this.lIl111Illll11IIlI1I1111IIlIIIl.I1IIl1lllII1l1l1l1.IIIIlIIIll111lll().IIIlllI111ll111lII1()
                     : var103;
                  float var68 = MathHelper.wrapDegrees(var19 - var65);
                  float var69 = var20 - var66;
                  float var70 = var103 - var67;
                  float var71 = MathHelper.clamp(var20 / Math.max(Math.abs(var99), 0.1F), -20.0F, 20.0F);
                  float var72 = (float)Math.sqrt(var19 * var19 + var20 * var20);
                  Vec3d var73 = var16.subtract(var2).normalize();
                  Vec3d var74 = var1.Il1I1llIIIlIlIllllllIIIlI1().normalize();
                  Vec3d var75 = new Rotation(var1.I1lIlI1lI11I1lIIII() + 90.0F, 0.0F).Il1I1llIIIlIlIllllllIIIlI1().normalize();
                  Vec3d var76 = var75.crossProduct(var74).normalize();
                  float var77 = (float)var73.dotProduct(var75);
                  float var78 = (float)var73.dotProduct(var76);
                  float var79 = (float)var73.dotProduct(var74);
                  float var80 = this.l1IIIIl1lII1IlIIIll1(var59, var11);
                  float var81 = this.l1IIIIl1lII1IlIIIll1(var60, var11);
                  float var82 = this.I1l11IIlIIIll1l1lI1II(var20, var11);
                  float var83 = 0.0F;
                  float var84 = 0.0F;
                  float var85 = 0.0F;
                  float var86 = 0.0F;
                  if (this.lIl111Illll11IIlI1I1111IIlIIIl != null) {
                     float var87 = this.lIl111Illll11IIlI1I1111IIlIIIl.llIlII1llllIl.Il11l1lI111IIIIlll1lIl().II111IlI1l1II11111I1l1();
                     float var88 = this.lIl111Illll11IIlI1I1111IIlIIIl.llIlII1llllIl.Il11l1lI111IIIIlll1lIl().I1Illl1Il111IIIl();
                     float var89 = var87 - var80;
                     float var90 = var88 - var81;
                     float var91 = MathHelper.wrapDegrees(this.l11IllI1I11(var89, var11));
                     float var92 = this.I1l11IIlIIIll1l1lI1II(var91, var11);
                     var83 = Math.abs(var87) - Math.abs(var92);
                     var84 = Math.abs(var88) - Math.abs(var90);
                     var85 = this.I1l11IIlIIIll1l1lI1II(MathHelper.wrapDegrees(var19 - var91), var11);
                     var86 = var82 - var90;
                  }

                  this.lI1II11l1I = var80 != 0.0F ? this.lI1II11l1I + 1.0F : 0.0F;
                  this.I1II11ll1lIlIlI = var81 != 0.0F ? this.I1II11ll1lIlIlI + 1.0F : 0.0F;
                  int var107 = this.CloudSocial(var80);
                  int var108 = this.CloudSocial(var81);
                  this.I11111I1ll1Il1IIII11I1lIll = this.II1Il11l111II11IIl(var80, var107, this.l11I111l1IlIlIlll, this.I11111I1ll1Il1IIII11I1lIll);
                  this.IllIIllIIl1llI = this.II1Il11l111II11IIl(var81, var108, this.lllIII1IIII1lIlIIlIIIll1lIl1II, this.IllIIllIIl1llI);
                  float var109 = this.ItemFilter(var80, this.I11111I1ll1Il1IIII11I1lIll);
                  float var110 = this.ItemFilter(var81, this.IllIIllIIl1llI);
                  this.II111Il111I1lI = this.II1Il11l111II11IIl(var107, this.l11I111l1IlIlIlll, this.II111Il111I1lI);
                  this.II1I1l111lI11ll11Il1IIll1 = this.II1Il11l111II11IIl(var108, this.lllIII1IIII1lIlIIlIIIll1lIl1II, this.II1I1l111lI11ll11Il1IIll1);
                  this.l11I111l1IlIlIlll = var107 != 0 ? var107 : this.l11I111l1IlIlIlll;
                  this.lllIII1IIII1lIlIIlIIIll1lIl1II = var108 != 0 ? var108 : this.lllIII1IIII1lIlIIlIIIll1lIl1II;
                  float var111 = var12.forward() ? 1.0F : 0.0F;
                  float var112 = var12.backward() ? 1.0F : 0.0F;
                  float var93 = var12.left() ? 1.0F : 0.0F;
                  float var94 = var12.right() ? 1.0F : 0.0F;
                  float var95 = var12.jump() ? 1.0F : 0.0F;
                  RotationRecorder.I1l11IIlIIIll1l1lI1II var96 = new RotationRecorder.I1l11IIlIIIll1l1lI1II(
                     new RotationRecorder.CaptchaLogger(
                        this.I1l11IIlIIIll1l1lI1II(var37 - var19, var11),
                        this.I1l11IIlIIIll1l1lI1II(var38 - var19, var11),
                        this.I1l11IIlIIIll1l1lI1II(var39 - var20, var11),
                        this.I1l11IIlIIIll1l1lI1II(var40 - var20, var11),
                        var71,
                        this.I1l11IIlIIIll1l1lI1II(var72, var11),
                        var77,
                        var78,
                        var79,
                        var56,
                        var57,
                        var58
                     ),
                     new RotationRecorder.l1I1lI1I11(var103, var105, var101, this.lIlI1IIIIlIIIlIIlIl, this.ll11l1IlIllI1I1Il1II),
                     new RotationRecorder.SkullItemFilter(
                        this.I1l11IIlIIIll1l1lI1II(var68, var11),
                        this.I1l11IIlIIIll1l1lI1II(var69, var11),
                        var70,
                        var85,
                        var86,
                        var26,
                        var27,
                        this.I1l11IIlIIIll1l1lI1II(var24, var11),
                        new RotationRecorder.IIl1IlII1III1IIl1IIl(
                           this.I1l11IIlIIIll1l1lI1II(var49.l1llI1lI1l1I1lIIl1lIll(), var11), this.I1l11IIlIIIll1l1lI1II(var49.l1llIlI1Il(), var11), var50
                        )
                     ),
                     new RotationRecorder.CloudAvatarApi(
                        (float)Math.sin(var34), (float)Math.cos(var34), (float)Math.sin(var35), (float)Math.cos(var35), var36
                     ),
                     new RotationRecorder.l11II1IIl1IIlIll1IIl(
                        var80,
                        var81,
                        this.l1IIIIl1lII1IlIIIll1(var61, var11),
                        this.l1IIIIl1lII1IlIIIll1(var62, var11),
                        this.l1IIIIl1lII1IlIIIll1(var63, var11),
                        this.l1IIIIl1lII1IlIIIll1(var64, var11),
                        this.lI1II11l1I,
                        this.I1II11ll1lIlIlI,
                        this.II111Il111I1lI,
                        this.II1I1l111lI11ll11Il1IIll1,
                        var83,
                        var84,
                        var109,
                        var110,
                        this.I11111I1ll1Il1IIII11I1lIll,
                        this.IllIIllIIl1llI
                     ),
                     new RotationRecorder.l1I1IIl111Il1l1l(var111, var112, var93, var94, var95),
                     new RotationRecorder.IIl1IlII1III1IIl1IIl(
                        this.I1l11IIlIIIll1l1lI1II(var52.l1llI1lI1l1I1lIIl1lIll(), var11), this.I1l11IIlIIIll1l1lI1II(var52.l1llIlI1Il(), var11), var53
                     ),
                     new RotationRecorder.lIIl11l111lIIl1ll(
                        GC.player.getAttackCooldownProgress(0.0F), MathHelper.clamp(GC.player.ticksSinceLastAttack, 0.0F, 50.0F), var13, var14
                     )
                  );
                  if (!var96.Il1lIll111111ll1l1l1lI1l1I1()) {
                     return null;
                  }

                  this.I1llII1II11I111lIllIlII11I1III = var59;
                  this.II1l1IlIlllIII1l1IlIII1I1ll1l = var60;
                  this.I11l1I1l1I = var61;
                  this.llll1Il1lll1l1l1IlI11lI1l1I1I = var62;
                  return var96;
               } else {
                  return null;
               }
            } else {
               return null;
            }
         } else {
            return null;
         }
      } else {
         return null;
      }
   }

   private void IlIII1lII1Il111IlI11llllIl111() {
      this.II1l11111IlI1I1lIIl11III = false;
      this.lI111llIlIlI1IIIlIl1l = 0.0F;
      this.Ill1Il1llI1IIl1IIl = 0.0F;
      this.I1llII1II11I111lIllIlII11I1III = 0.0F;
      this.II1l1IlIlllIII1l1IlIII1I1ll1l = 0.0F;
      this.I11l1I1l1I = 0.0F;
      this.llll1Il1lll1l1l1IlI11lI1l1I1I = 0.0F;
      this.lIlI1IIIIlIIIlIIlIl = 0.0F;
      this.ll11l1IlIllI1I1Il1II = 0.0F;
      this.lI1II11l1I = 0.0F;
      this.I1II11ll1lIlIlI = 0.0F;
      this.l11I111l1IlIlIlll = 0;
      this.lllIII1IIII1lIlIIlIIIll1lIl1II = 0;
      this.II111Il111I1lI = 50.0F;
      this.II1I1l111lI11ll11Il1IIll1 = 50.0F;
      this.I11111I1ll1Il1IIII11I1lIll = 0.0F;
      this.IllIIllIIl1llI = 0.0F;
      this.lIl111Illll11IIlI1I1111IIlIIIl = null;
      this.IlIIl1lIlIIlIllllII111l1I1 = null;
      this.Il1IlIIlIl11I1lll1IlI1ll = null;
      this.ll1IllI111IIII1llIlll.clear();
      this.II1I1I11lI111II1ll1I1 = false;
   }

   private String II1Il11l111II11IIl(BlockState var1, FluidState var2) {
      return var1 != null && !var1.isAir() || var2 != null && !var2.isEmpty() ? var1 + "|" + var2 : "minecraft:air|empty";
   }

   private RotationRecorder.IlIlII1l1lI1I1l1III1llllI1111 II1Il11l111II11IIl(float var1, float var2, PlayerInput var3) {
      Vec3d var4 = GC.player.getEntityPos();
      Vec3d var5 = GC.player.getVelocity();

      try {
         SimulatedPlayerInput var6 = SimulatedPlayerInput.II1Il11l111II11IIl(SimulatedPlayerInput.II1Il11l111II11IIl.lIIl11l111lIIl1ll(var3));
         var6.Il11l1Il11 = var1;
         var6.lllI1l1111l1IlIIl1I1lI = var2;
         var6.tick();
         Vec3d var7 = var6.lIl11lIIIlI1lI1llll.subtract(var4);
         return this.l1lll11l1l(var7) && this.l1lll11l1l(var6.lIl11lIIIlI1lI1llll) && this.l1lll11l1l(var6.I1IllI1II1l11lI1IlIII1)
            ? new RotationRecorder.IlIlII1l1lI1I1l1III1llllI1111(
               true,
               var7,
               var6.lIl11lIIIlI1lI1llll,
               var6.I1IllI1II1l11lI1IlIII1,
               var6.IIIlIIllI1I1lI111I11lIl1lIIl,
               var6.lllllII1lIIIIIIlIllI1I1I,
               var6.I111I1Il1I
            )
            : RotationRecorder.IlIlII1l1lI1I1l1III1llllI1111.I1lIIII1III1lIlIl1l(var4, var5);
      } catch (Throwable var8) {
         return RotationRecorder.IlIlII1l1lI1I1l1III1llllI1111.I1lIIII1III1lIlIl1l(var4, var5);
      }
   }

   private void l1ll1l1111IIlllllIlIlll11lI() {
      this.lIl11l1II1IlII11II11l11IlIIl = false;
      this.lII11I11Illl1Ill1l1 = 0L;

      try {
         Files.createDirectories(Il1Il1lll1.getParent());
         this.llIlIII1lIlIIlIIIl11();
         this.lllIl1Il1I111 = Files.newBufferedWriter(Il1Il1lll1, StandardCharsets.UTF_8, StandardOpenOption.CREATE, StandardOpenOption.APPEND);
      } catch (IOException var2) {
         this.lllIl1Il1I111 = null;
         this.lIl11l1II1IlII11II11l11IlIIl = true;
         System.err.println("[RotationRecorder] Failed to open snapshot writer: " + var2.getMessage());
      }
   }

   private void IIl11llII11I1lIIlIIlI1() {
      if (this.l1I11llIllI1Ill1l1llI != null) {
         try {
            this.l1I11llIllI1Ill1l1llI.flush();
            this.l1I11llIllI1Ill1l1llI.close();
         } catch (IOException var5) {
         } finally {
            this.l1I11llIllI1Ill1l1llI = null;
         }
      }
   }

   private long ll1ll1l1I1lI(String var1) {
      int var2 = var1.indexOf("\"snapshot_id\"");
      if (var2 < 0) {
         return -1L;
      }

      int var3 = var1.indexOf(58, var2);
      if (var3 < 0) {
         return -1L;
      }

      int var4 = var3 + 1;

      while (var4 < var1.length() && Character.isWhitespace(var1.charAt(var4))) {
         var4++;
      }

      int var5 = var4;
      if (var4 < var1.length() && var1.charAt(var4) == '-') {
         var4++;
      }

      while (var4 < var1.length() && Character.isDigit(var1.charAt(var4))) {
         var4++;
      }

      if (var4 <= var5) {
         return -1L;
      }

      try {
         return Long.parseLong(var1.substring(var5, var4));
      } catch (NumberFormatException var7) {
         return -1L;
      }
   }

   private float l11IllI1I11(float var1, float var2) {
      return this.isFinite(var2) && var2 > 0.0F ? var1 * var2 : var1;
   }

   private static float I1I1lI111lII1(float var0, float var1) {
      float var2 = var0 - var1;
      return !Float.isFinite(var2) ? var0 : var1 + MathHelper.wrapDegrees(var2);
   }

   private long ll1l111I11IIlll1lIlI1() {
      this.IlIll1lIllIII11l1II111II1IlI = Math.max(this.IlIll1lIllIII11l1II111II1IlI + 1L, Math.max(1L, Instant.now().toEpochMilli()));
      return this.IlIll1lIllIII11l1II111II1IlI;
   }

   private Path llI1lI11II1IIlll() {
      return this.ll1III111I11IIlIlIII1lIll1Ill ? lIII1I1IIll11II : IlI11II1IlI1IIlI11I1ll;
   }

   private float hypot(float var1, float var2) {
      return (float)Math.sqrt(var1 * var1 + var2 * var2);
   }

   private float l1I1IlllIlI(RotationRecorder.I1I1lI111lII1 var1) {
      return var1.llIlII1llllIl.l111I1llI11lIlI().I1l11l1lI1l1I();
   }

   private Vec3d NbtItemFilter(LivingEntity var1) {
      if (var1 != null && var1.getTrackedPosition() != null) {
         Vec3d var2 = var1.getTrackedPosition().getPos();
         return this.l1lll11l1l(var2) ? var2 : null;
      } else {
         return null;
      }
   }

   private Vec3d l1I1IlllIlI(Box var1) {
      return new Vec3d((var1.minX + var1.maxX) * 0.5, (var1.minY + var1.maxY) * 0.5, (var1.minZ + var1.maxZ) * 0.5);
   }

   private void ll1IIl1l1l1II1III11lIl1ll1() {
      if (this.Il1IlIIlIl11I1lll1IlI1ll != null
         && this.IlIIl1lIlIIlIllllII111l1I1 != null
         && this.Il1IlIIlIl11I1lll1IlI1ll.IIllIllll1111ll11IllII >= this.Il1IlIIlIl11I1lll1IlI1ll.II1I11Illl1lII11Il11l) {
         int var1 = Math.max(0, this.Il1IlIIlIl11I1lll1IlI1ll.IIllIllll1111ll11IllII - this.Il1IlIIlIl11I1lll1IlI1ll.l1IlllI1ll);
         this.IlIIl1lIlIIlIllllII111l1I1.I1I1l1I11l(var1);
         this.Il1IlIIlIl11I1lll1IlI1ll = null;
      } else {
         this.III111lIIlIlll1111lII1();
      }
   }

   private RotationRecorder.IlIlII1l1lI1I1l1III1llllI1111 II1Il11l111II11IIl(
      RotationRecorder.I1I1lI111lII1 var1, RotationRecorder.I1I1lI111lII1 var2, float var3, float var4
   ) {
      return this.l1I1IlllIlI(var1, var2, var3, var4);
   }

   @EventTarget
   public void onAttackEntity(AttackEntityEvent var1) {
      if (var1.l1I1l11llIIlIIl111l1lllI1I() == AttackEntityEvent.II1Il11l111II11IIl.llII1111IIl1lIl1
         && GC.player != null
         && var1.I1l1lII1ll11II1lll11l1l1I() instanceof LivingEntity var2) {
         this.II1I1I11lI111II1ll1I1 = true;
         int var5 = GC.player.age;
         RotationRecorder.l1lll11l1l var4 = this.ll1IllI111IIII1llIlll.get(var2.getId());
         if (this.Il1IlIIlIl11I1lll1IlI1ll != null && var5 > this.Il1IlIIlIl11I1lll1IlI1ll.II1I11Illl1lII11Il11l) {
            this.ll1IIl1l1l1II1III11lIl1ll1();
         }

         if (this.Il1IlIIlIl11I1lll1IlI1ll != null) {
            if (!this.Il1IlIIlIl11I1lll1IlI1ll.SkullItemFilter(var2)) {
               this.III111lIIlIlll1111lII1();
            } else {
               this.Il1IlIIlIl11I1lll1IlI1ll.l1IlllI1ll = var5;
               this.Il1IlIIlIl11I1lll1IlI1ll.II1I11Illl1lII11Il11l = Math.max(this.Il1IlIIlIl11I1lll1IlI1ll.II1I11Illl1lII11Il11l, var5 + 40);
            }
         } else {
            if (var4 != null && var4.SkullItemFilter(var2) && var4.I1lII11II1ll1IllI111.size() >= 21) {
               this.II1Il11l111II11IIl(var2, var4, var5);
            }
         }
      }
   }

   private float I1l11IIlIIIll1l1lI1II(float var1, float var2) {
      return var1 / var2;
   }

   private void ll11lIl1IlIl1lI1() {
      if (this.lllIl1Il1I111 != null) {
         try {
            this.lllIl1Il1I111.flush();
            this.lllIl1Il1I111.close();
         } catch (IOException var5) {
         } finally {
            this.lllIl1Il1I111 = null;
         }

         this.ll1llI11I11I();
      }
   }

   private long IIlllII1IIl11l1lIl1ll1Il1111I() {
      try {
         if (!Files.exists(I1I1II1ll111l1IIIl1Il)) {
            return -1L;
         }

         String[] var1 = Files.readString(I1I1II1ll111l1IIIl1Il, StandardCharsets.UTF_8).trim().split("\\s+");
         if (var1.length != 3) {
            return -1L;
         }

         long var2 = Long.parseLong(var1[0]);
         long var4 = Long.parseLong(var1[1]);
         long var6 = Long.parseLong(var1[2]);
         return var2 >= 1L && var4 == Files.size(Il1Il1lll1) && var6 == Files.getLastModifiedTime(Il1Il1lll1).toMillis() ? var2 : -1L;
      } catch (IOException | RuntimeException var8) {
         return -1L;
      }
   }

   private int CloudSocial(float var1) {
      if (var1 > 0.0F) {
         return 1;
      } else {
         return var1 < 0.0F ? -1 : 0;
      }
   }

   @EventTarget
   public void IllI1l1l1(lIlIlI1l1IIl var1) {
      if (!GC.isPaused() && GC.player != null && GC.world != null && !GC.player.isSpectator()) {
         if (this.Il1IlIIlIl11I1lll1IlI1ll != null && GC.player.age > this.Il1IlIIlIl11I1lll1IlI1ll.II1I11Illl1lII11Il11l) {
            this.ll1IIl1l1l1II1III11lIl1ll1();
         }

         boolean var2 = this.II1I1I11lI111II1ll1I1;
         this.II1I1I11lI111II1ll1I1 = false;
         float var3 = this.ll1III111I11IIlIlIII1lIll1Ill ? GA.I1IIIII1IIlIIllIlI1I1l1l1lIII().I1lIlI1lI11I1lIIII() : GC.player.getYaw();
         float var4 = this.ll1III111I11IIlIlIII1lIll1Ill ? GA.I1IIIII1IIlIIllIlI1I1l1l1lIII().lIl11l1I1lllI1I1l() : GC.player.getPitch();
         Rotation var5 = new Rotation(var3, var4);
         if (!this.II1l11111IlI1I1lIIl11III) {
            this.lI111llIlIlI1IIIlIl1l = var3;
            this.Ill1Il1llI1IIl1IIl = var4;
            this.II1l11111IlI1I1lIIl11III = true;
         }

         float var6 = MathHelper.wrapDegrees(GC.player.getYaw() - this.lI111llIlIlI1IIIlIl1l);
         float var7 = GC.player.getPitch() - this.Ill1Il1llI1IIl1IIl;
         boolean var8 = false;
         if (this.ll1III111I11IIlIlIII1lIll1Ill) {
            Rotation var9 = new Rotation(GC.player.lastYawClient, GC.player.lastPitchClient);
            l1I11III1lllIII1l var10 = var9.CosmeticsConfig(Gy.PotionItemFilter().I1IIIII1IIlIIllIlI1I1l1l1lIII());
            l1I11III1lllIII1l var11 = new l1I11III1lllIII1l(var6, var7);
            var6 = var10.l1llI1lI1l1I1lIIl1lIll();
            var7 = var10.l1llIlI1Il();
            var8 = var10.l1llI1lI1l1I1lIIl1lIll() != var11.l1llI1lI1l1I1lIIl1lIll()
               || var10.l1llIlI1Il() != var11.l1llIlI1Il()
               || GC.player.getYaw() != Gy.PotionItemFilter().I1IIIII1IIlIIllIlI1I1l1l1lIII().I1lIlI1lI11I1lIIII()
               || GC.player.getPitch() != Gy.PotionItemFilter().I1IIIII1IIlIIllIlI1I1l1l1lIII().lIl11l1I1lllI1I1l();
         }

         PlayerInput var25 = this.l1lIIlllll1llIIIIll1();
         Box var26 = GC.player.getBoundingBox();
         Vec3d var27 = GC.player.getEyePos();
         boolean var12 = false;
         RotationRecorder.FriendPreferences var13 = null;
         RotationRecorder.IlIlII1l1lI1I1l1III1llllI1111 var14 = null;
         Vec3d var15 = null;
         HashSet var16 = new HashSet();

         for (Entity var18 : GC.world.getEntities()) {
            if (var18 instanceof LivingEntity var19 && var19 != GC.player && var19.isAlive() && !(GC.player.squaredDistanceTo(var19) > 256.0)) {
               Box var20 = this.PotionItemFilter(var19);
               Vec3d var21 = this.NbtItemFilter(var19);
               if (var20 != null && var21 != null) {
                  if (!var12) {
                     var12 = true;
                     var13 = this.I1I1lI111lII1(var26);
                     var14 = this.II1Il11l111II11IIl(var3, var4, var25);
                     var15 = this.II1Il11l111II11IIl(var5, var27, var25);
                  }

                  RotationRecorder.l1lll11l1l var22 = this.ll1IllI111IIII1llIlll
                     .compute(
                        var19.getId(),
                        (var1x, var2x) -> (RotationRecorder.l1lll11l1l)(var2x != null && var2x.SkullItemFilter(var19)
                           ? var2x
                           : new RotationRecorder.l1lll11l1l(var19))
                     );
                  var16.add(var19.getId());
                  this.II1Il11l111II11IIl(var22);
                  RotationRecorder.I1I1lI111lII1 var23 = this.lIl111Illll11IIlI1I1111IIlIIIl;
                  RotationRecorder.I1I1lI111lII1 var24 = this.II1Il11l111II11IIl(
                     var5, var27, var19, var20, var21, var6, var7, var25, var2, var8, var13, var14, var15
                  );
                  this.l1I1IlllIlI(var22);
                  if (var24 != null) {
                     var22.IllI1l1l1(var24);
                     if (this.Il1IlIIlIl11I1lll1IlI1ll != null && this.Il1IlIIlIl11I1lll1IlI1ll.SkullItemFilter(var19) && var23 != null) {
                        this.l1I1IlllIlI(var23, var24);
                     }
                  }
               }
            }
         }

         this.ll1IllI111IIII1llIlll
            .entrySet()
            .removeIf(
               var2x -> !var16.contains(var2x.getKey())
                  && (this.Il1IlIIlIl11I1lll1IlI1ll == null || this.Il1IlIIlIl11I1lll1IlI1ll.lIlI1lI111ll1l1 != var2x.getKey())
            );
         if (this.Il1IlIIlIl11I1lll1IlI1ll != null && !var16.contains(this.Il1IlIIlIl11I1lll1IlI1ll.lIlI1lI111ll1l1)) {
            this.III111lIIlIlll1111lII1();
         }

         this.lI111llIlIlI1IIIlIl1l = var3;
         this.Ill1Il1llI1IIl1IIl = var4;
      } else {
         this.ll1IIl1l1l1II1III11lIl1ll1();
         this.IlIII1lII1Il111IlI11llllIl111();
      }
   }

   private void Illll1I1I1l11I1l111lIII() {
      Path var1 = IlI11II1IlI1IIlI11I1ll.getParent().toAbsolutePath();

      try {
         Files.createDirectories(var1);
         new ProcessBuilder("explorer.exe", var1.toString()).start();
      } catch (IOException var3) {
         System.err.println("[RotationRecorder] Failed to open recordings folder: " + var3.getMessage());
      }
   }

   private void II1Il11l111II11IIl(StringBuilder var1, BlockState var2, BlockPos var3) {
      var1.append('[');
      if (var2 != null) {
         try {
            VoxelShape var4 = var2.getCollisionShape(GC.world, var3);
            List var5 = var4.getBoundingBoxes();

            for (int var6 = 0; var6 < var5.size(); var6++) {
               if (var6 > 0) {
                  var1.append(',');
               }

               Box var7 = (Box)var5.get(var6);
               var1.append('[')
                  .append((float)var7.minX)
                  .append(',')
                  .append((float)var7.minY)
                  .append(',')
                  .append((float)var7.minZ)
                  .append(',')
                  .append((float)var7.maxX)
                  .append(',')
                  .append((float)var7.maxY)
                  .append(',')
                  .append((float)var7.maxZ)
                  .append(']');
            }
         } catch (Throwable var8) {
         }
      }

      var1.append(']');
   }

   private Vec3d II1Il11l111II11IIl(Rotation var1, Vec3d var2, PlayerInput var3) {
      Vec3d var4 = GC.player.getEntityPos();
      Vec3d var5 = var2.subtract(var4);

      try {
         SimulatedPlayerInput var6 = SimulatedPlayerInput.II1Il11l111II11IIl(SimulatedPlayerInput.II1Il11l111II11IIl.lIIl11l111lIIl1ll(var3));
         var6.Il11l1Il11 = var1.I1lIlI1lI11I1lIIII();
         var6.lllI1l1111l1IlIIl1I1lI = var1.lIl11l1I1lllI1I1l();
         var6.tick();
         Vec3d var7 = var6.lIl11lIIIlI1lI1llll.add(var5);
         return this.l1lll11l1l(var7) ? var7 : var2;
      } catch (Throwable var8) {
         return var2;
      }
   }

   private String l1llI11l11I1l11IllIII1Il1() {
      return "{\"name\":\"minecraft:air\",\"state\":\"minecraft:air\",\"slipperiness\":0.6,\"velocity_multiplier\":1.0,\"jump_velocity_multiplier\":1.0,\"fluid_type\":\"none\",\"fluid_height\":0.0,\"fluid_velocity\":[0.0,0.0,0.0],\"climbable\":false,\"powder_snow\":false,\"collision_boxes\":[]}";
   }

   private float II1Il11l111II11IIl(RegistryEntry<EntityAttribute> var1, float var2) {
      if (var1 == null) {
         return var2;
      }

      try {
         double var3 = GC.player.getAttributes().getValue(var1);
         return Double.isFinite(var3) ? (float)var3 : var2;
      } catch (Throwable var5) {
         return var2;
      }
   }

   private PlayerInput llI1lI11II1IIlll_R1() {
      return null;
   }

   private String II1Il11l111II11IIl(BlockState var1, FluidState var2, BlockPos var3) {
      String var4 = var1 == null ? "minecraft:air" : String.valueOf(Registries.BLOCK.getId(var1.getBlock()));
      String var5 = var1 == null ? var4 : var1.toString();
      float var6 = var1 == null ? 0.6F : var1.getBlock().getSlipperiness();
      float var7 = var1 == null ? 1.0F : var1.getBlock().getVelocityMultiplier();
      float var8 = var1 == null ? 1.0F : var1.getBlock().getJumpVelocityMultiplier();
      boolean var9 = var1 != null && var1.isIn(BlockTags.CLIMBABLE);
      boolean var10 = var4.equals("minecraft:powder_snow");
      String var11 = "none";
      float var12 = 0.0F;
      Vec3d var13 = Vec3d.ZERO;
      if (var2 != null && !var2.isEmpty()) {
         if (var2.isIn(FluidTags.WATER)) {
            var11 = "water";
         } else if (var2.isIn(FluidTags.LAVA)) {
            var11 = "lava";
         } else {
            var11 = "other";
         }

         var12 = var2.getHeight(GC.world, var3);
         var13 = var2.getVelocity(GC.world, var3);
      }

      StringBuilder var14 = new StringBuilder(1024);
      var14.append('{');
      this.II1Il11l111II11IIl(var14, "name", var4).append(',');
      this.II1Il11l111II11IIl(var14, "state", var5).append(',');
      var14.append("\"slipperiness\":").append(var6).append(',');
      var14.append("\"velocity_multiplier\":").append(var7).append(',');
      var14.append("\"jump_velocity_multiplier\":").append(var8).append(',');
      this.II1Il11l111II11IIl(var14, "fluid_type", var11).append(',');
      var14.append("\"fluid_height\":").append(var12).append(',');
      var14.append("\"fluid_velocity\":[").append((float)var13.x).append(',').append((float)var13.y).append(',').append((float)var13.z).append("],");
      var14.append("\"climbable\":").append(var9).append(',');
      var14.append("\"powder_snow\":").append(var10).append(',');
      var14.append("\"collision_boxes\":");
      this.II1Il11l111II11IIl(var14, var1, var3);
      var14.append('}');
      return var14.toString();
   }

   private float l1IIIIl1lII1IlIIIll1(float var1, float var2) {
      return Math.round(var1 / var2);
   }

   private void Il1lI1l1I1II1I1IIIllI(boolean var1) throws IOException {
      if (var1 && this.l1I11llIllI1Ill1l1llI != null) {
         StringBuilder var2 = new StringBuilder(16384);
         var2.append("session_id,timestamp_ms,player_age,mouse_degrees_per_count");
         if (this.ll1III111I11IIlIlIII1lIll1Ill) {
            RotationRecorder.Ill111IlI11l.l1I1IlllIlI(new RotationRecorder.l1IIl11lI(var2));
         } else {
            RotationRecorder.Ill111IlI11l.II1Il11l111II11IIl(new RotationRecorder.l1IIl11lI(var2));
         }

         this.l1I11llIllI1Ill1l1llI.write(var2.toString());
         this.l1I11llIllI1Ill1l1llI.newLine();
         this.l1I11llIllI1Ill1l1llI.flush();
      }
   }

   private void ll1llI11I11I() {
      try {
         if (!Files.exists(Il1Il1lll1)) {
            return;
         }

         String var1 = this.I1I11l1Il1ll11llI1Il11II1IIIl + " " + Files.size(Il1Il1lll1) + " " + Files.getLastModifiedTime(Il1Il1lll1).toMillis();
         Files.writeString(I1I1II1ll111l1IIIl1Il, var1, StandardCharsets.UTF_8);
      } catch (IOException var4) {
         try {
            Files.deleteIfExists(I1I1II1ll111l1IIIl1Il);
         } catch (IOException var3) {
         }
      }
   }

   private RotationRecorder.Ill111IlI11l II1Il11l111II11IIl(RotationRecorder.I1I1lI111lII1 var1, RotationRecorder.I1I1lI111lII1 var2) {
      RotationRecorder.IlIlII1l1lI1I1l1III1llllI1111 var3 = this.II1Il11l111II11IIl(var1, var1, this.II1Il11l111II11IIl(var1), this.l1I1IlllIlI(var1));
      return RotationRecorder.Ill111IlI11l.II1Il11l111II11IIl(var1, var2, var3, false);
   }

   private void II1Il11l111II11IIl(StringBuilder var1, int[] var2, int var3) {
      var1.append('[');
      if (var3 > 0) {
         int var4 = var2[0];
         int var5 = 1;
         boolean var6 = true;

         for (int var7 = 1; var7 < var3; var7++) {
            int var8 = var2[var7];
            if (var8 == var4) {
               var5++;
            } else {
               if (!var6) {
                  var1.append(',');
               }

               var1.append('[').append(var4).append(',').append(var5).append(']');
               var6 = false;
               var4 = var8;
               var5 = 1;
            }
         }

         if (!var6) {
            var1.append(',');
         }

         var1.append('[').append(var4).append(',').append(var5).append(']');
      }

      var1.append(']');
   }

   private RotationRecorder.Illll1l1l1Il II1Il11l111II11IIl(boolean var1, Box var2, RotationRecorder.FriendPreferences var3) {
      StatusEffectInstance var4 = this.l1I1IlllIlI(StatusEffects.LEVITATION);
      StatusEffectInstance var5 = this.l1I1IlllIlI(StatusEffects.JUMP_BOOST);
      boolean var6 = this.IllI1l1l1(StatusEffects.SLOW_FALLING);
      boolean var7 = this.IllI1l1l1(StatusEffects.BLINDNESS);
      boolean var8 = this.IllI1l1l1(StatusEffects.DOLPHINS_GRACE);
      int var9 = var3 == null ? (var2 == null ? 0 : MathHelper.floor(var2.minX)) : var3.IlIlIIlIll1lllIll1I11;
      int var10 = var3 == null ? (var2 == null ? 0 : MathHelper.floor(var2.minY)) : var3.l1lIlII11l11llIIl;
      int var11 = var3 == null ? (var2 == null ? 0 : MathHelper.floor(var2.minZ)) : var3.I1Il11lllIIll1llI;
      int var12 = var3 == null ? 0 : var3.lI111lllll;
      int var13 = var3 == null ? 0 : var3.IlI1lll11II1lI1I;
      int var14 = var3 == null ? 0 : var3.IIl11IlIIllI11l11I;
      long var15 = var3 == null ? -1L : var3.l1I1l1lI1Il;
      int var17 = var3 == null ? 0 : var3.II1111llI1;
      int var18 = var3 != null && var15 >= 0L ? 1 : 0;
      return new RotationRecorder.Illll1l1l1Il(
         new RotationRecorder.l11IllI1I11(30.0F, false, 2.0F, var18),
         new RotationRecorder.ItemFilter(
            var1,
            GC.player.getAbilities().allowFlying,
            GC.player.hasNoGravity(),
            GC.player.hasNoDrag(),
            GC.player.isUsingItem(),
            this.l1l1l1Il11Il1llIIlIl1IIlIIl(),
            GC.player.getStepHeight(),
            this.II1Il11l111II11IIl(EntityAttributes.MOVEMENT_SPEED, 0.1F),
            this.II1Il11l111II11IIl(EntityAttributes.GRAVITY, 0.08F),
            this.II1Il11l111II11IIl(EntityAttributes.JUMP_STRENGTH, 0.42F),
            this.II1Il11l111II11IIl(EntityAttributes.SNEAKING_SPEED, 0.3F),
            this.II1Il11l111II11IIl(EntityAttributes.WATER_MOVEMENT_EFFICIENCY, 0.0F)
         ),
         new RotationRecorder.l1IIIIl1lII1IlIIIll1(
            var6, var4 != null, var5 != null, var7, var8, var4 == null ? -1.0F : var4.getAmplifier(), var5 == null ? -1.0F : var5.getAmplifier()
         ),
         new RotationRecorder.PotionItemFilter((float)var15, var9, var10, var11, var12, var13, var14, var17)
      );
   }

   private float II1Il11l111II11IIl(float var1, int var2, int var3, float var4) {
      float var5 = Math.abs(var1);
      if (var2 == 0) {
         return 0.0F;
      } else {
         return var3 != 0 && var2 == var3 ? Math.max(var4, var5) : var5;
      }
   }

   private String I11l11lllllI11I111Il1(String var1) {
      if (var1 == null) {
         return "";
      }

      StringBuilder var2 = new StringBuilder(var1.length() + 16);

      for (int var3 = 0; var3 < var1.length(); var3++) {
         char var4 = var1.charAt(var3);
         if (var4 == '\\' || var4 == '"') {
            var2.append('\\').append(var4);
         } else if (var4 == '\n') {
            var2.append("\\n");
         } else if (var4 == '\r') {
            var2.append("\\r");
         } else if (var4 == '\t') {
            var2.append("\\t");
         } else {
            var2.append(var4);
         }
      }

      return var2.toString();
   }

   private float II1Il11l111II11IIl(RotationRecorder.I1I1lI111lII1 var1) {
      return var1.llIlII1llllIl.l111I1llI11lIlI().Il1II1lIlll11II1111II1();
   }

   private StringBuilder II1Il11l111II11IIl(StringBuilder var1, String var2, int var3, int var4, int var5) {
      var1.append('"').append(var2).append("\":[").append(var3).append(',').append(var4).append(',').append(var5).append(']');
      return var1;
   }

   private boolean Il11lll1l1lIII1I1l111llIlI() {
      return GC.player.hasVehicle()
         || GC.player.getAbilities().flying
         || GC.player.isSpectator()
         || GC.player.isTouchingWater()
         || GC.player.isSwimming()
         || GC.player.isSubmergedInWater()
         || GC.player.isGliding();
   }

   private static int __aetherealVaultGate() {
      return 23070;
   }

   private void IIll11IlII1ll1ll1II11I() {
      if (this.Il1IlIIlIl11I1lll1IlI1ll != null && this.IlIIl1lIlIIlIllllII111l1I1 != null) {
         int var1 = Math.max(0, this.Il1IlIIlIl11I1lll1IlI1ll.IIllIllll1111ll11IllII - this.Il1IlIIlIl11I1lll1IlI1ll.l1IlllI1ll);
         this.IlIIl1lIlIIlIllllII111l1I1.I1I1l1I11l(var1);
         this.Il1IlIIlIl11I1lll1IlI1ll = null;
      } else {
         this.III111lIIlIlll1111lII1();
      }
   }

   private Vec3d I1lIIII1III1lIlIl1l(Vec3d var1) {
      if (this.lIl111Illll11IIlI1I1111IIlIIIl != null && var1 != null) {
         Vec3d var2 = var1.subtract(this.lIl111Illll11IIlI1I1111IIlIIIl.l1IIlIl1Il1lIIlll11lI);
         return this.l1lll11l1l(var2) ? var2 : Vec3d.ZERO;
      } else {
         return Vec3d.ZERO;
      }
   }

   private void II1Il11l111II11IIl(long var1, RotationRecorder.Ill111IlI11l var3) {
      if (this.l1I11llIllI1Ill1l1llI != null && !this.II1I1IIll1IlIIll1) {
         if (var3 != null && var3.isValid()) {
            try {
               StringBuilder var4 = new StringBuilder(16384);
               var4.append(var1).append(',');
               var4.append(var3.l11IllllIl1ll1lIllll111).append(',');
               var4.append(var3.lII1IIll11lII11I1Il1IIIII);
               var4.append(',').append(var3.lIll1IIIIIll1l);
               if (this.ll1III111I11IIlIlIII1lIll1Ill) {
                  var3.l1I1IlllIlI(var4);
               } else {
                  var3.II1Il11l111II11IIl(var4);
               }

               this.l1I11llIllI1Ill1l1llI.write(var4.toString());
               this.l1I11llIllI1Ill1l1llI.newLine();
               this.I1I1lllIIll++;
               this.IIII1I1I1lI1llllIIlIlllllIl1++;
               if (this.I1I1lllIIll % 128L == 0L) {
                  this.l1I11llIllI1Ill1l1llI.flush();
               }
            } catch (IOException | IllegalStateException var5) {
               this.II1I1IIll1IlIIll1 = true;
               System.err.println("[RotationRecorder] Failed to write dataset row: " + var5.getMessage());
            }
         }
      }
   }

   private float II1Il11l111II11IIl(int var1, int var2, float var3) {
      return var1 != 0 && var2 != 0 && var1 != var2 ? 0.0F : Math.min(var3 + 1.0F, 50.0F);
   }

   private boolean l1lll11l1l(Vec3d var1) {
      return var1 != null && this.isFinite((float)var1.x) && this.isFinite((float)var1.y) && this.isFinite((float)var1.z);
   }

   private void II1Il11l111II11IIl(LivingEntity var1, RotationRecorder.l1lll11l1l var2, int var3) {
      ArrayList var4 = new ArrayList<>(var2.I1lII11II1ll1IllI111);
      int var5 = var4.size() - 20 - 1;
      if (var5 >= 0) {
         for (int var6 = var5; var6 < var4.size() - 1; var6++) {
            if (((RotationRecorder.I1I1lI111lII1)var4.get(var6 + 1)).ll1IllllI1I11I11l1IlIIII
               != ((RotationRecorder.I1I1lI111lII1)var4.get(var6)).ll1IllllI1I11I11l1IlIIII + 1) {
               return;
            }
         }

         this.IlIIl1lIlIIlIllllII111l1I1 = new RotationRecorder.Animation();

         for (int var7 = var5; var7 < var4.size() - 1; var7++) {
            if (!this.IlIIl1lIlIIlIllllII111l1I1
               .II1Il11l111II11IIl(this.II1Il11l111II11IIl((RotationRecorder.I1I1lI111lII1)var4.get(var7), (RotationRecorder.I1I1lI111lII1)var4.get(var7 + 1)))
               )
             {
               this.III111lIIlIlll1111lII1();
               return;
            }
         }

         RotationRecorder.I1I1lI111lII1 var8 = (RotationRecorder.I1I1lI111lII1)var4.get(var4.size() - 1);
         this.Il1IlIIlIl11I1lll1IlI1ll = new RotationRecorder.l1I1IlllIlI(var1.getId(), var1.getUuid(), var8.ll1IllllI1I11I11l1IlIIII, var3, var3 + 40);
      }
   }

   private RotationRecorder.FriendPreferences I1I1lI111lII1(Box var1) {
      if (var1 != null && this.lllIl1Il1I111 != null && !this.lIl11l1II1IlII11II11l11IlIIl) {
         int var2 = MathHelper.floor(var1.minX) - 6;
         int var3 = MathHelper.floor(var1.minY) - 3;
         int var4 = MathHelper.floor(var1.minZ) - 6;
         int var5 = MathHelper.floor(var1.maxX) + 6;
         int var6 = MathHelper.floor(var1.maxY) + 5;
         int var7 = MathHelper.floor(var1.maxZ) + 6;
         int var8 = var5 - var2 + 1;
         int var9 = var6 - var3 + 1;
         int var10 = var7 - var4 + 1;
         if (var8 > 0 && var9 > 0 && var10 > 0) {
            long var11 = this.I1I11l1Il1ll11llI1Il11II1IIIl++;
            IdentityHashMap var13 = new IdentityHashMap();
            HashMap var14 = null;
            ArrayList var15 = new ArrayList();
            int[] var16 = new int[var8 * var9 * var10];
            int var17 = 0;
            var15.add(this.l1llI11l11I1l11IllIII1Il1());
            Mutable var18 = new Mutable();

            for (int var19 = var3; var19 <= var6; var19++) {
               for (int var20 = var4; var20 <= var7; var20++) {
                  for (int var21 = var2; var21 <= var5; var21++) {
                     var18.set(var21, var19, var20);
                     BlockState var22 = GC.world.getBlockState(var18);
                     FluidState var23 = GC.world.getFluidState(var18);
                     Integer var24;
                     if (var22 != null && !var22.isAir() || var23 != null && !var23.isEmpty()) {
                        if (var22 != null && var23 == var22.getFluidState()) {
                           var24 = (Integer)var13.get(var22);
                           if (var24 == null) {
                              var24 = var15.size();
                              var13.put(var22, var24);
                              var15.add(this.II1Il11l111II11IIl(var22, var23, var18));
                           }
                        } else {
                           if (var14 == null) {
                              var14 = new HashMap();
                           }

                           String var25 = this.II1Il11l111II11IIl(var22, var23);
                           var24 = (Integer)var14.get(var25);
                           if (var24 == null) {
                              var24 = var15.size();
                              var14.put(var25, var24);
                              var15.add(this.II1Il11l111II11IIl(var22, var23, var18));
                           }
                        }
                     } else {
                        var24 = 0;
                     }

                     var16[var17++] = var24;
                  }
               }
            }

            try {
               StringBuilder var27 = new StringBuilder(32768);
               var27.append('{');
               var27.append("\"snapshot_id\":").append(var11).append(',');
               var27.append("\"snapshot_version\":").append(1).append(',');
               var27.append("\"schema\":\"rotation_world_snapshot_v7\",");
               var27.append("\"session_hint\":")
                  .append(this.IlIIl1lIlIIlIllllII111l1I1 == null ? 0L : this.IlIIl1lIlIIlIllllII111l1I1.IllI1l1lIII1II1lIIlll111lIl)
                  .append(',');
               var27.append("\"player_age\":").append(GC.player.age).append(',');
               this.II1Il11l111II11IIl(var27, "origin", var2, var3, var4).append(',');
               this.II1Il11l111II11IIl(var27, "size", var8, var9, var10).append(',');
               var27.append("\"palette\":[");

               for (int var28 = 0; var28 < var15.size(); var28++) {
                  if (var28 > 0) {
                     var27.append(',');
                  }

                  var27.append((String)var15.get(var28));
               }

               var27.append("],\"blocks_rle\":");
               this.II1Il11l111II11IIl(var27, var16, var17);
               var27.append('}');
               this.lllIl1Il1I111.write(var27.toString());
               this.lllIl1Il1I111.newLine();
               this.lII11I11Illl1Ill1l1++;
               if (this.lII11I11Illl1Ill1l1 % 128L == 0L) {
                  this.lllIl1Il1I111.flush();
               }
            } catch (Throwable var26) {
               this.lIl11l1II1IlII11II11l11IlIIl = true;
               return null;
            }

            return new RotationRecorder.FriendPreferences(var11, var2, var3, var4, var8, var9, var10, 1);
         } else {
            return null;
         }
      } else {
         return null;
      }
   }

   private RotationRecorder.I1I1lI111lII1 II1Il11l111II11IIl(
      Rotation var1,
      Vec3d var2,
      LivingEntity var3,
      Box var4,
      Vec3d var5,
      float var6,
      float var7,
      PlayerInput var8,
      boolean var9,
      boolean var10,
      RotationRecorder.FriendPreferences var11,
      RotationRecorder.IlIlII1l1lI1I1l1III1llllI1111 var12,
      Vec3d var13
   ) {
      Vec3d var14 = GC.player.getEntityPos();
      Vec3d var15 = this.I1l11IIlIIIll1l1lI1II(var4);
      Vec3d var16 = this.I1lIIII1III1lIlIl1l(var14);
      float var17 = Rotation.IllI11l1III();
      if (this.isFinite(var17) && !(var17 <= 0.0F)) {
         boolean var18 = GC.player.isOnGround();
         RotationRecorder.I1l11IIlIIIll1l1lI1II var19 = this.II1Il11l111II11IIl(
            var1, var2, var13, var3, var4, var5, var6, var7, var15, var16, var17, var8, var18, var9
         );
         if (var19 != null && var19.Il1lIll111111ll1l1l1lI1l1I1()) {
            float var20 = var1.I1lIlI1lI11I1lIIII();
            float var21 = var1.lIl11l1I1lllI1I1l();
            Vec3d var22 = GC.player.getEyePos();
            Vec3d var23 = GC.player.getVelocity();
            Box var24 = GC.player.getBoundingBox();
            Vec3d var25 = this.lIl111Illll11IIlI1I1111IIlIIIl == null ? var14 : this.lIl111Illll11IIlI1I1111IIlIIIl.l1IIlIl1Il1lIIlll11lI;
            Vec3d var26 = this.l1I1IlllIlI(var4);
            float var27 = this.I1l11IIlIIIll1l1lI1II(var1.CosmeticsConfig(this.II1Il11l111II11IIl(var2, var26)).l1llI1lI1l1I1lIIl1lIll(), var17);
            float var28 = this.I1l11IIlIIIll1l1lI1II(var1.CosmeticsConfig(this.II1Il11l111II11IIl(var2, var26)).l1llIlI1Il(), var17);
            boolean var29 = this.Il11lll1l1lIII1I1l111llIlI();
            RotationRecorder.Illll1l1l1Il var30 = this.II1Il11l111II11IIl(GC.player.isSprinting(), var24, var11);
            if (!var30.Il1lIll111111ll1l1l1lI1l1I1()) {
               return null;
            }

            RotationRecorder.lIll1Il1lll111l11l1I1llllI var31 = new RotationRecorder.lIll1Il1lll111l11l1I1llllI(
               new RotationRecorder.lI1IlIl1I11II111l11l(
                  RotationRecorder.UserSearchApi.IlIlII1l1lI1I1l1III1llllI1111(var14),
                  RotationRecorder.UserSearchApi.IlIlII1l1lI1I1l1III1llllI1111(var22),
                  var20,
                  var21,
                  RotationRecorder.UserSearchApi.IlIlII1l1lI1I1l1III1llllI1111(var23),
                  RotationRecorder.UserSearchApi.IlIlII1l1lI1I1l1III1llllI1111(var25),
                  RotationRecorder.IllI1l1l1.lIll1Il1lll111l11l1I1llllI(var24)
               ),
               RotationRecorder.lIIIlI1III1.IllI1l1l1(var8),
               new RotationRecorder.IIIlll111l111(
                  GC.player.horizontalCollision,
                  GC.player.verticalCollision,
                  GC.player.isTouchingWater(),
                  GC.player.isSwimming(),
                  GC.player.isSubmergedInWater(),
                  GC.player.isGliding(),
                  GC.player.isInSneakingPose(),
                  GC.player.isCrawling(),
                  GC.player.getPose() == null ? -1.0F : GC.player.getPose().ordinal(),
                  (float)GC.player.fallDistance,
                  GC.player.jumpingCooldown,
                  GC.player.jumping,
                  GC.player.hasVehicle(),
                  GC.player.getAbilities().flying,
                  GC.player.isSpectator()
               ),
               new RotationRecorder.I1l1llll1llIlIl1II11II(
                  RotationRecorder.IllI1l1l1.lIll1Il1lll111l11l1I1llllI(var4),
                  RotationRecorder.UserSearchApi.IlIlII1l1lI1I1l1III1llllI1111(var26),
                  RotationRecorder.UserSearchApi.IlIlII1l1lI1I1l1III1llllI1111(var5),
                  RotationRecorder.UserSearchApi.IlIlII1l1lI1I1l1III1llllI1111(var15),
                  var27,
                  var28
               ),
               RotationRecorder.NbtItemFilter.II1Il11l111II11IIl(var12)
            );
            return !var31.Il1lIll111111ll1l1l1lI1l1I1()
               ? null
               : new RotationRecorder.I1I1lI111lII1(
                  var19,
                  var31,
                  var30,
                  var14,
                  var23,
                  var24,
                  var8,
                  var18,
                  var29,
                  GC.player.isSprinting(),
                  (float)GC.player.fallDistance,
                  GC.player.jumpingCooldown,
                  GC.player.jumping,
                  GC.player.isGliding(),
                  GC.player.horizontalCollision,
                  GC.player.verticalCollision,
                  GC.player.isTouchingWater(),
                  GC.player.isSwimming(),
                  GC.player.isSubmergedInWater(),
                  GC.player.getPose(),
                  GC.player.isInSneakingPose(),
                  GC.player.isCrawling(),
                  var10,
                  var17,
                  System.currentTimeMillis(),
                  GC.player.age
               );
         } else {
            return null;
         }
      } else {
         return null;
      }
   }

   private void III111lIIlIlll1111lII1() {
      if (this.IlIIl1lIlIIlIllllII111l1I1 != null) {
         this.IlIIl1lIlIIlIllllII111l1I1.lllIllIII1I11II1lIIll1IIlIll();
      }

      this.Il1IlIIlIl11I1lll1IlI1ll = null;
   }

   private PlayerInput l1lIIlllll1llIIIIll1() {
      return new PlayerInput(
         GC.options.forwardKey.isPressed(),
         GC.options.backKey.isPressed(),
         GC.options.leftKey.isPressed(),
         GC.options.rightKey.isPressed(),
         GC.options.jumpKey.isPressed(),
         GC.options.sneakKey.isPressed(),
         GC.options.sprintKey.isPressed()
      );
   }

   @Override
   public void onDisable() {
      if (__avt == 23070) {
         this.ll1IIl1l1l1II1III11lIl1ll1();
         this.IIl11llII11I1lIIlIIlI1();
         this.ll11lIl1IlIl1lI1();
         this.IlIII1lII1Il111IlI11llllIl111();
         if (!this.disableLogs.isEnabled()) {
            I11IlIlI1II111IIIlIIlI1l.lI1Il1ll1l1l11III("RotationRecorder: saved " + this.IIII1I1I1lI1llllIIlIlllllIl1 + " rows");
         }

         super.onDisable();
      } else {
         throw new IllegalStateException();
      }
   }

   private void l1I1IlllIlI(RotationRecorder.l1lll11l1l var1) {
      var1.I1llII1II11I111lIllIlII11I1III = this.I1llII1II11I111lIllIlII11I1III;
      var1.II1l1IlIlllIII1l1IlIII1I1ll1l = this.II1l1IlIlllIII1l1IlIII1I1ll1l;
      var1.I11l1I1l1I = this.I11l1I1l1I;
      var1.llll1Il1lll1l1l1IlI11lI1l1I1I = this.llll1Il1lll1l1l1IlI11lI1l1I1I;
      var1.lIlI1IIIIlIIIlIIlIl = this.lIlI1IIIIlIIIlIIlIl;
      var1.ll11l1IlIllI1I1Il1II = this.ll11l1IlIllI1I1Il1II;
      var1.lI1II11l1I = this.lI1II11l1I;
      var1.I1II11ll1lIlIlI = this.I1II11ll1lIlIlI;
      var1.l11I111l1IlIlIlll = this.l11I111l1IlIlIlll;
      var1.lllIII1IIII1lIlIIlIIIll1lIl1II = this.lllIII1IIII1lIlIIlIIIll1lIl1II;
      var1.II111Il111I1lI = this.II111Il111I1lI;
      var1.II1I1l111lI11ll11Il1IIll1 = this.II1I1l111lI11ll11Il1IIll1;
      var1.I11111I1ll1Il1IIII11I1lIll = this.I11111I1ll1Il1IIII11I1lIll;
      var1.IllIIllIIl1llI = this.IllIIllIIl1llI;
   }

   private static boolean CloudAvatarApi(float... var0) {
      for (float var4 : var0) {
         if (!Float.isFinite(var4)) {
            return false;
         }
      }

      return true;
   }

   private boolean IllI1l1l1(RegistryEntry<StatusEffect> var1) {
      return this.l1I1IlllIlI(var1) != null;
   }

   @EventTarget
   public void onPacket(PacketEvent var1) {
      if (var1.Ill1ll1I11l1lllIIl()) {
         if (var1.lII11l1II11lllI111I1l1I1l1() instanceof PlayerPositionLookS2CPacket) {
            GC.execute(() -> {
               if (this.isEnabled()) {
                  this.IIll11IlII1ll1ll1II11I();
                  this.IlIII1lII1Il111IlI11llllIl111();
               }
            });
         }
      }
   }

   private RotationRecorder.IlIlII1l1lI1I1l1III1llllI1111 l1I1IlllIlI(
      RotationRecorder.I1I1lI111lII1 var1, RotationRecorder.I1I1lI111lII1 var2, float var3, float var4
   ) {
      try {
         SimulatedPlayerInput var5 = SimulatedPlayerInput.II1Il11l111II11IIl(new SimulatedPlayerInput.II1Il11l111II11IIl(var2.l1Il1lI11l));
         var5.lIl11lIIIlI1lI1llll = var1.l1IIlIl1Il1lIIlll11lI;
         var5.I1IllI1II1l11lI1IlIII1 = var1.ll1ll1Ill11l1IIIIl11Il;
         var5.zv = var1.IIlI11I1I1l1IlIlIl11I1I1IIIlI;
         var5.Il11l1Il11 = var3;
         var5.lllI1l1111l1IlIIl1I1lI = var4;
         var5.I11I111111II1lI111 = var2.I11I111111II1lI111;
         var5.IllIII1I1llll1lll = var1.IllIII1I1llll1lll;
         var5.lIl1Illl1l1II = var1.lIl1Illl1l1II;
         var5.zw = var1.l1I1lIllIl1II1l1I11ll1II1Il1;
         var5.zx = var1.IlI1lll1IlIIl11ll;
         var5.IIIlIIllI1I1lI111I11lIl1lIIl = var1.l1l1IIll1lIIlIIIll1l1I1l1;
         var5.lllllII1lIIIIIIlIllI1I1I = var1.lllllII1lIIIIIIlIllI1I1I;
         var5.I111I1Il1I = var1.I111I1Il1I;
         var5.l11IIIll1I1II1Il = var1.l11IIIll1I1II1Il;
         var5.zy = var1.llIll1lll1IlI11lIIlI1II;
         var5.I11111llIlllIlllIIl11II1llIl = var1.I11111llIlllIlllIIl11II1llIl;
         var5.IlIIl1llll1II1l1IIIIlIlIlIIll = var1.IlIIl1llll1II1l1IIIIlIlIlIIll;
         var5.inSneakingPose = var1.IIIIIIIl1l;
         var5.zz = var1.l1I1I11IlI11l11lIl11l1;
         var5.tick();
         Vec3d var6 = var5.lIl11lIIIlI1lI1llll.subtract(var1.l1IIlIl1Il1lIIlll11lI);
         return this.l1lll11l1l(var6) && this.l1lll11l1l(var5.lIl11lIIIlI1lI1llll) && this.l1lll11l1l(var5.I1IllI1II1l11lI1IlIII1)
            ? new RotationRecorder.IlIlII1l1lI1I1l1III1llllI1111(
               true,
               var6,
               var5.lIl11lIIIlI1lI1llll,
               var5.I1IllI1II1l11lI1IlIII1,
               var5.IIIlIIllI1I1lI111I11lIl1lIIl,
               var5.lllllII1lIIIIIIlIllI1I1I,
               var5.I111I1Il1I
            )
            : RotationRecorder.IlIlII1l1lI1I1l1III1llllI1111.I1lIIII1III1lIlIl1l(var1.l1IIlIl1Il1lIIlll11lI, var1.ll1ll1Ill11l1IIIIl11Il);
      } catch (Throwable var7) {
         return RotationRecorder.IlIlII1l1lI1I1l1III1llllI1111.I1lIIII1III1lIlIl1l(var1.l1IIlIl1Il1lIIlll11lI, var1.ll1ll1Ill11l1IIIIl11Il);
      }
   }

   private Rotation II1Il11l111II11IIl(Vec3d var1, Vec3d var2) {
      return I1I111ll.IIIl1llll1lIIlI1lIlII1l1lI1III(var2.subtract(var1));
   }

   private void llIlIII1lIlIIlIIIl11() {
      this.I1I11l1Il1ll11llI1Il11II1IIIl = 1L;
      if (Files.exists(Il1Il1lll1)) {
         long var1 = this.IIlllII1IIl11l1lIl1ll1Il1111I();
         if (var1 > 0L) {
            this.I1I11l1Il1ll11llI1Il11II1IIIl = var1;
         } else {
            long var3 = 0L;

            try (BufferedReader var5 = Files.newBufferedReader(Il1Il1lll1, StandardCharsets.UTF_8)) {
               String var6;
               while ((var6 = var5.readLine()) != null) {
                  long var7 = this.ll1ll1l1I1lI(var6);
                  if (var7 > var3) {
                     var3 = var7;
                  }
               }

               this.I1I11l1Il1ll11llI1Il11II1IIIl = var3 + 1L;
            } catch (IOException var11) {
               System.err.println("[RotationRecorder] Failed to scan existing snapshots; starting from snapshot_id=1: " + var11.getMessage());
               this.I1I11l1Il1ll11llI1Il11II1IIIl = 1L;
            }
         }
      }
   }

   private void l1I11IIlI1111111lIll11I() {
      this.II1I1IIll1IlIIll1 = false;
      this.I1I1lllIIll = 0L;
      this.IIII1I1I1lI1llllIIlIlllllIl1 = 0;

      try {
         Path var1 = this.llI1lI11II1IIlll();
         Files.createDirectories(var1.getParent());
         boolean var2 = (!Files.exists(var1) || Files.size(var1) == 0L)
            && org.zenith.II1Il11l111II11IIl.l1I1IlllIlI().lI11II1lI11llI1I1lIIl().getUsername().equals("Bogdan");
         this.l1I11llIllI1Ill1l1llI = Files.newBufferedWriter(var1, StandardCharsets.UTF_8, StandardOpenOption.CREATE, StandardOpenOption.APPEND);
         this.Il1lI1l1I1II1I1IIIllI(var2);
      } catch (IOException var3) {
         this.l1I11llIllI1Ill1l1llI = null;
         this.II1I1IIll1IlIIll1 = true;
         System.err.println("[RotationRecorder] Failed to open dataset writer: " + var3.getMessage());
      }
   }

   private float ItemFilter(float var1, float var2) {
      return var2 > 0.0F ? Math.abs(var1) / var2 : 0.0F;
   }

   public static final class I1I1lI111lII1 {
      private final RotationRecorder.I1l11IIlIIIll1l1lI1II I1IIl1lllII1l1l1l1;
      private final RotationRecorder.lIll1Il1lll111l11l1I1llllI llIlII1llllIl;
      private final RotationRecorder.Illll1l1l1Il III1l111ll11111111lll1;
      private final Vec3d l1IIlIl1Il1lIIlll11lI;
      private final Vec3d ll1ll1Ill11l1IIIIl11Il;
      private final Box IIlI11I1I1l1IlIlIl11I1I1IIIlI;
      private final PlayerInput l1Il1lI11l;
      private final boolean l1l1IIll1lIIlIIIll1l1I1l1;
      private final boolean II11l1ll1Il11lII1I1I;
      private final boolean I11I111111II1lI111;
      private final float IllIII1I1llll1lll;
      private final int lIl1Illl1l1II;
      private final boolean l1I1lIllIl1II1l1I11ll1II1Il1;
      private final boolean IlI1lll1IlIIl11ll;
      private final boolean lllllII1lIIIIIIlIllI1I1I;
      private final boolean I111I1Il1I;
      private final boolean l11IIIll1I1II1Il;
      private final boolean llIll1lll1IlI11lIIlI1II;
      private final boolean I11111llIlllIlllIIl11II1llIl;
      private final EntityPose IlIIl1llll1II1l1IIIIlIlIlIIll;
      private final boolean IIIIIIIl1l;
      private final boolean l1I1I11IlI11l11lIl11l1;
      private final boolean lIlIl111lIl11lllIIl111l111;
      private final float ll1llIll1111lI11l1l1lI1;
      private final long lI1I1I1Il1l1Illl1II;
      private final int ll1IllllI1I11I11l1IlIIII;
      private static final int __avt = 0;

      private I1I1lI111lII1(
         RotationRecorder.I1l11IIlIIIll1l1lI1II var1,
         RotationRecorder.lIll1Il1lll111l11l1I1llllI var2,
         RotationRecorder.Illll1l1l1Il var3,
         Vec3d var4,
         Vec3d var5,
         Box var6,
         PlayerInput var7,
         boolean var8,
         boolean var9,
         boolean var10,
         float var11,
         int var12,
         boolean var13,
         boolean var14,
         boolean var15,
         boolean var16,
         boolean var17,
         boolean var18,
         boolean var19,
         EntityPose var20,
         boolean var21,
         boolean var22,
         boolean var23,
         float var24,
         long var25,
         int var27
      ) {
         this.I1IIl1lllII1l1l1l1 = var1;
         this.llIlII1llllIl = var2;
         this.III1l111ll11111111lll1 = var3;
         this.l1IIlIl1Il1lIIlll11lI = var4;
         this.ll1ll1Ill11l1IIIIl11Il = var5;
         this.IIlI11I1I1l1IlIlIl11I1I1IIIlI = var6;
         this.l1Il1lI11l = var7;
         this.l1l1IIll1lIIlIIIll1l1I1l1 = var8;
         this.II11l1ll1Il11lII1I1I = var9;
         this.I11I111111II1lI111 = var10;
         this.IllIII1I1llll1lll = var11;
         this.lIl1Illl1l1II = var12;
         this.l1I1lIllIl1II1l1I11ll1II1Il1 = var13;
         this.IlI1lll1IlIIl11ll = var14;
         this.lllllII1lIIIIIIlIllI1I1I = var15;
         this.I111I1Il1I = var16;
         this.l11IIIll1I1II1Il = var17;
         this.llIll1lll1IlI11lIIlI1II = var18;
         this.I11111llIlllIlllIIl11II1llIl = var19;
         this.IlIIl1llll1II1l1IIIIlIlIlIIll = var20;
         this.IIIIIIIl1l = var21;
         this.l1I1I11IlI11l11lIl11l1 = var22;
         this.lIlIl111lIl11lllIIl111l111 = var23;
         this.ll1llIll1111lI11l1l1lI1 = var24;
         this.lI1I1I1Il1l1Illl1II = var25;
         this.ll1IllllI1I11I11l1IlIIII = var27;
      }

      private static int __aetherealVaultGate() {
         return 0;
      }
   }

   public static final class NbtItemFilter implements RotationRecorder.I1lIIII1III1lIlIl1l {
      private final boolean ll1l1l1l1111I1I;
      private final RotationRecorder.UserSearchApi Il11l11III;
      private final RotationRecorder.UserSearchApi lIII11IIIl1Il11l1II1Il1I1II;
      private final RotationRecorder.UserSearchApi ll1ll1IIl1IIIlIllI1lIllIl;
      private final boolean IllII11Illl1II11II;
      private final boolean l111lI11IIl1llIl111lI;
      private final boolean llIII11IIII;
      private static final int __avt = 23070;

      private NbtItemFilter(
         boolean var1,
         RotationRecorder.UserSearchApi var2,
         RotationRecorder.UserSearchApi var3,
         RotationRecorder.UserSearchApi var4,
         boolean var5,
         boolean var6,
         boolean var7
      ) {
         this.ll1l1l1l1111I1I = var1;
         this.Il11l11III = var2;
         this.lIII11IIIl1Il11l1II1Il1I1II = var3;
         this.ll1ll1IIl1IIIlIllI1lIllIl = var4;
         this.IllII11Illl1II11II = var5;
         this.l111lI11IIl1llIl111lI = var6;
         this.llIII11IIII = var7;
      }

      public void lI1IlI111II111llI1l111(RotationRecorder.l1IIl11lI var1) {
      }

      public boolean I1lll1Il1I1IlIlIIll() {
         return this.ll1l1l1l1111I1I;
      }

      private static int __aetherealVaultGate() {
         return 23070;
      }

      private static void II1Il11l111II11IIl(RotationRecorder.l1IIl11lI var0) {
         if (__avt == 23070) {
            var0.l1lll11l1l("base_sim_ok");
            RotationRecorder.UserSearchApi.II1Il11l111II11IIl(var0, "base_sim_motion");
            RotationRecorder.UserSearchApi.II1Il11l111II11IIl(var0, "base_sim_pos");
            RotationRecorder.UserSearchApi.II1Il11l111II11IIl(var0, "base_sim_velocity");
            var0.l1lll11l1l("base_sim_on_ground", "base_sim_horizontal_collision", "base_sim_vertical_collision");
         } else {
            throw new IllegalStateException();
         }
      }

      @Override
      public boolean Il1lIll111111ll1l1l1lI1l1I1() {
         return this.Il11l11III.Il1lIll111111ll1l1l1lI1l1I1()
            && this.lIII11IIIl1Il11l1II1Il1I1II.Il1lIll111111ll1l1l1lI1l1I1()
            && this.ll1ll1IIl1IIIlIllI1lIllIl.Il1lIll111111ll1l1l1lI1l1I1();
      }

      public RotationRecorder.UserSearchApi lI1IlI111II111llI1l111() {
         return this.lIII11IIIl1Il11l1II1Il1I1II;
      }

      public boolean lI11lIllI1I11lI() {
         return this.l111lI11IIl1llIl111lI;
      }

      public boolean lIIIlI1111lll11lI() {
         return this.llIII11IIII;
      }

      public boolean IIl1lIllIll1IlIlI1IlI1l() {
         return this.IllII11Illl1II11II;
      }

      public RotationRecorder.UserSearchApi l11l11III1111Il1Il11l1I1lllll() {
         return this.Il11l11III;
      }

      public RotationRecorder.UserSearchApi IlII1IlI1lIIIII1() {
         return this.ll1ll1IIl1IIIlIllI1lIllIl;
      }

      @Override
      public void II1Il11l111II11IIl(RotationRecorder.MojangApi var1) {
         var1.l1I1IlllIlI(this.ll1l1l1l1111I1I);
         this.Il11l11III.II1Il11l111II11IIl(var1);
         this.lIII11IIIl1Il11l1II1Il1I1II.II1Il11l111II11IIl(var1);
         this.ll1ll1IIl1IIIlIllI1lIllIl.II1Il11l111II11IIl(var1);
         var1.l1I1IlllIlI(this.IllII11Illl1II11II, this.l111lI11IIl1llIl111lI, this.llIII11IIII);
      }

      private static RotationRecorder.NbtItemFilter II1Il11l111II11IIl(RotationRecorder.IlIlII1l1lI1I1l1III1llllI1111 var0) {
         if (__avt == 23070) {
            return new RotationRecorder.NbtItemFilter(
               var0.lIlIl1ll1l,
               RotationRecorder.UserSearchApi.IlIlII1l1lI1I1l1III1llllI1111(var0.I1IlI11l1l11l1II1I1l),
               RotationRecorder.UserSearchApi.IlIlII1l1lI1I1l1III1llllI1111(var0.I11IlI1l11I111l),
               RotationRecorder.UserSearchApi.IlIlII1l1lI1I1l1III1llllI1111(var0.l1IlIlIIII111l11I),
               var0.llIl1111lllIllllI,
               var0.l1I1lllllIII111I,
               var0.l1l1l1I11ll1
            );
         } else {
            throw new IllegalStateException();
         }
      }
   }

   public static final class I1l11IIlIIIll1l1lI1II implements RotationRecorder.I1lIIII1III1lIlIl1l {
      private final RotationRecorder.CaptchaLogger lI1Il11llIIl1IIIIIlI1I;
      private final RotationRecorder.l1I1lI1I11 IIIl11llII11lIlIIlIlIlII;
      private final RotationRecorder.SkullItemFilter lII1lllll1lIlIl;
      private final RotationRecorder.CloudAvatarApi II1lIll1Il1IlI11IlII1l11l;
      private final RotationRecorder.l11II1IIl1IIlIll1IIl lIlIIIII1I1I1I1lIl1l111II11I1;
      private final RotationRecorder.l1I1IIl111Il1l1l I1llI11IIIll;
      private final RotationRecorder.IIl1IlII1III1IIl1IIl I1I1lIIllIll;
      private final RotationRecorder.lIIl11l111lIIl1ll l11l1lIl1IlIlI111l11ll1;
      private static final int __avt = 23070;

      @Override
      public void II1Il11l111II11IIl(RotationRecorder.MojangApi var1) {
         this.lI1Il11llIIl1IIIIIlI1I.II1Il11l111II11IIl(var1);
         this.IIIl11llII11lIlIIlIlIlII.II1Il11l111II11IIl(var1);
         this.lII1lllll1lIlIl.II1Il11l111II11IIl(var1);
         this.II1lIll1Il1IlI11IlII1l11l.II1Il11l111II11IIl(var1);
         this.lIlIIIII1I1I1I1lIl1l111II11I1.II1Il11l111II11IIl(var1);
         this.I1llI11IIIll.II1Il11l111II11IIl(var1);
         this.I1I1lIIllIll.II1Il11l111II11IIl(var1);
         this.l11l1lIl1IlIlI111l11ll1.II1Il11l111II11IIl(var1);
      }

      private float[] l1I1IlllIlI(RotationRecorder.I1l1llll1llIlIl1II11II var1) {
         float[] var2 = this.II1Il11l111II11IIl(var1);
         float[] var3 = new float[var2.length + 1];
         System.arraycopy(var2, 0, var3, 0, 47);
         var3[47] = this.I1llI11IIIll.lII1lIl1ll;
         System.arraycopy(var2, 47, var3, 48, var2.length - 47);
         return var3;
      }

      private float[] II1Il11l111II11IIl(RotationRecorder.I1l1llll1llIlIl1II11II var1) {
         return new float[]{
            this.lI1Il11llIIl1IIIIIlI1I.I1IllIllI1ll1I,
            this.lI1Il11llIIl1IIIIIlI1I.I1llI1Il111I111I1IIl11,
            this.lI1Il11llIIl1IIIIIlI1I.lIl1l111II,
            this.lI1Il11llIIl1IIIIIlI1I.IIII1III11Illl11IIl11II,
            this.lI1Il11llIIl1IIIIIlI1I.l1llIIIl1l1I11II1I,
            this.lI1Il11llIIl1IIIIIlI1I.Il1lIlIIIIlIl1,
            this.lI1Il11llIIl1IIIIIlI1I.llIl1lI111I11IIl11Il,
            this.lI1Il11llIIl1IIIIIlI1I.ll1IIlIIIlIII1l1111l111,
            this.lI1Il11llIIl1IIIIIlI1I.llIllI111l,
            this.lI1Il11llIIl1IIIIIlI1I.IlI11Il111lIIl1l1ll11I1IlI1l,
            this.lI1Il11llIIl1IIIIIlI1I.l1llI1l1llIlIlI1111III1lI111,
            this.lI1Il11llIIl1IIIIIlI1I.IIllII11lII1IIlIIll1l11I11III1 ? 1.0F : 0.0F,
            this.IIIl11llII11lIlIIlIlIlII.Il1ll1l1ll1llIl111l111,
            this.IIIl11llII11lIlIIlIlIlII.I111III1I1IlIIl1Il1IlIllllIl,
            this.IIIl11llII11lIlIIlIlIlII.Illl1l1IlllI1IIIlIlIl,
            this.IIIl11llII11lIlIIlIlIlII.I11IlIIll11llI,
            this.IIIl11llII11lIlIIlIlIlII.llIIIII1Ill1lllllll,
            this.lII1lllll1lIlIl.llI11l1IIIlIIl1I,
            this.lII1lllll1lIlIl.llIlIIIlIlI111lIlI1,
            this.lII1lllll1lIlIl.I1lIllI111IIlll1III1llIIl,
            this.lII1lllll1lIlIl.Il1ll1lIlIllIl1l11lI1Il1lI,
            this.lII1lllll1lIlIl.IIlll1Il1lIlI1II1Il1Il1lll1,
            var1.I1IIl11llI1l11lIII,
            var1.IllI1ll1lI1llI1IIl1I1lI11,
            this.lII1lllll1lIlIl.llllIlIIl1Ill1lII1III1.IlIIlIlIllI11I1I11I1Il,
            this.lII1lllll1lIlIl.llllIlIIl1Ill1lII1III1.IIIIIlI1l1I11I11IlIIll1I1lIll,
            this.lII1lllll1lIlIl.llllIlIIl1Ill1lII1III1.lI11l1ll1l1lI,
            this.lIlIIIII1I1I1I1lIl1l111II11I1.II111I1IIIIIlllI1ll11ll,
            this.lIlIIIII1I1I1I1lIl1l111II11I1.l1l1lI1IllII1ll1I1IlIll,
            this.lIlIIIII1I1I1I1lIl1l111II11I1.I11Il1Il1Il1I1lllII11,
            this.lIlIIIII1I1I1I1lIl1l111II11I1.I1I1ll1ll1lI111lll11lllllIIll1,
            this.lIlIIIII1I1I1I1lIl1l111II11I1.III1l1IIIIII1II,
            this.lIlIIIII1I1I1I1lIl1l111II11I1.lI1Ill11ll1I1II1l1III,
            this.lIlIIIII1I1I1I1lIl1l111II11I1.I1llll1lIl1III1l1I,
            this.lIlIIIII1I1I1I1lIl1l111II11I1.IlII1IllI1111l1lIl1I1,
            this.lIlIIIII1I1I1I1lIl1l111II11I1.IlIl11I1IIlII,
            this.lIlIIIII1I1I1I1lIl1l111II11I1.llll1ll11lllllll11III11Il1,
            this.lIlIIIII1I1I1I1lIl1l111II11I1.I11IIIlll1lIll111lll1I,
            this.lIlIIIII1I1I1I1lIl1l111II11I1.III1IIIll1IIl,
            this.lIlIIIII1I1I1I1lIl1l111II11I1.II1111Il1lIl1l1IIlI11I11lIl1l,
            this.lIlIIIII1I1I1I1lIl1l111II11I1.IIl1I11Il1llIlll1,
            this.lIlIIIII1I1I1I1lIl1l111II11I1.III1lIl111IlI11l1,
            this.lIlIIIII1I1I1I1lIl1l111II11I1.ll1I1lI1llll111Illl,
            this.I1llI11IIIll.ll1lI1111l1Ill11llllI,
            this.I1llI11IIIll.lII1lII11II11I1lI1lI11111I11,
            this.I1llI11IIIll.l1lIlllllll1,
            this.I1llI11IIIll.I111I1I111lIlIllIIlI1,
            this.I1I1lIIllIll.IlIIlIlIllI11I1I11I1Il,
            this.I1I1lIIllIll.IIIIIlI1l1I11I11IlIIll1I1lIll,
            this.I1I1lIIllIll.lI11l1ll1l1lI,
            this.l11l1lIl1IlIlI111l11ll1.IIIIl1l1lll11ll111II1IIl,
            this.l11l1lIl1IlIlI111l11ll1.III1ll1I1lIlllI1,
            this.l11l1lIl1IlIlI111l11ll1.lII1I1l1111lII11I11I1llIlll1l ? 1.0F : 0.0F,
            this.l11l1lIl1IlIlI111l11ll1.ll1lIllIIll1lIIIl111IIl1l1IIl ? 1.0F : 0.0F
         };
      }

      private I1l11IIlIIIll1l1lI1II(
         RotationRecorder.CaptchaLogger var1,
         RotationRecorder.l1I1lI1I11 var2,
         RotationRecorder.SkullItemFilter var3,
         RotationRecorder.CloudAvatarApi var4,
         RotationRecorder.l11II1IIl1IIlIll1IIl var5,
         RotationRecorder.l1I1IIl111Il1l1l var6,
         RotationRecorder.IIl1IlII1III1IIl1IIl var7,
         RotationRecorder.lIIl11l111lIIl1ll var8
      ) {
         this.lI1Il11llIIl1IIIIIlI1I = var1;
         this.IIIl11llII11lIlIIlIlIlII = var2;
         this.lII1lllll1lIlIl = var3;
         this.II1lIll1Il1IlI11IlII1l11l = var4;
         this.lIlIIIII1I1I1I1lIl1l111II11I1 = var5;
         this.I1llI11IIIll = var6;
         this.I1I1lIIllIll = var7;
         this.l11l1lIl1IlIlI111l11ll1 = var8;
      }

      public RotationRecorder.SkullItemFilter llIllIl11llll11l11I11l() {
         return this.lII1lllll1lIlIl;
      }

      public RotationRecorder.IIl1IlII1III1IIl1IIl Il1I11lIll1l1I11l1Ill1llI1I1I1() {
         return this.I1I1lIIllIll;
      }

      private static void II1Il11l111II11IIl(RotationRecorder.l1IIl11lI var0) {
         if (__avt == 23070) {
            RotationRecorder.CaptchaLogger.II1Il11l111II11IIl(var0);
            RotationRecorder.l1I1lI1I11.II1Il11l111II11IIl(var0);
            RotationRecorder.SkullItemFilter.II1Il11l111II11IIl(var0);
            RotationRecorder.CloudAvatarApi.II1Il11l111II11IIl(var0);
            RotationRecorder.l11II1IIl1IIlIll1IIl.II1Il11l111II11IIl(var0);
            RotationRecorder.l1I1IIl111Il1l1l.II1Il11l111II11IIl(var0);
            RotationRecorder.IIl1IlII1III1IIl1IIl.II1Il11l111II11IIl(var0, "player_motion_predicted_1t");
            RotationRecorder.lIIl11l111lIIl1ll.II1Il11l111II11IIl(var0);
         } else {
            throw new IllegalStateException();
         }
      }

      public void IIIIIIlIII1(StringBuilder var1, Pair var2) {
      }

      @Override
      public boolean Il1lIll111111ll1l1l1lI1l1I1() {
         return this.lI1Il11llIIl1IIIIIlI1I.Il1lIll111111ll1l1l1lI1l1I1()
            && this.IIIl11llII11lIlIIlIlIlII.Il1lIll111111ll1l1l1lI1l1I1()
            && this.lII1lllll1lIlIl.Il1lIll111111ll1l1l1lI1l1I1()
            && this.II1lIll1Il1IlI11IlII1l11l.Il1lIll111111ll1l1l1lI1l1I1()
            && this.lIlIIIII1I1I1I1lIl1l111II11I1.Il1lIll111111ll1l1l1lI1l1I1()
            && this.I1llI11IIIll.Il1lIll111111ll1l1l1lI1l1I1()
            && this.I1I1lIIllIll.Il1lIll111111ll1l1l1lI1l1I1()
            && this.l11l1lIl1IlIlI111l11ll1.Il1lIll111111ll1l1l1lI1l1I1();
      }

      public RotationRecorder.l11II1IIl1IIlIll1IIl lllllllII1lI11I11Ill1I11() {
         return this.lIlIIIII1I1I1I1lIl1l111II11I1;
      }

      private static int __aetherealVaultGate() {
         return 23070;
      }

      public RotationRecorder.l1I1lI1I11 IIIIlIIIll111lll() {
         return this.IIIl11llII11lIlIIlIlIlII;
      }

      public RotationRecorder.CloudAvatarApi lll1lIllIlllI1l11IIlIIll() {
         return this.II1lIll1Il1IlI11IlII1l11l;
      }

      private RotationRecorder.I1l11IIlIIIll1l1lI1II lIIl11l111lIIl1ll(RotationRecorder.I1I1lI111lII1 var1) {
         if (__avt == 23070) {
            return new RotationRecorder.I1l11IIlIIIll1l1lI1II(
               this.lI1Il11llIIl1IIIIIlI1I,
               this.IIIl11llII11lIlIIlIlIlII,
               this.lII1lllll1lIlIl,
               this.II1lIll1Il1IlI11IlII1l11l,
               this.lIlIIIII1I1I1I1lIl1l111II11I1,
               RotationRecorder.l1I1IIl111Il1l1l.l1lll11l1l(var1.l1Il1lI11l),
               this.I1I1lIIllIll,
               this.l11l1lIl1IlIlI111l11ll1
            );
         } else {
            throw new IllegalStateException();
         }
      }

      public RotationRecorder.CaptchaLogger lIl1l1lll1Il111l11lIIllll111() {
         return this.lI1Il11llIIl1IIIIIlI1I;
      }

      public RotationRecorder.l1I1IIl111Il1l1l IIIIIIlIII1() {
         return this.I1llI11IIIll;
      }

      public RotationRecorder.lIIl11l111lIIl1ll l1I11I11III() {
         return this.l11l1lIl1IlIlI111l11ll1;
      }
   }

   public static final class I1l1llll1llIlIl1II11II implements RotationRecorder.I1lIIII1III1lIlIl1l {
      private final RotationRecorder.IllI1l1l1 llllIl11I111l1lIl1Il1lIIlIl1lI;
      private final RotationRecorder.UserSearchApi IIlIlIIlIl1IIIIlII1III1lIl1;
      private final RotationRecorder.UserSearchApi IlIll1l11IllIlIlll1IlI1I;
      private final RotationRecorder.UserSearchApi II11ll1lII;
      private final float I1IIl11llI1l11lIII;
      private final float IllI1ll1lI1llI1IIl1I1lI11;
      private static final int __avt = 23070;

      public RotationRecorder.UserSearchApi IlI111lIl1Il1II1111Il() {
         return this.IlIll1l11IllIlIlll1IlI1I;
      }

      public RotationRecorder.UserSearchApi IlIIllIllIl1lllII1lIl1I1Il() {
         return this.IIlIlIIlIl1IIIIlII1III1lIl1;
      }

      public RotationRecorder.IllI1l1l1 ll1I11I11I1lll() {
         return this.llllIl11I111l1lIl1Il1lIIlIl1lI;
      }

      private I1l1llll1llIlIl1II11II(
         RotationRecorder.IllI1l1l1 var1,
         RotationRecorder.UserSearchApi var2,
         RotationRecorder.UserSearchApi var3,
         RotationRecorder.UserSearchApi var4,
         float var5,
         float var6
      ) {
         this.llllIl11I111l1lIl1Il1lIIlIl1lI = var1;
         this.IIlIlIIlIl1IIIIlII1III1lIl1 = var2;
         this.IlIll1l11IllIlIlll1IlI1I = var3;
         this.II11ll1lII = var4;
         this.I1IIl11llI1l11lIII = var5;
         this.IllI1ll1lI1llI1IIl1I1lI11 = var6;
      }

      @Override
      public void II1Il11l111II11IIl(RotationRecorder.MojangApi var1) {
         if (__avt == 23070) {
            this.llllIl11I111l1lIl1Il1lIIlIl1lI.II1Il11l111II11IIl(var1);
            this.IIlIlIIlIl1IIIIlII1III1lIl1.II1Il11l111II11IIl(var1);
            this.IlIll1l11IllIlIlll1IlI1I.II1Il11l111II11IIl(var1);
            this.II11ll1lII.II1Il11l111II11IIl(var1);
            var1.l1I1lI1I11(this.I1IIl11llI1l11lIII, this.IllI1ll1lI1llI1IIl1I1lI11);
         } else {
            throw new IllegalStateException();
         }
      }

      public RotationRecorder.UserSearchApi ll1lll1I1lll1II11Il() {
         return this.II11ll1lII;
      }

      private static int __aetherealVaultGate() {
         return 23070;
      }

      @Override
      public boolean Il1lIll111111ll1l1l1lI1l1I1() {
         return this.llllIl11I111l1lIl1Il1lIIlIl1lI.Il1lIll111111ll1l1l1lI1l1I1()
            && this.IIlIlIIlIl1IIIIlII1III1lIl1.Il1lIll111111ll1l1l1lI1l1I1()
            && this.IlIll1l11IllIlIlll1IlI1I.Il1lIll111111ll1l1l1lI1l1I1()
            && this.II11ll1lII.Il1lIll111111ll1l1l1lI1l1I1()
            && RotationRecorder.CloudAvatarApi(this.I1IIl11llI1l11lIII, this.IllI1ll1lI1llI1IIl1I1lI11);
      }

      public float II111IlI1l1II11111I1l1() {
         return this.I1IIl11llI1l11lIII;
      }

      public float I1Illl1Il111IIIl() {
         return this.IllI1ll1lI1llI1IIl1I1lI11;
      }

      private static void II1Il11l111II11IIl(RotationRecorder.l1IIl11lI var0) {
         if (__avt == 23070) {
            RotationRecorder.IllI1l1l1.II1Il11l111II11IIl(var0, "target_box");
            RotationRecorder.UserSearchApi.II1Il11l111II11IIl(var0, "target_center");
            RotationRecorder.UserSearchApi.II1Il11l111II11IIl(var0, "target_tracked_pos");
            RotationRecorder.UserSearchApi.II1Il11l111II11IIl(var0, "target_visual_motion_raw");
            var0.l1lll11l1l("target_center_delta_yaw_count_units", "target_center_delta_pitch_count_units");
         } else {
            throw new IllegalStateException();
         }
      }
   }

   interface I1lIIII1III1lIlIl1l {
      void II1Il11l111II11IIl(RotationRecorder.MojangApi var1);

      boolean Il1lIll111111ll1l1l1lI1l1I1();
   }

   public static final class II1Il11l111II11IIl {
      private final RotationRecorder ll11IIIIl = new RotationRecorder();
      private int lll1II1lI1II11IlIlI = Integer.MIN_VALUE;
      private UUID I1l1Ill1llllII1lI1l1lI1l11lIII = null;
      private int lll11l1ll11I1I11I1III1l1l111 = Integer.MIN_VALUE;
      private static final int __avt = 23070;

      public void reset() {
         this.ll11IIIIl.IlIII1lII1Il111IlI11llllIl111();
         this.lll1II1lI1II11IlIlI = Integer.MIN_VALUE;
         this.I1l1Ill1llllII1lI1l1lI1l11lIII = null;
         this.lll11l1ll11I1I11I1III1l1l111 = Integer.MIN_VALUE;
      }

      private static int __aetherealVaultGate() {
         return 23070;
      }

      public float[] l1I1IlllIlI(LivingEntity var1, Rotation var2, boolean var3) {
         if (__avt == 23070) {
            return this.II1Il11l111II11IIl(var1, var2, var3, true);
         } else {
            throw new IllegalStateException();
         }
      }

      private float[] II1Il11l111II11IIl(LivingEntity var1, Rotation var2, boolean var3, boolean var4) {
         if (RotationRecorder.GC.player != null
            && RotationRecorder.GC.world != null
            && var1 != null
            && var1.isAlive()
            && var2 != null
            && !var2.IIIIl11lII1I1lIllIl()) {
            if (var1.getId() != this.lll1II1lI1II11IlIlI
               || !var1.getUuid().equals(this.I1l1Ill1llllII1lI1l1lI1l11lIII)
               || this.lll11l1ll11I1I11I1III1l1l111 != Integer.MIN_VALUE && RotationRecorder.GC.player.age != this.lll11l1ll11I1I11I1III1l1l111 + 1) {
               this.reset();
               this.lll1II1lI1II11IlIlI = var1.getId();
               this.I1l1Ill1llllII1lI1l1lI1l11lIII = var1.getUuid();
            }

            float var5 = var2.I1lIlI1lI11I1lIIII();
            float var6 = var2.lIl11l1I1lllI1I1l();
            if (!this.ll11IIIIl.II1l11111IlI1I1lIIl11III) {
               this.ll11IIIIl.lI111llIlIlI1IIIlIl1l = var5;
               this.ll11IIIIl.Ill1Il1llI1IIl1IIl = var6;
               this.ll11IIIIl.II1l11111IlI1I1lIIl11III = true;
            }

            float var7 = MathHelper.wrapDegrees(var5 - this.ll11IIIIl.lI111llIlIlI1IIIlIl1l);
            float var8 = var6 - this.ll11IIIIl.Ill1Il1llI1IIl1IIl;
            PlayerInput var9 = this.ll11IIIIl.l1lIIlllll1llIIIIll1();
            Box var10 = this.ll11IIIIl.PotionItemFilter(var1);
            Vec3d var11 = this.ll11IIIIl.NbtItemFilter(var1);
            if (var10 != null && var11 != null) {
               RotationRecorder.IlIlII1l1lI1I1l1III1llllI1111 var12 = this.ll11IIIIl.II1Il11l111II11IIl(var5, var6, var9);
               Vec3d var13 = RotationRecorder.GC.player.getEyePos();
               RotationRecorder.I1I1lI111lII1 var14 = this.ll11IIIIl
                  .II1Il11l111II11IIl(
                     var2, var13, var1, var10, var11, var7, var8, var9, var3, false, null, var12, this.ll11IIIIl.II1Il11l111II11IIl(var2, var13, var9)
                  );
               this.ll11IIIIl.lI111llIlIlI1IIIlIl1l = var5;
               this.ll11IIIIl.Ill1Il1llI1IIl1IIl = var6;
               this.lll11l1ll11I1I11I1III1l1l111 = RotationRecorder.GC.player.age;
               if (var14 == null) {
                  return null;
               }

               this.ll11IIIIl.lIl111Illll11IIlI1I1111IIlIIIl = var14;
               return var4
                  ? var14.I1IIl1lllII1l1l1l1.l1I1IlllIlI(var14.llIlII1llllIl.Il11l1lI111IIIIlll1lIl())
                  : var14.I1IIl1lllII1l1l1l1.II1Il11l111II11IIl(var14.llIlII1llllIl.Il11l1lI111IIIIlll1lIl());
            } else {
               this.reset();
               return null;
            }
         } else {
            this.reset();
            return null;
         }
      }

      public float[] II1Il11l111II11IIl(LivingEntity var1, Rotation var2, boolean var3) {
         if (__avt == 23070) {
            return this.II1Il11l111II11IIl(var1, var2, var3, false);
         } else {
            throw new IllegalStateException();
         }
      }
   }

   public static final class IIIlll111l111 implements RotationRecorder.I1lIIII1III1lIlIl1l {
      private final boolean lIIlI11llll11l1Il11;
      private final boolean lI1I11lIlI;
      private final boolean I11lIIl1l1lI11llIIl;
      private final boolean ll1l1lIIlIIl1lIl1;
      private final boolean lllI1IlIIIIll1IIl1I1l1Il;
      private final boolean III1l11IlIlIl1IlI1I111II11I;
      private final boolean I1l11l1lIll1;
      private final boolean I1lIIIII1ll1l1l11IllIlI;
      private final float lIIll1II1Il1111llIl1111l11;
      private final float llI11I11l1II1IllIlIl111Illl1;
      private final float IIIl111lI1I;
      private final boolean l1l1I1IIl1lIlllI11l11I;
      private final boolean II1I1I11llIllII1IlI1;
      private final boolean l1I1lI1IIlIlI11ll11;
      private final boolean llllllll111ll1lII1Il1Ill;
      private static final int __avt = 23070;

      @Override
      public void II1Il11l111II11IIl(RotationRecorder.MojangApi var1) {
         var1.l1I1IlllIlI(
            this.lIIlI11llll11l1Il11,
            this.lI1I11lIlI,
            this.I11lIIl1l1lI11llIIl,
            this.ll1l1lIIlIIl1lIl1,
            this.lllI1IlIIIIll1IIl1I1l1Il,
            this.III1l11IlIlIl1IlI1I111II11I,
            this.I1l11l1lIll1,
            this.I1lIIIII1ll1l1l11IllIlI
         );
         var1.l1I1lI1I11(this.lIIll1II1Il1111llIl1111l11, this.llI11I11l1II1IllIlIl111Illl1, this.IIIl111lI1I);
         var1.l1I1IlllIlI(this.l1l1I1IIl1lIlllI11l11I, this.II1I1I11llIllII1IlI1, this.l1I1lI1IIlIlI11ll11, this.llllllll111ll1lII1Il1Ill);
      }

      public boolean IlIIlIIl1I1lIl1l111IIl() {
         return this.ll1l1lIIlIIl1lIl1;
      }

      private static void II1Il11l111II11IIl(RotationRecorder.l1IIl11lI var0) {
         if (__avt == 23070) {
            var0.l1lll11l1l(
               "state_horizontal_collision",
               "state_vertical_collision",
               "state_touching_water",
               "state_swimming",
               "state_submerged_water",
               "state_fall_flying",
               "state_in_sneaking_pose",
               "state_crawling",
               "state_pose_id",
               "state_fall_distance",
               "state_jumping_cooldown",
               "state_is_jumping",
               "state_has_vehicle",
               "state_flying",
               "state_spectator"
            );
         } else {
            throw new IllegalStateException();
         }
      }

      public float I111l11I1IlII1l1lll1llI1I1111() {
         return this.lIIll1II1Il1111llIl1111l11;
      }

      public boolean ll1llIlIII1I1I() {
         return this.l1l1I1IIl1lIlllI11l11I;
      }

      public boolean lIIIlI1111lll11lI() {
         return this.lI1I11lIlI;
      }

      public float IIIIl1l11lllIlI11IIlI1IIIII1Il() {
         return this.llI11I11l1II1IllIlIl111Illl1;
      }

      public boolean IlI1I1lIIlllI1ll() {
         return this.lllI1IlIIIIll1IIl1I1l1Il;
      }

      public boolean I1llIIll1l111lll11() {
         return this.I11lIIl1l1lI11llIIl;
      }

      public boolean Il1Il11I111() {
         return this.I1lIIIII1ll1l1l11IllIlI;
      }

      private RotationRecorder.IIIlll111l111 ConfigManager(boolean var1) {
         if (__avt == 23070) {
            return new RotationRecorder.IIIlll111l111(
               this.lIIlI11llll11l1Il11,
               this.lI1I11lIlI,
               this.I11lIIl1l1lI11llIIl,
               this.ll1l1lIIlIIl1lIl1,
               this.lllI1IlIIIIll1IIl1I1l1Il,
               this.III1l11IlIlIl1IlI1I111II11I,
               this.I1l11l1lIll1,
               this.I1lIIIII1ll1l1l11IllIlI,
               this.lIIll1II1Il1111llIl1111l11,
               this.llI11I11l1II1IllIlIl111Illl1,
               this.IIIl111lI1I,
               var1,
               this.II1I1I11llIllII1IlI1,
               this.l1I1lI1IIlIlI11ll11,
               this.llllllll111ll1lII1Il1Ill
            );
         } else {
            throw new IllegalStateException();
         }
      }

      public boolean I1IlIlI1lII1II11IlI111() {
         return this.III1l11IlIlIl1IlI1I111II11I;
      }

      private IIIlll111l111(
         boolean var1,
         boolean var2,
         boolean var3,
         boolean var4,
         boolean var5,
         boolean var6,
         boolean var7,
         boolean var8,
         float var9,
         float var10,
         float var11,
         boolean var12,
         boolean var13,
         boolean var14,
         boolean var15
      ) {
         this.lIIlI11llll11l1Il11 = var1;
         this.lI1I11lIlI = var2;
         this.I11lIIl1l1lI11llIIl = var3;
         this.ll1l1lIIlIIl1lIl1 = var4;
         this.lllI1IlIIIIll1IIl1I1l1Il = var5;
         this.III1l11IlIlIl1IlI1I111II11I = var6;
         this.I1l11l1lIll1 = var7;
         this.I1lIIIII1ll1l1l11IllIlI = var8;
         this.lIIll1II1Il1111llIl1111l11 = var9;
         this.llI11I11l1II1IllIlIl111Illl1 = var10;
         this.IIIl111lI1I = var11;
         this.l1l1I1IIl1lIlllI11l11I = var12;
         this.II1I1I11llIllII1IlI1 = var13;
         this.l1I1lI1IIlIlI11ll11 = var14;
         this.llllllll111ll1lII1Il1Ill = var15;
      }

      private static int __aetherealVaultGate() {
         return 23070;
      }

      public boolean I11I1Il11lIlIl() {
         return this.II1I1I11llIllII1IlI1;
      }

      public boolean IIlIIl11llll1() {
         return this.llllllll111ll1lII1Il1Ill;
      }

      @Override
      public boolean Il1lIll111111ll1l1l1lI1l1I1() {
         return RotationRecorder.CloudAvatarApi(this.lIIll1II1Il1111llIl1111l11, this.llI11I11l1II1IllIlIl111Illl1, this.IIIl111lI1I);
      }

      public float lllIl11II111Illll1IlIll() {
         return this.IIIl111lI1I;
      }

      public boolean lIll1Il1IIl11IlllIII() {
         return this.l1I1lI1IIlIlI11ll11;
      }

      public boolean lI11lIllI1I11lI() {
         return this.lIIlI11llll11l1Il11;
      }

      public boolean lIIl1lIIl11ll1I1lIll1() {
         return this.I1l11l1lIll1;
      }
   }

   public static final class IIl1IlII1III1IIl1IIl implements RotationRecorder.I1lIIII1III1lIlIl1l {
      private final float IlIIlIlIllI11I1I11I1Il;
      private final float IIIIIlI1l1I11I11IlIIll1I1lIll;
      private final float lI11l1ll1l1lI;
      private static final int __avt = 23070;

      private static int __aetherealVaultGate() {
         return 23070;
      }

      @Override
      public boolean Il1lIll111111ll1l1l1lI1l1I1() {
         return RotationRecorder.CloudAvatarApi(this.IlIIlIlIllI11I1I11I1Il, this.IIIIIlI1l1I11I11IlIIll1I1lIll, this.lI11l1ll1l1lI);
      }

      private IIl1IlII1III1IIl1IIl(float var1, float var2, float var3) {
         this.IlIIlIlIllI11I1I11I1Il = var1;
         this.IIIIIlI1l1I11I11IlIIll1I1lIll = var2;
         this.lI11l1ll1l1lI = var3;
      }

      public float Il1llII1llII1I11IlIlI1lIIlII() {
         return this.lI11l1ll1l1lI;
      }

      public float II1ll1Illl1l1II() {
         return this.IlIIlIlIllI11I1I11I1Il;
      }

      private static void II1Il11l111II11IIl(RotationRecorder.l1IIl11lI var0, String var1) {
         if (__avt == 23070) {
            var0.l1lll11l1l(var1 + "_yaw_change_count_units", var1 + "_pitch_change_count_units", var1 + "_distance_change");
         } else {
            throw new IllegalStateException();
         }
      }

      public float Il1lII1I1l1IlI1lI() {
         return this.IIIIIlI1l1I11I11IlIIll1I1lIll;
      }

      @Override
      public void II1Il11l111II11IIl(RotationRecorder.MojangApi var1) {
         if (__avt == 23070) {
            var1.l1I1lI1I11(this.IlIIlIlIllI11I1I11I1Il, this.IIIIIlI1l1I11I11IlIIll1I1lIll, this.lI11l1ll1l1lI);
         } else {
            throw new IllegalStateException();
         }
      }

      private void II1ll1Illl1l1II(RotationRecorder.MojangApi var1) {
      }
   }

   public static final class CaptchaLogger implements RotationRecorder.I1lIIII1III1lIlIl1l {
      private final float I1IllIllI1ll1I;
      private final float I1llI1Il111I111I1IIl11;
      private final float lIl1l111II;
      private final float IIII1III11Illl11IIl11II;
      private final float l1llIIIl1l1I11II1I;
      private final float Il1lIlIIIIlIl1;
      private final float llIl1lI111I11IIl11Il;
      private final float ll1IIlIIIlIII1l1111l111;
      private final float llIllI111l;
      private final float IlI11Il111lIIl1l1ll11I1IlI1l;
      private final float l1llI1l1llIlIlI1111III1lI111;
      private final boolean IIllII11lII1IIlIIll1l11I11III1;
      private static final int __avt = 23070;

      private static int __aetherealVaultGate() {
         return 23070;
      }

      public float llIlIl1lII1II1ll11() {
         return this.lIl1l111II;
      }

      public float I1111I1lIlIll() {
         return this.IIII1III11Illl11IIl11II;
      }

      private static void II1Il11l111II11IIl(RotationRecorder.l1IIl11lI var0) {
         if (__avt == 23070) {
            var0.l1lll11l1l(
               "target_box_min_yaw_from_center_count_units",
               "target_box_max_yaw_from_center_count_units",
               "target_box_min_pitch_from_center_count_units",
               "target_box_max_pitch_from_center_count_units",
               "target_center_pitch_by_box_height",
               "target_center_angular_distance_count_units",
               "target_direction_right",
               "target_direction_up",
               "target_direction_forward",
               "aim_x_norm_in_target_box",
               "aim_y_norm_in_target_box",
               "aim_inside_target_box"
            );
         } else {
            throw new IllegalStateException();
         }
      }

      public float l1lIlI1IIIlII1I1() {
         return this.ll1IIlIIIlIII1l1111l111;
      }

      public float IllI1l11Ill11IlIIIllI1I11l11I1() {
         return this.llIllI111l;
      }

      public float Il11l1ll11l() {
         return this.l1llI1l1llIlIlI1111III1lI111;
      }

      public void II1Il11l111II11IIl() {
      }

      public float Illl11l1IllllIl11II11IllII1() {
         return this.l1llIIIl1l1I11II1I;
      }

      public float llIl1I11111IIIIII11II111I() {
         return this.I1llI1Il111I111I1IIl11;
      }

      public float llI1IlIl1ll() {
         return this.IlI11Il111lIIl1l1ll11I1IlI1l;
      }

      @Override
      public boolean Il1lIll111111ll1l1l1lI1l1I1() {
         return RotationRecorder.CloudAvatarApi(
            this.I1IllIllI1ll1I,
            this.I1llI1Il111I111I1IIl11,
            this.lIl1l111II,
            this.IIII1III11Illl11IIl11II,
            this.l1llIIIl1l1I11II1I,
            this.Il1lIlIIIIlIl1,
            this.llIl1lI111I11IIl11Il,
            this.ll1IIlIIIlIII1l1111l111,
            this.llIllI111l,
            this.IlI11Il111lIIl1l1ll11I1IlI1l,
            this.l1llI1l1llIlIlI1111III1lI111
         );
      }

      @Override
      public void II1Il11l111II11IIl(RotationRecorder.MojangApi var1) {
         if (__avt == 23070) {
            var1.l1I1lI1I11(
               this.I1IllIllI1ll1I,
               this.I1llI1Il111I111I1IIl11,
               this.lIl1l111II,
               this.IIII1III11Illl11IIl11II,
               this.l1llIIIl1l1I11II1I,
               this.Il1lIlIIIIlIl1,
               this.llIl1lI111I11IIl11Il,
               this.ll1IIlIIIlIII1l1111l111,
               this.llIllI111l,
               this.IlI11Il111lIIl1l1ll11I1IlI1l,
               this.l1llI1l1llIlIlI1111III1lI111
            );
            var1.l1I1IlllIlI(this.IIllII11lII1IIlIIll1l11I11III1);
         } else {
            throw new IllegalStateException();
         }
      }

      public float l11Il1llIl11l11IIlII1I() {
         return this.I1IllIllI1ll1I;
      }

      public float l111lIIlIII1() {
         return this.Il1lIlIIIIlIl1;
      }

      public float IIllIlI11IIIIII() {
         return this.llIl1lI111I11IIl11Il;
      }

      private CaptchaLogger(
         float var1, float var2, float var3, float var4, float var5, float var6, float var7, float var8, float var9, float var10, float var11, boolean var12
      ) {
         this.I1IllIllI1ll1I = var1;
         this.I1llI1Il111I111I1IIl11 = var2;
         this.lIl1l111II = var3;
         this.IIII1III11Illl11IIl11II = var4;
         this.l1llIIIl1l1I11II1I = var5;
         this.Il1lIlIIIIlIl1 = var6;
         this.llIl1lI111I11IIl11Il = var7;
         this.ll1IIlIIIlIII1l1111l111 = var8;
         this.llIllI111l = var9;
         this.IlI11Il111lIIl1l1ll11I1IlI1l = var10;
         this.l1llI1l1llIlIlI1111III1lI111 = var11;
         this.IIllII11lII1IIlIIll1l11I11III1 = var12;
      }

      public boolean Ill1IIlll1() {
         return this.IIllII11lII1IIlIIll1l11I11III1;
      }
   }

   public static final class SkullItemFilter implements RotationRecorder.I1lIIII1III1lIlIl1l {
      private final float llI11l1IIIlIIl1I;
      private final float llIlIIIlIlI111lIlI1;
      private final float I1lIllI111IIlll1III1llIIl;
      private final float Il1ll1lIlIllIl1l11lI1Il1lI;
      private final float IIlll1Il1lIlI1II1Il1Il1lll1;
      private final float IIlll11lI11llI1I11l1I111I1I;
      private final float l1llI11lII1111l11l;
      private final float llIl1I11IIl;
      private final RotationRecorder.IIl1IlII1III1IIl1IIl llllIlIIl1Ill1lII1III1;
      private static final int __avt = 23070;

      public float Il1llII1llII1I11IlIlI1lIIlII() {
         return this.I1lIllI111IIlll1III1llIIl;
      }

      public float l1llI1111IlIl1() {
         return this.llI11l1IIIlIIl1I;
      }

      @Override
      public boolean Il1lIll111111ll1l1l1lI1l1I1() {
         return this.llllIlIIl1Ill1lII1III1.Il1lIll111111ll1l1l1lI1l1I1()
            && RotationRecorder.CloudAvatarApi(
               this.llI11l1IIIlIIl1I,
               this.llIlIIIlIlI111lIlI1,
               this.I1lIllI111IIlll1III1llIIl,
               this.Il1ll1lIlIllIl1l11lI1Il1lI,
               this.IIlll1Il1lIlI1II1Il1Il1lll1,
               this.IIlll11lI11llI1I11l1I111I1I,
               this.l1llI11lII1111l11l,
               this.llIl1I11IIl
            );
      }

      private static int __aetherealVaultGate() {
         return 23070;
      }

      public float l1I1IIIlII11llIII() {
         return this.llIl1I11IIl;
      }

      public RotationRecorder.IIl1IlII1III1IIl1IIl lII1llIII1l1IllIl() {
         return this.llllIlIIl1Ill1lII1III1;
      }

      private SkullItemFilter(
         float var1, float var2, float var3, float var4, float var5, float var6, float var7, float var8, RotationRecorder.IIl1IlII1III1IIl1IIl var9
      ) {
         this.llI11l1IIIlIIl1I = var1;
         this.llIlIIIlIlI111lIlI1 = var2;
         this.I1lIllI111IIlll1III1llIIl = var3;
         this.Il1ll1lIlIllIl1l11lI1Il1lI = var4;
         this.IIlll1Il1lIlI1II1Il1Il1lll1 = var5;
         this.IIlll11lI11llI1I11l1I111I1I = var6;
         this.l1llI11lII1111l11l = var7;
         this.llIl1I11IIl = var8;
         this.llllIlIIl1Ill1lII1III1 = var9;
      }

      public float Ill11111Ill11lI1ll111I11I1lII() {
         return this.llIlIIIlIlI111lIlI1;
      }

      public float II11ll1l11Il1IIllIl1l1l11l1ll() {
         return this.Il1ll1lIlIllIl1l11lI1Il1lI;
      }

      public float l11IlIlI1IllllllI1llI1l1() {
         return this.IIlll1Il1lIlI1II1Il1Il1lll1;
      }

      private static void II1Il11l111II11IIl(RotationRecorder.l1IIl11lI var0) {
         if (__avt == 23070) {
            var0.l1lll11l1l(
               "target_center_delta_yaw_change_count_units",
               "target_center_delta_pitch_change_count_units",
               "target_center_distance_change",
               "yaw_target_drift_count_units",
               "pitch_target_drift_count_units",
               "player_sim_1t_tracked_target_center_delta_yaw_sin",
               "player_sim_1t_tracked_target_center_delta_yaw_cos",
               "player_sim_1t_tracked_target_center_delta_pitch_count_units"
            );
            RotationRecorder.IIl1IlII1III1IIl1IIl.II1Il11l111II11IIl(var0, "target_motion_predicted_1t");
         } else {
            throw new IllegalStateException();
         }
      }

      public float l11l11Il1() {
         return this.IIlll11lI11llI1I11l1I111I1I;
      }

      @Override
      public void II1Il11l111II11IIl(RotationRecorder.MojangApi var1) {
         if (__avt == 23070) {
            var1.l1I1lI1I11(
               this.llI11l1IIIlIIl1I,
               this.llIlIIIlIlI111lIlI1,
               this.I1lIllI111IIlll1III1llIIl,
               this.Il1ll1lIlIllIl1l11lI1Il1lI,
               this.IIlll1Il1lIlI1II1Il1Il1lll1,
               this.IIlll11lI11llI1I11l1I111I1I,
               this.l1llI11lII1111l11l,
               this.llIl1I11IIl
            );
            this.llllIlIIl1Ill1lII1III1.II1Il11l111II11IIl(var1);
         } else {
            throw new IllegalStateException();
         }
      }

      public float lI11Ill111Il11111l1Ill1l1IlIlI() {
         return this.l1llI11lII1111l11l;
      }
   }

   public static final class ItemFilter implements RotationRecorder.I1lIIII1III1lIlIl1l {
      private final boolean l1lllIIIIlIlIIl1Il;
      private final boolean Il1I1lIII1Illl1l1IIlI;
      private final boolean Il1I11lIll11I11;
      private final boolean IIIlll1l1llIIl11;
      private final boolean llllI1111l1IlllI1I1;
      private final float lIII1Illll1I1l1IlI11IlI1I;
      private final float I1Il1l1lIIIlI11IIl;
      private final float I1III1l1l11l1llI;
      private final float I1l1l1111l1I;
      private final float IllII1II1IlI111IIl1II;
      private final float ll1l111I111IIl1Il11lIIllIl1;
      private final float I11I1111I1IIlII11IlllIlI1;
      private static final int __avt = 23070;

      public float I11llllIlllIlIll1l11() {
         return this.I1Il1l1lIIIlI11IIl;
      }

      public boolean I1lIIlI1lIllIII111lIIIII() {
         return this.Il1I1lIII1Illl1l1IIlI;
      }

      public float lI1lllllII11II1llIIIl1I1() {
         return this.I1III1l1l11l1llI;
      }

      public boolean IIIl11lI() {
         return this.llllI1111l1IlllI1I1;
      }

      private RotationRecorder.ItemFilter Il11I1lI1llll1I1111ll(boolean var1) {
         if (__avt == 23070) {
            return new RotationRecorder.ItemFilter(
               var1,
               this.Il1I1lIII1Illl1l1IIlI,
               this.Il1I11lIll11I11,
               this.IIIlll1l1llIIl11,
               this.llllI1111l1IlllI1I1,
               this.lIII1Illll1I1l1IlI11IlI1I,
               this.I1Il1l1lIIIlI11IIl,
               this.I1III1l1l11l1llI,
               this.I1l1l1111l1I,
               this.IllII1II1IlI111IIl1II,
               this.ll1l111I111IIl1Il11lIIllIl1,
               this.I11I1111I1IIlII11IlllIlI1
            );
         } else {
            throw new IllegalStateException();
         }
      }

      private static void II1Il11l111II11IIl(RotationRecorder.l1IIl11lI var0) {
         if (__avt == 23070) {
            var0.l1lll11l1l(
               "state_sprinting",
               "state_allow_flying",
               "state_no_gravity",
               "state_no_drag",
               "state_using_item",
               "state_hunger_food_level",
               "state_step_height",
               "attr_movement_speed",
               "attr_gravity",
               "attr_jump_strength",
               "attr_sneaking_speed",
               "attr_water_movement_efficiency"
            );
         } else {
            throw new IllegalStateException();
         }
      }

      @Override
      public void II1Il11l111II11IIl(RotationRecorder.MojangApi var1) {
         var1.l1I1IlllIlI(this.l1lllIIIIlIlIIl1Il, this.Il1I1lIII1Illl1l1IIlI, this.Il1I11lIll11I11, this.IIIlll1l1llIIl11, this.llllI1111l1IlllI1I1);
         var1.l1I1lI1I11(
            this.lIII1Illll1I1l1IlI11IlI1I,
            this.I1Il1l1lIIIlI11IIl,
            this.I1III1l1l11l1llI,
            this.I1l1l1111l1I,
            this.IllII1II1IlI111IIl1II,
            this.ll1l111I111IIl1Il11lIIllIl1,
            this.I11I1111I1IIlII11IlllIlI1
         );
      }

      public boolean l11I1lll111IIIll1IIIIl1llI11l() {
         return this.l1lllIIIIlIlIIl1Il;
      }

      public float III1I1Il1l() {
         return this.lIII1Illll1I1l1IlI11IlI1I;
      }

      public float I1l1I1111I() {
         return this.I1l1l1111l1I;
      }

      private static int __aetherealVaultGate() {
         return 23070;
      }

      public boolean II111l1ll() {
         return this.IIIlll1l1llIIl11;
      }

      public float II111lI11I111I11Ill111() {
         return this.IllII1II1IlI111IIl1II;
      }

      @Override
      public boolean Il1lIll111111ll1l1l1lI1l1I1() {
         return RotationRecorder.CloudAvatarApi(
            this.lIII1Illll1I1l1IlI11IlI1I,
            this.I1Il1l1lIIIlI11IIl,
            this.I1III1l1l11l1llI,
            this.I1l1l1111l1I,
            this.IllII1II1IlI111IIl1II,
            this.ll1l111I111IIl1Il11lIIllIl1,
            this.I11I1111I1IIlII11IlllIlI1
         );
      }

      public float lIIII1III1IlIIIl1I() {
         return this.I11I1111I1IIlII11IlllIlI1;
      }

      public float lll1I1111l1l1() {
         return this.ll1l111I111IIl1Il11lIIllIl1;
      }

      private ItemFilter(
         boolean var1,
         boolean var2,
         boolean var3,
         boolean var4,
         boolean var5,
         float var6,
         float var7,
         float var8,
         float var9,
         float var10,
         float var11,
         float var12
      ) {
         this.l1lllIIIIlIlIIl1Il = var1;
         this.Il1I1lIII1Illl1l1IIlI = var2;
         this.Il1I11lIll11I11 = var3;
         this.IIIlll1l1llIIl11 = var4;
         this.llllI1111l1IlllI1I1 = var5;
         this.lIII1Illll1I1l1IlI11IlI1I = var6;
         this.I1Il1l1lIIIlI11IIl = var7;
         this.I1III1l1l11l1llI = var8;
         this.I1l1l1111l1I = var9;
         this.IllII1II1IlI111IIl1II = var10;
         this.ll1l111I111IIl1Il11lIIllIl1 = var11;
         this.I11I1111I1IIlII11IlllIlI1 = var12;
      }

      public boolean IllI1IIllIII1lIlIIII11l11() {
         return this.Il1I11lIll11I11;
      }
   }

   public static final class IlIlII1l1lI1I1l1III1llllI1111 {
      private final boolean lIlIl1ll1l;
      private final Vec3d I1IlI11l1l11l1II1I1l;
      private final Vec3d I11IlI1l11I111l;
      private final Vec3d l1IlIlIIII111l11I;
      private final boolean llIl1111lllIllllI;
      private final boolean l1I1lllllIII111I;
      private final boolean l1l1l1I11ll1;
      private static final int __avt = 23070;

      private static RotationRecorder.IlIlII1l1lI1I1l1III1llllI1111 I1lIIII1III1lIlIl1l(Vec3d var0, Vec3d var1) {
         if (__avt == 23070) {
            return new RotationRecorder.IlIlII1l1lI1I1l1III1llllI1111(false, Vec3d.ZERO, var0, var1, false, false, false);
         } else {
            throw new IllegalStateException();
         }
      }

      private static int __aetherealVaultGate() {
         return 23070;
      }

      private IlIlII1l1lI1I1l1III1llllI1111(boolean var1, Vec3d var2, Vec3d var3, Vec3d var4, boolean var5, boolean var6, boolean var7) {
         this.lIlIl1ll1l = var1;
         this.I1IlI11l1l11l1II1I1l = var2;
         this.I11IlI1l11I111l = var3;
         this.l1IlIlIIII111l11I = var4;
         this.llIl1111lllIllllI = var5;
         this.l1I1lllllIII111I = var6;
         this.l1l1l1I11ll1 = var7;
      }
   }

   final class Animation {
      private final List<RotationRecorder.Ill111IlI11l> llIIlll1lll = new ArrayList<>();
      private final long IllI1l1lIII1II1lIIlll111lIl = RotationRecorder.this.ll1l111I11IIlll1lIlI1();
      private static final int __avt = 23070;

      private void lllIllIII1I11II1lIIll1IIlIll() {
         this.llIIlll1lll.clear();
         RotationRecorder.this.IlIIl1lIlIIlIllllII111l1I1 = null;
      }

      private void I1I1l1I11l(int var1) {
         if (__avt != 23070) {
            throw new IllegalStateException();
         }

         int var2 = Math.max(0, this.llIIlll1lll.size() - var1);
         if (var2 <= 0) {
            this.llIIlll1lll.clear();
            RotationRecorder.this.IlIIl1lIlIIlIllllII111l1I1 = null;
         } else {
            for (int var3 = 0; var3 < var2; var3++) {
               RotationRecorder.this.II1Il11l111II11IIl(this.IllI1l1lIII1II1lIIlll111lIl, this.llIIlll1lll.get(var3));
            }

            if (!RotationRecorder.this.disableLogs.isEnabled()) {
               I11IlIlI1II111IIIlIIlI1l.lI1Il1ll1l1l11III("RotationRecorder: wrote " + var2);
            }

            this.llIIlll1lll.clear();
            RotationRecorder.this.IlIIl1lIlIIlIllllII111l1I1 = null;
         }
      }

      private boolean II1Il11l111II11IIl(RotationRecorder.Ill111IlI11l var1) {
         if (__avt == 23070) {
            if (var1 != null && var1.isValid()) {
               this.llIIlll1lll.add(var1);
               return true;
            } else {
               return false;
            }
         } else {
            throw new IllegalStateException();
         }
      }

      private static int __aetherealVaultGate() {
         return 23070;
      }
   }

   public static final class Ill111IlI11l {
      private static final int llIl1II1l1IllII1I1I1IlIlI1l11I = lIIlI11ll();
      private static final int I1l1I11lIl = III1I1Il1I11I1l1IllII();
      private final RotationRecorder.I1l11IIlIIIll1l1lI1II lII11l11l1Il1ll1I1IIIII;
      private final RotationRecorder.lIll1Il1lll111l11l1I1llllI l1lI1I1Il11l1II11Il1;
      private final RotationRecorder.Illll1l1l1Il IlIl1l11llIl;
      private final RotationRecorder.lIIll1llIll11I11Il llII1ll11III1II1lII1I;
      private final RotationRecorder.NetRegionManager IIllI111111I1l11ll1;
      private final boolean lI11llI111lII111lll111l;
      private final long l11IllllIl1ll1lIllll111;
      private final int lII1IIll11lII11I1Il1IIIII;
      private final float lIll1IIIIIll1l;
      private static final int __avt = __aetherealVaultGate();

      private static int III1I1Il1I11I1l1IllII() {
         RotationRecorder.l1IIl11lI var0 = new RotationRecorder.l1IIl11lI(new StringBuilder());
         l1I1IlllIlI(var0);
         return var0.IlIII1I1IIl1I1lIlII1I();
      }

      private void II1Il11l111II11IIl(StringBuilder var1) {
         RotationRecorder.MojangApi var2 = new RotationRecorder.MojangApi(var1);
         this.lII11l11l1Il1ll1I1IIIII.II1Il11l111II11IIl(var2);
         this.l1lI1I1Il11l1II11Il1.II1Il11l111II11IIl(var2);
         this.IlIl1l11llIl.II1Il11l111II11IIl(var2);
         this.llII1ll11III1II1lII1I.II1Il11l111II11IIl(var2);
         this.IIllI111111I1l11ll1.II1Il11l111II11IIl(var2);
         if (var2.IlIII1I1IIl1I1lIlII1I() != llIl1II1l1IllII1I1I1IlIlI1l11I) {
            throw new IllegalStateException(
               "CSV schema mismatch: header has " + llIl1II1l1IllII1I1I1IlIlI1l11I + " columns, data tick has " + var2.IlIII1I1IIl1I1lIlII1I()
            );
         }
      }

      private void l1I1IlllIlI(StringBuilder var1) {
         RotationRecorder.MojangApi var2 = new RotationRecorder.MojangApi(var1);
         this.lII11l11l1Il1ll1I1IIIII.II1Il11l111II11IIl(var2);
         this.l1lI1I1Il11l1II11Il1.II1Il11l111II11IIl(var2);
         this.IlIl1l11llIl.II1Il11l111II11IIl(var2);
         this.llII1ll11III1II1lII1I.II1Il11l111II11IIl(var2);
         var2.l1I1IlllIlI(this.lI11llI111lII111lll111l);
         this.IIllI111111I1l11ll1.II1Il11l111II11IIl(var2);
         if (var2.IlIII1I1IIl1I1lIlII1I() != I1l1I11lIl) {
            throw new IllegalStateException("Aim CSV schema mismatch: header has " + I1l1I11lIl + " columns, data tick has " + var2.IlIII1I1IIl1I1lIlII1I());
         }
      }

      private boolean isValid() {
         return this.lII11l11l1Il1ll1I1IIIII != null
            && this.l1lI1I1Il11l1II11Il1 != null
            && this.IlIl1l11llIl != null
            && this.llII1ll11III1II1lII1I != null
            && this.IIllI111111I1l11ll1 != null
            && this.lIll1IIIIIll1l > 0.0F
            && !Float.isNaN(this.lIll1IIIIIll1l)
            && !Float.isInfinite(this.lIll1IIIIIll1l)
            && this.lII11l11l1Il1ll1I1IIIII.Il1lIll111111ll1l1l1lI1l1I1()
            && this.l1lI1I1Il11l1II11Il1.Il1lIll111111ll1l1l1lI1l1I1()
            && this.IlIl1l11llIl.Il1lIll111111ll1l1l1lI1l1I1()
            && this.llII1ll11III1II1lII1I.Il1lIll111111ll1l1l1lI1l1I1()
            && this.IIllI111111I1l11ll1.Il1lIll111111ll1l1l1lI1l1I1();
      }

      private static boolean l1lll11l1l(RotationRecorder.I1I1lI111lII1 var0) {
         return var0 != null
            && !var0.II11l1ll1Il11lII1I1I
            && !var0.IlI1lll1IlIIl11ll
            && !var0.l11IIIll1I1II1Il
            && !var0.llIll1lll1IlI11lIIlI1II
            && !var0.I11111llIlllIlllIIl11II1llIl
            && !var0.lllllII1lIIIIIIlIllI1I1I
            && !var0.IIIIIIIl1l
            && !var0.l1I1I11IlI11l11lIl11l1
            && !var0.l1Il1lI11l.sneak()
            && II1Il11l111II11IIl(var0.IlIIl1llll1II1l1IIIIlIlIlIIll)
            && var0.III1l111ll11111111lll1 != null
            && var0.III1l111ll11111111lll1.l11Il1Il1IIl(var0.I11I111111II1lI111);
      }

      private static void II1Il11l111II11IIl(RotationRecorder.l1IIl11lI var0) {
         if (__avt == 23070) {
            RotationRecorder.I1l11IIlIIIll1l1lI1II.II1Il11l111II11IIl(var0);
            RotationRecorder.lIll1Il1lll111l11l1I1llllI.II1Il11l111II11IIl(var0);
            RotationRecorder.Illll1l1l1Il.II1Il11l111II11IIl(var0);
            RotationRecorder.lIIll1llIll11I11Il.II1Il11l111II11IIl(var0);
            RotationRecorder.NetRegionManager.II1Il11l111II11IIl(var0);
         } else {
            throw new IllegalStateException();
         }
      }

      private static boolean II1Il11l111II11IIl(EntityPose var0) {
         return var0 == null || var0 == EntityPose.STANDING || var0 == EntityPose.CROUCHING;
      }

      private static int __aetherealVaultGate() {
         return 23070;
      }

      private static int lIIlI11ll() {
         RotationRecorder.l1IIl11lI var0 = new RotationRecorder.l1IIl11lI(new StringBuilder());
         II1Il11l111II11IIl(var0);
         return var0.IlIII1I1IIl1I1lIlII1I();
      }

      private static void l1I1IlllIlI(RotationRecorder.l1IIl11lI var0) {
         if (__avt == 23070) {
            RotationRecorder.I1l11IIlIIIll1l1lI1II.II1Il11l111II11IIl(var0);
            RotationRecorder.lIll1Il1lll111l11l1I1llllI.II1Il11l111II11IIl(var0);
            RotationRecorder.Illll1l1l1Il.II1Il11l111II11IIl(var0);
            RotationRecorder.lIIll1llIll11I11Il.II1Il11l111II11IIl(var0);
            var0.l1lll11l1l("isAim");
            RotationRecorder.NetRegionManager.II1Il11l111II11IIl(var0);
         } else {
            throw new IllegalStateException();
         }
      }

      private Ill111IlI11l(
         RotationRecorder.I1l11IIlIIIll1l1lI1II var1,
         RotationRecorder.lIll1Il1lll111l11l1I1llllI var2,
         RotationRecorder.Illll1l1l1Il var3,
         RotationRecorder.lIIll1llIll11I11Il var4,
         RotationRecorder.NetRegionManager var5,
         boolean var6,
         long var7,
         int var9,
         float var10
      ) {
         this.lII11l11l1Il1ll1I1IIIII = var1;
         this.l1lI1I1Il11l1II11Il1 = var2;
         this.IlIl1l11llIl = var3;
         this.llII1ll11III1II1lII1I = var4;
         this.IIllI111111I1l11ll1 = var5;
         this.lI11llI111lII111lll111l = var6;
         this.l11IllllIl1ll1lIllll111 = var7;
         this.lII1IIll11lII11I1Il1IIIII = var9;
         this.lIll1IIIIIll1l = var10;
      }

      private static RotationRecorder.Ill111IlI11l II1Il11l111II11IIl(
         RotationRecorder.I1I1lI111lII1 var0, RotationRecorder.I1I1lI111lII1 var1, RotationRecorder.IlIlII1l1lI1I1l1III1llllI1111 var2, boolean var3
      ) {
         boolean var4 = var3 || var0.II11l1ll1Il11lII1I1I || var1.II11l1ll1Il11lII1I1I || !var2.lIlIl1ll1l;
         boolean var5 = !var4 && l1lll11l1l(var0) && l1lll11l1l(var1);
         return new RotationRecorder.Ill111IlI11l(
            var0.I1IIl1lllII1l1l1l1.lIIl11l111lIIl1ll(var0),
            var0.llIlII1llllIl.II1Il11l111II11IIl(var0.l1Il1lI11l, var2),
            var0.III1l111ll11111111lll1.II1Il11l111II11IIl(var0.III1l111ll11111111lll1, var0.I11I111111II1lI111, var5),
            new RotationRecorder.lIIll1llIll11I11Il(var4),
            new RotationRecorder.NetRegionManager(
               var1.I1IIl1lllII1l1l1l1.lllllllII1lI11I11Ill1I11().Ill1lll1II1I1lII11l1lllIl(),
               var1.I1IIl1lllII1l1l1l1.lllllllII1lI11I11Ill1I11().IIIIll1lllIlll1lllIll11llI1lI()
            ),
            var1.lIlIl111lIl11lllIIl111l111,
            var0.lI1I1I1Il1l1Illl1II,
            var0.ll1IllllI1I11I11l1IlIIII,
            var0.ll1llIll1111lI11l1l1lI1
         );
      }
   }

   public static final class IllI1l1l1 implements RotationRecorder.I1lIIII1III1lIlIl1l {
      private final float lI11111III;
      private final float lIlll111l1ll111lIlll11l1I1;
      private final float l1ll11Il1111;
      private final float IIIl1Il1I1ll1I1I;
      private final float lll1II1I1111IlIlIl11IlIIll1Il;
      private final float Il11l1IlI1lI;
      private static final int __avt = 23070;

      private static void II1I1g(float var0, float var1, float var2, float var3, float var4, float var5) {
      }

      public float Illll1IIIIIl() {
         return this.l1ll11Il1111;
      }

      private IllI1l1l1(float var1, float var2, float var3, float var4, float var5, float var6) {
         this.lI11111III = var1;
         this.lIlll111l1ll111lIlll11l1I1 = var2;
         this.l1ll11Il1111 = var3;
         this.IIIl1Il1I1ll1I1I = var4;
         this.lll1II1I1111IlIlIl11IlIIll1Il = var5;
         this.Il11l1IlI1lI = var6;
      }

      public float I1l1IllI1IIIlII1() {
         return this.Il11l1IlI1lI;
      }

      @Override
      public boolean Il1lIll111111ll1l1l1lI1l1I1() {
         return RotationRecorder.CloudAvatarApi(
            this.lI11111III, this.lIlll111l1ll111lIlll11l1I1, this.l1ll11Il1111, this.IIIl1Il1I1ll1I1I, this.lll1II1I1111IlIlIl11IlIIll1Il, this.Il11l1IlI1lI
         );
      }

      private static int __aetherealVaultGate() {
         return 23070;
      }

      public float II1l1l1ll1IlIllI1I1III1lll11l() {
         return this.lI11111III;
      }

      public float I111111ll1() {
         return this.lll1II1I1111IlIlIl11IlIIll1Il;
      }

      public float llI1IlllIlII11l1I1111II11l() {
         return this.lIlll111l1ll111lIlll11l1I1;
      }

      private static RotationRecorder.IllI1l1l1 lIll1Il1lll111l11l1I1llllI(Box var0) {
         if (__avt == 23070) {
            return new RotationRecorder.IllI1l1l1((float)var0.minX, (float)var0.minY, (float)var0.minZ, (float)var0.maxX, (float)var0.maxY, (float)var0.maxZ);
         } else {
            throw new IllegalStateException();
         }
      }

      private static void II1Il11l111II11IIl(RotationRecorder.l1IIl11lI var0, String var1) {
         if (__avt == 23070) {
            var0.l1lll11l1l(var1 + "_min_x", var1 + "_min_y", var1 + "_min_z", var1 + "_max_x", var1 + "_max_y", var1 + "_max_z");
         } else {
            throw new IllegalStateException();
         }
      }

      @Override
      public void II1Il11l111II11IIl(RotationRecorder.MojangApi var1) {
         var1.l1I1lI1I11(
            this.lI11111III, this.lIlll111l1ll111lIlll11l1I1, this.l1ll11Il1111, this.IIIl1Il1I1ll1I1I, this.lll1II1I1111IlIlIl11IlIIll1Il, this.Il11l1IlI1lI
         );
      }

      public float l1Il1Il1lIIIII1IIlII() {
         return this.IIIl1Il1I1ll1I1I;
      }
   }

   public static final class Illll1l1l1Il implements RotationRecorder.I1lIIII1III1lIlIl1l {
      private final RotationRecorder.l11IllI1I11 IIll1IIIIll1llll11l11l;
      private final RotationRecorder.ItemFilter IlI1lll1I1;
      private final RotationRecorder.l1IIIIl1lII1IlIIIll1 IIIl1lIIlIlI111;
      private final RotationRecorder.PotionItemFilter IlIllIIl1Ill1ll1III1lIIII1;
      private static final int __avt = 23070;

      public RotationRecorder.ItemFilter IlI1ll11l1llll11lll1IllIl1() {
         return this.IlI1lll1I1;
      }

      private boolean l11Il1Il1IIl(boolean var1) {
         return !this.IlI1lll1I1.Il1I11lIll11I11
            && !this.IlI1lll1I1.IIIlll1l1llIIl11
            && !this.IlI1lll1I1.llllI1111l1IlllI1I1
            && !this.IIIl1lIIlIlI111.l1lIllllIIIl1Il1l1
            && !this.IIIl1lIIlIlI111.IlII1II1llIIl1l1IIIIII
            && !this.IIIl1lIIlIlI111.IlI11IIlI1l1lI
            && !this.IIIl1lIIlIlI111.IlIlI1II1lIllIIl1lIll11
            && !this.IIIl1lIIlIlI111.llIIIIlllII11ll11
            && (!var1 || this.IlI1lll1I1.lIII1Illll1I1l1IlI11IlI1I > 6.0F);
      }

      public RotationRecorder.l11IllI1I11 l1lIIII1() {
         return this.IIll1IIIIll1llll11l11l;
      }

      public RotationRecorder.l1IIIIl1lII1IlIIIll1 I11Il11lllllllI1IlllI() {
         return this.IIIl1lIIlIlI111;
      }

      @Override
      public void II1Il11l111II11IIl(RotationRecorder.MojangApi var1) {
         this.IIll1IIIIll1llll11l11l.II1Il11l111II11IIl(var1);
         this.IlI1lll1I1.II1Il11l111II11IIl(var1);
         this.IIIl1lIIlIlI111.II1Il11l111II11IIl(var1);
         this.IlIllIIl1Ill1ll1III1lIIII1.II1Il11l111II11IIl(var1);
      }

      private RotationRecorder.Illll1l1l1Il II1Il11l111II11IIl(RotationRecorder.Illll1l1l1Il var1, boolean var2, boolean var3) {
         if (__avt == 23070) {
            return new RotationRecorder.Illll1l1l1Il(
               this.IIll1IIIIll1llll11l11l.II1Il11l111II11IIl(var3, var1.IIll1IIIIll1llll11l11l.I1ll1lllIIlIIllI),
               this.IlI1lll1I1.Il11I1lI1llll1I1111ll(var2),
               this.IIIl1lIIlIlI111,
               var1.IlIllIIl1Ill1ll1III1lIIII1
            );
         } else {
            throw new IllegalStateException();
         }
      }

      private static int __aetherealVaultGate() {
         return 23070;
      }

      private Illll1l1l1Il(
         RotationRecorder.l11IllI1I11 var1,
         RotationRecorder.ItemFilter var2,
         RotationRecorder.l1IIIIl1lII1IlIIIll1 var3,
         RotationRecorder.PotionItemFilter var4
      ) {
         this.IIll1IIIIll1llll11l11l = var1;
         this.IlI1lll1I1 = var2;
         this.IIIl1lIIlIlI111 = var3;
         this.IlIllIIl1Ill1ll1III1lIIII1 = var4;
      }

      public final RotationRecorder.PotionItemFilter toString() {
         return null;
      }

      @Override
      public boolean Il1lIll111111ll1l1l1lI1l1I1() {
         return this.IIll1IIIIll1llll11l11l.Il1lIll111111ll1l1l1lI1l1I1()
            && this.IlI1lll1I1.Il1lIll111111ll1l1l1lI1l1I1()
            && this.IIIl1lIIlIlI111.Il1lIll111111ll1l1l1lI1l1I1()
            && this.IlIllIIl1Ill1ll1III1lIIII1.Il1lIll111111ll1l1l1lI1l1I1();
      }

      public final String toString_R1() {
         return "Illll1l1l1Il[" + "metadata=" + this.IIll1IIIIll1llll11l11l + ", " + "player=" + this.IlI1lll1I1 + ", " + "effects=" + this.IIIl1lIIlIlI111 + ", " + "snapshot=" + this.IlIllIIl1Ill1ll1III1lIIII1 + "]";
      }

      private static void II1Il11l111II11IIl(RotationRecorder.l1IIl11lI var0) {
         if (__avt == 23070) {
            RotationRecorder.l11IllI1I11.II1Il11l111II11IIl(var0);
            RotationRecorder.ItemFilter.II1Il11l111II11IIl(var0);
            RotationRecorder.l1IIIIl1lII1IlIIIll1.II1Il11l111II11IIl(var0);
            RotationRecorder.PotionItemFilter.II1Il11l111II11IIl(var0);
         } else {
            throw new IllegalStateException();
         }
      }

      public RotationRecorder.PotionItemFilter llIl1lI1I1lIlllIIII1llIlI1lI() {
         return this.IlIllIIl1Ill1ll1III1lIIII1;
      }
   }

   public static final class NetRegionManager implements RotationRecorder.I1lIIII1III1lIlIl1l {
      private final float II1l1l1l1llI;
      private final float l1111lllllIll11llI1;
      private static final int __avt = 23070;

      public float IIIIll1lllIlll1lllIll11llI1lI() {
         return this.l1111lllllIll11llI1;
      }

      public float Ill1lll1II1I1lII11l1lllIl() {
         return this.II1l1l1l1llI;
      }

      @Override
      public void II1Il11l111II11IIl(RotationRecorder.MojangApi var1) {
         if (__avt == 23070) {
            var1.l1I1lI1I11(this.II1l1l1l1llI, this.l1111lllllIll11llI1);
         } else {
            throw new IllegalStateException();
         }
      }

      private NetRegionManager(float var1, float var2) {
         this.II1l1l1l1llI = var1;
         this.l1111lllllIll11llI1 = var2;
      }

      @Override
      public boolean Il1lIll111111ll1l1l1lI1l1I1() {
         return RotationRecorder.CloudAvatarApi(this.II1l1l1l1llI, this.l1111lllllIll11llI1);
      }

      private static void II1Il11l111II11IIl(RotationRecorder.l1IIl11lI var0) {
         if (__avt == 23070) {
            var0.l1lll11l1l("target_yaw_mouse_count", "target_pitch_mouse_count");
         } else {
            throw new IllegalStateException();
         }
      }

      private static int __aetherealVaultGate() {
         return 23070;
      }
   }

   public static final class CloudAvatarApi implements RotationRecorder.I1lIIII1III1lIlIl1l {
      private final float l11lIl1l1lI11Illl1l11l1I;
      private final float lI1IlIIll1lIIl1llllll1l;
      private final float Il1IIl1lI1lIlII1lII11ll111IIll;
      private final float l1Ill1lIIl1I11I11111II;
      private final float ll1II1IlII;
      private static final int __avt = 23070;

      public float l1II11llIIlllllI1lIlII1l1lI() {
         return this.lI1IlIIll1lIIl1llllll1l;
      }

      private static int __aetherealVaultGate() {
         return 23070;
      }

      public float I1l1I1II11IIl1lIll1I1II1lIIl() {
         return this.Il1IIl1lI1lIlII1lII11ll111IIll;
      }

      public float ll1111lllllII() {
         return this.ll1II1IlII;
      }

      @Override
      public void II1Il11l111II11IIl(RotationRecorder.MojangApi var1) {
         if (__avt == 23070) {
            var1.l1I1lI1I11(
               this.l11lIl1l1lI11Illl1l11l1I, this.lI1IlIIll1lIIl1llllll1l, this.Il1IIl1lI1lIlII1lII11ll111IIll, this.l1Ill1lIIl1I11I11111II, this.ll1II1IlII
            );
         } else {
            throw new IllegalStateException();
         }
      }

      @Override
      public boolean Il1lIll111111ll1l1l1lI1l1I1() {
         return RotationRecorder.CloudAvatarApi(
            this.l11lIl1l1lI11Illl1l11l1I, this.lI1IlIIll1lIIl1llllll1l, this.Il1IIl1lI1lIlII1lII11ll111IIll, this.l1Ill1lIIl1I11I11111II, this.ll1II1IlII
         );
      }

      private static void II1Il11l111II11IIl(RotationRecorder.l1IIl11lI var0) {
         if (__avt == 23070) {
            var0.l1lll11l1l(
               "target_look_at_player_yaw_error_sin",
               "target_look_at_player_yaw_error_cos",
               "target_look_at_player_pitch_error_sin",
               "target_look_at_player_pitch_error_cos",
               "target_look_at_player_alignment_cos"
            );
         } else {
            throw new IllegalStateException();
         }
      }

      private CloudAvatarApi(float var1, float var2, float var3, float var4, float var5) {
         this.l11lIl1l1lI11Illl1l11l1I = var1;
         this.lI1IlIIll1lIIl1llllll1l = var2;
         this.Il1IIl1lI1lIlII1lII11ll111IIll = var3;
         this.l1Ill1lIIl1I11I11111II = var4;
         this.ll1II1IlII = var5;
      }

      public float I1I11l1III() {
         return this.l1Ill1lIIl1I11I11111II;
      }

      public float IIlIll1I1I1l1() {
         return this.l11lIl1l1lI11Illl1l11l1I;
      }
   }

   public static final class l11II1IIl1IIlIll1IIl implements RotationRecorder.I1lIIII1III1lIlIl1l {
      private final float II111I1IIIIIlllI1ll11ll;
      private final float l1l1lI1IllII1ll1I1IlIll;
      private final float I11Il1Il1Il1I1lllII11;
      private final float I1I1ll1ll1lI111lll11lllllIIll1;
      private final float III1l1IIIIII1II;
      private final float lI1Ill11ll1I1II1l1III;
      private final float I1llll1lIl1III1l1I;
      private final float IlII1IllI1111l1lIl1I1;
      private final float IlIl11I1IIlII;
      private final float llll1ll11lllllll11III11Il1;
      private final float I11IIIlll1lIll111lll1I;
      private final float III1IIIll1IIl;
      private final float II1111Il1lIl1l1IIlI11I11lIl1l;
      private final float IIl1I11Il1llIlll1;
      private final float III1lIl111IlI11l1;
      private final float ll1I1lI1llll111Illl;
      private static final int __avt = 23070;

      public float II1IlI1II11l111111ll() {
         return this.lI1Ill11ll1I1II1l1III;
      }

      public float Illl11lll111lII1() {
         return this.I11Il1Il1Il1I1lllII11;
      }

      public float IlI1IIlII() {
         return this.III1l1IIIIII1II;
      }

      public float lll1llIlIl1IIIIl1l1Illl() {
         return this.I1I1ll1ll1lI111lll11lllllIIll1;
      }

      public float Ill1lll1II1I1lII11l1lllIl() {
         return this.II111I1IIIIIlllI1ll11ll;
      }

      @Override
      public void II1Il11l111II11IIl(RotationRecorder.MojangApi var1) {
         if (__avt == 23070) {
            var1.l1I1lI1I11(
               this.II111I1IIIIIlllI1ll11ll,
               this.l1l1lI1IllII1ll1I1IlIll,
               this.I11Il1Il1Il1I1lllII11,
               this.I1I1ll1ll1lI111lll11lllllIIll1,
               this.III1l1IIIIII1II,
               this.lI1Ill11ll1I1II1l1III,
               this.I1llll1lIl1III1l1I,
               this.IlII1IllI1111l1lIl1I1,
               this.IlIl11I1IIlII,
               this.llll1ll11lllllll11III11Il1,
               this.I11IIIlll1lIll111lll1I,
               this.III1IIIll1IIl,
               this.II1111Il1lIl1l1IIlI11I11lIl1l,
               this.IIl1I11Il1llIlll1,
               this.III1lIl111IlI11l1,
               this.ll1I1lI1llll111Illl
            );
         } else {
            throw new IllegalStateException();
         }
      }

      public float I1I111I1IIl1ll1l1I11lII1IlII() {
         return this.IlII1IllI1111l1lIl1I1;
      }

      public float l111lI1II() {
         return this.III1lIl111IlI11l1;
      }

      @Override
      public boolean Il1lIll111111ll1l1l1lI1l1I1() {
         return RotationRecorder.CloudAvatarApi(
            this.II111I1IIIIIlllI1ll11ll,
            this.l1l1lI1IllII1ll1I1IlIll,
            this.I11Il1Il1Il1I1lllII11,
            this.I1I1ll1ll1lI111lll11lllllIIll1,
            this.III1l1IIIIII1II,
            this.lI1Ill11ll1I1II1l1III,
            this.I1llll1lIl1III1l1I,
            this.IlII1IllI1111l1lIl1I1,
            this.IlIl11I1IIlII,
            this.llll1ll11lllllll11III11Il1,
            this.I11IIIlll1lIll111lll1I,
            this.III1IIIll1IIl,
            this.II1111Il1lIl1l1IIlI11I11lIl1l,
            this.IIl1I11Il1llIlll1,
            this.III1lIl111IlI11l1,
            this.ll1I1lI1llll111Illl
         );
      }

      public float lI1lllIl1IIIl1l1IlIlIl() {
         return this.I11IIIlll1lIll111lll1I;
      }

      public float l1l1lII1lIllI11llll11() {
         return this.II1111Il1lIl1l1IIlI11I11lIl1l;
      }

      private static void II1Il11l111II11IIl(RotationRecorder.l1IIl11lI var0) {
         if (__avt == 23070) {
            var0.l1lll11l1l(
               "yaw_mouse_count",
               "pitch_mouse_count",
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
               "pitch_peak_mouse_count_abs"
            );
         } else {
            throw new IllegalStateException();
         }
      }

      public float IIIIll1lllIlll1lllIll11llI1lI() {
         return this.l1l1lI1IllII1ll1I1IlIll;
      }

      private static int __aetherealVaultGate() {
         return 23070;
      }

      public float l11IIIlllIlI1l() {
         return this.III1IIIll1IIl;
      }

      public float ll1l1lII11ll11III11lIlI() {
         return this.I1llll1lIl1III1l1I;
      }

      public int ll1l1lII11ll11III11lIlI_R1() {
         return 0;
      }

      public float lll11lI1llllllIII1I1Il1() {
         return this.ll1I1lI1llll111Illl;
      }

      private l11II1IIl1IIlIll1IIl(
         float var1,
         float var2,
         float var3,
         float var4,
         float var5,
         float var6,
         float var7,
         float var8,
         float var9,
         float var10,
         float var11,
         float var12,
         float var13,
         float var14,
         float var15,
         float var16
      ) {
         this.II111I1IIIIIlllI1ll11ll = var1;
         this.l1l1lI1IllII1ll1I1IlIll = var2;
         this.I11Il1Il1Il1I1lllII11 = var3;
         this.I1I1ll1ll1lI111lll11lllllIIll1 = var4;
         this.III1l1IIIIII1II = var5;
         this.lI1Ill11ll1I1II1l1III = var6;
         this.I1llll1lIl1III1l1I = var7;
         this.IlII1IllI1111l1lIl1I1 = var8;
         this.IlIl11I1IIlII = var9;
         this.llll1ll11lllllll11III11Il1 = var10;
         this.I11IIIlll1lIll111lll1I = var11;
         this.III1IIIll1IIl = var12;
         this.II1111Il1lIl1l1IIlI11I11lIl1l = var13;
         this.IIl1I11Il1llIlll1 = var14;
         this.III1lIl111IlI11l1 = var15;
         this.ll1I1lI1llll111Illl = var16;
      }

      public float Ill1IlIll1ll1l1IIII1l1lllll() {
         return this.IIl1I11Il1llIlll1;
      }

      public float lIIIIIlIII() {
         return this.IlIl11I1IIlII;
      }

      public float l1lII11lII() {
         return this.llll1ll11lllllll11III11Il1;
      }
   }

   public static final class l11IllI1I11 implements RotationRecorder.I1lIIII1III1lIlIl1l {
      private final float I1lIl1l11lI;
      private final boolean II11I1I1llI1l1l1I;
      private final float lIIIIIl1lIIIllI1lII;
      private final float I1ll1lllIIlIIllI;
      private static final int __avt = 23070;

      public boolean llIII1lll1l1111() {
         return this.II11I1I1llI1l1l1I;
      }

      private l11IllI1I11(float var1, boolean var2, float var3, float var4) {
         this.I1lIl1l11lI = var1;
         this.II11I1I1llI1l1l1I = var2;
         this.lIIIIIl1lIIIllI1lII = var3;
         this.I1ll1lllIIlIIllI = var4;
      }

      private RotationRecorder.l11IllI1I11 II1Il11l111II11IIl(boolean var1, float var2) {
         if (__avt == 23070) {
            return new RotationRecorder.l11IllI1I11(this.I1lIl1l11lI, var1, this.lIIIIIl1lIIIllI1lII, var2);
         } else {
            throw new IllegalStateException();
         }
      }

      private static void II1Il11l111II11IIl(RotationRecorder.l1IIl11lI var0) {
         if (__avt == 23070) {
            var0.l1lll11l1l("recorder_schema_version", "simpy_supported_v0", "simpy_schema_version", "simpy_world_mode");
         } else {
            throw new IllegalStateException();
         }
      }

      @Override
      public boolean Il1lIll111111ll1l1l1lI1l1I1() {
         return RotationRecorder.CloudAvatarApi(this.I1lIl1l11lI, this.lIIIIIl1lIIIllI1lII, this.I1ll1lllIIlIIllI);
      }

      public float IlllII1IlIl1lI1lIIIl11IIlI() {
         return this.I1lIl1l11lI;
      }

      @Override
      public void II1Il11l111II11IIl(RotationRecorder.MojangApi var1) {
         var1.l1I1lI1I11(this.I1lIl1l11lI);
         var1.l1I1IlllIlI(this.II11I1I1llI1l1l1I);
         var1.l1I1lI1I11(this.lIIIIIl1lIIIllI1lII, this.I1ll1lllIIlIIllI);
      }

      public float lI1lIll111l1llI1111IIl1II1() {
         return this.lIIIIIl1lIIIllI1lII;
      }

      public float I11lII1Il1I1IlIIIl1IlIl() {
         return this.I1ll1lllIIlIIllI;
      }

      public String llIII1lll1l1111_R1() {
         return null;
      }

      private static int __aetherealVaultGate() {
         return 23070;
      }
   }

   public static final class MojangApi {
      private final StringBuilder llIIIl11111I1I;
      private int ll1l1I1IIl1I1II11III1lll;
      private static final int __avt = 23070;

      public void dIII71(
         lll11lIl1IlllI11lIlI1IlIlIIIIl var1,
         lll11lIl1IlllI11lIlI1IlIlIIIIl.II1Il11l111II11IIl[] var2,
         Entry var3,
         float var4,
         IIIl1llll1lIIlI1lIlII1l1lI1III var5,
         boolean var6
      ) {
      }

      private MojangApi(StringBuilder var1) {
         this.llIIIl11111I1I = var1;
      }

      private void l1I1IlllIlI(boolean... var1) {
         if (__avt == 23070) {
            for (boolean var5 : var1) {
               this.llIIIl11111I1I.append(',').append(var5 ? 1.0F : 0.0F);
               this.ll1l1I1IIl1I1II11III1lll++;
            }
         } else {
            throw new IllegalStateException();
         }
      }

      private static int __aetherealVaultGate() {
         return 23070;
      }

      private int IlIII1I1IIl1I1lIlII1I() {
         return this.ll1l1I1IIl1I1II11III1lll;
      }

      private void l1I1lI1I11(float... var1) {
         if (__avt != 23070) {
            throw new IllegalStateException();
         }

         for (float var5 : var1) {
            this.llIIIl11111I1I.append(',').append(var5);
            this.ll1l1I1IIl1I1II11III1lll++;
         }
      }
   }

   public static final class PotionItemFilter implements RotationRecorder.I1lIIII1III1lIlIl1l {
      private final float l111l1lllI1111III1l11111IIl1l;
      private final float IIIl1llIll1Il1lIlIl1I1l;
      private final float lIIII11lll1lI1l1I1Ill1IIl1;
      private final float I111IIl1I1Il111I1III11l111I;
      private final float lllII1I1I1IIll1Il1lIl1l;
      private final float I1Ill1ll1II;
      private final float Il1I1Il11ll1IIl1l1I1ll1llIl1;
      private final float IIlIIlll111l11l1IllI1;
      private static final int __avt = 23070;

      public float l1IlIlI1111II11lIIll() {
         return this.lIIII11lll1lI1l1I1Ill1IIl1;
      }

      public float ll1lI1l1IIIlIII1l1l11l1lI() {
         return this.Il1I1Il11ll1IIl1l1I1ll1llIl1;
      }

      private static void II1Il11l111II11IIl(RotationRecorder.l1IIl11lI var0) {
         if (__avt == 23070) {
            var0.l1lll11l1l(
               "snapshot_id",
               "snapshot_origin_x",
               "snapshot_origin_y",
               "snapshot_origin_z",
               "snapshot_size_x",
               "snapshot_size_y",
               "snapshot_size_z",
               "snapshot_version"
            );
         } else {
            throw new IllegalStateException();
         }
      }

      private static int __aetherealVaultGate() {
         return 23070;
      }

      public float lIlI1llIl1l11lI1111l() {
         return this.I111IIl1I1Il111I1III11l111I;
      }

      @Override
      public void II1Il11l111II11IIl(RotationRecorder.MojangApi var1) {
         if (__avt == 23070) {
            var1.l1I1lI1I11(
               this.l111l1lllI1111III1l11111IIl1l,
               this.IIIl1llIll1Il1lIlIl1I1l,
               this.lIIII11lll1lI1l1I1Ill1IIl1,
               this.I111IIl1I1Il111I1III11l111I,
               this.lllII1I1I1IIll1Il1lIl1l,
               this.I1Ill1ll1II,
               this.Il1I1Il11ll1IIl1l1I1ll1llIl1,
               this.IIlIIlll111l11l1IllI1
            );
         } else {
            throw new IllegalStateException();
         }
      }

      public float IlIll1I1llI() {
         return this.lllII1I1I1IIll1Il1lIl1l;
      }

      public float I11II11I11IIl1I1() {
         return this.l111l1lllI1111III1l11111IIl1l;
      }

      public float llllI1IlllII1() {
         return this.IIlIIlll111l11l1IllI1;
      }

      @Override
      public boolean Il1lIll111111ll1l1l1lI1l1I1() {
         return RotationRecorder.CloudAvatarApi(
            this.l111l1lllI1111III1l11111IIl1l,
            this.IIIl1llIll1Il1lIlIl1I1l,
            this.lIIII11lll1lI1l1I1Ill1IIl1,
            this.I111IIl1I1Il111I1III11l111I,
            this.lllII1I1I1IIll1Il1lIl1l,
            this.I1Ill1ll1II,
            this.Il1I1Il11ll1IIl1l1I1ll1llIl1,
            this.IIlIIlll111l11l1IllI1
         );
      }

      public float ll11l1Il1l1IlIll() {
         return this.IIIl1llIll1Il1lIlIl1I1l;
      }

      private PotionItemFilter(float var1, float var2, float var3, float var4, float var5, float var6, float var7, float var8) {
         this.l111l1lllI1111III1l11111IIl1l = var1;
         this.IIIl1llIll1Il1lIlIl1I1l = var2;
         this.lIIII11lll1lI1l1I1Ill1IIl1 = var3;
         this.I111IIl1I1Il111I1III11l111I = var4;
         this.lllII1I1I1IIll1Il1lIl1l = var5;
         this.I1Ill1ll1II = var6;
         this.Il1I1Il11ll1IIl1l1I1ll1llIl1 = var7;
         this.IIlIIlll111l11l1IllI1 = var8;
      }

      public float IIl11lI1llI1I11() {
         return this.I1Ill1ll1II;
      }
   }

   public static final class l1I1IIl111Il1l1l implements RotationRecorder.I1lIIII1III1lIlIl1l {
      private final float ll1lI1111l1Ill11llllI;
      private final float lII1lII11II11I1lI1lI11111I11;
      private final float l1lIlllllll1;
      private final float I111I1I111lIlIllIIlI1;
      private final float lII1lIl1ll;
      private static final int __avt = 23070;

      public float right() {
         return this.I111I1I111lIlIllIIlI1;
      }

      public float l11Il111lI1111l() {
         return this.lII1lIl1ll;
      }

      public final float II1Il11l111II11IIl() {
         return 0.0F;
      }

      private l1I1IIl111Il1l1l(float var1, float var2, float var3, float var4, float var5) {
         this.ll1lI1111l1Ill11llllI = var1;
         this.lII1lII11II11I1lI1lI11111I11 = var2;
         this.l1lIlllllll1 = var3;
         this.I111I1I111lIlIllIIlI1 = var4;
         this.lII1lIl1ll = var5;
      }

      public float left() {
         return this.l1lIlllllll1;
      }

      public float I1l11ll1I11() {
         return this.ll1lI1111l1Ill11llllI;
      }

      @Override
      public void II1Il11l111II11IIl(RotationRecorder.MojangApi var1) {
         var1.l1I1lI1I11(this.ll1lI1111l1Ill11llllI, this.lII1lII11II11I1lI1lI11111I11, this.l1lIlllllll1, this.I111I1I111lIlIllIIlI1, this.lII1lIl1ll);
      }

      private static RotationRecorder.l1I1IIl111Il1l1l l1lll11l1l(PlayerInput var0) {
         if (__avt == 23070) {
            return new RotationRecorder.l1I1IIl111Il1l1l(
               var0.forward() ? 1.0F : 0.0F, var0.backward() ? 1.0F : 0.0F, var0.left() ? 1.0F : 0.0F, var0.right() ? 1.0F : 0.0F, var0.jump() ? 1.0F : 0.0F
            );
         } else {
            throw new IllegalStateException();
         }
      }

      @Override
      public boolean Il1lIll111111ll1l1l1lI1l1I1() {
         return RotationRecorder.CloudAvatarApi(
            this.ll1lI1111l1Ill11llllI, this.lII1lII11II11I1lI1lI11111I11, this.l1lIlllllll1, this.I111I1I111lIlIllIIlI1, this.lII1lIl1ll
         );
      }

      private static int __aetherealVaultGate() {
         return 23070;
      }

      private static void II1Il11l111II11IIl(RotationRecorder.l1IIl11lI var0) {
         if (__avt == 23070) {
            var0.l1lll11l1l("movement_input_forward", "movement_input_backward", "movement_input_left", "movement_input_right", "movement_input_jump");
         } else {
            throw new IllegalStateException();
         }
      }

      public float I1lIll11l11I11IIllllI() {
         return this.lII1lII11II11I1lI1lI11111I11;
      }
   }

   public static final class l1I1IlllIlI {
      private final int lIlI1lI111ll1l1;
      private final UUID l11111IIIIl1;
      private int IIllIllll1111ll11IllII;
      private int l1IlllI1ll;
      private int II1I11Illl1lII11Il11l;
      private static final int __avt = 23070;

      private l1I1IlllIlI(int var1, UUID var2, int var3, int var4, int var5) {
         this.lIlI1lI111ll1l1 = var1;
         this.l11111IIIIl1 = var2;
         this.IIllIllll1111ll11IllII = var3;
         this.l1IlllI1ll = var4;
         this.II1I11Illl1lII11Il11l = var5;
      }

      private static int __aetherealVaultGate() {
         return 23070;
      }

      private boolean SkullItemFilter(LivingEntity var1) {
         if (__avt != 23070) {
            throw new IllegalStateException();
         } else {
            return var1 != null && this.lIlI1lI111ll1l1 == var1.getId() && this.l11111IIIIl1.equals(var1.getUuid());
         }
      }
   }

   public static final class l1I1lI1I11 implements RotationRecorder.I1lIIII1III1lIlIl1l {
      private final float Il1ll1l1ll1llIl111l111;
      private final float I111III1I1IlIIl1Il1IlIllllIl;
      private final float Illl1l1IlllI1IIIlIlIl;
      private final float I11IlIIll11llI;
      private final float llIIIII1Ill1lllllll;
      private static final int __avt = 23070;

      public float III1IIIlll1I1llIlI1I1l1I() {
         return this.Illl1l1IlllI1IIIlIlIl;
      }

      private static int l11glq() {
         return 0;
      }

      @Override
      public void II1Il11l111II11IIl(RotationRecorder.MojangApi var1) {
         if (__avt == 23070) {
            var1.l1I1lI1I11(
               this.Il1ll1l1ll1llIl111l111, this.I111III1I1IlIIl1Il1IlIllllIl, this.Illl1l1IlllI1IIIlIlIl, this.I11IlIIll11llI, this.llIIIII1Ill1lllllll
            );
         } else {
            throw new IllegalStateException();
         }
      }

      private l1I1lI1I11(float var1, float var2, float var3, float var4, float var5) {
         this.Il1ll1l1ll1llIl111l111 = var1;
         this.I111III1I1IlIIl1Il1IlIllllIl = var2;
         this.Illl1l1IlllI1IIIlIlIl = var3;
         this.I11IlIIll11llI = var4;
         this.llIIIII1Ill1lllllll = var5;
      }

      public float I11I1lIIlll111Illl11ll1() {
         return this.llIIIII1Ill1lllllll;
      }

      private static void II1Il11l111II11IIl(RotationRecorder.l1IIl11lI var0) {
         if (__avt == 23070) {
            var0.l1lll11l1l(
               "target_center_distance",
               "target_center_horizontal_distance",
               "target_center_vertical_distance",
               "aim_inside_target_box_ticks_clamped",
               "aim_outside_target_box_ticks_clamped"
            );
         } else {
            throw new IllegalStateException();
         }
      }

      @Override
      public boolean Il1lIll111111ll1l1l1lI1l1I1() {
         return RotationRecorder.CloudAvatarApi(
            this.Il1ll1l1ll1llIl111l111, this.I111III1I1IlIIl1Il1IlIllllIl, this.Illl1l1IlllI1IIIlIlIl, this.I11IlIIll11llI, this.llIIIII1Ill1lllllll
         );
      }

      public float Il1IIIlIllI11I1IIIIIl1l1lI() {
         return this.I111III1I1IlIIl1Il1IlIllllIl;
      }

      public float IIIlllI111ll111lII1() {
         return this.Il1ll1l1ll1llIl111l111;
      }

      private static int __aetherealVaultGate() {
         return 23070;
      }

      public float Il1lll111I1111lI11Il1II1I1I1() {
         return this.I11IlIIll11llI;
      }
   }

   public static final class l1IIIIl1lII1IlIIIll1 implements RotationRecorder.I1lIIII1III1lIlIl1l {
      private final boolean l1lIllllIIIl1Il1l1;
      private final boolean IlII1II1llIIl1l1IIIIII;
      private final boolean IlI11IIlI1l1lI;
      private final boolean IlIlI1II1lIllIIl1lIll11;
      private final boolean llIIIIlllII11ll11;
      private final float I11l1lIII1Il11I1IlI1l1lI;
      private final float lI1l1IIl1I1IIllI1I1l1l1lI11lI;
      private static final int __avt = 23070;

      public boolean llllIIlIlI1llIlIlIlIIllII1() {
         return this.l1lIllllIIIl1Il1l1;
      }

      private static int __aetherealVaultGate() {
         return 23070;
      }

      public float I1I1II1I1II11lII1ll() {
         return this.I11l1lIII1Il11I1IlI1l1lI;
      }

      public float ll1ll1llIlIlI1I1() {
         return this.lI1l1IIl1I1IIllI1I1l1l1lI11lI;
      }

      public boolean I1lI1Ill11llIlI111l() {
         return this.IlIlI1II1lIllIIl1lIll11;
      }

      @Override
      public boolean Il1lIll111111ll1l1l1lI1l1I1() {
         return RotationRecorder.CloudAvatarApi(this.I11l1lIII1Il11I1IlI1l1lI, this.lI1l1IIl1I1IIllI1I1l1l1lI11lI);
      }

      public boolean lIII11I1lI1ll1llI1111l1ll() {
         return this.llIIIIlllII11ll11;
      }

      private l1IIIIl1lII1IlIIIll1(boolean var1, boolean var2, boolean var3, boolean var4, boolean var5, float var6, float var7) {
         this.l1lIllllIIIl1Il1l1 = var1;
         this.IlII1II1llIIl1l1IIIIII = var2;
         this.IlI11IIlI1l1lI = var3;
         this.IlIlI1II1lIllIIl1lIll11 = var4;
         this.llIIIIlllII11ll11 = var5;
         this.I11l1lIII1Il11I1IlI1l1lI = var6;
         this.lI1l1IIl1I1IIllI1I1l1l1lI11lI = var7;
      }

      public boolean llll111IIIIlI111IlI1llIl() {
         return this.IlII1II1llIIl1l1IIIIII;
      }

      private static void II1Il11l111II11IIl(RotationRecorder.l1IIl11lI var0) {
         if (__avt == 23070) {
            var0.l1lll11l1l(
               "effect_slow_falling",
               "effect_levitation",
               "effect_jump_boost",
               "effect_blindness",
               "effect_dolphins_grace",
               "effect_levitation_amp",
               "effect_jump_boost_amp"
            );
         } else {
            throw new IllegalStateException();
         }
      }

      @Override
      public void II1Il11l111II11IIl(RotationRecorder.MojangApi var1) {
         if (__avt == 23070) {
            var1.l1I1IlllIlI(this.l1lIllllIIIl1Il1l1, this.IlII1II1llIIl1l1IIIIII, this.IlI11IIlI1l1lI, this.IlIlI1II1lIllIIl1lIll11, this.llIIIIlllII11ll11);
            var1.l1I1lI1I11(this.I11l1lIII1Il11I1IlI1l1lI, this.lI1l1IIl1I1IIllI1I1l1l1lI11lI);
         } else {
            throw new IllegalStateException();
         }
      }

      public boolean lI1I111lII1lI1Il() {
         return this.IlI11IIlI1l1lI;
      }
   }

   public static final class l1IIl11lI {
      private final StringBuilder I1I11l11I1lIII11IIl11l1I;
      private final Map<String, Boolean> III11lIlll = new LinkedHashMap<>();
      private static final int __avt = 23070;

      private static int __aetherealVaultGate() {
         return 23070;
      }

      private void l1lll11l1l(String... var1) {
         if (__avt != 23070) {
            throw new IllegalStateException();
         }

         for (String var5 : var1) {
            if (var5 == null || var5.isBlank()) {
               throw new IllegalArgumentException("CSV column name must not be blank");
            }

            if (this.III11lIlll.put(var5, Boolean.TRUE) != null) {
               throw new IllegalArgumentException("Duplicate CSV column: " + var5);
            }

            this.I1I11l11I1lIII11IIl11l1I.append(',').append(var5);
         }
      }

      private int IlIII1I1IIl1I1lIlII1I() {
         if (__avt == 23070) {
            return this.III11lIlll.size();
         } else {
            throw new IllegalStateException();
         }
      }

      private l1IIl11lI(StringBuilder var1) {
         this.I1I11l11I1lIII11IIl11l1I = var1;
      }
   }

   public static final class l1lll11l1l {
      private final int I1llll1I1I1l1llll;
      private final UUID IIIIIIII11l1l1llIllI1lI1;
      private final Deque<RotationRecorder.I1I1lI111lII1> I1lII11II1ll1IllI111 = new ArrayDeque<>();
      private float I1llII1II11I111lIllIlII11I1III;
      private float II1l1IlIlllIII1l1IlIII1I1ll1l;
      private float I11l1I1l1I;
      private float llll1Il1lll1l1l1IlI11lI1l1I1I;
      private float lIlI1IIIIlIIIlIIlIl;
      private float ll11l1IlIllI1I1Il1II;
      private float lI1II11l1I;
      private float I1II11ll1lIlIlI;
      private int l11I111l1IlIlIlll;
      private int lllIII1IIII1lIlIIlIIIll1lIl1II;
      private float II111Il111I1lI = 50.0F;
      private float II1I1l111lI11ll11Il1IIll1 = 50.0F;
      private float I11111I1ll1Il1IIII11I1lIll;
      private float IllIIllIIl1llI;
      private static final int __avt = 23070;

      private static int __aetherealVaultGate() {
         return 23070;
      }

      private boolean SkullItemFilter(LivingEntity var1) {
         if (__avt != 23070) {
            throw new IllegalStateException();
         } else {
            return var1 != null && this.I1llll1I1I1l1llll == var1.getId() && this.IIIIIIII11l1l1llIllI1lI1.equals(var1.getUuid());
         }
      }

      private l1lll11l1l(LivingEntity var1) {
         this.I1llll1I1I1l1llll = var1.getId();
         this.IIIIIIII11l1l1llIllI1lI1 = var1.getUuid();
      }

      private void IllI1l1l1(RotationRecorder.I1I1lI111lII1 var1) {
         if (__avt != 23070) {
            throw new IllegalStateException();
         }

         this.I1lII11II1ll1IllI111.addLast(var1);

         while (this.I1lII11II1ll1IllI111.size() > 64) {
            this.I1lII11II1ll1IllI111.removeFirst();
         }
      }
   }

   public static final class lI1IlIl1I11II111l11l implements RotationRecorder.I1lIIII1III1lIlIl1l {
      private final RotationRecorder.UserSearchApi II1111IIIllI;
      private final RotationRecorder.UserSearchApi l1lIl1Ill1ll1lI1llI1lI1Il1Il;
      private final float IIll1l1l1lI1;
      private final float ll1l1IlIIllI1lIIl1IIll1l1lll1l;
      private final RotationRecorder.UserSearchApi lll1Il11lIIlIIl;
      private final RotationRecorder.UserSearchApi lI1llIlI1III1111lllI1;
      private final RotationRecorder.IllI1l1l1 I111I11lI1I1lI111Il1llI;
      private static final int __avt = 23070;

      private static int __aetherealVaultGate() {
         return 23070;
      }

      public float Il1II1lIlll11II1111II1() {
         return this.IIll1l1l1lI1;
      }

      public void Ii1I11(
         RotationRecorder.UserSearchApi var1,
         RotationRecorder.UserSearchApi var2,
         float var3,
         float var4,
         RotationRecorder.UserSearchApi var5,
         RotationRecorder.UserSearchApi var6,
         RotationRecorder.IllI1l1l1 var7
      ) {
      }

      public RotationRecorder.IllI1l1l1 ll1I11I11I1lll() {
         return this.I111I11lI1I1lI111Il1llI;
      }

      private static void II1Il11l111II11IIl(RotationRecorder.l1IIl11lI var0) {
         if (__avt == 23070) {
            RotationRecorder.UserSearchApi.II1Il11l111II11IIl(var0, "player_pos");
            RotationRecorder.UserSearchApi.II1Il11l111II11IIl(var0, "player_eye");
            var0.l1lll11l1l("player_yaw", "player_pitch");
            RotationRecorder.UserSearchApi.II1Il11l111II11IIl(var0, "player_velocity");
            RotationRecorder.UserSearchApi.II1Il11l111II11IIl(var0, "player_prev_pos");
            RotationRecorder.IllI1l1l1.II1Il11l111II11IIl(var0, "player_bbox");
         } else {
            throw new IllegalStateException();
         }
      }

      public RotationRecorder.UserSearchApi lI1IlI111II111llI1l111() {
         return this.II1111IIIllI;
      }

      public float I1l11l1lI1l1I() {
         return this.ll1l1IlIIllI1lIIl1IIll1l1lll1l;
      }

      public RotationRecorder.UserSearchApi IlII1IlI1lIIIII1() {
         return this.lll1Il11lIIlIIl;
      }

      @Override
      public void II1Il11l111II11IIl(RotationRecorder.MojangApi var1) {
         if (__avt == 23070) {
            this.II1111IIIllI.II1Il11l111II11IIl(var1);
            this.l1lIl1Ill1ll1lI1llI1lI1Il1Il.II1Il11l111II11IIl(var1);
            var1.l1I1lI1I11(this.IIll1l1l1lI1, this.ll1l1IlIIllI1lIIl1IIll1l1lll1l);
            this.lll1Il11lIIlIIl.II1Il11l111II11IIl(var1);
            this.lI1llIlI1III1111lllI1.II1Il11l111II11IIl(var1);
            this.I111I11lI1I1lI111Il1llI.II1Il11l111II11IIl(var1);
         } else {
            throw new IllegalStateException();
         }
      }

      public RotationRecorder.UserSearchApi I1I1IIl11ll() {
         return this.lI1llIlI1III1111lllI1;
      }

      private lI1IlIl1I11II111l11l(
         RotationRecorder.UserSearchApi var1,
         RotationRecorder.UserSearchApi var2,
         float var3,
         float var4,
         RotationRecorder.UserSearchApi var5,
         RotationRecorder.UserSearchApi var6,
         RotationRecorder.IllI1l1l1 var7
      ) {
         this.II1111IIIllI = var1;
         this.l1lIl1Ill1ll1lI1llI1lI1Il1Il = var2;
         this.IIll1l1l1lI1 = var3;
         this.ll1l1IlIIllI1lIIl1IIll1l1lll1l = var4;
         this.lll1Il11lIIlIIl = var5;
         this.lI1llIlI1III1111lllI1 = var6;
         this.I111I11lI1I1lI111Il1llI = var7;
      }

      public RotationRecorder.UserSearchApi l1lIIIl11IIllI1() {
         return this.l1lIl1Ill1ll1lI1llI1lI1Il1Il;
      }

      @Override
      public boolean Il1lIll111111ll1l1l1lI1l1I1() {
         return this.II1111IIIllI.Il1lIll111111ll1l1l1lI1l1I1()
            && this.l1lIl1Ill1ll1lI1llI1lI1Il1Il.Il1lIll111111ll1l1l1lI1l1I1()
            && RotationRecorder.CloudAvatarApi(this.IIll1l1l1lI1, this.ll1l1IlIIllI1lIIl1IIll1l1lll1l)
            && this.lll1Il11lIIlIIl.Il1lIll111111ll1l1l1lI1l1I1()
            && this.lI1llIlI1III1111lllI1.Il1lIll111111ll1l1l1lI1l1I1()
            && this.I111I11lI1I1lI111Il1llI.Il1lIll111111ll1l1l1lI1l1I1();
      }
   }

   public static final class UserSearchApi implements RotationRecorder.I1lIIII1III1lIlIl1l {
      private final float Il1l11IllI1llIlI1llII11ll;
      private final float IlllIIl111llII1l1IIIl;
      private final float l1I111IIIIl11IlIllI11IllI;
      private static final int __avt = 23070;

      private static RotationRecorder.UserSearchApi IlIlII1l1lI1I1l1III1llllI1111(Vec3d var0) {
         if (__avt == 23070) {
            return new RotationRecorder.UserSearchApi((float)var0.x, (float)var0.y, (float)var0.z);
         } else {
            throw new IllegalStateException();
         }
      }

      private static int __aetherealVaultGate() {
         return 23070;
      }

      public float WeatherRenderer() {
         return this.Il1l11IllI1llIlI1llII11ll;
      }

      private UserSearchApi(float var1, float var2, float var3) {
         this.Il1l11IllI1llIlI1llII11ll = var1;
         this.IlllIIl111llII1l1IIIl = var2;
         this.l1I111IIIIl11IlIllI11IllI = var3;
      }

      public float WeatherPresets() {
         return this.IlllIIl111llII1l1IIIl;
      }

      @Override
      public boolean Il1lIll111111ll1l1l1lI1l1I1() {
         return RotationRecorder.CloudAvatarApi(this.Il1l11IllI1llIlI1llII11ll, this.IlllIIl111llII1l1IIIl, this.l1I111IIIIl11IlIllI11IllI);
      }

      @Override
      public void II1Il11l111II11IIl(RotationRecorder.MojangApi var1) {
         var1.l1I1lI1I11(this.Il1l11IllI1llIlI1llII11ll, this.IlllIIl111llII1l1IIIl, this.l1I111IIIIl11IlIllI11IllI);
      }

      private static void II1Il11l111II11IIl(RotationRecorder.l1IIl11lI var0, String var1) {
         if (__avt == 23070) {
            var0.l1lll11l1l(var1 + "_x", var1 + "_y", var1 + "_z");
         } else {
            throw new IllegalStateException();
         }
      }

      public float lIl111lll1llIlI() {
         return this.l1I111IIIIl11IlIllI11IllI;
      }
   }

   public static final class lIIIlI1III1 implements RotationRecorder.I1lIIII1III1lIlIl1l {
      private final boolean IIllI1I111I1llII1Il1I1l11lI1l1;
      private final boolean I11Il1I1I;
      private final boolean llIIIII11Il1l;
      private final boolean I1I1IlIIII1lIIlIIlIIII1;
      private final boolean Il1l1IIl1I;
      private final boolean lI1ll1I1l1;
      private final boolean llI1I1ll1lIlIII111I1lI;
      private static final int __avt = 23070;

      public boolean I1IlII1lI1I1lIl1I() {
         return this.llIIIII11Il1l;
      }

      public boolean II1llI1l1Illl1l1I() {
         return this.lI1ll1I1l1;
      }

      public boolean IlllIl1l1ll1llI1ll() {
         return this.llI1I1ll1lIlIII111I1lI;
      }

      private static void II1Il11l111II11IIl(RotationRecorder.l1IIl11lI var0) {
         if (__avt == 23070) {
            var0.l1lll11l1l(
               "input_forward_raw", "input_backward_raw", "input_left_raw", "input_right_raw", "input_jump_raw", "input_sneak_raw", "input_sprint_raw"
            );
         } else {
            throw new IllegalStateException();
         }
      }

      public boolean l1llIlIl11llII1l() {
         return this.I1I1IlIIII1lIIlIIlIIII1;
      }

      @Override
      public void II1Il11l111II11IIl(RotationRecorder.MojangApi var1) {
         var1.l1I1IlllIlI(
            this.IIllI1I111I1llII1Il1I1l11lI1l1,
            this.I11Il1I1I,
            this.llIIIII11Il1l,
            this.I1I1IlIIII1lIIlIIlIIII1,
            this.Il1l1IIl1I,
            this.lI1ll1I1l1,
            this.llI1I1ll1lIlIII111I1lI
         );
      }

      private static RotationRecorder.lIIIlI1III1 IllI1l1l1(PlayerInput var0) {
         if (__avt == 23070) {
            return new RotationRecorder.lIIIlI1III1(var0.forward(), var0.backward(), var0.left(), var0.right(), var0.jump(), var0.sneak(), var0.sprint());
         } else {
            throw new IllegalStateException();
         }
      }

      private lIIIlI1III1(boolean var1, boolean var2, boolean var3, boolean var4, boolean var5, boolean var6, boolean var7) {
         this.IIllI1I111I1llII1Il1I1l11lI1l1 = var1;
         this.I11Il1I1I = var2;
         this.llIIIII11Il1l = var3;
         this.I1I1IlIIII1lIIlIIlIIII1 = var4;
         this.Il1l1IIl1I = var5;
         this.lI1ll1I1l1 = var6;
         this.llI1I1ll1lIlIII111I1lI = var7;
      }

      public boolean IlIlIII11lIIII() {
         return this.Il1l1IIl1I;
      }

      @Override
      public boolean Il1lIll111111ll1l1l1lI1l1I1() {
         return true;
      }

      private static int __aetherealVaultGate() {
         return 23070;
      }

      public boolean IIIlII1l1IllII1() {
         return this.I11Il1I1I;
      }

      public boolean lIlIlIII11IIllll1l1lIlI() {
         return this.IIllI1I111I1llII1Il1I1l11lI1l1;
      }
   }

   public static final class lIIl11l111lIIl1ll implements RotationRecorder.I1lIIII1III1lIlIl1l {
      private final float IIIIl1l1lll11ll111II1IIl;
      private final float III1ll1I1lIlllI1;
      private final boolean lII1I1l1111lII11I11I1llIlll1l;
      private final boolean ll1lIllIIll1lIIIl111IIl1l1IIl;
      private static final int __avt = 23070;

      private static int __aetherealVaultGate() {
         return 23070;
      }

      public float Il1II111II() {
         return this.IIIIl1l1lll11ll111II1IIl;
      }

      public float II1I11IIl1ll1I1lIlllIIlllIl() {
         return this.III1ll1I1lIlllI1;
      }

      public boolean I1IllllII11I1IIlIl1IlllI1I1lI() {
         return this.ll1lIllIIll1lIIIl111IIl1l1IIl;
      }

      private lIIl11l111lIIl1ll(float var1, float var2, boolean var3, boolean var4) {
         this.IIIIl1l1lll11ll111II1IIl = var1;
         this.III1ll1I1lIlllI1 = var2;
         this.lII1I1l1111lII11I11I1llIlll1l = var3;
         this.ll1lIllIIll1lIIIl111IIl1l1IIl = var4;
      }

      private lI11l1lIlIlI1l II1Il11l111II11IIl(ItemStack var1, ll1lI111IIIIIIIlIl11I11II var2) {
         return null;
      }

      private static void II1Il11l111II11IIl(RotationRecorder.l1IIl11lI var0) {
         if (__avt == 23070) {
            var0.l1lll11l1l("attack_cooldown_progress", "ticks_since_last_attack_clamped", "state_on_ground", "did_attack_previous_tick");
         } else {
            throw new IllegalStateException();
         }
      }

      public boolean lIIIII111l1IlIl1lIlllll() {
         return this.lII1I1l1111lII11I11I1llIlll1l;
      }

      @Override
      public void II1Il11l111II11IIl(RotationRecorder.MojangApi var1) {
         if (__avt == 23070) {
            var1.l1I1lI1I11(this.IIIIl1l1lll11ll111II1IIl, this.III1ll1I1lIlllI1);
            var1.l1I1IlllIlI(this.lII1I1l1111lII11I11I1llIlll1l, this.ll1lIllIIll1lIIIl111IIl1l1IIl);
         } else {
            throw new IllegalStateException();
         }
      }

      @Override
      public boolean Il1lIll111111ll1l1l1lI1l1I1() {
         return RotationRecorder.CloudAvatarApi(this.IIIIl1l1lll11ll111II1IIl, this.III1ll1I1lIlllI1);
      }
   }

   public static final class lIIll1llIll11I11Il implements RotationRecorder.I1lIIII1III1lIlIl1l {
      private final boolean lI1Ill1I1Il11l1lIl1l1I1I1I1;
      private static final int __avt = 23070;

      public boolean lI1l1I1l1lII11llIIlIll11() {
         return this.lI1Ill1I1Il11l1lIl1l1I1I1I1;
      }

      private lIIll1llIll11I11Il(boolean var1) {
         this.lI1Ill1I1Il11l1lIl1l1I1I1I1 = var1;
      }

      private static void II1Il11l111II11IIl(RotationRecorder.l1IIl11lI var0) {
         if (__avt == 23070) {
            var0.l1lll11l1l("dirty_physics_flag");
         } else {
            throw new IllegalStateException();
         }
      }

      private static int __aetherealVaultGate() {
         return 23070;
      }

      @Override
      public void II1Il11l111II11IIl(RotationRecorder.MojangApi var1) {
         if (__avt == 23070) {
            var1.l1I1IlllIlI(this.lI1Ill1I1Il11l1lIl1l1I1I1I1);
         } else {
            throw new IllegalStateException();
         }
      }

      @Override
      public boolean Il1lIll111111ll1l1l1lI1l1I1() {
         return true;
      }
   }

   public static final class lIll1Il1lll111l11l1I1llllI implements RotationRecorder.I1lIIII1III1lIlIl1l {
      private final RotationRecorder.lI1IlIl1I11II111l11l I11Il1ll1l1l1lIlIl11l1;
      private final RotationRecorder.lIIIlI1III1 lII1Il1II1lIllIl11;
      private final RotationRecorder.IIIlll111l111 III1l1III1IIlIl1l1lll1llIIlll;
      private final RotationRecorder.I1l1llll1llIlIl1II11II Il11lI1111;
      private final RotationRecorder.NbtItemFilter IlI11IIlI1IIl111llII1I1Il1l1Il;
      private static final int __avt = 23070;

      public RotationRecorder.NbtItemFilter ll1l1l1I1111IlIIlIIllI() {
         return this.IlI11IIlI1IIl111llII1I1Il1l1Il;
      }

      public RotationRecorder.I1l1llll1llIlIl1II11II Il11l1lI111IIIIlll1lIl() {
         return this.Il11lI1111;
      }

      private RotationRecorder.lIll1Il1lll111l11l1I1llllI II1Il11l111II11IIl(PlayerInput var1, RotationRecorder.IlIlII1l1lI1I1l1III1llllI1111 var2) {
         if (__avt == 23070) {
            return new RotationRecorder.lIll1Il1lll111l11l1I1llllI(
               this.I11Il1ll1l1l1lIlIl11l1,
               RotationRecorder.lIIIlI1III1.IllI1l1l1(var1),
               this.III1l1III1IIlIl1l1lll1llIIlll.ConfigManager(var1.jump()),
               this.Il11lI1111,
               RotationRecorder.NbtItemFilter.II1Il11l111II11IIl(var2)
            );
         } else {
            throw new IllegalStateException();
         }
      }

      public RotationRecorder.lIIIlI1III1 IIl1l1l1ll1IIllII11I() {
         return this.lII1Il1II1lIllIl11;
      }

      @Override
      public void II1Il11l111II11IIl(RotationRecorder.MojangApi var1) {
         this.I11Il1ll1l1l1lIlIl11l1.II1Il11l111II11IIl(var1);
         this.lII1Il1II1lIllIl11.II1Il11l111II11IIl(var1);
         this.III1l1III1IIlIl1l1lll1llIIlll.II1Il11l111II11IIl(var1);
         this.Il11lI1111.II1Il11l111II11IIl(var1);
         this.IlI11IIlI1IIl111llII1I1Il1l1Il.II1Il11l111II11IIl(var1);
      }

      @Override
      public boolean Il1lIll111111ll1l1l1lI1l1I1() {
         return this.I11Il1ll1l1l1lIlIl11l1.Il1lIll111111ll1l1l1lI1l1I1()
            && this.III1l1III1IIlIl1l1lll1llIIlll.Il1lIll111111ll1l1l1lI1l1I1()
            && this.Il11lI1111.Il1lIll111111ll1l1l1lI1l1I1()
            && this.IlI11IIlI1IIl111llII1I1Il1l1Il.Il1lIll111111ll1l1l1lI1l1I1();
      }

      public RotationRecorder.lI1IlIl1I11II111l11l l111I1llI11lIlI() {
         return this.I11Il1ll1l1l1lIlIl11l1;
      }

      private lIll1Il1lll111l11l1I1llllI(
         RotationRecorder.lI1IlIl1I11II111l11l var1,
         RotationRecorder.lIIIlI1III1 var2,
         RotationRecorder.IIIlll111l111 var3,
         RotationRecorder.I1l1llll1llIlIl1II11II var4,
         RotationRecorder.NbtItemFilter var5
      ) {
         this.I11Il1ll1l1l1lIlIl11l1 = var1;
         this.lII1Il1II1lIllIl11 = var2;
         this.III1l1III1IIlIl1l1lll1llIIlll = var3;
         this.Il11lI1111 = var4;
         this.IlI11IIlI1IIl111llII1I1Il1l1Il = var5;
      }

      private static void II1Il11l111II11IIl(RotationRecorder.l1IIl11lI var0) {
         if (__avt == 23070) {
            RotationRecorder.lI1IlIl1I11II111l11l.II1Il11l111II11IIl(var0);
            RotationRecorder.lIIIlI1III1.II1Il11l111II11IIl(var0);
            RotationRecorder.IIIlll111l111.II1Il11l111II11IIl(var0);
            RotationRecorder.I1l1llll1llIlIl1II11II.II1Il11l111II11IIl(var0);
            RotationRecorder.NbtItemFilter.II1Il11l111II11IIl(var0);
         } else {
            throw new IllegalStateException();
         }
      }

      public RotationRecorder.IIIlll111l111 I1I11I1llII() {
         return this.III1l1III1IIlIl1l1lll1llIIlll;
      }

      private static int __aetherealVaultGate() {
         return 23070;
      }
   }

   public static final class FriendPreferences {
      private final long l1I1l1lI1Il;
      private final int IlIlIIlIll1lllIll1I11;
      private final int l1lIlII11l11llIIl;
      private final int I1Il11lllIIll1llI;
      private final int lI111lllll;
      private final int IlI1lll11II1lI1I;
      private final int IIl11IlIIllI11l11I;
      private final int II1111llI1;
      private static final int __avt = 0;

      private FriendPreferences(long var1, int var3, int var4, int var5, int var6, int var7, int var8, int var9) {
         this.l1I1l1lI1Il = var1;
         this.IlIlIIlIll1lllIll1I11 = var3;
         this.l1lIlII11l11llIIl = var4;
         this.I1Il11lllIIll1llI = var5;
         this.lI111lllll = var6;
         this.IlI1lll11II1lI1I = var7;
         this.IIl11IlIIllI11l11I = var8;
         this.II1111llI1 = var9;
      }

      private static int __aetherealVaultGate() {
         return 0;
      }
   }
}
