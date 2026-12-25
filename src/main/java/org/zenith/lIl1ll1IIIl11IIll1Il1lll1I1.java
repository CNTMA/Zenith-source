/*
 * Decompiled with CFR 0.152.
 */
package org.zenith;

import java.time.Instant;
import java.time.ZoneId;
import org.zenith.Il11I1III1l;
import org.zenith.lII1llI1Ill1lllIlll11ll11I1l;
import org.zenith.lIIIIIll1I1I1I;

public final class lIl1ll1IIIl11IIll1Il1lll1I1 {
    private static final float lII1lIIIlIIl1I1Illl1IIlII11 = (float)Math.PI / 180;
    private static final long Il1l1II11l11Illll11l1I;
    private static int l1llIII11IIl1Illl1;
    private static long IllIl1l;
    private static boolean Il1Ill11IIl1ll11l1ll1l1IlIl;
    private final float[] I1l111ll1Illl = new float[9];
    private float[] IllII1ll1Il1IIl = new float[0];
    private float[] I1Ill1lllII111II11 = new float[0];
    public float[] values = new float[0];
    private static final int __avt = 23070;

    private static void CaptchaLogger(float[] fArray) {
        fArray[2] = 0.0f;
        fArray[1] = 0.0f;
        fArray[0] = 0.0f;
        fArray[5] = 0.0f;
        fArray[4] = 0.0f;
        fArray[3] = 0.0f;
        fArray[8] = 1.0f;
        fArray[7] = 1.0f;
        fArray[6] = 1.0f;
    }

    public void II1Il11l111II11IIl(lIIIIIll1I1I1I lIIIIIll1I1I1I2, lII1llI1Ill1lllIlll11ll11I1l lII1llI1Ill1lllIlll11ll11I1l2, String string, float f, float f2) {
        if (lIIIIIll1I1I1I2.lIl1ll1IIIl11IIll1Il1lll1I1(string) == null || f2 <= 0.0f) {
            return;
        }
        for (int i = 0; i < lIIIIIll1I1I1I2.llllIII11IIl1ll1llI1lII1I(); ++i) {
            int n;
            if (!lIIIIIll1I1I1I2.lIl1ll1IIIl11IIll1Il1lll1I1(string).IIIl1llll1lIIlI1lIlII1l1lI1III(i)) continue;
            lII1llI1Ill1lllIlll11ll11I1l2.II1Il11l111II11IIl(lIIIIIll1I1I1I2, string, i, f, this.I1l111ll1Illl);
            int n2 = n = i * 9;
            this.values[n2] = this.values[n2] + this.I1l111ll1Illl[0] * ((float)Math.PI / 180) * f2;
            int n3 = n + 1;
            this.values[n3] = this.values[n3] + this.I1l111ll1Illl[1] * ((float)Math.PI / 180) * f2;
            int n4 = n + 2;
            this.values[n4] = this.values[n4] + this.I1l111ll1Illl[2] * ((float)Math.PI / 180) * f2;
            int n5 = n + 3;
            this.values[n5] = this.values[n5] + this.I1l111ll1Illl[3] * f2;
            int n6 = n + 4;
            this.values[n6] = this.values[n6] + this.I1l111ll1Illl[4] * f2;
            int n7 = n + 5;
            this.values[n7] = this.values[n7] + this.I1l111ll1Illl[5] * f2;
            int n8 = n + 6;
            this.values[n8] = this.values[n8] * (1.0f + (this.I1l111ll1Illl[6] - 1.0f) * f2);
            int n9 = n + 7;
            this.values[n9] = this.values[n9] * (1.0f + (this.I1l111ll1Illl[7] - 1.0f) * f2);
            int n10 = n + 8;
            this.values[n10] = this.values[n10] * (1.0f + (this.I1l111ll1Illl[8] - 1.0f) * f2);
        }
    }

    private void II1Il11l111II11IIl(int n, Il11I1III1l il11I1III1l, float f, float f2, float f3, float f4) {
        int n2;
        float f5 = Math.min(Math.max(il11I1III1l.l1lll1Ill1I1IlllIIIIIIIII, 0.0f), 0.05f);
        float f6 = lIl1ll1IIIl11IIll1Il1lll1I1.lI1IlIl1I11II111l11l(il11I1III1l.l11I1l1lIII * 0.35f * f3 + (il11I1III1l.Il1llll1llIl ? -8.0f * f3 : 0.0f), f4);
        float f7 = lIl1ll1IIIl11IIll1Il1lll1I1.lI1IlIl1I11II111l11l(-il11I1III1l.llllI1ll111I1l1lI1Ill11 * 0.04f * f3, f4);
        int n3 = n * 2;
        if (f5 > 0.0f) {
            for (n2 = 0; n2 < 2; ++n2) {
                float f8 = n2 == 0 ? f6 : f7;
                float f9 = f * (f8 - this.IllII1ll1Il1IIl[n3 + n2]) - f2 * this.I1Ill1lllII111II11[n3 + n2];
                int n4 = n3 + n2;
                this.I1Ill1lllII111II11[n4] = this.I1Ill1lllII111II11[n4] + f9 * f5;
                int n5 = n3 + n2;
                this.IllII1ll1Il1IIl[n5] = this.IllII1ll1Il1IIl[n5] + this.I1Ill1lllII111II11[n3 + n2] * f5;
                this.IllII1ll1Il1IIl[n3 + n2] = lIl1ll1IIIl11IIll1Il1lll1I1.lI1IlIl1I11II111l11l(this.IllII1ll1Il1IIl[n3 + n2], f4 * 1.4f);
            }
        }
        int n6 = n2 = n * 9;
        this.values[n6] = this.values[n6] + this.IllII1ll1Il1IIl[n3] * ((float)Math.PI / 180);
        int n7 = n2 + 2;
        this.values[n7] = this.values[n7] + this.IllII1ll1Il1IIl[n3 + 1] * ((float)Math.PI / 180);
    }

    public void II1Il11l111II11IIl(lIIIIIll1I1I1I lIIIIIll1I1I1I2) {
        if (__avt == 23070) {
            int n = Math.min(lIIIIIll1I1I1I2.llllIII11IIl1ll1llI1lII1I(), this.values.length / 9);
            for (int i = 0; i < n; ++i) {
                if (lIIIIIll1I1I1I2.IIlll1l1I1I1lIlI[i] >= 0 || lIIIIIll1I1I1I2.Il1IIl1IIIll1lIl11IlIIll1l11I1[i] < 0) continue;
                int n2 = i * 9;
                this.values[n2] = lIIIIIll1I1I1I2.III111I11I1IlllIl1IIIllI[i * 3];
                this.values[n2 + 1] = lIIIIIll1I1I1I2.III111I11I1IlllIl1IIIllI[i * 3 + 1];
                this.values[n2 + 2] = lIIIIIll1I1I1I2.III111I11I1IlllIl1IIIllI[i * 3 + 2];
                this.values[n2 + 3] = 0.0f;
                this.values[n2 + 4] = 0.0f;
                this.values[n2 + 5] = 0.0f;
                this.values[n2 + 6] = 1.0f;
                this.values[n2 + 7] = 1.0f;
                this.values[n2 + 8] = 1.0f;
            }
            return;
        }
        throw new IllegalStateException();
    }

    private static int __aetherealVaultGate() {
        return 23070;
    }

    private void II1Il11l111II11IIl(lIIIIIll1I1I1I lIIIIIll1I1I1I2, int n) {
        int n2 = (int)lIIIIIll1I1I1I2.Il1II1lll1l1[n * 4];
        if (n2 >= 3) {
            double range = (double)(System.nanoTime() - Il1l1II11l11Illll11l1I) / 1.0E9;
            float f = lIIIIIll1I1I1I2.Il1II1lll1l1[n * 4 + 1];
            float f2 = lIIIIIll1I1I1I2.Il1II1lll1l1[n * 4 + 2];
            double d2 = n2 == 3 ? range * (double)f + (double)f2 : Math.sin((range * (double)lIIIIIll1I1I1I2.Il1II1lll1l1[n * 4 + 3] + (double)f2) * Math.PI * 2.0) * (double)f;
            this.values[n * 9] = (float)Math.toRadians(d2 % 360.0);
            return;
        }
        Instant instant = Instant.now();
        long tracers = System.nanoTime();
        if (!Il1Ill11IIl1ll11l1ll1l1IlIl || tracers - IllIl1l > 1000000000L) {
            l1llIII11IIl1Illl1 = ZoneId.systemDefault().getRules().getOffset(instant).getTotalSeconds();
            IllIl1l = tracers;
            Il1Ill11IIl1ll11l1ll1l1IlIl = true;
        }
        long l2 = Math.floorMod(instant.getEpochSecond() + (long)l1llIII11IIl1Illl1, 86400L);
        int n3 = (int)(l2 / 3600L);
        int n4 = (int)(l2 / 60L % 60L);
        double range = (double)(l2 % 60L) + (double)instant.getNano() / 1.0E9;
        double d3 = switch (n2) {
            case 0 -> range * 6.0;
            case 1 -> ((double)n4 + range / 60.0) * 6.0;
            default -> ((double)(n3 % 12) + (double)n4 / 60.0 + range / 3600.0) * 30.0;
        };
        this.values[n * 9] = (float)Math.toRadians(d3);
    }

    private void lI1IlIl1I11II111l11l(float[] fArray) {
    }

    public float[] II1Il11l111II11IIl(lIIIIIll1I1I1I lIIIIIll1I1I1I2, lII1llI1Ill1lllIlll11ll11I1l lII1llI1Ill1lllIlll11ll11I1l2, float f, Il11I1III1l il11I1III1l) {
        if (__avt == 23070) {
            int n = lIIIIIll1I1I1I2.llllIII11IIl1ll1llI1lII1I();
            if (this.values.length != n * 9) {
                this.values = new float[n * 9];
                this.IllII1ll1Il1IIl = new float[n * 2];
                this.I1Ill1lllII111II11 = new float[n * 2];
            }
            if (lII1llI1Ill1lllIlll11ll11I1l2 != null) {
                lII1llI1Ill1lllIlll11ll11I1l2.II1Il11l111II11IIl(lIIIIIll1I1I1I2, f);
            }
            for (int i = 0; i < n; ++i) {
                if (lII1llI1Ill1lllIlll11ll11I1l2 != null) {
                    lII1llI1Ill1lllIlll11ll11I1l2.II1Il11l111II11IIl(lIIIIIll1I1I1I2, i, f, this.I1l111ll1Illl);
                } else {
                    lIl1ll1IIIl11IIll1Il1lll1I1.CaptchaLogger(this.I1l111ll1Illl);
                }
                int n2 = i * 9;
                this.values[n2] = lIIIIIll1I1I1I2.III111I11I1IlllIl1IIIllI[i * 3] + this.I1l111ll1Illl[0] * ((float)Math.PI / 180);
                this.values[n2 + 1] = lIIIIIll1I1I1I2.III111I11I1IlllIl1IIIllI[i * 3 + 1] + this.I1l111ll1Illl[1] * ((float)Math.PI / 180);
                this.values[n2 + 2] = lIIIIIll1I1I1I2.III111I11I1IlllIl1IIIllI[i * 3 + 2] + this.I1l111ll1Illl[2] * ((float)Math.PI / 180);
                this.values[n2 + 3] = this.I1l111ll1Illl[3];
                this.values[n2 + 4] = this.I1l111ll1Illl[4];
                this.values[n2 + 5] = this.I1l111ll1Illl[5];
                this.values[n2 + 6] = this.I1l111ll1Illl[6];
                this.values[n2 + 7] = this.I1l111ll1Illl[7];
                this.values[n2 + 8] = this.I1l111ll1Illl[8];
                if (lIIIIIll1I1I1I2.I1IllIIl1I1II[i] == lIIIIIll1I1I1I.IllI1l1l1.I1II1IIIllll1lII1lI) {
                    this.II1Il11l111II11IIl(lIIIIIll1I1I1I2, i);
                    continue;
                }
                if (il11I1III1l == null) continue;
                this.II1Il11l111II11IIl(lIIIIIll1I1I1I2, i, il11I1III1l, f);
            }
            return this.values;
        }
        throw new IllegalStateException();
    }

    static {
        __avt = lIl1ll1IIIl11IIll1Il1lll1I1.__aetherealVaultGate();
        Il1l1II11l11Illll11l1I = System.nanoTime();
    }

    private static float lI1IlIl1I11II111l11l(float f, float f2) {
        return Math.max(-f2, Math.min(f2, f));
    }

    private void II1Il11l111II11IIl(lIIIIIll1I1I1I lIIIIIll1I1I1I2, int n, Il11I1III1l il11I1III1l, float f) {
        lIIIIIll1I1I1I.IllI1l1l1 illI1l1l1 = lIIIIIll1I1I1I2.I1IllIIl1I1II[n];
        if (illI1l1l1 == lIIIIIll1I1I1I.IllI1l1l1.lIII11lll1llllIIIlI1ll) {
            return;
        }
        float f2 = lIIIIIll1I1I1I2.Il1II1lll1l1[n * 4];
        float f3 = lIIIIIll1I1I1I2.Il1II1lll1l1[n * 4 + 1];
        float f4 = lIIIIIll1I1I1I2.Il1II1lll1l1[n * 4 + 2];
        float f5 = lIIIIIll1I1I1I2.Il1II1lll1l1[n * 4 + 3];
        int n2 = n * 9;
        switch (illI1l1l1) {
            case I1l1l111l: {
                float f6 = f2 == 0.0f ? 1.0f : f2;
                int n3 = n2;
                this.values[n3] = this.values[n3] + (6.0f + il11I1III1l.l11I1l1lIII / 2.0f + il11I1III1l.II111l1lllllI1IlI1II11I111lI) * ((float)Math.PI / 180) * f6;
                int n4 = n2 + 2;
                this.values[n4] = this.values[n4] + il11I1III1l.llI1ll111l1I11IllI / 2.0f * ((float)Math.PI / 180) * f6;
                int n5 = n2 + 1;
                this.values[n5] = this.values[n5] - il11I1III1l.llI1ll111l1I11IllI / 2.0f * ((float)Math.PI / 180) * f6 * 0.5f;
                break;
            }
            case l1I1ll1lIIlI1IlI111: {
                int n6 = n2;
                this.values[n6] = this.values[n6] + Math.min(0.0f, Math.min(il11I1III1l.II1I1I1I1II1I, il11I1III1l.ll11III1l1lI1111IlIl11)) * (f2 == 0.0f ? 1.0f : f2);
                break;
            }
            case lI1IIIll: {
                int n7 = n2;
                this.values[n7] = this.values[n7] + Math.max(0.0f, Math.max(il11I1III1l.II1I1I1I1II1I, il11I1III1l.ll11III1l1lI1111IlIl11)) * (f2 == 0.0f ? 1.0f : f2);
                break;
            }
            case lll11lIl1l1llI11I1llI1l: {
                this.II1Il11l111II11IIl(n, il11I1III1l, f2 == 0.0f ? 70.0f : f2, f3 == 0.0f ? 9.0f : f3, f4 == 0.0f ? 1.0f : f4, f5 == 0.0f ? 35.0f : f5);
                break;
            }
            case llIlI1III1l1ll1lI1l1lII11: {
                float f7 = f2 == 0.0f ? 6.0f : f2;
                float f8 = f3 == 0.0f ? 0.5f : f3;
                int n8 = Math.max(0, Math.min(2, (int)f4));
                int n9 = n2 + n8;
                this.values[n9] = this.values[n9] + (float)Math.sin((double)(f * f8 + f5) * Math.PI * 2.0) * f7 * ((float)Math.PI / 180);
                break;
            }
            case I11lI11IIII111II1Ill1I: {
                float f9 = f2 == 0.0f ? 0.35f : f2;
                float f10 = f3 == 0.0f ? 5.0f : f3;
                float f11 = f4 == 0.0f ? 0.9f : f4;
                float f12 = Math.min(1.5f, il11I1III1l.I1l1II111II1lIIll1lIIlII + (il11I1III1l.Il1llll1llIl ? 0.6f : 0.0f));
                float f13 = (float)Math.sin((double)(f * f11 * (1.0f + f12 * 1.6f) - f5) * Math.PI * 2.0);
                float f14 = (float)Math.sin((double)(f * f11 * 2.3f * (1.0f + f12) - f5 * 1.7f) * Math.PI * 2.0);
                int n10 = n2;
                this.values[n10] = this.values[n10] + ((6.0f + il11I1III1l.l11I1l1lIII / 2.0f + il11I1III1l.II111l1lllllI1IlI1II11I111lI) * f9 + f13 * f10 * (0.35f + f12)) * ((float)Math.PI / 180);
                int n11 = n2 + 2;
                this.values[n11] = this.values[n11] + (il11I1III1l.llI1ll111l1I11IllI / 2.0f * f9 + f14 * f10 * 0.25f * (0.2f + f12)) * ((float)Math.PI / 180);
                break;
            }
        }
    }
}

