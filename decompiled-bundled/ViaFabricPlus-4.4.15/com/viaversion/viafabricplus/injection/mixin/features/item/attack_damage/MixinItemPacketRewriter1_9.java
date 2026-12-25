package com.viaversion.viafabricplus.injection.mixin.features.item.attack_damage;

import com.viaversion.nbt.tag.CompoundTag;
import com.viaversion.nbt.tag.ListTag;
import com.viaversion.viafabricplus.protocoltranslator.impl.ViaFabricPlusMappingDataLoader;
import com.viaversion.viaversion.api.minecraft.item.Item;
import com.viaversion.viaversion.api.minecraft.item.data.AttributeModifiers1_20_5.ModifierData;
import com.viaversion.viaversion.api.type.Type;
import com.viaversion.viaversion.libs.fastutil.ints.Int2ObjectMap;
import com.viaversion.viaversion.libs.fastutil.ints.Int2ObjectOpenHashMap;
import com.viaversion.viaversion.libs.gson.JsonElement;
import com.viaversion.viaversion.libs.gson.JsonObject;
import com.viaversion.viaversion.protocols.v1_8to1_9.Protocol1_8To1_9;
import com.viaversion.viaversion.protocols.v1_8to1_9.packet.ClientboundPackets1_8;
import com.viaversion.viaversion.protocols.v1_8to1_9.packet.ServerboundPackets1_9;
import com.viaversion.viaversion.protocols.v1_8to1_9.rewriter.ItemPacketRewriter1_9;
import com.viaversion.viaversion.rewriter.ItemRewriter;
import com.viaversion.viaversion.util.Pair;
import java.util.HashMap;
import java.util.Map;
import java.util.UUID;
import java.util.Map.Entry;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Unique;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Mixin(value = ItemPacketRewriter1_9.class, remap = false)
public abstract class MixinItemPacketRewriter1_9 extends ItemRewriter<ClientboundPackets1_8, ServerboundPackets1_9, Protocol1_8To1_9> {
   @Unique
   private final Int2ObjectMap<String> viaFabricPlus$itemIdentifiers = new Int2ObjectOpenHashMap();
   @Unique
   private final Map<String, Map<String, Pair<String, ModifierData>>> viaFabricPlus$itemAttributes = new HashMap<>();

   public MixinItemPacketRewriter1_9(
      Protocol1_8To1_9 protocol, Type<Item> itemType, Type<Item[]> itemArrayType, Type<Item> mappedItemType, Type<Item[]> mappedItemArrayType
   ) {
      super(protocol, itemType, itemArrayType, mappedItemType, mappedItemArrayType);
   }

   @Inject(method = "<init>", at = @At("RETURN"))
   private void loadAdditionalData(CallbackInfo ci) {
      JsonObject itemIdentifiers = ViaFabricPlusMappingDataLoader.INSTANCE.loadData("item-identifiers-1.8.json");

      for (Entry<String, JsonElement> entry : itemIdentifiers.entrySet()) {
         this.viaFabricPlus$itemIdentifiers.put(entry.getValue().getAsInt(), entry.getKey());
      }

      JsonObject itemAttributes = ViaFabricPlusMappingDataLoader.INSTANCE.loadData("item-attributes-1.8.json");

      for (Entry<String, JsonElement> itemEntry : itemAttributes.entrySet()) {
         String itemIdentifier = itemEntry.getKey();
         Map<String, Pair<String, ModifierData>> attributes = new HashMap<>();

         for (Entry<String, JsonElement> attributeEntry : itemEntry.getValue().getAsJsonObject().entrySet()) {
            String attribute = attributeEntry.getKey();
            JsonObject attributeData = attributeEntry.getValue().getAsJsonObject();
            ModifierData modifierData = new ModifierData(
               UUID.fromString(attributeData.get("id").getAsString()),
               attributeData.get("name").getAsString(),
               attributeData.get("amount").getAsDouble(),
               attributeData.get("operation").getAsInt()
            );
            String slot = attributeData.get("slot").getAsString();
            attributes.put(attribute, new Pair(slot, modifierData));
         }

         this.viaFabricPlus$itemAttributes.put(itemIdentifier, attributes);
      }
   }

   @Inject(method = "handleItemToClient", at = @At("RETURN"))
   private void addAttributeFixData(CallbackInfoReturnable<Item> cir) {
      Item item = (Item)cir.getReturnValue();
      if (item != null) {
         String identifier = (String)this.viaFabricPlus$itemIdentifiers.get(item.identifier());
         if (identifier != null && this.viaFabricPlus$itemAttributes.containsKey(identifier)) {
            Map<String, Pair<String, ModifierData>> attributes = this.viaFabricPlus$itemAttributes.get(identifier);
            CompoundTag attributeFixTag = new CompoundTag();
            CompoundTag tag = item.tag();
            if (tag == null) {
               tag = new CompoundTag();
               item.setTag(tag);
               attributeFixTag.putBoolean("RemoveTag", true);
            }

            tag.put(this.nbtTagName("attributeFix"), attributeFixTag);
            ListTag<CompoundTag> attributeModifiers = tag.getListTag("AttributeModifiers", CompoundTag.class);
            if (attributeModifiers == null) {
               attributeModifiers = new ListTag(CompoundTag.class);

               for (Entry<String, Pair<String, ModifierData>> entry : attributes.entrySet()) {
                  CompoundTag attributeModifier = new CompoundTag();
                  attributeModifier.putString("AttributeName", entry.getKey());
                  attributeModifier.putString("Name", ((ModifierData)entry.getValue().value()).name());
                  attributeModifier.putDouble("Amount", ((ModifierData)entry.getValue().value()).amount());
                  attributeModifier.putInt("Operation", ((ModifierData)entry.getValue().value()).operation());
                  attributeModifier.putLong("UUIDMost", ((ModifierData)entry.getValue().value()).uuid().getMostSignificantBits());
                  attributeModifier.putLong("UUIDLeast", ((ModifierData)entry.getValue().value()).uuid().getLeastSignificantBits());
                  attributeModifier.putString("Slot", (String)entry.getValue().key());
                  attributeModifiers.add(attributeModifier);
               }

               tag.put("AttributeModifiers", attributeModifiers);
               attributeFixTag.putBoolean("RemoveAttributeModifiers", true);
            }
         }
      }
   }

   @Inject(method = "handleItemToServer", at = @At("RETURN"))
   private void removeAttributeFixData(CallbackInfoReturnable<Item> cir) {
      Item item = (Item)cir.getReturnValue();
      if (item != null) {
         CompoundTag tag = item.tag();
         if (tag != null) {
            CompoundTag attributeFixTag = (CompoundTag)tag.removeUnchecked(this.nbtTagName("attributeFix"));
            if (attributeFixTag != null) {
               if (attributeFixTag.contains("RemoveAttributeModifiers")) {
                  tag.remove("AttributeModifiers");
               }

               if (attributeFixTag.contains("RemoveTag")) {
                  item.setTag(null);
               }
            }
         }
      }
   }
}
