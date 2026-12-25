package org.zenith;

import java.lang.runtime.ObjectMethods;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashSet;
import java.util.IdentityHashMap;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;
import net.fabricmc.fabric.api.client.event.lifecycle.v1.ClientTickEvents;
import net.fabricmc.fabric.api.client.event.lifecycle.v1.ClientTickEvents.EndTick;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.network.ClientPlayNetworkHandler;
import net.minecraft.client.network.ClientPlayerEntity;
import net.minecraft.client.network.ClientPlayerInteractionManager;
import net.minecraft.client.world.ClientWorld;
import net.minecraft.component.DataComponentTypes;
import net.minecraft.component.EnchantmentEffectComponentTypes;
import net.minecraft.component.type.EquippableComponent;
import net.minecraft.component.type.LoreComponent;
import net.minecraft.enchantment.EnchantmentHelper;
import net.minecraft.entity.EquipmentSlot;
import net.minecraft.item.Item;
import net.minecraft.item.ItemStack;
import net.minecraft.item.Items;
import net.minecraft.network.packet.c2s.play.PlayerActionC2SPacket;
import net.minecraft.network.packet.c2s.play.PlayerActionC2SPacket.Action;
import net.minecraft.screen.slot.Slot;
import net.minecraft.screen.slot.SlotActionType;
import net.minecraft.text.Text;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.Direction;

public final class I1lIl1llIIllI1llI1l {
   private static final int I111lI1Il1lI1lI = 36;
   private static final int IIl1111II = 45;
   private static final int lIlI111lIl11 = 40;
   private static final int ll1I11II11IlII = 8;
   private static final long I1lIIl1III = 400000000L;
   private static final Set<I1lIl1llIIllI1llI1l> llllIllII1I1l1IlII1IIl = Collections.newSetFromMap(new IdentityHashMap<>());
   private static long ll1llllI1lII1IIIIIl;
   private final MinecraftClient IIl11Il1l = MinecraftClient.getInstance();
   private final ClientPlayerEntity lIlI1llllIIl1lIIlllI11II1Il = this.IIl11Il1l.player;
   private final ClientWorld I11lI11llllIlI1l1l111ll1 = this.IIl11Il1l.world;
   private final ClientPlayNetworkHandler lIIII1l1I1II1lI1lI = this.IIl11Il1l.getNetworkHandler();
   private final ClientPlayerInteractionManager Ill1111IIl1lllll1Ill = this.IIl11Il1l.interactionManager;
   private final I1lIl1llIIllI1llI1l.l1I1IlllIlI Il1lllI1II11Illl1111IIllI = new I1lIl1llIIllI1llI1l.l1I1IlllIlI();
   private final I1lIl1llIIllI1llI1l.l1I1IlllIlI Ill111I1l111Il1lIll1ll = new I1lIl1llIIllI1llI1l.l1I1IlllIlI();
   private int selected = -1;
   private long II1I111l1IlI1IllIIl1I1l;
   private boolean llllI11llllllllIl1;
   private boolean lllII1l1l1lIlI1III1lI;
   private boolean closing;
   private boolean closed;
   private long IIIlI1l11lII1IlIIl;
   private static final int __avt = __aetherealVaultGate();

   public boolean I1lII1lII11lIll1lIlI() {
      return this.Il1l11l1llll1IIIIIl1lI()
         && (this.selected < 0 || this.lIlI1llllIIl1lIIlllI11II1Il.getInventory().getSelectedSlot() == this.selected)
         && this.Il1lllI1II11Illl1111IIllI.l111l1l1ll1l1lII11lIIllIl1lll();
   }

   public boolean I11Il1lIIllI11lII1l() {
      return this.I1l1I111Il1l1111IIl1Il()
         && !this.closing
         && !this.IlIII1lIllIl11I1II11l1I()
         && (this.IIIlI1l11lII1IlIIl == 0L || System.nanoTime() - this.IIIlI1l11lII1IlIIl >= 400000000L);
   }

   public boolean Il1Il1llIllIIl11lI1ll1I1() {
      return this.closing;
   }

   public void I1Il1IIIlIllIlI() {
      if (this.Il1l11l1llll1IIIIIl1lI()) {
         this.lIIII1l1I1II1lI1lI.sendPacket(new PlayerActionC2SPacket(Action.SWAP_ITEM_WITH_OFFHAND, BlockPos.ORIGIN, Direction.DOWN));
         this.lllII1l1l1lIlI1III1lI = !this.lllII1l1l1lIlI1III1lI;
      }
   }

   public boolean l1IIl11lI(Item var1) {
      if (!this.Il1l11l1llll1IIIIIl1lI()) {
         return false;
      }

      for (int var2 = 9; var2 <= 45; var2++) {
         if (this.HookManager(var2).isOf(var1)) {
            return true;
         }
      }

      return false;
   }

   public static boolean II1Il11l111II11IIl(ClientPlayerEntity var0) {
      if (__avt == 23070) {
         for (I1lIl1llIIllI1llI1l var2 : llllIllII1I1l1IlII1IIl) {
            if (var2.lIlI1llllIIl1lIIlllI11II1Il == var0 && var2.Il1l11l1llll1IIIIIl1lI() && var2.llII1lI1Ill11Il1lI()) {
               return true;
            }
         }

         return false;
      } else {
         throw new IllegalStateException();
      }
   }

   private static int __aetherealVaultGate() {
      return 23070;
   }

   static {
      ClientTickEvents.END_CLIENT_TICK.register((EndTick)var0 -> {
         if (!var0.isPaused()) {
            ll1llllI1lII1IIIIIl++;
         }

         for (I1lIl1llIIllI1llI1l var2 : List.copyOf(llllIllII1I1l1IlII1IIl)) {
            if (!var2.Il1l11l1llll1IIIIIl1lI()) {
               var2.lllIllIII1I11II1lIIll1IIlIll();
            } else if (!var0.isPaused()) {
               var2.I11111lIIll11Il1();
            }
         }
      });
   }

   public boolean Il1III1I1I() {
      return !this.Ill111I1l111Il1lIll1ll.Ill1llI1IIIllIIllIlI1I1.isEmpty();
   }

   public boolean llII1lI1Ill11Il1lI() {
      return this.IlIII1lIllIl11I1II11l1I() || this.lllII1l1l1lIlI1III1lI;
   }

   public void IIl11IIll1II11lI1lI1Il() {
      if (this.I1l1I111Il1l1111IIl1Il() && !this.Il1III1I1I()) {
         for (int var1 = 9; var1 <= 44; var1++) {
            ItemStack var2 = this.HookManager(var1);
            EquippableComponent var3 = (EquippableComponent)var2.get(DataComponentTypes.EQUIPPABLE);
            if (var3 != null
               && var3.slot() == EquipmentSlot.FEET
               && var2.getCount() == 1
               && (
                  this.lIlI1llllIIl1lIIlllI11II1Il.isCreative()
                     || !EnchantmentHelper.hasAnyEnchantmentsWith(var2, EnchantmentEffectComponentTypes.PREVENT_ARMOR_CHANGE)
               )) {
               boolean var4 = ((LoreComponent)var2.getOrDefault(DataComponentTypes.LORE, LoreComponent.DEFAULT))
                  .lines()
                  .stream()
                  .anyMatch(var0 -> var0.getString().contains("Попрыгун"));
               if (var4) {
                  Slot var5 = this.lIlI1llllIIl1lIIlllI11II1Il.playerScreenHandler.getSlot(8);
                  if (var5.canTakeItems(this.lIlI1llllIIl1lIIlllI11II1Il) && var5.canInsert(var2)) {
                     int var6 = this.lIlI1llllIIl1lIIlllI11II1Il.getInventory().getSelectedSlot();
                     boolean var7;
                     if (var1 < 36) {
                        var7 = this.Ill111I1l111Il1lIll1ll.CloudManager(var1, var6)
                           && this.Ill111I1l111Il1lIll1ll.CloudManager(8, var6)
                           && this.Ill111I1l111Il1lIll1ll.CloudManager(var1, var6);
                        if (var7) {
                           this.Ill111I1l111Il1lIll1ll.IlII11l1IIl11llllIIIl.remove(var6 + 36);
                        }
                     } else {
                        var7 = this.Ill111I1l111Il1lIll1ll.CloudManager(8, var1 - 36);
                     }

                     this.Ill111I1l111Il1lIll1ll.llI1l1I1l1IllIlI1II1III1();
                     if (var7) {
                        this.Ill111I1l111Il1lIll1ll.I11Ill1II1ll = true;
                     } else {
                        this.Ill111I1l111Il1lIll1ll.restore();
                     }

                     return;
                  }

                  return;
               }
            }
         }
      }
   }

   public void llI1Il111l11l1IlI() {
      if (this.I1l1I111Il1l1111IIl1Il() && !this.lllII1l1l1lIlI1III1lI) {
         if (this.IlIII1lIllIl11I1II11l1I()) {
            this.Il1lllI1II11Illl1111IIllI.restore();
            this.IIIlI1l11lII1IlIIl = System.nanoTime();
         }

         this.Il1lllI1II11Illl1111IIllI.clear();
         this.selected = -1;
      }
   }

   public boolean IIl1IlII1III1IIl1IIl(Item var1) {
      if (!this.I11Il1lIIllI11lII1l()) {
         return false;
      }

      int var2 = -1;

      for (int var3 = 9; var3 <= 45; var3++) {
         if (this.HookManager(var3).isOf(var1)) {
            var2 = var3;
            break;
         }
      }

      if (var2 < 0) {
         return false;
      } else {
         this.selected = this.lIlI1llllIIl1lIIlllI11II1Il.getInventory().getSelectedSlot();
         this.Ill1111IIl1lllll1Ill.syncSelectedSlot();
         int var5 = this.selected + 36;
         if (var2 == var5) {
            this.Il1lllI1II11Illl1111IIllI.IlII11l1IIl11llllIIIl.put(var2, this.HookManager(var2).copy());
            return true;
         } else {
            boolean var4 = var2 != 45 && this.HookManager(45).isOf(Items.PLAYER_HEAD);
            if (!this.Il1lllI1II11Illl1111IIllI.CloudManager(var2, this.selected)) {
               this.selected = -1;
               return false;
            } else if (var4 && !this.Il1lllI1II11Illl1111IIllI.CloudManager(var2, 40)) {
               this.Il1lllI1II11Illl1111IIllI.llI1l1I1l1IllIlI1II1III1();
               this.llI1Il111l11l1IlI();
               return false;
            } else {
               this.Il1lllI1II11Illl1111IIllI.llI1l1I1l1IllIlI1II1III1();
               return this.HookManager(var5).isOf(var1);
            }
         }
      }
   }

   private void I11111lIIll11Il1() {
      this.IIlI1lIIII1l1Ill();
      if (this.I1l1I111Il1l1111IIl1Il()) {
         if (!this.llllI11llllllllIl1) {
            if (this.Il1III1I1I()
               && this.Il1lllI1II11Illl1111IIllI
                  .IlII11l1IIl11llllIIIl
                  .keySet()
                  .stream()
                  .anyMatch(this.Ill111I1l111Il1lIll1ll.IlII11l1IIl11llllIIIl::containsKey)) {
               this.llI1Il111l11l1IlI();
            }

            this.Ill111I1l111Il1lIll1ll.restore();
            this.llllI11llllllllIl1 = true;
            this.II1I111l1IlI1IllIIl1I1l = ll1llllI1lII1IIIIIl + 2L;
         }

         if (!this.IlIII1lIllIl11I1II11l1I() || ll1llllI1lII1IIIIIl >= this.II1I111l1IlI1IllIIl1I1l) {
            this.llI1Il111l11l1IlI();
            this.lllIllIII1I11II1lIIll1IIlIll();
         }
      }
   }

   public void IIlI1lIIII1l1Ill() {
      if (this.lllII1l1l1lIlI1III1lI && this.Il1l11l1llll1IIIIIl1lI()) {
         this.I1Il1IIIlIllIlI();
      }
   }

   public boolean Globals() {
      return this.closed;
   }

   public boolean Il1l11l1llll1IIIIIl1lI() {
      if (__avt != 23070) {
         throw new IllegalStateException();
      } else {
         return !this.closed
            && this.lIlI1llllIIl1lIIlllI11II1Il != null
            && this.I11lI11llllIlI1l1l111ll1 != null
            && this.Ill1111IIl1lllll1Ill != null
            && this.lIIII1l1I1II1lI1lI != null
            && this.lIlI1llllIIl1lIIlllI11II1Il == this.IIl11Il1l.player
            && this.I11lI11llllIlI1l1l111ll1 == this.IIl11Il1l.world
            && this.lIIII1l1I1II1lI1lI == this.IIl11Il1l.getNetworkHandler()
            && this.Ill1111IIl1lllll1Ill == this.IIl11Il1l.interactionManager
            && this.lIlI1llllIIl1lIIlllI11II1Il.networkHandler == this.lIIII1l1I1II1lI1lI
            && this.lIlI1llllIIl1lIIlllI11II1Il.getEntityWorld() == this.I11lI11llllIlI1l1l111ll1
            && this.lIIII1l1I1II1lI1lI.getConnection().isOpen();
      }
   }

   public boolean IlIII1lIllIl11I1II11l1I() {
      return !this.Il1lllI1II11Illl1111IIllI.Ill1llI1IIIllIIllIlI1I1.isEmpty();
   }

   public void IlIl1IIl11llI() {
      if (this.I1l1I111Il1l1111IIl1Il() && this.selected >= 0) {
         this.Il1lllI1II11Illl1111IIllI.IIl1111llIIIl1lII1lIlI(this.selected + 36);
         this.Il1lllI1II11Illl1111IIllI.IIl1111llIIIl1lII1lIlI(45);
      }
   }

   private ItemStack HookManager(int var1) {
      return this.lIlI1llllIIl1lIIlllI11II1Il.playerScreenHandler.getSlot(var1).getStack();
   }

   private static void lI1IlllIll(String var0) {
      org.zenith.II1Il11l111II11IIl.l1I1IlllIlI()
         .CaptchaLogger()
         .II1Il11l111II11IIl("!", Text.literal(org.zenith.II1Il11l111II11IIl.l1I1IlllIlI().lIIl11l111lIIl1ll().translate(var0)));
   }

   public void lllIllIII1I11II1lIIll1IIlIll() {
      this.Il1lllI1II11Illl1111IIllI.clear();
      this.Ill111I1l111Il1lIll1ll.clear();
      this.lllII1l1l1lIlI1III1lI = false;
      this.selected = -1;
      this.closed = true;
      llllIllII1I1l1IlII1IIl.remove(this);
   }

   public boolean I1l1I111Il1l1111IIl1Il() {
      if (this.Il1l11l1llll1IIIIIl1lI()
         && this.lIlI1llllIIl1lIIlllI11II1Il.currentScreenHandler == this.lIlI1llllIIl1lIIlllI11II1Il.playerScreenHandler
         && this.lIlI1llllIIl1lIIlllI11II1Il.playerScreenHandler.getCursorStack().isEmpty()
         && !(this.IIl11Il1l.currentScreen instanceof Il1111IIl1I1lll1I11IlI)) {
         for (I1lIl1llIIllI1llI1l var2 : llllIllII1I1l1IlII1IIl) {
            if (var2 != this && var2.lIlI1llllIIl1lIIlllI11II1Il == this.lIlI1llllIIl1lIIlllI11II1Il) {
               return false;
            }
         }

         return true;
      } else {
         return false;
      }
   }

   public void close() {
      if (!this.closed && !this.closing) {
         if (this.Il1l11l1llll1IIIIIl1lI() && (this.IlIII1lIllIl11I1II11l1I() || this.Il1III1I1I() || this.lllII1l1l1lIlI1III1lI)) {
            this.closing = true;
            llllIllII1I1l1IlII1IIl.add(this);
            this.I11111lIIll11Il1();
         } else {
            this.lllIllIII1I11II1lIIll1IIlIll();
         }
      }
   }

   public int IlIlIllII11Il1IIIl1() {
      return this.selected;
   }

   public static final class II1Il11l111II11IIl {
      private final int Il1lIl111Ill;
      private final int IllIll1l11ll111ll1I1l1l1lIl1;
      private static final int __avt = 23070;

      public int I1IIl11I1IlI11lI11() {
         return this.IllIll1l11ll111ll1I1l1l1lIl1;
      }

      @Override
      public final String toString() {
         return "II1Il11l111II11IIl[" + "slot=" + this.Il1lIl111Ill + ", " + "button=" + this.IllIll1l11ll111ll1I1l1l1lIl1 + "]";
      }

      private II1Il11l111II11IIl(int var1, int var2) {
         this.Il1lIl111Ill = var1;
         this.IllIll1l11ll111ll1I1l1l1lIl1 = var2;
      }

      @Override
      public final int hashCode() {
         return java.util.Objects.hash(this.Il1lIl111Ill, this.IllIll1l11ll111ll1I1l1l1lIl1);
      }

      public int lllllIIII1l1111IllI() {
         return this.Il1lIl111Ill;
      }

      private static int __aetherealVaultGate() {
         return 23070;
      }
   }

   final class l1I1IlllIlI {
      private final List<I1lIl1llIIllI1llI1l.II1Il11l111II11IIl> Ill1llI1IIIllIIllIlI1I1 = new ArrayList<>();
      private final Map<Integer, ItemStack> IlII11l1IIl11llllIIIl = new LinkedHashMap<>();
      private final Set<Integer> II11IIlIIll111Il1l1IllI = new HashSet<>();
      private boolean I11Ill1II1ll;
      private static final int __avt = 23070;

      private boolean I1lIl1lIIl1l111lllIlIIlIIlI1(int var1, int var2) {
         if (__avt == 23070) {
            int var3 = var2 == 40 ? 45 : var2 + 36;
            ItemStack var4 = I1lIl1llIIllI1llI1l.this.HookManager(var1).copy();
            ItemStack var5 = I1lIl1llIIllI1llI1l.this.HookManager(var3).copy();
            I1lIl1llIIllI1llI1l.this.Ill1111IIl1lllll1Ill
               .clickSlot(
                  I1lIl1llIIllI1llI1l.this.lIlI1llllIIl1lIIlllI11II1Il.playerScreenHandler.syncId,
                  var1,
                  var2,
                  SlotActionType.SWAP,
                  I1lIl1llIIllI1llI1l.this.lIlI1llllIIl1lIIlllI11II1Il
               );
            boolean var6 = ItemStack.areEqual(I1lIl1llIIllI1llI1l.this.HookManager(var1), var5)
               && ItemStack.areEqual(I1lIl1llIIllI1llI1l.this.HookManager(var3), var4);
            if (!var6) {
               I1lIl1llIIllI1llI1l.lI1IlllIll("module.spider.notice.swapFailed");
            }

            return var6;
         } else {
            throw new IllegalStateException();
         }
      }

      private void clear() {
         this.Ill1llI1IIIllIIllIlI1I1.clear();
         this.IlII11l1IIl11llllIIIl.clear();
         this.II11IIlIIll111Il1l1IllI.clear();
         this.I11Ill1II1ll = false;
      }

      private void llI1l1I1l1IllIlI1II1III1() {
         this.IlII11l1IIl11llllIIIl.replaceAll((var1, var2) -> I1lIl1llIIllI1llI1l.this.HookManager(var1).copy());
      }

      private void IIl1111llIIIl1lII1lIlI(int var1) {
         if (this.IlII11l1IIl11llllIIIl.containsKey(var1)) {
            this.II11IIlIIll111Il1l1IllI.add(var1);
         }
      }

      private void restore() {
         if (!this.Ill1llI1IIIllIIllIlI1I1.isEmpty()) {
            if (!this.l111l1l1ll1l1lII11lIIllIl1lll()) {
               I1lIl1llIIllI1llI1l.lI1IlllIll("module.spider.notice.inventoryChanged");
               this.clear();
            } else {
               for (int var1 = this.Ill1llI1IIIllIIllIlI1I1.size() - 1; var1 >= 0; var1--) {
                  I1lIl1llIIllI1llI1l.II1Il11l111II11IIl var2 = this.Ill1llI1IIIllIIllIlI1I1.get(var1);
                  if (!this.I1lIl1lIIl1l111lllIlIIlIIlI1(var2.lllllIIII1l1111IllI(), var2.I1IIl11I1IlI11lI11())) {
                     break;
                  }
               }

               this.clear();
            }
         }
      }

      private boolean CloudManager(int var1, int var2) {
         if (__avt == 23070) {
            int var3 = var2 == 40 ? 45 : var2 + 36;
            if (var1 == var3) {
               return true;
            }

            if (!this.I1lIl1lIIl1l111lllIlIIlIIlI1(var1, var2)) {
               return false;
            }

            this.IlII11l1IIl11llllIIIl.putIfAbsent(var1, ItemStack.EMPTY);
            this.IlII11l1IIl11llllIIIl.putIfAbsent(var3, ItemStack.EMPTY);
            this.Ill1llI1IIIllIIllIlI1I1.add(new I1lIl1llIIllI1llI1l.II1Il11l111II11IIl(var1, var2));
            return true;
         } else {
            throw new IllegalStateException();
         }
      }

      private boolean I1lIIII1III1lIlIl1l(ItemStack var1, ItemStack var2) {
         if (!var2.isDamageable()) {
            return false;
         } else if (var1.isEmpty()) {
            return true;
         } else if (var1.getDamage() >= var2.getDamage() && var1.getDamage() < var1.getMaxDamage()) {
            ItemStack var3 = var1.copy();
            var3.setDamage(var2.getDamage());
            return ItemStack.areEqual(var3, var2);
         } else {
            return false;
         }
      }

      private static int __aetherealVaultGate() {
         return 23070;
      }

      private boolean l111l1l1ll1l1lII11lIIllIl1lll() {
         return this.IlII11l1IIl11llllIIIl
            .entrySet()
            .stream()
            .allMatch(
               var1 -> {
                  ItemStack var2 = I1lIl1llIIllI1llI1l.this.HookManager(var1.getKey());
                  ItemStack var3 = var1.getValue();
                  if (ItemStack.areEqual(var2, var3)) {
                     return true;
                  } else {
                     return this.I11Ill1II1ll && var1.getKey() == 8 && this.I1lIIII1III1lIlIl1l(var2, var3)
                        ? true
                        : this.II11IIlIIll111Il1l1IllI.contains(var1.getKey())
                           && (var2.isEmpty() || ItemStack.areItemsAndComponentsEqual(var2, var3) && var2.getCount() <= var3.getCount());
                  }
               }
            );
      }
   }
}
