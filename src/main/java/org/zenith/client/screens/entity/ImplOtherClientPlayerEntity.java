package org.zenith.client.screens.entity;

import com.mojang.authlib.GameProfile;
import net.minecraft.client.network.OtherClientPlayerEntity;
import net.minecraft.client.world.ClientWorld;
import net.minecraft.entity.Entity;

public class ImplOtherClientPlayerEntity extends OtherClientPlayerEntity {
   private static final int __avt = 23070;

   private static int __aetherealVaultGate() {
      return 23070;
   }

   public boolean canHit() {
      if (__avt == 23070) {
         return false;
      } else {
         throw new IllegalStateException();
      }
   }

   public boolean canBeHitByProjectile() {
      return false;
   }

   public void pushAwayFrom(Entity entity) {
   }

   public boolean isPushable() {
      return false;
   }

   protected void pushAway(Entity entity) {
   }

   public boolean isAttackable() {
      if (__avt == 23070) {
         return false;
      } else {
         throw new IllegalStateException();
      }
   }

   public ImplOtherClientPlayerEntity(ClientWorld var1, GameProfile var2) {
      super(var1, var2);
   }
}
