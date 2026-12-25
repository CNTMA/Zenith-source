package org.zenith;

import com.mojang.blaze3d.vertex.VertexFormat.DrawMode;
import net.minecraft.client.render.BufferBuilder;
import net.minecraft.client.render.Tessellator;
import net.minecraft.client.render.VertexFormats;
import org.joml.Matrix4f;
import org.zenith.base.font.MsdfRenderer;

public class lII11I1III1lll1I11I {
   private BufferBuilder builder;
   private boolean lIllIlIIlIlIl1I;
   private static final int __avt = 23070;

   private static int __aetherealVaultGate() {
      return 23070;
   }

   public boolean IlI1Illll1l11llI11Il11lIl() {
      if (__avt == 23070) {
         return this.lIllIlIIlIlIl1I;
      } else {
         throw new IllegalStateException();
      }
   }

   public void IllI1l1l1(Matrix4f var1, float var2, float var3, float var4, float var5, Color var6) {
      int var7 = var6.II11IllIIll1Ill1llIIlllIlI();
      this.builder.vertex(var1, var2, var3 + var5, 0.0F).color(var7);
      this.builder.vertex(var1, var2 + var4, var3 + var5, 0.0F).color(var7);
      this.builder.vertex(var1, var2 + var4, var3, 0.0F).color(var7);
      this.builder.vertex(var1, var2, var3, 0.0F).color(var7);
   }

   public void begin() {
      if (__avt == 23070) {
         MsdfRenderer.flushBatch();
         if (!this.lIllIlIIlIlIl1I) {
            RenderState.Il11l1Il11("core/position_color");
            RenderState.lllllll1ll11I();
            RenderState.Il1IIlI1II1lIl11();
            this.builder = Tessellator.getInstance().begin(DrawMode.QUADS, VertexFormats.POSITION_COLOR);
            this.lIllIlIIlIlIl1I = true;
         }
      } else {
         throw new IllegalStateException();
      }
   }

   public void IlI1Illll1l11llI11Il11lIl_R1() {
   }

   public void flush() {
      if (this.lIllIlIIlIlIl1I) {
         l1I1IlIlI11III1l111IllI11llIll.II1Il11l111II11IIl(this.builder.end());
         RenderState.III11lIlI();
         this.builder = null;
         this.lIllIlIIlIlIl1I = false;
      }
   }
}
