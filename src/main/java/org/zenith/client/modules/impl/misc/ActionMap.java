/*
 * Decompiled with CFR 0.152.
 */
package org.zenith.client.modules.impl.misc;

import com.darkmagician6.eventapi.EventTarget;
import java.io.File;
import java.io.FileWriter;
import java.io.PrintWriter;
import java.io.Writer;
import net.minecraft.client.MinecraftClient;
import net.minecraft.network.packet.Packet;
import net.minecraft.network.packet.c2s.common.CommonPongC2SPacket;
import net.minecraft.network.packet.c2s.common.KeepAliveC2SPacket;
import net.minecraft.network.packet.c2s.play.ChatMessageC2SPacket;
import net.minecraft.network.packet.c2s.play.ClickSlotC2SPacket;
import net.minecraft.network.packet.c2s.play.ClientCommandC2SPacket;
import net.minecraft.network.packet.c2s.play.ClientTickEndC2SPacket;
import net.minecraft.network.packet.c2s.play.CloseHandledScreenC2SPacket;
import net.minecraft.network.packet.c2s.play.CommandExecutionC2SPacket;
import net.minecraft.network.packet.c2s.play.HandSwingC2SPacket;
import net.minecraft.network.packet.c2s.play.PlayerActionC2SPacket;
import net.minecraft.network.packet.c2s.play.PlayerInteractBlockC2SPacket;
import net.minecraft.network.packet.c2s.play.PlayerInteractEntityC2SPacket;
import net.minecraft.network.packet.c2s.play.PlayerInteractItemC2SPacket;
import net.minecraft.network.packet.c2s.play.PlayerMoveC2SPacket;
import net.minecraft.network.packet.c2s.play.UpdateSelectedSlotC2SPacket;
import org.zenith.I11IlIlI1II111IIIlIIlI1l;
import org.zenith.ModuleInfo;
import org.zenith.ModuleCategory;
import org.zenith.Module;
import org.zenith.BooleanSetting;
import org.zenith.PacketEvent;

@ModuleInfo(name="ActionMap", category=ModuleCategory.MISC, description="module.actionmap.description")
public class ActionMap
extends Module {
    public static final ActionMap Illl11I1lllIl;
    private final BooleanSetting hideNoise = new BooleanSetting("module.actionMap.hideNoise", true);
    private final BooleanSetting gapMark = new BooleanSetting("module.actionMap.gapMark", true);
    private PrintWriter llll1Il1lII1;
    private long lIl1IllII1l11I11I1l1;
    private long lIlI1lII1III1I1I;
    private String l1IIllll1I1lIlllI1I = "";
    private int I111I1IlIlIII111lI11II1l;
    private float I1II1lIl1I1Il1;
    private float l111l1IllIlI1l1;
    private long IlI1IIlI1l;
    private boolean II111I1lll;
    private static final int __avt = 23070;

    @Override
    public void onDisable() {
        if (__avt == 23070) {
            super.onDisable();
            this.IIl11l1III1l1IIl1lIIlI1III1();
            I11IlIlI1II111IIIlIIlI1l.lI1Il1ll1l1l11III("ActionMap: \u043e\u0441\u0442\u0430\u043d\u043e\u0432\u043b\u0435\u043d");
            this.lllI1l1lIlIIIl1IIl11lIlIIl111();
            return;
        }
        throw new IllegalStateException();
    }

    @EventTarget
    public void onPacket(PacketEvent lll111l12) {
        if (lll111l12.Ill1ll1I11l1lllIIl()) {
            return;
        }
        Packet<?> packet = lll111l12.lII11l1II11lllI111I1l1I1l1();
        if (packet == null) {
            return;
        }
        long tracers = System.currentTimeMillis();
        long l2 = tracers - this.lIl1IllII1l11I11I1l1;
        if (packet instanceof ClientTickEndC2SPacket && ActionMap.GC.player != null) {
            this.I1II1lIl1I1Il1 = ActionMap.GC.player.getYaw();
            this.l111l1IllIlI1l1 = ActionMap.GC.player.getPitch();
            this.II111I1lll = true;
        }
        if (this.hideNoise.isEnabled() && (packet instanceof ClientTickEndC2SPacket || packet instanceof CommonPongC2SPacket || packet instanceof KeepAliveC2SPacket)) {
            return;
        }
        if (packet instanceof PlayerMoveC2SPacket) {
            PlayerMoveC2SPacket playerMoveC2SPacket = (PlayerMoveC2SPacket)packet;
            String string = this.II1Il11l111II11IIl(playerMoveC2SPacket);
            if (string.equals(this.l1IIllll1I1lIlllI1I)) {
                ++this.I111I1IlIlIII111lI11II1l;
            } else {
                this.IIl11l1III1l1IIl1lIIlI1III1();
                this.l1IIllll1I1lIlllI1I = string;
                this.I111I1IlIlIII111lI11II1l = 1;
            }
            return;
        }
        this.IIl11l1III1l1IIl1lIIlI1III1();
        if (this.gapMark.isEnabled() && tracers - this.lIlI1lII1III1I1I > 900L) {
            this.lIIl11l111lIIl1ll(l2, "\u00b7 \u00b7 \u00b7 \u043f\u0430\u0443\u0437\u0430 " + (tracers - this.lIlI1lII1III1I1I) + "\u043c\u0441 \u00b7 \u00b7 \u00b7");
        }
        this.lIlI1lII1III1I1I = tracers;
        this.lIIl11l111lIIl1ll(l2, this.I1I1lI111lII1(packet));
    }

    private String I1I1lI111lII1(Packet<?> packet) {
        if (packet instanceof PlayerInteractEntityC2SPacket) {
            return this.IlllI1lll11lIl();
        }
        if (packet instanceof HandSwingC2SPacket) {
            return "HandSwing  (\u0432\u0437\u043c\u0430\u0445 \u0440\u0443\u043a\u043e\u0439)";
        }
        if (packet instanceof PlayerInteractBlockC2SPacket) {
            PlayerInteractBlockC2SPacket playerInteractBlockC2SPacket = (PlayerInteractBlockC2SPacket)packet;
            return "PlayerInteractBlock  hand=" + String.valueOf((Object)playerInteractBlockC2SPacket.getHand()) + " seq=" + playerInteractBlockC2SPacket.getSequence() + "  (\u041f\u041a\u041c \u043f\u043e \u0431\u043b\u043e\u043a\u0443 / \u043f\u043e\u0441\u0442\u0430\u043d\u043e\u0432\u043a\u0430)";
        }
        if (packet instanceof PlayerInteractItemC2SPacket) {
            PlayerInteractItemC2SPacket playerInteractItemC2SPacket = (PlayerInteractItemC2SPacket)packet;
            return "PlayerInteractItem  hand=" + String.valueOf((Object)playerInteractItemC2SPacket.getHand()) + " seq=" + playerInteractItemC2SPacket.getSequence() + "  (\u041f\u041a\u041c \u043f\u0440\u0435\u0434\u043c\u0435\u0442\u043e\u043c / \u0435\u0434\u0430, \u0437\u0435\u043b\u044c\u0435)";
        }
        if (packet instanceof ClickSlotC2SPacket) {
            ClickSlotC2SPacket clickSlotC2SPacket = (ClickSlotC2SPacket)packet;
            return "ClickSlot  syncId=" + clickSlotC2SPacket.syncId() + " slot=" + clickSlotC2SPacket.slot() + " btn=" + clickSlotC2SPacket.button() + " type=" + String.valueOf((Object)clickSlotC2SPacket.actionType()) + "  (\u043a\u043b\u0438\u043a \u0432 \u043e\u043a\u043d\u0435)";
        }
        if (packet instanceof CloseHandledScreenC2SPacket) {
            CloseHandledScreenC2SPacket closeHandledScreenC2SPacket = (CloseHandledScreenC2SPacket)packet;
            return "CloseHandledScreen  syncId=" + closeHandledScreenC2SPacket.getSyncId() + "  (\u0437\u0430\u043a\u0440\u044b\u0442\u0438\u0435 \u043e\u043a\u043d\u0430)";
        }
        if (packet instanceof UpdateSelectedSlotC2SPacket) {
            UpdateSelectedSlotC2SPacket updateSelectedSlotC2SPacket = (UpdateSelectedSlotC2SPacket)packet;
            return "UpdateSelectedSlot  slot=" + updateSelectedSlotC2SPacket.getSelectedSlot() + "  (\u0441\u043c\u0435\u043d\u0430 \u0441\u043b\u043e\u0442\u0430 \u0445\u043e\u0442\u0431\u0430\u0440\u0430)";
        }
        if (packet instanceof ClientCommandC2SPacket) {
            ClientCommandC2SPacket clientCommandC2SPacket = (ClientCommandC2SPacket)packet;
            return "ClientCommand  " + String.valueOf((Object)clientCommandC2SPacket.getMode()) + "  (\u0441\u043f\u0440\u0438\u043d\u0442/\u0448\u0438\u0444\u0442/\u0440\u0435\u0441\u043f\u0430\u0432\u043d)";
        }
        if (packet instanceof CommandExecutionC2SPacket) {
            CommandExecutionC2SPacket commandExecutionC2SPacket = (CommandExecutionC2SPacket)packet;
            return "CommandExecution  /" + commandExecutionC2SPacket.command() + "  (\u0432\u0432\u043e\u0434 \u043a\u043e\u043c\u0430\u043d\u0434\u044b)";
        }
        if (packet instanceof ChatMessageC2SPacket) {
            ChatMessageC2SPacket chatMessageC2SPacket = (ChatMessageC2SPacket)packet;
            return "ChatMessage  \"" + chatMessageC2SPacket.chatMessage() + "\"  (\u0441\u043e\u043e\u0431\u0449\u0435\u043d\u0438\u0435 \u0432 \u0447\u0430\u0442)";
        }
        if (packet instanceof PlayerActionC2SPacket) {
            PlayerActionC2SPacket playerActionC2SPacket = (PlayerActionC2SPacket)packet;
            String string = switch (playerActionC2SPacket.getAction()) {
                case PlayerActionC2SPacket.Action.START_DESTROY_BLOCK -> "\u043d\u0430\u0447\u0430\u043b\u043e \u043b\u043e\u043c\u043a\u0438 \u0431\u043b\u043e\u043a\u0430";
                case PlayerActionC2SPacket.Action.STOP_DESTROY_BLOCK -> "\u043a\u043e\u043d\u0435\u0446 \u043b\u043e\u043c\u043a\u0438 \u0431\u043b\u043e\u043a\u0430";
                case PlayerActionC2SPacket.Action.ABORT_DESTROY_BLOCK -> "\u043e\u0442\u043c\u0435\u043d\u0430 \u043b\u043e\u043c\u043a\u0438";
                case PlayerActionC2SPacket.Action.DROP_ITEM -> "\u0432\u044b\u0431\u0440\u043e\u0441 1 \u043f\u0440\u0435\u0434\u043c\u0435\u0442\u0430 (Q)";
                case PlayerActionC2SPacket.Action.DROP_ALL_ITEMS -> "\u0432\u044b\u0431\u0440\u043e\u0441 \u0441\u0442\u0430\u043a\u0430 (Ctrl+Q)";
                case PlayerActionC2SPacket.Action.RELEASE_USE_ITEM -> "\u043e\u0442\u043f\u0443\u0441\u043a \u0438\u0441\u043f\u043e\u043b\u044c\u0437\u043e\u0432\u0430\u043d\u0438\u044f (\u043b\u0443\u043a, \u0435\u0434\u0430)";
                case PlayerActionC2SPacket.Action.SWAP_ITEM_WITH_OFFHAND -> "\u043f\u0435\u0440\u0435\u043a\u043b\u0430\u0434\u043a\u0430 \u0432 \u043e\u0444\u0444\u0445\u0435\u043d\u0434 (F)";
                default -> playerActionC2SPacket.getAction().name();
            };
            return "PlayerAction  " + String.valueOf((Object)playerActionC2SPacket.getAction()) + "  (" + string + ")";
        }
        return packet.getClass().getSimpleName();
    }

    private void PlayerInputEvent() {
        try {
            File file = new File(MinecraftClient.getInstance().runDirectory, "zenith-itemdump");
            if (!file.exists() && !file.mkdirs()) {
                return;
            }
            File file2 = new File(file, "actionmap-" + System.currentTimeMillis() + ".log");
            this.llll1Il1lII1 = new PrintWriter((Writer)new FileWriter(file2, true), true);
            I11IlIlI1II111IIIlIIlI1l.lI1Il1ll1l1l11III("ActionMap: " + file2.getName());
        }
        catch (Exception exception) {
            this.llll1Il1lII1 = null;
        }
    }

    @Override
    public void onEnable() {
        if (__avt == 23070) {
            super.onEnable();
            this.lIlI1lII1III1I1I = this.lIl1IllII1l11I11I1l1 = System.currentTimeMillis();
            this.l1IIllll1I1lIlllI1I = "";
            this.I111I1IlIlIII111lI11II1l = 0;
            this.PlayerInputEvent();
            this.lIIl11l111lIIl1ll(0L, "=== ActionMap start \u2014 \u0432\u044b\u043f\u043e\u043b\u043d\u044f\u0439 \u041e\u0414\u041d\u041e \u0434\u0435\u0439\u0441\u0442\u0432\u0438\u0435, \u043f\u0430\u0443\u0437\u0430 2\u0441, \u0441\u043b\u0435\u0434\u0443\u044e\u0449\u0435\u0435 ===");
            return;
        }
        throw new IllegalStateException();
    }

    private static int __aetherealVaultGate() {
        return 23070;
    }

    private void lllI1l1lIlIIIl1IIl11lIlIIl111() {
        if (this.llll1Il1lII1 == null) {
            return;
        }
        try {
            this.llll1Il1lII1.close();
        }
        catch (Exception exception) {
            // empty catch block
        }
        this.llll1Il1lII1 = null;
    }

    private void IIl11l1III1l1IIl1lIIlI1III1() {
        if (this.I111I1IlIlIII111lI11II1l > 0) {
            this.lIIl11l111lIIl1ll(System.currentTimeMillis() - this.lIl1IllII1l11I11I1l1, "MOVE:" + this.l1IIllll1I1lIlllI1I + " \u00d7" + this.I111I1IlIlIII111lI11II1l);
            this.I111I1IlIlIII111lI11II1l = 0;
            this.l1IIllll1I1lIlllI1I = "";
        }
    }

    private float wrap(float f) {
        while (f > 180.0f) {
            f -= 360.0f;
        }
        while (f < -180.0f) {
            f += 360.0f;
        }
        return f;
    }

    private ActionMap() {
    }

    private String II1Il11l111II11IIl(PlayerMoveC2SPacket playerMoveC2SPacket) {
        boolean bl = playerMoveC2SPacket.changesPosition();
        boolean bl2 = playerMoveC2SPacket.changesLook();
        if (bl && bl2) {
            return "Full";
        }
        if (bl) {
            return "PositionAndOnGround";
        }
        if (bl2) {
            return "LookAndOnGround";
        }
        return "OnGroundOnly";
    }

    static {
        __avt = ActionMap.__aetherealVaultGate();
        Illl11I1lllIl = new ActionMap();
    }

    private void lIIl11l111lIIl1ll(long tracers, String string) {
        if (this.llll1Il1lII1 != null) {
            this.llll1Il1lII1.printf("%6d  %s%n", tracers, string);
        }
    }

    private String IlllI1lll11lIl() {
        long tracers = System.currentTimeMillis();
        long l2 = this.IlI1IIlI1l == 0L ? -1L : tracers - this.IlI1IIlI1l;
        this.IlI1IIlI1l = tracers;
        StringBuilder stringBuilder = new StringBuilder("ATTACK  ");
        if (ActionMap.GC.player != null) {
            float f = ActionMap.GC.player.getYaw();
            float f2 = ActionMap.GC.player.getPitch();
            float f3 = this.II111I1lll ? this.wrap(f - this.I1II1lIl1I1Il1) : 0.0f;
            float f4 = f2 - this.l111l1IllIlI1l1;
            stringBuilder.append(String.format("yaw=%.1f pitch=%.1f  \u0394yaw=%.1f \u0394pitch=%.1f  ", Float.valueOf(f), Float.valueOf(f2), Float.valueOf(f3), Float.valueOf(f4)));
        }
        stringBuilder.append("interval=").append(l2).append("ms  ");
        boolean bl = ActionMap.GC.targetedEntity != null;
        stringBuilder.append(bl ? "\u0446\u0435\u043b\u044c=\u041f\u041e\u0414 \u041f\u0420\u0418\u0426\u0415\u041b\u041e\u041c" : "\u0446\u0435\u043b\u044c=\u041d\u0415 \u043f\u043e\u0434 \u043f\u0440\u0438\u0446\u0435\u043b\u043e\u043c");
        return stringBuilder.toString();
    }
}

