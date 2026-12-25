package org.zenith.client.modules.impl.movement;

import com.darkmagician6.eventapi.EventTarget;
import net.minecraft.network.packet.Packet;
import net.minecraft.network.packet.s2c.common.CommonPingS2CPacket;
import net.minecraft.network.packet.s2c.play.EntityVelocityUpdateS2CPacket;
import net.minecraft.network.packet.s2c.play.PlayerPositionLookS2CPacket;
import net.minecraft.text.Text;
import net.minecraft.util.math.MathHelper;
import org.lwjgl.glfw.GLFW;
import org.zenith.ModuleInfo;
import org.zenith.ModuleCategory;
import org.zenith.II1Il11l111II11IIl;
import org.zenith.NumberSetting;
import org.zenith.IlIll11I1lll1II1llI1I1II;
import org.zenith.KeybindSetting;
import org.zenith.Module;
import org.zenith.PlayerTickEvent;
import org.zenith.PacketEvent;
import org.zenith.ModeSetting;
import org.zenith.lllll1l1I11I1Il1111IIl1I111I;
import project.weye.metadata.Allow2Generation;
import project.weye.metadata.Allow2Generation.GenerationLevel;

@ModuleInfo(name = "Timer", description = "module.timer.description", category = ModuleCategory.MOVEMENT)
@Allow2Generation(level = GenerationLevel.FAST)
public final class Timer extends Module {
   public static final Timer l111l1IlI11IllIllIl1I1IIl = new Timer();
   private final ModeSetting mode = new ModeSetting(
      "module.timer.mode", "module.timer.mode.desc", "module.timer.mode.normal", "module.timer.mode.grim"
   );
   private final NumberSetting speed = new NumberSetting(
      "module.timer.speed", 2.0F, 0.1F, 10.0F, 0.1F, "module.timer.speed.desc", "x"
   );
   private final KeybindSetting boostKey = new KeybindSetting(
      "module.timer.boostKey", "module.timer.boostKey.desc", -1, () -> this.mode.lI1IlIl1I11II111l11l(1)
   );
   private final ModeSetting onFlag = new ModeSetting(
      "module.timer.onFlag", "module.timer.onFlag.desc", "module.timer.onFlag.reset", "module.timer.onFlag.disable", "module.timer.onFlag.none"
   );
   private float IIl111Illl111Il1l = 1.0F;
   private float energy;
   private long III111lllIIIIl1I1I;
   private long lI111I1IllllllIII11;
   private static final int __avt = __aetherealVaultGate();

   public float IlIlllII1l1Ill1I1Il1ll() {
      return this.isEnabled() ? this.IIl111Illl111Il1l : 1.0F;
   }

   private void I11lIIII1I11l11l11Il(String var1) {
      II1Il11l111II11IIl.l1I1IlllIlI().CaptchaLogger().II1Il11l111II11IIl(this.getCategory().getIcon(), Text.of(var1));
      this.setToggled(false);
   }

   private Timer() {
   }

   @Override
   public void onDisable() {
      if (__avt == 23070) {
         this.IllIl11l111Il11IlI1Il(1.0F);
         super.onDisable();
      } else {
         throw new IllegalStateException();
      }
   }

   @EventTarget
   public void onPacket(PacketEvent var1) {
      if (GC.player != null && GC.world != null && var1.Ill1ll1I11l1lllIIl()) {
         Packet var2 = var1.lII11l1II11lllI111I1l1I1l1();
         if (this.mode.lI1IlIl1I11II111l11l(1) && var2 instanceof CommonPingS2CPacket) {
            long var3 = System.currentTimeMillis() - this.lI111I1IllllllIII11;
            if (var3 > 2000L) {
               if (System.currentTimeMillis() - this.III111lllIIIIl1I1I > 25000L) {
                  this.III111lllIIIIl1I1I = System.currentTimeMillis();
                  this.energy = 0.0F;
                  return;
               }

               if (!this.IIlllI()) {
                  this.energy = MathHelper.clamp(this.energy + 0.005F, 0.0F, 1.0F);
               }

               var1.cancel();
            }
         }

         if (var2 instanceof PlayerPositionLookS2CPacket) {
            this.lI111I1IllllllIII11 = System.currentTimeMillis();
            if (this.onFlag.lI1IlIl1I11II111l11l(0)) {
               this.IllIl11l111Il11IlI1Il(1.0F);
               this.energy = 0.0F;
            } else if (this.onFlag.lI1IlIl1I11II111l11l(1)) {
               this.energy = 0.0F;
               GC.execute(() -> {
                  if (this.isEnabled()) {
                     this.I11lIIII1I11l11l11Il("Отключён т.к. тебя флагнуло!");
                  }
               });
            }
         }

         if (var2 instanceof EntityVelocityUpdateS2CPacket var5 && this.mode.lI1IlIl1I11II111l11l(1) && var5.getEntityId() == GC.player.getId()) {
            this.IllIl11l111Il11IlI1Il(1.0F);
            this.energy = 0.0F;
         }
      }
   }

   public float IIllll1lll1() {
      if (!this.isEnabled()) {
         return 0.0F;
      } else {
         return this.mode.lI1IlIl1I11II111l11l(0) ? 1.0F : MathHelper.clamp(this.energy, 0.0F, 1.0F);
      }
   }

   private void IllIl11l111Il11IlI1Il(float var1) {
      this.IIl111Illl111Il1l = var1;
      lllll1l1I11I1Il1111IIl1I111I.IllIl11l111Il11IlI1Il(var1);
   }

   private boolean IIlllI() {
      return IlIll11I1lll1II1llI1I1II.II1Il11l111II11IIl(GC.player.input) != 0.0F || IlIll11I1lll1II1llI1I1II.l1I1IlllIlI(GC.player.input) != 0.0F;
   }

   @EventTarget
   public void onPlayerTick(PlayerTickEvent var1) {
      if (GC.player != null && GC.world != null) {
         if (this.mode.lI1IlIl1I11II111l11l(0)) {
            this.IllIl11l111Il11IlI1Il(this.speed.IlIIl1IIl1IlI1IIl1Il1());
         } else if (this.mode.lI1IlIl1I11II111l11l(1)) {
            long var2 = System.currentTimeMillis() - this.lI111I1IllllllIII11;
            if (!(this.energy <= 0.0F) && this.l11I11IIlIlI(this.boostKey.getKeyCode()) && var2 >= 2000L) {
               this.energy = MathHelper.clamp(this.energy - (0.0025F * this.speed.IlIIl1IIl1IlI1IIl1Il1() - 0.0025F), 0.0F, 1.0F);
               this.IllIl11l111Il11IlI1Il(Math.max(this.speed.IlIIl1IIl1IlI1IIl1Il1(), 1.0F));
            } else {
               this.IllIl11l111Il11IlI1Il(1.0F);
            }
         } else {
            this.IllIl11l111Il11IlI1Il(1.0F);
         }
      }
   }

   @Override
   public void onEnable() {
      if (__avt == 23070) {
         this.IIl111Illl111Il1l = 1.0F;
         this.energy = 0.0F;
         if (this.mode.lI1IlIl1I11II111l11l(1)) {
            this.III111lllIIIIl1I1I = System.currentTimeMillis();
         }

         super.onEnable();
      } else {
         throw new IllegalStateException();
      }
   }

   private static int __aetherealVaultGate() {
      return 23070;
   }

   private boolean l11I11IIlIlI(int var1) {
      return var1 != -1 && GLFW.glfwGetKey(GC.getWindow().getHandle(), var1) == 1;
   }
}
