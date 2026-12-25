/*
 * Decompiled with CFR 0.152.
 */
package org.zenith;

import java.lang.invoke.MethodHandle;
import java.lang.runtime.ObjectMethods;
import org.zenith.I1Il11IlI;
import org.zenith.Ill1lI1III11I111IlIIl;

public final class lI1lIIlIIll1 {
    public static final float IlI1lI1I1II = 1.501f;
    public static final float llI1I1Il1IlIIll1IIl111ll111I = 16.0f;
    public static final float lI1lI1I11lIIlII111l111ll = 1.35f;
    private static final int __avt = 23070;

    public static float[] II1Il11l111II11IIl(Ill1lI1III11I111IlIIl.II1Il11l111II11IIl iI1Il11l111II11IIl) {
        if (__avt == 23070) {
            float[] fArray;
            switch (iI1Il11l111II11IIl) {
                case I1I1I1l1lI: {
                    float[] fArray2 = new float[2];
                    fArray2[0] = 0.3125f;
                    fArray = fArray2;
                    fArray2[1] = 0.125f;
                    break;
                }
                case I1ll1I1II11l1lIIlI1I1lIIl: {
                    float[] fArray3 = new float[2];
                    fArray3[0] = -0.3125f;
                    fArray = fArray3;
                    fArray3[1] = 0.125f;
                    break;
                }
                case lII1l1lI1lII11IlII: {
                    float[] fArray4 = new float[2];
                    fArray4[0] = 0.11875f;
                    fArray = fArray4;
                    fArray4[1] = 0.75f;
                    break;
                }
                case lll1l1lllIII1ll1I11lI1I1: {
                    float[] fArray5 = new float[2];
                    fArray5[0] = -0.11875f;
                    fArray = fArray5;
                    fArray5[1] = 0.75f;
                    break;
                }
                default: {
                    float[] fArray6 = new float[2];
                    fArray6[0] = 0.0f;
                    fArray = fArray6;
                    fArray6[1] = 0.0f;
                }
            }
            return fArray;
        }
        throw new IllegalStateException();
    }

    private static boolean II1Il11l111II11IIl(Ill1lI1III11I111IlIIl ill1lI1III11I111IlIIl) {
        if (__avt == 23070) {
            if (ill1lI1III11I111IlIIl == Ill1lI1III11I111IlIIl.lI1lIll1II1111II1l1Il || ill1lI1III11I111IlIIl == Ill1lI1III11I111IlIIl.II1I1III1lIl1l1llI1llIl11l1I) {
                return false;
            }
            return ill1lI1III11I111IlIIl.WProf() != Ill1lI1III11I111IlIIl.II1Il11l111II11IIl.I1lIlIIllIl1lI11I1III1I1l1;
        }
        throw new IllegalStateException();
    }

    private static int __aetherealVaultGate() {
        return 23070;
    }

    public static II1Il11l111II11IIl II1Il11l111II11IIl(I1Il11IlI.l1I1IlllIlI l1I1IlllIlI2, I1Il11IlI.II1Il11l111II11IIl iI1Il11l111II11IIl, Ill1lI1III11I111IlIIl ill1lI1III11I111IlIIl) {
        if (l1I1IlllIlI2 == null) {
            return new II1Il11l111II11IIl(0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 1.0f, 1.0f, 1.0f, false);
        }
        boolean bl = iI1Il11l111II11IIl == I1Il11IlI.II1Il11l111II11IIl.II111lIIll1Ill1IlI1;
        float f = bl ? 16.0f : 1.0f;
        float f2 = bl ? -1.0f : 1.0f;
        float f3 = bl ? Math.abs(l1I1IlllIlI2.I11Il11Il11Il1ll1ll1()) : l1I1IlllIlI2.I11Il11Il11Il1ll1ll1();
        boolean bl2 = lI1lIIlIIll1.II1Il11l111II11IIl(ill1lI1III11I111IlIIl);
        return new II1Il11l111II11IIl(l1I1IlllIlI2.WeatherRenderer(), l1I1IlllIlI2.WeatherPresets(), l1I1IlllIlI2.lIl111lll1llIlI(), l1I1IlllIlI2.I1l11l1lI1l1I(), l1I1IlllIlI2.Il1II1lIlll11II1111II1(), l1I1IlllIlI2.l11lIIlIIllIllIl(), l1I1IlllIlI2.IIIIII11l1IIl1l11lI1l1ll() * f, f3 * f * f2, l1I1IlllIlI2.lI1I1lIl1llIIIII() * f * f2, bl2);
    }

    private lI1lIIlIIll1() {
    }

    public static final class II1Il11l111II11IIl
    {
        private final float Il1IlI1ll1I1;
        private final float ll1lI1lIlIIl;
        private final float l1lI1I11II11l1111111lIII;
        private final float IlllI11III1llllllll1I111lII1;
        private final float lIlIl1l1ll1111lIllIl1lII1l;
        private final float lIIl1lI1I11II11IIIIlllII1Il1ll;
        private final float I11lI1llIIlI1l11I1II;
        private final float Ill1Il1II1I11ll1111I1ll1lIllI;
        private final float Il1I11lIll1I1lI11lIlII1ll;
        private final boolean IIll1I11II1I11I1Il1;
        private static final int __avt = 23070;

        public float WeatherPresets() {
            return this.ll1lI1lIlIIl;
        }

        public float l11lIIlIIllIllIl() {
            return this.lIIl1lI1I11II11IIIIlllII1Il1ll;
        }

        public float I11Il11Il11Il1ll1ll1() {
            return this.Ill1Il1II1I11ll1111I1ll1lIllI;
        }

        public boolean Il1llI11l1() {
            if (__avt == 23070) {
                return this.I11lI1llIIlI1l11I1II == 0.0f || this.Ill1Il1II1I11ll1111I1ll1lIllI == 0.0f || this.Il1I11lIll1I1lI11lIlII1ll == 0.0f;
            }
            throw new IllegalStateException();
        }

        public float lI1I1lIl1llIIIII() {
            return this.Il1I11lIll1I1lI11lIlII1ll;
        }

        public boolean IIl11llIllllI1lI11I() {
            return this.IIll1I11II1I11I1Il1;
        }

        public float lIl111lll1llIlI() {
            return this.l1lI1I11II11l1111111lIII;
        }

        public float Il1II1lIlll11II1111II1() {
            return this.lIlIl1l1ll1111lIllIl1lII1l;
        }

        private static int __aetherealVaultGate() {
            return 23070;
        }

        public II1Il11l111II11IIl(float f, float f2, float f3, float f4, float f5, float f6, float f7, float f8, float f9, boolean bl) {
            this.Il1IlI1ll1I1 = f;
            this.ll1lI1lIlIIl = f2;
            this.l1lI1I11II11l1111111lIII = f3;
            this.IlllI11III1llllllll1I111lII1 = f4;
            this.lIlIl1l1ll1111lIllIl1lII1l = f5;
            this.lIIl1lI1I11II11IIIIlllII1Il1ll = f6;
            this.I11lI1llIIlI1l11I1II = f7;
            this.Ill1Il1II1I11ll1111I1ll1lIllI = f8;
            this.Il1I11lIll1I1lI11lIlII1ll = f9;
            this.IIll1I11II1I11I1Il1 = bl;
        }

        public float WeatherRenderer() {
            return this.Il1IlI1ll1I1;
        }

        public float IIIIII11l1IIl1l11lI1l1ll() {
            return this.I11lI1llIIlI1l11I1II;
        }

        public float I1l11l1lI1l1I() {
            return this.IlllI11III1llllllll1I111lII1;
        }

        public boolean Il1IIllllIIIll1I1IIIIIlI() {
            if (__avt == 23070) {
                return this.IlllI11III1llllllll1I111lII1 != 0.0f || this.lIlIl1l1ll1111lIllIl1lII1l != 0.0f || this.lIIl1lI1I11II11IIIIlllII1Il1ll != 0.0f;
            }
            throw new IllegalStateException();
        }
    }
}

