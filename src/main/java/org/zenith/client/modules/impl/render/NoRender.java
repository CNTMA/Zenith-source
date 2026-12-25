package org.zenith.client.modules.impl.render;

import com.darkmagician6.eventapi.EventTarget;
import org.zenith.ModuleInfo;
import org.zenith.ModuleCategory;
import org.zenith.IIl1111llIIIl1lII1lIlI;
import org.zenith.ListSetting;
import org.zenith.Module;
import org.zenith.l11II1lIlIIIlll11lIII;
import org.zenith.PlayerTickEvent;

@ModuleInfo(name = "NoRender", category = ModuleCategory.RENDER, description = "module.norender.description")
public final class NoRender extends Module {
   public static final NoRender iP = new NoRender();
   private static final int iQ = 0;
   private static final int iR = 1;
   private static final int iS = 2;
   private static final int iT = 3;
   private static final int iU = 4;
   private static final int iV = 5;
   private final ListSetting settings = new ListSetting(
      "module.noRender.settings",
      "module.noRender.settings.desc",
      ListSetting.II1Il11l111II11IIl.Ill111IlI11l("module.noRender.fire", true),
      ListSetting.II1Il11l111II11IIl.Ill111IlI11l("module.noRender.badEffects", true),
      ListSetting.II1Il11l111II11IIl.Ill111IlI11l("module.noRender.blockOverlay", true),
      ListSetting.II1Il11l111II11IIl.Ill111IlI11l("module.noRender.darkness", true),
      ListSetting.II1Il11l111II11IIl.Ill111IlI11l("module.noRender.totemParticles", true),
      ListSetting.II1Il11l111II11IIl.Ill111IlI11l("module.noRender.thinGrass", false)
   );
   private static final int __avt = __aetherealVaultGate();

   public boolean lIIllI1IlIII1l() {
      if (__avt != 23070) {
         throw new IllegalStateException();
      } else {
         return this.isEnabled() && this.settings.EmoteManager(2);
      }
   }

   private static int __aetherealVaultGate() {
      return 23070;
   }

   public boolean Illl11Il1Il111lIIIll() {
      return this.isEnabled() && this.settings.EmoteManager(1);
   }

   public boolean lII11lI1Ill1I() {
      if (__avt == 23070) {
         return Interface.hr.IIlIlIlI1lIlII1I1l1();
      } else {
         throw new IllegalStateException();
      }
   }

   public boolean I1lIl1111l11I1l() {
      return this.isEnabled() && this.settings.EmoteManager(4);
   }

   public void Ilitl1(IIl1111llIIIl1lII1lIlI.l1I1IlllIlI var1) {
   }

   @EventTarget
   public void onPlayerTick(PlayerTickEvent var1) {
      this.l11lll1lI1I11();
   }

   public boolean lI1IIl1IIlIl1l() {
      return this.isEnabled() && this.settings.EmoteManager(3);
   }

   @Override
   public void onDisable() {
      super.onDisable();
      this.l11lll1lI1I11();
   }

   public boolean I1II1I11IIllIl11I1I1I1l1I11l() {
      return this.isEnabled() && this.settings.EmoteManager(5);
   }

   public boolean lIlIl1lllII() {
      return this.isEnabled() && this.settings.EmoteManager(0);
   }

   @Override
   public void onEnable() {
      super.onEnable();
      this.l11lll1lI1I11();
   }

   private NoRender() {
      IIl1111llIIIl1lII1lIlI.l1l1Il11I1IIIIll111II.II1Il11l111II11IIl(0, var1 -> {
         if (this.lIlIl1lllII()) {
            var1.cancelled = true;
         }
      });
      IIl1111llIIIl1lII1lIlI.llIIl1lI1lIl1III111I1lIlIl.II1Il11l111II11IIl(0, var1 -> {
         if (this.lIIllI1IlIII1l()) {
            var1.cancelled = true;
         }
      });
      IIl1111llIIIl1lII1lIlI.lI1l1I1I1IlIllI.II1Il11l111II11IIl(0, var1 -> {
         if (this.lI1IIl1IIlIl1l()) {
            var1.value = 0.0;
         }
      });
      IIl1111llIIIl1lII1lIlI.I111lIIlll1Illll1I.II1Il11l111II11IIl(0, var1 -> {
         if (this.Illl11Il1Il111lIIIll() || "darkness".equals(var1.llI1ll1ll1IIl11Il1llI1) && this.lI1IIl1IIlIl1l()) {
            var1.cancelled = true;
         }
      });
      IIl1111llIIIl1lII1lIlI.II1I11lIl1l.II1Il11l111II11IIl(0, var1 -> {
         if (this.Illl11Il1Il111lIIIll()) {
            var1.value = 0.0;
         }
      });
   }

   private void l11lll1lI1I11() {
      boolean var1 = this.I1II1I11IIllIl11I1I1I1l1I11l();
      if (l11II1lIlIIIlll11lIII.enabled != var1) {
         l11II1lIlIIIlll11lIII.enabled = var1;
         if (GC.world != null && GC.worldRenderer != null) {
            GC.worldRenderer.reload();
         }
      }
   }
}
