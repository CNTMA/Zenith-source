package org.zenith;

import com.mojang.blaze3d.vertex.VertexFormat.DrawMode;
import lombok.Generated;
import net.minecraft.client.render.BufferBuilder;
import net.minecraft.client.render.Tessellator;
import net.minecraft.client.render.VertexFormats;
import org.joml.Matrix4f;
import org.zenith.base.font.MsdfRenderer;

public class IllIl1l1llll1lll1I1 {
   private BufferBuilder builder;
   private float VD;
   private float VE;
   private float VF;
   private float VG;
   private float batchSmoothness;
   private boolean lIllIlIIlIlIl1I;
   private static final int __avt = 23070;

   public void II1Il11l111II11IIl(org.zenith.utility.render.display.base.II1Il11l111II11IIl var1) {
      if (__avt == 23070) {
         this.II1Il11l111II11IIl(var1, 0.8F);
      } else {
         throw new IllegalStateException();
      }
   }

   private static int __aetherealVaultGate() {
      return 23070;
   }

   public void flush() {
      if (this.lIllIlIIlIlIl1I) {
         l1I1IlIlI11III1l111IllI11llIll.II1Il11l111II11IIl(this.builder.end());
         RenderState.III11lIlI();
         this.builder = null;
         this.lIllIlIIlIlIl1I = false;
      }
   }

   public void IllI1l1l1(Matrix4f var1, float var2, float var3, float var4, float var5, Color var6) {
      float var7 = var2;
      float var8 = var3;
      float var9 = var4;
      float var10 = var5;
      int var11 = var6.II11IllIIll1Ill1llIIlllIlI();
      this.builder.vertex(var1, var7, var8, 0.0F).texture(var4, var5).color(var11);
      this.builder.vertex(var1, var7, var8 + var10, 0.0F).texture(var4, var5).color(var11);
      this.builder.vertex(var1, var7 + var9, var8 + var10, 0.0F).texture(var4, var5).color(var11);
      this.builder.vertex(var1, var7 + var9, var8, 0.0F).texture(var4, var5).color(var11);
   }

   public void II1Il11l111II11IIl(org.zenith.utility.render.display.base.II1Il11l111II11IIl var1, float var2) {
      if (__avt == 23070) {
         MsdfRenderer.flushBatch();
         float var3 = var1.I1I1IIIlllI();
         float var4 = var1.llll1III1IIl();
         float var5 = var1.l11lII1I1II11I1111lIllII1IIIl();
         float var6 = var1.IIl11l1lll();
         if (this.lIllIlIIlIlIl1I) {
            if (var3 == this.VD && var4 == this.VE && var5 == this.VF && var6 == this.VG && var2 == this.batchSmoothness) {
               return;
            }

            this.flush();
         }

         this.VD = var3;
         this.VE = var4;
         this.VF = var5;
         this.VG = var6;
         this.batchSmoothness = var2;
         I1Ill1ll1IIlIIIllIIlI var7 = IlI111l1l1IlllIIl111I1Il1IIl.VY;
         var7.IIIIIlIl111I1lIl();
         var7.lI11llll1I11II1("Radius").I111IIll11l(var3, var4, var5, var6);
         var7.lI11llll1I11II1("Smoothness").Illll1l1l1Il(var2);
         RenderState.lllllll1ll11I();
         RenderState.Il1IIlI1II1lIl11();
         this.builder = Tessellator.getInstance().begin(DrawMode.QUADS, VertexFormats.POSITION_TEXTURE_COLOR);
         this.lIllIlIIlIlIl1I = true;
      } else {
         throw new IllegalStateException();
      }
   }

   @Generated
   public boolean IlI1Illll1l11llI11Il11lIl() {
      return this.lIllIlIIlIlIl1I;
   }

   public void IlI1Illll1l11llI11Il11lIl_R1() {
   }
}
