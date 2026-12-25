/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  lombok.Generated
 *  project.weye.metadata.Allow2Generation
 *  project.weye.metadata.Allow2Generation$GenerationLevel
 */
package org.zenith;

import lombok.Generated;
import org.zenith.I1lI1lll1ll11Il;
import org.zenith.BcCameraRotationConfig;
import org.zenith.II1IIIl1ll111III11II1IlllII1;
import org.zenith.BcTestNerv2RotationConfig;
import org.zenith.GownoV4RotationConfig;
import org.zenith.Rotation;
import org.zenith.IIIlIl1l1IlIl;
import org.zenith.IIlIIIIl1llI;
import org.zenith.BcErrorRotationConfig;
import org.zenith.BcCamera2RotationConfig;
import org.zenith.GownoRotationConfig;
import org.zenith.MotorRotationConfig;
import org.zenith.IllIl1lIll1llll11;
import org.zenith.AgentRotationConfig;
import org.zenith.base.rotation.mods.I1I1lI111lII1;
import org.zenith.base.rotation.mods.I1l11IIlIIIll1l1lI1II;
import org.zenith.base.rotation.mods.I1lIIII1III1lIlIl1l;
import org.zenith.base.rotation.mods.II1Il11l111II11IIl;
import org.zenith.base.rotation.mods.IIIlll111l111;
import org.zenith.base.rotation.mods.Animation;
import org.zenith.base.rotation.mods.Ill111IlI11l;
import org.zenith.base.rotation.mods.IllI1l1l1;
import org.zenith.base.rotation.mods.MojangApi;
import org.zenith.base.rotation.mods.l1I1IIl111Il1l1l;
import org.zenith.base.rotation.mods.l1IIIIl1lII1IlIIIll1;
import org.zenith.base.rotation.mods.l1IIl11lI;
import org.zenith.base.rotation.mods.l1lll11l1l;
import org.zenith.base.rotation.mods.lI1IlIl1I11II111l11l;
import org.zenith.base.rotation.mods.lIIIlI1III1;
import org.zenith.base.rotation.mods.lIll1Il1lll111l11l1I1llllI;
import org.zenith.l11I1111l1I;
import org.zenith.BcTestNervRotationConfig;
import org.zenith.lI1Il1ll1l1l11III;
import org.zenith.HandRotationConfig;
import org.zenith.TokenRotationConfig;
import org.zenith.GownoV3RotationConfig;
import org.zenith.BcHandRotationConfig;
import org.zenith.MotorClaudeRotationConfig;
import org.zenith.GownoV2RotationConfig;
import project.weye.metadata.Allow2Generation;

@Allow2Generation(level=Allow2Generation.GenerationLevel.FAST)
public class lIllIIIll11llIlll1ll1l
implements IIIlIl1l1IlIl {
    private final I1l11IIlIIIll1l1lI1II IlIlIlI11l1l = new I1l11IIlIIIll1l1lI1II();
    private final I1I1lI111lII1 ll1IlllI1l = new I1I1lI111lII1();
    private l1I1IIl111Il1l1l I1lI1ll1lII1II1l1Il1IlIll1;
    private final IIIlll111l111 ll1I1111Ill11l = new IIIlll111l111();
    private final lI1IlIl1I11II111l11l IlI1l11I1I11IlI1I = new lI1IlIl1I11II111l11l();
    private final l1IIIIl1lII1IlIIIll1 lI1lI11II1llI1Il11IlI1 = new l1IIIIl1lII1IlIIIll1();
    private final MojangApi l1ll1lIl1llllll1 = new MojangApi();
    private final II1Il11l111II11IIl llIl1I11l11Il1lI = new II1Il11l111II11IIl();
    private final lIIIlI1III1 l1IIlllI1lllI = new lIIIlI1III1("motor_imitation.json");
    private final lIll1Il1lll111l11l1I1llllI IIl1IllI1I1Il1 = new lIll1Il1lll111l11l1I1llllI();
    private final IllI1l1l1 l11Illl1II = new IllI1l1l1();
    private final IllI1l1l1 IlIIl1llI1ll = new IllI1l1l1("bc_camera_2.json", 2, 1.0);
    private final IllI1l1l1 lIlll11IlII11II = new IllI1l1l1("bc_camera_testnerv.json", 4, 1.0);
    private final IllI1l1l1 Ill1ll1l11l111 = new IllI1l1l1("bc_camera_testnerv_2.json", 5, 1.0);
    private final l1lll11l1l Il1I11IllIlIll = new l1lll11l1l();
    private final I1lIIII1III1lIlIl1l Illl1IllllIllIllII = new I1lIIII1III1lIlIl1l();
    private final Ill111IlI11l I1I11I1l1lI1llIl1III = new Ill111IlI11l();
    private final l1IIl11lI IllIIIIlll1l1lI1 = new l1IIl11lI();
    private final Animation lIl11l1I11I1I = new Animation();
    private final I1lI1lll1ll11Il lIlIll1II1I = new lI1Il1ll1l1l11III();
    private final I1lI1lll1ll11Il IIlIlI1IIlIll111ll1l = new II1IIIl1ll111III11II1IlllII1();
    private final I1lI1lll1ll11Il l1lIII1llIIIlIIlIIl1 = new l11I1111l1I();
    private final I1lI1lll1ll11Il lI1l111l1II1llll1IIll1I = GownoRotationConfig.l11l111lIl1II11IIllI11lI1().IlI1I111lIIll11();
    private final I1lI1lll1ll11Il I1l1III1IIl111IIl1lI11ll11l = GownoV2RotationConfig.l11IIIIII111().lll1IlllI1lIIllll();
    private final I1lI1lll1ll11Il l1l1l11ll1IllIlI1l111I = GownoV3RotationConfig.I1IlI1l1I111Ill().lIIlllll1l1I11l1l11I1lII();
    private final I1lI1lll1ll11Il lI11IlII1l1llIII1l111111lI = GownoV4RotationConfig.lllI11l11l11lIl111lII111().l1l1IIllI1IlIIlIII1l();
    private final I1lI1lll1ll11Il IIIIIIl1I1ll = TokenRotationConfig.Illll1lIIllI1l11llI1Il11().ll11llllll11lI11l1II1l1();
    private final I1lI1lll1ll11Il l1ll1IlIl1I1ll1lII11I1 = HandRotationConfig.l111IllllI1ll1llI1ll().I1lIIlllIlI11ll();
    private final I1lI1lll1ll11Il l1llIlI1IlI1I111Ill1111 = AgentRotationConfig.l1III111I1II1I().Il111lI1lllIIIIll11Il1IIlI();
    private final I1lI1lll1ll11Il l1ll1I1I11 = MotorRotationConfig.l1Il1l11l1lII11l1l1I111I().lII1I1llIlIlllII1lIlll1IlII();
    private final I1lI1lll1ll11Il llllllII11Il1Ill1Il1IllIIlIl = MotorClaudeRotationConfig.I1II1llllIl1l1I1().III1Il1llIlIl11l1IlllI1Il();
    private final I1lI1lll1ll11Il IIl1l1IIlllII11I1lII111I11lIl1 = BcCameraRotationConfig.IIl1IlI1l11Il().llI11IIIl1llII1ll1I1I();
    private final I1lI1lll1ll11Il III1II11lIIIl1llIlllIl1 = BcCamera2RotationConfig.IIlII1II1lI().l11l111IllI1lIlIIl1();
    private final I1lI1lll1ll11Il lI1I111IlIll1Ill = BcTestNervRotationConfig.IllI1IIIlII11().IIII1111111II();
    private final I1lI1lll1ll11Il IIIIIlIIlIll1IlIl11 = BcTestNerv2RotationConfig.l1I1lIIIll1I1Ill11II().l1II111ll1();
    private final I1lI1lll1ll11Il IIIIIllllllI1I1l111 = BcErrorRotationConfig.Il1I1l1llI1l1lIIIlIlII1II11I1().ll1ll11lIlll11I1I();
    private final I1lI1lll1ll11Il l1Il1l11lIIII1ll1I = BcHandRotationConfig.lIll11III1IllI().l1I1lI1llIlIlI();
    private final I1lI1lll1ll11Il Illl1IIIIIl1lIl = new IllIl1lIll1llll11();
    private static final int __avt = 23070;

    @Generated
    public I1lI1lll1ll11Il IlII1111lIII11II() {
        return this.lI11IlII1l1llIII1l111111lI;
    }

    @Generated
    public I1lI1lll1ll11Il III1llI1lI1Il11lIl1I1I111() {
        return this.IIlIlI1IIlIll111ll1l;
    }

    @Generated
    public IllI1l1l1 lIIIlII1ll11() {
        return this.IlIIl1llI1ll;
    }

    @Generated
    public I1lI1lll1ll11Il lIll1I111lIll1ll1II1I1II() {
        return this.l1lIII1llIIIlIIlIIl1;
    }

    private static int __aetherealVaultGate() {
        return 23070;
    }

    @Generated
    public lIll1Il1lll111l11l1I1llllI l111IlI11IlIIll11l1llll() {
        return this.IIl1IllI1I1Il1;
    }

    @Generated
    public MojangApi I1lI11lIlllI1() {
        return this.l1ll1lIl1llllll1;
    }

    @Generated
    public I1lI1lll1ll11Il I11IlllIlI1l1ll1lI1IIll1I11I1() {
        return this.lI1I111IlIll1Ill;
    }

    @Generated
    public IIIlll111l111 IlI11I1l1II11I1I() {
        return this.ll1I1111Ill11l;
    }

    @Generated
    public IllI1l1l1 I1IIlI1IIllll11I1l1lIIl() {
        return this.Ill1ll1l11l111;
    }

    @Generated
    public I1lI1lll1ll11Il ll1IlI1l1lIlIlI111lII() {
        return this.lI1l111l1II1llll1IIll1I;
    }

    @Generated
    public I1lI1lll1ll11Il II11111lllIlIII11ll() {
        return this.IIIIIllllllI1I1l111;
    }

    @Generated
    public lIIIlI1III1 lIIII11IIlIII111() {
        return this.l1IIlllI1lllI;
    }

    @Generated
    public l1IIIIl1lII1IlIIIll1 lll111IIlIIll11ll1lll1I() {
        return this.lI1lI11II1llI1Il11IlI1;
    }

    @Generated
    public I1lI1lll1ll11Il llI1111ll11I1IlIlI1lllll1l11() {
        return this.l1llIlI1IlI1I111Ill1111;
    }

    public l1I1IIl111Il1l1l Il11II111lll1l1IllIIIll11IlIl() {
        if (__avt == 23070) {
            if (this.I1lI1ll1lII1II1l1Il1IlIll1 == null) {
                this.I1lI1ll1lII1II1l1Il1IlIll1 = new l1I1IIl111Il1l1l();
            }
            return this.I1lI1ll1lII1II1l1Il1IlIll1;
        }
        throw new IllegalStateException();
    }

    @Generated
    public Ill111IlI11l lIIIIl1IlII1ll1II1111lll() {
        return this.I1I11I1l1lI1llIl1III;
    }

    @Generated
    public I1lI1lll1ll11Il lI1I111l1IlIIIlllllIIl1l11I1l() {
        return this.Illl1IIIIIl1lIl;
    }

    @Generated
    public IllI1l1l1 lI1IlIlll1IlII11IIIIII1lII() {
        return this.l11Illl1II;
    }

    @Generated
    public I1lIIII1III1lIlIl1l IIlIIl1Ill1ll1l1lI() {
        return this.Illl1IllllIllIllII;
    }

    @Generated
    public l1lll11l1l l11lllIIl1lI11lI() {
        return this.Il1I11IllIlIll;
    }

    public Rotation II1Il11l111II11IIl(I1lI1lll1ll11Il i1lI1lll1ll11Il, Rotation iII1I1III11II11llllIlII) {
        if (__avt == 23070) {
            Rotation iII1I1III11II11llllIlII2;
            switch (i1lI1lll1ll11Il.l1Il1I1I1lIlI1I1I1l1l11()) {
                case lIl11I111l1lI1I11I11lll: {
                    iII1I1III11II11llllIlII2 = this.IlIlIlI11l1l.l1lll11l1l(iII1I1III11II11llllIlII);
                    break;
                }
                case l11l1l1l1IlIIIl11Illl1l: {
                    iII1I1III11II11llllIlII2 = this.IlI1l11I1I11IlI1I.lIIIIl11l111IIIIl1lI1I11I();
                    break;
                }
                case l1l1llII11Il11lI11II1lIIlI: {
                    iII1I1III11II11llllIlII2 = this.IlI1l11I1I11IlI1I.lIIIIl11l111IIIIl1lI1I11I();
                    break;
                }
                case I11IlII1l1lIIIlIl1II1llllll1: {
                    iII1I1III11II11llllIlII2 = this.IlI1l11I1I11IlI1I.lIIIIl11l111IIIIl1lI1I11I();
                    break;
                }
                case llll1I1l1lll: {
                    iII1I1III11II11llllIlII2 = this.IlI1l11I1I11IlI1I.lIIIIl11l111IIIIl1lI1I11I();
                    break;
                }
                case I11II111lII1IlI1Il1I1I: {
                    iII1I1III11II11llllIlII2 = this.IlI1l11I1I11IlI1I.lIIIIl11l111IIIIl1lI1I11I();
                    break;
                }
                case I1III111lllIl1l11llIlIll1: {
                    iII1I1III11II11llllIlII2 = this.lIl11l1I11I1I.l1lll11l1l(iII1I1III11II11llllIlII);
                    break;
                }
                case llI11lI11: {
                    iII1I1III11II11llllIlII2 = this.I1I11I1l1lI1llIl1III.l1lll11l1l(iII1I1III11II11llllIlII);
                    break;
                }
                case IllI1lI111llIIlII1IlllIIl1Ill: {
                    return this.l1ll1lIl1llllll1.lIIIIl11l111IIIIl1lI1I11I();
                }
                case lIl1II1lIIIII11lI1l1I1lIllI: {
                    return this.llIl1I11l11Il1lI.lIIIIl11l111IIIIl1lI1I11I();
                }
                case IIl1ll1I1l: {
                    return this.l1IIlllI1lllI.l1lll11l1l(iII1I1III11II11llllIlII);
                }
                case lIlIlIl1lI1l11lIl1ll: {
                    return this.IIl1IllI1I1Il1.l1lll11l1l(iII1I1III11II11llllIlII);
                }
                case lll1llI1I1Il1: {
                    return this.l11Illl1II.l1lll11l1l(iII1I1III11II11llllIlII);
                }
                case ll1lIl11lI111I: {
                    return this.IlIIl1llI1ll.l1lll11l1l(iII1I1III11II11llllIlII);
                }
                case IlIl1I11lll1IlI1: {
                    return this.lIlll11IlII11II.l1lll11l1l(iII1I1III11II11llllIlII);
                }
                case I1Il11l11lIl111I: {
                    return this.Ill1ll1l11l111.l1lll11l1l(iII1I1III11II11llllIlII);
                }
                case II1lI1II11I11I1: {
                    return this.Il1I11IllIlIll.l1lll11l1l(iII1I1III11II11llllIlII);
                }
                case IllIl11lI11lIlI1: {
                    return this.Illl1IllllIllIllII.l1lll11l1l(iII1I1III11II11llllIlII);
                }
                case I11IIII11IllIl11IlI: {
                    return this.lI1lI11II1llI1Il11IlI1.lIIIIl11l111IIIIl1lI1I11I();
                }
                case Ill1l11lIIlI11II1Ill1l11IllI: {
                    if (i1lI1lll1ll11Il instanceof IIlIIIIl1llI) {
                        IIlIIIIl1llI iIlIIIIl1llI = (IIlIIIIl1llI)i1lI1lll1ll11Il;
                        return iIlIIIIl1llI.lIIl11l111lIIl1ll(iII1I1III11II11llllIlII);
                    }
                    iII1I1III11II11llllIlII2 = Gy.PotionItemFilter().I1IIIII1IIlIIllIlI1I1l1l1lIII();
                    break;
                }
                default: {
                    iII1I1III11II11llllIlII2 = Gy.PotionItemFilter().I1IIIII1IIlIIllIlI1I1l1l1lIII();
                }
            }
            if (GA.I1IIIII1IIlIIllIlI1I1l1l1lIII().equals(iII1I1III11II11llllIlII2)) {
                return iII1I1III11II11llllIlII2;
            }
            return GA.I1IIIII1IIlIIllIlI1I1l1l1lIII().II1Il11l111II11IIl(GA.I1IIIII1IIlIIllIlI1I1l1l1lIII().CosmeticsConfig(iII1I1III11II11llllIlII2)).Ill1lI1III11I111IlIIl(GA.I1IIIII1IIlIIllIlI1I1l1l1lIII());
        }
        throw new IllegalStateException();
    }

    @Generated
    public I1lI1lll1ll11Il IIIl11IIII11llIIl111l() {
        return this.lIlIll1II1I;
    }

    @Generated
    public I1lI1lll1ll11Il Il1111l11Il1l1I1I1lII() {
        return this.l1ll1I1I11;
    }

    @Generated
    public I1lI1lll1ll11Il IlIl1lIllIIllII1llll111lI() {
        return this.I1l1III1IIl111IIl1lI11ll11l;
    }

    @Generated
    public I1lI1lll1ll11Il IIllIlIll1Il() {
        return this.l1ll1IlIl1I1ll1lII11I1;
    }

    @Generated
    public I1lI1lll1ll11Il Ill1IllIII1I1IlIIl11() {
        return this.IIIIIIl1I1ll;
    }

    @Generated
    public I1lI1lll1ll11Il II1lI1III1l1IlI1IlIIII() {
        return this.llllllII11Il1Ill1Il1IllIIlIl;
    }

    public II1Il11l111II11IIl l1111II() {
        return null;
    }

    @Generated
    public I1lI1lll1ll11Il l111llII() {
        return this.l1l1l11ll1IllIlI1l111I;
    }

    @Generated
    public I1lI1lll1ll11Il l1Il1IIl11ll1l1lI1I1I1I() {
        return this.IIIIIlIIlIll1IlIl11;
    }

    @Generated
    public I1I1lI111lII1 llI1lIl111l1I1l1() {
        return this.ll1IlllI1l;
    }

    @Generated
    public II1Il11l111II11IIl lll11lIIlllII() {
        return this.llIl1I11l11Il1lI;
    }

    @Generated
    public IllI1l1l1 Il1lIl1l1lI1111lllll11l1IlIl() {
        return this.lIlll11IlII11II;
    }

    @Generated
    public lI1IlIl1I11II111l11l l1II1I111lIlIIl1() {
        return this.IlI1l11I1I11IlI1I;
    }

    @Generated
    public I1lI1lll1ll11Il Il1lIll11I1I() {
        return this.IIl1l1IIlllII11I1lII111I11lIl1;
    }

    @Generated
    public I1lI1lll1ll11Il l1111II_R1() {
        return this.l1Il1l11lIIII1ll1I;
    }

    @Generated
    public I1lI1lll1ll11Il l11I11l111l11ll1II1l11Illl1I11() {
        return this.III1II11lIIIl1llIlllIl1;
    }
}

