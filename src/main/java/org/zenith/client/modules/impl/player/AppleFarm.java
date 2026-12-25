package org.zenith.client.modules.impl.player;

import com.darkmagician6.eventapi.EventTarget;
import java.util.function.Predicate;
import java.util.function.ToDoubleFunction;
import java.util.stream.IntStream;
import net.minecraft.block.BlockState;
import net.minecraft.block.Blocks;
import net.minecraft.block.SaplingBlock;
import net.minecraft.client.gui.screen.ingame.GenericContainerScreen;
import net.minecraft.component.DataComponentTypes;
import net.minecraft.component.type.ItemEnchantmentsComponent;
import net.minecraft.enchantment.Enchantments;
import net.minecraft.item.AxeItem;
import net.minecraft.item.BlockItem;
import net.minecraft.item.HoeItem;
import net.minecraft.item.Item;
import net.minecraft.item.ItemStack;
import net.minecraft.item.Items;
import net.minecraft.item.consume.UseAction;
import net.minecraft.registry.RegistryKeys;
import net.minecraft.registry.tag.BlockTags;
import net.minecraft.screen.PlayerScreenHandler;
import net.minecraft.screen.ScreenHandler;
import net.minecraft.screen.slot.Slot;
import net.minecraft.screen.slot.SlotActionType;
import net.minecraft.text.TranslatableTextContent;
import net.minecraft.util.Hand;
import net.minecraft.util.hit.BlockHitResult;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.Box;
import net.minecraft.util.math.Direction;
import net.minecraft.util.math.MathHelper;
import net.minecraft.util.math.Vec3d;
import net.minecraft.util.math.Vec3i;
import net.minecraft.util.math.BlockPos.Mutable;
import org.zenith.I111Ill1lIllIIIl;
import org.zenith.I11IlIlI1II111IIIlIIlI1l;
import org.zenith.ModuleInfo;
import org.zenith.ModuleCategory;
import org.zenith.IlIl1llIlI11IllI11IIIII11l111I;
import org.zenith.Module;
import org.zenith.l1lII1IllIII;
import org.zenith.PlayerTickEvent;
import org.zenith.lIlIIlI1IlllI11;
import project.weye.metadata.Allow2Generation;
import project.weye.metadata.Allow2Generation.GenerationLevel;

@ModuleInfo(name = "AppleFarm", category = ModuleCategory.PLAYER, description = "module.applefarm.description")
@Allow2Generation(level = GenerationLevel.FAST)
public final class AppleFarm extends Module {
   public static final AppleFarm llII1l1IlI11I1IIl11llII = new AppleFarm();
   private static final double I1lIlll1l11I = 10.0;
   private boolean lIlll1IIllIlIlIl1l1ll1;
   private static final int __avt = __aetherealVaultGate();

   private static int __aetherealVaultGate() {
      return 23070;
   }

   private double Il11lIIlI111Il(BlockPos var1) {
      return GC.player.getEyePos().squaredDistanceTo(Vec3d.ofCenter(var1));
   }

   private boolean lllIlIlll11l11II1ll() {
      return this.Animation(Items.APPLE) > 128 || this.Animation(Items.OAK_LOG) > 192;
   }

   private boolean StoreManager(Slot var1) {
      return var1.inventory == GC.player.getInventory();
   }

   private int Animation(Item var1) {
      int var2 = 0;

      for (int var3 = 0; var3 < 36; var3++) {
         ItemStack var4 = GC.player.getInventory().getStack(var3);
         if (var4.getItem() == var1) {
            var2 += var4.getCount();
         }
      }

      return var2;
   }

   private void IIIl1llll1lIIlI1lIlII1l1lI1III(BlockPos var1) {
      boolean var2 = GC.world.getBlockState(var1.up()).getBlock() instanceof SaplingBlock;
      Predicate var3 = var2
         ? var0 -> var0.isOf(Items.BONE_MEAL)
         : var0 -> var0.getItem() instanceof BlockItem var1x && var1x.getBlock() instanceof SaplingBlock;
      if (!var3.test(GC.player.getMainHandStack())) {
         this.I1I1lI111lII1(var3);
      } else {
         Vec3d var4 = new Vec3d(var1.getX() + 0.5, var1.getY() + 1, var1.getZ() + 0.5);
         if (this.FriendPreferences(var4) && GC.player.age % 4 == 0) {
            GC.interactionManager.interactBlock(GC.player, Hand.MAIN_HAND, new BlockHitResult(var4, Direction.UP, var2 ? var1.up() : var1, false));
            GC.player.swingHand(Hand.MAIN_HAND);
         }
      }
   }

   private boolean IllllIlIl11I1() {
      return this.Animation(Items.OAK_SAPLING) == 0 || this.Animation(Items.BONE_MEAL) == 0;
   }

   @Override
   public void onDisable() {
      if (__avt == 23070) {
         this.lIlll1IIllIlIlIl1l1ll1 = false;
         super.onDisable();
      } else {
         throw new IllegalStateException();
      }
   }

   private boolean l1llIlll1IIIIll11l1l11lII(ItemStack var1) {
      return var1.getItem() instanceof BlockItem var2 && !(var2.getBlock() instanceof SaplingBlock)
         ? !var1.isOf(Items.BONE_MEAL) || var1.isOf(Items.BONE) && this.Animation(Items.BONE_MEAL) == 0
         : true;
   }

   private boolean lll1IIll1Il1lIIIIIllI11I1l1l1(ItemStack var1) {
      return var1.isOf(Items.BEEF)
         || var1.isOf(Items.PORKCHOP)
         || var1.isOf(Items.CHICKEN)
         || var1.isOf(Items.MUTTON)
         || var1.isOf(Items.RABBIT)
         || var1.isOf(Items.COD)
         || var1.isOf(Items.SALMON)
         || var1.isOf(Items.POTATO);
   }

   private void II1Il11l111II11IIl(ScreenHandler var1, int var2, int var3, SlotActionType var4) {
      GC.interactionManager.clickSlot(var1.syncId, var2, var3, var4, GC.player);
   }

   private void lIIlll1llllllI1I1II1111IIl11I1() {
      if (GC.player.age % 2 == 0) {
         PlayerScreenHandler var1 = GC.player.playerScreenHandler;
         if (var1.getSlot(0).getStack().isOf(Items.BONE_MEAL)) {
            this.II1Il11l111II11IIl(var1, 0, 0, SlotActionType.QUICK_MOVE);
            GC.player.closeHandledScreen();
         } else {
            int var2 = this.l11II1IIl1IIlIll1IIl(Items.BONE);
            if (var2 >= 0) {
               this.II1Il11l111II11IIl(var1, var2, 0, SlotActionType.PICKUP);
               this.II1Il11l111II11IIl(var1, 1, 0, SlotActionType.PICKUP);
            }
         }
      }
   }

   private double AttackEntityEvent(ItemStack var1) {
      return var1.isDamageable() && var1.getMaxDamage() > 0 ? (1.0 - (double)var1.getDamage() / var1.getMaxDamage()) * 100.0 : 100.0;
   }

   private BlockPos II1Il11l111II11IIl(double var1, Predicate<BlockState> var3, ToDoubleFunction<BlockPos> var4) {
      return this.II1Il11l111II11IIl(var1, var3, var4, false);
   }

   private int II1Il11l111II11IIl(ScreenHandler var1, boolean var2, int var3, Predicate<ItemStack> var4) {
      int var5 = 0;

      for (Slot var7 : var1.slots) {
         if (var5 >= var3) {
            break;
         }

         if (this.StoreManager(var7) != var2 && var4.test(var7.getStack())) {
            this.II1Il11l111II11IIl(var1, var7.id, 0, SlotActionType.QUICK_MOVE);
            var5++;
         }
      }

      return var5;
   }

   private double ll1lII1l1I1IlIl1II1(BlockPos var1) {
      Vec3d var2 = GC.player.getEyePos();
      Vec3d var3 = GC.player.getRotationVec(1.0F);
      Vec3d var4 = Vec3d.ofCenter(var1).subtract(var2);
      double var5 = var4.dotProduct(var3);
      return var5 <= 0.0 ? 1.7976922776554332E308 : var4.subtract(var3.multiply(var5)).lengthSquared();
   }

   private void lI1lIIlIIll1(BlockPos var1) {
      if (var1 != null && this.FriendPreferences(var1.toCenterPos()) && GC.player.age % 4 == 0) {
         Vec3d var2 = var1.toCenterPos();
         Vec3d var3 = new Box(var1).raycast(GC.player.getEyePos(), var2).orElse(var2);
         GC.interactionManager.interactBlock(GC.player, Hand.MAIN_HAND, new BlockHitResult(var3, Direction.getFacing(var3.subtract(var2)), var1, false));
      }
   }

   private void II1Il11l111II11IIl(BlockPos var1, Predicate<ItemStack> var2) {
      if (!var2.test(GC.player.getMainHandStack())) {
         this.I1I1lI111lII1(var2);
      } else if (!(GC.player.getMainHandStack().getItem() instanceof AxeItem) || !(GC.player.getAttackCooldownProgress(0.0F) <= 0.15F)) {
         Vec3d var3 = var1.toCenterPos();
         if (this.FriendPreferences(var3)) {
            Vec3d var4 = new Box(var1).raycast(GC.player.getEyePos(), var3).orElse(var3);
            GC.interactionManager.updateBlockBreakingProgress(var1, Direction.getFacing(var4.subtract(var3)));
            GC.player.swingHand(Hand.MAIN_HAND);
         }
      }
   }

   private void I1II11IlIl1Il1II() {
   }

   private int l11II1IIl1IIlIll1IIl(Item var1) {
      for (Slot var3 : GC.player.playerScreenHandler.slots) {
         if (this.StoreManager(var3) && var3.getStack().isOf(var1)) {
            return var3.id;
         }
      }

      return -1;
   }

   private BlockPos II1Il11l111II11IIl(double var1, Predicate<BlockState> var3, ToDoubleFunction<BlockPos> var4, boolean var5) {
      BlockPos var6 = GC.player.getBlockPos();
      Vec3d var7 = GC.player.getEyePos();
      BlockPos var8 = null;
      double var9 = 1.7976922776554332E308;
      double var11 = var1 * var1;
      int var13 = (int)Math.ceil(var1);
      Mutable var14 = new Mutable();

      for (int var15 = -var13; var15 <= var13; var15++) {
         for (int var16 = -var13; var16 <= var13; var16++) {
            for (int var17 = -var13; var17 <= var13; var17++) {
               double var18 = var6.getX() + var15 + 0.5 - var7.x;
               double var20 = var6.getY() + var16 + 0.5 - var7.y;
               double var22 = var6.getZ() + var17 + 0.5 - var7.z;
               double var24 = var18 * var18 + var20 * var20 + var22 * var22;
               if (!(var24 > var11)) {
                  var14.set(var6.getX() + var15, var6.getY() + var16, var6.getZ() + var17);
                  if (var3.test(GC.world.getBlockState(var14))) {
                     double var26 = var5 ? var24 : var4.applyAsDouble(var14);
                     if (var26 < var9) {
                        var9 = var26;
                        var8 = var14.toImmutable();
                     }
                  }
               }
            }
         }
      }

      return var8;
   }

   private void I1l1I1IlIIIl1lIII() {
      float var1 = this.l1lll1lIlI1II11l1();
      IlIl1llIlI11IllI11IIIII11l111I.Il1II11Ill1Il11l1llIl11lIIIIl(var1 * 10.0F, MathHelper.clamp(var1 / 4.0F, -30.0F, 30.0F));
      if (GC.player.age % 5 == 0) {
         PlayerScreenHandler var2 = GC.player.playerScreenHandler;
         int var3 = -1;
         int var4 = -1;

         for (Slot var6 : var2.slots) {
            if (this.StoreManager(var6) && var6.getStack().isOf(Items.OAK_SAPLING) && var6.getStack().getCount() > var4) {
               var4 = var6.getStack().getCount();
               var3 = var6.id;
            }
         }

         for (Slot var8 : var2.slots) {
            if (this.StoreManager(var8) && (var8.getStack().isOf(Items.STICK) || var8.getStack().isOf(Items.OAK_SAPLING) && var8.id != var3)) {
               this.II1Il11l111II11IIl(var2, var8.id, 1, SlotActionType.THROW);
            }
         }
      }
   }

   @EventTarget
   public void onPlayerTick(PlayerTickEvent var1) {
      if (__avt != 23070) {
         throw new IllegalStateException();
      }

      if (GC.player != null && GC.world != null && GC.interactionManager != null) {
         if (GC.player.age % 600 < 10) {
            if (GC.player.getMainHandStack().getItem() instanceof AxeItem) {
               GC.player.getInventory().setSelectedSlot((int)lIlIIlI1IlllI11.UserSearchApi(0.0, 8.0));
            }
         } else if (!this.IllllI1lIIIIl1I1lll111(19)) {
            if (I111Ill1lIllIIIl.IllI1l1l1(AppleFarm.class) && this.I1llllllIl11l1I1IIIIIII11l()) {
               BlockPos var2 = this.II1Il11l111II11IIl(5.0, var0 -> var0.isIn(BlockTags.LEAVES), this::ll1lII1l1I1IlIl1II1);
               if (var2 != null) {
                  this.II1Il11l111II11IIl(var2, var0 -> var0.getItem() instanceof HoeItem);
               } else {
                  BlockPos var3 = this.II1Il11l111II11IIl(5.0, var0 -> var0.isIn(BlockTags.LOGS), Vec3i::getY);
                  if (var3 != null) {
                     this.II1Il11l111II11IIl(var3, var0 -> var0.getItem() instanceof AxeItem);
                  } else if (GC.currentScreen instanceof GenericContainerScreen) {
                     this.I11Il11I11l1Il1lll11();
                  } else if (this.Animation(Items.BONE) > 0 && this.Animation(Items.BONE_MEAL) == 0) {
                     this.lIIlll1llllllI1I1II1111IIl11I1();
                  } else if (!this.lllIlIlll11l11II1ll() && !this.IllllIlIl11I1()) {
                     BlockPos var4 = this.II1Il11l111II11IIl(16.0, var0 -> var0.isIn(BlockTags.DIRT));
                     if (var4 != null) {
                        if (this.Animation(Items.STICK) <= 128 && this.Animation(Items.OAK_SAPLING) <= 128) {
                           this.IIIl1llll1lIIlI1lIlII1l1lI1III(var4);
                        } else {
                           this.I1l1I1IlIIIl1lIII();
                        }
                     }
                  } else {
                     this.I11Il11I11l1Il1lll11();
                  }
               }
            }
         }
      }
   }

   private void I11Il11I11l1Il1lll11() {
      if (!(GC.currentScreen instanceof GenericContainerScreen var1)) {
         this.lI1lIIlIIll1(this.II1Il11l111II11IIl(5.0, var1x -> var1x.isOf(this.lllIlIlll11l11II1ll() ? Blocks.CHEST : Blocks.BARREL)));
      } else if (GC.player.age % 50 == 0) {
         GC.player.closeHandledScreen();
      } else if (GC.player.age % 2 == 0) {
         ScreenHandler var6 = var1.getScreenHandler();
         boolean var3 = var1.getTitle().getContent() instanceof TranslatableTextContent var4 && var4.getKey().contains("chest");
         int var7;
         if (var3) {
            var7 = this.II1Il11l111II11IIl(var6, false, 5, var0 -> var0.isOf(Items.APPLE) || var0.isOf(Items.OAK_LOG));
         } else {
            var7 = this.IllllIlIl11I1() ? this.II1Il11l111II11IIl(var6, true, 3, this::l1llIlll1IIIIll11l1l11lII) : 0;
         }

         if (var7 == 0) {
            GC.player.closeHandledScreen();
         }
      }
   }

   private BlockPos II1Il11l111II11IIl(double var1, Predicate<BlockState> var3) {
      return this.II1Il11l111II11IIl(var1, var3, null, true);
   }

   private boolean FriendPreferences(Vec3d var1) {
      IlIl1llIlI11IllI11IIIII11l111I.I1Il11IlI(var1);
      return IlIl1llIlI11IllI11IIIII11l111I.l1I1IlllIlI(var1, 20.0F);
   }

   private boolean IllllI1lIIIIl1I1lll111(int var1) {
      if (GC.player.getHungerManager().getFoodLevel() < var1 && I111Ill1lIllIIIl.IllI1l1l1(AppleFarm.class)) {
         int var2 = -1;
         int var3 = Integer.MAX_VALUE;

         for (int var4 = 0; var4 < 36 && var3 > 0; var4++) {
            ItemStack var5 = GC.player.getInventory().getStack(var4);
            if (!var5.isEmpty()
               && var5.getUseAction() == UseAction.EAT
               && !var5.contains(DataComponentTypes.CUSTOM_NAME)
               && !var5.isOf(Items.CHORUS_FRUIT)
               && !var5.isOf(Items.PUFFERFISH)
               && !var5.isOf(Items.DRIED_KELP)) {
               byte var6;
               if (var5.isOf(Items.ENCHANTED_GOLDEN_APPLE)) {
                  var6 = 3;
               } else if (var5.isOf(Items.GOLDEN_APPLE)) {
                  var6 = 2;
               } else {
                  var6 = (byte)(this.lll1IIll1Il1lIIIIIllI11I1l1l1(var5) ? 1 : 0);
               }

               if (var6 < var3) {
                  var3 = var6;
                  var2 = var4;
               }
            }
         }

         if (var2 < 0) {
            return false;
         }

         if (var2 > 8) {
            if (GC.player.age % 5 == 0) {
               this.II1Il11l111II11IIl(GC.player.playerScreenHandler, this.llI11Il1II1ll1I1IIIII11(var2), 8, SlotActionType.SWAP);
            }

            return true;
         } else {
            GC.player.getInventory().setSelectedSlot(var2);
            if (!GC.player.isUsingItem() || GC.player.getActiveHand() != Hand.MAIN_HAND) {
               GC.interactionManager.interactItem(GC.player, Hand.MAIN_HAND);
            }

            return true;
         }
      } else {
         return false;
      }
   }

   private AppleFarm() {
   }

   private float l1lll1lIlI1II11l1() {
      float var1 = GC.player.age + GC.getRenderTickCounter().getTickProgress(false);
      return (float)(
         (Math.sin(var1 * 0.31F) * 0.5 + Math.sin(var1 * 0.73F + 1.1F) * 0.30000003042305273 + Math.sin(var1 * 1.7F + 2.6F) * 0.2000000149681302) * 8.0
      );
   }

   private void I1I1lI111lII1(Predicate<ItemStack> var1) {
      int var2 = IntStream.range(0, 36).filter(var1x -> var1.test(GC.player.getInventory().getStack(var1x))).findFirst().orElse(-1);
      if (var2 >= 0) {
         if (var2 < 9) {
            GC.player.getInventory().setSelectedSlot(var2);
         } else if (GC.player.age % 4 == 0) {
            int var3 = IntStream.range(0, 9)
               .filter(var0 -> GC.player.getInventory().getStack(var0).isEmpty())
               .findFirst()
               .orElse(GC.player.getInventory().getSelectedSlot());
            l1lII1IllIII.II1Il11l111II11IIl(this.llI11Il1II1ll1I1IIIII11(var2), this.llI11Il1II1ll1I1IIIII11(var3), true, false);
            GC.player.getInventory().setSelectedSlot(var3);
         }
      }
   }

   private int llI11Il1II1ll1I1IIIII11(int var1) {
      return var1 < 9 ? var1 + 36 : var1;
   }

   private boolean I1llllllIl11l1I1IIIIIII11l() {
      ItemStack var1 = GC.player.getMainHandStack();
      if (this.AttackEntityEvent(var1) > 10.0) {
         this.lIlll1IIllIlIlIl1l1ll1 = false;
         return true;
      }

      int var2 = ((ItemEnchantmentsComponent)var1.getOrDefault(DataComponentTypes.ENCHANTMENTS, ItemEnchantmentsComponent.DEFAULT))
         .getLevel(GC.world.getRegistryManager().getOrThrow(RegistryKeys.ENCHANTMENT).getOrThrow(Enchantments.MENDING));
      if (var2 < 1) {
         if (!this.lIlll1IIllIlIlIl1l1ll1) {
            this.lIlll1IIllIlIlIl1l1ll1 = true;
            I11IlIlI1II111IIIlIIlI1l.lI1Il1ll1l1l11III("На предмете нету починки, отмена.");
         }

         return true;
      } else {
         if (!this.lIlll1IIllIlIlIl1l1ll1) {
            this.lIlll1IIllIlIlIl1l1ll1 = true;
            I11IlIlI1II111IIIlIIlI1l.lI1Il1ll1l1l11III("Прочность ниже 10%: починка бутылками опыта не перенесена, фарм ждёт");
         }

         return false;
      }
   }
}
