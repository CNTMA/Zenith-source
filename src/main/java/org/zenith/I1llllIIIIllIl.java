/*
 * Decompiled with CFR 0.152.
 */
package org.zenith;

import java.lang.invoke.MethodHandle;
import java.lang.runtime.ObjectMethods;
import java.util.function.Consumer;
import org.zenith.III1l1lIl1lI1Il11l1;
import org.zenith.l1111IIIII1l;

public final class I1llllIIIIllIl {
    public final String aei;
    private final l1I1IlllIlI[] aej;
    public final float aek;
    public static final I1llllIIIIllIl ael;
    public static final I1llllIIIIllIl aem;
    public static final I1llllIIIIllIl aen;
    public static final I1llllIIIIllIl aeo;
    public static final I1llllIIIIllIl aep;
    public static final I1llllIIIIllIl aeq;
    public static final I1llllIIIIllIl aer;
    public static final I1llllIIIIllIl aes;
    public static final I1llllIIIIllIl aet;
    public static final I1llllIIIIllIl aeu;
    private static final int __avt = 23070;

    private static int __aetherealVaultGate() {
        return 23070;
    }

    private static float llI1lIII(float f, float f2) {
        float f3 = f2 - f;
        return f3 <= 0.0f ? f3 + 24.0f : f3;
    }

    static {
        __avt = I1llllIIIIllIl.__aetherealVaultGate();
        ael = new I1llllIIIIllIl("clear", new l1I1IlllIlI[]{new l1I1IlllIlI(0.0f, new float[]{0.018f, 0.03f, 0.075f}, new float[]{0.055f, 0.08f, 0.15f}, new float[]{0.02f, 0.028f, 0.05f}, new float[]{0.13f, 0.16f, 0.235f}, new float[]{0.04f, 0.052f, 0.085f}, 0.22f, 0.35f, 1.05f, 0.018f, 0.16f, new float[]{0.07f, 0.1f, 0.18f}, 0.8f, 0.42f, 0.0f, 0.22f, 0.02f, 0.3f, 0.72f, 0.0f), new l1I1IlllIlI(4.8f, new float[]{0.055f, 0.105f, 0.235f}, new float[]{0.28f, 0.26f, 0.33f}, new float[]{0.055f, 0.07f, 0.105f}, new float[]{0.43f, 0.43f, 0.52f}, new float[]{0.15f, 0.165f, 0.23f}, 0.24f, 0.28f, 1.05f, 0.019f, 0.3f, new float[]{0.34f, 0.31f, 0.38f}, 0.34f, 0.16f, 0.0f, 0.08f, 0.022f, 0.35f, 0.8f, 0.0f), new l1I1IlllIlI(6.3f, new float[]{0.14f, 0.265f, 0.545f}, new float[]{0.98f, 0.64f, 0.43f}, new float[]{0.12f, 0.115f, 0.145f}, new float[]{1.0f, 0.815f, 0.67f}, new float[]{0.4f, 0.39f, 0.5f}, 0.28f, 0.18f, 1.05f, 0.02f, 0.42f, new float[]{0.98f, 0.68f, 0.48f}, 0.05f, 0.02f, 0.0f, 0.02f, 0.032f, 0.95f, 0.92f, 0.0f), new l1I1IlllIlI(8.0f, new float[]{0.15f, 0.35f, 0.74f}, new float[]{0.76f, 0.83f, 0.93f}, new float[]{0.23f, 0.29f, 0.38f}, new float[]{1.0f, 0.985f, 0.955f}, new float[]{0.62f, 0.685f, 0.805f}, 0.3f, 0.1f, 1.05f, 0.02f, 0.26f, new float[]{0.72f, 0.8f, 0.92f}, 0.0f, 0.0f, 0.0f, 0.0f, 0.03f, 0.85f, 1.02f, 0.0f), new l1I1IlllIlI(12.0f, new float[]{0.095f, 0.315f, 0.8f}, new float[]{0.73f, 0.86f, 0.985f}, new float[]{0.25f, 0.32f, 0.42f}, new float[]{1.0f, 1.0f, 1.0f}, new float[]{0.66f, 0.74f, 0.865f}, 0.32f, 0.07f, 1.0f, 0.021f, 0.2f, new float[]{0.76f, 0.865f, 0.965f}, 0.0f, 0.0f, 0.0f, 0.0f, 0.03f, 0.88f, 1.08f, 0.0f), new l1I1IlllIlI(16.8f, new float[]{0.135f, 0.335f, 0.735f}, new float[]{0.8f, 0.83f, 0.91f}, new float[]{0.235f, 0.29f, 0.375f}, new float[]{1.0f, 0.975f, 0.93f}, new float[]{0.64f, 0.69f, 0.8f}, 0.3f, 0.11f, 1.05f, 0.02f, 0.28f, new float[]{0.82f, 0.82f, 0.9f}, 0.0f, 0.0f, 0.0f, 0.0f, 0.03f, 0.88f, 1.0f, 0.0f), new l1I1IlllIlI(18.3f, new float[]{0.13f, 0.23f, 0.5f}, new float[]{1.0f, 0.58f, 0.36f}, new float[]{0.115f, 0.105f, 0.135f}, new float[]{1.0f, 0.76f, 0.6f}, new float[]{0.395f, 0.36f, 0.46f}, 0.28f, 0.2f, 1.05f, 0.02f, 0.46f, new float[]{1.0f, 0.62f, 0.41f}, 0.06f, 0.03f, 0.0f, 0.03f, 0.032f, 0.95f, 0.9f, 0.0f), new l1I1IlllIlI(20.5f, new float[]{0.045f, 0.08f, 0.195f}, new float[]{0.2f, 0.18f, 0.275f}, new float[]{0.045f, 0.058f, 0.09f}, new float[]{0.33f, 0.34f, 0.44f}, new float[]{0.11f, 0.125f, 0.185f}, 0.24f, 0.3f, 1.05f, 0.019f, 0.26f, new float[]{0.25f, 0.24f, 0.33f}, 0.48f, 0.22f, 0.0f, 0.14f, 0.022f, 0.34f, 0.78f, 0.0f)});
        aem = new I1llllIIIIllIl("storm", new l1I1IlllIlI[]{new l1I1IlllIlI(0.0f, new float[]{0.022f, 0.028f, 0.036f}, new float[]{0.052f, 0.06f, 0.07f}, new float[]{0.016f, 0.02f, 0.026f}, new float[]{0.115f, 0.13f, 0.15f}, new float[]{0.026f, 0.032f, 0.04f}, 0.97f, 0.9f, 1.55f, 0.036f, 0.44f, new float[]{0.06f, 0.068f, 0.08f}, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.05f, 0.66f, 0.26f), new l1I1IlllIlI(4.8f, new float[]{0.048f, 0.055f, 0.066f}, new float[]{0.105f, 0.11f, 0.125f}, new float[]{0.03f, 0.035f, 0.042f}, new float[]{0.2f, 0.215f, 0.24f}, new float[]{0.05f, 0.058f, 0.07f}, 0.96f, 0.88f, 1.55f, 0.036f, 0.48f, new float[]{0.115f, 0.12f, 0.135f}, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.06f, 0.72f, 0.24f), new l1I1IlllIlI(6.3f, new float[]{0.085f, 0.092f, 0.105f}, new float[]{0.25f, 0.195f, 0.175f}, new float[]{0.05f, 0.055f, 0.065f}, new float[]{0.34f, 0.315f, 0.315f}, new float[]{0.08f, 0.085f, 0.098f}, 0.97f, 0.86f, 1.55f, 0.038f, 0.56f, new float[]{0.245f, 0.205f, 0.19f}, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.08f, 0.8f, 0.28f), new l1I1IlllIlI(8.0f, new float[]{0.135f, 0.155f, 0.175f}, new float[]{0.265f, 0.29f, 0.31f}, new float[]{0.07f, 0.08f, 0.092f}, new float[]{0.45f, 0.48f, 0.51f}, new float[]{0.092f, 0.105f, 0.122f}, 0.97f, 0.85f, 1.55f, 0.038f, 0.52f, new float[]{0.265f, 0.29f, 0.312f}, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.1f, 0.88f, 0.3f), new l1I1IlllIlI(12.0f, new float[]{0.16f, 0.185f, 0.205f}, new float[]{0.31f, 0.34f, 0.36f}, new float[]{0.082f, 0.094f, 0.108f}, new float[]{0.51f, 0.545f, 0.575f}, new float[]{0.1f, 0.115f, 0.135f}, 0.98f, 0.85f, 1.6f, 0.04f, 0.55f, new float[]{0.305f, 0.335f, 0.358f}, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.1f, 0.92f, 0.34f), new l1I1IlllIlI(16.8f, new float[]{0.14f, 0.158f, 0.176f}, new float[]{0.28f, 0.3f, 0.318f}, new float[]{0.072f, 0.082f, 0.095f}, new float[]{0.47f, 0.495f, 0.522f}, new float[]{0.094f, 0.107f, 0.125f}, 0.97f, 0.86f, 1.55f, 0.039f, 0.54f, new float[]{0.278f, 0.298f, 0.318f}, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.09f, 0.88f, 0.32f), new l1I1IlllIlI(18.3f, new float[]{0.082f, 0.088f, 0.1f}, new float[]{0.255f, 0.19f, 0.165f}, new float[]{0.048f, 0.053f, 0.062f}, new float[]{0.33f, 0.3f, 0.298f}, new float[]{0.078f, 0.082f, 0.094f}, 0.97f, 0.87f, 1.55f, 0.038f, 0.58f, new float[]{0.25f, 0.2f, 0.18f}, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.08f, 0.8f, 0.3f), new l1I1IlllIlI(20.5f, new float[]{0.04f, 0.046f, 0.056f}, new float[]{0.09f, 0.095f, 0.108f}, new float[]{0.026f, 0.03f, 0.037f}, new float[]{0.175f, 0.188f, 0.21f}, new float[]{0.042f, 0.049f, 0.06f}, 0.97f, 0.89f, 1.55f, 0.037f, 0.46f, new float[]{0.098f, 0.104f, 0.118f}, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.06f, 0.7f, 0.28f)});
        aen = new I1llllIIIIllIl("stars", new l1I1IlllIlI[]{new l1I1IlllIlI(0.0f, new float[]{0.012f, 0.02f, 0.058f}, new float[]{0.05f, 0.078f, 0.15f}, new float[]{0.014f, 0.02f, 0.04f}, new float[]{0.3f, 0.36f, 0.5f}, new float[]{0.055f, 0.075f, 0.13f}, 0.34f, 0.38f, 1.2f, 0.014f, 0.18f, new float[]{0.07f, 0.105f, 0.195f}, 1.15f, 1.0f, 0.0f, 0.55f, 0.024f, 0.6f, 0.7f, 0.0f), new l1I1IlllIlI(4.8f, new float[]{0.02f, 0.032f, 0.082f}, new float[]{0.09f, 0.115f, 0.195f}, new float[]{0.02f, 0.028f, 0.05f}, new float[]{0.34f, 0.395f, 0.53f}, new float[]{0.065f, 0.085f, 0.145f}, 0.34f, 0.36f, 1.2f, 0.014f, 0.22f, new float[]{0.105f, 0.13f, 0.21f}, 1.05f, 0.92f, 0.0f, 0.48f, 0.024f, 0.58f, 0.74f, 0.0f), new l1I1IlllIlI(6.3f, new float[]{0.03f, 0.048f, 0.11f}, new float[]{0.195f, 0.165f, 0.225f}, new float[]{0.026f, 0.034f, 0.058f}, new float[]{0.43f, 0.43f, 0.52f}, new float[]{0.08f, 0.095f, 0.155f}, 0.34f, 0.34f, 1.2f, 0.015f, 0.28f, new float[]{0.185f, 0.165f, 0.23f}, 0.98f, 0.86f, 0.0f, 0.44f, 0.026f, 0.66f, 0.78f, 0.0f), new l1I1IlllIlI(8.0f, new float[]{0.04f, 0.062f, 0.145f}, new float[]{0.15f, 0.185f, 0.3f}, new float[]{0.032f, 0.042f, 0.07f}, new float[]{0.48f, 0.52f, 0.64f}, new float[]{0.09f, 0.11f, 0.175f}, 0.34f, 0.34f, 1.2f, 0.015f, 0.26f, new float[]{0.15f, 0.185f, 0.295f}, 0.95f, 0.84f, 0.0f, 0.44f, 0.026f, 0.7f, 0.82f, 0.0f), new l1I1IlllIlI(12.0f, new float[]{0.048f, 0.075f, 0.175f}, new float[]{0.175f, 0.215f, 0.345f}, new float[]{0.036f, 0.048f, 0.078f}, new float[]{0.545f, 0.59f, 0.715f}, new float[]{0.1f, 0.122f, 0.19f}, 0.34f, 0.32f, 1.2f, 0.016f, 0.24f, new float[]{0.175f, 0.215f, 0.335f}, 0.9f, 0.8f, 0.0f, 0.42f, 0.028f, 0.74f, 0.86f, 0.0f), new l1I1IlllIlI(16.8f, new float[]{0.042f, 0.066f, 0.152f}, new float[]{0.155f, 0.19f, 0.308f}, new float[]{0.033f, 0.044f, 0.072f}, new float[]{0.5f, 0.54f, 0.66f}, new float[]{0.092f, 0.112f, 0.178f}, 0.34f, 0.33f, 1.2f, 0.015f, 0.26f, new float[]{0.155f, 0.19f, 0.3f}, 0.95f, 0.84f, 0.0f, 0.44f, 0.026f, 0.7f, 0.82f, 0.0f), new l1I1IlllIlI(18.3f, new float[]{0.03f, 0.048f, 0.112f}, new float[]{0.2f, 0.16f, 0.22f}, new float[]{0.026f, 0.034f, 0.058f}, new float[]{0.43f, 0.42f, 0.51f}, new float[]{0.08f, 0.095f, 0.155f}, 0.34f, 0.34f, 1.2f, 0.015f, 0.3f, new float[]{0.19f, 0.16f, 0.225f}, 1.0f, 0.88f, 0.0f, 0.48f, 0.026f, 0.66f, 0.78f, 0.0f), new l1I1IlllIlI(20.5f, new float[]{0.018f, 0.028f, 0.075f}, new float[]{0.07f, 0.098f, 0.175f}, new float[]{0.018f, 0.025f, 0.046f}, new float[]{0.33f, 0.385f, 0.52f}, new float[]{0.062f, 0.082f, 0.14f}, 0.34f, 0.37f, 1.2f, 0.014f, 0.2f, new float[]{0.09f, 0.118f, 0.2f}, 1.1f, 0.96f, 0.0f, 0.52f, 0.024f, 0.6f, 0.72f, 0.0f)});
        aeo = I1llllIIIIllIl.II1Il11l111II11IIl("cumulus", ael, 0.0f, iI1Il11l111II11IIl -> {
            boolean bl = !iI1Il11l111II11IIl.lllllllIl11I1I11lI1111l111IIlI();
            iI1Il11l111II11IIl.aeB = bl ? 0.56f : 0.34f;
            iI1Il11l111II11IIl.lI1ll1II1lIIl = 1.22f;
            iI1Il11l111II11IIl.aeC = Math.max(iI1Il11l111II11IIl.aeC, 0.14f);
            iI1Il11l111II11IIl.speed = 0.028f;
            iI1Il11l111II11IIl.aeD *= 1.1f;
            iI1Il11l111II11IIl.aez = I1llllIIIIllIl.II1Il11l111II11IIl(iI1Il11l111II11IIl.aez, 1.03f, 1.03f, 1.03f);
            iI1Il11l111II11IIl.aeF *= 0.7f;
        });
        aep = I1llllIIIIllIl.II1Il11l111II11IIl("cirrus", ael, 0.85f, iI1Il11l111II11IIl -> {
            iI1Il11l111II11IIl.aeB *= 0.35f;
            iI1Il11l111II11IIl.aew = I1llllIIIIllIl.II1Il11l111II11IIl(iI1Il11l111II11IIl.aew, 0.92f, 0.96f, 1.05f);
            iI1Il11l111II11IIl.aeD *= 0.9f;
        });
        aeq = I1llllIIIIllIl.II1Il11l111II11IIl("overcast", ael, 0.0f, iI1Il11l111II11IIl -> {
            iI1Il11l111II11IIl.aew = I1llllIIIIllIl.IllI1l1l1(iI1Il11l111II11IIl.aew, 0.85f, 0.84f);
            iI1Il11l111II11IIl.aex = I1llllIIIIllIl.IllI1l1l1(iI1Il11l111II11IIl.aex, 0.8f, 0.86f);
            iI1Il11l111II11IIl.aey = I1llllIIIIllIl.IllI1l1l1(iI1Il11l111II11IIl.aey, 0.8f, 0.86f);
            iI1Il11l111II11IIl.aez = I1llllIIIIllIl.IllI1l1l1(iI1Il11l111II11IIl.aez, 0.7f, 0.86f);
            iI1Il11l111II11IIl.aeA = I1llllIIIIllIl.IllI1l1l1(iI1Il11l111II11IIl.aeA, 0.6f, 0.82f);
            iI1Il11l111II11IIl.aeE = I1llllIIIIllIl.IllI1l1l1(iI1Il11l111II11IIl.aeE, 0.8f, 0.88f);
            iI1Il11l111II11IIl.aeB = 0.96f;
            iI1Il11l111II11IIl.aeC = 0.4f;
            iI1Il11l111II11IIl.lI1ll1II1lIIl = 1.45f;
            iI1Il11l111II11IIl.speed = 0.022f;
            iI1Il11l111II11IIl.aeD = Math.max(iI1Il11l111II11IIl.aeD, 0.6f);
            iI1Il11l111II11IIl.aeF = 0.0f;
            iI1Il11l111II11IIl.aeG = 0.0f;
            iI1Il11l111II11IIl.aeI = 0.0f;
            iI1Il11l111II11IIl.aeJ = 0.0f;
            iI1Il11l111II11IIl.aeK = 0.12f;
            iI1Il11l111II11IIl.aeL *= 0.92f;
        });
        aer = I1llllIIIIllIl.II1Il11l111II11IIl("golden", ael, 0.25f, iI1Il11l111II11IIl -> {
            if (!iI1Il11l111II11IIl.lllllllIl11I1I11lI1111l111IIlI()) {
                iI1Il11l111II11IIl.aex = I1llllIIIIllIl.II1Il11l111II11IIl(iI1Il11l111II11IIl.aex, 1.22f, 0.97f, 0.7f);
                iI1Il11l111II11IIl.aew = I1llllIIIIllIl.II1Il11l111II11IIl(iI1Il11l111II11IIl.aew, 1.06f, 0.94f, 0.84f);
                iI1Il11l111II11IIl.aeE = I1llllIIIIllIl.II1Il11l111II11IIl(iI1Il11l111II11IIl.aeE, 1.0f, 0.7f, 0.42f, 0.55f);
                iI1Il11l111II11IIl.aez = I1llllIIIIllIl.II1Il11l111II11IIl(iI1Il11l111II11IIl.aez, 1.08f, 0.9f, 0.7f);
                iI1Il11l111II11IIl.aeD *= 1.5f;
                iI1Il11l111II11IIl.aeK *= 1.25f;
            }
            iI1Il11l111II11IIl.aeB = Math.max(iI1Il11l111II11IIl.aeB, 0.36f);
        });
        aes = I1llllIIIIllIl.II1Il11l111II11IIl("aurora", ael, 0.0f, iI1Il11l111II11IIl -> {
            iI1Il11l111II11IIl.aew = I1llllIIIIllIl.II1Il11l111II11IIl(iI1Il11l111II11IIl.aew, 0.84f, 0.94f, 1.08f);
            iI1Il11l111II11IIl.aeB *= 0.45f;
            iI1Il11l111II11IIl.aeH = iI1Il11l111II11IIl.lllllllIl11I1I11lI1111l111IIlI() ? 0.9f : 0.1f;
            iI1Il11l111II11IIl.aeF = Math.min(1.2f, iI1Il11l111II11IIl.aeF * 1.25f);
            iI1Il11l111II11IIl.aeG = Math.min(1.2f, iI1Il11l111II11IIl.aeG * 1.15f);
        });
        aet = I1llllIIIIllIl.II1Il11l111II11IIl("haze", ael, 0.15f, iI1Il11l111II11IIl -> {
            if (!iI1Il11l111II11IIl.lllllllIl11I1I11lI1111l111IIlI()) {
                iI1Il11l111II11IIl.aex = I1llllIIIIllIl.II1Il11l111II11IIl(iI1Il11l111II11IIl.aex, 0.94f, 0.88f, 0.76f, 0.4f);
                iI1Il11l111II11IIl.aew = I1llllIIIIllIl.II1Il11l111II11IIl(iI1Il11l111II11IIl.aew, 0.42f, 0.56f, 0.78f, 0.35f);
                iI1Il11l111II11IIl.aeE = I1llllIIIIllIl.II1Il11l111II11IIl(iI1Il11l111II11IIl.aeE, 0.98f, 0.9f, 0.76f, 0.5f);
                iI1Il11l111II11IIl.aeD = Math.max(iI1Il11l111II11IIl.aeD, 0.85f);
                iI1Il11l111II11IIl.aeK *= 1.1f;
            }
            iI1Il11l111II11IIl.aeB *= 0.4f;
            iI1Il11l111II11IIl.aeF *= 0.45f;
            iI1Il11l111II11IIl.aeG *= 0.35f;
        });
        aeu = I1llllIIIIllIl.II1Il11l111II11IIl("frosty", ael, 0.2f, iI1Il11l111II11IIl -> {
            iI1Il11l111II11IIl.aew = I1llllIIIIllIl.II1Il11l111II11IIl(iI1Il11l111II11IIl.aew, 0.76f, 0.94f, 1.18f);
            iI1Il11l111II11IIl.aex = I1llllIIIIllIl.II1Il11l111II11IIl(iI1Il11l111II11IIl.aex, 0.9f, 0.98f, 1.08f);
            iI1Il11l111II11IIl.aeE = I1llllIIIIllIl.II1Il11l111II11IIl(iI1Il11l111II11IIl.aeE, 0.88f, 0.97f, 1.1f);
            iI1Il11l111II11IIl.aeD *= 0.6f;
            iI1Il11l111II11IIl.aeB *= 0.5f;
            iI1Il11l111II11IIl.aeF = Math.min(1.3f, iI1Il11l111II11IIl.aeF * 1.3f);
            iI1Il11l111II11IIl.aeG = Math.min(1.3f, iI1Il11l111II11IIl.aeG * 1.3f);
            iI1Il11l111II11IIl.aeL *= 1.04f;
            iI1Il11l111II11IIl.aeK *= 1.1f;
        });
    }

    public static I1llllIIIIllIl IlIl1II1ll11(String string) {
        return switch (string) {
            case "clear" -> ael;
            case "cumulus" -> aeo;
            case "cirrus" -> aep;
            case "overcast" -> aeq;
            case "storm" -> aem;
            case "golden" -> aer;
            case "stars" -> aen;
            case "aurora" -> aes;
            case "haze" -> aet;
            case "frosty" -> aeu;
            default -> null;
        };
    }

    private I1llllIIIIllIl(String string, l1I1IlllIlI[] l1I1IlllIlIArray, float f) {
        this.aei = string;
        this.aej = l1I1IlllIlIArray;
        this.aek = f;
    }

    private static float[] IllI1l1l1(float[] fArray, float f, float f2) {
        float f3 = fArray[0] * 0.2126f + fArray[1] * 0.7152f + fArray[2] * 0.0722f;
        return new float[]{(fArray[0] + (f3 * 0.96f - fArray[0]) * f) * f2, (fArray[1] + (f3 * 0.99f - fArray[1]) * f) * f2, (fArray[2] + (f3 * 1.05f - fArray[2]) * f) * f2};
    }

    private static float[] II1Il11l111II11IIl(float[] fArray, float f, float f2, float f3, float f4) {
        return new float[]{fArray[0] + (f - fArray[0]) * f4, fArray[1] + (f2 - fArray[1]) * f4, fArray[2] + (f3 - fArray[2]) * f4};
    }

    private I1llllIIIIllIl(String string, l1I1IlllIlI[] l1I1IlllIlIArray) {
        this(string, l1I1IlllIlIArray, 0.0f);
    }

    private static float FriendPreferences(float f, float f2, float f3) {
        return f + (f2 - f) * f3;
    }

    public l1I1IlllIlI IIIl1l1l1lI11II(float f) {
        int n;
        float f2 = f % 24.0f;
        if (f2 < 0.0f) {
            f2 += 24.0f;
        }
        for (n = 0; n < this.aej.length && this.aej[n].I111I1I1II1I1lllll1I1IlI11() <= f2; ++n) {
        }
        l1I1IlllIlI l1I1IlllIlI2 = this.aej[n % this.aej.length];
        l1I1IlllIlI l1I1IlllIlI3 = this.aej[(n - 1 + this.aej.length) % this.aej.length];
        float f3 = I1llllIIIIllIl.llI1lIII(l1I1IlllIlI3.I111I1I1II1I1lllll1I1IlI11(), l1I1IlllIlI2.I111I1I1II1I1lllll1I1IlI11());
        float f4 = f3 <= 0.0f ? 0.0f : Math.clamp(I1llllIIIIllIl.llI1lIII(l1I1IlllIlI3.I111I1I1II1I1lllll1I1IlI11(), f2) / f3, 0.0f, 1.0f);
        f4 = f4 * f4 * (3.0f - 2.0f * f4);
        return new l1I1IlllIlI(f2, I1llllIIIIllIl.II1Il11l111II11IIl(l1I1IlllIlI3.llI1Illll1lI1l11II11IlI11lI1(), l1I1IlllIlI2.llI1Illll1lI1l11II11IlI11lI1(), f4), I1llllIIIIllIl.II1Il11l111II11IIl(l1I1IlllIlI3.lIIlllI1I1I11III(), l1I1IlllIlI2.lIIlllI1I1I11III(), f4), I1llllIIIIllIl.II1Il11l111II11IIl(l1I1IlllIlI3.I1Il11I1I1II111lI1lI1l(), l1I1IlllIlI2.I1Il11I1I1II111lI1lI1l(), f4), I1llllIIIIllIl.II1Il11l111II11IIl(l1I1IlllIlI3.III1111II1ll(), l1I1IlllIlI2.III1111II1ll(), f4), I1llllIIIIllIl.II1Il11l111II11IIl(l1I1IlllIlI3.llIII1l1l1I1lII11Il11l1IIIl(), l1I1IlllIlI2.llIII1l1l1I1lII11Il11l1IIIl(), f4), I1llllIIIIllIl.FriendPreferences(l1I1IlllIlI3.IlII111I111111lIllI1l1II11(), l1I1IlllIlI2.IlII111I111111lIllI1l1II11(), f4), I1llllIIIIllIl.FriendPreferences(l1I1IlllIlI3.IIIlIIIIIllI(), l1I1IlllIlI2.IIIlIIIIIllI(), f4), I1llllIIIIllIl.FriendPreferences(l1I1IlllIlI3.I1ll1Ill1l1I1(), l1I1IlllIlI2.I1ll1Ill1l1I1(), f4), I1llllIIIIllIl.FriendPreferences(l1I1IlllIlI3.ll1llII1IIII1I1lII11I(), l1I1IlllIlI2.ll1llII1IIII1I1lII11I(), f4), I1llllIIIIllIl.FriendPreferences(l1I1IlllIlI3.ll11lII1l1(), l1I1IlllIlI2.ll11lII1l1(), f4), I1llllIIIIllIl.II1Il11l111II11IIl(l1I1IlllIlI3.I1ll111l1lII1lIIl(), l1I1IlllIlI2.I1ll111l1lII1lIIl(), f4), I1llllIIIIllIl.FriendPreferences(l1I1IlllIlI3.llI1I11l1llII(), l1I1IlllIlI2.llI1I11l1llII(), f4), I1llllIIIIllIl.FriendPreferences(l1I1IlllIlI3.II1lllIllIllIl1ll111III(), l1I1IlllIlI2.II1lllIllIllIl1ll111III(), f4), I1llllIIIIllIl.FriendPreferences(l1I1IlllIlI3.lIl1II1Il1I1(), l1I1IlllIlI2.lIl1II1Il1I1(), f4), I1llllIIIIllIl.FriendPreferences(l1I1IlllIlI3.II1l1I11lIlII1IlII(), l1I1IlllIlI2.II1l1I11lIlII1IlII(), f4), I1llllIIIIllIl.FriendPreferences(l1I1IlllIlI3.I1ll1Il1llll11II1I1111IIl(), l1I1IlllIlI2.I1ll1Il1llll11II1I1111IIl(), f4), I1llllIIIIllIl.FriendPreferences(l1I1IlllIlI3.IIlIllIll1I1IIlIl(), l1I1IlllIlI2.IIlIllIll1I1IIlIl(), f4), I1llllIIIIllIl.FriendPreferences(l1I1IlllIlI3.l1l1l1111lll(), l1I1IlllIlI2.l1l1l1111lll(), f4), I1llllIIIIllIl.FriendPreferences(l1I1IlllIlI3.IlI1lIl1lll1IlI1l11I111I(), l1I1IlllIlI2.IlI1lIl1lll1IlI1l11I111I(), f4));
    }

    public static I1llllIIIIllIl l1I1IlllIlI(III1l1lIl1lI1Il11l1 iII1l1lIl1lI1Il11l1, l1111IIIII1l l1111IIIII1l2, float f, boolean bl, float f2, float f3) {
        III1l1lIl1lI1Il11l1 iII1l1lIl1lI1Il11l12;
        if (l1111IIIII1l2 == l1111IIIII1l.ajJ || l1111IIIII1l2 == l1111IIIII1l.ajK || l1111IIIII1l2 == l1111IIIII1l.ajN) {
            return null;
        }
        if (l1111IIIII1l2.ajm == 1) {
            return bl ? aem : aeq;
        }
        III1l1lIl1lI1Il11l1 iII1l1lIl1lI1Il11l13 = iII1l1lIl1lI1Il11l12 = iII1l1lIl1lI1Il11l1 != null ? iII1l1lIl1lI1Il11l1 : III1l1lIl1lI1Il11l1.aaf;
        if (l1111IIIII1l2.ajm == 2) {
            if (l1111IIIII1l2.ajn * f3 > 0.01f) {
                return aeq;
            }
            return f2 < 0.25f ? aes : aeu;
        }
        boolean bl2 = l1111IIIII1l2 == l1111IIIII1l.ajM;
        boolean bl3 = f >= 12.0f && f <= 18.0f;
        return switch (iII1l1lIl1lI1Il11l12) {
            default -> throw new MatchException(null, null);
            case III1l1lIl1lI1Il11l1.aad -> {
                if (bl2) {
                    yield aeq;
                }
                if (f2 < 0.2f) {
                    yield aes;
                }
                yield aeu;
            }
            case III1l1lIl1lI1Il11l1.aae -> {
                if (bl2) {
                    yield aeo;
                }
                if (f2 < 0.45f) {
                    yield aep;
                }
                yield ael;
            }
            case III1l1lIl1lI1Il11l1.aaf -> {
                if (bl2) {
                    yield aeo;
                }
                if (f2 < 0.35f) {
                    yield aeo;
                }
                if (f2 < 0.55f && bl3) {
                    yield aet;
                }
                if (f2 < 0.75f) {
                    yield aep;
                }
                yield ael;
            }
            case III1l1lIl1lI1Il11l1.aag -> bl2 ? aeq : (f2 < 0.35f ? aer : (f2 < 0.65f ? aep : ael));
        };
    }

    private static float[] II1Il11l111II11IIl(float[] fArray, float f, float f2, float f3) {
        if (__avt == 23070) {
            return new float[]{fArray[0] * f, fArray[1] * f2, fArray[2] * f3};
        }
        throw new IllegalStateException();
    }

    private static float[] II1Il11l111II11IIl(float[] fArray, float[] fArray2, float f) {
        return new float[]{I1llllIIIIllIl.FriendPreferences(fArray[0], fArray2[0], f), I1llllIIIIllIl.FriendPreferences(fArray[1], fArray2[1], f), I1llllIIIIllIl.FriendPreferences(fArray[2], fArray2[2], f)};
    }

    private static I1llllIIIIllIl II1Il11l111II11IIl(String string, I1llllIIIIllIl i1llllIIIIllIl, float f, Consumer<II1Il11l111II11IIl> consumer) {
        if (__avt == 23070) {
            l1I1IlllIlI[] l1I1IlllIlIArray = new l1I1IlllIlI[i1llllIIIIllIl.aej.length];
            for (int i = 0; i < l1I1IlllIlIArray.length; ++i) {
                II1Il11l111II11IIl iI1Il11l111II11IIl = new II1Il11l111II11IIl(i1llllIIIIllIl.aej[i]);
                consumer.accept(iI1Il11l111II11IIl);
                l1I1IlllIlIArray[i] = iI1Il11l111II11IIl.l1lI11l1l11lI1I1llllIlI();
            }
            return new I1llllIIIIllIl(string, l1I1IlllIlIArray, f);
        }
        throw new IllegalStateException();
    }

    public static final class l1I1IlllIlI
    {
        private final float aeN;
        private final float[] aeO;
        private final float[] aeP;
        private final float[] aeQ;
        private final float[] aeR;
        private final float[] aeS;
        private final float aeT;
        private final float aeU;
        private final float aeV;
        private final float aeW;
        private final float aeX;
        private final float[] aeY;
        private final float aeZ;
        private final float afa;
        private final float afb;
        private final float afc;
        private final float afd;
        private final float afe;
        private final float aff;
        private final float afg;
        private static final int __avt = 23070;

        public float[] llIII1l1l1I1lII11Il11l1IIIl() {
            return this.aeS;
        }

        public float[] lIIlllI1I1I11III() {
            return this.aeP;
        }

        public l1I1IlllIlI(float f, float[] fArray, float[] fArray2, float[] fArray3, float[] fArray4, float[] fArray5, float f2, float f3, float f4, float f5, float f6, float[] fArray6, float f7, float f8, float f9, float f10, float f11, float f12, float f13, float f14) {
            this.aeN = f;
            this.aeO = fArray;
            this.aeP = fArray2;
            this.aeQ = fArray3;
            this.aeR = fArray4;
            this.aeS = fArray5;
            this.aeT = f2;
            this.aeU = f3;
            this.aeV = f4;
            this.aeW = f5;
            this.aeX = f6;
            this.aeY = fArray6;
            this.aeZ = f7;
            this.afa = f8;
            this.afb = f9;
            this.afc = f10;
            this.afd = f11;
            this.afe = f12;
            this.aff = f13;
            this.afg = f14;
        }

        public float[] I1ll111l1lII1lIIl() {
            return this.aeY;
        }

        public float[] I1Il11I1I1II111lI1lI1l() {
            return this.aeQ;
        }

        public float I1ll1Ill1l1I1() {
            return this.aeV;
        }

        public float I1ll1Il1llll11II1I1111IIl() {
            return this.afd;
        }

        public float IIlIllIll1I1IIlIl() {
            return this.afe;
        }

        public float IIIlIIIIIllI() {
            return this.aeU;
        }

        public float llI1I11l1llII() {
            return this.aeZ;
        }

        public float lIl1II1Il1I1() {
            return this.afb;
        }

        public float IlI1lIl1lll1IlI1l11I111I() {
            return this.afg;
        }

        public float l1l1l1111lll() {
            return this.aff;
        }

        public float[] III1111II1ll() {
            return this.aeR;
        }

        public float II1lllIllIllIl1ll111III() {
            return this.afa;
        }

        private static int __aetherealVaultGate() {
            return 23070;
        }

        public float[] llI1Illll1lI1l11II11IlI11lI1() {
            return this.aeO;
        }

        public float ll11lII1l1() {
            return this.aeX;
        }

        public float IlII111I111111lIllI1l1II11() {
            return this.aeT;
        }

        public float I111I1I1II1I1lllll1I1IlI11() {
            return this.aeN;
        }

        public float ll1llII1IIII1I1lII11I() {
            return this.aeW;
        }

        public float II1l1I11lIlII1IlII() {
            return this.afc;
        }
    }

    public static final class II1Il11l111II11IIl {
        float hour;
        float[] aew;
        float[] aex;
        float[] aey;
        float[] aez;
        float[] aeA;
        float aeB;
        float aeC;
        float lI1ll1II1lIIl;
        float speed;
        float aeD;
        float[] aeE;
        float aeF;
        float aeG;
        float aeH;
        float aeI;
        float aeJ;
        float aeK;
        float aeL;
        float aeM;
        private static final int __avt = 23070;

        boolean lllllllIl11I1I11lI1111l111IIlI() {
            if (__avt == 23070) {
                return this.aeF > 0.25f;
            }
            throw new IllegalStateException();
        }

        l1I1IlllIlI l1lI11l1l11lI1I1llllIlI() {
            if (__avt == 23070) {
                return new l1I1IlllIlI(this.hour, this.aew, this.aex, this.aey, this.aez, this.aeA, this.aeB, this.aeC, this.lI1ll1II1lIIl, this.speed, this.aeD, this.aeE, this.aeF, this.aeG, this.aeH, this.aeI, this.aeJ, this.aeK, this.aeL, this.aeM);
            }
            throw new IllegalStateException();
        }

        II1Il11l111II11IIl(l1I1IlllIlI l1I1IlllIlI2) {
            this.hour = l1I1IlllIlI2.I111I1I1II1I1lllll1I1IlI11();
            this.aew = (float[])l1I1IlllIlI2.llI1Illll1lI1l11II11IlI11lI1().clone();
            this.aex = (float[])l1I1IlllIlI2.lIIlllI1I1I11III().clone();
            this.aey = (float[])l1I1IlllIlI2.I1Il11I1I1II111lI1lI1l().clone();
            this.aez = (float[])l1I1IlllIlI2.III1111II1ll().clone();
            this.aeA = (float[])l1I1IlllIlI2.llIII1l1l1I1lII11Il11l1IIIl().clone();
            this.aeB = l1I1IlllIlI2.IlII111I111111lIllI1l1II11();
            this.aeC = l1I1IlllIlI2.IIIlIIIIIllI();
            this.lI1ll1II1lIIl = l1I1IlllIlI2.I1ll1Ill1l1I1();
            this.speed = l1I1IlllIlI2.ll1llII1IIII1I1lII11I();
            this.aeD = l1I1IlllIlI2.ll11lII1l1();
            this.aeE = (float[])l1I1IlllIlI2.I1ll111l1lII1lIIl().clone();
            this.aeF = l1I1IlllIlI2.llI1I11l1llII();
            this.aeG = l1I1IlllIlI2.II1lllIllIllIl1ll111III();
            this.aeH = l1I1IlllIlI2.lIl1II1Il1I1();
            this.aeI = l1I1IlllIlI2.II1l1I11lIlII1IlII();
            this.aeJ = l1I1IlllIlI2.I1ll1Il1llll11II1I1111IIl();
            this.aeK = l1I1IlllIlI2.IIlIllIll1I1IIlIl();
            this.aeL = l1I1IlllIlI2.l1l1l1111lll();
            this.aeM = l1I1IlllIlI2.IlI1lIl1lll1IlI1l11I111I();
        }

        boolean Ill11I() {
            return false;
        }

        private static int __aetherealVaultGate() {
            return 23070;
        }
    }
}

