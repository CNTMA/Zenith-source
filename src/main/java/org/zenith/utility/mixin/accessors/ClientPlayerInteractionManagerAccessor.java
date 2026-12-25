package org.zenith.utility.mixin.accessors;

import net.minecraft.client.network.ClientPlayerInteractionManager;
import net.minecraft.item.ItemStack;
import net.minecraft.util.math.BlockPos;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.gen.Accessor;

@Mixin(ClientPlayerInteractionManager.class)
public interface ClientPlayerInteractionManagerAccessor {
   @Accessor("currentBreakingPos")
   BlockPos zenith$getCurrentBreakingPos();

   @Accessor("selectedStack")
   ItemStack zenith$getSelectedStack();

   @Accessor("selectedStack")
   void zenith$setSelectedStack(ItemStack var1);
}
