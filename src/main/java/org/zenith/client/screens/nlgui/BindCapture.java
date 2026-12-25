package org.zenith.client.screens.nlgui;

import project.weye.metadata.Allow2Generation;
import project.weye.metadata.Allow2Generation.GenerationLevel;

@Allow2Generation(level = GenerationLevel.FAST)
public final class BindCapture {
   private static Object owner;
   private static final int __avt = 23070;

   public static void begin(Object var0) {
      if (__avt == 23070) {
         owner = var0;
      } else {
         throw new IllegalStateException();
      }
   }

   public static Object owner() {
      return owner;
   }

   private static int __aetherealVaultGate() {
      return 23070;
   }

   public static void end(Object var0) {
      if (__avt == 23070) {
         if (owner == var0) {
            owner = null;
         }
      } else {
         throw new IllegalStateException();
      }
   }

   public static void reset() {
      owner = null;
   }

   public static boolean isActive() {
      return owner != null;
   }

   private BindCapture() {
   }
}
