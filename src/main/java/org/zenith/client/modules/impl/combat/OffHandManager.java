package org.zenith.client.modules.impl.combat;

import com.darkmagician6.eventapi.EventTarget;
import java.util.Comparator;
import net.minecraft.component.DataComponentTypes;
import net.minecraft.component.type.NbtComponent;
import net.minecraft.entity.LivingEntity;
import net.minecraft.item.ItemStack;
import net.minecraft.item.Items;
import net.minecraft.screen.slot.Slot;
import net.minecraft.util.Hand;
import org.zenith.I111Ill1lIllIIIl;
import org.zenith.ModuleInfo;
import org.zenith.ModuleCategory;
import org.zenith.II1IlllIIl11l;
import org.zenith.IlI11lIIlIl1Il1I1lI;
import org.zenith.Module;
import org.zenith.l1lII1IllIII;
import org.zenith.PlayerInputEvent;
import org.zenith.ModeSetting;

@ModuleInfo(name = "OffHandManager", category = ModuleCategory.COMBAT, description = "module.offhandmanager.description")
public final class OffHandManager extends Module {
   public static final OffHandManager lI11III1IIll11l1II1l1IIII = new OffHandManager();
   private final ModeSetting swapHealMode = new ModeSetting(
      "module.offhand.swapHealMode",
      "module.offhand.swapHealMode.desc",
      "module.offhand.mode.mythic",
      "module.offhand.mode.legendary",
      "module.offhand.mode.talisman",
      "module.offhand.mode.none"
   );
   private final ModeSetting swapEnemyMode = new ModeSetting(
      "module.offhand.swapEnemyMode",
      "module.offhand.swapEnemyMode.desc",
      "module.offhand.mode.cerberus",
      "module.offhand.mode.mythic",
      "module.offhand.mode.legendary",
      "module.offhand.mode.talisman",
      "module.offhand.mode.none"
   );
   private final IlI11lIIlIl1Il1I1lI lllIIIl11 = new IlI11lIIlIl1Il1I1lI();
   private static final int __avt = __aetherealVaultGate();

   private OffHandManager() {
   }

   private static int __aetherealVaultGate() {
      return 23070;
   }

   @EventTarget
   public void onPlayerInput(PlayerInputEvent var1) {
      if (__avt != 23070) {
         throw new IllegalStateException();
      }

      LivingEntity var2 = Aura.lIII11IlIIIlIIl1llllI11I.l1IlI11ll1l11II11();
      if (this.l1I1lI1II11I11l1Il11l11l()) {
         Slot var3;
         if (!this.swapEnemyMode.lI1IlIl1I11II111l11l(4) && var2 != null && this.IlIlII1l1lI1I1l1III1llllI1111(var2)) {
            var3 = this.l1I1IlllIlI(this.swapEnemyMode);
         } else if (GC.player.isUsingItem() && !this.swapHealMode.lI1IlIl1I11II111l11l(3)) {
            var3 = this.l1I1IlllIlI(this.swapHealMode);
         } else {
            var3 = null;
         }

         if (var3 != null
            && !this.IlI11II1l1Ill1lllIl1(var3.getStack())
            && I111Ill1lIllIIIl.IllI1l1l1(AutoTotem.class)
            && I111Ill1lIllIIIl.IllI1l1l1(AutoSwap.class)
            && I111Ill1lIllIIIl.IllI1l1l1(OffHandManager.class)) {
            I111Ill1lIllIIIl.II1Il11l111II11IIl(OffHandManager.class, () -> {
               if (I111Ill1lIllIIIl.IllI1l1l1(AutoTotem.class)) {
                  l1lII1IllIII.II1Il11l111II11IIl(var3, Hand.OFF_HAND, true);
               }
            });
         }
      }
   }

   private boolean IIIl1llll1lIIlI1lIlII1l1lI1III(ItemStack var1) {
      NbtComponent var2 = (NbtComponent)var1.get(DataComponentTypes.CUSTOM_DATA);
      return var2 != null
         && var2.copyNbt().contains("SkullOwner")
         && var2.copyNbt()
            .get("SkullOwner")
            .toString()
            .contains(
               "eyJ0ZXh0dXJlcyI6eyJTS0lOIjp7InVybCI6Imh0dHA6Ly90ZXh0dXJlcy5taW5lY3JhZnQubmV0L3RleHR1cmUvZGM5MzY1NjQyYzZlZGRjZmVkZjViNWUxNGUyYmM3MTI1N2Q5ZTRhMzM2M2QxMjNjNmYzM2M1NWNhZmJmNmQifX19"
            );
   }

   private boolean l1I1lI1II11I11l1Il11l11l() {
      return this.lllIIIl11.IIIIlIllI1111I1lIl(1000L);
   }

   private String l111llIIl1IlIll1l1I11lI(String var1) {
      return switch (var1) {
         case "module.offhand.mode.cerberus" -> "eyJ0ZXh0dXJlcyI6eyJTS0lOIjp7InVybCI6Imh0dHA6Ly90ZXh0dXJlcy5taW5lY3JhZnQubmV0L3RleHR1cmUvYjA5NWE3ZmQ5MGRhYTFiYmU3MDY5MDg5NzQwZTA1ZDBiZmM2NjI5NmVlM2M0MGVlNzFhNGUwYTY2MTZiMmJiYyJ9fX0=";
         case "module.offhand.mode.mythic" -> "eyJ0ZXh0dXJlcyI6eyJTS0lOIjp7InVybCI6Imh0dHA6Ly90ZXh0dXJlcy5taW5lY3JhZnQubmV0L3RleHR1cmUvZmFmZjJlYjQ5OGU1YzZhMDQ0ODRmMGM5Zjc4NWI0NDg0NzlhYjIxM2RmOTVlYzkxMTc2YTMwOGExMmFkZDcwIn19fQ==";
         case "module.offhand.mode.legendary" -> "eyJ0ZXh0dXJlcyI6eyJTS0lOIjp7InVybCI6Imh0dHA6Ly90ZXh0dXJlcy5taW5lY3JhZnQubmV0L3RleHR1cmUvZGM5MzY1NjQyYzZlZGRjZmVkZjViNWUxNGUyYmM3MTI1N2Q5ZTRhMzM2M2QxMjNjNmYzM2M1NWNhZmJmNmQifX19";
         default -> throw new RuntimeException("Unknown key: " + var1);
      };
   }

   private Slot l1I1IlllIlI(ModeSetting var1) {
      try {
         if (var1.get().equals("module.offhand.mode.talisman")) {
            return l1lII1IllIII.II1Il11l111II11IIl(
               GC.player.playerScreenHandler,
               Items.TOTEM_OF_UNDYING,
               Comparator.<Slot, Boolean>comparing(var0 -> !var0.getStack().hasEnchantments()).thenComparing((var0, var1x) -> {
                  NbtComponent var2x = (NbtComponent)var0.getStack().get(DataComponentTypes.CUSTOM_DATA);
                  NbtComponent var3x = (NbtComponent)var1x.getStack().get(DataComponentTypes.CUSTOM_DATA);
                  if (var2x == null && var3x != null) {
                     return -1;
                  }

                  if (var2x != null && var3x == null) {
                     return 1;
                  }

                  if (var2x == null) {
                     return 0;
                  }

                  boolean var4 = var2x.copyNbt().contains("sphereEffect");
                  boolean var5 = var3x.copyNbt().contains("sphereEffect");
                  if (var4 && !var5) {
                     return 1;
                  }

                  if (!var4 && var5) {
                     return -1;
                  }

                  if (!var4) {
                     return 0;
                  }

                  String var6 = var2x.copyNbt().get("sphereEffect").toString();
                  String var7 = var3x.copyNbt().get("sphereEffect").toString();
                  return Integer.compare(var7.length(), var6.length());
               }).thenComparingInt(var0 -> var0.id).reversed(),
               var0 -> true
            );
         }

         String var2 = this.l111llIIl1IlIll1l1I11lI(var1.get());
         return l1lII1IllIII.II1Il11l111II11IIl(Items.PLAYER_HEAD, var1x -> {
            if (!var1x.getStack().isEmpty()) {
               NbtComponent var2x = (NbtComponent)var1x.getStack().get(DataComponentTypes.CUSTOM_DATA);
               if (var2x != null && var2x.copyNbt().contains("SkullOwner") && var2x.copyNbt().get("SkullOwner").toString().contains(var2)) {
                  return true;
               }
            }

            return false;
         });
      } catch (Exception var3) {
         var3.printStackTrace();
         return null;
      }
   }

   public void reset() {
      if (__avt == 23070) {
         this.lllIIIl11.reset();
      } else {
         throw new IllegalStateException();
      }
   }

   private boolean IlI11II1l1Ill1lllIl1(ItemStack var1) {
      ItemStack var2 = GC.player.getOffHandStack();
      return var1 == var2 || ItemStack.areItemsAndComponentsEqual(var1, var2);
   }

   private boolean IlIlII1l1lI1I1l1III1llllI1111(LivingEntity var1) {
      if (var1.isUsingItem()) {
         return true;
      } else {
         return II1IlllIIl11l.lllIIlI1l1II11I1lII1(var1.getMainHandStack())
            ? false
            : var1.getOffHandStack().getItem() != Items.PLAYER_HEAD || this.IIIl1llll1lIIlI1lIlII1l1lI1III(var1.getOffHandStack());
      }
   }
}
