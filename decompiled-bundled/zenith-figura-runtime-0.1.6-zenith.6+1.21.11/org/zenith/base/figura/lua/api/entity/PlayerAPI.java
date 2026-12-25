package org.zenith.base.figura.lua.api.entity;

import java.util.HashMap;
import java.util.Locale;
import java.util.Map;
import net.minecraft.class_1657;
import net.minecraft.class_1664;
import net.minecraft.class_268;
import net.minecraft.class_310;
import net.minecraft.class_640;
import net.minecraft.class_742;
import org.luaj.vm2.LuaError;
import org.luaj.vm2.LuaTable;
import org.luaj.vm2.LuaValue;
import org.zenith.base.figura.lua.LuaNotNil;
import org.zenith.base.figura.lua.LuaWhitelist;
import org.zenith.base.figura.lua.ReadOnlyLuaTable;
import org.zenith.base.figura.lua.api.world.ItemStackAPI;
import org.zenith.base.figura.lua.docs.LuaTypeDoc;
import org.zenith.base.figura.mixin.HungerManagerAccessor;

@LuaWhitelist
@LuaTypeDoc(name = "PlayerAPI", value = "player")
public class PlayerAPI extends LivingEntityAPI<class_1657> {
   private class_640 playerInfo;

   public PlayerAPI(class_1657 entity) {
      super(entity);
   }

   private boolean checkPlayerInfo() {
      if (this.playerInfo != null) {
         return true;
      }

      if (class_310.method_1551().method_1562() == null) {
         return false;
      }

      this.playerInfo = class_310.method_1551().method_1562().method_2871(this.entityUUID);
      return this.playerInfo != null;
   }

   @LuaWhitelist
   public int getFood() {
      this.checkEntity();
      return this.entity.method_7344().method_7586();
   }

   @LuaWhitelist
   public float getSaturation() {
      this.checkEntity();
      return this.entity.method_7344().method_7589();
   }

   @LuaWhitelist
   public float getExhaustion() {
      this.checkEntity();
      return ((HungerManagerAccessor)this.entity.method_7344()).figura$getExhaustion();
   }

   @LuaWhitelist
   public float getExperienceProgress() {
      this.checkEntity();
      return this.entity.field_7510;
   }

   @LuaWhitelist
   public int getExperienceLevel() {
      this.checkEntity();
      return this.entity.field_7520;
   }

   @LuaWhitelist
   public String getModelType() {
      this.checkEntity();
      return this.entity instanceof class_742 clientPlayer ? clientPlayer.method_52814().comp_1629().method_15434() : "wide";
   }

   @LuaWhitelist
   public String getGamemode() {
      this.checkEntity();
      if (class_310.method_1551().method_1562() == null) {
         return null;
      }

      class_640 entry = class_310.method_1551().method_1562().method_2871(this.entityUUID);
      return entry != null && entry.method_2958() != null ? entry.method_2958().name() : null;
   }

   @LuaWhitelist
   public boolean hasCape() {
      this.checkEntity();
      return this.entity instanceof class_742 clientPlayer
         ? clientPlayer.method_52814().comp_1627() != null
         : this.checkPlayerInfo() && this.playerInfo.method_52810().comp_1627() != null;
   }

   @LuaWhitelist
   public boolean hasSkin() {
      this.checkEntity();
      return this.entity instanceof class_742 clientPlayer
         ? clientPlayer.method_52814().comp_1626() != null
         : !this.checkPlayerInfo() || this.playerInfo.method_52810().comp_1626() != null;
   }

   @LuaWhitelist
   public boolean isSkinLayerVisible(@LuaNotNil String part) {
      this.checkEntity();

      try {
         if (part.equalsIgnoreCase("left_pants") || part.equalsIgnoreCase("right_pants")) {
            part = part + "_leg";
         }

         return this.entity.method_74091(class_1664.valueOf(part.toUpperCase(Locale.US)));
      } catch (Exception var3) {
         throw new LuaError("Invalid player model part: " + part);
      }
   }

   @LuaWhitelist
   public boolean isFishing() {
      this.checkEntity();
      return this.entity.field_7513 != null;
   }

   @LuaWhitelist
   public float getChargedAttackDelay() {
      this.checkEntity();
      return this.entity.method_7279();
   }

   @LuaWhitelist
   public float getCooldownPercent(@LuaNotNil ItemStackAPI stack, Float delta) {
      this.checkEntity();
      return this.entity.method_7357().method_7905(stack.itemStack, delta == null ? 0.0F : delta);
   }

   @LuaWhitelist
   public LuaTable getShoulderEntity(boolean right) {
      this.checkEntity();
      LuaTable table = new LuaTable();
      (right ? this.entity.method_74137() : this.entity.method_74136()).ifPresent(variant -> {
         table.set("id", LuaValue.valueOf("minecraft:parrot"));
         table.set("Variant", LuaValue.valueOf(variant.method_47849()));
      });
      return new ReadOnlyLuaTable(table);
   }

   @LuaWhitelist
   public Map<String, Object> getTeamInfo() {
      this.checkEntity();
      class_268 team = this.entity.method_5781();
      if (team == null && this.checkPlayerInfo()) {
         team = this.playerInfo.method_2955();
      }

      if (team == null) {
         return null;
      }

      Map<String, Object> map = new HashMap<>();
      map.put("name", team.method_1197());
      map.put("display_name", team.method_1140().getString());
      map.put("color", team.method_1202().method_537());
      map.put("prefix", team.method_1144().getString());
      map.put("suffix", team.method_1136().getString());
      map.put("friendly_fire", team.method_1205());
      map.put("see_friendly_invisibles", team.method_1199());
      map.put("nametag_visibility", team.method_1201().name());
      map.put("death_message_visibility", team.method_1200().name());
      map.put("collision_rule", team.method_1203().name());
      return map;
   }

   @Override
   public String toString() {
      return this.getName() + " (PlayerAPI)";
   }
}
