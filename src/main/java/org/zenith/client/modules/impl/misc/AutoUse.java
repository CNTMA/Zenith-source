package org.zenith.client.modules.impl.misc;

import com.darkmagician6.eventapi.EventTarget;
import java.util.List;
import java.util.function.Predicate;
import net.minecraft.component.DataComponentTypes;
import net.minecraft.component.type.PotionContentsComponent;
import net.minecraft.entity.effect.StatusEffectInstance;
import net.minecraft.entity.effect.StatusEffects;
import net.minecraft.entity.player.PlayerInventory;
import net.minecraft.item.ItemStack;
import net.minecraft.item.Items;
import net.minecraft.item.consume.UseAction;
import net.minecraft.potion.Potion;
import net.minecraft.potion.Potions;
import net.minecraft.registry.entry.RegistryEntry;
import net.minecraft.screen.slot.Slot;
import net.minecraft.util.Hand;
import org.zenith.ModuleInfo;
import org.zenith.ModuleCategory;
import org.zenith.ListSetting;
import org.zenith.IllIlII1l1IIII11lllll1III1;
import org.zenith.Module;
import org.zenith.l1lII1IllIII;
import org.zenith.lII11l11I1lIl11II11II1Il1lll;
import org.zenith.PlayerTickEvent;
import project.weye.metadata.Allow2Generation;
import project.weye.metadata.Allow2Generation.GenerationLevel;

@ModuleInfo(name = "AutoUse", category = ModuleCategory.MISC, description = "module.autouse.description")
@Allow2Generation(level = GenerationLevel.FAST)
public final class AutoUse extends Module {
   public static final AutoUse l11l111I111 = new AutoUse();
   private final ListSetting lIlllIllIl1Ill1lIll1 = ListSetting.II1Il11l111II11IIl(
      "module.autoUse.mode", "", List.of("module.autoUse.invisibility", "module.autoUse.food")
   );
   private int Il1IlIl1l = -1;
   private int l1IIlIIIIll11Illl = -1;
   private boolean usingItem;
   private static final int __avt = __aetherealVaultGate();

   private AutoUse() {
   }

   @EventTarget(0)
   public void onPlayerTick(PlayerTickEvent var1) {
      if (__avt == 23070) {
         if (GC.player == null || GC.world == null || GC.interactionManager == null) {
            this.lII1l1I1II1l1111ll1();
         } else if (this.usingItem) {
            if (!GC.player.isUsingItem()) {
               this.I1l11Ill11lII1lIIlIII();
            }
         } else if (!GC.player.isUsingItem()) {
            if (!this.lIlllIllIl1Ill1lIll1.EmoteManager(0) || GC.player.isInvisible() || !this.MojangApi(this::lIIl1llIlI1I11Il1I1Illll)
               )
             {
               if (this.lIlllIllIl1Ill1lIll1.EmoteManager(1) && GC.player.getHungerManager().getFoodLevel() <= 7) {
                  this.MojangApi(var0 -> var0.getUseAction() == UseAction.EAT);
               }
            }
         }
      } else {
         throw new IllegalStateException();
      }
   }

   @EventTarget(0)
   public void II1Il11l111II11IIl(lII11l11I1lIl11II11II1Il1lll var1) {
      if (this.usingItem && GC.player != null && GC.player.isUsingItem()) {
         var1.cancel();
      }
   }

   @Override
   public void onDisable() {
      if (__avt == 23070) {
         if (this.usingItem && GC.player != null && GC.interactionManager != null && GC.player.isUsingItem()) {
            GC.interactionManager.stopUsingItem(GC.player);
         }

         this.I1l11Ill11lII1lIIlIII();
         super.onDisable();
      } else {
         throw new IllegalStateException();
      }
   }

   private boolean lIIl1llIlI1I11Il1I1Illll(ItemStack var1) {
      if (!var1.isOf(Items.POTION) && !var1.isOf(Items.SPLASH_POTION) && !var1.isOf(Items.LINGERING_POTION)) {
         return false;
      }

      PotionContentsComponent var2 = (PotionContentsComponent)var1.get(DataComponentTypes.POTION_CONTENTS);
      if (var2 == null) {
         return false;
      }

      if (var2.potion().isPresent() && ((Potion)((RegistryEntry)var2.potion().get()).value()).equals(Potions.INVISIBILITY)) {
         return true;
      }

      for (StatusEffectInstance var4 : var2.getEffects()) {
         if (var4.getEffectType().equals(StatusEffects.INVISIBILITY)) {
            return true;
         }
      }

      return false;
   }

   private boolean MojangApi(Predicate<ItemStack> var1) {
      if (GC.player == null) {
         return false;
      }

      PlayerInventory var2 = GC.player.getInventory();
      int var3 = l1lII1IllIII.II1Il11l111II11IIl(var2x -> var1.test(var2.getStack(var2x)));
      this.Il1IlIl1l = var2.getSelectedSlot();
      if (var3 != -1) {
         var2.setSelectedSlot(var3);
      } else {
         Slot var4 = l1lII1IllIII.l1I1IIl111Il1l1l(
            var1x -> var1x.inventory instanceof PlayerInventory && var1x.getIndex() >= 9 && var1x.getIndex() < 36 && var1.test(var1x.getStack())
         );
         if (var4 == null) {
            this.lII1l1I1II1l1111ll1();
            return false;
         }

         this.l1IIlIIIIll11Illl = var4.getIndex();
         l1lII1IllIII.II1Il11l111II11IIl(var4, Hand.MAIN_HAND, false);
      }

      this.usingItem = true;
      IllIlII1l1IIII11lllll1III1.useItem(Hand.MAIN_HAND);
      if (!GC.player.isUsingItem()) {
         this.I1l11Ill11lII1lIIlIII();
      }

      return true;
   }

   private static int __aetherealVaultGate() {
      return 23070;
   }

   private void lII1l1I1II1l1111ll1() {
      this.Il1IlIl1l = -1;
      this.l1IIlIIIIll11Illl = -1;
      this.usingItem = false;
   }

   private void I1l11Ill11lII1lIIlIII() {
      if (GC.player != null && this.Il1IlIl1l != -1) {
         if (this.l1IIlIIIIll11Illl != -1) {
            Slot var1 = l1lII1IllIII.l1I1IIl111Il1l1l(var1x -> var1x.inventory instanceof PlayerInventory && var1x.getIndex() == this.l1IIlIIIIll11Illl);
            if (var1 != null) {
               l1lII1IllIII.II1Il11l111II11IIl(var1, this.Il1IlIl1l, true);
            }
         }

         GC.player.getInventory().setSelectedSlot(this.Il1IlIl1l);
      }

      this.lII1l1I1II1l1111ll1();
   }
}
