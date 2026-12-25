package org.zenith.base.figura.lua.api.world;

import java.util.ArrayList;
import java.util.List;
import net.minecraft.class_1163;
import net.minecraft.class_12206;
import net.minecraft.class_1959;
import net.minecraft.class_2338;
import net.minecraft.class_2378;
import net.minecraft.class_638;
import net.minecraft.class_6880;
import net.minecraft.class_7924;
import net.minecraft.class_1959.class_1963;
import org.zenith.base.figura.lua.LuaWhitelist;
import org.zenith.base.figura.lua.docs.LuaFieldDoc;
import org.zenith.base.figura.lua.docs.LuaMethodDoc;
import org.zenith.base.figura.lua.docs.LuaMethodOverload;
import org.zenith.base.figura.lua.docs.LuaTypeDoc;
import org.zenith.base.figura.math.vector.FiguraVec3;
import org.zenith.base.figura.utils.ColorUtils;
import org.zenith.base.figura.utils.LuaUtils;

@LuaWhitelist
@LuaTypeDoc(name = "Biome", value = "biome")
public final class BiomeAPI {
   private final class_1959 biome;
   private class_2338 pos;
   @LuaWhitelist
   @LuaFieldDoc("biome.id")
   public final String id;

   public BiomeAPI(class_1959 biome, class_2338 pos) {
      this.biome = biome;
      this.pos = pos;
      class_638 world = WorldAPI.getCurrentWorld();
      if (world != null) {
         this.id = world.method_30349().method_30530(class_7924.field_41236).method_10221(biome).toString();
      } else {
         this.id = biome.toString();
      }
   }

   private class_2338 getBlockPos() {
      return this.pos == null ? class_2338.field_10980 : this.pos;
   }

   @LuaWhitelist
   @LuaMethodDoc("biome.get_pos")
   public FiguraVec3 getPos() {
      return FiguraVec3.fromBlockPos(this.getBlockPos());
   }

   @LuaWhitelist
   @LuaMethodDoc(
      overloads = {
            @LuaMethodOverload(argumentTypes = FiguraVec3.class, argumentNames = "pos"),
            @LuaMethodOverload(argumentTypes = {Double.class, Double.class, Double.class}, argumentNames = {"x", "y", "z"})
      },
      aliases = "pos",
      value = "biome.set_pos"
   )
   public BiomeAPI setPos(Object x, Double y, Double z) {
      FiguraVec3 newPos = LuaUtils.parseVec3("setPos", x, y, z);
      this.pos = newPos.asBlockPos();
      return this;
   }

   @LuaWhitelist
   public BiomeAPI pos(Object x, Double y, Double z) {
      return this.setPos(x, y, z);
   }

   @LuaWhitelist
   @LuaMethodDoc("biome.get_tags")
   public List<String> getTags() {
      List<String> list = new ArrayList<>();
      class_638 world = WorldAPI.getCurrentWorld();
      if (world == null) {
         return list;
      }

      class_2378<class_1959> registry = world.method_30349().method_30530(class_7924.field_41236);
      class_6880<class_1959> entry = registry.method_47983(this.biome);
      entry.method_40228().forEach(tag -> list.add(tag.comp_327().toString()));
      return list;
   }

   @LuaWhitelist
   @LuaMethodDoc("biome.get_temperature")
   public float getTemperature() {
      return this.biome.method_8712();
   }

   @LuaWhitelist
   @LuaMethodDoc("biome.get_precipitation")
   public String getPrecipitation() {
      class_638 world = WorldAPI.getCurrentWorld();
      return world == null ? class_1963.field_9384.name() : this.biome.method_48162(this.getBlockPos(), world.method_8615()).name();
   }

   @LuaWhitelist
   @LuaMethodDoc("biome.get_sky_color")
   public FiguraVec3 getSkyColor() {
      return ColorUtils.intToRGB((Integer)this.biome.method_75734().method_75663(class_12206.field_63746, 0));
   }

   @LuaWhitelist
   @LuaMethodDoc("biome.get_foliage_color")
   public FiguraVec3 getFoliageColor() {
      return ColorUtils.intToRGB(this.biome.method_8698());
   }

   @LuaWhitelist
   @LuaMethodDoc("biome.get_grass_color")
   public FiguraVec3 getGrassColor() {
      class_2338 blockPos = this.getBlockPos();
      class_638 world = WorldAPI.getCurrentWorld();
      return world != null
         ? ColorUtils.intToRGB(class_1163.method_4962(world, blockPos))
         : ColorUtils.intToRGB(class_1163.field_5665.getColor(this.biome, blockPos.method_10263(), blockPos.method_10260()));
   }

   @LuaWhitelist
   @LuaMethodDoc("biome.get_fog_color")
   public FiguraVec3 getFogColor() {
      return ColorUtils.intToRGB((Integer)this.biome.method_75734().method_75663(class_12206.field_63742, 0));
   }

   @LuaWhitelist
   @LuaMethodDoc("biome.get_water_color")
   public FiguraVec3 getWaterColor() {
      return ColorUtils.intToRGB(this.biome.method_8687());
   }

   @LuaWhitelist
   @LuaMethodDoc("biome.get_water_fog_color")
   public FiguraVec3 getWaterFogColor() {
      return ColorUtils.intToRGB((Integer)this.biome.method_75734().method_75663(class_12206.field_63744, 0));
   }

   @LuaWhitelist
   @LuaMethodDoc("biome.get_downfall")
   public float getDownfall() {
      return 0.5F;
   }

   @LuaWhitelist
   @LuaMethodDoc("biome.is_hot")
   public boolean isHot() {
      return this.getTemperature() > 1.0F;
   }

   @LuaWhitelist
   @LuaMethodDoc("biome.is_cold")
   public boolean isCold() {
      class_638 world = WorldAPI.getCurrentWorld();
      return world == null
         ? false
         : this.getTemperature() <= 0.15F || class_1963.field_9383.equals(this.biome.method_48162(this.getBlockPos(), world.method_8615()));
   }

   @LuaWhitelist
   public boolean __eq(BiomeAPI other) {
      return other != null && this.biome.equals(other.biome);
   }

   @LuaWhitelist
   public Object __index(String arg) {
      return "id".equals(arg) ? this.id : null;
   }

   @Override
   public String toString() {
      return this.id + " (Biome)";
   }
}
