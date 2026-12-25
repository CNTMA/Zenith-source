package org.zenith.base.figura.lua.api.entity;

import net.minecraft.class_1299;
import net.minecraft.class_1306;
import net.minecraft.class_1309;
import net.minecraft.class_3483;
import net.minecraft.class_3532;
import org.zenith.base.figura.lua.LuaWhitelist;
import org.zenith.base.figura.lua.api.world.ItemStackAPI;
import org.zenith.base.figura.lua.docs.LuaTypeDoc;

@LuaWhitelist
@LuaTypeDoc(name = "LivingEntityAPI", value = "living_entity")
public class LivingEntityAPI<T extends class_1309> extends EntityAPI<T> {
   public LivingEntityAPI(T entity) {
      super(entity);
   }

   @LuaWhitelist
   public double getBodyYaw(Float delta) {
      this.checkEntity();
      float d = delta == null ? 1.0F : delta;
      return class_3532.method_16439(d, this.entity.field_6220, this.entity.field_6283);
   }

   @LuaWhitelist
   public ItemStackAPI getHeldItem(boolean offhand) {
      this.checkEntity();
      return ItemStackAPI.verify(offhand ? this.entity.method_6079() : this.entity.method_6047());
   }

   @LuaWhitelist
   public ItemStackAPI getActiveItem() {
      this.checkEntity();
      return ItemStackAPI.verify(this.entity.method_6030());
   }

   @LuaWhitelist
   public int getActiveItemTime() {
      this.checkEntity();
      return this.entity.method_6048();
   }

   @LuaWhitelist
   public float getHealth() {
      this.checkEntity();
      return this.entity.method_6032();
   }

   @LuaWhitelist
   public float getMaxHealth() {
      this.checkEntity();
      return this.entity.method_6063();
   }

   @LuaWhitelist
   public float getArmor() {
      this.checkEntity();
      return this.entity.method_6096();
   }

   @LuaWhitelist
   public float getDeathTime() {
      this.checkEntity();
      return this.entity.field_6213;
   }

   @LuaWhitelist
   public int getArrowCount() {
      this.checkEntity();
      return this.entity.method_6022();
   }

   @LuaWhitelist
   public int getStingerCount() {
      this.checkEntity();
      return this.entity.method_21753();
   }

   @LuaWhitelist
   public boolean isLeftHanded() {
      this.checkEntity();
      return this.entity.method_6068() == class_1306.field_6182;
   }

   @LuaWhitelist
   public boolean isUsingItem() {
      this.checkEntity();
      return this.entity.method_6115();
   }

   @LuaWhitelist
   public String getActiveHand() {
      this.checkEntity();
      return this.entity.method_6058().name();
   }

   @LuaWhitelist
   public boolean isClimbing() {
      this.checkEntity();
      return this.entity.method_6101();
   }

   @LuaWhitelist
   public int getSwingTime() {
      this.checkEntity();
      return this.entity.field_6279;
   }

   @LuaWhitelist
   public boolean isSwingingArm() {
      this.checkEntity();
      return this.entity.field_6252;
   }

   @LuaWhitelist
   public String getSwingArm() {
      this.checkEntity();
      return this.entity.field_6252 ? this.entity.field_6266.name() : null;
   }

   @LuaWhitelist
   public int getSwingDuration() {
      return 6;
   }

   @LuaWhitelist
   public float getAbsorptionAmount() {
      this.checkEntity();
      return this.entity.method_6067();
   }

   @LuaWhitelist
   public boolean isGliding() {
      this.checkEntity();
      return this.entity.method_6128();
   }

   @LuaWhitelist
   public boolean isBlocking() {
      this.checkEntity();
      return this.entity.method_6039();
   }

   @LuaWhitelist
   public boolean isVisuallySwimming() {
      this.checkEntity();
      return this.entity.method_20232();
   }

   @LuaWhitelist
   public boolean riptideSpinning() {
      this.checkEntity();
      return this.entity.method_6123();
   }

   @LuaWhitelist
   public boolean isSensitiveToWater() {
      this.checkEntity();
      return this.entity.method_29503();
   }

   @LuaWhitelist
   public String getEntityCategory() {
      this.checkEntity();
      class_1299<?> type = this.entity.method_5864();
      if (type.method_20210(class_3483.field_48289)) {
         return "ARTHROPOD";
      } else if (type.method_20210(class_3483.field_46232)) {
         return "UNDEAD";
      } else if (type.method_20210(class_3483.field_48288)) {
         return "WATER";
      } else {
         return type.method_20210(class_3483.field_48287) ? "ILLAGER" : "UNDEFINED";
      }
   }

   @Override
   public String toString() {
      return this.getType() + " (LivingEntity)";
   }
}
