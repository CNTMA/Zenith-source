/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.joml.Matrix4f
 *  org.joml.Vector3f
 */
package org.zenith;

import java.util.List;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.model.ModelPart;
import net.minecraft.client.render.entity.model.PlayerEntityModel;
import net.minecraft.client.render.entity.state.PlayerEntityRenderState;
import net.minecraft.particle.ParticleEffect;
import net.minecraft.util.math.random.Random;
import org.joml.Matrix4f;
import org.joml.Vector3f;
import org.zenith.I1l1I11I1111l11IIl1II;
import org.zenith.II111I1llI1l1;
import org.zenith.WardrobeManager;
import org.zenith.lIIIIIll1I1I1I;
import org.zenith.llIll1lI1llIIIlIII1I;

public final class l111lIIIIIll11lI1l1lI1llIII {
    private static final MinecraftClient IllIIlI1llII111Illl11II1Il1lIl;
    private static final Random l1lll1IIl1I;
    private static final Vector3f IllIl1ll111Ill11l1lI;
    private static final Matrix4f ll1IIlI11lll1IlIl;
    private static float IIlI1l1IIllI1111II;
    private static long llllIII1Ill;
    private static final int __avt = 23070;

    private l111lIIIIIll11lI1l1lI1llIII() {
    }

    static {
        __avt = l111lIIIIIll11lI1l1lI1llIII.__aetherealVaultGate();
        IllIIlI1llII111Illl11II1Il1lIl = MinecraftClient.getInstance();
        l1lll1IIl1I = Random.create();
        IllIl1ll111Ill11l1lI = new Vector3f();
        ll1IIlI11lll1IlIl = new Matrix4f();
    }

    public static void II1Il11l111II11IIl(lIIIIIll1I1I1I lIIIIIll1I1I1I2, I1l1I11I1111l11IIl1II.II1Il11l111II11IIl iI1Il11l111II11IIl, PlayerEntityRenderState playerEntityRenderState, PlayerEntityModel playerEntityModel, float[] fArray, float f, boolean bl, boolean bl2, II111I1llI1l1 iI111I1llI1l1, List<lIIIIIll1I1I1I.l1lll11l1l> list) {
        if (list.isEmpty() || !l111lIIIIIll11lI1l1lI1llIII.enabled() || playerEntityRenderState.squaredDistanceToCamera > 2304.0) {
            return;
        }
        float[] fArray2 = iI1Il11l111II11IIl.lllI1l1lllIl1l1(list.size());
        for (int i = 0; i < list.size(); ++i) {
            lIIIIIll1I1I1I.l1lll11l1l l1lll11l1l2 = list.get(i);
            if (!l111lIIIIIll11lI1l1lI1llIII.II1Il11l111II11IIl(l1lll11l1l2.lII1l1IIl111IlIl1l11I(), bl, bl2, playerEntityRenderState.isInSneakingPose, iI111I1llI1l1 != null)) {
                fArray2[i] = 0.0f;
                continue;
            }
            int n = i;
            fArray2[n] = fArray2[n] + l1lll11l1l2.IlI1l1lllIIIIl1ll11l() * f;
            while (fArray2[i] >= 1.0f) {
                int n2 = i;
                fArray2[n2] = fArray2[n2] - 1.0f;
                ll1IIlI11lll1IlIl.identity();
                ll1IIlI11lll1IlIl.translate((float)playerEntityRenderState.x, (float)playerEntityRenderState.y, (float)playerEntityRenderState.z);
                ll1IIlI11lll1IlIl.rotateY((float)Math.toRadians(180.0 - (double)playerEntityRenderState.bodyYaw));
                ll1IIlI11lll1IlIl.scale(playerEntityRenderState.baseScale);
                ll1IIlI11lll1IlIl.scale(-1.0f, -1.0f, 1.0f);
                ll1IIlI11lll1IlIl.translate(0.0f, -1.501f, 0.0f);
                if (l1lll11l1l2.l1l1II1I1ll11l1IlI1lI11l1() >= 0) {
                    int n3 = l1lll11l1l2.l1l1II1I1ll11l1IlI1lI11l1();
                    while (lIIIIIll1I1I1I2.IIlll1l1I1I1lIlI[n3] >= 0) {
                        n3 = lIIIIIll1I1I1I2.IIlll1l1I1I1lIlI[n3];
                    }
                    ModelPart modelPart = l111lIIIIIll11lI1l1lI1llIII.II1Il11l111II11IIl(playerEntityModel, lIIIIIll1I1I1I2.Il1IIl1IIIll1lIl11IlIIll1l11I1[n3]);
                    if (modelPart != null) {
                        l111lIIIIIll11lI1l1lI1llIII.II1Il11l111II11IIl(playerEntityModel.getRootPart(), ll1IIlI11lll1IlIl);
                        l111lIIIIIll11lI1l1lI1llIII.II1Il11l111II11IIl(modelPart, ll1IIlI11lll1IlIl);
                    }
                    llIll1lI1llIIIlIII1I.II1Il11l111II11IIl(lIIIIIll1I1I1I2, fArray, l1lll11l1l2.l1l1II1I1ll11l1IlI1lI11l1(), ll1IIlI11lll1IlIl);
                }
                ll1IIlI11lll1IlIl.transformPosition(l1lll11l1l2.WeatherRenderer() / 16.0f, l1lll11l1l2.WeatherPresets() / 16.0f, l1lll11l1l2.lIl111lll1llIlI() / 16.0f, IllIl1ll111Ill11l1lI);
                double range = l1lll11l1l2.I111IlIIlI1I1II11();
                l111lIIIIIll11lI1l1lI1llIII.l1I1IlllIlI(l1lll11l1l2.l1l1lllII1lII1l1IllI1(), (double)l111lIIIIIll11lI1l1lI1llIII.IllIl1ll111Ill11l1lI.x + (l1lll1IIl1I.nextDouble() - 0.5) * range, (double)l111lIIIIIll11lI1l1lI1llIII.IllIl1ll111Ill11l1lI.y + (l1lll1IIl1I.nextDouble() - 0.5) * range, (double)l111lIIIIIll11lI1l1lI1llIII.IllIl1ll111Ill11l1lI.z + (l1lll1IIl1I.nextDouble() - 0.5) * range, (double)l1lll11l1l2.IIlIl1111II1111llIIIl11IlI1l() + (l1lll1IIl1I.nextDouble() - 0.5) * range * 0.2, l1lll11l1l2.llIII1I1IIlIlIlllIl11lIll111II(), (double)l1lll11l1l2.llIlIl11ll1II1llllI1I1111I11l1() + (l1lll1IIl1I.nextDouble() - 0.5) * range * 0.2);
            }
        }
    }

    public static boolean lIIllII1lllIIl1IlI1l111l() {
        if (__avt == 23070) {
            float f;
            WardrobeManager iI1lllIl1lll = WardrobeManager.l1llI1II111();
            long tracers = System.nanoTime();
            float f2 = f = iI1lllIl1lll == null ? 60.0f : iI1lllIl1lll.particleBudget.IlIIl1IIl1IlI1IIl1Il1();
            if (llllIII1Ill == 0L) {
                llllIII1Ill = tracers;
                IIlI1l1IIllI1111II = f * 0.25f;
            }
            IIlI1l1IIllI1111II = Math.min(f * 0.5f, IIlI1l1IIllI1111II + (float)(tracers - llllIII1Ill) / 1.0E9f * f);
            llllIII1Ill = tracers;
            if (IIlI1l1IIllI1111II < 1.0f) {
                return false;
            }
            IIlI1l1IIllI1111II -= 1.0f;
            return true;
        }
        throw new IllegalStateException();
    }

    public static void l1I1IlllIlI(ParticleEffect particleEffect, double range, double d2, double d3, double d4, double d5, double d6) {
        if (l111lIIIIIll11lI1l1lI1llIII.IllIIlI1llII111Illl11II1Il1lIl.world == null || particleEffect == null || !l111lIIIIIll11lI1l1lI1llIII.lIIllII1lllIIl1IlI1l111l()) {
            return;
        }
        l111lIIIIIll11lI1l1lI1llIII.IllIIlI1llII111Illl11II1Il1lIl.world.addParticleClient(particleEffect, range, d2, d3, d4, d5, d6);
    }

    private static void II1Il11l111II11IIl(ModelPart modelPart, Matrix4f matrix4f) {
        matrix4f.translate(modelPart.originX / 16.0f, modelPart.originY / 16.0f, modelPart.originZ / 16.0f);
        if (modelPart.pitch != 0.0f || modelPart.yaw != 0.0f || modelPart.roll != 0.0f) {
            matrix4f.rotateZYX(modelPart.roll, modelPart.yaw, modelPart.pitch);
        }
        if (modelPart.xScale != 1.0f || modelPart.yScale != 1.0f || modelPart.zScale != 1.0f) {
            matrix4f.scale(modelPart.xScale, modelPart.yScale, modelPart.zScale);
        }
    }

    private static int __aetherealVaultGate() {
        return 23070;
    }

    public static boolean enabled() {
        if (__avt == 23070) {
            WardrobeManager iI1lllIl1lll = WardrobeManager.l1llI1II111();
            return iI1lllIl1lll != null && iI1lllIl1lll.particles.isEnabled() && !iI1lllIl1lll.IIl1lI1111I1lIIll() && l111lIIIIIll11lI1l1lI1llIII.IllIIlI1llII111Illl11II1Il1lIl.world != null && l111lIIIIIll11lI1l1lI1llIII.IllIIlI1llII111Illl11II1Il1lIl.options != null && l111lIIIIIll11lI1l1lI1llIII.IllIIlI1llII111Illl11II1Il1lIl.options.getParticles().getValue().ordinal() < 2;
        }
        throw new IllegalStateException();
    }

    public static ModelPart II1Il11l111II11IIl(PlayerEntityModel playerEntityModel, int n) {
        return switch (n) {
            case 0 -> playerEntityModel.head;
            case 1 -> playerEntityModel.body;
            case 2 -> playerEntityModel.rightArm;
            case 3 -> playerEntityModel.leftArm;
            case 4 -> playerEntityModel.rightLeg;
            case 5 -> playerEntityModel.leftLeg;
            default -> null;
        };
    }

    private static boolean II1Il11l111II11IIl(lIIIIIll1I1I1I.l1I1IlllIlI l1I1IlllIlI2, boolean bl, boolean bl2, boolean bl3, boolean bl4) {
        return switch (l1I1IlllIlI2) {
            default -> throw new MatchException(null, null);
            case lIIIIIll1I1I1I.l1I1IlllIlI.IIl1ll11II1 -> true;
            case lIIIIIll1I1I1I.l1I1IlllIlI.II1llIIIlIllI1111II1I11I11 -> bl;
            case lIIIIIll1I1I1I.l1I1IlllIlI.I1I1Il1Il11 -> {
                if (!bl) {
                    yield true;
                }
                yield false;
            }
            case lIIIIIll1I1I1I.l1I1IlllIlI.l1l1IIIlII11IllI11I11IlI1lI -> bl2;
            case lIIIIIll1I1I1I.l1I1IlllIlI.ll1IllIIllIl1II1l -> bl3;
            case lIIIIIll1I1I1I.l1I1IlllIlI.Ill111Il1IlI1l1Il -> bl4;
        };
    }

    public static void II1Il11l111II11IIl(II111I1llI1l1 iI111I1llI1l1, PlayerEntityRenderState playerEntityRenderState, I1l1I11I1111l11IIl1II.II1Il11l111II11IIl iI1Il11l111II11IIl, float f, ParticleEffect particleEffect) {
        if (iI111I1llI1l1 == null || particleEffect == null || !l111lIIIIIll11lI1l1lI1llIII.enabled() || playerEntityRenderState.squaredDistanceToCamera > 2304.0) {
            return;
        }
        iI1Il11l111II11IIl.I111Il11IlIlllI1IlIIlIl += 5.0f * f;
        while (iI1Il11l111II11IIl.I111Il11IlIlllI1IlIIlIl >= 1.0f) {
            iI1Il11l111II11IIl.I111Il11IlIlllI1IlIIlIl -= 1.0f;
            double range = l1lll1IIl1I.nextDouble() * Math.PI * 2.0;
            double d2 = 0.55 + l1lll1IIl1I.nextDouble() * 0.15;
            l111lIIIIIll11lI1l1lI1llIII.l1I1IlllIlI(particleEffect, playerEntityRenderState.x + Math.cos(range) * d2, playerEntityRenderState.y + 0.1 + l1lll1IIl1I.nextDouble() * 1.7, playerEntityRenderState.z + Math.sin(range) * d2, 0.0, 0.015, 0.0);
        }
    }
}

