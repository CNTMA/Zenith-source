package org.zenith;

import java.lang.ref.WeakReference;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import net.minecraft.block.AbstractCauldronBlock;
import net.minecraft.block.AbstractChestBlock;
import net.minecraft.block.AbstractFurnaceBlock;
import net.minecraft.block.AbstractSignBlock;
import net.minecraft.block.BarrelBlock;
import net.minecraft.block.BeaconBlock;
import net.minecraft.block.BedBlock;
import net.minecraft.block.BellBlock;
import net.minecraft.block.Block;
import net.minecraft.block.BlockState;
import net.minecraft.block.Blocks;
import net.minecraft.block.BrewingStandBlock;
import net.minecraft.block.ButtonBlock;
import net.minecraft.block.CakeBlock;
import net.minecraft.block.CandleCakeBlock;
import net.minecraft.block.CaveVines;
import net.minecraft.block.ChiseledBookshelfBlock;
import net.minecraft.block.ComparatorBlock;
import net.minecraft.block.ComposterBlock;
import net.minecraft.block.CopperGolemStatueBlock;
import net.minecraft.block.CrafterBlock;
import net.minecraft.block.DaylightDetectorBlock;
import net.minecraft.block.DecoratedPotBlock;
import net.minecraft.block.DispenserBlock;
import net.minecraft.block.DoorBlock;
import net.minecraft.block.DragonEggBlock;
import net.minecraft.block.FenceGateBlock;
import net.minecraft.block.FlowerPotBlock;
import net.minecraft.block.HopperBlock;
import net.minecraft.block.JukeboxBlock;
import net.minecraft.block.LecternBlock;
import net.minecraft.block.LeverBlock;
import net.minecraft.block.LightBlock;
import net.minecraft.block.NoteBlock;
import net.minecraft.block.OperatorBlock;
import net.minecraft.block.RedstoneWireBlock;
import net.minecraft.block.RepeaterBlock;
import net.minecraft.block.RespawnAnchorBlock;
import net.minecraft.block.ShelfBlock;
import net.minecraft.block.ShulkerBoxBlock;
import net.minecraft.block.SweetBerryBushBlock;
import net.minecraft.block.TntBlock;
import net.minecraft.block.TrapdoorBlock;
import net.minecraft.block.VaultBlock;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.network.ClientPlayerEntity;
import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.util.PlayerInput;
import net.minecraft.util.math.BlockPos;
import net.minecraft.world.World;
import net.minecraft.world.WorldProperties.SpawnPoint;
import net.minecraft.world.attribute.EnvironmentAttributes;
import net.minecraft.world.dimension.DimensionTypes;

public final class lIIIllIIIlIl1l1I1111lI1II11 {
   private static final List<Class<?>> II1l1l1I1ll1llI111Il1ll = List.of(
      BedBlock.class,
      AbstractChestBlock.class,
      ShulkerBoxBlock.class,
      BarrelBlock.class,
      AbstractFurnaceBlock.class,
      DispenserBlock.class,
      HopperBlock.class,
      BrewingStandBlock.class,
      BeaconBlock.class,
      CrafterBlock.class,
      FenceGateBlock.class,
      ButtonBlock.class,
      LeverBlock.class,
      RepeaterBlock.class,
      ComparatorBlock.class,
      NoteBlock.class,
      DaylightDetectorBlock.class,
      BellBlock.class,
      RedstoneWireBlock.class,
      DragonEggBlock.class,
      CopperGolemStatueBlock.class,
      LightBlock.class,
      OperatorBlock.class,
      CakeBlock.class,
      CandleCakeBlock.class,
      ComposterBlock.class,
      FlowerPotBlock.class,
      DecoratedPotBlock.class,
      ChiseledBookshelfBlock.class,
      ShelfBlock.class,
      AbstractSignBlock.class,
      VaultBlock.class,
      SweetBerryBushBlock.class,
      AbstractCauldronBlock.class,
      TntBlock.class
   );
   private static final Map<Block, Boolean> I1llII1lll111l = new ConcurrentHashMap<>();
   private static volatile WeakReference<World> lIllIIl111 = new WeakReference<>(null);
   private static final int __avt = __aetherealVaultGate();

   public static boolean IllI1l1l1(World var0) {
      return var0 != null && lIllIIl111.get() == var0;
   }

   private static boolean ItemFilter(PlayerEntity var0) {
      if (!var0.shouldCancelInteraction()) {
         return false;
      }

      if (var0 instanceof ClientPlayerEntity var1) {
         PlayerInput var2 = var1.lastPlayerInput;
         if (var2 == null || !var2.sneak()) {
            return false;
         }
      }

      return !var0.getMainHandStack().isEmpty() || !var0.getOffHandStack().isEmpty();
   }

   private lIIIllIIIlIl1l1I1111lI1II11() {
   }

   public static void l1I1IlllIlI(World var0) {
      lIllIIl111 = new WeakReference<>(var0);
   }

   private static boolean l1IIl11lI(Block var0) {
      for (Class var2 : II1l1l1I1ll1llI111Il1ll) {
         if (var2.isInstance(var0)) {
            return true;
         }
      }

      return var0 instanceof DoorBlock var3 ? var3.getBlockSetType().canOpenByHand() : var0 instanceof TrapdoorBlock && var0 != Blocks.IRON_TRAPDOOR;
   }

   private static boolean II1Il11l111II11IIl(World var0, BlockPos var1, BlockState var2) {
      Block var3 = var2.getBlock();
      if (I1llII1lll111l.computeIfAbsent(var3, lIIIllIIIlIl1l1I1111lI1II11::l1IIl11lI)) {
         return true;
      } else if (var3 instanceof RespawnAnchorBlock) {
         return (Integer)var2.get(RespawnAnchorBlock.CHARGES) > 0;
      } else if (var3 instanceof JukeboxBlock) {
         return (Boolean)var2.get(JukeboxBlock.HAS_RECORD);
      } else if (var3 instanceof LecternBlock) {
         return (Boolean)var2.get(LecternBlock.HAS_BOOK);
      } else {
         return var3 instanceof CaveVines ? CaveVines.hasBerries(var2) : var2.createScreenHandlerFactory(var0, var1) != null;
      }
   }

   public static boolean II1Il11l111II11IIl(World var0, PlayerEntity var1, BlockPos var2, BlockState var3) {
      if (__avt == 23070) {
         if (var3.isReplaceable()) {
            return false;
         } else {
            return ItemFilter(var1) ? true : !II1Il11l111II11IIl(var0, var2, var3);
         }
      } else {
         throw new IllegalStateException();
      }
   }

   public static boolean II1Il11l111II11IIl(World var0, BlockPos var1) {
      if (var0.getRegistryKey() == World.NETHER || var0.getDimensionEntry().matchesKey(DimensionTypes.THE_NETHER)) {
         return false;
      } else {
         return var0.getEnvironmentAttributes().getAttributeValue(EnvironmentAttributes.WATER_EVAPORATES_GAMEPLAY, var1) ? false : lIllIIl111.get() != var0;
      }
   }

   private static int __aetherealVaultGate() {
      return 23070;
   }

   public static boolean II1Il11l111II11IIl(World var0) {
      if (__avt == 23070) {
         return II1Il11l111II11IIl(var0, l1lll11l1l(var0));
      } else {
         throw new IllegalStateException();
      }
   }

   private static BlockPos l1lll11l1l(World var0) {
      ClientPlayerEntity var1 = MinecraftClient.getInstance().player;
      if (var1 != null && var1.getEntityWorld() == var0) {
         return var1.getBlockPos();
      }

      SpawnPoint var2 = var0.getSpawnPoint();
      return var2 != null ? var2.getPos() : BlockPos.ORIGIN;
   }
}
