package org.zenith.utility.mixin.entity;

import com.mojang.authlib.GameProfile;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.network.AbstractClientPlayerEntity;
import net.minecraft.client.network.OtherClientPlayerEntity;
import net.minecraft.client.world.ClientWorld;
import net.minecraft.util.math.Vec3d;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Unique;
import org.zenith.I11lI1Il11IllIlIl11I;
import org.zenith.l1l111I11I1I;

@Mixin(OtherClientPlayerEntity.class)
public class MixinOtherClientPlayerEntity extends AbstractClientPlayerEntity implements l1l111I11I1I {
   @Unique
   private double backUpX;
   @Unique
   private double backUpY;
   @Unique
   private double backUpZ;

   public MixinOtherClientPlayerEntity(ClientWorld var1, GameProfile var2) {
      super(var1, var2);
   }

   @Unique
   @Override
   public void zenithDLC$resolve() {
      this.backUpX = this.getX();
      this.backUpY = this.getY();
      this.backUpZ = this.getZ();
      Vec3d var1 = new Vec3d(
         ((I11lI1Il11IllIlIl11I)this).zenithDLC$getPrevServerX(),
         ((I11lI1Il11IllIlIl11I)this).zenithDLC$getPrevServerY(),
         ((I11lI1Il11IllIlIl11I)this).zenithDLC$getPrevServerZ()
      );
      Vec3d var2 = this.getEntityPos();
      if (MinecraftClient.getInstance().player.squaredDistanceTo(var1) > MinecraftClient.getInstance().player.squaredDistanceTo(var2)) {
         this.setPosition(var2.x, var2.y, var2.z);
      } else {
         this.setPosition(var1.x, var1.y, var1.z);
      }
   }

   @Unique
   @Override
   public void zenithDLC$releaseResolver() {
      if (this.backUpY != -999.0) {
         this.setPosition(this.backUpX, this.backUpY, this.backUpZ);
         this.backUpY = -999.0;
      }
   }
}
