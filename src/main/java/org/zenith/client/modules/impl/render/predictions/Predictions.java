// 
// Decompiled by Procyon v0.6.0
// 

package org.zenith.client.modules.impl.render.predictions;

import java.lang.runtime.ObjectMethods;
import java.lang.invoke.CallSite;
import java.lang.reflect.UndeclaredThrowableException;
import java.lang.invoke.MethodHandle;
import java.lang.runtime.SwitchBootstraps;
import java.lang.invoke.MethodType;
import java.lang.invoke.MethodHandles;
import net.minecraft.component.type.FireworksComponent;
import org.lwjgl.opengl.GL11;
import java.util.HashSet;
import org.zenith.ClientTickEvent;
import net.minecraft.entity.projectile.thrown.ThrownEntity;
import net.minecraft.registry.tag.FluidTags;
import net.minecraft.item.CrossbowItem;
import net.minecraft.item.BowItem;
import net.minecraft.item.EnderPearlItem;
import net.minecraft.item.EggItem;
import net.minecraft.entity.projectile.thrown.SnowballEntity;
import net.minecraft.item.SnowballItem;
import net.minecraft.entity.projectile.TridentEntity;
import net.minecraft.item.TridentItem;
import net.minecraft.item.ThrowablePotionItem;
import net.minecraft.entity.projectile.thrown.ExperienceBottleEntity;
import net.minecraft.item.ExperienceBottleItem;
import org.zenith.l1l11l1I1l1II1llII1I11;
import org.zenith.Render3DEvent;
import net.minecraft.entity.projectile.thrown.EggEntity;
import net.minecraft.block.Blocks;
import org.zenith.IllIlII1l1IIII11lllll1III1;
import net.minecraft.entity.projectile.thrown.SplashPotionEntity;
import net.minecraft.entity.projectile.thrown.EnderPearlEntity;
import com.darkmagician6.eventapi.EventTarget;
import org.zenith.client.modules.impl.render.EntityESP;
import org.zenith.ll1IIIII1I11l11;
import org.zenith.Render2DEvent;
import java.util.Collection;
import java.util.Collections;
import java.util.Set;
import org.joml.Vector3f;
import net.minecraft.entity.projectile.ArrowEntity;
import net.minecraft.entity.projectile.FireworkRocketEntity;
import org.joml.Quaternionf;
import net.minecraft.component.DataComponentTypes;
import net.minecraft.component.type.ChargedProjectilesComponent;
import org.zenith.Rotation;
import net.minecraft.item.Items;
import java.util.HashMap;
import java.util.ArrayList;
import net.minecraft.util.hit.BlockHitResult;
import net.minecraft.util.math.Position;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.Direction;
import org.zenith.lIIII11lIIl1;
import net.minecraft.world.RaycastContext;
import net.minecraft.client.render.BuiltBuffer;
import net.minecraft.client.render.Camera;
import org.zenith.l1I1IlIlI11III1l111IllI11llIll;
import org.joml.Quaternionfc;
import net.minecraft.util.math.RotationAxis;
import net.minecraft.client.render.VertexFormats;
import com.mojang.blaze3d.vertex.VertexFormat;
import net.minecraft.client.render.Tessellator;
import org.zenith.l1l1IIlI11l11I1l1l;
import com.mojang.blaze3d.platform.DestFactor;
import com.mojang.blaze3d.platform.SourceFactor;
import org.zenith.RenderState;
import java.util.function.Supplier;
import net.minecraft.client.network.ClientPlayerEntity;
import java.util.Optional;
import java.util.Iterator;
import net.minecraft.util.math.Box;
import net.minecraft.util.hit.EntityHitResult;
import org.joml.Matrix4fc;
import net.minecraft.client.render.BufferBuilder;
import net.minecraft.text.Style;
import java.util.Locale;
import net.minecraft.text.Text;
import java.util.function.Predicate;
import java.util.Objects;
import org.zenith.I1I111ll;
import net.minecraft.client.util.math.MatrixStack;
import net.minecraft.enchantment.EnchantmentHelper;
import net.minecraft.util.hit.HitResult;
import org.zenith.II1Il11l111II11IIl;
import net.minecraft.util.math.MathHelper;
import net.minecraft.entity.ItemEntity;
import net.minecraft.entity.projectile.thrown.ThrownItemEntity;
import net.minecraft.entity.projectile.PersistentProjectileEntity;
import java.lang.reflect.Field;
import net.minecraft.entity.EntityType;
import org.zenith.Color;
import net.minecraft.entity.LivingEntity;
import net.minecraft.item.ItemStack;
import java.util.Random;
import net.minecraft.world.World;
import net.minecraft.entity.projectile.ProjectileEntity;
import net.minecraft.item.Item;
import java.util.Map;
import net.minecraft.entity.Entity;
import net.minecraft.util.math.Vec3d;
import java.util.List;
import org.joml.Matrix4f;
import net.minecraft.util.Identifier;
import org.zenith.ModeSetting;
import org.zenith.BooleanSetting;
import org.zenith.ModuleCategory;
import org.zenith.ModuleInfo;
import org.zenith.Module;

@ModuleInfo(name = "Predictions", category = ModuleCategory.RENDER, description = "module.predictions.description")
public final class Predictions extends Module
{
    private final BooleanSetting rf;
    private final ModeSetting rg;
    private static final int rh = 1;
    private static final Identifier[] ri;
    private static final Identifier rj;
    private static final double rk = 1.0E-4;
    private static final float rl = 0.11f;
    private static final Matrix4f rm;
    private static final int rn = 56;
    private static final double ro = 0.017857142857142856;
    private static final double rq = 2.399963;
    private final List<l1I1IlllIlI> rr;
    private final List<List<Vec3d>> rs;
    private List<Entity> rt;
    private final Map<Item, II1Il11l111II11IIl> ru;
    private final Map<Item, ProjectileEntity> rv;
    private final Matrix4f rx;
    private final Matrix4f ry;
    private final Matrix4f rz;
    private final List<IllI1l1l1> rA;
    private final Map<Integer, Long> rB;
    private final Map<Integer, Vec3d> rC;
    private long rD;
    private Map<Integer, Integer> rE;
    private Map<Integer, Integer> rF;
    private static final int rG = 4;
    private final Map<Integer, Vec3d> rH;
    private long rI;
    private World rJ;
    private final Random rK;
    public static final Predictions rL;
    public static final List<ItemStack> rM;
    private final List<LivingEntity> rN;
    private double[] rO;
    private double[] rP;
    private double[] rQ;
    private double[] rR;
    private double[] rS;
    private double[] rT;
    private double[] rU;
    private float[] rV;
    private float[] rW;
    private float[] rX;
    private Color[] rY;
    private boolean[] rZ;
    private static final float sa = 0.1f;
    private static final float sc = 0.15f;
    private static final float sd = 10.0f;
    private static final int se = 48;
    public static final int sf = 0;
    private boolean sg;
    private static final EntityType<?>[] sh;
    private static Field si;
    private static Field sj;
    private static boolean sk;
    private static final int __avt = 23070;
    
    public Identifier I1111l1ll1llI1IllI1IlIlI1lI() {
        final int n = this.rg.getIndex() - 1;
        return (n >= 0 && n < Predictions.ri.length) ? Predictions.ri[n] : null;
    }
    
    private void II1Il11l111II11IIl(final List<Vec3d> list, final Vec3d vec3d, final Vec3d vec3d2, final float n) {
        final int size = list.size();
        this.l1lI1l1(size);
        for (int i = 0; i < size; ++i) {
            final Vec3d subtract = list.get(i).add(vec3d).subtract(vec3d2);
            final Vec3d ii1Il11l111II11IIl = this.II1Il11l111II11IIl(list, i, size);
            if (ii1Il11l111II11IIl == null) {
                this.rZ[i] = true;
                this.rY[i] = null;
            }
            else {
                this.rZ[i] = false;
                this.rU[i] = Math.max(1.0, subtract.length() / 26.0);
                final Vec3d liiIlI1III1 = this.lIIIlI1III1(ii1Il11l111II11IIl, subtract);
                this.rO[i] = subtract.x;
                this.rP[i] = subtract.y;
                this.rQ[i] = subtract.z;
                this.rR[i] = liiIlI1III1.x;
                this.rS[i] = liiIlI1III1.y;
                this.rT[i] = liiIlI1III1.z;
                final float n2 = i / (float)(size - 1);
                this.rV[i] = MathHelper.clamp(i / 3.0f, 0.0f, 1.0f);
                this.rW[i] = MathHelper.clamp((size - 1 - i) / 6.0f, 0.0f, 1.0f);
                this.rX[i] = 0.78f + 0.22f * MathHelper.sin((double)(n2 * 11.0f - n));
                this.rY[i] = org.zenith.II1Il11l111II11IIl.l1I1IlllIlI().MojangApi().getClientColor((int)(n2 * 180.0f));
            }
        }
    }
    
    public HitResult II1Il11l111II11IIl(final Vec3d vec3d, final Vec3d vec3d2, final ProjectileEntity projectileEntity) {
        return this.II1Il11l111II11IIl(vec3d, vec3d2, (Entity)projectileEntity, 300, projectileEntity.age, false);
    }
    
    private boolean I1l11l1lI1l1I(final ItemStack itemStack) {
        return EnchantmentHelper.getTridentSpinAttackStrength(itemStack, (LivingEntity)Predictions.GC.player) <= 0.0f && !itemStack.willBreakNextUse();
    }
    
    public void II1Il11l111II11IIl(final MatrixStack matrixStack, final List<ItemStack> list) {
        this.lI1l1I1lII1IIlIII1IlllIll1();
        if (Predictions.GC.player == null || Predictions.GC.world == null || list.isEmpty()) {
            return;
        }
        final ItemStack itemStack = list.getFirst();
        II1Il11l111II11IIl ii1Il11l111II11IIl = this.ru.get(itemStack.getItem());
        if (ii1Il11l111II11IIl == null || ii1Il11l111II11IIl.l1l1IlllllI111l1II1IIIl1() != Predictions.GC.player.age || ii1Il11l111II11IIl.lIIIl1lIIl1ll1l1IlIII1ll() != Predictions.GC.world) {
            final List<HitResult> ii1Il11l111II11IIl2 = this.II1Il11l111II11IIl(itemStack, Predictions.GC.player.getActiveItem().getItem(), I1I111ll.IIlI1I1IIl1IllllllI1IIIl());
            ii1Il11l111II11IIl = new II1Il11l111II11IIl(Predictions.GC.player.age, (World)Predictions.GC.world, (ii1Il11l111II11IIl2 == null) ? List.of() : ii1Il11l111II11IIl2.stream().filter((Predicate<? super HitResult>)Objects::nonNull).toList());
            this.ru.put(itemStack.getItem(), ii1Il11l111II11IIl);
        }
        if (!ii1Il11l111II11IIl.I1IIIIIIlIl11ll111lIl1ll1l().isEmpty()) {
            this.l1I1IlllIlI(matrixStack, ii1Il11l111II11IIl.I1IIIIIIlIl11ll111lIl1ll1l());
        }
    }
    
    private static double lIl1IIlI1I1l1111I11(final int n) {
        return Math.max(0.0f, Math.min(0.3f, (n - 2) / 20.0f));
    }
    
    private Text IlI11I1111I(final int n) {
        return (Text)Text.literal(String.format(Locale.ROOT, "%.1f", n * 50 / 1000.0)).append((Text)Text.literal(" " + org.zenith.II1Il11l111II11IIl.l1I1IlllIlI().lIIl11l111lIIl1ll().translate("module.predictions.seconds")).setStyle(Style.EMPTY.withColor(org.zenith.II1Il11l111II11IIl.l1I1IlllIlI().MojangApi().getCurrentStyle().getPrimaryColor().lI11lIl11Il11111llll().II11IllIIll1Ill1llIIlllIlI())));
    }
    
    private void II1Il11l111II11IIl(final BufferBuilder bufferBuilder, final Matrix4f matrix4f, final float n, final float n2, final int n3, final float n4, final int n5, final float n6) {
        final float n7 = n - n2;
        final float n8 = n + n2;
        final float n9 = 6.2831855f / n5;
        for (int i = 0; i < n5; ++i) {
            final float n10 = n4 + i * n9;
            final float n11 = n10 + n9 * n6;
            final float cos = MathHelper.cos((double)n10);
            final float sin = MathHelper.sin((double)n10);
            final float cos2 = MathHelper.cos((double)n11);
            final float sin2 = MathHelper.sin((double)n11);
            bufferBuilder.vertex((Matrix4fc)matrix4f, cos * n7, 0.0f, sin * n7).texture(0.0f, 0.5f).color(n3);
            bufferBuilder.vertex((Matrix4fc)matrix4f, cos * n8, 0.0f, sin * n8).texture(1.0f, 0.5f).color(n3);
            bufferBuilder.vertex((Matrix4fc)matrix4f, cos2 * n8, 0.0f, sin2 * n8).texture(1.0f, 0.5f).color(n3);
            bufferBuilder.vertex((Matrix4fc)matrix4f, cos2 * n7, 0.0f, sin2 * n7).texture(0.0f, 0.5f).color(n3);
        }
    }
    
    private static int __aetherealVaultGate() {
        return 23070;
    }
    
    private EntityHitResult l1I1IlllIlI(final Entity entity, final Entity entity2, final Vec3d vec3d, final Vec3d vec3d2, final double n) {
        EntityHitResult entityHitResult = null;
        double squaredDistanceTo = Double.MAX_VALUE;
        for (final Entity entity3 : Predictions.GC.world.getOtherEntities(entity, new Box(vec3d, vec3d2).expand(n), entity5 -> {
            final boolean b;
            if (entity5 != entity4 && entity5 instanceof LivingEntity) {
                final ClientPlayerEntity clientPlayerEntity = (ClientPlayerEntity)entity5;
                if (clientPlayerEntity != Predictions.GC.player && ((LivingEntity)clientPlayerEntity).isAlive()) {
                    return b;
                }
            }
            return b;
        })) {
            final Optional raycast = entity3.getBoundingBox().expand(n).raycast(vec3d, vec3d2);
            if (raycast.isPresent() && vec3d.squaredDistanceTo((Vec3d)raycast.get()) < squaredDistanceTo) {
                squaredDistanceTo = vec3d.squaredDistanceTo((Vec3d)raycast.get());
                entityHitResult = new EntityHitResult(entity3, (Vec3d)raycast.get());
            }
        }
        return entityHitResult;
    }
    
    private void II1Il11l111II11IIl(final BufferBuilder bufferBuilder, final Matrix4f matrix4f, final float n, final int n2) {
        bufferBuilder.vertex((Matrix4fc)matrix4f, -n, 0.0f, -n).texture(0.0f, 0.0f).color(n2);
        bufferBuilder.vertex((Matrix4fc)matrix4f, -n, 0.0f, n).texture(0.0f, 1.0f).color(n2);
        bufferBuilder.vertex((Matrix4fc)matrix4f, n, 0.0f, n).texture(1.0f, 1.0f).color(n2);
        bufferBuilder.vertex((Matrix4fc)matrix4f, n, 0.0f, -n).texture(1.0f, 0.0f).color(n2);
    }
    
    public void II1Il11l111II11IIl(final String s, final String s2, final boolean b) {
    }
    
    private ProjectileEntity II1Il11l111II11IIl(final ItemStack item, final Supplier<? extends ProjectileEntity> supplier) {
        ProjectileEntity projectileEntity = this.rv.get(item.getItem());
        if (projectileEntity == null || projectileEntity.getEntityWorld() != Predictions.GC.world || projectileEntity.getOwner() != Predictions.GC.player) {
            projectileEntity = (ProjectileEntity)supplier.get();
            this.rv.put(item.getItem(), projectileEntity);
        }
        else {
            projectileEntity.setPosition(Predictions.GC.player.getX(), Predictions.GC.player.getEyeY() - 0.10000000149011612, Predictions.GC.player.getZ());
            projectileEntity.setVelocity(Vec3d.ZERO);
            projectileEntity.setOnGround(false);
            if (projectileEntity instanceof final ThrownItemEntity thrownItemEntity) {
                thrownItemEntity.setItem(item);
            }
        }
        return projectileEntity;
    }
    
    private Vec3d II1Il11l111II11IIl(final Entity entity, final Entity entity2, final Vec3d vec3d, final Vec3d vec3d2, final double n) {
        final double n2 = Math.min(vec3d.x, vec3d2.x) - n;
        final double n3 = Math.min(vec3d.y, vec3d2.y) - n;
        final double n4 = Math.min(vec3d.z, vec3d2.z) - n;
        final double n5 = Math.max(vec3d.x, vec3d2.x) + n;
        final double n6 = Math.max(vec3d.y, vec3d2.y) + n;
        final double n7 = Math.max(vec3d.z, vec3d2.z) + n;
        Vec3d vec3d3 = null;
        double squaredDistanceTo = Double.MAX_VALUE;
        for (int i = 0; i < this.rN.size(); ++i) {
            final LivingEntity livingEntity = this.rN.get(i);
            if (livingEntity != entity && livingEntity != entity2) {
                if (livingEntity.getBoundingBox().intersects(n2, n3, n4, n5, n6, n7)) {
                    final Optional raycast = livingEntity.getBoundingBox().expand(n).raycast(vec3d, vec3d2);
                    if (raycast.isPresent() && vec3d.squaredDistanceTo((Vec3d)raycast.get()) < squaredDistanceTo) {
                        squaredDistanceTo = vec3d.squaredDistanceTo((Vec3d)raycast.get());
                        vec3d3 = (Vec3d)raycast.get();
                    }
                }
            }
        }
        return vec3d3;
    }
    
    public void l1I1IlllIlI(final MatrixStack matrixStack, final List<HitResult> list) {
        final Camera camera = Predictions.GC.getEntityRenderDispatcher().camera;
        final long nanoTime = System.nanoTime();
        final float n = (this.rD == 0L) ? 0.05f : MathHelper.clamp((nanoTime - this.rD) / 1.0E9f, 0.0f, 0.1f);
        this.rD = nanoTime;
        final float n2 = 1.0f - (float)Math.exp(-n * 20.0);
        final double n3 = nanoTime / 1.0E9;
        final float n4 = (float)(n3 * 3.2 % 6.283185307179586);
        final float n5 = (float)(n3 * 0.6 % 1.5707963267948966);
        RenderState.lllllll1ll11I();
        RenderState.IlI1I1llIIlI();
        RenderState.I11lI1lII1ll1IIlIIllI11l1l111();
        RenderState.I11ll1111lIl11I(false);
        RenderState.II1Il11l111II11IIl(SourceFactor.SRC_ALPHA, DestFactor.ONE, SourceFactor.ZERO, DestFactor.ONE);
        RenderState.II1Il11l111II11IIl(0, l1l1IIlI11l11I1l1l.WW);
        RenderState.Il11l1Il11("core/position_tex_color");
        final BufferBuilder begin = Tessellator.getInstance().begin(VertexFormat.DrawMode.QUADS, VertexFormats.POSITION_TEXTURE_COLOR);
        for (int i = 0; i < list.size(); ++i) {
            final HitResult hitResult = list.get(i);
            final Vec3d pos = hitResult.getPos();
            final Vec3d vec3d = this.rC.get(i);
            Vec3d lerp;
            if (vec3d == null || vec3d.squaredDistanceTo(pos) > 64.0) {
                lerp = pos;
            }
            else {
                lerp = vec3d.lerp(pos, (double)n2);
            }
            this.rC.put(i, lerp);
            final Vec3d subtract = lerp.subtract(camera.getCameraPos());
            final Color i1111IIl1ll1l111lIIl111lIl = hitResult.getType().equals((Object)HitResult.Type.ENTITY) ? Color.Sd : org.zenith.II1Il11l111II11IIl.l1I1IlllIlI().MojangApi().getClientColor(90);
            matrixStack.push();
            matrixStack.translate(subtract.x, subtract.y, subtract.z);
            switch (Predictions$1.sl[this.II1Il11l111II11IIl(hitResult).ordinal()]) {
                case 2: {
                    matrixStack.multiply((Quaternionfc)RotationAxis.POSITIVE_X.rotationDegrees(180.0f));
                    break;
                }
                case 3: {
                    matrixStack.multiply((Quaternionfc)RotationAxis.POSITIVE_X.rotationDegrees(-90.0f));
                    break;
                }
                case 4: {
                    matrixStack.multiply((Quaternionfc)RotationAxis.POSITIVE_X.rotationDegrees(90.0f));
                    break;
                }
                case 5: {
                    matrixStack.multiply((Quaternionfc)RotationAxis.POSITIVE_Z.rotationDegrees(-90.0f));
                    break;
                }
                case 6: {
                    matrixStack.multiply((Quaternionfc)RotationAxis.POSITIVE_Z.rotationDegrees(90.0f));
                    break;
                }
            }
            matrixStack.translate(0.0, 0.01, 0.0);
            final Matrix4f positionMatrix = matrixStack.peek().getPositionMatrix();
            final float n6 = 0.85f + 0.15f * MathHelper.sin((double)n4);
            this.II1Il11l111II11IIl(begin, positionMatrix, 0.62f * n6, this.II1Il11l111II11IIl(i1111IIl1ll1l111lIIl111lIl, 0.22f));
            this.II1Il11l111II11IIl(begin, positionMatrix, 0.3f * n6, 0.045f, this.II1Il11l111II11IIl(i1111IIl1ll1l111lIIl111lIl, 0.95f), 0.0f, 48, 1.0f);
            this.II1Il11l111II11IIl(begin, positionMatrix, 0.17f, 0.018f, this.II1Il11l111II11IIl(i1111IIl1ll1l111lIIl111lIl, 0.55f), 0.0f, 48, 1.0f);
            this.II1Il11l111II11IIl(begin, positionMatrix, 0.4f, 0.05f, this.II1Il11l111II11IIl(i1111IIl1ll1l111lIIl111lIl, 0.8f), n5, 4, 0.22f);
            matrixStack.pop();
        }
        final BuiltBuffer endNullable = begin.endNullable();
        if (endNullable != null) {
            l1I1IlIlI11III1l111IllI11llIll.II1Il11l111II11IIl(endNullable);
        }
        RenderState.I11ll1111lIl11I(true);
        RenderState.II1Il1ll1I1I11I1IIl1I();
        RenderState.lIllllll1I11IIIlllI11Il11l1();
        RenderState.III11lIlI();
    }
    
    private void IllI1l1l1(final MatrixStack matrixStack) {
        if (this.rA.isEmpty()) {
            return;
        }
        final long currentTimeMillis = System.currentTimeMillis();
        RenderState.lllllll1ll11I();
        RenderState.IlI1I1llIIlI();
        RenderState.I11lI1lII1ll1IIlIIllI11l1l111();
        RenderState.II1Il11l111II11IIl(SourceFactor.SRC_ALPHA, DestFactor.ONE, SourceFactor.ZERO, DestFactor.ONE);
        RenderState.II1Il11l111II11IIl(0, l1l1IIlI11l11I1l1l.WW);
        RenderState.Il11l1Il11("core/position_tex_color");
        final BufferBuilder begin = Tessellator.getInstance().begin(VertexFormat.DrawMode.QUADS, VertexFormats.POSITION_TEXTURE_COLOR);
        final Camera camera = Predictions.GC.getEntityRenderDispatcher().camera;
        for (final IllI1l1l1 illI1l1l1 : this.rA) {
            final float n = (currentTimeMillis - illI1l1l1.sv) / 600.0f;
            float n2;
            if (n < 0.2f) {
                n2 = n / 0.2f;
            }
            else {
                n2 = 1.0f - (n - 0.2f) / 0.8f;
            }
            final float clamp = MathHelper.clamp(n2, 0.0f, 1.0f);
            final float n3 = 0.27f * (1.0f - n * 0.6f);
            final double n4 = illI1l1l1.I1IIl1l1I - camera.getCameraPos().x;
            final double n5 = illI1l1l1.I11IlIIlI11l111lIIlIl1lIl - camera.getCameraPos().y;
            final double n6 = illI1l1l1.lIlIlI1l11lI1ll1lIll1I - camera.getCameraPos().z;
            final MatrixStack matrixStack2 = new MatrixStack();
            matrixStack2.multiply((Quaternionfc)RotationAxis.POSITIVE_X.rotationDegrees(camera.getPitch()));
            matrixStack2.multiply((Quaternionfc)RotationAxis.POSITIVE_Y.rotationDegrees(camera.getYaw() + 180.0f));
            matrixStack2.translate(n4, n5, n6);
            matrixStack2.multiply((Quaternionfc)RotationAxis.POSITIVE_Y.rotationDegrees(-camera.getYaw()));
            matrixStack2.multiply((Quaternionfc)RotationAxis.POSITIVE_X.rotationDegrees(camera.getPitch()));
            final Matrix4f positionMatrix = matrixStack2.peek().getPositionMatrix();
            final int ii11IllIIll1Ill1llIIlllIlI = org.zenith.II1Il11l111II11IIl.l1I1IlllIlI().MojangApi().getClientColor(illI1l1l1.colorIndex).I1lllIIlIlll(clamp).II11IllIIll1Ill1llIIlllIlI();
            begin.vertex((Matrix4fc)positionMatrix, -n3 / 2.0f, -n3 / 2.0f, 0.0f).texture(0.0f, 0.0f).color(ii11IllIIll1Ill1llIIlllIlI);
            begin.vertex((Matrix4fc)positionMatrix, -n3 / 2.0f, n3 / 2.0f, 0.0f).texture(0.0f, 1.0f).color(ii11IllIIll1Ill1llIIlllIlI);
            begin.vertex((Matrix4fc)positionMatrix, n3 / 2.0f, n3 / 2.0f, 0.0f).texture(1.0f, 1.0f).color(ii11IllIIll1Ill1llIIlllIlI);
            begin.vertex((Matrix4fc)positionMatrix, n3 / 2.0f, -n3 / 2.0f, 0.0f).texture(1.0f, 0.0f).color(ii11IllIIll1Ill1llIIlllIlI);
        }
        l1I1IlIlI11III1l111IllI11llIll.II1Il11l111II11IIl(begin.end());
        RenderState.II1Il1ll1I1I11I1IIl1I();
        RenderState.lIllllll1I11IIIlllI11Il11l1();
        RenderState.III11lIlI();
    }
    
    public boolean l1IIIlIllI11ll() {
        final boolean sg = this.sg;
        this.sg = false;
        return sg;
    }
    
    private HitResult II1Il11l111II11IIl(Vec3d vec3d, Vec3d vec3d2, final Entity entity, final int n, final int n2, final boolean b) {
        final Entity entity2 = (entity instanceof ProjectileEntity) ? ((ProjectileEntity)entity).getOwner() : null;
        final boolean b2 = !(entity instanceof ItemEntity);
        for (int i = 0; i < n; ++i) {
            final Vec3d[] ii1Il11l111II11IIl = this.II1Il11l111II11IIl(entity, vec3d, vec3d2);
            final Vec3d add = vec3d.add(ii1Il11l111II11IIl[0]);
            vec3d2 = ii1Il11l111II11IIl[1];
            final BlockHitResult ii1Il11l111II11IIl2 = lIIII11lIIl1.II1Il11l111II11IIl(vec3d, add, RaycastContext.ShapeType.COLLIDER, entity);
            final boolean b3 = ii1Il11l111II11IIl2.getType() != HitResult.Type.MISS;
            if (b2) {
                final EntityHitResult l1I1IlllIlI = this.l1I1IlllIlI(entity, entity2, vec3d, b3 ? ii1Il11l111II11IIl2.getPos() : add, lIl1IIlI1I1l1111I11(n2 + i + 1));
                if (l1I1IlllIlI != null) {
                    return (HitResult)l1I1IlllIlI;
                }
            }
            if (b3) {
                return (HitResult)ii1Il11l111II11IIl2;
            }
            vec3d = add;
            if (vec3d.y < -128.0) {
                return null;
            }
        }
        return (HitResult)(b ? BlockHitResult.createMissed(vec3d, Direction.UP, BlockPos.ofFloored((Position)vec3d)) : null);
    }
    
    private void PotionItemFilter(final Entity entity) {
        final int id = entity.getId();
        final long currentTimeMillis = System.currentTimeMillis();
        if (this.rB.containsKey(id) && currentTimeMillis - this.rB.get(id) < 20L) {
            return;
        }
        this.rB.put(id, currentTimeMillis);
        final Vec3d entityPos = entity.getEntityPos();
        final Vec3d multiply = entity.getVelocity().normalize().multiply(-0.05);
        for (int i = 0; i < 3; ++i) {
            this.rA.add(new IllI1l1l1(entityPos.x + (this.rK.nextDouble() - 0.5) * 0.35, entityPos.y + (this.rK.nextDouble() - 0.5) * 0.35, entityPos.z + (this.rK.nextDouble() - 0.5) * 0.35, multiply.x + (this.rK.nextDouble() - 0.5) * 0.06, multiply.y + (this.rK.nextDouble() - 0.5) * 0.06 - 0.01, multiply.z + (this.rK.nextDouble() - 0.5) * 0.06, this.rK.nextInt(90), currentTimeMillis));
        }
        this.rB.entrySet().removeIf(entry -> n - entry.getValue() > 5000L);
    }
    
    private Predictions() {
        this.rf = new BooleanSetting("module.predictions.renderItemEntity", "module.predictions.renderItemEntity.desc", true);
        this.rg = new ModeSetting("module.predictions.mode", "module.predictions.mode.desc", new String[] { "module.predictions.sparks", "module.predictions.fire", "module.predictions.frost" });
        this.rr = new ArrayList<l1I1IlllIlI>();
        this.rs = new ArrayList<List<Vec3d>>();
        this.rt = List.of();
        this.ru = new HashMap<Item, II1Il11l111II11IIl>();
        this.rv = new HashMap<Item, ProjectileEntity>();
        this.rx = new Matrix4f();
        this.ry = new Matrix4f();
        this.rz = new Matrix4f();
        this.rA = new ArrayList<IllI1l1l1>();
        this.rB = new HashMap<Integer, Long>();
        this.rC = new HashMap<Integer, Vec3d>();
        this.rE = new HashMap<Integer, Integer>();
        this.rF = new HashMap<Integer, Integer>();
        this.rH = new HashMap<Integer, Vec3d>();
        this.rK = new Random();
        this.rN = new ArrayList<LivingEntity>();
        this.rO = new double[0];
        this.rP = new double[0];
        this.rQ = new double[0];
        this.rR = new double[0];
        this.rS = new double[0];
        this.rT = new double[0];
        this.rU = new double[0];
        this.rV = new float[0];
        this.rW = new float[0];
        this.rX = new float[0];
        this.rY = new Color[0];
        this.rZ = new boolean[0];
    }
    
    private void II1Il11l111II11IIl(final BufferBuilder bufferBuilder, final int n, final float n2, final float n3) {
        final Matrix4f rm = Predictions.rm;
        int n4 = 0;
        float n5 = 0.0f;
        float n6 = 0.0f;
        float n7 = 0.0f;
        float n8 = 0.0f;
        float n9 = 0.0f;
        float n10 = 0.0f;
        float n11 = 0.0f;
        Color i1111IIl1ll1l111lIIl111lIl = null;
        for (int i = 0; i < n; ++i) {
            if (!this.rZ[i]) {
                final float n12 = (float)(n2 * this.rU[i]);
                final double n13 = this.rR[i] * n12;
                final double n14 = this.rS[i] * n12;
                final double n15 = this.rT[i] * n12;
                final float n16 = (float)(this.rO[i] + n13);
                final float n17 = (float)(this.rP[i] + n14);
                final float n18 = (float)(this.rQ[i] + n15);
                final float n19 = (float)(this.rO[i] - n13);
                final float n20 = (float)(this.rP[i] - n14);
                final float n21 = (float)(this.rQ[i] - n15);
                final float n22 = n3 * this.rV[i] * this.rW[i] * this.rX[i];
                final Color i1111IIl1ll1l111lIIl111lIl2 = this.rY[i];
                if (n4 != 0) {
                    final int ii1Il11l111II11IIl = this.II1Il11l111II11IIl(i1111IIl1ll1l111lIIl111lIl, n11);
                    final int ii1Il11l111II11IIl2 = this.II1Il11l111II11IIl(i1111IIl1ll1l111lIIl111lIl2, n22);
                    bufferBuilder.vertex((Matrix4fc)rm, n5, n6, n7).texture(0.0f, 0.5f).color(ii1Il11l111II11IIl);
                    bufferBuilder.vertex((Matrix4fc)rm, n8, n9, n10).texture(1.0f, 0.5f).color(ii1Il11l111II11IIl);
                    bufferBuilder.vertex((Matrix4fc)rm, n19, n20, n21).texture(1.0f, 0.5f).color(ii1Il11l111II11IIl2);
                    bufferBuilder.vertex((Matrix4fc)rm, n16, n17, n18).texture(0.0f, 0.5f).color(ii1Il11l111II11IIl2);
                }
                n4 = 1;
                n5 = n16;
                n6 = n17;
                n7 = n18;
                n8 = n19;
                n9 = n20;
                n10 = n21;
                n11 = n22;
                i1111IIl1ll1l111lIIl111lIl = i1111IIl1ll1l111lIIl111lIl2;
            }
        }
    }
    
    private void l1lI1l1(final int a) {
        if (this.rO.length >= a) {
            return;
        }
        final int max = Math.max(a, this.rO.length * 2);
        this.rO = new double[max];
        this.rP = new double[max];
        this.rQ = new double[max];
        this.rR = new double[max];
        this.rS = new double[max];
        this.rT = new double[max];
        this.rU = new double[max];
        this.rV = new float[max];
        this.rW = new float[max];
        this.rX = new float[max];
        this.rY = new Color[max];
        this.rZ = new boolean[max];
    }
    
    public int IlIIll1II11lIlI1IlI111lI1IIll() {
        this.sg = true;
        return 0;
    }
    
    static {
        ri = new Identifier[] { Identifier.of("zenith", "projectile_fire"), Identifier.of("zenith", "projectile_frost") };
        rj = org.zenith.II1Il11l111II11IIl.II1Il11l111II11IIl("visuals/jumpcircle/glowboost.png");
        rm = new Matrix4f();
        rL = new Predictions();
        rM = List.of(Items.SNOWBALL.getDefaultStack());
        sh = new EntityType[] { EntityType.ENDER_PEARL, EntityType.ARROW, EntityType.SPECTRAL_ARROW, EntityType.TRIDENT, EntityType.SNOWBALL, EntityType.EGG, EntityType.SPLASH_POTION, EntityType.LINGERING_POTION, EntityType.EXPERIENCE_BOTTLE };
    }
    
    private List<HitResult> II1Il11l111II11IIl(final ItemStack itemStack, final Rotation iii1I1III11II11llllIlII) {
        final ChargedProjectilesComponent chargedProjectilesComponent = (ChargedProjectilesComponent)itemStack.get(DataComponentTypes.CHARGED_PROJECTILES);
        final ArrayList list = new ArrayList();
        if (chargedProjectilesComponent == null || chargedProjectilesComponent.isEmpty()) {
            return list;
        }
        final List projectiles = chargedProjectilesComponent.getProjectiles();
        final float n = chargedProjectilesComponent.contains(Items.FIREWORK_ROCKET) ? 1.6f : 3.15f;
        final int size = projectiles.size();
        final float n2 = (size == 1) ? 0.0f : (20.0f / (size - 1));
        final float n3 = (size - 1) % 2 * n2 / 2.0f;
        float n4 = 1.0f;
        final Vec3d fromPolar = Vec3d.fromPolar(iii1I1III11II11llllIlII.lIl11l1I1lllI1I1l(), iii1I1III11II11llllIlII.I1lIlI1lI11I1lIIII());
        final Vec3d fromPolar2 = Vec3d.fromPolar(iii1I1III11II11llllIlII.lIl11l1I1lllI1I1l() - 90.0f, iii1I1III11II11llllIlII.I1lIlI1lI11I1lIIII());
        for (int i = 0; i < size; ++i) {
            final float n5 = n3 + n4 * ((i + 1) / 2) * n2;
            n4 = -n4;
            final Vector3f rotate = fromPolar.toVector3f().rotate((Quaternionfc)new Quaternionf().setAngleAxis((double)(n5 * 0.017453292f), fromPolar2.x, fromPolar2.y, fromPolar2.z));
            final Vec3d multiply = new Vec3d((double)rotate.x(), (double)rotate.y(), (double)rotate.z()).normalize().multiply((double)n);
            final ItemStack itemStack2 = projectiles.get(i);
            if (itemStack2.isOf(Items.FIREWORK_ROCKET)) {
                list.add(this.II1Il11l111II11IIl(Predictions.GC.player.getEyePos().subtract(0.0, 0.15000000596046448, 0.0), multiply, (Entity)this.II1Il11l111II11IIl(itemStack2, () -> new FireworkRocketEntity((World)Predictions.GC.world, itemStack3, (Entity)Predictions.GC.player, vec3d.x, vec3d.y, vec3d.z, true)), Il1II1lIlll11II1111II1(itemStack2), 0, true));
            }
            else {
                list.add(this.II1Il11l111II11IIl(Predictions.GC.player.getEyePos().subtract(0.0, 0.10000000149011612, 0.0), multiply, (Entity)this.II1Il11l111II11IIl(itemStack, () -> new ArrowEntity((World)Predictions.GC.world, (LivingEntity)Predictions.GC.player, itemStack4, itemStack4)), 300, 0, false));
            }
        }
        return list;
    }
    
    private static void l1III1IIlIl11ll11ll1ll111() {
        if (!Predictions.sk) {
            Predictions.sk = true;
            try {
                final Class<?> forName = Class.forName("dev.tr7zw.entityculling.EntityCullingModBase");
                Predictions.si = forName.getField("instance");
                Predictions.sj = forName.getField("tickCullWhitelists");
            }
            catch (final Throwable t) {
                Predictions.si = null;
                Predictions.sj = null;
            }
        }
        if (Predictions.sj == null) {
            return;
        }
        try {
            final Object value = Predictions.si.get(null);
            if (value == null) {
                return;
            }
            final Set c = (Set)Predictions.sj.get(value);
            if (c == null || c.contains(EntityType.ENDER_PEARL)) {
                return;
            }
            Collections.addAll(c, (Object[])Predictions.sh);
        }
        catch (final Throwable t2) {
            Predictions.sj = null;
        }
    }
    
    private Vec3d lIIIlI1III1(final Vec3d vec3d, final Vec3d vec3d2) {
        Vec3d vec3d3 = vec3d.crossProduct((vec3d2.lengthSquared() < 1.0E-8) ? new Vec3d(0.0, 0.0, 1.0) : vec3d2.normalize().negate());
        if (vec3d3.lengthSquared() < 1.0E-8) {
            vec3d3 = vec3d.crossProduct(new Vec3d(0.0, 1.0, 0.0));
            if (vec3d3.lengthSquared() < 1.0E-8) {
                vec3d3 = vec3d.crossProduct(new Vec3d(1.0, 0.0, 0.0));
            }
        }
        return vec3d3.normalize();
    }
    
    private void II1Il11l111II11IIl(final BufferBuilder bufferBuilder, final double n, final double n2, final double n3, final float n4, final float n5, final Color i1111IIl1ll1l111lIIl111lIl, final boolean b) {
        this.rz.set((Matrix4fc)this.rx).translate((float)n, (float)n2, (float)n3).mul((Matrix4fc)this.ry);
        final int l1I1IlllIlI = this.l1I1IlllIlI(i1111IIl1ll1l111lIIl111lIl, b ? n5 : (n5 * 0.7f));
        final float n6 = n4 * (b ? 0.72f : 0.9f);
        bufferBuilder.vertex((Matrix4fc)this.rz, n6, -n6, 0.0f).texture(0.0f, 1.0f).color(l1I1IlllIlI);
        bufferBuilder.vertex((Matrix4fc)this.rz, -n6, -n6, 0.0f).texture(1.0f, 1.0f).color(l1I1IlllIlI);
        bufferBuilder.vertex((Matrix4fc)this.rz, -n6, n6, 0.0f).texture(1.0f, 0.0f).color(l1I1IlllIlI);
        bufferBuilder.vertex((Matrix4fc)this.rz, n6, n6, 0.0f).texture(0.0f, 0.0f).color(l1I1IlllIlI);
    }
    
    private Vec3d lIIIlIlIIl111ll() {
        final Vec3d subtract = Predictions.GC.player.getEntityPos().subtract(Predictions.GC.player.lastX, Predictions.GC.player.lastY, Predictions.GC.player.lastZ);
        return new Vec3d(subtract.x, Predictions.GC.player.isOnGround() ? 0.0 : subtract.y, subtract.z);
    }
    
    private void II1Il11l111II11IIl(final List<Entity> list, final long n) {
        final Camera camera = Predictions.GC.getEntityRenderDispatcher().camera;
        final Vec3d cameraPos = camera.getCameraPos();
        final float pitch = camera.getPitch();
        final float yaw = camera.getYaw();
        final float n2 = pitch * 0.017453292f;
        final float n3 = yaw * 0.017453292f;
        this.rx.identity().rotateX(n2).rotateY((yaw + 180.0f) * 0.017453292f);
        this.ry.identity().rotateY(-n3).rotateX(n2);
        RenderState.lllllll1ll11I();
        RenderState.IlI1I1llIIlI();
        RenderState.II1Il1ll1I1I11I1IIl1I();
        RenderState.I11ll1111lIl11I(false);
        RenderState.II1Il11l111II11IIl(SourceFactor.SRC_ALPHA, DestFactor.ONE, SourceFactor.ZERO, DestFactor.ONE);
        RenderState.II1Il11l111II11IIl(0, Predictions.rj);
        RenderState.Il11l1Il11("core/position_tex_color");
        final Color[] array = new Color[8];
        for (int i = 0; i < 8; ++i) {
            array[i] = org.zenith.II1Il11l111II11IIl.l1I1IlllIlI().MojangApi().getClientColor(i * 45);
        }
        final float tickProgress = Predictions.GC.getRenderTickCounter().getTickProgress(false);
        final double n4 = System.nanoTime() % 1000000000000L / 1.0E9;
        final long nanoTime = System.nanoTime();
        final float n5 = (this.rI == 0L) ? 0.05f : MathHelper.clamp((nanoTime - this.rI) / 1.0E9f, 0.0f, 0.1f);
        this.rI = nanoTime;
        final float n6 = 1.0f - (float)Math.exp(-n5 * 14.0);
        final BufferBuilder begin = Tessellator.getInstance().begin(VertexFormat.DrawMode.QUADS, VertexFormats.POSITION_TEXTURE_COLOR);
        for (final Entity entity : list) {
            final Vec3d velocity = entity.getVelocity();
            final Vec3d vec3d = this.rH.get(entity.getId());
            Vec3d lerp;
            if (vec3d == null || vec3d.squaredDistanceTo(velocity) > 1.0) {
                lerp = velocity;
            }
            else {
                lerp = vec3d.lerp(velocity, (double)n6);
            }
            this.rH.put(entity.getId(), lerp);
            final double n7 = lerp.x * lerp.x + lerp.y * lerp.y + lerp.z * lerp.z;
            if (n7 < 1.0E-4) {
                continue;
            }
            final Vec3d lerpedPos = entity.getLerpedPos(tickProgress);
            final double x = lerpedPos.x;
            final double n8 = lerpedPos.y + entity.getHeight() * 0.5;
            final double z = lerpedPos.z;
            final double sqrt = Math.sqrt(lerpedPos.squaredDistanceTo(cameraPos));
            final float n9 = (float)MathHelper.clamp(sqrt / 22.0, 1.0, 6.0);
            final int n10 = (sqrt > 96.0) ? 28 : 56;
            final double n11 = 1.0 / Math.sqrt(n7);
            final double n12 = lerp.x * n11;
            final double n13 = lerp.y * n11;
            final double n14 = lerp.z * n11;
            double n15 = -n14;
            double n16 = 0.0;
            double n17 = n12;
            double a = n15 * n15 + n17 * n17;
            if (a < 1.0E-4) {
                n15 = 0.0;
                n16 = n14;
                n17 = -n13;
                a = n16 * n16 + n17 * n17;
            }
            final double n18 = 1.0 / Math.sqrt(a);
            final double n19 = n15 * n18;
            final double n20 = n16 * n18;
            final double n21 = n17 * n18;
            final double n22 = n20 * n14 - n21 * n13;
            final double n23 = n21 * n12 - n19 * n14;
            final double n24 = n19 * n13 - n20 * n12;
            final float n25 = MathHelper.clamp(entity.getWidth() * 0.5f, 0.09f, 0.22f) * n9;
            final double min = Math.min(2.4, Math.sqrt(n7) * 4.5);
            final double n26 = (0.45 + min * 0.3) * n9;
            final double n27 = (0.34 + min * 0.26) * n9;
            final double n28 = n4 * 0.3 + entity.getId() * 0.071;
            for (int j = 0; j < n10; ++j) {
                final double a2 = n28 + j * (1.0 / n10);
                final double n29 = a2 - Math.floor(a2);
                final float n30 = (float)Math.min(1.0, n29 / 0.22);
                final float n31 = (float)(1.0 - n29);
                final float n32 = n30 * n30 * (3.0f - 2.0f * n30) * (n31 * n31 * (3.0f - 2.0f * n31));
                if (n32 >= 0.02f) {
                    final double n33 = n29 * 9.42477796076938 + j * 2.399963 * 0.25 + n4 * 0.3;
                    final double n34 = n26 * n29;
                    final double n35 = n27 * (0.35 + j * 0.6180339887 % 1.0 * 0.75) * (0.25 + n29 * 0.75);
                    final double n36 = Math.cos(n33) * n35;
                    final double n37 = Math.sin(n33) * n35;
                    final double n38 = x - n12 * n34 + n19 * n36 + n22 * n37 - cameraPos.x;
                    final double n39 = n8 - n13 * n34 + n20 * n36 + n23 * n37 - cameraPos.y;
                    final double n40 = z - n14 * n34 + n21 * n36 + n24 * n37 - cameraPos.z;
                    final float n41 = n25 * (1.0f - (float)n29 * 0.55f);
                    final Color i1111IIl1ll1l111lIIl111lIl = array[j % 8];
                    this.II1Il11l111II11IIl(begin, n38, n39, n40, n41 * 2.2f, n32 * 0.7f, i1111IIl1ll1l111lIIl111lIl, false);
                    if (n32 > 0.3f) {
                        this.II1Il11l111II11IIl(begin, n38, n39, n40, n41, n32 * 1.9f, i1111IIl1ll1l111lIIl111lIl, true);
                    }
                }
            }
        }
        final BuiltBuffer endNullable = begin.endNullable();
        if (endNullable != null) {
            l1I1IlIlI11III1l111IllI11llIll.II1Il11l111II11IIl(endNullable);
        }
        RenderState.I11ll1111lIl11I(true);
        RenderState.lIllllll1I11IIIlllI11Il11l1();
        RenderState.III11lIlI();
        RenderState.Il1IIlI1II1lIl11();
    }
    
    @Override
    public void onDisable() {
        if (Predictions.__avt == 23070) {
            this.rr.clear();
            this.rs.clear();
            this.rt = List.of();
            this.ru.clear();
            this.rv.clear();
            this.rA.clear();
            this.rB.clear();
            this.rC.clear();
            this.rN.clear();
            this.rE.clear();
            this.rH.clear();
            this.rJ = null;
            super.onDisable();
            return;
        }
        throw new IllegalStateException();
    }
    
    private int II1Il11l111II11IIl(final Color i1111IIl1ll1l111lIIl111lIl, final float n) {
        return (int)(MathHelper.clamp(n, 0.0f, 1.0f) * 255.0f) << 24 | i1111IIl1ll1l111lIIl111lIl.ll1Il1I111I1II11l1() << 16 | i1111IIl1ll1l111lIIl111lIl.I11l1III1l11l1llII() << 8 | i1111IIl1ll1l111lIIl111lIl.l111lIlll1l();
    }
    
    public boolean IlIIlIlll1l11() {
        return this.isEnabled() && this.rg.getIndex() >= 1;
    }
    
    @EventTarget
    public void onRender2D(final Render2DEvent liIlIllI11II1I) {
        for (final l1I1IlllIlI l1I1IlllIlI : this.rr) {
            if (!ll1IIIII1I11l11.lllIlIIIII1l(l1I1IlllIlI.sq)) {
                continue;
            }
            final Vec3d lllI1l1lllIl1l1 = ll1IIIII1I11l11.lllI1l1lllIl1l1(l1I1IlllIlI.sq);
            final EntityESP dm = EntityESP.dm;
            dm.II1Il11l111II11IIl(liIlIllI11II1I.l1llII1IIlIlIIlI1(), (float)lllI1l1lllIl1l1.getX(), (float)lllI1l1lllIl1l1.getY() + EntityESP.lIlIll1IIIII1IIIIII1I11IIIlIII() / 2.0f, l1I1IlllIlI.sp, this.IlI11I1111I(l1I1IlllIlI.sr), dm.CloudSocial(l1I1IlllIlI.sq));
        }
    }
    
    private void II1Il11l111II11IIl(final Entity obj, final Vec3d vec3d, final int n) {
        Objects.requireNonNull(obj);
        switch (/* invokedynamic(!) */ProcyonInvokeDynamicHelper_1.invoke(obj, false)) {
            case 0: {
                this.rr.add(new l1I1IlllIlI(((ItemEntity)obj).getStack(), vec3d, n));
                break;
            }
            case 1: {
                this.rr.add(new l1I1IlllIlI(((ThrownItemEntity)obj).getStack(), vec3d, n));
                break;
            }
            case 2: {
                this.rr.add(new l1I1IlllIlI(((PersistentProjectileEntity)obj).getItemStack(), vec3d, n));
                break;
            }
        }
    }
    
    private int l1I1IlllIlI(final Color i1111IIl1ll1l111lIIl111lIl, final float n) {
        return MathHelper.clamp((int)(n * 255.0f), 0, 255) << 24 | i1111IIl1ll1l111lIIl111lIl.ll1Il1I111I1II11l1() << 16 | i1111IIl1ll1l111lIIl111lIl.I11l1III1l11l1llII() << 8 | i1111IIl1ll1l111lIIl111lIl.l111lIlll1l();
    }
    
    private Text l1lI1l1_R1(final int n) {
        return null;
    }
    
    public List<Entity> lIl1IIIIII1Illl1lIlIIl1l1() {
        return IllIlII1l1IIII11lllll1III1.lII11l1lIlIl1ll1I1II1IlllIIlll().filter(entity -> (entity instanceof PersistentProjectileEntity || entity instanceof ThrownItemEntity || (entity instanceof ItemEntity && this.rf.isEnabled())) && !this.I1l1llll1llIlIl1II11II(entity)).toList();
    }
    
    public HitResult II1Il11l111II11IIl(final ProjectileEntity projectileEntity) {
        return this.II1Il11l111II11IIl(projectileEntity.getEntityPos(), projectileEntity.getVelocity(), projectileEntity);
    }
    
    private boolean I1l1llll1llIlIl1II11II(final Entity entity) {
        final boolean b = this.rE.getOrDefault(entity.getId(), 0) >= 4;
        final boolean b2 = entity instanceof ItemEntity && (entity.isOnGround() || IllIlII1l1IIII11lllll1III1.II1Il11l111II11IIl(entity.getBoundingBox().expand(2.0), Blocks.WATER));
        return b || b2;
    }
    
    @EventTarget
    public void onRender3D(final Render3DEvent Render3DEvent) {
        if (Predictions.GC.player == null || Predictions.GC.world == null) {
            return;
        }
        this.II1Il11l111II11IIl(Render3DEvent.IIlIIl1I111lIl11l(), l1l11l1I1l1II1llII1I11.UserSearchApi((LivingEntity)Predictions.GC.player));
        if (!this.rs.isEmpty()) {
            this.IllI1l1l1(this.rs, Render3DEvent.I1l1I1I11Il1IllIl1());
        }
        if (this.rg.lI1IlIl1I11II111l11l(0) && !this.rt.isEmpty()) {
            this.II1Il11l111II11IIl(this.rt, System.currentTimeMillis());
        }
    }
    
    private Direction II1Il11l111II11IIl(final HitResult hitResult) {
        if (hitResult instanceof final BlockHitResult blockHitResult) {
            return blockHitResult.getSide();
        }
        final Vec3d normalize = hitResult.getPos().subtract(Predictions.GC.player.getEyePos()).normalize();
        return Direction.getFacing(normalize.x, normalize.y, normalize.z);
    }
    
    public List<HitResult> II1Il11l111II11IIl(final ItemStack itemStack, final Item item, final Rotation iii1I1III11II11llllIlII) {
        this.lI1l1I1lII1IIlIII1IlllIll1();
        final Item item2 = itemStack.getItem();
        Objects.requireNonNull(item2);
        final CrossbowItem crossbowItem = (CrossbowItem)item2;
        int n = 0;
        List<HitResult> list = null;
    Label_0416:
        while (true) {
            switch (/* invokedynamic(!) */ProcyonInvokeDynamicHelper_2.invoke(crossbowItem, n)) {
                case 0: {
                    final ExperienceBottleItem experienceBottleItem = (ExperienceBottleItem)crossbowItem;
                    list = this.II1Il11l111II11IIl(this.II1Il11l111II11IIl(itemStack, () -> new ExperienceBottleEntity((World)Predictions.GC.world, (LivingEntity)Predictions.GC.player, itemStack2)), iii1I1III11II11llllIlII, -20.0f, 0.7f);
                    break Label_0416;
                }
                case 1: {
                    final ThrowablePotionItem throwablePotionItem = (ThrowablePotionItem)crossbowItem;
                    list = this.II1Il11l111II11IIl(this.II1Il11l111II11IIl(itemStack, () -> new SplashPotionEntity((World)Predictions.GC.world, (LivingEntity)Predictions.GC.player, itemStack3)), iii1I1III11II11llllIlII, -20.0f, ThrowablePotionItem.POWER);
                    break Label_0416;
                }
                case 2: {
                    if (!((TridentItem)crossbowItem).equals(item) || Predictions.GC.player.getItemUseTime() < 10 || !this.I1l11l1lI1l1I(itemStack)) {
                        n = 3;
                        continue;
                    }
                    list = this.II1Il11l111II11IIl(this.II1Il11l111II11IIl(itemStack, () -> new TridentEntity((World)Predictions.GC.world, (LivingEntity)Predictions.GC.player, itemStack4)), iii1I1III11II11llllIlII, 0.0f, 2.5f);
                    break Label_0416;
                }
                case 3: {
                    final SnowballItem snowballItem = (SnowballItem)crossbowItem;
                    list = this.II1Il11l111II11IIl(this.II1Il11l111II11IIl(itemStack, () -> new SnowballEntity((World)Predictions.GC.world, (LivingEntity)Predictions.GC.player, itemStack5)), iii1I1III11II11llllIlII, 0.0f, SnowballItem.POWER);
                    break Label_0416;
                }
                case 4: {
                    final EggItem eggItem = (EggItem)crossbowItem;
                    list = this.II1Il11l111II11IIl(this.II1Il11l111II11IIl(itemStack, () -> new EggEntity((World)Predictions.GC.world, (LivingEntity)Predictions.GC.player, itemStack6)), iii1I1III11II11llllIlII, 0.0f, 1.5f);
                    break Label_0416;
                }
                case 5: {
                    final EnderPearlItem enderPearlItem = (EnderPearlItem)crossbowItem;
                    list = this.II1Il11l111II11IIl(this.II1Il11l111II11IIl(itemStack, () -> new EnderPearlEntity((World)Predictions.GC.world, (LivingEntity)Predictions.GC.player, itemStack7)), iii1I1III11II11llllIlII, 0.0f, EnderPearlItem.POWER);
                    break Label_0416;
                }
                case 6: {
                    if (!((BowItem)crossbowItem).equals(item) || !Predictions.GC.player.isUsingItem() || BowItem.getPullProgress(Predictions.GC.player.getItemUseTime()) < 0.1f) {
                        n = 7;
                        continue;
                    }
                    list = this.II1Il11l111II11IIl(this.II1Il11l111II11IIl(itemStack, () -> new ArrowEntity((World)Predictions.GC.world, (LivingEntity)Predictions.GC.player, itemStack8, itemStack8)), iii1I1III11II11llllIlII, 0.0f, BowItem.getPullProgress(Predictions.GC.player.getItemUseTime()) * 3.0f);
                    break Label_0416;
                }
                case 7: {
                    final CrossbowItem crossbowItem2 = crossbowItem;
                    if (!CrossbowItem.isCharged(itemStack)) {
                        n = 8;
                        continue;
                    }
                    list = this.II1Il11l111II11IIl(itemStack, iii1I1III11II11llllIlII);
                    break Label_0416;
                }
                default: {
                    list = null;
                    break Label_0416;
                }
            }
        }
        return list;
    }
    
    private Vec3d[] II1Il11l111II11IIl(final Entity obj, final Vec3d vec3d, final Vec3d vec3d2) {
        final boolean in = Predictions.GC.world.getFluidState(BlockPos.ofFloored((Position)vec3d)).isIn(FluidTags.WATER);
        final double finalGravity = obj.getFinalGravity();
        Objects.requireNonNull(obj);
        return switch (/* invokedynamic(!) */ProcyonInvokeDynamicHelper_3.invoke(obj, false)) {
            case 0 -> {
                final PersistentProjectileEntity persistentProjectileEntity = (PersistentProjectileEntity)obj;
                yield new Vec3d[] { vec3d2, vec3d2.multiply(in ? ((persistentProjectileEntity instanceof TridentEntity) ? 0.9900000095367432 : 0.6000000238418579) : 0.9900000095367432).subtract(0.0, finalGravity, 0.0) };
            }
            case 1 -> {
                final ThrownEntity thrownEntity = (ThrownEntity)obj;
                final Vec3d multiply = vec3d2.subtract(0.0, finalGravity, 0.0).multiply(in ? 0.800000011920929 : 0.9900000095367432);
                yield new Vec3d[] { multiply, multiply };
            }
            case 2 -> {
                final ItemEntity itemEntity = (ItemEntity)obj;
                final Vec3d vec3d3 = in ? new Vec3d(vec3d2.x * 0.9900000095367432, vec3d2.y + ((vec3d2.y < 0.05999999865889549) ? 5.000000237487257E-4 : 0.0), vec3d2.z * 0.9900000095367432) : vec3d2.subtract(0.0, finalGravity, 0.0);
                yield new Vec3d[] { vec3d3, vec3d3.multiply(0.9800000190734863, 0.98, 0.9800000190734863) };
            }
            case 3 -> {
                final FireworkRocketEntity fireworkRocketEntity = (FireworkRocketEntity)obj;
                yield new Vec3d[] { vec3d2, vec3d2 };
            }
            default -> new Vec3d[] { vec3d2, vec3d2.multiply(in ? 0.800000011920929 : 0.9900000095367432).subtract(0.0, finalGravity, 0.0) };
        };
    }
    
    private void lI1l1I1lII1IIlIII1IlllIll1() {
        if (Predictions.__avt == 23070) {
            if (Predictions.GC.world != this.rJ) {
                this.rv.clear();
                this.ru.clear();
                this.rC.clear();
                this.rJ = (World)Predictions.GC.world;
            }
            return;
        }
        throw new IllegalStateException();
    }
    
    private void lllI1lIIl11lIIIl1lI1() {
        final Map<Integer, Integer> rf = this.rF;
        rf.clear();
        IllIlII1l1IIII11lllll1III1.lII11l1lIlIl1ll1I1II1IlllIIlll().filter(entity -> entity instanceof PersistentProjectileEntity || entity instanceof ThrownItemEntity || entity instanceof ItemEntity).forEach(entity2 -> map.put(entity2.getId(), (entity2.getX() != entity2.lastX || entity2.getY() != entity2.lastY || entity2.getZ() != entity2.lastZ) ? 0 : (this.rE.getOrDefault(entity2.getId(), 0) + 1)));
        this.rF = this.rE;
        this.rE = rf;
    }
    
    @EventTarget
    public void onClientTick(final ClientTickEvent ClientTickEvent) {
        System.currentTimeMillis();
        for (final IllI1l1l1 illI1l1l1 : this.rA) {
            illI1l1l1.update();
            illI1l1l1.update();
            illI1l1l1.update();
        }
        this.rA.removeIf(illI1l1l2 -> n2 - illI1l1l2.sv > 600L);
        this.rr.clear();
        this.rs.clear();
        this.lI1l1I1lII1IIlIII1IlllIll1();
        if (Predictions.GC.player == null || Predictions.GC.world == null) {
            this.rt = List.of();
            this.rN.clear();
            this.rE.clear();
            this.rH.clear();
            return;
        }
        l1III1IIlIl11ll11ll1ll111();
        this.lllI1lIIl11lIIIl1lI1();
        this.rt = this.lIl1IIIIII1Illl1lIlIIl1l1();
        if (!this.rH.isEmpty()) {
            final HashSet set = new HashSet();
            final Iterator<Entity> iterator2 = this.rt.iterator();
            while (iterator2.hasNext()) {
                set.add(iterator2.next().getId());
            }
            this.rH.keySet().retainAll(set);
        }
        this.rN.clear();
        if (!this.rt.isEmpty()) {
            for (final Entity entity : Predictions.GC.world.getEntities()) {
                if (entity instanceof final LivingEntity livingEntity) {
                    if (livingEntity == Predictions.GC.player || !livingEntity.isAlive()) {
                        continue;
                    }
                    this.rN.add(livingEntity);
                }
            }
        }
        for (final Entity entity2 : this.rt) {
            Vec3d velocity = entity2.getVelocity();
            Vec3d entityPos = entity2.getEntityPos();
            int n = 0;
            final ArrayList list = new ArrayList();
            list.add(entityPos);
            final Entity entity3 = (entity2 instanceof ProjectileEntity) ? ((ProjectileEntity)entity2).getOwner() : null;
            final boolean b = !(entity2 instanceof ItemEntity);
            for (int i = 0; i < 300; ++i) {
                final Vec3d[] ii1Il11l111II11IIl = this.II1Il11l111II11IIl(entity2, entityPos, velocity);
                final Vec3d add = entityPos.add(ii1Il11l111II11IIl[0]);
                velocity = ii1Il11l111II11IIl[1];
                final BlockHitResult ii1Il11l111II11IIl2 = lIIII11lIIl1.II1Il11l111II11IIl(entityPos, add, RaycastContext.ShapeType.COLLIDER, entity2);
                final boolean b2 = ((HitResult)ii1Il11l111II11IIl2).getType() != HitResult.Type.MISS;
                final Vec3d vec3d = b2 ? ((HitResult)ii1Il11l111II11IIl2).getPos() : add;
                final Vec3d vec3d2 = b ? this.II1Il11l111II11IIl(entity2, entity3, entityPos, vec3d, lIl1IIlI1I1l1111I11(entity2.age + i + 1)) : null;
                entityPos = ((vec3d2 != null) ? vec3d2 : vec3d);
                list.add(entityPos);
                if (b2 || vec3d2 != null || entityPos.y < -128.0) {
                    this.II1Il11l111II11IIl(entity2, entityPos, n);
                    break;
                }
                ++n;
            }
            this.rs.add(list);
        }
    }
    
    private Vec3d II1Il11l111II11IIl(final List<Vec3d> list, final int n, final int n2) {
        Vec3d vec3d = Vec3d.ZERO;
        if (n > 0) {
            vec3d = vec3d.add(list.get(n).subtract((Vec3d)list.get(n - 1)));
        }
        if (n < n2 - 1) {
            vec3d = vec3d.add(list.get(n + 1).subtract((Vec3d)list.get(n)));
        }
        return (vec3d.lengthSquared() < 1.0E-8) ? null : vec3d.normalize();
    }
    
    private static Vec3d lI1IlIl1I11II111l11l(final float n, final float n2, final float n3) {
        final float n4 = 0.017453292f;
        return new Vec3d((double)(-MathHelper.sin((double)(n2 * n4)) * MathHelper.cos((double)(n * n4))), (double)(-MathHelper.sin((double)((n + n3) * n4))), (double)(MathHelper.cos((double)(n2 * n4)) * MathHelper.cos((double)(n * n4)))).normalize();
    }
    
    public boolean SkullItemFilter(final Entity entity) {
        return this.IlIIlIlll1l11() && entity != null && (entity instanceof PersistentProjectileEntity || entity instanceof ThrownItemEntity || (entity instanceof ItemEntity && this.rf.isEnabled())) && !this.I1l1llll1llIlIl1II11II(entity);
    }
    
    private void IllI1l1l1(final List<List<Vec3d>> list, final float n) {
        final Camera camera = Predictions.GC.getEntityRenderDispatcher().camera;
        final Vec3d cameraPos = camera.getCameraPos();
        Predictions.rm.identity().rotateX(camera.getPitch() * 0.017453292f).rotateY((camera.getYaw() + 180.0f) * 0.017453292f);
        GL11.glEnable(2881);
        RenderState.lllllll1ll11I();
        RenderState.IlI1I1llIIlI();
        RenderState.I11lI1lII1ll1IIlIIllI11l1l111();
        RenderState.I11ll1111lIl11I(false);
        RenderState.II1Il11l111II11IIl(SourceFactor.SRC_ALPHA, DestFactor.ONE, SourceFactor.ZERO, DestFactor.ONE);
        RenderState.II1Il11l111II11IIl(0, l1l1IIlI11l11I1l1l.WW);
        RenderState.Il11l1Il11("core/position_tex_color");
        final BufferBuilder begin = Tessellator.getInstance().begin(VertexFormat.DrawMode.QUADS, VertexFormats.POSITION_TEXTURE_COLOR);
        final float n2 = (float)(System.nanoTime() / 1.0E9 * 5.0 % 6.283185307179586);
        for (int i = 0; i < list.size(); ++i) {
            final List list2 = list.get(i);
            if (list2.size() >= 2) {
                List list3 = list2;
                if (i < this.rt.size()) {
                    list3 = new ArrayList(list2.size() + 1);
                    list3.add(this.rt.get(i).getLerpedPos(n));
                    list3.addAll(list2);
                }
                this.II1Il11l111II11IIl(list3, Vec3d.ZERO, cameraPos, n2);
                this.II1Il11l111II11IIl(begin, list3.size(), 0.28599998f, 0.3f);
                this.II1Il11l111II11IIl(begin, list3.size(), 0.11f, 0.9f);
            }
        }
        final BuiltBuffer endNullable = begin.endNullable();
        if (endNullable != null) {
            l1I1IlIlI11III1l111IllI11llIll.II1Il11l111II11IIl(endNullable);
        }
        RenderState.I11ll1111lIl11I(true);
        RenderState.II1Il1ll1I1I11I1IIl1I();
        RenderState.lIllllll1I11IIIlllI11Il11l1();
        RenderState.III11lIlI();
        GL11.glDisable(2881);
    }
    
    private List<HitResult> II1Il11l111II11IIl(final ProjectileEntity projectileEntity, final Rotation iii1I1III11II11llllIlII, final float n, final float n2) {
        return new ArrayList<HitResult>(Collections.singleton(this.II1Il11l111II11IIl(Predictions.GC.player.getEyePos().subtract(0.0, 0.10000000149011612, 0.0), lI1IlIl1I11II111l11l(iii1I1III11II11llllIlII.lIl11l1I1lllI1I1l(), iii1I1III11II11llllIlII.I1lIlI1lI11I1lIIII(), n).multiply((double)n2).add(this.lIIIlIlIIl111ll()), (Entity)projectileEntity, 300, 0, false)));
    }
    
    private static int Il1II1lIlll11II1111II1(final ItemStack itemStack) {
        final FireworksComponent fireworksComponent = (FireworksComponent)itemStack.get(DataComponentTypes.FIREWORKS);
        return 10 * (1 + ((fireworksComponent == null) ? 0 : fireworksComponent.flightDuration())) + 6;
    }
    
    public static final class l1I1IlllIlI
    {
        private final ItemStack sp;
        private final Vec3d sq;
        private final int sr;
        private static final int __avt = 23070;
        
        @Override
        public final int hashCode() {
            if (l1I1IlllIlI.__avt == 23070) {
                return /* invokedynamic(!) */ProcyonInvokeDynamicHelper_4.invoke(this);
            }
            throw new IllegalStateException();
        }
        
        private static int __aetherealVaultGate() {
            return 23070;
        }
        
        @Override
        public final boolean equals(final Object o) {
            return /* invokedynamic(!) */ProcyonInvokeDynamicHelper_5.invoke(this, o);
        }
        
        public ItemStack lll1IIIlIl1lIllll11ll() {
            return this.sp;
        }
        
        private l1I1IlllIlI(final ItemStack sp, final Vec3d sq, final int sr) {
            this.sp = sp;
            this.sq = sq;
            this.sr = sr;
        }
        
        public int I1ll11lI11I1II1I1I1l111lIIlll() {
            return this.sr;
        }
        
        @Override
        public final String toString() {
            if (l1I1IlllIlI.__avt == 23070) {
                return /* invokedynamic(!) */ProcyonInvokeDynamicHelper_6.invoke(this);
            }
            throw new IllegalStateException();
        }
        
        public Vec3d Ill1l1lI11Ill() {
            return this.sq;
        }
        
        // This helper class was generated by Procyon to approximate the behavior of an
        // 'invokedynamic' instruction that texture2 doesn't know how to interpret.
        public static final class ProcyonInvokeDynamicHelper_4
        {
            private static final MethodHandles.Lookup LOOKUP = MethodHandles.lookup();
            private static MethodHandle handle;
            private static volatile int fence;
            
            private static MethodHandle handle() {
                final MethodHandle handle = ProcyonInvokeDynamicHelper_4.handle;
                if (handle != null)
                    return handle;
                return ProcyonInvokeDynamicHelper_4.ensureHandle();
            }
            
            private static MethodHandle ensureHandle() {
                ProcyonInvokeDynamicHelper_4.fence = 0;
                MethodHandle handle = ProcyonInvokeDynamicHelper_4.handle;
                if (handle == null) {
                    MethodHandles.Lookup lookup = ProcyonInvokeDynamicHelper_4.LOOKUP;
                    try {
                        handle = ((CallSite)ObjectMethods.bootstrap(lookup, "hashCode", MethodType.methodType(int.class, l1I1IlllIlI.class), l1I1IlllIlI.class, "stack;pos;ticks", lookup.findGetter(l1I1IlllIlI.class, "sp", ItemStack.class), lookup.findGetter(l1I1IlllIlI.class, "sq", Vec3d.class), lookup.findGetter(l1I1IlllIlI.class, "sr", int.class))).dynamicInvoker();
                    }
                    catch (Throwable t) {
                        throw new UndeclaredThrowableException(t);
                    }
                    ProcyonInvokeDynamicHelper_4.fence = 1;
                    ProcyonInvokeDynamicHelper_4.handle = handle;
                    ProcyonInvokeDynamicHelper_4.fence = 0;
                }
                return handle;
            }
            
            private static int invoke(l1I1IlllIlI p0) {
                try {
                    return ProcyonInvokeDynamicHelper_4.handle().invokeExact(p0);
                }
                catch (Throwable t) {
                    throw new UndeclaredThrowableException(t);
                }
            }
        }
        
        // This helper class was generated by Procyon to approximate the behavior of an
        // 'invokedynamic' instruction that texture2 doesn't know how to interpret.
        public static final class ProcyonInvokeDynamicHelper_5
        {
            private static final MethodHandles.Lookup LOOKUP = MethodHandles.lookup();
            private static MethodHandle handle;
            private static volatile int fence;
            
            private static MethodHandle handle() {
                final MethodHandle handle = ProcyonInvokeDynamicHelper_5.handle;
                if (handle != null)
                    return handle;
                return ProcyonInvokeDynamicHelper_5.ensureHandle();
            }
            
            private static MethodHandle ensureHandle() {
                ProcyonInvokeDynamicHelper_5.fence = 0;
                MethodHandle handle = ProcyonInvokeDynamicHelper_5.handle;
                if (handle == null) {
                    MethodHandles.Lookup lookup = ProcyonInvokeDynamicHelper_5.LOOKUP;
                    try {
                        handle = ((CallSite)ObjectMethods.bootstrap(lookup, "equals", MethodType.methodType(boolean.class, l1I1IlllIlI.class, Object.class), l1I1IlllIlI.class, "stack;pos;ticks", lookup.findGetter(l1I1IlllIlI.class, "sp", ItemStack.class), lookup.findGetter(l1I1IlllIlI.class, "sq", Vec3d.class), lookup.findGetter(l1I1IlllIlI.class, "sr", int.class))).dynamicInvoker();
                    }
                    catch (Throwable t) {
                        throw new UndeclaredThrowableException(t);
                    }
                    ProcyonInvokeDynamicHelper_5.fence = 1;
                    ProcyonInvokeDynamicHelper_5.handle = handle;
                    ProcyonInvokeDynamicHelper_5.fence = 0;
                }
                return handle;
            }
            
            private static boolean invoke(l1I1IlllIlI p0, Object p1) {
                try {
                    return ProcyonInvokeDynamicHelper_5.handle().invokeExact(p0, p1);
                }
                catch (Throwable t) {
                    throw new UndeclaredThrowableException(t);
                }
            }
        }
        
        // This helper class was generated by Procyon to approximate the behavior of an
        // 'invokedynamic' instruction that texture2 doesn't know how to interpret.
        public static final class ProcyonInvokeDynamicHelper_6
        {
            private static final MethodHandles.Lookup LOOKUP = MethodHandles.lookup();
            private static MethodHandle handle;
            private static volatile int fence;
            
            private static MethodHandle handle() {
                final MethodHandle handle = ProcyonInvokeDynamicHelper_6.handle;
                if (handle != null)
                    return handle;
                return ProcyonInvokeDynamicHelper_6.ensureHandle();
            }
            
            private static MethodHandle ensureHandle() {
                ProcyonInvokeDynamicHelper_6.fence = 0;
                MethodHandle handle = ProcyonInvokeDynamicHelper_6.handle;
                if (handle == null) {
                    MethodHandles.Lookup lookup = ProcyonInvokeDynamicHelper_6.LOOKUP;
                    try {
                        handle = ((CallSite)ObjectMethods.bootstrap(lookup, "toString", MethodType.methodType(String.class, l1I1IlllIlI.class), l1I1IlllIlI.class, "stack;pos;ticks", lookup.findGetter(l1I1IlllIlI.class, "sp", ItemStack.class), lookup.findGetter(l1I1IlllIlI.class, "sq", Vec3d.class), lookup.findGetter(l1I1IlllIlI.class, "sr", int.class))).dynamicInvoker();
                    }
                    catch (Throwable t) {
                        throw new UndeclaredThrowableException(t);
                    }
                    ProcyonInvokeDynamicHelper_6.fence = 1;
                    ProcyonInvokeDynamicHelper_6.handle = handle;
                    ProcyonInvokeDynamicHelper_6.fence = 0;
                }
                return handle;
            }
            
            private static String invoke(l1I1IlllIlI p0) {
                try {
                    return ProcyonInvokeDynamicHelper_6.handle().invokeExact(p0);
                }
                catch (Throwable t) {
                    throw new UndeclaredThrowableException(t);
                }
            }
        }
    }
    
    public static final class II1Il11l111II11IIl
    {
        private final int sm;
        private final World sn;
        private final List<HitResult> so;
        private static final int __avt = 23070;
        
        public World lIIIl1lIIl1ll1l1IlIII1ll() {
            return this.sn;
        }
        
        @Override
        public final boolean equals(final Object o) {
            return /* invokedynamic(!) */ProcyonInvokeDynamicHelper_7.invoke(this, o);
        }
        
        private II1Il11l111II11IIl(final int sm, final World sn, final List<HitResult> so) {
            this.sm = sm;
            this.sn = sn;
            this.so = so;
        }
        
        private static int __aetherealVaultGate() {
            return 23070;
        }
        
        public int l1l1IlllllI111l1II1IIIl1() {
            return this.sm;
        }
        
        @Override
        public final String toString() {
            if (II1Il11l111II11IIl.__avt == 23070) {
                return /* invokedynamic(!) */ProcyonInvokeDynamicHelper_8.invoke(this);
            }
            throw new IllegalStateException();
        }
        
        @Override
        public final int hashCode() {
            if (II1Il11l111II11IIl.__avt == 23070) {
                return /* invokedynamic(!) */ProcyonInvokeDynamicHelper_9.invoke(this);
            }
            throw new IllegalStateException();
        }
        
        public List<HitResult> I1IIIIIIlIl11ll111lIl1ll1l() {
            return this.so;
        }
        
        // This helper class was generated by Procyon to approximate the behavior of an
        // 'invokedynamic' instruction that texture2 doesn't know how to interpret.
        public static final class ProcyonInvokeDynamicHelper_7
        {
            private static final MethodHandles.Lookup LOOKUP = MethodHandles.lookup();
            private static MethodHandle handle;
            private static volatile int fence;
            
            private static MethodHandle handle() {
                final MethodHandle handle = ProcyonInvokeDynamicHelper_7.handle;
                if (handle != null)
                    return handle;
                return ProcyonInvokeDynamicHelper_7.ensureHandle();
            }
            
            private static MethodHandle ensureHandle() {
                ProcyonInvokeDynamicHelper_7.fence = 0;
                MethodHandle handle = ProcyonInvokeDynamicHelper_7.handle;
                if (handle == null) {
                    MethodHandles.Lookup lookup = ProcyonInvokeDynamicHelper_7.LOOKUP;
                    try {
                        handle = ((CallSite)ObjectMethods.bootstrap(lookup, "equals", MethodType.methodType(boolean.class, II1Il11l111II11IIl.class, Object.class), II1Il11l111II11IIl.class, "tick;world;results", lookup.findGetter(II1Il11l111II11IIl.class, "sm", int.class), lookup.findGetter(II1Il11l111II11IIl.class, "sn", World.class), lookup.findGetter(II1Il11l111II11IIl.class, "so", List.class))).dynamicInvoker();
                    }
                    catch (Throwable t) {
                        throw new UndeclaredThrowableException(t);
                    }
                    ProcyonInvokeDynamicHelper_7.fence = 1;
                    ProcyonInvokeDynamicHelper_7.handle = handle;
                    ProcyonInvokeDynamicHelper_7.fence = 0;
                }
                return handle;
            }
            
            private static boolean invoke(II1Il11l111II11IIl p0, Object p1) {
                try {
                    return ProcyonInvokeDynamicHelper_7.handle().invokeExact(p0, p1);
                }
                catch (Throwable t) {
                    throw new UndeclaredThrowableException(t);
                }
            }
        }
        
        // This helper class was generated by Procyon to approximate the behavior of an
        // 'invokedynamic' instruction that texture2 doesn't know how to interpret.
        public static final class ProcyonInvokeDynamicHelper_8
        {
            private static final MethodHandles.Lookup LOOKUP = MethodHandles.lookup();
            private static MethodHandle handle;
            private static volatile int fence;
            
            private static MethodHandle handle() {
                final MethodHandle handle = ProcyonInvokeDynamicHelper_8.handle;
                if (handle != null)
                    return handle;
                return ProcyonInvokeDynamicHelper_8.ensureHandle();
            }
            
            private static MethodHandle ensureHandle() {
                ProcyonInvokeDynamicHelper_8.fence = 0;
                MethodHandle handle = ProcyonInvokeDynamicHelper_8.handle;
                if (handle == null) {
                    MethodHandles.Lookup lookup = ProcyonInvokeDynamicHelper_8.LOOKUP;
                    try {
                        handle = ((CallSite)ObjectMethods.bootstrap(lookup, "toString", MethodType.methodType(String.class, II1Il11l111II11IIl.class), II1Il11l111II11IIl.class, "tick;world;results", lookup.findGetter(II1Il11l111II11IIl.class, "sm", int.class), lookup.findGetter(II1Il11l111II11IIl.class, "sn", World.class), lookup.findGetter(II1Il11l111II11IIl.class, "so", List.class))).dynamicInvoker();
                    }
                    catch (Throwable t) {
                        throw new UndeclaredThrowableException(t);
                    }
                    ProcyonInvokeDynamicHelper_8.fence = 1;
                    ProcyonInvokeDynamicHelper_8.handle = handle;
                    ProcyonInvokeDynamicHelper_8.fence = 0;
                }
                return handle;
            }
            
            private static String invoke(II1Il11l111II11IIl p0) {
                try {
                    return ProcyonInvokeDynamicHelper_8.handle().invokeExact(p0);
                }
                catch (Throwable t) {
                    throw new UndeclaredThrowableException(t);
                }
            }
        }
        
        // This helper class was generated by Procyon to approximate the behavior of an
        // 'invokedynamic' instruction that texture2 doesn't know how to interpret.
        public static final class ProcyonInvokeDynamicHelper_9
        {
            private static final MethodHandles.Lookup LOOKUP = MethodHandles.lookup();
            private static MethodHandle handle;
            private static volatile int fence;
            
            private static MethodHandle handle() {
                final MethodHandle handle = ProcyonInvokeDynamicHelper_9.handle;
                if (handle != null)
                    return handle;
                return ProcyonInvokeDynamicHelper_9.ensureHandle();
            }
            
            private static MethodHandle ensureHandle() {
                ProcyonInvokeDynamicHelper_9.fence = 0;
                MethodHandle handle = ProcyonInvokeDynamicHelper_9.handle;
                if (handle == null) {
                    MethodHandles.Lookup lookup = ProcyonInvokeDynamicHelper_9.LOOKUP;
                    try {
                        handle = ((CallSite)ObjectMethods.bootstrap(lookup, "hashCode", MethodType.methodType(int.class, II1Il11l111II11IIl.class), II1Il11l111II11IIl.class, "tick;world;results", lookup.findGetter(II1Il11l111II11IIl.class, "sm", int.class), lookup.findGetter(II1Il11l111II11IIl.class, "sn", World.class), lookup.findGetter(II1Il11l111II11IIl.class, "so", List.class))).dynamicInvoker();
                    }
                    catch (Throwable t) {
                        throw new UndeclaredThrowableException(t);
                    }
                    ProcyonInvokeDynamicHelper_9.fence = 1;
                    ProcyonInvokeDynamicHelper_9.handle = handle;
                    ProcyonInvokeDynamicHelper_9.fence = 0;
                }
                return handle;
            }
            
            private static int invoke(II1Il11l111II11IIl p0) {
                try {
                    return ProcyonInvokeDynamicHelper_9.handle().invokeExact(p0);
                }
                catch (Throwable t) {
                    throw new UndeclaredThrowableException(t);
                }
            }
        }
    }
    
    public static class IllI1l1l1
    {
        double I1IIl1l1I;
        double I11IlIIlI11l111lIIlIl1lIl;
        double lIlIlI1l11lI1ll1lIll1I;
        double ss;
        double st;
        double su;
        int colorIndex;
        long sv;
        private static final int __avt = 23070;
        
        private static int __aetherealVaultGate() {
            return 23070;
        }
        
        IllI1l1l1(final double i1IIl1l1I, final double i11IlIIlI11l111lIIlIl1lIl, final double lIlIlI1l11lI1ll1lIll1I, final double ss, final double st, final double su, final int colorIndex, final long sv) {
            this.I1IIl1l1I = i1IIl1l1I;
            this.I11IlIIlI11l111lIIlIl1lIl = i11IlIIlI11l111lIIlIl1lIl;
            this.lIlIlI1l11lI1ll1lIll1I = lIlIlI1l11lI1ll1lIll1I;
            this.ss = ss;
            this.st = st;
            this.su = su;
            this.colorIndex = colorIndex;
            this.sv = sv;
        }
        
        void update() {
            if (IllI1l1l1.__avt == 23070) {
                this.I1IIl1l1I += this.ss;
                this.I11IlIIlI11l111lIIlIl1lIl += this.st;
                this.lIlIlI1l11lI1ll1lIll1I += this.su;
                this.st -= 0.002;
                this.ss *= 0.98;
                this.st *= 0.98;
                this.su *= 0.98;
                return;
            }
            throw new IllegalStateException();
        }
    }
    
    // This helper class was generated by Procyon to approximate the behavior of an
    // 'invokedynamic' instruction that texture2 doesn't know how to interpret.
    public static final class ProcyonInvokeDynamicHelper_1
    {
        private static final MethodHandles.Lookup LOOKUP = MethodHandles.lookup();
        private static MethodHandle handle;
        private static volatile int fence;
        
        private static MethodHandle handle() {
            final MethodHandle handle = ProcyonInvokeDynamicHelper_1.handle;
            if (handle != null)
                return handle;
            return ProcyonInvokeDynamicHelper_1.ensureHandle();
        }
        
        private static MethodHandle ensureHandle() {
            ProcyonInvokeDynamicHelper_1.fence = 0;
            MethodHandle handle = ProcyonInvokeDynamicHelper_1.handle;
            if (handle == null) {
                MethodHandles.Lookup lookup = ProcyonInvokeDynamicHelper_1.LOOKUP;
                try {
                    handle = ((CallSite)SwitchBootstraps.typeSwitch(lookup, "typeSwitch", MethodType.methodType(int.class, Object.class, int.class), ItemEntity.class, ThrownItemEntity.class, PersistentProjectileEntity.class)).dynamicInvoker();
                }
                catch (Throwable t) {
                    throw new UndeclaredThrowableException(t);
                }
                ProcyonInvokeDynamicHelper_1.fence = 1;
                ProcyonInvokeDynamicHelper_1.handle = handle;
                ProcyonInvokeDynamicHelper_1.fence = 0;
            }
            return handle;
        }
        
        private static int invoke(Object p0, int p1) {
            try {
                return ProcyonInvokeDynamicHelper_1.handle().invokeExact(p0, p1);
            }
            catch (Throwable t) {
                throw new UndeclaredThrowableException(t);
            }
        }
    }
    
    // This helper class was generated by Procyon to approximate the behavior of an
    // 'invokedynamic' instruction that texture2 doesn't know how to interpret.
    public static final class ProcyonInvokeDynamicHelper_2
    {
        private static final MethodHandles.Lookup LOOKUP = MethodHandles.lookup();
        private static MethodHandle handle;
        private static volatile int fence;
        
        private static MethodHandle handle() {
            final MethodHandle handle = ProcyonInvokeDynamicHelper_2.handle;
            if (handle != null)
                return handle;
            return ProcyonInvokeDynamicHelper_2.ensureHandle();
        }
        
        private static MethodHandle ensureHandle() {
            ProcyonInvokeDynamicHelper_2.fence = 0;
            MethodHandle handle = ProcyonInvokeDynamicHelper_2.handle;
            if (handle == null) {
                MethodHandles.Lookup lookup = ProcyonInvokeDynamicHelper_2.LOOKUP;
                try {
                    handle = ((CallSite)SwitchBootstraps.typeSwitch(lookup, "typeSwitch", MethodType.methodType(int.class, Object.class, int.class), ExperienceBottleItem.class, ThrowablePotionItem.class, TridentItem.class, SnowballItem.class, EggItem.class, EnderPearlItem.class, BowItem.class, CrossbowItem.class)).dynamicInvoker();
                }
                catch (Throwable t) {
                    throw new UndeclaredThrowableException(t);
                }
                ProcyonInvokeDynamicHelper_2.fence = 1;
                ProcyonInvokeDynamicHelper_2.handle = handle;
                ProcyonInvokeDynamicHelper_2.fence = 0;
            }
            return handle;
        }
        
        private static int invoke(Object p0, int p1) {
            try {
                return ProcyonInvokeDynamicHelper_2.handle().invokeExact(p0, p1);
            }
            catch (Throwable t) {
                throw new UndeclaredThrowableException(t);
            }
        }
    }
    
    // This helper class was generated by Procyon to approximate the behavior of an
    // 'invokedynamic' instruction that texture2 doesn't know how to interpret.
    public static final class ProcyonInvokeDynamicHelper_3
    {
        private static final MethodHandles.Lookup LOOKUP = MethodHandles.lookup();
        private static MethodHandle handle;
        private static volatile int fence;
        
        private static MethodHandle handle() {
            final MethodHandle handle = ProcyonInvokeDynamicHelper_3.handle;
            if (handle != null)
                return handle;
            return ProcyonInvokeDynamicHelper_3.ensureHandle();
        }
        
        private static MethodHandle ensureHandle() {
            ProcyonInvokeDynamicHelper_3.fence = 0;
            MethodHandle handle = ProcyonInvokeDynamicHelper_3.handle;
            if (handle == null) {
                MethodHandles.Lookup lookup = ProcyonInvokeDynamicHelper_3.LOOKUP;
                try {
                    handle = ((CallSite)SwitchBootstraps.typeSwitch(lookup, "typeSwitch", MethodType.methodType(int.class, Object.class, int.class), PersistentProjectileEntity.class, ThrownEntity.class, ItemEntity.class, FireworkRocketEntity.class)).dynamicInvoker();
                }
                catch (Throwable t) {
                    throw new UndeclaredThrowableException(t);
                }
                ProcyonInvokeDynamicHelper_3.fence = 1;
                ProcyonInvokeDynamicHelper_3.handle = handle;
                ProcyonInvokeDynamicHelper_3.fence = 0;
            }
            return handle;
        }
        
        private static int invoke(Object p0, int p1) {
            try {
                return ProcyonInvokeDynamicHelper_3.handle().invokeExact(p0, p1);
            }
            catch (Throwable t) {
                throw new UndeclaredThrowableException(t);
            }
        }
    }
}
