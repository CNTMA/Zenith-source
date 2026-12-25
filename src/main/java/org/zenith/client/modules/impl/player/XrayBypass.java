package org.zenith.client.modules.impl.player;

import com.darkmagician6.eventapi.EventTarget;
import texture2.unimi.dsi.fastutil.longs.LongOpenHashSet;
import java.awt.Color;
import net.minecraft.network.packet.c2s.play.PlayerActionC2SPacket;
import net.minecraft.network.packet.c2s.play.PlayerActionC2SPacket.Action;
import net.minecraft.network.packet.s2c.play.BlockUpdateS2CPacket;
import net.minecraft.text.Text;
import net.minecraft.util.hit.BlockHitResult;
import net.minecraft.util.hit.HitResult.Type;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.Box;
import net.minecraft.util.math.ChunkPos;
import net.minecraft.util.math.Direction;
import org.zenith.ModuleInfo;
import org.zenith.ModuleCategory;
import org.zenith.Rotation;
import org.zenith.IIIII1111111I11l1l1I1l1I1lI1l;
import org.zenith.IlI11lIIlIl1Il1I1lI;
import org.zenith.NumberSetting;
import org.zenith.IllIlII1l1IIII11lllll1III1;
import org.zenith.Module;
import org.zenith.l1l1IIlI11l11I1l1l;
import org.zenith.lIIII11lIIl1;
import org.zenith.PlayerTickEvent;
import org.zenith.PlayerInputEvent;
import org.zenith.PacketEvent;
import org.zenith.Render3DEvent;
import org.zenith.lllllIIII1l1111IllI;

@ModuleInfo(name = "XrayBypass", category = ModuleCategory.MISC, description = "module.xraybypass.description")
public final class XrayBypass extends Module {
   public static final XrayBypass IIIIllIIlll11lllIl1l11lIll1Il = new XrayBypass();
   private final NumberSetting range = new NumberSetting(
      "module.xrayBypass.range", 30.0F, 1.0F, 128.0F, 2.0F, "module.xrayBypass.range.desc", "b"
   );
   private final NumberSetting height = new NumberSetting(
      "module.xrayBypass.height", 20.0F, 1.0F, 255.0F, 2.0F, "module.xrayBypass.height.desc", "b"
   );
   private final NumberSetting delay = new NumberSetting(
      "module.xrayBypass.delay", 3.0F, 1.0F, 5.0F, 1.0F, "module.xrayBypass.delay.desc", "t"
   );
   private BlockPos I11l11IIll1;
   private int lI1I1Illl1l;
   private int I1I1lIlIlI1ll1IllIlI1Il1l11;
   private int IIlI1IllllIII1llllI;
   private int I111II1II11llI1Il1l1I11l1l;
   private int l1Il111IIlIllI11I1l1111I1II;
   private float lllll111I1lIl1I1l1IllIl1I111I1;
   private float l11llIIl11I1Il;
   private float l1ll11Ill111I1;
   private boolean llI1IIIlI11 = true;
   private final LongOpenHashSet Ill1l1lI11lIl = new LongOpenHashSet();
   private IlI11lIIlIl1Il1I1lI IIlIlIl11I = new IlI11lIIlIl1Il1I1lI();
   private static final int __avt = __aetherealVaultGate();

   @Override
   public boolean isPremium() {
      if (__avt == 23070) {
         return true;
      } else {
         throw new IllegalStateException();
      }
   }

   @EventTarget(4)
   public void onPlayerInput(PlayerInputEvent var1) {
      var1.IllIIll11lIIll1lIl111();
   }

   private void II1Il11l111II11IIl(BlockPos var1, float var2, float var3) {
      int var4 = var1.getX();
      int var5 = var1.getY();
      int var6 = var1.getZ();
      int var7 = var4 - (int)var2;
      this.l1Il111IIlIllI11I1l1111I1II = var6 - (int)var2;
      this.I111II1II11llI1Il1l1I11l1l = var5;
      this.lllll111I1lIl1I1l1IllIl1I111I1 = var4 + var2;
      this.l1ll11Ill111I1 = var6 + var2;
      this.l11llIIl11I1Il = var5 + var3;
      this.lI1I1Illl1l = var7;
      this.IIlI1IllllIII1llllI = this.l1Il111IIlIllI11I1l1111I1II;
      this.I1I1lIlIlI1ll1IllIlI1Il1l11 = this.I111II1II11llI1Il1l1I11l1l;
      this.llI1IIIlI11 = !(this.lI1I1Illl1l <= this.lllll111I1lIl1I1l1IllIl1I111I1)
         || !(this.IIlI1IllllIII1llllI <= this.l1ll11Ill111I1)
         || !(this.I1I1lIlIlI1ll1IllIlI1Il1l11 <= this.l11llIIl11I1Il);
      this.Ill1l1lI11lIl.clear();
      if (!this.llI1IIIlI11) {
         int var8 = var7;

         while (var8 + 1 <= this.lllll111I1lIl1I1l1IllIl1I111I1) {
            var8++;
         }

         int var9 = this.l1Il111IIlIllI11I1l1111I1II;

         while (var9 + 1 <= this.l1ll11Ill111I1) {
            var9++;
         }

         for (int var10 = var7 >> 4; var10 <= var8 >> 4; var10++) {
            for (int var11 = this.l1Il111IIlIllI11I1l1111I1II >> 4; var11 <= var9 >> 4; var11++) {
               if (GC.world.isChunkLoaded(var10, var11)) {
                  this.Ill1l1lI11lIl.add(ChunkPos.toLong(var10, var11));
               }
            }
         }
      }

      this.I11l11IIll1 = this.IlllIIlIIIIl1II11II11l11IIIIl();
   }

   @EventTarget
   public void onPlayerTick(PlayerTickEvent var1) {
      BlockHitResult var2 = lIIII11lIIl1.II1Il11l111II11IIl(GC.player.getCameraPosVec(1.0F), GA.I1IIIII1IIlIIllIlI1I1l1l1lIII(), 5.0, var0 -> true);
      if (var2.getType() != Type.MISS) {
         if (GC.player.age % 80 == 0) {
            org.zenith.II1Il11l111II11IIl.l1I1IlllIlI().CaptchaLogger().II1Il11l111II11IIl("4", Text.of("Сломайте блок над  головой"), 4000L);
         }

         this.IIlIlIl11I.reset();
      } else {
         if (this.IIlIlIl11I.IIIIlIllI1111I1lIl(20000L)) {
            this.IIlIlIl11I.reset();
         }

         if (!this.IIlIlIl11I.IIIIlIllI1111I1lIl(1000L)) {
            for (int var3 = 0; var3 < this.delay.IlIIl1IIl1IlI1IIl1Il1(); var3++) {
               if (this.I11l11IIll1 != null) {
                  BlockPos var4 = this.I11l11IIll1;
                  IllIlII1l1IIII11lllll1III1.II1Il11l111II11IIl(var1x -> new PlayerActionC2SPacket(Action.START_DESTROY_BLOCK, var4, Direction.UP, var1x));
                  IllIlII1l1IIII11lllll1III1.II1Il11l111II11IIl(var1x -> new PlayerActionC2SPacket(Action.STOP_DESTROY_BLOCK, var4, Direction.UP, var1x));
                  this.I11l11IIll1 = this.IlllIIlIIIIl1II11II11l11IIIIl();
               }
            }
         }
      }
   }

   @EventTarget
   public void onPacket(PacketEvent var1) {
      if (var1.lII11l1II11lllI111I1l1I1l1() instanceof BlockUpdateS2CPacket) {
         this.IIlIlIl11I.reset();
      }
   }

   @Override
   public void onEnable() {
      if (__avt == 23070) {
         if (GC.player != null && GC.world != null) {
            this.II1Il11l111II11IIl(
               GC.player.getBlockPos(), this.range.IlIIl1IIl1IlI1IIl1Il1(), this.height.IlIIl1IIl1IlI1IIl1Il1()
            );
            this.IIlIlIl11I = new IlI11lIIlIl1Il1I1lI();
            this.IIlIlIl11I.reset();
            super.onEnable();
         } else {
            this.setEnabled(false);
         }
      } else {
         throw new IllegalStateException();
      }
   }

   private BlockPos IlllIIlIIIIl1II11II11l11IIIIl() {
      while (!this.llI1IIIlI11) {
         int var1 = this.lI1I1Illl1l;
         int var2 = this.I1I1lIlIlI1ll1IllIlI1Il1l11;
         int var3 = this.IIlI1IllllIII1llllI;
         if (++this.I1I1lIlIlI1ll1IllIlI1Il1l11 > this.l11llIIl11I1Il) {
            this.I1I1lIlIlI1ll1IllIlI1Il1l11 = this.I111II1II11llI1Il1l1I11l1l;
            if (++this.IIlI1IllllIII1llllI > this.l1ll11Ill111I1) {
               this.IIlI1IllllIII1llllI = this.l1Il111IIlIllI11I1l1111I1II;
               if (++this.lI1I1Illl1l > this.lllll111I1lIl1I1l1IllIl1I111I1) {
                  this.llI1IIIlI11 = true;
               }
            }
         }

         if (this.Ill1l1lI11lIl.contains(ChunkPos.toLong(var1 >> 4, var3 >> 4))) {
            return new BlockPos(var1, var2, var3);
         }
      }

      return null;
   }

   private static int __aetherealVaultGate() {
      return 23070;
   }

   @EventTarget
   public void I1I1lI111lII1(IIIII1111111I11l1l1I1l1I1lI1l var1) {
      Rotation var2 = new Rotation(GA.I1IIIII1IIlIIllIlI1I1l1l1lIII().I1lIlI1lI11I1lIIII(), -90.0F);
      GA.II1Il11l111II11IIl(new lllllIIII1l1111IllI(var2, () -> var2, GA.I1l1llI1IlI1().lIll1I111lIll1ll1II1I1II()), 50, this);
   }

   @EventTarget
   public void onRender3D(Render3DEvent var1) {
      BlockHitResult var2 = lIIII11lIIl1.II1Il11l111II11IIl(GC.player.getCameraPosVec(1.0F), GA.I1IIIII1IIlIIllIlI1I1l1l1lIII(), 5.0, var0 -> true);
      if (var2.getType() != Type.MISS) {
         l1l1IIlI11l11I1l1l.II1Il11l111II11IIl(new Box(var2.getBlockPos()), Color.RED.getRGB(), 1.0F);
      }

      if (this.I11l11IIll1 != null) {
         l1l1IIlI11l11I1l1l.II1Il11l111II11IIl(new Box(this.I11l11IIll1), Color.GREEN.getRGB(), 1.0F);
         l1l1IIlI11l11I1l1l.II1Il11l111II11IIl(
            GC.player
               .getBoundingBox()
               .expand(this.range.IlIIl1IIl1IlI1IIl1Il1(), 0.0, this.range.IlIIl1IIl1IlI1IIl1Il1())
               .withMaxY(GC.player.getEntityPos().y + this.height.IlIIl1IIl1IlI1IIl1Il1()),
            org.zenith.II1Il11l111II11IIl.l1I1IlllIlI().MojangApi().getClientColor(90).II11IllIIll1Ill1llIIlllIlI(),
            1.0F
         );
      }
   }
}
