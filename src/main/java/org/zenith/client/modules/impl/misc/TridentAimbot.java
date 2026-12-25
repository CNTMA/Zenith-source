package org.zenith.client.modules.impl.misc;

import com.darkmagician6.eventapi.EventTarget;
import net.minecraft.enchantment.EnchantmentHelper;
import net.minecraft.entity.LivingEntity;
import net.minecraft.item.ItemStack;
import net.minecraft.item.TridentItem;
import org.zenith.ModuleInfo;
import org.zenith.ModuleCategory;
import org.zenith.II1Il11l111II11IIl;
import org.zenith.Rotation;
import org.zenith.IIIII1111111I11l1l1I1l1I1lI1l;
import org.zenith.IIIlI11IllIIlIllII1l1;
import org.zenith.ListSetting;
import org.zenith.NumberSetting;
import org.zenith.Module;
import org.zenith.BooleanSetting;
import org.zenith.lllllIIII1l1111IllI;

@ModuleInfo(name = "TridentAimbot", description = "module.tridentaimbot.description", category = ModuleCategory.COMBAT, llIIl1lllllII = true)
public final class TridentAimbot extends Module {
   public static final TridentAimbot lIIll1lll1 = new TridentAimbot();
   private final ListSetting targetTypeSetting = new ListSetting(
      "module.aura.targetTypeSetting",
      "module.aura.targetTypeSetting.desc",
      ListSetting.II1Il11l111II11IIl.Ill111IlI11l("module.aura.targetPlayers", true),
      ListSetting.II1Il11l111II11IIl.Ill111IlI11l("module.aura.noarmor", true),
      ListSetting.II1Il11l111II11IIl.Ill111IlI11l("module.aura.targetHostile", false),
      ListSetting.II1Il11l111II11IIl.Ill111IlI11l("module.aura.targetPeaceful", false)
   );
   private final NumberSetting distance = new NumberSetting(
      "module.bowAimBot.distance", 64.0F, 8.0F, 128.0F, 1.0F, "module.bowAimBot.distance.desc", "b"
   );
   private final NumberSetting fov = new NumberSetting(
      "module.bowAimBot.fov", 60.0F, 5.0F, 180.0F, 5.0F, "module.bowAimBot.fov.desc", "°"
   );
   private final NumberSetting predict = new NumberSetting(
      "module.bowAimBot.predict", 1.0F, 0.0F, 10.0F, 1.0F, "module.bowAimBot.predict.desc", "t"
   );
   private final BooleanSetting ping = new BooleanSetting("module.bowAimBot.ping", "module.bowAimBot.ping.desc", true);
   private final BooleanSetting inheritMotion = new BooleanSetting("module.bowAimBot.inheritMotion", "module.bowAimBot.inheritMotion.desc", true);
   private LivingEntity IllIlllII1II1111Ill1l1I;
   private static final int __avt = __aetherealVaultGate();

   private boolean lIllllII11IIIll11I(ItemStack var1) {
      return EnchantmentHelper.getTridentSpinAttackStrength(var1, GC.player) <= 0.0F && !var1.willBreakNextUse();
   }

   @Override
   public void onDisable() {
      if (__avt == 23070) {
         super.onDisable();
         this.IllIlllII1II1111Ill1l1I = null;
      } else {
         throw new IllegalStateException();
      }
   }

   @EventTarget
   public void l1lll11l1l(IIIII1111111I11l1l1I1l1I1lI1l var1) {
      if (GC.player != null && GC.world != null) {
         ItemStack var2 = GC.player.getActiveItem();
         if (GC.player.isUsingItem() && var2.getItem() instanceof TridentItem && this.lIllllII11IIIll11I(var2)) {
            this.IllIlllII1II1111Ill1l1I = IIIlI11IllIIlIllII1l1.II1Il11l111II11IIl(
               this.IllIlllII1II1111Ill1l1I,
               this.targetTypeSetting.lI1ll11lll1I1Il1(),
               this.distance.IlIIl1IIl1IlI1IIl1Il1(),
               this.fov.IlIIl1IIl1IlI1IIl1Il1()
            );
            if (this.IllIlllII1II1111Ill1l1I != null) {
               IIIlI11IllIIlIllII1l1.IllI1l1l1 var3 = new IIIlI11IllIIlIllII1l1.lIIl11l111lIIl1ll()
                  .II1Il11l111II11IIl(1, 2.5, 0.99F, this.inheritMotion.isEnabled());
               int var4 = 1
                  + (this.ping.isEnabled() ? IIIlI11IllIIlIllII1l1.I1111llIIIl1I11lII() : 0)
                  + (int)this.predict.IlIIl1IIl1IlI1IIl1Il1();
               IIIlI11IllIIlIllII1l1.l1IIl11lI var5 = IIIlI11IllIIlIllII1l1.l1I1IlllIlI(
                  var3, new IIIlI11IllIIlIllII1l1.I1lIIII1III1lIlIl1l(this.IllIlllII1II1111Ill1l1I), var4
               );
               if (var5 != null) {
                  Rotation var6 = GB.II1Il11l111II11IIl(GB.IIIl11IIII11llIIl111l(), var5.rotation());
                  II1Il11l111II11IIl.l1I1IlllIlI()
                     .PotionItemFilter()
                     .II1Il11l111II11IIl(new lllllIIII1l1111IllI(var6, () -> var6, GB.IIIl11IIII11llIIl111l()), 20, this);
               }
            }
         } else {
            this.IllIlllII1II1111Ill1l1I = null;
         }
      }
   }

   private static int __aetherealVaultGate() {
      return 23070;
   }

   public LivingEntity l1IlI11ll1l11II11() {
      if (__avt == 23070) {
         return this.IllIlllII1II1111Ill1l1I;
      } else {
         throw new IllegalStateException();
      }
   }

   private TridentAimbot() {
   }
}
