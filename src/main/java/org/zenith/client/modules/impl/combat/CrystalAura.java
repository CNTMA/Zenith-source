// 
// Decompiled by Procyon v0.6.0
// 

package org.zenith.client.modules.impl.combat;

import java.lang.invoke.CallSite;
import java.lang.reflect.UndeclaredThrowableException;
import java.lang.invoke.MethodHandle;
import java.lang.runtime.ObjectMethods;
import java.lang.invoke.MethodType;
import java.lang.invoke.MethodHandles;
import net.minecraft.registry.tag.DamageTypeTags;
import java.util.ArrayDeque;
import org.zenith.I1I111ll;
import net.minecraft.util.profiler.Profilers;
import net.minecraft.network.packet.s2c.play.UnloadChunkS2CPacket;
import net.minecraft.network.packet.s2c.play.ChunkDataS2CPacket;
import org.zenith.l111IlI1IIIl11I1II1l1l;
import net.minecraft.particle.TintedParticleEffect;
import net.minecraft.entity.effect.StatusEffect;
import org.zenith.KeyEvent;
import java.util.function.BiConsumer;
import net.minecraft.entity.effect.StatusEffectInstance;
import net.minecraft.registry.tag.FluidTags;
import net.minecraft.entity.effect.StatusEffectUtil;
import net.minecraft.network.packet.s2c.play.BlockUpdateS2CPacket;
import net.minecraft.entity.attribute.EntityAttributeInstance;
import org.zenith.AttackEntityEvent;
import org.zenith.IlllI1llllII1II111IlI;
import net.minecraft.text.TextContent;
import net.minecraft.network.packet.s2c.play.BlockBreakingProgressS2CPacket;
import net.minecraft.network.packet.s2c.play.EntityStatusS2CPacket;
import net.minecraft.text.TranslatableTextContent;
import net.minecraft.network.packet.s2c.play.GameMessageS2CPacket;
import net.minecraft.sound.SoundEvents;
import net.minecraft.network.packet.s2c.play.PlaySoundS2CPacket;
import net.minecraft.network.packet.s2c.play.WorldTimeUpdateS2CPacket;
import org.zenith.PacketEvent;
import net.minecraft.client.util.InputUtil.Type;
import org.zenith.lllllIIII1l1111IllI;
import org.zenith.IIIII1111111I11l1l1I1l1I1lI1l;
import org.zenith.lIlIlI1l1IIl;
import net.minecraft.entity.damage.DamageSource;
import java.util.function.Function;
import net.minecraft.component.type.BlocksAttacksComponent;
import net.minecraft.network.packet.s2c.play.EntityEquipmentUpdateS2CPacket;
import net.minecraft.network.packet.s2c.play.EntityAnimationS2CPacket;
import net.minecraft.network.packet.s2c.play.EntityDamageS2CPacket;
import net.minecraft.network.packet.s2c.play.PlayerPositionLookS2CPacket;
import net.minecraft.network.packet.s2c.play.HealthUpdateS2CPacket;
import net.minecraft.network.packet.s2c.play.DeathMessageS2CPacket;
import net.minecraft.client.network.ClientPlayerEntity;
import net.minecraft.util.math.Position;
import org.zenith.IllIlII1l1IIII11lllll1III1;
import org.zenith.ll1I1II1Il;
import net.minecraft.enchantment.EnchantmentHelper;
import net.minecraft.block.FluidBlock;
import java.util.EnumMap;
import net.minecraft.client.network.PlayerListEntry;
import java.util.LinkedHashMap;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ConcurrentLinkedQueue;
import java.util.HashMap;
import org.zenith.ll1ll1l11l1lllIIIIl1;
import org.zenith.PlayerInputEvent;
import org.zenith.MovementPacketEvent;
import net.minecraft.util.math.ChunkPos;
import java.util.function.BiFunction;
import net.minecraft.registry.tag.BlockTags;
import net.minecraft.entity.attribute.EntityAttributeModifier;
import net.minecraft.entity.attribute.EntityAttributes;
import org.zenith.l1l1IIlI11l11I1l1l;
import org.zenith.l1lII1IIl1lllll1II11l11IIl;
import org.zenith.Render3DEvent;
import org.zenith.II1Il11l111II11IIl;
import net.minecraft.item.BlockItem;
import com.mojang.datafixers.util.Pair;
import net.minecraft.fluid.FluidState;
import java.util.Optional;
import java.util.LinkedHashSet;
import java.util.HashSet;
import java.util.function.Predicate;
import java.util.concurrent.ThreadLocalRandom;
import net.minecraft.registry.tag.ItemTags;
import net.minecraft.util.PlayerInput;
import net.minecraft.registry.Registry;
import net.minecraft.enchantment.Enchantments;
import com.google.gson.JsonElement;
import java.util.function.Consumer;
import java.util.Objects;
import net.minecraft.entity.damage.DamageTypes;
import net.minecraft.registry.RegistryKeys;
import com.darkmagician6.eventapi.EventTarget;
import org.zenith.lIlII1lIlIllI1lIIl1IIIIll1l;
import org.zenith.client.modules.impl.misc.InventorySetting;
import net.minecraft.block.SnowBlock;
import net.minecraft.entity.effect.StatusEffects;
import org.zenith.l1lII1IllIII;
import net.minecraft.util.profiler.Profiler;
import net.minecraft.world.RaycastContext;
import net.minecraft.entity.player.PlayerInventory;
import java.util.Comparator;
import net.minecraft.component.DataComponentTypes;
import org.zenith.client.modules.impl.misc.FreeCam;
import net.minecraft.item.consume.UseAction;
import java.util.Collection;
import net.minecraft.state.property.Property;
import net.minecraft.block.RespawnAnchorBlock;
import net.minecraft.block.Blocks;
import java.lang.reflect.Field;
import net.minecraft.entity.data.TrackedDataHandlerRegistry;
import java.lang.reflect.Modifier;
import net.minecraft.util.ActionResult;
import net.minecraft.util.Hand;
import java.util.ArrayList;
import org.zenith.lIIIllIIIlIl1l1I1111lI1II11;
import net.minecraft.entity.Entity;
import net.minecraft.entity.LivingEntity;
import net.minecraft.util.hit.HitResult;
import net.minecraft.util.math.MathHelper;
import net.minecraft.util.math.Direction;
import java.util.Locale;
import net.minecraft.util.shape.VoxelShape;
import net.minecraft.world.BlockView;
import net.minecraft.util.hit.BlockHitResult;
import net.minecraft.util.math.Vec3i;
import java.util.Iterator;
import net.minecraft.client.world.ClientWorld;
import net.minecraft.item.Items;
import net.minecraft.network.packet.c2s.common.CommonPongC2SPacket;
import net.minecraft.network.packet.c2s.play.PlayerActionC2SPacket;
import net.minecraft.network.packet.c2s.play.PlayerInteractItemC2SPacket;
import net.minecraft.network.packet.c2s.play.PlayerInteractBlockC2SPacket;
import net.minecraft.network.packet.c2s.play.PlayerInteractEntityC2SPacket;
import net.minecraft.network.packet.c2s.play.ClientTickEndC2SPacket;
import net.minecraft.network.packet.c2s.play.PlayerMoveC2SPacket;
import net.minecraft.item.ItemStack;
import net.minecraft.particle.ParticleEffect;
import net.minecraft.entity.data.TrackedData;
import net.minecraft.entity.damage.DamageType;
import net.minecraft.registry.DynamicRegistryManager;
import net.minecraft.world.World;
import java.lang.ref.WeakReference;
import net.minecraft.block.BlockState;
import net.minecraft.entity.decoration.EndCrystalEntity;
import net.minecraft.enchantment.Enchantment;
import net.minecraft.registry.entry.RegistryEntry;
import com.google.gson.JsonArray;
import com.google.gson.JsonObject;
import net.minecraft.network.packet.Packet;
import org.zenith.l1Il1l1l11l;
import net.minecraft.util.math.Box;
import net.minecraft.util.math.Vec3d;
import org.zenith.Rotation;
import net.minecraft.entity.player.PlayerEntity;
import org.zenith.I1II1lIIl11ll1;
import java.util.Queue;
import net.minecraft.util.math.BlockPos;
import java.util.Set;
import net.minecraft.item.Item;
import java.util.List;
import java.util.Map;
import org.zenith.Il1Il1llIIl1lIlII11l11ll;
import org.zenith.I11ll1I1lI;
import org.zenith.BooleanSetting;
import org.zenith.KeybindSetting;
import org.zenith.ListSetting;
import org.zenith.NumberSetting;
import org.zenith.ModeSetting;
import net.minecraft.entity.EquipmentSlot;
import project.weye.metadata.Allow2Generation;
import org.zenith.ModuleCategory;
import org.zenith.ModuleInfo;
import org.zenith.Module;

@ModuleInfo(name = "CrystalAura", description = "module.crystalaura.description", category = ModuleCategory.COMBAT)
@Allow2Generation(level = Allow2Generation.GenerationLevel.FAST)
public final class CrystalAura extends Module
{
    public static final CrystalAura lllI1ll1IlI1l1111IlIlII;
    private static final double[] l1I111II1III1l11;
    private static final double[] IllIlIll1lI1I1l;
    private static final EquipmentSlot[] I1I1ll1I1lI11I11;
    private static final int IIIII11I1Il11lI1IIIl = 3;
    private static final int ll1Il1lll1lI1I1l1lI1I1l = 12;
    private static final int IlIIIl1I11Ill = 10;
    private static final int llIlIIl1l1I1 = 3;
    private static final int lI11111ll11l1l1 = 10;
    private static final int l11IIl1IllllI1111111111llIl = 6;
    private static final int IlIl11lII1lll = 3;
    private static final double lIlI1lI1ll11l = 0.42;
    private static final int lllIllI1111I11IIlI1l1I1I1I = 18;
    private static final float llIlll11IlII1I1IIIlllI111IllI = 0.8f;
    private static final float Il11ll1l111l1Ill1I1IlI1II11111 = 4.0f;
    private static final float I1lIIII111 = 4.0f;
    private static final int I1lII1I1llIII = 10;
    private static final int lll11ll1Il = 10;
    private static final int I1IIIlI111II11lII1III1l = 5;
    private static final int llIl1I1I111IIl1Il1l1II1l1111 = 4;
    private static final int IlIIl1llIlll11lll1I = 60;
    private static final float l11I1llIIllll = 3.0f;
    private static final int II11l11111I = 40;
    private static final int l1I1II1I11I11111IIII1I1I = 4;
    private static final int l11ll1IIl = 4;
    private static final float III1I1lllIl1I1I1ll11lIllll = 3.0f;
    private static final int Il1lI11II1IIl1I1I11IIIl1 = 12;
    private static final double IllIlIIIl1ll1IlII = 3.0;
    private static final double l1II1IlIIIlII = 2.3;
    private static final int l1II1IllIl1IlIIll1lIIlI1l1l1 = 3;
    private static final int l1lll111IlII11 = 10;
    private static final int Ill1ll1IIl111IIl11 = 20;
    private static final float[][] IIII1l1II1l1l11ll1I1Illl1I;
    private static final long Il11llllIIIlIIIlIII = 400L;
    private static final float llllI1IIl1Il11ll1 = 0.03f;
    private static final double lII111l11lllIlIlIII1I1I = 700.0;
    private static final double Ill11ll1III111111I = 20.0;
    private final ModeSetting l1Il111lIIlIIIII;
    private final NumberSetting lllllll1ll1ll1II11;
    private final NumberSetting lIIlI11I1Il1l1Il;
    private final NumberSetting IIl1l1llIlIll11II11I1;
    private final NumberSetting I1I1lllII1l1I111l11II;
    private final NumberSetting Il1IllI1I11II1lIl1I1;
    private final NumberSetting l1llll11I11IlI11l11I1111I;
    private final ListSetting l1lI1Il1lI;
    private final ListSetting.II1Il11l111II11IIl Il1I1l1Il1I11llI;
    private final ListSetting.II1Il11l111II11IIl I1I1IIIlIlIIlll1l1l1Il1l1;
    private final ListSetting.II1Il11l111II11IIl llll1I1IIl11IlIlIlIIlII111l;
    private final ListSetting.II1Il11l111II11IIl I111I1l1l11IlI11Ill11ll1ll1l1I;
    private final ListSetting.II1Il11l111II11IIl I11ll1I111l;
    private final ListSetting.II1Il11l111II11IIl I1l1llI11IIII1I1IIlIIII11l1I11;
    private final ListSetting.II1Il11l111II11IIl IIl1lIlI11lI11IlI;
    private final ListSetting.II1Il11l111II11IIl I1I111II1Il1IlIlIll1I111lI1l;
    private final ListSetting.II1Il11l111II11IIl l1lIllll11Il1III1111lIlI11I1;
    private final ListSetting.II1Il11l111II11IIl lIIIII11lIIlI1l1I1l11;
    private final ListSetting.II1Il11l111II11IIl lll11Il1lI1l111I;
    private final ListSetting.II1Il11l111II11IIl I1lIIlI11l11III1IIIllIIIIIlII;
    private final ListSetting.II1Il11l111II11IIl lIIIII1III1IIlII1lI111lIIll;
    private final ListSetting.II1Il11l111II11IIl IlIII11l1IlIlIIlI;
    private final ListSetting.II1Il11l111II11IIl lIIIlllIl1ll1III1IlIllII11;
    private final ListSetting.II1Il11l111II11IIl Ill11ll11II1l1I111lI;
    private final ListSetting.II1Il11l111II11IIl l11Il11III;
    private final ListSetting.II1Il11l111II11IIl lI1lIlllIl1l1lI1;
    private final ListSetting.II1Il11l111II11IIl lllIlII1lIIIIII1;
    private final ListSetting.II1Il11l111II11IIl l1lI1I1llI;
    private final ListSetting.II1Il11l111II11IIl lIlI1I1IlI1lI1111Il1II1;
    private final ListSetting.II1Il11l111II11IIl l1III1IIl1II11l1IIlI1lI1II1;
    private final ListSetting.II1Il11l111II11IIl I11IIIlll111llll1I1l;
    private final KeybindSetting l1l1lIIlIllIl1l;
    private final ModeSetting llIIl1I1IlII1l1lII11I1IIll;
    private final NumberSetting Il1lIIl1lII;
    private final NumberSetting ll1I1llI11Ill1lI;
    private final NumberSetting I1lI1Il1Il1111IllI;
    private final ModeSetting ll1lIl111lIIIlIl111IIl11I;
    private final NumberSetting I1llIllIlII11lII1Ill111IlI1lI;
    private final NumberSetting Il111IlIllI11ll1I1Il1lIlI11l1I;
    private final NumberSetting llllllIll1Il1l1lI1III1I111lIII;
    private final NumberSetting I1II11l1I11IlIllI1IlII11IllI1l;
    private final NumberSetting lIll1lI1l1lII1IlIllI1IIII111;
    private final NumberSetting lIll1IlIII1;
    private final ModeSetting l1IIIll1I1I1Ill;
    private final BooleanSetting I1I1Ill11ll1IlIl1Il111lI11I1;
    private final BooleanSetting l11I1IIl1;
    private final BooleanSetting I111l1I1lIIIIIl1IIll1l1l1;
    private final BooleanSetting IIllI1l1lI11l1ll1;
    private final BooleanSetting I11l1lI11IlIllIl1;
    private final BooleanSetting ll1Ill1lIIl1ll1;
    private final I11ll1I1lI I11llIll11III1lI;
    private final Il1Il1llIIl1lIlII11l11ll lIl1lIIIllIl11III1l11III111;
    private final Map<Long, Integer> Ill11l1Ill1lIlIIII111lIIll;
    private final Map<Long, Integer> lII1Il1l1l;
    private final Map<Long, Integer> lIIlIIIIll11l11II1II;
    private l11IllI1I11 l1ll1111lI1II1lI1Il1lII1I11;
    private int ll11IlII11Ill1I1IllI1Il1;
    private final Map<Long, Integer> lIlIl1llIl1ll11IlI1llIll1II11;
    private final Map<Long, Integer> IIlllIII1lIllI11lI1l1l1I1Il11;
    private final Map<Integer, Integer> llI1I1llllllIIl1IlIlI1;
    private final Map<Integer, Double> IIl1l111ll1IIIIl1I1lIllI1Il;
    private double IlI1lIl111l;
    private static final double llIIII1l1IIlIlI1IIIlII1III1l = 3.5;
    private static final double I11Il1l1I1Il1IIIl1llll1I = 6.0;
    private static final double I1IIIllIIIll11IlI1I1lIl1 = 0.25;
    private double lI1l11lIII1;
    private final Map<Long, Double> lII11I1I1lll11I1l;
    private final List<l1I1IIl111Il1l1l> l1lII1I1I1l1lII;
    private int lIllII1l1I11l;
    private final Map<Long, Integer> lll11l1IlIIIlIlI1l1l;
    private final Map<Long, Item> II1llI1l1l;
    private final Set<Integer> lII11l11lIIII1I1I1I111I1I1;
    private final Map<Long, Integer> l1lIIlIllIll111II11I111II;
    private final Map<Integer, Integer> II1I1lII1lI11II1;
    private final Map<Long, Integer> IlII1ll1lI1l1IIlll1lI111;
    private I1l11IIlIIIll1l1lI1II I1IlIllIl111IIlIIlI;
    private BlockPos IIIl1IIl11IIll;
    private int llI1l1ll11I11l1lIIl11I;
    private final Map<Integer, l1IIIIl1lII1IlIIIll1> I111111I11I1llI1Ill1l11l;
    private final Queue<l1lll11l1l> l1lIIlI1II11IIlllI1llI1lI111;
    private final List<I1I1lI111lII1> Il111lI11l11l11I1;
    private final List<lIIIlI1III1> lllI1I1lllI;
    private final List<lIIIlI1III1> I11lIIllIIlI1l1IIlII1I1lIl;
    private I1II1lIIl11ll1 IIIl111II11l1IllI1Il1lIIl1l1lI;
    private List<IIIlll111l111> llI1l1IIlIl1l;
    private List<PlayerEntity> I1I11IIII1IIIl1lIII1IIlIl1Il1l;
    private PlayerEntity lll1IllllIIlI1l1l1111I1IIl1II1;
    private lIIIlI1III1 Il1IIIIll1Il1I1llIl;
    private lIIIlI1III1 I111I1I1IllI1l1III1Ill1lI;
    private lIIIlI1III1 ll11111lI1I1111llIll;
    private Rotation IlI1Illl111l;
    private Rotation IIlI111l1llIl;
    private Rotation I1IIIII11I1II111l1Il11;
    private BlockPos l1IlIlI1I1Il11lI111l1lII1;
    private BlockPos IlIIlI11l11ll1IlIIIlIlI1;
    private Ill111IlI11l Il11llI1III1lI1Il1IlI;
    private Vec3d I111IIl1l1l;
    private boolean I1l1llll1lI1lIIIll1lllIII;
    private Box II1ll1l11lllIIl;
    private Box lII1I1l1ll11IlIlI;
    private float l1l1ll1IIlI11l111l11lI;
    private double IIlIIlIII11lIl1lI1;
    private double II1111lIl1ll11I1l1l1llII1ll1l;
    private int II11IIlIll11lIIlI1;
    private int l1l1Il11l1lllI1IIlIlI1;
    private int llI1Il11lIlIIl11IlIIlIl1;
    private int lIIl1lIIl1lI1ll;
    private int lI1l111ll1IlI11IIllI1I;
    private int I1lIlIllIl1I11I1;
    private int I1lIIIlIlIIIIlII;
    private int ll11l11llI111lIIl111lIIllII;
    private int IIlll1IIII1ll1l11IIIl1;
    private int lIlI1I1l11111llIlllII1;
    private int Il1II11II1lIIII11I1lII1l;
    private int IIlII1lIl1ll1IIIlI;
    private int llI11ll1II1;
    private int l1I1Illll1II1111II11lIII1;
    private boolean llIIlIllIIIIl1II1lllIllIl1lI;
    private boolean IIlIl1ll111l11IlIIll1llIIlll;
    private final Queue<Integer> l1lIIIIllIl1Il11lI1I11l1;
    private final Queue<IllI1l1l1> II11I1l1I1I;
    private final Queue<lIll1Il1lll111l11l1I1llllI> ll1l1lI1lII1l;
    private final Map<Long, Integer> IlII1II11II11lII1lIIlI1l;
    private long IlllllI1I1llIIl11;
    private PlayerEntity lIII1I1lI11lI1llI1lI;
    private int ll1IllI1Ill;
    private Item l1l11IIllIlIlIllI;
    private int l1IIII11IIIII11IlIl1I1II;
    private float lIIIllIlllI1IIllllII1;
    private final Map<Long, Integer> IIIlI1I1lIlI1l1llII;
    private final Map<Long, Integer> l11l1l11I1I11;
    private Rotation lI1I1IlIll1lI111I1l;
    private long lIIl1I111I11I1ll111II;
    private int Il11l11l1llIllIl1I11Il1lIllI;
    private BlockPos I1II1I1IIl1;
    private I1l11IIlIIIll1l1lI1II l1lI1lIIIIlIIl;
    private lIIIlI1III1 l1II1Ill1111lll;
    private int l11111l11l11lI;
    private final l1Il1l1l11l Ill111lllI1lI1l1IIIl1;
    private final Queue<Packet<?>> II1l111IlII1lIl;
    private final Map<Integer, I1lIIII1III1lIlIl1l> lI11II1II11l11lI111ll;
    private int Illll11l11ll11111II1II1ll1;
    private int IlIl11ll1lII11Il1lII11IllI11lI;
    private int Ill11lll1III;
    private String lII11l11111lI11llI;
    private String lI1lI11Illl;
    private JsonObject ll11lII1I11ll1I1;
    private JsonArray ll1l1IIl1llII1lllIlI111;
    private JsonArray l1llIII1ll11IIII1IllI;
    private final Map<String, Integer> I11Il1III11IIlIII1Il11;
    private String llll1IIII1ll111l1lI1lIIlI1IlI;
    private float IIIlI1ll1Il11ll;
    private String l11IIlIIlI;
    private int I1l11l111l1I;
    private String IlII11l1IIlI1lII1ll1l1lll1l1l;
    private volatile float lllllIIllIl11l1l;
    private Object IIlI1ll1l1I1;
    private RegistryEntry<Enchantment> lIl1lIllIl1I1IIll1;
    private RegistryEntry<Enchantment> lll1I1lI1I1l1lllIl;
    private RegistryEntry<Enchantment> I11l1IlIll1lllI11l1I11I;
    private PlayerEntity l1l11Il1l1l1llll1lI1I;
    private Rotation IIIIlII1l11IIIIIlIll11Il1lI1l1;
    private float lII1l1l1llII1llI;
    private EndCrystalEntity III11lIlIIll;
    private Box II1llll1I1llIlllI;
    private boolean II11111lII;
    private Rotation l11l1II11llII11III1Illll1;
    private int lI111lIl1IIl111Il1;
    private int lI1lIlIlll;
    private int I1IlII1IIllIlIII;
    private int lIII1Il1lllIlIIII1I;
    private int IlIIIl1IIIlIIl1;
    private int I1111I1ll11lI1lII1I11111;
    private double lII1lI1II1I1II;
    private double I1Il1l1lIl11Illl1;
    private long I1Il1lIl1I11IlIIlIl1Il1IlIlI;
    private long Il11lIlI1l1l1IIl11l11I;
    private BlockPos lIIlI1lll1IlllI;
    private BlockState llIl1Il1ll1I;
    private float llI1lI11111IlllIlI1ll1II1ll1l;
    private BlockPos I1I1l1llIll1lIIlI11;
    private BlockPos ll1Il111lI1I;
    private int IlIl11Il1II111llIl;
    private String IlI11I1Il1l11lI11l;
    private BlockPos IIIIllllllII1l;
    private BlockPos l11IIl111l1IIIlIIII1lII111;
    private int IIlllIllI111lIII1l1;
    private BlockPos II1IlIIIlI;
    private static final int l1llI1lI1l11IlIl1 = 60;
    private static final double lI1IIlIIllIIllII = 0.15;
    private boolean I1l1l1111I1ll1IIl1IIlIlI;
    private static final long l1llIl11IIlII1lI111II1 = 1500000000L;
    private volatile long I111IlI1l11l1llIl1lI1llIlIl;
    private static final long lIlIIIIII1llll = 1150000000L;
    private volatile long I1l1l11ll1lllIll111lIIlll111;
    private volatile int ll1II1II1I1111l11;
    private boolean Ill111111l1;
    private boolean lI11Il11IlI;
    private boolean l11I1lI111IlIIlIlI11;
    private boolean II1lI1llI1II11I1I1;
    private final Map<Long, Integer> lII1IIllI111I1III1Ill1I;
    private final Map<Long, Long> lIlIlII1lI1I1I1l1Il1I1Il1l1;
    private final Set<Long> ll1I1lllI1111111;
    private final Set<Integer> II1lIllIlll1lIlIII11l1II;
    private static final int ll11llllll = 2;
    private int lIlI1I11II11II1lI11l1llIIl1l;
    private int Illl1IlIlIlllI1llI;
    private static final int llI111lIl1l1lIII1Il1l = 64;
    private static final double IllII1l1lIIII11 = 40.0;
    private static final int lIlI1llIlIl1lIIl1Illll1 = 40;
    private final Map<Long, l1I1IlllIlI> llI1I1lI11IIIIl1;
    private final Map<Long, Integer> llII1lI1llIllI1111Ill1;
    private volatile boolean Il11lI1IIllI;
    private int l1lllI1Il1;
    private WeakReference<World> IlIII11lIIII1III11Ill1lll1;
    private final List<Ill111IlI11l> lll1lllII1lIIIllI1IIlIl1lllll;
    private BlockPos llIl1IlIl111lI1I1I11l1;
    private static final float ll1I11I1Il1ll1lI1I11III111 = 15.0f;
    private static final float lIllI1111l1 = 1.0f;
    private BlockPos IlIII1lIlll1l111111llII1lIlll;
    private int lI1lll1IIl11lII1l;
    private float I1III11ll1I11;
    private float I11I1IllIIllII1ll1l11I1;
    private PlayerEntity I1II1IllIlIII1I1lIll11I;
    private static final float I11111III11lIIl1llII1l = 9.0f;
    private static final int IIIllIII1Il1l1IIl1IIllI1 = 600;
    private final Map<Long, BlockPos> IlI11lI1I1Il1l1I1llI11l1l;
    private final Map<Long, Integer> l1lI1ll1III1II1IIl111;
    private int l1IIIII1l111l11IIllI1Il1;
    private static final int IIlII11ll1I11lI1I1IlIllI1Il1 = 3;
    private DynamicRegistryManager Ill1lllIllI1lI11;
    private RegistryEntry<DamageType> I11l1lI1II1lIlIIIlI1111Il1II;
    private static final int I1IIlIIIll1l = 6;
    private String I1I111llII1IIlll11I;
    private final Set<Integer> IlIll1IlIIl1IIIlI1I1l;
    private final Set<Integer> l1I1I1lllIIlllIl1IlllIl11II;
    private static final int l1llIIl11II1111IlIl11lIl1ll1l1 = 2;
    private int lIIl11l1lIl1;
    private Item Illll11Il1lllII;
    private int l1lIIIIll1;
    private static final int lIllIIllII1IIlI11l1I1I1IIII1l = 3;
    private final Map<Integer, Integer> lI1l111III11III1111I1;
    private final Map<Integer, Vec3d> Il1IlIl1IlI1l11Illl1I1;
    private final Map<Long, Integer> lIIlII1I11I1IIllI;
    private int I1lI111lIl1111IIlIIIIII11l11;
    private static final int IIl111l1I1I11Il1IIIll = 2;
    private static final int IlI11lllIIIIll1lIll = 100;
    private static final int lIlIIlII1I1I11I1Il1l1I1l1ll1 = 1200;
    private int IIl11l1Il11Il;
    private int lIl1I111lII1lI11II1l11Il11ll11;
    private final Queue<Vec3d> IIl1IlIIlI1I1I1I1II1II;
    private static final Vec3d lIIllIlIII1l11lI11lII111ll;
    private static final String lll1II1II1llI11ll1I1I = "block.minecraft.set_spawn";
    private String l11llI11Il111ll1llI;
    private static final int I11llI1IIIIIlIl1II11lI111III1 = 10;
    private int IllIlIlllI1IlII1;
    private int ll1I1Ill11llIll11IIl1I11lIlI1;
    private int I11l1l11ll1IllII11ll1I1;
    public boolean Ill11Illll11ll1lI1IIl1;
    private static TrackedData<List<ParticleEffect>> I1llIl111lI;
    private static boolean lIIIllIlIlI1II11Illl;
    private final Map<Long, Long> lI1IllIllIl1IIlI1II;
    private static final long IlIII1I1I1l1lIl1ll1lll = 2000000000L;
    private static final long lll11IlllIlI1l11lI = 30000000000L;
    private volatile float IlII1lIlll1Il1I1;
    private volatile long ll1l11II1IllIllII1;
    private int l1II1lll1l11I11lI1l1Ill1Il11I;
    private static final int llII11I1I1lIIl11llIll = 10;
    private static final double llI1IIll11II11IIl = 0.15;
    private static final int Il1Il1IIl1ll11llllIIl11Il1I = 600;
    private final List<l1I1IIl111Il1l1l> l1l11lI1lIIlI;
    private int I1I1IlI11l;
    private static final int I1llllll1Illl1llIIllIlIIlIl1 = 3;
    private static final int __avt = 23070;
    
    private int IllI1l1l1(final BlockPos blockPos, final BlockState blockState) {
        final int selectedSlot = CrystalAura.GC.player.getInventory().getSelectedSlot();
        int n = -1;
        float ii1Il11l111II11IIl = this.II1Il11l111II11IIl(blockPos, blockState, ItemStack.EMPTY);
        for (int i = 0; i < 9; ++i) {
            final ItemStack stack = CrystalAura.GC.player.getInventory().getStack(i);
            if (!stack.isEmpty()) {
                final float ii1Il11l111II11IIl2 = this.II1Il11l111II11IIl(blockPos, blockState, stack);
                if (ii1Il11l111II11IIl2 > ii1Il11l111II11IIl || (ii1Il11l111II11IIl2 == ii1Il11l111II11IIl && n != -1 && i == selectedSlot)) {
                    ii1Il11l111II11IIl = ii1Il11l111II11IIl2;
                    n = i;
                }
            }
        }
        return n;
    }
    
    private static int l1lll11l1l(final I1l11IIlIIIll1l1lI1II i1l11IIlIIIll1l1lI1II) {
        return switch (i1l11IIlIIIll1l1lI1II.ordinal()) {
            default -> throw new MatchException(null, null);
            case 1 -> 40;
            case 2 -> 16;
            case 3 -> 24;
            case 5 -> 28;
            case 6,  7 -> 8;
            case 0,  4 -> 0;
        };
    }
    
    private void I1lIIII1III1lIlIl1l(final Packet<?> packet) {
        if (packet instanceof PlayerMoveC2SPacket || packet instanceof ClientTickEndC2SPacket) {
            this.Ill111111l1 = false;
            this.lI11Il11IlI = false;
            this.l11I1lI111IlIIlIlI11 = false;
            if (packet instanceof ClientTickEndC2SPacket) {
                this.II1lI1llI1II11I1I1 = false;
            }
        }
        else if (packet instanceof PlayerInteractEntityC2SPacket) {
            this.Ill111111l1 = true;
        }
        else if (packet instanceof PlayerInteractBlockC2SPacket || packet instanceof PlayerInteractItemC2SPacket) {
            this.lI11Il11IlI = true;
        }
        else if (packet instanceof final PlayerActionC2SPacket playerActionC2SPacket) {
            final PlayerActionC2SPacket.Action action = playerActionC2SPacket.getAction();
            if (action == PlayerActionC2SPacket.Action.START_DESTROY_BLOCK || action == PlayerActionC2SPacket.Action.STOP_DESTROY_BLOCK || action == PlayerActionC2SPacket.Action.ABORT_DESTROY_BLOCK) {
                this.l11I1lI111IlIIlIlI11 = true;
            }
        }
        else if (packet instanceof final CommonPongC2SPacket commonPongC2SPacket) {
            final int parameter = commonPongC2SPacket.getParameter();
            if (parameter == (short)parameter && parameter <= 0) {
                this.II1lI1llI1II11I1I1 = true;
            }
        }
    }
    
    private I1l11IIlIIIll1l1lI1II Illl1IlIlI1Il11ll11(final int n) {
        final boolean of = CrystalAura.GC.player.getOffHandStack().isOf(Items.GLOWSTONE);
        if (n <= 0) {
            return I1l11IIlIIIll1l1lI1II.IlII111lIIIll1Il1lIlll;
        }
        if (n >= 4 || !of) {
            return I1l11IIlIIIll1l1lI1II.I1llll1l1lI11I1ll;
        }
        return (n + 1 >= 4) ? I1l11IIlIIIll1l1lI1II.IlII111lIIIll1Il1lIlll : null;
    }
    
    private void lIllI1IlIlIlII1I1(final int n) {
        final ClientWorld world = CrystalAura.GC.world;
        if (this.IlIII11lIIII1III11Ill1lll1.get() != world) {
            this.IlIII11lIIII1III11Ill1lll1 = new WeakReference<World>((World)world);
            this.I11llIll11III1lI.Il1l111I111III11I1111ll1();
            this.llI1I1lI11IIIIl1.clear();
            this.llII1lI1llIllI1111Ill1.clear();
            this.Il11lI1IIllI = false;
        }
        if (this.Il11lI1IIllI) {
            this.Il11lI1IIllI = false;
            this.I11llIll11III1lI.Il1l111I111III11I1111ll1();
        }
        this.l1lllI1Il1 = 0;
        this.I11llIll11III1lI.Il11lIll1lIl1l1IIll(n);
        if (!this.llI1I1lI11IIIIl1.isEmpty()) {
            final Iterator<Map.Entry<Long, l1I1IlllIlI>> iterator = this.llI1I1lI11IIIIl1.entrySet().iterator();
            while (iterator.hasNext()) {
                final Map.Entry entry = iterator.next();
                final l1I1IlllIlI l1I1IlllIlI = (l1I1IlllIlI)entry.getValue();
                final BlockPos fromLong = BlockPos.fromLong((long)entry.getKey());
                if (((World)world).getBlockState(fromLong) == l1I1IlllIlI.state()) {
                    if (l1I1IlllIlI.l1ll1I1I11() != Integer.MIN_VALUE) {
                        this.I11llIll11III1lI.UserSearchApi(fromLong);
                    }
                    iterator.remove();
                }
                else if (l1I1IlllIlI.l1ll1I1I11() == Integer.MIN_VALUE) {
                    entry.setValue(new l1I1IlllIlI(l1I1IlllIlI.state(), n));
                }
                else {
                    if (n - l1I1IlllIlI.l1ll1I1I11() <= 40 && n >= l1I1IlllIlI.l1ll1I1I11()) {
                        continue;
                    }
                    this.I11llIll11III1lI.UserSearchApi(fromLong);
                    iterator.remove();
                }
            }
        }
        this.lII11lll11l11IlIlI();
        this.I1I1l111llllI();
    }
    
    private boolean I1l11IIlIIIll1l1lI1II(final BlockPos blockPos) {
        final Vec3d ofCenter = Vec3d.ofCenter((Vec3i)blockPos);
        final Iterator<IIIlll111l111> iterator = this.llI1l1IIlIl1l.iterator();
        while (iterator.hasNext()) {
            if (l1I1IlllIlI(ofCenter, iterator.next().lII1111IlI1l1I1lI11ll().getBoundingBox()) <= 2.25) {
                return true;
            }
        }
        return false;
    }
    
    private BlockHitResult II1Il11l111II11IIl(final Vec3d vec3d, final Rotation iii1I1III11II11llllIlII, final double n, final BlockPos blockPos) {
        final BlockHitResult l1I1IlllIlI = this.l1I1IlllIlI(vec3d, iii1I1III11II11llllIlII, n);
        if (!this.IIIl111II11l1IllI1Il1lIIl1l1lI.ll1ll1l11I11lIl1I1lll() || blockPos == null || (l1I1IlllIlI(l1I1IlllIlI) && l1I1IlllIlI.getBlockPos().equals((Object)blockPos))) {
            return l1I1IlllIlI;
        }
        final VoxelShape outlineShape = CrystalAura.GC.world.getBlockState(blockPos).getOutlineShape((BlockView)CrystalAura.GC.world, blockPos);
        if (outlineShape.isEmpty()) {
            return l1I1IlllIlI;
        }
        final BlockHitResult raycast = outlineShape.raycast(vec3d, vec3d.add(iii1I1III11II11llllIlII.Il1I1llIIIlIlIllllllIIIlI1().multiply(n)), blockPos);
        return (raycast != null) ? raycast : l1I1IlllIlI;
    }
    
    private static String IIIlll111l111(final Vec3d vec3d) {
        return String.format(Locale.ROOT, "%.1f,%.1f,%.1f", vec3d.x, vec3d.y, vec3d.z);
    }
    
    private boolean II1Il11l111II11IIl(final Rotation iii1I1III11II11llllIlII, final BlockPos blockPos, final Direction direction) {
        final double ll1ll1I1lIIII11IlI11l1lIIllll = this.ll1ll1I1lIIII11IlI11l1lIIllll();
        for (final Vec3d vec3d : new Vec3d[] { this.I111IIl1l1l, CrystalAura.GC.player.getEyePos() }) {
            for (final float[] array2 : CrystalAura.IIII1l1II1l1l11ll1I1Illl1I) {
                final BlockHitResult ii1Il11l111II11IIl = this.II1Il11l111II11IIl(vec3d, new Rotation(iii1I1III11II11llllIlII.I1lIlI1lI11I1lIIII() + array2[0], MathHelper.clamp(iii1I1III11II11llllIlII.lIl11l1I1lllI1I1l() + array2[1], -90.0f, 90.0f)), ll1ll1I1lIIII11IlI11l1lIIllll, blockPos);
                if (ii1Il11l111II11IIl.getType() != HitResult.Type.BLOCK || ii1Il11l111II11IIl.isInsideBlock() || !ii1Il11l111II11IIl.getBlockPos().equals((Object)blockPos) || (direction != null && ii1Il11l111II11IIl.getSide() != direction)) {
                    return false;
                }
            }
        }
        return true;
    }
    
    private int PostRenderTickEvent(final int n) {
        if (n >= 4 || this.IlIlI111Il111I11IIIlI1l11I()) {
            return -1;
        }
        final boolean b = n + 1 >= 4;
        final boolean of = CrystalAura.GC.player.getOffHandStack().isOf(Items.GLOWSTONE);
        if (of && !b) {
            return -1;
        }
        if (of && !this.I1l1llll1lI1lIIIll1lllIII) {
            return 0;
        }
        if (CrystalAura.GC.player.getMainHandStack().isOf(Items.GLOWSTONE)) {
            return b ? 0 : 1;
        }
        if (this.l1lll11l1l(itemStack -> itemStack.isOf(Items.GLOWSTONE)) == -1) {
            return -1;
        }
        return b ? 1 : 2;
    }
    
    private void I1lIIl11IIl1II1I1lI1l1ll() {
        this.I1111I1ll11lI1lII1I11111 = Integer.MIN_VALUE;
        if (this.IlIIlI11l11ll1IlIIIlIlI1 != null && CrystalAura.GC.interactionManager != null) {
            CrystalAura.GC.interactionManager.cancelBlockBreaking();
        }
        this.IlIIlI11l11ll1IlIIIlIlI1 = null;
        this.l1l1ll1IIlI11l111l11lI = 0.0f;
    }
    
    private lIIIlI1III1 II1Il11l111II11IIl(final Vec3d vec3d, final Rotation iii1I1III11II11llllIlII, final lIIIlI1III1 liiIlI1III1) {
        if (!this.Il1I11IllIlIll() || this.llI1l1IIlIl1l.isEmpty()) {
            return null;
        }
        final Item i11111l11lI = this.I11111l11lI();
        if (i11111l11lI == null) {
            return null;
        }
        this.lll11l1IlIIIlIlI1l1l.values().removeIf(n7 -> n7 < CrystalAura.GC.player.age);
        final Box box = (this.lII1I1l1ll11IlIlI != null) ? this.lII1I1l1ll11IlIlI : CrystalAura.GC.player.getBoundingBox();
        final float n = CrystalAura.GC.player.getHealth() + CrystalAura.GC.player.getAbsorptionAmount();
        final BlockPos ofFloored = BlockPos.ofFloored((box.minX + box.maxX) * 0.5, box.minY + 0.001, (box.minZ + box.maxZ) * 0.5);
        final Vec3d l1IIIIl1lII1IlIIIll1 = this.l1IIIIl1lII1IlIIIll1(ofFloored);
        lIIIlI1III1 liiIlI1III2 = null;
        float n2 = 0.0f;
        int n3 = 0;
        for (int i = -4; i <= 4; ++i) {
            for (int j = -4; j <= 4; ++j) {
                for (int k = -2; k <= 1; ++k) {
                    final BlockPos add = ofFloored.add(i, k, j);
                    if (lIIl11l111lIIl1ll(CrystalAura.GC.world.getBlockState(add))) {
                        final BlockPos up = add.up();
                        final boolean containsKey = this.lll11l1IlIIIlIlI1l1l.containsKey(add.asLong());
                        if (containsKey || Math.abs(up.getX() - ofFloored.getX()) > 1 || Math.abs(up.getZ() - ofFloored.getZ()) > 1 || up.getY() < ofFloored.getY() || up.getY() > ofFloored.getY() + 1) {
                            if (!containsKey && l1IIIIl1lII1IlIIIll1 != null && up.getSquaredDistance((Vec3i)ofFloored) <= 9.0) {
                                final double n4 = up.getX() - ofFloored.getX();
                                final double n5 = up.getZ() - ofFloored.getZ();
                                final double sqrt = Math.sqrt(n4 * n4 + n5 * n5);
                                if (sqrt > 0.0 && (n4 * l1IIIIl1lII1IlIIIll1.x + n5 * l1IIIIl1lII1IlIIIll1.z) / sqrt > 0.3) {
                                    continue;
                                }
                            }
                            if (CrystalAura.GC.world.isAir(up) && !this.I1l1llll1llIlIl1II11II(up) && this.NbtItemFilter(up) && !this.I1I1lI111lII1(up) && this.Illll1l1l1Il(add)) {
                                if (containsKey || this.IlIlII1l1lI1I1l1III1llllI1111(add)) {
                                    final float ii1Il11l111II11IIl = this.I11llIll11III1lI.II1Il11l111II11IIl(CloudAvatarApi(add), 6.0f, (LivingEntity)CrystalAura.GC.player, box, null, null);
                                    if (ii1Il11l111II11IIl >= (containsKey ? 3.0f : Math.max(this.I1lI1Il1Il1111IllI.IlIIl1IIl1IlI1IIl1Il1(), n * 0.4f))) {
                                        if (ii1Il11l111II11IIl >= n - 1.0f || !this.I1l11IIlIIIll1l1lI1II(up)) {
                                            if ((liiIlI1III1 == null || !liiIlI1III1.pos().equals((Object)add)) && !this.lI1IlIl1I11II111l11l(add)) {
                                                if (!this.II1Il11l111II11IIl(up, vec3d, liiIlI1III1)) {
                                                    final float n6 = ii1Il11l111II11IIl + (containsKey ? 8.0f : 0.0f);
                                                    if (n6 > n2) {
                                                        if (n3++ <= 8) {
                                                            final Rotation ii1Il11l111II11IIl2 = this.II1Il11l111II11IIl(I1l11IIlIIIll1l1lI1II.I1llIll1l1lIIl, up, this.I111IIl1l1l, iii1I1III11II11llllIlII);
                                                            if (ii1Il11l111II11IIl2 != null) {
                                                                n2 = n6;
                                                                liiIlI1III2 = new lIIIlI1III1(I1l11IIlIIIll1l1lI1II.I1llIll1l1lIIl, null, up.toImmutable(), ii1Il11l111II11IIl2, 0.0f, ii1Il11l111II11IIl, n6, containsKey || (this.Il11lI1IlI1lI1IIlIl() && ii1Il11l111II11IIl >= Math.min(n - 1.0f, n * 0.6f)), this.I1lI1ll1lII1II1l1Il1IlIll1());
                                                            }
                                                        }
                                                    }
                                                }
                                            }
                                        }
                                    }
                                }
                            }
                        }
                    }
                }
            }
        }
        if (liiIlI1III2 != null) {
            this.II1llI1l1l.put(liiIlI1III2.pos().asLong(), i11111l11lI);
            if (this.Illl1IllllIllIllII() && !liiIlI1III2.pos().equals((Object)this.ll1Il111lI1I)) {
                this.ll1Il111lI1I = liiIlI1III2.pos();
                this.Ill111lllI1lI1l1IIIl1.II1Il11l111II11IIl("CDEF", "\u0437\u0430\u043a\u0440\u044b\u0432\u0430\u0435\u043c \u043e\u0441\u043d\u043e\u0432\u0430\u043d\u0438\u0435 \u043f\u043e\u0434 %s (%s): \u043a\u0440\u0438\u0441\u0442\u0430\u043b\u043b \u0442\u0430\u043c \u0434\u0430\u043b \u0431\u044b \u043f\u043e \u043d\u0430\u043c %.1f%s", CaptchaLogger(liiIlI1III2.pos()), Ill111IlI11l(i11111l11lI), liiIlI1III2.lIIlIlIII1ll11(), this.lll11l1IlIIIlIlI1l1l.containsKey(liiIlI1III2.pos().down().asLong()) ? ", \u043e\u0431\u0441\u0443 \u0442\u043e\u043b\u044c\u043a\u043e \u0447\u0442\u043e \u043f\u043e\u0441\u0442\u0430\u0432\u0438\u043b \u0432\u0440\u0430\u0433" : "");
            }
        }
        return liiIlI1III2;
    }
    
    public boolean II1lIIIl1ll1IlI1II1l1() {
        return this.isEnabled() && (this.l1III1IIl1II11l1IIlI1lI1II1.isEnabled() || this.I11IIIlll111llll1I1l.isEnabled());
    }
    
    private void II1Il11l111II11IIl() {
    }
    
    private float IIIlll111l111(final BlockPos blockPos) {
        if (blockPos == null || !blockPos.equals((Object)this.IlIIlI11l11ll1IlIIIlIlI1) || this.I1111I1ll11lI1lII1I11111 == Integer.MIN_VALUE) {
            return 0.0f;
        }
        final int i11l111IlllIll = this.PreRenderTickEvent(this.I1111I1ll11lI1lII1I11111);
        if (i11l111IlllIll == Integer.MAX_VALUE) {
            return 0.0f;
        }
        return MathHelper.clamp(this.II1Il11l111II11IIl(blockPos, CrystalAura.GC.world.getBlockState(blockPos), this.IllI111l1lIlIIIl()) * (i11l111IlllIll + 1), 0.0f, 1.0f);
    }
    
    private Rotation lIIIlI1III1(final BlockPos blockPos) {
        final BlockPos down = blockPos.down();
        final double ll1ll1I1lIIII11IlI11l1lIIllll = this.ll1ll1I1lIIII11IlI11l1lIIllll();
        Rotation iii1I1III11II11llllIlII = null;
        double n = Double.MAX_VALUE;
        final Rotation ilI1l11I1I11IlI1I = this.IlI1l11I1I11IlI1I();
        for (final double n2 : CrystalAura.l1I111II1III1l11) {
            final double[] l1I111II1III1l12 = CrystalAura.l1I111II1III1l11;
            for (int length2 = l1I111II1III1l12.length, j = 0; j < length2; ++j) {
                final Vec3d vec3d = new Vec3d(down.getX() + n2, down.getY() + 1.0, down.getZ() + l1I111II1III1l12[j]);
                if (this.I111IIl1l1l.squaredDistanceTo(vec3d) <= ll1ll1I1lIIII11IlI11l1lIIllll * ll1ll1I1lIIII11IlI11l1lIIllll) {
                    final Rotation l1IIl11lI = l1IIl11lI(this.I111IIl1l1l, vec3d);
                    final BlockHitResult blockHitResult = (BlockHitResult)BlockView.raycast(this.I111IIl1l1l, this.I111IIl1l1l.add(l1IIl11lI.Il1I1llIIIlIlIllllllIIIlI1().multiply(ll1ll1I1lIIII11IlI11l1lIIllll)), (Object)blockPos, (blockPos2, blockPos3) -> {
                        if (blockPos3.equals((Object)blockPos2)) {
                            return null;
                        }
                        else {
                            return CrystalAura.GC.world.getBlockState(blockPos3).getOutlineShape((BlockView)CrystalAura.GC.world, blockPos3).raycast(this.I111IIl1l1l, vec3d2, blockPos3);
                        }
                    }, p0 -> null);
                    if (blockHitResult != null && blockHitResult.getBlockPos().equals((Object)down)) {
                        if (blockHitResult.getSide() == Direction.UP) {
                            final double n3 = ilI1l11I1I11IlI1I.CosmeticsConfig(l1IIl11lI).lll1lI1llll1IIllIIIII1lll();
                            if (n3 < n) {
                                n = n3;
                                iii1I1III11II11llllIlII = l1IIl11lI;
                            }
                        }
                    }
                }
            }
        }
        return iii1I1III11II11llllIlII;
    }
    
    private void lIlI1l1IlIl1IIII() {
        if (CrystalAura.GC.player == null) {
            return;
        }
        this.III1Il1Il1();
        if (this.lIlI1I1l11111llIlllII1 == -1) {
            return;
        }
        final int lIlI1I1l11111llIlllII1 = this.lIlI1I1l11111llIlllII1;
        this.lIlI1I1l11111llIlllII1 = -1;
        if (CrystalAura.GC.player.getInventory().getSelectedSlot() != lIlI1I1l11111llIlllII1 && CrystalAura.GC.interactionManager != null) {
            CrystalAura.GC.player.getInventory().setSelectedSlot(lIlI1I1l11111llIlllII1);
            CrystalAura.GC.interactionManager.syncSelectedSlot();
        }
        this.IllIlIlllI1IlII1 = CrystalAura.GC.player.getInventory().getSelectedSlot();
    }
    
    private Vec3d l1IIIIl1lII1IlIIIll1(final BlockPos blockPos) {
        final Vec3d ofBottomCenter = Vec3d.ofBottomCenter((Vec3i)blockPos);
        Vec3d normalize = null;
        double n = Double.MAX_VALUE;
        final Iterator<IIIlll111l111> iterator = this.llI1l1IIlIl1l.iterator();
        while (iterator.hasNext()) {
            final Vec3d subtract = iterator.next().llIIl1lI1I1I111lIllIIl1II().subtract(ofBottomCenter);
            final double horizontalLengthSquared = subtract.horizontalLengthSquared();
            if (horizontalLengthSquared > 1.0E-4 && horizontalLengthSquared < n) {
                n = horizontalLengthSquared;
                normalize = new Vec3d(subtract.x, 0.0, subtract.z).normalize();
            }
        }
        return normalize;
    }
    
    private boolean II1Il11l111II11IIl(final l1IIl11lI l1IIl11lI, final l11II1IIl1IIlIll1IIl l11II1IIl1IIlIll1IIl, final lIIIlI1III1 liiIlI1III1) {
        final l11IllI1I11 illI1l1l1 = IllI1l1l1(liiIlI1III1.IIIIIllllllI1I1l111());
        final l11IllI1I11 illI1l1l2 = IllI1l1l1(l1IIl11lI.IIIIIllllllI1I1l111());
        return illI1l1l1 != null && illI1l1l2 != null && illI1l1l1 != illI1l1l2 && !this.II1Il11l111II11IIl(l11II1IIl1IIlIll1IIl);
    }
    
    private void II1Il11l111II11IIl(final lIIIlI1III1 liiIlI1III1, final String ilII11l1IIlI1lII1ll1l1lll1l1l) {
        if (ilII11l1IIlI1lII1ll1l1lll1l1l == null) {
            if (this.I1l11l111l1I >= 3 && this.Illl1IllllIllIllII()) {
                this.Ill111lllI1lI1l1IIIl1.II1Il11l111II11IIl("STALL", "\u043f\u0440\u043e\u0441\u0442\u043e\u0439 %range \u0442\u0438\u043a\u043e\u0432 \u0437\u0430\u043a\u043e\u043d\u0447\u0438\u043b\u0441\u044f, \u043f\u0440\u0438\u0447\u0438\u043d\u0430 \u0431\u044b\u043b\u0430: %s", this.I1l11l111l1I, this.IlII11l1IIlI1lII1ll1l1lll1l1l);
            }
            this.I1l11l111l1I = 0;
            this.IlII11l1IIlI1lII1ll1l1lll1l1l = null;
            return;
        }
        ++this.I1l11l111l1I;
        this.IlII11l1IIlI1lII1ll1l1lll1l1l = ilII11l1IIlI1lII1ll1l1lll1l1l;
        if (!this.Illl1IllllIllIllII()) {
            return;
        }
        this.Ill111lllI1lI1l1IIIl1.II1Il11l111II11IIl("MISS", "%s \u043d\u0435 \u0441\u0434\u0435\u043b\u0430\u043b\u0438: %s (\u0442\u0438\u043a \u043f\u0440\u043e\u0441\u0442\u043e\u044f %range) \u2014 \u0443\u0440\u043e\u043d %.1f \u043f\u043e %s, \u0434\u043e \u043c\u0435\u0441\u0442\u0430 %.2f \u0431, \u0446\u0435\u043b\u044c \u0432 %.2f \u0431", this.IllI1l1l1(liiIlI1III1), ilII11l1IIlI1lII1ll1l1lll1l1l, this.I1l11l111l1I, liiIlI1III1.III1II1lIIIIl1(), I1I1lI111lII1((Entity)liiIlI1III1.I1II1II1III11Il1()), Math.sqrt(l1I1IlllIlI(CrystalAura.GC.player.getEyePos(), new Box(liiIlI1III1.pos()))), (liiIlI1III1.I1II1II1III11Il1() == null) ? -1.0 : liiIlI1III1.I1II1II1III11Il1().distanceTo((Entity)CrystalAura.GC.player));
    }
    
    private void lIlIll1II1I() {
        if (!this.Illl1IllllIllIllII()) {
            return;
        }
        final StringBuilder sb = new StringBuilder();
        sb.append(String.format(Locale.ROOT, "\u043c\u044b hp %.1f%s%s \u043d\u043e\u0440\u0430=%s \u043a\u0440\u0438\u0441\u0442\u0430\u043b\u043b\u043e\u0432 %range \u043e\u0431\u0441\u044b %range", CrystalAura.GC.player.getHealth(), (CrystalAura.GC.player.getAbsorptionAmount() > 0.0f) ? String.format(Locale.ROOT, "+%.0f", CrystalAura.GC.player.getAbsorptionAmount()) : "", CrystalAura.GC.player.getOffHandStack().isOf(Items.TOTEM_OF_UNDYING) ? " \u0442\u043e\u0442\u0435\u043c" : " \u0411\u0415\u0417 \u0422\u041e\u0422\u0415\u041c\u0410", this.Ill111IlI11l(CrystalAura.GC.player.getBoundingBox()) ? "\u0434\u0430" : "\u043d\u0435\u0442", this.Animation(Items.END_CRYSTAL), this.Animation(Items.OBSIDIAN)));
        for (final IIIlll111l111 iiIlll111l111 : this.llI1l1IIlIl1l) {
            sb.append(String.format(Locale.ROOT, " | %s hp %.1f%s \u0434\u0438\u0441\u0442 %.1f \u043d\u043e\u0440\u0430=%s%s%s", I1I1lI111lII1((Entity)iiIlll111l111.lII1111IlI1l1I1lI11ll()), iiIlll111l111.I111II1l11(), iiIlll111l111.lIll11l1lII1IIl() ? " \u0442\u043e\u0442\u0435\u043c" : "", iiIlll111l111.llIIl1lI1I1I111lIllIIl1II().distanceTo(CrystalAura.GC.player.getEntityPos()), this.Ill111IlI11l(iiIlll111l111.I11I1lI11l1lIll1I1llI1I11Ill()) ? "\u0434\u0430" : "\u043d\u0435\u0442", (iiIlll111l111.lI1ll1II1lIIl() != null) ? " \u041f\u041e\u0414\u041b\u0401\u0422" : "", (iiIlll111l111.I1II1IllI1() <= 10) ? " \u041f\u041e\u041f\u041d\u0423\u041b\u0421\u042f" : ""));
        }
        sb.append(" || break ").append(this.IllI1l1l1(this.Il1IIIIll1Il1I1llIl));
        sb.append(" | \u043f\u043b\u0430\u043d ").append(this.IllI1l1l1(this.ll11111lI1I1111llIll));
        if (this.I111I1I1IllI1l1III1Ill1lI != null) {
            sb.append(" | \u0436\u0434\u0451\u043c ").append(this.IllI1l1l1(this.I111I1I1IllI1l1III1Ill1lI));
        }
        if (this.l1II1Ill1111lll != null) {
            sb.append(" | \u0434\u0435\u0444 ").append(this.IllI1l1l1(this.l1II1Ill1111lll));
        }
        sb.append(String.format(Locale.ROOT, " | \u043e\u043f\u0430\u0441\u043d\u043e\u0441\u0442\u044c %.1f | \u0441\u043f\u043e\u0442\u043e\u0432 %range/%range \u0431\u0435\u0437 \u043f\u0440\u0438\u0446\u0435\u043b\u0430 %range", this.lIIIllIlllI1IIllllII1, this.IlIl11ll1lII11Il1lII11IllI11lI, this.Illll11l11ll11111II1II1ll1, this.Ill11lll1III));
        if (this.IlIIlI11l11ll1IlIIIlIlI1 != null) {
            sb.append(String.format(Locale.ROOT, " | \u043a\u043e\u043f\u0430\u0435\u043c %s %.0f%%", CaptchaLogger(this.IlIIlI11l11ll1IlIIIlIlI1), this.l1l1ll1IIlI11l111l11lI * 100.0f));
        }
        this.Ill111lllI1lI1l1IIIl1.lI1Il1I111IIIlllIIlII(sb.toString());
    }
    
    private boolean II1Il11l111II11IIl(final BlockHitResult blockHitResult, final BlockPos blockPos) {
        return blockHitResult.getBlockPos().offset(blockHitResult.getSide()).equals((Object)blockPos) && lIIIllIIIlIl1l1I1111lI1II11.II1Il11l111II11IIl((World)CrystalAura.GC.world, (PlayerEntity)CrystalAura.GC.player, blockHitResult.getBlockPos(), CrystalAura.GC.world.getBlockState(blockHitResult.getBlockPos()));
    }
    
    private float II1Il11l111II11IIl(final IIIlll111l111 iiIlll111l111, final Vec3d vec3d, final float n, final Box box, final BlockPos blockPos, final BlockPos blockPos2, final int n2) {
        return this.II1Il11l111II11IIl(iiIlll111l111, vec3d, n, box, blockPos, blockPos2, n2, false);
    }
    
    private static Box NetRegionManager(final BlockPos blockPos) {
        return new Box(blockPos.getX() - 0.5, blockPos.getY() + 1.0, blockPos.getZ() - 0.5, blockPos.getX() + 1.5, blockPos.getY() + 3.0, blockPos.getZ() + 1.5);
    }
    
    private void III1Il1Il1() {
        if (CrystalAura.GC.player == null) {
            return;
        }
        final int selectedSlot = CrystalAura.GC.player.getInventory().getSelectedSlot();
        final boolean b = (this.IlIIIl1IIIlIIl1 != -1 && selectedSlot == this.IlIIIl1IIIlIIl1) || (this.I11l1l11ll1IllII11ll1I1 != -1 && selectedSlot == this.I11l1l11ll1IllII11ll1I1);
        this.I11l1l11ll1IllII11ll1I1 = this.lI111lIl1IIl111Il1;
        if (this.IllIlIlllI1IlII1 == -1 || selectedSlot == this.IllIlIlllI1IlII1 || b) {
            this.IllIlIlllI1IlII1 = selectedSlot;
            return;
        }
        if (this.Illl1IllllIllIllII()) {
            this.Ill111lllI1lI1l1IIIl1.II1Il11l111II11IIl("SWAP", "\u0441\u043b\u043e\u0442 \u0441\u043c\u0435\u043d\u0438\u043b\u0438 \u043d\u0435 \u043c\u044b: %range -> %range \u2014 %range \u0442 \u043d\u0435 \u043f\u0435\u0440\u0435\u043a\u043b\u044e\u0447\u0430\u0435\u043c, \u0432\u043e\u0437\u0432\u0440\u0430\u0442 \u0441\u043b\u043e\u0442\u0430 \u0437\u0430\u0431\u044b\u0442", this.IllIlIlllI1IlII1, selectedSlot, 10);
        }
        this.IllIlIlllI1IlII1 = selectedSlot;
        this.ll1I1Ill11llIll11IIl1I11lIlI1 = CrystalAura.GC.player.age;
        this.ll11l11llI111lIIl111lIIllII = -1;
        this.IIlll1IIII1ll1l11IIIl1 = -1;
        this.lI1lIlIlll = -1;
        this.I1IlII1IIllIlIII = -1;
        this.lIlI1I1l11111llIlllII1 = -1;
    }
    
    private Rotation II1Il11l111II11IIl(final BlockPos blockPos, final Box box, final Vec3d vec3d, final Rotation iii1I1III11II11llllIlII) {
        final double ll1ll1I1lIIII11IlI11l1lIIllll = this.ll1ll1I1lIIII11IlI11l1lIIllll();
        final double ii11ll1I = this.II11ll1I();
        final VoxelShape outlineShape = CrystalAura.GC.world.getBlockState(blockPos).getOutlineShape((BlockView)CrystalAura.GC.world, blockPos);
        final List<Box> list = outlineShape.isEmpty() ? List.of(new Box(0.0, 0.0, 0.0, 1.0, 1.0, 1.0)) : outlineShape.getBoundingBoxes();
        final ArrayList list2 = new ArrayList();
        final Iterator<Box> iterator = list.iterator();
        while (iterator.hasNext()) {
            final Box offset = iterator.next().offset(blockPos);
            for (final Direction direction : Direction.values()) {
                if (vec3d.subtract(II1Il11l111II11IIl(offset, direction, 0.5, 0.5)).dotProduct(new Vec3d((double)direction.getOffsetX(), (double)direction.getOffsetY(), (double)direction.getOffsetZ())) > 0.0) {
                    for (final double n : CrystalAura.l1I111II1III1l11) {
                        for (final double n2 : CrystalAura.l1I111II1III1l11) {
                            final Vec3d ii1Il11l111II11IIl = II1Il11l111II11IIl(offset, direction, n + this.IIlIIlIII11lIl1lI1, n2 + this.II1111lIl1ll11I1l1l1llII1ll1l);
                            final double squaredDistanceTo = vec3d.squaredDistanceTo(ii1Il11l111II11IIl);
                            if (squaredDistanceTo <= ll1ll1I1lIIII11IlI11l1lIIllll * ll1ll1I1lIIII11IlI11l1lIIllll) {
                                final Rotation l1IIl11lI = l1IIl11lI(vec3d, ii1Il11l111II11IIl);
                                if (!this.II1Il11l111II11IIl(vec3d, l1IIl11lI, Math.sqrt(squaredDistanceTo))) {
                                    double n3 = iii1I1III11II11llllIlII.CosmeticsConfig(l1IIl11lI).lll1lI1llll1IIllIIIII1lll() + ((direction == Direction.UP) ? 0.0 : 2.0) + (Math.abs(n - 0.5) + Math.abs(n2 - 0.5)) * 4.0;
                                    if (box != null && box.raycast(vec3d, vec3d.add(l1IIl11lI.Il1I1llIIIlIlIllllllIIIlI1().multiply(ii11ll1I))).isEmpty()) {
                                        n3 += 6.0;
                                    }
                                    list2.add(new II1Il11l111II11IIl(l1IIl11lI, n3, blockPos, null));
                                }
                            }
                        }
                    }
                }
            }
        }
        return this.l1I1IlllIlI(list2, vec3d, ll1ll1I1lIIII11IlI11l1lIIllll);
    }
    
    private boolean II1Il11l111II11IIl(final Hand hand, final BlockHitResult blockHitResult, final Item item, final long n, final int n2, final boolean b) {
        final int l1I1IlllIlI = Il1Il1llIIl1lIlII11l11ll.l1I1IlllIlI(hand);
        final ActionResult interactBlock = CrystalAura.GC.interactionManager.interactBlock(CrystalAura.GC.player, hand, blockHitResult);
        ++this.lIIl1lIIl1lI1ll;
        final boolean accepted = interactBlock.isAccepted();
        if (accepted && item != null) {
            this.lIl1lIIIllIl11III1l11III111.II1Il11l111II11IIl(n, l1I1IlllIlI, item, n2 + this.l1ll1lIl1llllll1() + 2);
        }
        if ((interactBlock instanceof ActionResult.Success && ((ActionResult.Success)interactBlock).swingSource() == ActionResult.SwingSource.CLIENT) || b) {
            CrystalAura.GC.player.swingHand(hand);
        }
        return accepted;
    }
    
    private static TrackedData<List<ParticleEffect>> lI1lI11II1llI1Il11IlI1() {
        if (!CrystalAura.lIIIllIlIlI1II11Illl) {
            CrystalAura.lIIIllIlIlI1II11Illl = true;
            try {
                for (final Field field : LivingEntity.class.getDeclaredFields()) {
                    if (Modifier.isStatic(field.getModifiers())) {
                        if (field.getType() == TrackedData.class) {
                            field.setAccessible(true);
                            final Object value = field.get(null);
                            if (value instanceof final TrackedData i1llIl111lI) {
                                if (i1llIl111lI.dataType() == TrackedDataHandlerRegistry.PARTICLE_LIST) {
                                    CrystalAura.I1llIl111lI = (TrackedData<List<ParticleEffect>>)i1llIl111lI;
                                    break;
                                }
                            }
                        }
                    }
                }
            }
            catch (final ReflectiveOperationException | RuntimeException ex) {
                CrystalAura.I1llIl111lI = null;
            }
        }
        return CrystalAura.I1llIl111lI;
    }
    
    private void II1Il11l111II11IIl(final long tracers, final BlockPos blockPos) {
        this.lII11I1I1lll11I1l.put(tracers, Math.sqrt(l1I1IlllIlI(CrystalAura.GC.player.getEyePos(), new Box(blockPos))));
    }
    
    private boolean lI1lI111II() {
        final double ll1ll1I1lIIII11IlI11l1lIIllll = this.ll1ll1I1lIIII11IlI11l1lIIllll();
        final Iterator<Long> iterator = this.l1lIIlIllIll111II11I111II.keySet().iterator();
        while (iterator.hasNext()) {
            final BlockPos fromLong = BlockPos.fromLong((long)iterator.next());
            final BlockState blockState = CrystalAura.GC.world.getBlockState(fromLong);
            if (blockState.isOf(Blocks.RESPAWN_ANCHOR) && l1I1IlllIlI(this.I111IIl1l1l, new Box(fromLong)) <= ll1ll1I1lIIII11IlI11l1lIIllll * ll1ll1I1lIIII11IlI11l1lIIllll && ((int)blockState.get((Property)RespawnAnchorBlock.CHARGES) > 0 || this.I1I11lIII111lIll1(0))) {
                return true;
            }
        }
        return false;
    }
    
    private void l1llIlll1IIIIll11l1l11lII(final int n) {
        final ArrayList list = new ArrayList();
        l1lll11l1l l1lll11l1l;
        while ((l1lll11l1l = this.l1lIIlI1II11IIlllI1llI1lI111.poll()) != null) {
            final long iii1II11lIIIl1llIlllIl1 = l1lll11l1l.III1II11lIIIl1llIlllIl1();
            final BlockState state = l1lll11l1l.state();
            final boolean b = l1lll11l1l.lI1I111IlIll1Ill() != null && l1lll11l1l.lI1I111IlIll1Ill().getBlock() == state.getBlock();
            if (!b && !this.lII1Il1l1l.containsKey(iii1II11lIIIl1llIlllIl1) && lIIl11l111lIIl1ll(state) && !this.llI1l1IIlIl1l.isEmpty() && BlockPos.fromLong(iii1II11lIIIl1llIlllIl1).isWithinDistance((Vec3i)CrystalAura.GC.player.getBlockPos(), 5.0)) {
                list.add(iii1II11lIIIl1llIlllIl1);
            }
            if (this.Illl1IllllIllIllII() && (!b || this.lII1Il1l1l.containsKey(iii1II11lIIIl1llIlllIl1)) && BlockPos.fromLong(iii1II11lIIIl1llIlllIl1).isWithinDistance((Vec3i)CrystalAura.GC.player.getBlockPos(), 4.0)) {
                this.Ill111lllI1lI1l1IIIl1.II1Il11l111II11IIl("BLOCK", "%s -> %s%s", CaptchaLogger(BlockPos.fromLong(iii1II11lIIIl1llIlllIl1)), state.isAir() ? "\u0432\u043e\u0437\u0434\u0443\u0445" : Ill111IlI11l(state.getBlock().asItem()), this.lII1Il1l1l.containsKey(iii1II11lIIIl1llIlllIl1) ? " (\u043d\u0430\u0448)" : "");
            }
            if (this.lII1Il1l1l.containsKey(iii1II11lIIIl1llIlllIl1)) {
                if (!state.isReplaceable()) {
                    this.lII1Il1l1l.remove(iii1II11lIIIl1llIlllIl1);
                    this.lIl1lIIIllIl11III1l11III111.ll1IlIIl1l1lI11lI111l(iii1II11lIIIl1llIlllIl1 * 4L + 1L);
                    this.II1Il11l111II11IIl(BlockPos.fromLong(iii1II11lIIIl1llIlllIl1), false, true, n);
                }
                else if (state.isReplaceable()) {
                    this.lII1Il1l1l.remove(iii1II11lIIIl1llIlllIl1);
                    this.lIl1lIIIllIl11III1l11III111.PlayerTickEvent(iii1II11lIIIl1llIlllIl1 * 4L + 1L);
                    final Integer n2 = this.lIIlIIIIll11l11II1II.get(iii1II11lIIIl1llIlllIl1);
                    if (n2 == null || !this.MovementPacketEvent(n2)) {
                        this.IIlllIII1lIllI11lI1l1l1I1Il11.put(iii1II11lIIIl1llIlllIl1, n + 10 + this.Il1II11II1lIIII11I1lII1l);
                        this.II1Il11l111II11IIl(BlockPos.fromLong(iii1II11lIIIl1llIlllIl1), false, false, n);
                    }
                }
            }
            if (state.isOf(Blocks.RESPAWN_ANCHOR) && (int)state.get((Property)RespawnAnchorBlock.CHARGES) > 0) {
                this.lIl1lIIIllIl11III1l11III111.ll1IlIIl1l1lI11lI111l(iii1II11lIIIl1llIlllIl1 * 4L + 2L);
            }
            if (!state.isOf(Blocks.RESPAWN_ANCHOR)) {
                this.l1lIIlIllIll111II11I111II.remove(iii1II11lIIIl1llIlllIl1);
            }
            if (state.isReplaceable()) {
                if (this.IlII1II11II11lII1lIIlI1l.containsKey(iii1II11lIIIl1llIlllIl1) && this.l1ll11111lIlIIIIllIl1IllI1l().contains(BlockPos.fromLong(iii1II11lIIIl1llIlllIl1)) && !this.lII1Il1l1l.containsKey(iii1II11lIIIl1llIlllIl1)) {
                    this.l11l1l11I1I11.put(iii1II11lIIIl1llIlllIl1, n + 40);
                    if (this.Illl1IllllIllIllII()) {
                        this.Ill111lllI1lI1l1IIIl1.II1Il11l111II11IIl("ANTIMINE", "\u0441\u0443\u0440\u0440\u0430\u0443\u043d\u0434 %s \u0432\u044b\u0431\u0438\u0442%s", CaptchaLogger(BlockPos.fromLong(iii1II11lIIIl1llIlllIl1)), this.IlII1II11II11lII1lIIlI1l.containsKey(iii1II11lIIIl1llIlllIl1) ? " (\u0435\u0433\u043e \u043a\u043e\u043f\u0430\u043b\u0438)" : "");
                    }
                }
                this.IlII1II11II11lII1lIIlI1l.remove(iii1II11lIIIl1llIlllIl1);
                this.IIIlI1I1lIlI1l1llII.remove(iii1II11lIIIl1llIlllIl1);
            }
        }
        if (!list.isEmpty() && list.size() <= 3) {
            for (final long n4 : list) {
                if (!this.llI1l1IIlIl1l.stream().anyMatch(iiIlll111l111 -> {
                    final long n4;
                    Vec3d.ofCenter((Vec3i)BlockPos.fromLong(n4));
                    return iiIlll111l111.lII1111IlI1l1I1lI11ll().getEyePos().distanceTo(vec3d) <= 6.0;
                })) {
                    continue;
                }
                this.lll11l1IlIIIlIlI1l1l.put(n4, n + 60);
                if (!this.Illl1IllllIllIllII()) {
                    continue;
                }
                this.Ill111lllI1lI1l1IIIl1.II1Il11l111II11IIl("ENEMY", "\u043f\u043e\u0441\u0442\u0430\u0432\u0438\u043b \u043e\u0441\u043d\u043e\u0432\u0430\u043d\u0438\u0435 %s \u0440\u044f\u0434\u043e\u043c \u0441 \u043d\u0430\u043c\u0438", CaptchaLogger(BlockPos.fromLong(n4)));
            }
        }
        for (final long longValue2 : this.ll1I1lllI1111111) {
            if (this.Ill11l1Ill1lIlIIII111lIIll.remove(longValue2) == null) {
                continue;
            }
            final Integer n3 = this.lII1IIllI111I1III1Ill1I.remove(longValue2);
            this.lIl1lIIIllIl11III1l11III111.PlayerTickEvent(IllI1l1l1(BlockPos.fromLong(longValue2), 0));
            final boolean b2 = n3 != null && this.MovementPacketEvent(n3);
            if (!b2) {
                this.IIlllIII1lIllI11lI1l1l1I1Il11.put(longValue2, n + 4 + this.Il1II11II1lIIII11I1lII1l);
                this.II1Il11l111II11IIl(BlockPos.fromLong(longValue2), true, false, n);
            }
            if (!this.Illl1IllllIllIllII()) {
                continue;
            }
            this.Ill111lllI1lI1l1IIIl1.II1Il11l111II11IIl("FAIL", "\u043a\u0440\u0438\u0441\u0442\u0430\u043b\u043b \u043d\u0430 %s: \u044d\u0445\u043e \u043a\u043b\u0438\u043a\u0430 \u0435\u0441\u0442\u044c, \u0441\u043f\u0430\u0432\u043d\u0430 \u043d\u0435\u0442 \u2014 \u0441\u0435\u0440\u0432\u0435\u0440 \u043e\u0442\u043a\u0430\u0437\u0430\u043b%s", CaptchaLogger(BlockPos.fromLong(longValue2)), b2 ? " (\u043a\u043b\u0438\u043a \u0434\u043e \u043f\u043e\u0434\u0442\u0432\u0435\u0440\u0436\u0434\u0435\u043d\u0438\u044f \u0442\u0435\u043b\u0435\u043f\u043e\u0440\u0442\u0430 \u2014 \u0431\u0435\u0437 \u0447\u0451\u0440\u043d\u043e\u0433\u043e \u0441\u043f\u0438\u0441\u043a\u0430)" : ", \u043e\u0441\u043d\u043e\u0432\u0430\u043d\u0438\u0435 \u0432 \u0447\u0451\u0440\u043d\u044b\u0439 \u0441\u043f\u0438\u0441\u043e\u043a");
        }
        this.ll1I1lllI1111111.clear();
        this.lIlIlII1lI1I1I1l1Il1I1Il1l1.values().retainAll(this.Ill11l1Ill1lIlIIII111lIIll.keySet());
    }
    
    public static float IIIlll111l111(final PlayerEntity playerEntity) {
        float v = playerEntity.getHealth();
        if (v <= 0.0f || Float.isNaN(v)) {
            v = playerEntity.getMaxHealth();
        }
        return v + playerEntity.getAbsorptionAmount();
    }
    
    private String IlIIl1llI1ll() {
        if (CrystalAura.GC.player.isSpectator() || CrystalAura.GC.player.isDead() || CrystalAura.GC.player.hasVehicle()) {
            return "\u043d\u0430\u0431\u043b\u044e\u0434\u0430\u0442\u0435\u043b\u044c / \u043c\u0451\u0440\u0442\u0432 / \u0432 \u0442\u0440\u0430\u043d\u0441\u043f\u043e\u0440\u0442\u0435";
        }
        if (CrystalAura.GC.player.currentScreenHandler != CrystalAura.GC.player.playerScreenHandler) {
            return "\u043e\u0442\u043a\u0440\u044b\u0442 \u043a\u043e\u043d\u0442\u0435\u0439\u043d\u0435\u0440";
        }
        if (this.I1Il1I11lIlllIII1lI1I1IIlI1lII()) {
            return "\u0441\u0435\u0440\u0432\u0435\u0440 \u043b\u0430\u0433\u0430\u0435\u0442 (\u043d\u0435\u0442 WorldTimeUpdate \u0434\u043e\u043b\u044c\u0448\u0435 1.5 \u0441)";
        }
        if (this.lIIIII11lIIlI1l1I1l11.isEnabled() && CrystalAura.GC.player.isUsingItem()) {
            final UseAction useAction = CrystalAura.GC.player.getActiveItem().getUseAction();
            if (useAction == UseAction.EAT || useAction == UseAction.DRINK) {
                return "\u0435\u0434\u0438\u043c/\u043f\u044c\u0451\u043c (\u043f\u0430\u0443\u0437\u0430 \u043f\u0440\u0438 \u0438\u0441\u043f\u043e\u043b\u044c\u0437\u043e\u0432\u0430\u043d\u0438\u0438)";
            }
        }
        if (this.lIl11Il1lIlll1ll1() && CrystalAura.GC.player.isUsingItem()) {
            return "\u0438\u0441\u043f\u043e\u043b\u044c\u0437\u0443\u0435\u043c \u043f\u0440\u0435\u0434\u043c\u0435\u0442 (Grim MultiActions)";
        }
        return FreeCam.Il1II11llI1111llll.isEnabled() ? "FreeCam" : null;
    }
    
    private static boolean lIll1Il1lll111l11l1I1llllI(final PlayerEntity playerEntity) {
        return playerEntity.getOffHandStack().contains(DataComponentTypes.DEATH_PROTECTION) || playerEntity.getMainHandStack().contains(DataComponentTypes.DEATH_PROTECTION);
    }
    
    private boolean I111l1I1IIll1lIlII1() {
        return this.IlII11ll11llIll1IIlIll1ll() || (this.I11IIIlll111llll1I1l.isEnabled() && this.Animation(Items.COBWEB) > 0);
    }
    
    private void l1I1IlllIlI(final Vec3d vec3d, final Rotation iii1I1III11II11llllIlII) {
        for (final EndCrystalEntity endCrystalEntity : CrystalAura.GC.world.getEntitiesByClass((Class)EndCrystalEntity.class, CrystalAura.GC.player.getBoundingBox().expand(this.II11ll1I() + 1.0), endCrystalEntity2 -> endCrystalEntity2.isAlive() && !this.llI1I1llllllIIl1IlIlI1.containsKey(endCrystalEntity2.getId()) && !this.II1Il11l111II11IIl(endCrystalEntity2) && l1I1IlllIlI(vec3d2, endCrystalEntity2.getBoundingBox()) <= n * n)) {
            l11II1IIl1IIlIll1IIl ii1Il11l111II11IIl = this.II1Il11l111II11IIl(endCrystalEntity.getEntityPos(), 6.0f, null, null, true);
            this.II1Il11l111II11IIl(endCrystalEntity, ii1Il11l111II11IIl, (ii1Il11l111II11IIl == null) ? this.lI1lI11Illl : null);
            if (ii1Il11l111II11IIl == null || !ii1Il11l111II11IIl.I1l1I111Il1l1111IIl1Il()) {
                final lIIIlI1III1 ii1Il11l111II11IIl2 = this.II1Il11l111II11IIl(endCrystalEntity, iii1I1III11II11llllIlII);
                if (ii1Il11l111II11IIl2 != null) {
                    this.lllI1I1lllI.add(ii1Il11l111II11IIl2);
                    continue;
                }
            }
            if (ii1Il11l111II11IIl != null) {
                if (!ii1Il11l111II11IIl.I1l1I111Il1l1111IIl1Il() && this.I111I1I1IllI1l1III1Ill1lI != null && ii1Il11l111II11IIl.value() <= this.I111I1I1IllI1l1III1Ill1lI.l1111l1l1l111()) {
                    continue;
                }
                boolean b = ii1Il11l111II11IIl.I1l1I111Il1l1111IIl1Il() && !this.II1Il11l111II11IIl(ii1Il11l111II11IIl, endCrystalEntity.getEntityPos());
                if (b && endCrystalEntity.getBlockPos().down().equals((Object)this.IlIIlI11l11ll1IlIIIlIlI1) && ii1Il11l111II11IIl.III1II1lIIIIl1() < this.Il1lIIl1lII.IlIIl1IIl1IlI1IIl1Il1()) {
                    b = false;
                }
                final Rotation iii1I1III11II11llllIlII2 = (this.l1I1IlllIlI(this.I111IIl1l1l, iii1I1III11II11llllIlII, endCrystalEntity) != null) ? iii1I1III11II11llllIlII : this.II1Il11l111II11IIl(this.I111IIl1l1l, iii1I1III11II11llllIlII, endCrystalEntity);
                if (iii1I1III11II11llllIlII2 == null) {
                    continue;
                }
                if (!b && CrystalAura.GC.player.age - this.II1I1lII1lI11II1.computeIfAbsent(endCrystalEntity.getId(), p0 -> CrystalAura.GC.player.age) > 20) {
                    final float lIll1Il1lll111l11l1I1llllI = this.lIll1Il1lll111l11l1I1llllI(endCrystalEntity.getEntityPos());
                    if (lIll1Il1lll111l11l1I1llllI <= 0.0f) {
                        continue;
                    }
                    if (ii1Il11l111II11IIl.I1II1II1III11Il1() == null) {
                        continue;
                    }
                    ii1Il11l111II11IIl = new l11II1IIl1IIlIll1IIl(ii1Il11l111II11IIl.I1II1II1III11Il1(), lIll1Il1lll111l11l1I1llllI, ii1Il11l111II11IIl.lIIlIlIII1ll11(), lIll1Il1lll111l11l1I1llllI - ii1Il11l111II11IIl.lIIlIlIII1ll11() * 1.2f, true);
                    b = true;
                }
                final lIIIlI1III1 i111I1I1IllI1l1III1Ill1lI = new lIIIlI1III1(I1l11IIlIIIll1l1lI1II.IlllIII1l1Il11IIllI1l1l1l, endCrystalEntity, endCrystalEntity.getBlockPos().down(), iii1I1III11II11llllIlII2, ii1Il11l111II11IIl.III1II1lIIIIl1(), ii1Il11l111II11IIl.lIIlIlIII1ll11(), ii1Il11l111II11IIl.value(), b, ii1Il11l111II11IIl.I1II1II1III11Il1());
                if (b) {
                    this.lllI1I1lllI.add(i111I1I1IllI1l1III1Ill1lI);
                }
                else {
                    this.I111I1I1IllI1l1III1Ill1lI = i111I1I1IllI1l1III1Ill1lI;
                }
            }
        }
        this.II1I1lII1lI11II1.keySet().removeIf(n2 -> CrystalAura.GC.world.getEntityById((int)n2) == null);
        this.lllI1I1lllI.sort(Comparator.comparingDouble(liiIlI1III1 -> -liiIlI1III1.l1111l1l1l111()));
        this.Il1IIIIll1Il1I1llIl = (this.lllI1I1lllI.isEmpty() ? null : this.lllI1I1lllI.getFirst());
    }
    
    private void I1I1l111llllI() {
        if (this.IlIIlI11l11ll1IlIIIlIlI1 != null && IllI1l1l1(CrystalAura.GC.world.getBlockState(this.IlIIlI11l11ll1IlIIIlIlI1))) {
            this.I11llIll11III1lI.UserSearchApi(this.IlIIlI11l11ll1IlIIIlIlI1);
        }
    }
    
    public boolean IlIlIlI11l1l() {
        return this.isEnabled() && CrystalAura.GC.player != null && this.I1IlII1IIllIlIII != -1 && CrystalAura.GC.player.getInventory().getSelectedSlot() == this.I1IlII1IIllIlIII;
    }
    
    private Rotation l1I1IlllIlI(final List<II1Il11l111II11IIl> list, final Vec3d vec3d, final double n) {
        if (list.isEmpty()) {
            return null;
        }
        list.sort(Comparator.comparingDouble(II1Il11l111II11IIl::l1ll1IlIl1I1ll1lII11I1));
        Rotation rotation = null;
        int n2 = 0;
        for (final II1Il11l111II11IIl ii1Il11l111II11IIl : list) {
            final BlockHitResult ii1Il11l111II11IIl2 = this.II1Il11l111II11IIl(vec3d, ii1Il11l111II11IIl.rotation(), n, ii1Il11l111II11IIl.pos());
            if (ii1Il11l111II11IIl2.getType() == HitResult.Type.BLOCK && !ii1Il11l111II11IIl2.isInsideBlock() && ii1Il11l111II11IIl2.getBlockPos().equals((Object)ii1Il11l111II11IIl.pos()) && (ii1Il11l111II11IIl.l1llIlI1IlI1I111Ill1111() == null || ii1Il11l111II11IIl2.getSide() == ii1Il11l111II11IIl.l1llIlI1IlI1I111Ill1111())) {
                if (this.II1llll1I1llIlllI != null && this.II1Il11l111II11IIl(vec3d, ii1Il11l111II11IIl.rotation(), vec3d.distanceTo(ii1Il11l111II11IIl2.getPos()))) {
                    continue;
                }
                if (rotation == null) {
                    rotation = ii1Il11l111II11IIl.rotation();
                }
                if (this.II1Il11l111II11IIl(ii1Il11l111II11IIl.rotation(), ii1Il11l111II11IIl.pos(), ii1Il11l111II11IIl.l1llIlI1IlI1I111Ill1111())) {
                    return ii1Il11l111II11IIl.rotation();
                }
                if (++n2 >= 6) {
                    break;
                }
                continue;
            }
        }
        return rotation;
    }
    
    private boolean round(final l1IIl11lI l1IIl11lI, final lIIIlI1III1 liiIlI1III1) {
        return false;
    }
    
    private boolean llII111I1IllIlIl1Illl() {
        final int n = this.IIl11l1Il11Il - CrystalAura.GC.player.age;
        return n > 0 && n <= 1200;
    }
    
    private int Animation(final Item item) {
        int n = 0;
        for (int i = 0; i < CrystalAura.GC.player.getInventory().size(); ++i) {
            final ItemStack stack = CrystalAura.GC.player.getInventory().getStack(i);
            if (stack.isOf(item)) {
                n += stack.getCount();
            }
        }
        return n;
    }
    
    private void II1llI11Il1lI1l11I111IllllI111() {
        final double ii11ll1I = this.II11ll1I();
        for (final IIIlll111l111 iiIlll111l111 : this.llI1l1IIlIl1l) {
            final PlayerEntity lii1111IlI1l1I1lI11ll = iiIlll111l111.lII1111IlI1l1I1lI11ll();
            final l1IIIIl1lII1IlIIIll1 l1IIIIl1lII1IlIIIll1 = this.I111111I11I1llI1Ill1l11l.get(lii1111IlI1l1I1lI11ll.getId());
            final Box li1IlIl1I11II111l11l = this.lI1IlIl1I11II111l11l(lii1111IlI1l1I1lI11ll);
            if (l1IIIIl1lII1IlIIIll1 != null && lii1111IlI1l1I1lI11ll.isOnGround() && !l1IIIIl1lII1IlIIIll1.IlI11I1Il11(CrystalAura.GC.player.age) && iiIlll111l111.lIl11lII1IlI1I() <= 10 && this.II1Il11l111II11IIl(lii1111IlI1l1I1lI11ll, l1IIIIl1lII1IlIIIll1) < 0.0f) {
                if (l1I1IlllIlI(this.I111IIl1l1l, li1IlIl1I11II111l11l) > ii11ll1I * ii11ll1I) {
                    continue;
                }
                final Vec3d l1lll11l1l = this.l1lll11l1l(lii1111IlI1l1I1lI11ll, l1IIIIl1lII1IlIIIll1.lIlI1Il11());
                if (l1lll11l1l == null) {
                    continue;
                }
                if (l1lll11l1l.y < 0.15) {
                    continue;
                }
                final Box[] ii1Il11l111II11IIl = this.II1Il11l111II11IIl(lii1111IlI1l1I1lI11ll, li1IlIl1I11II111l11l, l1lll11l1l, 14);
                final float l1lIlI1llI = this.l1lIlI1llI();
                final int l11II1IIl1IIlIll1IIl = this.l11II1IIl1IIlIll1IIl(lii1111IlI1l1I1lI11ll);
                for (final EndCrystalEntity iii11lIlIIll : CrystalAura.GC.world.getEntitiesByClass((Class)EndCrystalEntity.class, li1IlIl1I11II111l11l.expand(6.0), endCrystalEntity -> endCrystalEntity.isAlive() && !this.llI1I1llllllIIl1IlIlI1.containsKey(endCrystalEntity.getId()))) {
                    if (l1I1IlllIlI(this.I111IIl1l1l, iii11lIlIIll.getBoundingBox()) > ii11ll1I * ii11ll1I) {
                        continue;
                    }
                    final Vec3d entityPos = iii11lIlIIll.getEntityPos();
                    final float ii1Il11l111II11IIl2 = II1Il11l111II11IIl(iiIlll111l111, this.I11llIll11III1lI.II1Il11l111II11IIl(entityPos, 6.0f, (LivingEntity)lii1111IlI1l1I1lI11ll, li1IlIl1I11II111l11l, null, null));
                    float max = 0.0f;
                    for (int i = 2; i < ii1Il11l111II11IIl.length; ++i) {
                        final float n = this.I11llIll11III1lI.l1I1IlllIlI(entityPos, 6.0f, (LivingEntity)lii1111IlI1l1I1lI11ll, ii1Il11l111II11IIl[i], null, null) - ((i + l11II1IIl1IIlIll1IIl < 10) ? l1lIlI1llI : 0.0f);
                        max = Math.max(max, (n <= 0.0f) ? 0.0f : II1Il11l111II11IIl(iiIlll111l111, this.I11llIll11III1lI.IllI1l1l1((LivingEntity)lii1111IlI1l1I1lI11ll, n)));
                    }
                    final float lii1l1l1llII1llI = max - ii1Il11l111II11IIl2;
                    if (max < this.lIIlI11I1Il1l1Il.IlIIl1IIl1IlI1IIl1Il1() || lii1l1l1llII1llI < 4.0f || lii1l1l1llII1llI <= this.lII1l1l1llII1llI) {
                        continue;
                    }
                    final Vec3d vec3d = new Vec3d(MathHelper.clamp(this.I111IIl1l1l.x, li1IlIl1I11II111l11l.minX + 0.05, li1IlIl1I11II111l11l.maxX - 0.05), MathHelper.clamp(this.I111IIl1l1l.y, li1IlIl1I11II111l11l.minY + 0.2, li1IlIl1I11II111l11l.maxY - 0.2), MathHelper.clamp(this.I111IIl1l1l.z, li1IlIl1I11II111l11l.minZ + 0.05, li1IlIl1I11II111l11l.maxZ - 0.05));
                    this.l1l11Il1l1l1llll1lI1I = lii1111IlI1l1I1lI11ll;
                    this.IIIIlII1l11IIIIIlIll11Il1lI1l1 = l1IIl11lI(this.I111IIl1l1l, vec3d);
                    this.lII1l1l1llII1llI = lii1l1l1llII1llI;
                    this.III11lIlIIll = iii11lIlIIll;
                }
            }
        }
    }
    
    private boolean lIll1Il1lll111l11l1I1llllI(final BlockPos blockPos) {
        final Box boundingBox = CrystalAura.GC.player.getBoundingBox();
        return boundingBox.intersects(new Box(blockPos).contract(0.001)) && blockPos.getY() == BlockPos.ofFloored(boundingBox.getCenter().x, boundingBox.minY + 0.5, boundingBox.getCenter().z).getY();
    }
    
    private boolean l11II1IIl1IIlIll1IIl(final BlockPos blockPos) {
        final Box box = new Box(blockPos);
        for (final IIIlll111l111 iiIlll111l111 : this.llI1l1IIlIl1l) {
            if (iiIlll111l111.I11I1lI11l1lIll1I1llI1I11Ill().intersects(box) || iiIlll111l111.IlI11I1ll1lII1I().intersects(box) || this.lI1IlIl1I11II111l11l(iiIlll111l111.lII1111IlI1l1I1lI11ll()).intersects(box)) {
                return true;
            }
        }
        return false;
    }
    
    private boolean lII11l11I1lIl11II11II1Il1lll(final int liii1Il1lllIlIIII1I) {
        final double illl11llI1I1Il1l = this.Illl11llI1I1Il1l();
        final ItemStack mainHandStack = CrystalAura.GC.player.getMainHandStack();
        if (this.CloudSocial(mainHandStack) && !this.CloudPresence(mainHandStack)) {
            return true;
        }
        final boolean b = illl11llI1I1Il1l + II1Il11I11lIlII1I1l11lIlIIl1l(mainHandStack) > 0.0 && !this.CloudPresence(mainHandStack);
        if (b && this.l1IlI1lll(liii1Il1lllIlIIII1I) >= 2) {
            this.lIII1Il1lllIlIIII1I = liii1Il1lllIlIIII1I;
            return true;
        }
        final int li1I1l1lll = this.lI1I1l1lll();
        if (li1I1l1lll != -1 && this.ll1I1II1Il(li1I1l1lll) != null) {
            return true;
        }
        if (b) {
            this.lIII1Il1lllIlIIII1I = liii1Il1lllIlIIII1I;
            this.I1I111llII1IIlll11I = "\u043f\u043e\u0434 Weakness: \u043e\u0440\u0443\u0436\u0438\u0435 \u0432 \u0440\u0443\u043a\u0435 \u043c\u0435\u043d\u044c\u0448\u0435 \u0442\u0438\u043a\u0430 \u0441\u0435\u0440\u0432\u0435\u0440\u0430 \u2014 \u0436\u0434\u0451\u043c \u043c\u043e\u0434\u0438\u0444\u0438\u043a\u0430\u0442\u043e\u0440 \u0443\u0440\u043e\u043d\u0430";
            return false;
        }
        final int li11II1lI11llI1I1lIIl = this.lI11II1lI11llI1I1lIIl(true);
        if (li11II1lI11llI1I1lIIl == -1) {
            this.I1I111llII1IIlll11I = "\u043f\u043e\u0434 Weakness \u043d\u0435\u0447\u0435\u043c \u0441\u043b\u043e\u043c\u0430\u0442\u044c \u043a\u0440\u0438\u0441\u0442\u0430\u043b\u043b (\u043d\u0435\u0442 Sharpness \u0438 \u043e\u0440\u0443\u0436\u0438\u044f \u0441\u0438\u043b\u044c\u043d\u0435\u0435 Weakness)";
            return false;
        }
        if (!this.l1I1IllI11III11llIlIl1Ill()) {
            this.I1I111llII1IIlll11I = "\u043f\u043e\u0434 Weakness: \u043e\u0440\u0443\u0436\u0438\u0435 \u0432 \u0440\u0443\u043a\u0443 \u0432\u0437\u044f\u0442\u044c \u043d\u0435\u043b\u044c\u0437\u044f (\u0440\u0435\u0436\u0438\u043c \u0441\u0432\u0430\u043f\u0430 / \u043b\u0438\u043c\u0438\u0442 KEEP / \u0440\u0443\u0447\u043d\u043e\u0439 \u0441\u043b\u043e\u0442 / \u043a\u043e\u043f\u0430\u0435\u043c)";
            return false;
        }
        this.ClientTickEvent(li11II1lI11llI1I1lIIl);
        this.lIII1Il1lllIlIIII1I = liii1Il1lllIlIIII1I;
        this.I1I111llII1IIlll11I = "\u043f\u043e\u0434 Weakness: \u0431\u0435\u0440\u0451\u043c " + Ill111IlI11l(CrystalAura.GC.player.getInventory().getStack(li11II1lI11llI1I1lIIl).getItem()) + " \u0432 \u0440\u0443\u043a\u0443, \u0443\u0434\u0430\u0440\u0438\u043c \u0447\u0435\u0440\u0435\u0437 \u0442\u0438\u043a \u0441\u0435\u0440\u0432\u0435\u0440\u0430";
        return false;
    }
    
    public void ll11II1I1l1(final int n) {
        this.llIIl1I1IlII1l1lII11I1IIll.set(this.llIIl1I1IlII1l1lII11I1IIll.getValues().get(n).getKey());
    }
    
    private boolean ll1lIll1II1I11l1lI() {
        return AutoTotem.l1ll11lllIlIlll1l11I1II1lll.isEnabled() && AutoTotem.l1ll11lllIlIlll1l11I1II1lll.llIlllI1l1lIllI1Il1l();
    }
    
    private boolean SkullItemFilter(final BlockPos blockPos) {
        if (!blockPos.equals((Object)this.lIIlI1lll1IlllI)) {
            return this.II1Il11l111II11IIl(blockPos, CrystalAura.GC.world.getBlockState(blockPos), this.IllI111l1lIlIIIl()) * this.PreRenderTickEvent(this.I1111I1ll11lI1lII1I11111) >= 1.0f;
        }
        final double n = this.l1lIIl1IlI1IIII1llIII1l1lI(System.currentTimeMillis()) + 20.0;
        return n < 25.0 || this.lII1lI1II1I1II + n <= 700.0;
    }
    
    private static String I1I1lI111lII1(final Entity entity) {
        if (entity == null) {
            return "?";
        }
        return entity.getName().getString() + "#" + entity.getId();
    }
    
    private boolean lIlll11IlII11II() {
        return this.lIIl1lIIl1lI1ll < this.IIIl111II11l1IllI1Il1lIIl1l1lI.Illll1Illl1lll111II1lIIl();
    }
    
    private boolean NetRegionManager(final int n, final int n2) {
        final int ll1II1II1I1111l11 = this.ll1II1II1I1111l11;
        return ll1II1II1I1111l11 != Integer.MIN_VALUE && n - ll1II1II1I1111l11 >= -1 && n - ll1II1II1I1111l11 <= n2;
    }
    
    private boolean II1Il11l111II11IIl(final lIIIlI1III1 liiIlI1III1, final BlockHitResult blockHitResult, final int n) {
        final BlockState blockState = CrystalAura.GC.world.getBlockState(liiIlI1III1.pos());
        if (!blockState.isOf(Blocks.RESPAWN_ANCHOR) || (int)blockState.get((Property)RespawnAnchorBlock.CHARGES) >= 4) {
            return false;
        }
        final int intValue = (int)blockState.get((Property)RespawnAnchorBlock.CHARGES);
        final boolean i1lIIII1III1lIlIl1l = this.I1lIIII1III1lIlIl1l(intValue, true);
        if (!liiIlI1III1.I1l1I111Il1l1111IIl1Il() || liiIlI1III1.lIIlIlIII1ll11() >= this.l1III11lIIlII1Il1IlIl() || (!i1lIIII1III1lIlIl1l && !this.Ill1I111I1l1(intValue))) {
            this.lII11l11111lI11llI = (liiIlI1III1.I1l1I111Il1l1111IIl1Il() ? ((liiIlI1III1.lIIlIlIII1ll11() >= this.l1III11lIIlII1Il1IlIl()) ? "\u044f\u043a\u043e\u0440\u044c: \u0432\u0437\u0440\u044b\u0432 \u043f\u043e \u043d\u0430\u043c \u043b\u0435\u0442\u0430\u043b\u0435\u043d \u2014 \u043d\u0435 \u0437\u0430\u0440\u044f\u0436\u0430\u0435\u043c" : "\u044f\u043a\u043e\u0440\u044c: \u0432\u0437\u0440\u044b\u0432 \u0437\u0430 \u0437\u0430\u0440\u044f\u0434\u043e\u043c \u043d\u0435\u0432\u043e\u0437\u043c\u043e\u0436\u0435\u043d \u043d\u0438 \u0441\u0435\u0439\u0447\u0430\u0441, \u043d\u0438 \u0441\u043b\u0435\u0434\u0443\u044e\u0449\u0438\u043c \u0442\u0438\u043a\u043e\u043c (\u043f\u0440\u0438\u0441\u0435\u0434 / \u0441\u0432\u0435\u0442\u043e\u043a\u0430\u043c\u0435\u043d\u044c \u0432 \u043b\u0435\u0432\u043e\u0439 / \u043d\u0435\u0447\u0435\u043c \u043a\u043b\u0438\u043a\u043d\u0443\u0442\u044c / \u0441\u0432\u0430\u043f)") : "\u044f\u043a\u043e\u0440\u044c: \u043f\u043b\u0430\u043d \u043d\u0435 \u0433\u043e\u0442\u043e\u0432 \u2014 \u0432\u043f\u0440\u043e\u043a \u043d\u0435 \u0437\u0430\u0440\u044f\u0436\u0430\u0435\u043c");
            return false;
        }
        final Hand ii1Il11l111II11IIl = this.II1Il11l111II11IIl(itemStack -> itemStack.isOf(Items.GLOWSTONE), true);
        if (ii1Il11l111II11IIl == null) {
            return false;
        }
        if (!this.II1Il11l111II11IIl(ii1Il11l111II11IIl, blockHitResult, Items.GLOWSTONE, IllI1l1l1(liiIlI1III1.pos(), 2), n, true)) {
            this.lII11l11111lI11llI = "\u044f\u043a\u043e\u0440\u044c: \u043a\u043b\u0438\u0435\u043d\u0442 \u043d\u0435 \u043f\u0440\u0438\u043d\u044f\u043b \u0437\u0430\u0440\u044f\u0434";
            return false;
        }
        this.l1lIIlIllIll111II11I111II.put(liiIlI1III1.pos().asLong(), n + 100);
        if (this.Illl1IllllIllIllII()) {
            this.Ill111lllI1lI1l1IIIl1.II1Il11l111II11IIl("ANCHOR", "\u0437\u0430\u0440\u044f\u0434\u0438\u043b\u0438 \u044f\u043a\u043e\u0440\u044c %s (\u0431\u044b\u043b\u043e \u0437\u0430\u0440\u044f\u0434\u043e\u0432 %range), \u0432\u0437\u0440\u044b\u0432 %s", CaptchaLogger(liiIlI1III1.pos()), intValue, i1lIIII1III1lIlIl1l ? "\u044d\u0442\u0438\u043c \u0436\u0435 \u0442\u0438\u043a\u043e\u043c" : "\u0441\u043b\u0435\u0434\u0443\u044e\u0449\u0438\u043c \u0442\u0438\u043a\u043e\u043c");
        }
        return true;
    }
    
    private boolean IlllI1llllII1II111IlI(final int i) {
        final int selectedSlot = CrystalAura.GC.player.getInventory().getSelectedSlot();
        final int n = (this.lIlI1I1l11111llIlllII1 != -1) ? this.lIlI1I1l11111llIlllII1 : selectedSlot;
        if (n == i) {
            return true;
        }
        if (selectedSlot != i && (!this.ll1IlllI1l() || this.lIll1IIlI1IIIlI() || (this.lIl11Il1lIlll1ll1() && this.llIl1IlIlI1()))) {
            return false;
        }
        if (this.lI111lIl1IIl111Il1 == -1) {
            this.lI111lIl1IIl111Il1 = n;
        }
        if (selectedSlot != i) {
            CrystalAura.GC.player.getInventory().setSelectedSlot(i);
            CrystalAura.GC.interactionManager.syncSelectedSlot();
            ++this.lI1l111ll1IlI11IIllI1I;
            this.IllIlIlllI1IlII1 = i;
        }
        this.IlIIIl1IIIlIIl1 = i;
        if (this.lIlI1I1l11111llIlllII1 != -1) {
            this.lIlI1I1l11111llIlllII1 = i;
        }
        if (this.Illl1IllllIllIllII()) {
            this.Ill111lllI1lI1l1IIIl1.II1Il11l111II11IIl("SWAP", "\u043a\u0438\u0440\u043a\u0443 \u0432 \u0440\u0443\u043a\u0443 \u043d\u0430 \u043a\u043e\u043f\u0430\u043d\u0438\u0435: \u0441\u043b\u043e\u0442 %range -> %range", n, i);
        }
        return true;
    }
    
    private Box II1Il11l111II11IIl(final PlayerEntity playerEntity, final Box box, final Vec3d vec3d, final boolean b, final int n) {
        Box offset = box;
        double x = vec3d.x;
        double n2 = (b && vec3d.y <= 0.0) ? -0.0784 : vec3d.y;
        double z = vec3d.z;
        if (Math.hypot(x, z) < 0.03) {
            x = 0.0;
            z = 0.0;
        }
        for (int i = 0; i < n; ++i) {
            final Vec3d adjustMovementForCollisions = Entity.adjustMovementForCollisions((Entity)playerEntity, new Vec3d(x, n2, z), offset, (World)CrystalAura.GC.world, (List)List.of());
            final boolean b2 = n2 < 0.0 && adjustMovementForCollisions.y > n2 + 1.0E-4;
            final boolean b3 = n2 > 0.0 && adjustMovementForCollisions.y < n2 - 1.0E-4;
            if (Math.abs(adjustMovementForCollisions.x - x) > 1.0E-4) {
                x = 0.0;
            }
            if (Math.abs(adjustMovementForCollisions.z - z) > 1.0E-4) {
                z = 0.0;
            }
            offset = offset.offset(adjustMovementForCollisions);
            n2 = (b2 ? -0.0784 : (((b3 ? 0.0 : n2) - 0.08) * 0.98));
        }
        return offset;
    }
    
    private float II1Il11l111II11IIl(final IIIlll111l111 iiIlll111l111, final Vec3d vec3d, final float n, final Box box, final BlockPos blockPos, final BlockPos blockPos2, final int n2, final boolean b) {
        final boolean b2 = this.I1I1IIIlIlIIlll1l1l1Il1l1.isEnabled() && !b;
        float max = 0.0f;
        if (b2) {
            max = ((iiIlll111l111.lIl11lII1IlI1I() - n2 - (this.Il1II11II1lIIII11I1lII1l + 1) / 2 > 10) ? iiIlll111l111.l1lll1I1l1l1llIIIIIlIIIlI1() : 0.0f);
            final l1IIIIl1lII1IlIIIll1 l1IIIIl1lII1IlIIIll1 = this.I111111I11I1llI1Ill1l11l.get(iiIlll111l111.lII1111IlI1l1I1lI11ll().getId());
            if (l1IIIIl1lII1IlIIIll1 != null && l1IIIIl1lII1IlIIIll1.IllI1IIIllIll111l(CrystalAura.GC.player.age + n2)) {
                max = Math.max(max, l1IIIIl1lII1IlIIIll1.l1ll111lI1I1IIll11111);
            }
            if (max > 0.0f && !iiIlll111l111.lII1111IlI1l1I1lI11ll().isUsingItem() && this.I11llIll11III1lI.l1I1IlllIlI(vec3d, n, (LivingEntity)iiIlll111l111.lII1111IlI1l1I1lI11ll(), box) <= max) {
                return 0.0f;
            }
        }
        final float l1I1IlllIlI = this.I11llIll11III1lI.l1I1IlllIlI(vec3d, n, (LivingEntity)iiIlll111l111.lII1111IlI1l1I1lI11ll(), box, blockPos, blockPos2);
        float n3 = l1I1IlllIlI - this.II1Il11l111II11IIl(iiIlll111l111.lII1111IlI1l1I1lI11ll(), vec3d, l1I1IlllIlI, n2);
        if (n3 <= 0.0f) {
            return 0.0f;
        }
        if (b2) {
            n3 -= max;
            if (n3 <= 0.0f) {
                return 0.0f;
            }
        }
        return II1Il11l111II11IIl(iiIlll111l111, this.I11llIll11III1lI.IllI1l1l1((LivingEntity)iiIlll111l111.lII1111IlI1l1I1lI11ll(), n3));
    }
    
    private lIIIlI1III1 l1IIIIl1lII1IlIIIll1(final Rotation iii1I1III11II11llllIlII) {
        this.llIl1IlIl111lI1I1I11l1 = null;
        if (this.l1lIIlIllIll111II11I111II.isEmpty()) {
            return null;
        }
        this.l1lIIlIllIll111II11I111II.keySet().removeIf(n2 -> !CrystalAura.GC.world.getBlockState(BlockPos.fromLong((long)n2)).isOf(Blocks.RESPAWN_ANCHOR));
        if (!this.llIlIllIl1111111lIl1I1l1()) {
            return null;
        }
        final double ll1ll1I1lIIII11IlI11l1lIIllll = this.ll1ll1I1lIIII11IlI11l1lIIllll();
        final Box box = (this.II1ll1l11lllIIl != null) ? this.II1ll1l11lllIIl : CrystalAura.GC.player.getBoundingBox();
        lIIIlI1III1 liiIlI1III1 = null;
        for (final long longValue : this.l1lIIlIllIll111II11I111II.keySet()) {
            final BlockPos fromLong = BlockPos.fromLong(longValue);
            final int intValue = (int)CrystalAura.GC.world.getBlockState(fromLong).get((Property)RespawnAnchorBlock.CHARGES);
            final I1l11IIlIIIll1l1lI1II i1l11IIlIIIll1l1lI1II = (intValue == 0) ? null : this.Illl1IlIlI1Il11ll11(intValue);
            if (i1l11IIlIIIll1l1lI1II != null && (i1l11IIlIIIll1l1lI1II != I1l11IIlIIIll1l1lI1II.IlII111lIIIll1Il1lIlll || this.I1I11lIII111lIll1(intValue)) && !this.I1l1llll1llIlIl1II11II(fromLong) && (!this.ll11I111lI1l() || !this.lII1Il1l1l.containsKey(longValue))) {
                if (l1I1IlllIlI(this.I111IIl1l1l, new Box(fromLong)) > ll1ll1I1lIIII11IlI11l1lIIllll * ll1ll1I1lIIII11IlI11l1lIIllll) {
                    continue;
                }
                final Vec3d ofCenter = Vec3d.ofCenter((Vec3i)fromLong);
                l11II1IIl1IIlIll1IIl ii1Il11l111II11IIl = this.II1Il11l111II11IIl(ofCenter, 5.0f, fromLong, null, true);
                float n;
                float value;
                if (ii1Il11l111II11IIl != null && ii1Il11l111II11IIl.I1l1I111Il1l1111IIl1Il()) {
                    n = ii1Il11l111II11IIl.lIIlIlIII1ll11();
                    value = ii1Il11l111II11IIl.value();
                }
                else {
                    if (!this.IlIlII1l1lI1I1l1III1llllI1111(fromLong)) {
                        continue;
                    }
                    n = this.I11llIll11III1lI.II1Il11l111II11IIl(ofCenter, 5.0f, (LivingEntity)CrystalAura.GC.player, box, fromLong, null);
                    if (n > this.IIl1l1llIlIll11II11I1.IlIIl1IIl1IlI1IIl1Il1()) {
                        continue;
                    }
                    if (this.II1Il11l111II11IIl(ofCenter, fromLong)) {
                        continue;
                    }
                    value = -n * this.Il1Il11IIl1lIII1();
                    ii1Il11l111II11IIl = null;
                }
                if (n >= this.l1III11lIIlII1Il1IlIl() || !this.lIllllII11IIIll11I(n)) {
                    continue;
                }
                if (liiIlI1III1 != null && value <= liiIlI1III1.l1111l1l1l111()) {
                    continue;
                }
                final Rotation ii1Il11l111II11IIl2 = this.II1Il11l111II11IIl(i1l11IIlIIIll1l1lI1II, fromLong, this.I111IIl1l1l, iii1I1III11II11llllIlII);
                if (ii1Il11l111II11IIl2 == null) {
                    continue;
                }
                liiIlI1III1 = new lIIIlI1III1(i1l11IIlIIIll1l1lI1II, null, fromLong.toImmutable(), ii1Il11l111II11IIl2, (ii1Il11l111II11IIl == null) ? 0.0f : ii1Il11l111II11IIl.III1II1lIIIIl1(), n, value, true, (ii1Il11l111II11IIl == null) ? this.I1lI1ll1lII1II1l1Il1IlIll1() : ii1Il11l111II11IIl.I1II1II1III11Il1());
            }
        }
        if (liiIlI1III1 != null) {
            this.llIl1IlIl111lI1I1I11l1 = liiIlI1III1.pos();
            if (this.Illl1IllllIllIllII()) {
                this.Ill111lllI1lI1l1IIIl1.II1Il11l111II11IIl("ANCHOR", "\u043d\u0430\u0448 \u0437\u0430\u0440\u044f\u0436\u0435\u043d\u043d\u044b\u0439 \u044f\u043a\u043e\u0440\u044c %s \u2014 \u0432\u0437\u0440\u044b\u0432\u0430\u0435\u043c \u0432\u043d\u0435 \u043e\u0447\u0435\u0440\u0435\u0434\u0438: \u0443\u0440\u043e\u043d %.1f \u043f\u043e %s, \u043f\u043e \u043d\u0430\u043c %.1f", CaptchaLogger(liiIlI1III1.pos()), liiIlI1III1.III1II1lIIIIl1(), I1I1lI111lII1((Entity)liiIlI1III1.I1II1II1III11Il1()), liiIlI1III1.lIIlIlIII1ll11());
            }
        }
        return liiIlI1III1;
    }
    
    private Item I1IlIl1lII1I() {
        for (final Item item : new Item[] { Items.CRYING_OBSIDIAN, Items.ENDER_CHEST, Items.OBSIDIAN }) {
            if (this.IllI1l1l1(itemStack -> itemStack.isOf(item2))) {
                return item;
            }
        }
        return null;
    }
    
    private boolean llIl1IlIlI1() {
        return this.Ill111111l1 || this.lI11Il11IlI || this.l11I1lI111IlIIlIlI11;
    }
    
    private Rotation I1I1lI111lII1(final Vec3d vec3d) {
        if (this.I1IIIII11I1II111l1Il11 == null || this.Ill11l1Ill1lIlIIII111lIIll.isEmpty()) {
            return null;
        }
        if (this.ll11111lI1I1111llIll != null && this.ll11111lI1I1111llIll.I1l1I111Il1l1111IIl1Il()) {
            final Rotation ilI1l11I1I11IlI1I = this.IlI1l11I1I11IlI1I();
            for (final long longValue : this.Ill11l1Ill1lIlIIII111lIIll.keySet()) {
                if (longValue == this.ll11111lI1I1111llIll.pos().asLong()) {
                    continue;
                }
                this.II1llll1I1llIlllI = NetRegionManager(BlockPos.fromLong(longValue));
                Rotation ii1Il11l111II11IIl;
                try {
                    ii1Il11l111II11IIl = this.II1Il11l111II11IIl(this.ll11111lI1I1111llIll.IIIIIllllllI1I1l111(), this.ll11111lI1I1111llIll.pos(), this.I111IIl1l1l, ilI1l11I1I11IlI1I);
                }
                finally {
                    this.II1llll1I1llIlllI = null;
                }
                if (ii1Il11l111II11IIl != null) {
                    return ii1Il11l111II11IIl;
                }
            }
            if (this.PreRenderTickEvent(this.IIlII1lIl1ll1IIIlI) > this.Il1II11II1lIIII11I1lII1l + 1 || lIIl11l111lIIl1ll(this.ll11111lI1I1111llIll.IIIIIllllllI1I1l111())) {
                return null;
            }
        }
        final Vec3d add = vec3d.add(this.I1IIIII11I1II111l1Il11.Il1I1llIIIlIlIllllllIIIlI1().multiply(this.II11ll1I()));
        final Iterator<Long> iterator2 = this.Ill11l1Ill1lIlIIII111lIIll.keySet().iterator();
        while (iterator2.hasNext()) {
            if (NetRegionManager(BlockPos.fromLong((long)iterator2.next())).raycast(vec3d, add).isPresent()) {
                return this.I1IIIII11I1II111l1Il11;
            }
        }
        return null;
    }
    
    private boolean I1lIIII1III1lIlIl1l(final int n, final boolean b) {
        final int PostRenderTickEvent = this.PostRenderTickEvent(n);
        return PostRenderTickEvent >= 0 && this.IIIl111II11l1IllI1Il1lIIl1l1lI.Illll1Illl1lll111II1lIIl() - (b ? this.lIIl1lIIl1lI1ll : 0) >= 2 && this.l1IIl11lI(PostRenderTickEvent, b);
    }
    
    private lIIIlI1III1 II1Il11l111II11IIl(final List<IIl1IlII1III1IIl1IIl> list, final Rotation iii1I1III11II11llllIlII) {
        final int age = CrystalAura.GC.player.age;
        if (this.IlIII1lIlll1l111111llII1lIlll != null && (age > this.lI1lll1IIl11lII1l || age < this.lI1lll1IIl11lII1l - 400 || IllI1l1l1(CrystalAura.GC.world.getBlockState(this.IlIII1lIlll1l111111llII1lIlll)) || this.I1II1IllIlIII1I1lIll11I == null || !this.I1II1IllIlIII1I1lIll11I.isAlive())) {
            this.IlIII1lIlll1l111111llII1lIlll = null;
        }
        if (this.IlIII1lIlll1l111111llII1lIlll == null) {
            for (final IIl1IlII1III1IIl1IIl il1IlII1III1IIl1IIl : list) {
                final l11II1IIl1IIlIll1IIl i111IIlIl1I1l1 = il1IlII1III1IIl1IIl.I111IIlIl1I1l1();
                final l1IIl11lI llII1ll1l1l1Ill1lIllIlI = il1IlII1III1IIl1IIl.llII1ll1l1l1Ill1lIllIlI();
                if (i111IIlIl1I1l1.I1l1I111Il1l1111IIl1Il() && llII1ll1l1l1Ill1lIllIlI.IIIIIllllllI1I1l111() != I1l11IIlIIIll1l1lI1II.ll1I1IIl111llIIl1lIllII1I11l1) {
                    if (i111IIlIl1I1l1.III1II1lIIIIl1() < this.lIIlI11I1Il1l1Il.IlIIl1IIl1IlI1IIl1Il1() && !this.II1Il11l111II11IIl(i111IIlIl1I1l1)) {
                        continue;
                    }
                    final BlockPos l1I1IlllIlI = this.l1I1IlllIlI(llII1ll1l1l1Ill1lIllIlI);
                    if (l1I1IlllIlI == null) {
                        continue;
                    }
                    final int l1I1IlllIlI2 = this.l1I1IlllIlI(l1I1IlllIlI, CrystalAura.GC.world.getBlockState(l1I1IlllIlI));
                    if (l1I1IlllIlI2 <= 0 || (l1I1IlllIlI2 > 2 && !this.lIIIlI1III1(i111IIlIl1I1l1.I1II1II1III11Il1()))) {
                        continue;
                    }
                    if (l1I1IlllIlI2 > 10 && i111IIlIl1I1l1.III1II1lIIIIl1() < this.Il1lIIl1lII.IlIIl1IIl1IlI1IIl1Il1()) {
                        continue;
                    }
                    this.IlIII1lIlll1l111111llII1lIlll = l1I1IlllIlI;
                    this.lI1lll1IIl11lII1l = age + l1I1IlllIlI2 + 20;
                    this.I1III11ll1I11 = i111IIlIl1I1l1.III1II1lIIIIl1();
                    this.I11I1IllIIllII1ll1l11I1 = i111IIlIl1I1l1.lIIlIlIII1ll11();
                    this.I1II1IllIlIII1I1lIll11I = i111IIlIl1I1l1.I1II1II1III11Il1();
                    if (this.Illl1IllllIllIllII()) {
                        this.Ill111lllI1lI1l1IIIl1.II1Il11l111II11IIl("BREACH", "%s %s \u0437\u0430\u043a\u0440\u044b\u0442 \u0441\u0442\u0435\u043d\u043e\u0439 \u2014 \u043a\u043e\u043f\u0430\u0435\u043c %s (%range \u0442) \u0440\u0430\u0434\u0438 %.1f \u043f\u043e %s", llII1ll1l1l1Ill1lIllIlI.IIIIIllllllI1I1l111(), CaptchaLogger(llII1ll1l1l1Ill1lIllIlI.pos()), CaptchaLogger(l1I1IlllIlI), l1I1IlllIlI2, i111IIlIl1I1l1.III1II1lIIIIl1(), I1I1lI111lII1((Entity)i111IIlIl1I1l1.I1II1II1III11Il1()));
                        break;
                    }
                    break;
                }
            }
        }
        if (this.IlIII1lIlll1l111111llII1lIlll == null) {
            return null;
        }
        final Rotation ii1Il11l111II11IIl = this.II1Il11l111II11IIl(this.IlIII1lIlll1l111111llII1lIlll, null, this.I111IIl1l1l, iii1I1III11II11llllIlII);
        if (ii1Il11l111II11IIl == null) {
            this.IlIII1lIlll1l111111llII1lIlll = null;
            return null;
        }
        if (this.IlIII1lIlll1l111111llII1lIlll.equals((Object)this.IlIIlI11l11ll1IlIIIlIlI1)) {
            this.l1IIII11IIIII11IlIl1I1II = age;
        }
        return new lIIIlI1III1(I1l11IIlIIIll1l1lI1II.ll1I1IIl111llIIl1lIllII1I11l1, null, this.IlIII1lIlll1l111111llII1lIlll, ii1Il11l111II11IIl, this.I1III11ll1I11, this.I11I1IllIIllII1ll1l11I1, this.I1III11ll1I11, true, this.I1II1IllIlIII1I1lIll11I);
    }
    
    private void ll1I1111lII11llI() {
        final boolean b = this.Il1IIIIll1Il1I1llIl != null || (this.ll11111lI1I1111llIll != null && this.ll11111lI1I1111llIll.I1l1I111Il1l1111IIl1Il()) || this.I111I1I1IllI1l1III1Ill1lI != null || !this.Ill11l1Ill1lIlIIII111lIIll.isEmpty();
        final double ii11ll1I = this.II11ll1I();
        final float lIllll1l1II1Il1Il = this.lIllll1l1II1Il1Il(1.0f);
        final int n = CrystalAura.GC.player.age + this.lIIIl111II11IlI111111llll1l1I();
        for (final IIIlll111l111 iiIlll111l111 : this.llI1l1IIlIl1l) {
            final PlayerEntity lii1111IlI1l1I1lI11ll = iiIlll111l111.lII1111IlI1l1I1lI11ll();
            final Box li1IlIl1I11II111l11l = this.lI1IlIl1I11II111l11l(lii1111IlI1l1I1lI11ll);
            if (l1I1IlllIlI(this.I111IIl1l1l, li1IlIl1I11II111l11l) > ii11ll1I * ii11ll1I) {
                continue;
            }
            final l1IIIIl1lII1IlIIIll1 l1IIIIl1lII1IlIIIll1 = this.I111111I11I1llI1Ill1l11l.get(lii1111IlI1l1I1lI11ll.getId());
            final boolean b2 = this.I11llIll11III1lI.l1lll11l1l((LivingEntity)lii1111IlI1l1I1lI11ll, lIllll1l1II1Il1Il) >= iiIlll111l111.I111II1l11() && !iiIlll111l111.lIll11l1lII1IIl();
            if (b && !b2) {
                continue;
            }
            float max = (iiIlll111l111.lIl11lII1IlI1I() > 10) ? iiIlll111l111.l1lll1I1l1l1llIIIIIlIIIlI1() : 0.0f;
            if (l1IIIIl1lII1IlIIIll1 != null && l1IIIIl1lII1IlIIIll1.IllI1IIIllIll111l(n)) {
                max = Math.max(max, l1IIIIl1lII1IlIIIll1.l1ll111lI1I1IIll11111);
            }
            if (lIllll1l1II1Il1Il <= max) {
                continue;
            }
            final Vec3d vec3d = new Vec3d(MathHelper.clamp(this.I111IIl1l1l.x, li1IlIl1I11II111l11l.minX + 0.05, li1IlIl1I11II111l11l.maxX - 0.05), MathHelper.clamp(this.I111IIl1l1l.y, li1IlIl1I11II111l11l.minY + 0.2, li1IlIl1I11II111l11l.maxY - 0.2), MathHelper.clamp(this.I111IIl1l1l.z, li1IlIl1I11II111l11l.minZ + 0.05, li1IlIl1I11II111l11l.maxZ - 0.05));
            this.l1l11Il1l1l1llll1lI1I = lii1111IlI1l1I1lI11ll;
            this.IIIIlII1l11IIIIIlIll11Il1lI1l1 = l1IIl11lI(this.I111IIl1l1l, vec3d);
            this.lII1l1l1llII1llI = 0.0f;
        }
    }
    
    private Hand StoreManager(final boolean b) {
        final ItemStack mainHandStack = CrystalAura.GC.player.getMainHandStack();
        if (I1lll11Il1l1lIllIll(mainHandStack)) {
            return Hand.MAIN_HAND;
        }
        final PlayerInventory inventory = CrystalAura.GC.player.getInventory();
        final int n = (this.lIlI1I1l11111llIlllII1 != -1) ? this.lIlI1I1l11111llIlllII1 : ((this.lIlllI1ll1() == I1II1lIIl11ll1.II1Il11l111II11IIl.Illl1llI1I111Il111IlIl1I && this.ll11l11llI111lIIl111lIIllII != -1) ? this.ll11l11llI111lIIl111lIIllII : inventory.getSelectedSlot());
        int l1lll11l1l = I1lll11Il1l1lIllIll(inventory.getStack(n)) ? n : this.l1lll11l1l(ItemStack::isEmpty);
        if (l1lll11l1l == -1) {
            l1lll11l1l = this.l1lll11l1l(CrystalAura::I1lll11Il1l1lIllIll);
        }
        if (l1lll11l1l != -1) {
            final Hand ll1I1II1Il = this.ll1I1II1Il(l1lll11l1l);
            if (ll1I1II1Il != null) {
                return ll1I1II1Il;
            }
        }
        if (b || !mainHandStack.isOf(Items.GLOWSTONE)) {
            return Hand.MAIN_HAND;
        }
        final int n2 = inventory.getStack(n).isOf(Items.GLOWSTONE) ? this.l1lll11l1l(itemStack -> !itemStack.isOf(Items.GLOWSTONE)) : n;
        return (n2 == -1) ? null : this.ll1I1II1Il(n2);
    }
    
    private static double round(final double n) {
        return Math.round(n * 1000.0) / 1000.0;
    }
    
    private float II1Il11l111II11IIl(final l1IIl11lI l1IIl11lI, final l11II1IIl1IIlIll1IIl l11II1IIl1IIlIll1IIl, final float a) {
        final l11IllI1I11 i1l1I1l1llI1III1IIIll = this.I1l1I1l1llI1III1IIIll();
        final l11IllI1I11 illI1l1l1 = IllI1l1l1(l1IIl11lI.IIIIIllllllI1I1l111());
        if (i1l1I1l1llI1III1IIIll == null || illI1l1l1 == null || illI1l1l1 == i1l1I1l1llI1III1IIIll || (l11II1IIl1IIlIll1IIl.I1l1I111Il1l1111IIl1Il() && this.II1Il11l111II11IIl(l11II1IIl1IIlIll1IIl))) {
            return 0.0f;
        }
        if ((l1IIl11lI.IIIIIllllllI1I1l111() == I1l11IIlIIIll1l1lI1II.IlII111lIIIll1Il1lIlll || l1IIl11lI.IIIIIllllllI1I1l111() == I1l11IIlIIIll1l1lI1II.I1llll1l1lI11I1ll) && this.l1lIIlIllIll111II11I111II.containsKey(l1IIl11lI.pos().asLong())) {
            return 0.0f;
        }
        return Math.max(3.0f, 0.25f * Math.abs(a));
    }
    
    private BlockHitResult l1I1IlllIlI(final Vec3d vec3d, final Rotation iii1I1III11II11llllIlII, final double n) {
        return CrystalAura.GC.world.raycast(new RaycastContext(vec3d, vec3d.add(iii1I1III11II11llllIlII.Il1I1llIIIlIlIllllllIIIlI1().multiply(n)), RaycastContext.ShapeType.OUTLINE, RaycastContext.FluidHandling.NONE, (Entity)CrystalAura.GC.player));
    }
    
    private int lIIIl111II11IlI111111llll1l1I() {
        return Math.max(1, (this.Il1II11II1lIIII11I1lII1l + 1) / 2);
    }
    
    private lIIIlI1III1 IllI1l1l1(final Vec3d vec3d, final Rotation iii1I1III11II11llllIlII) {
        this.l1II1Ill1111lll = null;
        this.lI1I1IlIll1lI111I1l = null;
        this.IlI1l1IlII1I1l11l11IIlI1();
        final lIIIlI1III1 l11IllI1I11 = this.l11IllI1I11(iii1I1III11II11llllIlII);
        if (l11IllI1I11 != null) {
            this.I11lIIllIIlI1l1IIlII1I1lIl.add(l11IllI1I11);
            return l11IllI1I11;
        }
        final lIIIlI1III1 l1II1Ill1111lll = this.lIlI1I1IlI1lI1111Il1II1.isEnabled() ? this.ItemFilter(iii1I1III11II11llllIlII) : null;
        if (l1II1Ill1111lll != null && l1II1Ill1111lll.I1l1I111Il1l1111IIl1Il()) {
            this.I11lIIllIIlI1l1IIlII1I1lIl.add(l1II1Ill1111lll);
            return l1II1Ill1111lll;
        }
        final lIIIlI1III1 l1IIIIl1lII1IlIIIll1 = this.l1IIIIl1lII1IlIIIll1(iii1I1III11II11llllIlII);
        if (l1IIIIl1lII1IlIIIll1 != null) {
            this.I11lIIllIIlI1l1IIlII1I1lIl.add(l1IIIIl1lII1IlIIIll1);
            return this.II1Il11l111II11IIl(l1IIIIl1lII1IlIIIll1);
        }
        final Animation ilIlll1llI1I11l11l111I1l1 = this.IIl1lIlI11lI11IlI.isEnabled() ? this.IIIlI1lI1I1lIllIll1IlI() : null;
        lIIIlI1III1 liiIlI1III1 = null;
        boolean b = false;
        if (ilIlll1llI1I11l11l111I1l1 != null && ilIlll1llI1I11l11l111I1l1.l11llllI11l1lI1lIl1()) {
            liiIlI1III1 = this.l1lll11l1l(vec3d, iii1I1III11II11llllIlII);
            b = true;
            final lIIIlI1III1 ii1Il11l111II11IIl = this.II1Il11l111II11IIl(ilIlll1llI1I11l11l111I1l1, iii1I1III11II11llllIlII, liiIlI1III1);
            if (ii1Il11l111II11IIl != null) {
                this.I11lIIllIIlI1l1IIlII1I1lIl.addFirst(ii1Il11l111II11IIl);
                return ii1Il11l111II11IIl;
            }
            if (liiIlI1III1 != null) {
                return this.II1Il11l111II11IIl(liiIlI1III1);
            }
        }
        final lIIIlI1III1 iiIlll111l111 = this.IIIlll111l111(iii1I1III11II11llllIlII);
        if (iiIlll111l111 != null) {
            this.I11lIIllIIlI1l1IIlII1I1lIl.add(iiIlll111l111);
            return iiIlll111l111;
        }
        if (!b) {
            liiIlI1III1 = this.l1lll11l1l(vec3d, iii1I1III11II11llllIlII);
        }
        this.II1Il11l111II11IIl(liiIlI1III1);
        final lIIIlI1III1 liiIlI1III2 = this.l1III1IIl1II11l1IIlI1lI1II1.isEnabled() ? this.II1Il11l111II11IIl(vec3d, iii1I1III11II11llllIlII, liiIlI1III1) : null;
        if (liiIlI1III2 != null && liiIlI1III2.I1l1I111Il1l1111IIl1Il()) {
            this.I11lIIllIIlI1l1IIlII1I1lIl.addFirst(liiIlI1III2);
            return liiIlI1III2;
        }
        if (liiIlI1III2 != null && this.l1II1Ill1111lll == null) {
            this.l1II1Ill1111lll = liiIlI1III2;
        }
        if (liiIlI1III1 == null && this.I11IIIlll111llll1I1l.isEnabled()) {
            final lIIIlI1III1 li1IlIl1I11II111l11l = this.lI1IlIl1I11II111l11l(iii1I1III11II11llllIlII);
            if (li1IlIl1I11II111l11l != null) {
                this.I11lIIllIIlI1l1IIlII1I1lIl.add(li1IlIl1I11II111l11l);
                return li1IlIl1I11II111l11l;
            }
        }
        if (ilIlll1llI1I11l11l111I1l1 != null && !ilIlll1llI1I11l11l111I1l1.l11llllI11l1lI1lIl1() && this.PreRenderTickEvent(this.l11111l11l11lI) >= 4) {
            this.l1II1Ill1111lll = this.II1Il11l111II11IIl(ilIlll1llI1I11l11l111I1l1, iii1I1III11II11llllIlII, liiIlI1III1);
        }
        if (this.l1II1Ill1111lll == null && l1II1Ill1111lll != null) {
            this.l1II1Ill1111lll = l1II1Ill1111lll;
        }
        return liiIlI1III1;
    }
    
    private float l1lIlI1llI() {
        return this.lIllll1l1II1Il1Il(CrystalAura.GC.player.getAttackCooldownProgress(0.5f));
    }
    
    private void l1l1II1Il1111I1I11I() {
        this.llI1I1lI11IIIIl1.clear();
        this.llII1lI1llIllI1111Ill1.clear();
        this.Il11lI1IIllI = false;
        this.l1lllI1Il1 = 0;
    }
    
    private void II1Il11l111II11IIl(final int n, final Profiler profiler) {
        this.Il1IIIIll1Il1I1llIl = null;
        this.I111I1I1IllI1l1III1Ill1lI = null;
        this.ll11111lI1I1111llIll = null;
        this.l1II1Ill1111lll = null;
        this.lI1I1IlIll1lI111I1l = null;
        this.lllI1I1lllI.clear();
        this.I11lIIllIIlI1l1IIlII1I1lIl.clear();
        this.IlI1Illl111l = null;
        this.llIIlIllIIIIl1II1lllIllIl1lI = false;
        this.II11111lII = false;
        this.IIIl111II11l1IllI1Il1lIIl1l1lI = this.lI11IlII1l1llIII1l111111lI();
        this.Il1II11II1lIIII11I1lII1l = Math.round(this.Il111l11l1() / 50.0f);
        this.lIIIllIlllI1IIllllII1 = 0.0f;
        this.Ill111lllI1lI1l1IIIl1.FriendPreferences(n);
        this.lll1IIll1Il1lIIIIIllI11I1l1l1(n);
        this.lIllI1IlIlIlII1I1(n);
        this.lIl1lIIIllIl11III1l11III111.FriendPreferences(n);
        this.l1llIlll1IIIIll11l1l11lII(n);
        this.AttackEntityEvent(n);
        this.lIl11l1I11I1I();
        this.I1II11IlIl1Il1II(n);
        final String ilIIl1llI1ll = this.IlIIl1llI1ll();
        if (ilIIl1llI1ll != null) {
            if (this.Illl1IllllIllIllII()) {
                this.Ill111lllI1lI1l1IIIl1.lI1Il1I111IIIlllIIlII("\u041f\u0410\u0423\u0417\u0410: " + ilIIl1llI1ll);
            }
            if (this.ll11lII1I11ll1I1 != null) {
                this.ll11lII1I11ll1I1.addProperty("pause", ilIIl1llI1ll);
            }
            l1lII1IllIII.I1lIIII1III1lIlIl1l(CrystalAura.class);
            this.l1II1lI1I1lI1lIII1l1lI1();
            this.I1l1lIlII1l1();
            this.IIlIlIl11I();
            return;
        }
        final Vec3d eyePos = CrystalAura.GC.player.getEyePos();
        this.I111IIl1l1l = (this.IIIl111II11l1IllI1Il1lIIl1l1lI.llIl1lllIlII1IIIII() ? eyePos.add(this.Ill1I1l111I1II1I111lIIlI1l1()) : eyePos);
        profiler.swap("targets");
        this.llI1l1IIlIl1l = (this.I111l1I1IIll1lIlII1() ? this.IllI1l1l1(eyePos, n) : List.of());
        if (this.l1lI1I1llI.isEnabled()) {
            this.Ill111lllI1lI1l1IIIl1.l1lll11l1l(!this.llI1l1IIlIl1l.isEmpty(), this.llI1l1IIlIl1l.isEmpty() ? "" : this.lllIlI1II1());
        }
        else if (this.Ill111lllI1lI1l1IIIl1.active()) {
            this.Ill111lllI1lI1l1IIIl1.IIllll1I1I("\u0436\u0443\u0440\u043d\u0430\u043b \u0432\u044b\u043a\u043b\u044e\u0447\u0435\u043d");
        }
        if (!this.llI1l1IIlIl1l.isEmpty() && this.Illl1IllllIllIllII()) {
            this.I111II1I1III1I1l1l();
        }
        this.IIlIlI1IIlIll111ll1l();
        if (!this.llI1l1IIlIl1l.isEmpty()) {
            this.I1I11IIII1IIIl1lIII1IIlIl1Il1l = this.l11II1IIl1IIlIll1IIl(eyePos);
            this.ll111llII1II1();
            this.II1ll1l11lllIIl = this.IlII1111lllIlllIlllII(1);
            this.lII1I1l1ll11IlIlI = this.IlII1111lllIlllIlllII(this.Il1II11II1lIIII11I1lII1l + 2);
            final Rotation ilI1l11I1I11IlI1I = this.IlI1l11I1I11IlI1I();
            profiler.swap("break");
            if (this.Ill1ll1l11l111()) {
                this.l1I1IlllIlI(eyePos, ilI1l11I1I11IlI1I);
            }
            profiler.swap("action");
            this.ll11111lI1I1111llIll = this.IllI1l1l1(eyePos, ilI1l11I1I11IlI1I);
            profiler.swap("sword");
            this.IIIl1Il11l1Il111();
            this.l1l1I1I1II1Il1l1lI(false);
            if (this.IlIIlI11l11ll1IlIIIlIlI1 != null && (n - this.l1IIII11IIIII11IlIl1I1II > 10 || IllI1l1l1(CrystalAura.GC.world.getBlockState(this.IlIIlI11l11ll1IlIIIlIlI1)))) {
                final boolean illI1l1l1 = IllI1l1l1(CrystalAura.GC.world.getBlockState(this.IlIIlI11l11ll1IlIIIlIlI1));
                if (illI1l1l1) {
                    final l1Il1l1l11l ill111lllI1lI1l1IIIl1 = this.Ill111lllI1lI1l1IIIl1;
                    ++ill111lllI1lI1l1IIIl1.lIlI11l1I1l1lIlII1l1I;
                }
                if (this.Illl1IllllIllIllII()) {
                    this.Ill111lllI1lI1l1IIIl1.II1Il11l111II11IIl(illI1l1l1 ? "MINED" : "DIG-STOP", "%s %s", CaptchaLogger(this.IlIIlI11l11ll1IlIIIlIlI1), illI1l1l1 ? "\u0432\u044b\u043a\u043e\u043f\u0430\u043d" : "\u0431\u0440\u043e\u0448\u0435\u043d: \u0431\u043b\u043e\u043a \u0431\u043e\u043b\u044c\u0448\u0435 \u043d\u0435 \u043d\u0443\u0436\u0435\u043d");
                }
                this.l1II1lI1I1lI1lIII1l1lI1();
            }
            if (this.Il1IIIIll1Il1I1llIl == null && this.ll11111lI1I1111llIll == null && this.I111I1I1IllI1l1III1Ill1lI == null && this.Ill11l1Ill1lIlIIII111lIIll.isEmpty()) {
                this.IIlIlIl11I();
            }
            else {
                this.I1lIlIllIl1I11I1 = 0;
            }
            final lIIIlI1III1 liiIlI1III1 = (this.Il1IIIIll1Il1I1llIl != null) ? this.Il1IIIIll1Il1I1llIl : ((this.ll11111lI1I1111llIll != null) ? this.ll11111lI1I1111llIll : this.I111I1I1IllI1l1III1Ill1lI);
            this.lll1IllllIIlI1l1l1111I1IIl1II1 = ((liiIlI1III1 == null) ? this.llI1l1IIlIl1l.getFirst().lII1111IlI1l1I1lI11ll() : liiIlI1III1.I1II1II1III11Il1());
            this.lIlIll1II1I();
            this.l1lIII1llIIIlIIlIIl1();
            this.II11111lII = !this.IIIl111II11l1IllI1Il1lIIl1l1lI.llIl1lllIlII1IIIII();
            profiler.swap("aim");
            final Rotation ii1Il11l111II11IIl = this.II1Il11l111II11IIl(eyePos, ilI1l11I1I11IlI1I);
            final boolean b = ii1Il11l111II11IIl != null && this.ll11111lI1I1111llIll != null && ii1Il11l111II11IIl == this.ll11111lI1I1111llIll.rotation();
            this.I1II1I1IIl1 = (b ? this.ll11111lI1I1111llIll.pos() : null);
            this.l1lI1lIIIIlIIl = (b ? this.ll11111lI1I1111llIll.IIIIIllllllI1I1l111() : null);
            if (ii1Il11l111II11IIl != null) {
                this.IlI1Illl111l = this.Illll1l1l1Il(ii1Il11l111II11IIl);
                this.IIlI111l1llIl = this.IlI1Illl111l;
                this.II11IIlIll11lIIlI1 = n;
            }
            else if (this.IIlI111l1llIl != null && n - this.II11IIlIll11lIIlI1 <= 6) {
                this.IlI1Illl111l = this.Illll1l1l1Il(this.IIlI111l1llIl);
            }
            this.llIIlIllIIIIl1II1lllIllIl1lI = this.IIIl111II11l1IllI1Il1lIIl1l1lI.llIl1lllIlII1IIIII();
            this.lI1l111l1II1llll1IIll1I();
            return;
        }
        l1lII1IllIII.I1lIIII1III1lIlIl1l(CrystalAura.class);
        this.l1II1lI1I1lI1lIII1l1lI1();
        this.I1l1lIlII1l1();
        final lIIIlI1III1 l11IllI1I11 = this.l11IllI1I11(this.IlI1l11I1I11IlI1I());
        if (l11IllI1I11 == null) {
            this.IIlIlIl11I();
            return;
        }
        this.I11lIIllIIlI1l1IIlII1I1lIl.add(l11IllI1I11);
        this.ll11111lI1I1111llIll = l11IllI1I11;
        this.l1lIII1llIIIlIIlIIl1();
        this.II11111lII = !this.IIIl111II11l1IllI1Il1lIIl1l1lI.llIl1lllIlII1IIIII();
        this.I1II1I1IIl1 = ((this.ll11111lI1I1111llIll == null) ? null : this.ll11111lI1I1111llIll.pos());
        this.l1lI1lIIIIlIIl = ((this.ll11111lI1I1111llIll == null) ? null : this.ll11111lI1I1111llIll.IIIIIllllllI1I1l111());
        if (this.ll11111lI1I1111llIll != null) {
            this.IlI1Illl111l = this.Illll1l1l1Il(this.ll11111lI1I1111llIll.rotation());
            this.IIlI111l1llIl = this.IlI1Illl111l;
            this.II11IIlIll11lIIlI1 = n;
        }
        this.llIIlIllIIIIl1II1lllIllIl1lI = this.IIIl111II11l1IllI1Il1lIIl1l1lI.llIl1lllIlII1IIIII();
        this.lI1l111l1II1llll1IIll1I();
    }
    
    private boolean l11lIlIlI1111Il1Ill11l1lIll() {
        if (!this.lll11Il1lI1l111I.isEnabled() || !AutoTrap.lIlIII1Il11lll1IlIllIIl1.isEnabled() || !AutoTrap.lIlIII1Il11lll1IlIllIIl1.ll1I1l1ll111111lllI1lI()) {
            this.I1lIIIlIlIIIIlII = 0;
            return false;
        }
        ++this.I1lIIIlIlIIIIlII;
        return this.I1lIIIlIlIIIIlII % 3 != 0;
    }
    
    private void l1II1lI1I1lI1lIII1l1lI1() {
        this.I1lIIl11IIl1II1I1lI1l1ll();
        final int n = (CrystalAura.GC.player == null) ? -1 : ((this.lIlI1I1l11111llIlllII1 != -1) ? this.lIlI1I1l11111llIlllII1 : CrystalAura.GC.player.getInventory().getSelectedSlot());
        if (this.lI111lIl1IIl111Il1 != -1 && CrystalAura.GC.player != null && CrystalAura.GC.interactionManager != null && n == this.IlIIIl1IIIlIIl1) {
            if (this.lIlI1I1l11111llIlllII1 != -1) {
                this.lIlI1I1l11111llIlllII1 = this.lI111lIl1IIl111Il1;
            }
            else if (CrystalAura.GC.player.getInventory().getSelectedSlot() != this.lI111lIl1IIl111Il1) {
                CrystalAura.GC.player.getInventory().setSelectedSlot(this.lI111lIl1IIl111Il1);
                CrystalAura.GC.interactionManager.syncSelectedSlot();
                this.IllIlIlllI1IlII1 = this.lI111lIl1IIl111Il1;
            }
        }
        this.lI111lIl1IIl111Il1 = -1;
    }
    
    private boolean l11IllI1I11(final BlockPos blockPos) {
        return CrystalAura.GC.world.getOtherEntities((Entity)null, new Box(blockPos), entity -> entity.intersectionChecked && !entity.isRemoved() && !entity.isSpectator()).isEmpty();
    }
    
    private static void II1Il11l111II11IIl(final Set<BlockPos> set, final Box box, final Vec3d vec3d, final double n) {
        final BlockPos ofFloored = BlockPos.ofFloored((box.minX + box.maxX) * 0.5, box.minY + 0.001, (box.minZ + box.maxZ) * 0.5);
        for (int i = -3; i <= 3; ++i) {
            for (int j = -3; j <= 3; ++j) {
                for (int k = -3; k <= 2; ++k) {
                    final BlockPos add = ofFloored.add(i, k, j);
                    if (l1I1IlllIlI(vec3d, new Box(add)) <= n * n) {
                        set.add(add);
                    }
                }
            }
        }
    }
    
    private static double IIl1IlII1III1IIl1IIl(final PlayerEntity playerEntity) {
        double n = 0.0;
        final EquipmentSlot[] i1I1ll1I1lI11I11 = CrystalAura.I1I1ll1I1lI11I11;
        for (int length = i1I1ll1I1lI11I11.length, i = 0; i < length; ++i) {
            final ItemStack equippedStack = playerEntity.getEquippedStack(i1I1ll1I1lI11I11[i]);
            if (equippedStack.isOf(Items.NETHERITE_HELMET) || equippedStack.isOf(Items.NETHERITE_CHESTPLATE) || equippedStack.isOf(Items.NETHERITE_LEGGINGS) || equippedStack.isOf(Items.NETHERITE_BOOTS)) {
                n += 0.1;
            }
        }
        return n;
    }
    
    private boolean Ill1ll1l11l111() {
        return this.lIIll1llIll11I11Il(this.llI11ll1II1, this.IIIl111II11l1IllI1Il1lIIl1l1lI.lI1llII1lI1l1IIlIIIlIll1I111I());
    }
    
    private static boolean l1I1IlllIlI(final PlayerEntity playerEntity, final Vec3d vec3d) {
        return playerEntity.isBlocking() && IllI1l1l1(playerEntity, vec3d) <= 1.5707963267948966;
    }
    
    private static float II1Il11l111II11IIl(final IIIlll111l111 iiIlll111l111, final float n) {
        return (iiIlll111l111.lI111I1I1l1I() < 1.0f && !iiIlll111l111.lII1111IlI1l1I1lI11ll().hasStatusEffect(StatusEffects.RESISTANCE)) ? (n * iiIlll111l111.lI111I1I1l1I()) : n;
    }
    
    private static boolean l1lll11l1l(final BlockState blockState) {
        return blockState.isReplaceable() && (!(blockState.getBlock() instanceof SnowBlock) || (int)blockState.get((Property)SnowBlock.LAYERS) <= 1);
    }
    
    private void IIlIlIl11I() {
        ++this.I1lIlIllIl1I11I1;
        if (this.ll11l11llI111lIIl111lIIllII != -1 && this.I1lIlIllIl1I11I1 >= 10 && this.ll1IlllI1l()) {
            this.I1II11lI11II1l1IIl();
        }
    }
    
    private boolean Ill1I111I1l1(final int n) {
        if (n >= 4 || this.IlIlI111Il111I11IIIlI1l11I()) {
            return false;
        }
        final boolean b = n + 1 >= 4;
        final boolean of = CrystalAura.GC.player.getOffHandStack().isOf(Items.GLOWSTONE);
        final boolean of2 = CrystalAura.GC.player.getMainHandStack().isOf(Items.GLOWSTONE);
        final I1II1lIIl11ll1.II1Il11l111II11IIl lIlllI1ll1 = this.lIlllI1ll1();
        return (of || of2 || (lIlllI1ll1 != I1II1lIIl11ll1.II1Il11l111II11IIl.IIl1I1lIIII11I11IlIl1 && this.l1lll11l1l(itemStack -> itemStack.isOf(Items.GLOWSTONE)) != -1)) && (!of || b) && (b || (!of2 && lIlllI1ll1 == I1II1lIIl11ll1.II1Il11l111II11IIl.l1lIIllIlII11l1l1I) || (lIlllI1ll1 != I1II1lIIl11ll1.II1Il11l111II11IIl.IIl1I1lIIII11I11IlIl1 && (lIlllI1ll1 == I1II1lIIl11ll1.II1Il11l111II11IIl.l1lIIllIlII11l1l1I || !this.lIll1IIlI1IIIlI()) && this.l1lll11l1l(itemStack2 -> !itemStack2.isOf(Items.GLOWSTONE)) != -1));
    }
    
    private PlayerEntity I1lI1ll1lII1II1l1Il1IlIll1() {
        return this.llI1l1IIlIl1l.isEmpty() ? null : this.llI1l1IIlIl1l.getFirst().lII1111IlI1l1I1lI11ll();
    }
    
    private int lI1I1l1lll() {
        int n = -1;
        double n2 = -1.7976931348623157E308;
        for (int i = 0; i < 9; ++i) {
            final ItemStack stack = CrystalAura.GC.player.getInventory().getStack(i);
            if (this.CloudSocial(stack)) {
                if (!stack.contains(DataComponentTypes.MINIMUM_ATTACK_CHARGE)) {
                    final double ii1Il11I11lIlII1I1l11lIlIIl1l = II1Il11I11lIlII1I1l11lIlIIl1l(stack);
                    if (ii1Il11I11lIlII1I1l11lIlIIl1l > n2) {
                        n2 = ii1Il11I11lIlII1I1l11lIlIIl1l;
                        n = i;
                    }
                }
            }
        }
        return n;
    }
    
    private Rotation II1Il11l111II11IIl(final BlockPos blockPos, final Vec3d vec3d, final Rotation iii1I1III11II11llllIlII) {
        final double ll1ll1I1lIIII11IlI11l1lIIllll = this.ll1ll1I1lIIII11IlI11l1lIIllll();
        final double ii11ll1I = this.II11ll1I();
        final Box illlll11I11I1IllI1l1II1I111 = NetRegionManager(blockPos);
        final ArrayList list = new ArrayList();
        for (final Direction direction : Direction.values()) {
            final BlockPos offset = blockPos.offset(direction);
            final BlockState blockState = CrystalAura.GC.world.getBlockState(offset);
            if (lIIIllIIIlIl1l1I1111lI1II11.II1Il11l111II11IIl((World)CrystalAura.GC.world, (PlayerEntity)CrystalAura.GC.player, offset, blockState)) {
                final VoxelShape outlineShape = blockState.getOutlineShape((BlockView)CrystalAura.GC.world, offset);
                if (!outlineShape.isEmpty()) {
                    final Direction opposite = direction.getOpposite();
                    final Vec3d vec3d2 = new Vec3d((double)opposite.getOffsetX(), (double)opposite.getOffsetY(), (double)opposite.getOffsetZ());
                    final Iterator iterator = outlineShape.getBoundingBoxes().iterator();
                    while (iterator.hasNext()) {
                        final Box offset2 = ((Box)iterator.next()).offset(offset);
                        if (vec3d.subtract(II1Il11l111II11IIl(offset2, opposite, 0.5, 0.5)).dotProduct(vec3d2) <= 0.0) {
                            continue;
                        }
                        for (final double n : CrystalAura.l1I111II1III1l11) {
                            for (final double n2 : CrystalAura.l1I111II1III1l11) {
                                final Vec3d ii1Il11l111II11IIl = II1Il11l111II11IIl(offset2, opposite, n + this.IIlIIlIII11lIl1lI1, n2 + this.II1111lIl1ll11I1l1l1llII1ll1l);
                                final double squaredDistanceTo = vec3d.squaredDistanceTo(ii1Il11l111II11IIl);
                                if (squaredDistanceTo <= ll1ll1I1lIIII11IlI11l1lIIllll * ll1ll1I1lIIII11IlI11l1lIIllll) {
                                    final Rotation l1IIl11lI = l1IIl11lI(vec3d, ii1Il11l111II11IIl);
                                    final double sqrt = Math.sqrt(squaredDistanceTo);
                                    if (!this.II1Il11l111II11IIl(vec3d, l1IIl11lI, sqrt)) {
                                        double n3 = iii1I1III11II11llllIlII.CosmeticsConfig(l1IIl11lI).lll1lI1llll1IIllIIIII1lll() + sqrt + (Math.abs(n - 0.5) + Math.abs(n2 - 0.5)) * 6.0;
                                        if (direction != Direction.DOWN) {
                                            n3 += 2.0;
                                        }
                                        if (illlll11I11I1IllI1l1II1I111.raycast(vec3d, vec3d.add(l1IIl11lI.Il1I1llIIIlIlIllllllIIIlI1().multiply(ii11ll1I))).isEmpty()) {
                                            n3 += 4.0;
                                        }
                                        list.add(new II1Il11l111II11IIl(l1IIl11lI, n3, offset.toImmutable(), opposite));
                                    }
                                }
                            }
                        }
                    }
                }
            }
        }
        return this.l1I1IlllIlI(list, vec3d, ll1ll1I1lIIII11IlI11l1lIIllll);
    }
    
    private boolean Il1Il1IlIlllIlll1IIIIlIlIlI1I() {
        if (!this.CloudPresence(CrystalAura.GC.player.getMainHandStack())) {
            return true;
        }
        int n = this.l1lll11l1l(itemStack -> itemStack.isOf(Items.END_CRYSTAL));
        if (n == -1) {
            n = this.l1lll11l1l(itemStack2 -> !itemStack2.contains(DataComponentTypes.MINIMUM_ATTACK_CHARGE));
        }
        if (n != -1 && this.ll1I1II1Il(n) != null) {
            return true;
        }
        this.I1I111llII1IIlll11I = "\u0432 \u0440\u0443\u043a\u0435 \u043a\u043e\u043f\u044c\u0451 \u0431\u0435\u0437 \u043f\u043e\u043b\u043d\u043e\u0433\u043e \u0437\u0430\u0440\u044f\u0434\u0430 \u2014 \u0441\u0435\u0440\u0432\u0435\u0440 \u0443\u0434\u0430\u0440 \u043e\u0442\u0431\u0440\u043e\u0441\u0438\u0442, \u0430 \u0441\u043c\u0435\u043d\u0438\u0442\u044c \u0441\u043b\u043e\u0442 \u043d\u0435\u043b\u044c\u0437\u044f";
        return false;
    }
    
    private void ll111llII1II1() {
        if (!this.I1l1llI11IIII1I1IIlIIII11l1I11.isEnabled() || l1lII1IllIII.l1IIl11lI(CrystalAura.class) || this.lIlllI1ll1() == I1II1lIIl11ll1.II1Il11l111II11IIl.IIl1I1lIIII11I11IlIl1) {
            return;
        }
        if (this.ll11I111lI1l() && !InventorySetting.lI11l1I1l.Ill1ll111IllIlI11ll1()) {
            return;
        }
        this.l1I1IlllIlI(itemStack -> itemStack.isOf(Items.END_CRYSTAL), true);
        this.l1I1IlllIlI(itemStack2 -> itemStack2.isOf(Items.OBSIDIAN), this.I111I1l1l11IlI11Ill11ll1ll1l1I.isEnabled() || this.IIl1lIlI11lI11IlI.isEnabled());
        this.l1I1IlllIlI(itemStack3 -> itemStack3.isOf(Items.RESPAWN_ANCHOR), this.llIlIllIl1111111lIl1I1l1());
        this.l1I1IlllIlI(itemStack4 -> itemStack4.isOf(Items.GLOWSTONE), this.llIlIllIl1111111lIl1I1l1());
    }
    
    @EventTarget
    public void l1I1IlllIlI(final lIlII1lIlIllI1lIIl1IIIIll1l lIlII1lIlIllI1lIIl1IIIIll1l) {
        if (this.lIIlII1I11I1IIllI.isEmpty()) {
            return;
        }
        if (this.lIIlII1I11I1IIllI.keySet().removeIf(n -> {
            lIlII1lIlIllI1lIIl1IIIIll1l2.lIlI1I1IlI1();
            return Vec3d.ofCenter((Vec3i)BlockPos.fromLong((long)n)).squaredDistanceTo(vec3d) <= 0.36;
        })) {
            this.I1lI111lIl1111IIlIIIIII11l11 = 0;
            this.lIl1I111lII1lI11II1l11Il11ll11 = 100;
        }
    }
    
    private RegistryEntry<DamageType> I1lll1111lI() {
        if (CrystalAura.GC.world == null) {
            return null;
        }
        final DynamicRegistryManager registryManager = CrystalAura.GC.world.getRegistryManager();
        if (registryManager != this.Ill1lllIllI1lI11) {
            this.Ill1lllIllI1lI11 = registryManager;
            this.I11l1lI1II1lIlIIIlI1111Il1II = (RegistryEntry<DamageType>)registryManager.getOptional(RegistryKeys.DAMAGE_TYPE).flatMap(registry -> registry.getOptional(DamageTypes.PLAYER_EXPLOSION)).orElse(null);
        }
        return this.I11l1lI1II1lIlIIIlI1111Il1II;
    }
    
    private float II1Il11l111II11IIl(final BlockPos blockPos, final int n) {
        float n2 = -3.0f - n * 0.08f;
        if (blockPos.equals((Object)this.IlIIlI11l11ll1IlIIIlIlI1)) {
            n2 += 4.0f + 8.0f * this.IIIlll111l111(blockPos);
        }
        return n2;
    }
    
    private float II1Il11l111II11IIl(final IIIlll111l111 iiIlll111l111) {
        final float ilIIl1IIl1IlI1IIl1Il1 = this.lIIlI11I1Il1l1Il.IlIIl1IIl1IlI1IIl1Il1();
        return (iiIlll111l111.I111II1l11() <= this.I1I1lllII1l1I111l11II.IlIIl1IIl1IlI1IIl1Il1() || iiIlll111l111.lIlII1l1()) ? Math.min(ilIIl1IIl1IlI1IIl1Il1, 2.0f) : ilIIl1IIl1IlI1IIl1Il1;
    }
    
    private static String Animation(final Box box) {
        return String.format(Locale.ROOT, "%.3f,%.3f,%.3f", (box.minX + box.maxX) * 0.5, box.minY, (box.minZ + box.maxZ) * 0.5);
    }
    
    private void I1l1III1IIl111IIl1lI11ll11l() {
        if (this.ll11lII1I11ll1I1 == null) {
            return;
        }
        final JsonArray jsonArray = new JsonArray();
        final List<String> llI1lIII1lIIIl1 = this.Ill111lllI1lI1l1IIIl1.llI1lIII1lIIIl1();
        final JsonArray obj = jsonArray;
        Objects.requireNonNull(obj);
        llI1lIII1lIIIl1.forEach(obj::add);
        this.ll11lII1I11ll1I1.add("events", (JsonElement)jsonArray);
        this.ll11lII1I11ll1I1.addProperty("windowActions", (Number)this.lIIl1lIIl1lI1ll);
        this.ll11lII1I11ll1I1.addProperty("unreachable", (Number)this.IlII1ll1lI1l1IIlll1lI111.size());
        this.ll11lII1I11ll1I1.addProperty("unreachableMax", (Number)this.IlII1ll1lI1l1IIlll1lI111.values().stream().mapToInt(Integer::intValue).max().orElse(-1));
        this.ll11lII1I11ll1I1.addProperty("age", (Number)((CrystalAura.GC.player == null) ? -1 : CrystalAura.GC.player.age));
        this.ll11lII1I11ll1I1.addProperty("mustCross", Boolean.valueOf(this.II1llll1I1llIlllI != null));
        this.ll11lII1I11ll1I1.addProperty("webTrap", this.IlI11I1Il1l11lI11l);
        this.ll11lII1I11ll1I1.addProperty("commit", (this.IIIl1IIl11IIll == null) ? "-" : (String.valueOf(this.I1IlIllIl111IIlIIlI) + " " + CaptchaLogger(this.IIIl1IIl11IIll)));
        this.ll11lII1I11ll1I1.addProperty("weapon", (this.I1l1I1l1llI1III1IIIll() == null) ? "-" : this.I1l1I1l1llI1III1IIIll().name());
        this.Ill111lllI1lI1l1IIIl1.I1I1lI1Illl1I1Il(this.ll11lII1I11ll1I1);
        this.ll11lII1I11ll1I1 = null;
        this.ll1l1IIl1llII1lllIlI111 = null;
        this.l1llIII1ll11IIII1IllI = null;
    }
    
    private void ll1l111I1l111Ill1IIllIl111l11I() {
        final DynamicRegistryManager registryManager = CrystalAura.GC.world.getRegistryManager();
        if (registryManager == this.IIlI1ll1l1I1) {
            return;
        }
        final Registry orThrow = CrystalAura.GC.world.getRegistryManager().getOrThrow(RegistryKeys.ENCHANTMENT);
        this.lIl1lIllIl1I1IIll1 = (RegistryEntry<Enchantment>)orThrow.getOptional(Enchantments.EFFICIENCY).orElse(null);
        this.lll1I1lI1I1l1lllIl = (RegistryEntry<Enchantment>)orThrow.getOptional(Enchantments.KNOCKBACK).orElse(null);
        this.I11l1IlIll1lllI11l1I11I = (RegistryEntry<Enchantment>)orThrow.getOptional(Enchantments.SHARPNESS).orElse(null);
        this.IIlI1ll1l1I1 = registryManager;
    }
    
    private boolean IlIlI111Il111I11IIIlI1l11I() {
        final PlayerInput lastPlayerInput = CrystalAura.GC.player.lastPlayerInput;
        return CrystalAura.GC.player.isSneaking() || (lastPlayerInput != null && lastPlayerInput.sneak());
    }
    
    private void ll1lI11I11l1Il1II(final float n) {
        if (n < 0.0f || n > 2000.0f) {
            return;
        }
        final float ilII1lIlll1Il1I1 = this.IlII1lIlll1Il1I1;
        this.IlII1lIlll1Il1I1 = ((ilII1lIlll1Il1I1 < 0.0f) ? n : (ilII1lIlll1Il1I1 + ((n > ilII1lIlll1Il1I1) ? 0.5f : 0.1f) * (n - ilII1lIlll1Il1I1)));
        this.ll1l11II1IllIllII1 = System.nanoTime();
    }
    
    private BlockHitResult II1Il11l111II11IIl(final lIIIlI1III1 liiIlI1III1, final Vec3d vec3d, final Rotation iii1I1III11II11llllIlII) {
        final double ll1ll1I1lIIII11IlI11l1lIIllll = this.ll1ll1I1lIIII11IlI11l1lIIllll();
        BlockHitResult blockHitResult = null;
        switch (liiIlI1III1.IIIIIllllllI1I1l111().ordinal()) {
            default: {
                throw new MatchException(null, null);
            }
            case 1:
            case 3:
            case 6:
            case 7: {
                final BlockHitResult ii1Il11l111II11IIl = this.II1Il11l111II11IIl(vec3d, iii1I1III11II11llllIlII, ll1ll1I1lIIII11IlI11l1lIIllll, liiIlI1III1.pos());
                blockHitResult = ((l1I1IlllIlI(ii1Il11l111II11IIl) && ii1Il11l111II11IIl.getBlockPos().equals((Object)liiIlI1III1.pos())) ? ii1Il11l111II11IIl : null);
                break;
            }
            case 2:
            case 4:
            case 5: {
                final BlockHitResult l1I1IlllIlI = this.l1I1IlllIlI(vec3d, iii1I1III11II11llllIlII, ll1ll1I1lIIII11IlI11l1lIIllll);
                if (l1I1IlllIlI(l1I1IlllIlI) && this.II1Il11l111II11IIl(l1I1IlllIlI, liiIlI1III1.pos())) {
                    blockHitResult = l1I1IlllIlI;
                    break;
                }
                if (!this.IIIl111II11l1IllI1Il1lIIl1l1lI.ll1ll1l11I11lIl1I1lll()) {
                    blockHitResult = null;
                    break;
                }
                BlockHitResult blockHitResult2 = null;
                final Direction[] values = Direction.values();
                for (int length = values.length, i = 0; i < length; ++i) {
                    final BlockHitResult ii1Il11l111II11IIl2 = this.II1Il11l111II11IIl(vec3d, iii1I1III11II11llllIlII, ll1ll1I1lIIII11IlI11l1lIIllll, liiIlI1III1.pos().offset(values[i]));
                    if (l1I1IlllIlI(ii1Il11l111II11IIl2) && this.II1Il11l111II11IIl(ii1Il11l111II11IIl2, liiIlI1III1.pos())) {
                        blockHitResult2 = ii1Il11l111II11IIl2;
                        break;
                    }
                }
                blockHitResult = blockHitResult2;
                break;
            }
            case 0: {
                blockHitResult = null;
                break;
            }
        }
        return blockHitResult;
    }
    
    private boolean lI1IlIl1I11II111l11l(final BlockPos blockPos) {
        final l11II1IIl1IIlIll1IIl ii1Il11l111II11IIl = this.II1Il11l111II11IIl(CloudAvatarApi(blockPos), 6.0f, null, null, false);
        return ii1Il11l111II11IIl != null && ii1Il11l111II11IIl.I1l1I111Il1l1111IIl1Il();
    }
    
    private boolean I1lIlIllIl1I11I1() {
        final ItemStack mainHandStack = CrystalAura.GC.player.getMainHandStack();
        return mainHandStack.isIn(ItemTags.SWORDS) || mainHandStack.isIn(ItemTags.AXES);
    }
    
    private String IllI1l1l1(final lIIIlI1III1 liiIlI1III1) {
        if (liiIlI1III1 == null) {
            return "-";
        }
        return String.format(Locale.ROOT, "%s %s %.1f/%.1f%s", liiIlI1III1.IIIIIllllllI1I1l111(), CaptchaLogger(liiIlI1III1.pos()), liiIlI1III1.III1II1lIIIIl1(), liiIlI1III1.lIIlIlIII1ll11(), liiIlI1III1.I1l1I111Il1l1111IIl1Il() ? "" : " (\u0440\u0430\u043d\u043e)");
    }
    
    private BlockPos IIl1IlII1III1IIl1IIl(final Vec3d vec3d) {
        BlockPos blockPos = null;
        double n = 3.24;
        final Iterator<Long> iterator = this.IlII1II11II11lII1lIIlI1l.keySet().iterator();
        while (iterator.hasNext()) {
            final BlockPos fromLong = BlockPos.fromLong((long)iterator.next());
            final double squaredDistanceTo = Vec3d.ofCenter((Vec3i)fromLong).squaredDistanceTo(vec3d);
            if (squaredDistanceTo < n) {
                n = squaredDistanceTo;
                blockPos = fromLong;
            }
        }
        return blockPos;
    }
    
    private Rotation II1Il11l111II11IIl(final lIIIlI1III1 liiIlI1III1, final EndCrystalEntity endCrystalEntity) {
        if (liiIlI1III1 == null || !liiIlI1III1.I1l1I111Il1l1111IIl1Il() || liiIlI1III1.IIIIIllllllI1I1l111() == I1l11IIlIIIll1l1lI1II.IlllIII1l1Il11IIllI1l1l1l || liiIlI1III1.IIIIIllllllI1I1l111() == I1l11IIlIIIll1l1lI1II.ll1I1IIl111llIIl1lIllII1I11l1) {
            return null;
        }
        this.II1llll1I1llIlllI = endCrystalEntity.getBoundingBox();
        try {
            return this.II1Il11l111II11IIl(liiIlI1III1.IIIIIllllllI1I1l111(), liiIlI1III1.pos(), this.I111IIl1l1l, this.IlI1l11I1I11IlI1I());
        }
        finally {
            this.II1llll1I1llIlllI = null;
        }
    }
    
    private void II1Il11l111II11IIl(final Rotation i1IIIII11I1II111l1Il11, final int iIlII1lIl1ll1IIIlI) {
        this.I1IIIII11I1II111l1Il11 = i1IIIII11I1II111l1Il11;
        this.IIlII1lIl1ll1IIIlI = iIlII1lIl1ll1IIIlI;
        if (this.IIIl111II11l1IllI1Il1lIIl1l1lI.l1IlI11IIIlIlIll1I1IllII()) {
            final ThreadLocalRandom current = ThreadLocalRandom.current();
            this.IIlIIlIII11lIl1lI1 = current.nextDouble(-0.08, 0.08);
            this.II1111lIl1ll11I1l1l1llII1ll1l = current.nextDouble(-0.08, 0.08);
        }
    }
    
    private boolean II1Il11l111II11IIl(final BlockState blockState) {
        return false;
    }
    
    private boolean I1l11IIlIIIll1l1lI1II(final Entity entity) {
        final Iterator<IIIlll111l111> iterator = this.llI1l1IIlIl1l.iterator();
        while (iterator.hasNext()) {
            if (iterator.next().lII1111IlI1l1I1lI11ll() == entity) {
                return true;
            }
        }
        return false;
    }
    
    private Rotation II1Il11l111II11IIl(final Vec3d vec3d, final Rotation iii1I1III11II11llllIlII) {
        if (this.Il1IIIIll1Il1I1llIl != null) {
            final Rotation ii1Il11l111II11IIl = this.II1Il11l111II11IIl(this.ll11111lI1I1111llIll, this.Il1IIIIll1Il1I1llIl.I1llllII1I());
            return (ii1Il11l111II11IIl != null) ? ii1Il11l111II11IIl : this.Il1IIIIll1Il1I1llIl.rotation();
        }
        if (this.ll11111lI1I1111llIll != null && this.ll11111lI1I1111llIll.IIIIIllllllI1I1l111() == I1l11IIlIIIll1l1lI1II.I1llIll1l1lIIl && this.ll11111lI1I1111llIll.I1l1I111Il1l1111IIl1Il()) {
            return this.ll11111lI1I1111llIll.rotation();
        }
        if (this.lI1I1IlIll1lI111I1l != null) {
            return this.lI1I1IlIll1lI111I1l;
        }
        if (this.IIIIlII1l11IIIIIlIll11Il1lI1l1 != null && this.Il1IIIIll1Il1I1llIl == null) {
            return this.IIIIlII1l11IIIIIlIll11Il1lI1l1;
        }
        final Rotation i1I1lI111lII1 = this.I1I1lI111lII1(vec3d);
        if (i1I1lI111lII1 != null) {
            return i1I1lI111lII1;
        }
        if (this.ll11111lI1I1111llIll != null && this.ll11111lI1I1111llIll.I1l1I111Il1l1111IIl1Il()) {
            return this.ll11111lI1I1111llIll.rotation();
        }
        if (this.I111I1I1IllI1l1III1Ill1lI != null) {
            return this.I111I1I1IllI1l1III1Ill1lI.rotation();
        }
        if (this.ll11111lI1I1111llIll != null) {
            return this.ll11111lI1I1111llIll.rotation();
        }
        if (this.Il1IIIIll1Il1I1llIl == null && this.l1II1Ill1111lll != null) {
            return this.l1II1Ill1111lll.rotation();
        }
        return (this.Il1IIIIll1Il1I1llIl == null) ? null : this.Il1IIIIll1Il1I1llIl.rotation();
    }
    
    private boolean IllI1l1l1(final Predicate<ItemStack> predicate) {
        return predicate.test(CrystalAura.GC.player.getOffHandStack()) || predicate.test(CrystalAura.GC.player.getMainHandStack()) || (this.lIlllI1ll1() != I1II1lIIl11ll1.II1Il11l111II11IIl.IIl1I1lIIII11I11IlIl1 && this.l1lll11l1l(predicate) != -1);
    }
    
    private Set<BlockPos> l1ll11111lIlIIIIllIl1IllI1l() {
        final Box boundingBox = CrystalAura.GC.player.getBoundingBox();
        final double n = boundingBox.minY + 0.5;
        final HashSet set = new HashSet();
        set.add(BlockPos.ofFloored(boundingBox.minX + 0.001, n, boundingBox.minZ + 0.001));
        set.add(BlockPos.ofFloored(boundingBox.maxX - 0.001, n, boundingBox.minZ + 0.001));
        set.add(BlockPos.ofFloored(boundingBox.minX + 0.001, n, boundingBox.maxZ - 0.001));
        set.add(BlockPos.ofFloored(boundingBox.maxX - 0.001, n, boundingBox.maxZ - 0.001));
        final LinkedHashSet set2 = new LinkedHashSet();
        for (final BlockPos blockPos : set) {
            final Iterator iterator2 = Direction.Type.HORIZONTAL.iterator();
            while (iterator2.hasNext()) {
                final BlockPos offset = blockPos.offset((Direction)iterator2.next());
                if (!set.contains(offset)) {
                    set2.add(offset);
                }
            }
        }
        return set2;
    }
    
    private boolean l1I1IlllIlI(final Vec3d vec3d, final BlockPos blockPos) {
        final Vec3d subtract = Vec3d.ofCenter((Vec3i)blockPos).subtract(vec3d);
        final double length = subtract.length();
        if (length < 1.0E-6) {
            return true;
        }
        final Vec3d multiply = subtract.multiply(0.3 / length);
        float n = 4.2f;
        double x = vec3d.x;
        double y = vec3d.y;
        double z = vec3d.z;
        final BlockPos.Mutable mutable = new BlockPos.Mutable();
        for (int n2 = 0; n > 0.0f && n2 <= length / 0.3 + 2.0; n -= 0.22500001f, x += multiply.x, y += multiply.y, z += multiply.z, ++n2) {
            mutable.set(x, y, z);
            final BlockState blockState = CrystalAura.GC.world.getBlockState((BlockPos)mutable);
            final FluidState fluidState = CrystalAura.GC.world.getFluidState((BlockPos)mutable);
            if (!blockState.isAir() || !fluidState.isEmpty()) {
                n -= (Math.max(blockState.getBlock().getBlastResistance(), fluidState.getBlastResistance()) + 0.3f) * 0.3f;
            }
            if (mutable.equals((Object)blockPos)) {
                return n > 0.0f;
            }
        }
        return false;
    }
    
    private float II1Il11l111II11IIl(final PlayerEntity playerEntity, final l1IIIIl1lII1IlIIIll1 l1IIIIl1lII1IlIIIll1) {
        final int liiIl111II11IlI111111llll1l1I = this.lIIIl111II11IlI111111llll1l1I();
        float a = -1.0f;
        if (playerEntity.timeUntilRegen - liiIl111II11IlI111111llll1l1I - (this.Il1II11II1lIIII11I1lII1l + 1) / 2 > 10) {
            a = l1IIIIl1lII1IlIIIll1.l1lII1Il11l1111;
        }
        if (l1IIIIl1lII1IlIIIll1.IllI1IIIllIll111l(CrystalAura.GC.player.age + liiIl111II11IlI111111llll1l1I)) {
            a = Math.max(a, l1IIIIl1lII1IlIIIll1.l1ll111lI1I1IIll11111);
        }
        return a;
    }
    
    private String I11lIIIlIl1l1II11ll11lll() {
        if (!this.llll1I1IIl11IlIlIlIIlII111l.isEnabled()) {
            return "\u0432\u044b\u043a\u043b\u044e\u0447\u0435\u043d\u044b \u0432 \u043d\u0430\u0441\u0442\u0440\u043e\u0439\u043a\u0430\u0445";
        }
        if (lIIIllIIIlIl1l1I1111lI1II11.IllI1l1l1((World)CrystalAura.GC.world)) {
            return "\u0432 \u044d\u0442\u043e\u043c \u043c\u0438\u0440\u0435 \u044f\u043a\u043e\u0440\u044c \u0441\u0442\u0430\u0432\u0438\u0442 \u0442\u043e\u0447\u043a\u0443 \u0432\u043e\u0437\u0440\u043e\u0436\u0434\u0435\u043d\u0438\u044f, \u0430 \u043d\u0435 \u0432\u0437\u0440\u044b\u0432\u0430\u0435\u0442\u0441\u044f";
        }
        if (!lIIIllIIIlIl1l1I1111lI1II11.II1Il11l111II11IIl((World)CrystalAura.GC.world)) {
            return "\u0438\u0437\u043c\u0435\u0440\u0435\u043d\u0438\u0435, \u0433\u0434\u0435 \u044f\u043a\u043e\u0440\u044f \u043d\u0435 \u0432\u0437\u0440\u044b\u0432\u0430\u044e\u0442\u0441\u044f (\u041d\u0438\u0436\u043d\u0438\u0439 \u043c\u0438\u0440)";
        }
        if (this.llII111I1IllIlIl1Illl()) {
            return "\u043f\u0430\u0443\u0437\u0430: \u043a\u043b\u0438\u043a\u0438 \u043f\u043e \u044f\u043a\u043e\u0440\u044f\u043c \u043d\u0435 \u043f\u0440\u043e\u0445\u043e\u0434\u0438\u043b\u0438";
        }
        if (this.IlIlI111Il111I11IIIlI1l11I()) {
            return "\u043f\u0440\u0438\u0441\u0435\u0434 \u2014 \u043a\u043b\u0438\u043a \u0443\u0439\u0434\u0451\u0442 \u043f\u0440\u0435\u0434\u043c\u0435\u0442\u0443, \u0430 \u043d\u0435 \u044f\u043a\u043e\u0440\u044e";
        }
        if (this.Animation(Items.RESPAWN_ANCHOR) == 0) {
            return "\u043d\u0435\u0442 \u044f\u043a\u043e\u0440\u0435\u0439";
        }
        if (this.Animation(Items.GLOWSTONE) == 0 && !CrystalAura.GC.player.getOffHandStack().isOf(Items.GLOWSTONE)) {
            return "\u043d\u0435\u0442 \u0441\u0432\u0435\u0442\u043e\u043a\u0430\u043c\u043d\u044f";
        }
        if (!this.IllI1l1l1(itemStack -> itemStack.isOf(Items.RESPAWN_ANCHOR)) || !this.IllI1l1l1(itemStack2 -> itemStack2.isOf(Items.GLOWSTONE))) {
            return "\u044f\u043a\u043e\u0440\u044c \u0438\u043b\u0438 \u0441\u0432\u0435\u0442\u043e\u043a\u0430\u043c\u0435\u043d\u044c \u043d\u0435 \u0432 \u0445\u043e\u0442\u0431\u0430\u0440\u0435 (\u0441\u0432\u0430\u043f \u0432\u044b\u043a\u043b / «\u0438\u0437 \u0438\u043d\u0432\u0435\u043d\u0442\u0430\u0440\u044f» \u0432\u044b\u043a\u043b)";
        }
        if (!this.I1I11lIII111lIll1(0)) {
            return "\u0437\u0430\u0440\u044f\u0434 \u2192 \u0432\u0437\u0440\u044b\u0432 \u043d\u0435 \u0441\u043f\u043b\u0430\u043d\u0438\u0440\u043e\u0432\u0430\u0442\u044c (\u0441\u0432\u0435\u0442\u043e\u043a\u0430\u043c\u0435\u043d\u044c \u0432 \u043b\u0435\u0432\u043e\u0439 / \u0441\u0432\u0430\u043f \u0432\u044b\u043a\u043b / \u0441\u043b\u043e\u0442 \u0434\u0435\u0440\u0436\u0438\u0442 \u0438\u0433\u0440\u043e\u043a)";
        }
        return null;
    }
    
    private static boolean I1lll11Il1l1lIllIll(final ItemStack itemStack) {
        return itemStack.isEmpty() || !(itemStack.getItem() instanceof BlockItem);
    }
    
    private List<PlayerEntity> l11II1IIl1IIlIll1IIl(final Vec3d vec3d) {
        final double n = this.lllllll1ll1ll1II11.IlIIl1IIl1IlI1IIl1Il1() + 6.0;
        final ArrayList list = new ArrayList();
        for (final PlayerEntity playerEntity : CrystalAura.GC.world.getPlayers()) {
            if (playerEntity != CrystalAura.GC.player && l1I1IIl111Il1l1l(playerEntity) && org.zenith.II1Il11l111II11IIl.l1I1IlllIlI().l1IIIIl1lII1IlIIIll1().l1I1IlllIlI((Entity)playerEntity) && l1I1IlllIlI(vec3d, playerEntity.getBoundingBox()) <= n * n) {
                list.add(playerEntity);
            }
        }
        return list;
    }
    
    private static boolean lIIl11l111lIIl1ll(final BlockState blockState) {
        return blockState.isOf(Blocks.OBSIDIAN) || blockState.isOf(Blocks.BEDROCK);
    }
    
    @EventTarget
    public void onRender3D(final Render3DEvent Render3DEvent) {
        if (!this.I1lIIlI11l11III1IIIllIIIIIlII.isEnabled() || CrystalAura.GC.player == null) {
            this.Il111lI11l11l11I1.clear();
            return;
        }
        final int ii11IllIIll1Ill1llIIlllIlI = CrystalAura.Gy.MojangApi().getClientColor(0).II11IllIIll1Ill1llIIlllIlI();
        final lIIIlI1III1 ll11111lI1I1111llIll = this.ll11111lI1I1111llIll;
        if (ll11111lI1I1111llIll != null) {
            if (ll11111lI1I1111llIll.IIIIIllllllI1I1l111() == I1l11IIlIIIll1l1lI1II.ll1I1IIl111llIIl1lIllII1I11l1) {
                l1l1IIlI11l11I1l1l.II1Il11l111II11IIl(II1Il11l111II11IIl(ll11111lI1I1111llIll.pos(), 0.4 + 0.6 * this.l1l1ll1IIlI11l111l11lI), l1lII1IIl1lllll1II11l11IIl.lIll1Il1lll111l11l1I1llllI(-42436, 0.6f), 1.5f);
            }
            else {
                l1l1IIlI11l11I1l1l.II1Il11l111II11IIl(new Box(ll11111lI1I1111llIll.pos()), l1lII1IIl1lllll1II11l11IIl.lIll1Il1lll111l11l1I1llllI(lIIl11l111lIIl1ll(ll11111lI1I1111llIll.IIIIIllllllI1I1l111()) ? -5018625 : (ll11111lI1I1111llIll.I1l1I111Il1l1111IIl1Il() ? ii11IllIIll1Ill1llIIlllIlI : -15812), 0.35f), 1.5f);
            }
        }
        final lIIIlI1III1 i111I1I1IllI1l1III1Ill1lI = this.I111I1I1IllI1l1III1Ill1lI;
        if (i111I1I1IllI1l1III1Ill1lI != null && this.Il1IIIIll1Il1I1llIl == null) {
            l1l1IIlI11l11I1l1l.II1Il11l111II11IIl(new Box(i111I1I1IllI1l1III1Ill1lI.pos()), l1lII1IIl1lllll1II11l11IIl.lIll1Il1lll111l11l1I1llllI(-15812, 0.3f), 1.5f);
        }
        final long currentTimeMillis = System.currentTimeMillis();
        final Iterator<I1I1lI111lII1> iterator = this.Il111lI11l11l11I1.iterator();
        while (iterator.hasNext()) {
            final I1I1lI111lII1 i1I1lI111lII1 = iterator.next();
            final float n = (currentTimeMillis - i1I1lI111lII1.time()) / 400.0f;
            if (n >= 1.0f) {
                iterator.remove();
            }
            else {
                l1l1IIlI11l11I1l1l.II1Il11l111II11IIl(II1Il11l111II11IIl(i1I1lI111lII1.pos(), 1.0 - 0.4 * n), l1lII1IIl1lllll1II11l11IIl.lIll1Il1lll111l11l1I1llllI(i1I1lI111lII1.lllIlI1I11lI1II1111III1l() ? -5018625 : ii11IllIIll1Ill1llIIlllIlI, 1.0f - n), 1.5f);
            }
        }
    }
    
    private void lII11lll11l11IlIlI() {
        if (this.lIIlIIIIll11l11II1II.isEmpty()) {
            this.llII1lI1llIllI1111Ill1.clear();
            return;
        }
        for (final Map.Entry entry : this.lIIlIIIIll11l11II1II.entrySet()) {
            if (!((Integer)entry.getValue()).equals(this.llII1lI1llIllI1111Ill1.put((Long)entry.getKey(), (Integer)entry.getValue()))) {
                this.I11llIll11III1lI.UserSearchApi(BlockPos.fromLong((long)entry.getKey()));
            }
        }
        this.llII1lI1llIllI1111Ill1.keySet().retainAll(this.lIIlIIIIll11l11II1II.keySet());
    }
    
    public boolean Animation(final Entity entity) {
        return this.isEnabled() && this.lIIIII1III1IIlII1lI111lIIll.isEnabled() && this.IlllllI1I1llIIl11 != Long.MIN_VALUE && entity == this.lIII1I1lI11lI1llI1lI && CrystalAura.GC.player != null && this.Ill11l1Ill1lIlIIII111lIIll.containsKey(this.IlllllI1I1llIIl11) && CrystalAura.GC.player.age - this.ll1IllI1Ill <= this.Il1II11II1lIIII11I1lII1l + 4;
    }
    
    private void II1Il11l111II11IIl(final List<l1IIl11lI> list, final Vec3d vec3d, final double n, final double n2, final EndCrystalEntity endCrystalEntity) {
        final HashSet set = new HashSet();
        final Iterator<IIIlll111l111> iterator = this.llI1l1IIlIl1l.iterator();
        while (iterator.hasNext()) {
            final Box i11I1lI11l1lIll1I1llI1I11Ill = iterator.next().I11I1lI11l1lIll1I1llI1I11Ill();
            final int floor = MathHelper.floor(i11I1lI11l1lIll1I1llI1I11Ill.minY + 0.001);
            for (int i = MathHelper.floor(i11I1lI11l1lIll1I1llI1I11Ill.minX + 0.001); i <= MathHelper.floor(i11I1lI11l1lIll1I1llI1I11Ill.maxX - 0.001); ++i) {
                for (int j = MathHelper.floor(i11I1lI11l1lIll1I1llI1I11Ill.minZ + 0.001); j <= MathHelper.floor(i11I1lI11l1lIll1I1llI1I11Ill.maxZ - 0.001); ++j) {
                    final BlockPos blockPos = new BlockPos(i, floor, j);
                    if (set.add(blockPos.asLong()) && !this.lII1Il1l1l.containsKey(blockPos.asLong())) {
                        if (l1I1IlllIlI(vec3d, new Box(blockPos)) <= n * n) {
                            final BlockState blockState = CrystalAura.GC.world.getBlockState(blockPos);
                            final VoxelShape collisionShape = blockState.getCollisionShape((BlockView)CrystalAura.GC.world, blockPos);
                            if (!blockState.isReplaceable() && !collisionShape.isEmpty()) {
                                if (collisionShape.getBoundingBox().offset(blockPos).intersects(i11I1lI11l1lIll1I1llI1I11Ill)) {
                                    final int l1I1IlllIlI = this.l1I1IlllIlI(blockPos, blockState);
                                    if (l1I1IlllIlI > 0) {
                                        final float n3 = this.II1Il11l111II11IIl(blockPos, l1I1IlllIlI) + 1.0f;
                                        for (int k = -2; k <= 2; ++k) {
                                            for (int tracers = -2; tracers <= 2; ++tracers) {
                                                for (int n4 = -1; n4 <= 0; ++n4) {
                                                    final BlockPos add = blockPos.add(k, n4, tracers);
                                                    if (lIIl11l111lIIl1ll(CrystalAura.GC.world.getBlockState(add)) && this.l1I1IlllIlI(add, (Entity)endCrystalEntity)) {
                                                        if (l1I1IlllIlI(vec3d, NetRegionManager(add)) <= n2 * n2) {
                                                            this.II1Il11l111II11IIl(list, blockPos, I1l11IIlIIIll1l1lI1II.ll1I1IIl111llIIl1lIllII1I11l1, CloudAvatarApi(add), 6.0f, blockPos, null, n3, l1I1IlllIlI);
                                                        }
                                                    }
                                                }
                                            }
                                        }
                                    }
                                }
                            }
                        }
                    }
                }
            }
        }
    }
    
    private boolean Il1I11IllIlIll() {
        return this.lIIll1llIll11I11Il(this.IIlII1lIl1ll1IIIlI, this.IIIl111II11l1IllI1Il1lIIl1l1lI.I11llI1l11ll());
    }
    
    private static double II1Il11I11lIlII1I1l11lIlIIl1l(final ItemStack itemStack) {
        final double[] array = { 0.0 };
        itemStack.applyAttributeModifiers(EquipmentSlot.MAINHAND, (registryEntry, entityAttributeModifier) -> {
            if (registryEntry.equals((Object)EntityAttributes.ATTACK_DAMAGE) && entityAttributeModifier.operation() == EntityAttributeModifier.Operation.ADD_VALUE) {
                final int n;
                array2[n] += entityAttributeModifier.value();
            }
            return;
        });
        return array[0];
    }
    
    private void II1Il11l111II11IIl(final PlayerActionC2SPacket playerActionC2SPacket) {
        if (CrystalAura.GC.player == null || CrystalAura.GC.world == null) {
            return;
        }
        final long currentTimeMillis = System.currentTimeMillis();
        if (playerActionC2SPacket.getAction() == PlayerActionC2SPacket.Action.START_DESTROY_BLOCK) {
            final long n = currentTimeMillis - this.Il11lIlI1l1l1IIl11l11I;
            this.I1Il1l1lIl11Illl1 = ((n >= 275L) ? (this.I1Il1l1lIl11Illl1 * 0.9) : (this.I1Il1l1lIl11Illl1 + 300.0 - n));
            this.I1Il1l1lIl11Illl1 = MathHelper.clamp(this.I1Il1l1lIl11Illl1, -1000.0, 1000.0);
            this.I1Il1lIl1I11IlIIlIl1Il1IlIlI = currentTimeMillis - ((this.lIIlI1lll1IlllI == null) ? 50 : 0);
            this.lIIlI1lll1IlllI = playerActionC2SPacket.getPos().toImmutable();
            this.llIl1Il1ll1I = CrystalAura.GC.world.getBlockState(this.lIIlI1lll1IlllI);
            this.llI1lI11111IlllIlI1ll1II1ll1l = this.II1Il11l111II11IIl(this.lIIlI1lll1IlllI, this.llIl1Il1ll1I, CrystalAura.GC.player.getMainHandStack());
        }
        else if (playerActionC2SPacket.getAction() == PlayerActionC2SPacket.Action.STOP_DESTROY_BLOCK && this.lIIlI1lll1IlllI != null) {
            final double l1lIIl1IlI1IIII1llIII1l1lI = this.l1lIIl1IlI1IIII1llIII1l1lI(currentTimeMillis);
            this.lII1lI1II1I1II = MathHelper.clamp(this.lII1lI1II1I1II, -1000.0, 1000.0);
            this.lII1lI1II1I1II = ((l1lIIl1IlI1IIII1llIII1l1lI < 25.0) ? (this.lII1lI1II1I1II * 0.9) : (this.lII1lI1II1I1II + l1lIIl1IlI1IIII1llIII1l1lI));
            final long n2 = currentTimeMillis;
            this.I1Il1lIl1I11IlIIlIl1Il1IlIlI = n2;
            this.Il11lIlI1l1l1IIl11l11I = n2;
        }
    }
    
    private boolean IIll11l1Il1Il1Il1l1llI11II() {
        if (this.II1IlIIIlI == null) {
            return false;
        }
        final int n = this.IIlllIllI111lIII1l1 - CrystalAura.GC.player.age;
        if (n < 0 || n > 60) {
            if (this.Illl1IllllIllIllII()) {
                this.Ill111lllI1lI1l1IIIl1.II1Il11l111II11IIl("SURROUND", "\u0437\u0430\u0441\u0442\u0440\u043e\u0439\u043a\u0430 %s \u0441\u043d\u044f\u0442\u0430: \u0432\u0440\u0435\u043c\u044f \u0432\u044b\u0448\u043b\u043e", CaptchaLogger(this.II1IlIIIlI));
            }
            this.II1IlIIIlI = null;
            return false;
        }
        return this.IlIIl1llI1ll() == null;
    }
    
    private void II1Il11l111II11IIl(final List<lIIl11l111lIIl1ll> list, final float n, final Rotation iii1I1III11II11llllIlII) {
        if (this.Il1IIIIll1Il1I1llIl != null || !this.Ill1ll1l11l111()) {
            return;
        }
        final double ii11ll1I = this.II11ll1I();
        final Vec3d eyePos = CrystalAura.GC.player.getEyePos();
        for (int n2 = 0; n2 < list.size() && n2 < 6; ++n2) {
            final lIIl11l111lIIl1ll liIl11l111lIIl1ll = list.get(n2);
            final l11II1IIl1IIlIll1IIl ii1Il11l111II11IIl = this.II1Il11l111II11IIl(CloudAvatarApi(liIl11l111lIIl1ll.pos()), 6.0f, null, null, false);
            if (ii1Il11l111II11IIl != null && ii1Il11l111II11IIl.I1l1I111Il1l1111IIl1Il()) {
                if (ii1Il11l111II11IIl.value() - n >= 4.0f) {
                    final EndCrystalEntity iiiiIlIIlIll1IlIl11 = liIl11l111lIIl1ll.IIIIIlIIlIll1IlIl11();
                    if (!iiiiIlIIlIll1IlIl11.getBlockPos().down().equals((Object)liIl11l111lIIl1ll.pos())) {
                        if (l1I1IlllIlI(eyePos, iiiiIlIIlIll1IlIl11.getBoundingBox()) <= ii11ll1I * ii11ll1I) {
                            if (!this.lII11l11lIIII1I1I1I111I1I1.contains(iiiiIlIIlIll1IlIl11.getId()) || this.II1Il11l111II11IIl(iiiiIlIIlIll1IlIl11.getEntityPos(), 6.0f, null, null, true) == null) {
                                final float ii1Il11l111II11IIl2 = this.I11llIll11III1lI.II1Il11l111II11IIl(iiiiIlIIlIll1IlIl11.getEntityPos(), 6.0f, (LivingEntity)CrystalAura.GC.player, (this.II1ll1l11lllIIl != null) ? this.II1ll1l11lllIIl : CrystalAura.GC.player.getBoundingBox(), null, null);
                                if (ii1Il11l111II11IIl2 <= this.IIl1l1llIlIll11II11I1.IlIIl1IIl1IlI1IIl1Il1()) {
                                    if (ii1Il11l111II11IIl2 < this.l1III11lIIlII1Il1IlIl()) {
                                        final Rotation iii1I1III11II11llllIlII2 = (this.l1I1IlllIlI(this.I111IIl1l1l, iii1I1III11II11llllIlII, iiiiIlIIlIll1IlIl11) != null) ? iii1I1III11II11llllIlII : this.II1Il11l111II11IIl(this.I111IIl1l1l, iii1I1III11II11llllIlII, iiiiIlIIlIll1IlIl11);
                                        if (iii1I1III11II11llllIlII2 != null) {
                                            this.Il1IIIIll1Il1I1llIl = new lIIIlI1III1(I1l11IIlIIIll1l1lI1II.IlllIII1l1Il11IIllI1l1l1l, iiiiIlIIlIll1IlIl11, iiiiIlIIlIll1IlIl11.getBlockPos().down(), iii1I1III11II11llllIlII2, 0.0f, ii1Il11l111II11IIl2, ii1Il11l111II11IIl.value() - 4.0f, true, ii1Il11l111II11IIl.I1II1II1III11Il1());
                                            this.lllI1I1lllI.addFirst(this.Il1IIIIll1Il1I1llIl);
                                            return;
                                        }
                                    }
                                }
                            }
                        }
                    }
                }
            }
        }
    }
    
    private int Ill1I1I111IIlI() {
        return this.lI11II1lI11llI1I1lIIl(false);
    }
    
    private boolean PotionItemFilter(final BlockPos blockPos) {
        return this.l1I1IlllIlI(blockPos, this.l1l1Il11l1lllI1IIlIlI1);
    }
    
    private lIIIlI1III1 IIIlll111l111(final Rotation iii1I1III11II11llllIlII) {
        final Box boundingBox = CrystalAura.GC.player.getBoundingBox();
        final BlockPos.Mutable mutable = new BlockPos.Mutable();
        BlockPos immutable = null;
        double n = Double.MAX_VALUE;
        for (int i = MathHelper.floor(boundingBox.minX); i <= MathHelper.floor(boundingBox.maxX); ++i) {
            for (int j = MathHelper.floor(boundingBox.minZ); j <= MathHelper.floor(boundingBox.maxZ); ++j) {
                for (int k = MathHelper.floor(boundingBox.minY); k <= MathHelper.floor(boundingBox.maxY); ++k) {
                    mutable.set(i, k, j);
                    if (CrystalAura.GC.world.getBlockState((BlockPos)mutable).isIn(BlockTags.FIRE)) {
                        if (boundingBox.intersects(new Box((BlockPos)mutable))) {
                            final double squaredDistanceTo = CrystalAura.GC.player.getEntityPos().squaredDistanceTo(Vec3d.ofCenter((Vec3i)mutable));
                            if (squaredDistanceTo < n) {
                                n = squaredDistanceTo;
                                immutable = mutable.toImmutable();
                            }
                        }
                    }
                }
            }
        }
        if (immutable == null) {
            return null;
        }
        final Rotation ii1Il11l111II11IIl = this.II1Il11l111II11IIl(immutable, null, this.I111IIl1l1l, iii1I1III11II11llllIlII);
        if (ii1Il11l111II11IIl == null) {
            return null;
        }
        if (this.Illl1IllllIllIllII() && !immutable.equals((Object)this.I1I1l1llIll1lIIlI11)) {
            this.I1I1l1llIll1lIIlI11 = immutable;
            this.Ill111lllI1lI1l1IIIl1.II1Il11l111II11IIl("FIRE", "\u043e\u0433\u043e\u043d\u044c \u0443 \u043d\u043e\u0433 \u0432 %s \u2014 \u0433\u0430\u0441\u0438\u043c", CaptchaLogger(immutable));
        }
        return new lIIIlI1III1(I1l11IIlIIIll1l1lI1II.ll1I1IIl111llIIl1lIllII1I11l1, null, immutable, ii1Il11l111II11IIl, 0.0f, 0.0f, 30.0f, true, this.I1lI1ll1lII1II1l1Il1IlIll1());
    }
    
    private boolean Il11Il1l1lIIl11IlI1() {
        if (this.PreRenderTickEvent(this.Il11l11l1llIllIl1I11Il1lIllI) <= 100) {
            return true;
        }
        for (final IIIlll111l111 iiIlll111l111 : this.llI1l1IIlIl1l) {
            if ((IIlIlll11I1III1IIlIl111111ll(iiIlll111l111.lII1111IlI1l1I1lI11ll().getMainHandStack()) || IIlIlll11I1III1IIlIl111111ll(iiIlll111l111.lII1111IlI1l1I1lI11ll().getOffHandStack())) && iiIlll111l111.llIIl1lI1I1I111lIllIIl1II().distanceTo(CrystalAura.GC.player.getEntityPos()) <= 7.0) {
                return true;
            }
        }
        return false;
    }
    
    private ItemStack IllI111l1lIlIIIl() {
        final int selectedSlot = CrystalAura.GC.player.getInventory().getSelectedSlot();
        return (this.IlIIIl1IIIlIIl1 != -1 && selectedSlot != this.IlIIIl1IIIlIIl1) ? CrystalAura.GC.player.getInventory().getStack(this.IlIIIl1IIIlIIl1) : CrystalAura.GC.player.getMainHandStack();
    }
    
    private Rotation Illll1l1l1Il(final Rotation iii1I1III11II11llllIlII) {
        final float ilIIl1Ill1II11l1 = this.IIIl111II11l1IllI1Il1lIIl1l1lI.IlIIl1Ill1II11l1();
        if (ilIIl1Ill1II11l1 >= 180.0f) {
            return iii1I1III11II11llllIlII;
        }
        final Rotation i1IIIII1IIlIIllIlI1I1l1l1lIII = CrystalAura.GA.I1IIIII1IIlIIllIlI1I1l1l1lIII();
        return new Rotation(i1IIIII1IIlIIllIlI1I1l1l1lIII.I1lIlI1lI11I1lIIII() + MathHelper.clamp(MathHelper.wrapDegrees(iii1I1III11II11llllIlII.I1lIlI1lI11I1lIIII() - i1IIIII1IIlIIllIlI1I1l1l1lIII.I1lIlI1lI11I1lIIII()), -ilIIl1Ill1II11l1, ilIIl1Ill1II11l1), MathHelper.clamp(i1IIIII1IIlIIllIlI1I1l1l1lIII.lIl11l1I1lllI1I1l() + MathHelper.clamp(iii1I1III11II11llllIlII.lIl11l1I1lllI1I1l() - i1IIIII1IIlIIllIlI1I1l1l1lIII.lIl11l1I1lllI1I1l(), -ilIIl1Ill1II11l1, ilIIl1Ill1II11l1), -90.0f, 90.0f));
    }
    
    private float II1Il11l111II11IIl(final IIIlll111l111 iiIlll111l111, final float n, final boolean b) {
        if (!this.Ill11ll11II1l1I111lI.isEnabled() || !iiIlll111l111.lIll11l1lII1IIl()) {
            return 0.0f;
        }
        if (b) {
            final float n2 = -Math.min(4.0f, (n - iiIlll111l111.I111II1l11()) * 0.5f);
            return (iiIlll111l111.I1II1IllI1() <= 10) ? (n2 + 4.0f) : n2;
        }
        final float n3 = iiIlll111l111.I111II1l11() - n;
        return (n3 > 0.0f && n3 < 2.0f) ? 2.5f : 0.0f;
    }
    
    private static String CaptchaLogger(final BlockPos blockPos) {
        return blockPos.getX() + "," + blockPos.getY() + "," + blockPos.getZ();
    }
    
    public void ll1I1IllIII111l1lllIIll(final String s) {
        if (this.l1lI1I1llI.isEnabled() && this.Ill111lllI1lI1l1IIIl1.active()) {
            this.Ill111lllI1lI1l1IIIl1.II1Il11l111II11IIl("TOTEM", "%s (\u0432 \u0440\u0443\u043a\u0435 \u0443 \u043a\u043b\u0438\u0435\u043d\u0442\u0430: %s)", s, (CrystalAura.GC.player == null) ? "?" : Ill111IlI11l(CrystalAura.GC.player.getOffHandStack().getItem()));
        }
    }
    
    private boolean lIIl11l111lIIl1ll(final Vec3d vec3d, final Vec3d vec3d2) {
        final BlockHitResult raycast = CrystalAura.GC.world.raycast(new RaycastContext(vec3d, vec3d2, RaycastContext.ShapeType.OUTLINE, RaycastContext.FluidHandling.NONE, (Entity)CrystalAura.GC.player));
        return raycast.getType() == HitResult.Type.BLOCK && vec3d.squaredDistanceTo(raycast.getPos()) + 1.0E-4 < vec3d.squaredDistanceTo(vec3d2);
    }
    
    private void IlI1IlIl1l1llll1IIIIIlll1Il(final String key) {
        if (this.I1I11I1l1lI1llIl1III()) {
            this.I11Il1III11IIlIII1Il11.merge(key, 1, Integer::sum);
        }
    }
    
    private void II1Il11l111II11IIl(final BlockPos blockPos, final boolean b, final boolean b2, final int n) {
        final Double n2 = this.lII11I1I1lll11I1l.remove(IllI1l1l1(blockPos, (int)(b ? 0 : 1)));
        final int n3 = this.l1ll1lIl1llllll1() + 2;
        if (n2 == null || this.PreRenderTickEvent(this.I1I1IlI11l) <= n3 || this.NetRegionManager(n, n3) || this.ll1l11l11l1llI1(n3)) {
            return;
        }
        if (!b2 && b) {
            final Box expand = l1I1lI1I11(blockPos).expand(0.6);
            for (final IIIlll111l111 iiIlll111l111 : this.llI1l1IIlIl1l) {
                if (this.lI1IlIl1I11II111l11l(iiIlll111l111.lII1111IlI1l1I1lI11ll()).intersects(expand) || iiIlll111l111.I11I1lI11l1lIll1I1llI1I11Ill().intersects(expand)) {
                    return;
                }
            }
        }
        if (b2) {
            if (n2 >= this.lI1l11lIII1 - 0.2) {
                this.lI1l11lIII1 = Math.min(6.0, this.lI1l11lIII1 + 0.05);
            }
            this.l1lII1I1I1l1lII.removeIf(l1I1IIl111Il1l1l2 -> l1I1IIl111Il1l1l2.I1II1lI1I1IlI() <= n5);
            return;
        }
        if (n2 <= 3.5 || n2 - 0.05 >= this.lI1l11lIII1) {
            return;
        }
        int n4 = 0;
        double a = n2;
        for (final l1I1IIl111Il1l1l l1I1IIl111Il1l1l : this.l1lII1I1I1l1lII) {
            if (Math.abs(l1I1IIl111Il1l1l.I1II1lI1I1IlI() - n2) <= 0.25 && n - l1I1IIl111Il1l1l.l1l1IlllllI111l1II1IIIl1() > 2) {
                ++n4;
                a = Math.min(a, l1I1IIl111Il1l1l.I1II1lI1I1IlI());
            }
        }
        if (n4 + 1 < 3) {
            this.l1lII1I1I1l1lII.add(new l1I1IIl111Il1l1l(n2, n));
            return;
        }
        final double max = Math.max(3.5, a - 0.05);
        this.l1lII1I1I1l1lII.removeIf(l1I1IIl111Il1l1l3 -> Math.abs(l1I1IIl111Il1l1l3.I1II1lI1I1IlI() - n6) <= 0.25);
        if (max < this.lI1l11lIII1) {
            this.lI1l11lIII1 = max;
            if (this.Illl1IllllIllIllII()) {
                this.Ill111lllI1lI1l1IIIl1.II1Il11l111II11IIl("REACH", "\u0443\u0441\u0442\u0430\u043d\u043e\u0432\u043a\u0438 \u0441 ~%.2f \u0431 \u0441\u0435\u0440\u0432\u0435\u0440 \u043e\u0442\u043a\u043b\u043e\u043d\u0438\u043b %range \u0440\u0430\u0437\u0430 \u043f\u043e\u0434\u0440\u044f\u0434 \u2014 \u043f\u0440\u0435\u0434\u0435\u043b \u0443\u0441\u0442\u0430\u043d\u043e\u0432\u043a\u0438 \u0442\u0435\u043f\u0435\u0440\u044c %.2f \u0431", n2, 3, this.lI1l11lIII1);
            }
        }
    }
    
    private boolean II1Il11l111II11IIl(final Vec3d vec3d, final BlockPos blockPos) {
        for (final PlayerEntity playerEntity : this.I1I11IIII1IIIl1lIII1IIlIl1Il1l) {
            final float ii1Il11l111II11IIl = this.I11llIll11III1lI.II1Il11l111II11IIl(vec3d, 5.0f, (LivingEntity)playerEntity, this.lI1IlIl1I11II111l11l(playerEntity), blockPos, null);
            if (ii1Il11l111II11IIl > this.IIl1l1llIlIll11II11I1.IlIIl1IIl1IlI1IIl1Il1() || ii1Il11l111II11IIl >= IIIlll111l111(playerEntity) - 0.5f) {
                return true;
            }
        }
        return false;
    }
    
    private I1II1lIIl11ll1.II1Il11l111II11IIl lIlllI1ll1() {
        final I1II1lIIl11ll1.II1Il11l111II11IIl l1l1IIIIl1IIllIIIlI = this.IIIl111II11l1IllI1Il1lIIl1l1lI.l1l1IIIIl1IIllIIIlI();
        if (l1l1IIIIl1IIllIIIlI == I1II1lIIl11ll1.II1Il11l111II11IIl.l1lIIllIlII11l1l1I && this.lIl11Il1lIlll1ll1()) {
            return I1II1lIIl11ll1.II1Il11l111II11IIl.Illl1llI1I111Il111IlIl1I;
        }
        return (l1l1IIIIl1IIllIIIlI != I1II1lIIl11ll1.II1Il11l111II11IIl.IIl1I1lIIII11I11IlIl1 && AutoTotem.l1ll11lllIlIlll1l11I1II1lll.Il1Il1l1IlllIIl1()) ? I1II1lIIl11ll1.II1Il11l111II11IIl.l1lIIllIlII11l1l1I : l1l1IIIIl1IIllIIIlI;
    }
    
    private int l1ll1lIl1llllll1() {
        return MathHelper.clamp(this.Il1II11II1lIIII11I1lII1l + 3, 3, 20);
    }
    
    private static String l1I1IIl111Il1l1l(final Vec3d vec3d) {
        return String.format(Locale.ROOT, "%.3f,%.3f,%.3f", vec3d.x, vec3d.y, vec3d.z);
    }
    
    private boolean l1I1lI1I11(final int n, final int n2) {
        if (CrystalAura.GC.player == null) {
            return true;
        }
        final ChunkPos chunkPos = CrystalAura.GC.player.getChunkPos();
        return Math.abs(n - chunkPos.x) <= 3 && Math.abs(n2 - chunkPos.z) <= 3;
    }
    
    private Box[] II1Il11l111II11IIl(final PlayerEntity playerEntity, final Box box, final Vec3d vec3d, final int n) {
        final Box[] array = new Box[n + 1];
        array[0] = box;
        Box offset = box;
        double x = vec3d.x;
        double y = vec3d.y;
        double z = vec3d.z;
        int n2 = 0;
        for (int i = 1; i <= n; ++i) {
            if (n2 == 0) {
                final Vec3d adjustMovementForCollisions = Entity.adjustMovementForCollisions((Entity)playerEntity, new Vec3d(x, y, z), offset, (World)CrystalAura.GC.world, (List)List.of());
                n2 = ((y < 0.0 && adjustMovementForCollisions.y > y + 1.0E-4) ? 1 : 0);
                if (Math.abs(adjustMovementForCollisions.x - x) > 1.0E-4) {
                    x = 0.0;
                }
                if (Math.abs(adjustMovementForCollisions.z - z) > 1.0E-4) {
                    z = 0.0;
                }
                offset = offset.offset(adjustMovementForCollisions);
                y = (y - 0.08) * 0.98;
                x *= 0.91;
                z *= 0.91;
            }
            array[i] = offset;
        }
        return array;
    }
    
    public boolean III1I1Il1I1l1I1() {
        return this.isEnabled() && this.IlIIlI11l11ll1IlIIIlIlI1 != null;
    }
    
    private lIIIlI1III1 II1Il11l111II11IIl(final EndCrystalEntity endCrystalEntity, final Rotation iii1I1III11II11llllIlII) {
        final long long1 = endCrystalEntity.getBlockPos().down().asLong();
        final BlockPos blockPos = this.IlI11lI1I1Il1l1I1llI11l1l.get(long1);
        if (blockPos == null) {
            return null;
        }
        if (CrystalAura.GC.world.getBlockState(blockPos).isReplaceable() || !this.lII11l11lIIII1I1I1I111I1I1.contains(endCrystalEntity.getId())) {
            this.IlI11lI1I1Il1l1I1llI11l1l.remove(long1);
            return null;
        }
        final Box box = (this.II1ll1l11lllIIl != null) ? this.II1ll1l11lllIIl : CrystalAura.GC.player.getBoundingBox();
        final Vec3d entityPos = endCrystalEntity.getEntityPos();
        final float ii1Il11l111II11IIl = this.I11llIll11III1lI.II1Il11l111II11IIl(entityPos, 6.0f, (LivingEntity)CrystalAura.GC.player, box, null, null);
        if (ii1Il11l111II11IIl > this.IIl1l1llIlIll11II11I1.IlIIl1IIl1IlI1IIl1Il1() || ii1Il11l111II11IIl >= this.l1III11lIIlII1Il1IlIl() || !this.lIllllII11IIIll11I(ii1Il11l111II11IIl) || this.lIIIlI1III1(entityPos)) {
            return null;
        }
        final Rotation iii1I1III11II11llllIlII2 = (this.l1I1IlllIlI(this.I111IIl1l1l, iii1I1III11II11llllIlII, endCrystalEntity) != null) ? iii1I1III11II11llllIlII : this.II1Il11l111II11IIl(this.I111IIl1l1l, iii1I1III11II11llllIlII, endCrystalEntity);
        if (iii1I1III11II11llllIlII2 == null) {
            return null;
        }
        return new lIIIlI1III1(I1l11IIlIIIll1l1lI1II.IlllIII1l1Il11IIllI1l1l1l, endCrystalEntity, endCrystalEntity.getBlockPos().down(), iii1I1III11II11llllIlII2, 0.0f, ii1Il11l111II11IIl, 1.0f, true, this.I1lI1ll1lII1II1l1Il1IlIll1());
    }
    
    private void II1Il11l111II11IIl(final boolean b, final boolean b2) {
        if (CrystalAura.GC.player == null || CrystalAura.GC.interactionManager == null) {
            return;
        }
        this.III1Il1Il1();
        if (this.lI1lIlIlll == -1 || this.IlIIlI11l11ll1IlIIIlIlI1 != null || this.lIlI1I1l11111llIlllII1 != -1) {
            return;
        }
        if (!b && this.PreRenderTickEvent(this.lIII1Il1lllIlIIII1I) <= 60) {
            return;
        }
        if (CrystalAura.GC.player.getInventory().getSelectedSlot() == this.I1IlII1IIllIlIII && this.lI1lIlIlll != this.I1IlII1IIllIlIII) {
            if (!b2 && !this.ll1IlllI1l()) {
                return;
            }
            CrystalAura.GC.player.getInventory().setSelectedSlot(this.lI1lIlIlll);
            CrystalAura.GC.interactionManager.syncSelectedSlot();
            ++this.lI1l111ll1IlI11IIllI1I;
            this.IllIlIlllI1IlII1 = this.lI1lIlIlll;
            if (this.Illl1IllllIllIllII()) {
                this.Ill111lllI1lI1l1IIIl1.II1Il11l111II11IIl("SWAP", "\u043c\u0435\u0447 \u0431\u043e\u043b\u044c\u0448\u0435 \u043d\u0435 \u043d\u0443\u0436\u0435\u043d \u2014 \u0432\u043e\u0437\u0432\u0440\u0430\u0449\u0430\u0435\u043c \u0441\u043b\u043e\u0442 %range", this.lI1lIlIlll);
            }
        }
        this.lI1lIlIlll = -1;
        this.I1IlII1IIllIlIII = -1;
    }
    
    private boolean II1Il11l111II11IIl(final EndCrystalEntity endCrystalEntity, final int n) {
        this.I1I111llII1IIlll11I = null;
        if (this.lIl11Il1lIlll1ll1() && this.llIl1IlIlI1()) {
            this.I1I111llII1IIlll11I = "Grim: \u0432 \u044d\u0442\u043e\u043c \u0442\u0438\u043a\u0435 \u0443\u0436\u0435 \u0431\u044b\u043b\u043e \u0434\u0435\u0439\u0441\u0442\u0432\u0438\u0435 \u2014 \u0443\u0434\u0430\u0440 \u0441\u043b\u0435\u0434\u0443\u044e\u0449\u0438\u043c";
            return false;
        }
        if (this.II1Il11l111II11IIl(endCrystalEntity)) {
            this.I1I111llII1IIlll11I = "\u043a\u0440\u0438\u0441\u0442\u0430\u043b\u043b \u043f\u0435\u0440\u0435\u0436\u0438\u043b 3 \u0443\u0434\u0430\u0440\u0430 \u2014 \u043d\u0435 \u0431\u044c\u0451\u043c, \u043f\u043e\u043a\u0430 \u043d\u0435 \u0441\u0434\u0432\u0438\u043d\u0435\u043c\u0441\u044f \u043d\u0430 \u0431\u043b\u043e\u043a";
            return false;
        }
        this.Il1II11111lIl1l1lllllllI11I(n);
        final boolean iIl1IllI1I1Il1 = this.IIl1IllI1I1Il1();
        if (iIl1IllI1I1Il1 && this.I1I111II1Il1IlIlIll1I111lI1l.isEnabled() && !this.lII11l11I1lIl11II11II1Il1lll(n)) {
            return false;
        }
        if (!this.Il1Il1IlIlllIlll1IIIIlIlIlI1I()) {
            return false;
        }
        final boolean contains = CrystalAura.GC.player.getMainHandStack().contains(DataComponentTypes.MINIMUM_ATTACK_CHARGE);
        CrystalAura.GC.interactionManager.attackEntity((PlayerEntity)CrystalAura.GC.player, (Entity)endCrystalEntity);
        CrystalAura.GC.player.swingHand(Hand.MAIN_HAND);
        final int id = endCrystalEntity.getId();
        this.llI1I1llllllIIl1IlIlI1.put(id, n + this.l1ll1lIl1llllll1());
        final BlockPos blockPos = this.IlI11lI1I1Il1l1I1llI11l1l.get(endCrystalEntity.getBlockPos().down().asLong());
        if (blockPos != null) {
            this.l1lI1ll1III1II1IIl111.put(blockPos.asLong(), n);
        }
        this.IIl1l111ll1IIIIl1I1lIllI1Il.put(id, Math.sqrt(l1I1IlllIlI(CrystalAura.GC.player.getEyePos(), endCrystalEntity.getBoundingBox())));
        if (iIl1IllI1I1Il1 || contains || this.I1Il1I11lIlllIII1lI1I1IIlI1lII() || this.NetRegionManager(n, this.l1ll1lIl1llllll1())) {
            this.IlIll1IlIIl1IIIlI1I1l.add(id);
        }
        else {
            this.IlIll1IlIIl1IIIlI1I1l.remove(id);
        }
        if (iIl1IllI1I1Il1 && !this.I1I111II1Il1IlIlIll1I111lI1l.isEnabled()) {
            this.l1I1I1lllIIlllIl1IlllIl11II.add(id);
        }
        else {
            this.l1I1I1lllIIlllIl1IlllIl11II.remove(id);
        }
        this.Il11llI1III1lI1Il1IlI = new Ill111IlI11l(endCrystalEntity.getEntityPos(), 6.0f, null, n);
        this.lll1lllII1lIIIllI1IIlIl1lllll.add(this.Il11llI1III1lI1Il1IlI);
        this.II1Il11l111II11IIl(endCrystalEntity.getEntityPos(), 6.0f, null, n);
        this.llI11ll1II1 = n;
        ++this.lIIl1lIIl1lI1ll;
        this.lIlI1l1IlIl1IIII();
        return true;
    }
    
    private boolean I1I1lI111lII1(final BlockPos blockPos) {
        return new Box(blockPos).intersects(CrystalAura.GC.player.getBoundingBox().stretch(CrystalAura.GC.player.getVelocity().multiply(2.0)).expand(0.1));
    }
    
    private boolean II1Il11l111II11IIl(final l11II1IIl1IIlIll1IIl l11II1IIl1IIlIll1IIl) {
        final PlayerEntity i1II1II1III11Il1 = l11II1IIl1IIlIll1IIl.I1II1II1III11Il1();
        return i1II1II1III11Il1 != null && l11II1IIl1IIlIll1IIl.III1II1lIIIIl1() >= IIIlll111l111(i1II1II1III11Il1) && !lIll1Il1lll111l11l1I1llllI(i1II1II1III11Il1);
    }
    
    private Item I11111l11lI() {
        if (this.IllI1l1l1(itemStack -> itemStack.isOf(Items.COBWEB))) {
            return Items.COBWEB;
        }
        return this.I1IlIl1lII1I();
    }
    
    private BlockPos l1I1IlllIlI(final l1IIl11lI l1IIl11lI) {
        final BlockPos pos = l1IIl11lI.pos();
        final Vec3d vec3d = (l1IIl11lI.IIIIIllllllI1I1l111() == I1l11IIlIIIll1l1lI1II.Il11l1lI) ? CloudAvatarApi(pos) : Vec3d.ofCenter((Vec3i)pos);
        final BlockHitResult raycast = CrystalAura.GC.world.raycast(new RaycastContext(this.I111IIl1l1l, vec3d, RaycastContext.ShapeType.OUTLINE, RaycastContext.FluidHandling.NONE, (Entity)CrystalAura.GC.player));
        if (raycast.getType() != HitResult.Type.BLOCK || raycast.isInsideBlock() || this.I111IIl1l1l.squaredDistanceTo(raycast.getPos()) + 0.001 >= this.I111IIl1l1l.squaredDistanceTo(vec3d)) {
            return null;
        }
        final BlockPos immutable = raycast.getBlockPos().toImmutable();
        if (immutable.equals((Object)pos) || CrystalAura.GC.world.getBlockState(immutable).isReplaceable() || this.I1l1llll1llIlIl1II11II(immutable) || this.lII1Il1l1l.containsKey(immutable.asLong()) || this.l1ll11111lIlIIIIllIl1IllI1l().contains(immutable) || CrystalAura.GC.player.getBoundingBox().intersects(new Box(immutable))) {
            return null;
        }
        return immutable;
    }
    
    private void I1l1lIlII1l1() {
        this.l1l1I1I1II1Il1l1lI(true);
        this.lll1IllllIIlI1l1l1111I1IIl1II1 = null;
        this.l11llI11Il111ll1llI = "";
        this.IlIII1lIlll1l111111llII1lIlll = null;
        this.llI1l1IIlIl1l = List.of();
        this.I1I11IIII1IIIl1lIII1IIlIl1Il1l = List.of();
        this.l1IlIlI1I1Il11lI111l1lII1 = null;
        this.IIlI111l1llIl = null;
        this.II1ll1l11lllIIl = null;
        this.lII1I1l1ll11IlIlI = null;
        this.l1l11Il1l1l1llll1lI1I = null;
        this.IIIIlII1l11IIIIIlIll11Il1lI1l1 = null;
        this.III11lIlIIll = null;
        this.lII1l1l1llII1llI = 0.0f;
    }
    
    private boolean II1Il11l111II11IIl(final I1l11IIlIIIll1l1lI1II i1l11IIlIIIll1l1lI1II) {
        final Item item2 = switch (i1l11IIlIIIll1l1lI1II.ordinal()) {
            case 1 -> Items.END_CRYSTAL;
            case 2 -> Items.OBSIDIAN;
            case 5 -> Items.RESPAWN_ANCHOR;
            case 6 -> Items.GLOWSTONE;
            default -> null;
        };
        return item2 != null && !CrystalAura.GC.player.getMainHandStack().isOf(item2) && (this.I1l1llll1lI1lIIIll1lllIII || !CrystalAura.GC.player.getOffHandStack().isOf(item2));
    }
    
    private boolean II1Il11l111II11IIl(final lIIIlI1III1 liiIlI1III1, final BlockHitResult blockHitResult, final Item item, final Rotation iii1I1III11II11llllIlII, final int l11111l11l11lI) {
        final boolean b = liiIlI1III1.IIIIIllllllI1I1l111() == I1l11IIlIIIll1l1lI1II.I1llIll1l1lIIl && liiIlI1III1.I1l1I111Il1l1111IIl1Il() && liiIlI1III1.lIIlIlIII1ll11() > 0.0f;
        final boolean ill11Illll11ll1lI1IIl1 = this.Ill11Illll11ll1lI1IIl1;
        Hand ii1Il11l111II11IIl;
        try {
            this.Ill11Illll11ll1lI1IIl1 = (ill11Illll11ll1lI1IIl1 || b);
            ii1Il11l111II11IIl = this.II1Il11l111II11IIl(itemStack -> itemStack.isOf(item2), true);
        }
        finally {
            this.Ill11Illll11ll1lI1IIl1 = ill11Illll11ll1lI1IIl1;
        }
        if (ii1Il11l111II11IIl == null) {
            return false;
        }
        final boolean ii1Il11l111II11IIl2 = this.II1Il11l111II11IIl(ii1Il11l111II11IIl, blockHitResult, item, IllI1l1l1(liiIlI1III1.pos(), 1), l11111l11l11lI, true);
        if (item == Items.COBWEB) {
            this.IlIl11Il1II111llIl = l11111l11l11lI;
        }
        this.lII1Il1l1l.put(liiIlI1III1.pos().asLong(), l11111l11l11lI + this.l1ll1lIl1llllll1() * 2);
        if (ii1Il11l111II11IIl2) {
            this.II1Il11l111II11IIl(IllI1l1l1(liiIlI1III1.pos(), 1), liiIlI1III1.pos());
        }
        this.lIIlIIIIll11l11II1II.put(liiIlI1III1.pos().asLong(), l11111l11l11lI);
        this.II1Il11l111II11IIl(iii1I1III11II11llllIlII, l11111l11l11lI);
        if (liiIlI1III1.IIIIIllllllI1I1l111() == I1l11IIlIIIll1l1lI1II.I1llIll1l1lIIl) {
            this.l11111l11l11lI = l11111l11l11lI;
            if (ii1Il11l111II11IIl2) {
                final l1Il1l1l11l ill111lllI1lI1l1IIIl1 = this.Ill111lllI1lI1l1IIIl1;
                ++ill111lllI1lI1l1IIIl1.ll111I1IllIl1;
            }
        }
        if (this.Illl1IllllIllIllII()) {
            this.Ill111lllI1lI1l1IIIl1.II1Il11l111II11IIl((liiIlI1III1.IIIIIllllllI1I1l111() == I1l11IIlIIIll1l1lI1II.I1llIll1l1lIIl) ? (liiIlI1III1.I1l1I111Il1l1111IIl1Il() ? "DEF!" : "DEF") : "BLOCK+", "%s %s \u043d\u0430 %s%s, \u0434\u043e \u043c\u0435\u0441\u0442\u0430 %.2f \u0431%s", liiIlI1III1.IIIIIllllllI1I1l111(), Ill111IlI11l(item), CaptchaLogger(liiIlI1III1.pos()), ii1Il11l111II11IIl2 ? "" : " \u2014 \u043a\u043b\u0438\u0435\u043d\u0442 \u043e\u0442\u043a\u043b\u043e\u043d\u0438\u043b", Math.sqrt(l1I1IlllIlI(CrystalAura.GC.player.getEyePos(), new Box(liiIlI1III1.pos()))), (liiIlI1III1.IIIIIllllllI1I1l111() == I1l11IIlIIIll1l1lI1II.I1llIll1l1lIIl) ? String.format(Locale.ROOT, ", \u0445\u0443\u0434\u0448\u0438\u0439 \u0443\u0440\u043e\u043d \u0431\u044b\u043b %.1f", liiIlI1III1.lIIlIlIII1ll11()) : String.format(Locale.ROOT, ", \u043f\u043e\u0434 \u0443\u0440\u043e\u043d %.1f \u043f\u043e %s", liiIlI1III1.III1II1lIIIIl1(), I1I1lI111lII1((Entity)liiIlI1III1.I1II1II1III11Il1())));
        }
        final BlockState blockState = CrystalAura.GC.world.getBlockState(liiIlI1III1.pos());
        return ii1Il11l111II11IIl2 && (lIIl11l111lIIl1ll(blockState) || blockState.isOf(Blocks.RESPAWN_ANCHOR)) && liiIlI1III1.IIIIIllllllI1I1l111() != I1l11IIlIIIll1l1lI1II.I1llIll1l1lIIl;
    }
    
    @EventTarget
    public void onMovementPacket(final MovementPacketEvent ill1I11lII11111lI1II1l) {
        if (CrystalAura.GC.player == null || CrystalAura.GC.interactionManager == null) {
            return;
        }
        this.lIIl1lIIl1lI1ll = 0;
        this.lI1l111ll1IlI11IIllI1I = 0;
        if (this.llIIlIllIIIIl1II1lllIllIl1lI) {
            this.llIIlIllIIIIl1II1lllIllIl1lI = false;
            this.ll1IlIIl1l1lI11lI111l(this.l1l1Il11l1lllI1IIlIlI1);
        }
    }
    
    private void l1lll11l1l(final String llll1IIII1ll111l1lI1lIIlI1IlI, final float iiIlI1ll1Il11ll) {
        if (this.I1I11I1l1lI1llIl1III() && iiIlI1ll1Il11ll > this.IIIlI1ll1Il11ll) {
            this.llll1IIII1ll111l1lI1lIIlI1IlI = llll1IIII1ll111l1lI1lIIlI1IlI;
            this.IIIlI1ll1Il11ll = iiIlI1ll1Il11ll;
        }
    }
    
    private boolean I1I1lI111lII1(final PlayerEntity playerEntity) {
        if (playerEntity == null) {
            return false;
        }
        if (playerEntity.timeUntilRegen > 10) {
            return true;
        }
        final l1IIIIl1lII1IlIIIll1 l1IIIIl1lII1IlIIIll1 = this.I111111I11I1llI1Ill1l11l.get(playerEntity.getId());
        return l1IIIIl1lII1IlIIIll1 != null && l1IIIIl1lII1IlIIIll1.IllI1IIIllIll111l(CrystalAura.GC.player.age + this.lIIIl111II11IlI111111llll1l1I());
    }
    
    private boolean I1I11I1l1lI1llIl1III() {
        return this.ll11lII1I11ll1I1 != null;
    }
    
    private void II1Il11l111II11IIl(final List<l1IIl11lI> list, final Vec3d vec3d, final double n) {
        final HashSet set = new HashSet();
        final Iterator<IIIlll111l111> iterator = this.llI1l1IIlIl1l.iterator();
        while (iterator.hasNext()) {
            for (final EndCrystalEntity endCrystalEntity : CrystalAura.GC.world.getEntitiesByClass((Class)EndCrystalEntity.class, iterator.next().I11I1lI11l1lIll1I1llI1I11Ill().expand(3.0), endCrystalEntity2 -> endCrystalEntity2.isAlive() && !this.llI1I1llllllIIl1IlIlI1.containsKey(endCrystalEntity2.getId()))) {
                if (!set.add(endCrystalEntity.getId())) {
                    continue;
                }
                final BlockPos down = endCrystalEntity.getBlockPos().down();
                final BlockState blockState = CrystalAura.GC.world.getBlockState(down);
                if (blockState.isReplaceable() || this.I1l1llll1llIlIl1II11II(down)) {
                    continue;
                }
                if (l1I1IlllIlI(vec3d, new Box(down)) > n * n) {
                    continue;
                }
                final int l1I1IlllIlI = this.l1I1IlllIlI(down, blockState);
                if (l1I1IlllIlI <= 0) {
                    continue;
                }
                this.II1Il11l111II11IIl(list, down, I1l11IIlIIIll1l1lI1II.ll1I1IIl111llIIl1lIllII1I11l1, endCrystalEntity.getEntityPos(), 6.0f, down, null, this.II1Il11l111II11IIl(down, l1I1IlllIlI) + 1.0f, l1I1IlllIlI);
            }
        }
    }
    
    private void lIIl11l111lIIl1ll(final Vec3d vec3d, final Rotation iii1I1III11II11llllIlII) {
        final PlayerEntity l1l11Il1l1l1llll1lI1I = this.l1l11Il1l1l1llll1lI1I;
        if (l1l11Il1l1l1llll1lI1I != null && (!l1l11Il1l1l1llll1lI1I.isAlive() || l1l11Il1l1l1llll1lI1I.getEntityWorld() != CrystalAura.GC.world)) {
            this.l1l11Il1l1l1llll1lI1I = null;
            this.IIIIlII1l11IIIIIlIll11Il1lI1l1 = null;
            return;
        }
        if (l1l11Il1l1l1llll1lI1I == null || !this.lIlll11IlII11II() || CrystalAura.GC.player.getAttackCooldownProgress(0.5f) < 0.9f) {
            return;
        }
        if (!this.lllI1I1lllI.isEmpty() || !this.I1lIlIllIl1I11I1() || (this.lIl11Il1lIlll1ll1() && this.llIl1IlIlI1())) {
            return;
        }
        final Box expand = l1l11Il1l1l1llll1lI1I.getBoundingBox().expand((double)l1l11Il1l1l1llll1lI1I.getTargetingMargin());
        if (expand.raycast(vec3d, vec3d.add(iii1I1III11II11llllIlII.Il1I1llIIIlIlIllllllIIIlI1().multiply(this.II11ll1I()))).isEmpty() || (!this.IIIl111II11l1IllI1Il1lIIl1l1lI.ll1ll1l11I11lIl1I1lll() && this.lIIl11l111lIIl1ll(vec3d, expand.getCenter()))) {
            return;
        }
        final float l1lIlI1llI = this.l1lIlI1llI();
        final boolean b = this.lII1l1l1llII1llI > 0.0f;
        CrystalAura.GC.interactionManager.attackEntity((PlayerEntity)CrystalAura.GC.player, (Entity)l1l11Il1l1l1llll1lI1I);
        CrystalAura.GC.player.swingHand(Hand.MAIN_HAND);
        ++this.lIIl1lIIl1lI1ll;
        if (this.Illl1IllllIllIllII()) {
            this.Ill111lllI1lI1l1IIIl1.II1Il11l111II11IIl(b ? "COMBO" : "SWORD", "\u0443\u0434\u0430\u0440 \u043c\u0435\u0447\u043e\u043c \u043f\u043e %s \u0432 %.2f \u0431, raw %.1f, \u0441\u043f\u0440\u0438\u043d\u0442 %s%s", I1I1lI111lII1((Entity)l1l11Il1l1l1llll1lI1I), Math.sqrt(l1I1IlllIlI(vec3d, expand)), l1lIlI1llI, CrystalAura.GC.player.isSprinting() ? "\u0434\u0430" : "\u043d\u0435\u0442", b ? " \u2014 \u0436\u0434\u0451\u043c \u043f\u043e\u0434\u043b\u0451\u0442 \u043f\u043e\u0434 \u043a\u0440\u0438\u0441\u0442\u0430\u043b\u043b" : " \u2014 \u043a\u0440\u0438\u0441\u0442\u0430\u043b\u043b\u0430\u043c \u0441\u0435\u0439\u0447\u0430\u0441 \u043d\u0435\u0447\u0435\u0433\u043e \u0434\u0435\u043b\u0430\u0442\u044c");
        }
        this.l1l11Il1l1l1llll1lI1I = null;
        this.IIIIlII1l11IIIIIlIll11Il1lI1l1 = null;
        this.lIlI1l1IlIl1IIII();
    }
    
    private boolean lIIl11l111lIIl1ll(final PlayerInputEvent PlayerInputEvent) {
        if (!CrystalAura.GC.player.isOnGround()) {
            return false;
        }
        final Vec3d velocity = CrystalAura.GC.player.getVelocity();
        final double n = this.II1IlIIIlI.getX() + 0.5 - CrystalAura.GC.player.getX();
        final double n2 = this.II1IlIIIlI.getZ() + 0.5 - CrystalAura.GC.player.getZ();
        final double n3 = n - velocity.x * 2.2;
        final double n4 = n2 - velocity.z * 2.2;
        if (Math.abs(n3) <= 0.15 && Math.abs(n4) <= 0.15) {
            PlayerInputEvent.IllIIll11lIIll1lIl111();
            return true;
        }
        final float n5 = (float)Math.toDegrees(Math.atan2(-((Math.abs(n3) > 0.15) ? n3 : 0.0), (Math.abs(n4) > 0.15) ? n4 : 0.0));
        final float i1lIlI1lI11I1lIIII = CrystalAura.GA.I1IIIII1IIlIIllIlI1I1l1l1lIII().I1lIlI1lI11I1lIIII();
        float n6 = 0.0f;
        float n7 = 0.0f;
        double n8 = Double.MAX_VALUE;
        for (float n9 = -1.0f; n9 <= 1.0f; ++n9) {
            for (float n10 = -1.0f; n10 <= 1.0f; ++n10) {
                if (n9 != 0.0f || n10 != 0.0f) {
                    final double abs = Math.abs(MathHelper.wrapDegrees(Math.toDegrees(ll1ll1l11l1lllIIIIl1.l1IIIIl1lII1IlIIIll1(i1lIlI1lI11I1lIIII, n9, n10)) - n5));
                    if (abs < n8) {
                        n8 = abs;
                        n6 = n9;
                        n7 = n10;
                    }
                }
            }
        }
        PlayerInputEvent.IllIIll11lIIll1lIl111();
        PlayerInputEvent.l1I1IlllIlI(n6, n7);
        return true;
    }
    
    private static void II1Il11l111II11IIl(final double[] array, final double n, double n2, double n3) {
        final double sqrt = Math.sqrt(n2 * n2 + n3 * n3);
        if (sqrt < 1.0E-5) {
            n2 = 0.0;
            n3 = 0.0;
        }
        else {
            n2 /= sqrt;
            n3 /= sqrt;
        }
        array[0] = array[0] / 2.0 - n2 * n;
        array[1] = Math.min(0.4, array[1] / 2.0 + n);
        array[2] = array[2] / 2.0 - n3 * n;
    }
    
    private int l1lll11l1l(final Predicate<ItemStack> predicate) {
        for (int i = 0; i < 9; ++i) {
            if (predicate.test(CrystalAura.GC.player.getInventory().getStack(i))) {
                return i;
            }
        }
        return -1;
    }
    
    private boolean MovementPacketEvent(final int n) {
        final int ll1II1II1I1111l11 = this.ll1II1II1I1111l11;
        return ll1II1II1I1111l11 != Integer.MIN_VALUE && n >= ll1II1II1I1111l11 - this.Il1II11II1lIIII11I1lII1l - 2 && n <= ll1II1II1I1111l11 + 1;
    }
    
    private boolean NbtItemFilter(final BlockPos blockPos) {
        if (!CrystalAura.GC.world.isInBuildLimit(blockPos) || !CrystalAura.GC.world.getWorldBorder().contains(blockPos) || this.lII1Il1l1l.containsKey(blockPos.asLong())) {
            return false;
        }
        if (!l1lll11l1l(CrystalAura.GC.world.getBlockState(blockPos))) {
            return false;
        }
        final Box box = new Box(blockPos);
        if (!CrystalAura.GC.world.getOtherEntities((Entity)null, box, entity -> entity.intersectionChecked && !entity.isRemoved() && !entity.isSpectator() && !this.I1l11IIlIIIll1l1lI1II(entity)).isEmpty()) {
            return false;
        }
        for (final IIIlll111l111 iiIlll111l111 : this.llI1l1IIlIl1l) {
            if (iiIlll111l111.I11I1lI11l1lIll1I1llI1I11Ill().intersects(box) || this.lI1IlIl1I11II111l11l(iiIlll111l111.lII1111IlI1l1I1lI11ll()).intersects(box)) {
                return false;
            }
        }
        final Direction[] values = Direction.values();
        for (int length = values.length, i = 0; i < length; ++i) {
            if (!CrystalAura.GC.world.getBlockState(blockPos.offset(values[i])).isReplaceable()) {
                return true;
            }
        }
        return false;
    }
    
    private CrystalAura() {
        this.l1Il111lIIlIIIII = new ModeSetting("module.crystalAura.preset", "module.crystalAura.preset.desc", new String[] { "module.crystalAura.presetCustom", "Grim", "ReallyWorld", "DonutSMP", "module.crystalAura.presetNone" }) {
            private static final int __avt = 23070;
            
            @Override
            public void set(final String s) {
                if (CrystalAura$1.__avt == 23070) {
                    super.set(this.getValues().stream().anyMatch(ii1Il11l111II11IIl -> {
                        if (CrystalAura$1.__avt == 23070) {
                            return ii1Il11l111II11IIl.getKey().equals(anObject);
                        }
                        else {
                            throw new IllegalStateException();
                        }
                    }) ? s : "Grim");
                    return;
                }
                throw new IllegalStateException();
            }
            
            private static int __aetherealVaultGate() {
                return 23070;
            }
        };
        this.lllllll1ll1ll1II11 = new NumberSetting("module.crystalAura.targetRange", 10.0f, 4.0f, 16.0f, 0.5f, "module.crystalAura.targetRange.desc", "b");
        this.lIIlI11I1Il1l1Il = new NumberSetting("module.crystalAura.minDamage", 6.0f, 1.0f, 20.0f, 0.5f, "module.crystalAura.minDamage.desc", "hp");
        this.IIl1l1llIlIll11II11I1 = new NumberSetting("module.crystalAura.maxSelfDamage", 8.0f, 0.0f, 20.0f, 0.5f, "module.crystalAura.maxSelfDamage.desc", "hp");
        this.I1I1lllII1l1I111l11II = new NumberSetting("module.crystalAura.faceplace", 8.0f, 0.0f, 36.0f, 1.0f, "module.crystalAura.faceplace.desc", "hp");
        this.Il1IllI1I11II1lIl1I1 = new NumberSetting("module.crystalAura.armorBreak", 15.0f, 0.0f, 50.0f, 5.0f, "module.crystalAura.armorBreak.desc", "%");
        this.l1llll11I11IlI11l11I1111I = new NumberSetting("module.crystalAura.predictTicks", 1.0f, 0.0f, 6.0f, 1.0f, "module.crystalAura.predictTicks.desc", "t");
        this.l1lI1Il1lI = new ListSetting("module.crystalAura.features", "module.crystalAura.features.desc");
        this.Il1I1l1Il1I11llI = new ListSetting.II1Il11l111II11IIl(this.l1lI1Il1lI, "module.crystalAura.prePlace", true);
        this.I1I1IIIlIlIIlll1l1l1Il1l1 = new ListSetting.II1Il11l111II11IIl(this.l1lI1Il1lI, "module.crystalAura.timing", true);
        this.llll1I1IIl11IlIlIlIIlII111l = new ListSetting.II1Il11l111II11IIl(this.l1lI1Il1lI, "module.crystalAura.anchors", false);
        this.I111I1l1l11IlI11Ill11ll1ll1l1I = new ListSetting.II1Il11l111II11IIl(this.l1lI1Il1lI, "module.crystalAura.autoObsidian", true);
        this.I11ll1I111l = new ListSetting.II1Il11l111II11IIl(this.l1lI1Il1lI, "module.crystalAura.autoDig", false);
        this.I1l1llI11IIII1I1IIlIIII11l1I11 = new ListSetting.II1Il11l111II11IIl(this.l1lI1Il1lI, "module.crystalAura.fromInventory", true);
        this.IIl1lIlI11lI11IlI = new ListSetting.II1Il11l111II11IIl(this.l1lI1Il1lI, "module.crystalAura.shield", false);
        this.I1I111II1Il1IlIlIll1I111lI1l = new ListSetting.II1Il11l111II11IIl(this.l1lI1Il1lI, "module.crystalAura.antiWeakness", true);
        this.l1lIllll11Il1III1111lIlI11I1 = new ListSetting.II1Il11l111II11IIl(this.l1lI1Il1lI, "module.crystalAura.antiSuicide", true);
        this.lIIIII11lIIlI1l1I1l11 = new ListSetting.II1Il11l111II11IIl(this.l1lI1Il1lI, "module.crystalAura.pauseOnUse", true);
        this.lll11Il1lI1l111I = new ListSetting.II1Il11l111II11IIl(this.l1lI1Il1lI, "module.crystalAura.yieldWebTrap", true);
        this.I1lIIlI11l11III1IIIllIIIIIlII = new ListSetting.II1Il11l111II11IIl(this.l1lI1Il1lI, "module.crystalAura.render", true);
        this.lIIIII1III1IIlII1lI111lIIll = new ListSetting.II1Il11l111II11IIl(this.l1lI1Il1lI, "module.crystalAura.knockup", true);
        this.IlIII11l1IlIlIIlI = new ListSetting.II1Il11l111II11IIl(this.l1lI1Il1lI, "module.crystalAura.cityMine", true);
        this.lIIIlllIl1ll1III1IlIllII11 = new ListSetting.II1Il11l111II11IIl(this.l1lI1Il1lI, "module.crystalAura.bomber", false);
        this.Ill11ll11II1l1I111lI = new ListSetting.II1Il11l111II11IIl(this.l1lI1Il1lI, "module.crystalAura.antiTotem", true);
        this.l11Il11III = new ListSetting.II1Il11l111II11IIl(this.l1lI1Il1lI, "module.crystalAura.fallback", true);
        this.lI1lIlllIl1l1lI1 = new ListSetting.II1Il11l111II11IIl(this.l1lI1Il1lI, "module.crystalAura.slowPlace", false);
        this.lllIlII1lIIIIII1 = new ListSetting.II1Il11l111II11IIl(this.l1lI1Il1lI, "module.crystalAura.explosionSync", true);
        this.l1lI1I1llI = new ListSetting.II1Il11l111II11IIl(this.l1lI1Il1lI, "module.crystalAura.combatLog", false);
        this.lIlI1I1IlI1lI1111Il1II1 = new ListSetting.II1Il11l111II11IIl(this.l1lI1Il1lI, "module.crystalAura.antiMine", true);
        this.l1III1IIl1II11l1IIlI1lI1II1 = new ListSetting.II1Il11l111II11IIl(this.l1lI1Il1lI, "module.crystalAura.crystalDefense", true).lIll1llIlIll11();
        this.I11IIIlll111llll1I1l = new ListSetting.II1Il11l111II11IIl(this.l1lI1Il1lI, "module.crystalAura.webTrap", true).lIll1llIlIll11();
        this.l1l1lIIlIllIl1l = new KeybindSetting("module.crystalAura.surroundKey", "module.crystalAura.surroundKey.desc");
        this.llIIl1I1IlII1l1lII11I1IIll = new ModeSetting("module.crystalAura.surroundMode", "module.crystalAura.surroundMode.desc", new String[] { "module.crystalAura.surroundNormal", "module.crystalAura.surroundDouble", "module.crystalAura.surroundCity", "module.crystalAura.surroundBunker" });
        this.Il1lIIl1lII = new NumberSetting("module.crystalAura.mineDamage", 10.0f, 4.0f, 36.0f, 0.5f, "module.crystalAura.mineDamage.desc", "hp", () -> this.IlIII11l1IlIlIIlI.isEnabled() || this.lIIIlllIl1ll1III1IlIllII11.isEnabled() || this.I11ll1I111l.isEnabled(), null);
        this.ll1I1llI11Ill1lI = new NumberSetting("module.crystalAura.mineTime", 3.0f, 0.5f, 8.0f, 0.5f, "module.crystalAura.mineTime.desc", "s", () -> this.IlIII11l1IlIlIIlI.isEnabled() || this.lIIIlllIl1ll1III1IlIllII11.isEnabled() || this.I11ll1I111l.isEnabled(), null);
        this.I1lI1Il1Il1111IllI = new NumberSetting("module.crystalAura.shieldDamage", 6.0f, 1.0f, 36.0f, 0.5f, "module.crystalAura.shieldDamage.desc", "hp", () -> this.IIl1lIlI11lI11IlI.isEnabled() || this.l1III1IIl1II11l1IIlI1lI1II1.isEnabled() || this.lI1lIlllIl1l1lI1.isEnabled(), null);
        this.ll1lIl111lIIIlIl111IIl11I = new ModeSetting("module.crystalAura.mode", "module.crystalAura.mode.desc", this::lII1I1l1I11111l1llI1, new String[] { "Vanilla", "ReallyWorld" });
        this.I1llIllIlII11lII1Ill111IlI1lI = new NumberSetting("module.crystalAura.placeRange", 4.5f, 2.0f, 6.0f, 0.1f, "module.crystalAura.placeRange.desc", "b", this::lII1I1l1I11111l1llI1, null);
        this.Il111IlIllI11ll1I1Il1lIlI11l1I = new NumberSetting("module.crystalAura.breakRange", 3.0f, 2.0f, 6.0f, 0.1f, "module.crystalAura.breakRange.desc", "b", this::lII1I1l1I11111l1llI1, null);
        this.llllllIll1Il1l1lI1III1I111lIII = new NumberSetting("module.crystalAura.actions", 1.0f, 1.0f, 3.0f, 1.0f, "module.crystalAura.actions.desc", "", this::lII1I1l1I11111l1llI1, null);
        this.I1II11l1I11IlIllI1IlII11IllI1l = new NumberSetting("module.crystalAura.placeDelay", 0.0f, 0.0f, 500.0f, 10.0f, "module.crystalAura.placeDelay.desc", "ms", this::lII1I1l1I11111l1llI1, null);
        this.lIll1lI1l1lII1IlIllI1IIII111 = new NumberSetting("module.crystalAura.breakDelay", 0.0f, 0.0f, 500.0f, 10.0f, "module.crystalAura.breakDelay.desc", "ms", this::lII1I1l1I11111l1llI1, null);
        this.lIll1IlIII1 = new NumberSetting("module.crystalAura.rotationSpeed", 180.0f, 10.0f, 180.0f, 5.0f, "module.crystalAura.rotationSpeed.desc", "°", this::lII1I1l1I11111l1llI1, null);
        this.l1IIIll1I1I1Ill = new ModeSetting("module.crystalAura.swap", "module.crystalAura.swap.desc", this::lII1I1l1I11111l1llI1, new String[] { "module.crystalAura.swapKeep", "module.crystalAura.swapSilent", "module.crystalAura.swapOff" });
        this.I1I1Ill11ll1IlIl1Il111lI11I1 = new BooleanSetting("module.crystalAura.instantBreak", "module.crystalAura.instantBreak.desc", false, this::lII1I1l1I11111l1llI1);
        this.l11I1IIl1 = new BooleanSetting("module.crystalAura.instantPlace", "module.crystalAura.instantPlace.desc", false, () -> this.lII1I1l1I11111l1llI1() && this.I1I1Ill11ll1IlIl1Il111lI11I1.isEnabled());
        this.I111l1I1lIIIIIl1IIll1l1l1 = new BooleanSetting("module.crystalAura.varyRotation", "module.crystalAura.varyRotation.desc", true, this::lII1I1l1I11111l1llI1);
        this.IIllI1l1lI11l1ll1 = new BooleanSetting("module.crystalAura.throughWalls", "module.crystalAura.throughWalls.desc", false, this::lII1I1l1I11111l1llI1);
        this.I11l1lI11IlIllIl1 = new BooleanSetting("module.crystalAura.strictAc", "module.crystalAura.strictAc.desc", true, this::lII1I1l1I11111l1llI1);
        this.ll1Ill1lIIl1ll1 = new BooleanSetting("module.crystalAura.grimExperimental", "module.crystalAura.grimExperimental.desc", false);
        this.I11llIll11III1lI = new I11ll1I1lI();
        this.lIl1lIIIllIl11III1l11III111 = new Il1Il1llIIl1lIlII11l11ll();
        this.Ill11l1Ill1lIlIIII111lIIll = new HashMap<Long, Integer>();
        this.lII1Il1l1l = new HashMap<Long, Integer>();
        this.lIIlIIIIll11l11II1II = new HashMap<Long, Integer>();
        this.ll11IlII11Ill1I1IllI1Il1 = Integer.MIN_VALUE;
        this.lIlIl1llIl1ll11IlI1llIll1II11 = new HashMap<Long, Integer>();
        this.IIlllIII1lIllI11lI1l1l1I1Il11 = new HashMap<Long, Integer>();
        this.llI1I1llllllIIl1IlIlI1 = new HashMap<Integer, Integer>();
        this.IIl1l111ll1IIIIl1I1lIllI1Il = new HashMap<Integer, Double>();
        this.IlI1lIl111l = 3.0;
        this.lI1l11lIII1 = 6.0;
        this.lII11I1I1lll11I1l = new HashMap<Long, Double>();
        this.l1lII1I1I1l1lII = new ArrayList<l1I1IIl111Il1l1l>();
        this.lIllII1l1I11l = Integer.MIN_VALUE;
        this.lll11l1IlIIIlIlI1l1l = new HashMap<Long, Integer>();
        this.II1llI1l1l = new HashMap<Long, Item>();
        this.lII11l11lIIII1I1I1I111I1I1 = new HashSet<Integer>();
        this.l1lIIlIllIll111II11I111II = new HashMap<Long, Integer>();
        this.II1I1lII1lI11II1 = new HashMap<Integer, Integer>();
        this.IlII1ll1lI1l1IIlll1lI111 = new HashMap<Long, Integer>();
        this.I111111I11I1llI1Ill1l11l = new HashMap<Integer, l1IIIIl1lII1IlIIIll1>();
        this.l1lIIlI1II11IIlllI1llI1lI111 = new ConcurrentLinkedQueue<l1lll11l1l>();
        this.Il111lI11l11l11I1 = new ArrayList<I1I1lI111lII1>();
        this.lllI1I1lllI = new ArrayList<lIIIlI1III1>();
        this.I11lIIllIIlI1l1IIlII1I1lIl = new ArrayList<lIIIlI1III1>();
        this.IIIl111II11l1IllI1Il1lIIl1l1lI = I1II1lIIl11ll1.I1IIl1lll11lI11I1lIlII1I11I;
        this.llI1l1IIlIl1l = List.of();
        this.I1I11IIII1IIIl1lIII1IIlIl1Il1l = List.of();
        this.I111IIl1l1l = Vec3d.ZERO;
        this.II11IIlIll11lIIlI1 = Integer.MIN_VALUE;
        this.l1l1Il11l1lllI1IIlIlI1 = Integer.MIN_VALUE;
        this.llI1Il11lIlIIl11IlIIlIl1 = Integer.MIN_VALUE;
        this.ll11l11llI111lIIl111lIIllII = -1;
        this.IIlll1IIII1ll1l11IIIl1 = -1;
        this.lIlI1I1l11111llIlllII1 = -1;
        this.IIlII1lIl1ll1IIIlI = Integer.MIN_VALUE;
        this.llI11ll1II1 = Integer.MIN_VALUE;
        this.l1I1Illll1II1111II11lIII1 = Integer.MIN_VALUE;
        this.l1lIIIIllIl1Il11lI1I11l1 = new ConcurrentLinkedQueue<Integer>();
        this.II11I1l1I1I = new ConcurrentLinkedQueue<IllI1l1l1>();
        this.ll1l1lI1lII1l = new ConcurrentLinkedQueue<lIll1Il1lll111l11l1I1llllI>();
        this.IlII1II11II11lII1lIIlI1l = new HashMap<Long, Integer>();
        this.IlllllI1I1llIIl11 = Long.MIN_VALUE;
        this.l1l11IIllIlIlIllI = Items.OBSIDIAN;
        this.l1IIII11IIIII11IlIl1I1II = Integer.MIN_VALUE;
        this.IIIlI1I1lIlI1l1llII = new HashMap<Long, Integer>();
        this.l11l1l11I1I11 = new HashMap<Long, Integer>();
        this.lIIl1I111I11I1ll111II = Long.MIN_VALUE;
        this.Il11l11l1llIllIl1I11Il1lIllI = Integer.MIN_VALUE;
        this.l11111l11l11lI = Integer.MIN_VALUE;
        this.Ill111lllI1lI1l1IIIl1 = new l1Il1l1l11l();
        this.II1l111IlII1lIl = new ConcurrentLinkedQueue<Packet<?>>();
        this.lI11II1II11l11lI111ll = new ConcurrentHashMap<Integer, I1lIIII1III1lIlIl1l>();
        this.I11Il1III11IIlIII1Il11 = new LinkedHashMap<String, Integer>();
        this.lllllIIllIl11l1l = -1.0f;
        this.lI111lIl1IIl111Il1 = -1;
        this.lI1lIlIlll = -1;
        this.I1IlII1IIllIlIII = -1;
        this.lIII1Il1lllIlIIII1I = Integer.MIN_VALUE;
        this.IlIIIl1IIIlIIl1 = -1;
        this.I1111I1ll11lI1lII1I11111 = Integer.MIN_VALUE;
        this.IlIl11Il1II111llIl = Integer.MIN_VALUE;
        this.IlI11I1Il1l11lI11l = "-";
        this.IIlllIllI111lIII1l1 = Integer.MIN_VALUE;
        this.ll1II1II1I1111l11 = Integer.MIN_VALUE;
        this.lII1IIllI111I1III1Ill1I = new HashMap<Long, Integer>();
        this.lIlIlII1lI1I1I1l1Il1I1Il1l1 = new HashMap<Long, Long>();
        this.ll1I1lllI1111111 = new HashSet<Long>();
        this.II1lIllIlll1lIlIII11l1II = new HashSet<Integer>();
        this.lIlI1I11II11II1lI11l1llIIl1l = Integer.MIN_VALUE;
        this.llI1I1lI11IIIIl1 = new HashMap<Long, l1I1IlllIlI>();
        this.llII1lI1llIllI1111Ill1 = new HashMap<Long, Integer>();
        this.IlIII11lIIII1III11Ill1lll1 = new WeakReference<World>(null);
        this.lll1lllII1lIIIllI1IIlIl1lllll = new ArrayList<Ill111IlI11l>();
        this.lI1lll1IIl11lII1l = Integer.MIN_VALUE;
        this.IlI11lI1I1Il1l1I1llI11l1l = new HashMap<Long, BlockPos>();
        this.l1lI1ll1III1II1IIl111 = new HashMap<Long, Integer>();
        this.l1IIIII1l111l11IIllI1Il1 = Integer.MIN_VALUE;
        this.IlIll1IlIIl1IIIlI1I1l = new HashSet<Integer>();
        this.l1I1I1lllIIlllIl1IlllIl11II = new HashSet<Integer>();
        this.lIIl11l1lIl1 = -1;
        this.l1lIIIIll1 = Integer.MIN_VALUE;
        this.lI1l111III11III1111I1 = new HashMap<Integer, Integer>();
        this.Il1IlIl1IlI1l11Illl1I1 = new HashMap<Integer, Vec3d>();
        this.lIIlII1I11I1IIllI = new HashMap<Long, Integer>();
        this.IIl11l1Il11Il = Integer.MIN_VALUE;
        this.lIl1I111lII1lI11II1l11Il11ll11 = 100;
        this.IIl1IlIIlI1I1I1I1II1II = new ConcurrentLinkedQueue<Vec3d>();
        this.l11llI11Il111ll1llI = "";
        this.IllIlIlllI1IlII1 = -1;
        this.ll1I1Ill11llIll11IIl1I11lIlI1 = Integer.MIN_VALUE;
        this.I11l1l11ll1IllII11ll1I1 = -1;
        this.lI1IllIllIl1IIlI1II = new ConcurrentHashMap<Long, Long>();
        this.IlII1lIlll1Il1I1 = -1.0f;
        this.l1II1lll1l11I11lI1l1Ill1Il11I = -1;
        this.l1l11lI1lIIlI = new ArrayList<l1I1IIl111Il1l1l>();
        this.I1I1IlI11l = Integer.MIN_VALUE;
        this.l1Il111lIIlIIIII.set("Grim");
    }
    
    @Override
    public void onDisable() {
        if (CrystalAura.__avt == 23070) {
            try {
                if (CrystalAura.GC.player != null) {
                    this.l1II1lI1I1lI1lIII1l1lI1();
                    this.lIlI1l1IlIl1IIII();
                    this.I1II11lI11II1l1IIl();
                    this.II1Il11l111II11IIl(true, true);
                    this.I1l1III1IIl111IIl1lI11ll11l();
                }
                if (this.Ill111lllI1lI1l1IIIl1.active()) {
                    this.Ill111lllI1lI1l1IIIl1.II1Il11l111II11IIl("AURA", "\u0430\u0443\u0440\u0430 \u0432\u044b\u043a\u043b\u044e\u0447\u0435\u043d\u0430 \u2014 \u0436\u0443\u0440\u043d\u0430\u043b \u043f\u0438\u0448\u0435\u0442 AutoTotem, \u0437\u0430\u043a\u0440\u043e\u0435\u0442\u0441\u044f \u0447\u0435\u0440\u0435\u0437 10 \u0441", new Object[0]);
                }
            }
            catch (final RuntimeException ex) {
                ex.printStackTrace();
                try {
                    if (!this.I1l1l1111I1ll1IIl1IIlIlI || CrystalAura.GC.player != null) {
                        this.reset();
                    }
                }
                finally {
                    super.onDisable();
                }
            }
            finally {
                try {
                    if (!this.I1l1l1111I1ll1IIl1IIlIlI || CrystalAura.GC.player != null) {
                        this.reset();
                    }
                }
                finally {
                    super.onDisable();
                }
            }
            return;
        }
        throw new IllegalStateException();
    }
    
    private int l11II1IIl1IIlIll1IIl(final PlayerEntity playerEntity) {
        if (CrystalAura.GC.getNetworkHandler() == null) {
            return this.Il1II11II1lIIII11I1lII1l;
        }
        final PlayerListEntry playerListEntry = CrystalAura.GC.getNetworkHandler().getPlayerListEntry(playerEntity.getUuid());
        return (playerListEntry == null) ? this.Il1II11II1lIIII11I1lII1l : Math.round(Math.max(0, playerListEntry.getLatency()) / 50.0f);
    }
    
    private EndCrystalEntity II1Il11l111II11IIl(final BlockPos blockPos, final Entity entity) {
        final Box l1I1lI1I11 = l1I1lI1I11(blockPos);
        final Iterator<IIIlll111l111> iterator = this.llI1l1IIlIl1l.iterator();
        while (iterator.hasNext()) {
            if (iterator.next().I11I1lI11l1lIll1I1llI1I11Ill().intersects(l1I1lI1I11)) {
                return null;
            }
        }
        EndCrystalEntity endCrystalEntity = null;
        for (final Entity entity2 : CrystalAura.GC.world.getOtherEntities((Entity)null, l1I1lI1I11, entity4 -> !entity4.isSpectator() && entity4 != entity3 && !this.I1l11IIlIIIll1l1lI1II(entity4) && (!(entity4 instanceof EndCrystalEntity) || !this.llI1I1llllllIIl1IlIlI1.containsKey(entity4.getId())))) {
            if (entity2 instanceof final EndCrystalEntity endCrystalEntity2) {
                if (endCrystalEntity == null) {
                    endCrystalEntity = endCrystalEntity2;
                    continue;
                }
            }
            return null;
        }
        return endCrystalEntity;
    }
    
    private l11II1IIl1IIlIll1IIl II1Il11l111II11IIl(final Vec3d vec3d, final float n, final BlockPos blockPos, final BlockPos blockPos2, final boolean b) {
        return this.II1Il11l111II11IIl(vec3d, n, blockPos, blockPos2, b, 0);
    }
    
    private boolean l11IllI1I11(final lIIIlI1III1 liiIlI1III1, final Vec3d vec3d, final Rotation iii1I1III11II11llllIlII, final int n) {
        return false;
    }
    
    private double II11ll1I() {
        final double a = (CrystalAura.GC.player == null) ? this.IIIl111II11l1IllI1Il1lIIl1l1lI.I11IllIll1l1111111lI() : CrystalAura.GC.player.getAttributeValue(EntityAttributes.ENTITY_INTERACTION_RANGE);
        return Math.max(1.0, Math.min(this.IIIl111II11l1IllI1Il1lIIl1l1lI.I11IllIll1l1111111lI(), this.IIIl111II11l1IllI1Il1lIIl1l1lI.llIII1Il1l1l11lI1IlIIllII1() ? Math.min(a, this.IlI1lIl111l) : (a + 3.0)) - 0.029999999329447746);
    }
    
    public boolean lll111I1l1IlIII1I111IIIl() {
        return this.isEnabled() && this.lIIIII1III1IIlII1lI111lIIll.isEnabled();
    }
    
    private void II1Il11l111II11IIl(final int n, final double range, final int n2, final int n3) {
        if (range <= 2.3 || range - 0.05 >= this.IlI1lIl111l) {
            return;
        }
        l1I1IIl111Il1l1l l1I1IIl111Il1l1l = null;
        for (final l1I1IIl111Il1l1l l1I1IIl111Il1l1l2 : this.l1l11lI1lIIlI) {
            if (Math.abs(l1I1IIl111Il1l1l2.I1II1lI1I1IlI() - range) <= 0.15 && n2 - l1I1IIl111Il1l1l2.l1l1IlllllI111l1II1IIIl1() > n3) {
                l1I1IIl111Il1l1l = l1I1IIl111Il1l1l2;
                break;
            }
        }
        if (l1I1IIl111Il1l1l == null) {
            this.l1l11lI1lIIlI.add(new l1I1IIl111Il1l1l(range, n2));
            if (this.Illl1IllllIllIllII()) {
                this.Ill111lllI1lI1l1IIIl1.II1Il11l111II11IIl("REACH", "\u043a\u0440\u0438\u0441\u0442\u0430\u043b\u043b #%range \u043f\u0435\u0440\u0435\u0436\u0438\u043b \u0443\u0434\u0430\u0440 \u0441 %.2f \u0431 \u2014 \u043f\u0440\u0435\u0434\u0435\u043b %.2f \u0431 \u043f\u043e\u043a\u0430 \u043d\u0435 \u0442\u0440\u043e\u0433\u0430\u0435\u043c (\u043d\u0443\u0436\u0435\u043d \u0432\u0442\u043e\u0440\u043e\u0439)", n, range, this.IlI1lIl111l);
            }
            return;
        }
        final double max = Math.max(2.3, Math.min(range, l1I1IIl111Il1l1l.I1II1lI1I1IlI()) - 0.05);
        this.l1l11lI1lIIlI.removeIf(l1I1IIl111Il1l1l3 -> Math.abs(l1I1IIl111Il1l1l3.I1II1lI1I1IlI() - n4) <= 0.15);
        if (max < this.IlI1lIl111l) {
            this.IlI1lIl111l = max;
            if (this.Illl1IllllIllIllII()) {
                this.Ill111lllI1lI1l1IIIl1.II1Il11l111II11IIl("REACH", "\u043a\u0440\u0438\u0441\u0442\u0430\u043b\u043b #%range \u043f\u0435\u0440\u0435\u0436\u0438\u043b \u0443\u0434\u0430\u0440 \u0441 %.2f \u0431 (\u0432\u0442\u043e\u0440\u043e\u0439 \u0440\u0430\u0437 \u043d\u0430 \u044d\u0442\u043e\u0439 \u0434\u0438\u0441\u0442\u0430\u043d\u0446\u0438\u0438) \u2014 \u043f\u0440\u0435\u0434\u0435\u043b \u0443\u0434\u0430\u0440\u0430 \u0442\u0435\u043f\u0435\u0440\u044c %.2f \u0431", n, range, this.IlI1lIl111l);
            }
        }
    }
    
    private boolean ll1l11l11l1llI1(final int n) {
        final long nanoTime = System.nanoTime();
        final long i111IlI1l11l1llIl1lI1llIlIl = this.I111IlI1l11l1llIl1lI1llIlIl;
        final long i1l1l11ll1lllIll111lIIlll111 = this.I1l1l11ll1lllIll111lIIlll111;
        return (i111IlI1l11l1llIl1lI1llIlIl != 0L && nanoTime - i111IlI1l11l1llIl1lI1llIlIl > 1150000000L) || (i1l1l11ll1lllIll111lIIlll111 != 0L && nanoTime - i1l1l11ll1lllIll111lIIlll111 < n * 50000000L);
    }
    
    private boolean EventDirection(final int n) {
        final Entity entityById = CrystalAura.GC.world.getEntityById(n);
        return entityById == null || entityById.isRemoved();
    }
    
    private Box[] l1I1IlllIlI(final PlayerEntity playerEntity, final Box box, final Vec3d vec3d, final int n) {
        return null;
    }
    
    private Hand ll1I1II1Il(final int n) {
        this.III1Il1Il1();
        final int selectedSlot = CrystalAura.GC.player.getInventory().getSelectedSlot();
        if (selectedSlot == n) {
            return Hand.MAIN_HAND;
        }
        if (this.lIl11Il1lIlll1ll1() && this.llIl1IlIlI1()) {
            return null;
        }
        final I1II1lIIl11ll1.II1Il11l111II11IIl lIlllI1ll1 = this.lIlllI1ll1();
        if (!this.ll1IlllI1l() || (lIlllI1ll1 != I1II1lIIl11ll1.II1Il11l111II11IIl.l1lIIllIlII11l1l1I && this.lIll1IIlI1IIIlI())) {
            return null;
        }
        if (lIlllI1ll1 == I1II1lIIl11ll1.II1Il11l111II11IIl.Illl1llI1I111Il111IlIl1I && this.ll11l11llI111lIIl111lIIllII == -1) {
            final boolean b = this.lI1lIlIlll != -1 && selectedSlot == this.I1IlII1IIllIlIII;
            this.ll11l11llI111lIIl111lIIllII = (b ? this.lI1lIlIlll : selectedSlot);
            if (b) {
                this.lI1lIlIlll = -1;
                this.I1IlII1IIllIlIII = -1;
            }
        }
        if (lIlllI1ll1 == I1II1lIIl11ll1.II1Il11l111II11IIl.l1lIIllIlII11l1l1I && this.lIlI1I1l11111llIlllII1 == -1) {
            this.lIlI1I1l11111llIlllII1 = selectedSlot;
        }
        CrystalAura.GC.player.getInventory().setSelectedSlot(n);
        CrystalAura.GC.interactionManager.syncSelectedSlot();
        ++this.lI1l111ll1IlI11IIllI1I;
        this.IIlll1IIII1ll1l11IIIl1 = n;
        this.IllIlIlllI1IlII1 = n;
        if (this.Illl1IllllIllIllII()) {
            this.Ill111lllI1lI1l1IIIl1.II1Il11l111II11IIl("SWAP", "\u0441\u043b\u043e\u0442 %range -> %range (%s), \u0440\u0435\u0436\u0438\u043c %s", selectedSlot, n, Ill111IlI11l(CrystalAura.GC.player.getInventory().getStack(n).getItem()), lIlllI1ll1);
        }
        return Hand.MAIN_HAND;
    }
    
    private static Box l1I1lI1I11(final BlockPos blockPos) {
        return new Box((double)blockPos.getX(), blockPos.getY() + 1.0, (double)blockPos.getZ(), blockPos.getX() + 1.0, blockPos.getY() + 3.0, blockPos.getZ() + 1.0);
    }
    
    private boolean llIl1I11l11Il1lI() {
        final long n = System.currentTimeMillis() - this.Il11lIlI1l1l1IIl11l11I;
        return n >= 295.0 || this.I1Il1l1lIl11Illl1 + 300.0 - n + 20.0 <= 700.0;
    }
    
    private boolean IIl1IlII1III1IIl1IIl(final BlockPos blockPos) {
        for (final Direction direction : Direction.values()) {
            if (direction != Direction.UP) {
                final BlockPos offset = blockPos.offset(direction);
                if (lIIIllIIIlIl1l1I1111lI1II11.II1Il11l111II11IIl((World)CrystalAura.GC.world, (PlayerEntity)CrystalAura.GC.player, offset, CrystalAura.GC.world.getBlockState(offset))) {
                    return true;
                }
            }
        }
        return false;
    }
    
    private void ClientTickEvent(final int n) {
        this.III1Il1Il1();
        if (n < 0 || CrystalAura.GC.player.getInventory().getSelectedSlot() == n || !this.l1I1IllI11III11llIlIl1Ill()) {
            return;
        }
        if (this.lI1lIlIlll == -1) {
            final int selectedSlot = CrystalAura.GC.player.getInventory().getSelectedSlot();
            final boolean b = this.ll11l11llI111lIIl111lIIllII != -1 && selectedSlot == this.IIlll1IIII1ll1l11IIIl1;
            this.lI1lIlIlll = (b ? this.ll11l11llI111lIIl111lIIllII : selectedSlot);
            if (b) {
                this.ll11l11llI111lIIl111lIIllII = -1;
                this.IIlll1IIII1ll1l11IIIl1 = -1;
            }
        }
        CrystalAura.GC.player.getInventory().setSelectedSlot(n);
        CrystalAura.GC.interactionManager.syncSelectedSlot();
        ++this.lI1l111ll1IlI11IIllI1I;
        this.IllIlIlllI1IlII1 = n;
        this.I1IlII1IIllIlIII = n;
        if (this.Illl1IllllIllIllII()) {
            this.Ill111lllI1lI1l1IIIl1.II1Il11l111II11IIl("SWORD", "\u0431\u0435\u0440\u0451\u043c %s \u0432 \u0440\u0443\u043a\u0443 (\u0441\u043b\u043e\u0442 %range) \u2014 \u0443\u0434\u0430\u0440\u0438\u043c, \u043a\u043e\u0433\u0434\u0430 \u043d\u0430\u0431\u0435\u0440\u0451\u0442\u0441\u044f \u043a\u0443\u043b\u0434\u0430\u0443\u043d", Ill111IlI11l(CrystalAura.GC.player.getInventory().getStack(n).getItem()), n);
        }
    }
    
    private boolean II1Il11l111II11IIl(final lIIIlI1III1 liiIlI1III1, final BlockHitResult blockHitResult, final Rotation iii1I1III11II11llllIlII, final int ll1IllI1Ill) {
        final Hand ii1Il11l111II11IIl = this.II1Il11l111II11IIl(itemStack -> itemStack.isOf(Items.END_CRYSTAL), true);
        if (ii1Il11l111II11IIl == null) {
            return false;
        }
        this.II1Il11l111II11IIl(ii1Il11l111II11IIl, blockHitResult, Items.END_CRYSTAL, IllI1l1l1(liiIlI1III1.pos(), 0), ll1IllI1Ill, true);
        this.II1Il11l111II11IIl(IllI1l1l1(liiIlI1III1.pos(), 0), liiIlI1III1.pos());
        this.Ill11l1Ill1lIlIIII111lIIll.put(liiIlI1III1.pos().asLong(), ll1IllI1Ill + this.l1ll1lIl1llllll1());
        this.lII1IIllI111I1III1Ill1I.put(liiIlI1III1.pos().asLong(), ll1IllI1Ill);
        this.lIlIlII1lI1I1I1l1Il1I1Il1l1.put(blockHitResult.getBlockPos().offset(blockHitResult.getSide()).asLong(), liiIlI1III1.pos().asLong());
        this.ll1I1lllI1111111.remove(liiIlI1III1.pos().asLong());
        this.II1Il11l111II11IIl(iii1I1III11II11llllIlII, ll1IllI1Ill);
        if (this.Illl1IllllIllIllII()) {
            final l1Il1l1l11l ill111lllI1lI1l1IIIl1 = this.Ill111lllI1lI1l1IIIl1;
            ++ill111lllI1lI1l1IIIl1.llll1lI1lII1IlI1;
            this.Ill111lllI1lI1l1IIIl1.II1Il11l111II11IIl("PLACE", "\u043a\u0440\u0438\u0441\u0442\u0430\u043b\u043b \u043d\u0430 %s%s: \u0443\u0440\u043e\u043d %.1f \u043f\u043e %s (hp %.1f), \u043f\u043e \u043d\u0430\u043c %.1f, \u0434\u043e \u043c\u0435\u0441\u0442\u0430 %.2f \u0431, \u0446\u0435\u043b\u044c \u0432 %.2f \u0431, \u0440\u0443\u043a\u0430 %s", CaptchaLogger(liiIlI1III1.pos()), liiIlI1III1.I1l1I111Il1l1111IIl1Il() ? "" : " (\u043d\u0430 \u0432\u044b\u0440\u043e\u0441\u0442)", liiIlI1III1.III1II1lIIIIl1(), I1I1lI111lII1((Entity)liiIlI1III1.I1II1II1III11Il1()), (liiIlI1III1.I1II1II1III11Il1() == null) ? 0.0f : IIIlll111l111(liiIlI1III1.I1II1II1III11Il1()), liiIlI1III1.lIIlIlIII1ll11(), Math.sqrt(l1I1IlllIlI(CrystalAura.GC.player.getEyePos(), new Box(liiIlI1III1.pos()))), (liiIlI1III1.I1II1II1III11Il1() == null) ? -1.0 : liiIlI1III1.I1II1II1III11Il1().distanceTo((Entity)CrystalAura.GC.player), (ii1Il11l111II11IIl == Hand.OFF_HAND) ? "\u043b\u0435\u0432\u0430\u044f" : "\u043f\u0440\u0430\u0432\u0430\u044f");
        }
        if (liiIlI1III1.III1II1lIIIIl1() <= 4.0f) {
            this.l1I1Illll1II1111II11lIII1 = ll1IllI1Ill;
        }
        if (!liiIlI1III1.I1l1I111Il1l1111IIl1Il() && this.lIIIII1III1IIlII1lI111lIIll.isEnabled() && liiIlI1III1.I1II1II1III11Il1() != null && CrystalAura.GC.player.distanceTo((Entity)liiIlI1III1.I1II1II1III11Il1()) <= 3.5f) {
            this.IlllllI1I1llIIl11 = liiIlI1III1.pos().asLong();
            this.lIII1I1lI11lI1llI1lI = liiIlI1III1.I1II1II1III11Il1();
            this.ll1IllI1Ill = ll1IllI1Ill;
        }
        return true;
    }
    
    private boolean lIIIlI1III1(final PlayerEntity playerEntity) {
        if (playerEntity == null) {
            return false;
        }
        if (this.Ill111IlI11l(this.lI1IlIl1I11II111l11l(playerEntity))) {
            return true;
        }
        final l1IIIIl1lII1IlIIIll1 l1IIIIl1lII1IlIIIll1 = this.I111111I11I1llI1Ill1l11l.get(playerEntity.getId());
        return l1IIIIl1lII1IlIIIll1 != null && playerEntity.isOnGround() && l1IIIIl1lII1IlIIIll1.lIlI1Il11().horizontalLengthSquared() <= 0.0064;
    }
    
    private boolean Ill111IlI11l(final Box box) {
        final BlockPos ofFloored = BlockPos.ofFloored((box.minX + box.maxX) * 0.5, box.minY + 0.001, (box.minZ + box.maxZ) * 0.5);
        final Iterator iterator = Direction.Type.HORIZONTAL.iterator();
        while (iterator.hasNext()) {
            if (CrystalAura.GC.world.getBlockState(ofFloored.offset((Direction)iterator.next())).getBlock().getBlastResistance() < 600.0f) {
                return false;
            }
        }
        return true;
    }
    
    private void I1II11IlIl1Il1II(final int i1I1IlI11l) {
        this.Il1II11111lIl1l1lllllllI11I(i1I1IlI11l);
        final int l1ll1lIl1llllll1 = this.l1ll1lIl1llllll1();
        if (this.I1Il1I11lIlllIII1lI1I1IIlI1lII()) {
            this.I1I1IlI11l = i1I1IlI11l;
            this.Ill11l1Ill1lIlIIII111lIIll.replaceAll((p2, n6) -> Math.max(n6, n4 + n5));
            this.lII1Il1l1l.replaceAll((p2, n9) -> Math.max(n9, n7 + n8 * 2));
            this.llI1I1llllllIIl1IlIlI1.replaceAll((p2, n12) -> Math.max(n12, n10 + n11));
        }
        final Iterator<Map.Entry<Long, Integer>> iterator = this.Ill11l1Ill1lIlIIII111lIIll.entrySet().iterator();
        while (iterator.hasNext()) {
            final Map.Entry entry = iterator.next();
            if ((int)entry.getValue() < i1I1IlI11l) {
                final Integer n = this.lII1IIllI111I1III1Ill1I.get(entry.getKey());
                if (n == null || !this.MovementPacketEvent(n)) {
                    this.IIlllIII1lIllI11lI1l1l1I1Il11.put((Long)entry.getKey(), i1I1IlI11l + 4 + this.Il1II11II1lIIII11I1lII1l);
                    this.II1Il11l111II11IIl(BlockPos.fromLong((long)entry.getKey()), true, false, i1I1IlI11l);
                }
                iterator.remove();
            }
        }
        this.lII1IIllI111I1III1Ill1I.keySet().retainAll(this.Ill11l1Ill1lIlIIII111lIIll.keySet());
        this.lIlIlII1lI1I1I1l1Il1I1Il1l1.values().retainAll(this.Ill11l1Ill1lIlIIII111lIIll.keySet());
        this.ll1I1lllI1111111.retainAll(this.Ill11l1Ill1lIlIIII111lIIll.keySet());
        if (this.IlllllI1I1llIIl11 != Long.MIN_VALUE && !this.Ill11l1Ill1lIlIIII111lIIll.containsKey(this.IlllllI1I1llIIl11)) {
            this.IlllllI1I1llIIl11 = Long.MIN_VALUE;
            this.lIII1I1lI11lI1llI1lI = null;
        }
        this.IlII1II11II11lII1lIIlI1l.values().removeIf(n14 -> n14 < n13);
        this.IIIlI1I1lIlI1l1llII.keySet().retainAll(this.IlII1II11II11lII1lIIlI1l.keySet());
        this.l11l1l11I1I11.values().removeIf(n16 -> n16 < n15);
        this.lIlIl1llIl1ll11IlI1llIll1II11.values().removeIf(n18 -> n18 < n17 - 60);
        final Iterator<Map.Entry<Long, Integer>> iterator2 = this.lII1Il1l1l.entrySet().iterator();
        while (iterator2.hasNext()) {
            final Map.Entry entry2 = iterator2.next();
            if ((int)entry2.getValue() < i1I1IlI11l) {
                final Integer n2 = this.lIIlIIIIll11l11II1II.get(entry2.getKey());
                final BlockPos fromLong = BlockPos.fromLong((long)entry2.getKey());
                final boolean b = !CrystalAura.GC.world.getBlockState(fromLong).isReplaceable();
                if (!b && (n2 == null || !this.MovementPacketEvent(n2))) {
                    this.IIlllIII1lIllI11lI1l1l1I1Il11.put((Long)entry2.getKey(), i1I1IlI11l + 10 + this.Il1II11II1lIIII11I1lII1l);
                    this.II1Il11l111II11IIl(fromLong, false, false, i1I1IlI11l);
                }
                else if (b) {
                    this.II1Il11l111II11IIl(fromLong, false, true, i1I1IlI11l);
                }
                iterator2.remove();
            }
        }
        this.lIIlIIIIll11l11II1II.values().removeIf(n20 -> n20 < n19 - 40);
        this.IIlllIII1lIllI11lI1l1l1I1Il11.values().removeIf(n22 -> n22 < n21);
        final boolean b2 = this.PreRenderTickEvent(this.I1I1IlI11l) <= l1ll1lIl1llllll1 + 2 || this.NetRegionManager(i1I1IlI11l, l1ll1lIl1llllll1 + 2) || this.ll1l11l11l1llI1(l1ll1lIl1llllll1 + 2);
        final Iterator<Map.Entry<Integer, Integer>> iterator3 = this.llI1I1llllllIIl1IlIlI1.entrySet().iterator();
        while (iterator3.hasNext()) {
            final Map.Entry entry3 = iterator3.next();
            if ((int)entry3.getValue() >= i1I1IlI11l) {
                continue;
            }
            iterator3.remove();
            final int intValue = (int)entry3.getKey();
            final Double n3 = this.IIl1l111ll1IIIIl1I1lIllI1Il.remove(intValue);
            if (n3 == null) {
                continue;
            }
            final Entity entityById = CrystalAura.GC.world.getEntityById(intValue);
            final boolean b3 = entityById instanceof EndCrystalEntity && entityById.isAlive();
            if (b3 && this.lI1l111III11III1111I1.merge(intValue, 1, Integer::sum) >= 3 && !this.Il1IlIl1IlI1l11Illl1I1.containsKey(intValue)) {
                this.Il1IlIl1IlI1l11Illl1I1.put(intValue, CrystalAura.GC.player.getEntityPos());
                if (this.Illl1IllllIllIllII()) {
                    this.Ill111lllI1lI1l1IIIl1.II1Il11l111II11IIl("REACH", "\u043a\u0440\u0438\u0441\u0442\u0430\u043b\u043b #%range \u043f\u0435\u0440\u0435\u0436\u0438\u043b %range \u0443\u0434\u0430\u0440\u0430 \u2014 \u043d\u0435 \u0431\u044c\u0451\u043c, \u043f\u043e\u043a\u0430 \u043d\u0435 \u0441\u0434\u0432\u0438\u043d\u0435\u043c\u0441\u044f \u043d\u0430 \u0431\u043b\u043e\u043a", intValue, 3);
                }
            }
            if (!this.IIIl111II11l1IllI1Il1lIIl1l1lI.llIII1Il1l1l11lI1IlIIllII1() || this.IlIll1IlIIl1IIIlI1I1l.contains(intValue)) {
                continue;
            }
            if (b2) {
                continue;
            }
            if (b3) {
                this.II1Il11l111II11IIl(intValue, n3, i1I1IlI11l, l1ll1lIl1llllll1);
            }
            else {
                if (n3 < this.IlI1lIl111l - 0.2) {
                    continue;
                }
                this.IlI1lIl111l = Math.min(3.0, this.IlI1lIl111l + 0.05);
                this.l1l11lI1lIIlI.removeIf(l1I1IIl111Il1l1l -> l1I1IIl111Il1l1l.I1II1lI1I1IlI() <= n23);
            }
        }
        this.IIl1l111ll1IIIIl1I1lIllI1Il.keySet().retainAll(this.llI1I1llllllIIl1IlIlI1.keySet());
        this.IlIll1IlIIl1IIIlI1I1l.retainAll(this.llI1I1llllllIIl1IlIlI1.keySet());
        this.l1I1I1lllIIlllIl1IlllIl11II.retainAll(this.llI1I1llllllIIl1IlIlI1.keySet());
        this.II1lIllIlll1lIlIII11l1II.retainAll(this.llI1I1llllllIIl1IlIlI1.keySet());
        this.l1l11lI1lIIlI.removeIf(l1I1IIl111Il1l1l2 -> n24 - l1I1IIl111Il1l1l2.l1l1IlllllI111l1II1IIIl1() > 600 || l1I1IIl111Il1l1l2.l1l1IlllllI111l1II1IIIl1() > n24);
        this.l1lII1I1I1l1lII.removeIf(l1I1IIl111Il1l1l3 -> n25 - l1I1IIl111Il1l1l3.l1l1IlllllI111l1II1IIIl1() > 600 || l1I1IIl111Il1l1l3.l1l1IlllllI111l1II1IIIl1() > n25);
        this.lIlII1lIlIllI1lIIl1IIIIll1l(i1I1IlI11l);
        if (this.lII11I1I1lll11I1l.size() > 64) {
            this.lII11I1I1lll11I1l.clear();
        }
        this.lll1lllII1lIIIllI1IIlIl1lllll.removeIf(ill111IlI11l -> n26 - ill111IlI11l.l1l1IlllllI111l1II1IIIl1() > n27 + 5 || ill111IlI11l.l1l1IlllllI111l1II1IIIl1() > n26 + 1);
        this.lII11l11lIIII1I1I1I111I1I1.removeIf(this::EventDirection);
        this.lI1l111III11III1111I1.keySet().removeIf(this::EventDirection);
        this.Il1IlIl1IlI1l11Illl1I1.keySet().removeIf(this::EventDirection);
        this.II1I1lII1lI11II1.keySet().removeIf(this::EventDirection);
        this.lll11l1IlIIIlIlI1l1l.values().removeIf(n29 -> n29 < n28);
        this.l1lIIlIllIll111II11I111II.values().removeIf(n31 -> n31 < n30);
        this.IlII1ll1lI1l1IIlll1lI111.values().removeIf(n33 -> n33 < n32);
        this.II1llI1l1l.clear();
        if (this.Il11llI1III1lI1Il1IlI != null && i1I1IlI11l - this.Il11llI1III1lI1Il1IlI.l1l1IlllllI111l1II1IIIl1() > 40) {
            this.Il11llI1III1lI1Il1IlI = null;
        }
    }
    
    private lIIIlI1III1 l1lll11l1l(final Vec3d vec3d, final Rotation iii1I1III11II11llllIlII) {
        this.Illll11l11ll11111II1II1ll1 = 0;
        this.IlIl11ll1lII11Il1lII11IllI11lI = 0;
        this.Ill11lll1III = 0;
        final EndCrystalEntity endCrystalEntity = (this.Il1IIIIll1Il1I1llIl == null) ? null : this.Il1IIIIll1Il1I1llIl.I1llllII1I();
        final boolean illI1l1l1 = this.IllI1l1l1(itemStack -> itemStack.isOf(Items.END_CRYSTAL));
        final boolean b = illI1l1l1 && this.I111I1l1l11IlI11Ill11ll1ll1l1I.isEnabled() && this.IllI1l1l1(itemStack2 -> itemStack2.isOf(Items.OBSIDIAN));
        final boolean llIlIllIl1111111lIl1I1l1 = this.llIlIllIl1111111lIl1I1l1();
        final boolean b2 = llIlIllIl1111111lIl1I1l1 && this.IllI1l1l1(itemStack3 -> itemStack3.isOf(Items.GLOWSTONE));
        final boolean b3 = llIlIllIl1111111lIl1I1l1 && b2 && this.IllI1l1l1(itemStack4 -> itemStack4.isOf(Items.RESPAWN_ANCHOR)) && this.I1I11lIII111lIll1(0);
        final boolean il1I11IllIlIll = this.Il1I11IllIlIll();
        final boolean b4 = this.Il1I1l1Il1I11llI.isEnabled() && this.I111I1I1IllI1l1III1Ill1lI == null && this.Il1IIIIll1Il1I1llIl == null;
        final boolean li1lI111II = this.lI1lI111II();
        final boolean b5 = this.IlIII11l1IlIlIIlI.isEnabled() || this.lIIIlllIl1ll1III1IlIllII11.isEnabled();
        final boolean b6 = b5 || this.I11ll1I111l.isEnabled();
        final double ll1ll1I1lIIII11IlI11l1lIIllll = this.ll1ll1I1lIIII11IlI11l1lIIllll();
        final double ii11ll1I = this.II11ll1I();
        final BlockPos blockPos = (this.IlIIlI11l11ll1IlIIIlIlI1 != null && this.IIIlll111l111(this.IlIIlI11l11ll1IlIIIlIlI1) >= 0.8f && (CrystalAura.GC.player.getOffHandStack().isOf(Items.END_CRYSTAL) || this.lIlllI1ll1() == I1II1lIIl11ll1.II1Il11l111II11IIl.l1lIIllIlII11l1l1I)) ? this.IlIIlI11l11ll1IlIIIlIlI1 : null;
        final HashSet<Long> set = new HashSet<Long>();
        final Set<Long> set2 = this.IlIII11l1IlIlIIlI.isEnabled() ? this.l1lll11l1l(set) : Set.of();
        final Set<Long> set3 = this.lIIIlllIl1ll1III1IlIllII11.isEnabled() ? this.lI1llIlIl1() : Set.of();
        final ArrayList list = new ArrayList<l1IIl11lI>();
        final ArrayList list2 = new ArrayList();
        for (final BlockPos blockPos2 : this.l1I1IlllIlI(vec3d, ll1ll1I1lIIII11IlI11l1lIIllll)) {
            if (this.I1l1llll1llIlIl1II11II(blockPos2)) {
                this.IlI1IlIl1l1llll1IIIIIlll1Il("\u0441\u043f\u043e\u0442 \u0432 \u0447\u0451\u0440\u043d\u043e\u043c \u0441\u043f\u0438\u0441\u043a\u0435 (\u0441\u0435\u0440\u0432\u0435\u0440 \u043e\u0442\u043a\u0430\u0437\u0430\u043b / \u043a\u0440\u0438\u0441\u0442\u0430\u043b\u043b \u043d\u0435 \u043f\u043e\u044f\u0432\u0438\u043b\u0441\u044f)");
            }
            else {
                final BlockState blockState = CrystalAura.GC.world.getBlockState(blockPos2);
                if (blockState.isOf(Blocks.RESPAWN_ANCHOR)) {
                    if (!llIlIllIl1111111lIl1I1l1 || (this.ll11I111lI1l() && this.lII1Il1l1l.containsKey(blockPos2.asLong()))) {
                        continue;
                    }
                    final int intValue = (int)blockState.get((Property)RespawnAnchorBlock.CHARGES);
                    I1l11IIlIIIll1l1lI1II illl1IlIlI1Il11ll11 = this.Illl1IlIlI1Il11ll11(intValue);
                    if (illl1IlIlI1Il11ll11 == I1l11IIlIIIll1l1lI1II.IlII111lIIIll1Il1lIlll && (!b2 || !this.I1I11lIII111lIll1(intValue))) {
                        illl1IlIlI1Il11ll11 = null;
                    }
                    if (illl1IlIlI1Il11ll11 == null) {
                        continue;
                    }
                    this.II1Il11l111II11IIl(list, blockPos2, illl1IlIlI1Il11ll11, Vec3d.ofCenter((Vec3i)blockPos2), 5.0f, blockPos2, null, (intValue > 0) ? 3.0f : 1.5f);
                }
                else if (!il1I11IllIlIll) {
                    this.IlI1IlIl1l1llll1IIIIIlll1Il("\u0437\u0430\u0434\u0435\u0440\u0436\u043a\u0430 \u0443\u0441\u0442\u0430\u043d\u043e\u0432\u043a\u0438");
                }
                else {
                    if (illI1l1l1 && set2.contains(blockPos2.asLong())) {
                        this.II1Il11l111II11IIl(list, blockPos2, blockState, set, endCrystalEntity, vec3d, ii11ll1I);
                    }
                    final boolean b7 = l1I1IlllIlI(vec3d, NetRegionManager(blockPos2)) <= ii11ll1I * ii11ll1I;
                    if (lIIl11l111lIIl1ll(blockState)) {
                        if (!illI1l1l1) {
                            this.IlI1IlIl1l1llll1IIIIIlll1Il("\u043d\u0435\u0442 \u043a\u0440\u0438\u0441\u0442\u0430\u043b\u043b\u043e\u0432");
                        }
                        else if (!b7) {
                            this.IlI1IlIl1l1llll1IIIIIlll1Il("\u043e\u0441\u043d\u043e\u0432\u0430\u043d\u0438\u0435: \u043a\u0440\u0438\u0441\u0442\u0430\u043b\u043b \u0431\u044b\u043b \u0431\u044b \u0434\u0430\u043b\u044c\u0448\u0435 \u0434\u0430\u043b\u044c\u043d\u043e\u0441\u0442\u0438 \u0443\u0434\u0430\u0440\u0430");
                        }
                        else if (this.Ill11l1Ill1lIlIIII111lIIll.containsKey(blockPos2.asLong())) {
                            this.IlI1IlIl1l1llll1IIIIIlll1Il("\u043e\u0441\u043d\u043e\u0432\u0430\u043d\u0438\u0435: \u0443\u0436\u0435 \u0441\u0442\u0430\u0432\u0438\u043c, \u0436\u0434\u0451\u043c \u043f\u043e\u0434\u0442\u0432\u0435\u0440\u0436\u0434\u0435\u043d\u0438\u044f");
                        }
                        else if (this.ll11I111lI1l() && this.lII1Il1l1l.containsKey(blockPos2.asLong())) {
                            this.IlI1IlIl1l1llll1IIIIIlll1Il("\u043e\u0441\u043d\u043e\u0432\u0430\u043d\u0438\u0435: \u043d\u0430\u0448\u0430 \u043e\u0431\u0441\u0430 \u0435\u0449\u0451 \u0431\u0435\u0437 \u043f\u043e\u0434\u0442\u0432\u0435\u0440\u0436\u0434\u0435\u043d\u0438\u044f \u0441\u0435\u0440\u0432\u0435\u0440\u0430 (Grim AirLiquidPlace)");
                        }
                        else {
                            final BlockPos up = blockPos2.up();
                            final BlockState blockState2 = CrystalAura.GC.world.getBlockState(up);
                            if (blockState2.isAir()) {
                                if (this.l1I1IlllIlI(blockPos2, (Entity)endCrystalEntity)) {
                                    this.II1Il11l111II11IIl(list, blockPos2, I1l11IIlIIIll1l1lI1II.Il11l1lI, CloudAvatarApi(blockPos2), 6.0f, (blockPos != null && blockPos.isWithinDistance((Vec3i)up, 2.5)) ? blockPos : null, null, blockPos2.equals((Object)this.l1IlIlI1I1Il11lI111l1lII1) ? 1.5f : 0.0f);
                                    if (!set3.contains(blockPos2.asLong())) {
                                        continue;
                                    }
                                    this.II1Il11l111II11IIl(list, blockPos2, I1l11IIlIIIll1l1lI1II.Il11l1lI, CloudAvatarApi(blockPos2), 6.0f, blockPos2, null, -3.0f);
                                }
                                else {
                                    this.IlI1IlIl1l1llll1IIIIIlll1Il("\u043e\u0441\u043d\u043e\u0432\u0430\u043d\u0438\u0435: \u043c\u0435\u0441\u0442\u043e \u0437\u0430\u043d\u044f\u0442\u043e \u0441\u0443\u0449\u043d\u043e\u0441\u0442\u044c\u044e \u0438\u043b\u0438 \u0446\u0435\u043b\u044c\u044e");
                                    final EndCrystalEntity endCrystalEntity2 = this.l11Il11III.isEnabled() ? this.II1Il11l111II11IIl(blockPos2, (Entity)endCrystalEntity) : null;
                                    if (endCrystalEntity2 == null) {
                                        continue;
                                    }
                                    list2.add(new lIIl11l111lIIl1ll(blockPos2.toImmutable(), endCrystalEntity2));
                                }
                            }
                            else if (!this.I11ll1I111l.isEnabled() && this.l1I1IlllIlI(up, blockState2) != 1) {
                                this.IlI1IlIl1l1llll1IIIIIlll1Il("\u043e\u0441\u043d\u043e\u0432\u0430\u043d\u0438\u0435: \u043d\u0430\u0434 \u043d\u0438\u043c \u0431\u043b\u043e\u043a");
                            }
                            else {
                                if (!this.II1Il11l111II11IIl(l1I1lI1I11(blockPos2), (Entity)endCrystalEntity)) {
                                    continue;
                                }
                                final int l1I1IlllIlI = this.l1I1IlllIlI(up, blockState2);
                                if (l1I1IlllIlI <= 0) {
                                    continue;
                                }
                                this.II1Il11l111II11IIl(list, up, I1l11IIlIIIll1l1lI1II.ll1I1IIl111llIIl1lIllII1I11l1, CloudAvatarApi(blockPos2), 6.0f, up, null, this.II1Il11l111II11IIl(up, l1I1IlllIlI), l1I1IlllIlI);
                            }
                        }
                    }
                    else if (set3.contains(blockPos2.asLong()) && b && this.NbtItemFilter(blockPos2) && CrystalAura.GC.world.isAir(blockPos2.up()) && this.l1I1IlllIlI(blockPos2, Blocks.OBSIDIAN.getDefaultState()) > 0) {
                        this.II1Il11l111II11IIl(list, blockPos2, I1l11IIlIIIll1l1lI1II.IllI1IllIII1I, CloudAvatarApi(blockPos2), 6.0f, blockPos2, null, -6.0f);
                    }
                    else {
                        if (b && b7 && this.NbtItemFilter(blockPos2) && CrystalAura.GC.world.isAir(blockPos2.up()) && this.II1Il11l111II11IIl(l1I1lI1I11(blockPos2), (Entity)endCrystalEntity)) {
                            this.II1Il11l111II11IIl(list, blockPos2, I1l11IIlIIIll1l1lI1II.IllI1IllIII1I, CloudAvatarApi(blockPos2), 6.0f, null, blockPos2, blockPos2.equals((Object)this.l1IlIlI1I1Il11lI111l1lII1) ? -2.5f : -4.0f);
                        }
                        else if (b6 && illI1l1l1 && b && b7 && !blockState.isReplaceable() && CrystalAura.GC.world.isAir(blockPos2.up()) && !this.lII1Il1l1l.containsKey(blockPos2.asLong()) && !this.l11II1IIl1IIlIll1IIl(blockPos2) && this.IIl1IlII1III1IIl1IIl(blockPos2) && this.II1Il11l111II11IIl(l1I1lI1I11(blockPos2), (Entity)endCrystalEntity)) {
                            final int l1I1IlllIlI2 = this.l1I1IlllIlI(blockPos2, blockState);
                            if (l1I1IlllIlI2 > 0) {
                                this.II1Il11l111II11IIl(list, blockPos2, I1l11IIlIIIll1l1lI1II.ll1I1IIl111llIIl1lIllII1I11l1, CloudAvatarApi(blockPos2), 6.0f, null, null, this.II1Il11l111II11IIl(blockPos2, l1I1IlllIlI2 + 1) - 1.5f, l1I1IlllIlI2 + 1);
                            }
                        }
                        if (!b3 || !this.NbtItemFilter(blockPos2)) {
                            continue;
                        }
                        this.II1Il11l111II11IIl(list, blockPos2, I1l11IIlIIIll1l1lI1II.llIlIIllIlll1l1lll1l1I1l, Vec3d.ofCenter((Vec3i)blockPos2), 5.0f, blockPos2, null, -3.0f);
                    }
                }
            }
        }
        if (il1I11IllIlIll && b5) {
            this.II1Il11l111II11IIl(list, vec3d, ll1ll1I1lIIII11IlI11l1lIIllll);
        }
        if (il1I11IllIlIll && b6 && illI1l1l1) {
            this.II1Il11l111II11IIl(list, vec3d, ll1ll1I1lIIII11IlI11l1lIIllll, ii11ll1I, endCrystalEntity);
        }
        this.Illll11l11ll11111II1II1ll1 = list.size();
        if (list.isEmpty()) {
            return null;
        }
        list.sort(Comparator.comparingDouble(l1IIl11lI2 -> -l1IIl11lI2.I11II11ll1l11IlIlI1lll1()));
        final ArrayList list3 = new ArrayList();
        final ArrayList list4 = new ArrayList();
        final EnumMap enumMap = new EnumMap(I1l11IIlIIIll1l1lI1II.class);
        this.IlII1ll1lI1l1IIlll1lI111.values().removeIf(n4 -> n4 < CrystalAura.GC.player.age);
        final lI1IlIl1I11II111l11l li1IlIl1I11II111l11l = new lI1IlIl1I11II111l11l(12);
        final boolean i1I11I1l1lI1llIl1III = this.I1I11I1l1lI1llIl1III();
        for (l1IIl11lI l1IIl11lI : list) {
            final boolean b8 = (l1IIl11lI.IIIIIllllllI1I1l111() == this.l1lI1lIIIIlIIl && l1IIl11lI.pos().equals((Object)this.I1II1I1IIl1)) || this.II1Il11l111II11IIl(l1IIl11lI);
            final long n = l1IIl11lI.pos().asLong() * 8L + l1IIl11lI.IIIIIllllllI1I1l111().ordinal();
            if (!b8 && this.IlII1ll1lI1l1IIlll1lI111.containsKey(n)) {
                if (!i1I11I1l1lI1llIl1III) {
                    continue;
                }
                this.IlI1IlIl1l1llll1IIIIIlll1Il(String.valueOf(l1IIl11lI.IIIIIllllllI1I1l111()) + ": \u0433\u0440\u0430\u043d\u044c \u043d\u0435 \u0432\u0438\u0434\u043d\u0430 \u0438\u0437 \u0433\u043b\u0430\u0437 (\u043d\u0435\u0434\u0430\u0432\u043d\u043e \u043f\u0440\u043e\u0432\u0435\u0440\u044f\u043b\u0438)");
            }
            else if ((b8 ? 0 : enumMap.merge(l1IIl11lI.IIIIIllllllI1I1l111(), 1, Integer::sum)) > l1lll11l1l(l1IIl11lI.IIIIIllllllI1I1l111())) {
                if (!i1I11I1l1lI1llIl1III) {
                    continue;
                }
                this.IlI1IlIl1l1llll1IIIIIlll1Il(String.valueOf(l1IIl11lI.IIIIIllllllI1I1l111()) + ": \u0437\u0430 \u043f\u0440\u0435\u0434\u0435\u043b\u0430\u043c\u0438 \u043a\u0432\u043e\u0442\u044b \u0442\u043e\u0447\u043d\u043e\u0433\u043e \u0441\u0447\u0451\u0442\u0430 (" + l1lll11l1l(l1IIl11lI.IIIIIllllllI1I1l111()));
            }
            else {
                final boolean b9 = l1IIl11lI.IIIIIllllllI1I1l111() == I1l11IIlIIIll1l1lI1II.IlII111lIIIll1Il1lIlll || l1IIl11lI.IIIIIllllllI1I1l111() == I1l11IIlIIIll1l1lI1II.I1llll1l1lI11I1ll;
                if (!b8 && !b9 && l1IIl11lI.IIIIIllllllI1I1l111() != I1l11IIlIIIll1l1lI1II.ll1I1IIl111llIIl1lIllII1I11l1 && li1IlIl1I11II111l11l.III1lIll1lIl1I1lll() > l1IIl11lI.I11II11ll1l11IlIlI1lll1() + 15.0f + l1IIl11lI.IIlll1I11I1111l1()) {
                    if (!i1I11I1l1lI1llIl1III) {
                        continue;
                    }
                    this.IlI1IlIl1l1llll1IIIIIlll1Il(String.valueOf(l1IIl11lI.IIIIIllllllI1I1l111()) + ": \u043e\u0442\u0441\u0435\u0447\u0451\u043d \u0432\u0435\u0440\u0445\u043d\u0435\u0439 \u043e\u0446\u0435\u043d\u043a\u043e\u0439 (12 \u0441\u043f\u043e\u0442\u043e\u0432 \u0437\u0430\u0432\u0435\u0434\u043e\u043c\u043e \u043b\u0443\u0447\u0448\u0435)");
                }
                else {
                    final l11II1IIl1IIlIll1IIl ii1Il11l111II11IIl = this.II1Il11l111II11IIl(l1IIl11lI.l1Il1l11lIIII1ll1I(), l1IIl11lI.IIl1l1IIlllII11I1lII111I11lIl1(), l1IIl11lI.Illl1IIIIIl1lIl(), l1IIl11lI.lIl1llllI1l1IIlllI1I(), b9, (l1IIl11lI.IIIIIllllllI1I1l111() == I1l11IIlIIIll1l1lI1II.ll1I1IIl111llIIl1lIllII1I11l1) ? Math.max(0, l1IIl11lI.I1ll11lI11I1II1I1I1l111lIIlll()) : 0);
                    if (ii1Il11l111II11IIl == null) {
                        this.II1Il11l111II11IIl(l1IIl11lI, null, 0.0f, this.lI1lI11Illl);
                    }
                    else if (l1IIl11lI.IIIIIllllllI1I1l111() == I1l11IIlIIIll1l1lI1II.ll1I1IIl111llIIl1lIllII1I11l1 && l1IIl11lI.I1ll11lI11I1II1I1I1l111lIIlll() > 2 && !this.lIIIlI1III1(ii1Il11l111II11IIl.I1II1II1III11Il1())) {
                        this.II1Il11l111II11IIl(l1IIl11lI, ii1Il11l111II11IIl, 0.0f, "\u0446\u0435\u043b\u044c \u0434\u0432\u0438\u0433\u0430\u0435\u0442\u0441\u044f \u2014 \u043a\u043e\u043f\u0430\u0442\u044c \u0431\u0435\u0441\u0441\u043c\u044b\u0441\u043b\u0435\u043d\u043d\u043e");
                    }
                    else {
                        final boolean b10 = !ii1Il11l111II11IIl.I1l1I111Il1l1111IIl1Il();
                        final boolean b11 = l1IIl11lI.IIIIIllllllI1I1l111() == I1l11IIlIIIll1l1lI1II.I1llll1l1lI11I1ll && this.l1lIIlIllIll111II11I111II.containsKey(l1IIl11lI.pos().asLong());
                        final boolean b12 = l1IIl11lI.IIIIIllllllI1I1l111() == I1l11IIlIIIll1l1lI1II.Il11l1lI || l1IIl11lI.IIIIIllllllI1I1l111() == I1l11IIlIIIll1l1lI1II.IllI1IllIII1I;
                        if (b10 && !b11 && li1lI111II && IllI1l1l1(l1IIl11lI.IIIIIllllllI1I1l111()) == l11IllI1I11.I111I1lll1lIIIlI11IlI1lII) {
                            this.II1Il11l111II11IIl(l1IIl11lI, ii1Il11l111II11IIl, 0.0f, "\u0440\u0430\u043d\u043e, \u0430 \u043a \u044d\u0442\u043e\u043c\u0443 \u043e\u043a\u043d\u0443 \u0443\u0436\u0435 \u0441\u0442\u043e\u0438\u0442 \u043d\u0430\u0448 \u044f\u043a\u043e\u0440\u044c");
                        }
                        else if (b10 && !b11 && (!b4 || !b12)) {
                            this.II1Il11l111II11IIl(l1IIl11lI, ii1Il11l111II11IIl, 0.0f, b4 ? "\u0440\u0430\u043d\u043e, \u0430 \u043f\u0440\u0435\u0434\u0443\u0441\u0442\u0430\u043d\u043e\u0432\u043a\u0430 \u0442\u043e\u043b\u044c\u043a\u043e \u0434\u043b\u044f \u043a\u0440\u0438\u0441\u0442\u0430\u043b\u043b\u0430/\u043e\u0431\u0441\u044b/\u044f\u043a\u043e\u0440\u044f" : "\u0440\u0430\u043d\u043e, \u043f\u0440\u0435\u0434\u0443\u0441\u0442\u0430\u043d\u043e\u0432\u043a\u0430 \u0432\u044b\u043a\u043b\u044e\u0447\u0435\u043d\u0430 \u0438\u043b\u0438 \u0443\u0436\u0435 \u0435\u0441\u0442\u044c \u043e\u0436\u0438\u0434\u0430\u043d\u0438\u0435/break");
                        }
                        else if (l1IIl11lI.I1ll11lI11I1II1I1I1l111lIIlll() > 10 && ii1Il11l111II11IIl.III1II1lIIIIl1() < this.Il1lIIl1lII.IlIIl1IIl1IlI1IIl1Il1()) {
                            this.II1Il11l111II11IIl(l1IIl11lI, ii1Il11l111II11IIl, 0.0f, i1I11I1l1lI1llIl1III ? String.format(Locale.ROOT, "\u043a\u043e\u043f\u0430\u0442\u044c %range \u0442 \u0440\u0430\u0434\u0438 %.1f < \u043f\u043e\u0440\u043e\u0433\u0430 \u043a\u043e\u043f\u0430\u043d\u0438\u044f %.1f", l1IIl11lI.I1ll11lI11I1II1I1I1l111lIIlll(), ii1Il11l111II11IIl.III1II1lIIIIl1(), this.Il1lIIl1lII.IlIIl1IIl1IlI1IIl1Il1()) : null);
                            if (!ii1Il11l111II11IIl.I1l1I111Il1l1111IIl1Il() || (ii1Il11l111II11IIl.III1II1lIIIIl1() < Math.max(6.0f, this.lIIlI11I1Il1l1Il.IlIIl1IIl1IlI1IIl1Il1()) && !this.II1Il11l111II11IIl(ii1Il11l111II11IIl))) {
                                continue;
                            }
                            list4.add(new IIl1IlII1III1IIl1IIl(l1IIl11lI, ii1Il11l111II11IIl, ii1Il11l111II11IIl.value() + l1IIl11lI.IIlll1I11I1111l1()));
                        }
                        else {
                            final float n2 = ii1Il11l111II11IIl.value() + l1IIl11lI.IIlll1I11I1111l1() - (b10 ? 6.0f : 0.0f);
                            final boolean b13 = !ii1Il11l111II11IIl.I1l1I111Il1l1111IIl1Il() && l1IIl11lI.IIIIIllllllI1I1l111() != I1l11IIlIIIll1l1lI1II.IllI1IllIII1I && this.I1I1lI111lII1(ii1Il11l111II11IIl.I1II1II1III11Il1()) && n2 + 6.0f > 0.0f;
                            if (n2 <= 0.0f && !b13 && !b11 && (!ii1Il11l111II11IIl.I1l1I111Il1l1111IIl1Il() || !this.II1Il11l111II11IIl(ii1Il11l111II11IIl))) {
                                this.II1Il11l111II11IIl(l1IIl11lI, ii1Il11l111II11IIl, n2, "\u0432 \u043c\u0438\u043d\u0443\u0441: \u043f\u043e \u043d\u0430\u043c \u0431\u043e\u043b\u044c\u0448\u0435, \u0447\u0435\u043c \u043f\u043e \u0446\u0435\u043b\u0438");
                            }
                            else {
                                float a = n2 - this.II1Il11l111II11IIl(l1IIl11lI, ii1Il11l111II11IIl, n2);
                                if (b11) {
                                    a += 0.8f * ii1Il11l111II11IIl.lIIlIlIII1ll11() * this.Il1Il11IIl1lIII1();
                                }
                                if (b8) {
                                    a += Math.max(3.0f, 0.2f * Math.abs(a));
                                }
                                this.II1Il11l111II11IIl(l1IIl11lI, ii1Il11l111II11IIl, a, null);
                                list3.add(new IIl1IlII1III1IIl1IIl(l1IIl11lI, ii1Il11l111II11IIl, a));
                                if (!ii1Il11l111II11IIl.I1l1I111Il1l1111IIl1Il() || l1IIl11lI.IIIIIllllllI1I1l111() == I1l11IIlIIIll1l1lI1II.ll1I1IIl111llIIl1lIllII1I11l1 || this.IlII1ll1lI1l1IIlll1lI111.containsKey(n)) {
                                    continue;
                                }
                                li1IlIl1I11II111l11l.II1Il11l111II11IIl(n, a);
                            }
                        }
                    }
                }
            }
        }
        list3.sort(Comparator.comparingDouble(il1IlII1III1IIl1IIl5 -> -il1IlII1III1IIl1IIl5.value()));
        this.IlIl11ll1lII11Il1lII11IllI11lI = list3.size();
        lIIIlI1III1 liiIlI1III1 = null;
        int n3 = 0;
        final HashMap hashMap = new HashMap();
        final ArrayList list5 = new ArrayList();
        for (final IIl1IlII1III1IIl1IIl il1IlII1III1IIl1IIl : list3) {
            final l1IIl11lI llII1ll1l1l1Ill1lIllIlI = il1IlII1III1IIl1IIl.llII1ll1l1l1Ill1lIllIlI();
            final long tracers = llII1ll1l1l1Ill1lIllIlI.pos().asLong() * 8L + llII1ll1l1l1Ill1lIllIlI.IIIIIllllllI1I1l111().ordinal();
            Rotation ii1Il11l111II11IIl2;
            if (hashMap.containsKey(tracers)) {
                ii1Il11l111II11IIl2 = (Rotation)hashMap.get(tracers);
            }
            else {
                if (this.IlII1ll1lI1l1IIlll1lI111.containsKey(tracers) && !this.II1Il11l111II11IIl(llII1ll1l1l1Ill1lIllIlI)) {
                    list5.add(il1IlII1III1IIl1IIl);
                    continue;
                }
                if (n3++ >= 12) {
                    break;
                }
                ii1Il11l111II11IIl2 = this.II1Il11l111II11IIl(llII1ll1l1l1Ill1lIllIlI.IIIIIllllllI1I1l111(), llII1ll1l1l1Ill1lIllIlI.pos(), this.I111IIl1l1l, iii1I1III11II11llllIlII);
                hashMap.put(tracers, ii1Il11l111II11IIl2);
                if (ii1Il11l111II11IIl2 == null) {
                    this.IlII1ll1lI1l1IIlll1lI111.put(tracers, CrystalAura.GC.player.age + 3);
                }
            }
            if (ii1Il11l111II11IIl2 != null) {
                if (llII1ll1l1l1Ill1lIllIlI.IIIIIllllllI1I1l111() == I1l11IIlIIIll1l1lI1II.Il11l1lI || llII1ll1l1l1Ill1lIllIlI.IIIIIllllllI1I1l111() == I1l11IIlIIIll1l1lI1II.IllI1IllIII1I) {
                    this.l1IlIlI1I1Il11lI111l1lII1 = llII1ll1l1l1Ill1lIllIlI.pos();
                }
                if (llII1ll1l1l1Ill1lIllIlI.IIIIIllllllI1I1l111() == I1l11IIlIIIll1l1lI1II.ll1I1IIl111llIIl1lIllII1I11l1 && llII1ll1l1l1Ill1lIllIlI.pos().equals((Object)this.IlIIlI11l11ll1IlIIIlIlI1)) {
                    this.l1IIII11IIIII11IlIl1I1II = CrystalAura.GC.player.age;
                }
                liiIlI1III1 = new lIIIlI1III1(llII1ll1l1l1Ill1lIllIlI.IIIIIllllllI1I1l111(), null, llII1ll1l1l1Ill1lIllIlI.pos(), ii1Il11l111II11IIl2, il1IlII1III1IIl1IIl.I111IIlIl1I1l1().III1II1lIIIIl1(), il1IlII1III1IIl1IIl.I111IIlIl1I1l1().lIIlIlIII1ll11(), il1IlII1III1IIl1IIl.value(), il1IlII1III1IIl1IIl.I111IIlIl1I1l1().I1l1I111Il1l1111IIl1Il(), il1IlII1III1IIl1IIl.I111IIlIl1I1l1().I1II1II1III11Il1());
                break;
            }
            ++this.Ill11lll1III;
            list5.add(il1IlII1III1IIl1IIl);
            if (!i1I11I1l1lI1llIl1III) {
                continue;
            }
            this.l1lll11l1l(String.format(Locale.ROOT, "%s %s: \u0443\u0440\u043e\u043d %.1f \u043f\u043e %s, \u043d\u043e \u0433\u0440\u0430\u043d\u044c \u043d\u0435 \u0432\u0438\u0434\u043d\u0430 \u0438\u0437 \u0433\u043b\u0430\u0437 / \u0434\u0430\u043b\u044c\u0448\u0435 %.2f \u0431", llII1ll1l1l1Ill1lIllIlI.IIIIIllllllI1I1l111(), CaptchaLogger(llII1ll1l1l1Ill1lIllIlI.pos()), il1IlII1III1IIl1IIl.I111IIlIl1I1l1().III1II1lIIIIl1(), I1I1lI111lII1((Entity)il1IlII1III1IIl1IIl.I111IIlIl1I1l1().I1II1II1III11Il1()), this.ll1ll1I1lIIII11IlI11l1lIIllll()), il1IlII1III1IIl1IIl.I111IIlIl1I1l1().III1II1lIIIIl1());
            this.l1llIII1ll11IIII1IllI.add((JsonElement)IllI1l1l1("aimFail", CaptchaLogger(llII1ll1l1l1Ill1lIllIlI.pos()), "kind", llII1ll1l1l1Ill1lIllIlI.IIIIIllllllI1I1l111().name()));
        }
        if (liiIlI1III1 == null && this.Il1IIIIll1Il1I1llIl == null && !list4.isEmpty()) {
            list4.sort(Comparator.comparingDouble(il1IlII1III1IIl1IIl6 -> -il1IlII1III1IIl1IIl6.value()));
            for (final IIl1IlII1III1IIl1IIl il1IlII1III1IIl1IIl2 : list4) {
                final Rotation ii1Il11l111II11IIl3 = this.II1Il11l111II11IIl(I1l11IIlIIIll1l1lI1II.ll1I1IIl111llIIl1lIllII1I11l1, il1IlII1III1IIl1IIl2.llII1ll1l1l1Ill1lIllIlI().pos(), this.I111IIl1l1l, iii1I1III11II11llllIlII);
                if (ii1Il11l111II11IIl3 == null) {
                    continue;
                }
                if (il1IlII1III1IIl1IIl2.llII1ll1l1l1Ill1lIllIlI().pos().equals((Object)this.IlIIlI11l11ll1IlIIIlIlI1)) {
                    this.l1IIII11IIIII11IlIl1I1II = CrystalAura.GC.player.age;
                }
                liiIlI1III1 = new lIIIlI1III1(I1l11IIlIIIll1l1lI1II.ll1I1IIl111llIIl1lIllII1I11l1, null, il1IlII1III1IIl1IIl2.llII1ll1l1l1Ill1lIllIlI().pos(), ii1Il11l111II11IIl3, il1IlII1III1IIl1IIl2.I111IIlIl1I1l1().III1II1lIIIIl1(), il1IlII1III1IIl1IIl2.I111IIlIl1I1l1().lIIlIlIII1ll11(), il1IlII1III1IIl1IIl2.value(), true, il1IlII1III1IIl1IIl2.I111IIlIl1I1l1().I1II1II1III11Il1());
                break;
            }
        }
        if (liiIlI1III1 == null && this.Il1IIIIll1Il1I1llIl == null && illI1l1l1 && il1I11IllIlIll) {
            liiIlI1III1 = this.II1Il11l111II11IIl(iii1I1III11II11llllIlII, endCrystalEntity, ii11ll1I);
        }
        if (liiIlI1III1 == null && this.Il1IIIIll1Il1I1llIl == null && b6) {
            liiIlI1III1 = this.II1Il11l111II11IIl(list5, iii1I1III11II11llllIlII);
        }
        if (liiIlI1III1 != null) {
            this.l1I1IlllIlI(liiIlI1III1);
            if (liiIlI1III1.IIIIIllllllI1I1l111() != this.I1IlIllIl111IIlIIlI || !liiIlI1III1.pos().equals((Object)this.IIIl1IIl11IIll)) {
                this.I1IlIllIl111IIlIIlI = liiIlI1III1.IIIIIllllllI1I1l111();
                this.IIIl1IIl11IIll = liiIlI1III1.pos().toImmutable();
            }
            this.llI1l1ll11I11l1lIIl11I = CrystalAura.GC.player.age;
        }
        else if (this.IIIl1IIl11IIll != null && CrystalAura.GC.player.age - this.llI1l1ll11I11l1lIIl11I > 10) {
            this.IIIl1IIl11IIll = null;
            this.I1IlIllIl111IIlIIlI = null;
        }
        if (!list2.isEmpty()) {
            this.II1Il11l111II11IIl(list2, (liiIlI1III1 == null) ? 0.0f : liiIlI1III1.l1111l1l1l111(), iii1I1III11II11llllIlII);
        }
        if (liiIlI1III1 == null) {
            return null;
        }
        this.I11lIIllIIlI1l1IIlII1I1lIl.add(liiIlI1III1);
        if (liiIlI1III1.I1l1I111Il1l1111IIl1Il() && liiIlI1III1.IIIIIllllllI1I1l111() != I1l11IIlIIIll1l1lI1II.ll1I1IIl111llIIl1lIllII1I11l1) {
            for (final IIl1IlII1III1IIl1IIl il1IlII1III1IIl1IIl3 : list3) {
                if (this.I11lIIllIIlI1l1IIlII1I1lIl.size() >= 10) {
                    break;
                }
                final l1IIl11lI llII1ll1l1l1Ill1lIllIlI2 = il1IlII1III1IIl1IIl3.llII1ll1l1l1Ill1lIllIlI();
                if (!il1IlII1III1IIl1IIl3.I111IIlIl1I1l1().I1l1I111Il1l1111IIl1Il() || llII1ll1l1l1Ill1lIllIlI2.IIIIIllllllI1I1l111() == I1l11IIlIIIll1l1lI1II.ll1I1IIl111llIIl1lIllII1I11l1 || llII1ll1l1l1Ill1lIllIlI2.pos().equals((Object)liiIlI1III1.pos())) {
                    continue;
                }
                if (this.II1Il11l111II11IIl(llII1ll1l1l1Ill1lIllIlI2, il1IlII1III1IIl1IIl3.I111IIlIl1I1l1(), liiIlI1III1)) {
                    continue;
                }
                this.I11lIIllIIlI1l1IIlII1I1lIl.add(new lIIIlI1III1(llII1ll1l1l1Ill1lIllIlI2.IIIIIllllllI1I1l111(), null, llII1ll1l1l1Ill1lIllIlI2.pos(), null, il1IlII1III1IIl1IIl3.I111IIlIl1I1l1().III1II1lIIIIl1(), il1IlII1III1IIl1IIl3.I111IIlIl1I1l1().lIIlIlIII1ll11(), il1IlII1III1IIl1IIl3.value(), true, il1IlII1III1IIl1IIl3.I111IIlIl1I1l1().I1II1II1III11Il1()));
            }
        }
        if (this.I1II1I1IIl1 != null && !liiIlI1III1.pos().equals((Object)this.I1II1I1IIl1)) {
            for (final IIl1IlII1III1IIl1IIl il1IlII1III1IIl1IIl4 : list3) {
                final l1IIl11lI llII1ll1l1l1Ill1lIllIlI3 = il1IlII1III1IIl1IIl4.llII1ll1l1l1Ill1lIllIlI();
                if (llII1ll1l1l1Ill1lIllIlI3.IIIIIllllllI1I1l111() == this.l1lI1lIIIIlIIl && llII1ll1l1l1Ill1lIllIlI3.pos().equals((Object)this.I1II1I1IIl1) && il1IlII1III1IIl1IIl4.I111IIlIl1I1l1().I1l1I111Il1l1111IIl1Il()) {
                    if (this.II1Il11l111II11IIl(llII1ll1l1l1Ill1lIllIlI3, il1IlII1III1IIl1IIl4.I111IIlIl1I1l1(), liiIlI1III1)) {
                        continue;
                    }
                    this.I11lIIllIIlI1l1IIlII1I1lIl.removeIf(liiIlI1III2 -> liiIlI1III2.IIIIIllllllI1I1l111() == l1IIl11lI3.IIIIIllllllI1I1l111() && liiIlI1III2.pos().equals((Object)l1IIl11lI3.pos()));
                    this.I11lIIllIIlI1l1IIlII1I1lIl.add(1, new lIIIlI1III1(llII1ll1l1l1Ill1lIllIlI3.IIIIIllllllI1I1l111(), null, llII1ll1l1l1Ill1lIllIlI3.pos(), null, il1IlII1III1IIl1IIl4.I111IIlIl1I1l1().III1II1lIIIIl1(), il1IlII1III1IIl1IIl4.I111IIlIl1I1l1().lIIlIlIII1ll11(), il1IlII1III1IIl1IIl4.value(), true, il1IlII1III1IIl1IIl4.I111IIlIl1I1l1().I1II1II1III11Il1()));
                    break;
                }
            }
        }
        return liiIlI1III1;
    }
    
    private void II1Il11l111II11IIl(final List<l1IIl11lI> list, final BlockPos blockPos, final I1l11IIlIIIll1l1lI1II obj, final Vec3d vec3d, final float n, final BlockPos blockPos2, final BlockPos blockPos3, final float n2, final int n3) {
        float max = 0.0f;
        for (final IIIlll111l111 iiIlll111l111 : this.llI1l1IIlIl1l) {
            final float max2 = Math.max(this.I11llIll11III1lI.II1Il11l111II11IIl(vec3d, n, (LivingEntity)iiIlll111l111.lII1111IlI1l1I1lI11ll(), iiIlll111l111.IlI11I1ll1lII1I()), this.I11llIll11III1lI.II1Il11l111II11IIl(vec3d, n, (LivingEntity)iiIlll111l111.lII1111IlI1l1I1lI11ll(), iiIlll111l111.IIIlIllI1IIIl1lIl1()));
            if (max2 >= Math.min(this.II1Il11l111II11IIl(iiIlll111l111), iiIlll111l111.I111II1l11())) {
                max = Math.max(max, max2);
            }
        }
        if (max > 0.0f) {
            list.add(new l1IIl11lI(blockPos.toImmutable(), obj, vec3d, n, (blockPos2 == null) ? null : blockPos2.toImmutable(), (blockPos3 == null) ? null : blockPos3.toImmutable(), n2, max, n3));
        }
        else {
            this.IlI1IlIl1l1llll1IIIIIlll1Il(String.valueOf(obj) + ": \u0434\u0430\u0436\u0435 \u0431\u0435\u0437 \u0443\u043a\u0440\u044b\u0442\u0438\u0439 \u0443\u0440\u043e\u043d \u043d\u0438\u0436\u0435 \u043f\u043e\u0440\u043e\u0433\u0430");
        }
    }
    
    private void IIIIIIl1I1ll() {
        this.lIIlII1I11I1IIllI.clear();
        this.I1lI111lIl1111IIlIIIIII11l11 = 0;
        this.llIl1IlIl111lI1I1I11l1 = null;
    }
    
    private boolean lI1lI1lIll() {
        return AutoTotem.l1ll11lllIlIlll1l11I1II1lll.isEnabled() && AutoTotem.l1ll11lllIlIlll1l11I1II1lll.ll1l1Il1II1II();
    }
    
    private void I111II1I1III1I1l1l() {
        final String i11lIIIlIl1l1II11ll11lll = this.I11lIIIlIl1l1II11ll11lll();
        final String l11llI11Il111ll1llI = (i11lIIIlIl1l1II11ll11lll == null) ? "\u0432 \u0434\u0435\u043b\u0435" : i11lIIIlIl1l1II11ll11lll;
        if (!l11llI11Il111ll1llI.equals(this.l11llI11Il111ll1llI)) {
            this.l11llI11Il111ll1llI = l11llI11Il111ll1llI;
            this.Ill111lllI1lI1l1IIIl1.II1Il11l111II11IIl("ANCHOR", "\u044f\u043a\u043e\u0440\u044f: %s", l11llI11Il111ll1llI);
        }
    }
    
    private void reset() {
        this.I1l1l1111I1ll1IIl1IIlIlI = false;
        this.I1l1lIlII1l1();
        this.Ill11l1Ill1lIlIIII111lIIll.clear();
        this.lII1Il1l1l.clear();
        this.lIIlIIIIll11l11II1II.clear();
        this.lIlIl1llIl1ll11IlI1llIll1II11.clear();
        this.l1ll1111lI1II1lI1Il1lII1I11 = null;
        this.ll11IlII11Ill1I1IllI1Il1 = Integer.MIN_VALUE;
        this.IIlllIII1lIllI11lI1l1l1I1Il11.clear();
        this.llI1I1llllllIIl1IlIlI1.clear();
        this.I111111I11I1llI1Ill1l11l.clear();
        this.l1lIIlI1II11IIlllI1llI1lI111.clear();
        this.Il111lI11l11l11I1.clear();
        this.lllI1I1lllI.clear();
        this.I11lIIllIIlI1l1IIlII1I1lIl.clear();
        this.lIl1lIIIllIl11III1l11III111.clear();
        l1lII1IllIII.I1lIIII1III1lIlIl1l(CrystalAura.class);
        this.I11llIll11III1lI.reset();
        this.Il1IIIIll1Il1I1llIl = null;
        this.I111I1I1IllI1l1III1Ill1lI = null;
        this.ll11111lI1I1111llIll = null;
        this.IlI1Illl111l = null;
        this.I1IIIII11I1II111l1Il11 = null;
        this.Il11llI1III1lI1Il1IlI = null;
        this.lI11II1II11l11lI111ll.clear();
        this.IIl1l111ll1IIIIl1I1lIllI1Il.clear();
        this.II1llll1I1llIlllI = null;
        this.IlII1ll1lI1l1IIlll1lI111.clear();
        this.l1lIIlIllIll111II11I111II.clear();
        this.lII11l11lIIII1I1I1I111I1I1.clear();
        this.lll11l1IlIIIlIlI1l1l.clear();
        this.II1llI1l1l.clear();
        this.lIllII1l1I11l = Integer.MIN_VALUE;
        this.II1I1lII1lI11II1.clear();
        this.lI111lIl1IIl111Il1 = -1;
        this.IlIIIl1IIIlIIl1 = -1;
        this.lI1lIlIlll = -1;
        this.I1IlII1IIllIlIII = -1;
        this.IIIl1IIl11IIll = null;
        this.I1IlIllIl111IIlIIlI = null;
        this.IlIIlI11l11ll1IlIIIlIlI1 = null;
        this.l1l1ll1IIlI11l111l11lI = 0.0f;
        this.II11IIlIll11lIIlI1 = Integer.MIN_VALUE;
        this.l1l1Il11l1lllI1IIlIlI1 = Integer.MIN_VALUE;
        this.llI1Il11lIlIIl11IlIIlIl1 = Integer.MIN_VALUE;
        this.lIIl1lIIl1lI1ll = 0;
        this.lI1l111ll1IlI11IIllI1I = 0;
        this.I1lIlIllIl1I11I1 = 0;
        this.I1lIIIlIlIIIIlII = 0;
        this.ll11l11llI111lIIl111lIIllII = -1;
        this.IIlll1IIII1ll1l11IIIl1 = -1;
        this.lIlI1I1l11111llIlllII1 = -1;
        this.IIlII1lIl1ll1IIIlI = Integer.MIN_VALUE;
        this.llI11ll1II1 = Integer.MIN_VALUE;
        this.l1I1Illll1II1111II11lIII1 = Integer.MIN_VALUE;
        this.llIIlIllIIIIl1II1lllIllIl1lI = false;
        this.IIlIl1ll111l11IlIIll1llIIlll = false;
        this.l1lIIIIllIl1Il11lI1I11l1.clear();
        this.II11I1l1I1I.clear();
        this.ll1l1lI1lII1l.clear();
        this.IlII1II11II11lII1lIIlI1l.clear();
        this.IlllllI1I1llIIl11 = Long.MIN_VALUE;
        this.lIII1I1lI11lI1llI1lI = null;
        this.l1IIII11IIIII11IlIl1I1II = Integer.MIN_VALUE;
        this.lIIIllIlllI1IIllllII1 = 0.0f;
        this.l1II1Ill1111lll = null;
        this.l11111l11l11lI = Integer.MIN_VALUE;
        this.II1l111IlII1lIl.clear();
        this.ll11lII1I11ll1I1 = null;
        this.l11IIlIIlI = null;
        if (CrystalAura.GC.player != null && CrystalAura.GC.isOnThread()) {
            this.Ill111lllI1lI1l1IIIl1.llI1lIII1lIIIl1();
        }
        this.IIIlI1I1lIlI1l1llII.clear();
        this.l11l1l11I1I11.clear();
        this.lI1I1IlIll1lI111I1l = null;
        this.I1II1I1IIl1 = null;
        this.l1lI1lIIIIlIIl = null;
        this.I1l11l111l1I = 0;
        this.IlII11l1IIlI1lII1ll1l1lll1l1l = null;
        this.lllllIIllIl11l1l = -1.0f;
        this.IlIl11Il1II111llIl = Integer.MIN_VALUE;
        this.Il11l11l1llIllIl1I11Il1lIllI = Integer.MIN_VALUE;
        this.lIII1Il1lllIlIIII1I = Integer.MIN_VALUE;
        this.I1111I1ll11lI1lII1I11111 = Integer.MIN_VALUE;
        this.llI1l1ll11I11l1lIIl11I = 0;
        this.ll1IllI1Ill = 0;
        this.II1IlIIIlI = null;
        this.IIlllIllI111lIII1l1 = Integer.MIN_VALUE;
        this.IllIlIlllI1IlII1 = -1;
        this.ll1I1Ill11llIll11IIl1I11lIlI1 = Integer.MIN_VALUE;
        this.I11l1l11ll1IllII11ll1I1 = -1;
        this.Ill11Illll11ll1lI1IIl1 = false;
        this.IlI1lIl111l = 3.0;
        this.lI1l11lIII1 = 6.0;
        this.lII11I1I1lll11I1l.clear();
        this.l1lII1I1I1l1lII.clear();
        this.IlI11lI1I1Il1l1I1llI11l1l.clear();
        this.l1lI1ll1III1II1IIl111.clear();
        this.l1IIIII1l111l11IIllI1Il1 = Integer.MIN_VALUE;
        this.I111IIl1l1l = Vec3d.ZERO;
        this.I1l1llll1lI1lIIIll1lllIII = false;
        this.IIlIIlIII11lIl1lI1 = 0.0;
        this.II1111lIl1ll11I1l1l1llII1ll1l = 0.0;
        this.Il1II11II1lIIII11I1lII1l = 0;
        this.l1l11IIllIlIlIllI = Items.OBSIDIAN;
        this.II11111lII = false;
        this.l11l1II11llII11III1Illll1 = null;
        this.Ill111111l1 = false;
        this.lI11Il11IlI = false;
        this.l11I1lI111IlIIlIlI11 = false;
        this.II1lI1llI1II11I1I1 = false;
        this.IlIII1lIlll1l111111llII1lIlll = null;
        this.IIl11l1Il11Il = Integer.MIN_VALUE;
        this.lIl1I111lII1lI11II1l11Il11ll11 = 100;
        this.l11llI11Il111ll1llI = "";
        this.IIl1IlIIlI1I1I1I1II1II.clear();
        this.IlI11I1Il1l11lI11l = "-";
        this.lIIl1I111I11I1ll111II = Long.MIN_VALUE;
        this.I1I1l1llIll1lIIlI11 = null;
        this.ll1Il111lI1I = null;
        this.IIIIllllllII1l = null;
        this.l11IIl111l1IIIlIIII1lII111 = null;
        this.lII11l11111lI11llI = null;
        this.lI1lI11Illl = null;
        this.Illll11l11ll11111II1II1ll1 = 0;
        this.IlIl11ll1lII11Il1lII11IllI11lI = 0;
        this.Ill11lll1III = 0;
        this.ll1l1IIl1llII1lllIlI111 = null;
        this.l1llIII1ll11IIII1IllI = null;
        this.I11Il1III11IIlIII1Il11.clear();
        this.llll1IIII1ll111l1lI1lIIlI1IlI = null;
        this.IIIlI1ll1Il11ll = -1.0f;
        this.IIlI1ll1l1I1 = null;
        this.lIl1lIllIl1I1IIll1 = null;
        this.lll1I1lI1I1l1lllIl = null;
        this.I11l1IlIll1lllI11l1I11I = null;
        this.l1IIlllI1lllI();
        this.IIIIIIl1I1ll();
        this.l1l1l11ll1IllIlI1l111I();
        this.l1l1II1Il1111I1I11I();
    }
    
    private boolean lIll1IIlI1IIIlI() {
        return !this.Ill11Illll11ll1lI1IIl1 && this.PreRenderTickEvent(this.ll1I1Ill11llIll11IIl1I11lIlI1) < 10;
    }
    
    private lIIIlI1III1 II1Il11l111II11IIl(final Animation ilIlll1llI1I11l11l111I1l1, final Rotation iii1I1III11II11llllIlII, final lIIIlI1III1 liiIlI1III1) {
        List<MojangApi> list = ilIlll1llI1I11l11l111I1l1.lllll1l();
        if (ilIlll1llI1I11l11l111I1l1.I1lIllIIlIl1I1I()) {
            list = list.stream().filter(MojangApi::I1lIllIIlIl1I1I).toList();
        }
        final List<MojangApi> subList = list.subList(0, Math.min(4, list.size()));
        final float iii1II1lIIIIl1 = list.getFirst().III1II1lIIIIl1();
        final float n = (list.size() > 4) ? list.get(4).III1II1lIIIIl1() : 0.0f;
        final boolean l11llllI11l1lI1lIl1 = ilIlll1llI1I11l11l111I1l1.l11llllI11l1lI1lIl1();
        final Box lIl11l1lllI1ll1l = ilIlll1llI1I11l11l111I1l1.lIl11l1lllI1ll1l();
        final Vec3d eyePos = CrystalAura.GC.player.getEyePos();
        final LinkedHashSet set = new LinkedHashSet();
        for (final MojangApi MojangApi : subList) {
            if (MojangApi.Illl1IIIIIl1lIl() == null && (l11llllI11l1lI1lIl1 || !this.lI1IlIl1I11II111l11l(MojangApi.IlIl1II11l1III1IlIIl1l1II()))) {
                set.add(MojangApi.IlIl1II11l1III1IlIIl1l1II().up());
            }
        }
        final Vec3d l1IIIIl1lII1IlIIIll1 = this.l1IIIIl1lII1IlIIIll1(ilIlll1llI1I11l11l111I1l1.lII1Il111I1());
        final BlockPos up = ilIlll1llI1I11l11l111I1l1.lII1Il111I1().up();
        for (final Direction direction : Direction.Type.HORIZONTAL) {
            if (!l11llllI11l1lI1lIl1 && l1IIIIl1lII1IlIIIll1 != null && direction.getOffsetX() * l1IIIIl1lII1IlIIIll1.x + direction.getOffsetZ() * l1IIIIl1lII1IlIIIll1.z > 0.3) {
                continue;
            }
            set.add(ilIlll1llI1I11l11l111I1l1.lII1Il111I1().offset(direction));
            set.add(up.offset(direction));
        }
        BlockPos blockPos = null;
        Rotation iii1I1III11II11llllIlII2 = null;
        float f = iii1II1lIIIIl1;
        float n2 = 0.0f;
        for (final BlockPos blockPos2 : set) {
            if (!this.I1l1llll1llIlIl1II11II(blockPos2) && this.NbtItemFilter(blockPos2)) {
                if (this.I1I1lI111lII1(blockPos2)) {
                    continue;
                }
                final boolean ii1Il11l111II11IIl = this.II1Il11l111II11IIl(blockPos2, eyePos, liiIlI1III1);
                if (ii1Il11l111II11IIl) {
                    if (!l11llllI11l1lI1lIl1) {
                        continue;
                    }
                    if (!ilIlll1llI1I11l11l111I1l1.I1lIllIIlIl1I1I()) {
                        continue;
                    }
                }
                float max = n;
                float n3 = 0.0f;
                for (final MojangApi l11lIlIIll1III2 : subList) {
                    float ii1Il11l111II11IIl2;
                    if (l11lIlIIll1III2.Illl1IIIIIl1lIl() == null && blockPos2.equals((Object)l11lIlIIll1III2.IlIl1II11l1III1IlIIl1l1II().up())) {
                        ii1Il11l111II11IIl2 = ((ilIlll1llI1I11l11l111I1l1.l1llIlII1llI1l1llllll1llII1l1() == Items.OBSIDIAN && CrystalAura.GC.world.isAir(blockPos2.up()) && this.IlIlII1l1lI1I1l1III1llllI1111(blockPos2)) ? this.I11llIll11III1lI.II1Il11l111II11IIl(CloudAvatarApi(blockPos2), 6.0f, (LivingEntity)CrystalAura.GC.player, lIl11l1lllI1ll1l, null, blockPos2) : 0.0f);
                    }
                    else {
                        ii1Il11l111II11IIl2 = this.I11llIll11III1lI.II1Il11l111II11IIl(l11lIlIIll1III2.l1Il1l11lIIII1ll1I(), l11lIlIIll1III2.IIl1l1IIlllII11I1lII111I11lIl1(), (LivingEntity)CrystalAura.GC.player, lIl11l1lllI1ll1l, l11lIlIIll1III2.Illl1IIIIIl1lIl(), blockPos2);
                    }
                    max = Math.max(max, ii1Il11l111II11IIl2);
                    n3 += Math.max(0.0f, l11lIlIIll1III2.III1II1lIIIIl1() - ii1Il11l111II11IIl2);
                }
                final float n4 = iii1II1lIIIIl1 - max + n3 * 0.1f - (ii1Il11l111II11IIl ? 2.5f : 0.0f);
                if (iii1II1lIIIIl1 - max < 0.5f) {
                    continue;
                }
                if (n4 <= n2) {
                    continue;
                }
                final Rotation ii1Il11l111II11IIl3 = this.II1Il11l111II11IIl(I1l11IIlIIIll1l1lI1II.I1llIll1l1lIIl, blockPos2, this.I111IIl1l1l, iii1I1III11II11llllIlII);
                if (ii1Il11l111II11IIl3 == null) {
                    continue;
                }
                n2 = n4;
                f = max;
                blockPos = blockPos2;
                iii1I1III11II11llllIlII2 = ii1Il11l111II11IIl3;
            }
        }
        if (blockPos == null) {
            return null;
        }
        final float n5 = CrystalAura.GC.player.getHealth() + CrystalAura.GC.player.getAbsorptionAmount();
        if (l11llllI11l1lI1lIl1 && f >= n5 - 1.0f && iii1II1lIIIIl1 - f < 3.0f) {
            return null;
        }
        this.l1l11IIllIlIlIllI = ilIlll1llI1I11l11l111I1l1.l1llIlII1llI1l1llllll1llII1l1();
        this.II1llI1l1l.put(blockPos.asLong(), ilIlll1llI1I11l11l111I1l1.l1llIlII1llI1l1llllll1llII1l1());
        if (this.Illl1IllllIllIllII()) {
            this.Ill111lllI1lI1l1IIIl1.II1Il11l111II11IIl(l11llllI11l1lI1lIl1 ? "DEF!" : "DEF", "\u043f\u043b\u0430\u043d %s %s: \u0445\u0443\u0434\u0448\u0438\u0439 \u0443\u0440\u043e\u043d %.1f -> %.1f (\u0441\u043f\u043e\u0442\u043e\u0432 %range)", CaptchaLogger(blockPos), Ill111IlI11l(ilIlll1llI1I11l11l111I1l1.l1llIlII1llI1l1llllll1llII1l1()), iii1II1lIIIIl1, f, list.size());
        }
        return new lIIIlI1III1(I1l11IIlIIIll1l1lI1II.I1llIll1l1lIIl, null, blockPos.toImmutable(), iii1I1III11II11llllIlII2, 0.0f, iii1II1lIIIIl1, n2, l11llllI11l1lI1lIl1, this.I1lI1ll1lII1II1l1Il1IlIll1());
    }
    
    private int I1I1111lIIlIII111IlI1IlII1ll11() {
        return this.Il1II11II1lIIII11I1lII1l + this.lIIIl111II11IlI111111llll1l1I() + 1;
    }
    
    private List<IIIlll111l111> IllI1l1l1(final Vec3d vec3d, final int n) {
        final double n2 = this.lllllll1ll1ll1II11.IlIIl1IIl1IlI1IIl1Il1();
        final ArrayList list = new ArrayList();
        for (final PlayerEntity playerEntity : CrystalAura.GC.world.getPlayers()) {
            if (playerEntity != CrystalAura.GC.player && l1I1IIl111Il1l1l(playerEntity) && !playerEntity.isCreative() && !org.zenith.II1Il11l111II11IIl.l1I1IlllIlI().l1IIIIl1lII1IlIIIll1().l1I1IlllIlI((Entity)playerEntity) && !AntiBot.I1lI1111lII.l1IIl11lI(playerEntity) && l1I1IlllIlI(vec3d, this.lI1IlIl1I11II111l11l(playerEntity)) <= n2 * n2) {
                list.add(playerEntity);
            }
        }
        list.sort(Comparator.comparingDouble(playerEntity3 -> l1I1IlllIlI(vec3d2, this.lI1IlIl1I11II111l11l(playerEntity3))));
        this.I111111I11I1llI1Ill1l11l.keySet().removeIf(p1 -> list3.stream().noneMatch(playerEntity4 -> playerEntity4.getId() == n7));
        final int min = Math.min(12, this.Il1II11II1lIIII11I1lII1l + 1);
        final int n3 = (this.l1llll11I11IlI11l11I1111I.IlIIl1IIl1IlI1IIl1Il1() <= 0.0f) ? 0 : MathHelper.clamp(Math.round(this.l1llll11I11IlI11l11I1111I.IlIIl1IIl1IlI1IIl1Il1()) + this.Il1II11II1lIIII11I1lII1l + min, 0, 12);
        final int id = CrystalAura.GC.player.getId();
        final ArrayList list2 = new ArrayList(Math.min(list.size(), 3));
        for (int i = 0; i < Math.min(list.size(), 3); ++i) {
            final PlayerEntity playerEntity2 = (PlayerEntity)list.get(i);
            final l1IIIIl1lII1IlIIIll1 l1IIIIl1lII1IlIIIll1 = this.I111111I11I1llI1Ill1l11l.computeIfAbsent(playerEntity2.getId(), p0 -> new l1IIIIl1lII1IlIIIll1());
            final Vec3d pos = playerEntity2.getTrackedPosition().getPos();
            final Box li1IlIl1I11II111l11l = this.lI1IlIl1I11II111l11l(playerEntity2);
            I1lIIII1III1lIlIl1l value = this.lI11II1II11l11lI111ll.get(playerEntity2.getId());
            if (value != null && !value.EventEntityHitBox(n)) {
                value = null;
            }
            if (l1IIIIl1lII1IlIIIll1.II1Il11l111II11IIl(playerEntity2, pos, li1IlIl1I11II111l11l, n, this.Il11llI1III1lI1Il1IlI, this.I11llIll11III1lI, value, id, this.lIIIl111II11IlI111111llll1l1I()) && value != null) {
                this.lI11II1II11l11lI111ll.remove(playerEntity2.getId(), value);
            }
            if (l1IIIIl1lII1IlIIIll1.lI11lIlII1II1Il11ll111l1l1111 > 0.0f && this.Illl1IllllIllIllII()) {
                final l1Il1l1l11l ill111lllI1lI1l1IIIl1 = this.Ill111lllI1lI1l1IIIl1;
                ill111lllI1lI1l1IIIl1.lll1ll1ll1lI11Il += l1IIIIl1lII1IlIIIll1.lI11lIlII1II1Il11ll111l1l1111;
                this.Ill111lllI1lI1l1IIIl1.II1Il11l111II11IIl("THP", "%s hp -%.1f -> %.1f", I1I1lI111lII1((Entity)playerEntity2), l1IIIIl1lII1IlIIIll1.lI11lIlII1II1Il11ll111l1l1111, IIIlll111l111(playerEntity2));
            }
            final Vec3d lIlI1Il11 = l1IIIIl1lII1IlIIIll1.lIlI1Il11();
            final boolean onGround = playerEntity2.isOnGround();
            Box box = null;
            Box[] ii1Il11l111II11IIl = null;
            int n4 = 0;
            int n5 = 0;
            if (this.lIIIII1III1IIlII1lI111lIIll.isEnabled() && l1IIIIl1lII1IlIIIll1.IlI11I1Il11(n)) {
                n4 = n - l1IIIIl1lII1IlIIIll1.IIIIlll1lIllllII1 - l1IIIIl1lII1IlIIIll1.l1I1lI1l1I1lIl1II1IlIl;
                n5 = n4 + this.Il1II11II1lIIII11I1lII1l + 1;
                ii1Il11l111II11IIl = this.II1Il11l111II11IIl(playerEntity2, l1IIIIl1lII1IlIIIll1.I11Il1l1I1l, l1IIIIl1lII1IlIIIll1.IlIIlIII11Il, Math.max(n5, 0) + 12);
                final int n6 = n4 - this.Il1II11II1lIIII11I1lII1l;
                if (n6 >= 1 && n6 < ii1Il11l111II11IIl.length) {
                    final Box box2 = ii1Il11l111II11IIl[n6];
                    final Vec3d center = li1IlIl1I11II111l11l.getCenter();
                    if (Math.abs(li1IlIl1I11II111l11l.minY - box2.minY) > 0.45 || center.subtract(box2.getCenter()).horizontalLengthSquared() > 0.64) {
                        l1IIIIl1lII1IlIIIll1.I11Il1l1I1l = null;
                        ii1Il11l111II11IIl = null;
                        if (this.Illl1IllllIllIllII()) {
                            this.Ill111lllI1lI1l1IIIl1.II1Il11l111II11IIl("KNOCK", "%s: \u043f\u043e\u0434\u043b\u0451\u0442 \u043d\u0435 \u043f\u043e\u0434\u0442\u0432\u0435\u0440\u0434\u0438\u043b\u0441\u044f (\u0436\u0434\u0430\u043b\u0438 y+%.2f, \u0432\u0438\u0434\u0438\u043c y+%.2f) \u2014 \u043f\u0440\u043e\u0433\u043d\u043e\u0437 \u0441\u0431\u0440\u043e\u0448\u0435\u043d", I1I1lI111lII1((Entity)playerEntity2), box2.minY - l1IIIIl1lII1IlIIIll1.Ill1lI11II111llI1, li1IlIl1I11II111l11l.minY - l1IIIIl1lII1IlIIIll1.Ill1lI11II111llI1);
                        }
                    }
                }
            }
            Box box3;
            Box box5;
            Box box4;
            if (ii1Il11l111II11IIl != null) {
                box3 = ii1Il11l111II11IIl[MathHelper.clamp(n4, 0, ii1Il11l111II11IIl.length - 1)];
                box4 = (box5 = ii1Il11l111II11IIl[MathHelper.clamp(n5, 0, ii1Il11l111II11IIl.length - 1)]);
                for (int j = Math.max(n5, 0); j < ii1Il11l111II11IIl.length; ++j) {
                    if (ii1Il11l111II11IIl[j].minY > box5.minY) {
                        box5 = ii1Il11l111II11IIl[j];
                    }
                }
                if (n4 >= 0 && n4 + 2 < ii1Il11l111II11IIl.length && ii1Il11l111II11IIl[n4 + 2].minY > box3.minY + 0.1) {
                    box = ii1Il11l111II11IIl[n4 + 2];
                }
            }
            else {
                box3 = (playerEntity2.isGliding() ? li1IlIl1I11II111l11l.offset(lIlI1Il11.multiply((double)min)) : this.II1Il11l111II11IIl(playerEntity2, li1IlIl1I11II111l11l, lIlI1Il11, onGround, min));
                box4 = (playerEntity2.isGliding() ? li1IlIl1I11II111l11l.offset(lIlI1Il11.multiply((double)n3)) : this.II1Il11l111II11IIl(playerEntity2, li1IlIl1I11II111l11l, lIlI1Il11, onGround, n3));
                box5 = ((onGround && this.Ill111IlI11l(li1IlIl1I11II111l11l)) ? box3 : (onGround ? this.II1Il11l111II11IIl(playerEntity2, box3, new Vec3d(lIlI1Il11.x, 0.42, lIlI1Il11.z), false, 6) : this.II1Il11l111II11IIl(playerEntity2, box3, lIlI1Il11)));
            }
            list2.add((Object)new IIIlll111l111(playerEntity2, pos, box3, box4, box5, IIIlll111l111(playerEntity2), lIll1Il1lll111l11l1I1llllI(playerEntity2), this.l1IIIIl1lII1IlIIIll1(playerEntity2), playerEntity2.timeUntilRegen, l1IIIIl1lII1IlIIIll1.l1lII1Il11l1111, box, (l1IIIIl1lII1IlIIIll1.I11I1lIlII11 == Integer.MIN_VALUE) ? Integer.MAX_VALUE : (n - l1IIIIl1lII1IlIIIll1.I11I1lIlII11), l1IIIIl1lII1IlIIIll1.lIIlI1l11l1I < 1.0f, ii1Il11l111II11IIl, n4, l1IIIIl1lII1IlIIIll1.lIIlI1l11l1I));
        }
        this.lI11II1II11l11lI111ll.entrySet().removeIf(entry -> !this.I111111I11I1llI1Ill1l11l.containsKey(entry.getKey()) || !entry.getValue().EventEntityHitBox(n8));
        return (List<IIIlll111l111>)list2;
    }
    
    private int l1I1IlllIlI(final BlockPos blockPos, final BlockState blockState) {
        if (this.I1l1llll1llIlIl1II11II(blockPos) || !CrystalAura.GC.world.getFluidState(blockPos).isEmpty() || blockState.isOf(Blocks.RESPAWN_ANCHOR)) {
            return -1;
        }
        final float hardness = blockState.getHardness((BlockView)CrystalAura.GC.world, blockPos);
        if (hardness < 0.0f) {
            return -1;
        }
        if (hardness == 0.0f) {
            return 1;
        }
        final int illI1l1l1 = this.IllI1l1l1(blockPos, blockState);
        final float ii1Il11l111II11IIl = this.II1Il11l111II11IIl(blockPos, blockState, (illI1l1l1 == -1) ? CrystalAura.GC.player.getMainHandStack() : CrystalAura.GC.player.getInventory().getStack(illI1l1l1));
        if (ii1Il11l111II11IIl <= 0.0f) {
            return -1;
        }
        final int n = (ii1Il11l111II11IIl >= 1.0f) ? 1 : ((int)Math.ceil(1.0f / ii1Il11l111II11IIl));
        return (n <= this.ll1I1llI11Ill1lI.IlIIl1IIl1IlI1IIl1Il1() * 20.0f) ? n : -1;
    }
    
    private void Il1II11111lIl1l1lllllllI11I(final int l1lIIIIll1) {
        if (CrystalAura.GC.player == null || this.lIlI1I1l11111llIlllII1 != -1) {
            return;
        }
        final int selectedSlot = CrystalAura.GC.player.getInventory().getSelectedSlot();
        final Item item = CrystalAura.GC.player.getMainHandStack().getItem();
        if (selectedSlot != this.lIIl11l1lIl1 || item != this.Illll11Il1lllII || this.l1lIIIIll1 == Integer.MIN_VALUE || l1lIIIIll1 < this.l1lIIIIll1) {
            this.lIIl11l1lIl1 = selectedSlot;
            this.Illll11Il1lllII = item;
            this.l1lIIIIll1 = l1lIIIIll1;
        }
    }
    
    private static boolean lIIl11l111lIIl1ll(final Rotation iii1I1III11II11llllIlII, final Rotation iii1I1III11II11llllIlII2) {
        return iii1I1III11II11llllIlII != null && iii1I1III11II11llllIlII2 != null && Math.abs(MathHelper.wrapDegrees(iii1I1III11II11llllIlII.I1lIlI1lI11I1lIIII() - iii1I1III11II11llllIlII2.I1lIlI1lI11I1lIIII())) < 0.001f && Math.abs(iii1I1III11II11llllIlII.lIl11l1I1lllI1I1l() - iii1I1III11II11llllIlII2.lIl11l1I1lllI1I1l()) < 0.001f;
    }
    
    private static boolean IllI1l1l1(final BlockState blockState) {
        return blockState.isAir() || blockState.getBlock() instanceof FluidBlock;
    }
    
    private float lIllll1l1II1Il1Il(final float n) {
        ItemStack itemStack = CrystalAura.GC.player.getMainHandStack();
        if (!this.I1lIlIllIl1I11I1()) {
            final int ill1I1I111IIlI = this.Ill1I1I111IIlI();
            if (ill1I1I111IIlI != -1) {
                itemStack = CrystalAura.GC.player.getInventory().getStack(ill1I1I111IIlI);
            }
        }
        final double n2 = this.Illl11llI1I1Il1l() + II1Il11I11lIlII1I1l11lIlIIl1l(itemStack);
        this.ll1l111I1l111Ill1IIllIl111l11I();
        final int n3 = (this.I11l1IlIll1lllI11l1I11I == null) ? 0 : EnchantmentHelper.getLevel((RegistryEntry)this.I11l1IlIll1lllI11l1I11I, itemStack);
        double n4 = n2 * (0.2 + n * n * 0.8);
        if (n > 0.9f && CrystalAura.GC.player.fallDistance > 0.0 && !CrystalAura.GC.player.isOnGround() && !CrystalAura.GC.player.isClimbing() && !CrystalAura.GC.player.isTouchingWater() && !CrystalAura.GC.player.isSprinting()) {
            n4 *= 1.5;
        }
        return (float)Math.max(0.0, n4 + ((n3 > 0) ? (0.5 * n3 + 0.5) : 0.0) * n);
    }
    
    private boolean II1Il11l111II11IIl(final lIIIlI1III1 liiIlI1III1, final BlockHitResult blockHitResult) {
        final BlockPos pos = liiIlI1III1.pos();
        final BlockState blockState = CrystalAura.GC.world.getBlockState(pos);
        if (blockState.isIn(BlockTags.FIRE)) {
            if (!this.llIl1I11l11Il1lI()) {
                this.lII11l11111lI11llI = "\u043a\u0443\u043b\u0434\u0430\u0443\u043d \u043f\u043e\u0441\u043b\u0435 \u0434\u043e\u043a\u043e\u043f\u0430\u043d\u043d\u043e\u0433\u043e \u0431\u043b\u043e\u043a\u0430 (Grim FastBreak)";
                return false;
            }
            if (CrystalAura.GC.interactionManager.isBreakingBlock()) {
                CrystalAura.GC.interactionManager.cancelBlockBreaking();
            }
            this.I1111I1ll11lI1lII1I11111 = Integer.MIN_VALUE;
            this.l1l1ll1IIlI11l111l11lI = 0.0f;
            CrystalAura.GC.interactionManager.attackBlock(pos, blockHitResult.getSide());
            CrystalAura.GC.player.swingHand(Hand.MAIN_HAND);
            ++this.lIIl1lIIl1lI1ll;
            return true;
        }
        else {
            if (IllI1l1l1(blockState)) {
                return false;
            }
            if ((!pos.equals((Object)this.IlIIlI11l11ll1IlIIIlIlI1) || !CrystalAura.GC.interactionManager.isBreakingBlock()) && !this.llIl1I11l11Il1lI()) {
                this.lII11l11111lI11llI = "\u043a\u0443\u043b\u0434\u0430\u0443\u043d \u043f\u043e\u0441\u043b\u0435 \u0434\u043e\u043a\u043e\u043f\u0430\u043d\u043d\u043e\u0433\u043e \u0431\u043b\u043e\u043a\u0430 (Grim FastBreak)";
                return false;
            }
            final int illI1l1l1 = this.IllI1l1l1(pos, blockState);
            if (!pos.equals((Object)this.IlIIlI11l11ll1IlIIIlIlI1)) {
                this.I1lIIl11IIl1II1I1lI1l1ll();
            }
            if (illI1l1l1 != -1 && !this.IlllI1llllII1II111IlI(illI1l1l1)) {
                this.lII11l11111lI11llI = "\u043a\u0438\u0440\u043a\u0443 \u0432 \u0440\u0443\u043a\u0443 \u0441\u0435\u0439\u0447\u0430\u0441 \u043d\u0435\u043b\u044c\u0437\u044f (\u0440\u0435\u0436\u0438\u043c \u0441\u0432\u0430\u043f\u0430 / \u0438\u0433\u0440\u043e\u043a \u0441\u0430\u043c \u0441\u043c\u0435\u043d\u0438\u043b \u0441\u043b\u043e\u0442)";
                return false;
            }
            if (!pos.equals((Object)this.IlIIlI11l11ll1IlIIIlIlI1)) {
                this.IlIIlI11l11ll1IlIIIlIlI1 = pos.toImmutable();
                if (this.Illl1IllllIllIllII()) {
                    this.Ill111lllI1lI1l1IIIl1.II1Il11l111II11IIl("DIG", "\u043a\u043e\u043f\u0430\u0435\u043c %s (%s) \u0440\u0430\u0434\u0438 \u0443\u0440\u043e\u043d\u0430 %.1f \u043f\u043e %s, \u0434\u043e \u0431\u043b\u043e\u043a\u0430 %.2f \u0431", CaptchaLogger(pos), Ill111IlI11l(blockState.getBlock().asItem()), liiIlI1III1.III1II1lIIIIl1(), I1I1lI111lII1((Entity)liiIlI1III1.I1II1II1III11Il1()), Math.sqrt(l1I1IlllIlI(CrystalAura.GC.player.getEyePos(), new Box(pos))));
                }
            }
            this.l1IIII11IIIII11IlIl1I1II = CrystalAura.GC.player.age;
            if (!CrystalAura.GC.interactionManager.isBreakingBlock() || this.I1111I1ll11lI1lII1I11111 == Integer.MIN_VALUE) {
                this.I1111I1ll11lI1lII1I11111 = CrystalAura.GC.player.age;
            }
            if (CrystalAura.GC.interactionManager.updateBlockBreakingProgress(pos, blockHitResult.getSide())) {
                CrystalAura.GC.player.swingHand(Hand.MAIN_HAND);
            }
            if (CrystalAura.GC.interactionManager.isBreakingBlock() && CrystalAura.GC.interactionManager.currentBreakingProgress < 1.0f && this.IIIlll111l111(pos) >= 1.0f && this.SkullItemFilter(pos)) {
                final Direction side = blockHitResult.getSide();
                final float currentBreakingProgress = CrystalAura.GC.interactionManager.currentBreakingProgress;
                final int n = CrystalAura.GC.player.age - this.I1111I1ll11lI1lII1I11111;
                CrystalAura.GC.interactionManager.sendSequencedPacket(CrystalAura.GC.world, n -> {
                    CrystalAura.GC.interactionManager.breakBlock(pos);
                    return (Packet)new PlayerActionC2SPacket(PlayerActionC2SPacket.Action.STOP_DESTROY_BLOCK, pos, side, n);
                });
                CrystalAura.GC.interactionManager.breakingBlock = false;
                CrystalAura.GC.interactionManager.currentBreakingProgress = 0.0f;
                CrystalAura.GC.world.setBlockBreakingInfo(CrystalAura.GC.player.getId(), pos, -1);
                if (this.Illl1IllllIllIllII()) {
                    this.Ill111lllI1lI1l1IIIl1.II1Il11l111II11IIl("DIG", "%s \u0434\u043e\u043a\u043e\u043f\u0430\u043d \u043f\u043e \u0441\u0435\u0440\u0432\u0435\u0440\u043d\u043e\u043c\u0443 \u0432\u0440\u0435\u043c\u0435\u043d\u0438: %range \u0442 (\u043a\u043b\u0438\u0435\u043d\u0442 \u043d\u0430\u0441\u0447\u0438\u0442\u0430\u043b \u0431\u044b %.0f%%)", CaptchaLogger(pos), n + 1, Math.min(100.0f, currentBreakingProgress * 100.0f));
                }
                this.I1111I1ll11lI1lII1I11111 = Integer.MIN_VALUE;
            }
            this.l1l1ll1IIlI11l111l11lI = (CrystalAura.GC.interactionManager.isBreakingBlock() ? this.IIIlll111l111(pos) : 0.0f);
            ++this.lIIl1lIIl1lI1ll;
            return true;
        }
    }
    
    private boolean Illlll11I1I() {
        if (this.lIlI1I11II11II1lI11l1llIIl1l != CrystalAura.GC.player.age) {
            this.lIlI1I11II11II1lI11l1llIIl1l = CrystalAura.GC.player.age;
            this.Illl1IlIlIlllI1llI = 0;
        }
        return this.Illl1IlIlIlllI1llI < Math.min(2, this.IIIl111II11l1IllI1Il1lIIl1l1lI.Illll1Illl1lll111II1lIIl());
    }
    
    @EventTarget
    public void IllI1l1l1(final ll1I1II1Il ll1I1II1Il) {
        final Entity lii111IlIl1l1l = ll1I1II1Il.lII111IlIl1l1l();
        if (lii111IlIl1l1l instanceof final EndCrystalEntity endCrystalEntity) {
            if (!this.IIlIl1ll111l11IlIIll1llIIlll && !IllIlII1l1IIII11lllll1III1.lIIllII1ll() && CrystalAura.GC.interactionManager != null) {
                final BlockPos down = endCrystalEntity.getBlockPos().down();
                final boolean b = this.Ill11l1Ill1lIlIIII111lIIll.remove(down.asLong()) != null;
                this.lII1IIllI111I1III1Ill1I.remove(down.asLong());
                this.lIlIlII1lI1I1I1l1Il1I1Il1l1.values().remove(down.asLong());
                this.ll1I1lllI1111111.remove(down.asLong());
                if (b) {
                    this.lII11l11lIIII1I1I1I111I1I1.add(endCrystalEntity.getId());
                    this.II1Il11l111II11IIl(down, true, true, CrystalAura.GC.player.age);
                }
                if (b) {
                    this.lIl1lIIIllIl11III1l11III111.ll1IlIIl1l1lI11lI111l(IllI1l1l1(down, 0));
                    if (this.I1lIIlI11l11III1IIIllIIIIIlII.isEnabled()) {
                        this.Il111lI11l11l11I1.add(new I1I1lI111lII1(down.toImmutable(), System.currentTimeMillis(), false));
                    }
                }
                if (this.Illl1IllllIllIllII() && endCrystalEntity.getEntityPos().isInRange((Position)CrystalAura.GC.player.getEntityPos(), 12.0)) {
                    final float ii1Il11l111II11IIl = this.I11llIll11III1lI.II1Il11l111II11IIl(endCrystalEntity.getEntityPos(), 6.0f, (LivingEntity)CrystalAura.GC.player, CrystalAura.GC.player.getBoundingBox(), null, null);
                    if (!b) {
                        final l1Il1l1l11l ill111lllI1lI1l1IIIl1 = this.Ill111lllI1lI1l1IIIl1;
                        ++ill111lllI1lI1l1IIIl1.ll11lIl1llI1I1l;
                    }
                    this.Ill111lllI1lI1l1IIIl1.II1Il11l111II11IIl(b ? "SPAWN" : "ENEMY", "%s \u043a\u0440\u0438\u0441\u0442\u0430\u043b\u043b #%range \u043d\u0430 %s, \u0434\u043e \u043d\u0430\u0441 %.1f \u0431, \u0443\u0440\u043e\u043d \u043f\u043e \u043d\u0430\u043c %.1f", b ? "\u043d\u0430\u0448" : "\u0447\u0443\u0436\u043e\u0439", endCrystalEntity.getId(), CaptchaLogger(down), endCrystalEntity.getEntityPos().distanceTo(CrystalAura.GC.player.getEntityPos()), ii1Il11l111II11IIl);
                }
                if (!b && endCrystalEntity.getEntityPos().isInRange((Position)CrystalAura.GC.player.getEntityPos(), 12.0)) {
                    this.lIllII1l1I11l = CrystalAura.GC.player.age;
                    this.lIlIl1llIl1ll11IlI1llIll1II11.put(down.asLong(), CrystalAura.GC.player.age);
                }
                if (down.asLong() == this.IlllllI1I1llIIl11) {
                    this.IlllllI1I1llIIl11 = Long.MIN_VALUE;
                }
                if (!this.IIIl111II11l1IllI1Il1lIIl1l1lI.llI1IllI1l1IIl1I111I() || this.llI1l1IIlIl1l.isEmpty() || this.lI1lI1lIll() || !this.l11Illl1II() || !this.Ill1ll1l11l111() || !this.Illlll11I1I()) {
                    return;
                }
                if (this.ll11I111lI1l() && (!this.II1lI1llI1II11I1I1 || this.ll1Ill1lIIl1ll1.isEnabled())) {
                    return;
                }
                final int age = CrystalAura.GC.player.age;
                final Vec3d eyePos = CrystalAura.GC.player.getEyePos();
                final Rotation ilI1l11I1I11IlI1I = this.IlI1l11I1I11IlI1I();
                if (this.l1I1IlllIlI(eyePos, ilI1l11I1I11IlI1I, endCrystalEntity) == null) {
                    return;
                }
                final l11II1IIl1IIlIll1IIl ii1Il11l111II11IIl2 = this.II1Il11l111II11IIl(endCrystalEntity.getEntityPos(), 6.0f, null, null, true);
                if (ii1Il11l111II11IIl2 == null || !ii1Il11l111II11IIl2.I1l1I111Il1l1111IIl1Il() || !this.lIllllII11IIIll11I(ii1Il11l111II11IIl2.lIIlIlIII1ll11()) || this.II1Il11l111II11IIl(ii1Il11l111II11IIl2, endCrystalEntity.getEntityPos())) {
                    return;
                }
                this.IIlIl1ll111l11IlIIll1llIIlll = true;
                this.I1l1llll1lI1lIIIll1lllIII = (this.ll1lIll1II1I11l1lI() || (AutoTotem.l1ll11lllIlIlll1l11I1II1lll.isEnabled() && AutoTotem.l1ll11lllIlIlll1l11I1II1lll.lllIIl11lI11lIllI1IllI11l()));
                try {
                    if (!this.II1Il11l111II11IIl(endCrystalEntity, age)) {
                        if (this.Illl1IllllIllIllII()) {
                            this.Ill111lllI1lI1l1IIIl1.II1Il11l111II11IIl("MISS", "\u043c\u0433\u043d\u043e\u0432\u0435\u043d\u043d\u044b\u0439 \u0443\u0434\u0430\u0440 \u043f\u043e \u0441\u043f\u0430\u0432\u043d\u0443 #%range \u043d\u0435 \u0441\u0434\u0435\u043b\u0430\u043b\u0438: %s", endCrystalEntity.getId(), (this.I1I111llII1IIlll11I == null) ? "\u043d\u0435\u0438\u0437\u0432\u0435\u0441\u0442\u043d\u043e" : this.I1I111llII1IIlll11I);
                        }
                        return;
                    }
                    ++this.Illl1IlIlIlllI1llI;
                    if (this.Illl1IllllIllIllII()) {
                        final l1Il1l1l11l ill111lllI1lI1l1IIIl2 = this.Ill111lllI1lI1l1IIIl1;
                        ++ill111lllI1lI1l1IIIl2.I1I11I1Il1IlllIII1l;
                        this.Ill111lllI1lI1l1IIIl1.II1Il11l111II11IIl("BREAK", "\u043c\u0433\u043d\u043e\u0432\u0435\u043d\u043d\u043e \u043f\u043e \u0441\u043f\u0430\u0432\u043d\u0443 #%range: \u0443\u0440\u043e\u043d %.1f \u043f\u043e %s, \u043f\u043e \u043d\u0430\u043c %.1f, \u0434\u043e \u043a\u0440\u0438\u0441\u0442\u0430\u043b\u043b\u0430 %.2f \u0431", endCrystalEntity.getId(), ii1Il11l111II11IIl2.III1II1lIIIIl1(), I1I1lI111lII1((Entity)ii1Il11l111II11IIl2.I1II1II1III11Il1()), ii1Il11l111II11IIl2.lIIlIlIII1ll11(), Math.sqrt(l1I1IlllIlI(eyePos, endCrystalEntity.getBoundingBox())));
                    }
                    if (!this.IIIl111II11l1IllI1Il1lIIl1l1lI.II1IIllIlIl1IlIll() || !this.Il1I11IllIlIll() || !this.Illlll11I1I() || this.I1l1llll1llIlIl1II11II(down) || this.l1I1IlllIlI(down, this.l1l1Il11l1lllI1IIlIlI1) || !lIIl11l111lIIl1ll(CrystalAura.GC.world.getBlockState(down)) || !this.l1I1IlllIlI(down, (Entity)endCrystalEntity) || (this.IIIl111II11l1IllI1Il1lIIl1l1lI.l1IlI11IIIlIlIll1I1IllII() && lIIl11l111lIIl1ll(ilI1l11I1I11IlI1I, this.I1IIIII11I1II111l1Il11))) {
                        return;
                    }
                    final l11II1IIl1IIlIll1IIl ii1Il11l111II11IIl3 = this.II1Il11l111II11IIl(CloudAvatarApi(down), 6.0f, null, null, false);
                    if (ii1Il11l111II11IIl3 == null || !ii1Il11l111II11IIl3.I1l1I111Il1l1111IIl1Il()) {
                        return;
                    }
                    final lIIIlI1III1 liiIlI1III1 = new lIIIlI1III1(I1l11IIlIIIll1l1lI1II.Il11l1lI, null, down.toImmutable(), ilI1l11I1I11IlI1I, ii1Il11l111II11IIl3.III1II1lIIIIl1(), ii1Il11l111II11IIl3.lIIlIlIII1ll11(), ii1Il11l111II11IIl3.value(), true, ii1Il11l111II11IIl3.I1II1II1III11Il1());
                    final BlockHitResult ii1Il11l111II11IIl4 = this.II1Il11l111II11IIl(liiIlI1III1, eyePos, ilI1l11I1I11IlI1I);
                    if (ii1Il11l111II11IIl4 != null && this.II1Il11l111II11IIl(liiIlI1III1, ii1Il11l111II11IIl4, ilI1l11I1I11IlI1I, age)) {
                        ++this.Illl1IlIlIlllI1llI;
                    }
                }
                finally {
                    this.lIlI1l1IlIl1IIII();
                    this.I1l1llll1lI1lIIIll1lllIII = false;
                    this.IIlIl1ll111l11IlIIll1llIIlll = false;
                }
            }
        }
    }
    
    private lIIIlI1III1 l11IllI1I11(final Rotation iii1I1III11II11llllIlII) {
        if (this.II1IlIIIlI == null) {
            return null;
        }
        final BlockPos blockPos = CrystalAura.GC.player.getBlockPos();
        final boolean b = blockPos.getX() != this.II1IlIIIlI.getX() || blockPos.getZ() != this.II1IlIIIlI.getZ() || Math.abs(blockPos.getY() - this.II1IlIIIlI.getY()) > 1;
        if (CrystalAura.GC.player.age > this.IIlllIllI111lIII1l1 || b || !this.IllI1l1l1(itemStack -> itemStack.isOf(Items.OBSIDIAN))) {
            if (this.Illl1IllllIllIllII()) {
                this.Ill111lllI1lI1l1IIIl1.II1Il11l111II11IIl("SURROUND", "\u0437\u0430\u0441\u0442\u0440\u043e\u0439\u043a\u0430 %s: %s", CaptchaLogger(this.II1IlIIIlI), (CrystalAura.GC.player.age > this.IIlllIllI111lIII1l1) ? "\u0432\u0440\u0435\u043c\u044f \u0432\u044b\u0448\u043b\u043e" : (b ? "\u0443\u0448\u043b\u0438 \u0438\u0437 \u043a\u043b\u0435\u0442\u043a\u0438" : "\u043e\u0431\u0441\u0438\u0434\u0438\u0430\u043d\u0430 \u043d\u0435\u0442"));
            }
            this.II1IlIIIlI = null;
            return null;
        }
        boolean b2 = false;
        for (final BlockPos blockPos2 : this.IIIIIIIl1IlII111Il1llII1l()) {
            if (!CrystalAura.GC.world.getBlockState(blockPos2).isReplaceable()) {
                continue;
            }
            b2 = true;
            if (this.lII1Il1l1l.containsKey(blockPos2.asLong())) {
                continue;
            }
            if (new Box(blockPos2).intersects(CrystalAura.GC.player.getBoundingBox().stretch(CrystalAura.GC.player.getVelocity().multiply(2.0)))) {
                continue;
            }
            BlockPos blockPos3 = blockPos2;
            if (!this.NbtItemFilter(blockPos2)) {
                if (!this.llI1l1IIlIl1l.isEmpty() && this.Il1IIIIll1Il1I1llIl == null) {
                    this.II1Il11l111II11IIl(blockPos2, iii1I1III11II11llllIlII);
                }
                final BlockPos down = blockPos2.down();
                if (!CrystalAura.GC.world.getBlockState(down).isReplaceable()) {
                    continue;
                }
                if (!this.NbtItemFilter(down)) {
                    continue;
                }
                blockPos3 = down;
            }
            final Rotation ii1Il11l111II11IIl = this.II1Il11l111II11IIl(I1l11IIlIIIll1l1lI1II.I1llIll1l1lIIl, blockPos3, this.I111IIl1l1l, iii1I1III11II11llllIlII);
            if (ii1Il11l111II11IIl == null) {
                continue;
            }
            this.II1llI1l1l.put(blockPos3.asLong(), Items.OBSIDIAN);
            return new lIIIlI1III1(I1l11IIlIIIll1l1lI1II.I1llIll1l1lIIl, null, blockPos3.toImmutable(), ii1Il11l111II11IIl, 0.0f, 0.0f, 200.0f, true, this.I1lI1ll1lII1II1l1Il1IlIll1());
        }
        if (!b2) {
            if (this.Illl1IllllIllIllII()) {
                this.Ill111lllI1lI1l1IIIl1.II1Il11l111II11IIl("SURROUND", "\u0437\u0430\u0441\u0442\u0440\u043e\u0438\u043b\u0438\u0441\u044c: %s \u0437\u0430\u043a\u0440\u044b\u0442 \u0441\u043e \u0432\u0441\u0435\u0445 \u0441\u0442\u043e\u0440\u043e\u043d", CaptchaLogger(this.II1IlIIIlI));
            }
            this.II1IlIIIlI = null;
        }
        return null;
    }
    
    private int l1IlI1lll(final int n) {
        if (CrystalAura.GC.player.getInventory().getSelectedSlot() != this.lIIl11l1lIl1 || CrystalAura.GC.player.getMainHandStack().getItem() != this.Illll11Il1lllII) {
            return 0;
        }
        return n - this.l1lIIIIll1;
    }
    
    @EventTarget
    public void II1Il11l111II11IIl(final lIlII1lIlIllI1lIIl1IIIIll1l lIlII1lIlIllI1lIIl1IIIIll1l) {
        if (CrystalAura.GC.player == null || CrystalAura.GC.world == null || CrystalAura.GC.player.isDead()) {
            return;
        }
        final Vec3d lIlI1I1IlI1 = lIlII1lIlIllI1lIIl1IIIIll1l.lIlI1I1IlI1();
        final float ilIll1l111II1I = lIlII1lIlIllI1lIIl1IIIIll1l.IlIll1l111II1I();
        if (this.lllIlII1lIIIIII1.isEnabled()) {
            final int age = CrystalAura.GC.player.age;
            final double n = ilIll1l111II1I * 2.0;
            for (final EndCrystalEntity endCrystalEntity : CrystalAura.GC.world.getEntitiesByClass((Class)EndCrystalEntity.class, new Box(lIlI1I1IlI1, lIlI1I1IlI1).expand(n), endCrystalEntity2 -> endCrystalEntity2.isAlive() && !this.llI1I1llllllIIl1IlIlI1.containsKey(endCrystalEntity2.getId()))) {
                if (endCrystalEntity.getEntityPos().distanceTo(lIlI1I1IlI1) <= n - 0.5) {
                    this.llI1I1llllllIIl1IlIlI1.put(endCrystalEntity.getId(), age + this.l1ll1lIl1llllll1());
                    this.II1lIllIlll1lIlIII11l1II.add(endCrystalEntity.getId());
                }
            }
        }
        this.II11I1l1I1I.add(new IllI1l1l1(lIlI1I1IlI1, ilIll1l111II1I));
    }
    
    private static int __aetherealVaultGate() {
        return 23070;
    }
    
    private static boolean lIIl11l111lIIl1ll(final I1l11IIlIIIll1l1lI1II i1l11IIlIIIll1l1lI1II) {
        return i1l11IIlIIIll1l1lI1II == I1l11IIlIIIll1l1lI1II.llIlIIllIlll1l1lll1l1I1l || i1l11IIlIIIll1l1lI1II == I1l11IIlIIIll1l1lI1II.IlII111lIIIll1Il1lIlll || i1l11IIlIIIll1l1lI1II == I1l11IIlIIIll1l1lI1II.I1llll1l1lI11I1ll;
    }
    
    private boolean Illl1IllllIllIllII() {
        return this.l1lI1I1llI.isEnabled() && this.Ill111lllI1lI1l1IIIl1.active();
    }
    
    private void II1Il11l111II11IIl(final List<MojangApi> list, final Box box, final BlockPos blockPos, final boolean b) {
        if (!lIIIllIIIlIl1l1I1111lI1II11.II1Il11l111II11IIl((World)CrystalAura.GC.world)) {
            return;
        }
        final BlockPos.Mutable mutable = new BlockPos.Mutable();
        for (int i = -5; i <= 5; ++i) {
            for (int j = -5; j <= 5; ++j) {
                final boolean b2 = Math.abs(i) <= 3 && Math.abs(j) <= 3;
                for (int k = -2; k <= 3; ++k) {
                    mutable.set(blockPos.getX() + i, blockPos.getY() + k, blockPos.getZ() + j);
                    final BlockState blockState = CrystalAura.GC.world.getBlockState((BlockPos)mutable);
                    final boolean of = blockState.isOf(Blocks.RESPAWN_ANCHOR);
                    final boolean b3 = !of && b && b2 && k >= -1 && k <= 2;
                    if (of || b3) {
                        if (!box.intersects(new Box((BlockPos)mutable))) {
                            boolean b4;
                            if (of) {
                                final boolean containsKey = this.l1lIIlIllIll111II11I111II.containsKey(mutable.asLong());
                                final int intValue = (int)blockState.get((Property)RespawnAnchorBlock.CHARGES);
                                if (containsKey) {
                                    if (intValue == 0 && !b) {
                                        continue;
                                    }
                                    if (!this.IlIlII1l1lI1I1l1III1llllI1111((BlockPos)mutable)) {
                                        continue;
                                    }
                                }
                                b4 = (!containsKey || intValue > 0);
                            }
                            else {
                                if (!l1lll11l1l(blockState) || !this.l11IllI1I11((BlockPos)mutable) || !this.ItemFilter((BlockPos)mutable)) {
                                    continue;
                                }
                                if (!this.IlIlII1l1lI1I1l1III1llllI1111((BlockPos)mutable)) {
                                    continue;
                                }
                                b4 = false;
                            }
                            final BlockPos immutable = mutable.toImmutable();
                            final Vec3d ofCenter = Vec3d.ofCenter((Vec3i)immutable);
                            final float ii1Il11l111II11IIl = this.I11llIll11III1lI.II1Il11l111II11IIl(ofCenter, 5.0f, (LivingEntity)CrystalAura.GC.player, box, immutable, null);
                            if (ii1Il11l111II11IIl >= 2.0f) {
                                this.lIIIllIlllI1IIllllII1 = Math.max(this.lIIIllIlllI1IIllllII1, ii1Il11l111II11IIl);
                                list.add(new MojangApi(immutable.down(), ofCenter, of ? immutable : null, ii1Il11l111II11IIl, 5.0f, b4));
                            }
                        }
                    }
                }
            }
        }
    }
    
    private boolean II1Il11l111II11IIl(final l11II1IIl1IIlIll1IIl l11II1IIl1IIlIll1IIl, final Vec3d vec3d) {
        if (!this.lIIIII1III1IIlII1lI111lIIll.isEnabled() || l11II1IIl1IIlIll1IIl.I1II1II1III11Il1() == null) {
            return false;
        }
        for (final IIIlll111l111 iiIlll111l111 : this.llI1l1IIlIl1l) {
            final Box[] lllI1lI1l1 = iiIlll111l111.lllI1lI1l1();
            if (iiIlll111l111.lII1111IlI1l1I1lI11ll() == l11II1IIl1IIlIll1IIl.I1II1II1III11Il1()) {
                if (lllI1lI1l1 == null) {
                    continue;
                }
                final int ll1111I111I = iiIlll111l111.ll1111I111I();
                if (ll1111I111I >= 0 && (ll1111I111I >= lllI1lI1l1.length || lllI1lI1l1[ll1111I111I].minY <= lllI1lI1l1[0].minY + 0.1)) {
                    return false;
                }
                if (l11II1IIl1IIlIll1IIl.III1II1lIIIIl1() >= iiIlll111l111.I111II1l11()) {
                    return false;
                }
                float max = 0.0f;
                for (int n = 1; n <= 12 && iiIlll111l111.ll1111I111I() + n < lllI1lI1l1.length; ++n) {
                    max = Math.max(max, this.II1Il11l111II11IIl(iiIlll111l111, vec3d, 6.0f, lllI1lI1l1[Math.max(0, iiIlll111l111.ll1111I111I() + n)], null, null, this.lIIIl111II11IlI111111llll1l1I() + n) * (1.0f - 0.02f * n));
                }
                return max > l11II1IIl1IIlIll1IIl.III1II1lIIIIl1() * 1.15f + 1.5f;
            }
        }
        return false;
    }
    
    private void l1I1IlllIlI(final Predicate<ItemStack> predicate, final boolean b) {
        if (b && !this.IllI1l1l1(predicate)) {
            l1lII1IllIII.II1Il11l111II11IIl(CrystalAura.class, predicate);
        }
    }
    
    public PlayerEntity lIIl1l1I1llIIlI() {
        return this.lll1IllllIIlI1l1l1111I1IIl1II1;
    }
    
    private boolean IlII11ll11llIll1IIlIll1ll() {
        final PlayerInventory inventory = CrystalAura.GC.player.getInventory();
        boolean b = false;
        boolean b2 = false;
        for (int i = 0; i < inventory.size(); ++i) {
            final ItemStack stack = inventory.getStack(i);
            if (stack.isOf(Items.END_CRYSTAL)) {
                return true;
            }
            b |= stack.isOf(Items.RESPAWN_ANCHOR);
            b2 |= stack.isOf(Items.GLOWSTONE);
        }
        return CrystalAura.GC.player.getOffHandStack().isOf(Items.END_CRYSTAL) || (b && b2 && this.llll1I1IIl11IlIlIlIIlII111l.isEnabled() && lIIIllIIIlIl1l1I1111lI1II11.II1Il11l111II11IIl((World)CrystalAura.GC.world));
    }
    
    private boolean l1I1IIl111Il1l1l(final BlockPos blockPos) {
        final Iterator<IIIlll111l111> iterator = this.llI1l1IIlIl1l.iterator();
        while (iterator.hasNext()) {
            if (MathHelper.floor(iterator.next().I11I1lI11l1lIll1I1llI1I11Ill().minY + 0.001) == blockPos.getY()) {
                return true;
            }
        }
        return false;
    }
    
    private void I1II11lI11II1l1IIl() {
        if (CrystalAura.GC.player == null || CrystalAura.GC.interactionManager == null) {
            return;
        }
        this.III1Il1Il1();
        if (this.ll11l11llI111lIIl111lIIllII == -1 || this.lIlI1I1l11111llIlllII1 != -1) {
            return;
        }
        final int ll11l11llI111lIIl111lIIllII = this.ll11l11llI111lIIl111lIIllII;
        this.ll11l11llI111lIIl111lIIllII = -1;
        if (CrystalAura.GC.player.getInventory().getSelectedSlot() == this.IIlll1IIII1ll1l11IIIl1 && this.IIlll1IIII1ll1l11IIIl1 != ll11l11llI111lIIl111lIIllII) {
            CrystalAura.GC.player.getInventory().setSelectedSlot(ll11l11llI111lIIl111lIIllII);
            CrystalAura.GC.interactionManager.syncSelectedSlot();
            ++this.lI1l111ll1IlI11IIllI1I;
            this.IllIlIlllI1IlII1 = ll11l11llI111lIIl111lIIllII;
        }
        this.IIlll1IIII1ll1l11IIIl1 = -1;
    }
    
    private Set<Long> l1lll11l1l(final Set<Long> set) {
        final HashSet set2 = new HashSet();
        final Iterator<IIIlll111l111> iterator = this.llI1l1IIlIl1l.iterator();
        while (iterator.hasNext()) {
            final Box i11I1lI11l1lIll1I1llI1I11Ill = iterator.next().I11I1lI11l1lIll1I1llI1I11Ill();
            for (int i = 0; i <= 1; ++i) {
                final double n = i11I1lI11l1lIll1I1llI1I11Ill.minY + 0.001 + i;
                set.add(BlockPos.ofFloored(i11I1lI11l1lIll1I1llI1I11Ill.minX + 0.001, n, i11I1lI11l1lIll1I1llI1I11Ill.minZ + 0.001).asLong());
                set.add(BlockPos.ofFloored(i11I1lI11l1lIll1I1llI1I11Ill.maxX - 0.001, n, i11I1lI11l1lIll1I1llI1I11Ill.minZ + 0.001).asLong());
                set.add(BlockPos.ofFloored(i11I1lI11l1lIll1I1llI1I11Ill.minX + 0.001, n, i11I1lI11l1lIll1I1llI1I11Ill.maxZ - 0.001).asLong());
                set.add(BlockPos.ofFloored(i11I1lI11l1lIll1I1llI1I11Ill.maxX - 0.001, n, i11I1lI11l1lIll1I1llI1I11Ill.maxZ - 0.001).asLong());
            }
        }
        final Iterator<Long> iterator2 = set.iterator();
        while (iterator2.hasNext()) {
            final BlockPos fromLong = BlockPos.fromLong((long)iterator2.next());
            final Iterator iterator3 = Direction.Type.HORIZONTAL.iterator();
            while (iterator3.hasNext()) {
                final long long1 = fromLong.offset((Direction)iterator3.next()).asLong();
                if (!set.contains(long1)) {
                    set2.add(long1);
                }
            }
        }
        return set2;
    }
    
    private Vec3d II1Il11l111II11IIl(final PlayerEntity playerEntity, final Vec3d vec3d, final boolean b) {
        if (!playerEntity.isOnGround()) {
            return null;
        }
        final double n = 1.0 - IIl1IlII1III1IIl1IIl(playerEntity);
        if (n <= 0.0) {
            return null;
        }
        final double[] array = { vec3d.x, -0.0784, vec3d.z };
        if (b) {
            II1Il11l111II11IIl(array, 0.4 * n, CrystalAura.GC.player.getX() - playerEntity.getX(), CrystalAura.GC.player.getZ() - playerEntity.getZ());
        }
        float n2 = this.StoreManager(CrystalAura.GC.player.getMainHandStack()) * 0.5f;
        if (CrystalAura.GC.player.isSprinting() && CrystalAura.GC.player.getAttackCooldownProgress(0.5f) > 0.9f) {
            n2 += 0.5f;
        }
        if (n2 > 0.0f) {
            final float n3 = this.IlI1l11I1I11IlI1I().I1lIlI1lI11I1lIIII() * 0.017453292f;
            II1Il11l111II11IIl(array, n2 * n, MathHelper.sin((double)n3), -MathHelper.cos((double)n3));
        }
        else if (!b) {
            return null;
        }
        return new Vec3d(array[0], array[1], array[2]);
    }
    
    private int PreRenderTickEvent(final int n) {
        if (n == Integer.MIN_VALUE || CrystalAura.GC.player == null) {
            return Integer.MAX_VALUE;
        }
        final int n2 = CrystalAura.GC.player.age - n;
        return (n2 < 0) ? Integer.MAX_VALUE : n2;
    }
    
    public void lI1l1llI1() {
        if (CrystalAura.GC.player != null) {
            this.IllIlIlllI1IlII1 = CrystalAura.GC.player.getInventory().getSelectedSlot();
        }
    }
    
    private boolean l1I1IlllIlI(final Vec3d vec3d, final int n) {
        for (final Ill111IlI11l ill111IlI11l : this.lll1lllII1lIIIllI1IIlIl1lllll) {
            final int n2 = n - ill111IlI11l.l1l1IlllllI111l1II1IIIl1();
            if (n2 >= 0 && n2 <= this.l1ll1lIl1llllll1() + 5 && ill111IlI11l.l1Il1l11lIIII1ll1I().squaredDistanceTo(vec3d) <= 1.0) {
                return true;
            }
        }
        return false;
    }
    
    private void AttackEntityEvent(final int il11l11l1llIllIl1I11Il1lIllI) {
        Integer n;
        while ((n = this.l1lIIIIllIl1Il11lI1I11l1.poll()) != null) {
            final l1IIIIl1lII1IlIIIll1 l1IIIIl1lII1IlIIIll1 = this.I111111I11I1llI1Ill1l11l.get(n);
            if (l1IIIIl1lII1IlIIIll1 != null) {
                l1IIIIl1lII1IlIIIll1.IIl111l1IIl11I1IIII11(il11l11l1llIllIl1I11Il1lIllI);
            }
            if (this.Illl1IllllIllIllII()) {
                final Entity entityById = CrystalAura.GC.world.getEntityById((int)n);
                if (entityById == CrystalAura.GC.player) {
                    final l1Il1l1l11l ill111lllI1lI1l1IIIl1 = this.Ill111lllI1lI1l1IIIl1;
                    ++ill111lllI1lI1l1IIIl1.IIlIIIlllI11II1lI1IlIII11;
                    this.Ill111lllI1lI1l1IIIl1.II1Il11l111II11IIl("POP", "\u041d\u0410\u0428 \u0442\u043e\u0442\u0435\u043c \u0441\u0440\u0430\u0431\u043e\u0442\u0430\u043b, \u0442\u043e\u0442\u0435\u043c\u043e\u0432 \u043e\u0441\u0442\u0430\u043b\u043e\u0441\u044c %range", this.Animation(Items.TOTEM_OF_UNDYING));
                }
                else {
                    if (!(entityById instanceof PlayerEntity)) {
                        continue;
                    }
                    final PlayerEntity playerEntity = (PlayerEntity)entityById;
                    if (l1IIIIl1lII1IlIIIll1 != null) {
                        final l1Il1l1l11l ill111lllI1lI1l1IIIl2 = this.Ill111lllI1lI1l1IIIl1;
                        ++ill111lllI1lI1l1IIIl2.lll1IlIIllI1l1ll1llll;
                    }
                    this.Ill111lllI1lI1l1IIIl1.II1Il11l111II11IIl("POP", "\u0442\u043e\u0442\u0435\u043c \u0443 %s, \u0434\u0438\u0441\u0442 %.1f", I1I1lI111lII1((Entity)playerEntity), playerEntity.distanceTo((Entity)CrystalAura.GC.player));
                }
            }
        }
        IllI1l1l1 illI1l1l1;
        while ((illI1l1l1 = this.II11I1l1I1I.poll()) != null) {
            final boolean l1I1IlllIlI = this.l1I1IlllIlI(illI1l1l1.llllllII11Il1Ill1Il1IllIIlIl(), il11l11l1llIllIl1I11Il1lIllI);
            if (this.Illl1IllllIllIllII()) {
                this.Ill111lllI1lI1l1IIIl1.II1Il11l111II11IIl("BOOM", "%s \u0432\u0437\u0440\u044b\u0432 %s \u0441\u0438\u043b\u0430 %.0f, \u0434\u043e \u043d\u0430\u0441 %.1f \u0431", l1I1IlllIlI ? "\u043d\u0430\u0448" : "\u0447\u0443\u0436\u043e\u0439", IIIlll111l111(illI1l1l1.llllllII11Il1Ill1Il1IllIIlIl()), illI1l1l1.IIl1l1IIlllII11I1lII111I11lIl1(), illI1l1l1.llllllII11Il1Ill1Il1IllIIlIl().distanceTo(CrystalAura.GC.player.getEntityPos()));
            }
            if (!l1I1IlllIlI && illI1l1l1.IIl1l1IIlllII11I1lII111I11lIl1() < 5.5f && illI1l1l1.llllllII11Il1Ill1Il1IllIIlIl().distanceTo(CrystalAura.GC.player.getEntityPos()) <= 6.0) {
                this.Il11l11l1llIllIl1I11Il1lIllI = il11l11l1llIllIl1I11Il1lIllI;
            }
            if (this.Il11llI1III1lI1Il1IlI == null || this.Il11llI1III1lI1Il1IlI.l1l1IlllllI111l1II1IIIl1() != il11l11l1llIllIl1I11Il1lIllI) {
                this.Il11llI1III1lI1Il1IlI = new Ill111IlI11l(illI1l1l1.llllllII11Il1Ill1Il1IllIIlIl(), illI1l1l1.IIl1l1IIlllII11I1lII111I11lIl1(), (illI1l1l1.IIl1l1IIlllII11I1lII111I11lIl1() < 5.5f) ? BlockPos.ofFloored((Position)illI1l1l1.llllllII11Il1Ill1Il1IllIIlIl()) : null, il11l11l1llIllIl1I11Il1lIllI);
            }
        }
        lIll1Il1lll111l11l1I1llllI lIll1Il1lll111l11l1I1llllI;
        while ((lIll1Il1lll111l11l1I1llllI = this.ll1l1lI1lII1l.poll()) != null) {
            if (lIll1Il1lll111l11l1I1llllI.IlIll11lI1I() < 0 || lIll1Il1lll111l11l1I1llllI.IlIll11lI1I() > 9) {
                this.IlII1II11II11lII1lIIlI1l.remove(lIll1Il1lll111l11l1I1llllI.III1II11lIIIl1llIlllIl1());
                this.IIIlI1I1lIlI1l1llII.remove(lIll1Il1lll111l11l1I1llllI.III1II11lIIIl1llIlllIl1());
            }
            else {
                if (!BlockPos.fromLong(lIll1Il1lll111l11l1I1llllI.III1II11lIIIl1llIlllIl1()).isWithinDistance((Vec3i)CrystalAura.GC.player.getBlockPos(), 4.0)) {
                    continue;
                }
                this.IIIlI1I1lIlI1l1llII.put(lIll1Il1lll111l11l1I1llllI.III1II11lIIIl1llIlllIl1(), lIll1Il1lll111l11l1I1llllI.IlIll11lI1I());
                if (this.IlII1II11II11lII1lIIlI1l.put(lIll1Il1lll111l11l1I1llllI.III1II11lIIIl1llIlllIl1(), il11l11l1llIllIl1I11Il1lIllI + 40) != null || !this.Illl1IllllIllIllII()) {
                    continue;
                }
                this.Ill111lllI1lI1l1IIIl1.II1Il11l111II11IIl("ENEMY", "\u043a\u043e\u043f\u0430\u0435\u0442 \u0431\u043b\u043e\u043a \u0440\u044f\u0434\u043e\u043c \u0441 \u043d\u0430\u043c\u0438 %s (%s)", CaptchaLogger(BlockPos.fromLong(lIll1Il1lll111l11l1I1llllI.III1II11lIIIl1llIlllIl1())), Ill111IlI11l(CrystalAura.GC.world.getBlockState(BlockPos.fromLong(lIll1Il1lll111l11l1I1llllI.III1II11lIIIl1llIlllIl1())).getBlock().asItem()));
            }
        }
    }
    
    private Box lI1IlIl1I11II111l11l(final PlayerEntity playerEntity) {
        final Vec3d subtract = playerEntity.getTrackedPosition().getPos().subtract(playerEntity.getEntityPos());
        return (subtract.lengthSquared() > 64.0) ? playerEntity.getBoundingBox() : playerEntity.getBoundingBox().offset(subtract);
    }
    
    private Box IlII1111lllIlllIlllII(final int a) {
        final Box boundingBox = CrystalAura.GC.player.getBoundingBox();
        Vec3d velocity = CrystalAura.GC.player.getVelocity();
        if (CrystalAura.GC.player.isGliding()) {
            return boundingBox.offset(velocity.multiply((double)a));
        }
        if (CrystalAura.GC.player.isOnGround()) {
            final double n = CrystalAura.GC.player.getX() - CrystalAura.GC.player.lastX;
            final double n2 = CrystalAura.GC.player.getZ() - CrystalAura.GC.player.lastZ;
            if (n * n + n2 * n2 <= 1.0) {
                velocity = new Vec3d(n, velocity.y, n2);
            }
        }
        return this.II1Il11l111II11IIl((PlayerEntity)CrystalAura.GC.player, boundingBox, velocity, CrystalAura.GC.player.isOnGround(), Math.min(a, 12));
    }
    
    public static boolean l1I1IIl111Il1l1l(final PlayerEntity playerEntity) {
        return !playerEntity.isRemoved() && !playerEntity.isSpectator() && (playerEntity.getHealth() > 0.0f || playerEntity.deathTime == 0);
    }
    
    static {
        lllI1ll1IlI1l1111IlIlII = new CrystalAura();
        l1I111II1III1l11 = new double[] { 0.5, 0.3, 0.7, 0.15, 0.85 };
        IllIlIll1lI1I1l = new double[] { 0.5, 0.2, 0.8 };
        I1I1ll1I1lI11I11 = new EquipmentSlot[] { EquipmentSlot.HEAD, EquipmentSlot.CHEST, EquipmentSlot.LEGS, EquipmentSlot.FEET };
        IIII1l1II1l1l11ll1I1Illl1I = new float[][] { { 0.0f, 0.0f }, { 0.25f, 0.0f }, { -0.25f, 0.0f }, { 0.0f, 0.25f }, { 0.0f, -0.25f } };
        lIIllIlIII1l11lI11lII111ll = new Vec3d(Double.NaN, Double.NaN, Double.NaN);
    }
    
    private static double l1I1IlllIlI(final Vec3d vec3d, final Box box) {
        return vec3d.squaredDistanceTo(MathHelper.clamp(vec3d.x, box.minX, box.maxX), MathHelper.clamp(vec3d.y, box.minY, box.maxY), MathHelper.clamp(vec3d.z, box.minZ, box.maxZ));
    }
    
    private Vec3d Ill1I1l111I1II1I111lIIlI1l1() {
        final ClientPlayerEntity player = CrystalAura.GC.player;
        final Vec3d velocity = player.getVelocity();
        double x = velocity.x;
        double n = velocity.y;
        double z = velocity.z;
        if (x * x + z * z < 9.0E-6) {
            x = 0.0;
            z = 0.0;
        }
        if (Math.abs(n) < 0.003) {
            n = 0.0;
        }
        final Rotation ii1lllll1Il1Il11II = CrystalAura.GA.II1lllll1Il1Il11II();
        final float n2 = (ii1lllll1Il1Il11II != null) ? ii1lllll1Il1Il11II.I1lIlI1lI11I1lIIII() : player.getYaw();
        final boolean b = player.isTouchingWater() || player.isInLava();
        if (player.isOnGround() && !b && CrystalAura.GC.options.jumpKey.isPressed()) {
            final float jumpVelocity = player.getJumpVelocity();
            if (jumpVelocity > 1.0E-5f) {
                n = Math.max(jumpVelocity, n);
                if (player.isSprinting()) {
                    final float n3 = n2 * 0.017453292f;
                    x += -MathHelper.sin((double)n3) * 0.2;
                    z += MathHelper.cos((double)n3) * 0.2;
                }
            }
        }
        if (!b && !player.isGliding() && !player.getAbilities().flying && !player.isClimbing()) {
            float n4;
            if (player.isOnGround()) {
                final float slipperiness = CrystalAura.GC.world.getBlockState(player.getVelocityAffectingPos()).getBlock().getSlipperiness();
                n4 = player.getMovementSpeed() * (0.21600002f / (slipperiness * slipperiness * slipperiness));
            }
            else {
                n4 = (player.isSprinting() ? 0.025999999f : 0.02f);
            }
            final Vec3d movementInputToVelocity = Entity.movementInputToVelocity(new Vec3d((double)player.sidewaysSpeed, 0.0, (double)player.forwardSpeed), n4, n2);
            x += movementInputToVelocity.x;
            z += movementInputToVelocity.z;
        }
        return Entity.adjustMovementForCollisions((Entity)player, new Vec3d(x, n, z), player.getBoundingBox(), (World)CrystalAura.GC.world, (List)List.of());
    }
    
    private void lIlII1lIlIllI1lIIl1IIIIll1l(final int n) {
        if (this.l1lI1ll1III1II1IIl111.isEmpty()) {
            return;
        }
        final int n2 = this.l1ll1lIl1llllll1() + 3;
        final Iterator<Map.Entry<Long, Integer>> iterator = this.l1lI1ll1III1II1IIl111.entrySet().iterator();
        while (iterator.hasNext()) {
            final Map.Entry entry = iterator.next();
            final int n3 = n - (int)entry.getValue();
            if (n3 >= 0 && n3 <= n2) {
                continue;
            }
            iterator.remove();
            final BlockPos fromLong = BlockPos.fromLong((long)entry.getKey());
            this.IlI11lI1I1Il1l1I1llI11l1l.values().remove(fromLong);
            if (n3 <= n2 || CrystalAura.GC.world.getBlockState(fromLong).isReplaceable()) {
                continue;
            }
            this.l1IIIII1l111l11IIllI1Il1 = n + 600;
            this.IlI11lI1I1Il1l1I1llI11l1l.clear();
            if (!this.Illl1IllllIllIllII()) {
                continue;
            }
            this.Ill111lllI1lI1l1IIIl1.II1Il11l111II11IIl("BLAST", "\u0432\u0437\u0440\u044b\u0432 \u043d\u0435 \u0441\u043d\u0451\u0441 %s \u2014 \u0437\u0434\u0435\u0441\u044c \u0432\u0437\u0440\u044b\u0432\u044b \u0431\u043b\u043e\u043a\u0438 \u043d\u0435 \u043b\u043e\u043c\u0430\u044e\u0442, \u043f\u0440\u043e\u0431\u043e\u0439 \u043d\u0430 %range \u0441", CaptchaLogger(fromLong), 30);
        }
    }
    
    private static l11IllI1I11 IllI1l1l1(final I1l11IIlIIIll1l1lI1II i1l11IIlIIIll1l1lI1II) {
        return switch (i1l11IIlIIIll1l1lI1II.ordinal()) {
            case 1,  2,  3 -> l11IllI1I11.I111I1lll1lIIIlI11IlI1lII;
            case 5,  6,  7 -> l11IllI1I11.IIlI1I11llI11Ill11I1lII1I;
            default -> null;
        };
    }
    
    private boolean ItemFilter(final BlockPos blockPos) {
        final Direction[] values = Direction.values();
        for (int length = values.length, i = 0; i < length; ++i) {
            if (!CrystalAura.GC.world.getBlockState(blockPos.offset(values[i])).isReplaceable()) {
                return true;
            }
        }
        return false;
    }
    
    private boolean II1Il11l111II11IIl(final lIIIlI1III1 liiIlI1III1, final Vec3d vec3d, final Rotation iii1I1III11II11llllIlII, final int n) {
        I1l11IIlIIIll1l1lI1II iiiiIllllllI1I1l111 = liiIlI1III1.IIIIIllllllI1I1l111();
        boolean b = false;
        while (iiiiIllllllI1I1l111 != null && this.lIlll11IlII11II()) {
            final lIIIlI1III1 liiIlI1III2 = (iiiiIllllllI1I1l111 == liiIlI1III1.IIIIIllllllI1I1l111()) ? liiIlI1III1 : new lIIIlI1III1(iiiiIllllllI1I1l111, null, liiIlI1III1.pos(), iii1I1III11II11llllIlII, liiIlI1III1.III1II1lIIIIl1(), liiIlI1III1.lIIlIlIII1ll11(), liiIlI1III1.l1111l1l1l111(), liiIlI1III1.I1l1I111Il1l1111IIl1Il(), liiIlI1III1.I1II1II1III11Il1());
            final String ii1Il11l111II11IIl = this.II1Il11l111II11IIl(iiiiIllllllI1I1l111, b);
            if (ii1Il11l111II11IIl != null) {
                this.lII11l11111lI11llI = ii1Il11l111II11IIl;
                return b;
            }
            final BlockHitResult ii1Il11l111II11IIl2 = this.II1Il11l111II11IIl(liiIlI1III2, vec3d, iii1I1III11II11llllIlII);
            if (ii1Il11l111II11IIl2 == null) {
                this.lII11l11111lI11llI = "\u043b\u0443\u0447 \u0441\u0435\u0440\u0432\u0435\u0440\u0430 \u043d\u0435 \u043f\u043e\u043f\u0430\u0434\u0430\u0435\u0442 \u0432 \u043d\u0443\u0436\u043d\u0443\u044e \u0433\u0440\u0430\u043d\u044c (\u043f\u043e\u0432\u043e\u0440\u043e\u0442 \u0435\u0449\u0451 \u043d\u0435 \u0434\u043e\u0432\u0451\u043b / \u0437\u0430\u043a\u0440\u044b\u0442\u043e)";
                return b;
            }
            if (this.PotionItemFilter((liiIlI1III2.IIIIIllllllI1I1l111() == I1l11IIlIIIll1l1lI1II.Il11l1lI) ? liiIlI1III2.pos() : ii1Il11l111II11IIl2.getBlockPos())) {
                this.lII11l11111lI11llI = "\u0431\u043b\u043e\u043a \u043f\u043e\u0434 \u0434\u0435\u0439\u0441\u0442\u0432\u0438\u0435 \u043f\u043e\u0441\u0442\u0430\u0432\u043b\u0435\u043d \u0432 \u044d\u0442\u043e\u043c \u0436\u0435 \u0442\u0438\u043a\u0435";
                return b;
            }
            if (l1I1IlllIlI(iiiiIllllllI1I1l111) && iiiiIllllllI1I1l111 != I1l11IIlIIIll1l1lI1II.IlII111lIIIll1Il1lIlll && iiiiIllllllI1I1l111 != I1l11IIlIIIll1l1lI1II.I1llll1l1lI11I1ll && !this.Il1I11IllIlIll()) {
                this.lII11l11111lI11llI = "\u0437\u0430\u0434\u0435\u0440\u0436\u043a\u0430 \u0443\u0441\u0442\u0430\u043d\u043e\u0432\u043a\u0438";
                return b;
            }
            if (iiiiIllllllI1I1l111 == I1l11IIlIIIll1l1lI1II.Il11l1lI && !this.II1Il11l111II11IIl(liiIlI1III1, n)) {
                this.lII11l11111lI11llI = "\u043c\u0435\u0434\u043b\u0435\u043d\u043d\u0430\u044f \u0443\u0441\u0442\u0430\u043d\u043e\u0432\u043a\u0430 \u043d\u0430 \u043c\u0435\u043b\u043a\u043e\u043c \u0443\u0440\u043e\u043d\u0435";
                return b;
            }
            if (iiiiIllllllI1I1l111 == I1l11IIlIIIll1l1lI1II.Il11l1lI && this.IIIl111II11l1IllI1Il1lIIl1l1lI.l1IlI11IIIlIlIll1I1IllII() && lIIl11l111lIIl1ll(iii1I1III11II11llllIlII, this.I1IIIII11I1II111l1Il11)) {
                this.lII11l11111lI11llI = "\u0442\u043e\u0442 \u0436\u0435 \u043f\u043e\u0432\u043e\u0440\u043e\u0442, \u0447\u0442\u043e \u0443 \u043f\u0440\u043e\u0448\u043b\u043e\u0439 \u0443\u0441\u0442\u0430\u043d\u043e\u0432\u043a\u0438 (\u0440\u0430\u0437\u0431\u0440\u043e\u0441 \u043f\u043e\u0432\u043e\u0440\u043e\u0442\u0430)";
                return b;
            }
            if (iiiiIllllllI1I1l111 == I1l11IIlIIIll1l1lI1II.Il11l1lI && !this.l1I1IlllIlI(liiIlI1III1.pos(), (Entity)null)) {
                this.lII11l11111lI11llI = "\u043c\u0435\u0441\u0442\u043e \u0437\u0430\u043d\u044f\u0442\u043e \u0441\u0443\u0449\u043d\u043e\u0441\u0442\u044c\u044e / \u043d\u0430\u0434 \u043e\u0441\u043d\u043e\u0432\u0430\u043d\u0438\u0435\u043c \u043d\u0435 \u0432\u043e\u0437\u0434\u0443\u0445";
                return b;
            }
            this.lII11l11111lI11llI = "\u043d\u0435\u0442 \u043f\u0440\u0435\u0434\u043c\u0435\u0442\u0430 \u0432 \u0440\u0443\u043a\u0435 \u0438\u043b\u0438 \u0441\u043c\u0435\u043d\u0430 \u0441\u043b\u043e\u0442\u0430 \u0437\u0430\u043f\u0440\u0435\u0449\u0435\u043d\u0430 (\u0441\u0432\u0438\u0442\u0447)";
            if (!switch (iiiiIllllllI1I1l111.ordinal()) {
                default -> throw new MatchException(null, null);
                case 1 -> this.II1Il11l111II11IIl(liiIlI1III2, ii1Il11l111II11IIl2, iii1I1III11II11llllIlII, n);
                case 2 -> this.Il1I11IllIlIll() && this.II1Il11l111II11IIl(liiIlI1III2, ii1Il11l111II11IIl2, Items.OBSIDIAN, iii1I1III11II11llllIlII, n);
                case 4 -> this.Il1I11IllIlIll() && this.II1Il11l111II11IIl(liiIlI1III2, ii1Il11l111II11IIl2, this.II1llI1l1l.getOrDefault(liiIlI1III2.pos().asLong(), this.l1l11IIllIlIlIllI), iii1I1III11II11llllIlII, n);
                case 3 -> this.II1Il11l111II11IIl(liiIlI1III2, ii1Il11l111II11IIl2);
                case 5 -> {
                    final boolean b3 = this.Il1I11IllIlIll() && this.II1Il11l111II11IIl(liiIlI1III2, ii1Il11l111II11IIl2, Items.RESPAWN_ANCHOR, iii1I1III11II11llllIlII, n);
                    if (b3) {
                        this.l1lIIlIllIll111II11I111II.put(liiIlI1III1.pos().asLong(), n + 100);
                    }
                    yield b3;
                }
                case 6 -> this.II1Il11l111II11IIl(liiIlI1III2, ii1Il11l111II11IIl2, n);
                case 7 -> this.l1I1IlllIlI(liiIlI1III2, ii1Il11l111II11IIl2, n);
                case 0 -> false;
            }) {
                return b;
            }
            b = true;
            iiiiIllllllI1I1l111 = ((iiiiIllllllI1I1l111 == I1l11IIlIIIll1l1lI1II.IlII111lIIIll1Il1lIlll) ? I1l11IIlIIIll1l1lI1II.I1llll1l1lI11I1ll : null);
        }
        return b;
    }
    
    private l11IllI1I11 I1l1I1l1llI1III1IIIll() {
        return (this.l1ll1111lI1II1lI1Il1lII1I11 != null && this.PreRenderTickEvent(this.ll11IlII11Ill1I1IllI1Il1) <= 40) ? this.l1ll1111lI1II1lI1Il1lII1I11 : null;
    }
    
    private boolean IlIlII1l1lI1I1l1III1llllI1111(final BlockPos blockPos) {
        final Box box = new Box(blockPos);
        for (final IIIlll111l111 iiIlll111l111 : this.llI1l1IIlIl1l) {
            final PlayerEntity lii1111IlI1l1I1lI11ll = iiIlll111l111.lII1111IlI1l1I1lI11ll();
            final Box i11I1lI11l1lIll1I1llI1I11Ill = iiIlll111l111.I11I1lI11l1lIll1I1llI1I11Ill();
            final Vec3d vec3d = new Vec3d((i11I1lI11l1lIll1I1llI1I11Ill.minX + i11I1lI11l1lIll1I1llI1I11Ill.maxX) * 0.5, i11I1lI11l1lIll1I1llI1I11Ill.minY + lii1111IlI1l1I1lI11ll.getEyeHeight(lii1111IlI1l1I1lI11ll.getPose()), (i11I1lI11l1lIll1I1llI1I11Ill.minZ + i11I1lI11l1lIll1I1llI1I11Ill.maxZ) * 0.5);
            final double n = lii1111IlI1l1I1lI11ll.getAttributeValue(EntityAttributes.BLOCK_INTERACTION_RANGE) + 1.0;
            if (l1I1IlllIlI(vec3d, box) < n * n) {
                return true;
            }
        }
        return false;
    }
    
    private void lI1l111l1II1llll1IIll1I() {
        if (!this.I1I11I1l1lI1llIl1III()) {
            return;
        }
        if (this.IlI1Illl111l != null) {
            this.ll11lII1I11ll1I1.addProperty("aimYaw", (Number)round(this.IlI1Illl111l.I1lIlI1lI11I1lIIII()));
            this.ll11lII1I11ll1I1.addProperty("aimPitch", (Number)round(this.IlI1Illl111l.lIl11l1I1lllI1I1l()));
        }
        if (this.lI1I1IlIll1lI111I1l != null) {
            this.ll11lII1I11ll1I1.addProperty("preAim", Boolean.valueOf(true));
        }
    }
    
    private float Il1Il11IIl1lIII1() {
        return 1.2f * MathHelper.clamp(16.0f / Math.max(1.0f, CrystalAura.GC.player.getHealth() + CrystalAura.GC.player.getAbsorptionAmount()), 1.0f, 3.0f);
    }
    
    private void II1Il11l111II11IIl(final Packet<?> packet, final PlayerEntity playerEntity) {
        if (packet instanceof final DeathMessageS2CPacket deathMessageS2CPacket) {
            if (deathMessageS2CPacket.playerId() == playerEntity.getId()) {
                this.Ill111lllI1lI1l1IIIl1.II1Il11l111II11IIl("DEATH", "%s", deathMessageS2CPacket.message().getString());
                this.Ill111lllI1lI1l1IIIl1.IIllll1I1I("\u0441\u043c\u0435\u0440\u0442\u044c");
                return;
            }
        }
        if (packet instanceof final HealthUpdateS2CPacket healthUpdateS2CPacket) {
            final float lllllIIllIl11l1l = this.lllllIIllIl11l1l;
            final float health = healthUpdateS2CPacket.getHealth();
            this.lllllIIllIl11l1l = health;
            if (lllllIIllIl11l1l >= 0.0f && Math.abs(health - lllllIIllIl11l1l) > 0.01f) {
                if (health < lllllIIllIl11l1l) {
                    this.Ill111lllI1lI1l1IIIl1.I1Il11lI11lIIll1l(lllllIIllIl11l1l - health);
                }
                this.Ill111lllI1lI1l1IIIl1.II1Il11l111II11IIl("HP", "\u043d\u0430\u0448\u0435 hp %.1f -> %.1f (%+.1f), absorption %.1f", lllllIIllIl11l1l, health, health - lllllIIllIl11l1l, playerEntity.getAbsorptionAmount());
            }
        }
        else if (packet instanceof final PlayerPositionLookS2CPacket playerPositionLookS2CPacket) {
            this.Ill111lllI1lI1l1IIIl1.II1Il11l111II11IIl("SETBACK", "\u0441\u0435\u0440\u0432\u0435\u0440 \u043f\u0435\u0440\u0435\u0441\u0442\u0430\u0432\u0438\u043b \u043d\u0430\u0441 \u0432 %s%s; \u0431\u044b\u043b\u0438 \u0432 %s, \u0441\u043a\u043e\u0440\u043e\u0441\u0442\u044c %s, \u043d\u0430 \u0437\u0435\u043c\u043b\u0435 %s, \u043f\u0430\u0434\u0435\u043d\u0438\u0435 %.2f, \u0434\u0435\u0440\u0436\u0438\u043c \u043f\u043e\u0432\u043e\u0440\u043e\u0442 %s", IIIlll111l111(playerPositionLookS2CPacket.change().position()), playerPositionLookS2CPacket.relatives().isEmpty() ? "" : (" (\u043e\u0442\u043d\u043e\u0441\u0438\u0442\u0435\u043b\u044c\u043d\u043e: " + String.valueOf(playerPositionLookS2CPacket.relatives())), IIIlll111l111(playerEntity.getEntityPos()), IIIlll111l111(playerEntity.getVelocity()), playerEntity.isOnGround() ? "\u0434\u0430" : "\u043d\u0435\u0442", playerEntity.fallDistance, (this.IlI1Illl111l != null) ? "\u0434\u0430" : "\u043d\u0435\u0442");
        }
        else if (packet instanceof EntityDamageS2CPacket || packet instanceof EntityAnimationS2CPacket || packet instanceof EntityEquipmentUpdateS2CPacket) {
            this.II1l111IlII1lIl.add(packet);
        }
    }
    
    private Animation IIIlI1lI1I1lIllIll1IlI() {
        final Box box = (this.lII1I1l1ll11IlIlI != null) ? this.lII1I1l1ll11IlIlI : CrystalAura.GC.player.getBoundingBox();
        final float n = CrystalAura.GC.player.getHealth() + CrystalAura.GC.player.getAbsorptionAmount();
        final BlockPos ofFloored = BlockPos.ofFloored((box.minX + box.maxX) * 0.5, box.minY + 0.001, (box.minZ + box.maxZ) * 0.5);
        final ArrayList list = new ArrayList();
        for (int i = -5; i <= 5; ++i) {
            for (int j = -5; j <= 5; ++j) {
                for (int k = -3; k <= 2; ++k) {
                    final BlockPos add = ofFloored.add(i, k, j);
                    if (lIIl11l111lIIl1ll(CrystalAura.GC.world.getBlockState(add))) {
                        final BlockPos up = add.up();
                        BlockPos blockPos = null;
                        if (!CrystalAura.GC.world.isAir(up) && !CrystalAura.GC.world.getBlockState(up).isIn(BlockTags.FIRE)) {
                            if (!this.IlII1II11II11lII1lIIlI1l.containsKey(up.asLong())) {
                                continue;
                            }
                            blockPos = up;
                        }
                        else if (!this.Illll1l1l1Il(add)) {
                            continue;
                        }
                        if (this.IlIlII1l1lI1I1l1III1llllI1111(add)) {
                            final Vec3d CloudAvatarApi = CloudAvatarApi(add);
                            float n2 = this.I11llIll11III1lI.II1Il11l111II11IIl(CloudAvatarApi, 6.0f, (LivingEntity)CrystalAura.GC.player, box, blockPos, null);
                            if (blockPos == null) {
                                final BlockPos iIl1IlII1III1IIl1IIl = this.IIl1IlII1III1IIl1IIl(CloudAvatarApi);
                                if (iIl1IlII1III1IIl1IIl != null) {
                                    n2 = Math.max(n2, this.I11llIll11III1lI.II1Il11l111II11IIl(CloudAvatarApi, 6.0f, (LivingEntity)CrystalAura.GC.player, box, iIl1IlII1III1IIl1IIl, null) * 0.9f);
                                }
                            }
                            if (n2 >= 1.0f) {
                                this.lIIIllIlllI1IIllllII1 = Math.max(this.lIIIllIlllI1IIllllII1, n2);
                                list.add(new MojangApi(add.toImmutable(), CloudAvatarApi, blockPos, n2, 6.0f, this.lIlIl1llIl1ll11IlI1llIll1II11.getOrDefault(add.asLong(), Integer.MIN_VALUE) >= CrystalAura.GC.player.age - 60));
                            }
                        }
                    }
                }
            }
        }
        this.II1Il11l111II11IIl(list, box, ofFloored, this.Il11Il1l1lIIl11IlI1());
        for (final EndCrystalEntity endCrystalEntity : CrystalAura.GC.world.getEntitiesByClass((Class)EndCrystalEntity.class, box.expand(6.0), endCrystalEntity2 -> endCrystalEntity2.isAlive() && !this.lII11l11lIIII1I1I1I111I1I1.contains(endCrystalEntity2.getId()) && !this.llI1I1llllllIIl1IlIlI1.containsKey(endCrystalEntity2.getId()))) {
            final Vec3d entityPos = endCrystalEntity.getEntityPos();
            final float ii1Il11l111II11IIl = this.I11llIll11III1lI.II1Il11l111II11IIl(entityPos, 6.0f, (LivingEntity)CrystalAura.GC.player, box, null, null);
            if (ii1Il11l111II11IIl < 1.0f) {
                continue;
            }
            this.lIIIllIlllI1IIllllII1 = Math.max(this.lIIIllIlllI1IIllllII1, ii1Il11l111II11IIl);
            list.add(new MojangApi(endCrystalEntity.getBlockPos().down().toImmutable(), entityPos, null, ii1Il11l111II11IIl, 6.0f, true));
        }
        final Item i1IlIl1lII1I = this.I1IlIl1lII1I();
        if (i1IlIl1lII1I == null || !this.Il1I11IllIlIll() || list.isEmpty()) {
            return null;
        }
        list.sort(Comparator.comparingDouble(l11lIlIIll1III3 -> -l11lIlIIll1III3.III1II1lIIIIl1()));
        final float iii1II1lIIIIl1 = ((MojangApi)list.getFirst()).III1II1lIIIIl1();
        float max = 0.0f;
        for (final MojangApi MojangApi : list) {
            if (MojangApi.I1lIllIIlIl1I1I()) {
                max = Math.max(max, MojangApi.III1II1lIIIIl1());
            }
        }
        float max2 = 0.0f;
        for (final MojangApi l11lIlIIll1III2 : list) {
            if (!l11lIlIIll1III2.I1lIllIIlIl1I1I()) {
                max2 = Math.max(max2, l11lIlIIll1III2.III1II1lIIIIl1());
            }
        }
        final boolean b = (this.Il11lI1IlI1lI1IIlIl() && max2 >= n - 1.0f) || max >= Math.max(this.I1lI1Il1Il1111IllI.IlIIl1IIl1IlI1IIl1Il1(), n * 0.4f) || max >= n - 1.0f;
        this.IllI1l1l1(list, b);
        if (!b && iii1II1lIIIIl1 < this.I1lI1Il1Il1111IllI.IlIIl1IIl1IlI1IIl1Il1()) {
            return null;
        }
        return new Animation(list, box, ofFloored, i1IlIl1lII1I, b, max >= Math.max(this.I1lI1Il1Il1111IllI.IlIIl1IIl1IlI1IIl1Il1(), n * 0.4f));
    }
    
    private I1II1lIIl11ll1 lI11IlII1l1llIII1l111111lI() {
        final int max = Math.max(0, this.l1Il111lIIlIIIII.getIndex());
        final I1II1lIIl11ll1 i1II1lIIl11ll1 = (max < I1II1lIIl11ll1.ll1ll1IlIllIl1I1l1IIIIl1111lI.length) ? I1II1lIIl11ll1.ll1ll1IlIllIl1I1l1IIIIl1111lI[max] : null;
        if (i1II1lIIl11ll1 != null) {
            return i1II1lIIl11ll1;
        }
        return new I1II1lIIl11ll1(this.ll1lIl111lIIIlIl111IIl11I.getIndex() == 1, this.I1llIllIlII11lII1Ill111IlI1lI.IlIIl1IIl1IlI1IIl1Il1(), this.Il111IlIllI11ll1I1Il1lIlI11l1I.IlIIl1IIl1IlI1IIl1Il1(), Math.max(1, Math.round(this.llllllIll1Il1l1lI1III1I111lIII.IlIIl1IIl1IlI1IIl1Il1())), Math.round(this.I1II11l1I11IlIllI1IlII11IllI1l.IlIIl1IIl1IlI1IIl1Il1()), Math.round(this.lIll1lI1l1lII1IlIllI1IIII111.IlIIl1IIl1IlI1IIl1Il1()), this.lIll1IlIII1.IlIIl1IIl1IlI1IIl1Il1(), (this.l1IIIll1I1I1Ill.getIndex() == 1) ? I1II1lIIl11ll1.II1Il11l111II11IIl.l1lIIllIlII11l1l1I : ((this.l1IIIll1I1I1Ill.getIndex() == 2) ? I1II1lIIl11ll1.II1Il11l111II11IIl.IIl1I1lIIII11I11IlIl1 : I1II1lIIl11ll1.II1Il11l111II11IIl.Illl1llI1I111Il111IlIl1I), this.I1I1Ill11ll1IlIl1Il111lI11I1.isEnabled(), this.I1I1Ill11ll1IlIl1Il111lI11I1.isEnabled() && this.l11I1IIl1.isEnabled(), this.I111l1I1lIIIIIl1IIll1l1l1.isEnabled(), this.IIllI1l1lI11l1ll1.isEnabled(), this.I11l1lI11IlIllIl1.isEnabled());
    }
    
    private boolean CloudSocial(final ItemStack itemStack) {
        if (itemStack.isEmpty()) {
            return false;
        }
        this.ll1l111I1l111Ill1IIllIl111l11I();
        return this.I11l1IlIll1lllI11l1I11I != null && EnchantmentHelper.getLevel((RegistryEntry)this.I11l1IlIll1lllI11l1I11I, itemStack) > 0;
    }
    
    private float ll1I1111Ill11l() {
        return CrystalAura.GC.player.getHealth() + CrystalAura.GC.player.getAbsorptionAmount();
    }
    
    private boolean lIl11Il1lIlll1ll1() {
        return this.ll11I111lI1l() && this.ll1Ill1lIIl1ll1.isEnabled();
    }
    
    private void l1lll11l1l(final int n) {
    }
    
    private lIIIlI1III1 lI1IlIl1I11II111l11l(final Rotation iii1I1III11II11llllIlII) {
        if (!this.Il1I11IllIlIll() || !this.IllI1l1l1(itemStack -> itemStack.isOf(Items.COBWEB)) || this.PreRenderTickEvent(this.IlIl11Il1II111llIl) < 20) {
            this.IlI11I1Il1l11lI11l = (this.Il1I11IllIlIll() ? ((this.PreRenderTickEvent(this.IlIl11Il1II111llIl) < 20) ? "\u043f\u0430\u0443\u0437\u0430" : "\u043d\u0435\u0442 \u043f\u0430\u0443\u0442\u0438\u043d\u044b \u0432 \u0445\u043e\u0442\u0431\u0430\u0440\u0435") : "\u0437\u0430\u0434\u0435\u0440\u0436\u043a\u0430 \u0443\u0441\u0442\u0430\u043d\u043e\u0432\u043a\u0438");
            return null;
        }
        final Iterator<IIIlll111l111> iterator = this.llI1l1IIlIl1l.iterator();
        while (iterator.hasNext()) {
            final PlayerEntity lii1111IlI1l1I1lI11ll = iterator.next().lII1111IlI1l1I1lI11ll();
            final BlockPos ofFloored = BlockPos.ofFloored(lii1111IlI1l1I1lI11ll.getX(), lii1111IlI1l1I1lI11ll.getY() + 0.1, lii1111IlI1l1I1lI11ll.getZ());
            if (CrystalAura.GC.world.getBlockState(ofFloored).isOf(Blocks.COBWEB) || !CrystalAura.GC.world.getBlockState(ofFloored).isReplaceable() || !lii1111IlI1l1I1lI11ll.isOnGround() || l1I1IlllIlI(this.I111IIl1l1l, new Box(ofFloored)) > this.ll1ll1I1lIIII11IlI11l1lIIllll() * this.ll1ll1I1lIIII11IlI11l1lIIllll() || this.I1l1llll1llIlIl1II11II(ofFloored) || this.lII1Il1l1l.containsKey(ofFloored.asLong())) {
                this.IlI11I1Il1l11lI11l = "\u043a\u043b\u0435\u0442\u043a\u0430 " + CaptchaLogger(ofFloored) + ": " + String.valueOf(CrystalAura.GC.world.getBlockState(ofFloored).getBlock()) + " \u0437\u0435\u043c\u043b\u044f " + lii1111IlI1l1I1lI11ll.isOnGround() + " \u0434\u0438\u0441\u0442 " + String.format(Locale.ROOT, "%.2f", Math.sqrt(l1I1IlllIlI(this.I111IIl1l1l, new Box(ofFloored))));
            }
            else {
                final Rotation ii1Il11l111II11IIl = this.II1Il11l111II11IIl(I1l11IIlIIIll1l1lI1II.I1llIll1l1lIIl, ofFloored, this.I111IIl1l1l, iii1I1III11II11llllIlII);
                if (ii1Il11l111II11IIl != null) {
                    this.II1llI1l1l.put(ofFloored.asLong(), Items.COBWEB);
                    if (this.Illl1IllllIllIllII() && !ofFloored.equals((Object)this.IIIIllllllII1l)) {
                        this.IIIIllllllII1l = ofFloored;
                        this.Ill111lllI1lI1l1IIIl1.II1Il11l111II11IIl("WEB", "\u043f\u0430\u0443\u0442\u0438\u043d\u0430 \u043f\u043e\u0434 \u043d\u043e\u0433\u0438 %s \u0432 %s", I1I1lI111lII1((Entity)lii1111IlI1l1I1lI11ll), CaptchaLogger(ofFloored));
                    }
                    return new lIIIlI1III1(I1l11IIlIIIll1l1lI1II.I1llIll1l1lIIl, null, ofFloored.toImmutable(), ii1Il11l111II11IIl, 0.0f, 0.0f, 1.0f, true, lii1111IlI1l1I1lI11ll);
                }
                this.IlI11I1Il1l11lI11l = "\u043d\u0435 \u043d\u0430\u0432\u0435\u0441\u0442\u0438\u0441\u044c \u043d\u0430 " + CaptchaLogger(ofFloored);
            }
        }
        return null;
    }
    
    private boolean lII1I1l1I11111l1llI1() {
        return this.l1Il111lIIlIIIII.getIndex() == 0;
    }
    
    private boolean lII1llllIIIl111IllIlI(final int n) {
        if (!this.I1I111II1Il1IlIlIll1I111lI1l.isEnabled() || this.lIlllI1ll1() != I1II1lIIl11ll1.II1Il11l111II11IIl.Illl1llI1I111Il111IlIl1I || !this.IIl1IllI1I1Il1()) {
            return false;
        }
        final ItemStack mainHandStack = CrystalAura.GC.player.getMainHandStack();
        return !this.CloudSocial(mainHandStack) && !this.CloudPresence(mainHandStack) && this.Illl11llI1I1Il1l() + II1Il11I11lIlII1I1l11lIlIIl1l(mainHandStack) > 0.0 && this.l1IlI1lll(n) < 2;
    }
    
    public void IIII11IIIl1I1Ill() {
        if (CrystalAura.GC.player == null) {
            return;
        }
        this.II1IlIIIlI = CrystalAura.GC.player.getBlockPos();
        this.IIlllIllI111lIII1l1 = CrystalAura.GC.player.age + 60;
        if (this.Illl1IllllIllIllII()) {
            this.Ill111lllI1lI1l1IIIl1.II1Il11l111II11IIl("SURROUND", "\u0431\u0438\u043d\u0434: \u0437\u0430\u0441\u0442\u0440\u0430\u0438\u0432\u0430\u0435\u043c\u0441\u044f \u0432 \u043e\u0431\u0441\u0443 \u0432\u043e\u043a\u0440\u0443\u0433 %s", CaptchaLogger(this.II1IlIIIlI));
        }
    }
    
    private boolean Ill111IlI11l(final Entity entity) {
        final int id = entity.getId();
        if (!this.llI1I1llllllIIl1IlIlI1.containsKey(id)) {
            return false;
        }
        if (this.II1lIllIlll1lIlIII11l1II.contains(id)) {
            return true;
        }
        final Double n = this.IIl1l111ll1IIIIl1I1lIllI1Il.get(id);
        final double n2 = this.IIIl111II11l1IllI1Il1lIIl1l1lI.llIII1Il1l1l11lI1IlIIllII1() ? (this.IlI1lIl111l - 0.15) : this.II11ll1I();
        return n != null && !this.l1I1I1lllIIlllIl1IlllIl11II.contains(id) && n <= n2;
    }
    
    private float II1Il11l111II11IIl(final PlayerEntity playerEntity, final Vec3d vec3d, final float n, final int n2) {
        if (n <= 0.0f || !playerEntity.isUsingItem()) {
            return 0.0f;
        }
        final ItemStack activeItem = playerEntity.getActiveItem();
        final BlocksAttacksComponent blocksAttacksComponent = (BlocksAttacksComponent)activeItem.get(DataComponentTypes.BLOCKS_ATTACKS);
        if (blocksAttacksComponent == null) {
            return 0.0f;
        }
        if (activeItem.getMaxUseTime((LivingEntity)playerEntity) - playerEntity.getItemUseTimeLeft() + n2 + (this.Il1II11II1lIIII11I1lII1l + 1) / 2 < blocksAttacksComponent.getBlockDelayTicks()) {
            return 0.0f;
        }
        final RegistryEntry<DamageType> i1lll1111lI = this.I1lll1111lI();
        if (i1lll1111lI == null) {
            return l1I1IlllIlI(playerEntity, vec3d) ? n : 0.0f;
        }
        final Optional bypassedBy = blocksAttacksComponent.bypassedBy();
        final RegistryEntry<DamageType> obj = i1lll1111lI;
        Objects.requireNonNull(obj);
        if (bypassedBy.map(obj::isIn).orElse(false)) {
            return 0.0f;
        }
        return blocksAttacksComponent.getDamageReductionAmount(new DamageSource((RegistryEntry)i1lll1111lI, vec3d), n, IllI1l1l1(playerEntity, vec3d));
    }
    
    private double l1lIIl1IlI1IIII1llIII1l1lI(final long n) {
        final float max = Math.max(this.llI1lI11111IlllIlI1ll1II1ll1l, this.II1Il11l111II11IIl(this.lIIlI1lll1IlllI, this.llIl1Il1ll1I, this.IllI111l1lIlIIIl()));
        return (max <= 0.0f) ? 0.0 : (Math.ceil(1.0 / max) * 50.0 - (n - this.I1Il1lIl1I11IlIIlIl1Il1IlIlI));
    }
    
    @EventTarget
    public void l1I1IlllIlI(final lIlIlI1l1IIl lIlIlI1l1IIl) {
        if (!this.II11111lII || IllIlII1l1IIII11lllll1III1.lIIllII1ll() || CrystalAura.GC.interactionManager == null) {
            return;
        }
        this.II11111lII = false;
        if (this.l1l1Il11l1lllI1IIlIlI1 != CrystalAura.GC.player.age) {
            return;
        }
        final Rotation ii1lllll1Il1Il11II = CrystalAura.GA.II1lllll1Il1Il11II();
        this.l11l1II11llII11III1Illll1 = ((ii1lllll1Il1Il11II != null) ? ii1lllll1Il1Il11II : new Rotation(CrystalAura.GC.player.getYaw(), CrystalAura.GC.player.getPitch()));
        try {
            this.ll1IlIIl1l1lI11lI111l(this.l1l1Il11l1lllI1IIlIlI1);
        }
        finally {
            this.l11l1II11llII11III1Illll1 = null;
        }
    }
    
    private static Box II1Il11l111II11IIl(final BlockPos blockPos, final double n) {
        final double n2 = 0.5 * MathHelper.clamp(n, 0.05, 1.0);
        final Vec3d ofCenter = Vec3d.ofCenter((Vec3i)blockPos);
        return new Box(ofCenter.subtract(n2, n2, n2), ofCenter.add(n2, n2, n2));
    }
    
    private Box II1Il11l111II11IIl(final PlayerEntity playerEntity, final Box box, final Vec3d vec3d) {
        Box offset = box;
        double x = vec3d.x;
        double y = vec3d.y;
        double z = vec3d.z;
        for (int i = 0; i < 30; ++i) {
            final Vec3d adjustMovementForCollisions = Entity.adjustMovementForCollisions((Entity)playerEntity, new Vec3d(x, y, z), offset, (World)CrystalAura.GC.world, (List)List.of());
            offset = offset.offset(adjustMovementForCollisions);
            if (y < 0.0 && adjustMovementForCollisions.y > y + 1.0E-4) {
                return offset;
            }
            if (Math.abs(adjustMovementForCollisions.x - x) > 1.0E-4) {
                x = 0.0;
            }
            if (Math.abs(adjustMovementForCollisions.z - z) > 1.0E-4) {
                z = 0.0;
            }
            y = (y - 0.08) * 0.98;
        }
        return offset;
    }
    
    private boolean CloudPresence(final int n, final int n2, final Ill111IlI11l ill111IlI11l) {
        return false;
    }
    
    private l11II1IIl1IIlIll1IIl II1Il11l111II11IIl(final Vec3d vec3d, final float n, final BlockPos blockPos, final BlockPos blockPos2, final boolean b, final int n2) {
        final int n3 = (b ? this.lIIIl111II11IlI111111llll1l1I() : this.I1I1111lIIlIII111IlI1IlII1ll11()) + n2;
        PlayerEntity lii1111IlI1l1I1lI11ll = null;
        float f = 0.0f;
        float n4 = -3.4028235E38f;
        boolean b2 = false;
        PlayerEntity playerEntity = null;
        float n5 = -3.4028235E38f;
        final boolean i1I11I1l1lI1llIl1III = this.I1I11I1l1lI1llIl1III();
        this.lI1lI11Illl = null;
        float f2 = -1.0f;
        float f3 = 0.0f;
        Object lii1111IlI1l1I1lI11ll2 = null;
        for (final IIIlll111l111 iiIlll111l111 : this.llI1l1IIlIl1l) {
            final float ii1Il11l111II11IIl = this.II1Il11l111II11IIl(iiIlll111l111);
            final Box box = b ? iiIlll111l111.I11I1lI11l1lIll1I1llI1I11Ill() : iiIlll111l111.IlI11I1ll1lII1I();
            final float min = Math.min(ii1Il11l111II11IIl, iiIlll111l111.I111II1l11());
            final float ii1Il11l111II11IIl2 = this.I11llIll11III1lI.II1Il11l111II11IIl(vec3d, n, (LivingEntity)iiIlll111l111.lII1111IlI1l1I1lI11ll(), box);
            final boolean b3 = ii1Il11l111II11IIl2 >= min;
            final boolean b4 = this.I11llIll11III1lI.II1Il11l111II11IIl(vec3d, n, (LivingEntity)iiIlll111l111.lII1111IlI1l1I1lI11ll(), iiIlll111l111.IIIlIllI1IIIl1lIl1()) >= min;
            if (!b3 && !b4) {
                continue;
            }
            if (lii1111IlI1l1I1lI11ll != null && ii1Il11l111II11IIl2 + 15.0f <= n4) {
                continue;
            }
            final float n6 = b3 ? this.II1Il11l111II11IIl(iiIlll111l111, vec3d, n, box, blockPos, blockPos2, n3) : 0.0f;
            if (n6 > f2) {
                f2 = n6;
                f3 = min;
                lii1111IlI1l1I1lI11ll2 = iiIlll111l111.lII1111IlI1l1I1lI11ll();
            }
            final boolean b5 = n6 >= iiIlll111l111.I111II1l11();
            if (n6 >= ii1Il11l111II11IIl || b5) {
                final float n7 = n6 + (b5 ? (iiIlll111l111.lIll11l1lII1IIl() ? 6.0f : 15.0f) : 0.0f) + this.II1Il11l111II11IIl(iiIlll111l111, n6, b5);
                if (n7 <= n4) {
                    continue;
                }
                n4 = n7;
                f = n6;
                lii1111IlI1l1I1lI11ll = iiIlll111l111.lII1111IlI1l1I1lI11ll();
                b2 = (b5 && !iiIlll111l111.lIll11l1lII1IIl());
            }
            else {
                if (lii1111IlI1l1I1lI11ll != null) {
                    continue;
                }
                if (b3 && !b && this.I1I1IIIlIlIIlll1l1l1Il1l1.isEnabled() && this.I1I1lI111lII1(iiIlll111l111.lII1111IlI1l1I1lI11ll())) {
                    final float ii1Il11l111II11IIl3 = this.II1Il11l111II11IIl(iiIlll111l111, vec3d, n, box, blockPos, blockPos2, n3, true);
                    if (ii1Il11l111II11IIl3 >= ii1Il11l111II11IIl && ii1Il11l111II11IIl3 * 0.8f > n5) {
                        n5 = ii1Il11l111II11IIl3 * 0.8f;
                        playerEntity = iiIlll111l111.lII1111IlI1l1I1lI11ll();
                    }
                }
                if (!b4) {
                    continue;
                }
                final float l1I1IlllIlI = this.I11llIll11III1lI.l1I1IlllIlI(vec3d, n, (LivingEntity)iiIlll111l111.lII1111IlI1l1I1lI11ll(), iiIlll111l111.IIIlIllI1IIIl1lIl1(), blockPos, blockPos2);
                final float ii1Il11l111II11IIl4 = II1Il11l111II11IIl(iiIlll111l111, this.I11llIll11III1lI.IllI1l1l1((LivingEntity)iiIlll111l111.lII1111IlI1l1I1lI11ll(), l1I1IlllIlI - this.II1Il11l111II11IIl(iiIlll111l111.lII1111IlI1l1I1lI11ll(), vec3d, l1I1IlllIlI, n3)));
                if (ii1Il11l111II11IIl4 < ii1Il11l111II11IIl || ii1Il11l111II11IIl4 * 0.7f <= n5) {
                    continue;
                }
                n5 = ii1Il11l111II11IIl4 * 0.7f;
                playerEntity = iiIlll111l111.lII1111IlI1l1I1lI11ll();
            }
        }
        final boolean b6 = lii1111IlI1l1I1lI11ll != null;
        if (!b6 && playerEntity == null) {
            if (i1I11I1l1lI1llIl1III) {
                this.lI1lI11Illl = ((lii1111IlI1l1I1lI11ll2 == null) ? "\u043d\u0438 \u043e\u0434\u043d\u0430 \u0446\u0435\u043b\u044c \u043d\u0435 \u0434\u043e\u0441\u0442\u0430\u0451\u0442 \u0434\u0430\u0436\u0435 \u043f\u043e \u0432\u0435\u0440\u0445\u043d\u0435\u0439 \u043e\u0446\u0435\u043d\u043a\u0435" : String.format(Locale.ROOT, "\u043c\u0430\u043b\u043e \u0443\u0440\u043e\u043d\u0430: %.1f \u043f\u043e %s, \u043d\u0443\u0436\u043d\u043e %.1f%s", f2, I1I1lI111lII1((Entity)lii1111IlI1l1I1lI11ll2), f3, (f2 == 0.0f) ? " (\u0441\u0435\u0439\u0447\u0430\u0441 \u043d\u0435 \u0434\u043e\u0441\u0442\u0430\u0451\u0442 / \u0449\u0438\u0442 / i-frames)" : ""));
            }
            return null;
        }
        Box boundingBox = b ? this.II1ll1l11lllIIl : this.lII1I1l1ll11IlIlI;
        if (boundingBox == null) {
            boundingBox = CrystalAura.GC.player.getBoundingBox();
        }
        float a = this.l1III11lIIlII1Il1IlIl();
        if (!b6 || !b2) {
            a = Math.min(a, Math.nextUp(this.IIl1l1llIlIll11II11I1.IlIIl1IIl1IlI1IIl1Il1()));
        }
        if (this.I11llIll11III1lI.II1Il11l111II11IIl(vec3d, n, (LivingEntity)CrystalAura.GC.player, boundingBox, blockPos, blockPos2, a)) {
            if (i1I11I1l1lI1llIl1III) {
                final float ii1Il11l111II11IIl5 = this.I11llIll11III1lI.II1Il11l111II11IIl(vec3d, n, (LivingEntity)CrystalAura.GC.player, boundingBox, blockPos, blockPos2);
                this.lI1lI11Illl = ((ii1Il11l111II11IIl5 >= this.l1III11lIIlII1Il1IlIl()) ? String.format(Locale.ROOT, "\u043f\u043e \u043d\u0430\u043c %.1f \u2014 \u043b\u0435\u0442\u0430\u043b\u044c\u043d\u043e (\u0443 \u043d\u0430\u0441 %.1f)", ii1Il11l111II11IIl5, this.l1III11lIIlII1Il1IlIl() + 0.5f) : String.format(Locale.ROOT, "\u043f\u043e \u043d\u0430\u043c %.1f > \u043c\u0430\u043a\u0441 %.1f (\u043f\u043e \u0446\u0435\u043b\u0438 %.1f)", ii1Il11l111II11IIl5, this.IIl1l1llIlIll11II11I1.IlIIl1IIl1IlI1IIl1Il1(), f));
            }
            return null;
        }
        final float ii1Il11l111II11IIl6 = this.I11llIll11III1lI.II1Il11l111II11IIl(vec3d, n, (LivingEntity)CrystalAura.GC.player, boundingBox, blockPos, blockPos2);
        float max = 0.0f;
        for (final PlayerEntity playerEntity2 : this.I1I11IIII1IIIl1lIII1IIlIl1Il1l) {
            final Box li1IlIl1I11II111l11l = this.lI1IlIl1I11II111l11l(playerEntity2);
            if (this.I11llIll11III1lI.II1Il11l111II11IIl(vec3d, n, (LivingEntity)playerEntity2, li1IlIl1I11II111l11l, blockPos, blockPos2, Math.min(Math.nextUp(this.IIl1l1llIlIll11II11I1.IlIIl1IIl1IlI1IIl1Il1()), IIIlll111l111(playerEntity2) - 0.5f))) {
                if (i1I11I1l1lI1llIl1III) {
                    this.lI1lI11Illl = String.format(Locale.ROOT, "\u0437\u0430\u0434\u0435\u0432\u0430\u0435\u0442 \u0434\u0440\u0443\u0433\u0430 %s \u043d\u0430 %.1f", I1I1lI111lII1((Entity)playerEntity2), this.I11llIll11III1lI.II1Il11l111II11IIl(vec3d, n, (LivingEntity)playerEntity2, li1IlIl1I11II111l11l, blockPos, blockPos2));
                }
                return null;
            }
            max = Math.max(max, this.I11llIll11III1lI.II1Il11l111II11IIl(vec3d, n, (LivingEntity)playerEntity2, li1IlIl1I11II111l11l, blockPos, blockPos2));
        }
        final float il1Il11IIl1lIII1 = this.Il1Il11IIl1lIII1();
        if (b6) {
            return new l11II1IIl1IIlIll1IIl(lii1111IlI1l1I1lI11ll, f, ii1Il11l111II11IIl6, n4 - ii1Il11l111II11IIl6 * il1Il11IIl1lIII1 - max, true);
        }
        return new l11II1IIl1IIlIll1IIl(playerEntity, 0.0f, ii1Il11l111II11IIl6, n5 - ii1Il11l111II11IIl6 * il1Il11IIl1lIII1 - max, false);
    }
    
    private void l1I1IlllIlI(final lIIIlI1III1 liiIlI1III1) {
        final l11IllI1I11 illI1l1l1 = IllI1l1l1(liiIlI1III1.IIIIIllllllI1I1l111());
        if (illI1l1l1 == null) {
            return;
        }
        final l11IllI1I11 i1l1I1l1llI1III1IIIll = this.I1l1I1l1llI1III1IIIll();
        if (illI1l1l1 != i1l1I1l1llI1III1IIIll && this.Illl1IllllIllIllII() && i1l1I1l1llI1III1IIIll != null) {
            this.Ill111lllI1lI1l1IIIl1.II1Il11l111II11IIl("WEAPON", "%s -> %s: %s %s, \u0446\u0435\u043d\u043d\u043e\u0441\u0442\u044c %.1f \u043f\u043e %s", (i1l1I1l1llI1III1IIIll == l11IllI1I11.I111I1lll1lIIIlI11IlI1lII) ? "\u043a\u0440\u0438\u0441\u0442\u0430\u043b\u043b\u044b" : "\u044f\u043a\u043e\u0440\u044c", (illI1l1l1 == l11IllI1I11.I111I1lll1lIIIlI11IlI1lII) ? "\u043a\u0440\u0438\u0441\u0442\u0430\u043b\u043b\u044b" : "\u044f\u043a\u043e\u0440\u044c", liiIlI1III1.IIIIIllllllI1I1l111(), CaptchaLogger(liiIlI1III1.pos()), liiIlI1III1.l1111l1l1l111(), I1I1lI111lII1((Entity)liiIlI1III1.I1II1II1III11Il1()));
        }
        this.l1ll1111lI1II1lI1Il1lII1I11 = illI1l1l1;
        this.ll11IlII11Ill1I1IllI1Il1 = CrystalAura.GC.player.age;
    }
    
    @EventTarget
    public void l1lll11l1l(final IIIII1111111I11l1l1I1l1I1lI1l iiiii1111111I11l1l1I1l1I1lI1l) {
        if (IllIlII1l1IIII11lllll1III1.lIIllII1ll() || CrystalAura.GC.interactionManager == null) {
            return;
        }
        if (this.I1l1l1111I1ll1IIl1IIlIlI) {
            this.reset();
        }
        if (AutoTotem.l1ll11lllIlIlll1l11I1II1lll.isEnabled()) {
            AutoTotem.l1ll11lllIlIlll1l11I1II1lll.I1l1Ill1IlllllI();
        }
        final int age = CrystalAura.GC.player.age;
        if (this.l1l1Il11l1lllI1IIlIlI1 != Integer.MIN_VALUE && age < this.l1l1Il11l1lllI1IIlIlI1) {
            this.reset();
        }
        if (this.l1l1Il11l1lllI1IIlIlI1 != age) {
            this.l1l1Il11l1lllI1IIlIlI1 = age;
            this.II1llll1I1llIlllI = null;
            this.IllIl11l111Il11IlI1Il(age);
        }
        final Rotation ilI1Illl111l = this.IlI1Illl111l;
        if (ilI1Illl111l != null) {
            CrystalAura.GA.II1Il11l111II11IIl(new lllllIIII1l1111IllI(ilI1Illl111l, () -> CrystalAura.GB.II1Il11l111II11IIl(CrystalAura.GB.IIIl11IIII11llIIl111l(), iii1I1III11II11llllIlII), CrystalAura.GB.IIIl11IIII11llIIl111l()), 8, this);
        }
    }
    
    private boolean l1I1IlllIlI(final lIIIlI1III1 liiIlI1III1, final BlockHitResult blockHitResult, final int n) {
        final BlockState blockState = CrystalAura.GC.world.getBlockState(liiIlI1III1.pos());
        if (!blockState.isOf(Blocks.RESPAWN_ANCHOR) || this.IlIlI111Il111I11IIIlI1l11I()) {
            return false;
        }
        final int intValue = (int)blockState.get((Property)RespawnAnchorBlock.CHARGES);
        if (intValue == 0) {
            this.lII11l11111lI11llI = "\u044f\u043a\u043e\u0440\u044c \u043d\u0435 \u0437\u0430\u0440\u044f\u0436\u0435\u043d";
            return false;
        }
        final boolean b = intValue >= 4;
        if (!b && CrystalAura.GC.player.getOffHandStack().isOf(Items.GLOWSTONE)) {
            this.lII11l11111lI11llI = "\u044f\u043a\u043e\u0440\u044c: \u0441\u0432\u0435\u0442\u043e\u043a\u0430\u043c\u0435\u043d\u044c \u0432 \u043b\u0435\u0432\u043e\u0439 \u2014 \u043a\u043b\u0438\u043a \u043f\u0440\u0430\u0432\u043e\u0439 \u0443\u0439\u0434\u0451\u0442 \u0432 \u0437\u0430\u0440\u044f\u0434";
            return false;
        }
        final Hand li1I11Ill1ll1IIIIl1lI1IIl111l1 = this.StoreManager(b);
        if (li1I11Ill1ll1IIIIl1lI1IIl111l1 == null) {
            return false;
        }
        if (!this.II1Il11l111II11IIl(li1I11Ill1ll1IIIIl1lI1IIl111l1, blockHitResult, null, 0L, 0, false)) {
            this.lII11l11111lI11llI = "\u044f\u043a\u043e\u0440\u044c: \u043a\u043b\u0438\u0435\u043d\u0442 \u043d\u0435 \u043f\u0440\u0438\u043d\u044f\u043b \u043a\u043b\u0438\u043a";
            return false;
        }
        if (this.Illl1IllllIllIllII()) {
            this.Ill111lllI1lI1l1IIIl1.II1Il11l111II11IIl("ANCHOR", "\u0432\u0437\u043e\u0440\u0432\u0430\u043b\u0438 \u044f\u043a\u043e\u0440\u044c %s: \u0443\u0440\u043e\u043d %.1f \u043f\u043e %s, \u043f\u043e \u043d\u0430\u043c %.1f, \u0434\u043e \u044f\u043a\u043e\u0440\u044f %.2f \u0431", CaptchaLogger(liiIlI1III1.pos()), liiIlI1III1.III1II1lIIIIl1(), I1I1lI111lII1((Entity)liiIlI1III1.I1II1II1III11Il1()), liiIlI1III1.lIIlIlIII1ll11(), Math.sqrt(l1I1IlllIlI(CrystalAura.GC.player.getEyePos(), new Box(liiIlI1III1.pos()))));
        }
        this.Il11llI1III1lI1Il1IlI = new Ill111IlI11l(Vec3d.ofCenter((Vec3i)liiIlI1III1.pos()), 5.0f, liiIlI1III1.pos().toImmutable(), n);
        this.II1Il11l111II11IIl(Vec3d.ofCenter((Vec3i)liiIlI1III1.pos()), 5.0f, liiIlI1III1.pos().toImmutable(), n);
        this.lIIlII1I11I1IIllI.put(liiIlI1III1.pos().asLong(), n);
        this.IIlllIII1lIllI11lI1l1l1I1Il11.put(liiIlI1III1.pos().asLong(), n + this.l1ll1lIl1llllll1());
        if (this.I1lIIlI11l11III1IIIllIIIIIlII.isEnabled()) {
            this.Il111lI11l11l11I1.add(new I1I1lI111lII1(liiIlI1III1.pos().toImmutable(), System.currentTimeMillis(), true));
        }
        this.l1ll1111lI1II1lI1Il1lII1I11 = l11IllI1I11.I111I1lll1lIIIlI11IlI1lII;
        this.ll11IlII11Ill1I1IllI1Il1 = n;
        return true;
    }
    
    private Set<Long> lI1llIlIl1() {
        final HashSet set = new HashSet();
        for (final IIIlll111l111 iiIlll111l111 : this.llI1l1IIlIl1l) {
            final l1IIIIl1lII1IlIIIll1 l1IIIIl1lII1IlIIIll1 = this.I111111I11I1llI1Ill1l11l.get(iiIlll111l111.lII1111IlI1l1I1lI11ll().getId());
            if (l1IIIIl1lII1IlIIIll1 != null && l1IIIIl1lII1IlIIIll1.lIlI1Il11().horizontalLengthSquared() <= 0.0064) {
                if (!iiIlll111l111.lII1111IlI1l1I1lI11ll().isOnGround()) {
                    continue;
                }
                final Box i11I1lI11l1lIll1I1llI1I11Ill = iiIlll111l111.I11I1lI11l1lIll1I1llI1I11Ill();
                set.add(BlockPos.ofFloored((i11I1lI11l1lIll1I1llI1I11Ill.minX + i11I1lI11l1lIll1I1llI1I11Ill.maxX) * 0.5, i11I1lI11l1lIll1I1llI1I11Ill.minY + 2.0 + 0.001, (i11I1lI11l1lIll1I1llI1I11Ill.minZ + i11I1lI11l1lIll1I1llI1I11Ill.maxZ) * 0.5).asLong());
            }
        }
        return set;
    }
    
    private static net.minecraft.client.util.InputUtil.Type lI11II1lI11llI1I1lIIl(final int n) {
        return null;
    }
    
    private void II1Il11l111II11IIl(final l1IIl11lI l1IIl11lI, final l11II1IIl1IIlIll1IIl l11II1IIl1IIlIll1IIl, final float n, final String s) {
        if (!this.I1I11I1l1lI1llIl1III()) {
            return;
        }
        final JsonObject illI1l1l1 = IllI1l1l1("pos", CaptchaLogger(l1IIl11lI.pos()), "kind", l1IIl11lI.IIIIIllllllI1I1l111().name());
        illI1l1l1.addProperty("bound", (Number)round(l1IIl11lI.I11II11ll1l11IlIlI1lll1()));
        illI1l1l1.addProperty("bonus", (Number)round(l1IIl11lI.IIlll1I11I1111l1()));
        illI1l1l1.addProperty("dist", (Number)round(Math.sqrt(l1I1IlllIlI(CrystalAura.GC.player.getEyePos(), new Box(l1IIl11lI.pos())))));
        if (l1IIl11lI.Illl1IIIIIl1lIl() != null) {
            illI1l1l1.addProperty("air", CaptchaLogger(l1IIl11lI.Illl1IIIIIl1lIl()));
        }
        if (l1IIl11lI.lIl1llllI1l1IIlllI1I() != null) {
            illI1l1l1.addProperty("solid", CaptchaLogger(l1IIl11lI.lIl1llllI1l1IIlllI1I()));
        }
        if (l1IIl11lI.I1ll11lI11I1II1I1I1l111lIIlll() > 0) {
            illI1l1l1.addProperty("mineTicks", (Number)l1IIl11lI.I1ll11lI11I1II1I1I1l111lIIlll());
        }
        if (l11II1IIl1IIlIll1IIl != null) {
            illI1l1l1.addProperty("dmg", (Number)round(l11II1IIl1IIlIll1IIl.III1II1lIIIIl1()));
            illI1l1l1.addProperty("self", (Number)round(l11II1IIl1IIlIll1IIl.lIIlIlIII1ll11()));
            illI1l1l1.addProperty("value", (Number)round(n));
            illI1l1l1.addProperty("ready", Boolean.valueOf(l11II1IIl1IIlIll1IIl.I1l1I111Il1l1111IIl1Il()));
            illI1l1l1.addProperty("target", I1I1lI111lII1((Entity)l11II1IIl1IIlIll1IIl.I1II1II1III11Il1()));
        }
        if (s != null) {
            illI1l1l1.addProperty("reject", s);
            this.l1lll11l1l(String.format(Locale.ROOT, "%s %s (\u0434\u043e \u043c\u0435\u0441\u0442\u0430 %.2f \u0431, \u0432\u0435\u0440\u0445\u043d\u044f\u044f \u043e\u0446\u0435\u043d\u043a\u0430 %.1f): %s", l1IIl11lI.IIIIIllllllI1I1l111(), CaptchaLogger(l1IIl11lI.pos()), illI1l1l1.get("dist").getAsDouble(), l1IIl11lI.I11II11ll1l11IlIlI1lll1(), s), l1IIl11lI.I11II11ll1l11IlIlI1lll1());
        }
        this.l1llIII1ll11IIII1IllI.add((JsonElement)illI1l1l1);
    }
    
    @EventTarget
    public void onPacket(final PacketEvent PacketEvent) {
        if (!PacketEvent.Ill1ll1I11l1lllIIl()) {
            this.I1lIIII1III1lIlIl1l(PacketEvent.lII11l1II11lllI111I1l1I1l1());
            return;
        }
        final Packet<?> lii11l1II11lllI111I1l1I1l1 = PacketEvent.lII11l1II11lllI111I1l1I1l1();
        this.lIl1lIIIllIl11III1l11III111.l1I1IlllIlI(lii11l1II11lllI111I1l1I1l1);
        final ClientPlayerEntity player = CrystalAura.GC.player;
        if (player != null && this.Ill111lllI1lI1l1IIIl1.active()) {
            this.II1Il11l111II11IIl(lii11l1II11lllI111I1l1I1l1, (PlayerEntity)player);
        }
        Label_0261: {
            if (lii11l1II11lllI111I1l1I1l1 instanceof WorldTimeUpdateS2CPacket) {
                final long nanoTime = System.nanoTime();
                final long i111IlI1l11l1llIl1lI1llIlIl = this.I111IlI1l11l1llIl1lI1llIlIl;
                if (i111IlI1l11l1llIl1lI1llIlIl != 0L && nanoTime - i111IlI1l11l1llIl1lI1llIlIl > 1150000000L) {
                    this.I1l1l11ll1lllIll111lIIlll111 = nanoTime;
                }
                this.I111IlI1l11l1llIl1lI1llIlIl = nanoTime;
            }
            else if (lii11l1II11lllI111I1l1I1l1 instanceof PlayerPositionLookS2CPacket && player != null) {
                this.ll1II1II1I1111l11 = ((PlayerEntity)player).age;
            }
            else {
                if (lii11l1II11lllI111I1l1I1l1 instanceof final PlaySoundS2CPacket playSoundS2CPacket) {
                    if (playSoundS2CPacket.getSound().value() == SoundEvents.BLOCK_RESPAWN_ANCHOR_SET_SPAWN) {
                        this.IIl1IlIIlI1I1I1I1II1II.add(new Vec3d(playSoundS2CPacket.getX(), playSoundS2CPacket.getY(), playSoundS2CPacket.getZ()));
                        break Label_0261;
                    }
                }
                if (lii11l1II11lllI111I1l1I1l1 instanceof final GameMessageS2CPacket gameMessageS2CPacket) {
                    final TextContent content = gameMessageS2CPacket.content().getContent();
                    if (content instanceof TranslatableTextContent && "block.minecraft.set_spawn".equals(((TranslatableTextContent)content).getKey())) {
                        this.IIl1IlIIlI1I1I1I1II1II.add(CrystalAura.lIIllIlIII1l11lI11lII111ll);
                    }
                }
            }
        }
        if (player == null || ((PlayerEntity)player).isDead()) {
            return;
        }
        if (lii11l1II11lllI111I1l1I1l1 instanceof final EntityStatusS2CPacket entityStatusS2CPacket) {
            if (entityStatusS2CPacket.getStatus() == 35) {
                this.l1lIIIIllIl1Il11lI1I11l1.add(entityStatusS2CPacket.entityId);
                return;
            }
        }
        if (lii11l1II11lllI111I1l1I1l1 instanceof final BlockBreakingProgressS2CPacket blockBreakingProgressS2CPacket) {
            if (blockBreakingProgressS2CPacket.getEntityId() != ((PlayerEntity)player).getId()) {
                this.ll1l1lI1lII1l.add(new lIll1Il1lll111l11l1I1llllI(blockBreakingProgressS2CPacket.getPos().asLong(), blockBreakingProgressS2CPacket.getProgress()));
            }
        }
    }
    
    private boolean II1Il11l111II11IIl(final Box box, final Entity entity) {
        if (!CrystalAura.GC.world.getOtherEntities((Entity)null, box, entity3 -> !entity3.isSpectator() && entity3 != entity2 && !this.I1l11IIlIIIll1l1lI1II(entity3) && (!(entity3 instanceof EndCrystalEntity) || !this.Ill111IlI11l(entity3))).isEmpty()) {
            return false;
        }
        final Box expand = box.expand(0.1, 0.0, 0.1);
        for (final IIIlll111l111 iiIlll111l111 : this.llI1l1IIlIl1l) {
            if (iiIlll111l111.I11I1lI11l1lIll1I1llI1I11Ill().intersects(expand) || iiIlll111l111.IlI11I1ll1lII1I().intersects(expand) || this.lI1IlIl1I11II111l11l(iiIlll111l111.lII1111IlI1l1I1lI11ll()).intersects(box)) {
                return false;
            }
        }
        return true;
    }
    
    private boolean II1Il11l111II11IIl(final BlockPos blockPos, final Vec3d vec3d, final lIIIlI1III1 liiIlI1III1) {
        final Box box = new Box(blockPos);
        for (final lIIIlI1III1 liiIlI1III2 : this.I11lIIllIIlI1l1IIlII1I1lIl) {
            if (liiIlI1III2.IIIIIllllllI1I1l111() != I1l11IIlIIIll1l1lI1II.I1llIll1l1lIIl && (liiIlI1III2.pos().equals((Object)blockPos) || (!lIIl11l111lIIl1ll(liiIlI1III2.IIIIIllllllI1I1l111()) && l1I1lI1I11(liiIlI1III2.pos()).intersects(box)))) {
                return true;
            }
        }
        if (this.Il1IIIIll1Il1I1llIl != null && box.raycast(vec3d, this.Il1IIIIll1Il1I1llIl.I1llllII1I().getBoundingBox().getCenter()).isPresent()) {
            return true;
        }
        if (liiIlI1III1 == null) {
            return false;
        }
        if (!liiIlI1III1.pos().equals((Object)blockPos) && box.raycast(vec3d, Vec3d.ofCenter((Vec3i)liiIlI1III1.pos())).isPresent()) {
            return true;
        }
        if ((liiIlI1III1.IIIIIllllllI1I1l111() == I1l11IIlIIIll1l1lI1II.Il11l1lI || liiIlI1III1.IIIIIllllllI1I1l111() == I1l11IIlIIIll1l1lI1II.IllI1IllIII1I) && liiIlI1III1.I1l1I111Il1l1111IIl1Il() && liiIlI1III1.I1II1II1III11Il1() != null) {
            for (final IIIlll111l111 iiIlll111l111 : this.llI1l1IIlIl1l) {
                if (iiIlll111l111.lII1111IlI1l1I1lI11ll() == liiIlI1III1.I1II1II1III11Il1()) {
                    return this.I11llIll11III1lI.II1Il11l111II11IIl(CloudAvatarApi(liiIlI1III1.pos()), 6.0f, (LivingEntity)iiIlll111l111.lII1111IlI1l1I1lI11ll(), iiIlll111l111.IlI11I1ll1lII1I(), null, blockPos) < liiIlI1III1.III1II1lIIIIl1() * 0.85f;
                }
            }
        }
        if (lIIl11l111lIIl1ll(liiIlI1III1.IIIIIllllllI1I1l111()) && liiIlI1III1.I1l1I111Il1l1111IIl1Il() && liiIlI1III1.I1II1II1III11Il1() != null) {
            for (final IIIlll111l111 iiIlll111l112 : this.llI1l1IIlIl1l) {
                if (iiIlll111l112.lII1111IlI1l1I1lI11ll() == liiIlI1III1.I1II1II1III11Il1()) {
                    return this.I11llIll11III1lI.II1Il11l111II11IIl(Vec3d.ofCenter((Vec3i)liiIlI1III1.pos()), 5.0f, (LivingEntity)iiIlll111l112.lII1111IlI1l1I1lI11ll(), (liiIlI1III1.IIIIIllllllI1I1l111() == I1l11IIlIIIll1l1lI1II.llIlIIllIlll1l1lll1l1I1l) ? iiIlll111l112.IlI11I1ll1lII1I() : iiIlll111l112.I11I1lI11l1lIll1I1llI1I11Ill(), liiIlI1III1.pos(), blockPos) < liiIlI1III1.III1II1lIIIIl1() * 0.85f;
                }
            }
        }
        return false;
    }
    
    private static double IllI1l1l1(final PlayerEntity playerEntity, final Vec3d vec3d) {
        final Vec3d rotationVector = playerEntity.getRotationVector(0.0f, playerEntity.getHeadYaw());
        final Vec3d subtract = vec3d.subtract(playerEntity.getEntityPos());
        return Math.acos(MathHelper.clamp(new Vec3d(subtract.x, 0.0, subtract.z).normalize().dotProduct(rotationVector), -1.0, 1.0));
    }
    
    @EventTarget
    public void l1I1IlllIlI(final IlllI1llllII1II111IlI illlI1llllII1II111IlI) {
        if (CrystalAura.GC.player == null) {
            return;
        }
        final BlockPos l1II1lIIl1ll1l = illlI1llllII1II111IlI.l1II1lIIl1ll1l();
        if (!l1II1lIIl1ll1l.isWithinDistance((Vec3i)CrystalAura.GC.player.getBlockPos(), 40.0)) {
            return;
        }
        final BlockState ii1111lII1llllIl111Il1111 = illlI1llllII1II111IlI.II1111lII1llllIl111Il1111();
        if (ii1111lII1llllIl111Il1111 == illlI1llllII1II111IlI.lIlll1lIIIlI11lI1IlllllIlII()) {
            final long long1 = l1II1lIIl1ll1l.asLong();
            if (this.lIIlIIIIll11l11II1II.containsKey(long1) || this.Ill11l1Ill1lIlIIII111lIIll.containsKey(long1) || this.Ill11l1Ill1lIlIIII111lIIll.containsKey(l1II1lIIl1ll1l.down().asLong())) {
                return;
            }
        }
        else {
            this.llI1I1lI11IIIIl1.put(l1II1lIIl1ll1l.asLong(), new l1I1IlllIlI(ii1111lII1llllIl111Il1111, Integer.MIN_VALUE));
        }
        if (this.Il11lI1IIllI) {
            return;
        }
        if (++this.l1lllI1Il1 > 64) {
            this.Il11lI1IIllI = true;
            return;
        }
        this.I11llIll11III1lI.UserSearchApi(l1II1lIIl1ll1l);
    }
    
    private int lI11II1lI11llI1I1lIIl(final boolean b) {
        final double illl11llI1I1Il1l = this.Illl11llI1I1Il1l();
        int n = -1;
        double n2 = 0.0;
        for (int i = 0; i < 9; ++i) {
            final ItemStack stack = CrystalAura.GC.player.getInventory().getStack(i);
            final boolean b2 = stack.isIn(ItemTags.SWORDS) || stack.isIn(ItemTags.AXES);
            final boolean b3 = b && (stack.isIn(ItemTags.PICKAXES) || stack.isOf(Items.MACE) || stack.isOf(Items.TRIDENT));
            if (b2 || b3) {
                if (!b || !stack.contains(DataComponentTypes.MINIMUM_ATTACK_CHARGE)) {
                    final double n3 = illl11llI1I1Il1l + II1Il11I11lIlII1I1l11lIlIIl1l(stack);
                    if (n3 > n2) {
                        n2 = n3;
                        n = i;
                    }
                }
            }
        }
        return n;
    }
    
    private String II1Il11l111II11IIl(final I1l11IIlIIIll1l1lI1II i1l11IIlIIIll1l1lI1II, final boolean b) {
        if (!this.lIl11Il1lIlll1ll1()) {
            return null;
        }
        if (i1l11IIlIIIll1l1lI1II == I1l11IIlIIIll1l1lI1II.ll1I1IIl111llIIl1lIllII1I11l1) {
            return (this.Ill111111l1 || this.lI11Il11IlI) ? "Grim: \u0432 \u044d\u0442\u043e\u043c \u0442\u0438\u043a\u0435 \u0443\u0436\u0435 \u0431\u044b\u043b \u0443\u0434\u0430\u0440/\u043a\u043b\u0438\u043a \u2014 \u043a\u043e\u043f\u0430\u043d\u0438\u0435 \u0441\u043b\u0435\u0434\u0443\u044e\u0449\u0438\u043c (PacketOrderI)" : null;
        }
        if (this.Ill111111l1) {
            return "Grim: \u0432 \u044d\u0442\u043e\u043c \u0442\u0438\u043a\u0435 \u0443\u0436\u0435 \u0431\u044b\u043b \u0443\u0434\u0430\u0440 \u2014 \u043a\u043b\u0438\u043a \u043f\u043e \u0431\u043b\u043e\u043a\u0443 \u0441\u043b\u0435\u0434\u0443\u044e\u0449\u0438\u043c (PacketOrderJ)";
        }
        if (this.l11I1lI111IlIIlIlI11) {
            return "Grim: \u0432 \u044d\u0442\u043e\u043c \u0442\u0438\u043a\u0435 \u0443\u0436\u0435 \u0431\u044b\u043b\u043e \u043a\u043e\u043f\u0430\u043d\u0438\u0435 \u2014 \u043a\u043b\u0438\u043a \u0441\u043b\u0435\u0434\u0443\u044e\u0449\u0438\u043c (PacketOrderI)";
        }
        return (this.lI11Il11IlI && !b) ? "Grim: \u0432\u0442\u043e\u0440\u0430\u044f \u0443\u0441\u0442\u0430\u043d\u043e\u0432\u043a\u0430 \u0432 \u0442\u0438\u043a\u0435 (MultiPlace)" : null;
    }
    
    private void IIIl1Il11l1Il111() {
        this.l1l11Il1l1l1llll1lI1I = null;
        this.IIIIlII1l11IIIIIlIll11Il1lI1l1 = null;
        this.lII1l1l1llII1llI = 0.0f;
        this.III11lIlIIll = null;
        if (!this.lIIIII1III1IIlII1lI111lIIll.isEnabled() || Aura.lIII11IlIIIlIIl1llllI11I.isEnabled() || !this.IlII11ll11llIll1IIlIll1ll() || (this.ll11111lI1I1111llIll != null && this.ll11111lI1I1111llIll.IIIIIllllllI1I1l111() == I1l11IIlIIIll1l1lI1II.I1llIll1l1lIIl && this.ll11111lI1I1111llIll.I1l1I111Il1l1111IIl1Il())) {
            return;
        }
        final int n = this.I1lIlIllIl1I11I1() ? -2 : this.Ill1I1I111IIlI();
        if (n == -1 || (n != -2 && !this.l1I1IllI11III11llIlIl1Ill())) {
            return;
        }
        this.II1llI11Il1lI1l11I111IllllI111();
        if (this.l1l11Il1l1l1llll1lI1I == null) {
            this.ll1I1111lII11llI();
        }
        if (this.l1l11Il1l1l1llll1lI1I == null) {
            return;
        }
        this.lIII1Il1lllIlIIII1I = CrystalAura.GC.player.age;
        if (n != -2) {
            this.ClientTickEvent(n);
        }
        if (n != -2 || CrystalAura.GC.player.getAttackCooldownProgress(0.5f) < 0.9f) {
            this.l1l11Il1l1l1llll1lI1I = null;
            this.IIIIlII1l11IIIIIlIll11Il1lI1l1 = null;
            this.III11lIlIIll = null;
            return;
        }
        final EndCrystalEntity iii11lIlIIll = this.III11lIlIIll;
        if (this.lII1l1l1llII1llI > 0.0f && (iii11lIlIIll == null || !iii11lIlIIll.isAlive() || iii11lIlIIll.getEntityWorld() != CrystalAura.GC.world)) {
            this.l1l11Il1l1l1llll1lI1I = null;
            this.IIIIlII1l11IIIIIlIll11Il1lI1l1 = null;
            this.III11lIlIIll = null;
            this.lII1l1l1llII1llI = 0.0f;
            return;
        }
        if (this.lII1l1l1llII1llI > 0.0f) {
            this.lllI1I1lllI.removeIf(liiIlI1III1 -> liiIlI1III1.I1llllII1I() == endCrystalEntity);
            this.Il1IIIIll1Il1I1llIl = (this.lllI1I1lllI.isEmpty() ? null : this.lllI1I1lllI.getFirst());
            if (this.Illl1IllllIllIllII()) {
                this.Ill111lllI1lI1l1IIIl1.II1Il11l111II11IIl("COMBO", "\u043f\u043b\u0430\u043d \u0443\u0434\u0430\u0440\u0430 \u043c\u0435\u0447\u043e\u043c \u043f\u043e %s: \u043a\u0440\u0438\u0441\u0442\u0430\u043b\u043b \u043d\u0430 \u043f\u0438\u043a\u0435 \u043f\u043e\u0434\u043b\u0451\u0442\u0430 \u0434\u0430\u0441\u0442 +%.1f", I1I1lI111lII1((Entity)this.l1l11Il1l1l1llll1lI1I), this.lII1l1l1llII1llI);
            }
        }
    }
    
    private boolean ll11I111lI1l() {
        return this.IIIl111II11l1IllI1Il1lIIl1l1lI.llIII1Il1l1l11lI1IlIIllII1() && !this.IIIl111II11l1IllI1Il1lIIl1l1lI.llIl1lllIlII1IIIII();
    }
    
    @EventTarget
    public void onAttackEntity(final AttackEntityEvent AttackEntityEvent) {
        if (AttackEntityEvent.l1I1l11llIIlIIl111l1lllI1I() == org.zenith.AttackEntityEvent.II1Il11l111II11IIl.I1l111l1ll11lIl1lIl) {
            final Entity i1l1lII1ll11II1lll11l1l1I = AttackEntityEvent.I1l1lII1ll11II1lll11l1l1I();
            if (i1l1lII1ll11II1lll11l1l1I instanceof final PlayerEntity playerEntity) {
                if (CrystalAura.GC.player != null && CrystalAura.GC.world != null && CrystalAura.GC.isOnThread()) {
                    final l1IIIIl1lII1IlIIIll1 l1IIIIl1lII1IlIIIll1 = this.I111111I11I1llI1Ill1l11l.get(playerEntity.getId());
                    final float l1lIlI1llI = this.l1lIlI1llI();
                    final float n = (l1IIIIl1lII1IlIIIll1 == null) ? -1.0f : this.II1Il11l111II11IIl(playerEntity, l1IIIIl1lII1IlIIIll1);
                    final boolean b = l1lIlI1llI > Math.max(0.0f, n);
                    if (l1IIIIl1lII1IlIIIll1 != null && b) {
                        l1IIIIl1lII1IlIIIll1.l1IIl11lI(CrystalAura.GC.player.age, l1lIlI1llI);
                        l1IIIIl1lII1IlIIIll1.I1lIIII1III1lIlIl1l(CrystalAura.GC.player.age + this.lIIIl111II11IlI111111llll1l1I(), l1lIlI1llI);
                    }
                    final Vec3d vec3d = (this.lIIIII1III1IIlII1lI111lIIll.isEnabled() && l1IIIIl1lII1IlIIIll1 != null && b) ? this.II1Il11l111II11IIl(playerEntity, l1IIIIl1lII1IlIIIll1.lIlI1Il11(), n < 0.0f) : null;
                    if (this.Illl1IllllIllIllII()) {
                        final l1Il1l1l11l ill111lllI1lI1l1IIIl1 = this.Ill111lllI1lI1l1IIIl1;
                        ++ill111lllI1lI1l1IIIl1.I11lIl11I1lllI1I1III1lI1;
                        this.Ill111lllI1lI1l1IIIl1.II1Il11l111II11IIl("SWORD", "\u0443\u0434\u0430\u0440 \u043f\u043e %s (hp %.1f) \u0432 %.2f \u0431, \u0441\u043f\u0440\u0438\u043d\u0442 %s, \u043a\u0443\u043b\u0434\u0430\u0443\u043d %.2f%s", I1I1lI111lII1((Entity)playerEntity), IIIlll111l111(playerEntity), playerEntity.distanceTo((Entity)CrystalAura.GC.player), CrystalAura.GC.player.isSprinting() ? "\u0434\u0430" : "\u043d\u0435\u0442", CrystalAura.GC.player.getAttackCooldownProgress(0.5f), b ? ((vec3d == null) ? ", \u043f\u043e\u0434\u043b\u0451\u0442\u0430 \u043d\u0435\u0442 (\u0446\u0435\u043b\u044c \u043d\u0435 \u043d\u0430 \u0437\u0435\u043c\u043b\u0435 / \u0432 i-frames)" : String.format(Locale.ROOT, ", \u043f\u043e\u0434\u043b\u0451\u0442 vy=%.2f, \u043f\u0438\u043d\u0433 \u0446\u0435\u043b\u0438 %range \u0442", vec3d.y, this.l11II1IIl1IIlIll1IIl(playerEntity))) : String.format(Locale.ROOT, ", \u0443\u0439\u0434\u0451\u0442 \u0432 i-frames (raw %.1f \u2264 %.1f) \u2014 \u043d\u0438 \u0443\u0440\u043e\u043d\u0430, \u043d\u0438 \u043f\u043e\u0434\u043b\u0451\u0442\u0430", l1lIlI1llI, n));
                    }
                    if (vec3d != null) {
                        l1IIIIl1lII1IlIIIll1.II1Il11l111II11IIl(CrystalAura.GC.player.age, this.lI1IlIl1I11II111l11l(playerEntity), vec3d, this.l11II1IIl1IIlIll1IIl(playerEntity));
                    }
                }
            }
        }
    }
    
    private float lIll1Il1lll111l11l1I1llllI(final Vec3d vec3d) {
        float max = 0.0f;
        for (final IIIlll111l111 iiIlll111l111 : this.llI1l1IIlIl1l) {
            max = Math.max(max, this.II1Il11l111II11IIl(iiIlll111l111, vec3d, 6.0f, iiIlll111l111.I11I1lI11l1lIll1I1llI1I11Ill(), null, null, this.lIIIl111II11IlI111111llll1l1I()));
        }
        return max;
    }
    
    private double Illl11llI1I1Il1l() {
        final EntityAttributeInstance attributeInstance = CrystalAura.GC.player.getAttributeInstance(EntityAttributes.ATTACK_DAMAGE);
        if (attributeInstance == null) {
            return 1.0;
        }
        double value = attributeInstance.getValue();
        if (attributeInstance.hasModifier(Item.BASE_ATTACK_DAMAGE_MODIFIER_ID)) {
            value -= II1Il11I11lIlII1I1l11lIlIIl1l(CrystalAura.GC.player.getMainHandStack());
        }
        return value;
    }
    
    private static boolean l1I1IlllIlI(final I1l11IIlIIIll1l1lI1II i1l11IIlIIIll1l1lI1II) {
        return i1l11IIlIIIll1l1lI1II == I1l11IIlIIIll1l1lI1II.Il11l1lI || i1l11IIlIIIll1l1lI1II == I1l11IIlIIIll1l1lI1II.IllI1IllIII1I || i1l11IIlIIIll1l1lI1II == I1l11IIlIIIll1l1lI1II.llIlIIllIlll1l1lll1l1I1l || i1l11IIlIIIll1l1lI1II == I1l11IIlIIIll1l1lI1II.IlII111lIIIll1Il1lIlll || i1l11IIlIIIll1l1lI1II == I1l11IIlIIIll1l1lI1II.I1llll1l1lI11I1ll;
    }
    
    private boolean Il11lI1IlI1lI1IIlIl() {
        if (this.PreRenderTickEvent(this.lIllII1l1I11l) <= 100) {
            return true;
        }
        for (final IIIlll111l111 iiIlll111l111 : this.llI1l1IIlIl1l) {
            if (iiIlll111l111.lII1111IlI1l1I1lI11ll().getMainHandStack().isOf(Items.END_CRYSTAL) || iiIlll111l111.lII1111IlI1l1I1lI11ll().getOffHandStack().isOf(Items.END_CRYSTAL)) {
                return true;
            }
        }
        return false;
    }
    
    private void IlI1l1IlII1I1l11l11IIlI1() {
        if (CrystalAura.GC.world == null) {
            return;
        }
        Vec3d vec3d;
        while ((vec3d = this.IIl1IlIIlI1I1I1I1II1II.poll()) != null) {
            if (vec3d != CrystalAura.lIIllIlIII1l11lI11lII111ll || !this.lIIlII1I11I1IIllI.isEmpty()) {
                if (lIIIllIIIlIl1l1I1111lI1II11.IllI1l1l1((World)CrystalAura.GC.world)) {
                    continue;
                }
                lIIIllIIIlIl1l1I1111lI1II11.l1I1IlllIlI((World)CrystalAura.GC.world);
                this.lIIlII1I11I1IIllI.clear();
                this.I1lI111lIl1111IIlIIIIII11l11 = 0;
                if (!this.Illl1IllllIllIllII()) {
                    continue;
                }
                this.Ill111lllI1lI1l1IIIl1.II1Il11l111II11IIl("ANCHOR", "\u0441\u0435\u0440\u0432\u0435\u0440 \u0441\u0442\u0430\u0432\u0438\u0442 \u044f\u043a\u043e\u0440\u0435\u043c \u0442\u043e\u0447\u043a\u0443 \u0432\u043e\u0437\u0440\u043e\u0436\u0434\u0435\u043d\u0438\u044f (%s) \u2014 \u0437\u0434\u0435\u0441\u044c \u044f\u043a\u043e\u0440\u044f \u043d\u0435 \u0432\u0437\u0440\u044b\u0432\u0430\u044e\u0442\u0441\u044f, \u0432\u044b\u043a\u043b\u044e\u0447\u0430\u0435\u043c \u0434\u043e \u0441\u043c\u0435\u043d\u044b \u043c\u0438\u0440\u0430", (vec3d == CrystalAura.lIIllIlIII1l11lI11lII111ll) ? "\u0441\u043e\u043e\u0431\u0449\u0435\u043d\u0438\u0435" : ("\u0437\u0432\u0443\u043a \u0432 " + IIIlll111l111(vec3d)));
            }
        }
        if (this.lIIlII1I11I1IIllI.isEmpty()) {
            return;
        }
        final int i = this.l1ll1lIl1llllll1() + 2;
        final Iterator<Map.Entry<Long, Integer>> iterator = this.lIIlII1I11I1IIllI.entrySet().iterator();
        while (iterator.hasNext()) {
            final Map.Entry entry = iterator.next();
            if (this.PreRenderTickEvent((int)entry.getValue()) <= i) {
                continue;
            }
            iterator.remove();
            final BlockPos fromLong = BlockPos.fromLong((long)entry.getKey());
            final BlockState blockState = CrystalAura.GC.world.getBlockState(fromLong);
            if (!blockState.isOf(Blocks.RESPAWN_ANCHOR)) {
                continue;
            }
            if ((int)blockState.get((Property)RespawnAnchorBlock.CHARGES) == 0) {
                continue;
            }
            ++this.I1lI111lIl1111IIlIIIIII11l11;
            if (this.Illl1IllllIllIllII()) {
                this.Ill111lllI1lI1l1IIIl1.II1Il11l111II11IIl("ANCHOR", "\u044f\u043a\u043e\u0440\u044c %s \u043d\u0435 \u0432\u0437\u043e\u0440\u0432\u0430\u043b\u0441\u044f \u0437\u0430 %range \u0442 (%range \u0438\u0437 %range) \u2014 \u0441\u0435\u0440\u0432\u0435\u0440 \u043d\u0435 \u043f\u0440\u0438\u043d\u044f\u043b \u043a\u043b\u0438\u043a", CaptchaLogger(fromLong), i, this.I1lI111lIl1111IIlIIIIII11l11, 2);
            }
            if (this.I1lI111lIl1111IIlIIIIII11l11 < 2) {
                continue;
            }
            this.I1lI111lIl1111IIlIIIIII11l11 = 0;
            this.IIl11l1Il11Il = CrystalAura.GC.player.age + this.lIl1I111lII1lI11II1l11Il11ll11;
            if (this.Illl1IllllIllIllII()) {
                this.Ill111lllI1lI1l1IIIl1.II1Il11l111II11IIl("ANCHOR", "\u043a\u043b\u0438\u043a\u0438 \u043f\u043e \u044f\u043a\u043e\u0440\u044f\u043c \u043d\u0435 \u043f\u0440\u043e\u0445\u043e\u0434\u044f\u0442 \u2014 \u044f\u043a\u043e\u0440\u044f \u043d\u0430 \u043f\u0430\u0443\u0437\u0435 %.1f \u0441", this.lIl1I111lII1lI11II1l11Il11ll11 / 20.0f);
            }
            this.lIl1I111lII1lI11II1l11Il11ll11 = Math.min(1200, this.lIl1I111lII1lI11II1l11Il11ll11 * 2);
        }
    }
    
    private String lllIlI1II1() {
        final IIIlll111l111 iiIlll111l111 = this.llI1l1IIlIl1l.getFirst();
        return String.format(Locale.ROOT, "\u0446\u0435\u043b\u044c %s \u0432 %.1f \u0431; \u043f\u0440\u0435\u0441\u0435\u0442 %s, \u0434\u0430\u043b\u044c\u043d\u043e\u0441\u0442\u044c \u0443\u0441\u0442\u0430\u043d\u043e\u0432\u043a\u0438 %.2f / \u0443\u0434\u0430\u0440\u0430 %.2f, \u0434\u0435\u0439\u0441\u0442\u0432\u0438\u0439 %range, \u043f\u0438\u043d\u0433 %range \u0442\u0438\u043a\u043e\u0432", I1I1lI111lII1((Entity)iiIlll111l111.lII1111IlI1l1I1lI11ll()), iiIlll111l111.llIIl1lI1I1I111lIllIIl1II().distanceTo(CrystalAura.GC.player.getEntityPos()), this.l1Il111lIIlIIIII.get(), this.ll1ll1I1lIIII11IlI11l1lIIllll(), this.II11ll1I(), this.IIIl111II11l1IllI1Il1lIIl1l1lI.Illll1Illl1lll111II1lIIl(), this.Il1II11II1lIIII11I1lII1l);
    }
    
    private boolean II1Il11l111II11IIl(final lIIIlI1III1 liiIlI1III1, final int n) {
        return !this.lI1lIlllIl1l1lI1.isEnabled() || liiIlI1III1.III1II1lIIIIl1() > 4.0f || liiIlI1III1.I1II1II1III11Il1() == null || liiIlI1III1.III1II1lIIIIl1() >= IIIlll111l111(liiIlI1III1.I1II1II1III11Il1()) || this.lIIIllIlllI1IIllllII1 >= this.I1lI1Il1Il1111IllI.IlIIl1IIl1IlI1IIl1Il1() || this.PreRenderTickEvent(this.l1I1Illll1II1111II11lIII1) >= 10;
    }
    
    private void lIl11l1I11I1I() {
        Packet packet;
        while ((packet = this.II1l111IlII1lIl.poll()) != null) {
            if (!this.Illl1IllllIllIllII()) {
                continue;
            }
            if (packet instanceof final EntityDamageS2CPacket entityDamageS2CPacket) {
                final Entity entityById = CrystalAura.GC.world.getEntityById(entityDamageS2CPacket.entityId());
                final Entity entity = (entityDamageS2CPacket.sourceCauseId() >= 0) ? CrystalAura.GC.world.getEntityById(entityDamageS2CPacket.sourceCauseId()) : null;
                final String idAsString = entityDamageS2CPacket.sourceType().getIdAsString();
                if (entityById == CrystalAura.GC.player) {
                    this.Ill111lllI1lI1l1IIIl1.II1Il11l111II11IIl("HURT", "\u043f\u043e \u043d\u0430\u043c: %s \u043e\u0442 %s%s", idAsString, I1I1lI111lII1(entity), entityDamageS2CPacket.sourcePosition().map(vec3d -> " \u0438\u0437 " + IIIlll111l111(vec3d) + String.format(Locale.ROOT, " (%.1f \u0431)", vec3d.distanceTo(CrystalAura.GC.player.getEntityPos()))).orElse(""));
                }
                else {
                    if (!(entityById instanceof PlayerEntity)) {
                        continue;
                    }
                    final PlayerEntity playerEntity = (PlayerEntity)entityById;
                    if (!this.I1l11IIlIIIll1l1lI1II((Entity)playerEntity)) {
                        continue;
                    }
                    this.Ill111lllI1lI1l1IIIl1.II1Il11l111II11IIl("HIT", "\u043f\u043e \u0446\u0435\u043b\u0438 %s: %s \u043e\u0442 %s, hp %.1f", I1I1lI111lII1((Entity)playerEntity), idAsString, (entity == CrystalAura.GC.player) ? "\u043d\u0430\u0441" : I1I1lI111lII1(entity), IIIlll111l111(playerEntity));
                }
            }
            else if (packet instanceof final EntityAnimationS2CPacket entityAnimationS2CPacket) {
                final Entity entityById2 = CrystalAura.GC.world.getEntityById(entityAnimationS2CPacket.getEntityId());
                if (!(entityById2 instanceof PlayerEntity)) {
                    continue;
                }
                final PlayerEntity playerEntity2 = (PlayerEntity)entityById2;
                if (!this.I1l11IIlIIIll1l1lI1II((Entity)playerEntity2) || (entityAnimationS2CPacket.getAnimationId() != 0 && entityAnimationS2CPacket.getAnimationId() != 3)) {
                    continue;
                }
                this.Ill111lllI1lI1l1IIIl1.II1Il11l111II11IIl("ENEMY", "%s \u0432\u0437\u043c\u0430\u0445 %s \u0440\u0443\u043a\u043e\u0439, \u0432 \u0440\u0443\u043a\u0435 %s, \u0434\u0438\u0441\u0442 %.1f", I1I1lI111lII1((Entity)playerEntity2), (entityAnimationS2CPacket.getAnimationId() == 0) ? "\u043f\u0440\u0430\u0432\u043e\u0439" : "\u043b\u0435\u0432\u043e\u0439", Ill111IlI11l(playerEntity2.getMainHandStack().getItem()), playerEntity2.distanceTo((Entity)CrystalAura.GC.player));
            }
            else {
                if (!(packet instanceof EntityEquipmentUpdateS2CPacket)) {
                    continue;
                }
                final EntityEquipmentUpdateS2CPacket entityEquipmentUpdateS2CPacket = (EntityEquipmentUpdateS2CPacket)packet;
                final Entity entityById3 = CrystalAura.GC.world.getEntityById(entityEquipmentUpdateS2CPacket.getEntityId());
                if (!(entityById3 instanceof PlayerEntity)) {
                    continue;
                }
                final PlayerEntity playerEntity3 = (PlayerEntity)entityById3;
                if (!this.I1l11IIlIIIll1l1lI1II((Entity)playerEntity3)) {
                    continue;
                }
                final StringBuilder sb = new StringBuilder();
                entityEquipmentUpdateS2CPacket.getEquipmentList().forEach(pair -> sb2.append((char)32).append(((EquipmentSlot)pair.getFirst()).getName()).append((char)61).append(((ItemStack)pair.getSecond()).isEmpty() ? "\u043f\u0443\u0441\u0442\u043e" : (Ill111IlI11l(((ItemStack)pair.getSecond()).getItem()) + "x" + ((ItemStack)pair.getSecond()).getCount())));
                this.Ill111lllI1lI1l1IIIl1.II1Il11l111II11IIl("ENEMY", "%s \u0441\u043c\u0435\u043d\u0438\u043b \u044d\u043a\u0438\u043f\u0438\u0440\u043e\u0432\u043a\u0443:%s", I1I1lI111lII1((Entity)playerEntity3), sb);
            }
        }
    }
    
    private boolean l1I1IlllIlI(final BlockPos blockPos, final int n) {
        final Integer n2 = this.lIIlIIIIll11l11II1II.get(blockPos.asLong());
        return n2 != null && n2 >= n;
    }
    
    private Rotation IlI1l11I1I11IlI1I() {
        if (this.l11l1II11llII11III1Illll1 != null) {
            return this.l11l1II11llII11III1Illll1;
        }
        final Rotation i1IllIIlI1lI1111IllI = CrystalAura.GA.I1IllIIlI1lI1111IllI();
        return (i1IllIIlI1lI1111IllI == null) ? new Rotation(CrystalAura.GC.player.getYaw(), CrystalAura.GC.player.getPitch()) : i1IllIIlI1lI1111IllI;
    }
    
    private static boolean IIlIlll11I1III1IIlIl111111ll(final ItemStack itemStack) {
        return itemStack.isOf(Items.RESPAWN_ANCHOR) || itemStack.isOf(Items.GLOWSTONE);
    }
    
    private void II1Il11l111II11IIl(final List<l1IIl11lI> list, final BlockPos blockPos, final I1l11IIlIIIll1l1lI1II i1l11IIlIIIll1l1lI1II, final Vec3d vec3d, final float n, final BlockPos blockPos2, final BlockPos blockPos3, final float n2) {
        this.II1Il11l111II11IIl(list, blockPos, i1l11IIlIIIll1l1lI1II, vec3d, n, blockPos2, blockPos3, n2, 0);
    }
    
    private lIIIlI1III1 II1Il11l111II11IIl(final Rotation iii1I1III11II11llllIlII, final EndCrystalEntity endCrystalEntity, final double n) {
        final int n2 = this.l1IIIII1l111l11IIllI1Il1 - CrystalAura.GC.player.age;
        if (n2 > 0 && n2 <= 600) {
            return null;
        }
        final double ll1ll1I1lIIII11IlI11l1lIIllll = this.ll1ll1I1lIIII11IlI11l1lIIllll();
        final Box box = (this.lII1I1l1ll11IlIlI != null) ? this.lII1I1l1ll11IlIlI : CrystalAura.GC.player.getBoundingBox();
        lIIIlI1III1 liiIlI1III1 = null;
        BlockPos blockPos = null;
        int n3 = 0;
        final Set<BlockPos> l1ll11111lIlIIIIllIl1IllI1l = this.l1ll11111lIlIIIIllIl1IllI1l();
        final Iterator<IIIlll111l111> iterator = this.llI1l1IIlIl1l.iterator();
        while (iterator.hasNext()) {
            final Box i11I1lI11l1lIll1I1llI1I11Ill = iterator.next().I11I1lI11l1lIll1I1llI1I11Ill();
            final int floor = MathHelper.floor(i11I1lI11l1lIll1I1llI1I11Ill.minY + 0.001);
            final int floor2 = MathHelper.floor(i11I1lI11l1lIll1I1llI1I11Ill.minX + 0.001);
            final int floor3 = MathHelper.floor(i11I1lI11l1lIll1I1llI1I11Ill.maxX - 0.001);
            final int floor4 = MathHelper.floor(i11I1lI11l1lIll1I1llI1I11Ill.minZ + 0.001);
            final int floor5 = MathHelper.floor(i11I1lI11l1lIll1I1llI1I11Ill.maxZ - 0.001);
            for (int i = floor; i <= floor + 1; ++i) {
                for (int j = floor2 - 1; j <= floor3 + 1; ++j) {
                    for (int k = floor4 - 1; k <= floor5 + 1; ++k) {
                        final boolean b = j >= floor2 && j <= floor3 && k >= floor4 && k <= floor5;
                        final boolean b2 = (j < floor2 || j > floor3) && (k < floor4 || k > floor5);
                        if (!b) {
                            if (!b2) {
                                final BlockPos blockPos2 = new BlockPos(j, i, k);
                                final BlockState blockState = CrystalAura.GC.world.getBlockState(blockPos2);
                                if (!l1ll11111lIlIIIIllIl1IllI1l.contains(blockPos2) && !blockState.isReplaceable() && !lIIl11l111lIIl1ll(blockState) && blockState.getHardness((BlockView)CrystalAura.GC.world, blockPos2) >= 0.0f) {
                                    if (blockState.getBlock().getBlastResistance() <= 9.0f) {
                                        for (int tracers = -2; tracers <= 2; ++tracers) {
                                            for (int n4 = -2; n4 <= 2; ++n4) {
                                                for (int n5 = -2; n5 <= 0; ++n5) {
                                                    final BlockPos add = blockPos2.add(tracers, n5, n4);
                                                    if (lIIl11l111lIIl1ll(CrystalAura.GC.world.getBlockState(add)) && !this.I1l1llll1llIlIl1II11II(add) && !this.Ill11l1Ill1lIlIIII111lIIll.containsKey(add.asLong()) && l1I1IlllIlI(this.I111IIl1l1l, new Box(add)) <= ll1ll1I1lIIII11IlI11l1lIIllll * ll1ll1I1lIIII11IlI11l1lIIllll && l1I1IlllIlI(this.I111IIl1l1l, NetRegionManager(add)) <= n * n) {
                                                        if (this.l1I1IlllIlI(add, (Entity)endCrystalEntity)) {
                                                            final Vec3d CloudAvatarApi = CloudAvatarApi(add);
                                                            if (this.l1I1IlllIlI(CloudAvatarApi, blockPos2)) {
                                                                if (++n3 <= 48) {
                                                                    final float ii1Il11l111II11IIl = this.I11llIll11III1lI.II1Il11l111II11IIl(CloudAvatarApi, 6.0f, (LivingEntity)CrystalAura.GC.player, box, null, null);
                                                                    if (ii1Il11l111II11IIl <= this.IIl1l1llIlIll11II11I1.IlIIl1IIl1IlI1IIl1Il1() && ii1Il11l111II11IIl < this.l1III11lIIlII1Il1IlIl() && this.lIllllII11IIIll11I(ii1Il11l111II11IIl)) {
                                                                        if (!this.lIIIlI1III1(CloudAvatarApi)) {
                                                                            final l11II1IIl1IIlIll1IIl ii1Il11l111II11IIl2 = this.II1Il11l111II11IIl(CloudAvatarApi, 6.0f, null, null, false);
                                                                            if (ii1Il11l111II11IIl2 == null || !ii1Il11l111II11IIl2.I1l1I111Il1l1111IIl1Il()) {
                                                                                final l11II1IIl1IIlIll1IIl ii1Il11l111II11IIl3 = this.II1Il11l111II11IIl(CloudAvatarApi, 6.0f, blockPos2, null, false, this.I1I1111lIIlIII111IlI1IlII1ll11() + 1);
                                                                                if (ii1Il11l111II11IIl3 != null) {
                                                                                    if (ii1Il11l111II11IIl3.I1l1I111Il1l1111IIl1Il()) {
                                                                                        final float n6 = ii1Il11l111II11IIl3.value() - 4.0f;
                                                                                        if (liiIlI1III1 == null || n6 > liiIlI1III1.l1111l1l1l111()) {
                                                                                            final Rotation ii1Il11l111II11IIl4 = this.II1Il11l111II11IIl(I1l11IIlIIIll1l1lI1II.Il11l1lI, add, this.I111IIl1l1l, iii1I1III11II11llllIlII);
                                                                                            if (ii1Il11l111II11IIl4 != null) {
                                                                                                liiIlI1III1 = new lIIIlI1III1(I1l11IIlIIIll1l1lI1II.Il11l1lI, null, add.toImmutable(), ii1Il11l111II11IIl4, ii1Il11l111II11IIl3.III1II1lIIIIl1(), ii1Il11l111II11IIl, n6, true, ii1Il11l111II11IIl3.I1II1II1III11Il1());
                                                                                                blockPos = blockPos2;
                                                                                            }
                                                                                        }
                                                                                    }
                                                                                }
                                                                            }
                                                                        }
                                                                    }
                                                                }
                                                            }
                                                        }
                                                    }
                                                }
                                            }
                                        }
                                    }
                                }
                            }
                        }
                    }
                }
            }
        }
        if (liiIlI1III1 != null) {
            if (this.IlI11lI1I1Il1l1I1llI11l1l.put(liiIlI1III1.pos().asLong(), blockPos) == null && this.Illl1IllllIllIllII()) {
                this.Ill111lllI1lI1l1IIIl1.II1Il11l111II11IIl("BLAST", "\u0446\u0435\u043b\u044c \u0437\u0430\u043a\u0440\u044b\u0442\u0430 %s \u2014 \u043a\u0440\u0438\u0441\u0442\u0430\u043b\u043b\u043e\u043c \u043d\u0430 %s \u0441\u043d\u043e\u0441\u0438\u043c \u0443\u043a\u0440\u044b\u0442\u0438\u0435, \u0441\u043b\u0435\u0434\u0443\u044e\u0449\u0438\u0439 \u0434\u0430\u0441\u0442 %.1f \u043f\u043e %s", CaptchaLogger(blockPos), CaptchaLogger(liiIlI1III1.pos()), liiIlI1III1.III1II1lIIIIl1(), I1I1lI111lII1((Entity)liiIlI1III1.I1II1II1III11Il1()));
            }
            this.l1I1IlllIlI(liiIlI1III1);
        }
        return liiIlI1III1;
    }
    
    private void l1l1l11ll1IllIlI1l111I() {
        this.I111IlI1l11l1llIl1lI1llIlIl = 0L;
        this.I1l1l11ll1lllIll111lIIlll111 = 0L;
        this.ll1II1II1I1111l11 = Integer.MIN_VALUE;
        this.I1I1IlI11l = Integer.MIN_VALUE;
        this.lII1IIllI111I1III1Ill1I.clear();
        this.lIlIlII1lI1I1I1l1Il1I1Il1l1.clear();
        this.ll1I1lllI1111111.clear();
        this.II1lIllIlll1lIlIII11l1II.clear();
        this.lll1lllII1lIIIllI1IIlIl1lllll.clear();
        this.lIlI1I11II11II1lI11l1llIIl1l = Integer.MIN_VALUE;
        this.Illl1IlIlIlllI1llI = 0;
        this.I1I111llII1IIlll11I = null;
        this.IlIll1IlIIl1IIIlI1I1l.clear();
        this.l1I1I1lllIIlllIl1IlllIl11II.clear();
        this.lIIl11l1lIl1 = -1;
        this.Illll11Il1lllII = null;
        this.l1lIIIIll1 = Integer.MIN_VALUE;
        this.lI1l111III11III1111I1.clear();
        this.Il1IlIl1IlI1l11Illl1I1.clear();
        this.l1l11lI1lIIlI.clear();
    }
    
    private boolean Il1lI1l1I1II1I1IIIllI(final Vec3d vec3d, final BlockPos blockPos) {
        return false;
    }
    
    private static String Ill111IlI11l(final Item item) {
        return item.toString();
    }
    
    private void l1IIlllI1lllI() {
        this.lI11II1II11l11lI111ll.clear();
        this.lI1IllIllIl1IIlI1II.clear();
        this.IlII1lIlll1Il1I1 = -1.0f;
        this.ll1l11II1IllIllII1 = 0L;
        this.l1II1lll1l11I11lI1l1Ill1Il11I = -1;
    }
    
    private lIIIlI1III1 ItemFilter(final Rotation iii1I1III11II11llllIlII) {
        final Item i1IlIl1lII1I = this.I1IlIl1lII1I();
        if (i1IlIl1lII1I == null) {
            return null;
        }
        final Set<BlockPos> l1ll11111lIlIIIIllIl1IllI1l = this.l1ll11111lIlIIIIllIl1IllI1l();
        for (final BlockPos blockPos : l1ll11111lIlIIIIllIl1IllI1l) {
            if (this.l11l1l11I1I11.containsKey(blockPos.asLong()) && CrystalAura.GC.world.getBlockState(blockPos).isReplaceable()) {
                if (this.I1I1lI111lII1(blockPos)) {
                    continue;
                }
                if (!this.NbtItemFilter(blockPos)) {
                    this.II1Il11l111II11IIl(blockPos, iii1I1III11II11llllIlII);
                }
                else {
                    final Rotation ii1Il11l111II11IIl = this.II1Il11l111II11IIl(I1l11IIlIIIll1l1lI1II.I1llIll1l1lIIl, blockPos, this.I111IIl1l1l, iii1I1III11II11llllIlII);
                    if (ii1Il11l111II11IIl != null) {
                        this.l1l11IIllIlIlIllI = i1IlIl1lII1I;
                        this.II1llI1l1l.put(blockPos.asLong(), i1IlIl1lII1I);
                        return new lIIIlI1III1(I1l11IIlIIIll1l1lI1II.I1llIll1l1lIIl, null, blockPos.toImmutable(), ii1Il11l111II11IIl, 0.0f, 0.0f, 100.0f, true, this.I1lI1ll1lII1II1l1Il1IlIll1());
                    }
                    continue;
                }
            }
        }
        lIIIlI1III1 liiIlI1III1 = null;
        for (final BlockPos blockPos2 : l1ll11111lIlIIIIllIl1IllI1l) {
            final Integer n = this.IIIlI1I1lIlI1l1llII.get(blockPos2.asLong());
            if (n != null) {
                if (CrystalAura.GC.world.getBlockState(blockPos2).isReplaceable()) {
                    continue;
                }
                if (n >= 6 && this.lI1I1IlIll1lI111I1l == null) {
                    this.lI1I1IlIll1lI111I1l = this.lIIIlI1III1(blockPos2);
                }
                for (final Direction direction : Direction.Type.HORIZONTAL) {
                    final BlockPos offset = blockPos2.offset(direction);
                    if (!l1ll11111lIlIIIIllIl1IllI1l.contains(offset) && this.lIll1Il1lll111l11l1I1llllI(blockPos2.offset(direction.getOpposite())) && CrystalAura.GC.world.isAir(offset) && lIIl11l111lIIl1ll(CrystalAura.GC.world.getBlockState(offset.down())) && !this.I1l1llll1llIlIl1II11II(offset) && this.NbtItemFilter(offset)) {
                        if (this.I1I1lI111lII1(offset)) {
                            continue;
                        }
                        final Rotation ii1Il11l111II11IIl2 = this.II1Il11l111II11IIl(I1l11IIlIIIll1l1lI1II.I1llIll1l1lIIl, offset, this.I111IIl1l1l, iii1I1III11II11llllIlII);
                        if (ii1Il11l111II11IIl2 == null) {
                            continue;
                        }
                        final boolean b = n >= 7;
                        if (liiIlI1III1 != null && (!b || liiIlI1III1.I1l1I111Il1l1111IIl1Il())) {
                            continue;
                        }
                        this.l1l11IIllIlIlIllI = i1IlIl1lII1I;
                        liiIlI1III1 = new lIIIlI1III1(I1l11IIlIIIll1l1lI1II.I1llIll1l1lIIl, null, offset.toImmutable(), ii1Il11l111II11IIl2, 0.0f, 0.0f, 50.0f + n, b, this.I1lI1ll1lII1II1l1Il1IlIll1());
                    }
                }
            }
        }
        if (liiIlI1III1 != null) {
            this.II1llI1l1l.put(liiIlI1III1.pos().asLong(), i1IlIl1lII1I);
        }
        if (liiIlI1III1 != null && this.Illl1IllllIllIllII() && liiIlI1III1.pos().asLong() != this.lIIl1I111I11I1ll111II) {
            this.lIIl1I111I11I1ll111II = liiIlI1III1.pos().asLong();
            this.Ill111lllI1lI1l1IIIl1.II1Il11l111II11IIl("ANTIMINE", "\u0437\u0430\u043a\u0440\u044b\u0432\u0430\u0435\u043c city-\u0441\u043f\u043e\u0442 %s%s", CaptchaLogger(liiIlI1III1.pos()), liiIlI1III1.I1l1I111Il1l1111IIl1Il() ? " \u0441\u0440\u043e\u0447\u043d\u043e" : "");
        }
        return liiIlI1III1;
    }
    
    private void l1l1I1I1II1Il1l1lI(final boolean b) {
        this.II1Il11l111II11IIl(b, false);
    }
    
    private double ll1ll1I1lIIII11IlI11l1lIIllll() {
        return Math.max(1.0, Math.min(Math.min(this.IIIl111II11l1IllI1Il1lIIl1l1lI.l1111I11II1I1lI1llI1(), (CrystalAura.GC.player == null) ? ((double)this.IIIl111II11l1IllI1Il1lIIl1l1lI.l1111I11II1I1lI1llI1()) : (CrystalAura.GC.player.getAttributeValue(EntityAttributes.BLOCK_INTERACTION_RANGE) + (this.IIIl111II11l1IllI1Il1lIIl1l1lI.llIII1Il1l1l11lI1IlIIllII1() ? 0.0 : 1.0))), this.lI1l11lIII1) - 0.029999999329447746);
    }
    
    private void II1Il11l111II11IIl(final List<l1IIl11lI> list, final BlockPos blockPos, final BlockState blockState, final Set<Long> set, final EndCrystalEntity endCrystalEntity, final Vec3d vec3d, final double n) {
        if (blockState.isReplaceable() || this.lII1Il1l1l.containsKey(blockPos.asLong())) {
            return;
        }
        final int l1I1IlllIlI = this.l1I1IlllIlI(blockPos, blockState);
        if (l1I1IlllIlI <= 0) {
            return;
        }
        final float n2 = this.II1Il11l111II11IIl(blockPos, l1I1IlllIlI) + (this.l1I1IIl111Il1l1l(blockPos) ? 1.0f : 0.0f);
        final BlockPos down = blockPos.down();
        if (lIIl11l111lIIl1ll(CrystalAura.GC.world.getBlockState(down)) && this.II1Il11l111II11IIl(l1I1lI1I11(down), (Entity)endCrystalEntity) && l1I1IlllIlI(vec3d, NetRegionManager(down)) <= n * n) {
            this.II1Il11l111II11IIl(list, blockPos, I1l11IIlIIIll1l1lI1II.ll1I1IIl111llIIl1lIllII1I11l1, CloudAvatarApi(down), 6.0f, blockPos, null, n2, l1I1IlllIlI);
        }
        final Iterator iterator = Direction.Type.HORIZONTAL.iterator();
        while (iterator.hasNext()) {
            final BlockPos offset = blockPos.offset((Direction)iterator.next());
            if (set.contains(offset.asLong())) {
                continue;
            }
            final BlockPos down2 = offset.down();
            if (!lIIl11l111lIIl1ll(CrystalAura.GC.world.getBlockState(down2)) || !CrystalAura.GC.world.isAir(offset) || !this.l1I1IlllIlI(down2, (Entity)endCrystalEntity) || l1I1IlllIlI(vec3d, NetRegionManager(down2)) > n * n) {
                continue;
            }
            this.II1Il11l111II11IIl(list, blockPos, I1l11IIlIIIll1l1lI1II.ll1I1IIl111llIIl1lIllII1I11l1, CloudAvatarApi(down2), 6.0f, blockPos, null, n2 - 1.0f, l1I1IlllIlI);
        }
    }
    
    private void IllI1l1l1(final List<MojangApi> list, final boolean b) {
        if (!this.I1I11I1l1lI1llIl1III()) {
            return;
        }
        final JsonArray jsonArray = new JsonArray();
        for (int n = 0; n < list.size() && n < 8; ++n) {
            final MojangApi MojangApi = list.get(n);
            final JsonObject illI1l1l1 = IllI1l1l1("base", CaptchaLogger(MojangApi.IlIl1II11l1III1IlIIl1l1II()));
            illI1l1l1.addProperty("dmg", (Number)round(MojangApi.III1II1lIIIIl1()));
            if (MojangApi.Illl1IIIIIl1lIl() != null) {
                illI1l1l1.addProperty("opensAfterMining", CaptchaLogger(MojangApi.Illl1IIIIIl1lIl()));
            }
            jsonArray.add((JsonElement)illI1l1l1);
        }
        this.ll11lII1I11ll1I1.add("dangers", (JsonElement)jsonArray);
        this.ll11lII1I11ll1I1.addProperty("dangerUrgent", Boolean.valueOf(b));
    }
    
    private boolean l1I1IllI11III11llIlIl1Ill() {
        return this.ll1IlllI1l() && !this.lIll1IIlI1IIIlI() && this.lIlI1I1l11111llIlllII1 == -1 && this.IlIIlI11l11ll1IlIIIlIlI1 == null;
    }
    
    @EventTarget
    public void onPacket2(final PacketEvent PacketEvent) {
        final Packet<?> lii11l1II11lllI111I1l1I1l1 = PacketEvent.lII11l1II11lllI111I1l1I1l1();
        if (PacketEvent.l1IlIl1lllllllI1l1()) {
            if (lii11l1II11lllI111I1l1I1l1 instanceof final PlayerInteractBlockC2SPacket playerInteractBlockC2SPacket) {
                final long nanoTime = System.nanoTime();
                if (this.lI1IllIllIl1IIlI1II.size() > 32) {
                    this.lI1IllIllIl1IIlI1II.values().removeIf(n3 -> n2 - n3 > 2000000000L);
                }
                this.lI1IllIllIl1IIlI1II.putIfAbsent(playerInteractBlockC2SPacket.getBlockHitResult().getBlockPos().asLong(), nanoTime);
            }
            else if (lii11l1II11lllI111I1l1I1l1 instanceof final PlayerActionC2SPacket playerActionC2SPacket) {
                this.II1Il11l111II11IIl(playerActionC2SPacket);
            }
            return;
        }
        if (!PacketEvent.Ill1ll1I11l1lllIIl()) {
            return;
        }
        if (lii11l1II11lllI111I1l1I1l1 instanceof final EntityDamageS2CPacket entityDamageS2CPacket) {
            final ClientPlayerEntity player = CrystalAura.GC.player;
            if (player == null) {
                return;
            }
            final int age = ((PlayerEntity)player).age;
            if (this.lI11II1II11l11lI111ll.size() > 64) {
                this.lI11II1II11l11lI111ll.values().removeIf(i1lIIII1III1lIlIl1l -> !i1lIIII1III1lIlIl1l.EventEntityHitBox(n4));
            }
            this.lI11II1II11l11lI111ll.put(entityDamageS2CPacket.entityId(), new I1lIIII1III1lIlIl1l((RegistryEntry<DamageType>)entityDamageS2CPacket.sourceType(), entityDamageS2CPacket.sourceCauseId(), age));
        }
        else if (lii11l1II11lllI111I1l1I1l1 instanceof final BlockUpdateS2CPacket blockUpdateS2CPacket) {
            if (!this.lI1IllIllIl1IIlI1II.isEmpty()) {
                final Long n = this.lI1IllIllIl1IIlI1II.remove(blockUpdateS2CPacket.getPos().asLong());
                if (n != null) {
                    this.ll1lI11I11l1Il1II((System.nanoTime() - n) / 1000000.0f);
                }
            }
        }
    }
    
    private boolean IIl1IllI1I1Il1() {
        return this.Illl11llI1I1Il1l() <= 0.0;
    }
    
    private int Il111l11l1() {
        final long nanoTime = System.nanoTime();
        if (!this.lI1IllIllIl1IIlI1II.isEmpty()) {
            this.lI1IllIllIl1IIlI1II.values().removeIf(n2 -> n - n2 > 2000000000L);
        }
        final float ilII1lIlll1Il1I1 = this.IlII1lIlll1Il1I1;
        if (ilII1lIlll1Il1I1 >= 0.0f && nanoTime - this.ll1l11II1IllIllII1 < 30000000000L) {
            final int round = Math.round(ilII1lIlll1Il1I1);
            if (this.l1II1lll1l11I11lI1l1Ill1Il11I < 0 || Math.abs(round - this.l1II1lll1l11I11lI1l1Ill1Il11I) > 10) {
                this.l1II1lll1l11I11lI1l1Ill1Il11I = round;
            }
            return this.l1II1lll1l11I11lI1l1Ill1Il11I;
        }
        if (CrystalAura.GC.getNetworkHandler() == null) {
            return 0;
        }
        final PlayerListEntry playerListEntry = CrystalAura.GC.getNetworkHandler().getPlayerListEntry(CrystalAura.GC.player.getUuid());
        return (playerListEntry == null) ? 0 : Math.max(0, playerListEntry.getLatency());
    }
    
    private Rotation II1Il11l111II11IIl(final I1l11IIlIIIll1l1lI1II i1l11IIlIIIll1l1lI1II, final BlockPos blockPos, final Vec3d vec3d, final Rotation iii1I1III11II11llllIlII) {
        return switch (i1l11IIlIIIll1l1lI1II.ordinal()) {
            default -> throw new MatchException(null, null);
            case 1 -> this.II1Il11l111II11IIl(blockPos, NetRegionManager(blockPos), vec3d, iii1I1III11II11llllIlII);
            case 3,  6,  7 -> this.II1Il11l111II11IIl(blockPos, null, vec3d, iii1I1III11II11llllIlII);
            case 2,  4,  5 -> this.II1Il11l111II11IIl(blockPos, vec3d, iii1I1III11II11llllIlII);
            case 0 -> null;
        };
    }
    
    private boolean I1I11lIII111lIll1(final int n) {
        return this.I1lIIII1III1lIlIl1l(n, false) || this.Ill1I111I1l1(n);
    }
    
    private boolean lll11llI1llIllllI1l11() {
        final lIIIlI1III1 ll11111lI1I1111llIll = this.ll11111lI1I1111llIll;
        return ll11111lI1I1111llIll != null && this.llIl1IlIl111lI1I1I11l1 != null && lIIl11l111lIIl1ll(ll11111lI1I1111llIll.IIIIIllllllI1I1l111()) && ll11111lI1I1111llIll.pos().equals((Object)this.llIl1IlIl111lI1I1I11l1);
    }
    
    private float l1III11lIIlII1Il1IlIl() {
        if (!this.l1lIllll11Il1III1111lIlI11I1.isEnabled()) {
            return Float.MAX_VALUE;
        }
        return Math.max(0.0f, CrystalAura.GC.player.getHealth() + CrystalAura.GC.player.getAbsorptionAmount() - 2.0f);
    }
    
    private boolean II1Il11l111II11IIl(final Vec3d vec3d, final Rotation iii1I1III11II11llllIlII, final double n) {
        if (this.II1llll1I1llIlllI == null || this.II1llll1I1llIlllI.contains(vec3d)) {
            return false;
        }
        final Optional raycast = this.II1llll1I1llIlllI.raycast(vec3d, vec3d.add(iii1I1III11II11llllIlII.Il1I1llIIIlIlIllllllIIIlI1().multiply(this.II11ll1I())));
        return raycast.isEmpty() || ((Vec3d)raycast.get()).squaredDistanceTo(vec3d) >= n * n;
    }
    
    private static Vec3d II1Il11l111II11IIl(final Box box, final Direction direction, double clamp, double clamp2) {
        clamp = MathHelper.clamp(clamp, 0.05, 0.95);
        clamp2 = MathHelper.clamp(clamp2, 0.05, 0.95);
        final double lerp = MathHelper.lerp(clamp, box.minX, box.maxX);
        final double lerp2 = MathHelper.lerp(clamp2, box.minY, box.maxY);
        final double lerp3 = MathHelper.lerp(clamp2, box.minZ, box.maxZ);
        final double lerp4 = MathHelper.lerp(clamp, box.minZ, box.maxZ);
        return switch (CrystalAura$2.IIlllll1I1IlI1l1IIl[direction.ordinal()]) {
            default -> throw new MatchException(null, null);
            case 1 -> new Vec3d(lerp, box.maxY, lerp3);
            case 2 -> new Vec3d(lerp, box.minY, lerp3);
            case 3 -> new Vec3d(lerp, lerp2, box.minZ);
            case 4 -> new Vec3d(lerp, lerp2, box.maxZ);
            case 5 -> new Vec3d(box.minX, lerp2, lerp4);
            case 6 -> new Vec3d(box.maxX, lerp2, lerp4);
        };
    }
    
    private Set<BlockPos> l1I1IlllIlI(final Vec3d vec3d, final double n) {
        final LinkedHashSet set = new LinkedHashSet();
        for (final IIIlll111l111 iiIlll111l111 : this.llI1l1IIlIl1l) {
            II1Il11l111II11IIl(set, iiIlll111l111.I11I1lI11l1lIll1I1llI1I11Ill(), vec3d, n);
            II1Il11l111II11IIl(set, iiIlll111l111.IlI11I1ll1lII1I(), vec3d, n);
            II1Il11l111II11IIl(set, iiIlll111l111.IIIlIllI1IIIl1lIl1(), vec3d, n);
        }
        return set;
    }
    
    private void II1Il11l111II11IIl(final BlockPos blockPos, final Rotation iii1I1III11II11llllIlII) {
        if (this.Il1IIIIll1Il1I1llIl != null || !this.Ill1ll1l11l111()) {
            return;
        }
        for (final EndCrystalEntity endCrystalEntity : CrystalAura.GC.world.getEntitiesByClass((Class)EndCrystalEntity.class, new Box(blockPos), endCrystalEntity2 -> endCrystalEntity2.isAlive() && !this.llI1I1llllllIIl1IlIlI1.containsKey(endCrystalEntity2.getId()))) {
            final float ii1Il11l111II11IIl = this.I11llIll11III1lI.II1Il11l111II11IIl(endCrystalEntity.getEntityPos(), 6.0f, (LivingEntity)CrystalAura.GC.player, (this.II1ll1l11lllIIl != null) ? this.II1ll1l11lllIIl : CrystalAura.GC.player.getBoundingBox(), null, null);
            if (ii1Il11l111II11IIl < this.l1III11lIIlII1Il1IlIl() && this.lIllllII11IIIll11I(ii1Il11l111II11IIl)) {
                if (l1I1IlllIlI(CrystalAura.GC.player.getEyePos(), endCrystalEntity.getBoundingBox()) > this.II11ll1I() * this.II11ll1I()) {
                    continue;
                }
                final Rotation iii1I1III11II11llllIlII2 = (this.l1I1IlllIlI(this.I111IIl1l1l, iii1I1III11II11llllIlII, endCrystalEntity) != null) ? iii1I1III11II11llllIlII : this.II1Il11l111II11IIl(this.I111IIl1l1l, iii1I1III11II11llllIlII, endCrystalEntity);
                if (iii1I1III11II11llllIlII2 == null) {
                    continue;
                }
                this.Il1IIIIll1Il1I1llIl = new lIIIlI1III1(I1l11IIlIIIll1l1lI1II.IlllIII1l1Il11IIllI1l1l1l, endCrystalEntity, endCrystalEntity.getBlockPos().down(), iii1I1III11II11llllIlII2, 0.0f, ii1Il11l111II11IIl, 100.0f, true, this.I1lI1ll1lII1II1l1Il1IlIll1());
                this.lllI1I1lllI.addFirst(this.Il1IIIIll1Il1I1llIl);
                if (this.Illl1IllllIllIllII()) {
                    this.Ill111lllI1lI1l1IIIl1.II1Il11l111II11IIl("ANTIMINE", "\u0432 \u0434\u044b\u0440\u0435 %s \u043a\u0440\u0438\u0441\u0442\u0430\u043b\u043b #%range \u2014 \u0441\u0431\u0438\u0432\u0430\u0435\u043c, \u0443\u0440\u043e\u043d \u043f\u043e \u043d\u0430\u043c %.1f", CaptchaLogger(blockPos), endCrystalEntity.getId(), ii1Il11l111II11IIl);
                }
            }
        }
    }
    
    private void II1Il11l111II11IIl(final Vec3d vec3d, final float n, final BlockPos blockPos, final int n2) {
        final int n3 = n2 + this.lIIIl111II11IlI111111llll1l1I();
        for (final IIIlll111l111 iiIlll111l111 : this.llI1l1IIlIl1l) {
            final l1IIIIl1lII1IlIIIll1 l1IIIIl1lII1IlIIIll1 = this.I111111I11I1llI1Ill1l11l.get(iiIlll111l111.lII1111IlI1l1I1lI11ll().getId());
            if (l1IIIIl1lII1IlIIIll1 != null) {
                final float l1I1IlllIlI = this.I11llIll11III1lI.l1I1IlllIlI(vec3d, n, (LivingEntity)iiIlll111l111.lII1111IlI1l1I1lI11ll(), iiIlll111l111.I11I1lI11l1lIll1I1llI1I11Ill(), blockPos, null);
                l1IIIIl1lII1IlIIIll1.I1lIIII1III1lIlIl1l(n3, l1I1IlllIlI - this.II1Il11l111II11IIl(iiIlll111l111.lII1111IlI1l1I1lI11ll(), vec3d, l1I1IlllIlI, this.lIIIl111II11IlI111111llll1l1I()));
            }
        }
    }
    
    private void ll1IlIIl1l1lI11lI111l(final int llI1Il11lIlIIl11IlIIlIl1) {
        if (this.llI1Il11lIlIIl11IlIIlIl1 == llI1Il11lIlIIl11IlIIlIl1) {
            return;
        }
        this.llI1Il11lIlIIl11IlIIlIl1 = llI1Il11lIlIIl11IlIIlIl1;
        final lIIIlI1III1 liiIlI1III1 = (this.ll11111lI1I1111llIll != null && this.ll11111lI1I1111llIll.I1l1I111Il1l1111IIl1Il() && l1I1IlllIlI(this.ll11111lI1I1111llIll.IIIIIllllllI1I1l111())) ? this.ll11111lI1I1111llIll : null;
        final boolean ll1lIll1II1I11l1lI = this.ll1lIll1II1I11l1lI();
        final String s = this.lI1lI1lIll() ? "AutoTotem \u043a\u043b\u0438\u043a\u0430\u0435\u0442 \u043f\u043e \u0438\u043d\u0432\u0435\u043d\u0442\u0430\u0440\u044e" : (this.l11lIlIlI1111Il1Ill11l1lIll() ? "\u0443\u0441\u0442\u0443\u043f\u0430\u0435\u043c AutoTrap" : null);
        if (s != null) {
            if (this.Il1IIIIll1Il1I1llIl != null && this.Illl1IllllIllIllII()) {
                this.Ill111lllI1lI1l1IIIl1.II1Il11l111II11IIl("MISS", "break %s \u043d\u0435 \u0441\u0434\u0435\u043b\u0430\u043b\u0438: %s", this.IllI1l1l1(this.Il1IIIIll1Il1I1llIl), s);
            }
            if (liiIlI1III1 != null) {
                this.II1Il11l111II11IIl(liiIlI1III1, s);
            }
            else if (this.ll11111lI1I1111llIll != null && this.Illl1IllllIllIllII() && !this.ll11111lI1I1111llIll.pos().equals((Object)this.l11IIl111l1IIIlIIII1lII111)) {
                this.l11IIl111l1IIIlIIII1lII111 = this.ll11111lI1I1111llIll.pos();
                this.Ill111lllI1lI1l1IIIl1.II1Il11l111II11IIl("MISS", "%s %s \u043d\u0435 \u0441\u0434\u0435\u043b\u0430\u043b\u0438: %s", this.ll11111lI1I1111llIll.IIIIIllllllI1I1l111(), CaptchaLogger(this.ll11111lI1I1111llIll.pos()), s);
            }
            return;
        }
        final Vec3d eyePos = CrystalAura.GC.player.getEyePos();
        final Rotation ilI1l11I1I11IlI1I = this.IlI1l11I1I11IlI1I();
        this.Il1II11111lIl1l1lllllllI11I(llI1Il11lIlIIl11IlIIlIl1);
        Object format = null;
        boolean b = false;
        this.I1l1llll1lI1lIIIll1lllIII = (ll1lIll1II1I11l1lI || (AutoTotem.l1ll11lllIlIlll1l11I1II1lll.isEnabled() && AutoTotem.l1ll11lllIlIlll1l11I1II1lll.lllIIl11lI11lIllI1IllI11l()));
        int ii1Il11l111II11IIl = 0;
        if (this.lll11llI1llIllllI1l11() && this.lIlll11IlII11II() && this.lIllllII11IIIll11I(this.ll11111lI1I1111llIll.lIIlIlIII1ll11())) {
            final Ill111IlI11l il11llI1III1lI1Il1IlI = this.Il11llI1III1lI1Il1IlI;
            ii1Il11l111II11IIl = (this.II1Il11l111II11IIl(this.ll11111lI1I1111llIll, eyePos, ilI1l11I1I11IlI1I, llI1Il11lIlIIl11IlIIlIl1) ? 1 : 0);
            this.II1Il11l111II11IIl(il11llI1III1lI1Il1IlI);
        }
        this.lIIl11l111lIIl1ll(eyePos, ilI1l11I1I11IlI1I);
        for (final lIIIlI1III1 liiIlI1III2 : this.lllI1I1lllI) {
            if (!this.lIlll11IlII11II()) {
                format = "\u0431\u044e\u0434\u0436\u0435\u0442 \u0434\u0435\u0439\u0441\u0442\u0432\u0438\u0439 \u043a\u043e\u043d\u0447\u0438\u043b\u0441\u044f";
                break;
            }
            final EndCrystalEntity i1llllII1I = liiIlI1III2.I1llllII1I();
            if (!i1llllII1I.isAlive()) {
                continue;
            }
            if (this.llI1I1llllllIIl1IlIlI1.containsKey(i1llllII1I.getId())) {
                continue;
            }
            if (!this.lIllllII11IIIll11I(liiIlI1III2.lIIlIlIII1ll11())) {
                format = String.format(Locale.ROOT, "\u0436\u0434\u0451\u043c \u0442\u043e\u0442\u0435\u043c \u0432 \u0440\u0443\u043a\u0435 (\u0443\u0440\u043e\u043d \u043f\u043e \u043d\u0430\u043c %.1f)", liiIlI1III2.lIIlIlIII1ll11());
            }
            else if (this.l1I1IlllIlI(eyePos, ilI1l11I1I11IlI1I, i1llllII1I) == null) {
                format = "\u043b\u0443\u0447 \u0441\u0435\u0440\u0432\u0435\u0440\u0430 \u043d\u0435 \u043f\u043e\u043f\u0430\u0434\u0430\u0435\u0442 \u0432 \u043a\u0440\u0438\u0441\u0442\u0430\u043b\u043b (\u043f\u043e\u0432\u043e\u0440\u043e\u0442 \u0435\u0449\u0451 \u043d\u0435 \u0434\u043e\u0432\u0451\u043b)";
            }
            else {
                if (this.II1Il11l111II11IIl(i1llllII1I, llI1Il11lIlIIl11IlIIlIl1)) {
                    if (this.Illl1IllllIllIllII()) {
                        final l1Il1l1l11l ill111lllI1lI1l1IIIl1 = this.Ill111lllI1lI1l1IIIl1;
                        ++ill111lllI1lI1l1IIIl1.I1I11I1Il1IlllIII1l;
                        this.Ill111lllI1lI1l1IIIl1.II1Il11l111II11IIl("BREAK", "\u043a\u0440\u0438\u0441\u0442\u0430\u043b\u043b #%range %s: \u0443\u0440\u043e\u043d %.1f \u043f\u043e %s (hp %.1f), \u043f\u043e \u043d\u0430\u043c %.1f, \u0434\u043e \u043a\u0440\u0438\u0441\u0442\u0430\u043b\u043b\u0430 %.2f \u0431, \u0446\u0435\u043b\u044c \u0432 %.2f \u0431", i1llllII1I.getId(), IIIlll111l111(i1llllII1I.getEntityPos()), liiIlI1III2.III1II1lIIIIl1(), I1I1lI111lII1((Entity)liiIlI1III2.I1II1II1III11Il1()), (liiIlI1III2.I1II1II1III11Il1() == null) ? 0.0f : IIIlll111l111(liiIlI1III2.I1II1II1III11Il1()), liiIlI1III2.lIIlIlIII1ll11(), Math.sqrt(l1I1IlllIlI(eyePos, i1llllII1I.getBoundingBox())), (liiIlI1III2.I1II1II1III11Il1() == null) ? -1.0 : liiIlI1III2.I1II1II1III11Il1().distanceTo((Entity)CrystalAura.GC.player));
                    }
                    format = null;
                    break;
                }
                format = ((this.I1I111llII1IIlll11I == null) ? "\u0443\u0434\u0430\u0440 \u043d\u0435 \u0443\u0448\u0451\u043b" : this.I1I111llII1IIlll11I);
                b = true;
                if (!this.Illl1IllllIllIllII()) {
                    continue;
                }
                this.Ill111lllI1lI1l1IIIl1.II1Il11l111II11IIl("MISS", "break #%range \u043d\u0435 \u0441\u0434\u0435\u043b\u0430\u043b\u0438: %s", i1llllII1I.getId(), format);
            }
        }
        if (format != null && !b && this.Il1IIIIll1Il1I1llIl != null && this.Illl1IllllIllIllII()) {
            this.Ill111lllI1lI1l1IIIl1.II1Il11l111II11IIl("MISS", "break %s \u043d\u0435 \u0441\u0434\u0435\u043b\u0430\u043b\u0438: %s", this.IllI1l1l1(this.Il1IIIIll1Il1I1llIl), format);
        }
        int n = ii1Il11l111II11IIl;
        this.lII11l11111lI11llI = null;
        String s2 = null;
        final boolean lii1llllIIIl111IllIlI = this.lII1llllIIIl111IllIlI(llI1Il11lIlIIl11IlIIlIl1);
        try {
            for (int i = 0; i < this.I11lIIllIIlI1l1IIlII1I1lIl.size(); ++i) {
                if (!this.lIlll11IlII11II()) {
                    this.lII11l11111lI11llI = ((this.lII11l11111lI11llI == null) ? "\u0431\u044e\u0434\u0436\u0435\u0442 \u0434\u0435\u0439\u0441\u0442\u0432\u0438\u0439 \u043f\u043e\u0442\u0440\u0430\u0447\u0435\u043d \u043d\u0430 break" : this.lII11l11111lI11llI);
                    break;
                }
                final lIIIlI1III1 liiIlI1III3 = this.I11lIIllIIlI1l1IIlII1I1lIl.get(i);
                if (i <= 0 || liiIlI1III3.I1l1I111Il1l1111IIl1Il()) {
                    if (ii1Il11l111II11IIl == 0 || liiIlI1III3 != this.ll11111lI1I1111llIll) {
                        if (lii1llllIIIl111IllIlI && this.II1Il11l111II11IIl(liiIlI1III3.IIIIIllllllI1I1l111())) {
                            this.lII11l11111lI11llI = "\u043f\u043e\u0434 Weakness \u043e\u0440\u0443\u0436\u0438\u0435 \u0432 \u0440\u0443\u043a\u0435 \u043c\u0435\u043d\u044c\u0448\u0435 \u0442\u0438\u043a\u0430 \u0441\u0435\u0440\u0432\u0435\u0440\u0430 \u2014 \u0441\u043b\u043e\u0442 \u043d\u0430 \u0443\u0441\u0442\u0430\u043d\u043e\u0432\u043a\u0443 \u043d\u0435 \u043c\u0435\u043d\u044f\u0435\u043c (KEEP)";
                            if (i == 0) {
                                s2 = this.lII11l11111lI11llI;
                            }
                        }
                        else {
                            final Ill111IlI11l il11llI1III1lI1Il1IlI2 = this.Il11llI1III1lI1Il1IlI;
                            if (lIIl11l111lIIl1ll(liiIlI1III3.IIIIIllllllI1I1l111()) && !this.lIllllII11IIIll11I(liiIlI1III3.lIIlIlIII1ll11())) {
                                this.lII11l11111lI11llI = "\u044f\u043a\u043e\u0440\u044c: \u0436\u0434\u0451\u043c \u0442\u043e\u0442\u0435\u043c \u0432 \u0440\u0443\u043a\u0435";
                            }
                            else if (this.II1Il11l111II11IIl(liiIlI1III3, eyePos, ilI1l11I1I11IlI1I, llI1Il11lIlIIl11IlIIlIl1)) {
                                this.II1Il11l111II11IIl(il11llI1III1lI1Il1IlI2);
                                n = 1;
                                break;
                            }
                            this.II1Il11l111II11IIl(il11llI1III1lI1Il1IlI2);
                            if (i == 0) {
                                s2 = this.lII11l11111lI11llI;
                            }
                            if ((liiIlI1III3.IIIIIllllllI1I1l111() == I1l11IIlIIIll1l1lI1II.I1llIll1l1lIIl || liiIlI1III3.IIIIIllllllI1I1l111() == I1l11IIlIIIll1l1lI1II.ll1I1IIl111llIIl1lIllII1I11l1) && i == 0 && this.lII11l11111lI11llI != null && this.Illl1IllllIllIllII() && !liiIlI1III3.pos().equals((Object)this.l11IIl111l1IIIlIIII1lII111)) {
                                this.l11IIl111l1IIIlIIII1lII111 = liiIlI1III3.pos();
                                this.Ill111lllI1lI1l1IIIl1.II1Il11l111II11IIl("MISS", "%s %s \u043d\u0435 \u0441\u0434\u0435\u043b\u0430\u043b\u0438: %s", liiIlI1III3.IIIIIllllllI1I1l111(), CaptchaLogger(liiIlI1III3.pos()), this.lII11l11111lI11llI);
                            }
                        }
                    }
                }
            }
            if (liiIlI1III1 != null) {
                final String s3 = (s2 != null) ? s2 : this.lII11l11111lI11llI;
                this.II1Il11l111II11IIl(liiIlI1III1, (n != 0) ? null : ((s3 == null) ? "\u043d\u0435\u0438\u0437\u0432\u0435\u0441\u0442\u043d\u043e" : s3));
            }
            if (n == 0 && this.l1II1Ill1111lll != null && this.lIlll11IlII11II()) {
                this.II1Il11l111II11IIl(this.l1II1Ill1111lll, eyePos, ilI1l11I1I11IlI1I, llI1Il11lIlIIl11IlIIlIl1);
            }
        }
        finally {
            this.I1l1llll1lI1lIIIll1lllIII = false;
        }
        this.lIlI1l1IlIl1IIII();
    }
    
    private boolean I1l1llll1llIlIl1II11II(final BlockPos blockPos) {
        return this.IIlllIII1lIllI11lI1l1l1I1Il11.containsKey(blockPos.asLong());
    }
    
    private boolean lIIIlI1III1(final Vec3d vec3d) {
        for (final PlayerEntity playerEntity : this.I1I11IIII1IIIl1lIII1IIlIl1Il1l) {
            final float ii1Il11l111II11IIl = this.I11llIll11III1lI.II1Il11l111II11IIl(vec3d, 6.0f, (LivingEntity)playerEntity, this.lI1IlIl1I11II111l11l(playerEntity), null, null);
            if (ii1Il11l111II11IIl > this.IIl1l1llIlIll11II11I1.IlIIl1IIl1IlI1IIl1Il1() || ii1Il11l111II11IIl >= IIIlll111l111(playerEntity) - 0.5f) {
                return true;
            }
        }
        return false;
    }
    
    private float II1Il11l111II11IIl(final BlockPos blockPos, final BlockState blockState, final ItemStack itemStack) {
        final float hardness = blockState.getHardness((BlockView)CrystalAura.GC.world, blockPos);
        if (hardness < 0.0f) {
            return 0.0f;
        }
        if (hardness == 0.0f) {
            return 1.0f;
        }
        float miningSpeedMultiplier = itemStack.getMiningSpeedMultiplier(blockState);
        if (miningSpeedMultiplier > 1.0f) {
            this.ll1l111I1l111Ill1IIllIl111l11I();
            final int n = (this.lIl1lIllIl1I1IIll1 == null) ? 0 : EnchantmentHelper.getLevel((RegistryEntry)this.lIl1lIllIl1I1IIll1, itemStack);
            if (n > 0) {
                miningSpeedMultiplier += n * n + 1;
            }
        }
        if (StatusEffectUtil.hasHaste((LivingEntity)CrystalAura.GC.player)) {
            miningSpeedMultiplier *= 1.0f + (StatusEffectUtil.getHasteAmplifier((LivingEntity)CrystalAura.GC.player) + 1) * 0.2f;
        }
        final StatusEffectInstance statusEffect = CrystalAura.GC.player.getStatusEffect(StatusEffects.MINING_FATIGUE);
        if (statusEffect != null) {
            final float n2 = miningSpeedMultiplier;
            miningSpeedMultiplier = n2 * switch (statusEffect.getAmplifier()) {
                case 0 -> 0.3f;
                case 1 -> 0.09f;
                case 2 -> 0.0027f;
                default -> 8.1E-4f;
            };
        }
        float n4 = miningSpeedMultiplier * (float)CrystalAura.GC.player.getAttributeValue(EntityAttributes.BLOCK_BREAK_SPEED);
        if (CrystalAura.GC.player.isSubmergedIn(FluidTags.WATER)) {
            n4 *= (float)CrystalAura.GC.player.getAttributeValue(EntityAttributes.SUBMERGED_MINING_SPEED);
        }
        if (!CrystalAura.GC.player.isOnGround()) {
            n4 /= 5.0f;
        }
        return n4 / hardness / ((!blockState.isToolRequired() || itemStack.isSuitableFor(blockState)) ? 30.0f : 100.0f);
    }
    
    private boolean II1Il11l111II11IIl(final l1IIl11lI l1IIl11lI) {
        return this.IIIl1IIl11IIll != null && l1IIl11lI.pos().equals((Object)this.IIIl1IIl11IIll) && (l1IIl11lI.IIIIIllllllI1I1l111() == this.I1IlIllIl111IIlIIlI || (this.I1IlIllIl111IIlIIlI == I1l11IIlIIIll1l1lI1II.IllI1IllIII1I && l1IIl11lI.IIIIIllllllI1I1l111() == I1l11IIlIIIll1l1lI1II.Il11l1lI) || (this.I1IlIllIl111IIlIIlI == I1l11IIlIIIll1l1lI1II.ll1I1IIl111llIIl1lIllII1I11l1 && (l1IIl11lI.IIIIIllllllI1I1l111() == I1l11IIlIIIll1l1lI1II.IllI1IllIII1I || l1IIl11lI.IIIIIllllllI1I1l111() == I1l11IIlIIIll1l1lI1II.Il11l1lI)) || (this.I1IlIllIl111IIlIIlI == I1l11IIlIIIll1l1lI1II.llIlIIllIlll1l1lll1l1I1l && (l1IIl11lI.IIIIIllllllI1I1l111() == I1l11IIlIIIll1l1lI1II.IlII111lIIIll1Il1lIlll || l1IIl11lI.IIIIIllllllI1I1l111() == I1l11IIlIIIll1l1lI1II.I1llll1l1lI11I1ll)) || (this.I1IlIllIl111IIlIIlI == I1l11IIlIIIll1l1lI1II.IlII111lIIIll1Il1lIlll && l1IIl11lI.IIIIIllllllI1I1l111() == I1l11IIlIIIll1l1lI1II.I1llll1l1lI11I1ll));
    }
    
    private Hand II1Il11l111II11IIl(final Predicate<ItemStack> predicate, final boolean b) {
        if (b && !this.I1l1llll1lI1lIIIll1lllIII && predicate.test(CrystalAura.GC.player.getOffHandStack())) {
            return Hand.OFF_HAND;
        }
        if (predicate.test(CrystalAura.GC.player.getMainHandStack())) {
            return Hand.MAIN_HAND;
        }
        final int l1lll11l1l = this.l1lll11l1l(predicate);
        return (l1lll11l1l == -1) ? null : this.ll1I1II1Il(l1lll11l1l);
    }
    
    @Override
    public void onEnable() {
        if (CrystalAura.__avt == 23070) {
            if (CrystalAura.GC.player == null) {
                this.I1l1l1111I1ll1IIl1IIlIlI = true;
            }
            else {
                this.reset();
            }
            super.onEnable();
            return;
        }
        throw new IllegalStateException();
    }
    
    private boolean l11Illl1II() {
        return this.IlIIl1llI1ll() == null;
    }
    
    private boolean ll1IlllI1l() {
        final I1II1lIIl11ll1.II1Il11l111II11IIl lIlllI1ll1 = this.lIlllI1ll1();
        return lIlllI1ll1 != I1II1lIIl11ll1.II1Il11l111II11IIl.IIl1I1lIIII11I11IlIl1 && (lIlllI1ll1 != I1II1lIIl11ll1.II1Il11l111II11IIl.Illl1llI1I111Il111IlIl1I || this.lI1l111ll1IlI11IIllI1I < 1);
    }
    
    private boolean Illll1l1l1Il(final BlockPos blockPos) {
        return CrystalAura.GC.world.getOtherEntities((Entity)null, l1I1lI1I11(blockPos), entity -> !entity.isSpectator() && !(entity instanceof EndCrystalEntity)).isEmpty();
    }
    
    private void l1lIII1llIIIlIIlIIl1() {
        if (!this.I1I11I1l1lI1llIl1III()) {
            return;
        }
        this.ll11lII1I11ll1I1.addProperty("break", this.IllI1l1l1(this.Il1IIIIll1Il1I1llIl));
        this.ll11lII1I11ll1I1.addProperty("action", this.IllI1l1l1(this.ll11111lI1I1111llIll));
        this.ll11lII1I11ll1I1.addProperty("wait", this.IllI1l1l1(this.I111I1I1IllI1l1III1Ill1lI));
        this.ll11lII1I11ll1I1.addProperty("defense", this.IllI1l1l1(this.l1II1Ill1111lll));
        this.ll11lII1I11ll1I1.addProperty("danger", (Number)round(this.lIIIllIlllI1IIllllII1));
        this.ll11lII1I11ll1I1.addProperty("breakOptions", (Number)this.lllI1I1lllI.size());
        this.ll11lII1I11ll1I1.addProperty("actionOptions", (Number)this.I11lIIllIIlI1l1IIlII1I1lIl.size());
        this.ll11lII1I11ll1I1.addProperty("spots", (Number)this.Illll11l11ll11111II1II1ll1);
        this.ll11lII1I11ll1I1.addProperty("ranked", (Number)this.IlIl11ll1lII11Il1lII11IllI11lI);
        this.ll11lII1I11ll1I1.addProperty("aimFails", (Number)this.Ill11lll1III);
        if (this.IlIIlI11l11ll1IlIIIlIlI1 != null) {
            this.ll11lII1I11ll1I1.addProperty("digging", CaptchaLogger(this.IlIIlI11l11ll1IlIIIlIlI1));
            this.ll11lII1I11ll1I1.addProperty("digProgress", (Number)round(this.l1l1ll1IIlI11l111l11lI));
        }
        this.ll11lII1I11ll1I1.add("crystals", (JsonElement)this.ll1l1IIl1llII1lllIlI111);
        this.ll11lII1I11ll1I1.add("spotsEval", (JsonElement)this.l1llIII1ll11IIII1IllI);
        final JsonObject jsonObject = new JsonObject();
        final Map<String, Integer> i11Il1III11IIlIII1Il11 = this.I11Il1III11IIlIII1Il11;
        final JsonObject obj = jsonObject;
        Objects.requireNonNull(obj);
        i11Il1III11IIlIII1Il11.forEach(obj::addProperty);
        this.ll11lII1I11ll1I1.add("filtered", (JsonElement)jsonObject);
        if (this.Il1IIIIll1Il1I1llIl == null && (this.ll11111lI1I1111llIll == null || !this.ll11111lI1I1111llIll.I1l1I111Il1l1111IIl1Il()) && this.llll1IIII1ll111l1lI1lIIlI1IlI != null && !this.llll1IIII1ll111l1lI1lIIlI1IlI.equals(this.l11IIlIIlI)) {
            this.l11IIlIIlI = this.llll1IIII1ll111l1lI1lIIlI1IlI;
            this.Ill111lllI1lI1l1IIIl1.II1Il11l111II11IIl("REJECT", "%s", this.llll1IIII1ll111l1lI1lIIlI1IlI);
        }
    }
    
    @EventTarget
    public void onKey(final KeyEvent KeyEvent) {
        if (CrystalAura.GC.player == null || this.l1l1lIIlIllIl1l.getKeyCode() == -1 || !KeyEvent.l1IIIIl1lII1IlIIIll1(this.l1l1lIIlIllIl1l.getKeyCode())) {
            return;
        }
        this.IIII11IIIl1I1Ill();
    }
    
    private static boolean l1I1IlllIlI(final BlockHitResult blockHitResult) {
        return blockHitResult != null && blockHitResult.getType() == HitResult.Type.BLOCK && !blockHitResult.isInsideBlock();
    }
    
    private static float l11IllI1I11(final PlayerEntity playerEntity) {
        final TrackedData<List<ParticleEffect>> li1lI11II1llI1Il11IlI1 = lI1lI11II1llI1Il11IlI1();
        if (li1lI11II1llI1Il11IlI1 == null) {
            return Float.NaN;
        }
        List list;
        try {
            list = (List)playerEntity.getDataTracker().get((TrackedData)li1lI11II1llI1Il11IlI1);
        }
        catch (final RuntimeException ex) {
            return Float.NaN;
        }
        final int n = ((StatusEffect)StatusEffects.RESISTANCE.value()).getColor() & 0xFFFFFF;
        final int n2 = ((StatusEffect)StatusEffects.SLOWNESS.value()).getColor() & 0xFFFFFF;
        boolean b = false;
        boolean b2 = false;
        for (final ParticleEffect particleEffect : list) {
            if (particleEffect instanceof final TintedParticleEffect tintedParticleEffect) {
                final int n3 = Math.round(tintedParticleEffect.getRed() * 255.0f) << 16 | Math.round(tintedParticleEffect.getGreen() * 255.0f) << 8 | Math.round(tintedParticleEffect.getBlue() * 255.0f);
                b |= (n3 == n);
                b2 |= (n3 == n2);
            }
        }
        return (!b) ? 1.0f : (b2 ? 0.4f : 0.8f);
    }
    
    private boolean llIlIllIl1111111lIl1I1l1() {
        return this.llll1I1IIl11IlIlIlIIlII111l.isEnabled() && lIIIllIIIlIl1l1I1111lI1II11.II1Il11l111II11IIl((World)CrystalAura.GC.world) && !this.IlIlI111Il111I11IIIlI1l11I() && !this.llII111I1IllIlIl1Illl();
    }
    
    private void II1Il11l111II11IIl(final Ill111IlI11l ill111IlI11l) {
        final Ill111IlI11l il11llI1III1lI1Il1IlI = this.Il11llI1III1lI1Il1IlI;
        if (il11llI1III1lI1Il1IlI != null && il11llI1III1lI1Il1IlI != ill111IlI11l) {
            this.lll1lllII1lIIIllI1IIlIl1lllll.add(il11llI1III1lI1Il1IlI);
        }
    }
    
    private static long IllI1l1l1(final BlockPos blockPos, final int n) {
        return blockPos.asLong() * 4L + n;
    }
    
    @EventTarget
    public void II1Il11l111II11IIl(final l111IlI1IIIl11I1II1l1l l111IlI1IIIl11I1II1l1l) {
        final Packet<?> lii11l1II11lllI111I1l1I1l1 = l111IlI1IIIl11I1II1l1l.lII11l1II11lllI111I1l1I1l1();
        if (lii11l1II11lllI111I1l1I1l1 instanceof final ChunkDataS2CPacket chunkDataS2CPacket) {
            if (this.l1I1lI1I11(chunkDataS2CPacket.getChunkX(), chunkDataS2CPacket.getChunkZ())) {
                this.Il11lI1IIllI = true;
            }
        }
        else if (lii11l1II11lllI111I1l1I1l1 instanceof final UnloadChunkS2CPacket unloadChunkS2CPacket) {
            if (this.l1I1lI1I11(unloadChunkS2CPacket.pos().x, unloadChunkS2CPacket.pos().z)) {
                this.Il11lI1IIllI = true;
            }
        }
    }
    
    private void IIlIlI1IIlIll111ll1l() {
        if (!this.I1I11I1l1lI1llIl1III()) {
            return;
        }
        final JsonArray jsonArray = new JsonArray();
        for (final IIIlll111l111 iiIlll111l111 : this.llI1l1IIlIl1l) {
            final PlayerEntity lii1111IlI1l1I1lI11ll = iiIlll111l111.lII1111IlI1l1I1lI11ll();
            final l1IIIIl1lII1IlIIIll1 l1IIIIl1lII1IlIIIll1 = this.I111111I11I1llI1Ill1l11l.get(lii1111IlI1l1I1lI11ll.getId());
            final JsonObject jsonObject = new JsonObject();
            jsonObject.addProperty("id", (Number)lii1111IlI1l1I1lI11ll.getId());
            jsonObject.addProperty("name", lii1111IlI1l1I1lI11ll.getName().getString());
            jsonObject.addProperty("pos", l1I1IIl111Il1l1l(iiIlll111l111.llIIl1lI1I1I111lIllIIl1II()));
            jsonObject.addProperty("vel", (l1IIIIl1lII1IlIIIll1 == null) ? "0,0,0" : l1I1IIl111Il1l1l(l1IIIIl1lII1IlIIIll1.lIlI1Il11()));
            jsonObject.addProperty("dist", (Number)round(iiIlll111l111.llIIl1lI1I1I111lIllIIl1II().distanceTo(CrystalAura.GC.player.getEntityPos())));
            jsonObject.addProperty("hp", (Number)round(iiIlll111l111.I111II1l11()));
            jsonObject.addProperty("totem", Boolean.valueOf(iiIlll111l111.lIll11l1lII1IIl()));
            jsonObject.addProperty("hole", Boolean.valueOf(this.Ill111IlI11l(iiIlll111l111.I11I1lI11l1lIll1I1llI1I11Ill())));
            jsonObject.addProperty("ground", Boolean.valueOf(lii1111IlI1l1I1lI11ll.isOnGround()));
            jsonObject.addProperty("iframes", (Number)iiIlll111l111.lIl11lII1IlI1I());
            jsonObject.addProperty("lastRaw", (Number)round(iiIlll111l111.l1lll1I1l1l1llIIIIIlIIIlI1()));
            jsonObject.addProperty("popAge", (Number)((iiIlll111l111.I1II1IllI1() == Integer.MAX_VALUE) ? -1 : iiIlll111l111.I1II1IllI1()));
            jsonObject.addProperty("resist", Boolean.valueOf(iiIlll111l111.llI111Illl1III1l1l1l1II()));
            jsonObject.addProperty("weakArmor", Boolean.valueOf(iiIlll111l111.lIlII1l1()));
            jsonObject.addProperty("blocking", Boolean.valueOf(lii1111IlI1l1I1lI11ll.isBlocking()));
            jsonObject.addProperty("main", Ill111IlI11l(lii1111IlI1l1I1lI11ll.getMainHandStack().getItem()));
            jsonObject.addProperty("off", Ill111IlI11l(lii1111IlI1l1I1lI11ll.getOffHandStack().getItem()));
            jsonObject.addProperty("arrival", Animation(iiIlll111l111.I11I1lI11l1lIll1I1llI1I11Ill()));
            jsonObject.addProperty("place", Animation(iiIlll111l111.IlI11I1ll1lII1I()));
            jsonObject.addProperty("potential", Animation(iiIlll111l111.IIIlIllI1IIIl1lIl1()));
            if (iiIlll111l111.lI1ll1II1lIIl() != null) {
                jsonObject.addProperty("rising", Animation(iiIlll111l111.lI1ll1II1lIIl()));
            }
            if (l1IIIIl1lII1IlIIIll1 != null && l1IIIIl1lII1IlIIIll1.I11Il1l1I1l != null) {
                jsonObject.addProperty("knockAge", (Number)(CrystalAura.GC.player.age - l1IIIIl1lII1IlIIIll1.IIIIlll1lIllllII1));
                jsonObject.addProperty("knockVy", (Number)round(l1IIIIl1lII1IlIIIll1.IlIIlIII11Il.y));
            }
            jsonArray.add((JsonElement)jsonObject);
        }
        this.ll11lII1I11ll1I1.add("targets", (JsonElement)jsonArray);
    }
    
    private Vec3d l1lll11l1l(final PlayerEntity playerEntity, final Vec3d vec3d) {
        return this.II1Il11l111II11IIl(playerEntity, vec3d, true);
    }
    
    private boolean CloudPresence(final ItemStack itemStack) {
        return itemStack.contains(DataComponentTypes.MINIMUM_ATTACK_CHARGE) && CrystalAura.GC.player.isBelowMinimumAttackCharge(itemStack, 0);
    }
    
    public void IllIIIIlll1l1lI1() {
        if (!this.isEnabled() && this.Ill111lllI1lI1l1IIIl1.active()) {
            this.Ill111lllI1lI1l1IIIl1.l1lll11l1l(false, "");
        }
    }
    
    @EventTarget
    public void onPlayerInput(final PlayerInputEvent PlayerInputEvent) {
        if (CrystalAura.GC.player == null) {
            return;
        }
        if (this.IIll11l1Il1Il1Il1l1llI11II() && this.lIIl11l111lIIl1ll(PlayerInputEvent)) {
            return;
        }
        if (this.IlI1Illl111l != null) {
            ll1ll1l11l1lllIIIIl1.II1Il11l111II11IIl(PlayerInputEvent, CrystalAura.GA.I1IIIII1IIlIIllIlI1I1l1l1lIII().I1lIlI1lI11I1lIIII(), CrystalAura.GC.player.getYaw());
        }
    }
    
    private void IllIl11l111Il11IlI1Il(final int n) {
        final Profiler value = Profilers.get();
        value.push("crystalAura");
        value.push("prepare");
        try {
            this.II1Il11l111II11IIl(n, value);
        }
        finally {
            value.pop();
            value.pop();
        }
    }
    
    private boolean lIllllII11IIIll11I(final float n) {
        return n <= 0.0f || !AutoTotem.l1ll11lllIlIlll1l11I1II1lll.isEnabled() || CrystalAura.GC.player.getOffHandStack().isOf(Items.TOTEM_OF_UNDYING) || AutoTotem.l1ll11lllIlIlll1l11I1II1lll.IlI1I11lll1II1lIIIIIIl() || this.ll1I1111Ill11l() - n > Math.max(AutoTotem.l1ll11lllIlIlll1l11I1II1lll.I1IllI111l1l1I().IlIIl1IIl1IlI1IIl1Il1(), AutoTotem.l1ll11lllIlIlll1l11I1II1lll.Ill1llIl1I1().IlIIl1IIl1IlI1IIl1Il1()) || !AutoTotem.l1ll11lllIlIlll1l11I1II1lll.Il11lIl1lIlI11IlllIl();
    }
    
    private lIIIlI1III1 II1Il11l111II11IIl(final lIIIlI1III1 liiIlI1III1) {
        if (liiIlI1III1 != null && liiIlI1III1.I1l1I111Il1l1111IIl1Il()) {
            this.lI1I1IlIll1lI111I1l = null;
        }
        return liiIlI1III1;
    }
    
    private boolean l1IIl11lI(final int n, final boolean b) {
        if (n <= 0) {
            return true;
        }
        return switch (CrystalAura$2.II11IIlIl1lllIlIllIIIIl[this.lIlllI1ll1().ordinal()]) {
            default -> throw new MatchException(null, null);
            case 1 -> false;
            case 2 -> true;
            case 3 -> !this.lIll1IIlI1IIIlI() && n <= 1 - (b ? this.lI1l111ll1IlI11IIllI1I : 0);
        };
    }
    
    private static Vec3d CloudAvatarApi(final BlockPos blockPos) {
        return new Vec3d(blockPos.getX() + 0.5, blockPos.getY() + 1.0, blockPos.getZ() + 0.5);
    }
    
    private void lll1IIll1Il1lIIIIIllI11I1l1l1(final int i) {
        this.I1l1III1IIl111IIl1lI11ll11l();
        if (!this.Illl1IllllIllIllII()) {
            this.ll11lII1I11ll1I1 = null;
            this.ll1l1IIl1llII1lllIlI111 = null;
            this.l1llIII1ll11IIII1IllI = null;
            this.I11Il1III11IIlIII1Il11.clear();
            this.llll1IIII1ll111l1lI1lIIlI1IlI = null;
            this.IIIlI1ll1Il11ll = -1.0f;
            return;
        }
        (this.ll11lII1I11ll1I1 = new JsonObject()).addProperty("t", (Number)i);
        this.ll11lII1I11ll1I1.addProperty("ms", (Number)System.currentTimeMillis());
        this.ll1l1IIl1llII1lllIlI111 = new JsonArray();
        this.l1llIII1ll11IIII1IllI = new JsonArray();
        this.I11Il1III11IIlIII1Il11.clear();
        this.llll1IIII1ll111l1lI1lIIlI1IlI = null;
        this.IIIlI1ll1Il11ll = -1.0f;
        final JsonObject jsonObject = new JsonObject();
        jsonObject.addProperty("pos", l1I1IIl111Il1l1l(CrystalAura.GC.player.getEntityPos()));
        jsonObject.addProperty("vel", l1I1IIl111Il1l1l(CrystalAura.GC.player.getVelocity()));
        jsonObject.addProperty("yaw", (Number)round(CrystalAura.GC.player.getYaw()));
        jsonObject.addProperty("pitch", (Number)round(CrystalAura.GC.player.getPitch()));
        final Rotation ilI1l11I1I11IlI1I = this.IlI1l11I1I11IlI1I();
        jsonObject.addProperty("srvYaw", (Number)round(ilI1l11I1I11IlI1I.I1lIlI1lI11I1lIIII()));
        jsonObject.addProperty("srvPitch", (Number)round(ilI1l11I1I11IlI1I.lIl11l1I1lllI1I1l()));
        jsonObject.addProperty("hp", (Number)round(CrystalAura.GC.player.getHealth()));
        jsonObject.addProperty("abs", (Number)round(CrystalAura.GC.player.getAbsorptionAmount()));
        jsonObject.addProperty("ground", Boolean.valueOf(CrystalAura.GC.player.isOnGround()));
        jsonObject.addProperty("sprint", Boolean.valueOf(CrystalAura.GC.player.isSprinting()));
        jsonObject.addProperty("sneak", Boolean.valueOf(CrystalAura.GC.player.isSneaking()));
        jsonObject.addProperty("using", Boolean.valueOf(CrystalAura.GC.player.isUsingItem()));
        jsonObject.addProperty("hurt", (Number)CrystalAura.GC.player.hurtTime);
        jsonObject.addProperty("fall", (Number)round(CrystalAura.GC.player.fallDistance));
        jsonObject.addProperty("slot", (Number)CrystalAura.GC.player.getInventory().getSelectedSlot());
        jsonObject.addProperty("main", Ill111IlI11l(CrystalAura.GC.player.getMainHandStack().getItem()));
        jsonObject.addProperty("off", Ill111IlI11l(CrystalAura.GC.player.getOffHandStack().getItem()));
        jsonObject.addProperty("crystals", (Number)this.Animation(Items.END_CRYSTAL));
        jsonObject.addProperty("obby", (Number)this.Animation(Items.OBSIDIAN));
        jsonObject.addProperty("totems", (Number)this.Animation(Items.TOTEM_OF_UNDYING));
        final StringBuilder sb = new StringBuilder();
        for (int j = 0; j < 9; ++j) {
            final ItemStack stack = CrystalAura.GC.player.getInventory().getStack(j);
            sb.append((j == 0) ? "" : ",").append(stack.isEmpty() ? "-" : stack.getItem().toString().replace("minecraft:", ""));
        }
        jsonObject.addProperty("hotbar", sb.toString());
        jsonObject.addProperty("ping", (Number)this.Il1II11II1lIIII11I1lII1l);
        jsonObject.addProperty("hole", Boolean.valueOf(this.Ill111IlI11l(CrystalAura.GC.player.getBoundingBox())));
        jsonObject.addProperty("preset", this.l1Il111lIIlIIIII.get());
        this.ll11lII1I11ll1I1.add("reset", (JsonElement)jsonObject);
    }
    
    private boolean l1I1IlllIlI(final BlockPos blockPos, final Entity entity) {
        if (!CrystalAura.GC.world.isAir(blockPos.up())) {
            return false;
        }
        final Box l1I1lI1I11 = l1I1lI1I11(blockPos);
        for (final long longValue : this.Ill11l1Ill1lIlIIII111lIIll.keySet()) {
            if (longValue != blockPos.asLong() && NetRegionManager(BlockPos.fromLong(longValue)).intersects(l1I1lI1I11)) {
                return false;
            }
        }
        return this.II1Il11l111II11IIl(l1I1lI1I11, entity);
    }
    
    private Integer lIIIlI1III1(final Integer n) {
        return null;
    }
    
    private boolean l1IIIIl1lII1IlIIIll1(final PlayerEntity playerEntity) {
        final float n = this.Il1IllI1I11II1lIl1I1.IlIIl1IIl1IlI1IIl1Il1() / 100.0f;
        if (n <= 0.0f) {
            return false;
        }
        final EquipmentSlot[] i1I1ll1I1lI11I11 = CrystalAura.I1I1ll1I1lI11I11;
        for (int length = i1I1ll1I1lI11I11.length, i = 0; i < length; ++i) {
            final ItemStack equippedStack = playerEntity.getEquippedStack(i1I1ll1I1lI11I11[i]);
            if (equippedStack.isDamageable() && equippedStack.getMaxDamage() > 0 && (equippedStack.getMaxDamage() - equippedStack.getDamage()) / (float)equippedStack.getMaxDamage() <= n) {
                return true;
            }
        }
        return false;
    }
    
    private static Rotation l1IIl11lI(final Vec3d vec3d, final Vec3d vec3d2) {
        return I1I111ll.IIIl1llll1lIIlI1lIlII1l1lI1III(vec3d2.subtract(vec3d));
    }
    
    private Vec3d l1I1IlllIlI(final Vec3d vec3d, final Rotation iii1I1III11II11llllIlII, final EndCrystalEntity endCrystalEntity) {
        final Box boundingBox = endCrystalEntity.getBoundingBox();
        if (boundingBox.contains(vec3d)) {
            return vec3d;
        }
        final Optional raycast = boundingBox.raycast(vec3d, vec3d.add(iii1I1III11II11llllIlII.Il1I1llIIIlIlIllllllIIIlI1().multiply(this.II11ll1I())));
        if (raycast.isEmpty()) {
            return null;
        }
        if (!this.IIIl111II11l1IllI1Il1lIIl1l1lI.ll1ll1l11I11lIl1I1lll() && this.lIIl11l111lIIl1ll(vec3d, (Vec3d)raycast.get())) {
            return null;
        }
        return (Vec3d)raycast.get();
    }
    
    public float I1I1l1I11III1ll1l() {
        if (this.llI1l1IIlIl1l.isEmpty()) {
            return 0.0f;
        }
        float max = (this.Il1IIIIll1Il1I1llIl == null) ? 0.0f : this.Il1IIIIll1Il1I1llIl.lIIlIlIII1ll11();
        if (this.ll11111lI1I1111llIll != null && lIIl11l111lIIl1ll(this.ll11111lI1I1111llIll.IIIIIllllllI1I1l111())) {
            max = Math.max(max, this.ll11111lI1I1111llIll.lIIlIlIII1ll11());
        }
        return Math.max(max, this.lIIIllIlllI1IIllllII1);
    }
    
    @EventTarget
    public void II1Il11l111II11IIl(final IlllI1llllII1II111IlI illlI1llllII1II111IlI) {
        if (CrystalAura.GC.player == null || CrystalAura.GC.player.isDead()) {
            return;
        }
        final BlockPos l1II1lIIl1ll1l = illlI1llllII1II111IlI.l1II1lIIl1ll1l();
        this.l1lIIlI1II11IIlllI1llI1lI111.add(new l1lll11l1l(l1II1lIIl1ll1l.asLong(), illlI1llllII1II111IlI.II1111lII1llllIl111Il1111(), illlI1llllII1II111IlI.lIlll1lIIIlI11lI1IlllllIlII()));
        if (this.lIlIlII1lI1I1I1l1Il1I1Il1l1.isEmpty()) {
            return;
        }
        final Long n = this.lIlIlII1lI1I1I1l1Il1I1Il1l1.get(l1II1lIIl1ll1l.asLong());
        final Integer n2 = (n == null || !this.Ill11l1Ill1lIlIIII111lIIll.containsKey(n)) ? null : this.lII1IIllI111I1III1Ill1I.get(n);
        if (n2 != null && n2 < CrystalAura.GC.player.age) {
            this.ll1I1lllI1111111.add(n);
        }
    }
    
    private boolean I1Il1I11lIlllIII1lI1I1IIlI1lII() {
        final long i111IlI1l11l1llIl1lI1llIlIl = this.I111IlI1l11l1llIl1lI1llIlIl;
        return i111IlI1l11l1llIl1lI1llIlIl != 0L && System.nanoTime() - i111IlI1l11l1llIl1lI1llIlIl > 1500000000L;
    }
    
    private boolean lIIll1llIll11I11Il(final int n, final int n2) {
        return n2 <= 0 || n == Integer.MIN_VALUE || CrystalAura.GC.player == null || CrystalAura.GC.player.age - n >= Math.max(1, Math.round(n2 / 50.0f));
    }
    
    private boolean II1Il11l111II11IIl(final EndCrystalEntity endCrystalEntity) {
        final Vec3d vec3d = this.Il1IlIl1IlI1l11Illl1I1.get(endCrystalEntity.getId());
        if (vec3d == null) {
            return false;
        }
        if (CrystalAura.GC.player.getEntityPos().squaredDistanceTo(vec3d) >= 1.0) {
            this.Il1IlIl1IlI1l11Illl1I1.remove(endCrystalEntity.getId());
            this.lI1l111III11III1111I1.remove(endCrystalEntity.getId());
            return false;
        }
        return true;
    }
    
    private float StoreManager(final ItemStack itemStack) {
        this.ll1l111I1l111Ill1IIllIl111l11I();
        return (this.lll1I1lI1I1l1lllIl == null) ? 0.0f : ((float)EnchantmentHelper.getLevel((RegistryEntry)this.lll1I1lI1I1l1lllIl, itemStack));
    }
    
    private List<BlockPos> IIIIIIIl1IlII111Il1llII1l() {
        final ArrayList list = new ArrayList();
        final BlockPos ii1IlIIIlI = this.II1IlIIIlI;
        final Iterator iterator = Direction.Type.HORIZONTAL.iterator();
        while (iterator.hasNext()) {
            list.add(ii1IlIIIlI.offset((Direction)iterator.next()));
        }
        final int index = this.llIIl1I1IlII1l1lII11I1IIll.getIndex();
        if (index == 1 || index == 3) {
            final Iterator iterator2 = Direction.Type.HORIZONTAL.iterator();
            while (iterator2.hasNext()) {
                list.add(ii1IlIIIlI.up().offset((Direction)iterator2.next()));
            }
        }
        if (index == 2) {
            final Iterator iterator3 = Direction.Type.HORIZONTAL.iterator();
            while (iterator3.hasNext()) {
                list.add(ii1IlIIIlI.offset((Direction)iterator3.next(), 2));
            }
        }
        if (index == 3) {
            list.add(ii1IlIIIlI.up(2));
            list.add(ii1IlIIIlI.down());
        }
        return list;
    }
    
    private static JsonObject IllI1l1l1(final String... array) {
        final JsonObject jsonObject = new JsonObject();
        for (int n = 0; n + 1 < array.length; n += 2) {
            jsonObject.addProperty(array[n], array[n + 1]);
        }
        return jsonObject;
    }
    
    private Rotation II1Il11l111II11IIl(final Vec3d vec3d, final Rotation iii1I1III11II11llllIlII, final EndCrystalEntity endCrystalEntity) {
        final Box boundingBox = endCrystalEntity.getBoundingBox();
        final ArrayList list = new ArrayList(CrystalAura.IllIlIll1lI1I1l.length * CrystalAura.IllIlIll1lI1I1l.length * CrystalAura.IllIlIll1lI1I1l.length);
        for (final double n : CrystalAura.IllIlIll1lI1I1l) {
            for (final double n2 : CrystalAura.IllIlIll1lI1I1l) {
                final double[] illIlIll1lI1I1l3 = CrystalAura.IllIlIll1lI1I1l;
                for (int length3 = illIlIll1lI1I1l3.length, k = 0; k < length3; ++k) {
                    final Rotation l1IIl11lI = l1IIl11lI(vec3d, new Vec3d(MathHelper.lerp(n, boundingBox.minX, boundingBox.maxX), MathHelper.lerp(n2, boundingBox.minY, boundingBox.maxY), MathHelper.lerp(illIlIll1lI1I1l3[k], boundingBox.minZ, boundingBox.maxZ)));
                    list.add(new II1Il11l111II11IIl(l1IIl11lI, iii1I1III11II11llllIlII.CosmeticsConfig(l1IIl11lI).lll1lI1llll1IIllIIIII1lll(), null, null));
                }
            }
        }
        list.sort(Comparator.comparingDouble(II1Il11l111II11IIl::l1ll1IlIl1I1ll1lII11I1));
        for (final II1Il11l111II11IIl ii1Il11l111II11IIl : list) {
            if (this.l1I1IlllIlI(vec3d, ii1Il11l111II11IIl.rotation(), endCrystalEntity) != null) {
                return ii1Il11l111II11IIl.rotation();
            }
        }
        return null;
    }
    
    private void II1Il11l111II11IIl(final EndCrystalEntity endCrystalEntity, final l11II1IIl1IIlIll1IIl l11II1IIl1IIlIll1IIl, final String s) {
        if (!this.I1I11I1l1lI1llIl1III()) {
            return;
        }
        final JsonObject illI1l1l1 = IllI1l1l1("pos", l1I1IIl111Il1l1l(endCrystalEntity.getEntityPos()));
        illI1l1l1.addProperty("id", (Number)endCrystalEntity.getId());
        illI1l1l1.addProperty("dist", (Number)round(Math.sqrt(l1I1IlllIlI(CrystalAura.GC.player.getEyePos(), endCrystalEntity.getBoundingBox()))));
        illI1l1l1.addProperty("serverHit", Boolean.valueOf(this.l1I1IlllIlI(CrystalAura.GC.player.getEyePos(), this.IlI1l11I1I11IlI1I(), endCrystalEntity) != null));
        illI1l1l1.addProperty("age", (Number)endCrystalEntity.age);
        if (l11II1IIl1IIlIll1IIl != null) {
            illI1l1l1.addProperty("dmg", (Number)round(l11II1IIl1IIlIll1IIl.III1II1lIIIIl1()));
            illI1l1l1.addProperty("self", (Number)round(l11II1IIl1IIlIll1IIl.lIIlIlIII1ll11()));
            illI1l1l1.addProperty("value", (Number)round(l11II1IIl1IIlIll1IIl.value()));
            illI1l1l1.addProperty("ready", Boolean.valueOf(l11II1IIl1IIlIll1IIl.I1l1I111Il1l1111IIl1Il()));
            illI1l1l1.addProperty("target", I1I1lI111lII1((Entity)l11II1IIl1IIlIll1IIl.I1II1II1III11Il1()));
        }
        if (s != null) {
            illI1l1l1.addProperty("reject", s);
            this.l1lll11l1l(String.format(Locale.ROOT, "\u043a\u0440\u0438\u0441\u0442\u0430\u043b\u043b #%range %s (\u0434\u043e \u043d\u0435\u0433\u043e %.2f \u0431): %s", endCrystalEntity.getId(), IIIlll111l111(endCrystalEntity.getEntityPos()), illI1l1l1.get("dist").getAsDouble(), s), 50.0f);
        }
        this.ll1l1IIl1llII1lllIlI111.add((JsonElement)illI1l1l1);
    }
    
    enum l11IllI1I11
    {
        I111I1lll1lIIIlI11IlI1lII, 
        IIlI1I11llI11Ill11I1lII1I;
        
        private static final int __avt = 23070;
        
        private static int __aetherealVaultGate() {
            return 23070;
        }
    }
    
    public static final class l1I1IlllIlI
    {
        private final BlockState state;
        private final int l1lI1IlllI11IllI1;
        private static final int __avt = 23070;
        
        @Override
        public final int hashCode() {
            if (l1I1IlllIlI.__avt == 23070) {
                return /* invokedynamic(!) */ProcyonInvokeDynamicHelper_1.invoke(this);
            }
            throw new IllegalStateException();
        }
        
        private static int __aetherealVaultGate() {
            return 23070;
        }
        
        private l1I1IlllIlI(final BlockState state, final int l1lI1IlllI11IllI1) {
            this.state = state;
            this.l1lI1IlllI11IllI1 = l1lI1IlllI11IllI1;
        }
        
        @Override
        public final String toString() {
            if (l1I1IlllIlI.__avt == 23070) {
                return /* invokedynamic(!) */ProcyonInvokeDynamicHelper_2.invoke(this);
            }
            throw new IllegalStateException();
        }
        
        @Override
        public final boolean equals(final Object o) {
            return /* invokedynamic(!) */ProcyonInvokeDynamicHelper_3.invoke(this, o);
        }
        
        public BlockState state() {
            return this.state;
        }
        
        public int l1ll1I1I11() {
            return this.l1lI1IlllI11IllI1;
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
                        handle = ((CallSite)ObjectMethods.bootstrap(lookup, "hashCode", MethodType.methodType(int.class, l1I1IlllIlI.class), l1I1IlllIlI.class, "state;deferredAt", lookup.findGetter(l1I1IlllIlI.class, "state", BlockState.class), lookup.findGetter(l1I1IlllIlI.class, "l1lI1IlllI11IllI1", int.class))).dynamicInvoker();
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
            
            private static int invoke(l1I1IlllIlI p0) {
                try {
                    return ProcyonInvokeDynamicHelper_1.handle().invokeExact(p0);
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
                        handle = ((CallSite)ObjectMethods.bootstrap(lookup, "toString", MethodType.methodType(String.class, l1I1IlllIlI.class), l1I1IlllIlI.class, "state;deferredAt", lookup.findGetter(l1I1IlllIlI.class, "state", BlockState.class), lookup.findGetter(l1I1IlllIlI.class, "l1lI1IlllI11IllI1", int.class))).dynamicInvoker();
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
            
            private static String invoke(l1I1IlllIlI p0) {
                try {
                    return ProcyonInvokeDynamicHelper_2.handle().invokeExact(p0);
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
                        handle = ((CallSite)ObjectMethods.bootstrap(lookup, "equals", MethodType.methodType(boolean.class, l1I1IlllIlI.class, Object.class), l1I1IlllIlI.class, "state;deferredAt", lookup.findGetter(l1I1IlllIlI.class, "state", BlockState.class), lookup.findGetter(l1I1IlllIlI.class, "l1lI1IlllI11IllI1", int.class))).dynamicInvoker();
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
            
            private static boolean invoke(l1I1IlllIlI p0, Object p1) {
                try {
                    return ProcyonInvokeDynamicHelper_3.handle().invokeExact(p0, p1);
                }
                catch (Throwable t) {
                    throw new UndeclaredThrowableException(t);
                }
            }
        }
    }
    
    public static final class lI1IlIl1I11II111l11l
    {
        private final long[] II1l1lll11lllIIlIII1lIll;
        private final float[] II1IIIIIIIIIl1I1I1lll11;
        private int size;
        private static final int __avt = 23070;
        
        private static int __aetherealVaultGate() {
            return 23070;
        }
        
        private void II1Il11l111II11IIl(final long n, final float b) {
            if (lI1IlIl1I11II111l11l.__avt == 23070) {
                int n2 = -1;
                for (int i = 0; i < this.size; ++i) {
                    if (this.II1l1lll11lllIIlIII1lIll[i] == n) {
                        this.II1IIIIIIIIIl1I1I1lll11[i] = Math.max(this.II1IIIIIIIIIl1I1I1lll11[i], b);
                        return;
                    }
                    if (n2 == -1 || this.II1IIIIIIIIIl1I1I1lll11[i] < this.II1IIIIIIIIIl1I1I1lll11[n2]) {
                        n2 = i;
                    }
                }
                if (this.size < this.II1l1lll11lllIIlIII1lIll.length) {
                    this.II1l1lll11lllIIlIII1lIll[this.size] = n;
                    this.II1IIIIIIIIIl1I1I1lll11[this.size++] = b;
                }
                else if (b > this.II1IIIIIIIIIl1I1I1lll11[n2]) {
                    this.II1l1lll11lllIIlIII1lIll[n2] = n;
                    this.II1IIIIIIIIIl1I1I1lll11[n2] = b;
                }
                return;
            }
            throw new IllegalStateException();
        }
        
        private float III1lIll1lIl1I1lll() {
            if (lI1IlIl1I11II111l11l.__avt != 23070) {
                throw new IllegalStateException();
            }
            if (this.size < this.II1l1lll11lllIIlIII1lIll.length) {
                return -3.4028235E38f;
            }
            float min = Float.MAX_VALUE;
            for (int i = 0; i < this.size; ++i) {
                min = Math.min(min, this.II1IIIIIIIIIl1I1I1lll11[i]);
            }
            return min;
        }
        
        private lI1IlIl1I11II111l11l(final int n) {
            this.II1l1lll11lllIIlIII1lIll = new long[n];
            this.II1IIIIIIIIIl1I1I1lll11 = new float[n];
        }
    }
    
    public static final class I1lIIII1III1lIlIl1l
    {
        private final RegistryEntry<DamageType> IllIIl11l1lI1I11IIl1II1I1;
        private final int lIllIllIIlIlIllIll1ll11I1Il;
        private final int lIlIl11lII;
        private static final int __avt = 23070;
        
        public int III1Il1IIIIl1I1() {
            return this.lIllIllIIlIlIllIll1ll11I1Il;
        }
        
        public int l1l1IlllllI111l1II1IIIl1() {
            return this.lIlIl11lII;
        }
        
        private I1lIIII1III1lIlIl1l(final RegistryEntry<DamageType> illIIl11l1lI1I11IIl1II1I1, final int lIllIllIIlIlIllIll1ll11I1Il, final int lIlIl11lII) {
            this.IllIIl11l1lI1I11IIl1II1I1 = illIIl11l1lI1I11IIl1II1I1;
            this.lIllIllIIlIlIllIll1ll11I1Il = lIllIllIIlIlIllIll1ll11I1Il;
            this.lIlIl11lII = lIlIl11lII;
        }
        
        @Override
        public final String toString() {
            if (I1lIIII1III1lIlIl1l.__avt == 23070) {
                return /* invokedynamic(!) */ProcyonInvokeDynamicHelper_4.invoke(this);
            }
            throw new IllegalStateException();
        }
        
        @Override
        public final boolean equals(final Object o) {
            return /* invokedynamic(!) */ProcyonInvokeDynamicHelper_5.invoke(this, o);
        }
        
        public RegistryEntry<DamageType> l11111IlIIl1IIlIl1lI() {
            return this.IllIIl11l1lI1I11IIl1II1I1;
        }
        
        @Override
        public final int hashCode() {
            return /* invokedynamic(!) */ProcyonInvokeDynamicHelper_6.invoke(this);
        }
        
        private static int __aetherealVaultGate() {
            return 23070;
        }
        
        boolean EventEntityHitBox(final int n) {
            if (I1lIIII1III1lIlIl1l.__avt == 23070) {
                return n - this.lIlIl11lII >= 0 && n - this.lIlIl11lII <= 10;
            }
            throw new IllegalStateException();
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
                        handle = ((CallSite)ObjectMethods.bootstrap(lookup, "toString", MethodType.methodType(String.class, I1lIIII1III1lIlIl1l.class), I1lIIII1III1lIlIl1l.class, "type;causeId;tick", lookup.findGetter(I1lIIII1III1lIlIl1l.class, "IllIIl11l1lI1I11IIl1II1I1", RegistryEntry.class), lookup.findGetter(I1lIIII1III1lIlIl1l.class, "lIllIllIIlIlIllIll1ll11I1Il", int.class), lookup.findGetter(I1lIIII1III1lIlIl1l.class, "lIlIl11lII", int.class))).dynamicInvoker();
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
            
            private static String invoke(I1lIIII1III1lIlIl1l p0) {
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
                        handle = ((CallSite)ObjectMethods.bootstrap(lookup, "equals", MethodType.methodType(boolean.class, I1lIIII1III1lIlIl1l.class, Object.class), I1lIIII1III1lIlIl1l.class, "type;causeId;tick", lookup.findGetter(I1lIIII1III1lIlIl1l.class, "IllIIl11l1lI1I11IIl1II1I1", RegistryEntry.class), lookup.findGetter(I1lIIII1III1lIlIl1l.class, "lIllIllIIlIlIllIll1ll11I1Il", int.class), lookup.findGetter(I1lIIII1III1lIlIl1l.class, "lIlIl11lII", int.class))).dynamicInvoker();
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
            
            private static boolean invoke(I1lIIII1III1lIlIl1l p0, Object p1) {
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
                        handle = ((CallSite)ObjectMethods.bootstrap(lookup, "hashCode", MethodType.methodType(int.class, I1lIIII1III1lIlIl1l.class), I1lIIII1III1lIlIl1l.class, "type;causeId;tick", lookup.findGetter(I1lIIII1III1lIlIl1l.class, "IllIIl11l1lI1I11IIl1II1I1", RegistryEntry.class), lookup.findGetter(I1lIIII1III1lIlIl1l.class, "lIllIllIIlIlIllIll1ll11I1Il", int.class), lookup.findGetter(I1lIIII1III1lIlIl1l.class, "lIlIl11lII", int.class))).dynamicInvoker();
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
            
            private static int invoke(I1lIIII1III1lIlIl1l p0) {
                try {
                    return ProcyonInvokeDynamicHelper_6.handle().invokeExact(p0);
                }
                catch (Throwable t) {
                    throw new UndeclaredThrowableException(t);
                }
            }
        }
    }
    
    public static final class l1I1IIl111Il1l1l
    {
        private final double lllIIII1ll11IIIllIll;
        private final int IlIIIIlllIl1I1l1II1IIIll1llll1;
        private static final int __avt = 23070;
        
        private static int __aetherealVaultGate() {
            return 23070;
        }
        
        public int l1l1IlllllI111l1II1IIIl1() {
            return this.IlIIIIlllIl1I1l1II1IIIll1llll1;
        }
        
        @Override
        public final boolean equals(final Object o) {
            return /* invokedynamic(!) */ProcyonInvokeDynamicHelper_7.invoke(this, o);
        }
        
        private l1I1IIl111Il1l1l(final double lllIIII1ll11IIIllIll, final int ilIIIIlllIl1I1l1II1IIIll1llll1) {
            this.lllIIII1ll11IIIllIll = lllIIII1ll11IIIllIll;
            this.IlIIIIlllIl1I1l1II1IIIll1llll1 = ilIIIIlllIl1I1l1II1IIIll1llll1;
        }
        
        @Override
        public final int hashCode() {
            if (l1I1IIl111Il1l1l.__avt == 23070) {
                return /* invokedynamic(!) */ProcyonInvokeDynamicHelper_8.invoke(this);
            }
            throw new IllegalStateException();
        }
        
        @Override
        public final String toString() {
            if (l1I1IIl111Il1l1l.__avt == 23070) {
                return /* invokedynamic(!) */ProcyonInvokeDynamicHelper_9.invoke(this);
            }
            throw new IllegalStateException();
        }
        
        public double I1II1lI1I1IlI() {
            return this.lllIIII1ll11IIIllIll;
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
                        handle = ((CallSite)ObjectMethods.bootstrap(lookup, "equals", MethodType.methodType(boolean.class, l1I1IIl111Il1l1l.class, Object.class), l1I1IIl111Il1l1l.class, "distance;tick", lookup.findGetter(l1I1IIl111Il1l1l.class, "lllIIII1ll11IIIllIll", double.class), lookup.findGetter(l1I1IIl111Il1l1l.class, "IlIIIIlllIl1I1l1II1IIIll1llll1", int.class))).dynamicInvoker();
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
            
            private static boolean invoke(l1I1IIl111Il1l1l p0, Object p1) {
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
                        handle = ((CallSite)ObjectMethods.bootstrap(lookup, "hashCode", MethodType.methodType(int.class, l1I1IIl111Il1l1l.class), l1I1IIl111Il1l1l.class, "distance;tick", lookup.findGetter(l1I1IIl111Il1l1l.class, "lllIIII1ll11IIIllIll", double.class), lookup.findGetter(l1I1IIl111Il1l1l.class, "IlIIIIlllIl1I1l1II1IIIll1llll1", int.class))).dynamicInvoker();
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
            
            private static int invoke(l1I1IIl111Il1l1l p0) {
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
                        handle = ((CallSite)ObjectMethods.bootstrap(lookup, "toString", MethodType.methodType(String.class, l1I1IIl111Il1l1l.class), l1I1IIl111Il1l1l.class, "distance;tick", lookup.findGetter(l1I1IIl111Il1l1l.class, "lllIIII1ll11IIIllIll", double.class), lookup.findGetter(l1I1IIl111Il1l1l.class, "IlIIIIlllIl1I1l1II1IIIll1llll1", int.class))).dynamicInvoker();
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
            
            private static String invoke(l1I1IIl111Il1l1l p0) {
                try {
                    return ProcyonInvokeDynamicHelper_9.handle().invokeExact(p0);
                }
                catch (Throwable t) {
                    throw new UndeclaredThrowableException(t);
                }
            }
        }
    }
    
    public static final class l1IIIIl1lII1IlIIIll1
    {
        private final ArrayDeque<Vec3d> lIllI11ll11IlI1I;
        private int IIIllIl1Ill1I11IlI1IllI111ll;
        private int l11I1III11lIl11;
        private float lI1lIlIllll1IlIllI1lI1lI1;
        private float lIllllI1IlI1l11III1IIl;
        private float l1lII1Il11l1111;
        float l11IlII1;
        private int I11I1lIlII11;
        private int l11lllI1lI1Il1;
        private float lIIlI1l11l1I;
        private int l11lIIlI1lll1ll1l1lllIll1l1l;
        private RegistryEntry<DamageType> llIIlll1II1Ill111;
        private float lI11lIlII1II1Il11ll111l1l1111;
        private float IIIl1lllllIl1lIIIlI1lI;
        private int IIIIlll1lIllllII1;
        private Box I11Il1l1I1l;
        private Vec3d IlIIlIII11Il;
        private int l1I1lI1l1I1lIl1II1IlIl;
        private double Ill1lI11II111llI1;
        private int l11II11I1llIl11IlI11I1lll111;
        private float Il11I1lIlll11111l11;
        private boolean II1l1lllI1IlI11l1111lIl;
        private int IllllIlI11I;
        private float l1ll111lI1I1IIll11111;
        private boolean ll1Il11IIllll1lIl11111;
        private boolean lIl1lIl111Il;
        private static final int __avt = 23070;
        
        private static int __aetherealVaultGate() {
            return 23070;
        }
        
        private l1IIIIl1lII1IlIIIll1() {
            this.lIllI11ll11IlI1I = new ArrayDeque<Vec3d>();
            this.l11I1III11lIl11 = Integer.MIN_VALUE;
            this.I11I1lIlII11 = Integer.MIN_VALUE;
            this.l11lllI1lI1Il1 = Integer.MIN_VALUE;
            this.lIIlI1l11l1I = 1.0f;
            this.l11lIIlI1lll1ll1l1lllIll1l1l = Integer.MIN_VALUE;
            this.IIIIlll1lIllllII1 = Integer.MIN_VALUE;
            this.l11II11I1llIl11IlI11I1lll111 = Integer.MIN_VALUE;
            this.IllllIlI11I = Integer.MIN_VALUE;
        }
        
        private Vec3d lIlI1Il11() {
            if (this.lIllI11ll11IlI1I.size() < 2) {
                return Vec3d.ZERO;
            }
            return this.lIllI11ll11IlI1I.getLast().subtract((Vec3d)this.lIllI11ll11IlI1I.getFirst()).multiply(1.0 / (this.lIllI11ll11IlI1I.size() - 1));
        }
        
        private void l1IIl11lI() {
        }
        
        private boolean IllI1IIIllIll111l(final int n) {
            return this.IllllIlI11I != Integer.MIN_VALUE && n - this.IllllIlI11I >= 0 && n - this.IllllIlI11I < 10;
        }
        
        private void II1Il11l111II11IIl(final int iiiIlll1lIllllII1, final Box i11Il1l1I1l, final Vec3d ilIIlIII11Il, final int l1I1lI1l1I1lIl1II1IlIl) {
            if (l1IIIIl1lII1IlIIIll1.__avt == 23070) {
                this.IIIIlll1lIllllII1 = iiiIlll1lIllllII1;
                this.I11Il1l1I1l = i11Il1l1I1l;
                this.Ill1lI11II111llI1 = i11Il1l1I1l.minY;
                this.IlIIlIII11Il = ilIIlIII11Il;
                this.l1I1lI1l1I1lIl1II1IlIl = l1I1lI1l1I1lIl1II1IlIl;
                return;
            }
            throw new IllegalStateException();
        }
        
        private boolean IlI11I1Il11(final int n) {
            if (l1IIIIl1lII1IlIIIll1.__avt != 23070) {
                throw new IllegalStateException();
            }
            if (this.I11Il1l1I1l == null) {
                return false;
            }
            if (n - this.IIIIlll1lIllllII1 > 18 + this.l1I1lI1l1I1lIl1II1IlIl) {
                this.I11Il1l1I1l = null;
                return false;
            }
            return true;
        }
        
        private void I1lIIII1III1lIlIl1l(final int illllIlI11I, final float n) {
            if (n <= 0.0f) {
                return;
            }
            if (this.IllI1IIIllIll111l(illllIlI11I)) {
                this.l1ll111lI1I1IIll11111 = Math.max(this.l1ll111lI1I1IIll11111, n);
            }
            else {
                this.IllllIlI11I = illllIlI11I;
                this.l1ll111lI1I1IIll11111 = n;
                this.ll1Il11IIllll1lIl11111 = true;
                this.lIl1lIl111Il = false;
            }
        }
        
        private void IIl111l1IIl11I1IIII11(final int i11I1lIlII11) {
            this.I11I1lIlII11 = i11I1lIlII11;
            this.l11lllI1lI1Il1 = Integer.MIN_VALUE;
            this.lIIlI1l11l1I = 1.0f;
        }
        
        private void l1IIl11lI(final int l11II11I1llIl11IlI11I1lll111, final float il11I1lIlll11111l11) {
            this.l11II11I1llIl11IlI11I1lll111 = l11II11I1llIl11IlI11I1lll111;
            this.Il11I1lIlll11111l11 = il11I1lIlll11111l11;
        }
        
        private boolean II1Il11l111II11IIl(final PlayerEntity playerEntity, final Vec3d e, final Box box, final int n, final Ill111IlI11l ill111IlI11l, final I11ll1I1lI i11ll1I1lI, final I1lIIII1III1lIlIl1l i1lIIII1III1lIlIl1l, final int n2, final int n3) {
            final float n4 = playerEntity.getHealth() + playerEntity.getAbsorptionAmount();
            if (this.l11lIIlI1lll1ll1l1lllIll1l1l == Integer.MIN_VALUE || n - this.l11lIIlI1lll1ll1l1lllIll1l1l != 1) {
                this.lIllI11ll11IlI1I.clear();
                this.lIllllI1IlI1l11III1IIl = n4;
                this.IIIllIl1Ill1I11IlI1IllI111ll = 0;
                this.l11I1III11lIl11 = Integer.MIN_VALUE;
            }
            this.l11lIIlI1lll1ll1l1lllIll1l1l = n;
            this.lIllI11ll11IlI1I.addLast(e);
            while (this.lIllI11ll11IlI1I.size() > 3) {
                this.lIllI11ll11IlI1I.removeFirst();
            }
            final float absorptionAmount = playerEntity.getAbsorptionAmount();
            if (absorptionAmount >= 15.9f && this.IIIl1lllllIl1lIIIlI1lI < 15.9f) {
                this.l11lllI1lI1Il1 = n + 6000;
            }
            this.IIIl1lllllIl1lIIIlI1lI = absorptionAmount;
            final float l11IllI1I11 = CrystalAura.l11IllI1I11(playerEntity);
            if (this.I11I1lIlII11 != Integer.MIN_VALUE && n - this.I11I1lIlII11 <= 3) {
                this.lIIlI1l11l1I = 1.0f;
            }
            else if (!Float.isNaN(l11IllI1I11)) {
                this.lIIlI1l11l1I = l11IllI1I11;
            }
            else {
                this.lIIlI1l11l1I = ((this.l11lllI1lI1Il1 > n) ? 0.8f : 1.0f);
            }
            final float n5 = playerEntity.hasStatusEffect(StatusEffects.RESISTANCE) ? 1.0f : this.lIIlI1l11l1I;
            final boolean b = playerEntity.timeUntilRegen > this.IIIllIl1Ill1I11IlI1IllI111ll;
            if (b) {
                this.l11I1III11lIl11 = n;
                this.lI1lIlIllll1IlIllI1lI1lI1 = this.lIllllI1IlI1l11III1IIl;
                this.l1lII1Il11l1111 = 0.0f;
                RegistryEntry llIIlll1II1Ill111 = null;
                int iii1Il1IIIIl1I1 = -1;
                if (i1lIIII1III1lIlIl1l != null) {
                    llIIlll1II1Ill111 = i1lIIII1III1lIlIl1l.l11111IlIIl1IIlIl1lI();
                    iii1Il1IIIIl1I1 = i1lIIII1III1lIlIl1l.III1Il1IIIIl1I1();
                }
                else {
                    final DamageSource recentDamageSource = playerEntity.getRecentDamageSource();
                    if (recentDamageSource != null) {
                        llIIlll1II1Ill111 = recentDamageSource.getTypeRegistryEntry();
                        iii1Il1IIIIl1I1 = ((recentDamageSource.getAttacker() == null) ? -1 : recentDamageSource.getAttacker().getId());
                    }
                }
                this.llIIlll1II1Ill111 = (RegistryEntry<DamageType>)llIIlll1II1Ill111;
                final Boolean b2 = (llIIlll1II1Ill111 == null) ? null : Boolean.valueOf(llIIlll1II1Ill111.isIn(DamageTypeTags.IS_EXPLOSION));
                this.II1l1lllI1IlI11l1111lIl = (b2 == Boolean.TRUE || (b2 == null && ill111IlI11l != null && n - ill111IlI11l.l1l1IlllllI111l1II1IIIl1() <= 20));
                final int illllIlI11I = n - n3 - Math.max(0, 20 - playerEntity.timeUntilRegen);
                if (this.IllllIlI11I == Integer.MIN_VALUE || Math.abs(illllIlI11I - this.IllllIlI11I) > 2) {
                    this.IllllIlI11I = illllIlI11I;
                    this.l1ll111lI1I1IIll11111 = 0.0f;
                    this.ll1Il11IIllll1lIl11111 = false;
                }
                this.lIl1lIl111Il = true;
                if (b2 != Boolean.TRUE && this.l11II11I1llIl11IlI11I1lll111 != Integer.MIN_VALUE && n - this.l11II11I1llIl11IlI11I1lll111 <= 12 && (llIIlll1II1Ill111 == null || iii1Il1IIIIl1I1 == n2)) {
                    this.l1lII1Il11l1111 = this.Il11I1lIlll11111l11;
                }
                else if (b2 != Boolean.FALSE && ill111IlI11l != null && n - ill111IlI11l.l1l1IlllllI111l1II1IIIl1() <= 20) {
                    this.l1lII1Il11l1111 = i11ll1I1lI.l1I1IlllIlI(ill111IlI11l.l1Il1l11lIIII1ll1I(), ill111IlI11l.IIl1l1IIlllII11I1lII111I11lIl1(), (LivingEntity)playerEntity, box, ill111IlI11l.Illl1IIIIIl1lIl(), null);
                }
                this.l11IlII1 = ((ill111IlI11l != null && n - ill111IlI11l.l1l1IlllllI111l1II1IIIl1() <= 2) ? this.l1lII1Il11l1111 : 0.0f);
            }
            if (this.l11I1III11lIl11 != Integer.MIN_VALUE && n - this.l11I1III11lIl11 <= 3) {
                final float n6 = this.lI1lIlIllll1IlIllI1lI1lI1 - n4;
                final boolean b3 = n6 > 0.05f && this.I11I1lIlII11 < this.l11I1III11lIl11 && playerEntity.getHealth() > 0.0f;
                if (this.II1l1lllI1IlI11l1111lIl) {
                    if (b3) {
                        this.l1lII1Il11l1111 = Math.max(this.l11IlII1, i11ll1I1lI.II1Il11l111II11IIl((LivingEntity)playerEntity, n6, this.llIIlll1II1Ill111, n5));
                    }
                }
                else if (b3) {
                    this.l1lII1Il11l1111 = Math.max(this.l1lII1Il11l1111, (this.llIIlll1II1Ill111 != null) ? i11ll1I1lI.II1Il11l111II11IIl((LivingEntity)playerEntity, n6, this.llIIlll1II1Ill111, n5) : n6);
                }
                if (!this.ll1Il11IIllll1lIl11111) {
                    this.l1ll111lI1I1IIll11111 = this.l1lII1Il11l1111;
                }
            }
            if (this.ll1Il11IIllll1lIl11111 && !this.lIl1lIl111Il && this.IllllIlI11I != Integer.MIN_VALUE && n - n3 - this.IllllIlI11I > 3) {
                this.IllllIlI11I = Integer.MIN_VALUE;
                this.ll1Il11IIllll1lIl11111 = false;
            }
            this.IIIllIl1Ill1I11IlI1IllI111ll = playerEntity.timeUntilRegen;
            this.lI11lIlII1II1Il11ll111l1l1111 = ((this.lIllllI1IlI1l11III1IIl > 0.0f) ? Math.max(0.0f, this.lIllllI1IlI1l11III1IIl - n4) : 0.0f);
            this.lIllllI1IlI1l11III1IIl = n4;
            return b;
        }
    }
    
    enum I1l11IIlIIIll1l1lI1II
    {
        IlllIII1l1Il11IIllI1l1l1l, 
        Il11l1lI, 
        IllI1IllIII1I, 
        ll1I1IIl111llIIl1lIllII1I11l1, 
        I1llIll1l1lIIl, 
        llIlIIllIlll1l1lll1l1I1l, 
        IlII111lIIIll1Il1lIlll, 
        I1llll1l1lI11I1ll;
        
        private static final int __avt = 23070;
        
        private static int __aetherealVaultGate() {
            return 23070;
        }
    }
    
    public static final class IIIlll111l111
    {
        private final PlayerEntity IlIIlIII1lIllIIlIllIllI;
        private final Vec3d lI1l1IlllI1II1lI1l1llI;
        private final Box IIll1lIllll;
        private final Box ll1Il1lIIII1;
        private final Box llIll1II1IllIII11lI;
        private final float I11111I1l;
        private final boolean I1l1lIIl1Il11Ill1lI1l1lI1I;
        private final boolean Il1I1lI1lII1lI1lIIlllI;
        private final int II1ll1IIllIll1III1l1l1l1l1I1;
        private final float l1lII1Il11l1111;
        private final Box lI1Ill1l11;
        private final int lll111l1lll11I11I1ll1lI;
        private final boolean II11lIl1llIII1llIl;
        private final Box[] llIlll1I1Illl1;
        private final int IlIIl111I1lll1llIl1I111III;
        private final float lIIlI1l11l1I;
        private static final int __avt = 23070;
        
        public boolean lIll11l1lII1IIl() {
            return this.I1l1lIIl1Il11Ill1lI1l1lI1I;
        }
        
        public float I111II1l11() {
            return this.I11111I1l;
        }
        
        public Box I11I1lI11l1lIll1I1llI1I11Ill() {
            return this.IIll1lIllll;
        }
        
        public PlayerEntity lII1111IlI1l1I1lI11ll() {
            return this.IlIIlIII1lIllIIlIllIllI;
        }
        
        public Vec3d llIIl1lI1I1I111lIllIIl1II() {
            return this.lI1l1IlllI1II1lI1l1llI;
        }
        
        public int I1II1IllI1() {
            return this.lll111l1lll11I11I1ll1lI;
        }
        
        public boolean lIlII1l1() {
            return this.Il1I1lI1lII1lI1lIIlllI;
        }
        
        public Box[] lllI1lI1l1() {
            return this.llIlll1I1Illl1;
        }
        
        public Box IlI11I1ll1lII1I() {
            return this.ll1Il1lIIII1;
        }
        
        public float l1lll1I1l1l1llIIIIIlIIIlI1() {
            return this.l1lII1Il11l1111;
        }
        
        public Box lI1ll1II1lIIl() {
            return this.lI1Ill1l11;
        }
        
        public Box IIIlIllI1IIIl1lIl1() {
            return this.llIll1II1IllIII11lI;
        }
        
        public int lIl11lII1IlI1I() {
            return this.II1ll1IIllIll1III1l1l1l1l1I1;
        }
        
        @Override
        public final int hashCode() {
            if (IIIlll111l111.__avt == 23070) {
                return /* invokedynamic(!) */ProcyonInvokeDynamicHelper_10.invoke(this);
            }
            throw new IllegalStateException();
        }
        
        @Override
        public final boolean equals(final Object o) {
            return /* invokedynamic(!) */ProcyonInvokeDynamicHelper_11.invoke(this, o);
        }
        
        public float lI111I1I1l1I() {
            return this.lIIlI1l11l1I;
        }
        
        public boolean llI111Illl1III1l1l1l1II() {
            return this.II11lIl1llIII1llIl;
        }
        
        private static int __aetherealVaultGate() {
            return 23070;
        }
        
        @Override
        public final String toString() {
            if (IIIlll111l111.__avt == 23070) {
                return /* invokedynamic(!) */ProcyonInvokeDynamicHelper_12.invoke(this);
            }
            throw new IllegalStateException();
        }
        
        public int ll1111I111I() {
            return this.IlIIl111I1lll1llIl1I111III;
        }
        
        private IIIlll111l111(final PlayerEntity ilIIlIII1lIllIIlIllIllI, final Vec3d li1l1IlllI1II1lI1l1llI, final Box iIll1lIllll, final Box ll1Il1lIIII1, final Box llIll1II1IllIII11lI, final float i11111I1l, final boolean i1l1lIIl1Il11Ill1lI1l1lI1I, final boolean il1I1lI1lII1lI1lIIlllI, final int ii1ll1IIllIll1III1l1l1l1l1I1, final float l1lII1Il11l1111, final Box li1Ill1l11, final int lll111l1lll11I11I1ll1lI, final boolean ii11lIl1llIII1llIl, final Box[] llIlll1I1Illl1, final int ilIIl111I1lll1llIl1I111III, final float liIlI1l11l1I) {
            this.IlIIlIII1lIllIIlIllIllI = ilIIlIII1lIllIIlIllIllI;
            this.lI1l1IlllI1II1lI1l1llI = li1l1IlllI1II1lI1l1llI;
            this.IIll1lIllll = iIll1lIllll;
            this.ll1Il1lIIII1 = ll1Il1lIIII1;
            this.llIll1II1IllIII11lI = llIll1II1IllIII11lI;
            this.I11111I1l = i11111I1l;
            this.I1l1lIIl1Il11Ill1lI1l1lI1I = i1l1lIIl1Il11Ill1lI1l1lI1I;
            this.Il1I1lI1lII1lI1lIIlllI = il1I1lI1lII1lI1lIIlllI;
            this.II1ll1IIllIll1III1l1l1l1l1I1 = ii1ll1IIllIll1III1l1l1l1l1I1;
            this.l1lII1Il11l1111 = l1lII1Il11l1111;
            this.lI1Ill1l11 = li1Ill1l11;
            this.lll111l1lll11I11I1ll1lI = lll111l1lll11I11I1ll1lI;
            this.II11lIl1llIII1llIl = ii11lIl1llIII1llIl;
            this.llIlll1I1Illl1 = llIlll1I1Illl1;
            this.IlIIl111I1lll1llIl1I111III = ilIIl111I1lll1llIl1I111III;
            this.lIIlI1l11l1I = liIlI1l11l1I;
        }
        
        // This helper class was generated by Procyon to approximate the behavior of an
        // 'invokedynamic' instruction that texture2 doesn't know how to interpret.
        public static final class ProcyonInvokeDynamicHelper_10
        {
            private static final MethodHandles.Lookup LOOKUP = MethodHandles.lookup();
            private static MethodHandle handle;
            private static volatile int fence;
            
            private static MethodHandle handle() {
                final MethodHandle handle = ProcyonInvokeDynamicHelper_10.handle;
                if (handle != null)
                    return handle;
                return ProcyonInvokeDynamicHelper_10.ensureHandle();
            }
            
            private static MethodHandle ensureHandle() {
                ProcyonInvokeDynamicHelper_10.fence = 0;
                MethodHandle handle = ProcyonInvokeDynamicHelper_10.handle;
                if (handle == null) {
                    MethodHandles.Lookup lookup = ProcyonInvokeDynamicHelper_10.LOOKUP;
                    try {
                        handle = ((CallSite)ObjectMethods.bootstrap(lookup, "hashCode", MethodType.methodType(int.class, IIIlll111l111.class), IIIlll111l111.class, "player;position;arrival;place;potential;health;totem;weakArmor;iframes;lastRaw;rising;popAge;resist;path;pathK;resistMul", lookup.findGetter(IIIlll111l111.class, "IlIIlIII1lIllIIlIllIllI", PlayerEntity.class), lookup.findGetter(IIIlll111l111.class, "lI1l1IlllI1II1lI1l1llI", Vec3d.class), lookup.findGetter(IIIlll111l111.class, "IIll1lIllll", Box.class), lookup.findGetter(IIIlll111l111.class, "ll1Il1lIIII1", Box.class), lookup.findGetter(IIIlll111l111.class, "llIll1II1IllIII11lI", Box.class), lookup.findGetter(IIIlll111l111.class, "I11111I1l", float.class), lookup.findGetter(IIIlll111l111.class, "I1l1lIIl1Il11Ill1lI1l1lI1I", boolean.class), lookup.findGetter(IIIlll111l111.class, "Il1I1lI1lII1lI1lIIlllI", boolean.class), lookup.findGetter(IIIlll111l111.class, "II1ll1IIllIll1III1l1l1l1l1I1", int.class), lookup.findGetter(IIIlll111l111.class, "l1lII1Il11l1111", float.class), lookup.findGetter(IIIlll111l111.class, "lI1Ill1l11", Box.class), lookup.findGetter(IIIlll111l111.class, "lll111l1lll11I11I1ll1lI", int.class), lookup.findGetter(IIIlll111l111.class, "II11lIl1llIII1llIl", boolean.class), lookup.findGetter(IIIlll111l111.class, "llIlll1I1Illl1", Box[].class), lookup.findGetter(IIIlll111l111.class, "IlIIl111I1lll1llIl1I111III", int.class), lookup.findGetter(IIIlll111l111.class, "lIIlI1l11l1I", float.class))).dynamicInvoker();
                    }
                    catch (Throwable t) {
                        throw new UndeclaredThrowableException(t);
                    }
                    ProcyonInvokeDynamicHelper_10.fence = 1;
                    ProcyonInvokeDynamicHelper_10.handle = handle;
                    ProcyonInvokeDynamicHelper_10.fence = 0;
                }
                return handle;
            }
            
            private static int invoke(IIIlll111l111 p0) {
                try {
                    return ProcyonInvokeDynamicHelper_10.handle().invokeExact(p0);
                }
                catch (Throwable t) {
                    throw new UndeclaredThrowableException(t);
                }
            }
        }
        
        // This helper class was generated by Procyon to approximate the behavior of an
        // 'invokedynamic' instruction that texture2 doesn't know how to interpret.
        public static final class ProcyonInvokeDynamicHelper_11
        {
            private static final MethodHandles.Lookup LOOKUP = MethodHandles.lookup();
            private static MethodHandle handle;
            private static volatile int fence;
            
            private static MethodHandle handle() {
                final MethodHandle handle = ProcyonInvokeDynamicHelper_11.handle;
                if (handle != null)
                    return handle;
                return ProcyonInvokeDynamicHelper_11.ensureHandle();
            }
            
            private static MethodHandle ensureHandle() {
                ProcyonInvokeDynamicHelper_11.fence = 0;
                MethodHandle handle = ProcyonInvokeDynamicHelper_11.handle;
                if (handle == null) {
                    MethodHandles.Lookup lookup = ProcyonInvokeDynamicHelper_11.LOOKUP;
                    try {
                        handle = ((CallSite)ObjectMethods.bootstrap(lookup, "equals", MethodType.methodType(boolean.class, IIIlll111l111.class, Object.class), IIIlll111l111.class, "player;position;arrival;place;potential;health;totem;weakArmor;iframes;lastRaw;rising;popAge;resist;path;pathK;resistMul", lookup.findGetter(IIIlll111l111.class, "IlIIlIII1lIllIIlIllIllI", PlayerEntity.class), lookup.findGetter(IIIlll111l111.class, "lI1l1IlllI1II1lI1l1llI", Vec3d.class), lookup.findGetter(IIIlll111l111.class, "IIll1lIllll", Box.class), lookup.findGetter(IIIlll111l111.class, "ll1Il1lIIII1", Box.class), lookup.findGetter(IIIlll111l111.class, "llIll1II1IllIII11lI", Box.class), lookup.findGetter(IIIlll111l111.class, "I11111I1l", float.class), lookup.findGetter(IIIlll111l111.class, "I1l1lIIl1Il11Ill1lI1l1lI1I", boolean.class), lookup.findGetter(IIIlll111l111.class, "Il1I1lI1lII1lI1lIIlllI", boolean.class), lookup.findGetter(IIIlll111l111.class, "II1ll1IIllIll1III1l1l1l1l1I1", int.class), lookup.findGetter(IIIlll111l111.class, "l1lII1Il11l1111", float.class), lookup.findGetter(IIIlll111l111.class, "lI1Ill1l11", Box.class), lookup.findGetter(IIIlll111l111.class, "lll111l1lll11I11I1ll1lI", int.class), lookup.findGetter(IIIlll111l111.class, "II11lIl1llIII1llIl", boolean.class), lookup.findGetter(IIIlll111l111.class, "llIlll1I1Illl1", Box[].class), lookup.findGetter(IIIlll111l111.class, "IlIIl111I1lll1llIl1I111III", int.class), lookup.findGetter(IIIlll111l111.class, "lIIlI1l11l1I", float.class))).dynamicInvoker();
                    }
                    catch (Throwable t) {
                        throw new UndeclaredThrowableException(t);
                    }
                    ProcyonInvokeDynamicHelper_11.fence = 1;
                    ProcyonInvokeDynamicHelper_11.handle = handle;
                    ProcyonInvokeDynamicHelper_11.fence = 0;
                }
                return handle;
            }
            
            private static boolean invoke(IIIlll111l111 p0, Object p1) {
                try {
                    return ProcyonInvokeDynamicHelper_11.handle().invokeExact(p0, p1);
                }
                catch (Throwable t) {
                    throw new UndeclaredThrowableException(t);
                }
            }
        }
        
        // This helper class was generated by Procyon to approximate the behavior of an
        // 'invokedynamic' instruction that texture2 doesn't know how to interpret.
        public static final class ProcyonInvokeDynamicHelper_12
        {
            private static final MethodHandles.Lookup LOOKUP = MethodHandles.lookup();
            private static MethodHandle handle;
            private static volatile int fence;
            
            private static MethodHandle handle() {
                final MethodHandle handle = ProcyonInvokeDynamicHelper_12.handle;
                if (handle != null)
                    return handle;
                return ProcyonInvokeDynamicHelper_12.ensureHandle();
            }
            
            private static MethodHandle ensureHandle() {
                ProcyonInvokeDynamicHelper_12.fence = 0;
                MethodHandle handle = ProcyonInvokeDynamicHelper_12.handle;
                if (handle == null) {
                    MethodHandles.Lookup lookup = ProcyonInvokeDynamicHelper_12.LOOKUP;
                    try {
                        handle = ((CallSite)ObjectMethods.bootstrap(lookup, "toString", MethodType.methodType(String.class, IIIlll111l111.class), IIIlll111l111.class, "player;position;arrival;place;potential;health;totem;weakArmor;iframes;lastRaw;rising;popAge;resist;path;pathK;resistMul", lookup.findGetter(IIIlll111l111.class, "IlIIlIII1lIllIIlIllIllI", PlayerEntity.class), lookup.findGetter(IIIlll111l111.class, "lI1l1IlllI1II1lI1l1llI", Vec3d.class), lookup.findGetter(IIIlll111l111.class, "IIll1lIllll", Box.class), lookup.findGetter(IIIlll111l111.class, "ll1Il1lIIII1", Box.class), lookup.findGetter(IIIlll111l111.class, "llIll1II1IllIII11lI", Box.class), lookup.findGetter(IIIlll111l111.class, "I11111I1l", float.class), lookup.findGetter(IIIlll111l111.class, "I1l1lIIl1Il11Ill1lI1l1lI1I", boolean.class), lookup.findGetter(IIIlll111l111.class, "Il1I1lI1lII1lI1lIIlllI", boolean.class), lookup.findGetter(IIIlll111l111.class, "II1ll1IIllIll1III1l1l1l1l1I1", int.class), lookup.findGetter(IIIlll111l111.class, "l1lII1Il11l1111", float.class), lookup.findGetter(IIIlll111l111.class, "lI1Ill1l11", Box.class), lookup.findGetter(IIIlll111l111.class, "lll111l1lll11I11I1ll1lI", int.class), lookup.findGetter(IIIlll111l111.class, "II11lIl1llIII1llIl", boolean.class), lookup.findGetter(IIIlll111l111.class, "llIlll1I1Illl1", Box[].class), lookup.findGetter(IIIlll111l111.class, "IlIIl111I1lll1llIl1I111III", int.class), lookup.findGetter(IIIlll111l111.class, "lIIlI1l11l1I", float.class))).dynamicInvoker();
                    }
                    catch (Throwable t) {
                        throw new UndeclaredThrowableException(t);
                    }
                    ProcyonInvokeDynamicHelper_12.fence = 1;
                    ProcyonInvokeDynamicHelper_12.handle = handle;
                    ProcyonInvokeDynamicHelper_12.fence = 0;
                }
                return handle;
            }
            
            private static String invoke(IIIlll111l111 p0) {
                try {
                    return ProcyonInvokeDynamicHelper_12.handle().invokeExact(p0);
                }
                catch (Throwable t) {
                    throw new UndeclaredThrowableException(t);
                }
            }
        }
    }
    
    public static final class l11II1IIl1IIlIll1IIl
    {
        private final PlayerEntity l11Il1I1IlI1;
        private final float lIIIII1IIl1II1I1ll1111I;
        private final float l1lIIIl1ll;
        private final float value;
        private final boolean I11lllIIl1I11llIIlIIlI1I;
        private static final int __avt = 23070;
        
        @Override
        public final boolean equals(final Object o) {
            return /* invokedynamic(!) */ProcyonInvokeDynamicHelper_13.invoke(this, o);
        }
        
        @Override
        public final String toString() {
            if (l11II1IIl1IIlIll1IIl.__avt == 23070) {
                return /* invokedynamic(!) */ProcyonInvokeDynamicHelper_14.invoke(this);
            }
            throw new IllegalStateException();
        }
        
        private static int __aetherealVaultGate() {
            return 23070;
        }
        
        public boolean I1l1I111Il1l1111IIl1Il() {
            return this.I11lllIIl1I11llIIlIIlI1I;
        }
        
        private l11II1IIl1IIlIll1IIl(final PlayerEntity l11Il1I1IlI1, final float liiiii1IIl1II1I1ll1111I, final float l1lIIIl1ll, final float value, final boolean i11lllIIl1I11llIIlIIlI1I) {
            this.l11Il1I1IlI1 = l11Il1I1IlI1;
            this.lIIIII1IIl1II1I1ll1111I = liiiii1IIl1II1I1ll1111I;
            this.l1lIIIl1ll = l1lIIIl1ll;
            this.value = value;
            this.I11lllIIl1I11llIIlIIlI1I = i11lllIIl1I11llIIlIIlI1I;
        }
        
        public float III1II1lIIIIl1() {
            return this.lIIIII1IIl1II1I1ll1111I;
        }
        
        public PlayerEntity I1II1II1III11Il1() {
            return this.l11Il1I1IlI1;
        }
        
        public float lIIlIlIII1ll11() {
            return this.l1lIIIl1ll;
        }
        
        @Override
        public final int hashCode() {
            if (l11II1IIl1IIlIll1IIl.__avt == 23070) {
                return /* invokedynamic(!) */ProcyonInvokeDynamicHelper_15.invoke(this);
            }
            throw new IllegalStateException();
        }
        
        public float value() {
            return this.value;
        }
        
        // This helper class was generated by Procyon to approximate the behavior of an
        // 'invokedynamic' instruction that texture2 doesn't know how to interpret.
        public static final class ProcyonInvokeDynamicHelper_13
        {
            private static final MethodHandles.Lookup LOOKUP = MethodHandles.lookup();
            private static MethodHandle handle;
            private static volatile int fence;
            
            private static MethodHandle handle() {
                final MethodHandle handle = ProcyonInvokeDynamicHelper_13.handle;
                if (handle != null)
                    return handle;
                return ProcyonInvokeDynamicHelper_13.ensureHandle();
            }
            
            private static MethodHandle ensureHandle() {
                ProcyonInvokeDynamicHelper_13.fence = 0;
                MethodHandle handle = ProcyonInvokeDynamicHelper_13.handle;
                if (handle == null) {
                    MethodHandles.Lookup lookup = ProcyonInvokeDynamicHelper_13.LOOKUP;
                    try {
                        handle = ((CallSite)ObjectMethods.bootstrap(lookup, "equals", MethodType.methodType(boolean.class, l11II1IIl1IIlIll1IIl.class, Object.class), l11II1IIl1IIlIll1IIl.class, "target;damage;self;value;ready", lookup.findGetter(l11II1IIl1IIlIll1IIl.class, "l11Il1I1IlI1", PlayerEntity.class), lookup.findGetter(l11II1IIl1IIlIll1IIl.class, "lIIIII1IIl1II1I1ll1111I", float.class), lookup.findGetter(l11II1IIl1IIlIll1IIl.class, "l1lIIIl1ll", float.class), lookup.findGetter(l11II1IIl1IIlIll1IIl.class, "value", float.class), lookup.findGetter(l11II1IIl1IIlIll1IIl.class, "I11lllIIl1I11llIIlIIlI1I", boolean.class))).dynamicInvoker();
                    }
                    catch (Throwable t) {
                        throw new UndeclaredThrowableException(t);
                    }
                    ProcyonInvokeDynamicHelper_13.fence = 1;
                    ProcyonInvokeDynamicHelper_13.handle = handle;
                    ProcyonInvokeDynamicHelper_13.fence = 0;
                }
                return handle;
            }
            
            private static boolean invoke(l11II1IIl1IIlIll1IIl p0, Object p1) {
                try {
                    return ProcyonInvokeDynamicHelper_13.handle().invokeExact(p0, p1);
                }
                catch (Throwable t) {
                    throw new UndeclaredThrowableException(t);
                }
            }
        }
        
        // This helper class was generated by Procyon to approximate the behavior of an
        // 'invokedynamic' instruction that texture2 doesn't know how to interpret.
        public static final class ProcyonInvokeDynamicHelper_14
        {
            private static final MethodHandles.Lookup LOOKUP = MethodHandles.lookup();
            private static MethodHandle handle;
            private static volatile int fence;
            
            private static MethodHandle handle() {
                final MethodHandle handle = ProcyonInvokeDynamicHelper_14.handle;
                if (handle != null)
                    return handle;
                return ProcyonInvokeDynamicHelper_14.ensureHandle();
            }
            
            private static MethodHandle ensureHandle() {
                ProcyonInvokeDynamicHelper_14.fence = 0;
                MethodHandle handle = ProcyonInvokeDynamicHelper_14.handle;
                if (handle == null) {
                    MethodHandles.Lookup lookup = ProcyonInvokeDynamicHelper_14.LOOKUP;
                    try {
                        handle = ((CallSite)ObjectMethods.bootstrap(lookup, "toString", MethodType.methodType(String.class, l11II1IIl1IIlIll1IIl.class), l11II1IIl1IIlIll1IIl.class, "target;damage;self;value;ready", lookup.findGetter(l11II1IIl1IIlIll1IIl.class, "l11Il1I1IlI1", PlayerEntity.class), lookup.findGetter(l11II1IIl1IIlIll1IIl.class, "lIIIII1IIl1II1I1ll1111I", float.class), lookup.findGetter(l11II1IIl1IIlIll1IIl.class, "l1lIIIl1ll", float.class), lookup.findGetter(l11II1IIl1IIlIll1IIl.class, "value", float.class), lookup.findGetter(l11II1IIl1IIlIll1IIl.class, "I11lllIIl1I11llIIlIIlI1I", boolean.class))).dynamicInvoker();
                    }
                    catch (Throwable t) {
                        throw new UndeclaredThrowableException(t);
                    }
                    ProcyonInvokeDynamicHelper_14.fence = 1;
                    ProcyonInvokeDynamicHelper_14.handle = handle;
                    ProcyonInvokeDynamicHelper_14.fence = 0;
                }
                return handle;
            }
            
            private static String invoke(l11II1IIl1IIlIll1IIl p0) {
                try {
                    return ProcyonInvokeDynamicHelper_14.handle().invokeExact(p0);
                }
                catch (Throwable t) {
                    throw new UndeclaredThrowableException(t);
                }
            }
        }
        
        // This helper class was generated by Procyon to approximate the behavior of an
        // 'invokedynamic' instruction that texture2 doesn't know how to interpret.
        public static final class ProcyonInvokeDynamicHelper_15
        {
            private static final MethodHandles.Lookup LOOKUP = MethodHandles.lookup();
            private static MethodHandle handle;
            private static volatile int fence;
            
            private static MethodHandle handle() {
                final MethodHandle handle = ProcyonInvokeDynamicHelper_15.handle;
                if (handle != null)
                    return handle;
                return ProcyonInvokeDynamicHelper_15.ensureHandle();
            }
            
            private static MethodHandle ensureHandle() {
                ProcyonInvokeDynamicHelper_15.fence = 0;
                MethodHandle handle = ProcyonInvokeDynamicHelper_15.handle;
                if (handle == null) {
                    MethodHandles.Lookup lookup = ProcyonInvokeDynamicHelper_15.LOOKUP;
                    try {
                        handle = ((CallSite)ObjectMethods.bootstrap(lookup, "hashCode", MethodType.methodType(int.class, l11II1IIl1IIlIll1IIl.class), l11II1IIl1IIlIll1IIl.class, "target;damage;self;value;ready", lookup.findGetter(l11II1IIl1IIlIll1IIl.class, "l11Il1I1IlI1", PlayerEntity.class), lookup.findGetter(l11II1IIl1IIlIll1IIl.class, "lIIIII1IIl1II1I1ll1111I", float.class), lookup.findGetter(l11II1IIl1IIlIll1IIl.class, "l1lIIIl1ll", float.class), lookup.findGetter(l11II1IIl1IIlIll1IIl.class, "value", float.class), lookup.findGetter(l11II1IIl1IIlIll1IIl.class, "I11lllIIl1I11llIIlIIlI1I", boolean.class))).dynamicInvoker();
                    }
                    catch (Throwable t) {
                        throw new UndeclaredThrowableException(t);
                    }
                    ProcyonInvokeDynamicHelper_15.fence = 1;
                    ProcyonInvokeDynamicHelper_15.handle = handle;
                    ProcyonInvokeDynamicHelper_15.fence = 0;
                }
                return handle;
            }
            
            private static int invoke(l11II1IIl1IIlIll1IIl p0) {
                try {
                    return ProcyonInvokeDynamicHelper_15.handle().invokeExact(p0);
                }
                catch (Throwable t) {
                    throw new UndeclaredThrowableException(t);
                }
            }
        }
    }
    
    public static final class l1IIl11lI
    {
        private final BlockPos pos;
        private final I1l11IIlIIIll1l1lI1II Il1lll11lIIIIIllIIIIl1I1lll1;
        private final Vec3d lIII1llIII11I11l;
        private final float I1lII11111l11l;
        private final BlockPos Il1IlII1l111ll1IlIIIIl1lI;
        private final BlockPos IIll1II1l1IIIIII11lIIl1l1;
        private final float l11llll11IllIl1111Il1I1l1IIII;
        private final float ll11ll1lIlII;
        private final int ll1l1I111l1llll1ll1IIl1II;
        private static final int __avt = 23070;
        
        public float IIl1l1IIlllII11I1lII111I11lIl1() {
            return this.I1lII11111l11l;
        }
        
        @Override
        public final String toString() {
            if (l1IIl11lI.__avt == 23070) {
                return /* invokedynamic(!) */ProcyonInvokeDynamicHelper_16.invoke(this);
            }
            throw new IllegalStateException();
        }
        
        @Override
        public final boolean equals(final Object o) {
            return /* invokedynamic(!) */ProcyonInvokeDynamicHelper_17.invoke(this, o);
        }
        
        @Override
        public final int hashCode() {
            if (l1IIl11lI.__avt == 23070) {
                return /* invokedynamic(!) */ProcyonInvokeDynamicHelper_18.invoke(this);
            }
            throw new IllegalStateException();
        }
        
        public int I1ll11lI11I1II1I1I1l111lIIlll() {
            return this.ll1l1I111l1llll1ll1IIl1II;
        }
        
        private static int __aetherealVaultGate() {
            return 23070;
        }
        
        public I1l11IIlIIIll1l1lI1II IIIIIllllllI1I1l111() {
            return this.Il1lll11lIIIIIllIIIIl1I1lll1;
        }
        
        public float I11II11ll1l11IlIlI1lll1() {
            return this.ll11ll1lIlII;
        }
        
        public BlockPos Illl1IIIIIl1lIl() {
            return this.Il1IlII1l111ll1IlIIIIl1lI;
        }
        
        public float IIlll1I11I1111l1() {
            return this.l11llll11IllIl1111Il1I1l1IIII;
        }
        
        private l1IIl11lI(final BlockPos pos, final I1l11IIlIIIll1l1lI1II il1lll11lIIIIIllIIIIl1I1lll1, final Vec3d liii1llIII11I11l, final float i1lII11111l11l, final BlockPos il1IlII1l111ll1IlIIIIl1lI, final BlockPos iIll1II1l1IIIIII11lIIl1l1, final float l11llll11IllIl1111Il1I1l1IIII, final float ll11ll1lIlII, final int ll1l1I111l1llll1ll1IIl1II) {
            this.pos = pos;
            this.Il1lll11lIIIIIllIIIIl1I1lll1 = il1lll11lIIIIIllIIIIl1I1lll1;
            this.lIII1llIII11I11l = liii1llIII11I11l;
            this.I1lII11111l11l = i1lII11111l11l;
            this.Il1IlII1l111ll1IlIIIIl1lI = il1IlII1l111ll1IlIIIIl1lI;
            this.IIll1II1l1IIIIII11lIIl1l1 = iIll1II1l1IIIIII11lIIl1l1;
            this.l11llll11IllIl1111Il1I1l1IIII = l11llll11IllIl1111Il1I1l1IIII;
            this.ll11ll1lIlII = ll11ll1lIlII;
            this.ll1l1I111l1llll1ll1IIl1II = ll1l1I111l1llll1ll1IIl1II;
        }
        
        public BlockPos lIl1llllI1l1IIlllI1I() {
            return this.IIll1II1l1IIIIII11lIIl1l1;
        }
        
        public BlockPos pos() {
            return this.pos;
        }
        
        public Vec3d l1Il1l11lIIII1ll1I() {
            return this.lIII1llIII11I11l;
        }
        
        // This helper class was generated by Procyon to approximate the behavior of an
        // 'invokedynamic' instruction that texture2 doesn't know how to interpret.
        public static final class ProcyonInvokeDynamicHelper_16
        {
            private static final MethodHandles.Lookup LOOKUP = MethodHandles.lookup();
            private static MethodHandle handle;
            private static volatile int fence;
            
            private static MethodHandle handle() {
                final MethodHandle handle = ProcyonInvokeDynamicHelper_16.handle;
                if (handle != null)
                    return handle;
                return ProcyonInvokeDynamicHelper_16.ensureHandle();
            }
            
            private static MethodHandle ensureHandle() {
                ProcyonInvokeDynamicHelper_16.fence = 0;
                MethodHandle handle = ProcyonInvokeDynamicHelper_16.handle;
                if (handle == null) {
                    MethodHandles.Lookup lookup = ProcyonInvokeDynamicHelper_16.LOOKUP;
                    try {
                        handle = ((CallSite)ObjectMethods.bootstrap(lookup, "toString", MethodType.methodType(String.class, l1IIl11lI.class), l1IIl11lI.class, "pos;kind;source;power;air;solid;bonus;bound;ticks", lookup.findGetter(l1IIl11lI.class, "pos", BlockPos.class), lookup.findGetter(l1IIl11lI.class, "Il1lll11lIIIIIllIIIIl1I1lll1", I1l11IIlIIIll1l1lI1II.class), lookup.findGetter(l1IIl11lI.class, "lIII1llIII11I11l", Vec3d.class), lookup.findGetter(l1IIl11lI.class, "I1lII11111l11l", float.class), lookup.findGetter(l1IIl11lI.class, "Il1IlII1l111ll1IlIIIIl1lI", BlockPos.class), lookup.findGetter(l1IIl11lI.class, "IIll1II1l1IIIIII11lIIl1l1", BlockPos.class), lookup.findGetter(l1IIl11lI.class, "l11llll11IllIl1111Il1I1l1IIII", float.class), lookup.findGetter(l1IIl11lI.class, "ll11ll1lIlII", float.class), lookup.findGetter(l1IIl11lI.class, "ll1l1I111l1llll1ll1IIl1II", int.class))).dynamicInvoker();
                    }
                    catch (Throwable t) {
                        throw new UndeclaredThrowableException(t);
                    }
                    ProcyonInvokeDynamicHelper_16.fence = 1;
                    ProcyonInvokeDynamicHelper_16.handle = handle;
                    ProcyonInvokeDynamicHelper_16.fence = 0;
                }
                return handle;
            }
            
            private static String invoke(l1IIl11lI p0) {
                try {
                    return ProcyonInvokeDynamicHelper_16.handle().invokeExact(p0);
                }
                catch (Throwable t) {
                    throw new UndeclaredThrowableException(t);
                }
            }
        }
        
        // This helper class was generated by Procyon to approximate the behavior of an
        // 'invokedynamic' instruction that texture2 doesn't know how to interpret.
        public static final class ProcyonInvokeDynamicHelper_17
        {
            private static final MethodHandles.Lookup LOOKUP = MethodHandles.lookup();
            private static MethodHandle handle;
            private static volatile int fence;
            
            private static MethodHandle handle() {
                final MethodHandle handle = ProcyonInvokeDynamicHelper_17.handle;
                if (handle != null)
                    return handle;
                return ProcyonInvokeDynamicHelper_17.ensureHandle();
            }
            
            private static MethodHandle ensureHandle() {
                ProcyonInvokeDynamicHelper_17.fence = 0;
                MethodHandle handle = ProcyonInvokeDynamicHelper_17.handle;
                if (handle == null) {
                    MethodHandles.Lookup lookup = ProcyonInvokeDynamicHelper_17.LOOKUP;
                    try {
                        handle = ((CallSite)ObjectMethods.bootstrap(lookup, "equals", MethodType.methodType(boolean.class, l1IIl11lI.class, Object.class), l1IIl11lI.class, "pos;kind;source;power;air;solid;bonus;bound;ticks", lookup.findGetter(l1IIl11lI.class, "pos", BlockPos.class), lookup.findGetter(l1IIl11lI.class, "Il1lll11lIIIIIllIIIIl1I1lll1", I1l11IIlIIIll1l1lI1II.class), lookup.findGetter(l1IIl11lI.class, "lIII1llIII11I11l", Vec3d.class), lookup.findGetter(l1IIl11lI.class, "I1lII11111l11l", float.class), lookup.findGetter(l1IIl11lI.class, "Il1IlII1l111ll1IlIIIIl1lI", BlockPos.class), lookup.findGetter(l1IIl11lI.class, "IIll1II1l1IIIIII11lIIl1l1", BlockPos.class), lookup.findGetter(l1IIl11lI.class, "l11llll11IllIl1111Il1I1l1IIII", float.class), lookup.findGetter(l1IIl11lI.class, "ll11ll1lIlII", float.class), lookup.findGetter(l1IIl11lI.class, "ll1l1I111l1llll1ll1IIl1II", int.class))).dynamicInvoker();
                    }
                    catch (Throwable t) {
                        throw new UndeclaredThrowableException(t);
                    }
                    ProcyonInvokeDynamicHelper_17.fence = 1;
                    ProcyonInvokeDynamicHelper_17.handle = handle;
                    ProcyonInvokeDynamicHelper_17.fence = 0;
                }
                return handle;
            }
            
            private static boolean invoke(l1IIl11lI p0, Object p1) {
                try {
                    return ProcyonInvokeDynamicHelper_17.handle().invokeExact(p0, p1);
                }
                catch (Throwable t) {
                    throw new UndeclaredThrowableException(t);
                }
            }
        }
        
        // This helper class was generated by Procyon to approximate the behavior of an
        // 'invokedynamic' instruction that texture2 doesn't know how to interpret.
        public static final class ProcyonInvokeDynamicHelper_18
        {
            private static final MethodHandles.Lookup LOOKUP = MethodHandles.lookup();
            private static MethodHandle handle;
            private static volatile int fence;
            
            private static MethodHandle handle() {
                final MethodHandle handle = ProcyonInvokeDynamicHelper_18.handle;
                if (handle != null)
                    return handle;
                return ProcyonInvokeDynamicHelper_18.ensureHandle();
            }
            
            private static MethodHandle ensureHandle() {
                ProcyonInvokeDynamicHelper_18.fence = 0;
                MethodHandle handle = ProcyonInvokeDynamicHelper_18.handle;
                if (handle == null) {
                    MethodHandles.Lookup lookup = ProcyonInvokeDynamicHelper_18.LOOKUP;
                    try {
                        handle = ((CallSite)ObjectMethods.bootstrap(lookup, "hashCode", MethodType.methodType(int.class, l1IIl11lI.class), l1IIl11lI.class, "pos;kind;source;power;air;solid;bonus;bound;ticks", lookup.findGetter(l1IIl11lI.class, "pos", BlockPos.class), lookup.findGetter(l1IIl11lI.class, "Il1lll11lIIIIIllIIIIl1I1lll1", I1l11IIlIIIll1l1lI1II.class), lookup.findGetter(l1IIl11lI.class, "lIII1llIII11I11l", Vec3d.class), lookup.findGetter(l1IIl11lI.class, "I1lII11111l11l", float.class), lookup.findGetter(l1IIl11lI.class, "Il1IlII1l111ll1IlIIIIl1lI", BlockPos.class), lookup.findGetter(l1IIl11lI.class, "IIll1II1l1IIIIII11lIIl1l1", BlockPos.class), lookup.findGetter(l1IIl11lI.class, "l11llll11IllIl1111Il1I1l1IIII", float.class), lookup.findGetter(l1IIl11lI.class, "ll11ll1lIlII", float.class), lookup.findGetter(l1IIl11lI.class, "ll1l1I111l1llll1ll1IIl1II", int.class))).dynamicInvoker();
                    }
                    catch (Throwable t) {
                        throw new UndeclaredThrowableException(t);
                    }
                    ProcyonInvokeDynamicHelper_18.fence = 1;
                    ProcyonInvokeDynamicHelper_18.handle = handle;
                    ProcyonInvokeDynamicHelper_18.fence = 0;
                }
                return handle;
            }
            
            private static int invoke(l1IIl11lI p0) {
                try {
                    return ProcyonInvokeDynamicHelper_18.handle().invokeExact(p0);
                }
                catch (Throwable t) {
                    throw new UndeclaredThrowableException(t);
                }
            }
        }
    }
    
    public static final class lIIl11l111lIIl1ll
    {
        private final BlockPos lIlIIIll1ll11;
        private final EndCrystalEntity lI11II111III11I1111IlIllllI1I1;
        private static final int __avt = 23070;
        
        private static int __aetherealVaultGate() {
            return 23070;
        }
        
        private lIIl11l111lIIl1ll(final BlockPos lIlIIIll1ll11, final EndCrystalEntity li11II111III11I1111IlIllllI1I1) {
            this.lIlIIIll1ll11 = lIlIIIll1ll11;
            this.lI11II111III11I1111IlIllllI1I1 = li11II111III11I1111IlIllllI1I1;
        }
        
        @Override
        public final int hashCode() {
            if (lIIl11l111lIIl1ll.__avt == 23070) {
                return /* invokedynamic(!) */ProcyonInvokeDynamicHelper_19.invoke(this);
            }
            throw new IllegalStateException();
        }
        
        @Override
        public final boolean equals(final Object o) {
            return /* invokedynamic(!) */ProcyonInvokeDynamicHelper_20.invoke(this, o);
        }
        
        public BlockPos pos() {
            return this.lIlIIIll1ll11;
        }
        
        public EndCrystalEntity IIIIIlIIlIll1IlIl11() {
            return this.lI11II111III11I1111IlIllllI1I1;
        }
        
        @Override
        public final String toString() {
            if (lIIl11l111lIIl1ll.__avt == 23070) {
                return /* invokedynamic(!) */ProcyonInvokeDynamicHelper_21.invoke(this);
            }
            throw new IllegalStateException();
        }
        
        // This helper class was generated by Procyon to approximate the behavior of an
        // 'invokedynamic' instruction that texture2 doesn't know how to interpret.
        public static final class ProcyonInvokeDynamicHelper_19
        {
            private static final MethodHandles.Lookup LOOKUP = MethodHandles.lookup();
            private static MethodHandle handle;
            private static volatile int fence;
            
            private static MethodHandle handle() {
                final MethodHandle handle = ProcyonInvokeDynamicHelper_19.handle;
                if (handle != null)
                    return handle;
                return ProcyonInvokeDynamicHelper_19.ensureHandle();
            }
            
            private static MethodHandle ensureHandle() {
                ProcyonInvokeDynamicHelper_19.fence = 0;
                MethodHandle handle = ProcyonInvokeDynamicHelper_19.handle;
                if (handle == null) {
                    MethodHandles.Lookup lookup = ProcyonInvokeDynamicHelper_19.LOOKUP;
                    try {
                        handle = ((CallSite)ObjectMethods.bootstrap(lookup, "hashCode", MethodType.methodType(int.class, lIIl11l111lIIl1ll.class), lIIl11l111lIIl1ll.class, "pos;blocker", lookup.findGetter(lIIl11l111lIIl1ll.class, "lIlIIIll1ll11", BlockPos.class), lookup.findGetter(lIIl11l111lIIl1ll.class, "lI11II111III11I1111IlIllllI1I1", EndCrystalEntity.class))).dynamicInvoker();
                    }
                    catch (Throwable t) {
                        throw new UndeclaredThrowableException(t);
                    }
                    ProcyonInvokeDynamicHelper_19.fence = 1;
                    ProcyonInvokeDynamicHelper_19.handle = handle;
                    ProcyonInvokeDynamicHelper_19.fence = 0;
                }
                return handle;
            }
            
            private static int invoke(lIIl11l111lIIl1ll p0) {
                try {
                    return ProcyonInvokeDynamicHelper_19.handle().invokeExact(p0);
                }
                catch (Throwable t) {
                    throw new UndeclaredThrowableException(t);
                }
            }
        }
        
        // This helper class was generated by Procyon to approximate the behavior of an
        // 'invokedynamic' instruction that texture2 doesn't know how to interpret.
        public static final class ProcyonInvokeDynamicHelper_20
        {
            private static final MethodHandles.Lookup LOOKUP = MethodHandles.lookup();
            private static MethodHandle handle;
            private static volatile int fence;
            
            private static MethodHandle handle() {
                final MethodHandle handle = ProcyonInvokeDynamicHelper_20.handle;
                if (handle != null)
                    return handle;
                return ProcyonInvokeDynamicHelper_20.ensureHandle();
            }
            
            private static MethodHandle ensureHandle() {
                ProcyonInvokeDynamicHelper_20.fence = 0;
                MethodHandle handle = ProcyonInvokeDynamicHelper_20.handle;
                if (handle == null) {
                    MethodHandles.Lookup lookup = ProcyonInvokeDynamicHelper_20.LOOKUP;
                    try {
                        handle = ((CallSite)ObjectMethods.bootstrap(lookup, "equals", MethodType.methodType(boolean.class, lIIl11l111lIIl1ll.class, Object.class), lIIl11l111lIIl1ll.class, "pos;blocker", lookup.findGetter(lIIl11l111lIIl1ll.class, "lIlIIIll1ll11", BlockPos.class), lookup.findGetter(lIIl11l111lIIl1ll.class, "lI11II111III11I1111IlIllllI1I1", EndCrystalEntity.class))).dynamicInvoker();
                    }
                    catch (Throwable t) {
                        throw new UndeclaredThrowableException(t);
                    }
                    ProcyonInvokeDynamicHelper_20.fence = 1;
                    ProcyonInvokeDynamicHelper_20.handle = handle;
                    ProcyonInvokeDynamicHelper_20.fence = 0;
                }
                return handle;
            }
            
            private static boolean invoke(lIIl11l111lIIl1ll p0, Object p1) {
                try {
                    return ProcyonInvokeDynamicHelper_20.handle().invokeExact(p0, p1);
                }
                catch (Throwable t) {
                    throw new UndeclaredThrowableException(t);
                }
            }
        }
        
        // This helper class was generated by Procyon to approximate the behavior of an
        // 'invokedynamic' instruction that texture2 doesn't know how to interpret.
        public static final class ProcyonInvokeDynamicHelper_21
        {
            private static final MethodHandles.Lookup LOOKUP = MethodHandles.lookup();
            private static MethodHandle handle;
            private static volatile int fence;
            
            private static MethodHandle handle() {
                final MethodHandle handle = ProcyonInvokeDynamicHelper_21.handle;
                if (handle != null)
                    return handle;
                return ProcyonInvokeDynamicHelper_21.ensureHandle();
            }
            
            private static MethodHandle ensureHandle() {
                ProcyonInvokeDynamicHelper_21.fence = 0;
                MethodHandle handle = ProcyonInvokeDynamicHelper_21.handle;
                if (handle == null) {
                    MethodHandles.Lookup lookup = ProcyonInvokeDynamicHelper_21.LOOKUP;
                    try {
                        handle = ((CallSite)ObjectMethods.bootstrap(lookup, "toString", MethodType.methodType(String.class, lIIl11l111lIIl1ll.class), lIIl11l111lIIl1ll.class, "pos;blocker", lookup.findGetter(lIIl11l111lIIl1ll.class, "lIlIIIll1ll11", BlockPos.class), lookup.findGetter(lIIl11l111lIIl1ll.class, "lI11II111III11I1111IlIllllI1I1", EndCrystalEntity.class))).dynamicInvoker();
                    }
                    catch (Throwable t) {
                        throw new UndeclaredThrowableException(t);
                    }
                    ProcyonInvokeDynamicHelper_21.fence = 1;
                    ProcyonInvokeDynamicHelper_21.handle = handle;
                    ProcyonInvokeDynamicHelper_21.fence = 0;
                }
                return handle;
            }
            
            private static String invoke(lIIl11l111lIIl1ll p0) {
                try {
                    return ProcyonInvokeDynamicHelper_21.handle().invokeExact(p0);
                }
                catch (Throwable t) {
                    throw new UndeclaredThrowableException(t);
                }
            }
        }
    }
    
    public static final class II1Il11l111II11IIl
    {
        private final Rotation rotation;
        private final double IlIlIIl1ll1I1I1111lIll;
        private final BlockPos lIl1I11I11I1lll;
        private final Direction l1l1Ill111IIIl111ll1ll1;
        private static final int __avt = 23070;
        
        public BlockPos pos() {
            return this.lIl1I11I11I1lll;
        }
        
        public Direction l1llIlI1IlI1I111Ill1111() {
            return this.l1l1Ill111IIIl111ll1ll1;
        }
        
        public Rotation rotation() {
            return this.rotation;
        }
        
        @Override
        public final int hashCode() {
            if (II1Il11l111II11IIl.__avt == 23070) {
                return /* invokedynamic(!) */ProcyonInvokeDynamicHelper_22.invoke(this);
            }
            throw new IllegalStateException();
        }
        
        private II1Il11l111II11IIl(final Rotation rotation, final double ilIlIIl1ll1I1I1111lIll, final BlockPos lIl1I11I11I1lll, final Direction l1l1Ill111IIIl111ll1ll1) {
            this.rotation = rotation;
            this.IlIlIIl1ll1I1I1111lIll = ilIlIIl1ll1I1I1111lIll;
            this.lIl1I11I11I1lll = lIl1I11I11I1lll;
            this.l1l1Ill111IIIl111ll1ll1 = l1l1Ill111IIIl111ll1ll1;
        }
        
        public double equals() {
            return 0.0;
        }
        
        @Override
        public final String toString() {
            if (II1Il11l111II11IIl.__avt == 23070) {
                return /* invokedynamic(!) */ProcyonInvokeDynamicHelper_23.invoke(this);
            }
            throw new IllegalStateException();
        }
        
        public double l1ll1IlIl1I1ll1lII11I1() {
            return this.IlIlIIl1ll1I1I1111lIll;
        }
        
        private static int __aetherealVaultGate() {
            return 23070;
        }
        
        @Override
        public final boolean equals(final Object o) {
            return /* invokedynamic(!) */ProcyonInvokeDynamicHelper_24.invoke(this, o);
        }
        
        // This helper class was generated by Procyon to approximate the behavior of an
        // 'invokedynamic' instruction that texture2 doesn't know how to interpret.
        public static final class ProcyonInvokeDynamicHelper_22
        {
            private static final MethodHandles.Lookup LOOKUP = MethodHandles.lookup();
            private static MethodHandle handle;
            private static volatile int fence;
            
            private static MethodHandle handle() {
                final MethodHandle handle = ProcyonInvokeDynamicHelper_22.handle;
                if (handle != null)
                    return handle;
                return ProcyonInvokeDynamicHelper_22.ensureHandle();
            }
            
            private static MethodHandle ensureHandle() {
                ProcyonInvokeDynamicHelper_22.fence = 0;
                MethodHandle handle = ProcyonInvokeDynamicHelper_22.handle;
                if (handle == null) {
                    MethodHandles.Lookup lookup = ProcyonInvokeDynamicHelper_22.LOOKUP;
                    try {
                        handle = ((CallSite)ObjectMethods.bootstrap(lookup, "hashCode", MethodType.methodType(int.class, II1Il11l111II11IIl.class), II1Il11l111II11IIl.class, "rotation;cost;pos;side", lookup.findGetter(II1Il11l111II11IIl.class, "rotation", Rotation.class), lookup.findGetter(II1Il11l111II11IIl.class, "IlIlIIl1ll1I1I1111lIll", double.class), lookup.findGetter(II1Il11l111II11IIl.class, "lIl1I11I11I1lll", BlockPos.class), lookup.findGetter(II1Il11l111II11IIl.class, "l1l1Ill111IIIl111ll1ll1", Direction.class))).dynamicInvoker();
                    }
                    catch (Throwable t) {
                        throw new UndeclaredThrowableException(t);
                    }
                    ProcyonInvokeDynamicHelper_22.fence = 1;
                    ProcyonInvokeDynamicHelper_22.handle = handle;
                    ProcyonInvokeDynamicHelper_22.fence = 0;
                }
                return handle;
            }
            
            private static int invoke(II1Il11l111II11IIl p0) {
                try {
                    return ProcyonInvokeDynamicHelper_22.handle().invokeExact(p0);
                }
                catch (Throwable t) {
                    throw new UndeclaredThrowableException(t);
                }
            }
        }
        
        // This helper class was generated by Procyon to approximate the behavior of an
        // 'invokedynamic' instruction that texture2 doesn't know how to interpret.
        public static final class ProcyonInvokeDynamicHelper_23
        {
            private static final MethodHandles.Lookup LOOKUP = MethodHandles.lookup();
            private static MethodHandle handle;
            private static volatile int fence;
            
            private static MethodHandle handle() {
                final MethodHandle handle = ProcyonInvokeDynamicHelper_23.handle;
                if (handle != null)
                    return handle;
                return ProcyonInvokeDynamicHelper_23.ensureHandle();
            }
            
            private static MethodHandle ensureHandle() {
                ProcyonInvokeDynamicHelper_23.fence = 0;
                MethodHandle handle = ProcyonInvokeDynamicHelper_23.handle;
                if (handle == null) {
                    MethodHandles.Lookup lookup = ProcyonInvokeDynamicHelper_23.LOOKUP;
                    try {
                        handle = ((CallSite)ObjectMethods.bootstrap(lookup, "toString", MethodType.methodType(String.class, II1Il11l111II11IIl.class), II1Il11l111II11IIl.class, "rotation;cost;pos;side", lookup.findGetter(II1Il11l111II11IIl.class, "rotation", Rotation.class), lookup.findGetter(II1Il11l111II11IIl.class, "IlIlIIl1ll1I1I1111lIll", double.class), lookup.findGetter(II1Il11l111II11IIl.class, "lIl1I11I11I1lll", BlockPos.class), lookup.findGetter(II1Il11l111II11IIl.class, "l1l1Ill111IIIl111ll1ll1", Direction.class))).dynamicInvoker();
                    }
                    catch (Throwable t) {
                        throw new UndeclaredThrowableException(t);
                    }
                    ProcyonInvokeDynamicHelper_23.fence = 1;
                    ProcyonInvokeDynamicHelper_23.handle = handle;
                    ProcyonInvokeDynamicHelper_23.fence = 0;
                }
                return handle;
            }
            
            private static String invoke(II1Il11l111II11IIl p0) {
                try {
                    return ProcyonInvokeDynamicHelper_23.handle().invokeExact(p0);
                }
                catch (Throwable t) {
                    throw new UndeclaredThrowableException(t);
                }
            }
        }
        
        // This helper class was generated by Procyon to approximate the behavior of an
        // 'invokedynamic' instruction that texture2 doesn't know how to interpret.
        public static final class ProcyonInvokeDynamicHelper_24
        {
            private static final MethodHandles.Lookup LOOKUP = MethodHandles.lookup();
            private static MethodHandle handle;
            private static volatile int fence;
            
            private static MethodHandle handle() {
                final MethodHandle handle = ProcyonInvokeDynamicHelper_24.handle;
                if (handle != null)
                    return handle;
                return ProcyonInvokeDynamicHelper_24.ensureHandle();
            }
            
            private static MethodHandle ensureHandle() {
                ProcyonInvokeDynamicHelper_24.fence = 0;
                MethodHandle handle = ProcyonInvokeDynamicHelper_24.handle;
                if (handle == null) {
                    MethodHandles.Lookup lookup = ProcyonInvokeDynamicHelper_24.LOOKUP;
                    try {
                        handle = ((CallSite)ObjectMethods.bootstrap(lookup, "equals", MethodType.methodType(boolean.class, II1Il11l111II11IIl.class, Object.class), II1Il11l111II11IIl.class, "rotation;cost;pos;side", lookup.findGetter(II1Il11l111II11IIl.class, "rotation", Rotation.class), lookup.findGetter(II1Il11l111II11IIl.class, "IlIlIIl1ll1I1I1111lIll", double.class), lookup.findGetter(II1Il11l111II11IIl.class, "lIl1I11I11I1lll", BlockPos.class), lookup.findGetter(II1Il11l111II11IIl.class, "l1l1Ill111IIIl111ll1ll1", Direction.class))).dynamicInvoker();
                    }
                    catch (Throwable t) {
                        throw new UndeclaredThrowableException(t);
                    }
                    ProcyonInvokeDynamicHelper_24.fence = 1;
                    ProcyonInvokeDynamicHelper_24.handle = handle;
                    ProcyonInvokeDynamicHelper_24.fence = 0;
                }
                return handle;
            }
            
            private static boolean invoke(II1Il11l111II11IIl p0, Object p1) {
                try {
                    return ProcyonInvokeDynamicHelper_24.handle().invokeExact(p0, p1);
                }
                catch (Throwable t) {
                    throw new UndeclaredThrowableException(t);
                }
            }
        }
    }
    
    public static final class MojangApi
    {
        private final BlockPos l1l1Ill1I11ll111;
        private final Vec3d lIll11IlIIIIl11I;
        private final BlockPos l1lIIIll1lIllI;
        private final float I1I1l1I111lII1Ill1;
        private final float IlllI11Ill1IllIl1lIlIll;
        private final boolean lIIIllI1lIlllII1IIl1II1l1l;
        private static final int __avt = 23070;
        
        public float IIl1l1IIlllII11I1lII111I11lIl1() {
            return this.IlllI11Ill1IllIl1lIlIll;
        }
        
        private static int __aetherealVaultGate() {
            return 23070;
        }
        
        public BlockPos IlIl1II11l1III1IlIIl1l1II() {
            return this.l1l1Ill1I11ll111;
        }
        
        private MojangApi(final BlockPos l1l1Ill1I11ll111, final Vec3d lIll11IlIIIIl11I, final BlockPos l1lIIIll1lIllI, final float i1I1l1I111lII1Ill1, final float illlI11Ill1IllIl1lIlIll, final boolean liiIllI1lIlllII1IIl1II1l1l) {
            this.l1l1Ill1I11ll111 = l1l1Ill1I11ll111;
            this.lIll11IlIIIIl11I = lIll11IlIIIIl11I;
            this.l1lIIIll1lIllI = l1lIIIll1lIllI;
            this.I1I1l1I111lII1Ill1 = i1I1l1I111lII1Ill1;
            this.IlllI11Ill1IllIl1lIlIll = illlI11Ill1IllIl1lIlIll;
            this.lIIIllI1lIlllII1IIl1II1l1l = liiIllI1lIlllII1IIl1II1l1l;
        }
        
        @Override
        public final String toString() {
            if (MojangApi.__avt == 23070) {
                return /* invokedynamic(!) */ProcyonInvokeDynamicHelper_25.invoke(this);
            }
            throw new IllegalStateException();
        }
        
        public float III1II1lIIIIl1() {
            return this.I1I1l1I111lII1Ill1;
        }
        
        @Override
        public final boolean equals(final Object o) {
            return /* invokedynamic(!) */ProcyonInvokeDynamicHelper_26.invoke(this, o);
        }
        
        @Override
        public final int hashCode() {
            if (MojangApi.__avt == 23070) {
                return /* invokedynamic(!) */ProcyonInvokeDynamicHelper_27.invoke(this);
            }
            throw new IllegalStateException();
        }
        
        public Vec3d l1Il1l11lIIII1ll1I() {
            return this.lIll11IlIIIIl11I;
        }
        
        public BlockPos Illl1IIIIIl1lIl() {
            return this.l1lIIIll1lIllI;
        }
        
        public boolean I1lIllIIlIl1I1I() {
            return this.lIIIllI1lIlllII1IIl1II1l1l;
        }
        
        // This helper class was generated by Procyon to approximate the behavior of an
        // 'invokedynamic' instruction that texture2 doesn't know how to interpret.
        public static final class ProcyonInvokeDynamicHelper_25
        {
            private static final MethodHandles.Lookup LOOKUP = MethodHandles.lookup();
            private static MethodHandle handle;
            private static volatile int fence;
            
            private static MethodHandle handle() {
                final MethodHandle handle = ProcyonInvokeDynamicHelper_25.handle;
                if (handle != null)
                    return handle;
                return ProcyonInvokeDynamicHelper_25.ensureHandle();
            }
            
            private static MethodHandle ensureHandle() {
                ProcyonInvokeDynamicHelper_25.fence = 0;
                MethodHandle handle = ProcyonInvokeDynamicHelper_25.handle;
                if (handle == null) {
                    MethodHandles.Lookup lookup = ProcyonInvokeDynamicHelper_25.LOOKUP;
                    try {
                        handle = ((CallSite)ObjectMethods.bootstrap(lookup, "toString", MethodType.methodType(String.class, MojangApi.class), MojangApi.class, "base;source;air;damage;power;certain", lookup.findGetter(MojangApi.class, "l1l1Ill1I11ll111", BlockPos.class), lookup.findGetter(MojangApi.class, "lIll11IlIIIIl11I", Vec3d.class), lookup.findGetter(MojangApi.class, "l1lIIIll1lIllI", BlockPos.class), lookup.findGetter(MojangApi.class, "I1I1l1I111lII1Ill1", float.class), lookup.findGetter(MojangApi.class, "IlllI11Ill1IllIl1lIlIll", float.class), lookup.findGetter(MojangApi.class, "lIIIllI1lIlllII1IIl1II1l1l", boolean.class))).dynamicInvoker();
                    }
                    catch (Throwable t) {
                        throw new UndeclaredThrowableException(t);
                    }
                    ProcyonInvokeDynamicHelper_25.fence = 1;
                    ProcyonInvokeDynamicHelper_25.handle = handle;
                    ProcyonInvokeDynamicHelper_25.fence = 0;
                }
                return handle;
            }
            
            private static String invoke(MojangApi p0) {
                try {
                    return ProcyonInvokeDynamicHelper_25.handle().invokeExact(p0);
                }
                catch (Throwable t) {
                    throw new UndeclaredThrowableException(t);
                }
            }
        }
        
        // This helper class was generated by Procyon to approximate the behavior of an
        // 'invokedynamic' instruction that texture2 doesn't know how to interpret.
        public static final class ProcyonInvokeDynamicHelper_26
        {
            private static final MethodHandles.Lookup LOOKUP = MethodHandles.lookup();
            private static MethodHandle handle;
            private static volatile int fence;
            
            private static MethodHandle handle() {
                final MethodHandle handle = ProcyonInvokeDynamicHelper_26.handle;
                if (handle != null)
                    return handle;
                return ProcyonInvokeDynamicHelper_26.ensureHandle();
            }
            
            private static MethodHandle ensureHandle() {
                ProcyonInvokeDynamicHelper_26.fence = 0;
                MethodHandle handle = ProcyonInvokeDynamicHelper_26.handle;
                if (handle == null) {
                    MethodHandles.Lookup lookup = ProcyonInvokeDynamicHelper_26.LOOKUP;
                    try {
                        handle = ((CallSite)ObjectMethods.bootstrap(lookup, "equals", MethodType.methodType(boolean.class, MojangApi.class, Object.class), MojangApi.class, "base;source;air;damage;power;certain", lookup.findGetter(MojangApi.class, "l1l1Ill1I11ll111", BlockPos.class), lookup.findGetter(MojangApi.class, "lIll11IlIIIIl11I", Vec3d.class), lookup.findGetter(MojangApi.class, "l1lIIIll1lIllI", BlockPos.class), lookup.findGetter(MojangApi.class, "I1I1l1I111lII1Ill1", float.class), lookup.findGetter(MojangApi.class, "IlllI11Ill1IllIl1lIlIll", float.class), lookup.findGetter(MojangApi.class, "lIIIllI1lIlllII1IIl1II1l1l", boolean.class))).dynamicInvoker();
                    }
                    catch (Throwable t) {
                        throw new UndeclaredThrowableException(t);
                    }
                    ProcyonInvokeDynamicHelper_26.fence = 1;
                    ProcyonInvokeDynamicHelper_26.handle = handle;
                    ProcyonInvokeDynamicHelper_26.fence = 0;
                }
                return handle;
            }
            
            private static boolean invoke(MojangApi p0, Object p1) {
                try {
                    return ProcyonInvokeDynamicHelper_26.handle().invokeExact(p0, p1);
                }
                catch (Throwable t) {
                    throw new UndeclaredThrowableException(t);
                }
            }
        }
        
        // This helper class was generated by Procyon to approximate the behavior of an
        // 'invokedynamic' instruction that texture2 doesn't know how to interpret.
        public static final class ProcyonInvokeDynamicHelper_27
        {
            private static final MethodHandles.Lookup LOOKUP = MethodHandles.lookup();
            private static MethodHandle handle;
            private static volatile int fence;
            
            private static MethodHandle handle() {
                final MethodHandle handle = ProcyonInvokeDynamicHelper_27.handle;
                if (handle != null)
                    return handle;
                return ProcyonInvokeDynamicHelper_27.ensureHandle();
            }
            
            private static MethodHandle ensureHandle() {
                ProcyonInvokeDynamicHelper_27.fence = 0;
                MethodHandle handle = ProcyonInvokeDynamicHelper_27.handle;
                if (handle == null) {
                    MethodHandles.Lookup lookup = ProcyonInvokeDynamicHelper_27.LOOKUP;
                    try {
                        handle = ((CallSite)ObjectMethods.bootstrap(lookup, "hashCode", MethodType.methodType(int.class, MojangApi.class), MojangApi.class, "base;source;air;damage;power;certain", lookup.findGetter(MojangApi.class, "l1l1Ill1I11ll111", BlockPos.class), lookup.findGetter(MojangApi.class, "lIll11IlIIIIl11I", Vec3d.class), lookup.findGetter(MojangApi.class, "l1lIIIll1lIllI", BlockPos.class), lookup.findGetter(MojangApi.class, "I1I1l1I111lII1Ill1", float.class), lookup.findGetter(MojangApi.class, "IlllI11Ill1IllIl1lIlIll", float.class), lookup.findGetter(MojangApi.class, "lIIIllI1lIlllII1IIl1II1l1l", boolean.class))).dynamicInvoker();
                    }
                    catch (Throwable t) {
                        throw new UndeclaredThrowableException(t);
                    }
                    ProcyonInvokeDynamicHelper_27.fence = 1;
                    ProcyonInvokeDynamicHelper_27.handle = handle;
                    ProcyonInvokeDynamicHelper_27.fence = 0;
                }
                return handle;
            }
            
            private static int invoke(MojangApi p0) {
                try {
                    return ProcyonInvokeDynamicHelper_27.handle().invokeExact(p0);
                }
                catch (Throwable t) {
                    throw new UndeclaredThrowableException(t);
                }
            }
        }
    }
    
    public static final class Animation
    {
        private final List<MojangApi> ll11III11I1Ill1ll11ll111IllI;
        private final Box l11llIl11I11l1I1lIIlI;
        private final BlockPos IlIll1I11II11llll1II;
        private final Item IIIlI1lI111l;
        private final boolean IIIIlIlI1lI;
        private final boolean I11111IlIIll1II11IlIlll;
        private static final int __avt = 23070;
        
        public boolean l11llllI11l1lI1lIl1() {
            return this.IIIIlIlI1lI;
        }
        
        private static int __aetherealVaultGate() {
            return 23070;
        }
        
        public List<MojangApi> lllll1l() {
            return this.ll11III11I1Ill1ll11ll111IllI;
        }
        
        @Override
        public final String toString() {
            if (Animation.__avt == 23070) {
                return /* invokedynamic(!) */ProcyonInvokeDynamicHelper_28.invoke(this);
            }
            throw new IllegalStateException();
        }
        
        public Box lIl11l1lllI1ll1l() {
            return this.l11llIl11I11l1I1lIIlI;
        }
        
        @Override
        public final int hashCode() {
            if (Animation.__avt == 23070) {
                return /* invokedynamic(!) */ProcyonInvokeDynamicHelper_29.invoke(this);
            }
            throw new IllegalStateException();
        }
        
        private Animation(final List<MojangApi> ll11III11I1Ill1ll11ll111IllI, final Box l11llIl11I11l1I1lIIlI, final BlockPos ilIll1I11II11llll1II, final Item iiIlI1lI111l, final boolean iiiIlIlI1lI, final boolean i11111IlIIll1II11IlIlll) {
            this.ll11III11I1Ill1ll11ll111IllI = ll11III11I1Ill1ll11ll111IllI;
            this.l11llIl11I11l1I1lIIlI = l11llIl11I11l1I1lIIlI;
            this.IlIll1I11II11llll1II = ilIll1I11II11llll1II;
            this.IIIlI1lI111l = iiIlI1lI111l;
            this.IIIIlIlI1lI = iiiIlIlI1lI;
            this.I11111IlIIll1II11IlIlll = i11111IlIIll1II11IlIlll;
        }
        
        public BlockPos lII1Il111I1() {
            return this.IlIll1I11II11llll1II;
        }
        
        public boolean I1lIllIIlIl1I1I() {
            return this.I11111IlIIll1II11IlIlll;
        }
        
        public Item l1llIlII1llI1l1llllll1llII1l1() {
            return this.IIIlI1lI111l;
        }
        
        @Override
        public final boolean equals(final Object o) {
            return /* invokedynamic(!) */ProcyonInvokeDynamicHelper_30.invoke(this, o);
        }
        
        // This helper class was generated by Procyon to approximate the behavior of an
        // 'invokedynamic' instruction that texture2 doesn't know how to interpret.
        public static final class ProcyonInvokeDynamicHelper_28
        {
            private static final MethodHandles.Lookup LOOKUP = MethodHandles.lookup();
            private static MethodHandle handle;
            private static volatile int fence;
            
            private static MethodHandle handle() {
                final MethodHandle handle = ProcyonInvokeDynamicHelper_28.handle;
                if (handle != null)
                    return handle;
                return ProcyonInvokeDynamicHelper_28.ensureHandle();
            }
            
            private static MethodHandle ensureHandle() {
                ProcyonInvokeDynamicHelper_28.fence = 0;
                MethodHandle handle = ProcyonInvokeDynamicHelper_28.handle;
                if (handle == null) {
                    MethodHandles.Lookup lookup = ProcyonInvokeDynamicHelper_28.LOOKUP;
                    try {
                        handle = ((CallSite)ObjectMethods.bootstrap(lookup, "toString", MethodType.methodType(String.class, Animation.class), Animation.class, "dangers;self;feet;item;urgent;certain", lookup.findGetter(Animation.class, "ll11III11I1Ill1ll11ll111IllI", List.class), lookup.findGetter(Animation.class, "l11llIl11I11l1I1lIIlI", Box.class), lookup.findGetter(Animation.class, "IlIll1I11II11llll1II", BlockPos.class), lookup.findGetter(Animation.class, "IIIlI1lI111l", Item.class), lookup.findGetter(Animation.class, "IIIIlIlI1lI", boolean.class), lookup.findGetter(Animation.class, "I11111IlIIll1II11IlIlll", boolean.class))).dynamicInvoker();
                    }
                    catch (Throwable t) {
                        throw new UndeclaredThrowableException(t);
                    }
                    ProcyonInvokeDynamicHelper_28.fence = 1;
                    ProcyonInvokeDynamicHelper_28.handle = handle;
                    ProcyonInvokeDynamicHelper_28.fence = 0;
                }
                return handle;
            }
            
            private static String invoke(Animation p0) {
                try {
                    return ProcyonInvokeDynamicHelper_28.handle().invokeExact(p0);
                }
                catch (Throwable t) {
                    throw new UndeclaredThrowableException(t);
                }
            }
        }
        
        // This helper class was generated by Procyon to approximate the behavior of an
        // 'invokedynamic' instruction that texture2 doesn't know how to interpret.
        public static final class ProcyonInvokeDynamicHelper_29
        {
            private static final MethodHandles.Lookup LOOKUP = MethodHandles.lookup();
            private static MethodHandle handle;
            private static volatile int fence;
            
            private static MethodHandle handle() {
                final MethodHandle handle = ProcyonInvokeDynamicHelper_29.handle;
                if (handle != null)
                    return handle;
                return ProcyonInvokeDynamicHelper_29.ensureHandle();
            }
            
            private static MethodHandle ensureHandle() {
                ProcyonInvokeDynamicHelper_29.fence = 0;
                MethodHandle handle = ProcyonInvokeDynamicHelper_29.handle;
                if (handle == null) {
                    MethodHandles.Lookup lookup = ProcyonInvokeDynamicHelper_29.LOOKUP;
                    try {
                        handle = ((CallSite)ObjectMethods.bootstrap(lookup, "hashCode", MethodType.methodType(int.class, Animation.class), Animation.class, "dangers;self;feet;item;urgent;certain", lookup.findGetter(Animation.class, "ll11III11I1Ill1ll11ll111IllI", List.class), lookup.findGetter(Animation.class, "l11llIl11I11l1I1lIIlI", Box.class), lookup.findGetter(Animation.class, "IlIll1I11II11llll1II", BlockPos.class), lookup.findGetter(Animation.class, "IIIlI1lI111l", Item.class), lookup.findGetter(Animation.class, "IIIIlIlI1lI", boolean.class), lookup.findGetter(Animation.class, "I11111IlIIll1II11IlIlll", boolean.class))).dynamicInvoker();
                    }
                    catch (Throwable t) {
                        throw new UndeclaredThrowableException(t);
                    }
                    ProcyonInvokeDynamicHelper_29.fence = 1;
                    ProcyonInvokeDynamicHelper_29.handle = handle;
                    ProcyonInvokeDynamicHelper_29.fence = 0;
                }
                return handle;
            }
            
            private static int invoke(Animation p0) {
                try {
                    return ProcyonInvokeDynamicHelper_29.handle().invokeExact(p0);
                }
                catch (Throwable t) {
                    throw new UndeclaredThrowableException(t);
                }
            }
        }
        
        // This helper class was generated by Procyon to approximate the behavior of an
        // 'invokedynamic' instruction that texture2 doesn't know how to interpret.
        public static final class ProcyonInvokeDynamicHelper_30
        {
            private static final MethodHandles.Lookup LOOKUP = MethodHandles.lookup();
            private static MethodHandle handle;
            private static volatile int fence;
            
            private static MethodHandle handle() {
                final MethodHandle handle = ProcyonInvokeDynamicHelper_30.handle;
                if (handle != null)
                    return handle;
                return ProcyonInvokeDynamicHelper_30.ensureHandle();
            }
            
            private static MethodHandle ensureHandle() {
                ProcyonInvokeDynamicHelper_30.fence = 0;
                MethodHandle handle = ProcyonInvokeDynamicHelper_30.handle;
                if (handle == null) {
                    MethodHandles.Lookup lookup = ProcyonInvokeDynamicHelper_30.LOOKUP;
                    try {
                        handle = ((CallSite)ObjectMethods.bootstrap(lookup, "equals", MethodType.methodType(boolean.class, Animation.class, Object.class), Animation.class, "dangers;self;feet;item;urgent;certain", lookup.findGetter(Animation.class, "ll11III11I1Ill1ll11ll111IllI", List.class), lookup.findGetter(Animation.class, "l11llIl11I11l1I1lIIlI", Box.class), lookup.findGetter(Animation.class, "IlIll1I11II11llll1II", BlockPos.class), lookup.findGetter(Animation.class, "IIIlI1lI111l", Item.class), lookup.findGetter(Animation.class, "IIIIlIlI1lI", boolean.class), lookup.findGetter(Animation.class, "I11111IlIIll1II11IlIlll", boolean.class))).dynamicInvoker();
                    }
                    catch (Throwable t) {
                        throw new UndeclaredThrowableException(t);
                    }
                    ProcyonInvokeDynamicHelper_30.fence = 1;
                    ProcyonInvokeDynamicHelper_30.handle = handle;
                    ProcyonInvokeDynamicHelper_30.fence = 0;
                }
                return handle;
            }
            
            private static boolean invoke(Animation p0, Object p1) {
                try {
                    return ProcyonInvokeDynamicHelper_30.handle().invokeExact(p0, p1);
                }
                catch (Throwable t) {
                    throw new UndeclaredThrowableException(t);
                }
            }
        }
    }
    
    public static final class lIll1Il1lll111l11l1I1llllI
    {
        private final long IIlIIIlIl11lllIlIl1IlI111l111;
        private final int ll11IIl11lIll1l1I;
        private static final int __avt = 23070;
        
        @Override
        public final boolean equals(final Object o) {
            return /* invokedynamic(!) */ProcyonInvokeDynamicHelper_31.invoke(this, o);
        }
        
        public long III1II11lIIIl1llIlllIl1() {
            return this.IIlIIIlIl11lllIlIl1IlI111l111;
        }
        
        @Override
        public final int hashCode() {
            if (lIll1Il1lll111l11l1I1llllI.__avt == 23070) {
                return /* invokedynamic(!) */ProcyonInvokeDynamicHelper_32.invoke(this);
            }
            throw new IllegalStateException();
        }
        
        @Override
        public final String toString() {
            if (lIll1Il1lll111l11l1I1llllI.__avt == 23070) {
                return /* invokedynamic(!) */ProcyonInvokeDynamicHelper_33.invoke(this);
            }
            throw new IllegalStateException();
        }
        
        public int IlIll11lI1I() {
            return this.ll11IIl11lIll1l1I;
        }
        
        private lIll1Il1lll111l11l1I1llllI(final long iIlIIIlIl11lllIlIl1IlI111l111, final int ll11IIl11lIll1l1I) {
            this.IIlIIIlIl11lllIlIl1IlI111l111 = iIlIIIlIl11lllIlIl1IlI111l111;
            this.ll11IIl11lIll1l1I = ll11IIl11lIll1l1I;
        }
        
        private static int __aetherealVaultGate() {
            return 23070;
        }
        
        // This helper class was generated by Procyon to approximate the behavior of an
        // 'invokedynamic' instruction that texture2 doesn't know how to interpret.
        public static final class ProcyonInvokeDynamicHelper_31
        {
            private static final MethodHandles.Lookup LOOKUP = MethodHandles.lookup();
            private static MethodHandle handle;
            private static volatile int fence;
            
            private static MethodHandle handle() {
                final MethodHandle handle = ProcyonInvokeDynamicHelper_31.handle;
                if (handle != null)
                    return handle;
                return ProcyonInvokeDynamicHelper_31.ensureHandle();
            }
            
            private static MethodHandle ensureHandle() {
                ProcyonInvokeDynamicHelper_31.fence = 0;
                MethodHandle handle = ProcyonInvokeDynamicHelper_31.handle;
                if (handle == null) {
                    MethodHandles.Lookup lookup = ProcyonInvokeDynamicHelper_31.LOOKUP;
                    try {
                        handle = ((CallSite)ObjectMethods.bootstrap(lookup, "equals", MethodType.methodType(boolean.class, lIll1Il1lll111l11l1I1llllI.class, Object.class), lIll1Il1lll111l11l1I1llllI.class, "pos;progress", lookup.findGetter(lIll1Il1lll111l11l1I1llllI.class, "IIlIIIlIl11lllIlIl1IlI111l111", long.class), lookup.findGetter(lIll1Il1lll111l11l1I1llllI.class, "ll11IIl11lIll1l1I", int.class))).dynamicInvoker();
                    }
                    catch (Throwable t) {
                        throw new UndeclaredThrowableException(t);
                    }
                    ProcyonInvokeDynamicHelper_31.fence = 1;
                    ProcyonInvokeDynamicHelper_31.handle = handle;
                    ProcyonInvokeDynamicHelper_31.fence = 0;
                }
                return handle;
            }
            
            private static boolean invoke(lIll1Il1lll111l11l1I1llllI p0, Object p1) {
                try {
                    return ProcyonInvokeDynamicHelper_31.handle().invokeExact(p0, p1);
                }
                catch (Throwable t) {
                    throw new UndeclaredThrowableException(t);
                }
            }
        }
        
        // This helper class was generated by Procyon to approximate the behavior of an
        // 'invokedynamic' instruction that texture2 doesn't know how to interpret.
        public static final class ProcyonInvokeDynamicHelper_32
        {
            private static final MethodHandles.Lookup LOOKUP = MethodHandles.lookup();
            private static MethodHandle handle;
            private static volatile int fence;
            
            private static MethodHandle handle() {
                final MethodHandle handle = ProcyonInvokeDynamicHelper_32.handle;
                if (handle != null)
                    return handle;
                return ProcyonInvokeDynamicHelper_32.ensureHandle();
            }
            
            private static MethodHandle ensureHandle() {
                ProcyonInvokeDynamicHelper_32.fence = 0;
                MethodHandle handle = ProcyonInvokeDynamicHelper_32.handle;
                if (handle == null) {
                    MethodHandles.Lookup lookup = ProcyonInvokeDynamicHelper_32.LOOKUP;
                    try {
                        handle = ((CallSite)ObjectMethods.bootstrap(lookup, "hashCode", MethodType.methodType(int.class, lIll1Il1lll111l11l1I1llllI.class), lIll1Il1lll111l11l1I1llllI.class, "pos;progress", lookup.findGetter(lIll1Il1lll111l11l1I1llllI.class, "IIlIIIlIl11lllIlIl1IlI111l111", long.class), lookup.findGetter(lIll1Il1lll111l11l1I1llllI.class, "ll11IIl11lIll1l1I", int.class))).dynamicInvoker();
                    }
                    catch (Throwable t) {
                        throw new UndeclaredThrowableException(t);
                    }
                    ProcyonInvokeDynamicHelper_32.fence = 1;
                    ProcyonInvokeDynamicHelper_32.handle = handle;
                    ProcyonInvokeDynamicHelper_32.fence = 0;
                }
                return handle;
            }
            
            private static int invoke(lIll1Il1lll111l11l1I1llllI p0) {
                try {
                    return ProcyonInvokeDynamicHelper_32.handle().invokeExact(p0);
                }
                catch (Throwable t) {
                    throw new UndeclaredThrowableException(t);
                }
            }
        }
        
        // This helper class was generated by Procyon to approximate the behavior of an
        // 'invokedynamic' instruction that texture2 doesn't know how to interpret.
        public static final class ProcyonInvokeDynamicHelper_33
        {
            private static final MethodHandles.Lookup LOOKUP = MethodHandles.lookup();
            private static MethodHandle handle;
            private static volatile int fence;
            
            private static MethodHandle handle() {
                final MethodHandle handle = ProcyonInvokeDynamicHelper_33.handle;
                if (handle != null)
                    return handle;
                return ProcyonInvokeDynamicHelper_33.ensureHandle();
            }
            
            private static MethodHandle ensureHandle() {
                ProcyonInvokeDynamicHelper_33.fence = 0;
                MethodHandle handle = ProcyonInvokeDynamicHelper_33.handle;
                if (handle == null) {
                    MethodHandles.Lookup lookup = ProcyonInvokeDynamicHelper_33.LOOKUP;
                    try {
                        handle = ((CallSite)ObjectMethods.bootstrap(lookup, "toString", MethodType.methodType(String.class, lIll1Il1lll111l11l1I1llllI.class), lIll1Il1lll111l11l1I1llllI.class, "pos;progress", lookup.findGetter(lIll1Il1lll111l11l1I1llllI.class, "IIlIIIlIl11lllIlIl1IlI111l111", long.class), lookup.findGetter(lIll1Il1lll111l11l1I1llllI.class, "ll11IIl11lIll1l1I", int.class))).dynamicInvoker();
                    }
                    catch (Throwable t) {
                        throw new UndeclaredThrowableException(t);
                    }
                    ProcyonInvokeDynamicHelper_33.fence = 1;
                    ProcyonInvokeDynamicHelper_33.handle = handle;
                    ProcyonInvokeDynamicHelper_33.fence = 0;
                }
                return handle;
            }
            
            private static String invoke(lIll1Il1lll111l11l1I1llllI p0) {
                try {
                    return ProcyonInvokeDynamicHelper_33.handle().invokeExact(p0);
                }
                catch (Throwable t) {
                    throw new UndeclaredThrowableException(t);
                }
            }
        }
    }
    
    public static final class IllI1l1l1
    {
        private final Vec3d IIllllllllIlll1IlIlIIl1I11lII;
        private final float lllIl111lI11II;
        private static final int __avt = 23070;
        
        @Override
        public final int hashCode() {
            if (IllI1l1l1.__avt == 23070) {
                return /* invokedynamic(!) */ProcyonInvokeDynamicHelper_34.invoke(this);
            }
            throw new IllegalStateException();
        }
        
        public Vec3d llllllII11Il1Ill1Il1IllIIlIl() {
            return this.IIllllllllIlll1IlIlIIl1I11lII;
        }
        
        public float IIl1l1IIlllII11I1lII111I11lIl1() {
            return this.lllIl111lI11II;
        }
        
        private IllI1l1l1(final Vec3d iIllllllllIlll1IlIlIIl1I11lII, final float lllIl111lI11II) {
            this.IIllllllllIlll1IlIlIIl1I11lII = iIllllllllIlll1IlIlIIl1I11lII;
            this.lllIl111lI11II = lllIl111lI11II;
        }
        
        @Override
        public final boolean equals(final Object o) {
            return /* invokedynamic(!) */ProcyonInvokeDynamicHelper_35.invoke(this, o);
        }
        
        private static int __aetherealVaultGate() {
            return 23070;
        }
        
        @Override
        public final String toString() {
            if (IllI1l1l1.__avt == 23070) {
                return /* invokedynamic(!) */ProcyonInvokeDynamicHelper_36.invoke(this);
            }
            throw new IllegalStateException();
        }
        
        // This helper class was generated by Procyon to approximate the behavior of an
        // 'invokedynamic' instruction that texture2 doesn't know how to interpret.
        public static final class ProcyonInvokeDynamicHelper_34
        {
            private static final MethodHandles.Lookup LOOKUP = MethodHandles.lookup();
            private static MethodHandle handle;
            private static volatile int fence;
            
            private static MethodHandle handle() {
                final MethodHandle handle = ProcyonInvokeDynamicHelper_34.handle;
                if (handle != null)
                    return handle;
                return ProcyonInvokeDynamicHelper_34.ensureHandle();
            }
            
            private static MethodHandle ensureHandle() {
                ProcyonInvokeDynamicHelper_34.fence = 0;
                MethodHandle handle = ProcyonInvokeDynamicHelper_34.handle;
                if (handle == null) {
                    MethodHandles.Lookup lookup = ProcyonInvokeDynamicHelper_34.LOOKUP;
                    try {
                        handle = ((CallSite)ObjectMethods.bootstrap(lookup, "hashCode", MethodType.methodType(int.class, IllI1l1l1.class), IllI1l1l1.class, "center;power", lookup.findGetter(IllI1l1l1.class, "IIllllllllIlll1IlIlIIl1I11lII", Vec3d.class), lookup.findGetter(IllI1l1l1.class, "lllIl111lI11II", float.class))).dynamicInvoker();
                    }
                    catch (Throwable t) {
                        throw new UndeclaredThrowableException(t);
                    }
                    ProcyonInvokeDynamicHelper_34.fence = 1;
                    ProcyonInvokeDynamicHelper_34.handle = handle;
                    ProcyonInvokeDynamicHelper_34.fence = 0;
                }
                return handle;
            }
            
            private static int invoke(IllI1l1l1 p0) {
                try {
                    return ProcyonInvokeDynamicHelper_34.handle().invokeExact(p0);
                }
                catch (Throwable t) {
                    throw new UndeclaredThrowableException(t);
                }
            }
        }
        
        // This helper class was generated by Procyon to approximate the behavior of an
        // 'invokedynamic' instruction that texture2 doesn't know how to interpret.
        public static final class ProcyonInvokeDynamicHelper_35
        {
            private static final MethodHandles.Lookup LOOKUP = MethodHandles.lookup();
            private static MethodHandle handle;
            private static volatile int fence;
            
            private static MethodHandle handle() {
                final MethodHandle handle = ProcyonInvokeDynamicHelper_35.handle;
                if (handle != null)
                    return handle;
                return ProcyonInvokeDynamicHelper_35.ensureHandle();
            }
            
            private static MethodHandle ensureHandle() {
                ProcyonInvokeDynamicHelper_35.fence = 0;
                MethodHandle handle = ProcyonInvokeDynamicHelper_35.handle;
                if (handle == null) {
                    MethodHandles.Lookup lookup = ProcyonInvokeDynamicHelper_35.LOOKUP;
                    try {
                        handle = ((CallSite)ObjectMethods.bootstrap(lookup, "equals", MethodType.methodType(boolean.class, IllI1l1l1.class, Object.class), IllI1l1l1.class, "center;power", lookup.findGetter(IllI1l1l1.class, "IIllllllllIlll1IlIlIIl1I11lII", Vec3d.class), lookup.findGetter(IllI1l1l1.class, "lllIl111lI11II", float.class))).dynamicInvoker();
                    }
                    catch (Throwable t) {
                        throw new UndeclaredThrowableException(t);
                    }
                    ProcyonInvokeDynamicHelper_35.fence = 1;
                    ProcyonInvokeDynamicHelper_35.handle = handle;
                    ProcyonInvokeDynamicHelper_35.fence = 0;
                }
                return handle;
            }
            
            private static boolean invoke(IllI1l1l1 p0, Object p1) {
                try {
                    return ProcyonInvokeDynamicHelper_35.handle().invokeExact(p0, p1);
                }
                catch (Throwable t) {
                    throw new UndeclaredThrowableException(t);
                }
            }
        }
        
        // This helper class was generated by Procyon to approximate the behavior of an
        // 'invokedynamic' instruction that texture2 doesn't know how to interpret.
        public static final class ProcyonInvokeDynamicHelper_36
        {
            private static final MethodHandles.Lookup LOOKUP = MethodHandles.lookup();
            private static MethodHandle handle;
            private static volatile int fence;
            
            private static MethodHandle handle() {
                final MethodHandle handle = ProcyonInvokeDynamicHelper_36.handle;
                if (handle != null)
                    return handle;
                return ProcyonInvokeDynamicHelper_36.ensureHandle();
            }
            
            private static MethodHandle ensureHandle() {
                ProcyonInvokeDynamicHelper_36.fence = 0;
                MethodHandle handle = ProcyonInvokeDynamicHelper_36.handle;
                if (handle == null) {
                    MethodHandles.Lookup lookup = ProcyonInvokeDynamicHelper_36.LOOKUP;
                    try {
                        handle = ((CallSite)ObjectMethods.bootstrap(lookup, "toString", MethodType.methodType(String.class, IllI1l1l1.class), IllI1l1l1.class, "center;power", lookup.findGetter(IllI1l1l1.class, "IIllllllllIlll1IlIlIIl1I11lII", Vec3d.class), lookup.findGetter(IllI1l1l1.class, "lllIl111lI11II", float.class))).dynamicInvoker();
                    }
                    catch (Throwable t) {
                        throw new UndeclaredThrowableException(t);
                    }
                    ProcyonInvokeDynamicHelper_36.fence = 1;
                    ProcyonInvokeDynamicHelper_36.handle = handle;
                    ProcyonInvokeDynamicHelper_36.fence = 0;
                }
                return handle;
            }
            
            private static String invoke(IllI1l1l1 p0) {
                try {
                    return ProcyonInvokeDynamicHelper_36.handle().invokeExact(p0);
                }
                catch (Throwable t) {
                    throw new UndeclaredThrowableException(t);
                }
            }
        }
    }
    
    public static final class IIl1IlII1III1IIl1IIl
    {
        private final l1IIl11lI I11I1IllI1l11I;
        private final l11II1IIl1IIlIll1IIl lllIl1lll;
        private final float II1lIIlI1IlI;
        private static final int __avt = 23070;
        
        @Override
        public final boolean equals(final Object o) {
            return /* invokedynamic(!) */ProcyonInvokeDynamicHelper_37.invoke(this, o);
        }
        
        public l11II1IIl1IIlIll1IIl I111IIlIl1I1l1() {
            return this.lllIl1lll;
        }
        
        @Override
        public final String toString() {
            if (IIl1IlII1III1IIl1IIl.__avt == 23070) {
                return /* invokedynamic(!) */ProcyonInvokeDynamicHelper_38.invoke(this);
            }
            throw new IllegalStateException();
        }
        
        private IIl1IlII1III1IIl1IIl(final l1IIl11lI i11I1IllI1l11I, final l11II1IIl1IIlIll1IIl lllIl1lll, final float ii1lIIlI1IlI) {
            this.I11I1IllI1l11I = i11I1IllI1l11I;
            this.lllIl1lll = lllIl1lll;
            this.II1lIIlI1IlI = ii1lIIlI1IlI;
        }
        
        private static int __aetherealVaultGate() {
            return 23070;
        }
        
        public float value() {
            return this.II1lIIlI1IlI;
        }
        
        public l1IIl11lI llII1ll1l1l1Ill1lIllIlI() {
            return this.I11I1IllI1l11I;
        }
        
        @Override
        public final int hashCode() {
            if (IIl1IlII1III1IIl1IIl.__avt == 23070) {
                return /* invokedynamic(!) */ProcyonInvokeDynamicHelper_39.invoke(this);
            }
            throw new IllegalStateException();
        }
        
        // This helper class was generated by Procyon to approximate the behavior of an
        // 'invokedynamic' instruction that texture2 doesn't know how to interpret.
        public static final class ProcyonInvokeDynamicHelper_37
        {
            private static final MethodHandles.Lookup LOOKUP = MethodHandles.lookup();
            private static MethodHandle handle;
            private static volatile int fence;
            
            private static MethodHandle handle() {
                final MethodHandle handle = ProcyonInvokeDynamicHelper_37.handle;
                if (handle != null)
                    return handle;
                return ProcyonInvokeDynamicHelper_37.ensureHandle();
            }
            
            private static MethodHandle ensureHandle() {
                ProcyonInvokeDynamicHelper_37.fence = 0;
                MethodHandle handle = ProcyonInvokeDynamicHelper_37.handle;
                if (handle == null) {
                    MethodHandles.Lookup lookup = ProcyonInvokeDynamicHelper_37.LOOKUP;
                    try {
                        handle = ((CallSite)ObjectMethods.bootstrap(lookup, "equals", MethodType.methodType(boolean.class, IIl1IlII1III1IIl1IIl.class, Object.class), IIl1IlII1III1IIl1IIl.class, "candidate;score;value", lookup.findGetter(IIl1IlII1III1IIl1IIl.class, "I11I1IllI1l11I", l1IIl11lI.class), lookup.findGetter(IIl1IlII1III1IIl1IIl.class, "lllIl1lll", l11II1IIl1IIlIll1IIl.class), lookup.findGetter(IIl1IlII1III1IIl1IIl.class, "II1lIIlI1IlI", float.class))).dynamicInvoker();
                    }
                    catch (Throwable t) {
                        throw new UndeclaredThrowableException(t);
                    }
                    ProcyonInvokeDynamicHelper_37.fence = 1;
                    ProcyonInvokeDynamicHelper_37.handle = handle;
                    ProcyonInvokeDynamicHelper_37.fence = 0;
                }
                return handle;
            }
            
            private static boolean invoke(IIl1IlII1III1IIl1IIl p0, Object p1) {
                try {
                    return ProcyonInvokeDynamicHelper_37.handle().invokeExact(p0, p1);
                }
                catch (Throwable t) {
                    throw new UndeclaredThrowableException(t);
                }
            }
        }
        
        // This helper class was generated by Procyon to approximate the behavior of an
        // 'invokedynamic' instruction that texture2 doesn't know how to interpret.
        public static final class ProcyonInvokeDynamicHelper_38
        {
            private static final MethodHandles.Lookup LOOKUP = MethodHandles.lookup();
            private static MethodHandle handle;
            private static volatile int fence;
            
            private static MethodHandle handle() {
                final MethodHandle handle = ProcyonInvokeDynamicHelper_38.handle;
                if (handle != null)
                    return handle;
                return ProcyonInvokeDynamicHelper_38.ensureHandle();
            }
            
            private static MethodHandle ensureHandle() {
                ProcyonInvokeDynamicHelper_38.fence = 0;
                MethodHandle handle = ProcyonInvokeDynamicHelper_38.handle;
                if (handle == null) {
                    MethodHandles.Lookup lookup = ProcyonInvokeDynamicHelper_38.LOOKUP;
                    try {
                        handle = ((CallSite)ObjectMethods.bootstrap(lookup, "toString", MethodType.methodType(String.class, IIl1IlII1III1IIl1IIl.class), IIl1IlII1III1IIl1IIl.class, "candidate;score;value", lookup.findGetter(IIl1IlII1III1IIl1IIl.class, "I11I1IllI1l11I", l1IIl11lI.class), lookup.findGetter(IIl1IlII1III1IIl1IIl.class, "lllIl1lll", l11II1IIl1IIlIll1IIl.class), lookup.findGetter(IIl1IlII1III1IIl1IIl.class, "II1lIIlI1IlI", float.class))).dynamicInvoker();
                    }
                    catch (Throwable t) {
                        throw new UndeclaredThrowableException(t);
                    }
                    ProcyonInvokeDynamicHelper_38.fence = 1;
                    ProcyonInvokeDynamicHelper_38.handle = handle;
                    ProcyonInvokeDynamicHelper_38.fence = 0;
                }
                return handle;
            }
            
            private static String invoke(IIl1IlII1III1IIl1IIl p0) {
                try {
                    return ProcyonInvokeDynamicHelper_38.handle().invokeExact(p0);
                }
                catch (Throwable t) {
                    throw new UndeclaredThrowableException(t);
                }
            }
        }
        
        // This helper class was generated by Procyon to approximate the behavior of an
        // 'invokedynamic' instruction that texture2 doesn't know how to interpret.
        public static final class ProcyonInvokeDynamicHelper_39
        {
            private static final MethodHandles.Lookup LOOKUP = MethodHandles.lookup();
            private static MethodHandle handle;
            private static volatile int fence;
            
            private static MethodHandle handle() {
                final MethodHandle handle = ProcyonInvokeDynamicHelper_39.handle;
                if (handle != null)
                    return handle;
                return ProcyonInvokeDynamicHelper_39.ensureHandle();
            }
            
            private static MethodHandle ensureHandle() {
                ProcyonInvokeDynamicHelper_39.fence = 0;
                MethodHandle handle = ProcyonInvokeDynamicHelper_39.handle;
                if (handle == null) {
                    MethodHandles.Lookup lookup = ProcyonInvokeDynamicHelper_39.LOOKUP;
                    try {
                        handle = ((CallSite)ObjectMethods.bootstrap(lookup, "hashCode", MethodType.methodType(int.class, IIl1IlII1III1IIl1IIl.class), IIl1IlII1III1IIl1IIl.class, "candidate;score;value", lookup.findGetter(IIl1IlII1III1IIl1IIl.class, "I11I1IllI1l11I", l1IIl11lI.class), lookup.findGetter(IIl1IlII1III1IIl1IIl.class, "lllIl1lll", l11II1IIl1IIlIll1IIl.class), lookup.findGetter(IIl1IlII1III1IIl1IIl.class, "II1lIIlI1IlI", float.class))).dynamicInvoker();
                    }
                    catch (Throwable t) {
                        throw new UndeclaredThrowableException(t);
                    }
                    ProcyonInvokeDynamicHelper_39.fence = 1;
                    ProcyonInvokeDynamicHelper_39.handle = handle;
                    ProcyonInvokeDynamicHelper_39.fence = 0;
                }
                return handle;
            }
            
            private static int invoke(IIl1IlII1III1IIl1IIl p0) {
                try {
                    return ProcyonInvokeDynamicHelper_39.handle().invokeExact(p0);
                }
                catch (Throwable t) {
                    throw new UndeclaredThrowableException(t);
                }
            }
        }
    }
    
    public static final class lIIIlI1III1
    {
        private final I1l11IIlIIIll1l1lI1II IllllI1lI1IIllIIlIl;
        private final EndCrystalEntity I1I1lI111I1I1l1lIl1II1;
        private final BlockPos I1111Il1lII;
        private final Rotation IIlI1Ill1lII1l111lll11Il1I111;
        private final float IIl1IlII1lllI111lIIlll1I1l;
        private final float III1I11l1llI11Il1I1Il;
        private final float lI1I1IIIIll;
        private final boolean lI1l1lI1llI11l11I1IllI11lII;
        private final PlayerEntity IIlIIl1lI1I111I1I1II1l;
        private static final int __avt = 23070;
        
        public float hashCode(final float n) {
            return 0.0f;
        }
        
        @Override
        public final int hashCode() {
            if (lIIIlI1III1.__avt == 23070) {
                return /* invokedynamic(!) */ProcyonInvokeDynamicHelper_40.invoke(this);
            }
            throw new IllegalStateException();
        }
        
        private lIIIlI1III1(final I1l11IIlIIIll1l1lI1II illllI1lI1IIllIIlIl, final EndCrystalEntity i1I1lI111I1I1l1lIl1II1, final BlockPos i1111Il1lII, final Rotation iIlI1Ill1lII1l111lll11Il1I111, final float iIl1IlII1lllI111lIIlll1I1l, final float iii1I11l1llI11Il1I1Il, final float li1I1IIIIll, final boolean li1l1lI1llI11l11I1IllI11lII, final PlayerEntity iIlIIl1lI1I111I1I1II1l) {
            this.IllllI1lI1IIllIIlIl = illllI1lI1IIllIIlIl;
            this.I1I1lI111I1I1l1lIl1II1 = i1I1lI111I1I1l1lIl1II1;
            this.I1111Il1lII = i1111Il1lII;
            this.IIlI1Ill1lII1l111lll11Il1I111 = iIlI1Ill1lII1l111lll11Il1I111;
            this.IIl1IlII1lllI111lIIlll1I1l = iIl1IlII1lllI111lIIlll1I1l;
            this.III1I11l1llI11Il1I1Il = iii1I11l1llI11Il1I1Il;
            this.lI1I1IIIIll = li1I1IIIIll;
            this.lI1l1lI1llI11l11I1IllI11lII = li1l1lI1llI11l11I1IllI11lII;
            this.IIlIIl1lI1I111I1I1II1l = iIlIIl1lI1I111I1I1II1l;
        }
        
        public float lIIlIlIII1ll11() {
            return this.III1I11l1llI11Il1I1Il;
        }
        
        public I1l11IIlIIIll1l1lI1II IIIIIllllllI1I1l111() {
            return this.IllllI1lI1IIllIIlIl;
        }
        
        public EndCrystalEntity I1llllII1I() {
            return this.I1I1lI111I1I1l1lIl1II1;
        }
        
        public float III1II1lIIIIl1() {
            return this.IIl1IlII1lllI111lIIlll1I1l;
        }
        
        private static int __aetherealVaultGate() {
            return 23070;
        }
        
        @Override
        public final boolean equals(final Object o) {
            return /* invokedynamic(!) */ProcyonInvokeDynamicHelper_41.invoke(this, o);
        }
        
        public BlockPos pos() {
            return this.I1111Il1lII;
        }
        
        public PlayerEntity I1II1II1III11Il1() {
            return this.IIlIIl1lI1I111I1I1II1l;
        }
        
        @Override
        public final String toString() {
            if (lIIIlI1III1.__avt == 23070) {
                return /* invokedynamic(!) */ProcyonInvokeDynamicHelper_42.invoke(this);
            }
            throw new IllegalStateException();
        }
        
        public float l1111l1l1l111() {
            return this.lI1I1IIIIll;
        }
        
        public boolean I1l1I111Il1l1111IIl1Il() {
            return this.lI1l1lI1llI11l11I1IllI11lII;
        }
        
        public Rotation rotation() {
            return this.IIlI1Ill1lII1l111lll11Il1I111;
        }
        
        // This helper class was generated by Procyon to approximate the behavior of an
        // 'invokedynamic' instruction that texture2 doesn't know how to interpret.
        public static final class ProcyonInvokeDynamicHelper_40
        {
            private static final MethodHandles.Lookup LOOKUP = MethodHandles.lookup();
            private static MethodHandle handle;
            private static volatile int fence;
            
            private static MethodHandle handle() {
                final MethodHandle handle = ProcyonInvokeDynamicHelper_40.handle;
                if (handle != null)
                    return handle;
                return ProcyonInvokeDynamicHelper_40.ensureHandle();
            }
            
            private static MethodHandle ensureHandle() {
                ProcyonInvokeDynamicHelper_40.fence = 0;
                MethodHandle handle = ProcyonInvokeDynamicHelper_40.handle;
                if (handle == null) {
                    MethodHandles.Lookup lookup = ProcyonInvokeDynamicHelper_40.LOOKUP;
                    try {
                        handle = ((CallSite)ObjectMethods.bootstrap(lookup, "hashCode", MethodType.methodType(int.class, lIIIlI1III1.class), lIIIlI1III1.class, "kind;crystal;pos;rotation;damage;self;score;ready;target", lookup.findGetter(lIIIlI1III1.class, "IllllI1lI1IIllIIlIl", I1l11IIlIIIll1l1lI1II.class), lookup.findGetter(lIIIlI1III1.class, "I1I1lI111I1I1l1lIl1II1", EndCrystalEntity.class), lookup.findGetter(lIIIlI1III1.class, "I1111Il1lII", BlockPos.class), lookup.findGetter(lIIIlI1III1.class, "IIlI1Ill1lII1l111lll11Il1I111", Rotation.class), lookup.findGetter(lIIIlI1III1.class, "IIl1IlII1lllI111lIIlll1I1l", float.class), lookup.findGetter(lIIIlI1III1.class, "III1I11l1llI11Il1I1Il", float.class), lookup.findGetter(lIIIlI1III1.class, "lI1I1IIIIll", float.class), lookup.findGetter(lIIIlI1III1.class, "lI1l1lI1llI11l11I1IllI11lII", boolean.class), lookup.findGetter(lIIIlI1III1.class, "IIlIIl1lI1I111I1I1II1l", PlayerEntity.class))).dynamicInvoker();
                    }
                    catch (Throwable t) {
                        throw new UndeclaredThrowableException(t);
                    }
                    ProcyonInvokeDynamicHelper_40.fence = 1;
                    ProcyonInvokeDynamicHelper_40.handle = handle;
                    ProcyonInvokeDynamicHelper_40.fence = 0;
                }
                return handle;
            }
            
            private static int invoke(lIIIlI1III1 p0) {
                try {
                    return ProcyonInvokeDynamicHelper_40.handle().invokeExact(p0);
                }
                catch (Throwable t) {
                    throw new UndeclaredThrowableException(t);
                }
            }
        }
        
        // This helper class was generated by Procyon to approximate the behavior of an
        // 'invokedynamic' instruction that texture2 doesn't know how to interpret.
        public static final class ProcyonInvokeDynamicHelper_41
        {
            private static final MethodHandles.Lookup LOOKUP = MethodHandles.lookup();
            private static MethodHandle handle;
            private static volatile int fence;
            
            private static MethodHandle handle() {
                final MethodHandle handle = ProcyonInvokeDynamicHelper_41.handle;
                if (handle != null)
                    return handle;
                return ProcyonInvokeDynamicHelper_41.ensureHandle();
            }
            
            private static MethodHandle ensureHandle() {
                ProcyonInvokeDynamicHelper_41.fence = 0;
                MethodHandle handle = ProcyonInvokeDynamicHelper_41.handle;
                if (handle == null) {
                    MethodHandles.Lookup lookup = ProcyonInvokeDynamicHelper_41.LOOKUP;
                    try {
                        handle = ((CallSite)ObjectMethods.bootstrap(lookup, "equals", MethodType.methodType(boolean.class, lIIIlI1III1.class, Object.class), lIIIlI1III1.class, "kind;crystal;pos;rotation;damage;self;score;ready;target", lookup.findGetter(lIIIlI1III1.class, "IllllI1lI1IIllIIlIl", I1l11IIlIIIll1l1lI1II.class), lookup.findGetter(lIIIlI1III1.class, "I1I1lI111I1I1l1lIl1II1", EndCrystalEntity.class), lookup.findGetter(lIIIlI1III1.class, "I1111Il1lII", BlockPos.class), lookup.findGetter(lIIIlI1III1.class, "IIlI1Ill1lII1l111lll11Il1I111", Rotation.class), lookup.findGetter(lIIIlI1III1.class, "IIl1IlII1lllI111lIIlll1I1l", float.class), lookup.findGetter(lIIIlI1III1.class, "III1I11l1llI11Il1I1Il", float.class), lookup.findGetter(lIIIlI1III1.class, "lI1I1IIIIll", float.class), lookup.findGetter(lIIIlI1III1.class, "lI1l1lI1llI11l11I1IllI11lII", boolean.class), lookup.findGetter(lIIIlI1III1.class, "IIlIIl1lI1I111I1I1II1l", PlayerEntity.class))).dynamicInvoker();
                    }
                    catch (Throwable t) {
                        throw new UndeclaredThrowableException(t);
                    }
                    ProcyonInvokeDynamicHelper_41.fence = 1;
                    ProcyonInvokeDynamicHelper_41.handle = handle;
                    ProcyonInvokeDynamicHelper_41.fence = 0;
                }
                return handle;
            }
            
            private static boolean invoke(lIIIlI1III1 p0, Object p1) {
                try {
                    return ProcyonInvokeDynamicHelper_41.handle().invokeExact(p0, p1);
                }
                catch (Throwable t) {
                    throw new UndeclaredThrowableException(t);
                }
            }
        }
        
        // This helper class was generated by Procyon to approximate the behavior of an
        // 'invokedynamic' instruction that texture2 doesn't know how to interpret.
        public static final class ProcyonInvokeDynamicHelper_42
        {
            private static final MethodHandles.Lookup LOOKUP = MethodHandles.lookup();
            private static MethodHandle handle;
            private static volatile int fence;
            
            private static MethodHandle handle() {
                final MethodHandle handle = ProcyonInvokeDynamicHelper_42.handle;
                if (handle != null)
                    return handle;
                return ProcyonInvokeDynamicHelper_42.ensureHandle();
            }
            
            private static MethodHandle ensureHandle() {
                ProcyonInvokeDynamicHelper_42.fence = 0;
                MethodHandle handle = ProcyonInvokeDynamicHelper_42.handle;
                if (handle == null) {
                    MethodHandles.Lookup lookup = ProcyonInvokeDynamicHelper_42.LOOKUP;
                    try {
                        handle = ((CallSite)ObjectMethods.bootstrap(lookup, "toString", MethodType.methodType(String.class, lIIIlI1III1.class), lIIIlI1III1.class, "kind;crystal;pos;rotation;damage;self;score;ready;target", lookup.findGetter(lIIIlI1III1.class, "IllllI1lI1IIllIIlIl", I1l11IIlIIIll1l1lI1II.class), lookup.findGetter(lIIIlI1III1.class, "I1I1lI111I1I1l1lIl1II1", EndCrystalEntity.class), lookup.findGetter(lIIIlI1III1.class, "I1111Il1lII", BlockPos.class), lookup.findGetter(lIIIlI1III1.class, "IIlI1Ill1lII1l111lll11Il1I111", Rotation.class), lookup.findGetter(lIIIlI1III1.class, "IIl1IlII1lllI111lIIlll1I1l", float.class), lookup.findGetter(lIIIlI1III1.class, "III1I11l1llI11Il1I1Il", float.class), lookup.findGetter(lIIIlI1III1.class, "lI1I1IIIIll", float.class), lookup.findGetter(lIIIlI1III1.class, "lI1l1lI1llI11l11I1IllI11lII", boolean.class), lookup.findGetter(lIIIlI1III1.class, "IIlIIl1lI1I111I1I1II1l", PlayerEntity.class))).dynamicInvoker();
                    }
                    catch (Throwable t) {
                        throw new UndeclaredThrowableException(t);
                    }
                    ProcyonInvokeDynamicHelper_42.fence = 1;
                    ProcyonInvokeDynamicHelper_42.handle = handle;
                    ProcyonInvokeDynamicHelper_42.fence = 0;
                }
                return handle;
            }
            
            private static String invoke(lIIIlI1III1 p0) {
                try {
                    return ProcyonInvokeDynamicHelper_42.handle().invokeExact(p0);
                }
                catch (Throwable t) {
                    throw new UndeclaredThrowableException(t);
                }
            }
        }
    }
    
    public static final class Ill111IlI11l
    {
        private final Vec3d II1ll1ll111IIllIlIllIl11IIll;
        private final float l1I11lI1llI;
        private final BlockPos Il1llIll1lI1l;
        private final int lIII1Il11lI;
        private static final int __avt = 23070;
        
        public int l1l1IlllllI111l1II1IIIl1() {
            return this.lIII1Il11lI;
        }
        
        private Ill111IlI11l(final Vec3d ii1ll1ll111IIllIlIllIl11IIll, final float l1I11lI1llI, final BlockPos il1llIll1lI1l, final int liii1Il11lI) {
            this.II1ll1ll111IIllIlIllIl11IIll = ii1ll1ll111IIllIlIllIl11IIll;
            this.l1I11lI1llI = l1I11lI1llI;
            this.Il1llIll1lI1l = il1llIll1lI1l;
            this.lIII1Il11lI = liii1Il11lI;
        }
        
        @Override
        public final String toString() {
            if (Ill111IlI11l.__avt == 23070) {
                return /* invokedynamic(!) */ProcyonInvokeDynamicHelper_43.invoke(this);
            }
            throw new IllegalStateException();
        }
        
        public BlockPos Illl1IIIIIl1lIl() {
            return this.Il1llIll1lI1l;
        }
        
        public Vec3d l1Il1l11lIIII1ll1I() {
            return this.II1ll1ll111IIllIlIllIl11IIll;
        }
        
        public float IIl1l1IIlllII11I1lII111I11lIl1() {
            return this.l1I11lI1llI;
        }
        
        @Override
        public final boolean equals(final Object o) {
            return /* invokedynamic(!) */ProcyonInvokeDynamicHelper_44.invoke(this, o);
        }
        
        private static int __aetherealVaultGate() {
            return 23070;
        }
        
        @Override
        public final int hashCode() {
            if (Ill111IlI11l.__avt == 23070) {
                return /* invokedynamic(!) */ProcyonInvokeDynamicHelper_45.invoke(this);
            }
            throw new IllegalStateException();
        }
        
        // This helper class was generated by Procyon to approximate the behavior of an
        // 'invokedynamic' instruction that texture2 doesn't know how to interpret.
        public static final class ProcyonInvokeDynamicHelper_43
        {
            private static final MethodHandles.Lookup LOOKUP = MethodHandles.lookup();
            private static MethodHandle handle;
            private static volatile int fence;
            
            private static MethodHandle handle() {
                final MethodHandle handle = ProcyonInvokeDynamicHelper_43.handle;
                if (handle != null)
                    return handle;
                return ProcyonInvokeDynamicHelper_43.ensureHandle();
            }
            
            private static MethodHandle ensureHandle() {
                ProcyonInvokeDynamicHelper_43.fence = 0;
                MethodHandle handle = ProcyonInvokeDynamicHelper_43.handle;
                if (handle == null) {
                    MethodHandles.Lookup lookup = ProcyonInvokeDynamicHelper_43.LOOKUP;
                    try {
                        handle = ((CallSite)ObjectMethods.bootstrap(lookup, "toString", MethodType.methodType(String.class, Ill111IlI11l.class), Ill111IlI11l.class, "source;power;air;tick", lookup.findGetter(Ill111IlI11l.class, "II1ll1ll111IIllIlIllIl11IIll", Vec3d.class), lookup.findGetter(Ill111IlI11l.class, "l1I11lI1llI", float.class), lookup.findGetter(Ill111IlI11l.class, "Il1llIll1lI1l", BlockPos.class), lookup.findGetter(Ill111IlI11l.class, "lIII1Il11lI", int.class))).dynamicInvoker();
                    }
                    catch (Throwable t) {
                        throw new UndeclaredThrowableException(t);
                    }
                    ProcyonInvokeDynamicHelper_43.fence = 1;
                    ProcyonInvokeDynamicHelper_43.handle = handle;
                    ProcyonInvokeDynamicHelper_43.fence = 0;
                }
                return handle;
            }
            
            private static String invoke(Ill111IlI11l p0) {
                try {
                    return ProcyonInvokeDynamicHelper_43.handle().invokeExact(p0);
                }
                catch (Throwable t) {
                    throw new UndeclaredThrowableException(t);
                }
            }
        }
        
        // This helper class was generated by Procyon to approximate the behavior of an
        // 'invokedynamic' instruction that texture2 doesn't know how to interpret.
        public static final class ProcyonInvokeDynamicHelper_44
        {
            private static final MethodHandles.Lookup LOOKUP = MethodHandles.lookup();
            private static MethodHandle handle;
            private static volatile int fence;
            
            private static MethodHandle handle() {
                final MethodHandle handle = ProcyonInvokeDynamicHelper_44.handle;
                if (handle != null)
                    return handle;
                return ProcyonInvokeDynamicHelper_44.ensureHandle();
            }
            
            private static MethodHandle ensureHandle() {
                ProcyonInvokeDynamicHelper_44.fence = 0;
                MethodHandle handle = ProcyonInvokeDynamicHelper_44.handle;
                if (handle == null) {
                    MethodHandles.Lookup lookup = ProcyonInvokeDynamicHelper_44.LOOKUP;
                    try {
                        handle = ((CallSite)ObjectMethods.bootstrap(lookup, "equals", MethodType.methodType(boolean.class, Ill111IlI11l.class, Object.class), Ill111IlI11l.class, "source;power;air;tick", lookup.findGetter(Ill111IlI11l.class, "II1ll1ll111IIllIlIllIl11IIll", Vec3d.class), lookup.findGetter(Ill111IlI11l.class, "l1I11lI1llI", float.class), lookup.findGetter(Ill111IlI11l.class, "Il1llIll1lI1l", BlockPos.class), lookup.findGetter(Ill111IlI11l.class, "lIII1Il11lI", int.class))).dynamicInvoker();
                    }
                    catch (Throwable t) {
                        throw new UndeclaredThrowableException(t);
                    }
                    ProcyonInvokeDynamicHelper_44.fence = 1;
                    ProcyonInvokeDynamicHelper_44.handle = handle;
                    ProcyonInvokeDynamicHelper_44.fence = 0;
                }
                return handle;
            }
            
            private static boolean invoke(Ill111IlI11l p0, Object p1) {
                try {
                    return ProcyonInvokeDynamicHelper_44.handle().invokeExact(p0, p1);
                }
                catch (Throwable t) {
                    throw new UndeclaredThrowableException(t);
                }
            }
        }
        
        // This helper class was generated by Procyon to approximate the behavior of an
        // 'invokedynamic' instruction that texture2 doesn't know how to interpret.
        public static final class ProcyonInvokeDynamicHelper_45
        {
            private static final MethodHandles.Lookup LOOKUP = MethodHandles.lookup();
            private static MethodHandle handle;
            private static volatile int fence;
            
            private static MethodHandle handle() {
                final MethodHandle handle = ProcyonInvokeDynamicHelper_45.handle;
                if (handle != null)
                    return handle;
                return ProcyonInvokeDynamicHelper_45.ensureHandle();
            }
            
            private static MethodHandle ensureHandle() {
                ProcyonInvokeDynamicHelper_45.fence = 0;
                MethodHandle handle = ProcyonInvokeDynamicHelper_45.handle;
                if (handle == null) {
                    MethodHandles.Lookup lookup = ProcyonInvokeDynamicHelper_45.LOOKUP;
                    try {
                        handle = ((CallSite)ObjectMethods.bootstrap(lookup, "hashCode", MethodType.methodType(int.class, Ill111IlI11l.class), Ill111IlI11l.class, "source;power;air;tick", lookup.findGetter(Ill111IlI11l.class, "II1ll1ll111IIllIlIllIl11IIll", Vec3d.class), lookup.findGetter(Ill111IlI11l.class, "l1I11lI1llI", float.class), lookup.findGetter(Ill111IlI11l.class, "Il1llIll1lI1l", BlockPos.class), lookup.findGetter(Ill111IlI11l.class, "lIII1Il11lI", int.class))).dynamicInvoker();
                    }
                    catch (Throwable t) {
                        throw new UndeclaredThrowableException(t);
                    }
                    ProcyonInvokeDynamicHelper_45.fence = 1;
                    ProcyonInvokeDynamicHelper_45.handle = handle;
                    ProcyonInvokeDynamicHelper_45.fence = 0;
                }
                return handle;
            }
            
            private static int invoke(Ill111IlI11l p0) {
                try {
                    return ProcyonInvokeDynamicHelper_45.handle().invokeExact(p0);
                }
                catch (Throwable t) {
                    throw new UndeclaredThrowableException(t);
                }
            }
        }
    }
    
    public static final class l1lll11l1l
    {
        private final long I1llIII1I1lIllIl1IlIIl;
        private final BlockState IIl1ll1lIIII11ll1l11l1IIIl;
        private final BlockState lIl1ll1111IlIlllI1;
        private static final int __avt = 23070;
        
        @Override
        public final int hashCode() {
            if (l1lll11l1l.__avt == 23070) {
                return /* invokedynamic(!) */ProcyonInvokeDynamicHelper_46.invoke(this);
            }
            throw new IllegalStateException();
        }
        
        public long III1II11lIIIl1llIlllIl1() {
            return this.I1llIII1I1lIllIl1IlIIl;
        }
        
        @Override
        public final String toString() {
            if (l1lll11l1l.__avt == 23070) {
                return /* invokedynamic(!) */ProcyonInvokeDynamicHelper_47.invoke(this);
            }
            throw new IllegalStateException();
        }
        
        private static int __aetherealVaultGate() {
            return 23070;
        }
        
        public BlockState state() {
            return this.IIl1ll1lIIII11ll1l11l1IIIl;
        }
        
        @Override
        public final boolean equals(final Object o) {
            return /* invokedynamic(!) */ProcyonInvokeDynamicHelper_48.invoke(this, o);
        }
        
        private l1lll11l1l(final long i1llIII1I1lIllIl1IlIIl, final BlockState iIl1ll1lIIII11ll1l11l1IIIl, final BlockState lIl1ll1111IlIlllI1) {
            this.I1llIII1I1lIllIl1IlIIl = i1llIII1I1lIllIl1IlIIl;
            this.IIl1ll1lIIII11ll1l11l1IIIl = iIl1ll1lIIII11ll1l11l1IIIl;
            this.lIl1ll1111IlIlllI1 = lIl1ll1111IlIlllI1;
        }
        
        public BlockState lI1I111IlIll1Ill() {
            return this.lIl1ll1111IlIlllI1;
        }
        
        // This helper class was generated by Procyon to approximate the behavior of an
        // 'invokedynamic' instruction that texture2 doesn't know how to interpret.
        public static final class ProcyonInvokeDynamicHelper_46
        {
            private static final MethodHandles.Lookup LOOKUP = MethodHandles.lookup();
            private static MethodHandle handle;
            private static volatile int fence;
            
            private static MethodHandle handle() {
                final MethodHandle handle = ProcyonInvokeDynamicHelper_46.handle;
                if (handle != null)
                    return handle;
                return ProcyonInvokeDynamicHelper_46.ensureHandle();
            }
            
            private static MethodHandle ensureHandle() {
                ProcyonInvokeDynamicHelper_46.fence = 0;
                MethodHandle handle = ProcyonInvokeDynamicHelper_46.handle;
                if (handle == null) {
                    MethodHandles.Lookup lookup = ProcyonInvokeDynamicHelper_46.LOOKUP;
                    try {
                        handle = ((CallSite)ObjectMethods.bootstrap(lookup, "hashCode", MethodType.methodType(int.class, l1lll11l1l.class), l1lll11l1l.class, "pos;state;previous", lookup.findGetter(l1lll11l1l.class, "I1llIII1I1lIllIl1IlIIl", long.class), lookup.findGetter(l1lll11l1l.class, "IIl1ll1lIIII11ll1l11l1IIIl", BlockState.class), lookup.findGetter(l1lll11l1l.class, "lIl1ll1111IlIlllI1", BlockState.class))).dynamicInvoker();
                    }
                    catch (Throwable t) {
                        throw new UndeclaredThrowableException(t);
                    }
                    ProcyonInvokeDynamicHelper_46.fence = 1;
                    ProcyonInvokeDynamicHelper_46.handle = handle;
                    ProcyonInvokeDynamicHelper_46.fence = 0;
                }
                return handle;
            }
            
            private static int invoke(l1lll11l1l p0) {
                try {
                    return ProcyonInvokeDynamicHelper_46.handle().invokeExact(p0);
                }
                catch (Throwable t) {
                    throw new UndeclaredThrowableException(t);
                }
            }
        }
        
        // This helper class was generated by Procyon to approximate the behavior of an
        // 'invokedynamic' instruction that texture2 doesn't know how to interpret.
        public static final class ProcyonInvokeDynamicHelper_47
        {
            private static final MethodHandles.Lookup LOOKUP = MethodHandles.lookup();
            private static MethodHandle handle;
            private static volatile int fence;
            
            private static MethodHandle handle() {
                final MethodHandle handle = ProcyonInvokeDynamicHelper_47.handle;
                if (handle != null)
                    return handle;
                return ProcyonInvokeDynamicHelper_47.ensureHandle();
            }
            
            private static MethodHandle ensureHandle() {
                ProcyonInvokeDynamicHelper_47.fence = 0;
                MethodHandle handle = ProcyonInvokeDynamicHelper_47.handle;
                if (handle == null) {
                    MethodHandles.Lookup lookup = ProcyonInvokeDynamicHelper_47.LOOKUP;
                    try {
                        handle = ((CallSite)ObjectMethods.bootstrap(lookup, "toString", MethodType.methodType(String.class, l1lll11l1l.class), l1lll11l1l.class, "pos;state;previous", lookup.findGetter(l1lll11l1l.class, "I1llIII1I1lIllIl1IlIIl", long.class), lookup.findGetter(l1lll11l1l.class, "IIl1ll1lIIII11ll1l11l1IIIl", BlockState.class), lookup.findGetter(l1lll11l1l.class, "lIl1ll1111IlIlllI1", BlockState.class))).dynamicInvoker();
                    }
                    catch (Throwable t) {
                        throw new UndeclaredThrowableException(t);
                    }
                    ProcyonInvokeDynamicHelper_47.fence = 1;
                    ProcyonInvokeDynamicHelper_47.handle = handle;
                    ProcyonInvokeDynamicHelper_47.fence = 0;
                }
                return handle;
            }
            
            private static String invoke(l1lll11l1l p0) {
                try {
                    return ProcyonInvokeDynamicHelper_47.handle().invokeExact(p0);
                }
                catch (Throwable t) {
                    throw new UndeclaredThrowableException(t);
                }
            }
        }
        
        // This helper class was generated by Procyon to approximate the behavior of an
        // 'invokedynamic' instruction that texture2 doesn't know how to interpret.
        public static final class ProcyonInvokeDynamicHelper_48
        {
            private static final MethodHandles.Lookup LOOKUP = MethodHandles.lookup();
            private static MethodHandle handle;
            private static volatile int fence;
            
            private static MethodHandle handle() {
                final MethodHandle handle = ProcyonInvokeDynamicHelper_48.handle;
                if (handle != null)
                    return handle;
                return ProcyonInvokeDynamicHelper_48.ensureHandle();
            }
            
            private static MethodHandle ensureHandle() {
                ProcyonInvokeDynamicHelper_48.fence = 0;
                MethodHandle handle = ProcyonInvokeDynamicHelper_48.handle;
                if (handle == null) {
                    MethodHandles.Lookup lookup = ProcyonInvokeDynamicHelper_48.LOOKUP;
                    try {
                        handle = ((CallSite)ObjectMethods.bootstrap(lookup, "equals", MethodType.methodType(boolean.class, l1lll11l1l.class, Object.class), l1lll11l1l.class, "pos;state;previous", lookup.findGetter(l1lll11l1l.class, "I1llIII1I1lIllIl1IlIIl", long.class), lookup.findGetter(l1lll11l1l.class, "IIl1ll1lIIII11ll1l11l1IIIl", BlockState.class), lookup.findGetter(l1lll11l1l.class, "lIl1ll1111IlIlllI1", BlockState.class))).dynamicInvoker();
                    }
                    catch (Throwable t) {
                        throw new UndeclaredThrowableException(t);
                    }
                    ProcyonInvokeDynamicHelper_48.fence = 1;
                    ProcyonInvokeDynamicHelper_48.handle = handle;
                    ProcyonInvokeDynamicHelper_48.fence = 0;
                }
                return handle;
            }
            
            private static boolean invoke(l1lll11l1l p0, Object p1) {
                try {
                    return ProcyonInvokeDynamicHelper_48.handle().invokeExact(p0, p1);
                }
                catch (Throwable t) {
                    throw new UndeclaredThrowableException(t);
                }
            }
        }
    }
    
    public static final class I1I1lI111lII1
    {
        private final BlockPos Il11l11III1I;
        private final long Il11IlIIIlII1l1I1lI;
        private final boolean Il1lIIll1l11IIIIl1;
        private static final int __avt = 23070;
        
        private static int __aetherealVaultGate() {
            return 23070;
        }
        
        private I1I1lI111lII1(final BlockPos il11l11III1I, final long il11IlIIIlII1l1I1lI, final boolean il1lIIll1l11IIIIl1) {
            this.Il11l11III1I = il11l11III1I;
            this.Il11IlIIIlII1l1I1lI = il11IlIIIlII1l1I1lI;
            this.Il1lIIll1l11IIIIl1 = il1lIIll1l11IIIIl1;
        }
        
        @Override
        public final int hashCode() {
            if (I1I1lI111lII1.__avt == 23070) {
                return /* invokedynamic(!) */ProcyonInvokeDynamicHelper_49.invoke(this);
            }
            throw new IllegalStateException();
        }
        
        public long time() {
            return this.Il11IlIIIlII1l1I1lI;
        }
        
        public BlockPos pos() {
            return this.Il11l11III1I;
        }
        
        @Override
        public final boolean equals(final Object o) {
            return /* invokedynamic(!) */ProcyonInvokeDynamicHelper_50.invoke(this, o);
        }
        
        @Override
        public final String toString() {
            if (I1I1lI111lII1.__avt == 23070) {
                return /* invokedynamic(!) */ProcyonInvokeDynamicHelper_51.invoke(this);
            }
            throw new IllegalStateException();
        }
        
        public boolean lllIlI1I11lI1II1111III1l() {
            return this.Il1lIIll1l11IIIIl1;
        }
        
        // This helper class was generated by Procyon to approximate the behavior of an
        // 'invokedynamic' instruction that texture2 doesn't know how to interpret.
        public static final class ProcyonInvokeDynamicHelper_49
        {
            private static final MethodHandles.Lookup LOOKUP = MethodHandles.lookup();
            private static MethodHandle handle;
            private static volatile int fence;
            
            private static MethodHandle handle() {
                final MethodHandle handle = ProcyonInvokeDynamicHelper_49.handle;
                if (handle != null)
                    return handle;
                return ProcyonInvokeDynamicHelper_49.ensureHandle();
            }
            
            private static MethodHandle ensureHandle() {
                ProcyonInvokeDynamicHelper_49.fence = 0;
                MethodHandle handle = ProcyonInvokeDynamicHelper_49.handle;
                if (handle == null) {
                    MethodHandles.Lookup lookup = ProcyonInvokeDynamicHelper_49.LOOKUP;
                    try {
                        handle = ((CallSite)ObjectMethods.bootstrap(lookup, "hashCode", MethodType.methodType(int.class, I1I1lI111lII1.class), I1I1lI111lII1.class, "pos;time;anchor", lookup.findGetter(I1I1lI111lII1.class, "Il11l11III1I", BlockPos.class), lookup.findGetter(I1I1lI111lII1.class, "Il11IlIIIlII1l1I1lI", long.class), lookup.findGetter(I1I1lI111lII1.class, "Il1lIIll1l11IIIIl1", boolean.class))).dynamicInvoker();
                    }
                    catch (Throwable t) {
                        throw new UndeclaredThrowableException(t);
                    }
                    ProcyonInvokeDynamicHelper_49.fence = 1;
                    ProcyonInvokeDynamicHelper_49.handle = handle;
                    ProcyonInvokeDynamicHelper_49.fence = 0;
                }
                return handle;
            }
            
            private static int invoke(I1I1lI111lII1 p0) {
                try {
                    return ProcyonInvokeDynamicHelper_49.handle().invokeExact(p0);
                }
                catch (Throwable t) {
                    throw new UndeclaredThrowableException(t);
                }
            }
        }
        
        // This helper class was generated by Procyon to approximate the behavior of an
        // 'invokedynamic' instruction that texture2 doesn't know how to interpret.
        public static final class ProcyonInvokeDynamicHelper_50
        {
            private static final MethodHandles.Lookup LOOKUP = MethodHandles.lookup();
            private static MethodHandle handle;
            private static volatile int fence;
            
            private static MethodHandle handle() {
                final MethodHandle handle = ProcyonInvokeDynamicHelper_50.handle;
                if (handle != null)
                    return handle;
                return ProcyonInvokeDynamicHelper_50.ensureHandle();
            }
            
            private static MethodHandle ensureHandle() {
                ProcyonInvokeDynamicHelper_50.fence = 0;
                MethodHandle handle = ProcyonInvokeDynamicHelper_50.handle;
                if (handle == null) {
                    MethodHandles.Lookup lookup = ProcyonInvokeDynamicHelper_50.LOOKUP;
                    try {
                        handle = ((CallSite)ObjectMethods.bootstrap(lookup, "equals", MethodType.methodType(boolean.class, I1I1lI111lII1.class, Object.class), I1I1lI111lII1.class, "pos;time;anchor", lookup.findGetter(I1I1lI111lII1.class, "Il11l11III1I", BlockPos.class), lookup.findGetter(I1I1lI111lII1.class, "Il11IlIIIlII1l1I1lI", long.class), lookup.findGetter(I1I1lI111lII1.class, "Il1lIIll1l11IIIIl1", boolean.class))).dynamicInvoker();
                    }
                    catch (Throwable t) {
                        throw new UndeclaredThrowableException(t);
                    }
                    ProcyonInvokeDynamicHelper_50.fence = 1;
                    ProcyonInvokeDynamicHelper_50.handle = handle;
                    ProcyonInvokeDynamicHelper_50.fence = 0;
                }
                return handle;
            }
            
            private static boolean invoke(I1I1lI111lII1 p0, Object p1) {
                try {
                    return ProcyonInvokeDynamicHelper_50.handle().invokeExact(p0, p1);
                }
                catch (Throwable t) {
                    throw new UndeclaredThrowableException(t);
                }
            }
        }
        
        // This helper class was generated by Procyon to approximate the behavior of an
        // 'invokedynamic' instruction that texture2 doesn't know how to interpret.
        public static final class ProcyonInvokeDynamicHelper_51
        {
            private static final MethodHandles.Lookup LOOKUP = MethodHandles.lookup();
            private static MethodHandle handle;
            private static volatile int fence;
            
            private static MethodHandle handle() {
                final MethodHandle handle = ProcyonInvokeDynamicHelper_51.handle;
                if (handle != null)
                    return handle;
                return ProcyonInvokeDynamicHelper_51.ensureHandle();
            }
            
            private static MethodHandle ensureHandle() {
                ProcyonInvokeDynamicHelper_51.fence = 0;
                MethodHandle handle = ProcyonInvokeDynamicHelper_51.handle;
                if (handle == null) {
                    MethodHandles.Lookup lookup = ProcyonInvokeDynamicHelper_51.LOOKUP;
                    try {
                        handle = ((CallSite)ObjectMethods.bootstrap(lookup, "toString", MethodType.methodType(String.class, I1I1lI111lII1.class), I1I1lI111lII1.class, "pos;time;anchor", lookup.findGetter(I1I1lI111lII1.class, "Il11l11III1I", BlockPos.class), lookup.findGetter(I1I1lI111lII1.class, "Il11IlIIIlII1l1I1lI", long.class), lookup.findGetter(I1I1lI111lII1.class, "Il1lIIll1l11IIIIl1", boolean.class))).dynamicInvoker();
                    }
                    catch (Throwable t) {
                        throw new UndeclaredThrowableException(t);
                    }
                    ProcyonInvokeDynamicHelper_51.fence = 1;
                    ProcyonInvokeDynamicHelper_51.handle = handle;
                    ProcyonInvokeDynamicHelper_51.fence = 0;
                }
                return handle;
            }
            
            private static String invoke(I1I1lI111lII1 p0) {
                try {
                    return ProcyonInvokeDynamicHelper_51.handle().invokeExact(p0);
                }
                catch (Throwable t) {
                    throw new UndeclaredThrowableException(t);
                }
            }
        }
    }
}
