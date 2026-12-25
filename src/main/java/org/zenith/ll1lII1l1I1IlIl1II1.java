/*
 * Decompiled with CFR 0.152.
 */
package org.zenith;

import org.zenith.Ill1lI1III11I111IlIIl;
import org.zenith.lI1lIIlIIll1;

public final class ll1lII1l1I1IlIl1II1 {
    private static final float[] lll1Illllll1ll;
    private static final float[] l1IIlIl11Il1II;
    private static final float[] I1I1111lIlll1III11IlI1l1l;
    private static final float[] IlIII1I1IlIlIIl11lIlI;
    private static final float[] II1llI1l1Illl1l1I;
    private static final float[] Illll1Ill1l1I1I1Ill1I;
    private static final float[] l1lllIII111l11I1lI;
    private static final int __avt = 23070;

    public static float IllI1l1l1(Ill1lI1III11I111IlIIl ill1lI1III11I111IlIIl) {
        if (__avt == 23070) {
            return switch (ill1lI1III11I111IlIIl) {
                case Ill1lI1III11I111IlIIl.lllIlIlII11II1, Ill1lI1III11I111IlIIl.IllIl1Il1l -> 0.6f;
                case Ill1lI1III11I111IlIIl.IlIll1I1lIIlll1, Ill1lI1III11I111IlIIl.l1l11Il11I1l1I1I1l1l11II -> 0.5f;
                case Ill1lI1III11I111IlIIl.lI11IIlII1l11IIll11lllI -> 0.9f;
                case Ill1lI1III11I111IlIIl.lIIl11111IIlI1lI1Il1I11lI1 -> 0.7f;
                case Ill1lI1III11I111IlIIl.l1IlllIIIl1II1lllIIIl, Ill1lI1III11I111IlIIl.ll11IllIllI1lllI1 -> 1.5f;
                default -> 0.35f;
            };
        }
        throw new IllegalStateException();
    }

    private static float[] II1Il11l111II11IIl(lI1lIIlIIll1.II1Il11l111II11IIl iI1Il11l111II11IIl, float[] fArray, float[] fArray2) {
        double range = Math.toRadians(iI1Il11l111II11IIl.I1l11l1lI1l1I());
        double d2 = Math.toRadians(iI1Il11l111II11IIl.Il1II1lIlll11II1111II1());
        double d3 = Math.toRadians(iI1Il11l111II11IIl.l11lIIlIIllIllIl());
        float f = (float)Math.sin(range);
        float f2 = (float)Math.cos(range);
        float f3 = (float)Math.sin(d2);
        float f4 = (float)Math.cos(d2);
        float f5 = (float)Math.sin(d3);
        float f6 = (float)Math.cos(d3);
        float f7 = fArray2[0] + (iI1Il11l111II11IIl.IIl11llIllllI1lI11I() ? iI1Il11l111II11IIl.WeatherRenderer() : 0.0f);
        float f8 = fArray2[1] + (iI1Il11l111II11IIl.IIl11llIllllI1lI11I() ? iI1Il11l111II11IIl.WeatherPresets() : 0.0f);
        float f9 = iI1Il11l111II11IIl.IIl11llIllllI1lI11I() ? iI1Il11l111II11IIl.lIl111lll1llIlI() : 0.0f;
        float[] fArray3 = new float[]{Float.MAX_VALUE, Float.MAX_VALUE, Float.MAX_VALUE, -3.4028235E38f, -3.4028235E38f, -3.4028235E38f};
        for (int i = 0; i < 8; ++i) {
            float f10 = fArray[(i & 1) == 0 ? 0 : 3] * iI1Il11l111II11IIl.IIIIII11l1IIl1l11lI1l1ll();
            float f11 = fArray[(i & 2) == 0 ? 1 : 4] * iI1Il11l111II11IIl.I11Il11Il11Il1ll1ll1();
            float f12 = fArray[(i & 4) == 0 ? 2 : 5] * iI1Il11l111II11IIl.lI1I1lIl1llIIIII();
            float f13 = f11 * f2 - f12 * f;
            float f14 = f11 * f + f12 * f2;
            float f15 = f10 * f4 + f14 * f3;
            float f16 = -f10 * f3 + f14 * f4;
            float f17 = f15 * f6 - f13 * f5;
            float f18 = f15 * f5 + f13 * f6;
            fArray3[0] = Math.min(fArray3[0], f7 + f17);
            fArray3[1] = Math.min(fArray3[1], f8 + f18);
            fArray3[2] = Math.min(fArray3[2], f9 + f16);
            fArray3[3] = Math.max(fArray3[3], f7 + f17);
            fArray3[4] = Math.max(fArray3[4], f8 + f18);
            fArray3[5] = Math.max(fArray3[5], f9 + f16);
        }
        return Float.isFinite(fArray3[0]) && Float.isFinite(fArray3[3]) ? fArray3 : null;
    }

    public static lI1lIIlIIll1.II1Il11l111II11IIl II1Il11l111II11IIl(lI1lIIlIIll1.II1Il11l111II11IIl iI1Il11l111II11IIl, Ill1lI1III11I111IlIIl ill1lI1III11I111IlIIl, float[] fArray) {
        float f;
        float f2;
        float[] fArray2 = ll1lII1l1I1IlIl1II1.l1I1IlllIlI(ill1lI1III11I111IlIIl);
        if (fArray2 == null || iI1Il11l111II11IIl == null || iI1Il11l111II11IIl.Il1llI11l1() || fArray == null || fArray.length < 6) {
            return iI1Il11l111II11IIl;
        }
        float[] fArray3 = lI1lIIlIIll1.II1Il11l111II11IIl(ill1lI1III11I111IlIIl.WProf());
        float[] fArray4 = ll1lII1l1I1IlIl1II1.II1Il11l111II11IIl(iI1Il11l111II11IIl, fArray, fArray3);
        if (fArray4 == null) {
            return iI1Il11l111II11IIl;
        }
        float f3 = fArray3[0] + iI1Il11l111II11IIl.WeatherRenderer();
        float f4 = fArray3[1] + iI1Il11l111II11IIl.WeatherPresets();
        float f5 = iI1Il11l111II11IIl.lIl111lll1llIlI();
        float f6 = Math.max(fArray4[3] - fArray4[0], Math.max(fArray4[4] - fArray4[1], fArray4[5] - fArray4[2]));
        float f7 = f2 = f6 > (f = ll1lII1l1I1IlIl1II1.l1lll11l1l(ill1lI1III11I111IlIIl)) && f6 > 1.0E-4f ? f / f6 : 1.0f;
        if (f2 < 1.0f) {
            for (int i = 0; i < 3; ++i) {
                float f8 = i == 0 ? f3 : (i == 1 ? f4 : f5);
                fArray4[i] = f8 + (fArray4[i] - f8) * f2;
                fArray4[i + 3] = f8 + (fArray4[i + 3] - f8) * f2;
            }
        }
        float f9 = ll1lII1l1I1IlIl1II1.IllI1l1l1(ill1lI1III11I111IlIIl);
        float[] fArray5 = new float[3];
        for (int i = 0; i < 3; ++i) {
            float f10 = fArray2[i] - f9;
            float f11 = fArray2[i + 3] + f9;
            if (fArray4[i] > f11) {
                fArray5[i] = f11 - fArray4[i];
                continue;
            }
            if (!(fArray4[i + 3] < f10)) continue;
            fArray5[i] = f10 - fArray4[i + 3];
        }
        if (f2 == 1.0f && fArray5[0] == 0.0f && fArray5[1] == 0.0f && fArray5[2] == 0.0f) {
            return iI1Il11l111II11IIl;
        }
        return new lI1lIIlIIll1.II1Il11l111II11IIl(iI1Il11l111II11IIl.WeatherRenderer() + fArray5[0], iI1Il11l111II11IIl.WeatherPresets() + fArray5[1], iI1Il11l111II11IIl.lIl111lll1llIlI() + fArray5[2], iI1Il11l111II11IIl.I1l11l1lI1l1I(), iI1Il11l111II11IIl.Il1II1lIlll11II1111II1(), iI1Il11l111II11IIl.l11lIIlIIllIllIl(), iI1Il11l111II11IIl.IIIIII11l1IIl1l11lI1l1ll() * f2, iI1Il11l111II11IIl.I11Il11Il11Il1ll1ll1() * f2, iI1Il11l111II11IIl.lI1I1lIl1llIIIII() * f2, iI1Il11l111II11IIl.IIl11llIllllI1lI11I());
    }

    static {
        __avt = ll1lII1l1I1IlIl1II1.__aetherealVaultGate();
        lll1Illllll1ll = new float[]{-0.25f, -0.5f, -0.25f, 0.25f, 0.0f, 0.25f};
        l1IIlIl11Il1II = new float[]{-0.25f, 0.0f, -0.125f, 0.25f, 0.75f, 0.125f};
        I1I1111lIlll1III11IlI1l1l = new float[]{0.25f, 0.0f, -0.125f, 0.5f, 0.75f, 0.125f};
        IlIII1I1IlIlIIl11lIlI = new float[]{-0.5f, 0.0f, -0.125f, -0.25f, 0.75f, 0.125f};
        II1llI1l1Illl1l1I = new float[]{-0.00625f, 0.75f, -0.125f, 0.24375f, 1.5f, 0.125f};
        Illll1Ill1l1I1I1Ill1I = new float[]{-0.24375f, 0.75f, -0.125f, 0.00625f, 1.5f, 0.125f};
        l1lllIII111l11I1lI = new float[]{-0.3f, -0.5f, -0.3f, 0.3f, 1.5f, 0.3f};
    }

    private static int __aetherealVaultGate() {
        return 23070;
    }

    public static float[] l1I1IlllIlI(Ill1lI1III11I111IlIIl ill1lI1III11I111IlIIl) {
        if (__avt == 23070) {
            return switch (ill1lI1III11I111IlIIl) {
                case Ill1lI1III11I111IlIIl.lllIlIlII11II1, Ill1lI1III11I111IlIIl.IlIll1I1lIIlll1 -> lll1Illllll1ll;
                case Ill1lI1III11I111IlIIl.l1l11Il11I1l1I1I1l1l11II, Ill1lI1III11I111IlIIl.IllIl1Il1l, Ill1lI1III11I111IlIIl.lI11IIlII1l11IIll11lllI, Ill1lI1III11I111IlIIl.lIIl11111IIlI1lI1Il1I11lI1 -> l1IIlIl11Il1II;
                case Ill1lI1III11I111IlIIl.IlIlIl11lllI11lI1Ill1lIllI -> I1I1111lIlll1III11IlI1l1l;
                case Ill1lI1III11I111IlIIl.Il11I1lI1l1ll11lI1lIl1l1llI -> IlIII1I1IlIlIIl11lIlI;
                case Ill1lI1III11I111IlIIl.llIlIll1I1l1l1ll1lIII1 -> II1llI1l1Illl1l1I;
                case Ill1lI1III11I111IlIIl.I1lI1IIIl11I1lll1Ill1 -> Illll1Ill1l1I1I1Ill1I;
                case Ill1lI1III11I111IlIIl.l1IlllIIIl1II1lllIIIl, Ill1lI1III11I111IlIIl.ll11IllIllI1lllI1 -> l1lllIII111l11I1lI;
                default -> null;
            };
        }
        throw new IllegalStateException();
    }

    private static float l1lll11l1l(Ill1lI1III11I111IlIIl ill1lI1III11I111IlIIl) {
        return switch (ill1lI1III11I111IlIIl) {
            case Ill1lI1III11I111IlIIl.lllIlIlII11II1, Ill1lI1III11I111IlIIl.IlIll1I1lIIlll1 -> 2.5f;
            case Ill1lI1III11I111IlIIl.l1l11Il11I1l1I1I1l1l11II, Ill1lI1III11I111IlIIl.IllIl1Il1l -> 3.0f;
            case Ill1lI1III11I111IlIIl.lI11IIlII1l11IIll11lllI -> 7.0f;
            case Ill1lI1III11I111IlIIl.lIIl11111IIlI1lI1Il1I11lI1 -> 4.0f;
            case Ill1lI1III11I111IlIIl.l1IlllIIIl1II1lllIIIl, Ill1lI1III11I111IlIIl.ll11IllIllI1lllI1 -> 5.0f;
            default -> 2.0f;
        };
    }

    private ll1lII1l1I1IlIl1II1() {
    }
}

