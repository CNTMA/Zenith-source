package org.zenith.client.modules.impl.misc;

import com.darkmagician6.eventapi.EventTarget;
import java.util.Comparator;
import java.util.List;
import java.util.Objects;
import net.minecraft.entity.EquipmentSlot;
import net.minecraft.item.Items;
import net.minecraft.screen.PlayerScreenHandler;
import net.minecraft.screen.slot.Slot;
import net.minecraft.util.Hand;
import net.minecraft.util.PlayerInput;
import org.zenith.I11IlIlI1II111IIIlIIlI1l;
import org.zenith.ModuleInfo;
import org.zenith.ModuleCategory;
import org.zenith.II1Il11l111II11IIl;
import org.zenith.KeybindSetting;
import org.zenith.Module;
import org.zenith.KeyEvent;
import org.zenith.l1lII1IllIII;
import org.zenith.BooleanSetting;
import org.zenith.PlayerInputEvent;
import project.weye.metadata.Allow2Generation;
import project.weye.metadata.Allow2Generation.GenerationLevel;

@ModuleInfo(name = "ElytraHelper", description = "module.elytrahelper.description", category = ModuleCategory.MISC)
@Allow2Generation(level = GenerationLevel.FAST)
public final class ElytraHelper extends Module {
   public static final ElytraHelper l1Ill1Il1111111I1I1l = new ElytraHelper();
   private final KeybindSetting elytraSetting = new KeybindSetting("module.elytraHelper.elytraSetting", "module.elytraHelper.elytraSetting.desc");
   private final KeybindSetting fireworkSetting = new KeybindSetting("module.elytraHelper.fireworkSetting", "module.elytraHelper.fireworkSetting.desc");
   private final BooleanSetting startSetting = new BooleanSetting("module.elytraHelper.startSetting", "module.elytraHelper.startSetting.desc", false);
   private final BooleanSetting sprintSetting = new BooleanSetting(
      "module.elytraHelper.sprintSetting", "module.elytraHelper.sprintSetting.desc", false, this.startSetting::isEnabled
   );
   private final BooleanSetting onlyHotBar = new BooleanSetting("module.elytraHelper.onlyHotBar", "module.elytraHelper.onlyHotBar.desc", false);
   private static final int __avt = __aetherealVaultGate();

   public void I1l1IIIlIlll1I() {
      Slot var1 = this.IlII1l1lIIIl111IlIII1II();
      if (var1 != null) {
         l1lII1IllIII.II1Il11l111II11IIl(var1, 6, true, false);
      }
   }

   @EventTarget
   public void onPlayerInput(PlayerInputEvent var1) {
      if (__avt == 23070) {
         if (GC.player.isAlive() && GC.player.currentScreenHandler instanceof PlayerScreenHandler) {
            if (II1Il11l111II11IIl.l1I1IlllIlI().l1I1IIl111Il1l1l().lllIllllI()
               && this.startSetting.isEnabled()
               && Objects.requireNonNull(GC.player).getEquippedStack(EquipmentSlot.CHEST).getItem().equals(Items.ELYTRA)) {
               if (GC.player.isOnGround()) {
                  var1.l1IIl11lI(true);
               } else if (!GC.player.isGliding()) {
                  if (this.sprintSetting.isEnabled()
                     && GC.player.canSprint(true)
                     && !GC.player.horizontalCollision
                     && !GC.player.isUsingItem()
                     && !GC.player.isSubmergedInWater()) {
                     GC.player.setSprinting(true);
                  }

                  var1.l1IIl11lI(!GC.player.lastPlayerInput.jump());
               } else if (GC.player.isGliding() && GC.player.horizontalCollision) {
                  var1.II1Il11l111II11IIl(
                     new PlayerInput(
                        false,
                        var1.Il1l11I1I1Il1lIl1lI1l().backward(),
                        var1.Il1l11I1I1Il1lIl1lI1l().left(),
                        var1.Il1l11I1I1Il1lIl1lI1l().right(),
                        var1.Il1l11I1I1Il1lIl1lI1l().jump(),
                        var1.Il1l11I1I1Il1lIl1lI1l().sneak(),
                        var1.Il1l11I1I1Il1lIl1lI1l().sprint()
                     )
                  );
               }
            }
         }
      } else {
         throw new IllegalStateException();
      }
   }

   private ElytraHelper() {
   }

   private Slot IlII1l1lIIIl111IlIII1II() {
      return Objects.requireNonNull(GC.player).getEquippedStack(EquipmentSlot.CHEST).getItem().equals(Items.ELYTRA)
         ? l1lII1IllIII.l1I1IlllIlI(
            List.of(
               Items.NETHERITE_CHESTPLATE,
               Items.DIAMOND_CHESTPLATE,
               Items.CHAINMAIL_CHESTPLATE,
               Items.IRON_CHESTPLATE,
               Items.GOLDEN_CHESTPLATE,
               Items.LEATHER_CHESTPLATE
            ),
            Comparator.comparingInt(var0 -> var0.id)
         )
         : l1lII1IllIII.II1Il11l111II11IIl(GC.player.playerScreenHandler, Items.ELYTRA, Comparator.comparingInt(var0 -> var0.id), var0 -> true);
   }

   private static int __aetherealVaultGate() {
      return 23070;
   }

   public boolean Il11Il1111lIlIllIlIll1Il() {
      return this.onlyHotBar.isEnabled();
   }

   @Override
   public void onEnable() {
      if (__avt == 23070) {
         I11IlIlI1II111IIIlIIlI1l.lI1Il1ll1l1l11III("Скорость больше с вкл спринтом + надо быть на версии 1.21.1 и ниже но на хв банит");
         super.onEnable();
      } else {
         throw new IllegalStateException();
      }
   }

   @EventTarget
   public void onKey(KeyEvent var1) {
      if (var1.l1IIIIl1lII1IlIIIll1(this.elytraSetting.getKeyCode())) {
         this.I1l1IIIlIlll1I();
      } else if (var1.l1IIIIl1lII1IlIIIll1(this.fireworkSetting.getKeyCode()) && GC.player.isGliding()) {
         l1lII1IllIII.II1Il11l111II11IIl(Items.FIREWORK_ROCKET, Hand.OFF_HAND);
      }
   }
}
