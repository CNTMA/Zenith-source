package org.zenith.base.bot.world;

import com.mojang.authlib.GameProfile;
import net.minecraft.client.network.PlayerListEntry;
import net.minecraft.entity.damage.DamageSource;
import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.network.packet.s2c.play.EntitySpawnS2CPacket;
import net.minecraft.util.math.Vec3d;
import net.minecraft.world.GameMode;
import org.jetbrains.annotations.Nullable;
import org.zenith.base.bot.net.BotPlayHandler;

public class BotRemotePlayer extends PlayerEntity {
   private final BotPlayHandler networkHandler;
   private Vec3d velocityClient = Vec3d.ZERO;
   private int velocityLerpDivisor;
   private static final int __avt = 23070;

   @Nullable
   private GameMode getListedGameMode() {
      if (__avt == 23070) {
         PlayerListEntry var1 = this.networkHandler.getPlayerListEntry(this.getUuid());
         return var1 == null ? null : var1.getGameMode();
      } else {
         throw new IllegalStateException();
      }
   }

   public boolean isSpectator() {
      if (__avt == 23070) {
         return this.getListedGameMode() == GameMode.SPECTATOR;
      } else {
         throw new IllegalStateException();
      }
   }

   public void onSpawnPacket(EntitySpawnS2CPacket packet) {
      super.onSpawnPacket(packet);
      this.resetPosition();
   }

   public void tickMovement() {
      if (this.isInterpolating()) {
         this.getInterpolator().tick();
      }

      if (this.headTrackingIncrements > 0) {
         this.lerpHeadYaw(this.headTrackingIncrements, this.serverHeadYaw);
         this.headTrackingIncrements--;
      }

      if (this.velocityLerpDivisor > 0) {
         this.addVelocityInternal(
            new Vec3d(
               (this.velocityClient.x - this.getVelocity().x) / this.velocityLerpDivisor,
               (this.velocityClient.y - this.getVelocity().y) / this.velocityLerpDivisor,
               (this.velocityClient.z - this.getVelocity().z) / this.velocityLerpDivisor
            )
         );
         this.velocityLerpDivisor--;
      }

      this.tickHandSwing();
      this.tickCramming();
   }

   public boolean isCreative() {
      return this.getListedGameMode() == GameMode.CREATIVE;
   }

   public void setVelocityClient(Vec3d velocityClient) {
      this.velocityClient = velocityClient;
      this.velocityLerpDivisor = this.getType().getTrackTickInterval() + 1;
   }

   protected void updatePose() {
   }

   private static int __aetherealVaultGate() {
      return 23070;
   }

   public boolean clientDamage(DamageSource source) {
      return true;
   }

   public BotRemotePlayer(BotWorld var1, BotPlayHandler var2, GameProfile var3) {
      super(var1, var3);
      this.networkHandler = var2;
      this.noClip = true;
   }

   public GameMode getGameMode() {
      GameMode var1 = this.getListedGameMode();
      return var1 != null ? var1 : GameMode.SURVIVAL;
   }

   public void tick() {
      super.tick();
      this.updateLimbs(false);
   }
}
