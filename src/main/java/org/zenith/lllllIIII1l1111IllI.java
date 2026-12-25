package org.zenith;

import java.lang.runtime.ObjectMethods;
import java.util.function.Supplier;
import net.minecraft.client.gui.DrawContext;
import net.minecraft.entity.LivingEntity;
import org.zenith.client.screens.builder.PlayerPreview3D;

public final class lllllIIII1l1111IllI {
   private final Rotation lII1Il111I1;
   private final Supplier<Rotation> l1llIlII1llI1l1llllll1llII1l1;
   private final I1lI1lll1ll11Il l11llllI11l1lI1lIl1;
   private static final int __avt = 23070;

   private void lIIIllI1II1(DrawContext var1, LivingEntity var2, float var3, float var4, int var5, float var6, float var7, PlayerPreview3D.PreviewOverlay var8) {
   }

   public Supplier<Rotation> lIIIllI1II1() {
      return this.l1llIlII1llI1l1llllll1llII1l1;
   }

   @Override
   public final int hashCode() {
      return java.util.Objects.hash(this.lII1Il111I1, this.l1llIlII1llI1l1llllll1llII1l1, this.l11llllI11l1lI1lIl1);
   }

   private static int __aetherealVaultGate() {
      return 23070;
   }

   public I1lI1lll1ll11Il I111Illl11I11II1lIll1lll1llI() {
      return this.l11llllI11l1lI1lIl1;
   }

   public lllllIIII1l1111IllI(Rotation var1, Supplier<Rotation> var2, I1lI1lll1ll11Il var3) {
      this.lII1Il111I1 = var1;
      this.l1llIlII1llI1l1llllll1llII1l1 = var2;
      this.l11llllI11l1lI1lIl1 = var3;
   }

   @Override
   public final String toString() {
      return "lllllIIII1l1111IllI[" + "targetRotation=" + this.lII1Il111I1 + ", " + "rotation=" + this.l1llIlII1llI1l1llllll1llII1l1 + ", " + "rotationConfigBack=" + this.l11llllI11l1lI1lIl1 + "]";
   }

   public Rotation Ill1111IIl() {
      return this.lII1Il111I1;
   }
}
