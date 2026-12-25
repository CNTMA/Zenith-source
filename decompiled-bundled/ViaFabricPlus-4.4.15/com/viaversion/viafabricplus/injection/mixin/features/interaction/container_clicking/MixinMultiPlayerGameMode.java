package com.viaversion.viafabricplus.injection.mixin.features.interaction.container_clicking;

import com.llamalad7.mixinextras.injector.v2.WrapWithCondition;
import com.viaversion.viafabricplus.injection.access.interaction.container_clicking.IAbstractContainerMenu;
import com.viaversion.viafabricplus.protocoltranslator.ProtocolTranslator;
import com.viaversion.viafabricplus.protocoltranslator.translator.ItemTranslator;
import com.viaversion.viaversion.api.protocol.packet.PacketWrapper;
import com.viaversion.viaversion.api.protocol.version.ProtocolVersion;
import com.viaversion.viaversion.api.type.Types;
import com.viaversion.viaversion.api.type.types.version.VersionedTypes;
import com.viaversion.viaversion.protocols.v1_16_1to1_16_2.packet.ServerboundPackets1_16_2;
import com.viaversion.viaversion.protocols.v1_16_4to1_17.Protocol1_16_4To1_17;
import com.viaversion.viaversion.protocols.v1_21_2to1_21_4.packet.ServerboundPackets1_21_4;
import com.viaversion.viaversion.protocols.v1_21_4to1_21_5.Protocol1_21_4To1_21_5;
import it.unimi.dsi.fastutil.ints.Int2ObjectMap;
import it.unimi.dsi.fastutil.ints.Int2ObjectMap.Entry;
import it.unimi.dsi.fastutil.objects.ObjectIterator;
import java.util.List;
import net.minecraft.class_10938;
import net.minecraft.class_1657;
import net.minecraft.class_1713;
import net.minecraft.class_1735;
import net.minecraft.class_1799;
import net.minecraft.class_2596;
import net.minecraft.class_2813;
import net.minecraft.class_310;
import net.minecraft.class_634;
import net.minecraft.class_636;
import net.raphimc.vialegacy.api.LegacyProtocolVersion;
import org.spongepowered.asm.mixin.Final;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.Unique;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.ModifyVariable;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(class_636.class)
public abstract class MixinMultiPlayerGameMode {
   @Shadow
   @Final
   private class_310 field_3712;
   @Unique
   private class_1799 viaFabricPlus$oldCursorStack;
   @Unique
   private List<class_1799> viaFabricPlus$oldItems;

   @ModifyVariable(method = "method_2906", at = @At("STORE"), ordinal = 0)
   private List<class_1799> captureOldItems(List<class_1799> oldItems) {
      this.viaFabricPlus$oldCursorStack = this.field_3712.field_1724.field_7512.method_34255().method_7972();
      return this.viaFabricPlus$oldItems = oldItems;
   }

   @WrapWithCondition(method = "method_2906", at = @At(value = "INVOKE", target = "Lnet/minecraft/class_634;method_52787(Lnet/minecraft/class_2596;)V"))
   private boolean handleWindowClick(class_634 instance, class_2596<?> packet) {
      class_2813 clickSlotPacket = (class_2813)packet;
      if (ProtocolTranslator.getTargetVersion().olderThanOrEqualTo(ProtocolVersion.v1_16_4)) {
         this.viaFabricPlus$clickSlot1_16_5(clickSlotPacket);
         return false;
      } else if (ProtocolTranslator.getTargetVersion().olderThanOrEqualTo(ProtocolVersion.v1_21_4)) {
         this.viaFabricPlus$clickSlot1_21_4(clickSlotPacket);
         return false;
      } else {
         return true;
      }
   }

   @Inject(method = "method_2906", at = @At("HEAD"), cancellable = true)
   private void removeClickActions(int syncId, int slotId, int button, class_1713 actionType, class_1657 player, CallbackInfo ci) {
      if (ProtocolTranslator.getTargetVersion().olderThanOrEqualTo(LegacyProtocolVersion.b1_5tob1_5_2) && !actionType.equals(class_1713.field_7790)) {
         ci.cancel();
      } else if (ProtocolTranslator.getTargetVersion().olderThanOrEqualTo(LegacyProtocolVersion.r1_4_6tor1_4_7)
         && !actionType.equals(class_1713.field_7790)
         && !actionType.equals(class_1713.field_7794)
         && !actionType.equals(class_1713.field_7791)
         && !actionType.equals(class_1713.field_7796)) {
         ci.cancel();
      }

      if (ProtocolTranslator.getTargetVersion().olderThanOrEqualTo(ProtocolVersion.v1_15_2) && actionType == class_1713.field_7791 && button == 40) {
         ci.cancel();
      }
   }

   @Unique
   private void viaFabricPlus$clickSlot1_21_4(class_2813 packet) {
      PacketWrapper containerClick = PacketWrapper.create(ServerboundPackets1_21_4.CONTAINER_CLICK, ProtocolTranslator.getPlayNetworkUserConnection());
      containerClick.write(Types.VAR_INT, packet.comp_3842());
      containerClick.write(Types.VAR_INT, packet.comp_3843());
      containerClick.write(Types.SHORT, packet.comp_3844());
      containerClick.write(Types.BYTE, packet.comp_3845());
      containerClick.write(Types.VAR_INT, packet.comp_3846().method_68805());
      Int2ObjectMap<class_10938> modifiedStacks = packet.comp_3847();
      containerClick.write(Types.VAR_INT, modifiedStacks.size());
      ObjectIterator cursorStack = modifiedStacks.int2ObjectEntrySet().iterator();

      while (cursorStack.hasNext()) {
         Entry<class_10938> entry = (Entry<class_10938>)cursorStack.next();
         class_1799 itemStack = ((class_1735)this.field_3712.field_1724.field_7512.field_7761.get(entry.getIntKey())).method_7677();
         containerClick.write(Types.SHORT, (short)entry.getIntKey());
         containerClick.write(VersionedTypes.V1_21_4.item, ItemTranslator.mcToVia(itemStack, ProtocolVersion.v1_21_4));
      }

      class_1799 cursorStackx = this.field_3712.field_1724.field_7512.method_34255();
      containerClick.write(VersionedTypes.V1_21_4.item, ItemTranslator.mcToVia(cursorStackx, ProtocolVersion.v1_21_4));
      containerClick.scheduleSendToServer(Protocol1_21_4To1_21_5.class);
   }

   @Unique
   private void viaFabricPlus$clickSlot1_16_5(class_2813 packet) {
      class_1799 slotItemBeforeModification;
      if (this.viaFabricPlus$shouldBeEmpty(packet.comp_3846(), packet.comp_3844())) {
         slotItemBeforeModification = class_1799.field_8037;
      } else if (packet.comp_3844() >= 0 && packet.comp_3844() < this.viaFabricPlus$oldItems.size()) {
         slotItemBeforeModification = this.viaFabricPlus$oldItems.get(packet.comp_3844());
      } else {
         slotItemBeforeModification = this.viaFabricPlus$oldCursorStack;
      }

      PacketWrapper containerClick = PacketWrapper.create(ServerboundPackets1_16_2.CONTAINER_CLICK, ProtocolTranslator.getPlayNetworkUserConnection());
      containerClick.write(Types.BYTE, (byte)packet.comp_3842());
      containerClick.write(Types.SHORT, packet.comp_3844());
      containerClick.write(Types.BYTE, packet.comp_3845());
      containerClick.write(Types.SHORT, ((IAbstractContainerMenu)this.field_3712.field_1724.field_7512).viaFabricPlus$incrementAndGetActionId());
      containerClick.write(Types.VAR_INT, packet.comp_3846().ordinal());
      containerClick.write(Types.ITEM1_13_2, ItemTranslator.mcToVia(slotItemBeforeModification, ProtocolVersion.v1_16_4));
      containerClick.scheduleSendToServer(Protocol1_16_4To1_17.class);
      this.viaFabricPlus$oldCursorStack = null;
      this.viaFabricPlus$oldItems = null;
   }

   @Unique
   private boolean viaFabricPlus$shouldBeEmpty(class_1713 type, int slot) {
      if (type == class_1713.field_7789) {
         return true;
      } else if (type == class_1713.field_7795) {
         return true;
      } else {
         return type == class_1713.field_7794 && ProtocolTranslator.getTargetVersion().newerThan(ProtocolVersion.v1_11_1)
            ? true
            : type == class_1713.field_7790 && slot == -999;
      }
   }
}
