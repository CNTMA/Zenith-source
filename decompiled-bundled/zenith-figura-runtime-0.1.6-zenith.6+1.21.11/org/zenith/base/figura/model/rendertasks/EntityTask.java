package org.zenith.base.figura.model.rendertasks;

import com.mojang.brigadier.exceptions.CommandSyntaxException;
import java.util.OptionalInt;
import net.minecraft.class_10017;
import net.minecraft.class_11659;
import net.minecraft.class_12075;
import net.minecraft.class_12259;
import net.minecraft.class_1297;
import net.minecraft.class_1299;
import net.minecraft.class_1309;
import net.minecraft.class_2487;
import net.minecraft.class_2519;
import net.minecraft.class_2522;
import net.minecraft.class_310;
import net.minecraft.class_3730;
import net.minecraft.class_4184;
import net.minecraft.class_4587;
import net.minecraft.class_4597;
import net.minecraft.class_898;
import org.jetbrains.annotations.Contract;
import org.jetbrains.annotations.Nullable;
import org.joml.Quaternionf;
import org.luaj.vm2.LuaError;
import org.zenith.base.figura.avatar.Avatar;
import org.zenith.base.figura.ducks.LivingEntityRendererAccessor;
import org.zenith.base.figura.lua.LuaWhitelist;
import org.zenith.base.figura.lua.api.entity.EntityAPI;
import org.zenith.base.figura.lua.docs.LuaMethodDoc;
import org.zenith.base.figura.lua.docs.LuaMethodOverload;
import org.zenith.base.figura.lua.docs.LuaTypeDoc;
import org.zenith.base.figura.math.vector.FiguraVec2;
import org.zenith.base.figura.mixin.LivingEntityAccessor;
import org.zenith.base.figura.model.FiguraModelPart;

@LuaWhitelist
@LuaTypeDoc(name = "EntityTask", value = "entity_task")
public class EntityTask extends RenderTask {
   @Nullable
   class_1297 entity;
   long ticksSinceEntity;

   public EntityTask(String name, Avatar owner, FiguraModelPart parent) {
      super(name, owner, parent);
   }

   @Override
   public void render(class_4587 stack, class_11659 queue, class_4597 buffer, int light, int overlay) {
      stack.method_22905(16.0F, 16.0F, 16.0F);
      label47:
      if (this.entity != null) {
         assert class_310.method_1551().field_1687 != null;
         this.entity.field_6012 = (int)(class_310.method_1551().field_1687.method_75260() - this.ticksSinceEntity);
         OptionalInt prev = LivingEntityRendererAccessor.overrideOverlay;
         LivingEntityRendererAccessor.overrideOverlay = OptionalInt.of(this.customization.overlay != null ? this.customization.overlay : overlay);

         try {
            class_310 client = class_310.method_1551();
            class_898 manager = client.method_1561();
            class_10017 state = manager.method_72977(this.entity, client.method_61966().method_60637(true));
            state.field_61820 = this.customization.light != null ? this.customization.light : light;
            class_4184 camera = client.field_1773.method_19418();
            class_12075 cameraState = new class_12075();
            cameraState.field_63079 = camera.method_19332();
            cameraState.field_63078 = camera.method_71156();
            cameraState.field_63077 = camera.method_19328();
            cameraState.field_63081 = new Quaternionf(camera.method_23767());
            manager.method_72976(state, cameraState, 0.0, 0.0, 0.0, stack, queue);
         } finally {
            LivingEntityRendererAccessor.overrideOverlay = prev;
         }
      }
   }

   @Override
   public int getComplexity() {
      return 20;
   }

   @Override
   public boolean shouldRender() {
      return super.shouldRender() && this.entity != null;
   }

   @LuaWhitelist
   @LuaMethodDoc("entity_task.as_entity")
   public EntityAPI<?> asEntity() {
      return this.entity == null ? null : new EntityAPI<>(this.entity);
   }

   @LuaWhitelist
   @LuaMethodDoc(
      overloads = {
            @LuaMethodOverload(argumentTypes = String.class, argumentNames = "nbt"),
            @LuaMethodOverload(argumentTypes = {String.class, String.class}, argumentNames = {"id", "nbt"})
      },
      value = "entity_task.set_nbt"
   )
   @Contract("_,_->this")
   public EntityTask setNbt(String nbtOrId, String nullOrNbt) {
      try {
         class_2487 finalNbt;
         if (nullOrNbt == null) {
            finalNbt = class_2522.method_67315(nbtOrId);
            if (!finalNbt.method_10545("id")) {
               throw new LuaError("Nbt must contain id");
            }
         } else {
            finalNbt = class_2522.method_67315(nullOrNbt);
            finalNbt.method_10566("id", class_2519.method_23256(nbtOrId));
         }

         assert class_310.method_1551().field_1687 != null;
         this.entity = class_1299.method_71371(finalNbt, class_310.method_1551().field_1687, class_3730.field_16465, class_12259.field_64130);
         if (this.entity == null) {
            throw new LuaError("Could not create entity");
         }

         this.ticksSinceEntity = class_310.method_1551().field_1687.method_75260() - this.entity.field_6012;
         return this;
      } catch (CommandSyntaxException var4) {
         throw new LuaError(var4.getMessage());
      }
   }

   @LuaWhitelist
   @LuaMethodDoc(overloads = @LuaMethodOverload(argumentTypes = Double.class, argumentNames = "distance"), value = "entity_task.update_walking_distance")
   @Contract("_->this")
   public EntityTask updateWalkingDistance(float distance) {
      if (this.entity != null && this.entity instanceof class_1309 living) {
         ((LivingEntityAccessor)living).figura$updateWalkAnimation(distance);
      }

      return this;
   }

   @LuaWhitelist
   @LuaMethodDoc(overloads = @LuaMethodOverload(argumentTypes = FiguraVec2.class, argumentNames = "rotation"), value = "entity_task.set_head_rotation")
   @Contract("_->this")
   public EntityTask setHeadRotation(FiguraVec2 vec2) {
      if (this.entity != null && this.entity instanceof class_1309 living) {
         living.field_6241 = (float)vec2.y;
         living.field_6259 = (float)vec2.y;
         living.method_36457((float)vec2.x);
         living.field_6004 = (float)vec2.x;
      }

      return this;
   }
}
