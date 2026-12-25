package org.zenith.client.modules.impl.render.embers;

import com.darkmagician6.eventapi.EventTarget;
import java.util.List;
import java.util.Queue;
import java.util.Random;
import java.util.concurrent.ConcurrentLinkedQueue;
import net.minecraft.client.network.ClientPlayerEntity;
import net.minecraft.client.render.Camera;
import net.minecraft.client.world.ClientWorld;
import net.minecraft.entity.Entity;
import net.minecraft.entity.LivingEntity;
import net.minecraft.sound.SoundCategory;
import net.minecraft.sound.SoundEvent;
import net.minecraft.sound.SoundEvents;
import org.zenith.Color;
import org.zenith.JumpCircleRenderer;
import org.zenith.ModuleInfo;
import org.zenith.ModuleCategory;
import org.zenith.ColorSetting;
import org.zenith.NumberSetting;
import org.zenith.Module;
import org.zenith.BooleanSetting;
import org.zenith.StoreManager;
import org.zenith.Setting;
import org.zenith.AttackEntityEvent;
import org.zenith.ll1lI1l111lllllI1;
import org.zenith.ModeSetting;
import org.zenith.Render3DEvent;

@ModuleInfo(name = "Crimson Embers", category = ModuleCategory.RENDER, description = "module.crimsonEmbers.description")
public final class CrimsonEmbers extends Module {
   public static final CrimsonEmbers pD = new CrimsonEmbers();
   private static final int pE = 8;
   private static final double pF = 24.0;
   private static final int pG = -53700;
   private final NumberSetting density = new NumberSetting(
      "module.crimsonEmbers.density", 1.0F, 0.2F, 3.0F, 0.1F, "module.crimsonEmbers.density.desc", "x"
   );
   private final NumberSetting span = new NumberSetting(
      "module.crimsonEmbers.span", 1.0F, 0.5F, 2.0F, 0.05F, "module.crimsonEmbers.span.desc", "x"
   );
   private final NumberSetting glow = new NumberSetting(
      "module.crimsonEmbers.glow", 1.0F, 0.0F, 2.0F, 0.05F, "module.crimsonEmbers.glow.desc", "x"
   );
   private final ModeSetting color2 = new ModeSetting(
      "module.crimsonEmbers.color",
      "module.crimsonEmbers.color.desc",
      () -> true,
      "module.crimsonEmbers.color.crimson",
      "module.particles.sync",
      "module.particles.custom"
   );
   private final ColorSetting customColor = new ColorSetting(
      "module.crimsonEmbers.customColor",
      "module.crimsonEmbers.customColor.desc",
      new Color(255, 46, 60),
      () -> this.color2.lI1IlIl1I11II111l11l(2)
   );
   private final BooleanSetting shards = new BooleanSetting("module.crimsonEmbers.shards", "module.crimsonEmbers.shards.desc", true);
   private final NumberSetting volley = new NumberSetting(
      "module.crimsonEmbers.volley", 2.0F, 1.0F, 4.0F, 1.0F, "module.crimsonEmbers.volley.desc", "", this.shards::isEnabled
   );
   private final BooleanSetting shake = new BooleanSetting("module.crimsonEmbers.shake", "module.crimsonEmbers.shake.desc", true, this.shards::isEnabled);
   private final BooleanSetting sounds = new BooleanSetting("module.crimsonEmbers.sounds", "module.crimsonEmbers.sounds.desc", true, this.shards::isEnabled);
   private final II1Il11l111II11IIl pQ = new II1Il11l111II11IIl();
   private final JumpCircleRenderer pR = new JumpCircleRenderer();
   private final Queue<LivingEntity> pS = new ConcurrentLinkedQueue<>();
   private final Random pT = new Random();
   private final long pU = System.nanoTime();
   private l1I1IlllIlI pV;
   private ClientWorld I11IIlIl1;
   private long lastNanos;
   private static final int __avt = __aetherealVaultGate();

   @EventTarget
   public void II1Il11l111II11IIl(ll1lI1l111lllllI1 var1) {
      if (this.shake.isEnabled()) {
         float var2 = this.pQ.lIIlllIIllIl11l1IIl1l1I1I();
         if (!(var2 <= 0.001F)) {
            double var3 = (System.nanoTime() - this.pU) / 1.0E9;
            double var5 = 0.075 * var2 * var2;
            var1.IllI1l1l1(var1.l111Illlll11I1IIIl().add(Math.sin(var3 * 61.0) * var5, Math.sin(var3 * 53.0 + 1.3) * var5, Math.sin(var3 * 67.0 + 2.1) * var5));
         }
      }
   }

   @Override
   public List<Setting> getSettings() {
      if (__avt == 23070) {
         return List.of(this.density, this.span, this.glow, this.color2, this.customColor, this.shards, this.volley, this.shake, this.sounds);
      } else {
         throw new IllegalStateException();
      }
   }

   @EventTarget
   public void onRender3D(Render3DEvent var1) {
      ClientPlayerEntity var2 = GC.player;
      if (var2 != null && GC.world != null) {
         if (GC.world != this.I11IIlIl1) {
            this.reset();
            this.I11IIlIl1 = GC.world;
         }

         long var3 = System.nanoTime();
         float var5 = this.lastNanos == 0L ? 0.0F : Math.min(0.1F, (float)(var3 - this.lastNanos) / 1.0E9F);
         this.lastNanos = var3;
         float var6 = var1.I1l1I1I11Il1IllIl1();
         Camera var7 = GC.getEntityRenderDispatcher().camera;
         if (var7 != null) {
            if (this.pV == null) {
               this.pV = new l1I1IlllIlI();
            }

            boolean var8 = var2.isAlive() && !var2.isSpectator() && !var2.isInvisible();
            if (var8) {
               this.pV.II1Il11l111II11IIl(var2, var6, var5, (var3 - this.pU) / 1.0E9, this.span.IlIIl1IIl1IlI1IIl1Il1());
               this.IllI1l1l1(var2, var6);
               this.pV.II1Il11l111II11IIl(this.pQ, var5, this.density.IlIIl1IIl1IlI1IIl1Il1());
            } else {
               this.pS.clear();
            }

            this.pQ.update(var5, var6);
            this.pR.II1Il11l111II11IIl(var7, Math.max(0.03F, this.glow.IlIIl1IIl1IlI1IIl1Il1()));
            this.pQ.II1Il11l111II11IIl(this.pR, this.color());
            this.pR.l1lll11l1l(var1.IIlIIl1I111lIl11l());
         }
      } else {
         this.reset();
      }
   }

   private void II1Il11l111II11IIl(double var1, double var3, double var5, SoundEvent var7, float var8, float var9) {
      if (this.sounds.isEnabled() && GC.world != null) {
         GC.world.playSoundClient(var1, var3, var5, var7, SoundCategory.PLAYERS, var8, var9 * (0.92F + this.pT.nextFloat() * 0.16F), false);
      }
   }

   private static int __aetherealVaultGate() {
      return 23070;
   }

   private boolean l11IIIl1ll1II1I1I(StoreManager.IllI1l1l1 var1) {
      return false;
   }

   @Override
   public void onDisable() {
      super.onDisable();
      this.reset();
   }

   @EventTarget
   public void onAttackEntity(AttackEntityEvent var1) {
      if (var1.l1I1l11llIIlIIl111l1lllI1I() == AttackEntityEvent.II1Il11l111II11IIl.llII1111IIl1lIl1 && this.shards.isEnabled()) {
         Entity var2 = var1.I1l1lII1ll11II1lll11l1l1I();
         if (var2 instanceof LivingEntity var3 && var2 != GC.player) {
            if (this.pS.size() < 8) {
               this.pS.offer(var3);
            }
         }
      }
   }

   @Override
   public void onEnable() {
      if (__avt == 23070) {
         super.onEnable();
         this.reset();
      } else {
         throw new IllegalStateException();
      }
   }

   private void IllI1l1l1(ClientPlayerEntity var1, float var2) {
      LivingEntity var3;
      while ((var3 = this.pS.poll()) != null) {
         if (!var3.isRemoved()
            && !(var3.squaredDistanceTo(var1) > 576.0)
            && this.pV.II1Il11l111II11IIl(this.pQ, var3, Math.round(this.volley.IlIIl1IIl1IlI1IIl1Il1()), var2)) {
            this.II1Il11l111II11IIl(var1.getX(), var1.getY() + 1.4, var1.getZ(), (SoundEvent)SoundEvents.ITEM_TRIDENT_THROW.value(), 0.6F, 1.6F);
         }
      }
   }

   private int color() {
      if (this.color2.lI1IlIl1I11II111l11l(1)) {
         return org.zenith.II1Il11l111II11IIl.l1I1IlllIlI().MojangApi().getClientColor(0).II11IllIIll1Ill1llIIlllIlI() | 0xFF000000;
      } else {
         return this.color2.lI1IlIl1I11II111l11l(2) ? this.customColor.lI11lIl11Il11111llll().II11IllIIll1Ill1llIIlllIlI() | 0xFF000000 : -53700;
      }
   }

   private void reset() {
      this.pV = null;
      this.pQ.clear();
      this.pS.clear();
      this.lastNanos = 0L;
   }

   private CrimsonEmbers() {
      this.pQ.II1Il11l111II11IIl((var1, var3, var5) -> this.II1Il11l111II11IIl(var1, var3, var5, SoundEvents.ITEM_TRIDENT_HIT, 0.5F, 1.35F));
   }
}
