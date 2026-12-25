package org.zenith.client.modules.impl.combat;

import com.darkmagician6.eventapi.EventTarget;
import com.mojang.blaze3d.platform.DestFactor;
import com.mojang.blaze3d.platform.SourceFactor;
import com.mojang.blaze3d.vertex.VertexFormat.DrawMode;
import java.util.Iterator;
import java.util.Queue;
import java.util.concurrent.ConcurrentLinkedQueue;
import net.minecraft.client.render.BufferBuilder;
import net.minecraft.client.render.Tessellator;
import net.minecraft.client.render.VertexFormats;
import net.minecraft.client.util.math.MatrixStack;
import net.minecraft.item.Item;
import net.minecraft.item.Items;
import net.minecraft.network.packet.Packet;
import net.minecraft.network.packet.c2s.play.TeleportConfirmC2SPacket;
import net.minecraft.network.packet.s2c.common.DisconnectS2CPacket;
import net.minecraft.network.packet.s2c.play.PlayerPositionLookS2CPacket;
import net.minecraft.util.math.Vec3d;
import org.lwjgl.opengl.GL11;
import org.zenith.ModuleInfo;
import org.zenith.ModuleCategory;
import org.zenith.RenderState;
import org.zenith.IIlI11l1lll1l1II1;
import org.zenith.Module;
import org.zenith.l1I1IlIlI11III1l111IllI11llIll;
import org.zenith.l1l1IIlI11l11I1l1l;
import org.zenith.l1lII1IIl1lllll1II11l11IIl;
import org.zenith.l1lII1IllIII;
import org.zenith.PlayerTickEvent;
import org.zenith.lIlIIlI1IlllI11;
import org.zenith.lll111IIIlI1Il1l1Ill1Il1l;
import org.zenith.PacketEvent;
import org.zenith.ModeSetting;
import org.zenith.Render3DEvent;
import project.weye.metadata.Allow2Generation;
import project.weye.metadata.Allow2Generation.GenerationLevel;

@ModuleInfo(name = "TrapTp", description = "module.traptp.description", category = ModuleCategory.COMBAT)
@Allow2Generation(level = GenerationLevel.FAST)
public final class TrapTp extends Module {
   public static final TrapTp ll1Illl1ll11I1IlI1lIl1llI11 = new TrapTp();
   private static final long Ill1llIIl1IllIllIl1I1I = 2000L;
   private static final double l1IIlIII = 2.0;
   private static final double III11l1111l1II1I11Illl = 5.0;
   private final ModeSetting mode = new ModeSetting(
      "module.trapTp.mode", "module.trapTp.mode.desc", "module.serverHelper.normalTrap", "module.serverHelper.explosiveTrap"
   );
   private final Queue<Packet<?>> I1lIll1I1lI11ll1l1l = new ConcurrentLinkedQueue<>();
   private Vec3d II1lllI111lIIlll111Il11I1;
   private long Il1I11llll1;
   private boolean I1l1IllIIl11l1II1l11II;
   private static final int __avt = __aetherealVaultGate();

   @EventTarget(0)
   public void II1Il11l111II11IIl(lll111IIIlI1Il1l1Ill1Il1l var1) {
      if (!var1.isCancelled()
         && !this.I1l1IllIIl11l1II1l11II
         && !Blink.II1I1I1lIlIIIIIlIlIlI.II1IIllllI1ll111I11lIIl()
         && var1.lII11l1II11lllI111I1l1I1l1() != null) {
         if (GC.player != null && GC.world != null) {
            var1.cancel();
            this.I1lIll1I1lI11ll1l1l.add(var1.lII11l1II11lllI111I1l1I1l1());
         } else {
            this.I1lIll1I1lI11ll1l1l.clear();
         }
      }
   }

   @EventTarget
   public void onPacket(PacketEvent var1) {
      if (var1.Ill1ll1I11l1lllIIl() && var1.lII11l1II11lllI111I1l1I1l1() != null) {
         if (var1.lII11l1II11lllI111I1l1I1l1() instanceof DisconnectS2CPacket) {
            this.I1lIll1I1lI11ll1l1l.clear();
            GC.execute(this::lIllI1III11IIIl);
         } else if (var1.lII11l1II11lllI111I1l1I1l1() instanceof PlayerPositionLookS2CPacket) {
            this.I1lIll1I1lI11ll1l1l.removeIf(IIlI11l1lll1l1II1::ItemFilter);
            GC.execute(this::I1l11IlIlI1111lIlIlllI11IlIIl1);
         }
      }
   }

   private void lIllI1III11IIIl() {
      if (this.isEnabled()) {
         this.disableSelf();
      }
   }

   public boolean II1IIllllI1ll111I11lIIl() {
      return this.I1l1IllIIl11l1II1l11II;
   }

   private boolean I1l1I1lIIl1I111l111l() {
      if (GC.player != null && this.II1lllI111lIIlll111Il11I1 != null) {
         double var1 = GC.player.getX() - this.II1lllI111lIIlll111Il11I1.x;
         double var3 = GC.player.getZ() - this.II1lllI111lIIlll111Il11I1.z;
         double var5 = this.l1IllIIlIllII1l1l1() + 1.0;
         return var1 * var1 + var3 * var3 > var5 * var5;
      } else {
         return true;
      }
   }

   private void lII1I1111l1Il1l() {
      if (this.isEnabled()) {
         this.I1lIll1I1lI11ll1l1l.removeIf(IIlI11l1lll1l1II1::ItemFilter);
         this.disableSelf();
      }
   }

   private void I1lIl1I1llI111lllI1l() {
      if (!this.I1lIll1I1lI11ll1l1l.isEmpty() && GC.getNetworkHandler() != null) {
         this.I1l1IllIIl11l1II1l11II = true;

         Packet var1;
         try {
            while ((var1 = this.I1lIll1I1lI11ll1l1l.poll()) != null) {
               GC.getNetworkHandler().sendPacket(var1);
            }
         } finally {
            this.I1l1IllIIl11l1II1l11II = false;
            this.I1lIll1I1lI11ll1l1l.clear();
         }
      } else {
         this.I1lIll1I1lI11ll1l1l.clear();
         this.I1l1IllIIl11l1II1l11II = false;
      }
   }

   private void I1l11IlIlI1111lIlIlllI11IlIIl1() {
      if (this.isEnabled()) {
         boolean var1 = false;

         for (Packet var3 : this.I1lIll1I1lI11ll1l1l) {
            if (var3 instanceof TeleportConfirmC2SPacket) {
               var1 = true;
               break;
            }
         }

         if (var1) {
            Iterator var4 = this.I1lIll1I1lI11ll1l1l.iterator();

            while (var4.hasNext()) {
               Packet var5 = (Packet)var4.next();
               if (var5 instanceof TeleportConfirmC2SPacket) {
                  break;
               }

               if (IIlI11l1lll1l1II1.ItemFilter(var5)) {
                  var4.remove();
               }
            }
         }

         this.disableSelf();
      }
   }

   @EventTarget
   public void onPlayerTick(PlayerTickEvent var1) {
      if (GC.player == null || GC.world == null) {
         this.I1lIll1I1lI11ll1l1l.clear();
         this.disableSelf();
      } else if (GC.player.isDead()) {
         this.lII1I1111l1Il1l();
      } else {
         if (this.II1lllI111lIIlll111Il11I1 == null || this.I1l1I1lIIl1I111l111l() || System.currentTimeMillis() - this.Il1I11llll1 >= 2000L) {
            this.disableSelf();
         }
      }
   }

   private TrapTp() {
   }

   @Override
   public void onEnable() {
      if (__avt == 23070) {
         this.I1lIll1I1lI11ll1l1l.clear();
         this.I1l1IllIIl11l1II1l11II = false;
         if (GC.player != null && GC.world != null && GC.getNetworkHandler() != null) {
            Item var1 = this.llIII1l1111llI1llI1llIlllI1();
            if (!(GC.player.getItemCooldownManager().getCooldownProgress(var1.getDefaultStack(), 0.0F) > 0.0F) && l1lII1IllIII.l11IllI1I11(var1) != null) {
               this.II1lllI111lIIlll111Il11I1 = GC.player.getEntityPos();
               this.Il1I11llll1 = System.currentTimeMillis();
               super.onEnable();
               l1lII1IllIII.ItemFilter(var1);
            } else {
               l1lII1IllIII.ItemFilter(var1);
               super.onEnable();
               this.disableSelf();
            }
         } else {
            super.onEnable();
            this.disableSelf();
         }
      } else {
         throw new IllegalStateException();
      }
   }

   private static int __aetherealVaultGate() {
      return 23070;
   }

   private Item llIII1l1111llI1llI1llIlllI1() {
      return this.mode.lI1IlIl1I11II111l11l(1) ? Items.PRISMARINE_SHARD : Items.POPPED_CHORUS_FRUIT;
   }

   public boolean I1l11IlIlI1111lIlIlllI11IlIIl1_R1() {
      return false;
   }

   @Override
   public void onDisable() {
      if (__avt == 23070) {
         this.I1lIl1I1llI111lllI1l();
         this.II1lllI111lIIlll111Il11I1 = null;
         this.Il1I11llll1 = 0L;
         super.onDisable();
      } else {
         throw new IllegalStateException();
      }
   }

   @EventTarget
   public void onRender3D(Render3DEvent var1) {
      if (this.II1lllI111lIIlll111Il11I1 != null && GC.player != null) {
         int var2 = org.zenith.II1Il11l111II11IIl.l1I1IlllIlI().MojangApi().getClientColor(90).II11IllIIll1Ill1llIIlllIlI();
         this.II1Il11l111II11IIl(var1.IIlIIl1I111lIl11l(), this.l1IllIIlIllII1l1l1(), var2);
      }
   }

   private void II1Il11l111II11IIl(MatrixStack var1, double var2, int var4) {
      Vec3d var5 = this.II1lllI111lIIlll111Il11I1.add(0.0, 0.02, 0.0);
      Vec3d var6 = var5.subtract(GC.getEntityRenderDispatcher().camera.getCameraPos());
      GL11.glEnable(2881);
      RenderState.lllllll1ll11I();
      RenderState.II1Il1ll1I1I11I1IIl1I();
      RenderState.I11ll1111lIl11I(false);
      RenderState.IlI1I1llIIlI();
      RenderState.II1Il11l111II11IIl(SourceFactor.SRC_ALPHA, DestFactor.ONE_MINUS_CONSTANT_ALPHA);
      RenderState.Il11l1Il11("core/position_color");
      BufferBuilder var7 = Tessellator.getInstance().begin(DrawMode.TRIANGLE_STRIP, VertexFormats.POSITION_COLOR);
      int var8 = 0;

      for (byte var9 = 90; var8 <= var9; var8++) {
         Vec3d var10 = lIlIIlI1IlllI11.II1Il11l111II11IIl(var8, var9, var2);
         Vec3d var11 = lIlIIlI1IlllI11.II1Il11l111II11IIl(var8 + 1, var9, var2);
         l1l1IIlI11l11I1l1l.II1Il11l111II11IIl(
            var1,
            var7,
            var6.add(var10),
            var6.add(var10.x, var10.y + 2.0, var10.z),
            l1lII1IIl1lllll1II11l11IIl.lIll1Il1lll111l11l1I1llllI(var4, 0.2F),
            l1lII1IIl1lllll1II11l11IIl.lIll1Il1lll111l11l1I1llllI(var4, 0.0F)
         );
         l1l1IIlI11l11I1l1l.II1Il11l111II11IIl(var5.add(var10), var5.add(var11), var4, 2.0F, true);
      }

      var8 = 0;

      for (byte var13 = 90; var8 <= var13; var8++) {
         Vec3d var14 = lIlIIlI1IlllI11.II1Il11l111II11IIl(var8, var13, var2);
         l1l1IIlI11l11I1l1l.II1Il11l111II11IIl(
            var1,
            var7,
            var6.add(var14),
            var6.add(var14.x, var14.y - 2.0, var14.z),
            l1lII1IIl1lllll1II11l11IIl.lIll1Il1lll111l11l1I1llllI(var4, 0.2F),
            l1lII1IIl1lllll1II11l11IIl.lIll1Il1lll111l11l1I1llllI(var4, 0.0F)
         );
      }

      l1I1IlIlI11III1l111IllI11llIll.II1Il11l111II11IIl(var7.end());
      RenderState.lIllllll1I11IIIlllI11Il11l1();
      RenderState.I11lI1lII1ll1IIlIIllI11l1l111();
      RenderState.I11ll1111lIl11I(true);
      RenderState.III11lIlI();
      GL11.glDisable(2881);
   }

   private double l1IllIIlIllII1l1l1() {
      return this.mode.lI1IlIl1I11II111l11l(1) ? 7.0 : 2.0;
   }
}
