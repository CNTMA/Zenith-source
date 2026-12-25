package org.zenith;

import net.minecraft.client.texture.TextureManager;
import net.minecraft.util.Identifier;
import org.jetbrains.annotations.Nullable;

public final class I1III1llIIlII11 {
   private static final int __avt = 0;

   private I1III1llIIlII11() {
   }

   private static int __aetherealVaultGate() {
      return 0;
   }

   public interface II1Il11l111II11IIl {
      I1IIl1l1I zenith$getAtlasPool();

      TextureManager zenith$getTextureManager();

      @Nullable
      I1IIl1l1I.II1Il11l111II11IIl zenith$getAtlasSlot(int var1);
   }

   public interface IllI1l1l1 {
      @Nullable
      I1IIl1l1I.II1Il11l111II11IIl zenith$getAtlasSlot();
   }

   public interface l1I1IlllIlI {
      @Nullable
      default I1IIl1l1I.II1Il11l111II11IIl I1lIIII1III1lIlIl1l(@Nullable Identifier var1) {
         I1IIl1l1I.II1Il11l111II11IIl var2 = this.zenith$getAtlasSlot();
         return var2 != null && var2.l1lIlI1Il1lII1IlI().equals(var1) ? var2 : null;
      }

      void zenith$setAtlasSlot(@Nullable I1IIl1l1I.II1Il11l111II11IIl var1);

      @Nullable
      I1IIl1l1I.II1Il11l111II11IIl zenith$getAtlasSlot();
   }
}
