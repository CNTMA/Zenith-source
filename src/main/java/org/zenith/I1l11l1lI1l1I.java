package org.zenith;

import com.mojang.authlib.GameProfile;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.network.OtherClientPlayerEntity;
import net.minecraft.client.world.ClientWorld;
import net.minecraft.entity.Entity;
import net.minecraft.sound.SoundEvents;
import net.minecraft.util.math.MathHelper;
import net.minecraft.util.math.Vec3d;
import net.minecraft.world.explosion.Explosion;

public class I1l11l1lI1l1I extends OtherClientPlayerEntity {
   private static final int __avt = 23070;

   public boolean handleAttack(Entity attacker) {
      if (__avt == 23070) {
         this.animateDamage(this.IllI1l1l1(attacker));
         MinecraftClient var2 = MinecraftClient.getInstance();
         if (var2.player != null) {
            this.getEntityWorld()
               .playSound(
                  var2.player,
                  this.getX(),
                  this.getY(),
                  this.getZ(),
                  SoundEvents.ENTITY_PLAYER_HURT,
                  this.getSoundCategory(),
                  1.0F,
                  1.0F + (this.random.nextFloat() - this.random.nextFloat()) * 0.2F
               );
         }

         return false;
      } else {
         throw new IllegalStateException();
      }
   }

   public I1l11l1lI1l1I(ClientWorld var1, GameProfile var2) {
      super(var1, var2);
   }

   public void takeKnockback(double strength, double x, double z) {
   }

   private static int __aetherealVaultGate() {
      return 23070;
   }

   private float IllI1l1l1(Entity var1) {
      if (__avt == 23070) {
         if (var1 == null) {
            return 0.0F;
         }

         double var2 = var1.getX() - this.getX();
         double var4 = var1.getZ() - this.getZ();
         return (float)(MathHelper.atan2(var4, var2) * 180.0 / Math.PI - this.getYaw());
      } else {
         throw new IllegalStateException();
      }
   }

   public boolean isPushable() {
      return false;
   }

   public boolean isImmuneToExplosion(Explosion explosion) {
      return true;
   }

   public void setVelocityClient(Vec3d clientVelocity) {
   }
}
