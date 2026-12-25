/*
 * Decompiled with CFR 0.152.
 */
package org.zenith.base.bot.view;

import com.darkmagician6.eventapi.EventTarget;
import java.util.concurrent.atomic.AtomicInteger;
import net.minecraft.entity.Entity;
import net.minecraft.entity.projectile.ProjectileUtil;
import net.minecraft.item.ItemStack;
import net.minecraft.network.packet.c2s.play.PlayerActionC2SPacket;
import net.minecraft.predicate.entity.EntityPredicates;
import net.minecraft.screen.slot.SlotActionType;
import net.minecraft.util.ActionResult;
import net.minecraft.util.Hand;
import net.minecraft.util.PlayerInput;
import net.minecraft.util.hit.BlockHitResult;
import net.minecraft.util.hit.EntityHitResult;
import net.minecraft.util.hit.HitResult;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.Box;
import net.minecraft.util.math.Direction;
import net.minecraft.util.math.MathHelper;
import net.minecraft.util.math.Vec3d;
import net.minecraft.world.GameMode;
import org.jetbrains.annotations.Nullable;
import org.zenith.IlIll11I1lll1II1llI1I1II;
import org.zenith.base.bot.client.BotClient;
import org.zenith.base.bot.net.BotPlayHandler;
import org.zenith.base.bot.world.BotInteractionManager;
import org.zenith.base.bot.world.BotPlayer;
import org.zenith.base.bot.world.BotWorld;
import org.zenith.client.screens.scripts.FormField;
import org.zenith.l1Il1I1I1I1I1l1l1llI111I;

public final class BotRemoteControl {
    private final BotClient client;
    private volatile boolean forward;
    private volatile boolean backward;
    private volatile boolean left;
    private volatile boolean right;
    private volatile boolean jump;
    private volatile boolean sneak;
    private volatile boolean sprint;
    private volatile boolean attackHeld;
    private volatile boolean useHeld;
    private final AtomicInteger attackPresses = new AtomicInteger();
    private final AtomicInteger usePresses = new AtomicInteger();
    private final AtomicInteger requestedSlot = new AtomicInteger(-1);
    private final AtomicInteger dropRequest = new AtomicInteger();
    private volatile boolean swapHandsRequested;
    private volatile boolean uiScreenOpen;
    private int attackCooldown;
    private int itemUseCooldown;
    private boolean wasMovementActive;
    private boolean wasAttackActive;
    private boolean wasUseActive;
    @Nullable
    private volatile HitResult crosshairTarget;
    private volatile boolean attached;
    private static final int __avt = 23070;

    public void attach() {
        if (__avt == 23070) {
            if (this.attached) {
                return;
            }
            this.attached = true;
            this.client.execute(() -> this.client.getEventBus().register(this, l1Il1I1I1I1I1l1l1llI111I.class));
            return;
        }
        throw new IllegalStateException();
    }

    public void requestSlot(int n) {
        if (n >= 0 && n <= 8) {
            this.requestedSlot.set(n);
        }
    }

    public void closeScreen() {
        this.client.execute(() -> {
            BotPlayer botPlayer = this.client.getPlayer();
            if (botPlayer != null) {
                botPlayer.closeHandledScreen();
            }
        });
    }

    public void detach() {
        if (__avt == 23070) {
            if (!this.attached) {
                return;
            }
            this.attached = false;
            this.client.execute(() -> {
                this.client.getEventBus().unregister(this);
                this.releaseAll();
                BotPlayer botPlayer = this.client.getPlayer();
                BotPlayHandler botPlayHandler = this.client.getPlayHandler();
                if (botPlayer != null && botPlayHandler != null) {
                    if (this.wasMovementActive) {
                        BotRemoteControl.clearMovementInput(botPlayer);
                        this.wasMovementActive = false;
                    }
                    try {
                        if (this.wasAttackActive) {
                            botPlayHandler.getInteractionManager().cancelBlockBreaking();
                        }
                        if (this.wasUseActive && botPlayer.isUsingItem()) {
                            botPlayHandler.getInteractionManager().stopUsingItem(botPlayer);
                        }
                    }
                    catch (IllegalStateException illegalStateException) {
                        // empty catch block
                    }
                    this.wasAttackActive = false;
                    this.wasUseActive = false;
                }
            });
            return;
        }
        throw new IllegalStateException();
    }

    private void applyMovementInput(BotPlayer botPlayer) {
        botPlayer.input.playerInput = new PlayerInput(this.forward, this.backward, this.left, this.right, this.jump, this.sneak, this.sprint);
        IlIll11I1lll1II1llI1I1II.II1Il11l111II11IIl(botPlayer.input, BotRemoteControl.movementMultiplier(this.forward, this.backward));
        IlIll11I1lll1II1llI1I1II.l1I1IlllIlI(botPlayer.input, BotRemoteControl.movementMultiplier(this.left, this.right));
    }

    public void requestSwapHands() {
        this.swapHandsRequested = true;
    }

    private static HitResult ensureTargetInRange(HitResult hitResult, Vec3d vec3d, double range) {
        Vec3d vec3d2 = hitResult.getPos();
        if (!vec3d2.isInRange(vec3d, range)) {
            Direction direction = Direction.getFacing(vec3d2.x - vec3d.x, vec3d2.y - vec3d.y, vec3d2.z - vec3d.z);
            return BlockHitResult.createMissed(vec3d2, direction, BlockPos.ofFloored(vec3d2));
        }
        return hitResult;
    }

    private static float movementMultiplier(boolean bl, boolean bl2) {
        if (bl == bl2) {
            return 0.0f;
        }
        return bl ? 1.0f : -1.0f;
    }

    private void doAttack(BotWorld botWorld, BotPlayer botPlayer, BotInteractionManager botInteractionManager) {
        if (this.attackCooldown > 0) {
            return;
        }
        HitResult hitResult = this.crosshairTarget;
        if (hitResult == null || botPlayer.isRiding()) {
            return;
        }
        ItemStack itemStack = botPlayer.getStackInHand(Hand.MAIN_HAND);
        if (!itemStack.isItemEnabled(botWorld.getEnabledFeatures())) {
            return;
        }
        switch (hitResult.getType()) {
            case ENTITY: {
                botInteractionManager.attackEntity(botPlayer, ((EntityHitResult)hitResult).getEntity());
                break;
            }
            case BLOCK: {
                BlockHitResult blockHitResult = (BlockHitResult)hitResult;
                BlockPos blockPos = blockHitResult.getBlockPos();
                if (!botWorld.getBlockState(blockPos).isAir()) {
                    botInteractionManager.attackBlock(blockPos, blockHitResult.getSide());
                    break;
                }
                this.onAttackMiss(botPlayer, botInteractionManager);
                break;
            }
            case MISS: {
                this.onAttackMiss(botPlayer, botInteractionManager);
            }
        }
        botPlayer.swingHand(Hand.MAIN_HAND);
    }

    private void handleBlockBreaking(BotWorld botWorld, BotPlayer botPlayer, BotInteractionManager botInteractionManager, boolean bl) {
        if (!bl) {
            this.attackCooldown = 0;
        }
        if (this.attackCooldown <= 0 && !botPlayer.isUsingItem()) {
            HitResult hitResult = this.crosshairTarget;
            if (bl && hitResult != null && hitResult.getType() == HitResult.Type.BLOCK) {
                BlockHitResult blockHitResult = (BlockHitResult)hitResult;
                BlockPos blockPos = blockHitResult.getBlockPos();
                if (!botWorld.getBlockState(blockPos).isAir() && botInteractionManager.updateBlockBreakingProgress(blockPos, blockHitResult.getSide())) {
                    botPlayer.swingHand(Hand.MAIN_HAND);
                }
            } else {
                botInteractionManager.cancelBlockBreaking();
            }
        }
    }

    public void releaseAll() {
        this.sprint = false;
        this.sneak = false;
        this.jump = false;
        this.right = false;
        this.left = false;
        this.backward = false;
        this.forward = false;
        this.attackHeld = false;
        this.useHeld = false;
        this.attackPresses.set(0);
        this.usePresses.set(0);
        this.dropRequest.set(0);
        this.swapHandsRequested = false;
    }

    public void releaseUse() {
        this.useHeld = false;
    }

    public void pressAttack() {
        this.attackHeld = true;
        this.attackPresses.incrementAndGet();
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    public void turn(double range, double d2) {
        BotPlayer botPlayer = this.client.getPlayer();
        if (botPlayer != null && !this.uiScreenOpen) {
            Object object = this.client.getRenderStateLock();
            synchronized (object) {
                botPlayer.changeLookDirection(range, d2);
            }
        }
    }

    private void onAttackMiss(BotPlayer botPlayer, BotInteractionManager botInteractionManager) {
        if (botInteractionManager.getCurrentGameMode() != GameMode.CREATIVE) {
            this.attackCooldown = 10;
        }
        botPlayer.resetTicksSinceLastAttack();
    }

    public void releaseAttack() {
        this.attackHeld = false;
    }

    private void doItemUse(BotWorld botWorld, BotPlayer botPlayer, BotInteractionManager botInteractionManager) {
        if (botInteractionManager.isBreakingBlock()) {
            return;
        }
        this.itemUseCooldown = 4;
        if (botPlayer.isRiding()) {
            return;
        }
        HitResult hitResult = this.crosshairTarget;
        for (Hand hand : Hand.values()) {
            Object object;
            Object object2;
            ItemStack itemStack = botPlayer.getStackInHand(hand);
            if (!itemStack.isItemEnabled(botWorld.getEnabledFeatures())) {
                return;
            }
            if (hitResult != null) {
                switch (hitResult.getType()) {
                    case ENTITY: {
                        object2 = (EntityHitResult)hitResult;
                        object = ((EntityHitResult)object2).getEntity();
                        if (!botWorld.getWorldBorder().contains(((Entity)object).getBlockPos())) {
                            return;
                        }
                        ActionResult actionResult = botInteractionManager.interactEntityAtLocation(botPlayer, (Entity)object, (EntityHitResult)object2, hand);
                        if (!actionResult.isAccepted()) {
                            actionResult = botInteractionManager.interactEntity(botPlayer, (Entity)object, hand);
                        }
                        if (!(actionResult instanceof ActionResult.Success)) break;
                        ActionResult.Success success = (ActionResult.Success)actionResult;
                        if (success.swingSource() == ActionResult.SwingSource.CLIENT) {
                            botPlayer.swingHand(hand);
                        }
                        return;
                    }
                    case BLOCK: {
                        ActionResult actionResult;
                        object2 = (BlockHitResult)hitResult;
                        object = botInteractionManager.interactBlock(botPlayer, hand, (BlockHitResult)object2);
                        if (object instanceof ActionResult.Success) {
                            actionResult = (ActionResult.Success)object;
                            if (((ActionResult.Success)actionResult).swingSource() == ActionResult.SwingSource.CLIENT) {
                                botPlayer.swingHand(hand);
                            }
                            return;
                        }
                        if (!(object instanceof ActionResult.Fail)) break;
                        return;
                    }
                }
            }
            if (itemStack.isEmpty() || !((object = botInteractionManager.interactItem(botPlayer, hand)) instanceof ActionResult.Success)) continue;
            object2 = (ActionResult.Success)object;
            if (((ActionResult.Success)object2).swingSource() == ActionResult.SwingSource.CLIENT) {
                botPlayer.swingHand(hand);
            }
            return;
        }
    }

    private static void clearMovementInput(BotPlayer botPlayer) {
        botPlayer.input.playerInput = PlayerInput.DEFAULT;
        IlIll11I1lll1II1llI1I1II.II1Il11l111II11IIl(botPlayer.input, 0.0f);
        IlIll11I1lll1II1llI1I1II.l1I1IlllIlI(botPlayer.input, 0.0f);
    }

    public BotRemoteControl(BotClient botClient) {
        this.client = botClient;
    }

    private void applyMovementInput(FormField formField) {
    }

    private static HitResult findCrosshairTarget(BotPlayer botPlayer) {
        Box box;
        double range = botPlayer.getBlockInteractionRange();
        double d2 = botPlayer.getEntityInteractionRange();
        double d3 = Math.max(range, d2);
        double d4 = MathHelper.square(d3);
        Vec3d vec3d = botPlayer.getCameraPosVec(1.0f);
        HitResult hitResult = botPlayer.raycast(d3, 1.0f, false);
        double d5 = hitResult.getPos().squaredDistanceTo(vec3d);
        if (hitResult.getType() != HitResult.Type.MISS) {
            d4 = d5;
            d3 = Math.sqrt(d5);
        }
        Vec3d vec3d2 = botPlayer.getRotationVec(1.0f);
        Vec3d vec3d3 = vec3d.add(vec3d2.x * d3, vec3d2.y * d3, vec3d2.z * d3);
        EntityHitResult entityHitResult = ProjectileUtil.raycast(botPlayer, vec3d, vec3d3, box = botPlayer.getBoundingBox().stretch(vec3d2.multiply(d3)).expand(1.0, 1.0, 1.0), EntityPredicates.CAN_HIT, d4);
        return entityHitResult != null && entityHitResult.getPos().squaredDistanceTo(vec3d) < d5 ? BotRemoteControl.ensureTargetInRange(entityHitResult, vec3d, d2) : BotRemoteControl.ensureTargetInRange(hitResult, vec3d, range);
    }

    public void setMovement(boolean bl, boolean bl2, boolean bl3, boolean bl4, boolean bl5, boolean bl6, boolean bl7) {
        this.forward = bl;
        this.backward = bl2;
        this.left = bl3;
        this.right = bl4;
        this.jump = bl5;
        this.sneak = bl6;
        this.sprint = bl7;
    }

    @EventTarget
    public void onBotUpdate(l1Il1I1I1I1I1l1l1llI111I l1Il1I1I1I1I1l1l1llI111I2) {
        int n;
        boolean bl;
        BotInteractionManager botInteractionManager;
        BotWorld botWorld = l1Il1I1I1I1I1l1l1llI111I2.getWorld();
        BotPlayer botPlayer = l1Il1I1I1I1I1l1l1llI111I2.getPlayer();
        BotPlayHandler botPlayHandler = this.client.getPlayHandler();
        if (botWorld == null || botPlayer == null || botPlayHandler == null) {
            return;
        }
        try {
            botInteractionManager = botPlayHandler.getInteractionManager();
        }
        catch (IllegalStateException illegalStateException) {
            return;
        }
        if (this.attackCooldown > 0) {
            --this.attackCooldown;
        }
        if (this.itemUseCooldown > 0) {
            --this.itemUseCooldown;
        }
        boolean bl2 = this.uiScreenOpen || botPlayHandler.hasOpenScreen();
        this.crosshairTarget = BotRemoteControl.findCrosshairTarget(botPlayer);
        int n2 = this.requestedSlot.getAndSet(-1);
        if (n2 >= 0) {
            botPlayer.getInventory().setSelectedSlot(n2);
        }
        if (bl2) {
            this.attackPresses.set(0);
            this.usePresses.set(0);
            if (this.wasMovementActive) {
                BotRemoteControl.clearMovementInput(botPlayer);
                this.wasMovementActive = false;
            }
            if (this.wasAttackActive) {
                botInteractionManager.cancelBlockBreaking();
                this.wasAttackActive = false;
            }
            if (this.wasUseActive) {
                if (botPlayer.isUsingItem()) {
                    botInteractionManager.stopUsingItem(botPlayer);
                }
                this.wasUseActive = false;
            }
            return;
        }
        boolean bl3 = bl = this.forward || this.backward || this.left || this.right || this.jump || this.sneak || this.sprint;
        if (bl || this.wasMovementActive) {
            this.applyMovementInput(botPlayer);
        }
        this.wasMovementActive = bl;
        int n3 = this.dropRequest.getAndSet(0);
        if (n3 > 0 && !botPlayer.isSpectator()) {
            botPlayer.dropSelectedItem(n3 == 2);
        }
        if (this.swapHandsRequested) {
            this.swapHandsRequested = false;
            if (!botPlayer.isSpectator()) {
                botPlayHandler.sendPacket(new PlayerActionC2SPacket(PlayerActionC2SPacket.Action.SWAP_ITEM_WITH_OFFHAND, BlockPos.ORIGIN, Direction.DOWN));
            }
        }
        if (botPlayer.isUsingItem()) {
            if (!this.useHeld && this.wasUseActive) {
                botInteractionManager.stopUsingItem(botPlayer);
                this.wasUseActive = false;
            }
            this.attackPresses.set(0);
            this.usePresses.set(0);
        } else {
            int n4;
            this.wasUseActive = false;
            n = this.attackPresses.getAndSet(0);
            for (n4 = 0; n4 < n; n4 += 1) {
                this.doAttack(botWorld, botPlayer, botInteractionManager);
            }
            if (this.useHeld) {
                int n5 = n4 = this.itemUseCooldown == 0 ? 1 : 0;
                if (n4) {
                    this.usePresses.set(0);
                }
            } else {
                int n6 = n4 = this.usePresses.getAndSet(0) > 0 && this.itemUseCooldown == 0 ? 1 : 0;
            }
            if (n4) {
                this.doItemUse(botWorld, botPlayer, botInteractionManager);
                this.wasUseActive = true;
            }
        }
        n = this.attackHeld ? 1 : 0;
        if (n || this.wasAttackActive) {
            this.handleBlockBreaking(botWorld, botPlayer, botInteractionManager, n != 0);
        }
        this.wasAttackActive = n;
    }

    @Nullable
    public HitResult getCrosshairTarget() {
        return this.crosshairTarget;
    }

    public void setUiScreenOpen(boolean bl) {
        this.uiScreenOpen = bl;
    }

    public void requestDrop(boolean bl) {
        this.dropRequest.set(bl ? 2 : 1);
    }

    public void pressUse() {
        this.useHeld = true;
        this.usePresses.incrementAndGet();
    }

    private static int __aetherealVaultGate() {
        return 23070;
    }

    public void clickSlot(int n, int n2, SlotActionType slotActionType) {
        this.client.execute(() -> {
            BotPlayer botPlayer = this.client.getPlayer();
            BotPlayHandler botPlayHandler = this.client.getPlayHandler();
            if (botPlayer == null || botPlayHandler == null) {
                return;
            }
            try {
                botPlayHandler.getInteractionManager().clickSlot(botPlayer.currentScreenHandler.syncId, n, n2, slotActionType, botPlayer);
            }
            catch (Exception exception) {
                // empty catch block
            }
        });
    }
}

