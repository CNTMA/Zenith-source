/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  lombok.Generated
 *  org.lwjgl.glfw.GLFW
 *  project.weye.metadata.Allow2Generation
 *  project.weye.metadata.Allow2Generation$GenerationLevel
 */
package org.zenith;

import java.lang.invoke.MethodHandle;
import java.lang.runtime.ObjectMethods;
import java.util.ArrayList;
import java.util.List;
import java.util.function.Predicate;
import java.util.stream.Stream;
import java.util.stream.StreamSupport;
import lombok.Generated;
import net.minecraft.block.Block;
import net.minecraft.block.BlockState;
import net.minecraft.block.Blocks;
import net.minecraft.client.gui.screen.ChatScreen;
import net.minecraft.client.gui.screen.Screen;
import net.minecraft.client.network.SequencedPacketCreator;
import net.minecraft.client.util.InputUtil;
import net.minecraft.entity.Entity;
import net.minecraft.entity.EntityPose;
import net.minecraft.entity.LivingEntity;
import net.minecraft.entity.effect.StatusEffect;
import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.entity.projectile.FireworkRocketEntity;
import net.minecraft.item.Items;
import net.minecraft.network.packet.Packet;
import net.minecraft.network.packet.c2s.play.ClientCommandC2SPacket;
import net.minecraft.network.packet.c2s.play.PlayerMoveC2SPacket;
import net.minecraft.registry.entry.RegistryEntry;
import net.minecraft.scoreboard.ReadableScoreboardScore;
import net.minecraft.scoreboard.ScoreboardDisplaySlot;
import net.minecraft.scoreboard.ScoreboardObjective;
import net.minecraft.scoreboard.number.StyledNumberFormat;
import net.minecraft.text.MutableText;
import net.minecraft.util.ActionResult;
import net.minecraft.util.Hand;
import net.minecraft.util.hit.BlockHitResult;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.Box;
import net.minecraft.util.math.Direction;
import net.minecraft.util.math.MathHelper;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import org.lwjgl.glfw.GLFW;
import org.zenith.Rotation;
import org.zenith.IIIlIl1l1IlIl;
import org.zenith.KeybindSetting;
import org.zenith.l1l11l1I1l1II1llII1I11;
import org.zenith.l1lII1IIl1lllll1II11l11IIl;
import project.weye.metadata.Allow2Generation;

@Allow2Generation(level=Allow2Generation.GenerationLevel.RAW)
public final class IllIlII1l1IIII11lllll1III1
implements IIIlIl1l1IlIl {
    private static final int __avt = 23070;

    public static boolean II1Il11l111II11IIl(InputUtil.Key key) {
        return IllIlII1l1IIII11lllll1III1.II1Il11l111II11IIl(key.getCategory(), key.getCode());
    }

    public static boolean II1Il11l111II11IIl(Box box, List<Block> list) {
        return IllIlII1l1IIII11lllll1III1.II1Il11l111II11IIl(box, (BlockPos blockPos) -> list.contains(IllIlII1l1IIII11lllll1III1.GC.world.getBlockState((BlockPos)blockPos).getBlock()));
    }

    private static int __aetherealVaultGate() {
        return 23070;
    }

    public static boolean IllI1l1l1(KeybindSetting ill1IIlI11II1l) {
        int n = ill1IIlI11II1l.getKeyCode();
        return IllIlII1l1IIII11lllll1III1.GC.currentScreen == null && ill1IIlI11II1l.isVisible() && IllIlII1l1IIII11lllll1III1.II1Il11l111II11IIl(IllIlII1l1IIII11lllll1III1.BcCameraRotationConfig(n), n);
    }

    private static /* synthetic */ String PotionItemFilter() {
        return null;
    }

    public static void lll1I1llIl1l1lIIl1lI1() {
        if (__avt == 23070) {
            IllIlII1l1IIII11lllll1III1.GC.player.networkHandler.sendPacket(new ClientCommandC2SPacket(IllIlII1l1IIII11lllll1III1.GC.player, ClientCommandC2SPacket.Mode.START_FALL_FLYING));
            IllIlII1l1IIII11lllll1III1.GC.player.startGliding();
            return;
        }
        throw new IllegalStateException();
    }

    public static float IlllIlllllllIIlI1lI11I11lIll(LivingEntity livingEntity) {
        float f = livingEntity.getHealth() + livingEntity.getAbsorptionAmount();
        if (livingEntity instanceof PlayerEntity) {
            PlayerEntity playerEntity = (PlayerEntity)livingEntity;
            switch (org.zenith.II1Il11l111II11IIl.l1I1IlllIlI().lI1IlIl1I11II111l11l().IllIl11lIIll1111111II1l11l1I()) {
                case "FunTime": 
                case "ReallyWorld": {
                    MutableText mutableText;
                    String string;
                    ReadableScoreboardScore readableScoreboardScore;
                    ScoreboardObjective scoreboardObjective = playerEntity.getEntityWorld().getScoreboard().getObjectiveForSlot(ScoreboardDisplaySlot.BELOW_NAME);
                    if (scoreboardObjective == null || (readableScoreboardScore = playerEntity.getEntityWorld().getScoreboard().getScore(playerEntity, scoreboardObjective)) == null || (string = l1lII1IIl1lllll1II11l11IIl.Ill1IIlll1IIl1III1l1I11I1((mutableText = ReadableScoreboardScore.getFormattedScore(readableScoreboardScore, scoreboardObjective.getNumberFormatOr(StyledNumberFormat.EMPTY))).getString())) == null || !IllIlII1l1IIII11lllll1III1.IIlIIllIIlIIlIIIl(string.trim())) break;
                    try {
                        f = Float.parseFloat(string);
                        break;
                    }
                    catch (NumberFormatException numberFormatException) {
                        // empty catch block
                    }
                }
            }
        }
        return f;
    }

    public static String I1lIl1lIIl1l111lllIlIIlIIlI1(LivingEntity livingEntity) {
        return IllIlII1l1IIII11lllll1III1.Il11lIll1lIl1l1IIll(IllIlII1l1IIII11lllll1III1.IlllIlllllllIIlI1lI11I11lIll(livingEntity));
    }

    public static List<BlockPos> Ill111IlI11l(BlockPos blockPos, BlockPos blockPos2) {
        ArrayList<BlockPos> arrayList = new ArrayList<BlockPos>();
        for (int i = blockPos.getX(); i <= blockPos2.getX(); ++i) {
            for (int j = blockPos.getZ(); j <= blockPos2.getZ(); ++j) {
                for (int k = blockPos.getY(); k <= blockPos2.getY(); ++k) {
                    arrayList.add(new BlockPos(i, k, j));
                }
            }
        }
        return arrayList;
    }

    public static String Il11lIll1lIl1l1IIll(float f) {
        return String.format("%.1f", Float.valueOf(f)).replace(",", ".").replace(".0", "");
    }

    public static boolean II1Il11l111II11IIl(Box box, Predicate<BlockPos> predicate) {
        return BlockPos.stream(box).anyMatch(predicate);
    }

    public static float JsonFileUtils(LivingEntity livingEntity) {
        if (livingEntity instanceof PlayerEntity) {
            PlayerEntity playerEntity = (PlayerEntity)livingEntity;
            return l1l11l1I1l1II1llII1I11.lIIll1llIll11I11Il(playerEntity).stream().filter(itemStack -> !itemStack.isEmpty()).count();
        }
        return livingEntity.getArmor();
    }

    public static Stream<Entity> lII11l1lIlIl1ll1I1II1IlllIIlll() {
        return StreamSupport.stream(IllIlII1l1IIII11lllll1III1.GC.world.getEntities().spliterator(), false);
    }

    public static void useItem(Hand hand) {
        ActionResult.Success success;
        ActionResult actionResult = IllIlII1l1IIII11lllll1III1.GC.interactionManager.interactItem(IllIlII1l1IIII11lllll1III1.GC.player, hand);
        if (actionResult instanceof ActionResult.Success && (success = (ActionResult.Success)actionResult).swingSource() == ActionResult.SwingSource.CLIENT) {
            IllIlII1l1IIII11lllll1III1.GC.player.swingHand(hand);
        }
    }

    @Nullable
    public static II1Il11l111II11IIl RenderScreenEvent(@NotNull BlockPos blockPos) {
        if (IllIlII1l1IIII11lllll1III1.GC.world.getBlockState(blockPos.add(0, -1, 0)).isSolid()) {
            return new II1Il11l111II11IIl(blockPos.add(0, -1, 0), Direction.UP);
        }
        if (IllIlII1l1IIII11lllll1III1.GC.world.getBlockState(blockPos.add(-1, 0, 0)).isSolid()) {
            return new II1Il11l111II11IIl(blockPos.add(-1, 0, 0), Direction.EAST);
        }
        if (IllIlII1l1IIII11lllll1III1.GC.world.getBlockState(blockPos.add(1, 0, 0)).isSolid()) {
            return new II1Il11l111II11IIl(blockPos.add(1, 0, 0), Direction.WEST);
        }
        if (IllIlII1l1IIII11lllll1III1.GC.world.getBlockState(blockPos.add(0, 0, 1)).isSolid()) {
            return new II1Il11l111II11IIl(blockPos.add(0, 0, 1), Direction.NORTH);
        }
        if (IllIlII1l1IIII11lllll1III1.GC.world.getBlockState(blockPos.add(0, 0, -1)).isSolid()) {
            return new II1Il11l111II11IIl(blockPos.add(0, 0, -1), Direction.SOUTH);
        }
        return null;
    }

    public static List<BlockPos> II1Il11l111II11IIl(BlockPos blockPos, float f) {
        return IllIlII1l1IIII11lllll1III1.II1Il11l111II11IIl(blockPos, f, f, true);
    }

    public static List<BlockPos> l1I1IlllIlI(BlockPos blockPos, float f, float f2) {
        return IllIlII1l1IIII11lllll1III1.II1Il11l111II11IIl(blockPos, f, f2, true);
    }

    public static boolean II1Il11l111II11IIl(Box box, Block block) {
        return IllIlII1l1IIII11lllll1III1.II1Il11l111II11IIl(box, (BlockPos blockPos) -> IllIlII1l1IIII11lllll1III1.GC.world.getBlockState((BlockPos)blockPos).getBlock().equals(block));
    }

    public static boolean ll1l1111ll1llII11llI11llIIII1(BlockPos blockPos) {
        return IllIlII1l1IIII11lllll1III1.PotionItemFilter(IllIlII1l1IIII11lllll1III1.GC.world.getBlockState(blockPos));
    }

    public static void II1Il11l111II11IIl(double range, Rotation iII1I1III11II11llllIlII) {
        IllIlII1l1IIII11lllll1III1.l11IllI1I11(new PlayerMoveC2SPacket.Full(IllIlII1l1IIII11lllll1III1.GC.player.getX(), IllIlII1l1IIII11lllll1III1.GC.player.getY() + range, IllIlII1l1IIII11lllll1III1.GC.player.getZ(), iII1I1III11II11llllIlII.I1lIlI1lI11I1lIIII(), iII1I1III11II11llllIlII.lIl11l1I1lllI1I1l(), IllIlII1l1IIII11lllll1III1.GC.player.isOnGround(), IllIlII1l1IIII11lllll1III1.GC.player.horizontalCollision));
    }

    @Generated
    private IllIlII1l1IIII11lllll1III1() {
        throw new UnsupportedOperationException("This is a utility class and cannot be instantiated");
    }

    public static int IlIll11ll1I1Ill() {
        int n;
        for (n = 0; IllIlII1l1IIII11lllll1III1.GC.player.getAttackCooldownProgress(n) < 0.9f && n < 20; ++n) {
        }
        return n;
    }

    public static List<BlockPos> II1Il11l111II11IIl(BlockPos blockPos, float f, float f2, boolean bl) {
        ArrayList<BlockPos> arrayList = new ArrayList<BlockPos>();
        int n = blockPos.getX();
        int n2 = blockPos.getY();
        int n3 = blockPos.getZ();
        int n4 = bl ? n2 - (int)f2 : n2;
        int n5 = n - (int)f;
        while ((float)n5 <= (float)n + f) {
            int n6 = n3 - (int)f;
            while ((float)n6 <= (float)n3 + f) {
                int n7 = n4;
                while ((float)n7 <= (float)n2 + f2) {
                    arrayList.add(new BlockPos(n5, n7, n6));
                    ++n7;
                }
                ++n6;
            }
            ++n5;
        }
        return arrayList;
    }

    public static boolean II1Il11l111II11IIl(InputUtil.Type type2, int n) {
        if (n != -1) {
            switch (type2) {
                case KEYSYM: {
                    return GLFW.glfwGetKey((long)GC.getWindow().getHandle(), (int)n) == 1;
                }
                case MOUSE: {
                    return GLFW.glfwGetMouseButton((long)GC.getWindow().getHandle(), (int)n) == 1;
                }
            }
        }
        return false;
    }

    public static boolean l1I1IlllIlI(EntityPose entityPose) {
        return IllIlII1l1IIII11lllll1III1.GC.player.getEntityWorld().isSpaceEmpty(IllIlII1l1IIII11lllll1III1.GC.player, IllIlII1l1IIII11lllll1III1.GC.player.getDimensions(entityPose).getBoxAt(IllIlII1l1IIII11lllll1III1.GC.player.getEntityPos()).contract(1.0E-7));
    }

    public static boolean PotionItemFilter(BlockState blockState) {
        return blockState.isAir() || blockState.getBlock().equals(Blocks.CAVE_AIR) || blockState.getBlock().equals(Blocks.VOID_AIR);
    }

    public static void II1Il11l111II11IIl(BlockHitResult blockHitResult, Hand hand) {
        ActionResult actionResult = IllIlII1l1IIII11lllll1III1.GC.interactionManager.interactBlock(IllIlII1l1IIII11lllll1III1.GC.player, hand, blockHitResult);
        if (actionResult instanceof ActionResult.Success) {
            ActionResult.Success success = (ActionResult.Success)actionResult;
            if (success.swingSource() == ActionResult.SwingSource.CLIENT) {
                IllIlII1l1IIII11lllll1III1.GC.player.swingHand(hand);
            }
            return;
        }
    }

    public static boolean CloudManager(LivingEntity livingEntity) {
        Rotation iII1I1III11II11llllIlII = Rotation.IlI11II1l1Ill1lllIl1(IllIlII1l1IIII11lllll1III1.GC.player.getBoundingBox().getCenter().subtract(livingEntity.getEyePos()));
        boolean bl = livingEntity.isUsingItem() && livingEntity.getActiveItem().getItem().equals(Items.SHIELD);
        boolean bl2 = Math.abs(MathHelper.wrapDegrees(livingEntity.getYaw() - iII1I1III11II11llllIlII.I1lIlI1lI11I1lIIII())) < 60.0f;
        return bl && bl2;
    }

    public static boolean I1l11IIlIIIll1l1lI1II(Block block) {
        return IllIlII1l1IIII11lllll1III1.II1Il11l111II11IIl(IllIlII1l1IIII11lllll1III1.GC.player.getBoundingBox().expand(-0.001), block);
    }

    public static void l11IllI1I11(Packet<?> packet) {
        GC.getNetworkHandler().getConnection().send(packet, null);
    }

    private static boolean IIlIIllIIlIIlIIIl(String string) {
        int n = 0;
        int n2 = string.length();
        if (n < n2 && (string.charAt(n) == '+' || string.charAt(n) == '-')) {
            ++n;
        }
        boolean bl = false;
        while (n < n2 && string.charAt(n) >= '0' && string.charAt(n) <= '9') {
            ++n;
            bl = true;
        }
        if (n < n2 && string.charAt(n) == '.') {
            ++n;
            while (n < n2 && string.charAt(n) >= '0' && string.charAt(n) <= '9') {
                ++n;
                bl = true;
            }
        }
        if (!bl) {
            return false;
        }
        if (n < n2 && (string.charAt(n) == 'e' || string.charAt(n) == 'E')) {
            if (++n < n2 && (string.charAt(n) == '+' || string.charAt(n) == '-')) {
                ++n;
            }
            boolean bl2 = false;
            while (n < n2 && string.charAt(n) >= '0' && string.charAt(n) <= '9') {
                ++n;
                bl2 = true;
            }
            if (!bl2) {
                return false;
            }
        }
        if (n < n2 && "fFdD".indexOf(string.charAt(n)) >= 0) {
            ++n;
        }
        return n == n2;
    }

    public static boolean IllI1l1l1(Screen screen) {
        return screen instanceof ChatScreen;
    }

    public static boolean lIIllII1ll() {
        return IllIlII1l1IIII11lllll1III1.GC.player == null || IllIlII1l1IIII11lllll1III1.GC.world == null;
    }

    public static boolean Animation(RegistryEntry<StatusEffect> registryEntry) {
        return IllIlII1l1IIII11lllll1III1.GC.player.getActiveStatusEffects().containsKey(registryEntry);
    }

    public static void II1Il11l111II11IIl(SequencedPacketCreator sequencedPacketCreator) {
        if (__avt == 23070) {
            IllIlII1l1IIII11lllll1III1.GC.interactionManager.sendSequencedPacket(IllIlII1l1IIII11lllll1III1.GC.world, sequencedPacketCreator);
            return;
        }
        throw new IllegalStateException();
    }

    public static InputUtil.Type BcCameraRotationConfig(int n) {
        return n < 8 ? InputUtil.Type.MOUSE : InputUtil.Type.KEYSYM;
    }

    public static FireworkRocketEntity I111llIlIlllII1l11llIlIl() {
        for (Entity entity : IllIlII1l1IIII11lllll1III1.GC.world.getEntities()) {
            if (!(entity instanceof FireworkRocketEntity)) continue;
            FireworkRocketEntity fireworkRocketEntity = (FireworkRocketEntity)entity;
            if (fireworkRocketEntity.shooter != IllIlII1l1IIII11lllll1III1.GC.player) continue;
            return fireworkRocketEntity;
        }
        return null;
    }

    public static final class II1Il11l111II11IIl
    {
        private final BlockPos yi;
        private final Direction yj;
        private static final int __avt = 23070;

        public BlockPos llIllI1IIIIlll1lIlI1l11I() {
            return this.yi;
        }

        private static int __aetherealVaultGate() {
            return 23070;
        }

        public II1Il11l111II11IIl(BlockPos blockPos, Direction direction) {
            this.yi = blockPos;
            this.yj = direction;
        }

        public Direction l1I11l11Il11III1III1() {
            return this.yj;
        }
    }
}

