package org.zenith.client.modules.impl.player;

import com.darkmagician6.eventapi.EventTarget;
import java.util.Set;
import net.minecraft.client.network.ClientPlayerEntity;
import net.minecraft.client.world.ClientWorld;
import net.minecraft.entity.Entity;
import net.minecraft.entity.ItemEntity;
import net.minecraft.entity.player.PlayerInventory;
import net.minecraft.item.Item;
import net.minecraft.item.ItemStack;
import net.minecraft.item.Items;
import net.minecraft.util.math.Vec3d;
import org.zenith.I11IlIlI1II111IIIlIIlI1l;
import org.zenith.ModuleInfo;
import org.zenith.ModuleCategory;
import org.zenith.I1lllI1I1IIl1l1;
import org.zenith.Module;
import org.zenith.BooleanSetting;
import org.zenith.PlayerTickEvent;

@ModuleInfo(name = "TpLoot", category = ModuleCategory.PLAYER, description = "module.tploot.description")
public final class TpLoot extends Module {
   public static final TpLoot l111lIIlIIIIl = new TpLoot();
   private static final int lIlI11I1lllI111l = 100;
   private static final double l11IlI1lI1II1lIIIIII1 = 4.0;
   private static final Set<Item> llllIIIllI = Set.of(
      Items.ROTTEN_FLESH,
      Items.BONE,
      Items.BONE_MEAL,
      Items.STRING,
      Items.ARROW,
      Items.SPECTRAL_ARROW,
      Items.TIPPED_ARROW,
      Items.SPIDER_EYE,
      Items.FERMENTED_SPIDER_EYE,
      Items.LEATHER,
      Items.RABBIT_HIDE,
      Items.FEATHER,
      Items.WHEAT_SEEDS,
      Items.BEETROOT_SEEDS,
      Items.MELON_SEEDS,
      Items.PUMPKIN_SEEDS,
      Items.DIRT,
      Items.COARSE_DIRT,
      Items.ROOTED_DIRT,
      Items.GRASS_BLOCK,
      Items.COBBLESTONE,
      Items.ANDESITE,
      Items.DIORITE,
      Items.GRANITE,
      Items.COBBLED_DEEPSLATE,
      Items.GRAVEL,
      Items.SAND,
      Items.RED_SAND,
      Items.NETHERRACK,
      Items.STICK,
      Items.BOWL,
      Items.SNOWBALL,
      Items.EGG,
      Items.BLUE_EGG,
      Items.BROWN_EGG,
      Items.CACTUS,
      Items.KELP,
      Items.DRIED_KELP,
      Items.POISONOUS_POTATO,
      Items.GLASS_BOTTLE,
      Items.INK_SAC,
      Items.GLOW_INK_SAC,
      Items.SUGAR_CANE
   );
   private final BooleanSetting leaveUnder = new BooleanSetting("module.tpLoot.leaveUnder", "module.tpLoot.leaveUnder.desc", true);
   private ItemEntity III1l1IlIlIll1Ill;
   private ItemStack III1lll1ll1lII1I11IlIlIl = ItemStack.EMPTY;
   private Vec3d I1l1lIl1l1lllIII1II1;
   private ClientWorld I11IIlIl1;
   private ClientPlayerEntity player;
   private int lll1l11llIIl1III11III;
   private int I11I1l1lI1Il11I111lIIllIIIIl1;
   private boolean lIl11lIIl1llIl1l1IlllI;
   private static final int __avt = __aetherealVaultGate();

   private void llllIl111l11llllll1Il11II() {
      this.setToggled(false);
   }

   private TpLoot() {
   }

   @Override
   public void onDisable() {
      if (__avt == 23070) {
         this.clear();
         super.onDisable();
      } else {
         throw new IllegalStateException();
      }
   }

   private static boolean IllI1l1l1(ItemEntity var0) {
      return var0 != null && var0.isAlive() && !var0.isRemoved() && !var0.getStack().isEmpty();
   }

   private static boolean canFit(ItemStack var0) {
      PlayerInventory var1 = GC.player.getInventory();

      for (int var2 = 0; var2 < 36; var2++) {
         ItemStack var3 = var1.getStack(var2);
         if (var3.isEmpty() || ItemStack.areItemsAndComponentsEqual(var3, var0) && var3.getCount() < var3.getMaxCount()) {
            return true;
         }
      }

      ItemStack var4 = var1.getStack(40);
      return ItemStack.areItemsAndComponentsEqual(var4, var0) && var4.getCount() < var4.getMaxCount();
   }

   @EventTarget
   public void onPlayerTick(PlayerTickEvent var1) {
      if (this.I11IIlIl1 != GC.world || this.player != GC.player) {
         boolean var2 = this.III1l1IlIlIll1Ill != null;
         this.clear();
         this.I11IIlIl1 = GC.world;
         this.player = GC.player;
         if (var2) {
            this.llllIl111l11llllll1Il11II();
            return;
         }
      }

      if (!I1lllI1I1IIl1l1.ModeSetting()) {
         this.llllIl111l11llllll1Il11II();
      } else if (GC.currentScreen == null && GC.getOverlay() == null && GC.player.currentScreenHandler == GC.player.playerScreenHandler) {
         if (I1lllI1I1IIl1l1.isActive()) {
            if (this.III1l1IlIlIll1Ill != null && !I1lllI1I1IIl1l1.ItemFilter(this)) {
               this.llllIl111l11llllll1Il11II();
            }
         } else {
            if (this.lIl11lIIl1llIl1l1IlllI) {
               this.lIl11lIIl1llIl1l1IlllI = false;
               if (this.I1l1lIl1l1lllIII1II1 == null || GC.player.getEntityPos().squaredDistanceTo(this.I1l1lIl1l1lllIII1II1) > 4.0) {
                  I11IlIlI1II111IIIlIIlI1l.IIl11I11lI1lI("TpLoot: телепорт не удался");
                  this.llllIl111l11llllll1Il11II();
                  return;
               }

               this.I11I1l1lI1Il11I111lIIllIIIIl1 = 0;
            }

            if (this.III1l1IlIlIll1Ill == null) {
               ItemEntity var4 = this.lI1l11I11I1I11l1I1I1();
               if (var4 == null) {
                  I11IlIlI1II111IIIlIIlI1l.lI1Il1ll1l1l11III("TpLoot: рядом нет ценного лута");
                  this.llllIl111l11llllll1Il11II();
               } else {
                  this.III1lll1ll1lII1I11IlIlIl = var4.getStack().copyWithCount(1);
                  this.lll1l11llIIl1III11III = this.IllIII1IlI11llIIIIllIlI1I1ll();
                  Vec3d var3 = var4.getEntityPos();
                  if (I1lllI1I1IIl1l1.II1Il11l111II11IIl(this, var3)) {
                     this.III1l1IlIlIll1Ill = var4;
                     this.I1l1lIl1l1lllIII1II1 = var3;
                     this.lIl11lIIl1llIl1l1IlllI = true;
                  } else {
                     this.III1lll1ll1lII1I11IlIlIl = ItemStack.EMPTY;
                  }
               }
            } else if (this.IllIII1IlI11llIIIIllIlI1I1ll() <= this.lll1l11llIIl1III11III && IllI1l1l1(this.III1l1IlIlIll1Ill)) {
               if (++this.I11I1l1lI1Il11I111lIIllIIIIl1 >= 100) {
                  this.llllIl111l11llllll1Il11II();
               }
            } else {
               I11IlIlI1II111IIIlIIlI1l.lI1Il1ll1l1l11III("TpLoot: подобрал " + this.III1lll1ll1lII1I11IlIlIl.getName().getString());
               if (this.leaveUnder.isEnabled()) {
                  I1lllI1I1IIl1l1.IlIlII1l1lI1I1l1III1llllI1111(this);
               }

               this.llllIl111l11llllll1Il11II();
            }
         }
      } else {
         if (this.III1l1IlIlIll1Ill != null) {
            this.llllIl111l11llllll1Il11II();
         }
      }
   }

   private ItemEntity lI1l11I11I1I11l1I1I1() {
      ItemEntity var1 = null;
      double var2 = Double.MAX_VALUE;

      for (Entity var5 : GC.world.getEntities()) {
         if (var5 instanceof ItemEntity var6 && IllI1l1l1(var6)) {
            ItemStack var7 = var6.getStack();
            if (!llllIIIllI.contains(var7.getItem()) && canFit(var7) && I1lllI1I1IIl1l1.StoreManager(var6.getEntityPos())) {
               double var8 = GC.player.squaredDistanceTo(var6);
               if (var8 < var2) {
                  var2 = var8;
                  var1 = var6;
               }
            }
         }
      }

      return var1;
   }

   @Override
   public void onEnable() {
      if (__avt == 23070) {
         super.onEnable();
         if (this.isEnabled()) {
            this.clear();
            if (!I1lllI1I1IIl1l1.ModeSetting()) {
               I11IlIlI1II111IIIlIIlI1l.IIl11I11lI1lI("TpLoot: включи /fly");
               this.setToggled(false);
            }
         }
      } else {
         throw new IllegalStateException();
      }
   }

   private int IllIII1IlI11llIIIIllIlI1I1ll() {
      if (this.III1lll1ll1lII1I11IlIlIl.isEmpty()) {
         return 0;
      }

      PlayerInventory var1 = GC.player.getInventory();
      int var2 = 0;

      for (int var3 = 0; var3 < 36; var3++) {
         ItemStack var4 = var1.getStack(var3);
         if (ItemStack.areItemsAndComponentsEqual(this.III1lll1ll1lII1I11IlIlIl, var4)) {
            var2 += var4.getCount();
         }
      }

      ItemStack var5 = var1.getStack(40);
      if (ItemStack.areItemsAndComponentsEqual(this.III1lll1ll1lII1I11IlIlIl, var5)) {
         var2 += var5.getCount();
      }

      return var2;
   }

   private static int __aetherealVaultGate() {
      return 23070;
   }

   private void clear() {
      I1lllI1I1IIl1l1.Illll1l1l1Il(this);
      this.III1l1IlIlIll1Ill = null;
      this.III1lll1ll1lII1I11IlIlIl = ItemStack.EMPTY;
      this.I1l1lIl1l1lllIII1II1 = null;
      this.lIl11lIIl1llIl1l1IlllI = false;
      this.lll1l11llIIl1III11III = this.I11I1l1lI1Il11I111lIIllIIIIl1 = 0;
      this.I11IIlIl1 = null;
      this.player = null;
   }
}
