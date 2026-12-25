/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.joml.Matrix4f
 *  org.joml.Matrix4fStack
 *  org.joml.Matrix4fc
 */
package org.zenith.client.modules.impl.render;

import com.mojang.blaze3d.systems.RenderSystem;
import java.time.LocalDate;
import java.util.List;
import java.util.Locale;
import net.minecraft.block.BlockState;
import net.minecraft.block.Blocks;
import net.minecraft.client.render.Camera;
import net.minecraft.client.util.math.MatrixStack;
import net.minecraft.client.world.ClientWorld;
import net.minecraft.entity.Entity;
import net.minecraft.entity.ItemEntity;
import net.minecraft.registry.tag.BlockTags;
import net.minecraft.sound.BlockSoundGroup;
import net.minecraft.sound.SoundCategory;
import net.minecraft.sound.SoundEvents;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.Box;
import net.minecraft.util.math.Vec3d;
import net.minecraft.world.World;
import org.joml.Matrix4f;
import org.joml.Matrix4fStack;
import org.joml.Matrix4fc;
import org.zenith.JumpCircleRenderer;
import org.zenith.I11llII1IlIll1lllllII1IlI;
import org.zenith.I1I11llII1ll11lII1ll1IllIl111;
import org.zenith.ModuleInfo;
import org.zenith.ModuleCategory;
import org.zenith.I1llllIIIIllIl;
import org.zenith.II11lI1lIlIlI1IlllIlII;
import org.zenith.II1IIll1IlI1llII1lIlI1I1;
import org.zenith.II1Il11l111II11IIl;
import org.zenith.III1l1lIl1lI1Il11l1;
import org.zenith.IIIIII11l1IIl1l11lI1l1ll;
import org.zenith.IIIlI1lI11l1111IlIl11;
import org.zenith.WeatherPresets;
import org.zenith.IlI1IlI1lIIlll1;
import org.zenith.IlI1IllI111lllllIIlllIll;
import org.zenith.WeatherRenderer;
import org.zenith.NumberSetting;
import org.zenith.Module;
import org.zenith.client.modules.impl.render.WorldSeasons;
import org.zenith.client.modules.impl.render.WorldSky;
import org.zenith.client.modules.impl.render.WorldVisuals;
import org.zenith.client.screens.esp.ModulePreviewStage;
import org.zenith.l1111IIIII1l;
import org.zenith.l1I1IlIlI11III1l111IllI11llIll;
import org.zenith.l1lII1IIl1lllll1II11l11IIl;
import org.zenith.BooleanSetting;
import org.zenith.lI11l1IIl1II11l11lI11;
import org.zenith.Setting;
import org.zenith.lIl111lll1llIlI;
import org.zenith.ll1l1I1ll111lll1l;
import org.zenith.llIIl1lllllII;
import org.zenith.ModeSetting;
import org.zenith.lll1lI1I1l1l;

@ModuleInfo(name="Weather", category=ModuleCategory.RENDER, llIIl1lllllII=true, description="module.worldweather.description")
public final class WorldWeather
extends Module {
    public static final WorldWeather mY;
    private static final int mZ = 52;
    private static final long nb = 2000L;
    private static final long nc = 118049640925L;
    private static final long nd;
    private static final float ne = 0.9f;
    private static final float nf = 2.0f;
    private static final int ng = 24;
    private static final float ni = 343.0f;
    private static final float nj = 250.0f;
    private static final float nl = 2800.0f;
    private static final int nm = 0;
    private static final int nn = 1;
    private static final int no = 2;
    private static final int nq = 3;
    private static final int nr = 4;
    private final ModeSetting mode = new ModeSetting("module.weather.mode", "module.weather.mode.desc", () -> !this.IIl1ll1I1l(), "module.weather.mode.auto", "module.weather.mode.clear", "module.weather.mode.rain", "module.weather.mode.snow", "module.weather.mode.fog");
    private final NumberSetting autoInterval = new NumberSetting("module.weather.autoInterval", 8.0f, 2.0f, 60.0f, 1.0f, "module.weather.autoInterval.desc", "min", this::I1Il11l11lIl111I, null);
    private final ModeSetting nv = this.II1Il11l111II11IIl(III1l1lIl1lI1Il11l1.aad);
    private final ModeSetting nw = this.II1Il11l111II11IIl(III1l1lIl1lI1Il11l1.aae);
    private final ModeSetting nx = this.II1Il11l111II11IIl(III1l1lIl1lI1Il11l1.aaf);
    private final ModeSetting ny = this.II1Il11l111II11IIl(III1l1lIl1lI1Il11l1.aag);
    private final ModeSetting water = new ModeSetting("module.weather.water", "module.weather.water.desc", this::lll1llI1I1Il1, "module.weather.water.puddles", "module.weather.water.film");
    private final NumberSetting drops = new NumberSetting("module.weather.drops", 100.0f, 10.0f, 200.0f, 5.0f, "module.weather.drops.desc", "%", this::Ill1l11lIIlI11II1Ill1l11IllI, null);
    private final NumberSetting wind = new NumberSetting("module.weather.wind", 100.0f, 0.0f, 250.0f, 10.0f, "module.weather.wind.desc", "%", () -> true, null);
    private final NumberSetting windDir = new NumberSetting("module.weather.windDir", 315.0f, 0.0f, 345.0f, 15.0f, "module.weather.windDir.desc", "", () -> this.wind.IlIIl1IIl1IlI1IIl1Il1() > 0.0f, null).II1Il11l111II11IIl(WorldWeather::EventEntityHitBox);
    private final BooleanSetting storm = new BooleanSetting("module.weather.storm", "module.weather.storm.desc", true, this::ll1IIl1111ll111l1I111lllI1I);
    private static final int nE = 0;
    private static final int nF = 1;
    private final ModeSetting snowKind = new ModeSetting("module.weather.snowKind", "module.weather.snowKind.desc", this::IlIl1I11lll1IlI1, "module.weather.snowKind.fall", "module.weather.snowKind.blizzard");
    private final NumberSetting blizzard = new NumberSetting("module.weather.blizzard", 100.0f, 20.0f, 200.0f, 5.0f, "module.weather.blizzard.desc", "%", this::IllIl11lI11lIlI1, null);
    private final NumberSetting snowDepth = new NumberSetting("module.weather.snowDepth", 100.0f, 20.0f, 250.0f, 5.0f, "module.weather.snowDepth.desc", "%", () -> this.l1lI11ll1II1I11l1111lI1().ajz || this.I1Il11l11lIl111I(), null);
    private final NumberSetting fogRange = new NumberSetting("module.weather.fogRange", 40.0f, 12.0f, 160.0f, 4.0f, "module.weather.fogRange.desc", "b", this::llI11lI11, null);
    private final NumberSetting mist = new NumberSetting("module.weather.mist", 100.0f, 0.0f, 200.0f, 5.0f, "module.weather.mist.desc", "%", this::llI11lI11, null);
    private final NumberSetting haze = new NumberSetting("module.weather.haze", 100.0f, 0.0f, 200.0f, 5.0f, "module.weather.haze.desc", "%", this::llI11lI11, null);
    private final NumberSetting reflect = new NumberSetting("module.weather.reflect", 100.0f, 0.0f, 200.0f, 5.0f, "module.weather.reflect.desc", "%", () -> this.l1lI11ll1II1I11l1111lI1().ajt > 0.0f || this.I1Il11l11lIl111I(), null);
    private l1111IIIII1l nN;
    private l1111IIIII1l nO;
    private float nP = Float.NaN;
    private l1111IIIII1l.l1I1IlllIlI nQ;
    private I1llllIIIIllIl nR;
    private static final float nS = 1400.0f;
    private static final float nT = 22000.0f;
    private float nU = 1400.0f;
    private long nV = Long.MIN_VALUE;
    private l1111IIIII1l nW;
    private l1111IIIII1l nX;
    private long nY;
    private l1111IIIII1l nZ;
    private l1111IIIII1l oa;
    private l1111IIIII1l oc;
    private float od = -1.0f;
    private final JumpCircleRenderer oe = new JumpCircleRenderer();
    private final JumpCircleRenderer of = new JumpCircleRenderer();
    private final I11llII1IlIll1lllllII1IlI og = new I11llII1IlIll1lllllII1IlI();
    private final MatrixStack oh = new MatrixStack();
    private II1IIll1IlI1llII1lIlI1I1 oi;
    private ClientWorld oj;
    private int ok = Integer.MIN_VALUE;
    private int ol = Integer.MIN_VALUE;
    private long om;
    private double[] on = new double[0];
    private float oo = Float.NaN;
    private float oq = Float.NaN;
    private long or;
    private float ot = Float.NaN;
    private static final float ou = 4500.0f;
    private static final float ov = 14000.0f;
    private float ow;
    private long ox = System.currentTimeMillis();
    private static final float oy = 900.0f;
    private float oz;
    private long oA = System.currentTimeMillis();
    private float oB = Float.NaN;
    private WeatherPresets.l1I1IlllIlI oC;
    private III1l1lIl1lI1Il11l1 oD;
    private int oE = -1;
    private WeatherPresets.l1I1IlllIlI oF;
    private III1l1lIl1lI1Il11l1 oG;
    private float oH;
    private static final String[] oI;
    private boolean oJ;
    private boolean oK;
    private II11lI1lIlIlI1IlllIlII oL;
    private II11lI1lIlIlI1IlllIlII oM;
    private int oN;
    private float oO;
    private long oP;
    private float oQ;
    private long oR = System.currentTimeMillis();
    private static final int __avt = 23070;

    public float ll1111Il1II1I1() {
        return (float)Math.clamp((IlI1IllI111lllllIIlllIll.II1IIIII1ll1IIIl1lI1l1IIlI1I(this.IlIlI1111lI1IIl1lIll1l1II1Ill1()) - 0.26) / 0.92, 0.0, 1.0);
    }

    private I1llllIIIIllIl EventDirection(float f) {
        l1111IIIII1l l1111IIIII1l2 = this.l1lI11ll1II1I11l1111lI1();
        if (l1111IIIII1l2 == l1111IIIII1l.ajJ || l1111IIIII1l2 == l1111IIIII1l.ajK || l1111IIIII1l2 == l1111IIIII1l.ajN) {
            return null;
        }
        WeatherPresets.l1I1IlllIlI l1I1IlllIlI2 = this.IllI1lI111llIIlII1IlllIIl1Ill();
        if (l1I1IlllIlI2 != null && "heat".equals(l1I1IlllIlI2.key_R1()) && WorldSky.mB.isEnabled() && WorldSky.mB.Illll111II() == 0) {
            return I1llllIIIIllIl.aet;
        }
        boolean bl = this.storm.isEnabled() && (l1I1IlllIlI2 == null || l1I1IlllIlI2.l11I1lIl111II1I11l11I11());
        float f2 = l1I1IlllIlI2 != null ? l1I1IlllIlI2.Il1I1II11lII11llllIl1111lI1() : IIIlI1lI11l1111IlIl11.lIIl11l111lIIl1ll((long)Math.floor(this.IlIlI1111lI1IIl1lIll1l1II1Ill1() / 900.0), 7);
        float f3 = WorldWeather.l1I1IlllIlI(this.drops) * (l1I1IlllIlI2 != null ? l1I1IlllIlI2.llI1l1l1lII1ll11I() : 1.0f);
        return WorldSky.mB.II1Il11l111II11IIl(this.Illll1llIl1llIl1(), l1111IIIII1l2, f, bl, f2, f3);
    }

    private boolean IlIl1I11lll1IlI1() {
        return !this.IIl1ll1I1l() && this.mode.getIndex() == 3;
    }

    public float III1lI1lIllIIIl1I1111l1II() {
        if (this.IlI1lI111llIl1lIIIl() <= 0.001f) {
            return -1.0f;
        }
        III1l1lIl1lI1Il11l1 iII1l1lIl1lI1Il11l1 = this.I1III111lllIl1l11llIlIll1();
        WorldSky worldSky = WorldSky.mB;
        if (worldSky.lIl1I1Il1llI1()) {
            return iII1l1lIl1lI1Il11l1 == null ? worldSky.I1IIll11ll11() : iII1l1lIl1lI1Il11l1.HookManager(worldSky.I1IIll11ll11());
        }
        if (iII1l1lIl1lI1Il11l1 != null && WorldWeather.GC.world != null) {
            return iII1l1lIl1lI1Il11l1.HookManager(this.I11IlII1l1lIIIlIl1II1llllll1());
        }
        return -1.0f;
    }

    private static int l1lll11l1l(int n, int n2, float f) {
        return Math.clamp((long)((int)((float)n + (float)(n2 - n) * f + 0.5f)), 0, 255);
    }

    public boolean II1111Il1Il1l1l11I11IIIl11I() {
        return this.l1IlIIIllllII1II1() > 0.01f && WorldWeather.GC.world != null && WorldWeather.GC.player != null;
    }

    public boolean IIlIIlllIIlI() {
        return this.lI11Il11I111IlIl1ll1111l1l() > 0.0f;
    }

    private l1111IIIII1l lIl11I111l1lI1I11I11lll() {
        long tracers;
        l1111IIIII1l l1111IIIII1l2 = this.l1lI11ll1II1I11l1111lI1();
        WeatherPresets.l1I1IlllIlI l1I1IlllIlI2 = this.IllI1lI111llIIlII1IlllIIl1Ill();
        long l2 = tracers = l1I1IlllIlI2 != null ? l1I1IlllIlI2.Il1IIlIllIIII1IlllIll11() : Long.MIN_VALUE;
        if (l1111IIIII1l2 != this.nW || tracers != this.nV) {
            boolean bl;
            boolean bl2 = bl = this.I1Il11l11lIl111I() && this.nV != Long.MIN_VALUE && tracers != this.nV;
            if (this.nW != null && this.nZ != null && this.oJ && this.l1IlIIIllllII1II1() > 0.01f) {
                this.nX = this.nZ;
                this.nY = System.currentTimeMillis();
                this.nU = bl ? 22000.0f : 1400.0f;
            } else {
                this.nX = null;
            }
            this.nW = l1111IIIII1l2;
            this.nV = tracers;
        }
        float f = this.I11II111lII1IlI1Il1I1I();
        float f2 = this.l1l1llII11Il11lI11II1lIIlI();
        I1llllIIIIllIl i1llllIIIIllIl = this.I11IIII11IllIl11IlI();
        l1111IIIII1l.l1I1IlllIlI l1I1IlllIlI3 = this.IllIlI1llIlI111Ill();
        if (this.nN == null || l1111IIIII1l2 != this.nO || f != this.nP || f2 != this.oB || !l1I1IlllIlI3.equals(this.nQ) || i1llllIIIIllIl != this.nR) {
            this.nN = l1111IIIII1l2.II1Il11l111II11IIl(ll1l1I1ll111lll1l.lllllll1II111IlII1(f, f2), l1I1IlllIlI3, i1llllIIIIllIl);
            this.nO = l1111IIIII1l2;
            this.nP = f;
            this.oB = f2;
            this.nQ = l1I1IlllIlI3;
            this.nR = i1llllIIIIllIl;
        }
        return this.nN;
    }

    private float I11IlII1l1lIIIlIl1II1llllll1() {
        WorldSky worldSky = WorldSky.mB;
        if (worldSky.lIl1I1Il1llI1()) {
            return worldSky.I1IIll11ll11();
        }
        if (WorldWeather.GC.world == null) {
            return 12.0f;
        }
        long tracers = Math.floorMod(this.llll1I1l1lll(), 24000L);
        float f = ((float)tracers / 1000.0f + 6.0f) % 24.0f;
        return (float)Math.round(f * 60.0f) / 60.0f;
    }

    public float CosmeticsAssets(double range) {
        double d2;
        II1IIll1IlI1llII1lIlI1I1 iI1IIll1IlI1llII1lIlI1I1 = this.oj == WorldWeather.GC.world ? this.oi : null;
        float f = (float)(range - 1.6);
        if (iI1IIll1IlI1llII1lIlI1I1 != null && WorldWeather.GC.world != null && (d2 = iI1IIll1IlI1llII1lIlI1I1.SkullItemFilter(24, WorldWeather.GC.world.getBottomY(), WorldWeather.GC.world.getTopYInclusive())) != Double.NEGATIVE_INFINITY) {
            f = (float)d2;
        }
        long tracers = System.currentTimeMillis();
        if (Float.isNaN(this.oq) || Math.abs(f - this.oq) > 24.0f) {
            this.oq = f;
        } else {
            float f2 = Math.clamp((float)(tracers - this.or) / 1000.0f, 0.0f, 0.5f);
            this.oq += (f - this.oq) * (1.0f - (float)Math.exp(-f2 / 2.5f));
        }
        this.or = tracers;
        return this.oq;
    }

    private float I1II1llI11l() {
        float f = this.oJ ? 1.0f : 0.0f;
        float f2 = f > this.ow ? 4500.0f : 14000.0f;
        float f3 = Math.clamp((float)(System.currentTimeMillis() - this.ox) / f2, 0.0f, 1.0f);
        return this.ow + (f - this.ow) * f3;
    }

    public float ll11IIII11lI1Il1llllI1lI() {
        return (float)(System.currentTimeMillis() - nd) / 1000.0f;
    }

    public l1111IIIII1l IlllIl11I1lI1I111() {
        l1111IIIII1l l1111IIIII1l2;
        l1111IIIII1l l1111IIIII1l3 = l1111IIIII1l2 = this.lIl11I111l1lI1I11I11lll();
        if (this.nX != null) {
            float f = this.l11l1l1l1IlIIIl11Illl1l();
            if (f >= 1.0f) {
                this.nX = null;
            } else {
                if (this.oa == null || f != this.od || l1111IIIII1l2 != this.oc) {
                    this.oa = l1111IIIII1l.II1Il11l111II11IIl(this.nX, l1111IIIII1l2, f);
                    this.od = f;
                    this.oc = l1111IIIII1l2;
                }
                l1111IIIII1l3 = this.oa;
            }
        }
        this.nZ = l1111IIIII1l3;
        return l1111IIIII1l3;
    }

    private static String EventEntityHitBox(float f) {
        int n = Math.floorMod(Math.round(f / 45.0f), oI.length);
        String string = II1Il11l111II11IIl.l1I1IlllIlI().lIIl11l111lIIl1ll().translate("module.weather.compass." + oI[n]);
        return string + " " + Math.round(f) + "\u00b0";
    }

    public float ll1IlI1I1Ill11l11() {
        return WorldWeather.Il1lI1l1I1II1I1IIIllI(this.ll11IIII11lI1Il1llllI1lI(), this.IlllIl11I1lI1I111().ajd);
    }

    private void IlIll1ll1lI1l1111l1() {
        boolean bl;
        boolean bl2 = bl = this.lIIl11lIlI() && this.IlllIl11I1lI1I111().ajz;
        if (bl == this.oK) {
            return;
        }
        this.oK = bl;
        WorldSeasons.mf.I1ll11II111lIIIll11111II();
    }

    public float IlI1l11lIIll1I() {
        return WorldWeather.lerp(1.0f, this.IlllIl11I1lI1I111().ajj, this.l1IlIIIllllII1II1());
    }

    private void lII1lll1l1l1l111() {
        boolean bl;
        if (WorldWeather.GC.world == null || GC.getSoundManager() == null) {
            return;
        }
        float f = this.lll1l1I111llllIl1();
        if (f <= 0.02f) {
            return;
        }
        boolean bl2 = bl = ++this.oN >= 20;
        if (bl) {
            this.oN = 0;
        }
        this.oL = this.II1Il11l111II11IIl(this.oL, II11lI1lIlIlI1IlllIlII.II1Il11l111II11IIl.acH, bl);
        this.oM = this.II1Il11l111II11IIl(this.oM, II11lI1lIlIlI1IlllIlII.II1Il11l111II11IIl.acI, bl);
        this.IlI11I1Il11(f);
    }

    private String previewKind() {
        return null;
    }

    public float I11llllll11I111IlI111Ill11I() {
        float f;
        l1111IIIII1l l1111IIIII1l2 = this.nZ;
        if (l1111IIIII1l2 == null || !WorldSky.mB.lIl1llIll1l1lI1III() || this.l1IlIIIllllII1II1() <= 0.01f) {
            return 0.0f;
        }
        long tracers = System.currentTimeMillis();
        float f2 = Math.clamp((float)(tracers - this.oR) / 1000.0f, 0.0f, 1.0f);
        this.oR = tracers;
        float f3 = f = l1111IIIII1l2.ajm == 1 ? l1111IIIII1l2.ajn : 0.0f;
        this.oQ = f > 0.05f ? 1.0f : (this.oQ *= (float)Math.exp(-f2 / 70.0f));
        float f4 = l1111IIIII1l2.aiJ[1];
        float f5 = WorldWeather.smoothstep(0.02f, 0.12f, f4) * (1.0f - WorldWeather.smoothstep(0.55f, 0.68f, f4));
        float f6 = 1.0f - Math.clamp(l1111IIIII1l2.aiP, 0.0f, 1.0f) * 0.72f;
        float f7 = f > 0.05f ? Math.max(0.0f, 1.0f - f) : 1.0f;
        return Math.clamp(this.oQ * f5 * f6 * f7 * l1111IIIII1l2.ajl * 1.1f, 0.0f, 1.0f);
    }

    public float IIII1II11lIIIII11IIIlll1Il1I11() {
        float f = this.l1IlIIIllllII1II1();
        if (f <= 0.01f || WorldWeather.GC.world == null) {
            return 0.0f;
        }
        l1111IIIII1l l1111IIIII1l2 = this.IlllIl11I1lI1I111();
        return l1111IIIII1l2.ajE * l1111IIIII1l2.ajF * f;
    }

    private void IlI1lI1lIIIII1llIl11I1llIl() {
        float f = this.ll11IIII11lI1Il1llllI1lI();
        float f2 = this.ot;
        this.ot = f;
        if (Float.isNaN(f2) || f <= f2 || f - f2 > 2.0f) {
            return;
        }
        float f3 = this.l1IlIIIllllII1II1();
        float f4 = this.IlllIl11I1lI1I111().ajd;
        if (f4 <= 0.0f || f3 < 0.3f || WorldWeather.GC.world == null || WorldWeather.GC.gameRenderer == null) {
            return;
        }
        float f5 = 8.163265f;
        int n = (int)Math.floor((f2 - f5) * f4) - 1;
        int n2 = (int)Math.floor(f * f4);
        for (int i = n; i <= n2; ++i) {
            float f6;
            float f7 = ((float)i + JumpCircleRenderer.II1Il11l111II11IIl(118049640925L, i, 0)) / f4;
            float f8 = f7 + WorldWeather.lerp(2800.0f, 250.0f, f6 = JumpCircleRenderer.II1Il11l111II11IIl(118049640925L, i, 1)) / 343.0f;
            if (!(f8 > f2) || !(f8 <= f)) continue;
            this.l1I1IlllIlI(i, f6, f3);
        }
    }

    private I1llllIIIIllIl I11IIII11IllIl11IlI() {
        return this.EventDirection(this.I11IlII1l1lIIIlIl1II1llllll1());
    }

    private boolean llI11lI11() {
        l1111IIIII1l l1111IIIII1l2 = this.l1lI11ll1II1I11l1111lI1();
        return l1111IIIII1l2 == l1111IIIII1l.ajK || l1111IIIII1l2 == l1111IIIII1l.ajN;
    }

    private boolean Ill1l11lIIlI11II1Ill1l11IllI() {
        return this.lll1llI1I1Il1() || this.IlIl1I11lll1IlI1() || this.IllI1lI111llIIlII1IlllIIl1Ill() != null;
    }

    public boolean II1Il11l111II11IIl(Entity entity, BlockState blockState) {
        if (entity != WorldWeather.GC.player || WorldWeather.GC.world == null || this.l1IlIIIllllII1II1() < 0.5f) {
            return false;
        }
        l1111IIIII1l l1111IIIII1l2 = this.IlllIl11I1lI1I111();
        if (l1111IIIII1l2.ajz) {
            if (!this.NbtItemFilter(entity)) {
                return false;
            }
            BlockSoundGroup blockSoundGroup = BlockSoundGroup.SNOW;
            entity.playSound(blockSoundGroup.getStepSound(), blockSoundGroup.getVolume() * 0.15f, blockSoundGroup.getPitch());
            return true;
        }
        if (l1111IIIII1l2.ajm == 1 && this.Il11ll1I11l1llIII1l1IlIll1() > 0.35f && WorldWeather.IlIlII1l1lI1I1l1III1llllI1111(blockState) && WorldWeather.GC.world.isSkyVisible(entity.getBlockPos())) {
            BlockSoundGroup blockSoundGroup = BlockSoundGroup.WET_GRASS;
            entity.playSound(blockSoundGroup.getStepSound(), blockSoundGroup.getVolume() * 0.15f, blockSoundGroup.getPitch());
            return true;
        }
        return false;
    }

    public III1l1lIl1lI1Il11l1 Illll1llIl1llIl1() {
        WorldSeasons worldSeasons = WorldSeasons.mf;
        return worldSeasons.active() ? worldSeasons.Illll1llIl1llIl1() : null;
    }

    private void II1Il11l111II11IIl(Vec3d vec3d, l1111IIIII1l l1111IIIII1l2) {
        if (!l1111IIIII1l2.ajz || WorldWeather.GC.world == null) {
            lI11l1IIl1II11l11lI11.Animation(null, 0);
            return;
        }
        double range = lI11l1IIl1II11l11lI11.IIIlIll11Il();
        Box box = new Box(vec3d.x - range, vec3d.y - 32.0, vec3d.z - range, vec3d.x + range, vec3d.y + 32.0, vec3d.z + range);
        List<ItemEntity> list = WorldWeather.GC.world.getEntitiesByClass(ItemEntity.class, box, itemEntity -> true);
        int n = Math.min(list.size(), 256);
        if (this.on.length < n * 3) {
            this.on = new double[n * 3];
        }
        for (int i = 0; i < n; ++i) {
            ItemEntity itemEntity2 = list.get(i);
            this.on[i * 3] = itemEntity2.getX();
            this.on[i * 3 + 1] = itemEntity2.getY();
            this.on[i * 3 + 2] = itemEntity2.getZ();
        }
        lI11l1IIl1II11l11lI11.Animation(this.on, n);
    }

    public boolean lIIl11lIlI() {
        return this.llI1II1IIl1ll() && (this.isEnabled() || WorldSky.mB.isEnabled() || WorldSeasons.mf.isEnabled());
    }

    private boolean lll1llI1I1Il1() {
        return !this.IIl1ll1I1l() && this.mode.getIndex() == 2;
    }

    private float ll11ll1ll11IlllI1I1I1l11IIl() {
        float f = this.oJ ? 1.0f : 0.0f;
        float f2 = Math.clamp((float)(System.currentTimeMillis() - this.oA) / 900.0f, 0.0f, 1.0f);
        f2 = f2 * f2 * (3.0f - 2.0f * f2);
        return this.oz + (f - this.oz) * f2;
    }

    private void l1I1IlllIlI(int n, float f, float f2) {
        Vec3d vec3d = WorldWeather.GC.gameRenderer.getCamera().getCameraPos();
        double range = (double)JumpCircleRenderer.II1Il11l111II11IIl(118049640925L, n, 2) * Math.PI * 2.0;
        double d2 = 9.0 - 6.0 * (double)f;
        float f3 = (0.45f + 0.55f * f) * Math.min(1.0f, f2);
        float f4 = 0.66f + 0.3f * f + (JumpCircleRenderer.II1Il11l111II11IIl(118049640925L, n, 3) - 0.5f) * 0.08f;
        WorldWeather.GC.world.playSoundClient(vec3d.x + Math.cos(range) * d2, vec3d.y + 3.0, vec3d.z + Math.sin(range) * d2, SoundEvents.ENTITY_LIGHTNING_BOLT_THUNDER, SoundCategory.WEATHER, f3, f4, false);
    }

    private float I11II111lII1IlI1Il1I1I() {
        float f = this.I11IlII1l1lIIIlIl1II1llllll1();
        III1l1lIl1lI1Il11l1 iII1l1lIl1lI1Il11l1 = this.I1III111lllIl1l11llIlIll1();
        if (iII1l1lIl1lI1Il11l1 == null) {
            return f;
        }
        return (float)Math.round(iII1l1lIl1lI1Il11l1.HookManager(f) * 60.0f) / 60.0f;
    }

    private static int IllI1l1l1(int n, int n2, float f) {
        if (n >>> 24 == 0) {
            return n2;
        }
        int n3 = WorldWeather.l1lll11l1l(l1lII1IIl1lllll1II11l11IIl.IIlI1lIlI1I1l1I11l1lII1IIlI(n), l1lII1IIl1lllll1II11l11IIl.IIlI1lIlI1I1l1I11l1lII1IIlI(n2), f);
        int n4 = WorldWeather.l1lll11l1l(l1lII1IIl1lllll1II11l11IIl.I11llllI1I1lII1Ill1(n), l1lII1IIl1lllll1II11l11IIl.I11llllI1I1lII1Ill1(n2), f);
        int n5 = WorldWeather.l1lll11l1l(l1lII1IIl1lllll1II11l11IIl.I1IlII1l1II1lI(n), l1lII1IIl1lllll1II11l11IIl.I1IlII1l1II1lI(n2), f);
        int n6 = WorldWeather.l1lll11l1l(l1lII1IIl1lllll1II11l11IIl.I1llI11ll1(n), l1lII1IIl1lllll1II11l11IIl.I1llI11ll1(n2), f);
        return n3 << 24 | n4 << 16 | n5 << 8 | n6;
    }

    private boolean llI1II1IIl1ll() {
        ClientWorld clientWorld = WorldWeather.GC.world;
        return clientWorld != null && clientWorld.canHaveWeather();
    }

    public void l1I1IlllIlI(I1I11llII1ll11lII1ll1IllIl111 i1I11llII1ll11lII1ll1IllIl111) {
        float f;
        if (WorldVisuals.mP.II1l1I1I1IIIl_R1() || !i1I11llII1ll11lII1ll1IllIl111.lI1IlIII1lIl1lIIIlll1Ill()) {
            return;
        }
        float f2 = this.l1IlIIIllllII1II1();
        if (f2 <= 0.01f) {
            return;
        }
        l1111IIIII1l l1111IIIII1l2 = this.IlllIl11I1lI1I111();
        float f3 = i1I11llII1ll11lII1ll1IllIl111.llll1lIIIIIl11II11l1lI11lIl1();
        float f4 = 1.0f;
        if (f3 > 0.0f) {
            float f5 = l1111IIIII1l2.ajf > 0.0f ? Math.min(l1111IIIII1l2.ajf, f3) : f3;
            f = WorldWeather.lerp(f5, f3, l1111IIIII1l2.ajg);
            float f6 = WorldWeather.lerp(f3, f, f2);
            float f7 = i1I11llII1ll11lII1ll1IllIl111.IlllIlI1I111IIIlI1I1llI1l();
            float f8 = WorldWeather.lerp(f7, WorldWeather.lerp(2.0f, f7, l1111IIIII1l2.ajg), f2);
            i1I11llII1ll11lII1ll1IllIl111.l1I1IIl111Il1l1l(f6);
            i1I11llII1ll11lII1ll1IllIl111.IIIlll111l111(f8);
            this.oo = f6;
            float f9 = f6 / f3;
            f4 = WorldWeather.lerp(0.9f, 1.0f, WorldWeather.smoothstep(0.55f, 0.9f, f9));
        } else {
            i1I11llII1ll11lII1ll1IllIl111.l1I1IIl111Il1l1l(l1111IIIII1l2.ajf > 0.0f ? l1111IIIII1l2.ajf : 0.0f);
        }
        int n = WorldWeather.IllI1l1l1(i1I11llII1ll11lII1ll1IllIl111.lIlIl11l1lll1l1I1l1l1ll1IlI1(), l1111IIIII1l2.aje, f2);
        f = l1lII1IIl1lllll1II11l11IIl.lIlI1I111IIlI11I1I1l(n) * WorldWeather.lerp(1.0f, f4, f2);
        i1I11llII1ll11lII1ll1IllIl111.IIIlll111l111(Math.clamp((long)((int)(f * 255.0f + 0.5f)), 0, 255) << 24 | n & 0xFFFFFF);
        i1I11llII1ll11lII1ll1IllIl111.setCancelled(true);
    }

    private void IlI11I1Il11(float f) {
        float f2 = this.ll1111Il1II1I1();
        boolean bl = this.oO < 0.8f && f2 >= 0.8f;
        this.oO = f2;
        long tracers = System.currentTimeMillis();
        if (!bl || tracers - this.oP < 4000L || f < 0.25f || WorldWeather.GC.gameRenderer == null) {
            return;
        }
        Vec3d vec3d = WorldWeather.GC.gameRenderer.getCamera().getCameraPos();
        if (!WorldWeather.GC.world.isSkyVisible(BlockPos.ofFloored(vec3d))) {
            return;
        }
        this.oP = tracers;
        l1111IIIII1l l1111IIIII1l2 = this.IlllIl11I1lI1I111();
        double range = Math.hypot(l1111IIIII1l2.ajp, l1111IIIII1l2.ajq);
        double d2 = range > 1.0E-4 ? (double)(-l1111IIIII1l2.ajp) / range : 1.0;
        double d3 = range > 1.0E-4 ? (double)(-l1111IIIII1l2.ajq) / range : 0.0;
        double d4 = ((double)JumpCircleRenderer.II1Il11l111II11IIl(118049640925L, (int)(tracers / 1000L), 5) - 0.5) * 6.0;
        double d5 = vec3d.x + d2 * 7.0 - d3 * d4;
        double d6 = vec3d.z + d3 * 7.0 + d2 * d4;
        float f3 = 0.55f + 0.25f * JumpCircleRenderer.II1Il11l111II11IIl(118049640925L, (int)(tracers / 1000L), 6);
        WorldWeather.GC.world.playSoundClient(d5, vec3d.y + 1.5, d6, SoundEvents.ENTITY_BREEZE_IDLE_AIR, SoundCategory.WEATHER, 0.3f * Math.min(1.0f, f), f3, false);
    }

    private boolean I1Il11l11lIl111I() {
        III1l1lIl1lI1Il11l1 iII1l1lIl1lI1Il11l1 = this.Illll1llIl1llIl1();
        return iII1l1lIl1lI1Il11l1 != null ? this.l1I1IlllIlI(iII1l1lIl1lI1Il11l1).getIndex() == 0 : this.mode.getIndex() == 0;
    }

    private boolean NbtItemFilter(Entity entity) {
        II1IIll1IlI1llII1lIlI1I1 iI1IIll1IlI1llII1lIlI1I1;
        II1IIll1IlI1llII1lIlI1I1 iI1IIll1IlI1llII1lIlI1I12 = iI1IIll1IlI1llII1lIlI1I1 = this.oj == WorldWeather.GC.world ? this.oi : null;
        if (iI1IIll1IlI1llII1lIlI1I1 == null) {
            return false;
        }
        double range = iI1IIll1IlI1llII1lIlI1I1.CloudPresence(entity.getX(), entity.getZ());
        return range != Double.NEGATIVE_INFINITY && Math.abs(entity.getY() - range) < 0.3 && lI11l1IIl1II11l11lI11.CloudSocial(entity.getX(), entity.getZ()) > 0.03f;
    }

    private static float ConfigManager(float f, float f2) {
        if (f < 0.0f) {
            return 0.0f;
        }
        return (float)(Math.exp(-f / f2) * (1.0 - Math.exp((double)(-f) / 0.012)));
    }

    private float II1Il11l111II11IIl() {
        return 0.0f;
    }

    private static float lerp(float f, float f2, float f3) {
        return f + (f2 - f) * Math.clamp(f3, 0.0f, 1.0f);
    }

    private float l1IlIIIllllII1II1() {
        this.IIll1lIII();
        return this.ll11ll1ll11IlllI1I1I1l11IIl();
    }

    public int II1Il1I11Ill1IlIllI1l() {
        return this.lI11Il11I111IlIl1ll1111l1l() < 0.0f ? -1 : this.IlllIl11I1lI1I111().ajm;
    }

    public float lll1l1I111llllIl1() {
        float f = this.l1IlIIIllllII1II1();
        if (f <= 0.01f || WorldWeather.GC.world == null) {
            return 0.0f;
        }
        l1111IIIII1l l1111IIIII1l2 = this.IlllIl11I1lI1I111();
        float f2 = Math.min(1.0f, l1111IIIII1l2.ajE * l1111IIIII1l2.ajF);
        float f3 = (float)Math.hypot(l1111IIIII1l2.ajp, l1111IIIII1l2.ajq);
        float f4 = WorldWeather.smoothstep(0.28f, 0.8f, f3) * 0.75f;
        return Math.max(f2, f4) * f;
    }

    public boolean II1I1II1l11lIlIIllIll1ll() {
        return this.Il11ll1I11l1llIII1l1IlIll1() > 0.01f && this.IlllIl11I1lI1I111().ajt > 0.001f && WorldWeather.GC.world != null && GC.getFramebuffer() != null;
    }

    public void lIIll1llIll11I11Il(float[] fArray) {
        float f = this.l1IlIIIllllII1II1();
        l1111IIIII1l l1111IIIII1l2 = this.IlllIl11I1lI1I111();
        fArray[0] = WorldWeather.lerp(1.0f, l1111IIIII1l2.ajh[0], f);
        fArray[1] = WorldWeather.lerp(1.0f, l1111IIIII1l2.ajh[1], f);
        fArray[2] = WorldWeather.lerp(1.0f, l1111IIIII1l2.ajh[2], f);
        fArray[3] = WorldWeather.lerp(1.0f, l1111IIIII1l2.aji, f) * (1.0f + this.l11lllIlII1Il1lIll1l1l1Il1lI1() * 0.85f);
    }

    private l1111IIIII1l.l1I1IlllIlI IllIlI1llIlI111Ill() {
        boolean bl = this.llI11lI11();
        WeatherPresets.l1I1IlllIlI l1I1IlllIlI2 = this.IllI1lI111llIIlII1IlllIIl1Ill();
        boolean bl2 = l1I1IlllIlI2 != null;
        return new l1111IIIII1l.l1I1IlllIlI(WorldWeather.l1I1IlllIlI(this.drops) * (bl2 ? l1I1IlllIlI2.llI1l1l1lII1ll11I() : 1.0f), WorldWeather.l1I1IlllIlI(this.wind) * (bl2 ? l1I1IlllIlI2.II1lllll1Il1III1IlII1lIIIll1I() : 1.0f), this.windDir.IlIIl1IIl1IlI1IIl1Il1(), WorldWeather.l1I1IlllIlI(this.reflect), bl ? WorldWeather.l1I1IlllIlI(this.mist) : 1.0f, bl ? WorldWeather.l1I1IlllIlI(this.haze) : 1.0f, bl ? this.fogRange.IlIIl1IIl1IlI1IIl1Il1() : -1.0f, this.storm.isEnabled() && (!bl2 || l1I1IlllIlI2.l11I1lIl111II1I11l11I11()), WorldWeather.l1I1IlllIlI(this.blizzard), this.Illll1llIl1llIl1(), WorldSky.mB.l1ll11111Il1lI(), WorldSky.mB.ll1lIlll1IlIIII11());
    }

    private II11lI1lIlIlI1IlllIlII II1Il11l111II11IIl(II11lI1lIlIlI1IlllIlII iI11lI1lIlIlI1IlllIlII, II11lI1lIlIlI1IlllIlII.II1Il11l111II11IIl iI1Il11l111II11IIl, boolean bl) {
        boolean bl2;
        boolean bl3 = bl2 = iI11lI1lIlIlI1IlllIlII != null && !iI11lI1lIlIlI1IlllIlII.isDone() && bl && !GC.getSoundManager().isPlaying(iI11lI1lIlIlI1IlllIlII);
        if (iI11lI1lIlIlI1IlllIlII == null || iI11lI1lIlIlI1IlllIlII.isDone() || bl2) {
            iI11lI1lIlIlI1IlllIlII = new II11lI1lIlIlI1IlllIlII(iI1Il11l111II11IIl);
            GC.getSoundManager().play(iI11lI1lIlIlI1IlllIlII);
        }
        return iI11lI1lIlIlI1IlllIlII;
    }

    private III1l1lIl1lI1Il11l1 I1III111lllIl1l11llIlIll1() {
        return WorldSeasons.mf.ll111I1Il1llIlIlIlI1() ? WorldSeasons.mf.Illll1llIl1llIl1() : null;
    }

    private boolean IIl1ll1I1l() {
        return this.Illll1llIl1llIl1() != null;
    }

    private l1111IIIII1l l1lI11ll1II1I11l1111lI1() {
        if (!this.isEnabled()) {
            return l1111IIIII1l.ajL;
        }
        WeatherPresets.l1I1IlllIlI l1I1IlllIlI2 = this.IllI1lI111llIIlII1IlllIIl1Ill();
        if (l1I1IlllIlI2 != null) {
            return l1I1IlllIlI2.l1lI11ll1II1I11l1111lI1();
        }
        if (this.II1lI1II11I11I1()) {
            return l1111IIIII1l.ajL;
        }
        if (this.IlIl1I11lll1IlI1()) {
            return this.IllIl11lI11lIlI1() ? l1111IIIII1l.ajJ : l1111IIIII1l.ajI;
        }
        if (this.ll1lIl11lI111I()) {
            return l1111IIIII1l.ajK;
        }
        return this.water.getIndex() == 0 ? l1111IIIII1l.ajG : l1111IIIII1l.ajH;
    }

    static {
        __avt = WorldWeather.__aetherealVaultGate();
        mY = new WorldWeather();
        nd = System.currentTimeMillis();
        oI = new String[]{"n", "ne", "e", "se", "s", "sw", "w", "nw"};
    }

    public float I1II11I1lI1III111I() {
        float f = this.lI11Il11I111IlIl1ll1111l1l();
        if (f < 0.0f) {
            return -1.0f;
        }
        return this.IlllIl11I1lI1I111().ajd > 0.0f ? f : 0.0f;
    }

    private long llll1I1l1lll() {
        long tracers;
        ClientWorld.Properties properties = WorldWeather.GC.world.getLevelProperties();
        if (properties instanceof lIl111lll1llIlI) {
            lIl111lll1llIlI lIl111lll1llIlI2 = (lIl111lll1llIlI)((Object)properties);
            tracers = lIl111lll1llIlI2.zenith$realTimeOfDay();
        } else {
            tracers = WorldWeather.GC.world.getTimeOfDay();
        }
        return tracers;
    }

    private float l1l1llII11Il11lI11II1lIIlI() {
        III1l1lIl1lI1Il11l1 iII1l1lIl1lI1Il11l1 = this.I1III111lllIl1l11llIlIll1();
        return iII1l1lIl1lI1Il11l1 == null ? ll1l1I1ll111lll1l.ahZ : iII1l1lIl1lI1Il11l1.aaj;
    }

    public double IlIlI1111lI1IIl1lIll1l1II1Ill1() {
        return (double)(System.currentTimeMillis() - nd) / 1000.0;
    }

    public boolean III11Illl1lIlIl11lI() {
        return this.l1II1lII1III1lII() > 0.01f && WorldWeather.GC.world != null && GC.getFramebuffer() != null;
    }

    private boolean ll1lIl11lI111I() {
        return !this.IIl1ll1I1l() && this.mode.getIndex() == 4;
    }

    private ModeSetting II1Il11l111II11IIl(III1l1lIl1lI1Il11l1 iII1l1lIl1lI1Il11l1) {
        if (__avt == 23070) {
            return new ModeSetting("module.weather.season." + iII1l1lIl1lI1Il11l1.aah, "module.weather.season.desc", () -> this.Illll1llIl1llIl1() == iII1l1lIl1lI1Il11l1, WeatherPresets.lIIl11l111lIIl1ll(iII1l1lIl1lI1Il11l1));
        }
        throw new IllegalStateException();
    }

    public String lIl1II1lIIIII11lI1l1I1lIllI() {
        WeatherPresets.l1I1IlllIlI l1I1IlllIlI2 = this.IllI1lI111llIIlII1IlllIIl1Ill();
        if (l1I1IlllIlI2 != null) {
            return "module.weather.kind." + l1I1IlllIlI2.key_R1();
        }
        if (this.IlIl1I11lll1IlI1()) {
            return this.snowKind.get();
        }
        return this.mode.get();
    }

    private boolean ll1IIl1111ll111l1I111lllI1I() {
        return this.lll1llI1I1Il1() || this.IllI1lI111llIIlII1IlllIIl1Ill() != null;
    }

    public float lI11Il11I111IlIl1ll1111l1l() {
        float f = this.l1IlIIIllllII1II1();
        if (f <= 0.01f || !this.isEnabled()) {
            return -1.0f;
        }
        l1111IIIII1l l1111IIIII1l2 = this.IlllIl11I1lI1I111();
        if (l1111IIIII1l2.ajm == 0) {
            return 0.0f;
        }
        return Math.min(1.0f, l1111IIIII1l2.ajn * f);
    }

    public float IlI1lI111llIl1lIIIl() {
        return this.l1IlIIIllllII1II1();
    }

    private boolean II1lI1II11I11I1() {
        return !this.IIl1ll1I1l() && this.mode.getIndex() == 1;
    }

    private boolean IllIl11lI11lIlI1() {
        WeatherPresets.l1I1IlllIlI l1I1IlllIlI2 = this.IllI1lI111llIIlII1IlllIIl1Ill();
        if (l1I1IlllIlI2 != null) {
            return l1I1IlllIlI2.l1lI11ll1II1I11l1111lI1() == l1111IIIII1l.ajJ;
        }
        return this.IlIl1I11lll1IlI1() && this.snowKind.getIndex() == 1;
    }

    private WorldWeather() {
        this.drops.setTitleKey(() -> this.I11I1lI1I1lI1I1l11l11l1II() ? "module.weather.flakes" : "module.weather.drops");
        this.drops.setTipKey(() -> this.I11I1lI1I1lI1I1l11l11l1II() ? "module.weather.flakes.desc" : "module.weather.drops.desc");
        this.wind.setTipKey(() -> this.I11I1lI1I1lI1I1l11l11l1II() ? "module.weather.wind.snow.desc" : (this.ll1lIl11lI111I() ? "module.weather.wind.fog.desc" : "module.weather.wind.desc"));
        this.reflect.setTitleKey(() -> this.I11I1lI1I1lI1I1l11l11l1II() ? "module.weather.sheen" : "module.weather.reflect");
        this.reflect.setTipKey(() -> this.I11I1lI1I1lI1I1l11l11l1II() ? "module.weather.sheen.desc" : "module.weather.reflect.desc");
    }

    static String clock(float f) {
        int n = Math.round(f * 60.0f) % 1440;
        if (n < 0) {
            n += 1440;
        }
        return String.format(Locale.US, "%02d:%02d", n / 60, n % 60);
    }

    public float getSettings(float f, float f2) {
        return 0.0f;
    }

    private float l11l1l1l1IlIIIl11Illl1l() {
        if (this.nX == null) {
            return 1.0f;
        }
        float f = Math.clamp((float)(System.currentTimeMillis() - this.nY) / this.nU, 0.0f, 1.0f);
        return f * f * (3.0f - 2.0f * f);
    }

    private static float l1I1IlllIlI(NumberSetting ilIlIlIIIll1l1lIlIllII1) {
        return ilIlIlIIIll1l1lIlIllII1.IlIIl1IIl1IlI1IIl1Il1() / 100.0f;
    }

    private void IIll1lIII() {
        boolean bl = this.lIIl11lIlI();
        if (bl == this.oJ) {
            return;
        }
        long tracers = System.currentTimeMillis();
        this.oz = this.ll11ll1ll11IlllI1I1I1l11IIl();
        this.ow = this.I1II1llI11l();
        this.oA = tracers;
        this.ox = tracers;
        this.oJ = bl;
        if (bl) {
            this.nX = null;
            this.nW = this.l1lI11ll1II1I11l1111lI1();
            WeatherPresets.l1I1IlllIlI l1I1IlllIlI2 = this.IllI1lI111llIIlII1IlllIIl1Ill();
            this.nV = l1I1IlllIlI2 != null ? l1I1IlllIlI2.Il1IIlIllIIII1IlllIll11() : Long.MIN_VALUE;
            this.ot = Float.NaN;
            return;
        }
        if (this.oK) {
            this.oK = false;
            WorldSeasons.mf.I1ll11II111lIIIll11111II();
        }
        this.oi = null;
        this.ok = Integer.MIN_VALUE;
        this.og.clear();
        lI11l1IIl1II11l11lI11.Animation(null, 0);
        this.oo = Float.NaN;
    }

    private ModeSetting l1I1IlllIlI(III1l1lIl1lI1Il11l1 iII1l1lIl1lI1Il11l1) {
        if (__avt == 23070) {
            return switch (iII1l1lIl1lI1Il11l1) {
                default -> throw new MatchException(null, null);
                case III1l1lIl1lI1Il11l1.aad -> this.nv;
                case III1l1lIl1lI1Il11l1.aae -> this.nw;
                case III1l1lIl1lI1Il11l1.aaf -> this.nx;
                case III1l1lIl1lI1Il11l1.aag -> this.ny;
            };
        }
        throw new IllegalStateException();
    }

    public float l1II1lII1III1lII() {
        return this.l1IlIIIllllII1II1();
    }

    private II1IIll1IlI1llII1lIlI1I1 CloudPresence(Vec3d vec3d) {
        ClientWorld clientWorld = WorldWeather.GC.world;
        if (clientWorld != this.oj) {
            this.oi = null;
            this.oj = clientWorld;
            this.og.clear();
            lll1lI1I1l1l.ll1lI1l111lllllI1();
            this.oq = Float.NaN;
        }
        if (clientWorld == null) {
            return null;
        }
        int n = (int)Math.floor(vec3d.x);
        int n2 = (int)Math.floor(vec3d.z);
        long tracers = System.currentTimeMillis();
        if (this.oi == null) {
            this.oi = II1IIll1IlI1llII1lIlI1I1.II1Il11l111II11IIl((World)clientWorld, n, n2, 52);
            this.om = tracers;
        } else if (tracers - this.om > 2000L) {
            this.oi.II1Il11l111II11IIl(clientWorld, n, n2);
            this.om = tracers;
        } else if (n != this.ok || n2 != this.ol) {
            this.oi.l1I1IlllIlI(clientWorld, n, n2);
        }
        lll1lI1I1l1l.II1Il11l111II11IIl(clientWorld, this.oi);
        this.ok = n;
        this.ol = n2;
        return this.oi;
    }

    @Override
    public List<Setting> getSettings() {
        return List.of(this.mode, this.nv, this.nw, this.nx, this.ny, this.snowKind, this.blizzard, this.autoInterval, this.water, this.drops, this.wind, this.windDir, this.storm, this.snowDepth, this.fogRange, this.mist, this.haze, this.reflect);
    }

    public II1IIll1IlI1llII1lIlI1I1 lllIIlIllIl1I11l1IIlI() {
        return this.oj == WorldWeather.GC.world && this.l1IlIIIllllII1II1() > 0.01f ? this.oi : null;
    }

    private boolean I11I1lI1I1lI1I1l11l11l1II() {
        return this.l1lI11ll1II1I11l1111lI1().ajz;
    }

    private static int __aetherealVaultGate() {
        return 23070;
    }

    public void IllI1l111lI1l11llI1l1() {
        this.IIll1lIII();
        this.IlIll1ll1lI1l1111l1();
        this.IlI1lI1lIIIII1llIl11I1llIl();
        this.lII1lll1l1l1l111();
    }

    public float Il11l111IIIl() {
        return this.oK ? 0.85f : 0.0f;
    }

    private static float Il1lI1l1I1II1I1IIIllI(float f, float f2) {
        if (f2 <= 0.0f) {
            return 0.0f;
        }
        int n = (int)Math.floor(f * f2);
        float f3 = 0.0f;
        for (int i = n - 1; i <= n; ++i) {
            float f4 = ((float)i + JumpCircleRenderer.II1Il11l111II11IIl(118049640925L, i, 0)) / f2;
            float f5 = f - f4;
            if (f5 < 0.0f) continue;
            float f6 = 0.35f + 0.65f * JumpCircleRenderer.II1Il11l111II11IIl(118049640925L, i, 1);
            float f7 = WorldWeather.ConfigManager(f5, 0.09f) + WorldWeather.ConfigManager(f5 - 0.13f, 0.17f) * 0.65f;
            f3 = Math.max(f3, Math.min(1.0f, f7) * f6);
        }
        return f3;
    }

    @Override
    public ModulePreviewStage.Kind previewKind_R1() {
        return ModulePreviewStage.Kind.WORLD_WEATHER;
    }

    private WeatherPresets.l1I1IlllIlI IllI1lI111llIIlII1IlllIIl1Ill() {
        III1l1lIl1lI1Il11l1 iII1l1lIl1lI1Il11l1 = this.Illll1llIl1llIl1();
        if (iII1l1lIl1lI1Il11l1 != null) {
            int n = this.l1I1IlllIlI(iII1l1lIl1lI1Il11l1).getIndex();
            if (n == 0) {
                return this.lIlIlIl1lI1l11lIl1ll();
            }
            if (this.oC == null || this.oD != iII1l1lIl1lI1Il11l1 || this.oE != n) {
                this.oC = WeatherPresets.IllI1l1l1(iII1l1lIl1lI1Il11l1, n - 1);
                this.oD = iII1l1lIl1lI1Il11l1;
                this.oE = n;
            }
            return this.oC;
        }
        return this.mode.getIndex() == 0 ? this.lIlIlIl1lI1l11lIl1ll() : null;
    }

    private static float smoothstep(float f, float f2, float f3) {
        float f4 = Math.clamp((f3 - f) / (f2 - f), 0.0f, 1.0f);
        return f4 * f4 * (3.0f - 2.0f * f4);
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    public void l1I1IlllIlI(Matrix4f matrix4f) {
        if (!this.II1111Il1Il1l1l11I11IIIl11I()) {
            return;
        }
        float f = this.l1IlIIIllllII1II1();
        MatrixStack matrixStack = this.oh;
        matrixStack.loadIdentity();
        matrixStack.multiplyPositionMatrix((Matrix4fc)matrix4f);
        l1111IIIII1l l1111IIIII1l2 = this.IlllIl11I1lI1I111();
        Camera camera = WorldWeather.GC.getEntityRenderDispatcher().camera;
        Vec3d vec3d = camera.getCameraPos();
        II1IIll1IlI1llII1lIlI1I1 iI1IIll1IlI1llII1lIlI1I1 = this.CloudPresence(vec3d);
        if (iI1IIll1IlI1llII1lIlI1I1 == null) {
            return;
        }
        float f2 = this.ll11IIII11lI1Il1llllI1lI();
        long tracers = System.currentTimeMillis();
        this.oe.II1Il11l111II11IIl(camera, 0.0f);
        this.og.II1Il11l111II11IIl(WorldWeather.GC.world, WorldWeather.GC.world.getPlayers(), l1111IIIII1l2, tracers, iI1IIll1IlI1llII1lIlI1I1, vec3d.x, vec3d.z);
        IlI1IlI1lIIlll1.IIIlIIllI1I1lI111I11lIl1lIIl(WorldWeather.l1I1IlllIlI(this.reflect));
        IlI1IlI1lIIlll1.II1Il11l111II11IIl(vec3d, l1111IIIII1l2, l1111IIIII1l2.ajt);
        if (IIIIII11l1IIl1l11lI1l1ll.isVisible()) {
            IIIIII11l1IIl1l11lI1l1ll.II1Il11l111II11IIl(this.oe);
        } else {
            this.II1Il11l111II11IIl(vec3d, l1111IIIII1l2);
            lI11l1IIl1II11l11lI11.II1Il11l111II11IIl(this.oe, iI1IIll1IlI1llII1lIlI1I1, l1111IIIII1l2, f, this.og, tracers, vec3d.x, vec3d.y, vec3d.z, WorldWeather.l1I1IlllIlI(this.snowDepth));
        }
        this.og.II1Il11l111II11IIl(this.oe, l1111IIIII1l2, f, tracers, vec3d.x, vec3d.y, vec3d.z);
        WeatherRenderer.II1Il11l111II11IIl(this.oe, iI1IIll1IlI1llII1lIlI1I1, l1111IIIII1l2, this.Illll1llIl1llIl1(), WorldSeasons.mf.active() ? 1.0f : 0.0f, this.IlIlI1111lI1IIl1lIll1l1II1Ill1(), vec3d.x, vec3d.y, vec3d.z);
        if (!this.II1I1II1l11lIlIIllIll1ll()) {
            llIIl1lllllII.II1Il11l111II11IIl(this.oe, iI1IIll1IlI1llII1lIlI1I1, l1111IIIII1l2, f, f2, vec3d.x, vec3d.y, vec3d.z);
        }
        l1111IIIII1l l1111IIIII1l3 = this.nX;
        l1111IIIII1l l1111IIIII1l4 = this.nN;
        double range = this.IlIlI1111lI1IIl1lIll1l1II1Ill1();
        if (l1111IIIII1l3 != null && l1111IIIII1l4 != null && l1111IIIII1l3.ajm != l1111IIIII1l4.ajm) {
            float f3 = this.l11l1l1l1IlIIIl11Illl1l();
            IlI1IllI111lllllIIlllIll.II1Il11l111II11IIl(this.oe, iI1IIll1IlI1llII1lIlI1I1, l1111IIIII1l3, f * (1.0f - f3), range, vec3d.x, vec3d.y, vec3d.z);
            IlI1IllI111lllllIIlllIll.II1Il11l111II11IIl(this.oe, iI1IIll1IlI1llII1lIlI1I1, l1111IIIII1l4, f * f3, range, vec3d.x, vec3d.y, vec3d.z);
        } else {
            IlI1IllI111lllllIIlllIll.II1Il11l111II11IIl(this.oe, iI1IIll1IlI1llII1lIlI1I1, l1111IIIII1l2, f, range, vec3d.x, vec3d.y, vec3d.z);
        }
        l1I1IlIlI11III1l111IllI11llIll.I1lIIII1III1lIlIl1l(null);
        Matrix4fStack matrix4fStack = RenderSystem.getModelViewStack();
        matrix4fStack.pushMatrix();
        matrix4fStack.identity();
        try {
            if (!IIIIII11l1IIl1l11lI1l1ll.isVisible()) {
                IlI1IlI1lIIlll1.l1lll11l1l(matrixStack);
            }
            this.oe.l1lll11l1l(matrixStack);
        }
        finally {
            matrix4fStack.popMatrix();
        }
    }

    private WeatherPresets.l1I1IlllIlI lIlIlIl1lI1l11lIl1ll() {
        III1l1lIl1lI1Il11l1 iII1l1lIl1lI1Il11l1 = this.Illll1llIl1llIl1();
        if (iII1l1lIl1lI1Il11l1 == null) {
            iII1l1lIl1lI1Il11l1 = III1l1lIl1lI1Il11l1.II1lIIllI1l1IIlIIII(LocalDate.now().getMonthValue());
        }
        float f = this.autoInterval.IlIIl1IIl1IlI1IIl1Il1();
        double range = this.IlIlI1111lI1IIl1lIll1l1II1Ill1();
        long tracers = (long)Math.floor(range / Math.max(30.0, (double)f * 60.0));
        if (this.oF == null || this.oF.Il1IIlIllIIII1IlllIll11() != tracers || this.oG != iII1l1lIl1lI1Il11l1 || this.oH != f) {
            this.oF = WeatherPresets.II1Il11l111II11IIl(iII1l1lIl1lI1Il11l1, this.I11IlII1l1lIIIlIl1II1llllll1(), range, f);
            this.oG = iII1l1lIl1lI1Il11l1;
            this.oH = f;
        }
        return this.oF;
    }

    private static boolean IlIlII1l1lI1I1l1III1llllI1111(BlockState blockState) {
        return blockState.isIn(BlockTags.DIRT) || blockState.isOf(Blocks.FARMLAND) || blockState.isOf(Blocks.DIRT_PATH) || blockState.getSoundGroup() == BlockSoundGroup.GRASS;
    }

    public float Il11ll1I11l1llIII1l1IlIll1() {
        this.IIll1lIII();
        return this.I1II1llI11l();
    }

    public l1111IIIII1l I1II11IlIl1Il1II(float f) {
        l1111IIIII1l l1111IIIII1l2 = this.l1lI11ll1II1I11l1111lI1();
        III1l1lIl1lI1Il11l1 iII1l1lIl1lI1Il11l1 = this.I1III111lllIl1l11llIlIll1();
        float f2 = iII1l1lIl1lI1Il11l1 == null ? f : iII1l1lIl1lI1Il11l1.HookManager(f);
        return l1111IIIII1l2.II1Il11l111II11IIl(ll1l1I1ll111lll1l.lllllll1II111IlII1(f2, this.l1l1llII11Il11lI11II1lIIlI()), this.IllIlI1llIlI111Ill(), this.EventDirection(f));
    }

    public float IIl111l1IIl11I1IIII11(float f) {
        return Float.isNaN(this.oo) ? f : this.oo;
    }

    public float l11lllIlII1Il1lIll1l1l1Il1lI1() {
        return WorldWeather.Il1lI1l1I1II1I1IIIllI(this.ll11IIII11lI1Il1llllI1lI(), this.IlllIl11I1lI1I111().ajd) * this.l1IlIIIllllII1II1();
    }
}

