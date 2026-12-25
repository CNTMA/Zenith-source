/*
 * Decompiled with CFR 0.152.
 */
package org.zenith;

import io.github.jaredmdobson.concentus.OpusDecoder;
import io.github.jaredmdobson.concentus.OpusException;
import java.util.ArrayDeque;
import org.zenith.l111l1Illl1III111;

final class III1II11I111 {
    final long IllIlIIIIIII1IllllIl;
    final l111l1Illl1III111 IlIlII1ll1lII1I = new l111l1Illl1III111();
    volatile int IllIIllII1l1llI1l11;
    float II11l1ll1I1I11lI1Ill1ll11II1I;
    volatile int I1IIl11I11l = 48;
    volatile long lI1lll1IllI;
    volatile long I11l11IlIIl11lIIII;
    volatile float lll111Il1IIIl = -100.0f;
    private OpusDecoder II1l11l1I1Il11I;
    final short[] l11lI11Il = new short[960];
    int IIlIlI11llll1l1IlIl;
    final ArrayDeque<Integer> I1l111111llI1IlI111ll1l1Ill = new ArrayDeque();
    int[] l1l1lIIIIIIll1lllI11I1l1I = new int[0];
    boolean lIllIlIIlIlIl1I;
    private static final int __avt = 23070;

    void IIl1l11l1lI11l11IIl1l11II() {
        if (this.II1l11l1I1Il11I != null) {
            this.II1l11l1I1Il11I.resetState();
        }
    }

    void l1lll11l1l(int n, float f) {
        if (__avt == 23070) {
            if (f <= 0.01f) {
                if (n > 0) {
                    this.II11l1ll1I1I11lI1Ill1ll11II1I = this.l11lI11Il[n - 1];
                }
                return;
            }
            float f2 = 1.0f - f * 0.9f;
            float f3 = 1.0f - f * 0.35f;
            float f4 = this.II11l1ll1I1I11lI1Ill1ll11II1I;
            for (int i = 0; i < n; ++i) {
                f4 += f2 * ((float)this.l11lI11Il[i] - f4);
                this.l11lI11Il[i] = (short)Math.max(Short.MIN_VALUE, Math.min(Short.MAX_VALUE, Math.round(f4 * f3)));
            }
            this.II11l1ll1I1I11lI1Ill1ll11II1I = f4;
            return;
        }
        throw new IllegalStateException();
    }

    private OpusDecoder lII1lI1IIlIl1II1Il1() throws OpusException {
        if (this.II1l11l1I1Il11I == null) {
            this.II1l11l1I1Il11I = new OpusDecoder(48000, 1);
        }
        return this.II1l11l1I1Il11I;
    }

    boolean llI1l111111I1lll1IIl11lllIIl1(long tracers) {
        return tracers - this.I11l11IlIIl11lIIII < 250L;
    }

    private static int __aetherealVaultGate() {
        return 23070;
    }

    void lIl1ll(boolean bl) {
    }

    void II1Il11l111II11IIl(int n, byte[] byArray, boolean bl, int n2, int n3, long tracers) {
        if (__avt == 23070) {
            this.IllIIllII1l1llI1l11 = n2;
            this.I1IIl11I11l = n3;
            this.lI1lll1IllI = tracers;
            this.IlIlII1ll1lII1I.II1Il11l111II11IIl(n, byArray, bl, tracers);
            return;
        }
        throw new IllegalStateException();
    }

    int II1Il11l111II11IIl(l111l1Illl1III111.II1Il11l111II11IIl iI1Il11l111II11IIl) {
        try {
            OpusDecoder opusDecoder = this.lII1lI1IIlIl1II1Il1();
            return switch (iI1Il11l111II11IIl.IlI1ll111l()) {
                case l111l1Illl1III111.l1I1IlllIlI.IllIIIIlII1lII1 -> opusDecoder.decode(iI1Il11l111II11IIl.ModuleInfo(), 0, iI1Il11l111II11IIl.ModuleInfo().length, this.l11lI11Il, 0, 960, false);
                case l111l1Illl1III111.l1I1IlllIlI.ll1Ill1I1IIIIll1111l1ll -> opusDecoder.decode(iI1Il11l111II11IIl.ModuleInfo(), 0, iI1Il11l111II11IIl.ModuleInfo().length, this.l11lI11Il, 0, 960, true);
                case l111l1Illl1III111.l1I1IlllIlI.I1IlIl1ll -> opusDecoder.decode(null, 0, 0, this.l11lI11Il, 0, 960, false);
                default -> 0;
            };
        }
        catch (OpusException | RuntimeException exception) {
            this.IIl1l11l1lI11l11IIl1l11II();
            return 0;
        }
    }

    III1II11I111(long tracers) {
        this.IllIlIIIIIII1IllllIl = tracers;
    }
}

