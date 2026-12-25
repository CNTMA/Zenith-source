package org.zenith.client.modules.impl.combat;

import com.darkmagician6.eventapi.EventTarget;
import texture2.unimi.dsi.fastutil.objects.Object2IntMap.Entry;
import java.util.Arrays;
import java.util.List;
import java.util.Map;
import java.util.UUID;
import java.util.concurrent.ConcurrentHashMap;
import net.minecraft.component.DataComponentTypes;
import net.minecraft.component.type.AttributeModifiersComponent;
import net.minecraft.enchantment.Enchantment;
import net.minecraft.enchantment.Enchantments;
import net.minecraft.entity.EquipmentSlot;
import net.minecraft.entity.LivingEntity;
import net.minecraft.entity.attribute.EntityAttributes;
import net.minecraft.entity.effect.StatusEffect;
import net.minecraft.entity.effect.StatusEffectCategory;
import net.minecraft.entity.effect.StatusEffectInstance;
import net.minecraft.entity.effect.StatusEffects;
import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.item.ItemStack;
import net.minecraft.item.Items;
import net.minecraft.network.packet.s2c.play.PlaySoundS2CPacket;
import net.minecraft.registry.RegistryKey;
import net.minecraft.registry.entry.RegistryEntry;
import net.minecraft.screen.PlayerScreenHandler;
import net.minecraft.text.Text;
import net.minecraft.util.Hand;
import net.minecraft.util.hit.HitResult.Type;
import net.minecraft.util.math.Box;
import net.minecraft.util.math.MathHelper;
import net.minecraft.util.math.Vec3d;
import net.minecraft.world.RaycastContext;
import net.minecraft.world.World;
import net.minecraft.world.RaycastContext.FluidHandling;
import net.minecraft.world.RaycastContext.ShapeType;
import org.zenith.ModuleInfo;
import org.zenith.I1IlIlIlllI1III1l1l1I1l1IlI111;
import org.zenith.ModuleCategory;
import org.zenith.Rotation;
import org.zenith.IIIII1111111I11l1l1I1l1I1lI1l;
import org.zenith.Il1II11111lIl1l1lllllllI11I;
import org.zenith.IlI11lIIlIl1Il1I1lI;
import org.zenith.NumberSetting;
import org.zenith.KeybindSetting;
import org.zenith.IllIlII1l1IIII11lllll1III1;
import org.zenith.Module;
import org.zenith.KeyEvent;
import org.zenith.BooleanSetting;
import org.zenith.PacketEvent;
import org.zenith.ModeSetting;
import org.zenith.lllllIIII1l1111IllI;

@ModuleInfo(name = "AutoThrow", category = ModuleCategory.COMBAT, description = "module.autothrow.description")
public final class AutoThrow extends Module {
   public static final AutoThrow lllIIIl1III11l1l11II1I1l1 = new AutoThrow();
   private static final int lIII1II1I11 = 8;
   private static final float I1II1IIlIIIIII1111I = 5.0F;
   private final ModeSetting spec = new ModeSetting(
      "module.autoThrow.spec", "module.autoThrow.spec.desc", "module.autoThrow.spec.heal", "module.autoThrow.spec.debuff"
   );
   private final ModeSetting trigger = new ModeSetting(
      "module.autoThrow.trigger", "module.autoThrow.trigger.desc", "module.autoThrow.trigger.auto", "module.autoThrow.trigger.bind"
   );
   private final KeybindSetting key = new KeybindSetting(
      "module.autoThrow.key", "module.autoThrow.key.desc", () -> this.trigger.lI1IlIl1I11II111l11l(1)
   );
   private final BooleanSetting totemCooldown = new BooleanSetting(
      "module.autoThrow.totemCooldown",
      "module.autoThrow.totemCooldown.desc",
      false,
      () -> this.trigger.lI1IlIl1I11II111l11l(0) && this.spec.lI1IlIl1I11II111l11l(1)
   );
   private final NumberSetting targetHealth = new NumberSetting(
      "module.autoThrow.targetHealth",
      15.0F,
      1.0F,
      20.0F,
      0.5F,
      "module.autoThrow.targetHealth.desc",
      "hp",
      () -> this.trigger.lI1IlIl1I11II111l11l(0) && this.spec.lI1IlIl1I11II111l11l(0)
   );
   private final NumberSetting selfHealth = new NumberSetting(
      "module.autoThrow.selfHealth",
      15.0F,
      1.0F,
      20.0F,
      0.5F,
      "module.autoThrow.selfHealth.desc",
      "hp",
      () -> this.trigger.lI1IlIl1I11II111l11l(0) && this.spec.lI1IlIl1I11II111l11l(1)
   );
   private final NumberSetting distance = new NumberSetting(
      "module.autoThrow.distance",
      3.0F,
      1.0F,
      6.0F,
      0.1F,
      "module.autoThrow.distance.desc",
      "b",
      () -> this.trigger.lI1IlIl1I11II111l11l(0) && this.spec.lI1IlIl1I11II111l11l(0)
   );
   private final IlI11lIIlIl1Il1I1lI IlI1IllIl11l11I1lI1111I1I = new IlI11lIIlIl1Il1I1lI();
   private final Map<UUID, Long> llIIIlI1llIIl1lllI1 = new ConcurrentHashMap<>();
   private volatile Vec3d lll1111l1llIIllI;
   private World lIIlllIlll1I1l11I1I1I1lllI;
   private int step = -1;
   private int lIlI11IIII1Il1Il111l1l1;
   private int Il1lIlIIl1l = -1;
   private int ll1III111I11l11lIII11l1I1 = -1;
   private boolean lIIIIlI1llIIlI111IIIllIII1;
   private PlayerEntity lIII1Illl1llIIl11l1ll;
   private static final long I1l1Illl111l1l111II1111III1II1 = 5000L;
   private final LivingEntity[] II1IIl1lII1lIlI1I1I = new LivingEntity[3];
   private final IlI11lIIlIl1Il1I1lI Il111l1lI1I1l11I = new IlI11lIIlIl1Il1I1lI();
   private LivingEntity Il1I1IlIl1l11I11IIIII1IIl;
   private static final int __avt = __aetherealVaultGate();

   private boolean I1lIIII1III1lIlIl1l(PlayerEntity var1) {
      Vec3d var2 = GC.player.getEyePos();
      Box var3 = var1.getBoundingBox();
      Vec3d var4 = new Vec3d(
         MathHelper.clamp(var2.x, var3.minX, var3.maxX), MathHelper.clamp(var2.y, var3.minY, var3.maxY), MathHelper.clamp(var2.z, var3.minZ, var3.maxZ)
      );
      return this.IllI1l1l1(var2, var4) || this.IllI1l1l1(var2, var1.getEyePos()) || this.IllI1l1l1(var2, var3.getCenter());
   }

   private boolean l1I1IIl111Il1l1l(LivingEntity var1) {
      return var1 instanceof PlayerEntity var2
         && var2 != GC.player
         && var2.isAlive()
         && !var2.isRemoved()
         && var2.getEntityWorld() == GC.world
         && !org.zenith.II1Il11l111II11IIl.l1I1IlllIlI().l1IIIIl1lII1IlIIIll1().l1I1IlllIlI(var2);
   }

   @EventTarget
   public void onPacket(PacketEvent var1) {
      if (var1.Ill1ll1I11l1lllIIl() && var1.lII11l1II11lllI111I1l1I1l1() instanceof PlaySoundS2CPacket var2 && this.II1Il11l111II11IIl(var2)) {
         this.lll1111l1llIIllI = new Vec3d(var2.getX(), var2.getY(), var2.getZ());
      }
   }

   private boolean lllI1IIII11IlII111I1l1lI1l() {
      return this.spec.lI1IlIl1I11II111l11l(0);
   }

   private void IIl1lI1I11llI11ll() {
      if (this.Il1lIlIIl1l != -1 && !GC.player.isDead() && ++this.lIlI11IIII1Il1Il111l1l1 <= 60) {
         switch (this.step) {
            case 0:
               I1IlIlIlllI1III1l1l1I1l1IlI111.lllI1IIllI1II1(this.Il1lIlIIl1l, 8);
               this.lIIIIlI1llIIlI111IIIllIII1 = true;
               this.step = 1;
               break;
            case 1:
               this.step = 2;
               break;
            case 2:
               int var1 = this.Il1lIlIIl1l < 9 ? this.Il1lIlIIl1l : 8;
               ItemStack var2 = GC.player.getInventory().getStack(var1);
               if (this.lIIll11Il1ll1()) {
                  if (this.CaptchaLogger(var2) <= 0L || !this.MojangApi(this.lIII1Illl1llIIl11l1ll)) {
                     this.IIlIll11lllIlIlII11l11IlI();
                     return;
                  }

                  if (!this.II1Il11l111II11IIl(this.lIII1Illl1llIIl11l1ll, 5.0F, GA.I1IllIIlI1lI1111IllI())
                     || !this.II1Il11l111II11IIl(this.lIII1Illl1llIIl11l1ll, 5.0F, this.l1ll1IIlIll111II1II1lII1lIl1())) {
                     return;
                  }

                  this.II1Il11l111II11IIl(this.lIII1Illl1llIIl11l1ll, var2);
               } else if (!CloudAvatarApi(var2)) {
                  this.IIlIll11lllIlIlII11l11IlI();
                  return;
               }

               I1IlIlIlllI1III1l1l1I1l1IlI111.selectSlot(var1);
               IllIlII1l1IIII11lllll1III1.useItem(Hand.MAIN_HAND);
               this.IlI1IllIl11l11I1lI1111I1I.reset();
               this.step = 3;
               break;
            case 3:
               this.IIlIll11lllIlIlII11l11IlI();
               break;
            default:
               this.IIlIll11lllIlIlII11l11IlI();
         }
      } else {
         this.IIlIll11lllIlIlII11l11IlI();
      }
   }

   private boolean Ill111IlI11l(PlayerEntity var1) {
      Long var2 = this.llIIIlI1llIIl1lllI1.get(var1.getUuid());
      return var2 != null && var2 > System.currentTimeMillis();
   }

   private float lIl11lIllI() {
      return GC.player.getHealth() + GC.player.getAbsorptionAmount();
   }

   private boolean lIIll11Il1ll1() {
      return this.spec.lI1IlIl1I11II111l11l(1);
   }

   @EventTarget
   public void onKey(KeyEvent var1) {
      if (this.trigger.lI1IlIl1I11II111l11l(1)
         && this.key.getKeyCode() != -1
         && var1.l1IIIIl1lII1IlIIIll1(this.key.getKeyCode())) {
         if (GC.player != null && GC.currentScreen == null) {
            this.II1Il11l111II11IIl(this.lIIll11Il1ll1() ? this.l11llIIllI1Il1() : null, true);
         }
      }
   }

   private PlayerEntity l11llIIllI1Il1() {
      if (GC.player != null && GC.world != null) {
         PlayerEntity var1 = null;
         double var2 = 0.0;
         double var4 = 0.0;

         for (PlayerEntity var7 : GC.world.getPlayers()) {
            if (var7 != GC.player
               && var7.isAlive()
               && !var7.isSpectator()
               && !AntiBot.I1lI1111lII.l1IIl11lI(var7)
               && !org.zenith.II1Il11l111II11IIl.l1I1IlllIlI().l1IIIIl1lII1IlIIIll1().l1I1IlllIlI(var7)) {
               double var8 = GC.player.distanceTo(var7);
               if (!(var8 > 5.0) && this.I1lIIII1III1lIlIl1l(var7)) {
                  double var10 = this.Animation(var7);
                  if (var1 == null || var10 > var2 || var10 == var2 && var8 < var4) {
                     var1 = var7;
                     var2 = var10;
                     var4 = var8;
                  }
               }
            }
         }

         return var1;
      } else {
         return null;
      }
   }

   private boolean IllI1l1l1(Vec3d var1, Vec3d var2) {
      return GC.world.raycast(new RaycastContext(var1, var2, ShapeType.COLLIDER, FluidHandling.NONE, GC.player)).getType() == Type.MISS;
   }

   private static boolean l1IIIIl1lII1IlIIIll1(LivingEntity var0) {
      if (var0.isUsingItem() && var0.getItemUseTime() >= 10) {
         ItemStack var1 = var0.getActiveItem();
         return !I1IlIlIlllI1III1l1l1I1l1IlI111.IlI11I1111I(var1) && I1IlIlIlllI1III1l1l1I1l1IlI111.l1I1IlllIlI(var1, StatusEffects.INSTANT_HEALTH);
      } else {
         return false;
      }
   }

   private boolean I1IlIIl1llI1lII1l1II1III11() {
      return GC.player.getItemCooldownManager().isCoolingDown(Items.TOTEM_OF_UNDYING.getDefaultStack());
   }

   private static long II1Il11l111II11IIl(int var0, StatusEffectInstance var1) {
      return var0 * 1000000000L + l1I1IlllIlI(var1) * 100L + Math.min(var1.getAmplifier(), 99);
   }

   private AutoThrow() {
   }

   private Rotation l1ll1IIlIll111II1II1lII1lIl1() {
      return GA.I1IIIII1IIlIIllIlI1I1l1l1lIII();
   }

   private boolean MojangApi(PlayerEntity var1) {
      return var1 != null && var1.isAlive() && !var1.isRemoved() && GC.player.distanceTo(var1) <= 5.0F;
   }

   private void II1Il11l111II11IIl(PlayerEntity var1, boolean var2) {
      if (this.step < 0 && GC.currentScreen == null && GC.player.currentScreenHandler instanceof PlayerScreenHandler) {
         if (!this.lIIll11Il1ll1() || var1 != null) {
            int var3 = this.lIIll11Il1ll1() ? this.IllII1lll() : I1IlIlIlllI1III1l1l1I1l1IlI111.l11IllI1I11(AutoThrow::CloudAvatarApi);
            if (var3 == -1) {
               if (var2) {
                  org.zenith.II1Il11l111II11IIl.l1I1IlllIlI()
                     .CaptchaLogger()
                     .II1Il11l111II11IIl(this.getCategory().getIcon(), Text.of("Нет подходящего взрывного зелья"));
               }
            } else {
               this.Il1lIlIIl1l = var3;
               this.lIII1Illl1llIIl11l1ll = this.lIIll11Il1ll1() ? var1 : null;
               this.ll1III111I11l11lIII11l1I1 = GC.player.getInventory().getSelectedSlot();
               this.lIIIIlI1llIIlI111IIIllIII1 = false;
               this.lIlI11IIII1Il1Il111l1l1 = 0;
               this.step = var3 < 9 ? 2 : 0;
            }
         }
      }
   }

   private boolean II1Il11l111II11IIl(LivingEntity var1, float var2, Rotation var3) {
      if (var3 == null) {
         return false;
      }

      Vec3d var4 = GC.player.getEyePos();
      Vec3d var5 = var4.add(var3.Il1I1llIIIlIlIllllllIIIlI1().multiply(var2 + 1.0F));
      Box var6 = var1.getBoundingBox().expand(0.15);
      return var6.contains(var4) || var6.raycast(var4, var5).isPresent();
   }

   @Override
   public void onDisable() {
      if (__avt == 23070) {
         if (this.step >= 0 && GC.player != null) {
            this.IIlIll11lllIlIlII11l11IlI();
         }

         this.reset();
         this.resetTargets();
         super.onDisable();
      } else {
         throw new IllegalStateException();
      }
   }

   private long CaptchaLogger(ItemStack var1) {
      if (!I1IlIlIlllI1III1l1l1I1l1IlI111.IlI11I1111I(var1)) {
         return 0L;
      }

      List var2 = I1IlIlIlllI1III1l1l1I1l1IlI111.llI1I11I1I1l11Il1I111I1lllIII1(var1);
      if (var2.isEmpty()) {
         return 0L;
      }

      StatusEffectInstance var3 = null;
      StatusEffectInstance var4 = null;
      StatusEffectInstance var5 = null;

      for (StatusEffectInstance var7 : var2) {
         if (((StatusEffect)var7.getEffectType().value()).getCategory() == StatusEffectCategory.BENEFICIAL
            && !var7.getEffectType().equals(StatusEffects.SPEED)
            && !var7.getEffectType().equals(StatusEffects.JUMP_BOOST)) {
            return 0L;
         }

         if (var7.getEffectType().equals(StatusEffects.WEAKNESS) && var7.getAmplifier() >= 1 && (var3 == null || l1I1IlllIlI(var7) > l1I1IlllIlI(var3))) {
            var3 = var7;
         }

         if (var7.getEffectType().equals(StatusEffects.BLINDNESS) && (var4 == null || l1I1IlllIlI(var7) > l1I1IlllIlI(var4))) {
            var4 = var7;
         }

         if (var5 == null || l1I1IlllIlI(var7) > l1I1IlllIlI(var5)) {
            var5 = var7;
         }
      }

      if (var3 != null) {
         return II1Il11l111II11IIl(3, var3);
      } else {
         return var4 != null ? II1Il11l111II11IIl(2, var4) : II1Il11l111II11IIl(1, var5);
      }
   }

   private void reset() {
      this.step = -1;
      this.lIlI11IIII1Il1Il111l1l1 = 0;
      this.Il1lIlIIl1l = -1;
      this.ll1III111I11l11lIII11l1I1 = -1;
      this.lIIIIlI1llIIlI111IIIllIII1 = false;
      this.lIII1Illl1llIIl11l1ll = null;
   }

   private void IIlIll11lllIlIlII11l11IlI() {
      if (this.lIIIIlI1llIIlI111IIIllIII1 && this.Il1lIlIIl1l != -1) {
         I1IlIlIlllI1III1l1l1I1l1IlI111.lllI1IIllI1II1(this.Il1lIlIIl1l, 8);
      }

      if (this.ll1III111I11l11lIII11l1I1 >= 0) {
         I1IlIlIlllI1III1l1l1I1l1IlI111.selectSlot(this.ll1III111I11l11lIII11l1I1);
      }

      this.reset();
   }

   private static int II1Il11l111II11IIl(ItemStack var0, RegistryKey<Enchantment> var1) {
      if (var0.isEmpty()) {
         return 0;
      }

      for (Entry var3 : var0.getEnchantments().getEnchantmentEntries()) {
         if (((RegistryEntry)var3.getKey()).matchesKey(var1)) {
            return var3.getIntValue();
         }
      }

      return 0;
   }

   @EventTarget
   public void l1lll11l1l(IIIII1111111I11l1l1I1l1I1lI1l var1) {
      if (this.step == 2 && this.lIIll11Il1ll1() && this.lIII1Illl1llIIl11l1ll != null && GC.player != null) {
         Rotation var2 = Rotation.ItemFilter(
            this.lIII1Illl1llIIl11l1ll.getBoundingBox().getCenter(), GC.player.getEyePos()
         );
         GA.II1Il11l111II11IIl(new lllllIIII1l1111IllI(var2, () -> var2, GB.IIIl11IIII11llIIl111l()), 8, this);
      }
   }

   private double II1Il11l111II11IIl(PlayerEntity var1) {
      return 0.0;
   }

   private void resetTargets() {
      this.Il1I1IlIl1l11I11IIIII1IIl = null;
      Arrays.fill(this.II1IIl1lII1lIlI1I1I, null);
   }

   @EventTarget
   public void l1I1IlllIlI(Il1II11111lIl1l1lllllllI11I var1) {
      if (GC.player != null && GC.world != null && GC.interactionManager != null && GC.getNetworkHandler() != null) {
         if (GC.world != this.lIIlllIlll1I1l11I1I1I1lllI) {
            this.lIIlllIlll1I1l11I1I1I1lllI = GC.world;
            this.resetTargets();
            this.llIIIlI1llIIl1lllI1.clear();
            this.lll1111l1llIIllI = null;
         }

         if (this.lIIll11Il1ll1()) {
            this.lI1Illl1ll11();
         }

         if (this.step >= 0) {
            this.IIl1lI1I11llI11ll();
         } else if (this.trigger.lI1IlIl1I11II111l11l(0)) {
            if (!this.lIIll11Il1ll1()) {
               this.ll1lI1lI1II1l1l();
               if (this.IlI1IllIl11l11I1lI1111I1I.IIIIlIllI1111I1lIl(5000L)) {
                  if (this.Il1I1IlIl1l11I11IIIII1IIl instanceof PlayerEntity var4) {
                     if (l1IIIIl1lII1IlIIIll1(var4)) {
                        if (!(IllIlII1l1IIII11lllll1III1.IlllIlllllllIIlI1lI11I11lIll(var4) >= this.targetHealth.IlIIl1IIl1IlI1IIl1Il1())) {
                           if (!(GC.player.distanceTo(var4) > this.distance.IlIIl1IIl1IlI1IIl1Il1())) {
                              if (this.II1Il11l111II11IIl(var4, this.distance.IlIIl1IIl1IlI1IIl1Il1(), this.l1ll1IIlIll111II1II1lII1lIl1())) {
                                 this.II1Il11l111II11IIl(null, false);
                              }
                           }
                        }
                     }
                  }
               }
            } else if (this.IlI1IllIl11l11I1lI1111I1I.IIIIlIllI1111I1lIl(500L)) {
               if (!(this.lIl11lIllI() >= this.selfHealth.IlIIl1IIl1IlI1IIl1Il1())) {
                  if (!this.totemCooldown.isEnabled() || this.I1IlIIl1llI1lII1l1II1III11()) {
                     PlayerEntity var2 = this.l11llIIllI1Il1();
                     if (var2 != null && !this.Ill111IlI11l(var2)) {
                        this.II1Il11l111II11IIl(var2, false);
                     }
                  }
               }
            }
         }
      }
   }

   private static int __aetherealVaultGate() {
      return 23070;
   }

   private boolean II1Il11l111II11IIl(PlaySoundS2CPacket var1) {
      if (!org.zenith.II1Il11l111II11IIl.l1I1IlllIlI().lI1IlIl1I11II111l11l().I1I11IIII1l111I()) {
         return false;
      }

      String var2 = var1.getSound().getIdAsString();
      return var2.contains("minecraft:entity.illusioner.cast_spell") && (var1.getVolume() == 1.0F || var1.getPitch() == 1.0F);
   }

   private void ll1lI1lI1II1l1l() {
      LivingEntity[] var1 = new LivingEntity[]{
         Aura.lIII11IlIIIlIIl1llllI11I.l1IlI11ll1l11II11(),
         AimAssist.Ill1II11IIlI1I1I1l.l1IlI11ll1l11II11(),
         TriggerBot.llI1l11l11IllI1I1I1l1lI11lII.l1IlI11ll1l11II11()
      };
      boolean var2 = false;

      for (int var3 = 0; var3 < var1.length; var3++) {
         LivingEntity var4 = var1[var3];
         if (var4 != null && var4 != this.II1IIl1lII1lIlI1I1I[var3] && this.l1I1IIl111Il1l1l(var4)) {
            this.Il1I1IlIl1l11I11IIIII1IIl = var4;
         }

         if (var4 != null && var4 == this.Il1I1IlIl1l11I11IIIII1IIl) {
            var2 = true;
         }

         this.II1IIl1lII1lIlI1I1I[var3] = var4;
      }

      if (var2) {
         this.Il111l1lI1I1l11I.reset();
      }

      if (!this.l1I1IIl111Il1l1l(this.Il1I1IlIl1l11I11IIIII1IIl) || this.Il111l1lI1I1l11I.IIIIlIllI1111I1lIl(5000L)) {
         this.Il1I1IlIl1l11I11IIIII1IIl = null;

         for (LivingEntity var6 : var1) {
            if (this.l1I1IIl111Il1l1l(var6)) {
               this.Il1I1IlIl1l11I11IIIII1IIl = var6;
               this.Il111l1lI1I1l11I.reset();
               break;
            }
         }
      }
   }

   private double Animation(PlayerEntity var1) {
      double var2 = 0.0;

      for (EquipmentSlot var5 : EquipmentSlot.VALUES) {
         if (var5.getType() == net.minecraft.entity.EquipmentSlot.Type.HUMANOID_ARMOR) {
            ItemStack var6 = var1.getEquippedStack(var5);
            var2 += I1l1llll1llIlIl1II11II(var6) + II1Il11l111II11IIl(var6, Enchantments.PROTECTION) * 2.0;
         }
      }

      ItemStack var7 = var1.getMainHandStack();
      return var2 + I1l1llll1llIlIl1II11II(var7) + II1Il11l111II11IIl(var7, Enchantments.SHARPNESS);
   }

   private static double I1l1llll1llIlIl1II11II(ItemStack var0) {
      if (var0.isEmpty()) {
         return 0.0;
      }

      AttributeModifiersComponent var1 = (AttributeModifiersComponent)var0.get(DataComponentTypes.ATTRIBUTE_MODIFIERS);
      if (var1 == null) {
         return 0.0;
      }

      double var2 = 0.0;

      for (net.minecraft.component.type.AttributeModifiersComponent.Entry var5 : var1.modifiers()) {
         if (var5.attribute().equals(EntityAttributes.ARMOR)
            || var5.attribute().equals(EntityAttributes.ARMOR_TOUGHNESS)
            || var5.attribute().equals(EntityAttributes.ATTACK_DAMAGE)) {
            var2 += var5.modifier().value();
         }
      }

      return var2;
   }

   private static boolean CloudAvatarApi(ItemStack var0) {
      return I1IlIlIlllI1III1l1l1I1l1IlI111.IlI11I1111I(var0) && I1IlIlIlllI1III1l1l1I1l1IlI111.l1I1IlllIlI(var0, StatusEffects.INSTANT_HEALTH);
   }

   private void lI1Illl1ll11() {
      long var1 = System.currentTimeMillis();
      Vec3d var3 = this.lll1111l1llIIllI;
      this.lll1111l1llIIllI = null;
      if (!this.llIIIlI1llIIl1lllI1.isEmpty()) {
         this.llIIIlI1llIIl1lllI1.entrySet().removeIf(var3x -> {
            if (var3x.getValue() <= var1) {
               return true;
            }

            PlayerEntity var4 = GC.world.getPlayerByUuid(var3x.getKey());
            return var4 == null || var3 != null && var4.getEntityPos().squaredDistanceTo(var3) <= 256.0;
         });
      }
   }

   private static int l1I1IlllIlI(StatusEffectInstance var0) {
      return var0.isInfinite() ? 1000000 : Math.min(var0.getDuration(), 1000000);
   }

   private int IllII1lll() {
      int var1 = -1;
      long var2 = 0L;

      for (int var4 = 0; var4 < 36; var4++) {
         long var5 = this.CaptchaLogger(GC.player.getInventory().getStack(var4));
         if (var5 > var2) {
            var1 = var4;
            var2 = var5;
         }
      }

      return var1;
   }

   @Override
   public void onEnable() {
      if (__avt == 23070) {
         this.reset();
         this.resetTargets();
         this.llIIIlI1llIIl1lllI1.clear();
         super.onEnable();
      } else {
         throw new IllegalStateException();
      }
   }

   private void II1Il11l111II11IIl(PlayerEntity var1, ItemStack var2) {
      int var3 = 0;

      for (StatusEffectInstance var5 : I1IlIlIlllI1III1l1l1I1l1IlI111.llI1I11I1I1l11Il1I111I1lllIII1(var2)) {
         var3 = Math.max(var3, l1I1IlllIlI(var5));
      }

      this.llIIIlI1llIIl1lllI1.put(var1.getUuid(), System.currentTimeMillis() + (long)((float)(var3 * 50L) * 0.75F));
   }
}
