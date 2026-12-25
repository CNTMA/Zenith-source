/*
 * Decompiled with CFR 0.152.
 */
package org.zenith;

import org.zenith.III1l1lIl1lI1Il11l1;

public final class IIIlI1lI11l1111IlIl11 {
    private static final int[] aal;
    private static final int aam = 15254586;
    private static final int aan = 12034650;
    private static final int aao = 10185268;
    private static final int aap = 8834110;
    private static final int aaq = 8245064;
    private static final int aar = 10409556;
    private static final int aas = 4099870;
    private static final int aat = 6268468;
    private static final int aau = 14215388;
    private static final int aav = 13821144;
    private static final int aaw = 7310458;
    private static final int __avt = 23070;

    public static int II1Il11l111II11IIl(III1l1lIl1lI1Il11l1 iII1l1lIl1lI1Il11l1, double range, double d2, long tracers) {
        float f = IIIlI1lI11l1111IlIl11.lIIl11l111lIIl1ll(tracers, 1);
        if (iII1l1lIl1lI1Il11l1 == III1l1lIl1lI1Il11l1.aag) {
            int n = IIIlI1lI11l1111IlIl11.I1lIl1lIIl1l111lllIlIIlIIlI1(range, d2);
            int n2 = aal[(int)(IIIlI1lI11l1111IlIl11.lIIl11l111lIIl1ll(tracers, 2) * (float)aal.length) % aal.length];
            int n3 = IIIlI1lI11l1111IlIl11.I1l11IIlIIIll1l1lI1II(n, n2, 0.35f + 0.3f * f);
            return IIIlI1lI11l1111IlIl11.I1l11IIlIIIll1l1lI1II(n3, 7227940, 0.12f + 0.2f * IIIlI1lI11l1111IlIl11.lIIl11l111lIIl1ll(tracers, 3));
        }
        if (iII1l1lIl1lI1Il11l1 == III1l1lIl1lI1Il11l1.aae) {
            return IIIlI1lI11l1111IlIl11.I1l11IIlIIIll1l1lI1II(0xFFF4F6, 16103628, f);
        }
        if (iII1l1lIl1lI1Il11l1 == III1l1lIl1lI1Il11l1.aaf) {
            return IIIlI1lI11l1111IlIl11.I1l11IIlIIIll1l1lI1II(4099870, 9285699, f * 0.6f);
        }
        return IIIlI1lI11l1111IlIl11.I1l11IIlIIIll1l1lI1II(9202244, 6178352, f);
    }

    public static int II1Il11l111II11IIl(III1l1lIl1lI1Il11l1 iII1l1lIl1lI1Il11l1, int n) {
        return iII1l1lIl1lI1Il11l1 == III1l1lIl1lI1Il11l1.aag ? IIIlI1lI11l1111IlIl11.I1l11IIlIIIll1l1lI1II(n, 10185268, 0.55f) : (iII1l1lIl1lI1Il11l1 == III1l1lIl1lI1Il11l1.aad ? IIIlI1lI11l1111IlIl11.I1l11IIlIIIll1l1lI1II(n, 13821144, 0.6f) : n);
    }

    static {
        __avt = IIIlI1lI11l1111IlIl11.__aetherealVaultGate();
        aal = new int[]{11547676, 13653546, 14711330, 15114540, 14336060, 10250798, 10790970};
    }

    public static int lIIl11l111lIIl1ll(III1l1lIl1lI1Il11l1 iII1l1lIl1lI1Il11l1, double range, double d2, long tracers) {
        return 0;
    }

    public static float I111IIll11l(double range, double d2) {
        int n = (int)Math.floor(range);
        int n2 = (int)Math.floor(d2);
        float f = (float)(range - (double)n);
        float f2 = (float)(d2 - (double)n2);
        f = f * f * (3.0f - 2.0f * f);
        f2 = f2 * f2 * (3.0f - 2.0f * f2);
        float f3 = IIIlI1lI11l1111IlIl11.llII1lI1I1l(n, n2);
        float f4 = IIIlI1lI11l1111IlIl11.llII1lI1I1l(n + 1, n2);
        float f5 = IIIlI1lI11l1111IlIl11.llII1lI1I1l(n, n2 + 1);
        float f6 = IIIlI1lI11l1111IlIl11.llII1lI1I1l(n + 1, n2 + 1);
        return (f3 + (f4 - f3) * f) * (1.0f - f2) + (f5 + (f6 - f5) * f) * f2;
    }

    public static int II1Il11l111II11IIl(III1l1lIl1lI1Il11l1 iII1l1lIl1lI1Il11l1, int n, double range, double d2, float f) {
        if (__avt == 23070) {
            return switch (iII1l1lIl1lI1Il11l1) {
                default -> throw new MatchException(null, null);
                case III1l1lIl1lI1Il11l1.aae -> IIIlI1lI11l1111IlIl11.I1l11IIlIIIll1l1lI1II(n, 8834110, 0.45f);
                case III1l1lIl1lI1Il11l1.aaf -> IIIlI1lI11l1111IlIl11.I1l11IIlIIIll1l1lI1II(n, 4099870, 0.3f);
                case III1l1lIl1lI1Il11l1.aag -> IIIlI1lI11l1111IlIl11.I1l11IIlIIIll1l1lI1II(n, IIIlI1lI11l1111IlIl11.I1lIl1lIIl1l111lllIlIIlIIlI1(range, d2), 0.9f * IIIlI1lI11l1111IlIl11.llI11Il1II1ll1I1IIIII11(f));
                case III1l1lIl1lI1Il11l1.aad -> IIIlI1lI11l1111IlIl11.I1l11IIlIIIll1l1lI1II(n, 13821144, 0.85f);
            };
        }
        throw new IllegalStateException();
    }

    public static float lIIl11l111lIIl1ll(long tracers, int n) {
        long l2 = tracers * -7046029254386353131L + (long)n * -3335678366873096957L;
        l2 ^= l2 >>> 33;
        l2 *= -49064778989728563L;
        l2 ^= l2 >>> 33;
        return (float)(l2 >>> 40) / 1.6777216E7f;
    }

    private static int __aetherealVaultGate() {
        return 23070;
    }

    public static int II1Il11l111II11IIl(III1l1lIl1lI1Il11l1 iII1l1lIl1lI1Il11l1, int n, double range, double d2) {
        return switch (iII1l1lIl1lI1Il11l1) {
            default -> throw new MatchException(null, null);
            case III1l1lIl1lI1Il11l1.aae -> IIIlI1lI11l1111IlIl11.I1l11IIlIIIll1l1lI1II(n, 10409556, 0.55f);
            case III1l1lIl1lI1Il11l1.aaf -> n;
            case III1l1lIl1lI1Il11l1.aag -> IIIlI1lI11l1111IlIl11.I1l11IIlIIIll1l1lI1II(15254586, 14264372, IIIlI1lI11l1111IlIl11.I111IIll11l(range * 0.09, d2 * 0.09) * 0.6f);
            case III1l1lIl1lI1Il11l1.aad -> IIIlI1lI11l1111IlIl11.I1l11IIlIIIll1l1lI1II(n, 13821144, 0.85f);
        };
    }

    private IIIlI1lI11l1111IlIl11() {
    }

    private static int I1lIl1lIIl1l111lllIlIIlIIlI1(double range, double d2) {
        float f = IIIlI1lI11l1111IlIl11.I111IIll11l(range / 13.0, d2 / 13.0) * 0.75f + IIIlI1lI11l1111IlIl11.I111IIll11l(range / 4.5 + 31.0, d2 / 4.5 - 11.0) * 0.25f;
        float f2 = Math.clamp(f, 0.0f, 0.9999f) * (float)(aal.length - 1);
        int n = (int)f2;
        return IIIlI1lI11l1111IlIl11.I1l11IIlIIIll1l1lI1II(aal[n], aal[n + 1], f2 - (float)n);
    }

    public static int I1l11IIlIIIll1l1lI1II(int n, int n2, float f) {
        float f2 = Math.clamp(f, 0.0f, 1.0f);
        int n3 = Math.round((float)(n >> 16 & 0xFF) + (float)((n2 >> 16 & 0xFF) - (n >> 16 & 0xFF)) * f2);
        int n4 = Math.round((float)(n >> 8 & 0xFF) + (float)((n2 >> 8 & 0xFF) - (n >> 8 & 0xFF)) * f2);
        int n5 = Math.round((float)(n & 0xFF) + (float)((n2 & 0xFF) - (n & 0xFF)) * f2);
        return n & 0xFF000000 | n3 << 16 | n4 << 8 | n5;
    }

    public static int l1I1IlllIlI(III1l1lIl1lI1Il11l1 iII1l1lIl1lI1Il11l1, int n) {
        return iII1l1lIl1lI1Il11l1 == III1l1lIl1lI1Il11l1.aad ? IIIlI1lI11l1111IlIl11.I1l11IIlIIIll1l1lI1II(n, 7310458, 0.6f) : (iII1l1lIl1lI1Il11l1 == III1l1lIl1lI1Il11l1.aae ? IIIlI1lI11l1111IlIl11.I1l11IIlIIIll1l1lI1II(n, 6200396, 0.25f) : n);
    }

    private static float llII1lI1I1l(int n, int n2) {
        long tracers = (long)n * -7046029254386353131L ^ (long)n2 * -4417276706812531889L ^ 0x5EA5011DL;
        tracers ^= tracers >>> 31;
        tracers *= -4658895280553007687L;
        tracers ^= tracers >>> 27;
        return (float)(tracers >>> 40) / 1.6777216E7f;
    }

    private static float llI11Il1II1ll1I1IIIII11(float f) {
        return 1.0f - 0.7f * Math.clamp((f - 0.85f) / 0.25f, 0.0f, 1.0f);
    }

    public static int l1I1IlllIlI(III1l1lIl1lI1Il11l1 iII1l1lIl1lI1Il11l1, int n, double range, double d2, float f) {
        if (__avt == 23070) {
            return switch (iII1l1lIl1lI1Il11l1) {
                default -> throw new MatchException(null, null);
                case III1l1lIl1lI1Il11l1.aae -> IIIlI1lI11l1111IlIl11.I1l11IIlIIIll1l1lI1II(n, 8245064, 0.38f);
                case III1l1lIl1lI1Il11l1.aaf -> IIIlI1lI11l1111IlIl11.I1l11IIlIIIll1l1lI1II(n, 6268468, 0.22f);
                case III1l1lIl1lI1Il11l1.aag -> IIIlI1lI11l1111IlIl11.I1l11IIlIIIll1l1lI1II(n, 12034650, (0.35f + 0.3f * IIIlI1lI11l1111IlIl11.I111IIll11l(range * 0.11 + 17.0, d2 * 0.11 - 5.0)) * IIIlI1lI11l1111IlIl11.llI11Il1II1ll1I1IIIII11(f));
                case III1l1lIl1lI1Il11l1.aad -> IIIlI1lI11l1111IlIl11.I1l11IIlIIIll1l1lI1II(n, 14215388, 0.85f);
            };
        }
        throw new IllegalStateException();
    }
}

