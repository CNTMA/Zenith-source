package org.zenith.client.modules.impl.misc;

import com.darkmagician6.eventapi.EventManager;
import com.darkmagician6.eventapi.EventTarget;
import net.minecraft.screen.slot.Slot;
import net.minecraft.screen.slot.SlotActionType;
import org.zenith.I111llllI1I1lllI;
import org.zenith.ModuleInfo;
import org.zenith.ModuleCategory;
import org.zenith.NumberSetting;
import org.zenith.IllIlII1l1IIII11lllll1III1;
import org.zenith.Illl1IlIlI1Il11ll11;
import org.zenith.Module;
import org.zenith.l1lI1l1111II111I11l;

@ModuleInfo(name = "ItemScroller", description = "module.itemscroller.description", category = ModuleCategory.MISC)
public final class ItemScroller extends Module {
   public static final ItemScroller l11llIIll1ll = new ItemScroller();
   private final NumberSetting scrollerSetting = new NumberSetting(
      "module.itemScroller.scrollerSetting", 100.0F, 0.0F, 200.0F, 10.0F, "module.itemScroller.scrollerSetting.desc", "ms"
   );
   private final I111llllI1I1lllI ll1I1IIlll1l1II111 = new I111llllI1I1lllI();
   private Slot Il11llIIll1 = null;
   private boolean llIll111IIlIlI1lI1l1 = false;
   private static final int __avt = __aetherealVaultGate();

   private ItemScroller() {
   }

   @Override
   public void onDisable() {
      if (__avt == 23070) {
         this.Il11llIIll1 = null;
         this.llIll111IIlIlI1lI1l1 = false;
         super.onDisable();
      } else {
         throw new IllegalStateException();
      }
   }

   private static int __aetherealVaultGate() {
      return 23070;
   }

   @EventTarget
   public void II1Il11l111II11IIl(l1lI1l1111II111I11l var1) {
      if (__avt == 23070) {
         if (GC.player != null && GC.interactionManager != null) {
            boolean var2 = IllIlII1l1IIII11lllll1III1.II1Il11l111II11IIl(GC.options.sneakKey.getDefaultKey());
            boolean var3 = IllIlII1l1IIII11lllll1III1.II1Il11l111II11IIl(GC.options.dropKey.getDefaultKey());
            boolean var4 = IllIlII1l1IIII11lllll1III1.II1Il11l111II11IIl(GC.options.attackKey.getDefaultKey());
            SlotActionType var5 = !var2 ? null : (var3 ? SlotActionType.THROW : (var4 ? SlotActionType.QUICK_MOVE : null));
            Slot var6 = var1.lI11lll1ll11I();
            if (var5 == null) {
               this.llIll111IIlIlI1lI1l1 = false;
               this.Il11llIIll1 = null;
            } else if (!this.llIll111IIlIlI1lI1l1) {
               this.llIll111IIlIlI1lI1l1 = true;
               this.Il11llIIll1 = var6;
               this.ll1I1IIlll1l1II111.reset();
            } else if (var6 != null && var6 != this.Il11llIIll1) {
               if (var6.hasStack() && var6.canTakeItems(GC.player)) {
                  if (GC.player.currentScreenHandler.getCursorStack().isEmpty()) {
                     if (this.ll1I1IIlll1l1II111.l1lll1lllI1I11(this.scrollerSetting.IlIIl1IIl1IlI1IIl1Il1())) {
                        this.Il11llIIll1 = var6;
                        this.ll1I1IIlll1l1II111.reset();
                        int var7 = GC.player.currentScreenHandler.syncId;
                        int var8 = var5 == SlotActionType.THROW ? 1 : 0;
                        Illl1IlIlI1Il11ll11 var9 = new Illl1IlIlI1Il11ll11(var7, var6.id, var8, var5);
                        EventManager.call(var9);
                        if (!var9.isCancelled()) {
                           GC.interactionManager.clickSlot(var7, var6.id, var8, var5, GC.player);
                        }
                     }
                  }
               }
            }
         }
      } else {
         throw new IllegalStateException();
      }
   }
}
