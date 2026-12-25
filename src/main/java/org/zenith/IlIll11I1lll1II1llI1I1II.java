package org.zenith;

import com.viaversion.viafabricplus.protocoltranslator.ProtocolTranslator;
import com.viaversion.viaversion.api.protocol.version.ProtocolVersion;
import net.fabricmc.loader.api.FabricLoader;
import net.minecraft.client.input.Input;
import net.minecraft.util.PlayerInput;
import net.minecraft.util.math.Vec2f;

public final class IlIll11I1lll1II1llI1I1II {
   private static final boolean ya = FabricLoader.getInstance().isModLoaded("viafabricplus");
   private static final int __avt = __aetherealVaultGate();

   public static Vec2f II1Il11l111II11IIl(Vec2f var0) {
      return I1IIlIlllIlIlllI1lII111lIl11I() ? var0 : var0.normalize();
   }

   private static boolean I1IIlIlllIlIlllI1lII111lIl11I() {
      if (!ya) {
         return false;
      }

      try {
         return ProtocolTranslator.getTargetVersion().olderThanOrEqualTo(ProtocolVersion.v1_21_4);
      } catch (Throwable var1) {
         return false;
      }
   }

   public static float II1Il11l111II11IIl(Input var0) {
      if (__avt == 23070) {
         return var0.getMovementInput().y;
      } else {
         throw new IllegalStateException();
      }
   }

   public static float l1I1IlllIlI(Input var0) {
      if (__avt == 23070) {
         return var0.getMovementInput().x;
      } else {
         throw new IllegalStateException();
      }
   }

   static Boolean l1I1IlllIlI() {
      return null;
   }

   public static void l1I1IlllIlI(Input var0, float var1) {
      II1Il11l111II11IIl(var0, II1Il11l111II11IIl(var0), var1);
   }

   public static void II1Il11l111II11IIl(Input var0, float var1, float var2) {
      PlayerInput var3 = var0.playerInput;
      var0.playerInput = new PlayerInput(var1 > 0.0F, var1 < 0.0F, var2 > 0.0F, var2 < 0.0F, var3.jump(), var3.sneak(), var3.sprint());
      ((IlIll11I1lll1II1llI1I1II.II1Il11l111II11IIl)var0).zenith$setMovementVector(new Vec2f(var2, var1));
   }

   private static int __aetherealVaultGate() {
      return 23070;
   }

   public static void II1Il11l111II11IIl(Input var0, float var1) {
      II1Il11l111II11IIl(var0, var1, l1I1IlllIlI(var0));
   }

   private IlIll11I1lll1II1llI1I1II() {
   }

   public interface II1Il11l111II11IIl {
      void zenith$setMovementVector(Vec2f var1);
   }
}
