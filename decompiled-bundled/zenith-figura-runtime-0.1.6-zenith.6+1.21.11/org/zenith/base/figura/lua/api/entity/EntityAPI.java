package org.zenith.base.figura.lua.api.entity;

import java.util.ArrayList;
import java.util.List;
import java.util.UUID;
import net.minecraft.class_11362;
import net.minecraft.class_1297;
import net.minecraft.class_1304;
import net.minecraft.class_1309;
import net.minecraft.class_1657;
import net.minecraft.class_1675;
import net.minecraft.class_2338;
import net.minecraft.class_238;
import net.minecraft.class_239;
import net.minecraft.class_243;
import net.minecraft.class_310;
import net.minecraft.class_3532;
import net.minecraft.class_3965;
import net.minecraft.class_3966;
import net.minecraft.class_4048;
import net.minecraft.class_7923;
import net.minecraft.class_8942;
import org.luaj.vm2.LuaTable;
import org.luaj.vm2.LuaValue;
import org.zenith.base.figura.avatar.Avatar;
import org.zenith.base.figura.avatar.AvatarManager;
import org.zenith.base.figura.lua.LuaWhitelist;
import org.zenith.base.figura.lua.NbtToLua;
import org.zenith.base.figura.lua.ReadOnlyLuaTable;
import org.zenith.base.figura.lua.api.world.BlockStateAPI;
import org.zenith.base.figura.lua.api.world.ItemStackAPI;
import org.zenith.base.figura.lua.docs.LuaTypeDoc;
import org.zenith.base.figura.math.vector.FiguraVec2;
import org.zenith.base.figura.math.vector.FiguraVec3;

@LuaWhitelist
@LuaTypeDoc(name = "EntityAPI", value = "entity")
public class EntityAPI<T extends class_1297> {
   protected final UUID entityUUID;
   protected T entity;

   public EntityAPI(T entity) {
      this.entity = entity;
      this.entityUUID = entity.method_5667();
   }

   public static EntityAPI<?> wrap(class_1297 entity) {
      if (entity instanceof class_1657 player) {
         return new PlayerAPI(player);
      } else if (entity instanceof class_1309 living) {
         return new LivingEntityAPI<>(living);
      } else {
         return entity == null ? null : new EntityAPI<>(entity);
      }
   }

   protected boolean checkEntity() {
      if (!this.entity.method_31481()) {
         return true;
      }

      if (class_310.method_1551().field_1687 != null) {
         for (class_1657 player : class_310.method_1551().field_1687.method_18456()) {
            if (player.method_5667().equals(this.entityUUID)) {
               this.entity = (T)player;
               return true;
            }
         }
      }

      return false;
   }

   public T getEntity() {
      return this.entity;
   }

   @LuaWhitelist
   public boolean isLoaded() {
      return this.checkEntity();
   }

   @LuaWhitelist
   public FiguraVec3 getPos(Float delta) {
      this.checkEntity();
      return FiguraVec3.fromVec3(this.entity.method_30950(delta == null ? 1.0F : delta));
   }

   @LuaWhitelist
   public FiguraVec2 getRot(Float delta) {
      this.checkEntity();
      float d = delta == null ? 1.0F : delta;
      return FiguraVec2.of(
         class_3532.method_16439(d, this.entity.field_6004, this.entity.method_36455()),
         class_3532.method_16439(d, this.entity.field_5982, this.entity.method_36454())
      );
   }

   @LuaWhitelist
   public String getUUID() {
      return this.entityUUID.toString();
   }

   @LuaWhitelist
   public String getType() {
      this.checkEntity();
      return class_7923.field_41177.method_10221(this.entity.method_5864()).toString();
   }

   @LuaWhitelist
   public FiguraVec3 getVelocity() {
      this.checkEntity();
      return FiguraVec3.of(
         this.entity.method_23317() - this.entity.field_6038,
         this.entity.method_23318() - this.entity.field_5971,
         this.entity.method_23321() - this.entity.field_5989
      );
   }

   @LuaWhitelist
   public FiguraVec3 getLookDir() {
      this.checkEntity();
      return FiguraVec3.fromVec3(this.entity.method_5720());
   }

   @LuaWhitelist
   public String getPose() {
      this.checkEntity();
      return this.entity.method_18376().toString();
   }

   @LuaWhitelist
   public EntityAPI<?> getVehicle() {
      this.checkEntity();
      return wrap(this.entity.method_5854());
   }

   @LuaWhitelist
   public boolean isOnGround() {
      this.checkEntity();
      return this.entity.method_24828();
   }

   @LuaWhitelist
   public float getEyeHeight() {
      this.checkEntity();
      return this.entity.method_18381(this.entity.method_18376());
   }

   @LuaWhitelist
   public String getName() {
      this.checkEntity();
      return this.entity.method_5477().getString();
   }

   @LuaWhitelist
   public boolean isWet() {
      this.checkEntity();
      return this.entity.method_5721();
   }

   @LuaWhitelist
   public boolean isInWater() {
      this.checkEntity();
      return this.entity.method_5799();
   }

   @LuaWhitelist
   public boolean isUnderwater() {
      this.checkEntity();
      return this.entity.method_5869();
   }

   @LuaWhitelist
   public boolean isInLava() {
      this.checkEntity();
      return this.entity.method_5771();
   }

   @LuaWhitelist
   public boolean isSprinting() {
      this.checkEntity();
      return this.entity.method_5624();
   }

   @LuaWhitelist
   public boolean isCrouching() {
      this.checkEntity();
      return this.entity.method_18276();
   }

   @LuaWhitelist
   public boolean isGlowing() {
      this.checkEntity();
      return this.entity.method_5851();
   }

   @LuaWhitelist
   public boolean isInvisible() {
      this.checkEntity();
      return this.entity.method_5767();
   }

   @LuaWhitelist
   public boolean isAlive() {
      this.checkEntity();
      return this.entity.method_5805();
   }

   @LuaWhitelist
   public boolean isOnFire() {
      this.checkEntity();
      return this.entity.method_5862();
   }

   @LuaWhitelist
   public boolean hasAvatar() {
      this.checkEntity();
      return AvatarManager.getAvatar(this.entity) != null;
   }

   @LuaWhitelist
   public boolean isInRain() {
      this.checkEntity();
      if (this.entity.method_73183() == null) {
         return false;
      }

      class_2338 pos = this.entity.method_24515();
      return this.entity.method_73183().method_8520(pos)
         || this.entity
            .method_73183()
            .method_8520(class_2338.method_49637(this.entity.method_23317(), this.entity.method_5829().field_1325, this.entity.method_23321()));
   }

   @LuaWhitelist
   public FiguraVec3 getBoundingBox() {
      this.checkEntity();
      class_4048 dimensions = this.entity.method_18377(this.entity.method_18376());
      return FiguraVec3.of(dimensions.comp_2185(), dimensions.comp_2186(), dimensions.comp_2185());
   }

   @LuaWhitelist
   public ItemStackAPI getItem(int index) {
      this.checkEntity();
      if (this.entity instanceof class_1309 living && index >= 1) {
         int current = 1;

         for (class_1304 slot : class_1304.values()) {
            if (current++ == index) {
               return ItemStackAPI.verify(living.method_6118(slot));
            }
         }

         return null;
      } else {
         return null;
      }
   }

   @LuaWhitelist
   public LuaTable getNbt() {
      this.checkEntity();
      class_11362 view = class_11362.method_71459(class_8942.field_60348, this.entity.method_56673());
      this.entity.method_5647(view);
      return (LuaTable)NbtToLua.convert(view.method_71475());
   }

   @LuaWhitelist
   public Object[] getTargetedBlock(boolean ignoreLiquids, Double distance) {
      this.checkEntity();
      double reach = Math.max(-20.0, Math.min(distance == null ? 20.0 : distance, 20.0));
      if (this.entity.method_5745(reach, 1.0F, !ignoreLiquids) instanceof class_3965 blockHit && this.entity.method_73183() != null) {
         class_2338 pos = blockHit.method_17777();
         return new Object[]{
            new BlockStateAPI(this.entity.method_73183().method_8320(pos), pos),
            FiguraVec3.fromVec3(blockHit.method_17784()),
            blockHit.method_17780().method_15434()
         };
      } else {
         return null;
      }
   }

   @LuaWhitelist
   public Object[] getTargetedEntity(Double distance) {
      this.checkEntity();
      double reach = Math.max(0.0, Math.min(distance == null ? 20.0 : distance, 20.0));
      class_243 start = this.entity.method_5836(1.0F);
      class_239 blockHit = this.entity.method_5745(reach, 1.0F, false);
      double squaredDistance = blockHit.method_17784().method_1025(start);
      class_243 direction = this.entity.method_5828(1.0F);
      class_243 end = start.method_1019(direction.method_1021(reach));
      class_238 box = this.entity.method_5829().method_18804(direction.method_1021(reach)).method_1014(1.0);
      class_3966 hit = class_1675.method_18075(this.entity, start, end, box, candidate -> candidate != this.entity, squaredDistance);
      return hit == null ? null : new Object[]{wrap(hit.method_17782()), FiguraVec3.fromVec3(hit.method_17784())};
   }

   @LuaWhitelist
   public List<EntityAPI<?>> getPassengers() {
      List<EntityAPI<?>> result = new ArrayList<>();
      this.entity.method_5685().forEach(value -> result.add(wrap(value)));
      return result;
   }

   @LuaWhitelist
   public EntityAPI<?> getControllingPassenger() {
      this.checkEntity();
      return wrap(this.entity.method_5642());
   }

   @LuaWhitelist
   public EntityAPI<?> getControlledVehicle() {
      this.checkEntity();
      return wrap(this.entity.method_49694());
   }

   @LuaWhitelist
   public EntityAPI<?> getNearestEntity(String type, Double radius) {
      return null;
   }

   @LuaWhitelist
   public boolean isLiving() {
      return this.entity instanceof class_1309;
   }

   @LuaWhitelist
   public boolean isPlayer() {
      return this.entity instanceof class_1657;
   }

   @LuaWhitelist
   public int getFrozenTicks() {
      this.checkEntity();
      return this.entity.method_32312();
   }

   @LuaWhitelist
   public int getMaxAir() {
      this.checkEntity();
      return this.entity.method_5748();
   }

   @LuaWhitelist
   public String getDimensionName() {
      this.checkEntity();
      return this.entity.method_73183() == null ? "minecraft:overworld" : this.entity.method_73183().method_27983().method_29177().toString();
   }

   @LuaWhitelist
   public double getEyeY() {
      this.checkEntity();
      return this.entity.method_23320();
   }

   @LuaWhitelist
   public boolean isSilent() {
      this.checkEntity();
      return this.entity.method_5701();
   }

   @LuaWhitelist
   public boolean isSneaking() {
      this.checkEntity();
      return this.entity.method_18276() || this.entity.method_5715();
   }

   @LuaWhitelist
   public boolean isMoving(boolean ignoreY) {
      this.checkEntity();
      return this.entity.method_23317() != this.entity.field_6038
         || !ignoreY && this.entity.method_23318() != this.entity.field_5971
         || this.entity.method_23321() != this.entity.field_5989;
   }

   @LuaWhitelist
   public boolean isFalling() {
      this.checkEntity();
      return !this.entity.method_24828() && this.entity.method_23318() < this.entity.field_5971;
   }

   @LuaWhitelist
   public int getPermissionLevel() {
      return 2;
   }

   @LuaWhitelist
   public boolean hasContainer() {
      return false;
   }

   @LuaWhitelist
   public boolean hasInventory() {
      return this.entity instanceof class_1657;
   }

   @LuaWhitelist
   public LuaValue getVariable(String key) {
      this.checkEntity();
      Avatar avatar = AvatarManager.getAvatar(this.entity);
      LuaTable table = avatar != null && avatar.luaRuntime != null && avatar.luaRuntime.avatar_meta != null
         ? avatar.luaRuntime.avatar_meta.storedStuff
         : new LuaTable();
      LuaTable var4 = new ReadOnlyLuaTable(table);
      return (LuaValue)(key == null ? var4 : var4.get(key));
   }

   @LuaWhitelist
   public boolean __eq(EntityAPI<?> other) {
      return other != null && this.entityUUID.equals(other.entityUUID);
   }

   @LuaWhitelist
   public String __tostring() {
      return this.toString();
   }

   @Override
   public String toString() {
      this.checkEntity();
      return (this.isPlayer() ? this.getName() + " " : "") + this.getType() + " (Entity)";
   }
}
