package org.zenith.client.modules.impl.player;

import com.darkmagician6.eventapi.EventTarget;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Map.Entry;
import net.minecraft.block.BlockState;
import net.minecraft.block.Blocks;
import net.minecraft.component.DataComponentTypes;
import net.minecraft.component.type.PotionContentsComponent;
import net.minecraft.entity.player.PlayerInventory;
import net.minecraft.item.Item;
import net.minecraft.item.ItemStack;
import net.minecraft.item.Items;
import net.minecraft.potion.Potions;
import net.minecraft.registry.entry.RegistryEntry;
import net.minecraft.screen.BrewingStandScreenHandler;
import net.minecraft.screen.GenericContainerScreenHandler;
import net.minecraft.screen.ScreenHandler;
import net.minecraft.screen.slot.Slot;
import net.minecraft.screen.slot.SlotActionType;
import net.minecraft.util.Hand;
import net.minecraft.util.hit.BlockHitResult;
import net.minecraft.util.hit.HitResult.Type;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.Direction;
import net.minecraft.util.math.Vec3d;
import org.zenith.I11IlIlI1II111IIIlIIlI1l;
import org.zenith.I1I111ll;
import org.zenith.ModuleInfo;
import org.zenith.ModuleCategory;
import org.zenith.Rotation;
import org.zenith.IIIII1111111I11l1l1I1l1I1lI1l;
import org.zenith.IlI11lIIlIl1Il1I1lI;
import org.zenith.IllIlII1l1IIII11lllll1III1;
import org.zenith.Module;
import org.zenith.l1II1Illll1;
import org.zenith.l1lII1IllIII;
import org.zenith.lI11l1IIl1II11l11lI11;
import org.zenith.lIIII11lIIl1;
import org.zenith.PlayerTickEvent;
import org.zenith.lIllIIIll11llIlll1ll1l;
import org.zenith.ModeSetting;
import org.zenith.lllllIIII1l1111IllI;
import project.weye.metadata.Allow2Generation;
import project.weye.metadata.Allow2Generation.GenerationLevel;

@ModuleInfo(name = "AutoBrewing", category = ModuleCategory.PLAYER, description = "module.autopotionbrewing.description")
@Allow2Generation(level = GenerationLevel.FAST)
public final class AutoPotionBrewing extends Module {
   public static final AutoPotionBrewing IIII1I1II1l1II1Ill = new AutoPotionBrewing();
   private static final long I11IIllll1IllII = 50L;
   private static final long I111l11111l11 = 75L;
   private static final long ll11III1I11l1Ill1lII1lllIl = 20000L;
   private static final long I1lI111I1Ill1I1lll111ll1llIl1 = 1500L;
   private static final int I1lI1l1Illl1111l1l = 5;
   private static final int lllllIlIl = 3;
   private static final int I1Illll1I1IIIIIIIlI111I1I = 4;
   private static final int[] ll1ll1lIl1Illl1lIlII1II1I11 = new int[]{0, 1, 2};
   private static final ModeSetting potion2 = new ModeSetting(
      "module.autoPotionBrewing.potion", "", l1II1Illll1.vx.vC, l1II1Illll1.vy.vC, l1II1Illll1.vz.vC, l1II1Illll1.vA.vC, l1II1Illll1.vB.vC
   );
   private final IlI11lIIlIl1Il1I1lI IllIl1IllI1 = new IlI11lIIlIl1Il1I1lI();
   private final List<BlockPos> lI1III1ll1l1IlIlI = new ArrayList<>();
   private final List<BlockPos> lII1I1llIII1lII1Ill1 = new ArrayList<>();
   private List<Item> ll1l11lI1llIIIllI1l1111111lI = List.of();
   private Map<Item, Integer> Illl1I1I1lIlllI1l1l11111llII = Map.of();
   private AutoPotionBrewing.l1I1IlllIlI lII1II1111ll1IIlIl11I1I1Ill = AutoPotionBrewing.l1I1IlllIlI.lIlIIIl1IlI1II;
   private Rotation lI1l11II1IIIIIIII1;
   private BlockPos lII1111l1;
   private BlockPos lI111lI1lllIIlIllll1I;
   private int lII1lIl1IlIl1lI;
   private int lI1l1Il11lIl1II111IIlI11lllIIl;
   private int l1I1I1l1l1l1l111IIIIIl1l;
   private int lIIlll1lI1IIll1lI1III11I;
   private int l1lIII11111IlIII;
   private int l1IllllII11ll11l1I;
   private int l1llIlllllI11llII1llII1111lII = -1;
   private int lllll11111l = -1;
   private AutoPotionBrewing.l1lll11l1l IIllIII1I1lIIIIl1l1I111IlII11 = AutoPotionBrewing.l1lll11l1l.l11IlI1l1IlIll11II1;
   private boolean I11l11ll1lI1111Il11lIl1l1;
   private boolean lI11ll1Il11lll111II;
   private AutoPotionBrewing.II1Il11l111II11IIl II1IIll1lIlI111IllIlI1II = AutoPotionBrewing.II1Il11l111II11IIl.l11l1l1lII1;
   private static final int __avt = __aetherealVaultGate();

   private void l1l1l1l1l11IIll1I1l1IllIl() {
      BrewingStandScreenHandler var1 = this.IIllI1lI1IIIII11l1l1l1llll1();
      if (var1 == null) {
         this.lIlIl1ll1lIll1llIlllIll();
      } else if (this.IllIl1IllI1.IIIIlIllI1111I1lIl(50L)) {
         if (this.IIllIII1I1lIIIIl1l1I111IlII11 == AutoPotionBrewing.l1lll11l1l.l11IlI1l1IlIll11II1 && !var1.getCursorStack().isEmpty()) {
            this.lIIIlI1III1(var1);
            this.IllIl1IllI1.reset();
         } else if (this.IIllIII1I1lIIIIl1l1I111IlII11 != AutoPotionBrewing.l1lll11l1l.l11IlI1l1IlIll11II1) {
            this.II1Il11l111II11IIl(var1, var0 -> var0.isOf(Items.BLAZE_POWDER), 4);
            this.IllIl1IllI1.reset();
         } else if (!var1.getSlot(4).getStack().isEmpty()) {
            int var2 = this.II1Il11l111II11IIl(var1);
            if (var2 != -1) {
               this.l1lIII11111IlIII = var2;
               this.lII1II1111ll1IIlIl11I1I1Ill = AutoPotionBrewing.l1I1IlllIlI.llII11ll1I11;
               this.IllIl1IllI1.reset();
            } else {
               this.lIllIl111I1ll1I1l1I1lIl();
               this.lII1II1111ll1IIlIl11I1I1Ill = AutoPotionBrewing.l1I1IlllIlI.IIIlI111llIl1Ill111l11lIIIIlI;
            }
         } else if (!this.II1Il11l111II11IIl(var1, var0 -> var0.isOf(Items.BLAZE_POWDER), 4)) {
            I11IlIlI1II111IIIlIIlI1l.IIl11I11lI1lI("Не найдено топливо для зельеварки");
            this.lIlIIl11l1III11l();
         } else {
            this.IllIl1IllI1.reset();
         }
      }
   }

   private void lIlIl1ll1lIll1llIlllIll() {
      this.lII1II1111ll1IIlIl11I1I1Ill = AutoPotionBrewing.l1I1IlllIlI.l1Il1Il11I1I1111l11Ill1l1l1;
      this.IllIl1IllI1.reset();
   }

   private boolean II1Il11l111II11IIl(ScreenHandler var1, AutoPotionBrewing.IllI1l1l1 var2, int var3) {
      if (this.IIllIII1I1lIIIIl1l1I111IlII11 == AutoPotionBrewing.l1lll11l1l.l11IlI1l1IlIll11II1) {
         Slot var4 = this.II1Il11l111II11IIl(var1, var2);
         if (var4 == null) {
            return false;
         }

         this.l1llIlllllI11llII1llII1111lII = var4.id;
         this.lllll11111l = var3;
         this.IIllIII1I1lIIIIl1l1I111IlII11 = AutoPotionBrewing.l1lll11l1l.llIIl11I11l11II;
         l1lII1IllIII.II1Il11l111II11IIl(var1.syncId, var4.id, 0, SlotActionType.PICKUP, false);
         return true;
      } else {
         if (this.lllll11111l != var3) {
            this.lIllIl111I1ll1I1l1I1lIl();
            return true;
         }

         if (this.IIllIII1I1lIIIIl1l1I111IlII11 == AutoPotionBrewing.l1lll11l1l.llIIl11I11l11II) {
            if (var1.getCursorStack().isEmpty()) {
               this.lIllIl111I1ll1I1l1I1lIl();
               return true;
            } else {
               l1lII1IllIII.II1Il11l111II11IIl(var1.syncId, this.lllll11111l, 1, SlotActionType.PICKUP, false);
               this.IIllIII1I1lIIIIl1l1I111IlII11 = AutoPotionBrewing.l1lll11l1l.I1I1lIl1lI1lIIll1l;
               return true;
            }
         } else if (this.IIllIII1I1lIIIIl1l1I111IlII11 == AutoPotionBrewing.l1lll11l1l.I1I1lIl1lI1lIIll1l) {
            if (var1.getCursorStack().isEmpty()) {
               this.lIllIl111I1ll1I1l1I1lIl();
               return true;
            } else {
               this.lIIIlI1III1(var1);
               this.IIllIII1I1lIIIIl1l1I111IlII11 = AutoPotionBrewing.l1lll11l1l.I1l1IlI11ll11IlIIIl1IIl1l11I;
               return true;
            }
         } else {
            if (var1.getCursorStack().isEmpty()) {
               this.lIllIl111I1ll1I1l1I1lIl();
            } else {
               this.lIIIlI1III1(var1);
            }

            return true;
         }
      }
   }

   @Override
   public void onDisable() {
      if (__avt == 23070) {
         this.lII1II1111ll1IIlIl11I1I1Ill = AutoPotionBrewing.l1I1IlllIlI.lIlIIIl1IlI1II;
         this.lI1l11II1IIIIIIII1 = null;
         this.lII1111l1 = null;
         this.lI111lI1lllIIlIllll1I = null;
         this.lI1III1ll1l1IlIlI.clear();
         this.lII1I1llIII1lII1Ill1.clear();
         this.lI1l1Il11lIl1II111IIlI11lllIIl = 0;
         this.l1I1I1l1l1l1l111IIIIIl1l = 0;
         this.II1IIll1lIlI111IllIlI1II = AutoPotionBrewing.II1Il11l111II11IIl.l11l1l1lII1;
         super.onDisable();
      } else {
         throw new IllegalStateException();
      }
   }

   private void lIlIIIIlI1I1II11lIlI1I() {
      this.llIIl1lI1111l1I11IlI1();
      this.l1I1I1l1l1l1l111IIIIIl1l = 0;
      this.lIllIl111I1ll1I1l1I1lIl();
      if (this.II1IIll1lIlI111IllIlI1II == AutoPotionBrewing.II1Il11l111II11IIl.l11l1l1lII1) {
         this.II1IIll1lIlI111IllIlI1II = AutoPotionBrewing.II1Il11l111II11IIl.lllIIlI1IIl1IlII1lI;
         this.lII1111l1 = null;
         this.lII1II1111ll1IIlIl11I1I1Ill = AutoPotionBrewing.l1I1IlllIlI.l1111lI1llI1ll1;
         this.IllIl1IllI1.reset();
      } else if (this.II1IIll1lIlI111IllIlI1II == AutoPotionBrewing.II1Il11l111II11IIl.I1lIl1Ill1llIlIl1I1Il) {
         this.II1IIll1lIlI111IllIlI1II = AutoPotionBrewing.II1Il11l111II11IIl.lllIIlI1IIl1IlII1lI;
         this.lII1111l1 = null;
         this.lII1II1111ll1IIlIl11I1I1Ill = AutoPotionBrewing.l1I1IlllIlI.l1111lI1llI1ll1;
         this.IllIl1IllI1.reset();
      } else {
         this.lII1lIl1IlIl1lI = this.lII1lIl1IlIl1lI - this.lI1l1Il11lIl1II111IIlI11lllIIl;
         this.lII1II1111ll1IIlIl11I1I1Ill = AutoPotionBrewing.l1I1IlllIlI.lllIl1lIlll1Illl1I1IIIlll1III;
         this.IllIl1IllI1.reset();
      }
   }

   private void lII1I11l1lllIIlI1111Il1I() {
      this.llIIl1lI1111l1I11IlI1();
      this.lI111lI1lllIIlIllll1I = null;
      if (this.lII1lIl1IlIl1lI <= 0) {
         I11IlIlI1II111IIIlIIlI1l.lI1Il1ll1l1l11III("Автозельеварение завершено");
         this.setToggled(false);
      } else {
         this.l1l1III1IIlI111II();
      }
   }

   private boolean MojangApi(ItemStack var1, ItemStack var2) {
      return ItemStack.areItemsAndComponentsEqual(var1, var2);
   }

   private Slot l1I1IlllIlI(GenericContainerScreenHandler var1) {
      int var2 = var1.getInventory().size();

      for (int var3 = 0; var3 < var2; var3++) {
         Slot var4 = var1.getSlot(var3);
         if (this.RenderTickEvent(var4.getStack())) {
            return var4;
         }
      }

      return null;
   }

   private int II111II1III1() {
      int var1 = 0;

      for (int var2 = 0; var2 < 36; var2++) {
         ItemStack var3 = GC.player.getInventory().getStack(var2);
         if (this.I1Illl111l11Illl1Il111(var3)) {
            var1 += var3.getCount();
         }
      }

      return var1;
   }

   private boolean Il11lIll1lIl1l1IIll(ItemStack var1) {
      for (int var2 = 0; var2 < 36; var2++) {
         ItemStack var3 = GC.player.getInventory().getStack(var2);
         if (var3.isEmpty() || this.MojangApi(var3, var1) && var3.getCount() < var3.getMaxCount()) {
            return true;
         }
      }

      return false;
   }

   private void lIllIl111I1ll1I1l1I1lIl() {
      this.l1llIlllllI11llII1llII1111lII = -1;
      this.lllll11111l = -1;
      this.IIllIII1I1lIIIIl1l1I111IlII11 = AutoPotionBrewing.l1lll11l1l.l11IlI1l1IlIll11II1;
   }

   private BlockHitResult CancellableEvent(BlockPos var1) {
      BlockState var2 = GC.world.getBlockState(var1);
      if (!var2.isOf(Blocks.BREWING_STAND) && !this.IIIlll111l111(var2)) {
         return null;
      }

      Vec3d var3 = var1.toCenterPos();
      ArrayList var4 = new ArrayList();
      var4.add(var3);

      for (Direction var8 : Direction.values()) {
         var4.add(var3.add(Vec3d.of(var8.getVector()).multiply(0.5)));
      }

      Vec3d var12 = GC.player.getCameraPosVec(1.0F);
      double var13 = GC.player.getBlockInteractionRange();

      for (Vec3d var9 : var4) {
         Rotation var10 = I1I111ll.lI1lIIlIIll1(var9);
         BlockHitResult var11 = lIIII11lIIl1.II1Il11l111II11IIl(var12, var10, var13, var1x -> var1x != null && var1x.getBlockPos().equals(var1));
         if (var11 != null && var11.getType() != Type.MISS && var11.getBlockPos().equals(var1)) {
            return var11;
         }
      }

      return null;
   }

   @EventTarget
   public void l1lll11l1l(IIIII1111111I11l1l1I1l1I1lI1l var1) {
      if (this.lI1l11II1IIIIIIII1 != null) {
         org.zenith.II1Il11l111II11IIl.l1I1IlllIlI().PotionItemFilter().II1Il11l111II11IIl(new lllllIIII1l1111IllI(this.lI1l11II1IIIIIIII1, () -> {
            lIllIIIll11llIlll1ll1l var1x = org.zenith.II1Il11l111II11IIl.l1I1IlllIlI().PotionItemFilter().I1l1llI1IlI1();
            return var1x.II1Il11l111II11IIl(var1x.IIIl11IIII11llIIl111l(), this.lI1l11II1IIIIIIII1);
         }, org.zenith.II1Il11l111II11IIl.l1I1IlllIlI().PotionItemFilter().I1l1llI1IlI1().IIIl11IIII11llIIl111l()), 5, this);
      }
   }

   private void IllllllI1ll1111l1() {
      this.II1Il11l111II11IIl(AutoPotionBrewing.l1I1IlllIlI.IIIll1lI1IIl1lll, this::l1l1llllll1l1lI1);
   }

   private static int __aetherealVaultGate() {
      return 23070;
   }

   private int l1I1IIl111Il1l1l(Item var1) {
      int var2 = 0;

      for (int var3 = 0; var3 < 36; var3++) {
         if (GC.player.getInventory().getStack(var3).isOf(var1)) {
            var2 += GC.player.getInventory().getStack(var3).getCount();
         }
      }

      return var2;
   }

   private void II1Il11l111II11IIl(Map<Item, Integer> var1, Item var2, int var3) {
      var1.put(var2, var1.getOrDefault(var2, 0) + var3);
   }

   private void lIIlIIII11l1II1I11Il1llIIII1() {
      BrewingStandScreenHandler var1 = this.IIllI1lI1IIIII11l1l1l1llll1();
      if (var1 == null) {
         this.lIlIl1ll1lIll1llIlllIll();
      } else if (this.IllIl1IllI1.IIIIlIllI1111I1lIl(75L)) {
         if (this.IIllIII1I1lIIIIl1l1I111IlII11 == AutoPotionBrewing.l1lll11l1l.l11IlI1l1IlIll11II1 && !var1.getCursorStack().isEmpty()) {
            this.lIIIlI1III1(var1);
            this.IllIl1IllI1.reset();
         } else if (this.l1lIII11111IlIII >= ll1ll1lIl1Illl1lIlII1II1I11.length) {
            int var4 = this.II1Il11l111II11IIl(var1);
            if (var4 != -1) {
               this.l1lIII11111IlIII = var4;
               this.IllIl1IllI1.reset();
            } else {
               this.lII1II1111ll1IIlIl11I1I1Ill = AutoPotionBrewing.l1I1IlllIlI.lI1llIII1;
               this.IllIl1IllI1.reset();
            }
         } else {
            int var2 = ll1ll1lIl1Illl1lIlII1II1I11[this.l1lIII11111IlIII];
            if (this.IIllIII1I1lIIIIl1l1I111IlII11 != AutoPotionBrewing.l1lll11l1l.l11IlI1l1IlIll11II1) {
               this.II1Il11l111II11IIl(var1, this::I1Illl111l11Illl1Il111, var2);
               this.IllIl1IllI1.reset();
            } else {
               ItemStack var3 = var1.getSlot(var2).getStack();
               if (this.I1Illl111l11Illl1Il111(var3)) {
                  this.lIllIl111I1ll1I1l1I1lIl();
                  this.l1lIII11111IlIII++;
                  this.IllIl1IllI1.reset();
               } else if (!var3.isEmpty()) {
                  this.l1IllllII11ll11l1I = 0;
                  this.lII1II1111ll1IIlIl11I1I1Ill = AutoPotionBrewing.l1I1IlllIlI.ll11llII11l1lI11ll1111;
                  this.IllIl1IllI1.reset();
               } else if (!this.II1Il11l111II11IIl(var1, this::I1Illl111l11Illl1Il111, var2)) {
                  I11IlIlI1II111IIIlIIlI1l.IIl11I11lI1lI("Не найдены бутылочки с водой");
                  this.lIlIIl11l1III11l();
               } else {
                  this.IllIl1IllI1.reset();
               }
            }
         }
      }
   }

   private void I1111ll1Illll1llI1() {
      if (this.l1I1I1l1l1l1l111IIIIIl1l >= this.lI1l1Il11lIl1II111IIlI11lllIIl) {
         this.lIlIIIIlI1I1II11lIlI1I();
      } else {
         this.lII1111l1 = this.lI1III1ll1l1IlIlI.get(this.l1I1I1l1l1l1l111IIIIIl1l);
         this.l1lIII11111IlIII = 0;
         this.l1IllllII11ll11l1I = 0;
         this.lIllIl111I1ll1I1l1I1lIl();
         this.lII1II1111ll1IIlIl11I1I1Ill = AutoPotionBrewing.l1I1IlllIlI.l1Il1Il11I1I1111l11Ill1l1l1;
         this.IllIl1IllI1.reset();
      }
   }

   private void llIIl1lI1111l1I11IlI1() {
      ScreenHandler var1 = GC.player.currentScreenHandler;
      if (var1 != null && !var1.getCursorStack().isEmpty()) {
         this.lIIIlI1III1(var1);
         if (!var1.getCursorStack().isEmpty()) {
            return;
         }
      }

      l1lII1IllIII.closeScreen();
   }

   private boolean lIIl1llIlI1I11Il1I1Illll(BlockPos var1) {
      Rotation var2 = org.zenith.II1Il11l111II11IIl.l1I1IlllIlI().PotionItemFilter().I1IIIII1IIlIIllIlI1I1l1l1lIII();
      BlockHitResult var3 = lIIII11lIIl1.II1Il11l111II11IIl(
         GC.player.getCameraPosVec(1.0F), var2, GC.player.getBlockInteractionRange(), var1x -> var1x != null && var1x.getBlockPos().equals(var1)
      );
      return var3 != null && var3.getType() != Type.MISS && var3.getBlockPos().equals(var1);
   }

   private boolean I1Illl111l11Illl1Il111(ItemStack var1) {
      if (!var1.isOf(Items.POTION)) {
         return false;
      }

      PotionContentsComponent var2 = (PotionContentsComponent)var1.get(DataComponentTypes.POTION_CONTENTS);
      return var2 != null && var2.potion().isPresent() && ((RegistryEntry)var2.potion().get()).equals(Potions.WATER);
   }

   private Slot II1Il11l111II11IIl(ScreenHandler var1, AutoPotionBrewing.IllI1l1l1 var2) {
      return var1.slots
         .stream()
         .filter(var0 -> var0.inventory instanceof PlayerInventory)
         .filter(var1x -> var2.matches(var1x.getStack()))
         .findFirst()
         .orElse(null);
   }

   private boolean II1Il11l111II11IIl(GenericContainerScreenHandler var1, ItemStack var2) {
      int var3 = var1.getInventory().size();

      for (int var4 = 0; var4 < var3; var4++) {
         ItemStack var5 = var1.getSlot(var4).getStack();
         if (var5.isEmpty() || this.MojangApi(var5, var2) && var5.getCount() < var5.getMaxCount()) {
            return true;
         }
      }

      return false;
   }

   private void IIIlIllIlll1llll1III() {
      if (this.lII1111l1 == null) {
         this.lII1II1111ll1IIlIl11I1I1Ill = AutoPotionBrewing.l1I1IlllIlI.I1lIIlI1lIl11IIl1llI111III;
      } else if (GC.player.currentScreenHandler instanceof BrewingStandScreenHandler) {
         this.lII1II1111ll1IIlIl11I1I1Ill = switch (this.II1IIll1lIlI111IllIlI1II) {
            case l11l1l1lII1 -> AutoPotionBrewing.l1I1IlllIlI.llII11ll1I11;
            case I1lIl1Ill1llIlIl1I1Il -> AutoPotionBrewing.l1I1IlllIlI.IIIlI111llIl1Ill111l11lIIIIlI;
            case lllIIlI1IIl1IlII1lI -> AutoPotionBrewing.l1I1IlllIlI.IIIlI111llIl1Ill111l11lIIIIlI;
            case lI1l111llIlllI1111lI11lIIII1 -> AutoPotionBrewing.l1I1IlllIlI.ll11llII11l1lI11ll1111;
         };
         this.l1lIII11111IlIII = 0;
         this.IllIl1IllI1.reset();
         this.lI1l11II1IIIIIIII1 = null;
      } else if (this.IllIl1IllI1.IIIIlIllI1111I1lIl(1500L)) {
         this.lII1111l1 = null;
         this.lII1II1111ll1IIlIl11I1I1Ill = AutoPotionBrewing.l1I1IlllIlI.I1lIIlI1lIl11IIl1llI111III;
         this.lI1l11II1IIIIIIII1 = null;
      } else {
         BlockHitResult var1 = this.CancellableEvent(this.lII1111l1);
         if (var1 == null) {
            this.lII1111l1 = null;
            this.lII1II1111ll1IIlIl11I1I1Ill = AutoPotionBrewing.l1I1IlllIlI.I1lIIlI1lIl11IIl1llI111III;
            this.lI1l11II1IIIIIIII1 = null;
         } else {
            this.lI1l11II1IIIIIIII1 = I1I111ll.lI1lIIlIIll1(var1.getPos());
            if (this.lIIl1llIlI1I11Il1I1Illll(this.lII1111l1) && this.IllIl1IllI1.IIIIlIllI1111I1lIl(50L)) {
               IllIlII1l1IIII11lllll1III1.II1Il11l111II11IIl(var1, Hand.MAIN_HAND);
               this.IllIl1IllI1.reset();
            }
         }
      }
   }

   private boolean II1Il11l111II11IIl(Slot var1, ItemStack var2) {
      return var1 != null
         && var1.inventory instanceof PlayerInventory
         && (var1.getStack().isEmpty() || this.MojangApi(var1.getStack(), var2) && var1.getStack().getCount() < var1.getStack().getMaxCount());
   }

   private GenericContainerScreenHandler l1I11llllI11lIl() {
      return GC.player.currentScreenHandler instanceof GenericContainerScreenHandler var2 ? var2 : null;
   }

   private int I11I11Il1() {
      int var1 = this.II111II1III1() / 3;

      for (Entry var3 : this.Illl1I1I1lIlllI1l1l11111llII.entrySet()) {
         var1 = Math.min(var1, this.l1I1IIl111Il1l1l((Item)var3.getKey()) / (Integer)var3.getValue());
      }

      return var1;
   }

   private void Il11IIllIl1lII1lIl11ll() {
      ArrayList var1 = new ArrayList();
      int var2 = this.II111II1III1();
      if (var2 < 3) {
         var1.add(Items.POTION.getName().getString() + " " + var2 + "/3");
      }

      for (Entry var4 : this.Illl1I1I1lIlllI1l1l11111llII.entrySet()) {
         int var5 = this.l1I1IIl111Il1l1l((Item)var4.getKey());
         int var6 = (Integer)var4.getValue();
         if (var5 < var6) {
            var1.add(((Item)var4.getKey()).getName().getString() + " " + var5 + "/" + var6);
         }
      }

      String var7 = potion2.IlI1ll1lIIl1().getName();
      if (var1.isEmpty()) {
         I11IlIlI1II111IIIlIIlI1l.lI1Il1ll1l1l11III("Для зелья " + var7 + " ресурсов хватает");
      } else {
         I11IlIlI1II111IIIlIIlI1l.IIl11I11lI1lI("Для зелья " + var7 + " не хватает: " + String.join(", ", var1));
      }
   }

   private boolean l11llIlIl1(ItemStack var1) {
      if (!var1.isOf(Items.POTION)) {
         return false;
      }

      PotionContentsComponent var2 = (PotionContentsComponent)var1.get(DataComponentTypes.POTION_CONTENTS);
      return var2 != null && var2.potion().isPresent() && !((RegistryEntry)var2.potion().get()).equals(Potions.WATER);
   }

   @EventTarget
   public void onPlayerTick(PlayerTickEvent var1) {
      if (GC.player != null && GC.world != null && GC.interactionManager != null) {
         switch (this.lII1II1111ll1IIlIl11I1I1Ill) {
            case lIlIIIl1IlI1II:
            default:
               break;
            case ll1I11lIIllI1lII1Il1IlI:
               this.I11I1IlI();
               break;
            case I1l1llI1I111lll1IlII1ll11I1l:
               this.IlIIIIIl11lII1lIII11I1l11ll();
               break;
            case lllI11IIIlllIII111l1III:
               this.l1I1111IIlI111I1lIIl11ll1();
               break;
            case lllIl1lIlll1Illl1I1IIIlll1III:
               this.I1I1l1I111lIl1ll1();
               break;
            case lII1l1II111lIIlIIIl1III11lII:
               this.IllllllI1ll1111l1();
               break;
            case IIIll1lI1IIl1lll:
               this.I111I1Il11I();
               break;
            case I1lIIlI1lIl11IIl1llI111III:
               this.llII1Il1l1I();
               break;
            case l1Il1Il11I1I1111l11Ill1l1l1:
               this.IIIlIllIlll1llll1III();
               break;
            case llII11ll1I11:
               this.lIIlIIII11l1II1I11Il1llIIII1();
               break;
            case lI1llIII1:
               this.l1l1l1l1l11IIll1I1l1IllIl();
               break;
            case IIIlI111llIl1Ill111l11lIIIIlI:
               this.Illlll1IlI1ll11lIl();
               break;
            case l1111lI1llI1ll1:
               this.lIIlIl1lIIIIl11I();
               break;
            case ll11llII11l1lI11ll1111:
               this.I11I1II1II1l11I1();
         }
      } else {
         this.setToggled(false);
      }
   }

   private void IllllIl111ll() {
      this.lII1lIl1IlIl1lI = this.I11I11Il1();
      int var1 = this.lII1lIl1IlIl1lI * 3;
      if (this.lII1lIl1IlIl1lI <= 0) {
         if (!this.I11l11ll1lI1111Il11lIl1l1) {
            this.I11l11ll1lI1111Il11lIl1l1 = true;
            this.lI11ll1Il11lll111II = false;
            this.lII1II1111ll1IIlIl11I1I1Ill = AutoPotionBrewing.l1I1IlllIlI.ll1I11lIIllI1lII1Il1IlI;
         } else {
            this.Il11IIllIl1lII1lIl11ll();
            this.setToggled(false);
         }
      } else {
         I11IlIlI1II111IIIlIIlI1l.lI1Il1ll1l1l11III("Ресурсов хватает на " + var1 + " зелий (" + this.lII1lIl1IlIl1lI + " варки)");
         this.lII1II1111ll1IIlIl11I1I1Ill = AutoPotionBrewing.l1I1IlllIlI.I1lIIlI1lIl11IIl1llI111III;
      }
   }

   private void lIlIIl11l1III11l() {
      this.llIIl1lI1111l1I11IlI1();
      this.setToggled(false);
   }

   private void lII1ll1l1I1lIlll1() {
      if (this.lII1I1llIII1lII1Ill1.isEmpty()) {
         this.llIIl1lI1111l1I11IlI1();
         if (!this.lI11ll1Il11lll111II) {
            this.Il11IIllIl1lII1lIl11ll();
            this.setToggled(false);
         } else {
            this.IllllIl111ll();
         }
      } else {
         this.lI111lI1lllIIlIllll1I = this.lII1I1llIII1lII1Ill1.removeFirst();
         this.lII1II1111ll1IIlIl11I1I1Ill = AutoPotionBrewing.l1I1IlllIlI.I1l1llI1I111lll1IlII1ll11I1l;
         this.IllIl1IllI1.reset();
      }
   }

   private BrewingStandScreenHandler IIllI1lI1IIIII11l1l1l1llll1() {
      return GC.player.currentScreenHandler instanceof BrewingStandScreenHandler var2 ? var2 : null;
   }

   private void I111I1Il11I() {
      GenericContainerScreenHandler var1 = this.l1I11llllI11lIl();
      if (var1 == null) {
         this.IllllllI1ll1111l1();
      } else if (this.IllIl1IllI1.IIIIlIllI1111I1lIl(50L)) {
         Slot var2 = this.II1Il11l111II11IIl(var1, this::l11llIlIl1);
         if (var2 == null) {
            this.llIIl1lI1111l1I11IlI1();
            this.lII1I11l1lllIIlI1111Il1I();
         } else if (!this.II1Il11l111II11IIl(var1, var2.getStack())) {
            this.llIIl1lI1111l1I11IlI1();
            this.lI111lI1lllIIlIllll1I = null;
            this.l1l1llllll1l1lI1();
         } else {
            l1lII1IllIII.II1Il11l111II11IIl(var1.syncId, var2.id, 0, SlotActionType.QUICK_MOVE, false);
            this.IllIl1IllI1.reset();
         }
      }
   }

   private void llII1Il1l1I() {
      this.lI1III1ll1l1IlIlI.clear();

      for (BlockPos var2 : IllIlII1l1IIII11lllll1III1.l1I1IlllIlI(GC.player.getBlockPos(), 5.0F, 3.0F)) {
         BlockPos var3 = var2.toImmutable();
         if (GC.world.getBlockState(var3).isOf(Blocks.BREWING_STAND) && this.CancellableEvent(var3) != null) {
            this.lI1III1ll1l1IlIlI.add(var3);
         }
      }

      this.lI1III1ll1l1IlIlI.sort(Comparator.comparingDouble(var0 -> var0.toCenterPos().squaredDistanceTo(GC.player.getEyePos())));
      if (this.lI1III1ll1l1IlIlI.isEmpty()) {
         I11IlIlI1II111IIIlIIlI1l.IIl11I11lI1lI("Рядом нет доступных зельеварок");
         this.setToggled(false);
      } else {
         this.l1l1III1IIlI111II();
      }
   }

   private void lIIIlI1III1(ScreenHandler var1) {
      if (var1.getCursorStack().isEmpty()) {
         this.lIllIl111I1ll1I1l1I1lIl();
      } else {
         Slot var2 = this.lIIl11l111lIIl1ll(var1, this.l1llIlllllI11llII1llII1111lII);
         if (this.II1Il11l111II11IIl(var2, var1.getCursorStack())) {
            l1lII1IllIII.II1Il11l111II11IIl(var1.syncId, var2.id, 0, SlotActionType.PICKUP, false);
         } else {
            var2 = this.II1Il11l111II11IIl(var1, ItemStack::isEmpty);
            if (var2 != null) {
               l1lII1IllIII.II1Il11l111II11IIl(var1.syncId, var2.id, 0, SlotActionType.PICKUP, false);
            } else {
               I11IlIlI1II111IIIlIIlI1l.IIl11I11lI1lI("Нет свободного слота, чтобы вернуть предмет с курсора");
            }
         }
      }
   }

   private Slot lIIl11l111lIIl1ll(ScreenHandler var1, int var2) {
      return var1.slots.stream().filter(var1x -> var1x.id == var2).findFirst().orElse(null);
   }

   private void I11I1IlI() {
      this.IlI111llI1l11Il11l1II11II();
      if (this.lII1I1llIII1lII1Ill1.isEmpty()) {
         this.Il11IIllIl1lII1lIl11ll();
         this.setToggled(false);
      } else {
         this.lII1ll1l1I1lIlll1();
      }
   }

   private void I11I1II1II1l11I1() {
      BrewingStandScreenHandler var1 = this.IIllI1lI1IIIII11l1l1l1llll1();
      if (var1 == null) {
         this.lIlIl1ll1lIll1llIlllIll();
      } else if (this.IllIl1IllI1.IIIIlIllI1111I1lIl(50L)) {
         if (this.l1IllllII11ll11l1I >= ll1ll1lIl1Illl1lIlII1II1I11.length) {
            this.I11I11IlIl1();
         } else {
            int var2 = ll1ll1lIl1Illl1lIlII1II1I11[this.l1IllllII11ll11l1I];
            if (var1.getSlot(var2).getStack().isEmpty()) {
               this.l1IllllII11ll11l1I++;
               this.IllIl1IllI1.reset();
            } else {
               l1lII1IllIII.II1Il11l111II11IIl(var1.syncId, var2, 0, SlotActionType.QUICK_MOVE, false);
               this.IllIl1IllI1.reset();
            }
         }
      }
   }

   private void II1Il11l111II11IIl(AutoPotionBrewing.l1I1IlllIlI var1, Runnable var2) {
      if (this.lI111lI1lllIIlIllll1I == null) {
         var2.run();
      } else if (GC.player.currentScreenHandler instanceof GenericContainerScreenHandler) {
         this.lII1II1111ll1IIlIl11I1I1Ill = var1;
         this.lI1l11II1IIIIIIII1 = null;
         this.IllIl1IllI1.reset();
      } else if (this.IllIl1IllI1.IIIIlIllI1111I1lIl(1500L)) {
         this.lI111lI1lllIIlIllll1I = null;
         var2.run();
      } else {
         BlockHitResult var3 = this.CancellableEvent(this.lI111lI1lllIIlIllll1I);
         if (var3 == null) {
            this.lI111lI1lllIIlIllll1I = null;
            var2.run();
         } else {
            this.lI1l11II1IIIIIIII1 = I1I111ll.lI1lIIlIIll1(var3.getPos());
            if (this.lIIl1llIlI1I11Il1I1Illll(this.lI111lI1lllIIlIllll1I) && this.IllIl1IllI1.IIIIlIllI1111I1lIl(50L)) {
               IllIlII1l1IIII11lllll1III1.II1Il11l111II11IIl(var3, Hand.MAIN_HAND);
               this.IllIl1IllI1.reset();
            }
         }
      }
   }

   private void IlI111llI1l11Il11l1II11II() {
      this.lII1I1llIII1lII1Ill1.clear();

      for (BlockPos var2 : IllIlII1l1IIII11lllll1III1.l1I1IlllIlI(GC.player.getBlockPos(), 5.0F, 3.0F)) {
         BlockPos var3 = var2.toImmutable();
         if (this.IIIlll111l111(GC.world.getBlockState(var3)) && this.CancellableEvent(var3) != null) {
            this.lII1I1llIII1lII1Ill1.add(var3);
         }
      }

      this.lII1I1llIII1lII1Ill1.sort(Comparator.comparingDouble(var0 -> var0.toCenterPos().squaredDistanceTo(GC.player.getEyePos())));
   }

   private void lIlIIIIlI1I1II11lIlI1I(lI11l1IIl1II11l11lI11.II1Il11l111II11IIl var1) {
   }

   private List<Item> II1I11llI11II1lIlI1Ill11l() {
      return l1II1Illll1.IIIlI11IllIIlIllII1l1(potion2.get()).lII1I1ll1IIl();
   }

   private void l1l1III1IIlI111II() {
      this.lI1l1Il11lIl1II111IIlI11lllIIl = Math.min(this.lII1lIl1IlIl1lI, this.lI1III1ll1l1IlIlI.size());
      this.l1I1I1l1l1l1l111IIIIIl1l = 0;
      this.lIIlll1lI1IIll1lI1III11I = 0;
      this.II1IIll1lIlI111IllIlI1II = AutoPotionBrewing.II1Il11l111II11IIl.l11l1l1lII1;
      this.I1111ll1Illll1llI1();
   }

   private void I1I1l1I111lIl1ll1() {
      this.IlI111llI1l11Il11l1II11II();
      this.l1l1llllll1l1lI1();
   }

   private void I11I11IlIl1() {
      this.llIIl1lI1111l1I11IlI1();
      this.l1I1I1l1l1l1l111IIIIIl1l++;
      this.I1111ll1Illll1llI1();
   }

   private boolean RenderTickEvent(ItemStack var1) {
      return this.I1Illl111l11Illl1Il111(var1) || this.Illl1I1I1lIlllI1l1l11111llII.containsKey(var1.getItem());
   }

   private void lIIlIl1lIIIIl11I() {
      if (this.IllIl1IllI1.IIIIlIllI1111I1lIl(20000L)) {
         this.lIIlll1lI1IIll1lI1III11I++;
         if (this.lIIlll1lI1IIll1lI1III11I >= this.ll1l11lI1llIIIllI1l1111111lI.size()) {
            this.II1IIll1lIlI111IllIlI1II = AutoPotionBrewing.II1Il11l111II11IIl.lI1l111llIlllI1111lI11lIIII1;
         } else {
            this.II1IIll1lIlI111IllIlI1II = AutoPotionBrewing.II1Il11l111II11IIl.I1lIl1Ill1llIlIl1I1Il;
         }

         this.I1111ll1Illll1llI1();
      }
   }

   private void Illlll1IlI1ll11lIl() {
      BrewingStandScreenHandler var1 = this.IIllI1lI1IIIII11l1l1l1llll1();
      if (var1 == null) {
         this.lIlIl1ll1lIll1llIlllIll();
      } else if (this.IllIl1IllI1.IIIIlIllI1111I1lIl(50L)) {
         if (this.IIllIII1I1lIIIIl1l1I111IlII11 == AutoPotionBrewing.l1lll11l1l.l11IlI1l1IlIll11II1 && !var1.getCursorStack().isEmpty()) {
            this.lIIIlI1III1(var1);
            this.IllIl1IllI1.reset();
         } else if (this.lIIlll1lI1IIll1lI1III11I >= this.ll1l11lI1llIIIllI1l1111111lI.size()) {
            this.I11I11IlIl1();
         } else {
            Item var2 = this.ll1l11lI1llIIIllI1l1111111lI.get(this.lIIlll1lI1IIll1lI1III11I);
            if (this.IIllIII1I1lIIIIl1l1I111IlII11 != AutoPotionBrewing.l1lll11l1l.l11IlI1l1IlIll11II1) {
               this.II1Il11l111II11IIl(var1, var1x -> var1x.isOf(var2), 3);
               this.IllIl1IllI1.reset();
            } else if (!var1.getSlot(3).getStack().isEmpty()) {
               this.lIllIl111I1ll1I1l1I1lIl();
               this.I11I11IlIl1();
            } else if (!this.II1Il11l111II11IIl(var1, var1x -> var1x.isOf(var2), 3)) {
               I11IlIlI1II111IIIlIIlI1l.IIl11I11lI1lI("Не найден ингредиент: " + var2.getName().getString());
               this.lIlIIl11l1III11l();
            } else {
               this.IllIl1IllI1.reset();
            }
         }
      }
   }

   private int II1Il11l111II11IIl(BrewingStandScreenHandler var1) {
      if (var1.getCursorStack().isEmpty() && this.IIllIII1I1lIIIIl1l1I111IlII11 == AutoPotionBrewing.l1lll11l1l.l11IlI1l1IlIll11II1) {
         for (int var2 = 0; var2 < ll1ll1lIl1Illl1lIlII1II1I11.length; var2++) {
            if (!this.I1Illl111l11Illl1Il111(var1.getSlot(ll1ll1lIl1Illl1lIlII1II1I11[var2]).getStack())) {
               return var2;
            }
         }

         return -1;
      } else {
         return 0;
      }
   }

   private Map<Item, Integer> l11Il1Il1IIl(List<Item> var1) {
      LinkedHashMap var2 = new LinkedHashMap();
      this.II1Il11l111II11IIl(var2, Items.BLAZE_POWDER, 1);

      for (Item var4 : var1) {
         this.II1Il11l111II11IIl(var2, var4, 1);
      }

      return var2;
   }

   @Override
   public void onEnable() {
      if (__avt == 23070) {
         if (GC.player != null && GC.player.networkHandler != null) {
            this.ll1l11lI1llIIIllI1l1111111lI = this.II1I11llI11II1lIlI1Ill11l();
            this.Illl1I1I1lIlllI1l1l11111llII = this.l11Il1Il1IIl(this.ll1l11lI1llIIIllI1l1111111lI);
            this.lII1lIl1IlIl1lI = 0;
            this.lI1l1Il11lIl1II111IIlI11lllIIl = 0;
            this.l1I1I1l1l1l1l111IIIIIl1l = 0;
            this.lIIlll1lI1IIll1lI1III11I = 0;
            this.l1lIII11111IlIII = 0;
            this.l1IllllII11ll11l1I = 0;
            this.lIllIl111I1ll1I1l1I1lIl();
            this.I11l11ll1lI1111Il11lIl1l1 = false;
            this.lI11ll1Il11lll111II = false;
            this.II1IIll1lIlI111IllIlI1II = AutoPotionBrewing.II1Il11l111II11IIl.l11l1l1lII1;
            this.lII1111l1 = null;
            this.lI111lI1lllIIlIllll1I = null;
            this.lI1l11II1IIIIIIII1 = null;
            this.lI1III1ll1l1IlIlI.clear();
            this.lII1I1llIII1lII1Ill1.clear();
            this.IllllIl111ll();
            this.IllIl1IllI1.reset();
            super.onEnable();
         } else {
            this.setEnabled(false);
         }
      } else {
         throw new IllegalStateException();
      }
   }

   private void l1l1llllll1l1lI1() {
      if (this.lII1I1llIII1lII1Ill1.isEmpty()) {
         this.lII1I11l1lllIIlI1111Il1I();
      } else {
         this.lI111lI1lllIIlIllll1I = this.lII1I1llIII1lII1Ill1.removeFirst();
         this.lII1II1111ll1IIlIl11I1I1Ill = AutoPotionBrewing.l1I1IlllIlI.lII1l1II111lIIlIIIl1III11lII;
         this.IllIl1IllI1.reset();
      }
   }

   private boolean IIIlll111l111(BlockState var1) {
      return var1.isOf(Blocks.CHEST) || var1.isOf(Blocks.TRAPPED_CHEST) || var1.isOf(Blocks.BARREL);
   }

   private void IlIIIIIl11lII1lIII11I1l11ll() {
      this.II1Il11l111II11IIl(AutoPotionBrewing.l1I1IlllIlI.lllI11IIIlllIII111l1III, this::lII1ll1l1I1lIlll1);
   }

   private void l1I1111IIlI111I1lIIl11ll1() {
      GenericContainerScreenHandler var1 = this.l1I11llllI11lIl();
      if (var1 == null) {
         this.IlIIIIIl11lII1lIII11I1l11ll();
      } else if (this.IllIl1IllI1.IIIIlIllI1111I1lIl(50L)) {
         Slot var2 = this.l1I1IlllIlI(var1);
         if (var2 == null) {
            this.llIIl1lI1111l1I11IlI1();
            this.lI111lI1lllIIlIllll1I = null;
            this.lII1ll1l1I1lIlll1();
         } else if (!this.Il11lIll1lIl1l1IIll(var2.getStack())) {
            this.llIIl1lI1111l1I11IlI1();
            this.lI111lI1lllIIlIllll1I = null;
            this.lII1ll1l1I1lIlll1();
         } else {
            l1lII1IllIII.II1Il11l111II11IIl(var1.syncId, var2.id, 0, SlotActionType.QUICK_MOVE, false);
            this.lI11ll1Il11lll111II = true;
            this.IllIl1IllI1.reset();
         }
      }
   }

   enum II1Il11l111II11IIl {
      l11l1l1lII1,
      I1lIl1Ill1llIlIl1I1Il,
      lllIIlI1IIl1IlII1lI,
      lI1l111llIlllI1111lI11lIIII1;

      private static final int __avt = __aetherealVaultGate();

      private static int __aetherealVaultGate() {
         return 23070;
      }
   }

   @FunctionalInterface
   interface IllI1l1l1 {
      boolean matches(ItemStack var1);
   }

   enum l1I1IlllIlI {
      lIlIIIl1IlI1II,
      ll1I11lIIllI1lII1Il1IlI,
      I1l1llI1I111lll1IlII1ll11I1l,
      lllI11IIIlllIII111l1III,
      lllIl1lIlll1Illl1I1IIIlll1III,
      lII1l1II111lIIlIIIl1III11lII,
      IIIll1lI1IIl1lll,
      I1lIIlI1lIl11IIl1llI111III,
      l1Il1Il11I1I1111l11Ill1l1l1,
      llII11ll1I11,
      lI1llIII1,
      IIIlI111llIl1Ill111l11lIIIIlI,
      l1111lI1llI1ll1,
      ll11llII11l1lI11ll1111;

      private static final int __avt = __aetherealVaultGate();

      private static int __aetherealVaultGate() {
         return 23070;
      }

      private AutoPotionBrewing.l1I1IlllIlI values(String var1) {
         return null;
      }
   }

   enum l1lll11l1l {
      l11IlI1l1IlIll11II1,
      llIIl11I11l11II,
      I1I1lIl1lI1lIIll1l,
      I1l1IlI11ll11IlIIIl1IIl1l11I;

      private static final int __avt = __aetherealVaultGate();

      private static int __aetherealVaultGate() {
         return 23070;
      }
   }
}
