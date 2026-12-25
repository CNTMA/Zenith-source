/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  project.weye.metadata.Allow2Generation
 *  project.weye.metadata.Allow2Generation$GenerationLevel
 */
package org.zenith.client.modules.impl.combat;

import com.darkmagician6.eventapi.EventTarget;
import java.lang.invoke.MethodHandle;
import java.lang.runtime.ObjectMethods;
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Comparator;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import java.util.Queue;
import java.util.Set;
import java.util.concurrent.ConcurrentLinkedQueue;
import net.minecraft.block.BlockState;
import net.minecraft.block.Blocks;
import net.minecraft.block.CampfireBlock;
import net.minecraft.block.CandleBlock;
import net.minecraft.block.CandleCakeBlock;
import net.minecraft.block.FallingBlock;
import net.minecraft.client.network.PlayerListEntry;
import net.minecraft.entity.Entity;
import net.minecraft.entity.LivingEntity;
import net.minecraft.entity.effect.StatusEffects;
import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.fluid.Fluids;
import net.minecraft.item.Item;
import net.minecraft.item.ItemStack;
import net.minecraft.item.Items;
import net.minecraft.network.packet.Packet;
import net.minecraft.network.packet.c2s.play.HandSwingC2SPacket;
import net.minecraft.network.packet.s2c.play.BlockUpdateS2CPacket;
import net.minecraft.network.packet.s2c.play.ChunkDeltaUpdateS2CPacket;
import net.minecraft.registry.tag.BlockTags;
import net.minecraft.registry.tag.ItemTags;
import net.minecraft.util.ActionResult;
import net.minecraft.util.Hand;
import net.minecraft.util.hit.BlockHitResult;
import net.minecraft.util.hit.HitResult;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.Box;
import net.minecraft.util.math.Direction;
import net.minecraft.util.math.MathHelper;
import net.minecraft.util.math.Vec3d;
import net.minecraft.util.shape.VoxelShape;
import net.minecraft.world.RaycastContext;
import org.zenith.I1I111ll;
import org.zenith.ModuleInfo;
import org.zenith.ModuleCategory;
import org.zenith.Rotation;
import org.zenith.IIIII1111111I11l1l1I1l1I1lI1l;
import org.zenith.Il111IlI1lI1I1IIIl11lll11l1I;
import org.zenith.ListSetting;
import org.zenith.Il1Il1llIIl1lIlII11l11ll;
import org.zenith.NumberSetting;
import org.zenith.KeybindSetting;
import org.zenith.IllIlII1l1IIII11lllll1III1;
import org.zenith.Module;
import org.zenith.client.modules.impl.combat.AntiBot;
import org.zenith.client.modules.impl.combat.Aura;
import org.zenith.client.modules.impl.combat.CrystalAura;
import org.zenith.client.modules.impl.misc.FreeCam;
import org.zenith.l1IlI1lll;
import org.zenith.l1l1IIlI11l11I1l1l;
import org.zenith.l1lII1IIl1lllll1II11l11IIl;
import org.zenith.l1lII1IllIII;
import org.zenith.BooleanSetting;
import org.zenith.lIIIllIIIlIl1l1I1111lI1II11;
import org.zenith.PlayerInputEvent;
import org.zenith.ll1ll1l11l1lllIIIIl1;
import org.zenith.llIllll1I1I11IIII1II11Il;
import org.zenith.PacketEvent;
import org.zenith.ModeSetting;
import org.zenith.Render3DEvent;
import org.zenith.lllllIIII1l1111IllI;
import project.weye.metadata.Allow2Generation;

@ModuleInfo(name="AutoTrap", description="module.autotrap.description", category=ModuleCategory.COMBAT)
@Allow2Generation(level=Allow2Generation.GenerationLevel.FAST)
public final class AutoTrap
extends Module {
    public static final AutoTrap lIlIII1Il11lll1IlIllIIl1;
    private static final double[] l1lll1l1l1l1I;
    private static final double[] ll1lIIlII111I1lI11ll1;
    private static final double Il1I1lIllIl = 0.03;
    private static final double l1lII1lI1Il1II1l = 3.0;
    private static final int III11I1IlIlIlI11I = 4;
    private static final int lll1l1Il1I1 = 20;
    private static final long llIlIllll1l1ll11I1 = 350L;
    private static final long l11II11111lI11lII111II1IlI1 = 2000L;
    private final ModeSetting activation = new ModeSetting("module.autoTrap.activation", "module.autoTrap.activation.desc", "module.autoTrap.activationAlways", "module.autoTrap.activationBind");
    private final KeybindSetting bind = new KeybindSetting("module.autoTrap.bind", "module.autoTrap.bind.desc", -1, () -> this.activation.lI1IlIl1I11II111l11l(1));
    private final ListSetting traps = new ListSetting("module.autoTrap.traps", "module.autoTrap.traps.desc");
    private final ListSetting.II1Il11l111II11IIl I1lIII1l111I1I = new ListSetting.II1Il11l111II11IIl(this.traps, "module.autoTrap.trapWeb", true);
    private final ListSetting.II1Il11l111II11IIl lIll1l11lIll1I11 = new ListSetting.II1Il11l111II11IIl(this.traps, "module.autoTrap.trapSnow", false);
    private final ListSetting.II1Il11l111II11IIl lIll1I1l11I11l11l = new ListSetting.II1Il11l111II11IIl(this.traps, "module.autoTrap.trapLava", false);
    private final ListSetting.II1Il11l111II11IIl IIIIlI1l11IIII11 = new ListSetting.II1Il11l111II11IIl(this.traps, "module.autoTrap.trapFire", false);
    private final ListSetting.II1Il11l111II11IIl IIIIlI1l = new ListSetting.II1Il11l111II11IIl(this.traps, "module.autoTrap.trapAnvil", false);
    private final ModeSetting layout = new ModeSetting("module.autoTrap.layout", "module.autoTrap.layout.desc", () -> this.I1lIII1l111I1I.isEnabled() || this.lIll1l11lIll1I11.isEnabled(), "module.autoTrap.layoutFeet", "module.autoTrap.layoutFull");
    private final BooleanSetting lavaPickup = new BooleanSetting("module.autoTrap.lavaPickup", "module.autoTrap.lavaPickup.desc", true, this.lIll1I1l11I11l11l::isEnabled);
    private final NumberSetting lavaPickupDelay = new NumberSetting("module.autoTrap.lavaPickupDelay", 20.0f, 2.0f, 100.0f, 1.0f, "module.autoTrap.lavaPickupDelay.desc", "t", () -> this.lIll1I1l11I11l11l.isEnabled() && this.lavaPickup.isEnabled());
    private final ModeSetting predict = new ModeSetting("module.autoTrap.predict", "module.autoTrap.predict.desc", "module.autoTrap.predictTrajectory", "module.autoTrap.predictZone", "module.autoTrap.predictLook", "module.autoTrap.predictOff");
    private final NumberSetting predictTicks = new NumberSetting("module.autoTrap.predictTicks", 2.0f, 0.0f, 10.0f, 1.0f, "module.autoTrap.predictTicks.desc", "t", () -> !this.predict.lI1IlIl1I11II111l11l(3));
    private final NumberSetting zoneSpread = new NumberSetting("module.autoTrap.zoneSpread", 40.0f, 10.0f, 90.0f, 5.0f, "module.autoTrap.zoneSpread.desc", "\u00b0", () -> this.predict.lI1IlIl1I11II111l11l(1));
    private final NumberSetting range = new NumberSetting("module.autoTrap.range", 4.5f, 2.0f, 6.0f, 0.1f, "module.autoTrap.range.desc", "b");
    private final NumberSetting delay = new NumberSetting("module.autoTrap.delay", 0.0f, 0.0f, 10.0f, 1.0f, "module.autoTrap.delay.desc", "t");
    private final ModeSetting swap = new ModeSetting("module.autoTrap.swap", "module.autoTrap.swap.desc", "module.autoTrap.swapHotbar", "module.autoTrap.swapInventory");
    private final BooleanSetting protectSelf = new BooleanSetting("module.autoTrap.protectSelf", "module.autoTrap.protectSelf.desc", true);
    private final BooleanSetting pauseOnUse = new BooleanSetting("module.autoTrap.pauseOnUse", "module.autoTrap.pauseOnUse.desc", true);
    private final BooleanSetting hideSwing = new BooleanSetting("module.autoTrap.hideSwing", "module.autoTrap.hideSwing.desc", false);
    private final BooleanSetting render = new BooleanSetting("module.autoTrap.render", "module.autoTrap.render.desc", true);
    private final Map<BlockPos, I1lIIII1III1lIlIl1l> lIl11II11Il1l1l11IlllIl1 = new HashMap<BlockPos, I1lIIII1III1lIlIl1l>();
    private final Map<BlockPos, Integer> I1llII1llIII1l = new HashMap<BlockPos, Integer>();
    private final Queue<IllI1l1l1> lI1IIl1IIl1l11 = new ConcurrentLinkedQueue<IllI1l1l1>();
    private volatile boolean IIII1IIIl1IIll11l1I1lII;
    private final ArrayDeque<Vec3d> II1IIl1Illl111lIIl1lI1I1lI = new ArrayDeque();
    private final List<l1IIl11lI> ll1IlI11IIlI1Il111l11 = new ArrayList<l1IIl11lI>();
    private final Il1Il1llIIl1lIlII11l11ll III11IlI1IIII1IIIIl1l1I1Il = new Il1Il1llIIl1lIlII11l11ll();
    private PlayerEntity lll1IllllIIlI1l1l1111I1IIl1II1;
    private List<BlockPos> llIlI1II11I1IlIIlI = List.of();
    private List<Box> IIllI1Ill1llII111l111IlI = List.of();
    private List<l1lll11l1l> lllII1llll111I1111lI1I = List.of();
    private II1Il11l111II11IIl lll1l1l1lIl11IllIlIl1lII11l;
    private BlockPos IlIIlI11llIllII1IIll;
    private Rotation IlI1Illl111l;
    private int l1l1Il11l1lllI1IIlIlI1 = Integer.MIN_VALUE;
    private int IIIII1llIlllIl1IllII1lIlIlIl = Integer.MIN_VALUE;
    private int IIlII1lIl1ll1IIIlI = -1073741824;
    private int lllIIIlllIIIllIl1IIlIII1 = -1073741824;
    private long Il1l111llIIlI1lIIl111ll11111II;
    private static final int __avt = 23070;

    private boolean I1l11IIlIIIll1l1lI1II(PlayerEntity playerEntity) {
        return playerEntity != AutoTrap.GC.player && CrystalAura.l1I1IIl111Il1l1l(playerEntity) && !org.zenith.II1Il11l111II11IIl.l1I1IlllIlI().l1IIIIl1lII1IlIIIll1().l1I1IlllIlI(playerEntity) && !AntiBot.I1lI1111lII.l1IIl11lI(playerEntity);
    }

    private Vec3d II1Il11l111II11IIl(Box box, Direction direction, double range, double d2) {
        double d3 = MathHelper.lerp(range, box.minX, box.maxX);
        double d4 = MathHelper.lerp(d2, box.minY, box.maxY);
        double d5 = MathHelper.lerp(d2, box.minZ, box.maxZ);
        double d6 = MathHelper.lerp(range, box.minZ, box.maxZ);
        return switch (direction) {
            default -> throw new MatchException(null, null);
            case Direction.UP -> new Vec3d(d3, box.maxY, d5);
            case Direction.DOWN -> new Vec3d(d3, box.minY, d5);
            case Direction.NORTH -> new Vec3d(d3, d4, box.minZ);
            case Direction.SOUTH -> new Vec3d(d3, d4, box.maxZ);
            case Direction.WEST -> new Vec3d(box.minX, d4, d6);
            case Direction.EAST -> new Vec3d(box.maxX, d4, d6);
        };
    }

    private boolean Animation(BlockPos blockPos) {
        return AutoTrap.GC.world.getFluidState(blockPos).isOf(Fluids.LAVA);
    }

    private boolean MojangApi(BlockPos blockPos) {
        I1lIIII1III1lIlIl1l i1lIIII1III1lIlIl1l = this.lIl11II11Il1l1l11IlllIl1.get(blockPos);
        if (i1lIIII1III1lIlIl1l != null && i1lIIII1III1lIlIl1l.I1IIl111I1IIl1IIIllIIllll1().IIIIIllIl1Il) {
            return true;
        }
        BlockState blockState = AutoTrap.GC.world.getBlockState(blockPos);
        return blockState.isOf(Blocks.COBWEB) || blockState.isOf(Blocks.POWDER_SNOW);
    }

    static {
        __avt = AutoTrap.__aetherealVaultGate();
        lIlIII1Il11lll1IlIllIIl1 = new AutoTrap();
        l1lll1l1l1l1I = new double[]{0.5, 0.3, 0.7, 0.15, 0.85};
        ll1lIIlII111I1lI11ll1 = new double[]{0.5, 0.25, 0.75};
    }

    private boolean l1IIl11lI(Box box) {
        List<BlockPos> list = this.MojangApi(box);
        boolean bl = list.stream().anyMatch(this::MojangApi);
        if (!this.layout.lI1IlIl1I11II111l11l(1)) {
            return bl;
        }
        return bl && list.stream().map(BlockPos::up).anyMatch(this::MojangApi);
    }

    private static boolean II1Il11l111II11IIl(lIIl11l111lIIl1ll lIIl11l111lIIl1ll2, ItemStack itemStack) {
        return switch (lIIl11l111lIIl1ll2.ordinal()) {
            default -> throw new MatchException(null, null);
            case 0 -> itemStack.isOf(Items.COBWEB);
            case 1 -> itemStack.isOf(Items.POWDER_SNOW_BUCKET);
            case 2 -> itemStack.isOf(Items.LAVA_BUCKET);
            case 3 -> {
                if (itemStack.isOf(Items.FLINT_AND_STEEL) || itemStack.isOf(Items.FIRE_CHARGE)) {
                    yield true;
                }
                yield false;
            }
            case 4 -> itemStack.isIn(ItemTags.ANVIL);
            case 5 -> itemStack.isOf(Items.BUCKET);
        };
    }

    private List<l1lll11l1l> lllll1l1IlIIIIIIIlIlII11(int n) {
        boolean bl;
        boolean bl2;
        ArrayList<l1lll11l1l> arrayList = new ArrayList<l1lll11l1l>();
        if (this.lIll1I1l11I11l11l.isEnabled() && this.lavaPickup.isEnabled() && this.II1Il11l111II11IIl(lIIl11l111lIIl1ll.IlllIlll11lll)) {
            int n2 = Math.round(this.lavaPickupDelay.IlIIl1IIl1IlI1IIl1Il1());
            for (Map.Entry<BlockPos, Integer> object : this.I1llII1llIII1l.entrySet()) {
                if (this.lll1IllllIIlI1l1l1111I1IIl1II1 != null && n - object.getValue() < n2) continue;
                arrayList.add(new l1lll11l1l(lIIl11l111lIIl1ll.IlllIlll11lll, object.getKey()));
            }
        }
        if (this.lll1IllllIIlI1l1l1111I1IIl1II1 == null) {
            return arrayList;
        }
        lIIl11l111lIIl1ll lIIl11l111lIIl1ll2 = this.lIIII11IlI1IllI1Ill111();
        if (lIIl11l111lIIl1ll2 != null) {
            for (BlockPos blockPos : this.llIlI1II11I1IlIIlI) {
                arrayList.add(new l1lll11l1l(lIIl11l111lIIl1ll2, blockPos));
            }
        }
        Iterator<Map.Entry<BlockPos, Integer>> iterator2 = this.lll1IllllIIlI1l1l1111I1IIl1II1.getBoundingBox();
        boolean bl3 = bl2 = lIIl11l111lIIl1ll2 == null && !this.I1lIII1l111I1I.isEnabled() && !this.lIll1l11lIll1I11.isEnabled() || this.I1lIIII1III1lIlIl1l((Box)((Object)iterator2));
        if (!bl2) {
            return arrayList;
        }
        List<BlockPos> list = this.MojangApi((Box)((Object)iterator2));
        boolean bl4 = this.lll1IllllIIlI1l1l1111I1IIl1II1.isFireImmune() || this.lll1IllllIIlI1l1l1111I1IIl1II1.hasStatusEffect(StatusEffects.FIRE_RESISTANCE);
        boolean bl5 = bl = this.lll1IllllIIlI1l1l1111I1IIl1II1.isInLava() || this.lIIl11l111lIIl1ll((Box)((Object)iterator2));
        if (this.lIll1I1l11I11l11l.isEnabled() && !bl4 && !bl && this.II1Il11l111II11IIl(lIIl11l111lIIl1ll.lIII1II11I1111lII)) {
            for (BlockPos blockPos : list) {
                arrayList.add(new l1lll11l1l(lIIl11l111lIIl1ll.lIII1II11I1111lII, blockPos));
            }
            for (BlockPos blockPos : list) {
                arrayList.add(new l1lll11l1l(lIIl11l111lIIl1ll.lIII1II11I1111lII, blockPos.up()));
            }
        }
        if (this.IIIIlI1l11IIII11.isEnabled() && !bl4 && !bl && !this.lll1IllllIIlI1l1l1111I1IIl1II1.isOnFire() && !this.lll1IllllIIlI1l1l1111I1IIl1II1.isTouchingWater() && this.II1Il11l111II11IIl(lIIl11l111lIIl1ll.I11lIlII11lIIlIlIlIIl1lI)) {
            for (BlockPos blockPos : list) {
                arrayList.add(new l1lll11l1l(lIIl11l111lIIl1ll.I11lIlII11lIIlIlIlIIl1lI, blockPos));
            }
        }
        if (this.IIIIlI1l.isEnabled() && n - this.lllIIIlllIIIllIl1IIlIII1 >= 20 && this.II1Il11l111II11IIl(lIIl11l111lIIl1ll.II1lIl1111II) && !list.isEmpty()) {
            BlockPos blockPos = list.getFirst();
            for (int i = 6; i >= 3; --i) {
                BlockPos blockPos2 = blockPos.up(i);
                if (!this.II1Il11l111II11IIl(blockPos.up(), blockPos2)) continue;
                arrayList.add(new l1lll11l1l(lIIl11l111lIIl1ll.II1lIl1111II, blockPos2));
            }
        }
        return arrayList;
    }

    private boolean lIIl11l111lIIl1ll(Box box) {
        Box box2 = box.expand(1.0);
        for (BlockPos object : this.I1llII1llIII1l.keySet()) {
            if (!box2.intersects(new Box(object))) continue;
            return true;
        }
        for (Map.Entry entry : this.lIl11II11Il1l1l11IlllIl1.entrySet()) {
            if (((I1lIIII1III1lIlIl1l)entry.getValue()).I1IIl111I1IIl1IIIllIIllll1() != lIIl11l111lIIl1ll.lIII1II11I1111lII || !box2.intersects(new Box((BlockPos)entry.getKey()))) continue;
            return true;
        }
        return false;
    }

    private static int __aetherealVaultGate() {
        return 23070;
    }

    private List<BlockPos> MojangApi(Box box) {
        int n = MathHelper.floor(box.minY + 0.001);
        int n2 = MathHelper.floor(box.minX + 0.001);
        int n3 = MathHelper.floor(box.maxX - 0.001);
        int n4 = MathHelper.floor(box.minZ + 0.001);
        int n5 = MathHelper.floor(box.maxZ - 0.001);
        double range = (box.minX + box.maxX) * 0.5;
        double d2 = (box.minZ + box.maxZ) * 0.5;
        ArrayList<BlockPos> arrayList = new ArrayList<BlockPos>(4);
        for (int i = n2; i <= n3; ++i) {
            for (int j = n4; j <= n5; ++j) {
                BlockPos blockPos2 = this.lIIl11l111lIIl1ll(new BlockPos(i, n, j));
                if (arrayList.contains(blockPos2)) continue;
                arrayList.add(blockPos2);
            }
        }
        arrayList.sort(Comparator.comparingDouble(blockPos -> {
            double d3 = (double)blockPos.getX() + 0.5 - range;
            double d4 = (double)blockPos.getZ() + 0.5 - d2;
            return d3 * d3 + d4 * d4;
        }));
        return arrayList;
    }

    private AutoTrap() {
    }

    @Override
    public void onDisable() {
        this.reset();
        super.onDisable();
    }

    private BlockPos lIIl11l111lIIl1ll(BlockPos blockPos) {
        VoxelShape voxelShape;
        BlockState blockState = AutoTrap.GC.world.getBlockState(blockPos);
        if (!(blockState.isReplaceable() || blockState.isOf(Blocks.COBWEB) || blockState.isOf(Blocks.POWDER_SNOW) || (voxelShape = blockState.getCollisionShape(AutoTrap.GC.world, blockPos)).isEmpty() || !(voxelShape.getMax(Direction.Axis.Y) < 1.0))) {
            return blockPos.up();
        }
        return blockPos;
    }

    private BlockPos II1Il11l111II11IIl(lIIl11l111lIIl1ll lIIl11l111lIIl1ll2, BlockHitResult blockHitResult) {
        return switch (lIIl11l111lIIl1ll2.ordinal()) {
            case 5 -> blockHitResult.getBlockPos();
            case 2, 3 -> blockHitResult.getBlockPos().offset(blockHitResult.getSide());
            default -> AutoTrap.GC.world.getBlockState(blockHitResult.getBlockPos()).isReplaceable() ? blockHitResult.getBlockPos() : blockHitResult.getBlockPos().offset(blockHitResult.getSide());
        };
    }

    private void l1l1lII1lllllI1llIll1l() {
        Object object;
        ArrayList<List<Box>> arrayList = new ArrayList<List<Box>>();
        Vec3d vec3d = this.lIlI1Il11();
        int n = this.l111ll1lI1IlI();
        if (this.predict.lI1IlIl1I11II111l11l(3) || n == 0) {
            arrayList.add(List.of(this.lll1IllllIIlI1l1l1111I1IIl1II1.getBoundingBox()));
        } else if (this.predict.lI1IlIl1I11II111l11l(2)) {
            double range = AutoTrap.MojangApi(vec3d);
            object = Vec3d.fromPolar(0.0f, this.lll1IllllIIlI1l1l1111I1IIl1II1.getHeadYaw()).multiply(range);
            arrayList.add(this.II1Il11l111II11IIl(new Vec3d(((Vec3d)object).x, vec3d.y, ((Vec3d)object).z), n));
        } else if (this.predict.lI1IlIl1I11II111l11l(1)) {
            float f = this.zoneSpread.IlIIl1IIl1IlI1IIl1Il1();
            for (Object object2 : (Box)new float[]{0.0f, -f * 0.5f, f * 0.5f, -f, f}) {
                arrayList.add(this.II1Il11l111II11IIl(AutoTrap.II1Il11l111II11IIl(vec3d, (float)object2), n));
                if (!(AutoTrap.MojangApi(vec3d) < 0.03)) {
                    continue;
                }
                break;
            }
        } else {
            arrayList.add(this.II1Il11l111II11IIl(vec3d, n));
        }
        this.IIllI1Ill1llII111l111IlI = (List)arrayList.getFirst();
        Box box = this.lll1IllllIIlI1l1l1111I1IIl1II1.getBoundingBox();
        Box box2 = this.IIllI1Ill1llII111l111IlI.getLast();
        if (this.l1IIl11lI(box) || this.l1IIl11lI(box2)) {
            this.llIlI1II11I1IlIIlI = List.of();
            return;
        }
        object = new LinkedHashSet();
        for (List list : arrayList) {
            this.II1Il11l111II11IIl((Set<BlockPos>)object, (Box)list.getLast());
        }
        for (int i = this.IIllI1Ill1llII111l111IlI.size() - 2; i >= 0; --i) {
            this.II1Il11l111II11IIl((Set<BlockPos>)object, this.IIllI1Ill1llII111l111IlI.get(i));
        }
        this.llIlI1II11I1IlIIlI = new ArrayList<BlockPos>((Collection<BlockPos>)object);
    }

    private void lIIII11IlI1IllI1Ill111(Il111IlI1lI1I1IIIl11lll11l1I il111IlI1lI1I1IIIl11lll11l1I) {
    }

    private void ll111llII1II1() {
        if (!this.swap.lI1IlIl1I11II111l11l(1) || l1lII1IllIII.l1IIl11lI(AutoTrap.class) || this.lll1IllllIIlI1l1l1111I1IIl1II1 == null && this.I1llII1llIII1l.isEmpty()) {
            return;
        }
        ArrayList<lIIl11l111lIIl1ll> arrayList = new ArrayList<lIIl11l111lIIl1ll>();
        if (this.lll1IllllIIlI1l1l1111I1IIl1II1 != null) {
            if (this.I1lIII1l111I1I.isEnabled()) {
                arrayList.add(lIIl11l111lIIl1ll.IlI1l1llIll1l);
            } else if (this.lIll1l11lIll1I11.isEnabled()) {
                arrayList.add(lIIl11l111lIIl1ll.l11III1Ill111);
            }
            if (this.lIll1I1l11I11l11l.isEnabled()) {
                arrayList.add(lIIl11l111lIIl1ll.lIII1II11I1111lII);
            }
            if (this.IIIIlI1l11IIII11.isEnabled()) {
                arrayList.add(lIIl11l111lIIl1ll.I11lIlII11lIIlIlIlIIl1lI);
            }
            if (this.IIIIlI1l.isEnabled()) {
                arrayList.add(lIIl11l111lIIl1ll.II1lIl1111II);
            }
        }
        if (!this.I1llII1llIII1l.isEmpty() && this.lavaPickup.isEnabled()) {
            arrayList.add(lIIl11l111lIIl1ll.IlllIlll11lll);
        }
        for (lIIl11l111lIIl1ll lIIl11l111lIIl1ll2 : arrayList) {
            if (this.II1Il11l111II11IIl(lIIl11l111lIIl1ll2) || !l1lII1IllIII.II1Il11l111II11IIl(AutoTrap.class, (ItemStack itemStack) -> AutoTrap.II1Il11l111II11IIl(lIIl11l111lIIl1ll2, itemStack))) continue;
            return;
        }
    }

    private static Vec3d II1Il11l111II11IIl(Vec3d vec3d, float f) {
        double range = Math.toRadians(f);
        double d2 = Math.cos(range);
        double d3 = Math.sin(range);
        return new Vec3d(vec3d.x * d2 - vec3d.z * d3, vec3d.y, vec3d.x * d3 + vec3d.z * d2);
    }

    private l1I1IlllIlI l1IIl11lI(BlockPos blockPos) {
        Vec3d vec3d = AutoTrap.GC.player.getEyePos();
        double range = this.II1I11l1I1111IIIlll11Il1l();
        double d2 = AutoTrap.GC.player.getBlockInteractionRange();
        Rotation iII1I1III11II11llllIlII = GA.I1IllIIlI1lI1111IllI();
        l1I1IlllIlI l1I1IlllIlI2 = null;
        double d3 = Double.MAX_VALUE;
        for (double d4 : ll1lIIlII111I1lI11ll1) {
            for (double d5 : ll1lIIlII111I1lI11ll1) {
                for (double d6 : ll1lIIlII111I1lI11ll1) {
                    double d7;
                    Rotation iII1I1III11II11llllIlII2;
                    BlockHitResult blockHitResult;
                    Vec3d vec3d2 = new Vec3d((double)blockPos.getX() + d4, (double)blockPos.getY() + d6 * 0.85, (double)blockPos.getZ() + d5);
                    if (vec3d.squaredDistanceTo(vec3d2) > range * range || (blockHitResult = this.II1Il11l111II11IIl(vec3d, iII1I1III11II11llllIlII2 = I1I111ll.lI1lIIlIIll1(vec3d2), d2, RaycastContext.FluidHandling.SOURCE_ONLY)).getType() != HitResult.Type.BLOCK || !blockHitResult.getBlockPos().equals(blockPos) || !((d7 = (double)iII1I1III11II11llllIlII.CosmeticsConfig(iII1I1III11II11llllIlII2).lll1lI1llll1IIllIIIII1lll()) < d3)) continue;
                    d3 = d7;
                    l1I1IlllIlI2 = new l1I1IlllIlI(iII1I1III11II11llllIlII2);
                }
            }
        }
        return l1I1IlllIlI2;
    }

    @EventTarget
    public void onPacket(PacketEvent lll111l12) {
        if (!lll111l12.Ill1ll1I11l1lllIIl()) {
            return;
        }
        this.III11IlI1IIII1IIIIl1l1I1Il.l1I1IlllIlI(lll111l12.lII11l1II11lllI111I1l1I1l1());
        if (!this.IIII1IIIl1IIll11l1I1lII) {
            return;
        }
        Packet<?> packet = lll111l12.lII11l1II11lllI111I1l1I1l1();
        if (packet instanceof BlockUpdateS2CPacket) {
            BlockUpdateS2CPacket blockUpdateS2CPacket = (BlockUpdateS2CPacket)packet;
            this.lI1IIl1IIl1l11.add(new IllI1l1l1(blockUpdateS2CPacket.getPos().toImmutable(), blockUpdateS2CPacket.getState()));
        } else {
            packet = lll111l12.lII11l1II11lllI111I1l1I1l1();
            if (packet instanceof ChunkDeltaUpdateS2CPacket) {
                ChunkDeltaUpdateS2CPacket chunkDeltaUpdateS2CPacket = (ChunkDeltaUpdateS2CPacket)packet;
                chunkDeltaUpdateS2CPacket.visitUpdates((blockPos, blockState) -> this.lI1IIl1IIl1l11.add(new IllI1l1l1(blockPos.toImmutable(), (BlockState)blockState)));
            }
        }
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    private boolean II1Il11l111II11IIl(II1Il11l111II11IIl iI1Il11l111II11IIl, int n) {
        ActionResult.Success success;
        ActionResult actionResult;
        int n2;
        lIIl11l111lIIl1ll lIIl11l111lIIl1ll2 = iI1Il11l111II11IIl.IIl1IIl11Illl1Il1().I1IIl111I1IIl1IIIllIIllll1();
        Hand hand = Hand.MAIN_HAND;
        int n3 = -1;
        if (AutoTrap.II1Il11l111II11IIl(lIIl11l111lIIl1ll2, AutoTrap.GC.player.getOffHandStack())) {
            hand = Hand.OFF_HAND;
        } else if (!AutoTrap.II1Il11l111II11IIl(lIIl11l111lIIl1ll2, AutoTrap.GC.player.getMainHandStack())) {
            n2 = this.l1I1IlllIlI(lIIl11l111lIIl1ll2);
            if (n2 == -1) {
                return false;
            }
            n3 = AutoTrap.GC.player.getInventory().getSelectedSlot();
            AutoTrap.GC.player.getInventory().setSelectedSlot(n2);
        }
        n2 = Il1Il1llIIl1lIlII11l11ll.l1I1IlllIlI(hand);
        Item item = AutoTrap.GC.player.getStackInHand(hand).getItem();
        try {
            actionResult = lIIl11l111lIIl1ll2.IIIII1I1l ? AutoTrap.GC.interactionManager.interactItem(AutoTrap.GC.player, hand) : AutoTrap.GC.interactionManager.interactBlock(AutoTrap.GC.player, hand, iI1Il11l111II11IIl.l11l1IllIII11l1l());
        }
        finally {
            if (n3 != -1) {
                AutoTrap.GC.player.getInventory().setSelectedSlot(n3);
                AutoTrap.GC.interactionManager.syncSelectedSlot();
            }
        }
        if (!actionResult.isAccepted()) {
            return false;
        }
        if (lIIl11l111lIIl1ll2 == lIIl11l111lIIl1ll.IlI1l1llIll1l || lIIl11l111lIIl1ll2 == lIIl11l111lIIl1ll.II1lIl1111II || item == Items.FIRE_CHARGE) {
            this.III11IlI1IIII1IIIIl1l1I1Il.II1Il11l111II11IIl(iI1Il11l111II11IIl.IIl1IIl11Illl1Il1().pos().asLong(), n2, item, n + this.IIIlIIl1I11lI1Illllllll1lI() + 2);
        }
        if (actionResult instanceof ActionResult.Success && (success = (ActionResult.Success)actionResult).swingSource() == ActionResult.SwingSource.CLIENT) {
            if (this.hideSwing.isEnabled()) {
                GC.getNetworkHandler().sendPacket(new HandSwingC2SPacket(hand));
            } else {
                AutoTrap.GC.player.swingHand(hand);
            }
        }
        return true;
    }

    public boolean ll1I1l1ll111111lllI1lI() {
        if (__avt == 23070) {
            return this.IlI1Illl111l != null || this.lll1l1l1lIl11IllIlIl1lII11l != null;
        }
        throw new IllegalStateException();
    }

    private boolean I1lIIII1III1lIlIl1l(Box box) {
        return this.MojangApi(box).stream().anyMatch(this::MojangApi);
    }

    private II1Il11l111II11IIl II1l1II1Illl1IIlI1ll1l1II1() {
        Rotation iII1I1III11II11llllIlII = GA.I1IllIIlI1lI1111IllI();
        if (iII1I1III11II11llllIlII == null) {
            return null;
        }
        Vec3d vec3d = AutoTrap.GC.player.getEyePos();
        double range = AutoTrap.GC.player.getBlockInteractionRange();
        BlockHitResult blockHitResult = this.II1Il11l111II11IIl(vec3d, iII1I1III11II11llllIlII, this.II1I11l1I1111IIIlll11Il1l(), RaycastContext.FluidHandling.NONE);
        BlockHitResult blockHitResult2 = this.II1Il11l111II11IIl(vec3d, iII1I1III11II11llllIlII, range, RaycastContext.FluidHandling.NONE);
        BlockHitResult blockHitResult3 = this.II1Il11l111II11IIl(vec3d, iII1I1III11II11llllIlII, range, RaycastContext.FluidHandling.SOURCE_ONLY);
        for (l1lll11l1l l1lll11l1l2 : this.lllII1llll111I1111lI1I) {
            BlockHitResult blockHitResult4;
            if (!this.II1Il11l111II11IIl(l1lll11l1l2.I1IIl111I1IIl1IIIllIIllll1()) || !this.l1I1IlllIlI(l1lll11l1l2)) continue;
            if ((blockHitResult4 = (switch (l1lll11l1l2.I1IIl111I1IIl1IIIllIIllll1().ordinal()) {
                case 2 -> blockHitResult2;
                case 5 -> blockHitResult3;
                default -> blockHitResult;
            })).getType() != HitResult.Type.BLOCK || blockHitResult4.isInsideBlock() || !this.II1Il11l111II11IIl(l1lll11l1l2.I1IIl111I1IIl1IIIllIIllll1(), blockHitResult4).equals(l1lll11l1l2.pos()) || l1lll11l1l2.I1IIl111I1IIl1IIIllIIllll1() != lIIl11l111lIIl1ll.IlllIlll11lll && !AutoTrap.GC.world.getBlockState(blockHitResult4.getBlockPos()).isReplaceable() && !this.II1Il11l111II11IIl(l1lll11l1l2.I1IIl111I1IIl1IIIllIIllll1(), blockHitResult4.getBlockPos(), AutoTrap.GC.world.getBlockState(blockHitResult4.getBlockPos()))) continue;
            return new II1Il11l111II11IIl(l1lll11l1l2, blockHitResult4);
        }
        return null;
    }

    @EventTarget
    public void IllI1l1l1(l1IlI1lll l1IlI1lll2) {
        II1Il11l111II11IIl iI1Il11l111II11IIl = this.lll1l1l1lIl11IllIlIl1lII11l;
        if (iI1Il11l111II11IIl == null || AutoTrap.GC.player == null || AutoTrap.GC.interactionManager == null) {
            return;
        }
        int n = AutoTrap.GC.player.age;
        if (this.IIIII1llIlllIl1IllII1lIlIlIl == n) {
            return;
        }
        this.IIIII1llIlllIl1IllII1lIlIlIl = n;
        this.lll1l1l1lIl11IllIlIl1lII11l = null;
        if (!this.l1I1IlllIlI(iI1Il11l111II11IIl.IIl1IIl11Illl1Il1())) {
            return;
        }
        lIIl11l111lIIl1ll lIIl11l111lIIl1ll2 = iI1Il11l111II11IIl.IIl1IIl11Illl1Il1().I1IIl111I1IIl1IIIllIIllll1();
        BlockPos blockPos = iI1Il11l111II11IIl.IIl1IIl11Illl1Il1().pos();
        this.IIII1IIIl1IIll11l1I1lII = true;
        if (!this.II1Il11l111II11IIl(iI1Il11l111II11IIl, n)) {
            return;
        }
        if (lIIl11l111lIIl1ll2 == lIIl11l111lIIl1ll.IlllIlll11lll) {
            this.I1llII1llIII1l.remove(blockPos);
        }
        if (lIIl11l111lIIl1ll2 == lIIl11l111lIIl1ll.II1lIl1111II) {
            this.lllIIIlllIIIllIl1IIlIII1 = n;
        }
        this.lIl11II11Il1l1l11IlllIl1.put(blockPos, new I1lIIII1III1lIlIl1l(lIIl11l111lIIl1ll2, n + this.IIIlIIl1I11lI1Illllllll1lI()));
        this.IIlII1lIl1ll1IIIlI = n;
    }

    private int IIIlIIl1I11lI1Illllllll1lI() {
        return MathHelper.clamp((int)Math.ceil((double)this.Il111l11l1() / 50.0) + 4, 4, 24);
    }

    private void lll1lIl11l() {
        long tracers = System.currentTimeMillis();
        if (tracers - this.Il1l111llIIlI1lIIl111ll11111II < 2000L) {
            return;
        }
        this.Il1l111llIIlI1lIIl111ll11111II = tracers;
        llIllll1I1I11IIII1II11Il.lIII1111lIIII1lll1ll11Il1(org.zenith.II1Il11l111II11IIl.l1I1IlllIlI().lIIl11l111lIIl1ll().translate("hud.island.trap"));
    }

    private double II1I11l1I1111IIIlll11Il1l() {
        return Math.min((double)this.range.IlIIl1IIl1IlI1IIl1Il1(), AutoTrap.GC.player.getBlockInteractionRange());
    }

    private boolean lIllIIll11IlI1l1II111I() {
        if (AutoTrap.GC.currentScreen != null || AutoTrap.GC.player.isSpectator() || AutoTrap.GC.player.isDead()) {
            return false;
        }
        if (AutoTrap.GC.player.currentScreenHandler != AutoTrap.GC.player.playerScreenHandler) {
            return false;
        }
        if (this.pauseOnUse.isEnabled() && AutoTrap.GC.player.isUsingItem()) {
            return false;
        }
        return !FreeCam.Il1II11llI1111llll.isEnabled();
    }

    @EventTarget
    public void onRender3D(Render3DEvent lllIll11l1lll1III1llI11ll12) {
        Object object;
        if (!this.render.isEnabled() || AutoTrap.GC.player == null) {
            this.ll1IlI11IIlI1Il111l11.clear();
            return;
        }
        int n = Gy.MojangApi().getClientColor(0).II11IllIIll1Ill1llIIlllIlI();
        if (this.lll1IllllIIlI1l1l1111I1IIl1II1 != null) {
            for (Box object2 : this.IIllI1Ill1llII111l111IlI) {
                object = new Vec3d((object2.minX + object2.maxX) * 0.5, object2.minY + 0.05, (object2.minZ + object2.maxZ) * 0.5);
                l1l1IIlI11l11I1l1l.II1Il11l111II11IIl(new Box(((Vec3d)object).subtract(0.05, 0.05, 0.05), ((Vec3d)object).add(0.05, 0.05, 0.05)), l1lII1IIl1lllll1II11l11IIl.lIll1Il1lll111l11l1I1llllI(n, 0.6f), 1.0f);
            }
        }
        for (BlockPos blockPos : this.lIl11II11Il1l1l11IlllIl1.keySet()) {
            l1l1IIlI11l11I1l1l.II1Il11l111II11IIl(AutoTrap.II1Il11l111II11IIl(blockPos, 0.9), l1lII1IIl1lllll1II11l11IIl.lIll1Il1lll111l11l1I1llllI(n, 0.45f), 1.0f);
        }
        if (this.IlIIlI11llIllII1IIll != null) {
            l1l1IIlI11l11I1l1l.II1Il11l111II11IIl(AutoTrap.II1Il11l111II11IIl(this.IlIIlI11llIllII1IIll, 0.96), n, 1.5f);
        }
        long tracers = System.currentTimeMillis();
        object = this.ll1IlI11IIlI1Il111l11.iterator();
        while (object.hasNext()) {
            l1IIl11lI l1IIl11lI2 = object.next();
            float f = (float)(tracers - l1IIl11lI2.time()) / 350.0f;
            if (f >= 1.0f) {
                object.remove();
                continue;
            }
            l1l1IIlI11l11I1l1l.II1Il11l111II11IIl(AutoTrap.II1Il11l111II11IIl(l1IIl11lI2.pos(), 0.5 + 0.5 * (double)f), l1lII1IIl1lllll1II11l11IIl.lIll1Il1lll111l11l1I1llllI(n, 1.0f - f), 1.5f);
        }
    }

    private void l11IIIl1ll1II1I1I(Render3DEvent lllIll11l1lll1III1llI11ll12) {
    }

    private static boolean II1Il11l111II11IIl(lIIl11l111lIIl1ll lIIl11l111lIIl1ll2, BlockState blockState) {
        return switch (lIIl11l111lIIl1ll2.ordinal()) {
            default -> throw new MatchException(null, null);
            case 0 -> blockState.isOf(Blocks.COBWEB);
            case 1 -> blockState.isOf(Blocks.POWDER_SNOW);
            case 2 -> blockState.getFluidState().isOf(Fluids.LAVA);
            case 3 -> blockState.isIn(BlockTags.FIRE);
            case 4 -> blockState.isIn(BlockTags.ANVIL);
            case 5 -> !blockState.getFluidState().isOf(Fluids.LAVA);
        };
    }

    private boolean I1lIIII1III1lIlIl1l(BlockPos blockPos) {
        double range;
        if (!this.protectSelf.isEnabled()) {
            return true;
        }
        double d2 = (double)blockPos.getX() + 0.5 - AutoTrap.GC.player.getX();
        return Math.hypot(d2, range = (double)blockPos.getZ() + 0.5 - AutoTrap.GC.player.getZ()) >= 3.0 || blockPos.getY() + 1 < AutoTrap.GC.player.getBlockY();
    }

    private boolean l1I1IlllIlI(l1lll11l1l l1lll11l1l2) {
        Object object;
        BlockPos blockPos = l1lll11l1l2.pos();
        if (!AutoTrap.GC.world.isInBuildLimit(blockPos) || !AutoTrap.GC.world.getWorldBorder().contains(blockPos)) {
            return false;
        }
        if (l1lll11l1l2.I1IIl111I1IIl1IIIllIIllll1() == lIIl11l111lIIl1ll.IlllIlll11lll) {
            return this.Animation(blockPos);
        }
        if (this.lIl11II11Il1l1l11IlllIl1.containsKey(blockPos)) {
            return false;
        }
        BlockState blockState = AutoTrap.GC.world.getBlockState(blockPos);
        switch (l1lll11l1l2.I1IIl111I1IIl1IIIllIIllll1().ordinal()) {
            case 3: {
                object = blockPos.down();
                if (blockState.isAir() && AutoTrap.GC.world.getBlockState((BlockPos)object).isSideSolidFullSquare(AutoTrap.GC.world, (BlockPos)object, Direction.UP)) break;
                return false;
            }
            case 2: {
                if (!(blockState.isAir() || blockState.isReplaceable() && blockState.getFluidState().isEmpty())) {
                    return false;
                }
                if (this.I1lIIII1III1lIlIl1l(blockPos)) break;
                return false;
            }
            default: {
                if (blockState.isReplaceable()) break;
                return false;
            }
        }
        if (this.protectSelf.isEnabled()) {
            object = AutoTrap.GC.player.getBoundingBox().stretch(AutoTrap.GC.player.getVelocity()).expand(0.2, 0.0, 0.2);
            return !((Box)object).intersects(new Box(blockPos));
        }
        return true;
    }

    private BlockHitResult II1Il11l111II11IIl(Vec3d vec3d, Rotation iII1I1III11II11llllIlII, double range, RaycastContext.FluidHandling fluidHandling) {
        Vec3d vec3d2 = vec3d.add(iII1I1III11II11llllIlII.Il1I1llIIIlIlIllllllIIIlI1().multiply(range));
        return AutoTrap.GC.world.raycast(new RaycastContext(vec3d, vec3d2, RaycastContext.ShapeType.OUTLINE, fluidHandling, AutoTrap.GC.player));
    }

    @EventTarget
    public void l1lll11l1l(IIIII1111111I11l1l1I1l1I1lI1l iIIII1111111I11l1l1I1l1I1lI1l) {
        Rotation iII1I1III11II11llllIlII;
        if (IllIlII1l1IIII11lllll1III1.lIIllII1ll() || AutoTrap.GC.interactionManager == null) {
            return;
        }
        int n = AutoTrap.GC.player.age;
        if (this.l1l1Il11l1lllI1IIlIlI1 != Integer.MIN_VALUE && n < this.l1l1Il11l1lllI1IIlIlI1) {
            this.reset();
        }
        if (this.l1l1Il11l1lllI1IIlIlI1 != n) {
            this.l1l1Il11l1lllI1IIlIlI1 = n;
            this.IllIl11l111Il11IlI1Il(n);
        }
        if ((iII1I1III11II11llllIlII = this.IlI1Illl111l) != null) {
            GA.II1Il11l111II11IIl(new lllllIIII1l1111IllI(iII1I1III11II11llllIlII, () -> GB.II1Il11l111II11IIl(GB.IIIl11IIII11llIIl111l(), iII1I1III11II11llllIlII), GB.IIIl11IIII11llIIl111l()), 10, this);
        }
    }

    private boolean II1Il11l111II11IIl(lIIl11l111lIIl1ll lIIl11l111lIIl1ll2, BlockPos blockPos, BlockState blockState) {
        if (blockState.isReplaceable()) {
            return false;
        }
        if (lIIl11l111lIIl1ll2 == lIIl11l111lIIl1ll.I11lIlII11lIIlIlIlIIl1lI && (CampfireBlock.canBeLit(blockState) || CandleBlock.canBeLit(blockState) || CandleCakeBlock.canBeLit(blockState))) {
            return false;
        }
        return lIIl11l111lIIl1ll2.IIIII1I1l || lIIIllIIIlIl1l1I1111lI1II11.II1Il11l111II11IIl(AutoTrap.GC.world, AutoTrap.GC.player, blockPos, blockState);
    }

    private boolean II1Il11l111II11IIl(lIIl11l111lIIl1ll lIIl11l111lIIl1ll2) {
        if (AutoTrap.II1Il11l111II11IIl(lIIl11l111lIIl1ll2, AutoTrap.GC.player.getOffHandStack()) || AutoTrap.II1Il11l111II11IIl(lIIl11l111lIIl1ll2, AutoTrap.GC.player.getMainHandStack())) {
            return true;
        }
        return this.l1I1IlllIlI(lIIl11l111lIIl1ll2) != -1;
    }

    private List<Box> II1Il11l111II11IIl(Vec3d vec3d, int n) {
        ArrayList<Box> arrayList = new ArrayList<Box>(n + 1);
        Box box = this.lll1IllllIIlI1l1l1111I1IIl1II1.getBoundingBox();
        arrayList.add(box);
        double range = vec3d.x;
        double d2 = this.lll1IllllIIlI1l1l1111I1IIl1II1.isOnGround() && vec3d.y <= 0.0 ? -0.0784 : vec3d.y;
        double d3 = vec3d.z;
        for (int i = 0; i < n; ++i) {
            boolean bl;
            Vec3d vec3d2 = new Vec3d(range, d2, d3);
            Vec3d vec3d3 = Entity.adjustMovementForCollisions(this.lll1IllllIIlI1l1l1111I1IIl1II1, vec3d2, box, AutoTrap.GC.world, List.of());
            boolean bl2 = d2 < 0.0 && vec3d3.y > d2 + 1.0E-4;
            boolean bl3 = bl = d2 > 0.0 && vec3d3.y < d2 - 1.0E-4;
            if (Math.abs(vec3d3.x - range) > 1.0E-4) {
                range = 0.0;
            }
            if (Math.abs(vec3d3.z - d3) > 1.0E-4) {
                d3 = 0.0;
            }
            box = box.offset(vec3d3);
            arrayList.add(box);
            d2 = bl2 ? -0.0784 : ((bl ? 0.0 : d2) - 0.08) * 0.98;
        }
        return arrayList;
    }

    private static Box II1Il11l111II11IIl(BlockPos blockPos, double range) {
        double d2 = 0.5 * MathHelper.clamp(range, 0.05, 1.0);
        Vec3d vec3d = Vec3d.ofCenter(blockPos);
        return new Box(vec3d.subtract(d2, d2, d2), vec3d.add(d2, d2, d2));
    }

    private lIIl11l111lIIl1ll lIIII11IlI1IllI1Ill111() {
        if (this.I1lIII1l111I1I.isEnabled() && this.II1Il11l111II11IIl(lIIl11l111lIIl1ll.IlI1l1llIll1l)) {
            return lIIl11l111lIIl1ll.IlI1l1llIll1l;
        }
        if (this.lIll1l11lIll1I11.isEnabled() && this.II1Il11l111II11IIl(lIIl11l111lIIl1ll.l11III1Ill111)) {
            return lIIl11l111lIIl1ll.l11III1Ill111;
        }
        return null;
    }

    private boolean II1Il11l111II11IIl(BlockPos blockPos, BlockPos blockPos2) {
        for (int i = blockPos.getY(); i < blockPos2.getY(); ++i) {
            if (FallingBlock.canFallThrough(AutoTrap.GC.world.getBlockState(new BlockPos(blockPos.getX(), i, blockPos.getZ())))) continue;
            return false;
        }
        return true;
    }

    private void II1Il11l111II11IIl(Set<BlockPos> set, Box box) {
        boolean bl;
        List<BlockPos> list = this.MojangApi(box);
        boolean bl2 = this.layout.lI1IlIl1I11II111l11l(1);
        boolean bl3 = list.stream().anyMatch(this::MojangApi);
        boolean bl4 = bl = !bl2 || list.stream().map(BlockPos::up).anyMatch(this::MojangApi);
        if (!bl3) {
            set.addAll(list);
        }
        if (!bl) {
            for (BlockPos blockPos : list) {
                set.add(blockPos.up());
            }
        }
    }

    private void EventSetScreen(int n) {
        IllI1l1l1 illI1l1l1;
        while ((illI1l1l1 = this.lI1IIl1IIl1l11.poll()) != null) {
            I1lIIII1III1lIlIl1l i1lIIII1III1lIlIl1l = this.lIl11II11Il1l1l11IlllIl1.remove(illI1l1l1.pos());
            if (i1lIIII1III1lIlIl1l == null) continue;
            long tracers = illI1l1l1.pos().asLong();
            if (!AutoTrap.II1Il11l111II11IIl(i1lIIII1III1lIlIl1l.I1IIl111I1IIl1IIIllIIllll1(), illI1l1l1.state())) {
                this.III11IlI1IIII1IIIIl1l1I1Il.PlayerTickEvent(tracers);
                continue;
            }
            this.III11IlI1IIII1IIIIl1l1I1Il.ll1IlIIl1l1lI11lI111l(tracers);
            if (i1lIIII1III1lIlIl1l.I1IIl111I1IIl1IIIllIIllll1() == lIIl11l111lIIl1ll.lIII1II11I1111lII) {
                this.I1llII1llIII1l.put(illI1l1l1.pos(), n);
            }
            if (i1lIIII1III1lIlIl1l.I1IIl111I1IIl1IIIllIIllll1().IIIIIllIl1Il) {
                this.lll1lIl11l();
            }
            if (!this.render.isEnabled() || i1lIIII1III1lIlIl1l.I1IIl111I1IIl1IIIllIIllll1() == lIIl11l111lIIl1ll.IlllIlll11lll) continue;
            this.ll1IlI11IIlI1Il111l11.add(new l1IIl11lI(illI1l1l1.pos(), System.currentTimeMillis()));
        }
    }

    private l1I1IlllIlI II1Il11l111II11IIl(l1lll11l1l l1lll11l1l2) {
        if (!this.II1Il11l111II11IIl(l1lll11l1l2.I1IIl111I1IIl1IIIllIIllll1()) || !this.l1I1IlllIlI(l1lll11l1l2)) {
            return null;
        }
        if (l1lll11l1l2.I1IIl111I1IIl1IIIllIIllll1() == lIIl11l111lIIl1ll.IlllIlll11lll) {
            return this.l1IIl11lI(l1lll11l1l2.pos());
        }
        BlockPos blockPos = l1lll11l1l2.pos();
        Vec3d vec3d = AutoTrap.GC.player.getEyePos();
        double range = this.II1I11l1I1111IIIlll11Il1l();
        Rotation iII1I1III11II11llllIlII = GA.I1IllIIlI1lI1111IllI();
        l1I1IlllIlI l1I1IlllIlI2 = null;
        double d2 = Double.MAX_VALUE;
        for (Direction direction : Direction.values()) {
            VoxelShape voxelShape;
            BlockPos blockPos2 = blockPos.offset(direction);
            BlockState blockState = AutoTrap.GC.world.getBlockState(blockPos2);
            if (!this.II1Il11l111II11IIl(l1lll11l1l2.I1IIl111I1IIl1IIIllIIllll1(), blockPos2, blockState) || (voxelShape = blockState.getOutlineShape(AutoTrap.GC.world, blockPos2)).isEmpty()) continue;
            Direction direction2 = direction.getOpposite();
            for (Box box : voxelShape.getBoundingBoxes()) {
                Box box2 = box.offset(blockPos2);
                for (double d3 : l1lll1l1l1l1I) {
                    for (double d4 : l1lll1l1l1l1I) {
                        Rotation iII1I1III11II11llllIlII2;
                        BlockHitResult blockHitResult;
                        Vec3d vec3d2 = this.II1Il11l111II11IIl(box2, direction2, d3, d4);
                        if (vec3d.squaredDistanceTo(vec3d2) > range * range || (blockHitResult = this.II1Il11l111II11IIl(vec3d, iII1I1III11II11llllIlII2 = I1I111ll.lI1lIIlIIll1(vec3d2), range, RaycastContext.FluidHandling.NONE)).getType() != HitResult.Type.BLOCK || blockHitResult.isInsideBlock() || !blockHitResult.getBlockPos().equals(blockPos2) || blockHitResult.getSide() != direction2) continue;
                        double d5 = (double)iII1I1III11II11llllIlII.CosmeticsConfig(iII1I1III11II11llllIlII2).lll1lI1llll1IIllIIIII1lll() + vec3d.distanceTo(vec3d2) * 2.0 + (double)(direction == Direction.DOWN ? 0 : 3) + (Math.abs(d3 - 0.5) + Math.abs(d4 - 0.5)) * 6.0;
                        if (!(d5 < d2)) continue;
                        d2 = d5;
                        l1I1IlllIlI2 = new l1I1IlllIlI(iII1I1III11II11llllIlII2);
                    }
                }
            }
        }
        return l1I1IlllIlI2;
    }

    private static double MojangApi(Vec3d vec3d) {
        return Math.hypot(vec3d.x, vec3d.z);
    }

    private void reset() {
        this.I1l1lIlII1l1();
        this.lllII1llll111I1111lI1I = List.of();
        this.lIl11II11Il1l1l11IlllIl1.clear();
        this.I1llII1llIII1l.clear();
        this.IIII1IIIl1IIll11l1I1lII = false;
        this.lI1IIl1IIl1l11.clear();
        this.ll1IlI11IIlI1Il111l11.clear();
        this.III11IlI1IIII1IIIIl1l1I1Il.clear();
        l1lII1IllIII.I1lIIII1III1lIlIl1l(AutoTrap.class);
        this.lll1l1l1lIl11IllIlIl1lII11l = null;
        this.IlIIlI11llIllII1IIll = null;
        this.IlI1Illl111l = null;
        this.l1l1Il11l1lllI1IIlIlI1 = Integer.MIN_VALUE;
        this.IIIII1llIlllIl1IllII1lIlIlIl = Integer.MIN_VALUE;
        this.IIlII1lIl1ll1IIIlI = -1073741824;
        this.lllIIIlllIIIllIl1IIlIII1 = -1073741824;
    }

    private int l111ll1lI1IlI() {
        if (this.predict.lI1IlIl1I11II111l11l(3)) {
            return 0;
        }
        return MathHelper.clamp(Math.round(this.predictTicks.IlIIl1IIl1IlI1IIl1Il1()) + Math.round((float)this.Il111l11l1() / 50.0f), 0, 15);
    }

    private void I1l1lIlII1l1() {
        this.lll1IllllIIlI1l1l1111I1IIl1II1 = null;
        this.II1IIl1Illl111lIIl1lI1I1lI.clear();
        this.llIlI1II11I1IlIIlI = List.of();
        this.IIllI1Ill1llII111l111IlI = List.of();
    }

    private boolean lII1lI1lII1l11IIllIllII() {
        return !this.activation.lI1IlIl1I11II111l11l(1) || IllIlII1l1IIII11lllll1III1.IllI1l1l1(this.bind);
    }

    private Vec3d lIlI1Il11() {
        if (this.II1IIl1Illl111lIIl1lI1I1lI.size() < 2) {
            return Vec3d.ZERO;
        }
        Vec3d[] vec3dArray = this.II1IIl1Illl111lIIl1lI1I1lI.toArray(new Vec3d[0]);
        double range = 0.0;
        double d2 = 0.0;
        double d3 = 0.0;
        for (int i = 1; i < vec3dArray.length; ++i) {
            double d4 = i;
            range += (vec3dArray[i].x - vec3dArray[i - 1].x) * d4;
            d2 += (vec3dArray[i].z - vec3dArray[i - 1].z) * d4;
            d3 += d4;
        }
        range /= d3;
        d2 /= d3;
        double d5 = vec3dArray[vec3dArray.length - 1].y - vec3dArray[vec3dArray.length - 2].y;
        if (Math.hypot(range, d2) < 0.03) {
            range = 0.0;
            d2 = 0.0;
        }
        return new Vec3d(range, d5, d2);
    }

    @EventTarget
    public void onPlayerInput(PlayerInputEvent ll1IIl11II2) {
        if (this.IlI1Illl111l != null && AutoTrap.GC.player != null) {
            ll1ll1l11l1lllIIIIl1.II1Il11l111II11IIl(ll1IIl11II2, GA.I1IIIII1IIlIIllIlI1I1l1l1lIII().I1lIlI1lI11I1lIIII(), AutoTrap.GC.player.getYaw());
        }
    }

    private void IllIl11l111Il11IlI1Il(int n) {
        PlayerEntity playerEntity;
        this.lll1l1l1lIl11IllIlIl1lII11l = null;
        this.IlIIlI11llIllII1IIll = null;
        this.IlI1Illl111l = null;
        this.EventSetScreen(n);
        this.III11IlI1IIII1IIIIl1l1I1Il.FriendPreferences(n);
        this.lllIl11lIl1l1l1l1(n);
        this.IIII1IIIl1IIll11l1I1lII = !this.lIl11II11Il1l1l11IlllIl1.isEmpty();
        this.I1llII1llIII1l.keySet().removeIf(blockPos -> !this.Animation((BlockPos)blockPos));
        if (!this.lIllIIll11IlI1l1II111I()) {
            l1lII1IllIII.I1lIIII1III1lIlIl1l(AutoTrap.class);
            this.I1l1lIlII1l1();
            this.lllII1llll111I1111lI1I = List.of();
            return;
        }
        PlayerEntity playerEntity2 = playerEntity = this.lII1lI1lII1l11IIllIllII() ? this.ll1lllI1lIIIlI1Il11lI1llII11I() : null;
        if (playerEntity != this.lll1IllllIIlI1l1l1111I1IIl1II1) {
            this.II1IIl1Illl111lIIl1lI1I1lI.clear();
        }
        this.lll1IllllIIlI1l1l1111I1IIl1II1 = playerEntity;
        if (this.lll1IllllIIlI1l1l1111I1IIl1II1 == null) {
            this.I1l1lIlII1l1();
        } else {
            this.II1IIl1Illl111lIIl1lI1I1lI.addLast(this.lll1IllllIIlI1l1l1111I1IIl1II1.getEntityPos());
            while (this.II1IIl1Illl111lIIl1lI1I1lI.size() > 4) {
                this.II1IIl1Illl111lIIl1lI1I1lI.removeFirst();
            }
            this.l1l1lII1lllllI1llIll1l();
        }
        this.lllII1llll111I1111lI1I = this.lllll1l1IlIIIIIIIlIlII11(n);
        this.ll111llII1II1();
        if (this.lllII1llll111I1111lI1I.isEmpty() || (float)(n - this.IIlII1lIl1ll1IIIlI) <= this.delay.IlIIl1IIl1IlI1IIl1Il1()) {
            return;
        }
        this.lll1l1l1lIl11IllIlIl1lII11l = this.II1l1II1Illl1IIlI1ll1l1II1();
        if (this.lll1l1l1lIl11IllIlIl1lII11l != null && this.lll1l1l1lIl11IllIlIl1lII11l.IIl1IIl11Illl1Il1().I1IIl111I1IIl1IIIllIIllll1().IIIII1I1l) {
            this.IlIIlI11llIllII1IIll = this.lll1l1l1lIl11IllIlIl1lII11l.IIl1IIl11Illl1Il1().pos();
            this.IlI1Illl111l = GA.I1IllIIlI1lI1111IllI();
            return;
        }
        if (this.lll1l1l1lIl11IllIlIl1lII11l != null && this.lll1l1l1lIl11IllIlIl1lII11l.IIl1IIl11Illl1Il1().I1IIl111I1IIl1IIIllIIllll1().IIIIIllIl1Il && this.layout.lI1IlIl1I11II111l11l(0)) {
            return;
        }
        BlockPos blockPos2 = this.lll1l1l1lIl11IllIlIl1lII11l == null ? null : this.lll1l1l1lIl11IllIlIl1lII11l.IIl1IIl11Illl1Il1().pos();
        for (l1lll11l1l l1lll11l1l2 : this.lllII1llll111I1111lI1I) {
            l1I1IlllIlI l1I1IlllIlI2;
            if (l1lll11l1l2.pos().equals(blockPos2) || (l1I1IlllIlI2 = this.II1Il11l111II11IIl(l1lll11l1l2)) == null) continue;
            this.IlIIlI11llIllII1IIll = l1lll11l1l2.pos();
            this.IlI1Illl111l = l1I1IlllIlI2.rotation();
            return;
        }
    }

    private int l1I1IlllIlI(lIIl11l111lIIl1ll lIIl11l111lIIl1ll2) {
        for (int i = 0; i < 9; ++i) {
            if (!AutoTrap.II1Il11l111II11IIl(lIIl11l111lIIl1ll2, AutoTrap.GC.player.getInventory().getStack(i))) continue;
            return i;
        }
        return -1;
    }

    private PlayerEntity ll1lllI1lIIIlI1Il11lI1llII11I() {
        double range = (double)this.range.IlIIl1IIl1IlI1IIl1Il1() + 2.0;
        LivingEntity livingEntity = Aura.lIII11IlIIIlIIl1llllI11I.IlIIl11I1lllI1I1lI();
        PlayerEntity playerEntity = null;
        double d2 = Double.MAX_VALUE;
        for (PlayerEntity playerEntity2 : AutoTrap.GC.world.getPlayers()) {
            double d3;
            if (!this.I1l11IIlIIIll1l1lI1II(playerEntity2) || (d3 = (double)AutoTrap.GC.player.distanceTo(playerEntity2)) > range) continue;
            double d4 = d3 - (double)(playerEntity2 == livingEntity ? 100 : 0);
            double d5 = playerEntity2 == this.lll1IllllIIlI1l1l1111I1IIl1II1 ? 0.5 : 0.0;
            double d6 = d4 - d5;
            if (!(d6 < d2)) continue;
            d2 = d6;
            playerEntity = playerEntity2;
        }
        return playerEntity;
    }

    private int Il111l11l1() {
        if (GC.getNetworkHandler() == null) {
            return 0;
        }
        PlayerListEntry playerListEntry = GC.getNetworkHandler().getPlayerListEntry(AutoTrap.GC.player.getUuid());
        return playerListEntry == null ? 0 : Math.max(0, playerListEntry.getLatency());
    }

    @Override
    public void onEnable() {
        if (__avt == 23070) {
            this.reset();
            super.onEnable();
            return;
        }
        throw new IllegalStateException();
    }

    private void lllIl11lIl1l1l1l1(int n) {
        Iterator<Map.Entry<BlockPos, I1lIIII1III1lIlIl1l>> iterator2 = this.lIl11II11Il1l1l11IlllIl1.entrySet().iterator();
        while (iterator2.hasNext()) {
            Map.Entry<BlockPos, I1lIIII1III1lIlIl1l> entry = iterator2.next();
            if (entry.getValue().III1II1llIll1IlIIlIll11I11() >= n) continue;
            if (entry.getValue().I1IIl111I1IIl1IIIllIIllll1() == lIIl11l111lIIl1ll.lIII1II11I1111lII && this.Animation(entry.getKey())) {
                this.I1llII1llIII1l.put(entry.getKey(), n);
            }
            iterator2.remove();
        }
    }

    public static final class II1Il11l111II11IIl
    {
        private final l1lll11l1l lIII1lllll11l1IIlIl;
        private final BlockHitResult l11IlI1I1lIII;
        private static final int __avt = 23070;

        public l1lll11l1l IIl1IIl11Illl1Il1() {
            return this.lIII1lllll11l1IIlIl;
        }

        private static int __aetherealVaultGate() {
            return 23070;
        }

        private II1Il11l111II11IIl(l1lll11l1l l1lll11l1l2, BlockHitResult blockHitResult) {
            this.lIII1lllll11l1IIlIl = l1lll11l1l2;
            this.l11IlI1I1lIII = blockHitResult;
        }

        public BlockHitResult l11l1IllIII11l1l() {
            return this.l11IlI1I1lIII;
        }
    }

    public static final class l1lll11l1l
    {
        private final lIIl11l111lIIl1ll IIIl11I1lI1l1ll;
        private final BlockPos lI11lI1lIllIIllI11lI111I111IlI;
        private static final int __avt = 23070;

        public BlockPos pos() {
            return this.lI11lI1lIllIIllI11lI111I111IlI;
        }

        public lIIl11l111lIIl1ll I1IIl111I1IIl1IIIllIIllll1() {
            return this.IIIl11I1lI1l1ll;
        }

        private l1lll11l1l(lIIl11l111lIIl1ll lIIl11l111lIIl1ll2, BlockPos blockPos) {
            this.IIIl11I1lI1l1ll = lIIl11l111lIIl1ll2;
            this.lI11lI1lIllIIllI11lI111I111IlI = blockPos;
        }

        private static int __aetherealVaultGate() {
            return 23070;
        }
    }

    public static final class lIIl11l111lIIl1ll
    extends Enum<lIIl11l111lIIl1ll> {
        public static final /* enum */ lIIl11l111lIIl1ll IlI1l1llIll1l;
        public static final /* enum */ lIIl11l111lIIl1ll l11III1Ill111;
        public static final /* enum */ lIIl11l111lIIl1ll lIII1II11I1111lII;
        public static final /* enum */ lIIl11l111lIIl1ll I11lIlII11lIIlIlIlIIl1lI;
        public static final /* enum */ lIIl11l111lIIl1ll II1lIl1111II;
        public static final /* enum */ lIIl11l111lIIl1ll IlllIlll11lll;
        private final boolean IIIIIllIl1Il;
        private final boolean IIIII1I1l;
        private static final /* synthetic */ lIIl11l111lIIl1ll[] lll1l11l11IllIIIIII;
        private static final int __avt = 23070;

        public static lIIl11l111lIIl1ll[] values() {
            if (__avt == 23070) {
                return (lIIl11l111lIIl1ll[])lll1l11l11IllIIIIII.clone();
            }
            throw new IllegalStateException();
        }

        static {
            __avt = lIIl11l111lIIl1ll.__aetherealVaultGate();
            IlI1l1llIll1l = new lIIl11l111lIIl1ll(true, false);
            l11III1Ill111 = new lIIl11l111lIIl1ll(true, false);
            lIII1II11I1111lII = new lIIl11l111lIIl1ll(false, true);
            I11lIlII11lIIlIlIlIIl1lI = new lIIl11l111lIIl1ll(false, false);
            II1lIl1111II = new lIIl11l111lIIl1ll(false, false);
            IlllIlll11lll = new lIIl11l111lIIl1ll(false, true);
            lll1l11l11IllIIIIII = lIIl11l111lIIl1ll.IlIllIll1llII1IlI1l11();
        }

        private lIIl11l111lIIl1ll(boolean bl, boolean bl2) {
            this.IIIIIllIl1Il = bl;
            this.IIIII1I1l = bl2;
        }

        private static /* synthetic */ lIIl11l111lIIl1ll[] IlIllIll1llII1IlI1l11() {
            return new lIIl11l111lIIl1ll[]{IlI1l1llIll1l, l11III1Ill111, lIII1II11I1111lII, I11lIlII11lIIlIlIlIIl1lI, II1lIl1111II, IlllIlll11lll};
        }

        private static int __aetherealVaultGate() {
            return 23070;
        }

        public static lIIl11l111lIIl1ll valueOf(String string) {
            if (__avt == 23070) {
                return Enum.valueOf(lIIl11l111lIIl1ll.class, string);
            }
            throw new IllegalStateException();
        }
    }

    public static final class I1lIIII1III1lIlIl1l
    {
        private final lIIl11l111lIIl1ll III11IlllIll;
        private final int I1llIII1l1lI1lII11Il;
        private static final int __avt = 23070;

        private static int __aetherealVaultGate() {
            return 23070;
        }

        public lIIl11l111lIIl1ll I1IIl111I1IIl1IIIllIIllll1() {
            return this.III11IlllIll;
        }

        public int III1II1llIll1IlIIlIll11I11() {
            return this.I1llIII1l1lI1lII11Il;
        }

        private I1lIIII1III1lIlIl1l(lIIl11l111lIIl1ll lIIl11l111lIIl1ll2, int n) {
            this.III11IlllIll = lIIl11l111lIIl1ll2;
            this.I1llIII1l1lI1lII11Il = n;
        }
    }

    public static final class IllI1l1l1
    {
        private final BlockPos lII1I1II1ll1I1l;
        private final BlockState I11IlI111IlllI11lI;
        private static final int __avt = 23070;

        private static int __aetherealVaultGate() {
            return 23070;
        }

        public BlockState state() {
            return this.I11IlI111IlllI11lI;
        }

        public BlockPos pos() {
            return this.lII1I1II1ll1I1l;
        }

        private IllI1l1l1(BlockPos blockPos, BlockState blockState) {
            this.lII1I1II1ll1I1l = blockPos;
            this.I11IlI111IlllI11lI = blockState;
        }
    }

    public static final class l1IIl11lI
    {
        private final BlockPos lI111IIl1Il1l11I1;
        private final long ll11l1I1lI1I;
        private static final int __avt = 23070;

        private l1IIl11lI(BlockPos blockPos, long tracers) {
            this.lI111IIl1Il1l11I1 = blockPos;
            this.ll11l1I1lI1I = tracers;
        }

        public BlockPos pos() {
            return this.lI111IIl1Il1l11I1;
        }

        public long time() {
            return this.ll11l1I1lI1I;
        }

        private static int __aetherealVaultGate() {
            return 23070;
        }
    }

    public static final class l1I1IlllIlI
    {
        private final Rotation lll1111Il111lII1;
        private static final int __avt = 23070;

        private l1I1IlllIlI(Rotation iII1I1III11II11llllIlII) {
            this.lll1111Il111lII1 = iII1I1III11II11llllIlII;
        }

        public Rotation rotation() {
            return this.lll1111Il111lII1;
        }

        private static int __aetherealVaultGate() {
            return 23070;
        }

        public final int rotation_R1() {
            return 0;
        }
    }
}

