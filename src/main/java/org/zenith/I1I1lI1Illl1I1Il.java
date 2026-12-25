package org.zenith;

import dev.kosmx.playerAnim.core.data.KeyframeAnimation;
import java.lang.runtime.ObjectMethods;
import java.util.Objects;
import java.util.UUID;
import net.minecraft.util.Identifier;

public final class I1I1lI1Illl1I1Il {
   private final String l1l1I1l1Illll1l11llIIl11l;
   private final UUID ll1llII1IIII1I1lII11I;
   private final String IlIllllIII1I1II1lI11I1l11;
   private final String I1III11IIlllIII1;
   private final Identifier l1I1lllIll11;
   private final KeyframeAnimation III1lIlIlI1lIlII;
   private static final int __avt = 23070;

   public String RotationManager() {
      return this.l1l1I1l1Illll1l11llIIl11l;
   }

   public Identifier I111lIlIl1111I1IIIIII11I() {
      return this.l1I1lllIll11;
   }

   private static int __aetherealVaultGate() {
      return 23070;
   }

   @Override
   public final String toString() {
      return "I1I1lI1Illl1I1Il[" + "id=" + this.l1l1I1l1Illll1l11llIIl11l + ", " + "animationUuid=" + this.ll1llII1IIII1I1lII11I + ", " + "displayName=" + this.IlIllllIII1I1II1lI11I1l11 + ", " + "author=" + this.I1III11IIlllIII1 + ", " + "icon=" + this.l1I1lllIll11 + ", " + "animation=" + this.III1lIlIlI1lIlII + "]";
   }

   @Override
   public final int hashCode() {
      return java.util.Objects.hash(this.l1l1I1l1Illll1l11llIIl11l, this.ll1llII1IIII1I1lII11I, this.IlIllllIII1I1II1lI11I1l11, this.I1III11IIlllIII1, this.l1I1lllIll11, this.III1lIlIlI1lIlII);
   }

   public I1I1lI1Illl1I1Il(String var1, UUID var2, String var3, String var4, Identifier var5, KeyframeAnimation var6) {
      Objects.requireNonNull(var1, "id");
      Objects.requireNonNull(var2, "animationUuid");
      Objects.requireNonNull(var3, "displayName");
      Objects.requireNonNull(var4, "author");
      Objects.requireNonNull(var5, "icon");
      Objects.requireNonNull(var6, "animation");
      this.l1l1I1l1Illll1l11llIIl11l = var1;
      this.ll1llII1IIII1I1lII11I = var2;
      this.IlIllllIII1I1II1lI11I1l11 = var3;
      this.I1III11IIlllIII1 = var4;
      this.l1I1lllIll11 = var5;
      this.III1lIlIlI1lIlII = var6;
   }

   public String author() {
      return this.I1III11IIlllIII1;
   }

   public UUID lIlIll11l1l() {
      return this.ll1llII1IIII1I1lII11I;
   }

   public String l1111IlIlIII1ll1I() {
      return this.IlIllllIII1I1II1lI11I1l11;
   }

   public KeyframeAnimation llllllIllIIl1Il1lIlI1I1lIIl11l() {
      return this.III1lIlIlI1lIlII;
   }
}
