package org.zenith.base.figura.lua.api.world;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;
import net.minecraft.class_1937;
import net.minecraft.class_2259;
import net.minecraft.class_2338;
import net.minecraft.class_238;
import net.minecraft.class_2498;
import net.minecraft.class_2680;
import net.minecraft.class_2960;
import net.minecraft.class_3620;
import net.minecraft.class_6862;
import net.minecraft.class_7923;
import org.luaj.vm2.LuaTable;
import org.zenith.base.figura.lua.LuaWhitelist;
import org.zenith.base.figura.lua.docs.LuaTypeDoc;
import org.zenith.base.figura.math.vector.FiguraVec3;
import org.zenith.base.figura.utils.ColorUtils;
import org.zenith.base.figura.utils.LuaUtils;

@LuaWhitelist
@LuaTypeDoc(name = "BlockState", value = "blockstate")
public final class BlockStateAPI {
   public final class_2680 blockState;
   public final String id;
   private class_2338 pos;

   public BlockStateAPI(class_2680 blockState, class_2338 pos) {
      this.blockState = blockState;
      this.pos = pos;
      this.id = class_7923.field_41175.method_10221(blockState.method_26204()).toString();
   }

   private class_2338 blockPos() {
      return this.pos == null ? class_2338.field_10980 : this.pos;
   }

   @LuaWhitelist
   public String getID() {
      return this.id;
   }

   @LuaWhitelist
   public FiguraVec3 getPos() {
      return FiguraVec3.fromBlockPos(this.blockPos());
   }

   @LuaWhitelist
   public boolean isAir() {
      return this.blockState.method_26215();
   }

   @LuaWhitelist
   public int getLuminance() {
      return this.blockState.method_26213();
   }

   @LuaWhitelist
   public boolean hasCollision() {
      return !this.blockState.method_26220(WorldAPI.getCurrentWorld(), this.blockPos()).method_1110();
   }

   @LuaWhitelist
   public boolean isFullCube() {
      return this.blockState.method_26234(WorldAPI.getCurrentWorld(), this.blockPos());
   }

   @LuaWhitelist
   public boolean isSolidBlock() {
      return this.blockState.method_26212(WorldAPI.getCurrentWorld(), this.blockPos());
   }

   @LuaWhitelist
   public float getHardness() {
      return this.blockState.method_26214(WorldAPI.getCurrentWorld(), this.blockPos());
   }

   @LuaWhitelist
   public ItemStackAPI asItem() {
      return ItemStackAPI.verify(this.blockState.method_26204().method_8389().method_7854());
   }

   @LuaWhitelist
   public boolean emitsRedstonePower() {
      return this.blockState.method_26219();
   }

   @LuaWhitelist
   public float getBlastResistance() {
      return this.blockState.method_26204().method_9520();
   }

   @LuaWhitelist
   public float getFriction() {
      return this.blockState.method_26204().method_9499();
   }

   @LuaWhitelist
   public float getJumpVelocityMultiplier() {
      return this.blockState.method_26204().method_23350();
   }

   @LuaWhitelist
   public float getVelocityMultiplier() {
      return this.blockState.method_26204().method_23349();
   }

   @LuaWhitelist
   public int getOpacity() {
      return this.blockState.method_26193();
   }

   @LuaWhitelist
   public boolean hasBlockEntity() {
      return this.blockState.method_31709();
   }

   @LuaWhitelist
   public boolean hasEmissiveLighting() {
      return this.blockState.method_26208(WorldAPI.getCurrentWorld(), this.blockPos());
   }

   @LuaWhitelist
   public boolean isOpaque() {
      return this.blockState.method_26225();
   }

   @LuaWhitelist
   public boolean isTranslucent() {
      return this.blockState.method_26167();
   }

   @LuaWhitelist
   public int getComparatorOutput() {
      return this.blockState.method_26176(WorldAPI.getCurrentWorld(), this.blockPos(), null);
   }

   @LuaWhitelist
   public FiguraVec3 getMapColor() {
      class_1937 world = WorldAPI.getCurrentWorld();
      class_3620 mapColor = world == null ? this.blockState.method_26204().method_26403() : this.blockState.method_26205(world, this.blockPos());
      return mapColor == null ? FiguraVec3.of(0.0, 0.0, 0.0) : ColorUtils.intToRGB(mapColor.field_16011);
   }

   @LuaWhitelist
   public List<String> getTags() {
      List<String> result = new ArrayList<>();
      this.blockState.method_40144().<class_2960>map(class_6862::comp_327).forEach(id -> result.add(id.toString()));
      return result;
   }

   @LuaWhitelist
   public List<String> getFluidTags() {
      List<String> result = new ArrayList<>();
      this.blockState.method_26227().method_40181().<class_2960>map(class_6862::comp_327).forEach(id -> result.add(id.toString()));
      return result;
   }

   @LuaWhitelist
   public Map<String, Object> getSounds() {
      class_2498 soundGroup = this.blockState.method_26231();
      Map<String, Object> sounds = new HashMap<>();
      sounds.put("pitch", soundGroup.method_10599());
      sounds.put("volume", soundGroup.method_10597());
      sounds.put("break", class_7923.field_41172.method_10221(soundGroup.method_10595()).toString());
      sounds.put("fall", class_7923.field_41172.method_10221(soundGroup.method_10593()).toString());
      sounds.put("hit", class_7923.field_41172.method_10221(soundGroup.method_10596()).toString());
      sounds.put("place", class_7923.field_41172.method_10221(soundGroup.method_10598()).toString());
      sounds.put("step", class_7923.field_41172.method_10221(soundGroup.method_10594()).toString());
      return sounds;
   }

   @LuaWhitelist
   public LuaTable getEntityData() {
      return null;
   }

   @LuaWhitelist
   public String toStateString() {
      return class_2259.method_9685(this.blockState);
   }

   @LuaWhitelist
   public LuaTable getProperties() {
      LuaTable result = new LuaTable();
      this.blockState.method_11656().forEach((property, value) -> result.set(property.method_11899(), value.toString()));
      return result;
   }

   @LuaWhitelist
   public BlockStateAPI setPos(Object x, Double y, Double z) {
      this.pos = LuaUtils.parseVec3("setPos", x, y, z).asBlockPos();
      return this;
   }

   @LuaWhitelist
   public BlockStateAPI pos(Object x, Double y, Double z) {
      return this.setPos(x, y, z);
   }

   @LuaWhitelist
   public List<List<FiguraVec3>> getCollisionShape() {
      List<List<FiguraVec3>> result = new ArrayList<>();

      for (class_238 box : this.blockState.method_26220(WorldAPI.getCurrentWorld(), this.blockPos()).method_1090()) {
         result.add(List.of(FiguraVec3.of(box.field_1323, box.field_1322, box.field_1321), FiguraVec3.of(box.field_1320, box.field_1325, box.field_1324)));
      }

      return result;
   }

   @LuaWhitelist
   public List<List<FiguraVec3>> getOutlineShape() {
      List<List<FiguraVec3>> result = new ArrayList<>();

      for (class_238 box : this.blockState.method_26218(WorldAPI.getCurrentWorld(), this.blockPos()).method_1090()) {
         result.add(List.of(FiguraVec3.of(box.field_1323, box.field_1322, box.field_1321), FiguraVec3.of(box.field_1320, box.field_1325, box.field_1324)));
      }

      return result;
   }

   @LuaWhitelist
   public Map<String, Set<String>> getTextures() {
      if (this.blockState.method_26215()) {
         return Map.of();
      }

      Map<String, Set<String>> result = new LinkedHashMap<>();
      result.put(this.id, Set.of("ALL"));
      return result;
   }

   @LuaWhitelist
   public boolean __eq(BlockStateAPI other) {
      return other != null && this.blockState.equals(other.blockState);
   }

   @LuaWhitelist
   public Object __index(String key) {
      return "id".equals(key) ? this.id : ("properties".equals(key) ? this.getProperties() : null);
   }

   @Override
   public String toString() {
      return this.id + " (BlockState)";
   }
}
