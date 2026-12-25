package org.zenith.client.modules.impl.render;

import com.darkmagician6.eventapi.EventTarget;
import java.util.List;
import net.minecraft.client.option.Perspective;
import net.minecraft.util.math.MathHelper;
import org.zenith.ModuleInfo;
import org.zenith.I1IIlll1lIlI11lll11l11lI1l;
import org.zenith.ModuleCategory;
import org.zenith.Rotation;
import org.zenith.ListSetting;
import org.zenith.NumberSetting;
import org.zenith.KeybindSetting;
import org.zenith.IllIlII1l1IIII11lllll1III1;
import org.zenith.Module;
import org.zenith.KeyEvent;
import org.zenith.l1I1lII1llI1Il1I11lII1lll;
import org.zenith.l1II1IlIlIlIlI11I1;
import org.zenith.BooleanSetting;
import org.zenith.lIlIIlI1IlllI11;
import org.zenith.llllII1lIII1I1ll1lIIIl;
import org.zenith.lllll1l1IlIIIIIIIlIlII11;

@ModuleInfo(name = "CameraTweaks", description = "module.cameratweaks.description", category = ModuleCategory.MISC)
public final class CameraTweaks extends Module {
   public static final CameraTweaks M = new CameraTweaks();
   private float O = 110.0F;
   private float Q = 30.0F;
   private float R = 30.0F;
   private Perspective ll1Il1l111lIlI1llI;
   private Rotation llll1Il11Il1II11Ill1I1l1II;
   private final ListSetting S = ListSetting.II1Il11l111II11IIl(
      "module.cameraTweaks.multiSetting",
      "module.cameraTweaks.multiSetting.desc",
      List.of("module.cameraTweaks.ratio", "module.cameraTweaks.clip", "module.cameraTweaks.distance")
   );
   private final NumberSetting ratioSetting = new NumberSetting(
      "module.cameraTweaks.ratioSetting",
      1.0F,
      0.1F,
      2.0F,
      0.1F,
      "module.cameraTweaks.ratioSetting.desc",
      "x",
      () -> this.S.EmoteManager(0),
      null
   );
   private final NumberSetting U = new NumberSetting(
      "module.cameraTweaks.distanceSetting",
      3.0F,
      2.0F,
      5.0F,
      0.5F,
      "module.cameraTweaks.distanceSetting.desc",
      "b",
      () -> this.S.EmoteManager(2),
      null
   );
   private final KeybindSetting zoomSetting = new KeybindSetting("module.cameraTweaks.zoomSetting", "module.cameraTweaks.zoomSetting.desc");
   private final KeybindSetting freeLookSetting = new KeybindSetting("module.cameraTweaks.freeLookSetting", "module.cameraTweaks.freeLookSetting.desc");
   private final BooleanSetting freeLookClip = new BooleanSetting("module.cameraTweaks.freeLookClip", "module.cameraTweaks.freeLookClip.desc", true);
   private static final int __avt = __aetherealVaultGate();

   @EventTarget
   public void II1Il11l111II11IIl(l1II1IlIlIlIlI11I1 var1) {
      if (__avt == 23070) {
         if (IllIlII1l1IIII11lllll1III1.IllI1l1l1(this.zoomSetting)) {
            this.O = (int)MathHelper.clamp(this.O - var1.ll1llIll1l1lllI1I1llI1II() * 10.0, 10.0, ((Integer)GC.options.getFov().getValue()).intValue());
            var1.setCancelled(true);
         }
      } else {
         throw new IllegalStateException();
      }
   }

   @EventTarget
   public void II1Il11l111II11IIl(l1I1lII1llI1Il1I11lII1lll var1) {
      if (this.S.EmoteManager(0)) {
         var1.l11II1IIl1IIlIll1IIl(this.ratioSetting.IlIIl1IIl1IlI1IIl1Il1());
         var1.setCancelled(true);
      }
   }

   @EventTarget
   public void II1Il11l111II11IIl(llllII1lIII1I1ll1lIIIl var1) {
      if (IllIlII1l1IIII11lllll1III1.IllI1l1l1(this.freeLookSetting)) {
         if (GC.options.getPerspective().isFirstPerson()) {
            GC.options.setPerspective(Perspective.THIRD_PERSON_BACK);
         }
      } else if (this.ll1Il1l111lIlI1llI != null) {
         GC.options.setPerspective(this.ll1Il1l111lIlI1llI);
         this.ll1Il1l111lIlI1llI = null;
      }

      if (this.zoomSetting.isVisible()) {
         var1.SkullItemFilter(
            (int)MathHelper.clamp(
               (this.Q = lIlIIlI1IlllI11.II1Il11l111II11IIl(1.6, this.Q, this.O)) + 1.0F, 10.0F, ((Integer)GC.options.getFov().getValue()).intValue()
            )
         );
         var1.cancel();
      }
   }

   @EventTarget
   public void II1Il11l111II11IIl(I1IIlll1lIlI11lll11l11lI1l var1) {
      boolean var2 = this.llll1Il11Il1II11Ill1I1l1II != null || IllIlII1l1IIII11lllll1III1.IllI1l1l1(this.freeLookSetting);
      boolean var3 = this.S.EmoteManager(1) || var2 && this.freeLookClip.isEnabled();
      var1.I1l11IIlIIIll1l1lI1II(var3);
      if (this.S.EmoteManager(2)) {
         var1.l1I1IIl111Il1l1l(this.U.IlIIl1IIl1IlI1IIl1Il1() * var1.II1l11I11I1IIlIlII11l11l() / 4.0F);
      }

      if (this.llll1Il11Il1II11Ill1I1l1II != null) {
         var1.l1I1IlllIlI(this.llll1Il11Il1II11Ill1I1l1II);
      }

      if (var3 || this.S.EmoteManager(2) || this.llll1Il11Il1II11Ill1I1l1II != null) {
         var1.cancel();
      }
   }

   private CameraTweaks() {
   }

   @EventTarget
   public void onKey(KeyEvent var1) {
      if (__avt == 23070) {
         if (GC.currentScreen == null) {
            if (var1.l1IIIIl1lII1IlIIIll1(this.zoomSetting.getKeyCode())) {
               this.O = Math.min(this.R, (Integer)GC.options.getFov().getValue() - 20);
            }

            if (var1.l1I1IlllIlI(this.zoomSetting.getKeyCode(), true)) {
               this.R = this.O;
               this.O = ((Integer)GC.options.getFov().getValue()).intValue();
            }

            if (var1.l1IIIIl1lII1IlIIIll1(this.freeLookSetting.getKeyCode())) {
               this.ll1Il1l111lIlI1llI = GC.options.getPerspective();
            }
         }
      } else {
         throw new IllegalStateException();
      }
   }

   private static int __aetherealVaultGate() {
      return 23070;
   }

   @EventTarget
   public void l1I1IlllIlI(lllll1l1IlIIIIIIIlIlII11 var1) {
      if (IllIlII1l1IIII11lllll1III1.IllI1l1l1(this.freeLookSetting)) {
         Rotation var2 = this.llll1Il11Il1II11Ill1I1l1II != null
            ? this.llll1Il11Il1II11Ill1I1l1II
            : new Rotation(GC.player.getYaw(), GC.player.getPitch());
         this.llll1Il11Il1II11Ill1I1l1II = new Rotation(
            (float)(var2.I1lIlI1lI11I1lIIII() + var1.lllllIIll1Ill11l1111l1l11() * 0.15F),
            (float)MathHelper.clamp(var2.lIl11l1I1lllI1I1l() + var1.I1Ill1Il1I1lIlIIIl11llI() * 0.15F, -90.0, 90.0)
         );
         var1.setCancelled(true);
      } else {
         this.llll1Il11Il1II11Ill1I1l1II = null;
      }
   }
}
