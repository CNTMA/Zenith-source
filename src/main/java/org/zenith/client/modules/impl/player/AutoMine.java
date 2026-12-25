/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  lombok.Generated
 *  project.weye.metadata.Allow2Generation
 *  project.weye.metadata.Allow2Generation$GenerationLevel
 */
package org.zenith.client.modules.impl.player;

import com.darkmagician6.eventapi.EventTarget;
import java.lang.invoke.MethodHandle;
import java.lang.runtime.ObjectMethods;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Comparator;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Set;
import java.util.concurrent.ThreadLocalRandom;
import lombok.Generated;
import net.minecraft.block.BlockState;
import net.minecraft.block.Blocks;
import net.minecraft.client.network.PlayerListEntry;
import net.minecraft.entity.Entity;
import net.minecraft.entity.player.PlayerInventory;
import net.minecraft.item.BlockItem;
import net.minecraft.item.Item;
import net.minecraft.item.ItemStack;
import net.minecraft.item.Items;
import net.minecraft.network.packet.c2s.play.PlayerActionC2SPacket;
import net.minecraft.screen.GenericContainerScreenHandler;
import net.minecraft.screen.ScreenHandler;
import net.minecraft.screen.slot.Slot;
import net.minecraft.screen.slot.SlotActionType;
import net.minecraft.util.Hand;
import net.minecraft.util.hit.BlockHitResult;
import net.minecraft.util.hit.HitResult;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.Box;
import net.minecraft.util.math.Direction;
import net.minecraft.util.math.MathHelper;
import net.minecraft.util.math.Vec3d;
import net.minecraft.util.math.Vec3i;
import org.zenith.I11IlIlI1II111IIIlIIlI1l;
import org.zenith.ModuleInfo;
import org.zenith.ModuleCategory;
import org.zenith.II1IlllIIl11l;
import org.zenith.Rotation;
import org.zenith.IIIII1111111I11l1l1I1l1I1lI1l;
import org.zenith.IIl1III1I1IlllI1IlIllII1l1lIll;
import org.zenith.Module;
import org.zenith.l1I11III1lllIII1l;
import org.zenith.l1lII1IllIII;
import org.zenith.lIIII11lIIl1;
import org.zenith.lIlIlI1l1IIl;
import org.zenith.PlayerInputEvent;
import org.zenith.ModeSetting;
import org.zenith.lllllIIII1l1111IllI;
import project.weye.metadata.Allow2Generation;

@ModuleInfo(name="AutoMine", category=ModuleCategory.PLAYER, description="module.automine.description")
@Allow2Generation(level=Allow2Generation.GenerationLevel.FAST)
public final class AutoMine
extends Module {
    public static final AutoMine Il1I11I1111IIIlIIlI;
    private static final int l11l1lIIIII1l1lIl1llIl111Ill = 40;
    private static final Set<Item> ll111IllllI11I1lIII11ll;
    private static final int Il1llll1II1lI1III11IIlIlII = 30;
    private static final int l1IllllI1IllIII1lI = 150;
    private static final double II1ll1IlI1IIl1IIl1IIII = 0.3;
    private static final double Il1llIlIll1lIIlI1I11I11l1 = 0.2;
    private static final int l11II1lI1I = 48;
    private static final double l11lI1II1lIl11 = 6.0;
    private static final double[][] llllII1lIlI1III;
    private final ModeSetting mineMode = new ModeSetting("module.autoMine.mineMode", "module.autoMine.mineMode.desc", "module.autoMine.modeNormal", "module.autoMine.modeNether", "module.autoMine.modeCombined");
    public static final int I1IIl1ll1lllIlll11ll11I1II = 600;
    private IIl1III1I1IlllI1IlIllII1l1lIll.II1Il11l111II11IIl selectedMine;
    private IIl1III1I1IlllI1IlIllII1l1lIll.II1Il11l111II11IIl II1I1Ill1I1l1;
    private int mineDataCooldown;
    private boolean combinedMineSwitched;
    private int ticks;
    private l1lll11l1l I11llll1l1llIII1;
    private BlockPos lI1111111I1I111IIlll1I;
    private boolean lIlIIIllI1llIl111lll11l1IllI;
    private int I111l11IIIl111I11lIlllIII;
    private final List<IllI1l1l1> ll1Il1llll1llII11IIII1IlI1II = new ArrayList<IllI1l1l1>();
    private int IlIII1l1l1III = 2;
    private int l1I1l11111I1Il11ll1 = -1;
    private boolean I1lII1II111l1lIIIIlIlIl;
    private boolean I1l11III1I1l1lll11l;
    private int llll11l11lII1IlIlIlI1III1;
    private float I11l11llIllIllIllI1llII1111l;
    private float I1l1IIll11l1llIIl11l11l11l11I1;
    private float lIll11l1llI11lI1lll1I11ll;
    private float lllI1lIIll1lIllIIlI1I1lII111l;
    private static final int __avt = 23070;

    private /* synthetic */ boolean II1Il11l111II11IIl(List list) {
        return false;
    }

    private l1lll11l1l l1I1IlllIlI(l1lll11l1l l1lll11l1l2, Vec3d vec3d, double range, Rotation iII1I1III11II11llllIlII) {
        BlockPos blockPos = l1lll11l1l2.pos();
        if (!this.I1IIIlll11l1llIl1ll(blockPos) || !AutoMine.l1I1IlllIlI(blockPos, vec3d, range)) {
            return null;
        }
        if (AutoMine.l1I1IlllIlI(AutoMine.IllI1l1l1(vec3d, range, iII1I1III11II11llllIlII), blockPos)) {
            return l1lll11l1l2;
        }
        if (this.II1Il11l111II11IIl(blockPos, l1lll11l1l2.l1Ill1lIl1IIIlI(), vec3d, range)) {
            return l1lll11l1l2;
        }
        Vec3d vec3d2 = iII1I1III11II11llllIlII.Il1I1llIIIlIlIllllllIIIlI1();
        l1lll11l1l l1lll11l1l3 = null;
        double d2 = Double.MAX_VALUE;
        for (Direction direction : Direction.values()) {
            double d3;
            l1lll11l1l l1lll11l1l4;
            if (!this.II1Il11l111II11IIl(blockPos, direction, vec3d) || (l1lll11l1l4 = this.II1Il11l111II11IIl(blockPos, direction, AutoMine.II1Il11l111II11IIl(blockPos, direction, vec3d, vec3d2), vec3d, range, iII1I1III11II11llllIlII)) == null || !((d3 = AutoMine.l1IIl11lI(iII1I1III11II11llllIlII, Rotation.ItemFilter(l1lll11l1l4.l1Ill1lIl1IIIlI(), vec3d))) < d2)) continue;
            d2 = d3;
            l1lll11l1l3 = l1lll11l1l4;
        }
        return l1lll11l1l3;
    }

    private static Vec3d II1Il11l111II11IIl(BlockPos blockPos, Direction direction, double range, double d2) {
        double d3 = AutoMine.IllI1l1l1(blockPos, direction) - (double)direction.getDirection().offset() * 0.01;
        return switch (direction.getAxis()) {
            default -> throw new MatchException(null, null);
            case Direction.Axis.freeLookClip -> new Vec3d(d3, (double)blockPos.getY() + range, (double)blockPos.getZ() + d2);
            case Direction.Axis.Y -> new Vec3d((double)blockPos.getX() + range, d3, (double)blockPos.getZ() + d2);
            case Direction.Axis.Z -> new Vec3d((double)blockPos.getX() + range, (double)blockPos.getY() + d2, d3);
        };
    }

    private boolean llI1lIII(BlockPos blockPos, Vec3d vec3d, double range) {
        return false;
    }

    private IIl1III1I1IlllI1IlIllII1l1lIll.II1Il11l111II11IIl getExpectedMineBounds() {
        if (this.mineMode.lIl11IlII1Ill111llIll("module.autoMine.modeCombined") && this.selectedMine != null) {
            return this.selectedMine;
        }
        return IIl1III1I1IlllI1IlIllII1l1lIll.llI1lIII(this.mineMode.lIl11IlII1Ill111llIll("module.autoMine.modeNether"));
    }

    @Override
    public void onEnable() {
        if (__avt == 23070) {
            this.selectedMine = null;
            this.II1I1Ill1I1l1 = null;
            this.mineDataCooldown = 0;
            this.combinedMineSwitched = false;
            this.ll1Il1llll1llII11IIII1IlI1II.clear();
            this.IlIII1l1l1III = 2;
            this.l1I1l11111I1Il11ll1 = -1;
            this.I1lII1II111l1lIIIIlIlIl = false;
            this.llll11l11lII1IlIlIlI1III1 = 0;
            this.II1lI11Il1IlI11l1lI1II1();
            I11IlIlI1II111IIIlIIlI1l.lI1Il1ll1l1l11III("\u0421\u043c\u0435\u043d\u0438\u0442\u0435 \u0432\u0435\u0440\u0441\u0438\u044e \u043d\u0430 1.17.1\u20131.20.6 \u0432 ViaFabric, \u0435\u0441\u043b\u0438 \u0432\u044b \u044d\u0442\u043e\u0433\u043e \u043d\u0435 \u0441\u0434\u0435\u043b\u0430\u043b\u0438");
            super.onEnable();
            return;
        }
        throw new IllegalStateException();
    }

    private boolean II1Il11l111II11IIl(BlockPos blockPos, Vec3d vec3d, Vec3d vec3d2, double range) {
        BlockHitResult blockHitResult = AutoMine.IllI1l1l1(vec3d2, range, Rotation.ItemFilter(vec3d, vec3d2));
        return AutoMine.l1I1IlllIlI(blockHitResult, blockPos) && !this.I1I1lI111lII1(vec3d2, blockHitResult.getPos());
    }

    private List<II1Il11l111II11IIl> getBlocksInZone(BlockPos blockPos, BlockPos blockPos2) {
        ArrayList<II1Il11l111II11IIl> arrayList = new ArrayList<II1Il11l111II11IIl>();
        int n = Math.min(blockPos.getX(), blockPos2.getX());
        int n2 = Math.max(blockPos.getX(), blockPos2.getX());
        int n3 = Math.min(blockPos.getY(), blockPos2.getY());
        int n4 = Math.max(blockPos.getY(), blockPos2.getY());
        int n5 = Math.min(blockPos.getZ(), blockPos2.getZ());
        int n6 = Math.max(blockPos.getZ(), blockPos2.getZ());
        for (int i = n; i <= n2; ++i) {
            for (int j = n3; j <= n4; ++j) {
                for (int k = n5; k <= n6; ++k) {
                    BlockPos blockPos3 = new BlockPos(i, j, k);
                    arrayList.add(new II1Il11l111II11IIl(blockPos3, AutoMine.GC.world.getBlockState(blockPos3)));
                }
            }
        }
        return arrayList;
    }

    private double getMineDistance(IIl1III1I1IlllI1IlIllII1l1lIll.II1Il11l111II11IIl iI1Il11l111II11IIl) {
        double range = ((double)(iI1Il11l111II11IIl.lIl1IllII111l111IIIllllll1l1() + iI1Il11l111II11IIl.IIIl11Illl1l11III1()) + 1.0) * 0.5;
        double d2 = ((double)(iI1Il11l111II11IIl.l1llI11IIllII1l1IlII() + iI1Il11l111II11IIl.lllIIllllllIIlI1I1()) + 1.0) * 0.5;
        double d3 = Math.abs(AutoMine.GC.player.getX() - range);
        double d4 = Math.abs(AutoMine.GC.player.getZ() - d2);
        return Math.hypot(d3, d4);
    }

    static {
        __avt = AutoMine.__aetherealVaultGate();
        Il1I11I1111IIIlIIlI = new AutoMine();
        ll111IllllI11I1lIII11ll = Set.of(Items.REDSTONE, Items.QUARTZ, Items.DIAMOND, Items.ENDER_PEARL, Items.END_STONE, Items.LAPIS_LAZULI, Items.IRON_INGOT, Items.GOLD_INGOT, Items.GOLD_NUGGET, Items.OBSIDIAN, Items.NETHER_BRICK, Items.NETHER_BRICKS, Items.COAL);
        llllII1lIlI1III = new double[][]{{0.5, 0.5}, {0.3, 0.3}, {0.7, 0.3}, {0.3, 0.7}, {0.7, 0.7}};
    }

    private List<II1Il11l111II11IIl> getArena(IIl1III1I1IlllI1IlIllII1l1lIll.II1Il11l111II11IIl iI1Il11l111II11IIl) {
        return this.getBlocksInZone(new BlockPos(iI1Il11l111II11IIl.lIl1IllII111l111IIIllllll1l1(), iI1Il11l111II11IIl.lI111Il1l1Il(), iI1Il11l111II11IIl.l1llI11IIllII1l1IlII()), new BlockPos(iI1Il11l111II11IIl.IIIl11Illl1l11III1(), iI1Il11l111II11IIl.l1ll11ll1III1l1llI(), iI1Il11l111II11IIl.lllIIllllllIIlI1I1()));
    }

    private List<II1Il11l111II11IIl> getAvailableMine(IIl1III1I1IlllI1IlIllII1l1lIll.II1Il11l111II11IIl iI1Il11l111II11IIl) {
        List<II1Il11l111II11IIl> list = this.getArena(iI1Il11l111II11IIl);
        if (!this.isMineAvailable(list)) {
            this.reconnectToRandomAnarchy();
            return null;
        }
        return this.II1Il11l111II11IIl(iI1Il11l111II11IIl, list);
    }

    private boolean llI11lIl111l111Ill1IIlI() {
        PlayerInventory playerInventory = AutoMine.GC.player.getInventory();
        ItemStack itemStack = AutoMine.GC.player.getMainHandStack();
        if (II1IlllIIl11l.PacketEvent(itemStack) && AutoMine.IllI1IIIllIll111l(itemStack) >= 30) {
            this.l1I1l11111I1Il11ll1 = playerInventory.getSelectedSlot();
            return true;
        }
        int n = -1;
        for (int i = 0; i < 9; ++i) {
            ItemStack itemStack2 = playerInventory.getStack(i);
            if (!II1IlllIIl11l.PacketEvent(itemStack2) || AutoMine.IllI1IIIllIll111l(itemStack2) < 30 || n != -1 && i != this.l1I1l11111I1Il11ll1) continue;
            n = i;
        }
        if (n >= 0) {
            playerInventory.setSelectedSlot(n);
        }
        return false;
    }

    public boolean lIlIl1IIlIllII11IIIlI() {
        return this.lIlIIIllI1llIl111lll11l1IllI && this.isEnabled();
    }

    @Allow2Generation(level=Allow2Generation.GenerationLevel.FAST)
    private l1lll11l1l l1I1IlllIlI(Vec3d vec3d, double range, Rotation iII1I1III11II11llllIlII) {
        Object object;
        int n;
        IIl1III1I1IlllI1IlIllII1l1lIll.II1Il11l111II11IIl iI1Il11l111II11IIl = this.II1I1Ill1I1l1;
        int n2 = (int)Math.ceil(range) + 1;
        BlockPos blockPos = BlockPos.ofFloored(vec3d);
        int n3 = Math.max(iI1Il11l111II11IIl.lIl1IllII111l111IIIllllll1l1(), blockPos.getX() - n2);
        int n4 = Math.min(iI1Il11l111II11IIl.IIIl11Illl1l11III1(), blockPos.getX() + n2);
        int n5 = Math.max(iI1Il11l111II11IIl.lI111Il1l1Il(), blockPos.getY() - n2);
        int n6 = Math.min(iI1Il11l111II11IIl.l1ll11ll1III1l1llI(), blockPos.getY() + n2);
        int n7 = Math.max(iI1Il11l111II11IIl.l1llI11IIllII1l1IlII(), blockPos.getZ() - n2);
        int n8 = Math.min(iI1Il11l111II11IIl.lllIIllllllIIlI1I1(), blockPos.getZ() + n2);
        if (n3 > n4 || n5 > n6 || n7 > n8) {
            return null;
        }
        Vec3d vec3d2 = iII1I1III11II11llllIlII.Il1I1llIIIlIlIllllllIIIlI1();
        ArrayList<l1I1IlllIlI> arrayList = new ArrayList<l1I1IlllIlI>();
        BlockPos.Mutable mutable = new BlockPos.Mutable();
        for (n = n3; n <= n4; ++n) {
            for (int i = n5; i <= n6; ++i) {
                for (int j = n7; j <= n8; ++j) {
                    mutable.set(n, i, j);
                    if (!this.I1IIIlll11l1llIl1ll(mutable) || !AutoMine.l1I1IlllIlI(mutable, vec3d, range) || !this.lllllll1II111IlII1((BlockPos)(object = mutable.toImmutable()))) continue;
                    double d2 = Math.sqrt(IIl1III1I1IlllI1IlIllII1l1lIll.l1lll11l1l(vec3d, (BlockPos)object)) * 6.0;
                    for (Direction direction : Direction.values()) {
                        if (!this.II1Il11l111II11IIl((BlockPos)object, direction, vec3d)) continue;
                        Vec3d vec3d3 = AutoMine.II1Il11l111II11IIl((BlockPos)object, direction, vec3d, vec3d2);
                        arrayList.add(new l1I1IlllIlI((BlockPos)object, direction, vec3d3, d2 + AutoMine.l1IIl11lI(iII1I1III11II11llllIlII, Rotation.ItemFilter(vec3d3, vec3d))));
                    }
                }
            }
        }
        arrayList.sort(Comparator.comparingDouble(l1I1IlllIlI::l1ll1IlIl1I1ll1lII11I1));
        n = 0;
        for (l1I1IlllIlI l1I1IlllIlI2 : arrayList) {
            if (n++ >= 48) break;
            object = this.II1Il11l111II11IIl(l1I1IlllIlI2.pos(), l1I1IlllIlI2.l11Il1ll1lll1ll1lI(), l1I1IlllIlI2.l1Ill1lIl1IIIlI(), vec3d, range, iII1I1III11II11llllIlII);
            if (object == null) continue;
            return object;
        }
        return null;
    }

    private boolean l1lI1llll1l1Illl() {
        ItemStack itemStack;
        PlayerInventory playerInventory = AutoMine.GC.player.getInventory();
        if (!this.I1lII1II111l1lIIIIlIlIl) {
            ItemStack itemStack2 = AutoMine.GC.player.getMainHandStack();
            if (!II1IlllIIl11l.PacketEvent(itemStack2) || AutoMine.IllI1IIIllIll111l(itemStack2) >= 30) {
                return false;
            }
            this.I1lII1II111l1lIIIIlIlIl = true;
            this.l1I1l11111I1Il11ll1 = playerInventory.getSelectedSlot();
            this.llll11l11lII1IlIlIlI1III1 = 2 + ThreadLocalRandom.current().nextInt(3);
            this.I11llll1l1llIII1 = null;
            return true;
        }
        if (this.llll11l11lII1IlIlIlI1III1 > 0) {
            --this.llll11l11lII1IlIlIlI1III1;
            return true;
        }
        ItemStack itemStack3 = itemStack = PlayerInventory.isValidHotbarIndex(this.l1I1l11111I1Il11ll1) ? playerInventory.getStack(this.l1I1l11111I1Il11ll1) : ItemStack.EMPTY;
        if (!II1IlllIIl11l.PacketEvent(itemStack) || AutoMine.IllI1IIIllIll111l(itemStack) >= 150 || itemStack.getDamage() == 0) {
            this.l11llI1Il1lIII1ll1I1I();
            return false;
        }
        if (AutoMine.GC.player.getOffHandStack().isOf(Items.EXPERIENCE_BOTTLE)) {
            if (playerInventory.getSelectedSlot() != this.l1I1l11111I1Il11ll1) {
                playerInventory.setSelectedSlot(this.l1I1l11111I1Il11ll1);
                this.llll11l11lII1IlIlIlI1III1 = 2 + ThreadLocalRandom.current().nextInt(3);
                return true;
            }
            AutoMine.GC.options.useKey.setPressed(true);
            this.I1l11III1I1l1lll11l = true;
            return true;
        }
        this.releaseUse();
        for (int i = 0; i < 9; ++i) {
            if (!playerInventory.getStack(i).isOf(Items.EXPERIENCE_BOTTLE)) continue;
            if (playerInventory.getSelectedSlot() != i) {
                playerInventory.setSelectedSlot(i);
                this.llll11l11lII1IlIlIlI1III1 = 2 + ThreadLocalRandom.current().nextInt(3);
                return true;
            }
            GC.getNetworkHandler().sendPacket(new PlayerActionC2SPacket(PlayerActionC2SPacket.Action.SWAP_ITEM_WITH_OFFHAND, BlockPos.ORIGIN, Direction.DOWN));
            this.llll11l11lII1IlIlIlI1III1 = 6 + ThreadLocalRandom.current().nextInt(4);
            return true;
        }
        Slot slot = l1lII1IllIII.l11IllI1I11(Items.EXPERIENCE_BOTTLE);
        if (slot == null) {
            I11IlIlI1II111IIIlIIlI1l.lI1Il1ll1l1l11III("AutoMine: \u0437\u0430\u043a\u043e\u043d\u0447\u0438\u043b\u0438\u0441\u044c \u043f\u0443\u0437\u044b\u0440\u044c\u043a\u0438 \u043e\u043f\u044b\u0442\u0430");
            this.l11llI1Il1lIII1ll1I1I();
            this.toggle();
            return true;
        }
        l1lII1IllIII.II1Il11l111II11IIl(slot, Hand.OFF_HAND, true);
        this.llll11l11lII1IlIlIlI1III1 = 6 + ThreadLocalRandom.current().nextInt(4);
        return true;
    }

    private l1lll11l1l II1Il11l111II11IIl(Vec3d vec3d, double range, Rotation iII1I1III11II11llllIlII) {
        BlockHitResult blockHitResult = AutoMine.IllI1l1l1(vec3d, range, iII1I1III11II11llllIlII);
        if (blockHitResult == null || blockHitResult.getType() != HitResult.Type.BLOCK) {
            return null;
        }
        BlockPos blockPos = blockHitResult.getBlockPos();
        if (!this.I1IIIlll11l1llIl1ll(blockPos) || !this.lllllll1II111IlII1(blockPos)) {
            return null;
        }
        return new l1lll11l1l(blockPos.toImmutable(), blockHitResult.getPos());
    }

    private boolean MojangApi(BlockPos blockPos, BlockState blockState) {
        return !blockState.isAir() && blockState.getFluidState().isEmpty() && blockState.getHardness(AutoMine.GC.world, blockPos) >= 0.0f && !blockState.isOf(Blocks.OBSIDIAN);
    }

    private void lllI1l1lllIl1l1(BlockPos blockPos) {
        ThreadLocalRandom threadLocalRandom;
        if (this.I11llll1l1llIII1 != null && this.I11llll1l1llIII1.pos().equals(blockPos)) {
            this.I11llll1l1llIII1 = null;
        }
        if ((threadLocalRandom = ThreadLocalRandom.current()).nextFloat() < 0.005f) {
            this.I111l11IIIl111I11lIlllIII = 6 + threadLocalRandom.nextInt(10);
        }
        if (!IIl1III1I1IlllI1IlIllII1l1lIll.II1Il11l111II11IIl(this.II1I1Ill1I1l1, blockPos)) {
            return;
        }
        HashSet<BlockPos> hashSet = new HashSet<BlockPos>();
        for (BlockPos blockPos2 : AutoMine.llII1lI1I1l(blockPos)) {
            if (blockPos2.equals(blockPos) || !IIl1III1I1IlllI1IlIllII1l1lIll.II1Il11l111II11IIl(this.II1I1Ill1I1l1, blockPos2) || AutoMine.GC.world.getBlockState(blockPos2).isAir()) continue;
            hashSet.add(blockPos2);
        }
        if (!hashSet.isEmpty()) {
            this.ll1Il1llll1llII11IIII1IlI1II.add(new IllI1l1l1(hashSet, this.ticks + this.Il1l11II11I(), this.IlIII1l1l1III > 0));
        }
    }

    private boolean isMineAvailable(List<II1Il11l111II11IIl> list) {
        if ((long)list.size() - this.countAirBlocks(list) < 600L) {
            return false;
        }
        return !AutoMine.GC.player.isOnGround() || this.hasReachableBlockByHeight(list);
    }

    private Collection<BlockPos> llI1lIII(BlockPos blockPos) {
        return this.IlIII1l1l1III > 0 ? AutoMine.llII1lI1I1l(blockPos) : List.of(blockPos);
    }

    private static Vec3d II1Il11l111II11IIl(BlockPos blockPos, Direction direction, Vec3d vec3d, Vec3d vec3d2) {
        double range;
        Direction.Axis axis = direction.getAxis();
        double d2 = AutoMine.IllI1l1l1(blockPos, direction);
        double d3 = axis.choose(vec3d2.x, vec3d2.y, vec3d2.z);
        Vec3d vec3d3 = blockPos.toCenterPos();
        if (Math.abs(d3) > 1.0E-4 && (range = (d2 - axis.choose(vec3d.x, vec3d.y, vec3d.z)) / d3) > 0.0) {
            vec3d3 = vec3d.add(vec3d2.multiply(range));
        }
        return AutoMine.II1Il11l111II11IIl(blockPos, direction, MathHelper.clamp(range, 0.2, 0.8), MathHelper.clamp(switch (axis) {
            case Direction.Axis.freeLookClip -> {
                range = vec3d3.y - (double)blockPos.getY();
                yield vec3d3.z - (double)blockPos.getZ();
            }
            case Direction.Axis.Y -> {
                range = vec3d3.x - (double)blockPos.getX();
                yield vec3d3.z - (double)blockPos.getZ();
            }
            default -> {
                range = vec3d3.x - (double)blockPos.getX();
                yield vec3d3.y - (double)blockPos.getY();
            }
        }, 0.2, 0.8));
    }

    private long Il1l11II11I(List list) {
        return 0L;
    }

    private Rotation II1Il11l111II11IIl(l1lll11l1l l1lll11l1l2, Vec3d vec3d, double range, Rotation iII1I1III11II11llllIlII) {
        if (AutoMine.l1I1IlllIlI(AutoMine.IllI1l1l1(vec3d, range, iII1I1III11II11llllIlII), l1lll11l1l2.pos())) {
            return null;
        }
        Rotation iII1I1III11II11llllIlII2 = Rotation.ItemFilter(l1lll11l1l2.l1Ill1lIl1IIIlI(), vec3d);
        return iII1I1III11II11llllIlII.II1Il11l111II11IIl(iII1I1III11II11llllIlII.CosmeticsConfig(iII1I1III11II11llllIlII2));
    }

    private boolean isTrash(ItemStack itemStack) {
        BlockItem blockItem;
        if (itemStack.isEmpty() || itemStack.isOf(Items.PLAYER_HEAD) || itemStack.isOf(Items.TRIPWIRE_HOOK) || this.isBuyerResource(itemStack)) {
            return false;
        }
        Item item = itemStack.getItem();
        return item instanceof BlockItem && !IIl1III1I1IlllI1IlIllII1l1lIll.I1lIIII1III1lIlIl1l((blockItem = (BlockItem)item).getBlock());
    }

    private int Il1l11II11I() {
        PlayerListEntry playerListEntry = GC.getNetworkHandler() == null ? null : GC.getNetworkHandler().getPlayerListEntry(AutoMine.GC.player.getUuid());
        int n = playerListEntry == null ? 100 : playerListEntry.getLatency();
        return MathHelper.clamp(n * 2 / 50 + 4, 4, 30);
    }

    private Slot findTrashSlot() {
        return AutoMine.GC.player.currentScreenHandler.slots.stream().filter(this::isPlayerInventorySlot).filter(slot -> this.isTrash(slot.getStack())).findFirst().orElse(null);
    }

    private void onDrop() {
        int n;
        if (AutoMine.GC.currentScreen == null || !AutoMine.GC.currentScreen.getTitle().getString().toLowerCase(Locale.ROOT).contains("\u0434\u043b\u044f \u043f\u0440\u043e\u0434\u0430\u0436\u0438")) {
            return;
        }
        Object object = AutoMine.GC.player.currentScreenHandler;
        if (!(object instanceof GenericContainerScreenHandler)) {
            return;
        }
        GenericContainerScreenHandler genericContainerScreenHandler = (GenericContainerScreenHandler)object;
        if (this.moveBuyerResources() && (n = this.getContainerSlotCount(genericContainerScreenHandler)) > 0) {
            l1lII1IllIII.II1Il11l111II11IIl(n - 1, 0, SlotActionType.QUICK_MOVE, false);
        }
        if ((object = this.findTrashSlot()) == null) {
            return;
        }
        l1lII1IllIII.II1Il11l111II11IIl((Slot)object, 1, SlotActionType.THROW, false);
    }

    @EventTarget
    @Allow2Generation(level=Allow2Generation.GenerationLevel.FAST)
    public void l1I1IlllIlI(lIlIlI1l1IIl lIlIlI1l1IIl2) {
        BlockHitResult blockHitResult;
        this.lIlIIIllI1llIl111lll11l1IllI = false;
        this.lI1111111I1I111IIlll1I = null;
        if (AutoMine.GC.player == null || this.II1I1Ill1I1l1 == null || this.I1lII1II111l1lIIIIlIlIl || this.I111l11IIIl111I11lIlllIII > 0) {
            return;
        }
        ItemStack itemStack = AutoMine.GC.player.getMainHandStack();
        if (!II1IlllIIl11l.PacketEvent(itemStack) || AutoMine.IllI1IIIllIll111l(itemStack) < 30) {
            return;
        }
        if (AutoMine.GC.attackCooldown > 0) {
            return;
        }
        this.lIlIIIllI1llIl111lll11l1IllI = true;
        HitResult hitResult = AutoMine.GC.crosshairTarget;
        if (hitResult instanceof BlockHitResult && (blockHitResult = (BlockHitResult)hitResult).getType() == HitResult.Type.BLOCK) {
            this.lI1111111I1I111IIlll1I = blockHitResult.getBlockPos().toImmutable();
        }
    }

    private boolean isWaitingForMineData() {
        if (AutoMine.GC.player.age >= 40 && this.mineDataCooldown <= 0) {
            return false;
        }
        if (this.hasLoadedMineBlocks(this.getExpectedMineBounds())) {
            this.mineDataCooldown = 0;
            return false;
        }
        if (this.mineDataCooldown > 0) {
            --this.mineDataCooldown;
        }
        return true;
    }

    private static int IllI1IIIllIll111l(ItemStack itemStack) {
        return itemStack.isDamageable() ? itemStack.getMaxDamage() - itemStack.getDamage() : Integer.MAX_VALUE;
    }

    public void handleWarpTp() {
        if (AutoMine.GC.player.age % 60 == 0) {
            this.sendWarpCommand();
        }
    }

    private static boolean l1I1IlllIlI(BlockPos blockPos, Vec3d vec3d, double range) {
        double d2 = range - 0.3;
        return IIl1III1I1IlllI1IlIllII1l1lIll.l1lll11l1l(vec3d, blockPos) <= d2 * d2;
    }

    private void reconnectToRandomAnarchy() {
        int n;
        this.selectedMine = null;
        this.mineDataCooldown = 0;
        this.combinedMineSwitched = false;
        this.ll1Il1llll1llII11IIII1IlI1II.clear();
        this.II1lI11Il1IlI11l1lI1II1();
        int n2 = Gy.l1lll11l1l().currentAnarchyHere();
        while ((n = ThreadLocalRandom.current().nextInt(1, 64)) == n2 || n == 2 || n == 17 || n == 33 || n == 49) {
        }
        Gy.l1lll11l1l().reconnect(n);
    }

    @Generated
    public ModeSetting getMineMode() {
        return this.mineMode;
    }

    private Rotation CloudPresence(Rotation iII1I1III11II11llllIlII) {
        float f;
        Rotation iII1I1III11II11llllIlII2 = GA.I1IIIII1IIlIIllIlI1I1l1l1lIII();
        l1I11III1lllIII1l l1I11III1lllIII1l2 = iII1I1III11II11llllIlII2.CosmeticsConfig(iII1I1III11II11llllIlII);
        ThreadLocalRandom threadLocalRandom = ThreadLocalRandom.current();
        float f2 = (float)Math.hypot(l1I11III1lllIII1l2.l1llI1lI1l1I1lIIl1lIll(), l1I11III1lllIII1l2.l1llIlI1Il());
        float f3 = 0.0f;
        float f4 = 0.0f;
        if (f2 > 0.2f) {
            f = Math.min(f2 * (0.5f + threadLocalRandom.nextFloat() * 0.18f), 45.0f);
            f3 = l1I11III1lllIII1l2.l1llI1lI1l1I1lIIl1lIll() / f2 * f;
            f4 = l1I11III1lllIII1l2.l1llIlI1Il() / f2 * f * 0.92f;
        }
        f = 7.0f + f2 * 0.2f;
        this.I11l11llIllIllIllI1llII1111l += MathHelper.clamp(f3 - this.I11l11llIllIllIllI1llII1111l, -f, f);
        this.I1l1IIll11l1llIIl11l11l11l11I1 += MathHelper.clamp(f4 - this.I1l1IIll11l1llIIl11l11l11l11I1, -f, f);
        if (f2 <= 0.2f && Math.abs(this.I11l11llIllIllIllI1llII1111l) + Math.abs(this.I1l1IIll11l1llIIl11l11l11l11I1) < 0.3f) {
            this.I1l1IIll11l1llIIl11l11l11l11I1 = 0.0f;
            this.I11l11llIllIllIllI1llII1111l = 0.0f;
            return iII1I1III11II11llllIlII2;
        }
        float f5 = 0.05f + (Math.abs(this.I11l11llIllIllIllI1llII1111l) + Math.abs(this.I1l1IIll11l1llIIl11l11l11l11I1)) * 0.012f;
        float f6 = this.I11l11llIllIllIllI1llII1111l + (float)threadLocalRandom.nextGaussian() * f5 + this.lIll11l1llI11lI1lll1I11ll;
        float f7 = this.I1l1IIll11l1llIIl11l11l11l11I1 + (float)threadLocalRandom.nextGaussian() * f5 * 0.7f + this.lllI1lIIll1lIllIIlI1I1lII111l;
        float f8 = Rotation.IllI11l1III();
        if (!(f8 > 0.0f) || Float.isInfinite(f8)) {
            f8 = 0.15f;
        }
        float f9 = (float)Math.round(f6 / f8) * f8;
        float f10 = (float)Math.round(f7 / f8) * f8;
        this.lIll11l1llI11lI1lll1I11ll = f6 - f9;
        this.lllI1lIIll1lIllIIlI1I1lII111l = f7 - f10;
        return new Rotation(iII1I1III11II11llllIlII2.I1lIlI1lI11I1lIIII() + f9, iII1I1III11II11llllIlII2.lIl11l1I1lllI1I1l() + f10, true);
    }

    @Override
    public void onDisable() {
        if (__avt == 23070) {
            this.lIlIIIllI1llIl111lll11l1IllI = false;
            this.releaseUse();
            if (AutoMine.GC.player != null) {
                this.lIlIllIIlII1III11I11lll11lIll();
            }
            super.onDisable();
            return;
        }
        throw new IllegalStateException();
    }

    private AutoMine() {
    }

    @EventTarget
    @Allow2Generation(level=Allow2Generation.GenerationLevel.FAST)
    public void l1lll11l1l(IIIII1111111I11l1l1I1l1I1lI1l iIIII1111111I11l1l1I1l1I1lI1l) {
        if (AutoMine.GC.player == null || AutoMine.GC.world == null) {
            return;
        }
        ++this.ticks;
        this.lIlIIIllI1llIl111lll11l1IllI = false;
        List<II1Il11l111II11IIl> list = this.onTeleportation();
        if (list == null || this.II1I1Ill1I1l1 == null) {
            this.II1I1Ill1I1l1 = null;
            this.II1lI11Il1IlI11l1lI1II1();
            this.lIlIllIIlII1III11I11lll11lIll();
            return;
        }
        this.lllIlIl1IIIlll1IIIlIl();
        if (this.l1lI1llll1l1Illl() || !this.llI11lIl111l111Ill1IIlI()) {
            this.NetRegionManager(null);
            return;
        }
        if (this.I111l11IIIl111I11lIlllIII > 0) {
            --this.I111l11IIIl111I11lIlllIII;
            this.NetRegionManager(null);
            return;
        }
        Vec3d vec3d = AutoMine.GC.player.getEyePos();
        double range = AutoMine.GC.player.getBlockInteractionRange();
        Rotation iII1I1III11II11llllIlII = GA.I1IIIII1IIlIIllIlI1I1l1l1lIII();
        if (this.I11llll1l1llIII1 != null) {
            this.I11llll1l1llIII1 = this.l1I1IlllIlI(this.I11llll1l1llIII1, vec3d, range, iII1I1III11II11llllIlII);
        }
        if (this.I11llll1l1llIII1 == null) {
            this.I11llll1l1llIII1 = this.II1Il11l111II11IIl(vec3d, range, iII1I1III11II11llllIlII);
        }
        if (this.I11llll1l1llIII1 == null) {
            this.I11llll1l1llIII1 = this.l1I1IlllIlI(vec3d, range, iII1I1III11II11llllIlII);
        }
        this.NetRegionManager(this.I11llll1l1llIII1 == null ? null : this.II1Il11l111II11IIl(this.I11llll1l1llIII1, vec3d, range, iII1I1III11II11llllIlII));
    }

    private static boolean l1I1IlllIlI(BlockHitResult blockHitResult, BlockPos blockPos) {
        return blockHitResult != null && blockHitResult.getType() == HitResult.Type.BLOCK && blockPos.equals(blockHitResult.getBlockPos());
    }

    private static double IllI1l1l1(BlockPos blockPos, Direction direction) {
        int n = direction.getAxis().choose(blockPos.getX(), blockPos.getY(), blockPos.getZ());
        return direction.getDirection() == Direction.AxisDirection.POSITIVE ? (double)(n + 1) : (double)n;
    }

    private boolean I1IIIlll11l1llIl1ll(BlockPos blockPos) {
        return this.II1I1Ill1I1l1 != null && IIl1III1I1IlllI1IlIllII1l1lIll.II1Il11l111II11IIl(this.II1I1Ill1I1l1, blockPos) && this.MojangApi(blockPos, AutoMine.GC.world.getBlockState(blockPos)) && !this.lllIlIIIII1l(blockPos);
    }

    private static List<BlockPos> llII1lI1I1l(BlockPos blockPos) {
        ArrayList<BlockPos> arrayList = new ArrayList<BlockPos>(27);
        for (BlockPos blockPos2 : BlockPos.iterate(blockPos.add(-1, -1, -1), blockPos.add(1, 1, 1))) {
            arrayList.add(blockPos2.toImmutable());
        }
        return arrayList;
    }

    private void l11llI1Il1lIII1ll1I1I() {
        this.releaseUse();
        this.I1lII1II111l1lIIIIlIlIl = false;
        if (PlayerInventory.isValidHotbarIndex(this.l1I1l11111I1Il11ll1) && AutoMine.GC.player.getInventory().getSelectedSlot() != this.l1I1l11111I1Il11ll1) {
            AutoMine.GC.player.getInventory().setSelectedSlot(this.l1I1l11111I1Il11ll1);
        }
    }

    private void II1lI11Il1IlI11l1lI1II1() {
        this.I11llll1l1llIII1 = null;
        this.lI1111111I1I111IIlll1I = null;
        this.lIlIIIllI1llIl111lll11l1IllI = false;
        this.I111l11IIIl111I11lIlllIII = 0;
        this.lllI1lIIll1lIllIIlI1I1lII111l = 0.0f;
        this.lIll11l1llI11lI1lll1I11ll = 0.0f;
        this.I1l1IIll11l1llIIl11l11l11l11I1 = 0.0f;
        this.I11l11llIllIllIllI1llII1111l = 0.0f;
        if (this.I1lII1II111l1lIIIIlIlIl && AutoMine.GC.player != null) {
            this.l11llI1Il1lIII1ll1I1I();
        }
        this.releaseUse();
    }

    private void sendWarpCommand() {
        boolean bl = this.mineMode.lIl11IlII1Ill111llIll("module.autoMine.modeCombined") ? IIl1III1I1IlllI1IlIllII1l1lIll.llI1lIII(true).equals(this.selectedMine) : this.mineMode.lIl11IlII1Ill111llIll("module.autoMine.modeNether");
        GC.getNetworkHandler().sendChatCommand(bl ? "warp mine2" : "warp mine");
        this.mineDataCooldown = 20;
    }

    private boolean lI1ll11IlIl1II1lIlll1I(BlockPos blockPos) {
        return !AutoMine.GC.world.getBlockState(blockPos).getCollisionShape(AutoMine.GC.world, blockPos).isEmpty();
    }

    private void lllIlIl1IIIlll1IIIlIl() {
        if (this.lI1111111I1I111IIlll1I != null && AutoMine.GC.world.getBlockState(this.lI1111111I1I111IIlll1I).isAir()) {
            this.lllI1l1lllIl1l1(this.lI1111111I1I111IIlll1I);
        }
        this.lI1111111I1I111IIlll1I = null;
        Iterator<IllI1l1l1> iterator2 = this.ll1Il1llll1llII11IIII1IlI1II.iterator();
        while (iterator2.hasNext()) {
            IllI1l1l1 illI1l1l1 = iterator2.next();
            illI1l1l1.I1lIl111lIllIlllII1l1I1().removeIf(blockPos -> {
                if (!AutoMine.GC.world.getBlockState((BlockPos)blockPos).isAir()) {
                    return false;
                }
                illI1l1l1.l1IIl1I1 = true;
                return true;
            });
            if (!illI1l1l1.I1lIl111lIllIlllII1l1I1().isEmpty() && this.ticks < illI1l1l1.IlIIIll1ll()) continue;
            this.IlIII1l1l1III = illI1l1l1.l1IIl1I1 ? Math.min(3, this.IlIII1l1l1III + 1) : Math.max(-2, this.IlIII1l1l1III - 1);
            iterator2.remove();
        }
    }

    private l1lll11l1l II1Il11l111II11IIl(BlockPos blockPos, Direction direction, Vec3d vec3d, Vec3d vec3d3, double range, Rotation iII1I1III11II11llllIlII) {
        ArrayList<Vec3d> arrayList = new ArrayList<Vec3d>(llllII1lIlI1III.length + 1);
        arrayList.add(vec3d);
        for (double[] dArray : llllII1lIlI1III) {
            arrayList.add(AutoMine.II1Il11l111II11IIl(blockPos, direction, dArray[0], dArray[1]));
        }
        arrayList.subList(1, arrayList.size()).sort(Comparator.comparingDouble(vec3d2 -> AutoMine.l1IIl11lI(iII1I1III11II11llllIlII, Rotation.ItemFilter(vec3d2, vec3d3))));
        Object object = arrayList.iterator();
        while (object.hasNext()) {
            Vec3d vec3d4 = (Vec3d)object.next();
            if (!this.II1Il11l111II11IIl(blockPos, vec3d4, vec3d3, range)) continue;
            return new l1lll11l1l(blockPos, vec3d4);
        }
        return null;
    }

    private boolean moveBuyerResources() {
        boolean bl = false;
        int n = 0;
        for (Slot slot : AutoMine.GC.player.currentScreenHandler.slots) {
            if (!this.isPlayerInventorySlot(slot) || !this.isBuyerResource(slot.getStack())) continue;
            if (n > 5) break;
            l1lII1IllIII.II1Il11l111II11IIl(slot, 0, SlotActionType.QUICK_MOVE, false);
            ++n;
            bl = true;
        }
        return bl;
    }

    private void NetRegionManager(Rotation iII1I1III11II11llllIlII) {
        Rotation iII1I1III11II11llllIlII2 = iII1I1III11II11llllIlII != null ? iII1I1III11II11llllIlII : GA.I1IIIII1IIlIIllIlI1I1l1l1lIII();
        GA.II1Il11l111II11IIl(new lllllIIII1l1111IllI(iII1I1III11II11llllIlII2, () -> this.CloudPresence(iII1I1III11II11llllIlII2), GB.IIIl11IIII11llIIl111l()), 1, this);
    }

    private boolean isPlayerInventorySlot(Slot slot) {
        ScreenHandler screenHandler = AutoMine.GC.player.currentScreenHandler;
        if (screenHandler instanceof GenericContainerScreenHandler) {
            GenericContainerScreenHandler genericContainerScreenHandler = (GenericContainerScreenHandler)screenHandler;
            int n = this.getContainerSlotCount(genericContainerScreenHandler);
            return slot.inventory == AutoMine.GC.player.getInventory() || slot.id >= n && slot.id < n + 36;
        }
        return slot.inventory == AutoMine.GC.player.getInventory() && slot.id >= 9 && slot.id <= 44;
    }

    private List<II1Il11l111II11IIl> II1Il11l111II11IIl(IIl1III1I1IlllI1IlIllII1l1lIll.II1Il11l111II11IIl iI1Il11l111II11IIl, List<II1Il11l111II11IIl> list) {
        this.II1I1Ill1I1l1 = iI1Il11l111II11IIl;
        return list;
    }

    private void releaseUse() {
        if (!this.I1l11III1I1l1lll11l) {
            return;
        }
        AutoMine.GC.options.useKey.setPressed(false);
        this.I1l11III1I1l1lll11l = false;
    }

    private boolean II1Il11l111II11IIl(BlockPos blockPos, Direction direction, Vec3d vec3d) {
        Vec3i vec3i = direction.getVector();
        Vec3d vec3d2 = blockPos.toCenterPos().add((double)vec3i.getX() * 0.5, (double)vec3i.getY() * 0.5, (double)vec3i.getZ() * 0.5);
        double range = (vec3d.x - vec3d2.x) * (double)vec3i.getX() + (vec3d.y - vec3d2.y) * (double)vec3i.getY() + (vec3d.z - vec3d2.z) * (double)vec3i.getZ();
        if (range <= 0.02) {
            return false;
        }
        return !AutoMine.GC.world.getBlockState(blockPos.offset(direction)).isOpaqueFullCube();
    }

    private static BlockHitResult IllI1l1l1(Vec3d vec3d, double range, Rotation iII1I1III11II11llllIlII) {
        return lIIII11lIIl1.II1Il11l111II11IIl(vec3d, range, iII1I1III11II11llllIlII, false);
    }

    @EventTarget
    public void onPlayerInput(PlayerInputEvent ll1IIl11II2) {
        if (Gy.l1lll11l1l().isActive() || AutoMine.GC.player == null) {
            return;
        }
        ll1IIl11II2.IllI1l1l1(true);
    }

    private boolean lllllll1II111IlII1(BlockPos blockPos) {
        BlockPos blockPos2;
        if (!AutoMine.GC.player.isOnGround()) {
            return true;
        }
        Collection<BlockPos> collection = this.llI1lIII(blockPos);
        if (!collection.contains((blockPos2 = AutoMine.GC.player.getBlockPos()).down())) {
            return true;
        }
        BlockPos.Mutable mutable = blockPos2.down().mutableCopy();
        for (int i = 0; i <= 3; ++i) {
            if (!collection.contains(mutable) && this.lI1ll11IlIl1II1lIlll1I(mutable)) {
                return true;
            }
            mutable.move(Direction.DOWN);
        }
        return false;
    }

    private boolean isBuyerResource(ItemStack itemStack) {
        return !itemStack.isEmpty() && ll111IllllI11I1lIII11ll.contains(itemStack.getItem());
    }

    private int getContainerSlotCount(GenericContainerScreenHandler genericContainerScreenHandler) {
        return Math.min(genericContainerScreenHandler.getInventory().size(), Math.max(0, AutoMine.GC.player.currentScreenHandler.slots.size() - 36));
    }

    private void lIlIllIIlII1III11I11lll11lIll() {
        Rotation iII1I1III11II11llllIlII = GA.II1lllll1Il1Il11II();
        if (iII1I1III11II11llllIlII == null || GA.l111llI1I1lI1IlIlII1IIl1lI() != this) {
            return;
        }
        AutoMine.GC.player.setYaw(iII1I1III11II11llllIlII.I1lIlI1lI11I1lIIII());
        AutoMine.GC.player.setPitch(iII1I1III11II11llllIlII.lIl11l1I1lllI1I1l());
        this.lllI1lIIll1lIllIIlI1I1lII111l = 0.0f;
        this.lIll11l1llI11lI1lll1I11ll = 0.0f;
        this.I1l1IIll11l1llIIl11l11l11l11I1 = 0.0f;
        this.I11l11llIllIllIllI1llII1111l = 0.0f;
    }

    private boolean hasLoadedMineBlocks(IIl1III1I1IlllI1IlIllII1l1lIll.II1Il11l111II11IIl iI1Il11l111II11IIl) {
        for (BlockPos blockPos : BlockPos.iterate(iI1Il11l111II11IIl.lIl1IllII111l111IIIllllll1l1(), iI1Il11l111II11IIl.lI111Il1l1Il(), iI1Il11l111II11IIl.l1llI11IIllII1l1IlII(), iI1Il11l111II11IIl.IIIl11Illl1l11III1(), iI1Il11l111II11IIl.l1ll11ll1III1l1llI(), iI1Il11l111II11IIl.lllIIllllllIIlI1I1())) {
            if (!AutoMine.GC.world.isChunkLoaded(blockPos) || AutoMine.GC.world.getBlockState(blockPos).isAir()) continue;
            return true;
        }
        return false;
    }

    private long countAirBlocks(List<II1Il11l111II11IIl> list) {
        return list.stream().filter(iI1Il11l111II11IIl -> iI1Il11l111II11IIl.state().isAir()).count();
    }

    private double getFillPercentage(List<II1Il11l111II11IIl> list) {
        if (list.isEmpty()) {
            return 0.0;
        }
        return 1.0 - (double)this.countAirBlocks(list) / (double)list.size();
    }

    private List<II1Il11l111II11IIl> onTeleportation() {
        this.II1I1Ill1I1l1 = null;
        if (Gy.l1lll11l1l().isActive()) {
            return null;
        }
        if (Gy.l1lll11l1l().currentAnarchyHere() == -1) {
            this.reconnectToRandomAnarchy();
            return null;
        }
        if (this.isWaitingForMineData()) {
            return null;
        }
        if (this.mineMode.lIl11IlII1Ill111llIll("module.autoMine.modeCombined")) {
            return this.selectCombinedMine();
        }
        this.combinedMineSwitched = false;
        this.selectedMine = null;
        IIl1III1I1IlllI1IlIllII1l1lIll.II1Il11l111II11IIl iI1Il11l111II11IIl = IIl1III1I1IlllI1IlIllII1l1lIll.llI1lIII(this.mineMode.lIl11IlII1Ill111llIll("module.autoMine.modeNether"));
        if (!IIl1III1I1IlllI1IlIllII1l1lIll.II1Il11l111II11IIl(iI1Il11l111II11IIl, AutoMine.GC.world) || this.getMineDistance(iI1Il11l111II11IIl) > 25.0) {
            this.handleWarpTp();
            return null;
        }
        return this.getAvailableMine(iI1Il11l111II11IIl);
    }

    @Allow2Generation(level=Allow2Generation.GenerationLevel.FAST)
    private List<II1Il11l111II11IIl> selectCombinedMine() {
        IIl1III1I1IlllI1IlIllII1l1lIll.II1Il11l111II11IIl iI1Il11l111II11IIl = IIl1III1I1IlllI1IlIllII1l1lIll.llI1lIII(false);
        IIl1III1I1IlllI1IlIllII1l1lIll.II1Il11l111II11IIl iI1Il11l111II11IIl2 = IIl1III1I1IlllI1IlIllII1l1lIll.llI1lIII(true);
        if (!IIl1III1I1IlllI1IlIllII1l1lIll.II1Il11l111II11IIl(iI1Il11l111II11IIl, AutoMine.GC.world) || !IIl1III1I1IlllI1IlIllII1l1lIll.II1Il11l111II11IIl(iI1Il11l111II11IIl2, AutoMine.GC.world)) {
            this.handleWarpTp();
            return null;
        }
        List<II1Il11l111II11IIl> list = this.getArena(iI1Il11l111II11IIl);
        List<II1Il11l111II11IIl> list2 = this.getArena(iI1Il11l111II11IIl2);
        boolean bl = this.isMineAvailable(list);
        boolean bl2 = this.isMineAvailable(list2);
        if (this.selectedMine != null) {
            if (this.getMineDistance(this.selectedMine) > 25.0) {
                this.handleWarpTp();
                return null;
            }
            boolean bl3 = this.selectedMine.equals(iI1Il11l111II11IIl2);
            if (bl3 && bl2) {
                return this.II1Il11l111II11IIl(iI1Il11l111II11IIl2, list2);
            }
            if (!bl3 && bl) {
                return this.II1Il11l111II11IIl(iI1Il11l111II11IIl, list);
            }
            if (this.combinedMineSwitched) {
                this.reconnectToRandomAnarchy();
                return null;
            }
        }
        if (!bl && !bl2) {
            IIl1III1I1IlllI1IlIllII1l1lIll.II1Il11l111II11IIl iI1Il11l111II11IIl3;
            IIl1III1I1IlllI1IlIllII1l1lIll.II1Il11l111II11IIl iI1Il11l111II11IIl4 = iI1Il11l111II11IIl3 = this.selectedMine == null ? iI1Il11l111II11IIl : this.selectedMine;
            if (!IIl1III1I1IlllI1IlIllII1l1lIll.II1Il11l111II11IIl(iI1Il11l111II11IIl3, AutoMine.GC.world) || this.getMineDistance(iI1Il11l111II11IIl3) > 25.0) {
                this.handleWarpTp();
                return null;
            }
            this.reconnectToRandomAnarchy();
            return null;
        }
        IIl1III1I1IlllI1IlIllII1l1lIll.II1Il11l111II11IIl iI1Il11l111II11IIl5 = this.selectedMine;
        boolean bl4 = bl2 && (!bl || this.getFillPercentage(list2) > this.getFillPercentage(list));
        IIl1III1I1IlllI1IlIllII1l1lIll.II1Il11l111II11IIl iI1Il11l111II11IIl6 = this.selectedMine = bl4 ? iI1Il11l111II11IIl2 : iI1Il11l111II11IIl;
        if (!this.selectedMine.equals(iI1Il11l111II11IIl5)) {
            this.combinedMineSwitched = iI1Il11l111II11IIl5 != null;
            this.sendWarpCommand();
            return null;
        }
        return bl4 ? this.II1Il11l111II11IIl(iI1Il11l111II11IIl2, list2) : this.II1Il11l111II11IIl(iI1Il11l111II11IIl, list);
    }

    private boolean I1I1lI111lII1(Vec3d vec3d, Vec3d vec3d2) {
        Box box = new Box(vec3d, vec3d2).expand(1.0);
        for (Entity entity2 : AutoMine.GC.world.getOtherEntities(AutoMine.GC.player, box, entity -> !entity.isSpectator() && entity.canHit())) {
            if (!entity2.getBoundingBox().expand(entity2.getTargetingMargin()).raycast(vec3d, vec3d2).isPresent()) continue;
            return true;
        }
        return false;
    }

    private static double l1IIl11lI(Rotation iII1I1III11II11llllIlII, Rotation iII1I1III11II11llllIlII2) {
        l1I11III1lllIII1l l1I11III1lllIII1l2 = iII1I1III11II11llllIlII.CosmeticsConfig(iII1I1III11II11llllIlII2);
        return (double)Math.abs(l1I11III1lllIII1l2.l1llI1lI1l1I1lIIl1lIll()) + (double)Math.abs(l1I11III1lllIII1l2.l1llIlI1Il()) * 1.5;
    }

    private boolean hasReachableBlockByHeight(List<II1Il11l111II11IIl> list) {
        int n = MathHelper.floor(AutoMine.GC.player.getEyeY() + AutoMine.GC.player.getBlockInteractionRange() - 1.0);
        return list.stream().anyMatch(iI1Il11l111II11IIl -> !iI1Il11l111II11IIl.state().isAir() && !iI1Il11l111II11IIl.state().isOf(Blocks.OBSIDIAN) && iI1Il11l111II11IIl.pos().getY() <= n);
    }

    private boolean lllIlIIIII1l(BlockPos blockPos) {
        for (IllI1l1l1 illI1l1l1 : this.ll1Il1llll1llII11IIII1IlI1II) {
            if (!illI1l1l1.lII1IlI11I1111IlI1llIlIllIlIl() || !illI1l1l1.I1lIl111lIllIlllII1l1I1().contains(blockPos)) continue;
            return true;
        }
        return false;
    }

    private static int __aetherealVaultGate() {
        return 23070;
    }

    public static final class l1lll11l1l
    {
        private final BlockPos lll1lIII11IIlIl1l1ll11I1lIl1;
        private final Vec3d l11l111l111lll;
        private static final int __avt = 23070;

        public Vec3d l1Ill1lIl1IIIlI() {
            return this.l11l111l111lll;
        }

        private static int __aetherealVaultGate() {
            return 23070;
        }

        public BlockPos pos() {
            return this.lll1lIII11IIlIl1l1ll11I1lIl1;
        }

        private l1lll11l1l(BlockPos blockPos, Vec3d vec3d) {
            this.lll1lIII11IIlIl1l1ll11I1lIl1 = blockPos;
            this.l11l111l111lll = vec3d;
        }
    }

    public static final class l1I1IlllIlI
    {
        private final BlockPos l1Ill111l1l11lll1Il1lII1;
        private final Direction l1lIlIII1llIIlIl111IIl1l;
        private final Vec3d I1111lIl1l111llII1II;
        private final double lI1111l1Ill11l;
        private static final int __avt = 23070;

        private static int __aetherealVaultGate() {
            return 23070;
        }

        public Vec3d l1Ill1lIl1IIIlI() {
            return this.I1111lIl1l111llII1II;
        }

        private l1I1IlllIlI(BlockPos blockPos, Direction direction, Vec3d vec3d, double range) {
            this.l1Ill111l1l11lll1Il1lII1 = blockPos;
            this.l1lIlIII1llIIlIl111IIl1l = direction;
            this.I1111lIl1l111llII1II = vec3d;
            this.lI1111l1Ill11l = range;
        }

        public Direction l11Il1ll1lll1ll1lI() {
            return this.l1lIlIII1llIIlIl111IIl1l;
        }

        public BlockPos pos() {
            return this.l1Ill111l1l11lll1Il1lII1;
        }

        public double l1ll1IlIl1I1ll1lII11I1() {
            return this.lI1111l1Ill11l;
        }
    }

    public static final class IllI1l1l1 {
        private final Set<BlockPos> Il1111Ill1IlIIII1I11Il;
        private final int l11I11II1I1llII1l1lIl1Il1;
        private final boolean lI11l11I1111I1I1I1IlIll11Il;
        private boolean l1IIl1I1;
        private static final int __avt = 23070;

        boolean lII1IlI11I1111IlI1llIlIllIlIl() {
            return this.lI11l11I1111I1I1I1IlIll11Il;
        }

        private static int __aetherealVaultGate() {
            return 23070;
        }

        int IlIIIll1ll() {
            if (__avt == 23070) {
                return this.l11I11II1I1llII1l1lIl1Il1;
            }
            throw new IllegalStateException();
        }

        private IllI1l1l1(Set<BlockPos> set, int n, boolean bl) {
            this.Il1111Ill1IlIIII1I11Il = set;
            this.l11I11II1I1llII1l1lIl1Il1 = n;
            this.lI11l11I1111I1I1I1IlIll11Il = bl;
        }

        Set<BlockPos> I1lIl111lIllIlllII1l1I1() {
            if (__avt == 23070) {
                return this.Il1111Ill1IlIIII1I11Il;
            }
            throw new IllegalStateException();
        }
    }

    public static final class II1Il11l111II11IIl
    {
        private final BlockPos II1IlI11llIII11IIl1lIIlIII;
        private final BlockState llllI1ll1Ill11llI11lIll;
        private static final int __avt = 23070;

        private II1Il11l111II11IIl(BlockPos blockPos, BlockState blockState) {
            this.II1IlI11llIII11IIl1lIIlIII = blockPos;
            this.llllI1ll1Ill11llI11lIll = blockState;
        }

        public BlockPos pos() {
            return this.II1IlI11llIII11IIl1lIIlIII;
        }

        private static int __aetherealVaultGate() {
            return 23070;
        }

        public BlockState state() {
            return this.llllI1ll1Ill11llI11lIll;
        }
    }
}

