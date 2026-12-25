package org.zenith.client.modules.impl.combat;

import com.darkmagician6.eventapi.EventTarget;
import java.util.ArrayList;
import java.util.List;
import net.minecraft.entity.effect.StatusEffect;
import net.minecraft.entity.effect.StatusEffects;
import net.minecraft.registry.entry.RegistryEntry;
import net.minecraft.screen.PlayerScreenHandler;
import net.minecraft.util.Hand;
import org.zenith.ModuleInfo;
import org.zenith.I1IlIlIlllI1III1l1l1I1l1IlI111;
import org.zenith.ModuleCategory;
import org.zenith.Rotation;
import org.zenith.IIIII1111111I11l1l1I1l1I1lI1l;
import org.zenith.ListSetting;
import org.zenith.Il1II11111lIl1l1lllllllI11I;
import org.zenith.NumberSetting;
import org.zenith.IllIlII1l1IIII11lllll1III1;
import org.zenith.Module;
import org.zenith.lllllIIII1l1111IllI;

@ModuleInfo(name = "AutoPotion", category = ModuleCategory.COMBAT, description = "module.autopotion.description")
public final class AutoPotion extends Module {
   public static final AutoPotion l11Il1llIIlIlI1IlllI1l = new AutoPotion();
   private static final int Il111lIl1111lllIll1111 = 20;
   private final ListSetting potions = new ListSetting("module.autoPotion.potions", "module.autoPotion.potions.desc");
   private final ListSetting.II1Il11l111II11IIl lI1l1lIIIIll1l1I11ll = new ListSetting.II1Il11l111II11IIl(
      this.potions, "module.autoPotion.potions.strength", true
   );
   private final ListSetting.II1Il11l111II11IIl l1l1IllI1Il1I = new ListSetting.II1Il11l111II11IIl(
      this.potions, "module.autoPotion.potions.speed", true
   );
   private final ListSetting.II1Il11l111II11IIl Il1l1l11III11l11IllII11Ill = new ListSetting.II1Il11l111II11IIl(
      this.potions, "module.autoPotion.potions.fireResistance", true
   );
   private final ListSetting.II1Il11l111II11IIl lllll1I1Il11111lllII = new ListSetting.II1Il11l111II11IIl(
      this.potions, "module.autoPotion.potions.heal", false
   );
   private final NumberSetting healHealth = new NumberSetting(
      "module.autoPotion.healHealth", 10.0F, 1.0F, 20.0F, 0.5F, "module.autoPotion.healHealth.desc", "hp", this.lllll1I1Il11111lllII::isEnabled
   );
   private int IllI1lI1II1ll111l1l;
   private int I1IlI11I11;
   private static final int __avt = __aetherealVaultGate();

   @Override
   public void onEnable() {
      if (__avt == 23070) {
         this.IllI1lI1II1ll111l1l = 20;
         this.I1IlI11I11 = 0;
         super.onEnable();
      } else {
         throw new IllegalStateException();
      }
   }

   private List<Integer> lI11l1Il11l1l1lIllI1lII() {
      ArrayList var1 = new ArrayList();
      this.II1Il11l111II11IIl(var1, this.lI1l1lIIIIll1l1I11ll, StatusEffects.STRENGTH);
      this.II1Il11l111II11IIl(var1, this.l1l1IllI1Il1I, StatusEffects.SPEED);
      this.II1Il11l111II11IIl(var1, this.Il1l1l11III11l11IllII11Ill, StatusEffects.FIRE_RESISTANCE);
      if (this.lllll1I1Il11111lllII.isEnabled()
         && GC.player.getHealth() + GC.player.getAbsorptionAmount() <= this.healHealth.IlIIl1IIl1IlI1IIl1Il1()) {
         int var2 = I1IlIlIlllI1III1l1l1I1l1IlI111.l11IllI1I11(
            var0 -> I1IlIlIlllI1III1l1l1I1l1IlI111.IlI11I1111I(var0) && I1IlIlIlllI1III1l1l1I1l1IlI111.l1I1IlllIlI(var0, StatusEffects.INSTANT_HEALTH)
         );
         if (var2 != -1 && !var1.contains(var2)) {
            var1.add(var2);
         }
      }

      return var1;
   }

   @EventTarget
   public void l1I1IlllIlI(Il1II11111lIl1l1lllllllI11I var1) {
      if (!this.IIII1I1III1lll1()) {
         this.I1IlI11I11 = 0;
      } else {
         this.IllI1lI1II1ll111l1l++;
         if (this.IllI1lI1II1ll111l1l >= 20) {
            List var2 = this.lI11l1Il11l1l1lIllI1lII();
            if (var2.isEmpty()) {
               this.I1IlI11I11 = 0;
            } else {
               Rotation var3 = GA.II1lllll1Il1Il11II();
               Rotation var4 = GA.I1IllIIlI1lI1111IllI();
               if (var3 != null && !(var3.lIl11l1I1lllI1I1l() < 89.0F) && var4 != null && !(var4.lIl11l1I1lllI1I1l() < 89.0F)) {
                  if (this.I1IlI11I11++ >= 1) {
                     int var5 = GC.player.getInventory().getSelectedSlot();
                     boolean var6 = false;

                     for (int var8 : var2) {
                        if (I1IlIlIlllI1III1l1l1I1l1IlI111.IlI11I1111I(GC.player.getInventory().getStack(var8))) {
                           if (var8 < 9) {
                              I1IlIlIlllI1III1l1l1I1l1IlI111.selectSlot(var8);
                              IllIlII1l1IIII11lllll1III1.useItem(Hand.MAIN_HAND);
                           } else {
                              I1IlIlIlllI1III1l1l1I1l1IlI111.selectSlot(var5);
                              I1IlIlIlllI1III1l1l1I1l1IlI111.lllI1IIllI1II1(var8, var5);
                              IllIlII1l1IIII11lllll1III1.useItem(Hand.MAIN_HAND);
                              I1IlIlIlllI1III1l1l1I1l1IlI111.lllI1IIllI1II1(var8, var5);
                           }

                           var6 = true;
                        }
                     }

                     I1IlIlIlllI1III1l1l1I1l1IlI111.selectSlot(var5);
                     this.I1IlI11I11 = 0;
                     if (var6) {
                        this.IllI1lI1II1ll111l1l = 0;
                     }
                  }
               } else {
                  this.I1IlI11I11 = 0;
               }
            }
         }
      }
   }

   private boolean IIII1I1III1lll1() {
      return GC.player != null
         && GC.world != null
         && GC.interactionManager != null
         && GC.getNetworkHandler() != null
         && !GC.player.isGliding()
         && !GC.player.isUsingItem()
         && GC.player.currentScreenHandler instanceof PlayerScreenHandler;
   }

   @EventTarget
   public void l1lll11l1l(IIIII1111111I11l1l1I1l1I1lI1l var1) {
      if (this.IIII1I1III1lll1() && this.IllI1lI1II1ll111l1l >= 20 && !this.lI11l1Il11l1l1lIllI1lII().isEmpty()) {
         Rotation var2 = new Rotation(GC.player.getYaw(), 90.0F);
         GA.II1Il11l111II11IIl(new lllllIIII1l1111IllI(var2, () -> var2, GB.IIIl11IIII11llIIl111l()), 8, this);
      }
   }

   private void II1Il11l111II11IIl(List<Integer> var1, ListSetting.II1Il11l111II11IIl var2, RegistryEntry<StatusEffect> var3) {
      if (var2.isEnabled() && !GC.player.hasStatusEffect(var3)) {
         int var4 = I1IlIlIlllI1III1l1l1I1l1IlI111.l11IllI1I11(
            var1x -> I1IlIlIlllI1III1l1l1I1l1IlI111.IlI11I1111I(var1x) && I1IlIlIlllI1III1l1l1I1l1IlI111.l1I1IlllIlI(var1x, var3)
         );
         if (var4 != -1 && !var1.contains(var4)) {
            var1.add(var4);
         }
      }
   }

   private AutoPotion() {
   }

   private static int __aetherealVaultGate() {
      return 23070;
   }

   @Override
   public void onDisable() {
      if (__avt == 23070) {
         this.I1IlI11I11 = 0;
         super.onDisable();
      } else {
         throw new IllegalStateException();
      }
   }
}
