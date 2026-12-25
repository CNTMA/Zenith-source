package org.zenith.client.modules.impl.combat;

import com.darkmagician6.eventapi.EventTarget;
import java.util.HashSet;
import java.util.Set;
import java.util.function.Predicate;
import net.minecraft.entity.EquipmentSlot;
import net.minecraft.entity.LivingEntity;
import net.minecraft.entity.EquipmentSlot.Type;
import net.minecraft.entity.effect.StatusEffects;
import net.minecraft.item.Item;
import net.minecraft.item.ItemStack;
import net.minecraft.item.Items;
import net.minecraft.network.packet.s2c.play.EntityS2CPacket;
import net.minecraft.registry.Registries;
import net.minecraft.screen.PlayerScreenHandler;
import net.minecraft.text.Text;
import net.minecraft.util.Identifier;
import org.zenith.Color;
import org.zenith.ModuleInfo;
import org.zenith.I1IlIlIlllI1III1l1l1I1l1IlI111;
import org.zenith.ModuleCategory;
import org.zenith.IlI11lIIlIl1Il1I1lI;
import org.zenith.Module;
import org.zenith.BooleanSetting;
import org.zenith.Render2DEvent;
import org.zenith.PlayerTickEvent;
import org.zenith.PlayerInputEvent;
import org.zenith.AttackEntityEvent;
import org.zenith.PacketEvent;
import org.zenith.client.modules.impl.render.Interface;
import org.zenith.utility.render.display.base.CustomDrawContext;

@ModuleInfo(name = "PvpHelper", category = ModuleCategory.COMBAT, description = "module.pvphelper.description")
public final class PvpHelper extends Module {
   public static final PvpHelper I1IIl1I1111IlIllIlII1l1II111I1 = new PvpHelper();
   private static final int lIllllI1I11I1IlI1ll = 32;
   private final BooleanSetting healHelper = new BooleanSetting("module.pvpHelper.healHelper", "module.pvpHelper.healHelper.desc", true);
   private final BooleanSetting reduceCooldown = new BooleanSetting("module.pvpHelper.reduceCooldown", "module.pvpHelper.reduceCooldown.desc", false);
   private final BooleanSetting autoChorus = new BooleanSetting("module.pvpHelper.autoChorus", "module.pvpHelper.autoChorus.desc", false);
   private final BooleanSetting warnArmor = new BooleanSetting("module.pvpHelper.warnArmor", "module.pvpHelper.warnArmor.desc", true);
   private final Set<Integer> ll1IIlII1IIll1IIl1ll11I = new HashSet<>();
   private long IllIIl11llIllI111IlllllIlII1I;
   private boolean ll1I11lI1ll1lllIIlI11l;
   private int III11llI1I111IlllI1Ill;
   private volatile long II1Illl111I1I1IIllIIl11II111;
   private final IlI11lIIlIl1Il1I1lI IlllII1II1I11l11 = new IlI11lIIlIl1Il1I1lI();
   private final IlI11lIIlIl1Il1I1lI IlIlI11Il1llll11l = new IlI11lIIlIl1Il1I1lI();
   private volatile int lIlI1Ill11I11l = -1;
   private boolean IlI1lI111Ill;
   private boolean I1IIl11lIllll11I;
   private int lIll1l1111I111I111IIIl1I1Ill1 = -1;
   private int lIlII1l11I111 = -1;
   private boolean lIII1l1l111IlI11II11IIII = true;
   private static final int __avt = __aetherealVaultGate();

   @EventTarget
   public void onPlayerTick(PlayerTickEvent var1) {
      if (GC.player != null && GC.world != null && GC.interactionManager != null) {
         this.IlIlIIlIll();
         this.IllIIIl1ll();
         this.II1l111II1I();
         this.IIlII1l1I1II1llI();
      }
   }

   private void IllIIIl1ll() {
      this.ll1IIlII1IIll1IIl1ll11I.clear();
      if (this.healHelper.isEnabled() && org.zenith.II1Il11l111II11IIl.l1I1IlllIlI().lI1IlIl1I11II111l11l().lII1III1lIlIIll1l11ll1I()) {
         if (!GC.player.hasStatusEffect(StatusEffects.STRENGTH)) {
            this.lIIl11l111lIIl1ll(
               var0 -> I1IlIlIlllI1III1l1l1I1l1IlI111.l1lI1l1(var0) && I1IlIlIlllI1III1l1l1I1l1IlI111.l1I1IlllIlI(var0, StatusEffects.STRENGTH)
            );
         }

         if (!(GC.player.getHealth() + GC.player.getAbsorptionAmount() > 19.0F)) {
            long var1 = org.zenith.II1Il11l111II11IIl.l1I1IlllIlI().lI1IlIl1I11II111l11l().IIlI1IIII1IIl1ll1lIl() ? 10000L : 20000L;
            if (System.currentTimeMillis() - this.IllIIl11llIllI111IlllllIlII1I >= var1) {
               this.lIIl11l111lIIl1ll(
                  var0 -> I1IlIlIlllI1III1l1l1I1l1IlI111.l1lI1l1(var0) && I1IlIlIlllI1III1l1l1I1l1IlI111.l1I1IlllIlI(var0, StatusEffects.INSTANT_HEALTH)
               );
            } else if (GC.player.getHungerManager().getFoodLevel() < 20) {
               this.lIIl11l111lIIl1ll(var0 -> var0.isOf(Items.GOLDEN_CARROT));
            } else if (!GC.player.getItemCooldownManager().isCoolingDown(Items.GOLDEN_APPLE.getDefaultStack())) {
               this.lIIl11l111lIIl1ll(var0 -> var0.isOf(Items.GOLDEN_APPLE));
            } else {
               this.lIIl11l111lIIl1ll(var0 -> var0.isOf(Items.ENCHANTED_GOLDEN_APPLE));
            }
         }
      }
   }

   private void lIIl11l111lIIl1ll(Predicate<ItemStack> var1) {
      int var2 = I1IlIlIlllI1III1l1l1I1l1IlI111.ItemFilter(var1);
      if (var2 != -1) {
         this.ll1IIlII1IIll1IIl1ll11I.add(var2);
      }
   }

   @EventTarget
   public void onPlayerInput(PlayerInputEvent var1) {
   }

   private void II1l111II1I() {
      if (!this.autoChorus.isEnabled()) {
         this.lIIIlIl1Il11111I();
         this.IlllII1II1I11l11.reset();
      } else {
         LivingEntity var1 = Aura.lIII11IlIIIlIIl1llllI11I.l1IlI11ll1l11II11();
         if (var1 == null) {
            this.IlllII1II1I11l11.reset();
            if (this.IlI1lI111Ill && !GC.player.isUsingItem()) {
               this.lIIIlIl1Il11111I();
            }
         } else if (!var1.isAlive()) {
            this.IlllII1II1I11l11.reset();
         } else {
            this.lIlI1Ill11I11l = var1.getId();
            boolean var2 = var1.isUsingItem() && var1.getActiveItem().isOf(Items.CHORUS_FRUIT);
            if (!var2 || GC.player.squaredDistanceTo(var1) > 25.0) {
               this.IlllII1II1I11l11.reset();
            } else if (!this.IlI1lI111Ill && GC.currentScreen == null && !GC.player.isUsingItem() && this.IlllII1II1I11l11.IIIIlIllI1111I1lIl(200L)) {
               this.II1IIllI11lIlII1ll1lI1Il();
            }

            if (this.IlI1lI111Ill) {
               if (GC.player.isUsingItem()) {
                  this.I1IIl11lIllll11I = true;
               } else if (this.I1IIl11lIllll11I) {
                  this.lIIIlIl1Il11111I();
                  return;
               }

               if (this.IlIlI11Il1llll11l.IIIIlIllI1111I1lIl(2500L)) {
                  this.lIIIlIl1Il11111I();
               }
            }
         }
      }
   }

   private void II1IIllI11lIlII1ll1lI1Il() {
      if (GC.player.currentScreenHandler instanceof PlayerScreenHandler) {
         int var1 = I1IlIlIlllI1III1l1l1I1l1IlI111.l11IllI1I11(var0 -> var0.isOf(Items.CHORUS_FRUIT));
         if (var1 != -1) {
            int var2 = GC.player.getInventory().getSelectedSlot();
            this.lIll1l1111I111I111IIIl1I1Ill1 = var2;
            this.lIlII1l11I111 = -1;
            if (var1 < 9) {
               I1IlIlIlllI1III1l1l1I1l1IlI111.selectSlot(var1);
            } else {
               this.lIlII1l11I111 = var1;
               I1IlIlIlllI1III1l1l1I1l1IlI111.lllI1IIllI1II1(var1, var2);
            }

            GC.options.useKey.setPressed(true);
            this.IlI1lI111Ill = true;
            this.I1IIl11lIllll11I = false;
            this.IlIlI11Il1llll11l.reset();
         }
      }
   }

   private void IIlII1l1I1II1llI() {
      if (this.warnArmor.isEnabled()) {
         float var1 = 1.0F;

         for (EquipmentSlot var3 : EquipmentSlot.VALUES) {
            if (var3.getType() == Type.HUMANOID_ARMOR) {
               ItemStack var4 = GC.player.getEquippedStack(var3);
               if (!var4.isEmpty() && var4.isDamageable()) {
                  float var5 = var4.getMaxDamage();
                  var1 = Math.min(var1, (var5 - var4.getDamage()) / var5);
               }
            }
         }

         if (var1 < 0.36F) {
            if (this.lIII1l1l111IlI11II11IIII) {
               org.zenith.II1Il11l111II11IIl.l1I1IlllIlI()
                  .CaptchaLogger()
                  .II1Il11l111II11IIl(this.getCategory().getIcon(), Text.of("Броня почти сломана!"));
               this.lIII1l1l111IlI11II11IIII = false;
            }
         } else {
            this.lIII1l1l111IlI11II11IIII = true;
         }
      }
   }

   public int II1Il11l111II11IIl(Identifier var1, int var2) {
      if (this.isEnabled() && this.reduceCooldown.isEnabled() && var2 > 0) {
         Item var3 = (Item)Registries.ITEM.get(var1);
         return var3 != Items.ENCHANTED_GOLDEN_APPLE && var3 != Items.GOLDEN_APPLE && var3 != Items.POTION && var3 != Items.CHORUS_FRUIT
            ? var2
            : Math.max(1, var2 - 32);
      } else {
         return var2;
      }
   }

   @EventTarget
   public void onPacket(PacketEvent var1) {
      if (var1.Ill1ll1I11l1lllIIl()) {
         if (this.IlI1lI111Ill && var1.lII11l1II11lllI111I1l1I1l1() instanceof EntityS2CPacket var2) {
            GC.execute(() -> {
               if (GC.world != null && var2.getEntity(GC.world) != null && var2.getEntity(GC.world).getId() == this.lIlI1Ill11I11l) {
                  this.IlIlI11Il1llll11l.reset();
               }
            });
         }
      }
   }

   private static int __aetherealVaultGate() {
      return 23070;
   }

   @Override
   public void onEnable() {
      if (__avt == 23070) {
         this.ll1IIlII1IIll1IIl1ll11I.clear();
         this.IllIIl11llIllI111IlllllIlII1I = 0L;
         this.ll1I11lI1ll1lllIIlI11l = false;
         this.II1Illl111I1I1IIllIIl11II111 = 0L;
         this.lIII1l1l111IlI11II11IIII = true;
         super.onEnable();
      } else {
         throw new IllegalStateException();
      }
   }

   @EventTarget
   public void onRender2D(Render2DEvent var1) {
      if (!this.ll1IIlII1IIll1IIl1ll11I.isEmpty() && GC.player != null && !GC.options.hudHidden) {
         if (!Interface.hr.isEnabled() || !Interface.hr.llI1l111l11IIII1llI11llII()) {
            CustomDrawContext var2 = var1.l1llII1IIlIlIIlI1();
            int var3 = var2.getScaledWindowWidth() / 2 - 91;
            int var4 = var2.getScaledWindowHeight() - 22;
            Color var5 = org.zenith.II1Il11l111II11IIl.l1I1IlllIlI()
               .MojangApi()
               .getCurrentStyle()
               .getPrimaryColor()
               .lI11lIl11Il11111llll()
               .I1lllIIlIlll(0.45F);

            for (int var7 : this.ll1IIlII1IIll1IIl1ll11I) {
               var2.drawRoundedRect(
                  var3 + 1 + var7 * 20, var4 + 1, 20.0F, 20.0F, org.zenith.utility.render.display.base.II1Il11l111II11IIl.RenderScreenEvent(3.0F), var5
               );
            }
         }
      }
   }

   private void IlIlIIlIll() {
      ItemStack var1 = GC.player.getActiveItem();
      if (GC.player.isUsingItem()
         && I1IlIlIlllI1III1l1l1I1l1IlI111.l1lI1l1(var1)
         && I1IlIlIlllI1III1l1l1I1l1IlI111.l1I1IlllIlI(var1, StatusEffects.INSTANT_HEALTH)) {
         this.ll1I11lI1ll1lllIIlI11l = true;
         this.III11llI1I111IlllI1Ill = GC.player.getItemUseTimeLeft();
      } else if (this.ll1I11lI1ll1lllIIlI11l) {
         if (this.III11llI1I111IlllI1Ill <= 2) {
            this.IllIIl11llIllI111IlllllIlII1I = System.currentTimeMillis();
         }

         this.ll1I11lI1ll1lllIIlI11l = false;
      }
   }

   @Override
   public void onDisable() {
      if (__avt == 23070) {
         this.lIIIlIl1Il11111I();
         this.ll1IIlII1IIll1IIl1ll11I.clear();
         super.onDisable();
      } else {
         throw new IllegalStateException();
      }
   }

   private void lIIIlIl1Il11111I() {
      if (this.IlI1lI111Ill) {
         GC.options.useKey.setPressed(false);
         if (GC.player != null && GC.interactionManager != null) {
            if (this.lIlII1l11I111 != -1 && this.lIll1l1111I111I111IIIl1I1Ill1 != -1) {
               I1IlIlIlllI1III1l1l1I1l1IlI111.lllI1IIllI1II1(this.lIlII1l11I111, this.lIll1l1111I111I111IIIl1I1Ill1);
            }

            if (this.lIll1l1111I111I111IIIl1I1Ill1 != -1) {
               I1IlIlIlllI1III1l1l1I1l1IlI111.selectSlot(this.lIll1l1111I111I111IIIl1I1Ill1);
            }
         }

         this.IlllII1II1I11l11.reset();
         this.IlIlI11Il1llll11l.reset();
      }

      this.IlI1lI111Ill = false;
      this.I1IIl11lIllll11I = false;
      this.lIll1l1111I111I111IIIl1I1Ill1 = -1;
      this.lIlII1l11I111 = -1;
   }

   private PvpHelper() {
   }

   public boolean l11Il1I1IIl1lll111l1111lllIIl(int var1) {
      return this.isEnabled() && this.ll1IIlII1IIll1IIl1ll11I.contains(var1);
   }

   @EventTarget
   public void onAttackEntity(AttackEntityEvent var1) {
      if (this.autoChorus.isEnabled() && this.IlI1lI111Ill) {
         var1.cancel();
      }
   }
}
