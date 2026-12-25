package org.zenith.utility.mixin.accessors;

import net.minecraft.client.gui.screen.multiplayer.MultiplayerScreen;
import net.minecraft.client.gui.widget.ThreePartsLayoutWidget;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.gen.Accessor;
import org.spongepowered.asm.mixin.gen.Invoker;

@Mixin(MultiplayerScreen.class)
public interface MultiplayerScreenAccessor {
   @Accessor("layout")
   ThreePartsLayoutWidget zenith$getLayout();

   @Invoker("refreshWidgetPositions")
   void zenith$refreshWidgetPositions();
}
