/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.joml.Matrix4f
 *  org.joml.Matrix4fc
 */
package org.zenith;

import com.mojang.blaze3d.platform.DestFactor;
import com.mojang.blaze3d.platform.SourceFactor;
import com.mojang.blaze3d.vertex.VertexFormat;
import java.lang.invoke.MethodHandle;
import java.lang.runtime.ObjectMethods;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;
import java.util.function.Consumer;
import java.util.function.Supplier;
import net.minecraft.client.render.BufferBuilder;
import net.minecraft.client.render.Tessellator;
import net.minecraft.util.Identifier;
import org.joml.Matrix4f;
import org.joml.Matrix4fc;
import org.zenith.Color;
import org.zenith.I1Il1lIIlIll1I111IlII;
import org.zenith.I1Ill1ll1IIlIIIllIIlI;
import org.zenith.RenderState;
import org.zenith.Il111IllIIlIIIIIlIIl1Il;
import org.zenith.Il1III11llIlIlIl1l1IlI1IIlI;
import org.zenith.IlI111l1l1IlllIIl111I1Il1IIl;
import org.zenith.IllIl1l1llll1lll1I1;
import org.zenith.base.font.Font;
import org.zenith.base.font.MsdfRenderer;
import org.zenith.client.modules.impl.render.Interface;
import org.zenith.l1I1IlIlI11III1l111IllI11llIll;
import org.zenith.lI11l1I1l11;
import org.zenith.lI1IlI1I1I11I11ll1II1;
import org.zenith.lII11I1III1lll1I11I;
import org.zenith.ll1Ill11IIlIIl1Il111I1II;
import org.zenith.utility.render.display.base.HudQueuedContext;

public final class IIll1ll1I111lI {
    public static boolean UE;
    private static final Comparator<lIIl11l111lIIl1ll> UF;
    private static IIll1ll1I111lI UG;
    private static final Color UH;
    private static final Identifier UI;
    private static final float UJ = 1024.0f;
    private final List<l1I1IlllIlI> UK = new ArrayList<l1I1IlllIlI>(64);
    private final List<II1Il11l111II11IIl> UL = new ArrayList<II1Il11l111II11IIl>(192);
    private final List<lIIl11l111lIIl1ll> UM = new ArrayList<lIIl11l111lIIl1ll>(256);
    private final List<lIIl11l111lIIl1ll> UN = new ArrayList<lIIl11l111lIIl1ll>(128);
    private final List<lIIl11l111lIIl1ll> UO = new ArrayList<lIIl11l111lIIl1ll>(128);
    private final List<lIIl11l111lIIl1ll> UQ = new ArrayList<lIIl11l111lIIl1ll>(64);
    private final List<lI1IlI1I1I11I11ll1II1.II1Il11l111II11IIl> UR = new ArrayList<lI1IlI1I1I11I11ll1II1.II1Il11l111II11IIl>(64);
    private final List<lI1IlI1I1I11I11ll1II1.l1I1IlllIlI> US = new ArrayList<lI1IlI1I1I11I11ll1II1.l1I1IlllIlI>(64);
    private static final float UT = 10.0f;
    private static final float UU = 0.08f;
    private final ll1Ill11IIlIIl1Il111I1II UV = new ll1Ill11IIlIIl1Il111I1II();
    private final IllIl1l1llll1lll1I1 UW = new IllIl1l1llll1lll1I1();
    private final lII11I1III1lll1I11I UX = new lII11I1III1lll1I11I();
    private final Matrix4f UY = new Matrix4f();
    private boolean I1l1IllIIl11l1II1l11II;
    private final IllI1l1l1<I1Il1lIIlIll1I111IlII> UZ = new IllI1l1l1<I1Il1lIIlIll1I111IlII>(I1Il1lIIlIll1I111IlII::new, I1Il1lIIlIll1I111IlII::III11lI1ll1llII1II1);
    private final IllI1l1l1<l1IIl11lI> Va = new IllI1l1l1<l1IIl11lI>(l1IIl11lI::new, l1IIl11lI::III11lI1ll1llII1II1);
    private final IllI1l1l1<l1lll11l1l> Vb = new IllI1l1l1<l1lll11l1l>(l1lll11l1l::new, l1lll11l1l::III11lI1ll1llII1II1);
    private final IllI1l1l1<l1I1IlllIlI> Vc = new IllI1l1l1<l1I1IlllIlI>(l1I1IlllIlI::new, l1I1IlllIlI::III11lI1ll1llII1II1);
    private final IllI1l1l1<MojangApi> Vd = new IllI1l1l1<MojangApi>(MojangApi::new, MojangApi::III11lI1ll1llII1II1);
    private final List<MojangApi> Ve = new ArrayList<MojangApi>(8);
    private final List<MojangApi> Vf = new ArrayList<MojangApi>(8);
    private final List<MojangApi> Vg = new ArrayList<MojangApi>(8);
    private final List<MojangApi> Vh = new ArrayList<MojangApi>(8);
    private final List<MojangApi> Vi = new ArrayList<MojangApi>(8);
    private float Vj = Float.NaN;
    private org.zenith.utility.render.display.base.II1Il11l111II11IIl Vk = org.zenith.utility.render.display.base.II1Il11l111II11IIl.RO;
    private static final int __avt = 23070;

    private void Il1IllII1IlI11I1I1l11Il11l1l() {
        this.UR.clear();
        this.US.clear();
        for (int i = 0; i < this.UK.size(); ++i) {
            l1I1IlllIlI l1I1IlllIlI2 = this.UK.get(i);
            if (!l1I1IlllIlI2.llIIlI1lIII111lllI1lIlIllll) continue;
            if (l1I1IlllIlI2.Vo) {
                this.US.add(new lI1IlI1I1I11I11ll1II1.l1I1IlllIlI(l1I1IlllIlI2.Vm, l1I1IlllIlI2.x, l1I1IlllIlI2.y, l1I1IlllIlI2.width, l1I1IlllIlI2.height, l1I1IlllIlI2.NG, l1I1IlllIlI2.IIIl1llll1l11I11lI1lII1IIIII, 10.0f, 0.08f, l1I1IlllIlI2.NT));
                continue;
            }
            if (l1I1IlllIlI2.NT != null) {
                float[] fArray = l1I1IlllIlI2.NT;
                this.UR.add(new lI1IlI1I1I11I11ll1II1.II1Il11l111II11IIl(l1I1IlllIlI2.Vm, l1I1IlllIlI2.x, l1I1IlllIlI2.y, l1I1IlllIlI2.width, fArray[5] - l1I1IlllIlI2.y, l1I1IlllIlI2.NG, l1I1IlllIlI2.IIIl1llll1l11I11lI1lII1IIIII));
                this.UR.add(new lI1IlI1I1I11I11ll1II1.II1Il11l111II11IIl(l1I1IlllIlI2.Vm, fArray[0], fArray[1], fArray[2], fArray[3], org.zenith.utility.render.display.base.II1Il11l111II11IIl.RenderScreenEvent(fArray[4]), l1I1IlllIlI2.IIIl1llll1l11I11lI1lII1IIIII));
                continue;
            }
            this.UR.add(new lI1IlI1I1I11I11ll1II1.II1Il11l111II11IIl(l1I1IlllIlI2.Vm, l1I1IlllIlI2.x, l1I1IlllIlI2.y, l1I1IlllIlI2.width, l1I1IlllIlI2.height, l1I1IlllIlI2.NG, l1I1IlllIlI2.IIIl1llll1l11I11lI1lII1IIIII));
        }
        if (!this.UR.isEmpty()) {
            org.zenith.II1Il11l111II11IIl.l1I1IlllIlI().l1l1I1I1II1Il1l1lI().ll1lII1l1I1IlIl1II1(this.UR);
        }
        if (!this.US.isEmpty()) {
            org.zenith.II1Il11l111II11IIl.l1I1IlllIlI().l1l1I1I1II1Il1l1lI().llI1lIII(this.US);
        }
    }

    public static void II1Il11l111II11IIl(I1Il1lIIlIll1I111IlII i1Il1lIIlIll1I111IlII) {
        IIll1ll1I111lI iIll1ll1I111lI = IIll1ll1I111lI.ll1lIl1l1Il11l();
        iIll1ll1I111lI.IllI1l1l1(iIll1ll1I111lI.UL, iIll1ll1I111lI.Vf);
        iIll1ll1I111lI.UL.add(i1Il1lIIlIll1I111IlII);
    }

    public static boolean IIllll1Il1l1l111ll() {
        return UG != null && !IIll1ll1I111lI.UG.I1l1IllIIl11l1II1l11II;
    }

    public static I1Il1lIIlIll1I111IlII II1Il11l111II11IIl(HudQueuedContext hudQueuedContext) {
        I1Il1lIIlIll1I111IlII i1Il1lIIlIll1I111IlII = IIll1ll1I111lI.ll1lIl1l1Il11l().UZ.l111l111l1lIl();
        i1Il1lIIlIll1I111IlII.Tj = hudQueuedContext;
        return i1Il1lIIlIll1I111IlII;
    }

    private static int __aetherealVaultGate() {
        return 23070;
    }

    private static IIll1ll1I111lI ll1lIl1l1Il11l() {
        if (!IIll1ll1I111lI.IIllll1Il1l1l111ll()) {
            throw new IllegalStateException("HudRenderQueue is not recording");
        }
        return UG;
    }

    private void II1Ill1llIl1Il1lIlIlI() {
        this.lllllll1II111IlII1(this.UM);
    }

    private void I11I1IIIl111Il1I1llIII1Il1II() {
        boolean bl = false;
        BufferBuilder bufferBuilder = null;
        for (int i = 0; i < this.UK.size(); ++i) {
            l1I1IlllIlI l1I1IlllIlI2 = this.UK.get(i);
            if (!l1I1IlllIlI2.Vn) continue;
            if (!bl) {
                MsdfRenderer.flushBatch();
                I1Ill1ll1IIlIIIllIIlI i1Ill1ll1IIlIIIllIIlI = IlI111l1l1IlllIIl111I1Il1IIl.Wa;
                i1Ill1ll1IIlIIIllIIlI.IIIIIlIl111I1lIl();
                i1Ill1ll1IIlIIIllIIlI.lI11llll1I11II1("Smoothness").l1I1IlllIlI(0.8f, 1.0f);
                i1Ill1ll1IIlIIIllIIlI.lI11llll1I11II1("TextureSize").Illll1l1l1Il(1024.0f);
                RenderState.II1Il11l111II11IIl(0, UI);
                RenderState.lllllll1ll11I();
                RenderState.II1Il11l111II11IIl(SourceFactor.SRC_ALPHA, DestFactor.ONE, SourceFactor.ZERO, DestFactor.ONE);
                bufferBuilder = Tessellator.getInstance().begin(VertexFormat.DrawMode.QUADS, Il111IllIIlIIIIIlIIl1Il.VP);
                bl = true;
            }
            ll1Ill11IIlIIl1Il111I1II.II1Il11l111II11IIl(bufferBuilder, l1I1IlllIlI2.Vm, l1I1IlllIlI2.x, l1I1IlllIlI2.y, l1I1IlllIlI2.width, l1I1IlllIlI2.height, l1I1IlllIlI2.NG, UH, 0.0f, 0.0f);
        }
        if (bl) {
            l1I1IlIlI11III1l111IllI11llIll.II1Il11l111II11IIl(bufferBuilder.end());
            RenderState.Il1IIlI1II1lIl11();
            RenderState.III11lIlI();
            RenderState.ll1lII1l1I1IlIl1II1(0, 0);
        }
    }

    private I1Il1lIIlIll1I111IlII II1Il11l111II11IIl(MojangApi l11lIlIIll1III12) {
        I1Il1lIIlIll1I111IlII i1Il1lIIlIll1I111IlII = this.UZ.l111l111l1lIl();
        i1Il1lIIlIll1I111IlII.Tj = l11lIlIIll1III12.Tj;
        i1Il1lIIlIll1I111IlII.Tk = I1Il1lIIlIll1I111IlII.II1Il11l111II11IIl.UB;
        i1Il1lIIlIll1I111IlII.Tl.set((Matrix4fc)l11lIlIIll1III12.Vy);
        i1Il1lIIlIll1I111IlII.Tt = l11lIlIIll1III12.Vz;
        i1Il1lIIlIll1I111IlII.Tu = l11lIlIIll1III12.VA;
        i1Il1lIIlIll1I111IlII.Tv = l11lIlIIll1III12.VB;
        i1Il1lIIlIll1I111IlII.Tw = l11lIlIIll1III12.VC;
        return i1Il1lIIlIll1I111IlII;
    }

    public static void II1Il11l111II11IIl(Matrix4f matrix4f, Consumer<Matrix4f> consumer) {
        Matrix4f matrix4f2 = new Matrix4f((Matrix4fc)matrix4f);
        IIll1ll1I111lI iIll1ll1I111lI = IIll1ll1I111lI.ll1lIl1l1Il11l();
        iIll1ll1I111lI.IllI1l1l1(iIll1ll1I111lI.UM, iIll1ll1I111lI.Vg);
        iIll1ll1I111lI.UM.add(() -> consumer.accept(new Matrix4f((Matrix4fc)matrix4f2)));
    }

    public void l1I1IlllIlI(Runnable runnable) {
    }

    public static void l1I1IlllIlI(I1Il1lIIlIll1I111IlII i1Il1lIIlIll1I111IlII) {
        IIll1ll1I111lI iIll1ll1I111lI = IIll1ll1I111lI.ll1lIl1l1Il11l();
        iIll1ll1I111lI.IllI1l1l1(iIll1ll1I111lI.UM, iIll1ll1I111lI.Vg);
        iIll1ll1I111lI.UM.add(i1Il1lIIlIll1I111IlII);
    }

    /*
     * Enabled force condition propagation
     * Lifted jumps to return sites
     */
    private static boolean II1Il11l111II11IIl(lIIl11l111lIIl1ll lIIl11l111lIIl1ll2) {
        if (!(lIIl11l111lIIl1ll2 instanceof I1Il1lIIlIll1I111IlII)) return false;
        I1Il1lIIlIll1I111IlII i1Il1lIIlIll1I111IlII = (I1Il1lIIlIll1I111IlII)lIIl11l111lIIl1ll2;
        if (i1Il1lIIlIll1I111IlII.SW < 0) return false;
        return true;
    }

    public static void l1IIIIl1lII1IlIIIll1(Runnable runnable) {
        IIll1ll1I111lI iIll1ll1I111lI = IIll1ll1I111lI.ll1lIl1l1Il11l();
        iIll1ll1I111lI.IllI1l1l1(iIll1ll1I111lI.UO, iIll1ll1I111lI.Vi);
        iIll1ll1I111lI.UO.add(new I1lIIII1III1lIlIl1l(runnable));
    }

    private void lllllll1II111IlII1(List<lIIl11l111lIIl1ll> list) {
        for (int i = 0; i < list.size(); ++i) {
            I1Il1lIIlIll1I111IlII i1Il1lIIlIll1I111IlII;
            lIIl11l111lIIl1ll lIIl11l111lIIl1ll2 = list.get(i);
            if (lIIl11l111lIIl1ll2 instanceof I1Il1lIIlIll1I111IlII && this.l1IIl11lI(i1Il1lIIlIll1I111IlII = (I1Il1lIIlIll1I111IlII)lIIl11l111lIIl1ll2)) continue;
            this.UV.flush();
            lIIl11l111lIIl1ll2.render();
        }
        this.UV.flush();
    }

    public static void II1Il11l111II11IIl(HudQueuedContext hudQueuedContext, Matrix4f matrix4f, int n, int n2, int n3, int n4) {
        IIll1ll1I111lI iIll1ll1I111lI = IIll1ll1I111lI.ll1lIl1l1Il11l();
        MojangApi l11lIlIIll1III12 = iIll1ll1I111lI.Vd.l111l111l1lIl();
        l11lIlIIll1III12.Tj = hudQueuedContext;
        l11lIlIIll1III12.Vy.set((Matrix4fc)matrix4f);
        l11lIlIIll1III12.Vz = n;
        l11lIlIIll1III12.VA = n2;
        l11lIlIIll1III12.VB = n3;
        l11lIlIIll1III12.VC = n4;
        iIll1ll1I111lI.Ve.add(l11lIlIIll1III12);
    }

    private void IllI1l1l1(List<? super I1Il1lIIlIll1I111IlII> list, List<MojangApi> list2) {
        int n;
        int n2;
        int n3 = list2.size();
        int n4 = this.Ve.size();
        if (n3 == 0 && n4 == 0) {
            return;
        }
        for (n2 = 0; n2 < n3 && n2 < n4 && list2.get(n2) == this.Ve.get(n2); ++n2) {
        }
        for (n = n3 - 1; n >= n2; --n) {
            list.add(this.l1I1IlllIlI(list2.get((int)n).Tj));
            list2.remove(n);
        }
        for (n = n2; n < n4; ++n) {
            MojangApi l11lIlIIll1III12 = this.Ve.get(n);
            list.add(this.II1Il11l111II11IIl(l11lIlIIll1III12));
            list2.add(l11lIlIIll1III12);
        }
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    private void IIIIlllI111l1I11Ill() {
        for (int i = 0; i < this.UL.size(); ++i) {
            II1Il11l111II11IIl iI1Il11l111II11IIl;
            II1Il11l111II11IIl iI1Il11l111II11IIl2 = this.UL.get(i);
            if (iI1Il11l111II11IIl2 instanceof l1IIl11lI) {
                iI1Il11l111II11IIl = (l1IIl11lI)iI1Il11l111II11IIl2;
                if (((l1IIl11lI)iI1Il11l111II11IIl).NT != null) {
                    this.UV.flush();
                    IlI111l1l1IlllIIl111I1Il1IIl.Wp = ((l1IIl11lI)iI1Il11l111II11IIl).NT;
                    try {
                        IlI111l1l1IlllIIl111I1Il1IIl.I1lIIII1III1lIlIl1l(new Matrix4f((Matrix4fc)((l1IIl11lI)iI1Il11l111II11IIl).Vw), ((l1IIl11lI)iI1Il11l111II11IIl).x, ((l1IIl11lI)iI1Il11l111II11IIl).y, ((l1IIl11lI)iI1Il11l111II11IIl).width, ((l1IIl11lI)iI1Il11l111II11IIl).height, ((l1IIl11lI)iI1Il11l111II11IIl).NG, ((l1IIl11lI)iI1Il11l111II11IIl).IIIl1llll1l11I11lI1lII1IIIII);
                        continue;
                    }
                    finally {
                        IlI111l1l1IlllIIl111I1Il1IIl.Wp = null;
                    }
                }
            }
            if (iI1Il11l111II11IIl2 instanceof l1IIl11lI) {
                iI1Il11l111II11IIl = (l1IIl11lI)iI1Il11l111II11IIl2;
                this.UV.begin();
                this.UV.l1IIl11lI(((l1IIl11lI)iI1Il11l111II11IIl).Vw, ((l1IIl11lI)iI1Il11l111II11IIl).x, ((l1IIl11lI)iI1Il11l111II11IIl).y, ((l1IIl11lI)iI1Il11l111II11IIl).width, ((l1IIl11lI)iI1Il11l111II11IIl).height, ((l1IIl11lI)iI1Il11l111II11IIl).NG, ((l1IIl11lI)iI1Il11l111II11IIl).IIIl1llll1l11I11lI1lII1IIIII);
                continue;
            }
            if (iI1Il11l111II11IIl2 instanceof l1lll11l1l) {
                iI1Il11l111II11IIl = (l1lll11l1l)iI1Il11l111II11IIl2;
                this.UV.begin();
                this.UV.l1lll11l1l(((l1lll11l1l)iI1Il11l111II11IIl).Vv, ((l1lll11l1l)iI1Il11l111II11IIl).x, ((l1lll11l1l)iI1Il11l111II11IIl).y, ((l1lll11l1l)iI1Il11l111II11IIl).width, ((l1lll11l1l)iI1Il11l111II11IIl).height, ((l1lll11l1l)iI1Il11l111II11IIl).IIIl1llll1l11I11lI1lII1IIIII);
                continue;
            }
            this.UV.flush();
            if (!(iI1Il11l111II11IIl2 instanceof lIIl11l111lIIl1ll)) continue;
            iI1Il11l111II11IIl = (lIIl11l111lIIl1ll)iI1Il11l111II11IIl2;
            iI1Il11l111II11IIl.render();
        }
        this.UV.flush();
    }

    public static void IllI1l1l1(I1Il1lIIlIll1I111IlII i1Il1lIIlIll1I111IlII) {
        IIll1ll1I111lI iIll1ll1I111lI = IIll1ll1I111lI.ll1lIl1l1Il11l();
        iIll1ll1I111lI.IllI1l1l1(iIll1ll1I111lI.UN, iIll1ll1I111lI.Vh);
        iIll1ll1I111lI.UN.add(i1Il1lIIlIll1I111IlII);
    }

    private void I111111IIII() {
        for (int i = 0; i < this.UO.size(); ++i) {
            lIIl11l111lIIl1ll lIIl11l111lIIl1ll2 = this.UO.get(i);
            if (UE && IIll1ll1I111lI.II1Il11l111II11IIl(lIIl11l111lIIl1ll2)) {
                this.UQ.add(lIIl11l111lIIl1ll2);
                continue;
            }
            this.Ill1llIIIlI11I();
            lIIl11l111lIIl1ll2.render();
        }
        this.Ill1llIIIlI11I();
    }

    private void Ill1llIIIlI11I() {
        int n = this.UQ.size();
        if (n == 0) {
            return;
        }
        if (n > 1) {
            this.UQ.sort(UF);
        }
        for (int i = 0; i < n; ++i) {
            this.UQ.get(i).render();
        }
        this.UQ.clear();
    }

    public static void lI1IlIl1I11II111l11l(Runnable runnable) {
        IIll1ll1I111lI iIll1ll1I111lI = IIll1ll1I111lI.ll1lIl1l1Il11l();
        iIll1ll1I111lI.IllI1l1l1(iIll1ll1I111lI.UN, iIll1ll1I111lI.Vh);
        iIll1ll1I111lI.UN.add(new I1lIIII1III1lIlIl1l(runnable));
    }

    static {
        __avt = IIll1ll1I111lI.__aetherealVaultGate();
        UE = true;
        UF = Comparator.comparingInt(IIll1ll1I111lI::l1I1IlllIlI);
        UH = new Color(255, 255, 255, 18);
        UI = org.zenith.II1Il11l111II11IIl.II1Il11l111II11IIl("menu/jebriksheet.png");
    }

    private static int lIIl11l111lIIl1ll(I1Il1lIIlIll1I111IlII i1Il1lIIlIll1I111IlII) {
        Object object = i1Il1lIIlIll1I111IlII.TD;
        if (!(object instanceof Font)) {
            return -1;
        }
        Font font = (Font)object;
        return switch (i1Il1lIIlIll1I111IlII.Tk) {
            case I1Il1lIIlIll1I111IlII.II1Il11l111II11IIl.TG, I1Il1lIIlIll1I111IlII.II1Il11l111II11IIl.TH, I1Il1lIIlIll1I111IlII.II1Il11l111II11IIl.TI, I1Il1lIIlIll1I111IlII.II1Il11l111II11IIl.TJ, I1Il1lIIlIll1I111IlII.II1Il11l111II11IIl.TK, I1Il1lIIlIll1I111IlII.II1Il11l111II11IIl.TL -> font.getFont().getTextureId();
            default -> -1;
        };
    }

    public void flush() {
        if (this.I1l1IllIIl11l1II1l11II) {
            return;
        }
        this.IlIl11I111lIllIIlIllI1l1();
        this.I1l1IllIIl11l1II1l11II = true;
        lI11l1I1l11.begin();
        try {
            this.l1lll1lllI1I11(true);
            this.Il1IllII1IlI11I1I1l11Il11l1l();
            this.l1lll1lllI1I11(false);
            this.IIIIlllI111l1I11Ill();
            this.I11I1IIIl111Il1I1llIII1Il1II();
            this.II1Ill1llIl1Il1lIlIlI();
            this.ll11IlIlll1I1lllI11l();
            Il1III11llIlIlIl1l1IlI1IIlI.flush();
            this.I111111IIII();
        }
        finally {
            lI11l1I1l11.end();
            this.I1l1IllIIl11l1II1l11II = false;
            this.clear();
        }
    }

    private void IlIl11I111lIllIIlIllI1l1() {
        this.l1lll11l1l(this.UL, this.Vf);
        this.l1lll11l1l(this.UM, this.Vg);
        this.l1lll11l1l(this.UN, this.Vh);
        this.l1lll11l1l(this.UO, this.Vi);
    }

    private void l1lll11l1l(List<? super I1Il1lIIlIll1I111IlII> list, List<MojangApi> list2) {
        for (int i = list2.size() - 1; i >= 0; --i) {
            list.add(this.l1I1IlllIlI(list2.get((int)i).Tj));
        }
        list2.clear();
    }

    private void clear() {
        this.UK.clear();
        this.UL.clear();
        this.UM.clear();
        this.UN.clear();
        this.UO.clear();
        this.UQ.clear();
        this.UR.clear();
        this.Ve.clear();
        this.Vf.clear();
        this.Vg.clear();
        this.Vh.clear();
        this.Vi.clear();
        this.UZ.reset();
        this.Va.reset();
        this.Vb.reset();
        this.Vc.reset();
        this.Vd.reset();
    }

    public static void l1I1IlllIlI(Matrix4f matrix4f, float f, float f2, float f3, float f4, Color i1111IIl1ll1l111lIIl111lIl) {
        IIll1ll1I111lI iIll1ll1I111lI = IIll1ll1I111lI.ll1lIl1l1Il11l();
        iIll1ll1I111lI.IllI1l1l1(iIll1ll1I111lI.UL, iIll1ll1I111lI.Vf);
        l1lll11l1l l1lll11l1l2 = iIll1ll1I111lI.Vb.l111l111l1lIl();
        l1lll11l1l2.Vv.set((Matrix4fc)matrix4f);
        l1lll11l1l2.x = f;
        l1lll11l1l2.y = f2;
        l1lll11l1l2.width = f3;
        l1lll11l1l2.height = f4;
        l1lll11l1l2.IIIl1llll1l11I11lI1lII1IIIII = i1111IIl1ll1l111lIIl111lIl;
        iIll1ll1I111lI.UL.add(l1lll11l1l2);
    }

    public static void llI1IIlll1llI1l() {
        IIll1ll1I111lI iIll1ll1I111lI = IIll1ll1I111lI.ll1lIl1l1Il11l();
        if (!iIll1ll1I111lI.Ve.isEmpty()) {
            iIll1ll1I111lI.Ve.removeLast();
        }
    }

    public static void II1Il11l111II11IIl(IIll1ll1I111lI iIll1ll1I111lI) {
        if (__avt == 23070) {
            iIll1ll1I111lI.clear();
            UG = iIll1ll1I111lI;
            return;
        }
        throw new IllegalStateException();
    }

    private I1Il1lIIlIll1I111IlII l1I1IlllIlI(HudQueuedContext hudQueuedContext) {
        I1Il1lIIlIll1I111IlII i1Il1lIIlIll1I111IlII = this.UZ.l111l111l1lIl();
        i1Il1lIIlIll1I111IlII.Tj = hudQueuedContext;
        i1Il1lIIlIll1I111IlII.Tk = I1Il1lIIlIll1I111IlII.II1Il11l111II11IIl.UC;
        i1Il1lIIlIll1I111IlII.Tl.identity();
        return i1Il1lIIlIll1I111IlII;
    }

    public static void IIIlll111l111(Runnable runnable) {
        IIll1ll1I111lI iIll1ll1I111lI = IIll1ll1I111lI.ll1lIl1l1Il11l();
        iIll1ll1I111lI.IllI1l1l1(iIll1ll1I111lI.UM, iIll1ll1I111lI.Vg);
        iIll1ll1I111lI.UM.add(new I1lIIII1III1lIlIl1l(runnable));
    }

    public static void lIIl11l111lIIl1ll(Matrix4f matrix4f, float f, float f2, float f3, float f4, org.zenith.utility.render.display.base.II1Il11l111II11IIl iI1Il11l111II11IIl, Color i1111IIl1ll1l111lIIl111lIl) {
        IIll1ll1I111lI iIll1ll1I111lI = IIll1ll1I111lI.ll1lIl1l1Il11l();
        iIll1ll1I111lI.IllI1l1l1(iIll1ll1I111lI.UL, iIll1ll1I111lI.Vf);
        l1IIl11lI l1IIl11lI2 = iIll1ll1I111lI.Va.l111l111l1lIl();
        l1IIl11lI2.Vw.set((Matrix4fc)matrix4f);
        l1IIl11lI2.x = f;
        l1IIl11lI2.y = f2;
        l1IIl11lI2.width = f3;
        l1IIl11lI2.height = f4;
        l1IIl11lI2.NG = iI1Il11l111II11IIl;
        l1IIl11lI2.IIIl1llll1l11I11lI1lII1IIIII = i1111IIl1ll1l111lIIl111lIl;
        l1IIl11lI2.NT = IlI111l1l1IlllIIl111I1Il1IIl.Wp;
        iIll1ll1I111lI.UL.add(l1IIl11lI2);
    }

    public static void l1I1IlllIlI(Matrix4f matrix4f, Consumer<Matrix4f> consumer) {
        Matrix4f matrix4f2 = new Matrix4f((Matrix4fc)matrix4f);
        IIll1ll1I111lI iIll1ll1I111lI = IIll1ll1I111lI.ll1lIl1l1Il11l();
        iIll1ll1I111lI.IllI1l1l1(iIll1ll1I111lI.UL, iIll1ll1I111lI.Vf);
        iIll1ll1I111lI.UL.add(new I1lIIII1III1lIlIl1l(() -> consumer.accept(new Matrix4f((Matrix4fc)matrix4f2))));
    }

    private void l1lll1lllI1I11(boolean bl) {
        for (int i = 0; i < this.UK.size(); ++i) {
            l1I1IlllIlI l1I1IlllIlI2 = this.UK.get(i);
            if (!l1I1IlllIlI2.I1l11lIlI1lll1lI1l11 || l1I1IlllIlI2.Vp != bl) continue;
            IlI111l1l1IlllIIl111I1Il1IIl.II1Il11l111II11IIl(l1I1IlllIlI2.Vm, l1I1IlllIlI2.x, l1I1IlllIlI2.y, l1I1IlllIlI2.width, l1I1IlllIlI2.height, l1I1IlllIlI2.Vq, l1I1IlllIlI2.Vr);
        }
    }

    private org.zenith.utility.render.display.base.II1Il11l111II11IIl l1I11lIl1llI1llIIlI() {
        float f = Interface.IlIll1l111II1I();
        if (f != this.Vj) {
            this.Vj = f;
            this.Vk = org.zenith.utility.render.display.base.II1Il11l111II11IIl.RenderScreenEvent(f);
        }
        return this.Vk;
    }

    public static void l1lll11l1l(I1Il1lIIlIll1I111IlII i1Il1lIIlIll1I111IlII) {
        IIll1ll1I111lI iIll1ll1I111lI = IIll1ll1I111lI.ll1lIl1l1Il11l();
        iIll1ll1I111lI.IllI1l1l1(iIll1ll1I111lI.UO, iIll1ll1I111lI.Vi);
        i1Il1lIIlIll1I111IlII.SW = IIll1ll1I111lI.lIIl11l111lIIl1ll(i1Il1lIIlIll1I111IlII);
        iIll1ll1I111lI.UO.add(i1Il1lIIlIll1I111IlII);
    }

    public static void II1Il11l111II11IIl(Matrix4f matrix4f, float f, float f2, float f3, float f4, float f5, org.zenith.utility.render.display.base.II1Il11l111II11IIl iI1Il11l111II11IIl, Color i1111IIl1ll1l111lIIl111lIl, boolean bl, boolean bl2) {
        IIll1ll1I111lI iIll1ll1I111lI = IIll1ll1I111lI.ll1lIl1l1Il11l();
        l1I1IlllIlI l1I1IlllIlI2 = iIll1ll1I111lI.Vc.l111l111l1lIl();
        l1I1IlllIlI2.Vm.set((Matrix4fc)matrix4f);
        l1I1IlllIlI2.x = f;
        l1I1IlllIlI2.y = f2;
        l1I1IlllIlI2.width = f3;
        l1I1IlllIlI2.height = f4;
        l1I1IlllIlI2.blurRadius = f5;
        l1I1IlllIlI2.NG = iI1Il11l111II11IIl;
        l1I1IlllIlI2.IIIl1llll1l11I11lI1lII1IIIII = i1111IIl1ll1l111lIIl111lIl;
        l1I1IlllIlI2.llIIlI1lIII111lllI1lIlIllll = bl;
        l1I1IlllIlI2.I1l11lIlI1lll1lI1l11 = bl2;
        l1I1IlllIlI2.Vn = Interface.hr.IlIl11lll1l1Il();
        l1I1IlllIlI2.Vo = Interface.hr.ll1lII11Il111I1IIll1I();
        l1I1IlllIlI2.Vp = Interface.hr.II11IIIlIIIlI();
        l1I1IlllIlI2.Vq = Interface.hr.III1lllIll();
        l1I1IlllIlI2.Vr = iIll1ll1I111lI.l1I11lIl1llI1llIIlI();
        l1I1IlllIlI2.NT = IlI111l1l1IlllIIl111I1Il1IIl.Wp;
        iIll1ll1I111lI.UK.add(l1I1IlllIlI2);
    }

    private static int l1I1IlllIlI(lIIl11l111lIIl1ll lIIl11l111lIIl1ll2) {
        return ((I1Il1lIIlIll1I111IlII)lIIl11l111lIIl1ll2).SW;
    }

    public static void l11IllI1I11(Runnable runnable) {
        IIll1ll1I111lI iIll1ll1I111lI = IIll1ll1I111lI.ll1lIl1l1Il11l();
        iIll1ll1I111lI.IllI1l1l1(iIll1ll1I111lI.UL, iIll1ll1I111lI.Vf);
        iIll1ll1I111lI.UL.add(new I1lIIII1III1lIlIl1l(runnable));
    }

    private boolean l1IIl11lI(I1Il1lIIlIll1I111IlII i1Il1lIIlIll1I111IlII) {
        if (i1Il1lIIlIll1I111IlII.Tk != I1Il1lIIlIll1I111IlII.II1Il11l111II11IIl.TZ && i1Il1lIIlIll1I111IlII.Tk != I1Il1lIIlIll1I111IlII.II1Il11l111II11IIl.Ua && i1Il1lIIlIll1I111IlII.Tk != I1Il1lIIlIll1I111IlII.II1Il11l111II11IIl.Uc) {
            return false;
        }
        if (i1Il1lIIlIll1I111IlII.Tk == I1Il1lIIlIll1I111IlII.II1Il11l111II11IIl.Uc) {
            this.UV.begin();
            this.UV.II1Il11l111II11IIl(i1Il1lIIlIll1I111IlII.Tl, i1Il1lIIlIll1I111IlII.Tm, i1Il1lIIlIll1I111IlII.Tn, i1Il1lIIlIll1I111IlII.To, i1Il1lIIlIll1I111IlII.Tp, i1Il1lIIlIll1I111IlII.Tq, i1Il1lIIlIll1I111IlII.Tr, i1Il1lIIlIll1I111IlII.Ts, (Color)i1Il1lIIlIll1I111IlII.TD);
            return true;
        }
        Matrix4f matrix4f = i1Il1lIIlIll1I111IlII.Tl;
        org.zenith.utility.render.display.base.II1Il11l111II11IIl iI1Il11l111II11IIl = (org.zenith.utility.render.display.base.II1Il11l111II11IIl)i1Il1lIIlIll1I111IlII.TD;
        Color i1111IIl1ll1l111lIIl111lIl = (Color)i1Il1lIIlIll1I111IlII.TE;
        this.UV.begin();
        if (i1Il1lIIlIll1I111IlII.Tk == I1Il1lIIlIll1I111IlII.II1Il11l111II11IIl.TZ) {
            this.UV.II1Il11l111II11IIl(matrix4f, i1Il1lIIlIll1I111IlII.Tm, i1Il1lIIlIll1I111IlII.Tn, i1Il1lIIlIll1I111IlII.To, i1Il1lIIlIll1I111IlII.Tp, i1Il1lIIlIll1I111IlII.Tq, iI1Il11l111II11IIl, i1111IIl1ll1l111lIIl111lIl);
        } else {
            this.UV.II1Il11l111II11IIl(matrix4f, i1Il1lIIlIll1I111IlII.Tm, i1Il1lIIlIll1I111IlII.Tn, i1Il1lIIlIll1I111IlII.To, i1Il1lIIlIll1I111IlII.Tp, i1Il1lIIlIll1I111IlII.Tq, iI1Il11l111II11IIl, i1111IIl1ll1l111lIIl111lIl, i1Il1lIIlIll1I111IlII.Tr);
        }
        return true;
    }

    public static void l1I1IlllIlI(IIll1ll1I111lI iIll1ll1I111lI) {
        if (__avt == 23070) {
            if (UG == iIll1ll1I111lI) {
                UG = null;
                iIll1ll1I111lI.clear();
            }
            return;
        }
        throw new IllegalStateException();
    }

    private void ll11IlIlll1I1lllI11l() {
        this.lllllll1II111IlII1(this.UN);
    }

    public static final class IllI1l1l1<ratioSetting> {
        private final ArrayList<ratioSetting> Vs = new ArrayList();
        private final Supplier<ratioSetting> Vt;
        private final Consumer<ratioSetting> Vu;
        private int I1IlIlIlII11l1IIIIl111II1Il;
        private static final int __avt = 23070;

        private static int __aetherealVaultGate() {
            return 23070;
        }

        IllI1l1l1(Supplier<ratioSetting> supplier, Consumer<ratioSetting> consumer) {
            this.Vt = supplier;
            this.Vu = consumer;
        }

        ratioSetting l111l111l1lIl() {
            if (__avt == 23070) {
                if (this.I1IlIlIlII11l1IIIIl111II1Il < this.Vs.size()) {
                    return this.Vs.get(this.I1IlIlIlII11l1IIIIl111II1Il++);
                }
                ratioSetting t = this.Vt.get();
                this.Vs.add(t);
                ++this.I1IlIlIlII11l1IIIIl111II1Il;
                return t;
            }
            throw new IllegalStateException();
        }

        void reset() {
            if (__avt == 23070) {
                for (int i = 0; i < this.I1IlIlIlII11l1IIIIl111II1Il; ++i) {
                    this.Vu.accept(this.Vs.get(i));
                }
                this.I1IlIlIlII11l1IIIIl111II1Il = 0;
                return;
            }
            throw new IllegalStateException();
        }
    }

    public static final class I1lIIII1III1lIlIl1l
   
    implements lIIl11l111lIIl1ll {
        private final Runnable Vx;
        private static final int __avt = 23070;

        private I1lIIII1III1lIlIl1l(Runnable runnable) {
            this.Vx = runnable;
        }

        public Runnable I1l1lIll1Il() {
            return this.Vx;
        }

        @Override
        public void render() {
            if (__avt == 23070) {
                this.Vx.run();
                return;
            }
            throw new IllegalStateException();
        }

        private static int __aetherealVaultGate() {
            return 23070;
        }
    }

    public static interface lIIl11l111lIIl1ll
    extends II1Il11l111II11IIl {
        public void render();
    }

    public static final class MojangApi {
        final Matrix4f Vy = new Matrix4f();
        int Vz;
        int VA;
        int VB;
        int VC;
        HudQueuedContext Tj;
        private static final int __avt = 23070;

        private static int __aetherealVaultGate() {
            return 23070;
        }

        MojangApi() {
        }

        void III11lI1ll1llII1II1() {
            if (__avt == 23070) {
                this.Tj = null;
                return;
            }
            throw new IllegalStateException();
        }
    }

    public static final class l1I1IlllIlI {
        final Matrix4f Vm = new Matrix4f();
        float x;
        float y;
        float width;
        float height;
        float blurRadius;
        org.zenith.utility.render.display.base.II1Il11l111II11IIl NG;
        Color IIIl1llll1l11I11lI1lII1IIIII;
        boolean llIIlI1lIII111lllI1lIlIllll;
        boolean I1l11lIlI1lll1lI1l11;
        boolean Vn;
        boolean Vo;
        boolean Vp;
        int Vq;
        org.zenith.utility.render.display.base.II1Il11l111II11IIl Vr;
        float[] NT;
        private static final int __avt = 23070;

        void III11lI1ll1llII1II1() {
            if (__avt == 23070) {
                this.NG = null;
                this.IIIl1llll1l11I11lI1lII1IIIII = null;
                this.Vr = null;
                this.NT = null;
                return;
            }
            throw new IllegalStateException();
        }

        private static int __aetherealVaultGate() {
            return 23070;
        }

        private l1I1IlllIlI() {
        }
    }

    public static final class l1IIl11lI
    implements II1Il11l111II11IIl {
        final Matrix4f Vw = new Matrix4f();
        float x;
        float y;
        float width;
        float height;
        org.zenith.utility.render.display.base.II1Il11l111II11IIl NG;
        Color IIIl1llll1l11I11lI1lII1IIIII;
        float[] NT;
        private static final int __avt = 23070;

        void III11lI1ll1llII1II1() {
            if (__avt == 23070) {
                this.NG = null;
                this.IIIl1llll1l11I11lI1lII1IIIII = null;
                this.NT = null;
                return;
            }
            throw new IllegalStateException();
        }

        private l1IIl11lI() {
        }

        private static int __aetherealVaultGate() {
            return 23070;
        }
    }

    public static final class l1lll11l1l
    implements II1Il11l111II11IIl {
        final Matrix4f Vv = new Matrix4f();
        float x;
        float y;
        float width;
        float height;
        Color IIIl1llll1l11I11lI1lII1IIIII;
        private static final int __avt = 23070;

        private static int __aetherealVaultGate() {
            return 23070;
        }

        private l1lll11l1l() {
        }

        void III11lI1ll1llII1II1() {
            if (__avt == 23070) {
                this.IIIl1llll1l11I11lI1lII1IIIII = null;
                return;
            }
            throw new IllegalStateException();
        }
    }

    public static interface II1Il11l111II11IIl {
    }
}

