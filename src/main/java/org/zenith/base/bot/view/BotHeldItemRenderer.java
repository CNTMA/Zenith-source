/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.joml.Matrix4f
 *  org.joml.Matrix4fc
 *  org.joml.Quaternionfc
 */
package org.zenith.base.bot.view;

import net.minecraft.client.render.MapRenderState;
import net.minecraft.client.render.MapRenderer;
import net.minecraft.client.render.OverlayTexture;
import net.minecraft.client.render.RenderLayer;
import net.minecraft.client.render.RenderLayers;
import net.minecraft.client.render.VertexConsumer;
import net.minecraft.client.render.VertexConsumerProvider;
import net.minecraft.client.render.command.OrderedRenderCommandQueue;
import net.minecraft.client.render.entity.PlayerEntityRenderer;
import net.minecraft.client.render.item.ItemRenderState;
import net.minecraft.client.util.math.MatrixStack;
import net.minecraft.component.DataComponentTypes;
import net.minecraft.component.type.MapIdComponent;
import net.minecraft.entity.player.SkinTextures;
import net.minecraft.item.CrossbowItem;
import net.minecraft.item.FilledMapItem;
import net.minecraft.item.ItemDisplayContext;
import net.minecraft.item.ItemStack;
import net.minecraft.item.Items;
import net.minecraft.item.ShieldItem;
import net.minecraft.item.map.MapState;
import net.minecraft.util.Arm;
import net.minecraft.util.Hand;
import net.minecraft.util.Identifier;
import net.minecraft.util.math.MathHelper;
import net.minecraft.util.math.RotationAxis;
import org.jetbrains.annotations.Nullable;
import org.joml.Matrix4f;
import org.joml.Matrix4fc;
import org.joml.Quaternionfc;
import org.zenith.base.bot.net.BotPlayHandler;
import org.zenith.base.bot.view.BotPlayerRenderer;
import org.zenith.base.bot.world.BotPlayer;
import org.zenith.Globals;

final class BotHeldItemRenderer
implements Globals {
    private static final RenderLayer MAP_BACKGROUND;
    private static final RenderLayer MAP_BACKGROUND_CHECKERBOARD;
    private final MapRenderState mapRenderState = new MapRenderState();
    private ItemStack mainHand = ItemStack.EMPTY;
    private ItemStack offHand = ItemStack.EMPTY;
    private float equipProgressMainHand;
    private float prevEquipProgressMainHand;
    private float equipProgressOffHand;
    private float prevEquipProgressOffHand;
    private static final int __avt = 23070;

    private void renderFirstPersonMap(BotPlayer botPlayer, MatrixStack matrixStack, OrderedRenderCommandQueue orderedRenderCommandQueue, int n, ItemStack itemStack) {
        VertexConsumerProvider.Immediate immediate = GC.getBufferBuilders().getEntityVertexConsumers();
        matrixStack.multiply((Quaternionfc)RotationAxis.POSITIVE_Y.rotationDegrees(180.0f));
        matrixStack.multiply((Quaternionfc)RotationAxis.POSITIVE_Z.rotationDegrees(180.0f));
        matrixStack.scale(0.38f, 0.38f, 0.38f);
        matrixStack.translate(-0.5f, -0.5f, 0.0f);
        matrixStack.scale(0.0078125f, 0.0078125f, 0.0078125f);
        MapIdComponent mapIdComponent = itemStack.get(DataComponentTypes.MAP_ID);
        MapState mapState = FilledMapItem.getMapState(mapIdComponent, botPlayer.getEntityWorld());
        VertexConsumer vertexConsumer = immediate.getBuffer(mapState == null ? MAP_BACKGROUND : MAP_BACKGROUND_CHECKERBOARD);
        Matrix4f matrix4f = matrixStack.peek().getPositionMatrix();
        vertexConsumer.vertex((Matrix4fc)matrix4f, -7.0f, 135.0f, 0.0f).color(-1).texture(0.0f, 1.0f).light(n);
        vertexConsumer.vertex((Matrix4fc)matrix4f, 135.0f, 135.0f, 0.0f).color(-1).texture(1.0f, 1.0f).light(n);
        vertexConsumer.vertex((Matrix4fc)matrix4f, 135.0f, -7.0f, 0.0f).color(-1).texture(1.0f, 0.0f).light(n);
        vertexConsumer.vertex((Matrix4fc)matrix4f, -7.0f, -7.0f, 0.0f).color(-1).texture(0.0f, 0.0f).light(n);
        if (mapState != null) {
            MapRenderer mapRenderer = GC.getMapRenderer();
            mapRenderer.update(mapIdComponent, mapState, this.mapRenderState);
            mapRenderer.draw(this.mapRenderState, matrixStack, orderedRenderCommandQueue, false, n);
        }
    }

    private void applyEquipOffset(MatrixStack matrixStack, Arm arm, float f) {
        int n = arm == Arm.RIGHT ? 1 : -1;
        matrixStack.translate((float)n * 0.56f, -0.52f + f * -0.6f, -0.72f);
    }

    private void renderItem(BotPlayer botPlayer, ItemStack itemStack, ItemDisplayContext itemDisplayContext, boolean bl, MatrixStack matrixStack, OrderedRenderCommandQueue orderedRenderCommandQueue, int n) {
        if (!itemStack.isEmpty()) {
            ItemRenderState itemRenderState = new ItemRenderState();
            GC.getItemModelManager().clearAndUpdate(itemRenderState, itemStack, itemDisplayContext, botPlayer.getEntityWorld(), botPlayer, botPlayer.getId() + itemDisplayContext.ordinal());
            itemRenderState.render(matrixStack, orderedRenderCommandQueue, n, OverlayTexture.DEFAULT_UV, 0);
        }
    }

    void snap(BotPlayer botPlayer) {
        if (__avt == 23070) {
            this.mainHand = botPlayer.getMainHandStack();
            this.offHand = botPlayer.getOffHandStack();
            this.prevEquipProgressMainHand = 1.0f;
            this.equipProgressMainHand = 1.0f;
            this.prevEquipProgressOffHand = 1.0f;
            this.equipProgressOffHand = 1.0f;
            return;
        }
        throw new IllegalStateException();
    }

    void tick(BotPlayer botPlayer) {
        if (__avt == 23070) {
            this.prevEquipProgressMainHand = this.equipProgressMainHand;
            this.prevEquipProgressOffHand = this.equipProgressOffHand;
            ItemStack itemStack = botPlayer.getMainHandStack();
            ItemStack itemStack2 = botPlayer.getOffHandStack();
            if (this.shouldSkipHandAnimationOnSwap(this.mainHand, itemStack)) {
                this.mainHand = itemStack;
            }
            if (this.shouldSkipHandAnimationOnSwap(this.offHand, itemStack2)) {
                this.offHand = itemStack2;
            }
            if (botPlayer.isRiding()) {
                this.equipProgressMainHand = MathHelper.clamp(this.equipProgressMainHand - 0.4f, 0.0f, 1.0f);
                this.equipProgressOffHand = MathHelper.clamp(this.equipProgressOffHand - 0.4f, 0.0f, 1.0f);
            } else {
                float f = botPlayer.getAttackCooldownProgress(1.0f);
                float f2 = this.mainHand != itemStack ? 0.0f : f * f * f;
                float f3 = this.offHand != itemStack2 ? 0.0f : 1.0f;
                this.equipProgressMainHand += MathHelper.clamp(f2 - this.equipProgressMainHand, -0.4f, 0.4f);
                this.equipProgressOffHand += MathHelper.clamp(f3 - this.equipProgressOffHand, -0.4f, 0.4f);
            }
            if (this.equipProgressMainHand < 0.1f) {
                this.mainHand = itemStack;
            }
            if (this.equipProgressOffHand < 0.1f) {
                this.offHand = itemStack2;
            }
            return;
        }
        throw new IllegalStateException();
    }

    private boolean shouldSkipHandAnimationOnSwap(ItemStack itemStack, ItemStack itemStack2) {
        return ItemStack.areEqual(itemStack, itemStack2) || !GC.getItemModelManager().hasHandAnimationOnSwap(itemStack2);
    }

    private void applyEatOrDrinkTransformation(MatrixStack matrixStack, float f, Arm arm, ItemStack itemStack, BotPlayer botPlayer) {
        float f2;
        float f3 = (float)botPlayer.getItemUseTimeLeft() - f + 1.0f;
        float f4 = f3 / (float)itemStack.getMaxUseTime(botPlayer);
        if (f4 < 0.8f) {
            f2 = MathHelper.abs(MathHelper.cos(f3 / 4.0f * (float)Math.PI) * 0.1f);
            matrixStack.translate(0.0f, f2, 0.0f);
        }
        f2 = 1.0f - (float)Math.pow(f4, 27.0);
        int n = arm == Arm.RIGHT ? 1 : -1;
        matrixStack.translate(f2 * 0.6f * (float)n, f2 * -0.5f, 0.0f);
        matrixStack.multiply((Quaternionfc)RotationAxis.POSITIVE_Y.rotationDegrees((float)n * f2 * 90.0f));
        matrixStack.multiply((Quaternionfc)RotationAxis.POSITIVE_X.rotationDegrees(f2 * 10.0f));
        matrixStack.multiply((Quaternionfc)RotationAxis.POSITIVE_Z.rotationDegrees((float)n * f2 * 30.0f));
    }

    private void renderMapInOneHand(BotPlayer botPlayer, @Nullable BotPlayHandler botPlayHandler, MatrixStack matrixStack, OrderedRenderCommandQueue orderedRenderCommandQueue, int n, float f, Arm arm, float f2, ItemStack itemStack) {
        float f3 = arm == Arm.RIGHT ? 1.0f : -1.0f;
        matrixStack.translate(f3 * 0.125f, -0.125f, 0.0f);
        if (!botPlayer.isInvisible()) {
            matrixStack.push();
            matrixStack.multiply((Quaternionfc)RotationAxis.POSITIVE_Z.rotationDegrees(f3 * 10.0f));
            this.renderArmHoldingItem(botPlayer, botPlayHandler, matrixStack, orderedRenderCommandQueue, n, f, f2, arm);
            matrixStack.pop();
        }
        matrixStack.push();
        matrixStack.translate(f3 * 0.51f, -0.08f + f * -1.2f, -0.75f);
        float f4 = MathHelper.sqrt(f2);
        float f5 = MathHelper.sin(f4 * (float)Math.PI);
        float f6 = -0.5f * f5;
        float f7 = 0.4f * MathHelper.sin(f4 * ((float)Math.PI * 2));
        float f8 = -0.3f * MathHelper.sin(f2 * (float)Math.PI);
        matrixStack.translate(f3 * f6, f7 - 0.3f * f5, f8);
        matrixStack.multiply((Quaternionfc)RotationAxis.POSITIVE_X.rotationDegrees(f5 * -45.0f));
        matrixStack.multiply((Quaternionfc)RotationAxis.POSITIVE_Y.rotationDegrees(f3 * f5 * -30.0f));
        this.renderFirstPersonMap(botPlayer, matrixStack, orderedRenderCommandQueue, n, itemStack);
        matrixStack.pop();
    }

    BotHeldItemRenderer() {
    }

    private void applyBrushTransformation(MatrixStack matrixStack, float f, Arm arm, BotPlayer botPlayer, float f2) {
        this.applyEquipOffset(matrixStack, arm, f2);
        float f3 = botPlayer.getItemUseTimeLeft() % 10;
        float f4 = f3 - f + 1.0f;
        float f5 = 1.0f - f4 / 10.0f;
        float f6 = -15.0f + 75.0f * MathHelper.cos(f5 * 2.0f * (float)Math.PI);
        if (arm != Arm.RIGHT) {
            matrixStack.translate(0.1, 0.83, 0.35);
            matrixStack.multiply((Quaternionfc)RotationAxis.POSITIVE_X.rotationDegrees(-80.0f));
            matrixStack.multiply((Quaternionfc)RotationAxis.POSITIVE_Y.rotationDegrees(-90.0f));
            matrixStack.multiply((Quaternionfc)RotationAxis.POSITIVE_X.rotationDegrees(f6));
            matrixStack.translate(-0.3, 0.22, 0.35);
        } else {
            matrixStack.translate(-0.25, 0.22, 0.35);
            matrixStack.multiply((Quaternionfc)RotationAxis.POSITIVE_X.rotationDegrees(-80.0f));
            matrixStack.multiply((Quaternionfc)RotationAxis.POSITIVE_Y.rotationDegrees(90.0f));
            matrixStack.multiply((Quaternionfc)RotationAxis.POSITIVE_X.rotationDegrees(f6));
        }
    }

    private void renderMapInBothHands(BotPlayer botPlayer, @Nullable BotPlayHandler botPlayHandler, MatrixStack matrixStack, OrderedRenderCommandQueue orderedRenderCommandQueue, int n, float f, float f2, float f3) {
        float f4 = MathHelper.sqrt(f3);
        float f5 = -0.2f * MathHelper.sin(f3 * (float)Math.PI);
        float f6 = -0.4f * MathHelper.sin(f4 * (float)Math.PI);
        matrixStack.translate(0.0f, -f5 / 2.0f, f6);
        float f7 = this.getMapAngle(f);
        matrixStack.translate(0.0f, 0.04f + f2 * -1.2f + f7 * -0.5f, -0.72f);
        matrixStack.multiply((Quaternionfc)RotationAxis.POSITIVE_X.rotationDegrees(f7 * -85.0f));
        if (!botPlayer.isInvisible()) {
            matrixStack.push();
            matrixStack.multiply((Quaternionfc)RotationAxis.POSITIVE_Y.rotationDegrees(90.0f));
            this.renderPlainArm(botPlayer, botPlayHandler, matrixStack, orderedRenderCommandQueue, n, Arm.RIGHT);
            this.renderPlainArm(botPlayer, botPlayHandler, matrixStack, orderedRenderCommandQueue, n, Arm.LEFT);
            matrixStack.pop();
        }
        float f8 = MathHelper.sin(f4 * (float)Math.PI);
        matrixStack.multiply((Quaternionfc)RotationAxis.POSITIVE_X.rotationDegrees(f8 * 20.0f));
        matrixStack.scale(2.0f, 2.0f, 2.0f);
        this.renderFirstPersonMap(botPlayer, matrixStack, orderedRenderCommandQueue, n, this.mainHand);
    }

    private void applySwingOffset(MatrixStack matrixStack, Arm arm, float f) {
        int n = arm == Arm.RIGHT ? 1 : -1;
        float f2 = MathHelper.sin(f * f * (float)Math.PI);
        matrixStack.multiply((Quaternionfc)RotationAxis.POSITIVE_Y.rotationDegrees((float)n * (45.0f + f2 * -20.0f)));
        float f3 = MathHelper.sin(MathHelper.sqrt(f) * (float)Math.PI);
        matrixStack.multiply((Quaternionfc)RotationAxis.POSITIVE_Z.rotationDegrees((float)n * f3 * -20.0f));
        matrixStack.multiply((Quaternionfc)RotationAxis.POSITIVE_X.rotationDegrees(f3 * -80.0f));
        matrixStack.multiply((Quaternionfc)RotationAxis.POSITIVE_Y.rotationDegrees((float)n * -45.0f));
    }

    private void renderArmHoldingItem(BotPlayer botPlayer, @Nullable BotPlayHandler botPlayHandler, MatrixStack matrixStack, OrderedRenderCommandQueue orderedRenderCommandQueue, int n, float f, float f2, Arm arm) {
        boolean bl = arm != Arm.LEFT;
        float f3 = bl ? 1.0f : -1.0f;
        float f4 = MathHelper.sqrt(f2);
        float f5 = -0.3f * MathHelper.sin(f4 * (float)Math.PI);
        float f6 = 0.4f * MathHelper.sin(f4 * ((float)Math.PI * 2));
        float f7 = -0.4f * MathHelper.sin(f2 * (float)Math.PI);
        matrixStack.translate(f3 * (f5 + 0.64000005f), f6 + -0.6f + f * -0.6f, f7 + -0.71999997f);
        matrixStack.multiply((Quaternionfc)RotationAxis.POSITIVE_Y.rotationDegrees(f3 * 45.0f));
        float f8 = MathHelper.sin(f2 * f2 * (float)Math.PI);
        float f9 = MathHelper.sin(f4 * (float)Math.PI);
        matrixStack.multiply((Quaternionfc)RotationAxis.POSITIVE_Y.rotationDegrees(f3 * f9 * 70.0f));
        matrixStack.multiply((Quaternionfc)RotationAxis.POSITIVE_Z.rotationDegrees(f3 * f8 * -20.0f));
        matrixStack.translate(f3 * -1.0f, 3.6f, 3.5f);
        matrixStack.multiply((Quaternionfc)RotationAxis.POSITIVE_Z.rotationDegrees(f3 * 120.0f));
        matrixStack.multiply((Quaternionfc)RotationAxis.POSITIVE_X.rotationDegrees(200.0f));
        matrixStack.multiply((Quaternionfc)RotationAxis.POSITIVE_Y.rotationDegrees(f3 * -135.0f));
        matrixStack.translate(f3 * 5.6f, 0.0f, 0.0f);
        this.renderArm(botPlayer, botPlayHandler, matrixStack, orderedRenderCommandQueue, n, arm);
    }

    private void renderArm(BotPlayer botPlayer, @Nullable BotPlayHandler botPlayHandler, MatrixStack matrixStack, OrderedRenderCommandQueue orderedRenderCommandQueue, int n, Arm arm) {
        SkinTextures skinTextures = BotPlayerRenderer.resolveSkin(botPlayer, botPlayHandler);
        PlayerEntityRenderer playerEntityRenderer = BotPlayerRenderer.rendererFor(skinTextures.model());
        if (playerEntityRenderer == null) {
            return;
        }
        Identifier identifier = skinTextures.body().texturePath();
        if (arm == Arm.RIGHT) {
            playerEntityRenderer.renderRightArm(matrixStack, orderedRenderCommandQueue, n, identifier, true);
        } else {
            playerEntityRenderer.renderLeftArm(matrixStack, orderedRenderCommandQueue, n, identifier, true);
        }
    }

    private void swingArm(float f, float f2, MatrixStack matrixStack, int n, Arm arm) {
        float f3 = -0.4f * MathHelper.sin(MathHelper.sqrt(f) * (float)Math.PI);
        float f4 = 0.2f * MathHelper.sin(MathHelper.sqrt(f) * ((float)Math.PI * 2));
        float f5 = -0.2f * MathHelper.sin(f * (float)Math.PI);
        matrixStack.translate((float)n * f3, f4, f5);
        this.applyEquipOffset(matrixStack, arm, f2);
        this.applySwingOffset(matrixStack, arm, f);
    }

    private void renderPlainArm(BotPlayer botPlayer, @Nullable BotPlayHandler botPlayHandler, MatrixStack matrixStack, OrderedRenderCommandQueue orderedRenderCommandQueue, int n, Arm arm) {
        matrixStack.push();
        float f = arm == Arm.RIGHT ? 1.0f : -1.0f;
        matrixStack.multiply((Quaternionfc)RotationAxis.POSITIVE_Y.rotationDegrees(92.0f));
        matrixStack.multiply((Quaternionfc)RotationAxis.POSITIVE_X.rotationDegrees(45.0f));
        matrixStack.multiply((Quaternionfc)RotationAxis.POSITIVE_Z.rotationDegrees(f * -41.0f));
        matrixStack.translate(f * 0.3f, -1.1f, 0.45f);
        this.renderArm(botPlayer, botPlayHandler, matrixStack, orderedRenderCommandQueue, n, arm);
        matrixStack.pop();
    }

    private static boolean isChargedCrossbow(ItemStack itemStack) {
        return itemStack.isOf(Items.CROSSBOW) && CrossbowItem.isCharged(itemStack);
    }

    void render(BotPlayer botPlayer, @Nullable BotPlayHandler botPlayHandler, float f, MatrixStack matrixStack, OrderedRenderCommandQueue orderedRenderCommandQueue, int n) {
        float f2;
        float f3;
        float f4 = botPlayer.getHandSwingProgress(f);
        Hand hand = botPlayer.preferredHand != null ? botPlayer.preferredHand : Hand.MAIN_HAND;
        float f5 = botPlayer.getLerpedPitch(f);
        HandRenderType handRenderType = BotHeldItemRenderer.getHandRenderType(botPlayer);
        if (handRenderType.renderMainHand) {
            f3 = hand == Hand.MAIN_HAND ? f4 : 0.0f;
            f2 = 1.0f - MathHelper.lerp(f, this.prevEquipProgressMainHand, this.equipProgressMainHand);
            this.renderFirstPersonItem(botPlayer, botPlayHandler, f, f5, Hand.MAIN_HAND, f3, this.mainHand, f2, matrixStack, orderedRenderCommandQueue, n);
        }
        if (handRenderType.renderOffHand) {
            f3 = hand == Hand.OFF_HAND ? f4 : 0.0f;
            f2 = 1.0f - MathHelper.lerp(f, this.prevEquipProgressOffHand, this.equipProgressOffHand);
            this.renderFirstPersonItem(botPlayer, botPlayHandler, f, f5, Hand.OFF_HAND, f3, this.offHand, f2, matrixStack, orderedRenderCommandQueue, n);
        }
    }

    private static HandRenderType getUsingItemHandRenderType(BotPlayer botPlayer) {
        ItemStack itemStack = botPlayer.getActiveItem();
        Hand hand = botPlayer.getActiveHand();
        if (!itemStack.isOf(Items.BOW) && !itemStack.isOf(Items.CROSSBOW)) {
            return hand == Hand.MAIN_HAND && BotHeldItemRenderer.isChargedCrossbow(botPlayer.getOffHandStack()) ? HandRenderType.RENDER_MAIN_HAND_ONLY : HandRenderType.RENDER_BOTH_HANDS;
        }
        return HandRenderType.shouldOnlyRender(hand);
    }

    private static int __aetherealVaultGate() {
        return 23070;
    }

    private void renderFirstPersonItem(BotPlayer botPlayer, @Nullable BotPlayHandler botPlayHandler, float f, float f2, Hand hand, float f3, ItemStack itemStack, float f4, MatrixStack matrixStack, OrderedRenderCommandQueue orderedRenderCommandQueue, int n) {
        block24: {
            boolean bl;
            block28: {
                int n2;
                Arm arm;
                block27: {
                    block26: {
                        int n3;
                        boolean bl2;
                        block25: {
                            block23: {
                                if (botPlayer.isUsingSpyglass()) {
                                    return;
                                }
                                bl2 = hand == Hand.MAIN_HAND;
                                arm = bl2 ? botPlayer.getMainArm() : botPlayer.getMainArm().getOpposite();
                                matrixStack.push();
                                if (!itemStack.isEmpty()) break block23;
                                if (bl2 && !botPlayer.isInvisible()) {
                                    this.renderArmHoldingItem(botPlayer, botPlayHandler, matrixStack, orderedRenderCommandQueue, n, f4, f3, arm);
                                }
                                break block24;
                            }
                            if (!itemStack.contains(DataComponentTypes.MAP_ID)) break block25;
                            if (bl2 && this.offHand.isEmpty()) {
                                this.renderMapInBothHands(botPlayer, botPlayHandler, matrixStack, orderedRenderCommandQueue, n, f2, f4, f3);
                            } else {
                                this.renderMapInOneHand(botPlayer, botPlayHandler, matrixStack, orderedRenderCommandQueue, n, f4, arm, f3, itemStack);
                            }
                            break block24;
                        }
                        if (!itemStack.isOf(Items.CROSSBOW)) break block26;
                        boolean bl3 = CrossbowItem.isCharged(itemStack);
                        boolean bl4 = arm == Arm.RIGHT;
                        int n4 = n3 = bl4 ? 1 : -1;
                        if (botPlayer.isUsingItem() && botPlayer.getItemUseTimeLeft() > 0 && botPlayer.getActiveHand() == hand) {
                            this.applyEquipOffset(matrixStack, arm, f4);
                            matrixStack.translate((float)n3 * -0.4785682f, -0.094387f, 0.05731531f);
                            matrixStack.multiply((Quaternionfc)RotationAxis.POSITIVE_X.rotationDegrees(-11.935f));
                            matrixStack.multiply((Quaternionfc)RotationAxis.POSITIVE_Y.rotationDegrees((float)n3 * 65.3f));
                            matrixStack.multiply((Quaternionfc)RotationAxis.POSITIVE_Z.rotationDegrees((float)n3 * -9.785f));
                            float f5 = (float)itemStack.getMaxUseTime(botPlayer) - ((float)botPlayer.getItemUseTimeLeft() - f + 1.0f);
                            float f6 = f5 / (float)CrossbowItem.getPullTime(itemStack, botPlayer);
                            if (f6 > 1.0f) {
                                f6 = 1.0f;
                            }
                            if (f6 > 0.1f) {
                                float f7 = MathHelper.sin((f5 - 0.1f) * 1.3f) * (f6 - 0.1f);
                                matrixStack.translate(0.0f, f7 * 0.004f, 0.0f);
                            }
                            matrixStack.translate(0.0f, 0.0f, f6 * 0.04f);
                            matrixStack.scale(1.0f, 1.0f, 1.0f + f6 * 0.2f);
                            matrixStack.multiply((Quaternionfc)RotationAxis.NEGATIVE_Y.rotationDegrees((float)n3 * 45.0f));
                        } else {
                            this.swingArm(f3, f4, matrixStack, n3, arm);
                            if (bl3 && f3 < 0.001f && bl2) {
                                matrixStack.translate((float)n3 * -0.641864f, 0.0f, 0.0f);
                                matrixStack.multiply((Quaternionfc)RotationAxis.POSITIVE_Y.rotationDegrees((float)n3 * 10.0f));
                            }
                        }
                        this.renderItem(botPlayer, itemStack, bl4 ? ItemDisplayContext.FIRST_PERSON_RIGHT_HAND : ItemDisplayContext.FIRST_PERSON_LEFT_HAND, !bl4, matrixStack, orderedRenderCommandQueue, n);
                        break block24;
                    }
                    bl = arm == Arm.RIGHT;
                    int n5 = n2 = bl ? 1 : -1;
                    if (!botPlayer.isUsingItem() || botPlayer.getItemUseTimeLeft() <= 0 || botPlayer.getActiveHand() != hand) break block27;
                    switch (itemStack.getUseAction()) {
                        case NONE: {
                            this.applyEquipOffset(matrixStack, arm, f4);
                            break;
                        }
                        case EAT: 
                        case DRINK: {
                            this.applyEatOrDrinkTransformation(matrixStack, f, arm, itemStack, botPlayer);
                            this.applyEquipOffset(matrixStack, arm, f4);
                            break;
                        }
                        case BLOCK: {
                            this.applyEquipOffset(matrixStack, arm, f4);
                            if (!(itemStack.getItem() instanceof ShieldItem)) {
                                matrixStack.translate((float)n2 * -0.14142136f, 0.08f, 0.14142136f);
                                matrixStack.multiply((Quaternionfc)RotationAxis.POSITIVE_X.rotationDegrees(-102.25f));
                                matrixStack.multiply((Quaternionfc)RotationAxis.POSITIVE_Y.rotationDegrees((float)n2 * 13.365f));
                                matrixStack.multiply((Quaternionfc)RotationAxis.POSITIVE_Z.rotationDegrees((float)n2 * 78.05f));
                                break;
                            }
                            break block28;
                        }
                        case BOW: {
                            this.applyEquipOffset(matrixStack, arm, f4);
                            matrixStack.translate((float)n2 * -0.2785682f, 0.18344387f, 0.15731531f);
                            matrixStack.multiply((Quaternionfc)RotationAxis.POSITIVE_X.rotationDegrees(-13.935f));
                            matrixStack.multiply((Quaternionfc)RotationAxis.POSITIVE_Y.rotationDegrees((float)n2 * 35.3f));
                            matrixStack.multiply((Quaternionfc)RotationAxis.POSITIVE_Z.rotationDegrees((float)n2 * -9.785f));
                            float f8 = (float)itemStack.getMaxUseTime(botPlayer) - ((float)botPlayer.getItemUseTimeLeft() - f + 1.0f);
                            float f9 = f8 / 20.0f;
                            f9 = (f9 * f9 + f9 * 2.0f) / 3.0f;
                            if (f9 > 1.0f) {
                                f9 = 1.0f;
                            }
                            if (f9 > 0.1f) {
                                float f10 = MathHelper.sin((f8 - 0.1f) * 1.3f) * (f9 - 0.1f);
                                matrixStack.translate(0.0f, f10 * 0.004f, 0.0f);
                            }
                            matrixStack.translate(0.0f, 0.0f, f9 * 0.04f);
                            matrixStack.scale(1.0f, 1.0f, 1.0f + f9 * 0.2f);
                            matrixStack.multiply((Quaternionfc)RotationAxis.NEGATIVE_Y.rotationDegrees((float)n2 * 45.0f));
                            break;
                        }
                        case SPEAR: {
                            this.applyEquipOffset(matrixStack, arm, f4);
                            matrixStack.translate((float)n2 * -0.5f, 0.7f, 0.1f);
                            matrixStack.multiply((Quaternionfc)RotationAxis.POSITIVE_X.rotationDegrees(-55.0f));
                            matrixStack.multiply((Quaternionfc)RotationAxis.POSITIVE_Y.rotationDegrees((float)n2 * 35.3f));
                            matrixStack.multiply((Quaternionfc)RotationAxis.POSITIVE_Z.rotationDegrees((float)n2 * -9.785f));
                            float f11 = (float)itemStack.getMaxUseTime(botPlayer) - ((float)botPlayer.getItemUseTimeLeft() - f + 1.0f);
                            float f12 = Math.min(f11 / 10.0f, 1.0f);
                            if (f12 > 0.1f) {
                                float f13 = MathHelper.sin((f11 - 0.1f) * 1.3f) * (f12 - 0.1f);
                                matrixStack.translate(0.0f, f13 * 0.004f, 0.0f);
                            }
                            matrixStack.translate(0.0f, 0.0f, f12 * 0.2f);
                            matrixStack.scale(1.0f, 1.0f, 1.0f + f12 * 0.2f);
                            matrixStack.multiply((Quaternionfc)RotationAxis.NEGATIVE_Y.rotationDegrees((float)n2 * 45.0f));
                            break;
                        }
                        case BRUSH: {
                            this.applyBrushTransformation(matrixStack, f, arm, botPlayer, f4);
                            break;
                        }
                        default: {
                            this.swingArm(f3, f4, matrixStack, n2, arm);
                            break;
                        }
                    }
                    break block28;
                }
                if (botPlayer.isUsingRiptide()) {
                    this.applyEquipOffset(matrixStack, arm, f4);
                    matrixStack.translate((float)n2 * -0.4f, 0.8f, 0.3f);
                    matrixStack.multiply((Quaternionfc)RotationAxis.POSITIVE_Y.rotationDegrees((float)n2 * 65.0f));
                    matrixStack.multiply((Quaternionfc)RotationAxis.POSITIVE_Z.rotationDegrees((float)n2 * -85.0f));
                } else {
                    this.swingArm(f3, f4, matrixStack, n2, arm);
                }
            }
            this.renderItem(botPlayer, itemStack, bl ? ItemDisplayContext.FIRST_PERSON_RIGHT_HAND : ItemDisplayContext.FIRST_PERSON_LEFT_HAND, !bl, matrixStack, orderedRenderCommandQueue, n);
        }
        matrixStack.pop();
    }

    static {
        __avt = BotHeldItemRenderer.__aetherealVaultGate();
        MAP_BACKGROUND = RenderLayers.text(Identifier.ofVanilla("textures/map/map_background.png"));
        MAP_BACKGROUND_CHECKERBOARD = RenderLayers.text(Identifier.ofVanilla("textures/map/map_background_checkerboard.png"));
    }

    private static HandRenderType getHandRenderType(BotPlayer botPlayer) {
        boolean bl;
        ItemStack itemStack = botPlayer.getMainHandStack();
        ItemStack itemStack2 = botPlayer.getOffHandStack();
        boolean bl2 = itemStack.isOf(Items.BOW) || itemStack2.isOf(Items.BOW);
        boolean bl3 = bl = itemStack.isOf(Items.CROSSBOW) || itemStack2.isOf(Items.CROSSBOW);
        if (!bl2 && !bl) {
            return HandRenderType.RENDER_BOTH_HANDS;
        }
        if (botPlayer.isUsingItem()) {
            return BotHeldItemRenderer.getUsingItemHandRenderType(botPlayer);
        }
        return BotHeldItemRenderer.isChargedCrossbow(itemStack) ? HandRenderType.RENDER_MAIN_HAND_ONLY : HandRenderType.RENDER_BOTH_HANDS;
    }

    private float getMapAngle(float f) {
        float f2 = 1.0f - f / 45.0f + 0.1f;
        f2 = MathHelper.clamp(f2, 0.0f, 1.0f);
        return -MathHelper.cos(f2 * (float)Math.PI) * 0.5f + 0.5f;
    }

    public static final class HandRenderType
    extends Enum<HandRenderType> {
        public static final /* enum */ HandRenderType RENDER_BOTH_HANDS;
        public static final /* enum */ HandRenderType RENDER_MAIN_HAND_ONLY;
        public static final /* enum */ HandRenderType RENDER_OFF_HAND_ONLY;
        final boolean renderMainHand;
        final boolean renderOffHand;
        private static final /* synthetic */ HandRenderType[] $VALUES;
        private static final int __avt = 23070;

        private HandRenderType(boolean bl, boolean bl2) {
            this.renderMainHand = bl;
            this.renderOffHand = bl2;
        }

        public static HandRenderType valueOf(String string) {
            if (__avt == 23070) {
                return Enum.valueOf(HandRenderType.class, string);
            }
            throw new IllegalStateException();
        }

        static HandRenderType shouldOnlyRender(Hand hand) {
            return hand == Hand.MAIN_HAND ? RENDER_MAIN_HAND_ONLY : RENDER_OFF_HAND_ONLY;
        }

        public static HandRenderType[] values() {
            if (__avt == 23070) {
                return (HandRenderType[])$VALUES.clone();
            }
            throw new IllegalStateException();
        }

        private static int __aetherealVaultGate() {
            return 23070;
        }

        private static /* synthetic */ HandRenderType[] $values() {
            return new HandRenderType[]{RENDER_BOTH_HANDS, RENDER_MAIN_HAND_ONLY, RENDER_OFF_HAND_ONLY};
        }

        static {
            __avt = HandRenderType.__aetherealVaultGate();
            RENDER_BOTH_HANDS = new HandRenderType(true, true);
            RENDER_MAIN_HAND_ONLY = new HandRenderType(true, false);
            RENDER_OFF_HAND_ONLY = new HandRenderType(false, true);
            $VALUES = HandRenderType.$values();
        }
    }
}

