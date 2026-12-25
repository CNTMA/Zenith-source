/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.joml.Matrix4f
 *  org.joml.Vector3f
 */
package org.zenith;

import java.lang.invoke.MethodHandle;
import java.lang.runtime.ObjectMethods;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashSet;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import net.minecraft.client.render.entity.feature.ArmorFeatureRenderer;
import net.minecraft.client.render.entity.state.PlayerEntityRenderState;
import net.minecraft.client.util.math.MatrixStack;
import net.minecraft.component.DataComponentTypes;
import net.minecraft.entity.EquipmentSlot;
import net.minecraft.entity.player.PlayerSkinType;
import org.joml.Matrix4f;
import org.joml.Vector3f;
import org.zenith.WardrobeManager;
import org.zenith.IllIl1Illl1Il;
import org.zenith.lI1lIl1I111II1l1II;
import org.zenith.lIIIIIll1I1I1I;
import org.zenith.WardrobeItem;
import org.zenith.WardrobeSlot;
import org.zenith.llIll1lI1llIIIlIII1I;

public final class l1111l1llIlllllllIllI1I {
    private static final float l1I1lIl1ll1I1IIl1lI11lll111 = 0.0625f;
    private static final int IIl1lIlIII11l1lIIl1I1l1I = 6;
    private static final int lII11IllIII1ll1I1I1ll11lllI11;
    private static final int l1IIIll1llI11Ill11I1;
    private static final int IlIII11IlI11l11l1;
    private static final int lI1lll11llI1I1llIIIlI1I11Il;
    private static final int IlIII1lI111II11lll;
    private static final int lI1lIIIlllIlllllI1I1lII1lIIIII;
    private static final float[] ll1III1llIlIllll1lll1I1111l1;
    private static final float[] I1111I1111l1lI1I1l1;
    private static final float[] llIlI1IllI111lll;
    private static final float[] IIIlII1ll1;
    private static final float[] l1llIIlI1Il11lIl;
    private static final float llIlI111111IIIl11IIllIl1ll = 0.09375f;
    private static final float[] I11II1ll11I1IIlIlll1111II1l1I1;
    private static final float ll111I1IIIl1lI1ll1 = 0.03125f;
    private static final float l1Il111Ill1lllIIIllIIl1 = 0.015625f;
    private static final float I1I1IIIIIlII = 0.0625f;
    private static final float llI1IIlll11IlIl1lIlIlI = 0.0625f;
    private static final float III1I1I1I1I11lIl = 0.03125f;
    private static final float lI1l11ll1II = 0.025f;
    private static final float ll11lI11I11I1III = 0.05625f;
    private static final float llIll1Il11l1I1 = 0.0125f;
    private static final float lIIlllI11l1llll1Il = 0.00625f;
    private static final float l1lII1IlI1111Il1l1ll1lIll1lIl1 = 1.9f;
    private static final float IlIIl1lIlIl1 = 1.25f;
    private static final float ll11I1l11lI = 1.15f;
    private static final float Ill1ll1II1I11l11l1 = 1.35f;
    private static final float IlI11IIlII1l = 1.6f;
    private static final float Il1l1I11I11Ill = 0.5f;
    private static final float IIlIl1Il1IllI1IlI1lIlIl1I11I1 = 2.5f;
    private static final float IIl1lll11lI = 0.1875f;
    private static final float lI1lIll1II1IIl1111IIll1 = 0.85f;
    private static final int I11llIlII1lI1lII1llI1l1I1 = 5;
    private static final float[] I11IIIll1lI1lII11Il1II1111;
    private static final int IIIl1l11lI1lII = 512;
    private static final Map<l1IIl11lI, I1lIIII1III1lIlIl1l[]> l111I1l11lllIII11lI1;
    private static final Object llIlII1I1llI1llll1I1111ll;
    private static final Object ll1I1l1111I1IlIlII1I11I1I111Il;
    private static final int __avt = 23070;

    private static float II1Il11l111II11IIl(float[] fArray, int[] nArray, int n, float f, float f2) {
        float f3 = -3.4028235E38f;
        for (int i = 0; i < n; ++i) {
            int n2 = nArray[i] * 5;
            if (!(fArray[n2] > f3) || !(f >= fArray[n2 + 1]) || !(f <= fArray[n2 + 2]) || !(f2 >= fArray[n2 + 3]) || !(f2 <= fArray[n2 + 4])) continue;
            f3 = fArray[n2];
        }
        return f3;
    }

    private static float II1Il11l111II11IIl(float[] fArray, int n, float f, float f2) {
        float f3 = -3.4028235E38f;
        for (int i = 0; i < n; ++i) {
            int n2 = i * 5;
            if (!(fArray[n2] > f3) || !(f >= fArray[n2 + 1]) || !(f <= fArray[n2 + 2]) || !(f2 >= fArray[n2 + 3]) || !(f2 <= fArray[n2 + 4])) continue;
            f3 = fArray[n2];
        }
        return f3;
    }

    public static l1I1IlllIlI II1Il11l111II11IIl(PlayerEntityRenderState playerEntityRenderState, WardrobeManager iI1lllIl1lll, List<WardrobeItem> list, WardrobeItem lIll1l1llIII1ll11ll1I11ll2) {
        boolean bl = playerEntityRenderState.skinTextures != null && playerEntityRenderState.skinTextures.model() == PlayerSkinType.SLIM;
        l1I1IlllIlI l1I1IlllIlI2 = l1I1IlllIlI.II1Il11l111II11IIl(iI1lllIl1lll, list, lIll1l1llIII1ll11ll1I11ll2, bl);
        if (iI1lllIl1lll.clothesOverArmor.isEnabled() && !IllIl1Illl1Il.l1I1IlllIlI(playerEntityRenderState)) {
            l1111l1llIlllllllIllI1I.II1Il11l111II11IIl(playerEntityRenderState, l1I1IlllIlI2.I1III1ll11);
        }
        if (lIll1l1llIII1ll11ll1I11ll2 == null) {
            l1I1IlllIlI2.I1IIlIl1lI11II1lIl1l11[l1111l1llIlllllllIllI1I.lII11IllIII1ll1I1I1ll11lllI11] = playerEntityRenderState.hatVisible ? 0.03125f : 0.0f;
            l1I1IlllIlI2.I1IIlIl1lI11II1lIl1l11[l1111l1llIlllllllIllI1I.l1IIIll1llI11Ill11I1] = playerEntityRenderState.jacketVisible ? 0.015625f : 0.0f;
            l1I1IlllIlI2.I1IIlIl1lI11II1lIl1l11[l1111l1llIlllllllIllI1I.IlIII11IlI11l11l1] = playerEntityRenderState.rightSleeveVisible ? 0.015625f : 0.0f;
            l1I1IlllIlI2.I1IIlIl1lI11II1lIl1l11[l1111l1llIlllllllIllI1I.lI1lll11llI1I1llIIIlI1I11Il] = playerEntityRenderState.leftSleeveVisible ? 0.015625f : 0.0f;
            l1I1IlllIlI2.I1IIlIl1lI11II1lIl1l11[l1111l1llIlllllllIllI1I.IlIII1lI111II11lll] = playerEntityRenderState.rightPantsLegVisible ? 0.015625f : 0.0f;
            l1I1IlllIlI2.I1IIlIl1lI11II1lIl1l11[l1111l1llIlllllllIllI1I.lI1lIIIlllIlllllI1I1lII1lIIIII] = playerEntityRenderState.leftPantsLegVisible ? 0.015625f : 0.0f;
        }
        l1I1IlllIlI2.I1lI11l1I1II();
        return l1I1IlllIlI2;
    }

    private static int II1Il11l111II11IIl(float[] fArray, int n, float f, float f2, float f3) {
        if (f3 > f && f3 < f2) {
            fArray[n++] = f3;
        }
        return n;
    }

    private static float[] II1Il11l111II11IIl(lIIIIIll1I1I1I lIIIIIll1I1I1I2, Object object) {
        float[] fArray = lIIIIIll1I1I1I2.II1lllII1I1.get(object);
        if (fArray != null) {
            return fArray;
        }
        int n = lIIIIIll1I1I1I2.llllIII11IIl1ll1llI1lII1I();
        Matrix4f[] matrix4fArray = new Matrix4f[n];
        for (int i = 0; i < n; ++i) {
            matrix4fArray[i] = new Matrix4f();
            llIll1lI1llIIIlIII1I.II1Il11l111II11IIl(lIIIIIll1I1I1I2, null, i, matrix4fArray[i]);
        }
        float[] fArray2 = new float[lIIIIIll1I1I1I2.Il1lIIIl1Il11IIlIl1IIl1I1 * 12];
        float[] fArray3 = new float[lIIIIIll1I1I1I2.Il1lIIIl1Il11IIlIl1IIl1I1 * 3];
        Vector3f vector3f = new Vector3f();
        for (int i = 0; i < lIIIIIll1I1I1I2.Il1lIIIl1Il11IIlIl1IIl1I1; ++i) {
            Matrix4f matrix4f = matrix4fArray[lIIIIIll1I1I1I2.Ill1II1lI11IIl1lIl[i]];
            for (int j = 0; j < 4; ++j) {
                int n2 = i * 12 + j * 3;
                vector3f.set(lIIIIIll1I1I1I2.llII11I1lIll1lII111II11l1I[n2], lIIIIIll1I1I1I2.llII11I1lIll1lII111II11l1I[n2 + 1], lIIIIIll1I1I1I2.llII11I1lIll1lII111II11l1I[n2 + 2]);
                matrix4f.transformPosition(vector3f);
                fArray2[n2] = vector3f.x;
                fArray2[n2 + 1] = vector3f.y;
                fArray2[n2 + 2] = vector3f.z;
            }
            vector3f.set(lIIIIIll1I1I1I2.l11l1Il111[i * 3], lIIIIIll1I1I1I2.l11l1Il111[i * 3 + 1], lIIIIIll1I1I1I2.l11l1Il111[i * 3 + 2]);
            matrix4f.transformDirection(vector3f);
            if (vector3f.lengthSquared() > 1.0E-8f) {
                vector3f.normalize();
            }
            fArray3[i * 3] = vector3f.x;
            fArray3[i * 3 + 1] = vector3f.y;
            fArray3[i * 3 + 2] = vector3f.z;
        }
        lIIIIIll1I1I1I2.II1lllII1I1.put(llIlII1I1llI1llll1I1111ll, fArray2);
        lIIIIIll1I1I1I2.II1lllII1I1.put(ll1I1l1111I1IlIlII1I11I1I111Il, fArray3);
        return object == llIlII1I1llI1llll1I1111ll ? fArray2 : fArray3;
    }

    private static void II1Il11l111II11IIl(float[] fArray, int n, float[] fArray2, int n2, float[] fArray3, II1Il11l111II11IIl iI1Il11l111II11IIl) {
        int[] nArray = new int[n];
        int[] nArray2 = new int[n2];
        float[] fArray4 = new float[(n + n2) * 2 + 2];
        float[] fArray5 = new float[fArray4.length];
        for (int i = 0; i < n; ++i) {
            int n3 = i * 5;
            float f = Math.max(fArray3[0], fArray[n3 + 1]);
            float f2 = Math.min(fArray3[1], fArray[n3 + 2]);
            float f3 = Math.max(fArray3[2], fArray[n3 + 3]);
            float f4 = Math.min(fArray3[3], fArray[n3 + 4]);
            if (f >= f2 || f3 >= f4) continue;
            int n4 = l1111l1llIlllllllIllI1I.II1Il11l111II11IIl(fArray, n, f, f2, f3, f4, nArray);
            int n5 = l1111l1llIlllllllIllI1I.II1Il11l111II11IIl(fArray2, n2, f, f2, f3, f4, nArray2);
            int n6 = l1111l1llIlllllllIllI1I.II1Il11l111II11IIl(fArray4, f, f2, 1, fArray, nArray, n4, fArray2, nArray2, n5);
            int n7 = l1111l1llIlllllllIllI1I.II1Il11l111II11IIl(fArray5, f3, f4, 3, fArray, nArray, n4, fArray2, nArray2, n5);
            int n8 = 0;
            while (n8 + 1 < n6) {
                float f5 = (fArray4[n8] + fArray4[n8 + 1]) * 0.5f;
                int n9 = 0;
                while (n9 + 1 < n7) {
                    float f6 = (fArray5[n9] + fArray5[n9 + 1]) * 0.5f;
                    iI1Il11l111II11IIl.accept(l1111l1llIlllllllIllI1I.II1Il11l111II11IIl(fArray, nArray, n4, f5, f6), l1111l1llIlllllllIllI1I.II1Il11l111II11IIl(fArray2, nArray2, n5, f5, f6));
                    ++n9;
                }
                ++n8;
            }
        }
    }

    private static float[] ItemFilter(int n, int n2) {
        float f = n == lII11IllIII1ll1I1I1ll11lllI11 ? 0.0625f : 0.0f;
        float f2 = n2 == 1 ? ll1III1llIlIllll1lll1I1111l1[n] - I1111I1111l1lI1I1l1[n] : IIIlII1ll1[n] - f;
        float f3 = n2 == 1 ? ll1III1llIlIllll1lll1I1111l1[n] + I1111I1111l1lI1I1l1[n] : l1llIIlI1Il11lIl[n];
        float f4 = n2 == 2 ? ll1III1llIlIllll1lll1I1111l1[n] - I1111I1111l1lI1I1l1[n] : -llIlI1IllI111lll[n];
        float f5 = n2 == 2 ? ll1III1llIlIllll1lll1I1111l1[n] + I1111I1111l1lI1I1l1[n] : llIlI1IllI111lll[n];
        return new float[]{f2, f3, f4, f5};
    }

    private static int II1Il11l111II11IIl(float[] fArray, int n, float f, float f2, float f3, float f4, int[] nArray) {
        int n2 = 0;
        for (int i = 0; i < n; ++i) {
            int n3 = i * 5;
            if (!(fArray[n3 + 1] < f2) || !(fArray[n3 + 2] > f) || !(fArray[n3 + 3] < f4) || !(fArray[n3 + 4] > f3)) continue;
            nArray[n2++] = i;
        }
        return n2;
    }

    private static boolean lllllll1II111IlII1(int n) {
        if (__avt == 23070) {
            return n == IlIII11IlI11l11l1 || n == lI1lll11llI1I1llIIIlI1I11Il;
        }
        throw new IllegalStateException();
    }

    static {
        __avt = l1111l1llIlllllllIllI1I.__aetherealVaultGate();
        lII11IllIII1ll1I1I1ll11lllI11 = lIIIIIll1I1I1I.II1Il11l111II11IIl.II1IIll1I11lIIl.ordinal();
        l1IIIll1llI11Ill11I1 = lIIIIIll1I1I1I.II1Il11l111II11IIl.I1l1I1ll.ordinal();
        IlIII11IlI11l11l1 = lIIIIIll1I1I1I.II1Il11l111II11IIl.Ill1I1I1Il.ordinal();
        lI1lll11llI1I1llIIIlI1I11Il = lIIIIIll1I1I1I.II1Il11l111II11IIl.I1II1Il11111l1I1.ordinal();
        IlIII1lI111II11lll = lIIIIIll1I1I1I.II1Il11l111II11IIl.llIIIIllll1I1lI1Illl1lI1Il.ordinal();
        lI1lIIIlllIlllllI1I1lII1lIIIII = lIIIIIll1I1I1I.II1Il11l111II11IIl.I1IIll11llIllIII1ll1llllI1.ordinal();
        ll1III1llIlIllll1lll1I1111l1 = new float[]{0.0f, 0.0f, -0.0625f, 0.0625f, 0.0f, 0.0f};
        I1111I1111l1lI1I1l1 = new float[]{0.25f, 0.25f, 0.125f, 0.125f, 0.125f, 0.125f};
        llIlI1IllI111lll = new float[]{0.25f, 0.125f, 0.125f, 0.125f, 0.125f, 0.125f};
        IIIlII1ll1 = new float[]{-0.5f, 0.0f, -0.125f, -0.125f, 0.0f, 0.0f};
        l1llIIlI1Il11lIl = new float[]{0.0f, 0.75f, 0.625f, 0.625f, 0.75f, 0.75f};
        I11II1ll11I1IIlIlll1111II1l1I1 = new float[]{0.0f, 0.0f, -0.03125f, 0.03125f, 0.0f, 0.0f};
        I11IIIll1lI1lII11Il1II1111 = new float[0];
        l111I1l11lllIII11lI1 = new LinkedHashMap<l1IIl11lI, I1lIIII1III1lIlIl1l[]>(64, 0.75f, true){
            private static final int __avt = 23070;

            private static int __aetherealVaultGate() {
                return 23070;
            }

            @Override
            protected boolean removeEldestEntry(Map.Entry<l1IIl11lI, I1lIIII1III1lIlIl1l[]> entry) {
                if (__avt == 23070) {
                    return this.size() > 512;
                }
                throw new IllegalStateException();
            }
        };
        llIlII1I1llI1llll1I1111ll = new Object();
        ll1I1l1111I1IlIlII1I11I1I111Il = new Object();
    }

    private static float[] II1Il11l111II11IIl(lIIIIIll1I1I1I lIIIIIll1I1I1I2, lIIIIIll1I1I1I lIIIIIll1I1I1I3, int n, int n2, float f, float f2) {
        IllI1l1l1 illI1l1l1 = new IllI1l1l1(lIIIIIll1I1I1I2, n, n2, f, f2);
        float[] fArray = lIIIIIll1I1I1I3.II1lllII1I1.get(illI1l1l1);
        if (fArray != null) {
            return fArray == I11IIIll1lI1lII11Il1II1111 ? null : fArray;
        }
        float[] fArray2 = l1111l1llIlllllllIllI1I.ItemFilter(n, n2);
        int n3 = n2 == 1 ? 0 : 1;
        int n4 = n2 == 2 ? 0 : 2;
        float f5 = n2 == 0 ? ll1III1llIlIllll1lll1I1111l1[n] : 0.0f;
        float f6 = l1111l1llIlllllllIllI1I.Illll1l1l1Il(n, n2);
        float[] fArray3 = new float[Math.max(0, lIIIIIll1I1I1I3.Il11lIIlI111Il(n) - lIIIIIll1I1I1I3.lI1lIIlIIll1(n)) * 5];
        float[] fArray4 = new float[Math.max(0, lIIIIIll1I1I1I2.Il11lIIlI111Il(n) - lIIIIIll1I1I1I2.lI1lIIlIIll1(n)) * 5];
        int n5 = l1111l1llIlllllllIllI1I.II1Il11l111II11IIl(lIIIIIll1I1I1I3, n, n2, f, f5, n3, n4, false, fArray3);
        int n6 = l1111l1llIlllllllIllI1I.II1Il11l111II11IIl(lIIIIIll1I1I1I2, n, n2, f, f5, n3, n4, true, fArray4);
        l1lll11l1l l1lll11l1l2 = new l1lll11l1l();
        if (n6 > 0) {
            l1111l1llIlllllllIllI1I.II1Il11l111II11IIl(fArray3, n5, fArray4, n6, fArray2, (f3, f4) -> {
                if (f3 >= f6 && f4 >= f6 && f4 <= f3 * f2) {
                    l1lll11l1l2.l1I1lI1I11(f3, f4);
                }
            });
        }
        float[] fArray5 = l1lll11l1l2.IlIlllIl11ll1lI11l1IlI1lllI111();
        lIIIIIll1I1I1I3.II1lllII1I1.put(illI1l1l1, fArray5);
        return fArray5 == I11IIIll1lI1lII11Il1II1111 ? null : fArray5;
    }

    private static void II1Il11l111II11IIl(PlayerEntityRenderState playerEntityRenderState, float[] fArray) {
        boolean bl = ArmorFeatureRenderer.hasModel(playerEntityRenderState.equippedHeadStack, EquipmentSlot.HEAD);
        boolean bl2 = ArmorFeatureRenderer.hasModel(playerEntityRenderState.equippedChestStack, EquipmentSlot.CHEST) && !playerEntityRenderState.equippedChestStack.contains(DataComponentTypes.GLIDER);
        boolean bl3 = ArmorFeatureRenderer.hasModel(playerEntityRenderState.equippedLegsStack, EquipmentSlot.LEGS);
        boolean bl4 = ArmorFeatureRenderer.hasModel(playerEntityRenderState.equippedFeetStack, EquipmentSlot.FEET);
        float f = fArray[l1111l1llIlllllllIllI1I.lII11IllIII1ll1I1I1ll11lllI11] = bl ? 0.0625f : 0.0f;
        fArray[l1111l1llIlllllllIllI1I.l1IIIll1llI11Ill11I1] = bl2 ? 0.0625f : (bl3 ? 0.03125f : 0.0f);
        fArray[l1111l1llIlllllllIllI1I.IlIII11IlI11l11l1] = bl2 ? 0.0625f : 0.0f;
        fArray[l1111l1llIlllllllIllI1I.lI1lll11llI1I1llIIIlI1I11Il] = fArray[IlIII11IlI11l11l1];
        fArray[l1111l1llIlllllllIllI1I.IlIII1lI111II11lll] = bl4 ? 0.05625f : (bl3 ? 0.025f : 0.0f);
        fArray[l1111l1llIlllllllIllI1I.lI1lIIIlllIlllllI1I1lII1lIIIII] = fArray[IlIII1lI111II11lll];
    }

    private static int II1Il11l111II11IIl(lIIIIIll1I1I1I lIIIIIll1I1I1I2, int n, int n2, float f, float f2, int n3, int n4, boolean bl, float[] fArray) {
        float[] fArray2 = l1111l1llIlllllllIllI1I.II1Il11l111II11IIl(lIIIIIll1I1I1I2, llIlII1I1llI1llll1I1111ll);
        float[] fArray3 = l1111l1llIlllllllIllI1I.II1Il11l111II11IIl(lIIIIIll1I1I1I2, ll1I1l1111I1IlIlII1I11I1I111Il);
        boolean bl2 = bl && l1111l1llIlllllllIllI1I.l1I1IlllIlI(lIIIIIll1I1I1I2, n);
        int n5 = 0;
        int n6 = lIIIIIll1I1I1I2.Il11lIIlI111Il(n);
        for (int i = lIIIIIll1I1I1I2.lI1lIIlIIll1(n); i < n6; ++i) {
            int n7;
            int n8 = lIIIIIll1I1I1I2.Ill1II1lI11IIl1lIl[i];
            if (lIIIIIll1I1I1I2.lII1lI1l1I1I1IIIl111lI1lII1ll1[n8] != n || (lIIIIIll1I1I1I2.IlII11Il1l11IlI111IlII1I1I[i] & 4) != 0 || bl2 && lIIIIIll1I1I1I2.IIlll1l1I1I1lIlI[n8] >= 0 || fArray3[i * 3 + n2] * f < 0.9f) continue;
            float f3 = 0.0f;
            float f4 = Float.MAX_VALUE;
            float f5 = -3.4028235E38f;
            float f6 = Float.MAX_VALUE;
            float f7 = -3.4028235E38f;
            for (n7 = 0; n7 < 4; ++n7) {
                int n9 = i * 12 + n7 * 3;
                f3 += fArray2[n9 + n2];
                float f8 = fArray2[n9 + n3];
                float f9 = fArray2[n9 + n4];
                f4 = Math.min(f4, f8);
                f5 = Math.max(f5, f8);
                f6 = Math.min(f6, f9);
                f7 = Math.max(f7, f9);
            }
            n7 = n5++ * 5;
            fArray[n7] = f * (f3 / 4.0f - f2);
            fArray[n7 + 1] = f4;
            fArray[n7 + 2] = f5;
            fArray[n7 + 3] = f6;
            fArray[n7 + 4] = f7;
        }
        return n5;
    }

    public static l1I1IlllIlI II1Il11l111II11IIl(WardrobeManager iI1lllIl1lll, List<WardrobeItem> list, WardrobeItem lIll1l1llIII1ll11ll1I11ll2, boolean bl, int n, boolean bl2) {
        l1I1IlllIlI l1I1IlllIlI2 = l1I1IlllIlI.II1Il11l111II11IIl(iI1lllIl1lll, list, lIll1l1llIII1ll11ll1I11ll2, bl);
        if (lIll1l1llIII1ll11ll1I11ll2 == null && bl2 && l1111l1llIlllllllIllI1I.lllllll1II111IlII1(n)) {
            boolean bl3 = false;
            for (lIIIIIll1I1I1I lIIIIIll1I1I1I2 : l1I1IlllIlI2.I1IlI11I1I1lll1lI11I1llIIlII) {
                bl3 |= (lIIIIIll1I1I1I2.IlIl1lIl11Il1II1lI1ll1 & 4) != 0;
            }
            l1I1IlllIlI2.I1IIlIl1lI11II1lIl1l11[n] = bl3 ? 0.0f : 0.015625f;
        }
        l1I1IlllIlI2.I1lI11l1I1II();
        return l1I1IlllIlI2;
    }

    private l1111l1llIlllllllIllI1I() {
    }

    private static int __aetherealVaultGate() {
        return 23070;
    }

    public static int l1lll11l1l(WardrobeSlot llI11l1l112) {
        if (__avt == 23070) {
            return switch (llI11l1l112) {
                case WardrobeSlot.I1l111llll -> 0;
                case WardrobeSlot.I1l1lIIlIl11lll11l1lll -> 1;
                case WardrobeSlot.lllllII11IIlIlll1ll1I111l1I -> 2;
                case WardrobeSlot.IlIll1l11l111lI1 -> 3;
                case WardrobeSlot.IlIl111lll1IIIIlll1llll, WardrobeSlot.l1I11IlIl1l11llII1II11ll11 -> 4;
                case WardrobeSlot.lII1II11lIIIlI11llIll1l111Ill1, WardrobeSlot.llIlllI1l1 -> 5;
                default -> -1;
            };
        }
        throw new IllegalStateException();
    }

    static float II1Il11l111II11IIl(lIIIIIll1I1I1I lIIIIIll1I1I1I2, int n, int n2, float f) {
        float[] fArray;
        lIIl11l111lIIl1ll lIIl11l111lIIl1ll2 = new lIIl11l111lIIl1ll(n, n2, f);
        float[] fArray2 = lIIIIIll1I1I1I2.II1lllII1I1.get(lIIl11l111lIIl1ll2);
        if (fArray2 != null) {
            return fArray2 == I11IIIll1lI1lII11Il1II1111 ? Float.NaN : fArray2[0];
        }
        float[] fArray3 = l1111l1llIlllllllIllI1I.ItemFilter(n, n2);
        int n3 = n2 == 1 ? 0 : 1;
        int n4 = n2 == 2 ? 0 : 2;
        float f4 = n2 == 0 ? ll1III1llIlIllll1lll1I1111l1[n] : 0.0f;
        float f5 = l1111l1llIlllllllIllI1I.Illll1l1l1Il(n, n2);
        float[] fArray4 = new float[Math.max(0, lIIIIIll1I1I1I2.Il11lIIlI111Il(n) - lIIIIIll1I1I1I2.lI1lIIlIIll1(n)) * 5];
        int n5 = l1111l1llIlllllllIllI1I.II1Il11l111II11IIl(lIIIIIll1I1I1I2, n, n2, f, f4, n3, n4, false, fArray4);
        float[] fArray5 = new float[]{Float.MAX_VALUE};
        l1111l1llIlllllllIllI1I.II1Il11l111II11IIl(fArray4, n5, fArray4, 0, fArray3, (f2, f3) -> {
            if (f2 >= f5 && f2 < fArray5[0]) {
                fArray[0] = f2;
            }
        });
        if (fArray5[0] < Float.MAX_VALUE) {
            float[] fArray6 = new float[1];
            fArray = fArray6;
            fArray6[0] = fArray5[0];
        } else {
            fArray = I11IIIll1lI1lII11Il1II1111;
        }
        float[] fArray7 = fArray;
        lIIIIIll1I1I1I2.II1lllII1I1.put(lIIl11l111lIIl1ll2, fArray7);
        return fArray7 == I11IIIll1lI1lII11Il1II1111 ? Float.NaN : fArray5[0];
    }

    private static float Illll1l1l1Il(int n, int n2) {
        float f = n2 == 0 ? I1111I1111l1lI1I1l1[n] : (n2 == 2 ? llIlI1IllI111lll[n] : -IIIlII1ll1[n]);
        return f * 0.85f;
    }

    private static int II1Il11l111II11IIl(float[] fArray, float f, float f2, int n, float[] fArray2, int[] nArray, int n2, float[] fArray3, int[] nArray2, int n3) {
        int n4;
        int n5 = 0;
        fArray[n5++] = f;
        fArray[n5++] = f2;
        for (n4 = 0; n4 < n2; ++n4) {
            n5 = l1111l1llIlllllllIllI1I.II1Il11l111II11IIl(fArray, n5, f, f2, fArray2[nArray[n4] * 5 + n]);
            n5 = l1111l1llIlllllllIllI1I.II1Il11l111II11IIl(fArray, n5, f, f2, fArray2[nArray[n4] * 5 + n + 1]);
        }
        for (n4 = 0; n4 < n3; ++n4) {
            n5 = l1111l1llIlllllllIllI1I.II1Il11l111II11IIl(fArray, n5, f, f2, fArray3[nArray2[n4] * 5 + n]);
            n5 = l1111l1llIlllllllIllI1I.II1Il11l111II11IIl(fArray, n5, f, f2, fArray3[nArray2[n4] * 5 + n + 1]);
        }
        Arrays.sort(fArray, 0, n5);
        n4 = 1;
        for (int i = 1; i < n5; ++i) {
            if (!(fArray[i] - fArray[n4 - 1] > 1.0E-6f)) continue;
            fArray[n4++] = fArray[i];
        }
        return n4;
    }

    private static boolean l1I1IlllIlI(lIIIIIll1I1I1I lIIIIIll1I1I1I2, int n) {
        for (int i = 0; i < lIIIIIll1I1I1I2.llllIII11IIl1ll1llI1lII1I(); ++i) {
            if (lIIIIIll1I1I1I2.IIlll1l1I1I1lIlI[i] >= 0 || lIIIIIll1I1I1I2.Il1IIl1IIIll1lIl11IlIIll1l11I1[i] != n) continue;
            return true;
        }
        return false;
    }

    public static final class l1I1IlllIlI {
        private final WardrobeItem[] lIlIIIIl1I1I1I1II1III;
        private final lIIIIIll1I1I1I[] I1IlI11I1I1lll1lI11I1llIIlII;
        private final int[] lIlIl1I1lIIII1llllll1l1I1lI;
        private final boolean I1IIllIl1lIlI1IllII1;
        private final float[] I1III1ll11 = new float[6];
        private final float[] I1IIlIl1lI11II1lIl1l11 = new float[6];
        private I1lIIII1III1lIlIl1l[] IIl111II1;
        private static final int __avt = 23070;

        l1I1IlllIlI(List<WardrobeItem> list, List<lIIIIIll1I1I1I> list2, boolean bl) {
            int n = list.size();
            this.lIlIIIIl1I1I1I1II1III = list.toArray(new WardrobeItem[0]);
            this.I1IlI11I1I1lll1lI11I1llIIlII = list2.toArray(new lIIIIIll1I1I1I[0]);
            this.lIlIl1I1lIIII1llllll1l1I1lI = new int[n];
            boolean bl2 = false;
            for (int i = 0; i < n; ++i) {
                this.lIlIl1I1lIIII1llllll1l1I1lI[i] = l1111l1llIlllllllIllI1I.l1lll11l1l(this.lIlIIIIl1I1I1I1II1III[i].I11I1I1l1());
                bl2 |= this.lIlIIIIl1I1I1I1II1III[i].I11I1I1l1() == WardrobeSlot.I1l111llll;
            }
            this.I1IIllIl1lIlI1IllII1 = bl && !bl2;
            this.IIl111II1 = new I1lIIII1III1lIlIl1l[n * 6];
        }

        private static float[] lIIl11l111lIIl1ll(float[] fArray, int n3) {
            int n4 = n3 / 2;
            Integer[] integerArray = new Integer[n4];
            for (int i = 0; i < n4; ++i) {
                integerArray[i] = i;
            }
            Arrays.sort(integerArray, (n, n2) -> {
                int n3 = Float.compare(fArray[n * 2], fArray[n2 * 2]);
                return n3 != 0 ? n3 : Float.compare(fArray[n2 * 2 + 1], fArray[n * 2 + 1]);
            });
            float[] fArray2 = new float[n3];
            int n5 = 0;
            float f = -3.4028235E38f;
            Integer[] integerArray2 = integerArray;
            int n6 = integerArray2.length;
            for (int i = 0; i < n6; ++i) {
                int n7 = integerArray2[i];
                if (!(fArray[n7 * 2 + 1] > f)) continue;
                f = fArray[n7 * 2 + 1];
                fArray2[n5++] = fArray[n7 * 2];
                fArray2[n5++] = f;
            }
            return Arrays.copyOf(fArray2, n5);
        }

        public void II1Il11l111II11IIl(MatrixStack matrixStack, WardrobeItem lIll1l1llIII1ll11ll1I11ll2, int n) {
            this.II1Il11l111II11IIl(lIll1l1llIII1ll11ll1I11ll2, n).l1I1IlllIlI(matrixStack);
        }

        private I1lIIII1III1lIlIl1l IlIlII1l1lI1I1l1III1llllI1111(int n, int n2) {
            if (n2 < 0 || n2 >= 6) {
                return I1lIIII1III1lIlIl1l.lIII1ll1IllIII;
            }
            int n3 = n * 6 + n2;
            I1lIIII1III1lIlIl1l i1lIIII1III1lIlIl1l = this.IIl111II1[n3];
            if (i1lIIII1III1lIlIl1l == null) {
                this.IIl111II1[n3] = i1lIIII1III1lIlIl1l = this.lIlIIIIl1I1I1I1II1III[n].I11I1I1l1() == WardrobeSlot.I1l111llll ? I1lIIII1III1lIlIl1l.lIII1ll1IllIII : this.NbtItemFilter(n, n2);
            }
            return i1lIIII1III1lIlIl1l;
        }

        public I1lIIII1III1lIlIl1l II1Il11l111II11IIl(WardrobeItem lIll1l1llIII1ll11ll1I11ll2, int n) {
            for (int i = 0; i < this.lIlIIIIl1I1I1I1II1III.length; ++i) {
                if (this.lIlIIIIl1I1I1I1II1III[i] != lIll1l1llIII1ll11ll1I11ll2) continue;
                return this.IlIlII1l1lI1I1l1III1llllI1111(i, n);
            }
            return I1lIIII1III1lIlIl1l.lIII1ll1IllIII;
        }

        private static l1I1IlllIlI II1Il11l111II11IIl(WardrobeManager iI1lllIl1lll, List<WardrobeItem> list, WardrobeItem lIll1l1llIII1ll11ll1I11ll2, boolean bl) {
            if (__avt == 23070) {
                ArrayList<WardrobeItem> arrayList = new ArrayList<WardrobeItem>(list.size());
                ArrayList<lIIIIIll1I1I1I> arrayList2 = new ArrayList<lIIIIIll1I1I1I>(list.size());
                for (WardrobeItem lIll1l1llIII1ll11ll1I11ll3 : list) {
                    lIIIIIll1I1I1I lIIIIIll1I1I1I2;
                    if (l1111l1llIlllllllIllI1I.l1lll11l1l(lIll1l1llIII1ll11ll1I11ll3.I11I1I1l1()) < 0 || lIll1l1llIII1ll11ll1I11ll2 != null && lIll1l1llIII1ll11ll1I11ll3 != lIll1l1llIII1ll11ll1I11ll2 && lIll1l1llIII1ll11ll1I11ll3.I1I11lIIlIlII() != lI1lIl1I111II1l1II.lI1Il1l1Ill1l11 || (lIIIIIll1I1I1I2 = iI1lllIl1lll.lll11lI1I1I().lIIl11l111lIIl1ll(lIll1l1llIII1ll11ll1I11ll3)) == null) continue;
                    arrayList.add(lIll1l1llIII1ll11ll1I11ll3);
                    arrayList2.add(lIIIIIll1I1I1I2);
                }
                return new l1I1IlllIlI(arrayList, arrayList2, bl);
            }
            throw new IllegalStateException();
        }

        private void I1lI11l1I1II() {
            if (__avt == 23070) {
                l1IIl11lI l1IIl11lI2 = new l1IIl11lI(this);
                I1lIIII1III1lIlIl1l[] i1lIIII1III1lIlIl1lArray = l111I1l11lllIII11lI1.get(l1IIl11lI2);
                if (i1lIIII1III1lIlIl1lArray == null) {
                    l111I1l11lllIII11lI1.put(l1IIl11lI2, this.IIl111II1);
                } else {
                    this.IIl111II1 = i1lIIII1III1lIlIl1lArray;
                }
                return;
            }
            throw new IllegalStateException();
        }

        private I1lIIII1III1lIlIl1l NbtItemFilter(int n, int n2) {
            float f;
            boolean bl = this.I1IIllIl1lIlI1IllII1 && l1111l1llIlllllllIllI1I.lllllll1II111IlII1(n2) && this.I1III1ll11[n2] <= 0.0f;
            float f2 = bl ? 0.09375f : I1111I1111l1lI1I1l1[n2];
            float f3 = bl ? I11II1ll11I1IIlIlll1111II1l1I1[n2] : ll1III1llIlIllll1lll1I1111l1[n2];
            float[] fArray = this.II1Il11l111II11IIl(n, n2, 0, f2, f2 / I1111I1111l1lI1I1l1[n2]);
            float[] fArray2 = this.II1Il11l111II11IIl(n, n2, 2, llIlI1IllI111lll[n2], 1.0f);
            float f4 = f = n2 == lII11IllIII1ll1I1I1ll11lllI11 ? this.II1Il11l111II11IIl(n, n2, 1, -IIIlII1ll1[lII11IllIII1ll1I1I1ll11lllI11], 1.0f)[0] : 1.0f;
            if (fArray[0] == 1.0f && fArray[1] == 0.0f && fArray2[0] == 1.0f && fArray2[1] == 0.0f && f == 1.0f && f3 == ll1III1llIlIllll1lll1I1111l1[n2]) {
                return I1lIIII1III1lIlIl1l.lIII1ll1IllIII;
            }
            return new I1lIIII1III1lIlIl1l(ll1III1llIlIllll1lll1I1111l1[n2], f3, fArray[0], fArray[1], f, fArray2[0], fArray2[1]);
        }

        private float[] II1Il11l111II11IIl(int n, int n2, int n3, float f, float f2) {
            int n4;
            float f3;
            lIIIIIll1I1I1I lIIIIIll1I1I1I2 = this.I1IlI11I1I1lll1lI11I1llIIlII[n];
            boolean bl = this.lIlIIIIl1I1I1I1II1III[n].I1I11lIIlIlII() == lI1lIl1I111II1l1II.lI1Il1l1Ill1l11;
            float[][] fArrayArray = new float[2][];
            int[] nArray = new int[2];
            for (int i = 0; i < 2; ++i) {
                float f4;
                float f5 = n3 == 1 ? -1.0f : (f3 = i == 0 ? -1.0f : 1.0f);
                if (n3 == 1 && i == 1) break;
                float f6 = l1111l1llIlllllllIllI1I.II1Il11l111II11IIl(lIIIIIll1I1I1I2, n2, n3, f3);
                if (Float.isNaN(f6)) continue;
                float f7 = f + this.I1IIlIl1lI11II1lIl1l11[n2];
                if (bl) {
                    f4 = l1111l1llIlllllllIllI1I.lllllll1II111IlII1(n2) ? f7 + 0.00625f : Math.max(f6 * f2, f7 + 0.00625f);
                } else {
                    f4 = f6 * f2;
                    if (this.I1IIlIl1lI11II1lIl1l11[n2] > 0.0f) {
                        f4 = Math.max(f4, Math.min(f7 + 0.0125f, f6 * f2 * 1.25f));
                    }
                }
                if (this.I1III1ll11[n2] > 0.0f) {
                    f4 = Math.max(f4, Math.min(f + this.I1III1ll11[n2] + 0.0125f, f6 * f2 * 1.9f));
                }
                float[] fArray = new float[8];
                n4 = 0;
                fArray[n4++] = f6;
                fArray[n4++] = f4;
                float f8 = bl || this.lIlIl1I1lIIII1llllll1l1I1lI[n] >= l1111l1llIlllllllIllI1I.l1lll11l1l(WardrobeSlot.l1I11IlIl1l11llII1II11ll11) ? 1.9f : 1.15f;
                for (int j = 0; j < this.lIlIIIIl1I1I1I1II1III.length; ++j) {
                    float f9;
                    float f10;
                    float[] fArray2;
                    if (j == n || this.lIlIl1I1lIIII1llllll1l1I1lI[j] >= this.lIlIl1I1lIIII1llllll1l1I1lI[n] || !this.I1IlI11I1I1lll1lI11I1llIIlII[j].ll1lII1l1I1IlIl1II1(n2) || (fArray2 = l1111l1llIlllllllIllI1I.II1Il11l111II11IIl(this.I1IlI11I1I1lll1lI11I1llIIlII[j], lIIIIIll1I1I1I2, n2, n3, f3, bl ? 1.6f : 1.35f)) == null) continue;
                    I1lIIII1III1lIlIl1l i1lIIII1III1lIlIl1l = this.IlIlII1l1lI1I1l1III1llllI1111(j, n2);
                    float f11 = n3 == 0 ? i1lIIII1III1lIlIl1l.IIIIII11l1IIl1l11lI1l1ll() : (f10 = n3 == 1 ? i1lIIII1III1lIlIl1l.I11Il11Il11Il1ll1ll1() : i1lIIII1III1lIlIl1l.lI1I1lIl1llIIIII());
                    float f12 = n3 == 0 ? i1lIIII1III1lIlIl1l.l1Il1I111I11l11() : (f9 = n3 == 1 ? 0.0f : i1lIIII1III1lIlIl1l.lI111lll11I11II());
                    if (n4 + fArray2.length > fArray.length) {
                        fArray = Arrays.copyOf(fArray, Math.max(fArray.length * 2, n4 + fArray2.length));
                    }
                    for (int k = 0; k < fArray2.length; k += 2) {
                        float f13 = f10 * fArray2[k + 1] + f3 * f9 + 0.0125f;
                        float f14 = fArray2[k];
                        if (!(f13 <= f14 * f2 * f8)) continue;
                        fArray[n4++] = f14;
                        fArray[n4++] = f13;
                    }
                }
                fArrayArray[i] = l1I1IlllIlI.lIIl11l111lIIl1ll(fArray, n4);
                nArray[i] = fArrayArray[i].length;
            }
            float f15 = 0.0f;
            f3 = 0.0f;
            if (fArrayArray[0] != null && fArrayArray[1] != null) {
                float[] fArray = fArrayArray[0];
                float[] fArray3 = fArrayArray[1];
                for (int i = 0; i < nArray[0]; i += 2) {
                    for (int j = 0; j < nArray[1]; j += 2) {
                        f15 = Math.max(f15, (fArray[i + 1] + fArray3[j + 1]) / (fArray[i] + fArray3[j]));
                    }
                }
                float f16 = -3.4028235E38f;
                float f17 = Float.MAX_VALUE;
                for (n4 = 0; n4 < nArray[1]; n4 += 2) {
                    f16 = Math.max(f16, fArray3[n4 + 1] - f15 * fArray3[n4]);
                }
                for (n4 = 0; n4 < nArray[0]; n4 += 2) {
                    f17 = Math.min(f17, f15 * fArray[n4] - fArray[n4 + 1]);
                }
                f3 = Math.max(f16, Math.min(f17, 0.0f));
            } else if (fArrayArray[0] != null || fArrayArray[1] != null) {
                int n5 = fArrayArray[0] != null ? 0 : 1;
                for (int i = 0; i < nArray[n5]; i += 2) {
                    f15 = Math.max(f15, fArrayArray[n5][i + 1] / fArrayArray[n5][i]);
                }
            } else {
                f15 = f2;
            }
            f15 = Math.max(0.5f, Math.min(2.5f, f15));
            f3 = Math.max(-0.1875f, Math.min(0.1875f, f3));
            if (Math.abs(f15 - 1.0f) < 0.005f) {
                f15 = 1.0f;
            }
            if (Math.abs(f3) < 3.125E-4f) {
                f3 = 0.0f;
            }
            return new float[]{f15, f3};
        }

        private static int __aetherealVaultGate() {
            return 23070;
        }
    }

    public static final class lIIl11l111lIIl1ll
    {
        private final int ll1l1IIl11I1IlIIl1lIIIIlIIlI1;
        private final int l11I1IllIIllIlI1I1I1IIIl1ll1;
        private final float I11Ill1llIIlI11I11111l;
        private static final int __avt = 23070;

        public int I1l1ll1I111IIl1lIl() {
            return this.ll1l1IIl11I1IlIIl1lIIIIlIIlI1;
        }

        private static int __aetherealVaultGate() {
            return 23070;
        }

        public int II1111lI1ll1lIll1lIlI1lII1() {
            return this.l11I1IllIIllIlI1I1I1IIIl1ll1;
        }

        public float II11IIl1Il1111lllI1() {
            return this.I11Ill1llIIlI11I11111l;
        }

        private lIIl11l111lIIl1ll(int n, int n2, float f) {
            this.ll1l1IIl11I1IlIIl1lIIIIlIIlI1 = n;
            this.l11I1IllIIllIlI1I1I1IIIl1ll1 = n2;
            this.I11Ill1llIIlI11I11111l = f;
        }
    }

    public static interface II1Il11l111II11IIl {
        public void accept(float var1, float var2);
    }

    public static final class IllI1l1l1
    {
        private final lIIIIIll1I1I1I lI1lIl1llIll;
        private final int l1l11Il1Il;
        private final int lI1IIl1IIllI;
        private final float IIIIlIll1lI11I1III1I1;
        private final float Il11llllIIIl1IIl;
        private static final int __avt = 23070;

        public lIIIIIll1I1I1I I11II1ll1I1lll1l() {
            return this.lI1lIl1llIll;
        }

        private static int __aetherealVaultGate() {
            return 23070;
        }

        private IllI1l1l1(lIIIIIll1I1I1I lIIIIIll1I1I1I2, int n, int n2, float f, float f2) {
            this.lI1lIl1llIll = lIIIIIll1I1I1I2;
            this.l1l11Il1Il = n;
            this.lI1IIl1IIllI = n2;
            this.IIIIlIll1lI11I1III1I1 = f;
            this.Il11llllIIIl1IIl = f2;
        }

        public int II1111lI1ll1lIll1lIlI1lII1() {
            return this.lI1IIl1IIllI;
        }

        public float II11IIl1Il1111lllI1() {
            return this.IIIIlIll1lI11I1III1I1;
        }

        public int I1l1ll1I111IIl1lIl() {
            return this.l1l11Il1Il;
        }

        public float II1IIIIl1Il1() {
            return this.Il11llllIIIl1IIl;
        }
    }

    public static final class l1lll11l1l {
        private float[] I1l1lI1l11lIl11l1llIIIlI = new float[64];
        private int size;
        private static final int __avt = 23070;

        void l1I1lI1I11(float f, float f2) {
            if (__avt == 23070) {
                if (this.size == this.I1l1lI1l11lIl11l1llIIIlI.length) {
                    this.I1l1lI1l11lIl11l1llIIIlI = Arrays.copyOf(this.I1l1lI1l11lIl11l1llIIIlI, this.size * 2);
                }
                this.I1l1lI1l11lIl11l1llIIIlI[this.size++] = f;
                this.I1l1lI1l11lIl11l1llIIIlI[this.size++] = f2;
                return;
            }
            throw new IllegalStateException();
        }

        private l1lll11l1l() {
        }

        float[] IlIlllIl11ll1lI11l1IlI1lllI111() {
            if (__avt == 23070) {
                if (this.size == 0) {
                    return I11IIIll1lI1lII11Il1II1111;
                }
                HashSet<Long> hashSet = new HashSet<Long>();
                float[] fArray = new float[this.size];
                int n = 0;
                for (int i = 0; i < this.size; i += 2) {
                    long tracers;
                    long l2 = Math.round(this.I1l1lI1l11lIl11l1llIIIlI[i] * 16.0f * 256.0f);
                    if (!hashSet.add(l2 << 32 | (tracers = (long)Math.round(this.I1l1lI1l11lIl11l1llIIIlI[i + 1] * 16.0f * 256.0f)) & 0xFFFFFFFFL)) continue;
                    fArray[n++] = this.I1l1lI1l11lIl11l1llIIIlI[i];
                    fArray[n++] = this.I1l1lI1l11lIl11l1llIIIlI[i + 1];
                }
                return Arrays.copyOf(fArray, n);
            }
            throw new IllegalStateException();
        }

        private static int __aetherealVaultGate() {
            return 23070;
        }
    }

    public static final class l1IIl11lI {
        private final lIIIIIll1I1I1I[] II1Il11II1lIl1lII1IlII1I1;
        private final WardrobeSlot[] III1IIIll1lll11II1llI11;
        private final boolean lIllI1l1l1I1Il1llI11ll1;
        private final float[] lll1III111;
        private final float[] I1Il1I1IIIlIlI1l1I1111l1IIlI;
        private final int II1II11IlIlll1I11lIll1lll;
        private static final int __avt = 23070;

        l1IIl11lI(l1I1IlllIlI l1I1IlllIlI2) {
            int n;
            this.II1Il11II1lIl1lII1IlII1I1 = l1I1IlllIlI2.I1IlI11I1I1lll1lI11I1llIIlII;
            this.III1IIIll1lll11II1llI11 = new WardrobeSlot[l1I1IlllIlI2.lIlIIIIl1I1I1I1II1III.length];
            for (n = 0; n < this.III1IIIll1lll11II1llI11.length; ++n) {
                this.III1IIIll1lll11II1llI11[n] = l1I1IlllIlI2.lIlIIIIl1I1I1I1II1III[n].I11I1I1l1();
            }
            this.lIllI1l1l1I1Il1llI11ll1 = l1I1IlllIlI2.I1IIllIl1lIlI1IllII1;
            this.lll1III111 = (float[])l1I1IlllIlI2.I1III1ll11.clone();
            this.I1Il1I1IIIlIlI1l1I1111l1IIlI = (float[])l1I1IlllIlI2.I1IIlIl1lI11II1lIl1l11.clone();
            n = Arrays.hashCode(this.II1Il11II1lIl1lII1IlII1I1);
            n = n * 31 + Arrays.hashCode((Object[])this.III1IIIll1lll11II1llI11);
            n = n * 31 + Boolean.hashCode(this.lIllI1l1l1I1Il1llI11ll1);
            n = n * 31 + Arrays.hashCode(this.lll1III111);
            this.II1II11IlIlll1I11lIll1lll = n * 31 + Arrays.hashCode(this.I1Il1I1IIIlIlI1l1I1111l1IIlI);
        }

        /*
         * Enabled force condition propagation
         * Lifted jumps to return sites
         */
        public boolean equals(Object object) {
            if (__avt != 23070) throw new IllegalStateException();
            if (!(object instanceof l1IIl11lI)) return false;
            l1IIl11lI l1IIl11lI2 = (l1IIl11lI)object;
            if (this.II1II11IlIlll1I11lIll1lll != l1IIl11lI2.II1II11IlIlll1I11lIll1lll) return false;
            if (this.lIllI1l1l1I1Il1llI11ll1 != l1IIl11lI2.lIllI1l1l1I1Il1llI11ll1) return false;
            if (!Arrays.equals(this.II1Il11II1lIl1lII1IlII1I1, l1IIl11lI2.II1Il11II1lIl1lII1IlII1I1)) return false;
            if (!Arrays.equals((Object[])this.III1IIIll1lll11II1llI11, (Object[])l1IIl11lI2.III1IIIll1lll11II1llI11)) return false;
            if (!Arrays.equals(this.lll1III111, l1IIl11lI2.lll1III111)) return false;
            if (!Arrays.equals(this.I1Il1I1IIIlIlI1l1I1111l1IIlI, l1IIl11lI2.I1Il1I1IIIlIlI1l1I1111l1IIlI)) return false;
            return true;
        }

        private static int __aetherealVaultGate() {
            return 23070;
        }

        public int hashCode() {
            if (__avt == 23070) {
                return this.II1II11IlIlll1I11lIll1lll;
            }
            throw new IllegalStateException();
        }
    }

    public static final class I1lIIII1III1lIlIl1l
    {
        private final float I1lIllIII1llII1lIlIl1Il1IIllI;
        private final float I1I1lllI11lIII;
        private final float Il1llllllllIlll1ll11IIlI111I;
        private final float III1I1Il1lIIII11lIIllIIlIII;
        private final float llllI1IllI11l;
        private final float l11llI1I111l111lll1;
        private final float ll1llIII1l1l1;
        static final I1lIIII1III1lIlIl1l lIII1ll1IllIII;
        private static final int __avt = 23070;

        public float lI1I1lll1Il1l1IIlIl1IlI111llI1() {
            return this.I1lIllIII1llII1lIlIl1Il1IIllI;
        }

        public float lI1I1lIl1llIIIII() {
            return this.l11llI1I111l111lll1;
        }

        static {
            __avt = I1lIIII1III1lIlIl1l.__aetherealVaultGate();
            lIII1ll1IllIII = new I1lIIII1III1lIlIl1l(0.0f, 0.0f, 1.0f, 0.0f, 1.0f, 1.0f, 0.0f);
        }

        public float I11Il11Il11Il1ll1ll1() {
            return this.llllI1IllI11l;
        }

        public float IIIIII11l1IIl1l11lI1l1ll() {
            return this.Il1llllllllIlll1ll11IIlI111I;
        }

        public float llI1II1Illl11l1I1IIIII1() {
            return this.I1I1lllI11lIII;
        }

        public float hashCode() {
            return 0.0f;
        }

        public I1lIIII1III1lIlIl1l(float f, float f2, float f3, float f4, float f5, float f6, float f7) {
            this.I1lIllIII1llII1lIlIl1Il1IIllI = f;
            this.I1I1lllI11lIII = f2;
            this.Il1llllllllIlll1ll11IIlI111I = f3;
            this.III1I1Il1lIIII11lIIllIIlIII = f4;
            this.llllI1IllI11l = f5;
            this.l11llI1I111l111lll1 = f6;
            this.ll1llIII1l1l1 = f7;
        }

        public float lI111lll11I11II() {
            return this.ll1llIII1l1l1;
        }

        private static int __aetherealVaultGate() {
            return 23070;
        }

        public float l1Il1I111I11l11() {
            return this.III1I1Il1lIIII11lIIllIIlIII;
        }

        public void l1I1IlllIlI(MatrixStack matrixStack) {
            if (__avt == 23070) {
                if (this == lIII1ll1IllIII) {
                    return;
                }
                matrixStack.translate(this.I1I1lllI11lIII + this.III1I1Il1lIIII11lIIllIIlIII, 0.0f, this.ll1llIII1l1l1);
                matrixStack.scale(this.Il1llllllllIlll1ll11IIlI111I, this.llllI1IllI11l, this.l11llI1I111l111lll1);
                matrixStack.translate(-this.I1lIllIII1llII1lIlIl1Il1IIllI, 0.0f, 0.0f);
                return;
            }
            throw new IllegalStateException();
        }
    }
}

