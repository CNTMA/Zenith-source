package org.zenith.client.modules.impl.misc;

import com.darkmagician6.eventapi.EventTarget;
import java.util.ArrayDeque;
import java.util.Deque;
import net.minecraft.network.packet.Packet;
import net.minecraft.network.packet.c2s.play.PlayerInteractEntityC2SPacket;
import net.minecraft.text.Text;
import org.zenith.Color;
import org.zenith.ModuleInfo;
import org.zenith.ModuleCategory;
import org.zenith.II1Il11l111II11IIl;
import org.zenith.NumberSetting;
import org.zenith.Module;
import org.zenith.BooleanSetting;
import org.zenith.Render2DEvent;
import org.zenith.PlayerTickEvent;
import org.zenith.PacketEvent;
import org.zenith.base.font.Font;
import org.zenith.base.font.Fonts;
import org.zenith.client.screens.nlgui.style.ZenithStyle;
import org.zenith.utility.render.display.base.CustomDrawContext;

@ModuleInfo(name = "SelfFlag", category = ModuleCategory.MISC, description = "module.selfflag.description")
public class SelfFlag extends Module {
   public static final SelfFlag Il11l1lI1II1II = new SelfFlag();
   private final BooleanSetting overlay = new BooleanSetting("module.selfFlag.overlay", true);
   private final NumberSetting x = new NumberSetting("module.selfFlag.x", 6.0F, 0.0F, 400.0F, 1.0F);
   private final NumberSetting y = new NumberSetting("module.selfFlag.y", 60.0F, 0.0F, 400.0F, 1.0F);
   private final BooleanSetting warn = new BooleanSetting("module.selfFlag.warn", true);
   private static final float llIIIIIlIlllII1lIIll = 12.0F;
   private static final float l1lI111IIl1l1lI111lIll1I1I1l = 30.0F;
   private static final float I111l1IIIl111Il11llIl = 220.0F;
   private static final float lI11II1ll111lI1I1I1IlIl1ll = 500.0F;
   private static final float lll1II1I1lIlI = 3.0F;
   private static final float I1llI11IIl1I11llI = 3.6F;
   private static final long IIl1l1lI1lIII1IlIll111lI = 3000L;
   private float I1II1lIl1I1Il1;
   private float l111l1IllIlI1l1;
   private boolean II111I1lll;
   private long IlI1IIlI1l;
   private final Deque<long[]> l11I11111II1l = new ArrayDeque<>();
   private final Deque<float[]> lI1I1I11IIll11IIl1IIl1l1I1111 = new ArrayDeque<>();
   private long IIIIIlIIllllll1llI;
   private static final int __avt = __aetherealVaultGate();

   private float Il1IlllIIl111() {
      long var1 = 0L;

      for (long[] var4 : this.l11I11111II1l) {
         var1 += var4[1];
      }

      return (float)var1 / 100.0F;
   }

   private boolean active() {
      return this.IlI1IIlI1l != 0L && System.currentTimeMillis() - this.IlI1IIlI1l < 3000L;
   }

   private static int __aetherealVaultGate() {
      return 23070;
   }

   private float lIIl111IIl11l11Il1111IlIlIlI() {
      float var1 = 0.0F;
      int var2 = 0;

      for (float[] var4 : this.lI1I1I11IIll11IIl1IIl1l1I1111) {
         if (var4[2] > 0.0F && this.NetRegionManager(var4) < 9000L) {
            var1 += var4[2];
            var2++;
         }
      }

      if (var2 < 4) {
         return 0.0F;
      }

      var1 /= var2;
      float var7 = 0.0F;

      for (float[] var5 : this.lI1I1I11IIll11IIl1IIl1l1I1111) {
         if (var5[2] > 0.0F && this.NetRegionManager(var5) < 9000L) {
            var7 += (var5[2] - var1) * (var5[2] - var1);
         }
      }

      float var9 = (float)Math.sqrt(var7 / var2) / Math.max(1.0F, var1);
      return this.lIIIlI1III1(0.5F - var9, 0.0F, 0.35F);
   }

   @EventTarget
   public void onPacket(PacketEvent var1) {
      if (!var1.Ill1ll1I11l1lllIIl() && GC.player != null) {
         Packet var2 = var1.lII11l1II11lllI111I1l1I1l1();
         if (var2 instanceof PlayerInteractEntityC2SPacket) {
            long var3 = System.currentTimeMillis();
            float var5 = this.II111I1lll ? Math.abs(this.wrap(GC.player.getYaw() - this.I1II1lIl1I1Il1)) : 0.0F;
            float var6 = this.IlI1IIlI1l == 0L ? -1.0F : (float)(var3 - this.IlI1IIlI1l);
            this.IlI1IIlI1l = var3;
            float var7 = GC.targetedEntity != null ? GC.player.distanceTo(GC.targetedEntity) : -1.0F;
            float var8 = GC.targetedEntity != null ? 1.0F : 0.0F;
            this.lI1I1I11IIll11IIl1IIl1l1I1111.addLast(new float[]{(float)var3, var5, var6, var7, var8});

            while (this.lI1I1I11IIll11IIl1IIl1l1I1111.size() > 12) {
               this.lI1I1I11IIll11IIl1IIl1l1I1111.removeFirst();
            }

            if (this.warn.isEnabled() && this.II1IIIlIl1II11I1l1Il1() >= 70.0F && var3 - this.IIIIIlIIllllll1llI > 4000L) {
               this.IIIIIlIIllllll1llI = var3;
               II1Il11l111II11IIl.l1I1IlllIlI()
                  .CaptchaLogger()
                  .II1Il11l111II11IIl("!", Text.of("SelfFlag: риск палева " + (int)this.II1IIIlIl1II11I1l1Il1() + "%"));
            }
         }
      }
   }

   private float lIIIlI1III1(float var1, float var2, float var3) {
      if (var1 <= var2) {
         return 0.0F;
      } else {
         return var1 >= var3 ? 100.0F : (var1 - var2) / (var3 - var2) * 100.0F;
      }
   }

   @Override
   public void onEnable() {
      if (__avt == 23070) {
         super.onEnable();
         this.II111I1lll = false;
         this.IlI1IIlI1l = 0L;
         this.l11I11111II1l.clear();
         this.lI1I1I11IIll11IIl1IIl1l1I1111.clear();
      } else {
         throw new IllegalStateException();
      }
   }

   private void II1Il11l111II11IIl(CustomDrawContext var1, Font var2, String var3, float var4, float var5, float var6, float var7, ZenithStyle var8) {
      var1.drawText(var2, var3, var5 + 8.0F, var6, var8.getTextSecondary().lI11lIl11Il11111llll());
      float var9 = var5 + 62.0F;
      float var10 = var7 - 62.0F - 30.0F;
      var1.drawRoundedRect(
         var9,
         var6 + 1.5F,
         var10,
         4.0F,
         org.zenith.utility.render.display.base.II1Il11l111II11IIl.RenderScreenEvent(2.0F),
         var8.getTextTertiary().lI11lIl11Il11111llll().I1lllIIlIlll(0.25F)
      );
      Color var11 = var4 >= 70.0F
         ? new Color(239, 83, 83)
         : (var4 >= 40.0F ? new Color(242, 169, 59) : new Color(51, 214, 166));
      var1.drawRoundedRect(
         var9, var6 + 1.5F, Math.max(1.0F, var10 * var4 / 100.0F), 4.0F, org.zenith.utility.render.display.base.II1Il11l111II11IIl.RenderScreenEvent(2.0F), var11
      );
      var1.drawText(var2, (int)var4 + "", var5 + var7 - 8.0F - var2.width((int)var4 + ""), var6, var8.getTextSecondary().lI11lIl11Il11111llll());
   }

   private float lIIII11lI111ll11ll11111l() {
      float var1 = 0.0F;

      for (float[] var3 : this.lI1I1I11IIll11IIl1IIl1l1I1111) {
         if (this.NetRegionManager(var3) < 3000L) {
            var1 = Math.max(var1, var3[1]);
         }
      }

      return this.lIIIlI1III1(var1, 12.0F, 30.0F);
   }

   private SelfFlag() {
   }

   private float wrap(float var1) {
      while (var1 > 180.0F) {
         var1 -= 360.0F;
      }

      while (var1 < -180.0F) {
         var1 += 360.0F;
      }

      return var1;
   }

   public float II1IIIlIl1II11I1l1Il1() {
      if (!this.active()) {
         return 0.0F;
      }

      float var1 = this.lIIII11lI111ll11ll11111l();
      float var2 = this.lIIIlI1III1(this.Il1IlllIIl111(), 220.0F, 500.0F);
      float var3 = this.lIIl111IIl11l11Il1111IlIlIlI();
      float var4 = this.l1II1l1lII11I1ll1l();
      float var5 = this.lI1Ill1I1I1();
      return Math.min(100.0F, var1 * 0.3F + var2 * 0.2F + var3 * 0.2F + var4 * 0.2F + var5 * 0.1F);
   }

   private float lI1Ill1I1I1() {
      int var1 = 0;
      int var2 = 0;

      for (float[] var4 : this.lI1I1I11IIll11IIl1IIl1l1I1111) {
         if (this.NetRegionManager(var4) < 3000L) {
            var2++;
            if (var4[4] < 0.5F) {
               var1++;
            }
         }
      }

      return var2 == 0 ? 0.0F : (float)var1 / var2 * 100.0F;
   }

   private float l1II1l1lII11I1ll1l() {
      float var1 = 0.0F;

      for (float[] var3 : this.lI1I1I11IIll11IIl1IIl1l1I1111) {
         if (var3[3] > 0.0F && this.NetRegionManager(var3) < 3000L) {
            var1 = Math.max(var1, var3[3]);
         }
      }

      return this.lIIIlI1III1(var1, 3.0F, 3.6F);
   }

   private long NetRegionManager(float[] var1) {
      return System.currentTimeMillis() - (long)var1[0];
   }

   @EventTarget
   public void onRender2D(Render2DEvent var1) {
      if (this.overlay.isEnabled()) {
         CustomDrawContext var2 = var1.l1llII1IIlIlIIlI1();
         if (var2 != null) {
            ZenithStyle var3 = II1Il11l111II11IIl.l1I1IlllIlI().MojangApi().getCurrentStyle();
            Font var4 = Fonts.NEW_MEDIUM.getFont(7.0F);
            Font var5 = Fonts.NEW_MEDIUM.getFont(6.0F);
            float var6 = this.x.IlIIl1IIl1IlI1IIl1Il1();
            float var7 = this.y.IlIIl1IIl1IlI1IIl1Il1();
            float var8 = 150.0F;
            float var9 = 11.0F;
            float var10 = 20.0F + var9 * 5.0F + 6.0F;
            Color var11 = var3.getHudBackground().lI11lIl11Il11111llll();
            var2.drawRoundedRect(var6, var7, var8, var10, org.zenith.utility.render.display.base.II1Il11l111II11IIl.RenderScreenEvent(6.0F), var11);
            float var12 = this.II1IIIlIl1II11I1l1Il1();
            Color var13 = var12 >= 70.0F
               ? new Color(239, 83, 83)
               : (var12 >= 40.0F ? new Color(242, 169, 59) : new Color(51, 214, 166));
            var2.drawText(var4, "DETECT RISK", var6 + 8.0F, var7 + 7.0F, var3.getTextEnable().lI11lIl11Il11111llll());
            var2.drawText(var4, (int)var12 + "%", var6 + var8 - 8.0F - var4.width((int)var12 + "%"), var7 + 7.0F, var13);
            float var14 = var7 + 20.0F;
            this.II1Il11l111II11IIl(var2, var5, "Snap  ", this.lIIII11lI111ll11ll11111l(), var6, var14, var8, var3);
            this.II1Il11l111II11IIl(var2, var5, "Spin  ", this.lIIIlI1III1(this.Il1IlllIIl111(), 220.0F, 500.0F), var6, var14 + var9, var8, var3);
            this.II1Il11l111II11IIl(var2, var5, "Ритм  ", this.lIIl111IIl11l11Il1111IlIlIlI(), var6, var14 + var9 * 2.0F, var8, var3);
            this.II1Il11l111II11IIl(var2, var5, "Reach ", this.l1II1l1lII11I1ll1l(), var6, var14 + var9 * 3.0F, var8, var3);
            this.II1Il11l111II11IIl(var2, var5, "МимоПрицела", this.lI1Ill1I1I1(), var6, var14 + var9 * 4.0F, var8, var3);
         }
      }
   }

   @EventTarget
   public void onPlayerTick(PlayerTickEvent var1) {
      if (__avt == 23070) {
         if (GC.player != null) {
            float var2 = GC.player.getYaw();
            float var3 = GC.player.getPitch();
            if (this.II111I1lll) {
               float var4 = Math.abs(this.wrap(var2 - this.I1II1lIl1I1Il1));
               long var5 = System.currentTimeMillis();
               this.l11I11111II1l.addLast(new long[]{var5, (long)(var4 * 100.0F)});

               while (!this.l11I11111II1l.isEmpty() && var5 - ((long[])this.l11I11111II1l.peekFirst())[0] > 1000L) {
                  this.l11I11111II1l.removeFirst();
               }
            }

            this.I1II1lIl1I1Il1 = var2;
            this.l111l1IllIlI1l1 = var3;
            this.II111I1lll = true;
         }
      } else {
         throw new IllegalStateException();
      }
   }
}
