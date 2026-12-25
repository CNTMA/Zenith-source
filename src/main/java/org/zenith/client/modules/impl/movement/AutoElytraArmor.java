package org.zenith.client.modules.impl.movement;

import com.darkmagician6.eventapi.EventTarget;
import java.util.Comparator;
import net.minecraft.client.network.ClientPlayerEntity;
import net.minecraft.client.world.ClientWorld;
import net.minecraft.entity.EquipmentSlot;
import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.item.ItemStack;
import net.minecraft.item.Items;
import net.minecraft.util.math.Vec3d;
import org.zenith.ModuleInfo;
import org.zenith.ModuleCategory;
import org.zenith.II1IlllIIl11l;
import org.zenith.NumberSetting;
import org.zenith.Module;
import org.zenith.BooleanSetting;
import org.zenith.PlayerTickEvent;
import org.zenith.ModeSetting;
import org.zenith.client.modules.impl.combat.Aura;
import org.zenith.client.modules.impl.misc.ElytraHelper;
import project.weye.metadata.Allow2Generation;
import project.weye.metadata.Allow2Generation.GenerationLevel;

@ModuleInfo(name = "AutoElytraArmor", description = "module.autoelytraarmor.description", category = ModuleCategory.MOVEMENT)
@Allow2Generation(level = GenerationLevel.FAST)
public final class AutoElytraArmor extends Module {
   public static final AutoElytraArmor l11l1lI11l1lll1l1l1lIIl1 = new AutoElytraArmor();
   private final ModeSetting mode = new ModeSetting(
      "module.autoElytraArmor.mode", "module.autoElytraArmor.mode.desc", "module.autoElytraArmor.mode.onSwap", "module.autoElytraArmor.mode.always"
   );
   private final NumberSetting range = new NumberSetting(
      "module.autoElytraArmor.range", 5.0F, 1.0F, 10.0F, 1.0F, "module.autoElytraArmor.range.desc", "b"
   );
   private final BooleanSetting autoAirStuck = new BooleanSetting("module.autoElytraArmor.autoAirStuck", "module.autoElytraArmor.autoAirStuck.desc", true);
   private final BooleanSetting reverseSwap = new BooleanSetting("module.autoElytraArmor.reverseSwap", "module.autoElytraArmor.reverseSwap.desc", false);
   private PlayerEntity l11IIIIl1lII1ll;
   private boolean IIllIIllIll1I;
   private boolean Il1I11l1llI1lI;
   private AutoElytraArmor.II1Il11l111II11IIl II1Il1l11Ill = AutoElytraArmor.II1Il11l111II11IIl.I1llIII1I1IlII11II1;
   private static final int __avt = __aetherealVaultGate();

   private void I11I11111lIl1() {
      this.l11IIIIl1lII1ll = null;
      this.IIllIIllIll1I = false;
      this.Il1I11l1llI1lI = false;
   }

   private double IllI1l1l1(PlayerEntity var1, PlayerEntity var2) {
      Vec3d var3 = var2.getTrackedPosition().getPos();
      double var4 = var1.getX() - var3.x;
      double var6 = var1.getZ() - var3.z;
      return var4 * var4 + var6 * var6;
   }

   private double I1ll11Ill1l() {
      double var1 = this.range.IlIIl1IIl1IlI1IIl1Il1();
      return var1 * var1;
   }

   private boolean II1Il11l111II11IIl(PlayerEntity var1, PlayerEntity var2) {
      if (var2 != null && var2.isAlive() && !var2.isRemoved() && !(this.IllI1l1l1(var1, var2) > this.I1ll11Ill1l())) {
         ItemStack var3 = var2.getEquippedStack(EquipmentSlot.CHEST);
         return var3.isOf(Items.ELYTRA) || II1IlllIIl11l.I1I1lll1lIII1Il1llll1(var3);
      } else {
         return false;
      }
   }

   static void l1I1IlllIlI(PlayerEntity var0) {
   }

   private void Ill1lI1III11I111IlIIl(boolean var1) {
      if (this.autoAirStuck.isEnabled() && AirSuck.Il11l1lll111lI.isEnabled() != var1) {
         AirSuck.Il11l1lll111lI.setToggled(var1);
      }
   }

   private void SkullItemFilter(PlayerEntity var1) {
      PlayerEntity var2 = this.l11IIIIl1lII1ll;
      if (var2 != null) {
         if (!this.II1Il11l111II11IIl(var1, var2)) {
            this.I11I11111lIl1();
         } else {
            ItemStack var3 = var2.getEquippedStack(EquipmentSlot.CHEST);
            if (var3.isOf(Items.ELYTRA)) {
               boolean var5 = this.Il1I11l1llI1lI;
               this.IIllIIllIll1I = true;
               this.Il1I11l1llI1lI = false;
               if (this.reverseSwap.isEnabled() && var5 && II1IlllIIl11l.I1I1lll1lIII1Il1llll1(var1.getEquippedStack(EquipmentSlot.CHEST))) {
                  ElytraHelper.l1Ill1Il1111111I1I1l.I1l1IIIlIlll1I();
                  this.Ill1lI1III11I111IlIIl(false);
               }
            } else if (!II1IlllIIl11l.I1I1lll1lIII1Il1llll1(var3)) {
               this.IIllIIllIll1I = false;
               this.Il1I11l1llI1lI = false;
            } else {
               boolean var4 = this.IIllIIllIll1I;
               this.IIllIIllIll1I = false;
               this.Il1I11l1llI1lI = true;
               if (var4 && var1.getEquippedStack(EquipmentSlot.CHEST).isOf(Items.ELYTRA)) {
                  this.ll111lI1III11();
               }
            }
         }
      }
   }

   private void IlIlII1l1lI1I1l1III1llllI1111(PlayerEntity var1) {
      PlayerEntity var2 = this.NbtItemFilter(var1);
      if (var2 == null) {
         this.II1Il1l11Ill = AutoElytraArmor.II1Il11l111II11IIl.I1llIII1I1IlII11II1;
         this.Ill1lI1III11I111IlIIl(false);
      } else {
         ItemStack var3 = var1.getEquippedStack(EquipmentSlot.CHEST);
         boolean var4 = var3.isOf(Items.ELYTRA);
         boolean var5 = II1IlllIIl11l.I1I1lll1lIII1Il1llll1(var3);
         if (this.II1Il1l11Ill == AutoElytraArmor.II1Il11l111II11IIl.I1Illl1III1l11l1ll1ll1lI && var4
            || this.II1Il1l11Ill == AutoElytraArmor.II1Il11l111II11IIl.IIl1I1llI1IlI1I11lll1I1lIlII1 && var5) {
            this.II1Il1l11Ill = AutoElytraArmor.II1Il11l111II11IIl.I1llIII1I1IlII11II1;
         }

         boolean var6 = var2.getEquippedStack(EquipmentSlot.CHEST).isOf(Items.ELYTRA);
         this.Ill1lI1III11I111IlIIl(!var6);
         if (this.II1Il1l11Ill == AutoElytraArmor.II1Il11l111II11IIl.I1llIII1I1IlII11II1) {
            if (var6) {
               if (var5) {
                  this.II1Il1l11Ill = AutoElytraArmor.II1Il11l111II11IIl.I1Illl1III1l11l1ll1ll1lI;
                  ElytraHelper.l1Ill1Il1111111I1I1l.I1l1IIIlIlll1I();
               }
            } else if (var4) {
               this.II1Il1l11Ill = AutoElytraArmor.II1Il11l111II11IIl.IIl1I1llI1IlI1I11lll1I1lIlII1;
               this.ll111lI1III11();
            }
         }
      }
   }

   private void resetState() {
      this.I11I11111lIl1();
      this.II1Il1l11Ill = AutoElytraArmor.II1Il11l111II11IIl.I1llIII1I1IlII11II1;
   }

   private static int __aetherealVaultGate() {
      return 23070;
   }

   private void PotionItemFilter(PlayerEntity var1) {
      if (var1 == null) {
         this.I11I11111lIl1();
      } else {
         if (this.l11IIIIl1lII1ll != var1) {
            this.l11IIIIl1lII1ll = var1;
            this.IIllIIllIll1I = var1.getEquippedStack(EquipmentSlot.CHEST).isOf(Items.ELYTRA);
            this.Il1I11l1llI1lI = II1IlllIIl11l.I1I1lll1lIII1Il1llll1(var1.getEquippedStack(EquipmentSlot.CHEST));
         } else if (var1.getEquippedStack(EquipmentSlot.CHEST).isOf(Items.ELYTRA)) {
            this.IIllIIllIll1I = true;
            this.Il1I11l1llI1lI = false;
         } else if (II1IlllIIl11l.I1I1lll1lIII1Il1llll1(var1.getEquippedStack(EquipmentSlot.CHEST))) {
            this.IIllIIllIll1I = false;
            this.Il1I11l1llI1lI = true;
         }
      }
   }

   @Override
   public void onDisable() {
      if (__avt == 23070) {
         this.resetState();
         super.onDisable();
      } else {
         throw new IllegalStateException();
      }
   }

   private PlayerEntity Illll1l1l1Il(PlayerEntity var1) {
      if (this.II1Il11l111II11IIl(var1, this.l11IIIIl1lII1ll)) {
         return this.l11IIIIl1lII1ll;
      } else if (Aura.lIII11IlIIIlIIl1llllI11I.l1IlI11ll1l11II11() instanceof PlayerEntity var3 && this.l1I1IlllIlI(var1, var3)) {
         return var3;
      } else {
         ClientWorld var4 = GC.world;
         return var4 == null
            ? null
            : var4.getPlayers()
               .stream()
               .filter(var1x -> var1x != var1)
               .filter(var2 -> this.l1I1IlllIlI(var1, var2))
               .filter(var0 -> !org.zenith.II1Il11l111II11IIl.l1I1IlllIlI().l1IIIIl1lII1IlIIIll1().l1I1IlllIlI(var0))
               .min(Comparator.comparingDouble(var2 -> this.IllI1l1l1(var1, var2)))
               .orElse(null);
      }
   }

   @Override
   public void onEnable() {
      if (__avt == 23070) {
         this.resetState();
         super.onEnable();
      } else {
         throw new IllegalStateException();
      }
   }

   private boolean l1I1IlllIlI(PlayerEntity var1, PlayerEntity var2) {
      return var2 != null
         && var2.isAlive()
         && !var2.isRemoved()
         && var2.isGliding()
         && var2.getEquippedStack(EquipmentSlot.CHEST).isOf(Items.ELYTRA)
         && this.IllI1l1l1(var1, var2) <= this.I1ll11Ill1l();
   }

   private AutoElytraArmor() {
   }

   private PlayerEntity NbtItemFilter(PlayerEntity var1) {
      if (Aura.lIII11IlIIIlIIl1llllI11I.l1IlI11ll1l11II11() instanceof PlayerEntity var3 && this.II1Il11l111II11IIl(var1, var3)) {
         return var3;
      } else {
         ClientWorld var4 = GC.world;
         return var4 == null
            ? null
            : var4.getPlayers()
               .stream()
               .filter(var1x -> var1x != var1)
               .filter(var2 -> this.II1Il11l111II11IIl(var1, var2))
               .filter(var0 -> !org.zenith.II1Il11l111II11IIl.l1I1IlllIlI().l1IIIIl1lII1IlIIIll1().l1I1IlllIlI(var0))
               .min(Comparator.comparingDouble(var2 -> this.IllI1l1l1(var1, var2)))
               .orElse(null);
      }
   }

   private void ll111lI1III11() {
      ElytraHelper.l1Ill1Il1111111I1I1l.I1l1IIIlIlll1I();
      this.Ill1lI1III11I111IlIIl(true);
   }

   @EventTarget
   public void onPlayerTick(PlayerTickEvent var1) {
      ClientPlayerEntity var2 = GC.player;
      if (var2 == null || GC.world == null) {
         this.resetState();
      } else if (this.mode.lI1IlIl1I11II111l11l(1)) {
         this.IlIlII1l1lI1I1l1III1llllI1111(var2);
      } else {
         this.II1Il1l11Ill = AutoElytraArmor.II1Il11l111II11IIl.I1llIII1I1IlII11II1;
         this.SkullItemFilter(var2);
         this.PotionItemFilter(this.Illll1l1l1Il(var2));
      }
   }

   enum II1Il11l111II11IIl {
      I1llIII1I1IlII11II1,
      IIl1I1llI1IlI1I11lll1I1lIlII1,
      I1Illl1III1l11l1ll1ll1lI;

      private static final int __avt = __aetherealVaultGate();

      private static int __aetherealVaultGate() {
         return 23070;
      }
   }
}
