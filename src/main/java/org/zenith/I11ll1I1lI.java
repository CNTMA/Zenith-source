/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  texture2.unimi.dsi.fastutil.floats.Float2FloatOpenHashMap
 *  texture2.unimi.dsi.fastutil.ints.Int2ObjectOpenHashMap
 *  texture2.unimi.dsi.fastutil.longs.Long2ObjectOpenHashMap
 *  texture2.unimi.dsi.fastutil.objects.Object2IntMap$Entry
 *  texture2.unimi.dsi.fastutil.objects.Reference2FloatOpenHashMap
 */
package org.zenith;

import texture2.unimi.dsi.fastutil.floats.Float2FloatOpenHashMap;
import texture2.unimi.dsi.fastutil.ints.Int2ObjectOpenHashMap;
import texture2.unimi.dsi.fastutil.longs.Long2ObjectOpenHashMap;
import texture2.unimi.dsi.fastutil.objects.Object2IntMap;
import texture2.unimi.dsi.fastutil.objects.Reference2FloatOpenHashMap;
import java.lang.invoke.MethodHandle;
import java.lang.ref.WeakReference;
import java.lang.reflect.Field;
import java.lang.runtime.ObjectMethods;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Optional;
import net.minecraft.block.Block;
import net.minecraft.block.BlockState;
import net.minecraft.block.Blocks;
import net.minecraft.block.FluidBlock;
import net.minecraft.block.PowderSnowBlock;
import net.minecraft.block.ScaffoldingBlock;
import net.minecraft.block.ShapeContext;
import net.minecraft.client.world.ClientWorld;
import net.minecraft.component.DataComponentTypes;
import net.minecraft.component.EnchantmentEffectComponentTypes;
import net.minecraft.component.type.ItemEnchantmentsComponent;
import net.minecraft.enchantment.Enchantment;
import net.minecraft.enchantment.EnchantmentHelper;
import net.minecraft.enchantment.Enchantments;
import net.minecraft.enchantment.effect.EnchantmentEffectEntry;
import net.minecraft.enchantment.effect.EnchantmentValueEffect;
import net.minecraft.entity.EquipmentSlot;
import net.minecraft.entity.LivingEntity;
import net.minecraft.entity.attribute.EntityAttributes;
import net.minecraft.entity.damage.DamageType;
import net.minecraft.entity.damage.DamageTypes;
import net.minecraft.entity.effect.StatusEffectInstance;
import net.minecraft.entity.effect.StatusEffects;
import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.item.ItemStack;
import net.minecraft.loot.condition.AllOfLootCondition;
import net.minecraft.loot.condition.AlternativeLootCondition;
import net.minecraft.loot.condition.AnyOfLootCondition;
import net.minecraft.loot.condition.DamageSourcePropertiesLootCondition;
import net.minecraft.loot.condition.InvertedLootCondition;
import net.minecraft.loot.condition.LootCondition;
import net.minecraft.predicate.TagPredicate;
import net.minecraft.predicate.entity.DamageSourcePredicate;
import net.minecraft.registry.DynamicRegistryManager;
import net.minecraft.registry.Registry;
import net.minecraft.registry.RegistryKeys;
import net.minecraft.registry.entry.RegistryEntry;
import net.minecraft.registry.tag.DamageTypeTags;
import net.minecraft.registry.tag.TagKey;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.Box;
import net.minecraft.util.math.MathHelper;
import net.minecraft.util.math.Vec3d;
import net.minecraft.util.math.random.Random;
import net.minecraft.util.shape.VoxelShape;
import net.minecraft.util.shape.VoxelShapes;
import net.minecraft.world.BlockView;
import net.minecraft.world.Difficulty;
import org.zenith.client.screens.nlgui.style.ZenithStyle;
import org.zenith.Globals;
import org.zenith.utility.render.display.base.Animation;

public final class I11ll1I1lI
implements Globals {
    public static final float IIlIl11II1IlII1IlIlII1lIlII11l = 6.0f;
    public static final float Il1IllllIII1ll1Il11lI1111II1 = 5.0f;
    private static final EquipmentSlot[] IIIll1l1lII1II1;
    private static final BlockState III1llI1Il;
    private static final int IIl1l1I1l = 40;
    private static final int Il11I1lI1I1IIl11I11IIII11I = 20;
    private static final int Il1111ll1lIlI1II1IIllIIlI1 = 16384;
    private static final byte l1I1l1II1lI1I = 0;
    private static final byte IlI1I1ll11ll1IIlllIlll111l = 1;
    private static final byte l11IllI1111ll = 2;
    private static final byte l1IIIll1II1l1II111l11lI11II = 0;
    private static final byte llllllIlI1I = 1;
    private static final byte IIII1I1ll11 = 2;
    private static Field lII111111lI1lII;
    private static boolean lll1ll1l1Il;
    private final Map<l1I1IlllIlI, II1Il11l111II11IIl> II1lIll1ll111I11IlI1l1 = new HashMap<l1I1IlllIlI, II1Il11l111II11IIl>();
    private final Int2ObjectOpenHashMap<IllI1l1l1> I1lI1IIlll1lIll1l1 = new Int2ObjectOpenHashMap();
    private final l1lll11l1l llIl1I11l1II1IIl1I1111 = new l1lll11l1l();
    private final Random IIIlIIIlll1l11I11 = Random.create(0L);
    private WeakReference<ClientWorld> Il11l1III1I1I111I = new WeakReference<Object>(null);
    private int IIl1111llIIIl1lII1lIlI;
    private int ll1Illl1Il1I11lI;
    private int II1l1ll1Il11l1l;
    private DynamicRegistryManager IIlIlI1l;
    private RegistryEntry<Enchantment> II1l1Il1II1lIlI;
    private RegistryEntry<Enchantment> ll11l1IlI1Il1;
    private RegistryEntry<DamageType> l1I1l1Il11lII11I1I1II1l11I1ll;
    private RegistryEntry<DamageType> I1lIIIIIll1llIll1l1II1II1IIIl;
    private static final int __avt = 23070;

    public float II1Il11l111II11IIl(Vec3d vec3d, float f, LivingEntity livingEntity, Box box, BlockPos blockPos, BlockPos blockPos2, BlockState blockState) {
        return this.IllI1l1l1(livingEntity, this.l1I1IlllIlI(vec3d, f, livingEntity, box, blockPos, blockPos2, blockState));
    }

    public void Il1l111I111III11I1111ll1() {
        this.II1lIll1ll111I11IlI1l1.clear();
        this.II1l1ll1Il11l1l = 0;
    }

    private void I1lIl1lIIl1l111lllIlIIlIIlI1() {
    }

    public boolean II1Il11l111II11IIl(Vec3d vec3d, float f, LivingEntity livingEntity, Box box, BlockPos blockPos, BlockPos blockPos2, float f2) {
        return this.II1Il11l111II11IIl(vec3d, f, livingEntity, box, blockPos, blockPos2, null, f2);
    }

    private int II1Il11l111II11IIl(LivingEntity livingEntity, double range, double d2, boolean bl, int n, float f) {
        int n2;
        for (n2 = MathHelper.clamp(this.l1I1IlllIlI(livingEntity, range, d2, bl, n, f), 1, n); n2 > 1 && this.IllI1l1l1(livingEntity, this.II1Il11l111II11IIl(range, d2, bl, (float)(n2 - 1) / (float)n)) >= f; --n2) {
        }
        while (n2 < n && this.IllI1l1l1(livingEntity, this.II1Il11l111II11IIl(range, d2, bl, (float)n2 / (float)n)) < f) {
            ++n2;
        }
        return n2;
    }

    private float II1Il11l111II11IIl(Vec3d vec3d, LivingEntity livingEntity, Box box, BlockPos blockPos, BlockPos blockPos2, BlockState blockState) {
        II1Il11l111II11IIl iI1Il11l111II11IIl = this.l1I1IlllIlI(vec3d, livingEntity, box, blockPos, blockPos2, blockState);
        if (iI1Il11l111II11IIl == null) {
            return 0.0f;
        }
        if (!iI1Il11l111II11IIl.IIIlll11II11lIlIll11lIll) {
            this.II1Il11l111II11IIl(iI1Il11l111II11IIl, 0);
        }
        return iI1Il11l111II11IIl.value();
    }

    private void llIlI1lll1I1II111l1lII() {
        ClientWorld clientWorld = I11ll1I1lI.GC.world;
        if (clientWorld == null) {
            return;
        }
        DynamicRegistryManager dynamicRegistryManager = clientWorld.getRegistryManager();
        if (this.IIlIlI1l == dynamicRegistryManager) {
            return;
        }
        Registry registry = dynamicRegistryManager.getOptional(RegistryKeys.ENCHANTMENT).orElse(null);
        this.II1l1Il1II1lIlI = registry == null ? null : (RegistryEntry)registry.getOptional(Enchantments.PROTECTION).orElse(null);
        this.ll11l1IlI1Il1 = registry == null ? null : (RegistryEntry)registry.getOptional(Enchantments.BLAST_PROTECTION).orElse(null);
        Registry registry2 = dynamicRegistryManager.getOptional(RegistryKeys.DAMAGE_TYPE).orElse(null);
        this.l1I1l1Il11lII11I1I1II1l11I1ll = registry2 == null ? null : (RegistryEntry)registry2.getOptional(DamageTypes.PLAYER_EXPLOSION).orElse(null);
        this.I1lIIIIIll1llIll1l1II1II1IIIl = registry2 == null ? null : (RegistryEntry)registry2.getOptional(DamageTypes.PLAYER_ATTACK).orElse(null);
        this.IIlIlI1l = dynamicRegistryManager;
    }

    private static byte II1Il11l111II11IIl(RegistryEntry<DamageType> registryEntry, TagKey<DamageType> tagKey, boolean bl) {
        if (registryEntry != null) {
            return registryEntry.isIn(tagKey) ? (byte)1 : 0;
        }
        if (tagKey.equals(DamageTypeTags.IS_EXPLOSION)) {
            return bl ? (byte)1 : 0;
        }
        return tagKey.equals(DamageTypeTags.BYPASSES_INVULNERABILITY) ? (byte)0 : 2;
    }

    private float l1I1IlllIlI(LivingEntity livingEntity, float f, RegistryEntry<DamageType> registryEntry, float f2) {
        float f3;
        if (livingEntity == null || f <= 0.0f) {
            return 0.0f;
        }
        for (f3 = f; this.II1Il11l111II11IIl(livingEntity, f3, registryEntry) * f2 < f && f3 < 10000.0f; f3 *= 2.0f) {
        }
        float f4 = f3 == f ? 0.0f : f3 * 0.5f;
        for (int i = 0; i < 24; ++i) {
            float f5 = (f4 + f3) * 0.5f;
            if (this.II1Il11l111II11IIl(livingEntity, f5, registryEntry) * f2 < f) {
                f4 = f5;
                continue;
            }
            f3 = f5;
        }
        return f3;
    }

    public float lIIl11l111lIIl1ll(LivingEntity livingEntity, float f) {
        return this.II1Il11l111II11IIl(livingEntity, f, 1.0f);
    }

    public float l1lll11l1l(LivingEntity livingEntity, float f) {
        if (livingEntity == null || f <= 0.0f) {
            return 0.0f;
        }
        IllI1l1l1 illI1l1l1 = this.I1l1llll1llIlIl1II11II(livingEntity);
        float f2 = illI1l1l1.II1IIIII1ll1IIIl1lI1l1IIlI1I(f) * illI1l1l1.I1l1l1I1III1;
        return Math.max(0.0f, I11ll1I1lI.I1lIl1lIIl1l111lllIlIIlIIlI1(f2, illI1l1l1.l11llIIIIll()));
    }

    private void l1l11II1IIIl1IlIlIll() {
        ClientWorld clientWorld = I11ll1I1lI.GC.world;
        if (this.Il11l1III1I1I111I.get() != clientWorld) {
            this.Il1l111I111III11I1111ll1();
            this.I1lI1IIlll1lIll1l1.clear();
            this.Il11l1III1I1I111I = new WeakReference<ClientWorld>(clientWorld);
        }
    }

    private float II1Il11l111II11IIl(LivingEntity livingEntity, RegistryEntry<DamageType> registryEntry, boolean bl) {
        try {
            this.IIIlIIIlll1l11I11.setSeed(0L);
            float f = 0.0f;
            for (EquipmentSlot equipmentSlot : EquipmentSlot.VALUES) {
                ItemEnchantmentsComponent itemEnchantmentsComponent;
                ItemStack itemStack = livingEntity.getEquippedStack(equipmentSlot);
                if (itemStack.isEmpty() || (itemEnchantmentsComponent = itemStack.get(DataComponentTypes.ENCHANTMENTS)) == null || itemEnchantmentsComponent.isEmpty()) continue;
                for (Object2IntMap.Entry<RegistryEntry<Enchantment>> entry : itemEnchantmentsComponent.getEnchantmentEntries()) {
                    RegistryEntry registryEntry2 = (RegistryEntry)entry.getKey();
                    if (!((Enchantment)registryEntry2.value()).slotMatches(equipmentSlot)) continue;
                    int n = entry.getIntValue();
                    for (EnchantmentEffectEntry enchantmentEffectEntry : ((Enchantment)registryEntry2.value()).getEffect(EnchantmentEffectComponentTypes.DAMAGE_PROTECTION)) {
                        if (!this.II1Il11l111II11IIl(enchantmentEffectEntry, registryEntry2, registryEntry, bl)) continue;
                        f = ((EnchantmentValueEffect)enchantmentEffectEntry.effect()).apply(n, this.IIIlIIIlll1l11I11, f);
                    }
                }
            }
            return f;
        }
        catch (RuntimeException runtimeException) {
            return this.II1Il11l111II11IIl(livingEntity, bl);
        }
    }

    public boolean II1Il11l111II11IIl(Vec3d vec3d, float f, LivingEntity livingEntity, Box box, BlockPos blockPos, BlockPos blockPos2, BlockState blockState, float f2) {
        if (Float.isNaN(f2)) {
            return false;
        }
        if (livingEntity == null || box == null || I11ll1I1lI.GC.world == null || livingEntity.isRemoved()) {
            return 0.0f >= f2;
        }
        double range = (double)f * 2.0;
        Vec3d vec3d2 = new Vec3d((box.minX + box.maxX) * 0.5, box.minY, (box.minZ + box.maxZ) * 0.5);
        double d2 = vec3d2.distanceTo(vec3d) / range;
        if (d2 > 1.0) {
            return 0.0f >= f2;
        }
        boolean bl = livingEntity instanceof PlayerEntity;
        if (this.IllI1l1l1(livingEntity, this.II1Il11l111II11IIl(d2, range, bl, 1.0f)) < f2) {
            return false;
        }
        if (this.IllI1l1l1(livingEntity, this.II1Il11l111II11IIl(d2, range, bl, 0.0f)) >= f2) {
            return true;
        }
        II1Il11l111II11IIl iI1Il11l111II11IIl = this.l1I1IlllIlI(vec3d, livingEntity, box, blockPos, blockPos2, blockState);
        if (iI1Il11l111II11IIl == null) {
            return false;
        }
        if (iI1Il11l111II11IIl.IIIlll11II11lIlIll11lIll) {
            return this.IllI1l1l1(livingEntity, this.II1Il11l111II11IIl(d2, range, bl, iI1Il11l111II11IIl.value())) >= f2;
        }
        int n = this.II1Il11l111II11IIl(livingEntity, d2, range, bl, iI1Il11l111II11IIl.lIlI1llI1I111111lIII111l1, f2);
        if (iI1Il11l111II11IIl.lIl1I1I1lIIIlI1IlIIIlII1lI1II < n && iI1Il11l111II11IIl.lIl1I1I1lIIIlI1IlIIIlII1lI1II + iI1Il11l111II11IIl.lIlI1llI1I111111lIII111l1 - iI1Il11l111II11IIl.IIl111I1IlI >= n) {
            this.II1Il11l111II11IIl(iI1Il11l111II11IIl, n);
        }
        return iI1Il11l111II11IIl.lIl1I1I1lIIIlI1IlIIIlII1lI1II >= n;
    }

    private IllI1l1l1 I1l1llll1llIlIl1II11II(LivingEntity livingEntity) {
        IllI1l1l1 illI1l1l1 = (IllI1l1l1)this.I1lI1IIlll1lIll1l1.get(livingEntity.getId());
        if (illI1l1l1 == null || illI1l1l1.IIl111lIlIll1I1III11 != livingEntity) {
            illI1l1l1 = new IllI1l1l1(livingEntity);
            this.I1lI1IIlll1lIll1l1.put(livingEntity.getId(), (Object)illI1l1l1);
        }
        return illI1l1l1;
    }

    private static float I1lIl1lIIl1l111lllIlIIlIIlI1(float f, float f2) {
        return f * (1.0f - MathHelper.clamp(f2, 0.0f, 20.0f) / 25.0f);
    }

    public float l1I1IlllIlI(Vec3d vec3d, float f, LivingEntity livingEntity, Box box, BlockPos blockPos, BlockPos blockPos2) {
        return this.II1Il11l111II11IIl(vec3d, f, livingEntity, box, blockPos, blockPos2, null, true);
    }

    public float IllI1l1l1(LivingEntity livingEntity, float f) {
        if (livingEntity == null || f <= 0.0f) {
            return 0.0f;
        }
        IllI1l1l1 illI1l1l1 = this.I1l1llll1llIlIl1II11II(livingEntity);
        float f2 = illI1l1l1.II1IIIII1ll1IIIl1lI1l1IIlI1I(f) * illI1l1l1.I1l1l1I1III1;
        f2 = I11ll1I1lI.I1lIl1lIIl1l111lllIlIIlIIlI1(f2, illI1l1l1.II1IllIIlI());
        return Math.max(0.0f, f2);
    }

    private static byte and(byte by, byte by2) {
        if (by == 0 || by2 == 0) {
            return 0;
        }
        return by == 2 || by2 == 2 ? (byte)2 : 1;
    }

    public float l1I1IlllIlI(Vec3d vec3d, float f, LivingEntity livingEntity, Box box) {
        return this.II1Il11l111II11IIl(vec3d, f, livingEntity, box, null, null, null, false);
    }

    private float II1Il11l111II11IIl(LivingEntity livingEntity, boolean bl) {
        int n = 0;
        for (EquipmentSlot equipmentSlot : IIIll1l1lII1II1) {
            ItemStack itemStack = livingEntity.getEquippedStack(equipmentSlot);
            if (itemStack.isEmpty()) continue;
            if (this.II1l1Il1II1lIlI != null) {
                n += EnchantmentHelper.getLevel(this.II1l1Il1II1lIlI, itemStack);
            }
            if (!bl || this.ll11l1IlI1Il1 == null) continue;
            n += EnchantmentHelper.getLevel(this.ll11l1IlI1Il1, itemStack) * 2;
        }
        return n;
    }

    public float II1Il11l111II11IIl(LivingEntity livingEntity, float f, RegistryEntry<DamageType> registryEntry) {
        float f2;
        if (registryEntry == null) {
            return this.IllI1l1l1(livingEntity, f);
        }
        if (livingEntity == null || f <= 0.0f) {
            return 0.0f;
        }
        IllI1l1l1 illI1l1l1 = this.I1l1llll1llIlIl1II11II(livingEntity);
        float f3 = f2 = registryEntry.isIn(DamageTypeTags.BYPASSES_ARMOR) ? f : illI1l1l1.II1IIIII1ll1IIIl1lI1l1IIlI1I(f);
        if (registryEntry.isIn(DamageTypeTags.BYPASSES_EFFECTS)) {
            return Math.max(0.0f, f2);
        }
        if (!registryEntry.isIn(DamageTypeTags.BYPASSES_RESISTANCE)) {
            f2 *= illI1l1l1.I1l1l1I1III1;
        }
        if (f2 <= 0.0f || registryEntry.isIn(DamageTypeTags.BYPASSES_ENCHANTMENTS)) {
            return Math.max(0.0f, f2);
        }
        return Math.max(0.0f, I11ll1I1lI.I1lIl1lIIl1l111lllIlIIlIIlI1(f2, illI1l1l1.l1lll11l1l(registryEntry)));
    }

    private II1Il11l111II11IIl II1Il11l111II11IIl_R1(Vec3d vec3d, LivingEntity livingEntity, Box box, BlockPos blockPos, BlockPos blockPos2, BlockState blockState) {
        return null;
    }

    public float II1Il11l111II11IIl(LivingEntity livingEntity, float f, float f2) {
        return this.l1I1IlllIlI(livingEntity, f, null, f2);
    }

    private byte II1Il11l111II11IIl(LootCondition lootCondition, RegistryEntry<DamageType> registryEntry, boolean bl) {
        if (lootCondition instanceof DamageSourcePropertiesLootCondition) {
            DamageSourcePropertiesLootCondition damageSourcePropertiesLootCondition = (DamageSourcePropertiesLootCondition)lootCondition;
            if (damageSourcePropertiesLootCondition.predicate().isEmpty()) {
                return 1;
            }
            DamageSourcePredicate damageSourcePredicate = damageSourcePropertiesLootCondition.predicate().get();
            byte by = 1;
            for (TagPredicate<DamageType> tagPredicate : damageSourcePredicate.tags()) {
                byte by2 = I11ll1I1lI.II1Il11l111II11IIl(registryEntry, tagPredicate.tag(), bl);
                by = I11ll1I1lI.and(by, by2 == 2 ? (byte)2 : (by2 == 1 == tagPredicate.expected() ? (byte)1 : 0));
            }
            if (damageSourcePredicate.directEntity().isPresent() || damageSourcePredicate.sourceEntity().isPresent() || damageSourcePredicate.isDirect().isPresent()) {
                by = I11ll1I1lI.and(by, (byte)2);
            }
            return by;
        }
        if (lootCondition instanceof InvertedLootCondition) {
            InvertedLootCondition invertedLootCondition = (InvertedLootCondition)lootCondition;
            byte by = this.II1Il11l111II11IIl(invertedLootCondition.term(), registryEntry, bl);
            return by == 2 ? (byte)2 : (by == 1 ? (byte)0 : 1);
        }
        if (lootCondition instanceof AllOfLootCondition || lootCondition instanceof AnyOfLootCondition) {
            List<LootCondition> list = I11ll1I1lI.II1Il11l111II11IIl((AlternativeLootCondition)lootCondition);
            if (list == null) {
                return 2;
            }
            boolean bl2 = lootCondition instanceof AllOfLootCondition;
            byte by = bl2 ? (byte)1 : 0;
            for (LootCondition lootCondition2 : list) {
                byte by3 = this.II1Il11l111II11IIl(lootCondition2, registryEntry, bl);
                by = bl2 ? I11ll1I1lI.and(by, by3) : I11ll1I1lI.or(by, by3);
            }
            return by;
        }
        return 2;
    }

    public float II1Il11l111II11IIl(Vec3d vec3d, float f, LivingEntity livingEntity, Box box, BlockPos blockPos, BlockPos blockPos2) {
        return this.IllI1l1l1(livingEntity, this.l1I1IlllIlI(vec3d, f, livingEntity, box, blockPos, blockPos2));
    }

    private int l1I1IlllIlI(LivingEntity livingEntity, double range, double d2, boolean bl, int n, float f) {
        double d3;
        double d4;
        double d5;
        double d6 = this.l1I1IlllIlI(livingEntity, f);
        if (bl) {
            switch (I11ll1I1lI.GC.world.getDifficulty()) {
                default: {
                    throw new MatchException(null, null);
                }
                case PEACEFUL: {
                    double d7 = Double.POSITIVE_INFINITY;
                    break;
                }
                case EASY: {
                    double d7;
                    if (d6 <= 2.0) {
                        d7 = d6;
                        break;
                    }
                    d7 = (d6 - 1.0) * 2.0;
                    break;
                }
                case NORMAL: {
                    double d7 = d6;
                    break;
                }
                case HARD: {
                    double d7 = d6 = d6 / 1.5;
                }
            }
        }
        if (!((d5 = (d4 = (d3 = (d6 - 1.0) * 2.0 / (7.0 * d2)) <= 0.0 ? 0.0 : (Math.sqrt(1.0 + 4.0 * d3) - 1.0) * 0.5) / Math.max(1.0E-9, 1.0 - range)) < 2.0)) {
            return n;
        }
        return (int)Math.ceil(d5 * (double)n);
    }

    public float II1Il11l111II11IIl(LivingEntity livingEntity, float f, RegistryEntry<DamageType> registryEntry, float f2) {
        return this.l1I1IlllIlI(livingEntity, f, registryEntry, f2);
    }

    private II1Il11l111II11IIl l1I1IlllIlI(Vec3d vec3d, LivingEntity livingEntity, Box box, BlockPos blockPos, BlockPos blockPos2, BlockState blockState) {
        BlockPos blockPos3;
        this.l1l11II1IIIl1IlIlIll();
        BlockPos blockPos4 = blockPos == null ? null : blockPos.toImmutable();
        BlockPos blockPos5 = blockPos3 = blockPos2 == null ? null : blockPos2.toImmutable();
        BlockState blockState2 = blockPos2 == null ? null : (blockState == null ? III1llI1Il : blockState);
        l1I1IlllIlI l1I1IlllIlI2 = new l1I1IlllIlI(livingEntity.getId(), vec3d, box, blockPos4, blockPos3, blockState2);
        II1Il11l111II11IIl iI1Il11l111II11IIl = this.II1lIll1ll111I11IlI1l1.get(l1I1IlllIlI2);
        if (iI1Il11l111II11IIl != null) {
            iI1Il11l111II11IIl.I1IlIlIlII11l1IIIIl111II1Il = this.IIl1111llIIIl1lII1lIlI;
            if (!iI1Il11l111II11IIl.IIIlll11II11lIlIll11lIll) {
                this.llIl1I11l1II1IIl1I1111.II1Il11l111II11IIl(I11ll1I1lI.GC.world, vec3d, livingEntity, box, blockPos4, blockPos3, blockState2);
            }
            return iI1Il11l111II11IIl;
        }
        if (!this.llIl1I11l1II1IIl1I1111.II1Il11l111II11IIl(I11ll1I1lI.GC.world, vec3d, livingEntity, box, blockPos4, blockPos3, blockState2)) {
            return null;
        }
        iI1Il11l111II11IIl = new II1Il11l111II11IIl(MathHelper.floor(Math.min(box.minX, vec3d.x)) - 1, MathHelper.floor(Math.min(box.minY, vec3d.y)) - 1, MathHelper.floor(Math.min(box.minZ, vec3d.z)) - 1, MathHelper.floor(Math.max(box.maxX, vec3d.x)) + 1, MathHelper.floor(Math.max(box.maxY, vec3d.y)) + 1, MathHelper.floor(Math.max(box.maxZ, vec3d.z)) + 1, this.llIl1I11l1II1IIl1I1111.IllI1I1IIIllllI(), this.IIl1111llIIIl1lII1lIlI);
        this.II1lIll1ll111I11IlI1l1.put(l1I1IlllIlI2, iI1Il11l111II11IIl);
        return iI1Il11l111II11IIl;
    }

    public void UserSearchApi(BlockPos blockPos) {
        if (blockPos == null || this.II1lIll1ll111I11IlI1l1.isEmpty()) {
            return;
        }
        int n = blockPos.getX();
        int n2 = blockPos.getY();
        int n3 = blockPos.getZ();
        this.II1lIll1ll111I11IlI1l1.values().removeIf(iI1Il11l111II11IIl -> iI1Il11l111II11IIl.l1IIl11lI(n, n2, n3));
    }

    private void II1Il11l111II11IIl(II1Il11l111II11IIl iI1Il11l111II11IIl, int n) {
        l1lll11l1l l1lll11l1l2 = this.llIl1I11l1II1IIl1I1111;
        if (iI1Il11l111II11IIl.llIIl11lllI1I1 == 0) {
            iI1Il11l111II11IIl.llIIl11lllI1I1 = (byte)(l1lll11l1l2.lll1ll1l11l1lIll1l11IlIIl() ? 1 : 2);
        }
        boolean bl = iI1Il11l111II11IIl.llIIl11lllI1I1 == 1;
        int n2 = iI1Il11l111II11IIl.lIlI1llI1I111111lIII111l1;
        if (n <= 0 && iI1Il11l111II11IIl.IIl111I1IlI == 0) {
            int n3 = 0;
            for (int i = 0; i < n2; ++i) {
                if (!l1lll11l1l2.MojangApi(i, bl)) continue;
                ++n3;
            }
            iI1Il11l111II11IIl.lIl1I1I1lIIIlI1IlIIIlII1lI1II = n3;
            iI1Il11l111II11IIl.IIl111I1IlI = n2;
        } else {
            if (iI1Il11l111II11IIl.Illll1l11IlIl == null) {
                iI1Il11l111II11IIl.Illll1l11IlIl = new long[n2 + 63 >>> 6];
            }
            for (int i = 0; i < n2; ++i) {
                int n4 = i >>> 6;
                long tracers = 1L << i;
                if ((iI1Il11l111II11IIl.Illll1l11IlIl[n4] & tracers) != 0L) continue;
                int n5 = n4;
                iI1Il11l111II11IIl.Illll1l11IlIl[n5] = iI1Il11l111II11IIl.Illll1l11IlIl[n5] | tracers;
                ++iI1Il11l111II11IIl.IIl111I1IlI;
                if (l1lll11l1l2.MojangApi(i, bl)) {
                    ++iI1Il11l111II11IIl.lIl1I1I1lIIIlI1IlIIIlII1lI1II;
                }
                if (n > 0 && (iI1Il11l111II11IIl.lIl1I1I1lIIIlI1IlIIIlII1lI1II >= n || iI1Il11l111II11IIl.lIl1I1I1lIIIlI1IlIIIlII1lI1II + n2 - iI1Il11l111II11IIl.IIl111I1IlI < n)) break;
            }
        }
        if (iI1Il11l111II11IIl.IIl111I1IlI == n2) {
            iI1Il11l111II11IIl.IIIlll11II11lIlIll11lIll = true;
            iI1Il11l111II11IIl.Illll1l11IlIl = null;
        }
        if (l1lll11l1l2.llIlI1II && !iI1Il11l111II11IIl.llIlI1II) {
            iI1Il11l111II11IIl.llIlI1II = true;
            ++this.II1l1ll1Il11l1l;
        }
    }

    static {
        __avt = I11ll1I1lI.__aetherealVaultGate();
        IIIll1l1lII1II1 = new EquipmentSlot[]{EquipmentSlot.HEAD, EquipmentSlot.CHEST, EquipmentSlot.LEGS, EquipmentSlot.FEET};
        III1llI1Il = Blocks.OBSIDIAN.getDefaultState();
    }

    public float II1Il11l111II11IIl(Vec3d vec3d, float f, LivingEntity livingEntity, Box box) {
        return this.IllI1l1l1(livingEntity, this.l1I1IlllIlI(vec3d, f, livingEntity, box));
    }

    public float l1I1IlllIlI(LivingEntity livingEntity, float f) {
        if (livingEntity == null || f <= 0.0f) {
            return 0.0f;
        }
        IllI1l1l1 illI1l1l1 = this.I1l1llll1llIlIl1II11II(livingEntity);
        if (illI1l1l1.lIlI1lIllII1I11l111IlI111IIII == null) {
            illI1l1l1.lIlI1lIllII1I11l111IlI111IIII = new Float2FloatOpenHashMap();
        } else if (illI1l1l1.lIlI1lIllII1I11l111IlI111IIII.containsKey(f)) {
            return illI1l1l1.lIlI1lIllII1I11l111IlI111IIII.get(f);
        }
        float f2 = this.l1I1IlllIlI(livingEntity, f, null, 1.0f);
        illI1l1l1.lIlI1lIllII1I11l111IlI111IIII.put(f, f2);
        return f2;
    }

    private float II1Il11l111II11IIl(double range, double d2, boolean bl, float f) {
        double d3 = (1.0 - range) * Math.max(0.0, (double)f);
        float f2 = (float)((d3 * d3 + d3) / 2.0 * 7.0 * d2 + 1.0);
        if (bl) {
            f2 = this.ll1l1II1ll1lI1Il(f2);
        }
        return Math.max(0.0f, f2);
    }

    private static byte or(byte by, byte by2) {
        if (by == 1 || by2 == 1) {
            return 1;
        }
        return by == 2 || by2 == 2 ? (byte)2 : 0;
    }

    private static int __aetherealVaultGate() {
        return 23070;
    }

    public void Il11lIll1lIl1l1IIll(int n) {
        if (__avt == 23070) {
            int n2;
            this.I1lI1IIlll1lIll1l1.clear();
            this.l1l11II1IIIl1IlIlIll();
            if (this.II1l1ll1Il11l1l > 0) {
                this.II1lIll1ll111I11IlI1l1.values().removeIf(iI1Il11l111II11IIl -> iI1Il11l111II11IIl.llIlI1II);
                this.II1l1ll1Il11l1l = 0;
            }
            if (n < this.IIl1111llIIIl1lII1lIlI) {
                this.Il1l111I111III11I1111ll1();
                this.ll1Illl1Il1I11lI = n;
            } else if (n - this.ll1Illl1Il1I11lI >= 20) {
                this.ll1Illl1Il1I11lI = n;
                n2 = n - 40;
                this.II1lIll1ll111I11IlI1l1.values().removeIf(iI1Il11l111II11IIl -> iI1Il11l111II11IIl.I1IlIlIlII11l1IIIIl111II1Il < n2);
            }
            if (this.II1lIll1ll111I11IlI1l1.size() > 16384) {
                n2 = n - 1;
                this.II1lIll1ll111I11IlI1l1.values().removeIf(iI1Il11l111II11IIl -> iI1Il11l111II11IIl.I1IlIlIlII11l1IIIIl111II1Il < n2);
                if (this.II1lIll1ll111I11IlI1l1.size() > 16384) {
                    this.II1lIll1ll111I11IlI1l1.clear();
                }
            }
            this.IIl1111llIIIl1lII1lIlI = n;
            return;
        }
        throw new IllegalStateException();
    }

    private float ll1l1II1ll1lI1Il(float f) {
        return switch (I11ll1I1lI.GC.world.getDifficulty()) {
            default -> throw new MatchException(null, null);
            case Difficulty.PEACEFUL -> 0.0f;
            case Difficulty.EASY -> Math.min(f / 2.0f + 1.0f, f);
            case Difficulty.NORMAL -> f;
            case Difficulty.HARD -> f * 1.5f;
        };
    }

    private static List<LootCondition> II1Il11l111II11IIl(AlternativeLootCondition alternativeLootCondition) {
        if (!lll1ll1l1Il) {
            lll1ll1l1Il = true;
            try {
                for (Field field : AlternativeLootCondition.class.getDeclaredFields()) {
                    if (!List.class.isAssignableFrom(field.getType())) continue;
                    field.setAccessible(true);
                    lII111111lI1lII = field;
                    break;
                }
            }
            catch (RuntimeException runtimeException) {
                lII111111lI1lII = null;
            }
        }
        if (lII111111lI1lII == null) {
            return null;
        }
        try {
            return (List)lII111111lI1lII.get(alternativeLootCondition);
        }
        catch (IllegalAccessException | RuntimeException exception) {
            return null;
        }
    }

    private boolean II1Il11l111II11IIl(EnchantmentEffectEntry<EnchantmentValueEffect> enchantmentEffectEntry, RegistryEntry<Enchantment> registryEntry, RegistryEntry<DamageType> registryEntry2, boolean bl) {
        int n;
        Optional<LootCondition> optional = enchantmentEffectEntry.requirements();
        int n2 = n = optional.isEmpty() ? 1 : (int)this.II1Il11l111II11IIl(optional.get(), registryEntry2, bl);
        if (n != 2) {
            return n == 1;
        }
        if (registryEntry.matchesKey(Enchantments.PROTECTION)) {
            return true;
        }
        return bl && registryEntry.matchesKey(Enchantments.BLAST_PROTECTION);
    }

    private float II1Il11l111II11IIl(Vec3d vec3d, float f, LivingEntity livingEntity, Box box, BlockPos blockPos, BlockPos blockPos2, BlockState blockState, boolean bl) {
        if (livingEntity == null || box == null || I11ll1I1lI.GC.world == null || livingEntity.isRemoved()) {
            return 0.0f;
        }
        double range = (double)f * 2.0;
        Vec3d vec3d2 = new Vec3d((box.minX + box.maxX) * 0.5, box.minY, (box.minZ + box.maxZ) * 0.5);
        double d2 = vec3d2.distanceTo(vec3d) / range;
        if (d2 > 1.0) {
            return 0.0f;
        }
        float f2 = bl ? this.II1Il11l111II11IIl(vec3d, livingEntity, box, blockPos, blockPos2, blockState) : 1.0f;
        return this.II1Il11l111II11IIl(d2, range, livingEntity instanceof PlayerEntity, f2);
    }

    public void reset() {
        if (__avt == 23070) {
            this.II1lIll1ll111I11IlI1l1.clear();
            this.II1l1ll1Il11l1l = 0;
            this.I1lI1IIlll1lIll1l1.clear();
            return;
        }
        throw new IllegalStateException();
    }

    public float l1I1IlllIlI(Vec3d vec3d, float f, LivingEntity livingEntity, Box box, BlockPos blockPos, BlockPos blockPos2, BlockState blockState) {
        return this.II1Il11l111II11IIl(vec3d, f, livingEntity, box, blockPos, blockPos2, blockState, true);
    }

    public static final class l1lll11l1l {
        private static final double I11Il111I11 = 1.0E-5;
        private static final int l1lIlI1I11IIl1l11 = 64;
        private static final int lllIllIlll11IIIlI1l11 = 48;
        private ClientWorld I11IIlIl1;
        private LivingEntity l1IIlIlI1111llIl1III11l1ll11;
        private ShapeContext lIIl1lII1IlII;
        private Vec3d lIII1llIII11I11l;
        private BlockPos Il1IlII1l111ll1IlIIIIl1lI;
        private BlockPos IIll1II1l1IIIIII11lIIl1l1;
        private BlockState l1I1III1111lIII11111lII1111l;
        private double[] IIlII111llIIlllIl1 = new double[4];
        private double[] l1I1111111l111ll1II1IIl1I11 = new double[8];
        private double[] IlII11IlI1IlIIIIlIlIlI11l1ll = new double[4];
        private int I1I1II11IlII1IlI1I;
        private int II11II11ll111llI1I1l111IlII1;
        private int I11l1lI1IIIIll1lIIlII11I;
        private int ll1l11lI111I1l1l1;
        private int IIlI11111II1lI11III11III1;
        private int ll1l1Il1l1lI111IIl;
        private int ll111lI1lll1III1I1I;
        private int IlIl1I1II1IIl11;
        private int ll1111l1ll1lIlI;
        private final Long2ObjectOpenHashMap<VoxelShape> lI1II1lI1l1Ill1111IlI1 = new Long2ObjectOpenHashMap();
        private final BlockPos.Mutable llII1111III11lI11I1lI111I1 = new BlockPos.Mutable();
        private Vec3d III11II1llI1;
        private int lII111l1l1;
        private int llI11llIllI1IlIIl;
        private int llIllII1l1l1lI11IIl1llIIl;
        private int IIII111l1l1Il1Ill;
        private int I11Ill1I1l1IllI;
        private int IIlllI11ll1I1Ill1IIII111I;
        boolean llIlI1II;
        private static final int __avt = 23070;

        private static Boolean II1Il11l111II11IIl(l1lll11l1l l1lll11l1l2) {
            return Boolean.TRUE;
        }

        boolean lll1ll1l11l1lIll1l11IlIIl() {
            int n = this.ll111lI1lll1III1I1I - this.ll1l11lI111I1l1l1;
            int n2 = this.IlIl1I1II1IIl11 - this.IIlI11111II1lI11III11III1;
            int n3 = this.ll1111l1ll1lIlI - this.ll1l1Il1l1lI111IIl;
            if (n > 48 || n2 > 48 || n3 > 48) {
                return false;
            }
            long tracers = (long)(n + 1) * (long)(n2 + 1) * (long)(n3 + 1);
            if (tracers * 2L > (long)this.IllI1I1IIIllllI() * (long)(n + n2 + n3 + 1)) {
                return false;
            }
            for (int i = this.IIlI11111II1lI11III11III1; i <= this.IlIl1I1II1IIl11; ++i) {
                for (int j = this.ll1l11lI111I1l1l1; j <= this.ll111lI1lll1III1I1I; ++j) {
                    for (int k = this.ll1l1Il1l1lI111IIl; k <= this.ll1111l1ll1lIlI; ++k) {
                        if (this.IlllIlllllllIIlI1lI11I11lIll(this.llII1111III11lI11I1lI111I1.set(j, i, k)).isEmpty()) continue;
                        return false;
                    }
                }
            }
            return true;
        }

        private boolean l1I1IlllIlI(Vec3d vec3d, double range, double d2, double d3) {
            int n = MathHelper.floor(range - 1.0E-5);
            int n2 = MathHelper.floor(range + 1.0E-5);
            int n3 = MathHelper.floor(d2 - 1.0E-5);
            int n4 = MathHelper.floor(d2 + 1.0E-5);
            int n5 = MathHelper.floor(d3 - 1.0E-5);
            int n6 = MathHelper.floor(d3 + 1.0E-5);
            for (int i = n; i <= n2; ++i) {
                for (int j = n3; j <= n4; ++j) {
                    for (int k = n5; k <= n6; ++k) {
                        VoxelShape voxelShape;
                        if (i >= this.ll1l11lI111I1l1l1 && i <= this.ll111lI1lll1III1I1I && j >= this.IIlI11111II1lI11III11III1 && j <= this.IlIl1I1II1IIl11 && k >= this.ll1l1Il1l1lI111IIl && k <= this.ll1111l1ll1lIlI || !l1lll11l1l.I1lIIII1III1lIlIl1l(i, this.lII111l1l1, this.IIII111l1l1Il1Ill) || !l1lll11l1l.I1lIIII1III1lIlIl1l(j, this.llI11llIllI1IlIIl, this.I11Ill1I1l1IllI) || !l1lll11l1l.I1lIIII1III1lIlIl1l(k, this.llIllII1l1l1lI11IIl1llIIl, this.IIlllI11ll1I1Ill1IIII111I) || (voxelShape = this.MojangApi(i, j, k)).isEmpty() || voxelShape.raycast(vec3d, this.lIII1llIII11I11l, this.llII1111III11lI11I1lI111I1.set(i, j, k)) == null) continue;
                        return false;
                    }
                }
            }
            return true;
        }

        int IllI1I1IIIllllI() {
            if (__avt == 23070) {
                return this.I1I1II11IlII1IlI1I * this.II11II11ll111llI1I1l111IlII1 * this.I11l1lI1IIIIll1lIIlII11I;
            }
            throw new IllegalStateException();
        }

        private Boolean FriendPreferences(BlockPos blockPos) {
            VoxelShape voxelShape = this.IlllIlllllllIIlI1lI11I11lIll(blockPos);
            return voxelShape.isEmpty() || voxelShape.raycast(this.III11II1llI1, this.lIII1llIII11I11l, blockPos) == null ? null : Boolean.FALSE;
        }

        private boolean SkullItemFilter(Vec3d vec3d) {
            if (vec3d.equals(this.lIII1llIII11I11l)) {
                return true;
            }
            double range = MathHelper.lerp(-1.0E-7, vec3d.x, this.lIII1llIII11I11l.x);
            double d2 = MathHelper.lerp(-1.0E-7, vec3d.y, this.lIII1llIII11I11l.y);
            double d3 = MathHelper.lerp(-1.0E-7, vec3d.z, this.lIII1llIII11I11l.z);
            this.lII111l1l1 = MathHelper.floor(range);
            this.llI11llIllI1IlIIl = MathHelper.floor(d2);
            this.llIllII1l1l1lI11IIl1llIIl = MathHelper.floor(d3);
            this.IIII111l1l1Il1Ill = MathHelper.sign(MathHelper.lerp(-1.0E-7, this.lIII1llIII11I11l.x, vec3d.x) - range);
            this.I11Ill1I1l1IllI = MathHelper.sign(MathHelper.lerp(-1.0E-7, this.lIII1llIII11I11l.y, vec3d.y) - d2);
            this.IIlllI11ll1I1Ill1IIII111I = MathHelper.sign(MathHelper.lerp(-1.0E-7, this.lIII1llIII11I11l.z, vec3d.z) - d3);
            return this.l1I1IlllIlI(vec3d, vec3d.x, vec3d.y, vec3d.z) && this.l1I1IlllIlI(vec3d, this.lIII1llIII11I11l.x, this.lIII1llIII11I11l.y, this.lIII1llIII11I11l.z);
        }

        private static int __aetherealVaultGate() {
            return 23070;
        }

        private VoxelShape IlllIlllllllIIlI1lI11I11lIll(BlockPos blockPos) {
            BlockState blockState;
            if (this.Il1IlII1l111ll1IlIIIIl1lI != null && this.Il1IlII1l111ll1IlIIIIl1lI.equals(blockPos)) {
                return VoxelShapes.empty();
            }
            BlockState blockState2 = blockState = this.IIll1II1l1IIIIII11lIIl1l1 != null && this.IIll1II1l1IIIIII11lIIl1l1.equals(blockPos) ? this.l1I1III1111lIII11111lII1111l : this.I11IIlIl1.getBlockState(blockPos);
            if (blockState.isAir()) {
                return VoxelShapes.empty();
            }
            Block block = blockState.getBlock();
            if (block instanceof ScaffoldingBlock || block instanceof PowderSnowBlock || block instanceof FluidBlock) {
                if (this.lIIl1lII1IlII == null) {
                    this.lIIl1lII1IlII = ShapeContext.of(this.l1IIlIlI1111llIl1III11l1ll11);
                }
                if (!(block instanceof FluidBlock) || !(this.l1IIlIlI1111llIl1III11l1ll11 instanceof PlayerEntity)) {
                    this.llIlI1II = true;
                }
                return blockState.getCollisionShape(this.I11IIlIl1, blockPos, this.lIIl1lII1IlII);
            }
            return blockState.getCollisionShape(this.I11IIlIl1, blockPos);
        }

        private VoxelShape MojangApi(int n, int n2, int n3) {
            long tracers = BlockPos.asLong(n, n2, n3);
            VoxelShape voxelShape = (VoxelShape)this.lI1II1lI1l1Ill1111IlI1.get(tracers);
            if (voxelShape == null) {
                voxelShape = this.IlllIlllllllIIlI1lI11I11lIll(this.llII1111III11lI11I1lI111I1.set(n, n2, n3));
                this.lI1II1lI1l1Ill1111IlI1.put(tracers, (Object)voxelShape);
            }
            return voxelShape;
        }

        boolean MojangApi(int n, boolean bl) {
            int n2 = n % this.I11l1lI1IIIIll1lIIlII11I;
            int n3 = n / this.I11l1lI1IIIIll1lIIlII11I;
            int n4 = n3 % this.II11II11ll111llI1I1l111IlII1;
            int n5 = n3 / this.II11II11ll111llI1I1l111IlII1;
            Vec3d vec3d = new Vec3d(this.IIlII111llIIlllIl1[n5], this.l1I1111111l111ll1II1IIl1I11[n4], this.IlII11IlI1IlIIIIlIlIlI11l1ll[n2]);
            if (bl && this.SkullItemFilter(vec3d)) {
                return true;
            }
            this.III11II1llI1 = vec3d;
            return BlockView.raycast(vec3d, this.lIII1llIII11I11l, this, l1lll11l1l::FriendPreferences, l1lll11l1l::II1Il11l111II11IIl);
        }

        private static int Il1lI1l1I1II1I1IIIllI(double range) {
            int n = 0;
            for (double d2 = 0.0; d2 <= 1.0 && n <= 64; ++n, d2 += range) {
            }
            return n;
        }

        private static boolean I1lIIII1III1lIlIl1l(int n, int n2, int n3) {
            return n3 == 0 ? n == n2 : (n3 > 0 ? n >= n2 : n <= n2);
        }

        private l1lll11l1l() {
        }

        private static double I1lIIII1III1lIlIl1l(double[] dArray, int n) {
            double range = dArray[0];
            for (int i = 1; i < n; ++i) {
                range = Math.min(range, dArray[i]);
            }
            return range;
        }

        boolean II1Il11l111II11IIl(ClientWorld clientWorld, Vec3d vec3d, LivingEntity livingEntity, Box box, BlockPos blockPos, BlockPos blockPos2, BlockState blockState) {
            if (__avt == 23070) {
                double range = 1.0 / ((box.maxX - box.minX) * 2.0 + 1.0);
                double d2 = 1.0 / ((box.maxY - box.minY) * 2.0 + 1.0);
                double d3 = 1.0 / ((box.maxZ - box.minZ) * 2.0 + 1.0);
                if (range < 0.0 || d2 < 0.0 || d3 < 0.0) {
                    return false;
                }
                int n = l1lll11l1l.Il1lI1l1I1II1I1IIIllI(range);
                int n2 = l1lll11l1l.Il1lI1l1I1II1I1IIIllI(d2);
                int n3 = l1lll11l1l.Il1lI1l1I1II1I1IIIllI(d3);
                if (n > 64 || n2 > 64 || n3 > 64) {
                    return false;
                }
                double d4 = (1.0 - Math.floor(1.0 / range) * range) / 2.0;
                double d5 = (1.0 - Math.floor(1.0 / d3) * d3) / 2.0;
                this.IIlII111llIIlllIl1 = l1lll11l1l.II1Il11l111II11IIl(this.IIlII111llIIlllIl1, n, range, box.minX, box.maxX, d4, true);
                this.l1I1111111l111ll1II1IIl1I11 = l1lll11l1l.II1Il11l111II11IIl(this.l1I1111111l111ll1II1IIl1I11, n2, d2, box.minY, box.maxY, 0.0, false);
                this.IlII11IlI1IlIIIIlIlIlI11l1ll = l1lll11l1l.II1Il11l111II11IIl(this.IlII11IlI1IlIIIIlIlIlI11l1ll, n3, d3, box.minZ, box.maxZ, d5, true);
                this.I1I1II11IlII1IlI1I = n;
                this.II11II11ll111llI1I1l111IlII1 = n2;
                this.I11l1lI1IIIIll1lIIlII11I = n3;
                this.I11IIlIl1 = clientWorld;
                this.l1IIlIlI1111llIl1III11l1ll11 = livingEntity;
                this.lIII1llIII11I11l = vec3d;
                this.Il1IlII1l111ll1IlIIIIl1lI = blockPos;
                this.IIll1II1l1IIIIII11lIIl1l1 = blockPos2;
                this.l1I1III1111lIII11111lII1111l = blockState;
                this.lIIl1lII1IlII = null;
                this.llIlI1II = false;
                this.lI1II1lI1l1Ill1111IlI1.clear();
                this.ll1l11lI111I1l1l1 = MathHelper.floor(Math.min(l1lll11l1l.I1lIIII1III1lIlIl1l(this.IIlII111llIIlllIl1, this.I1I1II11IlII1IlI1I), vec3d.x));
                this.IIlI11111II1lI11III11III1 = MathHelper.floor(Math.min(l1lll11l1l.I1lIIII1III1lIlIl1l(this.l1I1111111l111ll1II1IIl1I11, this.II11II11ll111llI1I1l111IlII1), vec3d.y));
                this.ll1l1Il1l1lI111IIl = MathHelper.floor(Math.min(l1lll11l1l.I1lIIII1III1lIlIl1l(this.IlII11IlI1IlIIIIlIlIlI11l1ll, this.I11l1lI1IIIIll1lIIlII11I), vec3d.z));
                this.ll111lI1lll1III1I1I = MathHelper.floor(Math.max(l1lll11l1l.MojangApi(this.IIlII111llIIlllIl1, this.I1I1II11IlII1IlI1I), vec3d.x));
                this.IlIl1I1II1IIl11 = MathHelper.floor(Math.max(l1lll11l1l.MojangApi(this.l1I1111111l111ll1II1IIl1I11, this.II11II11ll111llI1I1l111IlII1), vec3d.y));
                this.ll1111l1ll1lIlI = MathHelper.floor(Math.max(l1lll11l1l.MojangApi(this.IlII11IlI1IlIIIIlIlIlI11l1ll, this.I11l1lI1IIIIll1lIIlII11I), vec3d.z));
                return true;
            }
            throw new IllegalStateException();
        }

        private static double[] II1Il11l111II11IIl(double[] dArray, int n, double range, double d2, double d3, double d4, boolean bl) {
            double[] dArray2 = dArray.length < n ? new double[n] : dArray;
            int n2 = 0;
            for (double d5 = 0.0; d5 <= 1.0 && n2 < n; d5 += range) {
                double d6 = MathHelper.lerp(d5, d2, d3);
                dArray2[n2++] = bl ? d6 + d4 : d6;
            }
            return dArray2;
        }

        private static double MojangApi(double[] dArray, int n) {
            double range = dArray[0];
            for (int i = 1; i < n; ++i) {
                range = Math.max(range, dArray[i]);
            }
            return range;
        }
    }

    public static final class II1Il11l111II11IIl {
        final int ll1l11lI111I1l1l1;
        final int IIlI11111II1lI11III11III1;
        final int ll1l1Il1l1lI111IIl;
        final int ll111lI1lll1III1I1I;
        final int IlIl1I1II1IIl11;
        final int ll1111l1ll1lIlI;
        final int lIlI1llI1I111111lIII111l1;
        long[] Illll1l11IlIl;
        int IIl111I1IlI;
        int lIl1I1I1lIIIlI1IlIIIlII1lI1II;
        boolean IIIlll11II11lIlIll11lIll;
        boolean llIlI1II;
        byte llIIl11lllI1I1 = 0;
        int I1IlIlIlII11l1IIIIl111II1Il;
        private static final int __avt = 23070;

        float value() {
            if (__avt == 23070) {
                return this.lIlI1llI1I111111lIII111l1 == 0 ? 0.0f : (float)this.lIl1I1I1lIIIlI1IlIIIlII1lI1II / (float)this.lIlI1llI1I111111lIII111l1;
            }
            throw new IllegalStateException();
        }

        II1Il11l111II11IIl(int n, int n2, int n3, int n4, int n5, int n6, int n7, int n8) {
            this.ll1l11lI111I1l1l1 = n;
            this.IIlI11111II1lI11III11III1 = n2;
            this.ll1l1Il1l1lI111IIl = n3;
            this.ll111lI1lll1III1I1I = n4;
            this.IlIl1I1II1IIl11 = n5;
            this.ll1111l1ll1lIlI = n6;
            this.lIlI1llI1I111111lIII111l1 = n7;
            this.I1IlIlIlII11l1IIIIl111II1Il = n8;
        }

        private static int __aetherealVaultGate() {
            return 23070;
        }

        boolean l1IIl11lI(int n, int n2, int n3) {
            if (__avt == 23070) {
                return n >= this.ll1l11lI111I1l1l1 && n <= this.ll111lI1lll1III1I1I && n2 >= this.IIlI11111II1lI11III11III1 && n2 <= this.IlIl1I1II1IIl11 && n3 >= this.ll1l1Il1l1lI111IIl && n3 <= this.ll1111l1ll1lIlI;
            }
            throw new IllegalStateException();
        }
    }

    final class IllI1l1l1 {
        final LivingEntity IIl111lIlIll1I1III11;
        final float lII111Il1lI1II11l1lIl;
        final float l11I1llIIIl;
        final float I1l1l1I1III1;
        private boolean I1l1lI11ll1IIl1I;
        private float IIl1lllllI1IlIl1IllIl1;
        private boolean l1lIIllI1l11Ill11III;
        private float IIllll11I1I;
        private Reference2FloatOpenHashMap<RegistryEntry<DamageType>> lIIIIIlII1Ill1l;
        Float2FloatOpenHashMap lIlI1lIllII1I11l111IlI111IIII;
        private static final int __avt = 23070;

        float l1lll11l1l(RegistryEntry<DamageType> registryEntry) {
            I11ll1I1lI.this.llIlI1lll1I1II111l1lII();
            if (registryEntry == I11ll1I1lI.this.l1I1l1Il11lII11I1I1II1l11I1ll) {
                return this.II1IllIIlI();
            }
            if (registryEntry == I11ll1I1lI.this.I1lIIIIIll1llIll1l1II1II1IIIl) {
                return this.l11llIIIIll();
            }
            if (this.lIIIIIlII1Ill1l == null) {
                this.lIIIIIlII1Ill1l = new Reference2FloatOpenHashMap();
            } else if (this.lIIIIIlII1Ill1l.containsKey(registryEntry)) {
                return this.lIIIIIlII1Ill1l.getFloat(registryEntry);
            }
            float f = I11ll1I1lI.this.II1Il11l111II11IIl(this.IIl111lIlIll1I1III11, registryEntry, registryEntry.isIn(DamageTypeTags.IS_EXPLOSION));
            this.lIIIIIlII1Ill1l.put(registryEntry, f);
            return f;
        }

        IllI1l1l1(LivingEntity livingEntity) {
            this.IIl111lIlIll1I1III11 = livingEntity;
            this.lII111Il1lI1II11l1lIl = livingEntity.getArmor();
            this.l11I1llIIIl = this.lII111Il1lI1II11l1lIl > 0.0f ? (float)livingEntity.getAttributeValue(EntityAttributes.ARMOR_TOUGHNESS) : 0.0f;
            StatusEffectInstance statusEffectInstance = livingEntity.getStatusEffect(StatusEffects.RESISTANCE);
            this.I1l1l1I1III1 = statusEffectInstance == null ? 1.0f : 1.0f - MathHelper.clamp((float)(statusEffectInstance.getAmplifier() + 1) * 0.2f, 0.0f, 1.0f);
        }

        float II1IIIII1ll1IIIl1lI1l1IIlI1I(float f) {
            if (__avt == 23070) {
                if (this.lII111Il1lI1II11l1lIl <= 0.0f) {
                    return f;
                }
                float f2 = 2.0f + this.l11I1llIIIl / 4.0f;
                float f3 = MathHelper.clamp(this.lII111Il1lI1II11l1lIl - f / f2, this.lII111Il1lI1II11l1lIl * 0.2f, 20.0f);
                return f * (1.0f - f3 / 25.0f);
            }
            throw new IllegalStateException();
        }

        float l11llIIIIll() {
            if (!this.l1lIIllI1l11Ill11III) {
                I11ll1I1lI.this.llIlI1lll1I1II111l1lII();
                this.IIllll11I1I = I11ll1I1lI.this.II1Il11l111II11IIl(this.IIl111lIlIll1I1III11, I11ll1I1lI.this.I1lIIIIIll1llIll1l1II1II1IIIl, false);
                this.l1lIIllI1l11Ill11III = true;
            }
            return this.IIllll11I1I;
        }

        private static int __aetherealVaultGate() {
            return 23070;
        }

        float II1IllIIlI() {
            if (__avt == 23070) {
                if (!this.I1l1lI11ll1IIl1I) {
                    I11ll1I1lI.this.llIlI1lll1I1II111l1lII();
                    this.IIl1lllllI1IlIl1IllIl1 = I11ll1I1lI.this.II1Il11l111II11IIl(this.IIl111lIlIll1I1III11, I11ll1I1lI.this.l1I1l1Il11lII11I1I1II1l11I1ll, true);
                    this.I1l1lI11ll1IIl1I = true;
                }
                return this.IIl1lllllI1IlIl1IllIl1;
            }
            throw new IllegalStateException();
        }
    }

    public static final class l1I1IlllIlI
    {
        private final int lIllI1111l;
        private final Vec3d III1IlIIIl1III1III;
        private final Box IIIlllll1IIl;
        private final BlockPos Il1IlI1I11Ill1111llIIlI111l1I;
        private final BlockPos IIII1IIlll1;
        private final BlockState l1I1III1111lIII11111lII1111l;
        private static final int __avt = 23070;

        public BlockPos Illl1IIIIIl1lIl() {
            return this.Il1IlI1I11Ill1111llIIlI111l1I;
        }

        private l1I1IlllIlI(int n, Vec3d vec3d, Box box, BlockPos blockPos, BlockPos blockPos2, BlockState blockState) {
            this.lIllI1111l = n;
            this.III1IlIIIl1III1III = vec3d;
            this.IIIlllll1IIl = box;
            this.Il1IlI1I11Ill1111llIIlI111l1I = blockPos;
            this.IIII1IIlll1 = blockPos2;
            this.l1I1III1111lIII11111lII1111l = blockState;
        }

        public void lIl1llIIlIlIlI111I(Animation ilIlll1llI1I11l11l111I1l1, float f, float f2, float f3, float f4, float f5, ZenithStyle zenithStyle) {
        }

        public Vec3d l1Il1l11lIIII1ll1I() {
            return this.III1IlIIIl1III1III;
        }

        public BlockState lI1lIIIIll1I1111l1() {
            return this.l1I1III1111lIII11111lII1111l;
        }

        private static int __aetherealVaultGate() {
            return 23070;
        }

        public BlockPos lIl1llllI1l1IIlllI1I() {
            return this.IIII1IIlll1;
        }

        public int IllII1ll1lIIIl1IllII() {
            return this.lIllI1111l;
        }

        public Box lIl1llIIlIlIlI111I() {
            return this.IIIlllll1IIl;
        }
    }
}

