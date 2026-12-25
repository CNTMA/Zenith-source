/*
 * Decompiled with CFR 0.152.
 */
package org.zenith.base.bot.view;

import java.util.List;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.network.PlayerListEntry;
import net.minecraft.client.render.VertexConsumerProvider;
import net.minecraft.client.render.command.OrderedRenderCommandQueue;
import net.minecraft.client.render.entity.BipedEntityRenderer;
import net.minecraft.client.render.entity.EntityRenderer;
import net.minecraft.client.render.entity.PlayerEntityRenderer;
import net.minecraft.client.render.entity.model.BipedEntityModel;
import net.minecraft.client.render.entity.state.PlayerEntityRenderState;
import net.minecraft.client.render.state.CameraRenderState;
import net.minecraft.client.util.DefaultSkinHelper;
import net.minecraft.client.util.math.MatrixStack;
import net.minecraft.entity.EntityAttachmentType;
import net.minecraft.entity.EntityPose;
import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.entity.player.PlayerModelPart;
import net.minecraft.entity.player.PlayerSkinType;
import net.minecraft.entity.player.SkinTextures;
import net.minecraft.item.CrossbowItem;
import net.minecraft.item.ItemStack;
import net.minecraft.item.Items;
import net.minecraft.item.consume.UseAction;
import net.minecraft.util.Arm;
import net.minecraft.util.Hand;
import net.minecraft.util.math.MathHelper;
import net.minecraft.util.math.Vec3d;
import org.jetbrains.annotations.Nullable;
import org.zenith.base.bot.net.BotPlayHandler;
import org.zenith.lIl1l1l1l1IIIlIl1lI11IlI11l;
import org.zenith.llII1lI1I1l;
import org.zenith.utility.mixin.accessors.EntityRenderDispatcherAccessor;

final class BotPlayerRenderer {
    private final PlayerEntityRenderState state = new PlayerEntityRenderState();
    private static final int __avt = 23070;

    @Nullable
    static PlayerEntityRenderer rendererFor(PlayerSkinType playerSkinType) {
        if (__avt == 23070) {
            PlayerEntityRenderer playerEntityRenderer;
            EntityRenderDispatcherAccessor entityRenderDispatcherAccessor = (EntityRenderDispatcherAccessor)((Object)MinecraftClient.getInstance().getEntityRenderDispatcher());
            EntityRenderer<? extends PlayerEntity, ?> entityRenderer = entityRenderDispatcherAccessor.zenith$getModelRenderers().get(playerSkinType);
            if (entityRenderer == null) {
                entityRenderer = entityRenderDispatcherAccessor.zenith$getModelRenderers().get(PlayerSkinType.WIDE);
            }
            return entityRenderer instanceof PlayerEntityRenderer ? (playerEntityRenderer = (PlayerEntityRenderer)entityRenderer) : null;
        }
        throw new IllegalStateException();
    }

    void submit(PlayerEntity playerEntity, @Nullable BotPlayHandler botPlayHandler, double range, double d2, double d3, float f, MatrixStack matrixStack, OrderedRenderCommandQueue orderedRenderCommandQueue, CameraRenderState cameraRenderState, int n, boolean bl) {
        SkinTextures skinTextures = BotPlayerRenderer.resolveSkin(playerEntity, botPlayHandler);
        PlayerEntityRenderer playerEntityRenderer = BotPlayerRenderer.rendererFor(skinTextures.model());
        if (playerEntityRenderer == null) {
            return;
        }
        PlayerEntityRenderState playerEntityRenderState = new PlayerEntityRenderState();
        BotPlayerRenderer.fillState(playerEntityRenderState, playerEntity, skinTextures, f, range, d2, d3, bl);
        playerEntityRenderState.light = n;
        matrixStack.push();
        matrixStack.translate(playerEntityRenderState.x - range, playerEntityRenderState.y - d2, playerEntityRenderState.z - d3);
        playerEntityRenderer.render(playerEntityRenderState, matrixStack, orderedRenderCommandQueue, cameraRenderState);
        matrixStack.pop();
    }

    BotPlayerRenderer() {
    }

    private static BipedEntityModel.ArmPose getArmPose(PlayerEntity playerEntity, Arm arm) {
        BipedEntityModel.ArmPose armPose = BotPlayerRenderer.getArmPose(playerEntity, playerEntity.getStackInHand(Hand.MAIN_HAND), Hand.MAIN_HAND);
        BipedEntityModel.ArmPose armPose2 = BotPlayerRenderer.getArmPose(playerEntity, playerEntity.getStackInHand(Hand.OFF_HAND), Hand.OFF_HAND);
        if (armPose.isTwoHanded()) {
            armPose2 = playerEntity.getStackInHand(Hand.OFF_HAND).isEmpty() ? BipedEntityModel.ArmPose.EMPTY : BipedEntityModel.ArmPose.ITEM;
        }
        return playerEntity.getMainArm() == arm ? armPose : armPose2;
    }

    static SkinTextures resolveSkin(PlayerEntity playerEntity, @Nullable BotPlayHandler botPlayHandler) {
        PlayerListEntry playerListEntry;
        if (botPlayHandler != null && (playerListEntry = botPlayHandler.getPlayerListEntry(playerEntity.getUuid())) != null) {
            try {
                return playerListEntry.getSkinTextures();
            }
            catch (Exception exception) {
                // empty catch block
            }
        }
        return DefaultSkinHelper.getSkinTextures(playerEntity.getUuid());
    }

    private static int __aetherealVaultGate() {
        return 23070;
    }

    private static BipedEntityModel.ArmPose getArmPose(PlayerEntity playerEntity, ItemStack itemStack, Hand hand) {
        if (itemStack.isEmpty()) {
            return BipedEntityModel.ArmPose.EMPTY;
        }
        if (playerEntity.getActiveHand() == hand && playerEntity.getItemUseTimeLeft() > 0) {
            UseAction useAction = itemStack.getUseAction();
            switch (useAction) {
                case BLOCK: {
                    return BipedEntityModel.ArmPose.BLOCK;
                }
                case BOW: {
                    return BipedEntityModel.ArmPose.BOW_AND_ARROW;
                }
                case TRIDENT: {
                    return BipedEntityModel.ArmPose.THROW_TRIDENT;
                }
                case SPEAR: {
                    return BipedEntityModel.ArmPose.SPEAR;
                }
                case CROSSBOW: {
                    return BipedEntityModel.ArmPose.CROSSBOW_CHARGE;
                }
                case SPYGLASS: {
                    return BipedEntityModel.ArmPose.SPYGLASS;
                }
                case TOOT_HORN: {
                    return BipedEntityModel.ArmPose.TOOT_HORN;
                }
                case BRUSH: {
                    return BipedEntityModel.ArmPose.BRUSH;
                }
            }
        } else if (!playerEntity.handSwinging && itemStack.isOf(Items.CROSSBOW) && CrossbowItem.isCharged(itemStack)) {
            return BipedEntityModel.ArmPose.CROSSBOW_HOLD;
        }
        return BipedEntityModel.ArmPose.ITEM;
    }

    private static void fillState(PlayerEntityRenderState playerEntityRenderState, PlayerEntity playerEntity, SkinTextures skinTextures, float f, double range, double d2, double d3, boolean bl) {
        playerEntityRenderState.x = MathHelper.lerp((double)f, playerEntity.lastRenderX, playerEntity.getX());
        playerEntityRenderState.y = MathHelper.lerp((double)f, playerEntity.lastRenderY, playerEntity.getY());
        playerEntityRenderState.z = MathHelper.lerp((double)f, playerEntity.lastRenderZ, playerEntity.getZ());
        playerEntityRenderState.invisible = playerEntity.isInvisible();
        playerEntityRenderState.age = (float)playerEntity.age + f;
        playerEntityRenderState.width = playerEntity.getWidth();
        playerEntityRenderState.height = playerEntity.getHeight();
        playerEntityRenderState.standingEyeHeight = playerEntity.getStandingEyeHeight();
        playerEntityRenderState.positionOffset = null;
        playerEntityRenderState.squaredDistanceToCamera = MathHelper.squaredMagnitude(playerEntityRenderState.x - range, playerEntityRenderState.y - d2, playerEntityRenderState.z - d3);
        playerEntityRenderState.sneaking = playerEntity.isSneaky();
        playerEntityRenderState.onFire = playerEntity.doesRenderOnFire();
        playerEntityRenderState.leashDatas = List.of();
        if (bl && playerEntityRenderState.squaredDistanceToCamera < 4096.0) {
            playerEntityRenderState.displayName = playerEntity.getDisplayName();
            playerEntityRenderState.nameLabelPos = playerEntity.getAttachments().getPointNullable(EntityAttachmentType.NAME_TAG, 0, playerEntity.getLerpedYaw(f));
        } else {
            playerEntityRenderState.displayName = null;
            playerEntityRenderState.nameLabelPos = null;
        }
        float f2 = MathHelper.lerpAngleDegrees(f, playerEntity.lastHeadYaw, playerEntity.headYaw);
        playerEntityRenderState.bodyYaw = MathHelper.lerpAngleDegrees(f, playerEntity.lastBodyYaw, playerEntity.bodyYaw);
        playerEntityRenderState.relativeHeadYaw = MathHelper.wrapDegrees(f2 - playerEntityRenderState.bodyYaw);
        playerEntityRenderState.pitch = playerEntity.getLerpedPitch(f);
        playerEntityRenderState.flipUpsideDown = false;
        if (!playerEntity.hasVehicle() && playerEntity.isAlive()) {
            playerEntityRenderState.limbSwingAnimationProgress = playerEntity.limbAnimator.getAnimationProgress(f);
            playerEntityRenderState.limbSwingAmplitude = playerEntity.limbAnimator.getAmplitude(f);
        } else {
            playerEntityRenderState.limbSwingAnimationProgress = 0.0f;
            playerEntityRenderState.limbSwingAmplitude = 0.0f;
        }
        playerEntityRenderState.headItemAnimationProgress = playerEntityRenderState.limbSwingAnimationProgress;
        playerEntityRenderState.baseScale = playerEntity.getScale();
        playerEntityRenderState.ageScale = playerEntity.getScaleFactor();
        playerEntityRenderState.pose = playerEntity.getPose();
        playerEntityRenderState.sleepingDirection = playerEntity.getSleepingDirection();
        if (playerEntityRenderState.sleepingDirection != null) {
            playerEntityRenderState.standingEyeHeight = playerEntity.getEyeHeight(EntityPose.STANDING);
        }
        playerEntityRenderState.shaking = playerEntity.isFrozen();
        playerEntityRenderState.baby = playerEntity.isBaby();
        playerEntityRenderState.touchingWater = playerEntity.isTouchingWater();
        playerEntityRenderState.usingRiptide = playerEntity.isUsingRiptide();
        playerEntityRenderState.hurt = playerEntity.hurtTime > 0 || playerEntity.deathTime > 0;
        playerEntityRenderState.wearingSkullType = null;
        playerEntityRenderState.wearingSkullProfile = null;
        playerEntityRenderState.headItemRenderState.clear();
        playerEntityRenderState.deathTime = playerEntity.deathTime > 0 ? (float)playerEntity.deathTime + f : 0.0f;
        playerEntityRenderState.invisibleToPlayer = false;
        playerEntityRenderState.outlineColor = 0;
        BipedEntityRenderer.updateBipedRenderState(playerEntity, playerEntityRenderState, f, MinecraftClient.getInstance().getItemModelManager());
        playerEntityRenderState.leftArmPose = BotPlayerRenderer.getArmPose(playerEntity, Arm.LEFT);
        playerEntityRenderState.rightArmPose = BotPlayerRenderer.getArmPose(playerEntity, Arm.RIGHT);
        playerEntityRenderState.skinTextures = skinTextures;
        playerEntityRenderState.stuckArrowCount = playerEntity.getStuckArrowCount();
        playerEntityRenderState.stingerCount = playerEntity.getStingerCount();
        playerEntityRenderState.spectator = playerEntity.isSpectator();
        playerEntityRenderState.hatVisible = playerEntity.isModelPartVisible(PlayerModelPart.HAT);
        playerEntityRenderState.jacketVisible = playerEntity.isModelPartVisible(PlayerModelPart.JACKET);
        playerEntityRenderState.leftPantsLegVisible = playerEntity.isModelPartVisible(PlayerModelPart.LEFT_PANTS_LEG);
        playerEntityRenderState.rightPantsLegVisible = playerEntity.isModelPartVisible(PlayerModelPart.RIGHT_PANTS_LEG);
        playerEntityRenderState.leftSleeveVisible = playerEntity.isModelPartVisible(PlayerModelPart.LEFT_SLEEVE);
        playerEntityRenderState.rightSleeveVisible = playerEntity.isModelPartVisible(PlayerModelPart.RIGHT_SLEEVE);
        playerEntityRenderState.capeVisible = false;
        playerEntityRenderState.glidingTicks = 0.0f;
        playerEntityRenderState.applyFlyingRotation = false;
        playerEntityRenderState.flyingRotation = 0.0f;
        playerEntityRenderState.playerName = null;
        playerEntityRenderState.leftShoulderParrotVariant = null;
        playerEntityRenderState.rightShoulderParrotVariant = null;
        playerEntityRenderState.id = playerEntity.getId();
        ((llII1lI1I1l)((Object)playerEntityRenderState)).zenith$setProfileName(playerEntity.getGameProfile().name());
        playerEntityRenderState.spyglassState.clear();
    }

    void render(PlayerEntity playerEntity, @Nullable BotPlayHandler botPlayHandler, double range, double d2, double d3, float f, MatrixStack matrixStack, VertexConsumerProvider vertexConsumerProvider, int n, boolean bl) {
        if (__avt == 23070) {
            SkinTextures skinTextures = BotPlayerRenderer.resolveSkin(playerEntity, botPlayHandler);
            PlayerEntityRenderer playerEntityRenderer = BotPlayerRenderer.rendererFor(skinTextures.model());
            if (playerEntityRenderer == null) {
                return;
            }
            BotPlayerRenderer.fillState(this.state, playerEntity, skinTextures, f, range, d2, d3, bl);
            double d4 = MathHelper.lerp((double)f, playerEntity.lastRenderX, playerEntity.getX());
            double d5 = MathHelper.lerp((double)f, playerEntity.lastRenderY, playerEntity.getY());
            double d6 = MathHelper.lerp((double)f, playerEntity.lastRenderZ, playerEntity.getZ());
            matrixStack.push();
            matrixStack.translate(d4 - range, d5 - d2, d6 - d3);
            this.state.light = n;
            if (vertexConsumerProvider instanceof VertexConsumerProvider.Immediate) {
                VertexConsumerProvider.Immediate immediate = (VertexConsumerProvider.Immediate)vertexConsumerProvider;
                lIl1l1l1l1IIIlIl1lI11IlI11l.II1Il11l111II11IIl(playerEntityRenderer, this.state, matrixStack, immediate, lIl1l1l1l1IIIlIl1lI11IlI11l.lIIl1llIlI1I11Il1I1Illll(new Vec3d(range, d2, d3)));
            }
            matrixStack.pop();
            return;
        }
        throw new IllegalStateException();
    }
}

