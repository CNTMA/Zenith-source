/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.google.gson.JsonArray
 *  com.google.gson.JsonElement
 *  com.google.gson.JsonObject
 */
package org.zenith.client.modules.impl.player;

import com.darkmagician6.eventapi.EventTarget;
import com.google.gson.JsonArray;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import java.io.File;
import java.io.IOException;
import java.lang.invoke.CallSite;
import java.lang.invoke.MethodHandle;
import java.lang.runtime.ObjectMethods;
import java.nio.file.Files;
import java.nio.file.attribute.FileAttribute;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.TreeMap;
import net.minecraft.block.Block;
import net.minecraft.block.BlockState;
import net.minecraft.block.Blocks;
import net.minecraft.client.gui.hud.ClientBossBar;
import net.minecraft.client.gui.hud.PlayerListHud;
import net.minecraft.client.gui.screen.ingame.HandledScreen;
import net.minecraft.client.network.AbstractClientPlayerEntity;
import net.minecraft.client.network.ServerInfo;
import net.minecraft.entity.Entity;
import net.minecraft.entity.decoration.DisplayEntity;
import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.entity.player.PlayerInventory;
import net.minecraft.item.ItemStack;
import net.minecraft.network.packet.Packet;
import net.minecraft.network.packet.c2s.play.ChatCommandSignedC2SPacket;
import net.minecraft.network.packet.c2s.play.ChatMessageC2SPacket;
import net.minecraft.network.packet.c2s.play.ClickSlotC2SPacket;
import net.minecraft.network.packet.c2s.play.CloseHandledScreenC2SPacket;
import net.minecraft.network.packet.c2s.play.CommandExecutionC2SPacket;
import net.minecraft.network.packet.c2s.play.HandSwingC2SPacket;
import net.minecraft.network.packet.c2s.play.PlayerActionC2SPacket;
import net.minecraft.network.packet.c2s.play.PlayerInteractBlockC2SPacket;
import net.minecraft.network.packet.c2s.play.PlayerInteractEntityC2SPacket;
import net.minecraft.network.packet.c2s.play.PlayerInteractItemC2SPacket;
import net.minecraft.network.packet.s2c.play.ChunkDataS2CPacket;
import net.minecraft.network.packet.s2c.play.CloseScreenS2CPacket;
import net.minecraft.network.packet.s2c.play.GameJoinS2CPacket;
import net.minecraft.network.packet.s2c.play.GameMessageS2CPacket;
import net.minecraft.network.packet.s2c.play.OpenScreenS2CPacket;
import net.minecraft.network.packet.s2c.play.PlayerPositionLookS2CPacket;
import net.minecraft.network.packet.s2c.play.PlayerRespawnS2CPacket;
import net.minecraft.network.packet.s2c.play.SubtitleS2CPacket;
import net.minecraft.network.packet.s2c.play.TitleS2CPacket;
import net.minecraft.registry.Registries;
import net.minecraft.scoreboard.AbstractTeam;
import net.minecraft.scoreboard.Scoreboard;
import net.minecraft.scoreboard.ScoreboardDisplaySlot;
import net.minecraft.scoreboard.ScoreboardEntry;
import net.minecraft.scoreboard.ScoreboardObjective;
import net.minecraft.scoreboard.Team;
import net.minecraft.screen.ScreenHandler;
import net.minecraft.text.Text;
import net.minecraft.util.Hand;
import net.minecraft.util.Identifier;
import net.minecraft.util.hit.BlockHitResult;
import net.minecraft.util.hit.EntityHitResult;
import net.minecraft.util.hit.HitResult;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.Direction;
import net.minecraft.util.math.MathHelper;
import net.minecraft.util.math.Vec3d;
import net.minecraft.util.math.Vec3i;
import org.zenith.I11IlIlI1II111IIIlIIlI1l;
import org.zenith.I11l1l11ll1I1lIll1I1l11Il;
import org.zenith.ModuleInfo;
import org.zenith.ModuleCategory;
import org.zenith.ButtonSetting;
import org.zenith.II1IlllIIl11l;
import org.zenith.IIl1III1I1IlllI1IlIllII1l1lIll;
import org.zenith.NumberSetting;
import org.zenith.KeybindSetting;
import org.zenith.Module;
import org.zenith.IlllI1llllII1II111IlI;
import org.zenith.KeyEvent;
import org.zenith.BooleanSetting;
import org.zenith.PlayerTickEvent;
import org.zenith.PacketEvent;

@ModuleInfo(name="FTMineDebug", category=ModuleCategory.PLAYER, description="module.ftminedebug.description")
public final class FtMineDebug
extends Module {
    public static final FtMineDebug I111IIlIIIlll11Ill;
    private static final int llIlI1l11llIII11l111I = 10;
    private static final int I1IIIl1ll1II11I = 20;
    private static final int l11I1IIIlllIIIllIl11II1111IIll = 40;
    private static final int lll11llI1111ll1l1Il1l = 5;
    private static final double IIlI11111ll1llIlI1l11l = 96.0;
    private static final long lIlIlI1I11l1 = 10000L;
    private static final long lIllIIlII1l1 = 60000L;
    private static final int ll1l1II1Ill11I1l11 = 200;
    private static final long III1III11IIl1IlIIIlIII1l1I1lIl = 1500L;
    private static final int I1l1111IlIl = 600000;
    private static final int ll1I11l1l11I1l = 300000;
    private static final int IllllII1l1IIlIIlIllII1lIll = 4000;
    private static final long Il11IIl111 = 1500L;
    private static final Set<Block> II1Il1II11ll1I1l1l1;
    private final NumberSetting scanRadius = new NumberSetting("module.ftMineDebug.scanRadius", 40.0f, 16.0f, 80.0f, 4.0f, "module.ftMineDebug.scanRadius.desc", " \u0431\u043b");
    private final NumberSetting blockRadius = new NumberSetting("module.ftMineDebug.blockRadius", 48.0f, 8.0f, 128.0f, 8.0f, "module.ftMineDebug.blockRadius.desc", " \u0431\u043b");
    private final BooleanSetting autoScan = new BooleanSetting("module.ftMineDebug.autoScan", "module.ftMineDebug.autoScan.desc", true);
    private final KeybindSetting markBind = new KeybindSetting("module.ftMineDebug.markBind", "module.ftMineDebug.markBind.desc", -1);
    private final ButtonSetting openFolder2 = new ButtonSetting("module.ftMineDebug.openFolder", "K", this::openFolder);
    private final I11l1l11ll1I1lIll1I1l11Il II1l11l111lI1IIlIIIlll = new I11l1l11ll1I1lIll1I1l11Il();
    private int ticks;
    private volatile long l1IIll1l111111IlIIIl;
    private volatile String lIlIlI1lI11II11lI1l = "";
    private volatile double lllllIIll1Ill11l1111l1l11;
    private volatile double I1Ill1Il1I1lIlIIIl11llI;
    private volatile double lII1IIIIllI1lIlIllllIIII1I;
    private volatile long llIIlI1Il1lIl;
    private volatile long lIl1Il1I1l111lIIlI1lllIlII;
    private volatile long lll1I11ll1lII1lllIIIll1Ill1;
    private volatile String lI1ll1ll = "";
    private final List<II1Il11l111II11IIl> Il1Illlll1 = new ArrayList<II1Il11l111II11IIl>();
    private BlockPos lII1lIllll1lI;
    private Direction III1l1l11I1IIl1I1l111;
    private String I1IIlII111IlIlIlIllI11Ill11 = "";
    private long l1I1I11lI1;
    private long IIIll1II1lI1lI1Illl1I1;
    private float IIIl1l11l1l1lllIIlllll1;
    private final Map<String, Integer> Il1IIIIl1l1 = new TreeMap<String, Integer>();
    private final Map<String, Integer> lIlllllIlllII1II111ll1llII1lI1 = new TreeMap<String, Integer>();
    private final Map<String, Integer> IIIll1llll1l1I1IIl1I1lllIlI = new TreeMap<String, Integer>();
    private final Map<String, Integer> I1llIlIll11ll1l1l1ll11 = new TreeMap<String, Integer>();
    private int II1lI11llllI1I11IlI1I;
    private int I11lIlI1ll;
    private int l111I1l1lllI1Il1lIlIl;
    private int I1Il1I111l11;
    private ItemStack[] ll1ll1lIIIl1l1IIIlI1I;
    private int II11llI1II1111ll111llIl1 = -1;
    private int lastSelected = -1;
    private String ll1lllI111lI111l1l1IllI = "";
    private int lastAnarchy = Integer.MIN_VALUE;
    private boolean IlI1IlIlllI;
    private String l1IIlIII11I11I = "";
    private long llII1111lIl1lI;
    private final Map<Integer, l1I1IlllIlI> I1Il11llI11lIII11lIIl1I11lI = new HashMap<Integer, l1I1IlllIlI>();
    private int I11III1l = -1;
    private final List<ItemStack> IIII111IllI1I11 = new ArrayList<ItemStack>();
    private int lIIlIlII1l1;
    private boolean IlIIl11l1;
    private BlockPos ll1Il1I1I11IllI1lI1I1IIll1Il;
    private BlockPos lIIlll1lI1IIIII;
    private IllI1l1l1 lIIll11lI11;
    private static final int __avt = 23070;

    private int IlI1lllII1IllIl11I1lIIIl() {
        try {
            return org.zenith.II1Il11l111II11IIl.l1I1IlllIlI().lI1IlIl1I11II111l11l().lll1I1l1l111ll();
        }
        catch (Exception exception) {
            return -1;
        }
    }

    private void II1Il11l111II11IIl(JsonObject jsonObject, long tracers) {
        if (this.l1IIll1l111111IlIIIl != 0L && tracers - this.l1IIll1l111111IlIIIl < 60000L) {
            jsonObject.addProperty("sinceCommandMs", (Number)(tracers - this.l1IIll1l111111IlIIIl));
            jsonObject.addProperty("command", this.lIlIlI1lI11II11lI1l);
        }
    }

    private static void II1Il11l111II11IIl(StringBuilder stringBuilder, int n, int n2) {
        if (n < 0) {
            return;
        }
        if (!stringBuilder.isEmpty()) {
            stringBuilder.append(',');
        }
        stringBuilder.append(n);
        if (n2 > 1) {
            stringBuilder.append('*').append(n2);
        }
    }

    public void II1I1l111lI11ll11Il1IIll1() {
        this.lIIlll1lI1IIIII = null;
        this.ll1Il1I1I11IllI1lI1I1IIll1Il = null;
        I11IlIlI1II111IIIlIIlI1l.lI1Il1ll1l1l11III("FTMineDebug: \u0440\u0430\u043c\u043a\u0430 \u0448\u0430\u0445\u0442\u044b \u0441\u0431\u0440\u043e\u0448\u0435\u043d\u0430 \u2014 \u0441\u043a\u0430\u043d \u0441\u043d\u043e\u0432\u0430 \u0432\u043e\u043a\u0440\u0443\u0433 \u0438\u0433\u0440\u043e\u043a\u0430");
    }

    private void II1Il11l111II11IIl(PlayerPositionLookS2CPacket playerPositionLookS2CPacket, long tracers) {
        Vec3d vec3d = playerPositionLookS2CPacket.change().position();
        boolean bl = !playerPositionLookS2CPacket.relatives().isEmpty();
        double range = bl ? -1.0 : Math.sqrt(MathHelper.square(vec3d.x - this.lllllIIll1Ill11l1111l1l11) + MathHelper.square(vec3d.y - this.I1Ill1Il1I1lIlIIIl11llI) + MathHelper.square(vec3d.z - this.lII1IIIIllI1lIlIllllIIII1I));
        JsonObject jsonObject = this.II1l11l111lI1IIlIIIlll.Il1111IIl1I1lll1I11IlI("teleport");
        JsonArray jsonArray = new JsonArray();
        jsonArray.add((Number)I11l1l11ll1I1lIll1I1l11Il.round(this.lllllIIll1Ill11l1111l1l11));
        jsonArray.add((Number)I11l1l11ll1I1lIll1I1l11Il.round(this.I1Ill1Il1I1lIlIIIl11llI));
        jsonArray.add((Number)I11l1l11ll1I1lIll1I1l11Il.round(this.lII1IIIIllI1lIlIllllIIII1I));
        jsonObject.add("from", (JsonElement)jsonArray);
        jsonObject.add("to", (JsonElement)I11l1l11ll1I1lIll1I1l11Il.I111IIll11l(vec3d));
        jsonObject.addProperty("relative", playerPositionLookS2CPacket.relatives().toString());
        jsonObject.addProperty("distance", (Number)I11l1l11ll1I1lIll1I1l11Il.round(range));
        this.II1Il11l111II11IIl(jsonObject, tracers);
        this.II1l11l111lI1IIlIIIlll.lIIl1llIlI1I11Il1I1Illll(jsonObject);
        if (range > 8.0) {
            this.llIIlI1Il1lIl = tracers;
            if (this.autoScan.isEnabled()) {
                this.I1lIIII1III1lIlIl1l(3000L, "teleport");
            }
        }
    }

    public boolean IIllll1Il1l1l111ll() {
        return this.isEnabled() && this.II1l11l111lI1IIlIIIlll.isActive();
    }

    private void II1l1lllIIlI11I1() {
        BlockHitResult blockHitResult;
        JsonObject jsonObject = this.II1l11l111lI1IIlIIIlll.Il1111IIl1I1lll1I11IlI("sample");
        jsonObject.add("pos", (JsonElement)I11l1l11ll1I1lIll1I1l11Il.I111IIll11l(FtMineDebug.GC.player.getEntityPos()));
        JsonArray jsonArray = new JsonArray();
        jsonArray.add((Number)I11l1l11ll1I1lIll1I1l11Il.round(MathHelper.wrapDegrees(FtMineDebug.GC.player.getYaw())));
        jsonArray.add((Number)I11l1l11ll1I1lIll1I1l11Il.round(FtMineDebug.GC.player.getPitch()));
        jsonObject.add("rot", (JsonElement)jsonArray);
        jsonObject.addProperty("ground", Boolean.valueOf(FtMineDebug.GC.player.isOnGround()));
        if (FtMineDebug.GC.player.isClimbing()) {
            jsonObject.addProperty("climb", Boolean.valueOf(true));
        }
        if (FtMineDebug.GC.player.isTouchingWater()) {
            jsonObject.addProperty("water", Boolean.valueOf(true));
        }
        jsonObject.addProperty("slot", (Number)FtMineDebug.GC.player.getInventory().getSelectedSlot());
        jsonObject.addProperty("held", I11l1l11ll1I1lIll1I1l11Il.IllllI1lIIIIl1I1lll111(FtMineDebug.GC.player.getMainHandStack()));
        HitResult hitResult = FtMineDebug.GC.crosshairTarget;
        if (hitResult instanceof BlockHitResult && (blockHitResult = (BlockHitResult)hitResult).getType() == HitResult.Type.BLOCK) {
            jsonObject.add("look", (JsonElement)I11l1l11ll1I1lIll1I1l11Il.PlayerTickEndEvent(blockHitResult.getBlockPos()));
            jsonObject.addProperty("lookBlock", I11l1l11ll1I1lIll1I1l11Il.Illll1l1l1Il(FtMineDebug.GC.world.getBlockState(blockHitResult.getBlockPos())));
        }
        jsonObject.addProperty("free", (Number)this.II111l11IlIlII111Il());
        if (FtMineDebug.GC.currentScreen != null) {
            jsonObject.addProperty("screen", FtMineDebug.GC.currentScreen.getTitle().getString());
        }
        blockHitResult = new JsonArray();
        FtMineDebug.GC.world.getPlayers().stream().filter(abstractClientPlayerEntity -> abstractClientPlayerEntity != FtMineDebug.GC.player && abstractClientPlayerEntity.distanceTo(FtMineDebug.GC.player) < 32.0f).sorted(Comparator.comparingDouble(abstractClientPlayerEntity -> abstractClientPlayerEntity.distanceTo(FtMineDebug.GC.player))).limit(8L).forEach(arg_0 -> FtMineDebug.II1Il11l111II11IIl((JsonArray)blockHitResult, arg_0));
        if (!blockHitResult.isEmpty()) {
            jsonObject.add("players", (JsonElement)blockHitResult);
        }
        this.II1l11l111lI1IIlIIIlll.lIIl1llIlI1I11Il1I1Illll(jsonObject);
    }

    private static int __aetherealVaultGate() {
        return 23070;
    }

    private static String l1IIIIl1lII1IlIIIll1(Entity entity) {
        if (entity instanceof DisplayEntity.TextDisplayEntity) {
            DisplayEntity.TextDisplayEntity textDisplayEntity = (DisplayEntity.TextDisplayEntity)entity;
            DisplayEntity.TextDisplayEntity.Data data = textDisplayEntity.getData();
            return data == null ? null : data.text().getString();
        }
        return entity.hasCustomName() && entity.getCustomName() != null ? entity.getCustomName().getString() : null;
    }

    private void IlIIl1l1Ill1(String string) {
        this.l1IIll1l111111IlIIIl = System.currentTimeMillis();
        this.lIlIlI1lI11II11lI1l = "/" + string;
        JsonObject jsonObject = this.II1l11l111lI1IIlIIIlll.Il1111IIl1I1lll1I11IlI("command");
        jsonObject.addProperty("text", "/" + string);
        jsonObject.addProperty("anarchy", (Number)this.IlI1lllII1IllIl11I1lIIIl());
        this.II1l11l111lI1IIlIIIlll.lIIl1llIlI1I11Il1I1Illll(jsonObject);
    }

    private BlockPos l1lll11l1l(Vec3d vec3d, double range) {
        Vec3d vec3d2 = FtMineDebug.GC.player.getRotationVec(1.0f);
        int n = MathHelper.ceil(range);
        BlockPos blockPos = BlockPos.ofFloored(vec3d);
        BlockPos blockPos2 = null;
        double d2 = Math.toRadians(35.0);
        for (BlockPos blockPos3 : BlockPos.iterate(blockPos.add(-n, -n, -n), blockPos.add(n, n, n))) {
            Vec3d vec3d3;
            double d3;
            BlockState blockState;
            if (IIl1III1I1IlllI1IlIllII1l1lIll.l1lll11l1l(vec3d, blockPos3) > range * range || !FtMineDebug.I1lIIII1III1lIlIl1l((blockState = FtMineDebug.GC.world.getBlockState(blockPos3)).getBlock()) || (d3 = Math.acos(MathHelper.clamp((vec3d3 = blockPos3.toCenterPos().subtract(vec3d).normalize()).dotProduct(vec3d2), -1.0, 1.0))) >= d2 || IIl1III1I1IlllI1IlIllII1l1lIll.II1Il11l111II11IIl(blockPos3, range + 1.0, vec3d) != null) continue;
            d2 = d3;
            blockPos2 = blockPos3.toImmutable();
        }
        return blockPos2;
    }

    @EventTarget
    public void onKey(KeyEvent l11III1IlII1l1lI1112) {
        if (this.markBind.getKeyCode() > 0 && l11III1IlII1l1lI1112.l1IIIIl1lII1IlIIIll1(this.markBind.getKeyCode()) && this.IIllll1Il1l1l111ll()) {
            this.lllI1IIllI1II1("point", "");
        }
    }

    private FtMineDebug() {
    }

    private BlockPos l1I1IlllIlI(Vec3d vec3d, double range, BlockPos blockPos) {
        if (blockPos == null) {
            return null;
        }
        Vec3d vec3d2 = FtMineDebug.GC.player.getRotationVec(1.0f);
        for (double d2 = 0.0; d2 <= range; d2 += 0.05) {
            BlockState blockState;
            BlockPos blockPos2 = BlockPos.ofFloored(vec3d.add(vec3d2.multiply(d2)));
            if (blockPos2.equals(blockPos) || IIl1III1I1IlllI1IlIllII1l1lIll.l1lll11l1l(vec3d, blockPos2) <= IIl1III1I1IlllI1IlIllII1l1lIll.l1lll11l1l(vec3d, blockPos) || (blockState = FtMineDebug.GC.world.getBlockState(blockPos2)).isAir() || !blockState.getFluidState().isEmpty() || !(blockState.getHardness(FtMineDebug.GC.world, blockPos2) >= 0.0f)) continue;
            return blockPos2.toImmutable();
        }
        return null;
    }

    private static /* synthetic */ void l1I1IlllIlI(JsonObject jsonObject, Map.Entry entry) {
        jsonObject.add((String)entry.getKey(), (JsonElement)entry.getValue());
    }

    private void I1lIIII1III1lIlIl1l(long tracers, String string) {
        this.lI1ll1ll = string;
        this.lll1I11ll1lII1lllIIIll1Ill1 = System.currentTimeMillis() + tracers;
    }

    private void II111Il111I1lI() {
        String string;
        long tracers = System.currentTimeMillis();
        HashSet<Integer> hashSet = new HashSet<Integer>();
        for (Entity object : FtMineDebug.GC.world.getEntities()) {
            boolean bl;
            if (object instanceof PlayerEntity || object.squaredDistanceTo(FtMineDebug.GC.player) > 9216.0 || (string = FtMineDebug.l1IIIIl1lII1IlIIIll1(object)) == null || string.isBlank()) continue;
            hashSet.add(object.getId());
            String string2 = string.replaceAll("\\range", "#");
            l1I1IlllIlI l1I1IlllIlI2 = this.I1Il11llI11lIII11lIIl1I11lI.get(object.getId());
            boolean bl2 = bl = l1I1IlllIlI2 == null;
            if (bl) {
                l1I1IlllIlI2 = new l1I1IlllIlI();
                this.I1Il11llI11lIII11lIIl1I11lI.put(object.getId(), l1I1IlllIlI2);
            } else if (l1I1IlllIlI2.IIlIII1III1lIII11I1l1IlIlIIIl.equals(string) || l1I1IlllIlI2.lIl1lI11I1IIll1.equals(string2) && tracers - l1I1IlllIlI2.l1lI1l1111llllllIlII1 < 10000L) continue;
            l1I1IlllIlI2.IIlIII1III1lIII11I1l1IlIlIIIl = string;
            l1I1IlllIlI2.lIl1lI11I1IIll1 = string2;
            l1I1IlllIlI2.l1lI1l1111llllllIlII1 = tracers;
            JsonObject jsonObject = this.II1l11l111lI1IIlIIIlll.Il1111IIl1I1lll1I11IlI("holo");
            jsonObject.addProperty("id", (Number)object.getId());
            jsonObject.addProperty("kind", Registries.ENTITY_TYPE.getId(object.getType()).getPath());
            jsonObject.add("pos", (JsonElement)I11l1l11ll1I1lIll1I1l11Il.I111IIll11l(object.getEntityPos()));
            jsonObject.addProperty("text", string);
            jsonObject.addProperty("new", Boolean.valueOf(bl));
            jsonObject.addProperty("anarchy", (Number)this.IlI1lllII1IllIl11I1lIIIl());
            this.II1l11l111lI1IIlIIIlll.lIIl1llIlI1I11Il1I1Illll(jsonObject);
        }
        Iterator<Object> iterator2 = this.I1Il11llI11lIII11lIIl1I11lI.entrySet().iterator();
        while (iterator2.hasNext()) {
            Map.Entry entry = (Map.Entry)iterator2.next();
            if (hashSet.contains(entry.getKey())) continue;
            string = this.II1l11l111lI1IIlIIIlll.Il1111IIl1I1lll1I11IlI("holoGone");
            string.addProperty("id", (Number)entry.getKey());
            string.addProperty("text", ((l1I1IlllIlI)entry.getValue()).IIlIII1III1lIII11I1l1IlIlIIIl);
            this.II1l11l111lI1IIlIIIlll.lIIl1llIlI1I11Il1I1Illll((JsonObject)string);
            iterator2.remove();
        }
    }

    private void II1Il11l111II11IIl(String string, String string2, long tracers) {
        this.lIl1Il1I1l111lIIlI1lllIlII = tracers;
        JsonObject jsonObject = this.II1l11l111lI1IIlIIIlll.Il1111IIl1I1lll1I11IlI("worldChange");
        jsonObject.addProperty("kind", string);
        jsonObject.addProperty("dimension", string2);
        this.II1Il11l111II11IIl(jsonObject, tracers);
        this.II1l11l111lI1IIlIIIlll.lIIl1llIlI1I11Il1I1Illll(jsonObject);
        if (this.autoScan.isEnabled()) {
            this.I1lIIII1III1lIlIl1l(6000L, "worldChange");
        }
    }

    private String ll1Ill111I1lI() {
        ServerInfo serverInfo = GC.getCurrentServerEntry();
        if (serverInfo != null) {
            return serverInfo.address;
        }
        return GC.isInSingleplayer() ? "singleplayer" : "unknown";
    }

    private void lI1II11l1I() {
        if (this.Il1Illlll1.isEmpty()) {
            return;
        }
        long tracers = System.currentTimeMillis();
        if (this.Il1Illlll1.size() >= 200) {
            this.IIIII1111111I11l1l1I1l1I1lI1l(tracers);
            this.Il1Illlll1.clear();
            return;
        }
        boolean bl = this.lII1lIllll1lI != null && tracers - Math.max(this.l1I1I11lI1, this.IIIll1II1lI1lI1Illl1I1) <= 1500L;
        JsonObject jsonObject = this.II1l11l111lI1IIlIIIlll.Il1111IIl1I1lll1I11IlI("blocks");
        JsonArray jsonArray = new JsonArray();
        JsonArray jsonArray2 = new JsonArray();
        ArrayList<CallSite> arrayList = new ArrayList<CallSite>();
        boolean bl2 = false;
        for (II1Il11l111II11IIl iI1Il11l111II11IIl : this.Il1Illlll1) {
            JsonArray jsonArray3 = I11l1l11ll1I1lIll1I1l11Il.PlayerTickEndEvent(iI1Il11l111II11IIl.pos());
            jsonArray3.add(I11l1l11ll1I1lIll1I1l11Il.Illll1l1l1Il(iI1Il11l111II11IIl.lI1I111IlIll1Ill()));
            jsonArray3.add(I11l1l11ll1I1lIll1I1l11Il.Illll1l1l1Il(iI1Il11l111II11IIl.state()));
            jsonArray.add((JsonElement)jsonArray3);
            if (iI1Il11l111II11IIl.lI1I111IlIll1Ill().isAir() || !iI1Il11l111II11IIl.state().isAir()) continue;
            this.Il1IIIIl1l1.merge(I11l1l11ll1I1lIll1I1l11Il.Illll1l1l1Il(iI1Il11l111II11IIl.lI1I111IlIll1Ill()), 1, Integer::sum);
            ++this.l111I1l1lllI1Il1lIlIl;
            if (!bl) continue;
            int n = iI1Il11l111II11IIl.pos().getX() - this.lII1lIllll1lI.getX();
            int n2 = iI1Il11l111II11IIl.pos().getY() - this.lII1lIllll1lI.getY();
            int n3 = iI1Il11l111II11IIl.pos().getZ() - this.lII1lIllll1lI.getZ();
            if (Math.abs(n) <= 2 && Math.abs(n2) <= 2 && Math.abs(n3) <= 2) {
                JsonArray jsonArray4 = new JsonArray();
                jsonArray4.add((Number)n);
                jsonArray4.add((Number)n2);
                jsonArray4.add((Number)n3);
                jsonArray2.add((JsonElement)jsonArray4);
                arrayList.add((CallSite)((Object)(n + "," + n2 + "," + n3)));
            }
            if (!iI1Il11l111II11IIl.pos().equals(this.lII1lIllll1lI)) continue;
            bl2 = true;
        }
        jsonObject.add("changes", (JsonElement)jsonArray);
        if (bl) {
            jsonObject.add("dig", (JsonElement)I11l1l11ll1I1lIll1I1l11Il.PlayerTickEndEvent(this.lII1lIllll1lI));
            jsonObject.addProperty("digFace", this.III1l1l11I1IIl1I1l111 == null ? "" : this.III1l1l11I1IIl1I1l111.asString());
            jsonObject.addProperty("sinceStartMs", (Number)(tracers - this.l1I1I11lI1));
            if (this.IIIll1II1lI1lI1Illl1I1 >= this.l1I1I11lI1 && this.IIIll1II1lI1lI1Illl1I1 != 0L) {
                jsonObject.addProperty("sinceStopMs", (Number)(tracers - this.IIIll1II1lI1lI1Illl1I1));
            }
            if (!jsonArray2.isEmpty()) {
                jsonObject.add("drill", (JsonElement)jsonArray2);
            }
        }
        this.II1l11l111lI1IIlIIIlll.lIIl1llIlI1I11Il1I1Illll(jsonObject);
        this.Il1Illlll1.clear();
        if (bl2) {
            ++this.II1lI11llllI1I11IlI1I;
            ++this.I11lIlI1ll;
            if (arrayList.size() > 1) {
                arrayList.sort(String::compareTo);
                this.I1llIlIll11ll1l1l1ll11.merge(String.valueOf(this.III1l1l11I1IIl1I1l111) + ":" + arrayList.size(), 1, Integer::sum);
            }
            JsonObject jsonObject2 = this.II1l11l111lI1IIlIIIlll.Il1111IIl1I1lll1I11IlI("broken");
            jsonObject2.add("pos", (JsonElement)I11l1l11ll1I1lIll1I1l11Il.PlayerTickEndEvent(this.lII1lIllll1lI));
            jsonObject2.addProperty("block", this.I1IIlII111IlIlIlIllI11Ill11);
            jsonObject2.addProperty("face", this.III1l1l11I1IIl1I1l111 == null ? "" : this.III1l1l11I1IIl1I1l111.asString());
            jsonObject2.addProperty("startToBreakMs", (Number)(tracers - this.l1I1I11lI1));
            jsonObject2.addProperty("predictedTicks", (Number)FtMineDebug.lllll1l1IlIIIIIIIlIlII11(this.IIIl1l11l1l1lllIIlllll1));
            jsonObject2.addProperty("drillBlocks", (Number)arrayList.size());
            this.II1l11l111lI1IIlIIIlll.lIIl1llIlI1I11Il1I1Illll(jsonObject2);
        }
    }

    public void lllI1l1lllIl1l1(String string) {
        if (!this.IIllll1Il1l1l111ll()) {
            I11IlIlI1II111IIIlIIlI1l.lI1Il1ll1l1l11III("FTMineDebug: \u0432\u043a\u043b\u044e\u0447\u0438 \u043c\u043e\u0434\u0443\u043b\u044c, \u0447\u0442\u043e\u0431\u044b \u043f\u0438\u0441\u0430\u0442\u044c \u0437\u0430\u043c\u0435\u0442\u043a\u0438");
            return;
        }
        JsonObject jsonObject = this.II1l11l111lI1IIlIIIlll.Il1111IIl1I1lll1I11IlI("note");
        jsonObject.addProperty("text", string);
        jsonObject.addProperty("anarchy", (Number)this.IlI1lllII1IllIl11I1lIIIl());
        if (FtMineDebug.GC.player != null) {
            jsonObject.add("pos", (JsonElement)I11l1l11ll1I1lIll1I1l11Il.I111IIll11l(FtMineDebug.GC.player.getEntityPos()));
        }
        this.II1l11l111lI1IIlIIIlll.lIIl1llIlI1I11Il1I1Illll(jsonObject);
        I11IlIlI1II111IIIlIIlI1l.lI1Il1ll1l1l11III("FTMineDebug: \u0437\u0430\u043c\u0435\u0442\u043a\u0430 \u0437\u0430\u043f\u0438\u0441\u0430\u043d\u0430");
    }

    private static JsonObject I1lIIII1III1lIlIl1l(Map<String, Integer> map) {
        JsonObject jsonObject = new JsonObject();
        map.forEach((arg_0, arg_1) -> ((JsonObject)jsonObject).addProperty(arg_0, arg_1));
        return jsonObject;
    }

    private void l1I1IlllIlI(PlayerInteractEntityC2SPacket playerInteractEntityC2SPacket) {
        JsonObject jsonObject = this.II1l11l111lI1IIlIIIlll.Il1111IIl1I1lll1I11IlI("interactEntity");
        jsonObject.addProperty("sneaking", Boolean.valueOf(playerInteractEntityC2SPacket.isPlayerSneaking()));
        HitResult hitResult = FtMineDebug.GC.crosshairTarget;
        if (hitResult instanceof EntityHitResult) {
            EntityHitResult entityHitResult = (EntityHitResult)hitResult;
            jsonObject.add("entity", (JsonElement)this.l11IllI1I11(entityHitResult.getEntity()));
        }
        this.II1l11l111lI1IIlIIIlll.lIIl1llIlI1I11Il1I1Illll(jsonObject);
    }

    private void WardrobeItem() {
        JsonObject jsonObject;
        int n2;
        PlayerInventory playerInventory = FtMineDebug.GC.player.getInventory();
        if (this.ll1ll1lIIIl1l1IIIlI1I == null || this.ll1ll1lIIIl1l1IIIlI1I.length != playerInventory.size()) {
            this.ll1ll1lIIIl1l1IIIlI1I = new ItemStack[playerInventory.size()];
            for (int i = 0; i < playerInventory.size(); ++i) {
                this.ll1ll1lIIIl1l1IIIlI1I[i] = playerInventory.getStack(i).copy();
            }
            this.II11llI1II1111ll111llIl1 = this.II111l11IlIlII111Il();
            return;
        }
        JsonArray jsonArray = new JsonArray();
        TreeMap<String, Integer> treeMap = new TreeMap<String, Integer>();
        for (n2 = 0; n2 < playerInventory.size(); n2 += 1) {
            ItemStack object2;
            ItemStack itemStack = playerInventory.getStack(n2);
            if (ItemStack.areEqual(itemStack, object2 = this.ll1ll1lIIIl1l1IIIlI1I[n2])) continue;
            this.ll1ll1lIIIl1l1IIIlI1I[n2] = itemStack.copy();
            if (!itemStack.isEmpty() && itemStack.isOf(object2.getItem()) && itemStack.getCount() == object2.getCount() && itemStack.isDamageable() && itemStack.getDamage() != object2.getDamage()) {
                this.II1Il11l111II11IIl(n2, object2, itemStack);
                continue;
            }
            jsonObject = new JsonObject();
            jsonObject.addProperty("slot", (Number)n2);
            jsonObject.addProperty("from", I11l1l11ll1I1lIll1I1l11Il.IllllI1lIIIIl1I1lll111(object2));
            jsonObject.addProperty("to", I11l1l11ll1I1lIll1I1l11Il.IllllI1lIIIIl1I1lll111(itemStack));
            jsonArray.add((JsonElement)jsonObject);
            if (!object2.isEmpty()) {
                treeMap.merge(I11l1l11ll1I1lIll1I1l11Il.llI11Il1II1ll1I1IIIII11(object2), -object2.getCount(), Integer::sum);
            }
            if (itemStack.isEmpty()) continue;
            treeMap.merge(I11l1l11ll1I1lIll1I1l11Il.llI11Il1II1ll1I1IIIII11(itemStack), itemStack.getCount(), Integer::sum);
        }
        if (jsonArray.isEmpty()) {
            return;
        }
        treeMap.values().removeIf(n -> n == 0);
        n2 = FtMineDebug.GC.currentScreen instanceof HandledScreen && FtMineDebug.GC.player.currentScreenHandler != FtMineDebug.GC.player.playerScreenHandler ? 1 : 0;
        for (Map.Entry entry : treeMap.entrySet()) {
            if ((Integer)entry.getValue() > 0 && !n2) {
                this.lIlllllIlllII1II111ll1llII1lI1.merge((String)entry.getKey(), (Integer)entry.getValue(), Integer::sum);
                continue;
            }
            if ((Integer)entry.getValue() >= 0 || !n2) continue;
            this.IIIll1llll1l1I1IIl1I1lllIlI.merge((String)entry.getKey(), -((Integer)entry.getValue()).intValue(), Integer::sum);
        }
        int n3 = this.II111l11IlIlII111Il();
        JsonObject jsonObject2 = this.II1l11l111lI1IIlIIIlll.Il1111IIl1I1lll1I11IlI("inv");
        jsonObject2.add("slots", (JsonElement)jsonArray);
        if (!treeMap.isEmpty()) {
            jsonObject2.add("delta", (JsonElement)FtMineDebug.I1lIIII1III1lIlIl1l(treeMap));
        }
        jsonObject2.addProperty("free", (Number)n3);
        jsonObject2.addProperty("inScreen", Boolean.valueOf(n2 != 0));
        this.II1l11l111lI1IIlIIIlll.lIIl1llIlI1I11Il1I1Illll(jsonObject2);
        if (n3 != this.II11llI1II1111ll111llIl1 && (n3 == 0 || this.II11llI1II1111ll111llIl1 == 0)) {
            jsonObject = this.II1l11l111lI1IIlIIIlll.Il1111IIl1I1lll1I11IlI(n3 == 0 ? "invFull" : "invNotFull");
            jsonObject.add("pos", (JsonElement)I11l1l11ll1I1lIll1I1l11Il.I111IIll11l(FtMineDebug.GC.player.getEntityPos()));
            this.II1l11l111lI1IIlIIIlll.lIIl1llIlI1I11Il1I1Illll(jsonObject);
            if (n3 == 0) {
                this.I1lIl1llIIllI1llI1l("inventory");
            }
        }
        this.II11llI1II1111ll111llIl1 = n3;
    }

    private void IIIII1111111I11l1l1I1l1I1lI1l(long tracers) {
        TreeMap<String, Integer> treeMap = new TreeMap<String, Integer>();
        TreeMap<String, Integer> treeMap2 = new TreeMap<String, Integer>();
        int n = Integer.MAX_VALUE;
        int n2 = Integer.MAX_VALUE;
        int n3 = Integer.MAX_VALUE;
        int n4 = Integer.MIN_VALUE;
        int n5 = Integer.MIN_VALUE;
        int n6 = Integer.MIN_VALUE;
        for (II1Il11l111II11IIl iI1Il11l111II11IIl : this.Il1Illlll1) {
            treeMap.merge(I11l1l11ll1I1lIll1I1l11Il.Illll1l1l1Il(iI1Il11l111II11IIl.state()), 1, Integer::sum);
            treeMap2.merge(I11l1l11ll1I1lIll1I1l11Il.Illll1l1l1Il(iI1Il11l111II11IIl.lI1I111IlIll1Ill()), 1, Integer::sum);
            BlockPos blockPos = iI1Il11l111II11IIl.pos();
            n = Math.min(n, blockPos.getX());
            n2 = Math.min(n2, blockPos.getY());
            n3 = Math.min(n3, blockPos.getZ());
            n4 = Math.max(n4, blockPos.getX());
            n5 = Math.max(n5, blockPos.getY());
            n6 = Math.max(n6, blockPos.getZ());
        }
        JsonObject jsonObject = this.II1l11l111lI1IIlIIIlll.Il1111IIl1I1lll1I11IlI("blocksBulk");
        jsonObject.addProperty("count", (Number)this.Il1Illlll1.size());
        jsonObject.add("min", (JsonElement)I11l1l11ll1I1lIll1I1l11Il.PlayerTickEndEvent(new BlockPos(n, n2, n3)));
        jsonObject.add("max", (JsonElement)I11l1l11ll1I1lIll1I1l11Il.PlayerTickEndEvent(new BlockPos(n4, n5, n6)));
        jsonObject.add("became", (JsonElement)FtMineDebug.I1lIIII1III1lIlIl1l(treeMap));
        jsonObject.add("was", (JsonElement)FtMineDebug.I1lIIII1III1lIlIl1l(treeMap2));
        jsonObject.addProperty("anarchy", (Number)this.IlI1lllII1IllIl11I1lIIIl());
        jsonObject.addProperty("sinceTeleportMs", (Number)(this.llIIlI1Il1lIl == 0L ? -1L : tracers - this.llIIlI1Il1lIl));
        this.II1l11l111lI1IIlIIIlll.lIIl1llIlI1I11Il1I1Illll(jsonObject);
        if (this.autoScan.isEnabled()) {
            this.I1lIIII1III1lIlIl1l(1000L, "bulk");
        }
    }

    private boolean Il1I111llI11IIIl1l11ll11lllll() {
        if (!this.II1l11l111lI1IIlIIIlll.l11IlII1111I1IlIll11llll11lI1(this.ll1Ill111I1lI())) {
            I11IlIlI1II111IIIlIIlI1l.lI1Il1ll1l1l11III("FTMineDebug: \u043d\u0435 \u0443\u0434\u0430\u043b\u043e\u0441\u044c \u0441\u043e\u0437\u0434\u0430\u0442\u044c \u0444\u0430\u0439\u043b \u0437\u0430\u043f\u0438\u0441\u0438");
            return false;
        }
        this.ticks = 0;
        this.Il1Illlll1.clear();
        this.lII1lIllll1lI = null;
        this.Il1IIIIl1l1.clear();
        this.lIlllllIlllII1II111ll1llII1lI1.clear();
        this.IIIll1llll1l1I1IIl1I1lllIlI.clear();
        this.I1llIlIll11ll1l1l1ll11.clear();
        this.I1Il1I111l11 = 0;
        this.l111I1l1lllI1Il1lIlIl = 0;
        this.I11lIlI1ll = 0;
        this.II1lI11llllI1I11IlI1I = 0;
        this.ll1ll1lIIIl1l1IIIlI1I = null;
        this.II11llI1II1111ll111llIl1 = -1;
        this.lastSelected = -1;
        this.ll1lllI111lI111l1l1IllI = "";
        this.lastAnarchy = Integer.MIN_VALUE;
        this.IlI1IlIlllI = false;
        this.l1IIlIII11I11I = "";
        this.I1Il11llI11lIII11lIIl1I11lI.clear();
        this.I11III1l = -1;
        this.IIII111IllI1I11.clear();
        this.lIIll11lI11 = null;
        this.lll1I11ll1lII1lllIIIll1Ill1 = 0L;
        this.lIl1Il1I1l111lIIlI1lllIlII = 0L;
        this.llIIlI1Il1lIl = 0L;
        this.l1IIll1l111111IlIIIl = 0L;
        JsonObject jsonObject = this.II1l11l111lI1IIlIIIlll.Il1111IIl1I1lll1I11IlI("start");
        jsonObject.addProperty("player", FtMineDebug.GC.player.getName().getString());
        jsonObject.addProperty("server", this.ll1Ill111I1lI());
        jsonObject.addProperty("serverMode", this.I111IIllIl1Il11IlllIIl11ll1());
        jsonObject.addProperty("anarchy", (Number)this.IlI1lllII1IllIl11I1lIIIl());
        jsonObject.addProperty("dimension", FtMineDebug.GC.world.getRegistryKey().getValue().toString());
        jsonObject.add("pos", (JsonElement)I11l1l11ll1I1lIll1I1l11Il.I111IIll11l(FtMineDebug.GC.player.getEntityPos()));
        jsonObject.addProperty("reach", (Number)FtMineDebug.GC.player.getBlockInteractionRange());
        jsonObject.addProperty("scanRadius", (Number)Float.valueOf(this.scanRadius.IlIIl1IIl1IlI1IIl1Il1()));
        jsonObject.addProperty("blockRadius", (Number)Float.valueOf(this.blockRadius.IlIIl1IIl1IlI1IIl1Il1()));
        this.II1l11l111lI1IIlIIIlll.lIIl1llIlI1I11Il1I1Illll(jsonObject);
        this.I1lIl1llIIllI1llI1l("inventory");
        this.CosmeticsConfig(true);
        if (this.autoScan.isEnabled()) {
            this.I1lIIII1III1lIlIl1l(1000L, "start");
        }
        I11IlIlI1II111IIIlIIlI1l.lI1Il1ll1l1l11III("FTMineDebug: \u043f\u0438\u0448\u0443 \u2014 " + this.II1l11l111lI1IIlIIIlll.getFile().getName() + ". \u041c\u0435\u0442\u043a\u0438: .ftmine mark <buyer|ladder|corner1|corner2|spawn|...>, \u0437\u0430\u043c\u0435\u0442\u043a\u0430: .ftmine note <\u0442\u0435\u043a\u0441\u0442>");
        return true;
    }

    @Override
    public void onDisable() {
        if (__avt == 23070) {
            this.Ill1Il1llI1IIl1IIl();
            super.onDisable();
            return;
        }
        throw new IllegalStateException();
    }

    private static /* synthetic */ Packet lIIl11l111lIIl1ll(BlockPos blockPos, Direction direction, int n) {
        return new PlayerActionC2SPacket(PlayerActionC2SPacket.Action.START_DESTROY_BLOCK, blockPos, direction, n);
    }

    private void CosmeticsConfig(boolean bl) {
        Text text;
        Object object;
        Object object2;
        Object object3;
        JsonObject jsonObject = new JsonObject();
        jsonObject.addProperty("dimension", FtMineDebug.GC.world.getRegistryKey().getValue().toString());
        jsonObject.addProperty("anarchy", (Number)this.IlI1lllII1IllIl11I1lIIIl());
        Scoreboard scoreboard = FtMineDebug.GC.world.getScoreboard();
        ScoreboardObjective scoreboardObjective = scoreboard.getObjectiveForSlot(ScoreboardDisplaySlot.SIDEBAR);
        if (scoreboardObjective != null) {
            jsonObject.addProperty("scoreboardTitle", scoreboardObjective.getDisplayName().getString());
            object3 = new ArrayList<ScoreboardEntry>(scoreboard.getScoreboardEntries(scoreboardObjective));
            object3.removeIf(ScoreboardEntry::hidden);
            object3.sort(Comparator.comparingInt(ScoreboardEntry::value).reversed().thenComparing(ScoreboardEntry::owner, String.CASE_INSENSITIVE_ORDER));
            object2 = new JsonArray();
            for (ScoreboardEntry scoreboardEntry : object3.subList(0, Math.min(15, object3.size()))) {
                object = scoreboard.getScoreHolderTeam(scoreboardEntry.owner());
                text = scoreboardEntry.display() != null ? scoreboardEntry.display() : Team.decorateName((AbstractTeam)object, Text.literal(scoreboardEntry.owner()));
                object2.add(text.getString());
            }
            jsonObject.add("scoreboard", (JsonElement)object2);
        }
        object3 = new JsonArray();
        for (ClientBossBar clientBossBar : FtMineDebug.GC.inGameHud.getBossBarHud().bossBars.values()) {
            object3.add(clientBossBar.getName().getString() + " (" + Math.round(clientBossBar.getPercent() * 100.0f) + "%)");
        }
        jsonObject.add("bossBars", (JsonElement)object3);
        object2 = FtMineDebug.GC.inGameHud.getPlayerListHud();
        jsonObject.addProperty("tabHeader", ((PlayerListHud)object2).header == null ? "" : ((PlayerListHud)object2).header.getString());
        jsonObject.addProperty("tabFooter", ((PlayerListHud)object2).footer == null ? "" : ((PlayerListHud)object2).footer.getString());
        long tracers = System.currentTimeMillis();
        object = jsonObject.toString().replaceAll("\\range", "#");
        if (!bl && ((String)object).equals(this.l1IIlIII11I11I) && tracers - this.llII1111lIl1lI < 60000L) {
            return;
        }
        this.l1IIlIII11I11I = object;
        this.llII1111lIl1lI = tracers;
        text = this.II1l11l111lI1IIlIIIlll.Il1111IIl1I1lll1I11IlI("world");
        jsonObject.entrySet().forEach(arg_0 -> FtMineDebug.l1I1IlllIlI((JsonObject)text, arg_0));
        this.II1l11l111lI1IIlIIIlll.lIIl1llIlI1I11Il1I1Illll((JsonObject)text);
    }

    @EventTarget
    public void onPlayerTick(PlayerTickEvent lIIlll1lII1lIl1IIII1II1I2) {
        long tracers;
        if (FtMineDebug.GC.player == null || FtMineDebug.GC.world == null) {
            return;
        }
        if (!this.II1l11l111lI1IIlIIIlll.isActive() && !this.Il1I111llI11IIIl1l11ll11lllll()) {
            return;
        }
        ++this.ticks;
        Vec3d vec3d = FtMineDebug.GC.player.getEntityPos();
        this.lllllIIll1Ill11l1111l1l11 = vec3d.x;
        this.I1Ill1Il1I1lIlIIIl11llI = vec3d.y;
        this.lII1IIIIllI1lIlIllllIIII1I = vec3d.z;
        this.lI1II11l1I();
        this.WardrobeItem();
        this.I1II11ll1lIlIlI();
        this.l11I111l1IlIlIlll();
        this.lllIII1IIII1lIlIIlIIIll1lIl1II();
        this.lI1I1l1IlIlIIIIlIIllIIII();
        this.lIl1I1llI11l1();
        if (this.ticks % 10 == 0) {
            this.II1l1lllIIlI11I1();
        }
        if (this.ticks % 20 == 0) {
            this.II111Il111I1lI();
        }
        if (this.ticks % 40 == 0) {
            this.CosmeticsConfig(false);
        }
        if ((tracers = this.lll1I11ll1lII1lllIIIll1Ill1) != 0L && System.currentTimeMillis() >= tracers) {
            this.lll1I11ll1lII1lllIIIll1Ill1 = 0L;
            this.I1lI1lI11I11l1111(this.lI1ll1ll);
        }
    }

    private void onPacket(JsonObject jsonObject, Map.Entry entry) {
    }

    public void lllI1IIllI1II1(String string, String string2) {
        Object object;
        BlockHitResult blockHitResult;
        if (!this.IIllll1Il1l1l111ll() || FtMineDebug.GC.player == null || FtMineDebug.GC.world == null) {
            I11IlIlI1II111IIIlIIlI1l.lI1Il1ll1l1l11III("FTMineDebug: \u0432\u043a\u043b\u044e\u0447\u0438 \u043c\u043e\u0434\u0443\u043b\u044c, \u0447\u0442\u043e\u0431\u044b \u0441\u0442\u0430\u0432\u0438\u0442\u044c \u043c\u0435\u0442\u043a\u0438");
            return;
        }
        JsonObject jsonObject = this.II1l11l111lI1IIlIIIlll.Il1111IIl1I1lll1I11IlI("mark");
        jsonObject.addProperty("label", string);
        if (!string2.isBlank()) {
            jsonObject.addProperty("note", string2);
        }
        jsonObject.addProperty("anarchy", (Number)this.IlI1lllII1IllIl11I1lIIIl());
        jsonObject.addProperty("dimension", FtMineDebug.GC.world.getRegistryKey().getValue().toString());
        jsonObject.add("pos", (JsonElement)I11l1l11ll1I1lIll1I1l11Il.I111IIll11l(FtMineDebug.GC.player.getEntityPos()));
        jsonObject.add("feet", (JsonElement)I11l1l11ll1I1lIll1I1l11Il.PlayerTickEndEvent(FtMineDebug.GC.player.getBlockPos()));
        BlockPos blockPos = null;
        Object object2 = FtMineDebug.GC.crosshairTarget;
        if (object2 instanceof BlockHitResult && (blockHitResult = (BlockHitResult)object2).getType() == HitResult.Type.BLOCK) {
            blockPos = blockHitResult.getBlockPos().toImmutable();
            jsonObject.add("look", (JsonElement)I11l1l11ll1I1lIll1I1l11Il.PlayerTickEndEvent(blockPos));
            jsonObject.addProperty("lookBlock", I11l1l11ll1I1lIll1I1l11Il.Illll1l1l1Il(FtMineDebug.GC.world.getBlockState(blockPos)));
            jsonObject.addProperty("lookFace", blockHitResult.getSide().asString());
        } else {
            object2 = FtMineDebug.GC.crosshairTarget;
            if (object2 instanceof EntityHitResult) {
                object = (EntityHitResult)object2;
                jsonObject.add("lookEntity", (JsonElement)this.l11IllI1I11(((EntityHitResult)object).getEntity()));
            }
        }
        blockHitResult = new JsonArray();
        object = FtMineDebug.GC.world.getOtherEntities(FtMineDebug.GC.player, FtMineDebug.GC.player.getBoundingBox().expand(6.0)).iterator();
        while (object.hasNext()) {
            object2 = (Entity)object.next();
            if (blockHitResult.size() >= 12) break;
            blockHitResult.add((JsonElement)this.l11IllI1I11((Entity)object2));
        }
        jsonObject.add("nearEntities", (JsonElement)blockHitResult);
        this.II1l11l111lI1IIlIIIlll.lIIl1llIlI1I11Il1I1Illll(jsonObject);
        Object object3 = object = blockPos != null ? blockPos : FtMineDebug.GC.player.getBlockPos();
        if (string.equals("corner1")) {
            this.ll1Il1I1I11IllI1lI1I1IIll1Il = object;
        } else if (string.equals("corner2")) {
            this.lIIlll1lI1IIIII = object;
        }
        I11IlIlI1II111IIIlIIlI1l.lI1Il1ll1l1l11III("FTMineDebug: \u043c\u0435\u0442\u043a\u0430 \u00ab" + string + "\u00bb \u2014 " + ((Vec3i)object).toShortString() + (this.ll1Il1I1I11IllI1lI1I1IIll1Il != null && this.lIIlll1lI1IIIII != null && string.startsWith("corner") ? " (\u0440\u0430\u043c\u043a\u0430 \u0448\u0430\u0445\u0442\u044b \u0437\u0430\u0434\u0430\u043d\u0430, .ftmine scan)" : ""));
    }

    static {
        __avt = FtMineDebug.__aetherealVaultGate();
        I111IIlIIIlll11Ill = new FtMineDebug();
        II1Il1II11ll1I1l1l1 = Set.of(Blocks.COAL_BLOCK, Blocks.IRON_BLOCK, Blocks.GOLD_BLOCK, Blocks.DIAMOND_BLOCK, Blocks.EMERALD_BLOCK, Blocks.LAPIS_BLOCK, Blocks.REDSTONE_BLOCK, Blocks.NETHERITE_BLOCK, Blocks.COPPER_BLOCK, Blocks.RAW_IRON_BLOCK, Blocks.RAW_GOLD_BLOCK, Blocks.RAW_COPPER_BLOCK, Blocks.QUARTZ_BLOCK, Blocks.AMETHYST_BLOCK, Blocks.BUDDING_AMETHYST, Blocks.GILDED_BLACKSTONE);
    }

    private void l1I1IIl111Il1l1l(Packet<?> packet) {
        if (packet instanceof CommandExecutionC2SPacket) {
            CommandExecutionC2SPacket commandExecutionC2SPacket = (CommandExecutionC2SPacket)packet;
            this.IlIIl1l1Ill1(commandExecutionC2SPacket.command());
        } else if (packet instanceof ChatCommandSignedC2SPacket) {
            ChatCommandSignedC2SPacket chatCommandSignedC2SPacket = (ChatCommandSignedC2SPacket)packet;
            this.IlIIl1l1Ill1(chatCommandSignedC2SPacket.command());
        } else if (packet instanceof ChatMessageC2SPacket) {
            ChatMessageC2SPacket chatMessageC2SPacket = (ChatMessageC2SPacket)packet;
            JsonObject jsonObject = this.II1l11l111lI1IIlIIIlll.Il1111IIl1I1lll1I11IlI("say");
            jsonObject.addProperty("text", chatMessageC2SPacket.chatMessage());
            this.II1l11l111lI1IIlIIIlll.lIIl1llIlI1I11Il1I1Illll(jsonObject);
        } else {
            if (FtMineDebug.GC.player == null || FtMineDebug.GC.world == null) {
                return;
            }
            if (packet instanceof PlayerActionC2SPacket) {
                PlayerActionC2SPacket playerActionC2SPacket = (PlayerActionC2SPacket)packet;
                this.l1I1IlllIlI(playerActionC2SPacket);
            } else if (packet instanceof PlayerInteractEntityC2SPacket) {
                PlayerInteractEntityC2SPacket playerInteractEntityC2SPacket = (PlayerInteractEntityC2SPacket)packet;
                this.l1I1IlllIlI(playerInteractEntityC2SPacket);
            } else if (packet instanceof PlayerInteractBlockC2SPacket) {
                PlayerInteractBlockC2SPacket playerInteractBlockC2SPacket = (PlayerInteractBlockC2SPacket)packet;
                BlockHitResult blockHitResult = playerInteractBlockC2SPacket.getBlockHitResult();
                JsonObject jsonObject = this.II1l11l111lI1IIlIIIlll.Il1111IIl1I1lll1I11IlI("interactBlock");
                jsonObject.add("pos", (JsonElement)I11l1l11ll1I1lIll1I1l11Il.PlayerTickEndEvent(blockHitResult.getBlockPos()));
                jsonObject.addProperty("face", blockHitResult.getSide().asString());
                jsonObject.addProperty("block", I11l1l11ll1I1lIll1I1l11Il.Illll1l1l1Il(FtMineDebug.GC.world.getBlockState(blockHitResult.getBlockPos())));
                jsonObject.addProperty("hand", playerInteractBlockC2SPacket.getHand().name());
                jsonObject.addProperty("held", I11l1l11ll1I1lIll1I1l11Il.IllllI1lIIIIl1I1lll111(FtMineDebug.GC.player.getStackInHand(playerInteractBlockC2SPacket.getHand())));
                this.II1l11l111lI1IIlIIIlll.lIIl1llIlI1I11Il1I1Illll(jsonObject);
            } else if (packet instanceof PlayerInteractItemC2SPacket) {
                PlayerInteractItemC2SPacket playerInteractItemC2SPacket = (PlayerInteractItemC2SPacket)packet;
                JsonObject jsonObject = this.II1l11l111lI1IIlIIIlll.Il1111IIl1I1lll1I11IlI("useItem");
                jsonObject.addProperty("hand", playerInteractItemC2SPacket.getHand().name());
                jsonObject.addProperty("held", I11l1l11ll1I1lIll1I1l11Il.IllllI1lIIIIl1I1lll111(FtMineDebug.GC.player.getStackInHand(playerInteractItemC2SPacket.getHand())));
                this.II1l11l111lI1IIlIIIlll.lIIl1llIlI1I11Il1I1Illll(jsonObject);
            } else if (packet instanceof ClickSlotC2SPacket) {
                ClickSlotC2SPacket clickSlotC2SPacket = (ClickSlotC2SPacket)packet;
                this.II1Il11l111II11IIl(clickSlotC2SPacket);
            } else if (packet instanceof CloseHandledScreenC2SPacket) {
                CloseHandledScreenC2SPacket closeHandledScreenC2SPacket = (CloseHandledScreenC2SPacket)packet;
                JsonObject jsonObject = this.II1l11l111lI1IIlIIIlll.Il1111IIl1I1lll1I11IlI("close");
                jsonObject.addProperty("syncId", (Number)closeHandledScreenC2SPacket.getSyncId());
                this.II1l11l111lI1IIlIIIlll.lIIl1llIlI1I11Il1I1Illll(jsonObject);
            }
        }
    }

    private static /* synthetic */ void II1Il11l111II11IIl(JsonArray jsonArray, AbstractClientPlayerEntity abstractClientPlayerEntity) {
        JsonObject jsonObject = new JsonObject();
        jsonObject.addProperty("name", abstractClientPlayerEntity.getName().getString());
        jsonObject.add("pos", (JsonElement)I11l1l11ll1I1lIll1I1l11Il.I111IIll11l(abstractClientPlayerEntity.getEntityPos()));
        jsonObject.addProperty("held", I11l1l11ll1I1lIll1I1l11Il.IllllI1lIIIIl1I1lll111(abstractClientPlayerEntity.getMainHandStack()));
        jsonArray.add((JsonElement)jsonObject);
    }

    private void I1lI1lI11I11l1111(String string2) {
        BlockState blockState;
        Object object;
        Object object2;
        int n2;
        int n3;
        int n4;
        int n5;
        int n6;
        int n7;
        if (FtMineDebug.GC.player == null || FtMineDebug.GC.world == null) {
            return;
        }
        boolean bl = this.ll1Il1I1I11IllI1lI1I1IIll1Il != null && this.lIIlll1lI1IIIII != null;
        BlockPos blockPos = FtMineDebug.GC.player.getBlockPos();
        int n8 = (int)this.scanRadius.IlIIl1IIl1IlI1IIl1Il1();
        if (bl) {
            n7 = Math.min(this.ll1Il1I1I11IllI1lI1I1IIll1Il.getX(), this.lIIlll1lI1IIIII.getX());
            n6 = Math.max(this.ll1Il1I1I11IllI1lI1I1IIll1Il.getX(), this.lIIlll1lI1IIIII.getX());
            n5 = Math.min(this.ll1Il1I1I11IllI1lI1I1IIll1Il.getY(), this.lIIlll1lI1IIIII.getY());
            n4 = Math.max(this.ll1Il1I1I11IllI1lI1I1IIll1Il.getY(), this.lIIlll1lI1IIIII.getY());
            n3 = Math.min(this.ll1Il1I1I11IllI1lI1I1IIll1Il.getZ(), this.lIIlll1lI1IIIII.getZ());
            n2 = Math.max(this.ll1Il1I1I11IllI1lI1I1IIll1Il.getZ(), this.lIIlll1lI1IIIII.getZ());
        } else {
            n7 = blockPos.getX() - n8;
            n6 = blockPos.getX() + n8;
            n5 = blockPos.getY() - n8;
            n4 = blockPos.getY() + n8 / 2;
            n3 = blockPos.getZ() - n8;
            n2 = blockPos.getZ() + n8;
        }
        n5 = Math.max(n5, FtMineDebug.GC.world.getBottomY());
        n4 = Math.min(n4, FtMineDebug.GC.world.getTopYInclusive());
        long tracers = (long)(n6 - n7 + 1) * (long)(n4 - n5 + 1) * (long)(n2 - n3 + 1);
        if (tracers <= 0L || tracers > 600000L) {
            I11IlIlI1II111IIIlIIlI1l.lI1Il1ll1l1l11III("FTMineDebug: \u0440\u0430\u043c\u043a\u0430 \u0441\u043a\u0430\u043d\u0430 \u0441\u043b\u0438\u0448\u043a\u043e\u043c \u0431\u043e\u043b\u044c\u0448\u0430\u044f (" + tracers + " \u0431\u043b\u043e\u043a\u043e\u0432)");
            return;
        }
        boolean bl2 = bl && tracers <= 300000L;
        TreeMap<String, Integer> treeMap = new TreeMap<String, Integer>();
        TreeMap<String, Integer> treeMap2 = new TreeMap<String, Integer>();
        JsonArray jsonArray = new JsonArray();
        TreeMap<Integer, int[]> treeMap3 = new TreeMap<Integer, int[]>();
        LinkedHashMap<String, Integer> linkedHashMap = new LinkedHashMap<String, Integer>();
        StringBuilder stringBuilder = bl2 ? new StringBuilder() : null;
        int n9 = -1;
        int n10 = 0;
        int n11 = 0;
        BlockPos.Mutable mutable = new BlockPos.Mutable();
        for (int i = n5; i <= n4; ++i) {
            object2 = treeMap3.computeIfAbsent(i, n -> new int[3]);
            for (int j = n3; j <= n2; ++j) {
                for (int k = n7; k <= n6; ++k) {
                    mutable.set(k, i, j);
                    if (!FtMineDebug.GC.world.isChunkLoaded(mutable)) {
                        ++n11;
                        object = "?";
                    } else {
                        blockState = FtMineDebug.GC.world.getBlockState(mutable);
                        object = I11l1l11ll1I1lIll1I1l11Il.Illll1l1l1Il(blockState);
                        treeMap.merge((String)object, 1, Integer::sum);
                        if (blockState.isAir()) {
                            object2[0] = object2[0] + 1;
                        } else {
                            object2[1] = object2[1] + 1;
                        }
                        if (FtMineDebug.I1lIIII1III1lIlIl1l(blockState.getBlock())) {
                            object2[2] = object2[2] + 1;
                            treeMap2.merge((String)object, 1, Integer::sum);
                            if (jsonArray.size() < 4000) {
                                JsonArray jsonArray2 = I11l1l11ll1I1lIll1I1l11Il.PlayerTickEndEvent(mutable);
                                jsonArray2.add((String)object);
                                jsonArray.add((JsonElement)jsonArray2);
                            }
                        }
                    }
                    if (stringBuilder == null) continue;
                    int n12 = linkedHashMap.computeIfAbsent((String)object, string -> linkedHashMap.size());
                    if (n12 == n9) {
                        ++n10;
                        continue;
                    }
                    FtMineDebug.II1Il11l111II11IIl(stringBuilder, n9, n10);
                    n9 = n12;
                    n10 = 1;
                }
            }
        }
        if (stringBuilder != null) {
            FtMineDebug.II1Il11l111II11IIl(stringBuilder, n9, n10);
        }
        JsonObject jsonObject = this.II1l11l111lI1IIlIIIlll.Il1111IIl1I1lll1I11IlI("scan");
        jsonObject.addProperty("reason", string2);
        jsonObject.addProperty("anarchy", (Number)this.IlI1lllII1IllIl11I1lIIIl());
        jsonObject.addProperty("boxed", Boolean.valueOf(bl));
        jsonObject.add("min", (JsonElement)I11l1l11ll1I1lIll1I1l11Il.PlayerTickEndEvent(new BlockPos(n7, n5, n3)));
        jsonObject.add("max", (JsonElement)I11l1l11ll1I1lIll1I1l11Il.PlayerTickEndEvent(new BlockPos(n6, n4, n2)));
        jsonObject.add("playerPos", (JsonElement)I11l1l11ll1I1lIll1I1l11Il.I111IIll11l(FtMineDebug.GC.player.getEntityPos()));
        jsonObject.addProperty("unloaded", (Number)n11);
        jsonObject.add("counts", (JsonElement)FtMineDebug.I1lIIII1III1lIlIl1l(treeMap));
        jsonObject.add("valuableCounts", (JsonElement)FtMineDebug.I1lIIII1III1lIlIl1l(treeMap2));
        jsonObject.add("valuables", (JsonElement)jsonArray);
        object2 = new JsonObject();
        for (Map.Entry entry : treeMap3.entrySet()) {
            object = (int[])entry.getValue();
            if (object[1] == false && object[2] == false) continue;
            blockState = new JsonArray();
            blockState.add((int)object[0]);
            blockState.add((int)object[1]);
            blockState.add((int)object[2]);
            object2.add(String.valueOf(entry.getKey()), (JsonElement)blockState);
        }
        jsonObject.add("layers", (JsonElement)object2);
        if (stringBuilder != null) {
            JsonArray jsonArray3 = new JsonArray();
            linkedHashMap.keySet().forEach(arg_0 -> ((JsonArray)jsonArray3).add(arg_0));
            jsonObject.add("palette", (JsonElement)jsonArray3);
            jsonObject.addProperty("order", "y,z,x");
            jsonObject.addProperty("rle", stringBuilder.toString());
        }
        this.II1l11l111lI1IIlIIIlll.lIIl1llIlI1I11Il1I1Illll(jsonObject);
        int n13 = treeMap2.values().stream().mapToInt(Integer::intValue).sum();
        if (string2.equals("manual")) {
            I11IlIlI1II111IIIlIIlI1l.lI1Il1ll1l1l11III("FTMineDebug: \u0441\u043a\u0430\u043d " + tracers + " \u0431\u043b\u043e\u043a\u043e\u0432, \u0446\u0435\u043d\u043d\u044b\u0445 " + n13 + (bl2 ? ", \u0440\u0430\u043c\u043a\u0430 \u0432\u044b\u0433\u0440\u0443\u0436\u0435\u043d\u0430 \u0446\u0435\u043b\u0438\u043a\u043e\u043c" : ""));
        }
    }

    public void IllIIllIIl1llI() {
        if (!this.IIllll1Il1l1l111ll()) {
            I11IlIlI1II111IIIlIIlI1l.lI1Il1ll1l1l11III("FTMineDebug: \u0437\u0430\u043f\u0438\u0441\u044c \u043d\u0435 \u0438\u0434\u0451\u0442");
            return;
        }
        I11IlIlI1II111IIIlIIlI1l.lI1Il1ll1l1l11III("FTMineDebug: " + this.II1l11l111lI1IIlIIIlll.getFile().getName() + " | " + this.II1l11l111lI1IIlIIIlll.llIII1IIllIl() / 1000L + " \u0441 | \u043b\u043e\u043c\u0430\u043d\u0438\u0439 " + this.II1lI11llllI1I11IlI1I + " | \u043f\u0440\u043e\u0447\u043d\u043e\u0441\u0442\u0438 \u0443\u0448\u043b\u043e " + this.I1Il1I111l11 + " | \u0440\u0430\u043c\u043a\u0430 " + (String)(this.ll1Il1I1I11IllI1lI1I1IIll1Il != null && this.lIIlll1lI1IIIII != null ? this.ll1Il1I1I11IllI1lI1I1IIll1Il.toShortString() + " \u2192 " + this.lIIlll1lI1IIIII.toShortString() : "\u043d\u0435\u0442"));
    }

    private static boolean I1lIIII1III1lIlIl1l(Block block) {
        if (block == Blocks.CLAY) {
            return false;
        }
        if (IIl1III1I1IlllI1IlIllII1l1lIll.I1lIIII1III1lIlIl1l(block) || II1Il1II11ll1I1l1l1.contains(block)) {
            return true;
        }
        return I11l1l11ll1I1lIll1I1l11Il.MojangApi(block).endsWith("_ore");
    }

    private void lllIII1IIII1lIlIIlIIIll1lIl1II() {
        boolean bl = FtMineDebug.GC.player.isClimbing();
        if (bl == this.IlI1IlIlllI) {
            return;
        }
        this.IlI1IlIlllI = bl;
        BlockPos blockPos = FtMineDebug.GC.player.getBlockPos();
        JsonObject jsonObject = this.II1l11l111lI1IIlIIIlll.Il1111IIl1I1lll1I11IlI("climb");
        jsonObject.addProperty("on", Boolean.valueOf(bl));
        jsonObject.add("pos", (JsonElement)I11l1l11ll1I1lIll1I1l11Il.I111IIll11l(FtMineDebug.GC.player.getEntityPos()));
        jsonObject.addProperty("block", I11l1l11ll1I1lIll1I1l11Il.Illll1l1l1Il(FtMineDebug.GC.world.getBlockState(blockPos)));
        this.II1l11l111lI1IIlIIIlll.lIIl1llIlI1I11Il1I1Illll(jsonObject);
    }

    private JsonObject l11IllI1I11(Entity entity) {
        JsonObject jsonObject = new JsonObject();
        jsonObject.addProperty("id", (Number)entity.getId());
        jsonObject.addProperty("type", Registries.ENTITY_TYPE.getId(entity.getType()).getPath());
        jsonObject.addProperty("name", entity.getName().getString());
        if (entity.hasCustomName() && entity.getCustomName() != null) {
            jsonObject.addProperty("customName", entity.getCustomName().getString());
        }
        jsonObject.add("pos", (JsonElement)I11l1l11ll1I1lIll1I1l11Il.I111IIll11l(entity.getEntityPos()));
        jsonObject.addProperty("dist", (Number)I11l1l11ll1I1lIll1I1l11Il.round(entity.distanceTo(FtMineDebug.GC.player)));
        if (entity instanceof DisplayEntity.TextDisplayEntity) {
            jsonObject.addProperty("text", FtMineDebug.l1IIIIl1lII1IlIIIll1(entity));
        }
        return jsonObject;
    }

    @Override
    public void onEnable() {
        if (__avt == 23070) {
            super.onEnable();
            if (FtMineDebug.GC.player != null && FtMineDebug.GC.world != null) {
                this.Il1I111llI11IIIl1l11ll11lllll();
            }
            return;
        }
        throw new IllegalStateException();
    }

    private void I1lIl1llIIllI1llI1l(String string) {
        JsonObject jsonObject = this.II1l11l111lI1IIlIIIlll.Il1111IIl1I1lll1I11IlI(string);
        JsonArray jsonArray = new JsonArray();
        PlayerInventory playerInventory = FtMineDebug.GC.player.getInventory();
        for (int i = 0; i < playerInventory.size(); ++i) {
            ItemStack itemStack = playerInventory.getStack(i);
            if (itemStack.isEmpty()) continue;
            jsonArray.add((JsonElement)I11l1l11ll1I1lIll1I1l11Il.II1Il11l111II11IIl(i, itemStack));
        }
        jsonObject.add("items", (JsonElement)jsonArray);
        jsonObject.addProperty("free", (Number)this.II111l11IlIlII111Il());
        this.II1l11l111lI1IIlIIIlll.lIIl1llIlI1I11Il1I1Illll(jsonObject);
    }

    private void Ill1Il1llI1IIl1IIl() {
        if (!this.II1l11l111lI1IIlIIIlll.isActive()) {
            return;
        }
        if (FtMineDebug.GC.player != null) {
            this.I1lIl1llIIllI1llI1l("inventoryEnd");
        }
        JsonObject jsonObject = this.II1l11l111lI1IIlIIIlll.Il1111IIl1I1lll1I11IlI("summary");
        jsonObject.addProperty("digs", (Number)this.II1lI11llllI1I11IlI1I);
        jsonObject.addProperty("durabilityUsed", (Number)this.I1Il1I111l11);
        jsonObject.add("brokenByBlock", (JsonElement)FtMineDebug.I1lIIII1III1lIlIl1l(this.Il1IIIIl1l1));
        jsonObject.add("gainedByItem", (JsonElement)FtMineDebug.I1lIIII1III1lIlIl1l(this.lIlllllIlllII1II111ll1llII1lI1));
        jsonObject.add("removedInScreen", (JsonElement)FtMineDebug.I1lIIII1III1lIlIl1l(this.IIIll1llll1l1I1IIl1I1lllIlI));
        jsonObject.add("drillShapes", (JsonElement)FtMineDebug.I1lIIII1III1lIlIl1l(this.I1llIlIll11ll1l1l1ll11));
        jsonObject.add("events", (JsonElement)FtMineDebug.I1lIIII1III1lIlIl1l(this.II1l11l111lI1IIlIIIlll.IIIlII1I1lIll1II11l1I1I1l()));
        this.II1l11l111lI1IIlIIIlll.lIIl1llIlI1I11Il1I1Illll(jsonObject);
        File file = this.II1l11l111lI1IIlIIIlll.getFile();
        this.II1l11l111lI1IIlIIIlll.stop();
        I11IlIlI1II111IIIlIIlI1l.lI1Il1ll1l1l11III("FTMineDebug: \u0437\u0430\u043f\u0438\u0441\u044c \u0441\u043e\u0445\u0440\u0430\u043d\u0435\u043d\u0430 \u2014 " + file.getPath());
    }

    private void I1II11ll1lIlIlI() {
        String string;
        int n = FtMineDebug.GC.player.getInventory().getSelectedSlot();
        ItemStack itemStack = FtMineDebug.GC.player.getMainHandStack();
        String string2 = string = itemStack.isEmpty() ? "" : I11l1l11ll1I1lIll1I1l11Il.llI11Il1II1ll1I1IIIII11(itemStack) + "|" + itemStack.getName().getString() + "|" + itemStack.getEnchantments().getSize();
        if (n == this.lastSelected && string.equals(this.ll1lllI111lI111l1l1IllI)) {
            return;
        }
        this.lastSelected = n;
        this.ll1lllI111lI111l1l1IllI = string;
        JsonObject jsonObject = this.II1l11l111lI1IIlIIIlll.Il1111IIl1I1lll1I11IlI("held");
        jsonObject.addProperty("slot", (Number)n);
        if (!itemStack.isEmpty()) {
            jsonObject.add("item", (JsonElement)I11l1l11ll1I1lIll1I1l11Il.II1Il11l111II11IIl(n, itemStack));
            jsonObject.addProperty("pickaxe", Boolean.valueOf(II1IlllIIl11l.PacketEvent(itemStack)));
        }
        this.II1l11l111lI1IIlIIIlll.lIIl1llIlI1I11Il1I1Illll(jsonObject);
    }

    private void openFolder() {
        File file = I11l1l11ll1I1lIll1I1l11Il.l1l111I1ll11II1l1ll();
        try {
            Files.createDirectories(file.toPath(), new FileAttribute[0]);
            new ProcessBuilder("explorer.exe", file.getAbsolutePath()).start();
        }
        catch (IOException iOException) {
            // empty catch block
        }
    }

    private void II1Il11l111II11IIl(ClickSlotC2SPacket clickSlotC2SPacket) {
        JsonObject jsonObject = this.II1l11l111lI1IIlIIIlll.Il1111IIl1I1lll1I11IlI("click");
        jsonObject.addProperty("syncId", (Number)clickSlotC2SPacket.syncId());
        jsonObject.addProperty("slot", (Number)clickSlotC2SPacket.slot());
        jsonObject.addProperty("button", (Number)clickSlotC2SPacket.button());
        jsonObject.addProperty("action", clickSlotC2SPacket.actionType().name());
        short s = clickSlotC2SPacket.slot();
        ScreenHandler screenHandler = FtMineDebug.GC.player.currentScreenHandler;
        if (clickSlotC2SPacket.syncId() == this.I11III1l && s >= 0 && s < this.IIII111IllI1I11.size() && !this.IIII111IllI1I11.get(s).isEmpty()) {
            jsonObject.add("item", (JsonElement)I11l1l11ll1I1lIll1I1l11Il.II1Il11l111II11IIl(s, this.IIII111IllI1I11.get(s)));
        } else if (s >= 0 && s < screenHandler.slots.size() && !screenHandler.getSlot(s).getStack().isEmpty()) {
            jsonObject.addProperty("item", I11l1l11ll1I1lIll1I1l11Il.IllllI1lIIIIl1I1lll111(screenHandler.getSlot(s).getStack()));
        }
        if (FtMineDebug.GC.currentScreen != null) {
            jsonObject.addProperty("screen", FtMineDebug.GC.currentScreen.getTitle().getString());
        }
        this.II1l11l111lI1IIlIIIlll.lIIl1llIlI1I11Il1I1Illll(jsonObject);
    }

    private static int lllll1l1IlIIIIIIIlIlII11(float f) {
        if (f <= 0.0f) {
            return -1;
        }
        return f >= 1.0f ? 0 : MathHelper.ceil(1.0f / f);
    }

    public void I11111I1ll1Il1IIII11I1lIll() {
        if (!this.IIllll1Il1l1l111ll() || FtMineDebug.GC.player == null) {
            I11IlIlI1II111IIIlIIlI1l.lI1Il1ll1l1l11III("FTMineDebug: \u0432\u043a\u043b\u044e\u0447\u0438 \u043c\u043e\u0434\u0443\u043b\u044c, \u0447\u0442\u043e\u0431\u044b \u0441\u043a\u0430\u043d\u0438\u0440\u043e\u0432\u0430\u0442\u044c");
            return;
        }
        this.I1lI1lI11I11l1111("manual");
    }

    private String I111IIllIl1Il11IlllIIl11ll1() {
        try {
            return org.zenith.II1Il11l111II11IIl.l1I1IlllIlI().lI1IlIl1I11II111l11l().IllIl11lIIll1111111II1l11l1I();
        }
        catch (Exception exception) {
            return "";
        }
    }

    public int II1Il11l111II11IIl() {
        return 0;
    }

    private void II1Il11l111II11IIl(int n, ItemStack itemStack, ItemStack itemStack2) {
        int n2 = itemStack2.getDamage() - itemStack.getDamage();
        if (n2 > 0) {
            this.I1Il1I111l11 += n2;
        }
        JsonObject jsonObject = this.II1l11l111lI1IIlIIIlll.Il1111IIl1I1lll1I11IlI("durability");
        jsonObject.addProperty("slot", (Number)n);
        jsonObject.addProperty("item", I11l1l11ll1I1lIll1I1l11Il.llI11Il1II1ll1I1IIIII11(itemStack2));
        jsonObject.addProperty("before", (Number)(itemStack.getMaxDamage() - itemStack.getDamage()));
        jsonObject.addProperty("after", (Number)(itemStack2.getMaxDamage() - itemStack2.getDamage()));
        jsonObject.addProperty("max", (Number)itemStack2.getMaxDamage());
        jsonObject.addProperty("used", (Number)n2);
        jsonObject.addProperty("digsSince", (Number)this.I11lIlI1ll);
        jsonObject.addProperty("brokenSince", (Number)this.l111I1l1lllI1Il1lIlIl);
        this.II1l11l111lI1IIlIIIlll.lIIl1llIlI1I11Il1I1Illll(jsonObject);
        this.I11lIlI1ll = 0;
        this.l111I1l1lllI1Il1lIlIl = 0;
    }

    private void lIl1I1llI11l1() {
        if (this.lIIll11lI11 == null) {
            return;
        }
        if (!this.lIIll11lI11.stopped) {
            FtMineDebug.GC.player.networkHandler.sendPacket(new HandSwingC2SPacket(Hand.MAIN_HAND));
            if (this.ticks < this.lIIll11lI11.lIlII1IIlIl1II1) {
                return;
            }
            BlockPos blockPos = this.lIIll11lI11.ll1II1II1Ill;
            Direction direction = this.lIIll11lI11.I1IllIlI1IlIlI;
            FtMineDebug.GC.interactionManager.sendSequencedPacket(FtMineDebug.GC.world, n -> new PlayerActionC2SPacket(PlayerActionC2SPacket.Action.STOP_DESTROY_BLOCK, blockPos, direction, n));
            this.lIIll11lI11.stopped = true;
            this.lIIll11lI11.llI1IIIIIIl1lI1III = System.currentTimeMillis();
            return;
        }
        if (System.currentTimeMillis() - this.lIIll11lI11.llI1IIIIIIl1lI1III < 1500L) {
            return;
        }
        BlockState blockState = FtMineDebug.GC.world.getBlockState(this.lIIll11lI11.ll1II1II1Ill);
        JsonObject jsonObject = this.II1l11l111lI1IIlIIIlll.Il1111IIl1I1lll1I11IlI("probeResult");
        jsonObject.add("target", (JsonElement)I11l1l11ll1I1lIll1I1l11Il.PlayerTickEndEvent(this.lIIll11lI11.ll1II1II1Ill));
        jsonObject.addProperty("broken", Boolean.valueOf(blockState.isAir()));
        jsonObject.addProperty("blockNow", I11l1l11ll1I1lIll1I1l11Il.Illll1l1l1Il(blockState));
        this.II1l11l111lI1IIlIIIlll.lIIl1llIlI1I11Il1I1Illll(jsonObject);
        I11IlIlI1II111IIIlIIlI1l.lI1Il1ll1l1l11III("FTMineDebug: \u043f\u0440\u043e\u0431\u0430 \u2014 " + (String)(blockState.isAir() ? "\u0441\u0435\u0440\u0432\u0435\u0440 \u0421\u041b\u041e\u041c\u0410\u041b \u0431\u043b\u043e\u043a \u0441\u043a\u0432\u043e\u0437\u044c \u0441\u0442\u0435\u043d\u0443" : "\u0431\u043b\u043e\u043a \u043e\u0441\u0442\u0430\u043b\u0441\u044f (" + I11l1l11ll1I1lIll1I1l11Il.Illll1l1l1Il(blockState) + ")"));
        this.lIIll11lI11 = null;
    }

    private void l1I1IlllIlI(PlayerActionC2SPacket playerActionC2SPacket) {
        long tracers = System.currentTimeMillis();
        BlockPos blockPos = playerActionC2SPacket.getPos();
        JsonObject jsonObject = this.II1l11l111lI1IIlIIIlll.Il1111IIl1I1lll1I11IlI("dig");
        switch (playerActionC2SPacket.getAction()) {
            case START_DESTROY_BLOCK: {
                BlockHitResult blockHitResult;
                BlockState blockState = FtMineDebug.GC.world.getBlockState(blockPos);
                this.lII1lIllll1lI = blockPos.toImmutable();
                this.III1l1l11I1IIl1I1l111 = playerActionC2SPacket.getDirection();
                this.I1IIlII111IlIlIlIllI11Ill11 = I11l1l11ll1I1lIll1I1l11Il.Illll1l1l1Il(blockState);
                this.l1I1I11lI1 = tracers;
                this.IIIll1II1lI1lI1Illl1I1 = 0L;
                this.IIIl1l11l1l1lllIIlllll1 = blockState.calcBlockBreakingDelta(FtMineDebug.GC.player, FtMineDebug.GC.world, blockPos);
                jsonObject.addProperty("action", "start");
                jsonObject.addProperty("block", this.I1IIlII111IlIlIlIllI11Ill11);
                jsonObject.addProperty("delta", (Number)Float.valueOf(this.IIIl1l11l1l1lllIIlllll1));
                jsonObject.addProperty("predictedTicks", (Number)FtMineDebug.lllll1l1IlIIIIIIIlIlII11(this.IIIl1l11l1l1lllIIlllll1));
                Vec3d vec3d = FtMineDebug.GC.player.getEyePos();
                jsonObject.addProperty("eyeDist", (Number)I11l1l11ll1I1lIll1I1l11Il.round(Math.sqrt(IIl1III1I1IlllI1IlIllII1l1lIll.l1lll11l1l(vec3d, blockPos))));
                HitResult hitResult = FtMineDebug.GC.crosshairTarget;
                jsonObject.addProperty("crosshair", Boolean.valueOf(hitResult instanceof BlockHitResult && (blockHitResult = (BlockHitResult)hitResult).getType() == HitResult.Type.BLOCK && blockHitResult.getBlockPos().equals(blockPos)));
                jsonObject.addProperty("visible", Boolean.valueOf(IIl1III1I1IlllI1IlIllII1l1lIll.II1Il11l111II11IIl(blockPos, FtMineDebug.GC.player.getBlockInteractionRange() + 1.0, vec3d) != null));
                jsonObject.addProperty("held", I11l1l11ll1I1lIll1I1l11Il.IllllI1lIIIIl1I1lll111(FtMineDebug.GC.player.getMainHandStack()));
                jsonObject.addProperty("ground", Boolean.valueOf(FtMineDebug.GC.player.isOnGround()));
                if (this.lIIll11lI11 == null) break;
                jsonObject.addProperty("probe", Boolean.valueOf(true));
                break;
            }
            case STOP_DESTROY_BLOCK: {
                jsonObject.addProperty("action", "stop");
                if (!blockPos.equals(this.lII1lIllll1lI)) break;
                this.IIIll1II1lI1lI1Illl1I1 = tracers;
                jsonObject.addProperty("sinceStartMs", (Number)(tracers - this.l1I1I11lI1));
                break;
            }
            case ABORT_DESTROY_BLOCK: {
                jsonObject.addProperty("action", "abort");
                if (!blockPos.equals(this.lII1lIllll1lI)) break;
                jsonObject.addProperty("sinceStartMs", (Number)(tracers - this.l1I1I11lI1));
                break;
            }
            default: {
                JsonObject jsonObject2 = this.II1l11l111lI1IIlIIIlll.Il1111IIl1I1lll1I11IlI("action");
                jsonObject2.addProperty("action", playerActionC2SPacket.getAction().name());
                this.II1l11l111lI1IIlIIIlll.lIIl1llIlI1I11Il1I1Illll(jsonObject2);
                return;
            }
        }
        jsonObject.add("pos", (JsonElement)I11l1l11ll1I1lIll1I1l11Il.PlayerTickEndEvent(blockPos));
        jsonObject.addProperty("face", playerActionC2SPacket.getDirection().asString());
        this.II1l11l111lI1IIlIIIlll.lIIl1llIlI1I11Il1I1Illll(jsonObject);
    }

    @EventTarget
    public void IllI1l1l1(IlllI1llllII1II111IlI illlI1llllII1II111IlI) {
        if (!this.II1l11l111lI1IIlIIIlll.isActive() || FtMineDebug.GC.player == null || illlI1llllII1II111IlI.II1111lII1llllIl111Il1111() == illlI1llllII1II111IlI.lIlll1lIIIlI11lI1IlllllIlII()) {
            return;
        }
        double range = this.blockRadius.IlIIl1IIl1IlI1IIl1Il1();
        if (illlI1llllII1II111IlI.l1II1lIIl1ll1l().getSquaredDistance(FtMineDebug.GC.player.getBlockPos()) > range * range) {
            return;
        }
        this.Il1Illlll1.add(new II1Il11l111II11IIl(illlI1llllII1II111IlI.l1II1lIIl1ll1l().toImmutable(), illlI1llllII1II111IlI.lIlll1lIIIlI11lI1IlllllIlII(), illlI1llllII1II111IlI.II1111lII1llllIl111Il1111()));
    }

    private int II111l11IlIlII111Il() {
        PlayerInventory playerInventory = FtMineDebug.GC.player.getInventory();
        int n = 0;
        for (int i = 0; i < 36; ++i) {
            if (!playerInventory.getStack(i).isEmpty()) continue;
            ++n;
        }
        return n;
    }

    private void lI1I1l1IlIlIIIIlIIllIIII() {
        int n;
        ScreenHandler screenHandler = FtMineDebug.GC.player.currentScreenHandler;
        if (!(FtMineDebug.GC.currentScreen instanceof HandledScreen) || screenHandler == FtMineDebug.GC.player.playerScreenHandler) {
            this.I11III1l = -1;
            this.IIII111IllI1I11.clear();
            return;
        }
        int n2 = Math.max(0, screenHandler.slots.size() - 36);
        boolean bl = screenHandler.syncId != this.I11III1l || this.IIII111IllI1I11.size() != n2;
        for (n = 0; !bl && n < n2; ++n) {
            bl = !ItemStack.areEqual(this.IIII111IllI1I11.get(n), screenHandler.getSlot(n).getStack());
        }
        if (bl) {
            this.I11III1l = screenHandler.syncId;
            this.IIII111IllI1I11.clear();
            for (n = 0; n < n2; ++n) {
                this.IIII111IllI1I11.add(screenHandler.getSlot(n).getStack().copy());
            }
            this.lIIlIlII1l1 = 0;
            this.IlIIl11l1 = false;
            return;
        }
        if (this.IlIIl11l1 || ++this.lIIlIlII1l1 < 5) {
            return;
        }
        this.IlIIl11l1 = true;
        JsonObject jsonObject = this.II1l11l111lI1IIlIIIlll.Il1111IIl1I1lll1I11IlI("screen");
        jsonObject.addProperty("syncId", (Number)screenHandler.syncId);
        jsonObject.addProperty("title", FtMineDebug.GC.currentScreen.getTitle().getString());
        jsonObject.addProperty("slots", (Number)n2);
        JsonArray jsonArray = new JsonArray();
        for (int i = 0; i < this.IIII111IllI1I11.size(); ++i) {
            if (this.IIII111IllI1I11.get(i).isEmpty()) continue;
            jsonArray.add((JsonElement)I11l1l11ll1I1lIll1I1l11Il.II1Il11l111II11IIl(i, this.IIII111IllI1I11.get(i)));
        }
        jsonObject.add("items", (JsonElement)jsonArray);
        this.II1l11l111lI1IIlIIIlll.lIIl1llIlI1I11Il1I1Illll(jsonObject);
    }

    private void l11II1IIl1IIlIll1IIl(Packet<?> packet) {
        long tracers = System.currentTimeMillis();
        if (packet instanceof GameMessageS2CPacket) {
            GameMessageS2CPacket gameMessageS2CPacket = (GameMessageS2CPacket)packet;
            JsonObject jsonObject = this.II1l11l111lI1IIlIIIlll.Il1111IIl1I1lll1I11IlI(gameMessageS2CPacket.overlay() ? "actionbar" : "chat");
            jsonObject.addProperty("text", gameMessageS2CPacket.content().getString());
            this.II1Il11l111II11IIl(jsonObject, tracers);
            this.II1l11l111lI1IIlIIIlll.lIIl1llIlI1I11Il1I1Illll(jsonObject);
        } else if (packet instanceof TitleS2CPacket) {
            TitleS2CPacket titleS2CPacket = (TitleS2CPacket)packet;
            JsonObject jsonObject = this.II1l11l111lI1IIlIIIlll.Il1111IIl1I1lll1I11IlI("title");
            jsonObject.addProperty("text", titleS2CPacket.text().getString());
            this.II1Il11l111II11IIl(jsonObject, tracers);
            this.II1l11l111lI1IIlIIIlll.lIIl1llIlI1I11Il1I1Illll(jsonObject);
        } else if (packet instanceof SubtitleS2CPacket) {
            SubtitleS2CPacket subtitleS2CPacket = (SubtitleS2CPacket)packet;
            JsonObject jsonObject = this.II1l11l111lI1IIlIIIlll.Il1111IIl1I1lll1I11IlI("subtitle");
            jsonObject.addProperty("text", subtitleS2CPacket.text().getString());
            this.II1Il11l111II11IIl(jsonObject, tracers);
            this.II1l11l111lI1IIlIIIlll.lIIl1llIlI1I11Il1I1Illll(jsonObject);
        } else if (packet instanceof OpenScreenS2CPacket) {
            OpenScreenS2CPacket openScreenS2CPacket = (OpenScreenS2CPacket)packet;
            JsonObject jsonObject = this.II1l11l111lI1IIlIIIlll.Il1111IIl1I1lll1I11IlI("open");
            jsonObject.addProperty("syncId", (Number)openScreenS2CPacket.getSyncId());
            jsonObject.addProperty("title", openScreenS2CPacket.getName().getString());
            Identifier identifier = Registries.SCREEN_HANDLER.getId(openScreenS2CPacket.getScreenHandlerType());
            jsonObject.addProperty("screenType", identifier == null ? "" : identifier.toString());
            this.II1l11l111lI1IIlIIIlll.lIIl1llIlI1I11Il1I1Illll(jsonObject);
        } else if (packet instanceof CloseScreenS2CPacket) {
            CloseScreenS2CPacket closeScreenS2CPacket = (CloseScreenS2CPacket)packet;
            JsonObject jsonObject = this.II1l11l111lI1IIlIIIlll.Il1111IIl1I1lll1I11IlI("serverClose");
            jsonObject.addProperty("syncId", (Number)closeScreenS2CPacket.getSyncId());
            this.II1l11l111lI1IIlIIIlll.lIIl1llIlI1I11Il1I1Illll(jsonObject);
        } else if (packet instanceof PlayerPositionLookS2CPacket) {
            PlayerPositionLookS2CPacket playerPositionLookS2CPacket = (PlayerPositionLookS2CPacket)packet;
            this.II1Il11l111II11IIl(playerPositionLookS2CPacket, tracers);
        } else if (packet instanceof GameJoinS2CPacket) {
            GameJoinS2CPacket gameJoinS2CPacket = (GameJoinS2CPacket)packet;
            this.II1Il11l111II11IIl("join", gameJoinS2CPacket.commonPlayerSpawnInfo().dimension().getValue().toString(), tracers);
        } else if (packet instanceof PlayerRespawnS2CPacket) {
            PlayerRespawnS2CPacket playerRespawnS2CPacket = (PlayerRespawnS2CPacket)packet;
            this.II1Il11l111II11IIl("respawn", playerRespawnS2CPacket.commonPlayerSpawnInfo().dimension().getValue().toString(), tracers);
        } else if (packet instanceof ChunkDataS2CPacket) {
            ChunkDataS2CPacket chunkDataS2CPacket = (ChunkDataS2CPacket)packet;
            if (tracers - Math.max(this.llIIlI1Il1lIl, this.lIl1Il1I1l111lIIlI1lllIlII) < 5000L) {
                return;
            }
            int n = MathHelper.floor(this.lllllIIll1Ill11l1111l1l11) >> 4;
            int n2 = MathHelper.floor(this.lII1IIIIllI1lIlIllllIIII1I) >> 4;
            if (Math.abs(chunkDataS2CPacket.getChunkX() - n) > 4 || Math.abs(chunkDataS2CPacket.getChunkZ() - n2) > 4) {
                return;
            }
            JsonObject jsonObject = this.II1l11l111lI1IIlIIIlll.Il1111IIl1I1lll1I11IlI("chunkReload");
            jsonObject.addProperty("x", (Number)chunkDataS2CPacket.getChunkX());
            jsonObject.addProperty("z", (Number)chunkDataS2CPacket.getChunkZ());
            this.II1l11l111lI1IIlIIIlll.lIIl1llIlI1I11Il1I1Illll(jsonObject);
            if (this.autoScan.isEnabled()) {
                this.I1lIIII1III1lIlIl1l(1500L, "chunkReload");
            }
        }
    }

    @EventTarget
    public void onPacket(PacketEvent lll111l12) {
        if (!this.II1l11l111lI1IIlIIIlll.isActive() || lll111l12.lII11l1II11lllI111I1l1I1l1() == null) {
            return;
        }
        if (lll111l12.Ill1ll1I11l1lllIIl()) {
            this.l11II1IIl1IIlIll1IIl(lll111l12.lII11l1II11lllI111I1l1I1l1());
        } else {
            this.l1I1IIl111Il1l1l(lll111l12.lII11l1II11lllI111I1l1I1l1());
        }
    }

    private void l11I111l1IlIlIlll() {
        int n = this.IlI1lllII1IllIl11I1lIIIl();
        if (n == this.lastAnarchy) {
            return;
        }
        long tracers = System.currentTimeMillis();
        JsonObject jsonObject = this.II1l11l111lI1IIlIIIlll.Il1111IIl1I1lll1I11IlI("anarchy");
        jsonObject.addProperty("from", (Number)(this.lastAnarchy == Integer.MIN_VALUE ? -1 : this.lastAnarchy));
        jsonObject.addProperty("to", (Number)n);
        jsonObject.addProperty("serverMode", this.I111IIllIl1Il11IlllIIl11ll1());
        jsonObject.addProperty("lastCommand", this.lIlIlI1lI11II11lI1l);
        jsonObject.addProperty("sinceCommandMs", (Number)(this.l1IIll1l111111IlIIIl == 0L ? -1L : tracers - this.l1IIll1l111111IlIIIl));
        jsonObject.addProperty("sinceWorldChangeMs", (Number)(this.lIl1Il1I1l111lIIlI1lllIlII == 0L ? -1L : tracers - this.lIl1Il1I1l111lIIlI1lllIlII));
        jsonObject.add("pos", (JsonElement)I11l1l11ll1I1lIll1I1l11Il.I111IIll11l(FtMineDebug.GC.player.getEntityPos()));
        this.II1l11l111lI1IIlIIIlll.lIIl1llIlI1I11Il1I1Illll(jsonObject);
        this.lastAnarchy = n;
        this.CosmeticsConfig(true);
    }

    public void I1lIIlI1IIII1l11l1llIl11I1ll() {
        Object object;
        if (!this.IIllll1Il1l1l111ll() || FtMineDebug.GC.player == null || FtMineDebug.GC.world == null || FtMineDebug.GC.interactionManager == null) {
            I11IlIlI1II111IIIlIIlI1l.lI1Il1ll1l1l11III("FTMineDebug: \u0432\u043a\u043b\u044e\u0447\u0438 \u043c\u043e\u0434\u0443\u043b\u044c, \u0447\u0442\u043e\u0431\u044b \u043f\u0440\u043e\u0431\u043e\u0432\u0430\u0442\u044c");
            return;
        }
        if (this.lIIll11lI11 != null) {
            I11IlIlI1II111IIIlIIlI1l.lI1Il1ll1l1l11III("FTMineDebug: \u043f\u0440\u043e\u0431\u0430 \u0443\u0436\u0435 \u0438\u0434\u0451\u0442");
            return;
        }
        Vec3d vec3d = FtMineDebug.GC.player.getEyePos();
        double range = FtMineDebug.GC.player.getBlockInteractionRange();
        Object object2 = FtMineDebug.GC.crosshairTarget;
        BlockPos blockPos = object2 instanceof BlockHitResult && ((BlockHitResult)(object = (BlockHitResult)object2)).getType() == HitResult.Type.BLOCK ? ((BlockHitResult)object).getBlockPos().toImmutable() : null;
        object = "hiddenOre";
        object2 = this.l1lll11l1l(vec3d, range);
        if (object2 == null) {
            object = "behindCrosshair";
            object2 = this.l1I1IlllIlI(vec3d, range, blockPos);
        }
        if (object2 == null) {
            I11IlIlI1II111IIIlIIlI1l.lI1Il1ll1l1l11III("FTMineDebug: \u043d\u0435\u0442 \u0441\u043a\u0440\u044b\u0442\u043e\u0433\u043e \u0431\u043b\u043e\u043a\u0430 \u0432 \u0434\u043e\u0441\u044f\u0433\u0430\u0435\u043c\u043e\u0441\u0442\u0438 \u2014 \u0432\u0441\u0442\u0430\u043d\u044c \u0432\u043f\u043b\u043e\u0442\u043d\u0443\u044e \u043a \u0441\u0442\u0435\u043d\u0435 \u0448\u0430\u0445\u0442\u044b");
            return;
        }
        BlockState blockState = FtMineDebug.GC.world.getBlockState((BlockPos)object2);
        float f = blockState.calcBlockBreakingDelta(FtMineDebug.GC.player, FtMineDebug.GC.world, (BlockPos)object2);
        int n = FtMineDebug.lllll1l1IlIIIIIIIlIlII11(f);
        if (n < 0) {
            I11IlIlI1II111IIIlIIlI1l.lI1Il1ll1l1l11III("FTMineDebug: \u044d\u0442\u043e\u0442 \u0431\u043b\u043e\u043a \u043d\u0435 \u043b\u043e\u043c\u0430\u0435\u0442\u0441\u044f");
            return;
        }
        Direction direction = Direction.getFacing(vec3d.subtract(((BlockPos)object2).toCenterPos()));
        this.lIIll11lI11 = new IllI1l1l1((BlockPos)object2, direction, this.ticks + n + 1);
        JsonObject jsonObject = this.II1l11l111lI1IIlIIIlll.Il1111IIl1I1lll1I11IlI("probe");
        jsonObject.addProperty("kind", (String)object);
        jsonObject.add("target", (JsonElement)I11l1l11ll1I1lIll1I1l11Il.PlayerTickEndEvent((BlockPos)object2));
        jsonObject.addProperty("block", I11l1l11ll1I1lIll1I1l11Il.Illll1l1l1Il(blockState));
        if (blockPos != null) {
            jsonObject.add("crosshair", (JsonElement)I11l1l11ll1I1lIll1I1l11Il.PlayerTickEndEvent(blockPos));
            jsonObject.addProperty("crosshairBlock", I11l1l11ll1I1lIll1I1l11Il.Illll1l1l1Il(FtMineDebug.GC.world.getBlockState(blockPos)));
        }
        jsonObject.addProperty("face", direction.asString());
        jsonObject.addProperty("delta", (Number)Float.valueOf(f));
        jsonObject.addProperty("predictedTicks", (Number)n);
        jsonObject.addProperty("eyeDist", (Number)I11l1l11ll1I1lIll1I1l11Il.round(Math.sqrt(IIl1III1I1IlllI1IlIllII1l1lIll.l1lll11l1l(vec3d, (BlockPos)object2))));
        this.II1l11l111lI1IIlIIIlll.lIIl1llIlI1I11Il1I1Illll(jsonObject);
        Object object3 = object2;
        FtMineDebug.GC.interactionManager.sendSequencedPacket(FtMineDebug.GC.world, arg_0 -> FtMineDebug.lIIl11l111lIIl1ll((BlockPos)object3, direction, arg_0));
        FtMineDebug.GC.player.networkHandler.sendPacket(new HandSwingC2SPacket(Hand.MAIN_HAND));
        I11IlIlI1II111IIIlIIlI1l.lI1Il1ll1l1l11III("FTMineDebug: \u043f\u0440\u043e\u0431\u0430 " + I11l1l11ll1I1lIll1I1l11Il.Illll1l1l1Il(blockState) + " " + ((Vec3i)object2).toShortString() + " (~" + n + " \u0442\u0438\u043a\u043e\u0432), \u041b\u041a\u041c \u043d\u0435 \u0436\u043c\u0438");
    }

    public static final class IllI1l1l1 {
        private final BlockPos ll1II1II1Ill;
        private final Direction I1IllIlI1IlIlI;
        private final int lIlII1IIlIl1II1;
        private boolean stopped;
        private long llI1IIIIIIl1lI1III;
        private static final int __avt = 0;

        private IllI1l1l1(BlockPos blockPos, Direction direction, int n) {
            this.ll1II1II1Ill = blockPos;
            this.I1IllIlI1IlIlI = direction;
            this.lIlII1IIlIl1II1 = n;
        }

        private static int __aetherealVaultGate() {
            return 0;
        }
    }

    public static final class II1Il11l111II11IIl
    {
        private final BlockPos IIlIlIIIIll1I1l1II111;
        private final BlockState ll1IIl11II1IllI1lIl11ll1I;
        private final BlockState l1Il11111I1I;
        private static final int __avt = 23070;

        public BlockState lI1I111IlIll1Ill() {
            return this.ll1IIl11II1IllI1lIl11ll1I;
        }

        public BlockState state() {
            return this.l1Il11111I1I;
        }

        private static int __aetherealVaultGate() {
            return 23070;
        }

        public BlockPos pos() {
            return this.IIlIlIIIIll1I1l1II111;
        }

        private II1Il11l111II11IIl(BlockPos blockPos, BlockState blockState, BlockState blockState2) {
            this.IIlIlIIIIll1I1l1II111 = blockPos;
            this.ll1IIl11II1IllI1lIl11ll1I = blockState;
            this.l1Il11111I1I = blockState2;
        }
    }

    public static final class l1I1IlllIlI {
        private String lIl1lI11I1IIll1;
        private String IIlIII1III1lIII11I1l1IlIlIIIl;
        private long l1lI1l1111llllllIlII1;
        private static final int __avt = 0;

        private l1I1IlllIlI() {
        }

        private static int __aetherealVaultGate() {
            return 0;
        }
    }
}

