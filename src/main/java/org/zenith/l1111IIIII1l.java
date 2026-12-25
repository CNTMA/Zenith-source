/*
 * Decompiled with CFR 0.152.
 */
package org.zenith;

import java.lang.invoke.MethodHandle;
import java.lang.runtime.ObjectMethods;
import org.zenith.I1llllIIIIllIl;
import org.zenith.III1l1lIl1lI1Il11l1;
import org.zenith.ll1l1I1ll111lll1l;

public final class l1111IIIII1l {
    public static final int aiB = 0;
    public static final int aiC = 1;
    public static final int aiD = 2;
    public static final float aiE = -1.0f;
    public static final float aiF = 0.0f;
    public final float[] aiG;
    public final float[] aiH;
    public final float[] aiI;
    public final float[] aiJ;
    public final float[] aiK;
    public final float[] aiL;
    public final float aiM;
    public final float aiN;
    public final float aiO;
    public final float aiP;
    public final float aiQ;
    public final float aiR;
    public final float aiS;
    public final float[] aiT;
    public final float[] aiU;
    public final float aiV;
    public final float aiW;
    public final float aiX;
    public final float aiY;
    public final float aiZ;
    public final float aja;
    public final float[] ajb;
    public final float[] ajc;
    public final float ajd;
    public final int aje;
    public final float ajf;
    public final float ajg;
    public final float[] ajh;
    public final float aji;
    public final float ajj;
    public final float ajk;
    public final float ajl;
    public final int ajm;
    public final float ajn;
    public final float ajo;
    public final float ajp;
    public final float ajq;
    public final int ajr;
    public final float ajs;
    public final float ajt;
    public final int aju;
    public final int ajv;
    public final float ajw;
    public final float ajx;
    public final float ajy;
    public final boolean ajz;
    public final int ajA;
    public final int ajB;
    public final float ajC;
    public final int ajD;
    public final float ajE;
    public final float ajF;
    public static final l1111IIIII1l ajG;
    public static final l1111IIIII1l ajH;
    public static final l1111IIIII1l ajI;
    public static final l1111IIIII1l ajJ;
    public static final l1111IIIII1l ajK;
    public static final l1111IIIII1l ajL;
    public static final l1111IIIII1l ajM;
    public static final l1111IIIII1l ajN;
    public static final float ajO = -1.0f;
    private static final int __avt = 23070;

    private static float lllI1l1lllIl1l1(float f, float f2) {
        return 1.0f + (f - 1.0f) * f2;
    }

    private static void II1Il11l111II11IIl(II1Il11l111II11IIl iI1Il11l111II11IIl, III1l1lIl1lI1Il11l1 iII1l1lIl1lI1Il11l1) {
        switch (iII1l1lIl1lI1Il11l1) {
            case aad: {
                iI1Il11l111II11IIl.aiG = l1111IIIII1l.II1Il11l111II11IIl(iI1Il11l111II11IIl.aiG, 0.86f, 0.94f, 1.07f);
                iI1Il11l111II11IIl.aiH = l1111IIIII1l.II1Il11l111II11IIl(iI1Il11l111II11IIl.aiH, 0.94f, 0.98f, 1.04f);
                iI1Il11l111II11IIl.aiZ *= 0.8f;
                iI1Il11l111II11IIl.aeE = l1111IIIII1l.II1Il11l111II11IIl(iI1Il11l111II11IIl.aeE, 0.92f, 0.98f, 1.06f);
                iI1Il11l111II11IIl.aiV = Math.min(1.6f, iI1Il11l111II11IIl.aiV * 1.2f);
                iI1Il11l111II11IIl.Yk = l1111IIIII1l.II1Il11l111II11IIl(iI1Il11l111II11IIl.Yk, 0.96f, 0.99f, 1.05f);
                iI1Il11l111II11IIl.saturation *= 0.86f;
                iI1Il11l111II11IIl.aeL *= 0.98f;
                break;
            }
            case aae: {
                iI1Il11l111II11IIl.aiG = l1111IIIII1l.II1Il11l111II11IIl(iI1Il11l111II11IIl.aiG, 0.96f, 1.0f, 1.03f);
                iI1Il11l111II11IIl.aiZ *= 0.9f;
                iI1Il11l111II11IIl.Yk = l1111IIIII1l.II1Il11l111II11IIl(iI1Il11l111II11IIl.Yk, 0.99f, 1.02f, 0.99f);
                iI1Il11l111II11IIl.saturation *= 1.06f;
                break;
            }
            case aaf: {
                iI1Il11l111II11IIl.aiG = l1111IIIII1l.II1Il11l111II11IIl(iI1Il11l111II11IIl.aiG, 0.92f, 1.0f, 1.07f);
                iI1Il11l111II11IIl.aiH = l1111IIIII1l.II1Il11l111II11IIl(iI1Il11l111II11IIl.aiH, 1.03f, 1.01f, 0.96f);
                iI1Il11l111II11IIl.aiZ *= 1.15f;
                iI1Il11l111II11IIl.aeE = l1111IIIII1l.II1Il11l111II11IIl(iI1Il11l111II11IIl.aeE, 1.05f, 1.0f, 0.92f);
                iI1Il11l111II11IIl.Yk = l1111IIIII1l.II1Il11l111II11IIl(iI1Il11l111II11IIl.Yk, 1.03f, 1.01f, 0.95f);
                iI1Il11l111II11IIl.saturation *= 1.1f;
                iI1Il11l111II11IIl.aeL *= 1.02f;
                break;
            }
            case aag: {
                iI1Il11l111II11IIl.aiH = l1111IIIII1l.II1Il11l111II11IIl(iI1Il11l111II11IIl.aiH, 1.06f, 0.99f, 0.88f);
                iI1Il11l111II11IIl.aiZ *= 1.2f;
                iI1Il11l111II11IIl.aeE = l1111IIIII1l.II1Il11l111II11IIl(iI1Il11l111II11IIl.aeE, 1.08f, 0.98f, 0.86f);
                iI1Il11l111II11IIl.aez = l1111IIIII1l.II1Il11l111II11IIl(iI1Il11l111II11IIl.aez, 1.04f, 0.99f, 0.92f);
                iI1Il11l111II11IIl.Yk = l1111IIIII1l.II1Il11l111II11IIl(iI1Il11l111II11IIl.Yk, 1.05f, 0.99f, 0.9f);
                iI1Il11l111II11IIl.saturation *= 0.96f;
            }
        }
        iI1Il11l111II11IIl.aiZ = Math.min(1.4f, iI1Il11l111II11IIl.aiZ);
    }

    private static float[] II1Il11l111II11IIl(float[] fArray, float f, float f2, float f3) {
        return new float[]{fArray[0] * f, fArray[1] * f2, fArray[2] * f3};
    }

    private static int channel(float f) {
        return Math.clamp((long)((int)(f + 0.5f)), 0, 255);
    }

    private static float[] II1Il11l111II11IIl(float[] fArray, ll1l1I1ll111lll1l ll1l1I1ll111lll1l2, float f, float f2) {
        float f3 = ll1l1I1ll111lll1l2.ahG * f;
        return new float[]{fArray[0] * f3 * l1111IIIII1l.lllI1l1lllIl1l1(ll1l1I1ll111lll1l2.ahI, f2), fArray[1] * f3 * l1111IIIII1l.lllI1l1lllIl1l1(ll1l1I1ll111lll1l2.ahJ, f2), fArray[2] * f3 * l1111IIIII1l.lllI1l1lllIl1l1(ll1l1I1ll111lll1l2.ahK, f2)};
    }

    private static int l1I1IlllIlI(int n, ll1l1I1ll111lll1l ll1l1I1ll111lll1l2) {
        if (n == 0) {
            return 0;
        }
        float f = Math.max(0.88f, (float)Math.sqrt(ll1l1I1ll111lll1l2.ahG));
        int n2 = n >>> 24 & 0xFF;
        int n3 = l1111IIIII1l.channel((float)(n >> 16 & 0xFF) * f * l1111IIIII1l.ll1I1I1Il1l111l1I11Ill11I11l1(ll1l1I1ll111lll1l2.ahI));
        int n4 = l1111IIIII1l.channel((float)(n >> 8 & 0xFF) * f * l1111IIIII1l.ll1I1I1Il1l111l1I11Ill11I11l1(ll1l1I1ll111lll1l2.ahJ));
        int n5 = l1111IIIII1l.channel((float)(n & 0xFF) * f * l1111IIIII1l.ll1I1I1Il1l111l1I11Ill11I11l1(ll1l1I1ll111lll1l2.ahK));
        return n2 << 24 | n3 << 16 | n4 << 8 | n5;
    }

    private static int JsonFileUtils(float[] fArray) {
        return 0xFF000000 | l1111IIIII1l.tone(fArray[0]) << 16 | l1111IIIII1l.tone(fArray[1]) << 8 | l1111IIIII1l.tone(fArray[2]);
    }

    private static int tone(float f) {
        float f2 = 1.0f - (float)Math.exp(-Math.max(f, 0.0f) * 1.9f);
        return Math.clamp((long)((int)(f2 * 255.0f + 0.5f)), 0, 255);
    }

    private static float[] l1I1IlllIlI(float[] fArray, float[] fArray2, float f) {
        return new float[]{fArray[0] + (fArray2[0] - fArray[0]) * f, fArray[1] + (fArray2[1] - fArray[1]) * f, fArray[2] + (fArray2[2] - fArray[2]) * f};
    }

    private static void II1Il11l111II11IIl(II1Il11l111II11IIl iI1Il11l111II11IIl, I1llllIIIIllIl.l1I1IlllIlI l1I1IlllIlI2, ll1l1I1ll111lll1l ll1l1I1ll111lll1l2, l1I1IlllIlI l1I1IlllIlI3) {
        iI1Il11l111II11IIl.aiG = l1I1IlllIlI2.llI1Illll1lI1l11II11IlI11lI1();
        iI1Il11l111II11IIl.aiH = l1I1IlllIlI2.lIIlllI1I1I11III();
        iI1Il11l111II11IIl.aiI = l1I1IlllIlI2.I1Il11I1I1II111lI1lI1l();
        iI1Il11l111II11IIl.aez = l1I1IlllIlI2.III1111II1ll();
        iI1Il11l111II11IIl.aeA = l1I1IlllIlI2.llIII1l1l1I1lII11Il11l1IIIl();
        iI1Il11l111II11IIl.aiP = l1I1IlllIlI2.IlII111I111111lIllI1l1II11();
        iI1Il11l111II11IIl.aiQ = l1I1IlllIlI2.IIIlIIIIIllI();
        iI1Il11l111II11IIl.aiS = l1I1IlllIlI2.I1ll1Ill1l1I1();
        iI1Il11l111II11IIl.aiR = l1I1IlllIlI2.ll1llII1IIII1I1lII11I();
        iI1Il11l111II11IIl.aiZ = Math.min(1.4f, l1I1IlllIlI2.ll11lII1l1() * l1I1IlllIlI3.ll11lII1l1());
        iI1Il11l111II11IIl.aeE = l1I1IlllIlI2.I1ll111l1lII1lIIl();
        iI1Il11l111II11IIl.aiV = l1I1IlllIlI2.llI1I11l1llII();
        iI1Il11l111II11IIl.aiW = l1I1IlllIlI2.II1lllIllIllIl1ll111III();
        iI1Il11l111II11IIl.aiX = l1I1IlllIlI2.lIl1II1Il1I1();
        iI1Il11l111II11IIl.aiY = l1I1IlllIlI2.II1l1I11lIlII1IlII();
        iI1Il11l111II11IIl.aiN = l1I1IlllIlI2.I1ll1Il1llll11II1I1111IIl() * ll1l1I1ll111lll1l2.ahS;
        iI1Il11l111II11IIl.aiO = l1I1IlllIlI2.IIlIllIll1I1IIlIl() * ll1l1I1ll111lll1l2.ahS;
        iI1Il11l111II11IIl.aeL = l1I1IlllIlI2.l1l1l1111lll();
        iI1Il11l111II11IIl.aeM = l1I1IlllIlI3.IIII11l111I1IlI1lIl1l() ? l1I1IlllIlI2.IlI1lIl1lll1IlI1l11I111I() : 0.0f;
    }

    static {
        __avt = l1111IIIII1l.__aetherealVaultGate();
        ajG = new II1Il11l111II11IIl().II1Il11l111II11IIl(0.098f, 0.116f, 0.142f, 0.178f, 0.202f, 0.232f, 0.062f, 0.07f, 0.084f).lllIlIIIII1l(0.0f, 0.2f).l1I1IlllIlI(0.93f, 0.58f, 0.032f, 1.45f, 0.38f, 0.41f, 0.47f, 0.19f, 0.21f, 0.26f).I1lll11Il1l1lIllIll(0.45f, 0.2f, 0.23f, 0.27f).II1Il11I11lIlII1I1l11lIlIIl1l(0.22f, 0.8f, 0.86f, 1.05f).l1I1IlllIlI(96.0f, 0.86f, 0.9f, 0.98f, 0.84f, 0.72f, -1.0f).II1Il11l111II11IIl(1, 0.78f, 1.1f, 0.2f, 0.07f, -1766406440, 0.55f).II1Il11l111II11IIl(1.0f, -1979315696, -7362888, 0.62f, 0.28f, false).l1lIIl1IlI1IIII1llIII1l1lI(1342573072, 9000).l1IIl11lI(0.2f, -12959156).lI1l111IlIlIIIlI11IIII();
        ajH = new II1Il11l111II11IIl().II1Il11l111II11IIl(0.098f, 0.116f, 0.142f, 0.178f, 0.202f, 0.232f, 0.062f, 0.07f, 0.084f).lllIlIIIII1l(0.0f, 0.2f).l1I1IlllIlI(0.93f, 0.58f, 0.032f, 1.45f, 0.38f, 0.41f, 0.47f, 0.19f, 0.21f, 0.26f).I1lll11Il1l1lIllIll(0.45f, 0.2f, 0.23f, 0.27f).II1Il11I11lIlII1I1l11lIlIIl1l(0.22f, 0.8f, 0.86f, 1.05f).l1I1IlllIlI(96.0f, 0.86f, 0.9f, 0.98f, 0.84f, 0.72f, -1.0f).II1Il11l111II11IIl(1, 0.78f, 1.1f, 0.2f, 0.07f, -1766406440, 0.55f).II1Il11l111II11IIl(1.0f, -2147087856, -8482142, 0.26f, 0.1f, false).ll1II11l1lI1llI(0.0f).l1lIIl1IlI1IIII1llIII1l1lI(1342573072, 9000).l1IIl11lI(0.2f, -12959156).lI1l111IlIlIIIlI11IIII();
        ajI = new II1Il11l111II11IIl().II1Il11l111II11IIl(0.105f, 0.3f, 0.7f, 0.7f, 0.82f, 0.94f, 0.27f, 0.35f, 0.46f).lllIlIIIII1l(0.03f, 0.85f).l1I1IlllIlI(0.26f, 0.1f, 0.02f, 1.05f, 1.0f, 0.995f, 0.98f, 0.64f, 0.72f, 0.84f).I1lll11Il1l1lIllIll(0.26f, 0.66f, 0.78f, 0.92f).CloudPresence(0.55f, 0.32f, 0.0f, 0.24f).l1I1IlllIlI(0.0f, 0.96f, 0.99f, 1.06f, 1.06f, 0.72f, -1.0f).II1Il11l111II11IIl(2, 0.42f, 0.32f, 0.1f, 0.05f, -924520710, 0.0f).II1Il11l111II11IIl(1.0f, 672143400, -2693388, 0.14f, 0.1f, true).ll1II11l1lI1llI(0.0f).l1lIIl1IlI1IIII1llIII1l1lI(1679831104, 14000).l1IIl11lI(0.18f, -4336924).lI1l111IlIlIIIlI11IIII();
        ajJ = new II1Il11l111II11IIl().II1Il11l111II11IIl(0.44f, 0.475f, 0.53f, 0.64f, 0.675f, 0.725f, 0.42f, 0.445f, 0.49f).lllIlIIIII1l(0.0f, 0.22f).l1I1IlllIlI(0.98f, 0.3f, 0.085f, 1.3f, 0.8f, 0.83f, 0.88f, 0.52f, 0.56f, 0.62f).I1lll11Il1l1lIllIll(1.0f, 0.7f, 0.74f, 0.8f).CloudPresence(0.0f, 0.0f, 0.0f, 0.0f).l1I1IlllIlI(0.0f, 0.93f, 0.97f, 1.05f, 0.97f, 0.55f, -1.0f).II1Il11l111II11IIl(2, 1.0f, 0.5f, 0.4f, 0.2f, -655428358, 0.0f).II1Il11l111II11IIl(1.0f, 605034536, -2693388, 0.07f, 0.04f, true).ll1II11l1lI1llI(0.0f).l1lIIl1IlI1IIII1llIII1l1lI(1679831104, 5000).l1IIl11lI(0.1f, -3089692).l11I1l1l11l111IIl1(1.0f).lI1l111IlIlIIIlI11IIII();
        ajK = new II1Il11l111II11IIl().II1Il11l111II11IIl(0.28f, 0.3f, 0.33f, 0.4f, 0.42f, 0.45f, 0.24f, 0.25f, 0.28f).lllIlIIIII1l(0.008f, 0.35f).l1I1IlllIlI(0.75f, 0.3f, 0.02f, 1.5f, 0.52f, 0.54f, 0.56f, 0.36f, 0.37f, 0.4f).I1lll11Il1l1lIllIll(1.0f, 0.44f, 0.46f, 0.49f).l1I1IlllIlI(40.0f, 0.95f, 0.97f, 1.0f, 0.96f, 0.65f, -1.0f).II1Il11l111II11IIl(0, 0.0f, 0.0f, 0.36f, 0.16f, 0, 0.0f).II1Il11l111II11IIl(0.5f, 772937760, -5652790, 0.38f, 0.18f, false).l1lIIl1IlI1IIII1llIII1l1lI(1007687712, 6000).l1IIl11lI(1.0f, -7564132).lI1l111IlIlIIIlI11IIII();
        ajL = new II1Il11l111II11IIl().II1Il11l111II11IIl(0.1f, 0.32f, 0.78f, 0.72f, 0.84f, 0.96f, 0.24f, 0.31f, 0.41f).lllIlIIIII1l(0.03f, 0.9f).l1I1IlllIlI(0.3f, 0.08f, 0.021f, 1.05f, 1.0f, 1.0f, 1.0f, 0.66f, 0.74f, 0.86f).I1lll11Il1l1lIllIll(0.22f, 0.76f, 0.86f, 0.96f).CloudPresence(0.7f, 0.4f, 0.0f, 0.2f).l1I1IlllIlI(0.0f, 1.0f, 1.0f, 1.0f, 1.04f, 1.0f, -1.0f).II1Il11l111II11IIl(0, 0.0f, 0.0f, 0.14f, 0.06f, 0, 0.0f).II1Il11l111II11IIl(0.0f, 0, 0, 0.0f, 0.0f, false).l1lIIl1IlI1IIII1llIII1l1lI(0, 0).l1IIl11lI(0.04f, -4667178).lI1l111IlIlIIIlI11IIII();
        ajM = new II1Il11l111II11IIl().II1Il11l111II11IIl(0.16f, 0.25f, 0.42f, 0.56f, 0.61f, 0.68f, 0.2f, 0.23f, 0.28f).lllIlIIIII1l(0.022f, 0.45f).l1I1IlllIlI(0.78f, 0.3f, 0.026f, 1.3f, 0.86f, 0.88f, 0.92f, 0.44f, 0.48f, 0.56f).I1lll11Il1l1lIllIll(0.4f, 0.58f, 0.63f, 0.7f).CloudPresence(0.18f, 0.06f, 0.0f, 0.04f).l1I1IlllIlI(0.0f, 0.97f, 0.98f, 1.0f, 0.97f, 0.88f, -1.0f).II1Il11l111II11IIl(0, 0.0f, 0.0f, 0.22f, 0.1f, 0, 0.0f).II1Il11l111II11IIl(0.0f, 0, 0, 0.0f, 0.0f, false).l1lIIl1IlI1IIII1llIII1l1lI(0, 0).l1IIl11lI(0.08f, -6641998).lI1l111IlIlIIIlI11IIII();
        ajN = new II1Il11l111II11IIl().II1Il11l111II11IIl(0.3f, 0.33f, 0.37f, 0.47f, 0.5f, 0.54f, 0.27f, 0.29f, 0.32f).lllIlIIIII1l(0.01f, 0.4f).l1I1IlllIlI(0.7f, 0.24f, 0.016f, 1.5f, 0.62f, 0.65f, 0.7f, 0.42f, 0.45f, 0.5f).I1lll11Il1l1lIllIll(1.0f, 0.56f, 0.6f, 0.66f).l1I1IlllIlI(48.0f, 0.95f, 0.98f, 1.05f, 0.98f, 0.62f, -1.0f).II1Il11l111II11IIl(0, 0.0f, 0.0f, 0.2f, 0.08f, 0, 0.0f).II1Il11l111II11IIl(1.0f, 672143400, -2693388, 0.1f, 0.06f, true).ll1II11l1lI1llI(0.0f).l1lIIl1IlI1IIII1llIII1l1lI(1679831104, 14000).l1IIl11lI(0.85f, -3747106).lI1l111IlIlIIIlI11IIII();
    }

    public l1111IIIII1l II1Il11l111II11IIl(ll1l1I1ll111lll1l ll1l1I1ll111lll1l2, l1I1IlllIlI l1I1IlllIlI2, I1llllIIIIllIl i1llllIIIIllIl) {
        if (__avt == 23070) {
            II1Il11l111II11IIl iI1Il11l111II11IIl = new II1Il11l111II11IIl();
            iI1Il11l111II11IIl.aiG = l1111IIIII1l.II1Il11l111II11IIl(this.aiG, ll1l1I1ll111lll1l2, ll1l1I1ll111lll1l2.ahH, 0.45f);
            float f = 1.0f - Math.clamp(ll1l1I1ll111lll1l2.ahG, 0.0f, 1.0f);
            iI1Il11l111II11IIl.aiH = l1111IIIII1l.l1I1IlllIlI(l1111IIIII1l.II1Il11l111II11IIl(this.aiH, ll1l1I1ll111lll1l2, 1.0f, 1.0f), l1111IIIII1l.II1Il11l111II11IIl(this.aiG, ll1l1I1ll111lll1l2, ll1l1I1ll111lll1l2.ahH, 0.45f), f * 0.72f);
            iI1Il11l111II11IIl.aiI = l1111IIIII1l.II1Il11l111II11IIl(this.aiI, ll1l1I1ll111lll1l2, ll1l1I1ll111lll1l2.ahH, 0.7f);
            iI1Il11l111II11IIl.acm = (float[])ll1l1I1ll111lll1l2.ahL.clone();
            iI1Il11l111II11IIl.acn = new float[]{ll1l1I1ll111lll1l2.ahO, ll1l1I1ll111lll1l2.ahP, ll1l1I1ll111lll1l2.ahQ};
            iI1Il11l111II11IIl.ahM = (float[])ll1l1I1ll111lll1l2.ahM.clone();
            iI1Il11l111II11IIl.ahN = ll1l1I1ll111lll1l2.ahN;
            float f2 = ll1l1I1ll111lll1l2.ahT ? Math.max(this.aiN, 0.018f) : this.aiN;
            iI1Il11l111II11IIl.aiN = f2 * ll1l1I1ll111lll1l2.ahS;
            iI1Il11l111II11IIl.aiO = this.aiO * ll1l1I1ll111lll1l2.ahR * ll1l1I1ll111lll1l2.ahS;
            iI1Il11l111II11IIl.aiP = this.aiP;
            iI1Il11l111II11IIl.aiQ = this.aiQ;
            iI1Il11l111II11IIl.aiR = this.aiR;
            iI1Il11l111II11IIl.aiS = this.aiS;
            iI1Il11l111II11IIl.aez = l1111IIIII1l.II1Il11l111II11IIl(this.aiT, ll1l1I1ll111lll1l2, 1.0f, 1.0f);
            iI1Il11l111II11IIl.aeA = l1111IIIII1l.II1Il11l111II11IIl(this.aiU, ll1l1I1ll111lll1l2, 1.0f, 1.0f);
            iI1Il11l111II11IIl.aiV = Math.min(1.2f, this.aiV + ll1l1I1ll111lll1l2.ahU);
            iI1Il11l111II11IIl.aiW = Math.min(1.2f, this.aiW + ll1l1I1ll111lll1l2.ahV);
            float f3 = 1.0f - Math.clamp(ll1l1I1ll111lll1l2.ahG, 0.0f, 1.0f);
            iI1Il11l111II11IIl.aiX = this.aiX * (0.2f + 0.8f * f3);
            iI1Il11l111II11IIl.aiY = this.aiY * (0.12f + 0.88f * f3);
            iI1Il11l111II11IIl.aiZ = Math.min(1.2f, this.aiZ * ll1l1I1ll111lll1l2.ahW * l1I1IlllIlI2.ll11lII1l1() * (1.0f - f * 0.55f));
            iI1Il11l111II11IIl.aeE = l1111IIIII1l.II1Il11l111II11IIl(this.ajb, ll1l1I1ll111lll1l2, 1.0f, 1.0f);
            iI1Il11l111II11IIl.ajc = this.ajc;
            iI1Il11l111II11IIl.aeM = l1I1IlllIlI2.IIII11l111I1IlI1lIl1l() ? this.ajd : 0.0f;
            iI1Il11l111II11IIl.ajf = l1I1IlllIlI2.IIIllIIl11I1111I1l1I() > 0.0f ? l1I1IlllIlI2.IIIllIIl11I1111I1l1I() : this.ajf;
            iI1Il11l111II11IIl.ajg = iI1Il11l111II11IIl.ajf > 0.0f ? 0.0f : 1.0f;
            iI1Il11l111II11IIl.Yk = new float[]{this.ajh[0] * ll1l1I1ll111lll1l2.ahI, this.ajh[1] * ll1l1I1ll111lll1l2.ahJ, this.ajh[2] * ll1l1I1ll111lll1l2.ahK};
            iI1Il11l111II11IIl.aeL = this.aji * ll1l1I1ll111lll1l2.ahX;
            iI1Il11l111II11IIl.saturation = this.ajj;
            iI1Il11l111II11IIl.ajk = ll1l1I1ll111lll1l2.ahF;
            iI1Il11l111II11IIl.ajl = Math.clamp(ll1l1I1ll111lll1l2.ahG, 0.0f, 1.0f);
            iI1Il11l111II11IIl.ajm = this.ajm;
            iI1Il11l111II11IIl.ajn = this.ajn * l1I1IlllIlI2.llI1l1l1lII1ll11I();
            iI1Il11l111II11IIl.ajo = this.ajo;
            float f4 = (float)Math.hypot(this.ajp, this.ajq) * l1I1IlllIlI2.II1lllll1Il1III1IlII1lIIIll1I();
            double range = Math.toRadians(l1I1IlllIlI2.lIlIIIlll1llI());
            iI1Il11l111II11IIl.ajp = (float)(-Math.sin(range) * (double)f4);
            iI1Il11l111II11IIl.ajq = (float)(Math.cos(range) * (double)f4);
            iI1Il11l111II11IIl.ajr = l1111IIIII1l.l1I1IlllIlI(this.ajr, ll1l1I1ll111lll1l2);
            iI1Il11l111II11IIl.ajs = this.ajs;
            iI1Il11l111II11IIl.ack = this.ajt;
            iI1Il11l111II11IIl.aju = this.aju;
            iI1Il11l111II11IIl.ajv = l1111IIIII1l.II1Il11l111II11IIl(this.ajv, ll1l1I1ll111lll1l2);
            iI1Il11l111II11IIl.aip = Math.min(1.4f, this.ajw * ll1l1I1ll111lll1l2.ahY * l1I1IlllIlI2.llIIIII11I1());
            iI1Il11l111II11IIl.ajx = this.ajx * ll1l1I1ll111lll1l2.ahY * l1I1IlllIlI2.llIIIII11I1();
            iI1Il11l111II11IIl.ajy = this.ajy;
            iI1Il11l111II11IIl.ajz = this.ajz;
            iI1Il11l111II11IIl.ajA = this.ajA;
            iI1Il11l111II11IIl.ajB = this.ajB;
            iI1Il11l111II11IIl.ajC = this.ajC * l1I1IlllIlI2.IllIlII11I1lI();
            iI1Il11l111II11IIl.ajD = l1111IIIII1l.II1Il11l111II11IIl(this.ajD, ll1l1I1ll111lll1l2);
            iI1Il11l111II11IIl.ajE = this.ajE;
            iI1Il11l111II11IIl.ajF = l1I1IlllIlI2.lII1llIlIIl1lIl1lIlIIII1lII1I();
            iI1Il11l111II11IIl.aek = 0.0f;
            if (i1llllIIIIllIl != null) {
                l1111IIIII1l.II1Il11l111II11IIl(iI1Il11l111II11IIl, i1llllIIIIllIl.IIIl1l1l1lI11II(ll1l1I1ll111lll1l2.ahF), ll1l1I1ll111lll1l2, l1I1IlllIlI2);
                iI1Il11l111II11IIl.aek = i1llllIIIIllIl.aek;
            }
            iI1Il11l111II11IIl.aiP = Math.clamp(iI1Il11l111II11IIl.aiP * l1I1IlllIlI2.IIIlIIlI1IIlll(), 0.0f, 1.0f);
            iI1Il11l111II11IIl.aek = Math.clamp(iI1Il11l111II11IIl.aek * l1I1IlllIlI2.IIIlIIlI1IIlll(), 0.0f, 1.0f);
            iI1Il11l111II11IIl.aiV = Math.min(1.6f, iI1Il11l111II11IIl.aiV * l1I1IlllIlI2.llI1I11l1llII());
            iI1Il11l111II11IIl.aiW = Math.min(1.6f, iI1Il11l111II11IIl.aiW * l1I1IlllIlI2.llI1I11l1llII());
            if (l1I1IlllIlI2.Illll1llIl1llIl1() != null) {
                l1111IIIII1l.II1Il11l111II11IIl(iI1Il11l111II11IIl, l1I1IlllIlI2.Illll1llIl1llIl1());
            }
            iI1Il11l111II11IIl.aje = l1111IIIII1l.JsonFileUtils(iI1Il11l111II11IIl.aiH);
            return new l1111IIIII1l(iI1Il11l111II11IIl);
        }
        throw new IllegalStateException();
    }

    private l1111IIIII1l(II1Il11l111II11IIl iI1Il11l111II11IIl) {
        this.aiG = iI1Il11l111II11IIl.aiG;
        this.aiH = iI1Il11l111II11IIl.aiH;
        this.aiI = iI1Il11l111II11IIl.aiI;
        this.aiJ = iI1Il11l111II11IIl.acm;
        this.aiK = iI1Il11l111II11IIl.acn;
        this.aiL = iI1Il11l111II11IIl.ahM;
        this.aiM = iI1Il11l111II11IIl.ahN;
        this.aiN = iI1Il11l111II11IIl.aiN;
        this.aiO = iI1Il11l111II11IIl.aiO;
        this.aiP = iI1Il11l111II11IIl.aiP;
        this.aiQ = iI1Il11l111II11IIl.aiQ;
        this.aiR = iI1Il11l111II11IIl.aiR;
        this.aiS = iI1Il11l111II11IIl.aiS;
        this.aiT = iI1Il11l111II11IIl.aez;
        this.aiU = iI1Il11l111II11IIl.aeA;
        this.aiV = iI1Il11l111II11IIl.aiV;
        this.aiW = iI1Il11l111II11IIl.aiW;
        this.aiX = iI1Il11l111II11IIl.aiX;
        this.aiY = iI1Il11l111II11IIl.aiY;
        this.aiZ = iI1Il11l111II11IIl.aiZ;
        this.aja = iI1Il11l111II11IIl.aek;
        this.ajb = iI1Il11l111II11IIl.aeE;
        this.ajc = iI1Il11l111II11IIl.ajc;
        this.ajd = iI1Il11l111II11IIl.aeM;
        this.aje = iI1Il11l111II11IIl.aje;
        this.ajf = iI1Il11l111II11IIl.ajf;
        this.ajg = iI1Il11l111II11IIl.ajg >= 0.0f ? iI1Il11l111II11IIl.ajg : (iI1Il11l111II11IIl.ajf > 0.0f ? 0.0f : 1.0f);
        this.ajh = iI1Il11l111II11IIl.Yk;
        this.aji = iI1Il11l111II11IIl.aeL;
        this.ajj = iI1Il11l111II11IIl.saturation;
        this.ajk = iI1Il11l111II11IIl.ajk;
        this.ajl = iI1Il11l111II11IIl.ajl;
        this.ajm = iI1Il11l111II11IIl.ajm;
        this.ajn = iI1Il11l111II11IIl.ajn;
        this.ajo = iI1Il11l111II11IIl.ajo;
        this.ajp = iI1Il11l111II11IIl.ajp;
        this.ajq = iI1Il11l111II11IIl.ajq;
        this.ajr = iI1Il11l111II11IIl.ajr;
        this.ajs = iI1Il11l111II11IIl.ajs;
        this.ajt = iI1Il11l111II11IIl.ack;
        this.aju = iI1Il11l111II11IIl.aju;
        this.ajv = iI1Il11l111II11IIl.ajv;
        this.ajw = iI1Il11l111II11IIl.aip;
        this.ajx = iI1Il11l111II11IIl.ajx;
        this.ajy = iI1Il11l111II11IIl.ajy;
        this.ajz = iI1Il11l111II11IIl.ajz;
        this.ajA = iI1Il11l111II11IIl.ajA;
        this.ajB = iI1Il11l111II11IIl.ajB;
        this.ajC = iI1Il11l111II11IIl.ajC;
        this.ajD = iI1Il11l111II11IIl.ajD;
        this.ajE = iI1Il11l111II11IIl.ajE;
        this.ajF = iI1Il11l111II11IIl.ajF;
    }

    private static int II1Il11l111II11IIl(int n, ll1l1I1ll111lll1l ll1l1I1ll111lll1l2) {
        if (n == 0) {
            return 0;
        }
        float f = (float)Math.sqrt(ll1l1I1ll111lll1l2.ahG);
        int n2 = n >>> 24 & 0xFF;
        int n3 = l1111IIIII1l.channel((float)(n >> 16 & 0xFF) * f * ll1l1I1ll111lll1l2.ahI);
        int n4 = l1111IIIII1l.channel((float)(n >> 8 & 0xFF) * f * ll1l1I1ll111lll1l2.ahJ);
        int n5 = l1111IIIII1l.channel((float)(n & 0xFF) * f * ll1l1I1ll111lll1l2.ahK);
        return n2 << 24 | n3 << 16 | n4 << 8 | n5;
    }

    public l1111IIIII1l II1Il11l111II11IIl(ll1l1I1ll111lll1l ll1l1I1ll111lll1l2, l1I1IlllIlI l1I1IlllIlI2) {
        if (__avt == 23070) {
            return this.II1Il11l111II11IIl(ll1l1I1ll111lll1l2, l1I1IlllIlI2, null);
        }
        throw new IllegalStateException();
    }

    private static int __aetherealVaultGate() {
        return 23070;
    }

    public static l1111IIIII1l II1Il11l111II11IIl(l1111IIIII1l l1111IIIII1l2, l1111IIIII1l l1111IIIII1l3, float f) {
        float f2 = Math.clamp(f, 0.0f, 1.0f);
        boolean bl = f2 < 0.5f;
        l1111IIIII1l l1111IIIII1l4 = bl ? l1111IIIII1l2 : l1111IIIII1l3;
        float f3 = bl ? 1.0f - f2 * 2.0f : f2 * 2.0f - 1.0f;
        II1Il11l111II11IIl iI1Il11l111II11IIl = new II1Il11l111II11IIl();
        iI1Il11l111II11IIl.aiG = l1111IIIII1l.l1I1IlllIlI(l1111IIIII1l2.aiG, l1111IIIII1l3.aiG, f2);
        iI1Il11l111II11IIl.aiH = l1111IIIII1l.l1I1IlllIlI(l1111IIIII1l2.aiH, l1111IIIII1l3.aiH, f2);
        iI1Il11l111II11IIl.aiI = l1111IIIII1l.l1I1IlllIlI(l1111IIIII1l2.aiI, l1111IIIII1l3.aiI, f2);
        iI1Il11l111II11IIl.acm = l1111IIIII1l.l1I1IlllIlI(l1111IIIII1l2.aiJ, l1111IIIII1l3.aiJ, f2);
        iI1Il11l111II11IIl.acn = l1111IIIII1l.l1I1IlllIlI(l1111IIIII1l2.aiK, l1111IIIII1l3.aiK, f2);
        iI1Il11l111II11IIl.ahM = l1111IIIII1l.l1I1IlllIlI(l1111IIIII1l2.aiL, l1111IIIII1l3.aiL, f2);
        iI1Il11l111II11IIl.ahN = l1111IIIII1l.FriendPreferences(l1111IIIII1l2.aiM, l1111IIIII1l3.aiM, f2);
        iI1Il11l111II11IIl.aiN = l1111IIIII1l.FriendPreferences(l1111IIIII1l2.aiN, l1111IIIII1l3.aiN, f2);
        iI1Il11l111II11IIl.aiO = l1111IIIII1l.FriendPreferences(l1111IIIII1l2.aiO, l1111IIIII1l3.aiO, f2);
        iI1Il11l111II11IIl.aiP = l1111IIIII1l.FriendPreferences(l1111IIIII1l2.aiP, l1111IIIII1l3.aiP, f2);
        iI1Il11l111II11IIl.aiQ = l1111IIIII1l.FriendPreferences(l1111IIIII1l2.aiQ, l1111IIIII1l3.aiQ, f2);
        iI1Il11l111II11IIl.aiR = l1111IIIII1l.FriendPreferences(l1111IIIII1l2.aiR, l1111IIIII1l3.aiR, f2);
        iI1Il11l111II11IIl.aiS = l1111IIIII1l.FriendPreferences(l1111IIIII1l2.aiS, l1111IIIII1l3.aiS, f2);
        iI1Il11l111II11IIl.aez = l1111IIIII1l.l1I1IlllIlI(l1111IIIII1l2.aiT, l1111IIIII1l3.aiT, f2);
        iI1Il11l111II11IIl.aeA = l1111IIIII1l.l1I1IlllIlI(l1111IIIII1l2.aiU, l1111IIIII1l3.aiU, f2);
        iI1Il11l111II11IIl.aiV = l1111IIIII1l.FriendPreferences(l1111IIIII1l2.aiV, l1111IIIII1l3.aiV, f2);
        iI1Il11l111II11IIl.aiW = l1111IIIII1l.FriendPreferences(l1111IIIII1l2.aiW, l1111IIIII1l3.aiW, f2);
        iI1Il11l111II11IIl.aiX = l1111IIIII1l.FriendPreferences(l1111IIIII1l2.aiX, l1111IIIII1l3.aiX, f2);
        iI1Il11l111II11IIl.aiY = l1111IIIII1l.FriendPreferences(l1111IIIII1l2.aiY, l1111IIIII1l3.aiY, f2);
        iI1Il11l111II11IIl.aiZ = l1111IIIII1l.FriendPreferences(l1111IIIII1l2.aiZ, l1111IIIII1l3.aiZ, f2);
        iI1Il11l111II11IIl.aek = l1111IIIII1l.FriendPreferences(l1111IIIII1l2.aja, l1111IIIII1l3.aja, f2);
        iI1Il11l111II11IIl.aeE = l1111IIIII1l.l1I1IlllIlI(l1111IIIII1l2.ajb, l1111IIIII1l3.ajb, f2);
        iI1Il11l111II11IIl.ajc = l1111IIIII1l.l1I1IlllIlI(l1111IIIII1l2.ajc, l1111IIIII1l3.ajc, f2);
        iI1Il11l111II11IIl.aeM = l1111IIIII1l4.ajd;
        iI1Il11l111II11IIl.aje = l1111IIIII1l.IllI1l1l1(l1111IIIII1l2.aje, l1111IIIII1l3.aje, f2);
        iI1Il11l111II11IIl.ajf = l1111IIIII1l2.ajg >= 1.0f ? l1111IIIII1l3.ajf : (l1111IIIII1l3.ajg >= 1.0f ? l1111IIIII1l2.ajf : l1111IIIII1l.FriendPreferences(l1111IIIII1l2.ajf, l1111IIIII1l3.ajf, f2));
        iI1Il11l111II11IIl.ajg = l1111IIIII1l.FriendPreferences(l1111IIIII1l2.ajg, l1111IIIII1l3.ajg, f2);
        iI1Il11l111II11IIl.Yk = l1111IIIII1l.l1I1IlllIlI(l1111IIIII1l2.ajh, l1111IIIII1l3.ajh, f2);
        iI1Il11l111II11IIl.aeL = l1111IIIII1l.FriendPreferences(l1111IIIII1l2.aji, l1111IIIII1l3.aji, f2);
        iI1Il11l111II11IIl.saturation = l1111IIIII1l.FriendPreferences(l1111IIIII1l2.ajj, l1111IIIII1l3.ajj, f2);
        iI1Il11l111II11IIl.ajk = l1111IIIII1l3.ajk;
        iI1Il11l111II11IIl.ajl = l1111IIIII1l.FriendPreferences(l1111IIIII1l2.ajl, l1111IIIII1l3.ajl, f2);
        if (l1111IIIII1l2.ajm == l1111IIIII1l3.ajm) {
            iI1Il11l111II11IIl.ajm = l1111IIIII1l2.ajm;
            iI1Il11l111II11IIl.ajn = l1111IIIII1l.FriendPreferences(l1111IIIII1l2.ajn, l1111IIIII1l3.ajn, f2);
            iI1Il11l111II11IIl.ajo = l1111IIIII1l.FriendPreferences(l1111IIIII1l2.ajo, l1111IIIII1l3.ajo, f2);
            iI1Il11l111II11IIl.ajr = l1111IIIII1l.IllI1l1l1(l1111IIIII1l2.ajr, l1111IIIII1l3.ajr, f2);
            iI1Il11l111II11IIl.ajs = l1111IIIII1l.FriendPreferences(l1111IIIII1l2.ajs, l1111IIIII1l3.ajs, f2);
        } else {
            iI1Il11l111II11IIl.ajm = l1111IIIII1l4.ajm;
            iI1Il11l111II11IIl.ajn = l1111IIIII1l4.ajn * f3;
            iI1Il11l111II11IIl.ajo = l1111IIIII1l4.ajo;
            iI1Il11l111II11IIl.ajr = l1111IIIII1l4.ajr;
            iI1Il11l111II11IIl.ajs = l1111IIIII1l4.ajs;
        }
        iI1Il11l111II11IIl.ajp = l1111IIIII1l.FriendPreferences(l1111IIIII1l2.ajp, l1111IIIII1l3.ajp, f2);
        iI1Il11l111II11IIl.ajq = l1111IIIII1l.FriendPreferences(l1111IIIII1l2.ajq, l1111IIIII1l3.ajq, f2);
        if (l1111IIIII1l2.ajz == l1111IIIII1l3.ajz) {
            iI1Il11l111II11IIl.ajz = l1111IIIII1l2.ajz;
            iI1Il11l111II11IIl.ack = l1111IIIII1l.FriendPreferences(l1111IIIII1l2.ajt, l1111IIIII1l3.ajt, f2);
            iI1Il11l111II11IIl.aju = l1111IIIII1l.IllI1l1l1(l1111IIIII1l2.aju, l1111IIIII1l3.aju, f2);
            iI1Il11l111II11IIl.ajv = l1111IIIII1l.IllI1l1l1(l1111IIIII1l2.ajv, l1111IIIII1l3.ajv, f2);
            iI1Il11l111II11IIl.aip = l1111IIIII1l.FriendPreferences(l1111IIIII1l2.ajw, l1111IIIII1l3.ajw, f2);
            iI1Il11l111II11IIl.ajx = l1111IIIII1l.FriendPreferences(l1111IIIII1l2.ajx, l1111IIIII1l3.ajx, f2);
            iI1Il11l111II11IIl.ajy = l1111IIIII1l.FriendPreferences(l1111IIIII1l2.ajy, l1111IIIII1l3.ajy, f2);
        } else {
            iI1Il11l111II11IIl.ajz = l1111IIIII1l4.ajz;
            iI1Il11l111II11IIl.ack = l1111IIIII1l4.ajt * f3;
            iI1Il11l111II11IIl.aju = l1111IIIII1l4.aju;
            iI1Il11l111II11IIl.ajv = l1111IIIII1l4.ajv;
            iI1Il11l111II11IIl.aip = l1111IIIII1l4.ajw;
            iI1Il11l111II11IIl.ajx = l1111IIIII1l4.ajx;
            iI1Il11l111II11IIl.ajy = l1111IIIII1l4.ajy;
        }
        iI1Il11l111II11IIl.ajA = l1111IIIII1l4.ajA;
        iI1Il11l111II11IIl.ajB = l1111IIIII1l4.ajB;
        iI1Il11l111II11IIl.ajC = l1111IIIII1l.FriendPreferences(l1111IIIII1l2.ajC, l1111IIIII1l3.ajC, f2);
        iI1Il11l111II11IIl.ajD = l1111IIIII1l.IllI1l1l1(l1111IIIII1l2.ajD, l1111IIIII1l3.ajD, f2);
        iI1Il11l111II11IIl.ajE = l1111IIIII1l.FriendPreferences(l1111IIIII1l2.ajE, l1111IIIII1l3.ajE, f2);
        iI1Il11l111II11IIl.ajF = l1111IIIII1l3.ajE > 0.0f ? l1111IIIII1l3.ajF : l1111IIIII1l2.ajF;
        return new l1111IIIII1l(iI1Il11l111II11IIl);
    }

    private static float ll1I1I1Il1l111l1I11Ill11I11l1(float f) {
        return 1.0f + (f - 1.0f) * 0.5f;
    }

    private static float FriendPreferences(float f, float f2, float f3) {
        return f + (f2 - f) * f3;
    }

    private static int IllI1l1l1(int n, int n2, float f) {
        int n3 = l1111IIIII1l.channel((float)(n >>> 24 & 0xFF) + (float)((n2 >>> 24 & 0xFF) - (n >>> 24 & 0xFF)) * f);
        int n4 = l1111IIIII1l.channel((float)(n >> 16 & 0xFF) + (float)((n2 >> 16 & 0xFF) - (n >> 16 & 0xFF)) * f);
        int n5 = l1111IIIII1l.channel((float)(n >> 8 & 0xFF) + (float)((n2 >> 8 & 0xFF) - (n >> 8 & 0xFF)) * f);
        int n6 = l1111IIIII1l.channel((float)(n & 0xFF) + (float)((n2 & 0xFF) - (n & 0xFF)) * f);
        return n3 << 24 | n4 << 16 | n5 << 8 | n6;
    }

    public static final class II1Il11l111II11IIl {
        private float[] aiG = new float[]{0.0f, 0.0f, 0.0f};
        private float[] aiH = new float[]{0.0f, 0.0f, 0.0f};
        private float[] aiI = new float[]{0.0f, 0.0f, 0.0f};
        private float[] acm = new float[]{0.0f, 1.0f, 0.0f};
        private float[] acn = new float[]{1.0f, 1.0f, 1.0f};
        private float[] ahM = new float[]{0.0f, 1.0f, 0.0f};
        private float ahN = 1.0f;
        private float aiN;
        private float aiO;
        private float aiP;
        private float aiQ;
        private float aiR = 0.013f;
        private float aiS = 1.2f;
        private float[] aez = new float[]{1.0f, 1.0f, 1.0f};
        private float[] aeA = new float[]{0.5f, 0.5f, 0.5f};
        private float aiV;
        private float aiW;
        private float aiX;
        private float aiY;
        private float aiZ;
        private float aek;
        private float[] aeE = new float[]{0.5f, 0.5f, 0.5f};
        private float[] ajc = new float[]{0.85f, 0.9f, 1.0f};
        private float aeM;
        private int aje = -8355712;
        private float ajf = 128.0f;
        private float ajg = -1.0f;
        private float[] Yk = new float[]{1.0f, 1.0f, 1.0f};
        private float aeL = 1.0f;
        private float saturation = 1.0f;
        private float ajk = -1.0f;
        private float ajl = 1.0f;
        private int ajm = 0;
        private float ajn;
        private float ajo;
        private float ajp;
        private float ajq;
        private int ajr;
        private float ajs;
        private float ack;
        private int aju;
        private int ajv;
        private float aip;
        private float ajx;
        private float ajy = 1.0f;
        private boolean ajz;
        private int ajA;
        private int ajB;
        private float ajC;
        private int ajD = -8355712;
        private float ajE;
        private float ajF = 1.0f;
        private static final int __avt = 23070;

        private II1Il11l111II11IIl ll1II11l1lI1llI(float f) {
            this.ajy = f;
            return this;
        }

        private II1Il11l111II11IIl II1Il11I11lIlII1I1l11lIlIIl1l(float f, float f2, float f3, float f4) {
            this.aeM = f;
            this.ajc = new float[]{f2, f3, f4};
            return this;
        }

        private II1Il11l111II11IIl l1I1IlllIlI(float f, float f2, float f3, float f4, float f5, float f6, float f7, float f8, float f9, float f10) {
            this.aiP = f;
            this.aiQ = f2;
            this.aiR = f3;
            this.aiS = f4;
            this.aez = new float[]{f5, f6, f7};
            this.aeA = new float[]{f8, f9, f10};
            return this;
        }

        private II1Il11l111II11IIl l1I1IlllIlI(float f, float f2, float f3, float f4, float f5, float f6, float f7) {
            this.ajf = f;
            this.Yk = new float[]{f2, f3, f4};
            this.aeL = f5;
            this.saturation = f6;
            this.ajk = f7;
            return this;
        }

        private II1Il11l111II11IIl l1lIIl1IlI1IIII1llIII1l1lI(int n, int n2) {
            this.ajA = n;
            this.ajB = n2;
            return this;
        }

        private II1Il11l111II11IIl l11I1l1l11l111IIl1(float f) {
            this.ajE = f;
            return this;
        }

        private II1Il11l111II11IIl II1Il11l111II11IIl(int n, float f, float f2, float f3, float f4, int n2, float f5) {
            this.ajm = n;
            this.ajn = f;
            this.ajo = f2;
            this.ajp = f3;
            this.ajq = f4;
            this.ajr = n2;
            this.ajs = f5;
            return this;
        }

        private II1Il11l111II11IIl I1lll11Il1l1lIllIll(float f, float f2, float f3, float f4) {
            this.aiZ = f;
            this.aeE = new float[]{f2, f3, f4};
            return this;
        }

        private II1Il11l111II11IIl() {
        }

        private l1111IIIII1l lI1l111IlIlIIIlI11IIII() {
            return new l1111IIIII1l(this);
        }

        private II1Il11l111II11IIl II1Il11l111II11IIl(float f, int n, int n2, float f2, float f3, boolean bl) {
            this.ack = f;
            this.aju = n;
            this.ajv = n2;
            this.aip = f2;
            this.ajx = f3;
            this.ajz = bl;
            return this;
        }

        private II1Il11l111II11IIl lllIlIIIII1l(float f, float f2) {
            if (__avt == 23070) {
                this.aiN = f;
                this.aiO = f2;
                return this;
            }
            throw new IllegalStateException();
        }

        private static int __aetherealVaultGate() {
            return 23070;
        }

        private II1Il11l111II11IIl CloudPresence(float f, float f2, float f3, float f4) {
            this.aiV = f;
            this.aiW = f2;
            this.aiX = f3;
            this.aiY = f4;
            return this;
        }

        private II1Il11l111II11IIl l1IIl11lI(float f, int n) {
            this.ajC = f;
            this.ajD = n;
            return this;
        }

        private II1Il11l111II11IIl II1Il11l111II11IIl(float f, float f2, float f3, float f4, float f5, float f6, float f7, float f8, float f9) {
            if (__avt == 23070) {
                this.aiG = new float[]{f, f2, f3};
                this.aiH = new float[]{f4, f5, f6};
                this.aiI = new float[]{f7, f8, f9};
                return this;
            }
            throw new IllegalStateException();
        }
    }

    public static final class l1I1IlllIlI
    {
        private final float ajQ;
        private final float ajR;
        private final float ajS;
        private final float ajT;
        private final float ajU;
        private final float ajV;
        private final float ajW;
        private final boolean ajX;
        private final float ajY;
        private final III1l1lIl1lI1Il11l1 ajZ;
        private final float aka;
        private final float akb;
        private static final int __avt = 23070;

        public float II1lllll1Il1III1IlII1lIIIll1I() {
            return this.ajR;
        }

        public float lII1llIlIIl1lIl1lIlIIII1lII1I() {
            return this.ajY;
        }

        public l1I1IlllIlI(float f, float f2, float f3, float f4, float f5, float f6, float f7, boolean bl, float f8, III1l1lIl1lI1Il11l1 iII1l1lIl1lI1Il11l1, float f9, float f10) {
            this.ajQ = f;
            this.ajR = f2;
            this.ajS = f3;
            this.ajT = f4;
            this.ajU = f5;
            this.ajV = f6;
            this.ajW = f7;
            this.ajX = bl;
            this.ajY = f8;
            this.ajZ = iII1l1lIl1lI1Il11l1;
            this.aka = f9;
            this.akb = f10;
        }

        public float IllIlII11I1lI() {
            return this.ajU;
        }

        public float ll11lII1l1() {
            return this.ajV;
        }

        public float llI1I11l1llII() {
            return this.akb;
        }

        public float IIIllIIl11I1111I1l1I() {
            return this.ajW;
        }

        public float lIlIIIlll1llI() {
            return this.ajS;
        }

        private static int __aetherealVaultGate() {
            return 23070;
        }

        public III1l1lIl1lI1Il11l1 Illll1llIl1llIl1() {
            return this.ajZ;
        }

        public float llIIIII11I1() {
            return this.ajT;
        }

        public float llI1l1l1lII1ll11I() {
            return this.ajQ;
        }

        public final int llI1l1l1lII1ll11I_R1() {
            return 0;
        }

        public boolean IIII11l111I1IlI1lIl1l() {
            return this.ajX;
        }

        public float IIIlIIlI1IIlll() {
            return this.aka;
        }
    }
}

