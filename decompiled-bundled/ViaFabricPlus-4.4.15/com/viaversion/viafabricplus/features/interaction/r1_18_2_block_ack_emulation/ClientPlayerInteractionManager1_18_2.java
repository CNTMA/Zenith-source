package com.viaversion.viafabricplus.features.interaction.r1_18_2_block_ack_emulation;

import com.viaversion.viafabricplus.ViaFabricPlusImpl;
import com.viaversion.viafabricplus.protocoltranslator.ProtocolTranslator;
import com.viaversion.viaversion.api.protocol.version.ProtocolVersion;
import it.unimi.dsi.fastutil.objects.Object2ObjectLinkedOpenHashMap;
import net.minecraft.class_2338;
import net.minecraft.class_241;
import net.minecraft.class_243;
import net.minecraft.class_2680;
import net.minecraft.class_310;
import net.minecraft.class_638;
import net.minecraft.class_746;
import net.minecraft.class_2846.class_2847;
import org.apache.commons.lang3.tuple.Pair;

public final class ClientPlayerInteractionManager1_18_2 {
   private final Object2ObjectLinkedOpenHashMap<Pair<class_2338, class_2847>, Pair<class_243, class_241>> unAckedActions = new Object2ObjectLinkedOpenHashMap();

   public void trackPlayerAction(class_2847 action, class_2338 blockPos) {
      class_746 player = class_310.method_1551().field_1724;
      class_241 rotation;
      if (ProtocolTranslator.getTargetVersion().olderThanOrEqualTo(ProtocolVersion.v1_16_1)) {
         rotation = null;
      } else {
         rotation = new class_241(player.method_36454(), player.method_36455());
      }

      this.unAckedActions.put(Pair.of(blockPos, action), Pair.of(player.method_73189(), rotation));
   }

   public void handleBlockBreakAck(class_2338 blockPos, class_2680 expectedState, class_2847 action, boolean allGood) {
      class_746 player = class_310.method_1551().field_1724;
      if (player != null) {
         class_638 world = class_310.method_1551().method_1562().method_2890();
         Pair<class_243, class_241> oldPlayerState = (Pair<class_243, class_241>)this.unAckedActions.remove(Pair.of(blockPos, action));
         class_2680 actualState = world.method_8320(blockPos);
         if ((oldPlayerState == null || !allGood || action != class_2847.field_12968 && actualState != expectedState)
            && (actualState != expectedState || ProtocolTranslator.getTargetVersion().olderThanOrEqualTo(ProtocolVersion.v1_15_2))) {
            world.method_8652(blockPos, expectedState, 19);
            if (oldPlayerState != null
               && (
                  ProtocolTranslator.getTargetVersion().olderThanOrEqualTo(ProtocolVersion.v1_16_1)
                     || world == player.method_73183() && player.method_30632(blockPos, expectedState)
               )) {
               class_243 oldPlayerPosition = (class_243)oldPlayerState.getKey();
               if (oldPlayerState.getValue() != null) {
                  player.method_5641(
                     oldPlayerPosition.field_1352,
                     oldPlayerPosition.field_1351,
                     oldPlayerPosition.field_1350,
                     ((class_241)oldPlayerState.getValue()).field_1343,
                     ((class_241)oldPlayerState.getValue()).field_1342
                  );
               } else {
                  player.method_30634(oldPlayerPosition.field_1352, oldPlayerPosition.field_1351, oldPlayerPosition.field_1350);
               }
            }
         }

         while (this.unAckedActions.size() >= 50) {
            ViaFabricPlusImpl.INSTANCE.getLogger().warn("Too many unacked block actions, dropping {}", this.unAckedActions.firstKey());
            this.unAckedActions.removeFirst();
         }
      }
   }
}
