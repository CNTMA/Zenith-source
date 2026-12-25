// 
// Decompiled by Procyon v0.6.0
// 

package org.zenith.client.screens.esp;

import net.minecraft.client.util.math.MatrixStack;
import org.zenith.lIl1lllI1IlIl11lI1llllIll;
import org.zenith.l1I11Il1lllI;
import org.zenith.client.modules.impl.render.WorldWeather;
import net.minecraft.util.Identifier;
import org.zenith.utility.render.display.base.Animation;
import java.util.Arrays;
import org.zenith.IllIlII1l1IIII11lllll1III1;
import net.minecraft.util.math.BlockPos;
import org.zenith.l1111IIIII1l;
import org.zenith.client.modules.impl.render.WorldSeasons;
import org.zenith.IIIlI1lI11l1111IlIl11;
import org.zenith.JumpCircleRenderer;
import org.zenith.III1l1lIl1lI1Il11l1;
import project.weye.metadata.Allow2Generation;

@Allow2Generation(level = Allow2Generation.GenerationLevel.FAST)
final class SeasonPreview
{
    private static final int BASE_FOLIAGE = 4764952;
    private static final int BASE_GRASS = 7979098;
    private static final int BASE_BIRCH = 8431445;
    private static final int BASE_SPRUCE = 6396257;
    private static final int DIRT = 9068091;
    private static final int STONE = 8158592;
    private static final int OAK_BARK = 6967344;
    private static final int BIRCH_BARK = 14473418;
    private static final int BIRCH_MARK = 3025446;
    private static final int SPRUCE_BARK = 4074265;
    private static final int SNOW = 15988731;
    private static final int STEM = 4160043;
    private static final int[] FLOWERS;
    private static final float SHADE_Z = 0.8f;
    private static final float SHADE_X = 0.62f;
    private static final float SHADE_FOOT = 0.88f;
    private static final float TILT = 24.0f;
    private static final float BASE_YAW = 34.0f;
    private static final float FADE_SECONDS = 0.6f;
    private static final float SNOW_HEIGHT = 0.14f;
    private static final float NIGHT_SKY_LIGHT = 0.35f;
    private static final III1l1lIl1lI1Il11l1[] SEASONS;
    private static final int X0 = -5;
    private static final int Y0 = -7;
    private static final int Z0 = -5;
    private static final int NX = 11;
    private static final int NY = 18;
    private static final int NZ = 11;
    private static final byte AIR = 0;
    private static final byte GRASS = 1;
    private static final byte DIRT_BLOCK = 2;
    private static final byte STONE_BLOCK = 3;
    private static final byte OAK_LOG = 4;
    private static final byte BIRCH_LOG = 5;
    private static final byte SPRUCE_LOG = 6;
    private static final byte OAK_LEAVES = 7;
    private static final byte BIRCH_LEAVES = 8;
    private static final byte SPRUCE_LEAVES = 9;
    private static final byte BUSH_LEAVES = 10;
    private static final int UP = 0;
    private static final int EAST = 1;
    private static final int WEST = 2;
    private static final int SOUTH = 3;
    private static final int NORTH = 4;
    private static final int[] DIR_X;
    private static final int[] DIR_Z;
    private static final byte[] VOXELS;
    private static final float[] JITTER;
    private static final float[] SPECKLE;
    private static final float[] GROUND;
    private static int[] occupied;
    private static byte[] occX;
    private static byte[] occY;
    private static byte[] occZ;
    private static int[] faceVoxel;
    private static byte[] faceDir;
    private static byte[] faceSkirt;
    private static int faceCount;
    private static final float[][] CROWNS;
    private static final double[][] ANCHOR;
    private static final int CARPET = 84;
    private static final float[] carpetX;
    private static final float[] carpetY;
    private static final float[] carpetZ;
    private static final float[] carpetAngle;
    private static final float[] carpetSize;
    private static final int[] carpetColor;
    private static int carpetCount;
    private static final int FLOWER_COUNT = 16;
    private static final float[] flowerX;
    private static final float[] flowerY;
    private static final float[] flowerZ;
    private static final float[] flowerHeight;
    private static final int[] flowerColor;
    private static int flowerCount;
    private static final long SEED = 104062931554574L;
    private final JumpCircleRenderer batch;
    private final int[] colors;
    private final float[] weights;
    private boolean primed;
    private long lastNanos;
    private double clock;
    private float lightR;
    private float lightG;
    private float lightB;
    private float saturation;
    private float mixR;
    private float mixG;
    private float mixB;
    private int alphaByte;
    private boolean foliageOn;
    private float wetLevel;
    private static final String[] SEASON_KEYS;
    private static final int __avt = 23070;
    
    private static int mix(final int n, final int n2, final float value) {
        final float clamp = Math.clamp(value, 0.0f, 1.0f);
        return (int)((n >>> 24 & 0xFF) + ((n2 >>> 24 & 0xFF) - (n >>> 24 & 0xFF)) * clamp) << 24 | (int)((n >> 16 & 0xFF) + ((n2 >> 16 & 0xFF) - (n >> 16 & 0xFF)) * clamp) << 16 | (int)((n >> 8 & 0xFF) + ((n2 >> 8 & 0xFF) - (n >> 8 & 0xFF)) * clamp) << 8 | (int)((n & 0xFF) + ((n2 & 0xFF) - (n & 0xFF)) * clamp);
    }
    
    private void leaves(final int n, final float n2, final float n3, final float n4) {
        for (int i = 0; i < n; ++i) {
            final float n5 = 4.8f + 2.4f * JumpCircleRenderer.II1Il11l111II11IIl(104062931554574L, i, 0);
            final double a = this.clock / n5 + JumpCircleRenderer.II1Il11l111II11IIl(104062931554574L, i, 1);
            final long n6 = (long)Math.floor(a);
            final float a2 = (float)(a - n6);
            final long n7 = 0x5EA50A11D10EL ^ n6 * 7146057691288625177L ^ i * -7046029254386353131L;
            final float[] array = SeasonPreview.CROWNS[(int)(JumpCircleRenderer.II1Il11l111II11IIl(n7, i, 2) * SeasonPreview.CROWNS.length) % SeasonPreview.CROWNS.length];
            final double n8 = JumpCircleRenderer.II1Il11l111II11IIl(n7, i, 3) * 3.141592653589793 * 2.0;
            final double n9 = array[4] * (0.55 + 0.5 * JumpCircleRenderer.II1Il11l111II11IIl(n7, i, 4));
            final double n10 = array[0] + Math.cos(n8) * n9;
            final double n11 = array[1] + Math.sin(n8) * n9;
            final double n12 = array[2] - 0.2 + JumpCircleRenderer.II1Il11l111II11IIl(n7, i, 5) * 0.9;
            final float b = 0.82f;
            final float n13 = Math.min(a2, b) * n5;
            final float ground = groundAt(n10 + n3 * b * n5, n11 + n4 * b * n5);
            final double n14 = Float.isNaN(ground) ? -9.0 : (ground + 0.04);
            final float min = Math.min(1.0f, a2 / b);
            final float n15 = JumpCircleRenderer.II1Il11l111II11IIl(n7, i, 6) * 6.28f;
            final float n16 = (float)Math.sin(n13 * 1.9f + n15) * 0.35f * (1.0f - min);
            final double n17 = n10 + n3 * n13 + n16;
            final double n18 = n11 + n4 * n13 + n16 * 0.4;
            final double n19 = n12 + (n14 - n12) * (min * (0.65 + 0.35 * min));
            final float n20 = n13 * (2.0f + 1.6f * JumpCircleRenderer.II1Il11l111II11IIl(n7, i, 7)) + n15;
            final float n21 = 0.55f + 0.45f * Math.abs((float)Math.cos(n20 * 0.7f));
            this.batch.II1Il11l111II11IIl(n17, n19, n18, (0.14f + 0.06f * JumpCircleRenderer.II1Il11l111II11IIl(n7, i, 8)) * (0.7f + 0.3f * n21), n20, withAlpha(this.grade(IIIlI1lI11l1111IlIl11.II1Il11l111II11IIl(III1l1lIl1lI1Il11l1.aag, n10, n11, n7), n21), n2 * fadeInOut(a2, 0.06f, 0.88f)));
        }
    }
    
    private void blendTowards(final III1l1lIl1lI1Il11l1 iii1l1lIl1lI1Il11l1, final float n) {
        final int ordinal = iii1l1lIl1lI1Il11l1.ordinal();
        if (!this.primed) {
            for (int i = 0; i < this.weights.length; ++i) {
                this.weights[i] = ((i == ordinal) ? 1.0f : 0.0f);
            }
            this.primed = true;
            return;
        }
        final float n2 = n / 0.6f;
        float n3 = 0.0f;
        for (int j = 0; j < this.weights.length; ++j) {
            this.weights[j] = ((j == ordinal) ? Math.min(1.0f, this.weights[j] + n2) : Math.max(0.0f, this.weights[j] - n2));
            n3 += this.weights[j];
        }
        if (n3 > 1.0E-4f) {
            for (int k = 0; k < this.weights.length; ++k) {
                final float[] weights = this.weights;
                final int n4 = k;
                weights[n4] /= n3;
            }
        }
    }
    
    private void drawAir(final WorldSeasons worldSeasons, final l1111IIIII1l l1111IIIII1l, final float n) {
        final float clamp = Math.clamp(worldSeasons.I1l1IlII1l(), 0.1f, 3.0f);
        final boolean RotationManager = worldSeasons.RotationManager(1);
        final boolean l1lIlI1II12 = worldSeasons.RotationManager(4);
        final boolean l1lIlI1II13 = worldSeasons.RotationManager(3);
        final float n2 = Math.clamp(l1111IIIII1l.ajp * 0.35f, -1.2f, 1.2f) + 0.18f;
        final float clamp2 = Math.clamp(l1111IIIII1l.ajq * 0.35f, -1.2f, 1.2f);
        final float clamp3 = Math.clamp((0.42f - l1111IIIII1l.ajl) / 0.2f, 0.0f, 1.0f);
        final float n3 = this.weights[III1l1lIl1lI1Il11l1.aad.ordinal()];
        final float n4 = this.weights[III1l1lIl1lI1Il11l1.aae.ordinal()];
        final float n5 = this.weights[III1l1lIl1lI1Il11l1.aaf.ordinal()];
        final float n6 = this.weights[III1l1lIl1lI1Il11l1.aag.ordinal()];
        if (RotationManager && n6 > 0.01f) {
            this.leaves(Math.min(90, Math.round(28.0f * clamp)), n6, n2, clamp2);
        }
        if (RotationManager && n4 > 0.01f) {
            this.petals(Math.min(70, Math.round(22.0f * clamp)), n4, n2, clamp2);
        }
        if (RotationManager && n3 > 0.01f) {
            this.snowflakes(Math.min(220, Math.round(80.0f * clamp)), n3, n2, clamp2);
        }
        if (l1lIlI1II12 && n4 > 0.01f) {
            this.motes(Math.min(50, Math.round(16.0f * clamp)), n4 * n, -5728, 0.12f, 0.45f, 11);
        }
        if (l1lIlI1II12 && n5 > 0.01f && clamp3 < 0.99f) {
            this.fluff(Math.min(40, Math.round(10.0f * clamp)), n5 * (1.0f - clamp3), n2, clamp2);
        }
        if (l1lIlI1II13 && n5 > 0.01f && clamp3 > 0.01f) {
            this.fireflies(Math.min(48, Math.round(14.0f * clamp)), n5 * clamp3 * n);
        }
    }
    
    private static double crownAnchorZ(final float[] array) {
        return (array == SeasonPreview.CROWNS[0]) ? SeasonPreview.ANCHOR[0][1] : ((array == SeasonPreview.CROWNS[2]) ? SeasonPreview.ANCHOR[3][1] : SeasonPreview.ANCHOR[1][1]);
    }
    
    private int mixed() {
        return Math.clamp((int)(this.mixR + 0.5f), 0, 255) << 16 | Math.clamp((int)(this.mixG + 0.5f), 0, 255) << 8 | Math.clamp((int)(this.mixB + 0.5f), 0, 255);
    }
    
    private void drawCarpet(final float n) {
        if (n < 0.01f) {
            return;
        }
        final int alphaByte = this.alphaByte;
        this.alphaByte = Math.clamp((int)(alphaByte * Math.min(1.0f, n * 1.3f)), 0, 255);
        try {
            for (int i = 0; i < SeasonPreview.carpetCount; ++i) {
                if (JumpCircleRenderer.II1Il11l111II11IIl(104062931554574L, i, 40) <= n * 1.15f) {
                    final int grade = this.grade(SeasonPreview.carpetColor[i], 0.92f + 0.12f * JumpCircleRenderer.II1Il11l111II11IIl(104062931554574L, i, 41));
                    final double n2 = SeasonPreview.carpetSize[i];
                    final double n3 = Math.cos(SeasonPreview.carpetAngle[i]) * n2;
                    final double n4 = Math.sin(SeasonPreview.carpetAngle[i]) * n2;
                    final double n5 = SeasonPreview.carpetX[i];
                    final double n6 = SeasonPreview.carpetZ[i];
                    final double n7 = SeasonPreview.carpetY[i];
                    this.batch.II1Il11l111II11IIl(n5 - n3 + n4, n7, n6 - n4 - n3, n5 + n3 + n4, n7, n6 + n4 - n3, n5 + n3 - n4, n7, n6 + n4 + n3, n5 - n3 - n4, n7, n6 - n4 + n3, grade, grade, grade, grade);
                }
            }
        }
        finally {
            this.alphaByte = alphaByte;
        }
    }
    
    private static byte at(final int n, final int n2, final int n3) {
        return (byte)(inside(n, n2, n3) ? SeasonPreview.VOXELS[index(n, n2, n3)] : 0);
    }
    
    private static double crownAnchorX(final float[] array) {
        return (array == SeasonPreview.CROWNS[0]) ? SeasonPreview.ANCHOR[0][0] : ((array == SeasonPreview.CROWNS[2]) ? SeasonPreview.ANCHOR[3][0] : SeasonPreview.ANCHOR[1][0]);
    }
    
    private static IllIlII1l1IIII11lllll1III1.II1Il11l111II11IIl grade(final BlockPos blockPos) {
        return null;
    }
    
    private static void layer(final int n, final int n2, final int n3, final int n4, final boolean b, final float n5, final byte b2) {
        for (int i = -n4; i <= n4; ++i) {
            for (int j = -n4; j <= n4; ++j) {
                if (!b || Math.abs(i) + Math.abs(j) <= n4) {
                    if (Math.abs(i) != n4 || Math.abs(j) != n4 || n4 <= 0 || hash(n + i, n2, n3 + j) <= n5) {
                        leaf(n + i, n2, n3 + j, b2);
                    }
                }
            }
        }
    }
    
    private static void build() {
        Arrays.fill(SeasonPreview.GROUND, Float.NaN);
        for (int i = -4; i <= 4; ++i) {
            for (int j = -4; j <= 4; ++j) {
                if (i * i + j * j <= 21) {
                    final int n = (j <= -2 && i >= -1) ? 0 : -1;
                    for (int k = Math.max(-7, n - (2 + Math.round(2.4f - (float)Math.sqrt(i * i + j * j) * 0.45f + hash(i, 0, j) * 1.3f))); k <= n; ++k) {
                        set(i, k, j, (byte)((k == n) ? 1 : ((k >= n - 2) ? 2 : 3)));
                    }
                    SeasonPreview.GROUND[(i + 5) * 11 + (j + 5)] = (float)(n + 1);
                }
            }
        }
        trunk(2, 1, 0, 3, (byte)4);
        layer(2, 2, 1, 2, false, 0.45f, (byte)7);
        layer(2, 3, 1, 2, false, 0.3f, (byte)7);
        layer(2, 4, 1, 1, false, 0.6f, (byte)7);
        layer(2, 5, 1, 1, true, 1.0f, (byte)7);
        trunk(-2, -1, 0, 4, (byte)5);
        layer(-2, 3, -1, 2, false, 0.35f, (byte)8);
        layer(-2, 4, -1, 2, false, 0.25f, (byte)8);
        layer(-2, 5, -1, 1, false, 0.5f, (byte)8);
        layer(-2, 6, -1, 1, true, 1.0f, (byte)8);
        trunk(1, -3, 1, 7, (byte)6);
        layer(1, 2, -3, 2, true, 1.0f, (byte)9);
        layer(1, 3, -3, 1, false, 0.2f, (byte)9);
        layer(1, 4, -3, 2, true, 1.0f, (byte)9);
        layer(1, 5, -3, 1, true, 1.0f, (byte)9);
        layer(1, 6, -3, 1, false, 0.0f, (byte)9);
        layer(1, 7, -3, 1, true, 1.0f, (byte)9);
        leaf(1, 8, -3, (byte)9);
        leaf(1, 9, -3, (byte)9);
        trunk(1, 3, 0, 0, (byte)4);
        layer(1, 0, 3, 1, false, 0.5f, (byte)10);
        layer(1, 1, 3, 1, true, 1.0f, (byte)10);
        for (int tracers = 0; tracers < SeasonPreview.VOXELS.length; ++tracers) {
            SeasonPreview.JITTER[tracers] = 0.9f + 0.18f * JumpCircleRenderer.II1Il11l111II11IIl(104062931554574L, tracers, 90);
            SeasonPreview.SPECKLE[tracers] = JumpCircleRenderer.II1Il11l111II11IIl(104062931554574L, tracers, 91);
        }
        collectFaces();
        pickAnchors();
        scatterCarpet();
        scatterFlowers();
    }
    
    private void broadleaf(final int n, final float n2) {
    }
    
    private void snowflakes(final int n, final float n2, final float n3, final float n4) {
        final float n5 = 30.0f;
        for (int i = 0; i < n; ++i) {
            final float n6 = n5 / (1.1f + 0.6f * JumpCircleRenderer.II1Il11l111II11IIl(104062931554574L, i, 30));
            final double a = this.clock / n6 + JumpCircleRenderer.II1Il11l111II11IIl(104062931554574L, i, 31);
            final long n7 = (long)Math.floor(a);
            final float n8 = (float)(a - n7);
            final long n9 = 0x648F5AB2EE1EEL ^ n7 * 7146057691288625177L ^ i * -7046029254386353131L;
            final float n10 = n8 * n6;
            final float n11 = JumpCircleRenderer.II1Il11l111II11IIl(n9, i, 6) * 6.28f;
            final double n12 = -7.0 + 14.0 * JumpCircleRenderer.II1Il11l111II11IIl(n9, i, 2) + n3 * 0.5 * n10 + Math.sin(n10 * 0.9f + n11) * 0.3;
            final double n13 = -5.5 + 11.0 * JumpCircleRenderer.II1Il11l111II11IIl(n9, i, 3) + n4 * 0.5 * n10;
            final double n14 = 21.0 - n5 * n8;
            final float ii1Il11l111II11IIl = JumpCircleRenderer.II1Il11l111II11IIl(n9, i, 4);
            this.batch.II1Il11l111II11IIl(n12, n14, n13, 0.05f + 0.05f * ii1Il11l111II11IIl, n11, withAlpha(this.grade(16448767, 1.05f), n2 * fadeInOut(n8, 0.04f, 0.92f) * (0.55f + 0.45f * ii1Il11l111II11IIl)));
        }
    }
    
    private static int speckle(final III1l1lIl1lI1Il11l1 iii1l1lIl1lI1Il11l1, final int n, final double n2, final double n3, final int n4) {
        if (iii1l1lIl1lI1Il11l1 != III1l1lIl1lI1Il11l1.aag || SeasonPreview.SPECKLE[n4] < 0.55f) {
            return n;
        }
        return IIIlI1lI11l1111IlIl11.I1l11IIlIIIll1l1lI1II(n, IIIlI1lI11l1111IlIl11.II1Il11l111II11IIl(III1l1lIl1lI1Il11l1.aag, n2, n3, n4 * 7919L), 0.45f * SeasonPreview.SPECKLE[n4]);
    }
    
    private static String capitalize(final String s) {
        return s.isEmpty() ? s : (Character.toUpperCase(s.charAt(0)) + s.substring(1));
    }
    
    private static float lerp(final float n, final float n2, final float n3) {
        return n + (n2 - n) * n3;
    }
    
    void reset() {
        if (SeasonPreview.__avt == 23070) {
            this.primed = false;
            return;
        }
        throw new IllegalStateException();
    }
    
    private void fireflies(final int n, final float n2) {
        for (int i = 0; i < n; ++i) {
            final float n3 = -3.6f + 7.2f * JumpCircleRenderer.II1Il11l111II11IIl(104062931554574L, i, 60);
            final float n4 = -3.6f + 7.2f * JumpCircleRenderer.II1Il11l111II11IIl(104062931554574L, i, 61);
            final float ground = groundAt(n3, n4);
            final float n5 = (Float.isNaN(ground) ? 0.0f : ground) + 0.3f + 1.9f * JumpCircleRenderer.II1Il11l111II11IIl(104062931554574L, i, 62);
            final float n6 = JumpCircleRenderer.II1Il11l111II11IIl(104062931554574L, i, 63) * 6.28f;
            final double n7 = this.clock * (0.35 + 0.25 * JumpCircleRenderer.II1Il11l111II11IIl(104062931554574L, i, 64));
            final double n8 = n3 + Math.sin(n7 + n6) * 0.6;
            final double n9 = n5 + Math.sin(n7 * 1.9 + n6) * 0.3;
            final double n10 = n4 + Math.cos(n7 * 0.7 + n6 * 1.3) * 0.6;
            final float smoothstep = smoothstep(0.15f, 0.85f, (float)Math.sin(this.clock * (0.9 + 0.8 * JumpCircleRenderer.II1Il11l111II11IIl(104062931554574L, i, 65)) + n6 * 2.0));
            if (smoothstep >= 0.01f) {
                this.batch.II1Il11l111II11IIl(n8, n9, n10, 0.24f, -3411350, n2 * smoothstep);
            }
        }
    }
    
    private void drawPuddles(final l1111IIIII1l l1111IIIII1l) {
        final float n = Math.clamp(l1111IIIII1l.ajt, 0.0f, 1.0f) * Math.clamp(l1111IIIII1l.ajy * 0.7f + 0.3f, 0.0f, 1.0f);
        if (l1111IIIII1l.ajz || n < 0.05f) {
            return;
        }
        final int ajv = l1111IIIII1l.ajv;
        final float b = (l1111IIIII1l.ajm == 1) ? l1111IIIII1l.ajn : 0.0f;
        for (int i = -4; i < 5; ++i) {
            for (int j = -4; j < 5; ++j) {
                if (hash(i, 91, j) <= 0.3f * (0.6f + 0.4f * l1111IIIII1l.ajy)) {
                    final float ground = groundAt(i, j);
                    if (!Float.isNaN(ground) && at(i, (int)ground, j) == 0) {
                        if (at(i, (int)ground - 1, j) == 1) {
                            final double n2 = ground + 0.012;
                            final double n3 = 0.22 + 0.22 * hash(i, 92, j);
                            final double n4 = i + (hash(i, 93, j) - 0.5) * 0.3;
                            final double n5 = j + (hash(i, 94, j) - 0.5) * 0.3;
                            final int withAlpha = withAlpha(this.grade(ajv, 0.85f + 0.3f * Math.min(1.4f, l1111IIIII1l.ajw)), n * (0.45f + 0.25f * Math.min(1.0f, l1111IIIII1l.ajw)));
                            for (int k = 0; k < 6; ++k) {
                                final double n6 = k * 3.141592653589793 / 3.0;
                                final double n7 = (k + 1) * 3.141592653589793 / 3.0;
                                final double n8 = n3 * (0.75 + 0.35 * hash(i + k, 95, j));
                                final double n9 = n3 * (0.75 + 0.35 * hash(i + (k + 1) % 6, 95, j));
                                this.batch.II1Il11l111II11IIl(n4, n2, n5, n4, n2, n5, n4 + Math.cos(n7) * n9, n2, n5 + Math.sin(n7) * n9, n4 + Math.cos(n6) * n8, n2, n5 + Math.sin(n6) * n8, withAlpha, withAlpha, withAlpha, withAlpha);
                            }
                            if (b > 0.05f) {
                                final float n10 = (float)((this.clock / (0.7f + 0.5f * hash(i, 96, j)) + hash(i, 97, j)) % 1.0);
                                this.batch.II1Il11l111II11IIl(n4, n2 + 0.004, n5, n3 * (0.2 + 0.8 * n10), 0.025, 18, withAlpha(this.grade(-1, 1.0f), (1.0f - n10) * 0.55f * Math.min(1.0f, b)), false);
                            }
                        }
                    }
                }
            }
        }
    }
    
    private static String hours(final float n) {
        final int round = Math.round(n * 10.0f);
        return (round % 10 == 0) ? Integer.toString(round / 10) : (round / 10 + "." + Math.abs(round % 10));
    }
    
    private static void leaf(final int n, final int n2, final int n3, final byte b) {
        if (inside(n, n2, n3) && SeasonPreview.VOXELS[index(n, n2, n3)] == 0) {
            SeasonPreview.VOXELS[index(n, n2, n3)] = b;
        }
    }
    
    private static int shade(final int n, final float n2) {
        return (n & 0xFF000000) | Math.min(255, (int)((n >> 16 & 0xFF) * n2)) << 16 | Math.min(255, (int)((n >> 8 & 0xFF) * n2)) << 8 | Math.min(255, (int)((n & 0xFF) * n2));
    }
    
    private static boolean inside(final int n, final int n2, final int n3) {
        return n >= -5 && n < 6 && n2 >= -7 && n2 < 11 && n3 >= -5 && n3 < 6;
    }
    
    private void drawWeatherAir(final l1111IIIII1l l1111IIIII1l, final float n, final float n2) {
        final float clamp = Math.clamp(l1111IIIII1l.ajp * 0.45f, -1.6f, 1.6f);
        final float clamp2 = Math.clamp(l1111IIIII1l.ajq * 0.45f, -1.6f, 1.6f);
        final float clamp3 = Math.clamp(l1111IIIII1l.ajE * l1111IIIII1l.ajF, 0.0f, 1.6f);
        if (l1111IIIII1l.ajm == 1) {
            this.rain(Math.min(320, Math.round(170.0f * l1111IIIII1l.ajn)), l1111IIIII1l, clamp, clamp2);
        }
        else if (l1111IIIII1l.ajm == 2) {
            if (clamp3 > 0.05f) {
                this.blizzard(Math.min(360, Math.round(220.0f * clamp3)), Math.min(1.0f, clamp3), l1111IIIII1l);
            }
            final float n3 = l1111IIIII1l.ajn * (1.0f - Math.min(1.0f, l1111IIIII1l.ajE));
            if (n3 > 0.02f) {
                this.snowflakes(Math.min(240, Math.round(150.0f * n3)), 1.0f, clamp * 0.7f, clamp2 * 0.7f);
            }
        }
        final float n4 = Math.max(((l1111IIIII1l.ajg >= 1.0f || l1111IIIII1l.ajf <= 0.0f) ? 0.0f : ((1.0f - l1111IIIII1l.ajg) * Math.clamp(60.0f / Math.max(l1111IIIII1l.ajf, 8.0f), 0.0f, 1.6f))) * 0.8f, l1111IIIII1l.ajC * 0.9f) + clamp3 * 0.6f;
        if (n4 > 0.03f) {
            this.fogBanks(n4, l1111IIIII1l, clamp, clamp2, clamp3 > 0.05f);
        }
        if (n > 0.35f) {
            this.bolt(l1111IIIII1l, n);
        }
    }
    
    private static void scatterFlowers() {
        int flowerCount = 0;
        for (int n = 0; n < 200 && flowerCount < 16; ++n) {
            final int n2 = -4 + (int)(JumpCircleRenderer.II1Il11l111II11IIl(104062931554574L, n, 80) * 9.0f);
            final int n3 = -4 + (int)(JumpCircleRenderer.II1Il11l111II11IIl(104062931554574L, n, 81) * 9.0f);
            final float ground = groundAt(n2, n3);
            if (!Float.isNaN(ground) && at(n2, (int)ground, n3) == 0) {
                if (at(n2, (int)ground + 1, n3) == 0) {
                    SeasonPreview.flowerX[flowerCount] = n2 + (JumpCircleRenderer.II1Il11l111II11IIl(104062931554574L, n, 82) - 0.5f) * 0.6f;
                    SeasonPreview.flowerZ[flowerCount] = n3 + (JumpCircleRenderer.II1Il11l111II11IIl(104062931554574L, n, 83) - 0.5f) * 0.6f;
                    SeasonPreview.flowerY[flowerCount] = ground;
                    SeasonPreview.flowerHeight[flowerCount] = 0.32f + 0.18f * JumpCircleRenderer.II1Il11l111II11IIl(104062931554574L, n, 84);
                    SeasonPreview.flowerColor[flowerCount] = SeasonPreview.FLOWERS[flowerCount % SeasonPreview.FLOWERS.length];
                    ++flowerCount;
                }
            }
        }
        SeasonPreview.flowerCount = flowerCount;
    }
    
    private static float fadeInOut(final float n, final float n2, final float n3) {
        return Math.clamp(Math.min((n < n2) ? (n / n2) : 1.0f, (n > n3) ? ((1.0f - n) / (1.0f - n3)) : 1.0f), 0.0f, 1.0f);
    }
    
    private static int channel(final float n) {
        return Math.clamp((int)(n * 255.0f + 0.5f), 0, 255);
    }
    
    private static boolean isLeaves(final byte b) {
        return b >= 7;
    }
    
    private void side(final int n, final double n2, final double n3, final double n4, final double n5, final double n6, final double n7, final int n8, final int n9) {
        switch (n) {
            case 1: {
                this.batch.II1Il11l111II11IIl(n3, n6, n4, n3, n6, n5, n3, n7, n5, n3, n7, n4, n8, n8, n9, n9);
                break;
            }
            case 2: {
                this.batch.II1Il11l111II11IIl(n2, n6, n4, n2, n6, n5, n2, n7, n5, n2, n7, n4, n8, n8, n9, n9);
                break;
            }
            case 3: {
                this.batch.II1Il11l111II11IIl(n2, n6, n5, n3, n6, n5, n3, n7, n5, n2, n7, n5, n8, n8, n9, n9);
                break;
            }
            default: {
                this.batch.II1Il11l111II11IIl(n2, n6, n4, n3, n6, n4, n3, n7, n4, n2, n7, n4, n8, n8, n9, n9);
                break;
            }
        }
    }
    
    private static int accent(final III1l1lIl1lI1Il11l1 iii1l1lIl1lI1Il11l1) {
        return switch (iii1l1lIl1lI1Il11l1) {
            default -> throw new MatchException(null, null);
            case aad -> 10275826;
            case aae -> 16034248;
            case aaf -> 9688146;
            case aag -> 15502130;
        };
    }
    
    private static int voxelX(final int n) {
        return n / 198 - 5;
    }
    
    private void birchMark(final int n, final double n2, final double n3, final double n4, final double n5, final double n6, final int n7, final float n8) {
        final double n9 = n6 + 0.18 + SeasonPreview.SPECKLE[n7] * 0.45;
        final double n10 = n9 + 0.14;
        final double n11 = 0.15 + SeasonPreview.JITTER[n7] * 0.25;
        final double n12 = n11 + 0.42;
        final int grade = this.grade(3025446, n8);
        final double n13 = 0.004;
        switch (n) {
            case 1: {
                this.batch.II1Il11l111II11IIl(n3 + n13, n9, n4 + n11, n3 + n13, n9, n4 + n12, n3 + n13, n10, n4 + n12, n3 + n13, n10, n4 + n11, grade, grade, grade, grade);
                break;
            }
            case 2: {
                this.batch.II1Il11l111II11IIl(n2 - n13, n9, n4 + n11, n2 - n13, n9, n4 + n12, n2 - n13, n10, n4 + n12, n2 - n13, n10, n4 + n11, grade, grade, grade, grade);
                break;
            }
            case 3: {
                this.batch.II1Il11l111II11IIl(n2 + n11, n9, n5 + n13, n2 + n12, n9, n5 + n13, n2 + n12, n10, n5 + n13, n2 + n11, n10, n5 + n13, grade, grade, grade, grade);
                break;
            }
            default: {
                this.batch.II1Il11l111II11IIl(n2 + n11, n9, n4 - n13, n2 + n12, n9, n4 - n13, n2 + n12, n10, n4 - n13, n2 + n11, n10, n4 - n13, grade, grade, grade, grade);
                break;
            }
        }
    }
    
    private void caption(final Animation ilIlll1llI1I11l11l111I1l1, final float n, final float n2, final III1l1lIl1lI1Il11l1 iii1l1lIl1lI1Il11l1, final WorldSeasons worldSeasons, final float n3) {
        final String translate = PreviewChrome.translate(SeasonPreview.SEASON_KEYS[iii1l1lIl1lI1Il11l1.ordinal()], capitalize(iii1l1lIl1lI1Il11l1.aah));
        String replace = null;
        if (worldSeasons.RotationManager(5)) {
            replace = PreviewChrome.translate("module.seasons.preview.day", "{h} h").replace("{h}", hours(iii1l1lIl1lI1Il11l1.aai));
        }
        PreviewChrome.chip(ilIlll1llI1I11l11l111I1l1, n + 6.0f, n2 + 6.0f, accent(iii1l1lIl1lI1Il11l1), translate, replace, n3);
    }
    
    static {
        FLOWERS = new int[] { 14694699, 15913530, 5996515, 15921638, 11824096, 15764026 };
        SEASONS = III1l1lIl1lI1Il11l1.values();
        DIR_X = new int[] { 0, 1, -1, 0, 0 };
        DIR_Z = new int[] { 0, 0, 0, 1, -1 };
        VOXELS = new byte[2178];
        JITTER = new float[SeasonPreview.VOXELS.length];
        SPECKLE = new float[SeasonPreview.VOXELS.length];
        GROUND = new float[121];
        CROWNS = new float[][] { { 2.0f, 1.0f, 1.6f, 5.6f, 2.2f }, { -2.0f, -1.0f, 2.6f, 6.6f, 2.2f }, { 1.0f, 3.0f, 0.6f, 2.0f, 1.3f } };
        ANCHOR = new double[4][];
        carpetX = new float[84];
        carpetY = new float[84];
        carpetZ = new float[84];
        carpetAngle = new float[84];
        carpetSize = new float[84];
        carpetColor = new int[84];
        flowerX = new float[16];
        flowerY = new float[16];
        flowerZ = new float[16];
        flowerHeight = new float[16];
        flowerColor = new int[16];
        build();
        SEASON_KEYS = new String[SeasonPreview.SEASONS.length];
        for (int i = 0; i < SeasonPreview.SEASONS.length; ++i) {
            SeasonPreview.SEASON_KEYS[i] = "module.seasons.season." + SeasonPreview.SEASONS[i].aah;
        }
    }
    
    private void fluff(final int n, final float n2, final float n3, final float n4) {
        for (int i = 0; i < n; ++i) {
            final float n5 = 9.0f + 5.0f * JumpCircleRenderer.II1Il11l111II11IIl(104062931554574L, i, 50);
            final double a = this.clock / n5 + JumpCircleRenderer.II1Il11l111II11IIl(104062931554574L, i, 51);
            final long n6 = (long)Math.floor(a);
            final float n7 = (float)(a - n6);
            final long n8 = 0x4CE6182E79DB6L ^ n6 * 7146057691288625177L ^ i * -7046029254386353131L;
            final double n9 = -3.5 + 7.0 * JumpCircleRenderer.II1Il11l111II11IIl(n8, i, 2);
            final double n10 = -3.5 + 7.0 * JumpCircleRenderer.II1Il11l111II11IIl(n8, i, 3);
            final float ground = groundAt(n9, n10);
            final double n11 = (Float.isNaN(ground) ? 0.0 : ground) + 0.2;
            final float n12 = n7 * n5;
            final float n13 = JumpCircleRenderer.II1Il11l111II11IIl(n8, i, 6) * 6.28f;
            this.batch.II1Il11l111II11IIl(n9 + n3 * 0.6 * n12 + Math.sin(n12 * 0.7f + n13) * 0.4, n11 + n12 * 0.32 + Math.sin(n12 * 1.3f + n13) * 0.15, n10 + n4 * 0.6 * n12, 0.045f + 0.02f * JumpCircleRenderer.II1Il11l111II11IIl(n8, i, 4), n13, withAlpha(this.grade(16777215, 1.1f), n2 * 0.8f * fadeInOut(n7, 0.1f, 0.75f)));
        }
    }
    
    private static int __aetherealVaultGate() {
        return 23070;
    }
    
    private static void set(final int n, final int n2, final int n3, final byte b) {
        if (inside(n, n2, n3)) {
            SeasonPreview.VOXELS[index(n, n2, n3)] = b;
        }
    }
    
    private void rain(final int n, final l1111IIIII1l l1111IIIII1l, final float n2, final float n3) {
        this.batch.MojangApi((Identifier)null);
        final int n4 = l1111IIIII1l.ajr | 0xFF000000;
        final float n5 = 0.32f;
        for (int i = 0; i < n; ++i) {
            final float n6 = 9.0f + 4.0f * JumpCircleRenderer.II1Il11l111II11IIl(104062931554574L, i, 70);
            final float n7 = 24.0f;
            final double a = this.clock / (n7 / n6) + JumpCircleRenderer.II1Il11l111II11IIl(104062931554574L, i, 71);
            final long n8 = (long)Math.floor(a);
            final float n9 = (float)(a - n8);
            final long n10 = 0x29683467CB762L ^ n8 * 7146057691288625177L ^ i * -7046029254386353131L;
            final double n11 = -6.5 + 13.0 * JumpCircleRenderer.II1Il11l111II11IIl(n10, i, 72);
            final double n12 = -5.5 + 11.0 * JumpCircleRenderer.II1Il11l111II11IIl(n10, i, 73);
            final float n13 = n9 * n7;
            final double n14 = n11 + n2 * n5 * n13;
            final double n15 = n12 + n3 * n5 * n13;
            final double n16 = 19.0 - n13;
            final float ground = groundAt(n14, n15);
            final float ii1Il11l111II11IIl = JumpCircleRenderer.II1Il11l111II11IIl(n10, i, 74);
            if (!Float.isNaN(ground) && n16 < ground) {
                final float n17 = (float)((ground - n16) / n6);
                if (n17 < 0.18f) {
                    final float n18 = n17 / 0.18f;
                    this.batch.II1Il11l111II11IIl(n14, ground + 0.02, n15, 0.05 + 0.14 * n18, 0.02, 10, withAlpha(this.grade(n4, 1.1f), (1.0f - n18) * 0.6f), false);
                }
            }
            else {
                this.batch.II1Il11l111II11IIl(n14, n16, n15, -n2 * n5, 1.0, -n3 * n5, 0.22f + 0.18f * ii1Il11l111II11IIl, 0.012f + 0.01f * ii1Il11l111II11IIl, 0.0f, 0.0f, 1.0f, 1.0f, withAlpha(this.grade(n4, 1.05f), (0.3f + 0.4f * ii1Il11l111II11IIl) * fadeInOut(n9, 0.04f, 0.97f)));
            }
        }
    }
    
    private static int withAlpha(final int n, final float n2) {
        return Math.clamp((int)((n >>> 24 & 0xFF) * n2), 0, 255) << 24 | (n & 0xFFFFFF);
    }
    
    private static void trunk(final int n, final int n2, final int n3, final int n4, final byte b) {
        for (int i = n3; i <= n4; ++i) {
            set(n, i, n2, b);
        }
    }
    
    private int seasonColor(final III1l1lIl1lI1Il11l1 iii1l1lIl1lI1Il11l1, final byte b, final int n, final int n2, final int n3) {
        return switch (b) {
            case 1 -> this.foliageOn ? IIIlI1lI11l1111IlIl11.l1I1IlllIlI(iii1l1lIl1lI1Il11l1, 7979098, 40.0 + n * 1.7, -12.0 + n2 * 1.7, 0.8f) : 7979098;
            case 2 -> 9068091;
            case 3 -> 8158592;
            case 4 -> 6967344;
            case 5 -> 14473418;
            case 6 -> 4074265;
            case 7 -> this.broadleaf(iii1l1lIl1lI1Il11l1, SeasonPreview.ANCHOR[0], n, n2, n3);
            case 10 -> this.broadleaf(iii1l1lIl1lI1Il11l1, SeasonPreview.ANCHOR[3], n, n2, n3);
            case 8 -> {
                if (!this.foliageOn) {
                    yield 8431445;
                }
                final double n5 = SeasonPreview.ANCHOR[1][0] + n * 0.5;
                final double n6 = SeasonPreview.ANCHOR[1][1] + n2 * 0.5;
                yield speckle(iii1l1lIl1lI1Il11l1, IIIlI1lI11l1111IlIl11.II1Il11l111II11IIl(iii1l1lIl1lI1Il11l1, 8431445, n5, n6), n5, n6, n3);
            }
            case 9 -> this.foliageOn ? IIIlI1lI11l1111IlIl11.l1I1IlllIlI(iii1l1lIl1lI1Il11l1, 6396257) : 6396257;
            default -> 16711935;
        };
    }
    
    private static int voxelY(final int n) {
        return n / 11 % 18 - 7;
    }
    
    private void bakeColors() {
        for (int i = 0; i < SeasonPreview.occupied.length; ++i) {
            final int n = SeasonPreview.occupied[i];
            final byte b = SeasonPreview.VOXELS[n];
            final byte b2 = SeasonPreview.occX[i];
            final byte b3 = SeasonPreview.occZ[i];
            final float mixR = 0.0f;
            this.mixB = mixR;
            this.mixG = mixR;
            this.mixR = mixR;
            for (int j = 0; j < SeasonPreview.SEASONS.length; ++j) {
                final float n2 = this.weights[j];
                if (n2 >= 0.002f) {
                    this.accumulate(this.seasonColor(SeasonPreview.SEASONS[j], b, b2, b3, n), n2);
                }
            }
            this.colors[n] = this.grade(this.mixed(), SeasonPreview.JITTER[n]);
        }
    }
    
    private static int index(final int n, final int n2, final int n3) {
        return ((n + 5) * 18 + (n2 + 7)) * 11 + (n3 + 5);
    }
    
    private static double wrapRange(final double n, final double n2, final double n3) {
        final double n4 = n3 - n2;
        final double n5 = (n - n2) % n4;
        return ((n5 < 0.0) ? (n5 + n4) : n5) + n2;
    }
    
    private static void collectFaces() {
        int n = 0;
        final byte[] voxels = SeasonPreview.VOXELS;
        for (int length = voxels.length, i = 0; i < length; ++i) {
            if (voxels[i] != 0) {
                ++n;
            }
        }
        SeasonPreview.occupied = new int[n];
        SeasonPreview.occX = new byte[n];
        SeasonPreview.occY = new byte[n];
        SeasonPreview.occZ = new byte[n];
        final int[] original = new int[n * 5];
        final byte[] original2 = new byte[n * 5];
        final byte[] original3 = new byte[n * 5];
        int n2 = 0;
        int n3 = 0;
        for (int j = 0; j < SeasonPreview.VOXELS.length; ++j) {
            if (SeasonPreview.VOXELS[j] != 0) {
                final int voxelX = voxelX(j);
                final int voxelY = voxelY(j);
                final int voxelZ = voxelZ(j);
                SeasonPreview.occupied[n2] = j;
                SeasonPreview.occX[n2] = (byte)voxelX;
                SeasonPreview.occY[n2] = (byte)voxelY;
                SeasonPreview.occZ[n2] = (byte)voxelZ;
                ++n2;
                for (int k = 0; k <= 4; ++k) {
                    if (at(voxelX + SeasonPreview.DIR_X[k], voxelY + ((k == 0) ? 1 : 0), voxelZ + SeasonPreview.DIR_Z[k]) == 0) {
                        byte b = 0;
                        if (k == 0) {
                            for (int tracers = 1; tracers <= 4; ++tracers) {
                                if (at(voxelX + SeasonPreview.DIR_X[tracers], voxelY, voxelZ + SeasonPreview.DIR_Z[tracers]) == 0) {
                                    b |= (byte)(1 << tracers);
                                }
                            }
                        }
                        original[n3] = j;
                        original2[n3] = (byte)k;
                        original3[n3] = b;
                        ++n3;
                    }
                }
            }
        }
        SeasonPreview.faceVoxel = Arrays.copyOf(original, n3);
        SeasonPreview.faceDir = Arrays.copyOf(original2, n3);
        SeasonPreview.faceSkirt = Arrays.copyOf(original3, n3);
        SeasonPreview.faceCount = n3;
    }
    
    private static int voxelZ(final int n) {
        return n % 11 - 5;
    }
    
    SeasonPreview() {
        this.batch = new JumpCircleRenderer();
        this.colors = new int[SeasonPreview.VOXELS.length];
        this.weights = new float[SeasonPreview.SEASONS.length];
        this.clock = 7.0;
    }
    
    private static void pickAnchors() {
        double[] array = { 17.0, -31.0 };
        double[] array2 = { 17.0, -31.0 };
        float n = -1.0E9f;
        float n2 = -1.0E9f;
        for (int i = 0; i < 96; ++i) {
            final double n3 = 17.0 + i * 9.7;
            final double n4 = -31.0 + i * 5.3;
            final int ii1Il11l111II11IIl = IIIlI1lI11l1111IlIl11.II1Il11l111II11IIl(III1l1lIl1lI1Il11l1.aag, 4764952, n3, n4, 0.6f);
            final float n5 = (float)(ii1Il11l111II11IIl >> 16 & 0xFF);
            final float n6 = (float)(ii1Il11l111II11IIl >> 8 & 0xFF);
            final float n7 = n5 - n6;
            if (n7 > n) {
                n = n7;
                array = new double[] { n3, n4 };
            }
            final float n8 = -Math.abs(n6 - 0.55f * n5) + (n5 - 180.0f) * 0.2f;
            if (n8 > n2) {
                n2 = n8;
                array2 = new double[] { n3, n4 };
            }
        }
        SeasonPreview.ANCHOR[0] = array;
        SeasonPreview.ANCHOR[1] = new double[] { -64.0, 23.0 };
        SeasonPreview.ANCHOR[2] = new double[] { 5.0, 5.0 };
        SeasonPreview.ANCHOR[3] = array2;
    }
    
    private static float hash(final int n, final int n2, final int n3) {
        return JumpCircleRenderer.II1Il11l111II11IIl(104062931554574L + n * 73856093L + n2 * 19349663L, n3, 3);
    }
    
    private static float groundAt(final double n, final double n2) {
        final int n3 = (int)Math.floor(n + 0.5);
        final int n4 = (int)Math.floor(n2 + 0.5);
        if (n3 < -5 || n3 >= 6 || n4 < -5 || n4 >= 6) {
            return Float.NaN;
        }
        return SeasonPreview.GROUND[(n3 + 5) * 11 + (n4 + 5)];
    }
    
    private int grade(final int n, final float n2) {
        final float n3 = (n >> 16 & 0xFF) / 255.0f * n2;
        final float n4 = (n >> 8 & 0xFF) / 255.0f * n2;
        final float n5 = (n & 0xFF) / 255.0f * n2;
        final float n6 = n3 * 0.299f + n4 * 0.587f + n5 * 0.114f;
        return this.alphaByte << 24 | channel(lerp(n6, n3, this.saturation) * this.lightR) << 16 | channel(lerp(n6, n4, this.saturation) * this.lightG) << 8 | channel(lerp(n6, n5, this.saturation) * this.lightB);
    }
    
    private void bolt(final l1111IIIII1l l1111IIIII1l, final float n) {
        final long n2 = (long)Math.floor(this.clock * 0.37);
        final double n3 = -3.0 + 6.0 * JumpCircleRenderer.II1Il11l111II11IIl(104062931554574L, (int)n2, 110);
        final double n4 = -3.0 + 6.0 * JumpCircleRenderer.II1Il11l111II11IIl(104062931554574L, (int)n2, 111);
        final float ground = groundAt(n3, n4);
        final double n5 = Float.isNaN(ground) ? 0.0 : ground;
        double n6 = n3 + (JumpCircleRenderer.II1Il11l111II11IIl(104062931554574L, (int)n2, 112) - 0.5) * 3.0;
        double n7 = n4;
        double n8 = 20.0;
        final int withAlpha = withAlpha(-1511169, Math.min(1.0f, (n - 0.35f) / 0.4f));
        this.batch.llllII1lIII1I1ll1lIIIl(1.4f);
        for (int n9 = 9, i = 1; i <= n9; ++i) {
            final double n10 = i / (double)n9;
            double n11 = n8 + (n5 - n8) * (1.0 / n9);
            double n12 = n6 + (n3 - n6) * (1.0 / (n9 - i + 1)) + (JumpCircleRenderer.II1Il11l111II11IIl(104062931554574L, (int)n2 * 31 + i, 113) - 0.5) * 1.1 * (1.0 - n10);
            double n13 = n7 + (JumpCircleRenderer.II1Il11l111II11IIl(104062931554574L, (int)n2 * 31 + i, 114) - 0.5) * 0.8 * (1.0 - n10);
            if (i == n9) {
                n12 = n3;
                n13 = n4;
                n11 = n5;
            }
            this.batch.II1Il11l111II11IIl(n6, n8, n7, n12, n11, n13, withAlpha);
            n6 = n12;
            n8 = n11;
            n7 = n13;
        }
        this.batch.llllII1lIII1I1ll1lIIIl(1.0f);
    }
    
    private void drawFlowers(final float n, final float n2) {
        if (n + n2 < 0.01f) {
            return;
        }
        this.batch.MojangApi((Identifier)null);
        final int grade = this.grade(4160043, 1.0f);
        for (int i = 0; i < SeasonPreview.flowerCount; ++i) {
            final float b = n + ((i < 5) ? (n2 * 0.85f) : 0.0f);
            if (b >= 0.02f) {
                final float min = Math.min(1.0f, b);
                final float n3 = SeasonPreview.flowerHeight[i] * min;
                final double n4 = SeasonPreview.flowerX[i];
                final double n5 = SeasonPreview.flowerZ[i];
                final double n6 = SeasonPreview.flowerY[i];
                this.batch.II1Il11l111II11IIl(n4, n6 + n3 * 0.5, n5, 0.0, 1.0, 0.0, n3 * 0.5f, 0.022f, 0.0f, 0.0f, 1.0f, 1.0f, grade);
                this.batch.II1Il11l111II11IIl(n4, n6 + n3, n5, 0.075f * min, 0.7853982f, this.grade(SeasonPreview.flowerColor[i], 1.0f));
            }
        }
    }
    
    private static void scatterCarpet() {
        int carpetCount = 0;
        for (int n = 0; n < 252 && carpetCount < 84; ++n) {
            final float[] array = SeasonPreview.CROWNS[n % SeasonPreview.CROWNS.length];
            final double n2 = JumpCircleRenderer.II1Il11l111II11IIl(104062931554574L, n, 70) * 3.141592653589793 * 2.0;
            final double n3 = 0.55 + (array[4] + 0.4) * Math.sqrt(JumpCircleRenderer.II1Il11l111II11IIl(104062931554574L, n, 71));
            final float n4 = (float)(array[0] + Math.cos(n2) * n3);
            final float n5 = (float)(array[1] + Math.sin(n2) * n3);
            final float ground = groundAt(n4, n5);
            if (!Float.isNaN(ground)) {
                if (at((int)Math.floor(n4 + 0.5), (int)ground, (int)Math.floor(n5 + 0.5)) == 0) {
                    SeasonPreview.carpetX[carpetCount] = n4;
                    SeasonPreview.carpetZ[carpetCount] = n5;
                    SeasonPreview.carpetY[carpetCount] = ground + 0.012f + carpetCount % 6 * 0.002f;
                    SeasonPreview.carpetAngle[carpetCount] = JumpCircleRenderer.II1Il11l111II11IIl(104062931554574L, n, 72) * 6.28f;
                    SeasonPreview.carpetSize[carpetCount] = 0.1f + 0.07f * JumpCircleRenderer.II1Il11l111II11IIl(104062931554574L, n, 73);
                    SeasonPreview.carpetColor[carpetCount] = (IIIlI1lI11l1111IlIl11.II1Il11l111II11IIl(III1l1lIl1lI1Il11l1.aag, crownAnchorX(array) + n4, crownAnchorZ(array) + n5, 104062931554574L + n * 131L) & 0xFFFFFF);
                    ++carpetCount;
                }
            }
        }
        SeasonPreview.carpetCount = carpetCount;
    }
    
    private int broadleaf(final III1l1lIl1lI1Il11l1 iii1l1lIl1lI1Il11l1, final double[] array, final int n, final int n2, final int n3) {
        if (!this.foliageOn) {
            return 4764952;
        }
        final double n4 = array[0] + n * 0.5;
        final double n5 = array[1] + n2 * 0.5;
        return speckle(iii1l1lIl1lI1Il11l1, IIIlI1lI11l1111IlIl11.II1Il11l111II11IIl(iii1l1lIl1lI1Il11l1, 4764952, n4, n5, 0.7f), n4, n5, n3);
    }
    
    private void blizzard(final int n, final float n2, final l1111IIIII1l l1111IIIII1l) {
        this.batch.MojangApi((Identifier)null);
        final double n3 = l1111IIIII1l.ajp;
        final double n4 = l1111IIIII1l.ajq;
        final double sqrt = Math.sqrt(n3 * n3 + n4 * n4);
        double n5;
        double n6;
        if (sqrt < 1.0E-4) {
            n5 = 1.0;
            n6 = 0.0;
        }
        else {
            n5 = n3 / sqrt;
            n6 = n4 / sqrt;
        }
        final int grade = this.grade(-722689, 1.05f);
        for (int i = 0; i < n; ++i) {
            final float n7 = 9.0f + 6.0f * JumpCircleRenderer.II1Il11l111II11IIl(104062931554574L, i, 80);
            final float n8 = 26.0f;
            final double a = this.clock / (n8 / n7) + JumpCircleRenderer.II1Il11l111II11IIl(104062931554574L, i, 81);
            final long n9 = (long)Math.floor(a);
            final float n10 = (float)(a - n9);
            final long n11 = 0x411176EC3FB9AL ^ n9 * 7146057691288625177L ^ i * -7046029254386353131L;
            final double n12 = -6.0 + 12.0 * JumpCircleRenderer.II1Il11l111II11IIl(n11, i, 82);
            final double n13 = -13.0 + n8 * n10;
            final double n14 = n5 * n13 - n6 * n12;
            final double n15 = n6 * n13 + n5 * n12;
            final double n16 = -1.0 + 9.0 * JumpCircleRenderer.II1Il11l111II11IIl(n11, i, 83) * JumpCircleRenderer.II1Il11l111II11IIl(n11, i, 84) + Math.sin(this.clock * 3.0 + i) * 0.15 - n10 * 1.2;
            final float ii1Il11l111II11IIl = JumpCircleRenderer.II1Il11l111II11IIl(n11, i, 85);
            this.batch.II1Il11l111II11IIl(n14, n16, n15, n5, -0.08, n6, 0.1f + 0.16f * ii1Il11l111II11IIl, 0.016f + 0.014f * ii1Il11l111II11IIl, 0.0f, 0.0f, 1.0f, 1.0f, withAlpha(grade, n2 * (0.35f + 0.5f * ii1Il11l111II11IIl) * fadeInOut(n10, 0.08f, 0.9f)));
        }
    }
    
    void render(final Animation ilIlll1llI1I11l11l111I1l1, final float n, final float n2, final float n3, final float n4, final float n5, final float n6, final float n7, final boolean b) {
        if (SeasonPreview.__avt != 23070) {
            throw new IllegalStateException();
        }
        final WorldSeasons mf = WorldSeasons.mf;
        final long nanoTime = System.nanoTime();
        final float n8 = (this.lastNanos == 0L) ? 0.0f : Math.min(0.1f, (nanoTime - this.lastNanos) / 1.0E9f);
        this.lastNanos = nanoTime;
        final III1l1lIl1lI1Il11l1 illll1llIl1llIl1 = mf.Illll1llIl1llIl1();
        this.blendTowards(illll1llIl1llIl1, n8);
        if (b) {
            this.clock += n8;
        }
        final l1111IIIII1l illlIl11I1lI1I111 = WorldWeather.mY.IlllIl11I1lI1I111();
        if (b) {
            l1I11Il1lllI.II1Il11l111II11IIl(ilIlll1llI1I11l11l111I1l1, n, n2, n3, n4, illlIl11I1lI1I111, 1.0f, 0.0f, WorldWeather.mY.ll11IIII11lI1Il1llllI1lI(), n5);
        }
        this.alphaByte = Math.clamp((int)((b ? n5 : (n5 * 0.55f)) * 255.0f + 0.5f), 0, 255);
        if (this.alphaByte <= 2) {
            return;
        }
        this.foliageOn = mf.RotationManager(0);
        final boolean RotationManager = mf.RotationManager(2);
        this.light(illlIl11I1lI1I111, b);
        this.bakeColors();
        final float n9 = n3 / 11.6f;
        final float n10 = n2 + n4 * 0.66f + (1.0f - n6) * 14.0f;
        final float n11 = 34.0f + n7 + (b ? ((float)Math.sin(this.clock * 0.23) * 3.5f) : 0.0f);
        final MatrixStack illI1l1l1 = lIl1lllI1IlIl11lI1llllIll.IllI1l1l1(ilIlll1llI1I11l11l111I1l1, n + n3 / 2.0f, n10, n9, 24.0f, n11);
        this.batch.IlIlII1l1lI1I1l1III1llllI1111(-24.0f, n11, 1.0f);
        this.drawBlocks(n11, RotationManager ? this.weights[III1l1lIl1lI1Il11l1.aad.ordinal()] : 0.0f);
        if (RotationManager) {
            this.drawCarpet(this.weights[III1l1lIl1lI1Il11l1.aag.ordinal()]);
            this.drawFlowers(this.weights[III1l1lIl1lI1Il11l1.aae.ordinal()], this.weights[III1l1lIl1lI1Il11l1.aaf.ordinal()]);
        }
        if (b) {
            this.drawAir(mf, illlIl11I1lI1I111, n5);
        }
        this.batch.l1lll11l1l(illI1l1l1);
        if (b) {
            this.caption(ilIlll1llI1I11l11l111I1l1, n, n2, illll1llIl1llIl1, mf, n5);
        }
    }
    
    void renderWeather(final Animation ilIlll1llI1I11l11l111I1l1, final float n, final float n2, final float n3, final float n4, final float n5, final float n6, final float n7, final boolean b) {
        final WorldSeasons mf = WorldSeasons.mf;
        final WorldWeather my = WorldWeather.mY;
        final long nanoTime = System.nanoTime();
        final float n8 = (this.lastNanos == 0L) ? 0.0f : Math.min(0.1f, (nanoTime - this.lastNanos) / 1.0E9f);
        this.lastNanos = nanoTime;
        this.blendTowards(mf.isEnabled() ? mf.Illll1llIl1llIl1() : III1l1lIl1lI1Il11l1.aaf, n8);
        if (b) {
            this.clock += n8;
        }
        final l1111IIIII1l illlIl11I1lI1I111 = my.IlllIl11I1lI1I111();
        final float n9 = b ? my.ll1IlI1I1Ill11l11() : 0.0f;
        if (b) {
            l1I11Il1lllI.II1Il11l111II11IIl(ilIlll1llI1I11l11l111I1l1, n, n2, n3, n4, illlIl11I1lI1I111, 1.0f, n9, my.ll11IIII11lI1Il1llllI1lI(), n5);
        }
        this.alphaByte = Math.clamp((int)((b ? n5 : (n5 * 0.55f)) * 255.0f + 0.5f), 0, 255);
        if (this.alphaByte <= 2) {
            return;
        }
        this.foliageOn = (mf.isEnabled() && mf.RotationManager(0));
        this.light(illlIl11I1lI1I111, b);
        if (n9 > 0.001f) {
            final float n10 = 1.0f + n9 * 0.9f;
            this.lightR *= n10 * (0.92f + 0.08f * illlIl11I1lI1I111.ajc[0]);
            this.lightG *= n10 * (0.92f + 0.08f * illlIl11I1lI1I111.ajc[1]);
            this.lightB *= n10 * (0.92f + 0.08f * illlIl11I1lI1I111.ajc[2]);
        }
        this.bakeColors();
        final float n11 = (b && illlIl11I1lI1I111.ajz) ? Math.min(1.0f, illlIl11I1lI1I111.ajt) : 0.0f;
        this.wetLevel = ((b && !illlIl11I1lI1I111.ajz) ? Math.clamp(illlIl11I1lI1I111.ajt, 0.0f, 1.0f) : 0.0f);
        final float n12 = n3 / 11.6f;
        final float n13 = n2 + n4 * 0.66f + (1.0f - n6) * 14.0f;
        final float n14 = 34.0f + n7 + (b ? ((float)Math.sin(this.clock * 0.23) * 3.5f) : 0.0f);
        final MatrixStack illI1l1l1 = lIl1lllI1IlIl11lI1llllIll.IllI1l1l1(ilIlll1llI1I11l11l111I1l1, n + n3 / 2.0f, n13, n12, 24.0f, n14);
        this.batch.IlIlII1l1lI1I1l1III1llllI1111(-24.0f, n14, 1.0f);
        try {
            this.drawBlocks(n14, n11);
        }
        finally {
            this.wetLevel = 0.0f;
        }
        if (mf.isEnabled() && mf.RotationManager(2) && n11 < 0.5f) {
            this.drawCarpet(this.weights[III1l1lIl1lI1Il11l1.aag.ordinal()]);
        }
        if (b) {
            this.drawPuddles(illlIl11I1lI1I111);
            this.drawWeatherAir(illlIl11I1lI1I111, n9, n5);
        }
        this.batch.l1lll11l1l(illI1l1l1);
    }
    
    private void drawBlocks(final float n, final float n2) {
        final double radians = Math.toRadians(n);
        final double sin = Math.sin(radians);
        final double cos = Math.cos(radians);
        final boolean b = sin < -0.001;
        final boolean b2 = sin > 0.001;
        final boolean b3 = cos > 0.001;
        final boolean b4 = cos < -0.001;
        final float n3 = 0.14f * n2;
        final boolean b5 = n3 > 0.002f;
        final float min = Math.min(1.0f, n2 * 1.4f);
        final int grade = this.grade(15988731, 1.0f);
        final int grade2 = this.grade(9068091, 1.0f);
        for (int i = 0; i < SeasonPreview.faceCount; ++i) {
            final byte b6 = SeasonPreview.faceDir[i];
            if ((b6 != 1 || b) && (b6 != 2 || b2) && (b6 != 3 || b3)) {
                if (b6 != 4 || b4) {
                    final int n4 = SeasonPreview.faceVoxel[i];
                    final byte b7 = SeasonPreview.VOXELS[n4];
                    final int voxelX = voxelX(n4);
                    final int voxelY = voxelY(n4);
                    final int voxelZ = voxelZ(n4);
                    int shade = this.colors[n4];
                    if (this.wetLevel > 0.002f) {
                        shade = shade(shade, 1.0f - this.wetLevel * (isLeaves(b7) ? 0.12f : 0.3f));
                    }
                    final double n5 = voxelX - 0.5;
                    final double n6 = voxelX + 0.5;
                    final double n7 = voxelZ - 0.5;
                    final double n8 = voxelZ + 0.5;
                    final double n9 = voxelY;
                    final double n10 = voxelY + 1.0;
                    if (b6 == 0) {
                        final boolean b8 = b5 && (b7 == 1 || isLeaves(b7));
                        final double n11 = b8 ? (n10 + n3) : n10;
                        final int n12 = b8 ? mix(shade, grade, min) : shade;
                        this.batch.II1Il11l111II11IIl(n5, n11, n7, n6, n11, n7, n6, n11, n8, n5, n11, n8, n12, n12, n12, n12);
                        if (b8) {
                            final byte b9 = SeasonPreview.faceSkirt[i];
                            for (int j = 1; j <= 4; ++j) {
                                if ((b9 & 1 << j) != 0x0 && (j != 1 || b) && (j != 2 || b2) && (j != 3 || b3)) {
                                    if (j != 4 || b4) {
                                        final int shade2 = shade(mix(shade, grade, min), (j == 1 || j == 2) ? 0.86f : 0.93f);
                                        this.side(j, n5, n6, n7, n8, n10, n11, shade2, shade2);
                                    }
                                }
                            }
                        }
                    }
                    else {
                        final float n13 = (b6 == 1 || b6 == 2) ? 0.62f : 0.8f;
                        if (b7 == 1) {
                            final double n14 = n10 - 0.22;
                            final int shade3 = shade(grade2, n13);
                            this.side(b6, n5, n6, n7, n8, n9, n14, shade(shade3, 0.88f), shade3);
                            final int shade4 = shade(b5 ? mix(shade, grade, min) : shade, n13 * 0.92f);
                            this.side(b6, n5, n6, n7, n8, n14, n10, shade4, shade4);
                        }
                        else {
                            final int shade5 = shade(shade, n13);
                            this.side(b6, n5, n6, n7, n8, n9, n10, shade(shade5, 0.88f), shade5);
                            if (b7 == 5 && SeasonPreview.SPECKLE[n4] > 0.35f) {
                                this.birchMark(b6, n5, n6, n7, n8, n9, n4, n13);
                            }
                        }
                    }
                }
            }
        }
    }
    
    private void accumulate(final int n, final float n2) {
        this.mixR += (n >> 16 & 0xFF) * n2;
        this.mixG += (n >> 8 & 0xFF) * n2;
        this.mixB += (n & 0xFF) * n2;
    }
    
    private void motes(final int n, final float n2, final int n3, final float n4, final float n5, final int n6) {
        for (int i = 0; i < n; ++i) {
            final float n7 = -3.8f + 7.6f * JumpCircleRenderer.II1Il11l111II11IIl(104062931554574L, i, n6);
            final float n8 = -3.8f + 7.6f * JumpCircleRenderer.II1Il11l111II11IIl(104062931554574L, i, n6 + 1);
            final float n9 = 0.5f + 3.6f * JumpCircleRenderer.II1Il11l111II11IIl(104062931554574L, i, n6 + 2);
            final float n10 = JumpCircleRenderer.II1Il11l111II11IIl(104062931554574L, i, n6 + 3) * 6.28f;
            final double n11 = this.clock * (0.25 + 0.2 * JumpCircleRenderer.II1Il11l111II11IIl(104062931554574L, i, n6 + 4));
            this.batch.II1Il11l111II11IIl(n7 + Math.sin(n11 + n10) * 0.7, n9 + Math.sin(n11 * 1.7 + n10 * 2.0) * 0.35, n8 + Math.cos(n11 * 0.8 + n10) * 0.7, n4, n3, n2 * n5 * (0.55f + 0.45f * (float)Math.sin(this.clock * 2.3 + n10 * 3.0)));
        }
    }
    
    private void petals(final int n, final float n2, final float n3, final float n4) {
        for (int i = 0; i < n; ++i) {
            final float n5 = 6.5f + 3.0f * JumpCircleRenderer.II1Il11l111II11IIl(104062931554574L, i, 20);
            final double a = this.clock / n5 + JumpCircleRenderer.II1Il11l111II11IIl(104062931554574L, i, 21);
            final long n6 = (long)Math.floor(a);
            final float n7 = (float)(a - n6);
            final long n8 = 0xB75FC382850B2L ^ n6 * 7146057691288625177L ^ i * -7046029254386353131L;
            final float[] array = SeasonPreview.CROWNS[(int)(JumpCircleRenderer.II1Il11l111II11IIl(n8, i, 2) * 2.0f) % 2];
            final double n9 = JumpCircleRenderer.II1Il11l111II11IIl(n8, i, 3) * 3.141592653589793 * 2.0;
            final double n10 = array[4] * (0.4 + 0.65 * JumpCircleRenderer.II1Il11l111II11IIl(n8, i, 4));
            final double n11 = array[0] + Math.cos(n9) * n10;
            final double n12 = array[1] + Math.sin(n9) * n10;
            final double n13 = array[2] + JumpCircleRenderer.II1Il11l111II11IIl(n8, i, 5) * 1.2;
            final float n14 = n7 * n5;
            final float ground = groundAt(n11 + n3 * 0.7 * n5, n12 + n4 * 0.7 * n5);
            final double n15 = Float.isNaN(ground) ? -9.0 : (ground + 0.03);
            final float n16 = JumpCircleRenderer.II1Il11l111II11IIl(n8, i, 6) * 6.28f;
            this.batch.II1Il11l111II11IIl(n11 + n3 * 0.7 * n14 + Math.sin(n14 * 1.3f + n16) * 0.5, n13 + (n15 - n13) * Math.min(1.0f, n7 * 1.08f), n12 + n4 * 0.7 * n14 + Math.cos(n14 * 1.1f + n16) * 0.3, 0.09f + 0.04f * JumpCircleRenderer.II1Il11l111II11IIl(n8, i, 8), n14 * 0.8f + n16, withAlpha(this.grade(IIIlI1lI11l1111IlIl11.II1Il11l111II11IIl(III1l1lIl1lI1Il11l1.aae, n11, n12, n8), 1.0f), n2 * fadeInOut(n7, 0.08f, 0.85f)));
        }
    }
    
    private void light(final l1111IIIII1l l1111IIIII1l, final boolean b) {
        final float smoothstep = smoothstep(0.1f, 0.6f, l1111IIIII1l.ajl);
        final float lerp = lerp(0.62f, 1.0f, smoothstep);
        final float lerp2 = lerp(0.68f, 1.0f, smoothstep);
        final float lerp3 = lerp(0.92f, 1.0f, smoothstep);
        float n = 0.0f;
        float n2 = 0.0f;
        float n3 = 0.0f;
        for (int i = 0; i < SeasonPreview.SEASONS.length; ++i) {
            final float n4 = this.weights[i];
            switch (SeasonPreview.SEASONS[i]) {
                case aad: {
                    n += 0.95f * n4;
                    n2 += 0.99f * n4;
                    n3 += 1.07f * n4;
                    break;
                }
                case aae: {
                    n += 1.0f * n4;
                    n2 += 1.02f * n4;
                    n3 += 0.97f * n4;
                    break;
                }
                case aaf: {
                    n += 1.06f * n4;
                    n2 += 1.01f * n4;
                    n3 += 0.9f * n4;
                    break;
                }
                case aag: {
                    n += 1.05f * n4;
                    n2 += 0.98f * n4;
                    n3 += 0.9f * n4;
                    break;
                }
            }
        }
        if (b) {
            this.lightR = lerp * n * l1111IIIII1l.ajh[0] * l1111IIIII1l.aji;
            this.lightG = lerp2 * n2 * l1111IIIII1l.ajh[1] * l1111IIIII1l.aji;
            this.lightB = lerp3 * n3 * l1111IIIII1l.ajh[2] * l1111IIIII1l.aji;
            this.saturation = l1111IIIII1l.ajj;
        }
        else {
            this.lightR = 0.92f;
            this.lightG = 0.92f;
            this.lightB = 0.95f;
            this.saturation = 0.18f;
        }
    }
    
    private static float smoothstep(final float n, final float n2, final float n3) {
        final float clamp = Math.clamp((n3 - n) / (n2 - n), 0.0f, 1.0f);
        return clamp * clamp * (3.0f - 2.0f * clamp);
    }
    
    private void fogBanks(final float n, final l1111IIIII1l l1111IIIII1l, final float n2, final float n3, final boolean b) {
        final int grade = this.grade(b ? -1380106 : (l1111IIIII1l.ajD | 0xFF000000), 1.0f);
        for (int min = Math.min(36, Math.round(14.0f + 14.0f * n)), i = 0; i < min; ++i) {
            final double n4 = this.clock * (0.12 + 0.1 * JumpCircleRenderer.II1Il11l111II11IIl(104062931554574L, i, 100));
            final double n5 = -6.0 + 12.0 * JumpCircleRenderer.II1Il11l111II11IIl(104062931554574L, i, 101) + n2 * n4;
            final double n6 = -6.0 + 12.0 * JumpCircleRenderer.II1Il11l111II11IIl(104062931554574L, i, 102) + n3 * n4;
            final double wrapRange = wrapRange(n5, -7.0, 7.0);
            final double wrapRange2 = wrapRange(n6, -7.0, 7.0);
            final float ground = groundAt(wrapRange, wrapRange2);
            this.batch.l1I1IlllIlI(wrapRange, (Float.isNaN(ground) ? -0.5 : ground) + 0.2 + 1.4 * JumpCircleRenderer.II1Il11l111II11IIl(104062931554574L, i, 103), wrapRange2, 1.4f + 1.8f * JumpCircleRenderer.II1Il11l111II11IIl(104062931554574L, i, 104), grade, Math.min(0.55f, n * 0.32f * (0.75f + 0.25f * (float)Math.sin(this.clock * 0.4 + i))));
        }
    }
}
