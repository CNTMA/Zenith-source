package org.zenith.client.modules.impl.player;

import com.darkmagician6.eventapi.EventTarget;
import java.awt.Color;
import java.util.ArrayDeque;
import java.util.Comparator;
import java.util.Deque;
import java.util.HashSet;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Set;
import java.util.concurrent.ConcurrentLinkedQueue;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.function.BooleanSupplier;
import java.util.function.Predicate;
import java.util.stream.IntStream;
import java.util.stream.StreamSupport;
import net.minecraft.block.BlockState;
import net.minecraft.block.Blocks;
import net.minecraft.client.world.ClientWorld;
import net.minecraft.component.DataComponentTypes;
import net.minecraft.component.type.PotionContentsComponent;
import net.minecraft.entity.TntEntity;
import net.minecraft.entity.effect.StatusEffectInstance;
import net.minecraft.entity.effect.StatusEffects;
import net.minecraft.entity.player.PlayerAbilities;
import net.minecraft.item.ItemStack;
import net.minecraft.item.Items;
import net.minecraft.item.consume.UseAction;
import net.minecraft.network.packet.c2s.play.UpdatePlayerAbilitiesC2SPacket;
import net.minecraft.network.packet.c2s.play.UpdateSelectedSlotC2SPacket;
import net.minecraft.network.packet.s2c.play.BlockUpdateS2CPacket;
import net.minecraft.network.packet.s2c.play.ChunkDeltaUpdateS2CPacket;
import net.minecraft.registry.entry.RegistryEntry;
import net.minecraft.screen.slot.SlotActionType;
import net.minecraft.text.Text;
import net.minecraft.util.Hand;
import net.minecraft.util.PlayerInput;
import net.minecraft.util.hit.BlockHitResult;
import net.minecraft.util.hit.HitResult.Type;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.Box;
import net.minecraft.util.math.Direction;
import net.minecraft.util.math.MathHelper;
import net.minecraft.util.math.Vec3d;
import net.minecraft.util.math.BlockPos.Mutable;
import net.minecraft.world.RaycastContext;
import net.minecraft.world.World;
import net.minecraft.world.RaycastContext.FluidHandling;
import net.minecraft.world.RaycastContext.ShapeType;
import net.minecraft.world.biome.BiomeKeys;
import net.minecraft.world.border.WorldBorder;
import net.minecraft.world.chunk.ChunkSection;
import net.minecraft.world.chunk.WorldChunk;
import org.zenith.I11IlIlI1II111IIIlIIlI1l;
import org.zenith.I1I111ll;
import org.zenith.ModuleInfo;
import org.zenith.ModuleCategory;
import org.zenith.II1IlllIIl11l;
import org.zenith.Rotation;
import org.zenith.IIIII1111111I11l1l1I1l1I1lI1l;
import org.zenith.IlI11lIIlIl1Il1I1lI;
import org.zenith.NumberSetting;
import org.zenith.IllIlII1l1IIII11lllll1III1;
import org.zenith.Module;
import org.zenith.l1l1IIlI11l11I1l1l;
import org.zenith.BooleanSetting;
import org.zenith.PlayerTickEvent;
import org.zenith.Globals;
import org.zenith.PlayerInputEvent;
import org.zenith.PacketEvent;
import org.zenith.ModeSetting;
import org.zenith.Render3DEvent;
import org.zenith.lllllIIII1l1111IllI;
import project.weye.metadata.Allow2Generation;
import project.weye.metadata.Allow2Generation.GenerationLevel;

@ModuleInfo(name = "AncientFarm", category = ModuleCategory.PLAYER, description = "module.ancientfarm.description")
@Allow2Generation(level = GenerationLevel.FAST)
public final class AncientFarm extends Module {
   public static final AncientFarm Il1Ill11IIll1llII1I = new AncientFarm();
   private static final int IllIl1lIl1 = 20;
   private static final int l1IIlI11Ill1l1Illll11lll1ll = 8;
   private static final int IIll1lIl1Ill1I1lll11lIl1Illl1 = 4;
   private static final double l1llIlI1l1 = 26.0;
   private static final int ll1II11lI1ll = 45;
   private static final long I1IlIlIlI1IIll1IllI1llll1ll1 = 30L;
   private static final long I1III1lIlIll111lIIllIl = 25L;
   private static final int IIl1lll1I1llI1IlIIll1llIl1lIIl = 4;
   private static final int lII1I1Illllll1III1l1Il11IIlI = 80;
   private static final long I111I11lII1IlllIll11ll = 9000L;
   private static final double llI11I1IIll1l1 = 5.0;
   private static final int III11llIllIlI1l = 24;
   private static final int lI1l11I1l1I1I11 = 45;
   private final ModeSetting searchMode = new ModeSetting(
      "module.ancientFarm.searchMode", "module.ancientFarm.searchMode.desc", "module.ancientFarm.searchMode.top", "module.ancientFarm.searchMode.bottom"
   );
   private final NumberSetting tntPerRun = new NumberSetting(
      "module.ancientFarm.tntPerRun", 1.0F, 1.0F, 5.0F, 1.0F, "module.ancientFarm.tntPerRun.desc", "шт"
   );
   private final NumberSetting blastsPerArea = new NumberSetting(
      "module.ancientFarm.blastsPerArea", 6.0F, 1.0F, 20.0F, 1.0F, "module.ancientFarm.blastsPerArea.desc", "шт"
   );
   private final NumberSetting rangeWeight = new NumberSetting(
      "module.ancientFarm.rangeWeight", 35.0F, 0.0F, 100.0F, 5.0F, "module.ancientFarm.rangeWeight.desc", "%"
   );
   private final NumberSetting scanRadius = new NumberSetting(
      "module.ancientFarm.scanRadius", 24.0F, 12.0F, 48.0F, 4.0F, "module.ancientFarm.scanRadius.desc", "бл"
   );
   private final BooleanSetting autoEat = new BooleanSetting("module.ancientFarm.autoEat", "module.ancientFarm.autoEat.desc", true);
   private final BooleanSetting autoFireRes = new BooleanSetting("module.ancientFarm.autoFireRes", "module.ancientFarm.autoFireRes.desc", true);
   private final NumberSetting tolerance = new NumberSetting(
      "module.ancientFarm.tolerance", 12.0F, 3.0F, 40.0F, 1.0F, "module.ancientFarm.tolerance.desc", "°"
   );
   private final BooleanSetting render = new BooleanSetting("module.ancientFarm.render", "module.ancientFarm.render.desc", true);
   private final BooleanSetting debug = new BooleanSetting(
      "module.ancientFarm.debug", "module.ancientFarm.debug.desc", false, org.zenith.II1Il11l111II11IIl::II1Il11l111II11IIl
   );
   private static final Predicate<ItemStack> l1l1111IllII11l1II111lI = var0 -> II1IlllIIl11l.PacketEvent(var0) && Ill1I111I1l1(var0) > 0.05;
   private final ExecutorService I11l1Il11l11 = Executors.newSingleThreadExecutor(var0 -> {
      Thread var1 = new Thread(var0, "Zenith-AncientFarm");
      var1.setDaemon(true);
      return var1;
   });
   private final Set<BlockPos> llIl1IlIllIl111IIIIllllll = new LinkedHashSet<>();
   private final Set<BlockPos> lI11llIlll1ll11I1 = new HashSet<>();
   private final ConcurrentLinkedQueue<BlockPos> l11ll1II1IIIIl = new ConcurrentLinkedQueue<>();
   private final ConcurrentLinkedQueue<BlockPos> IlIIIIl11I11llI1llIlII = new ConcurrentLinkedQueue<>();
   private final Deque<AncientFarm.II1Il11l111II11IIl> I1l11I1ll1ll111l11l = new ArrayDeque<>();
   private final AncientFarm.l1I1IlllIlI IIII1lIl1lIlII11l1Il11IIIIlIlI = new AncientFarm.l1I1IlllIlI();
   private final AncientFarm.l1I1IlllIlI Il1l1l1I11III1 = new AncientFarm.l1I1IlllIlI();
   private final IlI11lIIlIl1Il1I1lI I1ll1I1III11IlI1I1I1 = new IlI11lIIlIl1Il1I1lI();
   private final IlI11lIIlIl1Il1I1lI I11lIIIlIII1Ill1II11l1IIl = new IlI11lIIlIl1Il1I1lI();
   private final IlI11lIIlIl1Il1I1lI I1lIlllIll1IlIII1lII11 = new IlI11lIIlIl1Il1I1lI();
   private final IlI11lIIlIl1Il1I1lI l1l1llI111II = new IlI11lIIlIl1Il1I1lI();
   private final IlI11lIIlIl1Il1I1lI IIIIIl1l11IlIllII111I1 = new IlI11lIIlIl1Il1I1lI();
   private AncientFarm.l1lll11l1l Ill1ll11l1l111IIlI = AncientFarm.l1lll11l1l.llIIlIll1Il1l1I1IIll11;
   private volatile Box IIIllIIl1Il1I1l111;
   private volatile Box l1IlIIIIl1;
   private volatile boolean I1Il1llllllI1IllIll1IIlllII;
   private int II1l1IIIlllI11;
   private int I11l1Il1ll11I1llIlII11IIIlI;
   private Vec3d IlIIllllllII1I1llIIlll1IlI1;
   private Vec3d lI1II11lIlI;
   private BlockPos l1l1l1llII1lIl1IIlI11lIlII;
   private BlockPos llllI1l11l1I1;
   private boolean IIIIII1l11Il1lIl1I1ll;
   private boolean IlIIIIl1lllIl11lIlI1lII;
   private boolean l1IIlIIl1lI1lIII1ll1IlIl111l1I;
   private boolean llIIlII1lllll1;
   private boolean I1III1IIIlII11l1Ill1Ill1IlI;
   private boolean IIIll1llIlII1;
   private boolean IIII1IIl111ll;
   private boolean lI1I1l11lIlI1lI1ll1II1I;
   private boolean l11IIII11lIIlIIll1l1I;
   private Vec3d IlI1l1I11llllIlIIl1IIII1ll1l;
   private int stuckTicks;
   private Vec3d I1lIIII111I1111;
   private int lllIll11I1l1l11I111Il;
   private static final int __avt = __aetherealVaultGate();

   private void IIIII11l1I1IlII1llIIIIl1IlI() {
      PlayerAbilities var1 = GC.player.getAbilities();
      if (var1.allowFlying) {
         if (GC.player.isOnGround()) {
            this.IIII1IIl111ll = true;
         } else {
            if (!var1.flying) {
               var1.flying = true;
               GC.player.networkHandler.sendPacket(new UpdatePlayerAbilitiesC2SPacket(var1));
            }
         }
      }
   }

   private void IIlIIlI1lI1l1I1I1II11I1II11I() {
      List var1 = this.CosmeticsLoader(34.0);
      if (var1.isEmpty()) {
         this.I1lIIII1III1lIlIl1l("заряд %range/%range отработал", this.I11l1Il1ll11I1llIlII11IIIlI, (int)this.blastsPerArea.IlIIl1IIl1IlI1IIl1Il1());
         this.I1II1I1III1lllI1I11111I1();
         this.IlIIllllllII1I1llIIlll1IlI1 = null;
         this.II1l1IIIlllI11 = 0;
         this.Il1l1l1I11III1.IIlIl1llIl1();
         this.Ill1ll11l1l111IIlI = AncientFarm.l1lll11l1l.lIIlll111l11111IlIl1l1lI1;
      } else {
         Vec3d var2 = Vec3d.ZERO;

         for (TntEntity var4 : var1) {
            var2 = var2.add(GC.player.getEntityPos().subtract(var4.getEntityPos()));
         }

         if (var2.lengthSquared() < 1.0E-4) {
            var2 = new Vec3d(1.0, 0.0, 0.0);
         }

         Vec3d var5 = var2.normalize();
         this.UserSearchApi(GC.player.getEntityPos().add(var5.x * 26.0, 6.0, var5.z * 26.0));
      }
   }

   private void I1II1Il1I1ll11Il1I1llI11(double var1) {
      Vec3d var3 = GC.player.getEyePos();
      BlockPos var4 = BlockPos.streamOutwards(GC.player.getBlockPos(), (int)var1, (int)var1, (int)var1)
         .filter(var0 -> GC.world.getBlockState(var0).isReplaceable())
         .filter(var1x -> this.CosmeticsConfig(var1x.down()))
         .filter(var0 -> !GC.player.getBoundingBox().stretch(GC.player.getVelocity()).expand(0.1).intersects(new Box(var0)))
         .filter(var4x -> this.II1Il11l111II11IIl(var4x, var3, var1))
         .<BlockPos>map(BlockPos::toImmutable)
         .min(Comparator.comparingDouble(var1x -> var3.squaredDistanceTo(Vec3d.ofCenter(var1x))))
         .orElse(null);
      if (var4 == null) {
         Vec3d var19 = GC.player.getEntityPos();
         BlockPos var20 = null;
         double var7 = Double.MAX_VALUE;

         for (BlockPos var10 : BlockPos.iterateOutwards(GC.player.getBlockPos(), 16, 12, 16)) {
            if (this.CosmeticsConfig(var10)) {
               double var11 = var10.getX() + 0.5 - var19.x;
               double var13 = var10.getY() + 0.5 - var19.y;
               double var15 = var10.getZ() + 0.5 - var19.z;
               double var17 = var11 * var11 + var13 * var13 + var15 * var15;
               if (var17 < var7) {
                  var7 = var17;
                  var20 = var10.toImmutable();
               }
            }
         }

         if (var20 != null && this.stuckTicks < 24) {
            this.UserSearchApi(Vec3d.ofCenter(var20.up(2)));
         } else {
            this.IIIllIIl1Il1I1l111 = null;
            this.II1l1IIIlllI11 = 0;
            this.Ill1ll11l1l111IIlI = AncientFarm.l1lll11l1l.llIIlIll1Il1l1I1IIll11;
         }
      } else {
         this.l1l1l1llII1lIl1IIlI11lIlII = var4;
         BlockPos var5 = var4.down();
         Vec3d var6 = new Vec3d(var5.getX() + 0.5, var5.getY() + 1, var5.getZ() + 0.5);
         this.I1II1I1III1lllI1I11111I1();
         this.IlIIllllllII1I1llIIlll1IlI1 = null;
         this.lI1II11lIlI = var6;
         if (this.Animation(var0 -> var0.isOf(Items.TNT))) {
            if (this.lIIll1llIll11I11Il(var6) && this.I1lIlllIll1IlIII1lII11.I1lllIIlIlll(250L)) {
               IllIlII1l1IIII11lllll1III1.II1Il11l111II11IIl(new BlockHitResult(var6, Direction.UP, var5, false), Hand.MAIN_HAND);
               GC.player.swingHand(Hand.MAIN_HAND);
               this.II1l1IIIlllI11++;
               this.I11l1Il1ll11I1llIlII11IIIlI++;
            }
         }
      }
   }

   private AncientFarm.lIIl11l111lIIl1ll lIIIlIlII1IIIlIIlIIlllll() {
      for (AncientFarm.lIIl11l111lIIl1ll var4 : AncientFarm.lIIl11l111lIIl1ll.values()) {
         if (!var4.I1lll1Il1I1IlIlIIll()) {
            return var4;
         }
      }

      return null;
   }

   private void l1I1IlllIlI(BlockPos var1, double var2) {
      this.l1l1l1llII1lIl1IIlI11lIlII = var1;
      Vec3d var4 = GC.player.getEyePos();
      Vec3d var5 = Vec3d.ofCenter(var1);
      Direction var6 = null;
      Vec3d var7 = null;
      double var8 = Double.MAX_VALUE;

      for (Direction var13 : Direction.values()) {
         Vec3d var14 = var5.add(var13.getOffsetX() * 0.45, var13.getOffsetY() * 0.45, var13.getOffsetZ() * 0.45);
         if (!(var4.distanceTo(var14) > var2)) {
            BlockHitResult var15 = GC.world.raycast(new RaycastContext(var4, var14, ShapeType.COLLIDER, FluidHandling.NONE, GC.player));
            if (var15.getType() == Type.BLOCK && var15.getBlockPos().equals(var1)) {
               double var16 = var4.squaredDistanceTo(var14);
               if (var16 < var8) {
                  var8 = var16;
                  var7 = var14;
                  var6 = var13;
               }
            }
         }
      }

      if (var7 == null) {
         this.UserSearchApi(this.CosmeticsAssets(var1));
      } else {
         this.I1II1I1III1lllI1I11111I1();
         this.IlIIllllllII1I1llIIlll1IlI1 = null;
         this.lI1II11lIlI = var7;
         if (this.Animation(var0 -> var0.isOf(Items.FLINT_AND_STEEL))) {
            if (this.lIIll1llIll11I11Il(var7) && this.I1lIlllIll1IlIII1lII11.I1lllIIlIlll(250L)) {
               IllIlII1l1IIII11lllll1III1.II1Il11l111II11IIl(new BlockHitResult(var7, var6, var1, false), Hand.MAIN_HAND);
               GC.player.swingHand(Hand.MAIN_HAND);
            }
         }
      }
   }

   @EventTarget
   public void l1lll11l1l(IIIII1111111I11l1l1I1l1I1lI1l var1) {
      if (GC.player != null && GC.world != null) {
         Vec3d var2 = this.IlIIllllllII1I1llIIlll1IlI1 != null ? this.IlIIllllllII1I1llIIlll1IlI1 : this.lI1II11lIlI;
         if (var2 != null) {
            Rotation var3 = I1I111ll.IIIl1llll1lIIlI1lIlII1l1lI1III(var2.subtract(GC.player.getEyePos()));
            float var4 = this.ll11lI1II111I1l();
            Rotation var5 = new Rotation(
               var3.I1lIlI1lI11I1lIIII() + var4 / 2.0F, MathHelper.clamp(var3.lIl11l1I1lllI1I1l() + var4 / 4.0F, -90.0F, 90.0F)
            );
            GA.II1Il11l111II11IIl(
               new lllllIIII1l1111IllI(var5, () -> GB.II1Il11l111II11IIl(GB.lIll1I111lIll1ll1II1I1II(), var5), GB.lIll1I111lIll1ll1II1I1II()), 7, this
            );
         }
      }
   }

   private void I111IIll11l(int var1, int var2) {
      GC.interactionManager.clickSlot(GC.player.playerScreenHandler.syncId, var1, var2, SlotActionType.SWAP, GC.player);
      this.selectSlot(var2);
   }

   private boolean ll1I1II1Il(int var1, boolean var2) {
      return false;
   }

   private void lI1lI1lllII1I1lI1l111lIII11() {
      if (this.I1ll1I1III11IlI1I1I1.I1lllIIlIlll(500L)) {
         int var1 = (int)this.scanRadius.IlIIl1IIl1IlI1IIl1Il1();
         BlockPos var2 = this.IIIllIIl1Il1I1l111 != null && this.Ill1ll11l1l111IIlI != AncientFarm.l1lll11l1l.llIIlIll1Il1l1I1IIll11
            ? BlockPos.ofFloored(this.IIIllIIl1Il1I1l111.getCenter())
            : GC.player.getBlockPos();
         Mutable var3 = new Mutable();
         int var4 = Math.max(var2.getY() - var1, GC.world.getBottomY());
         int var5 = Math.min(var2.getY() + var1, GC.world.getTopYInclusive());

         for (int var6 = -var1; var6 <= var1; var6++) {
            for (int var7 = -var1; var7 <= var1; var7++) {
               int var8 = var2.getX() + var6;
               int var9 = var2.getZ() + var7;
               if (GC.world.isChunkLoaded(var8 >> 4, var9 >> 4)) {
                  WorldChunk var10 = GC.world.getChunk(var8 >> 4, var9 >> 4);
                  int var11 = Integer.MIN_VALUE;

                  for (int var12 = var4; var12 <= var5; var12++) {
                     if (var12 > var11) {
                        var11 = (var12 & -16) + 15;
                        int var13 = var10.getSectionIndex(var12);
                        ChunkSection var14 = var13 >= 0 && var13 < var10.getSectionArray().length ? var10.getSection(var13) : null;
                        if (var14 != null && (var14.isEmpty() || !var14.hasAny(var0 -> var0.isOf(Blocks.ANCIENT_DEBRIS)))) {
                           var12 = var11;
                           continue;
                        }
                     }

                     var3.set(var8, var12, var9);
                     if (GC.world.getBlockState(var3).isOf(Blocks.ANCIENT_DEBRIS)) {
                        BlockPos var15 = var3.toImmutable();
                        if (!this.lI11llIlll1ll11I1.contains(var15) && this.IIIl1lIl1I1111llIlI1IIlIlI(var15) && this.llIl1IlIllIl111IIIIllllll.add(var15)) {
                           this.IIIIII1l11Il1lIl1I1ll = true;
                           this.IIII1lIl1lIlII11l1Il11IIIIlIlI.IIlIl1llIl1();
                        }
                     }
                  }
               }
            }
         }
      }
   }

   private boolean lI1lI1IlI1llI11l1IIIlllIlI() {
      return GC.player.getHungerManager().getFoodLevel() <= 17;
   }

   private void l111IIll1IlIll1IlIl() {
      this.llIl1IlIllIl111IIIIllllll
         .removeIf(
            var0 -> GC.world.getBlockState(var0).isAir()
               || var0.getSquaredDistance(GC.player.getEntityPos()) >= 6400.0
               || !GC.world.isChunkLoaded(var0.getX() >> 4, var0.getZ() >> 4)
         );
   }

   private void I1l11l1llI() {
      if (!this.llIl1IlIllIl111IIIIllllll.isEmpty()) {
         I11IlIlI1II111IIIlIIlI1l.lI1Il1ll1l1l11III("AncientFarm: вскапываем обломки, найденные по пути");
         this.Il1l1l1I11III1.IIlIl1llIl1();
         this.Ill1ll11l1l111IIlI = AncientFarm.l1lll11l1l.lIIlll111l11111IlIl1l1lI1;
      } else if (this.IIIllIIl1Il1I1l111 == null) {
         this.I11lII1IIl1lIl111IIIIII();
         if (!this.I1Il1llllllI1IllIll1IIlllII && GC.player.age > 20) {
            this.I1Il1llllllI1IllIll1IIlllII = true;
            ClientWorld var7 = GC.world;
            this.I11l1Il11l11.execute(() -> {
               Box var2x = null;

               try {
                  var2x = this.II1Il11l111II11IIl(var7);
               } catch (Throwable var7x) {
               } finally {
                  if (GC.world == var7) {
                     this.IIIllIIl1Il1I1l111 = var2x;
                  }

                  this.I1Il1llllllI1IllIll1IIlllII = false;
               }
            });
         }
      } else {
         BlockPos var1 = BlockPos.ofFloored(this.IIIllIIl1Il1I1l111.getCenter());
         BlockPos var2 = this.Ill1lI1III11I111IlIIl(var1);
         Vec3d var3 = Vec3d.ofCenter(var2 != null ? var2 : var1);
         double var4 = Math.sqrt(GC.player.getEntityPos().squaredDistanceTo(var3));
         boolean var6 = var4 <= 25.0;
         if (!(var4 <= 5.0) && (!var6 || this.stuckTicks < 24)) {
            if (GC.player.age % 40 == 0) {
               this.I1lIIII1III1lIlIl1l(
                  "к территории %.1f бл | полёт %s | земля %s | ввод F%s B%s L%s R%s | v=%.2f",
                  var4,
                  GC.player.getAbilities().flying ? "да" : "НЕТ",
                  GC.player.isOnGround() ? "да" : "нет",
                  this.l1IIlIIl1lI1lIII1ll1IlIl111l1I ? "+" : "-",
                  this.llIIlII1lllll1 ? "+" : "-",
                  this.I1III1IIIlII11l1Ill1Ill1IlI ? "+" : "-",
                  this.IIIll1llIlII1 ? "+" : "-",
                  GC.player.getVelocity().horizontalLength()
               );
            }

            this.UserSearchApi(var3);
         } else {
            this.stuckTicks = 0;
            this.IlI1l1I11llllIlIIl1IIII1ll1l = null;
            this.II1l1IIIlllI11 = 0;
            this.I1lIIII1III1lIlIl1l("прилетели к территории, дистанция %.1f", var4);
            this.Ill1ll11l1l111IIlI = AncientFarm.l1lll11l1l.I1IIII1IlI111I1l1I11IIlI;
         }
      }
   }

   public void Ill1I111I1l1(BlockPos var1, double var2) {
   }

   private boolean I11111ll111I1Il11I1lII1IIl() {
      if (this.I1l11I1ll1ll111l11l.isEmpty()) {
         if (this.autoEat.isEnabled() && this.lI1lI1IlI1llI11l1IIIlllIlI() && GC.player.canConsume(false)) {
            this.II1Il11l111II11IIl(AncientFarm.IllI1l1l1.Il1ll11IlIII, AncientFarm::Illl1IlIlI1Il11ll11);
         }

         if (this.I1l11I1ll1ll111l11l.isEmpty() && this.autoFireRes.isEnabled() && this.l1I11l1lllI11l1lIll11Il()) {
            this.II1Il11l111II11IIl(AncientFarm.IllI1l1l1.l1lIIll1111l1lllI1l11l, AncientFarm::PostRenderTickEvent);
         }
      }

      if (this.I1l11I1ll1ll111l11l.isEmpty()) {
         return false;
      }

      if (GC.player.age <= 40) {
         return true;
      }

      this.II1Il11l111II11IIl(this.I1l11I1ll1ll111l11l.peek());
      return true;
   }

   private boolean II1Il11l111II11IIl(AncientFarm.IllI1l1l1 var1) {
      return switch (var1) {
         case Il1ll11IlIII -> this.lI1lI1IlI1llI11l1IIIlllIlI();
         case l1lIIll1111l1lllI1l11l -> this.l1I11l1lllI11l1lIll11Il();
      };
   }

   private void I1lIIII1III1lIlIl1l(String var1, Object... var2) {
      if (org.zenith.II1Il11l111II11IIl.II1Il11l111II11IIl() && this.debug.isEnabled()) {
         I11IlIlI1II111IIIlIIlI1l.lI1Il1ll1l1l11III("AncientFarm: " + String.format(var1, var2));
      }
   }

   private boolean l1I11l1lllI11l1lIll11Il() {
      return !GC.player.hasStatusEffect(StatusEffects.FIRE_RESISTANCE) || GC.player.getStatusEffect(StatusEffects.FIRE_RESISTANCE).getDuration() <= 100;
   }

   private void II1Il11l111II11IIl(AncientFarm.II1Il11l111II11IIl var1) {
      var1.ticks++;
      if (var1.ticks == 1) {
         if (var1.II1lI1l11lIIllI11l1Ill1I()) {
            this.I111IIll11l(var1.I1llIlI1lII11II11IlIl, var1.lI1I1l111Ill1I1);
         } else {
            this.selectSlot(var1.I1llIlI1lII11II11IlIl);
         }
      } else {
         if (!var1.II1Il1IIIllIlI1I) {
            if (GC.player.isUsingItem()) {
               var1.II1Il1IIIllIlI1I = true;
            } else {
               if (!this.II1Il11l111II11IIl(var1.lll1ll11III1Ill11)) {
                  this.l1I1IlllIlI(var1);
                  return;
               }

               if (var1.ticks % 4 == 0) {
                  IllIlII1l1IIII11lllll1III1.useItem(Hand.MAIN_HAND);
               }
            }
         } else if (!GC.player.isUsingItem()) {
            this.l1I1IlllIlI(var1);
            return;
         }

         if (var1.ticks >= 80) {
            if (this.l1l1llI111II.I1lllIIlIlll(15000L)) {
               I11IlIlI1II111IIIlIIlI1l.lI1Il1ll1l1l11III("AncientFarm: применить предмет не удалось, пропускаем");
            }

            this.l1I1IlllIlI(var1);
         }
      }
   }

   private boolean lIIll1llIll11I11Il(Vec3d var1) {
      Rotation var2 = I1I111ll.IIIl1llll1lIIlI1lIlII1l1lI1III(var1.subtract(GC.player.getEyePos()));
      return GA.I1IIIII1IIlIIllIlI1I1l1l1lIII().II1Il11l111II11IIl(var2, this.tolerance.IlIIl1IIl1IlI1IIl1Il1());
   }

   private float ll11lI1II111I1l() {
      float var1 = GC.player.age + GC.getRenderTickCounter().getTickProgress(false);
      return (float)((Math.sin(var1 * 0.31F) * 0.5 + Math.sin(var1 * 0.73F + 1.1F) * 0.3 + Math.sin(var1 * 1.7F + 2.6F) * 0.2) * 8.0);
   }

   @EventTarget
   public void onRender3D(Render3DEvent var1) {
      if (this.render.isEnabled() && GC.player != null && GC.world != null) {
         for (BlockPos var3 : List.copyOf(this.llIl1IlIllIl111IIIIllllll)) {
            l1l1IIlI11l11I1l1l.II1Il11l111II11IIl(new Box(var3), new Color(0, 190, 255).getRGB(), 1.0F);
         }

         if (this.l1l1l1llII1lIl1IIlI11lIlII != null) {
            l1l1IIlI11l11I1l1l.II1Il11l111II11IIl(new Box(this.l1l1l1llII1lIl1IIlI11lIlII), new Color(230, 90, 70).getRGB(), 1.5F);
         }
      }
   }

   private void selectSlot(int var1) {
      if (var1 >= 0 && var1 <= 8 && GC.player.getInventory().getSelectedSlot() != var1) {
         GC.player.getInventory().setSelectedSlot(var1);
         GC.player.networkHandler.sendPacket(new UpdateSelectedSlotC2SPacket(var1));
      }
   }

   private void UserSearchApi(Vec3d var1) {
      this.IlIIllllllII1I1llIIlll1IlI1 = var1;
      Vec3d var2 = this.I1lIIII111I1111 != null ? this.I1lIIII111I1111 : var1;
      this.IlIIIIl1lllIl11lIlI1lII = true;
      double var3 = var2.x - GC.player.getX();
      double var5 = var2.z - GC.player.getZ();
      double var7 = Math.sqrt(var3 * var3 + var5 * var5);
      if (var7 > 0.75) {
         float var9 = (float)Math.toDegrees(Math.atan2(var5, var3)) - 90.0F;
         float var10 = MathHelper.wrapDegrees(var9 - GC.player.getYaw());
         this.l1IIlIIl1lI1lIII1ll1IlIl111l1I = var10 > -67.5F && var10 < 67.5F;
         this.llIIlII1lllll1 = var10 > 112.5F || var10 < -112.5F;
         this.I1III1IIIlII11l1Ill1Ill1IlI = var10 < -22.5F && var10 > -157.5F;
         this.IIIll1llIlII1 = var10 > 22.5F && var10 < 157.5F;
         this.l11IIII11lIIlIIll1l1I = var7 > 6.0 && var10 > -30.0F && var10 < 30.0F;
      } else {
         this.l1IIlIIl1lI1lIII1ll1IlIl111l1I = this.llIIlII1lllll1 = this.I1III1IIIlII11l1Ill1Ill1IlI = this.IIIll1llIlII1 = this.l11IIII11lIIlIIll1l1I = false;
      }

      double var11 = var2.y - GC.player.getY();
      this.IIII1IIl111ll = var11 > 0.4;
      this.lI1I1l11lIlI1lI1ll1II1I = var11 < -0.4;
      this.IIIII11l1I1IlII1llIIIIl1IlI();
   }

   private Vec3d CosmeticsAssets(BlockPos var1) {
      Vec3d var2 = Vec3d.ofCenter(var1);
      Vec3d var3 = GC.player.getEntityPos().subtract(var2);
      if (var3.lengthSquared() < 1.0E-4) {
         var3 = new Vec3d(0.0, 1.0, 0.0);
      }

      return var2.add(var3.normalize().multiply(3.0)).add(0.0, 0.5, 0.0);
   }

   private BlockPos Ill1lI1III11I111IlIIl(BlockPos var1) {
      Mutable var2 = new Mutable();

      for (BlockPos var4 : BlockPos.iterateOutwards(var1, 14, 14, 14)) {
         if (!this.CosmeticsConfig(var4)) {
            var2.set(var4.getX(), var4.getY() + 1, var4.getZ());
            if (!this.CosmeticsConfig(var2) && GC.world.getBlockState(var4).getFluidState().isEmpty()) {
               return var4.toImmutable();
            }
         }
      }

      return null;
   }

   private void llllII1l1I11IlII1I1l11() {
      this.Il1l1l1I11III1.tick();
      if (!this.Il1l1l1I11III1.l1IIl11lI(30L, 25L)) {
         this.I11lII1IIl1lIl111IIIIII();
      } else {
         BlockPos var1 = this.llIl1IlIllIl111IIIIllllll
            .stream()
            .min(Comparator.comparingDouble(var0 -> GC.player.getEyePos().squaredDistanceTo(Vec3d.ofCenter(var0))))
            .orElse(null);
         if (var1 == null) {
            this.I1II1I1III1lllI1I11111I1();
            this.IlIIllllllII1I1llIIlll1IlI1 = null;
            this.llllI1l11l1I1 = null;
            if (this.IIIllIIl1Il1I1l111 != null && this.I11l1Il1ll11I1llIlII11IIIlI < this.blastsPerArea.IlIIl1IIl1IlI1IIl1Il1()) {
               this.II1l1IIIlllI11 = 0;
               this.Ill1ll11l1l111IIlI = AncientFarm.l1lll11l1l.I1IIII1IlI111I1l1I11IIlI;
            } else {
               this.I1lIIII1III1lIlIl1l("территория выработана за %range зарядов, ищем новую", this.I11l1Il1ll11I1llIlII11IIIlI);
               this.I11l1Il1ll11I1llIlII11IIIlI = 0;
               this.IIIllIIl1Il1I1l111 = null;
               this.Ill1ll11l1l111IIlI = AncientFarm.l1lll11l1l.llIIlIll1Il1l1I1IIll11;
            }
         } else {
            if (!var1.equals(this.llllI1l11l1I1)) {
               this.llllI1l11l1I1 = var1;
               this.I11lIIIlIII1Ill1II11l1IIl.reset();
            } else if (this.I11lIIIlIII1Ill1II11l1IIl.IIIIlIllI1111I1lIl(9000L)) {
               this.lI11llIlll1ll11I1.add(var1);
               this.llIl1IlIllIl111IIIIllllll.remove(var1);
               this.llllI1l11l1I1 = null;
               return;
            }

            this.l1l1l1llII1lIl1IIlI11lIlII = var1;
            double var2 = GC.player.getBlockInteractionRange();
            BlockHitResult var4 = this.IllI1l1l1(var1, var2);
            if (var4 == null) {
               this.UserSearchApi(this.CosmeticsAssets(var1));
            } else {
               this.I1II1I1III1lllI1I11111I1();
               this.IlIIllllllII1I1llIIlll1IlI1 = null;
               this.lI1II11lIlI = var4.getPos();
               if (this.Animation(l1l1111IllII11l1II111lI)) {
                  if (this.lIIll1llIll11I11Il(this.lI1II11lIlI)) {
                     GC.interactionManager.updateBlockBreakingProgress(var1, var4.getSide());
                     GC.player.swingHand(Hand.MAIN_HAND);
                  }
               }
            }
         }
      }
   }

   @EventTarget
   public void onPlayerInput(PlayerInputEvent var1) {
      if (GC.player != null && this.IlIIIIl1lllIl11lIlI1lII) {
         var1.II1Il11l111II11IIl(
            new PlayerInput(
               this.l1IIlIIl1lI1lIII1ll1IlIl111l1I,
               this.llIIlII1lllll1,
               this.I1III1IIIlII11l1Ill1Ill1IlI,
               this.IIIll1llIlII1,
               this.IIII1IIl111ll,
               this.lI1I1l11lIlI1lI1ll1II1I,
               this.l11IIII11lIIlIIll1l1I
            )
         );
      }
   }

   @Override
   public void onEnable() {
      if (__avt == 23070) {
         super.onEnable();
         if (this.isEnabledRaw()) {
            if (GC.player != null && GC.world != null) {
               this.reset();
            } else {
               this.setToggled(false);
            }
         }
      } else {
         throw new IllegalStateException();
      }
   }

   private boolean CosmeticsConfig(BlockPos var1) {
      return GC.world.getBlockState(var1).isSolidBlock(GC.world, var1);
   }

   private void II1Il11l111II11IIl(AncientFarm.IllI1l1l1 var1, Predicate<ItemStack> var2) {
      int var3 = -1;

      for (int var4 = 0; var4 < 36; var4++) {
         if (var2.test(GC.player.getInventory().getStack(var4))) {
            var3 = var4;
            break;
         }
      }

      if (var3 != -1) {
         this.I1l11I1ll1ll111l11l.add(new AncientFarm.II1Il11l111II11IIl(var1, var3, GC.player.getInventory().getSelectedSlot()));
      }
   }

   @EventTarget
   public void onPacket(PacketEvent var1) {
      if (var1.Ill1ll1I11l1lllIIl()) {
         if (var1.lII11l1II11lllI111I1l1I1l1() instanceof ChunkDeltaUpdateS2CPacket var4) {
            var4.visitUpdates((var1x, var2x) -> {
               if (var2x.isOf(Blocks.ANCIENT_DEBRIS)) {
                  this.l11ll1II1IIIIl.add(var1x.toImmutable());
               } else {
                  this.IlIIIIl11I11llI1llIlII.add(var1x.toImmutable());
               }
            });
         } else {
            if (var1.lII11l1II11lllI111I1l1I1l1() instanceof BlockUpdateS2CPacket var2) {
               if (var2.getState().isOf(Blocks.ANCIENT_DEBRIS)) {
                  this.l11ll1II1IIIIl.add(var2.getPos().toImmutable());
               } else {
                  this.IlIIIIl11I11llI1llIlII.add(var2.getPos().toImmutable());
               }
            }
         }
      }
   }

   private static boolean PostRenderTickEvent(ItemStack var0) {
      return StreamSupport.<StatusEffectInstance>stream(
            ((PotionContentsComponent)var0.getOrDefault(DataComponentTypes.POTION_CONTENTS, PotionContentsComponent.DEFAULT)).getEffects().spliterator(), false
         )
         .anyMatch(var0x -> var0x.getEffectType() == StatusEffects.FIRE_RESISTANCE);
   }

   private AncientFarm() {
   }

   private static boolean Illl1IlIlI1Il11ll11(ItemStack var0) {
      return var0.contains(DataComponentTypes.FOOD) && var0.getUseAction() == UseAction.EAT;
   }

   private void I11lII1IIl1lIl111IIIIII() {
      this.IlIIllllllII1I1llIIlll1IlI1 = null;
      this.I1II1I1III1lllI1I11111I1();
      this.IIIII11l1I1IlII1llIIIIl1IlI();
   }

   private boolean Animation(Predicate<ItemStack> var1) {
      if (var1.test(GC.player.getMainHandStack())) {
         return true;
      }

      int var2 = -1;

      for (int var3 = 0; var3 < 36; var3++) {
         if (var1.test(GC.player.getInventory().getStack(var3))) {
            var2 = var3;
            break;
         }
      }

      if (var2 < 0) {
         return false;
      }

      if (var2 < 9) {
         this.selectSlot(var2);
         return var1.test(GC.player.getMainHandStack());
      }

      if (this.I1lIlllIll1IlIII1lII11.I1lllIIlIlll(250L)) {
         GC.interactionManager
            .clickSlot(GC.player.playerScreenHandler.syncId, var2, GC.player.getInventory().getSelectedSlot(), SlotActionType.SWAP, GC.player);
      }

      return false;
   }

   private BlockHitResult IllI1l1l1(BlockPos var1, double var2) {
      Vec3d var4 = GC.player.getEyePos();
      Vec3d var5 = Vec3d.ofCenter(var1);
      BlockHitResult var6 = null;
      double var7 = Double.MAX_VALUE;

      for (Direction var12 : Direction.values()) {
         Vec3d var13 = var5.add(var12.getOffsetX() * 0.48, var12.getOffsetY() * 0.48, var12.getOffsetZ() * 0.48);
         if (!(var4.distanceTo(var13) > var2)) {
            BlockHitResult var14 = GC.world.raycast(new RaycastContext(var4, var13, ShapeType.COLLIDER, FluidHandling.NONE, GC.player));
            if (var14.getType() == Type.BLOCK && var14.getBlockPos().equals(var1)) {
               double var15 = var4.squaredDistanceTo(var13);
               if (var15 < var7) {
                  var7 = var15;
                  var6 = new BlockHitResult(var13, var12, var1, false);
               }
            }
         }
      }

      return var6;
   }

   private boolean IIIl1lIl1I1111llIlI1IIlIlI(BlockPos var1) {
      for (Direction var5 : Direction.values()) {
         BlockPos var6 = var1.offset(var5);
         BlockState var7 = GC.world.getBlockState(var6);
         if (var7.isAir() || !var7.getFluidState().isEmpty() || !this.CosmeticsConfig(var6)) {
            return true;
         }
      }

      return false;
   }

   private void I1II1I1III1lllI1I11111I1() {
      this.l1IIlIIl1lI1lIII1ll1IlIl111l1I = this.llIIlII1lllll1 = this.I1III1IIIlII11l1Ill1Ill1IlI = this.IIIll1llIlII1 = this.IIII1IIl111ll = this.lI1I1l11lIlI1lI1ll1II1I = this.l11IIII11lIIlIIll1l1I = false;
   }

   private void llll1111IlIlII11l1lII11ll() {
      double var1 = GC.player.getBlockInteractionRange();
      List var3 = this.CosmeticsLoader(10.0);
      boolean var4 = var3.stream().anyMatch(var0 -> var0.getFuse() <= 45);
      BlockPos var5 = BlockPos.streamOutwards(GC.player.getBlockPos(), (int)var1, (int)var1, (int)var1)
         .filter(var0 -> GC.world.getBlockState(var0).isOf(Blocks.TNT))
         .<BlockPos>map(BlockPos::toImmutable)
         .findFirst()
         .orElse(null);
      if (var5 != null || !(this.II1l1IIIlllI11 >= this.tntPerRun.IlIIl1IIl1IlI1IIl1Il1()) && !var4) {
         if (var4 && var5 != null) {
            this.Ill1ll11l1l111IIlI = AncientFarm.l1lll11l1l.ll1I1111I;
         } else if (var5 != null && this.II1l1IIIlllI11 >= this.tntPerRun.IlIIl1IIl1IlI1IIl1Il1()) {
            this.l1I1IlllIlI(var5, var1);
         } else {
            this.I1II1Il1I1ll11Il1I1llI11(var1);
         }
      } else if (var3.isEmpty()) {
         this.II1l1IIIlllI11 = 0;
         this.IIIllIIl1Il1I1l111 = null;
         this.Ill1ll11l1l111IIlI = AncientFarm.l1lll11l1l.llIIlIll1Il1l1I1IIll11;
      } else {
         this.Ill1ll11l1l111IIlI = AncientFarm.l1lll11l1l.ll1I1111I;
      }
   }

   private List<TntEntity> CosmeticsLoader(double var1) {
      return GC.world.getEntitiesByClass(TntEntity.class, GC.player.getBoundingBox().expand(var1), var0 -> true);
   }

   private void reset() {
      this.IlIIIIl1lllIl11lIlI1lII = false;
      this.I1II1I1III1lllI1I11111I1();
      this.Ill1ll11l1l111IIlI = AncientFarm.l1lll11l1l.llIIlIll1Il1l1I1IIll11;
      this.IIIllIIl1Il1I1l111 = null;
      this.l1IlIIIIl1 = null;
      this.II1l1IIIlllI11 = 0;
      this.I11l1Il1ll11I1llIlII11IIIlI = 0;
      this.IlIIllllllII1I1llIIlll1IlI1 = null;
      this.lI1II11lIlI = null;
      this.l1l1l1llII1lIl1IIlI11lIlII = null;
      this.llllI1l11l1I1 = null;
      this.llIl1IlIllIl111IIIIllllll.clear();
      this.lI11llIlll1ll11I1.clear();
      this.l11ll1II1IIIIl.clear();
      this.IlIIIIl11I11llI1llIlII.clear();
      this.I1l11I1ll1ll111l11l.clear();
      this.IIIIII1l11Il1lIl1I1ll = false;
      this.IIII1lIl1lIlII11l1Il11IIIIlIlI.IIlIl1llIl1();
      this.IlI1l1I11llllIlIIl1IIII1ll1l = null;
      this.stuckTicks = 0;
      this.I1lIIII111I1111 = null;
      this.lllIll11I1l1l11I111Il = 0;
      this.Il1l1l1I11III1.IIlIl1llIl1();
      this.I11lIIIlIII1Ill1II11l1IIl.reset();
   }

   private static double Ill1I111I1l1(ItemStack var0) {
      return var0.isDamageable() && var0.getMaxDamage() > 0 ? 1.0 - (double)var0.getDamage() / var0.getMaxDamage() : 1.0;
   }

   private void lllllllIllIlII() {
      if (this.lllIll11I1l1l11I111Il > 0) {
         this.lllIll11I1l1l11I111Il--;
         if (this.lllIll11I1l1l11I111Il == 0) {
            this.I1lIIII111I1111 = null;
            this.stuckTicks = 0;
            this.IlI1l1I11llllIlIIl1IIII1ll1l = null;
         }
      } else if (this.IlIIllllllII1I1llIIlll1IlI1 == null) {
         this.stuckTicks = 0;
         this.IlI1l1I11llllIlIIl1IIII1ll1l = null;
      } else if (this.IlI1l1I11llllIlIIl1IIII1ll1l != null && !(GC.player.getEntityPos().squaredDistanceTo(this.IlI1l1I11llllIlIIl1IIII1ll1l) > 1.0)) {
         this.stuckTicks++;
         if (this.stuckTicks >= 24) {
            this.I1lIIII111I1111 = GC.player.getEntityPos().add(0.0, 10.0, 0.0);
            this.lllIll11I1l1l11I111Il = 45;
            this.IlI1l1I11llllIlIIl1IIII1ll1l = null;
         }
      } else {
         this.IlI1l1I11llllIlIIl1IIII1ll1l = GC.player.getEntityPos();
         this.stuckTicks = 0;
      }
   }

   @EventTarget
   public void onPlayerTick(PlayerTickEvent var1) {
      if (GC.player != null && GC.world != null && GC.interactionManager != null) {
         this.l1l1l1llII1lIl1IIlI11lIlII = null;
         this.lI1II11lIlI = null;
         this.lII1IIIl11();
         this.l111IIll1IlIll1IlIl();
         this.lI1lI1lllII1I1lI1l111lIII11();
         this.ll1IIIllllIll();
         AncientFarm.lIIl11l111lIIl1ll var2 = this.lIIIlIlII1IIIlIIlIIlllll();
         if (var2 == null || var2 == AncientFarm.lIIl11l111lIIl1ll.I111II111I1 && this.Ill1ll11l1l111IIlI != AncientFarm.l1lll11l1l.llIIlIll1Il1l1I1IIll11) {
            this.lllllllIllIlII();
            this.I1II1I1III1lllI1I11111I1();
            this.IlIIIIl1lllIl11lIlI1lII = true;
            this.IlIIllllllII1I1llIIlll1IlI1 = null;
            if (GC.currentScreen == null && !this.I11111ll111I1Il11I1lII1IIl()) {
               switch (this.Ill1ll11l1l111IIlI) {
                  case llIIlIll1Il1l1I1IIll11:
                     this.I1l11l1llI();
                     break;
                  case I1IIII1IlI111I1l1I11IIlI:
                     this.llll1111IlIlII11l1lII11ll();
                     break;
                  case ll1I1111I:
                     this.IIlIIlI1lI1l1I1I1II11I1II11I();
                     break;
                  case lIIlll111l11111IlIl1l1lI1:
                     this.llllII1l1I11IlII1I1l11();
               }
            } else {
               this.IIIII11l1I1IlII1llIIIIl1IlI();
            }
         } else {
            if (this.IIIIIl1l11IlIllII111I1.I1lllIIlIlll(10000L)) {
               I11IlIlI1II111IIIlIIlI1l.lI1Il1ll1l1l11III("AncientFarm: " + var2.description());
            }

            this.setToggled(false);
         }
      }
   }

   @Override
   public void onDisable() {
      if (__avt == 23070) {
         super.onDisable();
         this.I1II1I1III1lllI1I11111I1();
         this.IlIIIIl1lllIl11lIlI1lII = false;
         this.reset();
      } else {
         throw new IllegalStateException();
      }
   }

   private void lII1IIIl11() {
      BlockPos var1;
      while ((var1 = this.IlIIIIl11I11llI1llIlII.poll()) != null) {
         this.llIl1IlIllIl111IIIIllllll.remove(var1);
      }

      while ((var1 = this.l11ll1II1IIIIl.poll()) != null) {
         if (!this.lI11llIlll1ll11I1.contains(var1) && this.llIl1IlIllIl111IIIIllllll.add(var1)) {
            this.IIIIII1l11Il1lIl1I1ll = true;
            this.IIII1lIl1lIlII11l1Il11IIIIlIlI.IIlIl1llIl1();
         }
      }
   }

   private Box II1Il11l111II11IIl(ClientWorld var1) {
      int var2 = (int)((Math.sqrt(var1.getChunkManager().getLoadedChunkCount()) - 1.0) / 2.0) * 16;
      BlockPos var3 = GC.player.getBlockPos();
      WorldBorder var4 = var1.getWorldBorder();
      boolean var5 = this.searchMode.lIl11IlII1Ill111llIll("module.ancientFarm.searchMode.top");
      double var6 = this.rangeWeight.IlIIl1IIl1IlI1IIl1Il1() / 100.0;
      int var8 = var5 ? 90 : 20;
      int var9 = var5 ? 118 : 60;
      Box var10 = null;
      double var11 = -1.0;
      double var13 = 0.0;
      Mutable var15 = new Mutable();

      for (int var16 = var3.getX() - var2; var16 <= var3.getX() + var2; var16 += 8) {
         for (int var17 = var3.getZ() - var2; var17 <= var3.getZ() + var2; var17 += 8) {
            if (var1.isChunkLoaded(var16 >> 4, var17 >> 4) && var4.contains(var16 - 20, var17 - 20) && var4.contains(var16 + 20, var17 + 20)) {
               for (int var18 = var8; var18 <= var9; var18 += 8) {
                  int var19 = 0;
                  int var20 = 0;
                  boolean var21 = false;

                  for (byte var22 = -20; var22 <= 20 && !var21; var22 += 4) {
                     for (byte var23 = -20; var23 <= 20 && !var21; var23 += 4) {
                        for (byte var24 = -20; var24 <= 20; var24 += 4) {
                           var15.set(var16 + var22, var18 + var23, var17 + var24);
                           RegistryEntry var25 = var1.getBiome(var15);
                           if (var25.matchesKey(BiomeKeys.BASALT_DELTAS) || var25.matchesKey(BiomeKeys.WARPED_FOREST)) {
                              var21 = true;
                              break;
                           }

                           var20++;
                           BlockState var26 = var1.getBlockState(var15);
                           if (!var26.isAir() && var26.getFluidState().isEmpty()) {
                              var19++;
                           }
                        }
                     }
                  }

                  if (!var21 && var20 != 0) {
                     double var34 = (double)var19 / var20;
                     double var35 = Math.sqrt(var3.getSquaredDistance(var16, var18, var17));
                     double var36 = var2 > 0 ? Math.min(1.0, var35 / var2) * var6 : 0.0;
                     double var28 = var34 - var36;
                     if (!(var28 <= var11)) {
                        BlockPos var30 = BlockPos.streamOutwards(new BlockPos(var16, var18, var17), 20, 20, 20).filter(var1x -> {
                           BlockState var2x = var1.getBlockState(var1x);
                           return !var2x.isAir() && var2x.getFluidState().isEmpty();
                        }).<BlockPos>map(BlockPos::toImmutable).findFirst().orElse(null);
                        if (var30 != null) {
                           var11 = var28;
                           var13 = var34;
                           var10 = new Box(var30.getX() - 20, var30.getY() - 20, var30.getZ() - 20, var30.getX() + 20, var30.getY() + 20, var30.getZ() + 20);
                        }
                     }
                  }
               }
            }
         }
      }

      if (var10 != null && !var10.equals(this.l1IlIIIIl1)) {
         this.l1IlIIIIl1 = var10;
         long var31 = Math.round(var13 * 100.0);
         long var32 = Math.round(Math.sqrt(var3.getSquaredDistance(var10.getCenter())));
         String var33 = "AncientFarm: нашли территорию, плотность " + var31 + "%, до неё " + var32 + " бл";
         GC.execute(() -> I11IlIlI1II111IIIlIIlI1l.lI1Il1ll1l1l11III(var33));
      }

      return var10;
   }

   private void l1I1IlllIlI(AncientFarm.II1Il11l111II11IIl var1) {
      if (var1.II1lI1l11lIIllI11l1Ill1I()) {
         this.I111IIll11l(var1.I1llIlI1lII11II11IlIl, var1.lI1I1l111Ill1I1);
      } else {
         this.selectSlot(var1.lI1I1l111Ill1I1);
      }

      this.I1l11I1ll1ll111l11l.poll();
   }

   private boolean II1Il11l111II11IIl(BlockPos var1, Vec3d var2, double var3) {
      Vec3d var5 = new Vec3d(var1.getX() + 0.5, var1.getY(), var1.getZ() + 0.5);
      if (!(var2.distanceTo(var5) > var3) && !(var2.subtract(var5).normalize().y <= 0.0)) {
         BlockHitResult var6 = GC.world.raycast(new RaycastContext(var2, var5, ShapeType.COLLIDER, FluidHandling.NONE, GC.player));
         return var6.getType() != Type.BLOCK || var6.getBlockPos().equals(var1.down());
      } else {
         return false;
      }
   }

   private static int __aetherealVaultGate() {
      return 23070;
   }

   private void ll1IIIllllIll() {
      this.IIII1lIl1lIlII11l1Il11IIIIlIlI.tick();
      if (this.IIIIII1l11Il1lIl1I1ll && this.IIII1lIl1lIlII11l1Il11IIIIlIlI.lllIl11lIl1l1l1l1(5L)) {
         this.IIIIII1l11Il1lIl1I1ll = false;
         I11IlIlI1II111IIIlIIlI1l.lI1Il1ll1l1l11III("AncientFarm: обнаружено " + this.llIl1IlIllIl111IIIIllllll.size() + " древних обломков");
         Gy.CaptchaLogger()
            .II1Il11l111II11IIl(this.getCategory().getIcon(), Text.of("AncientFarm: обломков — " + this.llIl1IlIllIl111IIIIllllll.size()));
      }
   }

   public static final class II1Il11l111II11IIl {
      private final AncientFarm.IllI1l1l1 lll1ll11III1Ill11;
      private final int I1llIlI1lII11II11IlIl;
      private final int lI1I1l111Ill1I1;
      private boolean II1Il1IIIllIlI1I;
      private int ticks;
      private static final int __avt = 23070;

      private II1Il11l111II11IIl(AncientFarm.IllI1l1l1 var1, int var2, int var3) {
         this.lll1ll11III1Ill11 = var1;
         this.I1llIlI1lII11II11IlIl = var2;
         this.lI1I1l111Ill1I1 = var3;
      }

      private boolean II1lI1l11lIIllI11l1Ill1I() {
         if (__avt == 23070) {
            return this.I1llIlI1lII11II11IlIl > 8;
         } else {
            throw new IllegalStateException();
         }
      }

      private static int __aetherealVaultGate() {
         return 23070;
      }
   }

   enum IllI1l1l1 {
      Il1ll11IlIII,
      l1lIIll1111l1lllI1l11l;

      private static final int __avt = __aetherealVaultGate();

      private static int __aetherealVaultGate() {
         return 23070;
      }
   }

   public static final class l1I1IlllIlI {
      private long VoiceManager;
      private long Il1lll1IlI1l1;
      private static final int __avt = 23070;

      private boolean l1IIl11lI(long var1, long var3) {
         return this.VoiceManager >= var1 + this.Il1lll1IlI1l1 % (var3 + 1L);
      }

      private void IIlIl1llIl1() {
         if (__avt == 23070) {
            this.VoiceManager = 0L;
            this.Il1lll1IlI1l1 = (long)(Math.random() * 9.223372E18F);
         } else {
            throw new IllegalStateException();
         }
      }

      private boolean lllIl11lIl1l1l1l1(long var1) {
         return this.VoiceManager >= var1;
      }

      private l1I1IlllIlI() {
         this.IIlIl1llIl1();
      }

      private void tick() {
         if (__avt == 23070) {
            this.VoiceManager++;
         } else {
            throw new IllegalStateException();
         }
      }

      private static int __aetherealVaultGate() {
         return 23070;
      }
   }

   enum l1lll11l1l {
      llIIlIll1Il1l1I1IIll11,
      I1IIII1IlI111I1l1I11IIlI,
      ll1I1111I,
      lIIlll111l11111IlIl1l1lI1;

      private static final int __avt = __aetherealVaultGate();

      private static int __aetherealVaultGate() {
         return 23070;
      }
   }

   enum lIIl11l111lIIl1ll implements Globals {
      ll111Illl1l("нужен режим полёта (/fly)", () -> GC.player.getAbilities().allowFlying),
      lII1II111l111I11ll1llII1III1("работает только в Незере", () -> GC.world.getRegistryKey() == World.NETHER),
      l11II1ll1lIIlI11(
         "в хотбаре должна быть еда",
         () -> !AncientFarm.Il1Ill11IIll1llII1I.autoEat.isEnabled()
            || !AncientFarm.Il1Ill11IIll1llII1I.lI1lI1IlI1llI11l1IIIlllIlI()
            || Ill111IlI11l(AncientFarm::Illl1IlIlI1Il11ll11)
      ),
      I111II111I1("в хотбаре должен быть динамит", var0 -> var0.isOf(Items.TNT)),
      III1Il1IllIII1ll("в хотбаре должно быть огниво", var0 -> var0.isOf(Items.FLINT_AND_STEEL)),
      lIl1lIIlll("в хотбаре должна быть кирка с прочностью больше 5%", AncientFarm.l1l1111IllII11l1II111lI),
      I1IllIIIIIIl1lllll1l1Ill(
         "в хотбаре должно быть зелье огнестойкости",
         () -> !AncientFarm.Il1Ill11IIll1llII1I.autoFireRes.isEnabled()
            || !AncientFarm.Il1Ill11IIll1llII1I.l1I11l1lllI11l1lIll11Il()
            || Ill111IlI11l(AncientFarm::PostRenderTickEvent)
      );

      private final String llI1III1I1lllIIIllII;
      private final BooleanSupplier l11I11l1l1I;
      private static final int __avt = __aetherealVaultGate();

      private static int __aetherealVaultGate() {
         return 23070;
      }

      lIIl11l111lIIl1ll(String var3, Predicate<ItemStack> var4) {
         this(var3, () -> Ill111IlI11l(var4));
      }

      lIIl11l111lIIl1ll(String var3, BooleanSupplier var4) {
         this.llI1III1I1lllIIIllII = var3;
         this.l11I11l1l1I = var4;
      }

      String description() {
         return this.llI1III1I1lllIIIllII;
      }

      private static boolean Ill111IlI11l(Predicate<ItemStack> var0) {
         return IntStream.range(0, 9).anyMatch(var1 -> var0.test(GC.player.getInventory().getStack(var1)));
      }

      boolean I1lll1Il1I1IlIlIIll() {
         return this.l11I11l1l1I.getAsBoolean();
      }
   }
}
