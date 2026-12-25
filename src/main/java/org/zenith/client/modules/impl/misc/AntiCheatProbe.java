/*
 * Decompiled with CFR 0.152.
 */
package org.zenith.client.modules.impl.misc;

import com.darkmagician6.eventapi.EventTarget;
import java.io.File;
import java.io.FileWriter;
import java.io.PrintWriter;
import java.io.Writer;
import java.util.ArrayList;
import java.util.Collections;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import net.minecraft.client.MinecraftClient;
import net.minecraft.network.packet.Packet;
import net.minecraft.network.packet.c2s.play.ClickSlotC2SPacket;
import net.minecraft.network.packet.c2s.play.CloseHandledScreenC2SPacket;
import net.minecraft.network.packet.c2s.play.HandSwingC2SPacket;
import net.minecraft.network.packet.c2s.play.PlayerActionC2SPacket;
import net.minecraft.network.packet.c2s.play.PlayerInteractBlockC2SPacket;
import net.minecraft.network.packet.c2s.play.PlayerInteractEntityC2SPacket;
import net.minecraft.network.packet.c2s.play.PlayerInteractItemC2SPacket;
import net.minecraft.network.packet.c2s.play.UpdateSelectedSlotC2SPacket;
import net.minecraft.network.packet.s2c.common.CommonPingS2CPacket;
import net.minecraft.network.packet.s2c.common.KeepAliveS2CPacket;
import net.minecraft.network.packet.s2c.play.EntityStatusS2CPacket;
import net.minecraft.network.packet.s2c.play.GameMessageS2CPacket;
import net.minecraft.network.packet.s2c.play.PlayerPositionLookS2CPacket;
import net.minecraft.network.packet.s2c.play.WorldTimeUpdateS2CPacket;
import org.zenith.I11IlIlI1II111IIIlIIlI1l;
import org.zenith.ModuleInfo;
import org.zenith.ModuleCategory;
import org.zenith.Module;
import org.zenith.PacketEvent;

@ModuleInfo(name="AntiCheatProbe", category=ModuleCategory.MISC, description="module.anticheatprobe.description")
public class AntiCheatProbe
extends Module {
    public static final AntiCheatProbe lIlI11lIIIl;
    private static final long I1111l1l1l1lII11l1 = 80L;
    private PrintWriter llll1Il1lII1;
    private long lIl1IllII1l11I11I1l1;
    private long II11l111l1IllII;
    private int II11IIl11llIl;
    private long lll11III1III1lII1lIIlI1lIIl;
    private int lI1l111l1lIIl1lIlIIIIllII11I;
    private int ll1I1IIII11I1111l;
    private int I1I1IIlllII11I1I1IIlIll1I;
    private long I1I111lIlIII1;
    private long llllIIIl11IIlllll111llI11I11Il;
    private final List<Double> l1I1IIl1IlIl1IIlIll = new ArrayList<Double>();
    private final List<Long> lllllIllI1111I1 = new ArrayList<Long>();
    private final List<II1Il11l111II11IIl> lI1I111lIIII1lIlllI1IllI1l11 = new ArrayList<II1Il11l111II11IIl>();
    private static final int __avt = 23070;

    private String lllI1l1lIlIIIl1IIl11lIlIIl111() {
        return null;
    }

    private void lllI1l1lIlIIIl1IIl11lIlIIl111_R1() {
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

    private void PlayerInputEvent() {
        try {
            File file = new File(MinecraftClient.getInstance().runDirectory, "zenith-itemdump");
            if (!file.exists() && !file.mkdirs()) {
                return;
            }
            File file2 = new File(file, "anticheat-" + System.currentTimeMillis() + ".log");
            this.llll1Il1lII1 = new PrintWriter((Writer)new FileWriter(file2, true), true);
            I11IlIlI1II111IIIlIIlI1l.lI1Il1ll1l1l11III("AntiCheatProbe: " + file2.getName());
        }
        catch (Exception exception) {
            this.llll1Il1lII1 = null;
        }
    }

    private void l1I1III11l11III1lII1ll1II1l() {
        double range;
        long tracers = Math.max(1L, (System.currentTimeMillis() - this.lIl1IllII1l11I11I1l1) / 1000L);
        this.ModuleCategory("=== summary (" + tracers + "s) ===");
        this.ModuleCategory("pings: " + this.II11IIl11llIl + " (" + this.ConfigManager((double)this.II11IIl11llIl / (double)tracers) + "/s)");
        this.ModuleCategory("keepAlives: " + this.I1I1IIlllII11I1I1IIlIll1I);
        this.ModuleCategory("corrections(rubber-band): " + this.ll1I1IIII11I1111l);
        this.ModuleCategory("ping-id resets: " + this.lI1l111l1lIIl1lIlIIIIllII11I);
        if (!this.l1I1IIl1IlIl1IIlIll.isEmpty()) {
            double d2 = 0.0;
            double d3 = 99.0;
            range = 0.0;
            for (double d4 : this.l1I1IIl1IlIl1IIlIll) {
                d2 += d4;
                d3 = Math.min(d3, d4);
                range = Math.max(range, d4);
            }
            this.ModuleCategory("server TPS: avg " + this.ConfigManager(d2 / (double)this.l1I1IIl1IlIl1IIlIll.size()) + " min " + this.ConfigManager(d3) + " max " + this.ConfigManager(range) + " (samples " + this.l1I1IIl1IlIl1IIlIll.size() + ")");
        }
        LinkedHashMap<String, int[]> linkedHashMap = new LinkedHashMap<String, int[]>();
        for (II1Il11l111II11IIl iI1Il11l111II11IIl : this.lI1I111lIIII1lIlllI1IllI1l11) {
            int[] nArray = linkedHashMap.computeIfAbsent(iI1Il11l111II11IIl.lll11lIl1I1I, string -> new int[2]);
            nArray[0] = nArray[0] + 1;
            nArray[1] = nArray[1] + this.l1Il1I1I1I1I1l1l1llI111I(iI1Il11l111II11IIl.lII1l1llI1IIl1111l1I11lI1);
        }
        this.ModuleCategory("--- \u0431\u0440\u0430\u043a\u0435\u0442\u0438\u0440\u043e\u0432\u0430\u043d\u0438\u0435: \u043f\u0438\u043d\u0433\u043e\u0432 \u0432 80\u043c\u0441 \u043f\u043e\u0441\u043b\u0435 \u0434\u0435\u0439\u0441\u0442\u0432\u0438\u044f ---");
        for (Map.Entry entry : linkedHashMap.entrySet()) {
            int n = ((int[])entry.getValue())[0];
            range = n == 0 ? 0.0 : (double)((int[])entry.getValue())[1] / (double)n;
            this.ModuleCategory(String.format(Locale.ROOT, "  %-18s n=%-4d pings=%.2f", entry.getKey(), n, range));
        }
        this.ModuleCategory("(\u0444\u043e\u043d ~1.3-1.6 \u043f\u0438\u043d\u0433\u0430/80\u043c\u0441; \u0437\u0430\u043c\u0435\u0442\u043d\u043e \u0432\u044b\u0448\u0435 = \u0434\u0435\u0439\u0441\u0442\u0432\u0438\u0435 \u0442\u0438\u043a-\u043f\u0438\u043d\u0438\u0442\u0441\u044f)");
        I11IlIlI1II111IIIlIIlI1l.lI1Il1ll1l1l11III("AntiCheatProbe: pings " + this.II11IIl11llIl + ", \u0434\u0435\u0439\u0441\u0442\u0432\u0438\u0439 " + this.lI1I111lIIII1lIlllI1IllI1l11.size() + ", TPS \u0437\u0430\u043c\u0435\u0440\u043e\u0432 " + this.l1I1IIl1IlIl1IIlIll.size());
    }

    private static int __aetherealVaultGate() {
        return 23070;
    }

    @Override
    public void onEnable() {
        if (__avt == 23070) {
            super.onEnable();
            this.lIl1IllII1l11I11I1l1 = System.currentTimeMillis();
            this.II11l111l1IllII = 0L;
            this.II11IIl11llIl = 0;
            this.lll11III1III1lII1lIIlI1lIIl = 0L;
            this.lI1l111l1lIIl1lIlIIIIllII11I = 0;
            this.ll1I1IIII11I1111l = 0;
            this.I1I1IIlllII11I1I1IIlIll1I = 0;
            this.I1I111lIlIII1 = 0L;
            this.llllIIIl11IIlllll111llI11I11Il = 0L;
            this.l1I1IIl1IlIl1IIlIll.clear();
            this.lI1I111lIIII1lIlllI1IllI1l11.clear();
            this.lllllIllI1111I1.clear();
            this.PlayerInputEvent();
            this.ModuleCategory("=== AntiCheatProbe start " + System.currentTimeMillis() + " ===");
            return;
        }
        throw new IllegalStateException();
    }

    private String ConfigManager(double range) {
        return String.format(Locale.ROOT, "%.2f", range);
    }

    private String I1Illl111l11Illl1Il111(int n) {
        return switch (n) {
            case 2, 33 -> "hurt";
            case 3 -> "death";
            case 35 -> "totem";
            case 30 -> "shield_block";
            case 29 -> "shield_disable";
            case 9 -> "eat_done";
            default -> "?";
        };
    }

    private int l1Il1I1I1I1I1l1l1llI111I(long tracers) {
        long l2;
        int n = Collections.binarySearch(this.lllllIllI1111I1, tracers);
        if (n < 0) {
            n = -n - 1;
        }
        int n2 = 0;
        for (int i = n; i < this.lllllIllI1111I1.size() && (l2 = this.lllllIllI1111I1.get(i).longValue()) <= tracers + 80L; ++i) {
            ++n2;
        }
        return n2;
    }

    @EventTarget
    public void onPacket(PacketEvent lll111l12) {
        Packet<?> packet = lll111l12.lII11l1II11lllI111I1l1I1l1();
        if (packet == null) {
            return;
        }
        long tracers = System.currentTimeMillis();
        long l2 = tracers - this.lIl1IllII1l11I11I1l1;
        if (lll111l12.Ill1ll1I11l1lllIIl()) {
            if (packet instanceof CommonPingS2CPacket || packet instanceof KeepAliveS2CPacket || packet instanceof PlayerPositionLookS2CPacket || packet instanceof EntityStatusS2CPacket || packet instanceof WorldTimeUpdateS2CPacket || packet instanceof GameMessageS2CPacket) {
                GC.execute(() -> this.II1Il11l111II11IIl(packet, tracers, l2));
            }
            return;
        }
        String string = this.lIll1Il1lll111l11l1I1llllI(packet);
        if (string != null) {
            this.lI1I111lIIII1lIlllI1IllI1l11.add(new II1Il11l111II11IIl(string, tracers));
        }
    }

    private AntiCheatProbe() {
    }

    private void ModuleCategory(String string) {
        if (this.llll1Il1lII1 != null) {
            this.llll1Il1lII1.println(string);
        }
    }

    private String lIll1Il1lll111l11l1I1llllI(Packet<?> packet) {
        if (packet instanceof PlayerInteractEntityC2SPacket) {
            return "ATTACK/USE_ENTITY";
        }
        if (packet instanceof HandSwingC2SPacket) {
            return "SWING";
        }
        if (packet instanceof PlayerInteractBlockC2SPacket) {
            return "PLACE/USE_BLOCK";
        }
        if (packet instanceof PlayerInteractItemC2SPacket) {
            return "USE_ITEM";
        }
        if (packet instanceof ClickSlotC2SPacket) {
            return "INV_CLICK";
        }
        if (packet instanceof CloseHandledScreenC2SPacket) {
            return "INV_CLOSE";
        }
        if (packet instanceof UpdateSelectedSlotC2SPacket) {
            return "HOTBAR";
        }
        if (packet instanceof PlayerActionC2SPacket) {
            PlayerActionC2SPacket playerActionC2SPacket = (PlayerActionC2SPacket)packet;
            return switch (playerActionC2SPacket.getAction()) {
                case PlayerActionC2SPacket.Action.START_DESTROY_BLOCK, PlayerActionC2SPacket.Action.STOP_DESTROY_BLOCK, PlayerActionC2SPacket.Action.ABORT_DESTROY_BLOCK -> "DIG";
                case PlayerActionC2SPacket.Action.DROP_ITEM, PlayerActionC2SPacket.Action.DROP_ALL_ITEMS -> "DROP";
                case PlayerActionC2SPacket.Action.SWAP_ITEM_WITH_OFFHAND -> "SWAP_HAND";
                case PlayerActionC2SPacket.Action.RELEASE_USE_ITEM -> "RELEASE_USE";
                default -> "ACTION";
            };
        }
        return null;
    }

    static {
        __avt = AntiCheatProbe.__aetherealVaultGate();
        lIlI11lIIIl = new AntiCheatProbe();
    }

    /*
     * Enabled aggressive block sorting
     */
    private void II1Il11l111II11IIl(Packet<?> packet, long tracers, long l2) {
        if (!this.isEnabled()) {
            return;
        }
        if (packet instanceof CommonPingS2CPacket) {
            CommonPingS2CPacket commonPingS2CPacket = (CommonPingS2CPacket)packet;
            long l3 = this.II11l111l1IllII == 0L ? 0L : tracers - this.II11l111l1IllII;
            this.II11l111l1IllII = tracers;
            ++this.II11IIl11llIl;
            this.lllllIllI1111I1.add(tracers);
            long l4 = (long)commonPingS2CPacket.getParameter() & 0xFFFFFFFFL;
            if (this.lll11III1III1lII1lIIlI1lIIl != 0L && Math.abs(l4 - this.lll11III1III1lII1lIIlI1lIIl) > 4L) {
                ++this.lI1l111l1lIIl1lIlIIIIllII11I;
            }
            this.lll11III1III1lII1lIIlI1lIIl = l4;
            if (l3 >= 20L) {
                if (l3 <= 85L) return;
            }
            this.ModuleCategory(String.format("%6d PING id=%range gap=%dms", l2, l4, l3));
            return;
        }
        if (packet instanceof KeepAliveS2CPacket) {
            ++this.I1I1IIlllII11I1I1IIlIll1I;
            this.ModuleCategory(l2 + " KEEPALIVE");
            return;
        }
        if (packet instanceof PlayerPositionLookS2CPacket) {
            PlayerPositionLookS2CPacket playerPositionLookS2CPacket = (PlayerPositionLookS2CPacket)packet;
            ++this.ll1I1IIII11I1111l;
            this.ModuleCategory(String.format("%6d CORRECTION id=%range pos=%.1f,%.1f,%.1f", l2, playerPositionLookS2CPacket.teleportId(), playerPositionLookS2CPacket.change().position().x, playerPositionLookS2CPacket.change().position().y, playerPositionLookS2CPacket.change().position().z));
            return;
        }
        if (packet instanceof EntityStatusS2CPacket) {
            EntityStatusS2CPacket entityStatusS2CPacket = (EntityStatusS2CPacket)packet;
            if (AntiCheatProbe.GC.world != null && entityStatusS2CPacket.getEntity(AntiCheatProbe.GC.world) == AntiCheatProbe.GC.player) {
                this.ModuleCategory(l2 + " SELF_STATUS code=" + entityStatusS2CPacket.getStatus() + " (" + this.I1Illl111l11Illl1Il111(entityStatusS2CPacket.getStatus()) + ")");
                return;
            }
        }
        if (packet instanceof WorldTimeUpdateS2CPacket) {
            WorldTimeUpdateS2CPacket worldTimeUpdateS2CPacket = (WorldTimeUpdateS2CPacket)packet;
            long l5 = worldTimeUpdateS2CPacket.time();
            if (this.I1I111lIlIII1 != 0L) {
                double range;
                long l6 = tracers - this.I1I111lIlIII1;
                long l7 = l5 - this.llllIIIl11IIlllll111llI11I11Il;
                if (l7 > 0L && l6 > 0L && (range = (double)l7 / ((double)l6 / 1000.0)) > 0.0 && range < 40.0) {
                    this.l1I1IIl1IlIl1IIlIll.add(range);
                }
            }
            this.I1I111lIlIII1 = tracers;
            this.llllIIIl11IIlllll111llI11I11Il = l5;
            return;
        }
        if (!(packet instanceof GameMessageS2CPacket)) return;
        GameMessageS2CPacket gameMessageS2CPacket = (GameMessageS2CPacket)packet;
        String string = gameMessageS2CPacket.content().getString().replaceAll("\u00a7.", "").toLowerCase(Locale.ROOT);
        if (!(string.contains("\u0431\u0430\u043d") || string.contains("ban") || string.contains("\u043f\u043e\u0434\u043e\u0437\u0440") || string.contains("\u0447\u0438\u0442") || string.contains("kick"))) {
            if (!string.contains("\u0444\u043b\u0430\u0433")) return;
        }
        this.ModuleCategory(l2 + " FLAGMSG| " + gameMessageS2CPacket.content().getString().replaceAll("\u00a7.", "").trim());
    }

    @Override
    public void onDisable() {
        if (__avt == 23070) {
            super.onDisable();
            this.l1I1III11l11III1lII1ll1II1l();
            this.lllI1l1lIlIIIl1IIl11lIlIIl111_R1();
            return;
        }
        throw new IllegalStateException();
    }

    public static final class II1Il11l111II11IIl {
        final String lll11lIl1I1I;
        final long lII1l1llI1IIl1111l1I11lI1;
        private static final int __avt = 0;

        II1Il11l111II11IIl(String string, long tracers) {
            this.lll11lIl1I1I = string;
            this.lII1l1llI1IIl1111l1I11lI1 = tracers;
        }

        private static int __aetherealVaultGate() {
            return 0;
        }
    }
}

