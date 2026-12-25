/*
 * Decompiled with CFR 0.152.
 */
package org.zenith;

import java.util.ArrayList;
import java.util.List;
import net.minecraft.client.MinecraftClient;
import net.minecraft.entity.LivingEntity;
import net.minecraft.entity.mob.HostileEntity;
import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.particle.ParticleEffect;
import net.minecraft.particle.ParticleTypes;
import net.minecraft.util.math.Box;
import net.minecraft.util.math.MathHelper;
import net.minecraft.util.math.Vec3d;
import net.minecraft.util.math.random.Random;
import org.zenith.I111ll1lI1;
import org.zenith.l111lIIIIIll11lI1l1lI1llIII;
import org.zenith.l1lll11l1l;
import org.zenith.lII1llI1Ill1lllIlll11ll11I1l;
import org.zenith.lIIIIIll1I1I1I;
import org.zenith.lIl1ll1IIIl11IIll1Il1lll1I1;
import org.zenith.WardrobeItem;
import org.zenith.llllII11l1111IlI1l;

public final class I1I11lllIlIIII1IlIII1l11l {
    private static final MinecraftClient I11I11IllIlIlIllI1IIlII11Il1;
    private static final int lIlIIIl11llIII = 600;
    private static final double lllI1Il11lI1l111I1I1llIlIllI = 12.0;
    final WardrobeItem IIlII1l1lIllIl;
    final lIIIIIll1I1I1I II1IIllII1I111l111I1III;
    final lIIIIIll1I1I1I.l1IIl11lI II1I1lIlI1ll1lIIlII111;
    final I111ll1lI1 ll1I11I1Il1IlI11IIIl11l11l;
    final lII1llI1Ill1lllIlll11ll11I1l IlIl1ll1IIl1IlllIl11llIIl11I = new lII1llI1Ill1lllIlll11ll11I1l();
    private double lIIIl1l11IIlIll1;
    private boolean Illlll1l1I;
    private boolean running;
    final lIl1ll1IIIl11IIll1Il1lll1I1 IlllII11Illl = new lIl1ll1IIIl11IIll1Il1lll1I1();
    final Random Illl1llIll1II1l1I1I11lI = Random.create();
    private int ticks;
    private int IIll1l1lllIIll1lIll1;
    private Vec3d IlIlI1Il1I1llllI1;
    private float IllllIIIll1II1Il1lIl1II;
    private float IIl1111IlllI1Il1Il1II11l111I;
    private int I11I1llI1Ill1lIII1;
    private int ll1llIIIl111II11I1llI1llll111I = 60;
    private int llIlIl111IlI = 40;
    private int II111lIIllIIllII1;
    private int I1I11lIlIl11;
    private int lll11I1lIII1Il1lll1lI1I1lll111;
    private int III1lI111IllI;
    private boolean lI1l1IIlIll1ll1IlIlI11I;
    private int l1l111111IIlll1ll;
    private int l1l1lIl1llI11l1lII1l11l11I1;
    private boolean ll1I1II11llI1l1IIlI111IlIIl1;
    private Vec3d l1lIlI11I11IIlIl1ll1llI1Il;
    private int lll1lIlllIlIl11;
    private float alpha = 1.0f;
    private float lIlII1II1l1IIlll11Il1;
    private float[] lIlI1111llIll11IlIll = new float[0];
    private float Il111l1lII11;
    private float I1lIl11lIIllI111IIIl11l1;
    private String I1l1l1llIll11I1lI = "";
    private int IlIIl11l1lllII1I11l;
    private int I11lIl1lIllI1lII1llIl = 120;
    private Vec3d I1lIIIIIllIlIIlI1II1l1llll1I;
    private double lIllIIIIlIl111Ill1II;
    private boolean I11IIIlIl11Ill1111111I;
    private float lll1I1II1l1llI1ll1;
    private float III11IIIIl1l1ll1I1lll1Il1l1l1;
    private Vec3d ll11IIIlII11llIIlIII1lll111;
    long lll11llll1l;
    private static final int __avt = 23070;

    private void IllI1l1l1(PlayerEntity playerEntity, Vec3d vec3d, float f) {
        if (this.ll1I1II11llI1l1IIlI111IlIIl1) {
            return;
        }
        double range = this.ll1I11I1Il1IlI11IIIl11l11l.I1IIl1l1I - vec3d.x;
        double d2 = this.ll1I11I1Il1IlI11IIIl11l11l.I11IlIIlI11l111lIIlIl1lIl - vec3d.y;
        double d3 = this.ll1I11I1Il1IlI11IIIl11l11l.lIlIlI1l11lI1ll1lIll1I - vec3d.z;
        double d4 = Math.sqrt(range * range + d2 * d2 + d3 * d3);
        if (this.llIlIl111IlI == 0 && playerEntity.isSneaking() && d4 < 2.6 && this.IlIl1ll1IIl1IlllIl11llIIl11I.l1I1IlllIlI(this.II1IIllII1I111l111I1III, "happy", f)) {
            this.II1Il11l111II11IIl(ParticleTypes.HEART, 3, 0.35, 0.05);
            this.llIlIl111IlI = 120;
            this.ll1llIIIl111II11I1llI1llll111I = Math.max(this.ll1llIIIl111II11I1llI1llll111I, 40);
            return;
        }
        if (this.ll1llIIIl111II11I1llI1llll111I == 0 && d4 < 5.5) {
            Vec3d vec3d2;
            Vec3d vec3d3 = playerEntity.getEyePos();
            Vec3d vec3d4 = playerEntity.getRotationVec(1.0f);
            if (vec3d4.dotProduct(vec3d2 = new Vec3d(this.ll1I11I1Il1IlI11IIIl11l11l.I1IIl1l1I - vec3d3.x, this.ll1I11I1Il1IlI11IIIl11l11l.I11IlIIlI11l111lIIlIl1lIl + this.ll1I11I1Il1IlI11IIIl11l11l.IIl1I1II1lIll11111l11llI1ll1 * 0.5 - vec3d3.y, this.ll1I11I1Il1IlI11IIIl11l11l.lIlIlI1l11lI1ll1lIll1I - vec3d3.z).normalize()) > 0.975 && this.IlIl1ll1IIl1IlllIl11llIIl11I.l1I1IlllIlI(this.II1IIllII1I111l111I1III, "react", f)) {
                this.ll1llIIIl111II11I1llI1llll111I = 160;
            }
        }
    }

    private List<String> l1I1lllIll11() {
        if (!this.II1I1lIlI1ll1lIIlII111.l1I1lllIll11().isEmpty()) {
            return this.II1I1lIlI1ll1lIIlII111.l1I1lllIll11();
        }
        return switch (this.II1I1lIlI1ll1lIIlII111.l1l1I1l1Illll1l11llIIl11l()) {
            case lIIIIIll1I1I1I.lIIl11l111lIIl1ll.lIlI1III1I1IlI1llllI -> List.of("orbit", "sit", "play");
            case lIIIIIll1I1I1I.lIIl11l111lIIl1ll.llI11III1llI1llI1I1IlII1 -> List.of("orbit", "wander", "play");
            case lIIIIIll1I1I1I.lIIl11l111lIIl1ll.IlIIl11lIIlll11 -> List.of("pace", "sit", "wander", "play");
            case lIIIIIll1I1I1I.lIIl11l111lIIl1ll.l11l11IllI -> List.of("sit", "lie", "wander");
            default -> List.of("pace", "sit", "lie", "wander", "play");
        };
    }

    private void II1Il11l111II11IIl(PlayerEntity playerEntity, Vec3d vec3d, boolean bl, boolean bl2, float f) {
        boolean bl3;
        this.lll1I1II1l1llI1ll1 = Math.min(1.0f, this.lll1I1II1l1llI1ll1 + 0.16f);
        --this.IlIIl11l1lllII1I11l;
        Vec3d vec3d2 = this.l1I1IlllIlI(playerEntity, vec3d, playerEntity.bodyYaw);
        this.ll1I11I1Il1IlI11IIIl11l11l.I1IIl1l1I = this.ll1I11I1Il1IlI11IIIl11l11l.l11I1lIll1III = vec3d2.x;
        this.ll1I11I1Il1IlI11IIIl11l11l.I11IlIIlI11l111lIIlIl1lIl = this.ll1I11I1Il1IlI11IIIl11l11l.l1l1ll1IIlll1lIIl11I1II1lll = vec3d2.y;
        this.ll1I11I1Il1IlI11IIIl11l11l.lIlIlI1l11lI1ll1lIll1I = this.ll1I11I1Il1IlI11IIIl11l11l.l11I11lIII1I1 = vec3d2.z;
        this.ll1I11I1Il1IlI11IIIl11l11l.Il11l1Il11 = this.ll1I11I1Il1IlI11IIIl11l11l.lI111llIlIlI1IIIlIl1l = playerEntity.bodyYaw;
        this.ll1I11I1Il1IlI11IIIl11l11l.Il1I11Il11I1IIIlI111IlI1 = 0.0;
        boolean bl4 = bl3 = !playerEntity.isOnGround() && !playerEntity.hasVehicle() && !playerEntity.isTouchingWater();
        if (this.IlIIl11l1lllII1I11l <= 0 || bl || bl2 || bl3 || playerEntity.isDead()) {
            this.I11IIIlIl11Ill1111111I = false;
            this.lll1I1II1l1llI1ll1 = 0.0f;
            this.III11IIIIl1l1ll1I1lll1Il1l1l1 = 0.0f;
            double range = Math.toRadians((double)playerEntity.bodyYaw + (this.I11I1llI1Ill1lIII1 > 0 ? -90.0 : 90.0));
            this.ll1I11I1Il1IlI11IIIl11l11l.l1lIll1l1III1I = -Math.sin(range) * 0.12;
            this.ll1I11I1Il1IlI11IIIl11l11l.IlI1l1Il1l1Ill1Ill1IlIIlll = Math.cos(range) * 0.12;
            this.ll1I11I1Il1IlI11IIIl11l11l.l1IlllIlI1IIIlll1llI11I1IIII = 0.18;
            this.ll1I11I1Il1IlI11IIIl11l11l.IIIlIIllI1I1lI111I11lIl1lIIl = false;
            this.l1I1I1l1lI11l111I1lI111llll1l();
            this.IlIl1ll1IIl1IlllIl11llIIl11I.l1I1IlllIlI(this.II1IIllII1I111l111I1III, "react", f);
            return;
        }
        this.ll1I11I1Il1IlI11IIIl11l11l.lII1lI1lII1l11IIllIllII += (0.0f - this.ll1I11I1Il1IlI11IIIl11l11l.lII1lI1lII1l11IIllIllII) * 0.2f;
        this.IlI11II1l1Ill1lllIl1(f);
    }

    private void II1Il11l111II11IIl(ParticleEffect particleEffect, double range, double d2, double d3, double d4, double d5, double d6) {
        if (l111lIIIIIll11lI1l1lI1llIII.enabled()) {
            l111lIIIIIll11lI1l1lI1llIII.l1I1IlllIlI(particleEffect, range, d2, d3, d4, d5, d6);
        }
    }

    float llI1l111111I1lll1IIl11lllIIl1(float f) {
        return MathHelper.clamp(MathHelper.lerp(f, this.III11IIIIl1l1ll1I1lll1Il1l1l1, this.lll1I1II1l1llI1ll1), 0.0f, 1.0f);
    }

    private Vec3d II1Il11l111II11IIl(PlayerEntity playerEntity, Vec3d vec3d) {
        double range = Math.toRadians(playerEntity.bodyYaw);
        double d2 = vec3d.x + Math.sin(range) * 1.25 - Math.cos(range) * 0.9 * (double)this.I11I1llI1Ill1lIII1;
        double d3 = vec3d.z - Math.cos(range) * 1.25 - Math.sin(range) * 0.9 * (double)this.I11I1llI1Ill1lIII1;
        return new Vec3d(d2, vec3d.y + (this.ll1I11I1Il1IlI11IIIl11l11l.l1lllllII11I1I1III1II() ? (double)this.II1I1lIlI1ll1lIIlII111.hover() : 0.0), d3);
    }

    private static int __aetherealVaultGate() {
        return 23070;
    }

    private void l1I1I1l1lI11l111I1lI111llll1l() {
        if (this.I1l1l1llIll11I1lI.isEmpty()) {
            return;
        }
        this.I1l1l1llIll11I1lI = "";
        this.I1lIIIIIllIlIIlI1II1l1llll1I = null;
        this.I11lIl1lIllI1lII1llIl = 70 + this.Illl1llIll1II1l1I1I11lI.nextInt(160);
    }

    void II1Il11l111II11IIl(float f, float[] fArray) {
        if (!l111lIIIIIll11lI1l1lI1llIII.enabled() || I1I11lllIlIIII1IlIII1l11l.I11I11IllIlIlIllI1IIlII11Il1.player == null || I1I11lllIlIIII1IlIII1l11l.I11I11IllIlIlIllI1IIlII11Il1.player.squaredDistanceTo(this.ll1I11I1Il1IlI11IIIl11l11l.I1IIl1l1I, this.ll1I11I1Il1IlI11IIIl11l11l.I11IlIIlI11l111lIIlIl1lIl, this.ll1I11I1Il1IlI11IIIl11l11l.lIlIlI1l11lI1ll1lIll1I) > 1600.0) {
            return;
        }
        if (this.II1I1lIlI1ll1lIIlII111.I1III11IIlllIII1() != null && this.ll1I11I1Il1IlI11IIIl11l11l.Il1I11Il11I1IIIlI111IlI1 > 1.2) {
            this.Il111l1lII11 += f * 8.0f;
            while (this.Il111l1lII11 >= 1.0f) {
                this.Il111l1lII11 -= 1.0f;
                this.II1Il11l111II11IIl(this.II1I1lIlI1ll1lIIlII111.I1III11IIlllIII1(), this.ll1I11I1Il1IlI11IIIl11l11l.I1IIl1l1I + (this.Illl1llIll1II1l1I1I11lI.nextDouble() - 0.5) * 0.2, this.ll1I11I1Il1IlI11IIIl11l11l.I11IlIIlI11l111lIIlIl1lIl + 0.1, this.ll1I11I1Il1IlI11IIIl11l11l.lIlIlI1l11lI1ll1lIll1I + (this.Illl1llIll1II1l1I1I11lI.nextDouble() - 0.5) * 0.2, 0.0, 0.01, 0.0);
            }
        }
        if (this.II1IIllII1I111l111I1III.I1I111l111l1ll1I1I11II1.isEmpty()) {
            return;
        }
        if (this.lIlI1111llIll11IlIll.length != this.II1IIllII1I111l111I1III.I1I111l111l1ll1I1I11II1.size()) {
            this.lIlI1111llIll11IlIll = new float[this.II1IIllII1I111l111I1III.I1I111l111l1ll1I1I11II1.size()];
        }
        for (int i = 0; i < this.II1IIllII1I111l111I1III.I1I111l111l1ll1I1I11II1.size(); ++i) {
            boolean bl;
            lIIIIIll1I1I1I.l1lll11l1l l1lll11l1l2 = this.II1IIllII1I111l111I1III.I1I111l111l1ll1I1I11II1.get(i);
            switch (l1lll11l1l2.lII1l1IIl111IlIl1l11I()) {
                case II1llIIIlIllI1111II1I11I11: {
                    boolean bl2;
                    if (this.ll1I11I1Il1IlI11IIIl11l11l.Il1I11Il11I1IIIlI111IlI1 > 0.6) {
                        bl2 = true;
                        break;
                    }
                    bl2 = false;
                    break;
                }
                case I1I1Il1Il11: {
                    boolean bl2;
                    if (this.ll1I11I1Il1IlI11IIIl11l11l.Il1I11Il11I1IIIlI111IlI1 <= 0.6) {
                        bl2 = true;
                        break;
                    }
                    bl2 = false;
                    break;
                }
                case l1l1IIIlII11IllI11I11IlI1lI: {
                    boolean bl2;
                    if (!this.ll1I11I1Il1IlI11IIIl11l11l.IIIlIIllI1I1lI111I11lIl1lIIl) {
                        bl2 = true;
                        break;
                    }
                    bl2 = false;
                    break;
                }
                default: {
                    boolean bl2 = bl = true;
                }
            }
            if (!bl || this.ll1I1II11llI1l1IIlI111IlIIl1) continue;
            int n = i;
            this.lIlI1111llIll11IlIll[n] = this.lIlI1111llIll11IlIll[n] + l1lll11l1l2.IlI1l1lllIIIIl1ll11l() * f;
            while (this.lIlI1111llIll11IlIll[i] >= 1.0f) {
                int n2 = i;
                this.lIlI1111llIll11IlIll[n2] = this.lIlI1111llIll11IlIll[n2] - 1.0f;
                Vec3d vec3d = llllII11l1111IlI1l.II1Il11l111II11IIl(this, fArray, l1lll11l1l2.l1l1II1I1ll11l1IlI1lI11l1(), l1lll11l1l2.WeatherRenderer(), l1lll11l1l2.WeatherPresets(), l1lll11l1l2.lIl111lll1llIlI());
                double range = l1lll11l1l2.I111IlIIlI1I1II11();
                this.II1Il11l111II11IIl(l1lll11l1l2.l1l1lllII1lII1l1IllI1(), vec3d.x + (this.Illl1llIll1II1l1I1I11lI.nextDouble() - 0.5) * range, vec3d.y + (this.Illl1llIll1II1l1I1I11lI.nextDouble() - 0.5) * range, vec3d.z + (this.Illl1llIll1II1l1I1I11lI.nextDouble() - 0.5) * range, l1lll11l1l2.IIlIl1111II1111llIIIl11IlI1l(), l1lll11l1l2.llIII1I1IIlIlIlllIl11lIll111II(), (double)l1lll11l1l2.llIlIl11ll1II1llllI1I1111I11l1());
            }
        }
    }

    private void II1Il11l111II11IIl(ParticleEffect particleEffect, int n, double range) {
        double d2 = Math.toRadians((double)this.ll1I11I1Il1IlI11IIIl11l11l.Il11l1Il11 + 90.0);
        double d3 = this.ll1I11I1Il1IlI11IIIl11l11l.I1IIl1l1I + Math.cos(d2) * 0.25;
        double d4 = this.ll1I11I1Il1IlI11IIIl11l11l.lIlIlI1l11lI1ll1lIll1I + Math.sin(d2) * 0.25;
        for (int i = 0; i < n; ++i) {
            this.II1Il11l111II11IIl(particleEffect, d3, this.ll1I11I1Il1IlI11IIIl11l11l.I11IlIIlI11l111lIIlIl1lIl + this.ll1I11I1Il1IlI11IIIl11l11l.IIl1I1II1lIll11111l11llI1ll1 * 0.6, d4, Math.cos(d2) * range + (this.Illl1llIll1II1l1I1I11lI.nextDouble() - 0.5) * range, this.Illl1llIll1II1l1I1I11lI.nextDouble() * range * 0.5, Math.sin(d2) * range + (this.Illl1llIll1II1l1I1I11lI.nextDouble() - 0.5) * range);
        }
    }

    private void IlI11II1l1Ill1lllIl1(float f) {
        this.lIIIl1l11IIlIll1 += (this.ll1I11I1Il1IlI11IIIl11l11l.Il1I11Il11I1IIIlI111IlI1 - this.lIIIl1l11IIlIll1) * 0.3;
        if (this.Illlll1l1I ? this.lIIIl1l11IIlIll1 < 0.3 : this.lIIIl1l11IIlIll1 > 0.85) {
            boolean bl = this.Illlll1l1I = !this.Illlll1l1I;
        }
        if (this.running ? this.lIIIl1l11IIlIll1 < 3.4 : this.lIIIl1l11IIlIll1 > 4.4) {
            this.running = !this.running;
        }
        this.running &= this.Illlll1l1I;
        String string = this.I11IIIlIl11Ill1111111I ? "perch" : (this.ll1I1II11llI1l1IIlI111IlIIl1 ? "sleep" : (this.I1l1l1llIll11I1lI.equals("sit") && !this.Illlll1l1I ? "sit" : (this.I1l1l1llIll11I1lI.equals("lie") && !this.Illlll1l1I ? "lie" : (this.ll1I11I1Il1IlI11IIIl11l11l.l1lllllII11I1I1III1II() ? (this.Illlll1l1I || this.I1l1l1llIll11I1lI.equals("orbit") ? "fly" : "idle") : (!this.ll1I11I1Il1IlI11IIIl11l11l.IIIlIIllI1I1lI111I11lIl1lIIl && Math.abs(this.ll1I11I1Il1IlI11IIIl11l11l.l1IlllIlI1IIIlll1llI11I1IIII) > 0.12 ? "jump" : (this.running ? "run" : (this.Illlll1l1I ? "walk" : "idle")))))));
        if (string.equals("walk")) {
            this.IlIl1ll1IIl1IlllIl11llIIl11I.IIIl1lIl1I1111llIlI1IIlIlI((float)MathHelper.clamp(this.lIIIl1l11IIlIll1 / 2.4, 0.55, 1.7));
        } else if (string.equals("run")) {
            this.IlIl1ll1IIl1IlllIl11llIIl11I.IIIl1lIl1I1111llIlI1IIlIlI((float)MathHelper.clamp(this.lIIIl1l11IIlIll1 / 5.2, 0.75, 1.6));
        } else if (string.equals("fly")) {
            this.IlIl1ll1IIl1IlllIl11llIIl11I.IIIl1lIl1I1111llIlI1IIlIlI((float)MathHelper.clamp(0.8 + this.lIIIl1l11IIlIll1 / 8.0, 0.8, 1.5));
        } else {
            this.IlIl1ll1IIl1IlllIl11llIIl11I.IIIl1lIl1I1111llIlI1IIlIlI(1.0f);
        }
        this.IlIl1ll1IIl1IlllIl11llIIl11I.II1Il11l111II11IIl(this.II1IIllII1I111l111I1III, string, f);
        if (string.equals("idle") && this.I1I11lIlIl11 == 0 && !this.IlIl1ll1IIl1IlllIl11llIIl11I.II1I1l1IlIIII1I111I1II()) {
            this.IlIl1ll1IIl1IlllIl11llIIl11I.l1I1IlllIlI(this.II1IIllII1I111l111I1III, "idle2", f);
            this.I1I11lIlIl11 = 200 + this.Illl1llIll1II1l1I1I11lI.nextInt(240);
        }
    }

    void II1Il11l111II11IIl(PlayerEntity playerEntity, LivingEntity livingEntity, double range, float f) {
        Vec3d vec3d = playerEntity.getEntityPos();
        if (!this.ll1I11I1Il1IlI11IIIl11l11l.l1lIll1lIII) {
            this.ll1I11I1Il1IlI11IIIl11l11l.II1Il11l111II11IIl(this.II1Il11l111II11IIl(playerEntity, vec3d));
            this.ll1I11I1Il1IlI11IIIl11l11l.Il11l1Il11 = this.ll1I11I1Il1IlI11IIIl11l11l.lI111llIlIlI1IIIlIl1l = playerEntity.bodyYaw;
            this.ll1I11I1Il1IlI11IIIl11l11l.l1lIll1lIII = true;
            this.IlIlI1Il1I1llllI1 = vec3d;
            this.I1lIl11lIIllI111IIIl11l1 = playerEntity.bodyYaw;
        }
        int n = this.ll1I11I1Il1IlI11IIIl11l11l.StoreManager(range);
        for (int i = 0; i < n; ++i) {
            this.II1Il11l111II11IIl(playerEntity, vec3d, livingEntity, f);
        }
    }

    private void Il1I11lll1I1IlI1lIl1() {
        this.I11IIIlIl11Ill1111111I = true;
        this.ll11IIIlII11llIIlIII1lll111 = new Vec3d(this.ll1I11I1Il1IlI11IIIl11l11l.I1IIl1l1I, this.ll1I11I1Il1IlI11IIIl11l11l.I11IlIIlI11l111lIIlIl1lIl, this.ll1I11I1Il1IlI11IIIl11l11l.lIlIlI1l11lI1ll1lIll1I);
        this.lll1I1II1l1llI1ll1 = 0.0f;
        this.III11IIIIl1l1ll1I1lll1Il1l1l1 = 0.0f;
        this.ll1I11I1Il1IlI11IIIl11l11l.IlI1l1Il1l1Ill1Ill1IlIIlll = 0.0;
        this.ll1I11I1Il1IlI11IIIl11l11l.l1IlllIlI1IIIlll1llI11I1IIII = 0.0;
        this.ll1I11I1Il1IlI11IIIl11l11l.l1lIll1l1III1I = 0.0;
    }

    float lI1IlllllIIl1l1II() {
        return this.I1l1l1llIll11I1lI.equals("head") ? 0.5f : 0.55f;
    }

    float lI1IIllllIIl1lllll1IIl1lI1() {
        if (__avt == 23070) {
            return this.lIlII1II1l1IIlll11Il1;
        }
        throw new IllegalStateException();
    }

    private Vec3d II1Il11l111II11IIl(Vec3d vec3d, double range, double d2, double d3) {
        double d4;
        if (range >= d2 && range <= d3) {
            return new Vec3d(this.ll1I11I1Il1IlI11IIIl11l11l.I1IIl1l1I, vec3d.y, this.ll1I11I1Il1IlI11IIIl11l11l.lIlIlI1l11lI1ll1lIll1I);
        }
        double d5 = this.ll1I11I1Il1IlI11IIIl11l11l.I1IIl1l1I - vec3d.x;
        double d6 = this.ll1I11I1Il1IlI11IIIl11l11l.lIlIlI1l11lI1ll1lIll1I - vec3d.z;
        double d7 = Math.sqrt(d5 * d5 + d6 * d6);
        if (d7 < 0.05) {
            d4 = Math.toRadians((double)this.I1lIl11lIIllI111IIIl11l1 + 90.0 * (double)this.I11I1llI1Ill1lIII1);
            d5 = -Math.sin(d4);
            d6 = Math.cos(d4);
            d7 = 1.0;
        }
        d4 = (d2 + d3) / 2.0 * 0.85;
        return new Vec3d(vec3d.x + d5 / d7 * d4, vec3d.y, vec3d.z + d6 / d7 * d4);
    }

    float I11II1ll1II1IllI() {
        if (__avt == 23070) {
            return this.alpha;
        }
        throw new IllegalStateException();
    }

    private void II1Il11l111II11IIl(String string, PlayerEntity playerEntity, Vec3d vec3d, boolean bl, float f) {
        if (this.II111lIIllIIllII1 > 0 || this.ll1I1II11llI1l1IIlI111IlIIl1 || bl || this.ll1I11I1Il1IlI11IIIl11l11l.Il1I11Il11I1IIIlI111IlI1 > 3.0 || string.isEmpty()) {
            return;
        }
        this.II111lIIllIIllII1 = 260 + this.Illl1llIll1II1l1I1I11lI.nextInt(260);
        boolean bl2 = this.IlIl1ll1IIl1IlllIl11llIIl11I.l1I1IlllIlI(this.II1IIllII1I111l111I1III, "quirk", f);
        switch (string) {
            case "sneeze_sparks": {
                this.II1Il11l111II11IIl(ParticleTypes.FLAME, 6, 0.12);
                this.II1Il11l111II11IIl(ParticleTypes.LAVA, 2, 0.05);
                break;
            }
            case "smoke_rings": {
                for (int i = 0; i < 10; ++i) {
                    double range = (double)i / 10.0 * Math.PI * 2.0;
                    this.II1Il11l111II11IIl(ParticleTypes.SMOKE, this.ll1I11I1Il1IlI11IIIl11l11l.I1IIl1l1I + Math.cos(range) * 0.2, this.ll1I11I1Il1IlI11IIIl11l11l.I11IlIIlI11l111lIIlIl1lIl + this.ll1I11I1Il1IlI11IIIl11l11l.IIl1I1II1lIll11111l11llI1ll1 + 0.2, this.ll1I11I1Il1IlI11IIIl11l11l.lIlIlI1l11lI1ll1lIll1I + Math.sin(range) * 0.2, 0.0, 0.03, 0.0);
                }
                break;
            }
            case "firefly_dance": {
                for (int i = 0; i < 8; ++i) {
                    double range = (double)i / 8.0 * Math.PI * 2.0;
                    this.II1Il11l111II11IIl(ParticleTypes.END_ROD, this.ll1I11I1Il1IlI11IIIl11l11l.I1IIl1l1I + Math.cos(range) * 0.6, this.ll1I11I1Il1IlI11IIIl11l11l.I11IlIIlI11l111lIIlIl1lIl + 0.4, this.ll1I11I1Il1IlI11IIIl11l11l.lIlIlI1l11lI1ll1lIll1I + Math.sin(range) * 0.6, -Math.sin(range) * 0.03, 0.02, Math.cos(range) * 0.03);
                }
                break;
            }
            case "scan_beam": {
                for (int i = 0; i < 10; ++i) {
                    double range = Math.toRadians(this.ll1I11I1Il1IlI11IIIl11l11l.Il11l1Il11 + 90.0f) + (double)(i - 5) * 0.12;
                    this.II1Il11l111II11IIl(ParticleTypes.ELECTRIC_SPARK, this.ll1I11I1Il1IlI11IIIl11l11l.I1IIl1l1I + Math.cos(range) * 1.2, this.ll1I11I1Il1IlI11IIIl11l11l.I11IlIIlI11l111lIIlIl1lIl + 0.2, this.ll1I11I1Il1IlI11IIIl11l11l.lIlIlI1l11lI1ll1lIll1I + Math.sin(range) * 1.2, 0.0, 0.0, 0.0);
                }
                break;
            }
            case "ghost_phase": {
                this.lll1lIlllIlIl11 = 60;
                break;
            }
            case "spore_puff": {
                this.II1Il11l111II11IIl(ParticleTypes.SPORE_BLOSSOM_AIR, 10, 0.4, 0.01);
                this.II1Il11l111II11IIl(ParticleTypes.MYCELIUM, 8, 0.3, 0.01);
                break;
            }
            case "head_spin": {
                break;
            }
            case "slime_bounce": {
                this.ll1I11I1Il1IlI11IIIl11l11l.lI11II1lI11llI1I1lIIl(0.75);
                this.lIlII1II1l1IIlll11Il1 = 1.0f;
                this.II1Il11l111II11IIl(ParticleTypes.ITEM_SLIME, 8, 0.3, 0.05);
                break;
            }
            case "catch_stars": {
                double range = this.Illl1llIll1II1l1I1I11lI.nextDouble() * Math.PI * 2.0;
                this.l1lIlI11I11IIlIl1ll1llI1Il = new Vec3d(vec3d.x + Math.cos(range) * 2.2, vec3d.y, vec3d.z + Math.sin(range) * 2.2);
                this.lll1lIlllIlIl11 = 40;
                for (int i = 0; i < 6; ++i) {
                    this.II1Il11l111II11IIl(ParticleTypes.END_ROD, this.l1lIlI11I11IIlIl1ll1llI1Il.x, this.l1lIlI11I11IIlIl1ll1llI1Il.y + 1.6 + (double)i * 0.2, this.l1lIlI11I11IIlIl1ll1llI1Il.z, 0.0, -0.08, 0.0);
                }
                break;
            }
            case "offer_flower": {
                this.l1lIlI11I11IIlIl1ll1llI1Il = new Vec3d(vec3d.x + (this.ll1I11I1Il1IlI11IIIl11l11l.I1IIl1l1I - vec3d.x) * 0.3, vec3d.y, vec3d.z + (this.ll1I11I1Il1IlI11IIIl11l11l.lIlIlI1l11lI1ll1lIll1I - vec3d.z) * 0.3);
                this.lll1lIlllIlIl11 = 50;
                this.II1Il11l111II11IIl(ParticleTypes.HAPPY_VILLAGER, 4, 0.3, 0.02);
                break;
            }
            case "bear_hug": {
                this.l1lIlI11I11IIlIl1ll1llI1Il = new Vec3d(vec3d.x + (this.ll1I11I1Il1IlI11IIIl11l11l.I1IIl1l1I - vec3d.x) * 0.2, vec3d.y, vec3d.z + (this.ll1I11I1Il1IlI11IIIl11l11l.lIlIlI1l11lI1ll1lIll1I - vec3d.z) * 0.2);
                this.lll1lIlllIlIl11 = 55;
                this.II1Il11l111II11IIl(ParticleTypes.HEART, 3, 0.15);
                break;
            }
            case "spooky_grin": {
                this.II1Il11l111II11IIl(ParticleTypes.SOUL_FIRE_FLAME, 6, 0.08);
                break;
            }
            case "rain_cloud": {
                for (int i = 0; i < 12; ++i) {
                    this.II1Il11l111II11IIl(ParticleTypes.FALLING_WATER, this.ll1I11I1Il1IlI11IIIl11l11l.I1IIl1l1I + (this.Illl1llIll1II1l1I1I11lI.nextDouble() - 0.5) * 0.5, this.ll1I11I1Il1IlI11IIIl11l11l.I11IlIIlI11l111lIIlIl1lIl + this.ll1I11I1Il1IlI11IIIl11l11l.IIl1I1II1lIll11111l11llI1ll1 + 0.3, this.ll1I11I1Il1IlI11IIIl11l11l.lIlIlI1l11lI1ll1lIll1I + (this.Illl1llIll1II1l1I1I11lI.nextDouble() - 0.5) * 0.5, 0.0, 0.0, 0.0);
                }
                break;
            }
            default: {
                if (bl2) break;
                this.II111lIIllIIllII1 = 400;
            }
        }
    }

    private void I1l1l1I1l11Il11IlI1() {
        if (this.ll1I1II11llI1l1IIlI111IlIIl1) {
            if (this.lll11I1lIII1Il1lll1lI1I1lll111 == 0) {
                this.II1Il11l111II11IIl(ParticleTypes.NOTE, this.ll1I11I1Il1IlI11IIIl11l11l.I1IIl1l1I, this.ll1I11I1Il1IlI11IIIl11l11l.I11IlIIlI11l111lIIlIl1lIl + this.ll1I11I1Il1IlI11IIIl11l11l.IIl1I1II1lIll11111l11llI1ll1 + 0.1, this.ll1I11I1Il1IlI11IIIl11l11l.lIlIlI1l11lI1ll1lIll1I, 0.3, 0.0, 0.0);
                this.lll11I1lIII1Il1lll1lI1I1lll111 = 70 + this.Illl1llIll1II1l1I1I11lI.nextInt(30);
            }
            return;
        }
    }

    private void II1Il11l111II11IIl(ParticleEffect particleEffect, int n, double range, double d2) {
        for (int i = 0; i < n; ++i) {
            this.II1Il11l111II11IIl(particleEffect, this.ll1I11I1Il1IlI11IIIl11l11l.I1IIl1l1I + (this.Illl1llIll1II1l1I1I11lI.nextDouble() - 0.5) * range, this.ll1I11I1Il1IlI11IIIl11l11l.I11IlIIlI11l111lIIlIl1lIl + this.ll1I11I1Il1IlI11IIIl11l11l.IIl1I1II1lIll11111l11llI1ll1 * 0.5 + (this.Illl1llIll1II1l1I1I11lI.nextDouble() - 0.5) * range, this.ll1I11I1Il1IlI11IIIl11l11l.lIlIlI1l11lI1ll1lIll1I + (this.Illl1llIll1II1l1I1I11lI.nextDouble() - 0.5) * range, (this.Illl1llIll1II1l1I1I11lI.nextDouble() - 0.5) * d2, this.Illl1llIll1II1l1I1I11lI.nextDouble() * d2, (this.Illl1llIll1II1l1I1I11lI.nextDouble() - 0.5) * d2);
        }
    }

    boolean llll11ll1I1lll() {
        return this.ll1I1II11llI1l1IIlI111IlIIl1;
    }

    private void II1Il11l111II11IIl(PlayerEntity playerEntity, Vec3d vec3d, float f) {
        ArrayList<String> arrayList = new ArrayList<String>();
        Object object = this.l1I1lllIll11().iterator();
        while (object.hasNext()) {
            String string;
            switch (string = object.next()) {
                case "sit": 
                case "lie": 
                case "wander": 
                case "play": 
                case "orbit": {
                    arrayList.add(string);
                    break;
                }
                case "shoulder": 
                case "head": {
                    if (!playerEntity.isOnGround() || playerEntity.isSprinting()) break;
                    arrayList.add(string);
                    break;
                }
            }
        }
        if (arrayList.isEmpty()) {
            this.I11lIl1lIllI1lII1llIl = 200;
            return;
        }
        this.I1l1l1llIll11I1lI = (String)arrayList.get(this.Illl1llIll1II1l1I1I11lI.nextInt(arrayList.size()));
        switch (this.I1l1l1llIll11I1lI) {
            case "sit": {
                this.IlIIl11l1lllII1I11l = 100 + this.Illl1llIll1II1l1I1I11lI.nextInt(140);
                break;
            }
            case "lie": {
                this.IlIIl11l1lllII1I11l = 160 + this.Illl1llIll1II1l1I1I11lI.nextInt(180);
                break;
            }
            case "orbit": {
                this.IlIIl11l1lllII1I11l = 120 + this.Illl1llIll1II1l1I1I11lI.nextInt(100);
                this.lIllIIIIlIl111Ill1II = Math.atan2(this.ll1I11I1Il1IlI11IIIl11l11l.lIlIlI1l11lI1ll1lIll1I - vec3d.z, this.ll1I11I1Il1IlI11IIIl11l11l.I1IIl1l1I - vec3d.x);
                break;
            }
            case "wander": {
                this.IlIIl11l1lllII1I11l = 140;
                double range = this.Illl1llIll1II1l1I1I11lI.nextDouble() * Math.PI * 2.0;
                double d2 = 1.3 + this.Illl1llIll1II1l1I1I11lI.nextDouble() * 1.6;
                this.I1lIIIIIllIlIIlI1II1l1llll1I = new Vec3d(vec3d.x + Math.cos(range) * d2, vec3d.y, vec3d.z + Math.sin(range) * d2);
                break;
            }
            case "play": {
                this.IlIIl11l1lllII1I11l = 50;
                if (this.IlIl1ll1IIl1IlllIl11llIIl11I.l1I1IlllIlI(this.II1IIllII1I111l111I1III, "play", f)) break;
                this.IlIl1ll1IIl1IlllIl11llIIl11I.l1I1IlllIlI(this.II1IIllII1I111l111I1III, "happy", f);
                break;
            }
            default: {
                this.IlIIl11l1lllII1I11l = 260 + this.Illl1llIll1II1l1I1I11lI.nextInt(340);
            }
        }
    }

    private void II11l11Ill1() {
        if (this.I11lIl1lIllI1lII1llIl > 0) {
            --this.I11lIl1lIllI1lII1llIl;
        }
        if (this.ll1llIIIl111II11I1llI1llll111I > 0) {
            --this.ll1llIIIl111II11I1llI1llll111I;
        }
        if (this.llIlIl111IlI > 0) {
            --this.llIlIl111IlI;
        }
        if (this.II111lIIllIIllII1 > 0) {
            --this.II111lIIllIIllII1;
        }
        if (this.I1I11lIlIl11 > 0) {
            --this.I1I11lIlIl11;
        }
        if (this.lll11I1lIII1Il1lll1lI1I1lll111 > 0) {
            --this.lll11I1lIII1Il1lll1lI1I1lll111;
        }
        if (this.l1l1lIl1llI11l1lII1l11l11I1 > 0) {
            --this.l1l1lIl1llI11l1lII1l11l11I1;
        }
        if (this.lll1lIlllIlIl11 > 0) {
            --this.lll1lIlllIlIl11;
            if (this.lll1lIlllIlIl11 == 0) {
                this.l1lIlI11I11IIlIl1ll1llI1Il = null;
            }
        }
    }

    Vec3d l1I1IlllIlI(PlayerEntity playerEntity, Vec3d vec3d, float f) {
        double range = Math.toRadians(f);
        boolean bl = this.I1l1l1llIll11I1lI.equals("head");
        double d2 = bl ? (playerEntity.isSneaking() ? 1.72 : 2.0) : (playerEntity.isSneaking() ? 1.24 : 1.5);
        double d3 = bl ? 0.0 : 0.31 * (double)this.I11I1llI1Ill1lIII1;
        double d4 = -Math.cos(range);
        double d5 = -Math.sin(range);
        double d6 = Math.sin(range) * 0.03;
        double d7 = -Math.cos(range) * 0.03;
        return new Vec3d(vec3d.x + d4 * d3 + d6, vec3d.y + d2, vec3d.z + d5 * d3 + d7);
    }

    private static double IllI1l1l1(double range, double d2, double d3, double d4) {
        double d5 = range - d3;
        double d6 = d2 - d4;
        return Math.sqrt(d5 * d5 + d6 * d6);
    }

    boolean I1l1I1I1l1() {
        return this.I11IIIlIl11Ill1111111I;
    }

    private void II1Il11l111II11IIl(PlayerEntity playerEntity, Vec3d vec3d, boolean bl, float f) {
        String string;
        switch (string = this.II1I1lIlI1ll1lIIlII111.IlIllllIII1I1II1lI11I1l11() == null ? "" : this.II1I1lIlI1ll1lIIlII111.IlIllllIII1I1II1lI11I1l11()) {
            case "hide_in_shell": {
                if (bl && !this.IlIl1ll1IIl1IlllIl11llIIl11I.Ill111l1IIIll1ll1IllI().equals("hide")) {
                    this.IlIl1ll1IIl1IlllIl11llIIl11I.l1I1IlllIlI(this.II1IIllII1I111l111I1III, "hide", f);
                    break;
                }
                if (bl || !this.IlIl1ll1IIl1IlllIl11llIIl11I.Ill111l1IIIll1ll1IllI().equals("hide")) break;
                this.IlIl1ll1IIl1IlllIl11llIIl11I.CosmeticsConfig(f);
                break;
            }
            case "ghost_phase": {
                float f2 = this.lll1lIlllIlIl11 > 0 ? 0.35f + 0.25f * MathHelper.sin((float)this.ticks * 0.6f) : 0.85f;
                this.alpha += (f2 - this.alpha) * 0.2f;
                break;
            }
            case "shadow_step": {
                double range = I1I11lllIlIIII1IlIII1l11l.IllI1l1l1(this.ll1I11I1Il1IlI11IIIl11l11l.I1IIl1l1I, this.ll1I11I1Il1IlI11IIIl11l11l.lIlIlI1l11lI1ll1lIll1I, vec3d.x, vec3d.z);
                if (!(range > 6.0) || this.II111lIIllIIllII1 != 0) break;
                this.II1Il11l111II11IIl(ParticleTypes.LARGE_SMOKE, 8, 0.3, 0.02);
                this.ll1I11I1Il1IlI11IIIl11l11l.II1Il11l111II11IIl(this.II1Il11l111II11IIl(playerEntity, vec3d));
                this.II1Il11l111II11IIl(ParticleTypes.SMOKE, 10, 0.3, 0.02);
                this.IlIl1ll1IIl1IlllIl11llIIl11I.l1I1IlllIlI(this.II1IIllII1I111l111I1III, "quirk", f);
                this.II111lIIllIIllII1 = 60;
                break;
            }
            case "ink_splash": {
                if (playerEntity.hurtTime == 9 && this.II111lIIllIIllII1 == 0) {
                    this.II1Il11l111II11IIl(ParticleTypes.SQUID_INK, 12, 0.35, 0.08);
                    this.IlIl1ll1IIl1IlllIl11llIIl11I.l1I1IlllIlI(this.II1IIllII1I111l111I1III, "quirk", f);
                    this.II111lIIllIIllII1 = 40;
                }
                if (this.ticks % 30 != 0 || this.ll1I1II11llI1l1IIlI111IlIIl1) break;
                this.II1Il11l111II11IIl(ParticleTypes.BUBBLE_POP, this.ll1I11I1Il1IlI11IIIl11l11l.I1IIl1l1I, this.ll1I11I1Il1IlI11IIIl11l11l.I11IlIIlI11l111lIIlIl1lIl + this.ll1I11I1Il1IlI11IIIl11l11l.IIl1I1II1lIll11111l11llI1ll1, this.ll1I11I1Il1IlI11IIIl11l11l.lIlIlI1l11lI1ll1lIll1I, 0.0, 0.02, 0.0);
                break;
            }
            default: {
                this.II1Il11l111II11IIl(string, playerEntity, vec3d, bl, f);
            }
        }
    }

    private void l1I1IIl111Il1l1l(double range, double d2, double d3) {
        for (int i = 0; i < 8; ++i) {
            this.II1Il11l111II11IIl(ParticleTypes.POOF, range + (this.Illl1llIll1II1l1I1I11lI.nextDouble() - 0.5) * 0.4, d2 + this.Illl1llIll1II1l1I1I11lI.nextDouble() * 0.4, d3 + (this.Illl1llIll1II1l1I1I11lI.nextDouble() - 0.5) * 0.4, 0.0, 0.02, 0.0);
        }
    }

    private boolean II1Il11l111II11IIl(Vec3d vec3d, double range) {
        if (I1I11lllIlIIII1IlIII1l11l.I11I11IllIlIlIllI1IIlII11Il1.world == null) {
            this.lI1l1IIlIll1ll1IlIlI11I = false;
            return false;
        }
        if (this.ticks >= this.l1l111111IIlll1ll) {
            this.l1l111111IIlll1ll = this.ticks + 10;
            this.lI1l1IIlIll1ll1IlIlI11I = !I1I11lllIlIIII1IlIII1l11l.I11I11IllIlIlIllI1IIlII11Il1.world.getEntitiesByClass(HostileEntity.class, new Box(vec3d, vec3d).expand(range), LivingEntity::isAlive).isEmpty();
        }
        return this.lI1l1IIlIll1ll1IlIlI11I;
    }

    private void II1Il11l111II11IIl(PlayerEntity playerEntity, Vec3d vec3d, LivingEntity livingEntity, float f) {
        boolean bl;
        boolean bl2;
        boolean bl3;
        double range;
        ++this.ticks;
        this.ll1I11I1Il1IlI11IIIl11l11l.begin();
        this.II11l11Ill1();
        this.III11IIIIl1l1ll1I1lll1Il1l1l1 = this.lll1I1II1l1llI1ll1;
        double d2 = vec3d.x - playerEntity.lastX;
        double d3 = vec3d.y - playerEntity.lastY;
        double d4 = vec3d.z - playerEntity.lastZ;
        double d5 = range = this.IlIlI1Il1I1llllI1 == null ? 0.0 : Math.sqrt(d2 * d2 + d4 * d4);
        if (range > 0.02 && this.IlIlI1Il1I1llllI1 != null) {
            float f2 = (float)Math.toDegrees(Math.atan2(d4, d2)) - 90.0f;
            this.I1lIl11lIIllI111IIIl11l1 += MathHelper.wrapDegrees(f2 - this.I1lIl11lIIllI111IIIl11l1) * 0.35f;
        }
        boolean bl4 = this.IlIlI1Il1I1llllI1 != null && d2 * d2 + d3 * d3 + d4 * d4 < 4.0E-4 && Math.abs(MathHelper.wrapDegrees(playerEntity.getYaw() - this.IllllIIIll1II1Il1lIl1II)) < 1.0f && Math.abs(playerEntity.getPitch() - this.IIl1111IlllI1Il1Il1II11l111I) < 1.0f;
        this.IlIlI1Il1I1llllI1 = vec3d;
        this.IllllIIIll1II1Il1lIl1II = playerEntity.getYaw();
        this.IIl1111IlllI1Il1Il1II11l111I = playerEntity.getPitch();
        this.IIll1l1lllIIll1lIll1 = bl4 ? this.IIll1l1lllIIll1lIll1 + 1 : 0;
        boolean bl5 = playerEntity.isSprinting() || range > 0.2;
        boolean bl6 = bl3 = range > 0.03;
        if (playerEntity.hurtTime > 0 || livingEntity != null && livingEntity.isAlive()) {
            this.III1lI111IllI = 60;
        } else if (this.III1lI111IllI > 0) {
            --this.III1lI111IllI;
        }
        boolean bl7 = bl2 = this.III1lI111IllI > 0 || "hide_in_shell".equals(this.II1I1lIlI1ll1lIIlII111.IlIllllIII1I1II1lI11I1l11()) && this.II1Il11l111II11IIl(vec3d, 8.0);
        if (this.I11IIIlIl11Ill1111111I) {
            this.II1Il11l111II11IIl(playerEntity, vec3d, bl5, bl2, f);
            return;
        }
        double d6 = I1I11lllIlIIII1IlIII1l11l.IllI1l1l1(this.ll1I11I1Il1IlI11IIIl11l11l.I1IIl1l1I, this.ll1I11I1Il1IlI11IIIl11l11l.lIlIlI1l11lI1ll1lIll1I, vec3d.x, vec3d.z);
        if (d6 > 12.0 || Math.abs(this.ll1I11I1Il1IlI11IIIl11l11l.I11IlIIlI11l111lIIlIl1lIl - vec3d.y) > 12.0) {
            this.l1I1IIl111Il1l1l(this.ll1I11I1Il1IlI11IIIl11l11l.I1IIl1l1I, this.ll1I11I1Il1IlI11IIIl11l11l.I11IlIIlI11l111lIIlIl1lIl, this.ll1I11I1Il1IlI11IIIl11l11l.lIlIlI1l11lI1ll1lIll1I);
            this.ll1I11I1Il1IlI11IIIl11l11l.II1Il11l111II11IIl(this.II1Il11l111II11IIl(playerEntity, vec3d));
            this.l1I1IIl111Il1l1l(this.ll1I11I1Il1IlI11IIIl11l11l.I1IIl1l1I, this.ll1I11I1Il1IlI11IIIl11l11l.I11IlIIlI11l111lIIlIl1lIl, this.ll1I11I1Il1IlI11IIIl11l11l.lIlIlI1l11lI1ll1lIll1I);
            this.l1I1I1l1lI11l111I1lI111llll1l();
            return;
        }
        boolean bl8 = this.ll1I1II11llI1l1IIlI111IlIIl1;
        boolean bl9 = this.ll1I1II11llI1l1IIlI111IlIIl1 = this.IIll1l1lllIIll1lIll1 > 600 && !bl2;
        if (bl8 && !this.ll1I1II11llI1l1IIlI111IlIIl1) {
            this.IlIl1ll1IIl1IlllIl11llIIl11I.l1I1IlllIlI(this.II1IIllII1I111l111I1III, "react", f);
            this.ll1llIIIl111II11I1llI1llll111I = 80;
        }
        boolean bl10 = bl = this.I1l1l1llIll11I1lI.equals("shoulder") || this.I1l1l1llIll11I1lI.equals("head");
        if (this.ll1I1II11llI1l1IIlI111IlIIl1 || bl2) {
            this.l1I1I1l1lI11l111I1lI111llll1l();
        } else if (!this.I1l1l1llIll11I1lI.isEmpty() && bl3 && !this.I1l1l1llIll11I1lI.equals("orbit") && !bl) {
            this.l1I1I1l1lI11l111I1lI111llll1l();
        } else if (!this.I1l1l1llIll11I1lI.isEmpty() && --this.IlIIl11l1lllII1I11l <= 0) {
            this.l1I1I1l1lI11l111I1lI111llll1l();
        }
        if (this.I1l1l1llIll11I1lI.isEmpty() && !this.ll1I1II11llI1l1IIlI111IlIIl1 && !bl2 && !bl3 && this.I11lIl1lIllI1lII1llIl == 0 && d6 < 4.0 && this.l1lIlI11I11IIlIl1ll1llI1Il == null) {
            this.II1Il11l111II11IIl(playerEntity, vec3d, f);
        }
        bl = this.I1l1l1llIll11I1lI.equals("shoulder") || this.I1l1l1llIll11I1lI.equals("head");
        Vec3d vec3d2 = this.II1Il11l111II11IIl(playerEntity, vec3d, livingEntity, bl2, bl3, bl5, d6);
        double d7 = this.II1I1lIlI1ll1lIIlII111.ll1llII1IIII1I1lII11I();
        double d8 = I1I11lllIlIIII1IlIII1l11l.IllI1l1l1(this.ll1I11I1Il1IlI11IIIl11l11l.I1IIl1l1I, this.ll1I11I1Il1IlI11IIIl11l11l.lIlIlI1l11lI1ll1lIll1I, vec3d2.x, vec3d2.z);
        if (d8 > 5.0) {
            d7 *= 1.9;
        } else if (d8 > 2.5 || bl5) {
            d7 *= 1.35;
        }
        double d9 = this.II1I1lIlI1ll1lIIlII111.hover();
        if (this.ll1I11I1Il1IlI11IIIl11l11l.l1lllllII11I1I1III1II() && (this.I1l1l1llIll11I1lI.equals("sit") || this.I1l1l1llIll11I1lI.equals("lie"))) {
            d9 = 0.0;
        }
        if (this.ll1I1II11llI1l1IIlI111IlIIl1 || d8 < 0.3 && this.l1lIlI11I11IIlIl1ll1llI1Il == null) {
            this.ll1I11I1Il1IlI11IIIl11l11l.IllI1l1l1(this.ll1I11I1Il1IlI11IIIl11l11l.I1IIl1l1I, vec3d2.y, this.ll1I11I1Il1IlI11IIIl11l11l.lIlIlI1l11lI1ll1lIll1I, 0.0, d9);
        } else {
            this.ll1I11I1Il1IlI11IIIl11l11l.IllI1l1l1(vec3d2.x, vec3d2.y, vec3d2.z, d7, d9);
        }
        if (bl && I1I11lllIlIIII1IlIII1l11l.IllI1l1l1(this.ll1I11I1Il1IlI11IIIl11l11l.I1IIl1l1I, this.ll1I11I1Il1IlI11IIIl11l11l.lIlIlI1l11lI1ll1lIll1I, vec3d.x, vec3d.z) < 1.1) {
            this.Il1I11lll1I1IlI1lIl1();
        }
        if (this.II1I1lIlI1ll1lIIlII111.l1l1I1l1Illll1l11llIIl11l() == lIIIIIll1I1I1I.lIIl11l111lIIl1ll.IlIIl11lIIlll11 && this.ll1I11I1Il1IlI11IIIl11l11l.IIIlIIllI1I1lI111I11lIl1lIIl && d8 > 0.6 && this.l1l1lIl1llI11l1lII1l11l11I1 == 0) {
            this.ll1I11I1Il1IlI11IIIl11l11l.lI11II1lI11llI1I1lIIl(0.42);
            this.l1l1lIl1llI11l1lII1l11l11I1 = 7;
            this.lIlII1II1l1IIlll11Il1 = 1.0f;
        }
        if (this.ll1I11I1Il1IlI11IIIl11l11l.IIl1Il1ll) {
            this.lIlII1II1l1IIlll11Il1 = 1.0f;
            if ("rain_cloud".equals(this.II1I1lIlI1ll1lIIlII111.IlIllllIII1I1II1lI11I1l11())) {
                this.II1Il11l111II11IIl(ParticleTypes.CLOUD, 4, 0.2, 0.02);
            }
        }
        this.lIlII1II1l1IIlll11Il1 = Math.max(0.0f, this.lIlII1II1l1IIlll11Il1 - 0.12f);
        if (this.Illlll1l1I && !this.ll1I1II11llI1l1IIlI111IlIIl1) {
            this.ll1I11I1Il1IlI11IIIl11l11l.II1Il11l111II11IIl(vec3d2.x, vec3d2.z, 14.0f);
        } else if (this.I1l1l1llIll11I1lI.equals("lie") || this.I1l1l1llIll11I1lI.equals("sit")) {
            this.ll1I11I1Il1IlI11IIIl11l11l.II1Il11l111II11IIl(vec3d.x, vec3d.z, 3.0f);
        } else {
            this.ll1I11I1Il1IlI11IIIl11l11l.II1Il11l111II11IIl(vec3d.x, vec3d.z, 6.0f);
        }
        this.ll1I11I1Il1IlI11IIIl11l11l.l11II1IIl1IIlIll1IIl(vec3d.x, vec3d.z);
        this.II1Il11l111II11IIl(playerEntity, vec3d, bl2, f);
        this.IllI1l1l1(playerEntity, vec3d, f);
        this.IlI11II1l1Ill1lllIl1(f);
        this.I1l1l1I1l11Il11IlI1();
    }

    static {
        __avt = I1I11lllIlIIII1IlIII1l11l.__aetherealVaultGate();
        I11I11IllIlIlIllI1IIlII11Il1 = MinecraftClient.getInstance();
    }

    Vec3d I1lIllII1lI() {
        return this.ll11IIIlII11llIIlIII1lll111;
    }

    private Vec3d II1Il11l111II11IIl(PlayerEntity playerEntity, Vec3d vec3d, LivingEntity livingEntity, boolean bl, boolean bl2, boolean bl3, double range) {
        if (this.l1lIlI11I11IIlIl1ll1llI1Il != null) {
            return this.l1lIlI11I11IIlIl1ll1llI1Il;
        }
        if (bl) {
            Vec3d vec3d2 = livingEntity != null && livingEntity.isAlive() ? livingEntity.getEntityPos() : null;
            double d2 = 2.2;
            if (vec3d2 != null) {
                double d3 = vec3d.x - vec3d2.x;
                double d4 = vec3d.z - vec3d2.z;
                double d5 = Math.max(0.001, Math.sqrt(d3 * d3 + d4 * d4));
                return new Vec3d(vec3d.x + d3 / d5 * d2, vec3d.y, vec3d.z + d4 / d5 * d2);
            }
            return this.II1Il11l111II11IIl(vec3d, range, 1.6, 2.4);
        }
        switch (this.I1l1l1llIll11I1lI) {
            case "wander": {
                if (this.I1lIIIIIllIlIIlI1II1l1llll1I == null) break;
                if (I1I11lllIlIIII1IlIII1l11l.IllI1l1l1(this.ll1I11I1Il1IlI11IIIl11l11l.I1IIl1l1I, this.ll1I11I1Il1IlI11IIIl11l11l.lIlIlI1l11lI1ll1lIll1I, this.I1lIIIIIllIlIIlI1II1l1llll1I.x, this.I1lIIIIIllIlIIlI1II1l1llll1I.z) < 0.4) {
                    this.IlIIl11l1lllII1I11l = Math.min(this.IlIIl11l1lllII1I11l, 20);
                }
                return this.I1lIIIIIllIlIIlI1II1l1llll1I;
            }
            case "orbit": {
                this.lIllIIIIlIl111Ill1II += 0.055;
                double d6 = 1.7 + 0.2 * Math.sin((double)this.ticks * 0.07);
                return new Vec3d(vec3d.x + Math.cos(this.lIllIIIIlIl111Ill1II) * d6, vec3d.y, vec3d.z + Math.sin(this.lIllIIIIlIl111Ill1II) * d6);
            }
            case "shoulder": 
            case "head": {
                return vec3d;
            }
            case "sit": 
            case "lie": 
            case "play": {
                if (range > 3.5) {
                    this.l1I1I1l1lI11l111I1lI111llll1l();
                    break;
                }
                return new Vec3d(this.ll1I11I1Il1IlI11IIIl11l11l.I1IIl1l1I, vec3d.y, this.ll1I11I1Il1IlI11IIIl11l11l.lIlIlI1l11lI1ll1lIll1I);
            }
        }
        if (bl2) {
            double d7 = Math.toRadians(this.I1lIl11lIIllI111IIIl11l1);
            double d8 = -Math.sin(d7);
            double d9 = Math.cos(d7);
            double d10 = -Math.cos(d7);
            double d11 = -Math.sin(d7);
            if (bl3 && this.l1I1lllIll11().contains("pace")) {
                return new Vec3d(vec3d.x + d10 * 1.15 * (double)this.I11I1llI1Ill1lIII1 + d8 * 0.35, vec3d.y, vec3d.z + d11 * 1.15 * (double)this.I11I1llI1Ill1lIII1 + d9 * 0.35);
            }
            return new Vec3d(vec3d.x - d8 * 1.3 + d10 * 0.9 * (double)this.I11I1llI1Ill1lIII1, vec3d.y, vec3d.z - d9 * 1.3 + d11 * 0.9 * (double)this.I11I1llI1Ill1lIII1);
        }
        return this.II1Il11l111II11IIl(vec3d, range, 0.9, 3.0);
    }

    I1I11lllIlIIII1IlIII1l11l(WardrobeItem lIll1l1llIII1ll11ll1I11ll2, lIIIIIll1I1I1I lIIIIIll1I1I1I2) {
        this.IIlII1l1lIllIl = lIll1l1llIII1ll11ll1I11ll2;
        this.II1IIllII1I111l111I1III = lIIIIIll1I1I1I2;
        this.II1I1lIlI1ll1lIIlII111 = lIIIIIll1I1I1I2.lIl1IlIl111IIIlIl1lIIlI1IlIl;
        double range = Math.max(0.2, (double)this.II1I1lIlI1ll1lIIlII111.I1ll1Ill1l1I1());
        this.ll1I11I1Il1IlI11IIIl11l11l = new I111ll1lI1(this.II1I1lIlI1ll1lIIlII111.l1l1I1l1Illll1l11llIIl11l(), 0.18 * range, 0.6 * range);
        this.I11I1llI1Ill1lIII1 = this.Illl1llIll1II1l1I1I11lI.nextBoolean() ? 1 : -1;
        this.II111lIIllIIllII1 = 200 + this.Illl1llIll1II1l1I1I11lI.nextInt(200);
        this.I1I11lIlIl11 = 160 + this.Illl1llIll1II1l1I1I11lI.nextInt(160);
    }

    private l1lll11l1l.II1Il11l111II11IIl[] I1l1l1I1l11Il11IlI1_R1() {
        return null;
    }
}

