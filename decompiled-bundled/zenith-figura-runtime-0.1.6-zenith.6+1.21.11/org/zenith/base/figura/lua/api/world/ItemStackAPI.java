package org.zenith.base.figura.lua.api.world;

import java.util.ArrayList;
import java.util.List;
import net.minecraft.class_1747;
import net.minecraft.class_1799;
import net.minecraft.class_1802;
import net.minecraft.class_310;
import net.minecraft.class_7923;
import net.minecraft.class_9323;
import net.minecraft.class_9334;
import org.luaj.vm2.LuaTable;
import org.zenith.base.figura.lua.LuaWhitelist;
import org.zenith.base.figura.lua.NbtToLua;
import org.zenith.base.figura.lua.ReadOnlyLuaTable;
import org.zenith.base.figura.lua.docs.LuaTypeDoc;
import org.zenith.base.figura.utils.LuaUtils;

@LuaWhitelist
@LuaTypeDoc(name = "ItemStack", value = "itemstack")
public final class ItemStackAPI {
   public final class_1799 itemStack;
   public final String id;
   public final LuaTable tag;

   public ItemStackAPI(class_1799 itemStack) {
      this.itemStack = itemStack;
      this.id = class_7923.field_41178.method_10221(this.itemStack.method_7909()).toString();
      LuaTable mutableTag = itemStack.method_57353() != class_9323.field_49584
         ? (LuaTable)NbtToLua.convert(NbtToLua.convertToNbt(itemStack.method_57353()))
         : new LuaTable();
      LuaUtils.addLegacyNbtNames(mutableTag, mutableTag);
      this.tag = new ReadOnlyLuaTable(mutableTag);
   }

   public ItemStackAPI(class_1799 itemStack, LuaTable tag) {
      this.itemStack = itemStack;
      this.id = class_7923.field_41178.method_10221(this.itemStack.method_7909()).toString();
      this.tag = tag;
   }

   public static ItemStackAPI verify(class_1799 stack) {
      if (stack == null || stack == class_1799.field_8037) {
         stack = class_1802.field_8162.method_7854();
      }

      return new ItemStackAPI(stack);
   }

   @LuaWhitelist
   public String getID() {
      return this.id;
   }

   @LuaWhitelist
   public LuaTable getTag() {
      return this.tag;
   }

   @LuaWhitelist
   public int getCount() {
      return this.itemStack.method_7947();
   }

   @LuaWhitelist
   public int getDamage() {
      return this.itemStack.method_7919();
   }

   @LuaWhitelist
   public int getPopTime() {
      return this.itemStack.method_7965();
   }

   @LuaWhitelist
   public boolean hasGlint() {
      return this.itemStack.method_7958();
   }

   @LuaWhitelist
   public boolean isBlockItem() {
      return this.itemStack.method_7909() instanceof class_1747;
   }

   @LuaWhitelist
   public boolean isFood() {
      return this.itemStack.method_57353().method_57832(class_9334.field_50075);
   }

   @LuaWhitelist
   public String getUseAction() {
      return this.itemStack.method_7976().name();
   }

   @LuaWhitelist
   public String getName() {
      return this.itemStack.method_7964().getString();
   }

   @LuaWhitelist
   public int getMaxCount() {
      return this.itemStack.method_7914();
   }

   @LuaWhitelist
   public String getRarity() {
      return this.itemStack.method_7932().name();
   }

   @LuaWhitelist
   public boolean isEnchantable() {
      return this.itemStack.method_7923();
   }

   @LuaWhitelist
   public int getMaxDamage() {
      return this.itemStack.method_7936();
   }

   @LuaWhitelist
   public boolean isDamageable() {
      return this.itemStack.method_7963();
   }

   @LuaWhitelist
   public boolean isStackable() {
      return this.itemStack.method_7946();
   }

   @LuaWhitelist
   public int getRepairCost() {
      return (Integer)this.itemStack.method_58695(class_9334.field_49639, 0);
   }

   @LuaWhitelist
   public int getUseDuration() {
      return this.itemStack.method_7935(class_310.method_1551().field_1724);
   }

   @LuaWhitelist
   public String toStackString() {
      return this.id + LuaUtils.getItemStackString(this.itemStack);
   }

   @LuaWhitelist
   public boolean isArmor() {
      return this.itemStack.method_7909().method_57347().method_57832(class_9334.field_54196);
   }

   @LuaWhitelist
   public boolean isTool() {
      return this.itemStack.method_7909().method_57347().method_57832(class_9334.field_50077);
   }

   @LuaWhitelist
   public String getEquipmentSlot() {
      return class_310.method_1551().field_1724.method_32326(this.itemStack).name();
   }

   @LuaWhitelist
   public ItemStackAPI copy() {
      return new ItemStackAPI(this.itemStack.method_7972(), this.tag);
   }

   @LuaWhitelist
   public List<String> getTags() {
      List<String> result = new ArrayList<>();
      this.itemStack.method_40133().forEach(tag -> result.add(tag.comp_327().toString()));
      return result;
   }

   @LuaWhitelist
   public BlockStateAPI getBlockstate() {
      return this.itemStack.method_7909() instanceof class_1747 blockItem ? new BlockStateAPI(blockItem.method_7711().method_9564(), null) : null;
   }

   @LuaWhitelist
   public boolean __eq(ItemStackAPI other) {
      if (this == other) {
         return true;
      } else if (other == null) {
         return false;
      } else {
         class_1799 theirs = other.itemStack;
         if (this.itemStack.method_7947() != theirs.method_7947()) {
            return false;
         } else {
            return !this.itemStack.method_31574(theirs.method_7909()) ? false : this.itemStack.method_57353().equals(theirs.method_57353());
         }
      }
   }

   @LuaWhitelist
   public Object __index(String key) {
      String var2 = key == null ? "" : key;

      return switch (var2) {
         case "id" -> this.id;
         case "tag" -> this.tag;
         default -> null;
      };
   }

   @Override
   public String toString() {
      return this.id + " x" + this.getCount() + " (ItemStack)";
   }
}
