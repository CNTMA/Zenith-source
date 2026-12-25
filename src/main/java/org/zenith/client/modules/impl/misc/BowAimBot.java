package org.zenith.client.modules.impl.misc;

import com.darkmagician6.eventapi.EventTarget;
import net.fabricmc.fabric.api.client.keybinding.v1.KeyBindingHelper;
import net.minecraft.component.DataComponentTypes;
import net.minecraft.component.type.ChargedProjectilesComponent;
import net.minecraft.entity.LivingEntity;
import net.minecraft.item.BowItem;
import net.minecraft.item.CrossbowItem;
import net.minecraft.item.ItemStack;
import net.minecraft.item.Items;
import net.minecraft.item.consume.UseAction;
import net.minecraft.util.math.Vec3d;
import org.zenith.ModuleInfo;
import org.zenith.ModuleCategory;
import org.zenith.II1Il11l111II11IIl;
import org.zenith.Rotation;
import org.zenith.IIIII1111111I11l1l1I1l1I1lI1l;
import org.zenith.IIIlI11IllIIlIllII1l1;
import org.zenith.ListSetting;
import org.zenith.NumberSetting;
import org.zenith.IllIlII1l1IIII11lllll1III1;
import org.zenith.Module;
import org.zenith.BooleanSetting;
import org.zenith.lllllIIII1l1111IllI;
import project.weye.metadata.Allow2Generation;
import project.weye.metadata.Allow2Generation.GenerationLevel;

@ModuleInfo(name = "BowAimBot", description = "module.bowaimbot.description", category = ModuleCategory.COMBAT, llIIl1lllllII = true)
@Allow2Generation(level = GenerationLevel.FAST)
public final class BowAimBot extends Module {
   public static final BowAimBot lllI1l11III = new BowAimBot();
   private static final float lIl1l1Ill1I1II11I1 = 3.15F;
   private static final int l1lIIlI1Il1I1l111 = 3;
   private static final int I1l1Illll11lIII11lllll1I = 20;
   private static final int lI1IIII11l11IIl111 = 1;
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
   private final BooleanSetting autoShoot = new BooleanSetting("module.bowAimBot.autoShoot", "module.bowAimBot.autoShoot.desc", true);
   private final NumberSetting shotCharge = new NumberSetting(
      "module.bowAimBot.shotCharge", 20.0F, 3.0F, 20.0F, 1.0F, "module.bowAimBot.shotCharge.desc", "t", this.autoShoot::isEnabled
   );
   private final BooleanSetting crossbow = new BooleanSetting("module.bowAimBot.crossbow", "module.bowAimBot.crossbow.desc", true);
   private LivingEntity IllIlllII1II1111Ill1l1I;
   private boolean Il1l11lll11lII1I11IllIll;
   private static final int __avt = __aetherealVaultGate();

   public LivingEntity II1Il1III11111Ill() {
      return null;
   }

   private void ll1llll1l1Ill1lIIl1I1II1I111lI() {
      int var1 = GC.player.getItemUseTime();
      LivingEntity var2 = this.IIl11Ill();
      IIIlI11IllIIlIllII1l1.I1lIIII1III1lIlIl1l var3 = var2 == null ? null : new IIIlI11IllIIlIllII1l1.I1lIIII1III1lIlIl1l(var2);
      IIIlI11IllIIlIllII1l1.lIIl11l111lIIl1ll var4 = new IIIlI11IllIIlIllII1l1.lIIl11l111lIIl1ll();
      if (GC.currentScreen == null && this.II1Il11l111II11IIl(var1, var3, var4)) {
         GC.options.useKey.setPressed(false);
         this.Il1l11lll11lII1I11IllIll = true;
         if (var3 != null) {
            this.I11I111l1l11IIlIll1l1l1I1lIl1();
         }
      } else if (var3 != null) {
         IIIlI11IllIIlIllII1l1.l1IIl11lI var5 = this.l1I1IlllIlI(var3, var4, Math.max(var1 + 1, this.l11I11ll1I11lIII1ll11IIll1I()));
         if (var5 != null) {
            this.I1l1llll1llIlIl1II11II(var5.rotation());
         }
      }
   }

   private void I11I111l1l11IIlIll1l1l1I1lIl1() {
      this.I1l1llll1llIlIl1II11II(new Rotation(GC.player.lastYawClient, GC.player.lastPitchClient));
   }

   private IIIlI11IllIIlIllII1l1.l1IIl11lI l1I1IlllIlI(IIIlI11IllIIlIllII1l1.I1lIIII1III1lIlIl1l var1, IIIlI11IllIIlIllII1l1.lIIl11l111lIIl1ll var2, int var3) {
      int var4 = this.IlllIl1IIII(1);
      IIIlI11IllIIlIllII1l1.l1IIl11lI var5 = IIIlI11IllIIlIllII1l1.l1I1IlllIlI(this.II1Il11l111II11IIl(var2, 1, var3), var1, var4);
      if (var5 == null && var3 < 20) {
         var5 = IIIlI11IllIIlIllII1l1.l1I1IlllIlI(this.II1Il11l111II11IIl(var2, 1, 20), var1, var4);
      }

      return var5;
   }

   private boolean II1Il11l111II11IIl(IIIlI11IllIIlIllII1l1.I1lIIII1III1lIlIl1l var1, IIIlI11IllIIlIllII1l1.lIIl11l111lIIl1ll var2, int var3) {
      IIIlI11IllIIlIllII1l1.IllI1l1l1 var4 = this.II1Il11l111II11IIl(var2, 0, var3);
      Rotation var5 = new Rotation(GC.player.lastYawClient, GC.player.lastPitchClient);
      return IIIlI11IllIIlIllII1l1.II1Il11l111II11IIl(var4, var5, var1, this.IlllIl1IIII(0)) > 0;
   }

   private void I1l1llll1llIlIl1II11II(Rotation var1) {
      Rotation var2 = GB.II1Il11l111II11IIl(GB.IIIl11IIII11llIIl111l(), var1);
      II1Il11l111II11IIl.l1I1IlllIlI()
         .PotionItemFilter()
         .II1Il11l111II11IIl(new lllllIIII1l1111IllI(var2, () -> var2, GB.lIll1I111lIll1ll1II1I1II()), 20, this);
   }

   private int IlllIl1IIII(int var1) {
      return var1
         + (this.ping.isEnabled() ? IIIlI11IllIIlIllII1l1.I1111llIIIl1I11lII() : 0)
         + (int)this.predict.IlIIl1IIl1IlI1IIl1Il1();
   }

   private int l11I11ll1I11lIII1ll11IIll1I() {
      int var1 = this.autoShoot.isEnabled() ? (int)this.shotCharge.IlIIl1IIl1IlI1IIl1Il1() : 20;
      return var1 >= 20 ? 21 : var1;
   }

   @EventTarget
   public void l1lll11l1l(IIIII1111111I11l1l1I1l1I1lI1l var1) {
      if (GC.player != null && GC.world != null) {
         if (this.Il1l11lll11lII1I11IllIll) {
            this.Il1l11lll11lII1I11IllIll = false;
            this.lI1l1lIIIIl1l1IIIIl1111lIIl();
         }

         if (GC.player.isUsingItem() && GC.player.getActiveItem().getItem() instanceof BowItem) {
            this.ll1llll1l1Ill1lIIl1I1II1I111lI();
         } else if (this.autoShoot.isEnabled() && GC.currentScreen == null && this.I1111I1lIIIl1IIlllI1lII11IIII() && this.II1Il1III11111Ill_R1()) {
            this.lll1lIl1ll11();
         } else if (this.crossbow.isEnabled() && GC.currentScreen == null && this.I1111I1lIIIl1IIlllI1lII11IIII() && !GC.player.isUsingItem()) {
            this.Il1111I11IIlI11lIII();
         } else {
            this.IllIlllII1II1111Ill1l1I = null;
         }
      }
   }

   private boolean I1111I1lIIIl1IIlllI1lII11IIII() {
      return IllIlII1l1IIII11lllll1III1.II1Il11l111II11IIl(KeyBindingHelper.getBoundKeyOf(GC.options.useKey));
   }

   private boolean II1Il11l111II11IIl(int var1, IIIlI11IllIIlIllII1l1.I1lIIII1III1lIlIl1l var2, IIIlI11IllIIlIllII1l1.lIIl11l111lIIl1ll var3) {
      return this.autoShoot.isEnabled() && var2 != null
         ? var1 >= this.l11I11ll1I11lIII1ll11IIll1I() && this.II1Il11l111II11IIl(var2, var3, var1)
         : false;
   }

   public LivingEntity l1IlI11ll1l11II11() {
      if (__avt == 23070) {
         return this.IllIlllII1II1111Ill1l1I;
      } else {
         throw new IllegalStateException();
      }
   }

   private ItemStack I111111IllI1I11l111() {
      ItemStack var1 = GC.player.getMainHandStack();
      if (var1.getItem() instanceof CrossbowItem) {
         return CrossbowItem.isCharged(var1) ? var1 : null;
      }

      ItemStack var2 = GC.player.getOffHandStack();
      return l1lll1lllI1I11(var1) && var2.getItem() instanceof CrossbowItem && CrossbowItem.isCharged(var2) ? var2 : null;
   }

   private static boolean l1lll1lllI1I11(ItemStack var0) {
      return var0.getUseAction() == UseAction.NONE;
   }

   private void lll1lIl1ll11() {
      LivingEntity var1 = this.IIl11Ill();
      if (var1 != null) {
         IIIlI11IllIIlIllII1l1.l1IIl11lI var2 = this.l1I1IlllIlI(
            new IIIlI11IllIIlIllII1l1.I1lIIII1III1lIlIl1l(var1), new IIIlI11IllIIlIllII1l1.lIIl11l111lIIl1ll(), this.l11I11ll1I11lIII1ll11IIll1I()
         );
         if (var2 != null) {
            this.I1l1llll1llIlIl1II11II(var2.rotation());
         }
      }
   }

   private LivingEntity IIl11Ill() {
      this.IllIlllII1II1111Ill1l1I = IIIlI11IllIIlIllII1l1.II1Il11l111II11IIl(
         this.IllIlllII1II1111Ill1l1I,
         this.targetTypeSetting.lI1ll11lll1I1Il1(),
         this.distance.IlIIl1IIl1IlI1IIl1Il1(),
         this.fov.IlIIl1IIl1IlI1IIl1Il1()
      );
      return this.IllIlllII1II1111Ill1l1I;
   }

   private IIIlI11IllIIlIllII1l1.IllI1l1l1 II1Il11l111II11IIl(IIIlI11IllIIlIllII1l1.lIIl11l111lIIl1ll var1, int var2, int var3) {
      return var1.II1Il11l111II11IIl(var2, BowItem.getPullProgress(var3) * 3.0F, 0.6F, this.inheritMotion.isEnabled());
   }

   @Override
   public void onDisable() {
      if (__avt == 23070) {
         super.onDisable();
         if (this.Il1l11lll11lII1I11IllIll) {
            this.Il1l11lll11lII1I11IllIll = false;
            this.lI1l1lIIIIl1l1IIIIl1111lIIl();
         }

         this.IllIlllII1II1111Ill1l1I = null;
      } else {
         throw new IllegalStateException();
      }
   }

   private void lI1l1lIIIIl1l1IIIIl1111lIIl() {
      GC.options.useKey.setPressed(this.I1111I1lIIIl1IIlllI1lII11IIII());
   }

   private void Il1111I11IIlI11lIII() {
      ItemStack var1 = this.I111111IllI1I11l111();
      if (var1 == null) {
         this.IllIlllII1II1111Ill1l1I = null;
      } else {
         ChargedProjectilesComponent var2 = (ChargedProjectilesComponent)var1.get(DataComponentTypes.CHARGED_PROJECTILES);
         if (var2 != null && !var2.contains(Items.FIREWORK_ROCKET)) {
            LivingEntity var3 = this.IIl11Ill();
            if (var3 != null) {
               IIIlI11IllIIlIllII1l1.IllI1l1l1 var4 = new IIIlI11IllIIlIllII1l1.IllI1l1l1(
                  new IIIlI11IllIIlIllII1l1.lIIl11l111lIIl1ll().BcTestNerv2RotationConfig(0), 3.15F, Vec3d.ZERO, 0.6F
               );
               IIIlI11IllIIlIllII1l1.l1IIl11lI var5 = IIIlI11IllIIlIllII1l1.l1I1IlllIlI(
                  var4, new IIIlI11IllIIlIllII1l1.I1lIIII1III1lIlIl1l(var3), this.IlllIl1IIII(0)
               );
               if (var5 != null) {
                  this.I1l1llll1llIlIl1II11II(var5.rotation());
               }
            }
         }
      }
   }

   private boolean II1Il1III11111Ill_R1() {
      ItemStack var1 = GC.player.getMainHandStack();
      ItemStack var2 = var1.getItem() instanceof BowItem
         ? var1
         : (l1lll1lllI1I11(var1) && GC.player.getOffHandStack().getItem() instanceof BowItem ? GC.player.getOffHandStack() : null);
      return var2 != null && (GC.player.isInCreativeMode() || !GC.player.getProjectileType(var2).isEmpty());
   }

   private static int __aetherealVaultGate() {
      return 23070;
   }

   private BowAimBot() {
   }
}
