package org.zenith.client.modules.impl.render;

import com.darkmagician6.eventapi.EventTarget;
import com.mojang.blaze3d.platform.DestFactor;
import com.mojang.blaze3d.platform.SourceFactor;
import com.mojang.blaze3d.vertex.VertexFormat.DrawMode;
import java.util.ArrayList;
import java.util.List;
import net.minecraft.client.render.BufferBuilder;
import net.minecraft.client.render.Camera;
import net.minecraft.client.render.Tessellator;
import net.minecraft.client.render.VertexFormats;
import net.minecraft.client.util.math.MatrixStack;
import net.minecraft.util.Identifier;
import net.minecraft.util.math.MathHelper;
import net.minecraft.util.math.Vec3d;
import org.joml.Matrix4f;
import org.zenith.ModuleInfo;
import org.zenith.ModuleCategory;
import org.zenith.RenderState;
import org.zenith.NumberSetting;
import org.zenith.Module;
import org.zenith.l1I1IlIlI11III1l111IllI11llIll;
import org.zenith.l1lII1IIl1lllll1II11l11IIl;
import org.zenith.PlayerTickEvent;
import org.zenith.ModeSetting;
import org.zenith.Render3DEvent;

@ModuleInfo(name = "JumpCircle", category = ModuleCategory.RENDER, description = "module.jumpcircle.description")
public class JumpCircle extends Module {
   private static final int io = 8;
   private static final String[][] ip = new String[][]{
      {"module.jumpCircle.texture.storm", "shtorm1", "shtorm2", "glow"},
      {"module.jumpCircle.texture.pool", "glow", "omut2", "omut3"},
      {"module.jumpCircle.texture.rings", "colso1", "omut2", "colso3"},
      {"module.jumpCircle.texture.explosion", "boom1", "boom2", "glow"}
   };
   private static final Identifier[][] iq = I111IIIIlllIl1IllIII();
   public static final JumpCircle ir = new JumpCircle();
   private final ModeSetting texture2 = new ModeSetting("module.jumpCircle.texture", "module.jumpCircle.texture.desc", Il1lllI1lI11Il());
   private final NumberSetting size2 = new NumberSetting("module.jumpCircle.size", 1.4F, 0.5F, 3.0F, 0.1F, "module.jumpCircle.size.desc", "x");
   private final NumberSetting speed = new NumberSetting(
      "module.jumpCircle.speed", 4.8F, 0.0F, 8.0F, 0.1F, "module.jumpCircle.speed.desc", "x"
   );
   private final NumberSetting lifetime = new NumberSetting(
      "module.jumpCircle.lifetime", 650.0F, 250.0F, 1500.0F, 50.0F, "module.jumpCircle.lifetime.desc", "ms"
   );
   private final List<JumpCircle.II1Il11l111II11IIl> ix = new ArrayList<>();
   private boolean lastOnGround;
   private Vec3d iy;
   private static final int __avt = __aetherealVaultGate();

   private static String[] Il1lllI1lI11Il() {
      String[] var0 = new String[ip.length];

      for (int var1 = 0; var1 < ip.length; var1++) {
         var0[var1] = ip[var1][0];
      }

      return var0;
   }

   @Override
   public void onDisable() {
      if (__avt == 23070) {
         super.onDisable();
         this.ix.clear();
         this.iy = null;
      } else {
         throw new IllegalStateException();
      }
   }

   private void II1Il11l111II11IIl(Matrix4f var1, BufferBuilder var2, JumpCircle.II1Il11l111II11IIl var3) {
      this.II1Il11l111II11IIl(var1, var2, var3.x, var3.y, var3.I11ll1II11ll, var3.iD, var3.iB, var3.iC, var3.iF);
      this.II1Il11l111II11IIl(var1, var2, var3.x, var3.y + 0.002F, var3.I11ll1II11ll, var3.iE, var3.iB, var3.iC, var3.iG);
   }

   private static Identifier[][] I111IIIIlllIl1IllIII() {
      Identifier[][] var0 = new Identifier[ip.length][];

      for (int var1 = 0; var1 < ip.length; var1++) {
         String[] var2 = ip[var1];
         int var3 = var2.length == 1 ? 0 : 1;
         var0[var1] = new Identifier[var2.length - var3];

         for (int var4 = var3; var4 < var2.length; var4++) {
            var0[var1][var4 - var3] = org.zenith.II1Il11l111II11IIl.II1Il11l111II11IIl("visuals/jumpcircle/" + var2[var4] + ".png");
         }
      }

      return var0;
   }

   @EventTarget
   public void onRender3D(Render3DEvent var1) {
      if (GC.player != null && GC.world != null && !this.ix.isEmpty()) {
         long var2 = System.currentTimeMillis();
         float var4 = this.lifetime.IlIIl1IIl1IlI1IIl1Il1();

         for (int var5 = this.ix.size() - 1; var5 >= 0; var5--) {
            if ((float)(var2 - this.ix.get(var5).iA) > var4) {
               this.ix.remove(var5);
            }
         }

         if (!this.ix.isEmpty()) {
            this.II1Il11l111II11IIl(var1.IIlIIl1I111lIl11l(), var2, var4);
         }
      }
   }

   private void II1Il11l111II11IIl(Matrix4f var1, BufferBuilder var2, float var3, float var4, float var5, float var6, float var7, float var8, int var9) {
      float var10 = var6 * var7;
      float var11 = var6 * var8;
      this.II1Il11l111II11IIl(var1, var2, var3 - var10 + var11, var4, var5 - var11 - var10, 0.0F, 0.0F, var9);
      this.II1Il11l111II11IIl(var1, var2, var3 - var10 - var11, var4, var5 - var11 + var10, 0.0F, 1.0F, var9);
      this.II1Il11l111II11IIl(var1, var2, var3 + var10 - var11, var4, var5 + var11 + var10, 1.0F, 1.0F, var9);
      this.II1Il11l111II11IIl(var1, var2, var3 + var10 + var11, var4, var5 + var11 - var10, 1.0F, 0.0F, var9);
   }

   private static int __aetherealVaultGate() {
      return 23070;
   }

   @Override
   public void onEnable() {
      if (__avt != 23070) {
         throw new IllegalStateException();
      }

      super.onEnable();
      this.ix.clear();
      this.lastOnGround = GC.player != null && GC.player.isOnGround();
      this.iy = GC.player == null ? null : GC.player.getEntityPos();
   }

   private void II1Il11l111II11IIl(Matrix4f var1, BufferBuilder var2, float var3, float var4, float var5, float var6, float var7, int var8) {
      var2.vertex(var1, var3, var4, var5).texture(var6, var7).color(var8);
   }

   private JumpCircle() {
   }

   private void II1Il11l111II11IIl(MatrixStack var1, long var2, float var4) {
      RenderState.lllllll1ll11I();
      RenderState.IlI1I1llIIlI();
      RenderState.II1Il11l111II11IIl(SourceFactor.SRC_ALPHA, DestFactor.ONE, SourceFactor.ZERO, DestFactor.ONE);
      RenderState.Il11l1Il11("core/position_tex_color");
      RenderState.II1Il1ll1I1I11I1IIl1I();
      RenderState.I11ll1111lIl11I(false);
      int var5 = this.texture2.getIndex();
      if (var5 < 0 || var5 >= iq.length) {
         var5 = 0;
      }

      Identifier[] var6 = iq[var5];
      Camera var7 = GC.getEntityRenderDispatcher().camera;
      Vec3d var8 = var7.getCameraPos();
      Matrix4f var9 = var1.peek().getPositionMatrix();
      float var10 = this.size2.IlIIl1IIl1IlI1IIl1Il1();
      float var11 = this.speed.IlIIl1IIl1IlI1IIl1Il1();
      int var12 = Gy.MojangApi().getClientColor(0).II11IllIIll1Ill1llIIlllIlI();
      int var13 = Gy.MojangApi().getClientColor(180).II11IllIIll1Ill1llIIlllIlI();

      for (JumpCircle.II1Il11l111II11IIl var15 : this.ix) {
         this.II1Il11l111II11IIl(var15, var2, var8, var11, var4, var10, var12, var13);
      }

      for (Identifier var17 : var6) {
         RenderState.II1Il11l111II11IIl(0, var17);
         BufferBuilder var18 = Tessellator.getInstance().begin(DrawMode.QUADS, VertexFormats.POSITION_TEXTURE_COLOR);

         for (JumpCircle.II1Il11l111II11IIl var20 : this.ix) {
            this.II1Il11l111II11IIl(var9, var18, var20);
         }

         l1I1IlIlI11III1l111IllI11llIll.II1Il11l111II11IIl(var18.end());
      }

      RenderState.I11ll1111lIl11I(true);
      RenderState.lIllllll1I11IIIlllI11Il11l1();
      RenderState.III11lIlI();
      RenderState.Il1IIlI1II1lIl11();
   }

   private void II1Il11l111II11IIl(JumpCircle.II1Il11l111II11IIl var1, long var2, Vec3d var4, float var5, float var6, float var7, int var8, int var9) {
      long var10 = var2 - var1.iA;
      var1.x = (float)(var1.iz.x - var4.x);
      var1.y = (float)(var1.iz.y - var4.y) + 0.04F;
      var1.I11ll1II11ll = (float)(var1.iz.z - var4.z);
      float var12 = (float)var10 * 0.001F * (float) (Math.PI * 2) * var5;
      var1.iB = MathHelper.cos(var12);
      var1.iC = MathHelper.sin(var12);
      float var13 = MathHelper.clamp((float)var10 / var6, 0.0F, 1.0F);
      float var14 = 1.0F - var13;
      float var15 = var14 * var14;
      float var16 = MathHelper.lerp(var13, 0.15F, var7);
      var1.iD = var16 * 1.22F;
      var1.iE = var16;
      var1.iF = l1lII1IIl1lllll1II11l11IIl.lIll1Il1lll111l11l1I1llllI(var8, var15 * 0.45F);
      var1.iG = l1lII1IIl1lllll1II11l11IIl.lIll1Il1lll111l11l1I1llllI(var9, var15);
   }

   @EventTarget
   public void onPlayerTick(PlayerTickEvent var1) {
      if (GC.player != null && GC.world != null) {
         boolean var2 = GC.player.isOnGround();
         if (var2) {
            this.iy = GC.player.getEntityPos();
         }

         if (this.lastOnGround && !var2 && GC.player.getVelocity().y > 0.05) {
            this.ix.add(new JumpCircle.II1Il11l111II11IIl(this.iy == null ? GC.player.getEntityPos() : this.iy, System.currentTimeMillis()));
            int var3 = this.ix.size() - 8;
            if (var3 > 0) {
               this.ix.subList(0, var3).clear();
            }
         }

         this.lastOnGround = var2;
      }
   }

   public static class II1Il11l111II11IIl {
      private final Vec3d iz;
      private final long iA;
      private float x;
      private float y;
      private float I11ll1II11ll;
      private float iB;
      private float iC;
      private float iD;
      private float iE;
      private int iF;
      private int iG;
      private static final int __avt = 0;

      private static int __aetherealVaultGate() {
         return 0;
      }

      private II1Il11l111II11IIl(Vec3d var1, long var2) {
         this.iz = var1;
         this.iA = var2;
      }
   }
}
