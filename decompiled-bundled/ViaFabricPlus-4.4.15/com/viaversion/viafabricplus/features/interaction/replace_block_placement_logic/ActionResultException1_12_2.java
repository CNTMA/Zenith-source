package com.viaversion.viafabricplus.features.interaction.replace_block_placement_logic;

import net.minecraft.class_1269;

public final class ActionResultException1_12_2 extends RuntimeException {
   private final class_1269 actionResult;

   public ActionResultException1_12_2(class_1269 actionResult) {
      this.actionResult = actionResult;
   }

   public class_1269 getActionResult() {
      return this.actionResult;
   }

   @Override
   public synchronized Throwable fillInStackTrace() {
      return this;
   }
}
