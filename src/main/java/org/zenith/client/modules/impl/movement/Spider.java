/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  lombok.Generated
 *  project.weye.metadata.Allow2Generation
 *  project.weye.metadata.Allow2Generation$GenerationLevel
 */
package org.zenith.client.modules.impl.movement;

import com.darkmagician6.eventapi.EventTarget;
import java.util.Locale;
import java.util.stream.Stream;
import lombok.Generated;
import net.minecraft.block.BedBlock;
import net.minecraft.block.BellBlock;
import net.minecraft.block.Block;
import net.minecraft.block.BlockState;
import net.minecraft.block.CakeBlock;
import net.minecraft.block.CandleCakeBlock;
import net.minecraft.block.CaveVinesBodyBlock;
import net.minecraft.block.CaveVinesHeadBlock;
import net.minecraft.block.ChiseledBookshelfBlock;
import net.minecraft.block.ComposterBlock;
import net.minecraft.block.DecoratedPotBlock;
import net.minecraft.block.FlowerPotBlock;
import net.minecraft.block.JukeboxBlock;
import net.minecraft.block.LeverBlock;
import net.minecraft.block.NoteBlock;
import net.minecraft.block.RespawnAnchorBlock;
import net.minecraft.block.SignBlock;
import net.minecraft.block.SweetBerryBushBlock;
import net.minecraft.client.network.ServerInfo;
import net.minecraft.entity.effect.StatusEffectInstance;
import net.minecraft.entity.effect.StatusEffects;
import net.minecraft.item.BlockItem;
import net.minecraft.item.Item;
import net.minecraft.item.ItemStack;
import net.minecraft.item.Items;
import net.minecraft.network.packet.Packet;
import net.minecraft.network.packet.c2s.play.PlayerMoveC2SPacket;
import net.minecraft.network.packet.s2c.play.ScreenHandlerSlotUpdateS2CPacket;
import net.minecraft.registry.Registries;
import net.minecraft.registry.tag.BlockTags;
import net.minecraft.screen.ScreenHandler;
import net.minecraft.screen.slot.Slot;
import net.minecraft.text.Text;
import net.minecraft.util.ActionResult;
import net.minecraft.util.Hand;
import net.minecraft.util.Identifier;
import net.minecraft.util.hit.BlockHitResult;
import net.minecraft.util.hit.HitResult;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.Box;
import net.minecraft.util.math.Direction;
import net.minecraft.util.math.Vec3d;
import net.minecraft.util.shape.VoxelShape;
import net.minecraft.world.RaycastContext;
import org.zenith.I111Ill1lIllIIIl;
import org.zenith.I11II1lllIIlllII1I1;
import org.zenith.I1I111ll;
import org.zenith.ModuleInfo;
import org.zenith.ModuleCategory;
import org.zenith.I1lIl1llIIllI1llI1l;
import org.zenith.SimulatedPlayerInput;
import org.zenith.ButtonSetting;
import org.zenith.II1Il11l111II11IIl;
import org.zenith.Rotation;
import org.zenith.IIIII1111111I11l1l1I1l1I1lI1l;
import org.zenith.Il1111IIl1I1lll1I11IlI;
import org.zenith.NumberSetting;
import org.zenith.MovementPacketEvent;
import org.zenith.IllI1IIIllIll111l;
import org.zenith.IllIlII1l1IIII11lllll1III1;
import org.zenith.Module;
import org.zenith.StringSetting;
import org.zenith.l1lII1IllIII;
import org.zenith.BooleanSetting;
import org.zenith.ClientTickEvent;
import org.zenith.PlayerTickEvent;
import org.zenith.lIlIlI1l1IIl;
import org.zenith.PlayerInputEvent;
import org.zenith.ll1ll1l11l1lllIIIIl1;
import org.zenith.PacketEvent;
import org.zenith.lll1I1IIlllI11lI11IIlllI;
import org.zenith.ModeSetting;
import org.zenith.lllllIIII1l1111IllI;
import project.weye.metadata.Allow2Generation;

@ModuleInfo(name="Spider", category=ModuleCategory.MOVEMENT, description="module.spider.description")
@Allow2Generation(level=Allow2Generation.GenerationLevel.FAST)
public final class Spider
extends Module {
    public static final Spider II11I1I11lIlllI11IlI1IIII;
    private static final double I1IlIllIllIlllI1IlIIl1Il1 = (double)0.3f;
    private static final int lIIIII1llI1I11l1IIl1IlI1 = 44;
    private static final float l11l1llIll1 = 8.0f;
    private static final int Illlll1l1l11lll1Ill = 20;
    private static final Direction[] lIl1lIl1I1Ill1I;
    private final ModeSetting mode = new ModeSetting("module.spider.mode", "module.spider.mode.desc");
    private final ModeSetting.II1Il11l111II11IIl lI1IIII11IlllI11I = new ModeSetting.II1Il11l111II11IIl(this.mode, "module.spider.mode.blocks").IIllI1lIlI11II1IllI();
    private final ModeSetting.II1Il11l111II11IIl lll1llI11I1I11lIIIIIIlIl1 = new ModeSetting.II1Il11l111II11IIl(this.mode, "module.spider.mode.water");
    private final ModeSetting.II1Il11l111II11IIl IlI1llIlI1l1l1l11111I = new ModeSetting.II1Il11l111II11IIl(this.mode, "module.spider.mode.head");
    private final ModeSetting.II1Il11l111II11IIl llI11IIII1I = new ModeSetting.II1Il11l111II11IIl(this.mode, "module.spider.mode.funtime");
    private final NumberSetting maxJumps = new NumberSetting("module.spider.maxJumps", 3.0f, 2.0f, 8.0f, 1.0f, "module.spider.maxJumps.desc", "", () -> this.llI11IIII1I.isSelected(), null);
    private final BooleanSetting place = new BooleanSetting("module.spider.place", false, () -> this.llI11IIII1I.isSelected());
    private final ButtonSetting chooseItem = new ButtonSetting("module.spider.chooseItem", this::ll1lI1llI1l);
    private final StringSetting item2 = new StringSetting("module.spider.item", "", "", () -> false);
    private I1lIl1llIIllI1llI1l IlII1I1IlIIll1II;
    private Rotation lllI11l1IlllllIIl1llI111I1I1l;
    private BlockHitResult Ill11I1lllIl;
    private int IIll11I1llllI1I1III1I1l1II1lII;
    private int l1I1l1l1Il1llII1l111;
    private long lI1l11I1I1I1l11IlIIlll1;
    private long lIIllIlII1II1llIl;
    private boolean Il11l1IIIl1lIl11lII;
    private boolean I1ll1l1lllI1IIIl11l1I;
    private long II1I11IIIIll1;
    private int ll1III111I11l11lIII11l1I1 = -1;
    private int I1l1l11I1l1I1I1lI1lII1Il1IlI = -1;
    private boolean l1IIII1lIl1IIII11;
    private Slot lllI1I1Il11l1lIlll11lII;
    private static final int __avt = 23070;

    @Generated
    public NumberSetting I11IlllIIlII1Il1I1I1II1lIIl() {
        return this.maxJumps;
    }

    @Generated
    public StringSetting llllI1ll111I1l1lI1Ill11() {
        return this.item2;
    }

    private void I11IlIl1111l11I1II11lIl11I11l() {
        Object object;
        if (this.IlII1I1IlIIll1II != null && this.IlII1I1IlIIll1II.Globals()) {
            this.IlII1I1IlIIll1II = null;
            this.I1ll1l1lllI1IIIl11l1I = false;
        } else if (this.IlII1I1IlIIll1II != null && !this.IlII1I1IlIIll1II.Il1l11l1llll1IIIIIl1lI()) {
            this.IlII1I1IlIIll1II.lllIllIII1I11II1lIIll1IIlIll();
            this.IlII1I1IlIIll1II = null;
            this.I1ll1l1lllI1IIIl11l1I = false;
            this.l1I1l1l1Il1llII1l111 = 0;
        }
        if (this.IlII1I1IlIIll1II != null && this.IlII1I1IlIIll1II.Il1Il1llIllIIl11lI1ll1I1()) {
            return;
        }
        if (this.IlII1I1IlIIll1II == null) {
            this.IlII1I1IlIIll1II = new I1lIl1llIIllI1llI1l();
        }
        if (!this.IlII1I1IlIIll1II.I1l1I111Il1l1111IIl1Il()) {
            return;
        }
        if (this.IlII1I1IlIIll1II.IlIII1lIllIl11I1II11l1I() && this.IlII1I1IlIIll1II.IlIlIllII11Il1IIIl1() != Spider.GC.player.getInventory().getSelectedSlot()) {
            this.IlII1I1IlIIll1II.llI1Il111l11l1IlI();
            return;
        }
        if (!this.I1ll1l1lllI1IIIl11l1I) {
            object = Spider.GC.player.getStatusEffect(StatusEffects.JUMP_BOOST);
            if (object == null || ((StatusEffectInstance)object).getDuration() <= 200) {
                this.IlII1I1IlIIll1II.IIl11IIll1II11lI1lI1Il();
            }
            this.I1ll1l1lllI1IIIl11l1I = true;
        }
        if (!Spider.lIIl11l111lIIl1ll(this.lI1l11I1I1I1l11IlIIlll1, 100L) || this.Il11l1IIIl1lIl11lII || this.Ill11I1lllIl != null) {
            return;
        }
        object = Spider.GC.player.getBoundingBox().contract(1.0E-5);
        I11II1lllIIlllII1I1.II1Il11l111II11IIl iI1Il11l111II11IIl = I11II1lllIIlllII1I1.II1Il11l111II11IIl(Spider.GC.player, GA.I1IIIII1IIlIIllIlI1I1l1l1lIII().I1lIlI1lI11I1lIIII());
        if (this.maxJumps.IlIIl1IIl1IlI1IIl1Il1() < 8.0f && (this.IIIlll111l111((Box)object) || this.IlII1I1IlIIll1II.Il1III1I1I() && !Spider.GC.player.hasStatusEffect(StatusEffects.JUMP_BOOST) || iI1Il11l111II11IIl.l11lIIl11IIllll1Il() > 0.0 || this.l1I1l1l1Il1llII1l111 >= Math.round(this.maxJumps.IlIIl1IIl1IlI1IIl1Il1()) - 1)) {
            return;
        }
        Item item = this.llIllIl11lIllIl1lI1();
        if (item == Items.AIR) {
            this.notice("module.spider.notice.noItem");
            this.IlII1I1IlIIll1II.llI1Il111l11l1IlI();
            return;
        }
        if (!this.IlII1I1IlIIll1II.l1IIl11lI(item)) {
            this.notice("module.spider.notice.notFound");
            this.IlII1I1IlIIll1II.llI1Il111l11l1IlI();
            return;
        }
        if (this.l1I1IIl111Il1l1l(Spider.lI1IlIl1I11II111l11l(iI1Il11l111II11IIl.IIl1l1lI1I1I().contract(1.0E-5))) != null && !Spider.GC.player.getMainHandStack().isOf(item)) {
            if (this.IlII1I1IlIIll1II.IlIII1lIllIl11I1II11l1I()) {
                this.IlII1I1IlIIll1II.llI1Il111l11l1IlI();
            } else if (this.IlII1I1IlIIll1II.I11Il1lIIllI11lII1l()) {
                this.IlII1I1IlIIll1II.IIl1IlII1III1IIl1IIl(item);
            }
            return;
        }
        BlockHitResult blockHitResult = this.l1I1IIl111Il1l1l(Spider.lI1IlIl1I11II111l11l((Box)object));
        if (blockHitResult == null || !Spider.GC.player.getMainHandStack().isOf(item)) {
            this.IlII1I1IlIIll1II.llI1Il111l11l1IlI();
            return;
        }
        Vec3d vec3d = blockHitResult.getPos().subtract(Spider.GC.player.getEyePos());
        Rotation iII1I1III11II11llllIlII = new Rotation((float)Math.toDegrees(Math.atan2(vec3d.z, vec3d.x)) - 90.0f, (float)(-Math.toDegrees(Math.atan2(vec3d.y, Math.hypot(vec3d.x, vec3d.z)))));
        Spider.GC.player.headYaw = Spider.GC.player.getYaw();
        GA.II1Il11l111II11IIl(new lllllIIII1l1111IllI(iII1I1III11II11llllIlII, () -> GB.II1Il11l111II11IIl(GB.IIIl11IIII11llIIl111l(), iII1I1III11II11llllIlII), GB.IIIl11IIII11llIIl111l()), 20, this, 1);
        this.lllI11l1IlllllIIl1llI111I1I1l = iII1I1III11II11llllIlII;
        this.Ill11I1lllIl = blockHitResult;
        this.IIll11I1llllI1I1III1I1l1II1lII = Spider.GC.player.age;
    }

    private Vec3d lllI1IIllI1II1(BlockPos blockPos) {
        Vec3d vec3d = blockPos.toCenterPos();
        double range = Spider.GC.player.getX() - vec3d.x;
        double d2 = Spider.GC.player.getZ() - vec3d.z;
        double d3 = Math.max((double)blockPos.getX() + 0.1, Math.min((double)blockPos.getX() + 0.9, Spider.GC.player.getX()));
        double d4 = Math.max((double)blockPos.getZ() + 0.1, Math.min((double)blockPos.getZ() + 0.9, Spider.GC.player.getZ()));
        if ((double)blockPos.getY() < Math.floor(Spider.GC.player.getY())) {
            return new Vec3d(d3, (double)blockPos.getY() + 1.001, d4);
        }
        if (Math.abs(range) > Math.abs(d2)) {
            d3 = vec3d.x + Math.copySign(0.501, range);
        } else {
            d4 = vec3d.z + Math.copySign(0.501, d2);
        }
        return new Vec3d(d3, (double)blockPos.getY() + 0.75, d4);
    }

    private int llI1IlI1I1II1I111l1I() {
        for (int i = 0; i < 9; ++i) {
            if (!Spider.GC.player.getInventory().getStack(i).isOf(Items.WATER_BUCKET)) continue;
            return i;
        }
        return -1;
    }

    private static /* synthetic */ int Ill1lII1l1ll1I1lIl1lIl(ItemStack itemStack) {
        return 0;
    }

    @Generated
    public ModeSetting.II1Il11l111II11IIl IIIl1II1I1I1I() {
        return this.lI1IIII11IlllI11I;
    }

    private BlockPos llIIlI11lI() {
        BlockPos blockPos = BlockPos.ofFloored(Spider.GC.player.getEntityPos());
        for (int i = 1; i >= -1; --i) {
            BlockPos blockPos2 = blockPos.up(i);
            BlockPos blockPos3 = null;
            double range = Double.MAX_VALUE;
            for (Direction direction : new Direction[]{Direction.NORTH, Direction.SOUTH, Direction.WEST, Direction.EAST}) {
                double d2;
                BlockPos blockPos4 = blockPos2.offset(direction);
                VoxelShape voxelShape = Spider.GC.world.getBlockState(blockPos4).getCollisionShape(Spider.GC.world, blockPos4);
                if (voxelShape.isEmpty() || !((d2 = blockPos4.toCenterPos().squaredDistanceTo(Spider.GC.player.getEntityPos())) < range)) continue;
                range = d2;
                blockPos3 = blockPos4;
            }
            if (blockPos3 == null) continue;
            return blockPos3;
        }
        return null;
    }

    private void I11l1IIl1I1lI1I() {
        if (Spider.GC.player == null || Spider.GC.interactionManager == null) {
            return;
        }
        Slot slot = Spider.GC.player.playerScreenHandler.getSlot(44);
        if (slot.getStack().isOf(Items.WATER_BUCKET)) {
            return;
        }
        Slot slot2 = l1lII1IllIII.II1Il11l111II11IIl((ScreenHandler)Spider.GC.player.playerScreenHandler, Items.WATER_BUCKET);
        if (slot2 == null || slot2.id == 44) {
            return;
        }
        I111Ill1lIllIIIl.II1Il11l111II11IIl(Spider.class, () -> {
            if (!this.isEnabled() || !this.lll1llI11I1I11lIIIIIIlIl1.isSelected() || Spider.GC.player == null || Spider.GC.interactionManager == null) {
                return;
            }
            Slot slot = Spider.GC.player.playerScreenHandler.getSlot(44);
            if (slot.getStack().isOf(Items.WATER_BUCKET)) {
                return;
            }
            Slot slot2 = l1lII1IllIII.II1Il11l111II11IIl((ScreenHandler)Spider.GC.player.playerScreenHandler, Items.WATER_BUCKET);
            if (slot2 == null || slot2.id == 44) {
                return;
            }
            this.lllI1I1Il11l1lIlll11lII = slot2;
            l1lII1IllIII.II1Il11l111II11IIl(slot2, 44, false, false);
        });
    }

    @Generated
    public void I1lll11Il1l1lIllIll(Slot slot) {
        this.lllI1I1Il11l1lIlll11lII = slot;
    }

    private void ll11l11Ill1lI1III1() {
        if (this.lllI1I1Il11l1lIlll11lII == null) {
            return;
        }
        Slot slot = this.lllI1I1Il11l1lIlll11lII;
        this.lllI1I1Il11l1lIlll11lII = null;
        I111Ill1lIllIIIl.II1Il11l111II11IIl(Spider.class, () -> {
            if (Spider.GC.player == null || Spider.GC.interactionManager == null) {
                return;
            }
            Slot slot2 = Spider.GC.player.playerScreenHandler.getSlot(44);
            l1lII1IllIII.II1Il11l111II11IIl(slot2, slot.id, false, false);
        });
    }

    @Generated
    public long IlIlI1III1I1I11Il1l111() {
        return this.lI1l11I1I1I1l11IlIIlll1;
    }

    @EventTarget
    public void II1Il11l111II11IIl(IllI1IIIllIll111l illI1IIIllIll111l) {
        if (!this.l1lllII1lll1l1lI1()) {
            return;
        }
        if (Spider.lIIl11l111lIIl1ll(this.lI1l11I1I1I1l11IlIIlll1, 100L)) {
            ++this.l1I1l1l1Il1llII1l111;
        } else {
            illI1IIIllIll111l.cancel();
        }
    }

    @Generated
    public long l11lll11I1llIl() {
        return this.lIIllIlII1II1llIl;
    }

    @Generated
    public void EventSetScreen(long tracers) {
        this.II1I11IIIIll1 = tracers;
    }

    @Generated
    public Rotation I1II1l1l1ll1I1II1l() {
        return this.lllI11l1IlllllIIl1llI111I1I1l;
    }

    private static int __aetherealVaultGate() {
        return 23070;
    }

    @Generated
    public boolean Il1IlIIl1lI111lll1l1IlIll() {
        return this.Il11l1IIIl1lIl11lII;
    }

    private void I1111Il1I1I1ll1l11lIIIlII1Il() {
        Vec3d vec3d;
        long tracers;
        if (!Spider.GC.player.horizontalCollision) {
            return;
        }
        if (Spider.GC.player.isOnGround()) {
            Spider.GC.player.jump();
        }
        if ((tracers = System.currentTimeMillis()) - this.II1I11IIIIll1 < 150L || !Spider.GC.player.getOffHandStack().isOf(Items.PLAYER_HEAD)) {
            return;
        }
        float f = Spider.GC.player.getYaw();
        float f2 = Spider.GC.player.getPitch();
        Vec3d vec3d2 = Spider.GC.player.getEyePos();
        BlockHitResult blockHitResult = Spider.GC.world.raycast(new RaycastContext(vec3d2, vec3d = vec3d2.add(this.IIlIlll11I1III1IIlIl111111ll(f2, f).multiply(4.0)), RaycastContext.ShapeType.OUTLINE, RaycastContext.FluidHandling.NONE, Spider.GC.player));
        if (blockHitResult.getType() != HitResult.Type.BLOCK || !Spider.GC.world.getBlockState(blockHitResult.getBlockPos()).isSolidBlock(Spider.GC.world, blockHitResult.getBlockPos())) {
            return;
        }
        Spider.GC.player.networkHandler.sendPacket(new PlayerMoveC2SPacket.LookAndOnGround(f, f2, Spider.GC.player.isOnGround(), Spider.GC.player.horizontalCollision));
        Spider.GC.player.swingHand(Hand.OFF_HAND);
        Spider.GC.interactionManager.interactBlock(Spider.GC.player, Hand.OFF_HAND, blockHitResult);
        Spider.GC.player.fallDistance = 0.0;
        this.II1I11IIIIll1 = tracers;
    }

    private void lI11llllI11l11IlI1ll1111l() {
        if (Spider.GC.player != null && this.ll1III111I11l11lIII11l1I1 != -1 && (this.I1l1l11I1l1I1I1lI1lII1Il1IlI == -1 || Spider.GC.player.getInventory().getSelectedSlot() == this.I1l1l11I1l1I1I1lI1lII1Il1IlI)) {
            Spider.GC.player.getInventory().setSelectedSlot(this.ll1III111I11l11lIII11l1I1);
        }
        this.ll1III111I11l11lIII11l1I1 = -1;
        this.I1l1l11I1l1I1I1lI1lII1Il1IlI = -1;
        this.l1IIII1lIl1IIII11 = false;
    }

    @Generated
    public int Il1lIIIIlI1I1IllI1() {
        return this.IIll11I1llllI1I1III1I1l1II1lII;
    }

    @Generated
    public boolean IIlllIIIlI1l() {
        return this.l1IIII1lIl1IIII11;
    }

    @Generated
    public void lIl11I1111lIll1lIll(boolean bl) {
        this.I1ll1l1lllI1IIIl11l1I = bl;
    }

    @Generated
    public int ll11lIIlII() {
        return this.I1l1l11I1l1I1I1lI1lII1Il1IlI;
    }

    private BlockHitResult l1I1IlllIlI(BlockPos blockPos, Direction direction) {
        Box box = Spider.GC.world.getBlockState(blockPos).getCollisionShape(Spider.GC.world, blockPos).getBoundingBox().offset(blockPos);
        Vec3d vec3d = box.getCenter();
        Vec3d vec3d2 = switch (direction) {
            default -> throw new MatchException(null, null);
            case Direction.EAST -> new Vec3d(box.maxX, vec3d.y, vec3d.z);
            case Direction.WEST -> new Vec3d(box.minX, vec3d.y, vec3d.z);
            case Direction.UP -> new Vec3d(vec3d.x, box.maxY, vec3d.z);
            case Direction.DOWN -> new Vec3d(vec3d.x, box.minY, vec3d.z);
            case Direction.SOUTH -> new Vec3d(vec3d.x, vec3d.y, box.maxZ);
            case Direction.NORTH -> new Vec3d(vec3d.x, vec3d.y, box.minZ);
        };
        return new BlockHitResult(vec3d2, direction, blockPos.toImmutable(), false);
    }

    @Generated
    public int lIII111lllI1lI() {
        return this.l1I1l1l1Il1llII1l111;
    }

    private BlockPos llII1IlI1lIII111lIl11ll() {
        BlockPos blockPos2 = this.IlII1Ill();
        if (Spider.GC.world.getBlockState(blockPos2).isSolid()) {
            return BlockPos.ORIGIN;
        }
        return Stream.of(blockPos2.west(), blockPos2.east(), blockPos2.south(), blockPos2.north()).filter(blockPos -> Spider.GC.world.getBlockState((BlockPos)blockPos).isSolid()).findFirst().orElse(BlockPos.ORIGIN);
    }

    private static boolean lIIl11l111lIIl1ll(long tracers, long l2) {
        return tracers == 0L || System.nanoTime() - tracers >= l2 * 1000000L;
    }

    private Item llIllIl11lIllIl1lI1() {
        Identifier identifier = Identifier.tryParse(this.item2.getValue());
        return identifier == null ? Items.AIR : Registries.ITEM.get(identifier);
    }

    private BlockPos IlII1Ill() {
        return BlockPos.ofFloored(SimulatedPlayerInput.HandRotationConfig((int)1).lIl11lIIIlI1lI1llll.add(0.0, -0.001, 0.0));
    }

    @EventTarget
    public void l1lll11l1l(lIlIlI1l1IIl lIlIlI1l1IIl2) {
        if (__avt == 23070) {
            if (Spider.GC.player == null || Spider.GC.world == null || Spider.GC.interactionManager == null) {
                return;
            }
            if (this.lll1llI11I1I11lIIIIIIlIl1.isSelected()) {
                ActionResult actionResult;
                if (Spider.GC.player.horizontalCollision && Spider.GC.player.getMainHandStack().isOf(Items.WATER_BUCKET) && this.llIIlI11lI() != null && Spider.GC.crosshairTarget instanceof BlockHitResult && (actionResult = Spider.GC.interactionManager.interactItem(Spider.GC.player, Hand.MAIN_HAND)) instanceof ActionResult.Success) {
                    this.l1IIII1lIl1IIII11 = true;
                }
                return;
            }
            if (!this.lI1IIII11IlllI11I.isSelected()) {
                return;
            }
            boolean bl = Spider.GC.player.getOffHandStack().getItem() instanceof BlockItem;
            int n2 = l1lII1IllIII.II1Il11l111II11IIl(n -> Spider.GC.player.getInventory().getStack(n).getItem() instanceof BlockItem);
            BlockPos blockPos = this.llII1IlI1lIII111lIl11ll();
            if ((bl || n2 != -1) && !blockPos.equals(BlockPos.ORIGIN)) {
                HitResult hitResult;
                Hand hand;
                ItemStack itemStack = bl ? Spider.GC.player.getOffHandStack() : Spider.GC.player.getInventory().getStack(n2);
                Hand hand2 = hand = bl ? Hand.OFF_HAND : Hand.MAIN_HAND;
                if (this.ll1l11l11l1llI1(itemStack) && (hitResult = Spider.GC.crosshairTarget) instanceof BlockHitResult) {
                    BlockHitResult blockHitResult = (BlockHitResult)hitResult;
                    int n3 = Spider.GC.player.inventory.getSelectedSlot();
                    if (!bl) {
                        Spider.GC.player.inventory.setSelectedSlot(n2);
                    }
                    IllIlII1l1IIII11lllll1III1.II1Il11l111II11IIl(blockHitResult, hand);
                    if (!bl) {
                        Spider.GC.player.inventory.setSelectedSlot(n3);
                    }
                }
            }
            return;
        }
        throw new IllegalStateException();
    }

    private void lIl1IIlIIIl11IIl() {
        int n;
        if (!Spider.GC.player.horizontalCollision) {
            this.lI11llllI11l11IlI1ll1111l();
            return;
        }
        if (this.llIIlI11lI() == null) {
            this.lI11llllI11l11IlI1ll1111l();
            return;
        }
        if (this.l1IIII1lIl1IIII11 && !Spider.GC.player.isOnGround() && Spider.GC.player.isTouchingWater()) {
            Vec3d vec3d = Spider.GC.player.getVelocity();
            if (vec3d.y < (double)0.3f) {
                Spider.GC.player.setVelocity(vec3d.x, 0.3f, vec3d.z);
            }
        }
        if ((n = this.llI1IlI1I1II1I111l1I()) == -1) {
            this.lI11llllI11l11IlI1ll1111l();
            return;
        }
        if (!Spider.GC.player.getMainHandStack().isOf(Items.WATER_BUCKET)) {
            if (this.ll1III111I11l11lIII11l1I1 == -1) {
                this.ll1III111I11l11lIII11l1I1 = Spider.GC.player.getInventory().getSelectedSlot();
            }
            this.I1l1l11I1l1I1I1lI1lII1Il1IlI = n;
            Spider.GC.player.getInventory().setSelectedSlot(n);
        }
    }

    private static /* synthetic */ void lIll1Il1lll111l11l1I1llllI() {
    }

    @Generated
    public void I1lllIIlIlll(int n) {
        this.ll1III111I11l11lIII11l1I1 = n;
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    @EventTarget
    public void onMovementPacket(MovementPacketEvent ill1I11lII11111lI1II1l) {
        BlockHitResult blockHitResult = this.Ill11I1lllIl;
        if (blockHitResult == null || Spider.GC.player == null) {
            return;
        }
        this.Ill11I1lllIl = null;
        if (!(this.l1lllII1lll1l1lI1() && this.IlII1I1IlIIll1II != null && this.IlII1I1IlIIll1II.I1l1I111Il1l1111IIl1Il() && !this.IlII1I1IlIIll1II.Il1Il1llIllIIl11lI1ll1I1() && this.IlII1I1IlIIll1II.I1lII1lII11lIll1lIlI() && Spider.GC.player.age <= this.IIll11I1llllI1I1III1I1l1II1lII + 1 && Spider.GC.player.getMainHandStack().isOf(this.llIllIl11lIllIl1lI1()) && GA.l111llI1I1lI1IlIlII1IIl1lI() == this && this.lllI11l1IlllllIIl1llI111I1I1l != null && this.I1Il11IlI(blockHitResult.getBlockPos()))) {
            return;
        }
        Rotation iII1I1III11II11llllIlII = GA.II1lllll1Il1Il11II();
        if (iII1I1III11II11llllIlII == null || iII1I1III11II11llllIlII.IIIl1lIl1I1111llIlI1IIlIlI(this.lllI11l1IlllllIIl1llI111I1I1l) > Math.max(0.1f, Rotation.IllI11l1III() * 0.72f)) {
            return;
        }
        double range = Spider.GC.player.getBlockInteractionRange();
        if (Spider.GC.player.getEyePos().squaredDistanceTo(blockHitResult.getPos()) > range * range) {
            return;
        }
        this.IlII1I1IlIIll1II.I1Il1IIIlIllIlI();
        try {
            Spider.GC.interactionManager.interactBlock(Spider.GC.player, Hand.MAIN_HAND, blockHitResult);
            this.IlII1I1IlIIll1II.IlIl1IIl11llI();
            this.Il11l1IIIl1lIl11lII = true;
            this.lI1l11I1I1I1l11IlIIlll1 = System.nanoTime();
            if (!Spider.GC.player.isOnGround()) {
                ++this.l1I1l1l1Il1llII1l111;
            }
        }
        finally {
            if (!this.Il11l1IIIl1lIl11lII) {
                this.IlII1I1IlIIll1II.IIlI1lIIII1l1Ill();
            }
        }
    }

    @EventTarget
    public void onClientTick(ClientTickEvent l1llI11IIll1lll1IIlIllll2) {
        if (!this.llI11IIII1I.isSelected() && this.IlII1I1IlIIll1II == null) {
            return;
        }
        if (this.IlII1I1IlIIll1II == null || !this.IlII1I1IlIIll1II.Il1l11l1llll1IIIIIl1lI()) {
            if (this.IlII1I1IlIIll1II != null) {
                this.IlII1I1IlIIll1II.lllIllIII1I11II1lIIll1IIlIll();
            }
            this.Ill11I1lllIl = null;
            this.Il11l1IIIl1lIl11lII = false;
            return;
        }
        if (Spider.GC.player.isOnGround()) {
            this.l1I1l1l1Il1llII1l111 = 0;
        }
        if (this.Il11l1IIIl1lIl11lII) {
            this.Il11l1IIIl1lIl11lII = false;
            this.IlII1I1IlIIll1II.IIlI1lIIII1l1Ill();
            if (this.l1lllII1lll1l1lI1() && !this.IlII1I1IlIIll1II.Il1Il1llIllIIl11lI1ll1I1()) {
                Vec3d vec3d = Spider.GC.player.getVelocity();
                Spider.GC.player.setVelocity(vec3d.x, I11II1lllIIlllII1I1.l1I1IlllIlI(Spider.GC.player), vec3d.z);
                Spider.GC.player.setOnGround(true);
            }
        }
        if (this.Ill11I1lllIl != null && Spider.GC.player.age > this.IIll11I1llllI1I1III1I1l1II1lII + 1) {
            this.Ill11I1lllIl = null;
        }
    }

    private void IIl1IlII1III1IIl1IIl(PlayerInputEvent ll1IIl11II2) {
        if (!this.l1lllII1lll1l1lI1()) {
            return;
        }
        if (!Spider.lIIl11l111lIIl1ll(this.lI1l11I1I1I1l11IlIIlll1, 100L)) {
            ll1IIl11II2.l1IIl11lI(true);
        }
        if (this.lllI11l1IlllllIIl1llI111I1I1l != null) {
            Rotation iII1I1III11II11llllIlII = GA.II1lllll1Il1Il11II();
            if (iII1I1III11II11llllIlII == null) {
                this.lllI11l1IlllllIIl1llI111I1I1l = null;
            } else if (GA.l111llI1I1lI1IlIlII1IIl1lI() == this || GA.l111llI1I1lI1IlIlII1IIl1lI() == null) {
                ll1ll1l11l1lllIIIIl1.II1Il11l111II11IIl(ll1IIl11II2, iII1I1III11II11llllIlII.I1lIlI1lI11I1lIIII(), Spider.GC.player.getYaw());
            }
        }
    }

    @EventTarget
    public void onPlayerInput(PlayerInputEvent ll1IIl11II2) {
        if (this.llI11IIII1I.isSelected()) {
            this.IIl1IlII1III1IIl1IIl(ll1IIl11II2);
            return;
        }
        if (!Spider.GC.player.horizontalCollision || !Spider.GC.player.lastOnGround) {
            return;
        }
        ll1IIl11II2.l1IIl11lI(true);
    }

    @Generated
    public ModeSetting l1lIlI1l1l1II11l111l1l1II() {
        return this.mode;
    }

    @Generated
    public I1lIl1llIIllI1llI1l l111l1l1llIl1ll1lIl111111l() {
        return this.IlII1I1IlIIll1II;
    }

    @Generated
    public void lIl1IllIII1lI(boolean bl) {
        this.Il11l1IIIl1lIl11lII = bl;
    }

    @Generated
    public BlockHitResult lIll111I1111l1IlII1llIII() {
        return this.Ill11I1lllIl;
    }

    private void I11lIIlIl() {
        this.Ill11I1lllIl = null;
        this.Il11l1IIIl1lIl11lII = false;
        if (this.IlII1I1IlIIll1II != null) {
            this.IlII1I1IlIIll1II.close();
        }
    }

    @Generated
    public void IllIl11l111Il11IlI1Il(long tracers) {
        this.lI1l11I1I1I1l11IlIIlll1 = tracers;
    }

    @Generated
    public ModeSetting.II1Il11l111II11IIl I11l1l1lIlIll1l() {
        return this.lll1llI11I1I11lIIIIIIlIl1;
    }

    private boolean ll1l11l11l1llI1(ItemStack itemStack) {
        BlockPos blockPos = this.IlII1Ill();
        BlockItem blockItem = (BlockItem)itemStack.getItem();
        VoxelShape voxelShape = blockItem.getBlock().getDefaultState().getCollisionShape(Spider.GC.world, blockPos);
        if (voxelShape.isEmpty()) {
            return false;
        }
        Box box = voxelShape.getBoundingBox().offset(blockPos);
        return !box.intersects(Spider.GC.player.getBoundingBox()) && box.intersects(SimulatedPlayerInput.HandRotationConfig((int)2).zv);
    }

    private Vec3d IIlIlll11I1III1IIlIl111111ll(float f, float f2) {
        float f3 = (float)Math.toRadians(f);
        float f4 = (float)Math.toRadians(-f2);
        float f5 = (float)Math.cos(f4);
        float f6 = (float)Math.sin(f4);
        float f7 = (float)Math.cos(f3);
        float f8 = (float)Math.sin(f3);
        return new Vec3d(f6 * f7, -f8, f5 * f7);
    }

    @Generated
    public long l11l11IIllIl11() {
        return this.II1I11IIIIll1;
    }

    @Generated
    public ModeSetting.II1Il11l111II11IIl Il11IIlll1111Il1() {
        return this.llI11IIII1I;
    }

    private boolean IIIlll111l111(Box box) {
        for (BlockPos blockPos : BlockPos.iterate(box)) {
            if (Spider.GC.world.getBlockState(blockPos).isAir()) continue;
            return true;
        }
        return false;
    }

    @Generated
    public void JsonFileUtils(Rotation iII1I1III11II11llllIlII) {
        this.lllI11l1IlllllIIl1llI111I1I1l = iII1I1III11II11llllIlII;
    }

    private static Box lI1IlIl1I11II111l11l(Box box) {
        return box.withMaxY(box.minY + 1.0).withMinY(box.minY + 0.5);
    }

    static {
        __avt = Spider.__aetherealVaultGate();
        II11I1I11lIlllI11IlI1IIII = new Spider();
        lIl1lIl1I1Ill1I = new Direction[]{Direction.NORTH, Direction.SOUTH, Direction.WEST, Direction.EAST};
    }

    @Generated
    public Slot Illl1IllIIlI1ll1lIIlI1Ill11I() {
        return this.lllI1I1Il11l1lIlll11lII;
    }

    private void notice(String string) {
        if (Spider.lIIl11l111lIIl1ll(this.lIIllIlII1II1llIl, 2000L)) {
            this.lIIllIlII1II1llIl = System.nanoTime();
            II1Il11l111II11IIl.l1I1IlllIlI().CaptchaLogger().II1Il11l111II11IIl("!", Text.literal(II1Il11l111II11IIl.l1I1IlllIlI().lIIl11l111lIIl1ll().translate(string)));
        }
    }

    @EventTarget
    public void onPacket(PacketEvent lll111l12) {
        int n;
        ScreenHandlerSlotUpdateS2CPacket screenHandlerSlotUpdateS2CPacket;
        Packet<?> packet;
        if (!lll111l12.Ill1ll1I11l1lllIIl() || this.IlII1I1IlIIll1II == null || !this.IlII1I1IlIIll1II.Il1l11l1llll1IIIIIl1lI() || Spider.lIIl11l111lIIl1ll(this.lI1l11I1I1I1l11IlIIlll1, 300L) || !((packet = lll111l12.lII11l1II11lllI111I1l1I1l1()) instanceof ScreenHandlerSlotUpdateS2CPacket) || (screenHandlerSlotUpdateS2CPacket = (ScreenHandlerSlotUpdateS2CPacket)packet).getSyncId() != Spider.GC.player.playerScreenHandler.syncId) {
            return;
        }
        int n2 = n = this.IlII1I1IlIIll1II.IlIlIllII11Il1IIIl1() < 0 ? Spider.GC.player.getInventory().getSelectedSlot() : this.IlII1I1IlIIll1II.IlIlIllII11Il1IIIl1();
        if (screenHandlerSlotUpdateS2CPacket.getSlot() == n + 36 && Spider.GC.player.getOffHandStack().getItem() == screenHandlerSlotUpdateS2CPacket.getStack().getItem()) {
            lll111l12.cancel();
        }
    }

    @Generated
    public void IIIIlIllI1111I1lIl(int n) {
        this.I1l1l11I1l1I1I1lI1lII1Il1IlI = n;
    }

    @Generated
    public void lll11lIl1IlllI11lIlI1IlIlIIIIl(boolean bl) {
        this.l1IIII1lIl1IIII11 = bl;
    }

    @Generated
    public BooleanSetting lIlIllIIlII11l1ll1() {
        return this.place;
    }

    @Generated
    public ButtonSetting l11lll1lllI1l1I() {
        return this.chooseItem;
    }

    @Override
    public void onEnable() {
        this.Ill11I1lllIl = null;
        this.Il11l1IIIl1lIl11lII = false;
        this.I1ll1l1lllI1IIIl11l1I = false;
        this.l1I1l1l1Il1llII1l111 = 0;
        this.lI1l11I1I1I1l11IlIIlll1 = 0L;
        super.onEnable();
        this.lllI1I1Il11l1lIlll11lII = null;
        if (this.lll1llI11I1I11lIIIIIIlIl1.isSelected()) {
            this.I11l1IIl1I1lI1I();
        }
    }

    @Override
    public void onDisable() {
        this.I11lIIlIl();
        this.lllI11l1IlllllIIl1llI111I1I1l = null;
        this.l1I1l1l1Il1llII1l111 = 0;
        this.lI11llllI11l11IlI1ll1111l();
        this.ll11l11Ill1lI1III1();
        this.II1I11IIIIll1 = 0L;
        super.onDisable();
    }

    @Generated
    public void lIIl11l111lIIl1ll(BlockHitResult blockHitResult) {
        this.Ill11I1lllIl = blockHitResult;
    }

    @Generated
    public int lI1II11lIlI() {
        return this.ll1III111I11l11lIII11l1I1;
    }

    @EventTarget
    public void onPlayerTick(PlayerTickEvent lIIlll1lII1lIl1IIII1II1I2) {
        if (Spider.GC.player == null || Spider.GC.world == null || Spider.GC.interactionManager == null) {
            return;
        }
        if (this.lll1llI11I1I11lIIIIIIlIl1.isSelected()) {
            this.lIl1IIlIIIl11IIl();
        } else {
            this.lI11llllI11l11IlI1ll1111l();
            if (this.IlI1llIlI1l1l1l11111I.isSelected()) {
                this.I1111Il1I1I1ll1l11lIIIlII1Il();
            }
        }
    }

    @Generated
    public boolean IlII11I1lI1Ill1Ill1l1l() {
        return this.I1ll1l1lllI1IIIl11l1I;
    }

    private void ll1lI1llI1l() {
        if (Spider.GC.player == null || Spider.GC.interactionManager == null || Spider.GC.player.currentScreenHandler != Spider.GC.player.playerScreenHandler || !Spider.GC.player.playerScreenHandler.getCursorStack().isEmpty()) {
            return;
        }
        this.I11lIIlIl();
        GC.setScreen(new Il1111IIl1I1lll1I11IlI(Spider.GC.player, Spider.GC.currentScreen, item -> this.item2.setValue(Registries.ITEM.getId((Item)item).toString())));
    }

    private Spider() {
        this.chooseItem.setVisible(() -> this.llI11IIII1I.isSelected());
    }

    public boolean IIlllIIIlI1l(ItemStack itemStack, lll1I1IIlllI11lI11IIlllI.II1Il11l111II11IIl iI1Il11l111II11IIl) {
        return false;
    }

    private boolean Il1II1IlII1I1II() {
        ServerInfo serverInfo = GC.getNetworkHandler().getServerInfo();
        return serverInfo != null && serverInfo.address.toLowerCase(Locale.ROOT).contains("funtime");
    }

    private BlockHitResult l1I1IIl111Il1l1l(Box box) {
        BlockPos blockPos;
        for (BlockPos blockPos2 : BlockPos.iterate(box)) {
            for (Direction direction : lIl1lIl1I1Ill1I) {
                blockPos = blockPos2.offset(direction);
                if (!this.I1Il11IlI(blockPos)) continue;
                return this.l1I1IlllIlI(blockPos, direction.getOpposite());
            }
        }
        if (!this.place.isEnabled()) {
            return null;
        }
        for (BlockPos blockPos2 : BlockPos.iterate(box)) {
            for (Direction direction : lIl1lIl1I1Ill1I) {
                blockPos = blockPos2.offset(direction);
                if (!Spider.GC.world.getBlockState(blockPos).isAir()) continue;
                for (Direction direction2 : new Direction[]{Direction.DOWN, Direction.UP}) {
                    BlockPos blockPos3 = blockPos.offset(direction2);
                    if (box.intersects(new Box(blockPos3)) || !this.I1Il11IlI(blockPos3)) continue;
                    return this.l1I1IlllIlI(blockPos3, direction2.getOpposite());
                }
            }
        }
        return null;
    }

    private boolean I1Il11IlI(BlockPos blockPos) {
        BlockState blockState = Spider.GC.world.getBlockState(blockPos);
        Block block = blockState.getBlock();
        return !blockState.isReplaceable() && !blockState.getCollisionShape(Spider.GC.world, blockPos).isEmpty() && blockState.createScreenHandlerFactory(Spider.GC.world, blockPos) == null && !blockState.isIn(BlockTags.DOORS) && !blockState.isIn(BlockTags.TRAPDOORS) && !blockState.isIn(BlockTags.BUTTONS) && !blockState.isIn(BlockTags.FENCE_GATES) && !(block instanceof BedBlock) && !(block instanceof LeverBlock) && !(block instanceof NoteBlock) && !(block instanceof CakeBlock) && !(block instanceof BellBlock) && !(block instanceof SignBlock) && !(block instanceof ComposterBlock) && !(block instanceof RespawnAnchorBlock) && !(block instanceof JukeboxBlock) && !(block instanceof ChiseledBookshelfBlock) && !(block instanceof DecoratedPotBlock) && !(block instanceof FlowerPotBlock) && !(block instanceof SweetBerryBushBlock) && !(block instanceof CaveVinesHeadBlock) && !(block instanceof CaveVinesBodyBlock) && !(block instanceof CandleCakeBlock);
    }

    @Generated
    public ModeSetting.II1Il11l111II11IIl lll1lIl1I1II11llllIl1llllllI() {
        return this.IlI1llIlI1l1l1l11111I;
    }

    @EventTarget
    public void l1IIl11lI(IIIII1111111I11l1l1I1l1I1lI1l iIIII1111111I11l1l1I1l1I1lI1l) {
        if (__avt == 23070) {
            if (Spider.GC.player == null || Spider.GC.world == null) {
                return;
            }
            if (this.l1lllII1lll1l1lI1()) {
                this.I11IlIl1111l11I1II11lIl11I11l();
                return;
            }
            this.I11lIIlIl();
            if (this.lll1llI11I1I11lIIIIIIlIl1.isSelected()) {
                if (!Spider.GC.player.horizontalCollision) {
                    return;
                }
                BlockPos blockPos = this.llIIlI11lI();
                if (blockPos == null) {
                    return;
                }
                Rotation iII1I1III11II11llllIlII = I1I111ll.lI1lIIlIIll1(this.lllI1IIllI1II1(blockPos));
                GA.II1Il11l111II11IIl(new lllllIIII1l1111IllI(iII1I1III11II11llllIlII, () -> GB.II1Il11l111II11IIl(GB.IIIl11IIII11llIIl111l(), iII1I1III11II11llllIlII), GB.IIIl11IIII11llIIl111l()), 1, this, 2);
                return;
            }
            if (!this.lI1IIII11IlllI11I.isSelected()) {
                return;
            }
            boolean bl = Spider.GC.player.getOffHandStack().getItem() instanceof BlockItem;
            int n2 = l1lII1IllIII.II1Il11l111II11IIl(n -> Spider.GC.player.getInventory().getStack(n).getItem() instanceof BlockItem);
            BlockPos blockPos = this.llII1IlI1lIII111lIl11ll();
            if ((bl || n2 != -1) && !blockPos.equals(BlockPos.ORIGIN)) {
                Vec3d vec3d = blockPos.toCenterPos().add(0.0, 0.0, 0.0);
                Direction direction = Direction.getFacing(vec3d.x - Spider.GC.player.getX(), vec3d.y - Spider.GC.player.getY(), vec3d.z - Spider.GC.player.getZ());
                Rotation iII1I1III11II11llllIlII = new Rotation(Spider.GC.player.getYaw(), I1I111ll.lI1lIIlIIll1(vec3d.subtract(new Vec3d(direction.getVector()).multiply(0.5))).lIl11l1I1lllI1I1l());
                GA.II1Il11l111II11IIl(new lllllIIII1l1111IllI(iII1I1III11II11llllIlII, () -> GB.II1Il11l111II11IIl(GB.IIIl11IIII11llIIl111l(), iII1I1III11II11llllIlII), GB.IIIl11IIII11llIIl111l()), 1, this, 2);
            }
            return;
        }
        throw new IllegalStateException();
    }

    @Generated
    public void llIll1lIlIIlIlII(int n) {
        this.IIll11I1llllI1I1III1I1l1II1lII = n;
    }

    @Generated
    public void II1Il11l111II11IIl(I1lIl1llIIllI1llI1l i1lIl1llIIllI1llI1l) {
        this.IlII1I1IlIIll1II = i1lIl1llIIllI1llI1l;
    }

    public boolean IIllII1lII1l1lI11lIl1ll() {
        if (Spider.GC.player == null) {
            return false;
        }
        return I1lIl1llIIllI1llI1l.II1Il11l111II11IIl(Spider.GC.player) || this.isEnabled() && this.IlII1I1IlIIll1II != null && this.IlII1I1IlIIll1II.Il1l11l1llll1IIIIIl1lI() && this.IlII1I1IlIIll1II.llII1lI1Ill11Il1lI();
    }

    @Generated
    public void CosmeticsCatalog(int n) {
        this.l1I1l1l1Il1llII1l111 = n;
    }

    @Generated
    public void lllll1l1IlIIIIIIIlIlII11(long tracers) {
        this.lIIllIlII1II1llIl = tracers;
    }

    private boolean l1lllII1lll1l1lI1() {
        return this.llI11IIII1I.isSelected() && Spider.GC.player != null && Spider.GC.world != null && Spider.GC.interactionManager != null && GC.getNetworkHandler() != null && this.Il1II1IlII1I1II() && Spider.GC.currentScreen == null && !Spider.GC.player.hasVehicle() && !Spider.GC.player.isGliding() && !Spider.GC.player.isTouchingWater() && !Spider.GC.player.isInLava() && !Spider.GC.player.isClimbing() && !Spider.GC.player.getAbilities().flying && !Spider.GC.player.isSpectator();
    }
}

