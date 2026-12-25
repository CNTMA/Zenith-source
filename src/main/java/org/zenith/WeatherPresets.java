/*
 * Decompiled with CFR 0.152.
 */
package org.zenith;

import java.lang.invoke.MethodHandle;
import java.lang.runtime.ObjectMethods;
import org.zenith.III1l1lIl1lI1Il11l1;
import org.zenith.IIIlI1lI11l1111IlIl11;
import org.zenith.l1111IIIII1l;

public final class WeatherPresets {
    private static final int aaO = 0;
    private static final int aaP = 1;
    private static final int aaQ = 2;
    private static final II1Il11l111II11IIl[] aaR;
    private static final II1Il11l111II11IIl[] aaS;
    private static final II1Il11l111II11IIl[] aaT;
    private static final II1Il11l111II11IIl[] aaU;
    private static final int __avt = 23070;

    static {
        __avt = WeatherPresets.__aetherealVaultGate();
        aaR = new II1Il11l111II11IIl[]{new II1Il11l111II11IIl("frost", l1111IIIII1l.ajI, 0.0f, 0.6f, false, 30.0f, 0), new II1Il11l111II11IIl("snowfall", l1111IIIII1l.ajI, 1.0f, 1.0f, false, 32.0f, 0), new II1Il11l111II11IIl("heavy_snow", l1111IIIII1l.ajI, 1.7f, 1.4f, false, 12.0f, 0), new II1Il11l111II11IIl("blizzard", l1111IIIII1l.ajJ, 1.0f, 1.0f, false, 11.0f, 0), new II1Il11l111II11IIl("frost_fog", l1111IIIII1l.ajN, 0.0f, 0.4f, false, 9.0f, 1)};
        aaS = new II1Il11l111II11IIl[]{new II1Il11l111II11IIl("clear", l1111IIIII1l.ajL, 0.0f, 1.0f, false, 30.0f, 0), new II1Il11l111II11IIl("cloudy", l1111IIIII1l.ajM, 0.0f, 1.1f, false, 16.0f, 0), new II1Il11l111II11IIl("drizzle", l1111IIIII1l.ajH, 0.55f, 0.9f, false, 20.0f, 0), new II1Il11l111II11IIl("rain", l1111IIIII1l.ajG, 1.0f, 1.1f, false, 13.0f, 0), new II1Il11l111II11IIl("thunder", l1111IIIII1l.ajG, 1.3f, 1.5f, true, 7.0f, 2), new II1Il11l111II11IIl("fog", l1111IIIII1l.ajK, 0.0f, 0.5f, false, 9.0f, 1)};
        aaT = new II1Il11l111II11IIl[]{new II1Il11l111II11IIl("clear", l1111IIIII1l.ajL, 0.0f, 0.8f, false, 40.0f, 0), new II1Il11l111II11IIl("heat", l1111IIIII1l.ajL, 0.0f, 0.4f, false, 12.0f, 2), new II1Il11l111II11IIl("cloudy", l1111IIIII1l.ajM, 0.0f, 1.0f, false, 12.0f, 0), new II1Il11l111II11IIl("shower", l1111IIIII1l.ajG, 1.4f, 1.2f, false, 8.0f, 2), new II1Il11l111II11IIl("thunder", l1111IIIII1l.ajG, 1.4f, 1.6f, true, 15.0f, 2), new II1Il11l111II11IIl("drizzle", l1111IIIII1l.ajH, 0.4f, 0.7f, false, 5.0f, 0), new II1Il11l111II11IIl("fog", l1111IIIII1l.ajK, 0.0f, 0.3f, false, 4.0f, 1)};
        aaU = new II1Il11l111II11IIl[]{new II1Il11l111II11IIl("clear", l1111IIIII1l.ajL, 0.0f, 1.1f, false, 16.0f, 0), new II1Il11l111II11IIl("overcast", l1111IIIII1l.ajM, 0.0f, 1.4f, false, 24.0f, 0), new II1Il11l111II11IIl("drizzle", l1111IIIII1l.ajH, 0.45f, 1.0f, false, 18.0f, 0), new II1Il11l111II11IIl("rain", l1111IIIII1l.ajG, 0.9f, 1.3f, false, 20.0f, 0), new II1Il11l111II11IIl("storm", l1111IIIII1l.ajG, 1.3f, 1.8f, true, 5.0f, 0), new II1Il11l111II11IIl("fog", l1111IIIII1l.ajK, 0.0f, 0.5f, false, 17.0f, 1)};
    }

    private static float II1Il11l111II11IIl(II1Il11l111II11IIl iI1Il11l111II11IIl, float f) {
        return switch (iI1Il11l111II11IIl.lIlll11l1lll()) {
            case 1 -> iI1Il11l111II11IIl.l111lll11I1I() * (f >= 4.0f && f <= 9.5f ? 3.0f : 0.5f);
            case 2 -> iI1Il11l111II11IIl.l111lll11I1I() * (f >= 12.5f && f <= 19.5f ? 2.0f : 0.6f);
            default -> iI1Il11l111II11IIl.l111lll11I1I();
        };
    }

    private static int __aetherealVaultGate() {
        return 23070;
    }

    public static II1Il11l111II11IIl[] l1lll11l1l(III1l1lIl1lI1Il11l1 iII1l1lIl1lI1Il11l1) {
        if (__avt == 23070) {
            return switch (iII1l1lIl1lI1Il11l1) {
                default -> throw new MatchException(null, null);
                case III1l1lIl1lI1Il11l1.aad -> aaR;
                case III1l1lIl1lI1Il11l1.aae -> aaS;
                case III1l1lIl1lI1Il11l1.aaf -> aaT;
                case III1l1lIl1lI1Il11l1.aag -> aaU;
            };
        }
        throw new IllegalStateException();
    }

    public static String[] lIIl11l111lIIl1ll(III1l1lIl1lI1Il11l1 iII1l1lIl1lI1Il11l1) {
        if (__avt == 23070) {
            II1Il11l111II11IIl[] iI1Il11l111II11IIlArray = WeatherPresets.l1lll11l1l(iII1l1lIl1lI1Il11l1);
            String[] stringArray = new String[iI1Il11l111II11IIlArray.length + 1];
            stringArray[0] = "module.weather.mode.auto";
            for (int i = 0; i < iI1Il11l111II11IIlArray.length; ++i) {
                stringArray[i + 1] = "module.weather.kind." + iI1Il11l111II11IIlArray[i].key();
            }
            return stringArray;
        }
        throw new IllegalStateException();
    }

    public static l1I1IlllIlI IllI1l1l1(III1l1lIl1lI1Il11l1 iII1l1lIl1lI1Il11l1, int n) {
        II1Il11l111II11IIl[] iI1Il11l111II11IIlArray = WeatherPresets.l1lll11l1l(iII1l1lIl1lI1Il11l1);
        II1Il11l111II11IIl iI1Il11l111II11IIl = iI1Il11l111II11IIlArray[Math.clamp((long)n, 0, iI1Il11l111II11IIlArray.length - 1)];
        long tracers = -1000000L - (long)iII1l1lIl1lI1Il11l1.ordinal() * 100L - (long)n;
        return new l1I1IlllIlI(iI1Il11l111II11IIl.key(), iI1Il11l111II11IIl.l1lI11ll1II1I11l1111lI1(), iI1Il11l111II11IIl.llI1l1l1lII1ll11I(), iI1Il11l111II11IIl.II1lllll1Il1III1IlII1lIIIll1I(), iI1Il11l111II11IIl.l11I1lIl111II1I11l11I11(), IIIlI1lI11l1111IlIl11.lIIl11l111lIIl1ll(tracers, 1), tracers);
    }

    private WeatherPresets() {
    }

    public static l1I1IlllIlI II1Il11l111II11IIl(III1l1lIl1lI1Il11l1 iII1l1lIl1lI1Il11l1, float f, double range, float f2) {
        double d2 = Math.max(30.0, (double)f2 * 60.0);
        long tracers = (long)Math.floor(range / d2);
        II1Il11l111II11IIl[] iI1Il11l111II11IIlArray = WeatherPresets.l1lll11l1l(iII1l1lIl1lI1Il11l1);
        long l2 = tracers * -7046029254386353131L + (long)iII1l1lIl1lI1Il11l1.ordinal() * 7146057691288625177L;
        float f3 = 0.0f;
        for (II1Il11l111II11IIl iI1Il11l111II11IIl : iI1Il11l111II11IIlArray) {
            f3 += WeatherPresets.II1Il11l111II11IIl(iI1Il11l111II11IIl, f);
        }
        float f4 = IIIlI1lI11l1111IlIl11.lIIl11l111lIIl1ll(l2, 0) * f3;
        II1Il11l111II11IIl iI1Il11l111II11IIl = iI1Il11l111II11IIlArray[iI1Il11l111II11IIlArray.length - 1];
        for (II1Il11l111II11IIl iI1Il11l111II11IIl2 : iI1Il11l111II11IIlArray) {
            if (!((f4 -= WeatherPresets.II1Il11l111II11IIl(iI1Il11l111II11IIl2, f)) <= 0.0f)) continue;
            iI1Il11l111II11IIl = iI1Il11l111II11IIl2;
            break;
        }
        return new l1I1IlllIlI(iI1Il11l111II11IIl.key(), iI1Il11l111II11IIl.l1lI11ll1II1I11l1111lI1(), iI1Il11l111II11IIl.llI1l1l1lII1ll11I(), iI1Il11l111II11IIl.II1lllll1Il1III1IlII1lIIIll1I(), iI1Il11l111II11IIl.l11I1lIl111II1I11l11I11(), IIIlI1lI11l1111IlIl11.lIIl11l111lIIl1ll(l2, 1), tracers);
    }

    public static final class II1Il11l111II11IIl
    {
        private final String aaW;
        private final l1111IIIII1l aaX;
        private final float aaY;
        private final float aaZ;
        private final boolean aba;
        private final float abb;
        private final int abc;
        private static final int __avt = 23070;

        public float llI1l1l1lII1ll11I() {
            return this.aaY;
        }

        public int lIlll11l1lll() {
            return this.abc;
        }

        public l1111IIIII1l l1lI11ll1II1I11l1111lI1() {
            return this.aaX;
        }

        public float l111lll11I1I() {
            return this.abb;
        }

        public II1Il11l111II11IIl(String string, l1111IIIII1l l1111IIIII1l2, float f, float f2, boolean bl, float f3, int n) {
            this.aaW = string;
            this.aaX = l1111IIIII1l2;
            this.aaY = f;
            this.aaZ = f2;
            this.aba = bl;
            this.abb = f3;
            this.abc = n;
        }

        public boolean l11I1lIl111II1I11l11I11() {
            return this.aba;
        }

        public String key() {
            return this.aaW;
        }

        private static int __aetherealVaultGate() {
            return 23070;
        }

        public float II1lllll1Il1III1IlII1lIIIll1I() {
            return this.aaZ;
        }

        public void llI1l1l1lII1ll11I_R1() {
        }
    }

    public static final class l1I1IlllIlI
    {
        private final String abd;
        private final l1111IIIII1l abe;
        private final float abf;
        private final float abg;
        private final boolean abh;
        private final float abi;
        private final long abj;
        private static final int __avt = 23070;

        public float II1lllll1Il1III1IlII1lIIIll1I() {
            return this.abg;
        }

        public float key() {
            return 0.0f;
        }

        public long Il1IIlIllIIII1IlllIll11() {
            return this.abj;
        }

        public float Il1I1II11lII11llllIl1111lI1() {
            return this.abi;
        }

        public l1I1IlllIlI(String string, l1111IIIII1l l1111IIIII1l2, float f, float f2, boolean bl, float f3, long tracers) {
            this.abd = string;
            this.abe = l1111IIIII1l2;
            this.abf = f;
            this.abg = f2;
            this.abh = bl;
            this.abi = f3;
            this.abj = tracers;
        }

        public l1111IIIII1l l1lI11ll1II1I11l1111lI1() {
            return this.abe;
        }

        public String key_R1() {
            return this.abd;
        }

        public boolean l11I1lIl111II1I11l11I11() {
            return this.abh;
        }

        private static int __aetherealVaultGate() {
            return 23070;
        }

        public float llI1l1l1lII1ll11I() {
            return this.abf;
        }
    }
}

