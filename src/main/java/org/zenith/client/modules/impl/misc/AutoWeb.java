/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  project.weye.metadata.Allow2Generation
 *  project.weye.metadata.Allow2Generation$GenerationLevel
 */
package org.zenith.client.modules.impl.misc;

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
import java.util.concurrent.ThreadLocalRandom;
import net.minecraft.block.BlockState;
import net.minecraft.block.Blocks;
import net.minecraft.client.network.PlayerListEntry;
import net.minecraft.entity.Entity;
import net.minecraft.entity.LivingEntity;
import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.item.Item;
import net.minecraft.item.ItemStack;
import net.minecraft.item.Items;
import net.minecraft.network.packet.Packet;
import net.minecraft.network.packet.c2s.play.HandSwingC2SPacket;
import net.minecraft.network.packet.s2c.play.BlockUpdateS2CPacket;
import net.minecraft.network.packet.s2c.play.ChunkDeltaUpdateS2CPacket;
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
import org.zenith.Il1Il1llIIl1lIlII11l11ll;
import org.zenith.NumberSetting;
import org.zenith.KeybindSetting;
import org.zenith.IllIlII1l1IIII11lllll1III1;
import org.zenith.Module;
import org.zenith.client.modules.impl.combat.AntiBot;
import org.zenith.client.modules.impl.combat.Aura;
import org.zenith.client.modules.impl.combat.AutoTrap;
import org.zenith.client.modules.impl.combat.CrystalAura;
import org.zenith.client.modules.impl.misc.FreeCam;
import org.zenith.l1IlI1lll;
import org.zenith.l1l1IIlI11l11I1l1l;
import org.zenith.l1lII1IIl1lllll1II11l11IIl;
import org.zenith.l1lII1IllIII;
import org.zenith.BooleanSetting;
import org.zenith.PlayerInputEvent;
import org.zenith.ll1ll1l11l1lllIIIIl1;
import org.zenith.PacketEvent;
import org.zenith.ModeSetting;
import org.zenith.Render3DEvent;
import org.zenith.lllllIIII1l1111IllI;
import project.weye.metadata.Allow2Generation;

@ModuleInfo(name="AutoWeb", description="module.autoweb.description", category=ModuleCategory.MISC)
@Allow2Generation(level=Allow2Generation.GenerationLevel.FAST)
public final class AutoWeb
extends Module {
    public static final AutoWeb lllIl11l1111lIllIIIIllIIII11ll;
    private static final double[] llI11Il1IlII1IIlll11I;
    private static final double II1lIIl1II11III1Ill1I11I = 0.03;
    private static final int I11I1llIIllI1Il1lIl1lIl = 4;
    private static final int ll111llIl1IIl11llI = 10;
    private static final long lII1lI1I111IllIIIl1 = 350L;
    private final NumberSetting distance = new NumberSetting("module.autoWeb.distance", 4.5f, 2.0f, 6.0f, 0.1f, "module.autoWeb.distance.desc", "b");
    private final ModeSetting mode = new ModeSetting("module.autoWeb.mode", "module.autoWeb.mode.desc", "module.autoWeb.modeSingle", "module.autoWeb.modeDouble", "module.autoWeb.modeMulti");
    private final NumberSetting multiDelay = new NumberSetting("module.autoWeb.multiDelay", 1.0f, 0.0f, 10.0f, 1.0f, "module.autoWeb.multiDelay.desc", "t", () -> this.mode.lI1IlIl1I11II111l11l(2));
    private final ModeSetting activation = new ModeSetting("module.autoWeb.activation", "module.autoWeb.activation.desc", "module.autoWeb.activationAlways", "module.autoWeb.activationBind");
    private final KeybindSetting bind = new KeybindSetting("module.autoWeb.bind", "module.autoWeb.bind.desc", -1, () -> this.activation.lI1IlIl1I11II111l11l(1));
    private final ModeSetting predict = new ModeSetting("module.autoWeb.predict", "module.autoWeb.predict.desc", "module.autoWeb.predictTrajectory", "module.autoWeb.predictZone", "module.autoWeb.predictLook", "module.autoWeb.predictOff");
    private final NumberSetting predictTicks = new NumberSetting("module.autoWeb.predictTicks", 2.0f, 0.0f, 10.0f, 1.0f, "module.autoWeb.predictTicks.desc", "t", () -> !this.predict.lI1IlIl1I11II111l11l(3));
    private final NumberSetting zoneSpread = new NumberSetting("module.autoWeb.zoneSpread", 40.0f, 10.0f, 90.0f, 5.0f, "module.autoWeb.zoneSpread.desc", "\u00b0", () -> this.predict.lI1IlIl1I11II111l11l(1));
    private final ModeSetting swap = new ModeSetting("module.autoWeb.swap", "module.autoWeb.swap.desc", "module.autoWeb.swapHotbar", "module.autoWeb.swapInventory");
    private final BooleanSetting useRotation = new BooleanSetting("module.autoWeb.useRotation", "module.autoWeb.useRotation.desc", true);
    private final NumberSetting spread = new NumberSetting("module.autoWeb.spread", 0.15f, 0.0f, 0.35f, 0.01f, "module.autoWeb.spread.desc", "b");
    private final BooleanSetting protectSelf = new BooleanSetting("module.autoWeb.protectSelf", "module.autoWeb.protectSelf.desc", true);
    private final BooleanSetting pauseOnUse = new BooleanSetting("module.autoWeb.pauseOnUse", "module.autoWeb.pauseOnUse.desc", true);
    private final BooleanSetting onlyOnGround = new BooleanSetting("module.autoWeb.onlyOnGround", "module.autoWeb.onlyOnGround.desc", false);
    private final BooleanSetting hideSwing = new BooleanSetting("module.autoWeb.hideSwing", "module.autoWeb.hideSwing.desc", false);
    private final BooleanSetting render = new BooleanSetting("module.autoWeb.render", "module.autoWeb.render.desc", true);
    private final Map<BlockPos, Integer> Ill1IIlI1lI1II11ll111111l = new HashMap<BlockPos, Integer>();
    private final Queue<l1I1IlllIlI> II11111I1l1111lI1IllIlIl11l = new ConcurrentLinkedQueue<l1I1IlllIlI>();
    private volatile boolean IIII1IIIl1IIll11l1I1lII;
    private final ArrayDeque<Vec3d> ll1IlI1l1II = new ArrayDeque();
    private final List<l1lll11l1l> I1I1IlIlI1Il1Illl11lI1lI1IllI = new ArrayList<l1lll11l1l>();
    private final Il1Il1llIIl1lIlII11l11ll l11l1l11111I1l1I111IIl1111 = new Il1Il1llIIl1lIlII11l11ll();
    private PlayerEntity lll1IllllIIlI1l1l1111I1IIl1II1;
    private List<Box> IIllI1Ill1llII111l111IlI = List.of();
    private List<BlockPos> lllII1llll111I1111lI1I = List.of();
    private Set<BlockPos> l1l11l111l1l111l1l1lIl111IIlI1 = Set.of();
    private II1Il11l111II11IIl I1IIlIlIIl1I;
    private int l1l1Il11l1lllI1IIlIlI1 = Integer.MIN_VALUE;
    private int IIIII1llIlllIl1IllII1lIlIlIl = Integer.MIN_VALUE;
    private int IIlII1lIl1ll1IIIlI = -1073741824;
    private static final int __avt = 23070;

    @EventTarget
    public void IllI1l1l1(l1IlI1lll l1IlI1lll2) {
        Object object;
        if (l1IlI1lll2.isCancelled() || AutoWeb.GC.player == null || AutoWeb.GC.world == null || AutoWeb.GC.interactionManager == null) {
            return;
        }
        int n = AutoWeb.GC.player.age;
        if (this.IIIII1llIlllIl1IllII1lIlIlIl == n || this.l1l1Il11l1lllI1IIlIlI1 != n || this.lllII1llll111I1111lI1I.isEmpty()) {
            return;
        }
        if (!this.IllIlll1II11l1I1l(n)) {
            return;
        }
        this.IIIII1llIlllIl1IllII1lIlIlIl = n;
        Rotation iII1I1III11II11llllIlII = GA.I1IIIII1IIlIIllIlI1I1l1l1lIII();
        BlockHitResult blockHitResult = this.SkullItemFilter(iII1I1III11II11llllIlII);
        boolean bl = this.useRotation.isEnabled();
        if (blockHitResult == null) {
            object = GA.I1IllIIlI1lI1111IllI();
            blockHitResult = object == null ? null : this.SkullItemFilter((Rotation)object);
            bl = false;
        }
        if (blockHitResult == null) {
            return;
        }
        object = this.IllI1l1l1(blockHitResult);
        this.IIII1IIIl1IIll11l1I1lII = true;
        if (!this.II1Il11l111II11IIl(blockHitResult, (BlockPos)object, n, bl)) {
            return;
        }
        this.Ill1IIlI1lI1II11ll111111l.put((BlockPos)object, n + this.IIIlIIl1I11lI1Illllllll1lI());
        this.IIlII1lIl1ll1IIIlI = n;
        if (this.I1IIlIlIIl1I != null && this.I1IIlIlIIl1I.pos().equals(object)) {
            this.I1IIlIlIIl1I = null;
        }
    }

    private II1Il11l111II11IIl IIlIlll11I1III1IIlIl111111ll(BlockPos blockPos) {
        if (!this.CloudSocial(blockPos)) {
            return null;
        }
        Vec3d vec3d = AutoWeb.GC.player.getEyePos();
        double range = this.II1I11l1I1111IIIlll11Il1l();
        Rotation iII1I1III11II11llllIlII = GA.I1IllIIlI1lI1111IllI();
        IllI1l1l1 illI1l1l1 = null;
        double d2 = Double.MAX_VALUE;
        for (Direction direction : Direction.values()) {
            VoxelShape voxelShape;
            BlockState blockState;
            BlockPos blockPos2 = blockPos.offset(direction);
            if (!this.l1lll11l1l(blockPos2, blockState = AutoWeb.GC.world.getBlockState(blockPos2)) || (voxelShape = blockState.getOutlineShape(AutoWeb.GC.world, blockPos2)).isEmpty()) continue;
            Direction direction2 = direction.getOpposite();
            for (Box box : voxelShape.getBoundingBoxes()) {
                Box box2 = box.offset(blockPos2);
                for (double d3 : llI11Il1IlII1IIlll11I) {
                    for (double d4 : llI11Il1IlII1IIlll11I) {
                        Rotation iII1I1III11II11llllIlII2;
                        Vec3d vec3d2 = this.II1Il11l111II11IIl(box2, direction2, d3, d4);
                        if (vec3d.squaredDistanceTo(vec3d2) > range * range || !this.II1Il11l111II11IIl(vec3d, iII1I1III11II11llllIlII2 = I1I111ll.lI1lIIlIIll1(vec3d2), range, blockPos2, direction2)) continue;
                        double d5 = (double)iII1I1III11II11llllIlII.CosmeticsConfig(iII1I1III11II11llllIlII2).lll1lI1llll1IIllIIIII1lll() + vec3d.distanceTo(vec3d2) * 2.0 + (double)(direction == Direction.DOWN ? 0 : 3) + (Math.abs(d3 - 0.5) + Math.abs(d4 - 0.5)) * 6.0;
                        if (!(d5 < d2)) continue;
                        d2 = d5;
                        illI1l1l1 = new IllI1l1l1(box2, direction2, blockPos2, d3, d4, iII1I1III11II11llllIlII2);
                    }
                }
            }
        }
        if (illI1l1l1 == null) {
            return null;
        }
        return new II1Il11l111II11IIl(blockPos, illI1l1l1.lIl1l1lI1llllIlIlIlll1(), illI1l1l1.l1llIlI1IlI1I111Ill1111(), this.II1Il11l111II11IIl(illI1l1l1, vec3d, range));
    }

    @EventTarget
    public void onRender3D(Render3DEvent lllIll11l1lll1III1llI11ll12) {
        if (!this.render.isEnabled() || AutoWeb.GC.player == null) {
            this.I1I1IlIlI1Il1Illl11lI1lI1IllI.clear();
            return;
        }
        int n = Gy.MojangApi().getClientColor(0).II11IllIIll1Ill1llIIlllIlI();
        if (this.lll1IllllIIlI1l1l1111I1IIl1II1 != null) {
            for (Box object : this.IIllI1Ill1llII111l111IlI) {
                Vec3d vec3d = new Vec3d((object.minX + object.maxX) * 0.5, object.minY + 0.05, (object.minZ + object.maxZ) * 0.5);
                l1l1IIlI11l11I1l1l.II1Il11l111II11IIl(new Box(vec3d.subtract(0.05, 0.05, 0.05), vec3d.add(0.05, 0.05, 0.05)), l1lII1IIl1lllll1II11l11IIl.lIll1Il1lll111l11l1I1llllI(n, 0.6f), 1.0f);
            }
        }
        for (BlockPos blockPos : this.Ill1IIlI1lI1II11ll111111l.keySet()) {
            l1l1IIlI11l11I1l1l.II1Il11l111II11IIl(AutoWeb.II1Il11l111II11IIl(blockPos, 0.9), l1lII1IIl1lllll1II11l11IIl.lIll1Il1lll111l11l1I1llllI(n, 0.45f), 1.0f);
        }
        II1Il11l111II11IIl iI1Il11l111II11IIl = this.I1IIlIlIIl1I;
        if (iI1Il11l111II11IIl != null) {
            l1l1IIlI11l11I1l1l.II1Il11l111II11IIl(AutoWeb.II1Il11l111II11IIl(iI1Il11l111II11IIl.pos(), 0.96), n, 1.5f);
        }
        long tracers = System.currentTimeMillis();
        Iterator<l1lll11l1l> iterator2 = this.I1I1IlIlI1Il1Illl11lI1lI1IllI.iterator();
        while (iterator2.hasNext()) {
            l1lll11l1l l1lll11l1l2 = iterator2.next();
            float f = (float)(tracers - l1lll11l1l2.time()) / 350.0f;
            if (f >= 1.0f) {
                iterator2.remove();
                continue;
            }
            l1l1IIlI11l11I1l1l.II1Il11l111II11IIl(AutoWeb.II1Il11l111II11IIl(l1lll11l1l2.pos(), 0.5 + 0.5 * (double)f), l1lII1IIl1lllll1II11l11IIl.lIll1Il1lll111l11l1I1llllI(n, 1.0f - f), 1.5f);
        }
    }

    private boolean I1l11IIlIIIll1l1lI1II(PlayerEntity playerEntity) {
        return playerEntity != AutoWeb.GC.player && CrystalAura.l1I1IIl111Il1l1l(playerEntity) && !org.zenith.II1Il11l111II11IIl.l1I1IlllIlI().l1IIIIl1lII1IlIIIll1().l1I1IlllIlI(playerEntity) && !AntiBot.I1lI1111lII.l1IIl11lI(playerEntity);
    }

    private Rotation II1Il11l111II11IIl(IllI1l1l1 illI1l1l1, Vec3d vec3d, double range) {
        double d2 = this.spread.IlIIl1IIl1IlI1IIl1Il1();
        if (d2 <= 0.0) {
            return illI1l1l1.rotation();
        }
        ThreadLocalRandom threadLocalRandom = ThreadLocalRandom.current();
        for (int i = 0; i < 6; ++i) {
            double d3 = MathHelper.clamp(illI1l1l1.lll11l1llllII111I() + threadLocalRandom.nextDouble(-d2, d2), 0.1, 0.9);
            double d4 = MathHelper.clamp(illI1l1l1.v() + threadLocalRandom.nextDouble(-d2, d2), 0.1, 0.9);
            Vec3d vec3d2 = this.II1Il11l111II11IIl(illI1l1l1.lIl1llIIlIlIlI111I(), illI1l1l1.l1llIlI1IlI1I111Ill1111(), d3, d4);
            Rotation iII1I1III11II11llllIlII = I1I111ll.lI1lIIlIIll1(vec3d2);
            if (!this.II1Il11l111II11IIl(vec3d, iII1I1III11II11llllIlII, range, illI1l1l1.lIl1l1lI1llllIlIlIlll1(), illI1l1l1.l1llIlI1IlI1I111Ill1111())) continue;
            return iII1I1III11II11llllIlII;
        }
        return illI1l1l1.rotation();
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

    @EventTarget
    public void onPacket(PacketEvent lll111l12) {
        if (!lll111l12.Ill1ll1I11l1lllIIl()) {
            return;
        }
        this.l11l1l11111I1l1I111IIl1111.l1I1IlllIlI(lll111l12.lII11l1II11lllI111I1l1I1l1());
        if (!this.IIII1IIIl1IIll11l1I1lII) {
            return;
        }
        Packet<?> packet = lll111l12.lII11l1II11lllI111I1l1I1l1();
        if (packet instanceof BlockUpdateS2CPacket) {
            BlockUpdateS2CPacket blockUpdateS2CPacket = (BlockUpdateS2CPacket)packet;
            this.II11111I1l1111lI1IllIlIl11l.add(new l1I1IlllIlI(blockUpdateS2CPacket.getPos().toImmutable(), blockUpdateS2CPacket.getState()));
        } else {
            packet = lll111l12.lII11l1II11lllI111I1l1I1l1();
            if (packet instanceof ChunkDeltaUpdateS2CPacket) {
                ChunkDeltaUpdateS2CPacket chunkDeltaUpdateS2CPacket = (ChunkDeltaUpdateS2CPacket)packet;
                chunkDeltaUpdateS2CPacket.visitUpdates((blockPos, blockState) -> this.II11111I1l1111lI1IllIlIl11l.add(new l1I1IlllIlI(blockPos.toImmutable(), (BlockState)blockState)));
            }
        }
    }

    private void reset() {
        this.I1l1lIlII1l1();
        this.Ill1IIlI1lI1II11ll111111l.clear();
        this.IIII1IIIl1IIll11l1I1lII = false;
        this.II11111I1l1111lI1IllIlIl11l.clear();
        this.I1I1IlIlI1Il1Illl11lI1lI1IllI.clear();
        this.l11l1l11111I1l1I111IIl1111.clear();
        l1lII1IllIII.I1lIIII1III1lIlIl1l(AutoWeb.class);
        this.l1l1Il11l1lllI1IIlIlI1 = Integer.MIN_VALUE;
        this.IIIII1llIlllIl1IllII1lIlIlIl = Integer.MIN_VALUE;
        this.IIlII1lIl1ll1IIIlI = -1073741824;
    }

    private BlockPos IllI1l1l1(BlockHitResult blockHitResult) {
        return AutoWeb.GC.world.getBlockState(blockHitResult.getBlockPos()).isReplaceable() ? blockHitResult.getBlockPos() : blockHitResult.getBlockPos().offset(blockHitResult.getSide());
    }

    private static boolean IIIlI11l111Il1ll1I1l1I1lllll(ItemStack itemStack) {
        return itemStack.isOf(Items.COBWEB);
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    private boolean II1Il11l111II11IIl(BlockHitResult blockHitResult, BlockPos blockPos, int n, boolean bl) {
        ActionResult.Success success;
        ActionResult actionResult;
        int n2;
        Hand hand = Hand.MAIN_HAND;
        int n3 = -1;
        if (AutoWeb.GC.player.getOffHandStack().isOf(Items.COBWEB)) {
            hand = Hand.OFF_HAND;
        } else if (!AutoWeb.GC.player.getMainHandStack().isOf(Items.COBWEB)) {
            n2 = this.IIlllIl11Ill111l1I();
            if (n2 == -1) {
                return false;
            }
            n3 = AutoWeb.GC.player.getInventory().getSelectedSlot();
            AutoWeb.GC.player.getInventory().setSelectedSlot(n2);
        }
        n2 = Il1Il1llIIl1lIlII11l11ll.l1I1IlllIlI(hand);
        Item item = AutoWeb.GC.player.getStackInHand(hand).getItem();
        try {
            if (bl) {
                AutoWeb.GC.interactionManager.interactItem(AutoWeb.GC.player, hand);
            }
            actionResult = AutoWeb.GC.interactionManager.interactBlock(AutoWeb.GC.player, hand, blockHitResult);
        }
        finally {
            if (n3 != -1) {
                AutoWeb.GC.player.getInventory().setSelectedSlot(n3);
                AutoWeb.GC.interactionManager.syncSelectedSlot();
            }
        }
        if (!actionResult.isAccepted()) {
            return false;
        }
        this.l11l1l11111I1l1I111IIl1111.II1Il11l111II11IIl(blockPos.asLong(), n2, item, n + this.IIIlIIl1I11lI1Illllllll1lI() + 2);
        if (actionResult instanceof ActionResult.Success && (success = (ActionResult.Success)actionResult).swingSource() == ActionResult.SwingSource.CLIENT) {
            if (this.hideSwing.isEnabled()) {
                GC.getNetworkHandler().sendPacket(new HandSwingC2SPacket(hand));
            } else {
                AutoWeb.GC.player.swingHand(hand);
            }
        }
        return true;
    }

    private boolean lII1lI1lII1l11IIllIllII() {
        return !this.activation.lI1IlIl1I11II111l11l(1) || IllIlII1l1IIII11lllll1III1.IllI1l1l1(this.bind);
    }

    static {
        __avt = AutoWeb.__aetherealVaultGate();
        lllIl11l1111lIllIIIIllIIII11ll = new AutoWeb();
        llI11Il1IlII1IIlll11I = new double[]{0.5, 0.3, 0.7, 0.15, 0.85};
    }

    private void IlllIlllllllIIlI1lI11I11lIll(List<BlockPos> list) {
        this.lllII1llll111I1111lI1I = list;
        this.l1l11l111l1l111l1l1lIl111IIlI1 = Set.copyOf(list);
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

    private boolean CloudSocial(BlockPos blockPos) {
        if (!AutoWeb.GC.world.isInBuildLimit(blockPos) || !AutoWeb.GC.world.getWorldBorder().contains(blockPos)) {
            return false;
        }
        if (this.Ill1IIlI1lI1II11ll111111l.containsKey(blockPos)) {
            return false;
        }
        if (!AutoWeb.GC.world.getBlockState(blockPos).isReplaceable()) {
            return false;
        }
        if (this.protectSelf.isEnabled()) {
            Box box = AutoWeb.GC.player.getBoundingBox().stretch(AutoWeb.GC.player.getVelocity()).expand(0.2, 0.0, 0.2);
            return !box.intersects(new Box(blockPos));
        }
        return true;
    }

    private void I1l1lIlII1l1() {
        this.lll1IllllIIlI1l1l1111I1IIl1II1 = null;
        this.ll1IlI1l1II.clear();
        this.IIllI1Ill1llII111l111IlI = List.of();
        this.IlllIlllllllIIlI1lI11I11lIll(List.of());
        this.I1IIlIlIIl1I = null;
    }

    @Override
    public void onDisable() {
        if (__avt == 23070) {
            this.reset();
            super.onDisable();
            return;
        }
        throw new IllegalStateException();
    }

    private BlockHitResult SkullItemFilter(Rotation iII1I1III11II11llllIlII) {
        if (iII1I1III11II11llllIlII == null || iII1I1III11II11llllIlII.IIIIl11lII1I1lIllIl()) {
            return null;
        }
        BlockHitResult blockHitResult = this.l1I1IlllIlI(AutoWeb.GC.player.getEyePos(), iII1I1III11II11llllIlII, this.II1I11l1I1111IIIlll11Il1l());
        if (blockHitResult.getType() != HitResult.Type.BLOCK || blockHitResult.isInsideBlock()) {
            return null;
        }
        BlockPos blockPos = this.IllI1l1l1(blockHitResult);
        if (!this.l1l11l111l1l111l1l1lIl111IIlI1.contains(blockPos) || !this.CloudSocial(blockPos)) {
            return null;
        }
        BlockState blockState = AutoWeb.GC.world.getBlockState(blockHitResult.getBlockPos());
        if (!blockState.isReplaceable() && !this.l1lll11l1l(blockHitResult.getBlockPos(), blockState)) {
            return null;
        }
        return blockHitResult;
    }

    private boolean IllIlll1II11l1I1l(int n) {
        int n2 = this.mode.lI1IlIl1I11II111l11l(2) ? Math.round(this.multiDelay.IlIIl1IIl1IlI1IIl1Il1()) : 0;
        return n - this.IIlII1lIl1ll1IIIlI > n2;
    }

    private static Vec3d II1Il11l111II11IIl(Vec3d vec3d, float f) {
        double range = Math.toRadians(f);
        double d2 = Math.cos(range);
        double d3 = Math.sin(range);
        return new Vec3d(vec3d.x * d2 - vec3d.z * d3, vec3d.y, vec3d.x * d3 + vec3d.z * d2);
    }

    private void IlllIlllllllIIlI1lI11I11lIll() {
    }

    private static boolean II1I11l1I1111IIIlll11Il1l(int n, Integer n2) {
        return false;
    }

    private static double MojangApi(Vec3d vec3d) {
        return Math.hypot(vec3d.x, vec3d.z);
    }

    private boolean II1Il11l111II11IIl(II1Il11l111II11IIl iI1Il11l111II11IIl) {
        return this.II1Il11l111II11IIl(AutoWeb.GC.player.getEyePos(), iI1Il11l111II11IIl.rotation(), this.II1I11l1I1111IIIlll11Il1l(), iI1Il11l111II11IIl.lIl1l1lI1llllIlIlIlll1(), iI1Il11l111II11IIl.l1llIlI1IlI1I111Ill1111());
    }

    private void II1Il11l111II11IIl(Set<BlockPos> set, Box box) {
        boolean bl;
        List<BlockPos> list = this.MojangApi(box);
        boolean bl2 = list.stream().anyMatch(this::CloudPresence);
        boolean bl3 = !this.mode.lI1IlIl1I11II111l11l(0);
        boolean bl4 = bl = !bl3 || list.stream().map(BlockPos::up).anyMatch(this::CloudPresence);
        if (!bl2) {
            set.addAll(list);
        }
        if (!bl) {
            for (BlockPos blockPos : list) {
                set.add(blockPos.up());
            }
        }
    }

    private int IIlllIl11Ill111l1I() {
        for (int i = 0; i < 9; ++i) {
            if (!AutoWeb.GC.player.getInventory().getStack(i).isOf(Items.COBWEB)) continue;
            return i;
        }
        return -1;
    }

    private void I1l11I11IIII11I1() {
        Object object;
        ArrayList<List<Box>> arrayList = new ArrayList<List<Box>>();
        Vec3d vec3d = this.lIlI1Il11();
        int n = this.l111ll1lI1IlI();
        if (this.predict.lI1IlIl1I11II111l11l(3) || n == 0) {
            arrayList.add(List.of(this.lll1IllllIIlI1l1l1111I1IIl1II1.getBoundingBox()));
        } else if (this.predict.lI1IlIl1I11II111l11l(2)) {
            double range = AutoWeb.MojangApi(vec3d);
            object = Vec3d.fromPolar(0.0f, this.lll1IllllIIlI1l1l1111I1IIl1II1.getHeadYaw()).multiply(range);
            arrayList.add(this.II1Il11l111II11IIl(new Vec3d(((Vec3d)object).x, vec3d.y, ((Vec3d)object).z), n));
        } else if (this.predict.lI1IlIl1I11II111l11l(1)) {
            float f = this.zoneSpread.IlIIl1IIl1IlI1IIl1Il1();
            for (Object object2 : (Box)new float[]{0.0f, -f * 0.5f, f * 0.5f, -f, f}) {
                arrayList.add(this.II1Il11l111II11IIl(AutoWeb.II1Il11l111II11IIl(vec3d, (float)object2), n));
                if (!(AutoWeb.MojangApi(vec3d) < 0.03)) {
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
        if (this.l1IIl11lI(box) && this.l1IIl11lI(box2)) {
            this.IlllIlllllllIIlI1lI11I11lIll(List.of());
            return;
        }
        object = new LinkedHashSet();
        this.II1Il11l111II11IIl((Set<BlockPos>)object, box);
        if (this.mode.lI1IlIl1I11II111l11l(2)) {
            for (List list : arrayList) {
                this.II1Il11l111II11IIl((Set<BlockPos>)object, (Box)list.getLast());
            }
            for (int i = this.IIllI1Ill1llII111l111IlI.size() - 2; i >= 1; --i) {
                this.II1Il11l111II11IIl((Set<BlockPos>)object, this.IIllI1Ill1llII111l111IlI.get(i));
            }
        } else if (this.IIllI1Ill1llII111l111IlI.size() > 1) {
            this.II1Il11l111II11IIl((Set<BlockPos>)object, box2);
        }
        this.IlllIlllllllIIlI1lI11I11lIll(new ArrayList<BlockPos>((Collection<BlockPos>)object));
    }

    private boolean CloudPresence(BlockPos blockPos) {
        return this.Ill1IIlI1lI1II11ll111111l.containsKey(blockPos) || AutoWeb.GC.world.getBlockState(blockPos).isOf(Blocks.COBWEB);
    }

    @EventTarget
    public void l1lll11l1l(IIIII1111111I11l1l1I1l1I1lI1l iIIII1111111I11l1l1I1l1I1lI1l) {
        II1Il11l111II11IIl iI1Il11l111II11IIl;
        if (IllIlII1l1IIII11lllll1III1.lIIllII1ll() || AutoWeb.GC.interactionManager == null) {
            return;
        }
        int n = AutoWeb.GC.player.age;
        if (this.l1l1Il11l1lllI1IIlIlI1 != Integer.MIN_VALUE && n < this.l1l1Il11l1lllI1IIlIlI1) {
            this.reset();
        }
        if (this.l1l1Il11l1lllI1IIlIlI1 != n) {
            this.l1l1Il11l1lllI1IIlIlI1 = n;
            this.IllIl11l111Il11IlI1Il(n);
        }
        if ((iI1Il11l111II11IIl = this.I1IIlIlIIl1I) != null) {
            Rotation iII1I1III11II11llllIlII = iI1Il11l111II11IIl.rotation();
            GA.II1Il11l111II11IIl(new lllllIIII1l1111IllI(iII1I1III11II11llllIlII, () -> GB.II1Il11l111II11IIl(GB.IIIl11IIII11llIIl111l(), iII1I1III11II11llllIlII), GB.IIIl11IIII11llIIl111l()), 10, this);
        }
    }

    private BlockHitResult l1I1IlllIlI(Vec3d vec3d, Rotation iII1I1III11II11llllIlII, double range) {
        Vec3d vec3d2 = vec3d.add(iII1I1III11II11llllIlII.Il1I1llIIIlIlIllllllIIIlI1().multiply(range));
        return AutoWeb.GC.world.raycast(new RaycastContext(vec3d, vec3d2, RaycastContext.ShapeType.OUTLINE, RaycastContext.FluidHandling.NONE, AutoWeb.GC.player));
    }

    private Vec3d lIlI1Il11() {
        if (this.ll1IlI1l1II.size() < 2) {
            return Vec3d.ZERO;
        }
        Vec3d[] vec3dArray = this.ll1IlI1l1II.toArray(new Vec3d[0]);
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

    private PlayerEntity ll1lllI1lIIIlI1Il11lI1llII11I() {
        double range = (double)this.distance.IlIIl1IIl1IlI1IIl1Il1() + 2.0;
        LivingEntity livingEntity = Aura.lIII11IlIIIlIIl1llllI11I.IlIIl11I1lllI1I1lI();
        PlayerEntity playerEntity = null;
        double d2 = Double.MAX_VALUE;
        for (PlayerEntity playerEntity2 : AutoWeb.GC.world.getPlayers()) {
            double d3;
            if (!this.I1l11IIlIIIll1l1lI1II(playerEntity2) || (d3 = (double)AutoWeb.GC.player.distanceTo(playerEntity2)) > range) continue;
            double d4 = d3 - (double)(playerEntity2 == livingEntity ? 100 : 0);
            double d5 = playerEntity2 == this.lll1IllllIIlI1l1l1111I1IIl1II1 ? 0.5 : 0.0;
            double d6 = d4 - d5;
            if (!(d6 < d2)) continue;
            d2 = d6;
            playerEntity = playerEntity2;
        }
        return playerEntity;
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

    private void ll1I1Ill1III1III11lI1IIl() {
        l1I1IlllIlI l1I1IlllIlI2;
        while ((l1I1IlllIlI2 = this.II11111I1l1111lI1IllIlIl11l.poll()) != null) {
            Integer n = this.Ill1IIlI1lI1II11ll111111l.remove(l1I1IlllIlI2.pos());
            if (n == null) continue;
            long tracers = l1I1IlllIlI2.pos().asLong();
            if (!l1I1IlllIlI2.state().isOf(Blocks.COBWEB)) {
                this.l11l1l11111I1l1I111IIl1111.PlayerTickEvent(tracers);
                continue;
            }
            this.l11l1l11111I1l1I111IIl1111.ll1IlIIl1l1lI11lI111l(tracers);
            if (!this.render.isEnabled()) continue;
            this.I1I1IlIlI1Il1Illl11lI1lI1IllI.add(new l1lll11l1l(l1I1IlllIlI2.pos(), System.currentTimeMillis()));
        }
    }

    @EventTarget
    public void onPlayerInput(PlayerInputEvent ll1IIl11II2) {
        if (this.I1IIlIlIIl1I != null && AutoWeb.GC.player != null) {
            ll1ll1l11l1lllIIIIl1.II1Il11l111II11IIl(ll1IIl11II2, GA.I1IIIII1IIlIIllIlI1I1l1l1lIII().I1lIlI1lI11I1lIIII(), AutoWeb.GC.player.getYaw());
        }
    }

    private static Box II1Il11l111II11IIl(BlockPos blockPos, double range) {
        double d2 = 0.5 * MathHelper.clamp(range, 0.05, 1.0);
        Vec3d vec3d = Vec3d.ofCenter(blockPos);
        return new Box(vec3d.subtract(d2, d2, d2), vec3d.add(d2, d2, d2));
    }

    private boolean II1Il11l111II11IIl(Vec3d vec3d, Rotation iII1I1III11II11llllIlII, double range, BlockPos blockPos, Direction direction) {
        BlockHitResult blockHitResult = this.l1I1IlllIlI(vec3d, iII1I1III11II11llllIlII, range);
        return blockHitResult.getType() == HitResult.Type.BLOCK && !blockHitResult.isInsideBlock() && blockHitResult.getBlockPos().equals(blockPos) && blockHitResult.getSide() == direction;
    }

    private double II1I11l1I1111IIIlll11Il1l() {
        return Math.min((double)this.distance.IlIIl1IIl1IlI1IIl1Il1(), AutoWeb.GC.player.getBlockInteractionRange());
    }

    private boolean lIllIl1Il11l1IIII1l1() {
        return AutoWeb.GC.player.getOffHandStack().isOf(Items.COBWEB) || AutoWeb.GC.player.getMainHandStack().isOf(Items.COBWEB) || this.IIlllIl11Ill111l1I() != -1;
    }

    private int IIIlIIl1I11lI1Illllllll1lI() {
        return MathHelper.clamp((int)Math.ceil((double)this.Il111l11l1() / 50.0) + 4, 4, 24);
    }

    private AutoWeb() {
    }

    private void IllIl11l111Il11IlI1Il(int n) {
        PlayerEntity playerEntity;
        this.ll1I1Ill1III1III11lI1IIl();
        this.l11l1l11111I1l1I111IIl1111.FriendPreferences(n);
        this.Ill1IIlI1lI1II11ll111111l.values().removeIf(n2 -> n2 < n);
        boolean bl = this.IIII1IIIl1IIll11l1I1lII = !this.Ill1IIlI1lI1II11ll111111l.isEmpty();
        if (!this.lIllIIll11IlI1l1II111I() || AutoTrap.lIlIII1Il11lll1IlIllIIl1.isEnabled() && AutoTrap.lIlIII1Il11lll1IlIllIIl1.ll1I1l1ll111111lllI1lI()) {
            l1lII1IllIII.I1lIIII1III1lIlIl1l(AutoWeb.class);
            this.I1l1lIlII1l1();
            return;
        }
        PlayerEntity playerEntity2 = playerEntity = this.lII1lI1lII1l11IIllIllII() ? this.ll1lllI1lIIIlI1Il11lI1llII11I() : null;
        if (playerEntity != this.lll1IllllIIlI1l1l1111I1IIl1II1) {
            this.ll1IlI1l1II.clear();
            this.I1IIlIlIIl1I = null;
        }
        this.lll1IllllIIlI1l1l1111I1IIl1II1 = playerEntity;
        if (this.lll1IllllIIlI1l1l1111I1IIl1II1 == null) {
            this.I1l1lIlII1l1();
            return;
        }
        this.ll1IlI1l1II.addLast(this.lll1IllllIIlI1l1l1111I1IIl1II1.getEntityPos());
        while (this.ll1IlI1l1II.size() > 4) {
            this.ll1IlI1l1II.removeFirst();
        }
        this.I1l11I11IIII11I1();
        this.ll111llII1II1();
        if (this.lllII1llll111I1111lI1I.isEmpty() || !this.lIllIl1Il11l1IIII1l1() || !this.IllIlll1II11l1I1l(n)) {
            this.I1IIlIlIIl1I = null;
            return;
        }
        II1Il11l111II11IIl iI1Il11l111II11IIl = this.I1IIlIlIIl1I;
        if (iI1Il11l111II11IIl != null && this.l1l11l111l1l111l1l1lIl111IIlI1.contains(iI1Il11l111II11IIl.pos()) && this.CloudSocial(iI1Il11l111II11IIl.pos()) && this.II1Il11l111II11IIl(iI1Il11l111II11IIl)) {
            return;
        }
        this.I1IIlIlIIl1I = null;
        for (BlockPos blockPos : this.lllII1llll111I1111lI1I) {
            II1Il11l111II11IIl iI1Il11l111II11IIl2 = this.IIlIlll11I1III1IIlIl111111ll(blockPos);
            if (iI1Il11l111II11IIl2 == null) continue;
            this.I1IIlIlIIl1I = iI1Il11l111II11IIl2;
            return;
        }
    }

    private int Il111l11l1() {
        if (GC.getNetworkHandler() == null) {
            return 0;
        }
        PlayerListEntry playerListEntry = GC.getNetworkHandler().getPlayerListEntry(AutoWeb.GC.player.getUuid());
        return playerListEntry == null ? 0 : Math.max(0, playerListEntry.getLatency());
    }

    private static int __aetherealVaultGate() {
        return 23070;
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
            Vec3d vec3d3 = Entity.adjustMovementForCollisions(this.lll1IllllIIlI1l1l1111I1IIl1II1, vec3d2, box, AutoWeb.GC.world, List.of());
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

    private boolean l1lll11l1l(BlockPos blockPos, BlockState blockState) {
        if (blockState.isReplaceable()) {
            return false;
        }
        return AutoWeb.GC.player.isSneaking() || blockState.createScreenHandlerFactory(AutoWeb.GC.world, blockPos) == null;
    }

    private boolean l1IIl11lI(Box box) {
        List<BlockPos> list = this.MojangApi(box);
        boolean bl = list.stream().anyMatch(this::CloudPresence);
        if (this.mode.lI1IlIl1I11II111l11l(0)) {
            return bl || list.stream().map(BlockPos::up).anyMatch(this::CloudPresence);
        }
        return bl && list.stream().map(BlockPos::up).anyMatch(this::CloudPresence);
    }

    private BlockPos lIIl11l111lIIl1ll(BlockPos blockPos) {
        VoxelShape voxelShape;
        BlockState blockState = AutoWeb.GC.world.getBlockState(blockPos);
        if (!blockState.isReplaceable() && !blockState.isOf(Blocks.COBWEB) && !(voxelShape = blockState.getCollisionShape(AutoWeb.GC.world, blockPos)).isEmpty() && voxelShape.getMax(Direction.Axis.Y) < 1.0) {
            return blockPos.up();
        }
        return blockPos;
    }

    private int l111ll1lI1IlI() {
        if (this.predict.lI1IlIl1I11II111l11l(3)) {
            return 0;
        }
        return MathHelper.clamp(Math.round(this.predictTicks.IlIIl1IIl1IlI1IIl1Il1()) + Math.round((float)this.Il111l11l1() / 50.0f), 0, 15);
    }

    private boolean lIllIIll11IlI1l1II111I() {
        if (AutoWeb.GC.currentScreen != null || AutoWeb.GC.player.isSpectator() || AutoWeb.GC.player.isDead()) {
            return false;
        }
        if (AutoWeb.GC.player.currentScreenHandler != AutoWeb.GC.player.playerScreenHandler) {
            return false;
        }
        if (this.pauseOnUse.isEnabled() && AutoWeb.GC.player.isUsingItem()) {
            return false;
        }
        if (this.onlyOnGround.isEnabled() && !AutoWeb.GC.player.isOnGround() && !AutoWeb.GC.player.getAbilities().flying) {
            return false;
        }
        return !FreeCam.Il1II11llI1111llll.isEnabled();
    }

    private void ll111llII1II1() {
        if (!this.swap.lI1IlIl1I11II111l11l(1) || l1lII1IllIII.l1IIl11lI(AutoWeb.class) || this.lIllIl1Il11l1IIII1l1()) {
            return;
        }
        l1lII1IllIII.II1Il11l111II11IIl(AutoWeb.class, AutoWeb::IIIlI11l111Il1ll1I1l1I1lllll);
    }

    public static final class II1Il11l111II11IIl
    {
        private final BlockPos Il1I1II11I1111l1IlII1I11I1IlI;
        private final BlockPos ll1IIlIlI1IllIllIIIIl11II1;
        private final Direction lIIIl11l1l1I11ll111llI11Il;
        private final Rotation IlIIlIIIlIIlI;
        private static final int __avt = 23070;

        public BlockPos lIl1l1lI1llllIlIlIlll1() {
            return this.ll1IIlIlI1IllIllIIIIl11II1;
        }

        public Direction l1llIlI1IlI1I111Ill1111() {
            return this.lIIIl11l1l1I11ll111llI11Il;
        }

        private static int __aetherealVaultGate() {
            return 23070;
        }

        private II1Il11l111II11IIl(BlockPos blockPos, BlockPos blockPos2, Direction direction, Rotation iII1I1III11II11llllIlII) {
            this.Il1I1II11I1111l1IlII1I11I1IlI = blockPos;
            this.ll1IIlIlI1IllIllIIIIl11II1 = blockPos2;
            this.lIIIl11l1l1I11ll111llI11Il = direction;
            this.IlIIlIIIlIIlI = iII1I1III11II11llllIlII;
        }

        public BlockPos pos() {
            return this.Il1I1II11I1111l1IlII1I11I1IlI;
        }

        public Rotation rotation() {
            return this.IlIIlIIIlIIlI;
        }
    }

    public static final class l1I1IlllIlI
    {
        private final BlockPos lIIl1l111Ill1IlIlIIIll1IIIII;
        private final BlockState lII1I11111lI;
        private static final int __avt = 23070;

        private l1I1IlllIlI(BlockPos blockPos, BlockState blockState) {
            this.lIIl1l111Ill1IlIlIIIll1IIIII = blockPos;
            this.lII1I11111lI = blockState;
        }

        private static int __aetherealVaultGate() {
            return 23070;
        }

        public BlockPos pos() {
            return this.lIIl1l111Ill1IlIlIIIll1IIIII;
        }

        public BlockState state() {
            return this.lII1I11111lI;
        }
    }

    public static final class l1lll11l1l
    {
        private final BlockPos l111lI11l;
        private final long lI1lIllI1ll11lllIl1II1lIl1I1;
        private static final int __avt = 23070;

        private static int __aetherealVaultGate() {
            return 23070;
        }

        public BlockPos pos() {
            return this.l111lI11l;
        }

        public long time() {
            return this.lI1lIllI1ll11lllIl1II1lIl1I1;
        }

        private l1lll11l1l(BlockPos blockPos, long tracers) {
            this.l111lI11l = blockPos;
            this.lI1lIllI1ll11lllIl1II1lIl1I1 = tracers;
        }
    }

    public static final class IllI1l1l1
    {
        private final Box I11Il11Il1IIl1I1Ill;
        private final Direction I1IIllIIl1Ill1Il;
        private final BlockPos l1llIII11lllIllIII1l1lIll1I;
        private final double l1l11l1llI1II;
        private final double IlIl11l1IlIlII1lII1ll1lI1;
        private final Rotation IIlIlllI1IIl;
        private static final int __avt = 23070;

        public BlockPos lIl1l1lI1llllIlIlIlll1() {
            return this.l1llIII11lllIllIII1l1lIll1I;
        }

        private IllI1l1l1(Box box, Direction direction, BlockPos blockPos, double range, double d2, Rotation iII1I1III11II11llllIlII) {
            this.I11Il11Il1IIl1I1Ill = box;
            this.I1IIllIIl1Ill1Il = direction;
            this.l1llIII11lllIllIII1l1lIll1I = blockPos;
            this.l1l11l1llI1II = range;
            this.IlIl11l1IlIlII1lII1ll1lI1 = d2;
            this.IIlIlllI1IIl = iII1I1III11II11llllIlII;
        }

        public double lll11l1llllII111I() {
            return this.l1l11l1llI1II;
        }

        public Box lIl1llIIlIlIlI111I() {
            return this.I11Il11Il1IIl1I1Ill;
        }

        public Direction l1llIlI1IlI1I111Ill1111() {
            return this.I1IIllIIl1Ill1Il;
        }

        public Rotation rotation() {
            return this.IIlIlllI1IIl;
        }

        private static int __aetherealVaultGate() {
            return 23070;
        }

        public double v() {
            return this.IlIl11l1IlIlII1lII1ll1lI1;
        }
    }
}

