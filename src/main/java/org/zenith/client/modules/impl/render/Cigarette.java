package org.zenith.client.modules.impl.render;

import java.lang.runtime.ObjectMethods;
import java.util.concurrent.ThreadLocalRandom;
import java.util.function.Consumer;
import net.fabricmc.fabric.api.client.event.lifecycle.v1.ClientTickEvents;
import net.fabricmc.fabric.api.client.event.lifecycle.v1.ClientTickEvents.EndTick;
import net.minecraft.client.network.AbstractClientPlayerEntity;
import net.minecraft.client.render.command.OrderedRenderCommandQueue;
import net.minecraft.client.render.item.HeldItemRenderer;
import net.minecraft.client.sound.PositionedSoundInstance;
import net.minecraft.client.util.math.MatrixStack;
import net.minecraft.particle.ParticleEffect;
import net.minecraft.particle.ParticleTypes;
import net.minecraft.sound.SoundEvent;
import net.minecraft.sound.SoundEvents;
import net.minecraft.util.Arm;
import net.minecraft.util.Hand;
import net.minecraft.util.math.MathHelper;
import net.minecraft.util.math.Vec3d;
import org.joml.Matrix4f;
import org.joml.Quaternionf;
import org.joml.Vector3f;
import org.zenith.I11lIIII1I11l11l11Il;
import org.zenith.ModuleInfo;
import org.zenith.ModuleCategory;
import org.zenith.NumberSetting;
import org.zenith.Module;
import org.zenith.BooleanSetting;
import org.zenith.ModeSetting;
import org.zenith.utility.mixin.accessors.HeldItemRendererAccessor;

@ModuleInfo(name = "Cigarette", category = ModuleCategory.RENDER, description = "module.cigarette.description")
public final class Cigarette extends Module {
   public static final Cigarette br = new Cigarette();
   private final ModeSetting pack = new ModeSetting(
      "module.cigarette.pack", "module.cigarette.pack.desc", "module.cigarette.pack.red", "module.cigarette.pack.blue", "module.cigarette.pack.black"
   );
   private final NumberSetting smoke = new NumberSetting("module.cigarette.smoke", 1.0F, 0.0F, 2.0F, 0.1F, "module.cigarette.smoke.desc", "x");
   private final NumberSetting burn = new NumberSetting(
      "module.cigarette.burn", 75.0F, 20.0F, 240.0F, 5.0F, "module.cigarette.burn.desc", "s"
   );
   private final BooleanSetting loop = new BooleanSetting("module.cigarette.loop", "module.cigarette.loop.desc", false);
   private final BooleanSetting sounds = new BooleanSetting("module.cigarette.sounds", "module.cigarette.sounds.desc", true);
   private Cigarette.l1I1IlllIlI bx = Cigarette.l1I1IlllIlI.bV;
   private long by;
   private float bz;
   private float bA;
   private float bB;
   private float bC = -1.0F;
   private float bD;
   private static final float bE = 5.9F;
   private static final float bF = 2.2F;
   private static final float bG = 1.5F;
   private static final Vector3f bH = new Vector3f(0.7321F, -0.4717F, -1.048F);
   private static final Vector3f bI = new Vector3f(0.3687F, 0.5407F, -0.7561F);
   private static final Cigarette.IllI1l1l1 bJ = Cigarette.IllI1l1l1.II1Il11l111II11IIl(0.62F, -1.35F, -0.8F, 0.0F, 0.0F, 0.0F);
   private static final Cigarette.IllI1l1l1 bK = Cigarette.IllI1l1l1.II1Il11l111II11IIl(-0.62F, -1.35F, -0.8F, 0.0F, 0.0F, 0.0F);
   private static final Cigarette.IllI1l1l1 bL = Cigarette.IllI1l1l1.II1Il11l111II11IIl(0.26F, -0.4F, -0.78F, -8.0F, 28.0F, -10.0F);
   private static final Cigarette.IllI1l1l1 bM = Cigarette.IllI1l1l1.II1Il11l111II11IIl(-0.3F, -0.42F, -0.56F, 10.0F, -25.0F, 40.0F);
   private static final Cigarette.IllI1l1l1 bN = Cigarette.IllI1l1l1.II1Il11l111II11IIl(0.0F, 0.0F, 0.0F, -25.0F, -35.0F, 25.0F);
   private static final Cigarette.IllI1l1l1 bO = Cigarette.IllI1l1l1.II1Il11l111II11IIl(0.0F, 0.0F, 0.0F, 35.0F, -25.0F, 15.0F);
   private static final Cigarette.IllI1l1l1 bP = Cigarette.IllI1l1l1.II1Il11l111II11IIl(0.0F, 0.0F, 0.0F, 12.0F, 38.0F, -4.0F);
   private static final Matrix4f bQ = new Matrix4f().translation(-0.015F, 0.105F, 0.0F).rotateY(-0.83775806F).rotateX(0.13962634F);
   private static final Matrix4f bR = new Matrix4f().translation(0.0412F, 0.044000003F, 0.0103F).rotateX((float) (-Math.PI / 2));
   private static final Matrix4f bS = new Matrix4f().translation(-0.01F, 0.045F, 0.0F).rotateY((float) (-Math.PI * 2.0 / 9.0));
   private static final int __avt = __aetherealVaultGate();

   private static void II1Il11l111II11IIl(HeldItemRenderer var0, MatrixStack var1, OrderedRenderCommandQueue var2, int var3, Arm var4, Cigarette.IllI1l1l1 var5) {
      if (!(var5.cb.y < -1.2F)) {
         float var6 = var4 == Arm.RIGHT ? 1.0F : -1.0F;
         var1.push();
         var1.translate(var5.cb.x, var5.cb.y, var5.cb.z);
         var1.multiply(var5.I1IlllIIl1I1lll1l11I11ll1l1l());
         var1.translate(-var6 * bH.x, -bH.y, -bH.z);
         ((HeldItemRendererAccessor)var0).zenith$renderArmHoldingItem(var1, var2, var3, 0.0F, 0.0F, var4);
         var1.pop();
      }
   }

   private void CloudSocial(float var1, float var2) {
      if (l11II1IIl1IIlIll1IIl(var2, var1, 0.05F)) {
         this.l1I1IlllIlI(SoundEvents.ITEM_BUNDLE_REMOVE_ONE, 0.8F, 0.35F);
      }

      if (l11II1IIl1IIlIll1IIl(var2, var1, 1.08F)) {
         this.l1I1IlllIlI(SoundEvents.ITEM_BOOK_PAGE_TURN, 1.7F, 0.45F);
      }

      if (l11II1IIl1IIlIll1IIl(var2, var1, 1.85F)) {
         this.l1I1IlllIlI(SoundEvents.ITEM_BUNDLE_REMOVE_ONE, 1.5F, 0.45F);
      }

      if (l11II1IIl1IIlIll1IIl(var2, var1, 2.5F)) {
         this.l1I1IlllIlI(SoundEvents.ITEM_BOOK_PAGE_TURN, 1.9F, 0.35F);
      }

      if (l11II1IIl1IIlIll1IIl(var2, var1, 3.5F)) {
         this.l1I1IlllIlI(SoundEvents.BLOCK_IRON_TRAPDOOR_OPEN, 2.0F, 0.22F);
      }

      if (l11II1IIl1IIlIll1IIl(var2, var1, 3.6F)) {
         this.l1I1IlllIlI(SoundEvents.ITEM_FLINTANDSTEEL_USE, 1.35F, 0.55F);
         Vec3d var3 = this.II1Il11l111II11IIl(this.l1IlI1lll(var1));

         for (int var4 = 0; var4 < 4; var4++) {
            this.II1Il11l111II11IIl(ParticleTypes.SMALL_FLAME, var3, 0.015, 0.01);
         }
      }

      if (l11II1IIl1IIlIll1IIl(var2, var1, 3.95F)) {
         this.l1I1IlllIlI(SoundEvents.ENTITY_PLAYER_BREATH, 0.85F, 0.55F);
         this.l1I1IlllIlI(SoundEvents.BLOCK_CAMPFIRE_CRACKLE, 1.9F, 0.18F);
      }

      if (l11II1IIl1IIlIll1IIl(var2, var1, 4.72F)) {
         this.l1I1IlllIlI(SoundEvents.BLOCK_IRON_TRAPDOOR_CLOSE, 2.0F, 0.22F);
         this.II1Il11l111II11IIl(ParticleTypes.SMOKE, this.II1Il11l111II11IIl(this.l1IlI1lll(4.6F)), 0.004, 0.01);
      }

      if (l11II1IIl1IIlIll1IIl(var2, var1, 5.4F)) {
         this.l1I1IlllIlI(SoundEvents.ENTITY_PLAYER_BREATH, 0.7F, 0.5F);
      }

      if (var1 > 4.0F) {
         this.ll11II1I1l1(var1);
      }

      if (var1 > 5.4F && var1 < 6.0F) {
         this.lI1IlII1I1IllllI();
      }

      if (var1 >= 5.9F) {
         this.II1Il11l111II11IIl(Cigarette.l1I1IlllIlI.bX);
      }
   }

   private void l1I1IlllIlI(SoundEvent var1, float var2, float var3) {
      if (this.sounds.isEnabled()) {
         GC.getSoundManager().play(PositionedSoundInstance.ui(var1, var2, var3));
      }
   }

   private Cigarette.IllI1l1l1 lIIIlI11llI1I1IIIIIlllI() {
      Matrix4f var1 = new Matrix4f(bS).translate(-0.010000001F, 0.094F, 0.0F);
      Vector3f var2 = bP.I1IlllIIl1I1lll1l11I11ll1l1l().transform(II1Il11l111II11IIl(var1));
      Vector3f var3 = II1Il11l111II11IIl(new Matrix4f(this.lIllI1IlIlIlII1I1(0.0F)).translate(0.0F, 0.0F, -0.15200001F));
      return new Cigarette.IllI1l1l1(var3.sub(var2), bP.cc, bP.cd, bP.ce);
   }

   private void lI1IlII1I1IllllI() {
      float var1 = this.smoke.IlIIl1IIl1IlI1IIl1Il1();
      if (!(var1 <= 0.0F) && GC.player != null) {
         Vec3d var2 = this.II1Il11l111II11IIl(new Vector3f(0.0F, -0.1F, -0.2F));
         Vec3d var3 = GC.player.getRotationVec(1.0F);
         ThreadLocalRandom var4 = ThreadLocalRandom.current();
         int var5 = Math.max(1, Math.round(2.5F * var1));

         for (int var6 = 0; var6 < var5; var6++) {
            double var7 = 0.035 + var4.nextDouble() * 0.03;
            GC.world
               .addParticleClient(
                  ParticleTypes.WHITE_SMOKE,
                  var2.x,
                  var2.y,
                  var2.z,
                  var3.x * var7 + var4.nextGaussian() * 0.01,
                  var3.y * var7 + 0.006 + var4.nextGaussian() * 0.006,
                  var3.z * var7 + var4.nextGaussian() * 0.01
               );
         }
      }
   }

   private Vec3d II1Il11l111II11IIl(Vector3f var1) {
      Vector3f var2 = new Vector3f(var1);
      if (this.Il11lIIIl1l111I111I()) {
         var2.x = -var2.x;
      }

      Vec3d var3 = GC.player.getEyePos();
      Vec3d var4 = GC.player.getRotationVec(1.0F);
      Vec3d var5 = var4.crossProduct(new Vec3d(0.0, 1.0, 0.0));
      var5 = var5.lengthSquared() < 1.0E-6 ? new Vec3d(1.0, 0.0, 0.0) : var5.normalize();
      Vec3d var6 = var5.crossProduct(var4).normalize();
      if (!GC.options.getPerspective().isFirstPerson()) {
         var2.y += 0.1F;
         var2.z -= 0.12F;
      }

      return var3.add(var5.multiply(var2.x)).add(var6.multiply(var2.y)).add(var4.multiply(-var2.z));
   }

   private float MovementPacketEvent(float var1) {
      return 110.0F * IIIl1llll1lIIlI1lIlII1l1lI1III((var1 - 1.05F) / 0.3F) * (1.0F - IIIl1llll1lIIlI1lIlII1l1lI1III((var1 - 2.4F) / 0.25F));
   }

   private Cigarette.IllI1l1l1 lIlII1lIlIllI1lIIl1IIIIll1l(float var1) {
      Vector3f var2 = II1Il11l111II11IIl(new Matrix4f(this.lIllI1IlIlIlII1I1(var1)).translate(0.0F, 0.0F, -0.03F));
      return II1Il11l111II11IIl(var2, bO, true);
   }

   private Matrix4f lII11l11I1lIl11II11II1Il1lll(float var1) {
      return new Matrix4f(this.ll1IlIIl1l1lI11lI111l(var1).lII1IlI1lII()).mul(bS);
   }

   private void II1Il11l111II11IIl(ParticleEffect var1, Vec3d var2, double var3, double var5) {
      ThreadLocalRandom var7 = ThreadLocalRandom.current();
      GC.world.addParticleClient(var1, var2.x, var2.y, var2.z, var7.nextGaussian() * var3, var5 + var7.nextDouble() * var5, var7.nextGaussian() * var3);
   }

   private void II1Il11l111II11IIl(HeldItemRenderer var1, MatrixStack var2, OrderedRenderCommandQueue var3, int var4, float var5) {
      boolean var6 = this.Il11lIIIl1l111I111I();
      Arm var7 = var6 ? Arm.LEFT : Arm.RIGHT;
      Cigarette.IllI1l1l1 var8 = this.ll1IlIIl1l1lI11lI111l(var5);
      Cigarette.IllI1l1l1 var9 = this.lII1llllIIIl111IllIlI(var5);
      II1Il11l111II11IIl(var1, var2, var3, var4, var7, var6 ? var8.l1lIl1I1ll11llI111l11l1lll() : var8);
      II1Il11l111II11IIl(var1, var2, var3, var4, var7.getOpposite(), var6 ? var9.l1lIl1I1ll11llI111l11l1lll() : var9);
      var2.push();
      if (var6) {
         var2.scale(-1.0F, 1.0F, 1.0F);
      }

      if (this.bx == Cigarette.l1I1IlllIlI.bW && var5 < 2.9F && var8.cb.y > -1.2F) {
         var2.push();
         var2.multiplyPositionMatrix(this.IlII1111lllIlllIlllII(var5));
         I11lIIII1I11l11l11Il.II1Il11l111II11IIl(var2, var3, var4, Math.max(0, this.pack.getIndex()), this.MovementPacketEvent(var5), var5 > 1.75F ? 1 : 0);
         var2.pop();
      }

      if (this.bx == Cigarette.l1I1IlllIlI.bW && var5 > 2.9F && var8.cb.y > -1.2F) {
         var2.push();
         var2.multiplyPositionMatrix(this.lII11l11I1lIl11II11II1Il1lll(var5));
         I11lIIII1I11l11l11Il.l1I1IlllIlI(var2, var3, var4, this.Illl1IlIlI1Il11ll11(var5), this.PostRenderTickEvent(var5), var5);
         var2.pop();
      }

      Matrix4f var10 = this.Il1II11111lIl1l1lllllllI11I(var5);
      if (var10 != null) {
         float var11 = this.bx == Cigarette.l1I1IlllIlI.bY ? 1.0F - IIIl1llll1lIIlI1lIlII1l1lI1III((var5 - 0.9F) / 0.5F) : 1.0F;
         if (var11 > 0.02F) {
            var2.push();
            var2.multiplyPositionMatrix(var10);
            I11lIIII1I11l11l11Il.II1Il11l111II11IIl(var2, var3, var4, 1.0F - this.bA, this.ll1l11l11l1llI1(var5), var11);
            var2.pop();
         }
      }

      var2.pop();
   }

   private float PostRenderTickEvent(float var1) {
      return IIIl1llll1lIIlI1lIlII1l1lI1III((var1 - 3.6F) / 0.08F) * (1.0F - IIIl1llll1lIIlI1lIlII1l1lI1III((var1 - 4.66F) / 0.05F));
   }

   private static Cigarette.IllI1l1l1 II1Il11l111II11IIl(Vector3f var0, Cigarette.IllI1l1l1 var1, boolean var2) {
      Vector3f var3 = new Vector3f(var0).sub(II1Il11l111II11IIl(var1, var2).mul(0.055F)).add(0.0F, -0.006F, 0.0F);
      return new Cigarette.IllI1l1l1(var3, var1.cc, var1.cd, var1.ce);
   }

   private float ll1l11l11l1llI1(float var1) {
      return switch (this.bx) {
         case bW -> var1 < 3.95F
            ? 0.0F
            : (var1 < 4.35F ? IIIl1llll1lIIlI1lIlII1l1lI1III((var1 - 3.95F) / 0.4F) : 1.0F - 0.55F * IIIl1llll1lIIlI1lIlII1l1lI1III((var1 - 4.4F) / 0.6F));
         case bX -> {
            float var2 = 0.45F + 0.05F * (float)Math.sin(var1 * 3.1F);
            if (this.bC < 0.0F) {
               yield var2;
            } else {
               float var3 = var1 - this.bC;
               yield var2 + 0.55F * IIIl1llll1lIIlI1lIlII1l1lI1III((var3 - 0.5F) / 0.5F) * (1.0F - IIIl1llll1lIIlI1lIlII1l1lI1III((var3 - 1.5F) / 0.5F));
            }
         }
         case bY -> var1 < 1.4F ? 0.45F * (1.0F - IIIl1llll1lIIlI1lIlII1l1lI1III((var1 - 0.8F) / 0.6F)) : 0.0F;
         default -> 0.0F;
      };
   }

   private void ll11II1I1l1(float var1) {
      float var2 = this.smoke.IlIIl1IIl1IlI1IIl1Il1();
      if (!(var2 <= 0.0F) && !(ThreadLocalRandom.current().nextFloat() > 0.55F * var2)) {
         Vec3d var3 = this.II1Il11l111II11IIl(this.IIllIll1Ill());
         ThreadLocalRandom var4 = ThreadLocalRandom.current();
         GC.world
            .addParticleClient(
               ParticleTypes.WHITE_SMOKE,
               var3.x,
               var3.y + 0.01,
               var3.z,
               (var4.nextDouble() - 0.5) * 0.006,
               0.012 + var4.nextDouble() * 0.01,
               (var4.nextDouble() - 0.5) * 0.006
            );
      }
   }

   private void CloudPresence(float var1, float var2) {
      float var3 = Math.max(0.0F, var1 - Math.max(0.0F, var2));
      boolean var4 = this.bC >= 0.0F;
      this.bA = this.bA + var3 / this.burn.IlIIl1IIl1IlI1IIl1Il1() * (var4 ? 2.6F : 1.0F);
      if (!var4 && var1 >= this.bB) {
         this.bC = var1;
         var4 = true;
      }

      if (var4) {
         float var5 = var1 - this.bC;
         float var6 = var2 - this.bC;
         if (l11II1IIl1IIlIll1IIl(var6, var5, 0.6F)) {
            this.l1I1IlllIlI(SoundEvents.ENTITY_PLAYER_BREATH, 0.85F + ThreadLocalRandom.current().nextFloat() * 0.1F, 0.5F);
            this.l1I1IlllIlI(SoundEvents.BLOCK_CAMPFIRE_CRACKLE, 1.9F, 0.14F);
         }

         if (l11II1IIl1IIlIll1IIl(var6, var5, 2.0F)) {
            this.l1I1IlllIlI(SoundEvents.ENTITY_PLAYER_BREATH, 0.68F, 0.45F);
         }

         if (var5 > 2.0F && var5 < 2.7F) {
            this.lI1IlII1I1IllllI();
         }

         if (var5 >= 2.8000002F) {
            this.bC = -1.0F;
            this.bB = var1 + 7.0F + ThreadLocalRandom.current().nextFloat() * 4.0F;
         }
      }

      this.ll11II1I1l1(var1);
      if (this.bA >= 1.0F) {
         this.II1Il11l111II11IIl(Cigarette.l1I1IlllIlI.bY);
      }
   }

   private Cigarette.IllI1l1l1 ll1IlIIl1l1lI11lI111l(float var1) {
      if (this.bx != Cigarette.l1I1IlllIlI.bW) {
         return bJ;
      }

      Cigarette.IllI1l1l1 var2 = bJ.II1Il11l111II11IIl(bL, IIIl1llll1lIIlI1lIlII1l1lI1III((var1 - 0.35F) / 0.6F));
      var2 = var2.IIIlll111l111(0.0F, 0.006F * l1I1IIl111Il1l1l(var1, 1.02F, 1.3F), 0.0F);
      var2 = var2.II1Il11l111II11IIl(new Cigarette.IllI1l1l1(var2.cb, var2.cc, var2.cd, var2.ce - 6.0F), l1I1IIl111Il1l1l(var1, 1.0F, 1.35F));
      if (var1 > 2.3F) {
         var2 = var2.II1Il11l111II11IIl(bJ, IIIl1llll1lIIlI1lIlII1l1lI1III((var1 - 2.3F) / 0.5F));
      }

      if (var1 > 2.95F) {
         Cigarette.IllI1l1l1 var3 = this.lIIIlI11llI1I1IIIIIlllI();
         float var4 = 0.0012F * (float)Math.sin(var1 * 31.0F);
         var2 = bJ.II1Il11l111II11IIl(var3, IIIl1llll1lIIlI1lIlII1l1lI1III((var1 - 2.95F) / 0.5F))
            .IIIlll111l111(var4, 0.004F * l1I1IIl111Il1l1l(var1, 3.48F, 3.62F), 0.0F);
         if (var1 > 4.85F) {
            var2 = var2.II1Il11l111II11IIl(bJ, IIIl1llll1lIIlI1lIlII1l1lI1III((var1 - 4.85F) / 0.5F));
         }
      }

      return var2;
   }

   private Matrix4f IlII1111lllIlllIlllII(float var1) {
      return new Matrix4f(this.ll1IlIIl1l1lI11lI111l(var1).lII1IlI1lII()).mul(bQ);
   }

   private static boolean l11II1IIl1IIlIll1IIl(float var0, float var1, float var2) {
      return var0 < var2 && var1 >= var2;
   }

   public static boolean II1Il11l111II11IIl(
      HeldItemRenderer var0, AbstractClientPlayerEntity var1, Hand var2, MatrixStack var3, OrderedRenderCommandQueue var4, int var5, Consumer<Float> var6
   ) {
      Cigarette var7 = br;
      if (var1 == GC.player && var7.bx != Cigarette.l1I1IlllIlI.bV && var7.bx != Cigarette.l1I1IlllIlI.bZ) {
         float var8 = var7.l11I1IllI1II1II();
         boolean var9 = var2 == Hand.MAIN_HAND;
         float var10 = var7.l1I1IlllIlI(var9, var8);
         if (var10 < 0.999F) {
            var6.accept(var10);
         }

         if (var9) {
            var7.II1Il11l111II11IIl(var0, var3, var4, var5, var8);
         }

         return true;
      } else {
         return false;
      }
   }

   private Matrix4f Il1II11111lIl1l1lllllllI11I(float var1) {
      switch (this.bx) {
         case bW:
            if (var1 < 1.75F) {
               return new Matrix4f(this.IlII1111lllIlllIlllII(var1)).mul(bR);
            } else {
               Matrix4f var7 = new Matrix4f(bL.lII1IlI1lII()).mul(bQ).mul(bR);
               Matrix4f var8 = new Matrix4f(this.lII1llllIIIl111IllIlI(1.75F).lII1IlI1lII()).invert().mul(var7);
               Matrix4f var9 = new Matrix4f(this.lII1llllIIIl111IllIlI(var1).lII1IlI1lII()).mul(var8);
               if (var1 < 2.55F) {
                  return var9;
               }

               return II1Il11l111II11IIl(var9, this.lIllI1IlIlIlII1I1(var1), IIIl1llll1lIIlI1lIlII1l1lI1III((var1 - 2.55F) / 0.3F));
            }
         case bX:
            return this.lIllI1IlIlIlII1I1(var1);
         case bY:
            if (var1 < 0.4F) {
               return this.lIllI1IlIlIlII1I1(var1);
            } else {
               Matrix4f var2 = new Matrix4f(this.lII1llllIIIl111IllIlI(0.4F).lII1IlI1lII()).invert().mul(this.lIllI1IlIlIlII1I1(0.4F));
               if (var1 < 0.8F) {
                  return new Matrix4f(this.lII1llllIIIl111IllIlI(var1).lII1IlI1lII()).mul(var2);
               }

               float var3 = var1 - 0.8F;
               Matrix4f var4 = new Matrix4f(this.lII1llllIIIl111IllIlI(0.8F).lII1IlI1lII()).mul(var2);
               Vector3f var5 = II1Il11l111II11IIl(var4);
               Vector3f var6 = new Vector3f(var5).add(0.18F * var3, 0.3F * var3 - 1.4F * var3 * var3, -1.1F * var3);
               return new Matrix4f().translation(var6).rotate(var4.getNormalizedRotation(new Quaternionf())).rotateX(var3 * 11.0F);
            }
         default:
            return null;
      }
   }

   private static Vector3f II1Il11l111II11IIl(Cigarette.IllI1l1l1 var0, boolean var1) {
      Vector3f var2 = new Vector3f(var1 ? -bI.x : bI.x, bI.y, bI.z);
      return var0.I1IlllIIl1I1lll1l11I11ll1l1l().transform(var2);
   }

   private static float l1I1IIl111Il1l1l(float var0, float var1, float var2) {
      return !(var0 <= var1) && !(var0 >= var2) ? (float)Math.sin((var0 - var1) / (var2 - var1) * Math.PI) : 0.0F;
   }

   private float l11I1IllI1II1II() {
      return (float)(System.nanoTime() - this.by) / 1.0E9F;
   }

   private Cigarette.IllI1l1l1 lII1llllIIIl111IllIlI(float var1) {
      switch (this.bx) {
         case bW:
            Cigarette.IllI1l1l1 var5 = this.lIIIl111ll111III();
            Cigarette.IllI1l1l1 var6 = bK.II1Il11l111II11IIl(var5, IIIl1llll1lIIlI1lIlII1l1lI1III((var1 - 1.1F) / 0.55F));
            if (var1 > 1.75F) {
               var6 = var6.IIIlll111l111(
                  0.0F, 0.135F * IIIl1llll1lIIlI1lIlII1l1lI1III((var1 - 1.75F) / 0.5F), 0.01F * IIIl1llll1lIIlI1lIlII1l1lI1III((var1 - 1.75F) / 0.5F)
               );
            }

            if (var1 > 2.25F) {
               var6 = var6.II1Il11l111II11IIl(this.lIlII1lIlIllI1lIIl1IIIIll1l(var1), IIIl1llll1lIIlI1lIlII1l1lI1III((var1 - 2.25F) / 0.6F));
            }

            if (var1 > 3.1F) {
               var6 = var6.II1Il11l111II11IIl(bK, IIIl1llll1lIIlI1lIlII1l1lI1III((var1 - 3.1F) / 0.5F));
            }

            return var6;
         case bX:
            if (this.bC < 0.0F) {
               return bK;
            }

            float var4 = var1 - this.bC;
            Cigarette.IllI1l1l1 var3 = bK.II1Il11l111II11IIl(this.lIlII1lIlIllI1lIIl1IIIIll1l(var1), IIIl1llll1lIIlI1lIlII1l1lI1III(var4 / 0.45F));
            return var3.II1Il11l111II11IIl(bK, IIIl1llll1lIIlI1lIlII1l1lI1III((var4 - 1.55F) / 0.55F));
         case bY:
            Cigarette.IllI1l1l1 var2 = bK.II1Il11l111II11IIl(this.lIlII1lIlIllI1lIIl1IIIIll1l(var1), IIIl1llll1lIIlI1lIlII1l1lI1III(var1 / 0.4F));
            if (var1 > 0.4F) {
               var2 = var2.II1Il11l111II11IIl(bM, IIIl1llll1lIIlI1lIlII1l1lI1III((var1 - 0.4F) / 0.4F));
            }

            if (var1 > 0.8F) {
               var2 = var2.IIIlll111l111(-0.03F * l1I1IIl111Il1l1l(var1, 0.78F, 0.95F), 0.02F * l1I1IIl111Il1l1l(var1, 0.78F, 0.95F), 0.0F)
                  .II1Il11l111II11IIl(bK, IIIl1llll1lIIlI1lIlII1l1lI1III((var1 - 0.85F) / 0.45F));
            }

            return var2;
         default:
            return bK;
      }
   }

   private void I1lll11Il1l1lIllIll(float var1, float var2) {
      if (var1 < 0.8F) {
         this.ll11II1I1l1(var1);
      }

      if (l11II1IIl1IIlIll1IIl(var2, var1, 0.8F)) {
         Vec3d var3 = this.II1Il11l111II11IIl(this.IIllIll1Ill());

         for (int var4 = 0; var4 < 5; var4++) {
            this.II1Il11l111II11IIl(ParticleTypes.SMALL_FLAME, var3, 0.03, 0.02);
         }
      }

      if (var1 >= 1.5F) {
         if (this.isEnabledRaw() && this.loop.isEnabled()) {
            this.II1Il11l111II11IIl(Cigarette.l1I1IlllIlI.bZ);
         } else {
            this.bx = Cigarette.l1I1IlllIlI.bV;
            if (this.isEnabledRaw()) {
               this.setToggled(false);
            }
         }
      }
   }

   private Vector3f onDisable(Matrix4f var1) {
      return null;
   }

   private float Illl1IlIlI1Il11ll11(float var1) {
      return 140.0F * IIIl1llll1lIIlI1lIlII1l1lI1III((var1 - 3.5F) / 0.08F) * (1.0F - IIIl1llll1lIIlI1lIlII1l1lI1III((var1 - 4.7F) / 0.08F));
   }

   private static float IIIl1llll1lIIlI1lIlII1l1lI1III(float var0) {
      float var1 = MathHelper.clamp(var0, 0.0F, 1.0F);
      return var1 * var1 * var1 * (var1 * (var1 * 6.0F - 15.0F) + 10.0F);
   }

   private Vector3f IIllIll1Ill() {
      Matrix4f var1 = this.Il1II11111lIl1l1lllllllI11I(this.l11I1IllI1II1II());
      if (var1 == null) {
         return new Vector3f(0.0F, -0.15F, -0.3F);
      }

      float var2 = 0.034F + 0.118F * Math.max(0.08F, 1.0F - this.bA);
      return II1Il11l111II11IIl(new Matrix4f(var1).translate(0.0F, 0.0F, -var2));
   }

   private static void l1IlI1lll() {
   }

   private Cigarette.IllI1l1l1 lIIIl111ll111III() {
      Matrix4f var1 = new Matrix4f(bL.lII1IlI1lII()).mul(bQ).mul(bR);
      return II1Il11l111II11IIl(II1Il11l111II11IIl(var1).add(0.0F, 0.012F, 0.0F), bN, true);
   }

   private boolean Il11lIIIl1l111I111I() {
      return GC.player != null && GC.player.getMainArm() == Arm.LEFT;
   }

   private Vector3f l1IlI1lll(float var1) {
      return II1Il11l111II11IIl(new Matrix4f(this.lII11l11I1lIl11II11II1Il1lll(var1)).translate(-0.010000001F, 0.107999995F, 0.0F));
   }

   public Cigarette.II1Il11l111II11IIl I1IlI11II1lIIIl() {
      float var1 = this.l11I1IllI1II1II();

      boolean var2 = switch (this.bx) {
         case bW -> var1 >= 2.85F;
         case bX -> true;
         case bY -> var1 < 0.4F;
         default -> false;
      };
      return var2 ? new Cigarette.II1Il11l111II11IIl(1.0F - this.bA, this.ll1l11l11l1llI1(var1)) : null;
   }

   @Override
   public void onEnable() {
      if (__avt == 23070) {
         super.onEnable();
         if (this.isEnabledRaw()) {
            if (this.bx == Cigarette.l1I1IlllIlI.bV || this.bx == Cigarette.l1I1IlllIlI.bZ) {
               this.II1Il11l111II11IIl(Cigarette.l1I1IlllIlI.bW);
            }
         }
      } else {
         throw new IllegalStateException();
      }
   }

   private float l1I1IlllIlI(boolean var1, float var2) {
      return switch (this.bx) {
         case bW -> IIIl1llll1lIIlI1lIlII1l1lI1III(var2 / 0.35F) * (1.0F - IIIl1llll1lIIlI1lIlII1l1lI1III((var2 - 5.35F) / 0.45F));
         case bX -> {
            if (!var1 && !(this.bC < 0.0F)) {
               float var3 = var2 - this.bC;
               yield IIIl1llll1lIIlI1lIlII1l1lI1III(var3 / 0.3F) * (1.0F - IIIl1llll1lIIlI1lIlII1l1lI1III((var3 - 1.8F) / 0.4F));
            } else {
               yield 0.0F;
            }
         }
         case bY -> var1 ? 0.0F : IIIl1llll1lIIlI1lIlII1l1lI1III(var2 / 0.3F) * (1.0F - IIIl1llll1lIIlI1lIlII1l1lI1III((var2 - 1.2F) / 0.3F));
         default -> 0.0F;
      };
   }

   private static int __aetherealVaultGate() {
      return 23070;
   }

   private static Matrix4f II1Il11l111II11IIl(Matrix4f var0, Matrix4f var1, float var2) {
      Vector3f var3 = II1Il11l111II11IIl(var0).lerp(II1Il11l111II11IIl(var1), var2);
      Quaternionf var4 = var0.getNormalizedRotation(new Quaternionf()).slerp(var1.getNormalizedRotation(new Quaternionf()), var2);
      return new Matrix4f().translation(var3).rotate(var4);
   }

   private static Vector3f II1Il11l111II11IIl(Matrix4f var0) {
      return var0.getTranslation(new Vector3f());
   }

   private Matrix4f lIllI1IlIlIlII1I1(float var1) {
      float var2 = 0.0015F * (float)Math.sin(var1 * 1.6F);
      float var3 = 0.0F;
      if (this.bx == Cigarette.l1I1IlllIlI.bX && this.bC >= 0.0F) {
         float var4 = var1 - this.bC;
         var3 = 0.004F * IIIl1llll1lIIlI1lIlII1l1lI1III((var4 - 0.5F) / 0.3F) * (1.0F - IIIl1llll1lIIlI1lIlII1l1lI1III((var4 - 1.4F) / 0.3F));
      }

      Vector3f var5 = new Vector3f(0.14F, -0.04F + var3 * 2.0F, -1.0F).normalize();
      return new Matrix4f().translation(0.03F, -0.115F + var2 + var3, -0.12F).rotate(new Quaternionf().rotationTo(new Vector3f(0.0F, 0.0F, -1.0F), var5));
   }

   private Cigarette() {
      ClientTickEvents.END_CLIENT_TICK.register((EndTick)var1 -> this.tick());
   }

   private void II1Il11l111II11IIl(Cigarette.l1I1IlllIlI var1) {
      this.bx = var1;
      this.by = System.nanoTime();
      this.bz = -1.0F;
      if (var1 == Cigarette.l1I1IlllIlI.bW) {
         this.bA = 0.0F;
      }

      if (var1 == Cigarette.l1I1IlllIlI.bX) {
         this.bC = -1.0F;
         this.bB = 3.5F + ThreadLocalRandom.current().nextFloat() * 3.0F;
         this.bD = 0.0F;
      }
   }

   private void tick() {
      if (GC.player == null || GC.world == null) {
         this.bx = Cigarette.l1I1IlllIlI.bV;
      } else if (this.bx != Cigarette.l1I1IlllIlI.bV) {
         float var1 = this.l11I1IllI1II1II();
         float var2 = this.bz;
         this.bz = var1;
         switch (this.bx) {
            case bW:
               this.CloudSocial(var1, var2);
               break;
            case bX:
               this.CloudPresence(var1, var2);
               break;
            case bY:
               this.I1lll11Il1l1lIllIll(var1, var2);
               break;
            case bZ:
               if (var1 > 1.5F) {
                  if (this.isEnabledRaw()) {
                     this.II1Il11l111II11IIl(Cigarette.l1I1IlllIlI.bW);
                  } else {
                     this.bx = Cigarette.l1I1IlllIlI.bV;
                  }
               }
         }
      }
   }

   @Override
   public void onDisable() {
      if (__avt != 23070) {
         throw new IllegalStateException();
      }

      super.onDisable();
      if (this.bx == Cigarette.l1I1IlllIlI.bW && this.l11I1IllI1II1II() < 2.85F) {
         this.bx = Cigarette.l1I1IlllIlI.bV;
      } else if (this.bx == Cigarette.l1I1IlllIlI.bW || this.bx == Cigarette.l1I1IlllIlI.bX) {
         this.II1Il11l111II11IIl(Cigarette.l1I1IlllIlI.bY);
      } else if (this.bx == Cigarette.l1I1IlllIlI.bZ) {
         this.bx = Cigarette.l1I1IlllIlI.bV;
      }
   }

   public static final class II1Il11l111II11IIl {
      private final float bT;
      private final float bU;
      private static final int __avt = 23070;

      public II1Il11l111II11IIl(float var1, float var2) {
         this.bT = var1;
         this.bU = var2;
      }

      public float l1Illl1l1IIl() {
         return this.bU;
      }

      private static int __aetherealVaultGate() {
         return 23070;
      }

      @Override
      public final String toString() {
         return "II1Il11l111II11IIl[" + "paper=" + this.bT + ", " + "ember=" + this.bU + "]";
      }

      public float lII1llII1III1() {
         return this.bT;
      }

      @Override
      public final int hashCode() {
         return java.util.Objects.hash(this.bT, this.bU);
      }
   }

   public static final class IllI1l1l1 {
      private final Vector3f cb;
      private final float cc;
      private final float cd;
      private final float ce;
      private static final int __avt = 23070;

      static Cigarette.IllI1l1l1 II1Il11l111II11IIl(float var0, float var1, float var2, float var3, float var4, float var5) {
         if (__avt == 23070) {
            return new Cigarette.IllI1l1l1(new Vector3f(var0, var1, var2), var3, var4, var5);
         } else {
            throw new IllegalStateException();
         }
      }

      Cigarette.IllI1l1l1 l1lIl1I1ll11llI111l11l1lll() {
         return new Cigarette.IllI1l1l1(new Vector3f(-this.cb.x, this.cb.y, this.cb.z), this.cc, -this.cd, -this.ce);
      }

      public float l11lIIlIIllIllIl() {
         return this.ce;
      }

      Quaternionf I1IlllIIl1I1lll1l11I11ll1l1l() {
         return new Quaternionf().rotationYXZ(this.cd * (float) (Math.PI / 180.0), this.cc * (float) (Math.PI / 180.0), this.ce * (float) (Math.PI / 180.0));
      }

      Cigarette.IllI1l1l1 II1Il11l111II11IIl(Cigarette.IllI1l1l1 var1, float var2) {
         if (__avt == 23070) {
            return new Cigarette.IllI1l1l1(
               new Vector3f(this.cb).lerp(var1.cb, var2),
               MathHelper.lerp(var2, this.cc, var1.cc),
               MathHelper.lerp(var2, this.cd, var1.cd),
               MathHelper.lerp(var2, this.ce, var1.ce)
            );
         } else {
            throw new IllegalStateException();
         }
      }

      public Vector3f l11IlI11llI1l1l1I1lIIlIl1III() {
         return this.cb;
      }

      Cigarette.IllI1l1l1 IIIlll111l111(float var1, float var2, float var3) {
         return new Cigarette.IllI1l1l1(new Vector3f(this.cb).add(var1, var2, var3), this.cc, this.cd, this.ce);
      }

      public float I1l11l1lI1l1I() {
         return this.cc;
      }

      private IllI1l1l1(Vector3f var1, float var2, float var3, float var4) {
         this.cb = var1;
         this.cc = var2;
         this.cd = var3;
         this.ce = var4;
      }

      private static int __aetherealVaultGate() {
         return 23070;
      }

      public float Il1II1lIlll11II1111II1() {
         return this.cd;
      }

      Matrix4f lII1IlI1lII() {
         return new Matrix4f().translation(this.cb).rotate(this.I1IlllIIl1I1lll1l11I11ll1l1l());
      }
   }

   enum l1I1IlllIlI {
      bV,
      bW,
      bX,
      bY,
      bZ;

      private static final int __avt = __aetherealVaultGate();

      private static int __aetherealVaultGate() {
         return 23070;
      }
   }
}
