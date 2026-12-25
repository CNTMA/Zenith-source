/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  project.weye.metadata.Allow2Generation
 *  project.weye.metadata.Allow2Generation$GenerationLevel
 */
package org.zenith.client.modules.impl.movement;

import com.darkmagician6.eventapi.EventTarget;
import java.util.Queue;
import java.util.concurrent.ConcurrentLinkedQueue;
import net.minecraft.network.packet.Packet;
import net.minecraft.network.packet.c2s.play.ChatMessageC2SPacket;
import net.minecraft.network.packet.c2s.play.CommandExecutionC2SPacket;
import net.minecraft.network.packet.s2c.play.BlockUpdateS2CPacket;
import net.minecraft.network.packet.s2c.play.GameMessageS2CPacket;
import net.minecraft.network.packet.s2c.play.HealthUpdateS2CPacket;
import net.minecraft.util.Hand;
import net.minecraft.util.hit.BlockHitResult;
import net.minecraft.util.hit.HitResult;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.Box;
import net.minecraft.util.math.Direction;
import net.minecraft.util.math.Vec3d;
import org.zenith.I11IlIlI1II111IIIlIIlI1l;
import org.zenith.PreRenderTickEvent;
import org.zenith.I1I111ll;
import org.zenith.ModuleInfo;
import org.zenith.ModuleCategory;
import org.zenith.SimulatedPlayerInput;
import org.zenith.II1Il11l111II11IIl;
import org.zenith.Rotation;
import org.zenith.IIIII1111111I11l1l1I1l1I1lI1l;
import org.zenith.NumberSetting;
import org.zenith.IllIlII1l1IIII11lllll1III1;
import org.zenith.Module;
import org.zenith.client.modules.impl.combat.Backtrack;
import org.zenith.l1I11III1lllIII1l;
import org.zenith.PlayerTickEvent;
import org.zenith.PlayerInputEvent;
import org.zenith.ll1ll1l11l1lllIIIIl1;
import org.zenith.PacketEvent;
import org.zenith.ModeSetting;
import org.zenith.Render3DEvent;
import org.zenith.lllllIIII1l1111IllI;
import project.weye.metadata.Allow2Generation;

@ModuleInfo(name="CastleFly", description="module.flybypass.description", category=ModuleCategory.MOVEMENT)
@Allow2Generation(level=Allow2Generation.GenerationLevel.FAST)
public final class FlyBypass
extends Module {
    public static final FlyBypass IIl1Il11l11lllIllI1lI11I1l1Il;
    private IllIlII1l1IIII11lllll1III1.II1Il11l111II11IIl llIIlI111I1IlllI;
    private ModeSetting Il1IIlIlIIIl1l1llI = new ModeSetting("module.flyBypass.mode", "module.flyBypass.mode.desc", "module.flyBypass.safeMode", "module.flyBypass.riskMode");
    private boolean Il1l11II1l1ll1 = false;
    private int lI1l1l111ll;
    private final NumberSetting delay = new NumberSetting("module.flyBypass.delay", 500.0f, 50.0f, 1000.0f, 50.0f, "module.flyBypass.delay.desc", "ms");
    private final Queue<Backtrack.II1Il11l111II11IIl> l1IlllIl11I1I11l11IlIllI111lII = new ConcurrentLinkedQueue<Backtrack.II1Il11l111II11IIl>();
    private BlockHitResult IlI1I11Ill1 = null;
    int IIl1111llIIIl1lII1lIlI = 0;
    private static final int __avt = 23070;

    @EventTarget
    public void onPlayerTick(PlayerTickEvent lIIlll1lII1lIl1IIII1II1I2) {
        if (this.IIl1111llIIIl1lII1lIlI > 0) {
            --this.IIl1111llIIIl1lII1lIlI;
            return;
        }
        if (this.Il1IIlIlIIIl1l1llI.lI1IlIl1I11II111l11l(0)) {
            BlockHitResult blockHitResult;
            HitResult hitResult = FlyBypass.GC.crosshairTarget;
            if (hitResult instanceof BlockHitResult && (blockHitResult = (BlockHitResult)hitResult).getType() == HitResult.Type.BLOCK) {
                IllIlII1l1IIII11lllll1III1.II1Il11l111II11IIl(0.0, Gy.PotionItemFilter().I1IIIII1IIlIIllIlI1I1l1l1lIII().IlII1lII1lIIIll((float)Math.random(), (float)Math.random()));
                IllIlII1l1IIII11lllll1III1.II1Il11l111II11IIl(0.0, Gy.PotionItemFilter().I1IIIII1IIlIIllIlI1I1l1l1lIII().IlII1lII1lIIIll((float)Math.random(), (float)Math.random()));
                IllIlII1l1IIII11lllll1III1.II1Il11l111II11IIl(blockHitResult, Hand.MAIN_HAND);
                this.IIl1111llIIIl1lII1lIlI = 2;
            }
        } else {
            Object object = FlyBypass.GC.crosshairTarget;
            if (object instanceof BlockHitResult) {
                BlockHitResult blockHitResult = (BlockHitResult)object;
                if (this.llIIlI111I1IlllI != null && this.llIIlI111I1IlllI.llIllI1IIIIlll1lIlI1l11I().equals(blockHitResult.getBlockPos())) {
                    BlockPos blockPos;
                    object = FlyBypass.GC.player.getEyePos();
                    if (!FlyBypass.II1Il11l111II11IIl((Vec3d)object, blockPos = blockHitResult.getBlockPos().offset(this.llIIlI111I1IlllI.l1I11l11Il11III1III1()), this.llIIlI111I1IlllI.l1I11l11Il11III1III1())) {
                        return;
                    }
                    IllIlII1l1IIII11lllll1III1.II1Il11l111II11IIl(new BlockHitResult(this.llIIlI111I1IlllI.llIllI1IIIIlll1lIlI1l11I().toCenterPos().add((float)(Math.random() / 2.0)), this.llIIlI111I1IlllI.l1I11l11Il11III1III1(), this.llIIlI111I1IlllI.llIllI1IIIIlll1lIlI1l11I(), false), Hand.MAIN_HAND);
                    this.IIl1111llIIIl1lII1lIlI = 1;
                }
            }
        }
    }

    static {
        __avt = FlyBypass.__aetherealVaultGate();
        IIl1Il11l11lllIllI1lI11I1l1Il = new FlyBypass();
    }

    @Override
    public void onEnable() {
        if (__avt == 23070) {
            this.Il1l11II1l1ll1 = false;
            super.onEnable();
            I11IlIlI1II111IIIlIIlI1l.lI1Il1ll1l1l11III("\u0414\u043b\u044f \u0440\u0430\u0431\u043e\u0442\u044b \u0434\u0435\u0440\u0436\u0438\u0442\u0435 \u041b\u042e\u0411\u041e\u0419 \u0431\u043b\u043e\u043a \u0440\u0443\u043a\u0430\u0445");
            return;
        }
        throw new IllegalStateException();
    }

    @EventTarget
    public void I1lIIII1III1lIlIl1l(IIIII1111111I11l1l1I1l1I1lI1l iIIII1111111I11l1l1I1l1I1lI1l) {
        Object object;
        this.IlI1I11Ill1 = null;
        Object object2 = FlyBypass.GC.crosshairTarget;
        if (object2 instanceof BlockHitResult) {
            object = (BlockHitResult)object2;
            this.IlI1I11Ill1 = object;
        }
        if (this.Il1IIlIlIIIl1l1llI.lI1IlIl1I11II111l11l(0)) {
            GA.II1Il11l111II11IIl(new lllllIIII1l1111IllI(GA.I1IIIII1IIlIIllIlI1I1l1l1lIII().II1Il11l111II11IIl(new l1I11III1lllIII1l(0.0f, 900.0f)), () -> GB.II1Il11l111II11IIl(GB.IIIl11IIII11llIIl111l(), GA.I1IIIII1IIlIIllIlI1I1l1l1lIII().II1Il11l111II11IIl(new l1I11III1lllIII1l(0.0f, 900.0f))), GB.IIIl11IIII11llIIl111l()), 20, this, 2);
            return;
        }
        this.llIIlI111I1IlllI = null;
        if (FlyBypass.GC.options.jumpKey.isPressed() && !ll1ll1l11l1lllIIIIl1.l1I111llIlI11l()) {
            this.lI1l1l111ll = (int)Math.floor(FlyBypass.GC.player.getY() - 1.0);
        }
        object = SimulatedPlayerInput.HandRotationConfig(2);
        object2 = new BlockPos((int)Math.floor(((SimulatedPlayerInput)object).Ill1l1lI11Ill().x), (int)Math.floor(FlyBypass.GC.player.getY() - 1.0), (int)Math.floor(((SimulatedPlayerInput)object).Ill1l1lI11Ill().z));
        this.llIIlI111I1IlllI = this.I1II1Il1I1ll11Il1I1llI11((BlockPos)object2);
        if (this.llIIlI111I1IlllI == null) {
            return;
        }
        BlockHitResult blockHitResult = new BlockHitResult(new Vec3d((double)this.llIIlI111I1IlllI.llIllI1IIIIlll1lIlI1l11I().getX() + 0.5, (double)this.llIIlI111I1IlllI.llIllI1IIIIlll1lIlI1l11I().getY() + 0.5, (double)this.llIIlI111I1IlllI.llIllI1IIIIlll1lIlI1l11I().getZ() + 0.5), this.llIIlI111I1IlllI.l1I11l11Il11III1III1(), this.llIIlI111I1IlllI.llIllI1IIIIlll1lIlI1l11I(), false);
        Rotation iII1I1III11II11llllIlII = I1I111ll.lI1lIIlIIll1(blockHitResult.getPos());
        GA.II1Il11l111II11IIl(new lllllIIII1l1111IllI(iII1I1III11II11llllIlII, () -> GB.II1Il11l111II11IIl(GB.IIIl11IIII11llIIl111l(), iII1I1III11II11llllIlII), GB.IIIl11IIII11llIIl111l()), 20, this, 1);
    }

    @EventTarget
    public void onRender3D(Render3DEvent lllIll11l1lll1III1llI11ll12) {
    }

    public static boolean II1Il11l111II11IIl(Vec3d vec3d, BlockPos blockPos, Direction direction) {
        Box box;
        double range = Double.MAX_VALUE;
        double d2 = Double.MIN_VALUE;
        Box box2 = new Box(vec3d.x, FlyBypass.GC.player.getY() - 1.0, vec3d.z, vec3d.x, vec3d.y + d2, vec3d.z);
        if (box2.intersects(box = new Box(blockPos.offset(direction)))) {
            return true;
        }
        return switch (direction) {
            default -> throw new MatchException(null, null);
            case Direction.NORTH -> {
                if (box2.minZ > box.minZ) {
                    yield true;
                }
                yield false;
            }
            case Direction.SOUTH -> {
                if (box2.maxZ < box.maxZ) {
                    yield true;
                }
                yield false;
            }
            case Direction.EAST -> {
                if (box2.maxX < box.maxX) {
                    yield true;
                }
                yield false;
            }
            case Direction.WEST -> {
                if (box2.minX > box.minX) {
                    yield true;
                }
                yield false;
            }
            case Direction.UP -> {
                if (box2.maxY < box.maxY) {
                    yield true;
                }
                yield false;
            }
            case Direction.DOWN -> box2.minY > box.minY;
        };
    }

    @EventTarget(value=0)
    public void onPlayerInput(PlayerInputEvent ll1IIl11II2) {
        ll1ll1l11l1lllIIIIl1.II1Il11l111II11IIl(ll1IIl11II2, II1Il11l111II11IIl.l1I1IlllIlI().PotionItemFilter().I1IIIII1IIlIIllIlI1I1l1l1lIII().I1lIlI1lI11I1lIIII(), I1I111ll.IIlI1I1IIl1IllllllI1IIIl().I1lIlI1lI11I1lIIII());
    }

    @EventTarget
    public void onPreRenderTick(PreRenderTickEvent i11l111IlllIll) {
        long tracers = System.currentTimeMillis();
        if (FlyBypass.GC.world == null || FlyBypass.GC.player == null) {
            this.l1IlllIl11I1I11l11IlIllI111lII.clear();
        }
        try {
            this.l1IlllIl11I1I11l11IlIllI111lII.removeIf(iI1Il11l111II11IIl -> {
                boolean bl;
                boolean bl2 = bl = tracers - iI1Il11l111II11IIl.getTime() >= (long)(this.delay.IlIIl1IIl1IlI1IIl1Il1() * 2.0f);
                if (bl || FlyBypass.GC.world == null || this.Il1l11II1l1ll1) {
                    try {
                        iI1Il11l111II11IIl.lII11l1II11lllI111I1l1I1l1().apply(GC.getNetworkHandler());
                    }
                    catch (Throwable throwable) {
                        // empty catch block
                    }
                    return true;
                }
                return false;
            });
        }
        catch (Exception exception) {
            exception.printStackTrace();
        }
        if (this.Il1l11II1l1ll1) {
            this.Il1l11II1l1ll1 = false;
            super.onDisable();
        }
    }

    @Override
    public void onDisable() {
        if (__avt == 23070) {
            this.Il1l11II1l1ll1 = true;
            return;
        }
        throw new IllegalStateException();
    }

    private IllIlII1l1IIII11lllll1III1.II1Il11l111II11IIl I1II1Il1I1ll11Il1I1llI11(BlockPos blockPos) {
        IllIlII1l1IIII11lllll1III1.II1Il11l111II11IIl iI1Il11l111II11IIl = null;
        iI1Il11l111II11IIl = IllIlII1l1IIII11lllll1III1.RenderScreenEvent(blockPos);
        if (iI1Il11l111II11IIl != null) {
            return iI1Il11l111II11IIl;
        }
        iI1Il11l111II11IIl = IllIlII1l1IIII11lllll1III1.RenderScreenEvent(blockPos.add(-1, 0, 0));
        if (iI1Il11l111II11IIl != null) {
            return iI1Il11l111II11IIl;
        }
        iI1Il11l111II11IIl = IllIlII1l1IIII11lllll1III1.RenderScreenEvent(blockPos.add(1, 0, 0));
        if (iI1Il11l111II11IIl != null) {
            return iI1Il11l111II11IIl;
        }
        iI1Il11l111II11IIl = IllIlII1l1IIII11lllll1III1.RenderScreenEvent(blockPos.add(0, 0, 1));
        if (iI1Il11l111II11IIl != null) {
            return iI1Il11l111II11IIl;
        }
        iI1Il11l111II11IIl = IllIlII1l1IIII11lllll1III1.RenderScreenEvent(blockPos.add(0, 0, -1));
        if (iI1Il11l111II11IIl != null) {
            return iI1Il11l111II11IIl;
        }
        iI1Il11l111II11IIl = IllIlII1l1IIII11lllll1III1.RenderScreenEvent(blockPos.add(-2, 0, 0));
        if (iI1Il11l111II11IIl != null) {
            return iI1Il11l111II11IIl;
        }
        iI1Il11l111II11IIl = IllIlII1l1IIII11lllll1III1.RenderScreenEvent(blockPos.add(2, 0, 0));
        if (iI1Il11l111II11IIl != null) {
            return iI1Il11l111II11IIl;
        }
        iI1Il11l111II11IIl = IllIlII1l1IIII11lllll1III1.RenderScreenEvent(blockPos.add(0, 0, 2));
        if (iI1Il11l111II11IIl != null) {
            return iI1Il11l111II11IIl;
        }
        iI1Il11l111II11IIl = IllIlII1l1IIII11lllll1III1.RenderScreenEvent(blockPos.add(0, 0, -2));
        if (iI1Il11l111II11IIl != null) {
            return iI1Il11l111II11IIl;
        }
        iI1Il11l111II11IIl = IllIlII1l1IIII11lllll1III1.RenderScreenEvent(blockPos.add(0, -1, 0));
        if (iI1Il11l111II11IIl != null) {
            return iI1Il11l111II11IIl;
        }
        iI1Il11l111II11IIl = IllIlII1l1IIII11lllll1III1.RenderScreenEvent(blockPos.add(1, -1, 0));
        if (iI1Il11l111II11IIl != null) {
            return iI1Il11l111II11IIl;
        }
        iI1Il11l111II11IIl = IllIlII1l1IIII11lllll1III1.RenderScreenEvent(blockPos.add(-1, -1, 0));
        if (iI1Il11l111II11IIl != null) {
            return iI1Il11l111II11IIl;
        }
        iI1Il11l111II11IIl = IllIlII1l1IIII11lllll1III1.RenderScreenEvent(blockPos.add(0, -1, 1));
        if (iI1Il11l111II11IIl != null) {
            return iI1Il11l111II11IIl;
        }
        return IllIlII1l1IIII11lllll1III1.RenderScreenEvent(blockPos.add(0, -1, -1));
    }

    private boolean l1IIIIl1lII1IlIIIll1(double range, double d2) {
        return !FlyBypass.GC.world.getBlockCollisions(FlyBypass.GC.player, FlyBypass.GC.player.getBoundingBox().expand(-0.1, 0.0, -0.1).offset(range, -2.0, d2)).iterator().hasNext();
    }

    public void II1tI11I() {
    }

    private FlyBypass() {
    }

    private static int __aetherealVaultGate() {
        return 23070;
    }

    @EventTarget
    public void onPacket(PacketEvent lll111l12) {
        if (!lll111l12.Ill1ll1I11l1lllIIl() || lll111l12.isCancelled()) {
            return;
        }
        try {
            Packet<?> packet = lll111l12.lII11l1II11lllI111I1l1I1l1();
            if (this.l1IlllIl11I1I11l11IlIllI111lII.isEmpty() && FlyBypass.GC.world == null) {
                return;
            }
            if (packet instanceof ChatMessageC2SPacket || packet instanceof HealthUpdateS2CPacket || packet instanceof GameMessageS2CPacket || packet instanceof CommandExecutionC2SPacket) {
                return;
            }
            lll111l12.cancel();
            Vec3d vec3d = null;
            if (packet instanceof BlockUpdateS2CPacket) {
                BlockUpdateS2CPacket blockUpdateS2CPacket = (BlockUpdateS2CPacket)packet;
                vec3d = new Vec3d(blockUpdateS2CPacket.getPos());
            }
            this.l1IlllIl11I1I11l11IlIllI111lII.add(new Backtrack.II1Il11l111II11IIl(packet, vec3d));
        }
        catch (Exception exception) {
            exception.printStackTrace();
        }
    }
}

